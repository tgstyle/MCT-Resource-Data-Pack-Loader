[Inhalt](../../HOWTO.md#deutsch) · [Weiter →](01-getting-started.md)

# Resource Data Pack Loader

**Ein Ordner, der alles überschreibt, was Minecraft oder ein Mod mitbringt, neuen Inhalt aus JSON beschreibt und steuert, was generiert wird – in jeder Welt, auf Clients und Servern, ohne dass Spieler irgendetwas einschalten müssen.**

Fünfzehn fertige Beispiele. Leg eines davon direkt in `rdploader` und schau dir an, wie jede Datei geschrieben ist.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) deckt die meisten Möglichkeiten ab: Blöcke, Items, Biome, eine Dimension, eine Weltvorlage und jede Worldgen-Form.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) verwandelt die Oberwelt in eine leere Void-Welt, in der die Generierung frei in der Luft hängt, eine Form pro Höhenband, sodass jede einzeln gut zu sehen ist.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) legt drei Erzadern in eine gewöhnliche Oberwelt, eine pro Adermuster (einfach, gebändert und Röhre), jede mit reicher, normaler und armer Stufe und ein paar Markierungsblöcken an der Oberfläche darüber, nach denen man prospektieren kann.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) hängt dieselben drei Adermuster in eine leere Void-Welt, sodass jede Form ganz zu sehen ist.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) macht die Oberwelt zu einer Rubic-Welt mit 256 Blöcken generierter Welt unter der von Vanilla und 128 darüber: der Übergang zum Tiefenstein, moderne Rausch-Höhlen, Schluchten, gebänderte Erzadern, drei Höhlenregionen, durch die man absteigt, und schwebende Inseln darüber, die dasselbe Rauschen schneidet.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) fügt Blöcke und getragene Gegenstände hinzu, die ein Inventar halten, in jeder Größe von drei Plätzen bis zur größten erlaubten, mit einer Beutetabelle, dem aus dem Vanilla-Blatt eingefärbten Truhenmodell, jeder Textur als Pixelkarte gezeichnet und zwei Beuteln, die sich in Baubles tragen lassen.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) erzeugt eine Superflat-Welt mit einem absichtlich riesigen Dorf, auf tausend Grundstücke gewachsen und am Ursprung festgesetzt, mit Straßen aus Beton, Gehwegen, gestrichelter Mitte und Laternen, Kanälen unter den Straßen, zwei U-Bahn-Linien mit Stationen darunter und einer Eisenbahn durch die Stadt, und mit Gebäuden aus Strukturkarten in vier Größen und drei Fassaden statt aus Vanilla-Häusern.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) ist dieselbe Stadt auf einer Rubic-Welt mit Decke bei 512 und Wolken auf 384, sodass Türme 256 Blöcke über der Straße stehen, und jeder Bezirk würfelt eine Blocktiefe von 16, 32 oder 64, sodass sich ein grobes Raster mit einem feinen mischt. Die Stadt hat kein Ende: Jeder Bezirk der Welt ist eine Stadt für sich, und die Straßen führen weiter, wohin man auch geht.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) zeichnet dieselbe Stadt aus einer Stadtkarte, statt sie zu würfeln: ein Zeichenraster mit 48 Blöcken je Zelle und einer Palette für Straßen, Plätze, Gassen und gewichtete Gebäudeauswahlen, sodass der Blockplan von Hand gelegt ist.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) lässt vier Fraktionen in einer Bedrock-Arena unter ewiger Nacht aufeinander los: jede Seite ist ein echtes Vanilla-Scoreboard-Team, dem ihre Mobs beim Spawnen beitreten, eine Seite punktet für jeden Mob einer anderen Seite, den sie tötet, eine Runde endet nach zwei Minuten mit einer Karte, und drei Runden ergeben ein Match.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) legt eine flache Welt um ein Dorf, dessen Brunnen ein Glockenpavillon ist, und gibt dem Spieler beim Beitreten ein böses Omen: fünf Wellen aus Vanilla-Illagern, einer Hexe und den eigenen Plünderern, Raid-Hauptmännern, Axtwerfern und Verwüstern des Packs, das Omen und Held des Dorfes als eigene Effekte des Packs mit Pixelkarten-Symbolen, ein Trank, der das Omen zurückbringt, und die Funktionen, die den Raid beenden.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) braucht Galacticraft und setzt ein eigenes Sternsystem auf die Sternenkarte, mit einem Planeten, den man mit einer Rakete der Stufe 2 erreicht und der eigenen Himmel, eigene Schwerkraft, Tageslänge, eigenes Wetter und eigene Atmosphäre hat, einem Planeten, den man nur ansehen, aber nie betreten kann, und, mit GalaxySpace, einem Eisplaneten um Tau Ceti.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) macht aus einer flachen Welt eine Spielhalle: gewichtete Würfel des Packs, ein Mob-Deck, das sich selbst neu mischt, und ein Glücksdeck, das leer bleibt, bis man es mischt, einen Würfelbecher, der per Rechtsklick 2d6 würfelt, ein Würfelduell gegen das Haus, Zug um Zug gespielt, das einen Gleichstand per Losentscheid klärt, sowie Schach und Dame, mit Mobs gegen den Computer gespielt.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) baut von selbst einen Arbeitshof, sobald man das Intro schließt, und setzt Dorfbewohner als Arbeiter für jede Art von Arbeitsauftrag ein: einen Bergmann, dessen Reichweite mit seiner Spitzhacke wächst, einen Holzfäller, der behält, was er fällt, einen Bauern, der einen festen Weizenvorrat hält, und einen Träger, der Bruchstein schleppt, jeweils eröffnet per Schild, Werkzeug, Anheuern oder Vorratstruhe.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) zeigt jede Skriptform auf einem kleinen Schrein: Ereigniseinträge mit Inline- und Dateiskripten für alle sechs Ereignisse, jeden Filter, `every`, Ereignisse, die ein Skript abbricht, zwei Gegenstände, die beim Benutzen ein Skript ausführen, und einen Großteil dessen, was `rdpl` erreicht, von gespeicherten Daten und Stages bis zu Punkten, Karten und einer Struktur.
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
- [Packs für 1.20.1, 1.21.1 und 26.x](02-how-packs-work.md#packs-für-1201-1211-und-26x)

**Blöcke und Items**
- [Blöcke](03-blocks-and-items-1.md#blöcke)
- [Hohe Pflanzen](03-blocks-and-items-1.md#hohe-pflanzen)
- [Behälter](03-blocks-and-items-1.md#behälter)
- [Glocken](03-blocks-and-items-1.md#glocken)
- [Wegportale](03-blocks-and-items-1.md#wegportale)
- [Modelle, Blockstates und Texturen](03-blocks-and-items-1.md#modelle-blockstates-und-texturen)
- [Blockstates nach Typ](03-blocks-and-items-1.md#blockstates-nach-typ)
- [Damit Vanilla deinen Block richtig behandelt](03-blocks-and-items-1.md#damit-vanilla-deinen-block-richtig-behandelt)
- [Items](03-blocks-and-items-2.md#items)
  - [Abgeleitete Items](03-blocks-and-items-2.md#abgeleitete-items)
- [Feuerwerk](03-blocks-and-items-2.md#feuerwerk)
- [Flüssigkeiten](03-blocks-and-items-2.md#flüssigkeiten)
- [Materialien, Tabs, Sounds, Ore Dictionary](03-blocks-and-items-2.md#materialien-tabs-sounds-ore-dictionary)
- [Eigenschaften überschreiben](03-blocks-and-items-2.md#eigenschaften-überschreiben)
- [Härtegruppen](03-blocks-and-items-2.md#härtegruppen)
- [Grassamen](03-blocks-and-items-2.md#grassamen)

**Herstellung, Beute und Handel**
- [Deaktivierte Blöcke und Items](04-crafting-loot-and-trade.md#deaktivierte-blöcke-und-items)
- [Item-Sperren](04-crafting-loot-and-trade.md#item-sperren)
- [Item-Gewichte](04-crafting-loot-and-trade.md#item-gewichte)
- [Ofenrezepte und Brennstoffe](04-crafting-loot-and-trade.md#ofenrezepte-und-brennstoffe)
- [Rezept-Entfernungen](04-crafting-loot-and-trade.md#rezept-entfernungen)
- [Rezepttausch](04-crafting-loot-and-trade.md#rezepttausch)
- [Maschinenrezepte](04-crafting-loot-and-trade.md#maschinenrezepte)
- [Rezeptsperren](04-crafting-loot-and-trade.md#rezeptsperren)
- [Herstellungsregeln](04-crafting-loot-and-trade.md#herstellungsregeln)
- [Generatoren](04-crafting-loot-and-trade.md#generatoren)
- [Tooltips](04-crafting-loot-and-trade.md#tooltips)
- [Sprachtore](04-crafting-loot-and-trade.md#sprachtore)
- [Tränke, Trankarten und Brauen](04-crafting-loot-and-trade.md#tränke-trankarten-und-brauen)
- [Verzauberungen](04-crafting-loot-and-trade.md#verzauberungen)
- [Ambosswerk](04-crafting-loot-and-trade.md#ambosswerk)
- [Affixe und Fassungen](04-crafting-loot-and-trade.md#affixe-und-fassungen)
- [Zaubertisch](04-crafting-loot-and-trade.md#zaubertisch)
- [Schlafen](04-crafting-loot-and-trade.md#schlafen)
- [Blockdrops](04-crafting-loot-and-trade.md#blockdrops)
- [Zuchtnahrung](04-crafting-loot-and-trade.md#zuchtnahrung)
- [Ernten per Rechtsklick](04-crafting-loot-and-trade.md#ernten-per-rechtsklick)
- [Adernabbau](04-crafting-loot-and-trade.md#adernabbau)
- [Fallende Säulen](04-crafting-loot-and-trade.md#fallende-säulen)
- [Laubzerfall](04-crafting-loot-and-trade.md#laubzerfall)
- [Regeln für Baumwachstum](04-crafting-loot-and-trade.md#regeln-für-baumwachstum)
- [Blumenausbreitung](04-crafting-loot-and-trade.md#blumenausbreitung)
- [Tragen](04-crafting-loot-and-trade.md#tragen)
- [Gepaarte Türen](04-crafting-loot-and-trade.md#gepaarte-türen)
- [Spenderverhalten](04-crafting-loot-and-trade.md#spenderverhalten)
- [Kolbenumwandlungen](04-crafting-loot-and-trade.md#kolbenumwandlungen)
- [Gegenstandsumwandlungen in der Welt](04-crafting-loot-and-trade.md#gegenstandsumwandlungen-in-der-welt)
- [Explosionsumwandlungen](04-crafting-loot-and-trade.md#explosionsumwandlungen)
- [Beute-Injektionen](04-crafting-loot-and-trade.md#beute-injektionen)
- [Beute-Entfernungen](04-crafting-loot-and-trade.md#beute-entfernungen)
- [Moderne Beutetabellen-Namen](04-crafting-loot-and-trade.md#moderne-beutetabellen-namen)
- [Mobdrops](04-crafting-loot-and-trade.md#mobdrops)
- [Spielerbeute](04-crafting-loot-and-trade.md#spielerbeute)
- [Seelengebundene Gegenstände](04-crafting-loot-and-trade.md#seelengebundene-gegenstände)
- [Nahrungsvielfalt](04-crafting-loot-and-trade.md#nahrungsvielfalt)
- [Dorfbewohner und Handel](04-crafting-loot-and-trade.md#dorfbewohner-und-handel)

**Kreaturen und Gefahren**
- [Entity-Varianten](05-creatures-and-hazards-1.md#entity-varianten)
- [Einen vorhandenen Mob ändern](05-creatures-and-hazards-1.md#einen-vorhandenen-mob-ändern)
- [Entity-Typen](05-creatures-and-hazards-1.md#entity-typen)
- [Mob-Ränge](05-creatures-and-hazards-1.md#mob-ränge)
- [Belohnungen für maximale Gesundheit](05-creatures-and-hazards-1.md#belohnungen-für-maximale-gesundheit)
- [Arbeitsaufträge](05-creatures-and-hazards-2.md#arbeitsaufträge)
- [Expositionen](05-creatures-and-hazards-2.md#expositionen)

**Die Welt**
- [Weltvorlagen](06-the-world-1.md#weltvorlagen)
- [Spielregeln](06-the-world-1.md#spielregeln)
- [Biome](06-the-world-1.md#biome)
- [Dimensionen](06-the-world-1.md#dimensionen)
- [Galacticraft-Himmelskörper](06-the-world-1.md#galacticraft-himmelskörper)
- [Portale und Tore](06-the-world-2.md#portale-und-tore)
- [Rubic-Welten](06-the-world-2.md#rubic-welten)
- [Die Tiefenwelt](06-the-world-2.md#die-tiefenwelt)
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
- [Was jede Gruppe macht](09-control-2.md#was-jede-gruppe-macht)

**Andere Mods**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Blast Plaster Integration](10-other-mods.md#blast-plaster-integration)
- [Tinkers' Construct-Materialien](10-other-mods.md#tinkers-construct-materialien)
- [Mekanism-Infusionstypen](10-other-mods.md#mekanism-infusionstypen)
- [Grab-Mods](10-other-mods.md#grab-mods)
- [Rezept-Viewer-Dateien](10-other-mods.md#rezept-viewer-dateien)

**Referenz**
- [Wertelisten](11-reference.md#wertelisten)
- [Tasten-, HUD- und Client-Ereignis-Schlüssel](11-reference.md#tasten--hud--und-client-ereignis-schlüssel)
- [Rezeptbrücken](11-reference.md#rezeptbrücken)
- [Ordnerliste](11-reference.md#ordnerliste)
- [Befehle](11-reference.md#befehle)
- [Gut zu wissen](11-reference.md#gut-zu-wissen)
- [Wenn etwas nicht funktioniert](11-reference.md#wenn-etwas-nicht-funktioniert)
- [Bonus: Vanilla-Tweaks](11-reference.md#bonus-vanilla-tweaks)
- [Bonus: JEI-Plugin-Konflikt beheben](11-reference.md#bonus-jei-plugin-konflikt-beheben)
- [Bonus: weniger Startfehler](11-reference.md#bonus-weniger-startfehler)

---

[Inhalt](../../HOWTO.md#deutsch) · [Weiter →](01-getting-started.md)
