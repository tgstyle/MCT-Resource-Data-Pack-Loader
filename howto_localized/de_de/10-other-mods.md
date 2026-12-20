[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-2.md) · [Weiter →](11-reference.md)

# Andere Mods

## Universal Tweaks

*andere mods*

Universal Tweaks überschneidet sich mit mehreren Vanilla-Tweaks dieses Mods. Wo das passiert, tritt dieser Mod zurück (jedes Mal im Log vermerkt, mit dem, was übersprungen wurde), statt dass zwei Mods dieselbe Methode bearbeiten.

| Was sich überschneidet      | Wann dieser Mod zurücktritt               |
| --------------------------- | ----------------------------------------- |
| `promptLeafDecay`           | Universal Tweaks hat `Fast Leaf Decay` an |
| `lenientPaths`              | Universal Tweaks hat `Lenient Paths` an   |
| `cactusMaxHeight`           | Universal Tweaks ist installiert          |
| `caneMaxHeight`             | Universal Tweaks ist installiert          |
| Rückweg durchs Netherportal | Universal Tweaks ist installiert          |

Die ersten beiden lesen die eigenen Schalter von Universal Tweaks aus `config/Universal Tweaks - Tweaks.cfg`, einen dort abzuschalten gibt diese Aufgabe also hierher zurück. Das Höhenpaar hat keinen solchen Schalter zum Auslesen, nur `Cactus Size` und `Sugar Cane Size`, dieser Mod tritt also zurück, sobald Universal Tweaks überhaupt da ist, und du setzt die Höhe dort.

**Rückweg durchs Netherportal:** Dieser Mod merkt sich, wo du den Nether betreten hast, und setzt dich dorthin zurück, statt Vanillas Suche nach dem nächstgelegenen Portal zu überlassen. Universal Tweaks hat dafür eine eigene Behandlung, das hier wird also komplett übersprungen, wenn es installiert ist.

**Nichts davon berührt ein Pack.** Alles oben betrifft Minecrafts eigene Kakteen, Zuckerrohr, Blätter, Pfade und Portale. Blöcke, die dein Pack definiert, bringen ihr eigenes Verhalten mit, und Pack-Portale unter `portals/*.json` sind ein eigenes System, das Universal Tweaks nie zu sehen bekommt.

## Mo' Villages

*andere mods*

Mo' Villages ergänzt Dorf-Biome und tauscht Dorfmaterialien – beides können auch Packs setzen. Anders als bei den Universal-Tweaks-Überschneidungen behält hier das Pack das letzte Wort.

| Was sich überschneidet        | Was passiert                                                                                                                                                                                                |
| ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` für Dörfer | Mo' Villages setzt seinen eigenen Abstand aus `villageDistance`, nachdem dieser Mod schon gefragt hat. Hat ein Pack einen Abstand genannt, trägt dieser Mod seine Zahl wieder ein und sagt es einmal im Log |
| `villageBlocks`               | Mo' Villages tauscht Dorfmaterialien je Biom aus und erklärt den Tausch für endgültig. Die Zuordnung eines Packs greift danach, also gewinnt das Pack                                                       |
| `structureBiomes` für Dörfer  | Mo' Villages fügt seine Biome der spieleigenen Liste hinzu. Eine Positivliste im Pack entscheidet weiterhin, was übrig bleibt                                                                               |

Hier muss nichts eingeschaltet werden. Nennt ein Pack weder Abstand noch Blockzuordnung, darf Mo' Villages ungestört machen, was es will.

Zwei Dinge sind gut zu wissen, wenn beide installiert sind. Mo' Villages setzt auch `minTownSeparation`, was in 1.12 überhaupt nichts bewirkt: Das Feld wird einmal geschrieben und nie gelesen, weder vom Spiel noch von diesem Mod. Und die Blöcke eines Dorfes legt Mo' Villages je Biom fest, bevor `villageBlocks` läuft. Wer sowohl den ursprünglichen Block als auch den von Mo' Villages eingetauschten zuordnet, erwischt ein Dorf in jedem Fall, also `minecraft:cobblestone=...` und `minecraft:brick_block=...` zusammen.

## CoFH World

*andere mods*

Mods, die CoFH World voraussetzen, laden auch ohne ihn, die Voraussetzung wird automatisch entfernt – außer bei Mods, die seine API tatsächlich aufrufen und abstürzen würden.

Ihre eigene Generierung findet dann nicht statt, denn CoFH World ist das, was ihre `assets/<modid>/world/*.json` liest. Von einem Pack wird erwartet, dass es das abdeckt.

Andernfalls liest `readCofhWorldFiles` diese Dateien direkt aus den Mod-Jars und generiert sie über diesen Mod. Es ist standardmäßig `false`, und es tritt zurück, wenn das echte CoFH World installiert ist, das dann ganz normal generiert. Jeder CoFH-Generator und jede Verteilung, die überhaupt etwas hervorbringt, wird umgesetzt und auf die Formen und Verteilungen oben abgebildet. Die Formen sind die eigene Geometrie dieses Mods, ein See oder eine Spitze sieht also nicht identisch aus. Gewichtete Strukturlisten, Dreh- und Spiegeltabellen, Listen ignorierter Blöcke und die Verjüngung von Stalagmiten kommen alle mit. Die Verjüngung wird über die Form nachgebildet und nicht über die Formel, der Umriss einer Spitze ist also nah dran, aber nicht identisch.

Die Dateien in ein Pack zu übersetzen ist der unterstützte Weg und die einzige Möglichkeit, zu ändern, was sie generieren.

## Lost Cities

*andere mods*

Lost Cities ersetzt den Generator der Oberwelt durch einen eigenen, alles, was in den gewöhnlichen Generator eingebaut ist, würde auf seinen Welten also nicht mehr laufen. Kompatibilität, die nur bei installiertem Lost Cities geladen wird, trägt drei Dinge hinüber:

- `generatorOptions` formt das Land zwischen und unter den Städten. Lost Cities liest nur die Einstellungen für das Rauschen, Bodenhöhe, Wasserstand, Höhlen, Seen und die Strukturschalter kommen also aus seinen eigenen Profilen, und `seaLevel` tut auf seinen Welten nichts; die Zusammenfassung im Log sagt es. `terrainWorldTypes` begrenzt es wie jeden anderen Typ, unter dem Namen `lostcities`.
- Eine Void-Welt funktioniert, auch eine, die aus einer vollständig blockierten Biomliste entsteht. Städte und Land sind beide weg, und Plattform und Spawn verhalten sich wie überall.
- Der `stoneBlock` eines Pack-Bioms ersetzt den Stein darunter, auf jedem Landschaftstyp von Lost Cities: normal, schwebend, Weltraum und Kaverne.

Die Städte selbst sind nicht Sache dieses Mods. Wie groß und wie häufig sie sind, woraus die Gebäude bestehen, Boden- und Wasserhöhe, all das liegt in Lost Cities' eigenen Profildateien unter `config/lostcities`, und sein Gebäude-JSON läuft über seine eigene `assets`-Einstellung am selben Ort. Ein Pack, das eine Lost-Cities-Welt ausliefert, legt diese Dateien daneben, genauso wie es die Config jedes anderen Mods beilegt.

`worldType` auf `lostcities` macht jede neue Welt zu einer Lost-Cities-Welt, genauso wie es eine zu `biomesop` oder `realistic` macht. Ein erzwungener Typ verwirft die Einstellungen, die die Welt getragen hätte, die Welt landet also auf dem Standardprofil von Lost Cities, und welches das ist, benennt `defaultProfile` in `config/lostcities/general.cfg`. Umgekehrt nimmt ein Pack, das einen anderen Typ erzwingt, einem Spieler Lost Cities weg, der es gewählt hat, ein Pack, das diese Wahl offenlassen will, trägt `lostcities` also in `worldTypeExceptions` ein.

Alles andere lief nie durch den Generator und funktioniert wie überall: Pack-Worldgen, das Blockieren von Erzen und Biomen, Strukturabstände und ihre Spawner, flaches Grundgestein, Retrogen, Vorgenerierung, und seine zwei Truhen-Beutetabellen lassen sich überschreiben und ergänzen wie alle anderen.

## Blast Plaster Integration

*andere mods*

`<namespace>/blastplaster/*.json`

Der Dateiname ist deine Sache, gelesen wird nur der Ordner, und mehrere Dateien stapeln sich.

Blast Plaster (eine Abhängigkeit dieses Mods) behandelt, was nach einer Explosion passiert: Krater Block für Block heilen, baumbewusstes Fällen, Drop-Kontrolle. Allein liest es eine globale Config. Aus einem Pack gesteuert antwortet es **pro Dimension**, und das Pack liefert die Entscheidung mit, statt Spieler an die Config zu schicken. Das Fällen von Bäumen in Dörfern nutzt außerdem seine Baumgeometrie, weshalb ein Baum über einer neuen Straße ganz herunterkommt. Ohne Pack-Dateien verhält sich Blast Plaster genau so, als wäre es allein installiert.

Was oben in der Datei steht, gilt überall; ein `dimensions`-Block überschreibt es für eine Dimension anhand ihrer ID. Alles, was ein Pack nie nennt, behält das, was Blast Plasters eigene Config sagt, ein Pack setzt also die Handvoll, um die es ihm geht, und lässt den Rest in Ruhe.

Alle Schlüssel auf einmal. Eine echte Datei schreibt nur die, die sie braucht.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` ist der Hauptschalter: `HEAL` stellt den Krater mit der Zeit wieder her, `EJECT_DROPS` lässt das Loch stehen und wirft etwa ein Drittel der Blöcke ab (Vanilla-Verhalten), `VISUAL_TOSS` lässt das Loch stehen und wirft nichts ab. Von einem Pack gesteuert ist der Standard `EJECT_DROPS` (nicht Blast Plasters `HEAL`), eine unkonfigurierte Installation verhält sich also wie Vanilla.

| Schlüssel                                                                                                   | Wert                                 | Was er macht                                                                                                                                                                                                                                                                                                            |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Was nach dem Knall geschieht                                                                                                                                                                                                                                                                                            |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true oder false                      | `true`: Diese Explosionen werden überhaupt behandelt. `false`: Sie werden dem eigenen Knall des Spiels überlassen                                                                                                                                                                                                       |
| `processPlayerIgnitedTNT`                                                                                   | true oder false                      | `true`: Von Spielern gezündetes TNT wird mitbehandelt. `false`: Es wird dem eigenen Knall des Spiels überlassen                                                                                                                                                                                                         |
| `customEntitiesToHeal`                                                                                      | Liste von Entity-Namen               | Explosionen aus anderen Mods, benannt als `modid:entity`                                                                                                                                                                                                                                                                |
| `healFullTrees`                                                                                             | true oder false                      | `true`: Ein angeschnittener Baum wird ganz mitgenommen oder ganz wiederhergestellt, statt durchtrennt zu werden. `false`: Ein angeschnittener Baum wird durchtrennt                                                                                                                                                     |
| `maxTreeSize`                                                                                               | Zahl                                 | Wie viele Blöcke ein Baum höchstens für sich beanspruchen darf, bevor er in Ruhe gelassen wird                                                                                                                                                                                                                          |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | Zahlen                               | Wie lange es dauert, bis geflickt wird, und wie ungleichmäßig das geschieht                                                                                                                                                                                                                                             |
| `overrideBlocks`                                                                                            | true oder false                      | `true`: Das Flicken überschreibt, was inzwischen ins Loch gebaut wurde. `false`: Das Flicken lässt stehen, was inzwischen ins Loch gebaut wurde                                                                                                                                                                         |
| `enableFakeTossedBlocks`                                                                                    | true oder false                      | `true`: Der Schutt fliegt aus der Explosion. `false`: Es fliegt kein Schutt aus ihr                                                                                                                                                                                                                                     |
| `enableExplosionFlash`                                                                                      | true oder false                      | `true`: Der helle Blitz im Moment der Explosion. `false`: Es gibt keinen Blitz                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | Zahlen                               | Wie lange der Blitz dauert, wie hell er brennt, wie viele Partikel er wirft und wie oft er pulst                                                                                                                                                                                                                        |
| `enableExplosionSmoke`                                                                                      | true oder false                      | `true`: Die Rauchsäule danach. `false`: Es gibt keinen Rauch                                                                                                                                                                                                                                                            |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | Zahlen                               | Wie lange der Rauch bleibt und wie dicht er steht                                                                                                                                                                                                                                                                       |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true oder false                      | `playerTNTAlwaysDrops` `true`: Das eigene TNT eines Spielers lässt immer echte Items fallen und entfernt die Blöcke, egal welcher Explosionsmodus gilt. `false`: Es folgt dem Modus. `playerTNTDropFullBlocks` `true`: Diese Drops sind die ganzen Blöcke, wie bei Behutsamkeit. `false`: die normalen Drops der Blöcke |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true oder false                      | `enableDropSuppression` `true`: in den Modi zum Heilen und Werfen entsteht aus einer Explosion kein loses Item wie Samen, Stöcke oder Ranken. `false`: Sie können entstehen. `dtSpecialDrops` `true`: Blöcke von Dynamic Trees droppen den einfachen Stamm und Stöcke. `false`: die vollen Dynamic-Trees-Items          |
| `preventMobDrops`                                                                                           | true oder false                      | `true`: Von einer Explosion getötete Mobs lassen nichts fallen. `false`: Sie lassen wie in Vanilla noch etwas fallen                                                                                                                                                                                                    |
| `blockConversions`                                                                                          | Liste von Regeln                     | Worin ein gesprengter Block verwandelt wird, statt unverändert zurückzukehren, sodass ein Bauwerk pro Explosion eine Stufe verfällt                                                                                                                                                                                     |

`blockConversions` bestimmt, worin ein gesprengter Block verwandelt wird, statt unverändert zurückzukehren. Eine Regel lautet `<source>=<result>[@chance]`: die Quelle ist eine Block-ID, eine Block-ID mit Meta (`minecraft:log:1`) oder ein Ore-Dictionary-Name mit vorangestelltem `#`; das Ergebnis ist eine Block-ID, eine Block-ID mit Meta oder `nothing`, damit die Stelle leer bleibt; die Chance reicht von 0.0 bis 1.0 und ist standardmäßig 1.0. Die erste passende Regel gewinnt, spezifische Regeln gehören also über die allgemeinen, und ein Block, der bereits das Ergebnis einer Regel ist, wird nie erneut umgewandelt — eine Mauer gibt pro Explosion eine Stufe nach, statt ganz zu verschwinden.

**Vollständig Vanilla-Optik:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` und `playerTNTAlwaysDrops` alle aus. Jeder Schlüssel ist pro Dimension setzbar.

**Vanilla-Clients** merken nichts Ungewöhnliches. Der Blitz ist das einzige Feature, das einen Block setzt; mit `vanillaClients` auf `true` wird er darum erzwungen abgeschaltet, der Rest sind Partikel und Gegenstände, die ein blanker Client versteht.

Keine Pack-Schlüssel: Blast Plasters Debug-Log und seine Holz-zu-Laub-Paarung (die Baumerkennung muss eine Antwort für das ganze Spiel sein). Beides bleibt in Blast Plasters eigener Config.

## Tinkers' Construct-Materialien

*andere mods*

`<namespace>/tinker_materials/*.json`

Die Datei heißt, wie du willst; nur der Ordner wird gelesen, und mehrere Dateien addieren sich. Eine Datei fügt Materialien zu Tinkers' Construct hinzu, oder zu dessen Antique-Version, und wird beim Start gelesen, bevor Tinkers fertig geladen ist, damit die Gussteile und die Schmelzofenrezepte, die Tinkers aus der Flüssigkeit eines Materials baut, es einschließen. Dateien mit einem `requires`, das nicht erfüllt ist, werden übersprungen.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

Oberste Schlüssel:

| Schlüssel         | Bedeutung                                                                                                                                                        |
| ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | Mod-IDs, die geladen sein müssen, wie in jeder Inhaltsdatei                                                                                                      |
| `removeMaterials` | Material-IDs, die aus Tinkers entfernt werden. Läuft als Erstes in der Datei, daher kann eine Datei ein Material entfernen und eines mit derselben ID hinzufügen |
| `materials`       | Neue Materialien, unten. Eine ID, die schon existiert, wird mit einem Fehler übersprungen; dafür `edits` nutzen                                                  |
| `edits`           | Änderungen an schon vorhandenen Materialien, unten. Läuft nach `materials`                                                                                       |

Schlüssel eines `materials`-Eintrags:

| Schlüssel     | Bedeutung                                                                                                                                                                                    |
| ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`          | Klein geschrieben, ohne Leerzeichen. Pflicht                                                                                                                                                 |
| `color`       | Farbe als `#RRGGBB`. Standard weiß                                                                                                                                                           |
| `displayName` | Name, der im Spiel angezeigt wird. Ohne ihn sucht Tinkers `material.<id>.name` in einer Sprachdatei                                                                                          |
| `craftable`   | `true` lässt das Material im Teilebauer aus seinen Items herstellen. Standard `false`                                                                                                        |
| `fluid`       | Name einer registrierten Flüssigkeit; das Material wird gießbar. Eine unbekannte Flüssigkeit überspringt das Material                                                                        |
| `ore`         | Ore-Dictionary-Name des Barrens; zugleich das Vertreter-Item                                                                                                                                 |
| `repair`      | Liste von Reparatur-Items. Jedes hat `ore` oder `item` (mit optionalem `meta`), `needed` (verbrauchte Items, Standard 1) und `matched` (Barren mit Reparaturwert, die es ergibt, Standard 1) |
| `shard`       | `{"item": "mod:name", "meta": 0}`, das Item, das als Scherbe zurückkommt (einen halben Barren wert)                                                                                          |
| `traits`      | IDs vorhandener Eigenschaften, die als Standardeigenschaften hinzukommen                                                                                                                     |
| Werteblöcke   | Unten aufgeführt                                                                                                                                                                             |

Werteblöcke werden in `materials` und in `edits` genutzt. In einer Änderung behält ein weggelassenes Feld den aktuellen Wert des Materials; bei einem neuen Material bekommt es den Standardwert.

| Schlüssel                | Felder (Standard)                                                                                                                                                                                                                              |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                                 |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                             |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                               |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                               |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                               |
| `projectile`             | `{}`; markiert das Material als nutzbar für Projektilköpfe. Ein Kopfwert fügt es von selbst hinzu                                                                                                                                              |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                              |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                             |
| `core`, `plates`, `trim` | Werte von Construct's Armory: `core` `durability` (1.0) und `defense` (0.0); `plates` `modifier` (1.0), `durability` (0.0), `toughness` (0.0); `trim` `durability` (0.0). Ohne geladenes Construct's Armory wird mit einem Fehler übersprungen |

Schlüssel eines `edits`-Eintrags:

| Schlüssel      | Bedeutung                                                                                                                   |
| -------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `id`           | Ein vorhandenes Material. Eine unbekannte ID überspringt den Eintrag. Pflicht                                               |
| Werteblöcke    | Ersetzen diesen Werteblock; weggelassene Felder bleiben, wie sie sind. Ein Wert, den das Material nicht hatte, wird ergänzt |
| `traits`       | IDs vorhandener Eigenschaften, die als Standardeigenschaften hinzukommen                                                    |
| `removeTraits` | Eigenschafts-IDs, die aus dem Material entfernt werden, aus jeder Werteliste                                                |

Edits laufen beim Start von RDPL. Construct's Armory fügt den Vanilla-Materialien in seiner eigenen Initialisierung seine Rüstungseigenschaften hinzu, daher hält das Entfernen einer davon womöglich nicht; die Rüstungswerte sind davon nicht betroffen.

RDPL fügt kein Schmelzrezept für den Barren hinzu; Tinkers baut das Gussrezept des Teils selbst aus der Flüssigkeit. Mit `vanillaClients` auf `true` wird hier nichts registriert, wie bei jedem anderen Inhalt, der dem Spiel etwas hinzufügt.

Protokollzeilen:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` und `Loaded N Tinkers material removal(s)`, sobald alle Dateien gelesen sind.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

Nicht berücksichtigt:

| Element                                              | Warum                                                                                                                                                  |
| ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Eine neue Eigenschaft definieren                     | Eine Tinkers-Eigenschaft ist Java-Code (eine Unterklasse von `ModifierTrait`), kann also keine Daten sein. Ein Material nutzt vorhandene Eigenschaften |
| Versteckte Materialien                               | Tinkers entfernt versteckte Materialien am Ende der Nachinitialisierung, außer eine Tinkers-Integration zeigt sie, und eine Integration ist Code       |
| Lokalisierungsfunktion                               | Eine Skriptfunktion; `displayName` deckt einen festen Namen ab                                                                                         |
| Eine Eigenschaft aus der gesamten Registry entfernen | Nur das Entfernen aus einem Material ist Daten                                                                                                         |

## Mekanism-Infusionstypen

*andere mods*

`<namespace>/infusion_types/*.json`

Die Datei heißt, wie du willst; nur der Ordner wird gelesen, und mehrere Dateien addieren sich. Eine Datei fügt Mekanism Infusionstypen hinzu, also die Arten von Infusion, die der Metallurgische Infuser annimmt, und kann Items zu einer Quelle davon machen. Typen werden beim Start registriert, bevor die Blocktexturen zusammengefügt werden, daher wird das Icon ohne weiteren Schritt aus dem Pack übernommen. Die Rezeptbrücken des Mods erreichen den neuen Typ danach über seinen Namen, wie `mekanism:metallurgic_infuser` über `infuse`.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Schlüssel  | Pflicht | Wert               | Standard | Was er bewirkt                                                                                                                                                                                                                                |
| ---------- | ------- | ------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | nein    | Liste von Text     | keiner   | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen                                                                                                                                                                   |
| `remove`   | nein    | Liste von Text     | keiner   | Namen vorhandener Infusionstypen, die entfernt werden, genau so geschrieben, wie Mekanism sie nennt. Läuft vor `types`, daher kann eine Datei einen Typ entfernen und einen mit demselben Namen hinzufügen                                    |
| `name`     | ja      | Text               | keiner   | Der Name des Typs. Ein Name, den Mekanism schon hat, wird protokolliert und übersprungen                                                                                                                                                      |
| `texture`  | ja      | Ressourcenpfad     | keiner   | Das Icon als Pfad unter `textures/`. `mypack:blocks/infuse/sapphire` ist `assets/mypack/textures/blocks/infuse/sapphire.png`, ein 16 mal 16 großes Bild. Nur der Client braucht es                                                            |
| `items`    | nein    | Liste von Objekten | keiner   | Items, die als diese Infusion zählen. Jedes hat ein `item`, geschrieben wie in anderen Pack-Ordnern, und eine `amount` von 1 oder mehr. Ein fehlerhaftes Item oder eine fehlerhafte Menge wird protokolliert und nur dieses Item übersprungen |

Der Name des Typs im Spiel ist der Lang-Schlüssel `infuse.<name>`, den die Lang-Datei des Packs setzt. Ein Server braucht die Datei ebenfalls, denn eine gespeicherte Maschine oder ein gespeichertes Item nennt ihren Typ, und Mekanism sucht diesen Namen beim Laden nach. Ein Fehler in einem Typ wird protokolliert und hält die anderen nicht auf. Ein Name in `remove`, den Mekanism nicht hat, wird als `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it` protokolliert, und ein fehlgeschlagenes Entfernen als `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

## Grab-Mods

*andere mods*

Keine Einrichtung nötig. `player_loot`-Items kommen zu den normalen Todesdrops, bevor ein Grab-Mod sie liest, und landen darum mit dem Inventar im Grab – funktioniert mit Gravestone, GraveStone Mod, Corail Tombstone und allem anderen, was mit der Dropliste des Todes arbeitet. Pro Eintrag umgeht `dropLoose` die Dropliste, sodass die Items für den Killer auf dem Boden liegen, statt ins Grab zu wandern. Schlüssel und der `dropLoose`-Vorbehalt: [Spielerbeute](04-crafting-loot-and-trade.md#spielerbeute).

## Rezept-Viewer-Dateien

*andere mods*

`<namespace>/viewer/*.json` (RDPL-Client)

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Eine Viewer-Datei gestaltet, was JEI zeigt, ohne das Spiel zu verändern: Sie fügt Beschreibungsseiten hinzu, blendet Gegenstände, Flüssigkeiten, Rezepte und ganze Kategorien aus, fügt Gegenstandsstapel hinzu, unterscheidet Varianten eines Gegenstands und benennt Katalysatoren. Ohne JEI tut sie nichts; Had Enough Items übernimmt JEI-Plugins, darum liest es die Dateien ebenfalls.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| Schlüssel          | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie in jeder Pack-Datei                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `info`             | Jeder Eintrag listet `items` und einen `text`. Der Text ist ein Sprachschlüssel, der beim Zeichnen der Seite aus dem `assets/<namespace>/lang` des Packs übersetzt wird. Ein Gegenstand als `#name` steht für jeden Gegenstand dieses Ore-Dictionary-Namens                                                                                                                                                                                                                                                                                              |
| `hide_recipes`     | Die Schlüssel einer Rezeptauswahl (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) blenden Handwerksrezepte anhand der ID aus; JEI führt die ID nur für Handwerksrezepte, andere Rezepte werden darum über ihre Kategorie ausgeblendet. `types` listet hier JEI-Kategorie-IDs wie `minecraft.fuel` und blendet jede davon mit ihren Rezepten aus. Eine ID, die kein geladenes Plugin registriert, wird geloggt, und die Kategorie wird wie vorher angezeigt                                                                      |
| `add_items`        | Gegenstandsstapel, die der Gegenstandsliste hinzugefügt werden, als Gegenstands-ID mit optionalem `{nbt}` geschrieben, etwa `minecraft:diamond_sword{tier:2}`. JEI zeigt je Gegenstand nur einen Eintrag, daher erscheint ein Stapel, der sich vom einfachen Gegenstand nur durch sein NBT unterscheidet, nur dann, wenn `subtypes` für seinen Gegenstand diese NBT-Schlüssel nennt. Ein unbekannter Gegenstand wird geloggt und übersprungen                                                                                                            |
| `hide_items`       | Gegenstände, die aus der Gegenstandsliste ausgeblendet werden. Namen werden so geschrieben wie in der `names` einer deaktivierten Datei, und `#name` nimmt einen Ore-Dictionary-Namen. Die Gegenstände bleiben im Spiel                                                                                                                                                                                                                                                                                                                                  |
| `hide_fluids`      | Flüssigkeiten, die aus JEI ausgeblendet werden, nach Flüssigkeitsname wie `lava`. Ein Name, der keine registrierte Flüssigkeit ist, wird geloggt und übersprungen                                                                                                                                                                                                                                                                                                                                                                                        |
| `subtypes`         | Ein Objekt von Gegenstands-ID auf eine Liste oberster NBT-Schlüssel. Stapel dieses Gegenstands, deren aufgelistete Werte sich unterscheiden, bekommen eigene Einträge und eigene Rezeptsuchen in JEI                                                                                                                                                                                                                                                                                                                                                     |
| `catalysts`        | Jeder Eintrag nennt eine JEI-`category`-ID und die `items`, die als Katalysatoren dieser Kategorie gezeigt werden. So zeigt die Rezeptseite der Kategorie sie, und eine Suche nach ihnen findet die Kategorie                                                                                                                                                                                                                                                                                                                                            |
| `remove_catalysts` | Jeder Eintrag nennt eine JEI-`category`-ID und die `items`, die von den Katalysatoren dieser Kategorie entfernt werden, gleichgültig welcher Mod sie hinzugefügt hat; die Kategorie bleibt. Namen werden so geschrieben wie in `hide_items`. Eine ID, die kein Plugin registriert, passt auf nichts                                                                                                                                                                                                                                                      |
| `hide_info`        | Gegenstände, geschrieben wie in `hide_items`. Jede Beschreibungsseite in JEIs Kategorie `jei.information`, die einen davon auflistet, wird ausgeblendet, gleichgültig welcher Mod sie hinzugefügt hat                                                                                                                                                                                                                                                                                                                                                    |
| `category_order`   | JEI-Kategorie-IDs. Die aufgelisteten Kategorien kommen zuerst in dieser Reihenfolge, die übrigen folgen in ihrer üblichen Reihenfolge. Dateien werden in der Ladereihenfolge gestapelt                                                                                                                                                                                                                                                                                                                                                                   |
| `add_fluids`       | Flüssigkeiten, die der JEI-Zutatenliste hinzugefügt werden, nach Flüssigkeitsname, je 1000 mB. Ein Name, der keine registrierte Flüssigkeit ist, wird geloggt und übersprungen                                                                                                                                                                                                                                                                                                                                                                           |
| `add_ingredients`  | Für andere Zutatenarten als Gegenstände und Flüssigkeiten. Jeder Eintrag hat einen `type`, das statische Feld eines `IIngredientType` eines Mods, geschrieben als `package.Klasse.FELD` (etwa `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), und `entries`, die eindeutigen JEI-IDs der Zutaten, mit einem abschließenden `*` für ein Präfix. Es holt registrierte Zutaten zurück, die ausgeblendet waren; Zutaten, die JEI nie registriert hat, kann es nicht erzeugen. Ein Typ oder Eintrag, der nicht gefunden wird, wird geloggt und übersprungen |
| `hide_ingredients` | Dieselben Einträge wie bei `add_ingredients`; die passenden Zutaten werden aus JEI ausgeblendet. Die Zutaten bleiben im Spiel. Es blendet auch Flüssigkeiten aus, mit dem Typ `mezz.jei.api.ingredients.VanillaTypes.FLUID` und der JEI-ID jeder Flüssigkeit, `fluid:` und ihrem Namen, etwa `fluid:lava`                                                                                                                                                                                                                                                |
| `groups`           | JEI hat keine Schnittstelle für Gegenstandsgruppen; eine Datei, die sie auflistet, wird einmal pro Neuladen geloggt, und die Gruppen werden nicht gezeigt                                                                                                                                                                                                                                                                                                                                                                                                |

Die Dateien werden von `/rdpl reload` erneut gelesen, weil JEI sich bei jedem Neuladen der Ressourcen selbst neu startet; F3+T tut dasselbe.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-2.md) · [Weiter →](11-reference.md)
