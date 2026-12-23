[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](01-getting-started.md) · [Weiter →](03-blocks-and-items-1.md)

# Wie Packs funktionieren

## Wie Definitionen funktionieren

*wie packs funktionieren*

Die Ordner eines Packs tun zweierlei: Manche beschreiben neue Dinge, der Rest ersetzt Dateien, die das Spiel oder ein Mod schon mitbringt, beschrieben unter [Was du überschreiben kannst](#was-du-überschreiben-kannst). Für die erste Art ist der Pfad die Identität: Eine Datei unter `assets/mypack/blocks/ruby_ore.json` registriert einen Block namens `mypack:ruby_ore`.

Registriert wird mit der niedrigsten Priorität, die Forge anbietet: Registriert ein echter Mod denselben Namen, gewinnt der Mod, und deine Datei wird ignoriert. Nichts hier kann einen Mod ersetzen.

Wenn zwei Packs dieselbe ID definieren, gewinnt das in der Ladereihenfolge letzte Pack, und das Log nennt, welches es ersetzt hat. Namen von Teams und Wertungszielen sind die Ausnahme: der erste bleibt erhalten, und das Log meldet den späteren als Fehler.

**Wo die Grenze liegt.** Alles, was eine Tile Entity, eine GUI, ein Inventar oder eigene Logik pro Tick braucht, braucht einen echten Mod. Alles darunter ist Freiwild.

### Dein Namespace ist dein Mod

*wie definitionen funktionieren*

Der Namespace, den du wählst, ist in jeder praktischen Hinsicht eine Mod-ID. Nichts davon wird als Mod geladen, und in der Modliste taucht es nie auf, aber alles, was eine Mod-ID liest, liest deine:

- Registry-Namen sind `mypack:ruby_ore`, genau wie die eines Mods, und sie werden in jede gespeicherte Welt geschrieben, die sie enthält.
- Die Whitelists für Erz, Biome, Generatoren und Rezepte in den `settings` einer [Weltvorlage](06-the-world-1.md#weltvorlagen) gleichen damit ab, `"oreWhitelist": ["mypack"]` behält also dein Erz und blockt das aller anderen.
- `/rdpl which`, `/rdplserver oregen` und die Berichte gruppieren danach.
- JEI, das Ore Dictionary und die Abfragen anderer Mods sehen ihn genauso.

Wähl also am Anfang einen Namen und ändere ihn nie wieder. Ein umbenannter Namespace macht alles zu Waisen, was schon in einer Welt liegt, genau wie ein Mod, der seine ID ändert – dafür ist `registry_remap` da.

Das gilt in beide Richtungen: `requires` nimmt einen Pack-Namespace genauso bereitwillig wie eine installierte Mod-ID, ein Pack kann also von einem anderen abhängen und übersprungen werden, wenn das nicht installiert ist.

**Ein fehlender Mod hält das Spiel an, so wie es die eigene Abhängigkeit eines Mods tut.** Jede Mod-ID, die irgendwo in deinen Packs von einem `requires` genannt wird, meldet dieser Mod bei Forge als eigene Abhängigkeit an, bevor überhaupt etwas lädt. Fehlt eine, bekommst du den üblichen Missing-Mods-Bildschirm mit dem, was gebraucht wird, auf dem Client wie auf dem dedizierten Server, und in der Zwischenzeit generiert und registriert sich nichts.

Ein fehlendes *Pack* ist etwas anderes. Pack-Namespaces sind keine Mods, sie erreichen diese Prüfung also nie: Die Definition wird übersprungen, eine Zeile geht nach `logs/rdpl.log` und nennt, was gefehlt hat, und das Spiel läuft weiter. Wenn ein Block, den du erwartet hast, nicht im Kreativtab liegt, ist diese Logzeile die erste Stelle zum Nachsehen.

`requires` nimmt nur bloße IDs. Es gibt keine Syntax für Versionsbereiche, es kann also sagen, dass ein Mod da sein muss, aber nicht, welche Version.

Die beiden eigenen IDs des Mods, `resourcedatapackloader` und `resourcedatapackloader_mixin`, sind reserviert. Inhalt darunter zu definieren wird ignoriert und ins Log geschrieben, weil es Besitz an Dingen beanspruchen würde, die dieser Mod selbst registriert. Die Assets dieses Mods zu überschreiben ist weiterhin in Ordnung, nur Inhalt dort zu registrieren nicht.

Jede Tabelle unten folgt den Konventionen aus [Die Tabellen lesen](01-getting-started.md#die-tabellen-lesen).

Die meisten Definitionen nehmen außerdem `requires` an, eine Liste von Mod-IDs oder Pack-Namespaces, die vorhanden sein müssen, sonst wird die Datei übersprungen.

### Pack-Optionen

*wie definitionen funktionieren*

Ein Pack kann neben seinem `assets` einen `config`-Ordner tragen, mit JSON-Dateien voller true/false-Optionen und ihren Standardwerten:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Eine Datei mit `"hide": true` auf oberster Ebene hält die Optionen dieses Packs komplett aus dem Optionsbildschirm und aus der erzeugten Datei heraus, während die Optionen den Inhalt weiterhin mit ihren Standardwerten steuern. Zwei Fälle brauchen das: Inhalt, der noch nicht fertig ist, und Vorlagen-Packs, bei denen die Optionen Maschinerie sind, die die Definitionen zusammenhält, und keine Entscheidung, die irgendwer treffen sollte. Zum Veröffentlichen entfernst du den Schlüssel wieder. Dasselbe geht pro Option: `"hide": true` im Objekt einer Option versteckt nur diese eine, ein fertiges Pack kann also einen Schalter für unfertigen Inhalt oder ein Vorlagen-Tor mitbringen, ohne dass eins davon auftaucht:

    { "enablePackB": { "default": false, "hide": true } }

Da sich eine versteckte Option nicht umlegen lässt, ist eine versteckte Option mit Standardwert true faktisch fest auf `true` gesetzt – für Inhalt, der durch die Options-Maschinerie verdrahtet bleiben muss, aber keine Wahl ist.

Eine Option kann auch ein Objekt mit einer Beschreibung sein, die im Optionsbildschirm unter ihrem Namen steht:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

Alle Schlüssel, die eine Optionsdatei annimmt:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Schlüssel                     | Pflicht | Wert                    | Standard                     | Was er macht                                                                                                                                                                                                                                                                        |
| ----------------------------- | ------- | ----------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ein Optionsname               | ja      | boolean oder ein Objekt |                              | `true`: Die Option startet auf `true`, ihr Inhalt ist von Anfang an dabei. `false`: Sie startet auf `false`, ihr Inhalt bleibt draußen, bis der Nutzer sie umlegt. Ein Objekt trägt die drei Schlüssel darunter                                                                     |
| `hide` auf oberster Ebene     | nein    | boolean                 | `false`                      | `true`: Hält die Optionen dieses Packs komplett aus dem Optionsbildschirm und aus der erzeugten Datei heraus, während sie den Inhalt weiterhin mit ihren Standardwerten steuern. `false`: Die Optionen erscheinen im Optionsbildschirm und werden in die erzeugte Datei geschrieben |
| `default`                     | ja      | boolean                 |                              | Der Wert der Option, bis der Nutzer ihn ändert. Ein Objekt ohne `default` vom Typ boolean wird mit einer Warnung übergangen                                                                                                                                                         |
| `hide` innerhalb einer Option | nein    | boolean                 | `false`                      | `true`: Versteckt nur diese eine Option, sie kann also nicht umgelegt werden und bleibt auf ihrem Standard. `false`: Sie wird im Optionsbildschirm gezeigt, wo sie umgelegt werden kann                                                                                             |
| `description`                 | nein    | Text                    | keine                        | Wird im Optionsbildschirm unter dem Namen der Option angezeigt                                                                                                                                                                                                                      |
| `stages` auf oberster Ebene   | nein    | Objekt                  | `{"provider": "gamestages"}` | Ist keine Option, sondern legt fest, wo die Stages gespeichert werden. `provider` ist `gamestages` oder `tags`, siehe den Absatz unten                                                                                                                                              |

Das oberste `stages`-Objekt wird nicht als Option gelesen. Es bestimmt, was die Stages sind, mit denen `hasStage`, `addStage`, `removeStage` und die Stage-Bedingungen arbeiten. `gamestages`, der Standard, macht sie zu GameStages-Stages, wenn GameStages installiert ist, sodass auch die eigenen Befehle von GameStages und die Stage-Prüfungen anderer Mods sie sehen. `tags`, oder ein Spiel ohne GameStages, macht sie zu Tags am Spieler. Das erste Pack, das `provider` setzt, entscheidet: Ein späteres Pack, das einen anderen nennt, wird protokolliert und ignoriert, ebenso ein unbekannter Wert. Das Root-Pack wird dafür nicht gelesen.

Beim Start werden die Optionsdateien eines Packs zu einer echten Config-Datei, die dem Nutzer gehört, benannt nach dem Pack: `rdploader/config/PackA.json`. Sie wird mit den Standardwerten des Packs angelegt und bei Pack-Updates zusammengeführt, sodass neue Optionen ankommen, ohne das zu verändern, was der Nutzer schon eingestellt hat. Änderungen greifen beim nächsten Spielstart, außer bei einer Option, die nur ein [Sprachtor](04-crafting-loot-and-trade.md#sprachtore) liest: Sie gilt sofort, wenn du auf Fertig drückst. Optionen gehören nur benannten Packs, also Zips, weil die erzeugte Datei nach dem Pack benannt ist; lose Dateien unter `rdploader/assets` haben keinen Pack-Namen und tragen keine Optionen – zippe losen Inhalt also zu einem benannten Pack, wenn er einen Schalter braucht.

Ist eine dieser Dateien kein gültiges JSON, wird sie mit den Standardwerten des Packs neu geschrieben, und deine alte Datei bleibt daneben als `<pack>.json.bak` erhalten; das Log sagt es. Auch die eigene Konfigurationsdatei des Mods wird gesichert, bevor Schlüssel entfernt werden, die der Mod nicht mehr kennt: die erste Kopie endet auf `.bak`, und spätere tragen Datum und Uhrzeit im Namen, damit die erste nicht überschrieben wird.

Die `requires`-Liste jeder Definition kann dann mit einem `config:`-Eintrag eine Option nennen: `"requires": ["config:enableTestingContent"]` registriert diesen Inhalt nur, solange die Option true ist, genau wie ein fehlender Mod ihn überspringen ließe. Ein bloßer Name prüft die Datei jedes Packs, und jedes Pack, das ihn definiert, muss zustimmen; `"config:PackA:enableTestingContent"` nennt ein bestimmtes Pack. Eine Option, die kein Pack definiert, gilt als false und wird einmal im Log vermerkt.

Ein `file:`-Eintrag hängt daran, dass eine Datei oder ein Ordner im Spielordner existiert, um Inhalt an etwas außerhalb von RDPLs eigenen Packs zu koppeln, etwa an das Ressourcenpaket eines anderen Mods: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registriert den Inhalt nur, solange genau diese Datei installiert ist. Der Pfad ist relativ zum Spielordner, immer mit Schrägstrichen, und darf kein `..` enthalten.

Ein `class:`-Eintrag hängt daran, dass eine Java-Klasse vorhanden ist, anhand ihres vollen Namens: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` registriert den Inhalt nur, solange diese Klasse gefunden werden kann. So unterscheidet man zwei Mods mit derselben Mod-ID, etwa IC2 und IC2 Classic, an einer Klasse, die nur einer von beiden hat. Die Klasse wird gesucht, ohne sie auszuführen, und die Antwort bleibt für die Sitzung gespeichert.

### Definitionen vererben

*wie definitionen funktionieren*

Eine Block- oder Item-Definition kann mit `"inherits"` von einer anderen derselben Art ausgehen, indem sie den Registry-Namen irgendeiner Variante nennt, und dann überschreiben, was abweicht:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

Das Kind kopiert jeden Wert aus der Datei des Elternteils und aus der genannten Variante, die Dateireihenfolge spielt nie eine Rolle, Ketten werden vom Elternteil abwärts aufgelöst, und ein Zirkelbezug oder ein fehlender Elternteil landet im Log und lässt das Kind so, wie es geschrieben steht. Felder, die das Kind schreibt, ersetzen den geerbten Wert; verschachtelte Varianteneigenschaften überschreiben einzeln, Listen wie `requires` dagegen komplett – schreib also die ganze Liste, die du haben willst. Blöcke erben nur von Blöcken und Items nur von Items.

Dimensions- und Biomdateien erben auf dieselbe Weise, nur pro Datei statt pro Variante. `"inherits"` nennt eine andere Datei derselben Art, als `namespace:pfad` oder als bloßen Pfad im selben Namespace, und das Kind beginnt mit einer Kopie davon:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

Schlüssel, die das Kind schreibt, ersetzen den geerbten Wert. Ausnahme ist ein Objekt auf oberster Ebene wie `terrain`, `biomes`, `sky` oder `placement`, das eine Ebene tiefer verschmolzen wird: Die Schlüssel des Kindes gewinnen, die übrigen des Elternteils bleiben. Alles darunter und jede Liste wird ganz ersetzt. `id` und `suffix` werden nie geerbt, ein Dimensions-Kind braucht also weiterhin eine eigene `id`. `requires` wird wie jede Liste geerbt, zum Leeren also `"requires": []` schreiben. Ketten werden vom Elternteil aus aufgelöst, die Dateireihenfolge spielt nie eine Rolle, und ein Kreis oder ein fehlender Elternteil wird in `rdpl.log` protokolliert und lässt das Kind wie geschrieben. Haben zwei Packs denselben Dateinamen, liefert das Pack, das ihn gewinnt, den Elternteil. Ein Biom auf Basis eines Vanilla-Bioms nutzt `baseBiome`; `inherits` nennt nur RDPL-Biomdateien.

### Block- und Item-Vorlagen

*wie definitionen funktionieren*

Ein Elternteil kann eine reine Vorlage sein, die nie ins Spiel kommt, denn die Vererbung liest die Definitionsdateien selbst und nicht das, was registriert wurde. Häng die Vorlage an eine versteckte Option, die fest auf `false` steht, und sie registriert nichts, während ihre Werte vererbbar bleiben:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

Die Vorlage registriert sich nie, während `jacks_ore` mit Material, Sound, Werkzeug, Tab, Erfahrungsdrops und Widerstand der Vorlage registriert wird und nur die Härte überschreibt. Das Kind muss sein eigenes `requires` schreiben, hier auf eine leere Liste gesetzt, weil es sonst das des Elternteils erbt und mit ihm verschwinden würde. Ein Dimensions- oder Biom-Elternteil kann auf die gleiche Weise eine Vorlage sein, gesperrt durch dieselbe Option, auf `false` gesetzt. Eine Vorlagen-Dimension braucht trotzdem eine `id`, vergib also eine, die keine Dimension nutzt.

## Was du überschreiben kannst

*wie packs funktionieren*

- **Alles im assets-Ordner eines Mods**: Texturen, Modelle, Blockstates, Sprachdateien, Sounds, Schriftarten, Splash-Texte, Handbücher, Anleitungen
- **Fortschritte und Beutetabellen**, serverseitig, sie funktionieren also auch auf dedizierten Servern
- **Rezepte**: das Rezept eines Mods ersetzen oder ein eigenes hinzufügen
- **Strukturvorlagen**: die `.nbt`-Dateien, die Mods für generierte Gebäude nutzen, unter `<namespace>/structures/`
- **Funktionen**: die `.mcfunction`-Dateien unter `<namespace>/functions/`
- **Registry-Umbenennungen**: alte Welten am Leben halten, wenn ein Mod einen Block oder ein Item umbenennt
- **Rezept-Entfernungen**: ein Handwerksrezept nach Name, Namespace oder Ergebnis löschen
- **Rezept-Tausch**: ein Item durch ein anderes ersetzen, in jedem Handwerks- und Ofenrezept, das es nutzt, siehe [Rezepttausch](04-crafting-loot-and-trade.md#rezepttausch)
- **Deaktivierte Blöcke und Items**: jeden Block und jedes Item aus dem Spiel nehmen, siehe [Deaktivierte Blöcke und Items](04-crafting-loot-and-trade.md#deaktivierte-blöcke-und-items)
- **Beute-Injektionen**: einen Pool zu einer Beutetabelle hinzufügen, statt sie komplett zu ersetzen; eine Datei kann `requires` tragen, eine Liste aus Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, und wird sonst übersprungen
- **Beute-Entfernungen**: einen Eintrag oder ein Item aus einer Beutetabelle entfernen oder sie leeren, ohne die Tabelle zu ersetzen
- **Spielerbeute**: beim Tod eines Spielers eine Beutetabelle auswürfeln, zusätzlich zu dem, was er dabeihatte, oder an dessen Stelle
- **Seelengebundene Gegenstände**: markierte Gegenstände bleiben über Tod und Wiederbelebung erhalten
- **Blockdrops**: dem Drop eines beliebigen Blocks beim Abbau durch einen Spieler etwas hinzufügen oder ihn ersetzen
- **Zuchtnahrung**: Nahrung hinzufügen, auf der ein Tier sich paart und bei manchen Tieren folgt, siehe [Zuchtnahrung](04-crafting-loot-and-trade.md#zuchtnahrung)
- **Eigenschaften vorhandener Blöcke, Items und Tränke**: Härte, Licht, Stapelgrößen, Essbarkeit für alles, die Effekte eines Tranks, siehe [Eigenschaften überschreiben](03-blocks-and-items-2.md#eigenschaften-überschreiben)
- **Vorhandene Mobs**: Attribute, Tasks, Sounds, Flags und Spawns eines Mobs, den das Spiel oder ein Mod bereits hat, siehe [Einen vorhandenen Mob ändern](05-creatures-and-hazards-1.md#einen-vorhandenen-mob-ändern)
- **Ore-Dictionary-Namen, Ofenrezepte, Brenndauern, Kreativtabs und Sound-Events**

Jeder dieser Ordner hat in der Config außerdem einen Schalter, sodass ein Modpack einen auf `false` setzen kann, ohne die Packs anzufassen:

| Einstellung        | Kategorie  | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | ---------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`   | `true`: Registriert die Blöcke und Items aus `blocks/*.json` und `items/*.json`. `false`: Sie werden nicht registriert, Welten mit ihnen zeigen fehlende Blöcke; ein Neustart ist nötig                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `oreDictionary`    | `content`  | `true`   | `true`: Wendet `oredict/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `removals`         | `recipes`  | `true`   | `true`: Wendet `recipe_removals/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `swaps`            | `recipes`  | `true`   | `true`: Wendet `recipe_swaps/*.json` und `craft_rules/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `disableOverrides` | `recipes`  | `false`  | `true`: Dieser Mod ersetzt oder ergänzt keine Rezepte, nur nötig, wenn ein anderer Coremod beim Laden von Rezepten in Konflikt gerät. `false`: Er tut es                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lootInjections`   | `data`     | `true`   | `true`: Wendet `loot_injections/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lootRemovals`     | `data`     | `true`   | `true`: Wendet `loot_removals/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `enchanting`       | `data`     | `true`   | `true`: Wendet `enchanting/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `breeding`         | `data`     | `true`   | `true`: wendet `breeding/*.json` an. `false`: diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `affixes`          | `data`     | `true`   | `true`: Wendet `affixes/*.json` und `gems/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `blockDrops`       | `data`     | `true`   | `true`: Wendet `block_drops/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `mobDrops`         | `data`     | `true`   | `true`: Wendet `mob_drops/*.json` an. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `registryRemaps`   | `data`     | `true`   | `true`: Wendet die `registry_remap`-Dateien an, damit vor einer Umbenennung gespeicherte Welten ihre Blöcke und Items behalten. `false`: Diese Dateien werden nicht angewendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `foldersOff`       | `content`  | leer     | Ordnernamen, einer pro Zeile, deren Dateien nicht gelesen werden: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` und `zones`. Dies sind die Ordner ohne eigenen Schalter. Ein Name, der nicht in dieser Liste steht, wird im Log gemeldet und tut nichts. Leer liest jeden Ordner; jeder aufgeführte Ordner, den ein Pack füllt, wird im Log gemeldet |
| `load`             | `worldgen` | `true`   | `true`: Erzeugt die Erzadern aus `worldgen/*.json` in neuen Chunks. Vorhandene Chunks bleiben unverändert. `false`: Es werden keine Erzadern erzeugt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

RDPL eignet sich gut dafür, ein oder zwei Rezepte zu ersetzen, und Rezepte für eigenen Inhalt gehören mit in dasselbe Pack. Für volle Rezeptkontrolle über ein ganzes Modpack sind CraftTweaker und GroovyScript die besseren Werkzeuge, und eine Datei hier ersetzt das Original weiterhin vollständig – um also eine einzelne Zutat zu ändern oder einen einzelnen Beuteeintrag zu streichen, nimm die beiden.

## Packs nur auf dem Server

*wie packs funktionieren*

Ein Pack kann allein auf dem Server liegen, mit Spielern auf reinen Vanilla-Clients, unter einer Bedingung: **nichts darin darf irgendetwas registrieren**. Beide Mod-IDs akzeptieren jede Gegenstelle; das Pack entscheidet. Ein Vanilla-Client spielt mit den Registries, die er mitgebracht hat; ein Pack, das sie erweitert, muss also auf beide Seiten.

| Server allein genügt                                                                                                                                                                                   | Pack muss auch auf den Client                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                                                            |
| `for_each` (dessen reine Asset-Generatoren auch den Client brauchen), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                        | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (Tooltip-Zeilen für Gegenstände und Verzauberungen, Namen von Affixen und Edelsteinplätzen) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions`, die eine neue Dimension hinzufügen, `portalframes`                                                                                          |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                                                         |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (für Berufe, die der Client kennt: die von Vanilla oder eines beidseitigen Mods)                                                 | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (das Intro wird einem Vanilla-Client nie gezeigt)                                                       |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (Client-Ordner – ohne Client weglassen)                                                                                 |
| die ganze Steuerungsebene, Einstellungen und Vorgenerierung                                                                                                                                            |                                                                                                                                                                     |

Die rechte Spalte ist eine harte Grenze: Ein Vanilla-Client, der in eine unbekannte Dimension geschickt wird, fliegt sofort raus, und unbekannte Blöcke lassen sich ihm nicht beschreiben. Die linke Spalte funktioniert, weil alles darin entweder vollständig serverseitig läuft oder den Client über Netzwerkpakete erreicht, die Vanilla ohnehin spricht (vom Server gefülltes Ergebnisfeld der Werkbank, gewöhnliche Fortschritts-Netzwerkpakete, Statusmeldungen bei abgelehnten Toren, ein Vorgenerierungs-Halt aus Vanilla-Netzwerkpaketen für Spielmodus, Titel und Teleport).

Sie bleiben auf dem Server und werden nur vom eigenen Client des Mods gezeichnet: das `background` einer Bossleiste, `heartColors` in einer Herzen-Datei, `tooExpensive` in einer Amboss-Datei, `enchantCosts` und `lapisCosts` in einer Verzauberungs-Datei sowie die Namen von Affixen und Edelsteinplätzen und der Tooltip seelengebundener Gegenstände. Dasselbe gilt für `hideOnly` in einer Disabled-Datei, den `tooltip` einer Rezeptsperre, `hideInViewer`, `hide` und `tooltip` einer Herstellungsregel, die `rarity` einer Überschreibung und die Himmelsschlüssel einer Dimensionsdatei. Ist `vanillaClients` auf `true` gesetzt, wird jeder dieser Werte, den ein Pack setzt, im Log genannt, und der Rest seiner Datei gilt weiter. Der Tooltip seelengebundener Gegenstände wird nicht im Log genannt, weil jede Soulbound-Datei einen hat.

Dimensionsdateien werden ebenfalls gelesen. Eine, deren `id` eine [bestehende Dimension](06-the-world-1.md#bestehende-dimensionen) ist, wendet ihre serverseitigen Schlüssel an, etwa `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` und `seasons`. Eine Datei, die eine neue Dimension-ID hinzufügen würde, wird nicht registriert, und ein Galacticraft-Körper wird übersprungen, jeweils mit einer Warnung im Log.

`worldtemplates` liegt mit einer Ausnahme auf der Serverseite: **`rubicWorld` und `vanillaClients` schließen sich aus**. Eine Rubic-Welt besteht aus Würfeln, und einem Client ohne den Mod lassen sie sich nicht schicken – er flöge beim Anmelden raus oder sähe schlicht nichts. Sind beide gesetzt, entsteht eine gewöhnliche Welt statt einer Rubic-Welt, und das Log sagt warum; ein Server, der jeden Spieler abweist, entsteht so gar nicht erst. Nur ein Fall hält das Spiel wirklich an: `vanillaClients` für eine Welt einzuschalten, die *bereits* als Rubic-Welt angelegt wurde. Einen solchen Spielstand als gewöhnliche Welt zu laden würde ihn zerstören, also bleibt er unangetastet und die Entscheidung bei dir.

Einrichtung:

1. Setze `vanillaClients` in der Config auf `true` (Kategorie `content`, braucht einen Neustart). Das erzwingt die rechte Spalte: Diese Ordner werden beim Laden übersprungen, jede übersprungene Datei steht namentlich im Log – aus einer durchgerutschten Blockdatei wird eine Logzeile statt einer abgelehnten Verbindung.
2. Halte Definitionen trotzdem aus den rechten Ordnern heraus; übersprungene Dateien sind totes Gewicht. Wo das Pack Items nennt (das `hold` eines Tors, `killedDrops`, Rezeptergebnisse, Handel), nenne nur Items, die Vanilla oder die anderen beidseitigen Mods des Servers mitbringen.
3. Lass Entity-Varianten weg. Jede wird als eigene Entity registriert, die ein Vanilla-Client nicht spawnen kann, also überspringt `vanillaClients` sie wie Blöcke und nennt sie im Log; ein `standIn` einer Seite oder ein Spawn, der eine nennt, hat dann nichts zu erzeugen.
4. Auf dem Server installieren wie üblich. Auf Spielerrechnern landet nichts; `/rdpl` existiert dort nicht, also nutzen die Spieler die `/rdplserver`-Formen: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` und `reset.voteSays` nennen standardmäßig `/rdpl`, formuliere sie in einem Pack für Vanilla-Clients also mit `/rdplserver`.
5. Mit einem einzigen sauberen Vanilla-Client derselben Version testen. Fehler sind laut – die Verbindung wird an der Tür abgelehnt, nicht später still kaputt.
6. Akzeptierte Lücken:
   - Server-Rezepte lassen sich craften, erscheinen aber nicht im Rezeptbuch.
   - Das Welt-Intro wird nicht gezeigt. Auf einen Vanilla-Client wird auch nicht gewartet: Er wird sofort begrüßt, mit allen anderen aus einem Vorgenerierungs-Halt entlassen und hält `/rdpl round start` nie auf.
   - Was dieser Mod als Karte zeigt, etwa Ergebnisse, den Hinweis an die Führung oder `saysCard`-Zeilen, kommt als Chatzeilen an, und Einblendungen mitten im Bild, etwa die der Lobby, als Titel.
   - Der Dialog eines Dorfbewohners kommt als Chatzeilen an, jede Antwort als nummerierte Zeile zum Anklicken, die `/rdplserver talk <number>` ausführt.
   - Eine Härtegruppe legt fest, wie lange der Server zum Abbauen eines Blocks braucht, die Riss-Animation des Clients läuft aber im gewohnten Tempo des Blocks. Ein Override einer Zahl, die auch der Client liest, etwa Stapelgröße, Haltbarkeit, Härte oder Licht, zeigt dort weiter den alten Wert.
   - Das `adventure`-Abbauen einer Härtegruppe funktioniert nicht: Ein Vanilla-Client im Abenteuermodus beginnt nie zu graben, solange der gehaltene Gegenstand den Block nicht in seinem eigenen `CanDestroy`-Tag nennt.
   - Ein deaktivierter Block oder ein deaktiviertes Item erscheint weiter in den Kreativ-Tabs eines Vanilla-Clients, weil der Client sie selbst aufbaut; alles andere am Deaktivieren wirkt vom Server aus.

## Registry-Umbenennungen

*wie packs funktionieren*

`<namespace>/registry_remap/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Wenn ein Mod einen seiner Blöcke oder Items umbenennt, verlieren Welten, die vor der Umbenennung gespeichert wurden, sie. Leg hier eine Datei ab, die den alten Namen auf den neuen abbildet:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Schlüssel  | Pflicht | Wert          | Standard | Was er macht                                                                                    |
| ---------- | ------- | ------------- | -------- | ----------------------------------------------------------------------------------------------- |
| `registry` | ja      | Registry-Name |          | Die Registry, zu der die Einträge gehören, meist `minecraft:items` oder `minecraft:blocks`      |
| `mapping`  | ja      | Objekt        |          | Alte Namen auf neue, je ein Paar `"oldmod:old_name": "newmod:new_name"` pro umbenanntem Eintrag |

Umbenennungen verketten sich: Bildest du A auf B ab und später B auf C, geht A direkt auf C. Ein Item-Name, den ein Pack schreibt und der nicht mehr registriert ist, folgt ebenfalls den Umbenennungen von `minecraft:items`.

## Mod-API

*wie packs funktionieren*

Ein Mod kann RDPL-Inhalte in seinem eigenen Jar mitbringen und braucht dafür kein eigenes Pack. Leg einen Ordner namens `rdploader` in die Wurzel des Jars und bau ihn genau wie ein Pack auf:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

Was ein Mod mitbringt, ist ein Standard, kein Override. Es lädt unter jedem Pack im Pack-Ordner, alles von einem Pack-Autor gewinnt also dagegen, und ein Mod darf nur Dateien unter einem Namespace liefern, den er in seiner eigenen `mcmod.info` nennt, einer einfachen Liste von Mods oder einem Objekt mit einer Liste `modList`, deren Einträge je eine `modid` tragen. Dateien unter jedem anderen Namespace werden mit einer Warnung übergangen, ebenso ein verschachtelter `rdploader`-Ordner innerhalb eines Namespace, damit kein Mod stillschweigend die Inhalte eines anderen Mods oder eines Pack-Autors umschreibt.

Jeder Mod, der so etwas mitbringt, bekommt beim ersten Erkennen einen Eintrag in `rdploader/config/mods.json`:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Feld       | Werte               | Standard | Was es macht                                                                                                                                                                     |
| ---------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` oder `false` | `true`   | `true`: die Inhalte dieses Mods sind geladen. `false`: sie werden nicht geladen, so wie `.disabled` ein Pack abschaltet                                                          |
| `priority` | `-1` oder eine Zahl | `-1`     | `-1` hält den Mod unter jedem Pack; jede andere Zahl setzt ihn in die gewöhnliche [Prioritätsreihenfolge](01-getting-started.md#packs-organisieren) neben die nummerierten Packs |

Ein Mod-Pack kommt nie in die Überschreibungsstufe der Ressourcenpakete, egal was `overrideResourcePacks` sagt, denn darum kann nur ein Pack-Autor mit dem Buchstaben `O` bitten. Das Log kennzeichnet Mod-Packs und listet Packs mit dem niedrigsten zuerst, es lädt also nichts ungesehen.

## Packs für 1.20.1, 1.21.1 und 26.x

*wie Packs funktionieren*

Ein Pack für die 1.20.1-, 1.21.1- oder 26.x-Linie dieses Mods lädt auch hier. Der Loader erkennt es an einem `pack.mcmeta`-Format über 3, an einem `data/`-Ordner neben `assets/` oder an `.json`-Sprachdateien und `textures/block/` ohne 1.12.2-Gegenstück und trägt es auf dieselbe Art zurück, egal für welche dieser Linien es geschrieben wurde. Ein Zip wird einmal umgewandelt, und zwar in sich selbst: Jede Datei, die 1.12.2 anders liest, landet im Ordner `versions/1.12.2/` des Zips, und die modernen Dateien in der Wurzel bleiben, wie sie waren. So lädt dasselbe Zip weiterhin unter 1.20.1, 1.21.1 und 26.x, wie unter [ein Zip für jede Version](01-getting-started.md#packs-organisieren) beschrieben. Die Portierung kennzeichnet den Ordner, den sie schreibt, mit einer Datei `port.stamp`, die die Version von RDPL enthält. Ein Zip, das schon einen Ordner `versions/1.12.2/` hat, wird darüber gelesen; nennt dessen `port.stamp` eine andere Version von RDPL, schreibt die Portierung den Ordner neu, ersetzt jede Datei darin und nennt jede im Log, und ein Ordner ohne `port.stamp`, etwa einer, den der Autor des Packs geschrieben hat, wird nie ein zweites Mal umgewandelt. Von den Dateien in der Wurzel werden nur die weiter gelesen, die die Portierung unverändert durchreicht, etwa Sounds und Texturen außerhalb von `textures/block/` und `textures/item/`. Das Zip wird zuerst in eine temporäre Datei geschrieben und ersetzt das Original erst, wenn es vollständig ist. Lose Dateien unter `rdploader/assets` und `rdploader/data` werden nicht umgeschrieben; sie laufen bei jedem Scan des Ordners durch dieselbe Portierung. Die Lang-, Modell-, Blockstate- und Pixelkarten-Dateien, die ein Generator für ein solches Pack erzeugt, werden wie die eigenen Dateien des Packs umgewandelt; sein übriges erzeugtes JSON wird als 1.12.2-Dateien geschrieben.

Eine moderne Blockdatei kommt mit einem `meta` für jede Variante zurück, in der Reihenfolge, in der die Varianten stehen, und ihre Tags werden zu Namen im Ore Dictionary. Die Teilblöcke einer hohen Pflanze werden wie die Basis portiert: Jeder bekommt auf dieselbe Weise seinen Blockstate und seine Modelle.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Moderne Datei                                                                | 1.12.2-Datei                                                                        |
| ---------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `data/<ns>/<ordner>/` für jeden Definitionsordner                            | `assets/<ns>/<ordner>/`                                                             |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`            |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                           |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, die `gameLoopFunction` der Oberwelt    |
| `minecraft:smelting`-Rezepte                                                 | `assets/<ns>/furnace/converted_smelting.json`                                       |
| `assets/<ns>/lang/<sprache>.json`                                            | `assets/<ns>/lang/<sprache>.lang`                                                   |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, `gate.json` bleibt unverändert          |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                               |
| `models/item/<variante>.json`                                                | `models/item/<datei>/<variante>.json`                                               |
| kein Blockstate (auf der modernen Linie erzeugt)                             | ein erzeugter Forge-Blockstate je Blockdatei, mit den Modellen, die ihr Typ braucht |

- Jede moderne Vanilla-ID wird über eine Flattening-Tabelle im Jar zurückgetragen, gebaut aus den Datenfixern des Spiels, und kommt als der 1.12.2-Block oder das Item mit seinen Metadaten heraus: `minecraft:red_wool` wird `minecraft:wool:14`, `minecraft:oak_log` mit `axis=x` wird `minecraft:log:4`. Wo ein Schlüssel Block und Meta getrennt hält, etwa `block` in Worldgen und `modelBlock`, landet das Meta in `meta` oder `modelMeta`; ein `soil` behält den ganzen Block. Die eigenen IDs des Packs lösen sich über seine eigenen Dateien auf: `mypack:worm` wird `mypack:test_ore:1`. Namen von Entities, Biomen, Beutetabellen, Sounds, Partikeln und Attributen werden genauso zurückgetragen, und eine benannte Dimension wird zur Zahl: Die eigenen des Packs nehmen ihre `id` oder, ohne eine, eine feste Zahl ab 1000, die das Log nennt.
- Ein Name wird nur unter einem Schlüssel zurückgetragen, von dem der Konverter weiß, dass er einen Block, ein Item oder eine Entität enthält: darunter `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` und `match` für Items, `block`, `fillBlock`, `spreadsOnto` und `ignitedByFluid` für Blöcke sowie `entity`, `catchers` und `victim` für Entitäten. Ein Vanilla-Name unter einem anderen Schlüssel bleibt, wie er geschrieben ist, und das Log nennt den Schlüssel immer dann, wenn 1.12.2 diesen Namen anders benennt.
- Tags werden über die Umkehrung der Konventions-Zuordnung zu Ore-Dictionary-Namen: `forge:gems/testium` und `c:gems/testium` werden `gemTestium`, `minecraft:logs` wird `logWood`. Ein `tag` als Rezeptzutat wird zur Zutat `forge:ore_dict` und das Rezept zu `forge:ore_shaped` oder `forge:ore_shapeless`; der `tag` eines Brennstoffs wird `oreDict`. Jedes Item in einem Rezept bekommt ein `data`, denn 1.12.2 weist ein Item mit Untertypen ohne eines ab.
- In einer Sprachdatei wird `block.mypack.worm` zu `tile.mypack:test_ore.worm.name`, `item.` genauso unter `item.`, `itemGroup.mypack.tab` wird `itemGroup.tab` und `fluid.mypack.x` wird zu beiden Flüssigkeitsschlüsseln von 1.12.2.
- Beutetabellen verlieren, was 1.12.2 nicht lesen kann: Die Variante eines Items wird `set_data`, Zahlenquellen werden `min` und `max`, Pools bekommen einen `name`, Einträge `alternatives` und `group` werden aufgelöst, und eine Funktion, Bedingung oder Eintragsart, die 1.12.2 nicht hat, fällt mit einer Zeile im Log weg. In einem Fortschritt wird `items` zu `item` und `data`, und ein `tag` wird `forge:ore_dict`.
- Funktionen werden Zeile für Zeile in die Syntax von 1.12.2 umgeschrieben: `execute as ... at @s run` wird `execute <entity> ~ ~ ~`, `execute if block` wird `detect`, `tag` und `team` werden `scoreboard players tag` und `scoreboard teams`, `data merge` wird `blockdata` und `entitydata`, und Selektoren tauschen `distance`, `scores`, `limit` und `gamemode` gegen `r`, `score_X_min`, `c` und `m`. `SpawnData` eines Spawners verliert seine `entity`-Hülle. Eine Zeile, die die Portierung nicht tragen kann, etwa `bossbar` oder eine Makrozeile, wird zum Kommentar, und das Log nennt Datei, Zeile und Grund, damit die Funktion trotzdem lädt.
- Eine Struktur-`.nbt` über Datenversion 1343 bekommt ihre Palette, ihre Spawner, ihre Item-Stapel und ihre Entity-IDs zurückgetragen; ein Block ohne 1.12.2-Gegenstück bleibt wie geschrieben und setzt Luft.
- Der Boden einer modernen flachen Welt liegt am unteren Rand der Welt, 1.12.2 legt eine flache Welt ab y 0 an, also schiebt die Portierung Höhen um 64 nach oben (um das `worldMinHeight` der Vorlage, wenn sie eines nennt): `worldSpawn` und `resetSendsTo` einer flachen Vorlage, die Spawnhöhen eines Teams, das `groundLevel` einer flachen Dimension und jedes absolute y in den Funktionen, wenn die Oberwelt des Packs flach ist.
- Weggelassen, jeweils mit einer Zeile im Log: datengetriebene Worldgen von Vanilla, Dimensionstypen, Schadensarten, Verzauberungen und andere Registries, die 1.12.2 nicht hat; Block-, Entity- und Flüssigkeits-Tags; Funktions-Tags außer `tick`; Steinmetz-, Schmiede- und andere Rezeptarten, die 1.12.2 nicht hat; Item-Komponenten; die Strukturschlüssel, die nur moderne Welten erzeugen; ein `behavesAs`-Name außer `till`, `path`, `bush` und `animals`; `jobSite`, und ein Beruf ohne `careers` bekommt einen nach seiner Datei benannten.

Das Log enthält eine Zusammenfassung je umgewandeltem Pack und eine Zeile für jede Datei, die verschoben, umgewandelt, weggelassen oder nicht übernommen werden konnte; jeden Schlüssel, den 1.12.2 nicht liest, meldet weiterhin der Parser, der auf ihn trifft. Die Portierung ist ein Best-Effort-Versuch, kein fertiges Pack: Lies diese Zeilen und erledige von Hand, was sie nennen, zuerst jeden erzeugten Blockstate, dessen Texturen sie nicht finden konnte. Nimm diese Korrekturen in der Wurzel des Packs oder in einem eigenen Zip, nie im Ordner `versions/1.12.2/`, den die Portierung geschrieben hat: Eine andere Version von RDPL schreibt diesen Ordner neu.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](01-getting-started.md) · [Weiter →](03-blocks-and-items-1.md)
