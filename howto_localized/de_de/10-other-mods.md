[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-2.md) · [Weiter →](11-reference.md)

# Andere Mods

## Blast Plaster Integration

*andere mods*

`<namespace>/blastplaster/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich.

Blast Plaster behandelt, was nach einer Explosion passiert: Krater Block für Block heilen, baumbewusstes Fällen, Drop-Kontrolle. Allein liest es eine globale Config. Aus einem Pack gesteuert antwortet es **pro Dimension**, und das Pack liefert die Entscheidung mit, statt Spieler an die Config zu schicken. Ohne Pack-Dateien oder ohne installiertes Blast Plaster bewirkt das hier nichts, und der Ordner wird mit einer Zeile im Log übersprungen.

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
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

`blockConversions` bestimmt, worin ein gesprengter Block verwandelt wird, statt unverändert zurückzukehren. Eine Regel lautet `<source>=<result>[@chance]`: die Quelle ist eine Block-ID oder ein Block-Tag mit vorangestelltem `#`; das Ergebnis ist eine Block-ID oder `nothing`, damit die Stelle leer bleibt; die Chance reicht von 0.0 bis 1.0 und ist standardmäßig 1.0. Die erste passende Regel gewinnt, spezifische Regeln gehören also über die allgemeinen, und ein Block, der bereits das Ergebnis einer Regel ist, wird nie erneut umgewandelt — eine Mauer gibt pro Explosion eine Stufe nach, statt ganz zu verschwinden.

**Vollständig Vanilla-Optik:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` und `playerTNTAlwaysDrops` alle auf `false`. Jeder Schlüssel ist pro Dimension setzbar.

**Vanilla-Clients** merken nichts Ungewöhnliches. Der Blitz ist das einzige Feature, das einen Block setzt; mit `vanillaClients` auf `true` wird er darum erzwungen abgeschaltet, der Rest sind Partikel und Items, die ein einfacher Client versteht.

Keine Pack-Schlüssel: Blast Plasters Debug-Log und seine Holz-zu-Laub-Paarung (die Baumerkennung muss eine Antwort für das ganze Spiel sein). Beides bleibt in Blast Plasters eigener Config.

## Rezept-Viewer-Dateien

*andere mods*

`data/<namespace>/viewer/*.json` (RDPL-Client)

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Eine Viewer-Datei bestimmt, was die Rezeptanzeige zeigt, ohne das Spiel zu ändern: Sie fügt Beschreibungsseiten hinzu, blendet Items, Flüssigkeiten, Rezepte und ganze Kategorien aus, fügt Item-Stacks hinzu, unterscheidet Varianten eines Items, legt Katalysatoren fest und fasst Items zu Gruppen zusammen. Sie funktioniert mit JEI, REI und EMI und bewirkt ohne eines davon nichts; die Tabelle nach den Schlüsseln zeigt, was jede Anzeige liest.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#forge:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.forge.ForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Schlüssel          | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, Namensräume oder `config:`-Optionen, die vorhanden sein müssen, wie in jeder Pack-Datei                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `info`             | Jeder Eintrag listet `items` und einen `text`. Der Text ist ein Sprachschlüssel, der aus `assets/<namespace>/lang` des Packs übersetzt wird, wenn die Seite gezeichnet wird. Ein Item, das als `#name` geschrieben ist, steht für jedes Item dieses Item-Tags                                                                                                                                                                                                                                                                                                    |
| `hide_recipes`     | Die Schlüssel einer Rezeptauswahl (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) blenden Crafting-Rezepte nach ID aus; andere Rezepte werden nach ihrer Kategorie ausgeblendet. `types` listet IDs wie `minecraft:fuel` und blendet jede davon samt ihren Rezepten aus; die Tabelle nach den Schlüsseln sagt, welche Art von ID jede Anzeige nimmt. Eine ID, die kein geladenes Plugin registriert, wird protokolliert, und die Kategorie wird wie zuvor angezeigt                                                            |
| `add_items`        | Item-Stacks, die der Item-Liste hinzugefügt werden, als Item-ID mit optionalem `{nbt}`, etwa `minecraft:diamond_sword{tier:2}`. JEI zeigt je Item einen Eintrag, daher erscheint ein Stack, der sich vom einfachen Item nur durch NBT unterscheidet, nur wenn `subtypes` für dieses Item die Schlüssel nennt. Ein unbekanntes Item wird protokolliert und übersprungen                                                                                                                                                                                           |
| `hide_items`       | Items, die aus der Item-Liste ausgeblendet werden. Namen werden wie in `names` einer deaktivierten Datei geschrieben, und `#name` nimmt ein Item-Tag. Die Items bleiben im Spiel                                                                                                                                                                                                                                                                                                                                                                                 |
| `hide_fluids`      | Flüssigkeiten, die in JEI ausgeblendet werden, nach Flüssigkeits-ID wie `minecraft:lava`; ein Name ohne Namensraum wird als `minecraft` gelesen. Ein Name, der keine registrierte Flüssigkeit ist, wird protokolliert und übersprungen                                                                                                                                                                                                                                                                                                                           |
| `subtypes`         | Ein Objekt von Item-ID zu einer Liste oberster NBT-Schlüssel. Stacks dieses Items, deren aufgelistete Werte sich unterscheiden, bekommen eigene Einträge und eigene Rezeptsuchen in JEI                                                                                                                                                                                                                                                                                                                                                                          |
| `catalysts`        | Jeder Eintrag nennt eine JEI-`category`-ID und die `items`, die als ihre Katalysatoren gezeigt werden, damit die Rezeptseite dieser Kategorie sie zeigt und eine Suche nach ihnen die Kategorie findet                                                                                                                                                                                                                                                                                                                                                           |
| `groups`           | Jeder Eintrag hat eine `id`, einen `name`, der ein Sprachschlüssel ist, und `items` wie bei `hide_items`. REI zeigt sie als einklappbare Einträge in der Item-Liste. JEI und EMI haben keine API für Item-Gruppen; eine Datei, die sie aufführt, wird protokolliert, und die Gruppen werden nicht gezeigt                                                                                                                                                                                                                                                        |
| `remove_catalysts` | Jeder Eintrag nennt eine JEI-`category`-ID, die eigene des Viewers wie `minecraft:smelting`, und die `items`, die von den Katalysatoren dieser Kategorie entfernt werden, gleichgültig welcher Mod sie hinzugefügt hat; die Kategorie bleibt. Namen werden wie in `hide_items` geschrieben. Eine ID, die kein Plugin registriert, passt auf nichts                                                                                                                                                                                                               |
| `hide_info`        | Gegenstände, geschrieben wie in `hide_items`. Jede Beschreibungsseite in JEIs Informationskategorie, die einen davon auflistet, wird ausgeblendet, gleichgültig welcher Mod sie hinzugefügt hat                                                                                                                                                                                                                                                                                                                                                                  |
| `category_order`   | Kategorie-IDs des Viewers selbst, etwa `minecraft:smelting`. Die aufgelisteten Kategorien kommen zuerst in dieser Reihenfolge, die übrigen folgen in ihrer üblichen Reihenfolge. Dateien werden in der Ladereihenfolge gestapelt                                                                                                                                                                                                                                                                                                                                 |
| `add_fluids`       | Flüssigkeiten, die der Zutatenliste hinzugefügt werden, nach Flüssigkeits-ID wie `minecraft:water`, je 1000 mB. Ein Name ohne Namensraum wird als `minecraft` gelesen. Eine ID, die keine registrierte Flüssigkeit ist, wird protokolliert und übersprungen                                                                                                                                                                                                                                                                                                      |
| `add_ingredients`  | Jeder Eintrag hat einen `type` und `entries`. Der Typ ist ein statisches JEI-Feld, geschrieben als `package.Klasse.FELD`, etwa `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, oder eine REI- oder EMI-Eintragstyp-ID wie `minecraft:item` oder `minecraft:fluid`. Die Einträge sind Registry-IDs mit einem abschließenden `*` als Platzhalter. Es holt nur zurück, was eine Viewer-Datei im selben Ladevorgang ausgeblendet hat, nie was ein anderer Mod ausgeblendet hat; ein Typ oder Eintrag, der nicht gefunden wird, wird protokolliert und übersprungen |
| `hide_ingredients` | Dieselben Einträge wie bei `add_ingredients`; die passenden Zutaten werden aus dem Viewer ausgeblendet. Die Zutaten bleiben im Spiel. Ein JEI-Flüssigkeitstyp ist `mezz.jei.api.forge.ForgeTypes.FLUID_STACK` mit der ID jeder Flüssigkeit, etwa `minecraft:lava`                                                                                                                                                                                                                                                                                                |

Was jede Anzeige liest:

| Schlüssel          | JEI                                 | REI                                                                                                                                                | EMI                                                                                                                               |
| ------------------ | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `hide_recipes`     | ja, `types` nimmt JEI-Kategorie-IDs | ja, `types` nimmt Rezepttyp-IDs oder REI-Kategorie-IDs; eine JEI-Vanilla-ID wie `minecraft:fuel` wird auf REIs `minecraft:plugins/fuel` abgebildet | ja, für Rezepte des Rezeptmanagers des Spiels, nach den Auswahlschlüsseln oder über `types`; `types` nimmt auch EMI-Kategorie-IDs |
| `add_items`        | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `hide_items`       | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `hide_fluids`      | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `subtypes`         | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `catalysts`        | ja                                  | ja                                                                                                                                                 | ja, `category` nimmt eine EMI-Kategorie-ID                                                                                        |
| `groups`           | nein                                | ja, als einklappbare Einträge                                                                                                                      | nein, protokolliert als nicht unterstützt                                                                                         |
| `remove_catalysts` | ja                                  | ja                                                                                                                                                 | ja, wird nach der Registrierung aller Plugins angewendet, sodass eine Werkbank, die ein Mod später hinzufügt, erhalten bleibt     |
| `hide_info`        | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `category_order`   | ja                                  | ja, steht für die Sitzung vorn in REIs Kategorienreihenfolge; REI speichert sie nur in seiner eigenen Konfiguration, wenn REI speichert            | ja                                                                                                                                |
| `add_fluids`       | ja                                  | ja                                                                                                                                                 | ja                                                                                                                                |
| `add_ingredients`  | wie `hide_ingredients`              | wie `hide_ingredients`; ein Hinzufügen gewinnt gegen ein Ausblenden desselben Eintrags                                                             | wie `hide_ingredients`                                                                                                            |
| `hide_ingredients` | ja                                  | ja, Typ `minecraft:item` oder `minecraft:fluid` oder jede REI-Eintragstyp-ID                                                                       | ja für Gegenstände und Flüssigkeiten; jeder andere Typ wird protokolliert und übersprungen                                        |

Die Dateien werden bei jedem Start der Rezeptanzeige gelesen, eine Änderung zeigt sich also erst nach einem Neustart der Anzeige.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-2.md) · [Weiter →](11-reference.md)
