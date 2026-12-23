[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-2.md) · [Další →](05-creatures-and-hazards.md)

# Výroba, kořist a obchod

## Zakázané bloky a předměty

*výroba, kořist a obchod*

`<namespace>/disabled/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Vyřadí bloky a předměty ze hry, aniž by je odregistrovalo, takže světy si ponechají svá ID a smazáním souboru se vše vrátí. S obsahem vanilly, módů i balíčků se zachází stejně, včetně vlastních bloků a předmětů balíčku, a zakázaný blok zakáže i svůj předmět, stejně jako zakázaný předmět zakáže svůj blok.

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Klíč             | Povinné | Hodnota                       | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | ------- | ----------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | ne      | seznam názvů bloků a předmětů | žádný   | Co je zakázáno. Název končící na `*` odpovídá každému názvu, který začíná zbytkem. `"@tab:building_blocks"` odpovídá každému předmětu v tom kreativním tabu, zapsanému jeho id za `@tab:` (bez namespace se bere `minecraft`); neznámý tab zapíše chybu s výčtem známých tabů a nezasáhne nic. `"*"` samotná znamená všechno                                                                                                                                                                                                                                                                                                           |
| `namespaces`     | ne      | seznam id módů                | žádný   | Každý blok a předmět daného módu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tags`           | ne      | seznam názvů tagů             | žádný   | Každý předmět v tagu předmětů a každý blok v tagu bloků s tímto názvem, přičemž oba tagy zůstanou prázdné. Počáteční `#` je povolen                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hideOnly`       | ne      | `true` nebo `false`           | `false` | `true` způsobí, že tento soubor skryje vše, co uvádí, jen v JEI. Ty bloky a předměty zůstanou vyrobitelné, pokládatelné a použitelné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `untag`          | ne      | seznam názvů bloků a předmětů | žádný   | Při načtení vyjme uvedené předměty ze všech tagů předmětů. Zůstanou ve hře, na rozdíl od zakázaných. Názvy se píší jako v `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hideCategories` | ne      | seznam id kategorií JEI       | žádný   | Kategorie receptů JEI, které se skryjí, podle id, jaké JEI kategorii přiřadí, například `minecraft:smelting` pro pecní recepty. Každá uvedená kategorie zmizí z JEI a HEI i se svými recepty. Čte se ze všech souborů bez ohledu na `hideOnly` a pro samotnou hru nic nemění. Id, které není platné nebo které žádný načtený plugin nezaregistroval, se zapíše do logu jako chyba („Disabled file hides JEI category“) a kategorie se ukáže jako dřív. Bez JEI nebo HEI nedělá nic. Balíček, který skrývá kategorie bez souboru se zakázanými bloky, to dělá v [souboru pro prohlížeč](10-other-mods.md#soubory-pro-prohlížeč-receptů) |
| `fluids`         | ne      | seznam názvů kapalin          | žádný   | Při načtení vyjme uvedené kapaliny ze všech tagů kapalin. Zůstanou ve hře                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`       | ne      | seznam id módů                | žádný   | Soubor se přeskočí, pokud není načten každý z nich. Položky `config:` a `file:` fungují jako všude jinde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `withPlacedForm` | ne      | `true` nebo `false`           | `false` | `true` zakáže také, u každého předmětu, který tento soubor vybere, předmět, jako který je položen. Položený blok vybraný jen tagem předmětu se neobjeví v zakázaném tagu bloků                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `bridges`        | ne      | `true` nebo `false`           | `false` | `true` zruší také každý recept, jehož data jmenují zakázaný předmět jako výstup, nebo jen zakázané předměty ve slotu, což dosáhne na typy receptů jiných módů. Nastavení v jednom souboru ho zapne pro každý zakázaný soubor                                                                                                                                                                                                                                                                                                                                                                                                           |
| `dimensions`     | ne      | seznam dimenzí                | žádné   | Omezí, co soubor zakazuje pro použití, pokládání, sbírání a čištění, na tyto dimenze, a to podle názvu, například `the_nether`, nebo podle plného id, například `minecraft:the_nether`. Recepty, kořist a obchody zůstávají zakázané všude. Soubor bez tohoto klíče zakazuje všude                                                                                                                                                                                                                                                                                                                                                     |

Zakázaný blok nebo předmět:

- zmizí ze všech karet kreativního režimu i z karty vyhledávání a v JEI je skrytý
- nemá žádný recept, který ho vyrábí nebo používá: odpadá každý recept každého typu, jehož výsledkem je, tedy výroba, pečení, řezání kamene i kování, a také každý recept se slotem, který může zaplnit jen on. Recept se slotem, který přijímá i něco jiného, zůstane a slot s tagem ho prostě ztratí spolu s tagem
- je odebrán z každého tagu předmětů a bloků a místo toho je uveden v `resourcedatapackloader:disabled`
- je odstraněn z každého losování kořisti, tedy z truhel, mobů i rybaření, z dropů bloků a z obchodů vesničanů i potulného obchodníka, a odhozený stack s ním zmizí
- nelze ho položit, použít, jím máchnout ani sebrat a stack v ruce se smaže, jakmile to hráč zkusí
- je smazán všude, kde se jeho stack objeví: z inventáře a truhly Endu hráče při přihlášení a poté každou sekundu, z jakéhokoli kontejneru, když ho hráč otevře, a z truhel a dalších inventářů při načtení jejich chunku
- je odstraněn ze světa tam, kde je položen: při načtení chunku se každý jeho blok změní ve vzduch, a s ním i jeho blokový objekt

Chceš-li umístěné bloky místo odstranění vyměnit za něco jiného, dej jim v šabloně světa řádek `blockReplacements`, například `thermal:tin_ore=minecraft:stone`, viz [Náhrady](09-control-1.md#náhrady). Blok, který proces náhrady vymění, se nechá na něm. Recepty, které jiný mód drží uvnitř svých strojů, patří tomu módu a nedosáhne se na ně. Skrytí z karet kreativního režimu a z JEI se děje na klientovi, takže vanilla klient předmět stále vypíše. `content.disabled` v konfiguraci složku vypne.

Chceš-li vyprázdnit tag, ale nechat jeho předměty ve hře, použij místo toho soubor tagu s `"replace": true` a prázdným `"values": []`, viz [Tagy](03-blocks-and-items-2.md#tagy).

## Zámky předmětů

*výroba, kořist a obchod*

`<namespace>/item_locks/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Skrývá předměty na kartách kreativního režimu, ve vyhledávání v kreativním režimu a v JEI hráče, dokud hráč nezíská pokrok.

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"],
  "recipes": true,
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Klíč                                                                                                    | Povinný | Hodnota                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------- | -------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | ano     | `namespace:path`           | žádný   | Pokrok, který musí hráč získat, aby se mu tyto předměty zobrazily. Soubor bez pokroku zůstává zamčený pro všechny, stejně jako soubor, který uvádí pokrok, jejž žádný pack nedefinuje; log to uvede při startu serveru                                                                                         |
| `names`                                                                                                 | ne      | seznam názvů předmětů      | žádný   | Co se zamyká. Název končící na `*` odpovídá každému názvu, který začíná zbytkem. `"@tab:building_blocks"` odpovídá každému předmětu v tom kreativním tabu, jako v souboru zakázání. `"*"` samotná znamená všechno                                                                                              |
| `namespaces`                                                                                            | ne      | seznam ID módů             | žádný   | Každý předmět daného módu                                                                                                                                                                                                                                                                                      |
| `tags`                                                                                                  | ne      | seznam tagů předmětů       | žádný   | Každý předmět v tagu                                                                                                                                                                                                                                                                                           |
| `requires`                                                                                              | ne      | seznam ID módů             | žádný   | Soubor se přeskočí, pokud nejsou načteny všechny. Položky `config:` a `file:` fungují stejně jako všude jinde                                                                                                                                                                                                  |
| `recipes`                                                                                               | ne      | `true` nebo `false`        | `false` | `true` zakazuje i výrobu: výrobní recept, jehož výsledkem je jeden z těchto předmětů, ukáže prázdný výsledný slot, dokud je zámek pro daného hráče zavřený, stejně jako [zámek receptu](#zámky-receptů). Hráč, který zámek splnil, vyrábí jako obvykle                                                         |
| `message`                                                                                               | ne      | text nebo `card:<id>`      | žádná   | Prostý text, ne jazykový klíč, zobrazí se červeně s obvyklými značkami textu (tučně, kurzívou, kód) nad hotbarem, když zámek zablokuje craft, takže jen při `recipes` na `true`, nejvýše jednou za 2 sekundy. `card:<id>` místo toho zobrazí tuto kartu                                                        |
| `withPlacedForm`                                                                                        | ne      | `true` nebo `false`        | `false` | `true` zamkne navíc u každého předmětu, který tento soubor vybere, předmět, jakým je položen                                                                                                                                                                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu       | žádný   | Postavení, které hráč potřebuje, se ověřuje stejně jako u zámku receptu. Když je nastaveno `advancement`, hráč potřebuje obojí                                                                                                                                                                                 |
| `data`                                                                                                  | ne      | objekt nebo seznam objektů | žádný   | Kontroly synchronizovaných dat, které musí hráč splnit, zapsané jako `data` u brány spawnu. Každá kontrola musí platit                                                                                                                                                                                         |
| `worn`                                                                                                  | ne      | název předmětu             | žádný   | Předmět, který musí hráč nosit ve slotu brnění, nebo ve slotu Curios, když je Curios nainstalován                                                                                                                                                                                                              |
| `gate`                                                                                                  | ne      | id brány                   | žádný   | [Brána](06-the-world-1.md#brány), kterou musí hráč mít odemčenou. Brána, kterou nic nedefinuje, se nikdy neotevře                                                                                                                                                                                              |
| `fluids`                                                                                                | ne      | seznam názvů tekutin       | žádný   | Každý předmět, který drží některou z těchto tekutin, například naplněné vědro nebo nádrž. Názvy jsou plná id tekutin, například `minecraft:lava`                                                                                                                                                               |
| `tooltip`                                                                                               | ne      | text                       | žádný   | Řádek přidaný k popisku zamčeného předmětu, dokud podmínka `team`, `notTeam`, `anyTeam` nebo skóre hráče neplatí. Klient vidí týmy vždy a skóre jen tehdy, když mu výsledková tabule poslala ten cíl, takže zámek, který čeká na `tag`, `dietAtLeast`, `data`, `worn`, `gate` nebo pokrok, žádný řádek neukáže |

Zamčený předmět zůstává skrytý na kartách kreativního režimu, ve vyhledávání v kreativním režimu a v JEI hráče, dokud hráč nezíská pokrok. Platí to pro každého hráče zvlášť a server každému klientovi sdělí, které zámky jsou pro daného hráče otevřené.  Zámek mění jen to, co seznamy ukazují: používání zadržují [Zámky receptů](#zámky-receptů) a `anvils`, a [Zakázané bloky a předměty](#zakázané-bloky-a-předměty) vyřadí předmět ze hry pro všechny. Více souborů se sčítá a předmět, který odpovídá dvěma souborům, potřebuje oba pokroky. Soubor, který nevybere žádný předmět, se přeskočí a log to uvede. `content.itemLocks` v konfiguraci složku vypíná.

## Váha předmětů

*výroba, kořist a obchod*

`<namespace>/weights/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Dává předmětům nesenou váhu a limit nošení a při překročení limitu hráče postupně zpomaluje, jak náklad roste. Bez načtené váhy se nic neváží. `content.weights` v konfiguraci: `true` váží to, co balíčky načtou; `false` neváží nic, ať balíčky načtou cokoli.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt"], "add": 25 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Klíč              | Povinný | Hodnota                      | Výchozí  | Co dělá                                                                                                          |
| ----------------- | ------- | ---------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------- |
| `requires`        | ne      | seznam ID módů               | žádný    | Soubor se přeskočí, pokud nejsou načteny všechny. Položky `config:` a `file:` fungují stejně jako všude jinde    |
| `unit`            | ne      | řetězec                      | `""`     | Popisek čísel, například `kg`. Vyhrává poslední soubor, který ho nastavil                                        |
| `default`         | ne      | číslo od 0                   | `0`      | Váha každého předmětu, který žádný záznam nejmenuje. `0` nechá nepojmenované předměty bez váhy                   |
| `limit`           | ne      | číslo větší než 0            | žádný    | Limit nošení. Bez něj se váhy počítají, ale nic se neomezuje                                                     |
| `hardLimit`       | ne      | číslo větší než 0            | žádný    | Pevný strop jako násobek `limit` (`1.1` znamená 110 procent). Za ním se odmítne to, co pojmenuje `hardLimitMode` |
| `hardLimitMode`   | ne      | `pickup`, `take` nebo `both` | `both`   | Kterým způsobem získávání předmětů strop odmítá, viz níže                                                        |
| `stackBudget`     | ne      | číslo větší než 0            | žádný    | Snižuje maximální velikost stacku každého předmětu s vahou na tuto hodnotu dělenou jeho vahou, viz níže          |
| `stackBudgetMin`  | ne      | celé číslo od 1 do 64        | `1`      | Nejnižší maximální velikost stacku, kterou nastavuje `stackBudget`                                               |
| `bonuses`         | ne      | seznam položek bonusů        | žádný    | Každá přidává k limitu, dokud platí její podmínka, viz níže                                                      |
| `tiers`           | ne      | seznam položek stupňů        | žádný    | Stupně zatížení, viz níže                                                                                        |
| `containerFactor` | ne      | číslo od 0                   | `1.0`    | Podíl obsahu nošeného kontejneru, který se počítá. Vlastní váha kontejneru se počítá vždy celá                   |
| `countContents`   | ne      | `none`, `rdpl` nebo `all`    | `rdpl`   | Které nošené kontejnery počítají svůj obsah, viz níže                                                            |
| `wornFactor`      | ne      | číslo od 0                   | `1.0`    | Podíl slotů brnění a Curios, který se počítá                                                                     |
| `creative`        | ne      | logická hodnota              | `false`  | `true`: hráči v kreativním režimu jsou zatíženi. `false`: nejsou zatíženi. Diváci nikdy                          |
| `tooltip`         | ne      | logická hodnota              | `true`   | `true`: popisky předmětů ukazují váhy, viz níže. `false`: neukazují                                              |
| `hud`             | ne      | objekt                       | viz níže | Pruh váhy a řádek inventáře, viz níže                                                                            |
| `items`           | ne      | seznam položek předmětů      | žádný    | Váha každého předmětu nebo skupiny, viz níže                                                                     |

`items` je seznam položek. Každá přijímá `weight` (číslo od 0, povinné; položka bez něj se přeskočí a v logu se objeví řádek o tom) a alespoň jeden způsob, jak vybrat předměty: `names` (stejné tvary jako jinde: `namespace:name`, a koncové `*` pro každý název, který začíná zbytkem; název bloku váží jeho předmět), `namespaces` (každý předmět módu) nebo `tags` (každý předmět v tagu předmětů, psaný jako `namespace:path` bez `#`). Když na předmět sedí víc pravidel, vyhrává nejkonkrétnější, v tomto pořadí: klíč `weight` v souboru samotného předmětu, bloku nebo přepsání; položka `names`; `tags`; `namespaces` nebo koncové `*` u předpony; a `default`. Klíč `oreDict` se na tomto řádku nečte a zapíše do logu varování.

`bonuses` je seznam položek, z nichž každá přidá `add` k limitu, dokud platí podmínka. `add` je číslo, povinné, a může být záporné. `advancement` (`namespace:path`) platí, jakmile ho hráč získal, a `worn` (seznam názvů předmětů) platí, dokud je některý z nich nasazený ve slotu brnění, v druhé ruce nebo v Curios. Položka bez žádné z těchto podmínek se přeskočí a log to uvede.

`tiers` je seznam stupňů seřazený podle `above`, které je násobkem `limit` (`0.75` znamená 75 procent). Platí nejvyšší dosažený stupeň a stupně se nesčítají. Každý stupeň přijímá `above` (číslo větší než 0, povinné), `speed` (-1 až 0, výchozí `0`, změna rychlosti pohybu, takže `-0.25` znamená o 25 procent pomaleji), `sprint` (logická hodnota, výchozí `true`, `false` zastaví běh), `jump` (logická hodnota, výchozí `true`, `false` zastaví skákání), `exhaustion` (číslo od 0, výchozí `0`, dodatečné vyčerpání hladu za sekundu), `effects` (seznam stejných objektů, jaké berou efekty jídla, drží se, dokud je hráč ve stupni, a obnovuje se každé 2 sekundy, částice jsou skryté) `color` (hexadecimální barva, například `FF8800`, výchozí `FFFFFF`, barva pruhu váhy, dokud je hráč ve stupni), a `message` (text nebo klíč jazyka, zobrazí se na panelu akcí, když hráč do stupně vstoupí).

Co hráč vidí: s `tooltip` nastaveným na `true` končí popisek předmětu šedým řádkem s jeho vahou, a když je v zásobníku víc kusů, i vahou celého zásobníku, a nesený kontejner přidává řádek s vahou svého obsahu. `hud` přijímá `show` (`never`, `tiers` nebo `always`, výchozí `tiers`, který ukazuje pruh až od prvního dosaženého stupně) a `inventory` (logická hodnota, výchozí `true`, řádek s celkem a limitem pod oknem inventáře). `anchor` určuje, kde pruh leží: `hotbar` (výchozí, vpravo od hotbaru), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` nebo `bottom_right`. `x` a `y` (celá čísla, výchozí `0`) ho pak posunou v pixelech GUI, `x` doprava a `y` dolů; nic se neořezává, takže pruh posunutý mimo obrazovku není vidět. Pruh je plný při `limit` násobeném `hardLimit` (při `limit` bez `hardLimit`) a má barvu `color` aktuálního stupně. Nic z toho se nekreslí, dokud je konfigurační volba `vanillaClients` nastavena na `true`.

| Klíč            | Typ     | Výchozí | Co dělá                                                                                                          |
| --------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | boolean | `false` | `true`: pokaždé, když hráč přejde do nového stupně, akční lišta ukáže jeho váhu, limit, stupeň a rychlost pohybu |

`hardLimit` odmítá předměty, které by hráče dostaly přes `limit` násobené `hardLimit`. Při `pickup` nebo `both` hráč z položeného stacku sebere jen tolik, kolik se vejde, zbytek zůstane na zemi a na panelu akcí se objeví, že je to příliš těžké. U `take` nebo `both` se klik, který by hráče dostal přes strop, odmítne a nic se nepřesune: vybírání z truhly nebo jiného kontejneru, výstup craftingu nebo tavení, nebo otevřený nošený kontejner (úměrně `containerFactor`, takže nikdy při `1`). Levý klik nebo shift-klik váží celý stack, pravý klik jeho polovinu zaokrouhlenou nahoru, a na panelu akcí se objeví, že je to příliš těžké. Neověřeno: shift-klik na výstupu craftingu váží jen první výrobu, a také slot z jiného modu, který přepisuje `mayPickup` bez volání originálu, například `SlotItemHandler` z Forge, který používá mnoho modových skladovacích bloků. `stackBudget` nastaví maximální velikost stacku každého předmětu na `stackBudget` dělené jeho vahou, zaokrouhlené dolů, nikdy pod `stackBudgetMin` a nikdy nad vlastní maximální velikost stacku předmětu. Předmět s více váhami podle metadat používá tu nejtěžší; předměty s poškozením, předměty, které se už skládají na 1, a předměty s vahou 0 si ponechají svou maximální velikost stacku. Příkazy `/give` a další pak odmítnou počet vyšší než nová maximální velikost stacku.

Nese se: hlavní inventář a hotbar, druhá ruka, stack na kurzoru, sloty brnění a Curios (krát `wornFactor`), blok nesený funkcí nošení RDPL a nesené kontejnery podle toho, co dovolí `countContents`. Otevřená truhla, ender truhla a předměty na zemi se nepočítají. `countContents` bere `none` (jen samotný kontejner), `rdpl` (pytle a kontejnery RDPL) nebo `all` (také každý jiný nesený předmět, který sám drží předměty, například shulker box nebo batoh jiného módu, přes obsluhu předmětů nebo data block entity předmětu se seznamem `Items`, vnořeně až do 3 úrovní). `containerFactor` nastavuje podíl obsahu kontejneru, který se počítá.

Hodnoty se drží v tisícinách. Součet se aktualizuje při sbírání, vyhození, craftu, tavení, použití, pokládání, otevření a zavření kontejneru, přihlášení, respawnu, změně dimenze a pokrocích, a kontroluje se také každou půlsekundu. Neplatná hodnota zapíše do logu chybu s názvem souboru a ignoruje se. Operátoři mohou součet hráče zjistit příkazem `/rdplserver weight [player]`. Rychlost je modifikátor atributu a klientský mod nepotřebuje, takže váhy fungují s vanilla klienty.

## Recepty pro pec a paliva

*výroba, kořist a obchod*

`<namespace>/furnace/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Přidává a odebírá recepty pro pec. Odebrání odstraní i odpovídající recepty pro vysokou pec, udírnu a táborák, protože 1.12.2 držela všechny recepty pečení v jediném seznamu pece; přidání je jen recept pro pec.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:wet_sponge", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Položky pod `add`:

| Klíč         | Povinné | Hodnota        | Výchozí | Co dělá                                                                                                                                                     |
| ------------ | ------- | -------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | ano     | název předmětu | žádný   | Co vchází                                                                                                                                                   |
| `output`     | ano     | název předmětu | žádný   | Co vychází                                                                                                                                                  |
| `count`      | ne      | celé číslo     | `1`     | Kolik kusů vychází                                                                                                                                          |
| `experience` | ne      | číslo          | `0.0`   | Zkušenosti za každý vytavený předmět, nejvýše jeden bod: 1.0 nebo více dá jeden bod za každý vyjmutý předmět, takže `count` 2 dá dva. Železná ruda dává 0.7 |
| `time`       | ne      | int, ticky     | `200`   | Jak dlouho trvá jedno tavení, nejméně 1                                                                                                                     |

Přidání, jehož vstup už něco taví, se ignoruje a log pojmenuje recept, který v cestě stojí, stejně jako v 1.12.2; odeber ten recept ve stejném souboru nebo v dřívějším, aby se nahradil. Výjimkou je přidání se stejným vstupem a výstupem jako existující recept a `time` jiným než 200, které jen nastaví čas tohoto receptu. Prohlížeče receptů a módové pece, které čtou vlastní čas receptu, stále vidí starý čas.

Položky pod `remove` jsou buď holý název předmětu, který odebere každý recept, jenž ho vyrábí, nebo objekt s `input`, `result` nebo oběma, který výběr zúží. Odebrání, které neuvádí ani jedno, se přeskočí a log to oznámí.

`fuel_conversions` je seznam pravidel pro slot paliva: když pec dokončí tavení jednoho `smelted` s `fuel` v tom slotu, celý obsah slotu se nahradí jedním předmětem `leaves`, jako mokrá houba s prázdným kbelíkem zanechá kbelík vody. Pozdější pravidlo vyhrává. Vysoké pece a udírny dělají totéž.

| Klíč      | Povinné | Hodnota                            | Výchozí | Co dělá                                                                                                                                      |
| --------- | ------- | ---------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | ano     | název předmětu, název `#` nebo `*` | žádná   | Co se má natavit                                                                                                                             |
| `fuel`    | ano     | název předmětu, název `#` nebo `*` | žádná   | Co musí být ve slotu paliva                                                                                                                  |
| `leaves`  | ano     | název předmětu                     | žádný   | Co slot paliva obsahuje potom. Za názvem může následovat NBT ve složených závorkách; NBT, které nejde zpracovat, se zapíše při každém tavení |

Soubory se uplatňují v pořadí načtení, v každém souboru nejdřív odebrání a pak přidání. Odebrání v pozdějším souboru tedy odstraní i přidání z dřívějšího souboru, ale k přidání, které přijde po něm, nikdy nedosáhne. Přidání se počítá jako recept pro pec módu, jemuž patří jeho výstup, takže ho `blockFurnaceRecipes` a `blockedFurnaceMods` blokují jako každý jiný.

`<namespace>/fuels/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Klíč       | Povinné       | Hodnota           | Výchozí | Co dělá                   |
| ---------- | ------------- | ----------------- | ------- | ------------------------- |
| `item`     | jedno ze dvou | název předmětu    | žádný   | Předmět, který hoří       |
| `tag`      | jedno ze dvou | id tagu           | žádný   | Hoří všechno v tomto tagu |
| `burnTime` | ano           | celé číslo, ticky | `0`     | Uhlí je 1600, prkno 300   |

## Odebrání receptů

*výroba, kořist a obchod*

`<namespace>/recipe_removals/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se skládá. Odebírá výrobní recepty. Recept zmizí, jakmile ho zasáhne alespoň jeden výběr, nebo, je-li `match` nastaveno na `all`, až ho zasáhnou všechny klíče, které soubor uvádí.

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

S `match` nastaveným na `all` soubor odebere jen recepty, které splňují každý klíč, který uvádí. Tento soubor odebere luky, které vyžadují provázek:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Při `match` nastaveném na `all` určují uvedené `types`, na jakých typech se posuzují ostatní klíče. Tento soubor tedy odebere jmenované recepty všech typů:

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` vybere recept podle NBT jeho výsledku a `grid` podle rozložení, v němž se craftí. Tento soubor odstraňuje tvarovaný recept na pochodeň:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Tento odebírá recepty, jejichž výsledek nese tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Klíč              | Povinné | Hodnota               | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------- | ------- | --------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | ne      | seznam řetězců        | žádný   | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `includeScripted` | ne      | boolean               | `false` | `true`: tento soubor odebere i vyňaté recepty uvedené níže a každý klíč posuzuje na každém typu receptu; `false`: zůstanou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `names`           | ne      | seznam                | žádný   | Názvy receptů k odebrání. Koncová `*` odpovídá každému názvu začínajícímu tímto textem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `namespaces`      | ne      | seznam                | žádný   | Všechny recepty těchto namespace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `outputs`         | ne      | seznam názvů předmětů | žádný   | Všechny recepty, které vyrábějí některý z těchto předmětů. Název začínající `#` je tag předmětu a odpovídá každému receptu, jehož výsledek je v něm                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `inputs`          | ne      | seznam názvů předmětů | žádný   | Všechny recepty s ingrediencí, do které se vejde některý z těchto předmětů. Název začínající `#` je tag předmětu. `"@tab:building_blocks"` znamená každý předmět v tom kreativním tabu (`outputs` to nepřijímá)                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `regex`           | ne      | seznam textů          | žádný   | Regulární výraz Javy, který odpovídá libovolné části názvu receptu (hledá se, nejde o úplnou shodu; ukotvi ho `^` a `$`), například `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `types`           | ne      | seznam                | žádný   | Názvy typů receptů, například `minecraft:smelting`, nikdy id serializeru, například `minecraft:crafting_shaped`. Zmizí každý recept těchto typů, ať ho zaregistroval kterýkoli mód. Koncová `*` odpovídá každému typu začínajícímu textem před ní: `create:*` jsou všechny typy Create a samotná `*` všechny typy. Při `match` nastaveném na `all` určují uvedené typy, na jakých typech se posuzují ostatní klíče. `minecraft:brewing` (recepty vaření a vanilla směsi) a `minecraft:anvil` (práce na kovadlině balíčku) se počítají také jako typy; `*` a `minecraft:*` na ně nikdy nedosáhnou, proto je třeba uvést je jmenovitě |
| `groups`          | ne      | seznam textů          | žádný   | Všechny recepty, jejichž řetězec `group` je některý z těchto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `paths`           | ne      | seznam cest           | žádný   | Pro typ receptu, jehož ingredience nebo výsledky leží pod neobvyklými klíči JSON. Každá cesta je tečkovaná od vrcholu JSON receptu, například `ingredients.0.item` nebo `results.0.id`, a čte ji `inputs` a `outputs`, když recept nedá nic jiného ke čtení. Cesta, která v receptu chybí, se tiše přeskočí. Cesta s prázdnou částí se zaloguje a přeskočí                                                                                                                                                                                                                                                                          |
| `match`           | ne      | `any` nebo `all`      | `any`   | `any`: recept se vybere, když odpovídá kterémukoli uvedenému klíči. `all`: jen když odpovídá každému uvedenému klíči; v rámci jednoho klíče stačí kterákoli z jeho hodnot. Jakákoli jiná hodnota zaloguje jednu chybu a nevybere nic. Každý soubor má vlastní `match`                                                                                                                                                                                                                                                                                                                                                               |
| `outputNbt`       | ne      | text SNBT             | žádný   | Recepty, jejichž výsledek drží tento NBT. Shoda je částečná, takže výsledek může držet víc. Funguje samostatně, u výrobních receptů; s dalšími klíči vedle něj musí platit všechny                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `grid`            | ne      | objekt nebo seznam    | žádný   | Recepty vyrobené tímto způsobem. Objekt s `pattern` a `key` je tvarový rozvrh stejné velikosti, zrcadlový tvar je přijat a mezera je prázdný slot. Seznam je bez tvaru se stejným počtem. Každá buňka je název předmětu nebo tag `#` předmětu a musí se rovnat tomu, co slot přijímá. Nikdy neodpovídá položkám vaření, vaření lektvarů ani kovadliny. Funguje samo; s dalšími klíči vedle něj musí platit všechny                                                                                                                                                                                                                  |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` a `paths` posuzují jen výrobní recepty. `types` posuzuje každý typ receptu podle jeho id typu. Soubor s `includeScripted` posuzuje každý klíč na každém typu. `outputNbt` a `grid` se posuzují, až se načtou i tagy. Recept, který výběr nemůže přečíst, například recept jiného modu, jenž při čtení selže, se přeskočí s jedním řádkem v logu a nevybere se. Když typ receptu nemá předmět, tag ani id, které výběr umí přečíst, log to jednou řekne: `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` a výběr, který jmenuje tag předmětu, se posuzují, až se tagy načtou, chvíli po receptech, takže se takové odebrání ukáže v druhém řádku logu: `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. Recepty, které vytvoří skript jako KubeJS, zůstanou ušetřeny, pokud soubor nenastaví `includeScripted`.

## Výměna receptů

*výroba, kořist a obchod*

`<namespace>/recipe_swaps/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Nahrazuje jeden předmět jiným ve výrobních a pecních receptech, aniž bys každý recept přepisoval ručně.

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

Soubor, který místo výměn nastavuje zbytky:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Klíč        | Povinné                                                                                        | Hodnota        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                 |
| ----------- | ---------------------------------------------------------------------------------------------- | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | ne                                                                                             | seznam id módů | žádný   | Soubor se načte, jen když jsou načteny všechny tyto módy                                                                                                                                                                                                                                                                                |
| `swaps`     | ano, pokud soubor nemá `remainder`, `transfer`, `template`, `edit`, `script` nebo `scriptFile` | seznam         | žádný   | Výměny, provedené v pořadí                                                                                                                                                                                                                                                                                                              |
| `transfer`  | ne                                                                                             | objekt         | žádný   | Soubor s `transfer` a objektem `recipes` a bez `swaps` způsobí, že pojmenované výrobní recepty přenesou data z mřížky na výsledek, jak je popsáno níže v Přenosu                                                                                                                                                                        |
| `remainder` | ne                                                                                             | seznam         | žádný   | Soubor s `remainder` a objektem `recipes` a bez `swaps` nastaví, co pojmenované výrobní recepty nechají v mřížce místo toho, co tam nechaly dřív; položky jsou popsány níže. `recipes` bere výběry z [Odebrání receptů](#odebrání-receptů). Recepty, které vytvoří skript, se mění, jen když soubor nastaví `includeScripted` na `true` |

Položky pod `remainder`:

| Klíč         | Povinný          | Hodnota                                           | Výchozí    | Co dělá                                                                                                                                        |
| ------------ | ---------------- | ------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | ano              | název předmětu nebo název `#`                     | žádná      | Spotřebovaná ingredience, na kterou položka platí                                                                                              |
| `returns`    | v režimu `fixed` | název předmětu, `"self"` nebo `"none"`            | žádný      | Co zanechá. `"self"` je totéž co `reuse` a `"none"` totéž co `none`; obojí platí jen v režimu `fixed`                                          |
| `slot`       | ne               | int                                               | každý slot | Index mřížky počítaný od 0, jak je uveden u Pravidel výroby                                                                                    |
| `mode`       | ne               | `fixed`, `reuse`, `damage`, `none` nebo `destroy` | `fixed`    | `fixed` zanechá `returns`; `reuse` zanechá samotnou ingredienci; `damage` ji zanechá poškozenou; `none` a `destroy` obojí nechají slot prázdný |
| `amount`     | ne               | int                                               | `1`        | Kolik se vrátí, v režimech `fixed`, `reuse` a `damage`                                                                                         |
| `damage`     | ne               | int                                               | `1`        | Poškození přidané v režimu `damage`. Předmět přes své maximum se rozbije a předmět bez výdrže se nezmění                                       |
| `nbt`        | ne               | text SNBT                                         | žádný      | Sloučí se do NBT vráceného předmětu                                                                                                            |

Položky pod klíčem `swaps`:

| Klíč       | Povinné | Hodnota                    | Výchozí      | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------- | ------- | -------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | ano     | objekt                     | žádný        | Co se nahrazuje: `names` (koncová `*` odpovídá každému názvu začínajícímu tímto textem), `namespaces` a `tags`, klíče z [Zakázané bloky a předměty](#zakázané-bloky-a-předměty)                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `to`       | ano     | název předmětu nebo `#tag` | žádný        | Co je nahradí, například `minecraft:iron_ingot`, nebo tag předmětu zapsaný s `#`, například `#c:ingots/iron`. S tagem každý slot receptu, který drží nahrazený předmět, dostane tento tag, takže přijme kteréhokoli člena. Tag nemůže být tím, co recept vyrábí: kde by `output` nebo cesta výsledku nahradila výsledek tagem, výsledek zůstane a log to řekne. `to`, které není platným názvem předmětu nebo tagu, přeskočí položku, stejně tak tag, který neexistuje                                                                                                                                              |
| `output`   | ne      | boolean                    | `false`      | `true` nahradí `from` také tam, kde je to, co recept vyrábí. `false`: nahradí `from` jen tam, kde je surovinou. Počet zůstane a NBT starého výsledku se zahodí                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `recipes`  | ne      | objekt                     | každý recept | Omezí výměnu na výrobní recepty, které jeho výběr vybere, se stejnými klíči a `match` jako [Odebrání receptů](#odebrání-receptů). `recipes.types` je id typu receptu, například `minecraft:smelting`. Výběr, který uvádí `types`, zasáhne i recepty těchto typů, hledané přes jejich JSON. Položka s `recipes` pecní recepty nechá být, pokud její výběr neuvádí jejich typ. Vaření a práce na kovadlině se mění jen tehdy, když je `recipes.types` jmenuje                                                                                                                                                         |
| `types`    | ne      | seznam typů receptů        | žádný        | Typy receptů, které výměna také zasáhne, podle řetězce `type` z JSON receptu, například `minecraft:smoking` nebo vlastní typ módu. Koncová `*` trefí každý typ, který začíná textem před ní, takže `create:*` jsou všechny typy Create a samotná `*` jsou všechny typy. `*` kdekoli jinde nebo název, který není platný, se zaloguje a přeskočí. Recept daného typu se prohledává přes svůj JSON, ne podle typu                                                                                                                                                                                                     |
| `except`   | ne      | objekt                     | žádná        | Vynechá recepty, které vybere: stejné klíče a `match` jako u `recipes`, včetně `types`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `to` + NBT | ne      | řetězec                    | žádná        | `to` může mít za názvem NBT, například `mod:sword{Tier:2}`. Vyměněný slot pak bere jen předměty s tímto NBT a vyměněný výsledek ho nese. 1.12.2 s ním nechá vstupy pece být. Na 1.21.1 a 26.x se musí každá komponenta přesně shodovat                                                                                                                                                                                                                                                                                                                                                                              |
| `paths`    | ne      | seznam cest                | žádný        | Vyžaduje `types`. Omezí hledání v receptech těchto typů na tato místa, každé jako tečkovanou cestu od začátku JSON receptu, například `ingredients.0.item` nebo `results.0.id`. Cesta, která v receptu chybí, se tiše přeskočí. Cesta s prázdnou částí se zaloguje a přeskočí. Cesty bez `types` se zalogují jako `has paths but no types, ignoring its paths`. Cesta, která má v některé své části `result` nebo `output`, se bere jako výsledek a nahradí se, i když je `output` `false`. Když se vynechá, prohledá se každá část receptu a části, jejichž klíč obsahuje `result` nebo `output`, se řídí `output` |

Recept, jehož vyměněný tvar už nejde načíst, zůstane beze změny a log to řekne: `Left <recipe> alone, its swapped form does not parse`. `recipes` a `except` výměny berou každý klíč z [Odebrání receptů](#odebrání-receptů). `types` položky výměny se, stejně jako `types` na úrovni souboru u přepisu, porovnává s řetězcem `type` z JSON receptu, například `minecraft:crafting_shaped`, zatímco `types` uvnitř `recipes` nebo `except` je id typu receptu, například `minecraft:smelting`.

Slot, který přijímá jen předměty `from`, se změní na `to`. Slot, který přijímá i jiné předměty, si je ponechá a přijme i `to`, ale ztratí svůj tag, takže předmět přidaný do tagu později se tam nevezme. Předmět `from` dosáhne na slot zapsaný jako tag, který ho obsahuje, a tag `from` dosáhne na slot, který jmenuje některý z jeho předmětů.

`to` zapsané jako `#tag` je výměna tagu, ne výměna předmětu. Každý slot, který držel nahrazený předmět, místo něj přijme tag, a slot, který držel i jiné předměty, si je ponechá a dostane přidaný tag. Slot, který je sám zapsán jako tag, zůstane beze změny a log to řekne.

Vaření a práce na kovadlině se dotknou jen tehdy, když `recipes.types` pojmenuje `minecraft:brewing` nebo `minecraft:anvil`, a `output` pak vymění i jejich výsledky. Směsi lektvarů zůstanou, jak jsou.

Předmět `to`, kterému odpovídá jeho vlastní `from`, zůstává: ostatní předměty z `from` se nahradí a slot, který obsahuje jen `to`, se nezmění. Vstup pecního receptu se nevymění, pokud je `to` už vstupem jiného receptu stejného druhu, tavení, vysoké pece, udírny nebo ohniště, a log pojmenuje ten recept.

Výměny přepisují soubory receptů při načítání, takže běží znovu při každém `/reload`. Odebírání a blokování receptů posuzují recept podle toho, co vyráběl před výměnou, jako na 1.12.2; [Zakázané bloky a předměty](#zakázané-bloky-a-předměty), [soubory pece](#recepty-pro-pec-a-paliva) a [zámky receptů](#zámky-receptů) vidí vyměněný recept.

Výrobní a pecní recepty a každý recept typu uvedeného v `types` se přepisují, stejně jako vaření lektvarů a práce na kovadlině, když jsou jmenovány. Recept jiného typu, který jmenuje nahrazený předmět, zůstane beze změny a log jednou uvede jeho typ spolu s příkladem receptu. Log to pak shrne: `Replaced N ingredient(s) and N result(s) in N recipe(s)` a `Left N recipe(s) alone`, pokud nějaké zůstaly. Recepty, které vytvořil skriptový mód, se nepřepisují a log to řekne.

Přenos: soubor, který způsobí, že výsledek si ponechá data jedné ingredience a převezme části jiné:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Klíč     | Povinné | Hodnota                                        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                           |
| -------- | ------- | ---------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | ano     | `armor`, `tool`, `weapon`, předmět nebo `#tag` | žádný   | Ingredience, jejíž data výsledek drží celá, včetně poškození. `armor`, `tool` a `weapon` se shodují podle druhu předmětu; název předmětu nebo tag předmětu začínající `#` se shodují s tím předmětem                                                                                                              |
| `source` | ano     | `book`, předmět nebo `#tag`                    | žádný   | Ingredience, ze které pocházejí části z `take`. `book` je očarovaná kniha, jejíž uložená očarování se počítají jako její očarování                                                                                                                                                                                |
| `take`   | ano     | seznam                                         | žádný   | Části vzaté ze `source`: `enchantments` se slijí na výsledek, vyšší úroveň vyhraje a očarování, které výsledek nemůže převzít nebo které se s některým z jeho má, se přeskočí, jako to dělá kovadlina; `name` nastaví vlastní jméno; `damage` nastaví poškození; `nbt` sloučí NBT značky kořenové značky předmětu |

Pro každé se použije první odpovídající ingredience v mřížce a obě musejí být v různých slotech. Přenos přijme jen obyčejný tvarovaný nebo netvarovaný výrobní recept; jiný typ receptu se přeskočí a log to řekne. Náhled výsledku ve slotu, obyčejný klik i shift-klik dají stejný výsledek a vanilla klient ho vidí z aktualizace slotu. Log to shrne: `Gave N crafting recipe(s) a transfer`.

Přepisy receptů: soubor v `recipe_swaps`, který má `template`, `edit`, `script` nebo několik z nich dohromady a nepotřebuje `swaps`, mění recepty podle jejich JSON. Pokrývá recepty, které jmenuje jeho limit `recipes` a seznam `types`, a když jsou zadány oba, recept musí odpovídat oběma.

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Klíč           | Povinné                    | Hodnota         | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| -------------- | -------------------------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | ne                         | seznam módů     | žádný   | Soubor se načte, jen když jsou načteny všechny tyto módy                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `recipes`      | jedno z tohoto a `types`   | objekt          | žádný   | Které recepty, se stejnými klíči a `match` jako [Odebrání receptů](#odebrání-receptů): `names` (koncová `*` odpovídá každému názvu začínajícímu tímto textem), `namespaces`, `regex`, `outputs`, `inputs`, `groups`, `types` a `paths`. `types` zde je id typu receptu, kdežto `types` na úrovni souboru níže je JSON `type` receptu. Neplatný `regex` se zaloguje a soubor se přeskočí                                                                                                                                                                                         |
| `types`        | jedno z tohoto a `recipes` | seznam          | žádný   | JSON `type` receptů, s koncovou `*` pro předponu, jako u `types` ve výměně                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `template`     | ne                         | objekt          | žádný   | Recept se stane tímto objektem. V každém řetězci se `{path}` nahradí tím, co starý recept drží na této tečkované cestě, například `{result.id}` nebo `{ingredients.0.item}`. Řetězec, který je jen zástupným znakem, převezme hodnotu tak, jak je, ať je to číslo, text, objekt nebo seznam. Zástupný znak uvnitř delšího textu potřebuje jedinou hodnotu, jinak se recept nechá beze změny a log řekne proč. Cesta, kterou starý recept nemá, nechá recept beze změny. Šablona, která není objekt, se zaloguje a ignoruje. Podmínky receptu se zachovají, když je šablona nemá |
| `edit`         | ne                         | seznam          | žádný   | Změny provedené na receptu, v pořadí. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `script`       | ne                         | text            | žádný   | JavaScript, který změní každý odpovídající recept, viz níže. Nelze spolu s `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `scriptFile`   | ne                         | cesta           | žádný   | Totéž jako cesta pod `scripts/` ve stejném jmenném prostoru, končící na `.js`, viz [Skriptování](09-control-1.md#skriptování)                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `before_swaps` | ne                         | logická hodnota | `false` | `true`: přepis proběhne před výměnami předmětů. `false`: po nich                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

| Klíč `edit` | Povinné               | Hodnota         | Výchozí   | Co dělá                                                                                                                                                                                                                          |
| ----------- | --------------------- | --------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`        | ano                   | text            | žádný     | `set` vloží `value` na `path` a přidá ho, když chybí, pokud část nad ním existuje. `replace` vloží `value` na `path` a vyžaduje, aby cesta existovala. `multiply` vynásobí číslo na `path` hodnotou `by`                         |
| `path`      | ano                   | tečkovaná cesta | žádný     | Kde je v JSON receptu, například `cookingtime`, `result.count` nebo `ingredients.0.item`. Cesta s prázdnou částí se zaloguje a úprava se přeskočí                                                                                |
| `value`     | pro `set` a `replace` | libovolný JSON  | žádný     | Co tam vložit. Chybějící `value` se zaloguje a úprava se přeskočí                                                                                                                                                                |
| `by`        | pro `multiply`        | číslo           | žádný     | Násobitel. Chybějící nebo nečíselné `by` se zaloguje a úprava se přeskočí                                                                                                                                                        |
| `round`     | ne                    | text            | `nearest` | Pro `multiply` na celé číslo: `nearest`, `down` nebo `up`. Kladné číslo nikdy nezaokrouhlí na 0, stane se z něj 1. Číslo zapsané s desetinnou tečkou zůstane desetinné. Jakákoli jiná hodnota se zaloguje a použije se `nearest` |

Přepisovací skript běží jednou pro každý odpovídající recept, po seznamu `edit` a `template` souboru. Skript musí vyhodnotit na funkci, proto ho jako v příkladu obal do závorek. Funkce dostane JSON receptu jako text, nic jiného, a vrátí JSON text nebo objekt, který se stane receptem. Recept zůstane takový, jaký byl před skriptem, když funkce vrátí null nebo nic, vrátí cokoli, co není JSON objekt, vrátí recept, který se nedá načíst, nebo selže. Skript, který selže nebo běží déle než 50 ms, se znovu nevolá až do dalšího přenačtení, takže ostatní recepty souboru zůstanou, jak byly. Log každý případ zapíše jednou pro každý soubor a přenačtení: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, kde je `<why>` jedno z `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` nebo `returned a recipe that does not parse`. Soubor s `script` i `scriptFile` se zaloguje jako `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; jeho seznam `edit` a `template` platí dál.

Úprava, která nejde použít, protože cesta chybí u `replace` nebo `multiply` nebo číslo není číslo, nechá ten recept beze změny a log řekne který. Recept, jehož přepsaný tvar se nedá načíst, zůstane beze změny a log to řekne: `Left <recipe> alone, its rewritten form from <file> does not parse`. Úprava s `op` jiným než těmito třemi nebo bez `path` se zaloguje a přeskočí. Log to shrne: `Edited N recipe(s) and rewrote N recipe(s) from a template`. Soubor v `recipe_swaps`, který nemá ani `swaps`, `template`, `edit`, `remainder` ani `transfer`, se zaloguje jako soubor bez pole swaps. Nastavení `swaps` na `false` v konfiguraci `recipes` vypne přepisy spolu s výměnami. Recepty, které vytvoří skriptovací mód, se nepřepisují a log to řekne.

## Zámky receptů

*výroba, kořist a obchod*

`<namespace>/recipe_locks/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Drží recepty na výrobu zavřené, dokud hráč nezíská pokrok.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Klíč                        | Povinný | Hodnota                 | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------- | ------- | ----------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | ne      | `namespace:path`        | žádný    | Pokrok, který hráč potřebuje, aby tyto recepty fungovaly. Zámek potřebuje buď jej, nebo podmínku týmu či skóre (`team`, nebo `objective` se `scoreAtLeast`); jsou-li nastaveny obě, hráč potřebuje obě. Soubor bez jedné ani druhé se přeskočí a log to uvede                                                                                                                                      |
| `team`, `notTeam`           | ne      | text nebo seznam        | žádný    | Tým výsledkové tabule, ve kterém musí být hráč (jeden z nich, u seznamu), nebo ve kterém být nesmí. `anyTeam` (`true`) vyžaduje, aby byl hráč v nějakém týmu, a `tag` vyžaduje každou zadanou značku výsledkové tabule, nastavenou příkazem `/tag`, aby mohla etapa `RdplApi` zámek otevřít                                                                                                        |
| `scoreOf`                   | ne      | `player` nebo `team`    | `player` | Čí řádek čte `objective`: vlastní řádek hráče, nebo řádek týmu hráče, kam bodovací soubory zapisují součty týmů                                                                                                                                                                                                                                                                                    |
| `anyTeam`, `tag`            | ne      | logická hodnota, seznam | žádný    | Viz řádek `team`                                                                                                                                                                                                                                                                                                                                                                                   |
| `objective`, `scoreAtLeast` | ne      | text, celé číslo        | žádný    | Skóre hráče v cíli musí být alespoň tolik. Potřeba jsou obě                                                                                                                                                                                                                                                                                                                                        |
| `dietAtLeast`               | ne      | celé číslo, 1 nebo víc  | žádný    | Hráčova zapamatovaná jídla obsahují alespoň tolik různých jídel, nebo při `dietCount` `lifetime` každé jídlo, které hráč kdy snědl. Vyžaduje soubor Food variety, jinak se nikdy nesplní                                                                                                                                                                                                           |
| `dietCount`                 | ne      | `memory`, `lifetime`    | `memory` | Co `dietAtLeast` počítá: zapamatovaná jídla, nebo každé různé jídlo, které hráč kdy snědl                                                                                                                                                                                                                                                                                                          |
| `data`                      | ne      | objekt nebo seznam      | žádný    | Kontroly synchronizovaných dat, které musí hráč splnit, zapsané jako `data` u brány spawnu. Každá kontrola musí platit. Kterýkoli z `data`, `worn` a `gate` se také počítá jako postavení pro zámek bez `advancement`                                                                                                                                                                              |
| `worn`                      | ne      | název předmětu          | žádný    | Předmět, který hráč musí nosit v slotu brnění, nebo v slotu Curios, když je Curios nainstalován                                                                                                                                                                                                                                                                                                    |
| `gate`                      | ne      | id brány                | žádný    | [Brána](06-the-world-1.md#brány), kterou musí hráč mít odemčenou. Brána, kterou nic nedefinuje, se nikdy neotevře                                                                                                                                                                                                                                                                                  |
| `names`                     | ne      | seznam                  | žádný    | Názvy receptů, které se zadrží. Koncová `*` odpovídá všem názvům začínajícím tímto textem, například `thermalfoundation:*`. Samotná `*` odpovídá každému receptu                                                                                                                                                                                                                                   |
| `namespaces`                | ne      | seznam                  | žádný    | Všechny recepty těchto namespace                                                                                                                                                                                                                                                                                                                                                                   |
| `outputs`                   | ne      | seznam názvů předmětů   | žádný    | Všechny recepty, které vyrábějí některý z těchto předmětů. Název začínající `#` je tag předmětu a odpovídá každému receptu, jehož výsledek je v něm                                                                                                                                                                                                                                                |
| `inputs`                    | ne      | seznam názvů předmětů   | žádný    | Každý recept s ingrediencí, na kterou sedí jeden z těchto předmětů. Název začínající `#` je tag předmětu. `"@tab:building_blocks"` značí každý předmět v tom kreativním tabu. `*` odpovídá každému receptu                                                                                                                                                                                         |
| `groups`                    | ne      | seznam textů            | žádný    | Všechny recepty, jejichž řetězec `group` je některý z těchto                                                                                                                                                                                                                                                                                                                                       |
| `regex`                     | ne      | seznam textů            | žádný    | Regulární výraz Javy, který odpovídá libovolné části názvu receptu (hledá se, nejde o úplnou shodu; ukotvi ho `^` a `$`)                                                                                                                                                                                                                                                                           |
| `types`                     | ne      | seznam                  | žádný    | Id typů receptů, například `minecraft:smelting`, s koncovou `*` pro předponu, jako u [Odebrání receptů](#odebrání-receptů)                                                                                                                                                                                                                                                                         |
| `paths`                     | ne      | seznam cest             | žádný    | Pro typ receptu, jehož ingredience nebo výsledky leží pod neobvyklými klíči JSON, jako u [Odebrání receptů](#odebrání-receptů)                                                                                                                                                                                                                                                                     |
| `match`                     | ne      | `any` nebo `all`        | `any`    | `any`: recept je zamčen, když odpovídá kterémukoli uvedenému klíči. `all`: jen když odpovídá každému uvedenému klíči; v rámci jednoho klíče stačí kterákoli z jeho hodnot. Jakákoli jiná hodnota zaloguje jednu chybu a nevybere nic                                                                                                                                                               |
| `message`                   | ne      | text nebo `card:<id>`   | žádný    | Zobrazí se nad hotbarem hráči, jehož výrobu tento zámek zakazuje. `card:<id>` místo toho zobrazí tuto kartu. Nejvýš jednou za 2 sekundy na hráče a soubor. Zámek bez něj zakazuje tiše, jako dřív                                                                                                                                                                                                  |
| `tooltip`                   | ne      | text                    | žádný    | Řádek přidaný do tooltipu předmětu, který tento soubor vybere přes `outputs`, když hráč zámek nesplní. Zámky, které vybírají přes `names`, `namespaces`, `regex`, `types`, `inputs` nebo `groups`, tooltip nezobrazí, protože tooltip zná předmět, ne recept. Při `match` nastaveném na `all` ho nezobrazí ani zámek, který uvádí `outputs` spolu s jiným klíčem, i když je craft stále zablokován |

Hráč bez pokroku vidí u odpovídajícího receptu prázdný výsledný slot, a to na pracovním stole, v mřížce 2x2 v inventáři i tehdy, když mřížku vyplní kniha receptů; hráč, který pokrok má, vyrábí jako obvykle. Pece, kovadliny a automatické výrobníky se nezadržují. Více souborů se sčítá a recept, který odpovídá dvěma souborům, potřebuje oba pokroky. Soubor, který nevybere žádný recept, se přeskočí a log to uvede.

## Pravidla výroby

*výroba, kořist a obchod*

`<namespace>/craft_rules/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Mění, co pojmenované výrobní recepty vyrobí, co zanechají v mřížce a kdo je smí vyrobit, a to pro každého hráče zvlášť.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Pravidlo může spustit skript samo, a `when` může mít také jeden. Tady skript `when` dostane argument `rank` a skript výsledku nejdřív zahrne sdílený soubor:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Klíč              | Povinný | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------- | ------- | -------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | ne      | seznam řetězců                         | žádný   | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `recipes`         | ano     | objekt                                 | žádný   | Výrobní recepty, které pravidlo pokrývá, se stejnými klíči a `match` jako [Odebrání receptů](#odebrání-receptů). Soubor, který nevybere žádný recept, se přeskočí a log to uvede                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `when`            | ne      | objekt                                 | žádný   | Podmínky, které musí výrobce splnit, každý uvedený klíč: stejné podmínky hráče jako u [Zámků receptů](#zámky-receptů) (`tag`, `objective` se `scoreAtLeast`, `gate` a ostatní), plus `advancement` a `dimensions` (název jako `minecraft:the_nether`, nebo seznam, stačí kterákoli položka)                                                                                                                                                                                                                                                                                                                                                                            |
| `includeScripted` | ne      | boolean                                | `false` | `true`: tento soubor dosáhne i na recepty, které skripty přidají později. `false`: nechá je být                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `result`          | ne      | objekt                                 | žádný   | Změny výsledku: `count` (1 nebo víc, nikdy nad limit zásobníku), `copy` (seznam `damage`, `enchantments`, `name`, `nbt`) s `from` (ingredience, ze které se kopíruje: `armor`, `tool`, `weapon`, `book`, předmět, nebo značka předmětů s úvodním `#`, jako u `transfer` v [Výměna receptů](#výměna-receptů)) a `set` (NBT v textové podobě sloučené do výsledku)                                                                                                                                                                                                                                                                                                       |
| `remainders`      | ne      | objekt                                 | žádný   | Co ingredience zanechá v mřížce. Buď objekt, kde je každý klíč název předmětu nebo `#` tag předmětu a každá hodnota předmět, který po ní zůstane, nebo seznam položek s `ingredient`, položkou `returns` a volitelně `slot`, `mode`, `amount`, `damage` a `nbt`, jak popisuje tabulka za pravidly. `slot` je index mřížky od 0, řádek po řádku, vlastní index slotu craftingového inventáře: 0 až 8 u craftingového stolu a 0 až 3 v mřížce 2x2 inventáře, takže slot 5 tam neexistuje. Položka se pak týká jen toho slotu. Bez `slot` se týká každého slotu. Slot mimo mřížku, ve které se craftí, zaloguje jeden řádek s pravidlem a slotem a ta položka se ignoruje |
| `ingredients`     | ne      | seznam objektů                         | žádný   | Co musí mřížka obsahovat, aby recept sedl. Každá položka potřebuje alespoň jeden odpovídající svazek a všechny musí platit. Jinak recept neodpovídá nikomu, ani automatizaci, a nezobrazí se žádný text `deny`. Klíče položek jsou v tabulce za pravidly                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hideInViewer`    | ne      | logická hodnota                        | `false` | `true`: recepty, které tento soubor pokrývá, se v JEI skryjí hráči, jehož `when` neplatí, a vrátí se, jakmile je splněn. `false`: zůstanou vypsané. Klíč `script` v `when` nejde posoudit před craftem, takže nic neskrývá                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hide`            | ne      | logická hodnota                        | `false` | `true`: totéž, a předměty, které ty recepty vyrábějí, se skryjí také, v JEI i v kreativních tabech. `false`: předměty zůstanou vypsané                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `tooltip`         | ne      | text                                   | žádný   | Řádek přidaný k popisku předmětu, který tento soubor vybírá přes `outputs`, dokud je hráč mimo `dimensions` nebo nesplňuje tým či skóre, které klient zná. Ostatní klíče `when` žádný řádek neukazují                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `deny`            | ne      | text                                   | žádný   | Zobrazí se nad hotbarem hráči, jehož `when` neplatí, nejvýš jednou za 2 sekundy na hráče a soubor. `card:<id>` místo toho zobrazí tuto kartu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `script`          | ne      | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Běží a vrací se stejně jako `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `args`            | ne      | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `include`         | ne      | `scripts/<name>.js` nebo seznam těchto | žádný   | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `scriptFile`      | ne      | `scripts/<name>.js`                    | žádný   | Skript spuštěný pro hráče, který splňuje `when`. Vidí `rdpl`, `player`, `result` (kopii výsledného zásobníku) a `inputs` (zásobníky z mřížky, pole kopií). Vrátí-li zásobník předmětu, stane se výsledkem; vrátí-li `"cancel"`, výsledný slot zůstane prázdný; cokoli jiného ponechá výsledek a zapíše chybu do logu                                                                                                                                                                                                                                                                                                                                                   |

Pravidlo může držet skript samo, vedle `recipes`, bez jiného klíče. `when` bere stejné klíče skriptu a pravidlo výroby, jehož skript vrátí `"cancel"`, výrobu odmítne. Celá smlouva skriptu je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

Hráč, který nesplňuje `when`, vidí u odpovídajícího receptu prázdný výsledný slot, na pracovním stole, v mřížce 2x2 v inventáři a tehdy, když knížka receptů vyplní mřížku, a zobrazí se `deny`; hráč, který podmínku splňuje, vyrábí jako obvykle. Běžné kliknutí a shift-klik dají stejný výsledek a vanilla klient to vidí z aktualizace slotu. Recept, který žádné pravidlo nevybere, se nechá být. `result` funguje jen u obyčejného tvarovaného nebo netvarovaného výrobního receptu; u jakéhokoli jiného receptu log jeho jméno uvede a výsledek se nechá být, zatímco `when`, `deny`, `remainders` a skript platí dál. Vybírá-li více pravidel stejný recept, použijí se v pořadí souborů a první, jehož `when` neplatí, kontrolu ukončí. Výroba v cizí mřížce jiného modu, v JEI a automatizace dostanou změněný výsledek a zbytky, ale žádné `when`, `deny` ani skript. Modifikovaný stůl, který nepoužívá vanilla aktualizaci mřížky, také přeskočí `when`, `deny` a skript, takže recept vyrobí kdokoli. Pravidla se načítají při každém načtení dat serveru, při startu, při `/reload` a při `/rdplserver reload`, a `config` `recipes.swaps` nastavené na `false` složku vypne. Log to shrne: `Gave N crafting recipe(s) a craft rule`.

Každá položka seznamu `remainders` přijímá tyto klíče.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Klíč         | Povinný          | Hodnota                                           | Výchozí | Co dělá                                                                                                                                                                                                                                                         |
| ------------ | ---------------- | ------------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | ano              | název předmětu nebo `#` tag předmětu              | žádný   | Ingredience, na kterou se položka vztahuje                                                                                                                                                                                                                      |
| `returns`    | v režimu `fixed` | název předmětu, `self` nebo `none`                | žádný   | Co zůstane v mřížce: předmět, `self` pro znovupoužití ingredience, nebo `none` pro nic                                                                                                                                                                          |
| `slot`       | ne               | int, 0 nebo více                                  | žádný   | Slot mřížky, jako v řádku `remainders` v tabulce pravidel. Bez něj každý slot                                                                                                                                                                                   |
| `mode`       | ne               | `fixed`, `reuse`, `damage`, `none` nebo `destroy` | `fixed` | `fixed` nechá `returns` tak, jak je. `reuse` vrátí ingredienci zpět. `damage` ji vrátí zpět s odečtenou `damage` z její výdrže, a předmět se za posledním použitím rozbije. `none` a `destroy` nenechají nic. Neznámý režim zaloguje chybu a platí jako `fixed` |
| `amount`     | ne               | int, 1 nebo více                                  | `1`     | Kolik zůstane                                                                                                                                                                                                                                                   |
| `damage`     | ne               | int, 0 nebo více                                  | `1`     | Kolik výdrže každý craft spotřebuje, pro režim `damage`                                                                                                                                                                                                         |
| `nbt`        | ne               | SNBT text                                         | žádný   | Sloučí se do toho, co zůstane                                                                                                                                                                                                                                   |

Každá položka `ingredients` přijímá tyto klíče.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Klíč         | Povinný | Hodnota                                   | Výchozí  | Co dělá                                                                   |
| ------------ | ------- | ----------------------------------------- | -------- | ------------------------------------------------------------------------- |
| `ingredient` | ano     | název předmětu, `#` tag předmětu nebo `*` | žádný    | Předmět, který musí slot mřížky držet, `*` pro jakýkoli předmět           |
| `slot`       | ne      | int, 0 nebo více                          | žádný    | Slot mřížky, jako v `remainders`                                          |
| `damaged`    | ne      | boolean                                   | `false`  | `true`: počítá se jen poškozený předmět                                   |
| `tag`        | ne      | SNBT text                                 | žádný    | NBT, které předmět musí držet                                             |
| `contains`   | ne      | název tekutiny                            | žádný    | Tekutina, kterou předmět musí držet                                       |
| `count`      | ne      | int, 0 nebo více                          | `0`      | Nejmenší velikost svazku, která se počítá                                 |
| `consume`    | ne      | int, 1 nebo více                          | `1`      | Kolik se craftem spotřebuje                                               |
| `nbtMatch`   | ne      | `subset` nebo `exact`                     | `subset` | Jak se `tag` porovnává s NBT předmětu, jako podmnožina, nebo přesná shoda |

## Generátory

*výroba, kořist a obchod*

`<namespace>/for_each/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Generátor zapisuje soubory balíčku podle šablony, jednou pro každý předmět, blok, entitu, hodnotu nebo recept, který vybere, takže rodina ingotů potřebuje jeden soubor místo tuctu. První příklad vyrobí prachový předmět, jeho recept a jeho model pro dva ingoty. Druhý vyrobí recept z každého receptu, který výběr najde.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

Generátor může stavět své soubory skriptem místo šablony. Skript běží pro každou shodu a čte ji jako `match` s klíči, které používají zástupné znaky, takže `{ingot.name}` je `match.name`. Vrátí cesty a jejich JSON a `args` a `include` fungují jako v každé definici. Generátor jen se skriptem, bez výběru `#` a bez `recipes`, zapisuje jen složky assetů a `files` lze vynechat:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Klíč                                     | Povinný         | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                                                               |
| ---------------------------------------- | --------------- | -------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | ne              | seznam řetězců                         | žádný   | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                                   |
| `for_each`                               | ano             | objekt                                 | žádný   | Co se prochází: právě jedno z `items`, `blocks`, `entities`, `values` nebo `recipes`, a `as`, předpona zástupných symbolů                                                                                                                                             |
| `for_each.items`, `.blocks`, `.entities` | ne              | seznam textů                           | žádný   | Id, která se vyberou. Každá položka je id, regulární výraz, `namespace:*` nebo u `items` jen `#namespace:tag` pro tag předmětu. Položka `#` pod `blocks` nebo `entities` zaloguje chybu a přeskočí se                                                                 |
| `for_each.values`                        | ne              | seznam objektů                         | žádný   | Jedna shoda na objekt. `{as.<key>}` čte ten klíč objektu, u vnořených klíčů s tečkami                                                                                                                                                                                 |
| `for_each.recipes`                       | ne              | výběr receptů                          | žádný   | Vybírá recepty se stejnými klíči jako [odebrání receptů](#odebrání-receptů) a [zámky receptů](#zámky-receptů). Výběr nikdy nevybere recept, který vyrobil generátor                                                                                                   |
| `for_each.as`                            | ano             | text                                   | žádný   | Předpona zástupných symbolů, `ingot` v `{ingot.id}`                                                                                                                                                                                                                   |
| `files`                                  | ne, se skriptem | objekt                                 | žádný   | Každý klíč je celá cesta v packu a každá hodnota je šablona JSON, která se tam zapíše. Klíč začínající `data/` jsou serverová data, `data/<namespace>/<folder>/<name>.json`; klíč začínající `assets/` jsou klientská data, `assets/<namespace>/<folder>/<name>.json` |
| `script`                                 | ne              | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Vrací objekt cesta výstupu k JSON, jak je v příkladu výše                                                                                                                                                       |
| `args`                                   | ne              | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                                                             |
| `include`                                | ne              | `scripts/<name>.js` nebo seznam těchto | žádný   | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                                                |
| `scriptFile`                             | ne              | cesta                                  | žádný   | Soubor skriptu, spuštěný stejně jako `script`, místo něj, nikdy obojí. Vrací objekt cesta výstupu k JSON, jak je v příkladu výše                                                                                                                                      |

Zástupné symboly se doplňují v každé textové hodnotě i v každém klíči objektu, takže fungují v cestách souborů i v názvech uvnitř šablony.

| Zástupný symbol                                                | Platí pro               | Co obsahuje                                                                                                                         |
| -------------------------------------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | předměty, bloky, entity | Celé id, `minecraft:iron_ingot`                                                                                                     |
| `{as.namespace}`, `{as.path}`                                  | předměty, bloky, entity | Dvě poloviny id                                                                                                                     |
| `{as.name}`                                                    | předměty, bloky, entity | Část id s názvem                                                                                                                    |
| `{as.<key>}`                                                   | values                  | Ten klíč objektu, u vnořených klíčů s tečkami                                                                                       |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recepty                 | Název receptu, jeho id, dvě poloviny id a jeho skupina. Tady `r` znamená tvé `as`                                                   |
| `{r.result.id}`, `{r.result.count}`                            | recepty                 | Výsledek receptu                                                                                                                    |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recepty                 | První ingredience a ingredience číslo `N`. Ingredience se píše jako `namespace:item`, nebo `#namespace:tag` pro tagovou ingredienci |

Neznámý zástupný symbol přeskočí danou shodu s chybou v logu, která ho jmenuje; ostatní shody se zapíší. Recept, jehož ingredience je množina nesouvisejících předmětů, to pole vynechá, takže šablona, která ho použije, přeskočí ten recept.

Generátory běží ve čtyřech průchodech, v tomto pořadí:

| Průchod  | Kdy běží                                                                 | Co spouští                                                                                                                                                     |
| -------- | ------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Když se mod konstruuje                                                   | Generátory, které vybírají podle id, regulárního výrazu nebo `values`. Je to jediný průchod, který smí zapisovat definice `items/`, `blocks/` nebo `entities/` |
| tags     | Při každém načtení dat, když se načítají recepty, před průchodem receptů | Generátory s jakýmkoli selektorem `#`. Vidí tagy předmětů z daného načtení, včetně souborů `tags/` balíčku                                                     |
| recipes  | Při každém načtení dat, když se načítají recepty, po průchodu tagů       | Generátory s `for_each.recipes`                                                                                                                                |
| assets   | Když se načítají zdroje, jen na klientovi                                | Generátory, jejichž soubory jsou všechny modely, textury, blockstate, lang nebo zvuky. Běží znovu při každém načtení na klientovi                              |

Generátor tags nebo recipes, který zapisuje `items/`, `blocks/` nebo `entities/`, se odmítne celý: log jmenuje soubor a říká, že definice předmětů existují jen před registračními událostmi. Registry generátor je jediný, který může vytvořit nový předmět, blok nebo entitu. Na 1.20.1 regulární výraz nebo `namespace:*` v registry generátoru vidí jen vanilla id, protože průchod registry běží, když se mod konstruuje, dřív než ostatní módy zaregistrují svá; jmenuj proto id jiného módu ve výčtu. Generátor jen s assety vidí id všech módů.

Každý typ receptu je na této verzi JSON, takže generátor může zapsat recept libovolného typu, který hra zná, včetně typu jiného módu. Typ, který nic nezaregistrovalo, selže, když hra recept načte, a hra to zaloguje jako každý jiný recept, který se nedá načíst.

Recepty průchodů tagů a receptů jsou ve stejném načtení dat, které je vytvoří, takže je odebrání, výměny a zámky receptů vidí jako běžné recepty balíčku. Ostatní soubory, které tyto dva průchody zapisují, například model nebo tabulku kořisti, se projeví až při dalším načtení. Vygenerované soubory se chovají jako běžné soubory balíčku pro odebrání, výměny, zámky a ostatní. Soubor, který balíček dodává ručně pod stejnou cestou, vyhrává a log to uvede. `/rdplserver dump generated` zapíše každý vygenerovaný soubor do `rdpl_generated/` ve složce serveru, což je nejrychlejší způsob, jak šablonu zkontrolovat.

Cesta skriptu, kterou průchod nemůže zapsat, protože není pod `data/<namespace>/<folder>/<name>.json` nebo `assets/<namespace>/<folder>/<name>.json`, nebo protože její složka se v tomto průchodu nečte, se zaloguje a přeskočí se jen ta cesta; ostatní cesty se zapíší.

`/rdplserver reload` spustí generátory znovu hned po průchodu balíčků a stejně tak `/reload`; načtení na klientovi spustí znovu průchod assetů. Změna výstupu v `items/`, `blocks/` nebo `entities/` vyžaduje restart a řádek `Generators reload: <n> file(s) differ from startup, restart needed` říká, kolik souborů se liší; pokud se žádný z nich nezměnil, řádek zní `Generators reload: <n> file(s) differ from startup`. Dva další řádky v `logs/rdpl.log` ukazují, co běželo: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` a `Generators <file id>: for_each.recipes matched <n>`.

## Popisky předmětů

*předměty, bloky a kouzla*

`<namespace>/tooltips/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Každý řádek je klíč jazyka, pokud jej načtené jazykové soubory obsahují, jinak prostý text. Řádky předmětu se přidají na konec šedě; řádky kouzla stojí hned pod jeho názvem na kouzelné knize i na kouzelném předmětu. `content.tooltips` v konfiguraci složku vypne.

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Klíč           | Povinný | Hodnota        | Výchozí | Co dělá                          |
| -------------- | ------- | -------------- | ------- | -------------------------------- |
| `items`        | ne      | seznam objektů | žádný   | Řádky přidané předmětům a blokům |
| `enchantments` | ne      | seznam objektů | žádný   | Řádky přidané pod název kouzla   |

Záznam v `items` nebo `enchantments` přijímá tyto klíče.

| Klíč          | Povinný                       | Hodnota                | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------- | ----------------------------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | ano, pokud `food` není `true` | název předmětu         | žádný   | Předmět, nebo předmět bloku. `#name` odpovídá každému předmětu v tom tagu předmětů a `*` každému předmětu. Bere ho jen záznam `items` a přesnější záznam nikdy neskryje obecnější: každý odpovídající záznam přidá své řádky                                                                                                                                                                                                                                                                                                                                                                                             |
| `food`        | ne                            | logická hodnota        | `false` | Jen záznam `items`. `true`: záznam odpovídá jen jídlu a `item` se může vynechat, aby odpovídal každému jídlu. `false`: samotný `item` vybere předměty                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `potion`      | ne                            | název typu lektvaru    | žádný   | Jen záznam `items`: řádky se ukážou jen na stacku tohoto typu lektvaru, například `minecraft:strong_healing` nebo `minecraft:water`, takže jedna lahvička, vrhací nebo přetrvávající lektvar může nést řádky podle typu. Když chybí, záznam odpovídá tomu, co odpovídá `item`. Název, který není typem lektvaru, záznam přeskočí a zapíše to do logu                                                                                                                                                                                                                                                                     |
| `enchantment` | ano                           | název kouzla           | žádný   | Kouzlo, které řádky dostane                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `lines`       | ano                           | seznam textů           | žádný   | Klíče jazyka nebo prostý text, v tomto pořadí. Záznam `items` s `clear` nebo `regex` ho může vynechat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `shift`       | ne                            | logická hodnota        | `false` | `true`: řádky se ukážou jen dokud hráč drží Shift, takže předmět může nést krátkou nápovědu a zbytek na požádání. `false`: vždy se ukazují                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `position`    | ne                            | celé číslo, 0 nebo víc | žádný   | Kam řádky půjdou. `0` je dá přímo pod název předmětu, nebo přímo pod název kouzla u záznamu kouzla; `1` o řádek níž. Číslo za koncem popisku je přidá na konec. Když chybí, řádky předmětu jdou na konec a řádky kouzla hned za název. Záporné číslo se zapíše do logu a záznam se přeskočí                                                                                                                                                                                                                                                                                                                              |
| `replace`     | ne                            | logická hodnota        | `false` | `true`: první řádek záznamu nahradí řádek, který už je na `position`, a další řádky se přidají za něj. `false`: řádky se přidají bez odebrání čehokoli. Potřebuje `position`: bez něj to log řekne a řádky se přidají na konec. Když je `position` za koncem popisku, nic se nenahradí                                                                                                                                                                                                                                                                                                                                   |
| `when`        | ne                            | objekt                 | žádný   | Ukáže řádky jen dokud platí kontroly. `tag` a `noTag`: tagy fází, jako v [Zámky receptů](#zámky-receptů). `data`: jedna kontrola nebo seznam, jako v [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data). `worn`: název předmětu, který hráč nosí v slotu brnění nebo, s Curios, ve slotu Curios. `holds`: předmět v jedné z rukou, název předmětu samotný nebo s textem NBT v `{...}`. `advancement`: id postupu, který hráč dokončil. Také `biomes`, `dimension`, klíče hodin, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` a `dietAtLeast`. Každý uvedený klíč musí platit |
| `clear`       | ne                            | logická hodnota        | `false` | Jen záznam `items`. `true`: nejdřív se zahodí každý řádek popisku kromě názvu předmětu, potom se přidají řádky záznamu jako obvykle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `regex`       | ne                            | text                   | žádný   | Jen záznam `items`. Regulární výraz (syntaxe Javy). Zahodí se každý řádek, ve kterém najde shodu, nikdy název předmětu. S `replace` na `true` nahradí řádky záznamu první shodující se řádek, a když se nic neshoduje, nic se nepřidá. S `regex` není potřeba `position`. Neplatný vzor se zapíše do logu se souborem, předmětem a vzorem a klíč se ignoruje                                                                                                                                                                                                                                                             |

**Podmínky, které klient nemůže ověřit.** `when`, které drží `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` s `scoreAtLeast`, `luckAtLeast` nebo `luckAtMost`, se na klientovi neověří, takže se ten záznam přeskočí s chybou.

**Odebírání a shoda.** Záznam `lines` může v záznamu `items` s `clear` nebo `regex` chybět. Stávající řádky se porovnávají bez barevných kódů, takže `regex` vidí `Attack Damage`, nikdy `+7 Attack Damage` v barvě, a vzor může sedět kdekoli v řádku. Seznam drží všechny řádky, včetně řádků atributů a kouzel. Záznam s `clear` nebo `regex` běží po každém jiném handleru na klientu se stejnou nebo vyšší prioritou, takže odebere i řádky, které jiné módy přidají stejným způsobem, a vlastní řádky balíčku: řádky váhy, stravy, zámku, afixu a patic a řádky ostatních záznamů pro tentýž předmět. Vlastní řádky záznamu se přidají až po odebrání. Ostatní záznamy si drží místo jako dřív. Mod, který přidá své řádky s nejnižší prioritou, může běžet až potom a jeho řádky zůstanou. `clear` a `regex` fungují jen na klientu, který má balíček, a ne se zapnutým `vanillaClients`.

Řádek může ukázat synchronizovanou hodnotu pomocí `{data:name|fallback}`. Klient čte synchronizované hodnoty, které mu server poslal, takže klient bez módu nebo server se zapnutým `vanillaClients` nikdy neukáže záznam s `when` a v řádku ukáže záložní text.

**Hodnoty z předmětu.** Řádek může ukázat hodnotu uloženou v prohlíženém předmětu. `{nbt:path}` se nahradí hodnotou nalezenou na dané cestě v tagu předmětu a `{item:path}` dělá totéž. Cesta se zapisuje jako názvy oddělené tečkami a část, která je celé číslo, vybere to místo v seznamu, počítané od 0. Funguje to v klíčích lokalizace i v prostém textu.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Číslo se ukáže jako celé číslo, když nemá desetinnou část, a textová hodnota se ukáže bez barevných kódů. Něco, co tam není, místo za koncem seznamu, nebo část, která drží víc hodnot místo jednoho čísla nebo textu, se nezobrazí. `{nbt:}` bez cesty a otevřené `{nbt:`, které se nikdy neuzavře `}`, zůstanou v řádku tak, jak jsou napsány, a prázdný se zapíše do logu.

## Podmíněné jazykové soubory

*jazykové soubory závislé na podmínce*

`<namespace>/langgates/<name>/*.json`

Podmínková složka je složka s jazykovými záznamy, které balíček načte jen tehdy, když platí její podmínky, například když je zapnutá volba balíčku. Název složky si zvolíš sám. `gate.json` vypisuje podmínky a každý soubor `<code>.json` vedle něj, pojmenovaný jako soubor v `lang/`, například `en_us.json`, obsahuje jen záznamy, které podmínková složka mění.

`assets/mypack/langgates/stupid_names/gate.json` zapíná složku pomocí volby balíčku.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` obsahuje záznamy, které mění.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Klíč       | Povinný | Hodnota      | Výchozí         | Co dělá                                                                                                                                   |
| ---------- | ------- | ------------ | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam textů | vždy se použije | Co přijímá `requires` u každé definice: id módů, namespace balíčků, volby `config:` a cesty `file:`. Složka platí, jen když platí všechny |

Záznamy podmínkové složky nahradí stejný klíč v jazykovém souboru a přidají klíče, které mu chybí, i takový, který nemá žádný jazykový soubor. Dokud žádná složka neplatí, použije se jazykový soubor tak, jak je.

Podmínkové složky se čtou při každém načtení jazyka, takže F3+T projeví úpravu souborů. Přepnutí volby `config:`, kterou složka používá, znovu načte jazyky po stisknutí Hotovo v Pack Options, bez restartu.

Více složek se sčítá. Platí v pořadí balíčků, od nejnižšího, a uvnitř balíčku podle názvu složky bez ohledu na velikost písmen; vyhrává ta, která klíč nastaví jako poslední. U jedné složky musí platit všechny její `requires`, takže dvě složky s různými podmínkami fungují jako „nebo“. Složka se uplatní nad jazykovým souborem bez ohledu na to, který balíček drží jedno či druhé, ale soubor `lang/` v balíčku ve vrstvě, která přepisuje ([Balíčky zdrojů: který vyhraje](01-getting-started.md#balíčky-zdrojů-který-vyhraje)), stále přebije složku v balíčku, který v ní není.

Složka pro klíče vanilly nebo cizího módu leží pod jeho namespace, `assets/minecraft/langgates/<name>/`, a skládá se nad vlastní jar módu. Pro složku, která má platit jen při nainstalovaném módu, použij položku `file:` nebo namespace balíčku: id módu v `requires`, který není nainstalovaný, hru zastaví a vypíše módy, které balíčky potřebují. Balíček psaný pro 1.12.2 dává soubory `<code>.lang` do stejných složek ([Balíčky psané pro 1.12.2](02-how-packs-work.md#balíčky-psané-pro-1122)).

## Lektvary, typy lektvarů a vaření

*výroba, kořist a obchod*

`<namespace>/potions/*.json`

Cesta k souboru je registrační název efektu, takže `mypack/potions/ruby_sight.json` zaregistruje `mypack:ruby_sight`, který pak pojmenuje typ lektvaru.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| Klíč            | Povinné | Hodnota             | Výchozí                                        | Co dělá                                                                                                            |
| --------------- | ------- | ------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `name`          | ne      | překladový klíč     | `effect.<namespace>.<name>`                    | Co vidí hráč                                                                                                       |
| `color`         | ne      | hexadecimální barva | `FFFFFF`                                       | Barva částic                                                                                                       |
| `badEffect`     | ne      | boolean             | `false`                                        | `true`: počítá se jako škodlivý, takže ho fermentované pavoučí oko obrátí. `false`: nepočítá se                    |
| `beneficial`    | ne      | boolean             | `false`                                        | `true`: zobrazí se jako dobrý efekt. `false`: nezobrazí se jako dobrý                                              |
| `instant`       | ne      | boolean             | `false`                                        | `true`: uplatní se jednou místo postupně. `false`: uplatní se postupně v čase                                      |
| `effectiveness` | ne      | desetinné číslo     | `0.5`                                          | Přijímá se, aby se načetl soubor z 1.12.2, a na žádné verzi nic nedělá: ani vanilla 1.12.2 ho nikdy nečte          |
| `attributes`    | ne      | seznam objektů      | žádný                                          | `attribute` (id ve hře, například `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`) |
| `icon`          | ne      | objekt              | žádný                                          | `x` a `y`, sloupec a řádek ikony na stavovém listu z 1.12.2, každé `0`, pokud chybí. Čte se jen bez `iconTexture`  |
| `iconTexture`   | ne      | cesta k textuře     | ikona RDPL, nebo žádná, je-li nastaveno `icon` | Obrázek, který balíček dodává, například `mypack:textures/effect/rage.png`, vykreslený celý jako ikona             |
| `noAI`          | ne      | logická hodnota     | `false`                                        | `true`: mob s efektem má vypnutou AI, dokud efekt neskončí                                                         |

Ikona efektu je textura `assets/<namespace>/textures/mob_effect/<name>.png`, 18 na 18 jako ta herní, a balíček, který ji dodá tam, vždy vyhraje. Jinak `iconTexture` uvádí obrázek, který balíček dodává a který se tam zkopíruje celý; samotné `icon` vybere ikonu vanilla efektu podle jejího místa na stavovém listu z 1.12.2, `x` napříč a `y` dolů od 0, například `{ "x": 2, "y": 1 }` pro zvýšený skok; a efekt, který neuvádí ani jedno, zobrazí ikonu RDPL.

### Chování lektvarů

*lektvary*

| Nastavení                         | Typ                        | Výchozí | Co dělá                                                                                                                                         |
| --------------------------------- | -------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | desetinné číslo, 0 až 16   | `1.0`   | Násobič rychlosti těžby za úroveň; `0` zastaví těžbu                                                                                            |
| `jump`                            | desetinné číslo, 0 až 16   | `1.0`   | Násobič síly skoku za úroveň; `0` zastaví skákání                                                                                               |
| `blocksSprint`                    | boolean                    | `false` | `true`: hráč s efektem nemůže sprintovat                                                                                                        |
| `noAI`                            | logická hodnota            | `false` | `true`: mob s efektem stojí na místě s vypnutou AI                                                                                              |
| `tickDamage`                      | objekt                     | žádný   | Ubírá entitě zdraví v pevném tempu, dokud efekt trvá, s `amount` (`1.0`), `every` (`20` ticků) a `damageType` (`magic`), stejně jako klíči níže |
| `tickDamage.perAmplifier`         | desetinné číslo, 0 až 1000 | `0.0`   | Poškození přidané za každou úroveň nad I                                                                                                        |
| `tickDamage.halvesPerAmplifier`   | boolean                    | `false` | `true`: každá úroveň nad I půlí `every`; na 0 zasáhne každý tick                                                                                |
| `tickDamage.fireImmuneMultiplier` | desetinné číslo, 0 až 100  | `1.0`   | Násobič poškození na entity, kterým oheň neublíží                                                                                               |
| `tickDamage.ignoresHurtTime`      | boolean                    | `false` | `true`: každý zásah dopadne celý, i hned po jiném                                                                                               |

### Typy lektvarů

*lektvary, typy lektvarů a vaření*

`<namespace>/potion_types/*.json`

Cesta k souboru je registrační název typu lektvaru, který pak pojmenuje předmět `potion_bottle` v `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Klíč       | Povinné | Hodnota        | Výchozí           | Co dělá                                                                                                                                                                                                                                                                                                            |
| ---------- | ------- | -------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `baseName` | ne      | řetězec        | namespace a název | Pojmenuje lektvar: klíč lang `item.minecraft.potion.effect.<baseName>`, přičemž pro ostatní formy se místo `potion` použije `splash_potion`, `lingering_potion` nebo `tipped_arrow`. `potion_bottle`, který ho obsahuje, ukazuje stejný název a klíče `potion.effect.<baseName>` z balíčku pro 1.12.2 se převádějí |
| `effects`  | ano     | seznam objektů |                   | Viz níže                                                                                                                                                                                                                                                                                                           |

Každý efekt přijímá `potion` (povinné), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) a `showParticles` (`true`).

### Vaření lektvarů

*lektvary, typy lektvarů a vaření*

`<namespace>/brewing/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Každá položka je buď `input`, `ingredient` a `output`, což uvaří jeden předmět na druhý, nebo `from`, `ingredient` a `to`, což změní jeden typ lektvaru na jiný. `ingredient` je povinný v obou případech a položka přijímá i `requires`, takže lze přeskočit jeden recept, aniž by se přeskočil soubor. `remove` (výchozí `false`) vezme popsaný recept pryč místo přidání, včetně receptů, které dodává sama hra.

## Enchanty

*výroba, kořist a obchod*

`<namespace>/enchantments/*.json`

Cesta souboru je registrační název enchantu, takže `mypack/enchantments/venom_edge.json` zaregistruje `mypack:venom_edge`. Vztahuje se na předměty své `category` a na každý předmět uvedený v `items`; nabízí ho kouzelnický stůl, nese ho kořist a vesničané s ním obchodují jako s kterýmkoli jiným. Soubor s [vázáním k duši](#předměty-vázané-k-duši) může značkou udělat i samotný enchant: stack s ním zůstane hráči i po smrti.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| Klíč           | Povinný | Hodnota                                                                                                                             | Výchozí                                     | Co dělá                                                                                                                      |
| -------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `name`         | ne      | překladový klíč                                                                                                                     | `enchantment.<namespace>.<name>`            | Co vidí hráč                                                                                                                 |
| `maxLevel`     | ne      | celé číslo od 1 do 255                                                                                                              | `1`                                         | Nejvyšší úroveň. Hodnota mimo rozsah se ořízne a zapíše se chybový řádek                                                     |
| `rarity`       | ne      | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                    | Jak často ho vybírá kouzelnický stůl a kořist: váha 10, 5, 2 nebo 1                                                          |
| `slots`        | ne      | seznam z `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                     | `["mainhand"]`                              | Kde musí být předmět držen nebo nošen, aby enchant platil                                                                    |
| `category`     | ne      | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | žádná                                       | Druhy předmětů, které ho přijímají. `weapon` jsou meče a `digger` sekery, krumpáče a lopaty                                  |
| `items`        | ne      | seznam id předmětů                                                                                                                  | žádný                                       | Další předměty, které ho přijímají, nebo jediné, když chybí `category`                                                       |
| `treasure`     | ne      | boolean                                                                                                                             | `false`                                     | `true`: nalezne se jen v kořisti nebo v obchodech, kouzelnický stůl ho nenabízí. `false`: kouzelnický stůl ho nabídnout může |
| `minCost`      | ne      | objekt s `base` a `perLevel`                                                                                                        | `11` a `10`                                 | Kouzelná síla, kterou úroveň potřebuje                                                                                       |
| `maxCost`      | ne      | objekt s `base` a `perLevel`                                                                                                        | `base` z `minCost` plus 5 a jeho `perLevel` | Nejvyšší kouzelná síla, při které se úroveň ještě objeví                                                                     |
| `incompatible` | ne      | seznam id enchantů                                                                                                                  | žádný                                       | Enchanty, které odmítnou sdílet předmět s tímto, u kouzelného stolu, kovadliny a `/enchant`. Stačí uvést na jedné straně     |
| `effects`      | ne      | seznam objektů                                                                                                                      | žádný                                       | Co enchant dělá, viz níže                                                                                                    |
| `requires`     | ne      | seznam id modů                                                                                                                      | žádný                                       | Přeskočí soubor, když některý z modů chybí                                                                                   |

Soubor bez `category` i `items` se přeskočí s chybovým řádkem v logu, stejně jako soubor bez použitelného slotu. Id v `items`, které žádný nainstalovaný mod neposkytuje, nevadí. Ceny se řídí vzorcem `base + perLevel * (level - 1)`.

Každý záznam v `effects` má `type`:

| Typ            | Klíče                                   | Co dělá                                                                                                                                                                                                                              |
| -------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `protection`   | `from`, `amount`                        | Počítá se jako body ochrany na nošené zbroji, stejně jako ochranné enchanty vanilly. `from` uvádí `all`, `fire`, `fall`, `explosion` a `projectile` (bez něj platí `all`, které nepokrývá poškození ignorující ochranu)              |
| `damage`       | `mob`, `amount`                         | Bonusové poškození zbraní proti mobům `any` (výchozí), `undead`, `arthropod` nebo `illager`                                                                                                                                          |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Uděluje efekt lektvaru. `on` je `attack` (efekt dostane zasažený mob, výchozí) nebo `hurt` (efekt dostane útočník, když je nositel zasažen). `potion` je povinný, `duration` je v tikách (`100`) a `amplifier` jde od 0 do 255 (`0`) |

`amount` a `duration` používají stejnou dvojici `base` a `perLevel` jako ceny a `protection` obě hodnoty zaokrouhlí dolů na celé body. Efekt `protection` na slotu, který není zbroj, a `apply_effect` s neznámým lektvarem se přeskočí s chybovým řádkem.

Registr enchantů se ukládá spolu se světem, stejně jako vlastní lektvary. Odebrání packu pošle server přes výzvu Forge k chybějícím položkám, která žádá o potvrzení a nejdřív zálohuje svět; dedikovaný server na ni čeká, pokud se nespustí s `-Dfml.queryResult=confirm`. Id zůstane rezervované, takže ho nepřevezme jiný enchant, předměty ho drží ve svém tagu jako textové id, vanilla ho ignoruje, dokud pack chybí, a po vrácení packu je zpět.

## Práce s kovadlinou

*výroba, kořist a obchod*

`<namespace>/anvils/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Každý soubor je jedna práce.

Vlož pojmenovaný předmět do levého pole kovadliny a jeho předmět `with` do pravého a kovadlina nabídne levý předmět zpět s uvedenými kouzly, nebo jeho `result`, za uvedený počet úrovní; z každého se spotřebuje jeden kus, pokud počet nežádá víc, a zbytek stacku zůstane v kovadlině. Vyjmutí může také udělit advancement a předmět lze do jeho získání zablokovat před použitím: meč, kterým lze máchnout, až když je opracován.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| Klíč                                                                        | Povinné | Hodnota                                                   | Výchozí      | Co dělá                                                                                                                                                                                                                                                                                        |
| --------------------------------------------------------------------------- | ------- | --------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | ano     | název předmětu, jejich seznam, nebo `{ "item", "count" }` |              | Co vchází do levého pole, libovolný předmět ze seznamu, a kolik kusů jedna zakázka vezme, ve výchozím stavu jeden; zbytek stacku zůstane pro další. `{ "item": "minecraft:coal", "count": 8 }` s diamantovým `result` je osm uhlí za jeden diamant                                             |
| `with`                                                                      | ano     | název předmětu, jejich seznam, nebo `{ "item", "count" }` |              | Co vchází do pravého pole, libovolný předmět ze seznamu, a kolik kusů se spotřebuje, ve výchozím stavu jeden: `{ "item": "minecraft:coal", "count": 10 }` chce stack nejméně o deseti kusech a vezme deset. Kovadlina se nikdy neozve kvůli osamělému předmětu, takže každá zakázka je dvojice |
| `result`                                                                    | ne      | název předmětu, nebo `{ "item", "count" }`                | levý předmět | Co vyjde místo levého předmětu a kolik kusů, ve výchozím stavu jeden, přičemž se zachovají tagy levého předmětu, takže nerozbitný železný krumpáč a deset uhlí se mohou vrátit jako nerozbitný diamantový. Kouzla se přidají na to, co vyjde                                                   |
| `levels`                                                                    | ne      | celé číslo                                                | `1`          | Úrovně zkušeností, které zakázka stojí, nejméně 1                                                                                                                                                                                                                                              |
| `enchantments`                                                              | ne      | objekt názvu kouzla a úrovně                              | žádný        | S čím se předmět vrátí. Úroveň, kterou už má v této výši nebo vyšší, se nechá být, a pokud není co zvýšit, kovadlina nenabídne nic, ledaže je nastaveno `grants`                                                                                                                               |
| `grants`                                                                    | ne      | `namespace:path`                                          | žádný        | Advancement získaný ve chvíli, kdy se zakázka vyjme. Dodej ho pod `advancements/` s kritériem `impossible`, aby ho nezískalo nic jiného                                                                                                                                                        |
| `locks`                                                                     | ne      | boolean                                                   | `false`      | `true`: dokud hráč nemá `grants`, předmětem se nedá na nic máchnout, použít ho ani s ním kopat; při vstupu do ruky se hráči řekne, na co čeká. Vložit ho do kovadliny je stále dovoleno, a tak se odemyká. `false`: nic není zamčeno                                                           |
| `advancement`                                                               | ne      | `namespace:path`                                          | žádný        | Postup, který hráč musí mít, než je práce vůbec nabídnuta, takže bez něj zůstane výsledné pole prázdné. Na rozdíl od `grants`, které práce uděluje, je tohle její podmínkou                                                                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne      | jako klíče `needs` předmětu                               | žádný        | Klíče postavení, stejné jako `needs` předmětu: práce se nabídne jen hráči, který je splňuje                                                                                                                                                                                                    |

Vlastní opravy a kombinace kovadliny zůstávají nedotčeny: toto reaguje jen tehdy, když levé pole obsahuje pojmenovaný předmět a pravé jeho `with`.

Mob s `collectsExperience` tu utrácí své úrovně také. Dokud drží `item` v hlavní ruce a `with` ve vedlejší ruce a má dost `levels` na zaplacení, dojde ke kovadlině, popraskané kovadlině nebo poškozené kovadlině do 16 bloků do stran a 4 nahoru či dolů a zpracuje zakázku, jakmile je do 3 bloků: úrovně se mu odečtou stejně jako hráči, `with` se spotřebuje, kovadlina se opotřebuje jako pod hráčem a výsledek skončí v jeho hlavní ruce. Když přejde přes odhozený předmět, který nějaká zakázka uvádí pod `with`, zvedne ho do vedlejší ruky. `grants` a `locks` se týkají jen hráčů, takže mob nezíská nic z `grants` a žádný zámek ho nezadrží.

Práce na kovadlině pro moba ignoruje `advancement` a klíče postavení, protože mob nemá ani postup, ani postavení v týmu.

### Příliš drahé

Soubor s `tooExpensive` posouvá hranici, u které kovadlina to vzdá. Práce, která stojí tolik úrovní nebo víc, ukáže „Příliš drahé!“ a nedá se vyjmout, kromě tvořivého režimu, a samotné přejmenování stojí dál nejvýš o úroveň méně. Klíč může stát ve vlastním souboru nebo vedle zakázky a platí soubor načtený jako poslední.

```json
{
  "tooExpensive": 60
}
```

| Klíč           | Povinné | Hodnota                | Výchozí | Co dělá                                                      |
| -------------- | ------- | ---------------------- | ------- | ------------------------------------------------------------ |
| `tooExpensive` | ano     | celé číslo, 1 až 32767 | `40`    | Cena v úrovních, od které je práce na kovadlině příliš drahá |

### Pravidla kovadliny

Soubor s `match` mění, jak kovadlina opravuje a spojuje předmět, který jmenuje. Vynechaný klíč zachová způsob vanilly, takže soubor jen s `match` funguje přesně jako vanilla. Přejmenování se nikdy nemění: jeho jedna úroveň a cena předchozí práce, kterou předměty nesou, se dál přičítají ke každé ceně nastavené zde.

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Klíč                                                                        | Povinné | Hodnota                                              | Výchozí                           | Co dělá                                                                                                                                                            |
| --------------------------------------------------------------------------- | ------- | ---------------------------------------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `match`                                                                     | ano     | název předmětu, `#tag` nebo `*`                      |                                   | Předmět v levém poli, pro který pravidlo platí. Název předmětu má přednost před tagem a tag před `*`; mezi dvěma stejného druhu platí soubor načtený jako poslední |
| `advancement`                                                               | ne      | `namespace:path`                                     |                                   | Postup, který hráč musí mít, než pravidlo platí. Pokud ho nemá, kovadlina odpoví jako vanilla                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne      | jako klíče `needs` předmětu                          |                                   | Klíče postavení, stejné jako `needs` předmětu. Pokud nejsou splněny, kovadlina odpoví jako vanilla                                                                 |
| `repairWith`                                                                | ne      | název předmětu, `#tag` nebo `*`                      | vlastní opravný materiál předmětu | Co ho opravuje z pravého pole                                                                                                                                      |
| `repairPerUnit`                                                             | ne      | číslo nad 0 až 1                                     | `0.25`                            | Podíl plné výdrže, který vrátí každý opravný předmět                                                                                                               |
| `repairCost`                                                                | ne      | celé číslo od 1 do 32767, nebo `{ "multiplier": n }` | vanilla                           | Úrovně, které stojí oprava. Číslo nahradí cenu vanilly a násobitel nad 0 až 100 ji škáluje, zaokrouhleně a nejméně na 1                                            |
| `combineCost`                                                               | ne      | jako `repairCost`                                    | vanilla                           | Totéž pro spojení dvou takových předmětů                                                                                                                           |
| `bookCost`                                                                  | ne      | jako `repairCost`                                    | vanilla                           | Totéž pro očarovanou knihu v pravém poli                                                                                                                           |
| `penalty`                                                                   | ne      | `"vanilla"`, `"none"` nebo `{ "factor": n }`         | `"vanilla"`                       | Jak cena předchozí práce roste s každým použitím. Vanilla ji zdvojnásobí a přičte jedna, `none` ji nechá, kde je, a faktor od 0 do 16 ji vynásobí a přičte jedna   |
| `repair`                                                                    | ne      | boolean                                              | `true`                            | `true`: kovadlina ho opraví. `false`: kovadlina ho neopraví                                                                                                        |
| `combine`                                                                   | ne      | boolean                                              | `true`                            | `true`: kovadlina spojí dva takové předměty. `false`: kovadlina nespojí dva takové předměty; očarované knihy se dál použijí                                        |

## Afixy a patice

*výroba, kořist a obchod*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Názvy souborů si zvolíš sám, čtou se jen složky a více souborů se sčítá. Soubor afixů pojmenuje jeden předmět a bonusy, které může vylosovat, soubor drahokamu pojmenuje jeden předmět, který zapadne do patice.

Odpovídající předmět se losuje jednou, když ho hráč poprvé drží, a ponechá si, co vylosoval. Drahokamy se do jeho patic vkládají na kovadlině za úrovně drahokamu. Předmět se nesmí stohovat. Odebraný balíček nechá vylosované hodnoty na stohu.

Když je vylosovaný předmět s prázdnou paticí v levém slotu kovadliny a drahokam v pravém, kovadlina nabídne předmět zpět s drahokamem v první prázdné patici a s bonusem drahokamu navíc a spotřebuje jeden drahokam. Předmět bez prázdné patice nedostane žádnou nabídku a drahokam se už nikdy nevyjme. Popisek předmětu ukazuje každý afix pod jeho `name`, pak každou patici, prázdnou, nebo s jejím drahokamem.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Klíč      | Povinný | Hodnota            | Výchozí | Co dělá                                                                                      |
| --------- | ------- | ------------------ | ------- | -------------------------------------------------------------------------------------------- |
| `item`    | ano     | název předmětu     |         | Předmět, který losuje. Nesmí se stohovat: stohovatelný předmět je chyba a soubor se přeskočí |
| `rolls`   | ne      | `{ "min", "max" }` | `1`     | Kolik různých afixů vylosuje                                                                 |
| `sockets` | ne      | `{ "min", "max" }` | `0`     | Kolik patic pro drahokamy vylosuje                                                           |
| `affixes` | ano     | seznam objektů     |         | Co může vylosovat, každý záznam podle níže. Záznam s neznámým atributem se přeskočí          |

Každý záznam v `affixes` bere:

| Klíč        | Povinný | Hodnota                                                           | Výchozí | Co dělá                                                                                               |
| ----------- | ------- | ----------------------------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------- |
| `name`      | ne      | text, nebo klíč jazyka                                            | žádný   | Řádek, který o něm ukáže popisek předmětu                                                             |
| `attribute` | ano     | název atributu                                                    |         | Co mění, například `generic.attackDamage` nebo `generic.maxHealth`                                    |
| `min`       | ne      | číslo                                                             | `0`     | Nejmíň, kolik přidá                                                                                   |
| `max`       | ne      | číslo                                                             | `min`   | Nejvíc, kolik přidá. Stejné hodnoty dají přesný bonus, jinak se losuje mezi nimi                      |
| `operation` | ne      | `0`, `1` nebo `2`                                                 | `0`     | `0` přičte k atributu, `1` násobí jeho základ, `2` násobí součet                                      |
| `slot`      | ne      | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` nebo `any` | `any`   | V jakém slotu musí předmět být, aby se bonus započítal                                                |
| `weight`    | ne      | celé číslo                                                        | `1`     | Jak je pravděpodobný vedle ostatních. Afixy jednoho předmětu jsou navzájem různé, vybírané podle váhy |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Klíč        | Povinný | Hodnota                                                           | Výchozí     | Co dělá                                                                                                     |
| ----------- | ------- | ----------------------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------- |
| `item`      | ano     | název předmětu                                                    |             | Drahokam, který patří do pravého slotu kovadliny                                                            |
| `name`      | ne      | text, nebo klíč jazyka                                            | ten předmět | Co popisek ukáže, když drahokam sedí v patici                                                               |
| `attribute` | ano     | název atributu                                                    |             | Co drahokam mění                                                                                            |
| `amount`    | ne      | číslo                                                             | `0`         | Co přidá                                                                                                    |
| `operation` | ne      | `0`, `1` nebo `2`                                                 | `0`         | Jako u afixu                                                                                                |
| `slot`      | ne      | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` nebo `any` | `any`       | Jako u afixu                                                                                                |
| `levels`    | ne      | celé číslo                                                        | `1`         | Úrovně zkušeností, které vložení drahokamu stojí, nejméně 1 a vždy pod hranicí příliš drahé práce kovadliny |

## Čarovací stůl

*výroba, kořist a obchod*

`<namespace>/enchanting/*.json`

Název souboru je na vás, čte se jen složka a víc souborů se sčítá. Soubor s `enchantment` upravuje jedno očarování, soubor s `match` jeden předmět a každý jiný soubor nastavuje stůl jako celek. Vynechaný klíč zachová způsob vanilly, takže soubor jen s `enchantment` nebo `match` nic nemění. Nastavení `enchanting` v kategorii konfigurace `data` vypne celou složku.

### Každé očarování

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Klíč          | Povinné | Hodnota                | Výchozí | Co dělá                                                                                                  |
| ------------- | ------- | ---------------------- | ------- | -------------------------------------------------------------------------------------------------------- |
| `enchantment` | ano     | název očarování        |         | Pro které očarování soubor je                                                                            |
| `off`         | ne      | boolean                | `false` | `true`: stůl ho nikdy nenabídne; kořist, obchod a kovadliny ještě mohou. `false`: stůl ho nabídnout může |
| `weight`      | ne      | celé číslo, 1 nebo víc | vlastní | Jak často padne oproti ostatním; ve vanille od 1 u nejvzácnějších po 10                                  |
| `minLevel`    | ne      | celé číslo, 1 nebo víc | vlastní | Nejnižší úroveň, kterou stůl nabídne                                                                     |
| `maxLevel`    | ne      | celé číslo, 1 nebo víc | vlastní | Nejvyšší úroveň, kterou stůl nabídne; smí přesáhnout vlastní maximum očarování                           |

### Každý předmět

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Klíč             | Povinné | Hodnota                         | Výchozí                  | Co dělá                                                                                                                                   |
| ---------------- | ------- | ------------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | ano     | název předmětu, `#tag` nebo `*` |                          | Předmět ve stole. Název předmětu má přednost před tagem a tag před `*`; mezi dvěma stejného druhu platí soubor načtený jako poslední      |
| `enchantable`    | ne      | boolean                         | vanilla                  | `true` nechá stůl přijmout předmět, který vanilla odmítá, a `false` odmítne předmět, který by přijal                                      |
| `enchantability` | ne      | celé číslo, 1 nebo víc          | vlastní hodnota předmětu | Jak dobře přijímá očarování: vyšší hodnota losuje silnější a víc očarování. Ve vanille od 1 do 25; diamantové nástroje mají 10 a zlaté 22 |
| `enchantments`   | ne      | seznam názvů očarování          | co k předmětu sedí       | Jediná očarování, která pro něj stůl smí vylosovat, ať by k němu jinak seděla, nebo ne                                                    |

Předmět, který se stal očarovatelným a nemá vlastní očarovatelnost, potřebuje také `enchantability`, jinak se pro něj nikdy nic nevylosuje.

### Celý stůl

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| Klíč            | Povinné | Hodnota                                 | Výchozí     | Co dělá                                                                                                                                                                                                                                                                                                         |
| --------------- | ------- | --------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | ne      | seznam 3 celých čísel, každé 1 nebo víc | losováno    | Úroveň, kterou každé pole shora dolů žádá místo vylosované; jeho očarování se losují také na této úrovni                                                                                                                                                                                                        |
| `enchantCosts`  | ne      | seznam 3 celých čísel, každé 0 nebo víc | `[1, 2, 3]` | Úrovně, které každé pole po výběru vezme                                                                                                                                                                                                                                                                        |
| `lapisCosts`    | ne      | seznam 3 celých čísel, každé 1 nebo víc | `[1, 2, 3]` | Lapis lazuli, který každé pole po výběru vezme a který musí být ve stole                                                                                                                                                                                                                                        |
| `shelfCap`      | ne      | celé číslo, 0 nebo víc                  | `15`        | Kolik knihoven se nejvýš počítá                                                                                                                                                                                                                                                                                 |
| `shelfPower`    | ne      | číslo od 0 do 16                        | `1`         | Kolik se počítá za každou knihovnu, zaokrouhleno za všechny dohromady                                                                                                                                                                                                                                           |
| `keepLapis`     | ne      | boolean                                 | `false`     | `true`: lapis vložený do stolu v něm zůstane, když se obrazovka zavře; ukáže se dalšímu hráči, který stůl otevře, a při rozbití stolu vypadne. Druhý hráč, který stůl otevře, zatímco ho má otevřený někdo jiný, najde slot prázdný. `false`: stůl ho nedrží, takže se lapis při zavření obrazovky vrátí hráči. |

Obrazovka dál kreslí vanilla jedničku, dvojku a trojku vedle polí a v jejich popiscích; co stůl kontroluje a bere, se řídí souborem.

## Spánek

`<namespace>/sleeping/*.json` nastavuje, jak fungují postele a přeskakování noci na celém serveru. Název souboru si volí balíček; několik souborů se skládá, klíč nastavený pozdějším souborem vyhraje a klíč, který chybí, zůstává jako ve vanille.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Klíč                  | Povinný | Hodnota                | Výchozí | Co dělá                                                                                                                                                                                                                                                            |
| --------------------- | ------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bedSetsSpawn`        | ne      | logická hodnota        | `true`  | `true`: spánek v posteli přesune místo oživení, které hráč už má. `false`: spánek v posteli už nepřesune místo oživení, které hráč má; obrazovka postele místo toho dostane tlačítko Nastavit místo oživení. Hráč bez funkčního místa oživení postel dostane pořád |
| `bedSpawnByDay`       | ne      | logická hodnota        | `false` | `true`: použití postele přes den nastaví místo oživení tam, pokud hráč nepřikrčí. `false`: postel použitá přes den místo oživení nenastaví. Čte se jen tehdy, když je `bedSetsSpawn` `false`                                                                       |
| `sleepShare`          | ne      | celé číslo od 0 do 100 | `100`   | Procento počítaných hráčů, kteří musí spát, aby se noc přeskočila; `0` znamená, že stačí jeden spící                                                                                                                                                               |
| `sleepLeavesOutBelow` | ne      | celé číslo (Y)         | žádné   | Hráči bdící pod tímto Y se do počtu nezapočítají                                                                                                                                                                                                                   |
| `sleepSays`           | ne      | klíč jazyka nebo text  | žádné   | Řádek hráčům té dimenze, když někdo usne                                                                                                                                                                                                                           |
| `wakeSays`            | ne      | klíč jazyka nebo text  | žádné   | Řádek, když někdo vstane z postele, zatímco je ještě noc                                                                                                                                                                                                           |
| `morningSays`         | ne      | klíč jazyka nebo text  | žádné   | Řádek, když spánek přeskočí noc                                                                                                                                                                                                                                    |
| `sleepSaysIn`         | ne      | `chat` nebo `bar`      | `chat`  | Kde se tři řádky ukazují: v chatu nebo na liště akcí                                                                                                                                                                                                               |

Řádky berou `%1$s` jméno hráče, `%2$s` počet spících hráčů, `%3$s` počet počítaných hráčů a `%4$s` počet vynechaných hráčů; řádek o ránu jmenuje jednoho z posledních spících hráčů. Hodnota je jeden z hotových klíčů RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), klíč z vlastního jazykového souboru balíčku, nebo prostý text, zobrazený tak, jak je napsán.

Při `bedSetsSpawn` nastaveném na `false` ukazuje obrazovka postele tlačítko Nastavit místo oživení, když postel není místem oživení hráče, modrý řádek, když je, červený řádek, když hráč ještě žádné místo oživení nemá a tato postel se jím stane, a zelený řádek, jakmile tlačítko místo přesunulo. Místo oživení nastavené příkazem `/spawnpoint` se počítá jako to, které hráč má. Při `bedSpawnByDay` říká vlastní řádek vanilly, že místo oživení bylo nastaveno. Hráč bez RDPL na klientovi nedostane tlačítko a místo oživení zůstává, kde bylo.

`sleepShare` nastaví herní pravidlo `playersSleepingPercentage` ve všech dimenzích při startu serveru; dimenze, jejíž vlastní soubor `gamerules` toto pravidlo uvádí, si ponechá svou hodnotu, a `/gamerule` od operátora se při dalším startu vrátí zpět, dokud je klíč nastaven. `sleepLeavesOutBelow` je vlastní počet RDPL, takže počet spících hráčů na panelu akcí z vanilly stále ukazuje čísla vanilly.

Když má prostředí `rules.sleep` nastavené na `false`, dimenze vůbec nespí ([Prostředí](06-the-world-1.md#prostředí)).

## Dropy z bloků

*výroba, kořist a obchod*

`<namespace>/block_drops/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Tabulka kořisti bloku určuje, co z něj padne, ale dodání jedné přebírá celou tabulku a tabulka kořisti neumí dát zkušenosti. Pravidlo zde uvádí blok a to, co po jeho rozbití padne navíc k obvyklým dropům nebo místo nich, včetně zkušeností, a vlastní tabulku bloku nechává být.

```json
{
  "block": "minecraft:stone",
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

Pravidlo může spustit skript místo svých dropů nebo vedle nich. Tohle spouští soubor skriptu s argumentem a sdíleným `include` a nedropne nic vlastního:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Klíč                                                                                                    | Povinné         | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | --------------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`                                                                                                 | ano             | id bloku                               |         | Blok, který pravidlo sleduje                                                                                                                                                                                             |
| `properties`                                                                                            | ne              | objekt vlastnosti a hodnoty            | žádný   | Jen stavy s těmito hodnotami, například `{ "axis": "x" }` u kmene; bez toho každý stav. `meta` z 1.12.2 se nečte                                                                                                         |
| `replace`                                                                                               | ne              | boolean                                | `false` | Zda se obvyklé dropy před losováním těchto zahodí. `true`: zahodí se. `false`: zachovají se                                                                                                                              |
| `advancement`                                                                                           | ne              | `namespace:path`                       | žádný   | Pravidlo platí jen pro hráče, který má daný advancement, takže stejný blok může před ním dropnout jednu věc a po něm jinou                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne              | jako u zámku receptu                   | žádný   | Postavení, které hráč rozbíjející blok potřebuje, kontrolované stejně jako zámek receptu. Rozbití bez hráče takovou podmínku nikdy nesplní                                                                               |
| `luckAtLeast`, `luckAtMost`                                                                             | ne              | desetinné číslo                        | žádný   | Hodnota atributu Štěstí hráče musí být alespoň, nebo nejvýše taková. Na rozbití bez hráče se takové pravidlo nikdy nevztahuje                                                                                            |
| `once`                                                                                                  | ne              | objekt                                 | žádný   | Způsobí, že pravidlo se spustí jednou pro každého hráče. `per` musí být `player` a `grant` id pokroku. Pravidlo platí pro hráče, který ten pokrok ještě nemá, a pokrok mu je udělen, jakmile pravidlo proběhne. Viz níže |
| `runs`                                                                                                  | ne              | id funkce                              | žádný   | Funkce spuštěná pokaždé, když pravidlo platí, jako hráč, který blok rozbil, nebo u bloku, když žádný hráč nebyl. Funkce, kterou žádný balíček neposkytuje, se zapíše do logu                                             |
| `where`                                                                                                 | ne              | objekt                                 | žádný   | `dimensions`, `environments`, `seasons`, `biomes` a `structures`, kontrolované u bloku. Pokud chybí, platí všude                                                                                                         |
| `when`                                                                                                  | ne              | objekt                                 | žádný   | Posoudí rozbití stejnými klíči jako `when` karty. Když chybí, nekontroluje se nic                                                                                                                                        |
| `script`                                                                                                | ne              | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Vidí `pos`, pozici bloku, a vedle ní `drops` a `state`. Vrácení `"cancel"` smaže dropy                                                                             |
| `scriptFile`                                                                                            | ne              | `scripts/<name>.js`                    | žádný   | Soubor skriptu, spuštěný stejně jako `script`, místo něj                                                                                                                                                                 |
| `args`                                                                                                  | ne              | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                |
| `include`                                                                                               | ne              | `scripts/<name>.js` nebo jejich seznam | žádný   | Soubory skriptů, které se spustí jako první, ve stejném rozsahu jako skript                                                                                                                                              |
| `drops`                                                                                                 | ne, se skriptem | seznam dropů                           |         | Každý se losuje zvlášť, když se blok rozbije                                                                                                                                                                             |

Každý drop:

| Klíč         | Povinné                      | Hodnota                       | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                        |
| ------------ | ---------------------------- | ----------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | ano, pokud není `experience` | id předmětu                   |          | Co padá                                                                                                                                                                                                                                                                                        |
| `experience` | ne                           | číslo nebo `low-high`         |          | Místo předmětu tolik zkušeností v podobě koulí, losovaných rovnoměrně v rozsahu. `chance` a `silkTouch` platí jako u předmětu                                                                                                                                                                  |
| `count`      | ne                           | číslo nebo `low-high`         | `1`      | Kolik kusů, losováno rovnoměrně v rozsahu                                                                                                                                                                                                                                                      |
| `chance`     | ne                           | desetinné číslo               | `1.0`    | Šance, že drop vůbec nastane, přičemž `0.05` je jedno rozbití z dvaceti                                                                                                                                                                                                                        |
| `fortune`    | ne                           | celé číslo                    | `0`      | Nejvýše tolik kusů navíc za každou úroveň Štěstěny na nástroji                                                                                                                                                                                                                                 |
| `silkTouch`  | ne                           | `either`, `only` nebo `never` | `either` | Zda drop potřebuje sklizeň s Hedvábným dotykem, odmítá ji, nebo je mu to jedno. Je to ona, když hráč nástrojem s Hedvábným dotykem rozbije blok, který lze takto sklidit podle rozhodnutí 1.12.2: plný blok bez blokového objektu, nebo skleněné tabule, železné mříže, pavučiny a truhly Endu |

Pravidla vidí každé rozbití, při němž padá kořist bloku, jako v 1.12.2: hráčovo, a také výbuchy, písty, tekoucí voda, moby a mob balíčku, který se blokem prokopává, a ty losují každé pravidlo bez `advancement`. Kde výbuch ztenčí vlastní dropy bloku, každý vylosovaný předmět přežije se stejnou pravděpodobností; zkušenosti se neztenčují. Pro jeden blok platí všechna pravidla najednou a `replace` v kterémkoli z nich nejdřív smaže obvyklé dropy.

Také `when` přijímá člen `script`. Pravidlo se skriptem a bez dropů je platné. Skript běží po funkci `runs` a skript, který vrátí `"cancel"`, smaže dropy toho rozbití. Celý kontrakt skriptů je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

**Tag v `block`.** `block` může být také tag bloků zapsaný s `#`, například `"#minecraft:logs"`, a pravidlo na tagu přijímá volitelný objekt `properties`, který ho omezí na bloky s těmito hodnotami stavů bloku, stejně jako pravidlo na jednom bloku. Id tagu, které není platné, se zaloguje a soubor se ignoruje. Členové se zjistí při prvním potřebném použití pravidla a znovu po přenačtení.

**Jednou pro každého hráče.** `once` vydá odměnu jednou každému hráči a k zapamatování, kdo ji už dostal, použije pokrok. `per` (který musí být `player`) i `grant` jsou povinné a soubor se ignoruje s řádkem v logu, když některý chybí nebo když `once` není objekt. Pravidlo se počítá jen pro skutečného hráče na serveru, nikdy pro výbuch, stroj nebo falešného hráče, a jen dokud hráč nemá pokrok `grant`. Poté, co pravidlo shodí své předměty a spustí svou funkci, hráč pokrok dostane, takže další rozbití nic neudělá. Když žádný balíček pokrok neposkytuje, log řekne, že se pravidlo přeskočí, a nikdy se neuplatní. `once` lze kombinovat s `advancement`, které musí platit také.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Sklizeň pravým tlačítkem

*výroba, kořist a obchod*

`<namespace>/harvests/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Pravý klik na zralou plodinu normálně nic neudělá. Soubor tady způsobí, že se vyjmenované plodiny sklidí, když na ně hráč klikne pravým tlačítkem ve zralém stavu: plodina dá své obvyklé dropy a znovu se vysadí na místě ve věku 0, takže jeden klik udělá práci rozbití i zasazení semínka. Bez souboru se nic nemění a balíček, který chce nechat volbu na hráči, dá do `requires` položku `config:`, jak je popsáno v části Volby balíčku.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| Klíč                                                                                                    | Povinný | Hodnota              | Výchozí                            | Co dělá                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ------- | -------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | ano     | seznam id bloků      |                                    | Bloky plodin, které se sklízejí pravým klikem, vanilkové i z balíčku. Blok, který nic neregistruje, se přeskočí s řádkem v logu |
| `age`                                                                                                   | ne      | int                  | nejvyšší `age`, jaké blok dovoluje | Věk, od kterého plodina platí za zralou, pro všechny plodiny v souboru                                                          |
| `replant`                                                                                               | ne      | boolean              | `true`                             | Zda se plodina vrátí na věk 0 tam, kde stojí (`true`), nebo zmizí, jakmile padnou její dropy (`false`)                          |
| `requires`                                                                                              | ne      | seznam řetězců       | žádný                              | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako u každé definice                           |
| `advancement`                                                                                           | ne      | text                 | žádný                              | Postup, který hráč musí mít, aby pro něj soubor fungoval. Bez něj soubor platí pro všechny                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu | žádný                              | Postavení, které hráč potřebuje, aby pro něj soubor fungoval, kontrolované stejně jako zámek receptu                            |

Pojmenovat jde libovolný blok s celočíselnou vlastností `age`. Nezralá plodina, hráč v plížení a divák zůstanou u obvyklého pravého kliku. Dropy jsou ty, které by dalo rozbití plodiny, s Fortunou drženého nástroje a všemi pravidly z části Dropy z bloků, a při opětovném zasazení se z nich odebere jedno semínko plodiny, pokud je v nich. Úkol `harvestFarmland` vesničana je samostatný a beze změny.

## Těžení žil

*výroba, kořist a obchod*

`<namespace>/veins/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Rozbití rudy krumpáčem normálně rozbije jen ten jeden blok. Soubor zde pojmenuje skupinu bloků a nástroje, které ji těží naráz: když hráč v přežití rozbije blok ze skupiny jedním z těchto nástrojů v hlavní ruce, rozbijí se i dotýkající se bloky stejného druhu, od nejbližších, až do limitu. Bez souboru se nic nemění a balíček, který chce nechat volbu na hráči, dá do `requires` položku `config:`, jak je popsáno v části Volby balíčku.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Klíč                                                                                                    | Povinný | Hodnota                                                                                          | Výchozí | Co dělá                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | ano     | seznam id bloků, s `meta` (1.12.2) nebo `properties` (1.20.1 a novější) jako ve skupině tvrdosti |         | Skupina. Do jedné žíly patří jen bloky jednoho druhu, nikdy dva různé bloky ze skupiny                                                      |
| `tools`                                                                                                 | ano     | seznam id předmětů, v 1.12.2 `modid:item:meta`                                                   |         | Drží se v hlavní ruce, když se rozbije první blok. Předmět, který neexistuje, se přeskočí s řádkem v logu                                   |
| `limit`                                                                                                 | ne      | int, 1 až 256                                                                                    | `16`    | Nejvíc rozbitých bloků kromě prvního                                                                                                        |
| `hunger`                                                                                                | ne      | float, 0 nebo víc                                                                                | `0.1`   | Body hladu za každý další blok. 1 bod jsou 4 jednotky vyčerpání. První blok stojí obvyklé množství jako ve vanilla                          |
| `advancement`                                                                                           | ne      | text                                                                                             | žádný   | Pokrok, který hráč musí mít, aby pro něj skupina platila. Bez něj platí pro všechny                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu                                                                             | žádný   | Postavení, které hráč potřebuje, aby pro něj tato skupina fungovala, kontrolované stejně jako zámek receptu. Falešný hráč žíly nikdy netěží |
| `requires`                                                                                              | ne      | seznam řetězců                                                                                   | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako u každé definice                                       |

Dotýkat se znamená mít společnou stěnu, hranu nebo roh, takže blok má 26 sousedů. Funguje jen v přežití: hráči v kreativním režimu a diváci rozbíjejí jeden blok jako obvykle. Zastaví se, když se nástroj rozbije nebo hladina jídla hráče klesne na 0. Každý další blok dá své obvyklé dropy, s Fortunou drženého nástroje a všemi pravidly z části Dropy z bloků, a nástroj opotřebuje o jedno použití. Na blok, který drží skupina tvrdosti, se nespustí. Jsou to data balíčku jen pro server a na klientovi nepotřebují nic. Soubor bez platných bloků nebo nástrojů se ignoruje s řádkem chyby.

## Padající sloupce

*výroba, kořist a obchod*

`<namespace>/columns/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Když hráč rozbije blok, rozbije se i řada vypsaných padajících bloků (štěrk, písek) těsně nad ním, a to až do limitu. Každý blok vyvolá vlastní událost rozbití, takže ji mohou zastavit ochrany pozemků, a sloupec nebere opotřebení nástroje, Štěstí, Hedvábný dotek, tavení ani hlad, ať drží cokoli.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Klíč                                                                                                    | Povinný | Hodnota                                                                                          | Výchozí | Co dělá                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | ne      | seznam řetězců                                                                                   | žádný   | ID modů, které musí být načtené, jako jinde.                                                                                                   |
| `blocks`                                                                                                | ano     | seznam id bloků, s `meta` (1.12.2) nebo `properties` (1.20.1 a novější) jako ve skupině tvrdosti |         | Shody bloků, stejný tvar jako `blocks` u těžení žil.                                                                                           |
| `limit`                                                                                                 | ne      | int, 1 až 256                                                                                    | `256`   | Nejvíc bloků odstraněných nad rozbitým blokem.                                                                                                 |
| `includeSelf`                                                                                           | ne      | bool                                                                                             | `false` | `true`: rozbití vypsaného bloku odstraní i vypsané bloky nad ním. `false`: odstraní se jen rozbitý blok.                                       |
| `unlessSneaking`                                                                                        | ne      | bool                                                                                             | `false` | `true`: plížící se hráč rozbije jen ten jeden blok. `false`: plížení nic nemění.                                                               |
| `dropRules`                                                                                             | ne      | bool                                                                                             | `false` | `true`: dropy každého bloku sloupce projdou všemi pravidly pod Dropy z bloků, jako sklizeň plodin. `false`: tato pravidla dropy sloupce nevidí |
| `alternate`                                                                                             | ne      | objekt s `item` a `chance` (0 až 1)                                                              | žádný   | Každý blok sloupce vydá `item` při úspěšném hodu, jinak svůj vlastní blokový předmět. Bez něj vydá každý blok běžnou kořist se Štěstím 0.      |
| `advancement`                                                                                           | ne      | text                                                                                             | žádný   | Postup, který hráč musí mít, aby pro něj soubor fungoval. Bez něj soubor platí pro všechny.                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu                                                                             | žádný   | Postavení, které hráč potřebuje, aby pro něj soubor fungoval, kontrolované stejně jako zámek receptu.                                          |

Falešní hráči sloupec nikdy nespustí a hráči v kreativním režimu nedostanou žádné dropy. Soubory se sčítají; použije se první soubor, jehož bloky drží blok nad rozbitým. Při načtení se zapíše `Loaded N falling column group(s)` a soubor, který nepojmenuje žádný registrovaný blok nebo má špatné `alternate`, zapíše chybu.

## Rychlé opadávání listí

*výroba, kořist a obchod*

`<namespace>/leaf_decay/*.json`

Název souboru si zvolíš sám, čte se jen složka, jeden soubor drží jedno pravidlo a více souborů se sčítá. První soubor vyžaduje restart, protože háčky rozpadu se při startu registrují jen tehdy, když soubor existuje.

Když se změní blok vedle listí, každý list, který aktualizace zasáhne a který by vanilla nechala rozpadnout, se zařadí na rozpadový tik po náhodné prodlevě mezi `minTicks` a `maxTicks`, místo aby se čekalo na náhodné tiky vanilly. O tom, zda list opravdu spadne, pak rozhodne rozpad z vanilly: listí stále spojené s kmenem zůstane a listí, které položil hráč, se nikdy nedotkne.

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Klíč         | Povinný      | Hodnota                                                                                       | Výchozí         | Co dělá                                                                                                            |
| ------------ | ------------ | --------------------------------------------------------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------ |
| `requires`   | ne           | seznam řetězců                                                                                | žádný           | ID modů, které musí být načtené, jako jinde.                                                                       |
| `blocks`     | jeden ze tří | seznam id bloků, nebo objekty s `block` a volitelnou mapou `properties` jmen stavů na hodnoty |                 | Bloky listí, které pravidlo pokrývá.                                                                               |
| `tag`        | jeden ze tří | seznam id značek bloků                                                                        |                 | Značky bloků, jejichž bloky pravidlo pokrývá, například `minecraft:leaves`.                                        |
| `all`        | jeden ze tří | bool                                                                                          | `false`         | `true`: pokryje se každý blok listí, který vanilla nechá rozpadat. `false`: o pokrytí rozhodnou ostatní dva klíče. |
| `except`     | ne           | objekt s `blocks` a `tag`                                                                     | žádný           | Listí, které pravidlo nepokrývá, i když ho výše uvedené klíče jmenují, ve stejných tvarech.                        |
| `dimensions` | ne           | seznam id dimenzí, například `minecraft:overworld` nebo `minecraft:the_nether`                | všechny dimenze | Dimenze, ve kterých pravidlo platí. Názvy a čísla se neshodují.                                                    |
| `minTicks`   | ne           | int, 1 až 1200                                                                                | `10`            | Nejkratší prodleva před rozpadovým tikem listu.                                                                    |
| `maxTicks`   | ne           | int, 1 až 1200                                                                                | `60`            | Nejdelší prodleva. Nesmí být menší než `minTicks`.                                                                 |

Pravidlo potřebuje aspoň jeden z klíčů `blocks`, `tag` nebo `all`; soubor bez nich se ignoruje a zapíše chybu, stejně jako soubor, jehož `maxTicks` je menší než `minTicks`. Prodlevu určí první pravidlo v pořadí souborů, které pokrývá list i dimenzi a nevyjímá ho. Pokrývá se jen listí, které vanilla nechává rozpadat. Listí z Dynamic Trees se nikdy nedotkne, ani když ho soubor uvádí. Jsou to serverová data balíčku a na klientovi nic nevyžadují; bez souboru se nedělá nic navíc a listí se chová jako dosud. Při načtení se zapíše `Loaded N leaf decay rule(s)` a soubor, který nepojmenuje žádný registrovaný blok ani značku, zapíše `Leaf decay <key> names no registered blocks, ignoring it`.

## Pravidla růstu stromů

*výroba, kořist a obchod*

`<namespace>/tree_growth/*.json`

Pravidlo dává rostoucí stromy sazenicím, které nejsou tvoje: vanilla sazenicím nebo sazenicím jiných modů. Má stejné klíče růstu jako blok `sapling` v [Sazenice](03-blocks-and-items-1.md#sazenice) a nic nezaregistruje. Název souboru si zvolíš sám, čte se jen složka, a více souborů se sčítá.

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Klíč                                | Povinný | Hodnota                    | Výchozí                                   | Co dělá                                                                                                                                                                                                                                               |
| ----------------------------------- | ------- | -------------------------- | ----------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                          | ano     | jeden cíl nebo seznam      |                                           | Stavy sazenic, které pravidlo přebírá. Cíl je `"minecraft:oak_sapling"`, `{"block": "minecraft:birch_sapling"}`, nebo značka bloků `"#minecraft:saplings"`. Když dvě pravidla sedí na jeden stav, vyhraje první načtené a druhé zapíše jedno varování |
| `chance`                            | ne      | číslo od `0` do `1`        | žádný: rozhodne vlastní náhodný tik bloku | Šance, že se počítá náhodný tik nebo růstový tik, `0.2` znamená jeden z pěti. Když je zadáno, RDPL rozhodne o náhodném ticku sazenice místo bloku                                                                                                     |
| `light`                             | ne      | celé číslo, jako u Sazenic | žádný: rozhodne vlastní náhodný tik bloku | Když je zadáno, RDPL rozhodne o náhodném ticku sazenice místo bloku                                                                                                                                                                                   |
| každý další klíč růstu v Sazenicích | ne      | jako u Sazenic             | jako u Sazenic                            | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` a `waterRange` fungují stejně i tady                                                 |

Bez `trees` pravidlo mění jen to, co mění jeho ostatní klíče. Pravidlo bez jiného klíče než `saplings` zapíše jedno varování a nedělá nic.

Pravidlo nikdy nečte `stages`, `soil`, `log`, `leaves`, `height`, `structure` ani `structures`: o tom rozhodne vlastní fáze bloku, jeho test přežití a jeho vlastní strom. Pravidlo, které jmenuje jeden z tvých bloků `sapling` z RDPL, se přeskočí s jedním varováním, protože o něm rozhoduje JSON toho bloku. Odpovídající blok, který nejde kostní moučkou a nebere náhodné ticky, se přeskočí s jedním varováním, protože RDPL nemá způsob, jak ho rozjet.

Sazenice Dynamic Trees zůstávají vždy v Dynamic Trees. Pravidlo, které jednu jmenuje, se přeskočí a log to řekne.

Růst podle šance a podle náhodného ticku potřebuje randomTickSpeed nad 0; na 0 tohoto druhu nic neroste. Sazenice, kterou zasadila generace světa nebo struktura pod pravidlem `time`, začne jen z náhodného ticku, takže při randomTickSpeed 0 čeká, zatímco sazenice, kterou zasadil hráč, roste.

## Šíření květin

*výroba, kořist a obchod*

`<namespace>/flower_spreads/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Když hráč použije kostní moučku na trávu, vyroste vysoká tráva a květiny vlastní pro daný biom. Soubor zde přidá kolem bloku květiny podle tvé volby z libovolného modu, ať moučku použije hráč, nebo dispenzer. Vanilkový růst běží dál, takže tyto květiny přibydou navíc. Bez souboru se nic nemění; balíček, který chce, aby volbu měl hráč, dá položku `config:` do `requires`, jak je popsáno v části Možnosti balíčku.

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Klíč       | Povinný | Hodnota                                                                                          | Výchozí                                                                | Co dělá                                                                                                                                                                                        |
| ---------- | ------- | ------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam řetězců                                                                                   | žádný                                                                  | ID modů, které musí být načtené, nebo možnosti `config:`, jako jinde.                                                                                                                          |
| `on`       | ne      | seznam id bloků, s `meta` (1.12.2) nebo `properties` (1.20.1 a novější) jako ve skupině tvrdosti | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 a novější) | Bloky, na které se kostní moučka použije. Hodí se libovolný blok, který kostní moučka dokáže vypěstovat, třeba plodina.                                                                        |
| `flowers`  | ne      | seznam id bloků, s `meta` nebo `properties`                                                      | žádný                                                                  | Květiny k položení. Blok bez `meta` nebo `properties` položí kterýkoli ze svých stavů.                                                                                                         |
| `oreDict`  | ne      | seznam jmen rud (jen 1.12.2)                                                                     | žádný                                                                  | Každý blok zaregistrovaný pod těmito jmény rud se přidá ke květinám.                                                                                                                           |
| `tag`      | ne      | seznam blokových tagů (1.20.1 a novější)                                                         | žádný                                                                  | Každý blok s těmito tagy se přidá ke květinám.                                                                                                                                                 |
| `everyMod` | ne      | bool                                                                                             | `false`                                                                | `true`: přidá se každá květina každého modu: na 1.12.2 každý květinový blok, na 1.20.1 a novějším tag `minecraft:small_flowers` bez vadnoucí růže. `false`: přidají se jen květiny ze seznamu. |
| `radius`   | ne      | int, 1 až 8                                                                                      | `3`                                                                    | Jak daleko od bloku v kruhu mohou květiny sahat.                                                                                                                                               |
| `count`    | ne      | int, 1 až 64                                                                                     | `4`                                                                    | Nejvíc květin položených na jedno použití kostní moučky.                                                                                                                                       |

Květina jde jen do vzduchu, o jednu výš nad úrovní země použitého bloku, nebo o blok výš či níž, a jen tam, kde se může udržet; nikdy do bloku přímo nad použitým. Seznam květin se čte při každém použití, takže tagy a jména rud, která další mody doplní později, se stále počítají. Soubory se sčítají; použije se první soubor, jehož `on` drží blok. Soubor potřebuje aspoň jedno z `flowers`, `oreDict`, `tag` nebo `everyMod`. Při načtení se zapíše `Loaded N flower spread rule(s)`, a soubor bez registrovaného bloku v `on` nebo bez zdroje květin zapíše chybu a bude ignorován. Na 1.20.1 a novějším soubor s `oreDict` zapíše varování, ať použije `tag`. Je to data na serveru a na klientovi nic nepotřebují.

## Nošení

*výroba, kořist a obchod*

`<namespace>/carries/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Hráč, který se plíží a klikne pravým tlačítkem s prázdnou hlavní rukou, zvedne uvedený blok nebo moba a plížení s pravým klikem na blok ho znovu položí na kliknutou stěnu. Nesený blok si ponechá data své blokové entity a nesený mob všechna svá data entity. Nosič se pohybuje poloviční rychlostí, řádek nad lištou předmětů říká, co nese, a náklad zůstane v datech hráče i po smrti a opětovném připojení.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Klíč                                                                                                    | Povinný | Hodnota                            | Výchozí | Co dělá                                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ------- | ---------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | ne      | seznam id bloků nebo objektů shody | žádný   | Bloky, které lze nést, vanilla nebo z balíčku. Každý záznam se píše jako záznam `blocks` v Těžení žil: id nebo objekt s `block` a `properties`. Blok, který nic nezaregistruje, se přeskočí s řádkem v logu                                                |
| `mobs`                                                                                                  | ne      | seznam ID entit                    | žádný   | Moby, které lze nést, podle ID entity, vanilkové nebo z balíčku. ID, které nic nezaregistruje, se přeskočí s řádkem v logu                                                                                                                                 |
| `onDeath`                                                                                               | ne      | `keep`, `drop`, `release`          | `keep`  | Co se stane s nošeným kusem, když nosič zemře. `keep`: zůstane v datech hráče. `drop`: blok vypadne jako předmět, mob se pustí. `release`: blok se položí na místo, kde hráč zemřel, nebo vypadne jako předmět, pokud je to místo obsazené, a mob se pustí |
| `includeVariants`                                                                                       | ne      | boolean                            | `false` | `true`: moby uvedené v tomto souboru pokryjí i varianty entit, které na nich stojí. `false`: nesou se jen přesná ID                                                                                                                                        |
| `requires`                                                                                              | ne      | seznam řetězců                     | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako u každé definice                                                                                                                                                      |
| `advancement`                                                                                           | ne      | text                               | žádný   | Postup, který hráč musí mít, aby mohl zvednout to, co tento soubor uvádí. Bez něj soubor platí pro všechny                                                                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu               | žádný   | Postavení, které hráč potřebuje, aby mohl zvednout to, co tento soubor uvádí, kontrolované stejně jako zámek receptu. Hráč, který ho nemá, dostane obvyklý řádek odmítnutí                                                                                 |

Jen ID, žádné štítky. Dvoublokové stavby jako dveře, vysoké rostliny a postele nést nejde, stejně jako chráněné bloky a bloky s tvrdostí pod 0. Jezdci moba se při zvednutí shodí, vodítko se zvlášť neřeší a na nosiči se nic nevykresluje. Nesená data se při přechodu na novější verzi hry neopravují a náklad, jehož blok nebo mob už neexistuje, se smaže s chybovým řádkem v logu. Plížící se mob z balíčku s úložným rozhraním se zvedne místo otevření.

## Spárované dveře

*výroba, kořist a obchod*

`<namespace>/paired_doors/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Dveře, které stojí vedle jiných dveří se zrcadlově otočenými panty, se pohybují společně s nimi. Když hráč jedny použije, redstonový signál je změní nebo je mob otevře či zavře, jejich protějšek se otevře nebo zavře stejně, takže dvoje dveře se chovají jako jedny. Bez souboru se nic nemění; balíček, který chce, aby spárování bylo na volbě hráče, dá položku `config:` do `requires`, jak je popsáno pod Možnosti balíčku.

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Klíč             | Povinný | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                                   |
| ---------------- | ------- | -------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | ne      | seznam řetězců                         | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako jinde.                                                                                                                                               |
| `blocks`         | ne      | seznam ID bloků nebo objektů s `block` | žádný   | Dveře, které tohle pravidlo pokrývá. Piš jen ID: stav bloku dveří nese orientaci, panty a stav otevření, ne druh, takže jimi dveře nevyberete. Pravidlo potřebuje `blocks`, `tag` nebo `all`, jinak zapíše chybový řádek a je přeskočeno. |
| `tag`            | ne      | seznam ID štítků bloků                 | žádný   | Štítky bloků, jejichž dveře pravidlo pokrývá. Štítek, který není platným ID štítku, zapíše chybový řádek a je vynechán.                                                                                                                   |
| `all`            | ne      | bool                                   | `false` | `true`: počítají se všechny dveře všech modů, bez seznamu. `false`: počítají se jen dveře ze seznamu.                                                                                                                                     |
| `unlessSneaking` | ne      | bool                                   | `true`  | `true`: hráč v plížení posune jen dveře, které použil. `false`: plížení nic nemění.                                                                                                                                                       |
| `mobs`           | ne      | bool                                   | `false` | `true`: dveře, které změní mob, příkaz nebo kód jiného modu, posunou i svůj protějšek. `false`: zachová se dnešní chování a protějšek se nehne.                                                                                           |

Dvoje dveře se spárují, když protějšek stojí přímo vedle dveří, má zrcadlově otočené panty a stejnou orientaci, pokrývá je stejné pravidlo, je ve stejném stavu otevření, v jakém dveře byly před změnou, a dá se otevřít rukou stejným způsobem. Dveře, které rukou otevřít nejde, například železné, se páří jen s dalšími dveřmi stejného druhu a řídí se redstonem a moby, ale kliknutí rukou je nikdy nepohne. Redstonový signál na kterýchkoli z nich pohne oběma a protějšek, který redstone drží napájený, pár nikdy nezavře. Vše, co není kliknutí hráče ani redstone, se počítá jako změna moba a protějšek ji sleduje jen tehdy, je-li `mobs` pravda. Kliknutí pohne protějškem jen tehdy, když hráč smí použít oboje dveře podle pravidel claimů, a změna redstonem nebo mobem jen tehdy, když obojí dveře patří stejnému vlastníkovi claimu. Falešní hráči pár nikdy nepohnou a padací dvířka a branky nejsou zahrnuty. Načtení zapíše `Loaded N paired door rule(s)` a soubor, který nepojmenuje žádný zaregistrovaný blok ani platný štítek, zapíše chybový řádek a je přeskočen.

## Přeměny pístem

*výroba, kořist a obchod*

`<namespace>/piston_conversions/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Promění blok v jiný, když ho píst vtlačí: blok se posune o jeden krok a usadí se jako nový blok. Položka může také promění vypadlý předmět v jiný, když se posunutý blok přesune na jeho místo. Soubor drží jeden objekt nebo seznam objektů, každý buď s `block`, nebo s `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Klíč                                      | Hodnota                                        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id bloku, nebo objekt s `block` a `properties` | žádný   | Blok, který vtlačení přemění. Id pokryje každý stav toho bloku; objekt s `properties` pokryje jen stavy s těmito hodnotami. Neznámý blok zaloguje řádek a položku přeskočí. Id ve tvaru `namespace:name:meta` z 1.12.2 zaloguje varování a pokryje každý stav bloku. Dej buď `block`, nebo `item`, nikdy obojí. |
| `item`                                    | id předmětu                                    | žádný   | Vypadlý předmět, který vtlačení přemění, jako `namespace:name`, za ním NBT ve složených závorkách, pokud je třeba.                                                                                                                                                                                              |
| `becomes`                                 | id bloku nebo objekt                           | žádný   | Povinné. U `block` na co se blok promění, případně s `[property=value,...]`; vlastnosti, které nejsou uvedeny, zůstanou na výchozích hodnotách bloku. U `item` objekt s klíči `item` a `count` z [Přeměny při výbuchu](#přeměny-při-výbuchu).                                                                   |
| `minHarvestLevel`                         | číslo                                          | žádný   | Jen položky `block`. Vtlačený blok musí vyžadovat aspoň tuto úroveň sběru.                                                                                                                                                                                                                                      |
| `maxPerPush`                              | číslo                                          | `0`     | Nejvíce přeměn, které tato položka provede při jednom vtlačení. `0` znamená bez omezení.                                                                                                                                                                                                                        |
| `when`                                    | objekt                                         | žádný   | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované tam, kde vtlačený blok dosedne.                                                                                                                                                                                                                         |
| `script`, `scriptFile`, `args`, `include` | jako obvykle                                   | žádný   | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Pravdivá hodnota přemění; `false` nebo selhání ponechá vše tak, jak je, a selhání zaloguje jeden řádek.                                                                                                                           |
| `requires`                                | seznam řetězců                                 | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako jinde.                                                                                                                                                                                                                     |

Položky `item` a položky s `maxPerPush`, `when` nebo skriptem běží jen na serveru, takže klient vidí, jak se starý blok pohybuje, a nový, až dosedne.

Přeměnu spustí jen vtlačení: lepivý píst, který blok vtahuje zpět, ho nechá, jak je. Pravidlo s `properties` má přednost před pravidlem pro celý blok a když dvě položky jmenují stejný blok nebo stav, vyhrává ta přečtená jako poslední. Když dvě položky jmenují stejný předmět, vyhrává ta přečtená jako první. Bloky, které píst rozbije místo posunutí, jako květiny, se nepřemění a vypadlý předmět se přemění jen přes položku `item`. Blok ukazuje svůj nový vzhled už během pohybu a svět uložený uprostřed vtlačení si nový blok ponechá. Na serveru, jehož hráči balíček nemají, vidí starý blok, jak se pohybuje, a nový, až dosedne. Každé znovunačtení začíná bez pravidel, takže vyjmutí souboru přeměnu zastaví. Načtení zaloguje `Loaded N piston conversion(s)`, kde N počítá každý celý blok a každý jednotlivý stav bloku, který pravidla pokrývají.

## Přeměny předmětů ve světě

*výroba, kořist a obchod*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Vypadlý předmět se promění v jiný předmět: buď po chvíli ležení v tekutině, nebo ve chvíli, kdy ho poškodí oheň. Každý soubor drží jednu přeměnu.

Soubor `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Soubor `item_in_fluid` s několika vstupy:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Soubor `burn_conversions`:

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Klíč                                      | Typ             | Výchozí    | Co dělá                                                                                                                                                                                                                                                         |
| ----------------------------------------- | --------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id předmětu     | žádný      | Vypadlý předmět, který se přemění, jako `namespace:name`, za ním NBT ve složených závorkách, pokud je třeba. Neznámý předmět zaloguje jeden řádek s názvem souboru a id a soubor se přeskočí. Povinné, pokud není zadáno `inputs`.                              |
| `inputs`                                  | seznam          | žádný      | Jen `item_in_fluid`, místo `item`. Objekty s `item`, `count` (`1`) a `consume` (`true`: předměty se spotřebují; `false`: musí tam jen ležet). Všechny musí ležet ve stejném prostoru bloku.                                                                     |
| `fluid`                                   | název tekutiny  | žádný      | Jen `item_in_fluid`, povinné. Tekutina, ve které musí předmět ležet: `water`, `lava`, jiná tekutina z modu, nebo id jejího bloku. Plynulá i tekoucí tekutina se počítají stejně. Název, který neodpovídá žádné položitelné tekutině, soubor přeskočí.           |
| `fluidConsume`                            | logická hodnota | `false`    | Jen `item_in_fluid`. `true`: přeměna odstraní blok tekutiny.                                                                                                                                                                                                    |
| `ticks`                                   | číslo           | `20` / `0` | U `item_in_fluid` kolik herních ticků (20 za sekundu) musí předmět zůstat v tekutině; opuštění tekutiny počítání začne znovu. U `burn_conversions` jak dlouho musí předmět dostávat poškození ohněm, než se přemění; `0` znamená hned, mezitím mu nic neublíží. |
| `becomes`                                 | objekt          | žádný      | Povinné. Na co se předmět promění, s klíči níže.                                                                                                                                                                                                                |
| `when`                                    | objekt          | žádný      | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované tam, kde předmět leží.                                                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | jako obvykle    | žádný      | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Skript vidí vypadlý předmět jako `entity`. Pravdivá hodnota přemění; `false` nebo selhání ho nechá být a selhání zaloguje jeden řádek.                                            |
| `requires`                                | seznam          | žádný      | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako jinde.                                                                                                                                                                     |

| Klíč `becomes` | Typ         | Výchozí | Co dělá                                                                                                                                                 |
| -------------- | ----------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`         | id předmětu | žádný   | Výsledek jako `namespace:name`, s NBT ve složených závorkách za ním, pokud je potřeba, například `mod:sword{Tier:2}`. Volitelné s `block` nebo `fluid`. |
| `count`        | číslo       | `1`     | Kolik výsledků dá každý vstupní předmět nebo každá sada `inputs`.                                                                                       |
| `block`        | id bloku    | žádný   | Jen `item_in_fluid`. Blok, který zaujme místo tekutiny. Nelze spolu s `fluid`.                                                                          |
| `fluid`        | tekutina    | žádný   | Jen `item_in_fluid`. Tekutina, která zaujme místo původní tekutiny. Nelze spolu s `block`.                                                              |

S `block`, `fluid` nebo `fluidConsume` probíhá jedna přeměna najednou a spotřebuje jeden z každého vstupu, nebo `count` z každého v `inputs`.

Každý předmět v padajícím stacku se promění: 16 písků s `count` 2 dá 32 hliněných kuliček. Výsledek zabere místo vypadlého předmětu a co se do jednoho stacku nevejde, vypadne vedle jako další stacky. Když dva soubory přemění stejný předmět (ve stejné tekutině), vyhrává ten přečtený jako první.

Přeměna ohněm nastane při jakémkoli poškození ohněm: lávou, ohnivým blokem, hořící tekutinou, nebo předmětem, který už hoří. Výsledek nehoří. Leží v lávě nebo ohni nepoškozený, dokud ho někdo nezvedne nebo nezmizí, a zůstává nepoškozený i po uložení a načtení světa. Předmět, kterému oheň neublíží (odolný vůči ohni, například netheritová výbava), se nikdy neproměňuje, protože ani láva, ani ohnivý blok mu neublíží.

Láva zničí předmět během několika ticků, takže soubor `item_in_fluid` pro `lava` potřebuje `ticks` 1, vstup odolný vůči ohni, nebo místo něj přeměnu ohněm.

Čas, který předmět v tekutině strávil, se ukládá spolu s ním. Obě složky se čtou znovu při každém znovunačtení. Načtení zaloguje `Loaded N item in fluid conversion(s)` a `Loaded N burn conversion(s)` pro každou složku, která nějaké obsahuje.

## Chování dispenzerů

*výroba, kořist a obchod*

`<namespace>/dispenser_behaviors/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Určuje, co dispenzer udělá s předmětem. Soubor drží jeden objekt nebo seznam objektů.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Klíč                                      | Typ              | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | text nebo seznam | žádný         | Předměty, které dispenzer zpracovává. Každý je `namespace:name`, za ním NBT ve složených závorkách, pokud je třeba, nebo `#` a tag předmětu. `*` není přijímáno. Neznámý předmět zaloguje jeden řádek.                                                                                                          |
| `food`                                    | logická hodnota  | `false`       | `true`: odpovídají jen předměty jídla a bez `item` odpovídá každý předmět jídla.                                                                                                                                                                                                                                |
| `action`                                  | text             | žádný         | Jedna z akcí níže. Neznámá zaloguje řádek s názvem souboru a položka se přeskočí. Smí chybět, když je zadán skript.                                                                                                                                                                                             |
| `when`                                    | objekt           | žádný         | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované u dispenzeru. Když neprojde, zkusí se další pravidlo pro předmět, pak chování, které předmět měl dřív.                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | jako obvykle     | žádný         | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Skript vidí `world`, `pos`, `facing` (název), `stack` a `rdpl`. Pravdivá hodnota znamená, že předmět zpracoval a sám musí zmenšit stack. `false` nebo `null` spustí `action`. Selhání skriptu nic nezmění a zaloguje jeden řádek. |
| `block`                                   | id bloku         | blok předmětu | Jen `place`. Blok, který se položí před dispenzer, jako `namespace:name`, s `[property=value,...]`, pokud je potřeba. Neznámý blok položku přeskočí.                                                                                                                                                            |
| `entity`                                  | id entity        | žádný         | Jen `shoot`, povinné. Entita, která se vyvolá před dispenzerem. Neznámé id, nebo žádné, položku přeskočí.                                                                                                                                                                                                       |
| `speed`                                   | číslo            | `1.1`         | Jen `shoot`. Jak rychle entita z dispenzeru odletí.                                                                                                                                                                                                                                                             |
| `inaccuracy`                              | číslo            | `6.0`         | Jen `shoot`. Jak daleko se výstřel může odchýlit od přímého směru. `0` letí rovně.                                                                                                                                                                                                                              |
| `requires`                                | seznam           | žádný         | Id modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako jinde.                                                                                                                                                                                                                     |

| Akce    | Co dispenzer udělá                                                                                                                                               |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Vyhodí jeden předmět ven, jako to vanilla dělá u předmětu, pro který nemá chování.                                                                               |
| `place` | Položí blok před sebe, pokud je to místo nahraditelné, například vzduch, a spotřebuje jeden předmět. Jinak předmět vyhodí.                                       |
| `shoot` | Vyvolá entitu před sebou, která letí ve směru, kam dispenzer míří, a spotřebuje jeden předmět.                                                                   |
| `fluid` | Položí před sebe tekutinu, kterou předmět drží, jako plné vědro, a vyprázdněný obal zůstane ve slotu. Bez tekutiny nebo bez nahraditelného místa předmět vyhodí. |
| `none`  | Nedělá nic a stack si ponechá. Dispenzer přehraje zvuk neúspěšného kliknutí.                                                                                     |

Položka nahradí jakékoli chování, které předmět měl, včetně vlastního chování předmětu z balíčku. Když dvě položky odpovídají stejnému zásobníku, vyzkouší se jako první ta přečtená jako poslední. Pravidlo, jehož skript vrátí `false` nebo `null` a nemá `action`, předá řízení dalšímu pravidlu a potom chování, které předmět měl dřív. Pravidla se načtou při startu serveru a každé načtení nejdřív vrátí herní chování, takže vyjmutí souboru ho obnoví. Načtení zaloguje `Loaded N dispenser behavior(s)`.

## Přeměny při výbuchu

*výroba, kořist a obchod*

`<namespace>/explosion_conversions/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Promění blok nebo vypadlý předmět v jiný, když ho zasáhne výbuch. Soubor drží jeden objekt nebo seznam objektů, každý buď s `block`, nebo s `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Klíč                                      | Typ                                            | Výchozí | Co dělá                                                                                                                                                                                                                                      |
| ----------------------------------------- | ---------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id bloku, nebo objekt s `block` a `properties` | žádný   | Blok, který by výbuch rozbil. Id pokryje každý stav toho bloku; objekt s `properties` jen stavy s těmito hodnotami. Neznámý blok zaloguje řádek a položku přeskočí. Dej buď `block`, nebo `item`, nikdy obojí.                               |
| `item`                                    | id předmětu                                    | žádný   | Vypadlý předmět, který výbuch zachytí, jako `namespace:name`, za ním NBT ve složených závorkách, pokud je třeba. Neznámý předmět zaloguje řádek a položku přeskočí.                                                                          |
| `becomes`                                 | id bloku, nebo objekt                          | žádný   | Povinné. U `block` blok, který zůstane na svém místě, jako `namespace:name`, případně s `[property=value,...]`. U `item` objekt s klíči níže.                                                                                                |
| `chance`                                  | číslo                                          | `1.0`   | 0 až 1. Šance, že se každý zachycený blok nebo vypadlý stack přemění.                                                                                                                                                                        |
| `when`                                    | objekt                                         | žádný   | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované u bloku nebo předmětu.                                                                                                                                                               |
| `script`, `scriptFile`, `args`, `include` | jako obvykle                                   | žádný   | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Pravdivá hodnota přemění; `false` nebo selhání ponechá věci tak, jak jsou, a selhání zaloguje jeden řádek. Skript položky předmětu vidí předmět jako `entity`. |
| `requires`                                | seznam                                         | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako jinde.                                                                                                                                                  |

| Klíč `becomes` | Typ         | Výchozí | Co dělá                                                                            |
| -------------- | ----------- | ------- | ---------------------------------------------------------------------------------- |
| `item`         | id předmětu | žádný   | Výsledek jako `namespace:name`, za ním NBT ve složených závorkách, pokud je třeba. |
| `count`        | číslo       | `1`     | Kolik výsledků dá každý vstupní předmět.                                           |

Přeměněný blok se nerozbije a nic nevypadne: stane se novým blokem přímo na svém místě. Pravidlo s `properties` má přednost před pravidlem pro celý blok, a když dvě položky jmenují stejný blok nebo stav, vyhrává ta přečtená jako poslední. Přeměněný předmět zabere místo vypadlého předmětu a výbuch mu neublíží. Každý předmět ve stacku se promění a co se do jednoho stacku nevejde, vypadne vedle jako další stacky. Když dvě položky jmenují stejný předmět, vyhrává ta přečtená jako první. Přeměny provádí jen výbuch na serveru. Každé znovunačtení začíná bez pravidel, takže vyjmutí souboru přeměnu zastaví. Načtení zaloguje `Loaded N explosion conversion(s)`.

## Vkládání kořisti

*výroba, kořist a obchod*

`data/<namespace>/loot_injections/*.json`

Soubor v této složce přidá sady do tabulky kořisti, která už existuje, ať je vanilla nebo modová, a nenahradí ji tak, jak to dělá soubor v `loot_tables/`. Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Vložená sada se přidá až po odebrání z [Odstranění kořisti](#odstranění-kořisti), takže ji odebrání nikdy nevyjme.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Klíč         | Povinný                          | Hodnota                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                          |
| ------------ | -------------------------------- | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | ne                               | seznam řetězců              | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako v každé definici                                                                                                                                                                                                                                            |
| `target`     | ano, pokud není dán `targetType` | řetězec nebo seznam řetězců | žádný   | Tabulky, do kterých soubor přidává. Každé slovo je id tabulky (holé jméno dostane `minecraft:`), `@namespace` pro každou tabulku toho jmenného prostoru, nebo `/regex/`, který musí odpovídat celému `namespace:path`                                                                                                                            |
| `targetType` | ano, pokud není dán `target`     | řetězec                     | žádný   | Zúží tabulky podle druhu: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` a `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) nebo `archaeology` (`archaeology/`). Spolu s `target` musí platit obojí. Jiná hodnota soubor ignoruje |
| `pools`      | ano                              | seznam objektů sad kořisti  | žádný   | Běžné sady tabulky kořisti, psané jako v souboru v `data/<namespace>/loot_tables/`. Každá se přidá do každé tabulky, na kterou soubor míří. Každá vložená sada potřebuje vlastní `name`, protože sada, jejíž jméno už v tabulce je, se zaloguje a přeskočí                                                                                       |
| `where`      | ne                               | objekt                      | žádný   | `dimensions`, `environments`, `seasons`, `biomes` a `structures`. Přidá se jako podmínka ke každé sadě souboru, takže sada se losuje jen na tom místě. Když chybí, platí všude                                                                                                                                                                   |

Jakákoli tabulka kořisti může také používat vlastní podmínku skriptu a funkci skriptu RDPL, ve vložené skupině nebo kdekoli jinde.

Podmínka `rdpl:script` bere klíče [Kdy](08-game-modes.md#kdy) z karty a klíče skriptu, zapsané přímo v podmínce. Hráč je zabiják; jinak se posuzuje ubitá bytost, jinak pozice. Chyba se počítá jako false.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

Podmínka `rdpl:standing` bere `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` a `dietCount`, kontrolované stejně jako u zámku předmětu. Hráč je zabiják, jinak hráč, pro kterého se tabulka losuje, například ten, kdo otevře truhlu. Bez hráče selže.

Podmínka `rdpl:where` bere `dimensions`, `environments`, `seasons`, `biomes` a `structures` a platí, když místo pádu kořisti odpovídá všem uvedeným klíčům. Bez pozice selže klíč, který ji potřebuje, a `dimensions` a `seasons` se kontrolují i tak.

Funkce `rdpl:script` spustí skript nad vypadlým stackem. Vidí `item`, `entity` (ubitou bytost), `player` (zabijáka), `pos` a `rdpl`. Stack předmětů, který vrátí, nahradí drop; `false`, `null` nebo selhání ho ponechá. Vyžaduje `script` nebo `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Obojí přijímá [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

- Nastav `lootInjections` v kategorii `data` na `false`, aby se složka vypnula. Tabulky kořisti jsou serverová data, takže stačí samotný server.
- Klíče `target` a `targetType` fungují stejně v [Odstranění kořisti](#odstranění-kořisti).
- [Funkce a podmínky kořisti, které RDPL přidává](#funkce-a-podmínky-kořisti-které-rdpl-přidává) se dají použít ve vložené sadě.

## Odstranění kořisti

*výroba, kořist a obchod*

`data/<namespace>/loot_removals/*.json`

Soubor v této složce upravuje existující tabulku kořisti, ať vanilla, nebo módovou: odebere z ní záznamy, změní jejich váhu, počet nebo předmět, upraví pool, nebo tabulku vyprázdní, aniž by ji nahradil, jak to dělá soubor v `data/<namespace>/loot_tables/`. Soubor může jmenovat více tabulek pomocí `target` a `targetType` (stejné klíče jako v [Vkládání kořisti](#vkládání-kořisti)) a několik souborů pro tutéž tabulku se použijí všechny.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Klíč         | Typ                                                      | Význam                                                                                                                                                                                                                           |
| ------------ | -------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | seznam řetězců                                           | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                         |
| `target`     | řetězec nebo seznam řetězců                              | Tabulky, které soubor upravuje: id tabulky (holé jméno dostane `minecraft:`), `@namespace` pro každou tabulku tohoto jmenného prostoru, nebo `/regex/` porovnaný s celým `namespace:path`. Povinné, pokud není dán `targetType`. |
| `targetType` | řetězec                                                  | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` nebo `archaeology`: jen tabulky tohoto druhu. Spolu s `target` musí platit obě. Jiná hodnota soubor ignoruje.                                                            |
| `clear`      | logická hodnota, výchozí `false`                         | `true`: odstraní všechny pooly. Tabulka zůstane prázdná a ostatní klíče se ignorují. `false`: pooly se ponechají tak, jak jsou napsány.                                                                                          |
| `entries`    | pole `{pool, entry}` nebo `{pool, item nebo entry, set}` | `{pool, entry}` odstraní položku `entry` z poolu `pool`. Objekt se `set` místo toho upravuje položky, viz níže.                                                                                                                  |
| `items`      | pole id předmětů nebo objektů předmětů                   | Odstraní každý záznam tohoto předmětu ve všech poolech, i uvnitř `alternatives`, `group` a `sequence`. Objekt testuje předmět přesněji, viz níže.                                                                                |
| `pools`      | pole objektů                                             | Mění pool na místě, viz níže.                                                                                                                                                                                                    |
| `replace`    | objekt, id předmětu na id předmětu                       | Každá položka prvního předmětu ve všech poolech dostane místo něj druhý předmět. Váha, kvalita, funkce a podmínky zůstanou.                                                                                                      |

Objekt v `items` má tyto klíče a položka, která žádný z nich netestuje, se ignoruje:

| Klíč                   | Hodnota                 | Co testuje                                                                                                                                                  |
| ---------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | id předmětu             | Předmět je tento                                                                                                                                            |
| `enchanted`, `damaged` | logická hodnota         | Kus je, nebo není, očarovaný nebo poškozený                                                                                                                 |
| `nbt` nebo `component` | objekt nebo řetězec NBT | Kus nese tyto tagy jako částečnou shodu NBT. `component` je alias `nbt`: na této verzi znamenají oba klíče totéž, a když jsou dané oba, položka se ignoruje |
| `allOf`, `anyOf`       | neprázdný seznam tvarů  | Platí všechny, nebo alespoň jeden tvar. Tvar je id předmětu, nebo objekt s těmito klíči                                                                     |
| `not`                  | tvar předmětu           | Tvar neplatí                                                                                                                                                |

Objekt `entries` s `set` mění položky, které najde, a nic neodstraňuje. Potřebuje právě jeden z klíčů `item` (každá položka daného předmětu) nebo `entry` (položka tohoto jména). `pool` je nepovinný, když chybí, platí všechny pooly:

| Klíč (uvnitř `set`) | Hodnota                         | Co dělá                                                                                                       |
| ------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `weight`            | celé číslo, 0 až 1000000        | Váha položky                                                                                                  |
| `quality`           | celé číslo, -1000000 až 1000000 | Kvalita položky                                                                                               |
| `count`             | číslo, nebo `{min, max}`        | Funkce `set_count` přidaná za vlastní funkce položky. Položka, která není předmětová, ji ignoruje s varováním |

Objekt `pools` potřebuje `pool` a aspoň jeden z ostatních klíčů:

| Klíč         | Hodnota                  | Co dělá                                                         |
| ------------ | ------------------------ | --------------------------------------------------------------- |
| `pool`       | jméno poolu              | Pool, který se mění, hledaný stejně jako u `entries`            |
| `rolls`      | číslo, nebo `{min, max}` | Nahradí počet losování poolu                                    |
| `bonusRolls` | číslo, nebo `{min, max}` | Nahradí bonusová losování poolu                                 |
| `conditions` | seznam podmínek kořisti  | Nahradí každou podmínku poolu, takže `[]` ponechá žádnou        |
| `functions`  | seznam funkcí kořisti    | Přidá se za vlastní funkce poolu, za funkce každé položky poolu |

- `pool` se nejdřív páruje s jménem poolu. Když žádný pool takové jméno nemá, `main` znamená první pool a `pool<N>` pool na indexu N, počítáno od 0.
- Záznamy nemají jména, takže `entry` se páruje s tím, co záznam dává: ID předmětu, ID tagu nebo ID tabulky kořisti. Balíček, který záznam pojmenovává vlastním `entryName`, musí místo toho použít ID předmětu.
- Holé id v `items` ignoruje funkce položky, takže ji odstraní bez ohledu na počet, poškození nebo NBT, které by dala. Objekt v `items`, který testuje `enchanted`, `damaged` nebo `nbt`, může posoudit jen kus, který tabulka losuje, takže odstraní odpovídající kusy z toho, co tabulka dá, místo aby odstranil položku. Záznam `tag`, který by předmět dal, zůstane, takže tag pojmenuj v `entry`.
- `replace` zachová funkce každé položky.
- V jednom souboru je pořadí: odstranění z `entries`, pak `items`, `replace`, `entries` s `set` a nakonec `pools`.
- Záznam `alternatives`, `group` nebo `sequence`, který zůstane bez potomků, se také odstraní.
- Odstraňování běží před `loot_injections`, takže přidaný pool se nikdy neodstraní. Mod, který do tabulky přidá až po RDPL, si zachová, co přidal.
- Pool, záznam nebo předmět, který nic nenajde, je v `rdpl.log` varování, takže balíček dál funguje, i když mod odeberete.
- `lootRemovals` nastavené na `false` v configu je vypne. Tabulky kořisti jsou serverová data, takže stačí server.
- Tabulka nemůže odebrat to, co mob upustí ze svého vybavení (lučiště nebo meč kostlivce); [Kořist mobů](#kořist-mobů) odebírá podle předmětu bez ohledu na zdroj.

## Funkce a podmínky kořisti, které RDPL přidává

*výroba, kořist a obchod*

Kromě vanilla funkcí a podmínek kořisti přidává RDPL další dvě, použitelné v tabulce v `data/<namespace>/loot_tables/` nebo v sadě souboru `loot_injections/` či `loot_removals/`.

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| Název                       | Klíč                                    | Hodnota                               | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------- | --------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`                               | objekt id popisku na logickou hodnotu | Funkce kořisti. `true` ukáže tu část popisku předmětu, `false` ji skryje změnou jeho `HideFlags`. Id jsou `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` a `minecraft:jukebox_playable`, které sdílejí jeden příznak. Jiné id se ignoruje s varováním |
| `slots`                     | objekt názvu slotu na predikát předmětu | objekt                                | Člen `predicate` podmínky `entity_properties`. Splní se, když pro každý uvedený název slotu aspoň jeden slot s tímto názvem drží předmět odpovídající predikátu. Neznámý nebo nepodporovaný název slotu způsobí, že se tabulka nenačte                                                                                                                                                                                             |

## Krmiva k rozmnožování

*tvorové a nebezpečí*

`<namespace>/breeding/*.json`

Název souboru si zvolíte sami, čte se jen složka a více souborů se skládá.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Klíč         | Povinné | Hodnota            | Výchozí | Co dělá                                                              |
| ------------ | ------- | ------------------ | ------- | -------------------------------------------------------------------- |
| `entity`     | ano     | id entity          | žádný   | Zvíře podle přesného id. Podtřídy se nepárují                        |
| `items`      | ano     | seznam id předmětů | žádný   | Krmiva                                                               |
| `temptSpeed` | ne      | číslo              | `1.0`   | Jak rychle zvíře jde za hráčem, který drží některý z těchto předmětů |

Tato krmiva se přidají k tomu, co zvíře už přijímá. Krmí ho stejně jako jeho vlastní potrava: pravý klik dá dospělé zvíře do lásky a urychlí mládě. Koně, osli, muly a lamy musí být ochočení a dospělí, jako u zlaté mrkve, a krmivo hříbě neléčí ani neroste. Zvíře, které už následuje svou vlastní potravu, následuje i hráče, který drží tyto předměty, a to rychlostí `temptSpeed`; ostatní nezačnou následovat. Modované zvíře funguje podle svého id, pokud jeho vlastní třída sama rozhoduje o své potravě.

## Kořist mobů

*výroba, kořist a obchod*

`<namespace>/mob_drops/*.json`

Soubor v této složce mění, co pojmenovaní moby padají při smrti: bere předměty z dropů, ať se tam dostaly jakkoli (tabulkou kořisti nebo nošeným a drženým vybavením), a přidává stohy, volitelně podle toho, co drží zabiják nebo jaké poškození mob zabilo. Funguje na jakémkoli mobu, vanilla nebo z jiného modu, což `dropChance` u varianty entity nedokáže. Několik souborů se skládá. Nejdřív proběhnou všechna odebrání, pak každé přidání v pořadí souborů, takže kontrola `unlessDropped` vidí přidání před sebou.

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

Soubor může jeden drop vyměnit za jiný a přidání může záviset na dropu, který už tam je, dát zkušenosti, nebo chtít Štěstí zabijáka:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Soubor moba může posoudit moba skriptem `when` a přidání může spustit vlastní skript s argumentem a sdíleným include:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Klíč                                                                                                           | Povinné                         | Hodnota                                     | Výchozí   | Co dělá                                                                                                                                                                                                                                |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------- | ------------------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | ano                             | seznam ID entit nebo druhů                  |           | Moby, na které soubor platí, podle ID z registru nebo podle druhu (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                             |
| `strip`                                                                                                        | ne                              | seznam ID předmětů nebo `#tag`              | žádný     | Odebráno z dropů těchto mobů                                                                                                                                                                                                           |
| `stripTagged`                                                                                                  | ne                              | logická hodnota                             | `false`   | `true`: stack s NBT jiným než poškození (začarovaný, pojmenovaný) se odstraní z dropů, stejně jako `strip`. `false`: ponechá se                                                                                                        |
| `except`                                                                                                       | ne                              | seznam názvů entit, druhů, týmů nebo štítků | žádný     | Moby, které soubor vynechá, i když je `entities` uvádí, ve stejných podobách                                                                                                                                                           |
| `requires`                                                                                                     | ne                              | seznam řetězců                              | žádné     | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                               |
| `includeVariants`                                                                                              | ne                              | boolean                                     | `false`   | `true`: varianta entity se počítá také jako entita, na které je založena, takže varianta `minecraft:zombie` dostane pravidlo uvedené pro zombie. `false`: počítá se jen přesné id                                                      |
| `replace`                                                                                                      | ne                              | objekt, id předmětu na id předmětu          | žádný     | Každý drop prvního předmětu se změní na druhý předmět, zachová počet, ale ne NBT původního stohu. Běží po `strip` a před `adds`. Soubor jen s `replace` je platný                                                                      |
| `when`                                                                                                         | ne                              | objekt                                      | žádný     | Posuzuje moba tam, kde stojí: klíče světa jako u `where`, plus `script`, který vidí moba jako `entity`. Klíče, které potřebují hráče, jako `advancement` nebo postavení, se u moba nekontrolují. Moba, který neprojde, soubor přeskočí |
| `ranks`                                                                                                        | ne                              | seznam názvů hodností                       | libovolná | Soubor platí jen pro moba z jedné z těchto [hodností](05-creatures-and-hazards.md#hodnosti-mobů). Pokud chybí, platí pro každého moba, s hodností nebo bez ní                                                                          |
| `where`                                                                                                        | ne                              | objekt                                      | žádný     | `dimensions`, `environments`, `seasons`, `biomes` a `structures`, kontrolované u moba. Pokud chybí, platí všude. Povoleno také v přidání                                                                                               |
| `adds`                                                                                                         | ne                              | seznam objektů                              | žádný     | Stohy přidané do dropů                                                                                                                                                                                                                 |
| `adds[].item`                                                                                                  | ano, pokud nejde o `experience` | ID předmětu                                 |           | Co se přidává                                                                                                                                                                                                                          |
| `adds[].count`                                                                                                 | ne                              | celé číslo, nebo `{min, max}`               | `1`       | Velikost stohu                                                                                                                                                                                                                         |
| `adds[].chance`                                                                                                | ne                              | číslo od 0 do 1                             | `1.0`     | Losuje se jednou za zabití                                                                                                                                                                                                             |
| `adds[].killerHolds`                                                                                           | ne                              | seznam ID předmětů nebo `#tag`              | žádný     | Hlavní ruka zabijáka drží jeden z těchto                                                                                                                                                                                               |
| `adds[].damageTypes`                                                                                           | ne                              | seznam ID typů poškození                    | žádný     | Zabíjející poškození je jedno z těchto. Název bez jmenného prostoru znamená `minecraft:`, takže `fireworks` je poškození ohňostrojem a typy poškození z modů se také shodují                                                           |
| `adds[].requireAll`                                                                                            | ne                              | boolean                                     | `false`   | `true`: musí platit každá zadaná podmínka. `false`: stačí jedno z `killerHolds` nebo `damageTypes`. Pokud nic nezadáno, přidání platí vždy                                                                                             |
| `adds[].unlessDropped`                                                                                         | ne                              | seznam ID předmětů nebo `#tag`              | žádný     | Přidání se přeskočí, pokud dropy (i s dřívějšími přidáními) už některý z nich obsahují                                                                                                                                                 |
| `adds[].killerWears`                                                                                           | ne                              | seznam ID předmětů nebo `#tag`              | žádný     | Zabiják, hráč, má jeden z těchto předmětů v slotu brnění nebo ve slotu Curios. Přidává se k `killerHolds`: musí platit obojí                                                                                                           |
| `adds[].advancement`                                                                                           | ne                              | `namespace:path`                            | žádný     | Přidání platí jen tehdy, když moba zabil hráč a má tento postup                                                                                                                                                                        |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne                              | jako u zámku receptu                        | žádný     | Postavení, které hráč, jenž zabil, potřebuje, kontrolované stejně jako zámek receptu. Zabití čímkoli jiným než hráčem takovou podmínku nikdy nesplní                                                                                   |
| `adds[].ifDropped`                                                                                             | ne                              | seznam ID předmětů                          | žádný     | Přidání platí jen tehdy, když dropy (i s dřívějšími přidáními) obsahují aspoň jeden z těchto                                                                                                                                           |
| `adds[].experience`                                                                                            | ne                              | číslo, nebo `low-high`                      | žádný     | Zkušenostní koule vzniklé u moba, když přidání platí, losované rovnoměrně v rozsahu. Bez `item` přidání dává jen zkušenosti. `chance`, podmínky zabití a `runs` platí jako u předmětu. `count` a `looting` mění jen předmět            |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | ne                              | desetinné číslo                             | žádný     | Hodnota atributu Štěstí zabíjejícího hráče musí být alespoň, nebo nejvýše taková. Zabití čímkoli jiným než hráčem takovou podmínku nikdy nesplní                                                                                       |
| `adds[].runs`                                                                                                  | ne                              | id funkce                                   | žádný     | Funkce, která se spustí pokaždé, když přidání platí, jako hráč, který zabil, nebo u moba, pokud ho nezabil hráč                                                                                                                        |
| `adds[].script`                                                                                                | ne                              | text                                        | žádný     | Vložený text skriptu místo `adds[].scriptFile`, nikdy obojí. Vidí `entity`, moba, a vedle něj `drops`. Vrátí-li `"cancel"`, vymaže dropy moba                                                                                          |
| `adds[].scriptFile`                                                                                            | ne                              | `scripts/<name>.js`                         | žádný     | Soubor skriptu spuštěný stejně jako `adds[].script`, místo něj                                                                                                                                                                         |
| `adds[].args`                                                                                                  | ne                              | objekt                                      | žádný     | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                              |
| `adds[].include`                                                                                               | ne                              | `scripts/<name>.js` nebo seznam těchto      | žádný     | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                 |
| `adds[].looting`                                                                                               | ne                              | int                                         | `0`       | Dodatečné předměty přidané za každou úroveň Looting na zbrani zabijáka                                                                                                                                                                 |
| `adds[].playerOnly`                                                                                            | ne                              | boolean                                     | `false`   | `true`: přidání platí jen tehdy, když moba zabil hráč, takže zabití příkazem `/kill`, ohněm nebo jiným mobem nepřidá nic                                                                                                               |

Moby odhazují nošené a držené vybavení jen tehdy, když je zabil hráč, nebo když je šance dropu předmětu vyšší než 1, takže odebrání vybavení se ukáže jen při takovém zabití. `mobDrops` v kategorii `data` v configu složku vypne. Dropy jsou serverová data, takže stačí server.

Soubor může mít také vlastní `script` nebo `scriptFile`, který běží po odebráních a přidáních. Skript v něm, který vrátí `"cancel"`, smaže všechny dropy toho moba. Celý kontrakt skriptů je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

## Kořist hráčů

*výroba, kořist a obchod*

`<namespace>/player_loot/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Hra nedává hráčům žádnou vlastní tabulku kořisti: smrt odhodí jen inventář a neexistuje název tabulky, který by balíček mohl přepsat. RDPL ji přidává, losuje se, když hráč zemře:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Záznam může být jen skript bez tabulky a dostane své argumenty a include jako každý jiný skript:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Klíč                  | Povinný       | Hodnota                                | Výchozí | Co dělá                                                                                                                                                          |
| --------------------- | ------------- | -------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `table`               | ne, u skriptu | název tabulky                          |         | Tabulka kořisti, která se losuje, když hráč zemře                                                                                                                |
| `mode`                | ne            | `add` nebo `replace`                   | `add`   | Zda se předměty z tabulky přidají k inventáři, nebo zaujmou jeho místo                                                                                           |
| `rollOnKeepInventory` | ne            | boolean                                | `false` | Zda se tabulka vůbec losuje při smrti, při které se inventář zachoval. `true`: losuje se. `false`: nelosuje se                                                   |
| `script`              | ne            | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Vidí hráče, který zemřel, jako `entity`, a vedle něj `drops`. Vrátí-li `"cancel"`, vymaže dropy té smrti   |
| `scriptFile`          | ne            | `scripts/<name>.js`                    | žádný   | Soubor skriptu spuštěný stejně jako `script`, místo něj                                                                                                          |
| `args`                | ne            | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                        |
| `include`             | ne            | `scripts/<name>.js` nebo seznam těchto | žádný   | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                           |
| `when`                | ne            | objekt                                 | žádný   | Posuzuje hráče, který zemřel: stejné klíče jako `when` karty, plus `script`, který vidí zemřelého hráče jako `player`. Když neprojde, záznam se zadrží           |
| `dropLoose`           | ne            | boolean                                | `false` | Zda se předměty dají přímo na zem místo přidání k dropům ze smrti. `true`: dají se. `false`: přidají se k dropům ze smrti                                        |
| `where`               | ne            | objekt                                 | žádný   | `dimensions`, `environments`, `seasons`, `biomes` a `structures`, jako u podmínky `rdpl:where` níže, kontrolované tam, kde hráč zemřel. Pokud chybí, platí všude |

`add` odhodí předměty z tabulky vedle inventáře, což se hodí pro odměny za zabití. `replace` inventář zahodí a odhodí jen to, co tabulka vylosuje, ale nikdy nezahodí [předmět vázaný k duši](#předměty-vázané-k-duši).

Při `rollOnKeepInventory` nastaveném na `false` se při smrtech pod `keepInventory` (a při smrtech ve spectatoru, které inventář vždy zachovají) nelosuje nic. Nastavení na `true` způsobí, že smrt zůstane na světech s ponechaným inventářem nákladná.

Více souborů se sčítá, každý se vyhodnocuje sám za sebe. Pokud je kterákoli platná položka `replace`, inventář se před losováním jednou vyprázdní, takže položka `add` vedle ní se přesto uplatní.

Tabulka je obyčejná tabulka kořisti hledaná podle názvu: může ležet v balíčku jako `loot_tables/entities/player.json`, být jakákoli vanilla nebo módová tabulka a dosáhnout na ni mohou `loot_injections`. Kontext kořisti: umírající hráč je okradená entita, zabiják (je-li nějaký) je zabíjející hráč a zdroj poškození je nastaven, takže `killed_by_player`, `entity_properties`, `random_chance_with_looting` a ostatní se chovají normálně.

Jedna funkce kořisti je vlastní funkcí RDPL a lze ji použít v jakékoli tabulce s okradenou entitou: `rdpl:killed_name` pojmenuje odhozený předmět po oběti. `format` určuje zobrazený název (`%s` je oběť, ve výchozím stavu jen její jméno) a `tag` místo toho zapíše prosté jméno do řetězcového klíče NBT pro předměty, které si ho čtou samy.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Módy s hroby.** Vylosované předměty se připojí k obvyklým dropům ze smrti dřív, než je přečte kterýkoli mód s hroby, takže skončí v hrobě se vším ostatním (`replace` dá do hrobu místo inventáře obsah tabulky). Žádné nastavení není třeba.

`dropLoose` obchází seznam dropů úplně: předměty se umístí přímo do světa, takže je módy s hroby nikdy nevidí; inventář jde do hrobu, předměty z tabulky leží na zemi pro zabijáka. Použij to pro kořist, která patří zabijákovi, ne hrobu oběti. Bez módu s hroby to mění málo. Upozornění: předměty existují dřív, než by cokoli dál po proudu mohlo dropy zrušit, takže položky, které nesmějí přežít zrušenou smrt, by to měly mít vypnuté.

Záznam se skriptem běží po své tabulce, pokud nějakou má, a skript, který vrátí `"cancel"`, vymaže dropy té smrti, stejně jako u dropu moba. Celá smlouva skriptu je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

Nastavením `playerLoot` v kategorii `data` konfigurace na `false` složku úplně vypneš.

## Předměty vázané k duši

*craft, kořist a obchod*

`<namespace>/soulbound/*.json`

Název souboru si zvol libovolný, čte se jen složka a více souborů se skládá. Každý soubor udělá jednu značku: v souboru musí být právě jeden z klíčů `enchantment`, `items` nebo `nbt`, a soubor bez něj nebo s více z nich se zapíše do logu a přeskočí. Označený stack zůstane hráči i přes smrt a oživení, podle klíčů níže.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Klíč                                                                        | Povinný      | Hodnota                      | Výchozí                                           | Co dělá                                                                                                                                                                                                                                             |
| --------------------------------------------------------------------------- | ------------ | ---------------------------- | ------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`                                                               | jeden ze tří | id enchantu                  |                                                   | Libovolný registrovaný enchant: z packu, vanilla nebo z modu jiného autora. Stack s ním na úrovni 1 a výš se označí. Neznámé id se jednou zapíše do logu a soubor se při použití přeskočí                                                           |
| `items`                                                                     | jeden ze tří | seznam id předmětů           |                                                   | Označí tyto předměty bez ohledu na tagy. Na 1.12.2 fungují za id `:meta` a `:*`, jako u `tooltips`; na novějších verzích holé id                                                                                                                    |
| `nbt`                                                                       | jeden ze tří | název tagu                   |                                                   | Označí stack, jehož vlastní kořenový tag (na 1.21 a novějších jeho vlastní data) drží tuto logickou hodnotu jako true                                                                                                                               |
| `loseChance`                                                                | ne           | 0 až 1                       | `0`                                               | Šance při každé smrti, že značka zmizí: jedna úroveň u `enchantment` (poslední úroveň enchant odstraní), příznak u `nbt`. Značky `items` se ztratit nedají, takže klíč se tam ignoruje s řádkem v logu. 0 nikdy, 1 vždy, mezi tím se nezaokrouhluje |
| `rollOnKeepInventory`                                                       | ne           | boolean                      | `false`                                           | Zda se šance losuje i při smrti, která inventář zachovala (pravidlo keepInventory nebo divák). `true`: losuje se. `false`: nelosuje se. Stejný název a výchozí hodnota jako u `player_loot`                                                         |
| `graves`                                                                    | ne           | `player` nebo `grave`        | `player`                                          | `player`: předmět se na začátku smrti vytáhne, takže ho nevidí žádný mod hrobů ani seznam dropů. `grave`: jde spolu s dropy; mod hrobů, který ho vezme, si ho ponechá, jinak se hráči vrátí při oživení                                             |
| `loseFirst`                                                                 | ne           | boolean                      | `false`                                           | `false`: předmět se vrátí při této smrti a přijde bez značky. `true`: nejdřív přijde losování a předmět, který ztratil celou značku, dropne jako každý jiný                                                                                         |
| `keepVanishing`                                                             | ne           | boolean                      | `false`                                           | `false`: předmět s Kletbou zmizení se pořád ztratí, jako ve vanille. `true`: vyhrává značka                                                                                                                                                         |
| `baubles`                                                                   | ne           | boolean                      | `false`                                           | `true`: označený předmět nošený ve slotu Curios se také zachová a při respawnu se vrátí do stejného slotu, je-li volný. Na této verzi jsou sloty Curios, které 1.12.2 nazývá Baubles. Potřebuje Curios; bez něj klíč nedělá nic                     |
| `tooltip`                                                                   | ne           | klíč jazyka nebo prostý text | `rdpl.tooltip.soulbound` (čte se „Vázáno k duši“) | Zobrazený řádek. Prázdný řetězec nezobrazí nic. Klíč jazyka, pokud ho načtený jazykový soubor má, jinak prostý text, jako u `tooltips`                                                                                                              |
| `advancement`                                                               | ne           | `namespace:path`             | žádný                                             | Postup, který umírající hráč potřebuje, aby tato značka něco zachovala. Bez něj se značka na tohoto hráče neuplatní                                                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne           | jako u zámku receptu         | žádný                                             | Postavení, které umírající hráč potřebuje, aby tato značka něco zachovala, kontrolované jako u zámku receptu. `tag` bere jeden název nebo seznam. Značka, která se na hráče neuplatní, na té smrti nic neoznačí                                     |

Více značek na jednom stacku: označen je, když sedí kterýkoli záznam. `graves` je `player`, pokud tak říká kterýkoli odpovídající záznam. Každý odpovídající záznam `enchantment` nebo `nbt` losuje vlastní šanci a každý různý neprázdný `tooltip` zobrazí jeden řádek.

**Při smrti.** Označený předmět se vytáhne z inventáře na začátku smrti, dřív než na něj sáhne jakýkoli jiný mod nebo seznam dropů. V režimu `player` zůstane mimo dropy, takže ho žádný mod hrobů neuvidí, a při oživení se vrátí hráči. V režimu `grave` jde spolu s dropy: mod hrobů, který ho vezme, si ho ponechá, jinak se vrátí při oživení. Pokud smrt zruší jiný mod, jako efekt podobný totemu, všechny vytažené předměty se vrátí do inventáře.

**keepInventory a divák.** Vanilla zachová celý inventář při takových smrtích, takže se nic nevytahuje. Šance se losuje jen tehdy, když je `rollOnKeepInventory` true, stejné pravidlo jako u `player_loot`.

**Nahrazení.** Tabulka `player_loot` v režimu `replace` nikdy nezahodí předmět vázaný k duši.

**Kletba zmizení.** Vanilla zničí prokletý předmět při smrti hráče, ještě než vznikne jakýkoli drop. Předmět s touto kletbou proto při `keepVanishing` true vždy jde režimem `player`. Při `keepVanishing` false zmizí jako ve vanille.

**Co to nezasáhne.** Čte se jen vanilla inventář. Předměty v slotech Curios a dalších slotech modů tahle funkce nedosáhne.

**Konfigurace.** Nastav `soulbound` v kategorii `data` konfigurace na `false` a funkce se vypne: žádný soubor se nečte, žádný předmět se neuchovává a tooltip se nekreslí. Označování funguje samo na serveru s vanilla klienty. Tooltip je vypnutý, když je `vanillaClients` nastaven na `true`, a potřebuje mod na klientovi.

## Pestrost jídla

*výroba, kořist a obchod*

`<namespace>/diets/*.json`

Název souboru si zvolíš sám, čte se jen složka a platí jen jeden soubor: když jich je víc, použije se první načtený a ostatní se zapíšou do logu a ignorují.

Běžně jídlo sytí stejně, ať ho jíš kolikrát chceš. Soubor tady způsobí, že jídlo, které je už mezi nedávnými jídly hráče, sytí méně, a pestrý jídelníček sytí více. Bez souboru se nic nemění a nic se nesleduje.

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Klíč          | Povinný | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------- | ------- | -------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | ne      | int ≥ 1                                | `10`    | Kolik jídel si každý hráč pamatuje; nejstarší se zapomene první                                                                                                                                                                                                                                                                                                                                                   |
| `repeat`      | ne      | seznam float ≥ 0                       | `[1.0]` | Násobitel pro 1., 2., 3. případ, kdy je totéž jídlo mezi zapamatovanými jídly; poslední položka se opakuje                                                                                                                                                                                                                                                                                                        |
| `variety`     | ne      | seznam objektů                         | žádné   | Každý objekt má `distinct` (int ≥ 1) a `multiplier` (float ≥ 0): jakmile zapamatovaná jídla obsahují tolik různých druhů, přírůstek se vynásobí číslem `multiplier`                                                                                                                                                                                                                                               |
| `groups`      | ne      | seznam textů                           | žádné   | ID předmětů nebo značky předmětů s úvodním `#`; jídlo odpovídající položce se počítá jako ta položka, takže jedna značka je jedno jídlo; platí první shoda                                                                                                                                                                                                                                                        |
| `exempt`      | ne      | seznam textů                           | žádné   | ID předmětů nebo značky předmětů s úvodním `#`; jídlo odpovídající položce se nechá být: nepamatuje se, nepočítá se a jeho přínos se nikdy nemění. Má přednost před `groups`                                                                                                                                                                                                                                      |
| `effects`     | ne      | seznam objektů                         | žádné   | Uvnitř objektu `variety`: efekty lektvarů udělené po každém jídle, dokud je tento stupeň nejvyšší, jakého hráč dosáhl. Každý má `potion`, `duration` v tikech (výchozí `1200`), `amplifier`, `ambient` a `showParticles` (výchozí `false`)                                                                                                                                                                        |
| `runs`        | ne      | ID funkce                              | žádné   | Uvnitř objektu `variety`: funkce spuštěná jako hráč při jídle, které ho zvedne do tohoto stupně zespodu, jednou za každé překročení                                                                                                                                                                                                                                                                               |
| `script`      | ne      | text                                   | žádné   | Uvnitř objektu `variety`: vložený text skriptu, spuštěný s `runs` při tomtéž jídle, jednou za přechod. Nikdy se `scriptFile` ve stejném stupni                                                                                                                                                                                                                                                                    |
| `scriptFile`  | ne      | `scripts/<name>.js`                    | žádné   | Uvnitř objektu `variety`: soubor skriptu spuštěný stejně jako `script`                                                                                                                                                                                                                                                                                                                                            |
| `args`        | ne      | objekt                                 | žádné   | Uvnitř objektu `variety`: hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                                                                                                                                                                               |
| `include`     | ne      | `scripts/<name>.js` nebo seznam těchto | žádné   | Uvnitř objektu `variety`: soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                                                                                                                                                                  |
| `keepOnDeath` | ne      | objekt                                 | žádné   | Po respawnu po smrti dostane nový hráč hlad a sytost starého hráče, každé omezené rozsahem `hunger` a `saturation`, tedy dvojicí `[min, max]` v mezích 0 až 20, která má výchozí hodnotu `[0, 20]`. Bez tohoto klíče zůstává vanilkové vynulování. Soubor, který obsahuje jen tento klíč, není soubor stravy: nenastaví stravu a nepočítá se jako ten jeden soubor stravy. Platí první soubor, který klíč nastaví |
| `tooltip`     | ne      | true nebo false                        | `false` | `true`: každé jídlo ukáže v popisku navíc jeden řádek: zda ho hráč kdy snědl, nikdy nesnědl, nebo se nepočítá. Potřebuje balíček i na klientovi. `false`: popisky jídel zůstanou beze změny                                                                                                                                                                                                                       |
| `messages`    | ne      | objekt                                 | —       | Řádek na akčním panelu po jídle: `repeat` při násobiteli opakování pod 1, `variety` nad 1; text, klíč jazyka nebo `""`; výchozí `rdpl.diet.*`                                                                                                                                                                                                                                                                     |

Chybná hodnota zapíše jednu chybu s názvem souboru a celý soubor se přeskočí. Neexistující lektvar se při udělení efektu přeskočí. `runs` se spustí znovu, pokud jídla vypadnou z paměti, hráč klesne pod stupeň a znovu ho dosáhne. Položka `exempt`, které nic neodpovídá, zapíše jedno varování s názvem souboru a položky a přeskočí se jen ona; zbytek souboru se načte.

Všude, kde se čte podmínka týmu nebo skóre, například v `when` karty, v bráně nebo v odměně za získaná srdce, funguje vedle ní i `dietAtLeast` (int ≥ 1): platí, dokud zapamatovaná jídla hráče obsahují alespoň tolik různých jídel, po použití `groups`. Přidej `"dietCount": "lifetime"` vedle něj, aby počítal každé různé jídlo, které hráč kdy snědl, místo jen zapamatovaných jídel; `"dietCount": "memory"` je výchozí a původní chování. Bez souboru Pestrost jídla není nikdy splněna a log zapíše jednu chybu.

Když hráč dojí, hlad a sytost, které jídlo skutečně doplnilo (po vanilkovém stropu), se vynásobí jedním číslem: položkou `repeat` podle toho, kolikrát už jídlo mezi zapamatovanými jídly je (žádné je 1. položka), krát stupeň `variety` s největším dosaženým `distinct`, ať stojí v souboru kdekoli. `distinct` počítá různá jídla mezi zapamatovanými včetně právě snězeného, po oříznutí seznamu na `memory`. Přírůstek hladu se zaokrouhlí na celé půlikony hladu a nová úroveň hladu zůstane mezi 0 a 20; sytost se škáluje stejně a nikdy nevystoupí nad novou úroveň hladu. U příkladu výše druhé jablko v řadě doplní polovinu a čtvrté různé jídlo v paměti 1,25krát tolik.

Počítá se každé jídlo, vanilkové, z modu i z balíčku, včetně toho nastaveného přes `overrides`. Jídlo, které dává 1 nebo více bodů hladu, se vždy pamatuje, i když je hráč už plný a nic se nedoplní, takže zlaté jablko snědené při plném hladu se počítá. Jídlo, které nedává žádné body hladu, se počítá jen tehdy, když jídlo zvedne hlad nebo sytost; lektvary a mléko se nikdy nepočítají. Dort a vše, co se nejí použitím předmětu, se netýká. Jídla se ukládají u každého hráče a přežijí smrt i restart.

Vedle zapamatovaných jídel má každý hráč ještě seznam za celý život: každé různé jídlo, které hráč kdy snědl, s aplikovanými `groups` a `exempt`, nikdy neořezaný podle `memory`. Přežije smrt i restart. Hráč, jehož uložená data jsou starší než tento seznam, ho dostane jednou naplněný ze zapamatovaných jídel. Seznam se čte jen tam, kde balíček žádá `dietCount` `lifetime`: v odměně nebo ztrátě srdcí a v libovolném `dietAtLeast`; `repeat` a `variety` vždy používají zapamatovaná jídla.

## Vesničané a obchody

*výroba, kořist a obchod*

`<namespace>/villagers/*.json`

Cesta k souboru je registrační název povolání, takže `mypack/villagers/jeweller.json` zaregistruje `mypack:jeweller`, které pak obchod pojmenuje v `profession`.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Klíč        | Povinné | Hodnota     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                   |
| ----------- | ------- | ----------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | ne      | název bloku | žádný   | Blok, který si vesničan nárokuje, aby převzal toto povolání, jako kovářský stůl dělá z vesničana kováře nástrojů. Bez něj povolání nerozdává žádný blok: stejně jako v 1.12.2 dostane vesničan, který se zrodí nebo vyšlechtí, povolání náhodně, ponechá si ho, a bez bloku, u kterého by pracoval, nikdy nedoplní zásoby |
| `workSound` | ne      | název zvuku | žádný   | Co přehrává při práci u toho bloku                                                                                                                                                                                                                                                                                        |

Kariéry jsou nápad z 1.12.2, který hra už nemá: povolání je jedna sada obchodů, takže balíček, který měl dvě kariéry, dodá dva soubory vesničanů. Jak vesničan vypadá, je obyčejná textura, dodaná jako `assets/<namespace>/textures/entity/villager/profession/<name>.png` a `textures/entity/zombie_villager/profession/<name>.png`, přesně tam, kde hra drží své vlastní. Obchod, který uvádí vanilla povolání z 1.12.2 spolu s jeho `career`, například `minecraft:smith` s `armor`, jde k povolání, ve které se ta kariéra proměnila, zde `minecraft:armorer`. Soubory `texture` a `zombieTexture` z 1.12.2, celý skin dodaný balíčkem, se zkopírují do těchto dvou cest, pokud tam balíček nic nemá, a skin se vykreslí přes vlastní vesničanův.

### Obchody

*vesničané a obchody*

`<namespace>/trades/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Klíč           | Povinné | Hodnota        | Výchozí | Co dělá                                                                                                          |
| -------------- | ------- | -------------- | ------- | ---------------------------------------------------------------------------------------------------------------- |
| `profession`   | ano     | název povolání |         | Čí je tento obchod. Čte se i vanilla název z 1.12.2 s jeho `career`, viz výše                                    |
| `level`        | ne      | celé číslo     | `1`     | Na jakém stupni obchodů se objeví, od 1 do 5. Vyšší úroveň se přidá k úrovni 5, nejvyšší, které vesničan dosáhne |
| `buy`          | ano     | stack          | žádný   | Co vesničan bere, zapsané jako stack (viz níže). Obchod bez předmětu k nákupu nebo prodeji se přeskočí           |
| `buySecondary` | ne      | stack          | žádný   | Druhý předmět, který vesničan bere spolu s `buy`, zapsaný stejně                                                 |
| `sell`         | ano     | stack          | žádný   | Co vesničan předává, zapsané jako stack (viz níže)                                                               |
| `maxUses`      | ne      | celé číslo     | `12`    | Kolikrát lze použít, než se zamkne                                                                               |
| `xp`           | ne      | celé číslo     | `2`     | Zkušenosti, které vesničan získá za každý obchod směrem k další úrovni                                           |

Soubor může také odebrat obchody dřív, než přidá vlastní.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| Klíč                 | Povinné | Hodnota                                       | Výchozí | Co dělá                                                                                                                    |
| -------------------- | ------- | --------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | ne      | seznam                                        | žádný   | Položky, které odebírají obchody, vedle `trades` nebo místo něj                                                            |
| `clear[].profession` | ano     | název povolání                                |         | Čí obchody odebrat. Čte se i vanilla název z 1.12.2                                                                        |
| `clear[].career`     | ne      | název kariéry                                 | vše     | Omezí povolání z 1.12.2 na jednu kariéru                                                                                   |
| `clear[].level`      | ne      | celé číslo                                    | vše     | Která úroveň se vyprázdní, `1` až `5`. Jiné číslo zapíše chybu do logu a položku přeskočí                                  |
| `clear[].requires`   | ne      | seznam ID modů nebo jmenných prostorů balíčku | žádný   | Položka se přeskočí, pokud nejsou přítomny všechny                                                                         |
| `clear[].sells`      | ne      | výběry předmětů                               | žádný   | Odebere jen obchody, jejichž výsledný předmět odpovídá; ostatní obchody kariéry zůstanou                                   |
| `clear[].buys`       | ne      | výběry předmětů                               | žádný   | Odebere jen obchody, u nichž cenový předmět odpovídá v kterémkoli ze dvou cenových slotů; ostatní obchody kariéry zůstanou |

`sells` a `buys` přijímají název, nebo jejich seznam: `mod:item`, `mod:*` pro celý mod, `#tag` a `@tab:Label`. Když jsou uvedeny oba, musí obchod odpovídat oběma, aby se odebral. Odebrání s `sells` nebo `buys` odstraní odpovídající obchody ze seznamů, které povolání už má, v rámci dané `level`, a zbytek nechá být. Výběr, který neodpovídá žádnému předmětu, zapíše jeden řádek s názvem souboru a výběrem, a ta položka neodstraní nic.

Odebrání odstraní obchody, které dal vanilla a ostatní mody, až poté, co každý mod přidal své, a před obchody tvého balíčku. Povolání z 1.12.2 bez `career` pokrývá všechna povolání, na která se proměnily jeho kariéry, takže `minecraft:farmer` vyčistí farmáře, rybáře, pastevce a šípaře. Vesničané, kteří už obchody mají, si je ponechají. Odebrání úrovně 1 bez něčeho přidaného nechá vesničana, který nemůže obchodovat. Obchody balíčku nyní přicházejí až za obchody ostatních modů na stejné úrovni.

Stack je `item` s `min` (`1`) a `max` (`min`), takže pevná cena je prostě `min`. Volitelné `nbt` drží data předmětu jako text, ve stejném tvaru jako v 1.12.2.

Obchod může záviset i na hráči, který otevře okno. Hráč, který podmínku nesplní, obchod nevidí, ostatních hráčů se to netýká. Platit musí všechny podmínky najednou a kontrolují se při každém otevření okna.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Klíč                        | Povinné | Hodnota                      | Výchozí  | Co dělá                                                                                                                                                                                                                                     |
| --------------------------- | ------- | ---------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | ne      | `namespace:path`             | žádný    | Obchod vidí jen hráč, který získal tento pokrok                                                                                                                                                                                             |
| `notTeam`                   | ne      | text nebo seznam             | žádný    | Obchod je skrytý členovi těchto týmů výsledkové tabule                                                                                                                                                                                      |
| `anyTeam`                   | ne      | boolean                      | `false`  | `true`: obchod vidí jen hráč, který je v nějakém týmu výsledkové tabule                                                                                                                                                                     |
| `team`                      | ne      | název týmu                   | žádný    | Obchod vidí jen člen tohoto týmu na scoreboardu                                                                                                                                                                                             |
| `scoreOf`                   | ne      | `player` nebo `team`         | `player` | Čí řádek `objective` se čte: hráčův vlastní, nebo řádek hráčova týmu                                                                                                                                                                        |
| `objective`, `scoreAtLeast` | ne      | text, celé číslo             | žádný    | Obchod vidí jen hráč, jehož skóre v daném objectivu je alespoň tato hodnota. Potřeba jsou obě a hráč bez skóre neprojde                                                                                                                     |
| `priceScale`                | ne      | objekt                       | žádný    | Vynásobí počet `buy` hodnotou `clamp(1 + score * perPoint, min, max)`, zaokrouhlí, minimálně 1 a maximálně velikost stacku. `objective` a `perPoint` jsou povinné, `min` je výchozí `0.0` a `max` `10.0`, a hráč bez skóre se počítá jako 0 |
| `dimensions`                | ne      | seznam ID nebo názvů dimenzí | žádný    | Nabídne se jen tehdy, když vesničan stojí v jedné z těchto dimenzí, podle názvu, například `the_nether`, nebo podle plného ID, například `minecraft:the_nether`                                                                             |
| `environments`              | ne      | seznam názvů prostředí       | žádný    | Nabídne se jen tehdy, když je na pozici vesničana aktivní jedno z těchto prostředí. Je to podmínka obchodu; seznam `trades` prostředí je samostatný způsob, jak vesničanovi dát jiné obchody                                                |
| `seasons`                   | ne      | seznam názvů ročních období  | žádný    | Nabídne se jen tehdy, když je dimenze vesničana v jednom z těchto ročních období                                                                                                                                                            |

`priceScale` mění jen `buy`, nikdy `buySecondary`, a na přepočtenou cenu se navíc použije poptávka a reputace ze hry. Podmíněný obchod hra odliší od ostatních obchodů vesničana podle povolání a jeho předmětů (`buy`, `buySecondary` a `sell`), takže mu dejte předměty, které žádný jiný obchod tohoto povolání nepoužívá. Dva obchody z packu se stejnými předměty: pozdější se přeskočí a zapíše do logu. Vesničané, kterým už byly obchody vygenerovány, si je ponechají.

---

## Potulný obchodník

*výroba, kořist a obchod*

`<namespace>/wandering_traders/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Potulný obchodník má dva fondy obchodů, obecný a vzácný. Soubor přidá obchody do kteréhokoli z nich a může nejdřív některé odebrat, stejně jako soubor obchodů vesničanů.

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| Klíč                    | Povinný | Hodnota         | Výchozí | Co dělá                                                                     |
| ----------------------- | ------- | --------------- | ------- | --------------------------------------------------------------------------- |
| `trades`                | ne      | seznam          | žádný   | Obchody přidané potulnému obchodníkovi                                      |
| `trades[].sell`         | ano     | stack           |         | Co obchodník dá: `item`, `min`, `max`, `nbt`, jako u obchodu vesničana      |
| `trades[].buy`          | ano     | stack           |         | První cenový předmět, zapsaný jako `sell`                                   |
| `trades[].buySecondary` | ne      | stack           | žádný   | Druhý cenový předmět, zapsaný jako `sell`                                   |
| `trades[].maxUses`      | ne      | int             | `12`    | Kolikrát jde použít, než se zamkne                                          |
| `trades[].xp`           | ne      | int             | `2`     | Zkušenosti, které hráč získá za jeden obchod                                |
| `trades[].rare`         | ne      | logická hodnota | `false` | `true`: obchod přejde do vzácného fondu; `false`: obecný fond               |
| `trades[].requires`     | ne      | seznam modů     | žádný   | Obchod se přeskočí, pokud nejsou načteny všechny                            |
| `clear`                 | ne      | seznam          | žádný   | Položky, které odebírají obchody, vedle `trades` nebo místo něj             |
| `clear[].rare`          | ne      | logická hodnota | oba     | `true`: jen vzácný fond; `false`: jen obecný fond; když chybí: oba          |
| `clear[].requires`      | ne      | seznam modů     | žádný   | Položka se přeskočí, pokud nejsou přítomné všechny                          |
| `clear[].sells`         | ne      | výběry předmětů | žádný   | Odebere jen obchody, jejichž výsledný předmět odpovídá; ostatní zůstanou    |
| `clear[].buys`          | ne      | výběry předmětů | žádný   | Odebere jen obchody, kde cenový předmět v kterémkoli ze dvou slotů odpovídá |

Vymazání odebere obchody, které přidala vanilla a ostatní módy, a to až poté, co každý mód přidal své, a před obchody tvého balíčku. `sells` a `buys` přijímají název nebo seznam názvů, stejně jako vymazání u vesničana, a výběr, který neodpovídá žádnému předmětu, zaloguje jeden řádek a ta položka nic neodebere. Podmínky vesničanů, jako `advancement` nebo `team`, na potulného obchodníka neplatí. Hra nemůže vybrat vzácný obchod z prázdného fondu, takže když by vymazání nechalo vzácný fond prázdný a žádný vzácný obchod se nepřidá, vzácné obchody zůstanou a jeden řádek chyby pojmenuje soubory. Obecný fond prázdný zůstat smí.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-2.md) · [Další →](05-creatures-and-hazards.md)
