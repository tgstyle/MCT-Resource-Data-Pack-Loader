[Obsah](../../HOWTO.md#čeština) · [Další →](01-getting-started.md)

# Resource Data Pack Loader

**Jedna složka, která přepíše cokoli, co poskytuje Minecraft nebo mód, definuje nový obsah z JSONu a řídí, co se generuje, v každém světě, na klientech i serverech, a hráči přitom nemusí nic zapínat.**

Čtrnáct funkčních příkladů. Kterýkoli z nich stačí vložit rovnou do `rdploader` a podívat se, jak je každý soubor napsaný.

- [RDPLExamplePack.zip](../../example/RDPLExamplePack.zip) používá téměř každý druh souboru, který loader čte: bloky, předměty, tekutinu, kartu kreativního režimu, biomy, šablonu světa, dimenzi za bránou, worldgen, lektvar a jeho vaření, vesničana a obchody, recepty, kořist, přepisy vanilla věcí, zvuk, pokrok a funkci. Jeho readme říká, co zkontrolovat ve hře.
- [RDPLExampleOrePackVoid.zip](../../example/RDPLExampleOrePackVoid.zip) udělá z Overworldu prázdnotu, v níž worldgen visí ve vzduchu, jeden tvar na každé výškové pásmo, takže je každý dobře vidět zvlášť.
- [RDPLExampleVeinShapes.zip](../../example/RDPLExampleVeinShapes.zip) vloží do obyčejného Overworldu tři rudné žíly, každou s jiným vzorem (prostý, pruhovaný a trubicový), každou s bohatou, běžnou a chudou úrovní a s několika značkovacími bloky na povrchu nad ní, podle kterých se dá prospektovat.
- [RDPLExampleVeinShapesVoid.zip](../../example/RDPLExampleVeinShapesVoid.zip) zavěsí stejné tři vzory žil do prázdnoty, takže je každý tvar vidět celý.
- [RDPLExampleDeepWorld.zip](../../example/RDPLExampleDeepWorld.zip) sníží dno Overworldu na -320, takže pod vanilla světem leží 256 bloků vygenerovaného světa: přechod do hlubinného kamene, andezit mizející z břidlice, jeskyně ze šumu samotné hry vedené až úplně dolů a tři oblasti jeskyní, kterými se dá sestupovat, každá s vlastní výzdobou a atmosférou.
- [RDPLExampleContainers.zip](../../example/RDPLExampleContainers.zip) přidává bloky a nošené předměty s inventářem, ve všech velikostech od tří slotů po největší povolenou, s tabulkou kořisti, modelem truhly obarveným z vanilla listu, každou texturou nakreslenou jako pixelová mapa a váčkem a brašnou, které lze nosit v Curios.
- [RDPLExampleMegaCity32.zip](../../example/RDPLExampleMegaCity32.zip) vytvoří svět typu Dokonalá rovina zcela vyskládaný městskými čtvrtěmi, vyrostlými na tisíc pozemků a připnutými k počátku souřadnic, s betonovými ulicemi, kanalizací pod nimi, dvěma linkami metra pod ní a železnicí vedoucí městem, a s rámovými budovami vysokými až 123 bloků.
- [RDPLExampleMegaCity64.zip](../../example/RDPLExampleMegaCity64.zip) je totéž město se světem zvednutým na 512 a mraky zvednutými na 384, se stromy v ulicích a rámovými věžemi vysokými až 251 bloků na pozemcích širokých 16, 32 a 64. Město nemá okraj: každá čtvrť světa je samostatné město, takže ulice pokračují, kamkoli jdeš.
- [RDPLExampleCityCustomMap.zip](../../example/RDPLExampleCityCustomMap.zip) kreslí totéž město z mapy města místo losování: jedna mřížka znaků po 48 blocích na buňku, s paletou pojmenovávající ulice, náměstí, uličky a vážené výběry budov, takže plán bloků je rozvržený ručně.
- [MCTKamikazeDemo.zip](../../example/MCTKamikazeDemo.zip) postaví proti sobě čtyři frakce v aréně z podloží pod trvalou nocí: každá strana je skutečný vanilla tým scoreboardu, ke kterému se její moby při spawnu připojí, strana získává bod za každého moba jiné strany, kterého zabije, kolo končí kartou po dvou minutách a zápas tvoří tři kola.
- [RDPLExampleRaid.zip](../../example/RDPLExampleRaid.zip) postaví plochý svět kolem jedné z vesnic hry a při připojení dá hráči Zlověstné znamení: pět vln vanilla illagerů, čarodějnici a vlastní nájezdníky, kapitány nájezdu, vrhače seker a ničitele balíčku, znamení a Hrdinu vesnice jako vlastní efekty balíčku s ikonami z pixelových map, vlastní zvon balíčku, nápoj, který znamení vrátí, a funkce, které nájezd ukončí.
- [RDPLExampleGameHall.zip](../../example/RDPLExampleGameHall.zip) udělá z plochého světa herní halu: vážené kostky z balíčku, balíček karet s moby, který se sám zamíchá, a balíček karet osudu, který zůstane prázdný, dokud se nezamíchá, kelímek na kostky, který po kliknutí pravým tlačítkem hodí 2k6, kostkový souboj proti bance hraný po tazích, který rovnost rozhodne losem, a šachy a dámu hrané s moby proti počítači.
- [RDPLExampleColony.zip](../../example/RDPLExampleColony.zip) po zavření úvodu sám postaví pracovní dvůr a zadá vesničanům všechny druhy zakázek: horníka, jehož dosah roste s krumpáčem, dřevorubce, který si nasekané dřevo nechává, farmáře, který udržuje stálou zásobu pšenice, a nosiče, který tahá dlažební kameny; každou zakázku otevírá cedule, nástroj, najmutí nebo zásobní truhla.
- [RDPLExampleScripts.zip](../../example/RDPLExampleScripts.zip) ukazuje každou podobu skriptů na malém svatyňce: záznamy událostí se skripty vloženými přímo a ze souboru pro všech šest událostí, každý filtr, `every`, události, které skript ruší, dva předměty, které spouštějí skript při použití, a většinu toho, čeho `rdpl` dosáhne, od uložených dat a fází po skóre, karty a strukturu.

Tento průvodce platí pro verze 1.20.1 a 1.21.1. Čtou stejné balíčky; těch pár míst, kde se obě liší, je označeno **1.20.1** a **1.21.1**.

---

## Obsah

**Začínáme**
- [Co to je](01-getting-started.md#co-to-je)
- [Kam patří soubory](01-getting-started.md#kam-patří-soubory)
- [Čtení tabulek](01-getting-started.md#čtení-tabulek)
- [Jediné pravidlo](01-getting-started.md#jediné-pravidlo)
- [Organizace balíčků](01-getting-started.md#organizace-balíčků)
  - [Složky v závorkách](01-getting-started.md#složky-v-závorkách)
- [Balíčky zdrojů: který vyhraje](01-getting-started.md#balíčky-zdrojů-který-vyhraje)
  - [Seznam balíčků](01-getting-started.md#seznam-balíčků)

**Jak fungují balíčky**
- [Jak fungují definice](02-how-packs-work.md#jak-fungují-definice)
- [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)
- [Balíčky na straně serveru](02-how-packs-work.md#balíčky-na-straně-serveru)
- [Přejmenování v registru](02-how-packs-work.md#přejmenování-v-registru)
- [Mod API](02-how-packs-work.md#mod-api)
- [Balíčky psané pro 1.12.2](02-how-packs-work.md#balíčky-psané-pro-1122)

**Bloky a předměty**
- [Bloky](03-blocks-and-items-1.md#bloky)
- [Vysoké rostliny](03-blocks-and-items-1.md#vysoké-rostliny)
- [Kontejnery](03-blocks-and-items-1.md#kontejnery)
- [Typy slotů Curios](03-blocks-and-items-1.md#typy-slotů-curios)
- [Zvony](03-blocks-and-items-1.md#zvony)
- [Průchody](03-blocks-and-items-1.md#průchody)
- [Modely, stavy bloků a textury](03-blocks-and-items-1.md#modely-stavy-bloků-a-textury)
- [Jak donutit vanillu zacházet s tvým blokem správně](03-blocks-and-items-1.md#jak-donutit-vanillu-zacházet-s-tvým-blokem-správně)
- [Předměty](03-blocks-and-items-1.md#předměty)
  - [Odvozené předměty](03-blocks-and-items-1.md#odvozené-předměty)
- [Ohňostroje](03-blocks-and-items-1.md#ohňostroje)
- [Tekutiny](03-blocks-and-items-2.md#tekutiny)
- [Materiály, karty, zvuky, tagy](03-blocks-and-items-2.md#materiály-karty-zvuky-tagy)
- [Přepsání vlastností](03-blocks-and-items-2.md#přepsání-vlastností)
- [Skupiny tvrdosti](03-blocks-and-items-2.md#skupiny-tvrdosti)
- [Kompostovatelné](03-blocks-and-items-2.md#kompostovatelné)
- [Semínka z trávy](03-blocks-and-items-2.md#semínka-z-trávy)

**Výroba, kořist a obchod**
- [Zakázané bloky a předměty](04-crafting-loot-and-trade.md#zakázané-bloky-a-předměty)
- [Zámky předmětů](04-crafting-loot-and-trade.md#zámky-předmětů)
- [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)
- [Recepty pro pec a paliva](04-crafting-loot-and-trade.md#recepty-pro-pec-a-paliva)
- [Odebrání receptů](04-crafting-loot-and-trade.md#odebrání-receptů)
- [Výměna receptů](04-crafting-loot-and-trade.md#výměna-receptů)
- [Zámky receptů](04-crafting-loot-and-trade.md#zámky-receptů)
- [Pravidla výroby](04-crafting-loot-and-trade.md#pravidla-výroby)
- [Generátory](04-crafting-loot-and-trade.md#generátory)
- [Popisky předmětů](04-crafting-loot-and-trade.md#popisky-předmětů)
- [Podmíněné jazykové soubory](04-crafting-loot-and-trade.md#podmíněné-jazykové-soubory)
- [Lektvary, typy lektvarů a vaření](04-crafting-loot-and-trade.md#lektvary-typy-lektvarů-a-vaření)
- [Enchanty](04-crafting-loot-and-trade.md#enchanty)
- [Práce s kovadlinou](04-crafting-loot-and-trade.md#práce-s-kovadlinou)
- [Afixy a patice](04-crafting-loot-and-trade.md#afixy-a-patice)
- [Čarovací stůl](04-crafting-loot-and-trade.md#čarovací-stůl)
- [Spánek](04-crafting-loot-and-trade.md#spánek)
- [Dropy z bloků](04-crafting-loot-and-trade.md#dropy-z-bloků)
- [Sklizeň pravým tlačítkem](04-crafting-loot-and-trade.md#sklizeň-pravým-tlačítkem)
- [Těžení žil](04-crafting-loot-and-trade.md#těžení-žil)
- [Padající sloupce](04-crafting-loot-and-trade.md#padající-sloupce)
- [Rychlé opadávání listí](04-crafting-loot-and-trade.md#rychlé-opadávání-listí)
- [Pravidla růstu stromů](04-crafting-loot-and-trade.md#pravidla-růstu-stromů)
- [Šíření květin](04-crafting-loot-and-trade.md#šíření-květin)
- [Nošení](04-crafting-loot-and-trade.md#nošení)
- [Spárované dveře](04-crafting-loot-and-trade.md#spárované-dveře)
- [Přeměny pístem](04-crafting-loot-and-trade.md#přeměny-pístem)
- [Přeměny předmětů ve světě](04-crafting-loot-and-trade.md#přeměny-předmětů-ve-světě)
- [Chování dispenzerů](04-crafting-loot-and-trade.md#chování-dispenzerů)
- [Přeměny při výbuchu](04-crafting-loot-and-trade.md#přeměny-při-výbuchu)
- [Vkládání kořisti](04-crafting-loot-and-trade.md#vkládání-kořisti)
- [Odstranění kořisti](04-crafting-loot-and-trade.md#odstranění-kořisti)
- [Funkce a podmínky kořisti, které RDPL přidává](04-crafting-loot-and-trade.md#funkce-a-podmínky-kořisti-které-rdpl-přidává)
- [Krmiva k rozmnožování](04-crafting-loot-and-trade.md#krmiva-k-rozmnožování)
- [Kořist mobů](04-crafting-loot-and-trade.md#kořist-mobů)
- [Kořist hráčů](04-crafting-loot-and-trade.md#kořist-hráčů)
- [Předměty vázané k duši](04-crafting-loot-and-trade.md#předměty-vázané-k-duši)
- [Pestrost jídla](04-crafting-loot-and-trade.md#pestrost-jídla)
- [Vesničané a obchody](04-crafting-loot-and-trade.md#vesničané-a-obchody)
- [Potulný obchodník](04-crafting-loot-and-trade.md#potulný-obchodník)

**Tvorové a nebezpečí**
- [Varianty entit](05-creatures-and-hazards.md#varianty-entit)
  - [Rakety Ad Astra](05-creatures-and-hazards.md#rakety-ad-astra)
- [Úprava existujícího moba](05-creatures-and-hazards.md#úprava-existujícího-moba)
- [Typy entit](05-creatures-and-hazards.md#typy-entit)
- [Hodnosti mobů](05-creatures-and-hazards.md#hodnosti-mobů)
- [Odměny za maximální zdraví](05-creatures-and-hazards.md#odměny-za-maximální-zdraví)
- [Zakázky](05-creatures-and-hazards.md#zakázky)
- [Expozice](05-creatures-and-hazards.md#expozice)

**Svět**
- [Šablony světa](06-the-world-1.md#šablony-světa)
- [Herní pravidla](06-the-world-1.md#herní-pravidla)
- [Biomy](06-the-world-1.md#biomy)
- [Dimenze](06-the-world-1.md#dimenze)
  - [Planety Ad Astra](06-the-world-1.md#planety-ad-astra)
  - [Hvězdné systémy Ad Astra](06-the-world-1.md#hvězdné-systémy-ad-astra)
  - [Klíče mapy (Ad Astra)](06-the-world-1.md#klíče-mapy-ad-astra)
  - [Vesmírné stanice Ad Astra](06-the-world-1.md#vesmírné-stanice-ad-astra)
- [Portály a brány](06-the-world-1.md#portály-a-brány)
- [Hluboký svět](06-the-world-1.md#hluboký-svět)
- [Nebeská země](06-the-world-1.md#nebeská-země)
- [Oblasti jeskyní](06-the-world-2.md#oblasti-jeskyní)

**Generování světa**
- [Položky worldgenu](07-generating-the-world.md#položky-worldgenu)
- [Tvary](07-generating-the-world.md#tvary)
- [Rozptyly](07-generating-the-world.md#rozptyly)
- [Mapy struktur](07-generating-the-world.md#mapy-struktur)
- [Obnova struktur](07-generating-the-world.md#obnova-struktur)
- [Procedurální kobky](07-generating-the-world.md#procedurální-kobky)
- [Pozemky vesnic](07-generating-the-world.md#pozemky-vesnic)
- [Mapy rozložení měst](07-generating-the-world.md#mapy-rozložení-měst)
- [Souvislé město](07-generating-the-world.md#souvislé-město)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Předgenerování](07-generating-the-world.md#předgenerování)

**Herní režimy**
- [Úvod do světa](08-game-modes.md#úvod-do-světa)
- [Týmy](08-game-modes.md#týmy)
- [Bodování](08-game-modes.md#bodování)
- [Nájezdy](08-game-modes.md#nájezdy)
- [Karty](08-game-modes.md#karty)
- [Dialogy](08-game-modes.md#dialogy)
- [Kostky a balíčky karet](08-game-modes.md#kostky-a-balíčky-karet)
- [Deskové hry](08-game-modes.md#deskové-hry)

**Ovládání**
- [Skriptování](09-control-1.md#skriptování)
- [Vrstva ovládání](09-control-1.md#vrstva-ovládání)
- [Co dělá která skupina](09-control-1.md#co-dělá-která-skupina)

**Další módy**
- [Integrace Blast Plaster](10-other-mods.md#integrace-blast-plaster)
- [Soubory pro prohlížeč receptů](10-other-mods.md#soubory-pro-prohlížeč-receptů)

**Reference**
- [Seznamy hodnot](11-reference.md#seznamy-hodnot)
- [Klíče keybind, HUD a událostí klienta](11-reference.md#klíče-keybind-hud-a-událostí-klienta)
- [Seznam složek](11-reference.md#seznam-složek)
- [Příkazy](11-reference.md#příkazy)
- [Dobré vědět](11-reference.md#dobré-vědět)
- [Když něco nefunguje](11-reference.md#když-něco-nefunguje)
- [Bonus: úpravy vanilla hry](11-reference.md#bonus-úpravy-vanilla-hry)
- [Klíče, které se nepřenesly](11-reference.md#klíče-které-se-nepřenesly)

---

[Obsah](../../HOWTO.md#čeština) · [Další →](01-getting-started.md)
