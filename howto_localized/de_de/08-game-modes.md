[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](07-generating-the-world.md) · [Weiter →](09-control-1.md)

# Spielmodi

## Welt-Intro

*spielmodi*

`<namespace>/worldintro/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner. Jedes Intro, das ein Pack mitbringt, läuft, in Pack-Reihenfolge.

Zeigt eine Folge von Seiten, wenn ein Spieler die Welt betritt, bevor er die Kontrolle bekommt. Laufender Text über einem Bild, eine Titelkarte, eine Diaschau – oder alles drei hintereinander.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Schlüssel  | Pflicht | Wert                                     | Standard | Was er macht                                                                                                                                                                                  |
| ---------- | ------- | ---------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pages`    | ja      | Liste von Seiten                         | keine    | Werden der Reihe nach gezeigt. Eine Datei ohne Seiten wird mit einem Fehler abgelehnt                                                                                                         |
| `once`     | nein    | boolean                                  | `false`  | `true`: einmal pro Spieler und Welt abspielen statt bei jedem Beitritt. `false`: bei jedem Beitritt abspielen                                                                                 |
| `music`    | nein    | Name eines Sound-Events                  | keiner   | Ein Stück für den ganzen Durchlauf, gestartet mit der ersten Seite                                                                                                                            |
| `when`     | nein    | Kartenbedingungen, wie bei [When](#when) | keine    | Die Datei sehen nur die Spieler, für die sie gilt. Ein Spieler, für den sie nicht gilt, sieht nie ihre Seiten oder Musik und wird nicht als jemand markiert, der das `once`-Intro gesehen hat |
| `requires` | nein    | Liste von Mod-IDs oder Pack-Namespaces   | keine    | Das Intro wird übersprungen, wenn nicht alle da sind                                                                                                                                          |

Eine Datei mit `when` wird nur den Spielern gezeigt, für die ihre Bedingungen gelten. Diese ist für Spieler mit dem Stage-Tag `newcomer`:

```json
{
  "pages": [{ "text": "mypack:texts/welcome.txt" }],
  "when": { "tag": ["newcomer"] }
}
```

### Seiten

*welt-intro*

Jeder Eintrag in `pages`:

| Schlüssel     | Pflicht | Wert                       | Standard                      | Was er macht                                                                                                                                                                                                                                              |
| ------------- | ------- | -------------------------- | ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mode`        | nein    | `scroll` oder `static`     | `scroll`                      | Text, der läuft, oder Text, der steht, bis der Spieler weiterklickt                                                                                                                                                                                       |
| `text`        | nein    | Pfad zu einer `.txt`-Datei | keiner                        | Die Worte. Für eine Seite aus reinen Bildern lässt du ihn weg                                                                                                                                                                                             |
| `background`  | nein    | Texturpfad                 | der gekachelte Erdhintergrund | Ein Hintergrund                                                                                                                                                                                                                                           |
| `backgrounds` | nein    | Liste von Texturpfaden     | keine                         | Mehrere, im Wechsel. Kommt zu `background` dazu, wenn du beides angibst                                                                                                                                                                                   |
| `interval`    | nein    | Sekunden                   | `5.0`                         | Wie lange jeder Hintergrund steht, wenn es mehr als einen gibt                                                                                                                                                                                            |
| `time`        | nein    | Sekunden                   | wird aus dem Text errechnet   | Wie lange eine laufende Seite von Anfang bis Ende braucht. Auf einer stehenden Seite, oder auf der letzten Seite jeder Art, ist es die Zeit, bis die Seite von selbst weitergeht, und ohne warten sie auf den Knopf                                       |
| `direction`   | nein    | `up` oder `down`           | `up`                          | In welche Richtung der laufende Text zieht                                                                                                                                                                                                                |
| `textScale`   | nein    | Zahl                       | `1.0`                         | Multipliziert die Schriftgröße. Eine `static`-Seite bricht ihren Text auf die Breite des Bildschirms um, abzüglich eines Rands zu beiden Seiten, und würde er dann noch unter die Knöpfe laufen, wird er kleiner gezeichnet, bis zur Hälfte, bis er passt |
| `settle`      | nein    | boolean                    | `false`                       | `true`: endet mit der letzten Zeile in der Mitte, statt ganz aus dem Bild zu laufen. `false`: die letzte Zeile läuft ganz aus dem Bild                                                                                                                    |

### Text und Zeit

*welt-intro*

Textdateien liegen unter `<namespace>/texts/*.txt`. Reiner Text, ein Absatz pro Zeile, und Leerzeilen bleiben Leerzeilen. Eine `.md`-Datei wird genauso gelesen, und beide Arten verstehen die Formatierung unten. `PLAYERNAME` wird durch den Namen des Spielers ersetzt, dieselbe Ersetzung, die auch das Vanilla-Endgedicht nutzt.

`time` legt fest, wie lange die Seite dauert, dieselbe Seite braucht also gleich lang, ob eine Zeile darauf steht oder zwanzig. Die Lesegeschwindigkeit stellst du darüber ein, wie viel du auf die Seite packst. Lässt du `time` weg, läuft die Seite so schnell wie der Vanilla-Abspann, wo mehr Text einfach länger dauert.

### Textformatierung

*welt-intro*

Intro-Texte verstehen Markdown. Eine Datei ohne Auszeichnungen sieht genauso aus wie reiner Text.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Auszeichnung    | Schreibweise                                                | Ergebnis                                                                                                                                                                                                                                                                                                                             |
| --------------- | ----------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Überschrift     | `# `, `## `, `### ` am Zeilenanfang                         | Fett und größer: doppelt, anderthalbfach und eineinviertelfach so groß wie der Text, ausgerichtet wie der Fließtext                                                                                                                                                                                                                  |
| Fett            | `**text**`                                                  | Der fette Schnitt der Schrift                                                                                                                                                                                                                                                                                                        |
| Kursiv          | `*text*`                                                    | Der kursive Schnitt der Schrift                                                                                                                                                                                                                                                                                                      |
| Fett kursiv     | `***text***`                                                | Der fette Schnitt, schräg gestellt                                                                                                                                                                                                                                                                                                   |
| Durchgestrichen | `~~text~~`                                                  | Durchgestrichen                                                                                                                                                                                                                                                                                                                      |
| Code            | `` `text` ``                                                | Aqua getönt                                                                                                                                                                                                                                                                                                                          |
| Link            | `[text](url)`                                               | Nur der Text, unterstrichen; nicht anklickbar                                                                                                                                                                                                                                                                                        |
| Runen           | `{runic}text{/runic}`                                       | Der Text in der Runen-Geheimschrift `resourcedatapackloader:rdpl_runic`, der Rest der Zeile behält seine Schrift; fett und kursiv darin nehmen die fetten und kursiven Schnitte der Geheimschrift. Das geht auch in Überschriften, Listenpunkten und Zitaten; ein nicht geschlossenes `{runic}` erscheint so, wie es geschrieben ist |
| Aufzählung      | `- ` oder `* ` am Zeilenanfang                              | Ein Aufzählungspunkt; umbrochene Zeilen rücken unter den Text ein, zwei Leerzeichen vor dem Zeichen rücken eine Ebene tiefer                                                                                                                                                                                                         |
| Nummeriert      | `1. ` am Zeilenanfang                                       | Die Zahl wie geschrieben, genauso eingerückt                                                                                                                                                                                                                                                                                         |
| Zitat           | `> ` am Zeilenanfang                                        | Eingerückt und gedämpft                                                                                                                                                                                                                                                                                                              |
| Linie           | `---` in einer eigenen Zeile                                | Eine waagerechte Linie über die Textbreite                                                                                                                                                                                                                                                                                           |
| Bild            | `![alt](namespace:textures/....png)` in einer eigenen Zeile | Das Bild, auf die Textbreite verkleinert und im eigenen Seitenverhältnis; lässt es sich nicht lesen, steht dort der Alt-Text                                                                                                                                                                                                         |
| Maskierung      | `\` vor einem Zeichen, z. B. `\*`                           | Das Zeichen als gewöhnliches Zeichen                                                                                                                                                                                                                                                                                                 |

Tabellen und Codeblöcke zwischen ```-Zeilen werden als reiner Text gezeichnet, samt ihrer Zeichen. Die ausgerechnete Zeit einer Laufseite und das Verkleinern einer stillen Seite zählen beide die gesetzte Höhe, Bilder eingeschlossen. Titel und Zeilen von Karten, Says-Meldungen und die Willkommens- und Warte-Hinweise verstehen die Inline-Auszeichnungen von Fett bis Runen, jeweils in einer Zeile.

### Wie es abläuft

*welt-intro*

Eine laufende Seite geht zur nächsten über, wenn ihre Zeit um ist. Die letzte Seite geht nie von selbst weiter, sie wartet. Unten stehen **Next Page** und **Skip All**, auf der letzten Seite ein einzelnes **Continue to World**. Escape tut dasselbe wie Skip All. Statische Seiten zentrieren jede Zeile. Laufende Seiten halten sich an eine feste Spalte, so wie der Abspann.

Im Einzelspieler pausiert die Welt hinter dem Intro, es schleicht sich also nichts an den Spieler heran, während er liest. Die einzige Ausnahme ist Land, das beim Öffnen des Intros noch gemacht wird: dann läuft das Machen hinter den Seiten weiter, und der Spieler bleibt als Zuschauer festgehalten, bis er in die Welt weitergeht, auch wenn der Lauf vorher fertig wird. Auf einem Server läuft die Welt weiter, und ein Vanilla-Client sieht das Intro überhaupt nicht und tritt ganz normal bei. Der Willkommensgruß wartet, bis die Seiten geschlossen sind, damit er nicht hinter ihnen verloren geht.

`once` wird in den Spielerdaten gespeichert und übersteht den Tod. `/rdplserver intro` setzt es für den zurück, der den Befehl ausführt, das Intro läuft dann beim nächsten Beitritt wieder. Es wird nicht sofort noch einmal abgespielt, damit es kein Weg zurück in die Einstiegssequenz mitten im Spiel wird.

Hintergründe werden auf die Fenstergröße gezogen, ein 16:9-Bild passt also zu einem 16:9-Fenster, ein quadratisches sieht gestaucht aus. Schneide das Bild passend zu, statt dich auf die Anpassung zu verlassen. `music` nimmt jedes registrierte Sound-Event, von Vanilla oder aus deinem eigenen Pack über `sounds`. Es läuft nicht in Schleife, ein kurzes Stück ist also irgendwann zu Ende und lässt Stille zurück.

Bringt mehr als ein Pack ein Intro mit, laufen ihre Seiten in Pack-Reihenfolge hintereinander, statt dass eines gewinnt. Sperre sie mit `requires`, wenn du nur eines willst.

## Teams

*spielmodi*

`<namespace>/teams/*.json`

Der Dateiname ist deine Sache, gelesen wird nur der Ordner, und mehrere Dateien ergänzen sich. Jede Datei ist eine Seite.

Eine Seite ist ein echtes Team auf dem Scoreboard des Spiels, also sieht `/scoreboard teams list` sie, sie behält ihre Mitglieder über Speichern und Neuladen, und ein Client ohne diesen Mod zeigt Farben und Namensschilder wie bei jedem Vanilla-Team. Die Mitgliedschaft läuft über den Namen, also kann alles mit Namen oder UUID auf einer Seite stehen: ein Spieler, ein Zombie, ein Dorfbewohner, ein Rüstungsständer.

Eine Seite wird nur aufgestellt, wo ein Pack danach fragt: ohne `teams`-Ordner legt der Mod kein Team an, lauscht auf nichts und bietet den Befehl nicht an. Ein Serveroperator, der eine Datei ändert, kann `/rdpl reload` ausführen und die Änderung ohne Neustart in die laufende Welt bringen.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "friendlyFire": false,
  "joinable": false,
  "prefix": "[R] ",
  "suffix": " *",
  "scoreboard": true,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "hideForOtherTeams",
  "deathMessages": "always",
  "collision": "pushOtherTeams",
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "balance": true,
  "spawn": "23,64,10",
  "lead": "first",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You lead the red side",
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5, "bleedOutAs": "cause" }
}
```

### Die Seite

*teams*

| Einstellung   | Typ     | Standard      | Was sie macht                                                                                                                                                                                                                                                                                |
| ------------- | ------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | Text    | der Dateiname | Der Name des Teams auf dem Scoreboard, 1 bis 16 Zeichen. Damit arbeiten `/scoreboard` und die anderen Dateien                                                                                                                                                                                |
| `displayName` | Text    | der Name      | Was Spielern statt des Namens gezeigt wird                                                                                                                                                                                                                                                   |
| `color`       | Text    | `white`       | Eine der sechzehn Textfarben. Sie färbt das Namensschild und ist der Schlüssel für die Team-Sidebars                                                                                                                                                                                         |
| `prefix`      | Text    | leer          | Wird vor den Namen eines Mitglieds gesetzt, nach der Farbe                                                                                                                                                                                                                                   |
| `suffix`      | Text    | leer          | Wird hinter den Namen eines Mitglieds gesetzt                                                                                                                                                                                                                                                |
| `scoreboard`  | boolean | `true`        | `true`: die Seite steht als Team auf dem Scoreboard des Spiels. `false`: die Seite stellt gar kein Team auf, ihre Mobs tragen stattdessen die Farbe der Seite im Namen, nichts hält sie davon ab, einander anzugreifen, und es landen keine Punkte auf ihr, denn gewertet wird nach dem Team |

### Kampf und Sichtbarkeit

*teams*

| Einstellung             | Typ     | Standard       | Was sie macht                                                                                                                                                                 |
| ----------------------- | ------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | boolean | `false`        | `true`: Mitglieder können einander verletzen. `false`: sie können es nicht. Zugleich der Standardwert von `mobFriendlyFire`                                                   |
| `mobFriendlyFire`       | boolean | `friendlyFire` | `true`: Die Mobs einer Seite können ihre eigene Seite mit Explosionen und geworfenem TNT verletzen, was das Spiel allein nie unterbindet. `false`: Die Seite bleibt verschont |
| `seeFriendlyInvisibles` | boolean | `true`         | `true`: Mitglieder sehen einander, während sie unsichtbar sind. `false`: sie tun es nicht                                                                                     |
| `nameTags`              | Text    | `always`       | `always`, `never`, `hideForOtherTeams` oder `hideForOwnTeam`                                                                                                                  |
| `deathMessages`         | Text    | `always`       | Dieselben vier Wörter, dafür wer erfährt, dass ein Mitglied stirbt                                                                                                            |
| `collision`             | Text    | `always`       | `always`, `never`, `pushOtherTeams` oder `pushOwnTeam`                                                                                                                        |

### Wer beitritt

*teams*

| Einstellung     | Typ     | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------- | ------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | Liste   | leer     | Entity-IDs, deren Spawns dieser Seite beitreten, etwa `minecraft:zombie` oder eine eigene                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `players`       | Liste   | leer     | Spielernamen, die dieser Seite beim Einloggen beitreten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `spawnBox`      | Liste   | keine    | Sechs ganze Zahlen, x y z bis x y z. Alles, was darin spawnt, tritt bei, und die Ecken dürfen in beliebiger Reihenfolge stehen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `joinable`      | boolean | `true`   | `true`: Ein Spieler darf mit `/rdpl team join` beitreten. `false`: Kein Spieler darf es. Das passt zu einer Seite, die nur für Mobs da ist                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `balance`       | boolean | `false`  | `true`: `/rdpl team join` ohne Namen darf einen Spieler hierher setzen. Unter den Seiten, die das erlauben, wird die mit den wenigsten Spielern gewählt. `false`: `/rdpl team join` setzt nie einen Spieler hierher                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `picks`         | Zahl    | `0`      | Wie viele Mitglieder diese Seite zufällig zieht. Bei jedem Rundenbeginn lässt die Seite ihre letzte Ziehung dorthin zurück, wo sie stand, und zieht neu aus allem, was `picksFrom` nennt; zwischen den Ziehungen besetzt ein Login oder ein Spawn aus diesem Pool einen leeren Platz sofort. Ein Spieler aus allen, auf einer eigenen Seite, ist der Zweck                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `picksFrom`     | Liste   | leer     | Woraus gezogen wird: `players` für alle, die online sind, und Entity-IDs für jeden lebenden Mob dieser Art                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `standIn`       | Objekt  | keins    | Ein Mob, der die Seite hält, solange kein Spieler darauf ist: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` hält einen davon an dieser Stelle der Oberwelt am Leben, beschwört ihn, wenn er fehlt, und entfernt ihn, sobald ein Spieler der Seite beitritt, sodass ein Spiel gegen die KI läuft, bis ein Spieler die Rolle übernimmt. Alle fünf Sekunden geprüft; die Stelle muss in geladenem Gelände liegen. In einem Spiel mit Lobby (`opens.by: leader`) wird ein Stellvertreter nur beschworen, solange die Lobby wartet, und wenn die Runde beginnt, sodass einer, der fällt, für den Rest der Runde und ihr Ende fort bleibt, bis alle wieder in der Lobby sind; ohne Lobby wird ein gefallener Stellvertreter nicht ersetzt, solange eine Runde läuft, die mit `ends.lastStanding` endet. `at` ist `x,y,z` in der Oberwelt oder `dim:x,y,z` für eine andere Dimension, etwa `-1:0,64,0` |
| `adoptsOutside` | boolean | `false`  | `true`: Ein Mitglied, das außerhalb von RDPL, per `/scoreboard teams join` oder durch eine Funktion auf diese Seite gesetzt wird, wird innerhalb einer Sekunde bemerkt und behandelt, als wäre es über RDPL beigetreten: Es erhält die `gives` der Seite, nimmt für einen `first`-Vorsprung seinen Platz ein und wird benachrichtigt, wenn es führt. Mitglieder, die beim Laden der Welt bereits auf der Seite sind, erhalten nichts erneut. `false`: Nur ein Beitritt über RDPL löst dies aus                                                                                                                                                                                                                                                                                                                                                                                                        |

Drei Wege beizutreten, und eine Seite darf alle nutzen. `entities` nennt Entity-IDs, und alles dieser Art tritt beim Spawnen bei, so gibt ein Pack Mobs ihre Seite, ohne die Mobs anzufassen. `spawnBox` beansprucht eine Ecke der Welt, und alles, was darin spawnt, tritt bei, was zu einer Arena passt, in der beide Seiten denselben Mob nutzen. `players` nennt Spieler direkt. Darüber hinaus tritt ein Spieler mit `/rdpl team join <name>` bei, sofern die Seite `joinable` nicht auf false setzt, und verlässt sie mit `/rdpl team leave`.

### Startausrüstung und Startpunkt

*teams*

| Einstellung | Typ   | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------- | ----- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives`     | Liste | leer     | Gegenstände, die einem Spieler beim Beitritt zur Seite ins Inventar gelegt werden, jeweils ein Gegenstandsname oder ein Objekt mit `item`, `count` und `unbreakable`, wobei Letzteres einen Gegenstand ergibt, der sich nie abnutzt. Sie kommen in einen freien Platz und werden vor die Füße des Spielers geworfen, wenn keiner frei ist. Nach einem Reset, der Inventare leert (`resetClearsInventory`), werden sie erneut ausgegeben |
| `spawn`     | Text  | keiner   | `x,y,z`, oder `dim:x,y,z` für eine andere Dimension wie `-1:0,64,0` (ein einfaches `x,y,z` ist die Oberwelt), wohin die Spieler der Seite gesetzt werden, wenn eine Runde beginnt, sodass jede Seite auf eigenem Boden startet; ohne bleiben sie dort, wo Reset oder Lobby sie ließen                                                                                                                                                   |

### Die Führung

*teams*

`leadRuns` nimmt auch die Objektform an. Ihr `runs` nennt die Funktion, und `scriptFile` oder `script`, `args` und `include` stehen daneben im selben Objekt. Die Funktion läuft zuerst, dann das Skript. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Einstellung | Typ  | Standard                           | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------- | ---- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lead`      | Text | `none`                             | Wie die Führung der Seite bestimmt wird: `none`, `first` für den, der von den Anwesenden der Seite am frühesten beitrat, sodass sie in der Reihenfolge des Beitritts weitergeht, solange einer fort ist, und mit ihm zurückkommt; es wird ihm gesagt, wenn er ankommt, nach dem Intro und jedem Halten, und erneut, wenn sie auf ihn übergeht, `topScore` für den Höchsten auf dem Ziel, das `leadOn` nennt, `appointed` für den Spieler, den `leadIs` nennt, `vote` für den, den die Mitglieder wählen, oder `claim` für den, der sie zuerst beansprucht. Eine Führung ist ein Etikett und eine Farbe und sonst nichts: sie verleiht keine Macht, also zerbricht nichts, wenn eine Führung sich ausloggt |
| `leadOn`    | Text | leer                               | Bei `topScore` das Ziel, nach dem die Mitglieder geordnet werden. Es wird bei jedem Lesen neu ermittelt und folgt damit dem Punktestand                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `leadIs`    | Text | leer                               | Bei `appointed` der Spieler, der führt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `leadSays`  | Text | `You are the current round leader` | Einem Spieler gesagt, wenn die Führung an ihn kommt: wenn er auf einer Seite ankommt, die er führt, wenn er sie beansprucht, oder wenn eine `first`-Führung auf ihn übergeht, dann mit dem Namen dessen, der ging. `{side}` ist der Anzeigename der Seite; leer sagt nichts                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `leadRuns`  | Text | leer                               | Eine Funktion, `namespace:path`, die jedes Mal einmal läuft, wenn die Führung an einen Spieler geht: die erste Führung und jede Übergabe danach. Sie läuft als die Führung, an deren Position, mit der Berechtigung einer Funktion, die ein Fortschritt als Belohnung ausführt, also ist `@s` die Führung. Jede Sekunde geprüft; für eine Führung, die offline ist, läuft sie, sobald sie wieder da ist. Ein Neustart bestimmt die Führung neu                                                                                                                                                                                                                                                            |

### Zu Boden gehen

*teams*

| Einstellung     | Typ                       | Standard                                                                        | Was sie macht                                                                                                                                                                                                                                                                                                                       |
| --------------- | ------------------------- | ------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | Zahl                      | `0`                                                                             | Wie lange ein Spieler dieser Seite am Boden bleibt, bevor er verblutet, in Sekunden. `0` oder ein fehlendes `down`-Objekt schaltet es ab: Die Spieler der Seite sterben wie gewohnt, und nichts wird abgehört. Das Verbluten ist ein echter Tod, also fallen Punkte, Ausscheiden und Beute erst dann an und nicht beim Zubodengehen |
| `reviveSeconds` | Zahl                      | `5`                                                                             | Wie lange ein Mitspieler, der nicht selbst am Boden liegt, schleichend höchstens 2 Blöcke vom Spieler am Boden entfernt stehen muss, um ihn wiederzubeleben. Der Fortschritt beginnt von vorn, wenn er das Schleichen beendet oder weggeht                                                                                          |
| `says`          | Text                      | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Wird dem Spieler gesagt, wenn er zu Boden geht. `{seconds}` ist die Zeit bis zum Verbluten. Leer sagt nichts                                                                                                                                                                                                                        |
| `bleedOutAs`    | `outOfWorld` oder `cause` | `outOfWorld`                                                                    | Wie ein Spieler stirbt, wenn die Zeit abläuft. `outOfWorld` ist das schlichte Ausbluten. `cause` tötet mit dem Schaden, der ihn niedergeworfen hat, sodass Todesmeldung, Drops und jedes `player_death`-Skript den ursprünglichen Täter und Schadenstyp sehen. Die Ursache wird nur im Speicher gehalten                            |
| `revivedSays`   | Text                      | `You were revived`                                                              | Wird dem Spieler gesagt, wenn ein Mitspieler ihn wiederbelebt. Leer sagt nichts                                                                                                                                                                                                                                                     |

Ein Mitglied einer Seite mit `down` geht statt zu sterben zu Boden: Es wird bei 1 Lebenspunkt gehalten, kann sich weder bewegen noch springen (es wird von jedem Reittier geholt und an die Stelle zurückgesetzt, an der es zu Boden ging, sobald es sich bewegt, und Langsamkeit auf höchster Stufe zeigt es an), leuchtet, erleidet keinen Schaden außer durch die Leere, `/kill` und das Verbluten und kann weder angreifen noch Gegenstände benutzen noch Blöcke oder Entitäten anklicken. Die Leere und `/kill` töten einen Spieler, der nicht am Boden liegt, sofort, und das Verbluten zählt als Kill des Gegners, der ihn zu Boden gebracht hat. Ein wiederbelebter Spieler kommt mit der Hälfte der maximalen Gesundheit zurück. Spieler ohne Seite sterben wie gewohnt, Mobs bleiben unberührt. Der Zustand liegt nur im Speicher: Wer sich abmeldet, während er am Boden liegt, stirbt, und stoppt der Server, während jemand am Boden liegt, kommt er mit 1 Lebenspunkt und ohne die Effekte zurück. Die Meldungen erscheinen als die Karten `rdpl:downed` und `rdpl:revived`

Wenn eine Runde endet oder zurückgesetzt wird, wird jeder Niedergestreckte sofort befreit: die Effekte entfallen und er hat wieder volle Gesundheit.

### Eigene Blöcke

*teams*

Ein Block, den ein Spieler platziert, kann der Seite des Spielers oder dem Spieler selbst gehören. Eigene Blöcke sind die Grundlage, auf der Claims und Raids aufbauen; für sich allein ändern sie nichts, was ein Spieler sieht. Die Schlüssel gehören in die `settings` einer Weltvorlage, und `control.ownership` in der Konfiguration entscheidet, ob sie gelesen werden ([Die Steuerungsebene](09-control-1.md#die-steuerungsebene)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Einstellung        | Typ   | Standard     | Was sie macht                                                                                                                                                                                                                     |
| ------------------ | ----- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | Liste | leer         | Blöcke, die dem gehören, der sie platziert: `modid:name`, `modid:*` für jeden Block eines Mods oder `*` für jeden Block. Der Abgleich erfolgt über den Namen, nie über Meta. Leer besitzt nichts, und die Funktion arbeitet nicht |
| `who`              | Text  | `team`       | `team` besitzt einen Block nur, wenn sein Platzierer in einer Seite ist, und gibt ihn an die Seite; `teamOrPlayer` gibt einem Platzierer ohne Seite den Block selbst; `player` gibt ihn immer dem Platzierer                      |
| `onJoinTeam`       | Text  | `keep`       | Die eigenen Blöcke eines Spielers, wenn er einer Seite beitritt: `keep` lässt sie beim Spieler, `move` übergibt sie der Seite                                                                                                     |
| `onDissolve`       | Text  | `keep`       | Die Blöcke einer Seite, wenn sie aus dem Scoreboard entfernt wird: `keep` lässt sie bei der nicht mehr vorhandenen Seite, sodass sie niemandem gehören; `release` hebt den Besitz auf; `remove` nimmt die Blöcke aus der Welt     |
| `removeAs`         | Text  | `drop`       | Bei `remove`: `drop` baut die Blöcke mit ihren Drops ab, `vanish` verwandelt sie in Luft                                                                                                                                          |
| `dissolvePerTick`  | Zahl  | `64`         | Eigene Blöcke, die pro Tick freigegeben oder entfernt werden, alle Chunks zusammen, einschließlich des Durchlaufs (1 bis 100000)                                                                                                  |
| `checkTicks`       | Zahl  | `20`         | Wie oft in Ticks das Scoreboard auf entfernte Seiten geprüft wird (1 bis 1200)                                                                                                                                                    |
| `teamSource`       | Text  | `scoreboard` | Woher eine Seite kommt: `scoreboard` nimmt die Scoreboard-Teams, `ftb` nimmt stattdessen das FTBLib-Team des Spielers. `ftb` braucht FTBLib; ohne es wird das Scoreboard benutzt und beim Serverstart eine Zeile protokolliert    |
| `onFtbTeamDeleted` | Text  | `follow`     | Nur mit `teamSource` `ftb` gelesen: was mit den Blöcken einer gelöschten FTB-Party geschieht. `follow` tut, was `onDissolve` tut; `keep`, `release` und `remove` nehmen dieselben Werte wie `onDissolve`, nur für FTB-Parties     |

Ein Block bleibt nur so lange eigen, wie derselbe Block an dieser Stelle steht. Ein Block, der zerstört, gesprengt, ersetzt, von einem Kolben verschoben oder durch einen Befehl verändert wird, verliert seinen Besitzer. Ist eine Seite weg, werden ihre Blöcke Chunk für Chunk freigegeben oder entfernt, sobald die Chunks geladen werden; Blöcke in Chunks, die niemand besucht, warten daher, bis sie geladen werden. `/rdplserver ownership sweep` durchläuft jeden gespeicherten Chunk und erledigt den Rest.

### Beanspruchte Chunks

*teams*

Eine Seite oder ein Spieler kann Chunks Land beanspruchen. Ein beanspruchter Chunk bleibt bei seinem Besitzer, bis er freigegeben wird, und die Schutzregeln unten entscheiden, was andere darin tun dürfen. Ist `methods` leer, lässt sich nichts beanspruchen, und diese ganze Funktion arbeitet nicht. Die Schlüssel gehören in die `settings` einer Weltvorlage, und `control.claims` in der Konfiguration entscheidet, ob sie gelesen werden ([Die Steuerungsebene](09-control-1.md#die-steuerungsebene)). Ein Claim schützt jeden Block in ihm, ob eigen oder nicht; eigene Blöcke werden getrennt erfasst.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner",
    "fakePlayerBlocks": "none"
  }
}
```

| Einstellung              | Typ     | Standard      | Was sie macht                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------ | ------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `methods`                | Liste   | leer          | Wie ein Claim entstehen kann: `command` für die Formen von `/rdplserver claim`, `item` für das Claim-Item, `block` für den Claim-Block. Beliebige Mischung. Leer heißt, dass nichts beansprucht werden kann                                                                                                                                                       |
| `claimWho`               | Text    | `team`        | Wem ein Claim gehört. `team` gibt ihn der Seite des Beanspruchenden und verlangt eine Seite; `teamOrPlayer` gibt ihn einem Beanspruchenden ohne Seite selbst; `player` gibt ihn immer dem Beanspruchenden                                                                                                                                                         |
| `commandRadius`          | Zahl    | `3`           | Die höchste Anzahl Chunks in jede Richtung, die `/rdplserver claim <radius>` nehmen darf (0 bis 64)                                                                                                                                                                                                                                                               |
| `commandLevel`           | Zahl    | `0`           | Die Berechtigungsstufe, die die Befehle claim, unclaim und claims brauchen. 0 heißt jeder (0 bis 4)                                                                                                                                                                                                                                                               |
| `opLevel`                | Zahl    | `2`           | Die Stufe, die auf Claims eines anderen Besitzers wirken darf; sie umgeht die Grenzen unten bei `claim for` (0 bis 4)                                                                                                                                                                                                                                             |
| `item`                   | Text    | leer          | Das Claim-Item als `modid:name`. Leer heißt kein Claim-Item                                                                                                                                                                                                                                                                                                       |
| `itemConsume`            | boolean | `false`       | `true`: jeder beanspruchte Chunk verbraucht ein Claim-Item, und beim Freigeben kommt keins zurück. `false`: Claims kosten nichts                                                                                                                                                                                                                                  |
| `block`                  | Text    | leer          | Der Claim-Block als `modid:name`. Leer heißt kein Claim-Block                                                                                                                                                                                                                                                                                                     |
| `blockRadius`            | Zahl    | `0`           | Wie viele Chunks in jede Richtung ein gesetzter Claim-Block einnimmt. 0 ist nur sein eigener Chunk (0 bis 64)                                                                                                                                                                                                                                                     |
| `blockOverlap`           | Text    | `refuse`      | Was ein Claim-Block tut, wenn sein Quadrat auf einen Chunk eines anderen Besitzers trifft. `refuse` bricht das Setzen ab; `skip` nimmt nur die freien Chunks                                                                                                                                                                                                      |
| `claimCheckTicks`        | Zahl    | `100`         | Wie oft in Ticks geladene Claim-Blöcke auf Zerstörung oder Verschiebung geprüft werden (1 bis 1200)                                                                                                                                                                                                                                                               |
| `limitMode`              | Text    | `flat`        | `flat` gibt jedem `limit`; `perMember` gibt jedem Seitenmitglied `limitPerMember`; `score` liest das Scoreboard-Ziel `limitScore`                                                                                                                                                                                                                                 |
| `limit`                  | Zahl    | `16`          | Die höchste Anzahl Chunks, die jeder Beanspruchende im Modus `flat` halten darf. 0 heißt keine Claims für diesen Besitzer                                                                                                                                                                                                                                         |
| `limitPerMember`         | Zahl    | `4`           | Die Chunks, die jedes Seitenmitglied im Modus `perMember` hinzufügt. Ein Spieler zählt als ein Mitglied                                                                                                                                                                                                                                                           |
| `limitScore`             | Text    | leer          | Das Ziel, das das Limit jedes Beanspruchenden im Modus `score` hält. Das Limit einer Seite ist die Summe der Werte ihrer Mitglieder                                                                                                                                                                                                                               |
| `mustTouch`              | boolean | `false`       | `true`: ein neuer Chunk muss eine Kante mit einem Chunk teilen, den der Besitzer schon hat, außer beim ersten Claim des Besitzers. `false`: ein neuer Chunk braucht nicht an das Land des Besitzers zu grenzen                                                                                                                                                    |
| `minDistance`            | Zahl    | `0`           | Die wenigsten Chunks, die ein neuer Claim zwischen sich und einem Claim eines anderen Besitzers lässt. 0 erlaubt Berührung                                                                                                                                                                                                                                        |
| `spawnRadius`            | Zahl    | `0`           | Kein Claim innerhalb so vieler Chunks um den Spawnpunkt der Dimension (0 bis 64)                                                                                                                                                                                                                                                                                  |
| `dimensions`             | Liste   | leer          | Die Dimensionen, in denen Claims wirken, nach ID oder `namespace:name` einer Dimensionsdatei des Packs. Leer heißt jede Dimension                                                                                                                                                                                                                                 |
| `dimensionsAreBlacklist` | boolean | `false`       | `true`: Claims funktionieren nicht in `dimensions`. `false`: Sie funktionieren nur dort                                                                                                                                                                                                                                                                           |
| `orphanAccess`           | Text    | `locked`      | Land, dessen Besitzer weg ist. `locked` hält alle außer Ops fern; `open` lässt alle hinein und hebt dort den Schutz auf, während der Chunk belegt bleibt                                                                                                                                                                                                          |
| `fakePlayers`            | Text    | `deny`        | Ob Fake-Spieler, etwa Maschinen, in Claims anderer handeln dürfen. `deny` stoppt sie; `allow` lässt sie zu; `owner` lässt nur den zu, der die UUID eines Mitglieds des Besitzers des Claims trägt (eine von einem Mitglied platzierte Maschine, wie es FTB macht), und stoppt die übrigen. Ein Fake-Spieler ist einer ohne Verbindung oder ein Forge-`FakePlayer` |
| `fakePlayerBlocks`       | Text    | `source`      | Wem ein Block gehört, den ein Fake-Spieler setzt, wenn Besitz-Tags Blöcke markieren: `source` folgt der Team-Quelle, sodass ein Fake-Spieler mit der UUID eines Mitglieds den Block einer FTB-Gruppe zuordnet, aber nicht einem Scoreboard-Team; `none` lässt jeden solchen Block ohne Besitzer                                                                   |
| `ftbAllies`              | Text    | `none`        | Wird mit `teamSource` `ftb` gelesen: `none` lässt nur die Mitglieder des Besitzers hinein, `ally` nimmt auch die Verbündeten dazu, die die FTB-Gruppe gesetzt hat (FTBs eigener Standard für Bearbeiten und Interagieren ist Verbündete). Verbündete dürfen nutzen und bauen, aber nicht freigeben                                                                |
| `ftbClaimsOnRdpl`        | Text    | `allow`       | Ob der Chunk-Claim-Befehl von FTB Utilities einen Chunk beanspruchen darf, den ein RDPL-Claim hält oder noch abbaut: `allow` überlässt das FTB; `deny` bricht den FTB-Claim ab und sagt dem Spieler „Dieser Chunk wird von einem RDPL-Anspruch gehalten“. FTBs Admin-Claims werden nicht gestoppt                                                                 |
| `dissolveOnFtbLand`      | Text    | `purge`       | Mit `claimOnDissolve` `remove`: `purge` räumt einen freigegebenen Chunk auch dann auf, wenn FTB Utilities ihn inzwischen beansprucht hat; `skip` lässt die Aufräumarbeiten für einen Chunk weg, den FTB hält, und fasst dessen Blöcke nicht an                                                                                                                    |
| `denyMessage`            | boolean | `true`        | `true`: Ein Spieler, den ein Claim aufhält, wird das mitgeteilt, höchstens einmal pro Sekunde. `false`: Dem Spieler wird das nicht mitgeteilt                                                                                                                                                                                                                     |
| `protectBreak`           | boolean | `false`       | `true`: andere können in einem Claim keine Blöcke abbauen und keine Item-Rahmen, Gemälde oder Rüstungsständer treffen. `false`: andere können es                                                                                                                                                                                                                  |
| `protectPlace`           | boolean | `false`       | `true`: andere können in einem Claim keine Blöcke setzen und keine Eimer füllen. `false`: andere können es                                                                                                                                                                                                                                                        |
| `protectUse`             | boolean | `false`       | `true`: andere können die Blöcke aus `useBlocks` nicht benutzen, außer `useExceptions` erlaubt es, und sie können in einem Claim nicht das Inventar einer Entität öffnen. `false`: andere können es                                                                                                                                                               |
| `useBlocks`              | Liste   | `*`           | Die Blöcke, die `protectUse` anderen zu benutzen verbietet, als `modid:name`, `modid:*` oder `*` für jeden Block                                                                                                                                                                                                                                                  |
| `useExceptions`          | Liste   | leer          | Die Blöcke, die `protectUse` anderen trotzdem zu benutzen erlaubt, geschrieben wie `useBlocks`                                                                                                                                                                                                                                                                    |
| `protectExplosions`      | boolean | `false`       | `true`: Explosionen zerstören keine Blöcke in einem Claim. `false`: Explosionen zerstören Blöcke in einem Claim                                                                                                                                                                                                                                                   |
| `protectMobGriefing`     | boolean | `false`       | `true`: ein Mob, der in einem Claim steht, kann dessen Blöcke nicht verändern, etwa ein Enderman, der einen mitnimmt, oder ein Zombie, der eine Tür aufbricht. `false`: er kann es                                                                                                                                                                                |
| `protectFluids`          | boolean | `false`       | `true`: Flüssigkeiten fließen nicht aus fremdem Land in einen Claim. `false`: sie fließen                                                                                                                                                                                                                                                                         |
| `protectPistons`         | boolean | `false`       | `true`: Kolben können von außerhalb keine Blöcke in einen Claim oder aus ihm heraus schieben. `false`: sie können es                                                                                                                                                                                                                                              |
| `protectFire`            | boolean | `false`       | `true`: Feuer breitet sich nicht von außerhalb in einen Claim aus und verbrennt seine Blöcke nicht. `false`: Feuer breitet sich von außerhalb in einen Claim aus und kann seine Blöcke verbrennen                                                                                                                                                                 |
| `mobGriefingAt`          | Text    | `mob`         | Wo `protectMobGriefing` nachschaut. `mob`: an dem Block, in dem der Mob steht. `block`: an dem Block, an dem er arbeitet, wie ein grabender Mob oder ein Plünderer, der eine Tür aufbricht. `either`: beides. Ambossarbeit und Aufnehmen durch Mobs folgen derselben Regel                                                                                        |
| `mobGriefingOwners`      | boolean | `false`       | `true`: Ein Mob, dessen Scoreboard-Team den Claim besitzt, darf seine Blöcke trotzdem verändern. `false`: die eigenen Mobs des Besitzers werden wie alle anderen abgewiesen                                                                                                                                                                                       |
| `protectGrowth`          | boolean | `false`       | `true`: Ein Baum, der aus einer `tree_growth`-Regel wächst, überspringt jeden Block, der in einem Claim landen würde, den jemand anderes hält, oder den eine `place`-Regel der Zone ablehnt. `false`: Bäume wachsen in jeden Claim                                                                                                                                |
| `protectMobSpawning`     | boolean | `false`       | `true`: Feindliche Mobs spawnen nicht in einem Claim. Ein Spawner wird nur zurückgehalten, wenn `gateSpawners` auf `true` steht. `false`: Sie spawnen wie bisher                                                                                                                                                                                                  |
| `gateSpawners`           | boolean | `false`       | `true`: Spawner gehorchen Spawnbedingungen, Spawnsperren und auch `protectMobSpawning`. `false`: ein Spawner ignoriert sie                                                                                                                                                                                                                                        |
| `protectPvp`             | boolean | `false`       | `true`: Spieler können einander in einem Claim nicht verletzen. Mitglieder des Besitzers sind voneinander nicht ausgenommen. `false`: Spieler können einander in einem Claim verletzen                                                                                                                                                                            |
| `protectStorageMobs`     | boolean | `false`       | `true`: Andere können den Speicher eines Mobs in einem Claim nicht öffnen, indem sie ihn mit Schleichen anklicken, oder einen Eimer hineinleeren. Mitglieder des Besitzers und Ops kommen durch. `false`: Andere können es                                                                                                                                        |
| `message`                | boolean | `false`       | `true`: ein Spieler, der die Kante eines Claims überquert, erfährt, wem das Land gehört. `false`: es wird keine Meldung angezeigt                                                                                                                                                                                                                                 |
| `messageWilderness`      | boolean | `false`       | `true`: ein Spieler, der von einem Claim in unbeanspruchtes Land wechselt, wird auch darüber informiert. `false`: es wird keine Meldung angezeigt                                                                                                                                                                                                                 |
| `claimOnDissolve`        | Text    | `keep`        | Was mit den Claims eines aufgelösten Besitzers geschieht. `keep` lässt sie beim nicht mehr vorhandenen Besitzer; `release` macht sie frei; `remove` nimmt das Land zurück und macht rückgängig, was darauf gebaut wurde                                                                                                                                           |
| `restore`                | boolean | `false`       | `true`: bei `remove` wird ein Chunk zuerst aus der unberührten Kopie wiederhergestellt, soweit die Kopie ihn abdeckt. `false`: ein Chunk wird nicht aus der Kopie zurückgesetzt                                                                                                                                                                                   |
| `regenerate`             | boolean | `false`       | `true`: bei `remove` wird ein Chunk, den die Wiederherstellung nicht abdeckt, aus dem Welt-Seed neu erzeugt. `false`: er wird nicht neu erzeugt                                                                                                                                                                                                                   |
| `restorePerTick`         | Zahl    | `1`           | Wie viele Abschnitte pro Tick wiederhergestellt oder neu erzeugt werden, alle Chunks zusammen (1 und mehr)                                                                                                                                                                                                                                                        |
| `movePlayers`            | boolean | `true`        | `true`: Spieler in einem Chunk, der gleich wiederhergestellt oder neu erzeugt wird, werden vorher herausbewegt. `false`: sie werden nicht herausbewegt                                                                                                                                                                                                            |
| `entities`               | Text    | `keep`        | Was mit den Entities in einem wiederhergestellten oder neu erzeugten Chunk geschieht. `keep` lässt sie; `remove` entfernt jede Entität, die kein Spieler ist                                                                                                                                                                                                      |
| `ftbPolicy`              | Text    | `independent` | Wie Claims neben den Claims von FTB Utilities stehen. `independent` ignoriert sie; `yield` überlässt FTBs Chunks FTB; `exclusive` lehnt RDPL-Claims ab, solange FTB-Claims aktiv sind                                                                                                                                                                             |

**Beanspruchen.** `command` schaltet die Formen von `/rdplserver claim` frei, und nur wenn es in `methods` steht. `item` beansprucht den Chunk, auf den es benutzt wird, oder den Chunk, in dem der Spieler steht, wenn es in der Luft benutzt wird; Schleichen mit ihm gibt den Claim frei. `block` beansprucht den Chunk eines gesetzten Claim-Blocks oder jeden Chunk in einem Quadrat von `blockRadius` darum herum; den Block abzubauen gibt genau die Chunks frei, die er erzeugt hat. Jedes Mitglied einer Seite darf für sie beanspruchen und freigeben, da Scoreboard-Teams keinen Anführer haben.

**Grenzen.** Ein neuer Claim wird in dieser Reihenfolge geprüft, und die erste fehlschlagende Prüfung gibt ihre eine Meldung aus: Dimension, Spawn-Radius, von einem anderen Besitzer belegt, ein Chunk, der noch aufgeräumt wird, das Limit, `mustTouch`, `minDistance`. Ops, die mit `claim for` beanspruchen, übergehen das Limit, `mustTouch`, `minDistance` und `spawnRadius`. Ein Limit von 0 heißt keine Claims für diesen Besitzer.

**Schutz.** Ein Mitglied des Claim-Besitzers kommt durch, ebenso ein Op mit `opLevel` oder höher. Jeder `protect*`-Schlüssel ist ein eigener Handler für das Ereignis des Spiels, mit normaler Priorität, sodass eine Verweigerung durch FTB Utilities zuerst kommt und nur eine Meldung erscheint. `protectPlace` deckt auch die Entity-Formen des Platzierens und der Eimerbenutzung ab; `protectStorageMobs` ist ein eigener Handler und braucht keinen der anderen; `protectUse` deckt auch Item-Rahmen, Rüstungsständer und Pack-Raketen ab, und `protectBreak` hindert andere auch daran, eine Pack-Rakete zu treffen; `protectPlace` hindert andere außerdem daran, ein Raketen-Item auf einen Landeplatz zu setzen. Trichter, Werfer und andere Maschinen, die Items ohne Spieler bewegen, werden nicht gestoppt, ebenso wenig ein Mod, der Blöcke über einen direkten Aufruf ändert. Mobs außerhalb eines Claims, die in einen einbrechen, deckt `protectMobGriefing` nicht ab.

**Betreten- und Verlassen-Meldungen.** Mit `message` wird einem Spieler, der die Kante eines Claims in ein anderes Eigentum überquert, auf der Aktionsleiste `Entering <owner>'s land` oder `Leaving <owner>'s land` angezeigt, in Grün für ein Mitglied, Rot für andere und Gelb für Land, das keinen Besitzer mehr hat. `messageWilderness` fügt `Wilderness` hinzu, wenn ein Spieler von einem Claim in unbeanspruchtes Land tritt. Teleportationen und Respawns zählen bei der nächsten Prüfung als Überquerung.

**Auflösen.** Wenn eine Seite aus dem Scoreboard entfernt wird oder eine FTB-Party mit `onFtbTeamDeleted` gelöscht wird, entscheidet `claimOnDissolve` über ihre Claims. `keep` lässt sie beim nicht mehr vorhandenen Besitzer, sodass `orphanAccess` bestimmt, wer hinein darf. `release` gibt sie sofort frei, und die eigenen Blöcke des Landes folgen `onDissolve`. `remove` gibt sie sofort frei und arbeitet dann jeden Chunk der Reihe nach ab: wiederherstellen, wenn `restore` auf `true` steht und die unberührte Kopie den Chunk abdeckt; neu erzeugen, wenn `regenerate` auf `true` steht; sonst werden nur die eigenen Blöcke entfernt, wie `removeAs` es sagt. Die Wiederherstellung liest die unberührte Kopie, die in `rdpl-pristine/<world>` neben dem Speicherstand liegt. Neu erzeugen baut nur die Geländeform aus dem Seed nach, ohne Bäume, Erze oder Bauwerke; ein genaues Ergebnis braucht daher eine Wiederherstellung auf einem vorgenerierten Gebiet. Wiederherstellung und Neuerzeugung ersetzen jeden Block im Chunk, gleich wer ihn gesetzt hat. Die Arbeit läuft verzögert: Ein Chunk wird beim Laden eingereiht, `restorePerTick` Abschnitte werden pro Tick erledigt, und ein Chunk mit einem Spieler darin wartet, außer `movePlayers` bewegt den Spieler an den nächsten sicheren Ort außerhalb aller ausstehenden Chunks. `entities` entscheidet, ob die Mobs, Items und Fahrzeuge in einem wiederhergestellten Chunk bleiben.

**FTB Utilities.** `ftbPolicy` wird für sich gelesen, und die Claims von RDPL und die Claims von FTB Utilities sind getrennte Einträge. `independent` (der Standard) ignoriert die Claims von FTB. `yield` lehnt einen Claim auf einen Chunk ab, den FTB hält, und überlässt den Schutz dort FTB; so schützt ein Claim, der vor FTBs Übernahme des Chunks gesetzt wurde, dort nicht mehr, solange FTB ihn hält. `exclusive` lehnt jeden RDPL-Claim ab, verweist den Spieler auf den Claim-Befehl von FTB und schaltet den RDPL-Schutz ab, solange FTB-Claims aktiv sind. Ohne aktive FTB-Claims verhalten sich `yield` und `exclusive` wie `independent`, und beim Serverstart wird eine Zeile protokolliert. Im Modus `yield` ignorieren die Meldungen beim Betreten und Verlassen Land, das FTB hält. Mit `teamSource` `ftb` zählen die Grenzen `perMember` und `score` die Mitglieder der FTB-Gruppe, und `claim for` und `claims` nehmen die ID oder den Titel einer Gruppe entgegen.

#### The One Probe und Hwyla

Mit installiertem The One Probe oder Hwyla zeigt der Blick auf einen Block dessen Claim und seine Härte. Nichts wird im Pack festgelegt: Jede Zeile erscheint nur, wenn das Pack das dahinterliegende Feature nutzt, und der Text kommt aus der Sprachdatei.

| Zeile               | Angezeigt, wenn                                     | Was sie sagt                                                                                            |
| ------------------- | --------------------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `Claimed by <name>` | `methods` in den Claim-Einstellungen ist nicht leer | Das Team oder der Spieler, dem der Claim gehört, der den Block abdeckt, so wie `claimWho` es benennt    |
| `Unclaimed`         | `methods` ist nicht leer                            | Kein Claim deckt den Block ab, oder der Claim gibt dort FTB Utilities den Vorrang                       |
| `Hardness <number>` | eine Härte-Definition ist geladen                   | Die Härte des Blocks mal dem Abbau-Multiplikator der passenden Definition für den Spieler, der hinsieht |
| `Unbreakable`       | eine Härte-Definition ist geladen                   | Die eigene Härte des Blocks liegt unter 0                                                               |

The One Probe zeigt jede Zeile für jeden Block. Hwyla liest den Claim vom Server, den es nur für Blöcke mit einer Block-Entity abfragt; daher zeigt ein einfacher Block seine Härte, aber keine Claim-Zeile.

### Zonenregeln

*teams*

`<namespace>/zones/*.json`

Der Dateiname ist frei wählbar, gelesen wird nur der Ordner, eine Zone pro Datei, und mehrere Dateien addieren sich. Eine Zone ist ein fester Bereich einer Dimension, in dem Spieler bestimmte Dinge nicht abbauen, platzieren, benutzen oder öffnen dürfen und nicht fliegen können. Es ist eine statische Regel und braucht keinen Claim.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` und `leave` nehmen die Objektform an, mit `runs` und den Skript-Einträgen daneben, und die Funktion läuft zuerst, dann das Skript. `when` nimmt einen `script`-Eintrag neben seinen JSON-Schlüsseln: Die Zone gilt, solange das Skript `true` zurückgibt. Ein `when`-Skript, das fehlschlägt, zählt als `false`, daher gilt die Zone nicht, und das Log nennt es. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Eine zweite Zonendatei, die Werkzeuge und Schaden aus einem Quader fernhält, für alle außer Spielern im Kreativmodus. Spieler im Kreativmodus dürfen dort weiterhin Erde hacken und Tiere verletzen:

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Schlüssel         | Pflicht | Wert            | Standard           | Was er macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | ------- | --------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | nein    | Text            | der Dateiname      | Der Name, den das Log für die Zone verwendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `where`           | nein    | Objekt          | die ganze Welt     | Wo die Zone liegt. Ein Spieler ist in der Zone, wenn jeder angegebene Bereich passt. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `except`          | nein    | Objekt          | niemand            | Spieler, die die Zone in Ruhe lässt. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `break`           | nein    | Objekt          | keine Regel        | Welche Blöcke ein Spieler abbauen darf. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `place`           | nein    | Objekt          | keine Regel        | Welche Blöcke ein Spieler platzieren darf und worauf er stehen darf. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `use`             | nein    | Objekt          | keine Regel        | Welche Items ein Spieler mit einem Rechtsklick benutzen darf                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `open`            | nein    | Objekt          | keine Regel        | Welche Container ein Spieler öffnen darf                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `denyToolActions` | nein    | Text oder Liste | keiner             | Werkzeugaktionen, die in der Zone abgewiesen werden. Auf 1.12.2 funktionieren `hoe_till` (eine Hacke macht aus Erde, Gras oder einem Grasweg Ackerland) und `shovel_flatten` (eine Schaufel macht aus einem Grasblock einen Weg). `axe_strip` wird als `denies axe_strip, which 1.12.2 cannot do since logs cannot be stripped; ignoring that entry` geloggt, weil auf 1.12.2 Stämme nicht entrindet werden können. Namen unterscheiden keine Groß- und Kleinschreibung. Der bearbeitete Block muss in der Zone liegen, und der abgewiesene Spieler sieht die `message` der Zone. Ein Wert, der weder Text noch Liste ist, ein Eintrag, der kein Text ist, und ein Name, der keiner der drei ist, werden jeweils geloggt und ignoriert |
| `damage`          | nein    | Objekt          | keiner             | Schützt lebende Wesen in der Zone vor Schaden. Siehe unten                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `mobs`            | nein    | Objekt          | keins              | `{"deny": [ids or kinds]}`: Lebewesen dieser IDs oder Arten wie `#monster` werden beim Spawnen oder Beschwören in der Zone entfernt, und natürliche Spawns dort werden abgelehnt. Mobs, die schon in der Welt sind, bleiben. Spieler und `except` spielen keine Rolle                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `fly`             | nein    | Wahrheitswert   | `true`             | `false`: Einmal pro Sekunde wird ein Spieler in der Zone, der fliegt, heruntergeholt und verliert die Flugfähigkeit. Im Kreativ- oder Zuschauermodus wird nur der Flug beendet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `message`         | nein    | Text            | `rdpl.zone.denied` | Ein Sprachschlüssel, der dem abgewiesenen Spieler über der Hotbar gezeigt wird, höchstens alle zwei Sekunden. Der Standard zeigt „Das darfst du hier nicht tun.“                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

| `where`-Schlüssel | Wert                      | Was er macht                                                                                                                                                                           |
| ----------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | Dimensionsname            | Nur diese Dimension, benannt wie überall in RDPL: eine Zahl oder der Name, mit oder ohne Namespace. Weggelassen: jede Dimension                                                        |
| `dimensions`      | Liste von Dimensionsnamen | Nur diese Dimensionen, genauso benannt. Weggelassen: jede Dimension. Mit `dimension` zusammen müssen beide zutreffen                                                                   |
| `environments`    | Liste von Namen           | Nur dort, wo eine dieser Umgebungen am Block aktiv ist, wie unter [Umgebungen](06-the-world-1.md#umgebungen). Weggelassen: jede                                                        |
| `seasons`         | Liste von Namen           | Nur solange die Dimension in einer dieser Jahreszeiten ist. Weggelassen: jede                                                                                                          |
| `biomes`          | Liste von Namen           | Nur in diesen Biomen, benannt wie überall sonst, mit `#name` für einen Biomtyp. Weggelassen: jedes                                                                                     |
| `structures`      | Liste von Namen           | Nur innerhalb von 32 Blöcken um eine dieser Strukturen, benannt wie im `structures` einer Karte. Weggelassen: jede                                                                     |
| `team`            | Liste von Teamnamen       | Nur für Spieler in einem dieser Scoreboard-Teams. Eine Zone mit `team` gilt nicht für Schaden ohne Spieler als Angreifer. Weggelassen: jeder Spieler                                   |
| `box`             | sechs Blockzahlen         | `[x1, y1, z1, x2, y2, z2]`, zwei gegenüberliegende Ecken in beliebiger Reihenfolge, beide eingeschlossen. Der Block, der bearbeitet wird, muss darin liegen. Weggelassen: keine Grenze |
| `claim`           | Wahrheitswert             | `true`: nur in Chunks, die unter [Beanspruchte Chunks](#beanspruchte-chunks) beansprucht sind. `false` oder weggelassen: Claims spielen keine Rolle                                    |

| `except`-Schlüssel | Wert                | Was er macht                                                                                                                                                                                                   |
| ------------------ | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `creative`         | Wahrheitswert       | `true`: Spieler im Kreativmodus werden übersprungen                                                                                                                                                            |
| `tag`              | Text                | Spieler mit diesem Scoreboard-Tag, gesetzt mit `/tag`, werden übersprungen                                                                                                                                     |
| `team`             | Liste von Teamnamen | Spieler in einem dieser Scoreboard-Teams werden übersprungen                                                                                                                                                   |
| `standing`         | Objekt              | Spieler, auf die es zutrifft, werden übersprungen. Es nimmt dieselben Schlüssel wie das Standing eines Gates: `team`, `notTeam`, `anyTeam`, `tag`, `objective` mit `scoreAtLeast`, `scoreOf` und `dietAtLeast` |

`break`, `place`, `use` und `open` nehmen jeweils diese Schlüssel. Jeder ist optional. Eine Regel ohne einen davon wird ignoriert, und das Log sagt es.

| Schlüssel  | Wert                     | Was er macht                                                                                                                                                                                                           |
| ---------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `allow`    | Liste von IDs oder Namen | Nur diese sind erlaubt, alles andere wird abgewiesen                                                                                                                                                                   |
| `deny`     | Liste oder `"all"`       | Diese werden abgewiesen. `"all"` weist alles ab                                                                                                                                                                        |
| `on`       | Liste von IDs oder Namen | Nur bei `place`: Ein Block darf nur platziert werden, wenn der Block darunter einer davon ist. Er gilt zusätzlich zu `allow` und `deny`, daher bleibt eine Platzierung, die die anderen Schlüssel abweisen, abgewiesen |
| `close`    | Wahrheitswert            | Nur bei `open`: schließt auch einen Container, der schon offen ist. Standard `false`. Siehe unten                                                                                                                      |
| `entities` | boolean                  | Nur für `open` und `break`: Die Regel beurteilt auch Entities anhand ihrer Entity-ID, etwa `minecraft:chest_minecart`, mit `modid:*` für einen Namespace. Standard `false`. Siehe unten                                |

Ein Eintrag ist eine Block- oder Item-ID wie `minecraft:chest`, eine ID mit Schadenswert wie `minecraft:log:2`, eine ID, die auf `*` endet, für einen ganzen Namespace wie `minecraft:*`, oder `#name` für einen Ore-Dictionary-Namen, da 1.12.2 keine Tags hat. Ein Ore-Dictionary-Name, den nichts registriert, wird als Fehler geloggt und trifft nichts. `break`, `place` und `open` treffen Blöcke, `use` trifft das Item in der Hand des Spielers, und `on` trifft den Block darunter.

**`open`** benennt Container nach dem Block des Containers, der angeklickt wurde, da 1.12.2 keine Containernamen hat; das Log sagt es, wenn eine Zone eine `open`-Regel hat. Die Regel gilt nur für einen Block, der Items hält (eine Truhe, ein Ofen, ein Trichter), für einen Werktisch oder einen Amboss. Jeder andere Block wird von `open` nie abgewiesen, egal was `allow` aufführt. Ein Pack-Portway-Block zählt als einer, der Items hält, daher stoppt ihn eine `open`-Liste ebenfalls. Ein abgewiesener Klick tut nichts, sodass sich der Container nie öffnet.

**`entities`** lässt die Regel auch Entities beurteilen; fehlt es oder steht es auf `false`, werden Entities nie beurteilt. Bei `open` wird ein Rechtsklick auf eine Entity, die Items hält (ein Mob mit Speicher, eine Rakete, eine Truhen-Lore, ein Pferd), abgewiesen, wenn die Liste ihre Entity-ID ablehnt; dieselbe Ablehnung stoppt, dass ein Schleichklick einen Speicher-Mob öffnet oder ein Eimer in ihn hineinläuft. Bei `break` wird jeder Treffer auf eine Entity abgewiesen, wenn die Liste ihre Entity-ID ablehnt, so hält eine Zone Raketen und Fracht sicher. `allow` listet die IDs, die erlaubt bleiben, `deny` die IDs, die abgewiesen werden, und `"all"` weist jede Entity ab. Die `message` der Zone wird dem Spieler angezeigt.

**`use`** weist nur das Item ab. Ein Rechtsklick auf einen Block mit einem abgewiesenen Item bedient den Block trotzdem, etwa wenn man einen Knopf drückt. Der Block unter dem Klick ist nicht Teil der Regel.

**`damage`** verweigert Schaden an den aufgeführten lebenden Wesen, solange sie in der Zone stehen, egal wo der Angreifer ist. Der eigene Block des Wesens wird gegen `where` geprüft. Ein Eintrag in `entities` ist eine Wesen-ID wie `minecraft:pig`, mit oder ohne den Namespace `minecraft:`, oder eine Art: `#monster`, `#creature`, `#ambient`, `#water_creature` oder `#skeleton`. Schaden, der über den Kreativmodus läuft, etwa die Leere oder `/kill`, wird nie abgewiesen. Ein Spieler, der angreift und auf `except` passt, wird nie abgewiesen; daher lässt eine Zone, die Kreativspieler ausnimmt, deren Angriffe funktionieren. Ein abgewiesener Angreifer, der ein Spieler ist, sieht die `message` der Zone; andere Angreifer werden ohne Meldung gestoppt. Ein `damage`, das kein Objekt ist, ein `entities`, das keine Liste ist, eine Art, die keine der fünf ist, ein Eintrag, der kein Text ist, oder eine `entities`-Liste ohne brauchbaren Eintrag wird geloggt, und das `damage` wird ignoriert.

| `damage`-Schlüssel     | Pflicht | Wert                     | Standard | Was er macht                                                                                                            |
| ---------------------- | ------- | ------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `entities`             | ja      | Liste von IDs oder Arten | keine    | Die lebenden Wesen, die die Zone schützt                                                                                |
| `unlessAttackerInside` | nein    | Wahrheitswert            | `false`  | `true`: Schaden von einem Angreifer, der auch in der Zone steht, ist erlaubt, und nur Schaden von außen wird abgewiesen |
| `allowNoAttacker`      | nein    | Wahrheitswert            | `false`  | `true`: Schaden ohne Angreifer, etwa durch einen Sturz, Feuer oder Lava, ist erlaubt. `false`: er wird auch abgewiesen  |

Ein Wert von `unlessAttackerInside` oder `allowNoAttacker`, der nicht `true` oder `false` ist, wird geloggt und zählt als `false`.

**`close`** lässt `open` mehr prüfen als nur den angeklickten Block. Mit ihm wird ein Container, den ein Spieler außerhalb der Zone durch einen Klick auf einen Block geöffnet hat, sofort wieder geschlossen, während der Spieler in der Zone steht, wenn die `open`-Regel diesen Block abweist. Der Spieler sieht die `message` der Zone. Ohne ihn entscheidet nur der angeklickte Block. `close` wird nur in `open` gelesen und zählt als `false`, außer es ist `true` oder `false`; alles andere wird geloggt. Es schließt nur Container, die durch einen Klick auf einen Block geöffnet wurden, nicht die, die auf anderem Weg geöffnet wurden.

Eine Zonendatei, in der keines von `break`, `place`, `use`, `open`, `damage`, `mobs`, `denyToolActions` oder `fly: false` steht, wird ignoriert, und das Log sagt es. Hat `where.box` eine andere Anzahl an Werten als sechs, wird geloggt `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, und die Zone wird nicht geladen.

**Wer in der Zone ist.** `break`, `place` und `open` schauen auf den Block, der abgebaut, platziert oder angeklickt wird. Daher kann ein Spieler außerhalb keine Blöcke innerhalb der Zone bearbeiten, und einer innerhalb darf Blöcke außerhalb bearbeiten. `use` auf einen Block funktioniert genauso, während `use` in der Luft und `fly` auf den Block schauen, in dem der Spieler steht. Eine Zone ohne `where` gilt für jeden in der Welt. Spieler, die auf `except` passen, werden nie abgewiesen und nie heruntergeholt.

**Flug.** `fly: false` schaltet nur das Fliegen aus. Ein Spieler, der die Zone verlässt, bleibt ohne Flug, bis etwas anderes es ihm wieder gewährt, etwa der Kreativmodus oder ein Befehl.

Ohne Datei ist nichts eingeschränkt. Das Log gibt `Loaded N zone(s)` aus, wenn die Dateien laden, und `/rdplserver reload` lädt sie erneut.

## Wertung

*spielmodi*

`<namespace>/scoring/*.json`

Der Dateiname ist deine Sache, gelesen wird nur der Ordner, und mehrere Dateien ergänzen sich. Jede Datei ist ein Ziel.

Ein Ziel ist ein echtes Ziel auf dem Scoreboard des Spiels, also liest `/scoreboard players list` es und es behält seine Punkte über das Speichern. `criterion` ist das, was das Spiel selbst zählt: `dummy` für einen Punktestand, den nur dieses Pack bewegt, oder `deathCount`, `playerKillCount`, `totalKillCount`, `health` oder jeder `stat.`- oder `achievement.`-Name, den das Spiel kennt.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "render": "integer",
  "individuals": true,
  "carries": false,
  "awardsTo": "wins",
  "display": "sidebar",
  "teamTotals": true,
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": {
    "by": "leader",
    "lobby": "0,64,0",
    "says": "Waiting for {leader} to start the round",
    "leaderSays": "Type /rdpl round start",
    "lobbyJoins": true,
    "joinsSays": "Round is in progress, you can join after it ends"
  },
  "ends": {
    "afterMinutes": 10,
    "atScore": 50,
    "afterRounds": 5,
    "lastStanding": true,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "seconds": 15,
    "image": "mypack:textures/gui/result.png",
    "background": "1E2630"
  }
}
```

### Das Ziel

*wertung*

| Einstellung   | Typ     | Standard           | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | Text    | der Dateiname      | Der Name des Ziels auf dem Scoreboard, 1 bis 16 Zeichen                                                                                                                                                                                                                                                                                                                                       |
| `displayName` | Text    | der Name           | Was Spielern statt des Namens gezeigt wird                                                                                                                                                                                                                                                                                                                                                    |
| `criterion`   | Text    | `dummy`            | Was das Spiel selbst zählt. Ein unbekanntes wird mit einer Zeile abgelehnt, die das sagt                                                                                                                                                                                                                                                                                                      |
| `display`     | Text    | leer               | `sidebar`, `list`, `belowName` oder `sidebar.team.<color>`. Leer zeigt es nirgends; einen Scoreboard-Bildschirm zum Öffnen gibt es nicht                                                                                                                                                                                                                                                      |
| `render`      | Text    | das des Kriteriums | `integer` oder `hearts`                                                                                                                                                                                                                                                                                                                                                                       |
| `teamTotals`  | boolean | `true`             | `true`: Punkte landen auf einer Zeile mit dem Namen des Teams des Mitglieds. `false`: sie landen dort nicht                                                                                                                                                                                                                                                                                   |
| `individuals` | boolean | `false`            | `true`: Punkte landen zusätzlich auf einer Zeile für das Mitglied selbst. `false`: sie tun es nicht                                                                                                                                                                                                                                                                                           |
| `carries`     | boolean | `false`            | `true`: das Ziel übersteht einen Kartenreset, statt mit ihm gelöscht zu werden. Die Wertung der Rundensiege einer Partie ist so ein Ziel. `false`: das Ziel wird mit der Karte gelöscht                                                                                                                                                                                                       |
| `awardsTo`    | Text    | leer               | Ein anderes Ziel, dem dieses beim Ende einen Punkt gibt, an die führende Seite. Bei Gleichstand gibt es nichts                                                                                                                                                                                                                                                                                |
| `tiebreak`    | boolean | `false`            | `true`: endet eine Runde an der Spitze unentschieden, lost der Zufall der Welt eine der gleichauf liegenden Seiten aus, schreibt die Auslosung ins Log und spricht ihr die Runde wie gewohnt zu. Bei einer Partie, also einem Ziel ohne `awardsTo`, wird genauso ausgelost, und die ausgeloste Seite steht oben in den Ergebnissen. `false`: eine Runde, die gleichsteht, nennt keinen Sieger |

### Punkte

*wertung*

| Einstellung                 | Typ     | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                      |
| --------------------------- | ------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `points.kill`               | Objekt  | leer     | Entity-ID zu Punkten, der Seite des Tötenden gutgeschrieben. `minecraft:player` wertet einen Spielerkill; `entity@rank`, etwa `minecraft:zombie@brute`, wertet nur einen Mob mit diesem Rang                                                                                                                                       |
| Schlüssel von `points.kill` | Text    | keins    | Neben `id` und `id@rank` kann ein Schlüssel eine Art sein (`#monster`, `#creature`, `#ambient` oder `#water_creature`), die jeden Mob dieser Art wertet, oder `*`, das jede Entity wertet. Ein Kill nimmt den spezifischsten passenden Schlüssel: `id@rank`, dann `id`, dann die Art, dann `*`. Fehlt er, werten nur IDs und Ränge |
| `points.dimensions`         | Liste   | alle     | Dimensions-IDs, die werten. Punkte aus einem Kill, Tod, Wiederbelebung, Raid oder Arbeitsauftrag zählen nur, wenn es in einer davon passiert. Fehlt sie oder ist sie leer, werten alle Dimensionen                                                                                                                                 |
| `points.death`              | int     | `0`      | Punkte, wann immer ein Mitglied stirbt, gleich woran. Darf negativ sein                                                                                                                                                                                                                                                            |
| `points.revive`             | int     | `0`      | Punkte für das Mitglied, das einen niedergestreckten Teamkameraden wiederbelebt, dem Wiederbeleber gutgeschrieben. Darf negativ sein                                                                                                                                                                                               |
| `points.raid`               | boolean | `false`  | `true`: Übernimmt die `points` jedes gewonnenen [Raids](#raids): Jeder Spieler in Reichweite bekommt so viele gutgeschrieben, auf der Zeile seiner Seite und mit `individuals` auch auf seiner eigenen. `false`: Raids bringen keine Punkte                                                                                        |
| `points.order`              | boolean | `false`  | `true`: Übernimmt die `points` jedes erfüllten [Arbeitsauftrags](05-creatures-and-hazards-2.md#arbeitsaufträge): Jeder belohnte Spieler bekommt so viele gutgeschrieben, auf der Zeile seiner Seite und mit `individuals` auch auf seiner eigenen. `false`: Arbeitsaufträge bringen keine Punkte                                   |
| `points.ownKill`            | int     | `0`      | Punkte für einen Kill der eigenen Seite, anstelle des `kill`-Werts. 0 wertet ihn nicht; eine negative Zahl ist eine Strafe                                                                                                                                                                                                         |

`points` ist das, was dieser Mod über das hinaus zählt, was das Spiel zählt, eingespeist in dasselbe Ziel, sodass `/scoreboard` es weiterhin liest. `kill` ist so viele Punkte je getöteter Entity-ID wert, der Seite des Tötenden gutgeschrieben; `death` ist so viele Punkte wert, wann immer ein Mitglied einer Seite stirbt, und darf negativ sein. Mit `teamTotals` landen die Punkte auf einer Zeile mit dem Namen des Teams, und genau das lässt die Sidebar vier Seiten zeigen statt einer Zeile je Mob. `individuals` fügt zusätzlich eine Zeile je Mitglied hinzu und ist standardmäßig `false`, weil eine Zeile je Mob-UUID sich als Rauschen liest.

### Wie eine Runde endet

*wertung*

| Einstellung         | Typ     | Standard                           | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------- | ------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | int     | `0`                                | Die Partie endet in dem Moment, in dem eine Seite dies erreicht. 0 endet nie über Punkte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ends.watchesBoard` | boolean | `false`                            | `true`: Das Ziel wird jede Sekunde gelesen, sodass ein Stand, den `/scoreboard`, eine Funktion, `setScore` oder ein Kriterium hebt, die Partie ebenfalls bei `atScore` beendet. `false`: nur Punkte, die dieser Mod gutschreibt, werden geprüft                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `ends.afterMinutes` | int     | `0`                                | Die Partie endet nach so vielen Minuten. 0 endet nie über die Zeit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `ends.afterRounds`  | int     | `0`                                | Für ein Ziel, dem ein anderes per `awardsTo` zuspielt: Die Partie endet, sobald insgesamt so viele Runden vergeben wurden, wer immer sie gewann. 0 endet nie über Runden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ends.lastStanding` | boolean | `false`                            | `true`: Die Runde endet, wenn nur noch eine Seite steht. Im Spiel sind die Seiten, auf denen beim Rundenbeginn ein Spieler oder ein lebender Mob steht, mindestens zwei; ein Spieler, der stirbt, ist raus und bis zum Rundenende Zuschauer, und eine Seite, deren Spieler alle raus oder fort und deren Mobs alle tot sind, ist gefallen. Die stehende Seite gewinnt die Runde, und `awardsTo` verbucht sie für diese Seite, gleich wie der Punktestand aussieht. Mit `resets` und `opens.by: leader` geht das Spiel danach zurück in die Lobby. Der `standIn` einer Seite wird während einer solchen Runde nicht neu beschworen. `false`: Die Runde endet nicht, wenn nur noch eine Seite steht |
| `ends.outSays`      | Text    | `You are out until the round ends` | Was einem ausgeschiedenen Spieler gesagt wird. Leer sagt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `ends.locksTeams`   | boolean | `true`                             | `true`: Wer während einer laufenden Runde einer Seite beitritt, wartet bis zum Rundenende, damit niemand mitten in eine gewertete Runde fällt. `false`: Ein Spieler kann mitten in der Runde einer Seite beitreten und fällt in eine gewertete Runde                                                                                                                                                                                                                                                                                                                                                                                                                                              |

`ends` beendet die Partie, entweder in dem Moment, in dem eine Seite `atScore` erreicht, oder sobald `afterMinutes` vergangen sind. Der Stand wird dann gezeigt, vom Spiel selbst sortiert: als Chat oder als Karte, wenn `results` danach fragt. Einem Spieler ohne diesen Mod wird derselbe Stand als Chatzeilen gesagt, sodass niemand ohne Ergebnis bleibt. Mit `resets` ist dieses Ende das einer Runde: Die Wertung steht `intermissionSeconds` lang, während eine Abklingzeit in der Aktionsleiste herunterzählt, die Karte wird bis zur Begrüßung zurückgesetzt, und die nächste Runde beginnt nach fünf heruntergezählten Sekunden. `awardsTo` gibt die Runde der führenden Seite, auf einem Ziel, das den Reset mit `carries` überlebt. Ein mit `carries` bewahrtes Ziel kann von sich aus enden -- `atScore` für ein Best-of, `afterRounds` für eine feste Zahl -- und sein Stand wird beim Reset danach gelöscht, sodass eine neue Partie beginnt.

### Bossleiste der Runde

*wertung*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Einstellung          | Typ    | Standard                | Was sie macht                                                                                                                                                                                                                                 |
| -------------------- | ------ | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | Objekt | keine                   | Zeigt allen Spielern eine Bossleiste, solange die Runde läuft                                                                                                                                                                                 |
| `bossBar.name`       | Text   | `displayName` des Ziels | Der Titel der Leiste                                                                                                                                                                                                                          |
| `bossBar.color`      | Text   | `purple`                | `pink`, `blue`, `red`, `green`, `yellow`, `purple` oder `white`                                                                                                                                                                               |
| `bossBar.style`      | Text   | `progress`              | `progress`, `notched_6`, `notched_10`, `notched_12` oder `notched_20`                                                                                                                                                                         |
| `bossBar.background` | Objekt | keine                   | Eine Textur hinter der Leiste und ihrem Titel: `texture` (`namespace:pfad.png`, erforderlich), `width` und `height` (Standard 182 und die Zeilenhöhe der Leiste), `x` und `y` (Versatz von der linken oberen Ecke der Titelzeile, Standard 0) |

Die Leiste erscheint, wenn die Runde beginnt, und verschwindet, wenn sie endet. Mit `ends.afterMinutes` leert sie sich mit ablaufender Zeit. Sonst füllt sie sich mit `ends.atScore`, je näher die führende Seite diesem Punktestand kommt. Ohne beides bleibt sie voll. Ein unbekanntes `color` oder `style` wird protokolliert und der Standard verwendet.

### Zwischen den Runden

*wertung*

| Einstellung                | Typ     | Standard                      | Was sie macht                                                                                                                                                                                              |
| -------------------------- | ------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.resets`              | boolean | `false`                       | `true`: Das Rundenende setzt die Karte zurück, wie `resetSays` und die übrigen Reset-Einstellungen es beschreiben, dann beginnt eine neue Runde. `false`: Die Karte wird am Rundenende nicht zurückgesetzt |
| `ends.intermissionSeconds` | int     | `10`                          | Wie lange die Wertung zwischen dem Ende und dem Reset steht                                                                                                                                                |
| `ends.intermissionSays`    | Text    | `Round cooldown {seconds}`    | Jede Sekunde der Pause nach einem Rundenende in der Aktionsleiste gezeigt, `{seconds}` zählt bis zum Reset herunter. Leer zeigt nichts                                                                     |
| `ends.startsSays`          | Text    | `Round starting in {seconds}` | In der Aktionsleiste gezeigt, während die fünf Sekunden nach dem Reset die nächste Runde einleiten, `{seconds}` zählt herunter. Leer zeigt nichts                                                          |

### Die Lobby

*wertung*

Die Einstellungen des Objekts `opens` legen fest, wann eine Runde beginnt und wo die Spieler darauf warten.

| Einstellung        | Typ     | Standard                                           | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------ | ------- | -------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `opens.by`         | Text    | `auto`                                             | `auto` eröffnet die nächste Runde von selbst, fünf Sekunden nach dem Reset. `leader` hält das Spiel stattdessen in einer Lobby: Nach dem Reset, und beim ersten Laden der Welt, wird nichts gewertet und keine Uhr läuft, Seiten können frei betreten und verlassen werden, und die Runde beginnt erst, wenn die Führung einer Seite, oder ein Operator, `/rdpl round start` ausführt, und nicht, solange noch jemand das Welt-Intro liest; dann läuft der Fünf-Sekunden-Zähler, die Ziehungen werden gemacht, und jede Seite kommt an ihren `spawn`. Solange die Welt wartet, bis der Fünf-Sekunden-Zähler endet, bleiben Spieler, wo sie stehen, können nichts abbauen, setzen, benutzen, schlagen oder fallen lassen und nehmen keinen Schaden, wobei ihnen beim Versuch die Wartezeile gezeigt wird, und alles andere Lebende steht still: keine KI, keine Bewegung. Befehle funktionieren weiter, also können Seiten betreten und die Runde gestartet werden |
| `opens.says`       | Text    | `Waiting for {leader} to start the round`          | Mitten auf dem Bildschirm eingeblendet, wie der Willkommensgruß, für jeden Spieler, der nicht führt: wenn er in der Lobby ankommt, nach dem Intro und sobald der Gruß gezeigt wurde; wenn die Lobby nach einer Runde wieder aufgeht; sobald er sich ändert, weil eine Führung kommt oder geht; und wenn er etwas versucht, das die Lobby verweigert. `{leader}` sind die Führungen aller Seiten oder `a leader`, solange niemand führt. Leer zeigt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `opens.leaderSays` | Text    | `Type /rdpl round start`                           | Auf dieselbe Weise und zu denselben Momenten einem Spieler eingeblendet, der eine Seite führt, anstelle von `opens.says`. Leer zeigt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `opens.lobby`      | Text    | keiner                                             | `x,y,z` in der Oberwelt oder `dimension:x,y,z` in einer anderen Welt, etwa `-1:0,64,0`, wo alle warten, solange die Lobby hält: Jeder Spieler und jeder lebende Mob auf einer Seite wird auf einen Ring um diese Stelle gestellt, jeder zur Mitte gewandt, sodass sie einander anstarren. Jeder bekommt einen Bogen, so breit wie er selbst plus zwei Blöcke, sodass sich keiner mit einem anderen überschneidet, und der Ring wächst, wenn mehr ankommen; er wird neu aufgestellt, sobald jemand hinzukommt oder geht. Die Höhe ist der Boden, auf dem sie stehen, gefunden innerhalb von drei Blöcken in beide Richtungen. Spieler und Mobs wechseln direkt in diese Welt und zurück, ohne dass ein Portal gebaut wird. Wenn die Runde beginnt, gehen Spieler an den `spawn` ihrer Seite, und ein Mob, der noch steht, wird zurückgestellt, wo er war, in seiner eigenen Welt                                                                                   |
| `opens.lobbyJoins` | boolean | `false`                                            | `true`: stellt einen Spieler, der mitten in der Runde beitritt, als Zuschauer in die Lobby, bis die Runde endet, statt dorthin, wo er sich abgemeldet hat. `false`: er kehrt dorthin zurück, wo er sich abgemeldet hat. Braucht `opens.lobby`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `opens.joinsSays`  | Text    | `Round is in progress, you can join after it ends` | Was ihm gesagt wird. Leer sagt nichts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

### Eine Runde zurücksetzen

*wertung*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Einstellung             | Typ   | Standard                                                                                  | Was sie macht                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------- | ----- | ----------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | Text  | `none`                                                                                    | Was `/rdpl round reset` für die Führung einer Seite tut, während eine Runde läuft. `now` beendet die Runde sofort und setzt die Karte zurück; `vote` ruft stattdessen eine Abstimmung aus; `none` gibt der Führung kein eigenes Recht, sodass sie wie jeder andere Spieler eine Abstimmung ausruft, wo `players` das erlaubt. Ein Operator setzt immer sofort zurück |
| `reset.players`         | Text  | `none`                                                                                    | `vote` lässt einen Spieler jeder Seite mit `/rdpl round reset` eine Abstimmung ausrufen. `none` überlässt das Zurücksetzen der Führung                                                                                                                                                                                                                               |
| `reset.teams`           | Liste | leer                                                                                      | Die Seiten, deren Spieler eine Abstimmung ausrufen dürfen. Leer sind alle Seiten                                                                                                                                                                                                                                                                                     |
| `reset.passPercent`     | int   | `51`                                                                                      | Der Anteil der Abstimmenden, 1 bis 100, der mit Ja stimmen muss, damit die Runde zurückgesetzt wird. `51` ist mehr als die Hälfte, `100` sind alle                                                                                                                                                                                                                   |
| `reset.voteSeconds`     | int   | `30`                                                                                      | Wie lange eine Abstimmung läuft, mindestens fünf Sekunden. Sie schließt früher, sobald ihr Ausgang feststeht                                                                                                                                                                                                                                                         |
| `reset.cooldownSeconds` | int   | `60`                                                                                      | Wie lange nach einer gescheiterten Abstimmung keine neue ausgerufen werden kann. Eine Führung mit `now` hält das nicht auf                                                                                                                                                                                                                                           |
| `reset.leadSays`        | Text  | `{player} reset the round`                                                                | Allen gesagt, wenn die Runde sofort zurückgesetzt wird, `{player}` ist, wer sie zurückgesetzt hat. Leer sagt nichts                                                                                                                                                                                                                                                  |
| `reset.voteSays`        | Text  | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Allen gesagt, wenn eine Abstimmung ausgerufen wird, `{player}` ist, wer sie ausgerufen hat. Leer sagt nichts                                                                                                                                                                                                                                                         |
| `reset.tallySays`       | Text  | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Jede Sekunde einer Abstimmung in der Aktionsleiste gezeigt, `{seconds}` zählt herunter. Leer zeigt nichts                                                                                                                                                                                                                                                            |
| `reset.passSays`        | Text  | `The vote passed, so the round is reset`                                                  | Allen gesagt, wenn eine Abstimmung durchgeht. Leer sagt nichts                                                                                                                                                                                                                                                                                                       |
| `reset.failSays`        | Text  | `The vote failed, so the round goes on`                                                   | Allen gesagt, wenn eine Abstimmung scheitert. Leer sagt nichts                                                                                                                                                                                                                                                                                                       |

Herzen, die aus der Herzen-Datei eines Packs verdient wurden, überstehen einen Reset normalerweise. Setzt man `keepOnRound` in der Herzen-Datei auf `false` ([Belohnungen für maximale Gesundheit](05-creatures-and-hazards-1.md#belohnungen-für-maximale-gesundheit)), werden die verdienten Zähler und gegessenen Speisen jedes Spielers, der online ist, auf 0 gesetzt, wenn die Runde zurückgesetzt wird, und erneut, wenn die nächste Runde beginnt.

Ein Zurücksetzen bricht die Runde ab, wo sie gerade steht. Die Wertung wird unter `The round was reset` gezeigt, niemand bekommt die Runde zugesprochen, die Pause zählt herunter, und die Karte wird zurückgesetzt, als hätte die Runde mit `ends.resets` geendet, zurück in die Lobby, wo `opens.by` auf `leader` steht. Das geht, ob die Runde je von selbst enden würde oder nicht, aber nicht in der Lobby, nicht während des Countdowns, der eine Runde eröffnet, und nicht, wenn eine Runde vorbei ist und ihr Reset schon kommt; eine dann noch laufende Abstimmung wird verworfen.

Jeder Spieler auf einer Seite, der online ist, stimmt ab, gleich auf welcher Seite, mit `/rdpl round vote yes` oder `no`, und kann seine Stimme ändern, solange sie läuft. Wer die Abstimmung ausruft, hat mit Ja gestimmt, und wer bei Ablauf der Zeit nicht abgestimmt hat, zählt als Nein. In einem Pack mit Seiten ruft ein Spieler ohne Seite weder aus noch stimmt er ab; in einem Pack ohne Seiten tut es jeder Spieler, der online ist. Verwendet wird die erste Wertungsdatei, deren `reset` überhaupt jemanden zurücksetzen lässt.

### Ergebnisse

*wertung*

| Einstellung          | Typ     | Standard                 | Was sie macht                                                                        |
| -------------------- | ------- | ------------------------ | ------------------------------------------------------------------------------------ |
| `results.card`       | boolean | `false`                  | `true`: den Stand als Karte statt als Chat zeigen. `false`: er wird als Chat gezeigt |
| `results.title`      | Text    | der Name und `results`   | Die Überschrift der Karte                                                            |
| `results.icon`       | Text    | leer                     | Ein auf der Karte gezeichneter Gegenstand, z. B. `minecraft:tnt`                     |
| `results.image`      | Text    | leer                     | Ein auf der Karte gezeichnetes Bild statt eines Gegenstands                          |
| `results.background` | Text    | ein dunkles Schiefergrau | Die Hintergrundfarbe der Karte                                                       |
| `results.seconds`    | int     | `8`                      | Wie lange die Karte steht, mindestens eine Sekunde                                   |

### Züge

*wertung*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTypes": ["minecraft:zombie"],
    "mobTags": ["pawn"],
    "starts": ["mypack:your_turn"],
    "ends": ["mypack:turn_over"]
  }
}
```

| Einstellung         | Typ     | Standard | Was sie macht                                                                                                                                                                                                                                                                                                                                  |
| ------------------- | ------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | Text    | `fixed`  | Wer wann zieht, festgelegt zu Beginn jedes Durchgangs. `fixed` behält die Reihenfolge, in der die Seiten zuerst gesehen wurden, `random` mischt jeden Durchgang neu, `lowestFirst` beginnt mit dem niedrigsten Stand in diesem Ziel, und `lastWinner` beginnt mit der Seite, die die letzte Runde gewonnen hat, der Rest in fester Reihenfolge |
| `turns.seconds`     | int     | `60`     | Wie lange ein Zug dauert, mindestens eine Sekunde                                                                                                                                                                                                                                                                                              |
| `turns.gapSeconds`  | int     | `3`      | Eine Pause zwischen den Zügen, in der jede Seite wartet. 0 geht sofort weiter                                                                                                                                                                                                                                                                  |
| `turns.held`        | Text    | `frozen` | Wie ein Spieler auf seinen Zug wartet: `frozen` hält ihn still und lässt ihn nicht schlagen, abbauen, bauen, benutzen oder fallen lassen, wie die Lobby; `spectator` oder `adventure` setzt ihn bis zu seinem Zug in diesen Spielmodus und gibt ihm danach seinen eigenen zurück                                                               |
| `turns.endsAtScore` | int     | `0`      | Die Züge enden, und mit ihnen die Runde, sobald eine Seite diesen Stand im Ziel erreicht. 0 endet nie nach Punkten                                                                                                                                                                                                                             |
| `turns.cycles`      | int     | `0`      | Die Züge enden, und mit ihnen die Runde, nach so vielen Durchgängen, wobei ein Durchgang ein Zug für jede Seite im Spiel ist. 0 läuft, bis etwas anderes die Runde beendet                                                                                                                                                                     |
| `turns.starts`      | Liste   | leer     | Karten-IDs, die den Spielern einer Gruppe gezeigt werden, wenn ihr Zug beginnt. Siehe [Karten](#karten)                                                                                                                                                                                                                                        |
| `turns.ends`        | Liste   | leer     | Karten-IDs, die den Spielern einer Gruppe gezeigt werden, wenn ihr Zug endet                                                                                                                                                                                                                                                                   |
| `turns.mobTags`     | Liste   | leer     | Scoreboard-Tags, die einen Mob ohne Team in die Züge holen, eine Gruppe je Tag                                                                                                                                                                                                                                                                 |
| `turns.skipDead`    | boolean | `false`  | `true`: Eine Seite, deren Spieler tot ist, wird bei den Zügen übersprungen, bis er wiederbelebt wird, statt den Zug zu behalten. `false`: nur ein Spieler, der ausgeschieden oder im Zuschauermodus ist, wird übersprungen                                                                                                                     |
| `turns.mobTypes`    | Liste   | leer     | Entity-IDs, die einen Mob ohne Team in die Züge holen, eine Gruppe je ID. Figuren eines Brettspiels zählen nie als Mobs                                                                                                                                                                                                                        |

`turns` lässt die Seiten abwechselnd ziehen, solange eine Runde läuft. Jedes Team ist eine Seite; ohne Teams ist jeder Spieler eine eigene Seite, und ein Mob in einem Team zieht mit ihm. Während eine Seite am Zug ist, wartet jede andere: ihre Spieler so, wie `held` es sagt, ihre Mobs eingefroren, so wie die Lobby sie festhält. Eine Seite ohne jemanden im Spiel oder mit lauter ausgeschiedenen Spielern wird übersprungen.

Jeder Zug wird im Chat angesagt, und seine Uhr läuft auf der Aktionsleiste herunter. Die Seite am Zug wird bei 10 verbleibenden Sekunden und noch einmal bei 3 im Chat mit einem Klang gewarnt. `/rdplserver game pass` oder ein Rechtsklick mit einem Gegenstand mit `passesTurn` beendet einen Zug früher: Ein Spieler gibt nur den Zug seiner eigenen Seite ab, ein Befehlsblock oder die Konsole den Zug der Seite, die gerade dran ist.

Enden die Züge durch `endsAtScore` oder `cycles`, endet die Runde wie bei jedem anderen Ende: Der Stand wird gezeigt, `awardsTo` und `tiebreak` greifen, und `ends.resets` setzt die Karte zurück. Nur die erste Wertungsdatei mit `turns` lässt ziehen. Die Wortwahl sind die Schlüssel `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` und `noturns`, die `says` einer Würfeldatei ändern kann.

## Raids

*spielmodi*

`<namespace>/raids/*.json`

Der Dateiname ist deine Sache, gelesen wird nur der Ordner, und mehrere Dateien stapeln sich. Jede Datei ist ein Raid.

Ein Raid ist der, den das Spiel ab 1.14 hat, aufgebaut auf den Dörfern, die 1.12.2 schon führt. Er beginnt, wenn ein Spieler mit dem Effekt `omen` in einem Dorf ist: Der Effekt wird entfernt, und für jeden Spieler innerhalb von `reach` um die Dorfmitte erscheint eine Bossleiste. Nach `waveDelay` Ticks trifft die erste Welle auf einem Ring um das Dorf ein und läuft zur Mitte, wobei sie unterwegs Spieler, Dorfbewohner und Eisengolems angreift. Angreifer verletzen einander nie und nehmen einander nie ins Visier, ein verirrter Pfeil oder Hieb zwischen zweien von ihnen bewirkt also nichts. Die Leiste zeigt die Gesundheit, die der Welle bleibt, und zählt die Angreifer, sobald zwei oder weniger übrig sind. Ist eine Welle besiegt, wartet die nächste `waveDelay` Ticks. Ist die letzte Welle besiegt und zwei Sekunden lang nichts zurückgekommen, ist der Raid gewonnen; sind alle Dorfbewohner tot oder ist das Dorf selbst verschwunden, nachdem eine Welle kam, ist er verloren. So oder so zeigt die Leiste das dreißig Sekunden lang, und die passende Funktion läuft als jeder Spieler in Reichweite.

Ein laufender Raid wird mit der Welt gespeichert, und seine Angreifer nehmen ihren Marsch nach dem Neuladen wieder auf. Er endet ohne Ausgang im Modus Friedlich, nach `timeout` Ticks oder wenn keine Stelle um das Dorf eine Welle aufnehmen kann. Ein Dorf zählt erst, wenn ein Dorfbewohner seine Türen gefunden hat, also braucht ein Raid ein Dorf, das das Spiel bemerkt hat. Eine [Umgebung](06-the-world-1.md#umgebungen) kann außerdem Raids nach einer Uhr starten und deren Wellen und Punkte ändern.

Solange eine Welle über dem Dorf ist, laufen seine Dorfbewohner zur nächsten Tür, die das Dorf kennt, nach drinnen und bleiben dort. Angreifer brechen die Holztüren auf ihrem Weg auf, um an sie heranzukommen, zwölf Sekunden pro Tür, auf den Schwierigkeitsgraden Normal und Schwer, solange `mobGriefing` auf `true` steht; Eisentüren halten. Ein Block vom Typ `bell` ist überall, wo er steht, eine Dorfglocke und läutet, wie [Glocken](03-blocks-and-items-1.md#glocken) es beschreibt; das `bell` des Raids nennt jeden anderen Block, der als Glocke läuten soll. Jede Glocke im Dorf läutet, wenn eine Welle eintrifft, und ein genannter Block läutet auch, wenn ein Spieler ihn benutzt: Dorfbewohner im Umkreis von 48 Blöcken verstecken sich fünfzehn Sekunden lang, und Angreifer im Umkreis von 48 Blöcken leuchten drei Sekunden lang. Nichts erzeugt eine Glocke. Ein Pack, das eine will, definiert den Block, setzt ihn in eine NBT-Struktur und platziert diese Struktur im Dorf, als Grundstück oder als Brunnenersatz, damit die Glocke dort steht, wo die Dorfbewohner leben.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "reach": 96,
  "timeout": 48000,
  "bell": "mypack:village_bell",
  "starts": "mypack:raid_begins",
  "onWave": "mypack:raid_wave_cheer",
  "waveLoot": "mypack:wave_reward",
  "when": { "gameMode": "survival" },
  "waves": [
    [ { "entity": "minecraft:vindication_illager", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evocation_illager" }, { "entity": "minecraft:vindication_illager", "count": 4 } ]
  ]
}
```

### Der Raid

*raids*

`starts`, `onWave`, `wins` und `loses` nehmen die Objektform an: `runs` nennt die Funktion, und `scriptFile` oder `script`, `args` und `include` stehen daneben. Die Funktion läuft zuerst, dann das Skript. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Einstellung     | Typ                     | Standard        | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------- | ----------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`      | Liste von Zeichenketten | keins           | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie in jeder Definition                                                                                                                                                                                                                                                                                                                                       |
| `omen`          | Effektname              | keiner, Pflicht | Der Effekt, der den Raid startet, wenn sein Träger in einem Dorf ist. Jeder registrierte Effekt geht, auch ein eigener Trank eines Packs                                                                                                                                                                                                                                                                                                   |
| `name`          | Text                    | `Raid`          | Der Titel der Bossleiste                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `color`         | Text                    | `red`           | Die Farbe der Leiste: `pink`, `blue`, `red`, `green`, `yellow`, `purple` oder `white`                                                                                                                                                                                                                                                                                                                                                      |
| `bossBar`       | Objekt                  | keiner          | Die Bossleiste: `name`, `color`, `style` und `background`, wie bei `bossBar` einer Kreatur. Fehlt `name` oder `color`, gelten `name` und `color` von oben; ein fehlender `style` ist `notched_10`                                                                                                                                                                                                                                          |
| `waves`         | Liste von Wellen        | keine, Pflicht  | Jede Welle ist eine Liste von Gruppen, und die Wellen kommen der Reihe nach                                                                                                                                                                                                                                                                                                                                                                |
| `anywhere`      | boolean                 | `false`         | `true`: das Omen startet diesen Raid auch bei einem Spieler, der in keinem Dorf ist, mit dem Spieler als Mittelpunkt. So ein Raid und einer per `/rdplserver raid` braucht kein Dorf: Er kann nicht verloren gehen, endet nur im Sieg oder nach `timeout` und läutet jede Glocke im Umkreis von 32 Blöcken um die Mitte. Punkte und Beute werden wie bei jedem Raid vergeben. `false`: das Omen startet Raids nur in der Nähe eines Dorfes |
| `waveDelay`     | int                     | `300`           | Ticks vor der ersten Welle und zwischen dem Ende einer Welle und der nächsten                                                                                                                                                                                                                                                                                                                                                              |
| `spawnDistance` | int                     | `32`            | Wie weit von der Dorfmitte eine Welle eintrifft. Zuerst wird das Doppelte versucht, dann dieser Wert, dann das Dorf selbst                                                                                                                                                                                                                                                                                                                 |
| `reach`         | int                     | `96`            | Spieler innerhalb so vieler Blöcke um die Mitte sehen die Leiste, und die Funktion zum Ausgang läuft als sie. Ein Angreifer, der sich sechzehn Blöcke darüber hinaus entfernt, verlässt den Raid                                                                                                                                                                                                                                           |
| `timeout`       | int                     | `48000`         | Ticks, nach denen ein unfertiger Raid ohne Ausgang endet. `0` beendet ihn nie                                                                                                                                                                                                                                                                                                                                                              |
| `sound`         | Geräuschname            | keiner          | Wird jedem Spieler in Reichweite von der Seite vorgespielt, aus der die Welle kommt, sobald sie eintrifft                                                                                                                                                                                                                                                                                                                                  |
| `wins`          | Funktion                | keine           | Läuft als jeder Spieler in Reichweite, wenn der Raid gewonnen ist                                                                                                                                                                                                                                                                                                                                                                          |
| `loses`         | Funktion                | keine           | Läuft als jeder Spieler in Reichweite, wenn der Raid verloren ist                                                                                                                                                                                                                                                                                                                                                                          |
| `points`        | int                     | `0`             | Punkte, die jedem Spieler in Reichweite gutgeschrieben werden, wenn der Raid gewonnen ist, in jedem Ziel, bei dem `points.raid` auf `true` gesetzt ist. Eine Niederlage zahlt nichts                                                                                                                                                                                                                                                       |
| `loot`          | Beutetabelle            | keine           | Eine Beutetabelle, die für jeden Spieler in Reichweite einmal gewürfelt wird, wenn der Raid gewonnen ist. Die Gegenstände landen im Inventar oder fallen vor seine Füße, wenn es voll ist                                                                                                                                                                                                                                                  |
| `bell`          | Blockname oder Liste    | keiner          | Weitere Blöcke, die als Glocke läuten, wenn ein Spieler sie benutzt und immer wenn eine Welle eintrifft. Ein Block vom Typ `bell` läutet, ohne genannt zu sein. Setze ihn über eine NBT-Struktur ins Dorf, denn nichts erzeugt ihn                                                                                                                                                                                                         |
| `starts`        | Funktion                | keins           | Wird für jeden Spieler in Reichweite ausgeführt, wenn der Raid beginnt                                                                                                                                                                                                                                                                                                                                                                     |
| `onWave`        | Funktion                | keine           | Läuft als jeder Spieler in Reichweite, jedes Mal wenn eine Welle eintrifft                                                                                                                                                                                                                                                                                                                                                                 |
| `waveLoot`      | Beutetabelle            | keine           | Eine Loot-Tabelle, die pro Spieler in Reichweite jedes Mal einmal gewürfelt wird, wenn eine Welle eintrifft. Die Items wandern in sein Inventar oder fallen ihm vor die Füße, wenn es voll ist                                                                                                                                                                                                                                             |
| `when`          | Objekt                  | keins           | Die Bedingungen von [When](#when), die für jeden Spieler geprüft werden, wenn ein Raid für ihn allein beginnt. Ein Raid, dessen `when` für einen Spieler fehlschlägt, beginnt bei ihm nicht. Ein Raid, der mit `/rdplserver raid` gestartet wird, überspringt `when`                                                                                                                                                                       |

### Eine Gruppe

*raids*

| Einstellung | Typ                          | Standard        | Was sie macht                                                                                   |
| ----------- | ---------------------------- | --------------- | ----------------------------------------------------------------------------------------------- |
| `entity`    | Entity-Name                  | keiner, Pflicht | Was kommt. Eine Entity-Variante behält ihr ganzes eigenes Verhalten und bekommt den Marsch dazu |
| `count`     | int  oder `{ "min", "max" }` | `1`             | Wie viele kommen                                                                                |

### Raids auf Basen und Spieler

*raids*

Ein Raid kann einer Basis gelten, die ein Spieler gebaut hat, oder dem Spieler selbst, nicht nur einem Dorf. Die Liste `target` nennt die Arten in Prioritätsreihenfolge: Die erste Art, die ein Ziel findet, startet den Raid, und `anywhere` wird immer zuletzt versucht. Eine Raid-Datei, die weder `base` noch `player` aufführt, ignoriert das Objekt `base` und verhält sich wie bisher.

Eine Basis wird aus dem gefunden, was der Spieler getan hat, nicht nur aus Claims. Das Spiel führt pro Welt eine Aufzeichnung über gesetzte Betten und Spawnpunkte, geöffnete Truhen und andere Behälter mit neun oder mehr Plätzen, von Spielern platzierte Blöcke und verbrachte Zeit, je Chunk-Spalte. Benachbarte Chunk-Spalten, die zusammen punkten, bilden einen Cluster, und der Cluster mit dem Bett oder der meisten Zeit des Besitzers ist seine Basis. Seine Punktzahl ist die Summe der unten stehenden Gewichte über den ganzen Cluster, sodass ein einzelnes Bett der ersten Nacht (20) unter dem Standard-`minScore` von 40 bleibt. Platzierte Blöcke zählen nur in einem Chunk, in dem der Spieler geschlafen, eine Truhe geöffnet oder eine Minute verbracht hat. Deckt ein Claim die Basis ab, aus RDPL-Claims oder FTB-Claims, gilt sie als beansprucht: Ein RDPL-Claim nennt außerdem den Besitzer und gibt für jeden beanspruchten Chunk `claim`-Punkte, bis zu 100 Chunks, während ein FTB-Claim die Basis nur als beansprucht markiert und der Spieler, der sie gebaut hat, Besitzer bleibt. Eine Basis mit RDPL-Claims wird auch gefunden, wenn sonst nichts aufgezeichnet wurde. Nur die Basis eines Besitzers oder die eines Team- oder Claim-Mitglieds kann überfallen werden, es sei denn, `share` ist `true`.

Ein Basis-Raid nutzt Mittelpunkt und Radius der Basis statt des Dorfes: Angreifer erscheinen auf Ringen beim Basisradius plus zweimal `spawnDistance` und beim Basisradius plus `spawnDistance`, Glocken innerhalb des Radiusrings, und `reach` entscheidet weiterhin, wer die Leiste sieht. Ein `player`-Raid zentriert sich zu Beginn auf den Spieler und folgt ihm mit `follow`. Ein zweiter Raid startet nie bei einem Besitzer, dessen Raid läuft, auch nicht innerhalb des Basisradius plus 32 Blöcke eines anderen Raids.

Der Raid wird gewonnen wie jeder Raid, wenn die letzte Welle besiegt ist. Er ist verloren, wenn für `loseGrace` Ticks kein Verteidiger innerhalb von `reach` ist, nachdem die erste Welle gekommen ist. Verteidiger sind der Besitzer, wenn er online ist, und die Online-Mitglieder des Teams oder Claims des Besitzers, in der Dimension der Basis, sowie der Zielspieler eines `player`-Raids. Dorfbewohner zählen nicht. Ein verlorener Raid führt `loses` aus und zeigt jedem Verteidiger, der in dieser Dimension online ist, die Karte für den verlorenen Raid, auch wenn keiner innerhalb von `reach` ist. Nur ein gewonnener Raid zahlt `points` und `loot` und führt `wins` aus, und er zahlt Verteidigern innerhalb von `reach`, oder jedem Spieler innerhalb von `reach` mit `rewardAll`. Verlässt der Besitzer das Spiel, entscheidet `onLogoff`: Der Raid hält mit seinen Angreifern, die stehen bleiben, und endet ohne Ausgang nach `logoffGrace` Ticks, oder er läuft weiter, oder er endet sofort. Ein Verteidiger, der innerhalb der Frist zurückkehrt, setzt ihn fort. Das Verlassen der Dimension zählt als abwesend.

Angreifer gehen zuerst auf Verteidiger los, und mit `hostileToAll` auf jeden anderen Spieler, den sie sehen. Sie brechen unbeanspruchte Holztüren auf wie bei einem Dorf-Raid, zwölf Sekunden je Tür, solange `mobGriefing` auf `true` steht; Eisentüren halten. Eine Tür in beanspruchtem Land bleibt geschützt, es sei denn, `breakClaimed` steht auf `allow` und der Claim gehört dem Besitzer des Raids; FTB-Claims bleiben in beiden Fällen geschützt. Andere Blöcke, Falltüren eingeschlossen, brechen nur, wenn sie in `breakable` stehen, und eine offene Falltür wird durchquert.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindication_illager", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

Die Befehlsformen sind `/rdplserver raid <raid>` und `/rdplserver raid <raid> <player>`, die für diesen Spieler der Liste `target` des Raids folgen, `/rdplserver raid <raid> base [player]` und `/rdplserver raid <raid> player <player>`, die die Art erzwingen, und `/rdplserver raid <raid> <x> <y> <z>`, ein Raid um diesen Ort. Die Meldungen sind `rdpl.command.raidstarted` (beginnt im Mittelpunkt), `raidnotarget` (die Liste `target` hat für den Spieler nichts gefunden), `raidnobase` (keine angreifbare Basis und kein angreifbarer Spieler für die erzwungene Art), `raidownerbusy` (auf der Basis dieses Besitzers läuft schon ein Raid) und `raidbusy` (ein anderer Raid läuft nahe dem Ort).

### Schlüssel für das Raid-Ziel

*raids*

| Einstellung | Typ            | Standard           | Was sie macht                                                                                                                                                 |
| ----------- | -------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `target`    | Liste von Text | `["village"]`      | Die Arten, die der Reihe nach versucht werden: `village`, `base` oder `player`. Ein Name, der keines davon ist, fällt weg, und eine leere Liste ist `village` |
| `base`      | Objekt         | alle Standardwerte | Die Regeln für `base`- und `player`-Raids, unten. Wird nur gelesen, wenn `target` eine davon nennt                                                            |

### Schlüssel für die Basis

*raids*

| Einstellung       | Typ                  | Standard    | Was sie macht                                                                                                                                                                        |
| ----------------- | -------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `claims`          | Text                 | `any`       | Welche Basen angreifbar sind: `any`, `unclaimed` oder `claimed`                                                                                                                      |
| `minScore`        | Zahl, 0 oder mehr    | `40`        | Eine Basis mit weniger Punkten ist nicht angreifbar, und ein `base`-Ziel ergibt nichts                                                                                               |
| `fullScore`       | Zahl, 0 oder mehr    | `0`         | Die Punktzahl, ab der die ganze Welliste verwendet wird. Eine niedrigere Punktzahl verringert die Zahl der Angreifer anteilig, mindestens auf einen. `0` schaltet die Skalierung aus |
| `radius`          | int, 16 bis 128      | `48`        | Die Reichweite der Basis in Blöcken. Ein großer Cluster kann sie vergrößern                                                                                                          |
| `weights`         | Objekt               | unten       | Die Punkte, die jedes Signal zur Punktzahl beiträgt                                                                                                                                  |
| `weights.bed`     | Zahl, 0 oder mehr    | `20`        | Ein Bett im Cluster                                                                                                                                                                  |
| `weights.spawn`   | Zahl, 0 oder mehr    | `10`        | Ein Spawnpunkt im Cluster. Ein Bett, das als Spawn gesetzt ist, zählt für beides                                                                                                     |
| `weights.chest`   | Zahl, 0 oder mehr    | `3`         | Jeder geöffnete Behälter mit neun oder mehr Plätzen, bis zu 8 je Chunk-Spalte                                                                                                        |
| `weights.placed`  | Zahl, 0 oder mehr    | `0.05`      | Jeder Block, den ein Spieler platziert hat, bis zu 4000 je Chunk-Spalte                                                                                                              |
| `weights.minutes` | Zahl, 0 oder mehr    | `0.5`       | Jede Minute, die ein Spieler dort verbracht hat, bis zu 60 je Chunk-Spalte. Spieler im Kreativ- oder Zuschauermodus zählen nicht, siehe `creative`                                   |
| `weights.claim`   | Zahl, 0 oder mehr    | `10`        | Jeder Chunk, den der Besitzer mit RDPL-Claims beansprucht, bis zu 100. Ein Gewicht von `0` schaltet dieses Signal aus                                                                |
| `decayDays`       | Zahl, 0 oder mehr    | `0`         | Tage, über die sich das verblasst, was eine Chunk-Spalte aufgezeichnet hat, bis es nichts mehr ist. `0` verblasst nie                                                                |
| `cellFloor`       | Zahl                 | `1`         | Eine Chunk-Spalte mit diesem Wert oder weniger tritt nie einem Cluster bei                                                                                                           |
| `cellCap`         | int, 100 oder mehr   | `20000`     | Wie viele Chunk-Spalten die Aufzeichnung behält. Am Limit werden die ältesten, am niedrigsten bewerteten entfernt                                                                    |
| `creative`        | boolean              | `false`     | `true`: Zeit zählt, die Spieler im Kreativmodus verbracht haben. `false`: Sie zählt nicht                                                                                            |
| `chance`          | Zahl, 0 bis 1        | `1`         | Die Chance, dass eine [Umgebung](06-the-world-1.md#umgebungen)-Raid-Uhr den Raid startet, wenn er fällig ist. Ein Omen oder ein Befehl startet ihn immer                             |
| `rollEvery`       | int, 20 oder mehr    | `6000`      | Ticks, bevor ein Spieler, dessen Wurf fehlschlug, erneut gewürfelt wird                                                                                                              |
| `cooldown`        | int, 0 oder mehr     | `0`         | Ticks, nachdem ein Raid auf einem Besitzer endete, bevor ein anderer auf ihm starten kann. `0` heißt keine                                                                           |
| `onlineOnly`      | boolean              | `true`      | `true`: ein Raid startet nur, solange der Besitzer oder ein Mitglied online ist. `false`: ein Raid startet unabhängig davon, ob jemand online ist                                    |
| `share`           | boolean              | `false`     | Bei `false` kann ein Spieler nur eine Basis angreifen, die ihm gehört oder in der er Mitglied ist. Bei `true` wird die Basis in seiner Nähe angegriffen, wem sie auch gehört         |
| `loss`            | Text                 | `defenders` | `defenders` verliert den Raid, wenn für `loseGrace` kein Verteidiger in Reichweite ist. `none` verliert ihn nie, er endet also nur mit einem Sieg oder bei `timeout`                 |
| `loseGrace`       | int, 20 oder mehr    | `600`       | Ticks ohne Verteidiger in Reichweite, nach der ersten Welle, bevor der Raid verloren ist                                                                                             |
| `rewardAll`       | boolean              | `false`     | `true`: `points` und `loot` gehen an jeden Spieler in Reichweite und nicht nur an die Verteidiger. `false`: sie gehen nur an die Verteidiger                                         |
| `onLogoff`        | Text                 | `pause`     | Wenn kein Verteidiger online ist: `pause` hält den Raid für `logoffGrace`, `continue` lässt ihn weiterlaufen, `end` beendet ihn sofort. Ein Stopp zahlt nichts und führt nichts aus  |
| `logoffGrace`     | int, 20 oder mehr    | `1200`      | Ticks, die ein angehaltener Raid auf einen Verteidiger wartet, bevor er endet                                                                                                        |
| `follow`          | boolean              | `true`      | `true`: Bei einem `player`-Raid bewegt sich der Mittelpunkt des Raids mit dem Spieler. `false`: Der Mittelpunkt bleibt, wo er gesetzt wurde                                          |
| `hostileToAll`    | boolean              | `true`      | `true`: Angreifer greifen auch Spieler an, die keine Verteidiger sind, wenn sie diese sehen. `false`: Angreifer greifen nur Verteidiger an                                           |
| `insideSpawn`     | boolean              | `false`     | `true`: fügt einen letzten Versuch hinzu, eine Welle im Mittelpunkt zu erzeugen, wenn beide Ringe keinen Platz finden. `false`: es wird kein solcher Versuch unternommen             |
| `breakClaimed`    | Text                 | `protect`   | `protect` lässt Türen in beanspruchtem Land stehen. `allow` lässt Angreifer sie dort brechen, wo der Claim dem Besitzer des Raids gehört, weiterhin abhängig von `mobGriefing`       |
| `breakable`       | Liste von Blocknamen | keiner      | Blöcke, die Angreifer außer Holztüren brechen. Eine offene Falltür wird nicht gebrochen. Ein Name, den nichts registriert, fällt weg                                                 |

---

## Karten

*spielmodi*

`<namespace>/cards/*.json`

Der Dateiname ist deine Sache, gelesen wird nur der Ordner, und mehrere Dateien stapeln sich. Jede Datei ist eine Regel, und ihre ID ist `<namespace>:<Dateiname>`. Eine Regel wartet auf einen Auslöser, prüft ihr `when` und zeigt ihrem Publikum eine Karte; dazu kann sie eine Funktion ausführen. Auf dem Client muss nichts liegen: Ein Spieler ohne den Mod bekommt eine Eckkarte als Chatzeilen und eine Mittelkarte als Titel.

Jede Meldung, die dieser Mod selbst ausgibt, ist eine eingebaute Regel, unten aufgelistet. Ein Pack ändert eine davon, indem es eine Datei mit dieser ID schreibt, `rdpl/cards/<name>.json`, die keinen Auslöser braucht: Was sie weglässt, bleibt wie heute, und `{text}` steht für die Meldung, die der Mod ausgegeben hätte. Ein Pack, das keine davon schreibt, sieht jede Meldung wie bisher.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#SANDY"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": {
    "timeFrom": 0,
    "timeTo": 12000,
    "dayAtLeast": 3,
    "advancement": "minecraft:story/mine_stone",
    "gameMode": "survival",
    "team": "miners",
    "objective": "kills",
    "scoreAtLeast": 5
  },
  "repeat": "once_per_player",
  "audience": "dimension",
  "runs": "mypack:desert_entered"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30
}
```

Die zweite Datei, gespeichert als `rdpl/cards/gate_blocked.json`, macht aus der roten Zeile in der Aktionsleiste, die ein geschlossenes Tor zeigt, eine Karte mit Symbol und zweiter Zeile und zeigt sie höchstens alle dreißig Sekunden.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

Die dritte begrüßt einen Spieler beim ersten Betreten mit einer Karte in der Bildschirmmitte ohne Tafel dahinter, nur mit dem Text und seinem Schatten, in der eigenen Schrift des Packs.

### Auslöser

*karten*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

```json
{
  "trigger": "consume",
  "item": "minecraft:golden_apple",
  "title": "Schmeckt wie das Mittagessen eines Königs"
}
```

```json
{
  "trigger": "gate_refused",
  "gate": "mypack:ember",
  "title": "Das Glut-Tor bleibt verschlossen"
}
```

`login` läuft bei jeder Anmeldung, `first_join` nur bei der ersten. Der Befehl `/rdplserver card mypack:found Steve item=Ruby value=50` zeigt die zweite Karte, in der `{item}` und `{value}` aus den `key=value`-Paaren gefüllt werden.

| Auslöser             | Braucht                         | Löst aus, wenn                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nichts                          | `/rdplserver card <Regel> [Spieler]` ausgeführt wird. Der Befehl übergeht `when`, `repeat` und `cooldown` und führt `runs` trotzdem aus. So lässt sich jede Regel zeigen, egal mit welchem Auslöser                                                                                                                                                                                                                                                                                                                             |
| `first_join`         | nichts                          | Ein Spieler die Welt zum ersten Mal betritt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `login`              | nichts                          | Ein Spieler meldet sich an, jedes Mal und nicht nur beim ersten Mal. `runs` läuft wie bei jedem anderen Auslöser                                                                                                                                                                                                                                                                                                                                                                                                                |
| `dimension_enter`    | `dimension`                     | Ein Spieler in dieser Dimension ankommt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `biome_enter`        | `biomes`                        | Ein Spieler von anderswo in eines dieser Biome geht                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structure_enter`    | `structures`                    | Ein Spieler geht von draußen in eine dieser Strukturen oder einen Dorfplot `plot:<id>` hinein                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cave_region_enter`  | `caveRegions`                   | Ein Spieler geht von draußen in eine dieser Höhlenregionen hinein                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `advancement`        | `advancement`                   | Ein Spieler diesen Fortschritt erreicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `time_of_day`        | `time`                          | Die Tagesuhr diesen Tick passiert, `0` bis `23999` auf derselben Skala wie `time.windows`, umgerechnet auf die `dayLength` der Dimension, während Spieler in der Dimension sind. Eine Dimension mit `fixedTime` löst ihn nie aus. Eine per Befehl oder Bett verstellte Uhr zählt nicht                                                                                                                                                                                                                                          |
| `day`                | nichts oder `day`               | In der Dimension ein neuer Tag beginnt; mit `day` nur an diesem Tag                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `craft`              | `item`                          | Ein Spieler diesen Gegenstand herstellt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pickup`             | `item`                          | Ein Spieler diesen Gegenstand aufhebt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `consume`            | `item`                          | Ein Spieler beendet die Benutzung dieses Items, etwa Essen, Trinken oder das Austrinken eines Trankes                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `use`                | `item`                          | Ein Spieler führt einen Rechtsklick mit diesem Item in der Hand aus, in der Luft oder auf einen Block. Ein Klick auf einen Block kann es zweimal auslösen, einmal für den Block und einmal für das Item                                                                                                                                                                                                                                                                                                                         |
| `smelt`              | `item`                          | Ein Spieler nimmt dieses Item aus einem Ofen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `toss`               | `item`                          | Ein Spieler lässt dieses Item fallen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `harvest`            | nichts, oder `item`             | Ein Spieler erntet eine reife Pflanze per Rechtsklick, siehe Rechtsklick-Ernte. Mit `item` nur das Item dieser Pflanze, etwa `minecraft:wheat`                                                                                                                                                                                                                                                                                                                                                                                  |
| `trade`              | nichts, oder `item`             | Ein Spieler schließt einen Handel mit einem Dorfbewohner ab. Mit `item` nur ein Handel, der dieses Item gibt                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `eat`                | nichts, oder `item`             | Ein Spieler beendet das Essen von Nahrung. Mit `item` nur diese Nahrung                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `carry`              | nichts, oder `item`             | Ein Spieler hebt einen Block oder Mob nach den Tragregeln auf oder setzt ihn ab. `change` legt fest, welches: `enter` (der Standard) fürs Aufheben, `leave` fürs Absetzen, `both` für beides. Mit `item` nur ein Block dieses Items; ein getragener Mob hat keins                                                                                                                                                                                                                                                               |
| `player_hurt_entity` | nichts, oder `entity`, `rank`   | Ein Spieler verletzt ein lebendes Wesen; angezeigt wird es diesem Spieler. Mit `entity` nur dieses Wesen oder diese Art; mit `rank` nur ein Mob dieses Rangs. Es feuert bei jedem Angriff, der nicht durch Unverwundbarkeit blockiert wird, daher `cooldown` oder `repeat` verwenden, damit es sich nicht wiederholt                                                                                                                                                                                                            |
| `entity_hurt_player` | nichts, oder `entity`, `rank`   | Eine Entity verletzt einen Spieler; angezeigt wird es dem verletzten Spieler. `entity` und `rank` beschreiben den Angreifer. Dieselben Regeln zur Wiederholung gelten                                                                                                                                                                                                                                                                                                                                                           |
| `kill`               | `entity` oder `entities`        | Ein Spieler tötet eines dieser Wesen oder das `count`-te davon. `killedBy` wird dafür nicht gelesen. `damageType` und `rank` engen es ein, und `at` legt fest, wo `when` beurteilt wird                                                                                                                                                                                                                                                                                                                                         |
| `raid_won`           | nichts oder `raid`              | Ein Raid wird gewonnen, einmal für jeden Spieler in Reichweite. Mit `raid` löst nur dieser Raid aus                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `raid_lost`          | nichts oder `raid`              | Ein Raid geht verloren, einmal für jeden Spieler in Reichweite. Mit `raid` löst nur dieser Raid aus                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `raid_start`         | nichts, oder `raid`             | Ein Raid beginnt, einmal für jeden Spieler in Reichweite. Mit `raid` löst nur dieser Raid es aus                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `raid_wave`          | nichts, oder `raid`             | Eine Welle eines Raids trifft ein, einmal für jeden Spieler in Reichweite. Mit `raid` löst nur dieser Raid es aus                                                                                                                                                                                                                                                                                                                                                                                                               |
| `dialog_pick`        | nichts, oder `dialog`           | Ein Spieler wählt eine Antwort in einem Dialog; angezeigt wird es diesem Spieler. Mit `dialog` löst nur eine Wahl in diesem Dialog es aus                                                                                                                                                                                                                                                                                                                                                                                       |
| `data_change`        | nichts, oder `data`             | Ein synchronisierter Wert ändert sich; angezeigt wird es jedem Online-Spieler, den er erreicht: dem Spieler bei dem Wert eines Spielers, den Online-Mitgliedern eines Teams bei dem Wert eines Teams, jedem Online-Spieler bei dem Wert der Welt. Mit `data` löst nur eine Änderung dieses Wertes es aus. Es feuert am Ende des Ticks, in dem die Änderung erfolgt, nach der übrigen Arbeit dieses Ticks, sodass eine Regel, deren `sets` den beobachteten Wert ändert, auf dem nächsten Tick erneut feuert, nie im selben Tick |
| `respawn`            | nichts                          | Ein Spieler nach dem Tod wieder erscheint                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `death`              | nichts, oder `killedBy`, `rank` | Ein Spieler stirbt. Mit `killedBy` nur ein Tod, der durch eines dieser Wesen verursacht wird; mit `rank` nur einer, der durch einen Mob dieses Rangs verursacht wird                                                                                                                                                                                                                                                                                                                                                            |
| `y_level`            | `below` oder `above`            | Ein Spieler unter oder über diese Höhe kommt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `play_time`          | `minutes`                       | Die Spielzeit eines Spielers in der Welt so viele Minuten erreicht, gezählt ab dem Schließen des Welt-Intros, oder ab dem Beitritt, wenn ihm kein Intro gezeigt wird                                                                                                                                                                                                                                                                                                                                                            |
| `roll`               | nichts oder `roll`              | Ein Spieler würfelt mit `/rdplserver game` oder mit einem Gegenstand mit `rolls`. Mit `roll` löst nur dieser Wurf aus, und `atLeast` und `atMost` begrenzen die Summe                                                                                                                                                                                                                                                                                                                                                           |
| `order_done`         | nichts oder `order`             | Ein Arbeitsauftrag ist erfüllt, einmal für jeden Spieler, den er belohnt. Mit `order` löst nur ein Auftrag mit diesem `sign`-Wort aus                                                                                                                                                                                                                                                                                                                                                                                           |
| `downed`             | nichts                          | Ein Mitglied einer Seite mit `down` geht zu Boden, statt zu sterben                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `revived`            | nichts                          | Ein Teamkamerad belebt einen niedergestreckten Spieler wieder. Die Karte geht an den Wiederbelebten                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `score`              | `objective`                     | Der Punktestand eines Spielers in diesem Ziel `score` erreicht                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway_activate`   | nichts                          | Ein Spieler aktiviert ein Wegportal per Rechtsklick. `portway` oder `network` beschränkt es auf eines                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway_travel`     | nichts                          | Eine Reise hat alle Prüfungen bestanden und steht bevor, noch bevor sich der Spieler bewegt                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `portway_arrive`     | nichts                          | Ein Spieler ist per Wegportal angekommen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `portway_refused`    | nichts                          | Ein Wegportal oder Reisegegenstand weist einen Spieler ab. `reason` nennt den Grund                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway_paid`       | nichts                          | Eine Reise hat einen Preis gekostet, der nicht null war                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `portway_forget`     | nichts                          | Ein Ziel verlässt die Liste eines Spielers, weil er es vergessen hat, ein Befehl es entfernt hat oder das Wegportal verschwunden war                                                                                                                                                                                                                                                                                                                                                                                            |
| `portway_bind`       | nichts                          | Ein Spieler bindet einen Reisegegenstand an ein Wegportal                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `rocket_launch`      | nichts, oder `entity`           | Eine Rakete (Galacticraft, Extra Planets oder GalaxySpace) startet einmal ins All: ein Flug mit dem Startcontroller (zu einer anderen oder derselben Dimension), den kein Gate, keine Stufenprüfung und kein Skript umgekehrt hat, oder ein Flug zur Planetenkarte. Angezeigt wird es jedem Spieler an Bord; eine unbemannte Rakete zeigt nichts. Mit `entity` nur diese Rakete                                                                                                                                                 |
| `rocket_land`        | nichts, oder `entity`           | Eine Rakete (Galacticraft, ExtraPlanets oder GalaxySpace) landet nach einem Flug auf einem Landeplatz; angezeigt wird es jedem Spieler an Bord. Eine Rakete, die nur auf einen Landeplatz gesetzt oder mit der Welt geladen wird, löst es nicht aus                                                                                                                                                                                                                                                                             |
| `portal_lit`         | nichts, oder `portal`           | Ein Spieler entzündet einen Dimensionsportalrahmen mit seinem Zünder. `portal` begrenzt es auf den Portalblock mit dieser ID. Entzünden durch eine Flüssigkeit hat keinen Spieler, daher zeigt es keine Karte                                                                                                                                                                                                                                                                                                                   |
| `portal_travel`      | nichts, oder `portal`           | Ein Spieler will gleich durch einen Dimensionsportalblock reisen, bevor sich die Dimension ändert                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `gate_unlock`        | nichts, oder `gate`             | Ein Gate öffnet sich für einen Spieler, durch eine Karte, einen Befehl, ein Item oder ein Skript. `gate` begrenzt es auf ein Gate, nach Schlüssel oder nach Dateiname                                                                                                                                                                                                                                                                                                                                                           |
| `gate_refused`       | nichts, oder `gate`             | Ein Gate weist einen Spieler zurück                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `gate_spent`         | nichts, oder `gate`             | Das Zeitbudget eines Spielers in einem Gate ist aufgebraucht, oder er versucht einzutreten, nachdem es aufgebraucht war. Siehe `stayMinutes`                                                                                                                                                                                                                                                                                                                                                                                    |
| `hearts_change`      | nichts, `reward` oder `loss`    | Einem Spieler wird eine Herzbelohnung oder ein Herzverlust gewährt. `reward` passt zur `id` des Eintrags, `loss` ist `true` bei einem Verlust und `false` bei einer Belohnung                                                                                                                                                                                                                                                                                                                                                   |
| `exposure_level`     | nichts oder `exposure`          | Die Stufe eines Spielers in einer Gefahr ändert sich, nach oben oder unten. Mit `exposure` nur für diese Gefahr, mit `level` nur bei einer Änderung, die diese Stufe erreicht. Die erste Prüfung nach dem Beitritt löst sie nie aus                                                                                                                                                                                                                                                                                             |
| `round_start`        | nichts                          | Eine Runde beginnt nach dem Countdown: einmal für jeden Spieler oder einmal für die `audience`. Sie folgt auf einen Reset ebenso wie auf `/rdplserver round start`                                                                                                                                                                                                                                                                                                                                                              |
| `round_end`          | nichts                          | Eine Runde endet, aus welchem Grund auch immer, nachdem ihre Endstände feststehen: einmal für jeden Spieler online oder einmal für die `audience`. `objective` begrenzt es auf die Runde einer Punktedatei. `{winner}` enthält den Anzeigenamen der Seite oder des Spielers, der allein an der Spitze des Ziels dieser Punktedatei steht, und ist leer, wenn der Spitzenwert unentschieden ist (ein `tiebreak`-Unentschieden füllt es nicht aus), wenn niemand gepunktet hat oder wenn die Runde zurückgesetzt wurde            |
| `team_joined`        | nichts oder `team`              | Ein Spieler tritt einem Team des Packs bei, durch eine Auswahl (auch durch Losen), eine Abstimmung oder einen Befehl. `team` begrenzt es auf eine Team-ID. `{team}` und `{teamName}` enthalten das beigetretene Team                                                                                                                                                                                                                                                                                                            |
| `team_left`          | nichts oder `team`              | Ein Spieler verlässt ein Team, wechselt in ein anderes oder wird aus einem ausgelosten Team entlassen, wenn die Auslosung wiederholt wird. `team` begrenzt es auf das verlassene Team. `{team}` und `{teamName}` enthalten das verlassene Team                                                                                                                                                                                                                                                                                  |
| `turn_start`         | nichts, `group` oder `team`     | Ein Zug beginnt und wird jedem Spieler der Gruppe angezeigt, die am Zug ist. `group` begrenzt ihn auf eine Gruppe (eine Team-ID, ein Mob-Tag oder eine Mob-Entity-ID), `team` auf Spieler in einem Scoreboard-Team                                                                                                                                                                                                                                                                                                              |
| `board_won`          | nichts oder `game`              | Ein Brettspiel endet mit einem Sieger und wird jedem Spieler online angezeigt, der die siegende Seite hält. Mit `game` löst nur diese Spieldatei es aus                                                                                                                                                                                                                                                                                                                                                                         |
| `board_lost`         | nichts oder `game`              | Ein Brettspiel endet mit einem Sieger und wird jedem Spieler online angezeigt, der die verlierende Seite hält. Mit `game` löst nur diese Spieldatei es aus                                                                                                                                                                                                                                                                                                                                                                      |
| `board_drawn`        | nichts oder `game`              | Ein Brettspiel endet unentschieden und wird jedem Spieler online angezeigt, der eine der beiden Seiten hält. Mit `game` löst nur diese Spieldatei es aus                                                                                                                                                                                                                                                                                                                                                                        |
| `board_move`         | nichts oder `game`              | Ein Zug wird auf einem Brettspiel gespielt und wird jedem Spieler online angezeigt, der die ziehende Seite hält. Ein Zug des Computers wird niemandem angezeigt. Mit `game` löst nur diese Spieldatei es aus                                                                                                                                                                                                                                                                                                                    |
| `turn_end`           | nichts, `group` oder `team`     | Ein Zug endet, ob er abgelaufen ist, übergeben wurde oder die Gruppe leer zurückließ, und wird jedem Spieler der Gruppe angezeigt, die am Zug war. Filtert wie `turn_start`                                                                                                                                                                                                                                                                                                                                                     |
| `environment_change` | nichts oder `environment`       | Eine Umgebung wird in einer Dimension aktiv, durch einen Befehl oder eine Jahreszeit, oder `default` kehrt zurück: einmal für jeden Spieler dort oder einmal für die `audience`. Mit `environment` nur diese Umgebung. Mit `change` auf `leave` löst es aus, wenn eine Umgebung stattdessen abgeschaltet wird, und `both` löst bei beidem aus. Das Laden einer gespeicherten Welt löst es nie aus                                                                                                                               |
| `structure_respawn`  | nichts oder `structures`        | Eine wiederkehrende Struktur setzt sich zurück. Wird jedem Spieler innerhalb von `radius` Blöcken um ihren Ursprung angezeigt, standardmäßig `32`. Mit `structures` nur diese Strukturen, nach Schlüssel                                                                                                                                                                                                                                                                                                                        |
| `worn`               | `when.worn`                     | Kein Moment, sondern ein Messwert: Solange ein Spieler den Gegenstand `when.worn` trägt, wird ihm die Karte alle `every` Ticks erneut gezeigt. Siehe unten. Eine Regel ohne `when.worn` wird übersprungen, und das Log sagt es                                                                                                                                                                                                                                                                                                  |

Eine Karte `hearts_change` löst aus, nachdem eine Herzbelohnung oder ein Herzverlust gewährt wurde:

```json
{
  "trigger": "hearts_change",
  "reward": "nether_brave",
  "loss": false,
  "title": "Ein stärkeres Herz"
}
```

Eine Karte `rocket_land` löst aus, wenn eine Rakete auf einem Landeplatz landet:

```json
{
  "trigger": "rocket_land",
  "entity": "galacticraftcore:rocket_t1",
  "title": "Willkommen zurück auf dem Boden"
}
```

Die Gefahrenstufen werden bei jedem Scan gelesen, daher löst eine `exposure_level`-Karte innerhalb des `scanInterval` der Gefahr nach der Änderung aus.

Biom, Struktur, Höhe, Spielzeit und Punktestand werden einmal pro Sekunde für jeden Spieler geprüft und lösen beim Wechsel von draußen nach drinnen aus, nie bei der ersten Prüfung nach dem Beitritt. Eine `time_of_day`- oder `day`-Regel, deren Publikum nicht `player` ist, löst einmal für die Dimension aus statt einmal für jeden Spieler darin.

Eine Karte, die auslöst, während ein Spieler das Welt-Intro noch offen hat, wartet und erscheint, sobald das Intro geschlossen wird, gleich welcher Auslöser, auch `command`. Verlässt der Spieler die Welt vorher, verfällt sie.

Eine `worn`-Regel ist ein Messwert, etwa für eine Haltbarkeitsanzeige oder eine Statuszeile. Alle `every` Ticks prüft sie jeden Spieler, und bei einem, der den Gegenstand `when.worn` trägt, zeigt sie die Karte nur diesem Spieler, unabhängig vom `audience`. Solange der Spieler das Welt-Intro offen hat, zeigt sie nichts. Der Rest von `when` und `dimension` muss weiterhin gelten. `repeat` und `cooldown` haben bei einem Messwert keine Bedeutung, und das Log warnt, wenn sie gesetzt sind; `sets` und `runs` laufen bei jeder Aktualisierung. Getragen heißt in einem Rüstungsplatz oder, wenn Baubles installiert ist, in einem Baubles-Platz. Der Text der Karte kann `{worn}` verwenden, den Namen des Gegenstands, `{percent}`, die übrige Haltbarkeit von 0 bis 100, `{left}`, die übrigen Nutzungen, `{max}`, die volle Haltbarkeit, und `{bar}`, eine Anzeige aus zehn Zeichen `|` für das, was übrig ist, und `.` für das, was verbraucht ist. Ein Gegenstand ohne Haltbarkeit zeigt 100 Prozent, 0 für `{left}` und `{max}` und eine volle Leiste. Mit `style` `bar` ersetzt sich die Zeile in der Aktionsleiste selbst.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Auslöser-Einstellungen

*karten*

`<namespace>/cards/*.json`

```json
{
  "trigger": "score",
  "dimension": "the_nether",
  "structures": ["Fortress", "plot:mypack:smithy"],
  "radius": 48,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "entities": ["#monster", "team:Red", "tag:boss"],
  "killedBy": ["minecraft:skeleton", "tag:boss"],
  "includeVariants": true,
  "at": "victim",
  "damageType": ["arrow", "fireworks"],
  "count": 5,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 20,
  "above": 80,
  "time": 6000,
  "day": 3,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "radiation",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Einstellung          | Typ                                    | Standard        | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                        |
| -------------------- | -------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trigger`            | Text                                   | keiner, Pflicht | Einer der Auslöser oben. Eine eingebaute Regel nimmt keinen                                                                                                                                                                                                                                                                                                                                                                          |
| `dimension`          | Text                                   | keine           | Eine Dimensions-ID wie `-1` oder ihr Name wie `the_nether`. Bei `dimension_enter` ist es die betretene; bei jedem anderen Auslöser beschränkt sie die Regel auf Spieler in dieser Dimension                                                                                                                                                                                                                                          |
| `biomes`             | Liste                                  | keine           | Biomnamen wie `minecraft:desert`, oder `#TYP` für einen Forge-Biomtyp wie `#SNOWY`                                                                                                                                                                                                                                                                                                                                                   |
| `structures`         | Liste                                  | keine           | `Village`, `Temple`, `Mansion`, `Monument`, `Mineshaft`, `Stronghold`, `Fortress` oder `EndCity`, oder der Name einer Struktur, die ein Pack über `structures` setzt; sie zählt im Umkreis von `radius` um den Ort, an dem sie gesetzt wurde. `plot:<id>` ist ein Dorfgrundstück eines Packs, etwa `plot:mypack:smithy`, und zählt, solange der Spieler auf der Fläche dieses Grundstücks steht; `radius` wird dabei nicht verwendet |
| `radius`             | int                                    | `32`            | Wie nah als drinnen in einer eigenen Struktur eines Packs zählt                                                                                                                                                                                                                                                                                                                                                                      |
| `caveRegions`        | Liste                                  | keine           | Namen von Höhlenregionen wie `mypack:glowdeep` für `cave_region_enter`. Ein Name ohne Namespace übernimmt den der Regel                                                                                                                                                                                                                                                                                                              |
| `advancement`        | Text                                   | keiner          | Die ID des Fortschritts                                                                                                                                                                                                                                                                                                                                                                                                              |
| `item`               | Text                                   | keiner          | Der Gegenstand, geschrieben wie sonst im Pack, etwa `minecraft:diamond_sword`                                                                                                                                                                                                                                                                                                                                                        |
| `entity`             | Text                                   | keine           | Die ID des Wesens, etwa `minecraft:zombie`. Bei `rocket_launch` und `rocket_land` ist es die ID der Rakete, etwa `galacticraftcore:rocket_t1`. Bei `player_hurt_entity` und `entity_hurt_player` ist es optional und nimmt auch `#monster`, `#creature`, `#ambient` und `#water_creature`                                                                                                                                            |
| `count`              | int                                    | `1`             | Für `kill`: wie viele Tötungen es braucht. Die Zählung beginnt neu, sobald die Regel auslöst                                                                                                                                                                                                                                                                                                                                         |
| `rank`               | Text                                   | keine           | Für `kill`, `player_hurt_entity` und `entity_hurt_player`: Es zählt nur ein Mob, der diesen Mob-Rang gewürfelt hat. Ein bloßer Name bekommt den Namespace der Karte                                                                                                                                                                                                                                                                  |
| `entities`           | Liste                                  | keine           | Für `kill`: weitere Entities, zusätzlich zu `entity`. Jede ist eine ID, eine Art (`#monster`, `#creature`, `#ambient`, `#water_creature`), `team:<team>` für ein Mitglied eines Scoreboard-Teams oder `tag:<tag>` für eine Entity mit diesem Befehls-Tag. `entity` nimmt dieselben Formen. Eine Regel, deren `entity` und `entities` nichts Brauchbares ergeben, wird übersprungen, und das Log meldet es                            |
| `killedBy`           | Text oder Liste                        | keine           | Bei `death`: Der Töter muss einer davon sein, geschrieben wie bei `entities`. Eine Regel, die ihn nennt, aber nichts Brauchbares angibt, wird übersprungen, und das Protokoll meldet es                                                                                                                                                                                                                                              |
| `includeVariants`    | boolean                                | `false`         | `true`: Eine Entity-Variante zählt als das Vanilla- oder Mod-Wesen, auf dem sie beruht, in `entity`, `entities` und `killedBy`. `false`: Nur die genaue ID zählt                                                                                                                                                                                                                                                                     |
| `at`                 | Text                                   | `killer`        | Für `kill`: `killer` prüft `when` dort, wo der Spieler steht, `victim` dort, wo das Wesen starb                                                                                                                                                                                                                                                                                                                                      |
| `damageType`         | Text oder Liste                        | keine           | Für `kill`: Es zählt nur ein Kill durch eine dieser Schadensquellen, etwa `arrow` oder `fireworks`                                                                                                                                                                                                                                                                                                                                   |
| `raid`               | Text                                   | keiner          | Für `raid_won` und `raid_lost`: der Registry-Schlüssel des Raids. Leer heißt jeder Raid                                                                                                                                                                                                                                                                                                                                              |
| `below`, `above`     | int                                    | keine           | Für `y_level`: die Höhe, unter oder über die es geht                                                                                                                                                                                                                                                                                                                                                                                 |
| `time`               | int                                    | `0`             | Für `time_of_day`: der Tick des Tages                                                                                                                                                                                                                                                                                                                                                                                                |
| `day`                | int                                    | keiner          | Für `day`: der eine Tag, an dem sie auslöst. Ohne ihn jeden Tag                                                                                                                                                                                                                                                                                                                                                                      |
| `minutes`            | int                                    | keine           | Für `play_time`                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `roll`               | Text                                   | keiner          | Für `roll`: `coin`, eine Schreibweise wie `2d6` (`d6` und `1d6` sind gleich) oder der Name eines Würfels oder Decks aus einem Pack. Ohne Angabe löst jeder Wurf die Regel aus                                                                                                                                                                                                                                                        |
| `drew`               | Text                                   | keine           | Bei `roll`: der Text der Karte, die ein Kartenzug aufgedeckt haben muss, genau so, wie das Deck ihn auflistet. Ohne ihn löst jede Karte und jeder Wurf, der kein Kartenzug ist, die Regel aus. Mit ihm löst nur ein Zug dieser Karte aus                                                                                                                                                                                             |
| `order`              | Text                                   | keiner          | Für `order_done`: das `sign`-Wort des Auftrags. Ohne Angabe löst jeder erfüllte Auftrag die Regel aus                                                                                                                                                                                                                                                                                                                                |
| `reward`             | Text                                   | keine           | Bei `hearts_change`: die `id` der Herzbelohnung oder des Herzverlusts. Ohne sie löst jede Gewährung die Regel aus                                                                                                                                                                                                                                                                                                                    |
| `loss`               | true oder false                        | keine           | Für `hearts_change`: `true` löst nur bei einem Verlust aus, `false` nur bei einer Belohnung. Ohne Angabe lösen beide aus                                                                                                                                                                                                                                                                                                             |
| `exposure`           | Text                                   | keiner          | Für `exposure_level`: der Dateiname der Gefahr unter `exposures`. Ohne Angabe löst jede Gefahr die Regel aus                                                                                                                                                                                                                                                                                                                         |
| `level`              | int                                    | keiner          | Für `exposure_level`: nur auslösen, wenn die Stufe des Spielers genau diese wird; `0` bedeutet nicht mehr ausgesetzt. Ohne Angabe löst jede Änderung aus                                                                                                                                                                                                                                                                             |
| `environment`        | Text                                   | keiner          | Für `environment_change`: der Name der Umgebung, die aktiv wurde, etwa `night`, oder `default`. Ohne Angabe löst jede Umgebung, die aktiv wird, die Regel aus                                                                                                                                                                                                                                                                        |
| `change`             | Text                                   | `enter`         | Bei `environment_change`: `enter` löst aus, wenn eine Umgebung angeht, `leave`, wenn eine ausgeht, `both` bei beidem                                                                                                                                                                                                                                                                                                                 |
| `atLeast`, `atMost`  | int                                    | keiner          | Für `roll`: die kleinste und die größte Summe, die die Regel auslöst. Eine Münze zählt 1 für Kopf und 0 für Zahl, ein Würfel oder Deck aus einem Pack die Stelle des Ergebnisses in seiner Datei ab 1                                                                                                                                                                                                                                |
| `scoreOf`            | Text                                   | `player`        | Bei `score`: `team` liest die Zeile des Teams des Spielers statt der eigenen Zeile des Spielers                                                                                                                                                                                                                                                                                                                                      |
| `objective`, `score` | Text, int                              | keine, `1`      | Für `score`: das Ziel und der Wert, der erreicht werden muss. Für `round_end` begrenzt `objective` allein die Regel auf eine Punktedatei                                                                                                                                                                                                                                                                                             |
| `every`              | int, Ticks                             | `40`            | Für `worn`: Ticks zwischen den Aktualisierungen des Messwerts. Ein Wert, der kein Vielfaches von 20 ist, wird auf den nächsten aufgerundet, und das Log sagt es. Der kleinste ist `20`                                                                                                                                                                                                                                               |
| `portway`            | Text                                   | keiner          | Für die Trigger `portway_*`: die Block-ID des Wegportals, etwa `mypack:northgate`. Ohne sie gilt jedes Wegportal                                                                                                                                                                                                                                                                                                                     |
| `portal`             | Text                                   | keine           | Für `portal_lit` und `portal_travel`: die Block-ID des Portals, etwa `mypack:ember_portal`. Ohne Angabe jedes Portal                                                                                                                                                                                                                                                                                                                 |
| `gate`               | Text                                   | keine           | Für `gate_unlock`, `gate_refused` und `gate_spent`: der Schlüssel des Tors, etwa `mypack:ember`, oder sein Dateiname. Ohne Angabe jedes Tor                                                                                                                                                                                                                                                                                          |
| `group`              | Text                                   | keine           | Für `turn_start` und `turn_end`: die Zuggruppe, eine Team-ID, ein Mob-Tag oder eine Mob-Entity-ID. Ohne Angabe löst jede Gruppe die Regel aus                                                                                                                                                                                                                                                                                        |
| `game`               | Text                                   | keiner          | Für `board_won`, `board_lost`, `board_drawn` und `board_move`: der Dateiname des Spiels, etwa `chess`. Ohne ihn feuert jedes Spiel die Regel                                                                                                                                                                                                                                                                                         |
| `team`               | Text                                   | keine           | Für `team_joined` und `team_left`: die Team-ID. Für `turn_start` und `turn_end`: das Scoreboard-Team, in dem der Spieler sein muss. Ohne Angabe jedes Team                                                                                                                                                                                                                                                                           |
| `network`            | Text                                   | keiner          | Für die Trigger `portway_*`: das Netz des Wegportals. Ohne sie gilt jedes Netz                                                                                                                                                                                                                                                                                                                                                       |
| `reason`             | Text                                   | keiner          | Für `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` oder `item`. Für `portway_forget`: `gone`, `player` oder `command`. Ohne sie gilt jeder Grund                                                                                                                                                                                                                                         |
| `requires`           | Liste von Mod-IDs oder Pack-Namespaces | keine           | Die Datei wird übersprungen, solange nicht alle vorhanden sind                                                                                                                                                                                                                                                                                                                                                                       |

### When

*karten*

`when` enthält Bedingungen, die alle in dem Moment erfüllt sein müssen, in dem der Auslöser auslöst.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "rdpl:overworldlike", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

```json
{ "when": { "dimensionIs": ["the_nether"], "structures": ["Fortress"], "gate": ["nether_pass"], "tag": ["scout"], "noTag": ["banned"], "holds": { "item": "minecraft:torch", "count": 4 } } }
```

| Einstellung                 | Typ               | Was sie prüft                                                                                                                                                                                                                                                                                                       |
| --------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomes`                    | Liste             | Der Spieler steht in einem dieser Biome, geschrieben wie beim Auslöser                                                                                                                                                                                                                                              |
| `environments`              | Liste             | Eine dieser Umgebungen ist in der Dimension des Spielers aktiv, `default` eingeschlossen                                                                                                                                                                                                                            |
| `season`                    | Liste             | Die Dimension befindet sich nach der Jahreszeitenuhr in einer dieser Jahreszeiten, auch wenn eine Umgebung von Hand umgeschaltet wurde. Der Name einer Jahreszeit ist der erste Umgebungsname eines Eintrags im `order` der Jahreszeiten                                                                            |
| `dimension`                 | Text              | Die Dimension, deren Jahreszeit `season` liest, ein Registrierungsname wie `rdpl:overworldlike`. Ohne Angabe gilt die Dimension des Spielers                                                                                                                                                                        |
| `dimensionIs`               | Liste             | Der Spieler ist in einer dieser Dimensionen, jede eine Dimensions-ID wie `-1` oder ein Name wie `the_nether`. `dimension` wählt nur die Jahreszeitenuhr, daher ist dies die Prüfung, wo der Spieler steht                                                                                                           |
| `structures`, `radius`      | Liste, int        | Der Spieler steht in einer dieser Strukturen, geschrieben wie bei der Einstellung `structures` einer Karte. `radius` (Standard `32`) ist, wie nah man einer Struktur eines Packs sein muss, um als darin zu gelten                                                                                                  |
| `caveRegions`               | Liste             | Der Spieler ist in einer dieser Höhlenregionen, etwa `mypack:glowdeep`. Ein Name ohne Namespace übernimmt den der Datei                                                                                                                                                                                             |
| `gate`                      | Liste             | Jedes genannte Tor, über seinen Schlüssel oder Dateinamen, ist für den Spieler offen. Ein Tor, das nicht existiert, gilt als geschlossen                                                                                                                                                                            |
| `tag`                       | Liste             | Der Spieler hat jedes dieser Scoreboard-Tags, wie mit `/tag` gesetzt                                                                                                                                                                                                                                                |
| `noTag`                     | Liste             | Der Spieler hat keines dieser Scoreboard-Tags                                                                                                                                                                                                                                                                       |
| `holds`                     | Objekt            | Der Spieler hält das Item in einer der beiden Hände: `{ "item": "minecraft:diamond", "count": 2 }`. `item` wird wie anderswo im Pack geschrieben, `count` ist standardmäßig `1` und gibt an, wie viele der Stapel braucht                                                                                           |
| `timeFrom`, `timeTo`        | int               | Die Tagesuhr liegt in diesem Fenster, das über Mitternacht reichen darf, etwa `13000` bis `1000`. Die Uhr folgt `dayLength` und `fixedTime` der Dimension                                                                                                                                                           |
| `dayAtLeast`                | int               | Die Tagesnummer ist mindestens so hoch                                                                                                                                                                                                                                                                              |
| `advancement`               | Text              | Der Spieler hat diesen Fortschritt                                                                                                                                                                                                                                                                                  |
| `portway`, `network`        | Text              | Der Spieler hat ein Wegportal mit dieser Block-ID oder aus diesem Netz in seiner Liste oder unter den globalen. Beides darf fehlen                                                                                                                                                                                  |
| `via`                       | Text              | Nur für eine Regel `dimension_enter`: wie der Spieler dorthin kam, `rocket`, `portal`, `portway` oder `command`. Ein Dimensionswechsel, den nichts anderes beansprucht, etwa `/tp`, zählt als `command`. Eine GalaxySpace-Überlebensankunft auf Barnarda C zählt ebenfalls als `rocket`. Ohne Angabe zählt jede Art |
| `gameMode`                  | Text              | Der Spieler ist in diesem Spielmodus: `survival`, `creative`, `adventure` oder `spectator`                                                                                                                                                                                                                          |
| `notTeam`                   | Text oder Liste   | Der Spieler ist in keinem dieser Scoreboard-Teams                                                                                                                                                                                                                                                                   |
| `anyTeam`                   | boolean           | `true`: Der Spieler ist in irgendeinem Scoreboard-Team                                                                                                                                                                                                                                                              |
| `team`                      | Text oder Liste   | Der Spieler ist in diesem Scoreboard-Team, bei einer Liste in einem davon                                                                                                                                                                                                                                           |
| `dietAtLeast`               | int               | Die gemerkten Mahlzeiten des Spielers enthalten mindestens so viele verschiedene Speisen, oder mit `dietCount` `lifetime` jede Speise, die der Spieler je gegessen hat (braucht eine Datei zur Nahrungsvielfalt)                                                                                                    |
| `dietCount`                 | Text              | `memory` (Standard) oder `lifetime`: was `dietAtLeast` zählt                                                                                                                                                                                                                                                        |
| `scoreOf`                   | Text              | `player` (Standard) oder `team`: welche Zeile des Ziels `scoreAtLeast` liest                                                                                                                                                                                                                                        |
| `objective`, `scoreAtLeast` | Text, int         | Der Punktestand des Spielers im Ziel ist mindestens so hoch                                                                                                                                                                                                                                                         |
| `worn`                      | Text              | Der Spieler trägt diesen Gegenstand in einem Rüstungsplatz oder in einem Baubles-Platz, wenn Baubles installiert ist. Geschrieben wie ein Gegenstand anderswo im Pack, etwa `minecraft:iron_helmet`. Der Auslöser `worn` braucht ihn                                                                                |
| `data`                      | Objekt oder Liste | Jede dieser Prüfungen synchronisierter Werte gilt. Siehe [Synchronisierte Daten](05-creatures-and-hazards-1.md#synchronisierte-daten)                                                                                                                                                                               |

### Die Karte

*karten*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "points": { "objective": "duel", "amount": 2 },
  "sound": "minecraft:block.note.chime"
}
```

Eine Karte nimmt die Skript-Einträge neben ihrem `runs` im selben Objekt auf: `scriptFile` oder `script`, `args` und `include`. Ein Skript einer Karte, das `"cancel"` zurückgibt, beendet die Karte, und ihre Funktion läuft nicht, denn auf einer Karte läuft das Skript vor der Funktion. Das `when` der Karte nimmt ebenfalls einen `script`-Eintrag. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Einstellung  | Typ     | Standard         | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | Text    | keiner           | Die erste Zeile, auf einer Mittelkarte größer gezeichnet                                                                                                                                                                                                                                                                                                                                                                                                              |
| `lines`      | Liste   | keine            | Bis zu sechzehn Zeilen. Eine Regel braucht einen Titel oder Zeilen, außer einer eingebauten. `{player}`, `{dim}`, `{biome}`, `{day}`, `{team}` (die Scoreboard-Team-ID des Spielers), `{teamName}` (dessen Anzeigename), `{score:<objective>}` (die Punktzahl des Spielers, 0 ohne) und `{winner}` (der Rundensieger, leer außerhalb von `round_end`) werden eingesetzt; `{text}` ist die eingebaute Meldung, und allein auf einer Zeile ergibt sie jede ihrer Zeilen |
| `style`      | Text    | `corner`         | `corner` ist die Karte unten rechts, die `saysCard` zeigt; `center` ist eine Karte in der Bildschirmmitte; `chat` sind Chatzeilen; `bar` ist die Aktionsleiste                                                                                                                                                                                                                                                                                                        |
| `icon`       | Text    | `saysIcon`       | Ein Gegenstand, der auf einer Eckkarte gezeichnet wird. Leer zeichnet keinen                                                                                                                                                                                                                                                                                                                                                                                          |
| `color`      | Text    | `saysColor`      | Die Hintergrundfarbe der Karte als Hex                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `image`      | Text    | `saysImage`      | Ein PNG aus den Client-Assets des Packs, als Hintergrund über die Karte gestreckt                                                                                                                                                                                                                                                                                                                                                                                     |
| `background` | boolean | `saysBackground` | `true`: zeichnet Tafel, Rahmen und Farbstreifen. `false`: lässt sie weg; der Text behält seinen Schatten, und ein `image` wird weiterhin gezeichnet                                                                                                                                                                                                                                                                                                                   |
| `font`       | Text    | `saysFont`       | Die Schrift für den Text der Karte, als `namespace:name`. Leer nimmt die RDPL-Schrift                                                                                                                                                                                                                                                                                                                                                                                 |
| `sound`      | Text    | keiner           | Eine Sound-ID wie `minecraft:entity.player.levelup`, die jedem Spieler vorgespielt wird, dem die Karte gezeigt wird. Leer spielt keinen ab                                                                                                                                                                                                                                                                                                                            |
| `ticks`      | int     | `0`              | Wie lange die Karte bleibt, Ausblenden eingerechnet. `0` behält den Standard `160`                                                                                                                                                                                                                                                                                                                                                                                    |
| `audience`   | Text    | `player`         | Wer sie sieht: `player`, `everyone`, `dimension` (alle in der Dimension des Spielers) oder `team` (das Scoreboard-Team des Spielers)                                                                                                                                                                                                                                                                                                                                  |
| `repeat`     | Text    | `always`         | `always`, `once_per_player`, `once_per_world`, `once_per_session` (wieder, nachdem sich der Spieler neu eingeloggt hat) oder `once_per_team` (einmal für jedes Scoreboard-Team; ein Spieler ohne Team zählt als sein eigenes)                                                                                                                                                                                                                                         |
| `cooldown`   | int     | `0`              | Sekunden, bevor die Regel für denselben Spieler wieder auslöst                                                                                                                                                                                                                                                                                                                                                                                                        |
| `runs`       | Text    | keine            | Eine Funktion, die als der Spieler läuft, wenn die Regel auslöst                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sets`       | Objekt  | keiner           | Synchronisierte Werte, die für den Spieler gesetzt werden, für den die Regel auslöst, als `name: value`. Siehe [Synchronisierte Daten](05-creatures-and-hazards-1.md#synchronisierte-daten)                                                                                                                                                                                                                                                                           |
| `worldSets`  | Objekt  | keiner           | Synchronisierte Werte, die für die ganze Welt gesetzt werden, in derselben Form                                                                                                                                                                                                                                                                                                                                                                                       |
| `teamSets`   | Objekt  | keine            | Synchronisierte Werte, die für das Team des Spielers gesetzt werden, für den die Regel auslöst, in derselben Form                                                                                                                                                                                                                                                                                                                                                     |
| `points`     | Objekt  | keine            | `objective` und `amount` (Standard `1`): Jedes Mal, wenn die Regel auslöst, wird dem Spieler `amount` auf dem Ziel dieser Punktedatei gutgeschrieben, wie bei einem Kill, sodass Teamsummen, `endsAtScore` und eine beendete Runde greifen. Ein Ziel, das keine Punktedatei führt, zahlt nichts                                                                                                                                                                       |
| `loot`       | Text    | keine            | Eine Loot-Tabelle, die für den Spieler ausgewürfelt wird, dem die Karte gezeigt wird, jedes Mal, wenn sie auslöst. Leer würfelt nichts                                                                                                                                                                                                                                                                                                                                |
| `dialog`     | Text    | keine            | Für eine Regel `dialog_pick`: eine Dialog-ID; nur eine Wahl in diesem Dialog löst sie aus                                                                                                                                                                                                                                                                                                                                                                             |
| `data`       | Text    | keine            | Für eine Regel `data_change`: ein Name eines synchronisierten Werts; nur eine Änderung dieses Werts löst sie aus. Ein ungültiger Name überspringt die Regel                                                                                                                                                                                                                                                                                                           |

Eine Eckkarte geht in den Chat, wenn `saysCard` auf `false` steht. Was ein Spieler schon gezeigt bekam, wird beim Spieler gespeichert und übersteht so Tod und Dimensionswechsel; `once_per_world` wird mit der Welt gespeichert.

`sets`, `teamSets` und `worldSets` werden gesetzt, wenn die Regel auslöst, nachdem ihre Prüfungen bestanden sind und bevor die Karte gebaut wird, sodass der eigene Text der Karte bereits die neuen Werte zeigt. `title` und `lines` können einen synchronisierten Wert mit `{data:name|fallback}` zeigen, siehe [Synchronisierte Daten](05-creatures-and-hazards-1.md#synchronisierte-daten).

Die RDPL-Schrift, `resourcedatapackloader:rdpl`, ist die Standardschrift für allen Text: Karten, Says-Meldungen, die Willkommens- und Warte-Hinweise, das Welt-Intro und die eigenen Menüs, den Chat, das HUD und die Tooltips des Spiels. Ihre fetten und kursiven Schnitte heißen `resourcedatapackloader:rdpl_bold` und `resourcedatapackloader:rdpl_italic`. Die Schrift des Zaubertischs bleibt die des Spiels.

RDPL bringt diese Schriften und Zeichen mit. Der Schlüssel `font` einer Karte, eines Hinweises oder eines Intros kann eine RDPL-Schrift mit ihrem Kurznamen oder mit der vollen ID nennen:

| Name                                                    | Was sie zeichnet                                                                                                                                                                                       |
| ------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl` (oder `resourcedatapackloader:rdpl`)             | Die RDPL-Schrift, mit Kyrillisch (U+0400 bis U+04FF) und dem Runenalphabet (U+16A0 bis U+16F8)                                                                                                         |
| `rdpl_runic` (oder `resourcedatapackloader:rdpl_runic`) | Eine Runen-Geheimschrift: Die Buchstaben A bis Z und a bis z erscheinen als Runen, alle anderen Zeichen in der RDPL-Schrift. Fetter Text kommt aus `rdpl_runic_bold`, kursiver aus `rdpl_runic_italic` |
| Runen, U+16A0 bis U+16F8                                | Als die Runenzeichen selbst geschrieben (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), in jedem Text, den die RDPL-Schrift zeichnet, auch im Chat; fett und kursiv behalten ihren Schnitt                                              |

Eine Kartenschrift ist ein PNG unter `assets/<namespace>/textures/font/<name>.png`, ein Raster aus 16 mal 16 Zeichen im Aufbau der spieleigenen `ascii.png`; die Karte richtet ihre Größe nach den Zeichenbreiten, die daraus gelesen werden. Eine `<name>_cyrillic.png` daneben, dasselbe Raster mit Unicode U+0400 bis U+04FF, zeichnet Kyrillisch; fehlt sie, kommt Kyrillisch aus den Seiten des Spiels. Eine `<name>_runes.png`, dasselbe Raster mit U+1600 bis U+16FF, zeichnet auf die gleiche Weise Runen. Die Builds für 1.20.1 und 1.21.1 lesen stattdessen eine Schriftdefinition unter `assets/<namespace>/font/<name>.json`, deren `bitmap`-Provider auf dasselbe PNG zeigen kann; ein Pack mit beiden Dateien zeichnet also auf allen drei Versionen dieselbe Schrift. `minecraft:default` bezeichnet die Schrift des Spiels. Eine Schrift, die kein Pack enthält, fällt auf die Schrift des Spiels zurück, mit einer einzigen Warnung in `rdpl.log`.

Ein Pack ändert die RDPL-Schrift mit einer eigenen `assets/resourcedatapackloader/textures/font/rdpl.png` (dazu `rdpl_bold.png`, `rdpl_italic.png` und deren `_cyrillic.png` und `_runes.png`); sie ersetzt die Schrift überall, auch im Text des Spiels. Ein Pack mit einer `assets/minecraft/textures/font/ascii.png`, etwa einer Kopie der Vanilla-Datei, gibt dem Text des Spiels stattdessen diese Schrift, Kyrillisch und Runen dann aus den Seiten des Spiels; der Text von RDPL behält die RDPL-Schrift, solange `saysFont` nicht `minecraft:default` ist.

Titel und Zeilen von Karten, Says-Meldungen sowie die Willkommens- und Warte-Hinweise verstehen die Inline-Auszeichnungen aus der Tabelle unter Welt-Intro, Textformatierung: fett, kursiv, fett-kursiv, durchgestrichen, Code, Links und Runen-Abschnitte. Ein fetter Abschnitt wird im `_bold`-Schnitt der Schrift gezeichnet, ein kursiver im `_italic`-Schnitt; fehlt einer Schrift dieser Schnitt, bekommt der Abschnitt den fetten oder kursiven Stil des Spiels, und die Karte richtet ihre Größe nach dem, was gezeichnet wird. Spieler ohne den Mod sehen dieselben Auszeichnungen als Chat-Formatierung und einen Runen-Abschnitt als seine gewöhnlichen Buchstaben.

### Eingebaute Regeln

*karten*

| ID                       | Die Meldung                                                                           | Ihr Text kommt aus                                                                                                                     |
| ------------------------ | ------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | Ein Tor öffnet sich                                                                   | `unlockedMessage` in [Tore](06-the-world-2.md#tore)                                                                                    |
| `rdpl:gate_blocked`      | Ein geschlossenes Tor weist einen Spieler ab, in der Aktionsleiste                    | `blockedMessage` in [Tore](06-the-world-2.md#tore)                                                                                     |
| `rdpl:gate_stay`         | Die Zeit, die in der Dimension eines Tors übrig ist, in der Aktionsleiste             | `stayMessage` in [Tore](06-the-world-2.md#tore)                                                                                        |
| `rdpl:gate_expired`      | Das Zeitbudget eines Tors ist aufgebraucht, oder ein Spieler wird dafür abgewiesen    | `onExpire.message` in [Tore](06-the-world-2.md#tore)                                                                                   |
| `rdpl:gate_loot_left`    | Markierte Beute bleibt zurück, wenn ein Spieler die Dimension eines Tors verlässt     | `dropOnLeave.message` in [Tore](06-the-world-2.md#tore)                                                                                |
| `rdpl:team_joined`       | Ein Spieler tritt einer Seite bei                                                     | `displayName` der Seite                                                                                                                |
| `rdpl:team_lead`         | Die Führung einer Seite kommt an einen Spieler                                        | `leadSays` in [Teams](#teams)                                                                                                          |
| `rdpl:team_picked`       | Ein Spieler wird für eine Seite ausgewählt                                            | `displayName` der Seite                                                                                                                |
| `rdpl:team_round_ended`  | Die Runde ist vorbei, also kommt ein Spieler auf eine Seite                           | `displayName` der Seite                                                                                                                |
| `rdpl:downed`            | Ein Spieler geht statt zu sterben zu Boden                                            | `down.says` in [Teams](#teams)                                                                                                         |
| `rdpl:revived`           | Ein Mitspieler belebt einen Spieler am Boden wieder                                   | `down.revivedSays` in [Teams](#teams)                                                                                                  |
| `rdpl:lobby_joins`       | Ein Spieler, der mitten in der Runde einloggt, kommt in die Lobby                     | `opens.joinsSays` in [Die Lobby](#die-lobby)                                                                                           |
| `rdpl:lobby_note`        | Die Lobby-Zeile in der Bildschirmmitte                                                | `opens.says`, `opens.leaderSays` in [Die Lobby](#die-lobby)                                                                            |
| `rdpl:scoring_results`   | Der Stand am Ende einer Runde, an jeden Spieler                                       | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` in [Ergebnisse](#ergebnisse) |
| `rdpl:scoring_out`       | Ein ausgeschiedener Spieler                                                           | `ends.outSays` in [Wie eine Runde endet](#wie-eine-runde-endet)                                                                        |
| `rdpl:reset_lead`        | Die Führung setzt die Runde zurück                                                    | `reset.leadSays` in [Eine Runde zurücksetzen](#eine-runde-zurücksetzen)                                                                |
| `rdpl:reset_vote`        | Eine Abstimmung zum Zurücksetzen wird ausgerufen                                      | `reset.voteSays`                                                                                                                       |
| `rdpl:reset_pass`        | Die Abstimmung geht durch                                                             | `reset.passSays`                                                                                                                       |
| `rdpl:reset_fail`        | Die Abstimmung scheitert                                                              | `reset.failSays`                                                                                                                       |
| `rdpl:portway_activated` | Ein Spieler trägt ein Wegportal in seine Liste ein, in der Aktionsleiste              | die Sprachdatei                                                                                                                        |
| `rdpl:portway_refused`   | Ein Wegportal weist einen Spieler ab, in der Aktionsleiste                            | die Sprachdatei                                                                                                                        |
| `rdpl:portway_forgot`    | Ein Ziel verlässt die Liste eines Spielers, in der Aktionsleiste                      | die Sprachdatei                                                                                                                        |
| `rdpl:anvil_waits`       | Die Arbeit eines Ambosses wartet auf einen Fortschritt                                | [Ambosswerk](04-crafting-loot-and-trade.md#ambosswerk)                                                                                 |
| `rdpl:threat`            | Die Bedrohungsstufe eines Spielers ändert sich                                        | `threatSays`                                                                                                                           |
| `rdpl:prospect`          | Jede Zeile, die ein Schürffund meldet                                                 | der Fund                                                                                                                               |
| `rdpl:prospect_none`     | Das Schürfen hat nichts gefunden                                                      | die Sprachdatei                                                                                                                        |
| `rdpl:board_result`      | Ein Brettspiel endet                                                                  | die Sprachdatei                                                                                                                        |
| `rdpl:pregen_ended`      | Die Vorgenerierung endet oder wird angehalten                                         | `pregenFinishedSays`, `pregenStoppedSays` in [Vorgenerierung](07-generating-the-world.md#vorgenerierung)                               |
| `rdpl:retrogen_done`     | Ein Retrogen-Durchlauf hat jeden eingereihten Chunk aufgeholt                         | `Caught up N existing chunk(s)`, nicht aus einer Einstellung, in [Retrogen](07-generating-the-world.md#retrogen)                       |
| `rdpl:pregen_running`    | Die Fortschrittszeile, die ein Spieler beim Beitritt während der Vorgenerierung sieht | `pregenRunningSays`                                                                                                                    |

`welcomeSays` ist keine Regel und behält sein Logo; eine `first_join`- oder `dimension_enter`-Regel kommt dazu. Die Countdowns und Zwischenstände einer Runde in der Aktionsleiste bleiben so, wie ihre Einstellungen sie machen.

## Dialoge

*spielmodi*

`<namespace>/dialogs/*.json`

Der Dateiname ist deine Wahl, gelesen wird nur der Ordner, und mehrere Dateien addieren sich. Jede Datei ist ein Dialog, und seine ID ist `<namespace>:<Dateiname>`. Eine Entity-Variante öffnet einen Dialog über ihren Schlüssel `dialog`: Ein Rechtsklick auf diese Entity zeigt dann den `start`-Knoten des Dialogs, an der Stelle dessen, was die Entity sonst bei einem Rechtsklick tut, etwa den Handelsbildschirm eines Dorfbewohners.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

Die erste Antwort führt zum Knoten `who`, der einen eigenen `title` und eine Antwort zurück hat. Die zweite führt eine Funktion aus und zeigt eine Karte. Die dritte bleibt verborgen, solange der Spieler nicht im Abenteuermodus ist, und die letzte hat kein `goto`, also beendet sie das Gespräch. Ein Feld, das höher ist als der Bildschirm, lässt sich mit dem Mausrad oder der Bildlaufleiste an seinem rechten Rand scrollen.

### Dialogschlüssel

*dialoge*

```json
{
  "start": "hello",
  "starts": [
    { "node": "returning", "when": { "advancement": "mypack:met_guide" } }
  ],
  "opens": "mypack:guide_talk_begins",
  "closes": "mypack:guide_talk_ends",
  "nodes": {
    "hello": {
      "lines": ["Willkommen, {player}."],
      "replies": [
        { "text": "Tausche einen Rubin gegen eine Karte.", "takes": { "item": "mypack:ruby", "count": 1 }, "loot": "mypack:map_reward", "goto": "hello" },
        { "text": "Auf Wiedersehen." }
      ]
    },
    "returning": { "lines": ["Schon wieder da?"], "replies": [{ "text": "Auf Wiedersehen." }] }
  }
}
```

Der Dialog beginnt bei `returning` für einen Spieler, der den Fortschritt hat, und bei `hello` für alle anderen. `opens` läuft, wenn der Dialog beginnt, nachdem der Startknoten gewählt wurde, und `closes` läuft, wenn er endet. Die Antwort, die einen Rubin nimmt, ist für einen Spieler ohne Rubin verborgen, und eine Wahl nimmt den Rubin und würfelt dann die Beute der Landkarte aus.

`opens` und `closes` nehmen die Objektform an, mit `runs` und den Skript-Einträgen daneben. Eine Antwort nimmt die Skript-Einträge flach neben ihrem `runs` auf. Ein Antwortskript, das `"cancel"` zurückgibt, verweigert die Wahl und zeichnet den Knoten neu, und seine Funktion läuft nicht. Das `when` eines Starts und das `when` einer Antwort nehmen ebenfalls einen `script`-Eintrag. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Eine Antwort in einem Knoten kann ihr eigenes Skript auf dieselbe Weise tragen:

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Einstellung       | Typ                                    | Standard              | Was sie macht                                                                                                                                                                                                                                                                    |
| ----------------- | -------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | Text                                   | keiner, Pflicht       | Der Name des Knotens, an dem ein Gespräch beginnt. Ein Dialog, dessen `start` keiner seiner Knoten ist, wird verworfen                                                                                                                                                           |
| `nodes`           | Objekt                                 | keiner, Pflicht       | Die Knoten, jeder unter seinem eigenen Namen. Bis zu 64                                                                                                                                                                                                                          |
| `title`           | Text                                   | der Name der Variante | Die erste Zeile der Tafel. `{npc}` ist der Name der Entity                                                                                                                                                                                                                       |
| `icon`            | Text                                   | `saysIcon`            | Wie auf einer Karte, siehe [Die Karte](#die-karte)                                                                                                                                                                                                                               |
| `color`           | Text                                   | `saysColor`           | Wie auf einer Karte, siehe [Die Karte](#die-karte)                                                                                                                                                                                                                               |
| `image`           | Text                                   | `saysImage`           | Wie auf einer Karte, siehe [Die Karte](#die-karte)                                                                                                                                                                                                                               |
| `background`      | boolean                                | `saysBackground`      | `true`: Tafel, Rahmen und Farbstreifen werden gezeichnet, wie auf einer Karte. `false`: Sie werden weggelassen. Siehe [Die Karte](#die-karte)                                                                                                                                    |
| `font`            | Text                                   | `saysFont`            | Wie auf einer Karte, siehe [Die Karte](#die-karte)                                                                                                                                                                                                                               |
| `titleColor`      | Text                                   | `FFFFFF`              | Die Farbe des Titels als Hex-Wert                                                                                                                                                                                                                                                |
| `textColor`       | Text                                   | `E8E8E8`              | Die Farbe der Zeilen unter dem Titel als Hex-Wert                                                                                                                                                                                                                                |
| `replyColor`      | Text                                   | `FFFFFF`              | Die Farbe der Antworten als Hex-Wert                                                                                                                                                                                                                                             |
| `hoverColor`      | Text                                   | `FFFF55`              | Die Farbe der Antwort unter dem Mauszeiger als Hex-Wert                                                                                                                                                                                                                          |
| `hoverBackground` | Text                                   | `FFFFFF`              | Die Farbe des Balkens hinter der Antwort unter dem Mauszeiger als Hex-Wert. Er wird zu 25 % deckend gezeichnet                                                                                                                                                                   |
| `history`         | boolean                                | `true`                | `true` zeigt die Schaltflächen `<` und `>`, mit denen man zu den Zeilen zurückblättert, die in diesem Gespräch schon erschienen sind. `false` entfernt sie                                                                                                                       |
| `starts`          | Liste                                  | keine                 | Jeder Eintrag ist `{ "node", "when" }`, das `when` wie in [When](#when). Der erste Eintrag, dessen `when` gilt oder der keinen hat, bestimmt den Knoten, bei dem das Gespräch beginnt. `node` muss einen der Knoten nennen. Gilt kein Eintrag, beginnt das Gespräch bei `start`. |
| `opens`           | Funktion                               | keine                 | Läuft als der Spieler, wenn der Dialog beginnt, nachdem der Startknoten gewählt wurde                                                                                                                                                                                            |
| `closes`          | Funktion                               | keine                 | Läuft als der Spieler, wenn der Dialog endet, wie auch immer er endet                                                                                                                                                                                                            |
| `requires`        | Liste von Mod-IDs oder Pack-Namespaces | keine                 | Die Datei wird übersprungen, solange nicht alle vorhanden sind                                                                                                                                                                                                                   |

### Knotenschlüssel

*dialoge*

| Einstellung | Typ   | Standard              | Was sie macht                                                                                                                         |
| ----------- | ----- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `title`     | Text  | der Titel des Dialogs | Ersetzt den `title` des Dialogs, solange dieser Knoten angezeigt wird                                                                 |
| `lines`     | Liste | keiner                | Bis zu sechzehn Zeilen. `{player}`, `{npc}`, `{dim}`, `{biome}` und `{day}` werden eingesetzt                                         |
| `replies`   | Liste | keiner                | Bis zu acht Antworten, als nummerierte Liste angezeigt. Ein Knoten ohne Antworten zeigt nur seine Zeilen, und das Gespräch endet dort |

### Antwortschlüssel

*dialoge*

| Einstellung | Typ     | Standard           | Was sie macht                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------- | ------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `text`      | Text    | keiner, Pflicht    | Die Antwort, wie der Spieler sie liest. Eine Antwort ohne `text` wird verworfen                                                                                                                                                                                                                                                                                                                                          |
| `goto`      | Text    | keiner             | Der Knoten, zu dem es weitergeht, nach Namen. Eine Antwort, deren `goto` keinen Knoten nennt, wird verworfen                                                                                                                                                                                                                                                                                                             |
| `card`      | Text    | keiner             | Die ID einer Regel aus [Karten](#karten), die gezeigt wird, wenn die Antwort gewählt wird. Ihr `when`, `repeat` und `cooldown` werden übersprungen, ihr `runs` läuft trotzdem                                                                                                                                                                                                                                            |
| `runs`      | Text    | keiner             | Eine Funktion, die als der Spieler läuft, wenn die Antwort gewählt wird. So führt eine Antwort Befehle aus                                                                                                                                                                                                                                                                                                               |
| `when`      | Objekt  | keiner             | Die Bedingungen aus [When](#when). Eine Antwort, die sie nicht erfüllt, bleibt verborgen                                                                                                                                                                                                                                                                                                                                 |
| `close`     | boolean | `true` ohne `goto` | `true`: Beendet das Gespräch nach der Wahl. Mit gesetztem `goto` bewirkt es nichts. `false`: Das Gespräch bleibt nach der Wahl offen                                                                                                                                                                                                                                                                                     |
| `trade`     | boolean | `false`            | `true`: Öffnet nach der Wahl die eigenen Angebote des Sprechers und beendet das Gespräch, `goto` wird also ignoriert. Ein Sprecher, der kein Händler ist oder gerade handelt, öffnet nichts, und das Gespräch endet trotzdem. `false`: Es öffnet keine Angebote, und `goto` wird nicht ignoriert                                                                                                                         |
| `sets`      | Objekt  | keiner             | Synchronisierte Werte, die für den Spieler gesetzt werden, der gewählt hat, als `name: value`. Siehe [Synchronisierte Daten](05-creatures-and-hazards-1.md#synchronisierte-daten)                                                                                                                                                                                                                                        |
| `takes`     | Objekt  | keine              | Ein Gegenstand, den die Antwort nimmt, als `{ "item", "count" }`, `count` ist standardmäßig 1. Die Antwort ist vor einem Spieler verborgen, der ihn nicht hat. Bei einer Auswahl wird der Spieler erneut geprüft, und der Knoten wird neu gezeichnet, wenn er ihn nicht hat; sonst wird der Gegenstand genommen. Ein Gegenstand, der nichts Brauchbares nennt, überspringt die Antwort und schreibt einen Fehler ins Log |
| `loot`      | Text    | keine              | Eine Loot-Tabelle, die für den Spieler ausgewürfelt wird, der gewählt hat, nach `runs` und `card` der Wahl                                                                                                                                                                                                                                                                                                               |
| `worldSets` | Objekt  | keiner             | Synchronisierte Werte, die für die ganze Welt gesetzt werden, in derselben Form                                                                                                                                                                                                                                                                                                                                          |
| `teamSets`  | Objekt  | keine              | Synchronisierte Werte, die für das Team des Spielers gesetzt werden, für den die Regel auslöst, in derselben Form                                                                                                                                                                                                                                                                                                        |

Eine Wahl führt zuerst `runs` aus, zeigt dann `card` und geht danach zu `goto` oder beendet das Gespräch. Ein Dialog hält keinen eigenen Zustand: Er wird nicht gespeichert, und ein Gespräch, das geschlossen oder durch das Ausloggen des Spielers abgebrochen wurde, lässt sich nicht fortsetzen. Ein Zweig, der sich etwas merken soll, setzt in seiner Funktion einen Punktestand oder ein Tag.

Eine Wahl setzt zuerst `sets`, `teamSets` und `worldSets` und führt dann `runs` aus. Der `title` eines Dialogs, der `title` und die `lines` eines Knotens und der `text` einer Antwort können einen synchronisierten Wert mit `{data:name|fallback}` zeigen, und `when` bei einer Antwort kann einen mit `data` prüfen, siehe [Synchronisierte Daten](05-creatures-and-hazards-1.md#synchronisierte-daten). Ein Knoten zeigt die Werte so, wie sie beim Zeichnen des Knotens stehen, sodass eine Antwort, die einen davon setzt und zu einem anderen Knoten geht, dort den neuen Wert zeigt.

Ein Client mit der Mod zeigt einen Dialog als Tafel nahe dem unteren Bildschirmrand, mit einer Zeile je Antwort. Klicke eine Zeile an oder drücke ihre Nummer, 1 bis 8; Esc oder die Inventartaste schließt das Gespräch. Ein Vanilla-Client bekommt denselben Text als Chatzeilen, in denen jede Antwort ein anklickbares `[n]` ist, das `/rdplserver talk n` ausführt. Der Server nimmt eine Wahl nur an, solange die Entity lebt und höchstens 8 Blöcke vom Spieler entfernt ist, und ignoriert eine Nummer, die der aktuelle Knoten nicht hat; der Bildschirm schließt sich von selbst, wenn sich der Spieler mehr als 8 Blöcke entfernt. Ein fehlendes `start`, eine Antwort ohne `text` und ein unbekanntes `goto` werden protokolliert und verwerfen den Dialog oder die Antwort; eine Entity-Variante, deren `dialog` kein Pack liefert, wird protokolliert und hat keinen.

## Würfel und Decks

*spielmodi*

`<namespace>/dice/*.json`

Den Dateinamen wählst du selbst, und mehrere Dateien stapeln sich. Eine Datei benennt Würfel, deren Seiten Gewichte tragen, Kartendecks, aus denen ohne Zurücklegen gezogen wird, wer einen Wurf standardmäßig hört, und den Wortlaut der Ergebnisse. Gewürfelt wird mit [`/rdplserver game`](11-reference.md#spiele) und mit jedem Gegenstand, der [`rolls`](03-blocks-and-items-2.md#item-dateischlüssel) hat.

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "pickplayer": "{player} picks {result}",
    "pickteam": "{player} picks the team {result}",
    "heads": "Heads",
    "tails": "Tails",
    "lastnone": "Nobody has rolled yet",
    "nobody": "Nobody is here to hear it",
    "notallowed": "You may not do that",
    "usage": "Use: /rdplserver game coin",
    "die": "{player} rolls {dice}d{sides}: {result}",
    "packdie": "{player} rolls the {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} makes {result}",
    "advantage": "{player} rolls {dice} with advantage: {first}, {second}, so {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first}, {second}, so {result}",
    "pickmember": "{player} picks {result} from {team}",
    "draw": "{player} draws {result} from {deck}, {left} left",
    "reshuffled": "{player} reshuffles {deck} and draws {result}, {left} left",
    "shuffle": "{player} shuffles {deck}, {left} cards",
    "left": "{left} cards left in {deck}",
    "empty": "{deck} is empty",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "The team roll comes to {result}, {score} points",
    "tiebreak": "{objective} is tied between {sides}: {result} wins",
    "notie": "{objective} is not tied",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group} to move, {seconds} seconds",
    "turnclock": "{group}: {seconds} seconds",
    "turnwarn": "{group}: only {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes",
    "turngap": "Next turn in {seconds} seconds",
    "notturn": "It is not your turn",
    "noturns": "Turns are not running",
    "badsides": "{sides} is not a number of sides",
    "badroll": "{roll} is not a roll",
    "badaudience": "{audience} is not an audience",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}",
    "coin": "{player} tosses the old coin: {result}"
  }
}
```

Ein Deck in seiner Objektform kann auf die Karte wirken, die es zieht. `runs` gibt dem Text einer Karte eine Funktion, die als der Spieler läuft, der sie gezogen hat, und `loot` gibt ihr eine Loot-Tabelle, deren Items an diesen Spieler gehen. Eine Karte ohne Eintrag und ein Deck ohne diese Schlüssel gibt wie bisher nur seine Chatzeile aus. Ein Text, der keine Karte des Decks ist, wird protokolliert und weggelassen. Wird es von der Konsole oder einem Befehlsblock aus ausgeführt, läuft die Funktion als Server, und es wird keine Beute gegeben.

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse", "Nothing"],
      "runs": { "Curse": "mypack:bad_luck" },
      "loot": { "Gold": "mypack:fortune_gold" }
    }
  }
}
```

Die `runs`-Werte eines Decks je Karte nehmen die Objektform an, damit die Funktion einer Karte ihre eigenen Skript-Einträge neben `runs` tragen kann. Die Funktion läuft zuerst, dann das Skript. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Deck-Schlüssel | Typ                     | Standard | Wirkung                                                                                                                                   |
| -------------- | ----------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `runs`         | Objekt aus Text zu Text | leer     | Kartentext zur Funktion, die läuft, wenn die Karte gezogen wird, nach der Beute. Der ziehende Spieler ist der, als dem die Funktion läuft |
| `loot`         | Objekt aus Text zu Text | leer     | Kartentext zur Loot-Tabelle, die beim Ziehen der Karte in das Inventar des ziehenden Spielers ausgewürfelt wird, vor der Funktion         |

Eine Karte `roll` kann mit `drew` eine gezogene Karte abgleichen, und ein Skript kann jeden Wurf mit `dice_roll` abhören.

| Schlüssel  | Typ                     | Standard | Was er macht                                                                                                                                                                                                                                                                                                                           |
| ---------- | ----------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | Liste aus Zeichenketten | keine    | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                                                                                                  |
| `audience` | Text                    | `all`    | Wer einen Wurf hört, der kein eigenes Publikum nennt: `self`, `team`, `all`, `radius <Blöcke>` oder `silent`. Das erste Pack, das es setzt, gilt; ein späteres wird geloggt                                                                                                                                                            |
| `dice`     | Objekt                  | leer     | Würfelname zu einem Objekt aus Seite und Gewicht. Eine Seite mit Gewicht 2 fällt doppelt so oft wie eine mit Gewicht 1. Gewichte sind ganze Zahlen ab 1                                                                                                                                                                                |
| `decks`    | Objekt                  | leer     | Deckname zu seiner Kartenliste oder zu einem Objekt `{ "cards": [...], "reshuffle": false }`. `reshuffle` ist `true`, sofern nicht anders gesetzt: Ein Zug aus einem leeren Deck mischt alle Karten neu und zieht. Mit `false` bleibt das Deck leer, bis `game deck shuffle` läuft. Die Objektform nimmt auch `runs` und `loot`, unten |
| `says`     | Objekt                  | leer     | Wortlaut-Schlüssel zu Text, der in jeder Sprache den eigenen Wortlaut des Mods ersetzt. Die Schlüssel und ihre Platzhalter stehen unten                                                                                                                                                                                                |

Ein Würfel- oder Deckname gehört dem ersten Pack, das ihn lädt. Ein anderes Pack mit demselben Namen oder dem Namen `coin` bleibt mit einem Fehler im Log außen vor. Ein Pack-Würfel wird mit `game die <name>` geworfen und zeigt seine Seite; als Punktestand gespeichert zählt er als Platz der Seite in der Datei, ab 1.

Ein Deck ist ein Stapel, der kleiner wird. `game deck draw <name>` zieht eine zufällige Karte aus dem Rest, und nichts kommt zurück, bis das leere Deck sich beim nächsten Zug selbst neu mischt oder `game deck shuffle <name>` alle Karten zurücklegt. Der Stapel wird mit der Welt gespeichert, ein Neustart mischt ihn also nicht neu.

Jeder Wurf nutzt den Zufall der Welt selbst und wird mit Absender, Befehl und Ergebnis ins Log geschrieben. `game last` zeigt die letzten. Ergebnisse gehen als gewöhnliche, auf dem Server gebaute Chatzeilen hinaus, also liest sie auch ein Spieler ohne den Mod. Die Würfelschreibweise besteht aus Anzahl, `d`, Seitenzahl und einem optionalen Modifikator: `3d8-2` sind drei achtseitige Würfel, addiert, minus 2, und `d20` ist ein zwanzigseitiger Würfel. Chat und Log schreiben den Wurf aus, etwa „Boss würfelt 3 achtseitige Würfel, minus 2: [2, 6, 7] = 13“, und `{dice}` enthält diesen Wortlaut.

Ein Gegenstand kann speichern, was er würfelt, und eine Karte kann auf einen Wurf antworten. Der Gegenstand unten würfelt beim Benutzen `2d6`, sagt es den Zuhörern und schreibt die Summe als Punktestand des Besitzers in das Ziel `dice_total`. Die Karte erscheint, wenn jemand `2d6` würfelt und 10 oder mehr erreicht, und führt eine Funktion aus, die diesen Punktestand lesen kann.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "meta": 0 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "Ein Glückswurf",
  "lines": ["{player} hat hoch gewürfelt."],
  "runs": "mypack:lucky_throw"
}
```

Sowohl `/rdplserver game` als auch ein Gegenstandswurf lösen die Karte aus, nachdem der Punktestand gespeichert ist. Ein Wurf von der Konsole oder einem Befehlsblock hat keinen Spieler und löst keine Karte aus. Ohne `rollStore` und `roll` verhalten sich Gegenstand und Karte wie bisher.

| Wortlaut-Schlüssel                                            | Platzhalter                                                          |
| ------------------------------------------------------------- | -------------------------------------------------------------------- |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                               |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | keine                                                                |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                          |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                      |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                          |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`              |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                     |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                           |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                       |
| `left`, `empty`, `nodeck`                                     | `{deck}`, bei `left` auch `{left}`                                   |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                     |
| `teamrollwin`                                                 | `{result}`, `{score}`                                                |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                                 |
| `notie`, `noobjective`                                        | `{objective}`                                                        |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                               |
| `turnout`, `turnpass`                                         | `{group}`                                                            |
| `turngap`                                                     | `{seconds}`                                                          |
| `notturn`, `noturns`                                          | keine                                                                |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | der Reihe nach `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}` |

Der eigene Wortlaut des Mods steht in ihren Sprachdateien als `rdpl.game.<key>`, also kann ihn ein Ressourcenpaket auch Sprache für Sprache ändern.

## Brettspiele

*spielmodi*

`<namespace>/games/*.json`

Eine Datei ist ein Brettspiel, benannt nach ihrem Dateinamen. Sie legt das Brett fest, die beiden Seiten, die Figuren und wie sie ziehen, die Ausgangsstellung und was ein Ergebnis auszahlt. `game board start <game> <board>` baut ein Brett dort auf, wo der Absender steht, oder an der angegebenen Position: Die Felder liegen einen Block tiefer, die Linien laufen nach Osten und die Reihen nach Süden, und jede Figur ist ein Mob nach Wahl des Packs, festgehalten, stumm und unverwundbar und nach ihrer Seite benannt. Eine geschlagene Figur steht neben dem Brett.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "quiet": false,
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snowman", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:villager_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evocation_illager", "minecraft:vindication_illager"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3, "respectsClaims": true, "fakePlayers": false, "reach": 12 },
  "seat": { "advancement": "mypack:chess_club" },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": "mypack:chess_won", "loses": "mypack:chess_lost", "draws": "mypack:chess_drawn", "loot": "mypack:chess_prize" }
}
```

Die Ergebnisschlüssel `wins`, `loses` und `draws` nehmen die Objektform an, mit `runs` und den Skript-Einträgen daneben. Die Funktion läuft zuerst, dann das Skript. Die Skript-Einträge sind unter [Skripte in jeder Definition](09-control-1.md#skripte-in-jeder-definition) beschrieben.

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Schlüssel            | Typ                     | Standard         | Was er macht                                                                                                                                                                                                                                                   |
| -------------------- | ----------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`           | Liste aus Zeichenketten | keine            | Mod-IDs, Pack-Namespaces oder `config:`-Optionen, die vorhanden sein müssen, wie bei jeder Definition                                                                                                                                                          |
| `name`               | Text                    | der Dateiname    | Der Name im Chat und im Ergebnis                                                                                                                                                                                                                               |
| `board`              | Objekt                  | 8 mal 8          | `files` und `ranks`, je 2 bis 16, und die Blockzustände `light` und `dark` unter den Feldern. Fehlen sie, bleibt der Boden, wie er ist                                                                                                                         |
| `sides`              | Liste                   | `White`, `Black` | Zwei Objekte aus `name` und `color`, einer Chatfarbe. Die erste Seite zieht zuerst und stellt sich mit den Großbuchstaben auf                                                                                                                                  |
| `pieces`             | Objekt                  | keiner           | Figurenname zu einem Objekt aus den Figurenschlüsseln unten                                                                                                                                                                                                    |
| `setup`              | Liste                   | keiner           | Ein Text je Reihe, Reihe 1 zuerst. Der Buchstabe einer Figur stellt sie auf, groß für die erste Seite und klein für die zweite, und `.` lässt das Feld leer                                                                                                    |
| `rules`              | Objekt                  | keine            | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw`, `respectsClaims`, `fakePlayers` und `reach`, unten                                                                                                                                                  |
| `clock`              | Objekt                  | keiner           | `minutes` für jede Seite und `addSeconds`, die nach jedem Zug dazukommen. Eine Seite, deren Zeit abläuft, verliert                                                                                                                                             |
| `ai`                 | int                     | `2`              | Die Stufe des Computers, 1 bis 4, für eine Seite, die niemand hält                                                                                                                                                                                             |
| `result`             | Objekt                  | keiner           | Das `objective`, das bei Spielende ausgezahlt wird, mit den Punkten `win`, `draw` und `loss`, ohne Angabe 1, 0 und 0                                                                                                                                           |
| `result.paysSelf`    | wahr oder falsch        | `true`           | `true`: Ein Spieler, der beide Seiten hält, wird für beide bezahlt. `false`: Nichts wird bezahlt, wenn ein Spieler beide Seiten hält                                                                                                                           |
| `result.paysClosed`  | wahr oder falsch        | `true`           | `true`: Punkte werden auch bezahlt, während die Wertung geschlossen ist, etwa in einer Lobby-Wartezeit. `false`: Während die Wertung geschlossen ist, wird nichts bezahlt. In eine Runde, die schon vorbei ist, werden nie Punkte bezahlt                      |
| `result.paysMembers` | wahr oder falsch        | `false`          | `true`: Die Punkte gehen an jedes online anwesende Mitglied des Teams des Halters, wie es die `individuals` und `teamTotals` des Ziels angeben. `false`: Die eigene Zeile des Halters wird bezahlt                                                             |
| `result.wins`        | Text                    | keine            | Eine Funktion, die als jeder Spieler online läuft, der die siegende Seite hält, wenn ein Spiel mit einem Sieger endet. Nicht für einen Spieler, der beide Seiten hält, solange `paysSelf` auf `false` steht                                                    |
| `result.loses`       | Text                    | keine            | Eine Funktion, die als jeder Spieler online läuft, der die verlierende Seite hält, wenn ein Spiel mit einem Sieger endet. Dieselbe Regel gilt für einen Spieler, der beide Seiten hält                                                                         |
| `result.draws`       | Text                    | keine            | Eine Funktion, die für jeden online anwesenden Spieler läuft, der eine der beiden Seiten hält, wenn ein Spiel remis endet. Dieselbe Regel gilt für einen Spieler, der beide Seiten hält                                                                        |
| `result.loot`        | Text                    | keine            | Eine Loot-Tabelle, die für jeden Spieler online ausgewürfelt wird, der die siegende Seite hält; die Stapel gehen in das Inventar des Spielers. Bei einem Unentschieden wird nichts ausgewürfelt                                                                |
| `seat`               | Objekt                  | keine            | Eine `when`-Bedingung wie bei einer Karte, die ein Spieler erfüllen muss, um einen freien Platz zu nehmen. Wer sie nicht erfüllt, wird mit einer Chatzeile abgewiesen und nimmt den Platz nicht. Ein Platz, den schon jemand hält, wird nicht erneut abgefragt |
| `quiet`              | wahr oder falsch        | `false`          | `true`: Lässt die Chatzeilen zu Zügen, zur gewählten Figur und zum Schach weg. Ablehnungen und das Ergebnis kommen weiterhin, und jeder Zug steht weiter in `logs/rdpl.log`. `false`: Zug, gewählte Figur und Schach kommen auch in den Chat                   |

| Figurenschlüssel | Typ              | Was er macht                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `letter`         | Text             | Der Buchstabe in `setup` und in `game board show`                                                                                                                                                                                                                                                                                                                                              |
| `value`          | int              | Ihr Wert für den Computer                                                                                                                                                                                                                                                                                                                                                                      |
| `mobs`           | Liste            | Der Mob für jede Seite, die erste Seite zuerst. `mob` gibt einen für beide                                                                                                                                                                                                                                                                                                                     |
| `moves`          | Liste            | Schritte als Objekte: `steps`, eine Liste von Versätzen `[file, rank]` vom eigenen Ende der Seite aus gesehen; `slides`, um weiterzuziehen, bis etwas im Weg ist; `captures`, `both` (der Standard), `never`, `only` oder `hop`, das eine Figur der anderen Seite auf das leere Feld dahinter überspringt und sie schlägt; und `firstRange`, wie viele Schritte sie beim ersten Zug gehen darf |
| `royal`          | wahr oder falsch | `true`: Die Seite verliert, wenn diese Figur mattgesetzt ist, und kein Zug darf sie angegriffen lassen. `false`: Die Figur ist nicht königlich, und Matt beendet das Spiel nicht über sie. Ohne königliche Figur verliert eine Seite, die keinen Zug mehr hat                                                                                                                                  |
| `enPassant`      | wahr oder falsch | `true`: Darf eine Figur schlagen, die gerade zwei Felder an ihr vorbeigezogen ist. `false`: Dieser Schlag ist nicht erlaubt                                                                                                                                                                                                                                                                    |
| `castles`        | Text             | Eine Partnerfigur: Diese Figur zieht zwei Felder auf einen unbewegten Partner zu, der über sie springt                                                                                                                                                                                                                                                                                         |
| `promotes`       | Liste            | Was sie auf der letzten Reihe werden darf. Die erste wird genommen, wenn der Zug keine andere nennt                                                                                                                                                                                                                                                                                            |

| Regel            | Was sie macht                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Eine Seite, die schlagen kann, muss schlagen                                                                                                                                                                                                                                                                                                |
| `chainCaptures`  | Nach einem schlagenden Sprung schlägt dieselbe Figur weiter, solange sie kann                                                                                                                                                                                                                                                               |
| `quietDraw`      | Wie viele Züge in Folge, beide Seiten gezählt, ohne Schlag und ohne Zug einer Figur, die sich umwandeln kann, vergehen dürfen, bevor das Spiel remis ist. 0 macht nie remis                                                                                                                                                                 |
| `respectsClaims` | `true`: Ein Spieler braucht die Erlaubnis des Anspruchs auf dem Feld (der Block des Feldes bei einem Klick auf das Feld oder eine Figur, das Startfeld bei `game board move`), um zu wählen, zu ziehen oder einen Platz zu nehmen; ein abgelehnter Spieler bekommt eine Chatzeile. `false` (der Standard): Ansprüche werden nicht abgefragt |
| `fakePlayers`    | `false`: Ein Fake-Spieler, etwa eine Maschine oder ein Werfer, wird bei jedem Klick und jeder Bewegung abgewiesen. `true` (der Standard): Er spielt wie jeder andere                                                                                                                                                                        |
| `reach`          | Wie viele Blöcke vom Startpunkt des Brettes ein Spieler in der Dimension des Brettes höchstens entfernt sein darf, um eine Figur oder ein Feld anzuklicken oder `game board move` zu nutzen. 0 (der Standard) setzt kein Limit                                                                                                              |
| `repeatDraw`     | Das Spiel ist remis, wenn dieselbe Stellung mit derselben Seite am Zug so oft vorkommt; 3 ist die dreifache Stellungswiederholung im Schach. Es zählen nur Stellungen seit dem letzten Schlag oder Zug einer Figur, die sich umwandeln kann. 0 macht nie remis                                                                              |

Eine Seite gehört dem ersten Spieler, der eine ihrer Figuren rechtsklickt, oder seinem Scoreboard-Team, wenn er in einem ist, sodass dann jedes Mitglied sie spielen kann. Eine Seite, die niemand hält, spielt der Computer, sobald die andere Seite vergeben ist, oder sofort, wenn `game board ai` eine Stufe für sie setzt; der Computer rechnet abseits des Server-Threads, und sein Zug wird auf ihm ausgeführt. Ein Rechtsklick auf eine Figur zeigt, wohin sie ziehen kann, dann ein Rechtsklick auf ein Feld oder eine Figur der anderen Seite zieht dorthin. `game board move` macht dasselbe mit Feldnamen wie `e2 e4`, mit einem Figurennamen am Ende für eine Umwandlung. Wenn ein Zug umwandelt und `promotes` mehr als eine Figur nennt, wählt der Spieler sie aus anklickbaren Optionen im Chat; ohne Wahl innerhalb von 10 Sekunden oder wenn der Spieler stattdessen aufs Brett klickt, gilt die erste. Der Computer wählt die, die er für die beste hält. Eine Figur, die schlägt, trifft die geschlagene zuerst, mit einem Hieb, einem roten Aufblitzen und einem Treffergeräusch, aber ohne Schaden, und die geschlagene Figur geht dann in ihre Reihe neben dem Brett.

`game board resign` gibt die Partie auf. `game board draw` bietet ein Remis an, das die andere Seite mit demselben Befehl annimmt; der Computer lehnt ab, wenn er besser steht. `game board takeback` bittet darum, den letzten Zug des Fragenden zurückzunehmen, und die andere Seite stimmt mit demselben Befehl zu; gegen den Computer wird er sofort zurückgenommen.

Ein Brett wird in den gespeicherten Daten der Welt als Liste seiner Züge gehalten. Wenn die Welt lädt oder das Pack neu lädt, wird die Stellung aus dieser Liste nachgespielt, die Figuren werden passend dazu wieder aufgestellt, und jede ältere Figur des Bretts wird entfernt.

Am Ende zahlt `result` dem Halter jeder Seite in sein Ziel aus, als Spieler- oder Teamzeile. Das Ergebnis geht an die Spieler in der Nähe des Bretts und an die, die eine Seite halten, als Karte `rdpl:board_result`, wenn eine Kartendatei diese ID setzt, und sonst als Chatzeile. Der Wortlaut steht in den Sprachdateien des Mods als `rdpl.game.board.<key>`.

---

[Inhalt](../../HOWTO.md#deutsch) · [← Zurück](07-generating-the-world.md) · [Weiter →](09-control-1.md)
