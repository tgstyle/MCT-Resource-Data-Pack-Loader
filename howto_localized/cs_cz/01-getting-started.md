[Obsah](../../HOWTO.md#čeština) · [← Předchozí](00-resource-data-pack-loader.md) · [Další →](02-how-packs-work.md)

# Začínáme

## Co to je

*začínáme*

Resource Data Pack Loader (RDPL) čte jedinou složku, `rdploader`, a dělá tři věci:

- **Přepisy.** Soubor ve složce nahradí ten, který by načetla hra nebo mód. Žádný přepínač, žádné nastavení pro jednotlivé světy, nic, co by hráči museli zapínat.
- **Nový obsah.** Definice v JSONu registrují bloky, předměty, tekutiny, biomy, dimenze, lektvary a vesničany. Žádná Java, žádný jar.
- **Ovládání.** Zablokuj generování rud, biomů, struktur nebo receptů, zploštěj podloží, nastav míru spawnu, vyprázdni Overworld, nastav výchozí hodnoty světa.

## Kam patří soubory

*začínáme*

Každá cesta v tomto průvodci je psaná od `assets/` dál, takže `<namespace>/blocks/*.json` je na disku `assets/mypack/blocks/ruby_ore.json` pro balíček s namespace `mypack`. Každá sekce pod svým nadpisem opakuje vlastní cestu s poznámkou, čím se ta cesta stane.

| Cesta                                                                                           | Co obsahuje                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `<namespace>/blocks/*.json`                                                                     | Definice bloků. [Bloky](03-blocks-and-items-1.md#bloky)                                                                                                                                                                                        |
| `<namespace>/items/*.json`                                                                      | Definice předmětů. [Předměty](03-blocks-and-items-2.md#předměty)                                                                                                                                                                               |
| `<namespace>/fluids/*.json`                                                                     | Tekutiny s blokem a kbelíkem. [Tekutiny](03-blocks-and-items-2.md#tekutiny)                                                                                                                                                                    |
| `<namespace>/fluid_rules/*.json`                                                                | Reakce na vanilla vodu a lávu. [Pravidla pro vodu a lávu](03-blocks-and-items-2.md#pravidla-pro-vodu-a-lávu)                                                                                                                                   |
| `<namespace>/materials/*.json`                                                                  | Materiály nástrojů a brnění. [Materiály, karty, zvuky, slovník rud](03-blocks-and-items-2.md#materiály-karty-zvuky-slovník-rud)                                                                                                                |
| `<namespace>/tabs/*.json`                                                                       | Karty kreativního režimu. [Materiály, karty, zvuky, slovník rud](03-blocks-and-items-2.md#materiály-karty-zvuky-slovník-rud)                                                                                                                   |
| `<namespace>/sounds/*.json`                                                                     | Zvukové události. [Materiály, karty, zvuky, slovník rud](03-blocks-and-items-2.md#materiály-karty-zvuky-slovník-rud)                                                                                                                           |
| `<namespace>/oredict/*.json`                                                                    | Názvy ze slovníku rud. [Materiály, karty, zvuky, slovník rud](03-blocks-and-items-2.md#materiály-karty-zvuky-slovník-rud)                                                                                                                      |
| `<namespace>/biomes/*.json`                                                                     | Definice biomů. [Biomy](06-the-world-1.md#biomy)                                                                                                                                                                                               |
| `<namespace>/worldgen/*.json`                                                                   | Co se generuje a kde. [Položky worldgenu](07-generating-the-world.md#položky-worldgenu)                                                                                                                                                        |
| `<namespace>/caveregions/*.json`                                                                | Pojmenované oblasti rozprostřené po podzemí. [Oblasti jeskyní](06-the-world-2.md#oblasti-jeskyní)                                                                                                                                              |
| `<namespace>/dimensions/*.json`                                                                 | Definice dimenzí. [Dimenze](06-the-world-1.md#dimenze)                                                                                                                                                                                         |
| `<namespace>/celestial/*.json`                                                                  | Hvězdné soustavy a tělesa pro mapu Galacticraftu. [Tělesa Galacticraftu](06-the-world-1.md#tělesa-galacticraftu)                                                                                                                               |
| `<namespace>/worldtemplates/*.json`                                                             | Nastavení celého světa v jednom souboru. [Šablony světa](06-the-world-1.md#šablony-světa)                                                                                                                                                      |
| `<namespace>/worldintro/*.json`                                                                 | Stránky zobrazené, když hráč vstoupí do světa. [Úvod do světa](08-game-modes.md#úvod-do-světa)                                                                                                                                                 |
| `<namespace>/gates/*.json`                                                                      | Podmínky pro portály a dimenze. [Portály a brány](06-the-world-2.md#portály-a-brány)                                                                                                                                                           |
| `<namespace>/gamerules/*.json`                                                                  | Herní pravidla pro nové světy. [Herní pravidla](06-the-world-1.md#herní-pravidla)                                                                                                                                                              |
| `<namespace>/teams/*.json`                                                                      | Strany na vanilla scoreboardu a to, co se k nim připojuje. [Týmy](08-game-modes.md#týmy)                                                                                                                                                       |
| `<namespace>/scoring/*.json`                                                                    | Cíle, body a způsob, jak zápas končí. [Bodování](08-game-modes.md#bodování)                                                                                                                                                                    |
| `<namespace>/raids/*.json`                                                                      | Vlny, které přijdou na vesnici, když do ní hráč přinese znamení. [Nájezdy](08-game-modes.md#nájezdy)                                                                                                                                           |
| `<namespace>/entities/*.json`                                                                   | Varianty entit postavené na entitách, které už existují. [Varianty entit](05-creatures-and-hazards-1.md#varianty-entit)                                                                                                                        |
| `<namespace>/hardness/*.json`                                                                   | Doba těžby a násobiče výbuchu pro skupiny bloků. [Skupiny tvrdosti](03-blocks-and-items-2.md#skupiny-tvrdosti)                                                                                                                                 |
| `<namespace>/ranks/*.json`                                                                      | Náhodné úrovně, které mob získá při objevení: zdraví navíc, poškození, efekty, kořist a jmenovka. [Hodnosti mobů](05-creatures-and-hazards-1.md#hodnosti-mobů)                                                                                 |
| `<namespace>/hearts/*.json`                                                                     | Srdce navíc, která hráč získá za pokroky, pestrý jídelníček nebo skóre týmu a která se ukládají u hráče, a způsoby, jak o ně zase přijít. [Odměny za maximální zdraví](05-creatures-and-hazards-1.md#odměny-za-maximální-zdraví)               |
| `<namespace>/orders/*.json`                                                                     | Práce, které varianty entit vykonávají pro hráče u truhly. [Zakázky](05-creatures-and-hazards-2.md#zakázky)                                                                                                                                    |
| `<namespace>/exposures/*.json`                                                                  | Nebezpečí, která vystavují hráče účinku poblíž pojmenovaných bloků, při nošení pojmenovaných předmětů nebo v pojmenovaných dimenzích, biomech, strukturách, oblastech jeskyní nebo výškách. [Expozice](05-creatures-and-hazards-2.md#expozice) |
| `<namespace>/enchanting/*.json`                                                                 | Co čarovací stůl nabízí, žádá a bere: podle očarování, podle předmětu a celkově. [Čarovací stůl](04-crafting-loot-and-trade.md#čarovací-stůl)                                                                                                  |
| `<namespace>/sleeping/*.json`                                                                   | Zda postel nastavuje místo oživení, kolik hráčů musí spát, aby se přeskočila noc, a hlášky, které zazní, když hráči usnou, vstanou a přijde ráno. [Spánek](04-crafting-loot-and-trade.md#spánek)                                               |
| `<namespace>/overrides/<target>/<name>.json`                                                    | Vlastnosti existujících bloků, předmětů a typů lektvarů, změněné na místě. [Přepsání vlastností](03-blocks-and-items-2.md#přepsání-vlastností)                                                                                                 |
| `<namespace>/villages/*.json`                                                                   | Pozemky, které mohou vesnice stavět. [Pozemky vesnic](07-generating-the-world.md#pozemky-vesnic)                                                                                                                                               |
| `<namespace>/pathintersects/*.json`                                                             | Vzory malované tam, kde se vesnické cesty protínají. [Cesty vesnic](09-control-2.md#cesty-vesnic)                                                                                                                                              |
| `<namespace>/structuremaps/*.json`                                                              | Šablony složené do jedné velké budovy na mřížce. [Mapy struktur](07-generating-the-world.md#mapy-struktur)                                                                                                                                     |
| `<namespace>/citymaps/*.json`                                                                   | Nakreslený plán ulic, podle kterého se vesnice rozloží místo toho, aby rostla. [Mapy rozložení měst](07-generating-the-world.md#mapy-rozložení-měst)                                                                                           |
| `<namespace>/portalframes/*.json`                                                               | Rámy, které může hráč postavit a zapálit. [Rámy portálů](06-the-world-2.md#rámy-portálů)                                                                                                                                                       |
| `<namespace>/blastplaster/*.json`                                                               | Co Blast Plaster udělá po výbuchu, podle dimenze. [Integrace Blast Plaster](10-other-mods.md#integrace-blast-plaster)                                                                                                                          |
| `<namespace>/structures/*.nbt`                                                                  | Šablony pro sazenice, `imprint` a přepisy módů. [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)                                                                                                                                      |
| `<namespace>/recipes/*.json`                                                                    | Recepty na výrobu, přidané nebo nahrazené. [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)                                                                                                                                           |
| `<namespace>/recipe_removals/*.json`                                                            | Recepty smazané podle názvu, namespace nebo výstupu. [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)                                                                                                                                 |
| `<namespace>/recipe_swaps/*.json`                                                               | Předmět nahrazený jiným ve výrobních a pecních receptech. [Výměna receptů](04-crafting-loot-and-trade.md#výměna-receptů)                                                                                                                       |
| `<namespace>/recipe_bridges/*.json`                                                             | Jak RDPL dosáhne na seznam strojových receptů jiného módu. [Strojové recepty](04-crafting-loot-and-trade.md#strojové-recepty)                                                                                                                  |
| `<namespace>/machine_recipes/*.json`                                                            | Strojové recepty přidané nebo odebrané přes most. [Strojové recepty](04-crafting-loot-and-trade.md#strojové-recepty)                                                                                                                           |
| `<namespace>/tinker_materials/*.json`                                                           | Materiály přidané do Tinkers' Construct. [Materiály pro Tinkers' Construct](10-other-mods.md#materiály-pro-tinkers-construct)                                                                                                                  |
| `<namespace>/infusion_types/*.json`                                                             | Typy infuzí přidané do Mekanism. [Typy infuzí Mekanism](10-other-mods.md#typy-infuzí-mekanism)                                                                                                                                                 |
| `<namespace>/recipe_locks/*.json`                                                               | Recepty, které zůstávají zavřené, dokud hráč nezíská pokrok. [Zámky receptů](04-crafting-loot-and-trade.md#zámky-receptů)                                                                                                                      |
| `<namespace>/craft_rules/*.json`                                                                | Co dané výrobní recepty vyrobí, co po nich zbyde a kdo je smí vyrábět. [Pravidla výroby](04-crafting-loot-and-trade.md#pravidla-výroby)                                                                                                        |
| `<namespace>/for_each/*.json`                                                                   | Generátory, které zapisují soubory balíčku podle šablony, jednou pro každou shodu. [Generátory](04-crafting-loot-and-trade.md#generátory)                                                                                                      |
| `<namespace>/spawn_locks/*.json`                                                                | Moby, které se neobjeví, dokud neplatí podmínky. [Zámky spawnu](05-creatures-and-hazards-1.md#zámky-spawnu)                                                                                                                                    |
| `<namespace>/spawn_swaps/*.json`                                                                | Mobové, kteří se spawnují, jsou nahrazeni jinými, případně s přidanými kopiemi. [Výměny spawnů](05-creatures-and-hazards-1.md#výměny-spawnů)                                                                                                   |
| `<namespace>/hurt_rules/*.json`                                                                 | Moby, které ubližují jiným mobům, jsou zrušeny nebo spustí funkci. [Pravidla zranění](05-creatures-and-hazards-1.md#pravidla-zranění)                                                                                                          |
| `<namespace>/zones/*.json`                                                                      | Pevné oblasti, kde hráči nesmějí ničit, pokládat, používat, otevírat nebo létat. [Pravidla zón](08-game-modes.md#pravidla-zón)                                                                                                                 |
| `<namespace>/schedules/*.json`                                                                  | Funkce spouštěná časovačem, jednou nebo opakovaně, jako server. [Časovače](05-creatures-and-hazards-1.md#časovače)                                                                                                                             |
| `<namespace>/scripts/events/*.json`                                                             | Skript spuštěný, když nastane herní událost, například položení bloku nebo přihlášení hráče. [Skriptování](09-control-1.md#skriptování)                                                                                                        |
| `<namespace>/scripts/registries/*.json`                                                         | Skript spuštěný, když hra registruje věci, aby přidal předměty do registru. [Skripty registrů](09-control-1.md#skripty-registrů)                                                                                                               |
| `<namespace>/commands/*.json`                                                                   | Příkazy, které balíček přidává, spouští funkce nebo skript. [Příkazy balíčku](11-reference.md#příkazy-balíčku)                                                                                                                                 |
| `<namespace>/syncdata/*.json`                                                                   | Pojmenované hodnoty uložené pro každého hráče i pro svět, které nastavují a zobrazují karty, dialogy, příkazy a skripty. [Synchronizovaná data](05-creatures-and-hazards-1.md#synchronizovaná-data)                                            |
| `<namespace>/command_guards/*.json`                                                             | Blokuje hráčům jiný příkaz, dokud neplatí podmínka. [Strážci příkazů](11-reference.md#strážci-příkazů)                                                                                                                                         |
| `<namespace>/item_locks/*.json`                                                                 | Předměty skryté v seznamech hráče, dokud nezíská pokrok. [Zámky předmětů](04-crafting-loot-and-trade.md#zámky-předmětů)                                                                                                                        |
| `<namespace>/weights/*.json`                                                                    | Váha předmětů, limit nošení a stupně zatížení. [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                                    |
| `<namespace>/disabled/*.json`                                                                   | Bloky a předměty vyřazené ze hry. [Zakázané bloky a předměty](04-crafting-loot-and-trade.md#zakázané-bloky-a-předměty)                                                                                                                         |
| `<namespace>/furnace/*.json`                                                                    | Přidané a odebrané recepty pro pec. [Recepty pro pec a paliva](04-crafting-loot-and-trade.md#recepty-pro-pec-a-paliva)                                                                                                                         |
| `<namespace>/tooltips/*.json`                                                                   | Další řádky popisků. [Popisky předmětů](04-crafting-loot-and-trade.md#popisky-předmětů)                                                                                                                                                        |
| `<namespace>/fuels/*.json`                                                                      | Doby hoření. [Recepty pro pec a paliva](04-crafting-loot-and-trade.md#recepty-pro-pec-a-paliva)                                                                                                                                                |
| `<namespace>/brewing/*.json`                                                                    | Recepty pro varný stojan. [Lektvary, typy lektvarů a vaření](04-crafting-loot-and-trade.md#lektvary-typy-lektvarů-a-vaření)                                                                                                                    |
| `<namespace>/potions/*.json`                                                                    | Efekty lektvarů. [Lektvary, typy lektvarů a vaření](04-crafting-loot-and-trade.md#lektvary-typy-lektvarů-a-vaření)                                                                                                                             |
| `<namespace>/potion_types/*.json`                                                               | Lektvary v lahvičkách sestavené z těchto efektů. [Lektvary, typy lektvarů a vaření](04-crafting-loot-and-trade.md#lektvary-typy-lektvarů-a-vaření)                                                                                             |
| `<namespace>/enchantments/*.json`                                                               | Vlastní enchanty. [Enchanty](04-crafting-loot-and-trade.md#enchanty)                                                                                                                                                                           |
| `<namespace>/villagers/*.json`                                                                  | Profese vesničanů. [Vesničané a obchody](04-crafting-loot-and-trade.md#vesničané-a-obchody)                                                                                                                                                    |
| `<namespace>/trades/*.json`                                                                     | Co které povolání nakupuje a prodává. [Vesničané a obchody](04-crafting-loot-and-trade.md#vesničané-a-obchody)                                                                                                                                 |
| `<namespace>/loot_tables/*.json`                                                                | Tabulky kořisti, nahrazené. [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)                                                                                                                                                          |
| `<namespace>/loot_injections/*.json`                                                            | Pooly přidané do tabulek, které už existují, vybrané podle tabulky, jmenného prostoru, vzoru nebo druhu. [Vkládání do kořisti](04-crafting-loot-and-trade.md#vkládání-do-kořisti)                                                              |
| `<namespace>/loot_removals/*.json`                                                              | Položky vyjmuté z tabulky, která už existuje, nebo v ní změněné, nebo celá tabulka vyprázdněná. [Odstranění z kořisti](04-crafting-loot-and-trade.md#odstranění-z-kořisti)                                                                     |
| `<namespace>/block_drops/*.json`                                                                | Doplňkové nebo náhradní dropy pro bloky, které balíček nevlastní. [Dropy z bloků](04-crafting-loot-and-trade.md#dropy-z-bloků)                                                                                                                 |
| `<namespace>/breeding/*.json`                                                                   | Další jídla, na kterých se zvířata množí. [Jídla pro množení](04-crafting-loot-and-trade.md#krmiva-k-rozmnožování)                                                                                                                             |
| `<namespace>/mob_drops/*.json`                                                                  | Předměty odebírané z dropů mobů a stacky k nim přidané. [Dropy mobů](04-crafting-loot-and-trade.md#dropy-mobů)                                                                                                                                 |
| `<namespace>/anvils/*.json`                                                                     | Enchanty, které kovadlina dá pojmenovanému předmětu, advancement, který tím získá, a zámek do té doby. [Práce s kovadlinou](04-crafting-loot-and-trade.md#práce-s-kovadlinou)                                                                  |
| `<namespace>/affixes/*.json`                                                                    | Náhodné bonusy atributů a patice, které předmět vylosuje, když ho hráč poprvé drží. [Afixy a patice](04-crafting-loot-and-trade.md#afixy-a-patice)                                                                                             |
| `<namespace>/gems/*.json`                                                                       | Předměty, které kovadlina vloží do patice za bonus atributu. [Afixy a patice](04-crafting-loot-and-trade.md#afixy-a-patice)                                                                                                                    |
| `<namespace>/cards/*.json`                                                                      | Karty na obrazovce zobrazené při spouštěči a zprávy, které tento mód říká sám. [Karty](08-game-modes.md#karty)                                                                                                                                 |
| `<namespace>/dialogs/*.json`                                                                    | Větvený rozhovor s variantou entity: textové uzly a odpovědi, které pokračují, spouštějí funkci nebo ukazují kartu. [Dialogy](08-game-modes.md#dialogy)                                                                                        |
| `<namespace>/dice/*.json`                                                                       | Kostky balíčku s váženými stranami, balíčky karet, kdo slyší hod a znění výsledků. [Kostky a balíčky karet](08-game-modes.md#kostky-a-balíčky-karet)                                                                                           |
| `<namespace>/games/*.json`                                                                      | Deskové hry hrané s moby jako figurkami: deska, figurky a jak se pohybují, a co výsledek vyplatí. [Deskové hry](08-game-modes.md#deskové-hry)                                                                                                  |
| `<namespace>/veins/*.json`                                                                      | Skupiny bloků, které nástroj vytěží naráz, s limitem a cenou v hladu. [Těžení žil](04-crafting-loot-and-trade.md#těžení-žil)                                                                                                                   |
| `<namespace>/harvests/*.json`                                                                   | Plodiny, které se pravým klikem sklidí a znovu vysadí. [Sklizeň pravým tlačítkem](04-crafting-loot-and-trade.md#sklizeň-pravým-tlačítkem)                                                                                                      |
| `<namespace>/carries/*.json`                                                                    | Bloky a moby, které hráč v plížení zvedne a položí. [Nošení](04-crafting-loot-and-trade.md#nošení)                                                                                                                                             |
| `<namespace>/player_loot/*.json`                                                                | Tabulka kořisti losovaná, když hráč zemře. [Kořist hráčů](04-crafting-loot-and-trade.md#kořist-hráčů)                                                                                                                                          |
| `<namespace>/soulbound/*.json`                                                                  | Předměty, které hráč po smrti zachová. [Předměty vázané k duši](04-crafting-loot-and-trade.md#předměty-vázané-k-duši)                                                                                                                          |
| `<namespace>/diets/*.json`                                                                      | Pravidla, díky kterým opakované jídlo sytí méně a pestrý jídelníček více. [Pestrost jídla](04-crafting-loot-and-trade.md#pestrost-jídla)                                                                                                       |
| `<namespace>/columns/*.json`                                                                    | Řady padajících bloků, které se rozbijí spolu s blokem pod nimi, když hráč rozbije blok. [Padající sloupce](04-crafting-loot-and-trade.md#padající-sloupce)                                                                                    |
| `<namespace>/leaf_decay/*.json`                                                                 | Listí kolem odstraněného kmene se rozpadá na krátký časovač. [Rychlé opadávání listí](04-crafting-loot-and-trade.md#rychlé-opadávání-listí)                                                                                                    |
| `<namespace>/tree_growth/*.json`                                                                | Vanilla a sazenice jiných modů rostou do stromů po několika blocích. [Pravidla růstu stromů](04-crafting-loot-and-trade.md#pravidla-růstu-stromů)                                                                                              |
| `<namespace>/flower_spreads/*.json`                                                             | Další květiny kolem trávy nebo jiného bloku, když se na něj použije kostní moučka. [Šíření květin](04-crafting-loot-and-trade.md#šíření-květin)                                                                                                |
| `<namespace>/paired_doors/*.json`                                                               | Dveře vedle zrcadlového souseda se otevírají a zavírají spolu s ním. [Spárované dveře](04-crafting-loot-and-trade.md#spárované-dveře)                                                                                                          |
| `<namespace>/grass_seeds/*.json`                                                                | Semínka, která se při rozbití vysoké trávy přidají do dropu nebo z něj odeberou. [Semínka z trávy](03-blocks-and-items-2.md#semínka-z-trávy)                                                                                                   |
| `<namespace>/dispenser_behaviors/*.json`                                                        | Co dispenzer udělá s předmětem: vyhodí ho, položí, vystřelí, vylije nebo nic. [Chování dispenzerů](04-crafting-loot-and-trade.md#chování-dispenzerů)                                                                                           |
| `<namespace>/piston_conversions/*.json`                                                         | Bloky, které se po vtlačení pístem promění v jiné bloky. [Přeměny pístem](04-crafting-loot-and-trade.md#přeměny-pístem)                                                                                                                        |
| `<namespace>/item_in_fluid/*.json`                                                              | Upuštěné předměty, které se po ležení v tekutině promění v jiné. [Přeměny předmětů ve světě](04-crafting-loot-and-trade.md#přeměny-předmětů-ve-světě)                                                                                          |
| `<namespace>/burn_conversions/*.json`                                                           | Upuštěné předměty, které se místo shoření v ohni nebo lávě promění v jiné. [Přeměny předmětů ve světě](04-crafting-loot-and-trade.md#přeměny-předmětů-ve-světě)                                                                                |
| `<namespace>/explosion_conversions/*.json`                                                      | Bloky a upuštěné předměty, které výbuch promění v jiné místo toho, aby je zničil. [Přeměny výbuchem](04-crafting-loot-and-trade.md#přeměny-výbuchem)                                                                                           |
| `<namespace>/advancements/*.json`                                                               | Advancementy. [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)                                                                                                                                                                        |
| `<namespace>/functions/*.mcfunction`                                                            | Soubory funkcí. [Co můžeš přepsat](02-how-packs-work.md#co-můžeš-přepsat)                                                                                                                                                                      |
| `<namespace>/registry_remap/*.json`                                                             | Staré názvy přiřazené k novým. [Přejmenování v registru](02-how-packs-work.md#přejmenování-v-registru)                                                                                                                                         |
| `<namespace>/texts/*.txt`                                                                       | Prosté textové soubory, které používá úvod do světa. [Úvod do světa](08-game-modes.md#úvod-do-světa)                                                                                                                                           |
| `<namespace>/langgates/<name>/gate.json`                                                        | Jazykové záznamy, které balíček načte, jen když platí jeho podmínky. [Jazykové brány](04-crafting-loot-and-trade.md#jazykové-brány)                                                                                                            |
| `<namespace>/models/`, `<namespace>/blockstates/`, `<namespace>/textures/`, `<namespace>/lang/` | Obvyklé složky zdrojů. [Modely, stavy bloků a textury](03-blocks-and-items-1.md#modely-stavy-bloků-a-textury)                                                                                                                                  |

## Čtení tabulek

*začínáme*

Každý soubor je standardní JSON. Typická položka worldgenu:

```json
{
  "blocks": [
    { "block": "minecraft:wool", "weight": 80, "properties": { "color": "magenta" } },
    { "block": "mypack:ruby_ore", "weight": 20 }
  ],
  "size": { "min": 4, "max": 12 },
  "attempts": 12,
  "maxTemperature": 0.5,
  "sparse": true,
  "replace": ["minecraft:stone", "minecraft:andesite"],
  "dimensions": [0, -1]
}
```

Tabulky klíčů v tomto dokumentu uvádějí, zda je klíč povinný, co obsahuje a jaká je výchozí hodnota, když chybí. Nerozpoznané hodnoty se zapíšou do logu a nahradí se výchozí hodnotou, hru nezhroutí. Typy hodnot používané všude:

| Když tabulka uvádí                              | Píšeš                                                                                      |
| ----------------------------------------------- | ------------------------------------------------------------------------------------------ |
| celé číslo                                      | `8`                                                                                        |
| celé číslo, ticky                               | `100` (20 ticků = 1 sekunda)                                                               |
| celé číslo nebo rozsah                          | `8`, nebo `{ "min": 4, "max": 12 }` pro losování mezi nimi                                 |
| 0 až 15, 1 až 100 a podobně                     | celé číslo v těchto mezích                                                                 |
| desetinné číslo                                 | `0.5`                                                                                      |
| boolean                                         | `true` nebo `false`                                                                        |
| řetězec                                         | `"slova v uvozovkách"`                                                                     |
| název bloku, název předmětu                     | `"minecraft:stone"`, metadata jako třetí část: `"minecraft:stone:3"`                       |
| `namespace:name`                                | `"mypack:ruby_ore"`                                                                        |
| název biomu, název zvuku, název karty           | stejný tvar `namespace:name` v uvozovkách                                                  |
| hexadecimální barva                             | šest hexadecimálních číslic, `"A0C8FF"`, `#` je volitelný                                  |
| cesta k textuře                                 | `"mypack:blocks/ruby_ore"`                                                                 |
| seznam celých čísel                             | `[0, -1]`                                                                                  |
| seznam názvů bloků                              | `["minecraft:stone", "minecraft:andesite"]`                                                |
| seznam názvů biomů                              | `["minecraft:extreme_hills", "mypack:ruby_hills"]`                                         |
| seznam typů ze slovníku                         | `["MOUNTAIN", "FOREST"]`                                                                   |
| seznam id módů nebo namespace balíčků           | `["quark", "mypack"]`                                                                      |
| seznam objektů                                  | `[{ "potion": "minecraft:strength", "amplifier": 1 }]`, klíče podle tabulky daného objektu |
| objekt                                          | `{ "type": "cluster" }`, klíče podle jeho vlastní tabulky                                  |
| objekt role na biom, názvu varianty na variantu | klíče jsou první věc, hodnoty druhá: `{ "ocean": "mypack:ruby_ocean" }`                    |

Většina definic také přijímá `requires`, seznam id módů nebo namespace balíčků, které musí být přítomné, jinak se soubor přeskočí.

## Jediné pravidlo

*začínáme*

Otevři jar, najdi soubor, který chceš změnit, a zkopíruj jeho cestu od `assets` dál:

```
assets/minecraft/textures/blocks/iron_ore.png        (in the Minecraft jar)
rdploader/assets/minecraft/textures/blocks/iron_ore.png    (your override)
```

Cesta za `assets` je vždy shodná s cestou uvnitř jaru. Nic se nepřejmenovává ani nepřesouvá.

## Organizace balíčků

*začínáme*

Volné soubory fungují pod `rdploader/assets/<namespace>/`. Seskupování funguje také, jako zip. Složka v `rdploader` nikdy není balíček: přeskočí se s varováním v logu, takže balíček před vložením sem zabal do zipu.

```
rdploader/assets/minecraft/textures/blocks/iron_ore.png
rdploader/MyTextures.zip
```

**Balíčky ve špatné složce.** Při spuštění, před čtením `rdploader`, RDPL projde složku `resourcepacks` hry a každý zip balíčku RDPL, který najde, přesune do `rdploader`. Zip je balíček RDPL, když obsahuje definiční soubory RDPL, například `assets/<namespace>/blocks/` nebo, z moderního balíčku, `data/<namespace>/blocks/`. Prostý balíček zdrojů zůstane, kde je. Zip, jehož název `rdploader` už obsahuje, se nechá na místě, stejně jako balíček RDPL ve složce; obojí dostane varování. Každý přesun se zapíše do `logs/rdpl.log`. Přesunutý balíček se už v seznamu balíčků zdrojů nezobrazuje a RDPL ho od té chvíle načítá z `rdploader`.

**Priorita.** Když dva balíčky obsahují stejný soubor, přidej před názvy předponu `RDPL` a číslo; vyšší čísla se načítají později a vyhrávají:

```
rdploader/RDPL0 BaseTextures.zip
rdploader/RDPL1 SeasonalTextures.zip
rdploader/RDPL9 ModFixes.zip
```

Na velikosti písmen nezáleží; mezera, pomlčka nebo podtržítko za číslem je volitelné; předpona se v zobrazovaném názvu skrývá. Balíček bez předpony se načte první a prohraje s kterýmkoli číslovaným balíčkem. Priorita také řadí položky worldgenu, což je důležité, když jeden balíček pokládá bloky, které jiný nahrazuje.

**Uvnitř jednoho balíčku.** Namespacy se načítají v abecedním pořadí; uvnitř namespace nejdřív soubory ze složky verze, potom ze zbytku balíčku, vždy podle cesty. Dva soubory nikdy nesdílejí stejnou cestu, takže většina obsahu se uvnitř jednoho balíčku střetnout nemůže. Střetnout se může jen to, co je pojmenováno uvnitř souboru: týmy a bodovací cíle si ponechají první definici a zapíšou chybu, zatímco kostky, balíčky karet, herní pravidla, karty kreativního režimu, pravidla sklizně, nastavení Blast Plaster a přejmenování v registru si ponechají poslední. Hra je pojmenována jen svou cestou, takže stejná cesta ve dvou namespace si ponechá první.

**Vypnutí balíčku** provedeš připojením `.disabled` k jeho názvu.

**Jeden zip pro každou verzi.** Zip může obsahovat složku `versions/<version>/` pro každou verzi Minecraftu, kterou obsluhuje: `versions/1.12.2/`, `versions/1.20.1/`, `versions/1.21.1/` a u 26.x přesnou verzi, na které běží, `versions/26.1.2/`, `versions/26.2/` nebo `versions/26.3/`. Každá je rozložená jako kořen balíčku pro danou verzi, včetně `pack.mcmeta`. Soubor ve složce běžící verze se čte místo souboru z kořene, který nahrazuje, na cestě, kterou tato verze čte: na 1.20.1 se kořenový soubor `assets/mypack/blocks/ruby_ore.json` z 1.12.2 nahrazuje souborem `versions/1.20.1/data/mypack/blocks/ruby_ore.json` a jeho `assets/mypack/textures/blocks/ruby_ore.png` souborem `versions/1.20.1/assets/mypack/textures/block/ruby_ore.png`; na 1.21.1 a 26.x mají vanilla datové složky názvy v jednotném čísle, takže kořenový soubor v `recipes/` je nahrazen souborem ve složce `recipe/`. Kořen sdílejí všechny verze a složka jiné verze se nikdy nečte. Ať už složku běžící verze napsal port, nebo autor balíčku, kořen se od té chvíle nepřevádí: kořenové soubory, které tato verze čte beze změny, například zvuky, se nadále načítají, a každý kořenový soubor napsaný pro jinou řadu, který by musel být přesunut nebo přepsán, se přeskočí, takže to, co ho nahrazuje, musí být ve složce verze. Co všechny verze čtou stejně, dej do kořene a jen to, co se liší, do složky verze, a jeden zip se načte na všech čtyřech.

**Balíčky se převádějí mezi verzemi.** Načtení balíčku napsaného pro jinou řadu ho při prvním načtení převede stejným způsobem a to, co se změnilo, zapíše do jeho vlastní složky `versions/<version>/` jak je uvedeno výše; děje se to automaticky při načtení, včetně načtení, které spustí `/rdpl reload` nebo `/rdplserver reload`, nikdy samostatným příkazem. Každá dvojice verzí se převádí oběma směry, takže balíček pro 1.12.2, 1.20.1, 1.21.1 nebo 26.x se načte na kterékoli z ostatních. Balíček pro 26.3 se načte i na každé řadě, na starších se čte přes formát 26.2, a starší balíček se načte na 26.3. Co jedna strana má a druhá neumí pojmout, se zahodí a log každé zahození pojmenuje: při přechodu z 26.3 dolů mimo jiné ladicí funkce hustoty, vlastní vyloučení aquiferu balíčku a úroveň povrchu a příkazy, které 26.2 nemá; při přechodu nahoru na 26.3 `depth` a `offset` cíle spawnu a klíče rudných žil šumového routeru. Na 1.12.2 se z moderního balíčku vynechá také vanilla worldgen, například jeho biomy, prvky a nastavení šumu, i jeho složka `neoforge`, protože 1.12.2 pro žádný z nich nemá protějšek.

### Složky v závorkách

```
assets/mypack/blocks/(ores)/ruby_ore.json    registers mypack:ruby_ore
assets/mypack/textures/(ores)/ruby.png       is found as textures/ruby.png
```

Složka pojmenovaná v závorkách řadí soubory, aniž změní jejich id. Z cesty id nebo vyhledávání se vynechá na libovolné cestě pod `assets/`, a to i nad jmenným prostorem.

| Případ                                   | Co se stane                                                                                                                                                                                                        |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `(ores)`                                 | Vynechá se z cesty                                                                                                                                                                                                 |
| `(ores`, `a(b)`, `()`, `(a)(b)`          | Obyčejná složka, která zůstane v cestě, s jedním varováním v logu; id, která závorky nepřipouštějí, soubor zahodí                                                                                                  |
| Soubor se jménem `(ruby).json`           | Počítají se jen složky, takže jméno zůstane                                                                                                                                                                        |
| Dva soubory, které skončí na jedné cestě | Do logu se zapíše chyba a zůstane první. Soubory se řadí podle zapsané cesty a `(` se řadí před číslice, písmena, `_`, `-` a `.`, takže `blocks/(ores)/x.json` má přednost před `blocks/x.json` a `(a)` před `(b)` |
| Balíček bez `pack_format`                | Jeho formát se načte z názvů složek, takže složky, které formát ukazují, nechte bez závorek                                                                                                                        |

## Balíčky zdrojů: který vyhraje

*začínáme*

Ve výchozím stavu soubory RDPL stojí nad balíčky zdrojů, které hráč vybere, takže je balíček zdrojů nemůže přepsat. Přidej za předponu `RDPL` písmeno `O` nebo `N` a rozhodni to pro každý balíček zvlášť:

```
rdploader/RDPLO Branding        vždy vyhrává; balíčky zdrojů se ho nemohou dotknout
rdploader/RDPLN BaseTextures    balíček zdrojů ho může přepsat
rdploader/RDPL1O Seasonal       priorita a přepis dohromady
```

Balíčky bez písmene se řídí volbou konfigurace `overrideResourcePacks`. `/rdpl list` označí balíčky, které přepisují. Písmeno musí ukončovat předponu (následuje mezera, pomlčka, podtržítko nebo nic), takže `RDPLOverhaul` je balíček pojmenovaný `Overhaul`, ne příznak `O`.

### Seznam balíčků

Soubor v `assets/<namespace>/packlist/` určuje, jak seznam balíčků zdrojů ve hře zachází s každým klientským balíčkem zdrojů, včetně těch od RDPL. Bez něj se seznam chová jako dřív.

```json
{
  "defaultPacks": ["Faithful.zip"],
  "reloadFailures": 2,
  "packs": {
    "Faithful.zip": { "title": "Faithful", "description": "Shipped with this pack", "compatible": true, "position": "bottom" },
    "Branding.zip": { "hidden": true },
    "Core.zip": { "required": true, "fixedPosition": true, "position": "top" },
    "RDPL": { "title": "My Pack Content" }
  }
}
```

Balíček se pojmenuje svým ID: názvem souboru v `resourcepacks`, s `file/` nebo bez něj, dále `RDPL` a `RDPL (overriding)` pro balíčky RDPL a `vanilla` pro balíček hry. Balíčky se slučují v pořadí balíčků, takže pozdější balíček vyhrává u každého klíče i ID a pozdější `defaultPacks` nahradí dřívější celý. Změny se projeví při dalším spuštění hry.

| Klíč souboru     | Typ    | Výchozí | Co dělá                                                                                                                                   |
| ---------------- | ------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `defaultPacks`   | seznam | prázdný | Balíčky zapnuté při prvním spuštění hry, když není nic vybráno. RDPL si pamatuje, že už kontrolovalo, v `rdploader/config/packlist.seen`. |
| `reloadFailures` | číslo  | 0       | Po tolika neúspěšných přenačteních zdrojů v jedné relaci se výběr změní na `defaultPacks` místo prázdného. 0 zachovává chování hry.       |
| `packs`          | objekt | prázdný | Nastavení podle ID balíčku, níže.                                                                                                         |

| Klíč balíčku    | Typ                   | Výchozí | Co dělá                                                                                                                                                                                            |
| --------------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`         | text nebo klíč jazyka | -       | Nahradí název, který seznam zobrazuje.                                                                                                                                                             |
| `description`   | text nebo klíč jazyka | -       | Nahradí popis, který seznam zobrazuje.                                                                                                                                                             |
| `compatible`    | true nebo false       | `false` | `true`: žádné varování o nekompatibilitě a hra balíček kvůli formátu nikdy nevyřadí z výběru. `false`: hra varuje před balíčkem, jehož formát nesedí, a může ho z výběru vyřadit.                  |
| `hidden`        | true nebo false       | `false` | `true`: balíček zůstane zapnutý a v seznamu se nezobrazí. Zároveň je vyžadován. `false`: balíček je v seznamu a dá se zapnout a vypnout.                                                           |
| `required`      | true nebo false       | `false` | `true`: balíček je vždy zapnutý a nejde vypnout. `false`: balíček se dá v nabídce zapnout a vypnout.                                                                                               |
| `position`      | `top` nebo `bottom`   | -       | Kam balíček po zapnutí skončí. S `fixedPosition` tam zůstane.                                                                                                                                      |
| `fixedPosition` | true nebo false       | `false` | `true`: balíček nejde přesunout ani přeskočit. Zároveň je vyžadován, protože hra neukládá žádný pevný balíček. `false`: balíček se dá přesunout a přeskočit a `position` jen určuje, kam přistane. |

Balíčky RDPL a balíčky hry zůstávají vždy zapnuté; `required: false` žádný z nich nevypne. Na 1.12.2 přijímá `vanilla` jen `title`, `description` a `hidden`, protože vlastní balíček hry se v seznamu nenabízí k výběru. O umístění vlastních balíčků RDPL rozhodují samotné úrovně `N` a `O`, takže `position` u `RDPL` nebo `RDPL (overriding)` nedělá nic a zaloguje se jako chyba.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](00-resource-data-pack-loader.md) · [Další →](02-how-packs-work.md)
