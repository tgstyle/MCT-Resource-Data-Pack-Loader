[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](08-game-modes.md) · [Weiter →](09-control-2.md)

# Steuerung

## Skripte

Ein Skript läuft nur, wenn eine Pack-JSON es nennt. Verwende `scriptFile` für eine `.js`-Datei im Pack oder `script` für JavaScript, das direkt im JSON steht. Eine `.js`-Datei, die kein JSON nennt, läuft nie.

Skripte sind ES6-JavaScript. RDPL führt sie im interpretierten Modus auf der Rhino-Engine aus, die im Mod eingebaut ist.

Dieser Abschnitt beginnt mit einem Durchgang durch ein funktionierendes Skript. Danach folgt die Referenz: die Ereignisse, das `rdpl`-Objekt, die Werte, die ein Skript erhält, welches JavaScript funktioniert und wo Fehler landen.

### Skripte aktivieren

Ein Pack mit einer `scripts/events/*.json`-Datei und einem gültigen Eintrag führt seine Skripte aus, sobald das Pack lädt, und `/rdplserver reload` lädt sie erneut.

Keine Config-Option schaltet Ereignisskripte, Item-Skripte oder `rdpl` ab, und das Log sagt nie, ein Skript sei übersprungen worden, weil Skripte aus sind.

Registry-Skripte sind die einzige Ausnahme. Sie laufen, während das Spiel lädt, also brauchen sie die Kategorie `content` mit eingeschaltetem `load` (der Standard) und ausgeschaltetem `vanillaClients` (der Standard). Ist eines davon geändert, laufen Registry-Skripte nie, und keine Zeile sagt es. Bei eingeschaltetem `load` und ausgeschaltetem `vanillaClients` wird ein Eintrag, dessen Registry kein Mod bereitstellt, als `no mod provides the registry '<name>', ignoring it` protokolliert.

Ein Skript, das installiert ist, aber nichts tut, wird also nie abgeschaltet. Prüfe stattdessen die Pack-JSON und das Log (siehe [Wo Fehler landen](#wo-fehler-landen)).

### Dein erstes Skript

Dieses Pack meldet, was eine Truhe enthielt. Wenn ein Spieler eine Truhe abbaut, zeigt die Aktionsleiste an, wie viele Goldbarren darin lagen. Das Pack ist eine Zip-Datei in `rdploader/` mit diesem Aufbau:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` ist die übliche Datei:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` benennt das Ereignis, filtert es auf Truhen und zeigt auf die Skriptdatei:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Das Skript bekommt `pos` (die Position des abgebauten Blocks) und `rdpl`, weil `block_break` sie übergibt, wie die Tabelle der Ereignisarten zeigt. `rdpl.world.scanAt` zählt die Goldbarren im Container an dieser Position, und `rdpl.actionbar` zeigt den Text dem Spieler an, der den Block abgebaut hat.

So probierst du es aus:

1. Lege die Zip-Datei in `rdploader/` und starte eine Welt, oder führe `/rdplserver reload` in einer schon laufenden Welt aus.
2. Setze eine Truhe, lege ein paar Goldbarren hinein und baue sie ab.
3. Die Aktionsleiste zeigt `Chest held 3 gold ingots, item handler: true` mit deiner Anzahl.

Wenn nichts passiert, öffne `logs/rdpl.log` im Spielordner. Ein Eintrag mit einem Tippfehler in einem Schlüssel, einem unbekannten Ereignis oder einer `scriptFile`, die nicht mit `scripts/` beginnt und mit `.js` endet, wird dort mit dem Namen der Datei protokolliert, und der Eintrag wird übersprungen. Ein fehlgeschlagenes Skript wird als `Script shrine:scripts/chest_broken.js failed: ...` mit der Zeilennummer protokolliert.

### Weitere Beispiele

Alle diese Beispiele liegen im Pack RDPLExampleScripts unter `data/shrine/`, außer den letzten beiden.

Ein inline `script` hält ein kurzes Skript im JSON, ohne `.js`-Datei. Der letzte Wert des Skripts entscheidet: Endet er mit dem Text `'cancel'`, wird das Ereignis abgebrochen. Dieser Eintrag verweigert einen Treffer auf ein Schaf, wenn der Spieler einen Stock hält, und setzt den Stock für zwei Sekunden in Abklingzeit:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Gespeicherte Daten mit `rdpl.data()` lassen ein Skript sich über mehrere Läufe hinweg etwas merken, denn jeder Lauf beginnt mit frischen Variablen. `scripts/login.js`, ausgeführt von einem `player_login`-Eintrag, zählt die Besuche eines Spielers:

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

`rdpl.memory()` ist der andere Ort, an dem etwas zwischen Läufen bleibt, und der einzige, den Skripte gemeinsam nutzen. Er liefert eine Map für den ganzen Server, die jedes Skript mit `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` und `keys()` liest und schreibt. Anders als `rdpl.data()` hält sie jeden Wert so, wie er ist, auch eine Funktion, daher kann ein Skript einen Helfer speichern und ein anderes ihn aufrufen. Sie wird nie gespeichert: `/rdplserver reload` und ein Serverstopp leeren sie beide, daher setzt ein Skript, das einen fehlenden Schlüssel findet, ihn erneut.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Ein Pack, das einem Spieler beim Betreten nur Items geben will, braucht keinen Ereigniseintrag. Eine Datei in `starting_items/` gibt ihre Items, sobald sich ein Spieler anmeldet:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Schlüssel | Typ     | Standard | Bedeutung                                                                                                                                                                    |
| --------- | ------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items`   | Liste   | keine    | Die Stapel, die gegeben werden. Jeder Eintrag hat ein `item` (etwa `minecraft:bread`, mit zusätzlichen Daten wie überall sonst) und eine `count` von 1 oder mehr, Standard 1 |
| `once`    | boolean | `true`   | `true`: Jeder Spieler bekommt die Items beim ersten Login nach dem Erscheinen der Datei und nie wieder. `false`: Jeder Login gibt sie                                        |

Der Schalter `once` wird pro Spieler unter Pack- und Dateiname gehalten, daher bekommen auch Spieler, die schon beigetreten sind, die Items einer Datei, die erst später hinzukommt. Was nicht ins Inventar passt, fällt dem Spieler vor die Füße. Ein Eintrag ohne Item oder mit einem unbekannten Item wird mit Dateiname und Eintrag ins Log geschrieben und übersprungen.

`rdpl.schedule` führt eine Funktion später aus. `scripts/altar_placed.js` läuft, wenn ein Spieler einen Goldblock in der Oberwelt platziert. Es nutzt die Daten der Welt, die des Spielers und die eines Teams, beschwört ein Schaf und zeigt fünf Sekunden später eine zweite Nachricht in der Aktionsleiste:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Ein `loot_drop`-Skript ändert über `drops`, was ein Mob fallen lässt. Dieses entfernt das verdorbene Fleisch aus der Beute eines Zombies und fügt einen Smaragd hinzu:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Ein `loot_roll`-Skript arbeitet mit dem Ergebnis jeder Beutetabelle, nicht nur mit dem eines Mobs. Dieses fügt jedem Wurf der Truhentabelle des Packs einen Smaragd hinzu, `data/shrine/loot_tables/chests/vault.json`, aus dem Skript `data/shrine/scripts/vault_roll.js`:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

Die Schleife zählt rückwärts, damit das Entfernen eines Stapels die noch zu prüfenden nicht verschiebt.

Ein Registry-Skript fügt beim Laden des Spiels ein Item hinzu. Sein Eintrag liegt in `scripts/registries/`, nicht in `scripts/events/`:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

Der Name muss im eigenen Namensraum des Packs liegen, hier `shrine`. Das Item braucht außerdem ein Modell, eine Textur und einen Spracheintrag, bevor es im Spiel richtig aussieht.

### Welches JavaScript funktioniert

Die Engine ist Rhino, auf die ES6-Sprachstufe eingestellt und im interpretierten Modus ausgeführt. Diese Funktionen funktionieren:

- `var`, `let` und `const`, wobei `let` und `const` an ihren Block gebunden sind
- Pfeilfunktionen, Standardparameter sowie Spread und Rest `...`
- Template-Literale, etwa `` `Visit ${visits}` ``
- Destrukturierung von Arrays und Objekten, in Deklarationen und in Parametern
- `for...of`, Generatoren mit `function*` und `Symbol`
- `Map`, `Set`, `WeakMap` und `WeakSet`
- `JSON.parse` und `JSON.stringify` sowie `Math`, einschließlich des Operators `**`
- `??`, `??=` und `?.`
- String-Methoden wie `includes`, `startsWith`, `repeat` und `at`, Array-Methoden wie `includes`, `at` und `flatMap` sowie `Object.assign` und `Object.fromEntries`

Diese funktionieren nicht:

- `class`. Es ist ein reserviertes Wort, das der Parser ablehnt, daher kompiliert ein Skript, das es nutzt, nicht. Nutze stattdessen eine Funktion und ein Objekt.
- `async` und `await` sowie `import` und `export`.
- `Packages` in jedem Skript. Verwende stattdessen `java(className)` (siehe [Was ein Skript erreichen kann](#was-ein-skript-erreichen-kann)).
- Browser- und Node-Namen wie `console`, `setTimeout` und `require`. Sie existieren in einem Skript nicht. Nutze `rdpl.schedule` zum Warten statt `setTimeout`.

Jeder Lauf beginnt mit einer frischen Menge an Variablen: Ein `var`, das in einem Lauf gesetzt wurde, ist im nächsten verschwunden. Behalte, was bleiben muss, in `rdpl.data()`.

Ein Lauf stoppt nach etwa 50 ms (siehe [Grenzen](#grenzen)). Ein Aufrufstapel, der tiefer als 200 ist, schlägt fehl.

### Die Werte, die ein Skript erhält

Jedes Ereignis übergibt einem Skript eigene Werte (siehe die Tabelle der Ereignisarten). Es sind die Objekte des Spiels selbst, daher ruft ein Skript sie über die Mojang-Methodennamen des Spiels auf, etwa `pos.getX()` und `player.getScoreboardName()`. RDPL ordnet diese Namen den verschleierten Membern des Spiels zu.

Die Tabellen unten listen die gängigen Methoden auf, aber jede Methode mit einem Mojang-Namen funktioniert. Eine Ausnahme ist eine Methode, die einen Spieltyp als Argument nimmt, etwa ein `DamageSource`. Ein Ereignisskript kann sie nicht aufrufen, weil ein Skript keine bauen kann.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (eine Blockposition):

| Mitglied                                 | Was es liefert                                  |
| ---------------------------------------- | ----------------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Die Koordinaten als Zahlen                      |
| `above()`, `below()`                     | Die Position einen Block darüber oder darunter  |
| `north()`, `south()`, `east()`, `west()` | Die Position einen Block weiter in die Richtung |
| `offset(x, y, z)`                        | Die Position, um so viel verschoben             |

`state` (ein Blockzustand):

| Mitglied                        | Was es liefert                                                              |
| ------------------------------- | --------------------------------------------------------------------------- |
| `getBlock()`                    | Der Block                                                                   |
| `String(state.getBlock())`      | Die Block-ID innerhalb von `Block{...}`, etwa `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | Der Übersetzungsschlüssel des Blocks, etwa `block.minecraft.gold_block`     |
| `isAir()`                       | Wahr für einen Luftblock                                                    |

`entity` und `player` (ein Spieler ist eine Entität mit mehr):

| Mitglied                                        | Was es liefert                                                                      |
| ----------------------------------------------- | ----------------------------------------------------------------------------------- |
| `getName()`                                     | Der Name als Textkomponente; rufe darauf `getString()` auf, um Klartext zu erhalten |
| `getScoreboardName()`                           | Der Name eines Spielers als Klartext, also der Name, den Scoreboards nutzen         |
| `getId()`, `getUUID()`                          | Die numerische ID und die UUID (rufe darauf `toString()` auf)                       |
| `blockPosition()`                               | Die Blockposition, in der er steht                                                  |
| `getX()`, `getY()`, `getZ()`                    | Seine genaue Position, als Zahlen                                                   |
| `isRemoved()`                                   | Wahr, wenn er entfernt wurde                                                        |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Sein Zustand                                                                        |
| `getHealth()`, `getMaxHealth()`                 | Gesundheit einer lebenden Entität, eines Mobs oder eines Spielers                   |
| `setHealth(value)`                              | Setzt die Gesundheit einer lebenden Entität                                         |
| `getMainHandItem()`                             | Der Stapel in seiner Haupthand                                                      |
| `level()`                                       | Die Welt, in der er ist                                                             |
| `getDisplayName()`                              | Der Name, wie er im Chat angezeigt wird, als Textkomponente                         |
| `getFoodData().getFoodLevel()` (Spieler)        | Der Hungerwert des Spielers                                                         |
| `isCreative()` (Spieler)                        | Wahr im Kreativmodus                                                                |
| `giveExperienceLevels(n)` (Spieler)             | Vergibt Erfahrungsstufen                                                            |
| `getTags()`                                     | Die Tags der Entität, einschließlich jener, die `addStage` auf einem Spieler setzt  |

Ein Item-Stapel, etwa `player.getMainHandItem()` oder `drops.stack(0)`, hat diese Methoden:

- `getCount()` gibt die Anzahl der Items im Stapel zurück.
- `isEmpty()` gibt true zurück, wenn der Stapel kein Item enthält.
- `getItem().getDescriptionId()` gibt den Übersetzungsschlüssel des Items zurück, etwa `item.minecraft.rotten_flesh`.
- `getHoverName()` gibt den Namen des Stapels als Textkomponente zurück.

Einfache Werte:

| Name         | In Ereignissen                      | Was es ist                                                                                                |
| ------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | Die angreifende Entität, oder `null` bei Sturz, Feuer und ähnlichem Schaden. Prüfe sie vor der Verwendung |
| `damageType` | `entity_hurt`, `loot_drop`          | Text, die Message-ID des Schadenstyps, etwa `player`, `mob`, `fall`, `lava` oder `drown`                  |
| `amount`     | `entity_hurt`                       | Der Schaden, als Zahl                                                                                     |
| `from`, `to` | `dimension_change`, `entity_travel` | Dimensionsnamen, etwa `minecraft:overworld` und `minecraft:the_nether`                                    |
| `tick`       | `server_tick`, `entity_tick`        | Die Weltzeit: die der Oberwelt bei `server_tick`                                                          |
| `event`      | `mod_event`                         | Das Ereignisobjekt der Klasse, die in `class` genannt ist; seine lesbaren Methoden funktionieren          |
| `drops`      | `loot_drop`                         | Die Beuteliste, siehe unter der Tabelle der Ereignisarten                                                 |
| `dimension`  | `entity_tick`                       | Die Dimensionsnummer, in der die Entität steht, `0` für die Oberwelt                                      |
| `shooter`    | `projectile_hit`                    | Die Entität, die das Geschoss abgefeuert hat, oder `null`, wenn es keinen gibt                            |
| `target`     | `projectile_hit`                    | Die Entität, die das Geschoss getroffen hat, oder `null`, wenn es einen Block traf                        |
| `hit`        | `projectile_hit`                    | `"entity"` oder `"block"`, was das Geschoss getroffen hat                                                 |
| `table`      | `loot_roll`                         | Die ID der Beutetabelle, die gewürfelt wurde, etwa `minecraft:chests/simple_dungeon`                      |
| `targetType` | `loot_roll`                         | Wofür die Tabelle gilt, aus dem Anfang ihres Pfads genommen, siehe unten                                  |

`rdpl.level` ist die Serverwelt. `rdpl.level.getBlockState(pos)` liefert einen Blockzustand, und `rdpl.level.getGameTime()` liefert die Spielzeit.

### Wo Fehler landen

Jede Skriptmeldung geht in `logs/rdpl.log` im Spielordner. Ein Skript, das fehlschlägt, bringt das Spiel nie zum Absturz und stoppt nie andere Skripte. Namen in den Zeilen sind `<namespace>:<path>` für eine Datei, etwa `shrine:scripts/chest_broken.js`, und `<entry file id>#<number>` für ein Inline-Skript.

| Fall                                                       | Zeile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Datei genannt, aber fehlt                                  | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Kompilierfehler (Tippfehler, `class`)                      | `Script <name> did not compile: <message>`, und das Skript wird bis zum nächsten Neuladen übersprungen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Laufzeitfehler                                             | `Script <name> failed: <message>`, dann der Skript-Stack mit Zeilennummern                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Über die Zeitgrenze                                        | `Script <name> took longer than 50 ms, stopped`, mit 50 ms, sofern `timeLimitMs` nichts anderes angibt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Abgeschaltet                                               | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, geschrieben, wenn ein Skript dreimal hintereinander fehlschlägt oder die Zeit überschreitet. Ein sauberer Lauf beginnt die Zählung neu. `<side>` ist `server` oder `client`. Auf dem Server legt die Einstellung `disableOnError` fest, welche Arten das bewirken: leer heißt jede Art außer `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` und `player_login`. Ein Client-Skript schaltet immer ab; das wird nur protokolliert |
| Fehlende Java-Klasse                                       | `Script <name> failed: The class <name> was not found`, wenn `java(className)` eine Klasse nennt, die es nicht gibt                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Klasse auf dieser Seite nicht verwendbar                   | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, wenn die Klasse eine andere Klasse braucht, die ein dedizierter Server nicht hat                                                                                                                                                                                                                                                                                                                                                                                                   |
| Keine Schnittstelle                                        | `Script <name> failed: rdpl.implement: <interface> is not an interface`, wenn `rdpl.implement` eine Klasse nennt, die keine Schnittstelle ist                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Fehlende Schnittstelle                                     | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, wenn `rdpl.implement` eine Klasse nennt, die es nicht gibt                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Methode ohne Funktion                                      | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, wenn ein Aufruf eine Methode erreicht, die die Tabelle nicht hat und die Schnittstelle dafür keine Standardmethode hat                                                                                                                                                                                                                                                                                                                                                 |
| Methode außerhalb des Server-Threads                       | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, und der Aufruf gibt den Nullwert zurück                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Methode gibt falschen Typ zurück                           | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, und der Aufruf gibt den Nullwert zurück                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Eine geplante Funktion schlägt fehl                        | `Script scheduled function took longer than 50 ms, stopped`, oder `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Ein `when`-Skript schlägt fehl oder überschreitet die Zeit | `Entry <id> is held back: its when script <name> failed` für Rezeptregeln, oder `The when script <name> failed, so the entry it gates is held back` für Karten, Zonen und Ereignisse. Der Eintrag wird übersprungen, und der Rest des Packs läuft weiter                                                                                                                                                                                                                                                                                                                                      |
| Eintrag lädt nicht                                         | `<file id>: <reason>, ignoring it`, mit den Gründen unter den Tabellen der Ereignisse und Registries                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Zu viele geplante Funktionen                               | `Script scheduler: too many scheduled script functions, dropped`, einmal; danach verwirft `rdpl.schedule` weitere Funktionen ohne Zeile, bis zum Neuladen                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Ein Skript hat zu viele geplante Funktionen                | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, pro Skript einmal protokolliert, bis die Warteschlange leer ist. `N` ist `maxScheduledPerScript`, weitere werden ohne Protokollzeile verworfen                                                                                                                                                                                                                                                                                                                                                                   |
| Über dem Tick-Budget                                       | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, einmal pro Tick protokolliert. `N` ist `tickBudgetMs`. Ein Skriptlauf, der danach starten würde, wird bis zum nächsten Tick übersprungen, und fällige geplante Funktionen warten in der Warteschlange                                                                                                                                                                                                                                                                                                         |
| Über `errorLogLimit` hinaus                                | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, einmal pro Skript, beim ersten Fehler nach `N`. `N` ist `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                                                         |

Ein Skript, das nicht kompiliert hat, bleibt fehlgeschlagen, bis `/rdplserver reload` läuft. Korrigiere die Datei und lade neu.

`Packages` in einem Skript ist kein verweigerter Zugriff. Der Name existiert dort nicht, also zeigt das Log `Script <name> failed:` mit einem Referenzfehler für ihn.

### Skriptereignisse

`data/<namespace>/scripts/events/*.json`

Der Dateiname ist frei wählbar. RDPL liest jede JSON-Datei im Ordner, und die Einträge mehrerer Dateien gelten alle. Jede Datei ist ein Eintrag: das Ereignis, auf das gehört wird, ein optionaler Filter und das Skript, das läuft, wenn das Ereignis eintritt.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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
| `bus`        | nur bei `mod_event` | Text                    | `forge`                                       | Der Ereignisbus, auf dem die Klasse gesendet wird. Auf dieser Version wird nur `forge` akzeptiert                                                                                                                                                                                                                        |
| `subclasses` | nur bei `mod_event` | Wahrheitswert           | `false`                                       | `true` lässt den Eintrag auch für jede Ereignisklasse laufen, die `class` erweitert                                                                                                                                                                                                                                      |
| `hook`       | nur bei `mod_event` | Objekt                  | keiner                                        | Hört über eine Methode eines anderen Mods statt über ein Forge-Ereignis. Ersetzt `class`; siehe Hooks außerhalb des Loader-Busses unten                                                                                                                                                                                  |
| `when`       | nein                | Objekt                  | keine                                         | Dieselben Bedingungen wie beim `when` eines Dialogs: `advancement`, `dimension`, `scoreAtLeast` mit `objective`, `team`, `data`, `gate` und die übrigen. Geprüft für den Spieler des Ereignisses; ein Ereignis ohne Spieler besteht ein `when` nie                                                                       |
| `runs`       | nein                | Text                    | keiner                                        | Startet für den Spieler: `mypack:name` führt eine Funktion aus, `card:<id>` zeigt eine Karte, `dialog:<id>` öffnet einen Dialog, `command:<line>` führt einen Befehl aus, auch einen Pack-Befehl. Ohne Spieler läuft eine Funktion an der Position des Ereignisses; eine Karte oder ein Dialog wird beim Laden abgelehnt |
| `cancel`     | nein                | Wahrheitswert           | `false`                                       | Stoppt das Ereignis, wo es sich stoppen lässt. Unten ist es pro Ereignis aufgeführt; bei einem, das sich nicht stoppen lässt, wird es ins Log geschrieben und ignoriert                                                                                                                                                  |
| `deny`       | nein                | Text                    | keiner                                        | Wird dem Spieler gezeigt, wenn `when` fehlschlägt, als Zeile in der Meldungsleiste, oder als Karte mit `card:<id>`. Höchstens alle zwei Sekunden pro Eintrag                                                                                                                                                             |

Ein Eintrag mit `script` und `scriptFile` zugleich wird übersprungen und als Fehler ins Log geschrieben. Ein Eintrag braucht mindestens eines von `runs`, `cancel` und einem Skript, sonst wird er übersprungen und ins Log geschrieben. Schlägt `when` fehl, werden `runs`, `cancel` und das Skript alle übersprungen.

Ein `detector_change`-Eintrag, in `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Filterschlüssel:

| Schlüssel     | Wert                                          | Trifft                                                                                                                                          |
| ------------- | --------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | Dimensions-ID oder eine Liste davon           | Die Dimension, in der das Ereignis geschieht                                                                                                    |
| `block`       | Block-ID oder eine `#`-Form                   | Der Block, der gesetzt oder abgebaut wird                                                                                                       |
| `detector`    | Detektorname oder eine Liste davon            | Der `detector`-Name des Blocks, der sich geändert hat                                                                                           |
| `entity`      | Entitäts-ID                                   | Die Entität, um die es im Ereignis geht                                                                                                         |
| `item`        | Item-ID oder eine `#`-Form                    | Das Item in der Haupthand des Spielers, Angreifers oder Platzierers, siehe unten                                                                |
| `biomes`      | Biomname oder eine Liste davon                | Das Biom an der Position des Ereignisses, benannt wie in `biomes` einer Kartenregel                                                             |
| `raid`        | Raid-ID oder eine Liste davon                 | Der Raid, um den es im Ereignis geht, für `raid_start`, `raid_wave` und `raid_end`. Ein Name ohne Namensraum nimmt den Namensraum der Packdatei |
| `caveRegions` | Höhlenregions-Schlüssel oder eine Liste davon | Die Höhlenregion an der Position des Ereignisses. Ein Schlüssel ohne Namensraum nimmt den Namensraum der Packdatei                              |
| `rank`        | Rang-Schlüssel oder eine Liste davon          | Der Rang, den die Entität des Ereignisses trägt, siehe unten. Ein Schlüssel ohne Namensraum nimmt den Namensraum der Packdatei                  |
| `gate`        | Torname oder eine Liste davon                 | Das Tor, um das es im Ereignis geht, für `gate_open`, `gate_unlock` und `gate_refused`                                                          |
| `portal`      | Portalname oder eine Liste davon              | Das Portal, um das es im Ereignis geht, für `portal_lit` und `portal_travel`                                                                    |
| `portway`     | Portwayname oder eine Liste davon             | Der Portway, um den es im Ereignis geht, für `portway_activate` und `portway_travel`                                                            |
| `container`   | Behältername oder eine Liste davon            | Der Pack-Behälter, um den es im Ereignis geht, für `container_open` und `container_close`                                                       |
| `game`        | Spieldateiname oder eine Liste davon          | Das Brettspiel, um das es im Ereignis geht, für `board_move` und `board_end`, benannt wie die Spieldatei, etwa `chess`                          |
| `command`     | Befehlsname                                   | Der Befehlsname, für `command_run`                                                                                                              |
| `advancement` | Fortschritts-ID                               | Die Fortschritts-ID, für `advancement`                                                                                                          |
| `button`      | `left` oder `right`                           | Die Maustaste, für `block_click`                                                                                                                |
| `keybind`     | Tasten-ID, etwa `mypack:board`                | Die gedrückte Tastenbelegung, für `key_press`. Siehe Tastenbelegungs-Dateien                                                                    |
| `stage`       | Stufenname oder eine Liste davon              | Die Stufe, die sich geändert hat, für `stage_change`                                                                                            |
| `change`      | `added` oder `removed`                        | Ob die Stufe hinzugefügt oder entfernt wurde, für `stage_change`                                                                                |

Ein Ereignis ohne Block trifft nie einen `block`-Filter. Ein Eintrag mit einem `block`-Schlüssel bei `entity_hurt`, `entity_spawn`, `entity_despawn` oder `player_login` läuft daher nie.

Der `item`-Filter prüft die Haupthand von:

- dem Angreifer bei `entity_hurt` und `loot_drop`, wobei ein Mob der Angreifer sein kann
- dem Spieler bei `block_break`, `player_login`, `block_harvest` und `weight_tier`
- dem Platzierer bei `block_place`: der Hand, mit der der Spieler den Block platziert hat; ist der Platzierer kein Spieler, die Haupthand des Platzierers
- bei `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` und `trade`: dem Stapel, um den es im Ereignis geht, also dem benutzten, hergestellten, aufgenommenen, fallen gelassenen oder im Handel erhaltenen

Jede Ereignisart bekommt `pos`, `entity`, `player` und `item` neben den unten genannten Werten, damit ein Skript nie wissen muss, für welches Ereignis es läuft. `pos` ist die Position des Ereignisses (der Weltursprung bei `server_tick` und `map_reset`). `entity` ist die Entität, um die es im Ereignis geht, oder `null`. `player` ist diese Entität, wenn sie ein Spieler ist, sonst der Spieler hinter dem Ereignis, etwa der Angreifer oder der Töter, oder `null`. `item` ist der Stapel, den der `item`-Filter prüft, leer wenn keiner da ist. Die unten genannten Werte sind die, die ein Ereignis selbst hinzufügt oder für sich benennt. Ein `mod_event` bekommt dieselben vier von seinem Ereignis.

Ereignisarten:

| Ereignis             | Wann es auslöst                                                                                                                                                                                                                                                                                          | Werte, die das Skript bekommt                                                                                                                                               | `"cancel"` wirkt                                 |
| -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ |
| `block_place`        | Ein Block wird platziert                                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `entity` (der Platzierer)                                                                                                                           | Ja                                               |
| `block_break`        | Ein Spieler baut einen Block ab                                                                                                                                                                                                                                                                          | `rdpl`, `pos`, `state`, `player`                                                                                                                                            | Ja                                               |
| `entity_hurt`        | Eine lebende Entität, Spieler eingeschlossen, nimmt gleich Schaden; nicht eine, die dagegen unverwundbar ist, schon tot ist oder bei Feuerschaden feuerfest ist                                                                                                                                          | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                                        | Ja                                               |
| `entity_spawn`       | Ein Mob erscheint zum ersten Mal in der Welt (keine Spieler)                                                                                                                                                                                                                                             | `rdpl`, `entity`                                                                                                                                                            | Ja, und die Entität erscheint nie                |
| `entity_despawn`     | Ein Mob verschwindet, oder das zeitgesteuerte Entfernen einer Entitätsvariante beendet ihn                                                                                                                                                                                                               | `rdpl`, `entity`                                                                                                                                                            | Nein                                             |
| `entity_tick`        | Alle `every` Ticks (20) für jede geladene Entität, die kein Spieler ist. Filter: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                                          | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                                | Nein                                             |
| `projectile_hit`     | Ein Pfeil, Feuerball oder geworfener Gegenstand trifft eine Entität oder einen Block. `entity` ist das Geschoss, deshalb nennt der Filter `entity` es, etwa `minecraft:arrow`. Filter: `entity`, `dimension`, `biomes`                                                                                   | `rdpl`, `entity` (das Geschoss), `shooter`, `target`, `hit` (`"entity"` oder `"block"`), `pos`, `player` (wenn ein Spieler es abgeschossen hat)                             | Ja, und der Treffer stoppt es                    |
| `player_login`       | Ein Spieler tritt bei                                                                                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_tick`        | Alle `every` Ticks, für jeden Spieler, nach dem Tick                                                                                                                                                                                                                                                     | `rdpl`, `player`, `pos`                                                                                                                                                     | Nein                                             |
| `server_tick`        | Alle `every` Ticks, einmal, nach dem Tick                                                                                                                                                                                                                                                                | `rdpl` (die Oberwelt), `tick` (die Weltzeit)                                                                                                                                | Nein                                             |
| `dimension_change`   | Ein Spieler ist in einer anderen Dimension angekommen                                                                                                                                                                                                                                                    | `rdpl`, `player`, `from`, `to` (Dimensionsnamen wie `minecraft:the_nether`)                                                                                                 | Nein                                             |
| `loot_drop`          | Ein Mob ist gestorben, und seine Beute erscheint gleich                                                                                                                                                                                                                                                  | `rdpl`, `entity`, `attacker`, `damageType` (die Message-ID des Schadenstyps), `drops`                                                                                       | Nein                                             |
| `loot_roll`          | Eine Beutetabelle wird gewürfelt, und ihre Beute erscheint gleich, für eine Truhe, einen Block, ein Mob, einen Angelfang, ein Geschenk, einen Tausch oder eine Grabung. `"cancel"` leert sie                                                                                                             | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                           | Ja, und sie leert die Beute                      |
| `entity_travel`      | Eine Entität wird gleich in eine andere Dimension wechseln                                                                                                                                                                                                                                               | `rdpl`, `entity`, `from`, `to` (Dimensionsnamen wie `minecraft:the_nether`)                                                                                                 | Ja, und die Entität bleibt, wo sie ist           |
| `mod_event`          | Das Ereignis, das `class` nennt, löst auf dem Server aus                                                                                                                                                                                                                                                 | `rdpl`, `event`, `player`                                                                                                                                                   | Ja, wenn dieses Ereignis abgebrochen werden kann |
| `pregen_done`        | Eine Vorgenerierung ist fertig. Eine abgebrochene löst es nicht aus                                                                                                                                                                                                                                      | `rdpl`                                                                                                                                                                      | Nein                                             |
| `map_reset`          | Ein Kartenreset ist abgeschlossen                                                                                                                                                                                                                                                                        | `rdpl`, `swept`                                                                                                                                                             | Nein                                             |
| `firework_burst`     | Eine Rakete eines Items mit `firework` explodiert                                                                                                                                                                                                                                                        | `rdpl`, `firework`, `pos`                                                                                                                                                   | Nein                                             |
| `bell_ring`          | Ein Glockenblock eines Packs wird gleich läuten, durch einen Klick, ein Projektil oder Redstone (`"cancel"` stoppt das Läuten)                                                                                                                                                                           | `rdpl`, `pos`, `state`, `player` (keiner, wenn kein Spieler sie geläutet hat)                                                                                               | Ja, und die Glocke bleibt stumm                  |
| `portal_lit`         | Ein Dimensionsportalrahmen wird entzündet, durch seinen Zünder oder durch eine Flüssigkeit                                                                                                                                                                                                               | `rdpl`, `pos` (der erste Portalblock), `player` (keiner bei einer Flüssigkeit), `portal`                                                                                    | Nein                                             |
| `portal_travel`      | Ein Spieler betritt einen Dimensionsportalblock                                                                                                                                                                                                                                                          | `rdpl`, `pos`, `player`, `portal`                                                                                                                                           | Nein                                             |
| `gate_unlock`        | Ein Tor öffnet sich für einen Spieler, im selben Moment wie `gate_open`                                                                                                                                                                                                                                  | `rdpl`, `player`, `gate`                                                                                                                                                    | Nein                                             |
| `gate_refused`       | Ein Tor weist einen Spieler ab                                                                                                                                                                                                                                                                           | `rdpl`, `player`, `gate`                                                                                                                                                    | Nein                                             |
| `portway_activate`   | Ein Spieler aktiviert einen Portway, indem er ihn rechts anklickt                                                                                                                                                                                                                                        | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                               | Nein                                             |
| `portway_travel`     | Eine Portway-Reise hat alle Prüfungen bestanden und steht unmittelbar bevor                                                                                                                                                                                                                              | `rdpl`, `player`, `from` (der Portway, den sie verlässt, leer bei einem Item), `to` (das Ziel), `portway` (das Ziel), `network`                                             | Ja, die Reise wird abgelehnt                     |
| `board_move`         | Ein Zug wurde auf einem Brettspiel gespielt, von einem Spieler oder vom Computer                                                                                                                                                                                                                         | `rdpl`, `pos`, `player` (der erste online anwesende Halter der Seite, die gezogen hat, leer, wenn der Computer gezogen hat), `board`, `game`, `side`, `from`, `to`, `piece` | Nein                                             |
| `board_end`          | Ein Brettspiel ist beendet, durch ein Ergebnis, eine Aufgabe, eine Einigung oder die Uhr. Ein Brett mit `game board end` zu beenden löst es nicht aus                                                                                                                                                    | `rdpl`, `pos`, `board`, `game`, `winner` (ein Seitenname oder `draw`), `reason`                                                                                             | Nein                                             |
| `container_open`     | Ein Spieler öffnet einen Behälterblock eines Packs                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `player`, `container`                                                                                                                                        | Nein                                             |
| `gate_open`          | Ein Tor öffnet sich für einen Spieler                                                                                                                                                                                                                                                                    | `rdpl`, `player`, `gate`                                                                                                                                                    | Nein                                             |
| `card_show`          | Eine Kartenregel hat einem Spieler ihre Karte gezeigt                                                                                                                                                                                                                                                    | `rdpl`, `player`, `card`                                                                                                                                                    | Nein                                             |
| `hearts_change`      | Einem Spieler wurde eine Herzenbelohnung oder ein Herzenverlust gewährt                                                                                                                                                                                                                                  | `rdpl`, `player`, `reward` (die `id` des Eintrags), `loss`                                                                                                                  | Nein                                             |
| `player_downed`      | Ein Spieler geht zu Boden, statt zu sterben, siehe Going down                                                                                                                                                                                                                                            | `rdpl`, `player`, `by` (die Entität, die den Schlag ausgeteilt hat, oder leer)                                                                                              | Nein                                             |
| `player_revived`     | Ein gefallener Spieler wird von einem Teammitglied wiederbelebt                                                                                                                                                                                                                                          | `rdpl`, `player`, `by` (der Wiederbeleber)                                                                                                                                  | Nein                                             |
| `exposure_level`     | Die Stufe eines Spielers in einer Gefahr ändert sich, nach oben oder unten                                                                                                                                                                                                                               | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                                    | Nein                                             |
| `order_done`         | Ein Arbeitsauftrag ist erfüllt, einmal für jeden Spieler, den er belohnt                                                                                                                                                                                                                                 | `rdpl`, `player`, `sign` (das Wort `sign` des Auftrags)                                                                                                                     | Nein                                             |
| `round_start`        | Eine Runde beginnt, nachdem die Teams platziert sind                                                                                                                                                                                                                                                     | `rdpl`                                                                                                                                                                      | Nein                                             |
| `round_end`          | Eine Runde endet, durch Zeit, Punktestand, einen Gewinner oder einen Reset                                                                                                                                                                                                                               | `rdpl`, `objective` (das beendete Ziel), `winner` (das gewinnende Team oder der angezeigte Name des Spielers, leer, wenn es keinen gibt)                                    | Nein                                             |
| `team_join`          | Ein Spieler tritt einem Team bei, durch einen Befehl, eine Karte, eine Auswahl oder eine Ziehung                                                                                                                                                                                                         | `rdpl`, `player`, `team` (der Name des Teams), `teamName` (sein angezeigter Name)                                                                                           | Nein                                             |
| `team_leave`         | Ein Spieler verlässt ein Team, auch wenn er zu einem anderen wechselt                                                                                                                                                                                                                                    | `rdpl`, `player`, `team` (der Name des Teams), `teamName` (sein angezeigter Name)                                                                                           | Nein                                             |
| `intro_done`         | Ein Spieler hat das Welt-Intro beendet                                                                                                                                                                                                                                                                   | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_logout`      | Ein Spieler verlässt das Spiel                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_respawn`     | Ein Spieler ist wieder erschienen                                                                                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                                            | Nein                                             |
| `player_death`       | Ein Spieler stirbt gerade                                                                                                                                                                                                                                                                                | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                                  | Nein                                             |
| `entity_death`       | Eine lebende Entität, die kein Spieler ist, stirbt gerade                                                                                                                                                                                                                                                | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                                  | Nein                                             |
| `entity_phase`       | Eine Entitätsvariante wechselt in eine andere Gesundheitsphase oder zurück zu ihrer Basis, siehe Phases. Löst bei einem Spieler nicht aus                                                                                                                                                                | `rdpl`, `entity`, `from`, `to` (Phasennummern, `0` für die Basis)                                                                                                           | Nein                                             |
| `block_interact`     | Ein Spieler klickt einen Block rechts an                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                          | Ja                                               |
| `item_use`           | Ein Spieler klickt mit einem Item rechts, in der Luft oder auf einen Block. Ein Klick auf einen Block kann es für den Block und noch einmal für das Item auslösen                                                                                                                                        | `rdpl`, `pos` (null bei einem Klick in die Luft), `player`, `item`, `hand`, und `state`, wenn ein Block angeklickt wurde                                                    | Ja                                               |
| `block_click`        | Ein Spieler klickt einen Block links oder rechts an (`"cancel"` stoppt es)                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                          | Ja                                               |
| `entity_interact`    | Ein Spieler klickt eine Entität rechts an (`"cancel"` stoppt es)                                                                                                                                                                                                                                         | `rdpl`, `entity`, `player`, `hand`                                                                                                                                          | Ja                                               |
| `chat`               | Ein Spieler schickt eine Chatnachricht. Ein Skript, das den Text `"cancel"` zurückgibt, bricht die Nachricht ab; jeder andere Text, den es zurückgibt, ersetzt die Nachricht                                                                                                                             | `rdpl`, `player`, `message`                                                                                                                                                 | Ja                                               |
| `command_run`        | Ein Befehl soll gleich laufen (`"cancel"` stoppt ihn)                                                                                                                                                                                                                                                    | `rdpl`, `command`, `args`, `sender`, `player` (wenn ein Spieler ihn geschickt hat)                                                                                          | Ja                                               |
| `explosion`          | Eine Explosion bricht gleich Blöcke ab. `"cancel"` behält die Blöcke; Entitäten werden trotzdem verletzt                                                                                                                                                                                                 | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                           | Ja                                               |
| `advancement`        | Ein Spieler erreicht einen Fortschritt                                                                                                                                                                                                                                                                   | `rdpl`, `player`, `id`                                                                                                                                                      | Nein                                             |
| `container_close`    | Ein Spieler schließt einen Behälterblock eines Packs                                                                                                                                                                                                                                                     | `rdpl`, `pos`, `player`, `container`                                                                                                                                        | Nein                                             |
| `inventory_change`   | Ein Platz im Inventar eines Spielers ändert sich. Während ein Fenster wie eine Truhe offen ist, wird die Änderung gemeldet, wenn es schließt                                                                                                                                                             | `rdpl`, `player`, `slot`, `item`                                                                                                                                            | Nein                                             |
| `server_started`     | Der Server ist gestartet                                                                                                                                                                                                                                                                                 | `rdpl` (die Oberwelt)                                                                                                                                                       | Nein                                             |
| `server_stopping`    | Der Server wird gleich angehalten                                                                                                                                                                                                                                                                        | `rdpl` (die Oberwelt)                                                                                                                                                       | Nein                                             |
| `level_tick`         | Alle `every` Ticks (20), in jeder Dimension                                                                                                                                                                                                                                                              | `rdpl`, `tick`, `dimension`                                                                                                                                                 | Nein                                             |
| `detector_change`    | Ein Packblock mit einem `detector`-Schlüssel sieht, wie sein Redstone-Strom an- oder ausgeht. Filter: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                          | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                               | Nein                                             |
| `block_random_tick`  | Ein Block erhält einen Zufallstick                                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`                                                                                                                                                      | Nein                                             |
| `block_fall_start`   | Ein Block beginnt zu fallen                                                                                                                                                                                                                                                                              | `rdpl`, `pos`, `state`, `entity`                                                                                                                                            | Nein                                             |
| `block_fall_end`     | Ein fallender Block landet und wird an seiner Landestelle platziert. Er löst es nicht aus, wenn der Block stattdessen zerbricht                                                                                                                                                                          | `rdpl`, `pos`, `state`, `entity`                                                                                                                                            | Nein                                             |
| `block_pick`         | Ein kreativer Spieler wählt einen Block mit der mittleren Maustaste                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                                    | Nein                                             |
| `item_consume`       | Ein Spieler beendet die Benutzung eines Items, etwa Essen oder Trinken                                                                                                                                                                                                                                   | `rdpl`, `player`, `item`                                                                                                                                                    | Nein                                             |
| `item_craft`         | Ein Spieler nimmt einen hergestellten oder geschmolzenen Gegenstand aus einem Werkstattraster oder einem Ofen                                                                                                                                                                                            | `rdpl`, `player`, `item`, `source` (`"craft"` oder `"smelt"`)                                                                                                               | Nein                                             |
| `item_pickup`        | Ein Spieler hebt ein liegendes Item auf                                                                                                                                                                                                                                                                  | `rdpl`, `player`, `item`                                                                                                                                                    | Nein                                             |
| `item_toss`          | Ein Spieler wirft ein Item weg                                                                                                                                                                                                                                                                           | `rdpl`, `player`, `item`                                                                                                                                                    | Nein                                             |
| `block_harvest`      | Ein Spieler erntet eine reife Pflanze per Rechtsklick, siehe Rechtsklick-Ernte                                                                                                                                                                                                                           | `rdpl`, `pos`, `state` (die Pflanze, bevor sie geerntet wurde), `player`, `fortune`, `replant`                                                                              | Nein                                             |
| `trade`              | Ein Spieler schließt einen Dorfbewohner-Handel ab                                                                                                                                                                                                                                                        | `rdpl`, `entity` (der Dorfbewohner), `player`, `item` (was der Spieler bekommen hat), `bought`, `boughtSecond`, `sold` (Item-Stapel des Handels)                            | Nein                                             |
| `weight_tier`        | Das getragene Gewicht eines Spielers wechselt in eine andere Stufe der Item-Gewichtsregel oder fällt aus jeder Stufe heraus                                                                                                                                                                              | `rdpl`, `player`, `from`, `to` (Stufennummern ab `0` gezählt, `-1` für keine Stufe)                                                                                         | Nein                                             |
| `structure_place`    | Eine Struktur aus einem Pack wird in die Welt geschrieben: eine Strukturkarte, ein Verlies oder ein Dorfgrundstück. Es feuert einmal für jede Struktur, im Chunk, der ihren Ursprung enthält, und läuft, während die Welt erzeugt wird                                                                   | `rdpl`, `pos` (der Ursprung der Struktur), `id` (der Schlüssel der Struktur), `dimension`                                                                                   | Nein                                             |
| `structure_respawn`  | Eine wiedererscheinende Struktur wurde zurückgesetzt (ihre `respawn`-Regel lief)                                                                                                                                                                                                                         | `rdpl`, `pos` (der Ursprung der Struktur), `id` (der Schlüssel der Struktur), `dimension`                                                                                   | Nein                                             |
| `raid_start`         | Ein Raid beginnt, ohne Spieler                                                                                                                                                                                                                                                                           | `rdpl`, `raid` (die Raid-ID), `waves` (wie viele Wellen er hat)                                                                                                             | Nein                                             |
| `raid_wave`          | Eine Welle eines Raids trifft ein, ohne Spieler                                                                                                                                                                                                                                                          | `rdpl`, `raid`, `wave` (die Welle, die eingetroffen ist), `waves`                                                                                                           | Nein                                             |
| `raid_end`           | Ein Raid endet, gewonnen oder verloren, ohne Spieler                                                                                                                                                                                                                                                     | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` bei einem Sieg)                                                                                                              | Nein                                             |
| `dialog_pick`        | Ein Spieler wählt eine Antwort, nachdem ihre `sets`, `runs`, `card` und `loot` gelaufen sind, bevor das Gespräch zu seinem nächsten Knoten weitergeht                                                                                                                                                    | `rdpl`, `dialog`, `node`, `reply` (die gewählte Nummer), `text` (der Text der Antwort)                                                                                      | Nein                                             |
| `dialog_end`         | Ein Gespräch endet, nachdem seine Funktion `closes` gelaufen ist                                                                                                                                                                                                                                         | `rdpl`, `dialog`, `node`                                                                                                                                                    | Nein                                             |
| `environment_change` | Eine Umgebung wird in einer Dimension an- oder ausgeschaltet, durch einen Befehl oder eine Jahreszeit. Das Laden einer gespeicherten Welt löst es nie aus                                                                                                                                                | `rdpl`, `dimension`, `environment` (die erste Umgebung, die angeschaltet wurde, oder leer), `entered` und `left` (Listen von Namen), `pos` (der Spawn-Punkt der Dimension)  | Nein                                             |
| `dice_roll`          | Ein Wurf von `/rdplserver game` oder eines Items, das `rolls` hat, wird bekanntgegeben, nachdem seine Kartenregeln gelaufen sind                                                                                                                                                                         | `rdpl`, `pos`, `player` (keiner für die Konsole oder einen Befehlsblock), `what`, `total`                                                                                   | Nein                                             |
| `key_press`          | Ein Spieler drückt eine Tastenbelegung eines Packs, nachdem deren `runs` gestartet ist. Zuerst greift die `cooldown` der Tastenbelegung, daher feuert ein Druck innerhalb davon nichts. Siehe Tastenbelegungs-Dateien                                                                                    | `rdpl`, `player`, `keybind` (die ID der Tastenbelegung)                                                                                                                     | Nein                                             |
| `stage_change`       | Einem Spieler wird eine Stufe hinzugefügt oder von ihm entfernt, durch einen Befehl, ein Skript oder einen anderen Mod, auf den Stufen-Tags eines Packs oder auf GameStages, wenn es vorhanden ist. Es feuert für jede echte Änderung: eine Stufe hinzuzufügen, die der Spieler schon hat, feuert nichts | `rdpl`, `player`, `stage` (der Stufenname), `change` (`"added"` oder `"removed"`), `added` (`true` bei einer hinzugefügten Stufe)                                           | Nein                                             |
| `air_click`          | Ein Spieler klickt links ins Leere: der Arm schwingt ohne Block- und ohne Entitätstreffer. Es feuert nur für die Haupthand, nie wenn im selben Tick eine Entität oder ein Block getroffen wurde, nie wenn der Server einen Block in der Reichweite des Spielers findet, und nie für einen Zuschauer      | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                               | Nein                                             |

Ein Skript, dessen Endwert der Text `"cancel"` ist, bricht das Ereignis ab, überall dort, wo die Tabelle sagt, dass es wirkt. Ein Ereignis, das eine Zonenregel oder ein anderer Mod schon abgebrochen hat, erreicht nie ein Skript. `entity_despawn` feuert nicht bei Abschüssen, beim Entladen von Chunks oder bei `/kill`.

Die neuen Arten lesen nur einige Filterschlüssel:

- `player_tick`, `dimension_change`, `chat` und `inventory_change` lesen `dimension`, `item`, `biomes` und `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done` und `dice_roll` lesen `dimension`, `entity`, `item`, `rank`, `biomes` und `caveRegions`.
- `loot_roll` liest `dimension`, `entity`, `table` und `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` und `entity_despawn` lesen jeden Schlüssel.
- `block_click` liest `dimension`, `block`, `item`, `biomes`, `caveRegions` und `button`.
- `block_random_tick`, `block_fall_start` und `block_fall_end` lesen `dimension`, `block`, `biomes` und `caveRegions`; `block_pick` liest `dimension`, `block`, `item` und `biomes`.
- `bell_ring` liest `dimension` und `block`.
- `entity_tick` und `explosion` lesen `dimension`, `entity`, `biomes` und `caveRegions`; `projectile_hit` liest `dimension`, `entity` und `biomes`, wobei `entity` das Geschoss nennt.
- `structure_place`, `structure_respawn` und `firework_burst` lesen `dimension`, `biomes` und `caveRegions`; `environment_change` und `level_tick` lesen `dimension`.
- `raid_start`, `raid_wave` und `raid_end` lesen `dimension` und `raid`.
- `gate_open`, `gate_unlock` und `gate_refused` lesen `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` und `gate`. `portal_lit` und `portal_travel` lesen dasselbe mit `portal`, `portway_activate` und `portway_travel` mit `portway`, und `container_open` mit `container`. `container_close` liest nur `container`.
- `board_move` und `board_end` lesen `dimension` und `game`; `command_run` liest `dimension` und `command`; `advancement` liest `dimension` und `advancement`.
- `mod_event` liest `dimension` und `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` und die Skriptereignisse, die ein Pack selbst benennt, lesen keinen Filterschlüssel.
- `key_press` liest `dimension` und `keybind`.
- `stage_change` liest `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` und `change`.
- `air_click` liest `dimension`, `item`, `biomes` und `caveRegions`.

`rank` nimmt den Schlüssel einer Rang-Definition oder eine Liste von Schlüsseln und trifft, wenn die Entität, um die es im Ereignis geht, einen dieser Ränge trägt. Ein Schlüssel ohne Namensraum nimmt den Namensraum der Packdatei, in der der Filter steht. Ereignisse, deren Entität keinen Rang hat, treffen nie einen Filter mit `rank`. `rdpl.rank(entity)` gibt einem Skript denselben Schlüssel als Text, oder einen leeren Text für eine Entität ohne Rang.

Ein Filterschlüssel, den ein Ereignis nicht liest, überspringt den Eintrag, und das Log sagt `the <event> event does not read the filter key '<key>', skipping the entry`.

Hinweise zu den Filterschlüsseln und zum Timing:

- `entity` nimmt IDs, die Arten `#monster`, `#creature`, `#ambient` und `#water_creature` sowie ein Entitätstyp-Tag mit Namensraum, etwa `#minecraft:skeletons`.
- Bei `loot_drop` ist `entity` das Mob, das gestorben ist, und `item` ist, was sein Töter hält. Bei `entity_travel` ist `entity` der Reisende.
- `loot_roll` feuert einmal für jeden Wurf einer Beutetabelle, nach den Drops deaktivierter Items und den Einträgen, die eine Beuteentfernung streicht. Es feuert für jede Tabelle, die über den Tabellenaufruf des Spiels gewürfelt wird, auch die Sterbetabelle eines Mobs, daher löst ein Mobtod sowohl `loot_drop` als auch `loot_roll` aus. `entity` ist das Mob, zu dem die Tabelle gehört, und bei einer Truhe leer. `player` ist der Spieler, der das Mob getötet oder die Truhe geöffnet hat, und leer, wenn kein Spieler den Wurf ausgelöst hat. `pos` ist die Position des Mobs, sonst die des Spielers, sonst der Weltursprung.
- `table` und `targetType` nehmen einen Wert oder eine Liste. `table` trifft die volle ID (`shrine:chests/vault`) oder die ID ohne ihren Namensraum (`chests/vault`).
- Ein `loot_roll`-Skript feuert nicht erneut für einen Wurf, den seine eigenen Befehle auslösen.
- `player_tick` und `server_tick` laufen alle 20 Ticks, sofern `every` nichts anderes sagt.
- Ein abgebrochenes `projectile_hit` lässt das Projektil weiterfliegen: Es wird nicht entfernt, verursacht keinen Schaden und bleibt nicht stecken. Der Eintrag läuft einmal für jede Entität oder jeden Block, den das Projektil durchquert; spätere Ticks innerhalb desselben Ziels werden abgebrochen, ohne ihn erneut auszuführen. Eine dicke Wand führt ihn einmal für jeden Block aus, den das Projektil durchquert.
- `server_tick` läuft einmal pro Intervall für den ganzen Server, nach der Uhr der Oberwelt, und hat keinen Spieler.
- `detector_change` löst am Ende des Welt-Ticks aus, nachdem sich der `powered`-Zustand des Blocks geändert hat. `state` ist der Zustand des Detektors nach dem Umschalten, und `powered` ist der neue Wert. Es hat keinen Spieler und kann nicht abgebrochen werden, daher wird ein `runs`, das einen Spieler braucht, abgelehnt. Ein Detektor, der neben einer Stromquelle platziert wird, löst für den Strom, den er bereits hatte, nicht aus.

Ein Skript einer neuen Art (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`), das fehlschlägt oder die Zeitgrenze überschreitet, wird bis zum nächsten Neuladen abgeschaltet, und das Log sagt `Script <name> is turned off until the next reload`. Skripte der älteren Arten laufen weiter.

In einem `loot_drop`-Skript ist `drops` die Liste dessen, was das Mob fallen lässt:

- `drops.size()` gibt die Anzahl der Stapel zurück.
- `drops.stack(index)` gibt den Itemstapel an diesem Index zurück.
- `drops.remove(index)` entfernt den Stapel an diesem Index.
- `drops.clear()` entfernt alle Stapel.
- `drops.add(item, count)` fügt einen Stapel hinzu, der dort erscheint, wo das Mob starb.

Ein Skript kann höchstens 32 Stapel pro Tod hinzufügen. Mehr wirft einen Fehler mit der Meldung `A loot_drop script can add at most 32 stacks`. Ein unbekanntes Item oder eine Anzahl unter 1 wirft einen Fehler mit der Meldung `Unknown item`. Beide stoppen das Skript wie jeden anderen Skriptfehler.

`drops`, in `loot_roll`, ist die Liste, die die Tabelle gewürfelt hat, und sie hat dieselben Methoden. Die Grenze von 32 Stapeln gilt je Wurf, und der Fehler lautet `A loot_roll script can add at most 32 stacks`.

`targetType` ist `chest`, `block`, `entity`, `fishing`, `gift`, `barter` oder `archaeology`, aus dem Anfang des Pfads der gewürfelten Tabelle genommen. Eine Tabelle mit einem anderen Pfad hat den Typ `other`.

`mod_event` lässt ein Skript auf ein Ereignis eines anderen Mods hören, oder auf eines des Spiels selbst, über seinen Klassennamen. Trage den vollständigen Klassennamen in `class` ein. RDPL protokolliert das Problem und ignoriert den Eintrag in diesen Fällen:

- `class` fehlt: `a mod_event needs a class`
- Es gibt keine solche Klasse: `the class <name> was not found`
- Die Klasse ist keine Ereignisklasse, auf die man hören kann: `the class <name> is not a Forge event`
- `bus` nennt keinen bekannten Bus: `the bus <bus> is not known, use one of forge, ignoring it`.
- Die Klasse ist abstrakt, und `subclasses` ist nicht `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Jedes Ereignis, das ein Skript hören kann, wird auf dem `forge`-Bus gesendet. Eine Klasse, die auf dem Mod-Bus gesendet wird (eine, die `IModBusEvent` implementiert, etwa `ModConfigEvent$Loading`), läuft während des Ladens des Spiels, bevor die Packs gelesen werden, daher warnt das Log `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Jeder erhaltene Eintrag schreibt die Zeile `mod_event hears <name> on the forge bus`, damit das Log zeigt, was jeder Eintrag hört.

Nur diese genaue Klasse zählt, es sei denn, `subclasses` ist `true`. Mit ihm löst ein Ereignis jeder Klasse, die `class` erweitert, das Skript ebenfalls aus, und die Log-Zeile endet mit `, and every event that extends it`.

Das Skript läuft nur im Server-Thread, in der Welt der Entität oder des Ereignisses, oder in der Oberwelt, wenn das Ereignis keines von beiden hat. Löst das Skript selbst ein weiteres Ereignis derselben Klasse aus, startet dieses das Skript nicht erneut.

Das Skript bekommt `rdpl`, `event` (das Ereignisobjekt) und `player` (den Spieler, um den es im Ereignis geht, oder `null`). `every` und die anderen Schlüssel wirken wie bei jedem Ereignis. Ein Ergebnis `"cancel"` bricht das Ereignis ab, wenn es abgebrochen werden kann.

#### Hooks außerhalb des Loader-Busses

Manche Mods haben ihren eigenen Ereignisbus und senden nie an Forge. Ein `mod_event`-Eintrag mit `hook` statt `class` registriert einen Listener auf diesem Bus, über eine Methode, die der Mod dafür anbietet, und führt das Skript jedes Mal aus, wenn der Mod den Listener aufruft.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Schlüssel | Pflicht | Wert | Was er tut                                                                                                                                                                                     |
| --------- | ------- | ---- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`   | ja      | Text | Der volle Name der Klasse, die die Methode enthält, oder der Klasse, die `field` enthält                                                                                                       |
| `field`   | nein    | Text | Ein statisches Feld von `class`, dessen Wert das Objekt ist, auf dem die Methode aufgerufen wird. Weglassen, wenn die Methode statisch ist                                                     |
| `method`  | ja      | Text | Die Methode, die den Listener annimmt. Sie muss genau einen Parameter nehmen, und dieser Parameter muss eine Schnittstelle sein. Eine von mehreren Überladungen nennst du als `register(Type)` |

Der Eintrag nimmt `hook` oder `class`, nie beides, und `hook` wird nur für ein `mod_event` gelesen. `every`, `filter` mit `dimension` und `rank` und die anderen Schlüssel funktionieren wie bei jedem `mod_event`. Das Skript bekommt `args`, die Liste der Argumente, die der Mod dem Listener übergeben hat, und `rdpl`. Es bekommt außerdem `player`, wenn eines der Argumente ein Spieler ist. Ein `"cancel"`-Ergebnis geht nur dann an den Mod zurück, wenn die Listener-Methode einen Wahrheitswert zurückgibt.

Ruft der Mod den Listener auf dem Server-Thread auf, läuft das Skript sofort. Ein Aufruf vom Client-Hauptthread wird verworfen. Ein Aufruf von einem anderen Thread, während ein Server läuft, wird in eine Warteschlange mit 256 Plätzen gestellt, die der nächste Server-Tick abarbeitet, und der Mod bekommt sofort den Nullwert zurück. Ist die Warteschlange voll, werden neue Aufrufe verworfen. Ohne laufenden Server wird der Aufruf verworfen.

Eine Klasse, die noch nicht geladen ist, oder ein Feld, das vor dem Serverstart noch keinen Wert hat, ist kein Fehler: Der Eintrag wartet und wird einmal erneut versucht, wenn der Server gestartet ist. Bei einem Neuladen nach dem Serverstart wird derselbe Fall sofort abgelehnt. Ein Neuladen registriert keinen zweiten Listener für einen Hook, der schon einen hat.

| Fall                                      | Zeile                                                                                                          |
| ----------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| Vor dem Serverstart nicht bereit          | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                        |
| Listener registriert, nur beim ersten Mal | `<id>: mod_event hook registered one listener through <key>`                                                   |
| Eintrag geladen, bei jedem Laden          | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                   |
| Klasse fehlt                              | `<id>: hook class <class> was not found, ignoring it`                                                          |
| Feld fehlt                                | `<id>: hook field <field> was not found in <class>, ignoring it`                                               |
| Feld nicht lesbar                         | `<id>: hook field <field> could not be read: <error>, ignoring it`                                             |
| Feld leer                                 | `<id>: hook field <field> of <class> has no value, ignoring it`                                                |
| Methode fehlt                             | `<id>: hook method <method> was not found in <class>, ignoring it`                                             |
| Mehrere Überladungen                      | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`             |
| Nicht statisch, kein Feld                 | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                            |
| Falsche Parameteranzahl                   | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                        |
| Parameter ist keine Schnittstelle         | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                    |
| Aufruf des Mods fehlgeschlagen            | `<id>: the mod_event hook call <key> failed: <error>`                                                          |
| `hook` bei einer anderen Ereignisart      | `<id>: hook is only read for a mod_event, ignoring the entry`                                                  |
| `hook` und `class` zusammen               | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                             |
| `class` oder `method` fehlt               | `<id>: a hook needs a class and a method, ignoring it`                                                         |
| Warteschlange voll                        | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, einmal pro Schwall |

In diesen Zeilen ist `<id>` der Pack-Namespace und die Eintragsdatei, und `<key>` ist die Klasse, das Feld falls vorhanden und die Methode, geschrieben als `class.field#method`, etwa `mymod.api.MyBus.INSTANCE#register`.

#### Nachrichten vom Client

Ein Client-Skript schickt dem Server eine Nachricht mit `rdpl.send(name, values)`, und ein Skript-Ereigniseintrag namens `pack:<name>` mit `"from": "client"` empfängt sie. Der Server hört nur auf das, was der Eintrag annimmt.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

Auf dem Client schickt `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` sie. Der Name ist `<namespace>:<path>` in Kleinbuchstaben, und das `event` des Eintrags ist `pack:` und dieser Name.

| Schlüssel | Pflicht         | Wert                   | Standard | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------- | --------------- | ---------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | nein            | `server` oder `client` | `server` | `client` lässt den Eintrag Nachrichten von Clients hören, und nur diese: ein `pack:`-Ereignis, das ein Server-Skript auslöst, erreicht ihn nie. Wird nur bei einem `pack:`-Ereignis gelesen. Jeder andere Wert wird protokolliert, und der Eintrag wird ignoriert                                                                                                                                                                     |
| `accepts` | `from` `client` | Objekt                 | keiner   | Die Werte, die die Nachricht enthalten darf, eine Regel je Name. Eine Liste sind die erlaubten Texte oder Zahlen. `{ "min": 1, "max": 5 }` ist eine Zahl in diesem Bereich. `{ "length": 40 }` ist Text mit höchstens so vielen Zeichen. Jeder genannte Wert muss vorhanden sein, und jeder andere Wert verwirft die ganze Nachricht. Wird nur für einen Eintrag mit `from` `client` gelesen, und ohne ihn wird der Eintrag ignoriert |
| `every`   | nein            | Ganzzahl, Ticks        | `1`      | Bei einem Eintrag mit `from` `client` die kürzeste Zeit zwischen zwei Nachrichten dieses Namens von einem Spieler. Eine Nachricht, die früher kommt, wird ohne Protokollzeile verworfen                                                                                                                                                                                                                                               |

Das Skript des Eintrags läuft auf dem Server für den sendenden Spieler. Es bekommt `rdpl`, `player`, `pos` (der Block, in dem der Spieler steht) und `message`, ein Objekt mit den geprüften Werten. Sie werden nie in die anderen Namen übernommen, sodass ein Client `rdpl` oder `player` nicht überschreiben kann. `runs`, `when`, `cancel` und `deny` des Eintrags wirken wie bei jedem Eintrag.

Eine Nachricht enthält ein flaches Objekt aus Text, Zahlen und `true` oder `false`, höchstens 2048 Byte JSON, unter einem Namen von höchstens 96 Zeichen. `rdpl.send` lehnt einen schlechten Namen, einen verschachtelten Wert oder zu viel Text als Skriptfehler ab und sendet nichts. Der Server verwirft eine Nachricht ohne passenden Eintrag, eine, die die `accepts`-Regeln nicht besteht, oder eine, die fehlerhaft oder zu groß ist. Ein Verwurf wird einmal je Name und Grund bis zum nächsten Neuladen protokolliert:

`Client message '<name>' from <player> dropped: <reason>`

Der Grund ist `no entry`, `not accepted` oder `malformed`. Ein Eintrag mit unbekanntem `from`, ein `from` `client` ohne `accepts` oder ein Name, der nicht `pack:` ist, oder ein `accepts` bei einem Eintrag, der nicht `from` `client` ist, wird protokolliert und ignoriert. Eine fehlerhafte Regel in `accepts` ignoriert den Eintrag ebenfalls.

### Tastenbelegungs-Dateien

`data/<namespace>/keybinds/*.json` (RDPL-Client)

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Datei deklariert eine Taste. Der Client trägt sie unter ihrer `category` in den Steuerungsbildschirm ein.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Drückt der Spieler die Taste, schickt der Client nur die ID der Tastenbelegung an den Server. Der Server startet dann `runs` für diesen Spieler, falls vorhanden, und löst jeden `key_press`-Eintrag der Tastenbelegung aus. Beides wartet auf `cooldown`, in Ticks gezählt und auf dem Client wie auf dem Server geprüft. Der Client kann nur sagen, welche deklarierte Taste gedrückt wurde, daher braucht eine Tastenbelegung kein Client-Skript und keine Liste erlaubter Werte.

Die ID der Tastenbelegung ist ihr Namensraum und Dateiname ohne `.json`, etwa `mypack:board`. Ein `key_press`-Eintrag nennt sie mit dem Filterschlüssel `keybind`.

`command` gibt Vanilla-Clients dieselbe Aktion über einen Pack-Befehl: Ihn auszuführen tut, was ein Druck tut, mit derselben Abklingzeit, derselben Funktion und demselben `key_press`-Eintrag. Der Befehl erscheint nach `/reload` oder einem Neustart, nicht allein nach `/rdplserver reload`.

Eine Tastenbelegung ist ein Merkmal des RDPL-Clients, wie eine Textur, daher bekommt ein Vanilla-Client die Taste nicht. Eine Tastenbelegungsdatei, die bei laufendem Spiel hinzukommt oder wegfällt, braucht einen Neustart.

| Schlüssel  | Pflicht | Wert             | Standard | Was er macht                                                                                                                                                                                                                                                                 |
| ---------- | ------- | ---------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | ja      | Tastenname       | keine    | Ein Tastenname aus Vanilla, etwa `key.keyboard.g` oder `key.mouse.left`; auch Maustasten funktionieren. Ein unbekannter Name wird geloggt, und die Taste wird nicht registriert                                                                                              |
| `name`     | ja      | Text             | keine    | Die Beschriftung im Steuerungsbildschirm. Ein Sprachschlüssel wie `key.mypack.board` wird dort übersetzt, Klartext wird wie geschrieben gezeigt. Ein Name mit Doppelpunkt oder einer, die schon eine andere Tastenbelegung nutzt, wird geloggt, und die Datei wird ignoriert |
| `category` | nein    | Text             | `RDPL`   | Die Gruppe, unter der die Taste im Steuerungsbildschirm steht                                                                                                                                                                                                                |
| `runs`     | nein    | Text             | keine    | Wird bei einem Druck für den Spieler gestartet, in den Formen, die `runs` eines Skriptereignisses nimmt: `card:<id>`, `dialog:<id>`, `command:<line>` oder eine Funktion                                                                                                     |
| `cooldown` | nein    | ganze Ticks      | `0`      | Die kürzeste Zeit zwischen zwei Tastendrücken. Ein Wert unter `0` zählt als `0`                                                                                                                                                                                              |
| `command`  | nein    | Kleinbuchstaben  | keine    | Ein Pack-Befehl mit diesem Namen, aus Kleinbuchstaben, Ziffern und Unterstrichen. Er braucht ein `runs`, das eine Funktion ist. Sonst wird der Befehl geloggt und verworfen, und die Tastenbelegung funktioniert trotzdem                                                    |
| `requires` | nein    | Liste von Texten | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                       |

Eine Datei ohne `key` oder ohne `name` wird geloggt und ignoriert.

### Mod-Namen-Dateien

`<namespace>/mod_names/*.json` (RDPL-Client)

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Datei benennt einen geladenen Mod um: seinen Eintrag in der Forge-Modliste und die Mod-Namenszeile, die JEI und HWYLA in Item-Tooltips zeigen. Beide zeigen denselben Namen.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Schlüssel     | Pflicht          | Wert             | Standard | Was er macht                                                                                           |
| ------------- | ---------------- | ---------------- | -------- | ------------------------------------------------------------------------------------------------------ |
| `mod`         | ja               | Mod-ID           | keine    | Der umzubenennende Mod. Eine Datei ohne `mod` wird geloggt und ignoriert                               |
| `name`        | eines der beiden | Text             | keine    | Der neue Name des Mods                                                                                 |
| `description` | eines der beiden | Text             | keine    | Die neue Beschreibung des Mods in der Modliste                                                         |
| `requires`    | nein             | Liste von Texten | keine    | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition |

Eine Datei braucht mindestens eines von `name` und `description`. Ein Mod, der nicht geladen ist, wird mit einer Logzeile ignoriert, und wenn zwei Dateien denselben Mod nennen, ersetzt die spätere die frühere. Mod-Namen-Dateien sind ein Feature des RDPL-Clients, deshalb sind sie aus, wenn die Option `vanillaClients` der Server-Konfiguration an ist.

### HUD-Dateien

`data/<namespace>/hud/*.json` (RDPL-Client)

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Datei zeichnet eine Reihe von Teilen auf die HUD im Spiel. Der Client zeichnet sie aus synchronisierten Werten, die der Server schickt, daher bewegt ein Serverskript, das einen synchronisierten Wert setzt, den Balken. Dafür läuft kein Skript auf dem Client, es sei denn, ein Teil ist vom Typ `script`, siehe [HUD-Skripte](#hud-skripte).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

Die Teile stehen in einer Reihe, von links nach rechts, mit einem kleinen Abstand dazwischen. Eine `line` braucht keinen Platz in der Reihe. Die Schlüssel `x` und `y` jedes Teils verschieben es von seinem Platz. Das `offset` der Datei verschiebt die ganze Reihe von ihrem Anker. Ein nicht brauchbares Teil wird geloggt und übersprungen, und eine Datei ohne brauchbares Teil wird geloggt und ignoriert.

In `value` und `max` liest ein `{name}`, das den ganzen Wert ausmacht, die synchronisierte Zahl dieses Namens. In `text` wird `{name}` durch den synchronisierten Wert ersetzt, und `{name|fallback}` zeigt den Ersatz, solange nichts gesetzt ist.

Vier Werte sind eingebaut, und ein Teil liest sie über ihren Namen in `value`, `max` und `text` wie einen synchronisierten Wert. Die `show`-Prüfungen der Datei sehen sie nicht:

| Name            | Wert                                                                                                                                      |
| --------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `screen_width`  | Die Breite des Bildschirms in GUI-skalierten Pixeln                                                                                       |
| `screen_height` | Die Höhe des Bildschirms in GUI-skalierten Pixeln                                                                                         |
| `mouse_x`       | Die waagerechte Stelle der Maus in GUI-skalierten Pixeln. Ist kein Bildschirm offen, liest die Maus die Mitte des Bildschirms             |
| `mouse_y`       | Die senkrechte Stelle der Maus in GUI-skalierten Pixeln, von oben gezählt. Ist kein Bildschirm offen, liest sie die Mitte des Bildschirms |

Ein synchronisierter Wert mit demselben Namen erscheint nie: das eingebaute gewinnt.

Dateischlüssel:

| Schlüssel  | Pflicht | Wert                                                                                                   | Standard   | Was er macht                                                                                                   |
| ---------- | ------- | ------------------------------------------------------------------------------------------------------ | ---------- | -------------------------------------------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Texten                                                                                       | keine      | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen                                   |
| `anchor`   | nein    | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` oder `bottom_right` | `top_left` | Wo die Reihe auf dem Bildschirm sitzt. Jeder andere Wert wird geloggt, und die Datei wird ignoriert            |
| `offset`   | nein    | `[x, y]`, zwei ganze Zahlen                                                                            | `[0, 0]`   | Verschiebt die Reihe von ihrem Anker, in Pixeln. Jede andere Anzahl wird geloggt, und die Datei wird ignoriert |
| `show`     | nein    | Objekt                                                                                                 | immer      | Wann die Reihe gezeigt wird, mit den Anzeigeschlüsseln unten                                                   |
| `parts`    | ja      | Liste von Objekten                                                                                     | keine      | Die Teile, von links nach rechts gezeichnet. Siehe die Teilschlüssel unten                                     |

Anzeigeschlüssel. Ohne `show` wird die Reihe immer gezeigt, und jeder Schlüssel wird beim Zeichnen der Reihe geprüft:

| Schlüssel  | Pflicht | Wert                               | Standard | Was er macht                                                                                                                                                                    |
| ---------- | ------- | ---------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | nein    | Name eines synchronisierten Werts  | keine    | Der synchronisierte Wert, den die Schlüssel unten prüfen. Ohne `synced` prüfen sie nichts                                                                                       |
| `is`       | nein    | Text, Zahl oder true/false         | keine    | Mit `synced`: der Wert muss dem gleich sein                                                                                                                                     |
| `isNot`    | nein    | Text, Zahl oder true/false         | keine    | Mit `synced`: der Wert darf dem nicht gleich sein                                                                                                                               |
| `atLeast`  | nein    | Zahl                               | keine    | Mit `synced`: der Wert muss eine Zahl sein, gleich diesem oder darüber                                                                                                          |
| `atMost`   | nein    | Zahl                               | keine    | Mit `synced`: der Wert muss eine Zahl sein, gleich diesem oder darunter                                                                                                         |
| `above`    | nein    | Zahl                               | keine    | Mit `synced`: der Wert muss eine Zahl sein, strikt über diesem                                                                                                                  |
| `below`    | nein    | Zahl                               | keine    | Mit `synced`: der Wert muss eine Zahl sein, strikt unter diesem                                                                                                                 |
| `set`      | nein    | Wahrheitswert                      | `true`   | Mit `synced`: `true` verlangt, dass der Wert gesetzt ist, auch durch einen Standard. `false` zeigt die Reihe nur, solange der Wert nicht gesetzt ist                            |
| `data`     | nein    | eine Prüfung oder eine Liste davon | keine    | Prüfungen wie im Abschnitt synchronisierte Daten, jede muss gelten                                                                                                              |
| `stage`    | nein    | Stufenname oder eine Liste         | keine    | Nur gezeigt, solange der Client jede genannte Stufe hält                                                                                                                        |
| `notStage` | nein    | Stufenname oder eine Liste         | keine    | Verborgen, solange der Client eine der genannten Stufen hält                                                                                                                    |
| `holds`    | nein    | Item-ID, `#`-Tag oder `*`          | keine    | Nur gezeigt, solange Haupt- oder Nebenhand ein passendes Item hält                                                                                                              |
| `screen`   | nein    | `none`, `any` oder ein Klassenname | jeder    | `none` zeigt nur, wenn kein Screen offen ist, `any` nur, während einer offen ist. Ein Klassenname, etwa `InventoryScreen`, trifft diesen Screen, ohne Groß- und Kleinschreibung |

Teilschlüssel. Jedes Teil nimmt `type` (Pflicht), `x`, `y` (ganze Zahlen, Standard `0`) und `alpha` (0 bis 1, Standard `1`):

| Schlüssel   | Gilt für                             | Wert                                                                         | Standard                                                    | Was er macht                                                                                                                                         |
| ----------- | ------------------------------------ | ---------------------------------------------------------------------------- | ----------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | jedes Teil                           | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` oder `script` | keine                                                       | Welches Teil gezeichnet wird. Jeder andere Wert wird geloggt, und das Teil übersprungen. Ein `script`-Teil nimmt außerdem `script` oder `scriptFile` |
| `text`      | `text`                               | Text mit `{name}` oder `{name\|fallback}`                                    | leer                                                        | Der gezeichnete Text. Seine Breite wird aus dem Text gemessen                                                                                        |
| `texture`   | `icon` Pflicht, `rectangle` optional | Texturpfad, `namespace:path`                                                 | keine                                                       | Das gezeichnete Bild. Ein Icon ohne Textur wird geloggt und übersprungen; ein Rechteck mit einer zeichnet das Bild statt seiner Farbe                |
| `item`      | `item` Pflicht                       | Item-ID                                                                      | keine                                                       | Das gezeichnete Item. Ein Item-Teil ohne Item wird geloggt und übersprungen                                                                          |
| `value`     | `bar`                                | Zahl oder `{name}` für eine synchronisierte Zahl                             | `0`                                                         | Wie voll der Balken ist, gegen `max`                                                                                                                 |
| `max`       | `bar`                                | Zahl oder `{name}` für eine synchronisierte Zahl                             | `100`                                                       | Der Wert, der den Balken füllt                                                                                                                       |
| `color`     | `bar`, `rectangle`, `line`           | Hexfarbe                                                                     | `#FFFFFF`                                                   | Die Füllung eines Balkens, die Farbe eines Rechtecks oder einer Linie                                                                                |
| `back`      | `bar`                                | Hexfarbe                                                                     | `#000000`                                                   | Der Hintergrund hinter einem Balken                                                                                                                  |
| `from`      | `gradient`                           | Hexfarbe                                                                     | `#FFFFFF`                                                   | Die Anfangsfarbe eines Verlaufs                                                                                                                      |
| `to`        | `gradient`; `line` Pflicht           | Hexfarbe für einen Verlauf; `[x, y]` für eine Linie                          | `#000000` für einen Verlauf                                 | Bei einer Linie der Endpunkt, relativ zum Platz des Teils                                                                                            |
| `direction` | `gradient`                           | `vertical` oder `horizontal`                                                 | `vertical`                                                  | Die Richtung des Verlaufs. Jeder andere Wert gilt als `vertical`                                                                                     |
| `width`     | jedes Teil außer `text`              | ganze Zahl in Pixeln                                                         | Balken `80`; icon, item, rectangle, gradient `16`; line `1` | Die Breite des Teils                                                                                                                                 |
| `height`    | jedes Teil außer `text` und `line`   | ganze Zahl in Pixeln                                                         | Balken `8`; übrige `16`                                     | Die Höhe des Teils                                                                                                                                   |

Eine Hexfarbe nimmt dieselbe Form wie überall in einer Definition, mit oder ohne führendes `#`.

### Client-Ereignisse

`data/<namespace>/scripts/client/*.json` (RDPL-Client)

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Ein Client-Ereignis läuft auf dem Client. Jeder Eintrag nennt eine Ereignisart und mindestens eine Aktion: HUD-Elemente ein- oder ausblenden, einen Ton abspielen, eine Debug-Zeile hinzufügen, eine Farbe für die Blockmarkierung setzen oder ein Skript ausführen. Ein Eintrag ohne eine davon wird geloggt und ignoriert. Ein Client-Ereignis sendet nichts an den Server und hat kein `runs` und kein `cooldown`; für einen Druck nimmt man eine Tastenbelegung, für eine Nachricht das `rdpl.send` eines Client-Skripts.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
```

| Art               | Feuert                                                                                                                                                         |
| ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Einmal, beim ersten Client-Tick nach dem Start des Spiels. Es hat keinen Spieler, daher läuft ein Eintrag mit `when` nie                                       |
| `client_login`    | Jedes Mal, wenn der Client einer Welt beitritt                                                                                                                 |
| `client_logout`   | Wenn der Client eine Welt verlässt. Es hat keinen Spieler, daher läuft ein Eintrag mit `when` nie                                                              |
| `client_tick`     | Alle `every` Client-Ticks, für den Spieler. `every` ist standardmäßig `20` und muss mindestens `1` sein                                                        |
| `debug_text`      | Jedes Mal, wenn der F3-Bildschirm gebaut wird, solange Debug-Infos angezeigt werden. Seine `line` wird links hinzugefügt, oder rechts mit `side`               |
| `block_highlight` | Jedes Mal, bevor der Umriss eines Blocks gezeichnet wird. Der Eintrag zeichnet einen Kasten in seiner `color` mit seinem `alpha` anstelle des Vanilla-Umrisses |
| `tooltip`         | Jedes Mal, wenn ein Item-Tooltip gebaut wird, nach den eigenen Tooltip-Zeilen des Packs. Nur sein Skript läuft                                                 |
| `screen_open`     | Bevor ein Screen öffnet, nie für einen Screen, der schließt. `"cancel"` hält den Screen vom Öffnen ab                                                          |
| `key_press`       | Wenn die Taste einer Tastenbelegungsdatei gedrückt wird, so wie der Server sie hört. Der Eintrag nennt die Tastenbelegung in `key`                             |
| `client_event`    | Wenn ein Forge-Ereignis der Klasse in `class` auf dem Client gepostet wird, solange ein Spieler da ist                                                         |

`hud_draw` ist keine eigene Art: es ist ein Skriptteil einer HUD-Datei, siehe [HUD-Skripte](#hud-skripte). `screen_close` wird beim Laden mit `not available on this version yet` abgelehnt.

Ein Client-Ereignis nimmt einen `filter` mit `dimension`, `item` bei `tooltip`, sowie `block` und `item` bei `block_highlight`. `every` zählt nur bei `client_tick`; bei jeder anderen Art wird es geloggt und ignoriert.

Client-Ereignisschlüssel:

| Schlüssel    | Pflicht                | Wert                           | Standard  | Was er macht                                                                                                                                                          |
| ------------ | ---------------------- | ------------------------------ | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | nein                   | Liste von Texten               | keine     | Mod-IDs, Pack-Namensräume oder `config:`-Optionen, die vorhanden sein müssen                                                                                          |
| `event`      | ja                     | eine der Arten oben            | keine     | Die Art des Ereignisses. Eine unbekannte oder fehlende Art wird geloggt, und der Eintrag ignoriert                                                                    |
| `every`      | nein                   | ganze Ticks, mindestens 1      | `20`      | Client-Ticks zwischen den Läufen, nur für `client_tick`                                                                                                               |
| `filter`     | nein                   | Objekt                         | alle      | Die Filterschlüssel oben                                                                                                                                              |
| `when`       | nein                   | Objekt                         | keine     | Bedingungen, die der Client prüfen kann. Ein Schlüssel, den er nicht lesen kann, lehnt den Eintrag ab, und das Log nennt ihn (siehe unten)                            |
| `show`       | nein                   | Liste von HUD-Datei-IDs        | keine     | Zeigt diese HUD-Elemente wieder, etwa `mypack:mana`                                                                                                                   |
| `hide`       | nein                   | Liste von HUD-Datei-IDs        | keine     | Blendet diese HUD-Elemente aus, bis ein `show` derselben ID läuft                                                                                                     |
| `sound`      | nein                   | Sound-Ereignis-ID              | keine     | Spielt diesen Sound in der UI-Kategorie, ohne Position. Eine nicht registrierte ID wird einmal geloggt und spielt nichts                                              |
| `volume`     | nein                   | Zahl                           | `1.0`     | Die Lautstärke des Sounds                                                                                                                                             |
| `pitch`      | nein                   | Zahl                           | `1.0`     | Die Tonhöhe des Sounds                                                                                                                                                |
| `line`       | `debug_text` Pflicht   | Text mit `{name}`-Platzhaltern | keine     | Die F3-Zeile, die hinzukommt. Nur bei `debug_text` erlaubt, dort Pflicht                                                                                              |
| `side`       | nein                   | `left` oder `right`            | `left`    | Welche F3-Spalte die Zeile bekommt. Nur für `debug_text`                                                                                                              |
| `color`      | nein                   | Hexfarbe                       | `#000000` | Die Farbe des Kastens. Nur für `block_highlight`                                                                                                                      |
| `alpha`      | nein                   | Zahl von 0 bis 1               | `0.4`     | Die Deckkraft des Kastens. Nur für `block_highlight`                                                                                                                  |
| `script`     | nein                   | Text                           | keine     | JavaScript-Inline-Code zum Ausführen, siehe [Client-Skripte](#client-skripte). Nicht zusammen mit `scriptFile`                                                        |
| `scriptFile` | nein                   | Pfad                           | keine     | Ein Pfad unter `scripts/` im selben Namensraum, der auf `.js` endet                                                                                                   |
| `key`        | `key_press` Pflicht    | Tastenbelegungs-ID             | keine     | Die Tastenbelegung, auf die der Eintrag hört, etwa `mypack:board`. Nur bei `key_press`                                                                                |
| `class`      | `client_event` Pflicht | Text                           | keine     | Der volle Name der Ereignisklasse, auf die gehört wird, wie bei einem `mod_event`. Nur bei `client_event`                                                             |
| `bus`        | nein                   | `forge`                        | `forge`   | Der Ereignisbus, auf dem die Klasse gepostet wird. Nur `forge` wird angenommen, jeder andere Bus wird geloggt, und der Eintrag wird ignoriert. Nur bei `client_event` |
| `subclasses` | nein                   | Wahrheitswert                  | `false`   | `true` lässt den Eintrag auch für jede Ereignisklasse laufen, die `class` erweitert. Nur bei `client_event`                                                           |

Jeder `when`-Schlüssel, den der Client nicht lesen kann, lehnt den Eintrag ab, und das Log nennt ihn: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` sowie die Team-, Punkte- und Diät-Schlüssel. Ein solcher Eintrag wird geloggt als `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Die übrigen `when`-Schlüssel verwendet man wie auf dem Server. Ein `when` mit einem `script` wird ebenfalls verweigert: `a client event cannot use a when script, ignoring the entry`.

#### Client-Skripte

Ein Client-Eintrag mit `script` oder `scriptFile` läuft jedes Mal, wenn das Ereignis auslöst, im Client-Thread, nachdem `filter` und `when` des Eintrags bestehen. Das Skript bekommt das Client-[rdpl-Objekt](#das-rdpl-objekt-auf-dem-client), `player` (auch `null`, wo angegeben) und die Werte seiner Art:

| Art                                                            | Das Skript bekommt außerdem                                                                                                                                                     | Ein `"cancel"`-Ergebnis                                                                  |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nichts weiter. `client_start` und `client_logout` haben keinen Spieler, daher ist `player` `null`                                                                               | Überspringt die eigenen `show`, `hide` und `sound` des Eintrags                          |
| `tooltip`                                                      | `item` (der Stack), `lines` (die Tooltip-Zeilen als Liste, die das Skript direkt ändert), `advanced` (wahr bei F3+H). `filter.item` wählt das Item aus                          | Nichts                                                                                   |
| `screen_open`                                                  | `screen` (der einfache Klassenname des neuen Screens, etwa `InventoryScreen`) und `title` (der Titel aus `getTitle()` des Screens, sonst leer)                                  | Der Screen öffnet nicht, und spätere Einträge laufen nicht                               |
| `key_press`                                                    | `key` (die Tastenbelegungs-ID)                                                                                                                                                  | Überspringt die eigenen `show`, `hide` und `sound` des Eintrags                          |
| `debug_text`                                                   | `left` und `right`, die Listen der Zeilen, die das Pack den F3-Spalten hinzufügt. Sie enthalten nur die eigenen Zeilen des Packs, die `line`-Zeilen zuerst, auch unter BetterF3 | Nichts                                                                                   |
| `block_highlight`                                              | `pos` und `state` des betrachteten Blocks                                                                                                                                       | Blendet den Kasten aus. Ohne das bleibt der Kasten, den der Eintrag sonst zeichnen würde |
| `client_event`                                                 | `event`, das Ereignisobjekt. Der Eintrag wird übersprungen, solange kein Spieler da ist                                                                                         | Bricht das Ereignis ab, wenn es abbrechbar ist                                           |

Ein Skript läuft mit den `show`, `hide` oder `sound` eines Eintrags zuerst, und diese Aktionen folgen, außer es hat `"cancel"` zurückgegeben.

#### HUD-Skripte

Ein HUD-Dateiteil vom Typ `script` zeichnet mit Code. Das `show` der Reihe entscheidet weiterhin, ob er gezeichnet wird, und ein `script`-Teil nimmt keinen Platz in der Reihe ein.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Ein `script`-Teil nimmt `script` oder `scriptFile`. Ein `hud_draw`-Eintrag in `scripts/client` wird beim Laden abgelehnt. Das Skript bekommt `width` und `height` (die Größe des Bildschirms) und `draw`, das nur während dieses Laufs funktioniert und danach ein Skriptfehler ist:

| Aufruf                                                   | Was es zeichnet                                                                 |
| -------------------------------------------------------- | ------------------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | Der Text an dieser Stelle, in einer Hexfarbe                                    |
| `draw.bar(x, y, width, height, value, max, color, back)` | Ein Balken, gefüllt `value` von `max` in `color`, über einem `back`-Hintergrund |
| `draw.icon(texture, x, y, width, height)`                | Das Bild eines Texturpfads, `namespace:path`                                    |
| `draw.item(item, x, y)`                                  | Das Item dieser ID, 16 Pixel                                                    |
| `draw.rect(x, y, width, height, color, alpha)`           | Ein gefülltes Rechteck, mit `alpha` von 0 bis 1                                 |

Aufrufe kommen in der Reihenfolge an, sodass ein späterer einen früheren überzeichnet. `x` und `y` sind Pixel von der oberen linken Ecke des Bildschirms, nicht vom `anchor` der Datei.

### Registry-Skripte

`data/<namespace>/scripts/registries/*.json`

Der Dateiname ist frei wählbar. RDPL liest jede JSON-Datei im Ordner, und die Einträge mehrerer Dateien gelten alle. Ein Registry-Skript fügt Objekte während des Ladens einer der eingebauten Registries des Spiels hinzu, was ein Pack sonst nicht kann. Wie bei Blöcken und Items braucht es dafür die Kategorie `content` mit eingeschaltetem `load` und ausgeschaltetem `vanillaClients`.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| Schlüssel    | Pflicht         | Wert          | Standard | Was er macht                                                                                                                                                    |
| ------------ | --------------- | ------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | ja              | Registry-Name | keiner   | Die Registry, zu der hinzugefügt wird, etwa `minecraft:item` oder `minecraft:block`. Nur die eigenen, eingebauten Registries des Spiels können erweitert werden |
| `script`     | eins von beiden | Text          | keiner   | Inline-JavaScript, das läuft                                                                                                                                    |
| `scriptFile` | eins von beiden | Pfad          | keiner   | Ein Pfad unter `scripts/` im selben Namespace, der auf `.js` endet                                                                                              |

Das Skript läuft einmal, wenn diese Registry für die Registrierung öffnet, nachdem jeder Mod seine eigenen registriert hat. Es bekommt zwei Dinge:

- `registry` hat eine Methode, `register(name, object)`, die `object` unter `name` hinzufügt.
- `java(className)` gibt eine Java-Klasse über ihren vollständigen Namen zurück, damit das Skript das Objekt bauen kann. Jede Skriptart bekommt es, nicht nur Registry-Skripte. Eine Klasse, die es nicht gibt, schlägt mit `The class <name> was not found` fehl.

Das Skript bekommt kein `rdpl`, weil noch keine Welt existiert.

`register` protokolliert eine Meldung und überspringt das Objekt, und das Skript läuft weiter, in diesen Fällen:

- Das Objekt ist nicht die Art, die die Registry hält: `is not a <type>, not registering it`
- Der Name ist keine gültige ID: `could not be registered: not a valid name`
- Der Name liegt nicht im eigenen Namensraum des Packs: `is not in the pack namespace <namespace>, not registering it`
- Der Name ist schon vergeben: `is already registered in <registry>, skipping it`
- Die Registry selbst lehnt das Objekt ab: `could not be registered`

Ein Erfolg protokolliert `Script <name> registered <id> in <registry>`.

RDPL protokolliert den Eintrag und ignoriert ihn in diesen Fällen:

- `registry` fehlt: `needs a registry`
- Der Eintrag hat kein Skript: `needs script or scriptFile`
- Skripte können nicht zu dieser Registry hinzufügen: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- Kein Mod stellt die Registry bereit: `no mod provides the registry '<name>', ignoring it`

Ein Skript, das fehlschlägt oder das Limit überschreitet, wird bis zum nächsten Neuladen abgeschaltet.

Ein so registriertes Objekt hat nur das, was ihm das Skript gegeben hat: ein Block oder Item braucht weiterhin eigenes Modell, eigene Textur und eigene Spracheinträge.

### Skripte in jeder Definition

Viele Definitionen nehmen neben ihrem Funktionsschlüssel ein Skript entgegen, jedes Mal mit denselben vier Skriptschlüsseln:

- `script`: das Skript als Text, direkt im Eintrag geschrieben.
- `scriptFile`: der Pfad einer `.js`-Datei unter `scripts/`, etwa `"scriptFile": "scripts/greet.js"`. Gib `script` oder `scriptFile`, nicht beides.
- `args`: ein Objekt mit Werten, die das Skript als `args` liest. Ein Skript kann viele Einträge bedienen, jeder mit eigenen Werten.
- `include`: eine Liste von `.js`-Pfaden, die zuerst laufen, im selben Gültigkeitsbereich, damit ihre Funktionen für das Skript da sind. Ein fehlender Pfad protokolliert einmal `Script <id> not found`.

Die Schlüssel gibt es in zwei Formen. In der Objektform nimmt ein Schlüssel, der eine Funktions-ID annimmt, auch ein Objekt mit `runs` und den Skriptschlüsseln:

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

In der flachen Form hat das Objekt schon seinen Funktionsschlüssel, `runs` (bei einem Torablauf `function`), und die vier Skriptschlüssel stehen daneben im selben Objekt:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Ort                         | Schlüssel                                    | Form   |
| --------------------------- | -------------------------------------------- | ------ |
| Dialog                      | `opens`, `closes`                            | Objekt |
| Arbeitsauftrag              | `wins`                                       | Objekt |
| Welt-Vorlage-Einstellungen  | `pregenRuns`, `resetRuns`                    | Objekt |
| Raid                        | `starts`, `onWave`, `wins`, `loses`          | Objekt |
| Team                        | `leadRuns`                                   | Objekt |
| Brettspiel-Ergebnis         | `wins`, `loses`, `draws`                     | Objekt |
| Deck, ein Eintrag pro Karte | `runs`                                       | Objekt |
| Exposition                  | `onClear`, und das `onEnter` einer Stufe     | Objekt |
| Flüssigkeitsreaktion        | `function`                                   | Objekt |
| Zonenregel                  | `enter`, `leave`                             | Objekt |
| Feuerwerk                   | `detonate`                                   | Objekt |
| Mob-Rang-Datei              | `runs`                                       | flach  |
| Schadensregel-Datei         | `runs`                                       | flach  |
| Spawn-Tausch-Datei          | `runs`                                       | flach  |
| Zeitplan-Datei              | `runs`                                       | flach  |
| Nahrungsvielfalt-Stufe      | `runs`                                       | flach  |
| Entity-Phasen-Eintrag       | `runs` und `leaveRuns`, ein Skript für beide | flach  |
| Karte                       | `runs`                                       | flach  |
| Dialogantwort               | `runs`                                       | flach  |
| Blockdrop-Regel             | `runs`                                       | flach  |
| Mob-Beute-Eintrag           | `runs`                                       | flach  |
| Torablauf                   | `function`, innerhalb von `onExpire`         | flach  |
| Pack-Befehl                 | `runs`                                       | flach  |

Wenn eine Funktion und ein Skript beide angegeben sind, läuft zuerst die Funktion, dann das Skript. Eine Karte, eine Dialogantwort und ein Torablauf sind die Ausnahme: dort läuft das Skript zuerst, und gibt es `"cancel"` zurück, läuft die Funktion nicht.

Ein `when` einer Karte, eines Tors, einer Zone, einer Handwerksregel, eines Dialogstarts oder einer Dialogantwort, eines Blockdrops, eines Mob-Drops oder der Spielerbeute nimmt zusätzlich ein `script`-Element neben seinen JSON-Schlüsseln an. Das Skript gibt true oder false zurück, und die Bedingung gilt nur, wenn es true zurückgibt. Bei einem Mob-Drop beurteilt `when` den Mob, den das Skript als `entity` sieht.

Ein Skript, das `"cancel"` zurückgibt, bricht das Ereignis ab, dort wo sein Auslöser abbrechbar ist: eine Verletzungsregel (kein Schaden), ein Torablauf (der Spieler bleibt für den Rest dieses Aufenthalts), eine Karte, eine Dialogantwort (abgelehnt, und der Knoten wird neu gezeichnet), ein Block- oder Mob-Drop-Skript (die Drops werden geleert) und eine Handwerksregel (das Handwerk wird abgelehnt).

Ein Skript, das fehlschlägt, zählt als keine Änderung, daher bringt ein kaputtes Skript die Definition drumherum nie durcheinander. Jeder Fehler protokolliert einen Fehler mit dem Stack-Trace des Skripts, bis zum `errorLogLimit` aus der Mod-Konfiguration; danach werden die Fehler des Skripts bis zum nächsten Neuladen nicht mehr protokolliert. Ein Neuladen leert `memory`, die geplanten Funktionen und die kompilierten Skripte gemeinsam.

### Wo Skriptdateien liegen

Alles, was mit Skripten zu tun hat, liegt im Ordner `scripts/` des Packs. Ereigniseinträge gehören in `scripts/events/`. Eine `.js`-Datei kann überall unter `scripts/` liegen, und sie wird über ihren Pfad im Pack benannt: `"scriptFile": "scripts/trophy_altar.js"` liest also `<namespace>/scripts/trophy_altar.js`.

Auf dieselbe Weise nennen auch diese ein Skript mit `script` oder `scriptFile`:

- ein Item (siehe [Items](03-blocks-and-items-1.md#items))
- eine Rezepttausch-Datei (siehe [Rezepttausch](04-crafting-loot-and-trade.md#rezepttausch))
- ein Pack-Befehl (siehe [Pack-Befehle](11-reference.md#pack-befehle))

Ein Item-Skript läuft auf dem Server, wenn ein Spieler mit dem Item rechtsklickt. Es bekommt `rdpl`, `item` (den Stapel in dieser Hand) und `hand` (den Text `MAIN_HAND` oder `OFF_HAND`). Ein Ergebnis `"cancel"` überspringt nur die `cooldown` des Items. Der Rechtsklick selbst wird nicht abgebrochen.

Ein Befehlsskript bekommt `rdpl`, `sender` (siehe [Pack-Befehle](11-reference.md#pack-befehle) für dessen Methoden) und eine Variable für jedes Argument.

Client-Skript-Einträge gehören in `scripts/client/`, und ihre `.js`-Dateien liegen wie die übrigen unter `scripts/`, benannt über `scriptFile` auf dieselbe Weise. Sie werden vom Client gelesen, nicht vom Server, und sind Teil der [Client-Ereignisse](#client-ereignisse). Eine HUD-Datei kann für ein Teil ebenfalls ein Skript nennen, siehe [HUD-Skripte](#hud-skripte). F3+T lädt sie neu: es durchsucht die Packs neu, leert die kompilierten Skripte, die Fehlerzähler, das Client-`memory()` und die geplanten Funktionen und liest die Dateien erneut.

### Das rdpl-Objekt

Ein Skript erreicht das Spiel über `rdpl`. Seine Mitglieder:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Mitglied                                             | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Der Spieler, oder `null`, wenn das Ereignis keinen hat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `level`                                              | Die Welt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `runCommand(command)`                                | Führt einen Befehl als Spieler aus, oder am Weltspawn, wenn keiner da ist, auf Berechtigungsstufe 2. Gibt true bei Erfolg zurück                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `give(item, count)`                                  | Gibt dem Spieler eine Anzahl eines Items                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `actionbar(text)`                                    | Zeigt Text in der Aktionsleiste des Spielers. Ohne Spieler passiert nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `cooldown(item, time)`                               | Setzt das Item für den Spieler für diese Zeit in Abklingzeit, als Anzahl Ticks oder als Text wie `"500ms"` oder `"1.5s"` (siehe `schedule`). Ohne Spieler passiert nichts. Ein unbekanntes Item oder eine Zeit, die weder eine Zahl noch solcher Text ist, wirft einen Skriptfehler, mit oder ohne Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `card(id, "key=value", ...)`                         | Zeigt dem Spieler eine Karte mit ihren Argumenten. Gibt false bei einer unbekannten Karten-ID oder ohne Spieler zurück, sonst true. Ein Argument, das nicht `key=value` ist, wird ignoriert                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `schedule(time, function)`                           | Führt die Funktion nach dieser Zeit aus, und nie früher als 1 Tick später. Die Zeit ist eine Anzahl Ticks oder Text aus einer Zahl und `ms` oder `s`, etwa `"500ms"` oder `"0.3s"`, das auch ein Dezimalwert sein kann. Text zählt 20 Ticks pro Sekunde und wird aufgerundet, daher sind `"3s"` 60 Ticks, `"500ms"` 10, `"0.3s"` 6 und `"1ms"` 1. Anderer Text, etwa `"junk"`, ist ein Skriptfehler, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, und es wird nichts geplant. Höchstens 1000 Funktionen können gleichzeitig warten, weitere werden verworfen. Die Warteschlange wird beim Neuladen und beim Stoppen des Servers geleert. Eine Funktion, die ein Ereignis mit Spieler geplant hat, wird verworfen, wenn dieser Spieler bei Fälligkeit offline ist                                                                                                             |
| `data()`, `data(player)`, `teamData(name)`           | Ein gespeicherter Speicher mit `get`, `set`, `has` und `remove`. Er hält Text, Zahlen, `true`/`false`, Objekte, Arrays, Item-Stapel und NBT-Compounds und wird im Weltspeicher gehalten. `get` gibt ein Objekt oder ein Array als frische Kopie zurück: Ändere es und setze es mit `set` erneut, damit die Änderung bleibt. Ein Stapel kommt als Item-Stapel zurück. `set` wirft einen Skriptfehler, nennt den Schlüssel und behält den alten Wert, wenn der Wert eine Funktion oder ein anderes Java-Objekt enthält, ein Objekt mit dem Schlüssel `rdpl_type`, ein Objekt, das sich selbst enthält, mehr als 16 Verschachtelungsebenen oder mehr als 64 KB gespeichert. Eine Zahl wird als Zahl gespeichert, nie als Byte. `data()` ist der Speicher der Welt, `data(player)` der des Spielers und `teamData(name)` der eines Teams. `data()` und `teamData` liefern `null`, wenn die Welt keinen Speicher hat. `data(player)` wirft einen Skriptfehler, wenn kein Spieler da ist |
| `stack(item, count)`, `stack(saved)`                 | Macht einen Item-Stapel aus einer ID wie `minecraft:diamond` und einer Anzahl, oder aus einem gespeicherten Item-Stapel-Compound, etwa einem NBT-Compound, den `data()` gespeichert hat. Ein unbekanntes Item, eine Anzahl unter 1 oder ein leerer gespeicherter Compound wirft einen Skriptfehler. Es gibt kein `stack(item, count, meta)` in dieser Version, da Items keine Metadaten haben: Nenne das Item selbst, etwa `minecraft:white_wool`. Der Stapel hat jede Methode eines Item-Stapels                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `clearData(scope)`                                   | Leert einen gespeicherten Speicher. Der Bereich ist `"world"`, `"player"` für den Spieler, für den das Skript läuft, oder `"team:<name>"`. Jeder andere Bereich wirft einen Skriptfehler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `sync(name, value)`                                  | Setzt einen synchronisierten Wert für den Spieler, oder für die Welt, wenn das Ereignis keinen Spieler hat. Der Wert ist Text, eine Zahl oder true/false. Gibt true zurück, wenn er gesetzt wird, und false, wenn die Regeln ihn ablehnen, was das Log sagt. Jeder andere Wert wirft einen Script-Fehler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncTo(player, name, value)`                        | Dasselbe für einen anderen Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncAll(name, value)`                               | Dasselbe für die Welt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unsync(name)`                                       | Entfernt den Wert des Spielers, oder den der Welt, wenn das Ereignis keinen Spieler hat. Gibt true zurück, wenn es einen gab                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `synced(name)`                                       | Liest einen synchronisierten Wert: zuerst den eigenen des Spielers, dann den der Welt, dann den Standard. Hat das Ereignis keinen Spieler, prüft es nur den Wert der Welt und dann den Standard. Gibt `null` zurück, wenn keiner gesetzt ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Prüft, setzt oder entfernt eine Stage: eine GameStages-Stage oder einen Tag am Spieler, je nachdem, was der Stages-Provider des Packs wählt (siehe [Pack-Optionen](02-how-packs-work.md#pack-optionen)). Ohne Spieler gibt `hasStage` false zurück, und die beiden anderen tun nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `score(objective)`, `setScore(objective, value)`     | Liest oder setzt den Punktestand des Spielers in einem Scoreboard-Ziel. Ohne Spieler gibt `score` 0 zurück, und `setScore` tut nichts. `setScore` wirft einen Skriptfehler bei einem unbekannten Ziel, mit oder ohne Spieler                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hasAdvancement(id)`                                 | Wahr, wenn der Spieler den Fortschritt hat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.scan(player, match)`                          | Zählt passende Items im Inventar des Spielers und in den Shulker-Boxen darin. `match` ist eine Item-ID, eine `#`-Form oder eine Funktion, die jeden Stapel bekommt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.scanAt(x, y, z, match)`                       | Dasselbe, für einen Container-Block an dieser Position                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.capability(x, y, z, type)`                    | Der Handler des Blocks an dieser Position für `"items"`, `"fluids"` oder `"energy"`. Zuerst fragt er den Block ohne Seite, dann jede der sechs Seiten. `"items"` funktioniert auch bei jedem einfachen Inventarblock. Gibt `null` zurück, wenn der Chunk nicht geladen ist, der Block keinen solchen Handler hat oder `type` etwas anderes ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.placeStructure(template, x, y, z)`            | Platziert eine Strukturvorlage an der Position. Gibt false zurück, wenn es keine solche Vorlage gibt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.summon(id, x, y, z, nbt)`                     | Erzeugt eine Entität an der Position, mit optionalem NBT. Ungültiges NBT wirft einen Skriptfehler (`Bad entity NBT`). Gibt false zurück, wenn die Entität nicht erstellt werden konnte. Bei leerem NBT bekommt ein Mob dasselbe Spawn-Setup wie der Befehl `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `run(kind, id, args)`                                | Startet eine Karte, einen Dialog, ein Tor, einen Befehl, eine Runde oder eine Zone für den Spieler. `args` ist ein Objekt aus `key`- und `value`-Paaren, die eine Karte bekommt; die anderen Arten ignorieren es. Gibt false zurück und protokolliert, warum, wenn das Pack keine solche ID führt oder ein Spieler nötig ist und fehlt. Jede andere Art protokolliert `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`, und nichts wird gestartet                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `loot(table)`                                        | Würfelt die Loot-Tabelle mit dieser ID, etwa `minecraft:chests/simple_dungeon`, an der Position des Spielers (ohne Spieler am Weltspawn) und gibt die Stapel als Liste zurück                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `def(kind, id)`                                      | Die geladene JSON einer Definition dieser Art, etwa `cards` oder `dialogs`, nur lesbar. Das Objekt ist eingefroren, also ändere eine Kopie. Gibt `undefined` zurück und protokolliert, warum, bei einer unbekannten Art, einer fehlenden oder ungültigen Datei oder wenn kein Skript läuft                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `emit(name, values)`                                 | Feuert das Script-Event `pack:<name>` für die Einträge in `scripts/events`, die es nennen, mit `values` als ihren Bindungen. Gibt true zurück, wenn einer davon abbricht, sonst false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

#### Das rdpl-Objekt auf dem Client

Ein Client-Skript bekommt ein kleineres `rdpl`. Die Serverglieder `data`, `runCommand`, `give`, `summon` und `sync` sowie die übrigen Glieder der Tabelle oben gibt es dort nicht, und ein Aufruf eines davon ist ein Skriptfehler, der ihn nennt.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| Glied                               | Was es macht                                                                                                                                                                                    |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | Der eigene Spieler und die Welt des Clients, nur lesbar. `player` ist `null` bei `client_start` und `client_logout`                                                                             |
| `synced(name)`                      | Der synchronisierte Wert, den der Server diesem Client geschickt hat, oder `null`, wenn keiner gesetzt ist                                                                                      |
| `memory()`                          | Eine Karte, die für den ganzen Client gehalten und von jedem Client-Skript geteilt wird. Ein Neuladen und das Verlassen einer Welt leeren sie                                                   |
| `keyDown(key)`                      | Wahr, solange diese Taste gehalten wird, unter dem Namen, den eine Tastenbelegungsdatei verwendet, etwa `key.keyboard.left.shift`. Ein unbekannter Name ergibt false                            |
| `actionbar(text)`                   | Zeigt Text in der Aktionsleiste                                                                                                                                                                 |
| `toast(title, text)`                | Zeigt einen Toast mit diesem Titel und Text                                                                                                                                                     |
| `sound(id)`                         | Spielt das Klangereignis in voller Lautstärke und normaler Tonhöhe. Eine nicht registrierte ID wird protokolliert und spielt nichts                                                             |
| `send(name, values)`                | Schickt dem Server eine Nachricht, siehe [Nachrichten vom Client](#nachrichten-vom-client)                                                                                                      |
| `schedule(ticks, function)`         | Führt die Funktion nach so vielen Client-Ticks aus, nie früher als nach 1. Nimmt dieselben Zeiten wie das Server-`schedule`. Ein Neuladen und das Verlassen einer Welt leeren die Warteschlange |
| `implement(interfaceName, methods)` | Wie auf dem Server, für eine Java-Klasse, die einen Listener erwartet. Der Aufruf läuft im Client-Thread, unter dem 5-ms-Limit                                                                  |

`java(className)` gibt es ebenso wie auf dem Server. Die Zeichenaufrufe liegen nicht auf `rdpl`: ein HUD-Skript bekommt sie als `draw`, siehe [HUD-Skripte](#hud-skripte).

### Was ein Skript erreichen kann

Ein Ereignisskript, ein Item-Skript und eine geplante Funktion bekommen außer `java` nur diese Dinge:

- das Objekt `rdpl`
- die Werte, die das Ereignis liefert (siehe die Tabelle der Ereignisarten)
- was die Methoden dieser Objekte zurückgeben

Jedes Skript bekommt `java(className)`, egal welcher Art. Es gibt die Klasse mit diesem vollen Namen zurück, etwa `net.minecraft.world.item.Item`, damit das Skript deren statische Methoden aufrufen oder mit `new` ein Objekt bauen kann. Es kann jede Klasse auf dem Klassenpfad des Spiels laden, ohne Erlaubnisliste, und keine Klasse wird abgelehnt, auch `java.lang.Runtime` und Reflection-Objekte nicht. Eine Klasse, die noch nicht geladen ist, wird durch den Aufruf geladen und initialisiert. Ein Name, der keine Klasse ist, schlägt mit `The class <name> was not found` fehl. Braucht eine Klasse eine andere, die es auf dieser Seite nicht gibt, etwa wenn ein Server eine Klasse lädt, deren Methoden nur Client-Typen nennen, schlägt der Aufruf mit `The class <name> cannot be used on this side` fehl. Die Meldung nennt die fehlende Klasse, und der Server läuft weiter. `Packages` gibt es in keinem Skript.

`rdpl.implement(interfaceName, methods)` liefert ein Java-Objekt, das die Schnittstelle mit diesem vollen Namen implementiert, damit ein Skript einen Listener an eine Java-Klasse übergeben kann, die einen erwartet. `methods` ist ein Objekt, dessen Funktionseigenschaften die Methoden der Schnittstelle sind, etwa `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Ein Aufruf in das Objekt führt die passende Funktion auf dem Server-Thread aus, unter demselben Zeitlimit und Tick-Budget wie jeder andere Skriptlauf. Die Argumente kommen als Skriptwerte bei der Funktion an, und ihr Ergebnis wird in den Rückgabetyp der Methode umgewandelt. Eine Methode, die das Objekt nicht hat, führt die Standardmethode der Schnittstelle aus, wenn es eine gibt, und sonst liefert sie den Nullwert ihres Rückgabetyps (0, false oder null) und protokolliert eine Zeile. `equals`, `hashCode` und `toString` wirken auf das Objekt selbst. Ein Aufruf von einem anderen Thread als dem Server-Thread führt das Skript nicht aus, gibt den Nullwert zurück und protokolliert eine Zeile. Eine Funktion, die eine Exception wirft, wird wie jeder Skriptfehler protokolliert, und der Aufruf gibt den Nullwert zurück.

### Grenzen

- Ein Lauf stoppt nach 50 ms, und die Fehlermeldung im Log nennt das Skript. Die Engine prüft die Uhr alle 10000 Anweisungen, daher kann ein Lauf die Grenze etwas überschreiten.
- Ein `try`/`catch` kann einen Lauf nicht über diese Grenze hinaus am Leben halten.
- Fehler werden mit dem Pfad des Skripts im Pack geloggt. Sie bringen das Spiel nie zum Absturz.
- `every` und die Filter werden vor einem Skript geprüft, was die Kosten niedrig hält.
- Skripte werden einmal kompiliert und bis zu `/rdplserver reload` zwischengespeichert.
- Ein Client-Skript stoppt nach 5 ms je Lauf. Dafür gibt es keine Einstellung, und dieselbe Prüfung alle 10000 Anweisungen gilt, daher kann es etwas darüber hinausgehen.
- Ein Skript, das dreimal hintereinander fehlschlägt oder zu lange läuft, wird bis zum nächsten Neuladen abgeschaltet. Ein sauberer Lauf beginnt die Zählung neu, und die Fehler zählen gegen das Skript, daher ist ein `tooltip`-Skript, das bei jedem Hover fehlschlägt, nach drei Hovers aus. Auf dem Server entscheidet `disableOnError`, welche Arten das bewirken.
- Ein Client-Skript, das abgeschaltet ist oder fehlschlägt, wird nur in `logs/rdpl.log` im Laufordner des Clients protokolliert. Im Chat erfährt niemand davon.
- Eine mit `rdpl.send` gesendete Nachricht ist höchstens 2048 Byte JSON unter einem Namen von höchstens 96 Zeichen, und der Server nimmt pro Spieler eine je `every` Ticks an. Siehe [Nachrichten vom Client](#nachrichten-vom-client).

Diese Grenzen werden in der Kategorie `scripts` der Konfiguration gesetzt:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| Einstellung             | Typ                                 | Standard | Was sie macht                                                                                                                                                                                                                                                                                                           |
| ----------------------- | ----------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | Liste von Ereignisarten oder `none` | leer     | Die Arten, die ein Skript bis zum nächsten Neuladen abschalten, wenn es fehlschlägt oder zu lange läuft. Leer behält den Standard: jede Art außer `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` und `player_login`. `none` schaltet kein Skript ab. Eine Liste ersetzt den Standardsatz |
| `errorLogLimit`         | ganze Zahl, `0` für kein Limit      | `0`      | Wie viele Fehler das Log für ein Skript nennt. Am Limit steht eine Zeile, dass das Skript so viele ins Log geschrieben hat, und seine späteren Fehler werden erst nach dem nächsten Neuladen geloggt                                                                                                                    |
| `timeLimitMs`           | Millisekunden, mindestens 1         | `50`     | Wie lange ein Skriptlauf dauern darf, bevor er angehalten wird                                                                                                                                                                                                                                                          |
| `tickBudgetMs`          | Millisekunden, `0` für kein Limit   | `0`      | Das Höchstmaß, das alle Skripte zusammen in einem Server-Tick verbrauchen dürfen. Ein Skriptlauf, der danach starten würde, wartet auf den nächsten Tick, und fällige geplante Funktionen warten dafür in der Warteschlange                                                                                             |
| `maxScheduledPerScript` | ganze Zahl, `0` für kein Limit      | `0`      | Wie viele geplante Funktionen ein Skript gleichzeitig warten lassen darf. Weitere werden verworfen                                                                                                                                                                                                                      |
| `respectClaims`         | `true` oder `false`                 | `false`  | `true`: `placeStructure`, `summon`, die Positionsform von `capability` und von `scanAt` lehnen einen Platz innerhalb eines Anspruchs ab, in dem der Spieler des Skripts nicht bauen darf. Ohne Spieler lehnt jeder Anspruch ab. `false` ignoriert Ansprüche                                                             |

## Die Steuerungsebene

*steuerung*

Alles, was Generierung unterbindet oder verändert, ist in Gruppen zusammengefasst, und jede Gruppe hat einen Schlüssel in der Config-Kategorie `control` mit drei Werten:

| Wert      | Was er bedeutet                                                                                 |
| --------- | ----------------------------------------------------------------------------------------------- |
| `default` | Das Pack entscheidet. Die eigenen Standardwerte dieses Mods füllen aus, was es auslässt.        |
| `global`  | Die Einstellungen des Packs werden ignoriert, und die eigenen Standardwerte dieses Mods gelten. |
| `off`     | Die Gruppe ist ganz abgeschaltet, und kein Pack kann sie einschalten                            |

Die Gruppen sind `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` und `server`.

Einstellungen lösen sich in der Reihenfolge **Biom-Abschnitt → Weltvorlage → Standard** auf. Die Config entscheidet nur, wer gewinnt; die Einstellungen selbst stehen im `settings`-Block einer Weltvorlage. Ältere Versionen lesen sie auch aus der Config: Ein dort stehender Wert wird ignoriert, also verschiebst du ihn in eine Weltvorlage:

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

Steht die Steuerung einer Gruppe auf `default`, gewinnen diese Werte, auf `global` werden sie ignoriert und die Standardwerte gelten, und auf `off` tut die ganze Gruppe nichts, egal was ein Pack sagt. Zu einem Schlüssel, den eine Vorlage nennt und den nichts liest, steht einmal eine Warnung im Log, ebenso zu einem Schlüssel in einem `biomes`-Abschnitt, der keine Dorfeinstellung ist.

Die Config-Datei ist `config/resourcedatapackloader-common.toml`. Jeder Schlüssel unten, der **nur Config** markiert ist, trägt dort denselben Namen unter seiner Kategorie, und eine Liste wird als die TOML-Liste geschrieben, die das Config-Format des Spiels nutzt.

## Was jede Gruppe macht

*steuerung*

Jede Einstellung unten wird über ihre Gruppe gelesen, der `control`-Schlüssel der Gruppe entscheidet also, ob der Wert eines Packs gelesen wird. Eine Einstellung, die ein Pack setzen darf, steht im `settings`-Block einer Weltvorlage unter demselben Namen; eine mit **nur Config** wird allein aus der Config gelesen, und schreibt ein Pack sie trotzdem, gibt es eine Warnung, und sie wird ignoriert.

### Erze

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` entscheidet diese Gruppe. Erzgenerierung nach Mod und nach Erztyp sperren.

| Einstellung                      | Typ               | Standard        | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| -------------------------------- | ----------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | boolean           | `false`         | `true`: Hindert jeden Mod und Minecraft selbst daran, Erz zu generieren. Nur die Mods in oreWhitelist generieren weiter. Ein Erz ist ein platziertes Feature, das auf dem Erz- oder verstreuten Erz-Feature des Spiels aufbaut, also denen, für die 1.12.2 sein Erz-Event auslöste; das deckt die Erze von Minecraft und den meisten Mods ab, dazu Erde, Kies und die Gesteinsarten. Die eigenen Worldgen-Einträge eines Packs werden nie blockiert, weder hierdurch noch durch oreTypes. `false`: Keine Erzgenerierung wird blockiert |
| `logBlockedOres`                 | boolean           | `true`          | `true`: Protokolliert, wenn ein Mod oder Erztyp zum ersten Mal abgewiesen wird. `false`: Dafür wird nichts protokolliert                                                                                                                                                                                                                                                                                                                                                                                                               |
| `oreWhitelist`                   | Liste von Mod-IDs | `["minecraft"]` | Die Mods, die weiter Erz generieren dürfen, solange `blockOres` `true` ist                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `prospectItems`                  | Liste             | leer            | Items, die nach aderförmigen Worldgen-Einträgen schürfen, wenn ein schleichender Spieler mit einem davon einen Block abbaut, als item=eintrag\|eintrag[,radius in Chunks] oder item=*[,radius], z. B. minecraft:compass=iron_vein\|coal_seam oder mypack:rod=*,12. Das Ergebnis nennt das Erz und eine Himmelsrichtung                                                                                                                                                                                                                 |
| `prospectItemsAreBlacklist`      | boolean           | `false`         | `true`: Die Liste jedes Items nennt die Einträge, die es nicht liest. `false`: Sie nennt die Einträge, die es liest                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `prospectDrops`                  | boolean           | `false`         | `true`: Ein im Schürfmodus abgebauter Block droppt weiterhin und gibt Erfahrung. `false`: Die Probe wird verbraucht                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `prospectSlow`                   | int, 1 bis 100    | `2`             | Um welchen Faktor länger ein schleichender Spieler mit einem markierten Item zum Abbau eines Blocks braucht. `1` ist normale Geschwindigkeit                                                                                                                                                                                                                                                                                                                                                                                           |
| `prospectWear`                   | int, 2 bis 1000   | `2`             | Das Wievielfache der normalen Abnutzung ein Schürfabbau das Werkzeug kostet. `2`, doppelt, ist das Mindeste, und ein Item ohne Haltbarkeit zahlt nichts                                                                                                                                                                                                                                                                                                                                                                                |
| `oreTypes`                       | Liste             | leer            | Für welche Erztypen das gilt, gleich wer sie generiert und was die Whitelist sagt. Bekannte Typen: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM für jedes andere Erz                                                                                                                                                                                                                                                                  |
| `oreTypesAreBlacklist`           | boolean           | `true`          | `true`: Die in `oreTypes` genannten Typen werden blockiert. `false`: Nur diese Typen generieren                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `blockOreDimensions`             | Liste             | leer            | Die Dimensionen, in denen Erz blockiert wird, leer heißt jede. Eine Dimension außerhalb wird gar nicht angefasst, die Erze eines anderen Mods generieren dort also unbehelligt, während die Oberwelt blockiert bleibt                                                                                                                                                                                                                                                                                                                  |
| `blockOreDimensionsAreBlacklist` | boolean           | `false`         | `true`: Die genannten Dimensionen sind die, die in Ruhe gelassen werden. `false`: Es gilt nur für die genannten Dimensionen                                                                                                                                                                                                                                                                                                                                                                                                            |

### Biome

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` entscheidet diese Gruppe. Biome nach Mod und nach Name sperren, und was an ihre Stelle tritt.

| Einstellung                        | Typ     | Standard                  | Was sie macht                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------- | ------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `logBlockedBiomes`                 | boolean | `true`                    | `true`: Protokolliert je Mod, welche Biome blockiert wurden. `false`: Dafür wird nichts protokolliert                                                                                                                                                                                                                                                                          |
| `blockBiomes`                      | boolean | `false`                   | `true`: Hindert jedes Biom am Generieren außer denen der Mods in biomeWhitelist. Blockierte Biome werden zum Void-Biom oder zu dem, was die roles und der fallback der Weltvorlage nennen. Jedes Biom zu blockieren, während die Weltvorlage void ist, ohne roles und mit void als default, macht die voidWorldDimensions zur Void-Welt. `false`: Biome generieren wie gewohnt |
| `biomeWhitelist`                   | Liste   | `["minecraft"]`           | Die Mods, deren Biome weiter generieren, solange `blockBiomes` auf `true` steht. Ein Pack-Biom nutzt den Namespace des Packs                                                                                                                                                                                                                                                   |
| `biomeNames`                       | Liste   | leer                      | Biome, für die das gilt, nach ID wie minecraft:birch_forest oder nach dem Namen, den das Spiel zeigt, wie Birch Forest. Als Blacklist werden sie blockiert, gleich wem sie gehören. Als Whitelist braucht ein genanntes Biom, solange `blockBiomes` auf `true` steht, trotzdem seinen Mod in biomeWhitelist                                                                    |
| `biomeNamesAreBlacklist`           | boolean | `true`                    | `true`: Die Namen in `biomeNames` werden blockiert. `false`: Nur diese Namen generieren                                                                                                                                                                                                                                                                                        |
| `blockBiomeDimensions`             | Liste   | `["minecraft:overworld"]` | Die Dimensionen, in denen Biome blockiert werden. Leer heißt jede                                                                                                                                                                                                                                                                                                              |
| `blockBiomeDimensionsAreBlacklist` | boolean | `false`                   | `true`: Das Blockieren überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                                                                                                                     |

`biomeNames`, `biomeWhitelist` und `flatBedrockBiomes` nehmen neben einfachen Namen auch Muster- und Kombinationseinträge an. Das sperrt die Badlands, jedes Biom, dessen Registername auf `ocean` endet, und jedes Biom mit `ocean` im Namen, das zugleich der Deep Ocean oder der Cold Ocean ist:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Eintrag                  | Trifft                                                                                                                                                          |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | Ein Anzeigename oder ein vollständiger Registername, in jeder Schreibweise                                                                                      |
| `"#tag"`                 | Biome in einem Biom-Tag wie `#minecraft:is_ocean` oder ein Biomtyp-Wort wie `#ocean`. Nicht in `biomeWhitelist`                                                 |
| `{"regex": "<pattern>"}` | Biome, deren vollständiger Registername, etwa `minecraft:deep_ocean`, das ganze Muster trifft. In `biomeWhitelist` prüft der Eintrag das Biom, nicht die Mod-ID |
| `{"and": [<entries>]}`   | Biome, die jeden Eintrag darin treffen                                                                                                                          |
| `{"or": [<entries>]}`    | Biome, die mindestens einen Eintrag darin treffen                                                                                                               |

Ein Eintrag innerhalb von `and` oder `or` ist ein einfacher Name oder ein anderes Objekt. Ein Muster, das kein gültiger Regex ist, wird mit Datei, Liste und Muster protokolliert, und sein Eintrag wird ignoriert. Ein Muster, das auf kein registriertes Biom passt, wird ebenfalls protokolliert. Die vollständige Tabelle steht auf der Referenzseite.

#### Features und Seen nach Biom

*was jede Gruppe tut*

**Ein Biom-Eintrag kann Welt-Features entfernen und einen See hinzufügen.** Das Objekt `biomes` in `settings` nimmt einen Eintrag je Biom, benannt nach seiner ID oder einem Anzeigenamen. `remove_features` listet Features, die in den genannten Biomen nicht mehr erzeugt werden. `lakes` fügt darin einen See aus einem gewählten Block hinzu.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| Schlüssel         | Typ           | Standard | Was er macht                                                                                                                                                                                                                                           |
| ----------------- | ------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | Liste von IDs | keine    | Platzierte Features, die in den genannten Biomen nicht mehr erzeugt werden, nach ID wie `minecraft:trees_plains`. Eine ID, auf die kein platziertes Feature des Spiels, eines Mods oder eines Packs antwortet, wird einmal protokolliert und ignoriert |
| `lakes`           | Objekt        | keine    | Fügt einen See aus `block` in den genannten Biomen hinzu, als eigenes platziertes Feature. Ein Lavasee liegt unterirdisch, ein See aus einem anderen Block an der Oberfläche                                                                           |
| `lakes.block`     | Block-ID      | keine    | Der Block, mit dem der See gefüllt wird, `minecraft:water`, `minecraft:lava` oder ein anderer Block. Pflichtangabe                                                                                                                                     |
| `lakes.chance`    | ganze Zahl    | `4`      | Einer von so vielen Chunks bekommt einen See. `1` ist jeder Chunk. Ein Wert, der keine ganze Zahl von 1 oder mehr ist, wird protokolliert, und `4` wird benutzt                                                                                        |

### Generatoren

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` entscheidet diese Gruppe. Die Weltgenerierung anderer Mods nach Mod und danach sperren, was sie erzeugt. Ein Generator ist ein platziertes Feature und gehört dem Namespace seiner ID; die eigenen Features von Minecraft, die dieses Mods und die Worldgen-Einträge eines Packs werden nie gesperrt.

| Einstellung                            | Typ                              | Standard                  | Was sie macht                                                                                                                                                                                                                                                                                     |
| -------------------------------------- | -------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                          | `false`                   | `true`: Hindert jeden Mod daran, über seine eigenen platzierten Features zu generieren, womit Mods Schleiminseln, Höhlenkristalle und dergleichen hinzufügen. Nur die Mods in generatorWhitelist generieren weiter. `false`: Generatoren laufen wie gewohnt                                       |
| `generatorWhitelist`                   | Liste von Mod-IDs                | `["minecraft"]`           | Die Mods, die weiter generieren dürfen, solange `blockWorldGenerators` auf `true` steht                                                                                                                                                                                                           |
| `blockedGenerators`                    | Liste von Mod-IDs oder ID-Teilen | leer                      | Einzelne Generatoren, die rundweg gesperrt werden, was die Whitelist auch sagt, nach Mod-ID oder nach einem Teil der ID eines platzierten Features                                                                                                                                                |
| `blockGeneratorDimensions`             | Liste                            | `["minecraft:overworld"]` | Die Dimensionen, für die das Sperren von Generatoren gilt. Leer heißt jede                                                                                                                                                                                                                        |
| `blockGeneratorDimensionsAreBlacklist` | boolean                          | `false`                   | `true`: Das Sperren überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                                           |
| `generatorTypes`                       | Liste                            | leer                      | Typen, für die das gilt, gleich wem der Generator gehört und was die Whitelist sagt: `ores`, `structures`, `flora`, `lakes`, `terrain` oder `unknown` für die, auf die nichts passte. Der Typ kommt aus Wörtern in der ID des Features, `crystal_ore` ist also ores und `slime_island` structures |
| `generatorTypesAreBlacklist`           | boolean                          | `true`                    | `true`: Die Typen in `generatorTypes` werden gesperrt. `false`: Nur diese Typen generieren                                                                                                                                                                                                        |
| `generatorTypeMap`                     | Liste von `muster=typ`           | leer                      | Typen für Generatoren, die die ID nicht beschreibt; das Muster ist eine Mod-ID oder ein Teil einer Feature-ID, z. B. mymod=ores. Zugeordnete Einträge werden vor den eingebauten Wörtern geprüft und korrigieren so auch einen, den die Wörter falsch lesen                                       |
| `logBlockedGenerators`                 | boolean                          | `true`                    | `true`: Protokolliert jeden Generator beim ersten Sperren mit dem Typ, den er bekommen hat. `/rdplserver generators` zeigt die laufenden Summen nach Mod und Typ. `false`: Dafür wird nichts protokolliert                                                                                        |

### Ersetzungen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` entscheidet diese Gruppe. Blockersetzung in Chunks, die es schon gibt.

| Einstellung                              | Typ                 | Standard | Was sie macht                                                                                                                                                                                                                                                                          |
| ---------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | Liste               | leer     | Blöcke, die beim Laden aus Chunks getauscht werden, geschrieben als block=block mit optionalem Zustand auf beiden Seiten, etwa minecraft:andesite=minecraft:stone oder minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Jeder Chunk wird einmal bearbeitet, neue eingeschlossen |
| `blockReplacementDimensions`             | Liste               | leer     | Die Dimensionen, für die das gilt. Leer heißt jede                                                                                                                                                                                                                                     |
| `blockReplacementDimensionsAreBlacklist` | boolean             | `false`  | `true`: Das Ersetzen überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                               |
| `blockReplacementMinHeight`              | int, -2032 bis 2031 | `-64`    | Das niedrigste y, das betrachtet wird                                                                                                                                                                                                                                                  |
| `blockReplacementMaxHeight`              | int, -2032 bis 2031 | `319`    | Das höchste y, das betrachtet wird                                                                                                                                                                                                                                                     |
| `blockReplacementKey`                    | Text                | `0000`   | Ändere ihn, und jeder Chunk durchläuft das Ersetzen erneut                                                                                                                                                                                                                             |
| `logBlockReplacements`                   | boolean             | `true`   | `true`: Protokolliert die erste Ersetzung jeder Art und eine Summe, wenn eine Welt aufholt. `false`: Dafür wird nichts protokolliert                                                                                                                                                   |

### Dörfer und Städte

*was jede gruppe macht*

`control.villages` entscheidet diese Gruppe. Die Stadt- und Dorfstraßen, die ein Pack anlegt: ihre Form, Ausstattung, Brücken, Tunnel, Gleise, Grundstücke und der Platz.

#### Dorfwege

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**Blöcke mischen.** Einige Block-Einstellungen nehmen statt eines Blocks eine Mischung: Blöcke durch Kommas getrennt, jeder mit einem Leerzeichen und einem Gewicht dahinter, etwa `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Ein Block ohne Gewicht zählt einfach. Jeder gesetzte Block würfelt die Mischung aus dem Welt-Seed und seiner Position aus, dieselbe Welt baut also immer dasselbe Muster. Eine Mischung nehmen `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` und `villageSewerMossBlock`. Alle anderen Block-Einstellungen nehmen durchgehend den ersten Block einer Mischung.

| Einstellung                | Typ                       | Standard               | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------- | ------------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | Text                      | leer                   | Die Wegoberfläche, wenn terrainAdaptation Stadtstraßen legt. Leer behält den Block, den das Biom nehmen würde: Sandstein über Sand, Terrakotta in den Badlands, Trampelpfad über Erde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathExtraWidth`    | int, 0 oder mehr          | `0`                    | Zusätzliche Blöcke Straßenbreite je Seite über die üblichen 3 hinaus, wenn terrainAdaptation die Straßen legt. Verbreitert die Straßen selbst, sodass die Blocks dazwischen von breiten Straßen zurücktreten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageBlockSizes`        | Liste von `größe=gewicht` | leer                   | Wie tief die Blocks zwischen den parallelen Straßen einer Stadt sind, je Viertel einmal aus seiner Platzlage gewürfelt. Leer bemisst jeden Block nach dem größten Grundstück, das das Pack mitbringt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageCitySpacing`       | int, 0 bis 256            | `16`                   | Wie weit auseinander Stadtviertel gesät werden, in Vierteln, deren Größe sich aus den Grundstücken ergibt (zweimal das größte Grundstück, dazu ein Platz und eine Straße je Seite, auf 16 Blöcke aufgerundet, mindestens 96): ein Viertel in jedem Quadrat aus so vielen trägt eine Stadt, und bei 1 ist jedes Viertel eine, ein Platz mit dem Brunnen in der Mitte und Straßen heraus, die an die des nächsten Viertels anschließen. 0 sät keine. Setzt das Pack den Wert nicht, legt ihn `structureSpacing` villages=chunks fest, mindestens 9 Chunks. Ein Quadrat gründet seine Stadt auf seinem flachsten Viertel, mit höchstens 10 Blöcken zwischen höchstem und tiefstem Punkt, in einem Dorfbiom (`structureBiomes` villages= wählt diese aus) und nicht dort, wo ein Waldanwesen entstehen könnte; `structureSeparation`, `structureMinDistanceFromSpawn` und `structureMost` villages= halten Städte auseinander, wie sie Dörfer auseinanderhielten, und `structureAt` villages=x,z gründet Städte nur dort, wo es sie festlegt. Eine Stadt wächst nur auf Viertel in Reichweite ihres ersten Brunnens, deren Boden um nicht mehr als 6 Blöcke ansteigt und über der Wasserlinie bleibt, und eine Stadt aus zwei oder weniger Grundstücken und Brunnen wird nicht gebaut |
| `villagePathAlleyBlock`    | Block                     | leer                   | Der Belag einer Gasse, eines Weges, der für Linien und Gehwege zu schmal ist. Eine Gasse läuft zwischen den Gehwegen der Straßen, auf die sie trifft, und hat selbst keine; wo sie auf eine Straße trifft, wird kein Übergang gemalt. Leer legt Gassen mit dem Wegblock                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathAlleyChance`   | int, 0 oder mehr          | `0`                    | Die Wahrscheinlichkeit in Prozent, dass eine Straße als Gasse gelegt wird statt in voller Breite. 0 legt keine Gassen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathMinimumWidth`  | int, 0 oder mehr          | `0`                    | Die schmalste erlaubte Straße. Eine Straße, die schmaler gelegt würde, wird gar nicht gelegt, und das Viertel ordnet sich um die Lücke herum an. 0 lehnt nie ab                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathFlatRun`       | int, 0 oder mehr          | `6`                    | Straßen bleiben mindestens so viele Blöcke lang auf derselben Höhe, bevor sie eine Stufe machen, an Weltkoordinaten verankert, damit Abschnitte über Teile hinweg übereinstimmen. 0 oder 1 lässt eine Straße bei jedem Block eine Stufe machen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePlotsLeast`        | int, 0 oder mehr          | `0`                    | Auf wie viele Grundstücke eine Stadt wächst: Ring um Ring kommen Viertel um ihre Mitte dazu, bis sie mindestens so viele haben, nie mehr als villagePlotsMost. 0 legt nur das mittlere Viertel an                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePlotsMost`         | int, 0 oder mehr          | `0`                    | Die meisten Grundstücke, die eine Stadt haben darf: das Wachstum hält vor dem Viertel an, das darüber hinausginge, kein Viertel setzt mehr, und ein Viertel, das die Zahl erreicht, lässt die Gassen weg, an denen kein Grundstück liegt. 0 setzt keine Obergrenze                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePlotsBackRow`      | boolean                   | `true`                 | `true`: sobald das Dorf gewachsen ist, setzt ein zweiter Durchgang hinter jedes Grundstück an einer Straße ein weiteres, ihm zugewandt, mit demselben Wurf und derselben Platzprüfung, damit das Innere eines Blocks zwischen zwei Straßen bebaut wird statt leer zu bleiben. `false`: das Innere eines Blocks zwischen zwei Straßen bleibt leer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageTieStreets`        | boolean                   | `true`                 | `true`: Ein Viertel, das seine Straßen nicht bis zum stehenden Dorf wachsen lassen kann, bekommt eine gerade Verbindungsstraße zur nächsten Straße, mit der es fluchtet. `false`: Ein solches Viertel wird wieder abgeräumt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villageLayout`            | Text                      | leer                   | Ein Stadtplan, nach dem das Viertel ausgelegt wird, statt es zu planen, benannt wie mypack:downtown und aus dem citymaps-Ordner dieses Packs gelesen. Leer plant das Viertel wie gewohnt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathCenterBlock`   | Block                     | leer                   | Eine Mittellinie den Weg entlang. Leer zeichnet keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathCenterDash`    | int, 0 oder mehr          | `0`                    | Strichelt diese Linie: N Blöcke Linie, dann ein Block Weg. An Weltkoordinaten verankert, sodass die Striche eines Wegstücks im nächsten weiterlaufen. `0` lässt sie durchgezogen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLineBlock`     | Block                     | leer                   | Randlinien zwischen Weg und Gehweg. Leer zeichnet keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathSidewalkBlock` | Block                     | leer                   | Gehwege, auf Weghöhe außerhalb der Randlinien gelegt. Leer legt keine                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathSidewalkWidth` | int, 0 oder mehr          | `2`                    | Wie breit jeder Gehweg ist, sobald `villagePathSidewalkBlock` gesetzt ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampBlock`     | Text                      | `minecraft:oak_fence`  | Der Block, aus dem eine Laterne an einer Straße gebaut wird, villagePathLampHeight hoch am Bordstein gestapelt. Eine Straße oder Gasse stellt eine an jedes Ende, eine dorthin, wo eine andere Straße auf sie trifft, und dazwischen alle 7 bis 12 Blöcke eine, auf ihrer tieferen Seite und auf der anderen nur, wo jene keinen Platz hat, und eine Wendeschleife säumt ihren Rand damit. Keine steht auf einer Brücke, in einem Tunnel oder innerhalb von zwei Blöcken um eine Tür. Leer stellt keine Laternen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampHeight`    | int, 1 oder mehr          | `3`                    | Wie viele Blöcke hoch der Mast bis zu seinem Kopf steht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampTopBlock`  | Block                     | `minecraft:black_wool` | Der Kopf oben auf dem Mast. Leer lässt ihn kahl                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampSideBlock` | Block                     | `minecraft:torch`      | Das Licht, das an jeder Seite des Kopfes nach außen hängt. Leer hängt keines                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathLampStructure` | Text                      | leer                   | Eine Strukturdatei, die als ganze Laterne gesetzt wird, statt die drei Laternenblöcke zu stapeln, benannt `mypack:street_lamp` und aus dem `structures`-Ordner dieses Packs gelesen. Sie wird auf den Laternenplatz zentriert, ihre unterste Lage auf dem Bordstein, und die gesetzten Blöcke werden gehalten, damit nichts sie überschreibt. Leer stapelt die Blöcke                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villageWellStructure`     | Liste                     | leer                   | Strukturdateien, die als Mittelpunkt jedes Platzes gesetzt werden, ein gewichteter Eintrag je Zeile, geschrieben name=weight wie mypack:plaza_spire=3, einmal je Platz ausgelost. Sie wird auf ein sechs Blöcke großes Quadrat zentriert, das freigeräumt und mit villagePathBlock gepflastert wird, ihre unterste Lage auf diesem Boden. Leer, der Anteil empty oder eine Struktur, die sich nicht laden lässt, baut dort stattdessen den Brunnen des Spiels selbst. Ein Eintrag, der nicht als name=weight geschrieben ist, wird ausgelassen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathDeadEnds`      | Liste                     | leer                   | Wie eine Straße abgeschlossen wird, die tot endet, ein Eintrag je Zeile, je Ende ausgelost: sidewalk pflastert die letzte Reihe mit dem Gehwegblock und barrier stellt villagePathBridgeBarrierBlock in villagePathBridgeBarrierHeight Höhe an ihr entlang auf; jeder andere Eintrag wird übergangen. Beide schließen nur ein Ende, das keine Wendeschleife bekommen hat, ein Stil, dessen Block nicht gesetzt ist, fällt aus der Auslosung, und ein Gassenende nimmt nur barrier. Leer lässt solche Enden offen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathIntersects`    | Liste                     | leer                   | Muster, die an Kreuzungen gemalt werden, benannt nach Registrierungsschlüssel aus `<namespace>/pathintersects/` eines Packs. Ein Eintrag malt jede Kreuzung gleich; mehrere werden je Kreuzung nach Gewicht gewählt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

**Kreuzungsmuster.** `villagePathIntersects` nennt Dateien, die ein Pack mitbringt, jede davon ein kleines Bild davon, was dort gemalt wird, wo Straßen sich treffen, gezeichnet als Zeilen aus einzelnen Zeichen, ein Zeichen je Block.

`<namespace>/pathintersects/*.json`

Der Pfad der Datei ist der Registrierungsschlüssel des Musters, den `villagePathIntersects` dann nennt.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Schlüssel | Wert                                    | Standard      | Was er macht                                                                                                                                                                                                                                                                          |
| --------- | --------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`    | Text                                    | der Dateiname | Eine Bezeichnung für das Muster. Sie ändert nichts daran, wie es gemalt wird                                                                                                                                                                                                          |
| `weight`  | int, ab 1                               | `1`           | Anteil der Kreuzungen, die dieses Muster gewinnt, wenn mehrere genannt sind                                                                                                                                                                                                           |
| `legend`  | Objekt aus einem Zeichen zu einem Block | keines        | Die Zeichen, die die Zeilen über die Rollen unten hinaus nutzen dürfen. Ein Zeichen, das bereits eine Rolle ist, wird mit einer Logzeile abgelehnt                                                                                                                                    |
| `mouth`   | Liste aus Text                          | keine         | Zeilen, die auf jeder Zufahrt außerhalb der kreuzenden Straße gemalt werden. Die erste Zeile liegt der Kreuzung am nächsten, die übrigen gehen nach außen. Die Zeichen laufen quer über die Straße und wiederholen sich, wo eine Zeile kürzer ist als die Straße breit                |
| `corner`  | Liste aus Text                          | keine         | Zeilen, die in der Kreuzung selbst gemalt werden. Die erste Zeile liegt der Kante der kreuzenden Straße am nächsten, und in einer Zeile liegt das erste Zeichen der eigenen Straßenkante am nächsten, weiter nach innen. Eine Zelle, die das Bild nicht erreicht, bleibt unangetastet |

Fünf Zeichen sind Rollen statt Blöcke und folgen damit dem, womit die Straße ohnehin schon gedeckt ist: `r` ist die Straßenoberfläche, `l` die Randlinie, `s` der Gehweg, `.` lässt den Block genau so, wie er war, und `c` ist reserviert und malt die Straßenoberfläche. Eine Rolle, deren Block das Pack nie gesetzt hat, fällt auf die Straßenoberfläche zurück, und jedes andere Zeichen wird in der `legend` nachgeschlagen und fällt ebenfalls auf die Straßenoberfläche zurück. Ein Muster ohne `mouth` und ohne `corner` wird verworfen und mit einer Logzeile vermerkt.

Welches Muster eine Kreuzung bekommt, wird aus dem Weltseed und der Lage der Kreuzung berechnet, dieselbe Welt malt ihre Kreuzungen also immer gleich. Gemalt wird ein Muster nur dort, wo drei oder mehr Straßen zusammentreffen, an einer Kreuzung wie am Platz eines Brunnens; wo sich nur zwei Straßen treffen, entsteht eine schlichte Ecke.

#### Dorfbrücken und Stege

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| Einstellung                      | Typ              | Standard                                   | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                          |
| -------------------------------- | ---------------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | Text             | leer                                       | Die Oberfläche selbst dort, wo der Boden blanker Fels ist, und die Pfeiler und Beine unter einer Straße über Wasser. Leer behält Vanilla-Kies, in Wüstenstädten Sandstein                                                                                                                                                                                                                                                              |
| `villagePathBridgeBlock`         | Text             | leer                                       | Womit eine Straße oder ein Steg Wasser überquert. Leer deckt sie mit Brettern aus dem Holz des Dorfes: Akazie in einem Savannendorf, Fichte in einem Taigadorf, sonst Eiche                                                                                                                                                                                                                                                            |
| `villagePathBridgeSidewalkBlock` | Block            | leer                                       | Deckt den Gehweg dort, wo ein Weg Wasser überquert. Leer führt den normalen Gehwegblock hinüber                                                                                                                                                                                                                                                                                                                                        |
| `villagePathBridgeBarrierBlock`  | Block            | leer                                       | Geländer, an beiden Kanten eines Brückendecks aufgestapelt. Wo das Deck auf Boden aufliegt, steht keines. Leer baut keine                                                                                                                                                                                                                                                                                                              |
| `villagePathBridgeBarrierHeight` | int, 1 oder mehr | `1`                                        | Wie viele Blöcke hoch diese Geländer stehen                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathBridgeDrop`          | int, 0 oder mehr | `0`                                        | Wie weit die Trasse einer Straße frei über dem Boden stehen muss, ehe der Abgrund darunter überbrückt statt aufgefüllt wird. `0` hält Straßen am Boden: sie überbrücken nur Wasser. `3` ist die Regel, der eine Trestle-Brücke einer Eisenbahn folgt. Das ändert die Trasse, nicht nur die Ausstattung                                                                                                                                 |
| `villagePathVergeBlock`          | Text             | leer                                       | Der Block, mit dem der Boden neben einer Straße und unter einem Grundstück aufgefüllt wird, wo die Stadt Land schaffen muss: die Rillen zwischen Grundstücken und die Auffüllung bis zu einer Straße über eine Lücke, die dort stattdessen mit villagePathBridgeBlock gedeckt wird, wo die Straße eine Brücke ist. Leer folgt dem Boden, auf dem er steht, und legt Sand, Terrakotta, Kies oder Erde mit Gras obenauf, wo es Erde wäre |
| `villagePathVergeWaterBlock`     | Block            | `minecraft:oak_planks`                     | Was aus dieser Füllung wird, wo sie über Wasser steht, damit ein auf einen See hinausgeführter Randstreifen keine Erdsäule ist. Er kleidet auch eine über Wasser stehengebliebene Steinstufe                                                                                                                                                                                                                                           |
| `villagePathBridgeFrameBlock`    | Block            | leer                                       | Ein Portalrahmen über einer langen Brücke: je ein Pfosten neben dem Deck und ein Querbalken darüber. Jeder Rahmen trägt unter dem Deck einen Pfeiler bis zum Grund, und in seiner Reihe wird keine Laterne aufgestellt. Leer baut keinen                                                                                                                                                                                               |
| `villagePathBridgeFrameTopBlock` | Block            | leer                                       | Der Querbalken oben auf diesem Rahmen. Leer nimmt `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathBridgeFrameHeight`   | int, 1 oder mehr | `4`                                        | Wie viele Blöcke lichte Höhe der Rahmen über dem Deck lässt; der Balken liegt einen Block darüber                                                                                                                                                                                                                                                                                                                                      |
| `villagePathBridgeFrameRun`      | int, 1 oder mehr | `24`                                       | Wie viele Reihen die Rahmen auseinanderstehen, wenn eine Brücke für mehrere lang genug ist. Sie werden symmetrisch um die Mitte des überbrückten Laufs verteilt                                                                                                                                                                                                                                                                        |
| `villagePathBridgeFrameLeast`    | int, 1 oder mehr | `24`                                       | Der kürzeste überbrückte Lauf, der überhaupt einen Rahmen bekommt. Eine kürzere Brücke bleibt schlicht                                                                                                                                                                                                                                                                                                                                 |
| `villagePathPiers`               | Liste            | leer                                       | Stegformen für eine Straße, die über dem Wasser tot endet: der überbrückte Auslauf wird zum Steg statt zu einer Brücke ins Nirgendwo. Die Formen sind railed, pilings und boardwalk; mehrere Einträge losen je Steg eine aus. Leer bleibt ein solcher Auslauf eine schlichte Brücke                                                                                                                                                    |
| `villagePathPierCargo`           | Liste            | leer                                       | Fracht, die innen an den Geländern eines Stegs steht, als block=gewicht-Einträge, block=gewicht,höhe zum Stapeln oder empty=gewicht für den Anteil, der frei bleibt. Ein Block darf seinen Zustand in eckigen Klammern tragen, und einer mit Ausrichtung dreht sich zur Mitte des Stegs. Eine Höhe außerhalb von 1 bis 8 stellt einen Block. Jede zweite Reihe lost die Liste auf beiden Seiten aus. Leer bleibt ein Steg leer         |
| `villagePathPierLoot`            | Text             | `resourcedatapackloader:chests/pier_cargo` | Die Beutetabelle, aus der Frachtblöcke mit Inventar gefüllt werden, ausgelost beim ersten Öffnen. Ein Pack kann die eingebaute Tabelle ersetzen, indem es unter diesem Namen eine eigene Beutetabelle mitliefert. Leer bleiben sie leer                                                                                                                                                                                                |

#### Dorftunnel

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| Einstellung                   | Typ              | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------- | ---------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathTunnelBlock`      | Text             | leer     | Der Block, mit dem eine Straße dort ausgekleidet wird, wo sie einen Hügel durchbohrt, statt ihn aufzuschneiden: die Wände zu beiden Seiten der Röhre und die Decke darüber. Leer bohrt keine Tunnel und lässt eine Straße den Hügel hinaufsteigen                                                                                                                                    |
| `villagePathTunnelDepth`      | int, 1 oder mehr | `10`     | Wie viel Boden über der Fahrbahn stehen muss, bevor ein Abschnitt gebohrt statt aufgeschnitten wird. Eine Erhebung, die über zwölf Reihen oder mehr so tief über der Straße liegt, wird eben gehalten und durchbohrt, ihre flacheren Zufahrten werden aufgeschnitten; eine kürzere Kuppe wird wie bisher aufgeschnitten. Zählt erst, wenn `villagePathTunnelBlock` einen Block nennt |
| `villagePathTunnelLightBlock` | Block            | leer     | Ein Licht, das entlang der Mittellinie in die Tunneldecke gesetzt wird. Leer setzt keins                                                                                                                                                                                                                                                                                             |
| `villagePathTunnelLightRun`   | int, 1 oder mehr | `8`      | Wie viele Blöcke diese Lichter auseinander sitzen. An Weltkoordinaten verankert, damit die Lichter eines Straßenstücks im nächsten weiterlaufen; ein Tunnel, der zu kurz ist, um eine dieser Stellen zu erreichen, wird einmal beleuchtet, in seiner Mitte                                                                                                                           |

#### Dorfkanalisation

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| Einstellung                | Typ              | Standard          | Was sie macht                                                                                                                                                                                                                                                                                                                                                                |
| -------------------------- | ---------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | Blockname        | leer              | Der Block, mit dem ein Kanal unter den Straßen und Gassen eines Dorfes ausgekleidet wird: Boden, beide Wände und Decke. Leer gräbt keine Kanäle                                                                                                                                                                                                                              |
| `villageSewerDepth`        | int, 4 oder mehr | `8`               | Wie weit unter der Straßenoberfläche der Kanalboden liegt. Der Kanal folgt seiner Straße, eine steigende Straße trägt also einen steigenden Kanal. Braucht `villageSewerBlock`                                                                                                                                                                                               |
| `villageSewerHeight`       | int, 2 oder mehr | `3`               | Wie viele Blöcke Kopfhöhe über dem Gehweg stehen                                                                                                                                                                                                                                                                                                                             |
| `villageSewerWidth`        | int, 3 oder mehr | `5`               | Wie breit der Kanal läuft, quer gezählt einschließlich seiner beiden Wände. Eine gerade Zahl wird aufgerundet, damit die Rinne die Mitte behält                                                                                                                                                                                                                              |
| `villageSewerWaterBlock`   | Blockname        | `minecraft:water` | Was die Rinne in der Mitte füllt. Leer lässt sie trocken                                                                                                                                                                                                                                                                                                                     |
| `villageSewerWalkBlock`    | Blockname        | leer              | Womit die Gehwege beiderseits der Rinne belegt sind. Leer läuft man auf dem Auskleidungsblock                                                                                                                                                                                                                                                                                |
| `villageSewerLightBlock`   | Blockname        | leer              | Der Block, der über der Rinne als Licht in die Decke gesetzt wird. Leer beleuchtet nichts                                                                                                                                                                                                                                                                                    |
| `villageSewerLightRun`     | int, 1 oder mehr | `8`               | Wie viele Blöcke diese Lichter auseinander sitzen. An Weltkoordinaten verankert, damit die Lichter eines Straßenstücks im nächsten weiterlaufen                                                                                                                                                                                                                              |
| `villageSewerLadderBlock`  | Text             | leer              | Der Block, an dem ein Einstiegsschacht erklommen wird, von der Straße bis zur Kanaldecke gesetzt. Leer lässt den Schacht offen                                                                                                                                                                                                                                               |
| `villageSewerCoverBlock`   | Blockname        | leer              | Der Block, der einen Einstieg abdeckt, bündig in eine Ost-West-Straße gesetzt, wo eine Straße oder Gasse auf sie trifft, und auf dem Platz, wo diese Straße den Kanalring kreuzt. Eine hölzerne Falltür ist die übliche Wahl: eine eiserne braucht ein Redstone-Signal und lässt sich von Hand nicht öffnen, was den Kanal verschließt. Leer lässt die Schachtmündung offen  |
| `villageSewerMossBlock`    | Blockname        | leer              | Ein zweiter Block, der hier und da in die Auskleidung gemischt wird, bemooster Stein unter glattem etwa. Leer kleidet den Kanal durchgehend mit einem Block aus                                                                                                                                                                                                              |
| `villageSewerMossChance`   | 0 bis 100        | `25`              | Wie viel Prozent der Auskleidungsblöcke als dieser zweite Block herauskommen. Pro Blockposition aus dem Weltseed gewürfelt, derselbe Kanal sieht also immer gleich aus                                                                                                                                                                                                       |
| `villageSewerVineBlock`    | Blockname        | leer              | Ein Block, der hier und da innen an den Kanalwänden hängt, Ranken etwa. Er hängt sich an die Wand, an der er steht. Leer hängt nichts                                                                                                                                                                                                                                        |
| `villageSewerVineChance`   | 0 bis 100        | `20`              | Wie viel Prozent der Zellen neben einer Wand ihn tragen. Pro Blockposition aus dem Weltseed gewürfelt, derselbe Kanal hängt also immer gleich                                                                                                                                                                                                                                |
| `villageSewerWellEntrance` | boolean          | `true`            | `true`: Ein Kanalring unter dem Platzring um den Brunnen, durch den der Kanal jeder Straße läuft, und je ein Gullydeckel auf dem Platz hinab auf den Ring, wo eine Ost-West-Straße ihn kreuzt, sodass die Kanalisation ein zusammenhängendes System mit Einstieg in der Stadtmitte ist. `false`: Der Kanal jeder Straße endet am Brunnen, und der Platz hat keinen Weg hinab |

**Kanalisation.** Wird `villageSewerBlock` gesetzt, gräbt die Stadt unter jeder Straße und Gasse einen Kanal, `villageSewerDepth` Blöcke unter der eigenen Oberfläche dieser Straße. Er ist kein eigenes Netz: Er folgt den Straßen, geht also überallhin, wo sie hingehen, steigt, wo sie steigen, und zwei Kanäle treffen sich unter einer Kreuzung, weil sich die Straßen darüber treffen; wo eine Straße oder Gasse an einer anderen endet, läuft ihr Kanal unter dieser weiter, bis er auf deren Kanal trifft. Eine Wendeschleife und ein Stück, das auf einer Brücke liegt, tragen keinen. Der Querschnitt ist ein ausgekleideter Boden, eine Rinne in der Mitte, gefüllt mit `villageSewerWaterBlock`, ein Gehweg zu beiden Seiten, belegt mit `villageSewerWalkBlock`, `villageSewerHeight` Blöcke freie Höhe und ein ausgekleidetes Dach, `villageSewerWidth` breit einschließlich der beiden Wände, und `villageSewerLightBlock` setzt alle `villageSewerLightRun` Blöcke ein Licht über der Rinne ins Dach. Wo eine U-Bahn-Röhre durch die Tiefe des Kanals läuft, unter der Straße oder daneben, wird der Kanal quer darüber massiv zugemauert, und ein Gleis dort bleibt unberührt. Der Kanal einer Straße endet am Ring um den Brunnen, wenn `villageSewerWellEntrance` auf `true` steht, und am Brunnen selbst, wenn es auf `false` steht. Ein Kanal steigt nie so hoch, dass er die Straße darüber stört, und ein Stück ohne Platz zwischen Straße und Weltboden wird ausgelassen statt gequetscht.

#### Dorfeisenbahnen

*dörfer und städte*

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
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| Einstellung                      | Typ                    | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                        |
| -------------------------------- | ---------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLines`               | int, 0 oder mehr       | `0`      | Wie viele Bahnlinien durch eine Stadt laufen, vor jeder Straße gelegt, damit die Stadt um sie herum wächst, jede über die ganze Länge der Stadt. Bei villageCitySpacing 1 ist jedes Viertel eine Stadt und trägt seine eigenen. 0 legt keine                                                                                                                                         |
| `villageRailSpacing`             | int, 1 oder mehr       | `48`     | Wie viele Blöcke freier Boden zwischen dem Bett einer Bahnlinie und dem der nächsten derselben Stadt mindestens liegen. 1 legt sie einen Block auseinander, so baut ein Pack ein Gleisfeld aus parallelen Linien                                                                                                                                                                     |
| `villageRailDirection`           | Text                   | `any`    | In welche Richtung die Linien laufen: `ew` von Ost nach West, `ns` von Nord nach Süd, `any` würfelt es je Stadt. `e`, `w`, `n` und `s` werden genauso gelesen                                                                                                                                                                                                                        |
| `villageRailWidth`               | int, 3 oder mehr       | `3`      | Wie breit das Gleisbett mindestens ist. `3` trägt ein Gleis in der Mitte und `5` zwei; ein Bett, dem mehr Gleise abverlangt werden, als daraufpassen, wird breiter, um sie zu tragen                                                                                                                                                                                                 |
| `villageRailBlock`               | Block                  | leer     | Das Gleis. Leer legt Vanilla-Schienen, auf denen Loren fahren; jeder andere Block wird gelegt, wie er ist                                                                                                                                                                                                                                                                            |
| `villageRailTrackSeat`           | `auto`, `on` oder `in` | `auto`   | Wo das Gleis sitzt. `auto` setzt ein Schienenblock auf das Bett und jeden anderen Block bündig in die Bettoberfläche; `on` legt es immer auf das Bett; `in` setzt es immer hinein. Ein ins Bett gesetztes Gleis ist der Weg, mit dem ein Pack ein Schienenbild aus Eisenblöcken oder Stufen statt aus Loren-Schienen legt, und ein Bahnübergang läuft dann bündig durch das Pflaster |
| `villageRailBedBlock`            | Block                  | leer     | Das Bett unter dem Gleis. Leer legt Kies                                                                                                                                                                                                                                                                                                                                             |
| `villageRailTieBlock`            | Text                   | leer     | Die Schwelle, die alle `villageRailTieRun` Reihen quer über das Bett gelegt wird. Leer legt Bretter                                                                                                                                                                                                                                                                                  |
| `villageRailTieRun`              | int, 1 oder mehr       | `2`      | Wie viele Reihen die Schwellen auseinanderliegen                                                                                                                                                                                                                                                                                                                                     |
| `villageRailTracks`              | int, 0 oder mehr       | `0`      | Wie viele Gleise das eine Bett trägt, nebeneinander und `villageRailTrackGap` auseinander. **Das Bett wird breiter, um sie alle zu tragen**, drei Gleise teilen sich also ein Gleisbett, statt zu drei Linien zu werden. `0` legt ein Gleis auf ein Bett unter fünf Blöcken Breite und zwei auf ein breiteres                                                                        |
| `villageRailTrackGap`            | int, 2 oder mehr       | `2`      | Wie viele Blöcke die Gleise auf einem Bett auseinanderliegen, Mitte zu Mitte. `2`, das Mindeste, lässt einen Block Bett zwischen ihnen, und genau das hält sie davon ab, ineinander zu schwenken, wie berührende Schienen es tun                                                                                                                                                     |
| `villageRailShoulderBlock`       | Block                  | leer     | Kleidet die äußersten Spalten des Bettes, ein Wartungspfad neben dem Gleis und die Antwort der Eisenbahn auf einen Gehweg. Leer legt keinen                                                                                                                                                                                                                                          |
| `villageRailShoulderWidth`       | int, 0 oder mehr       | `1`      | Wie viele Spalten breit diese Schulter je Seite ist, außerhalb von `villageRailWidth` hinzugefügt. Braucht `villageRailShoulderBlock`                                                                                                                                                                                                                                                |
| `villageRailPowerBlock`          | Block                  | leer     | Das Antriebsgleis, das alle `villageRailPowerRun` Reihen in die Linie gesetzt wird. Leer nimmt eine Vanilla-Antriebsschiene; ein Block, der kein Gleis ist, wird einfach dorthin gelegt                                                                                                                                                                                              |
| `villageRailPowerBase`           | Block                  | leer     | Was unter einem Antriebsgleis liegt, um es zu speisen. Leer nimmt einen Redstone-Block                                                                                                                                                                                                                                                                                               |
| `villageRailPowerRun`            | int, 0 oder mehr       | `0`      | Alle so viele Reihen wird eine Antriebsschiene über einem Redstone-Block in ein Vanilla-Gleis gesetzt, damit eine Lore weiterrollt. `0` setzt keine, und jedes andere Gleis als Vanilla-Schienen übergeht es                                                                                                                                                                         |
| `villageRailClimb`               | int, 1 oder mehr       | `8`      | Wie viele Reihen die Linie eben läuft für jeden Block, den sie steigt oder fällt. `1` legt sie so steil wie eine Straße an                                                                                                                                                                                                                                                           |
| `villageRailTail`                | int, 0 oder mehr       | `48`     | Wie weit eine Bahnlinie an beiden Enden über das letzte Viertel der Stadt hinausläuft                                                                                                                                                                                                                                                                                                |
| `villageRailSupportBlock`        | Text                   | leer     | Die Pfosten unter einer Trestle-Brücke, wo die Linie über Wasser oder einen Abgrund läuft. Leer nimmt Eichenstämme                                                                                                                                                                                                                                                                   |
| `villageRailDeckBlock`           | Text                   | leer     | Das Deck, auf dem eine Trestle-Brücke das Bett trägt. Leer nimmt Bretter                                                                                                                                                                                                                                                                                                             |
| `villageRailBarrierBlock`        | Block                  | leer     | Geländer entlang beider Kanten eines Brückendecks. Leer stellt keine auf                                                                                                                                                                                                                                                                                                             |
| `villageRailBridgeFrameBlock`    | Block                  | leer     | Ein Portalrahmen über einer langen Trestle-Brücke: je ein Pfosten an den Deckkanten und ein Balken darüber. Jede Reihe, die einen trägt, bekommt auch ihre Pfosten bis auf den Grund. Leer baut keine                                                                                                                                                                                |
| `villageRailBridgeFrameTopBlock` | Block                  | leer     | Der Balken oben auf dem Rahmen. Leer nimmt `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                             |
| `villageRailBridgeFrameHeight`   | int, 2 oder mehr       | `4`      | Wie viele Blöcke lichte Höhe der Rahmen über dem Deck lässt; der Balken liegt einen Block darüber                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameRun`      | int, 2 oder mehr       | `24`     | Wie viele Reihen die Rahmen auseinanderstehen, wenn eine Brücke für mehrere lang genug ist                                                                                                                                                                                                                                                                                           |
| `villageRailBridgeFrameLeast`    | int, 2 oder mehr       | `24`     | Die kürzeste Trestle-Brücke, die überhaupt einen Rahmen bekommt. Eine kürzere bleibt schlicht                                                                                                                                                                                                                                                                                        |
| `villageRailTunnelBlock`         | Text                   | leer     | Der Block, mit dem eine Bahnlinie verkleidet wird, wo sie sich durch einen Hügel bohrt, statt ihn zu erklimmen. Leer bohrt keine Tunnel                                                                                                                                                                                                                                              |
| `villageRailTunnelDepth`         | int, 1 oder mehr       | `6`      | Wie viel Boden über dem Bett stehen muss, ehe ein Abschnitt gebohrt statt aufgeschnitten wird. Braucht `villageRailTunnelBlock`                                                                                                                                                                                                                                                      |
| `villageRailTunnelLightBlock`    | Block                  | leer     | Ein Licht, das in die Decke eines Eisenbahntunnels entlang seiner Mittellinie gesetzt wird. Leer setzt keines                                                                                                                                                                                                                                                                        |
| `villageRailTunnelLightRun`      | int, 1 oder mehr       | `8`      | Wie viele Blöcke diese Tunnellichter auseinanderstehen, an Weltkoordinaten verankert, damit die Teile übereinstimmen                                                                                                                                                                                                                                                                 |

**Wo eine Linie verläuft.** Die Linien laufen parallel auf der Achse, die `villageRailDirection` nennt, und werden reihum vom ersten Brunnen der Stadt aus verteilt, erst auf der einen Seite, dann auf der anderen, jede mit mindestens `villageRailSpacing` Blöcken Boden zwischen ihrem Bett und dem der nächsten Linie. Eine Bahnlinie beginnt jenseits des Platzes und der Grundstücke um ihn herum und weicht zur Seite aus, wo sie längs auf einer Straße läge; eine U-Bahn beginnt in der Reihe des Brunnens und rückt auf die nächste Straße innerhalb von `villageSubwaySpacing`, damit sie unter einer Straße verläuft. Eine Linie wird vor den Grundstücken gelegt, daher steht kein Grundstück auf offenem Gleis, und sie läuft die ganze Stadt entlang und an beiden Enden noch `villageRailTail` über ihr letztes Viertel hinaus, wobei sie sieben Blöcke vor jeder anderen Stadt in ihrem Weg endet. Jedes Viertel, das sie durchquert, legt sein eigenes Stück, ob die Stadt dort gewachsen ist oder nicht.

**Steigung.** Eine Bahn steigt nicht wie eine Straße. Ihr Bett folgt dem über eine lange Strecke geglätteten Boden und ändert seine Höhe höchstens alle `villageRailClimb` Reihen um einen Block; eine U-Bahn folgt dem Boden `villageSubwayDepth` darunter, und eine Linie, die diese Tiefe irgendwo auf ihrem Weg nicht halten kann, über den sechs Blöcken, die ihre Auskleidung über dem Weltboden braucht, wird gar nicht gelegt. Wo der Boden um mehr als drei Blöcke abfällt oder Wasser ihn bedeckt, läuft die Linie auf einer Trestle-Brücke: ein Deck aus `villageRailDeckBlock` mit dem Gleis darauf oder darin, ohne Schwellen und Schulter, auf Pfosten aus `villageRailSupportBlock` unter beiden Kanten alle vier Reihen, und jeder Pfosten reicht höchstens 24 Blöcke hinab bis auf festen Boden. Wo der Boden ansteigt, wird die Linie offen eingeschnitten oder mit `villageRailTunnelBlock` durchbohrt, sobald der Boden über dem Bett auf zwölf Reihen oder mehr `villageRailTunnelDepth` tief steht; die Röhre läuft weiter, solange noch ein Block Boden sie überdeckt. Ein offener Einschnitt mit Wasser in bis zu drei Blöcken Abstand wird bis zur Wasserhöhe in der Tunnelauskleidung ummauert, und wo der Boden neben dem Bett abfällt, wird er aufgefüllt. Über dem Bett bleiben entlang der ganzen Linie vier Blöcke frei. Eine Trestle-Brücke liegt von Ende zu Ende auf einer Höhe, und das Bett zu beiden Seiten führt als Rampe zu dieser Höhe; wo das Ebenhalten einer Brücke und die Steigrate sich widersprechen, gewinnt die Ebene, und die Rampe daneben darf früher eine Stufe machen, als `villageRailClimb` sagt. Eine Trestle-Brücke von `villageRailBridgeFrameLeast` Reihen oder mehr trägt Rahmen, sobald `villageRailBridgeFrameBlock` einen Block nennt, `villageRailBridgeFrameRun` Reihen auseinander und symmetrisch um die Brückenmitte verteilt, und jede Reihe mit einem Rahmen trägt auch ihre Pfosten. Eine Reihe, in der eine Straße die Linie kreuzt, bleibt ohne Rahmen.

**Kreuzungen.** Eine Straße kreuzt eine Linie gerade hindurch. An einer Kreuzung wird die Linie über die Straße und je eine Reihe darüber hinaus eben gehalten, und die Straße wird an die Linie angepasst, nie umgekehrt, und steigt mit ihrer eigenen Neigung auf diese Höhe. Das Pflaster behält die Oberfläche, und das Gleis läuft einen Block höher darüber, oder bündig darin, wenn `villageRailTrackSeat` das Gleis ins Bett setzt, sodass eine Lore die Straße und ein Dorfbewohner das Gleis überquert. Eine Linie, die unter einer Straße hindurchgebohrt ist, die sechs oder mehr Blöcke über ihr steht, wird gar nicht gekreuzt: Die Straße behält ihre eigene Höhe und führt über den Tunnel hinweg. Diese Höhe wird am Boden der Straße gemessen, so geglättet, dass er je Reihe höchstens einen Block steigt, bevor eine Kreuzung, ein Brunnen oder eine Bahnlinie ihn festhält.

**Türstufen.** Die Stufe vor jeder Tür eines Grundstücks wird mit Boden aufgefüllt, wo der Boden abfällt, und eine steinerne Stufe, die über Wasser stehen bleibt, wird mit `villagePathVergeWaterBlock` verkleidet.

**Gleis.** Mit leerem `villageRailBlock` ist das Gleis eine Vanilla-Schiene entlang der Linie, und `villageRailPowerRun` setzt alle so viele Reihen eine eingeschaltete Antriebsschiene über einen Redstone-Block, damit eine Lore die ganze Linie fährt; ein ins Bett gesetztes Gleis trägt keine Antriebsschienen. Ein Pack, das Eisenblöcke, Gitter oder etwas anderes möchte, nennt stattdessen diese: Ein Block mit einer Achse, etwa ein Stamm, wird entlang der Linie gedreht, jeder andere wird so gelegt, wie er ist. Jeder Bahn-, U-Bahn-, Stations- und Kanalblock darf seinen Zustand in eckigen Klammern tragen, und Blöcke mischen weiter oben nennt die Einstellungen, deren gewichtete Mischung Block für Block gezogen wird.

#### Dorf-U-Bahnen

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| Einstellung                     | Typ              | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                             |
| ------------------------------- | ---------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | int, 0 oder mehr | `0`      | Wie viele unterirdische Bahnlinien eine Stadt gräbt. 0 gräbt keine und würfelt nichts, die Stadt wird also genau so angelegt, wie sie ohne sie wäre                                                                                                                                                                                                       |
| `villageSubwayDepth`            | int, 6 oder mehr | `24`     | Wie tief unter der Oberfläche das Bett liegt. Das Gefälle der Linie richtet sich nach dem Boden über ihr, sie folgt dem Gelände also in dieser Tiefe, statt eben zu verlaufen                                                                                                                                                                             |
| `villageSubwaySpacing`          | int, 1 oder mehr | `64`     | Wie weit die U-Bahn-Linien einer Stadt voneinander entfernt gehalten werden                                                                                                                                                                                                                                                                               |
| `villageSubwayDirection`        | Text             | `any`    | In welche Richtung U-Bahn-Linien verlaufen: ew für Ost nach West, ns für Nord nach Süd oder any, um je Stadt zu würfeln                                                                                                                                                                                                                                   |
| `villageSubwayWidth`            | int, 3 oder mehr | `3`      | Wie breit das Bett ist, ohne Schultern                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayBlock`            | Block            | leer     | Der Gleisblock. Leer legt Vanilla-Schienen                                                                                                                                                                                                                                                                                                                |
| `villageSubwayTrackSeat`        | Text             | `auto`   | Ob das Gleis auf dem Bett liegt, darin, oder `auto`, damit der Block entscheidet                                                                                                                                                                                                                                                                          |
| `villageSubwayBedBlock`         | Block            | leer     | Der Block, aus dem das Bett besteht. Leer nimmt Kies                                                                                                                                                                                                                                                                                                      |
| `villageSubwayTieBlock`         | Block            | leer     | Der Block, der als Schwellen quer über das Bett gelegt wird. Leer nimmt Bretter                                                                                                                                                                                                                                                                           |
| `villageSubwayTieRun`           | int, 1 oder mehr | `2`      | Wie viele Blöcke Abstand die Schwellen haben                                                                                                                                                                                                                                                                                                              |
| `villageSubwayTracks`           | int, 0 oder mehr | `0`      | Wie viele parallele Gleise das Bett trägt. 0 nimmt so viele, wie die Breite zulässt                                                                                                                                                                                                                                                                       |
| `villageSubwayTrackGap`         | int, 2 oder mehr | `2`      | Wie weit parallele Gleise auseinanderliegen                                                                                                                                                                                                                                                                                                               |
| `villageSubwayShoulderBlock`    | Block            | leer     | Der Block zu beiden Seiten des Bettes. Leer lässt keine Schulter                                                                                                                                                                                                                                                                                          |
| `villageSubwayShoulderWidth`    | int, 0 oder mehr | `1`      | Wie breit diese Schulter ist                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayPowerBlock`       | Block            | leer     | Der Block für das angetriebene Gleis. Leer nimmt Vanilla-Antriebsschienen                                                                                                                                                                                                                                                                                 |
| `villageSubwayPowerBase`        | Block            | leer     | Der Block, der unter ein angetriebenes Gleis gesetzt wird, um es zu treiben. Leer nimmt einen Redstone-Block                                                                                                                                                                                                                                              |
| `villageSubwayPowerRun`         | int, 0 oder mehr | `0`      | Wie viele Blöcke Abstand die Antriebsschienen haben. 0 legt keine                                                                                                                                                                                                                                                                                         |
| `villageSubwayTunnelBlock`      | Text             | leer     | Der Block, mit dem die Röhre ausgekleidet wird: die Wände zu beiden Seiten und die Decke darüber. Leer gräbt die Röhre und ihre Stationen ohne Auskleidung                                                                                                                                                                                                |
| `villageSubwayTunnelLightBlock` | Block            | leer     | Der Block, der als Licht in die Tunneldecke gesetzt wird. Leer beleuchtet nichts                                                                                                                                                                                                                                                                          |
| `villageSubwayTunnelLightRun`   | int, 1 oder mehr | `8`      | Wie viele Blöcke Abstand diese Lichter haben, an Weltkoordinaten verankert, damit die Teilstücke übereinstimmen                                                                                                                                                                                                                                           |
| `villageSubwayClimb`            | int, 1 oder mehr | `8`      | Wie viele Blöcke eine Linie läuft, bevor sie einen Block steigen oder fallen darf                                                                                                                                                                                                                                                                         |
| `villageSubwayTail`             | int, 0 oder mehr | `48`     | Wie weit über die eigenen Teile der Stadt hinaus eine Linie läuft, bevor sie endet                                                                                                                                                                                                                                                                        |
| `villageSubwaySurfaces`         | int, 0 bis 100   | `25`     | Die Chance in Hundert, dass eine U-Bahn-Linie an einem Ende an die Oberfläche steigt und von dort als gewöhnliche Bahn weiterläuft, Tunnel hinter sich und offenes Gleis vor sich. Der Aufstieg braucht villageSubwayClimb Reihen je Block, eine tiefe Linie braucht also einen langen Lauf nach oben. 0 hält jede U-Bahn auf ganzer Länge unter der Erde |

**Aufstieg.** `villageSubwaySurfaces` ist die Chance in Hundert, dass eine Linie, statt von Ende zu Ende vergraben zu bleiben, an einem Ende an die Oberfläche steigt und von dort als gewöhnliche Bahn weiterläuft: Tunnel hinter sich, offenes Gleis voraus. Der Aufstieg hält sich an `villageSubwayClimb`, einen Block je so viele Reihen, daher braucht eine Linie in `villageSubwayDepth` Tiefe allein für die Rampe Tiefe mal Steigung Reihen und danach noch eine gute Strecke, damit es sich lohnt; eine Linie ohne Platz für beides bleibt einfach unter der Erde. Der Aufstieg beginnt nicht vor dem fernen Ende der Straßen, unter denen die Linie verläuft, kommt also hinter den Straßen der Stadt nach oben statt mitten durch sie, und ein Grundstück auf dem Stück, das auftaucht, macht ihm Platz. Stationen werden erst vergeben, wenn der Aufstieg feststeht, und halten sich von der Rampe fern. Mit leerem `villageSubwayTunnelBlock` werden Röhre, Stationen und Treppen ohne Auskleidung gegraben.

#### U-Bahnhöfe

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| Einstellung                  | Typ              | Standard               | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------- | ---------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | int, 0 oder mehr | `0`                    | Wie viele Blöcke lang eine Stationskammer ist, mittig auf der Reihe, auf der die Linie am nächsten am Brunnen vorbeiführt. 0 baut überhaupt keine Stationen                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayStationRun`    | int, 0 oder mehr | `0`                    | Wie viele Blöcke Abstand weitere Stationen entlang einer Linie haben, hinter der, die dem ersten Brunnen der Stadt am nächsten liegt. 0 baut nur die am Brunnen                                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayPlatformWidth` | int, 0 oder mehr | `3`                    | Wie weit die Kammer zu beiden Seiten des Bettes aufgeweitet wird, um einen Bahnsteig zu bilden                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayPlatformBlock` | Block            | leer                   | Der Block, mit dem der Bahnsteig ausgelegt wird. Leer legt ihn mit der Tunnelauskleidung aus                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayRailingBlock`  | Block            | `minecraft:iron_bars`  | Der Block, der um den Kopf der Stationstreppe geländert wird, wo sie auf die Straße mündet, damit niemand in den Brunnen läuft. Leer lässt den Kopf ohne Geländer                                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayBenchBlock`    | Block            | `minecraft:oak_stairs` | Der Sitz der Bänke, die auf dem Bahnsteig einer Station und neben ihrem Treppenkopf stehen. Ein Treppenblock wird von der Linie weggedreht und liest sich als Bank; jeder Block geht. Leer lässt die Bänke weg                                                                                                                                                                                                                                                                                          |
| `villageSubwayBenchEndBlock` | Block            | `minecraft:oak_log`    | Die Lehnen an beiden Enden einer Stationsbank. Leer lässt den Sitz an beiden Enden kahl                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchLength`   | int, 0 bis 32    | `5`                    | Wie lang eine Stationsbank ist, Lehnen eingerechnet. `0` lässt die Bänke weg                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayStation`       | Text             | leer                   | Eine Struktur aus dem structures-Ordner eines Packs, die als Station dient: ihr Schacht, ihre Treppe und ihr Zugang von der Straße. Bau eine von Hand in einer Welt, speichere sie mit einem Konstruktionsblock und kopiere die Datei ins Pack: ihre festen Zellen werden gelegt und ihre Luftzellen ausgehauen, sodass die Form das Bauwerk ist und nicht eine Beschreibung davon. Leer baut gar keine Station, und ein Name, der sich nicht laden lässt, schreibt einen Fehler ins Log und baut keine |
| `villageSubwayStationFoot`   | int, 0 bis 64    | `4`                    | Wie viele Lagen am Fuß eines Stationsbauwerks einmalig gelegt werden, vor dem Teil, der sich wiederholt. Der Boden und der Durchgang hinaus zum Bahnsteig liegen hier                                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayStationRepeat` | int, 0 bis 64    | `12`                   | Wie viele Lagen eines Stationsbauwerks sich wiederholen, damit ein Bauwerk jeder Tiefe dient: der Schacht wächst um ganze Kopien dieses Bandes, und der Gang nimmt auf, was übrig bleibt. Es muss eine ganze Windung der Treppe sein, sonst schließen die Läufe nicht an. `0` lässt das Bauwerk nie wachsen                                                                                                                                                                                             |

**Stationen.** Eine U-Bahn-Linie bekommt nur dann Stationen, wenn `villageSubwayStation` einen Bau nennt, der sich laden lässt: Ist es leer, gibt es keine Kammer, keine Treppe und keinen Zugang, und ein Name, der sich nicht laden lässt, schreibt einen Fehler ins Log und baut keine. Mit einem genannten Bau bekommt eine Linie eine Station in der Reihe des ersten Brunnens der Stadt, sobald `villageSubwayStationLength` und `villageSubwayPlatformWidth` gesetzt sind, und weitere alle `villageSubwayStationRun` Blöcke entlang der Linie. Jede rückt bis zu 48 Blöcke in beide Richtungen, um einen Platz für ihren Bau neben einer Straße zu finden, die über die ganze Länge dieses Platzes entlang der Linie läuft, abseits jeder Straße, jedes Brunnens und Platzes und mindestens die Stationslänge plus sieben von einer schon vergebenen Station entfernt; ein Grundstück an dieser Stelle macht Platz, und eine Station ohne solche Stelle entfällt. Eine Linie, die keine Station behält, öffnet keine Kammer und trägt so nie eine ohne Zugang. Die Kammer wird auf ihrer ganzen Länge eben gehalten: das zu beiden Seiten um `villageSubwayPlatformWidth` aufgeweitete Bett, mit `villageSubwayPlatformBlock` gepflastert, in der Tunnelauskleidung ummauert und überdacht, mit `villageSubwayTunnelLightBlock` und `villageSubwayTunnelLightRun` des Tunnels beleuchtet und an beiden Enden quer über der Röhre zugemauert. Vom Bahnsteig führt ein Gang zum Stationsbau, der neben der Straße, nie unter ihr, nach oben steigt; er kommt auf der Höhe der nächsten Straße innerhalb von acht Blöcken heraus, und zwar auf der Höhe, die diese Straße am Boden hat, nicht auf der eines Decks oder einer Rampe darüber, oder auf der Höhe des Bodens, wo keine Straße ist, und entfällt beim Bau der Stadt, wo das weniger als drei Blöcke über dem Bahnsteig liegt, wo der Bau den Aufstieg auch mit Wachstum nicht schafft oder wo sein Gang zum Bahnsteig länger als 32 Blöcke würde; das Log nennt den Grund. Der Boden zwischen dieser Straße und dem Bau wird auf dieselbe Höhe gebracht, wo er abfällt aufgefüllt und darüber freigeräumt, damit die Station von der Straße aus begehbar ist. Eine Bank aus `villageSubwayBenchBlock` mit Armlehnen aus `villageSubwayBenchEndBlock`, `villageSubwayBenchLength` lang, steht auf dem Bahnsteig.

**Die Station von Hand bauen.** `villageSubwayStation` nennt eine Strukturdatei, die als Station dient; so liefert ein Pack eine Form, die jemand gebaut hat, statt einer, die in Einstellungen beschrieben ist. Bau sie in einer Welt, speichere sie mit einem Konstruktionsblock (eine Größe, die die ganze Station samt ihrer Luft abdeckt, bei eingeschaltetem „Objekte einbeziehen“), kopiere die Datei aus dem Ordner `generated/<namespace>/structures/` der Welt in den Ordner `<namespace>/structures/` des Packs und leg sie dem Pack bei. Nimm Luft statt Konstruktionsleere, wo die Station offen ist: Ihre Blöcke werden gelegt, wie sie gebaut sind, Schwammzellen werden zur Tunnelauskleidung, ihre Luftzellen werden ausgehoben, und was darin steht, eine Lore oder ein Rüstungsständer, kommt mit. Sie wird von der Ecke des Platzes der Station aus gesetzt. Ein Bau dient jeder Tiefe, weil sich seine Mitte wiederholt: `villageSubwayStationFoot` Lagen werden unten einmal gelegt, mit dem Boden und dem Durchgang zum Bahnsteig, dann stapeln sich ganze Kopien der nächsten `villageSubwayStationRepeat` Lagen, bis der Bau die Straße erreicht. Dieses Band muss eine ganze Treppenwindung sein, sonst treffen sich die Läufe nicht, wo zwei Kopien aneinanderstoßen. Ein zwei Blöcke hoher Gang führt vom Durchgang hinab zum Bahnsteig und wendet entlang der Kammer, wo der Abstieg für den geraden Weg zu lang ist; über dem Kopf des Baus wird der Boden acht Blöcke hoch freigeräumt, ein Geländer aus `villageSubwayRailingBlock` umgibt die Öffnung auf Straßenhöhe, und daneben steht eine Bank. Ein Bau, der sich nicht laden lässt, baut nirgends eine Station und schreibt einen Fehler ins Log; eine Station, die ihr Bau nicht bis zur Straße bringt, entfällt schon bei der Planung der Stadt, ohne Kammer, und das Log nennt den Grund. Der Bau bringt seine eigene Öffnung zur Straße mit.

#### Bahnverbindungen

*dörfer und städte*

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
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| Einstellung                    | Typ              | Standard | Was sie macht                                                                                                                                                                                                                                 |
| ------------------------------ | ---------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false       | `false`  | `true`: Verbindet benachbarte Städte, deren erste Linien sich über eine Naht hinweg gegenüberliegen. `false`: Es gibt solche Verbindungen nicht. Braucht `villageRailLines`, oder `villageSubwayLines` in einem Pack ohne oberirdische Linien |
| `villageRailLinkLeast`         | int, 0 oder mehr | `128`    | Die kürzeste Verbindung, die gelegt wird, Stichstrecke plus Stammstrecke plus Stichstrecke, in Blöcken                                                                                                                                        |
| `villageRailLinkMost`          | int, 0 oder mehr | `1024`   | Die längste Verbindung, die gelegt wird, Stichstrecke plus Stammstrecke plus Stichstrecke, in Blöcken                                                                                                                                         |
| `villageRailLinkBridgeMost`    | int, 0 oder mehr | `96`     | Die längste Brücke, die eine Verbindung brauchen darf. Eine Verbindung über breiteres Wasser oder eine tiefere Senke wird nicht gelegt                                                                                                        |
| `villageRailLinkTunnelMost`    | int, 0 oder mehr | `192`    | Der längste Tunnel, den eine Verbindung brauchen darf, wo `villageRailTunnelBlock` Tunnel bohrt. Eine Verbindung, die weiter bohren müsste, wird nicht gelegt                                                                                 |
| `villageRailLinkStation`       | Text             | `both`   | Der Bahnhof auf jeder Stichstrecke kurz vor der Stammstrecke: `both` legt zu beiden Seiten der Linie einen Bahnsteig, `one` einen einzigen links eines Zuges, der auf die Stammstrecke zufährt, `none` baut keinen                            |
| `villageRailLinkStationLength` | int, 0 oder mehr | `16`     | Wie viele Reihen lang die Bahnsteige sind. `0` baut keine Bahnhöfe                                                                                                                                                                            |
| `villageRailLinkPlatformWidth` | int, 0 oder mehr | `3`      | Wie viele Blöcke breit jeder Bahnsteig ist                                                                                                                                                                                                    |
| `villageRailLinkPlatformBlock` | Text             | leer     | Der Block, aus dem die Bahnsteige gebaut sind. Leer nimmt Steinziegel                                                                                                                                                                         |

**Was eine Verbindung ist.** Bahnverbindungen verknüpfen benachbarte Städte zu einem Netz. Städte werden je eine pro Zelle des Stadtrasters gegründet (`villageCitySpacing`), und eine Verbindung verläuft entlang der Naht zwischen zwei Zellen: Die erste Linie jeder Stadt führt über ihr Ende hinaus als Stichstrecke geradeaus bis zur Naht und trifft dort im rechten Winkel auf eine Stammstrecke, die entlang der Naht liegt. Die Stammstrecke reicht von einer Stichstrecke zur anderen und nie darüber hinaus. Sie braucht `villageRailLines`, oder `villageSubwayLines` in einem Pack ohne oberirdische Linien, und ist standardmäßig `false`.

**Welche Städte verbunden werden.** Zwei Städte werden nur verbunden, wenn sie in benachbarten Zellen stehen, ihre ersten Linien auf der Achse laufen, die die Naht zwischen ihnen kreuzt, und die ganze Verbindung, von Brunnen zu Brunnen entlang des Gleises gemessen, zwischen `villageRailLinkLeast` und `villageRailLinkMost` Blöcken lang ist. Jeder Teil dieser Entscheidung ergibt sich aus dem Seed und den beiden Stadtstandorten, sie fällt also gleich aus, egal welche Stadt oder welcher Chunk zuerst entsteht. Eine Verbindung, die sich nicht ganz bauen lässt, wird gar nicht gelegt, nie halb: eine, die eine längere Brücke oder einen längeren Tunnel bräuchte, als die Einstellungen erlauben, über die Weltgrenze reichen, auf ein Waldanwesen treffen, zwei Städte näher zusammenbringen, als `structureSeparation` erlaubt, oder einen Abzweig zu nah an eine Ecke der Zellen setzen würde. Eine Stammstrecke wird nur zu einer Stadt hin gelegt, die tatsächlich gegründet wurde: Hält eine Obergrenze wie `structureMost` den Nachbarn auf oder bleibt er zu klein, um zu bestehen, wird weder eine Hälfte der Stammstrecke noch die Stichstrecke jenseits des eigenen Stadtendes gebaut. Festgelegte Städte werden genauso verbunden, eine pro Zelle; eine Zelle mit zwei festgelegten Städten verbindet keine. Andere Städte halten beim Wachsen Abstand zu den Stich- und Stammstrecken einer Verbindung, so wie sie Abstand zueinander halten.

**Steigung.** Stich- und Stammstrecken sind Bahnlinien und werden genau wie eine Stadtlinie trassiert, überbrückt, untertunnelt und gekreuzt, mit `villageRailClimb` und den Trestle- und Tunneleinstellungen oben. Wo eine Stichstrecke auf die Stammstrecke trifft, liegen beide eben, und der Bahnhof daneben ebenso.

**Der Abzweig.** Eine Stichstrecke mündet nur in das nahe Gleis der Stammstrecke. Dieses Gleis ist dort unterbrochen, wo die Mitte der Stichstrecke darauf trifft, das linke Gleis der Stichstrecke biegt nach links hinein und das rechte nach rechts, und das ferne Gleis läuft gerade durch. Mit zwei Gleisen, die Stammstrecke oben und die Stichstrecke von unten kommend:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` ist Gleisbett und `o` Gleis. Wo die beiden Stichstrecken nur wenige Blöcke auseinander ankämen, rückt die erste Linie der zweiten Stadt auf die Höhe der ersten, und beide treffen sich stattdessen in einer Kreuzung: Jede Stichstrecke mündet genau wie oben nur in ihr eigenes nahes Gleis, beide Stammgleise sind an der Mitte der Stichstrecke unterbrochen, und keine Schiene kreuzt eine andere:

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

**U-Bahnen.** In einem Pack nur mit U-Bahn-Linien trägt die Verbindung die erste U-Bahn-Linie einer Stadt. Die Linie steigt zur Stammstrecke hin aus dem Boden, über eine Rampe von `villageSubwayDepth` mal `villageSubwayClimb` Reihen, und erreicht Bahnhof und Abzweig an der Oberfläche; eine solche Stadt wird nur auf einer Seite verbunden, auf der mit der kürzeren Verbindung, und die Stammstrecke ist eine oberirdische Bahn aus den `villageRail`-Einstellungen. Wo eine Stichstrecke keinen Platz für diese Rampe und ihren Bahnhof hat, steigt stattdessen die Stammstrecke zur U-Bahn hinab: Die ganze Verbindung, Stich- und Stammstrecken, bleibt in `villageSubwayDepth` Tiefe unter der Erde, wird aus den `villageSubway`-Einstellungen gebaut und trifft sich im selben Abzweig, ohne Bahnhof.

#### Dorfschmuck

*dörfer und städte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Einstellung           | Typ           | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------------------- | ------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | Liste         | leer     | Dekoration, die entlang der Stadtstraßen gestreut wird, als name=gewicht-Paare, die Worldgen aus einem Pack nennen, mypack:street_flowers=2. Der Name empty ist der Anteil der Plätze, die leer bleiben, und ein Eintrag, der nicht als name=gewicht geschrieben ist, wird ausgelassen. Auf jeder Straßenseite lost der Randstreifen im Abstand von villageDecorSpacing Blöcken, standardmäßig drei, die Liste aus, auf dem Boden dort, wie hoch er auch liegt, aber nicht in einem Tunnel, unter einem Grundstück, auf einem Platz oder innerhalb von zwei Blöcken um eine Tür. Leer streut nichts |
| `villageDecorSpacing` | int, 1 bis 16 | `3`      | Der Abstand der Dekorationsplätze entlang jeder Straßenseite, in Blöcken. Auf 1 bis 16 begrenzt. Eine Vorlage, die breiter ist als der Abstand, kann in die benachbarte Vorlage hineinragen                                                                                                                                                                                                                                                                                                                                                                                                         |

### Strukturen

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` entscheidet diese Gruppe. Vanilla-Strukturen abschalten, ihr Abstand, ihre Trennung, Spawn-Entfernung, Biome, Spawns, festgelegte Orte und Geländeanpassung.

| Einstellung                     | Typ                                               | Standard                                                                  | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureSpacing`              | Liste                                             | leer                                                                      | Wie weit auseinander Vanilla-Strukturen gesät werden, in Chunks, als struktur=chunks-Einträge: die 1.12.2-Namen temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities und villages oder jede Structure-Set-ID wie pillager_outposts. Bei mineshafts bedeutet die Zahl einen Chunk von so vielen; bei strongholds ist es der Ringabstand. Netherfestungen behalten ihr eigenes Raster, das ein Abstand für netherbridges nicht erreicht                                                                                                                                                                                                                                                                                                                                                   |
| `structureSeparation`           | Liste                                             | leer                                                                      | Wie nah zwei einer Struktur einander kommen dürfen, in Chunks, als struktur=chunks-Einträge; bei strongholds ist es die Ringstreuung. temples, mineshafts und netherbridges behalten ihre eigene Trennung, die dies nicht erreicht. Bei monuments wird eine Trennung, die so groß wie der Abstand ist, auf eins unter den Abstand gesenkt, und das Log sagt es                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structureMost`                 | Liste                                             | leer                                                                      | Wie viele Dörfer eine Dimension höchstens haben darf, als villages=anzahl (etwa villages=100); andere Strukturen haben keine Obergrenze: sind so viele gegründet, gründet kein Chunk ein weiteres, mit structureAt festgelegte Chunks ausgenommen. 0 oder ein fehlender Eintrag setzt keine Obergrenze                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structureSpawners`             | Liste von `structure=entity`                      | leer                                                                      | Was der Spawner in einer Vanilla-Struktur spawnt, mit Komma getrennt für eine zufällige Wahl je Spawner. Die vier, die einen setzen, sind Verliese, Minen, Netherfestungen und Festungen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureMinDistanceFromSpawn` | Liste                                             | leer                                                                      | Wie weit vom Weltspawn eine Struktur beginnt, in Blöcken, als struktur=blöcke-Einträge. Gemessen vom Spawnpunkt der Welt; solange eine neue Welt ihn noch wählt, vom worldSpawn des Packs, wenn einer gesetzt ist, sonst vom Weltursprung                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureBiomes`               | Liste                                             | leer                                                                      | In welchen Biomen eine Struktur generieren darf, als struktur=biom,biom-Einträge mit Biom-IDs, den Namen, die das Spiel zeigt, wie Birch Forest, bloßen Vanilla-Namen wie desert oder Biomtypen wie SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureBiomesAreBlacklist`   | Liste von `structure=true` oder `structure=false` | leer                                                                      | Die Richtung der Biomliste je Struktur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structureSpawns`               | Liste                                             | leer                                                                      | Die Mobs, die eine Struktur spawnt, gleich was das Biom sagt, als struktur=namespace:entity:gewicht:mindestens:höchstens-Einträge, kommagetrennt. Die Liste ersetzt die eigene Mobliste der Struktur ganz, welcher Art jeder Mob auch ist; eine leere Liste hinter dem = spawnt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structureAt`                   | Liste von `structure=x,z`                         | leer                                                                      | Legt eine Struktur auf eine genaue Stelle fest. Siehe [Strukturen an genauen Stellen](07-generating-the-world.md#strukturen-an-genauen-stellen)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureAdaptation`           | Liste                                             | mansions `beard_thin`; jede andere Struktur behält ihre Vanilla-Anpassung | Wie sich das Gelände an eine Struktur anpasst, als struktur=modus-Einträge mit den Modi none, bury, beard_thin, beard_box und encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `terrainAdaptation`             | boolean                                           | `false`                                                                   | `true`: legt RDPLs eigene Stadtstraßen an, ins Gelände eingelassen statt auf Stelzen über jeder Senke, und liest die villagePath- und villageRail-Optionen mit ihnen. Verändert das Gelände, eine mit `true` gemachte Welt unterscheidet sich also von einer ohne. Städte werden so gesät, wie villageCitySpacing es vorgibt, und bei 0 keine. `false`: RDPL legt keine eigenen Stadtstraßen an                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePieces`                 | Liste                                             | leer                                                                      | Hier genannte Dorfgrundstücke, eines je Zeile, mit der vollen ID einer villages-Datei wie mypack:smithy, mit ihrem bloßen Namen oder mit dem Namen der Struktur, die ein Vorlagen-Grundstück baut. Solange villagePiecesAreBlacklist auf `true` steht, bleibt eine hier genannte Struktur außerdem leer, wo immer das Spiel sie lädt, die Dorfhäuser des Spiels selbst eingeschlossen, etwa minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePiecesAreBlacklist`     | boolean                                           | `true`                                                                    | `true`: Die Grundstücke in villagePieces werden blockiert. `false`: Nur diese Grundstücke werden gebaut                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageBlocks`                 | Liste                                             | leer                                                                      | Blöcke, aus denen Dorfgrundstücke gebaut werden, als original=ersatz-Paare, minecraft:cobblestone=mypack:ruby_brick. Jede Seite darf einen Zustand in eckigen Klammern tragen, dem das Original dann genau entsprechen muss. Ein Paar darf eine Chance von Hundert anhängen, minecraft:cobblestone=minecraft:mossy_cobblestone,20, aus dem Weltseed gewürfelt, wo der Block gelegt wird, at=block, um nur dort zu wirken, wo dieser Block steht, und under=block nur über ihm. Paare ohne Chance und Bedingung gelten zuerst, sodass ein bedingtes Paar ihr Ergebnis verwittern lassen kann. Es erfasst Felder und die Dorfhäuser des Spiels selbst, die eine Stadt baut; Straßen, Brunnen, Laternen und die Strukturen deiner Vorlagen-Grundstücke werden nie erfasst. Leer lässt jeden Block, wie er gelegt wird |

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
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` entscheidet diese Gruppe. Mob-Spawn-Obergrenzen, feindliche Spawnraten und die Lichtgrenze.

| Einstellung                   | Typ                        | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------- | -------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | Zahl, 0.0 bis 4.0          | `1.0`    | Faktor auf feindliches Spawnen an der Oberfläche bei Tag, `1.0` ist Vanilla, sodass Tagesspawnen an der Oberfläche abgeschaltet werden kann, ohne die Höhlen anzurühren                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `surfaceNightMonsterRate`     | Zahl, 0.0 bis 4.0          | `1.0`    | Dasselbe für die Oberfläche bei Nacht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `undergroundDayMonsterRate`   | Zahl, 0.0 bis 4.0          | `1.0`    | Dasselbe unter Tage bei Tag                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `undergroundNightMonsterRate` | Zahl, 0.0 bis 4.0          | `1.0`    | Dasselbe unter Tage bei Nacht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `monsterCap`                  | int, -1 bis 1000           | `-1`     | Wie viele feindliche Mobs zugleich geladen sein dürfen. Vanilla ist 70, und `-1` lässt es in Ruhe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `creatureCap`                 | int, -1 bis 1000           | `-1`     | Dasselbe für friedliche Tiere. Vanilla ist 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `ambientCap`                  | int, -1 bis 1000           | `-1`     | Dasselbe für Fledermäuse und dergleichen. Vanilla ist 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `waterCreatureCap`            | int, -1 bis 1000           | `-1`     | Dasselbe für Tintenfische. Vanilla ist 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `monsterSpawnLight`           | int, -1 bis 15             | `-1`     | Das hellste Blocklicht, in dem ein feindlicher Mob noch spawnen darf, zusätzlich zu den Vanilla-Prüfungen. -1 behält allein die Vanilla-Regel. Spawner sind nicht betroffen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `skyAnimals`                  | boolean                    | `true`   | `true`: Mobs außer Monstern spawnen natürlich auf dem Himmelsland über dem Vanilla-Gelände, vor allem auf den Himmelsinseln. `false`: Tiere, Fledermäuse und jeden anderen Mob, der kein Monster ist, bleiben auf dem Boden darunter. Spawner sind nicht betroffen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `threatItems`                 | Liste                      | leer     | Items, die die Bedrohungsstufe eines Spielers heben, als item=stufe,anzahl-Einträge mit optionalem ,each oder ,batch am Ende, z. B. minecraft:diamond_sword=5,1 oder minecraft:diamond=1,16,batch. Each, der Standard, zählt die Stufe für jedes gehaltene Stück, höchstens anzahl davon; batch zählt sie einmal je volle anzahl gehaltener Stücke. Eine Anzahl über der Stapelgröße des Items wird auf die Stapelgröße gekürzt. Jede geladene Entity, die Items hält, ist ein Träger: das Hauptinventar, die Rüstung und die Nebenhand eines Spielers, ein liegender Stapel, alles mit Item-Inventar wie ein Maultier mit Truhe oder eine Lore mit Truhe, und die gehaltenen Items und die Rüstung anderer Mobs. Leer schaltet die Bedrohungsstufe ab. |
| `threatLevels`                | Liste                      | leer     | Die Punktzahlen, ab denen ein Band beginnt, aufsteigend, sodass `10, 25, 50` drei Bänder macht. Leer schaltet die Bedrohungsstufe ab                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `threatMost`                  | int, -1 bis 100000         | `-1`     | Deckelt die Punktzahl. `-1` lässt sie ungedeckelt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `threatSpawnRate`             | Zahl, 0.0 bis 8.0          | `1.0`    | Skaliert feindliches Spawnen im Umkreis von 128 Blöcken um einen Träger im obersten Band, zusätzlich zu den anderen Faktoren; niedrigere Bänder nehmen einen anteiligen Teil                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatNotice`                | Zahl, 0.0 bis 64.0         | `0.0`    | Wie viele Blöcke weiter feindliche Mobs, Vanilla-Mobs eingeschlossen, einen Träger im obersten Band sehen, wieder anteilig über die niedrigeren Bänder verteilt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatSays`                  | Liste von `band=nachricht` | leer     | Die Zeilen, die in Gelb erscheinen, wenn das eigene Band eines Spielers wechselt; Band `0` ist die Zeile für den Rückfall unter das erste Band                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

### Grundgestein

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` entscheidet diese Gruppe. Flaches Grundgestein und seine Dimensions- und Biomlisten.

| Einstellung                         | Typ                         | Standard                                                                                 | Was sie macht                                                                                                                                                                                                                                                              |
| ----------------------------------- | --------------------------- | ---------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                     | `false`                                                                                  | `true`: ersetzt das zerklüftete Grundgestein am Weltboden durch flache Schichten. Nur neue Chunks, solange `flatBedrockRetrogen` auf `true` steht. `false`: das Grundgestein bleibt zerklüftet                                                                             |
| `flatBedrockDimensions`             | Liste                       | `["minecraft:overworld"]`                                                                | Die Dimensionen, in denen geebnet wird, nach ID. Leer heißt jede. Eine Dimension, die ein anderer Mod in einer Dimensionsdatei definiert, geht ebenfalls nach ID; eine im Code gemachte schreibt eine Warnung und bleibt unberührt                                         |
| `flatBedrockDimensionsAreBlacklist` | boolean                     | `false`                                                                                  | `true`: Das Ebnen überspringt die genannten Dimensionen. `false`: Es gilt nur für sie                                                                                                                                                                                      |
| `bedrockLayers`                     | int, 1 bis 5                | `1`                                                                                      | Wie viele Schichten Grundgestein bleiben                                                                                                                                                                                                                                   |
| `flatBedrockBiomes`                 | Liste von Biomnamen         | leer                                                                                     | Die Biome, in denen geebnet wird, nach sprechendem oder Registrierungsnamen. Leer heißt jedes Biom                                                                                                                                                                         |
| `flatBedrockBiomesAreBlacklist`     | boolean                     | `false`                                                                                  | `true`: Das Ebnen überspringt die genannten Biome. `false`: Es gilt nur für sie                                                                                                                                                                                            |
| `flatBedrockRoof`                   | boolean                     | `false`                                                                                  | `true`: Ebnet auch die Grundgesteinsdecke, wo eine Dimension eine hat, etwa das Netherdach. `false`: Die Grundgesteinsdecke bleibt zerklüftet                                                                                                                              |
| `flatBedrockFiller`                 | Block                       | leer                                                                                     | Was das weggenommene Grundgestein ersetzt. Leer wählt je Dimension: Stein, Netherrack, Endstein                                                                                                                                                                            |
| `flatBedrockFillers`                | Liste von `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Ein Füller je Dimension, der `flatBedrockFiller` für die genannten Dimensionen überschreibt                                                                                                                                                                                |
| `flatBedrockBiomeTypes`             | Liste                       | leer                                                                                     | Biomtypen, in denen geebnet wird, neben flatBedrockBiomes, als Biom-Tag wie minecraft:is_ocean oder als 1.12.2-Typname wie OCEAN. flatBedrockBiomesAreBlacklist gilt auch für sie                                                                                          |
| `flatBedrockRetrogen`               | boolean                     | `false`                                                                                  | `true`: ebnet das Grundgestein auch in schon vorhandenen Chunks. Jeder Chunk wird einmal bearbeitet und merkt es sich, und es lässt sich nicht rückgängig machen: Das ursprüngliche Muster ist nirgends festgehalten. `false`: vorhandene Chunks behalten ihr Grundgestein |
| `flatBedrockRetrogenKey`            | Text                        | `0000`                                                                                   | Ändern, damit jeder Chunk erneut fürs Ebnen des Grundgesteins infrage kommt                                                                                                                                                                                                |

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

`control.entities` entscheidet diese Gruppe. Das langsamere Tempo von Entities fern von jedem Spieler.

| Einstellung           | Typ              | Standard                  | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ---------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | boolean          | `true`                    | `true`: Entities fern von jedem Spieler seltener ticken. Nichts bleibt je ungetickt, nur in langsamerem Tempo. `false`: jede Entity tickt im vollen Tempo                                                                                                                                                                                                                                                     |
| `slowedKinds`         | Liste            | `["items", "experience"]` | Welche Sorten weniger Ticks bekommen: items, experience, projectiles, Letzteres sind Pfeile, Dreizacke, geworfene Schneebälle, Eier, Tränke, Erfahrungsfläschchen und Enderperlen sowie Lamaspucke. Alles, was selbst denkt, wird stattdessen immer gebremst, ohne hier genannt zu werden: Es entscheidet seltener, was es als Nächstes tut, und bewegt sich weiter jeden Tick. Maschinen werden nie gebremst |
| `slowDistance`        | int, 64 bis 4096 | `192`                     | Wie weit vom nächsten Spieler, in Blöcken, bevor ein Chunk gebremst wird. Das Spiel hört jenseits von 64 auf, einem Spieler von den meisten Entities zu erzählen, darunter also nichts                                                                                                                                                                                                                        |
| `slowRate`            | int, 1 bis 20    | `4`                       | Ein Tick von so vielen wird einem gebremsten Chunk gegeben. 1 ist gar keine Bremsung, 20 ist einmal je Sekunde                                                                                                                                                                                                                                                                                                |
| `neverSlowed`         | Liste            | leer                      | Entities, die in Ruhe gelassen werden, wie weit sie auch entfernt sind, als namespace:name                                                                                                                                                                                                                                                                                                                    |
| `slowRecheck`         | int, 1 bis 100   | `20`                      | Wie oft, in Ticks, die Entfernung zum nächsten Spieler neu ermittelt wird. Jeder Spieler zählt für sich, wer allein weit weg ist, hat also weiterhin seinen eigenen ruhigen Raum um sich                                                                                                                                                                                                                      |

### Land, Halten und was der Mod sagt

*was jede gruppe macht*

`control.chunks` entscheidet diese Gruppe. Der Spawn-Chunk-Radius, die Vorgenerierung, Retrogen und der Reset, die Willkommenszeilen, die Says-Karte und die Toasts des Spiels.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| Einstellung                   | Typ                | Standard                                 | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------------------- | ------------------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | boolean            | `false`                                  | `true`: vorhandene Chunks bei Worldgen-Einträgen mit \"retrogen\": true nachholen. `false`: schon vorhandene Chunks bleiben unangetastet. Chunks werden so oder so beim Generieren markiert, ein späteres Setzen auf `true` berührt also nur Chunks, die älter sind als das Pack                                                                                                                                                                                                                                                                                                                                          |
| `adoptExistingChunks`         | boolean            | `false`                                  | `true`: schon vorhandene Chunks behandeln, als hätte dieses Pack sie generiert, sie also markieren, statt sie dem Retrogen zu überlassen. `true` setzen, wenn ein Mod ersetzt wird, der dasselbe Erz schon generiert hat, damit Retrogen es nie verdoppelt. Später hinzugefügte Worldgen-Einträge holen sie weiterhin nach. `false`: vorhandene Chunks werden dem Retrogen überlassen                                                                                                                                                                                                                                     |
| `saysCard`                    | boolean            | `false`                                  | `true`: die Zeilen, die dieser Mod sagt, die Begrüßung, den Hinweis zum Landbau für Spieler, die mitten im Lauf beitreten, und das Ende des Laufs (der laufende Fortschritt bleibt in der Aktionsleiste) sowie die Bedrohungszeilen, als Karte unten rechts statt im Chat zeigen. Die Karte gleitet herein, bleibt acht Sekunden und verblasst, und erscheint auch über einem offenen Bildschirm. `false`: die Zeilen erscheinen im Chat                                                                                                                                                                                  |
| `saysIcon`                    | Text               | leer                                     | Ein Item, das auf der Karte gezeichnet wird, z. B. minecraft:compass. Leer zeichnet keines                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `saysColor`                   | Text               | leer                                     | Die Hintergrundfarbe der Karte als Hex, z. B. 1E2630. Leer nimmt ein dunkles Schiefergrau                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `saysImage`                   | Text               | leer                                     | Ein PNG aus den Client-Assets des Packs, über die Karte gestreckt als ihr Hintergrund, z. B. rubyworld:textures/gui/card.png, über die Farbe gezeichnet. Leer zeichnet keines                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `saysBackground`              | boolean            | `true`                                   | `true`: zeichnet Tafel, Rahmen und Farbstreifen der Karte sowie den dunklen Hintergrund hinter der Begrüßung und den Hinweisen beim Warten. `false`: bleibt nur der Text mit seinem Schatten, dazu saysImage, falls gesetzt                                                                                                                                                                                                                                                                                                                                                                                               |
| `saysFont`                    | Text               | leer                                     | Eine Schrift für den Text der Karte, angegeben als namespace:name, z. B. rubyworld:runes für assets/rubyworld/font/runes.json des Packs. Leer nimmt die RDPL-Schrift                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `toasts`                      | boolean            | `false`                                  | `true`: Die Toasts des Spiels zeigen, die Einblendungen oben rechts für Fortschritte, freigeschaltete Rezepte, Tutorial-Hinweise und Systemmeldungen, auch die anderer Mods. `false`: Es werden keine gezeigt. Wirkt ab der nächsten Welt oder dem nächsten Server, dem man beitritt. Eine Weltvorlage kann stattdessen die Arten aufzählen, die erscheinen                                                                                                                                                                                                                                                               |
| `hiddenToasts`                | list               | `["unsecure_server_warning"]`            | Toasts, die nie erscheinen, auch wenn `toasts` ihre Art zeigt. Ein System-Toast wird über seine kleingeschriebene ID genannt, jeder andere über seinen vollen Klassennamen, auch den von Mods. Die Liste des Servers erreicht jeden Spieler beim Beitreten, und `unsecure_server_warning` erscheint, bevor sie ankommt, daher entscheidet die eigene Liste jedes Spielers darüber. Greift beim nächsten Beitritt zu einer Welt oder einem Server. Eine Weltvorlage setzt dieselbe Liste als `hiddenToasts`                                                                                                                |
| `pregenOnNewWorld`            | int, 0 bis 8192    | `0`                                      | Wie weit um den Spawn, in Chunks, das Land einer Welt gebaut wird, bevor jemand sie spielt. Das Spiel baut 12 Chunks um den Spawn von sich aus, 12 ist also die Untergrenze und 0 meint diese Untergrenze statt gar nichts: Der Boden, den das Spiel ohnehin gebaut hätte, wird übernommen und in einem geordneten Zug beleuchtet, statt hinterherzutröpfeln. Höher setzen, um weiter zu reichen als das Spiel                                                                                                                                                                                                            |
| `pregenToBorder`              | boolean            | `false`                                  | `true`: das Land einer neuen Welt wird bis zu ihrer Weltgrenze statt bis zu einer festen Zahl Chunks gebaut, zentriert auf die Grenze statt auf den Spawn. Eine Welt, deren Grenze nie hereingezogen wurde, hat keine Grenze zu erreichen und wird übergangen. `false`: das Land wird eine feste Zahl Chunks um den Spawn gebaut                                                                                                                                                                                                                                                                                          |
| `pregenAllDimensions`         | boolean            | `false`                                  | `true`: Das Land jeder Dimension bauen, die der Server hält, Mod-Dimensionen eingeschlossen, die Oberwelt zuerst und der Rest in ID-Reihenfolge, statt nur die in pregenDimensions. In pregenDimensionsWhenEntered genannte bleiben weiterhin ihrem ersten Besucher überlassen. `false`: Nur die Dimensionen in pregenDimensions bekommen ihr Land gebaut                                                                                                                                                                                                                                                                 |
| `pregenResume`                | boolean            | `false`                                  | `true`: ein gestoppter oder abgebrochener Durchlauf macht beim nächsten Laden der Welt dort weiter, wo er aufgehört hat, statt von vorn zu beginnen. `false`: er startet wieder von vorn                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `pregenChunksInFlight`        | int, 1 bis 512     | `32`                                     | Wie viele Chunks ein Landbau-Durchlauf beim Spiel auf einmal anfordert. Mehr hält die Generierungs-Threads beschäftigter und den Server weniger ansprechbar für die, die gehalten zusehen                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenBackup`                | boolean            | `false`                                  | `true`: Die Welt in eine unberührte Sicherung kopieren, sobald die Vorgenerierung fertig ist und die Spieler noch gehalten werden. Die Kopie ist das, was ein Reset wiederherstellt, und eine Kopie, deren Packs nicht mehr passen, wird weggeworfen und neu angelegt. `false`: Es wird keine Sicherung angelegt                                                                                                                                                                                                                                                                                                          |
| `resetClearsEntities`         | boolean            | `true`                                   | `true`: jede Entity entfernen, die kein Spieler ist, wenn die Karte zurückgesetzt wird. `false`: Entities bleiben stehen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `resetClearsScores`           | boolean            | `true`                                   | `true`: jedes Ziel, das das Pack führt, beim Kartenreset auf nichts zurücksetzen, damit eine neue Partie bei null beginnt. Die Teams selbst bleiben. `false`: Punktestände bleiben, wie sie sind                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetClearsInventory`        | boolean            | `false`                                  | `true`: Beim Kartenreset das Inventar jedes Spielers leeren, Rüstung und Zweithand eingeschlossen. `false`: Inventare bleiben erhalten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `resetClearsExperience`       | boolean            | `false`                                  | `true`: Beim Kartenreset die Erfahrung jedes Spielers auf Stufe null zurücksetzen. `false`: Die Erfahrung bleibt erhalten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `spawnChunkRadius`            | int, 0 bis 1024    | `128`                                    | Wie weit vom Spawnpunkt, in Blöcken, Chunks geladen gehalten werden, ob ein Spieler da ist oder nicht, auf ganze Chunks gerundet als (Blöcke + 8) / 16 in jede Richtung, 128 hält also 8 Chunks in jede Richtung. Beim Start einer Welt bereitet die Oberwelt ein Quadrat vor, das in jede Richtung 4 Chunks größer ist, bevor der Server bereit ist, bei 128 also 25 mal 25 Chunks. 0 hält und bereitet gar keine vor, der Spawnbereich entlädt sich also wie jeder andere Ort. RDPL hält die Chunks mit eigenen Tickets, auf 1.21.1 bewirkt die Spielregel spawnChunkRadius daher nichts, solange dieser Schlüssel gilt |
| `spawnChunkRadii`             | Liste              | leer                                     | Ein Radius für die Oberwelt, geschrieben als dimension=blöcke, etwa minecraft:overworld=64, der spawnChunkRadius überschreibt. Nur die Oberwelt hat Spawn-Chunks, ein Eintrag für eine andere Dimension ändert also nichts                                                                                                                                                                                                                                                                                                                                                                                                |
| `welcomeSays`                 | Liste              | `[WELCOME]`                              | Willkommenszeilen, bei jedem Login und nach der Vorgenerierung in Grün gezeigt. Ein bloßer Eintrag ist die Zeile für überall; ein dimension=nachricht-Eintrag überschreibt sie für diese Dimension und begrüßt außerdem jede Ankunft dort, z. B. minecraft:the_nether=Welcome to the Nether!. Eine leere Nachricht hinter dem = stellt diese Dimension stumm; eine leere Liste zeigt nichts. Auf diesem Standardwert spricht sie die Sprache jedes Spielers                                                                                                                                                               |
| `pregenBorderLimit`           | int, 1 bis 1875000 | `8192`                                   | Wie weit eine Grenze höchstens reichen darf, in Chunks je Richtung, bevor der Landbau bis dorthin abgelehnt wird. Das ist da, um einen Fehler nicht wochenlang laufen zu lassen, nicht zum Hochdrehen, und ein Pack kann es nicht setzen. Ein Quadrat von 8192 fasst 268 Millionen Chunks **Nur Config.**                                                                                                                                                                                                                                                                                                                 |
| `pregenDimensions`            | Liste              | `["minecraft:overworld"]`                | In welchen Dimensionen eine neue Welt ihr Land gebaut bekommt, nach ID, in der angegebenen Reihenfolge, eine nach der anderen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `pregenDimensionsWhenEntered` | Liste              | leer                                     | Dimensionen, deren Land nicht vorab gebaut wird, sondern beim ersten Mal, wenn jemand einen Fuß hineinsetzt, bis zur selben Reichweite, und alle genauso festhält, bis es fertig ist. Eine hier und in pregenDimensions genannte wird einfach vorab gebaut                                                                                                                                                                                                                                                                                                                                                                |
| `pregenRunningSays`           | Text               | `World pregeneration running, %d%% done` | Die Fortschrittsnachricht, die Spieler sehen, während die Welt generiert, wobei %d der Prozentwert und ein zweites %s die Dimension ist. Leer sagt ihnen nichts. Auf diesem Standardwert spricht sie die Sprache jedes Spielers                                                                                                                                                                                                                                                                                                                                                                                           |
| `pregenFinishedSays`          | Text               | `World pregeneration finished`           | Die Nachricht, die Spieler sehen, wenn die Generierung fertig ist. Leer sagt ihnen nichts. Auf diesem Standardwert spricht sie die Sprache jedes Spielers                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenStoppedSays`           | Text               | `World pregeneration stopped`            | Die Nachricht, die Spieler sehen, wenn die Generierung vorzeitig gestoppt wird. Leer sagt ihnen nichts. Auf diesem Standardwert spricht sie die Sprache jedes Spielers                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `pregenSpectatingSays`        | Text               | `Spectating until the world is ready`    | Die Nachricht mitten im Bild, die Spieler sehen, während sie bei der Weltgenerierung als Zuschauer gehalten werden. Leer zeigt nichts. Auf diesem Standardwert spricht sie die Sprache jedes Spielers                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pregenLogo`                  | Text               | `center`                                 | Wo das Logo steht, wenn die Vorgenerierung fertig ist: left, center oder right, über dem Text in der Bildmitte. Es wird immer gezeigt; ein unbekanntes Wort gilt als center                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `pregenBackupSays`            | Text               | `Pack requested world backup`            | Die Nachricht mitten im Bild, die Spieler sehen, während diese Sicherung kopiert wird. Leer zeigt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `resetSays`                   | Text               | `Pack requested map reset`               | Die Zeile mitten im Bild, die Spielern gezeigt wird, während /rdpl reset die Karte zurücksetzt. Leer setzt still zurück                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetSendsTo`                | Text               | `spawn`                                  | Wohin ein Reset die Spieler setzt: spawn, eine Position als x,y,z, oder dimension:x,y,z, um sie in eine andere Welt zu schicken                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `resetRuns`                   | Text               | leer                                     | Eine Funktion, die läuft, nachdem ein Reset die Karte geräumt hat, benannt namespace:pfad. Leer führt nichts aus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

### Void-Welt

*was jede gruppe macht*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` entscheidet diese Gruppe. Void-Welt-Generierung und ihre Plattform.

| Einstellung                       | Typ                 | Standard                  | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------------------- | ------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean             | `false`                   | `true`: generiert die gelisteten Dimensionen als leeren Raum mit einer Plattform am Spawnpunkt und nichts Lebendigem, über das erzeugte Preset für die drei aus Vanilla und über die eigenen Dimensionsdateien eines Packs; jede andere gelistete Dimension wird geleert, während ihr Land entsteht. Die Wahl wird beim Anlegen der Welt mit ihr gespeichert, späteres Setzen auf `true` oder `false` lässt eine bestehende Welt also, wie sie war. `false`: die gelisteten Dimensionen werden normal erzeugt |
| `voidWorldDimensions`             | Liste               | `["minecraft:overworld"]` | Welche Dimensionen geleert werden, nach ID. Leer heißt keine, oder jede Dimension, wenn `voidWorldDimensionsAreBlacklist` `true` ist. Eine Dimension, die ein anderer Mod in einer Dimensionsdatei definiert, geht ebenfalls nach ID, über eine erzeugte Überschreibung dieser Datei; eine im Code gemachte schreibt eine Warnung und bleibt unberührt                                                                                                                                                        |
| `voidWorldDimensionsAreBlacklist` | boolean             | `false`                   | `true`: die genannten Dimensionen sind die, die in Ruhe gelassen werden. `false`: nur die genannten Dimensionen sind betroffen                                                                                                                                                                                                                                                                                                                                                                                |
| `voidPlatformBlock`               | Block               | `minecraft:stone`         | Woraus die Plattform besteht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `voidPlatformHeight`              | int, -2032 bis 2031 | `64`                      | Das y, auf dem die Plattform der Void-Welt sitzt                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `voidPlatformSize`                | int, 1 oder mehr    | `9`                       | Wie breit die Plattform ist, auf eine ungerade Zahl abgerundet, damit sie mittig auf dem Spawn sitzt                                                                                                                                                                                                                                                                                                                                                                                                          |
| `voidWorld`                       | Text                | `default`                 | Void-Welt-Generierung und ihre Plattform [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                                               |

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
| `dragonFight` | boolean | `true`   | `true`: das Ganze findet überhaupt statt: der Drache, seine Leiste, die Kristalle, der Brunnen, auf dem er steht, und das Wiederbeleben, das ein Spieler mit Enderkristallen starten würde. `false`: nichts davon findet statt. Gehört zur Gruppe `structures` |

`dragonFight` gehört zur Gruppe `structures` und entscheidet, ob das Ganze überhaupt stattfindet: der Drache, seine Leiste, die Kristalle, der Brunnen, auf dem er steht, und das Wiederbeleben, das ein Spieler mit Enderkristallen starten würde. Ein geleertes Ende lässt ihn weg, solange ein Pack nicht darum bittet, und ein gewöhnliches Ende hat ihn, solange ein Pack nicht etwas anderes sagt, also lohnt es sich, `dragonFight` in beide Richtungen zu setzen.

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](08-game-modes.md) · [Weiter →](09-control-2.md)
