[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-2.md) · [Další →](05-creatures-and-hazards-1.md)

# Výroba, kořist a obchod

## Zakázané bloky a předměty

*výroba, kořist a obchod*

`<namespace>/disabled/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Vyřadí bloky a předměty ze hry, aniž by je odregistrovalo, takže světy si ponechají svá ID a smazáním souboru se vše vrátí. S obsahem vanilly, módů i balíčků se zachází stejně, včetně vlastních bloků a předmětů balíčku, a zakázaný blok zakáže i svůj předmět, stejně jako zakázaný předmět zakáže svůj blok.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Klíč             | Povinný | Hodnota                       | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------- | ------- | ----------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | ne      | seznam názvů bloků a předmětů | žádný   | Co se zakazuje. Metadata jako třetí část, `"thermalfoundation:material:128"`, zakáže právě ten jeden předmět a `:*` všechna metadata. Název končící `*` odpovídá každému názvu, který začíná zbytkem. `"@tab:buildingBlocks"` odpovídá každému předmětu v daném kreativním panelu. Za `@tab:` se píše název panelu přesně, s velkými a malými písmeny; neznámý název zaloguje chybu se seznamem známých názvů a nezachytí nic. Samotné `"*"` znamená všechno                                                                                             |
| `namespaces`     | ne      | seznam ID módů                | žádný   | Každý blok a předmět daného módu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `oreDict`        | ne      | seznam názvů slovníku rud     | žádný   | Každý předmět zapsaný pod daným názvem, a název zůstane prázdný                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hideOnly`       | ne      | `true` nebo `false`           | `false` | `true` způsobí, že soubor skryje to, co uvádí, jen v JEI a HEI. Tyto bloky a předměty zůstanou craftitelné, pokládatelné a použitelné                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `untag`          | ne      | seznam názvů bloků a předmětů | žádný   | Odebere uvedené předměty ze všech názvů slovníku rud najednou. Na rozdíl od zakázaných zůstanou ve hře. Názvy se píší stejně jako u `names`                                                                                                                                                                                                                                                                                                                                                                                                              |
| `hideCategories` | ne      | seznam id kategorií JEI       | žádný   | Kategorie receptů JEI, které se skryjí, podle id, jaké JEI kategorii přiřadí, například `minecraft.smelting` pro pecní recepty. Každá uvedená kategorie zmizí z JEI a HEI i se svými recepty. Čte se ze všech souborů bez ohledu na `hideOnly` a pro samotnou hru nic nemění. Id, které žádný načtený plugin nezaregistroval, se zapíše do logu jako chyba a kategorie se ukáže jako dřív. Bez JEI nebo HEI nedělá nic. Balíček, který kategorie skrývá bez vypnutého souboru, to udělá v [souboru prohlížeče](10-other-mods.md#soubory-prohlížeče-jei). |
| `fluids`         | ne      | seznam názvů tekutin          | žádné   | Každý předmět, který drží některou z těchto tekutin, například naplněné vědro, nádrž nebo kanystr, je zakázán jako položka v seznamu: nelze ho použít, položit ani sebrat a tekutinu z něj nelze vylít. Názvy jsou názvy tekutin z 1.12.2, například `lava`; ten, který není registrovanou tekutinou, se zapíše do logu jako chyba                                                                                                                                                                                                                       |
| `dimensions`     | ne      | seznam dimenzí                | žádné   | Omezí, co soubor zakazuje pro použití, pokládání, sbírání a čištění, na tyto dimenze, a to podle id, například `-1`, nebo podle názvu, například `the_nether`. Recepty, kořist a obchody zůstávají zakázané všude. Soubor bez tohoto klíče zakazuje všude                                                                                                                                                                                                                                                                                                |
| `requires`       | ne      | seznam ID módů                | žádný   | Soubor se přeskočí, pokud nejsou načteny všechny. Položky `config:` a `file:` fungují stejně jako všude jinde                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `withPlacedForm` | ne      | `true` nebo `false`           | `false` | `true` zakáže navíc u každého předmětu, který tento soubor vybere, předmět, jakým je položen                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `bridges`        | ne      | `true` nebo `false`           | `false` | `true` navíc odebere zakázané položky ze strojů, kam dosáhne [most receptů](#strojové-recepty). Jeden soubor, který ho nastaví, ho zapne pro všechny zakázané soubory                                                                                                                                                                                                                                                                                                                                                                                    |

Zakázaný blok nebo předmět:

- zmizí ze všech karet kreativního režimu i z karty vyhledávání a skryje se v JEI a HEI
- nemá žádný recept, který by ho vyráběl nebo používal: zmizí každý recept výroby, jehož výsledkem je on, a také každý recept výroby s polem, které může vyplnit jen on, spolu s každým receptem pece, který ho taví nebo se z něj taví. Recept s polem, do kterého lze dát i něco jiného, zůstane, a pole slovníku rud o recept přijde prostě spolu s názvem
- je odebrán ze všech názvů slovníku rud
- je vyřazen z každého losování kořisti, ať jde o truhly, moby nebo rybaření, z dropů bloků i z obchodů vesničanů, a odhozený stack z něj zmizí
- nelze ho položit, použít, jím máchnout ani sebrat a stack v ruce se smaže, jakmile to hráč zkusí
- je smazán všude, kde se jeho stack objeví: z inventáře a truhly Endu hráče při přihlášení a pak každou sekundu, z jakéhokoli kontejneru, který hráč otevře, a z truhel a dalších inventářů, jakmile se jejich chunk načte. Čištění zasahuje i to, co drží moby a entity, a kontroluje se při jejich připojení do světa nebo při načtení jejich chunku: rámy na obrazy, držáky brnění a výbavu mobů, truhly na vozících, inventáře koní a vesničanů a úložiště entit balíčku, které také odmítne zakázaný stack z automatizace
- je odstraněn ze světa tam, kde je položen: každý jeho blok se změní ve vzduch, a s ním i jeho blokový objekt, a to při načtení chunku a znovu, jakmile se chunk i jeho sousedé zaplní. Blok, který do světa vkládá generování terénu, se tak smaže také
- nikdy se nepoloží reakcí tekutin ani výměnou `becomes` podle tvrdosti: reakce nebo výměna, která by položila zakázaný blok, nepoloží nic, a log to při startu pojmenuje

Chceš-li položené bloky místo odstranění vyměnit za něco jiného, dej jim v šabloně světa řádek `blockReplacements` například `thermalfoundation:ore=minecraft:stone`, viz [Náhrady](09-control-2.md#náhrady). Blok, který nahrazující proces vymění, mu zůstává. Recepty, které jiný mód drží uvnitř svých strojů, patří tomu módu a tato funkce na ně nedosáhne, kromě těch, kam dosáhne most receptů, je-li `bridges` na `true`. Soubory se čtou jednou při spuštění a `content.disabled` v konfiguraci složku vypíná, což vyžaduje restart.

Chceš-li vyprázdnit název slovníku rud, ale nechat jeho předměty ve hře, použij místo toho `"-name": ["*"]` v souboru [slovníku rud](03-blocks-and-items-2.md#slovník-rud).

## Zámky předmětů

*výroba, kořist a obchod*

`<namespace>/item_locks/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Skrývá předměty na kartách kreativního režimu, ve vyhledávání v kreativním režimu a v JEI hráče, dokud hráč nezíská pokrok.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Klíč                                                                                                    | Povinný | Hodnota                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------- | ------- | -------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | ne      | `namespace:path`           | žádný   | Pokrok, který musí hráč získat, než se mu tyto předměty zobrazí. Soubor, který nemá tento klíč ani žádný z podmínkových klíčů níže, zůstává zamčený pro všechny, stejně jako soubor, který jmenuje pokrok, jejž žádný pack nedefinuje; log to oznámí při startu serveru                                                                       |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu       | žádný   | Postavení, které hráč potřebuje, se ověřuje stejně jako u zámku receptu. Když je nastaveno `advancement`, hráč potřebuje obojí                                                                                                                                                                                                                |
| `data`                                                                                                  | ne      | objekt nebo seznam objektů | žádný   | Kontroly synchronizovaných dat, které musí hráč splnit, zapsané jako `data` u brány spawnu. Každá kontrola musí platit                                                                                                                                                                                                                        |
| `worn`                                                                                                  | ne      | název předmětu             | žádný   | Předmět, který musí hráč nosit ve slotu brnění, nebo ve slotu Baubles, když je Baubles nainstalován                                                                                                                                                                                                                                           |
| `gate`                                                                                                  | ne      | id brány                   | žádný   | [Brána](06-the-world-2.md#brány), kterou musí hráč mít odemčenou. Brána, kterou nic nedefinuje, se nikdy neotevře                                                                                                                                                                                                                             |
| `names`                                                                                                 | ne      | seznam názvů předmětů      | žádný   | Co se zamyká. Metadata jako třetí část, `"thermalfoundation:material:128"`, zamknou právě ten jeden předmět a `:*` všechna metadata. Název končící `*` odpovídá každému názvu, který začíná zbytkem. `"@tab:buildingBlocks"` odpovídá každému předmětu v daném kreativním panelu, stejně jako v souboru zákazů. Samotné `"*"` znamená všechno |
| `namespaces`                                                                                            | ne      | seznam ID módů             | žádný   | Každý předmět daného módu                                                                                                                                                                                                                                                                                                                     |
| `oreDict`                                                                                               | ne      | seznam názvů slovníku rud  | žádný   | Každý předmět zapsaný pod daným názvem                                                                                                                                                                                                                                                                                                        |
| `fluids`                                                                                                | ne      | seznam názvů tekutin       | žádný   | Každý předmět, který drží některou z těchto tekutin, například naplněné vědro nebo nádrž. Názvy jsou názvy tekutin z 1.12.2, například `lava`                                                                                                                                                                                                 |
| `recipes`                                                                                               | ne      | `true` nebo `false`        | `false` | `true` zakazuje i výrobu: výrobní recept, jehož výsledkem je jeden z těchto předmětů, ukáže prázdný výsledný slot, dokud je zámek pro daného hráče zavřený, stejně jako [zámek receptu](#zámky-receptů). Hráč, který zámek splnil, vyrábí jako obvykle                                                                                        |
| `tooltip`                                                                                               | ne      | text                       | žádný   | Řádek přidaný k popisku zamčeného předmětu, dokud podmínka `team`, `notTeam`, `anyTeam` nebo skóre hráče neplatí. Klient vidí týmy vždy a skóre jen tehdy, když mu výsledková tabule poslala ten cíl, takže zámek, který čeká na `tag`, `dietAtLeast`, `data`, `worn`, `gate` nebo pokrok, žádný řádek neukáže                                |
| `requires`                                                                                              | ne      | seznam ID módů             | žádný   | Soubor se přeskočí, pokud nejsou načteny všechny. Položky `config:` a `file:` fungují stejně jako všude jinde                                                                                                                                                                                                                                 |
| `message`                                                                                               | ne      | text nebo `card:<id>`      | žádná   | Prostý text, ne jazykový klíč, zobrazí se červeně s obvyklými značkami textu (tučně, kurzívou, kód) nad hotbarem, když zámek zablokuje craft, takže jen při `recipes` na `true`, nejvýše jednou za 2 sekundy. `card:<id>` místo toho zobrazí tuto kartu                                                                                       |
| `withPlacedForm`                                                                                        | ne      | `true` nebo `false`        | `false` | `true` zamkne navíc u každého předmětu, který tento soubor vybere, předmět, jakým je položen                                                                                                                                                                                                                                                  |

Zamčený předmět je skrytý na kartách kreativního režimu, ve vyhledávání kreativního režimu a v JEI, dokud hráč nezíská pokrok a nesplní každou podmínku, kterou soubor nastavuje. Soubor s podmínkami a bez pokroku se otevře, jakmile tyto podmínky platí. Platí to pro každého hráče zvlášť a server každému klientovi sděluje, které zámky jsou pro daného hráče otevřené. Otevřený seznam JEI se aktualizuje při další změně obrazovky. Zámek mění jen to, co seznamy ukazují: používání zadržují [Zámky receptů](#zámky-receptů) a `anvils`, a [Zakázané bloky a předměty](#zakázané-bloky-a-předměty) vyřadí předmět ze hry pro všechny. Více souborů se sčítá a předmět, který odpovídá dvěma souborům, potřebuje oba pokroky. Soubor, který nevybere žádný předmět, se přeskočí a log to uvede. `content.itemLocks` v konfiguraci složku vypíná. Popisek ukazuje, kde je předmět vidět, například v inventáři hráče; zavřený předmět zůstává skrytý na kartách kreativního režimu, ve vyhledávání a v JEI.

## Váha předmětů

*výroba, kořist a obchod*

`<namespace>/weights/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Dává předmětům nesenou váhu a limit nošení a při překročení limitu hráče postupně zpomaluje, jak náklad roste. Funkce je vypnutá, dokud není načtena žádná váha, a nastavení `content.weights` v konfiguraci na `false` ji vypíná také.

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
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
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
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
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
| `wornFactor`      | ne      | číslo od 0                   | `1.0`    | Podíl slotů brnění a Baubles, který se počítá                                                                    |
| `creative`        | ne      | logická hodnota              | `false`  | `true`: hráči v kreativním režimu jsou zatíženi. `false`: nejsou zatíženi. Diváci nikdy                          |
| `tooltip`         | ne      | logická hodnota              | `true`   | `true`: popisky předmětů ukazují váhy, viz níže. `false`: neukazují                                              |
| `hud`             | ne      | objekt                       | viz níže | Pruh váhy a řádek inventáře, viz níže                                                                            |
| `items`           | ne      | seznam položek předmětů      | žádný    | Váha každého předmětu nebo skupiny, viz níže                                                                     |

`items` je seznam položek. Každá přijímá `weight` (číslo od 0, povinné; položka bez něj se přeskočí a v logu se objeví řádek o tom) a alespoň jeden způsob, jak vybrat předměty: `names` (stejné tvary jako jinde: `namespace:name`, `namespace:name:meta`, `namespace:name:*` pro všechna metadata a koncové `*` pro každý název, který začíná zbytkem; název bloku váží jeho předmět), `namespaces` (každý předmět módu) nebo `oreDict` (každý předmět zaregistrovaný pod tímto názvem). Když na předmět sedí víc pravidel, vyhrává nejkonkrétnější, v tomto pořadí: klíč `weight` v souboru samotného předmětu, bloku nebo přepsání; položka `names` s metadaty; položka `names`; `oreDict`; `namespaces` nebo koncové `*` u předpony; a `default`.

`bonuses` je seznam položek, z nichž každá přidá `add` k limitu, dokud platí podmínka. `add` je číslo, povinné, a může být záporné. `advancement` (`namespace:path`) platí, jakmile ho hráč získal, a `worn` (seznam názvů předmětů) platí, dokud je některý z nich nasazený ve slotu brnění, v druhé ruce nebo ve slotu Baubles, a má stejné tvary jako `names` pod `items`: `namespace:name:meta`, `namespace:name:*`, koncová `*` a `#oreName` pro název slovníku rud. Položka, která nastavuje `advancement` i `worn`, se počítá, když platí kterákoli z nich. `data` (kontroly synchronizovaných dat, zapsané jako `data` u brány spawnu) a klíče postavení `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` a `dietCount` (jako u zámku receptu) musí také platit, a položka, která nastavuje jen tyto, se počítá, dokud platí. Položka bez žádné z těchto podmínek se přeskočí a log to uvede. `advancement`, který žádný pack nedefinuje, se pojmenuje v logu při startu serveru a po refieldu a ten bonus se nikdy neuplatní.

`tiers` je seznam stupňů seřazený podle `above`, které je násobkem `limit` (`0.75` znamená 75 procent). Platí nejvyšší dosažený stupeň a stupně se nesčítají. Každý stupeň přijímá `above` (číslo větší než 0, povinné), `speed` (-1 až 0, výchozí `0`, změna rychlosti pohybu, takže `-0.25` znamená o 25 procent pomaleji), `sprint` (logická hodnota, výchozí `true`, `false` zastaví běh), `jump` (logická hodnota, výchozí `true`, `false` zastaví skákání), `exhaustion` (číslo od 0, výchozí `0`, dodatečné vyčerpání hladu za sekundu), `effects` (seznam stejných objektů, jaké berou efekty jídla, drží se, dokud je hráč ve stupni, a obnovuje se každé 2 sekundy, částice jsou skryté) `color` (hexadecimální barva, například `FF8800`, výchozí `FFFFFF`, barva pruhu váhy, dokud je hráč ve stupni), a `message` (text nebo klíč jazyka, zobrazí se na panelu akcí, když hráč do stupně vstoupí).

Co hráč vidí: s `tooltip` nastaveným na `true` končí popisek předmětu šedým řádkem s jeho vahou, a když je v zásobníku víc kusů, i vahou celého zásobníku, a nesený kontejner přidá řádek s vahou svého obsahu. `hud` přijímá `show` (`never`, `tiers` nebo `always`, výchozí `tiers`, který ukáže pruh až od prvního dosaženého stupně) a `inventory` (logická hodnota, výchozí `true`, řádek s celkem a limitem pod oknem inventáře). `anchor` určuje, kde pruh stojí: `hotbar` (výchozí, vpravo od hotbaru), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` nebo `bottom_right`. `x` a `y` (celá čísla, výchozí `0`) ho pak posunou v pixelech GUI, `x` doprava a `y` dolů; nic se neomezuje, takže pruh posunutý mimo obrazovku není vidět. Je plný při `limit` násobeném `hardLimit` (při `limit` bez `hardLimit`) a má barvu `color` aktuálního stupně. Nic z toho se nekreslí, dokud je konfigurační volba `vanillaClients` `true`. `actionBar` (logická hodnota, výchozí `false`) je jediný klíč `hud`, který vidí vanilla klienti: při `true` server pošle řádek na action bar pokaždé, když se stupeň hráče změní, například `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, což je řádek, který vypisuje `/rdplserver weight`.

`hardLimit` odmítá předměty, které by hráče dostaly přes `limit` násobené `hardLimit`. Při `pickup` nebo `both` hráč z položeného stacku sebere jen tolik, kolik se vejde, zbytek zůstane na zemi a na panelu akcí se objeví, že je to příliš těžké. U `take` nebo `both` se klik, který by hráče dostal přes strop, odmítne a nic se nepřesune: vybírání z truhly nebo jiného kontejneru, výstup craftingu nebo tavení, nebo otevřený nošený kontejner (úměrně `containerFactor`, takže nikdy při `1`). Levý klik nebo shift-klik váží celý stack, pravý klik jeho polovinu zaokrouhlenou nahoru, a na panelu akcí se objeví, že je to příliš těžké. Neověřeno: shift-klik na výstupu craftingu váží jen první výrobu, a také slot z jiného modu, který přepisuje `canTakeStack` bez volání originálu, například `SlotItemHandler` z Forge, který používá mnoho modových skladovacích bloků, nebo slot Baubles. `stackBudget` nastaví maximální velikost stacku každého předmětu na `stackBudget` dělené jeho vahou, zaokrouhlené dolů, nikdy pod `stackBudgetMin` a nikdy nad vlastní maximální velikost stacku předmětu. Předmět s více váhami podle metadat používá tu nejtěžší; předměty s poškozením, předměty, které se už skládají na 1, a předměty s vahou 0 si ponechají svou maximální velikost stacku. Příkazy `/give` a další pak odmítnou počet vyšší než nová maximální velikost stacku.

Nese se: hlavní inventář a hotbar, druhá ruka, stack na kurzoru, sloty brnění a Baubles (krát `wornFactor`), blok nesený funkcí nošení RDPL a nesené kontejnery podle toho, co dovolí `countContents`. Otevřená truhla, ender truhla a předměty na zemi se nepočítají. `countContents` bere `none` (jen samotný kontejner), `rdpl` (pytle a kontejnery RDPL) nebo `all` (také každý jiný nesený předmět, který sám drží předměty, například shulker box nebo batoh jiného módu, přes obsluhu předmětů nebo `BlockEntityTag` se seznamem `Items`, vnořeně až do 3 úrovní). `containerFactor` nastavuje podíl obsahu kontejneru, který se počítá.

Hodnoty se drží v tisícinách. Součet se aktualizuje při sbírání, vyhození, craftu, tavení, použití, pokládání, otevření a zavření kontejneru, přihlášení, respawnu, změně dimenze a pokrocích, a kontroluje se také každou půlsekundu. Neplatná hodnota zapíše do logu chybu s názvem souboru a ignoruje se. Operátoři mohou součet hráče zjistit příkazem `/rdplserver weight [player]`. Rychlost je modifikátor atributu a klientský mod nepotřebuje, takže váhy fungují s vanilla klienty.

## Recepty pro pec a paliva

*výroba, kořist a obchod*

`<namespace>/furnace/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Přidává a odebírá recepty tavení.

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
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Soubor může mít `requires`, seznam id modů, jmenných prostorů packu nebo voleb `config:`, které musí být přítomny; jinak se soubor přeskočí.

Položky pod `add`:

| Klíč         | Povinný | Hodnota        | Výchozí | Co dělá                                                                                                 |
| ------------ | ------- | -------------- | ------- | ------------------------------------------------------------------------------------------------------- |
| `input`      | ano     | název předmětu | žádný   | Co se vkládá. Název začínající `#` je název slovníku rud a přidá jeden recept pro každý předmět pod ním |
| `output`     | ano     | název předmětu | žádný   | Co vychází                                                                                              |
| `count`      | ne      | celé číslo     | `1`     | Kolik kusů vyjde                                                                                        |
| `experience` | ne      | číslo          | `0.0`   | Zkušenosti za jedno vytavení. Železná ruda dává 0.7                                                     |
| `time`       | ne      | int, ticky     | `200`   | Jak dlouho trvá jedno tavení, nejméně 1                                                                 |

Přídavek, jehož vstup už něco taví, se ignoruje a log pojmenuje, do čeho se ten vstup nyní taví; ten recept v témže souboru odeber, aby se nahradil. Výjimkou je přídavek se stejným vstupem a výstupem jako existující recept a `time` jinou než 200, který jen nastaví čas toho receptu.

Položky pod `remove` jsou buď holý název předmětu, který odebere každý recept, jenž ho vyrábí, nebo objekt s `input`, `result` nebo oběma, který výběr zúží. `input` začínající `#` je název slovníku rud a odebere recepty každého předmětu pod ním. Odebrání, které neuvádí ani jedno, se přeskočí a log to oznámí.

`fuel_conversions` je seznam pravidel pro slot paliva: když pec dokončí tavení jednoho `smelted` s `fuel` v tomto slotu, celý obsah slotu se nahradí jedním předmětem `leaves`, jako když mokrá houba s prázdným kbelíkem zanechá kbelík vody. Pozdější pravidlo vyhrává.

| Klíč      | Povinné | Hodnota                            | Výchozí | Co dělá                     |
| --------- | ------- | ---------------------------------- | ------- | --------------------------- |
| `smelted` | ano     | název předmětu, název `#` nebo `*` | žádná   | Co se má natavit            |
| `fuel`    | ano     | název předmětu, název `#` nebo `*` | žádná   | Co musí být ve slotu paliva |
| `leaves`  | ano     | název předmětu                     | žádná   | Co slot paliva drží potom   |

`<namespace>/fuels/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Klíč       | Povinný       | Hodnota            | Výchozí | Co dělá                   |
| ---------- | ------------- | ------------------ | ------- | ------------------------- |
| `item`     | jedno ze dvou | název předmětu     | žádný   | Předmět, který hoří       |
| `oreDict`  | jedno ze dvou | název slovníku rud | žádný   | Hoří vše pod tímto názvem |
| `burnTime` | ano           | celé číslo, ticky  | `0`     | Uhlí má 1600, prkno 300   |

## Odebrání receptů

*výroba, kořist a obchod*

`<namespace>/recipe_removals/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Odebírá výrobní recepty a další druhy receptů, jak popisují `types` a klíče níže. Recept zmizí, jakmile ho zasáhne alespoň jeden výběr, nebo, je-li `match` nastaveno na `all`, když ho zasáhne každý klíč souboru.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
  "includeScripted": true
}
```

S `match` nastaveným na `all` soubor odebere jen recepty, které splňují každý klíč, který uvádí. Tento soubor odebere luky, na které se spotřebuje provázek:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Položka v `inputs` může být také `@tab:` a název kreativního panelu, který znamená každý předmět v daném panelu (`outputs` to nepřijímá). Tento soubor odebere každý recept, který používá předmět z panelu stavebních bloků:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

`outputNbt` vybere recept podle NBT jeho výsledku a `grid` podle rozložení, v němž se craftí. Tento soubor odstraňuje tvarovaný recept na pochodeň:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

Tento odebírá recepty, jejichž výsledek nese tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Klíč              | Povinné | Hodnota               | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | ne      | seznam řetězců        | žádný   | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                                                                                                                                                                                                                                  |
| `includeScripted` | ne      | logická hodnota       | `false` | `true`: tento soubor odebere i vyňaté recepty uvedené níže; `false`: zůstanou                                                                                                                                                                                                                                                                                                                                                                                        |
| `names`           | ne      | seznam                | žádný   | Názvy receptů k odebrání. Koncová `*` odpovídá každému názvu začínajícímu tímto textem                                                                                                                                                                                                                                                                                                                                                                               |
| `namespaces`      | ne      | seznam                | žádný   | Všechny recepty těchto namespace                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `outputs`         | ne      | seznam názvů předmětů | žádný   | Všechny recepty, které vyrábějí některý z těchto předmětů. Název začínající `#` je jméno oredict a odpovídá každému receptu, jehož výsledek je v něm                                                                                                                                                                                                                                                                                                                 |
| `inputs`          | ne      | seznam názvů předmětů | žádný   | Všechny recepty s ingrediencí, do které se vejde některý z těchto předmětů. Název začínající `#` je jméno oredict                                                                                                                                                                                                                                                                                                                                                    |
| `regex`           | ne      | seznam textů          | žádný   | Regulární výraz Javy, který odpovídá libovolné části názvu receptu (hledá se, nejde o úplnou shodu; ukotvi ho `^` a `$`), například `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                               |
| `types`           | ne      | seznam                | žádný   | Na 1.12.2 pojmenovává typy receptů: `minecraft:crafting` (tvarované i netvarované), `minecraft:smelting`, `minecraft:brewing` (Forge recepty na vaření lektvarů a vanilla směsi), `minecraft:anvil` (práce na kovadlině z balíčku), id mostu jako `ie:crusher`, nebo vzor jako `ie:*`. `*` a `minecraft:*` nikdy nedosáhnou na pec, vaření ani kovadlinu, ty je třeba pojmenovat. Při `match` `any` vybírá celé typy; při `all` zužuje ostatní klíče na uvedené typy |
| `paths`           | ne      | seznam                | žádný   | Na 1.12.2 nedostupné, protože ingredience čte z objektu receptu. Log to řekne jednou pro každý soubor a klíč se ignoruje                                                                                                                                                                                                                                                                                                                                             |
| `groups`          | ne      | seznam textů          | žádný   | Všechny recepty, jejichž řetězec `group` je některý z těchto                                                                                                                                                                                                                                                                                                                                                                                                         |
| `match`           | ne      | `any` nebo `all`      | `any`   | `any`: recept se vybere, když zasáhne kterýkoli uvedený klíč. `all`: jen když zasáhne každý uvedený klíč; v rámci jednoho klíče stačí kterákoli jeho hodnota. Jiná hodnota zapíše jeden řádek do logu a nevybere nic. Každý soubor má vlastní `match`                                                                                                                                                                                                                |
| `outputNbt`       | ne      | SNBT text             | žádný   | Recepty, jejichž výsledek drží toto NBT. Částečná shoda, takže výsledek může držet víc. Funguje samo; s dalšími klíči vedle něj musí platit všechny                                                                                                                                                                                                                                                                                                                  |
| `grid`            | ne      | objekt nebo seznam    | žádný   | Recepty craftované tímto způsobem. Objekt s `pattern` a `key` je tvarované rozložení stejné velikosti, zrcadlová forma je přijata, mezera je prázdný slot. Seznam je netvarované rozložení se stejným počtem. Každá buňka je `mod:item`, `mod:item:meta` nebo `#ore` a musí se rovnat tomu, co slot přijímá. Nikdy nesedí na položky pece, vaření, kovadliny ani mostu. Funguje samo; s dalšími klíči vedle něj musí platit všechny                                  |

Výběr jen podle `types` funguje v `recipe_removals`, v rozsahu výměny, v přepisech receptů i v popiscích zámků receptů. Balíček, který na 1.12.2 dříve uváděl `types`, měl ten klíč ignorovaný; nyní vybírá celé typy při `any` a zužuje při `all`. U mostu stroje je vstup nebo výstup bez `:` název tekutiny a `gas:<název>` označuje plyn Mekanism. Blok v receptu, například vstup Čisté sedmikrásky, se páruje jako svůj předmět, nebo podle názvu tekutiny, pokud je tekutinou, například vodou. Výběr, který jako `types` uvede id mostu, odebere i strojové recepty toho mostu, a souhrn je počítá odděleně od výrobních receptů.

Recepty, které zaregistroval jiný mod až po tomto modu, a recepty CraftTweaker, KubeJS a GroovyScript jsou vyňaty z odebírání i z blokování receptů. Soubor s `includeScripted` nastaveným na `true` odebere i je; blokování receptů je vynechá i tak. Recept, který výběr nemůže přečíst, například recept jiného módu, který při čtení vyhodí chybu, se přeskočí s jedním řádkem v logu a nevybere se.

## Výměna receptů

*výroba, kořist a obchod*

`<namespace>/recipe_swaps/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Nahrazuje jeden předmět jiným ve výrobních a pecních receptech, aniž bys každý recept přepisoval ručně.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Soubor, který nastavuje zbytky místo výměn:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Klíč        | Povinné                                                                                        | Hodnota        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------- | ---------------------------------------------------------------------------------------------- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | ne                                                                                             | seznam id módů | žádný   | Soubor se načte, jen když jsou načteny všechny tyto módy                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `swaps`     | ano, pokud soubor nemá `remainder`, `transfer`, `template`, `edit`, `script` nebo `scriptFile` | seznam         | žádný   | Výměny, provedené v pořadí                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `remainder` | ne                                                                                             | seznam         | žádný   | Soubor s `remainder` a objektem `recipes` a bez `swaps` nastaví, co pojmenované výrobní recepty nechají v mřížce: každá položka má `ingredient` (název předmětu nebo jméno oredict začínající `#`) a předmět `returns`, a volitelně `slot` (index mřížky od 0, jak je popsán u Pravidel výroby; bez něj se počítají všechny sloty). Každá spotřebovaná `ingredient` nechá místo toho, co tam zůstalo dřív, `returns`. `recipes` přijímá výběry z [Odebrání receptů](#odebrání-receptů) |
| `transfer`  | ne                                                                                             | objekt         | žádný   | Soubor s `transfer` a objektem `recipes` a bez `swaps` nechá pojmenované výrobní recepty nést data z mřížky na výsledek, jak je popsáno níže pod Transfer                                                                                                                                                                                                                                                                                                                              |

Položky pod `remainder`:

| Klíč         | Povinné          | Hodnota                                           | Výchozí    | Co dělá                                                                                                                                        |
| ------------ | ---------------- | ------------------------------------------------- | ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | ano              | název předmětu nebo název `#`                     | žádná      | Spotřebovaná ingredience, na kterou položka platí                                                                                              |
| `returns`    | v režimu `fixed` | název předmětu, `"self"`, `"none"` nebo objekt    | žádný      | Co zanechá. `"self"` je totéž jako `reuse` a `"none"` totéž jako `none`; obojí a tvar objektu se počítají jen v režimu `fixed`                 |
| `slot`       | ne               | int                                               | každý slot | Index mřížky od 0, jak je uvedeno v pravidlech craftu                                                                                          |
| `mode`       | ne               | `fixed`, `reuse`, `damage`, `none` nebo `destroy` | `fixed`    | `fixed` zanechá `returns`; `reuse` zanechá samotnou ingredienci; `damage` ji zanechá poškozenou; `none` a `destroy` obojí nechají slot prázdný |
| `amount`     | ne               | int                                               | `1`        | Kolik se vrátí v režimech `fixed`, `reuse` a `damage`. V režimu `fixed` bez něj platí počet zapsaný v `returns`                                |
| `damage`     | ne               | int                                               | `1`        | Poškození přidané v režimu `damage`. Předmět přes své maximum se rozbije, a předmět bez výdrže se nezmění                                      |
| `nbt`        | ne               | SNBT text                                         | žádný      | Sloučí se do toho, co se vrací                                                                                                                 |

Položky pod klíčem `swaps`:

| Klíč       | Povinné | Hodnota        | Výchozí      | Co dělá                                                                                                                                                                                                                                                                             |
| ---------- | ------- | -------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | ano     | objekt         | žádný        | Co se nahrazuje: `names` (s hodnotou metadat jako třetí částí, `:*` pro každou, nebo koncová `*`), `namespaces` a `oreDict`, klíče z [Zakázané bloky a předměty](#zakázané-bloky-a-předměty)                                                                                        |
| `to`       | ano     | název předmětu | žádný        | Co je nahradí, s volitelnou hodnotou metadat jako `thermalfoundation:material:128`. Zástupný znak nebo neznámý předmět přeskočí položku a log to řekne                                                                                                                              |
| `output`   | ne      | boolean        | `false`      | `true`: nahradí `from` také tam, kde je to, co recept vyrábí. Počet zůstane. `false`: výstupy zůstanou beze změny                                                                                                                                                                   |
| `recipes`  | ne      | objekt         | každý recept | Omezí výměnu na výrobní recepty, které vybere jeho výběr, se stejnými klíči a `match` jako v [Odebrání receptů](#odebrání-receptů). Položka s `recipes` nechá pecní recepty být, protože nemají názvy. Vaření a práce na kovadlině se vymění, jen když je `recipes.types` pojmenuje |
| `types`    | ne      | seznam         | žádný        | Na 1.12.2 se přímo u položky výměny nečte; typy pojmenuj v `recipes.types`. Položka funguje dál pro recepty na craft a pec a log říká `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                         |
| `except`   | ne      | objekt         | žádná        | Vynechá recepty, které vybere: klíče z `recipes` a navíc `outputs`, názvy předmětů nebo názvy s `#` toho, co recept vyrábí                                                                                                                                                          |
| `to` + NBT | ne      | řetězec        | žádná        | `to` může mít za názvem NBT, například `mod:sword{Tier:2}`. Vyměněný slot pak bere jen předměty s tímto NBT a vyměněný výsledek ho nese. 1.12.2 s ním nechá vstupy pece být. Na 1.21.1 a 26.x se musí každá komponenta přesně shodovat                                              |
| `paths`    | ne      | seznam         | žádný        | Nečte se na 1.12.2. Položka funguje dál pro recepty na craft a pec a log říká `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                                 |

Slot, který přijímá jen předměty `from`, se změní na `to`. Slot, který přijímá i jiné předměty, si je ponechá a přijme i `to`, ale ztratí svou vazbu na slovník rud, takže předmět přidaný k tomuto jménu později se tam nevezme. Předmět skrytý v kreativních kartách z takového slotu také vypadne.

Na 1.12.2 je `to`, které začíná `#`, název z ore dictionary, takže vyměněný slot bere každý předmět pod ním. Vstupy pece nechá být a `output` se s ním zapíše do logu a ignoruje. Také nemůže nahradit výsledek vaření ani ingredienci vaření, která není předmět.

Vaření a práce na kovadlině se dotknou jen tehdy, když `recipes.types` pojmenuje `minecraft:brewing` nebo `minecraft:anvil`, a `output` pak vymění i jejich výsledky. Směsi lektvarů zůstanou, jak jsou.

Předmět `to`, kterému odpovídá jeho vlastní `from`, zůstává: ostatní předměty z `from` se nahradí a slot, který obsahuje jen `to`, se nezmění. Vstup pecního receptu se nevymění, pokud `to` už taví něco jiného, a log pojmenuje ten recept.

Výměny běží po načtení všeho, až poté, co odebírání receptů a blokování vybraly své recepty, takže ty dál posuzují recept podle toho, co vyráběl před výměnou. [Zakázané bloky a předměty](#zakázané-bloky-a-předměty) a [zámky receptů](#zámky-receptů) vidí vyměněný recept.

Výrobní recepty vanilla a Forge tvarovaných a netvarovaných typů se přepisují, plus pecní, mostové stroje a vaření a práce na kovadlině, když jsou pojmenovány. Recept jiného módu vlastního typu, který jmenuje nahrazený předmět, zůstane beze změny a log jednou pojmenuje jeho typ s příkladem receptu. Log to pak shrne: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)` a `Left N recipe(s) of N type(s) alone`, pokud nějaké zůstaly.

Výměny přepisují i strojové recepty mostu ([Strojové recepty](#strojové-recepty)). Výměna s `recipes` dosáhne na most jen tehdy, když jeho `recipes.types` uvádí id toho mostu, a výměna bez `recipes` dosáhne na každý most. Názvy rud zůstávají beze změny a log je uvede: položka, která pojmenuje rudu, se přeskočí a log říká `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Tekutiny a plyny se nikdy nepřepisují a do logu se nezapisují. Souhrn počítá změny jako `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Přepis receptu může změnit i položky strojů mostu, jen přes `edit`. Každý `path` je člen položky stroje; existující číslo, text nebo logickou hodnotu lze nastavit nebo nahradit hodnotou téhož druhu, nic se nepřidává, a `multiply` navíc škáluje počty svazků. `template` nebo `script` namířený na most zaloguje jednu chybu a ignoruje se.

Transfer: soubor, který nechá výsledek držet data jedné ingredience a vzít části z jiné:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Klíč     | Povinné | Hodnota                                        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                               |
| -------- | ------- | ---------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | ano     | `armor`, `tool`, `weapon`, předmět nebo `#ore` | žádný   | Ingredience, jejíž data výsledek zachová celá, včetně poškození. `armor`, `tool` a `weapon` odpovídají podle druhu předmětu; název předmětu nebo jméno oredict začínající `#` odpovídá tomu                                                                                                                           |
| `source` | ano     | `book`, předmět nebo `#ore`                    | žádný   | Ingredience, z níž pocházejí části `take`. `book` je začarovaná kniha, jejíž uložené enchanty se počítají jako její enchanty                                                                                                                                                                                          |
| `take`   | ano     | seznam                                         | žádný   | Části převzaté z `source`: `enchantments` se přimíchají na výsledek, vyšší level vyhrává a enchant, který výsledek nepřijme nebo který se s některým jeho enchantem střetne, se přeskočí, jako na kovadlině; `name` nastaví vlastní jméno; `damage` nastaví poškození; `nbt` přimíchá zbytek tagu, enchanty vynechány |

První odpovídající ingredience v mřížce se použije pro každou a obě musí být v různých slotech. Recept je zabalen, takže náhled výsledného slotu, obyčejné kliknutí i shift-klik dají stejný výsledek a vanilkový klient ho vidí z aktualizace slotu. Log to shrne: `Gave N crafting recipe(s) a transfer`.

Přepisy receptů: soubor v `recipe_swaps`, který má `template`, `edit`, `script` nebo několik z nich dohromady a nepotřebuje `swaps`, mění recepty podle jejich JSON. Pokrývá recepty, které jmenuje jeho limit `recipes` a seznam `types`, a když jsou zadány oba, recept musí odpovídat oběma. Na 1.12.2 přepis dosáhne na výrobní recepty, které pocházejí ze souboru receptů: na vanilla recepty, na soubory `assets/<mod>/recipes` módů a na vlastní složku `recipes` packu. JSON je JSON receptu z 1.12.2, takže výsledek je `result.item`, `result.data` a `result.count` a slot z ore dictionary je `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Předměty s podtypy, jako je barvivo, potřebují `data` u každého předmětu, který šablona zapisuje, například `"data": 0`; bez něj přepsaný tvar nejde načíst a recept se nechá beze změny.

Úprava: soubor, který zdvojnásobí počet výsledků u každého receptu na prkna a nastaví mu skupinu.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Šablona: soubor, který nahradí každý jmenovaný recept netvarovaným receptem, jenž si zachová počet výsledků.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Skript: soubor, který nechá každý jmenovaný recept na hůlky vyrobit 8 kusů.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Klíč         | Povinné                    | Hodnota     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | -------------------------- | ----------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ne                         | seznam módů | žádný   | Soubor se načte, jen když jsou načteny všechny tyto módy                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `recipes`    | jedno z tohoto a `types`   | objekt      | žádný   | Které recepty, se stejnými klíči a `match` jako [Odebrání receptů](#odebrání-receptů): `names` (koncová `*` trefí každý název začínající tímto textem), `namespaces`, `regex`, seznam výrazů testovaných proti celému id receptu, například `minecraft:iron_ingot`, kde se počítá shoda kdekoli v něm, a navíc `outputs`, `inputs`, `groups` a `types`. Na 1.12.2 `inputs`, `outputs` a `groups` čtou zaregistrovaný recept a `types` funguje jako v [Odebrání receptů](#odebrání-receptů). Neplatný `regex` se zaloguje a soubor se přeskočí                                     |
| `types`      | jedno z tohoto a `recipes` | seznam      | žádný   | Řetězec `type` z JSON receptu, koncová `*` značí předponu, stejně jako u `types` ve výměně. Typ zapsaný bez jmenného prostoru, jak to dělá vanilla, se počítá pod jmenným prostorem receptu, takže `crafting_shaped` ve vanilla souboru je `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                            |
| `template`   | ne                         | objekt      | žádný   | Recept se stane tímto objektem. V každém řetězci se `{path}` nahradí tím, co starý recept drží na této tečkované cestě, například `{result.item}` nebo `{ingredients.0.item}`. Řetězec, který je jen zástupným znakem, převezme hodnotu tak, jak je, ať je to číslo, text, objekt nebo seznam. Zástupný znak uvnitř delšího textu potřebuje jedinou hodnotu, jinak se recept nechá beze změny a log řekne proč. Cesta, kterou starý recept nemá, nechá recept beze změny. Šablona, která není objekt, se zaloguje a ignoruje. Podmínky receptu se zachovají, když je šablona nemá |
| `edit`       | ne                         | seznam      | žádný   | Změny provedené na receptu, v pořadí. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `script`     | ne                         | text        | žádný   | JavaScript, který změní každý odpovídající recept, viz níže. Nelze spolu s `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `scriptFile` | ne                         | cesta       | žádný   | Totéž jako cesta pod `scripts/` ve stejném jmenném prostoru, končící na `.js`, viz [Skriptování](09-control-1.md#skriptování)                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

| Klíč `edit` | Povinné               | Hodnota         | Výchozí   | Co dělá                                                                                                                                                                                                                          |
| ----------- | --------------------- | --------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`        | ano                   | text            | žádný     | `set` vloží `value` na `path` a přidá ho, když chybí, pokud část nad ním existuje. `replace` vloží `value` na `path` a vyžaduje, aby cesta existovala. `multiply` vynásobí číslo na `path` hodnotou `by`                         |
| `path`      | ano                   | tečkovaná cesta | žádný     | Kde je v JSON receptu, například `cookingtime`, `result.count` nebo `ingredients.0.item`. Cesta s prázdnou částí se zaloguje a úprava se přeskočí                                                                                |
| `value`     | pro `set` a `replace` | libovolný JSON  | žádný     | Co tam vložit. Chybějící `value` se zaloguje a úprava se přeskočí                                                                                                                                                                |
| `by`        | pro `multiply`        | číslo           | žádný     | Násobitel. Chybějící nebo nečíselné `by` se zaloguje a úprava se přeskočí                                                                                                                                                        |
| `round`     | ne                    | text            | `nearest` | Pro `multiply` na celé číslo: `nearest`, `down` nebo `up`. Kladné číslo nikdy nezaokrouhlí na 0, stane se z něj 1. Číslo zapsané s desetinnou tečkou zůstane desetinné. Jakákoli jiná hodnota se zaloguje a použije se `nearest` |

Přepisovací skript běží jednou pro každý odpovídající recept, po seznamu `edit` a `template` souboru. Skript musí vyhodnotit na funkci, proto ho jako v příkladu obal do závorek. Funkce dostane JSON receptu jako text, nic jiného, a vrátí JSON text nebo objekt, který se stane receptem. Recept zůstane takový, jaký byl před skriptem, když funkce vrátí null nebo nic, vrátí cokoli, co není JSON objekt, vrátí recept, který se nedá načíst, nebo selže. Skript, který selže nebo běží déle než 50 ms, se znovu nevolá až do dalšího přenačtení, takže ostatní recepty souboru zůstanou, jak byly. Log každý případ zapíše jednou pro každý soubor a přenačtení: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, kde je `<why>` jedno z `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` nebo `returned a recipe that does not parse`. Soubor s `script` i `scriptFile` se zaloguje jako `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; jeho seznam `edit` a `template` platí dál.

Úprava, která nejde použít, protože cesta chybí u `replace` nebo `multiply` nebo číslo není číslo, nechá ten recept beze změny a log řekne který. Recept, jehož přepsaný tvar se nedá načíst, zůstane beze změny a log to řekne: `Left <recipe> alone, its rewritten form from <file> does not parse`. Úprava s `op` jiným než těmito třemi nebo bez `path` se zaloguje a přeskočí. Log to shrne: `Edited N recipe(s) and rewrote N recipe(s) from a template`. Soubor v `recipe_swaps`, který nemá ani `swaps`, `template`, `edit`, `remainder` ani `transfer`, se zaloguje jako soubor bez pole swaps. Nastavení `swaps` na `false` v konfiguraci `recipes` vypne přepisy spolu s výměnami. Přepisy běží před výměnami a odebráními, když se recepty registrují, a každý soubor přepisů běží jednou při startu, takže `before_swaps` se nečte. Recept, který žádný soubor receptu nevytvořil, například recept, který mód zaregistruje z kódu, recept skriptovacího módu nebo jeden ze speciálních receptů vanilla (barvení brnění, ohňostroje, kopírování map a knih, prapory, dekorace štítů, šipky s lektvarem, opravy, barvení shulkerových krabic), zůstane beze změny a log pro každý takový, který jmenoval limit `recipes`, řekne `Left <recipe> alone, no recipe file made it`.

## Strojové recepty

*výroba, kořist a obchod*

Most receptů říká RDPL, jak se dostat k seznamu receptů stroje jiného módu. Je to soubor JSON ve složce `<namespace>/recipe_bridges/`; RDPL seznam přečte a zavolá metodu přidání daného módu přes reflexi. Soubor `machine_recipes` pak přidává a odebírá položky přes most, pojmenovaný svým id.

`<namespace>/machine_recipes/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Položky jdou do vlastního seznamu stroje, takže tudy balíček mění strojové recepty módu, například drtič Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Klíč       | Povinné | Hodnota        | Výchozí | Co dělá                                                                                                                                                                                                                                           |
| ---------- | ------- | -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | ano     | id mostu       | žádný   | Id receptového mostu, například `ie:crusher`. Soubor bez něj se zaloguje a přeskočí                                                                                                                                                               |
| `add`      | ne      | seznam objektů | žádný   | Jeden recept na objekt. Každý klíč je jméno argumentu volání `add` mostu, například `output`, `input` a `energy` u `ie:crusher`. Volitelný argument se může vynechat                                                                              |
| `remove`   | ne      | seznam objektů | žádný   | Položky vyjmuté ze seznamu stroje. Každý objekt jmenuje `input`, `output`, nebo obojí, spolu s `shape` (`shaped` nebo `shapeless`) a `exact`, nebo je `{ "all": true }`, který seznam vyprázdní. Objekt bez žádného z nich se zaloguje a přeskočí |
| `requires` | ne      | seznam textů   | žádný   | Id módů, namespace balíčků nebo položky `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                 |

`remove` nepotřebuje žádnou metodu módu: odpovídající položky se prostě vyjmou ze seznamu. `{ "all": true }` vyprázdní celý seznam dřív, než přijdou ostatní odebrání souboru a před jakékoli přidání, takže soubor může stroj vyčistit a přidat jen své vlastní recepty. Reload vrátí všechny odebrané položky zpět. `{ "all": true }` vyprázdní také most, který používá adaptér, například tabulku stroje Thermal Expansion. Soubor, který jmenuje most, jehož mód chybí, se přeskočí s jedním informačním řádkem.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

Položka `remove` může jmenovat více textů pro `input` nebo `output` a `exact` udělá shodu úplnou. Tento příklad odebere jen recepty lékárny, jejichž vstupy jsou přesně ty dva lístky:

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

V `input` a `output` se přijme text nebo seznam textů a každý text v seznamu musí zasáhnout recept. S `exact: true` vedle nich musí každý výběr zasáhnout slot a každý slot receptu musí zasáhnout některý výběr. `shape` omezí shodu na recepty daného tvaru. Plyn se páruje jako `#gas:<name>` nebo holým názvem, tekutina holým názvem a třída entity id jejího registru entit, například `minecraft:zombie`. Tokeny role `#<role>:<id>[:meta]`, například `#catalyst:`, `#additive:` nebo `#no_additive`, a tokeny jména `#<name>` platí tam, kde most vystavuje; sekce každého módu jmenuje své tokeny. `exact` na mostu, jehož položky vystavují tokeny jména nebo role, selže, protože token zabere slot, který žádný výběr položky nezasáhne, proto tam použijte formu se seznamem.

Některé mosty Immersive Engineering berou další argumenty nebo na odebrání odpovídají jinak, což stojí za vysvětlení. Tento soubor přidává recept obloukové pece typu Alloying, recept lisu na kovy, který bere 2 vstupní položky, a minerál rypadla, který funguje jen v Overworldu a Netheru:

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` je text, který manuál a skripty Immersive Engineering používají pro záložku obloukové pece: `Alloying`, `Ores` nebo `Recycling`. `inputSize` je počet předmětů, které lis bere ze vstupu. U `ie:excavator` jmenuje `whitelist` ID dimenzí, ve kterých se minerál smí generovat, a `blacklist` ty, kde ne; když nejsou ani jeden, platí výchozí černá listina módu. `remove` na `ie:metal_press`, které jmenuje předmět formy, odebere každý recept vyrobený s touto formou, a `remove` na `ie:blueprint`, jehož `input` je jméno kategorie, například `components`, odebere všechny recepty daného plánu. Paliva dieselového generátoru, palivo vrtáku a termoelektrické zdroje tepla jsou samostatné mosty:

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` bere jméno tekutiny a dobu hoření pro 1000 mB, `ie:drill_fuel` jen `fuel`, `ie:thermoelectric` jméno slovníku rud a teplotu v kelvinech, a `ie:thermoelectric_item` zapisuje zdroj jako objekt, například `{ "item": "minecraft:magma" }`. Odebrání jmenuje tekutinu, jméno rudy nebo předmět stejným způsobem.

Immersive Petroleum a Immersive Technology mají ještě několik mostů, které jsou jen tekutina a jedno nebo dvě čísla. Tento soubor přidává nádrž, která se tvoří jen v Netheru a mimo studené biomy, palivo přenosného generátoru, mazivo, palivo motorového člunu a tekutinu, kterou potrubí Immersive Technology berou jako přirozeně natlakovanou:

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

Na `immersivepetroleum:reservoir` jsou `dimensionWhitelist` a `dimensionBlacklist` seznamy ID dimenzí a `biomeWhitelist` a `biomeBlacklist` seznamy jmen typů biomů, například `cold` nebo `hot`; whitelist má přednost před blacklistem stejného druhu, a když nejsou ani jeden, nádrž se tvoří všude. `immersivepetroleum:portable_generator_fuel` bere tekutinu, tok vytvořený za tik a počet mB za tik, `immersivepetroleum:motorboat_fuel` tekutinu (`fuel`) a `mbPerTick`, a `immersivepetroleum:lubricant` tekutinu (`lubricant`) a jeho `amount`, číslo, které pro něj Immersive Petroleum drží. `immersivetech:pressurized_fluid` bere jen `fluid`. Odebrání u těchto čtyř jmenuje tekutinu v `input`; u paliva přenosného generátoru vezme palivo ze seznamu platných paliv.

Most je sám soubor JSON. Tento vymyšlený příklad dosáhne na seznam receptů jednoho módu s mlýnem:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

Most s `inherit` může po přidání receptu z balíčku vytvořit odpovídající recept v jiném stroji, jako to mód sám dělá, když se jeho vlastní recept přidá s dědičností. Dodávaný most kovadliny Pyrotech má tento klíč:

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Klíč           | Povinné     | Hodnota                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| -------------- | ----------- | -------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | ano         | text `mod:name`            | žádný   | Id, které jmenují soubory `machine_recipes`. Dva balíčky nemohou definovat stejné id; soubor balíčku se stejným id jako most dodaný s RDPL ten dodaný nahradí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `requires`     | ne          | seznam textů               | žádný   | Id módů, namespace balíčků nebo položky `config:`, které musí být přítomny. Most se jinak přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `class`        | ano         | název třídy                | žádný   | Třída, která drží pole seznamu a volání přidání, plným jménem. Chybějící třída, nebo ta, kterou nelze na této straně použít, se zaloguje a most se přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `add`          | ne          | objekt                     | žádný   | Volání, které přidá jeden recept. Má `method` (metodu `class`) nebo `new` (konstruktor), přesně jedno, dále `args`, seznam argumentů, a `then`, volání spuštěná nad objektem, který volání vrátí. Každé volání `then` má `method` a vlastní `args`, nebo `set`, který jmenuje veřejné pole toho objektu a bere přesně jeden argument, zapsaný do pole. Volání `then`, jehož volitelné argumenty jsou všechny vynechány, se přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `list`         | ano         | objekt                     | žádný   | Kde jsou recepty. `field` je statické pole `class`. `get` je metoda bez argumentů volaná nad tím polem, když seznam leží o krok dál. `input` a `output` jmenují pole každé položky, která drží její vstupy a výstupy, jako text nebo seznam textů. `key` je `input` nebo `field:<name>` a je klíčem úložiště mapy, povinný u `new`. `roles` dává tokeny role ve tvaru `{ "<role>": ["<path>", ...] }`: každá cesta se čte jako `input` a každá hodnota, kam dosáhne, se stane vstupním tokenem `<role>:<id>`, který `remove` vybere jako `#<role>:<id>[:meta]`, takže most v JSON může vystavit díly, které nemají vlastní slot. `by`, `kind` a `sort` jsou popsány pod touto tabulkou                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `refresh`      | ne          | objekt nebo seznam objektů | žádný   | Volání s `method` nebo `new` a `args`, spuštěné poté, co most změní svůj seznam, nebo seznam takových volání spuštěných postupně. Selhání se zaloguje a další volání se přesto spustí. Volání může mít také `each`, popsané pod touto tabulkou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `refresh_with` | ne          | objekt                     | žádný   | Hodnoty argumentů volání `refresh`, pojmenované jako v položce `machine_recipes`. Vyžaduje `refresh`; bez něj se klíč zaloguje a ignoruje. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` je způsob, jak most dá svému volání refresh logickou hodnotu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `adapter`      | ne          | text                       | žádný   | Vestavěný adaptér podle jména, použitý místo `class`, `add`, `list` a `refresh`. Adaptéry jsou `enderio_xml` (viz Stroje Ender IO níže), `thermalexpansion_native` (stroje Thermal Expansion), `chisel_native`, `draconicevolution_native`, `industrialforegoing_native` (tři oddíly za Thermal Expansion) a `appliedenergistics2_native` (stroje Applied Energistics 2), `ic2classic_native` (stroje IndustrialCraft 2 Classic), `extrautils2_native` (stroje Extra Utilities 2), `botania_native` (stroje Botania), `astralsorcery_native` (stroje Astral Sorcery), `armorplus_native` (pracovní stoly ArmorPlus), `avaritia_native` (Avaritia Extreme Crafting Table), `extendedcrafting_native` (stůl Extended Crafting a Ender Crafter), `betterwithmods_native` (kovadlina Better With Mods), `pyrotech_native` (nastavení Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) a `alchemistry_native` (elektrolyzér Alchemistry); neznámé jméno, nebo jméno adaptéru, jehož mód není načten, se zaloguje a most se přeskočí |
| `machine`      | s `adapter` | text                       | žádný   | Stroj, který adaptér krmí. U `enderio_xml` je to `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` nebo `coolant`; ostatní adaptéry uvádějí své v dílčí sekci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

`inherit` je jeden další klíč mostu: seznam kroků. Není pro adaptérové mosty.

| Klíč        | Povinné                      | Hodnota                    | Výchozí | Co dělá                                                                                                                                          |
| ----------- | ---------------------------- | -------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `when`      | ano                          | název členu                | žádný   | Člen `true` nebo `false` v položce receptu z balíčku. Je-li `false`, nebo chybí, krok se přeskočí                                                |
| `into`      | ano                          | id mostu                   | žádný   | Most, který dostane kopii                                                                                                                        |
| `from`      | ne                           | `add` nebo `previous`      | `add`   | Od čeho krok vychází: od právě přidaného receptu, nebo od toho, co udělal poslední proběhlý krok                                                 |
| `transform` | jedno z tohoto a `native`    | objekt s `class` a `field` | žádný   | Statická `Function` v kódu módu, která vezme zdrojový recept a vrátí nový                                                                        |
| `prefix`    | s `transform`                | text                       | žádný   | Kopie se zaregistruje jako `<namespace>:<prefix>/<path>` zdroje, takže zdroj potřebuje název v registru                                          |
| `native`    | jedno z tohoto a `transform` | název                      | žádný   | Krok vestavěný do RDPL, bez `prefix`. Slouží mostům, které RDPL dodává; balíček obvykle používá `transform`                                      |
| `if`        | ne                           | objekt                     | žádný   | Další členy položky, každý s hodnotou nebo seznamem povolených hodnot, bez ohledu na velikost písmen. Všechny musí sedět, jinak se krok přeskočí |

Když stroj, do kterého krok jde, není načten, nebo krok nic neudělá, zbylé kroky neproběhnou.

Mod, který vedle svého seznamu receptů drží vlastní cache vyhledávání, potřebuje cache přestavět poté, co RDPL seznam upraví, jinak odstraněný recept dál funguje. Seznam `refresh` to zvládne. Volání s `each` pojmenuje cestu, zapsanou tak, jak se zapisuje pole `list`, která dává kolekci, a jeho `method` se spustí jednou pro každý prvek. Každý argument takového volání je `name:each`, který předá samotný prvek, a `then` se u něj nepovoluje. Dodané mosty strojů IC2 vyprázdní obě cache správce a každý zbylý recept přidají zpět:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Čtyři klíče `list` mění způsob, jakým se úložiště čte. Jdou vedle `field`, a `field`, `input` a `output` seznamu pořád jmenují úložiště a jeho položky.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Klíč      | Hodnota                                       | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| --------- | --------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                                         | Úložiště je mapa, jejíž klíče jsou recepty a jejíž hodnoty jsou jen váha nebo množství. Položky se čtou, páruji a odebírají podle klíče a odebraný pár se při reloadu vrátí celý. Přidání musí jít přes `method` a ta metoda musí pár vložit sama; `new` do takové mapy se nepodporuje. Pole, které není mapou, se zaloguje a klíč se ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `entries` | název třídy                                   | Čtou se, páruji a odebírají jen položky této třídy; každá jiná položka v úložišti zůstane nedotčena. Použije se, když mód drží v jednom seznamu několik druhů receptů. Třída, která se nenajde, se zaloguje a čtou se všechny položky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `kind`    | `forge_registry`                              | `field` je statický Forge registr. RDPL ho odemkne, zaregistruje každý přidaný objekt a odebírá úpravou vlastních tabulek registru, pak ho zase zamkne, pokud byl zamčený. Přidaný objekt potřebuje jméno v registru, takže jeho `add` ho nastaví volání `then` na `setRegistryName`. Reload vrátí odebrané položky a přidané zahodí. Název je celý text `namespace:name` a přidání, jehož název je už zaregistrován, se zaloguje a přeskočí. Varianty, které si mód odvozuje sám, například kopie Pyrotech pro cihlu a mechanickou variantu, jsou samostatná přidání. Registr, který se ukládá se světem a synchronizuje s hráči, si přidané položky ponechá: každý klient potřebuje stejný balíček a odebrání balíčku z existujícího světa způsobí, že se Forge zeptá na chybějící položky. Nedá se nastavit s `by` |
| `sort`    | cesta, před kterou je `-` pro sestupné řazení | Cesta, zapsaná jako v `input` a `output`, k číslu na každé položce seznamu. Po přidáních se seznam podle ní seřadí a rovné položky si zachovají pořadí. Cesta, která nedá číslo, se zaloguje a pořadí zůstane. Reload řazení zruší dřív, než se vrátí ostatní položky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

V cestě `input` nebo `output` může segment uvádět více jmen oddělených `|`, například `getMatchingStacks|func_193365_a()`. RDPL je zkouší postupně na položce a použije první, které existuje, jako pole nebo metodu, takže jeden soubor mostu funguje na vývojové i na vydané kopii módu. Závorky `()` na konci označují celý segment jako volání metody. Totéž platí pro druh `lookup`, zapsaný jako `lookup:<class>.<name>|<name>`, který použije první veřejnou statickou metodu daného jména přijímající jeden text. Nic se nezaloguje, dokud neexistuje žádné jméno.

Typy `pattern` a `map` berou struktury JSON. Tento záznam `machine_recipes` pro dodané mosty `forestry:carpenter` a `forestry:centrifuge` zapisuje tvarovanou mřížku a mapu výstupů na šance:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Každá položka `args` je `name:kind`, například `output:stack`. Znak `?` za druhem, jako v `energy:int?`, označuje volitelný argument; vynechá se, když položka `machine_recipes` jej neuvádí. Znak `?=<literal>` za druhem, jako v `chance:int?=0`, dává hodnotu, která se použije, když ji položka neuvádí. Výchozí hodnota seznamu je pole JSON, jako v `output:list:stack?=[]`. Výchozí hodnota mapy následuje druh hodnoty za `=`, jako v `products:map:stack:float=1.0`, a platí pro klíč, jehož hodnota je `null` nebo chybí. Rozsah jde za případnou výchozí hodnotu, jako v `chance:int?=0@0..100`; je včetně, některý konec může být vynechán (`int@1..`), a kontroluje se jen u argumentů `int`, `long` a `float`. Hodnota mimo něj se zaloguje jako `<name> is X, which is outside the range a..b, skipping it` a položka se přeskočí. Volitelný argument zapsaný jako `null` v položce `machine_recipes` předá volání `null`, pro mód, který tam nepřipouští žádnou hodnotu; seznamový argument nemůže brát `null`. Když konstruktory módu berou jen krátký nebo jen plný tvar, volitelné argumenty se dávají buď všechny spolu, nebo vůbec: `chops` a `quantities` u `pyrotech:chopping_block` jsou obě uvedené, nebo obě vynechané.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Druh               | Přijímá                                                                                                                                                                                                                                                                                                                                                                                      | Příklad                                                                                                      |
| ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | Název předmětu s volitelnými metadaty a počtem za mezerou: `4*2` je metadata 4 a počet 2. Název ore dictionary zapsaný `#ore`, který se rozvine, jak je popsáno pod tabulkou. Závorky za počtem drží SNBT, který zásobník uchová, jako v `minecraft:stick 0*1 {Unbreakable:1b}`. Text `empty` dá prázdný předmět                                                                             | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | Předmět jako u `stack`, název ore dictionary, nebo několik předmětů oddělených `\|`, které se vejdou jako jedna ingredience. Tam, kde konstruktor přijímá Ingredient z Minecraftu, je název ore ingrediencí podle rudy a předměty spojené `\|` tvoří ingredienci, která přijme kterýkoli z nich                                                                                              | `#ingotIron` nebo `minecraft:coal\|minecraft:charcoal`                                                       |
| `fluid`            | Název tekutiny s volitelným množstvím v mB za mezerou. Množství je 1000, když se vynechá                                                                                                                                                                                                                                                                                                     | `water 250`                                                                                                  |
| `int`              | Celé číslo. Vyplní i parametr byte nebo short a hodnota mimo jeho rozsah je chyba                                                                                                                                                                                                                                                                                                            | `6400`                                                                                                       |
| `long`             | Celé číslo až do rozsahu long. Vyplní i parametr int, který se kontroluje podle rozsahu. Hodnota, která není long, se zaloguje a položka se přeskočí                                                                                                                                                                                                                                         | `9000000000`                                                                                                 |
| `float`            | Číslo, desetinná místa povolena                                                                                                                                                                                                                                                                                                                                                              | `0.5`                                                                                                        |
| `block`            | Název bloku. Argument je blok, ne stav; metadata se zadá jako samostatný argument `int`                                                                                                                                                                                                                                                                                                      | `minecraft:log`                                                                                              |
| `registry`         | Název vyhledaný v Forge registru, který drží danou třídu, zapsaný jako `registry:<class>`; třída je typ položek registru. Neznámý název se zaloguje a položka se přeskočí. Recept musí být přidán dřív, takže most, který jmenuje položky jiného mostu, musí být seřazen až za něj                                                                                                           | `"name:registry:<class>"`                                                                                    |
| `crafting`         | Vanilkový craftingový recept pro mřížku 3 x 3, zapsaný jako objekt ve sdíleném formátu tabulek: `pattern` a `key` pro tvarový recept, nebo `ingredients` pro netvarový, plus `output` (`mod:item meta*count`). Argument je recept, pro parametr přijímající `IRecipe`                                                                                                                        | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | Text. Parametr, který přijímá ResourceLocation, dostane text načtený jako jeho jméno                                                                                                                                                                                                                                                                                                         | `"metal"`                                                                                                    |
| `boolean`          | `true` nebo `false`                                                                                                                                                                                                                                                                                                                                                                          | `true`                                                                                                       |
| `enum`             | Název jedné konstanty enum typu parametru, bez ohledu na velikost písmen                                                                                                                                                                                                                                                                                                                     | `"HIGH"`                                                                                                     |
| `list`             | Seznam JSON, jehož položky berou druh za dvojtečkou, psaný jako `list:<kind>`. Výchozí hodnota je pole JSON, jako v `?=[]`                                                                                                                                                                                                                                                                   | `"additives:list:ingredient"`                                                                                |
| `lookup`           | Text předaný veřejné statické metodě, psaný jako `lookup:<class>.<method>`, která přijímá jeden text. Objekt, který vrátí, je argument. Výsledek `null` se zaloguje a položka se přeskočí                                                                                                                                                                                                    | `"gas:lookup:<class>.<method>"`                                                                              |
| `field:<Class>`    | Název veřejného statického pole třídy, zapsaný `field:<fully.qualified.Class>`. Hodnota pole je argument a musí se hodit do parametru. Výchozí hodnota je citovaný název. Název bez takového pole se zaloguje a položka se přeskočí                                                                                                                                                          | `"lensDefaultConversion"`                                                                                    |
| `pattern`          | Tvarovaná mřížka pro parametr, který přijímá `Object[]` ve tvaru vanilla tvarovaného receptu. Objekt s `rows`, seznamem textů jeden na řádek mřížky, a `key`, objekt, který mapuje každý jednoznakový symbol použitý v řádcích na `ingredient` (předmět, nebo název ore dictionary). Mezera v řádku nepotřebuje klíč a znamená prázdné políčko                                               | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | Objekt JSON, nebo seznam dvojic, psaný jako `map:<druh klíče>:<druh hodnoty>`. Druh klíče je prostý druh, například `stack`; druh hodnoty je libovolný druh, takže `map:stack:float` mapuje předměty na čísla. Jako objekt mají klíče texty klíčů; v seznamu dvojic je každá položka `[klíč, hodnota]`. Výchozí hodnota hodnoty se píše za druh hodnoty po `=`, jako v `map:stack:float=1.0` | `"products:map:stack:float"` s `{ "minecraft:string": 0.5 }` nebo `[["minecraft:string", 0.5]]`              |
| `entity`           | Id entity, které se stane třídou entity. Neznámé id se zaloguje a položka se přeskočí. Parametr musí přijímat třídu                                                                                                                                                                                                                                                                          | `minecraft:zombie`                                                                                           |
| `entity_predicate` | Id entity, které recept převezme jako test, jenž odpovídá tomu typu entity. Neznámé id se zaloguje a položka se přeskočí                                                                                                                                                                                                                                                                     | `minecraft:zombie`                                                                                           |
| `predicate`        | Text ingredience, jak ho bere `ingredient`, postavený jako predikát nad předměty zásobníku, který přijme každý předmět, jaký ingredience přijme                                                                                                                                                                                                                                              | `minecraft:nether_star`                                                                                      |
| `object`           | Psaný jako objekt, ne jako text: `name`, `kind` nastavené na `object`, `class` a `args`. Argument postaví konstruktor `class` z vlastních `args`, a `optional` může být nastaveno                                                                                                                                                                                                            | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`          | Psaný jako objekt jako `object`, s `kind` nastaveným na `objects`. Hodnota `machine_recipes` je JSON seznam objektů a každý z nich postaví konstruktor `class` z `args`. Argument je seznam (`List`), když volání bere `List`, a pole té třídy, když bere varargs; když se hodí obojí, vybere se varianta s `List`                                                                           | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

Název `#ore` zadaný jako zásobník se rozvine v jeden recept pro každý předmět pod tímto názvem ore dictionary, a zásobník si ponechá SNBT psané za počtem. Rozvinutí platí i pro `list` zásobníků a pro zásobníky uvnitř argumentů `object` a `objects` a v jejich seznamech, s jedním receptem pro každou kombinaci.

Dodané mosty Mekanism používají `lookup` pro argumenty typu plynu a infuze.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Některé mosty Mekanism a Tinkers' Construct přijímají klíče, které ostatní mosty jejich modu nemají. Jejich úplné seznamy klíčů jsou v [referenci](11-reference.md).

| Most                                                         | Poznámky                                                                                                                                                                                                                               |
| ------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | Energizovaná pec. `input` a `output` jsou zásobníky; fungují `add` i `remove`.                                                                                                                                                         |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` je volitelné. Bez něj recept používá výchozí plyn stroje.                                                                                                                                                                        |
| `mekanism:gas_conversion`                                    | Dělá z předmětu nebo názvu rudy plyn. `item` nebo `ore`, jedno z nich; `gas`, název plynu; `amount`, celé číslo. `remove` vyjme položku z mapy přeměny, ale v Mekanismově vlastním seznamu pro zobrazení (`gasToIngredients`) zůstane. |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` je volitelné a je to surová teplota Tinkers. Bez něj recept použije výchozí teplotu Tinkers.                                                                                                                             |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Oba přidávají stejný recept. `remove` v `entity_melting` se řídí podle `fluid`; `remove` v `entity_melting_key` se řídí podle id `entity`.                                                                                             |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | Položka `remove` se páruje podle `cast`.                                                                                                                                                                                               |

### Stroje Ender IO

Ender IO čte své recepty z XML, takže jeho dodané mosty používají adaptér `enderio_xml` místo `class`, `add` a `list`. RDPL zapisuje každou položku `add` jako recept Ender IO v XML a předává ji vlastnímu načítači Ender IO; položku `remove` odebírá ze živého seznamu stroje.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Most                       | Stroj               | Klíče položky                                                                                                                                                                                                                                                                                                                                              |
| -------------------------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enderio:alloysmelter`     | Alloy Smelter       | `input`, jedna až tři položky; `output`, jedna položka; `energy`, nepovinné, výchozí 5000 (hodnota pod 1 použije 5000); `exp`, nepovinné, výchozí 0, na 0 se nastaví, když je pod 0, a zachová se, když je nad 1; `level`, nepovinné, `any`, `simple`, `normal` nebo `advanced`, stupeň Alloy Smelteru, který recept smí spustit, výchozí `any`            |
| `enderio:sagmill`          | SAG Mill            | `input`, jedna položka; `output`, jedna až čtyři položky; `energy`, nepovinné, výchozí 5000 (hodnota pod 1 použije 5000); `chance`, číslo od 0 do 1, nebo seznam takových čísel, jedno pro každý výstup v pořadí, výchozí 1; `bonus`, `none`, `multiply_output` nebo `chance_only`, výchozí `none`; `level`, nepovinné, `simple`, `normal` nebo `advanced` |
| `enderio:sagmill_grinding` | SAG Mill (grinding) | `input`, jedna položka bez počtu; `duration`, celé číslo větší než 0; `chance`, `power` a `grinding`, násobitele větší než 0, každý nepovinný s výchozí hodnotou 1; hodnoty nad 5 se omezí na 5                                                                                                                                                            |
| `enderio:enchanter`        | Enchanter           | `input`, jedna položka, jejíž počet je množství na úroveň; `enchantment`, id kouzla; `cost` větší než 0, výchozí 1, násobitel ceny                                                                                                                                                                                                                         |
| `enderio:slicensplice`     | Slice'n'Splice      | `input`, jedna až šest položek; `output`, jedna položka; `energy`, nepovinné, výchozí 5000 (hodnota pod 1 použije 5000); `xp`, nepovinné, zkušenosti, které výstup dá, výchozí 0 (hodnota pod 0 použije 0)                                                                                                                                                 |
| `enderio:soulbinder`       | Soul Binder         | `input`, jedna položka; `output`, jedna položka; `entity`, id entity nebo seznam takových id, duše, které recept přijímá (neznámé id přeskočí položku); `energy`, nepovinné, výchozí 5000; `levels`, nepovinné, od 1 do 100, výchozí 2, stupně zkušeností, které recept stojí                                                                              |
| `enderio:tank`             | Tank                | `type`, `fill` nebo `empty`; `input`, jedna položka; `fluid`, text jako `"water 500"`, výchozí množství 1000; `output`, nepovinné, jedna položka                                                                                                                                                                                                           |
| `enderio:fuel`             | Fuel                | `fluid`, jméno tekutiny; `perTick`, celé číslo větší než 0, množství spálené za každý tik; `ticks`, celé číslo větší než 0, jak dlouho jedna dávka hoří                                                                                                                                                                                                    |
| `enderio:coolant`          | Coolant             | `fluid`, jméno tekutiny; `amount`, číslo větší než 0, chladicí hodnota tekutiny                                                                                                                                                                                                                                                                            |
| `enderio:vat`              | Vat                 | `input`, jedna nebo dvě položky, jedna na slot, vždy počet 1; `inputFluid` a `outputFluid`, text jako `"water 500"`, obě množství větší než 0; `energy`, nepovinné, výchozí 5000                                                                                                                                                                           |

Položka se zapisuje jako u `stack`, nebo jako název ore dictionary začínající `#`. Položka se špatným počtem, neznámý předmět nebo kouzlo, nebo název rudy bez předmětů se zaloguje a přeskočí dřív, než ji Ender IO uvidí, protože Ender IO hru v tak pozdní fázi zastaví u receptu, který nedokáže přečíst. Enchanter klíčuje recept podle jeho vstupu, takže přidaný recept, jehož vstup už používá recept Ender IO, ten recept nahradí; po novém načtení se vrátí zpět.

`enderio:sagmill_grinding` bere jednu položku jako `input` bez počtu a položka `remove` se páruje podle `input`.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

Položka `remove` Soul Binderu se páruje podle stacků předmětů `input` a `output`. Položka `remove` Tanku se páruje podle předmětu spolu s tekutinou, která je u receptu `fill` v `input` a u receptu `empty` v `output`. `enderio:fuel` a `enderio:coolant` se odebírají pomocí `{ "input": "<jméno tekutiny>" }`. Položka `remove` Vatu vypíše v `input` jeden předmět na slot a vstupní tekutinu, v `output` jen výstupní tekutinu; vestavěné recepty Vatu z Ender IO čtou vstupní tekutinu jako 1000 bez ohledu na násobitel předmětu, takže tekutinu pojmenujte bez množství.

### Stroje Thermal Expansion

Mosty Thermal Expansion se načtou jen tehdy, když je nainstalovaný Thermal Expansion. Jejich klíče `add` pojmenovávají jako klíče argumenty metody receptu daného stroje a položka `remove` vyjme recept z živé mapy stroje.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

Položka pro mob na `thermalexpansion:centrifuge_mobs` jmenuje entitu a most s pevnou sadou, například `thermalexpansion:food`, bere jen `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Most                                        | Stroj                        | Klíče položky                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`               | Pulverizer                   | `energy`, int, nepovinné, výchozí 4000; `input`, jeden předmět; `output`, jeden předmět; `secondary`, jeden předmět, nepovinný, výchozí `empty`; `chance`, int, nepovinné, výchozí 0                                                                                                                           |
| `thermalexpansion:sawmill`                  | Sawmill                      | `energy`, int, nepovinné, výchozí 2000; `input`, jeden předmět; `output`, jeden předmět; `secondary`, jeden předmět, nepovinný, výchozí `empty`; `chance`, int, nepovinné, výchozí 0                                                                                                                           |
| `thermalexpansion:furnace`                  | Redstone Furnace             | `energy`, int, nepovinné, výchozí 2000; `input`, jeden předmět; `output`, jeden předmět                                                                                                                                                                                                                        |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                    | `energy`, int, nepovinné, výchozí 2000; `input`, jeden předmět; `output`, jeden předmět; `creosote`, int, nepovinné, výchozí 0                                                                                                                                                                                 |
| `thermalexpansion:charger`                  | Charger                      | `energy`, int, nepovinné, výchozí 8000; `input`, jeden předmět; `output`, jeden předmět                                                                                                                                                                                                                        |
| `thermalexpansion:smelter`                  | Induction Smelter            | `energy`, int, nepovinné, výchozí 4000; `primaryInput`, jeden předmět; `secondaryInput`, jeden předmět; `primaryOutput`, jeden předmět; `secondaryOutput`, jeden předmět, nepovinný, výchozí `empty`; `secondaryChance`, int, nepovinné, výchozí 0                                                             |
| `thermalexpansion:insolator`                | Phytogenic Insolator         | `energy`, int, nepovinné, výchozí 4800; `primary`, jeden předmět; `secondary`, jeden předmět; `output`, jeden předmět; `water`, int, nepovinné, výchozí 0; `byproduct`, jeden předmět, nepovinný, výchozí `empty`; `chance`, int, nepovinné, výchozí 0, nejméně 0; `type`, enum, nepovinný, výchozí `STANDARD` |
| `thermalexpansion:crucible`                 | Magma Crucible               | `energy`, int, nepovinné, výchozí 8000; `input`, jeden předmět; `output`, jedna tekutina                                                                                                                                                                                                                       |
| `thermalexpansion:brewer`                   | Alchemical Imbuer            | `energy`, int, nepovinné, výchozí 4800; `input`, jeden předmět; `inputFluid`, jedna tekutina; `outputFluid`, jedna tekutina                                                                                                                                                                                    |
| `thermalexpansion:compactor_plate`          | Compactor (plate)            | `energy`, int, nepovinné, výchozí 4000; `input`, jeden předmět; `output`, jeden předmět; `mode`, enum, nepovinný, výchozí režim souboru (PLATE)                                                                                                                                                                |
| `thermalexpansion:compactor_coin`           | Compactor (coin)             | `energy`, int, nepovinné, výchozí 4000; `input`, jeden předmět; `output`, jeden předmět; `mode`, enum, nepovinný, výchozí režim souboru (COIN)                                                                                                                                                                 |
| `thermalexpansion:compactor_gear`           | Compactor (gear)             | `energy`, int, nepovinné, výchozí 4000; `input`, jeden předmět; `output`, jeden předmět; `mode`, enum, nepovinný, výchozí režim souboru (GEAR)                                                                                                                                                                 |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (fill)      | `energy`, int, nepovinné, výchozí 400; `input`, jeden předmět; `output`, jeden předmět, nepovinný, výchozí `empty`; `fluid`, jedna tekutina; `chance`, int, nepovinné, výchozí 0, od 0 do 100; `reversible`, boolean, nepovinný, výchozí `false`                                                               |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (extract)   | `energy`, int, nepovinné, výchozí 400; `input`, jeden předmět; `output`, jeden předmět, nepovinný, výchozí `empty`; `fluid`, jedna tekutina; `chance`, int, nepovinné, výchozí 0, od 0 do 100; `reversible`, boolean, nepovinný, výchozí `false`                                                               |
| `thermalexpansion:centrifuge`               | Centrifuge                   | `energy`, int, nepovinné, výchozí 2000; `input`, jeden předmět; `output`, seznam předmětů; `chance`, seznam celých čísel od 0 do 100, nepovinný, výchozí 100 pro každý výstup; `fluid`, jedna tekutina, nepovinná                                                                                              |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (mobs)            | Buď `energy`, int, nepovinné, výchozí 2000; `input`, jeden předmět; `output`, seznam předmětů; `chance`, seznam celých čísel, povinný; `fluid`, jedna tekutina, nepovinná. Nebo, s klíčem `entity`, recept morbu jak je uvedený v tabulce níže                                                                 |
| `thermalexpansion:compactor_all`            | Compactor (všechny módy)     | `energy`, int, nepovinné, výchozí 4000; `input`, jeden předmět; `output`, jeden předmět; `mode`, enum, nepovinný, výchozí režim souboru (ALL)                                                                                                                                                                  |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossil) | `input`, jedna tekutina                                                                                                                                                                                                                                                                                        |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (bio)    | `input`, jedna tekutina                                                                                                                                                                                                                                                                                        |
| `thermalexpansion:food`                     | Redstone Furnace (jídlo)     | `input`, jeden předmět                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (zámek) | `input`, jeden předmět                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:flux`                     | Induction Smelter (zámek)    | `input`, jeden předmět                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (zámek) | `input`, jeden předmět                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (tekutiny)   | `input`, jedna tekutina                                                                                                                                                                                                                                                                                        |
| `thermalexpansion:refinery`                 | Fractionating Still          | `energy`, int, nepovinné, výchozí 5000; `input`, jedna tekutina; `output`, jedna tekutina; `item`, jeden předmět, nepovinný, výchozí `empty`; `chance`, int, nepovinné, výchozí 0                                                                                                                              |
| `thermalexpansion:refinery_potion`          | Fractionating Still (potion) | `energy`, int, nepovinné, výchozí 5000; `input`, jedna tekutina; `output`, jedna tekutina; `item`, jeden předmět, nepovinný, výchozí `empty`; `chance`, int, nepovinné, výchozí 0, od 0 do 100                                                                                                                 |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator         | `energy`, int, nepovinné, výchozí 4000; `primaryInput`, jeden předmět; `secondaryInput`, jeden předmět; `output`, jeden předmět; `experience`, int, nepovinné, výchozí 500; `type`, enum, nepovinný, výchozí `STANDARD`                                                                                        |
| `thermalexpansion:factorizer`               | Pneumatic Servo              | `input`, jeden předmět; `output`, jeden předmět; `reverse`, boolean, nepovinný, výchozí `false`                                                                                                                                                                                                                |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (reverse)    | `input`, jeden předmět; `output`, jeden předmět; `reverse`, boolean, nepovinný, výchozí `true`                                                                                                                                                                                                                 |
| `thermalexpansion:reactant`                 | Reactant Dynamo              | `reactant`, jeden předmět; `fluid`, jedna tekutina; `energy`, int, nepovinné, výchozí 100000, od 10000 do 200000000                                                                                                                                                                                            |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elemental)  | `reactant`, jeden předmět; `fluid`, jedna tekutina; `energy`, int, od 10000 do 200000000, povinný                                                                                                                                                                                                              |

Položka `remove` se páruje podle `input` a `output`, mosty Reactant odebírají podle `input` (`reactant`) a nic jiného. Klíče označené jako volitelné lze vynechat; každý jiný klíč je povinný. Položka pro mob na `centrifuge_mobs` bere `entity`, id entity, kterou Thermal Expansion povoluje jako morb; `xp`, int, nepovinné, výchozí 0; `energy`, int, nepovinné, výchozí 4000; `output`, seznam předmětů; `chance`, seznam celých čísel, jedno pro každý výstup; a `fluid`, jedna tekutina, nepovinná. Když `fluid` chybí a `xp` je větší než 0, tekutinou je zkušenost v hodnotě `xp` krát 20. Přidá se standardní recept morbu i znovupoužitelný a položka `remove` na `centrifuge_mobs` může jmenovat id entity jako svůj `input`, aby odebrala oba. Sedm mostů s pevnou sadou (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana` a `reactant_fluid_elemental`) přidá nebo odebere jeden `input` v seznamech tekutin a zamčených předmětů, které má Thermal Expansion, a tekutina se píše jménem. `{ "all": true }` vyprázdní kteroukoli z těchto tabulek. Mosty `transposer_fill`, `insolator` a `refinery_potion` nahradí recept se stejným klíčem místo odmítnutí přidání. Klíče `chance` mostů `transposer_extract`, `transposer_fill` a `refinery_potion` berou 0 až 100 a `chance` mostu `insolator` bere 0 nebo víc.

Adaptér `thermalexpansion_native` dosáhne na stroj Thermal Expansion podle jeho jména, ne podle třídy, takže most místo `class`, `add` a `list` jmenuje `machine`. Tento adaptér používá i 21 mostů, které berou recept podle vlastních argumentů metody nebo upravují jeden ze seznamů Thermal Expansion: `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` a `arcana`. Soubor mostu pro Magmatic Dynamo nastavuje `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` a `"machine": "magmatic"`; jeho soubor machine_recipes vypadá takto.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Stroj                  | Co drží                                              | Klíče přidání                                                 |
| ---------------------- | ---------------------------------------------------- | ------------------------------------------------------------- |
| `extruder_igneous`     | Recepty Igneous Extruderu                            | `energy`, `output`, `hot`, `cold`                             |
| `extruder_sedimentary` | Recepty Sedimentary Extruderu                        | `energy`, `output`, `hot`, `cold`                             |
| `precipitator`         | Recepty Precipitatoru                                | `energy`, `output`, `input`                                   |
| `fisher`               | Výstupy úlovků Fisheru, s váhou                      | `output`, `weight`                                            |
| `steam`                | Předmětová paliva pro Steam Dynamo                   | `input`, `energy`                                             |
| `enervation`           | Předmětová paliva pro Enervation Dynamo              | `input`, `energy`                                             |
| `numismatic`           | Předmětová paliva pro Numismatic Dynamo              | `input`, `energy`                                             |
| `lapidary`             | Drahokamová paliva pro Lapidary Dynamo               | `input`, `energy`                                             |
| `gourmand`             | Jídelní paliva pro Gourmand Dynamo                   | `input`, `energy`                                             |
| `magmatic`             | Tekutinová paliva pro Magmatic Dynamo                | `input`, `energy`                                             |
| `compression`          | Tekutinová paliva pro Compression Dynamo             | `input`, `energy`                                             |
| `coolant`              | Chladiva, každé s hodnotou RF a faktorem             | `input`, `rf`, `factor`                                       |
| `fisher_bait`          | Návnady pro Fisher, každá s násobitelem              | `input`, `multiplier`                                         |
| `tapper_fertilizer`    | Hnojiva pro Tapper, každé s násobitelem              | `input`, `multiplier`                                         |
| `xp_collector`         | Katalyzátory pro XP Collector, každý s XP a faktorem | `input`, `xp`, `factor`                                       |
| `diffuser`             | Reagencie pro Diffuser, každá se zesílením a trváním | `input`, `amplifier`, `duration`                              |
| `tapper_item`          | Tekutinový výstup pro vstupní předmět                | `input`, `output` (tekutina)                                  |
| `tapper_block`         | Tekutinový výstup pro vstupní blok                   | `input`, `output` (tekutina)                                  |
| `tapper_tree`          | Kmenové a listové bloky, ze kterých Tapper čte strom | `log`, `leaf` (blok jako `modid:name` nebo `modid:name:meta`) |

Položka `remove` se páruje podle `input` (u `fisher` podle `output`, u `tapper_tree` podle `log`). Reload vrátí původní hodnoty. Poslední položka `fisher` a poslední položka `tapper_tree` se odebrat nedají, protože by Thermal Expansion spadl, takže RDPL to zaloguje a tuto položku ponechá.

### Vyřezávání v Chiselu

Adaptér `chisel_native` upravuje skupiny vyřezávání Chiselu, tedy množiny bloků, které se řezáním mění jedna v druhou. Most `chisel:carving` se načte jen tehdy, když je nainstalován Chisel. Jeho položky jsou tří druhů: jedna za skupinu, která má jméno a žádný výstup, jedna za variantu, která má výstup a žádné jméno, a jedna za zvuk skupiny, která má jméno a žádný výstup. Položka `remove` tedy jmenuje skupinu, variantu, nebo přes jméno skupiny její zvuk. Chisel drží skupiny v několika propojených indexech, takže je RDPL mění jen přes vlastní volání Chiselu.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Klíč položky | Kde    | Hodnota                        | Co dělá                                                                                                                                                  |
| ------------ | ------ | ------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | remove | `#<název skupiny>`             | Odebere celou skupinu i s jejími variantami                                                                                                              |
| `output`     | remove | předmět                        | Odebere tuto variantu ze všech skupin, které ji drží. Když je ve stejné položce `input` nastaven na `#<název skupiny>`, odebere ji jen z té skupiny      |
| `group`      | add    | text, povinné                  | Jméno skupiny. Skupina, která neexistuje, se vytvoří                                                                                                     |
| `output`     | add    | předmět, volitelné             | Varianta, která se dá do skupiny. Když se vynechá, položka jen vytvoří prázdnou skupinu                                                                  |
| `order`      | add    | celé číslo, volitelné          | Kde se varianta ve skupině řadí. Výchozí je nejvyšší pořadí skupiny plus 1                                                                               |
| `sound`      | add    | id zvukové události, volitelné | Zvuk, který přehrává řezačka pro skupinu. Bez `output` nastaví zvuk existující skupině, nebo nejdřív skupinu vytvoří. Neznámá zvuková událost se odmítne |

Přidání se odmítne a zaloguje, když skupina už existuje a není dán ani `output`, ani `sound`, nebo když skupina už ten předmět drží. Chisel neodebírá varianty ze skupiny postavené z názvu ze slovníku rud, takže odebrání z ní zaloguje Chiselovo vlastní odmítnutí. Reload vrátí zpět každé přidání a odebrání a vrátí i změněný zvuk skupiny na původní.

### Fúze v Draconic Evolution

Adaptér `draconicevolution_native` upravuje recepty Fusion Crafting. Most `draconicevolution:fusion` se načte jen tehdy, když je nainstalován Draconic Evolution. Každý recept fúze je jedna položka: jeho vstupy jsou katalyzátor a ingredience, výstup je výsledek. Struktura Energy Core do něj nepatří: její bloky mají vlastní most `draconicevolution:energy_core`, pod následujícím nadpisem.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Klíč položky  | Kde    | Hodnota                              | Co dělá                                                                           |
| ------------- | ------ | ------------------------------------ | --------------------------------------------------------------------------------- |
| `input`       | remove | předmět nebo `#<název rudy>`         | Odpovídá katalyzátoru nebo jakékoli ingredienci                                   |
| `output`      | remove | předmět                              | Odpovídá výsledku. Pro shodu obou uveď oba klíče                                  |
| `output`      | add    | předmět, povinné                     | Výsledek                                                                          |
| `catalyst`    | add    | předmět, povinné                     | Předmět ve středovém injektoru                                                    |
| `ingredients` | add    | seznam předmětů nebo `#<název rudy>` | Jeden nebo více předmětů pro vnější injektory. Název rudy bez předmětů se odmítne |
| `energy`      | add    | celé číslo, 0 nebo více              | Energie, kterou stojí každá ingredience                                           |
| `tier`        | add    | celé číslo od 0 do 3, volitelné      | `0` je základní a `3` je chaotický. Výchozí je `0`                                |

Draconic Evolution může recept odmítnout i sám, například když má příliš mnoho ingrediencí, a to se zaloguje. Reload vrátí zpět, co se odebralo, a zahodí, co se přidalo.

### Industrial Foregoing bioreaktor a protein reactor

Adaptér `industrialforegoing_native` upravuje položky, které přijímají Bioreaktor a Protein Reactor. Mosty `industrialforegoing:bioreactor` a `industrialforegoing:protein_reactor` se načtou jen tehdy, když je nainstalován Industrial Foregoing. Každá položka je jeden přijímaný předmět a nemá výstup.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Klíč položky | Kde    | Hodnota                               | Co dělá                                                                                                                                                                                                         |
| ------------ | ------ | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | remove | předmět nebo `#<název rudy>`          | Odebere položku, která přijímá ten předmět                                                                                                                                                                      |
| `input`      | add    | předmět, povinné                      | Předmět, který stroj přijímá                                                                                                                                                                                    |
| `nbt`        | add    | složený tag nebo text SNBT, volitelné | Stack s NBT se přijme jen tehdy, když jeho tag obsahuje každý zde uvedený klíč a hodnotu. Stack bez NBT se přijme vždy. Když se vynechá, NBT se nekontroluje. Složený tag, který nejde přečíst, odmítne položku |

Reload přidané položky zahodí a odebrané vrátí na jejich místo.

### Energy Core v Draconic Evolution

Adaptér `draconicevolution_native` upravuje také strukturu Energy Core. Most `draconicevolution:energy_core` se načte jen tehdy, když je nainstalován Draconic Evolution. Každá položka nastaví blok, který nahradí jednu vrstvu stupně jádra, vnější nebo vnitřní, u každého energy core tohoto stupně. Vrstvy jsou vanilkové: vnější vrstva drží bloky draconia ve stupních 2 až 7 a bloky draconic ve stupni 8, vnitřní vrstva drží bloky redstonu ve stupních 4 až 7 a bloky draconia ve stupni 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Klíč položky | Kde | Hodnota                               | Co dělá                                                                  |
| ------------ | --- | ------------------------------------- | ------------------------------------------------------------------------ |
| `tier`       | add | celé číslo od 1 do 8, povinné         | Stupeň jádra, který se upravuje                                          |
| `inner`      | add | název registrovaného bloku, volitelné | Nahradí vnitřní vrstvu tohoto stupně. Stupně 1 až 3 nemají vnitřní bloky |
| `outer`      | add | název registrovaného bloku, volitelné | Nahradí vnější vrstvu tohoto stupně. Stupeň 1 nemá vnější bloky          |

Uveď `inner`, `outer`, nebo oba. Název, který není registrovaný blok, nebo vrstva, kterou stupeň nemá, odmítne celou položku a zaloguje důvod, a druhý klíč této položky se také neuplatní. Reload vrátí zpět každou úpravu a obnoví vanilkové bloky.

### Laserový vrt Industrial Foregoing

Adaptér `industrialforegoing_native` upravuje, co laserový vrt těží. Most `industrialforegoing:laser_drill` se načte jen tehdy, když je nainstalován Industrial Foregoing. Každá položka je jeden stupeň vzácnosti rudy: výstupem je ruda a žádné vstupy nejsou. Po každé změně RDPL přepočítá tabulky vrtu pro jednotlivé úrovně stejně, jako to dělá Industrial Foregoing.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Klíč položky | Kde    | Hodnota                               | Co dělá                                                                                                        |
| ------------ | ------ | ------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `output`     | remove | předmět nebo `#<název rudy>`          | Odebere každý stupeň vzácnosti té rudy                                                                         |
| `lens`       | remove | celé číslo od 0 do 32767              | Odebere stupně všech rud, které se těží s touto čočkou, podle její hodnoty metadat                             |
| `whitelist`  | remove | id biomu nebo seznam id biomů         | Odebere stupně, jejichž whitelist obsahuje kterýkoli z těchto biomů. Id biomu, které neexistuje, neodebere nic |
| `blacklist`  | remove | id biomu nebo seznam id biomů         | Odebere stupně, jejichž blacklist obsahuje kterýkoli z těchto biomů. Id biomu, které neexistuje, neodebere nic |
| `output`     | add    | předmět nebo `#<název rudy>`, povinné | Ruda. Název rudy ze slovníku použije její první položku                                                        |
| `lens`       | add    | celé číslo od 0 do 32767, povinné     | Čočka podle metadat, která ji těží. Pokud už ruda má položku, Industrial Foregoing zachová čočku této položky  |
| `weight`     | add    | celé číslo, 1 nebo více, povinné      | Jak často se najde oproti ostatním rudám na stejné výšce                                                       |
| `minY`       | add    | celé číslo od 0 do 255, povinné       | Nejnižší výška, ve které se najde                                                                              |
| `maxY`       | add    | celé číslo od 0 do 255, povinné       | Nejvyšší výška. `minY` nesmí být nad ní                                                                        |
| `whitelist`  | add    | seznam id biomů, volitelné            | Biomy, ve kterých se najde. Když se vynechá, kterýkoli biom                                                    |
| `blacklist`  | add    | seznam id biomů, volitelné            | Biomy, ve kterých se nenajde. Id biomu, které neexistuje, odmítne položku                                      |

Položka `remove` může držet `output`, `input`, `lens`, `whitelist` a `blacklist` najednou a odebere jen stupně, které odpovídají každému uvedenému klíči. Položka jen s `lens`, `whitelist` nebo `blacklist` je platná. Ruda, které nezbyde žádný stupeň, se z vrtu odebere.

Reload vrátí odebrané stupně zpět na jejich místo a přidané zahodí.

### Stroje Applied Energistics 2

Mosty Applied Energistics 2 se načtou, jen když je Applied Energistics 2 nainstalován. `appliedenergistics2:charger` je prostý most. Grinder, Inscriber, Attunement, Matter Cannon a Spatial jdou přes adaptér `appliedenergistics2_native`, takže jejich soubory mostu jmenují `machine` (`grinder`, `inscriber`, `attunement`, `cannon` nebo `spatial`) místo `class`, `add` a `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Most                             | Stroj                              | Klíče položky                                                                                                                                                                                                                                                                                                                 |
| -------------------------------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Charger                            | `item`, jeden předmět; `rate`, číslo, které Applied Energistics 2 omezí na 16000                                                                                                                                                                                                                                              |
| `appliedenergistics2:grinder`    | Grinder                            | `input`, jeden předmět; `output`, jeden předmět; `turns`, celé číslo, výchozí 8; `optional`, jeden předmět, volitelný; `optional_chance`, číslo, volitelné, výchozí 1.0; `second_optional`, jeden předmět, volitelný; `second_chance`, číslo, volitelné, výchozí 1.0                                                          |
| `appliedenergistics2:inscriber`  | Inscriber                          | `type`, `inscribe` nebo `press`, volitelné, výchozí `press`; `input`, seznam předmětů nebo názvů rud; `output`, jeden předmět; `top`, jeden předmět; `bottom`, jeden předmět                                                                                                                                                  |
| `appliedenergistics2:attunement` | Attunement (P2P tunely)            | právě jedno z `item` (jeden předmět nebo název rudy začínající `#`), `mod` (id modu) nebo `capability` (název třídy rozhraní capability, například `net.minecraftforge.energy.IEnergyStorage`); `tunnel`, jedno z `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Munice Matter Cannonu              | `item`, jeden předmět (jeho velikost se ignoruje); `weight`, číslo nula nebo více                                                                                                                                                                                                                                             |
| `appliedenergistics2:spatial`    | Bílá listina prostorového úložiště | `class`, název třídy tile entity, kterou prostorové úložiště smí přesouvat                                                                                                                                                                                                                                                    |

Položka `remove` pro Chargera bere `input`, předmět, a nic dalšího, protože nabíječka drží u každého předmětu jen rychlost. Přidání předmětu, který rychlost už má, rychlost změní, a reload staré hodnoty nevrátí. Grinder a Inscriber páruji položku `remove` podle `input` a `output`; `input` Inscriberu přijímá i název rudy začínající `#`. `add` Inscriberu potřebuje alespoň jedno z `top` a `bottom`. Grinder zaloguje `already has a recipe`, když je vstup obsazen. Když je `optional_chance` nebo `second_chance` zadaný bez svého předmětu, odmítne se. Položka `remove` pro Attunement bere `input`, předmět, id modu nebo název třídy capability. Položka `remove` pro Matter Cannon bere `input`, předmět. Položka `remove` pro Spatial bere `input`, název třídy. Přidání předmětu, který Attunement nebo Matter Cannon už drží, nahradí jeho starou hodnotu. Spatial odmítne třídu, která není tile entity, samotnou `TileEntity` a třídu, která už na seznamu je.

Odebraný recept Inscriberu zůstane v seznamech přijímaných vstupů a volitelných předmětů v Applied Energistics 2, protože jeho API je nemůže vymazat. Recept sám už neběží.

### Stroje Forestry

Mosty Forestry se načtou, jen když je Forestry nainstalován. Většina bere recept nebo palivo stroje jako argumenty jeho vlastního volání add, takže položka pojmenuje tyto argumenty jako klíče. Položka `remove` páruje podle vstupu a výstupu receptu a `{ "all": true }` stroj vyprázdní.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

Včelí a uhlíkové položky pojmenovávají druhy podle uid a bloky podle názvu:

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Most                           | Stroj                      | Klíče položky                                                                                                                                                                                                     |
| ------------------------------ | -------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpenter                  | `packagingTime`, int, nepovinné, výchozí 20; `liquid`, jedna tekutina, volitelná; `box`, jeden předmět, nepovinný, výchozí `empty`; `product`, jeden předmět; `materials`, `pattern`                              |
| `forestry:centrifuge`          | Centrifuge                 | `timePerItem`, int, nepovinné, výchozí 20; `resource`, jeden předmět; `products`, `map:stack:float` předmětů na šance; šance, která chybí, je 1.0                                                                 |
| `forestry:fabricator`          | Thermionic Fabricator      | `plan`, jeden předmět, nepovinný, výchozí `empty`; `molten`, jedna tekutina; `result`, jeden předmět; `pattern`, `pattern`                                                                                        |
| `forestry:fabricator_smelting` | Thermionic Fabricator melt | `resource`, jeden předmět; `molten`, jedna tekutina; `meltingPoint`, int                                                                                                                                          |
| `forestry:fermenter`           | Fermenter                  | `resource`, jeden předmět; `fermentationValue`, int, nepovinné, výchozí 100; `modifier`, float, nepovinné, výchozí 1.0; `output`, jedna tekutina; `liquid`, jedna tekutina, volitelná                             |
| `forestry:fermenter_ore`       | Fermenter (ore)            | `resource`, název ore dictionary; `fermentationValue`, int, nepovinné, výchozí 100; `modifier`, float, nepovinné, výchozí 1.0; `output`, jedna tekutina; `liquid`, jedna tekutina, volitelná                      |
| `forestry:moistener`           | Moistener                  | `resource`, jeden předmět; `product`, jeden předmět; `timePerItem`, int, nepovinné, výchozí 20                                                                                                                    |
| `forestry:squeezer`            | Squeezer                   | `timePerItem`, int, nepovinné, výchozí 20; `resources`, seznam jednoho až devíti předmětů; `liquid`, jedna tekutina; `remnants`, jeden předmět, nepovinný, výchozí `empty`; `chance`, int, nepovinné, výchozí 100 |
| `forestry:still`               | Still                      | `timePerUnit`, int, nepovinné, výchozí 100; `input`, jedna tekutina; `output`, jedna tekutina                                                                                                                     |
| `forestry:hygroregulator`      | Hygroregulator             | `resource`, jedna tekutina; `transferTime`, int; `tempChange`, float; `humidChange`, float                                                                                                                        |
| `forestry:squeezer_container`  | Squeezer (containers)      | `container`, jeden předmět; `time`, int; `remnants`, jeden předmět; `chance`, float                                                                                                                               |
| `forestry:fermenter_fuel`      | Fermenter fuel             | `item`, jeden předmět; `fermentPerCycle`, int; `burnDuration`, int                                                                                                                                                |
| `forestry:moistener_resource`  | Moistener resources        | `item`, jeden předmět; `product`, jeden předmět; `stage`, int; `moistenerValue`, int                                                                                                                              |
| `forestry:rain_substrate`      | Rainmaker substrates       | `item`, jeden předmět; `duration`, int, volitelné; `speed`, float                                                                                                                                                 |
| `forestry:bronze_engine_fuel`  | Bronze Engine fuel         | `fluid`, název tekutiny; `powerPerCycle`, int; `burnDuration`, int; `dissipationMultiplier`, int                                                                                                                  |
| `forestry:copper_engine_fuel`  | Copper Engine fuel         | `fuel`, jeden předmět; `powerPerCycle`, int; `burnDuration`, int                                                                                                                                                  |
| `forestry:generator_fuel`      | Electrical Engine fuel     | `fuel`, jedna tekutina; `eu`, int; `rate`, int                                                                                                                                                                    |
| `forestry:bee_product`         | Bee products               | `species`, uid druhu včely, například `forestry.speciesForest`; `output`, jeden předmět; `chance`, číslo nad 0 a nejvýše 1. `remove` dává uid druhu jako `input` a předmět jako `output`                          |
| `forestry:bee_specialty`       | Bee specialty products     | `species`, uid druhu včely; `output`, jeden předmět; `chance`, číslo nad 0 a nejvýše 1. `remove` dává uid druhu jako `input` a předmět jako `output`                                                              |
| `forestry:bee_mutation`        | Bee mutations              | `output`, `first` a `second`, uidy druhů včel; `chance`, číslo nad 0 a nejvýše 1; volitelné podmínky `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` a `time`                                |
| `forestry:charcoal_wall`       | Stěny milíře               | `block`, jeden blok; `amount`, int                                                                                                                                                                                |
| `forestry:charcoal_wall_state` | Stěny milíře (stav)        | `state`, jeden stav bloku; `amount`, int                                                                                                                                                                          |

Carpenter a Fabricator berou svou mřížku jako `pattern`. Jejich patterny nemají příznak zrcadlení a Forestry odmítá alternativní ingredienci `|`, takže každou alternativu zapište jako název ore dictionary. U Carpenteru lze `liquid` vynechat. `resources` Squeezeru je seznam, psaný jako `["minecraft:sugar"]`; samotný řetězec už nefunguje. `remnants` a `chance` u Squeezeru jdou spolu: zadejte obě, nebo žádnou. Položka `rain_substrate` bez `duration` je zpětný substrát, který Rainmaker bere jako výchozí disipační náboj. U `bronze_engine_fuel` se tekutina píše jen jménem, například `water`, a položka `remove` ji pojmenuje stejně. Výchozí položky `generator_fuel` používají zásobník 1 mB, takže balíček pro své palivo píše `"bio.ethanol 1"`.

Hygroregulátor a mosty paliv, které nemají produkt, nemají `output`, podle kterého se páruje, takže jejich položka `remove` dává jen `input`.

`remove` přeskočí Forestryho vlastní odebrání, takže Still a Fermenter drží tekutinu odebraného receptu v seznamech přijímaných tekutin a nádrž ji stále přijme. Stroj, který konfigurace Forestry vypíná, nemá seznam receptů a jeho most zaloguje, že jej nenašel. Seznamy paliv se plní během pre-inicializace Forestry, takže je most mění až potom.

`forestry:fermenter_ore` bere svůj `resource` jako holý název ore dictionary bez `#`, například `treeSapling`, a jinak má klíče, výchozí hodnoty a seznam receptů jako `forestry:fermenter`.

Včelí mosty pojmenovávají druh podle uid, například `forestry.speciesForest`, a druh, který není zaregistrovaný, položku přeskočí. `bee_product` přidá produkt, který včela daného druhu dělá v úlu, a `bee_specialty` přidá speciální produkt, který včela dělá jen tehdy, když je jubilující, tedy spokojená se svým okolím; každý bere `chance` nad 0 a nejvýše 1. `remove` pro oba dává uid druhu jako `input` a předmět jako `output`. Páruje podle předmětu, takže `chance` v položce se neporovnává a odebrání vezme produkt bez ohledu na jeho šanci.

`forestry:bee_mutation` přidá mutaci dvou rodičovských druhů do jednoho výsledku. `chance` je zlomek a Forestry ho ukládá jako celé procento zaokrouhlené, takže `0.2` je 20 procent. `secret` je true nebo false a označí mutaci jako tajnou, jak to Forestry dělá u svých vlastních tajných mutací. `temperature` a `humidity` jsou názvy, například `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (a `NONE`) a `ARID`, `NORMAL`, `DAMP`; s klíčem `max` vedle sebe dávají rozsah, a samotný klíč `max` se odmítne. `time` je `day` nebo `night`. Mutaci nelze dát typ biomu, rozsah dat ani požadavek na blok. `remove` bere jako `input` kterýkoli uid rodiče a jako `output` uid výsledku; samotné `output` odebere každou mutaci, která dělá ten druh.

Dva mosty pro uhlíkovou hromadu přidávají stěnu milíře. `forestry:charcoal_wall` bere celý blok v libovolném stavu a `forestry:charcoal_wall_state` jeden stav bloku, zapsaný jako `minecraft:stone[variant=granite]`. `amount` je, kolik dřevěného uhlí stěna přidá, od -7 do 54 při výchozím množství uhlí ve Forestry. Jiné množství Forestry odmítne a RDPL takovou položku zaloguje jako neúspěšnou. `remove` na kterémkoli z nich bere název bloku jako `input` a odebere každou stěnu, která se shoduje, ať ji přidal kterýkoli most, kdežto vlastní odebrání Forestry vezme jen první.

### Stroje IndustrialCraft 2

IndustrialCraft 2 existuje ve dvou verzích, které sdílejí id módu `ic2`: experimentální a IndustrialCraft 2 Classic, a jejich kód strojů se liší. Mosty pro experimentální verzi jsou popsány zde a v `requires` nesou položku `class:` z [Možnosti balíčku](02-how-packs-work.md#možnosti-balíčku), takže pod Classic zůstávají neaktivní. Mosty pro Classic jsou v další sekci.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

`input` se zapisuje jako `modid:item@meta*amount`, `OreDict:name*amount` nebo u tekutiny `Fluid:name*amount`. Když se `@meta` vynechá, je metadata 0, a `@*` odpovídá libovolným metadatům. `metadata` je text ve tvaru NBT složky, například `{minHeat:1000}`, a `{}`, když stroj žádnou nepotřebuje. Při `replace` nastaveném na `true` se existující recept pro stejný vstup nahradí. Neznámý předmět se zaloguje a položka se přeskočí.

| Most                         | Stroj                            | Klíče položky                                                                                 |
| ---------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------- |
| `ic2:macerator`              | Macerátor                        | `input`, `metadata`, `replace`, `outputs`, seznam předmětů                                    |
| `ic2:extractor`              | Extraktor                        | `input`, `metadata`, `replace`, `outputs`                                                     |
| `ic2:compressor`             | Kompresor                        | `input`, `metadata`, `replace`, `outputs`                                                     |
| `ic2:centrifuge`             | Tepelná odstředivka              | `input`, `metadata` s `minHeat`, `replace`, `outputs`                                         |
| `ic2:block_cutter`           | Řezačka bloků                    | `input`, `metadata` s `hardness`, `replace`, `outputs`                                        |
| `ic2:blast_furnace`          | Vysoká pec                       | `input`, `metadata` s `fluid` a `duration`, `replace`, `outputs`                              |
| `ic2:metal_former_extruding` | Tvářecí stroj (protlačování)     | `input`, `metadata`, `replace`, `outputs`                                                     |
| `ic2:metal_former_cutting`   | Tvářecí stroj (řezání)           | `input`, `metadata`, `replace`, `outputs`                                                     |
| `ic2:metal_former_rolling`   | Tvářecí stroj (válcování)        | `input`, `metadata`, `replace`, `outputs`                                                     |
| `ic2:ore_washing`            | Myčka rud                        | `input`, `metadata` s `amount`, `replace`, `outputs`                                          |
| `ic2:canner_bottle`          | Konzervovací stroj (plnění)      | `container`, `fill`, oboje zapsané jako `input`; `output`, jeden předmět                      |
| `ic2:canner_enrich`          | Konzervovací stroj (obohacování) | `fluid`, jedna tekutina; `additive`, zapsaný jako `input`; `output`, jedna tekutina           |
| `ic2:fermenter`              | Fermentor                        | `input`, název tekutiny; `inputAmount`; `heat`; `output`, název tekutiny; `outputAmount`      |
| `ic2:electrolyzer`           | Elektrolyzér                     | `input`, název tekutiny; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, seznam objektů |
| `ic2:semi_fluid_generator`   | Generátor polotekutiny           | `fluidName`; `energyPerMb`; `energyPerTick`                                                   |
| `ic2:fluid_heat_generator`   | Topeniště na kapalné palivo      | `fluidName`; `amount`; `heat`                                                                 |
| `ic2:liquid_heatup`          | Výměník tepla kapalin (ohřev)    | `fluidName`, studená tekutina; `fluidOutput`; `huPerMB`                                       |
| `ic2:liquid_cooldown`        | Výměník tepla kapalin (chlazení) | `fluidName`, horká tekutina; `fluidOutput`; `huPerMB`                                         |
| `ic2:matter_amplifier`       | Zesilovače Mass Fabricatoru      | `input`, `amplification`, `metadata`, `replace`                                               |
| `ic2:recycler_blacklist`     | Černá listina recyklátoru        | `input`                                                                                       |
| `ic2:recycler_whitelist`     | Bílá listina recyklátoru         | `input`                                                                                       |
| `ic2:scrapbox_drops`         | Výpadky Scrap Boxu               | `drop`, jeden předmět; `weight`, číslo vůči ostatním výpadkům                                 |

Položky `outputs` elektrolyzéru jsou objekty s `fluidName`, `fluidAmount` a `tankDirection`, jménem strany; to je druh `objects` z tabulky druhů argumentů pod [Strojové recepty](#strojové-recepty). Položka `remove` se páruje podle `input` a `output`, pokud seznam stroje drží obě. Fermentor a elektrolyzér páruje položku `remove` podle názvu výstupní tekutiny. Kapalná paliva, výměník tepla a seznamy recyklátoru nemají výstup, podle kterého by se páruje, takže jejich položky `remove` dávají jen `input`, a stejně je tomu u zesilovačů Mass Fabricatoru. Výpadky Scrap Boxu se páruje podle `output`, tedy předmětu. Stroje, které si drží cache receptů, od Macerátoru po seznamy recyklátoru, se po změně přestaví, jak je ukázáno výše u `refresh`, takže odebraný recept přestane fungovat hned. Klíče metadat uvedené v tabulce zadejte: recept Vysoké pece s `{}` má `fluid` a `duration` 0 a nikdy neběží.

U IndustrialCraft 2 nemá čtyři věci úložiště, které by most mohl změnit, a proto pro ně není most: samotné recepty recyklátoru (použijte dva seznamy výše), stroje, které vyprazdňují a plní nádoby s tekutinou, pec (čte vanilkové recepty pece, viz [Recepty pro pec a paliva](#recepty-pro-pec-a-paliva)), a pokročilé výrobní recepty, které jsou recepty stolu pro výrobu.

Fermentor a elektrolyzér také běží přes adaptér `ic2_native`, se stroji `fermenter` a `electrolyzer`, takže položka `remove` pro kterýkoli z nich se páruje podle názvu výstupní tekutiny a klíče `add` jsou ty z tabulky. Výpadky Scrap Boxu jdou přes týž adaptér, se strojem `scrapbox`. Po každé změně, odebrání, přidání nebo obnovení, most přepočítá kumulativní meze šance výpadků, takže zbylé výpadky sdílejí šanci podle svých vah.

### Stroje IndustrialCraft 2 Classic

Mosty Classic se načtou jen pod IndustrialCraft 2 Classic, který poznají podle položky `class:` ve svém `requires`. Každá položka `add` potřebuje `id`, název receptu podle vašeho výběru; duplicitní dostane příponu. Konzervovací stroj, jeho palivo a jeho opravné recepty jdou přes adaptér `ic2classic_native`, takže jejich soubory mostu jmenují `machine` místo `class`, `add` a `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Most                                | Stroj                        | Klíče položky                                                                                                                                                                                                          |
| ----------------------------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Macerátor                    | `id`; `input`, objekt s `stack` a `amount`; `output`, jeden předmět; `xp`, číslo, volitelné, výchozí 0                                                                                                                 |
| `ic2classic:compressor`             | Kompresor                    | `id`, `input`, `output`, `xp`, číslo, volitelné, výchozí 0                                                                                                                                                             |
| `ic2classic:extractor`              | Extraktor                    | `id`, `input`, `output`, `xp`, číslo, volitelné, výchozí 0                                                                                                                                                             |
| `ic2classic:sawmill`                | Pila                         | `id`, `input`, `output`, `xp`, číslo, volitelné, výchozí 0                                                                                                                                                             |
| `ic2classic:massfab_amplifier`      | Zesilovače Mass Fabricatoru  | `input`, jeden předmět; `amplification`, celé číslo; `id`, volitelné; výstup UU hmoty přidává IC2 Classic                                                                                                              |
| `ic2classic:recycler`               | Recyklátor                   | `id`, `input`, `output`                                                                                                                                                                                                |
| `ic2classic:electrolyzer_charge`    | Elektrolyzér (nabíjení)      | `id`; `input`, jeden předmět; `output`, jeden předmět; `energy`, celé číslo                                                                                                                                            |
| `ic2classic:electrolyzer_discharge` | Elektrolyzér (vybíjení)      | `id`, `input`, `output`, `energy`                                                                                                                                                                                      |
| `ic2classic:electrolyzer_both`      | Elektrolyzér (oběma směry)   | `id`, `input`, `output`, `energy`; jeden recept, který nabíjí i vybíjí                                                                                                                                                 |
| `ic2classic:fluid_generator`        | Generátor tekutin            | `fluid`, název tekutiny; `burnTicks`, celé číslo; `euPerTick`, číslo                                                                                                                                                   |
| `ic2classic:rare_earth`             | Extraktor vzácných zemin     | `value`, číslo; `items`, seznam předmětů                                                                                                                                                                               |
| `ic2classic:scrapbox`               | Výpadky Scrap Boxu           | `drop`, jeden předmět; `chance`, číslo                                                                                                                                                                                 |
| `ic2classic:canner`                 | Konzervovací stroj           | `container`, jeden předmět; `input`, předmět nebo jméno rudy začínající `#`; `output`, jeden předmět; `amount`, volitelné                                                                                              |
| `ic2classic:canner_fuel`            | Palivo konzervovacího stroje | `item`, jeden předmět; `amount`, povinné, od 1 do 1000000; `multiplier`, volitelné, výchozí 0                                                                                                                          |
| `ic2classic:canner_effect`          | Konzervovací stroj (efekt)   | `item`, jeden předmět; `effect`, celé číslo od 1 do 1023                                                                                                                                                               |
| `ic2classic:canner_repair`          | Konzervovací stroj (oprava)  | `item`, jeden poškoditelný předmět IC2 Classic; `meta`, celé číslo od 0 do 32767, volitelné, výchozí 32767; `input`, předmět nebo název rudy začínající `#`; `amount`, volitelné; `effect`, celé číslo od 1 do 1000000 |

U strojových mostů se položka `remove` páruje podle `input` a `output`. Generátor tekutin a extraktor vzácných zemin dávají jen `input` a Scrap Box dává `output`. Položka `remove` u recyklátoru nemůže zastavit recyklování předmětu, protože předměty bez receptu se ve stroji samy vrátí na šrot. Recept elektrolyzéru, který funguje oběma směry, je jedna položka v `ic2classic:electrolyzer_both`; odebrání z něj vyjme oba směry, kdežto odebrání v nabíjecím nebo vybíjecím mostu nechá druhý směr. Když je `id` už použité, most ho zkusí jako `id_2`, `id_3` a tak dál až do 99, pak to vzdá. Po změně Scrap Boxu most přepočítá šance výpadků sám.

`ic2classic:canner_repair` vypisuje opravné recepty konzervovacího stroje, takže položka `remove` se páruje podle `input` a `all` na úrovni souboru je vymaže.

`ic2classic:canner_effect` nastavuje, které id efektu konzervovací stroj dá předmětu. `add` předmětu přiřadí id efektu a položka `remove` pojmenuje `item` a odebere mu jeho id efektu. Samotný efekt, tedy to, co id dělá, když se předmět konzervuje, je kód v IC2 Classic, takže balíček může jen připojit předmětu existující id; nové efekty jsou v [referenci](11-reference.md) pod Vynechané stroje.

IndustrialCraft 2 Classic nemá most pro pec (čte vanilkové recepty pece), pokročilé výrobní recepty (jsou to recepty stolu pro výrobu), registr skenování rud ani registr teleportérů, z nichž žádný není seznamem strojových receptů.

### Stroje Extra Utilities 2

Mosty Extra Utilities 2 se načtou jen tehdy, když je Extra Utilities 2 nainstalován. Pec, drtič, začarovač, rezonátor a deset generátorů jdou přes adaptér `extrautils2_native` a každý soubor mostu jmenuje stroj nebo generátor jako `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Needs a rainbow" }
  ]
}
```

| Most                               | Stroj                      | Klíče položky                                                                                                                                 |
| ---------------------------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Pec                        | `input`, jeden předmět; `output`, jeden předmět; `energy`, nepovinné, výchozí 2000; `time`, nepovinné, výchozí 200                            |
| `extrautils2:crusher`              | Drtič                      | `input`, `output`; `secondary` a `chance` společně, volitelné; `energy`, nepovinné, výchozí 4000; `time`, nepovinné, výchozí 200              |
| `extrautils2:enchanter`            | Začarovač                  | `input`, `output`; `lapis`, celé číslo; `gem`, jméno rudy; `energy`, povinné; `time`, nepovinné                                               |
| `extrautils2:resonator`            | Rezonátor                  | `input`, `output`; `energy`, celé číslo; `ownerTag`, `true` nebo `false`; `requirementText`, nepovinné; `rainbow`, nepovinné, výchozí `false` |
| `extrautils2:generator_tnt`        | Generátor TNT              | `input`, jeden předmět; `energy`, celkové RF; `rate`, RF za tik, povinné                                                                      |
| `extrautils2:generator_pink`       | Růžový generátor           | `input`, `energy`, `rate`, povinné                                                                                                            |
| `extrautils2:generator_netherstar` | Generátor netherové hvězdy | `input`, `energy`, `rate`, povinné                                                                                                            |
| `extrautils2:generator_ender`      | Ender generátor            | `input`, `energy`, `rate`, povinné                                                                                                            |
| `extrautils2:generator_dragon`     | Generátor draka            | `input`, `energy`, `rate`, povinné                                                                                                            |
| `extrautils2:generator_ice`        | Ledový generátor           | `input`, `energy`, `rate`, povinné                                                                                                            |
| `extrautils2:generator_death`      | Generátor smrti            | `input`, `energy`, `rate`, povinné                                                                                                            |
| `extrautils2:generator_lava`       | Lávový generátor           | `energy`, `rate`; `fluid`, název tekutiny; `amount`, v mB                                                                                     |
| `extrautils2:generator_redstone`   | Redstonový generátor       | `energy`, `rate`; `item`, předmět nebo jméno rudy; `count`; `fluid`; `amount`                                                                 |
| `extrautils2:generator_slime`      | Slizový generátor          | `energy`, `rate`; `item`; `count`; `item2`, předmět s jeho počtem                                                                             |

U pece, drtiče a začarovače je `energy` celkové RF, které výroba spotřebuje, a `time` je doba zpracování v tikách (1 až 1000000). Začarovač vyžaduje `energy`; bez `time` použije rychlost začarovače 40 RF za tik. `secondary` a `chance` u drtiče musí být zadané obě, nebo ani jedno. U rezonátoru `rainbow` nastavené na `true` nechá recept postupovat jen tehdy, když Rainbow Generator na stejné frekvenci dodává energii, a nastaví text požadavku na „[Requires an active Rainbow Generator]“, pokud `requirementText` nedá jiný text. Bez `rainbow` jen `requirementText` mění zobrazený text. Uzavření `shouldProgress` rezonátoru (funkce v Groovy) nemá datovou podobu, takže ji balíček nastavit nemůže; `rainbow` pokrývá základní případ.

První skupina generátorů bere jeden spalitelný předmět. Jeho doba hoření je `energy` dělená `rate`, a `rate` je povinné. Ledový generátor bere i sníh, protože sníh je jedno z jeho paliv. Poslední tři generátory berou recept se zobrazenými vstupy a klíč, který stroj nemá, se odmítne. Položka `remove` páruje předmět, u drtiče `input` a `output`. Vestavěné recepty pece Extra Utilities 2 kopírují vanilkové tavení, takže `remove` na `extrautils2:furnace` je nikdy nezasáhne: odeberte je přes vanilkové tavení (viz [Recepty pro pec a paliva](#recepty-pro-pec-a-paliva)) a most použijte jen k přidání receptů pouze pro pec. Výchozí recept růžového generátoru nemá uvedené vstupy, takže ho `remove` nikdy neodebere. Most začarovače se otevře až poté, co Extra Utilities 2 nastaví své stroje, a generátory i ostatní stroje obnoví odebraný recept na jeho původním místě při znovunačtení.

Šest generátorů nemá most. Generátory pece, survivalist a přetaktování používají vanilkové doby hoření, které se mění přes obsluhu paliv Forge. Generátory lektvarů, začarování a kulinářský počítají výstup z předmětu, takže pro ně neexistuje seznam receptů.

Most Grid Power (`extrautils2:grid_power`) nastavuje násobitel výkonu, škálování a základní výkon pasivního generátoru. Každá položka jmenuje `generator`, jeden z typů pasivních generátorů Extra Utilities 2, porovnaný bez ohledu na velikost písmen. Zadejte `multiplier`, `scaling`, `basePower` nebo kterékoli z nich dohromady. `basePower` je základní výkon generátoru v GP, tedy číslo, které Extra Utilities 2 zobrazuje jako „Base Power Given“: výstup generátoru se násobí vaší hodnotou dělenou původní hodnotou, takže Solární panel s `basePower` 3 dá třikrát tolik než obvykle, a hodnota rovná původní nic nezmění. Popisek dál ukazuje původní číslo. Úroveň výkonu uzavření se měnit nedá. Na tomto mostu není `remove`: vyjměte položku ze souboru, nebo celý balíček, a znovu načtěte, a hodnoty generátoru se vrátí přesně na původní.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Klíč         | Povinný                                          | Typ             | Výchozí               | Význam                                                                                                                 |
| ------------ | ------------------------------------------------ | --------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Ano                                              | Text            | žádný                 | Typ pasivního generátoru. Chyba vypíše přijímané názvy.                                                                |
| `multiplier` | Jedno z `multiplier`, `scaling` nebo `basePower` | Číslo nebo text | Hodnota před balíčkem | Číslo od 0 do 1000000, nebo jedno z `constant`, `solar`, `lunar` nebo `wind`.                                          |
| `basePower`  | Jedno z `multiplier`, `scaling` nebo `basePower` | Číslo           | Hodnota před balíčkem | Číslo od 0 do 1000000, základní výkon generátoru v GP. Výstup se škáluje podle něj oproti původnímu základnímu výkonu. |
| `scaling`    | Jedno z `multiplier`, `scaling` nebo `basePower` | Pole čísel      | Hodnota před balíčkem | Dvojice prahu výkonu (GP, 0 až 1000000000, rostoucí) a činitele (0 až 1), například `[80, 0.66, 160, 0.5]`.            |

### Botania

Mosty Botania se načtou jen tehdy, když je Botania nainstalována. Většina jsou prosté mosty, které své klíče uvádějí v souboru mostu. Speciální květiny, typy lektvarů, položky Lexikonu, stránky Lexikonu a mapování Lexikonu jdou přes adaptér `botania_native`, takže jejich soubory mostu jmenují `machine` místo `class`, `add` a `list`. Agregační builder Botania Tweaks a jeho stránky jdou přes stejný adaptér (viz Botania Tweaks níže). Toto jsou známá omezení:

- Odebrání podle výstupu odebere i recepty z rudního slovníku, které ten předmět vyrábějí.
- Odebrání výstupu speciální květiny (Lékárna z okvětních lístků) odebere každý recept lékárny pro speciální květinu, protože výstupy se porovnávají bez NBT.
- Odebraný recept se na své stránce Lexikonu dál zobrazuje.
- Manová infuze, alchymie a konjurace sdílejí jeden seznam receptů, takže odebrání podle výstupu v jednom mostu odebere i odpovídající recepty zbylých dvou.
- Recept, jehož vstupem je nádoba s tekutinou, se nikdy neshoduje s výběrem podle jména tekutiny.
- Umístěná květina, jejíž klíč byl odebrán, zůstane ve světě a nedělá nic.
- Stránky receptů Lexikonu (výroba, infuze, runa, okvětní lístek, elfí) berou první recept, jehož výstup odpovídá položce a meta záznamu, bez NBT; stránka výroby bere id `recipe` nebo seznam id; stránka lektvaru bere `brew` a text `bottom`. `remove` na `botania:lexicon_entry` s `input` nastaveným na `#<název kategorie>` odebere každou položku v té kategorii, a na `botania:lexicon_page` s `input` nastaveným na `#<název položky>` odebere stránky dané položky.
- Mapování receptu Lexikonu určuje, která položka a stránka se pro předmět v Lexikonu otevře. Odebrání mapování zruší jen mapování; stránka zůstane.
- `remove` na `botania:mana_infusion` s `input` nastaveným na `#catalyst:<blok>` nebo `#catalyst:<blok>:<meta>` odebere recepty sdíleného seznamu, které používají ten katalyzátorový blok, například `#catalyst:botania:alchemycatalyst`; recept bez katalyzátoru na to nikdy nesedí. Jen manová infuze má roli katalyzátoru.
- Květina přidaná s `mini` se při reloadu balíčku odebere spolu se svou miniaturní květinou; odebrání květiny od Botanie samotné neodebere její Chibi květinu, která zůstává pod vlastním klíčem.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Most                       | Stroj                                    | Klíče položky                                                                                                                                                                                                                                                                                                                                                                                |
| -------------------------- | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Lékárna z okvětních lístků               | `output`, jeden předmět; `inputs`, seznam ingrediencí                                                                                                                                                                                                                                                                                                                                        |
| `botania:brew`             | Typy lektvarů                            | `brew`, objekt s `key`, `name`, `color`, `cost`, `effects`, `incense` a `bloodPendant`; `color` je volitelné, výchozí 16777215 (0xFFFFFF); každý efekt má `potion`, `duration` a `amplifier`; `incense` a `bloodPendant` jsou volitelné, `true` nebo `false`, výchozí `true`, a `false` drží lektvar mimo vonné tyčinky nebo krevní přívěsek. Odebrání bere klíč lektvaru `key` jako `input` |
| `botania:brew_recipe`      | Recepty lektvarů                         | `brew`, klíč typu lektvaru; `inputs`, seznam ingrediencí                                                                                                                                                                                                                                                                                                                                     |
| `botania:elven_trade`      | Elfský obchod                            | `outputs`, seznam předmětů; `inputs`, seznam ingrediencí                                                                                                                                                                                                                                                                                                                                     |
| `botania:flower_menu`      | Kreativní nabídka květin                 | `key`, klíč speciální květiny                                                                                                                                                                                                                                                                                                                                                                |
| `botania:flowers`          | Speciální květiny (adaptér)              | `key`; `class`, třída květiny; `mod`, volitelné, výchozí `botania`; `mini`, volitelné, třída miniaturní květiny, registrovaná jako `<key>Chibi` s jejím podpisem, položkou tabulky miniaturních květin a receptem manové infuze, který z květiny udělá tuto variantu                                                                                                                         |
| `botania:knowledge`        | Typy znalostí Lexikonu                   | `id`; `color`, název barvy, volitelné, výchozí `RESET`; `autoUnlock`, `true` nebo `false`, volitelné, výchozí `false`                                                                                                                                                                                                                                                                        |
| `botania:lexicon_category` | Kategorie Lexikonu                       | `name`; `icon`, objekt s `path`; `priority`, celé číslo, volitelné, výchozí 5                                                                                                                                                                                                                                                                                                                |
| `botania:lexicon_entry`    | Položky Lexikonu (adaptér)               | `name`; `category`; `icon`, volitelné; `priority`, volitelné, `true` nebo `false`; `knowledge`, volitelné, id typu znalosti; `extra`, předmět nebo seznam, volitelné                                                                                                                                                                                                                         |
| `botania:lexicon_page`     | Stránky Lexikonu (adaptér)               | `entry`, název položky Lexikonu; `type`; `name`; `index`, volitelné; `resource` u obrázku; `entity` a `size` u stránky entity, `size` celé číslo od 1; `recipe` u stránky výroby, jedno id nebo seznam; `output` u stránky okvětí, runy, infuze nebo elfí, jeden předmět nebo seznam; `brew` a `bottom` u stránky lektvaru                                                                   |
| `botania:lexicon_mapping`  | Mapování receptů Lexikonu (adaptér)      | `stack`, jeden předmět; `entry`, název položky Lexikonu; `page`, celé číslo od 0 do poslední stránky položky. Přidání se odmítne, když předmět už má mapování, položka je neznámá nebo je stránka mimo rozsah. Odebrání bere namapovaný předmět jako `input`, nebo `#<název položky>` pro všechna mapování položky                                                                           |
| `botania:magnet_block`     | Černá listina magnetických bloků many    | `block`, jméno bloku; `meta`, celé číslo                                                                                                                                                                                                                                                                                                                                                     |
| `botania:magnet_item`      | Černá listina magnetických předmětů many | `item`, jeden předmět                                                                                                                                                                                                                                                                                                                                                                        |
| `botania:mana_alchemy`     | Manová alchymie                          | `output`, jeden předmět; `input`, jedna ingredience; `mana`, celé číslo, volitelné, výchozí 100                                                                                                                                                                                                                                                                                              |
| `botania:mana_conjuration` | Manová konjurace                         | `output`, jeden předmět; `input`, jedna ingredience; `mana`, celé číslo, volitelné, výchozí 100                                                                                                                                                                                                                                                                                              |
| `botania:mana_infusion`    | Manová infuze                            | `output`, jeden předmět; `input`, jedna ingredience; `mana`, celé číslo, volitelné, výchozí 100; `catalyst`, stav bloku, volitelné, například `botania:alchemycatalyst`                                                                                                                                                                                                                      |
| `botania:orechid`          | Orechid                                  | `ore`, jméno rudy; `weight`, celé číslo                                                                                                                                                                                                                                                                                                                                                      |
| `botania:orechid_ignem`    | Orechid Ignem                            | `ore`, jméno rudy; `weight`, celé číslo                                                                                                                                                                                                                                                                                                                                                      |
| `botania:pure_daisy`       | Čistá sedmikráska                        | `input`, stav bloku; `output`, stav bloku; `time`, volitelné, celé číslo                                                                                                                                                                                                                                                                                                                     |
| `botania:rune_altar`       | Runový oltář                             | `output`, jeden předmět; `mana`, celé číslo; `inputs`, seznam ingrediencí                                                                                                                                                                                                                                                                                                                    |

Odebrání podle `input` vezme recepty, které mají všechny zadané vstupy; s `exact: true` se musí vstupy receptu shodovat přesně se zadanou množinou.

### Pracovní stoly

Pracovní stoly ArmorPlus, Avaritia Extreme Crafting Table, stůl Extended Crafting a kovadlina Better With Mods sdílejí jeden formát receptů. Každý most se načte, jen když je jeho mód nainstalovaný. Recept je tvarový (`pattern` a `key`), nebo netvarový (`ingredients`), nikdy obojí. Položka `remove` odebere recepty podle `output` nebo `input`; `{ "all": true }` na těchto mostech není povoleno. Reload vrátí zpět, co bylo odebráno, a zahodí, co bylo přidáno.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

Pracovní stůl Pyrotech bere stejný formát receptu v `recipe` a `name`, s volitelným nástrojem: `tool` je předmět nebo `#<název ore>`, který hráč musí držet, a `toolDamage` je poškození, které každé vytvoření na něm způsobí. Mosty `pyrotech:worktable_blacklist` a `pyrotech:worktable_whitelist` přidávají id vanilkového receptu (`recipe`) do seznamů pracovního stolu; cesta `*` vezme celý mód, jako `minecraft:*`. `stages`, volitelné, je strom fází, který hráč potřebuje k použití toho receptu, jako v sekci Pyrotech níže.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Klíč položky  | Kde    | Hodnota                                                               | Co dělá                                                                                                                                                                                                                                                      |
| ------------- | ------ | --------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`       | remove | předmět nebo `#<název ore>`                                           | Sedí na jakoukoli ingredienci                                                                                                                                                                                                                                |
| `output`      | remove | předmět                                                               | Sedí na výsledek                                                                                                                                                                                                                                             |
| `output`      | add    | předmět jako `mod:item meta*count`, povinné                           | Výsledek a jeho počet                                                                                                                                                                                                                                        |
| `pattern`     | add    | seznam řádků                                                          | Tvarová mřížka, jeden řetězec na řádek, mezera pro prázdné pole; každý řádek stejně dlouhý a v rámci velikosti stolu                                                                                                                                         |
| `key`         | add    | objekt jednoho znaku, jehož hodnoty jsou předměty nebo `#<název ore>` | Co znamená každý znak vzoru; každý klíč musí být použit. Název ore bez předmětů je odmítnut                                                                                                                                                                  |
| `ingredients` | add    | seznam předmětů nebo `#<název ore>`                                   | Netvarové vstupy, nejvýš tolik, kolik má stůl slotů                                                                                                                                                                                                          |
| `mirrored`    | add    | `true` nebo `false`, volitelné                                        | Zda sedí i zrcadlený vzor; výchozí `false` u Avaritia Extreme Crafting Table, stolů Extended Crafting, kovadliny Better With Mods, pracovního stolu Pyrotech a infuzéru Better With Addons, jinak `true`. ArmorPlus sedí oběma směry, ať toto nastaví cokoli |
| `tier`        | add    | celé číslo od 0 do 4, volitelné                                       | Jen Extended Crafting: `1` Basic, `2` Advanced, `3` Elite, `4` Ultimate; `0`, výchozí, sedí na každý dost velký stůl                                                                                                                                         |
| `shape`       | remove | `shaped` nebo `shapeless`, volitelné                                  | Omezí remove na tvarové nebo netvarové recepty; samo o sobě odebere každý recept daného tvaru. Stoly Extended Crafting je nerozlišují, takže tam se zaloguje chyba a nic se neodebere                                                                        |

| Most                        | Stůl                                    | Mřížka         |
| --------------------------- | --------------------------------------- | -------------- |
| `armorplus:workbench`       | ArmorPlus Workbench                     | 3 x 3          |
| `armorplus:high_tech_bench` | ArmorPlus High-Tech Bench               | 5 x 5          |
| `armorplus:ulti_tech_bench` | ArmorPlus Ulti-Tech Bench               | 7 x 7          |
| `armorplus:champion_bench`  | ArmorPlus Champion Bench                | 9 x 9          |
| `avaritia:extreme_crafting` | Avaritia Extreme Crafting Table         | 9 x 9          |
| `extendedcrafting:table`    | Stoly Extended Crafting                 | 3 x 3 až 9 x 9 |
| `betterwithmods:anvil`      | Better With Mods Soulforged Steel Anvil | 4 x 4          |

Omezení: kovadlina Better With Mods také craftí každý vanilkový recept, který se do ní vejde, a `remove` dosáhne jen na vlastní seznam kovadliny. Pracovní stůl Pyrotech také craftí vanilkové recepty, pokud je jeho blacklist neskrývá, a `remove` dosáhne jen na vlastní seznam. „Blacklist everything“ se nenabízí; místo toho vypište vanilkové recepty nebo `mod:*`.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) bere klíče mostu stolu výše kromě `tier`, na mřížce 3 x 3. `time` je doba craftění v celých sekundách, 1 nebo víc; když chybí, nastaví ji konfigurace módu. `remove` odebírá recepty podle `output` nebo `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) bere `inputCount` předmětů na výrobu a `catalyst` leží ve slotu katalyzátoru a je volitelný: výchozí je `extendedcrafting:material 11` a konfigurační hodnota `default_catalyst` se nečte. `consumeCatalyst` je výchozí false. `powerCost` je celkové RF a `powerRate` RF za tik; když chybí, platí výchozí hodnota z konfigurace. Odebrání podle `input` odebere i recepty, které používají tuto položku jako katalyzátor.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) bere `input` na jádru a `pedestals`, seznam předmětů nebo `#ore`. `cost` je celkové RF a `perTick` RF za tik; když chybí, platí výchozí hodnota z konfigurace. `cost` je celé číslo od 0 do 9223372036854775807.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Neutronium Compressor) bere `cost`, potřebný počet předmětů, volitelné, výchozí 300, a `ingredients`, seznam předmětů nebo `#ore`, z nichž je potřeba jeden. `absolute: true` přeskočí vyvažovací faktor Avaritie a `name` je jméno receptu.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` bere předměty `input` a `output` a volitelné `xp` (výchozí 0). `remove` podle `input` nebo `output` také zastaví stroj a skryje recept v JEI.

### Pyrotech

Mosty Pyrotech se načtou, jen když je Pyrotech nainstalovaný; `pyrotech:stages` navíc potřebuje Game Stages. Čtyři z nich nepřidávají recepty, mění nastavení Pyrotech stejně jako CraftTweaker, a každá položka pojmenuje, co mění, přes `target`. Jeden soubor stroje může kombinovat cíle. `remove` podle `input` dosáhne jen na `pyrotech:lists` a `pyrotech:fuel_modifier`, přes všechny jejich cíle; ostatní vrátíte tak, že položku smažete a načtete znovu, a nastavení se vrátí do původního stavu.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Uzel           | Co dělá                             |
| -------------- | ----------------------------------- |
| `<stage name>` | Hráč potřebuje tu fázi.             |
| `and`          | Každý uzel neprázdného seznamu.     |
| `or`           | Libovolný uzel neprázdného seznamu. |
| `not`          | Uzel nesmí platit.                  |

Cíle `pyrotech:stages`, jeden řádek na modul. Cíl se jmenuje podle svého pole v konfiguraci Pyrotech, malými písmeny, a `drying_rack_crude` se zobrazuje jako `crude_drying_rack`.

| Modul           | Cíle                                                                                                                                                                                                                                        |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

U cílů `pyrotech:lists` je `item` předmět, `#<název ore>` nebo předměty spojené `|`.

| Cíl                             | Co dělá                                                        |
| ------------------------------- | -------------------------------------------------------------- |
| `campfire_smelting_blacklist`   | Předměty, které ohniště nesmí tavit.                           |
| `campfire_smelting_whitelist`   | Předměty, které ohniště smí tavit.                             |
| `stone_oven_smelting_blacklist` | Předměty, které kamenná pec nesmí tavit.                       |
| `stone_oven_smelting_whitelist` | Předměty, které kamenná pec smí tavit.                         |
| `brick_oven_smelting_blacklist` | Předměty, které cihlová pec nesmí tavit.                       |
| `brick_oven_smelting_whitelist` | Předměty, které cihlová pec smí tavit.                         |
| `campfire_fuel_whitelist`       | Předměty, které ohniště smí spalovat.                          |
| `campfire_fuel_blacklist`       | Předměty, které ohniště nesmí spalovat; blacklist má přednost. |

`speed` u `pyrotech:biome_speed` je číslo, 1.0 je normál. Neznámý biom zaloguje chybu.

`value` u `pyrotech:fuel_modifier` násobí dobu hoření. Položky se kontrolují po řadě a počítá se první shoda.

„Blacklist everything“ nemá žádný most.

Stroje Pyrotech mají každý jeden most pro jeden stroj a berou recept daného stroje. Načtou se jen tehdy, když je Pyrotech nainstalovaný, a každý záznam bere `name`, registrační název receptu.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

S `tiers` true a bez `blade` je záznam receptem kamenné čepele tieru 0. Tiery 1 až 3 (pazourková a kostěná, železná a diamantová čepel) se přidají jako `<name>_tier_1` až `<name>_tier_3`, každý s vlastním časem a výstupem. Cihlová pila bere stejné klíče a stejnou výchozí čepel. Recept kamenné pily s `inherit` jde také do cihlové pily, a když je `tiers` true, jde jen jeho recept tieru 0.

| Most                                                     | Povinné klíče                                                                    | Volitelné klíče, s výchozími hodnotami                                                                                                              |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (ingredience, ve výchozím stavu `pyrotech:sawmill_blade_stone:*`), `tiers` (true nebo false), `inherit` (jen kamenná pila, true nebo false) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (text)                               |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                           |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` false                                                                                                                                    |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                              |

`failureItems` je seznam objektů, každý s `itemStack` a `weight`. Výchozí `hits` 8 u kovadliny a `toolUses` `[4,3,2,1]` u compacting bin jsou výchozí hodnoty konfigurace Pyrotech, zapsané do mostu. Změněná konfigurace se nebere v potaz, takže když balíček potřebuje jinou hodnotu, nastaví ji v záznamu.

### Advanced Mortars

Most `advancedmortars:mortar` se načte, jen když je Advanced Mortars nainstalovaný, a používá adaptér `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` vyjmenovává hmoždíře, které recept dostanou: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` nebo `emerald`. `output` je jeden předmět a `duration` celé číslo, 1 nebo více. `secondaryOutput` je volitelný druhý předmět a `secondaryChance` jeho šance od 0 do 1, výchozí 1.0. `inputs` je jeden až osm předmětů nebo názvů `#ore`. `remove` podle `input` nebo `output` odebere recept z každého typu hmoždíře, který ho má; `output` se shoduje i s vedlejším výstupem.

### Advanced Rocketry

Mosty Advanced Rocketry se načtou, jen když jsou nainstalované Advanced Rocketry a LibVulpes, a používají adaptér `advancedrocketry_native`. Každý stroj má vlastní most, pojmenovaný v klíči `machine`: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` a `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` je 1 nebo více a `power` 1 nebo více, ve vlastních jednotkách módu. `inputs` je seznam předmětů nebo názvů `#ore`, `fluidInputs` seznam tekutin s volitelným množstvím v milibucketech (1000, když se vynechá). `outputs` je seznam, jehož položky jsou předmět nebo objekt s `item` a `chance` (0 až 1, výchozí 1), a `fluidOutputs` seznam tekutin. Položka potřebuje alespoň jeden vstup některého druhu a alespoň jeden výstup některého druhu. `outputSize` je volitelné, 0 nebo více, a omezuje počet výstupů; 0 nebo chybějící hodnota žádný strop nenastaví. `remove` podle `input` nebo `output` funguje; `{ "all": true }` ne, protože tyto mosty používají adaptér. Každý stroj kontroluje počet vstupů a výstupů sám, jako GroovyScript: obloukové pec povoluje 11 otvorů a precizní montážní linka 6, a lisovací stroj na plechy bere jako vstupy jen bloky.

### Aether

Mosty Aetheru se načtou, jen když je nainstalovaný Aether (legacy). Přidávají do vlastních registrů Aetheru, takže `remove` záznam z registru odebere a opětovné načtení ho vrátí.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Most                    | Klíče                                  |
| ----------------------- | -------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (celé číslo) |
| `aether:enchanter_fuel` | `fuel`, `time`                         |
| `aether:freezer`        | `input`, `output`, `time`              |
| `aether:freezer_fuel`   | `fuel`, `time`                         |
| `aether:accessory`      | `item`, `type`                         |

`type` u `aether:accessory` je název jednoho z typů doplňků Aetheru, na velikosti písmen nezáleží. Oba mosty paliva a most doplňků nemají výstup, takže `remove` pojmenuje `input` (palivo nebo předmět).

### Alchemistry

Mosty Alchemistry se načtou, jen když je Alchemistry nainstalovaná. Pět jich je obyčejných mostů a `alchemistry:electrolyzer` používá adaptér `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Most                       | Klíče                                                          |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (tekutina), `output`                    |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (tekutina), `output`                                   |
| `alchemistry:liquifier`    | `input`, `output` (tekutina)                                   |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` je ve výchozím stavu false. `outputs` u dissolveru je objekt zapsaný jako v tabulce druhů výše: `groups`, seznam objektů s `items` (seznam předmětů) a `probability` (výchozí 1.0), plus `relativeProbability` (výchozí false) a `rolls` (výchozí 1). Dissolver se odebírá jen podle `input`.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

U elektrolyzéru je `input` tekutina s volitelným množstvím (1000, když se vynechá) a `electrolyte` volitelný předmět nebo název `#ore`. `consumption` je celé číslo od 0 do 100, výchozí 0. `outputs` je jeden až čtyři předměty a `chances` nejvýše dvě celá čísla od 0 do 100, popořadě pro třetí a čtvrtý výstup; vynechaná šance je 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` se načte, jen když je Arcane Archives nainstalovaný, a používá adaptér `arcanearchives_native`.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

Položka má jediný klíč, `recipe`, objekt s `name` (text), `result` (předmět) a `ingredients`, seznamem objektů, z nichž každý drží jeden `stack`: předmět nebo název `#ore` s volitelnou částí `* amount`, například `"#gemDiamond * 2"`. `refresh` mostu odebere recept podle jeho `name`, než ho RDPL při opětovném načtení vrátí do seznamu. `name` bez dvojtečky dostane jmenný prostor `arcanearchives`, kdežto jmenný prostor zapsaný sám zůstane; duplicitní název se odmítne. `remove` jde podle `input`, který odpovídá zásobníkům surovin, nebo podle `output`.

### Arcane World

Rituálové mosty Arcane World se načtou, jen když je Arcane World nainstalovaný. Každý přidává do registru rituálů jeden typ rituálu, takže každá položka bere `name` (název v registru, `mod:name`), `key` (překladový klíč) a `ingredients` (seznam předmětů nebo názvů `#ore`) plus klíče z tabulky.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Most                               | Další klíče                                    |
| ---------------------------------- | ---------------------------------------------- |
| `arcaneworld:ritual_arena`         | `entity`, id entity                            |
| `arcaneworld:ritual_command`       | `commands`, seznam textů                       |
| `arcaneworld:ritual_create_item`   | `result`, předmět                              |
| `arcaneworld:ritual_dragon_breath` | žádné                                          |
| `arcaneworld:ritual_dungeon`       | žádné                                          |
| `arcaneworld:ritual_summon`        | `entity`, id entity                            |
| `arcaneworld:ritual_time`          | `time`, celé číslo                             |
| `arcaneworld:ritual_weather`       | `weather`, název počasí, na velikosti nezáleží |

`remove` jde podle `input`, který se shoduje se surovinami rituálu, a `arcaneworld:ritual_create_item` také bere `output`. `arcaneworld:ritual_command` jen přidává. Přidaný rituál se při opětovném načtení znovu zahodí.

### Atum

Mosty Atum se načtou, jen když je Atum nainstalovaný. Každý přidává do vlastních seznamů receptů Atum, takže každá položka bere `name`, název receptu v registru.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Most                      | Klíče                                                       |
| ------------------------- | ----------------------------------------------------------- |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (číslo, výchozí 0) |
| `atum:kiln_ore`           | `name`, `input` (název ore), `output`, `experience?`        |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (celé číslo)         |
| `atum:quern_ore`          | `name`, `input` (název ore), `output`, `rotations`          |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                      |
| `atum:spinning_wheel_ore` | `name`, `input` (název ore), `output`, `rotations`          |

Mosty `_ore` berou jako text `input` název z ore dictionary, například `ingotIron`, a sdílejí seznam svého obyčejného mostu; oba druhy se čtou a odebírají podle `input` a `output`.

### The Aurorian

Mosty The Aurorian se načtou, jen když je The Aurorian nainstalovaný.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Most                          | Klíče                        |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Každé z `input1`, `input2` a `input` je jeden předmět nebo název `#` ore a musí se shodovat alespoň s jedním předmětem. `output` je jeden předmět. Všechny klíče jsou povinné a na žádném z obou mostů není žádný klíč volitelný.

`theaurorian:moonlight_forge` přidá jeden recept pro každou dvojici zásobníků, které se shodují s `input1` a `input2`. `theaurorian:scrapper` přidá jeden recept pro každý zásobník, který se shoduje s `input`.

### Better With Addons

Mosty Better With Addons se načtou, jen když je Better With Addons nainstalovaný. Dva z nich potřebují také modul Better With Mods: `betterwithaddons:packing` a `betterwithaddons:spindle` potřebují modul CondensedOutputs z Better With Mods a most, jehož třída chybí, se zaloguje a přeskočí.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Most                                   | Klíče                                     |
| -------------------------------------- | ----------------------------------------- |
| `betterwithaddons:drying_box`          | `input`, `output`                         |
| `betterwithaddons:soaking_box`         | `input`, `output`                         |
| `betterwithaddons:tatara`              | `input`, `output`                         |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`               |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`               |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`               |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                       |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`              |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`           |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`     |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                         |
| `betterwithaddons:lure_tree_blacklist` | `entity` (název záznamu v registru entit) |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?`  |

`input` je předmět, název `#ore` nebo předměty spojené `|`. `outputs` je seznam předmětů. `spirits`, `sand`, `amount` a `time` jsou celá čísla a `consumesSpindle` je true nebo false. `recipe` u infuseru je craftingový recept ve sdíleném formátu druhu `crafting`. `output` u `betterwithaddons:packing` je stav bloku, název bloku s volitelnými vlastnostmi jako v `minecraft:stone[variant=granite]`, a `jeiOutput` je předmět zobrazený v JEI. `betterwithaddons:lure_tree` nemá výstup, takže `remove` pojmenuje jídlo jako `input`. `betterwithaddons:rotting` bere `match` jako předmět, který hnije, `baseName` jako název stadia hnití a `rotted` jako předmět, na který se promění. Když se vynechají, `time` je výchozí hodnota konfigurace 72000, kterou změněná konfigurace nenásleduje, `baseName` je `food` a `rotted` je `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` přidá entitu na černou listinu stromu lákadla a `remove` pojmenuje entitu jako `input` podle názvu její třídy.

### Better With Mods

Mosty Better With Mods se načtou, jen když je Better With Mods nainstalovaný.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Most                            | Klíče                                                                                                                                                 |
| ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `betterwithmods:cauldron`       | `input` (seznam počítaných ingrediencí), `output` (seznam zásobníků), `heat?` (celé číslo), `ignoreHeat?` (true nebo false), `priority?` (celé číslo) |
| `betterwithmods:crucible`       | `input` (seznam počítaných ingrediencí), `output` (seznam zásobníků), `heat?` (celé číslo), `ignoreHeat?` (true nebo false), `priority?` (celé číslo) |
| `betterwithmods:heat`           | `input` (ingredience bloku), `heat` (celé číslo)                                                                                                      |
| `betterwithmods:hopper`         | `name` (text), `input` (počítaná ingredience), `output?` (seznam zásobníků), `inWorldItemOutput?` (seznam zásobníků)                                  |
| `betterwithmods:hopper_filters` | `name` (text), `filter` (ingredience), `filtered?` (seznam ingrediencí)                                                                               |
| `betterwithmods:kiln`           | `input` (ingredience bloku), `output` (seznam zásobníků), `heat?` (celé číslo), `ignoreHeat?` (true nebo false)                                       |
| `betterwithmods:mill`           | `input` (seznam počítaných ingrediencí), `output` (seznam zásobníků), `sound?` (text), `ticks?` (celé číslo), `priority?` (celé číslo)                |
| `betterwithmods:saw`            | `input` (ingredience bloku), `output` (seznam zásobníků)                                                                                              |
| `betterwithmods:turntable`      | `input` (ingredience bloku), `output?` (seznam zásobníků), `outputBlock?` (stav bloku), `rotations?` (celé číslo)                                     |

Ingredience bloku je objekt s klíčem `ingredient`, `{ "ingredient": "#ore" }` nebo `{ "ingredient": "mod:item meta" }`. Kiln, saw, turntable a heat ji berou. Název rudy v ingredienci bloku se načte do svých zásobníků, až most vznikne.

Počítaná ingredience je `#ore*N` nebo `mod:item meta*N`. Číslo za `*` je 1, když se vynechá. Cauldron, crucible, mill a hopper ji berou.

`heat` je výchozí 1, `ignoreHeat` false a `priority` 1 u cauldron a crucible. `heat` a `ignoreHeat` kilnu mají stejné výchozí hodnoty. U mill jsou `ticks` a `priority` výchozí 1 a `sound` se použije jen tehdy, když je zadán. `outputBlock` turntable je výchozí `minecraft:air` a `rotations` 1. `output` turntable a `output` a `inWorldItemOutput` hopperu jsou výchozí prázdný seznam, stejně jako seznam `filtered` u hopper filteru. `name` hopper filteru nemá výchozí hodnotu a zůstává povinný.

Položka `remove` bere `input`, `output` nebo `all`, jako u ostatních mostů. Heat a hopper filter berou jen `input` a `all`. U hopperu se `input` shoduje se vstupy a `output` s vloženým a světovým výstupem. U hopper filteru se `input` shoduje s názvem, filtrem nebo filtrovanými předměty. Odebrání z kilnu, pily nebo turntable také vymaže cache receptů daného stroje.

Kovadlina Better With Mods (`betterwithmods:anvil`) je popsána v části Pracovní stoly.

### The Betweenlands

Mosty The Betweenlands se načtou, jen když je The Betweenlands nainstalovaný. Jejich id používají id módu `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Most                                    | Klíče                                                                              |
| --------------------------------------- | ---------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`             |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                          |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                  |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                  |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                   |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                  |
| `thebetweenlands:purifier`              | `output`, `input`                                                                  |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                         |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, seznam předmětů                                        |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (seznam předmětů), `meta?` (celé číslo, výchozí 0) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (předmět, který hrnec přijímá)                                             |

Všechny předměty se zapisují jako `stack`; `fluid` je tekutina s volitelným množstvím. `amount`, `fuel`, `life` a `time` jsou celá čísla. Čas u smoking rack (`time`) je volitelný, ve výchozím stavu 1, a animator bere jedno z `result`, `lootTable` nebo `entity`. Animator se odebírá podle `input` nebo `result`, nebo podle `output` jako `#<id lootTable>` pro jeho tabulku kořisti, nebo jako `#<id registru entity>`, například `#minecraft:zombie`, pro jeho entitu. Most compost se odebírá jen podle `input` a ostatní podle `input` nebo `output`.

Most `thebetweenlands:steeping_pot` při reloadu nechává přijímané předměty prosakovat. `thebetweenlands:steeping_pot_accepted` a `thebetweenlands:steeping_pot_fluid` tuto část nahrazují: první přidá přijímané předměty, jeden `stack` na položku, a druhý přidá recept s tekutinou. Položka `remove` u `steeping_pot_accepted` se shoduje podle `stack`, a `all` na úrovni souboru vymaže každý přijímaný předmět.

### Quarry Plus

`quarryplus:workbench` se načte, jen když je Quarry Plus nainstalovaný, a používá adaptér `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` je název receptu; bez `:` jde do jmenného prostoru `rdpl`. `output` je jeden předmět a `energy` číslo větší než 0. `inputs` je seznam jednoho nebo více předmětů nebo názvů `#ore`, každý do jednoho slotu. Předmět nese počet jako `minecraft:iron_ingot 0*9`, název ore jako `#ingotIron*9`; vynechaný počet je 1. `remove` podle `input` nebo `output` funguje.

### Astral Sorcery

Mosty Astral Sorcery se načtou jen tehdy, když je Astral Sorcery nainstalován. Většina jsou prosté mosty, které své klíče uvádějí v souboru mostu. Oltář, souhvězdí, efekt mapy souhvězdí, strom perků, čtyři mosty šance na rudu a most výzkumu jdou přes adaptér `astralsorcery_native`, takže jejich soubory mostu jmenují `machine` místo `class`, `add` a `list`. Toto jsou známá omezení:

- Každá změna Astralu musí být v balíčku i na klientovi: deník, JEI a id receptů bere klient z vlastního registru a žádný paket je nesynchronizuje.
- Změny infuze přiřazují znovu id receptů uložená v umístěných infuzních oltářích.
- Infuze nemůže nastavit „consume multiple“.
- `constellation` u světelné transmutace, i u mostu pro blok, přijímá jen hlavní souhvězdí.
- Přidání k oltáři nemůže nastavit čas výroby a změny oltáře se nepředávají JEI.
- Změny výzkumu fungují jen na klientovi; dedikovaný server zaloguje jeden řádek a přeskočí je.
- `/rdpl reload` na dedikovaném serveru nedosáhne klientů. Po změně souhvězdí nebo stromu perků restartujte server i klienty.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Most                                        | Stroj                                     | Klíče položky                                                                                                                                                                                                                                                                          |
| ------------------------------------------- | ----------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `astralsorcery:altar`                       | Oltář hvězdného světla (adaptér)          | `tier`, jedna z hodnot `discovery`, `attunement`, `constellation` nebo `trait`; `id`; `output`; `rows`; `key`; `outer`, volitelné; `starlight`, volitelné, výchozí 1 a omezené na maximum tieru; `constellation`, volitelné; `attunement_slots`, `constellation_slots` a `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interakce tekutin v číši                  | `probability`, volitelné, celé číslo, výchozí 1; `fluid1` a `fluid2`, názvy tekutin; `action`, objekt s `chance1` a `chance2`, obojí volitelné, výchozí 1.0, a `result`                                                                                                                |
| `astralsorcery:fountain`                    | Fontána                                   | `fluid`, název tekutiny; `rarity`, celé číslo; `guaranteedAmount`, celé číslo; `additionalRandomAmount`, celé číslo                                                                                                                                                                    |
| `astralsorcery:grindstone`                  | Brusný kámen                              | `recipe`, objekt s `input`, jeden předmět, nebo `inputOre`, objekt s `ore`, jménem záznamu slovníku rud; `output`, jeden předmět; `chance`, celé číslo; `doubleChance`, číslo                                                                                                          |
| `astralsorcery:infusion`                    | Infuze hvězdným světlem                   | `output`, jeden předmět; `input`, jeden předmět; `consumptionChance`, volitelné, číslo, výchozí 0.05; `chalices`, volitelné, `true` nebo `false`, výchozí `true`                                                                                                                       |
| `astralsorcery:infusion_low`                | Infuze s nízkou spotřebou                 | `output`, jeden předmět; `input`, jeden předmět; `consumptionChance`, volitelné, číslo, výchozí 0.05; `chalices`, volitelné, `true` nebo `false`, výchozí `true`                                                                                                                       |
| `astralsorcery:light_transmutation`         | Světelná transmutace                      | `transmutation`, objekt s `input`, stav bloku; `output`, stav bloku; `cost`, číslo; `constellation`, volitelné, jméno hlavního souhvězdí                                                                                                                                               |
| `astralsorcery:light_transmutation_block`   | Světelná transmutace, vstup blok          | `input`, blok; `output`, stav bloku; `inputDisplay`, zásobník; `outputDisplay?`, zásobník, výchozí `empty`; `cost`, číslo; `constellation?`, jméno hlavního souhvězdí                                                                                                                  |
| `astralsorcery:lightwell`                   | Světelná studna                           | `catalyst`, jeden předmět; `fluid`, název tekutiny; `productionMultiplier` a `shatterMultiplier`, čísla; `color`, objekt s `rgb`                                                                                                                                                       |
| `astralsorcery:lightwell_nocolor`           | Světelná studna bez barvy                 | Klíče `astralsorcery:lightwell` bez `color`                                                                                                                                                                                                                                            |
| `astralsorcery:constellation_map_effect`    | Efekt mapy souhvězdí (adaptér)            | `constellation`; `enchantments`, seznam položek `enchantment`, `min`, `max` a volitelného `ignoreCompatibility`; `potions`, seznam položek `potion`, `min` a `max`                                                                                                                     |
| `astralsorcery:aevitas_ore_perk`            | Perk rudy Aevitas (adaptér)               | `ore`; `weight`, celé číslo                                                                                                                                                                                                                                                            |
| `astralsorcery:mineralis_ritual`            | Rituál Mineralis (adaptér)                | `ore`; `weight`, celé číslo                                                                                                                                                                                                                                                            |
| `astralsorcery:treasure_shrine`             | Svatyně pokladů (adaptér)                 | `ore`; `weight`, celé číslo                                                                                                                                                                                                                                                            |
| `astralsorcery:perk_void_trash_replacement` | Perk náhrady za odpad Prázdnoty (adaptér) | `ore`; `weight`, celé číslo                                                                                                                                                                                                                                                            |
| `astralsorcery:research`                    | Uzly výzkumu (adaptér)                    | viz Výzkum Astral Sorcery                                                                                                                                                                                                                                                              |
| `astralsorcery:constellation`               | Souhvězdí a podpisové předměty (adaptér)  | viz Souhvězdí Astral Sorcery                                                                                                                                                                                                                                                           |
| `astralsorcery:perk_tree`                   | Strom perků (adaptér)                     | viz Strom perků Astral Sorcery                                                                                                                                                                                                                                                         |
| `astralsorcery:stage_level_cap`             | Strop úrovně perků pro herní fázi         | `stage`, jméno herní fáze; `levelCap`, celé číslo od 1 do 100                                                                                                                                                                                                                          |
| `astralsorcery:stage_constellation`         | Objevení souhvězdí pro herní fázi         | `stage`, jméno herní fáze; `constellation`, celé jméno souhvězdí, například `astralsorcery.constellation.discidia`                                                                                                                                                                     |

`astralsorcery:light_transmutation_block` je světelná transmutace pro vstup blokem. `inputDisplay` je povinný, protože mod na vstupu blokem s prázdným zobrazením selže. `astralsorcery:lightwell_nocolor` bere klíče světelné studny bez `color` a žádnou barvu nezaregistruje, jako GroovyScript. Stejně jako u `astralsorcery:light_transmutation` přijímá `constellation` jen hlavní souhvězdí.

Brusný kámen bere v `recipe` buď `input`, nebo `inputOre`; s `inputOre` se semele každý předmět z toho záznamu slovníku rud. `astralsorcery:stage_level_cap` a `astralsorcery:stage_constellation` potřebují Astral Sorcery, CraftTweaker a Game Stages zároveň, protože je mod čte jen tehdy. Strop úrovně omezí úroveň perků hráče, dokud drží danou fázi. Souhvězdí, u něhož je uvedena alespoň jedna fáze, může objevit jen hráč, který drží některou z jeho fází, a souhvězdí bez fází zůstává otevřené všem.

### Souhvězdí Astral Sorcery

`astralsorcery:constellation` přidává a odebírá celá souhvězdí a jejich podpisové předměty, tedy předměty, které se dávají do papíru souhvězdí a do pláště.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Položka přidání s `type` vytvoří souhvězdí. Položka přidání s `constellation` dá podpisové předměty existujícímu souhvězdí.

| Klíč            | Hodnota                                                                                                                                  |
| --------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | `major`, `weak` nebo `minor`                                                                                                             |
| `name`          | Malá písmena, číslice a podtržítka. Celý název se stane `astralsorcery.constellation.<name>`                                             |
| `connections`   | Čáry, každá `[x1, y1, x2, y2]` s celými čísly od 0 do 29. Každý konec je hvězda a čára spojuje dvě různé hvězdy                          |
| `stars`         | Volitelné. Další hvězdy, každá `[x, y]` od 0 do 29                                                                                       |
| `color`         | Volitelné. Celé číslo, nebo text jako `0xE01903` nebo `#E01903`                                                                          |
| `phases`        | Jen u `minor`, a tam povinné. Seznam hodnot `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` a `WAXING3_4` |
| `signature`     | Seznam předmětů: `modid:item`, `modid:item:meta`, `#oreName` nebo `~fluid`. Volitelné u nového souhvězdí                                 |
| `constellation` | Úplný název souhvězdí, které dostane podpisové předměty                                                                                  |

V `remove` je `input` buď úplný název souhvězdí, nebo úplný název s `.signature` za ním, který odebere všechny jeho podpisové předměty, nebo předmět, který odebere podpisové předměty, jež ho přijímají.

Novému souhvězdí dejte tyto jazykové klíče: `astralsorcery.constellation.<name>` pro jeho název a `astralsorcery.constellation.<name>.info` pro řádek o jeho tématu. Deník ukazuje ještě `.effect`, `.enchantments`, `.capeeffect`, `.ritual` a `.trait` za stejným názvem, pokud existují.

Toto jsou omezení:

- Nové souhvězdí typu `weak` nebo `major` lze objevit a naladit, ale nemá rituál, efekt pláště ani kořenový perk. Rituální podstavec s jeho krystalem nedělá nic.
- Přidání nebo odebrání souhvězdí mění, na kterých nocích se objevují všechna souhvězdí, i v existujících světech.
- Odebrání souhvězdí navždy odladí hráče, kteří na něj byli naladěni. Jeho sběratelské krystaly zmizí bez dropu a papíry z něj se promění v jiné souhvězdí. Co hráči objevili, se zachová a vrátí se, když se souhvězdí přidá zpět.
- Odebrané jméno nikdy nepřidávejte zpět jako jiný druh, `minor` místo `weak` nebo `major` či naopak: jeho krystaly způsobí pád hry.
- Nikdy neodebírejte všechna `weak` a `major` souhvězdí: vylepšení krystalů potřebuje alespoň jedno.
- Změna podpisových předmětů přepíše recepty na papír souhvězdí a plášť a deník. Ostatní recepty oltáře si své předměty ponechají.
- Po reloadu svět s vypnutým `doDaylightCycle` nemá na obloze žádné souhvězdí, dokud pravidlo znovu nezapnete.

### Strom perků Astral Sorcery

`astralsorcery:perk_tree` odebírá perky a jeho položky přidání dělají každá jednu operaci, pojmenovanou v `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                        | Klíče                                                                                                                                                                                                                                                                      |
| --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                   | `perk`. Perk zůstane ve stromu a jeho bonusy atributů přestanou působit                                                                                                                                                                                                    |
| `modify`                    | `perk`; `multiplier`, od 0.001 do 1000, násobí to, co perk dává                                                                                                                                                                                                            |
| `move`                      | `perk`; `x` a `y`, celá čísla od -1000 do 1000, bod, který žádný jiný perk nedrží                                                                                                                                                                                          |
| `connect` nebo `disconnect` | `perk` a `to`, dva perky                                                                                                                                                                                                                                                   |
| `add`                       | `perk`, nové id s vaším jmenným prostorem; `x` a `y`; `connect`, seznam alespoň jednoho perku; `modifiers`, seznam položek `type`, atributu jako `astralsorcery.movespeed`; `mode`, jedna z hodnot `addition`, `added_multiply` nebo `stacking_multiply`; a `value`, číslo |
| `levels`                    | `cap`, nejvyšší úroveň perku, od 1 do 100; `xp`, zkušenosti, které stojí každá úroveň, jedno celé číslo na úroveň. Kterékoli z nich lze vynechat                                                                                                                           |

V `remove` zapište id perku s tečkou místo dvojtečky, `astralsorcery.mec_inc_ms_2`, protože text s dvojtečkou se čte jako předmět. `output` s hodnotou `base`, `root`, `major`, `key`, `epiphany` nebo `focus` odebere každý perk tohoto druhu.

Novému perku dejte jazykové klíče `perk.<namespace>.<path>.name` a `perk.<namespace>.<path>.desc`.

Toto jsou omezení:

- `disable` nezastaví speciální efekt klíčového ani kořenového perku. Chcete-li zastavit i ten, odeberte perk.
- Odebraný perk se z postupu hráče vyřadí při dalším startu serveru nebo světa a jeho bod se vrátí. Pokud se perk později vrátí, bod se mu znovu nevrátí. Volné body odebraného perku epifanie se zachovají.
- Hráči naladění na souhvězdí, jehož kořenový perk byl odebrán, nemají ve stromu žádný výchozí bod.
- Nižší strop úrovní neodebere žádné perky, ale hráč nad ním nemůže utrácet body, dokud se body nevrátí nad nulu.
- Po reloadu se hráči ve světě připojí znovu, aby změnu viděli. V jednohráčce se připojte znovu, než odemknete další perk. Hráč, který už má perk vytvořený přes `add`, si drží své staré hodnoty, dokud se server nebo svět nerestartuje.

### Výzkum Astral Sorcery

`astralsorcery:research` odebírá, přidává, přesouvá a propojuje uzly deníku. V `remove` je `input` název uzlu.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                        | Klíče                                                                                                                                                                                                                                                                                               |
| --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `node`, nebo bez `op`       | `name`, nový a jedinečný; `tab`, jedna z hodnot `discovery`, `exploration`, `attunement`, `constellation`, `radiance` nebo `brilliance`; `x` a `z`, celá čísla od -100 do 100, místo, které žádný jiný uzel nedrží; `icon`, předmět, nebo `texture`; `pages`; `connections`, volitelné, seznam uzlů |
| `move`                      | `name`, `x` a `z`                                                                                                                                                                                                                                                                                   |
| `connect` nebo `disconnect` | `from` a `to`, dva uzly                                                                                                                                                                                                                                                                             |

`texture` je objekt s `location`, jednou z hodnot `items`, `blocks`, `gui`, `misc`, `models`, `effect` nebo `environment`, a `name`, souborem v `assets/astralsorcery/textures/<location>/` bez `.png`. `rows` a `columns`, zadané spolu, načtou soubor jako sprite sheet.

| `type` stránky                                          | Zobrazuje                                                      |
| ------------------------------------------------------- | -------------------------------------------------------------- |
| `text`                                                  | Text jazykového klíče v `key`. `<NL>` v textu začne nový řádek |
| `empty`                                                 | Nic                                                            |
| `discovery`, `attunement`, `constellation` nebo `trait` | Recept oltáře té úrovně, který vyrobí `output`, předmět        |

Název nového uzlu je jazykový klíč `research.<NAME>.name`. Chcete-li uzel nahradit, odeberte ho a přidejte jeden se stejným jménem ve stejném souboru. Po reloadu otevřete záložku znovu, abyste změnu viděli.

### Bewitchment

Mosty Bewitchment se načtou jen tehdy, když je Bewitchment nainstalován. Jeho pec bere jako vstup jeden předmět, ne název ore dictionary.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Most                         | Klíče                                                                                                                                                                                                                                  |
| ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` nebo `item`, `gain?`, `multiplier?`                                                                                                                                                                                    |
| `bewitchment:athame_loot`    | `entity` (predikát entity), `loot` (seznam předmětů)                                                                                                                                                                                   |
| `bewitchment:brew`           | `name`, `input` (ingredience), `output?` (předmět), `effect` (objekt: `potion`, `duration`, `amplifier`), `outputCheck?` (ingredience, která potřebuje `output`)                                                                       |
| `bewitchment:cauldron`       | `name`, `input` (seznam ingrediencí), `output` (seznam předmětů)                                                                                                                                                                       |
| `bewitchment:curse`          | (jen odebrání)                                                                                                                                                                                                                         |
| `bewitchment:distillery`     | `name`, `input` (seznam ingrediencí), `output` (seznam předmětů)                                                                                                                                                                       |
| `bewitchment:fortune`        | (jen odebrání)                                                                                                                                                                                                                         |
| `bewitchment:frostfire`      | `name`, `input` (ingredience), `output` (předmět)                                                                                                                                                                                      |
| `bewitchment:incense`        | `name`, `input` (seznam ingrediencí), `effects` (seznam lektvarů), `time` (celé číslo větší než 0)                                                                                                                                     |
| `bewitchment:oven`           | `name`, `input` (předmět), `output` (předmět), `byproduct?` (předmět, ve výchozím stavu `empty`), `chance?` (číslo), `requiresJar?` (true nebo false, ve výchozím stavu false)                                                         |
| `bewitchment:pet`            | `entity` (registrační název entity)                                                                                                                                                                                                    |
| `bewitchment:ritual`         | `name`, `input` (seznam ingrediencí), `sacrifice?` (predikát entity), `output` (seznam předmětů), `remote?` (true nebo false), `time`, `startingPower`, `runningPower`, `small` (celá čísla větší než 0), `medium`, `big` (celá čísla) |
| `bewitchment:sigil`          | `name`, `input` (seznam ingrediencí), `output` (předmět)                                                                                                                                                                               |
| `bewitchment:spinning_wheel` | `name`, `input` (seznam ingrediencí), `output` (seznam předmětů)                                                                                                                                                                       |

Most `altar_upgrade` je adaptérový most. `type` je `cup`, `pentacle`, `sword` nebo `wand` a každá položka bere přesně jedno z: `state`, stav bloku, nebo `item`, předmět nebo název ore. `gain` je celé číslo a `multiplier` libovolné číslo, včetně desetinných a záporných; oba jsou při vynechání 0. Příkaz `remove` podle `output` jmenuje typ upgradu, například `cup`, a odebere každý upgrade tohoto typu. `curse` a `fortune` jen odebírají to, co seznam už drží.

Lektvar se odebírá podle `input`, který se shoduje i s registračním názvem jeho lektvaru, například `minecraft:strength`. Incense se odebírá podle `input` jako `#potion:<název lektvaru>`, například `#potion:minecraft:haste`. Rituál bez výstupu se zapíše jako `"output": []`, tedy prázdný seznam.

### Blood Arsenal

Mosty Blood Arsenal se načtou jen tehdy, když je Blood Arsenal nainstalován.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Most                              | Klíče                                                                                                                                        |
| --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodarsenal:sanguine_blacklist` | `class` (název třídy)                                                                                                                        |
| `bloodarsenal:sanguine_infusion`  | `output` (předmět), `cost?` (celé číslo, 0 ve výchozím stavu), `infuse` (předmět), `inputs` (seznam dvojic)                                  |
| `bloodarsenal:sanguine_modifier`  | `cost?` (celé číslo, 0 ve výchozím stavu), `modifier` (text), `levelMultiplier?` (celé číslo, 0 ve výchozím stavu), `inputs` (seznam dvojic) |

Každá dvojice v `inputs` je objekt s `left`, ingrediencí, a `right`, celým číslem. `left` může být také název ore s `#`, předměty spojené `|` (počítá se první), nebo `filter:<předmět, a|b nebo #ore>`, který bere `right` 0. `class` černé listiny je plný název třídy, vyhledaný podle jména.

### Blood Magic

Mosty Blood Magic se načtou jen tehdy, když je Blood Magic nainstalován.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Most                                | Klíče                                                                                                                                                                                                              |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bloodmagic:alchemy_array`          | `input` (ingredience), `catalyst` (ingredience), `output` (předmět), `texture?` (text)                                                                                                                             |
| `bloodmagic:alchemy_array_catalyst` | (jen odebrání)                                                                                                                                                                                                     |
| `bloodmagic:alchemy_table`          | `inputs` (seznam ingrediencí), `output` (předmět), `syphon?`, `ticks`, `minimumTier?` (celá čísla; syphon a minimumTier ve výchozím stavu 0)                                                                       |
| `bloodmagic:blood_altar`            | `input` (ingredience), `output` (předmět), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (celá čísla, ve výchozím stavu 0)                                                                               |
| `bloodmagic:meteor`                 | `catalyst` (předmět), `components` (seznam objektů), `explosionStrength?` (číslo, ve výchozím stavu 0), `radius` (celé číslo), `cost?` (celé číslo, nastaví se až po vytvoření meteoru, ve výchozím stavu 1000000) |
| `bloodmagic:sacrificial`            | `entity` (text), `value` (celé číslo)                                                                                                                                                                              |
| `bloodmagic:tartaric_forge`         | `inputs` (seznam ingrediencí), `output` (předmět), `minimumSouls?`, `soulDrain?` (čísla, ve výchozím stavu 0)                                                                                                      |
| `bloodmagic:tranquility_block`      | `block` (blok), `tranquility` (objekt: `type`, název typu tranquility, a `value`, číslo)                                                                                                                           |
| `bloodmagic:tranquility`            | `state` (stav bloku), `type` (text), `value` (číslo)                                                                                                                                                               |

Každá položka `components` meteoru je objekt s `weight`, celým číslem, a `oreName`, názvem ore dictionary. `cost` meteoru není součástí jeho konstruktoru; RDPL ho nastaví na meteor až po jeho vytvoření. Klíč `entity` u `sacrificial` je jméno entity bez jejího jmenného prostoru. Odebrání `sacrificial` podle `input` bere entitu jako `#minecraft:villager`; holé jméno se už neshoduje. `alchemy_array` se odebírá jen podle `input`, `alchemy_array_catalyst` se odebírá podle svého katalyzátoru a `tranquility_block` přidá hodnotu pro každý stav bloku.

`bloodmagic:alchemy_array_catalyst` nemá žádné položky `add`. Položka `remove` se shoduje s katalyzátorem podle `input`. `bloodmagic:tranquility_block` nastaví hodnotu tranquility pro každý stav bloku `block`.

### Botania Tweaks

Mosty Botania Tweaks se načtou jen tehdy, když je Botania Tweaks nainstalován. Agregační builder a stránky agregace jdou přes adaptér `botania_native`, takže jejich soubory mostu jmenují `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Most                                     | Klíče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botaniatweaks:agglomeration`            | `inputs` (seznam ingrediencí), `output` (předmět), `mana?`, `colorStart?`, `colorEnd?` (celá čísla; mana 500000 ve výchozím stavu a nejméně 1, barvy 0), `center`, `edge`, `corner` (stavy bloků), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (stavy bloků)                                                                                                                                                                                                                                                                                                                                         |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (předměty nebo názvy `#ore`), `output` (předmět), `mana?`, `colorStart?`, `colorEnd?` (mana 500000 a nejméně 1, barvy 255 a 65280 ve výchozím stavu); multiblok jako `center`, `edge`, `corner`, nebo `all`, nebo `checker` (objekt s `five` pro střed a rohy a `four` pro hrany), jedna ze tří forem, která se při vynechání bere jako livingrock uprostřed, lapis block na hranách a livingrock v rozích; náhrada jako `centerReplacement`, `edgeReplacement`, `cornerReplacement` (kterýkoli lze vynechat), nebo `allReplacement`, nebo `checkerReplacement`. Blok je `<mod>:<blok>` s volitelným `:<meta>` |
| `botaniatweaks:agglomeration_page`       | `entry`, jméno položky Lexikonu; `name`; `index?` (výchozí za poslední stránkou); a tytéž klíče receptu jako `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

Tři klíče `Replacement` jsou stavy bloků, které se ve výchozím stavu vynechávají. Odebrání podle `input` bere `#center:<blok>`, `#edge:<blok>` nebo `#corner:<blok>`, každé s volitelným `:<meta>`. `inputs` bere předměty nebo názvy ore, jako druh `ingredient`. Odebrání na `botaniatweaks:agglomeration` bere také `#mana:<množství>` a `#centerReplacement:<blok>`, `#edgeReplacement:<blok>`, `#cornerReplacement:<blok>`, a s `"exact": true` shodí celý recept, jako to dělá odebrání v CraftTweakeru, které barvy ignoruje. Aby se blok při dokončení receptu spotřeboval (`consumeCenter` v CraftTweakeru), dej náhradě `minecraft:air`. Mosty `agglomeration_multiblock` a `agglomeration_page` odebírají podle vstupního a výstupního předmětu; odebrání na mostu stránky bere `#<název položky>` nebo jméno stránky a zruší také mapování předmětu v Lexikonu.

### Botanic Additions

Mosty Botanic Additions se načtou jen tehdy, když je Botanic Additions nainstalován.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Most                     | Klíče                                                                                                    |
| ------------------------ | -------------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (předmět), `mana?` (celé číslo větší než 0, ve výchozím stavu 1), `inputs` (seznam ingrediencí) |

Seznam `inputs` bere předměty nebo názvy ore, jako druh `ingredient`.

### Calculator

Mosty Calculator se načtou jen tehdy, když je Calculator nainstalován. Každý stroj bere klíče svého vlastního druhu a každý most pojmenuje svůj stroj přes adaptér.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Most                               | Klíče                                                                              |
| ---------------------------------- | ---------------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 předmět nebo název ore), `outputs` (2 předměty)                        |
| `calculator:analysing_chamber`     | `slot`, `location` (celá čísla), `output` (předmět)                                |
| `calculator:atomic_calculator`     | `inputs` (3 předměty nebo názvy ore), `outputs` (1 předmět)                        |
| `calculator:calculator`            | `inputs` (2 předměty nebo názvy ore), `outputs` (1 předmět)                        |
| `calculator:conductor_mast`        | `input` (předmět nebo název ore), `value` (celé číslo), `output` (předmět)         |
| `calculator:extraction_chamber`    | `input` (předmět nebo název ore), `output` (předmět), `damaged?` (true nebo false) |
| `calculator:fabrication_chamber`   | `inputs` (seznam desek s obvody), `output` (předmět)                               |
| `calculator:flawless_calculator`   | `inputs` (4 předměty nebo názvy ore), `outputs` (1 předmět)                        |
| `calculator:glowstone_extractor`   | `input` (předmět nebo název ore), `value` (celé číslo)                             |
| `calculator:health_processor`      | `input` (předmět nebo název ore), `value` (celé číslo)                             |
| `calculator:precision_chamber`     | `inputs` (1 předmět nebo název ore), `outputs` (2 předměty)                        |
| `calculator:processing_chamber`    | `inputs` (1 předmět nebo název ore), `outputs` (1 předmět)                         |
| `calculator:reassembly_chamber`    | `inputs` (1 předmět nebo název ore), `outputs` (1 předmět)                         |
| `calculator:redstone_extractor`    | `input` (předmět nebo název ore), `value` (celé číslo)                             |
| `calculator:restoration_chamber`   | `inputs` (1 předmět nebo název ore), `outputs` (1 předmět)                         |
| `calculator:scientific_calculator` | `inputs` (2 předměty nebo názvy ore), `outputs` (1 předmět)                        |
| `calculator:starch_extractor`      | `input` (předmět nebo název ore), `value` (celé číslo)                             |
| `calculator:stone_separator`       | `inputs` (1 předmět nebo název ore), `outputs` (2 předměty)                        |

Seznamy `inputs` a `outputs` se zapisují jako text: název předmětu, nebo název ore s `#` před ním u vstupu. Předmětový vstup může končit SNBT, jako v `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` u extrakční komory je příznak a ostatní celá čísla se čtou tak, jak jsou zapsána.

### Compact Machines

Most Compact Machines se načte jen tehdy, když je Compact Machines nainstalován. Přidává k receptům miniaturizace.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Most                               | Klíče                                                                                                                                                                          |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `compactmachines3:miniaturization` | `name?`, `input` (předmět), `output` (předmět), `symmetrical?` (příznak), `ticks?` (celé číslo, ve výchozím stavu 100), `shape` (seznam vrstev), `keys` (objekt objektů klíčů) |

Každá vrstva `shape` je seznam řádků textu a každý znak řádku je jedna pozice. Mezera nebo `_` je vzduch. Každé písmeno v `keys` je objekt s `state`, blokem jako `modid:name` nebo `modid:name:meta`, a volitelným `ignoreMeta`, `nbt` (NBT zapsané jako text) a `reference` (předmět). Recept bez názvu dostane `rdpl:autogenerated_<n>`, první volné číslo. Název musí být jedinečný mezi recepty miniaturizace.

### Cyclic

Mosty Cyclic se načtou jen tehdy, když je Cyclic nainstalován.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Most                | Klíče                                                                                                                           |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (předmět), `output` (předmět), `time?` (celé číslo, ve výchozím stavu 10), `water?` (celé číslo, ve výchozím stavu 100) |
| `cyclic:hydrator`   | `inputs` (seznam předmětů), `output` (předmět), `water?` (celé číslo, ve výchozím stavu 25)                                     |
| `cyclic:melter`     | `inputs` (seznam předmětů), `fluidName` (text), `amount` (celé číslo)                                                           |
| `cyclic:packager`   | `output` (předmět), `inputs` (seznam předmětů)                                                                                  |
| `cyclic:solidifier` | `inputs` (seznam předmětů), `output` (předmět), `fluidName` (text), `amount` (celé číslo)                                       |

Klíč `fluidName` je název tekutiny a `amount` je množství tekutiny v milibuckech. Neznámý název tekutiny přeskočí položku a zapíše chybu do logu. Klíče `water` a `time` se ve výchozím stavu vynechávají, takže platí hodnoty z tabulky.

### Erebus

Mosty Erebus se načtou jen tehdy, když je Erebus nainstalován. Most materiálu kompostéru je adaptérový most.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Most                         | Klíče                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `erebus:composter_blacklist` | `item` (předmět)                                                                                                                                                                                                                                                                                                                                                                       |
| `erebus:composter_material`  | `material` (jeden z: `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (předmět)                                                                                                                                                                                                                                                                                                                                                                       |
| `erebus:offering_altar`      | `output` (předmět), `inputs` (seznam ingrediencí)                                                                                                                                                                                                                                                                                                                                      |
| `erebus:smoothie`            | `output` (předmět), `container` (předmět), `fluids` (seznam tekutin), `inputs` (seznam ingrediencí)                                                                                                                                                                                                                                                                                    |

Klíč `material` u `composter_material` jmenuje vanilkový materiál, jeden z názvů výše, který kompostér přidá do svého seznamu. Materiál, který seznam už drží, se nepřidá podruhé. Odebrání smoothie podle `input` bere `#container:<item>`, aby se shodovalo s nádobou.

### EssentialCraft

Mosty EssentialCraft se načtou jen tehdy, když je EssentialCraft nainstalován. Mosty obchodu s démonem, runy větru, magician table a radiating chamber jsou adaptérové.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Most                                | Klíče                                                                                                                                                                                              |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (předmět) nebo `entity` (registrační název), přesně jeden z nich                                                                                                                            |
| `essentialcraft:magician_table`     | `inputs` (seznam ingrediencí), `output` (předmět), `mru` (celé číslo)                                                                                                                              |
| `essentialcraft:magmatic_smeltery`  | `ore` (text), `output` (text), `color`, `amount?` (celá čísla, ve výchozím stavu 1)                                                                                                                |
| `essentialcraft:mithriline_furnace` | `input` (ingredience), `output` (předmět), `espe` (číslo), `count?` (celé číslo, ve výchozím stavu 1)                                                                                              |
| `essentialcraft:radiating_chamber`  | `inputs` (seznam ingrediencí), `output` (předmět), `mru` (celé číslo), `upper?`, `lower?` (čísla od 0 do 2, ve výchozím stavu 2.0 a 0.0), `modifier?` (číslo 1.0 nebo více, ve výchozím stavu 1.0) |
| `essentialcraft:wind_rune`          | `input` (předmět nebo název ore), `output` (předmět), `espe` (celé číslo, 1 nebo více)                                                                                                             |

Obchod s démonem se páruje a odebírá podle id entity, například `minecraft:zombie`. `input` runy větru je předmět nebo název ore s `#` před ním a její `espe` je celé číslo 1 nebo vyšší. Magician table bere 1 až 5 vstupů a radiating chamber 1 nebo 2; jiný počet se odmítne.

### EvilCraft

Mosty EvilCraft se načtou jen tehdy, když je EvilCraft nainstalován. Oba mosty jsou adaptérové.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Most                                  | Klíče                                                                                                                                                                                           |
| ------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `evilcraft:blood_infuser`             | `input` (předmět nebo název ore), `output` (předmět), `fluid` (název tekutiny), `amount` (celé číslo), `tier?` (celé číslo od 0 do 3), `duration?` (celé číslo), `xp?` (číslo)                  |
| `evilcraft:environmental_accumulator` | `input` (předmět nebo název ore), `output` (předmět), `input_weather`, `output_weather` (any, clear, rain nebo lightning), `duration?`, `cooldown?` (celá čísla), `speed?` (číslo, 0 nebo více) |

U akumulátoru mohou být `duration` a `speed` 0. Klíče počasí jsou povinné a berou jednu z hodnot `any`, `clear`, `rain` nebo `lightning`. Nenastavené `duration`, `cooldown` nebo `speed` použijí výchozí hodnotu z konfigurace EvilCraftu. U krevního infuzéru je nenastavený `tier`, `duration` nebo `xp` 0.

### ExtraBotany

Mosty ExtraBotany se načtou jen tehdy, když je ExtraBotany nainstalován.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Most                   | Klíče                                 |
| ---------------------- | ------------------------------------- |
| `extrabotany:pedestal` | `output` (předmět), `input` (předmět) |

Oba klíče berou jeden celý předmět, bez seznamu a bez názvu ore, a most podstavce je jediný most tohoto módu.

### Factory Tech

Mosty Factory Tech se načtou jen tehdy, když je Factory Tech nainstalován. Mosty centrifugy, magnetické centrifugy, hluboké vrtačky, říční mříže a rozebírače jsou adaptérové.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Most                            | Klíče                                                                                                                        |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (předmět nebo název `#ore`), `output?` (předmět), `fluidOut?` (tekutina), `fluidA` (tekutina), `fluidB?` (tekutina) |
| `factorytech:centrifuge`        | `input` (předmět nebo název `#ore`), `outputs` (seznam předmětů), `bad?` (true nebo false)                                   |
| `factorytech:compressor`        | `input` (předmět nebo název `#ore`), `fluidIn?` (tekutina), `output` (předmět)                                               |
| `factorytech:crucible`          | `input` (předmět nebo název `#ore`), `output` (tekutina)                                                                     |
| `factorytech:deep_drill`        | `output` (předmět), `weight?` (číslo, ve výchozím stavu 0)                                                                   |
| `factorytech:disassembler`      | `entity` (registrační název živé entity), `outputs` (seznam předmětů)                                                        |
| `factorytech:electroplater`     | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:grindstone`        | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:hightechfurnace`   | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:magnet_centrifuge` | `input` (předmět nebo název `#ore`), `outputs` (seznam předmětů), `bad?` (true nebo false)                                   |
| `factorytech:magnetizer`        | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:metalcutter`       | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:oredrill`          | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:reclaimer`         | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:refrigerator`      | `input` (tekutina), `output` (předmět)                                                                                       |
| `factorytech:river_grate`       | `weight?` (číslo, ve výchozím stavu 0), `output` (předmět), `bad?` (true nebo false)                                         |
| `factorytech:saw`               | `input` (předmět nebo název `#ore`), `output` (předmět), `bad?` (true nebo false)                                            |
| `factorytech:temperer`          | `input` (předmět nebo název `#ore`), `output` (předmět), `time?` (celé číslo, ve výchozím stavu 5)                           |

Příznak `bad?` je při vynechání false u každého stroje, který ho bere, včetně centrifug. Hodnoty `weight` vrtačky a říční mříže jsou čísla od 0 nahoru, ve výchozím stavu 0. Položka rozebírače se páruje a odebírá podle id entity, například `minecraft:zombie`, a její `entity` musí být živá entita.

### FutureMC

Mosty FutureMC se načtou jen tehdy, když je FutureMC nainstalován.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Most                     | Klíče                                                               |
| ------------------------ | ------------------------------------------------------------------- |
| `futuremc:blast_furnace` | `input` (ingredience), `output` (předmět)                           |
| `futuremc:campfire`      | `input` (ingredience), `output` (předmět), `duration` (celé číslo)  |
| `futuremc:composter`     | `input` (ingredience), `chance` (celé číslo od 0 do 100)            |
| `futuremc:smithing`      | `input` (ingredience), `material` (ingredience), `output` (předmět) |
| `futuremc:smoker`        | `input` (ingredience), `output` (předmět)                           |
| `futuremc:stonecutter`   | `input` (ingredience), `output` (předmět)                           |

Každý `input` a `material` bere předmět nebo název ore, jako druh `ingredient`. Most `composter` nemá výstup: přidá svůj `input` mezi platné předměty kompostéru s celým číslem `chance`. Most `smithing` bere dvě ingredience, `input` a `material`.

### HorsePower

Mosty HorsePower se načtou jen tehdy, když je HorsePower nainstalován.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Most                               | Klíče                                                                                                                                                      |
| ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (předměty, ve výchozím stavu žádné), `chance?`, `time` (celá čísla, chance ve výchozím stavu 0), `hand?` (true nebo false) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (předměty, ve výchozím stavu žádné), `chance?`, `time` (celá čísla, chance ve výchozím stavu 0), `hand?` (true nebo false) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (předměty, ve výchozím stavu žádné), `chance?`, `time` (celá čísla, chance ve výchozím stavu 0), `hand?` (true nebo false) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (předměty, ve výchozím stavu žádné), `chance?`, `time` (celá čísla, chance ve výchozím stavu 0), `hand?` (true nebo false) |
| `horsepower:press`                 | `input` (předmět), `output` (předmět)                                                                                                                      |
| `horsepower:press_fluid`           | `input` (předmět), `fluidOutput` (tekutina)                                                                                                                |

Příznak `hand` je ve výchozím stavu false u mostů strojů a true u ručních. Ruční řezací blok zahazuje i `secondary`. Mosty HorsePower se použijí znovu pokaždé, když HorsePower přenačte své vlastní recepty, takže jeho přenačtení zachová změny balíčku. Při výchozí konfiguraci HorsePoweru sdílí ruční verze brusného kamene a řezacího bloku seznam hlavního stroje.

### Ice and Fire

Mosty Ice and Fire se načtou jen tehdy, když je Ice and Fire nainstalován.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Most                    | Klíče                                 |
| ----------------------- | ------------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (předměty) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (předměty) |

Každá kovárna bere stejné tři předměty, `input`, `blood` a `output`, jak ukazují její klíče. Každá kovárna má vlastní seznam, takže ohnivá a ledová kovárna nesdílí recepty.

### Inspirations

Mosty Inspirations se načtou jen tehdy, když je Inspirations nainstalován.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Most                                 | Klíče                                                          |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (jen odebrání)                                                 |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

Mosty kotlíků nemají adaptérovou třídu. Jejich klíče se berou z JSON mostu. U mostů kotlíků je `input` objekt s `stacks`, seznamem předmětů (povinný), `needed` (výchozí 1) a `matched` (výchozí 1).

`boiling` je nepovinný a výchozí hodnota je null, což znamená kterýkoli stav varu. `levels` je povinný a celé číslo větší než 0, nejvýše do maximální úrovně kotlíku. `dye` je název výčtu, bez ohledu na velikost písmen. `inputPotion` a `outputPotion` jsou názvy registru typů lektvarů. `sound` je id zvukové události. `amount` u `cauldron_fill` je celé číslo.

U mostu rozbíjení kovadlinou jsou `input` a `output` stavy bloků. U mostu rozbíjení bloků kovadlinou je `input` id bloku a `output` stav bloku. Oba klíče jsou povinné. Chybějící nebo neznámý název se odmítne.

`inspirations:anvil_breaking` nemá `add`. Odebírá se podle `input`, který odpovídá libovolnému bloku daného materiálu. Odebrání podle jednoho z jeho bloků odebere celý materiál.

Selektory odebrání jsou `input` a `output`. U mostů kovadliny odpovídají dvojici vstup a výstup. `cauldron_mix` a `cauldron_brewing` nemají selektor, kterým by se k nim dalo dostat.

### Integrated Dynamics

Mosty Integrated Dynamics se načtou jen tehdy, když je Integrated Dynamics nainstalován.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Most                                         | Klíče                                                                                                |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

U lisů (squeezer) je `input` předmět, nebo název rudy s úvodním `#`. U sušicích pánví je `input` jen předmět.

Každá sušicí pánev potřebuje `input` nebo `input_fluid` a `output` nebo `output_fluid`. `input_amount` je povinný u `input_fluid` a `output_amount` u `output_fluid`. Každé množství je celé číslo od 1 výš.

`outputs` u lisu přijímá až 3 objekty. Každý má povinný `item` a nepovinný `chance`, výchozí 1, od 0 do 1. Lis potřebuje `outputs`, `fluid`, nebo obojí. `fluid` je výstupní tekutina a `amount` je u ní povinný, jako celé číslo od 1 výš.

`duration` je celé číslo od 0 výš, výchozí 10, u mechanického lisu a obou sušicích pánví. Základní lis nemá klíč `duration` a jeho recepty ukládají dobu 0.

Každá odmítnutá položka se zaloguje s důvodem a přeskočí.

Selektory odebrání jsou `input` a `output` a odpovídají jen předmětům. Výstup lisu odpovídá jeho výstupním předmětům. Výstup sušicí pánve odpovídá jejímu prvnímu výstupnímu předmětu. Strany s tekutinami se nečtou, takže žádný selektor odebrání neodpovídá tekutině.

### LazyAE2

Mosty LazyAE2 se načtou jen tehdy, když je nainstalován mod `threng`.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Most                 | Klíče                                |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

U agregátoru `inputs` přijímá jeden až tři záznamy, každý předmět nebo název `#oredict`, jiný počet se odmítne. U etcheru je `input` prostřední slot. `top` a `bottom` jsou nepovinné a chybějící slot odpovídá jen prázdnému slotu. U energizeru je `energy` povinný a přijímá celé číslo od 1 do 2147483647.

Název `#` bez předmětů ve slovníku rud se odmítne. Odebrání podle `input` nebo `output` odpovídá záznamu receptu. Obnovení přidá záznam zpět na konec seznamu receptů, ne na jeho původní místo.

### LightningCraft

Mosty LightningCraft se načtou jen tehdy, když je LightningCraft nainstalován.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Most                            | Klíče                                                  |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

U drtiče `input` přijímá předmět nebo název `#ore` a každý zásobník, který odpovídá, jde do jednoho receptu.

U transformace `inputs` přijímá jeden nebo více záznamů, každý předmět nebo název `#ore`. Každá kombinace voleb tvoří jeden recept. Prázdný seznam se odmítne.

U infuze `center` přijímá předmět nebo název `#ore` a každý odpovídající zásobník tvoří recept. Každý zásobník ve středu musí mít velikost 1, jinak se celý záznam odmítne. `inputs` je nepovinný a přijímá až čtyři záznamy, každý předmět nebo název `#ore`. Každá kombinace tvoří recept a pátý záznam se odmítne. Pokud chybí, recept nemá vstupy. `le` je výchozí 0 a přijímá celé číslo od 0 do 2147483647. `nbt_sensitive` přijímá true nebo false. Pokud chybí, recept je citlivý na NBT, když střed nebo kterýkoli vstupní zásobník nese NBT data.

Odebrání podle `input` u drtiče a infuze odpovídá vstupním zásobníkům, u infuze včetně středu. U transformace odebrání podle `input` odpovídá každému zásobníku v seznamu vstupů receptu.

### Magneticraft

Mosty Magneticraft se načtou jen tehdy, když je Magneticraft nainstalován.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Most                             | Klíče                                                                     |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` u předmětových strojů je předmět, nebo název rudy s úvodním `#`. Název rudy používá jen první předmět, který pro něj slovník rud uvádí, a název rudy bez předmětů se odmítne. Termopile nemá `input`, čte `state`.

`duration` a `ticks` jsou povinné, větší než 0 a nejvýše 1.0E9. `minTemperature`, `temperature` a `conductivity` jsou nepovinné, výchozí 0, a přijímají libovolnou hodnotu od -1.0E9 do 1.0E9.

`chance` u mlýnku je nepovinný, výchozí 0, od 0 do 1. `chance` u výstupu síta nebo žlabu je nepovinný, výchozí 1.0, větší než 0 a nejvýše 1.

`mode` u hydraulického lisu je nepovinný, výchozí `light`. Přijímá `light`, `medium` nebo `heavy` bez ohledu na velikost písmen. Jakýkoli jiný text se odmítne.

`state` u termopile je blok jako `modid:name` nebo `modid:name:meta`.

Klíče tekutin přijímají registrovaný název tekutiny, volitelně následovaný mezerou a množstvím. Množství je výchozí 1000. Název s předponou `modid:` se vrátí k názvu za dvojtečkou, když celý název není tekutinou.

`outputs` u síta přijímá 1 až 3 záznamy, každý s `item` a nepovinným `chance`. U žlabu přijímá jeden nebo více záznamů. Jednotka zplyňování potřebuje `output`, `fluidOutput`, nebo obojí.

Každý odmítnutý záznam se zaloguje s důvodem a přeskočí. Zástupné metadata se nerozbalují.

Selektory odebrání jsou `input` a `output`, čtené z vlastních getterů stroje. Hydraulický lis také přijímá v `input` `#mode:light`, `#mode:medium` nebo `#mode:heavy`. Odebrání záznamu termopile podle textu stavu bloku nebylo otestováno.

### Mystical Agriculture

Most Mystical Agriculture se načte jen tehdy, když je Mystical Agriculture nainstalován.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Most                              | Klíče             |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` je jeden předmět a `input` je jeden předmět nebo název rudy `#`. `input` musí odpovídat aspoň jednomu předmětu. Pro každý zásobník, který odpovídá, se přidá jeden recept, každý s počtem vstupu 1. Chybějící, nečitelný nebo prázdný `input` se zaloguje a záznam se nepřidá.

### Nature's Aura

Mosty Nature's Aura se načtou jen tehdy, když je Nature's Aura nainstalována.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Most                   | Klíče                                                                                                                                                                |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `naturesaura:altar`    | `name?` (text), `input` (předmět nebo #ore), `output` (předmět), `catalyst?` (předmět nebo #ore), `aura` (celé číslo, 1 nebo více), `time` (celé číslo, 1 nebo více) |
| `naturesaura:offering` | `name?` (text), `input` (předmět nebo #ore), `catalyst` (předmět nebo #ore), `output` (předmět)                                                                      |
| `naturesaura:ritual`   | `name?` (text), `sapling` (předmět nebo #ore), `output` (předmět), `time` (celé číslo, 1 nebo více), `input` (seznam 1 až 8 předmětů nebo #ore)                      |
| `naturesaura:spawning` | `name?` (text), `entity` (id entity), `aura` (celé číslo, 1 nebo více), `time` (celé číslo, 1 nebo více), `input` (seznam 1 nebo více předmětů nebo #ore)            |

Klíč `name` je nepovinný text. Když chybí nebo je prázdný, adaptér zapíše `rdpl:<machine>_<hex>`, počítá od `ffff` dolů a použije první id, které není v živé mapě receptů. Zadané jméno jde do receptu tak, jak je napsané, a adaptér žádný jmenný prostor nepřidává, takže ho zapište sami.

`altar` a `offering` berou jednu ingredienci v `input`. `altar` nemá katalyzátor, když chybí `catalyst`. `offering` vyžaduje `catalyst`. `ritual` bere sazenici v `sapling` a ingredience v seznamu `input`, až 8. `spawning` bere seznam `input` bez horní meze a `entity` musí být registrované id entity.

Celá čísla jsou od 1 do 2147483647 pro `aura` a `time`. Hodnota, která není celá nebo je mimo tento rozsah, se odmítne. Další odmítnutí: povinný klíč, který chybí nebo není text, prázdný seznam `input`, neznámý předmět nebo entita a název rudy bez předmětů. Neznámý klíč se zaloguje jako varování a ignoruje.

Záznam odebrání vybere recept podle jeho výstupu nebo podle `#naturesaura:<name>`. Výstup je výstup receptu, a `spawning` místo něj ukazuje své id entity. `altar` a `offering` také ukazují svůj katalyzátor jako `#catalyst:<id>` nebo `#catalyst:<id>:<meta>`, kde se meta vynechá u zástupné shody. `ritual` ukazuje svou sazenici stejně jako `#sapling:<id>` nebo `#sapling:<id>:<meta>` a své ingredience jako seznam vstupů. Katalyzátor a sazenice nejsou předmětové vstupy, takže je vybírají jen jejich tokeny. Tokeny pocházejí ze zásobníků, které ingredience odpovídá.

Každé znovunačtení vrátí změny mostu zpět a znovu použije balíček.

### PneumaticCraft

Mosty PneumaticCraft se načtou jen tehdy, když je PneumaticCraft nainstalován.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Most                                                               | Klíče                                                                                                         |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

Klíč tekutiny přijímá název z registru, volitelně následovaný mezerou a množstvím. Bez množství je tekutina 1000. Neznámý název, množství, které není celé číslo, nebo více než dvě části se odmítne. `fluid_input` u `liquid_fuel` a `xp_fluid` přijímá jen název, takže množství se tam odmítne.

U mostů Amadron přijímá `input` jeden předmět nebo název `#ore` a `fluid_input` tekutinu. `output` přijímá jeden předmět a `fluid_output` tekutinu. Když jsou zadány `input` i `fluid_input`, použije se `input`. Když jsou zadány `output` i `fluid_output`, použije se `fluid_output`. Každý zásobník vstupu `#ore`, který odpovídá, přidá jednu nabídku. Periodická nabídka, která už v seznamu je, se nepřidá znovu. Nabídky, které most přidá, se zapisují do konfiguračních souborů PneumaticCraft při vypnutí serveru a mohou přežít znovunačtení, jako u GroovyScript.

U termopneumatického mostu je `input` nepovinný. Bez něj má recept prázdný předmětový vstup. `input` přijímá jeden předmět nebo název `#ore` a každý odpovídající zásobník přidá jeden recept. `pressure` a `required_temperature` jsou výchozí 0 a přijímají záporné hodnoty.

`pressure` u tlakové komory je povinný a přijímá záporné hodnoty. `required_temperature` u plastového mixéru je výchozí 0, přijímá libovolné celé číslo a záporné hodnoty. Hodnoty, které nejsou čísla, nebo jsou NaN či nekonečné, se odmítnou.

U plastového mixéru je `meta` výchozí 0 a přijímá celé číslo od -1 do 32767. `allow_melting` a `allow_solidifying` jsou výchozí false a aspoň jeden z nich musí být true, jinak se záznam odmítne. `use_dye` je výchozí false.

U mostu výbuchu je `loss_rate` výchozí 0 a přijímá celé číslo od 0 do 2147483647. `input` přijímá jeden předmět nebo název `#ore` a každý odpovídající zásobník přidá jeden recept.

U montážních mostů každý odpovídající zásobník vstupu `#ore` přidá jeden recept. Program je dán strojem, takže vrtačka a laser mají každá svůj seznam. Montážní řetěz se přepočítá po každé změně.

U mostů chlazení tepelného rámu a tlakové komory je ingredience předmět, název `#ore`, nebo objekt s `ore` a `amount`. `amount` je výchozí 1 a přijímá celé číslo 1 nebo více. Název rudy, který slovník rud nezná, se odmítne. U tlakové komory `inputs` potřebuje jednu nebo více ingrediencí a `outputs` jeden nebo více předmětů.

U mostu tekutého paliva je `pressure` povinný a přijímá celé číslo od 1 do 2147483647. U mostu xp tekutiny je `ratio` ve stejném rozsahu a je povinný. Tekutina, která už je v tabulce, má svou hodnotu nahrazenu.

U mostu rafinerie je `temperature` výchozí 373. `outputs` musí obsahovat dvě až čtyři tekutiny; jedna nebo pět a více selže přidání. `input` a každý záznam v `outputs` je název tekutiny s volitelným množstvím v milibucketech za mezerou, například `oil 10`.

Selektory odebrání jsou prosté shody `input` a `output`. Obnovení vrátí odebranou nabídku Amadron zpět na její původní index.

### Primal Tech

Mosty Primal Tech se načtou jen tehdy, když je Primal Tech nainstalován.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Most                      | Klíče                                                                                                                                       |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `primaltech:clay_kiln`    | `input` (předmět nebo #ore), `output` (předmět), `cookTime?` (celé číslo, 0 až 1000000)                                                     |
| `primaltech:stone_anvil`  | `input` (předmět nebo #ore), `output` (předmět)                                                                                             |
| `primaltech:water_saw`    | `input` (předmět nebo #ore), `output` (předmět), `choppingTime?` (celé číslo, 0 až 1000000)                                                 |
| `primaltech:wooden_basin` | `inputs` (seznam 1 až 4 předmětů nebo #ore), `fluid` (název registrované tekutiny), `amount?` (celé číslo, 1 nebo více), `output` (předmět) |

Tyto mosty nepřijímají `name` a jejich recepty nemají název.

`cookTime` u `clay_kiln` a `choppingTime` u `water_saw` jsou výchozí 0, když chybí. `stone_anvil` nemá časový klíč, takže `cookTime` tam je neznámý klíč, zaloguje se a ignoruje. Každý z těchto tří mostů zaregistruje jeden recept pro každý zásobník, na který jeho vstup odpovídá, takže název rudy zaregistruje jeden recept pro každý zásobník v dané rudě.

U `wooden_basin` je `amount` výchozí 1 a jde od 1 do 2147483647. Každý slot `inputs` drží předmět nebo název rudy. Předmětový slot se rozbalí na každý zásobník, na který odpovídá, a název rudy zůstane jeden název na slot. Sloty se kombinují jako součin, takže most zaregistruje jeden recept pro každou kombinaci.

Odmítnutí: povinný klíč, který chybí nebo není text, neznámý předmět, název rudy bez předmětů, čas nebo množství mimo rozsah nebo necelé, `fluid`, který chybí nebo není registrován, seznam `inputs` mimo 1 až 4 položky, a neznámý výstup. Neznámý klíč se zaloguje jako varování a ignoruje.

Záznam odebrání vybírá podle vstupu a výstupu receptu. U `wooden_basin` jsou také zpřístupněny vstupní zásobníky a tekutina. Odebraný recept se při obnovení mostem vrátí na své původní místo v seznamu.

Každé znovunačtení vrátí změny mostu zpět a znovu použije balíček.

### ProdigyTech

Mosty ProdigyTech se načtou jen tehdy, když je ProdigyTech nainstalován.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Most                                                             | Klíče                                                        |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

Klíče `input`, `pattern` a `reagent` přijímají předmět jako `mod:item`, název `#ore`, `ore:name`, nebo holý název rudy. Holý název se počítá jako název rudy, jen když nemá dvojtečku a slovník rud ho zná. Každý odpovídající zásobník názvu rudy přidá jeden recept.

U `explosive`, `dampener` a `primordialis_reactor` musí předmětový `input` mít velikost zásobníku 1. Text předmětu s počtem vyšším než 1 se odmítne. Název rudy počet nenese.

U jednoduchých strojů je `time` výchozí hodnota z konfigurace ProdigyTech pro daný stroj a přijímá celé číslo 1 nebo více. U tepelné pily a rudné rafinerie je `secondary` jeden předmět a výchozí je žádný, a `chance` je výchozí 1 a musí být číslo od 0 do 1. Tyto dva klíče se u ostatních jednoduchých strojů odmítnou.

U atomického přetvořovače `outputs` potřebuje jeden nebo více předmětů. `weights` je nepovinný a když je zadán, musí obsahovat jedno celé číslo 1 nebo více pro každý výstup. Bez `weights` má každý výstup váhu 1. `primordium` je povinný a přijímá celé číslo od 1 do 100násobku maxima atomického přetvořovače v konfiguraci ProdigyTech. `time` je výchozí hodnota z konfigurace.

U výbuchové pece je `power` povinný a přijímá celé číslo 1 nebo více. `craft_per_reagent` je výchozí 1 a přijímá celé číslo 1 nebo více. Starý klíč `craftPerReagent` se odmítne. Bez `reagent` přidá každý vstup jeden recept bez reagentu. S `reagent` přidá každý reagent svůj vlastní recept.

U `explosive` a `dampener` je `power` povinný a přijímá libovolné celé číslo. Každý zdroj `input` se přidá jako přísada.

U soldereru přijímá `pattern` předmět nebo název rudy a každý odpovídající zásobník je jeden vzor. `input` je nepovinný a přijímá jeden předmět nebo název rudy. Každý odpovídající zásobník je jedna přísada. Bez `input` nemá recept žádnou přísadu. `gold` je povinný a přijímá celé číslo od 1 po maximální zlato soldereru v konfiguraci ProdigyTech. `time` je výchozí hodnota z konfigurace. Solderer a výbuchová pec nekontrolují velikost zásobníku.

U soldereru jsou selektory odebrání u `input` `#additive:<modid:item>` a `#additive:<modid:item>:<meta>`, které odpovídají receptům podle jejich zásobníku přísady, a `#no_additive`, který odpovídá receptům bez přísady. Zásobník vzoru a přísady odpovídají stále stejně.

U mostů Zorra je `enchantment` název z registru, například `minecraft:sharpness`, a neregistrovaný název se odmítne. `level` je povinný a přijímá celé číslo od 1 do 32767. Odebrání podle `input` odpovídá názvu kouzla v registru.

Kromě prostého vstupu a výstupu jsou jedinými selektory odebrání výše uvedené tokeny soldereru.

### ProjectE

Mosty ProjectE se načtou jen tehdy, když je ProjectE nainstalován.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Most                                                                      | Klíče                     |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

Most mobů přidává do seznamu mobů randomizéru a most mírumilovných do jeho seznamu mírumilovných. Každý bere jeden `entity`, id entity jako `minecraft:zombie`; neznámé id se zaloguje a záznam se přeskočí.

Most přeměny světa bere stavy bloků pro `input`, `output` a `alt`, zapsané jako název bloku s volitelnými vlastnostmi v hranatých závorkách, jako `minecraft:stone[variant=granite]`. `output` je to, co vytvoří prosté použití, a `alt`, který lze vynechat, to, co vytvoří použití při plížení.

Záznam randomizéru se odebírá podle jeho registrního id entity, zapsaného s křížkem před ním, jako `"input": "#minecraft:zombie"` u mostu mobů nebo `"input": "#minecraft:pig"` u mostu mírumilovných.

### Random Things

Mosty Random Things se načtou jen tehdy, když je Random Things nainstalován.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Most                   | Klíče                               |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` bere `first` a `second` jako předměty nebo názvy rud a `output` jako jeden předmět. `cost` je povinný a celé číslo od 1 výš. Pro každý pár zásobníků, který odpovídá `first` a `second`, se přidá jeden recept.

`randomthings:imbuing` bere `main` jako jeden předmět nebo název rudy, `inputs` jako seznam přesně 3 různých předmětů nebo názvů rud a `output` jako jeden předmět. Seznam, který nemá přesně 3 různé položky, se odmítne. Pro každou kombinaci odpovídajících zásobníků `main` a tří vstupů se přidá jeden recept.

### Roots

Mosty Roots se načtou jen tehdy, když je Roots nainstalován.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Most                        | Klíče                                                                                                                                                                                                                                                           |
| --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `roots:animal_harvest`      | `name?` (text), `entity` (id živé entity)                                                                                                                                                                                                                       |
| `roots:animal_harvest_fish` | `name?` (text), `output` (předmět), `weight` (celé číslo, 1 nebo více)                                                                                                                                                                                          |
| `roots:bark_carving`        | `name?` (text), `input` (předmět bloku), `output` (předmět)                                                                                                                                                                                                     |
| `roots:chrysopoeia`         | `name?` (text), `input` (předmět), `output` (předmět)                                                                                                                                                                                                           |
| `roots:fey_crafter`         | `name?` (text), `output` (předmět), `xp?` (celé číslo, 0 nebo více), `inputs` (přesně 5 předmětů nebo #ore)                                                                                                                                                     |
| `roots:flower_generation`   | `name?` (text), `flower` (stav bloku), `allowedSoils?` (0 až 64 předmětů nebo #ore)                                                                                                                                                                             |
| `roots:life_essence`        | `entity` (id živé entity)                                                                                                                                                                                                                                       |
| `roots:modifiers`           | `modifier?` (id modifikátoru), `spell?` (název kouzla), `disable_all?` (true nebo false); přesně jeden ze tří                                                                                                                                                   |
| `roots:mortar`              | `name?` (text), `output` (předmět), `inputs` (1 až 5 předmětů nebo #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (desetinné číslo, 0 až 1), `generate?` (true nebo false)                                                                   |
| `roots:moss`                | `input` (předmět bloku), `output` (předmět bloku)                                                                                                                                                                                                               |
| `roots:pacifist`            | `name?` (text), `entity` (id entity)                                                                                                                                                                                                                            |
| `roots:pyre`                | `name?` (text), `output` (předmět), `xp?` (celé číslo, 0 nebo více), `inputs` (přesně 5 předmětů nebo #ore), `burnTime?` (celé číslo, 0 nebo více)                                                                                                              |
| `roots:rituals`             | `ritual?` (název rituálu), `recipe?` (přesně 5 předmětů nebo #ore), `disabled?` (true nebo false), `properties?` (objekt), `disable_all?` (true nebo false); `disable_all` stojí samostatně                                                                     |
| `roots:runic_shear_block`   | `name?` (text), `state` (stav bloku), `replacement` (stav bloku), `output` (předmět), `display?` (předmět)                                                                                                                                                      |
| `roots:runic_shear_entity`  | `name?` (text), `entity` (id živé entity), `output` (předmět), `cooldown?` (celé číslo, 0 nebo více)                                                                                                                                                            |
| `roots:spells`              | `spell?` (název kouzla), `recipe?` (1 až 5 předmětů nebo #ore), `disabled?` (true nebo false), `properties?` (objekt), `sound?` (objekt), `costs?` (objekt), `clear_costs?` (true nebo false), `disable_all?` (true nebo false); `disable_all` stojí samostatně |
| `roots:summon_creature`     | `name?` (text), `entity` (id živé entity), `inputs` (1 až 10 předmětů nebo #ore)                                                                                                                                                                                |
| `roots:transmutation`       | `name?` (text), `start` (stav bloku), `state?` (stav bloku), `output?` (předmět); přesně jeden z `state` a `output`                                                                                                                                             |

Každý most bere `name` jako text. Název bez dvojtečky jde do jmenného prostoru `roots`, takže `grit` je `roots:grit`. Název s dvojtečkou se použije tak, jak je napsán. Bez `name` zapíše adaptér `roots:rdpl_<machine>_<N>`, kde N je první číslo od 1, jehož id není v živé mapě receptů. Prázdný nebo netextový název se odmítne. Klíče `modifiers`, `life_essence`, `moss`, `rituals` a `spells` nemají klíč `name`.

Nepovinné klíče mají tyto výchozí hodnoty. `xp` je 0. `allowedSoils` je prázdný seznam. Barvy mozaiky (mortar) `red1` až `blue2` jsou 1.0. `generate` je true. `burnTime` je 200. `cooldown` je 0. U `sound` je `enabled` true a `volume` 1.0. Ostatní nepovinné klíče nemají výchozí hodnotu: když chybí, nic se nemění.

Rozsahy: `weight` jde od 1 do 2147483647. `xp`, `burnTime` a `cooldown` jdou od 0 do 2147483647. Barvy mozaiky jdou od 0 do 1. `allowedSoils` obsahuje 0 až 64 předmětů. `inputs` obsahuje 1 až 10 u `summon_creature`, 1 až 5 u `mortar` a přesně 5 u `fey_crafter` a `pyre`. `recipe` obsahuje 1 až 5 u `spells` a přesně 5 u `rituals`. Celé číslo, které celé není, se odmítne.

Při `generate` true a jednom vstupu zaregistruje `mortar` pět receptů, `<name>_1` až `<name>_5`, každý s tolika kopiemi vstupu a počtem výstupu násobeným tímto číslem. Jakýkoli jiný počet vstupů nebo `generate` false zaregistruje jeden recept pod `name`. Odebráním základního názvu se odeberou všech pět. Generovaný název bere základ jako obsazený, když existuje `<name>_1`.

Záznam se odmítne, zaloguje a přeskočí, když chybí povinný klíč nebo má špatný typ, číslo je mimo rozsah nebo není celé, předmět, stav bloku, entita, modifikátor, kouzlo nebo bylina je neznámá, entita není živá tam, kde tabulka říká živá, seznam má špatný počet, `disable_all` nebo `clear_costs` není true nebo false, `generate` není true nebo false, `sound` není objekt, `costs` není objekt nebo jmenuje neznámou bylinu, `modifiers` nemá přesně jeden ze svých klíčů, `transmutation` má oba nebo žádný z `state` a `output`, nebo `runic_shear_block` nemá `display` a žádný předmět neodpovídá jeho stavu. Roots odmítne duplicitní název, třídu nebo sadu ingrediencí u summon creature jako neúspěšné přidání. Neznámý klíč se zaloguje jako varování a ignoruje.

Id modifikátoru bez dvojtečky se čte jako `roots:<id>`. Název kouzla bez dvojtečky se čte jako `roots:spell_<name>`, pokud už nezačíná na `spell_`. `spell` v `modifiers` vypne každý modifikátor, který kouzlo uvádí. `disable_all` nastavený na true v `modifiers` vypne každý zaregistrovaný modifikátor. V `spells` `disable_all` nastavený na true vypne každé kouzlo a v `rituals` každý rituál, který dostane také prázdný recept. Nastavený na false nedělá nic. V `spells` `clear_costs` nastavený na true vyprázdní tabulku nákladů, než se použije `costs`, a `costs` mapuje název byliny na množství, s odstraněným úvodním `roots:` z názvu. `properties` je objekt z názvu vlastnosti na hodnotu; neznámá vlastnost nebo hodnota, která nesedí, se zaloguje a přeskočí. Náklady modifikátorů nemají tvar JSON.

Záznam odebrání odpovídá tomu, co každý most zpřístupňuje. Název receptu je jedním z nich u každého mostu kromě `life_essence`, `moss`, `modifiers`, `spells` a `rituals`. `mortar` také zpřístupňuje svůj základní název, tedy název bez `_1` až `_5`. `runic_shear_block`, `runic_shear_entity` a `transmutation` odebírají podle názvu jako `#<name>`. Další zpřístupněné hodnoty jsou název třídy entity a id entity u `animal_harvest` a `pacifist`, id entity u `life_essence` a `runic_shear_entity`, seznamy ingrediencí u `fey_crafter`, `pyre`, `mortar` a `summon_creature`, id modifikátoru u `modifiers`, vstupní a výstupní zásobníky u `moss`, půdy a název bloku květiny u `flower_generation` a zobrazovaný předmět a odpovídající předměty u `runic_shear_block`. `spells` a `rituals` nezpřístupňují ani vstup, ani výstup, takže záznam odebrání nemůže žádný z nich vybrat.

Každé znovunačtení vrátí změny mostu zpět a znovu použije balíček. `pacifist` a `summon_creature` po každé změně přestaví své mapy tříd Roots, `moss` přestaví své mapy bloků, `runic_shear_entity` vymaže vygenerované recepty entit Roots a `animal_harvest` obnoví mezipaměť Roots.

### Rustic

Mosty Rustic se načtou jen tehdy, když je Rustic nainstalován.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Most                       | Klíče                                                                                             |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` bere `inputs` jako seznam jednoho nebo více předmětů nebo názvů rud, s nejvýše 2 záznamy, když je `advanced` false, a nejvýše 3, když je true. Právě jeden z `output` a `effect` je povinný. Objekt `effect` obsahuje `id` (id registrovaného lektvaru), `duration` a `amplifier`, a výsledek je elixír Rustic s tímto efektem. `modifier` potřebuje `advanced` nastavený na true, a `modifier` nebo `bottle`, který není předmětem nebo názvem rudy, se odmítne. `fluid` je výchozí `water`; `amount` je výchozí 125 a musí být celé číslo od 1 výš. `time` je výchozí 400 a musí být celé číslo od 1 výš. Kolik kterého vstupu recept bere, plyne z počtu u daného vstupu, takže `minecraft:gold_ingot 0*2` bere dva; název rudy bere jeden. `advanced` je výchozí false.

`rustic:crushing_tub` bere `input` jako jeden předmět nebo název rudy, `fluid` je povinný a nemá výchozí hodnotu. `amount` je povinný, celé číslo od 1 výš. `byproduct` je nepovinný předmět. Pro každý zásobník, na který vstup odpovídá, se přidá jeden recept.

`rustic:evaporating_basin` bere `fluid` (vstupní tekutina, povinná) a `amount` (povinný, celé číslo od 1 výš). `output` je jeden předmět. `time` je celé číslo od 1 výš a je výchozí podle `amount` tekutiny.

`rustic:brewing_barrel` se čte přes obecný třídní most, ne adaptér, takže jeho výchozí hodnoty a odmítnutí se zde neuvádějí.

### Silent's Gems

Most Silent's Gems se načte jen tehdy, když je Silent's Gems nainstalován.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Most                     | Klíče                                  |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` je jeden předmět. `cost` je povinný, celé číslo od 1 výš. `catalyst` je nepovinný předmět. `input` je jeden předmět nebo název rudy a přidá se jeden recept pro každý zásobník, který odpovídá. Chybějící, nečitelný nebo prázdný `input` se zaloguje a záznam se nepřidá.

Recept s katalyzátorem odpovídá také selektorům odebrání `#catalyst:<id>` a `#catalyst:<id>:<meta>`, kde `<id>` je název předmětu katalyzátoru v registru a `<meta>` jeho hodnota metadat.

### Tech Reborn

Mosty Tech Reborn se načtou jen tehdy, když je Tech Reborn nainstalován.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Most                                                                                                                                                                                                                                                                                       | Klíče                                                                                                      |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------- |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (celá čísla)                                                          |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                     |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                      |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                         |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                           |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                              |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                              |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                  |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (čísla větší než nula)                                                   |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` a `key`, nebo `ingredients` (výrobní mřížka), `output` (zásobník), `mirrored?` (true nebo false) |

Seznamy `input` a `output` berou tyto počty. U alloy_smelter, assembling_machine, chemical_reactor a solid_canning_machine `input` bere přesně 2 záznamy a `output` 1. U centrifuge `input` bere 1 až 2 záznamy a `output` 1 až 4. U compressor, extractor, grinder, plate_bending_machine a wire_mill oba berou 1 záznam (`output` 1). U strojů starého stylu `input` bere 1 až 2 záznamy u blast_furnace, distillation_tower, implosion_compressor a industrial_electrolyzer, a 1 záznam u industrial_grinder, industrial_sawmill a vacuum_freezer; scrapbox nemá `input`. `output` bere 1 až 2 záznamy u blast_furnace a implosion_compressor, 1 až 4 u distillation_tower, industrial_electrolyzer a industrial_grinder, 1 až 3 u industrial_sawmill, a 1 u vacuum_freezer a scrapbox. Seznam mimo svůj počet se odmítne.

Předměty v `input` a `output` se čtou jako texty předmětů. U první skupiny může text `input` také začínat `fluid:`, což dělá vstup tekutiny; text s `#` je název rudy s volitelným `*count`, a počet musí být větší než nula. Název rudy bez předmětů se odmítne. Text tekutiny je registrovaný název tekutiny s volitelným `*amount`, a neznámá tekutina se odmítne. Když se holý název tekutiny nerozpozná, zkusí se znovu v jmenném prostoru `techreborn:`, u každého klíče, který bere text tekutiny.

`time` a `perTick` u první skupiny jsou povinná celá čísla od 1 výš. U strojů starého stylu jsou `time` a `perTick` výchozí 0, kromě blast_furnace, kde je `perTick` výchozí 128. `neededHeat` je výchozí 0. `oreDict` je logická hodnota a je výchozí false. `fluidInput` je povinný u industrial_grinder a industrial_sawmill; text tekutiny bez `*amount` dostane 1000.

`fluidOutput` u fluid_replicator je povinný a bere stejný text tekutiny, s 1000 jako množstvím, když žádné není zadáno. `matter`, `time` a `perTick` jsou výchozí 0 a jsou celá čísla od 0 výš.

U fusion_reactor `input` obsahuje přesně 2 záznamy (horní a dolní), a `output` je jeden předmět. `start`, `time` a `perTick` jsou výchozí 0 a `size` je výchozí 0 s rozsahem 0 až 50. Pro každou dvojici odpovídajících horních a dolních zásobníků se přidá jeden recept.

Generátory na palivo berou `fluidInput` (povinný, když není zadán `*amount`, je množství 1000), `energy` a `perTick`. Obě čísla jsou povinná, mohou být desetinná a musí být větší než nula. Nemají `output` ani předmětové vstupy.

Klíč, který adaptér nečte, se odmítne.

Válcovací stroj (rolling machine) bere sdílené klíče výrobního stolu: `pattern` a `key` pro tvarovaný recept nebo `ingredients` pro netvarovaný, a dále `output` a `mirrored`. Recept není stupňovaný a `mirrored` je výchozí false. Každý recept se vloží jako `rdpl:rolling_<n>`, kde `n` začíná počtem receptů, které už stroj má, a počítá nahoru přes každý název, který je už použitý. Recept rolling se odebere podle názvu vstupem odebrání `#<name>`, například `#rdpl:rolling_0`. Odebraný recept bez zapamatovaného názvu se při obnovení mostu vrátí jako nový recept.

### Thaumcraft

Mosty Thaumcraft se načtou jen tehdy, když je Thaumcraft nainstalován.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Most                            | Klíče                                                                                                   |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

Hodnoty množství v `aspects`, `crystals` a `formula` jsou objekty z názvu aspektu na celé číslo. Množství krystalů a infuze jsou nejméně 1. U `entity_aspects` a `object_aspects` množství 0 odebere ten aspekt.

U obloukových mostů je `vis` celé číslo od nuly výš a je výchozí 0. `crystals` je nepovinný. `research` je výchozí prázdný klíč výzkumu. `mirrored` je výchozí false u `arcane_shaped`; `arcane_shapeless` nemá klíč `mirrored`.

`replace` je u obloukových mostů nepovinný. Hodnota `output` odebere každý recept stejného typu mostu se stejným výstupním předmětem, takže tvarovaný nahrazuje jen tvarované, a hodnota `name` odebere recept s daným `name`. Jakákoli jiná hodnota se odmítne a `name` jako hodnota potřebuje `name` u záznamu. Zadaný `name`, který už je zaregistrován, se odmítne. Název bez dvojtečky jde do jmenného prostoru `rdpl`. Bez názvu je recept `rdpl:arcane_shaped_<namespace>_<path>` nebo `rdpl:arcane_shapeless_<namespace>_<path>` podle výstupního předmětu, s přidaným `_2`, `_3` a tak dál, dokud je název obsazen. Odebrání se shoduje i s názvem receptu v registru, zapsaným jako `#<registry name>`.

Text předmětu může nést SNBT za svým metadaty, jako `mod:item meta {snbt}`. To funguje u položek `key` a u `inputs`. Název rudy (začínající `#`) nemůže nést SNBT a odmítne se.

U `aspect` je `tag` název aspektu malými písmeny a nesmí být už zaregistrován. `chatColor` je celé číslo od 0 do 16777215 (0xFFFFFF) a je výchozí 0. `blend` je celé číslo od nuly výš a je výchozí 1. `components` jmenuje přesně dva aspekty, nebo se vynechá. `image` je cesta ke zdroji. Nový typ aspektu přežije znovunačtení.

U `crucible` je `catalyst` předmět nebo název rudy. `aspects` je povinný a musí být neprázdný objekt množství aspektů. `research` je výchozí prázdný. `name` je nepovinný. Bez názvu bere recept zobrazovaný název svého výstupu jako klíč, bez jmenného prostoru `rdpl`, takže dva recepty crucible se stejným názvem výstupu se přepíší. Název, který už drží recept jiného druhu, se odmítne.

U mostů dust trigger jsou povinné `research`, `block` nebo `ore` a `output`. `ore` bere název rudy. Odebrání čte jen výstup.

U mostů loot bag jsou povinné `item` a `weight`. `weight` je celé číslo. Každý pytel má svůj vlastní seznam a odebrání čte jen předmět.

U `entity_aspects` je `entity` povinný a musí být registrované id entity. `strip` je výchozí false; když je true, vymažou se existující aspekty entity dřív, než se použije `aspects`. `aspects` se smí vynechat jen se `strip`, protože soubor odmítne záznam bez obojího. Když entitě, která nebyla naskenována, dáte množství 0, přidá se značka s množstvím 0. Odebrání přijímá název entity nebo její id v registru.

U `object_aspects` je `object` předmět nebo název rudy, který odpovídá aspoň jednomu předmětu, a aspekty se použijí na každý odpovídající předmět. Objekt, který neodpovídá žádnému předmětu, se odmítne. `strip` a `aspects` fungují jako u `entity_aspects`.

U `infusion` jsou povinné `output`, `main` a `inputs`. `main` je předmět nebo název rudy a `inputs` je neprázdný seznam předmětů nebo názvů rud. `instability` je celé číslo, výchozí 0; záporná hodnota se zarovná na 0. `aspects` je nepovinný. `research` je výchozí prázdný. Zadaný `name` dostane jmenný prostor `rdpl`, když nemá dvojtečku; bez něj je recept `rdpl:<namespace>_<path>` z výstupu, s `_2` a dál, dokud je název obsazen. Název, který drží recept jiného druhu, se odmítne. Odebrání může jmenovat hlavní předmět nebo kterýkoli vypsaný vstup.

`research_category` bere buď kategorii, nebo `location`. Kategorie potřebuje `key`, `icon` a `background` a může mít `researchKey` (výchozí prázdný), `formula` (množství aspektů) a `background2` jako překryv. `location` je cesta ke zdroji, která stojí sama, bez jiného klíče v záznamu; zaregistruje místo výzkumu a znovu načte výzkum. Místo výzkumu přežije znovunačtení.

`scannable` bere přesně jeden z `item`, `block`, `entity`, `material`, `enchantment` nebo `potion`. `item` je zásobník předmětu. `block`, `entity`, `enchantment` a `potion` jsou registrovaná id a `material` je název materiálu; neznámý název materiálu se odmítne. `entity` a `material` potřebují klíč `research`. `enchantment` a `potion` klíč `research` odmítnou, protože jejich výzkum plyne z jejich názvů. `item` bere nepovinný `research`, stejně jako `block`, kde prázdný použije registrovaný název bloku. `inherited` a `nbt` jsou jen pro `entity`; `inherited` je výchozí false a `nbt` je objekt z názvu značky na text, `true` nebo `false`, nebo celé číslo. `true` nebo `false` odpovídá bajtové značce a celé číslo značce int, takže značky jiných typů se nikdy neshodují. Odebrání odpovídá předmětu podle jeho zásobníku a entitě podle jejího id v registru.

U `smelting_bonus` je `input` jeden předmět nebo název rudy (začínající `#`), který má předměty; seznam oddělený `|` se odmítne. `output` je předmět. `chance` je číslo, výchozí 0.33; záporné číslo se změní na 0.33. Odebrání odpovídá `input` vstupu a `output` výstupu.

U `warp` je `item` zásobník předmětu a `amount` je celé číslo od nuly výš; warp se přidá tomuto předmětu a jeho metadatům. Odebrání odpovídá předmětu a jeho metadatům.

### Tinkers' Complement

Mosty Tinkers' Complement se načtou jen tehdy, když je Tinkers' Complement nainstalován.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Most                            | Klíče                                                                                                                                                                        |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` u tavicí pece (melter), vysoké pece (high oven) a černé listiny je předmět nebo název rudy s úvodním `#`. Název rudy odpovídá každému předmětu, který pro něj slovník rud uvádí. `input` u mostu paliva je stejný druh předmětu nebo názvu rudy.

`amount` u tavicí pece a vysoké pece je celé číslo od 1 výš a je povinný. `output` tam je název tekutiny.

U mostu ohřevu jsou `input` a `output` text tekutiny, název s volitelným množstvím. Množství je výchozí 1000.

`temperature` je nepovinný, výchozí 0, které se uloží jako 300. Zadaná hodnota se uloží jako hodnota plus 300, takže přijímá -299 a výš. U tavicí pece a vysoké pece se uložený výsledek pod 1 odmítne.

`time` je nepovinný, celé číslo od 1 výš. Když je zadán, `time` určí teplotu, spočítanou z teploty výstupní tekutiny, a `temperature` se nečte. U mostu míchání se spočítaná teplota řídí teplejší ze vstupní a výstupní tekutiny. Adaptér neprovádí kontrolu pod 1 u mostů ohřevu nebo míchání.

`time` a `rate` u mostu paliva jsou celá čísla od 1 výš, každé s výchozí hodnotou 1.

`input_amount` a `output_amount` u mostu míchání jsou celá čísla od 1 výš a jsou povinné. `input` a `output` tam jsou názvy tekutin.

Most míchání potřebuje aspoň jedno z `oxidizer`, `reducer` nebo `purifier`. Každý bere předmět nebo název rudy. Jeho klíč `_chance` je celé číslo od 0 do 100, výchozí 0.

Každý odmítnutý záznam se zaloguje s důvodem a přeskočí.

Selektory odebrání jsou `input` a `output`. Tavicí pec a vysoká pec odpovídají svým vstupním předmětům a názvu výstupní tekutiny. Most ohřevu odpovídá svým názvům tekutin. Most paliva a černé listiny odpovídají jen `input`. Most míchání odpovídá své vstupní tekutině, svým přísadovým předmětům a své výstupní tekutině.

Most míchání také přijímá v `input` `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` a `#purifier:<modid:item>[:meta]`. Část `:meta` se vynechá u zástupných metadat.

Odebrání nebo obnovení receptu míchání, který přidal tento most, také vyjme jeho přísadové shody z globálního fondu přísad, nebo je do něj vrátí. Odebrání základního receptu míchání z balíčku fond nechá být.

### Woot

Mosty Woot se načtou jen tehdy, když je Woot nainstalován.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

Globální nastavení na `woot:mob_config` nemá `name` ani `tag` a výchozí recept spawnu na `woot:spawning` je označen `default`:

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Most              | Klíče                                            |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` je výchozí false. `inputs` je seznam jednoho nebo více předmětů nebo názvů rud; použije se první odpovídající zásobník každého. `base` musí mít velikost zásobníku 1. Odebrání odpovídá základnímu předmětu. Ingredience se podle svého vstupu odebrat nedají.

`name` je registrovaný název entity a u `drops` je povinný. `tag` je nepovinný. U `drops` jsou `chance` a `size` každé seznam přesně čtyř celých čísel od nuly výš; jiný tvar se odmítne. Odebrání odpovídá názvu moba.

U `mob_config` je `key` název klíče konfigurace Woot v jakékoli velikosti písmen; hledá se velkými písmeny a musí to být známý klíč konfigurace Woot, jinak se záznam odmítne. `value` je celé číslo. S `name` záznam nastaví hodnotu toho moba, a `name` je pak povinný. Bez `name` i bez `tag` nastaví globální hodnotu klíče. Vstupy záznamu jsou jeho celý uložený klíč a, když má klíč dvojtečku, klíč před poslední dvojtečkou a klíč za ní. Když vyjmete globální nastavení z balíčku a znovu načtete, vrátí se vlastní hodnota Woot, nebo se klíč zahodí, pokud ho mod neměl. Když dva záznamy nastavují jeden klíč, původní hodnota se vrátí až tehdy, když jsou oba pryč.

`list` u `policy` musí být jeden z `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` nebo `generate_only_list`; jakýkoli jiný název se odmítne a odmítnutí vypíše těchto šest názvů. `value` je povinný. U obou seznamů modů blacklist je to id modu, u `item_blacklist` předmět, a u seznamů entit a `generate_only_list` název entity, s nepovinným `tag`. Odebrání odpovídá hodnotě a `output` jmenuje seznam, takže výstup omezí odebrání na jeden seznam.

`items` přijímá až 6 předmětů nebo názvů rud a `fluids` až 6 tekutin; každý seznam nad 6 se odmítne. Tekutina se zapíše jako její název s volitelným množstvím; množství je výchozí 1000 a musí být číslo. Neznámá tekutina se odmítne a text předmětu, který neodpovídá žádnému předmětu, se odmítne. Recept spawnu pro jednoho moba potřebuje `name`, s nepovinným `tag`. Když je `default` nastaven na true, `name` a `tag` se odmítnou a předměty a tekutiny se přidají do výchozího receptu spawnu Woot. Když ten záznam vyjmete a znovu načtete, výchozí recept se vrátí k tomu, co držel dřív; Woot ho dodává prázdný. Odebrání receptu pro jednoho moba odpovídá názvu moba, libovolnému zásobníku předmětu receptu nebo kterékoli jeho tekutině.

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
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Klíč                        | Povinný | Hodnota                 | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------------------- | ------- | ----------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | ne      | seznam řetězců          | žádný    | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                                                                                                                                                                                        |
| `advancement`               | ne      | `namespace:path`        | žádný    | Pokrok, který hráč potřebuje, aby tyto recepty fungovaly. Zámek potřebuje buď jej, nebo podmínku týmu či skóre (`team`, nebo `objective` se `scoreAtLeast`); jsou-li nastaveny obě, hráč potřebuje obě. Soubor bez jedné ani druhé se přeskočí a log to uvede                                                                                                                                                              |
| `names`                     | ne      | seznam                  | žádný    | Názvy receptů, které se zadrží. Koncová `*` odpovídá všem názvům začínajícím tímto textem, například `thermalfoundation:*`. Samotná `*` odpovídá každému receptu                                                                                                                                                                                                                                                           |
| `namespaces`                | ne      | seznam                  | žádný    | Všechny recepty těchto namespace.                                                                                                                                                                                                                                                                                                                                                                                          |
| `outputs`                   | ne      | seznam názvů předmětů   | žádný    | Všechny recepty, které vyrábějí některý z těchto předmětů. Název začínající `#` je jméno oredict a odpovídá každému receptu, jehož výsledek je v něm.                                                                                                                                                                                                                                                                      |
| `inputs`                    | ne      | seznam názvů předmětů   | žádný    | Všechny recepty s ingrediencí, do které se vejde některý z těchto předmětů. Název začínající `#` je jméno oredict.                                                                                                                                                                                                                                                                                                         |
| `groups`                    | ne      | seznam textů            | žádný    | Všechny recepty, jejichž řetězec `group` je některý z těchto.                                                                                                                                                                                                                                                                                                                                                              |
| `regex`                     | ne      | seznam textů            | žádný    | Regulární výraz Javy, který odpovídá libovolné části názvu receptu (hledá se, nejde o úplnou shodu; ukotvi ho `^` a `$`)                                                                                                                                                                                                                                                                                                   |
| `match`                     | ne      | `any` nebo `all`        | `any`    | `any`: recept je zamčen, když zasáhne kterýkoli uvedený klíč. `all`: jen když zasáhne každý uvedený klíč; v rámci jednoho klíče stačí kterákoli jeho hodnota. Jiná hodnota zapíše jeden řádek do logu a nevybere nic, takže se soubor přeskočí                                                                                                                                                                             |
| `types`                     | ne      | seznam                  | žádný    | Na 1.12.2 pojmenovává typy: `minecraft:crafting` (tvarované i netvarované), `minecraft:smelting`, id mostu jako `ie:crusher`, nebo vzor `ie:*`. Při `match` `any` vybírá celé typy, při `all` zužuje ostatní klíče na tyto typy                                                                                                                                                                                            |
| `paths`                     | ne      | seznam                  | žádný    | Na 1.12.2 nedostupné, protože ingredience čte z objektu receptu. Log to řekne jednou pro každý soubor a klíč se ignoruje                                                                                                                                                                                                                                                                                                   |
| `team`, `notTeam`           | ne      | text nebo seznam        | žádný    | Tým výsledkové tabule, ve kterém musí být hráč (jeden z nich, u seznamu), nebo ve kterém být nesmí. `anyTeam` (`true`) vyžaduje, aby byl hráč v nějakém týmu, a `tag` vyžaduje každou zadanou značku výsledkové tabule, nastavenou příkazem `/tag`, aby mohla etapa `RdplApi` zámek otevřít                                                                                                                                |
| `scoreOf`                   | ne      | `player` nebo `team`    | `player` | Čí řádek čte `objective`: vlastní řádek hráče, nebo řádek týmu hráče, kam bodovací soubory zapisují součty týmů                                                                                                                                                                                                                                                                                                            |
| `anyTeam`, `tag`            | ne      | logická hodnota, seznam | žádný    | Viz řádek `team`                                                                                                                                                                                                                                                                                                                                                                                                           |
| `objective`, `scoreAtLeast` | ne      | text, celé číslo        | žádný    | Skóre hráče v cíli musí být alespoň tolik. Potřeba jsou obě                                                                                                                                                                                                                                                                                                                                                                |
| `dietAtLeast`               | ne      | celé číslo, 1 nebo víc  | žádný    | Hráčova zapamatovaná jídla obsahují alespoň tolik různých jídel, nebo při `dietCount` `lifetime` každé jídlo, které hráč kdy snědl. Vyžaduje soubor Food variety, jinak se nikdy nesplní                                                                                                                                                                                                                                   |
| `dietCount`                 | ne      | `memory`, `lifetime`    | `memory` | Co `dietAtLeast` počítá: zapamatovaná jídla, nebo každé různé jídlo, které hráč kdy snědl                                                                                                                                                                                                                                                                                                                                  |
| `data`                      | ne      | objekt nebo seznam      | žádný    | Kontroly synchronizovaných dat, které musí hráč splnit, zapsané jako `data` u brány spawnu. Každá kontrola musí platit. Kterýkoli z `data`, `worn` a `gate` se také počítá jako postavení pro zámek bez `advancement`                                                                                                                                                                                                      |
| `worn`                      | ne      | název předmětu          | žádný    | Předmět, který musí hráč nosit ve slotu brnění, nebo ve slotu Baubles, když je Baubles nainstalován                                                                                                                                                                                                                                                                                                                        |
| `gate`                      | ne      | id brány                | žádný    | [Brána](06-the-world-2.md#brány), kterou musí hráč mít odemčenou. Brána, kterou nic nedefinuje, se nikdy neotevře                                                                                                                                                                                                                                                                                                          |
| `message`                   | ne      | text nebo `card:<id>`   | žádný    | Zobrazí se nad hotbarem hráči, jehož výrobu tento zámek zakazuje. `card:<id>` místo toho zobrazí tuto kartu. Nejvýš jednou za 2 sekundy na hráče a soubor. Zámek bez něj zakazuje tiše, jako dřív                                                                                                                                                                                                                          |
| `tooltip`                   | ne      | text                    | žádný    | Řádek přidaný k popisku předmětu, který tento soubor vybere přes `outputs`, dokud tým hráče nebo skóre, které klient drží, zámek neplní. Zámky, které vybírají přes `names`, `namespaces`, `regex`, `inputs` nebo `groups`, popisek nemají, protože popisek zná předmět, ne recept. Je-li `match` nastaveno na `all`, zámek, který uvádí `outputs` spolu s jiným klíčem, popisek také nemá, i když výroba zůstává zakázaná |

Hráč bez pokroku vidí u odpovídajícího receptu prázdný výsledný slot, na pracovním stole, v mřížce 2x2 v inventáři i tehdy, když mřížku vyplní kniha receptů; hráč, který pokrok má, vyrábí jako obvykle. Pece, kovadliny a automatické výrobníky se nezadržují. Více souborů se sčítá a recept, který odpovídá dvěma souborům, potřebuje oba pokroky. Soubor, který nevybere žádný recept, se přeskočí a log to uvede. Soubor, který jmenuje pokrok, jejž žádný pack nedefinuje, zakazuje všem a log to oznámí při startu serveru i po refieldu. JEI skryje výrobní recepty, které zámek zakazuje hráči, jenž je nemůže vyrobit, a ukáže je znovu, až se zámek otevře; server sdělí modifikovanému klientovi, které recepty jsou zakázané, a vanilla klientovi se nesdělí nic. Soubor s `message` také hráči řekne proč.

## Pravidla výroby

*výroba, kořist a obchod*

`<namespace>/craft_rules/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Mění, co pojmenované výrobní recepty vyrobí, co zanechají v mřížce a kdo je smí vyrobit, a to pro každého hráče zvlášť.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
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

| Klíč              | Povinný | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | ------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | ne      | seznam řetězců                         | žádný   | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `recipes`         | ano     | objekt                                 | žádný   | Výrobní recepty, které pravidlo pokrývá, se stejnými klíči a `match` jako [Odebrání receptů](#odebrání-receptů). Soubor, který nevybere žádný recept, se přeskočí a log to uvede                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `when`            | ne      | objekt                                 | žádný   | Podmínky, které musí výrobce splnit; musí platit každý uvedený klíč. Jsou to stejné podmínky hráče jako u [Zámků receptů](#zámky-receptů) (`tag`, `objective` se `scoreAtLeast`, `gate` a ostatní), plus `advancement` a `dimensions` (název jako `minecraft:the_nether`, nebo seznam, stačí kterákoli položka)                                                                                                                                                                                                                                                                                                                                                    |
| `includeScripted` | ne      | boolean                                | `false` | `true`: tento soubor dosáhne i na recepty, které skripty přidají později. `false`: nechá je být                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `result`          | ne      | objekt                                 | žádný   | Změny výsledku: `count` (1 nebo víc, nikdy nad limit zásobníku), `copy` (seznam `damage`, `enchantments`, `name`, `nbt`) s `from` (ingredience, ze které se kopíruje: `armor`, `tool`, `weapon`, `book`, předmět, nebo jméno oredict začínající `#`, jako u přenosu) a `set` (NBT v textové podobě sloučené do výsledku)                                                                                                                                                                                                                                                                                                                                           |
| `remainders`      | ne      | objekt nebo seznam                     | žádný   | Co ingredience zanechá v mřížce. Buď objekt, každý klíč je název předmětu nebo název oredict začínající `#` a každá hodnota předmět, který po ní zůstane, nebo seznam položek s `ingredient`, `returns` a volitelnými `slot`, `mode`, `amount`, `damage` a `nbt`, jak popisuje tabulka za pravidly. `slot` je index mřížky od 0, řádek po řádku, vlastní index slotu výrobního inventáře: 0 až 8 ve výrobním stole a 0 až 3 v mřížce 2x2 v inventáři, takže slot 5 tam neexistuje. Položka pak platí jen pro ten slot. Bez `slot` platí pro každý slot. Slot mimo mřížku, ve které se vyrábí, zaloguje jeden řádek s pravidlem a slotem a tato položka se ignoruje |
| `ingredients`     | ne      | seznam objektů                         | žádný   | Co musí mřížka obsahovat, aby recept sedl. Každá položka potřebuje alespoň jeden odpovídající svazek a všechny musí platit. Jinak recept neodpovídá nikomu, ani automatizaci, a nezobrazí se žádný text `deny`. Klíče položek jsou v tabulce za pravidly                                                                                                                                                                                                                                                                                                                                                                                                           |
| `hideInViewer`    | ne      | boolean                                | `false` | `true`: recepty, které tento soubor pokrývá, se hráči, jehož `when` neplatí, skryjí v JEI a HEI a vrátí se, jakmile je splněno. `false`: zůstanou v seznamu. `script` ve `when` nelze posoudit před výrobou, takže nic neskrývá                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hide`            | ne      | boolean                                | `false` | `true`: totéž a skryjí se i předměty, které tyto recepty vyrábějí, v JEI, HEI i na kartách kreativního režimu. `false`: předměty zůstanou v seznamu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tooltip`         | ne      | text                                   | žádný   | Řádek přidaný k popisku předmětu, který tento soubor vybírá přes `outputs`, dokud je hráč mimo `dimensions` nebo nesplňuje tým či skóre, které klient zná. Ostatní klíče `when` žádný řádek neukazují                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `deny`            | ne      | text                                   | žádný   | Zobrazí se nad hotbarem hráči, jehož `when` neplatí, nejvýš jednou za 2 sekundy na hráče a soubor. `card:<id>` místo toho zobrazí tuto kartu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `script`          | ne      | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Běží a vrací se stejně jako `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `args`            | ne      | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `include`         | ne      | `scripts/<name>.js` nebo seznam těchto | žádný   | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `scriptFile`      | ne      | `scripts/<name>.js`                    | žádný   | Skript spuštěný pro hráče, který splňuje `when`. Vidí `rdpl`, `player`, `result` (kopii výsledného zásobníku) a `inputs` (zásobníky z mřížky, pole kopií). Vrátí-li zásobník předmětu, stane se výsledkem; vrátí-li `"cancel"`, výsledný slot zůstane prázdný; cokoli jiného ponechá výsledek a zapíše chybu do logu                                                                                                                                                                                                                                                                                                                                               |

Pravidlo může držet skript samo, vedle `recipes`, bez jiného klíče. `when` bere stejné klíče skriptu a pravidlo výroby, jehož skript vrátí `"cancel"`, výrobu odmítne. Celá smlouva skriptu je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

Hráč, který nesplňuje `when`, vidí u odpovídajícího receptu prázdný výsledný slot, na pracovním stole i v mřížce 2x2 v inventáři, a zobrazí se `deny`; hráč, který podmínku splňuje, vyrábí jako obvykle. Recept je zabalený, takže náhled ve výsledném slotu, běžné kliknutí i shift-klik dají stejný výsledek a vanilla klient ho pozná z aktualizace slotu. Recept, který žádné pravidlo nevybere, zůstává beze změny. Vybírá-li více pravidel stejný recept, použijí se v pořadí souborů a první, jehož `when` neplatí, kontrolu ukončí. Výroba v cizí mřížce jiného modu, v JEI a automatizace dostanou změněný výsledek a zbytky, ale žádné `when`, `deny` ani skript. Modifikovaný stůl, který nepoužívá vanilla aktualizaci mřížky, také přeskočí `when`, `deny` a skript, takže recept vyrobí kdokoli. Pravidla se čtou, zatímco hra při startu sestavuje recepty. Upravené pravidlo se projeví po `/rdplserver reload` u receptů, které měly pravidlo, když hra načítala; recept, který žádné neměl, potřebuje volbu konfigurace `reload.recipes` nebo restart, a `config` `recipes.swaps` nastavené na `false` složku vypne. Log to shrne: `Gave N crafting recipe(s) a craft rule`.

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
| `ingredient` | ano              | název předmětu nebo název oredict `#`             | žádný   | Ingredience, na kterou položka platí                                                                                                                                                                                                                            |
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

| Klíč         | Povinný | Hodnota                                    | Výchozí  | Co dělá                                                                   |
| ------------ | ------- | ------------------------------------------ | -------- | ------------------------------------------------------------------------- |
| `ingredient` | ano     | název předmětu, název oredict `#` nebo `*` | žádný    | Předmět, který musí slot mřížky držet, `*` pro jakýkoli předmět           |
| `slot`       | ne      | int, 0 nebo více                           | žádný    | Slot mřížky, jako v `remainders`                                          |
| `damaged`    | ne      | boolean                                    | `false`  | `true`: počítá se jen poškozený předmět                                   |
| `anyDamage`  | ne      | boolean                                    | `false`  | `true`: poškození předmětu nezáleží                                       |
| `tag`        | ne      | SNBT text                                  | žádný    | NBT, které předmět musí držet                                             |
| `contains`   | ne      | název tekutiny                             | žádný    | Tekutina, kterou předmět musí držet                                       |
| `count`      | ne      | int, 0 nebo více                           | `0`      | Nejmenší velikost svazku, která se počítá                                 |
| `consume`    | ne      | int, 1 nebo více                           | `1`      | Kolik se craftem spotřebuje                                               |
| `nbtMatch`   | ne      | `subset` nebo `exact`                      | `subset` | Jak se `tag` porovnává s NBT předmětu, jako podmnožina, nebo přesná shoda |

## Generátory

*výroba, kořist a obchod*

`<namespace>/for_each/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Generátor zapisuje soubory balíčku podle šablony, jednou pro každý předmět, blok, entitu, hodnotu nebo recept, který vybere, takže rodina ingotů potřebuje jeden soubor místo tuctu. První příklad vyrobí prachový předmět, jeho recept a jeho model pro dva ingoty. Druhý z každého receptu, který výběr najde, vyrobí nový recept.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Generátor může stavět své soubory skriptem místo šablony. Skript běží pro každou shodu a čte ji jako `match` s klíči, které používají zástupné znaky, takže `{ingot.name}` je `match.name`. Vrátí cesty a jejich JSON, a `args` a `include` fungují jako v každé definici. Generátor jen se skriptem zapisuje jen složky assetů a `files` se může vynechat:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Klíč                                     | Povinný       | Hodnota                                | Výchozí | Co dělá                                                                                                                                                             |
| ---------------------------------------- | ------------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | ne            | seznam řetězců                         | žádný   | Id modů, jmenné prostory packu nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                 |
| `for_each`                               | ano           | objekt                                 | žádný   | Co se prochází: právě jedno z `items`, `blocks`, `entities`, `values` nebo `recipes`, a `as`, předpona zástupných symbolů                                           |
| `for_each.items`, `.blocks`, `.entities` | ne            | seznam textů                           | žádný   | Id, která se hledají. Každá položka je id, tvar `id@meta`, regulární výraz, `namespace:*` nebo `#oreName` pro jméno oreDict                                         |
| `for_each.values`                        | ne            | seznam objektů                         | žádný   | Jedna shoda na objekt. `{as.<key>}` čte ten klíč objektu, u vnořených klíčů s tečkami                                                                               |
| `for_each.recipes`                       | ne            | výběr receptů                          | žádný   | Vybírá recepty se stejnými klíči jako [odebrání receptů](#odebrání-receptů) a [zámky receptů](#zámky-receptů). Výběr nikdy nevybere recept, který vyrobil generátor |
| `for_each.as`                            | ano           | text                                   | žádný   | Předpona zástupných symbolů, `ingot` v `{ingot.id}`                                                                                                                 |
| `files`                                  | ne, u skriptu | objekt                                 | žádný   | Každý klíč je celá cesta v packu, `assets/<namespace>/<složka>/<název>.json`, a každá hodnota je šablona JSON, která se tam zapíše                                  |
| `script`                                 | ne            | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Vrací objekt cesta výstupu k JSON, jak je v příkladu výše                                                     |
| `args`                                   | ne            | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                           |
| `include`                                | ne            | `scripts/<name>.js` nebo seznam těchto | žádný   | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                              |
| `scriptFile`                             | ne            | cesta                                  | žádný   | Soubor skriptu, spuštěný stejně jako `script`, místo něj, nikdy obojí. Vrací objekt cesta výstupu k JSON, jak je v příkladu výše                                    |

Zástupné symboly se doplňují v každé textové hodnotě i v každém klíči objektu, takže fungují v cestách souborů i v názvech uvnitř šablony.

| Zástupný symbol                                                | Platí pro               | Co obsahuje                                                                                                                 |
| -------------------------------------------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | předměty, bloky, entity | Celé id, `minecraft:iron_ingot`                                                                                             |
| `{as.namespace}`, `{as.path}`                                  | předměty, bloky, entity | Dvě poloviny id                                                                                                             |
| `{as.name}`                                                    | předměty, bloky, entity | Část id s názvem                                                                                                            |
| `{as.meta}`                                                    | předměty, bloky         | Meta položky `id@meta`                                                                                                      |
| `{as.<key>}`                                                   | values                  | Ten klíč objektu, u vnořených klíčů s tečkami                                                                               |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recepty                 | Název receptu, jeho id, dvě poloviny id a jeho skupina. Tady `r` znamená tvé `as`                                           |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | recepty                 | Výsledek receptu                                                                                                            |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recepty                 | První ingredience a ingredience číslo `N`. Ingredience se píše jako `ns:item@meta`, nebo `#oreName` pro ingredienci oreDict |

Neznámý zástupný symbol přeskočí danou shodu s chybou v logu, která ho jmenuje; ostatní shody se zapíší. Recept, jehož ingredience je množina nesouvisejících předmětů, to pole vynechá, takže šablona, která ho použije, přeskočí ten recept.

Generátory běží ve čtyřech průchodech, v tomto pořadí:

| Průchod  | Co spouští                                                                                                                                         |
| -------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Generátory, které se shodují podle id, regulárního výrazu nebo `values`. Je to jediný průchod, který smí zapisovat soubory `items/` nebo `blocks/` |
| tags     | Generátory s jakýmkoli selektorem `#`. Vidí oreDict tak, jak je při události receptů, včetně souborů `oredict/` balíčku                            |
| recipes  | Generátory s `for_each.recipes`                                                                                                                    |
| assets   | Generátory, jejichž soubory jsou všechny modely, textury, blockstate, lang nebo zvuky. Běží jen na klientu                                         |

Generátor tags nebo recipes, který zapisuje `items/` nebo `blocks/`, se odmítne celý. Na 1.12.2 regulární výraz nebo `namespace:*` v generátoru, který vyrábí předměty nebo bloky, vidí jen vanilla id, protože definice předmětů se načtou dřív, než ostatní módy zaregistrují svá. Id jiného módu proto uveď přímo ve výčtu. Generátor jen s assety vidí id všech módů.

Soubory receptů na 1.12.2 smějí být jen výrobní (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` nebo `forge:ore_shapeless`) nebo soubor `furnace/`. Jakýkoli jiný typ se zapíše do logu s poznámkou, že potřebuje most, a přeskočí se.

Vygenerované soubory se chovají jako běžné soubory balíčku pro odebrání, výměny, zámky a ostatní. Soubor, který balíček dodává ručně pod stejnou cestou, vyhrává a log to uvede. `/rdplserver dump generated` zapíše každý vygenerovaný soubor do `rdpl_generated/` ve složce serveru, což je nejrychlejší způsob, jak šablonu zkontrolovat.

Cesta skriptu, kterou průchod nemůže zapsat, protože není pod `assets/<namespace>/<složka>/<název>.json` nebo její složka při tomto průchodu není čtena, se zaloguje a přeskočí se jen ta cesta; ostatní cesty se zapíšou dál.

`/rdplserver reload` spustí generátory znovu hned po prohledání balíčků. Změna výstupu v `items/`, `blocks/`, `recipes/`, `furnace/` nebo `oredict/` vyžaduje restart a řádek `Generators reload: <n> file(s) differ from startup, restart needed` říká, kolik souborů se liší. Ostatní data a assety se načtou za běhu. Dva řádky v `logs/rdpl.log` ukazují, co běželo: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` a `Generators <file id>: for_each.recipes matched <n>`.

## Popisky předmětů

*předměty, bloky a kouzla*

`<namespace>/tooltips/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Každý řádek je klíč jazyka, pokud jej načtené jazykové soubory obsahují, jinak prostý text. Řádky předmětu se přidají na konec šedě; řádky kouzla stojí hned pod jeho názvem na kouzelné knize i na kouzelném předmětu. `content.tooltips` v konfiguraci složku vypne.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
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

| Klíč          | Povinný                       | Hodnota                | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ----------------------------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | ano, pokud `food` není `true` | název předmětu         | žádný   | Předmět, nebo předmět bloku. `:meta` za názvem vybere jednu variantu, `:*` všechny, `#name` odpovídá každému předmětu s tímto názvem slovníku rud a `*` každému předmětu. Jen položka v `items` ho bere a přesnější položka nikdy neskryje obecnou: každá odpovídající položka přidá své řádky                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `food`        | ne                            | boolean                | `false` | `true`: položka sedí na každý jídelní předmět a `item` se pak může vynechat. `false`: jen `item` vybere předměty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `potion`      | ne                            | název typu lektvaru    | žádný   | Jen položka v `items`: řádky se ukážou jen na zásobníku tohoto typu lektvaru, například `minecraft:strong_healing` nebo `minecraft:water`, takže jedna lahvička, splash nebo lingering předmět může nést řádky podle typu. Když se vynechá, položka odpovídá všemu, na co odpovídá její `item`. Název, který není typem lektvaru, položku přeskočí a zapíše do logu                                                                                                                                                                                                                                                                                                                                                                  |
| `enchantment` | ano                           | název kouzla           | žádný   | Kouzlo, které řádky dostane                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lines`       | ano                           | seznam textů           | žádný   | Klíče jazyka nebo prostý text, v tomto pořadí. Položka `items` s `clear` nebo `regex` může tento klíč vynechat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `shift`       | ne                            | logická hodnota        | `false` | `true`: řádky se ukážou jen dokud hráč drží Shift, takže předmět může nést krátkou nápovědu a zbytek na požádání. `false`: vždy se ukazují                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `position`    | ne                            | celé číslo, 0 nebo víc | žádný   | Kam řádky půjdou. `0` je dá přímo pod název předmětu, nebo přímo pod název kouzla u záznamu kouzla; `1` o řádek níž. Číslo za koncem popisku je přidá na konec. Když chybí, řádky předmětu jdou na konec a řádky kouzla hned za název. Záporné číslo se zapíše do logu a záznam se přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `replace`     | ne                            | logická hodnota        | `false` | `true`: první řádek záznamu nahradí řádek, který už je na `position`, a další řádky se přidají za něj. `false`: řádky se přidají bez odebrání čehokoli. Potřebuje `position`: bez něj to log řekne a řádky se přidají na konec. Když je `position` za koncem popisku, nic se nenahradí                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `when`        | ne                            | objekt                 | žádný   | Ukáže řádky jen dokud platí kontroly. `tag`: značky fází, jako v [Zámky receptů](#zámky-receptů). `data`: jedna kontrola nebo seznam, jako v [Synchronizovaná data](05-creatures-and-hazards-1.md#synchronizovaná-data). `worn`: předmět, který hledající hráč nosí ve slotu brnění nebo, s Baubles, ve slotu baublu. `holds`: předmět v jedné z rukou, a samotný název předmětu také funguje. `advancement`: id pokroku, který hráč splnil. Také `biomes`, `dimension`, klíče hodin, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` a `dietAtLeast`. Každý uvedený klíč musí platit a předmět u `worn` nebo `holds` bere `:meta` a `:*` jako `item`. Jakýkoli jiný klíč se zapíše do logu a položka se přeskočí |
| `clear`       | ne                            | logická hodnota        | `false` | Jen položka v `items`. `true`: každý řádek popisku kromě jména předmětu se nejdřív zahodí, potom se přidají řádky položky jako obvykle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `regex`       | ne                            | text                   | žádný   | Jen položka v `items`. Regulární výraz Javy. Každý řádek, v němž najde shodu, se zahodí, jméno předmětu nikdy. S `replace` nastaveným na `true` řádky položky místo toho nahradí první odpovídající řádek a když žádný neodpovídá, nic se nepřidá. U `regex` není `position` potřeba. Neplatný vzor se zaloguje se souborem, předmětem a vzorem a klíč se ignoruje                                                                                                                                                                                                                                                                                                                                                                   |

**Podmínky, které klient nemůže ověřit.** `when`, které drží `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` s `scoreAtLeast`, `luckAtLeast` nebo `luckAtMost`, není na klientu ověřitelné, takže se tato položka přeskočí s chybou.

**Vymazání a shoda.** `lines` může u položky `items` s `clear` nebo `regex` chybět. Stávající řádky se porovnávají bez formátovacích kódů, takže `regex` vidí `Attack Damage`, nikdy `§9+7 Attack Damage`, a vzor se může shodnout kdekoli v řádku. Položka s `clear` nebo `regex` běží po všech ostatních obslužných funkcích na klientovi, které běžely s normální nebo vyšší prioritou, takže odstraní i řádky, které přidají jiné módy, a řádky balíčku: řádky hmotnosti, stravy, zámku, afixů a patic a řádky ostatních položek pro tentýž předmět. Řádky položky se přidají až po zahození. Ostatní položky si zachovají místo jako dřív. Mod, který přidává své řádky s nejnižší prioritou, může běžet až potom, a jeho řádky zůstanou. `clear` a `regex` fungují jen na klientovi, který má balíček, a ne se zapnutým `vanillaClients`.

**Hodnoty z předmětu.** Řádek může ukázat hodnotu uloženou v prohlíženém předmětu. `{nbt:path}` se nahradí hodnotou nalezenou na té cestě v tagu předmětu a `{item:path}` dělá totéž na 1.12.2. Cesta se píše jako názvy oddělené tečkami a část, která je celé číslo, vybere to místo v seznamu, počítáno od 0. Funguje to v klíčích jazyka i v prostém textu.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Číslo se ukáže jako celé číslo, když nemá desetinnou část, a textová hodnota se ukáže bez barevných kódů. Něco, co tam není, místo za koncem seznamu, nebo část, která drží víc hodnot místo jednoho čísla nebo textu, se nezobrazí. `{nbt:}` bez cesty a otevřené `{nbt:`, které se nikdy neuzavře `}`, zůstanou v řádku tak, jak jsou napsány, a prázdný se zapíše do logu.

Řádek může ukázat synchronizovanou hodnotu pomocí `{data:name|fallback}`. Klient čte synchronizované hodnoty, které mu server poslal, takže klient bez módu nebo server se zapnutým `vanillaClients` nikdy neukáže záznam s `when` a v řádku ukáže záložní text. Kontroly `worn`, `holds` a `advancement` čtou to, co zná vlastní klient hráče, takže potřebují pack i na klientovi, a `advancement` se ukáže, až server klientovi sdělí, že pokrok je splněn.

## Jazykové brány

*jazykové záznamy závislé na podmínce*

`<namespace>/langgates/<name>/gate.json`

Jazyková brána je sada jazykových záznamů, které balíček načte jen tehdy, když platí jeho `requires`, takže může nabídnout alternativní názvy za volbou balíčku, nainstalovaným módem nebo souborem. Záznamy patří do `<namespace>/langgates/<name>/<lang>.lang`, psané stejně jako soubory v `lang/`, ale jen s položkami, které se mění, a `gate.json` ve stejné složce říká, kdy platí. Název složky je na tobě.

Řekněme, že balíček má volbu `stupidNames` a chce, aby se `Block A` při hodnotě `true` jmenoval `Stupid Block!`:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

a `en_us.lang` v té složce nese změněný záznam:

    tile.mypack:block_a.name=Stupid Block!

| Klíč       | Povinný | Hodnota      | Výchozí         | Co dělá                                                                                                                                             |
| ---------- | ------- | ------------ | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam textů | vždy se použije | Aby se brána použila, musí platit každá položka. Stejné položky jako v kterékoli definici: ID módu nebo jmenný prostor balíčku, `config:` a `file:` |

- Název souboru je kód jazyka, takže `de_de.lang` mění jen němčinu. Složka s jazykovými soubory bez `gate.json` se ignoruje a zapíše se varování. Klíč v `gate.json` jiný než `requires` se zaloguje jako varování a log vypíše brány, které při startu platí.
- Dokud brána platí, její záznamy se položí přes `lang/<lang>.lang` stejného jmenného prostoru a záznam brány přebije stejný klíč. Brána pro jazyk, ke kterému balíček nemá soubor, záznamy tohoto jazyka přidá, dokud platí. Když neplatí, základní soubor se čte tak, jak je.
- V `requires` jedné brány musí platit každá položka. Pro „nebo“ napiš dvě složky.
- Brány se používají v pořadí balíčků, pak podle názvu složky, a pozdější vyhrává klíč. Brána mění základní soubor bez ohledu na to, který balíček ho drží, ale jazykový soubor v balíčku, který přepisuje, pořád přebije bránu v běžném balíčku, viz [Balíčky zdrojů: který vyhraje](01-getting-started.md#balíčky-zdrojů-který-vyhraje).
- Klíče vanilly nebo jiného módu patří do brány pod jeho jmenným prostorem, třeba `minecraft/langgates/<name>/en_us.lang`. Leží nad souborem samotného módu, takže mění i názvy z módu.
- ID módu v `requires` je i tady pevná závislost jako všude jinde. Pro text, který se má objevit jen při něčem nainstalovaném, použij raději položku `file:` nebo jmenný prostor balíčku.
- Jazykové soubory se čtou při načítání zdrojů, takže brána závislá na módu nebo souboru se rozhodne tehdy a F3+T ji přečte znovu. U volby `config:` se jazykové soubory načtou znovu hned po stisku Hotovo na obrazovce voleb balíčku, bez hlášky o restartu.
- Jazyk se čte jen na klientovi, takže dedikovaný server složku ignoruje. `<lang>.json` v balíčku psaném pro 1.20.1, 1.21.1 nebo 26.x se převede zpět na `.lang` jako soubory v `lang/`; balíček psaný pro 1.12.2 používá jen `.lang`.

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
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Klíč            | Povinný | Hodnota                  | Výchozí                                                 | Co dělá                                                                                         |
| --------------- | ------- | ------------------------ | ------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `name`          | ne      | překladový klíč          | `effect.<namespace>.<name>`                             | Co vidí hráč                                                                                    |
| `color`         | ne      | hexadecimální barva      | `FFFFFF`                                                | Barva částic                                                                                    |
| `badEffect`     | ne      | boolean                  | `false`                                                 | `true`: počítá se jako škodlivý, takže ho fermentované pavoučí oko obrátí. `false`: nepočítá se |
| `beneficial`    | ne      | boolean                  | `false`                                                 | `true`: zobrazuje se jako dobrý efekt. `false`: nezobrazuje se jako dobrý                       |
| `instant`       | ne      | boolean                  | `false`                                                 | `true`: uplatní se jednou místo postupně. `false`: uplatní se postupně v čase                   |
| `effectiveness` | ne      | desetinné číslo          | `0.5`                                                   | Přijme se a uloží, ale nic nedělá: vanilla ho nikdy nečte                                       |
| `icon`          | ne      | objekt s `x` a `y`       | `0`, `0`                                                | Kde na listu leží ikona                                                                         |
| `iconTexture`   | ne      | cesta k textuře          | ikona RDPL, nebo list vanilly, když je nastaveno `icon` | Tvoje vlastní ikona 18 na 18                                                                    |
| `attributes`    | ne      | seznam objektů           | žádný                                                   | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                        |
| `tickDamage`    | ne      | objekt                   | žádný                                                   | Zraňuje entitu pevnou rychlostí, dokud efekt trvá. Viz [Chování lektvarů](#chování-lektvarů)    |
| `breakSpeed`    | ne      | desetinné číslo, 0 až 16 | `1.0`                                                   | Násobič rychlosti těžby za úroveň                                                               |
| `jump`          | ne      | desetinné číslo, 0 až 16 | `1.0`                                                   | Násobič síly skoku za úroveň                                                                    |
| `blocksSprint`  | ne      | logická hodnota          | `false`                                                 | `true`: hráč s efektem nemůže sprintovat                                                        |
| `noAI`          | ne      | logická hodnota          | `false`                                                 | `true`: mob s efektem má vypnutou AI, dokud efekt neskončí                                      |

### Chování lektvarů

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Tyto klíče dávají efektu z packu vlastní chování; efekt bez nich funguje jako dřív.

`tickDamage` zraňuje entitu každých `every` ticků, počítáno podle času, který efektu zbývá, jako to dělá Otrava a Chátrání. Každý zásah je `amount` plus `perAmplifier` za každou úroveň nad první, násobený `fireImmuneMultiplier` u entity, které oheň nemůže zranit (blaze, magma kostky, zombie pigmeni). S `halvesPerAmplifier` každá úroveň nad první půlí `every`, jako Otrava zrychluje. Tvor, který byl právě zraněn, ignoruje menší zásahy půl sekundy, takže `every` pod 10 ztrácí zásahy, pokud není `ignoresHurtTime` `true`. Na rozdíl od Otravy může toto poškození zabít. Typ ohnivého poškození (`lava`, `in_fire`, `on_fire`, `hot_floor`) nikdy nezraní entitu, kterou oheň nemůže zranit, takže `fireImmuneMultiplier` potřebuje jiný typ.

`breakSpeed` a `jump` se násobí jednou za úroveň: `0.8` na úrovni II je 0.8 × 0.8 = 0.64. `jump` škáluje celý skok, včetně Zvýšení skoku, pro hráče i moby. Několik takových efektů se násobí dohromady. `blocksSprint` zastaví sprint hráče každý tick, stejně jako těžké zatížení s vypnutým `sprint`.

`noAI` vypne AI moba, jako to dělá tag `NoAI`, po dobu, co efekt trvá; hráči nejsou ovlivněni. Když efekt vyprší nebo je zrušen, AI se vrátí, pokud na mobovi není ještě jiný efekt `noAI`. Mob, který už měl `NoAI`, si ho zachová. Během zmrazení mob nese značku výsledkové tabule `rdpl_potion_noai`, podle které RDPL pozná, co změnil; tuto značku nenastavujte sami.

Skoky a sprint hráče se počítají na počítači hráče, takže tyto klíče potřebují RDPL na klientovi, stejně jako už potřebují efekty z packu.

| Klíč                              | Povinné | Hodnota                      | Výchozí | Co dělá                                                                                                                                                                                      |
| --------------------------------- | ------- | ---------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | ne      | desetinné číslo, 0 až 1000   | `1.0`   | Poškození každého zásahu na úrovni I                                                                                                                                                         |
| `tickDamage.perAmplifier`         | ne      | desetinné číslo, 0 až 1000   | `0.0`   | Poškození přidané za každou úroveň nad I                                                                                                                                                     |
| `tickDamage.every`                | ne      | celé číslo ticků, 1 až 72000 | `20`    | Ticky mezi zásahy                                                                                                                                                                            |
| `tickDamage.halvesPerAmplifier`   | ne      | logická hodnota              | `false` | `true`: každá úroveň nad I půlí `every`; na 0 zasáhne každý tick                                                                                                                             |
| `tickDamage.damageType`           | ne      | název poškození              | `magic` | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, nebo jakýkoli jiný název pro vlastní poškození (jeho hláška o smrti je `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | ne      | desetinné číslo, 0 až 100    | `1.0`   | Násobič poškození u entit, kterým oheň nemůže ublížit                                                                                                                                        |
| `tickDamage.ignoresHurtTime`      | ne      | logická hodnota              | `false` | `true`: každý zásah dopadne celý, i hned po jiném                                                                                                                                            |
| `breakSpeed`                      | ne      | desetinné číslo, 0 až 16     | `1.0`   | Násobič rychlosti těžby za úroveň; `0` zastaví těžbu                                                                                                                                         |
| `jump`                            | ne      | desetinné číslo, 0 až 16     | `1.0`   | Násobič síly skoku za úroveň; `0` zastaví skákání                                                                                                                                            |
| `blocksSprint`                    | ne      | logická hodnota              | `false` | `true`: hráč s efektem nemůže sprintovat                                                                                                                                                     |
| `noAI`                            | ne      | logická hodnota              | `false` | `true`: mob s efektem stojí na místě s vypnutou AI                                                                                                                                           |

Číslo mimo svůj rozsah se zapíše do logu a použije se výchozí hodnota.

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

| Klíč       | Povinný | Hodnota        | Výchozí           | Co dělá                            |
| ---------- | ------- | -------------- | ----------------- | ---------------------------------- |
| `baseName` | ne      | řetězec        | namespace a název | Název, ze kterého se láhev sestaví |
| `effects`  | ano     | seznam objektů |                   | Viz níže                           |

Každý efekt přijímá `potion` (povinné), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) a `showParticles` (`true`).

### Vaření lektvarů

*lektvary, typy lektvarů a vaření*

`<namespace>/brewing/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Každá položka je buď `input`, `ingredient` a `output`, což uvaří jeden předmět na druhý, nebo `from`, `ingredient` a `to`, což změní jeden typ lektvaru na jiný. `ingredient` je povinný v obou případech.

| Klíč         | Význam                                                                                                                                                                   |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`      | Předmět vložený do slotů lahviček spolu s `output`                                                                                                                       |
| `output`     | Předmět, který vyjde, spolu s `input`                                                                                                                                    |
| `from`       | Typ lektvaru vložený spolu s `to`                                                                                                                                        |
| `to`         | Typ lektvaru, který vyjde, spolu s `from`                                                                                                                                |
| `ingredient` | Předmět, který jde do horního slotu. `#name` přijme jakýkoli předmět z tohoto záznamu slovníku rud                                                                       |
| `requires`   | Mody nebo packy, které musí být přítomny, takže jeden recept lze přeskočit, aniž by se přeskočil soubor                                                                  |
| `remove`     | `true` odebere recept, který popisují `from`, `ingredient` a `to`, nebo `input`, `ingredient` a `output`, místo aby přidal nový, včetně receptů vanilly. Výchozí `false` |

Soubory vaření se načítají vždy, když je zapnuté `content.brewing`, s `content.potions` i bez něj a s povolenými vanilla klienty. Recept, jehož vstup, ingredience nebo výstup je vypnutý předmět, se přeskočí. Po `/rdpl reload` se recepty, které balíček přidal, odeberou a znovu přidají podle souborů v jejich současné podobě, a ty, které odebral, se vrátí jako první. Odebrání zasáhne jen směsi a recepty typu lektvaru nebo tvaru předmětu, který jmenuje, takže lahvičku změněnou na `splash` nebo `lingering` nelze odebrat jako recept vaření.

## Enchanty

*výroba, kořist a obchod*

`<namespace>/enchantments/*.json`

Cesta souboru je registrační název enchantu, takže `mypack/enchantments/venom_edge.json` zaregistruje `mypack:venom_edge`. Vztahuje se na předměty své `category` a na každý předmět uvedený v `items`; nabízí ho kouzelnický stůl, nese ho kořist a vesničané s ním obchodují jako s kterýmkoli jiným.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Klíč           | Povinný | Hodnota                                                                                                                                    | Výchozí                                     | Co dělá                                                                                                                                |
| -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | ne      | překladový klíč                                                                                                                            | `enchantment.<namespace>.<name>`            | Co vidí hráč                                                                                                                           |
| `maxLevel`     | ne      | celé číslo od 1 do 255                                                                                                                     | `1`                                         | Nejvyšší úroveň. Hodnota mimo rozsah se ořízne a zapíše se chybový řádek                                                               |
| `rarity`       | ne      | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                    | Jak často ho vybírá kouzelnický stůl a kořist: váha 10, 5, 2 nebo 1                                                                    |
| `slots`        | ne      | seznam z `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                    | `["mainhand"]`                              | Kde musí být předmět držen nebo nošen, aby se očarování započítalo. `worn` je slot Baubles                                             |
| `category`     | ne      | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | žádná                                       | Druhy předmětů, které ho berou. `weapon` jsou meče a `digger` sekery, krumpáče a lopaty. `all` jsou všechny předměty                   |
| `items`        | ne      | seznam id předmětů, nebo jmen slovníku rud s `#`                                                                                           | žádný                                       | Předměty, které ho berou také, nebo jediné, když chybí `category`. `#ingotGold` pojmenuje všechny předměty s tímto jménem slovníku rud |
| `treasure`     | ne      | boolean                                                                                                                                    | `false`                                     | `true`: nalezne se jen v kořisti nebo v obchodech, kouzelnický stůl ho nikdy nenabízí. `false`: kouzelnický stůl ho může nabídnout     |
| `minCost`      | ne      | objekt s `base` a `perLevel`                                                                                                               | `11` a `10`                                 | Kouzelná síla, kterou úroveň potřebuje                                                                                                 |
| `maxCost`      | ne      | objekt s `base` a `perLevel`                                                                                                               | `base` z `minCost` plus 5 a jeho `perLevel` | Nejvyšší kouzelná síla, při které se úroveň ještě objeví                                                                               |
| `effects`      | ne      | seznam objektů                                                                                                                             | žádný                                       | Co enchant dělá, viz níže                                                                                                              |
| `incompatible` | ne      | seznam id enchantů                                                                                                                         | žádný                                       | Enchanty, které odmítnou sdílet předmět s tímto, u kouzelného stolu, kovadliny a `/enchant`. Stačí uvést na jedné straně               |
| `requires`     | ne      | seznam id modů                                                                                                                             | žádný                                       | Přeskočí soubor, když některý z modů chybí                                                                                             |

Soubor bez `category` i `items` se přeskočí s chybovým řádkem v logu, stejně jako soubor bez použitelného slotu. Id v `items`, které žádný nainstalovaný mod neposkytuje, nevadí. Ceny se řídí vzorcem `base + perLevel * (level - 1)`.

Každý záznam v `effects` má `type`:

| Typ             | Klíče                                   | Co dělá                                                                                                                                                                                                                                                                                                                                                                       |
| --------------- | --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Počítá se jako body ochrany na nošené zbroji, stejně jako ochranná očarování vanilly. `from` uvádí `all`, `fire`, `fall`, `explosion` a `projectile` (když chybí, platí `all`, které přeskočí poškození ignorující ochranu). S `mode` `fraction` je `amount` podíl odebraného poškození (0.01 je jedno procento), sečtený přes nošené kusy a omezený na 1, místo bodů ochrany |
| `damage`        | `mob`, `amount`                         | Bonusové poškození zbraní proti mobům `any` (výchozí), `undead`, `arthropod` nebo `illager`                                                                                                                                                                                                                                                                                   |
| `attract_items` | `radius`, `amount`                      | Přitahuje upuštěné předměty k držiteli nebo nositeli každý tik. `radius` je v blocích (`4`, 0.5 až 32), `amount` je síla, kterou každý tik tlačí, v blocích za tik na druhou (gravitace je 0.04). Předměty, které zatím nelze sebrat, se nechají být                                                                                                                          |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Uděluje efekt lektvaru. `on` je `attack` (efekt dostane zasažený mob, výchozí) nebo `hurt` (efekt dostane útočník, když je nositel zasažen). `potion` je povinný, `duration` je v tikách (`100`) a `amplifier` jde od 0 do 255 (`0`)                                                                                                                                          |

Slot `worn` působí na předmět v slotu Baubles, když jeho nositel zasáhne nebo je zraněn: `protection` snižuje poškození, které nositel utrpí (body všech nošených očarování dohromady činí nejvýše 20, každý bod 4 procenta, jako ve vanille), `damage` přidá k tomu, co nositel způsobí v boji zblízka, a `apply_effect` dá svůj lektvar při `attack` nebo `hurt`. Bez Baubles nedělá nic. Nošený prsten, který chrání před ohněm a nosí se na libovolném předmětu:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` a `duration` používají stejnou dvojici `base` a `perLevel` jako náklady, a `protection` obě hodnoty zaokrouhlí dolů na celé body, pokud `mode` není `fraction`. Efekt `protection` na slotu, který není zbroj, a `apply_effect`, který jmenuje neznámý lektvar, se přeskočí s chybovým řádkem.

Každý efekt přijímá také `when`: `always` (výchozí), `day` (světový čas 0 až 12000) nebo `night` (13000 až 23000), čteno z hodin světa, ve kterém je držitel nebo nositel. Den je 24000 tiků světa, ne vlastní délka dne balíčku. Efekt `damage` s `when` je určen pro útoky hráčů: mob, který předmět drží, ho může, ale nemusí dostat. `mode` čte jen `protection`, `radius` jen `attract_items`, a hodnota mimo seznamy se zaloguje a použije se výchozí.

Registr enchantů se ukládá spolu se světem, stejně jako vlastní lektvary. Odebrání packu pošle server přes výzvu Forge k chybějícím položkám, která žádá o potvrzení a nejdřív zálohuje svět; dedikovaný server na ni čeká, pokud se nespustí s `-Dfml.queryResult=confirm`. Id zůstane rezervované, takže ho nepřevezme jiný enchant, předměty ho drží ve svém tagu, vanilla ho ignoruje, dokud pack chybí, a po vrácení packu je zpět.

Soubor s [vázáním k duši](#předměty-vázané-k-duši) může pojmenovat i enchant, takže každý stack, který ho nese, zůstane hráči i po smrti.

## Práce s kovadlinou

*výroba, kořist a obchod*

`<namespace>/anvils/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Každý soubor je jedna práce.

Vlož pojmenovaný předmět do levého pole kovadliny a jeho předmět `with` do pravého a kovadlina nabídne levý předmět zpět s uvedenými kouzly, nebo jeho `result`, za uvedený počet úrovní; z každého se spotřebuje jeden kus, pokud počet nežádá víc, a zbytek stacku zůstane v kovadlině. Vyjmutí může také udělit advancement a předmět lze do jeho získání zablokovat před použitím: meč, kterým lze máchnout, až když je opracován.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Název slovníku rud nebo `*` funguje i pro levý a pravý předmět, takže toto vezme jakoukoli desku a jakoukoli tyčku a zamkne nůžky, dokud se práce nevyjme:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Klíč                                                                        | Povinný | Hodnota                                    | Výchozí      | Co dělá                                                                                                                                                                                                                                                                                                                                                                        |
| --------------------------------------------------------------------------- | ------- | ------------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                                                      | ano     | název předmětu, nebo `{ "item", "count" }` |              | Co jde do levého pole a kolik kusů ho jedna práce vezme, ve výchozím stavu jeden; zbytek stacku zůstane pro další. `{ "item": "minecraft:coal", "count": 8 }` s diamantovým `result` je osm uhlí za jeden diamant. Metadata jako `minecraft:dye:4`. Může být také `#oreName` pro jakýkoli předmět zaregistrovaný pod tímto jménem slovníku rud, nebo `*` pro libovolný předmět |
| `with`                                                                      | ano     | název předmětu, nebo `{ "item", "count" }` |              | Co jde do pravého pole a kolik kusů se spotřebuje, ve výchozím stavu jeden: `{ "item": "minecraft:coal", "count": 10 }` žádá stack alespoň deseti kusů a deset jich vezme. Kovadlina se nikdy neozve kvůli jedinému předmětu, takže každá práce je dvojice. Přijímá stejné tvary `#oreName`, `*` a metadat jako `item`                                                         |
| `result`                                                                    | ne      | název předmětu, nebo `{ "item", "count" }` | levý předmět | Co vyjde místo levého předmětu a kolik kusů, ve výchozím stavu jeden, s tagy levého předmětu, takže nerozbitný železný krumpáč a deset uhlí se mohou vrátit jako nerozbitný diamantový. Kouzla se přidají na to, co vyjde                                                                                                                                                      |
| `levels`                                                                    | ne      | celé číslo                                 | `1`          | Úrovně zkušeností, které práce stojí, nejméně 1                                                                                                                                                                                                                                                                                                                                |
| `enchantments`                                                              | ne      | objekt z názvu kouzla na úroveň            | žádný        | S čím se předmět vrátí. Úroveň, kterou už má v dané výši nebo vyšší, se nechá být, a když není co zvýšit, kovadlina nenabídne nic, pokud není nastaveno `grants`                                                                                                                                                                                                               |
| `grants`                                                                    | ne      | `namespace:path`                           | žádný        | Advancement získaný při vyjmutí práce. Dodej ho v `advancements/` s kritériem `impossible`, aby ho nezískalo nic jiného                                                                                                                                                                                                                                                        |
| `locks`                                                                     | ne      | boolean                                    | `false`      | `true`: dokud hráč nemá `grants`, předmětem nelze máchnout na nic, použít ho, použít ho na blok nebo entitu ani jím kopat; při vstupu do ruky se hráči řekne, na co čeká. Vložit ho do kovadliny je stále povoleno, a tak se odemyká. `false`: nic není zamčeno                                                                                                                |
| `advancement`                                                               | ne      | `namespace:path`                           | žádný        | Postup, který hráč musí mít, než je práce vůbec nabídnuta, takže bez něj zůstane výsledné pole prázdné. Na rozdíl od `grants`, které práce uděluje, je tohle její podmínkou                                                                                                                                                                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne      | jako klíče `needs` předmětu                | žádný        | Klíče postavení, stejné jako `needs` předmětu: práce se nabídne jen hráči, který je splňuje                                                                                                                                                                                                                                                                                    |
| `requires`                                                                  | ne      | seznam řetězců                             | žádné        | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny všechny, jinak se soubor přeskočí                                                                                                                                                                                                                                                               |

Práce na kovadlině pro moba ignoruje `advancement` a klíče postavení, protože mob nemá ani postup, ani postavení v týmu.

Vlastní opravy a kombinace kovadliny zůstávají nedotčeny: toto reaguje jen tehdy, když levé pole obsahuje pojmenovaný předmět a pravé jeho `with`.

Mob s `collectsExperience` tu utrácí své úrovně také. Dokud drží `item` v hlavní ruce a `with` ve vedlejší ruce a má na zaplacení `levels`, dojde ke kovadlině do 16 bloků a pracuje na ní, jakmile je do 3 bloků: úrovně se mu odečtou stejně jako hráči, `with` se spotřebuje, kovadlina se opotřebuje stejně jako u hráče a výsledek práce skončí v jeho hlavní ruce. Když přejde přes odhozený předmět, který nějaká práce s kovadlinou uvádí pod `with`, zvedne ho do vedlejší ruky. `grants` a `locks` se týkají jen hráčů, takže mob nezíská nic z `grants` a žádný zámek ho nezadrží.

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

Soubor s `match` mění, jak kovadlina opravuje a spojuje předmět, který jmenuje. Vynechaný klíč zachová způsob vanilly, takže soubor jen s `match` funguje přesně jako vanilla. Přejmenování se nikdy nemění: jeho jedna úroveň a cena předchozí práce, kterou předměty nesou, se dál přičítají ke každé ceně nastavené zde. JEI vypisuje každou práci na kovadlině ze složky `anvils` v kategorii Anvil Work, s levým vstupem, pravým vstupem, výsledkem a cenou v úrovních.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Klíč                                                                        | Povinné | Hodnota                                               | Výchozí                           | Co dělá                                                                                                                                                                             |
| --------------------------------------------------------------------------- | ------- | ----------------------------------------------------- | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | ano     | název předmětu, `#` a název ze slovníku rud, nebo `*` |                                   | Předmět v levém poli, pro který pravidlo platí. Název předmětu má přednost před názvem ze slovníku rud a ten před `*`; mezi dvěma stejného druhu platí soubor načtený jako poslední |
| `advancement`                                                               | ne      | `namespace:path`                                      |                                   | Postup, který hráč musí mít, než pravidlo platí. Pokud ho nemá, kovadlina odpoví jako vanilla                                                                                       |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne      | jako klíče `needs` předmětu                           |                                   | Klíče postavení, stejné jako `needs` předmětu. Pokud nejsou splněny, kovadlina odpoví jako vanilla                                                                                  |
| `repairWith`                                                                | ne      | název předmětu, `#` a název ze slovníku rud, nebo `*` | vlastní opravný materiál předmětu | Co ho opravuje z pravého pole                                                                                                                                                       |
| `repairPerUnit`                                                             | ne      | číslo nad 0 až 1                                      | `0.25`                            | Podíl plné výdrže, který vrátí každý opravný předmět                                                                                                                                |
| `repairCost`                                                                | ne      | celé číslo od 1 do 32767, nebo `{ "multiplier": n }`  | vanilla                           | Úrovně, které stojí oprava. Číslo nahradí cenu vanilly a násobitel nad 0 až 100 ji škáluje, zaokrouhleně a nejméně na 1                                                             |
| `combineCost`                                                               | ne      | jako `repairCost`                                     | vanilla                           | Totéž pro spojení dvou takových předmětů                                                                                                                                            |
| `bookCost`                                                                  | ne      | jako `repairCost`                                     | vanilla                           | Totéž pro očarovanou knihu v pravém poli                                                                                                                                            |
| `penalty`                                                                   | ne      | `"vanilla"`, `"none"` nebo `{ "factor": n }`          | `"vanilla"`                       | Jak cena předchozí práce roste s každým použitím. Vanilla ji zdvojnásobí a přičte jedna, `none` ji nechá, kde je, a faktor od 0 do 16 ji vynásobí a přičte jedna                    |
| `repair`                                                                    | ne      | boolean                                               | `true`                            | `true`: kovadlina ho opraví. `false`: kovadlina ho neopraví                                                                                                                         |
| `combine`                                                                   | ne      | boolean                                               | `true`                            | `true`: kovadlina spojí dva takové předměty. `false`: kovadlina nespojí dva takové předměty; očarované knihy se dál použijí                                                         |
| `requires`                                                                  | ne      | seznam řetězců                                        | žádné                             | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny všechny, jinak se soubor přeskočí                                                                    |

## Afixy a patice

*výroba, kořist a obchod*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Názvy souborů si zvolíš sám, čtou se jen složky a více souborů se sčítá. Soubor afixů pojmenuje jeden předmět a bonusy, které může vylosovat, soubor drahokamu pojmenuje jeden předmět, který zapadne do patice.

Odpovídající předmět se losuje jednou, když ho hráč poprvé drží, a ponechá si to, co vylosoval. S nainstalovaným Baubles se losuje i předmět v slotu Baubles a afix nebo drahokam s `"slot": "worn"` mění atribut nositele, dokud předmět zůstává v slotu Baubles; bonus se odečte, když je vyjmut. Jinde se nikdy nepočítá. Drahokamy se do jeho patic vkládají na kovadlině za úrovně drahokamu. Předmět se nesmí stohovat. Odebraný balíček nechá vylosované hodnoty na stohu.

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

| Klíč      | Povinný | Hodnota                        | Výchozí | Co dělá                                                                                      |
| --------- | ------- | ------------------------------ | ------- | -------------------------------------------------------------------------------------------- |
| `item`    | ano     | název předmětu, nebo `id:meta` |         | Předmět, který losuje. Nesmí se stohovat: stohovatelný předmět je chyba a soubor se přeskočí |
| `rolls`   | ne      | `{ "min", "max" }`             | `1`     | Kolik různých afixů vylosuje                                                                 |
| `sockets` | ne      | `{ "min", "max" }`             | `0`     | Kolik patic pro drahokamy vylosuje                                                           |
| `affixes` | ano     | seznam objektů                 |         | Co může vylosovat, každý záznam podle níže. Záznam s neznámým atributem se přeskočí          |

Prsten, který losuje bonus za nošení:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Drahokam se stejným `slot` funguje přes patici stejným způsobem. Předmět se nesmí stohovat.

Každý záznam v `affixes` bere:

| Klíč        | Povinný | Hodnota                                                                   | Výchozí | Co dělá                                                                                                                  |
| ----------- | ------- | ------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------ |
| `name`      | ne      | text, nebo klíč jazyka                                                    | žádný   | Řádek, který o něm ukáže popisek předmětu                                                                                |
| `attribute` | ano     | název atributu                                                            |         | Co mění, například `generic.attackDamage` nebo `generic.maxHealth`                                                       |
| `min`       | ne      | číslo                                                                     | `0`     | Nejmíň, kolik přidá                                                                                                      |
| `max`       | ne      | číslo                                                                     | `min`   | Nejvíc, kolik přidá. Stejné hodnoty dají přesný bonus, jinak se losuje mezi nimi                                         |
| `operation` | ne      | `0`, `1` nebo `2`                                                         | `0`     | `0` přičte k atributu, `1` násobí jeho základ, `2` násobí součet                                                         |
| `slot`      | ne      | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` nebo `any` | `any`   | Slot, ve kterém musí předmět být, aby se bonus započítal. `worn` se počítá jen tehdy, když předmět sedí ve slotu Baubles |
| `weight`    | ne      | celé číslo                                                                | `1`     | Jak je pravděpodobný vedle ostatních. Afixy jednoho předmětu jsou navzájem různé, vybírané podle váhy                    |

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

| Klíč        | Povinný | Hodnota                                                                   | Výchozí                 | Co dělá                                                                                                                              |
| ----------- | ------- | ------------------------------------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `item`      | ano     | název předmětu, nebo `id:meta`                                            |                         | Drahokam, který patří do pravého slotu kovadliny                                                                                     |
| `name`      | ne      | text, nebo klíč jazyka                                                    | vlastní název drahokamu | Co popisek ukáže, když drahokam sedí v patici. Když chybí, popisek ukáže vlastní zobrazovaný název předmětu drahokamu v jazyce hráče |
| `attribute` | ano     | název atributu                                                            |                         | Co drahokam mění                                                                                                                     |
| `amount`    | ne      | číslo                                                                     | `0`                     | Co přidá                                                                                                                             |
| `operation` | ne      | `0`, `1` nebo `2`                                                         | `0`                     | Jako u afixu                                                                                                                         |
| `slot`      | ne      | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` nebo `any` | `any`                   | Jako u afixu, včetně `worn`                                                                                                          |
| `levels`    | ne      | celé číslo                                                                | `1`                     | Úrovně zkušeností, které vložení drahokamu stojí, nejméně 1 a vždy pod hranicí příliš drahé práce kovadliny                          |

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

| Klíč          | Povinné | Hodnota                | Výchozí | Co dělá                                                                                                          |
| ------------- | ------- | ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------- |
| `enchantment` | ano     | název očarování        |         | Pro které očarování soubor je                                                                                    |
| `off`         | ne      | boolean                | `false` | `true`: stůl ho nikdy nenabídne; kořist, obchod a kovadliny ho ještě mohou. `false`: stůl ho nabízí jako obvykle |
| `weight`      | ne      | celé číslo, 1 nebo víc | vlastní | Jak často padne oproti ostatním; ve vanille od 1 u nejvzácnějších po 10                                          |
| `minLevel`    | ne      | celé číslo, 1 nebo víc | vlastní | Nejnižší úroveň, kterou stůl nabídne                                                                             |
| `maxLevel`    | ne      | celé číslo, 1 nebo víc | vlastní | Nejvyšší úroveň, kterou stůl nabídne; smí přesáhnout vlastní maximum očarování                                   |
| `requires`    | ne      | seznam řetězců         | žádné   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny všechny, jinak se soubor přeskočí |

### Každý předmět

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Klíč             | Povinné | Hodnota                                               | Výchozí                  | Co dělá                                                                                                                                               |
| ---------------- | ------- | ----------------------------------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | ano     | název předmětu, `#` a název ze slovníku rud, nebo `*` |                          | Předmět ve stole. Název předmětu má přednost před názvem ze slovníku rud a ten před `*`; mezi dvěma stejného druhu platí soubor načtený jako poslední |
| `enchantable`    | ne      | boolean                                               | vanilla                  | `true` nechá stůl přijmout předmět, který vanilla odmítá, a `false` odmítne předmět, který by přijal                                                  |
| `enchantability` | ne      | celé číslo, 1 nebo víc                                | vlastní hodnota předmětu | Jak dobře přijímá očarování: vyšší hodnota losuje silnější a víc očarování. Ve vanille od 1 do 25; diamantové nástroje mají 10 a zlaté 22             |
| `enchantments`   | ne      | seznam názvů očarování                                | co k předmětu sedí       | Jediná očarování, která pro něj stůl smí vylosovat, ať by k němu jinak seděla, nebo ne                                                                |
| `requires`       | ne      | seznam řetězců                                        | žádné                    | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny všechny, jinak se soubor přeskočí                                      |

Předmět, který se stal očarovatelným a nemá vlastní očarovatelnost, potřebuje také `enchantability`, jinak se pro něj nikdy nic nevylosuje.

### Celý stůl

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Klíč                                                                        | Povinné | Hodnota                                 | Výchozí     | Co dělá                                                                                                                                                                                                                                                                                                         |
| --------------------------------------------------------------------------- | ------- | --------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | ne      | seznam 3 celých čísel, každé 1 nebo víc | losováno    | Úroveň, kterou každé pole shora dolů žádá místo vylosované; jeho očarování se losují také na této úrovni                                                                                                                                                                                                        |
| `enchantCosts`                                                              | ne      | seznam 3 celých čísel, každé 0 nebo víc | `[1, 2, 3]` | Úrovně, které každé pole po výběru vezme                                                                                                                                                                                                                                                                        |
| `lapisCosts`                                                                | ne      | seznam 3 celých čísel, každé 1 nebo víc | `[1, 2, 3]` | Lapis lazuli, který každé pole po výběru vezme a který musí být ve stole                                                                                                                                                                                                                                        |
| `shelfCap`                                                                  | ne      | celé číslo, 0 nebo víc                  | `15`        | Kolik knihoven se nejvýš počítá                                                                                                                                                                                                                                                                                 |
| `shelfPower`                                                                | ne      | číslo od 0 do 16                        | `1`         | Kolik se počítá za každou knihovnu, zaokrouhleno za všechny dohromady                                                                                                                                                                                                                                           |
| `keepLapis`                                                                 | ne      | boolean                                 | `false`     | `true`: lapis vložený do stolu v něm zůstane, když se obrazovka zavře; ukáže se dalšímu hráči, který stůl otevře, a při rozbití stolu vypadne. Druhý hráč, který stůl otevře, zatímco ho má otevřený někdo jiný, najde slot prázdný. `false`: stůl ho nedrží, takže se lapis při zavření obrazovky vrátí hráči. |
| `advancement`                                                               | ne      | `namespace:path`                        | žádný       | Postup, který hráč musí mít, aby stůl vůbec použil. Pokud ho nemá, kliknutí na očarování nedělá nic                                                                                                                                                                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne      | jako klíče `needs` předmětu             | žádný       | Klíče postavení, stejné jako `needs` předmětu. Pokud nejsou splněny, kliknutí na očarování nedělá nic                                                                                                                                                                                                           |
| `requires`                                                                  | ne      | seznam řetězců                          | žádné       | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny všechny, jinak se soubor přeskočí                                                                                                                                                                                                |

Při zapnutém Quark's Matrix Enchanting si Quarkův vlastní stůl ponechá svůj lapis a `keepLapis` se nepoužije.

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

| Klíč                  | Povinný | Hodnota                | Výchozí | Co dělá                                                                                                                                                                                                                                          |
| --------------------- | ------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bedSetsSpawn`        | ne      | logická hodnota        | `true`  | `true`: spánek v posteli přesune místo oživení. `false`: spánek v posteli už nepřesune místo oživení, které hráč má; obrazovka postele místo toho dostane tlačítko Nastavit místo oživení. Hráč bez funkčního místa oživení postel dostane pořád |
| `bedSpawnByDay`       | ne      | logická hodnota        | `false` | `true`: použití postele přes den nastaví místo oživení tam, pokud hráč nepřikrčí. `false`: postel použitá přes den místo oživení nenastaví. Čte se jen tehdy, když je `bedSetsSpawn` `false`                                                     |
| `sleepShare`          | ne      | celé číslo od 0 do 100 | `100`   | Procento počítaných hráčů, kteří musí spát, aby se noc přeskočila; `0` znamená, že stačí jeden spící                                                                                                                                             |
| `sleepLeavesOutBelow` | ne      | celé číslo (Y)         | žádné   | Hráči bdící pod tímto Y se do počtu nezapočítají                                                                                                                                                                                                 |
| `sleepSays`           | ne      | klíč jazyka nebo text  | žádné   | Řádek hráčům té dimenze, když někdo usne                                                                                                                                                                                                         |
| `wakeSays`            | ne      | klíč jazyka nebo text  | žádné   | Řádek, když někdo vstane z postele, zatímco je ještě noc                                                                                                                                                                                         |
| `morningSays`         | ne      | klíč jazyka nebo text  | žádné   | Řádek, když spánek přeskočí noc                                                                                                                                                                                                                  |
| `sleepSaysIn`         | ne      | `chat` nebo `bar`      | `chat`  | Kde se tři řádky ukazují: v chatu nebo na liště akcí                                                                                                                                                                                             |

Řádky berou `%1$s` jméno hráče, `%2$s` počet spících hráčů, `%3$s` počet počítaných hráčů a `%4$s` počet vynechaných hráčů; řádek o ránu jmenuje jednoho z posledních spících hráčů. Hodnota je jeden z hotových klíčů RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), klíč z vlastního jazykového souboru balíčku, nebo prostý text, zobrazený tak, jak je napsán.

Při `bedSetsSpawn` nastaveném na `false` ukazuje obrazovka postele tlačítko Nastavit místo oživení, když postel není místem oživení hráče, modrý řádek, když je, červený řádek, když hráč ještě žádné místo oživení nemá a tato postel se jím stane, a zelený řádek, jakmile tlačítko místo přesunulo. Místo oživení nastavené příkazem `/spawnpoint` se počítá jako to, které hráč má. Při `bedSpawnByDay` říká řádek v chatu, že místo oživení bylo nastaveno. Hráč bez RDPL na klientovi nedostane tlačítko a místo oživení zůstává, kde bylo.

Když má prostředí `rules.sleep` nastavené na `false`, dimenze vůbec nespí ([Prostředí](06-the-world-1.md#prostředí)).

## Dropy z bloků

*výroba, kořist a obchod*

`<namespace>/block_drops/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Bloky vanilly 1.12 nemají tabulky kořisti, takže balíček mohl přidávat k tomu, co dropují jeho vlastní bloky, ale nemohl sáhnout na kámen, rudu ani blok jiného módu. Tohle to umí: pravidlo uvádí blok a to, co hráč při jeho těžbě dropne navíc k obvyklým dropům, nebo místo nich.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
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

Pravidlo může spustit skript místo svých kapek nebo vedle nich. Tento spustí soubor skriptu s argumentem a sdíleným include a nic vlastního nevypustí:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Klíč                                                                                                    | Povinný       | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ------------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                              | ne            | seznam řetězců                         | žádné   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                 |
| `block`                                                                                                 | ano           | id bloku                               |         | Blok, který pravidlo sleduje                                                                                                                                                                                             |
| `meta`                                                                                                  | ne            | celé číslo                             | `-1`    | Jen tato metadata bloku; `-1` jsou všechny stavy                                                                                                                                                                         |
| `replace`                                                                                               | ne            | boolean                                | `false` | Zda se obvyklé dropy před losováním těchto zahodí. `true`: zahodí se. `false`: zachovají se                                                                                                                              |
| `advancement`                                                                                           | ne            | `namespace:path`                       | žádný   | Pravidlo platí jen pro hráče, který tento advancement má, takže stejný blok může před ním dropnout jednu věc a po něm jinou                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne            | jako u zámku receptu                   | žádný   | Postavení, které hráč rozbíjející blok potřebuje, kontrolované stejně jako zámek receptu. Rozbití bez hráče takovou podmínku nikdy nesplní                                                                               |
| `luckAtLeast`, `luckAtMost`                                                                             | ne            | desetinné číslo                        | žádný   | Atribut Luck hráče musí být alespoň, nebo nejvýš, tato hodnota. Rozbití bez hráče takovou podmínku nikdy nesplní                                                                                                         |
| `once`                                                                                                  | ne            | objekt                                 | žádný   | Způsobí, že pravidlo se spustí jednou pro každého hráče. `per` musí být `player` a `grant` id pokroku. Pravidlo platí pro hráče, který ten pokrok ještě nemá, a pokrok mu je udělen, jakmile pravidlo proběhne. Viz níže |
| `runs`                                                                                                  | ne            | id funkce                              | žádný   | Funkce spuštěná pokaždé, když pravidlo platí, jako hráč, který blok rozbil, nebo u bloku, když žádný hráč nebyl. Funkce, kterou žádný balíček neposkytuje, se zapíše do logu                                             |
| `where`                                                                                                 | ne            | objekt                                 | žádný   | `dimensions`, `environments`, `seasons`, `biomes` a `structures`, kontrolované u bloku. Pokud chybí, platí všude                                                                                                         |
| `when`                                                                                                  | ne            | objekt                                 | žádný   | Posoudí rozbití stejnými klíči jako `when` karty. Když chybí, nekontroluje se nic                                                                                                                                        |
| `script`                                                                                                | ne            | text                                   | žádný   | Vložený text skriptu místo `scriptFile`, nikdy obojí. Vidí `pos`, pozici bloku, a vedle něj `drops` a `state`. Vrátí-li `"cancel"`, drops se vymažou                                                                     |
| `scriptFile`                                                                                            | ne            | `scripts/<name>.js`                    | žádný   | Soubor skriptu spuštěný stejně jako `script`, místo něj                                                                                                                                                                  |
| `args`                                                                                                  | ne            | objekt                                 | žádný   | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                |
| `include`                                                                                               | ne            | `scripts/<name>.js` nebo seznam těchto | žádný   | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                   |
| `drops`                                                                                                 | ne, u skriptu | seznam dropů                           |         | Každý se losuje samostatně, když hráč blok rozbije                                                                                                                                                                       |

Každý drop:

| Klíč         | Povinný                      | Hodnota                       | Výchozí  | Co dělá                                                                                                                      |
| ------------ | ---------------------------- | ----------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `item`       | ano, pokud není `experience` | id předmětu                   |          | Co dropne, s metadaty jako `minecraft:dye:4`                                                                                 |
| `experience` | ne                           | číslo nebo `low-high`         |          | Místo předmětu tolik zkušeností v podobě orbů, losovaných rovnoměrně v rozsahu. `chance` a `silkTouch` platí jako u předmětu |
| `count`      | ne                           | číslo nebo `low-high`         | `1`      | Kolik kusů, losovaných rovnoměrně v rozsahu                                                                                  |
| `chance`     | ne                           | desetinné číslo               | `1.0`    | Pravděpodobnost, že drop vůbec nastane, kde `0.05` je jedno rozbití z dvaceti                                                |
| `fortune`    | ne                           | celé číslo                    | `0`      | Až tolik kusů navíc za každou úroveň Štěstí na nástroji                                                                      |
| `silkTouch`  | ne                           | `either`, `only` nebo `never` | `either` | Zda drop potřebuje nástroj s Hedvábným dotekem, takový nástroj odmítá, nebo je mu to jedno                                   |

Pravidla vidí jen těžbu hráče; výbuchy, písty a ničení moby nelosují nic. Několik pravidel pro jeden blok se uplatní všechna, přičemž `replace` na kterémkoli z nich nejdřív smaže obvyklé dropy.

`when` bere také člen `script`. Pravidlo jen se skriptem a bez kapek je platné. Skript běží po funkci `runs` a skript, který vrátí `"cancel"`, vymaže kapky toho rozbití. Celá smlouva skriptu je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

**Tag v `block`.** Napiš název ore dictionary s `#` před ním, například `"#oreIron"`, a pravidlo platí pro každý blok, který má v ore dictionary předmět pod tímto názvem. Název s dvojtečkou, například `"#forge:ores/iron"`, se převede na svůj název ore dictionary, kde existuje. Název, který na této verzi nemá název ore dictionary, nebo název bez členů, se zapíše do logu a soubor se ignoruje. `meta` platí dál pro bloky, které odpovídají. Členové se zjistí, až když je pravidlo poprvé potřeba, a znovu po přenačtení.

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
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Klíč                                                                                                    | Povinný | Hodnota              | Výchozí                            | Co dělá                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ------- | -------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | ano     | seznam id bloků      |                                    | Bloky plodin, které se sklízejí pravým klikem, vanilkové i z balíčku. Blok, který nic neregistruje, se přeskočí s řádkem v logu |
| `age`                                                                                                   | ne      | int                  | nejvyšší `age`, jaké blok dovoluje | Věk, od kterého plodina platí za zralou, pro všechny plodiny v souboru                                                          |
| `replant`                                                                                               | ne      | boolean              | `true`                             | Zda se plodina vrátí na věk 0 tam, kde stojí (`true`), nebo zmizí, jakmile padnou její dropy (`false`)                          |
| `advancement`                                                                                           | ne      | text                 | žádný                              | Postup, který hráč musí mít, aby pro něj soubor fungoval. Bez něj soubor platí pro všechny                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu | žádný                              | Postavení, které hráč potřebuje, aby pro něj soubor fungoval, kontrolované stejně jako zámek receptu                            |
| `requires`                                                                                              | ne      | seznam řetězců       | žádný                              | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako u každé definice                           |

Pojmenovat jde libovolný blok s celočíselnou vlastností `age`. Nezralá plodina, hráč v plížení, divák a hráč, kterému chybí `advancement` nebo postavení, zůstanou u obvyklého pravého kliku. Sklizeň se nejdřív ptá události rozbití bloku, takže ji mohou odmítnout claimy, zóny a skripty; počítá statistiku rozbitého bloku a stojí stejné vyčerpání jako rozbití bloku. Dropy jsou ty, které by dalo rozbití plodiny, s Fortunou drženého nástroje a všemi pravidly z části Dropy z bloků, a opětovné zasazení z nich odebere jedno semínko plodiny, pokud ho mají. Úkol `harvestFarmland` vesničana je samostatný a beze změny.

## Těžení žil

*výroba, kořist a obchod*

`<namespace>/veins/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Rozbití rudy krumpáčem normálně rozbije jen ten jeden blok. Soubor zde pojmenuje skupinu bloků a nástroje, které ji těží naráz: když hráč v přežití rozbije blok ze skupiny jedním z těchto nástrojů v hlavní ruce, rozbijí se i dotýkající se bloky stejného druhu, od nejbližších, až do limitu. Bez souboru se nic nemění a balíček, který chce nechat volbu na hráči, dá do `requires` položku `config:`, jak je popsáno v části Volby balíčku.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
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
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Klíč                                                                                                    | Povinný | Hodnota                                                                                          | Výchozí | Co dělá                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | ne      | seznam řetězců                                                                                   | žádný   | ID modů, které musí být načtené, jako jinde.                                                                                                   |
| `blocks`                                                                                                | ano     | seznam id bloků, s `meta` (1.12.2) nebo `properties` (1.20.1 a novější) jako ve skupině tvrdosti |         | Shody bloků, stejný tvar jako `blocks` u těžení žil.                                                                                           |
| `limit`                                                                                                 | ne      | int, 1 až 256                                                                                    | `256`   | Nejvíc bloků odstraněných nad rozbitým blokem.                                                                                                 |
| `includeSelf`                                                                                           | ne      | bool                                                                                             | `false` | `true`: rozbití vypsaného bloku odstraní i vypsané bloky nad ním. `false`: odstraní se jen rozbitý blok.                                       |
| `unlessSneaking`                                                                                        | ne      | bool                                                                                             | `false` | `true`: plížící se hráč rozbije jen ten jeden blok. `false`: plížení nic nemění.                                                               |
| `alternate`                                                                                             | ne      | objekt s `item` a `chance` (0 až 1)                                                              | žádný   | Každý blok sloupce vydá `item` při úspěšném hodu, jinak svůj vlastní blokový předmět. Bez něj vydá každý blok běžnou kořist se Štěstím 0.      |
| `dropRules`                                                                                             | ne      | bool                                                                                             | `false` | `true`: dropy každého bloku sloupce projdou všemi pravidly pod Dropy z bloků, jako sklizeň plodin. `false`: tato pravidla dropy sloupce nevidí |
| `advancement`                                                                                           | ne      | text                                                                                             | žádný   | Postup, který hráč musí mít, aby pro něj soubor fungoval. Bez něj soubor platí pro všechny.                                                    |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu                                                                             | žádný   | Postavení, které hráč potřebuje, aby pro něj soubor fungoval, kontrolované stejně jako zámek receptu.                                          |

Falešní hráči sloupec nikdy nespustí a hráči v kreativním režimu nedostanou žádné dropy. Soubory se sčítají; použije se první soubor, jehož bloky drží blok nad rozbitým. Při načtení se zapíše `Loaded N falling column group(s)` a soubor, který nepojmenuje žádný registrovaný blok nebo má špatné `alternate`, zapíše chybu.

## Rychlé opadávání listí

*výroba, kořist a obchod*

`<namespace>/leaf_decay/*.json`

Název souboru si zvolíš sám, čte se jen složka, jeden soubor drží jedno pravidlo a více souborů se sčítá.

Když se odstraní kmen nebo jiný blok, který drží listí, označí se pokryté listí do 4 bloků od něj k rozpadu a po náhodné prodlevě mezi `minTicks` a `maxTicks` se naplánuje rozpadový tik, místo aby se čekalo na náhodné tiky vanilly. O tom, zda list opravdu spadne, pak rozhodne rozpad z vanilly: listí stále spojené s kmenem zůstane a listí položené hráčem se nikdy nedotkne.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Klíč         | Povinný      | Hodnota                                                                                          | Výchozí         | Co dělá                                                                                                               |
| ------------ | ------------ | ------------------------------------------------------------------------------------------------ | --------------- | --------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ne           | seznam řetězců                                                                                   | žádný           | ID modů, které musí být načtené, jako jinde.                                                                          |
| `blocks`     | jeden ze tří | seznam id bloků, s `meta` (1.12.2) nebo `properties` (1.20.1 a novější) jako ve skupině tvrdosti |                 | Bloky listí, které pravidlo pokrývá, stejný tvar jako `blocks` u padajících sloupců.                                  |
| `tag`        | jeden ze tří | seznam řetězců                                                                                   |                 | Názvy ze slovníku rud s úvodním `#`, například `#treeLeaves`. Přijme se i id bloku. Názvy se čtou při prvním použití. |
| `all`        | jeden ze tří | bool                                                                                             | `false`         | `true`: pokryje každý blok listí, který se může rozpadnout. `false`: nepokrývá je.                                    |
| `except`     | ne           | objekt s `blocks` a `tag`                                                                        | žádný           | Listí, které pravidlo nepokrývá, i když ho výše uvedené klíče jmenují, ve stejných tvarech.                           |
| `dimensions` | ne           | seznam id nebo názvů dimenzí                                                                     | všechny dimenze | Dimenze, ve kterých pravidlo platí, podle id nebo názvu, například `-1` nebo `the_nether`.                            |
| `minTicks`   | ne           | int, 1 až 1200                                                                                   | `10`            | Nejkratší prodleva před rozpadovým tikem listu.                                                                       |
| `maxTicks`   | ne           | int, 1 až 1200                                                                                   | `60`            | Nejdelší prodleva. Nesmí být menší než `minTicks`.                                                                    |

Pravidlo potřebuje aspoň jeden z klíčů `blocks`, `tag` nebo `all`; soubor bez nich se ignoruje a zapíše chybu, stejně jako soubor, jehož `maxTicks` je menší než `minTicks`. Prodlevu určí první pravidlo v pořadí souborů, které pokrývá list i dimenzi a nevyjímá ho. Pokrývá se jen listí, které vanilla nechává rozpadat, a jen v načtených chunkech. Modovaný blok listí, který přepisuje `updateTick`, dostane na každé spuštění jeden tik navíc, a listí z Dynamic Trees se nikdy nedotkne, ani když ho soubor uvádí. Jsou to serverová data balíčku a na klientovi nic nevyžadují; bez souboru se nedělá nic navíc a listí se chová jako dosud. Při načtení se zapíše `Loaded N leaf decay rule(s)` a soubor, který nepojmenuje žádný registrovaný blok ani značku, zapíše `Leaf decay <key> names no registered blocks, ignoring it`.

## Pravidla růstu stromů

*výroba, kořist a obchod*

`<namespace>/tree_growth/*.json`

Pravidlo dává rostoucí stromy sazenicím, které nejsou tvoje: vanilla sazenicím nebo sazenicím jiných modů. Má stejné klíče růstu jako blok `sapling` v [Sazenice](03-blocks-and-items-1.md#sazenice) a nic nezaregistruje. Název souboru si zvolíš sám, čte se jen složka, a více souborů se sčítá.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Klíč                                | Povinný | Hodnota                    | Výchozí                                   | Co dělá                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------- | ------- | -------------------------- | ----------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                          | ano     | jeden cíl nebo seznam      |                                           | Stavy sazenic, které pravidlo přebírá. Cíl je `"minecraft:sapling:0"` (blok, pak meta), `{ "block": "minecraft:sapling", "meta": 2 }`, nebo `"#treeSapling"`, název ze slovníku rud, který se páruje přes předmět bloku a jeho meta při pádu. Když dvě pravidla sedí na jeden stav, vyhraje první načtené a druhé zapíše jedno varování |
| `chance`                            | ne      | číslo od `0` do `1`        | žádný: rozhodne vlastní náhodný tik bloku | Šance, že se počítá náhodný tik nebo růstový tik, `0.2` znamená jeden z pěti. Když je zadáno, RDPL rozhodne o náhodném ticku sazenice místo bloku                                                                                                                                                                                       |
| `light`                             | ne      | celé číslo, jako u Sazenic | žádný: rozhodne vlastní náhodný tik bloku | Když je zadáno, RDPL rozhodne o náhodném ticku sazenice místo bloku                                                                                                                                                                                                                                                                     |
| každý další klíč růstu v Sazenicích | ne      | jako u Sazenic             | jako u Sazenic                            | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` a `waterRange` fungují stejně i tady                                                                                                                                   |

Bez `trees` pravidlo mění jen to, co mění jeho ostatní klíče. Pravidlo bez jiného klíče než `saplings` zapíše jedno varování a nedělá nic.

Pravidlo nikdy nečte `stages`, `soil`, `log`, `leaves`, `height`, `structure` ani `structures`: o tom rozhodne vlastní fáze bloku, jeho test přežití a jeho vlastní strom. Pravidlo, které jmenuje jeden z tvých bloků `sapling` z RDPL, se přeskočí s jedním varováním, protože o něm rozhoduje JSON toho bloku. Odpovídající blok, který nejde kostní moučkou a nebere náhodné ticky, se přeskočí s jedním varováním, protože RDPL nemá způsob, jak ho rozjet.

Sazenice Dynamic Trees zůstávají vždy v Dynamic Trees. Pravidlo, které jednu jmenuje, se přeskočí a log to řekne.

Růst podle šance a podle náhodného ticku potřebuje randomTickSpeed nad 0; na 0 tohoto druhu nic neroste. Sazenice, kterou zasadila generace světa nebo struktura pod pravidlem `time`, začne jen z náhodného ticku, takže při randomTickSpeed 0 čeká, zatímco sazenice, kterou zasadil hráč, roste.

## Šíření květin

*výroba, kořist a obchod*

`<namespace>/flower_spreads/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Kostní moučka na trávě vyroste vysokou trávu a květiny, které patří danému biomu. Soubor zde přidá kolem bloku květiny podle volby balíčku z libovolného modu, ať moučku použije hráč, nebo dávkovač. Vanilkový růst běží dál, takže tyto květiny přibydou navíc. Květina se nikdy neumístí na místo, kam uživatel moučky nemůže květinu položit: claim, který zakazuje jeho umisťování, nebo zóna, jejíž seznam `places` tuto květinu odmítá, takové místo přeskočí. Bez souboru se nic nemění; balíček, který chce, aby o volbě rozhodoval hráč, přidá položku `config:` do `requires`, jak je popsáno v části Možnosti balíčku.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Klíč       | Povinný | Hodnota                                                                                          | Výchozí                                                                | Co dělá                                                                                                                                                                                  |
| ---------- | ------- | ------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam řetězců                                                                                   | žádný                                                                  | ID modů, které musí být načtené, nebo možnosti `config:`, jako jinde.                                                                                                                    |
| `on`       | ne      | seznam id bloků, s `meta` (1.12.2) nebo `properties` (1.20.1 a novější) jako ve skupině tvrdosti | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 a novější) | Bloky, na které se kostní moučka použije. Hodí se libovolný blok, který kostní moučka dokáže vypěstovat, třeba plodina.                                                                  |
| `flowers`  | ne      | seznam id bloků, s `meta` nebo `properties`                                                      | žádný                                                                  | Květiny k položení. Blok bez `meta` nebo `properties` položí kterýkoli ze svých stavů.                                                                                                   |
| `oreDict`  | ne      | seznam jmen rud (jen 1.12.2)                                                                     | žádný                                                                  | Každý blok zaregistrovaný pod těmito jmény rud se přidá ke květinám.                                                                                                                     |
| `tag`      | ne      | seznam blokových tagů (1.20.1 a novější)                                                         | žádný                                                                  | Každý blok s těmito tagy se přidá ke květinám.                                                                                                                                           |
| `everyMod` | ne      | bool                                                                                             | `false`                                                                | `true`: přidá se každá květina každého modu: na 1.12.2 každý květinový blok, na 1.20.1 a novějším tag `minecraft:small_flowers` bez vadnoucí růže. `false`: každou květinu modů nepřidá. |
| `radius`   | ne      | int, 1 až 8                                                                                      | `3`                                                                    | Jak daleko od bloku v kruhu mohou květiny sahat.                                                                                                                                         |
| `count`    | ne      | int, 1 až 64                                                                                     | `4`                                                                    | Nejvíc květin položených na jedno použití kostní moučky.                                                                                                                                 |

Květina jde jen do vzduchu, o jednu výš nad úrovní země použitého bloku, nebo o blok výš či níž, a jen tam, kde se může udržet; nikdy do bloku přímo nad použitým. Seznam květin se čte při každém použití, takže tagy a jména rud, která další mody doplní později, se stále počítají. Soubory se sčítají; použije se první soubor, jehož `on` drží blok. Soubor potřebuje aspoň jedno z `flowers`, `oreDict`, `tag` nebo `everyMod`. Při načtení se zapíše `Loaded N flower spread rule(s)`, a soubor bez registrovaného bloku v `on` nebo bez zdroje květin zapíše chybu a bude ignorován. Na 1.20.1 a novějším soubor s `oreDict` zapíše varování, ať použije `tag`. Je to data na serveru a na klientovi nic nepotřebují.

## Nošení

*výroba, kořist a obchod*

`<namespace>/carries/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Hráč, který se plíží a klikne pravým tlačítkem s prázdnou hlavní rukou, zvedne uvedený blok nebo moba; plížení s pravým klikem na blok ho položí zpět na kliknutou stěnu. Nesený blok si ponechá data své blokové entity a nesený mob všechna svá data entity. Nosič se pohybuje poloviční rychlostí, řádek na liště akcí říká, co nese, a náklad zůstane v datech hráče i po opětovném připojení a po smrti, pokud `onDeath` neurčí jinak. Řádky lišty akcí se posílají jako hotový text, takže je přečte i klient bez modu.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Klíč                                                                                                    | Povinný | Hodnota                            | Výchozí | Co dělá                                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ------- | ---------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | ne      | text                               | žádný   | Postup, který hráč musí mít, aby mohl zvednout to, co tento soubor uvádí. Bez něj soubor platí pro všechny                                                                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu               | žádný   | Postavení, které hráč potřebuje, aby mohl zvednout to, co tento soubor uvádí, kontrolované stejně jako zámek receptu. Hráč, který ho nemá, dostane obvyklý řádek odmítnutí                                                                                 |
| `onDeath`                                                                                               | ne      | `keep`, `drop`, `release`          | `keep`  | Co se stane s nošeným kusem, když nosič zemře. `keep`: zůstane v datech hráče. `drop`: blok vypadne jako předmět, mob se pustí. `release`: blok se položí na místo, kde hráč zemřel, nebo vypadne jako předmět, pokud je to místo obsazené, a mob se pustí |
| `blocks`                                                                                                | ne      | seznam id bloků nebo objektů shody | žádný   | Bloky, které lze nést, vanilla nebo z balíčku. Každý záznam se píše jako záznam `blocks` v Těžení žil: id, `modid:block:meta` nebo objekt s `block` a `meta`. Blok, který nic neregistruje, se přeskočí s řádkem v logu                                    |
| `mobs`                                                                                                  | ne      | seznam ID entit                    | žádný   | Moby, které lze nést, podle ID entity, vanilkové nebo z balíčku. ID, které nic nezaregistruje, se přeskočí s řádkem v logu                                                                                                                                 |
| `includeVariants`                                                                                       | ne      | boolean                            | `false` | `true`: moby uvedené v tomto souboru pokryjí i varianty entit, které na nich stojí. `false`: nesou se jen přesná ID                                                                                                                                        |
| `requires`                                                                                              | ne      | seznam řetězců                     | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako u každé definice                                                                                                                                                      |

Jen ID, žádné štítky. Dvoublokové stavby jako dveře, vysoké rostliny a postele nést nejde, stejně jako chráněné bloky a bloky s tvrdostí pod 0. Jezdci moba se při zvednutí shodí, vodítko se zvlášť neřeší a na nosiči se nic nevykresluje. Nesená data se při přechodu na novější verzi hry neopravují a náklad, jehož blok nebo mob už neexistuje, se smaže s chybovým řádkem v logu. Plížící se mob z balíčku s úložným rozhraním se zvedne místo otevření.

## Spárované dveře

*výroba, kořist a obchod*

`<namespace>/paired_doors/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Dveře, které stojí vedle jiných dveří se zrcadlově otočenými panty, se pohybují společně s nimi. Když hráč jedny použije, redstonový signál je změní nebo je mob otevře či zavře, jejich protějšek se otevře nebo zavře stejně, takže dvoje dveře se chovají jako jedny. Bez souboru se nic nemění; balíček, který chce, aby spárování bylo na volbě hráče, dá položku `config:` do `requires`, jak je popsáno pod Možnosti balíčku.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Klíč             | Povinný | Hodnota                                | Výchozí | Co dělá                                                                                                                                                                                                               |
| ---------------- | ------- | -------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | ne      | seznam řetězců                         | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako jinde.                                                                                                                           |
| `blocks`         | ne      | seznam ID bloků nebo objektů s `block` | žádný   | Dveře, které tohle pravidlo pokrývá. Piš jen ID: meta dveří nese orientaci a stav otevření, ne druh, takže jimi dveře nevyberete. Pravidlo potřebuje `blocks` nebo `all`, jinak zapíše chybový řádek a je přeskočeno. |
| `all`            | ne      | bool                                   | `false` | `true`: počítají se všechny dveře všech modů, bez seznamu. `false`: počítají se jen dveře v seznamu.                                                                                                                  |
| `unlessSneaking` | ne      | bool                                   | `true`  | `true`: hráč v plížení posune jen dveře, které použil. `false`: plížení nic nemění.                                                                                                                                   |
| `mobs`           | ne      | bool                                   | `false` | `true`: dveře, které změní mob, příkaz nebo kód jiného modu, posunou i svůj protějšek. `false`: zachová se dnešní chování a protějšek se nehne.                                                                       |

Dvoje dveře se spárují, když protějšek stojí přímo vedle dveří, má zrcadlově otočené závěsy a stejnou orientaci, pokrývá ho stejné pravidlo, je ve stejném stavu otevření, v jakém byly dveře před změnou, a dá se otevřít rukou stejným způsobem. Železné dveře se párují se železnými dveřmi a řídí se redstonem a moby, ale kliknutí rukou je nikdy nepohne. Redstonový signál na kterýchkoli dveřích pohne oběma a protějšek, který redstone drží napájený, jeho dvojice nikdy nezavře. Cokoli, co není kliknutí hráče ani redstone, se na 1.12.2 počítá jako změna moba a protějšek ji sleduje jen tehdy, když je `mobs` pravda. Kliknutí pohne protějškem jen tehdy, když hráč smí použít oboje dveře podle pravidel claimů, a změna redstonem nebo mobem ho pohne jen tehdy, když oboje dveře patří stejnému vlastníkovi claimu. Protějšek stojící v zóně, jejíž seznam `opens` tyto dveře odmítá, se nepohne, ať změnil první dveře kdokoli. Protějšek, který se pohne jako první, vyvolá skriptovou událost `block_interact` pro svou pozici a skript, který ji zruší, nechá protějšek být. Falešní hráči pár nikdy nepohnou a padací dvířka a branky nejsou zahrnuty. Načtení zapíše `Loaded N paired door rule(s)` a soubor, který nepojmenuje žádný zaregistrovaný blok, zapíše chybový řádek a je přeskočen. Na 1.12.2 klíč `tag` neexistuje; štítky jsou od 1.20.1 výš.

## Chování dispenzerů

*výroba, kořist a obchod*

`<namespace>/dispenser_behaviors/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Určuje, co dispenzer udělá s předmětem. Soubor drží jeden objekt nebo seznam objektů.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Klíč                                      | Typ              | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------- | ---------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | text nebo seznam | žádný         | Předměty, které dispenzer zpracovává. Každý je `namespace:name` (všechny mety), `namespace:name:meta` nebo `#` a jméno ore dictionary. `*` se nepřijímá. Neznámý předmět zaloguje jeden řádek.                                                                                                                  |
| `food`                                    | logická hodnota  | `false`       | `true`: odpovídají jen předměty jídla a bez `item` odpovídá každý předmět jídla.                                                                                                                                                                                                                                |
| `action`                                  | text             | žádný         | Jedna z akcí níže. Neznámá zaloguje řádek s názvem souboru a položka se přeskočí. Smí chybět, když je zadán skript.                                                                                                                                                                                             |
| `when`                                    | objekt           | žádný         | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované u dispenzeru. Když neprojde, zkusí se další pravidlo pro předmět, pak chování, které předmět měl dřív.                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | jako obvykle     | žádný         | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Skript vidí `world`, `pos`, `facing` (název), `stack` a `rdpl`. Pravdivá hodnota znamená, že předmět zpracoval a sám musí zmenšit stack. `false` nebo `null` spustí `action`. Selhání skriptu nic nezmění a zaloguje jeden řádek. |
| `block`                                   | id bloku         | blok předmětu | Jen `place`. Blok, který se položí před dispenzer, jako `namespace:name` nebo `namespace:name:meta`. Neznámý blok položku přeskočí.                                                                                                                                                                             |
| `entity`                                  | id entity        | žádný         | Jen `shoot`, povinné. Entita, která se vyvolá před dispenzerem. Neznámé id, nebo žádné, položku přeskočí.                                                                                                                                                                                                       |
| `speed`                                   | číslo            | `1.1`         | Jen `shoot`. Jak rychle entita z dispenzeru odletí.                                                                                                                                                                                                                                                             |
| `inaccuracy`                              | číslo            | `6.0`         | Jen `shoot`. Jak daleko se výstřel může odchýlit od přímého směru. `0` letí rovně.                                                                                                                                                                                                                              |
| `requires`                                | seznam           | žádný         | Id balíčků, které musí být všechny načtené, aby položka platila.                                                                                                                                                                                                                                                |

| Akce    | Co dispenzer udělá                                                                                                                                               |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Vyhodí jeden předmět ven, jako to vanilla dělá u předmětu, pro který nemá chování.                                                                               |
| `place` | Položí blok před sebe, pokud je to místo nahraditelné, například vzduch, a spotřebuje jeden předmět. Jinak předmět vyhodí.                                       |
| `shoot` | Vyvolá entitu před sebou, která letí ve směru, kam dispenzer míří, a spotřebuje jeden předmět.                                                                   |
| `fluid` | Položí před sebe tekutinu, kterou předmět drží, jako plné vědro, a vyprázdněný obal zůstane ve slotu. Bez tekutiny nebo bez nahraditelného místa předmět vyhodí. |
| `none`  | Nedělá nic a stack si ponechá. Dispenzer přehraje zvuk neúspěšného kliknutí.                                                                                     |

Položka nahradí jakékoli chování, které předmět měl, včetně vlastního chování předmětu z balíčku. Když dvě položky odpovídají stejnému stacku, zkusí se dřív ta přečtená jako poslední. Pravidlo, jehož skript vrátí `false` nebo `null` a nemá `action`, předá řízení dalšímu pravidlu a pak chování, které předmět měl dřív. Každé znovunačtení nejdřív vrátí herní chování, takže vyjmutí souboru ho obnoví.

## Přeměny pístem

*výroba, kořist a obchod*

`<namespace>/piston_conversions/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Promění blok v jiný, když ho píst vtlačí: blok se posune o jeden krok a usadí se jako nový blok. Položka může také promění vypadlý předmět v jiný, když se posunutý blok přesune na jeho místo. Soubor drží jeden objekt nebo seznam objektů, každý buď s `block`, nebo s `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Klíč                                      | Typ             | Výchozí | Co dělá                                                                                                                                                                                                          |
| ----------------------------------------- | --------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id bloku        | žádný   | Blok, který vtlačení přemění. `namespace:name` pokryje každý druh toho bloku; `namespace:name:meta` jen tu metu. Neznámý blok zaloguje řádek a položka se přeskočí. Zadej buď `block`, nebo `item`, nikdy obojí. |
| `item`                                    | id předmětu     | žádný   | Vypadlý předmět, který vtlačení přemění, jako `namespace:name`, `namespace:name:meta` nebo `namespace:name:*` pro každou metu.                                                                                   |
| `becomes`                                 | id bloku/objekt | žádný   | Povinné. U `block` na co se blok promění, jako `namespace:name` nebo `namespace:name:meta`. U `item` objekt s klíči `item` a `count` z [Přeměny výbuchem](#přeměny-výbuchem).                                    |
| `minHarvestLevel`                         | číslo           | žádný   | Jen položky `block`. Vtlačený blok musí vyžadovat aspoň tuto úroveň sběru.                                                                                                                                       |
| `maxPerPush`                              | číslo           | `0`     | Nejvíce přeměn, které tato položka provede při jednom vtlačení. `0` znamená bez omezení.                                                                                                                         |
| `when`                                    | objekt          | žádný   | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované tam, kde vtlačený blok dosedne.                                                                                                                          |
| `script`, `scriptFile`, `args`, `include` | jako obvykle    | žádný   | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Pravdivá hodnota přemění; `false` nebo selhání ponechá vše tak, jak je, a selhání zaloguje jeden řádek.                            |
| `requires`                                | seznam          | žádný   | Id balíčků, které musí být všechny načtené, aby položka platila.                                                                                                                                                 |

Položky `item` a položky s `maxPerPush`, `when` nebo skriptem běží jen na serveru, takže klient vidí, jak se starý blok pohybuje, a nový, až dosedne.

Přeměnu spustí jen vtlačení: lepivý píst, který blok vtahuje zpět, ho nechá, jak je. Pravidlo s metou má přednost před pravidlem pro celý blok a když dvě položky jmenují stejný blok, vyhrává ta přečtená jako poslední. Bloky, které píst rozbije místo posunutí, jako květiny, se nepřemění, a vypadlý předmět se přemění jen přes položku `item`. Blok ukazuje svůj nový vzhled už během pohybu a svět uložený uprostřed vtlačení si ponechá nový blok. Na serveru, jehož hráči balíček nemají, vidí starý blok, jak se pohybuje, a nový, až dosedne. Každé znovunačtení začíná bez pravidel, takže vyjmutí souboru přeměnu zastaví. Načtení zaloguje `Loaded N piston conversion(s)`.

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
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Klíč                                      | Typ             | Výchozí    | Co dělá                                                                                                                                                                                                                                                         |
| ----------------------------------------- | --------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id předmětu     | žádný      | Vypadlý předmět, který se přemění, jako `namespace:name`, `namespace:name:meta` nebo `namespace:name:*` pro každou metu. Neznámý předmět zaloguje řádek s názvem souboru a id a soubor se přeskočí. Povinné, pokud není zadáno `inputs`.                        |
| `inputs`                                  | seznam          | žádný      | Jen `item_in_fluid`, místo `item`. Objekty s `item`, `count` (`1`) a `consume` (`true`: předměty se spotřebují; `false`: musí tam jen ležet). Všechny musí ležet ve stejném prostoru bloku.                                                                     |
| `fluid`                                   | název tekutiny  | žádný      | Jen `item_in_fluid`, povinné. Tekutina, v níž musí předmět ležet: `water`, `lava`, název tekutiny z Forge nebo id jejího bloku. Platí stojící i tekoucí tekutina. Název, který neodpovídá žádné položitelné tekutině, soubor přeskočí.                          |
| `fluidConsume`                            | logická hodnota | `false`    | Jen `item_in_fluid`. `true`: přeměna odstraní blok tekutiny.                                                                                                                                                                                                    |
| `ticks`                                   | číslo           | `20` / `0` | U `item_in_fluid` kolik herních ticků (20 za sekundu) musí předmět zůstat v tekutině; opuštění tekutiny počítání začne znovu. U `burn_conversions` jak dlouho musí předmět dostávat poškození ohněm, než se přemění; `0` znamená hned, mezitím mu nic neublíží. |
| `becomes`                                 | objekt          | žádný      | Povinné. Na co se předmět promění, s klíči níže.                                                                                                                                                                                                                |
| `when`                                    | objekt          | žádný      | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované tam, kde předmět leží.                                                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | jako obvykle    | žádný      | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Skript vidí vypadlý předmět jako `entity`. Pravdivá hodnota přemění; `false` nebo selhání ho nechá být a selhání zaloguje jeden řádek.                                            |
| `requires`                                | seznam          | žádný      | Id balíčků, které musí být všechny načtené, aby soubor platil.                                                                                                                                                                                                  |

| Klíč v `becomes` | Typ         | Výchozí | Co dělá                                                                                                                                           |
| ---------------- | ----------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`           | id předmětu | žádný   | Výsledek, jako `namespace:name` nebo `namespace:name:meta`, s NBT ve složených závorkách za ním, je-li potřeba. Volitelné u `block` nebo `fluid`. |
| `count`          | číslo       | `1`     | Kolik výsledků dá každý vstupní předmět nebo každá sada `inputs`.                                                                                 |
| `block`          | id bloku    | žádný   | Jen `item_in_fluid`. Blok, který zaujme místo tekutiny. Nelze spolu s `fluid`.                                                                    |
| `fluid`          | tekutina    | žádný   | Jen `item_in_fluid`. Tekutina, která zaujme místo původní tekutiny. Nelze spolu s `block`.                                                        |

S `block`, `fluid` nebo `fluidConsume` probíhá jedna přeměna najednou a spotřebuje jeden z každého vstupu, nebo `count` z každého v `inputs`.

Každý předmět ve vypadlém stacku se promění: 16 písku s `count` 2 dá 32 hliněných kuliček. Výsledek zabere místo vypadlého předmětu a co se nevejde do jednoho stacku, vypadne vedle jako další stacky. Když dva soubory přeměňují tentýž předmět (ve stejné tekutině), vyhrává ten přečtený jako první.

Přeměna hořením nastane při každém poškození ohněm: lávou, ohnivým blokem, hořící tekutinou nebo předmětem, který už hoří. Výsledek nehoří. Leží v lávě nebo ohni nepoškozen, dokud ho někdo nesebere nebo nezmizí, nebo dokud se jeho chunk neuvolní; potom hoří jako každý jiný předmět. Předmět, kterému oheň neublíží (ten s `fireResistant`), se přeměňuje jen v ohnivém bloku, protože ho láva nepoškodí.

Láva zničí předmět do dvou ticků, takže soubor `item_in_fluid` pro `lava` potřebuje `ticks` 1, vstup s `fireResistant`, nebo místo něj přeměnu hořením.

Čas strávený v tekutině se neukládá: předmět, jehož chunk se uvolní dřív, než se přemění, začne počítat znovu. Obě složky se čtou znovu při každém znovunačtení.

## Přeměny výbuchem

*výroba, kořist a obchod*

`<namespace>/explosion_conversions/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Promění blok nebo vypadlý předmět v jiný, když ho výbuch zasáhne. Soubor drží jeden objekt nebo seznam objektů, každý s buď `block`, nebo `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Klíč                                      | Typ                   | Výchozí | Co dělá                                                                                                                                                                                                                                      |
| ----------------------------------------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id bloku              | žádný   | Blok, který by výbuch rozbil. `namespace:name` pokryje každý druh toho bloku; `namespace:name:meta` jen tu metu. Neznámý blok zaloguje řádek a položku přeskočí. Zadej buď `block`, nebo `item`, nikdy obojí.                                |
| `item`                                    | id předmětu           | žádný   | Vypadlý předmět, který výbuch zachytí, jako `namespace:name`, `namespace:name:meta` nebo `namespace:name:*` pro každou metu. Neznámý předmět zaloguje řádek a položku přeskočí.                                                              |
| `becomes`                                 | id bloku, nebo objekt | žádný   | Povinné. U `block` blok, který zůstane na svém místě, jako `namespace:name` nebo `namespace:name:meta`. U `item` objekt s klíči níže.                                                                                                        |
| `chance`                                  | číslo                 | `1.0`   | 0 až 1. Šance, že se každý zachycený blok nebo vypadlý stack přemění.                                                                                                                                                                        |
| `when`                                    | objekt                | žádný   | Klíče [Kdy](08-game-modes.md#kdy) z karty, kontrolované u bloku nebo předmětu.                                                                                                                                                               |
| `script`, `scriptFile`, `args`, `include` | jako obvykle          | žádný   | [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Pravdivá hodnota přemění; `false` nebo selhání ponechá věci tak, jak jsou, a selhání zaloguje jeden řádek. Skript položky předmětu vidí předmět jako `entity`. |
| `requires`                                | seznam                | žádný   | Id balíčků, které musí být všechny načtené, aby položka platila.                                                                                                                                                                             |

| Klíč v `becomes` | Typ         | Výchozí | Co dělá                                                                                                         |
| ---------------- | ----------- | ------- | --------------------------------------------------------------------------------------------------------------- |
| `item`           | id předmětu | žádný   | Výsledek, jako `namespace:name` nebo `namespace:name:meta`, s NBT ve složených závorkách za ním, je-li potřeba. |
| `count`          | číslo       | `1`     | Kolik výsledků dá každý vstupní předmět.                                                                        |

Přeměněný blok se nerozbije a nic nevypadne: zůstane na místě jako nový blok. Pravidlo s metou má přednost před pravidlem pro celý blok, a když dvě položky jmenují stejný blok, vyhrává ta přečtená jako poslední. Přeměněný předmět zabere místo vypadlého předmětu a výbuch mu neublíží. Každý předmět ve stacku se přemění a co se nevejde do jednoho stacku, vypadne vedle jako další stacky. Když dvě položky jmenují stejný předmět, vyhrává první přečtená. Přeměny se spouštějí jen na serveru. Každé znovunačtení začíná bez pravidel, takže vyjmutí souboru přeměnu zastaví. Načtení zaloguje `Loaded N explosion conversion(s)`.

---

## Vkládání do kořisti

*výroba, kořist a obchod*

`<namespace>/loot_injections/*.json`

Soubor v této složce přidá pooly do tabulek kořisti, které už existují, ať vanilla nebo modové, a nenahrazuje je tak, jak to dělá soubor v `loot_tables/`. Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Přidaný pool se připojí až poté, co proběhnou odstranění z [Odstranění z kořisti](#odstranění-z-kořisti), takže ho odstranění nikdy neodeberou.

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

| Klíč         | Povinný                          | Hodnota                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                      |
| ------------ | -------------------------------- | --------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ne                               | seznam řetězců              | žádné   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                                                                                     |
| `target`     | ano, pokud není dán `targetType` | řetězec nebo seznam řetězců | žádné   | Tabulky, do kterých soubor přidává. Každá položka je id tabulky (holé jméno dostane `minecraft:`), `@namespace` pro každou tabulku tohoto jmenného prostoru, nebo `/regex/`, který musí odpovídat celému `namespace:path`                                                                    |
| `targetType` | ano, pokud není dán `target`     | řetězec                     | žádné   | Zúží tabulky podle druhu: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) nebo `fishing` (`gameplay/fishing`). Spolu s `target` musí platit obě. `gift`, `barter` a `archaeology` se přijmou, ale na této verzi nic neodpovídají, s varováním. Jiná hodnota soubor ignoruje |
| `pools`      | ano                              | seznam objektů poolů        | žádné   | Běžné pooly tabulky kořisti, psané jako v souboru v `loot_tables/`. Každý se přidá do každé tabulky, na kterou soubor míří. Dej každému vloženému poolu vlastní `name`, protože pool, jehož jméno v tabulce už je, se zapíše do logu a přeskočí                                              |
| `where`      | ne                               | objekt                      | žádné   | `dimensions`, `environments`, `seasons`, `biomes` a `structures`. Přidá se jako podmínka ke každému poolu souboru, takže pool losuje jen na tom místě. Když chybí, platí všude                                                                                                               |

Jakákoli tabulka kořisti může také používat vlastní podmínku skriptu a funkci skriptu RDPL, ve vložené skupině nebo kdekoli jinde.

Podmínka `rdpl:script` bere klíče [Kdy](08-game-modes.md#kdy) z karty a klíče skriptu, zapsané přímo v podmínce. Hráč je zabiják; jinak se posuzuje ubitá bytost, jinak pozice. Chyba se počítá jako false.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

Funkce `rdpl:script` spustí skript nad vypadlým stackem. Vidí `item`, `entity` (ubitou bytost), `player` (zabijáka), `pos` a `rdpl`. Stack předmětů, který vrátí, nahradí drop; `false`, `null` nebo selhání ho ponechá. Vyžaduje `script` nebo `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Obojí přijímá [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

- Nastav `lootInjections` v configu na `false`, aby se složka vypnula. Tabulky kořisti jsou serverová data, takže stačí samotný server.
- Klíče `target` a `targetType` fungují stejně v [Odstranění z kořisti](#odstranění-z-kořisti).

## Odstranění z kořisti

*výroba, kořist a obchod*

`<namespace>/loot_removals/*.json`

Soubor v této složce upravuje tabulku kořisti, která už existuje, ať už vanilla nebo modovou: vyjme z ní položky, změní jejich váhu, počet nebo předmět, upraví pool, nebo tabulku vyprázdní. Tabulku přitom nenahrazuje, na rozdíl od souboru v `loot_tables/`. Soubor může jmenovat několik tabulek přes `target` a `targetType` (stejné klíče jako v [Vkládání do kořisti](#vkládání-do-kořisti)), a několik souborů pro stejnou tabulku se použije všech.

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

| Klíč         | Hodnota                                                  | Co dělá                                                                                                                                                                                                                          |
| ------------ | -------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | seznam řetězců                                           | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                         |
| `target`     | řetězec nebo seznam řetězců                              | Tabulky, které soubor upravuje: id tabulky (holé jméno dostane `minecraft:`), `@namespace` pro každou tabulku tohoto jmenného prostoru, nebo `/regex/` porovnaný s celým `namespace:path`. Povinné, pokud není dán `targetType`. |
| `targetType` | řetězec                                                  | `chest`, `block`, `entity` nebo `fishing`: jen tabulky tohoto druhu. Spolu s `target` musí platit obě. `gift`, `barter` a `archaeology` na této verzi nic neodpovídají. Jiná hodnota soubor ignoruje.                            |
| `clear`      | logická hodnota, výchozí `false`                         | `true`: odstraní všechny pooly. Tabulka zůstane prázdná a ostatní klíče se ignorují. `false`: pooly zůstanou tak, jak jsou napsány.                                                                                              |
| `entries`    | pole `{pool, entry}` nebo `{pool, item nebo entry, set}` | `{pool, entry}` odstraní položku `entry` z poolu `pool`. Objekt se `set` místo toho upravuje položky, viz níže.                                                                                                                  |
| `items`      | pole id předmětů nebo objektů předmětů                   | Odstraní každou položku daného předmětu ze všech poolů. Objekt testuje předmět přesněji, viz níže.                                                                                                                               |
| `pools`      | pole objektů                                             | Mění pool na místě, viz níže.                                                                                                                                                                                                    |
| `replace`    | objekt, id předmětu na id předmětu                       | Každá položka prvního předmětu ve všech poolech dostane místo něj druhý předmět. Váha, kvalita, funkce, podmínky a jméno položky zůstanou.                                                                                       |

Objekt v `items` má tyto klíče a položka, která žádný z nich netestuje, se ignoruje:

| Klíč                   | Hodnota                 | Co testuje                                                                                             |
| ---------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------ |
| `id`                   | id předmětu             | Předmět je tento                                                                                       |
| `enchanted`, `damaged` | logická hodnota         | Kus je (`true`), nebo není (`false`) očarovaný či poškozený                                            |
| `nbt` nebo `component` | objekt nebo řetězec NBT | Kus nese tyto tagy. Oba klíče na této verzi znamenají totéž, a když jsou dané oba, položka se ignoruje |
| `allOf`, `anyOf`       | neprázdný seznam tvarů  | Platí všechny, nebo alespoň jeden tvar. Tvar je id předmětu, nebo objekt s těmito klíči                |
| `not`                  | tvar předmětu           | Tvar neplatí                                                                                           |

Objekt `entries` s `set` mění položky, které najde, a nic neodstraňuje. Potřebuje právě jeden z klíčů `item` (každá položka daného předmětu) nebo `entry` (položka tohoto jména). `pool` je nepovinný; když chybí, platí všechny pooly:

| Klíč (uvnitř `set`) | Hodnota                         | Co dělá                                                                                                       |
| ------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `weight`            | celé číslo, 0 až 1000000        | Váha položky                                                                                                  |
| `quality`           | celé číslo, -1000000 až 1000000 | Kvalita položky                                                                                               |
| `count`             | číslo, nebo `{min, max}`        | Funkce `set_count` přidaná za vlastní funkce položky. Položka, která není předmětová, ji ignoruje s varováním |

Objekt `pools` potřebuje `pool` a aspoň jeden z ostatních klíčů:

| Klíč         | Hodnota                  | Co dělá                                                           |
| ------------ | ------------------------ | ----------------------------------------------------------------- |
| `pool`       | jméno poolu              | Pool, který se mění, hledaný stejně jako u `entries`              |
| `rolls`      | číslo, nebo `{min, max}` | Nahradí počet losování poolu                                      |
| `bonusRolls` | číslo, nebo `{min, max}` | Nahradí bonusová losování poolu                                   |
| `conditions` | seznam podmínek kořisti  | Nahradí každou podmínku poolu, takže `[]` pool nechá bez podmínek |
| `functions`  | seznam funkcí kořisti    | Přidá se za funkce každé předmětové položky poolu                 |

- `pool` nejdřív hledá podle jména poolu. Když žádný pool takové jméno nemá, `main` znamená první pool a `pool<N>` pool na indexu N, počítáno od 0.
- `entry` je jméno položky, což je její id předmětu, pokud tabulka nenastaví `entryName`.
- Holé id v `items` ignoruje funkce položky, takže ji odstraní bez ohledu na počet, poškození nebo NBT, které by dala. Objekt v `items`, který testuje `enchanted`, `damaged` nebo `nbt`, může posoudit jen kus, který tabulka losuje, takže odstraní odpovídající kusy z toho, co tabulka dá, místo aby odstranil položku.
- V jednom souboru je pořadí: odstranění z `entries`, pak `items`, `replace`, `entries` s `set` a nakonec `pools`.
- Odstranění běží před `loot_injections`, takže přidaný pool se nikdy neodstraní. Mod, který do tabulky přidá položky až po RDPL, si své přidané položky ponechá.
- Pool, položka nebo předmět, který nic nenajde, je varování v `rdpl.log`, takže balíček funguje i poté, co se mod odebere.
- `lootRemovals` v configu je vypne. Tabulky kořisti jsou serverová data, takže stačí samotný server.
- Chceš-li z dropů mobu odebrat předmět podle toho, co mob nosil nebo držel, použij [Dropy mobů](#dropy-mobů): výstroj padá mimo tabulku kořisti, takže `items` sem nedosáhne.

## Moderní názvy tabulek kořisti

*výroba, kořist a obchod*

Tabulky kořisti psané pro novější verze Minecraftu používají jména, která 1.12.2 nezná. RDPL jich registruje devět, takže taková tabulka, nebo pool v souboru `loot_tables/`, `loot_injections/` nebo `loot_removals/`, se načte tak, jak je napsaná. Jména se používají tak, jak je používá novější verze: podmínky přes `condition`, položky přes `type`, funkce přes `function` a vlastnosti entity uvnitř `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Podmínky:

| Název            | Klíč                                         | Hodnota                              | Co dělá                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------- | -------------------------------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | seznam podmínek                      | Platí, když platí alespoň jeden člen                                                                                                                                                                                                                                                                                                                                       |
| `all_of`         | `terms`                                      | seznam podmínek                      | Platí, když platí každý člen                                                                                                                                                                                                                                                                                                                                               |
| `inverted`       | `term`                                       | jedna podmínka                       | Platí, když člen neplatí                                                                                                                                                                                                                                                                                                                                                   |
| `weather_check`  | `raining`, `thundering`                      | logická hodnota každá, obě nepovinné | Platí, když déšť a bouře ve světě odpovídají zadanému. Klíč, který chybí, se nekontroluje                                                                                                                                                                                                                                                                                  |
| `time_check`     | `value`, `period`                            | číslo nebo `{min, max}`; celé číslo  | Platí, když je čas ve světě v `value`. Při `period` nad 0 se čas nejdřív vezme modulo tato perioda, takže `24000` z něj udělá denní dobu                                                                                                                                                                                                                                   |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | celá čísla, výchozí `0`; objekt      | Kontroluje blok na pozici entity, jejíž kořist se losuje, nebo zabijáka, když žádná není, posunutý o offsety. Když nejsou ani jedni, neplatí nikdy. `predicate.light.light` je číslo nebo `{min, max}`, v jehož rozsahu musí být úroveň světla, a `predicate.fluid.fluids` seznam jmen tekutin, z nichž blok musí jednu mít. Jiný člen `predicate` se ignoruje s varováním |

Vlastnosti entity, psané uvnitř `properties` podmínky `entity_properties`:

| Název      | Hodnota                                          | Co dělá                                                                                                                                                   |
| ---------- | ------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `distance` | objekt s `x`, `y`, `z`, `horizontal`, `absolute` | Platí, když vzdálenost od entity, jejíž kořist se losuje, k testované entitě odpovídá. Když tabulka žádnou entitu nemá, neplatí nikdy                     |
| `slots`    | objekt, název slotu na predikát předmětu         | Platí, když pro každý uvedený název aspoň jeden slot s tím jménem drží předmět odpovídající predikátu. Neznámý název slotu způsobí, že se tabulka nenačte |

Názvy slotů jsou `weapon` (totéž jako `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` až `hotbar.8`, `inventory.0` až `inventory.26`, `enderchest.0` až `enderchest.26`, `villager.0` až `villager.7`, `horse.saddle` a `horse.0` až `horse.14`. `*` na konci názvu (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) znamená jakýkoli slot dané skupiny.

Položky, psané jako `type` s `minecraft:` nebo bez něj:

| Název          | Klíče                                                      | Co dělá                                                     |
| -------------- | ---------------------------------------------------------- | ----------------------------------------------------------- |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Nabídne první člen, jehož podmínky platí, a žádný další     |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Nabídne členy popořadě, až po první, jehož podmínky neplatí |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Nabídne každého člena, jehož podmínky platí                 |

To, co složená položka nabízí, losuje pool stejně jako její ostatní položky: jeden výběr na losování, podle váhy, mezi vším nabídnutým. `weight` je výchozí `1` a `quality` `0`. Vlastní `conditions` položky musí platit nejdřív a potomci mohou být také složené položky.

Funkce:

| Název             | Klíč      | Hodnota                               | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | --------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `toggle_tooltips` | `toggles` | objekt id popisku na logickou hodnotu | `true` ukáže tu část popisku předmětu, `false` ji skryje, změnou `HideFlags` předmětu. Id jsou `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, a `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, které sdílejí jeden příznak. Jiné id se ignoruje s varováním |

## Krmiva k rozmnožování

*zvířata*

`<namespace>/breeding/*.json`

Název souboru si zvolíte sami, čte se jen složka a více souborů se skládá.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Klíč         | Povinné | Hodnota                  | Výchozí | Co dělá                                                               |
| ------------ | ------- | ------------------------ | ------- | --------------------------------------------------------------------- |
| `entity`     | ano     | registrační název entity | žádný   | Zvíře podle přesného registračního názvu. Podtřídy se neberou v úvahu |
| `items`      | ano     | seznam názvů předmětů    | žádný   | Krmivo. Název předmětu může končit na `:meta`                         |
| `temptSpeed` | ne      | číslo                    | `1.0`   | Jak rychle zvíře jde za hráčem, který drží některý z těchto předmětů  |

Přidávají se k tomu, co zvíře už přijímá. Krmí zvíře stejně jako jeho vlastní krmivo: pravý klik přivede dospělého do lásky a zrychlí mládě. Koně, osli, muly a lamy musí být ochočení a dospělí, jako u zlaté mrkve, a krmivo hříbě neléčí ani neurychlí jeho růst. Zvíře, které už následuje své vlastní krmivo (prase, kuře, kráva, ovce, houbová kráva, králík, ocelot), následuje i hráče, který drží tyto předměty, rychlostí `temptSpeed`; ostatní za hráčem nezačnou chodit. Zvíře z modu funguje podle svého id, pokud jeho vlastní třída neurčuje krmivo sama.

## Dropy mobů

*výroba, kořist a obchod*

`<namespace>/mob_drops/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Soubor vyjme pojmenované předměty z toho, co vyjmenovaní mobové upustí při smrti, ať se do dropu dostaly jakkoli (z tabulky kořisti, nebo z nošené a držené výstroje), a přidá k nim stacky. Pravidlo může záviset na tom, co drží zabiják, na druhu poškození, které mob zabilo, a na tom, zda mob už nějaký předmět upustil. Bez souboru se nic nevyjme ani nepřidá.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Přidání může také záviset na hráči, který zabil, a škálovat se s Looting:

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Druhý soubor dá wither kostlivci vlastní hlavu, pokud ji ještě neupustil:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Soubor může vyměnit jeden drop za jiný a přidání může záviset na dropu, který už tam je, dát zkušenost, nebo vyžadovat, aby měl zabiják dané Luck:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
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

| Klíč                                                                                                           | Povinné                      | Hodnota                                                          | Výchozí   | Co dělá                                                                                                                                                                                                                                                                     |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------- | ---------------------------------------------------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | ne                           | seznam řetězců                                                   | žádné     | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                                                                    |
| `entities`                                                                                                     | ano                          | seznam názvů entit, druhů, týmů nebo štítků                      | žádný     | Moby, na které soubor platí, vanilla nebo z libovolného modu: id, druh (`#monster`, `#creature`, `#ambient`, `#water_creature`, nebo `#skeleton` pro všechny druhy koster), `team:<team>` pro členy týmu ze scoreboardu, `tag:<tag>` pro entity s daným příkazovým štítkem. |
| `includeVariants`                                                                                              | ne                           | boolean                                                          | `false`   | `true`: varianta entity se počítá také jako entita, na které je založena, takže varianta `minecraft:zombie` dostane pravidlo uvedené pro zombie. `false`: počítá se jen přesné id                                                                                           |
| `strip`                                                                                                        | ne                           | seznam id předmětů (`id:meta`), nebo `#` a jméno ze slovníku rud | žádný     | Odebráno z dropů těchto mobů                                                                                                                                                                                                                                                |
| `stripTagged`                                                                                                  | ne                           | logická hodnota                                                  | `false`   | `true`: stack s NBT jiným než poškození (začarovaný, pojmenovaný) se odstraní z dropů, stejně jako `strip`. `false`: ponechá se                                                                                                                                             |
| `replace`                                                                                                      | ne                           | objekt, předmět na předmět                                       | žádný     | Každý drop prvního předmětu (`id`, nebo `id:meta`; bez meta sedí jakákoli meta) se změní na druhý předmět a zachová svůj počet. Když nový předmět má podtypy, zachová se i meta dropu. Běží po `strip` a před `adds`. Soubor jen s `replace` je platný                      |
| `except`                                                                                                       | ne                           | seznam názvů entit, druhů, týmů nebo štítků                      | žádný     | Moby, které soubor vynechá, i když je `entities` uvádí, ve stejných podobách                                                                                                                                                                                                |
| `adds`                                                                                                         | ne                           | seznam objektů                                                   | žádný     | Stacky přidané k dropům, v pořadí                                                                                                                                                                                                                                           |
| `adds[].item`                                                                                                  | ano, pokud není `experience` | id předmětu, `id:meta`                                           | žádný     | Co se přidá                                                                                                                                                                                                                                                                 |
| `adds[].count`                                                                                                 | ne                           | celé číslo, nebo `{min, max}`                                    | `1`       | Velikost stacku                                                                                                                                                                                                                                                             |
| `adds[].chance`                                                                                                | ne                           | desetinné číslo 0 až 1                                           | `1.0`     | Losuje se jednou na zabití                                                                                                                                                                                                                                                  |
| `adds[].killerHolds`                                                                                           | ne                           | seznam id předmětů nebo `#` jmen ze slovníku rud                 | žádný     | Hlavní ruka zabijáka drží jeden z těchto předmětů                                                                                                                                                                                                                           |
| `adds[].damageTypes`                                                                                           | ne                           | seznam názvů zdrojů poškození                                    | žádný     | Poškození, které mob zabilo, je jedno z těchto. Poškození ohňostrojem je `fireworks`, okamžité poškození a okamžité zdraví na nemrtvých `magic`                                                                                                                             |
| `adds[].requireAll`                                                                                            | ne                           | logická hodnota                                                  | `false`   | Při `false` stačí buď `killerHolds`, nebo `damageTypes`; při `true` jsou potřeba obě. Když není zadán ani jeden, přidání platí vždy                                                                                                                                         |
| `adds[].unlessDropped`                                                                                         | ne                           | seznam id předmětů (`id:meta`; bez meta sedí jakákoli meta)      | žádný     | Přidání se přeskočí, když dropy, včetně dřívějších přidání, už některý z nich obsahují                                                                                                                                                                                      |
| `adds[].ifDropped`                                                                                             | ne                           | seznam id předmětů (`id:meta`; bez meta sedí jakákoli meta)      | žádný     | Přidání platí jen tehdy, když dropy, včetně dřívějších přidání, drží aspoň jeden z nich                                                                                                                                                                                     |
| `adds[].experience`                                                                                            | ne                           | číslo, nebo `low-high`                                           | žádný     | Zkušenostní kuličky vyvolané u moba, když přidání platí, losované rovnoměrně v rozsahu. Bez `item` přidání dá jen zkušenost. `chance`, podmínky zabití a `runs` platí jako u předmětu. `count` a `looting` mění jen předmět                                                 |
| `when`                                                                                                         | ne                           | objekt                                                           | žádný     | Posuzuje moba tam, kde stojí: klíče světa jako u `where`, plus `script`, který vidí moba jako `entity`. Klíče, které potřebují hráče, jako `advancement` nebo postavení, se u moba nekontrolují. Moba, který neprojde, soubor přeskočí                                      |
| `ranks`                                                                                                        | ne                           | seznam názvů hodností                                            | libovolná | Soubor platí jen pro moba z jedné z těchto [hodností](05-creatures-and-hazards-1.md#hodnosti-mobů). Pokud chybí, platí pro každého moba, s hodností nebo bez ní                                                                                                             |
| `where`                                                                                                        | ne                           | objekt                                                           | žádný     | `dimensions`, `environments`, `seasons`, `biomes` a `structures`, kontrolované u moba. Pokud chybí, platí všude. Povoleno také v přidání                                                                                                                                    |
| `adds[].killerWears`                                                                                           | ne                           | seznam id předmětů nebo jmen slovníku rud s `#`                  | žádný     | Zabiják, hráč, má jeden z těchto předmětů v slotu brnění nebo v slotu Baubles. Přidává se k `killerHolds`: musí platit obojí                                                                                                                                                |
| `adds[].advancement`                                                                                           | ne                           | `namespace:path`                                                 | žádný     | Přidání platí jen tehdy, když moba zabil hráč a má tento postup                                                                                                                                                                                                             |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne                           | jako u zámku receptu                                             | žádný     | Postavení, které hráč, jenž zabil, potřebuje, kontrolované stejně jako zámek receptu. Zabití čímkoli jiným než hráčem takovou podmínku nikdy nesplní                                                                                                                        |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | ne                           | desetinné číslo                                                  | žádný     | Atribut Luck zabíjejícího hráče musí být nejméně, nebo nejvýš, tato hodnota. Zabití čímkoli jiným než hráčem takovou podmínku nikdy nesplní                                                                                                                                 |
| `adds[].runs`                                                                                                  | ne                           | id funkce                                                        | žádný     | Funkce, která se spustí pokaždé, když přidání platí, jako hráč, který zabil, nebo u moba, pokud ho nezabil hráč                                                                                                                                                             |
| `script`, `scriptFile`, `args`, `include`                                                                      | ne                           | jako obvykle                                                     | žádný     | Skript pro celý soubor, spuštěný po odebrání a přidání: [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici)                                                                                                                                        |
| `adds[].script`                                                                                                | ne                           | text                                                             | žádný     | Vložený text skriptu místo `adds[].scriptFile`, nikdy obojí. Vidí `entity`, moba, a vedle něj `drops`. Vrátí-li `"cancel"`, vymaže dropy moba                                                                                                                               |
| `adds[].scriptFile`                                                                                            | ne                           | `scripts/<name>.js`                                              | žádný     | Soubor skriptu spuštěný stejně jako `adds[].script`, místo něj                                                                                                                                                                                                              |
| `adds[].args`                                                                                                  | ne                           | objekt                                                           | žádný     | Hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                                                                   |
| `adds[].include`                                                                                               | ne                           | `scripts/<name>.js` nebo seznam těchto                           | žádný     | Soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                                                      |
| `adds[].looting`                                                                                               | ne                           | int                                                              | `0`       | Dodatečné předměty přidané za každou úroveň Looting na zbrani zabijáka                                                                                                                                                                                                      |
| `adds[].playerOnly`                                                                                            | ne                           | boolean                                                          | `false`   | `true`: přidání platí jen tehdy, když moba zabil hráč, takže zabití příkazem `/kill`, ohněm nebo jiným mobem nepřidá nic                                                                                                                                                    |

- Výstroj padá jen tehdy, když mob zabil hráč, nebo když je šance na drop slotu nad 1, takže balíček, který kostlivci odebere meč, ho uvidí zmizet až za těchto podmínek.
- Odebírání běží první, pak přidání v pořadí, po vlastních dropech mobu a po dropech podle hodnosti.
- Soubor může mít také vlastní `script` nebo `scriptFile`, který běží po odebírání a přidáních. Skript tam, který vrátí `"cancel"`, vymaže všechny dropy toho moba. Celá smlouva skriptu je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).
- `mobDrops` v configu tuto složku vypne. Dropy jsou serverová data, takže stačí samotný server.

## Kořist hráčů

*výroba, kořist a obchod*

`<namespace>/player_loot/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

Vanilla 1.12 nedává hráčům žádnou tabulku kořisti: po smrti dropne jen inventář a neexistuje název tabulky, který by balíček mohl přepsat. RDPL ji přidává a losuje se, když hráč zemře:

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
| `requires`            | ne            | seznam řetězců                         | žádný   | ID modů, jmenné prostory balíčku nebo volby `config:`, které musí být přítomny, jako u každé definice                                                            |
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

`add` dropne předměty z tabulky vedle inventáře, což se hodí na odměny za zabití. `replace` inventář zahodí a dropne jen to, co tabulka vylosuje. Položka `replace` nikdy nezahodí [vázaný k duši](#předměty-vázané-k-duši) předmět.

Při `rollOnKeepInventory` nastaveném na `false` se při smrtech pod `keepInventory` (a při smrtech ve spectatoru, které inventář vždy zachovají) nelosuje nic. Nastavení na `true` způsobí, že smrt zůstane na světech s ponechaným inventářem nákladná.

Více souborů se sčítá, každý se vyhodnocuje sám za sebe. Pokud je kterákoli platná položka `replace`, inventář se před losováním jednou vyprázdní, takže položka `add` vedle ní se přesto uplatní.

Tabulka je obyčejná tabulka kořisti vyhledávaná podle názvu: může ležet v balíčku v `loot_tables/entities/player.json`, být jakoukoli tabulkou vanilly či módu a lze se na ni dostat přes `loot_injections`. Kontext kořisti: umírající hráč je okradená entita, zabiják (je-li nějaký) je zabíjející hráč a zdroj poškození je nastaven; `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` a `quality` se chovají normálně.

Jedna funkce kořisti je vlastní funkcí RDPL a lze ji použít v jakékoli tabulce s okradenou entitou: `rdpl:killed_name` pojmenuje odhozený předmět po oběti. `format` určuje zobrazený název (`%s` je oběť, ve výchozím stavu jen její jméno) a `tag` místo toho zapíše prosté jméno do řetězcového klíče NBT pro předměty, které si ho čtou samy.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "Lebka (%s)" } ] }
```

Dvě podmínky kořisti jsou vlastní podmínky RDPL, použitelné v kterémkoli poolu nebo položce libovolné tabulky:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Soubory `loot_injections`, `block_drops`, `mob_drops` a `player_loot` také berou objekt `where` se stejnými klíči, takže vložený pool nebo pravidlo platí jen na tom místě; bez `where` platí všude, jako dřív.

| Podmínka        | Klíče                                                                                                                  | Co to dělá                                                                                                                                                                                                                                     |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Platí, když hráč z kontextu kořisti splňuje postavení, kontrolované jako u zámku receptu: vrah, pokud hráč zabil entitu, která kořist nese, jinak hráč, pro kterého se tabulka losuje, například ten, kdo otevírá truhlu. Bez hráče to neplatí |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Platí, když se místo z kontextu kořisti nachází v každém uvedeném klíči. Místem je entita, ze které kořist padá, jinak hráč; pokud nejsou ani jedno, klíč vyžadující pozici selže, a `dimensions` a `seasons` se přesto kontrolují             |

Záznam se skriptem běží po své tabulce, pokud nějakou má, a skript, který vrátí `"cancel"`, vymaže dropy té smrti, stejně jako u dropu moba. Celá smlouva skriptu je v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

**Módy s hroby.** Vylosované předměty se přidají k obyčejným dropům ze smrti dřív, než je přečte jakýkoli mód s hroby, takže skončí v hrobě spolu se vším ostatním (`replace` vloží do hrobu obsah tabulky místo inventáře). Platí pro Gravestone, GraveStone Mod, Corail Tombstone a cokoli jiného, co pracuje ze seznamu dropů ze smrti. Není potřeba žádné nastavení.

`dropLoose` obchází seznam dropů úplně: předměty se umístí přímo do světa, takže je módy s hroby nikdy nevidí, takže inventář jde do hrobu a předměty z tabulky leží na zemi pro zabijáka. Použij to pro kořist, která patří zabijákovi, a ne do hrobu oběti. Bez módu s hroby to mění málo. Pozor: předměty existují dřív, než by cokoli dále po proudu mohlo dropy zrušit, takže položky, které nesmí přežít zrušenou smrt, by ho měly mít vypnuté.

Nastavením `playerLoot` v kategorii `data` konfigurace na `false` složku úplně vypneš.

## Předměty vázané k duši

*craft, kořist a obchod*

`<namespace>/soulbound/*.json`

Název souboru si zvol libovolný, čte se jen složka a více souborů se skládá. Každý soubor udělá jednu značku: podle enchantu, seznamu předmětů nebo logické hodnoty v tagu samotného stacku, takže každý soubor musí mít právě jeden z klíčů `enchantment`, `items` a `nbt`. Soubor bez nich nebo s více z nich se zapíše do logu a přeskočí.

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
| `requires`                                                                  | ne           | seznam řetězců               | žádný                                             | ID modů, jmenné prostory balíčku nebo volby `config:`, které musí být přítomny, jako u každé definice                                                                                                                                               |
| `enchantment`                                                               | jeden ze tří | id enchantu                  |                                                   | Libovolný registrovaný enchant: z packu, vanilla nebo z modu jiného autora. Stack s úrovní 1 a výš se označí. Neznámé id se jednou zapíše do logu a soubor se při použití přeskočí                                                                  |
| `items`                                                                     | jeden ze tří | seznam id předmětů           |                                                   | Označí se bez ohledu na tagy. Na 1.12.2 fungují za id `:meta` a `:*`, jako u `tooltips`                                                                                                                                                             |
| `nbt`                                                                       | jeden ze tří | název tagu                   |                                                   | Označí se, když kořenový tag stacku drží tuto logickou hodnotu jako true                                                                                                                                                                            |
| `loseChance`                                                                | ne           | 0 až 1                       | `0`                                               | Šance při každé smrti, že značka zmizí: jedna úroveň u `enchantment` (poslední úroveň enchant odstraní), příznak u `nbt`. Značky `items` se ztratit nedají, takže klíč se tam ignoruje s řádkem v logu. 0 nikdy, 1 vždy, mezi tím se nezaokrouhluje |
| `rollOnKeepInventory`                                                       | ne           | boolean                      | `false`                                           | Zda se šance losuje i při smrti, která inventář zachovala (pravidlo keepInventory nebo divák). `true`: losuje se. `false`: nelosuje se. Stejný název a výchozí hodnota jako u `player_loot`                                                         |
| `graves`                                                                    | ne           | `player` nebo `grave`        | `player`                                          | `player`: předmět se nikdy nedostane do seznamu dropů, takže ho žádný mod hrobů nevidí. `grave`: jde spolu s dropy; mod hrobů, který ho vezme nebo odstraní, si ho ponechá, jinak se vrátí hráči                                                    |
| `loseFirst`                                                                 | ne           | boolean                      | `false`                                           | `false`: předmět se vrátí při této smrti a přijde bez značky. `true`: nejdřív přijde losování a předmět, který ztratil celou značku, dropne jako každý jiný                                                                                         |
| `keepVanishing`                                                             | ne           | boolean                      | `false`                                           | `false`: předmět s Kletbou zmizení se pořád ztratí, jako ve vanille. `true`: vyhrává značka                                                                                                                                                         |
| `tooltip`                                                                   | ne           | klíč jazyka nebo prostý text | `rdpl.tooltip.soulbound` (čte se „Vázáno k duši“) | Zobrazený řádek. Prázdný řetězec nezobrazí nic. Klíč jazyka, pokud ho načtený jazykový soubor má, jinak prostý text, jako u `tooltips`                                                                                                              |
| `advancement`                                                               | ne           | `namespace:path`             | žádný                                             | Postup, který umírající hráč potřebuje, aby tato značka něco zachovala. Bez něj se značka na tohoto hráče neuplatní                                                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | ne           | jako u zámku receptu         | žádný                                             | Postavení, které umírající hráč potřebuje, aby tato značka něco zachovala, kontrolované jako u zámku receptu. `tag` bere jeden název nebo seznam. Značka, která se na hráče neuplatní, na té smrti nic neoznačí                                     |
| `baubles`                                                                   | ne           | logická hodnota              | `false`                                           | `true`: označený předmět nošený ve slotu Baubles se také zachová a při oživení se vrátí do stejného slotu, pokud je volný. Vyžaduje Baubles; bez něj klíč nedělá nic                                                                                |

Více značek na jednom stacku: označen je, když sedí kterýkoli záznam. `graves` je `player`, pokud tak říká kterýkoli odpovídající záznam. Každý odpovídající záznam `enchantment` nebo `nbt` losuje vlastní šanci. Pro každý různý neprázdný `tooltip` odpovídajících záznamů se zobrazí jeden řádek.

**Při smrti.** Při `graves` nastaveném na `player` (výchozí) se označený předmět vytáhne z inventáře na začátku smrti, dřív než na něj sáhne jakýkoli mod hrobů nebo seznam dropů, a při oživení se vrátí hráči. Pokud smrt zruší jiný mod, jako efekt podobný totemu, předměty se vrátí do inventáře.

**Ztráta značky.** Při `loseFirst` nastaveném na `false` ztracená značka pořád zachová předmět pro tuto smrt a předmět se vrátí už bez značky. Při `loseFirst` nastaveném na `true` přijde losování jako první a předmět, který ztratí celou značku, dropne jako každý jiný.

**Hroby.** Při `graves` nastaveném na `grave` se označené předměty přidají k dropům spolu se vším ostatním. Předměty, které si mod hrobů vezme, u něj zůstanou, zbytek se hráči vrátí při oživení.

**keepInventory a divák.** Vanilla zachová vše při smrti s keepInventory i při smrti diváka, takže se nic nepřesouvá. Značka se při takové smrti losuje jen tehdy, když je `rollOnKeepInventory` true.

**Nahrazení.** Položka `replace` v [Kořist hráčů](#kořist-hráčů) nikdy nezahodí předmět vázaný k duši.

**Kletba zmizení.** Vanilla zničí prokletý předmět při smrti hráče, ještě než vznikne jakýkoli drop. Předmět s touto kletbou proto při `keepVanishing` true vždy jde režimem hráče, ať je v `graves` cokoli. Při `keepVanishing` false zmizí jako ve vanille.

**Podmínky.** Značka s `advancement` nebo klíčem postavení se kontroluje vůči umírajícímu hráči v každém kroku smrti. Popisek kontroluje hráče, který předmět drží, a kontroluje postup a řádky scoreboardu tak, jak je zná klient. Značky scoreboardu se klientovi neposílají, takže značka omezená přes `tag` tam neukáže řádek popisku, i když server předmět stále drží.

**Na co to nedosáhne.** Předměty mimo vanilla inventář se zasáhnou jen ve slotech Baubles, a to jen značkou s `baubles` nastaveným na `true`.

**Konfig.** Nastav `soulbound` v kategorii konfigu `data` na `false`, aby se složka vypnula: nečte se žádný soubor, nic se neuchová a tooltip se nezobrazí. Tooltip je vypnutý i při `vanillaClients` nastaveném na `true` a potřebuje mod na klientovi. Značení funguje na samotném serveru s vanilla klienty.

## Pestrost jídla

*výroba, kořist a obchod*

`<namespace>/diets/*.json`

Název souboru si zvolíš sám, čte se jen složka a platí jen jeden soubor: když jich je víc, použije se první načtený a ostatní se zapíšou do logu a ignorují.

Běžně jídlo sytí stejně, ať ho jíš kolikrát chceš. Soubor tady způsobí, že jídlo, které je už mezi nedávnými jídly hráče, sytí méně, a pestrý jídelníček sytí více. Bez souboru se nic nemění a nic se nesleduje.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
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
| `groups`      | ne      | seznam textů                           | žádné   | ID předmětů nebo názvy `#ore`; jídlo odpovídající položce se počítá jako ta položka, takže jeden název rudy je jedno jídlo; platí první shoda                                                                                                                                                                                                                                                                     |
| `exempt`      | ne      | seznam textů                           | žádné   | ID předmětů nebo názvy `#ore`; jídlo odpovídající položce se nechá být: nepamatuje se, nepočítá se a jeho přínos se nikdy nemění. Má přednost před `groups`                                                                                                                                                                                                                                                       |
| `effects`     | ne      | seznam objektů                         | žádné   | Uvnitř objektu `variety`: efekty lektvarů udělené po každém jídle, dokud je tento stupeň nejvyšší, jakého hráč dosáhl. Každý má `potion`, `duration` v tikech (výchozí `1200`), `amplifier`, `ambient` a `showParticles` (výchozí `false`)                                                                                                                                                                        |
| `runs`        | ne      | ID funkce                              | žádné   | Uvnitř objektu `variety`: funkce spuštěná jako hráč při jídle, které ho zvedne do tohoto stupně zespodu, jednou za každé překročení                                                                                                                                                                                                                                                                               |
| `script`      | ne      | text                                   | žádné   | Uvnitř objektu `variety`: vložený text skriptu, spuštěný s `runs` při tomtéž jídle, jednou za přechod. Nikdy se `scriptFile` ve stejném stupni                                                                                                                                                                                                                                                                    |
| `scriptFile`  | ne      | `scripts/<name>.js`                    | žádné   | Uvnitř objektu `variety`: soubor skriptu spuštěný stejně jako `script`                                                                                                                                                                                                                                                                                                                                            |
| `args`        | ne      | objekt                                 | žádné   | Uvnitř objektu `variety`: hodnoty, které skript čte jako `args`. Hodnota, která není objekt, se zaloguje a ignoruje                                                                                                                                                                                                                                                                                               |
| `include`     | ne      | `scripts/<name>.js` nebo seznam těchto | žádné   | Uvnitř objektu `variety`: soubory skriptů, které běží jako první, ve stejném rozsahu jako skript                                                                                                                                                                                                                                                                                                                  |
| `keepOnDeath` | ne      | objekt                                 | žádné   | Po respawnu po smrti dostane nový hráč hlad a sytost starého hráče, každé omezené rozsahem `hunger` a `saturation`, tedy dvojicí `[min, max]` v mezích 0 až 20, která má výchozí hodnotu `[0, 20]`. Bez tohoto klíče zůstává vanilkové vynulování. Soubor, který obsahuje jen tento klíč, není soubor stravy: nenastaví stravu a nepočítá se jako ten jeden soubor stravy. Platí první soubor, který klíč nastaví |
| `tooltip`     | ne      | true nebo false                        | `false` | `true`: každé jídlo ukáže v popisku navíc jeden řádek: zda ho hráč kdy snědl, nikdy nesnědl, nebo se nepočítá. `false`: popisky jídel zůstanou, jak jsou. Potřebuje balíček i na klientovi                                                                                                                                                                                                                        |
| `messages`    | ne      | objekt                                 | —       | Řádek na akčním panelu po jídle: `repeat` při násobiteli opakování pod 1, `variety` nad 1; text, klíč jazyka nebo `""`; výchozí `rdpl.diet.*`                                                                                                                                                                                                                                                                     |
| `requires`    | ne      | seznam řetězců                         | žádný   | ID modů, jmenné prostory balíčků nebo volby `config:`, které musí být přítomné, jako u každé definice                                                                                                                                                                                                                                                                                                             |

Chybná hodnota zapíše jednu chybu s názvem souboru a celý soubor se přeskočí. Neexistující lektvar se při udělení efektu přeskočí. `runs` se spustí znovu, pokud jídla vypadnou z paměti, hráč klesne pod stupeň a znovu ho dosáhne. Položka `exempt`, které nic neodpovídá, zapíše jedno varování s názvem souboru a položky a přeskočí se jen ona; zbytek souboru se načte.

Všude, kde se čte podmínka týmu nebo skóre, například v `when` karty, v bráně nebo v odměně za získaná srdce, funguje vedle ní i `dietAtLeast` (int ≥ 1): platí, dokud zapamatovaná jídla hráče obsahují alespoň tolik různých jídel, po použití `groups`. Přidej `"dietCount": "lifetime"` vedle něj, aby počítal každé různé jídlo, které hráč kdy snědl, místo jen zapamatovaných jídel; `"dietCount": "memory"` je výchozí a původní chování. Bez souboru Pestrost jídla není nikdy splněna a log zapíše jednu chybu.

Když hráč dojí, hlad a sytost, které jídlo skutečně doplnilo (po vanilkovém stropu), se vynásobí jedním číslem: položkou `repeat` podle toho, kolikrát už jídlo mezi zapamatovanými jídly je (žádné je 1. položka), krát stupeň `variety` s největším dosaženým `distinct`, ať stojí v souboru kdekoli. `distinct` počítá různá jídla mezi zapamatovanými včetně právě snězeného, po oříznutí seznamu na `memory`. Přírůstek hladu se zaokrouhlí na celé půlikony hladu a nová úroveň hladu zůstane mezi 0 a 20; sytost se škáluje stejně a nikdy nevystoupí nad novou úroveň hladu. U příkladu výše druhé jablko v řadě doplní polovinu a čtvrté různé jídlo v paměti 1,25krát tolik.

Počítá se každé jídlo, vanilkové, z modu i z balíčku, včetně toho nastaveného přes `overrides`. Jídlo, které dává 1 nebo více bodů hladu, se vždy pamatuje, i když je hráč už plný a nic se nedoplní, takže zlaté jablko snědené při plném hladu se počítá. Jídlo, které nedává žádné body hladu, se počítá jen tehdy, když jídlo zvedne hlad nebo sytost; lektvary a mléko se nikdy nepočítají. Dort se počítá také, po jednom kousku na jídlo, jako jídlo `minecraft:cake`, a stejně tak blok dortu z modu, který rozšiřuje vanilkový; na něj se vztahují `groups` a `exempt` podle jeho předmětu. Předmět, který není jídlo, dort ani jídlo vytvořené přepsáním, se nikdy nepočítá, ať obnovuje cokoli. Řádek `tooltip` se řídí stejným pravidlem, takže se zobrazí u dortu a u jídel vytvořených přepsáním a nikde jinde. Jídla se ukládají u každého hráče a přežijí smrt i restart.

Vedle zapamatovaných jídel má každý hráč ještě seznam za celý život: každé různé jídlo, které hráč kdy snědl, s aplikovanými `groups` a `exempt`, nikdy neořezaný podle `memory`. Přežije smrt i restart. Hráč, jehož uložená data jsou starší než tento seznam, ho dostane jednou naplněný ze zapamatovaných jídel. Seznam se čte jen tam, kde balíček žádá `dietCount` `lifetime`: v odměně nebo ztrátě srdcí a v libovolném `dietAtLeast`; `repeat` a `variety` vždy používají zapamatovaná jídla.

Jídlo s variantami, například zlaté jablko, se počítá po variantách jako samostatné jídlo.

## Vesničané a obchody

*výroba, kořist a obchod*

`<namespace>/villagers/*.json`

Cesta k souboru je registrační název povolání, takže `mypack/villagers/jeweller.json` zaregistruje `mypack:jeweller`, které pak obchod pojmenuje v `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Klíč            | Povinný | Hodnota         | Výchozí                 | Co dělá                                                           |
| --------------- | ------- | --------------- | ----------------------- | ----------------------------------------------------------------- |
| `careers`       | ano     | seznam názvů    | žádný                   | Kariéry, které toto povolání nabízí. Povolání bez nich se odmítne |
| `texture`       | ne      | cesta k textuře | vanilla vesničan        | Jak vesničan vypadá                                               |
| `zombieTexture` | ne      | cesta k textuře | vanilla zombie vesničan | Jak vypadá po zombifikaci                                         |

### Obchody

*vesničané a obchody*

`<namespace>/trades/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Klíč           | Povinný | Hodnota        | Výchozí | Co dělá                                |
| -------------- | ------- | -------------- | ------- | -------------------------------------- |
| `profession`   | ano     | název povolání |         | Čí je tento obchod                     |
| `career`       | ano     | název kariéry  |         | Která kariéra v něm                    |
| `level`        | ne      | celé číslo     | `1`     | V jakém stupni obchodu se objeví       |
| `maxUses`      | ne      | celé číslo     | `12`    | Kolikrát jej lze použít, než se zamkne |
| `buy`          | ano     | stack          |         | Co vesničan žádá                       |
| `buySecondary` | ne      | stack          | žádný   | Druhý předmět žádaný spolu s `buy`     |
| `sell`         | ano     | stack          |         | Co vesničan dává výměnou               |

Zásobník je `item` s `min` (`1`) a `max` (`min`), takže pevná cena je prostě `min`. Přidejte `nbt`, pokud chcete žádat nebo vydávat označený zásobník:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Klíč   | Povinné | Hodnota            | Výchozí | Co to dělá                                                                                                                   |
| ------ | ------- | ------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `item` | ano     | název předmětu     |         | Předmět jako `mod:item` nebo `mod:item:meta`                                                                                 |
| `min`  | ne      | int                | `1`     | Počet, nebo nejnižší počet                                                                                                   |
| `max`  | ne      | int                | `min`   | Nejvyšší počet                                                                                                               |
| `nbt`  | ne      | text NBT (`{...}`) | žádný   | Značka zásobníku. Stejný text může místo toho následovat název předmětu, jako `minecraft:potion{Potion:"minecraft:healing"}` |

Všude, kde se název čte jako zásobník, `{...}` za ním nastavuje značku zásobníku. Brána, palivo nebo jiná kontrola, která porovnává zásobníky, přijme jakýkoli zásobník s alespoň těmito značkami, takže prostý zásobník předmětu se nepočítá. Název v zásobníku, který už neexistuje, se hledá i v přejmenováních registru.

Pole `clear` vedle `trades` odstraní obchody, které kariéra už má. Soubor může obsahovat `clear` i bez `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Klíč                 | Povinný | Hodnota            | Výchozí | Co dělá                                                                                                                 |
| -------------------- | ------- | ------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------- |
| `clear`              | ne      | pole               | žádné   | Kariéry, které se mají vyprázdnit, každá jako objekt                                                                    |
| `clear[].profession` | ano     | název povolání     |         | Čí obchody odstranit                                                                                                    |
| `clear[].career`     | ne      | název kariéry      | vše     | Která kariéra v něm; když se vynechá, všechny kariéry povolání                                                          |
| `clear[].level`      | ne      | `1` až `5`         | vše     | Který stupeň obchodů vyprázdnit; když se vynechá, všechny stupně                                                        |
| `clear[].requires`   | ne      | seznam modů        | žádný   | Položka platí jen tehdy, když jsou tyto mody načtené, jako `requires` jinde                                             |
| `clear[].sells`      | ne      | selektory předmětů | žádný   | Odstraní jen obchody, jejichž výsledný předmět odpovídá; ostatní obchody kariéry zůstanou                               |
| `clear[].buys`       | ne      | selektory předmětů | žádný   | Odstraní jen obchody, v nichž cenový předmět odpovídá v kterémkoli ze dvou slotů ceny; ostatní obchody kariéry zůstanou |

`sells` a `buys` berou jméno nebo seznam jmen: `mod:item`, `mod:item:meta`, `mod:*` pro celý mod, `#oredictname` a `@tab:Label`. Když jsou uvedeny obě, obchod musí odpovídat oběma, aby zmizel. Vyprázdnění s `sells` nebo `buys` odstraní odpovídající obchody ze seznamů, které kariéra už má, v rámci `level` a `career`, které uvedeš, a zbytek nechá. Výběr, který neodpovídá žádnému předmětu, zaloguje jeden řádek s názvem souboru a výběrem a tato položka neodstraní nic.

Vyprázdnění odstraní obchody, které kariéře dal základ hry a ostatní mody, až když každý mod přidá své vlastní, a dřív, než se přidá kterýkoli obchod z tvého balíčku. Obchody, které mod přidá později, při startu serveru, se nevyprázdní. Vesničané, kteří už obchody mají, si je ponechají. Vyprázdnění stupně 1 bez něčeho přidaného nechá vesničana, který nemůže obchodovat. Obchody balíčku nyní přicházejí až za obchody ostatních modů na stejném stupni.

Obchod může záviset i na hráči, který otevře okno. Hráč, který podmínku nesplní, obchod nevidí, ostatních hráčů se to netýká. Platit musí všechny podmínky najednou a kontrolují se při každém otevření okna.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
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

| Klíč                                   | Povinné | Hodnota                      | Výchozí | Co dělá                                                                                                                                                                                                                                     |
| -------------------------------------- | ------- | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | ne      | `namespace:path`             | žádný   | Obchod vidí jen hráč, který získal tento pokrok                                                                                                                                                                                             |
| `team`                                 | ne      | název týmu                   | žádný   | Obchod vidí jen člen tohoto týmu na scoreboardu                                                                                                                                                                                             |
| `objective`, `scoreAtLeast`            | ne      | text, celé číslo             | žádný   | Obchod vidí jen hráč, jehož skóre v daném objectivu je alespoň tato hodnota. Potřeba jsou obě a hráč bez skóre neprojde                                                                                                                     |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | ne      | jako u zámku receptu         | žádný   | `team` bere také seznam. `notTeam` skryje obchod před členem těchto týmů, `anyTeam` (`true`) vyžaduje, aby hráč byl v nějakém týmu, `tag` vyžaduje všechny uvedené značky scoreboardu a `scoreOf` nastavené na `team` čte řádek týmu hráče  |
| `dimensions`                           | ne      | seznam ID nebo názvů dimenzí | žádný   | Nabídne se jen tehdy, když vesničan stojí v jedné z těchto dimenzí, podle ID nebo názvu, například `-1` nebo `the_nether`                                                                                                                   |
| `environments`                         | ne      | seznam názvů prostředí       | žádný   | Nabídne se jen tehdy, když je na pozici vesničana aktivní jedno z těchto prostředí. Je to podmínka obchodu; seznam `trades` prostředí je samostatný způsob, jak vesničanovi dát jiné obchody                                                |
| `seasons`                              | ne      | seznam názvů ročních období  | žádný   | Nabídne se jen tehdy, když je dimenze vesničana v jednom z těchto ročních období                                                                                                                                                            |
| `priceScale`                           | ne      | objekt                       | žádný   | Vynásobí počet `buy` hodnotou `clamp(1 + score * perPoint, min, max)`, zaokrouhlí, minimálně 1 a maximálně velikost stacku. `objective` a `perPoint` jsou povinné, `min` je výchozí `0.0` a `max` `10.0`, a hráč bez skóre se počítá jako 0 |

`priceScale` mění jen `buy`, nikdy `buySecondary`. Hra rozliší podmíněný obchod od ostatních obchodů vesničana podle jeho povolání a předmětů (`buy`, `buySecondary` a `sell`, s jejich metadaty), takže mu dejte předměty, které žádný jiný obchod tohoto povolání nepoužívá. Dva obchody z balíčku se stejnými předměty: pozdější se přeskočí a zapíše do logu. Totéž platí pro podmíněné obchody uvnitř `trades` prostředí, které se porovnávají jen v rámci tohoto prostředí, takže dvě prostředí mohou mít každé obchod se stejnými předměty. Vesničané, jejichž obchody už byly vygenerovány, si je ponechají.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-2.md) · [Další →](05-creatures-and-hazards-1.md)
