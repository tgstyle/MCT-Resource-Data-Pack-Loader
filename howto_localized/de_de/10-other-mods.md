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
| `enableFakeTossedBlocks`                                                                                    | true oder false                      | `true`: Der Schutt, der aus der Explosion fliegt. `false`: Es fliegt kein Schutt aus der Explosion                                                                                                                                                                                                                      |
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

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](09-control-2.md) · [Weiter →](11-reference.md)
