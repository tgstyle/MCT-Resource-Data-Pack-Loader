[Inhalt](../../HOWTO.md#deutsch) · [Weiter →](01-getting-started.md)

# Resource Data Pack Loader

**Ein Ordner, der alles überschreibt, was Minecraft oder ein Mod mitbringt, neuen Inhalt aus JSON beschreibt und steuert, was generiert wird – in jeder Welt, auf Clients und Servern, ohne dass Spieler irgendetwas einschalten müssen.**

Vierzehn fertige Beispiele. Leg eines davon direkt in `rdploader` und schau dir an, wie jede Datei geschrieben ist.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) nutzt fast jede Art von Datei, die der Loader liest: Blöcke, Items, ein Fluid, ein Kreativ-Tab, Biome, eine Weltvorlage, eine Dimension hinter einem Tor, Worldgen, einen Trank und sein Brauen, einen Dorfbewohner mit Handel, Rezepte, Beute, Änderungen an Vanilla-Dingen, einen Sound, einen Fortschritt und eine Funktion. Seine readme sagt, was im Spiel zu prüfen ist.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) verwandelt die Oberwelt in eine leere Void-Welt, in der die Generierung frei in der Luft hängt, eine Form pro Höhenband, sodass jede einzeln gut zu sehen ist.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) legt drei Erzadern in eine gewöhnliche Oberwelt, eine pro Adermuster (einfach, gebändert und Röhre), jede mit reicher, normaler und armer Stufe und ein paar Markierungsblöcken an der Oberfläche darüber, nach denen man prospektieren kann.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) hängt dieselben drei Adermuster in eine leere Void-Welt, sodass jede Form ganz zu sehen ist.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) senkt den Boden der Oberwelt auf -320, sodass 256 Blöcke generierter Welt unter der von Vanilla liegen: der Übergang zum Tiefenstein, Andesit, der aus dem Tiefenschiefer heraus übergeht, die eigenen Rausch-Höhlen des Spiels bis ganz nach unten und drei Höhlenregionen, durch die man absteigt, jede mit eigener Dekoration und Atmosphäre.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) fügt Blöcke und getragene Items hinzu, die ein Inventar halten, in jeder Größe von drei Plätzen bis zur größten erlaubten, mit einer Beutetabelle, dem aus dem Vanilla-Blatt eingefärbten Truhenmodell, jeder Textur als Pixelkarte gezeichnet und einem Beutel und einer Umhängetasche, die sich in Curios tragen lassen.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) erzeugt eine Superflat-Welt, Kante an Kante mit Stadtbezirken belegt, auf tausend Grundstücke gewachsen und am Ursprung festgesetzt, mit Betonstraßen, Kanälen darunter, zwei U-Bahn-Linien unter diesen und einer Eisenbahn quer durch die Stadt, und mit Rahmengebäuden bis zu 123 Blöcke hoch.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) ist dieselbe Stadt mit einer auf 512 angehobenen Welt und Wolken auf 384, mit Straßenbäumen und Rahmentürmen bis zu 251 Blöcke hoch auf Grundstücken von 16, 32 und 64 Blöcken Breite. Die Stadt hat kein Ende: Jeder Bezirk der Welt ist eine Stadt für sich, und die Straßen führen weiter, wohin man auch geht.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) zeichnet dieselbe Stadt aus einer Stadtkarte, statt sie zu würfeln: ein Zeichenraster mit 48 Blöcken je Zelle und einer Palette für Straßen, Plätze, Gassen und gewichtete Gebäudeauswahlen, sodass der Blockplan von Hand gelegt ist.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) lässt vier Fraktionen in einer Bedrock-Arena unter ewiger Nacht aufeinander los: jede Seite ist ein echtes Vanilla-Scoreboard-Team, dem ihre Mobs beim Spawnen beitreten, eine Seite punktet für jeden Mob einer anderen Seite, den sie tötet, eine Runde endet nach zwei Minuten mit einer Karte, und drei Runden ergeben ein Match.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) legt eine flache Welt um eines der Dörfer des Spiels und gibt dem Spieler beim Beitreten ein böses Omen: fünf Wellen aus Vanilla-Illagern, einer Hexe und den eigenen Plünderern, Raid-Hauptmännern, Axtwerfern und Verwüstern des Packs, das Omen und Held des Dorfes als eigene Effekte des Packs mit Pixelkarten-Symbolen, der eigene Glockenblock des Packs, ein Trank, der das Omen zurückbringt, und die Funktionen, die den Raid beenden.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) macht aus einer flachen Welt eine Spielhalle: gewichtete Würfel des Packs, ein Mob-Deck, das sich selbst neu mischt, und ein Glücksdeck, das leer bleibt, bis man es mischt, einen Würfelbecher, der per Rechtsklick 2d6 würfelt, ein Würfelduell gegen das Haus, Zug um Zug gespielt, das einen Gleichstand per Losentscheid klärt, sowie Schach und Dame, mit Mobs gegen den Computer gespielt.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) baut von selbst einen Arbeitshof, sobald man das Intro schließt, und setzt Dorfbewohner als Arbeiter für jede Art von Arbeitsauftrag ein: einen Bergmann, dessen Reichweite mit seiner Spitzhacke wächst, einen Holzfäller, der behält, was er fällt, einen Bauern, der einen festen Weizenvorrat hält, und einen Träger, der Bruchstein schleppt, jeweils eröffnet per Schild, Werkzeug, Anheuern oder Vorratstruhe.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) zeigt jede Skriptform auf einem kleinen Schrein: Ereigniseinträge mit Inline- und Dateiskripten für alle sechs Ereignisse, jeden Filter, `every`, Ereignisse, die ein Skript abbricht, zwei Gegenstände, die beim Benutzen ein Skript ausführen, und einen Großteil dessen, was `rdpl` erreicht, von gespeicherten Daten und Stages bis zu Punkten, Karten und einer Struktur.

Dieses Handbuch gilt für die Builds 1.20.1 und 1.21.1. Sie lesen dieselben Packs; die wenigen Stellen, an denen sich die beiden unterscheiden, sind mit **1.20.1** und **1.21.1** markiert.

---

## Inhalt

**Erste Schritte**
- [Was es ist](01-getting-started.md#was-es-ist)
- [Wo die Dateien liegen](01-getting-started.md#wo-die-dateien-liegen)
- [Die Tabellen lesen](01-getting-started.md#die-tabellen-lesen)
- [Die eine Regel](01-getting-started.md#die-eine-regel)
- [Packs organisieren](01-getting-started.md#packs-organisieren)
  - [Ordner in Klammern](01-getting-started.md#ordner-in-klammern)
- [Ressourcenpakete: wer gewinnt](01-getting-started.md#ressourcenpakete-wer-gewinnt)
  - [Die Pack-Liste](01-getting-started.md#die-pack-liste)

**Wie Packs funktionieren**
- [Wie Definitionen funktionieren](02-how-packs-work.md#wie-definitionen-funktionieren)
- [Was du überschreiben kannst](02-how-packs-work.md#was-du-überschreiben-kannst)
- [Packs nur auf dem Server](02-how-packs-work.md#packs-nur-auf-dem-server)
- [Registry-Umbenennungen](02-how-packs-work.md#registry-umbenennungen)
- [Mod-API](02-how-packs-work.md#mod-api)
- [Packs für 1.12.2](02-how-packs-work.md#packs-für-1122)

**Blöcke und Items**
- [Blöcke](03-blocks-and-items-1.md#blöcke)
- [Hohe Pflanzen](03-blocks-and-items-1.md#hohe-pflanzen)
- [Behälter](03-blocks-and-items-1.md#behälter)
- [Curios-Slot-Typen](03-blocks-and-items-1.md#curios-slot-typen)
- [Glocken](03-blocks-and-items-1.md#glocken)
- [Wegportale](03-blocks-and-items-1.md#wegportale)
- [Modelle, Blockstates und Texturen](03-blocks-and-items-1.md#modelle-blockstates-und-texturen)
- [Damit Vanilla deinen Block richtig behandelt](03-blocks-and-items-1.md#damit-vanilla-deinen-block-richtig-behandelt)
- [Items](03-blocks-and-items-1.md#items)
  - [Abgeleitete Items](03-blocks-and-items-1.md#abgeleitete-items)
- [Feuerwerk](03-blocks-and-items-1.md#feuerwerk)
- [Flüssigkeiten](03-blocks-and-items-2.md#flüssigkeiten)
- [Materialien, Tabs, Sounds, Tags](03-blocks-and-items-2.md#materialien-tabs-sounds-tags)
- [Eigenschaften überschreiben](03-blocks-and-items-2.md#eigenschaften-überschreiben)
- [Härtegruppen](03-blocks-and-items-2.md#härtegruppen)
- [Kompostierbare Items](03-blocks-and-items-2.md#kompostierbare-items)
- [Grassamen](03-blocks-and-items-2.md#grassamen)

**Herstellung, Beute und Handel**
- [Deaktivierte Blöcke und Items](04-crafting-loot-and-trade.md#deaktivierte-blöcke-und-items)
- [Item-Sperren](04-crafting-loot-and-trade.md#item-sperren)
- [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)
- [Ofenrezepte und Brennstoffe](04-crafting-loot-and-trade.md#ofenrezepte-und-brennstoffe)
- [Rezept-Entfernungen](04-crafting-loot-and-trade.md#rezept-entfernungen)
- [Rezepttausch](04-crafting-loot-and-trade.md#rezepttausch)
- [Rezeptsperren](04-crafting-loot-and-trade.md#rezeptsperren)
- [Herstellungsregeln](04-crafting-loot-and-trade.md#herstellungsregeln)
- [Generatoren](04-crafting-loot-and-trade.md#generatoren)
- [Tooltips](04-crafting-loot-and-trade.md#tooltips)
- [Bedingte Sprachdateien](04-crafting-loot-and-trade.md#bedingte-sprachdateien)
- [Tränke, Trankarten und Brauen](04-crafting-loot-and-trade.md#tränke-trankarten-und-brauen)
- [Verzauberungen](04-crafting-loot-and-trade.md#verzauberungen)
- [Ambosswerk](04-crafting-loot-and-trade.md#ambosswerk)
- [Affixe und Fassungen](04-crafting-loot-and-trade.md#affixe-und-fassungen)
- [Zaubertisch](04-crafting-loot-and-trade.md#zaubertisch)
- [Schlafen](04-crafting-loot-and-trade.md#schlafen)
- [Blockdrops](04-crafting-loot-and-trade.md#blockdrops)
- [Ernten per Rechtsklick](04-crafting-loot-and-trade.md#ernten-per-rechtsklick)
- [Adernabbau](04-crafting-loot-and-trade.md#adernabbau)
- [Fallende Säulen](04-crafting-loot-and-trade.md#fallende-säulen)
- [Laubzerfall](04-crafting-loot-and-trade.md#laubzerfall)
- [Regeln für Baumwachstum](04-crafting-loot-and-trade.md#regeln-für-baumwachstum)
- [Blumenausbreitung](04-crafting-loot-and-trade.md#blumenausbreitung)
- [Tragen](04-crafting-loot-and-trade.md#tragen)
- [Gepaarte Türen](04-crafting-loot-and-trade.md#gepaarte-türen)
- [Kolbenumwandlungen](04-crafting-loot-and-trade.md#kolbenumwandlungen)
- [Gegenstandsumwandlungen in der Welt](04-crafting-loot-and-trade.md#gegenstandsumwandlungen-in-der-welt)
- [Spenderverhalten](04-crafting-loot-and-trade.md#spenderverhalten)
- [Explosionsumwandlungen](04-crafting-loot-and-trade.md#explosionsumwandlungen)
- [Beute-Injektionen](04-crafting-loot-and-trade.md#beute-injektionen)
- [Beute entfernen](04-crafting-loot-and-trade.md#beute-entfernen)
- [Beutefunktionen und -bedingungen, die RDPL hinzufügt](04-crafting-loot-and-trade.md#beutefunktionen-und--bedingungen-die-rdpl-hinzufügt)
- [Zuchtnahrung](04-crafting-loot-and-trade.md#zuchtnahrung)
- [Mob-Beute](04-crafting-loot-and-trade.md#mob-beute)
- [Spielerbeute](04-crafting-loot-and-trade.md#spielerbeute)
- [Seelengebundene Gegenstände](04-crafting-loot-and-trade.md#seelengebundene-gegenstände)
- [Nahrungsvielfalt](04-crafting-loot-and-trade.md#nahrungsvielfalt)
- [Dorfbewohner und Handel](04-crafting-loot-and-trade.md#dorfbewohner-und-handel)
- [Wanderhändler](04-crafting-loot-and-trade.md#wanderhändler)

**Kreaturen und Gefahren**
- [Entity-Varianten](05-creatures-and-hazards.md#entity-varianten)
  - [Ad Astra-Raketen](05-creatures-and-hazards.md#ad-astra-raketen)
- [Einen vorhandenen Mob ändern](05-creatures-and-hazards.md#einen-vorhandenen-mob-ändern)
- [Entity-Typen](05-creatures-and-hazards.md#entity-typen)
- [Mob-Ränge](05-creatures-and-hazards.md#mob-ränge)
- [Belohnungen für maximale Gesundheit](05-creatures-and-hazards.md#belohnungen-für-maximale-gesundheit)
- [Arbeitsaufträge](05-creatures-and-hazards.md#arbeitsaufträge)
- [Expositionen](05-creatures-and-hazards.md#expositionen)

**Die Welt**
- [Weltvorlagen](06-the-world-1.md#weltvorlagen)
- [Spielregeln](06-the-world-1.md#spielregeln)
- [Biome](06-the-world-1.md#biome)
- [Dimensionen](06-the-world-1.md#dimensionen)
  - [Ad Astra-Planeten](06-the-world-1.md#ad-astra-planeten)
  - [Ad Astra-Sternsysteme](06-the-world-1.md#ad-astra-sternsysteme)
  - [Schlüssel der Sternkarte (Ad Astra)](06-the-world-1.md#schlüssel-der-sternkarte-ad-astra)
  - [Ad Astra-Raumstationen](06-the-world-1.md#ad-astra-raumstationen)
- [Portale und Tore](06-the-world-1.md#portale-und-tore)
- [Die Tiefenwelt](06-the-world-1.md#die-tiefenwelt)
- [Himmelsland](06-the-world-1.md#himmelsland)
- [Höhlenregionen](06-the-world-2.md#höhlenregionen)

**Die Welt generieren**
- [Worldgen-Einträge](07-generating-the-world.md#worldgen-einträge)
- [Formen](07-generating-the-world.md#formen)
- [Verteilung](07-generating-the-world.md#verteilung)
- [Strukturkarten](07-generating-the-world.md#strukturkarten)
- [Wiederkehrende Strukturen](07-generating-the-world.md#wiederkehrende-strukturen)
- [Prozedurale Verliese](07-generating-the-world.md#prozedurale-verliese)
- [Dorfgrundstücke](07-generating-the-world.md#dorfgrundstücke)
- [Stadtpläne](07-generating-the-world.md#stadtpläne)
- [Durchgehende Stadt](07-generating-the-world.md#durchgehende-stadt)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Vorgenerierung](07-generating-the-world.md#vorgenerierung)

**Spielmodi**
- [Welt-Intro](08-game-modes.md#welt-intro)
- [Teams](08-game-modes.md#teams)
- [Wertung](08-game-modes.md#wertung)
- [Raids](08-game-modes.md#raids)
- [Karten](08-game-modes.md#karten)
- [Dialoge](08-game-modes.md#dialoge)
- [Würfel und Decks](08-game-modes.md#würfel-und-decks)
- [Brettspiele](08-game-modes.md#brettspiele)

**Steuerung**
- [Skripte](09-control-1.md#skripte)
- [Die Steuerungsebene](09-control-1.md#die-steuerungsebene)
- [Was jede Gruppe macht](09-control-1.md#was-jede-gruppe-macht)

**Andere Mods**
- [Blast Plaster Integration](10-other-mods.md#blast-plaster-integration)
- [Rezept-Viewer-Dateien](10-other-mods.md#rezept-viewer-dateien)

**Referenz**
- [Wertelisten](11-reference.md#wertelisten)
- [Tasten-, HUD- und Client-Ereignis-Schlüssel](11-reference.md#tasten--hud--und-client-ereignis-schlüssel)
- [Ordnerliste](11-reference.md#ordnerliste)
- [Befehle](11-reference.md#befehle)
- [Gut zu wissen](11-reference.md#gut-zu-wissen)
- [Wenn etwas nicht funktioniert](11-reference.md#wenn-etwas-nicht-funktioniert)
- [Bonus: Vanilla-Tweaks](11-reference.md#bonus-vanilla-tweaks)
- [Schlüssel, die nicht übernommen wurden](11-reference.md#schlüssel-die-nicht-übernommen-wurden)

---

[Inhalt](../../HOWTO.md#deutsch) · [Weiter →](01-getting-started.md)
