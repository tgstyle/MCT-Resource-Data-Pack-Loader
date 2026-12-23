[Obsah](../../HOWTO.md#čeština) · [← Předchozí](01-getting-started.md) · [Další →](03-blocks-and-items-1.md)

# Jak fungují balíčky

## Jak fungují definice

*jak fungují balíčky*

Vedle složek, které přepisují soubory, existují složky, které popisují nové věci. Definiční soubor seskupuje jednu nebo více věcí jednoho druhu pod `variants` a každý klíč uvnitř `variants` je název v registru: `data/mypack/blocks/ore.json` s variantou zvanou `ruby_ore` zaregistruje `mypack:ruby_ore`. Název samotného souboru je jen seskupení a nic víc; jeden soubor může držet jeden blok nebo tucet, které sdílejí nastavení.

Registrace probíhá s nejnižší prioritou, kterou loader nabízí, takže když skutečný mód zaregistruje stejný název, vyhraje mód a tvůj soubor se ignoruje. Nic zde nemůže mód nahradit.

Když dva balíčky definují stejné id, vyhraje poslední balíček v pořadí načítání a log napíše, který nahradil. Výjimkou jsou názvy týmů a bodovacích cílů: zůstane ten první a log pozdější uvede jako chybu.

**Kde je hranice.** Cokoli, co potřebuje vlastní blokový objekt, obrazovku, inventář nebo vlastní logiku na každý tik, potřebuje skutečný mód, s jedinou výjimkou: typ [kontejner](03-blocks-and-items-1.md#kontejnery), který nese inventář a vlastní obrazovku. Všechno, co je méně než to, je povolené.

### Tvůj namespace je tvůj mód

*jak fungují definice*

Namespace, který zvolíš, je ze všech praktických hledisek id módu. Nic se nenačítá jako mód a v seznamu módů se nikdy neobjeví, ale všechno, co čte id módu, čte i to tvoje:

- Názvy v registru jsou `mypack:ruby_ore`, přesně jako u módu, a zapisují se do každého uloženého světa, který je obsahuje.
- Whitelisty rud, biomů a receptů v `settings` šablony světa se podle něj řídí, takže `"oreWhitelist": ["mypack"]` ponechá tvou rudu a bloky všech ostatních.
- `/rdpl which`, `/rdplserver oregen` a reporty podle něj všechno seskupují.
- JEI, tagy a vyhledávání jiných módů ho vidí stejným způsobem.

Zvol tedy jeden název hned na začátku a nikdy ho neměň. Přejmenování namespace osiří všechno, co už je ve světě umístěné, stejně jako když mód změní své id; k nápravě existuje `registry_remap`.

Funguje to oběma směry: `requires` přijímá namespace balíčku stejně ochotně jako id nainstalovaného módu, takže jeden balíček může záviset na jiném a přeskočit se, když není nainstalovaný.

Mód nebo balíček pojmenovaný v `requires`, který není nainstalovaný, definici přeskočí: do `logs/rdpl.log` jde jeden řádek jmenující, co chybělo, a hra pokračuje. Pokud blok, který čekáš, není na kartě kreativního režimu, tento řádek logu je první místo, kam se podívat.

`requires` přijímá jen holá id. Žádná syntaxe rozsahu verzí neexistuje, takže může říct, že mód musí být přítomný, ale ne jaká verze.

Vlastní id módu, `resourcedatapackloader`, je rezervované. Definování obsahu pod ním se ignoruje a zapíše do logu, protože by si nárokovalo vlastnictví věcí, které tento mód registruje. Přepisování vlastních assetů tohoto módu je stále v pořádku, jen registrace obsahu tam ne.

Každá tabulka níže se řídí konvencemi v [Čtení tabulek](01-getting-started.md#čtení-tabulek).

Většina definic také přijímá `requires`, seznam id módů nebo namespace balíčků, které musí být přítomné, jinak se soubor přeskočí.

### Možnosti balíčku

*jak fungují definice*

Každý klíč, který soubor voleb přijímá:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Zaregistruje bloky poražených"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Klíč                        | Povinné | Hodnota             | Výchozí                      | Co dělá                                                                                                                                                                              |
| --------------------------- | ------- | ------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| název volby                 | ano     | boolean nebo objekt |                              | `true` nebo `false` je výchozí hodnota volby: `true` ji spustí povolenou, `false` zakázanou. Objekt nese tři klíče níže                                                              |
| `hide` na nejvyšší úrovni   | ne      | boolean             | `false`                      | `true` vyřadí volby tohoto balíčku z obrazovky voleb i z generovaného souboru, zatímco dál řídí obsah podle svých výchozích hodnot. `false` je ukáže na obrazovce voleb jako obvykle |
| `default`                   | ano     | boolean             |                              | Hodnota volby, dokud ji uživatel nezmění: `true` ji spustí povolenou, `false` zakázanou. Objekt bez booleanu `default` se ignoruje a vypíše se varování                              |
| `hide` uvnitř volby         | ne      | boolean             | `false`                      | `true` skryje tu jednu volbu, takže ji nelze přepnout a zůstane na výchozí hodnotě. `false` ji ukáže na obrazovce voleb, kde se dá přepnout                                          |
| `description`               | ne      | řetězec             | žádný                        | Zobrazí se pod názvem volby na obrazovce voleb                                                                                                                                       |
| `stages` na nejvyšší úrovni | ne      | objekt              | `{"provider": "gamestages"}` | Není to volba: určuje, kde stage žijí. `provider` je `gamestages` nebo `tags`; viz odstavec níže                                                                                     |

Balíček může nést složku `config` vedle svých `assets` a `data`, která obsahuje soubory JSON s volbami ano/ne a jejich výchozími hodnotami:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Soubor s `"hide": true` na nejvyšší úrovni úplně vyřadí volby daného balíčku z obrazovky voleb a z generovaného souboru, zatímco volby dál řídí obsah podle svých výchozích hodnot. Hodí se to ve dvou případech: pro obsah, který ještě není připravený k vydání, a pro šablonové balíčky, kde jsou volby mechanikou držící definice pohromadě, ne volbou, kterou by měl kdokoli dělat. K jejich zveřejnění klíč odstraň. Totéž funguje pro jednotlivé volby: `"hide": true` uvnitř objektu volby skryje jen tu jednu, takže hotový balíček může nést přepínač pro nedokončený obsah nebo šablonovou bránu, aniž by se kterýkoli zobrazil:

    { "enablePackB": { "default": false, "hide": true } }

Protože skrytou volbu nelze přepnout, ta skrytá s výchozí hodnotou true je prakticky vynucená na `true`, pro obsah, který musí zůstat napojený přes mechaniku voleb, ale není volbou.

Volba může být také objekt s popisem, zobrazeným pod jejím názvem na obrazovce voleb:

    { "enableTestingContent": { "default": true, "description": "Zaregistruje testovací bloky a předměty" } }

Nejvyšší úroveň `stages` se nečte jako volba. Určuje, čím jsou stage, se kterými pracují `hasStage`, `addStage`, `removeStage` a podmínky stage. `gamestages`, výchozí hodnota, z nich dělá stage GameStages, je-li GameStages nainstalován, takže je vidí vlastní příkazy GameStages i kontroly stage jiných módů. `tags`, nebo hra bez GameStages, z nich dělá značky na hráči. Rozhoduje první balíček, který nastaví `provider`: pozdější balíček s jinou hodnotou se zaloguje a ignoruje, stejně jako neznámá hodnota. Kořenový balíček se k tomu nepoužívá.

Při spuštění se soubory voleb balíčku stanou jedním skutečným konfiguračním souborem, který vlastní uživatel, pojmenovaným podle balíčku, `rdploader/config/PackA.json`, vytvořeným s výchozími hodnotami balíčku a sloučeným při aktualizacích balíčku, takže nové volby dorazí, aniž by se sáhlo na to, co uživatel už nastavil. Změny se projeví při dalším spuštění hry, kromě volby, kterou čtou jen [podmíněné jazykové soubory](04-crafting-loot-and-trade.md#podmíněné-jazykové-soubory): ta se projeví po stisknutí Hotovo, a tlačítko Pack Options na obrazovce výběru světa a vytváření světa je místo, kde je hráč přepíná. Volby patří jen pojmenovaným balíčkům, tedy zipům, protože vygenerovaný soubor je pojmenován podle balíčku; volné soubory pod `rdploader/assets` a `rdploader/data` nemají název balíčku a nenesou žádné volby, takže pokud potřebují přepínač, zabal volný obsah do pojmenovaného balíčku.

Pokud některý z těchto souborů není platný JSON, přepíše se výchozími hodnotami balíčku a původní soubor zůstane vedle něj jako `<pack>.json.bak`, a log to řekne.

`requires` kterékoli definice pak může pojmenovat volbu položkou `config:`: `"requires": ["config:enableTestingContent"]` zaregistruje tento obsah jen tehdy, když je volba true, přesně jako by ho přeskočil chybějící mód. Holý název zkontroluje soubor každého balíčku a všechny balíčky, které ho definují, se musí shodnout; `"config:PackA:enableTestingContent"` pojmenuje jeden balíček. Volba, kterou nedefinuje žádný balíček, se počítá jako false a jednou se na ni upozorní.

Volba, která podmiňuje něco, s čím byl svět vytvořen, si svět pamatuje, zapsanou znovu při každém uložení světa. Změň ji a otevři svět znovu, a když změna zanechá obsah, který svět drží, nezaregistrovaný, svět se nejdřív zálohuje do složky `backups` samotné hry, přesně jako to dělá obrazovka Edit World; pokud záloha selže, svět se neotevře. První hráč v Overworldu se dozví, které volby se změnily, a že byla vytvořena kopie, když byla.

Položka `file:` podmiňuje existenci souboru nebo složky ve složce hry, pro navázání obsahu na něco mimo vlastní balíčky RDPL, například balíček zdrojů jiného módu: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` zaregistruje obsah jen tehdy, když je přesně tento soubor nainstalovaný. Cesta je relativní ke složce hry, vždy s lomítky dopředu, a nesmí obsahovat `..`.

### Dědění definic

*jak fungují definice*

Definice bloku nebo předmětu může začít od jiné téhož druhu pomocí `"inherits"`, který pojmenuje registrační název kterékoli varianty, a pak přepsat, co se liší:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

Potomek zkopíruje všechny staty rodičovského souboru a pojmenované varianty, na pořadí souborů nikdy nezáleží, řetězce se řeší od rodiče a kruh nebo chybějící rodič se zapíše do logu a potomek zůstane tak, jak je napsaný. Pole, která potomek napíše, nahradí zděděnou hodnotu; vnořené vlastnosti variant se přepisují po jedné, ale seznamy jako `requires` se nahrazují celé, takže napiš celý požadovaný seznam. Bloky dědí jen z bloků a předměty jen z předmětů.

Dědit může i soubor dimenze nebo biomu: jiný soubor stejného druhu pojmenuje jako `namespace:cesta`, nebo jen cestou, pokud leží ve stejném namespace. Dimenze dědí jen z dimenzí a biomy jen z biomů:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

Potomek si ponechá vše, co zapsal soubor rodiče, a přepíše jen to, co napíše sám. Jednotlivá hodnota nebo seznam nahradí zděděnou celou, zatímco objekt na nejvyšší úrovni, například `sky`, `terrain` nebo `weather`, se sloučí o úroveň níž: klíče potomka vyhrávají, klíče, které vynechá, zůstanou od rodiče, a vše vnořené hlouběji se nahradí celé. `requires` se dědí jako každý jiný seznam, takže potomek vypnuté šablony píše `"requires": []`. Řetězce, kruhy a chybějící rodič se řeší jako u bloků a rodičem je kopie souboru z balíčku, který daný název souboru vyhrává. Vanilla dimenze nebo biom bez tvého souboru rodičem být nemůže; biom přebírá nastavení vanilly přes `baseBiome`.

### Šablony bloků a předmětů

*jak fungují definice*

Rodič může být čistá šablona, která nikdy nevstoupí do hry, protože dědění čte samotné soubory definic, ne to, co se zaregistrovalo. Podmiň šablonu skrytou volbou vynucenou na `false`, a nezaregistruje nic, zatímco její staty zůstanou dostupné pro dědění:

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

Šablona se nikdy nezaregistruje, zatímco `jacks_ore` se zaregistruje s materiálem, zvukem, nástrojem, kartou, dropy zkušeností a odolností šablony a přepíše jen tvrdost. Potomek musí napsat vlastní `requires`, zde vymazaný na prázdný seznam, protože jinak zdědí rodičův a zmizel by s ním.

Rodičem dimenze nebo biomu může být šablona stejným způsobem, uzamčená za stejnou volbou vynucenou na `false`.

## Co můžeš přepsat

*jak fungují balíčky*

- **Cokoli ve složce assets módu**, textury, modely, stavy bloků, jazykové soubory, zvuky, fonty, úvodní hlášky, knihy průvodců, příručky
- **Pokroky, tabulky kořisti, tagy a funkce**, na straně serveru, takže fungují i na dedikovaných serverech
- **Recepty**, nahraď recept módu nebo přidej vlastní
- **Šablony struktur**, soubory `.nbt`, které módy používají pro generované budovy, pod `<namespace>/structures/`
- **Přejmenování v registru**, udrží staré světy funkční, když mód přejmenuje blok nebo předmět
- **Odebrání receptů**, smaž recept na výrobu podle názvu, namespace nebo výstupu
- **Výměna receptů**, nahraď jeden předmět jiným ve všech výrobních a pecních receptech, které ho používají, viz [Výměna receptů](04-crafting-loot-and-trade.md#výměna-receptů)
- **Zakázané bloky a předměty**, vyřaď ze hry libovolný blok nebo předmět, viz [Zakázané bloky a předměty](04-crafting-loot-and-trade.md#zakázané-bloky-a-předměty)
- **Vstřiky kořisti**, přidej pool do tabulky kořisti místo nahrazení celé
- **Odstranění kořisti**, vezmi záznam nebo předmět z tabulky kořisti, nebo ji vyprázdni, bez nahrazení tabulky
- **Předměty vázané k duši**, označené předměty zůstanou hráči i přes smrt a oživení
- **Dropy z bloků**, přidej k tomu, co libovolný blok dropne při rozbití, nebo to nahraď, včetně zkušeností
- **Kořist hráčů**, losuj tabulku kořisti, když hráč zemře, navíc k tomu, co nesl, nebo místo toho
- **Vlastnosti existujících bloků, předmětů a lektvarů**, tvrdost, světlo, velikosti stacků, jídlo na čemkoli, efekty lektvaru, viz [Přepsání vlastností](03-blocks-and-items-2.md#přepsání-vlastností)
- **Existující moby**, atributy, úkoly, mozky, zvuky, příznaky a spawny moba, který hra nebo mód už má, viz [Úprava existujícího moba](05-creatures-and-hazards.md#úprava-existujícího-moba)
- **Recepty pro pec, doby hoření paliv, karty kreativního režimu a zvukové události**

To, co blok dropne, je na této verzi jeho tabulka kořisti: chceš-li změnit, co dropne kámen, přilož `data/minecraft/loot_tables/blocks/stone.json`, a chceš-li k tomu přidat, aniž bys ji nahradil, použij vstřik kořisti nebo pravidlo [dropů z bloků](04-crafting-loot-and-trade.md#dropy-z-bloků), které umí dát i zkušenosti.

RDPL se hodí k nahrazení jednoho nebo dvou receptů a recepty pro vlastní obsah se mají přidávat v balíčku vedle něj. Pro plnou kontrolu nad recepty napříč modpackem jsou lepší volbou KubeJS a CraftTweaker a soubor zde stále nahrazuje originál celý, takže na změnu jedné ingredience nebo odebrání jedné položky kořisti použij je.

## Balíčky na straně serveru

*jak fungují balíčky*

Balíček může žít jen na serveru, s hráči na čistých vanilla klientech, za jediné podmínky: **nic v něm nesmí nic registrovat**. Mód přijme jakéhokoli protějška; rozhoduje balíček. Vanilla klient hraje s registry, s nimiž byl dodán, takže balíček, který do nich přidává, musí být na obou stranách.

| Stačí jen server                                                                                                                                                                                                                                                                         | Potřebuje balíček i na klientovi                                                                                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (jeho generátory jen s assety a ty, které jimi zapisují `items`, `blocks` nebo `entities`, potřebují také klienta), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                               |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                 |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`, `soulbound`                                                                                                                               | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                         | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (klientské složky: bez klienta je vynech) |
| celá vrstva ovládání, nastavení a předgenerování                                                                                                                                                                                                                                         |                                                                                                                                      |

Pravý sloupec je tvrdá zarážka: bloky, předměty, typy entit, zvuky a efekty lektvarů, které vanilla klient nemá, mu nelze popsat a vlastní portál dimenze je jedním z bloků balíčku; expozice se načítají jen spolu s tímto obsahem. Levý sloupec funguje, protože všechno v něm buď běží zcela na straně serveru, dorazí ke klientovi jako položky datového balíčku, které vanilla už čte (biomy, oblasti jeskyní, typy dimenzí), nebo dorazí přes pakety, kterými vanilla už mluví (výsledný slot výroby plněný serverem, běžné pakety pokroků, odmítnutí bran ve stavových zprávách a podržení při předgenerování složené z vanilla paketů herního režimu, titulku a teleportu).

Zůstává na serveru a vykresluje ji jen vlastní klient módu: `background` lišty bosse, `heartColors` v souboru srdcí, `tooExpensive` v souboru kovadliny, `enchantCosts` a `lapisCosts` v souboru zaklínání, názvy affixů a soketů pro drahokamy, tooltip „Vázáno k duši“, `tooltip` zámku receptu, `hideInViewer`, `hide` a `tooltip` pravidla výroby, `rarity` přepsání, klíče `sky` dimenze kromě těch, které se nastaví jednou při načtení světa, její `ambience` a počasí `rain` a `wind`, a každá změna `sky` a `ambience`, kterou prostředí provede, včetně odstínů ročních období. Při `vanillaClients` nastaveném na `true` se každá taková hodnota, kterou balíček nastaví, jmenuje v logu a zbytek jejího souboru platí dál. Tooltip vázaný k duši se do logu nezapisuje, protože ho má každý soubor vázaný k duši.

Nastavení:

1. Nastav `vanillaClients` na `true` v konfiguraci (kategorie `content`, vyžaduje restart). Prosadí pravý sloupec: tyto složky se při načtení přeskočí a každý přeskočený soubor se jmenuje v logu, takže uklouznutý soubor bloku se stane řádkem v logu místo odmítnutého připojení.
2. Definice stejně nech mimo složky v pravém sloupci; přeskočené soubory jsou mrtvá váha. Tam, kde balíček odkazuje na předměty (`hold` brány, `killedDrops`, výstupy receptů, obchody), jmenuj jen předměty, které poskytuje vanilla nebo ostatní módy serveru na obou stranách. Biom, který jmenuje vlastní bloky země balíčku, si ponechá zemi základního biomu, a dimenze otevřená vlastním portálem potřebuje blok toho portálu, takže hráče tam pošli příkazem.
3. Varianty entit jsou na této verzi samostatné typy entit, takže patří do pravého sloupce: při `vanillaClients` nastaveném na `true` se přeskočí, spolu s nimi i jejich spawny, a log je jmenuje.
4. Nainstaluj na server jako obvykle, s Blast Plaster, který mód vyžaduje a který také nic neregistruje. Na počítače hráčů nejde nic; `/rdpl` pro ně existovat nebude.
5. Otestuj jedním čistým připojením vanilla klienta téže verze. Selhání jsou hlasitá: připojení se odmítne hned u dveří, nerozbije se tiše později.
6. Tři přijaté kosmetické mezery: recepty přidané serverem se vyrobí, ale neobjeví se v knize receptů; podržení, zatímco se tvoří země, je prosté podržení v režimu pozorovatele s postupem na liště akcí, bez mlhy a loga, které kreslí klient samotného módu; a dialog vesnického obyvatele přichází jako řádky chatu, každá odpověď jako očíslovaný řádek, na který se dá kliknout, a ten spustí `/rdplserver talk <number>`.

## Přejmenování v registru

*jak fungují balíčky*

`<namespace>/registry_remap/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Když mód přejmenuje jeden ze svých bloků nebo předmětů, světy uložené před přejmenováním je ztratí. Vlož sem soubor, který přiřadí starý název novému:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Klíč       | Povinné | Hodnota                            | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                 |
| ---------- | ------- | ---------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | ano     | název registru                     | žádný   | Registr, ke kterému názvy patří. Názvy z 1.12.2 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` a `minecraft:villagerprofessions` se čtou jako jejich moderní registry |
| `mapping`  | ano     | objekt starého názvu na nový název | žádný   | Každý starý název a název, který má nyní                                                                                                                                                                                                                                                                |

Registr je ten, ke kterému záznam patří, pojmenovaný tak, jak ho nazývá hra: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` a tak dále. Přejmenování se řetězí, takže mapování A na B a později B na C pošle A rovnou na C.

## Mod API

*jak fungují balíčky*

Mód může nést obsah RDPL uvnitř vlastního jaru, takže nepotřebuje samostatný balíček. Vlož složku jménem `rdploader` do kořene jaru a rozlož ji přesně jako balíček:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

To, co mód dodává, je výchozí stav, ne přepis. Načítá se pod každým balíčkem ve složce balíčků, takže cokoli napíše autor balíčku, ho přebije, a mód smí dodávat jen soubory pod namespace, který deklaruje ve vlastním souboru módu. Soubory pod jakýmkoli jiným namespace se ignorují s varováním, stejně jako vnořená složka `rdploader` uvnitř namespace, takže mód nemůže tiše předefinovat obsah jiného módu ani autora balíčku.

Každý mód, který ji dodává, dostane při prvním spatření záznam v `rdploader/config/mods.json`:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Pole       | Hodnoty             | Výchozí | Co dělá                                                                                                                                                           |
| ---------- | ------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` nebo `false` | `true`  | `true`: obsah onoho módu je zapnutý. `false`: je vypnutý, tak jako `.disabled` vypne balíček                                                                      |
| `priority` | `-1` nebo číslo     | `-1`    | `-1` drží mód pod každým balíčkem; jakékoli jiné číslo ho zařadí do běžného pořadí [priority](01-getting-started.md#organizace-balíčků) vedle číslovaných balíčků |

Balíček módu se nikdy nezařadí do úrovně přepisu balíčků zdrojů, ať `overrideResourcePacks` říká cokoli, protože o to může požádat jen autor balíčku písmenem `O`. Log označuje balíčky módů a vypisuje balíčky od nejnižšího, takže se nic nenačte nepozorovaně.

## Balíčky psané pro 1.12.2

*jak fungují balíčky*

Balíček vytvořený pro řadu 1.12.2 se načte tak, jak je. Loader ho pozná podle formátu v `pack.mcmeta`, podle definičních složek pod `assets/` bez `data/` vedle nich nebo podle souboru `.lang` a převede ho dopředu. Zip se převede jednou, uvnitř sebe: každý soubor, který tato verze čte jinak, se zapíše do složky `versions/1.20.1/` zipu (1.21.1: `versions/1.21.1/`) se vším níže už hotovým a soubory 1.12.2 v kořeni zůstanou, jak byly, takže tentýž zip se stále načte na 1.12.2, jak popisuje [jeden zip pro každou verzi](01-getting-started.md#organizace-balíčků). Převod označí složku, kterou zapíše, souborem `port.stamp` s verzí RDPL. Zip, který už složku této verze má, se čte skrz ni; když jeho `port.stamp` uvádí jinou verzi RDPL, převod složku zapíše znovu, nahradí v ní každý soubor a každý jmenuje v logu, a složka bez `port.stamp`, například taková, kterou napsal autor balíčku, se už nikdy nepřevádí. Soubory 1.12.2 v kořeni, které převod nahradil, jako definice pod `assets/`, soubory `.lang`, blockstaty a modely 1.12.2 a textury pod `textures/blocks/` a `textures/items/`, se na této verzi nečtou; čtou se jen kořenové soubory, které převod nechává beze změny, například zvuky. Zip se nejdřív zapíše do dočasného souboru a původní nahradí, až když je kompletní. Volné soubory pod `rdploader/assets` se nepřepisují; čtou se při každém skenování složky stejným převodem. Soubory, které pro takový balíček vytvoří generátor, se převádějí jako vlastní soubory balíčku, a ten, který na této verzi nemá podobu, například soubor ore dictionary, se zahodí s varováním.

- Definiční složky se přesouvají z `assets/<namespace>/` do `data/<namespace>/` a s nimi vanilla datové složky: recepty, tabulky kořisti, vstřiky kořisti, pokroky, funkce a struktury.
- `textures/blocks/` a `textures/items/` se servírují jako `textures/block/` a `textures/item/`, v modelech, v pixelových mapách i v samotných souborech. Model předmětu v `models/item/<file>/<variant>.json` se servíruje jako `models/item/<variant>.json`.
- Každé id s metadaty, `minecraft:wool:14` nebo `minecraft:dye:4`, projde datovými opravami samotné hry, stejným kódem, který aktualizuje svět z 1.12.2, takže vyjde jako blok nebo předmět, kterým se stalo: `minecraft:red_wool`, `minecraft:lapis_lazuli`. Stav bloku, který flattening přežil jako vlastnost, `minecraft:log:1` na `minecraft:oak_log` s `axis=y`, vyjde jako objekt `properties`. Vlastní id balíčku se řeší přes jeho vlastní definice: `mypack:materials:5` se stane variantou, jejíž `meta` bylo 5, a `mypack:ruby_ore` první variantou souboru, protože každá varianta je zde samostatný blok. Názvy entit a biomů se opravují stejně a čísla dimenzí se stanou id.
- `variants` si ponechají své klíče; `meta` se zahodí a `oreDict` se stane `tags` přes mapování slovníku rud na konvenční tagy. Soubor `oredict/*.json` se stane jedním souborem tagu předmětů na každý název, který přidává nebo odebírá: odebrání `-name` skončí v seznamu `remove` tagu a odebrání `*` tag nahradí. Holé `creativeTab` převezme namespace balíčku a štítek vanilla karty z 1.12.2 jako `misc` se stane nejbližší vanilla kartou.
- Soubor `.lang` se servíruje jako `.json`, který hra čte, s `tile.mypack:file.variant.name` jako `block.mypack.variant`, `item.` stejným způsobem, `itemGroup.x` jako `itemGroup.mypack.x`, `fluid.x` jako oba klíče tekutiny a vším ostatním tak, jak je napsáno.
- Soubor `.lang` ve složce `langgates/<name>/` se servíruje stejným způsobem, takže podmínková složka psaná pro 1.12.2 nepotřebuje žádnou úpravu.
- Blockstate z 1.12.2 se neservíruje vůbec. Místo toho se čtou jeho textury a servírují se pod názvy, které generátor hledá, `textures/block/<variant>.png` s `_top` a `_bottom` tam, kde blockstate měl `end`, `top` nebo `bottom`, takže se blockstate a modely generují pro každou variantu tak, jak by se generovaly pro balíček psaný zde.
- Recepty ztratí `data` a získají zploštěná id, `forge:ore_shaped` se stane `minecraft:crafting_shaped` s ingrediencemi `ore` jako `tag`, tabulky kořisti stejným způsobem ztratí `set_data` a `item` s `data` v pokroku se stane `items`. `background` pokroku se přesune z `textures/blocks/` do `textures/block/`.
- Přenáší se i slovník Forge z 1.12.2 v receptu: typ ingredience `forge:ore_dict` nebo `minecraft:item` se zahodí, ingredience `minecraft:item_nbt` se stane `forge:nbt` (1.21.1: `neoforge:components`) s nbt proběhlým datovými opravami, `minecraft:item_exists` se stane `forge:item_exists` (1.21.1: každá podmínka dostane svůj název `neoforge` pod `neoforge:conditions`), předmět bez namespace převezme namespace receptu a `data` 32767 se stane seznamem všech variant. `#CONSTANT` z `_constants.json` módu se přenést nedá a log ji jmenuje. Všude, kde seznam jmenuje předměty, se `name:*` stane každou variantou, kterou předmět měl, a jedna hodnota vezme první; to platí pro výstupy `recipe_removals` a odebrání `furnace`, které se také přenášejí jako předměty. `item` nebo `with` kovadliny zapsané jako `name:*` se stane seznamem všech variant a odpovídá kterákoli z nich.
- Tabulky kořisti přejmenované od 1.12.2 se přejmenují všude, kde je balíček jmenuje: cíl `loot_injections`, cíl `loot_removals` a jeho ID předmětů, tabulka `player_loot` a záznam `loot_table` (1.21.1: jeho `value`), takže `minecraft:entities/zombie_pigman` se stane `minecraft:entities/zombified_piglin`. `killed_by_player` s `inverse` se stane podmínkou `inverted`, `entity_properties` s `on_fire` se stane predikátem `flags` a názvy `set_attributes` jako `generic.maxHealth` se stanou `generic.max_health` (1.21.1: operace dostane nový název a `name` modifikátoru se stane jeho `id`).
- Přepis bloku z 1.12.2, který flattening rozdělil, například `overrides/minecraft/wool.json`, se čte jako přepis každého bloku, kterým se stal, všech šestnácti vln, protože 1.12.2 měnilo každou variantu najednou.
- `gameLoopFunction` souboru herních pravidel se stane tagem funkce `#minecraft:tick`, zapsaným jako `data/minecraft/tags/functions/tick.json`, protože herní pravidlo zmizelo. Čísla dimenzí balíčku se čtou přes jeho soubory `dimensions`, takže `"id": 7` v `dimensions/verdant.json` udělá ze 7 `mypack:verdant` všude, kde ji balíček jmenuje. Obě strany dvojice `villageBlocks` se opraví, šance se zachová a soubor `registry_remap` smí ponechat množná čísla 1.12.2 `minecraft:blocks` a `minecraft:items`.
- Šablona světa, která vypíná všechny struktury, které 1.12.2 v dimenzi mělo, vypíná i struktury, které má jen tato verze: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` a `trail_ruins` v Overworldu a `nether_fossils` v Netheru. Nech jeden z názvů z 1.12.2 zapnutý a ostatní se nechají být. Klíče ovládání generátorů, `blockWorldGenerators` a jeho společníci, se z převedené šablony vynechají jedním řádkem v logu, protože je tady nic nečte. Vrstvy `generatorOptions` ploché šablony mají názvy bloků opravené stejně, takže `minecraft:grass` se stane `minecraft:grass_block`.
- Funkce se přepisují řádek po řádku do syntaxe příkazů této verze. Id s datovými hodnotami procházejí týmiž datovými opravami, takže `give @p minecraft:wool 1 14` se stane `give @p minecraft:red_wool 1` a `give @p mypack:materials 1 5` dá variantu, jejíž `meta` bylo 5, a nbt předmětů, entit a bloků se opraví, jako by se opravovalo u světa (1.21.1: nbt předmětu se stane jeho komponentami). `testforblock`, `testfor` a `scoreboard players test` se stanou `execute if`, `execute <entity> <x> <y> <z> [detect ...]` se stane `execute as ... at @s [positioned ...] [if block ...] run`, `effect` převezme `give` a `clear`, `blockdata`, `entitydata` a `replaceitem` se stanou `data merge` a `item replace` a `scoreboard teams` a `scoreboard players tag` se stanou `team` a `tag`. Selektory vymění `score_X_min` a `score_X` za `scores`, `r` a `rm` za `distance`, `l` a `lm` za `level`, `m` za `gamemode`, `c` za `limit` a `sort` a `rx` a `ry` za `x_rotation` a `y_rotation`. Přenášejí se i čísla kouzel a efektů, názvy částic a zvuků, čísla herního režimu a obtížnosti, doba `weather` v sekundách a relativní `tp` jiné entity. Řádek, který převod přenést nedokáže, se změní v komentář (`# ` před řádkem) a log jmenuje soubor, řádek a důvod; funkce se stále načte, bez toho řádku, dokud se ručně neobnoví. `block_drops` se přenáší tak, jak je, jeho `meta` zapracované do názvu bloku nebo jeho `properties`.
- Dno plochého světa v 1.12.2 leželo na y 0 a tato verze klade plochý svět od jeho dna na y -64, takže převod posouvá výšky dolů s ním. Tam, kde je `worldType` šablony světa `flat` nebo `superflat`, se její `worldSpawn` a `resetSendsTo` posunou o 64 dolů (na její `worldMinHeight`, pokud ji uvádí), a stejně tak výšky `spawn`, `standIn` `at` a `spawnBox` týmu a `opens.lobby` souboru bodování, když je plochá každá šablona světa, kterou balíček dodává. Dimenze balíčku s terénem `flat` posune svůj `groundLevel` a každou pozici, která tuto dimenzi jmenuje, stejným způsobem (o její `minHeight`, pokud ji má). Funkce neříkají, kde běží, takže když je Overworld balíčku plochý, každé absolutní y v jeho funkcích se posune o 64 dolů, včetně `y` selektoru, a log to řekne jednou; výšky `~` a `^` se nechají být. Svět s normálním terénem si ponechá všechny souřadnice, protože jeho povrch zůstává na úrovni moře.
- Odvozený předmět uvádí pole a metody Mojangovými názvy na této verzi, takže `toolMaterial` se stane `tier`, `efficiency` se stane `speed`, `hasEffect` se stane `isFoil` a `getItemStackDisplayName` se stane `getName`. Viz [Odvozené předměty](03-blocks-and-items-1.md#odvozené-předměty).
- Soubory `soulbound`: `items` na této verzi přijímá holé id, protože tvary `:meta` a `:*` existují jen na 1.12.2. Klíč `nbt` čte kořenový tag stacku, což je na 1.21 a novějších jeho vlastní data.

Log nese jeden souhrnný řádek na každý převedený balíček a řádek na každý soubor, který přesunul, vynechal nebo nemohl přenést, a každý klíč, který tato verze už nečte, je stále jmenován parserem, který na něj narazí. Převod je snaha podle možností, ne hotový balíček: přečti ty řádky a dokonči ručně to, co jmenují, počínaje každým řádkem příkazu, který změnil v komentář, a každou texturou, pro kterou nenašel název. Tyto opravy dělej v kořeni balíčku nebo v samostatném zipu, nikdy ve složce `versions/`, kterou převod zapsal: jiná verze RDPL tu složku zapíše znovu.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](01-getting-started.md) · [Další →](03-blocks-and-items-1.md)
