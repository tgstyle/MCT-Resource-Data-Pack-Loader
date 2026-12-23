[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](01-getting-started.md) · [Weiter →](03-blocks-and-items-1.md)

# Wie Packs funktionieren

## Wie Definitionen funktionieren

*wie packs funktionieren*

Neben den Ordnern, die Dateien überschreiben, gibt es Ordner, die neue Dinge beschreiben. Eine Definitionsdatei fasst unter `variants` ein oder mehrere Dinge einer Art zusammen, und jeder Schlüssel in `variants` ist ein Registry-Name: `data/mypack/blocks/ore.json` mit einer Variante namens `ruby_ore` registriert `mypack:ruby_ore`. Der Name der Datei selbst ist eine Gruppierung und nicht mehr; eine Datei kann einen Block enthalten oder ein Dutzend, die ihre Einstellungen teilen.

Registriert wird mit der niedrigsten Priorität, die der Loader anbietet: Registriert ein echter Mod denselben Namen, gewinnt der Mod, und deine Datei wird ignoriert. Nichts hier kann einen Mod ersetzen.

Wenn zwei Packs dieselbe ID definieren, gewinnt das in der Ladereihenfolge letzte Pack, und das Log nennt, welches es ersetzt hat. Namen von Teams und Wertungszielen sind die Ausnahme: der erste bleibt erhalten, und das Log meldet den späteren als Fehler.

**Wo die Grenze liegt.** Alles, was eine eigene Block-Entity, einen Bildschirm, ein Inventar oder eigene Logik pro Tick braucht, braucht einen echten Mod, mit einer Ausnahme: dem Typ [container](03-blocks-and-items-1.md#behälter), der ein Inventar und einen Bildschirm mitbringt. Alles darunter geht auch ohne Mod.

### Dein Namespace ist dein Mod

*wie definitionen funktionieren*

Der Namespace, den du wählst, ist in jeder praktischen Hinsicht eine Mod-ID. Nichts davon wird als Mod geladen, und in der Mod-Liste taucht es nie auf, aber alles, was eine Mod-ID liest, liest deine:

- Registry-Namen sind `mypack:ruby_ore`, genau wie die eines Mods, und sie werden in jede gespeicherte Welt geschrieben, die sie enthält.
- Die Whitelists für Erz, Biome und Rezepte in den `settings` einer [Weltvorlage](06-the-world-1.md#weltvorlagen) gleichen damit ab, und `"oreWhitelist": ["mypack"]` behält also dein Erz und sperrt das aller anderen.
- `/rdpl which`, `/rdplserver oregen` und die Berichte gruppieren danach.
- JEI, Tags und die Abfragen anderer Mods sehen ihn genauso.

Wähl also am Anfang einen Namen und ändere ihn nie wieder. Ein umbenannter Namespace lässt alles verwaisen, was schon in einer Welt liegt, genau wie bei einem Mod, der seine ID ändert; das zu reparieren ist die Aufgabe von `registry_remap`.

Das gilt in beide Richtungen: `requires` nimmt einen Pack-Namespace genauso bereitwillig wie eine installierte Mod-ID, ein Pack kann also von einem anderen abhängen und übersprungen werden, wenn das nicht installiert ist.

Fehlt ein Mod oder ein Pack, das in `requires` genannt wird, wird die Definition übersprungen: Eine Zeile geht nach `logs/rdpl.log` und nennt, was gefehlt hat, und das Spiel läuft weiter. Wenn ein Block, den du erwartet hast, nicht im Kreativtab liegt, ist diese Logzeile die erste Stelle zum Nachsehen.

`requires` nimmt nur bloße IDs. Es gibt keine Syntax für Versionsbereiche, es kann also sagen, dass ein Mod da sein muss, aber nicht, welche Version.

Die eigene ID des Mods, `resourcedatapackloader`, ist reserviert. Inhalt darunter zu definieren wird ignoriert und protokolliert, weil es Besitz an Dingen anmelden würde, die dieser Mod selbst registriert. Die Assets dieses Mods zu überschreiben ist weiterhin in Ordnung, nur Inhalt dort zu registrieren nicht.

Jede Tabelle unten folgt den Konventionen aus [Die Tabellen lesen](01-getting-started.md#die-tabellen-lesen).

Die meisten Definitionen nehmen außerdem `requires` an, eine Liste von Mod-IDs oder Pack-Namespaces, die vorhanden sein müssen, sonst wird die Datei übersprungen.

### Pack-Optionen

*wie definitionen funktionieren*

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

| Schlüssel                     | Pflicht | Wert                    | Standard                     | Was er macht                                                                                                                                                                                                                         |
| ----------------------------- | ------- | ----------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| ein Optionsname               | ja      | boolean oder ein Objekt |                              | `true` oder `false` ist der Standard der Option: `true` startet sie auf `true`, `false` startet sie auf `false`. Ein Objekt trägt die drei Schlüssel darunter                                                                        |
| `hide` auf oberster Ebene     | nein    | boolean                 | `false`                      | `true` hält die Optionen dieses Packs komplett aus dem Optionsbildschirm und aus der erzeugten Datei heraus, während sie den Inhalt weiterhin mit ihren Standardwerten steuern. `false` zeigt sie im Optionsbildschirm wie üblich an |
| `default`                     | ja      | boolean                 |                              | Der Wert der Option, bis der Nutzer ihn ändert: `true` startet sie auf `true`, `false` startet sie auf `false`. Ein Objekt ohne `default` vom Typ boolean wird mit einer Warnung übergangen                                          |
| `hide` innerhalb einer Option | nein    | boolean                 | `false`                      | `true` versteckt nur diese eine Option, sie kann also nicht umgelegt werden und bleibt auf ihrem Standard. `false` zeigt sie im Optionsbildschirm, wo sie umgelegt werden kann                                                       |
| `description`                 | nein    | Text                    | keiner                       | Wird im Optionsbildschirm unter dem Namen der Option angezeigt                                                                                                                                                                       |
| `stages` auf oberster Ebene   | nein    | Objekt                  | `{"provider": "gamestages"}` | Ist keine Option, sondern legt fest, wo die Stages gespeichert werden. `provider` ist `gamestages` oder `tags`, siehe den Absatz unten                                                                                               |

Ein Pack kann neben seinem `assets` und `data` einen `config`-Ordner tragen, mit JSON-Dateien voller true/false-Optionen und ihren Standardwerten:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Eine Datei mit `"hide": true` auf oberster Ebene hält die Optionen dieses Packs komplett aus dem Optionsmenü und aus der erzeugten Datei heraus, während die Optionen den Inhalt weiterhin mit ihren Standardwerten steuern. Zwei Dinge wollen das: Inhalt, der noch nicht fertig ist, und Vorlagen-Packs, bei denen die Optionen Maschinerie sind, die die Definitionen zusammenhält, und keine Entscheidung, die irgendwer treffen sollte. Zum Veröffentlichen entfernst du den Schlüssel wieder. Dasselbe geht pro Option: `"hide": true` im Objekt einer Option versteckt nur diese eine, ein fertiges Pack kann also einen Schalter für unfertigen Inhalt oder ein Vorlagen-Gate mitbringen, ohne dass eins davon auftaucht:

    { "enablePackB": { "default": false, "hide": true } }

Da sich eine versteckte Option nicht umlegen lässt, ist eine versteckte Option mit Standardwert true faktisch fest auf `true`, für Inhalt, der durch die Options-Maschinerie verdrahtet bleiben muss, aber keine Wahl ist.

Eine Option kann auch ein Objekt mit einer Beschreibung sein, die im Optionsmenü unter ihrem Namen steht:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

Das oberste `stages`-Objekt wird nicht als Option gelesen. Es bestimmt, was die Stages sind, mit denen `hasStage`, `addStage`, `removeStage` und die Stage-Bedingungen arbeiten. `gamestages`, der Standard, macht sie zu GameStages-Stages, wenn GameStages installiert ist, sodass auch die eigenen Befehle von GameStages und die Stage-Prüfungen anderer Mods sie sehen. `tags`, oder ein Spiel ohne GameStages, macht sie zu Tags am Spieler. Das erste Pack, das `provider` setzt, entscheidet: Ein späteres Pack, das einen anderen nennt, wird protokolliert und ignoriert, ebenso ein unbekannter Wert. Das Root-Pack wird dafür nicht gelesen.

Beim Start werden die Optionsdateien eines Packs zu einer echten Config-Datei, die dem Nutzer gehört, benannt nach dem Pack: `rdploader/config/PackA.json`. Sie wird mit den Standardwerten des Packs angelegt und bei Pack-Updates zusammengeführt, sodass neue Optionen ankommen, ohne anzurühren, was der Nutzer schon eingestellt hat. Änderungen greifen beim nächsten Spielstart, außer bei einer Option, die nur [bedingte Sprachdateien](04-crafting-loot-and-trade.md#bedingte-sprachdateien) lesen: Sie greift, sobald du auf Fertig klickst, und die Schaltfläche Pack-Optionen auf den Bildschirmen Welt auswählen und Neue Welt erstellen ist der Ort, an dem ein Spieler sie umlegt. Optionen gehören nur benannten Packs, also Zips, weil die erzeugte Datei nach dem Pack benannt ist; lose Dateien unter `rdploader/assets` und `rdploader/data` haben keinen Pack-Namen und tragen keine Optionen, zippe losen Inhalt also zu einem benannten Pack, wenn er einen Schalter braucht.

Wenn eine dieser Dateien kein gültiges JSON ist, wird sie mit den Standardwerten des Packs neu geschrieben, und deine alte Datei bleibt daneben als `<pack>.json.bak` erhalten; das Log sagt es.

Die `requires`-Liste jeder Definition kann dann mit einem `config:`-Eintrag eine Option nennen: `"requires": ["config:enableTestingContent"]` registriert diesen Inhalt nur, solange die Option true ist, genau wie ein fehlender Mod ihn überspringen ließe. Ein bloßer Name prüft die Datei jedes Packs, und jedes Pack, das ihn definiert, muss zustimmen; `"config:PackA:enableTestingContent"` nennt ein bestimmtes Pack. Eine Option, die kein Pack definiert, gilt als false und wird einmal im Log vermerkt.

Eine Option, die etwas steuert, womit eine Welt gemacht wurde, merkt sich diese Welt, und bei jedem Speichern der Welt wird das neu festgehalten. Ändere sie und öffne die Welt wieder, und wenn die Änderung Inhalte der Welt unregistriert zurücklässt, wird die Welt vorher gesichert, in den eigenen `backups`-Ordner des Spiels, genau wie es der Bildschirm Welt bearbeiten tut; schlägt diese Sicherung fehl, wird die Welt nicht geöffnet. Der erste Spieler in der Oberwelt erfährt, welche Optionen sich geändert haben, und, wenn eine Kopie gemacht wurde, auch das.

Ein `file:`-Eintrag hängt daran, dass eine Datei oder ein Ordner im Spielordner existiert, um Inhalt an etwas außerhalb von RDPLs eigenen Packs zu koppeln, etwa an das Ressourcenpaket eines anderen Mods: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registriert den Inhalt nur, solange genau diese Datei installiert ist. Der Pfad ist relativ zum Spielordner, immer mit Schrägstrichen, und darf kein `..` enthalten.

### Definitionen vererben

*wie definitionen funktionieren*

Eine Block- oder Item-Definition kann mit `"inherits"` von einer anderen derselben Art ausgehen, indem sie den Registry-Namen irgendeiner Variante nennt, und dann überschreiben, was abweicht:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

Das Kind kopiert jeden Wert aus der Datei des Elternteils und aus der genannten Variante, die Dateireihenfolge spielt nie eine Rolle, Ketten werden vom Elternteil abwärts aufgelöst, und ein Kreis oder ein fehlender Elternteil landet im Log und lässt das Kind so, wie es geschrieben steht. Felder, die das Kind schreibt, ersetzen den geerbten Wert; verschachtelte Varianteneigenschaften überschreiben einzeln, Listen wie `requires` dagegen komplett, schreib also die ganze Liste, die du haben willst. Blöcke erben nur von Blöcken und Items nur von Items.

Auch eine Dimensions- oder Biomdatei kann erben. Sie nennt eine andere Datei derselben Art als `namespace:pfad`, oder nur als Pfad für eine Datei im eigenen Namespace. Dimensionen erben nur von Dimensionen und Biome nur von Biomen:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

Das Kind behält alles, was die Datei des Elternteils schreibt, und überschreibt nur, was es selbst schreibt. Ein einzelner Wert oder eine Liste ersetzt den geerbten ganz, während ein Objekt auf oberster Ebene, etwa `sky`, `terrain` oder `weather`, eine Ebene tiefer zusammengeführt wird: Die Schlüssel des Kindes gewinnen, die es weglässt, bleiben vom Elternteil, und alles, was tiefer verschachtelt ist, wird ganz ersetzt. `requires` wird wie jede andere Liste geerbt, ein Kind einer abgeschalteten Vorlage schreibt also `"requires": []`. Ketten, Zirkel und ein fehlendes Elternteil werden wie bei Blöcken behandelt, und das Elternteil ist die Kopie dieser Datei aus dem Pack, das den Dateinamen gewinnt. Eine Vanilla-Dimension oder ein Vanilla-Biom ohne Datei von dir kann kein Elternteil sein; ein Biom übernimmt Vanilla-Einstellungen stattdessen über `baseBiome`.

### Block- und Item-Vorlagen

*wie definitionen funktionieren*

Ein Elternteil kann eine reine Vorlage sein, die nie ins Spiel kommt, denn die Vererbung liest die Definitionsdateien selbst und nicht das, was registriert wurde. Häng die Vorlage an eine versteckte Option, die fest auf `false` steht, und sie registriert nichts, während ihre Werte vererbbar bleiben:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

Die Vorlage registriert sich nie, während `jacks_ore` mit Material, Sound, Werkzeug, Tab, Erfahrungsdrops und Widerstand der Vorlage registriert wird und nur die Härte überschreibt. Das Kind muss sein eigenes `requires` schreiben, hier auf eine leere Liste gesetzt, weil es sonst das des Elternteils erbt und mit ihm verschwinden würde.

Ein Dimensions- oder Biom-Elternteil kann ebenso eine Vorlage sein, gesperrt hinter derselben Option, die fest auf `false` steht.

## Was du überschreiben kannst

*wie packs funktionieren*

- **Alles im assets-Ordner eines Mods**: Texturen, Modelle, Blockstates, Sprachdateien, Sounds, Schriftarten, Splash-Texte, Handbücher, Anleitungen
- **Fortschritte, Beutetabellen, Tags und Funktionen**, serverseitig, sie funktionieren also auch auf dedizierten Servern
- **Rezepte**: das Rezept eines Mods ersetzen oder ein eigenes hinzufügen
- **Strukturvorlagen**: die `.nbt`-Dateien, die Mods für generierte Gebäude nutzen, unter `<namespace>/structures/`
- **Registry-Umbenennungen**: alte Welten am Leben halten, wenn ein Mod einen Block oder ein Item umbenennt
- **Rezept-Entfernungen**: ein Handwerksrezept nach Name, Namespace oder Ergebnis löschen
- **Rezept-Tausch**: ein Item durch ein anderes ersetzen, in jedem Handwerks- und Kochrezept, das es nutzt, siehe [Rezepttausch](04-crafting-loot-and-trade.md#rezepttausch)
- **Deaktivierte Blöcke und Items**: jeden Block und jedes Item aus dem Spiel nehmen, siehe [Deaktivierte Blöcke und Items](04-crafting-loot-and-trade.md#deaktivierte-blöcke-und-items)
- **Beute-Injektionen**: einen Pool zu einer Beutetabelle hinzufügen, statt sie komplett zu ersetzen
- **Beute-Entfernungen**: einen Eintrag oder ein Item aus einer Beutetabelle nehmen oder sie leeren, ohne die Tabelle zu ersetzen
- **Blockdrops**: dem Drop eines beliebigen Blocks beim Abbau etwas hinzufügen oder ihn ersetzen, Erfahrung eingeschlossen
- **Spielerbeute**: beim Tod eines Spielers eine Beutetabelle auswürfeln, zusätzlich zu dem, was er dabeihatte, oder an dessen Stelle
- **Seelengebundene Gegenstände**: markierte Gegenstände bleiben über Tod und Wiederbelebung erhalten
- **Eigenschaften vorhandener Blöcke, Items und Tränke**: Härte, Licht, Stapelgrößen, Essbarkeit für alles, die Effekte eines Tranks, siehe [Eigenschaften überschreiben](03-blocks-and-items-2.md#eigenschaften-überschreiben)
- **Vorhandene Mobs**: Attribute, Aufgaben, Gehirne, Sounds, Flags und Spawns eines Mobs, den das Spiel oder ein Mod bereits hat, siehe [Einen vorhandenen Mob ändern](05-creatures-and-hazards.md#einen-vorhandenen-mob-ändern)
- **Ofenrezepte, Brenndauern, Kreativtabs und Sound-Events**

Was ein Block fallen lässt, ist auf dieser Version seine Beutetabelle: Um zu ändern, was Stein fallen lässt, liefere `data/minecraft/loot_tables/blocks/stone.json`, und um etwas hinzuzufügen, ohne sie zu ersetzen, eine Beute-Injektion oder eine Regel unter [Blockdrops](04-crafting-loot-and-trade.md#blockdrops), die auch Erfahrung geben kann.

RDPL eignet sich gut dafür, ein oder zwei Rezepte zu ersetzen, und Rezepte für eigenen Inhalt gehören mit in dasselbe Pack. Für volle Rezeptkontrolle über ein ganzes Modpack sind KubeJS und CraftTweaker die besseren Werkzeuge, und eine Datei hier ersetzt das Original weiterhin vollständig, um also eine einzelne Zutat zu ändern oder einen einzelnen Beuteeintrag zu streichen, nimm die beiden.

## Packs nur auf dem Server

*wie packs funktionieren*

Ein Pack kann allein auf dem Server liegen, mit Spielern auf reinen Vanilla-Clients, unter einer Bedingung: **nichts darin darf irgendetwas registrieren**. Der Mod akzeptiert jede Gegenstelle; das Pack entscheidet. Ein Vanilla-Client spielt mit den Registries, die er mitgebracht hat; ein Pack, das sie erweitert, muss also auf beide Seiten.

| Server allein genügt                                                                                                                                                                                                                                                                             | Pack muss auch auf den Client                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (seine reinen Asset-Generatoren und jene, die damit `items`, `blocks` oder `entities` schreiben, brauchen auch den Client), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                            |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                        | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                              |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                                       | `entities`, `villagers`, `portalframes`, `curioslots`                                                                             |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                                 | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (Client-Ordner: ohne Client weglassen) |
| die ganze Steuerungsebene, Einstellungen und Vorgenerierung                                                                                                                                                                                                                                      |                                                                                                                                   |

Die rechte Spalte ist eine harte Grenze: Blöcke, Items, Entity-Typen, Sounds und Trankeffekte, die ein Vanilla-Client nicht hat, lassen sich ihm nicht beschreiben, und das eigene Portal einer Dimension ist einer der Blöcke des Packs; Expositionen werden nur zusammen mit diesen Inhalten geladen. Die linke Spalte funktioniert, weil alles darin entweder vollständig serverseitig läuft, den Client als Datenpaket-Einträge erreicht, die Vanilla ohnehin liest (Biome, Höhlenregionen, Dimensionstypen), oder ihn über Netzwerkpakete erreicht, die Vanilla ohnehin spricht (vom Server gefülltes Ergebnisfeld der Werkbank, gewöhnliche Fortschrittspakete, Statusmeldungen bei abgelehnten Toren, ein Vorgenerierungs-Halt aus Vanilla-Paketen für Spielmodus, Titel und Teleport).

Bleibt auf dem Server und wird nur vom eigenen Client des Mods gezeichnet: das `background` einer Bossleiste, `heartColors` in einer Herz-Datei, `tooExpensive` in einer Amboss-Datei, `enchantCosts` und `lapisCosts` in einer Verzauberungs-Datei, die Namen von Affixen und Edelsteinsockeln, der Tooltip seelengebundener Gegenstände, der `tooltip` einer Rezeptsperre, `hideInViewer`, `hide` und `tooltip` einer Herstellungsregel, das `rarity` einer Überschreibung, die `sky`-Schlüssel einer Dimension außer den einmal beim Laden der Welt gesetzten, deren `ambience` sowie das Wetter `rain` und `wind`, und jede `sky`- und `ambience`-Änderung, die eine Umgebung vornimmt, Jahreszeit-Farbtöne eingeschlossen. Steht `vanillaClients` auf `true`, wird jeder dieser Werte, den ein Pack setzt, im Log genannt, und der Rest seiner Datei gilt weiter. Der Tooltip seelengebundener Gegenstände wird nicht protokolliert, da jede seelengebundene Datei einen hat.

Einrichtung:

1. Setze `vanillaClients` in der Config auf `true` (Kategorie `content`, braucht einen Neustart). Das erzwingt die rechte Spalte: Diese Ordner werden beim Laden übersprungen, jede übersprungene Datei steht namentlich im Log, aus einer durchgerutschten Blockdatei wird eine Logzeile statt einer abgelehnten Verbindung.
2. Halte Definitionen trotzdem aus den rechten Ordnern heraus; übersprungene Dateien sind totes Gewicht. Wo das Pack Items nennt (das `hold` eines Tors, `killedDrops`, Rezeptergebnisse, Handel), nenne nur Items, die Vanilla oder die anderen beidseitigen Mods des Servers mitbringen. Ein Biom, das die eigenen Bodenblöcke des Packs nennt, behält den Boden des Basisbioms, und eine Dimension, die sich über ihr eigenes Portal öffnet, braucht diesen Portalblock; schicke Spieler per Befehl dorthin.
3. Entity-Varianten sind auf dieser Version eigene Entity-Typen und gehören damit in die rechte Spalte: Steht `vanillaClients` auf `true`, werden sie übersprungen, ihre Spawns mit ihnen, und das Log nennt sie.
4. Auf dem Server installieren wie üblich, mit Blast Plaster, das der Mod voraussetzt und das ebenfalls nichts registriert. Auf Spielerrechnern landet nichts; `/rdpl` existiert dort nicht.
5. Mit einem einzigen sauberen Vanilla-Client derselben Version testen. Fehler sind laut: Die Verbindung wird an der Tür abgelehnt, nicht später still kaputt.
6. Drei akzeptierte kosmetische Lücken: Server-Rezepte lassen sich craften, erscheinen aber nicht im Rezeptbuch; der Halt, während Land gemacht wird, ist ein schlichter Zuschauer-Halt mit dem Fortschritt in der Aktionsleiste, ohne den Nebel und das Logo, die der eigene Client des Mods zeichnet; und der Dialog eines Dorfbewohners kommt als Chatzeilen an, wobei jede Antwort als nummerierte Zeile zum Anklicken erscheint, die `/rdplserver talk <number>` ausführt.

## Registry-Umbenennungen

*wie packs funktionieren*

`<namespace>/registry_remap/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Wenn ein Mod einen seiner Blöcke oder Items umbenennt, verlieren Welten, die vor der Umbenennung gespeichert wurden, sie. Leg hier eine Datei ab, die den alten Namen auf den neuen abbildet:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Schlüssel  | Pflicht | Wert                                  | Standard | Was er macht                                                                                                                                                                                                                                                                                                                            |
| ---------- | ------- | ------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | ja      | Registry-Name                         | keiner   | Die Registry, zu der die Namen gehören. Die 1.12.2-Namen `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` und `minecraft:villagerprofessions` werden als die entsprechenden modernen Registries gelesen |
| `mapping`  | ja      | Objekt aus altem Namen zu neuem Namen | keiner   | Jeder alte Name und der Name, den er jetzt trägt                                                                                                                                                                                                                                                                                        |

Die Registry ist die, zu der der Eintrag gehört, benannt, wie das Spiel sie benennt: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` und so weiter. Umbenennungen verketten sich: Bildest du A auf B ab und später B auf C, geht A direkt auf C.

## Mod-API

*wie packs funktionieren*

Ein Mod kann RDPL-Inhalte in seinem eigenen Jar mitbringen und braucht dafür kein eigenes Pack. Leg einen Ordner namens `rdploader` in die Wurzel des Jars und bau ihn genau wie ein Pack auf:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

Was ein Mod mitbringt, ist eine Vorgabe, keine Überschreibung. Es lädt unter jedem Pack im Pack-Ordner, alles von einem Pack-Autor gewinnt also dagegen, und ein Mod darf nur Dateien unter einem Namespace liefern, den er in seiner eigenen Mods-Datei nennt. Dateien unter jedem anderen Namespace werden mit einer Warnung übergangen, ebenso ein verschachtelter `rdploader`-Ordner innerhalb eines Namespace, damit kein Mod stillschweigend die Inhalte eines anderen Mods oder eines Pack-Autors umschreibt.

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

## Packs für 1.12.2

*wie packs funktionieren*

Ein Pack, das für die 1.12.2-Linie gemacht wurde, lädt so, wie es ist. Der Loader erkennt eines an seinem `pack.mcmeta`-Format, an Definitionsordnern unter `assets/` ohne ein `data/` daneben oder an einer `.lang`-Datei, und trägt es nach vorn. Ein Zip wird einmal umgewandelt, und zwar in sich selbst: Jede Datei, die diese Version anders liest, landet mit allem Folgenden bereits erledigt im Ordner `versions/1.20.1/` des Zips (1.21.1: `versions/1.21.1/`), und die 1.12.2-Dateien in der Wurzel bleiben, wie sie waren. So lädt dasselbe Zip weiterhin unter 1.12.2, wie unter [ein Zip für jede Version](01-getting-started.md#packs-organisieren) beschrieben. Die Portierung kennzeichnet den Ordner, den sie schreibt, mit einer Datei `port.stamp`, die die Version von RDPL enthält. Ein Zip, das den Ordner dieser Version schon hat, wird darüber gelesen; nennt dessen `port.stamp` eine andere Version von RDPL, schreibt die Portierung den Ordner neu, ersetzt jede Datei darin und nennt jede im Log, und ein Ordner ohne `port.stamp`, etwa einer, den der Autor des Packs geschrieben hat, wird nie ein zweites Mal umgewandelt. Die 1.12.2-Dateien in der Wurzel, die die Portierung ersetzt hat, etwa Definitionen unter `assets/`, `.lang`-Dateien, 1.12.2-Blockstates und -Modelle sowie Texturen unter `textures/blocks/` und `textures/items/`, liest diese Version nicht; nur Dateien in der Wurzel, die die Portierung unverändert durchreicht, etwa Sounds, werden weiter gelesen. Das Zip wird zuerst in eine temporäre Datei geschrieben und ersetzt das Original erst, wenn es vollständig ist. Lose Dateien unter `rdploader/assets` werden nicht umgeschrieben; sie werden bei jedem Scannen des Ordners durch dieselbe Portierung gelesen. Die Dateien, die ein Generator für ein solches Pack baut, werden wie die eigenen Dateien des Packs umgewandelt; eine, die auf dieser Version keine Form hat, etwa eine Ore-Dictionary-Datei, wird mit einer Warnung verworfen.

- Definitionsordner wandern von `assets/<namespace>/` nach `data/<namespace>/`, und die Vanilla-Datenordner mit ihnen: Rezepte, Beutetabellen, Beute-Injektionen, Fortschritte, Funktionen und Strukturen.
- `textures/blocks/` und `textures/items/` werden als `textures/block/` und `textures/item/` ausgeliefert, in Modellen, in Pixelkarten und in den Dateien selbst. Ein Item-Modell unter `models/item/<datei>/<variante>.json` wird als `models/item/<variante>.json` ausgeliefert.
- Jede ID mit Metadaten, `minecraft:wool:14` oder `minecraft:dye:4`, läuft durch die Data-Fixer des Spiels selbst, denselben Code, der eine 1.12.2-Welt aktualisiert, und kommt als der Block oder das Item heraus, zu dem sie wurde: `minecraft:red_wool`, `minecraft:lapis_lazuli`. Ein Blockzustand, der das Flattening als Eigenschaft überlebt hat, `minecraft:log:1` zu `minecraft:oak_log` mit `axis=y`, kommt als `properties`-Objekt heraus. Die eigenen IDs des Packs lösen sich über seine eigenen Definitionen auf: `mypack:materials:5` wird zur Variante, deren `meta` 5 war, und `mypack:ruby_ore` zur ersten Variante der Datei, da hier jede Variante ein eigener Block ist. Entity- und Biomnamen werden genauso repariert, und Dimensionsnummern werden zu IDs.
- `variants` behalten ihre Schlüssel; `meta` fällt weg und `oreDict` wird zu `tags`, über die Abbildung des Ore Dictionary auf die Konventions-Tags. Eine `oredict/*.json`-Datei wird zu einer Item-Tag-Datei pro Namen, den sie ergänzt oder aus dem sie entfernt: Eine Entfernung `-name` landet in der `remove`-Liste des Tags, und das Entfernen von `*` ersetzt den Tag. Ein bloßes `creativeTab` bekommt den Namespace des Packs, und ein Vanilla-Tab-Label aus 1.12.2 wie `misc` wird zum nächstliegenden Vanilla-Tab.
- Eine `.lang`-Datei wird als das `.json` ausgeliefert, das das Spiel liest, mit `tile.mypack:datei.variante.name` als `block.mypack.variante`, `item.` ebenso, `itemGroup.x` als `itemGroup.mypack.x`, `fluid.x` als beide Fluid-Schlüssel, und alles andere wie geschrieben.
- Eine `.lang`-Datei in einem Ordner `langgates/<name>/` wird genauso ausgeliefert, ein für 1.12.2 geschriebener Bedingungsordner braucht also keine Änderung.
- Ein 1.12.2-Blockstate wird gar nicht ausgeliefert. Stattdessen werden seine Texturen gelesen und unter den Namen ausgeliefert, nach denen der Generator sucht, `textures/block/<variante>.png` mit `_top` und `_bottom`, wo der Blockstate `end`, `top` oder `bottom` hatte, sodass Blockstate und Modelle für jede Variante generiert werden, wie sie es für ein hier geschriebenes Pack würden.
- Rezepte verlieren ihr `data` und bekommen geglättete IDs, `forge:ore_shaped` wird zu `minecraft:crafting_shaped` mit `ore`-Zutaten als `tag`, Beutetabellen verlieren `set_data` auf dieselbe Weise, und das `item` mit `data` eines Fortschritts wird zu `items`. Der `background` eines Fortschritts wandert von `textures/blocks/` nach `textures/block/`.
- Auch das Forge-Vokabular der Rezepte aus 1.12.2 kommt mit: Ein Zutatentyp `forge:ore_dict` oder `minecraft:item` fällt weg, eine Zutat `minecraft:item_nbt` wird zu `forge:nbt` (1.21.1: `neoforge:components`), ihr NBT durch die Datenfixer geschickt, `minecraft:item_exists` wird zu `forge:item_exists` (1.21.1: jede Bedingung bekommt ihren `neoforge`-Namen, unter `neoforge:conditions`), ein Item ohne Namespace bekommt den des Rezepts, und `data` 32767 wird zu einer Liste aller Varianten. Eine `#CONSTANT` aus der `_constants.json` eines Mods kann nicht mitkommen, und das Log nennt sie. Wo eine Liste Items nennt, wird `name:*` zu jeder Variante, die das Item hatte, und ein einzelner Wert nimmt die erste; das betrifft die `outputs` von `recipe_removals` und die Entfernungen in `furnace`, die ebenfalls als Items übertragen werden. Ein `item` oder `with` einer Amboss-Arbeit, als `name:*` geschrieben, wird zu einer Liste aller Varianten, und jede davon passt.
- Beutetabellen, die seit 1.12.2 umbenannt wurden, werden überall umbenannt, wo ein Pack eine nennt: das Ziel einer `loot_injections`-Datei, das Ziel einer `loot_removals`-Datei und seine Item-IDs, die Tabelle in `player_loot` und ein `loot_table`-Eintrag (1.21.1: sein `value`), sodass `minecraft:entities/zombie_pigman` zu `minecraft:entities/zombified_piglin` wird. `killed_by_player` mit `inverse` wird zu einer `inverted`-Bedingung, `entity_properties` mit `on_fire` zu einem `flags`-Prädikat, und Namen in `set_attributes` wie `generic.maxHealth` werden zu `generic.max_health` (1.21.1: die Operation bekommt ihren neuen Namen, und der `name` des Modifikators wird zu seiner `id`).
- Ein Override eines 1.12.2-Blocks, den das Flattening aufgeteilt hat, etwa `overrides/minecraft/wool.json`, wird als Override jedes Blocks gelesen, der daraus wurde, also aller sechzehn Wollen, weil 1.12.2 jede Variante auf einmal änderte.
- Das `gameLoopFunction` einer Spielregel-Datei wird zum Funktions-Tag `#minecraft:tick`, geschrieben als `data/minecraft/tags/functions/tick.json`, da es die Spielregel nicht mehr gibt. Die eigenen Dimensionsnummern des Packs werden über seine `dimensions`-Dateien gelesen, sodass `"id": 7` in `dimensions/verdant.json` die 7 überall, wo das Pack sie nennt, zu `mypack:verdant` macht. Beide Seiten eines `villageBlocks`-Paars werden repariert, die Chance bleibt, und eine `registry_remap`-Datei darf die Pluralnamen `minecraft:blocks` und `minecraft:items` aus 1.12.2 behalten.
- Eine Weltvorlage, die in einer Dimension jede Struktur abschaltet, die es in 1.12.2 gab, schaltet dort auch die Strukturen ab, die es nur in dieser Version gibt: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` und `trail_ruins` in der Oberwelt und `nether_fossils` im Nether. Bleibt einer der 1.12.2-Namen an, bleiben sie unberührt. Die Schlüssel der Generatorsteuerung, `blockWorldGenerators` und seine Begleiter, werden mit einer Zeile im Log aus einer portierten Vorlage entfernt, da hier nichts sie liest. Die Blocknamen in den Schichten von `generatorOptions` einer flachen Vorlage werden genauso berichtigt, aus `minecraft:grass` wird also `minecraft:grass_block`.
- Funktionen werden Zeile für Zeile in die Befehlssyntax dieser Version umgeschrieben. IDs mit Datenwerten laufen durch dieselben Data Fixer, sodass `give @p minecraft:wool 1 14` zu `give @p minecraft:red_wool 1` wird und `give @p mypack:materials 1 5` die Variante gibt, deren `meta` 5 war, und NBT von Items, Entities und Blöcken wird repariert wie in einer Welt (1.21.1: das NBT eines Items wird zu seinen Komponenten). `testforblock`, `testfor` und `scoreboard players test` werden zu `execute if`, `execute <entity> <x> <y> <z> [detect ...]` wird zu `execute as ... at @s [positioned ...] [if block ...] run`, `effect` bekommt `give` und `clear`, `blockdata`, `entitydata` und `replaceitem` werden zu `data merge` und `item replace`, und `scoreboard teams` und `scoreboard players tag` werden zu `team` und `tag`. Selektoren tauschen `score_X_min` und `score_X` gegen `scores`, `r` und `rm` gegen `distance`, `l` und `lm` gegen `level`, `m` gegen `gamemode`, `c` gegen `limit` und `sort` sowie `rx` und `ry` gegen `x_rotation` und `y_rotation`. Verzauberungs- und Effektnummern, Partikel- und Soundnamen, Spielmodus- und Schwierigkeitsnummern, die Dauer von `weather` in Sekunden und ein relatives `tp` einer anderen Entity werden ebenfalls übertragen. Eine Zeile, die die Portierung nicht übertragen kann, wird zu einem Kommentar (ein `# ` vor der Zeile), und das Log nennt Datei, Zeile und Grund; die Funktion lädt weiterhin, nur ohne diese Zeile, bis sie von Hand wiederhergestellt ist. `block_drops` wird übernommen, wie es ist, sein `meta` im Blocknamen oder in `properties` aufgelöst.
- Der Boden einer flachen 1.12.2-Welt lag bei y 0, und diese Version legt eine flache Welt von ihrem unteren Rand bei y -64 an, also verschiebt die Portierung die Höhen mit. Ist das `worldType` einer Weltvorlage `flat` oder `superflat`, rücken ihr `worldSpawn` und `resetSendsTo` um 64 nach unten (auf ihre `worldMinHeight`, wenn sie eine nennt), ebenso die Höhen von `spawn`, `standIn` `at` und `spawnBox` eines Teams und das `opens.lobby` einer Wertungsdatei, wenn jede Weltvorlage des Packs flach ist. Eine Pack-Dimension mit `flat`-Terrain verschiebt ihr `groundLevel` und jede Position, die diese Dimension nennt, auf dieselbe Weise (um ihre `minHeight`, wenn sie eine hat). Funktionen sagen nicht, wo sie laufen, also rückt bei flacher Oberwelt jedes absolute y in den Funktionen des Packs um 64 nach unten, das `y` eines Selektors eingeschlossen, und das Log sagt es einmal; Höhen mit `~` und `^` bleiben unberührt. Eine Welt mit normalem Terrain behält jede Koordinate, da ihre Oberfläche auf Meereshöhe bleibt.
- Ein abgeleitetes Item nennt Felder und Methoden auf dieser Version mit Mojang-Namen, also wird `toolMaterial` zu `tier`, `efficiency` zu `speed`, `hasEffect` zu `isFoil` und `getItemStackDisplayName` zu `getName`. Siehe [Abgeleitete Items](03-blocks-and-items-1.md#abgeleitete-items).
- `soulbound`-Dateien: `items` nimmt auf dieser Version die nackte ID, weil die Formen `:meta` und `:*` nur auf 1.12.2 existieren. Der Schlüssel `nbt` liest den eigenen Root-Tag des Stapels, auf 1.21 und höher also dessen Custom Data.

Das Log trägt eine Zusammenfassung je portiertem Pack und eine Zeile für jede Datei, die verschoben, weggelassen oder nicht getragen wurde, und jeden Schlüssel, den diese Version nicht mehr liest, nennt weiterhin der Parser, der auf ihn trifft. Die Portierung ist ein bester Versuch, kein fertiges Pack: Lies diese Zeilen und stelle von Hand fertig, was sie nennen, zuerst jede Befehlszeile, die sie in einen Kommentar verwandelt hat, und jede Textur, für die sie keinen Namen finden konnte. Mach diese Korrekturen in der Wurzel des Packs oder in einem eigenen Zip, nie im `versions/`-Ordner, den die Portierung geschrieben hat: Eine andere Version von RDPL schreibt diesen Ordner neu.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](01-getting-started.md) · [Weiter →](03-blocks-and-items-1.md)
