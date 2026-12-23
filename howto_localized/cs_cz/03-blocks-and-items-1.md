[Obsah](../../HOWTO.md#čeština) · [← Předchozí](02-how-packs-work.md) · [Další →](03-blocks-and-items-2.md)

# Bloky a předměty

## Bloky

*bloky a předměty*

`<namespace>/blocks/*.json`

Cesta souboru je registrační název bloku, takže `mypack/blocks/ruby_ore.json` registruje `mypack:ruby_ore`. Klíče uvnitř `variants` pojmenovávají hodnoty metadat toho jednoho bloku; nejsou to samostatné bloky.

Každý klíč, ukázaný najednou. Skutečný soubor obsahuje jen ty, které potřebuje. Klíč označený pro jeden typ čte jen tento typ.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Typy

*bloky*

| Typ          | Co dostaneš                                                                                                                                                                                                                                  |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Prostý blok. Používá se, když `type` chybí                                                                                                                                                                                                   |
| `ore`        | Dropne něco jiného než sebe, s fortunou a silk touch                                                                                                                                                                                         |
| `falling`    | Padá jako písek nebo štěrk                                                                                                                                                                                                                   |
| `slab`       | Spodní, horní a dvojitý, a dva se spojí v ruce                                                                                                                                                                                               |
| `stairs`     | Rohy a svahy se vyřeší za tebe                                                                                                                                                                                                               |
| `fence`      | Napojuje se na sousedy i na ploty z jiných módů                                                                                                                                                                                              |
| `pane`       | Napojuje se jako skleněné tabule                                                                                                                                                                                                             |
| `wall`       | Napojuje se jako zídky z dlažebních kamenů, s tvarem sloupku                                                                                                                                                                                 |
| `door`       | Dva bloky vysoké, otevírá se rukou a reaguje na redstone. Používá jednu variantu, protože zbytek metadat nese panty, směr a to, zda je otevřené                                                                                              |
| `trapdoor`   | Výklopná klapka na horní nebo spodní straně bloku, otevíraná rukou nebo redstonem. Jedna varianta, metadata nesou směr, polovinu a to, zda je otevřená                                                                                       |
| `fence_gate` | Branka v řadě plotu, otevíraná rukou nebo redstonem a snížená tam, kde se setká se zdí. Jedna varianta                                                                                                                                       |
| `banner`     | Praporec na tyči nebo na zdi, šestnáct stojících natočení, nesoucí tvůj vlastní vzor. Registruje druhý blok jménem `<name>_wall` pro ten zavěšený                                                                                            |
| `ladder`     | Dá se po něm šplhat, klade se na zeď                                                                                                                                                                                                         |
| `torch`      | Pokládání na zeď i na zem, s částicí                                                                                                                                                                                                         |
| `portway`    | Zapíše se do vlastního seznamu zastávek každého hráče, který ho použije, a otevře nabídku cesty na kteroukoli z nich, i do jiné dimenze. Jeho blokový objekt uchovává jen jméno                                                              |
| `bell`       | Zvon jako ten, který mají vesnice od verze 1.14: zvoní při použití na boku, redstonem nebo když do něj narazí projektil, houpe se ve svém rámu a způsobí, že nájezdníci poblíž zazáří. Jedna varianta, metadata nesou směr a způsob zavěšení |
| `log`        | Otáčí se ke straně, ke které ho pokládáš, a ve slovníku rud je registrován jako `logWood`, takže kácení stromů a Blast Plaster s ním zacházejí jako s kmenem                                                                                 |
| `pillar`     | Otáčí se ke straně, ke které ho pokládáš, stejně jako `log`, ale ve slovníku rud se neregistruje, takže ho kácení stromů a Blast Plaster nechají na pokoji                                                                                   |
| `carpet`     | Tenká vrstva vysoká jednu šestnáctinu bloku jako vanilkový koberec. Nejde ho položit nad vzduch a rozbije se i vypadne, když zmizí blok pod ním                                                                                              |
| `leaves`     | Opadává, stříhá se, barví a dropuje sazenici, a ve slovníku rud je registrován jako `treeLeaves`                                                                                                                                             |
| `sapling`    | Vyroste ve strom nebo v jednu z tvých struktur                                                                                                                                                                                               |
| `crop`       | Roste přes stadia, dropne semínko a produkt; s `tall` několik bloků vysoká                                                                                                                                                                   |
| `flower`     | Jednobloková rostlina stojící na půdě; s `tall` několik bloků vysoká, pokládá se celá                                                                                                                                                        |
| `cane`       | Roste nahoru ve sloupci, jako rákos nebo kaktus                                                                                                                                                                                              |
| `vine`       | Šplhá a visí po stranách bloků                                                                                                                                                                                                               |
| `portal`     | Pošle cokoli, co do něj vstoupí, do jiné dimenze                                                                                                                                                                                             |
| `container`  | Drží inventář, který hráč může otevřít, libovolné velikosti, a při prvním otevření se může sám naplnit z tabulky kořisti. Vykresluje se jako běžný blok nebo jako truhla, podle toho, co balíček požaduje                                    |

### Klíče souboru

*bloky*

| Klíč                         | Povinné                                | Hodnota                                                   | Výchozí                                                                                           | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | -------------------------------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | ano, pokud `compressable` neuvádí `of` | objekt názvu varianty na variantu                         |                                                                                                   | Jeden záznam na hodnotu metadat. Klíč pojmenovává tuto hodnotu v blockstatu, v cestě modelu a v jazykovém klíči. Registrační název pochází z vlastní cesty souboru                                                                                                                                                                                                                                                                                   |
| `type`                       | ne                                     | jeden z typů výše                                         | `basic`                                                                                           | Jaký tvar blok nabere                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `material`                   | ne                                     | jeden z [materiálů bloků](11-reference.md#seznamy-hodnot) | `rock`; `banner`: `wood`                                                                          | Chování při těžbě, písty, oheň a tekutiny                                                                                                                                                                                                                                                                                                                                                                                                            |
| `soundType`                  | ne                                     | jeden z [typů zvuků](11-reference.md#seznamy-hodnot)      | `stone`; `wood` pro `log`, `plant` pro `leaves` a `crop`, u `stairs` a `wall` zvuk z `modelBlock` | Kroky, rozbíjení a pokládání                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `mapColor`                   | ne                                     | jedna z [barev map](11-reference.md#seznamy-hodnot)       | z materiálu                                                                                       | Jak vypadá na mapě                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `harvestTool`                | ne                                     | `pickaxe`, `axe`, `shovel`                                | `pickaxe`                                                                                         | Který nástroj ho sklidí                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `harvestToolLevel`           | ne                                     | celé číslo, 0 nebo více                                   | `0`                                                                                               | 0 dřevo, 1 kámen, 2 železo, 3 diamant, a vyšší u nástrojů vyššího materiálu `harvestLevel`                                                                                                                                                                                                                                                                                                                                                           |
| `silkHarvest`                | ne                                     | boolean                                                   | `true`                                                                                            | `true`: silk touch vrátí samotný blok. `false`: nevrátí                                                                                                                                                                                                                                                                                                                                                                                              |
| `opensWith`                  | ne                                     | id předmětu                                               | žádný                                                                                             | Udělá z bloku zamčenou schránku: jeho rozbití dropne samotný blok a kliknutí pravým tlačítkem s pojmenovaným předmětem jeden spotřebuje, přehraje zvuk rozbití bloku, vyplatí seznam `drops` varianty a blok odstraní. Jakékoli jiné kliknutí ukáže v action baru řádek `tile.<pack>:<block>.<variant>.locked` z jazykových souborů                                                                                                                  |
| `openSound`                  | ne                                     | název zvuku                                               | zvuk rozbití                                                                                      | Co zamčená schránka přehraje při otevření místo zvuku rozbití                                                                                                                                                                                                                                                                                                                                                                                        |
| `expDrop`                    | ne                                     | objekt s `min` a `max`                                    | žádný                                                                                             | Zkušenosti vypuštěné při rozbití bez silk touch                                                                                                                                                                                                                                                                                                                                                                                                      |
| `creativeTab`                | ne                                     | název karty                                               | žádný                                                                                             | Karta, na které se zobrazí                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `renderLayer`                | ne                                     | `solid`, `cutout`, `cutout_mipped`, `translucent`         | podle typu                                                                                        | Jak se vykresluje. Výchozí je `cutout_mipped` pro `pane` a pro `leaves`, `cutout` pro `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` a `bell`, `translucent` pro `portal`, jinak `solid` (nebo `cutout`, je-li `opaque` false). Platí i pro model, který dodáte sami; hodnota, kterou zadáte, má přednost                                                                                                                |
| `opaque`                     | ne                                     | boolean                                                   | `true`                                                                                            | `true`: úplně blokuje výhled a světlo. `false`: výhled a světlo jím procházejí; výchozí je `false` pro `sapling`, `flower`, `crop`, `cane` a `vine`                                                                                                                                                                                                                                                                                                  |
| `fullCube`                   | ne                                     | boolean                                                   | stejné jako `opaque`                                                                              | `true`: vyplňuje celý svůj prostor. `false`: nevyplňuje                                                                                                                                                                                                                                                                                                                                                                                              |
| `lightOpacity`               | ne                                     | 0 až 255                                                  | `255`, když je neprůhledný, jinak `0`                                                             | Kolik světla pohlcuje                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `slipperiness`               | ne                                     | desetinné číslo                                           | `0.6`                                                                                             | Led má `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `flammability`               | ne                                     | celé číslo                                                | `0`                                                                                               | Jak snadno ho oheň stráví                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fireSpread`                 | ne                                     | celé číslo                                                | `0`                                                                                               | Jak snadno se z něj oheň šíří                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `enchantPower`               | ne                                     | číslo, 0 až 15                                            | `0`                                                                                               | Kolik tento blok přidá síle zaklínacího stolu, když stojí v kruhu kolem stolu, jako to dělají knihovny. Knihovna má `1`; stůl počítá nejvýše 15 síly celkem                                                                                                                                                                                                                                                                                          |
| `explosionResistanceDivisor` | ne                                     | desetinné číslo                                           | `1.0`                                                                                             | Dělí `resistance` každé varianty proti výbuchům                                                                                                                                                                                                                                                                                                                                                                                                      |
| `modelBlock`                 | ne                                     | název bloku                                               | `minecraft:stone`                                                                                 | Blok, jehož model se půjčí, když tvůj žádný nemá                                                                                                                                                                                                                                                                                                                                                                                                     |
| `modelMeta`                  | ne                                     | celé číslo                                                | `0`                                                                                               | Která varianta onoho modelu                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `itemModel`                  | ne                                     | `state`, `item`                                           | `state`                                                                                           | `state` následuje blockstate, `item` hledá vlastní soubor                                                                                                                                                                                                                                                                                                                                                                                            |
| `tint`                       | ne                                     | `biome`, `none` nebo hexadecimální barva                  | žádný                                                                                             | K zobrazení potřebuje `tintindex` v modelu                                                                                                                                                                                                                                                                                                                                                                                                           |
| `plantTypes`                 | ne                                     | seznam [typů rostlin](11-reference.md#seznamy-hodnot)     | žádný                                                                                             | Co se na něm dá zasadit                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `behavesAs`                  | ne                                     | seznam z `till`, `path`, `bush`, `animals`                | žádný                                                                                             | Vanilla chování, která převezme                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `blocksSpawns`               | ne                                     | objekt s `radius`, `mobs`, `entities`                     | žádný                                                                                             | Přirozený spawn mobů v okruhu `radius` kolem tohoto bloku je zastaven. Viz [Štíty proti spawnu a počasí](#štíty-proti-spawnu-a-počasí)                                                                                                                                                                                                                                                                                                               |
| `blocksWeather`              | ne                                     | objekt s `radius`                                         | žádný                                                                                             | Déšť a sníh se zastaví ve sloupcích v okruhu `radius` kolem tohoto bloku. Viz [Štíty proti spawnu a počasí](#štíty-proti-spawnu-a-počasí)                                                                                                                                                                                                                                                                                                            |
| `bounds`                     | ne                                     | seznam šesti čísel, 0 až 1                                | celý blok                                                                                         | Obrys, na který míříš, jako `[x1, y1, z1, x2, y2, z2]`, a zároveň kolizní box, pokud `collision` nenastavuje vlastní                                                                                                                                                                                                                                                                                                                                 |
| `collision`                  | ne                                     | `false`, nebo seznam šesti čísel, 0 až 1                  | vlastní box bloku                                                                                 | Do čeho entity narážejí a na čem stojí, jako `[x1, y1, z1, x2, y2, z2]`. `false`: procházejí skrz. Neplatný box nebo hodnota se zaloguje a ignoruje                                                                                                                                                                                                                                                                                                  |
| `speedFactor`                | ne                                     | číslo, 0 nebo více                                        | `1`                                                                                               | Za každý tick strávený na bloku se rychlost entity násobí tímto číslem. Pod `1` zpomaluje, nad `1` zrychluje                                                                                                                                                                                                                                                                                                                                         |
| `jumpFactor`                 | ne                                     | číslo, 0 nebo více                                        | `1`                                                                                               | Násobí skok moba nebo hráče, který skáče z bloku. `0` skákání zastaví. Slizy a koně s jezdcem to ignorují                                                                                                                                                                                                                                                                                                                                            |
| `requires`                   | ne                                     | seznam id módů nebo namespace balíčků                     | žádný                                                                                             | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                                    |
| `particle`                   | jen pochodeň                           | `none`, `flame`, `colored`                                | `flame`                                                                                           | Částice nad pochodní; pro částice na libovolném bloku viz `particles`                                                                                                                                                                                                                                                                                                                                                                                |
| `particleColor`              | jen pochodeň                           | hexadecimální barva                                       | `FFFFFF`                                                                                          | Použije se, když je `particle` `colored`                                                                                                                                                                                                                                                                                                                                                                                                             |
| `smoke`                      | jen pochodeň                           | boolean                                                   | `true`                                                                                            | `true`: kouří. `false`: nekouří                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `contactDamage`              | ne                                     | objekt                                                    | žádný                                                                                             | Ubližuje tomu, kdo stojí na bloku. Viz [Kontaktní poškození a částice](#kontaktní-poškození-a-částice)                                                                                                                                                                                                                                                                                                                                               |
| `particles`                  | ne                                     | seznam objektů                                            | žádný                                                                                             | Částice, které blok sám od sebe vydává, pro libovolný typ. Viz [Kontaktní poškození a částice](#kontaktní-poškození-a-částice)                                                                                                                                                                                                                                                                                                                       |
| `randomTick`                 | ne                                     | objekt                                                    | žádný                                                                                             | Blok se při svém vlastním náhodném ticku změní v jiný blok. `becomes` je stav bloku, ve který se změní (povinné), `chance` je šance na jeden náhodný tick (`0` až `1`, výchozí `1`) a `sound` je zvuk přehraný u bloku při změně (výchozí žádný). `randomTickSpeed` světa musí být nad 0. Platí pro obyčejné bloky a typy na nich postavené, ne pro rostliny, tekutiny ani jiné typy s vlastním tickem. Blok se `spreadsOnto` se šíří dál jako dříve |
| `detector`                   | ne                                     | název, například `gate_sensor`                            | žádný                                                                                             | Blok hlásí změny redstonu. Dostane stav bloku `powered`, který se zapne a vypne, jak se k němu redstonový signál dostává a odchází, a spouští událost `detector_change`. Funguje jen u bloků `basic`, `ore` a `container`, nejvýše s 8 variantami (meta 0 až 7). Jinak RDPL zaloguje chybu, `detector` ignoruje a varianty ponechá                                                                                                                   |
| `detectorOnPlace`            | ne                                     | boolean                                                   | `false`                                                                                           | Jen u `detector`. `true`: položení bloku spustí také `detector_change`, ať je napájený, nebo ne. `false`: spustí se jen tehdy, když se jeho napájení později změní                                                                                                                                                                                                                                                                                   |
| `leafSapling`                | jen listí                              | název bloku                                               | žádný                                                                                             | Sazenice, kterou dropují                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `leafSaplingChance`          | jen listí                              | celé číslo                                                | `5`                                                                                               | Šance v procentech, 0 až 100, že rozbitý list dropne sazenici. Vyšší hodnota ji dropuje častěji a každá úroveň Štěstí přidává 2                                                                                                                                                                                                                                                                                                                      |
| `seed`                       | jen plodina                            | název předmětu                                            | `minecraft:wheat_seeds`                                                                           | Předmět, který ji sází, a co dropne nezralá plodina                                                                                                                                                                                                                                                                                                                                                                                                  |
| `produce`                    | jen plodina                            | název předmětu                                            | `minecraft:wheat`                                                                                 | Co sklizeň přinese                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `maxAge`                     | jen plodina                            | celé číslo                                                | `7`                                                                                               | Kolik stadií růstu                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `growth`                     | jen rostliny                           | objekt                                                    | žádný                                                                                             | Viz [Růst](#růst)                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tall`                       | plodina, květina                       | objekt                                                    | žádný                                                                                             | Několik bloků vysoká. Viz [Vysoké rostliny](#vysoké-rostliny)                                                                                                                                                                                                                                                                                                                                                                                        |
| `sapling`                    | jen sazenice                           | objekt                                                    | žádný                                                                                             | Viz [Sazenice](#sazenice)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `needsOxygen`                | plodina, květina, sazenice, listí      | boolean                                                   | `true`                                                                                            | `true`: s GalaxySpace `crop`, `flower`, `sapling` nebo `leaves` usychá tam, kde není kyslík. `false`: neusychá kvůli nedostatku kyslíku. Viz [Kyslík](#kyslík)                                                                                                                                                                                                                                                                                       |
| `portal`                     | jen portál                             | objekt                                                    | žádný                                                                                             | Viz [Portály a brány](06-the-world-2.md#portály-a-brány)                                                                                                                                                                                                                                                                                                                                                                                             |
| `container`                  | jen kontejner                          | objekt                                                    | žádný                                                                                             | Viz [Kontejnery](#kontejnery)                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `portway`                    | jen průchod                            | objekt                                                    | žádný                                                                                             | Viz [Průchody](#průchody)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bell`                       | jen zvon                               | objekt                                                    | žádný                                                                                             | Viz [Zvony](#zvony)                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `tagged`                     | ne                                     | `true` nebo `false`                                       | `true`                                                                                            | Jen pro `log`: `false` vynechá blok z názvu `logWood` ve slovníku rud, což dělá i `pillar`                                                                                                                                                                                                                                                                                                                                                           |
| `weight`                     | ne                                     | číslo od 0                                                | žádný                                                                                             | Nesená váha předmětu bloku v jednotce souborů vah. Přebíjí všechny záznamy souborů vah. Viz [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                                                                                                                                                                                             |

Blok s `detector` hlásí změny redstonu skriptům jako [událost `detector_change`](09-control-1.md#události-skriptů). Jeho stav `powered` se ukládá se světem, takže restart nic neztratí. Oba stavy se vykreslí s variantou, kterou už soubor blockstate uvádí, a model je pro každý stejný, takže blockstate nepotřebuje varianty `powered`. Detektor položený vedle napájení si zaznamená, že je napájený, a nespustí událost, pokud `detectorOnPlace` není `true`. Přidání `detector` k blokům, které už stojí, je načte nenapájené a začnou hlásit při své další aktualizaci sousedů. Odebrání `detector` z balíčku, když je některý detektor napájený, načte ten blok jako nepojmenovanou náhradní variantu, takže detektory před odebráním klíče odpojte.

### Kontaktní poškození a částice

*bloky*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Libovolný typ bloku přijímá oba klíče kromě tekutin (ty používají své klíče `creatures`). `contactDamage` ubližuje živým tvorům stojícím na bloku, jako to dělá vanilkový magma: každých `every` ticků každý dostane `amount` typu `damageType`. Hráč, který se plíží, je také zraněn, pokud není `sneakSafe` nastaveno na `true`, což je chování magmatu. Předměty a jiné neživé entity nejsou zraněny. `particles` vykreslí každou položku na každém klientovi poblíž bloku, několikrát za sekundu: s danou `chance` se objeví `count` částic typu `type` na náhodném místě do vzdálenosti `spread` bloků od středu bloku, nad jeho horní stranou. Vlastní `contactDamage` nebo `particles` varianty nahradí ty ze souboru. Komprimované vrstvy nekopírují ani jedno.

| Klíč                            | Povinný | Hodnoty                       | Výchozí     | Význam                                                                                                                |
| ------------------------------- | ------- | ----------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | ne      | desetinné číslo, 0 až 1000    | `1.0`       | Poškození za zásah; `0` znamená žádné                                                                                 |
| `contactDamage.damageType`      | ne      | text                          | `hot_floor` | Zdroj poškození: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, nebo vlastní název |
| `contactDamage.every`           | ne      | celé číslo ticků, 1 nebo více | `20`        | Ticky mezi zásahy                                                                                                     |
| `contactDamage.skipsFireImmune` | ne      | `true` nebo `false`           | `true`      | `true`: tvorové imunní vůči ohni nejsou zraněni                                                                       |
| `contactDamage.sneakSafe`       | ne      | `true` nebo `false`           | `false`     | `true`: plížící se hráč není zraněn                                                                                   |
| `particles[].type`              | ano     | název částice                 |             | Částice podle názvů, které přijímá klíč `particle` stylu srdíček; částice, která potřebuje argumenty, se přeskočí     |
| `particles[].chance`            | ne      | desetinné číslo, 0 až 1       | `0.2`       | Šance na jedno vypuštění při každém animování bloku hrou                                                              |
| `particles[].count`             | ne      | celé číslo, 1 až 16           | `1`         | Částic na jedno vypuštění                                                                                             |
| `particles[].spread`            | ne      | desetinné číslo, 0 až 4       | `0.5`       | Jak daleko od středu a jak vysoko nad horní stranou se objeví                                                         |

### Komprimované vrstvy

*bloky*

`compressable` skládá vrstvy na variantu s nejnižší hodnotou meta v souboru bloku. Ta varianta je vrstva 0 a na soubor připadá jen jedna sada vrstev. Vrstvy 1 až 16 dostanou meta 0 až 15 bloku `<name>_compressed`, vrstvy 17 až 20 meta bloku `<name>_compressed_2`. Tvrdost i odolnost rostou s každou vrstvou, každá vrstva dropne sama sebe a nástroj i zvuk se berou ze základu.

Každá vrstva dostane také název ze slovníku rud, `compressed<Name><n>x`, a texturu tmavší než vrstva pod ní, s rostoucím rámečkem. Základ, který hoří, dává každé vrstvě desetinásobek doby hoření vrstvy pod ní.

Blok `container` ani blok s `detector` nemůže být základem, protože vrstvy jsou obyčejné bloky bez obojího. RDPL zapíše chybu a pro něj žádné vrstvy nevytvoří.

Soubor bez vlastního bloku může místo toho komprimovat předmět, pomocí `item`. Vrstva 0 je pak blok, který RDPL vytvoří: z devíti předmětů se vyrobí a z něj zpět devět. Bere meta 0 bloku `<name>_compressed`, takže tento blok drží vrstvy 0 až 15 a `<name>_compressed_2` zbytek. Jeho textura je samotný předmět na pozadí v barvě předmětu, ztmavený. Stejně jako u Additional Compression má vrstva 0 tvrdost 6 a hoří desetkrát déle než jeden předmět, a názvy v slovníku rud začínají u vrstvy 0 na `compressed<Name>1x`, takže soubor pojmenovaný podle předmětu dostane stejné názvy jako Additional Compression.

Chcete-li vrstvy nakreslit sami, přidejte PNG na místo, kde by je RDPL nakreslil: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, kde `<namespace>` je jmenný prostor souboru a `<n>` je číslo vrstvy. RDPL kreslí jen vrstvy, které vaše balíčky nedodávají, takže můžete nahradit jednu vrstvu nebo všechny. Chcete-li zachovat ztmavení a rámeček RDPL, ale začít z jiného obrázku, dejte souboru místo toho `texture` a každá vrstva se z něj sestaví.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Klíč      | Povinné                     | Hodnota                              | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                                                      |
| --------- | --------------------------- | ------------------------------------ | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `layers`  | ano, volitelné s `item`     | 1 až 20                              |               | Kolik vrstev postavit nad vrstvu 0. S `item` dá vynechání samotný blok X. Snížení později ponechá položené bloky; jejich meta se zmenší na nejvyšší zbývající vrstvu                                                                                                                                                                                         |
| `of`      | jen bez `variants` a `item` | `id` nebo `id:meta`, meta 0 až 15    | žádný         | Blok, který se komprimuje v souboru bez `variants`: blok jiného modu, vanilla blok nebo blok, který definuje pack                                                                                                                                                                                                                                            |
| `item`    | jen bez `variants` a `of`   | `id` nebo `id:meta`, meta 0 až 32766 | žádný         | Předmět, který se komprimuje v souboru bez `variants`: předmět jiného modu nebo vanilla předmět. Vrstva 0, blok X, je prostý blok, který RDPL vyrobí z devíti z nich, základ, na kterém stavějí komprimované vrstvy, jako dlažební kámen je základem pro `of`, a do `layers` se nepočítá                                                                     |
| `texture` | ne                          | cesta k textuře                      | model základu | Základní textura, ze které se vrstvy staví, použitá místo textury, kterou RDPL čte z modelu základu nebo předmětu. Nutná pro `item` s jinou meta než 0                                                                                                                                                                                                       |
| `recipes` | ne                          | boolean                              | `true`        | `true` přidá recepty `<name>_compress_<n>` a `<name>_decompress_<n>`: devět z vrstvy n-1 ve tvaru 3x3 na jednu z vrstvy n a jedna zpět na devět. U `item` převádějí `_compress_0` a `_decompress_0` devět předmětů na vrstvu 0 a zpět. `false` nepřidá ani jeden                                                                                             |
| `weight`  | ne                          | `none` nebo `scaled`                 | `none`        | `scaled` dá každé vrstvě váhu základu vynásobenou devíti za každou úroveň komprimace, tedy váhu devíti předmětů, které vrstva představuje, a pro další vrstvu devětkrát tolik. Základní váha je to, co [systém vah](04-crafting-loot-and-trade.md#váha-předmětů) dá základnímu bloku nebo předmětu, včetně výchozí váhy. `none` nechá vrstvy na výchozí váze |

### Klíče variant

*bloky*

| Klíč            | Povinné | Hodnota                              | Výchozí         | Co dělá                                                                                                                |
| --------------- | ------- | ------------------------------------ | --------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `meta`          | ano     | 0 až 15                              |                 | Hodnota metadat, kterou tato varianta zabírá                                                                           |
| `hardness`      | ne      | desetinné číslo                      | `1.0`           | Jak dlouho trvá blok rozbít. Obsidián má `50`, `-1` je nerozbitný                                                      |
| `resistance`    | ne      | desetinné číslo                      | `5.0`           | Odolnost proti výbuchu                                                                                                 |
| `light`         | ne      | 0 až 15                              | `0`             | Vyzařované světlo                                                                                                      |
| `harvestLevel`  | ne      | celé číslo, 0 nebo více              | `0`             | Přepíše úroveň nástroje pro tuto variantu. Nad 3 ji vytěží jen nástroj, jehož materiál má `harvestLevel` stejně vysoké |
| `rarity`        | ne      | `common`, `uncommon`, `rare`, `epic` | `common`        | Barva názvu v popisku                                                                                                  |
| `maxSize`       | ne      | 1 až 64                              | `64`            | Velikost stacku                                                                                                        |
| `oreDict`       | ne      | seznam názvů ze slovníku rud         | žádný           | Názvy ze slovníku rud, pod kterými je tato varianta registrována                                                       |
| `drops`         | ne      | seznam dropů                         | dropne sám sebe | Co po rozbití vypadne                                                                                                  |
| `contactDamage` | ne      | objekt                               | ze souboru      | Nahradí `contactDamage` souboru pro tuto variantu; `{ "amount": 0 }` ho vypne                                          |
| `particles`     | ne      | seznam objektů                       | podle souboru   | Nahradí `particles` souboru pro tuto variantu; `[]` je vypne                                                           |
| `container`     | ne      | objekt s `rows` a `columns`          | hodnota souboru | U bloku kontejneru vlastní velikost této varianty. Viz [Kontejnery](#kontejnery)                                       |

**Metadata jsou trvalá.** Číslo, které varianta zabírá, se zapisuje do každého uloženého světa, který ji obsahuje. Pokud variantám později změníš čísla nebo pořadí, umístěné bloky se změní v něco jiného. Nové varianty přidávej na konec a žádné číslo nepoužívej znovu.

Blok typu `basic` pojme šestnáct variant, `slab` osm, `log` a `leaves` čtyři, protože příznaky osy a rozpadu potřebují vlastní bity; typy s jediným stavem drží jednu.

### Dropy

*bloky*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Klíč          | Povinné       | Hodnota                   | Výchozí                                       | Co dělá                                                                                                                                                                                                                                                                                    |
| ------------- | ------------- | ------------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`       | jedno ze dvou | název bloku nebo předmětu |                                               | Co vypadne                                                                                                                                                                                                                                                                                 |
| `entity`      | jedno ze dvou | název entity              |                                               | Entita vypuštěná při rozbití bloku, místo předmětu                                                                                                                                                                                                                                         |
| `meta`        | ne            | celé číslo                | `0`                                           | Jaká varianta                                                                                                                                                                                                                                                                              |
| `amount`      | ne            | celé číslo nebo rozsah    | `1`                                           | Kolik                                                                                                                                                                                                                                                                                      |
| `chance`      | ne            | 0 až 100                  | `100`, nebo `0`, když je `guaranteed` `false` | Jak často k dropu vůbec dojde                                                                                                                                                                                                                                                              |
| `weight`      | ne            | celé číslo                | `0`                                           | Nad nulou položka vstoupí do banku, který dá právě jeden drop. Viz níže                                                                                                                                                                                                                    |
| `bonusChance` | ne            | seznam celých čísel       | žádný                                         | Seznam šancí v procentech, jedna na každou úroveň Štěstí, počínaje úrovní bez Štěstí. Každá je šance, že drop vypadne ještě jednou, ve stejném množství, hozená stejnými kostkami jako `chance`, takže nikdy nepřidá víc než jeden navíc. Poslední položka platí i pro vyšší úrovně Štěstí |
| `guaranteed`  | ne            | boolean                   | `true`                                        | Starší zkratka pro `chance`. `true` je `100`, `false` je `0`                                                                                                                                                                                                                               |

Každá položka bez `weight` se rozhoduje sama za sebe, takže blok se třemi takovými položkami může dropnout všechny tři, nebo žádnou. Dej položkám `weight` a přestanou být nezávislé: vytvoří jeden bank, z něhož se při každém rozbití bloku vybere právě jedna, přičemž šance odpovídají poměru vah. Ve výše uvedeném příkladu sdílejí diamant a smaragd bank v poměru jedna ku čtyřem, takže vždy vypadne jeden z nich a smaragd v pěti případech ze čtyř, zatímco rubín a uhlí se rozhodují zvlášť a rybenka je opět samostatná věc. Předměty a entity se sdružují odděleně, takže vážený předmět a vážená entita spolu nesoutěží.

Položka s `entity` vypustí entitu tam, kde blok stál, otočenou náhodným směrem, a mob dostane obvyklé zacházení při spawnu podle místní obtížnosti, takže se objeví s výbavou a efekty, které by normálně měl. `amount` určuje kolik, `chance` jak často a `weight` ji zařadí do banku entit. Stane se to při rozbití bloku jakýmkoli způsobem, takže je výbuch nebo píst uvolní stejně jako krumpáč. `meta`, `bonusChance` a Štěstí entitě nic neříkají a ignorují se.

Drop, který uvádí `block` i `entity`, použije entitu a napíše to do logu.

### Růst

*bloky*

Pro `crop`, `flower`, `cane` a `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Klíč              | Povinné | Hodnota                                   | Výchozí | Co dělá                                                                                                                                                                                                                                                                                    |
| ----------------- | ------- | ----------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `stages`          | ne      | celé číslo                                | `16`    | Počet růstových fází, než je hotovo                                                                                                                                                                                                                                                        |
| `spread`          | ne      | celé číslo                                | `0`     | Jen `vine`. `0` nebo `1` vypne šíření do stran. Nad tím se liána šíří o jeden blok do strany, jen dokud do dvou bloků do stran a o jeden nahoru či dolů stojí méně než tolik téže liány, včetně ní samotné, takže vyšší číslo ji nechá růst hustěji. Nikdy nedosáhne dál než na další blok |
| `maxHeight`       | ne      | celé číslo                                | `3`     | Jen pro rákos. Jak vysoko sloupec naroste                                                                                                                                                                                                                                                  |
| `drop`            | ne      | název předmětu                            | žádný   | Co vypadne po rozbití                                                                                                                                                                                                                                                                      |
| `dropCount`       | ne      | celé číslo                                | `1`     | Kolik                                                                                                                                                                                                                                                                                      |
| `chance`          | ne      | celé číslo, 1 nebo více                   | `1`     | Jen plodiny. Náhodný tick pokračuje k vanilkovému hodu na růst jen jednou z tolika, takže ho násobí, nenahrazuje. `4` nechá plodinu růst asi čtvrtinovou rychlostí oproti bez klíče. Hodnoty pod 1 se počítají jako 1. Kostní moučka ho ignoruje                                           |
| `produceCount`    | ne      | celé číslo, nebo `{ "min": 0, "max": 2 }` | `1`     | Jen plodina. Kolik kusů plodiny vydá plně vyrostlá plodina, losuje se při každé sklizni. `min` 0 může nevydat nic. Semena se nemění. S `tall` a `produceFrom: all` ho losuje i každá zralá část                                                                                            |
| `needsSky`        | ne      | boolean                                   | `false` | `true`: roste jen tam, kde je vidět obloha. `false`: obloha nepotřebuje                                                                                                                                                                                                                    |
| `needsWater`      | ne      | boolean                                   | `false` | `true`: roste jen poblíž vody. `false`: voda nehraje roli                                                                                                                                                                                                                                  |
| `waterRange`      | ne      | celé číslo                                | `1`     | Jak daleko smí být ta voda                                                                                                                                                                                                                                                                 |
| `damage`          | ne      | boolean                                   | `false` | `true`: zraňuje cokoli, co se jí dotkne. `false`: nezraňuje                                                                                                                                                                                                                                |
| `damageAmount`    | ne      | desetinné číslo, půlsrdce                 | `1.0`   | Jak moc zraňuje                                                                                                                                                                                                                                                                            |
| `breaksNeighbors` | ne      | boolean                                   | `false` | `true`: rozbíjí bloky umístěné vedle, jako kaktus. `false`: nerozbíjí                                                                                                                                                                                                                      |

### Vysoké rostliny

*bloky*

Objekt `tall` udělá z plodiny nebo květiny rostlinu o několika blocích. Plodina při stárnutí roste nahoru přes své části a květina se pokládá celá, jako vanilla dvojitá rostlina.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Klíč          | Povinný | Hodnota                                                              | Výchozí                                 | Co dělá                                                                                                                                                                                                                                                                                                        |
| ------------- | ------- | -------------------------------------------------------------------- | --------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | ne      | objekt                                                               | žádný                                   | Přítomný: rostlina je po dorostení vysoká `parts` bloků. Chybí: je to jeden blok                                                                                                                                                                                                                               |
| `parts`       | ne      | int `2` až `4`                                                       | `3`                                     | Počet bloků na výšku. Vedle základu zaregistruje `<name>_part1` až `<name>_part<parts - 1>`. Hodnota mimo rozsah se ořízne na jeho okraj                                                                                                                                                                       |
| `rise`        | ne      | seznam `parts - 1` čísel int, každé `1` až `maxAge`, přísně rostoucí | `ceil(maxAge * n / parts)` pro část `n` | Jen plodina. Věk základu, ve kterém se objeví část `n`. Špatný seznam je chyba v logu a použije se výchozí                                                                                                                                                                                                     |
| `produceFrom` | ne      | `base` nebo `all`                                                    | `base`                                  | Jen plodina. `base`: produkt a semínka dropne jen základ, části nedropnou nic. `all`: každá plně dorostlá část dropne navíc jeden produkt                                                                                                                                                                      |
| `regrow`      | ne      | boolean                                                              | `false`                                 | Jen plodina. `false`: rozbití kterékoli části zničí celou rostlinu. `true`: rozbití části `n` nad základem odstraní části `n` a výš a nastaví věk základu na `rise[n-1] - 1`, takže znovu dorostou. Seříznutí nikdy nerozbije základ, proto ho spáruj s `produceFrom: all`, jinak seříznutí nedá žádný produkt |

`opaque: false` je povinné, protože obsahová plodina bez něj sama odpadne a části čtou stejný soubor bloku. `seed` a `produce` si drží svůj význam a o tom, na čem základ stojí, dál rozhodují `growth.soil` a `soil` semínkového předmětu. Části nepotřebují půdu ani světlo.

**Každý typ reaguje na `tall` po svém.**

| Typ                       | S `tall`                                                                                                                                                                                                                                       |
| ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | Části rostou s věkem základu, ve věcích z `rise`                                                                                                                                                                                               |
| `flower`                  | Všechny části se pokládají naráz a `rise`, `regrow` a `produceFrom` se ignorují s varováním v logu. Pokládání potřebuje nahoře volné bloky, stejně jako u vanilla dvojité rostliny, jinak se pokládání nepovede. Předmět základu dropne jednou |
| `cane`, `vine`, `sapling` | Nepodporováno: `tall` se ignoruje s varováním. Rákos a liána už rostou sloupec do `growth.maxHeight` a sazenice vyroste ve strom                                                                                                               |

**Jak plodina roste.** Tiká jen základ a světlo, půdu i růst bere z okolí stejně jako bez `tall`. Když se jeho věk změní, tikem nebo kostní moučkou, zastaví se pod první částí, jejíž blok nad ní je obsazený, a zkusí to znovu při dalších ticcích. Každá část se pak nastaví nebo položí s věkem základu, jakmile základ dosáhne jejího věku z `rise`. Část ztracená na okraji chunku nebo příkazem se vrátí při dalším ticku základu. Základ položený worldgenem nebo příkazem v dorostlém věku dostane své části stejným způsobem.

**Jak se láme.** Část stojí jen na základu nebo na části pod sebou. Rozbití čehokoli pod částí ji shodí, z jakékoli příčiny, a každá část dropne jednou podle svého pravidla. Když je `regrow` na `false`, hráč, který rozbije část, rozbije i základ; část ztracenou jinak základ dopěstuje zpět. Rozbití v kreativu nedropne nic. Kostní moučka použitá na kteroukoli část působí na základ.

**Rámeček a vzhled.** Žádná část nemá kolizi. Základ si drží vanilla rámeček plodiny podle věku až do svého prvního věku z `rise`, pak je to plný blok, a část je plný blok zmenšený o dva pixely z každé strany. Výběr bloku na části dá semínko, u květiny předmět základu. Každá část má vlastní blockstate a modely, viz [Stavy bloků podle typu](#stavy-bloků-podle-typu); stonek nakresli na základ a střední části a klas na vrchní.

### Šíření

*bloky*

Pro bloky typu `basic` a `ore`. Blok, který uvádí bloky, na něž se šíří, se chová jako tráva šířící se na hlínu.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Klíč          | Povinné | Hodnota            | Výchozí | Co dělá                                                        |
| ------------- | ------- | ------------------ | ------- | -------------------------------------------------------------- |
| `spreadsOnto` | ne      | seznam názvů bloků | žádný   | Bloky, na něž se šíří. První z nich je to, na co se vrací zpět |

Blok přijímá náhodné ticky a řídí se vanilla trávou. Tam, kde je světlo nad ním 9 nebo více, udělá za tick čtyři pokusy na náhodném místě až o jeden blok do každé strany a od tří bloků pod sebou po jeden nad sebou. Místo se změní v tento blok, pokud je to blok ze seznamu, světlo nad místem je 4 nebo více a blok nad ním blokuje nejvýše 2 světla. Tam, kde je světlo nad ním pod 4 a blok nad ním blokuje více než 2 světla, se vrátí na první blok ze seznamu. `minecraft:dirt` je pouze obyčejná hlína; metadata patří do třetí části, takže `minecraft:dirt:1` je hrubá hlína.

### Sazenice

*bloky*

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

Položka `structure` nahradí vygenerovaný strom některou z tvých šablon, což je způsob, jak postavit něco, co generátor nedokáže, a nic dalšího v bloku není potřeba psát. Uveď jich několik pod `structures` a sazenice si při každém vyrůstání vybere jednu, takže les není pořád tentýž strom dokola:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Klíč         | Povinné | Hodnota            | Výchozí            | Co dělá                                                                                                                                                                                            |
| ------------ | ------- | ------------------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | ne      | seznam názvů bloků | žádný              | Na čem poroste                                                                                                                                                                                     |
| `stages`     | ne      | celé číslo         | `2`                | Počet růstových fází, než se stane stromem                                                                                                                                                         |
| `chance`     | ne      | celé číslo         | `7`                | 1 z N při každém náhodném ticku                                                                                                                                                                    |
| `light`      | ne      | 0 až 15            | `9`                | Potřebná úroveň světla                                                                                                                                                                             |
| `log`        | ne      | název bloku        | `minecraft:log`    | Blok kmene                                                                                                                                                                                         |
| `leaves`     | ne      | název bloku        | `minecraft:leaves` | Blok listí                                                                                                                                                                                         |
| `height`     | ne      | celé číslo         | `4`                | Výška kmene                                                                                                                                                                                        |
| `structure`  | ne      | `namespace:name`   | žádný              | Vyroste v tuto šablonu místo vygenerovaného stromu                                                                                                                                                 |
| `structures` | ne      | seznam             | žádný              | Několik šablon, do kterých může vyrůst, při každém růstu se vybere jedna. Každá položka je `{ "structure": "namespace:name", "weight": 3 }`, nebo holý název pro stejné šance. Přepíše `structure` |

**Rostoucí stromy.** Dej sazenici seznam `trees` a ta už nespadne jako celý strom. Po vlastních fázích začne strom, který roste po několika blocích, až do konečného tvaru, který uvedeš. Každý klíč níže je volitelný a bez `trees` se žádný z nich nečte, takže sazenice funguje jako výše. Když je `trees` přítomen, `structure` a `structures` se ignorují a načtení zapíše jedno varování.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Klíč             | Povinné           | Hodnota                 | Výchozí                                                           | Co dělá                                                                                                                                                                                                                                                                                                      |
| ---------------- | ----------------- | ----------------------- | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | ne                | seznam položek stromu   | žádný                                                             | Konečné tvary, do kterých sazenice může vyrůst, každý s volitelným `weight` (celé číslo, 1 nebo více, výchozí 1). Jeden se vybere ve chvíli, kdy strom začne. Viz Položky stromu níže                                                                                                                        |
| `steps`          | ne                | `0`, nebo 4 až 64       | `0`                                                               | Kolik kroků strom udělá od začátku do plné velikosti. `0` to spočítá z výšky a šířky vybraného tvaru, v rozsahu 4 až 64. Jiná hodnota mimo 4 až 64 se ořízne a zapíše jedno varování. `stages` jsou vlastní fáze sazenice před začátkem stromu, `steps` je růst stromu po něm                                |
| `blocked`        | ne                | `wait`, `reset`, `drop` | `wait`                                                            | Co se stane, když krok nemá místo pro své kmeny. `wait` zkusí znovu při další šanci. `reset` odebere všechno, co strom postavil, a vrátí sazenici na fázi 0. `drop` odebere všechno a sazenice vypadne jako předmět                                                                                          |
| `growBy`         | ne                | `chance`, `time`        | `chance`                                                          | `chance` udělá jeden krok pokaždé, když růstový tik projde šancí `chance` a platí podmínky. `time` udělá krok každých `stepTicks` herních ticků, dokud podmínky platí                                                                                                                                        |
| `stepTicks`      | s `growBy` `time` | celé číslo, 1 nebo více | žádný                                                             | Ticky na krok v časovaném režimu. Počítají se i vlastní fáze sazenice, takže od zasazení po plný strom je to `stepTicks` krát počet fází plus `steps`. Při `growBy` `time` bez tohoto klíče sazenice roste podle šance a načtení zapíše jednu chybu                                                          |
| `catchUp`        | ne                | `world`, `pause`        | `world`                                                           | Časovaný režim, když je chunk nenačtený. `world` připíše ten čas, až se chunk znovu načte, a posoudí se podle podmínek v okamžiku načtení. `pause` ne                                                                                                                                                        |
| `catchUpLimit`   | ne                | celé číslo, 0 nebo více | `0` (bez limitu)                                                  | Nejvíc kroků, které může jedno načtení chunku dohnat. Zbytek získaného času se zahodí                                                                                                                                                                                                                        |
| `bonemeal`       | ne                | `step`, `time`, `off`   | sazenice: jedna fáze na použití jako dřív; rostoucí strom: `step` | `step` dá jeden krok na použití, fázi sazenice nebo krok růstu, bez losování šance. `time` přidá `bonemealTicks` k hodinám; v režimu šance funguje jako `step`. `off` způsobí, že kostní moučka nedělá nic a nespotřebuje se, na sazenici i na stromu. Režim kostní moučky u sneak grow se řídí tímto klíčem |
| `bonemealTicks`  | ne                | celé číslo, 0 nebo více | `0`                                                               | Ticky, které jedno použití přidá při `bonemeal` `time`                                                                                                                                                                                                                                                       |
| `bonemealChecks` | ne                | logická hodnota         | `false`                                                           | Zda krok kostní moučkou potřebuje i podmínky: `true` ano, `false` ne. Místo se vždy kontroluje                                                                                                                                                                                                               |
| `biomes`         | ne                | seznam id biomů         | jakýkoli biom                                                     | Strom roste jen v těchto biomech                                                                                                                                                                                                                                                                             |
| `needsSky`       | ne                | logická hodnota         | `false`                                                           | `true`, jako u rostlin: růstový vrchol musí vidět oblohu. `false`: nemusí                                                                                                                                                                                                                                    |
| `needsWater`     | ne                | logická hodnota         | `false`                                                           | `true`, jako u rostlin: voda musí být blízko základu. `false`: nemusí                                                                                                                                                                                                                                        |
| `waterRange`     | ne                | celé číslo              | `1`                                                               | Jak daleko od základu hledat vodu                                                                                                                                                                                                                                                                            |

`light`, `biomes`, `needsSky` a `needsWater` jsou podmínky, v obou režimech. `chance` se čte jen tehdy, když je `growBy` `chance`; u sazenice si zachová význam jedna z N a každý růstový krok projde se stejnými šancemi jedna z N jako fáze. Voda a biom se kontrolují na základu stromu. Světlo a obloha se čtou na růstovém vrcholu, takže vlastní koruna stromu ho nikdy nezastíní. Pravidla vody, která už blok sazenice má, platí dál, dokud je sazenicí.

V časovaném režimu se stromu, který byl nenačtený, připíše čas, který zmeškal, až se jeho chunk načte, a posoudí se podle podmínek v ten okamžik. Noc nebo sucho, které spadly do nenačteného času, se neodečítají zvlášť. Strom, který rostl v režimu `time`, roste dál při randomTickSpeed 0, ale sazenice, kterou zasadila generace světa nebo struktura, začne jen z náhodného ticku, takže při randomTickSpeed 0 čeká.

Kmen šablony `structure` musí stát na svém středovém sloupci, což je střed šířky a hloubky šablony zaokrouhlený dolů. Strom se otáčí a zrcadlí kolem tohoto sloupce, takže kmen zůstává tam, kde byla sazenice, při každém otočení. Šablona bez kmene do jednoho bloku od sloupce se postaví celá naráz, stejně tak šablona bez jediného kmene.

Kostní moučka funguje na jakémkoli kmeni stromu, na každém sloupci kmene 2x2 a na každém kmeni nad ním, ne jen na základně. Řídí se `bonemeal` a strom udělá jeden krok.

2x2 časovaných sazenic udělá jeden strom: první sazenice čtverce, která dosáhne svého času, vyroste v obří strom a ostatní tři jsou jím spotřebovány.

Když upravíš šablonu nebo seznam `trees`, nebo sazenici odstraníš, stromy, které z ní už rostou, přestanou růst; bloky zůstanou, kde jsou, a log řekne proč. Blok téhož druhu jako strom, který příkaz jako `/setblock` položí na místo stromu mezi dvěma kontrolami, se počítá jako část stromu.

Tvar větší než 4096 bloků, nebo mimo krabici 48 bloků široko, 64 vysoko a 48 hluboko kolem začátku, vyroste celý naráz s jedním řádkem v logu. Ta krabice sahá 24 bloků každým směrem do stran, 16 dolů a 47 nahoru.

Každá položka stromu je jedna z `structure`, `vanilla` nebo `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Pole               | Hodnota                                    | Výchozí                                                                                                        | Co dělá                                                                                                                                                              |
| ------------------ | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` šablony                   | žádný                                                                                                          | Konečný tvar je šablona, vycentrovaná na sazenici jako `structure` výše, pak zrcadlená a otočená kolem svého středového sloupce. Kmen na tomto sloupci musí stát     |
| `turns`, `mirrors` | seznamy, jako u `turns` a `mirrors` otisku | jen `none`                                                                                                     | Vybere se jednou, když strom začne. Čte je jen položka `structure`; jinde zapíšou jedno varování                                                                     |
| `vanilla`          | `minecraft:sapling:<meta>`                 | žádný                                                                                                          | Konečný tvar je strom, který by na tomto místě vyrostl z té vanilla sazenice, s vanilla šancemi a jejím pravidlem 2x2. Id z jiného modu je chyba a položka se zahodí |
| `own`              | `true`                                     | žádný                                                                                                          | Konečný tvar je strom, který sám vyroste přiřazená sazenice. Tvůj blok použije svůj vygenerovaný strom; vanilla sazenice použije svůj vlastní, jako u `vanilla`      |
| `inSteps`          | logická hodnota                            | `true` u `structure`, `vanilla` a `own` na vanilla nebo RDPL sazenici; `false` u `own` na sazenici jiného modu | `true` roste strom po krocích. `false` postaví tvar celý, když strom začne, takže modový strom roste tak, jak ho jeho mod nakreslil, pokud se nerozhodneš jinak      |
| `weight`           | celé číslo, 1 nebo více                    | `1`                                                                                                            | Jeho podíl při výběru                                                                                                                                                |

### Kyslík

*bloky*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Když má GalaxySpace `enableOxygenForPlantsAndFoods` nastaveno na `true`, `crop`, `flower` nebo `sapling` ve světě bez kyslíku uschne na uschlý keř nebo zmizí a `leaves` vyschnou, a to všude tam, kde kolem nich nedrží vzduch uzavřená místnost ani kyslíková bublina, a ve velmi horkém nebo studeném světě také všude tam, kde chybí tepelná regulace; `"needsOxygen": false` blok ušetří, takže tam žije stejně jako v Overworldu.

## Kontejnery

*bloky a předměty*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

Nošený kontejnerový předmět může změnit velikost podle své varianty, pomocí vlastního objektu `container` varianty:

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

Balíček může vyřadit předměty z kontejneru pomocí `blacklist` a nastavit, kolikrát se nošený otevře pomocí `uses`:

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Nastavení         | Typ                       | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rows`            | celé číslo                | `3`      | Kolik řad slotů, 1 až 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `columns`         | celé číslo                | `9`      | Kolik slotů v řadě, 1 až 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootTable`       | text                      | prázdný  | Tabulka kořisti vygenerovaná do bloku ve chvíli, kdy se poprvé cokoli dostane k jeho obsahu: hráč, který ho otevře, násypka, komparátor nebo rozbití, přesně jako se plní truhla v kobce. Kontejner, který hráč umístí, ji nikdy nevygeneruje. Prázdná hodnota nechá kontejner začít prázdný                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chestModel`      | boolean nebo text         | `false`  | `true`: vykreslí se jako truhla s víkem, které se otevírá, s vanilla grafikou truhly; název textury název textury, například `mypack:blocks/strongbox_chest`, použije místo toho tvůj vlastní list truhly, a to pro umístěný blok i pro předmět. Dej blockstate model `resourcedatapackloader:pack_chest` se stejným názvem pod `texture`, aby měl tvar truhly i předmět v ruce. Blok s modelem truhly má také `opaque` ve výchozím stavu `false`, stejně jako vanilla truhla, takže se světlo u bloku neřeže a truhla se nevykresluje tmavě. `false`: vykreslí se jako obyčejný blok z tvého vlastního modelu.                                                                                                                                                                                                                                                                                                                      |
| `facing`          | boolean                   | `false`  | `true`: položený blok se otočí přední stranou, tedy severní stranou modelu, k hráči. Na 1.12.2 musí varianty uvést váš soubor blockstate, například `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; na novějších verzích model otáčí vygenerovaný blockstate a `facing` může uvést i váš vlastní. Otáčejí ho i struktury. Jen pro blok; na předmětu nebo společně s `chestModel` či `shulkerModel` se zapíše chyba                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `shulkerModel`    | logická hodnota nebo text | `false`  | `true`: vykreslí se jako krabice shulkeru, jejíž víko se při otevírání zvedá a otáčí, se zvuky otevírání a zavírání vanilkové krabice shulkeru a s fialovou vanilkovou grafikou; název textury, například `minecraft:entity/shulker/shulker_red`, nebo vlastní list rozložený jako vanilkový, vykreslí místo toho tuto, a to pro položený blok i pro předmět. Krabice je otočená ke straně bloku, ke které byla položena, jako vanilková krabice shulkeru, takže na podlaze stojí, na stropě visí vzhůru nohama a u zdi leží na boku; položená jinak, příkazem nebo strukturou, stojí. Dej blokovému stavu model `resourcedatapackloader:pack_shulker` se stejným názvem pod `texture`, aby i předmět v ruce měl tvar krabice. Výchozí `opaque` je `false`, jako u `chestModel`. Když jsou nastaveny oba, vykreslí se truhla a `shulkerModel` se ignoruje, s chybovým řádkem, který to říká. `false`: vykreslí se podle `chestModel` |
| `guiTexture`      | text                      | prázdný  | Tvůj vlastní obrázek pozadí obrazovky. Prázdná hodnota vykreslí obrázek z vanilla obrazovky truhly v takové velikosti, jakou řady a sloupce potřebují                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `guiWidth`        | celé číslo                | žádný    | Jak je ten obrázek široký, povinné s `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiHeight`       | celé číslo                | žádný    | Jak je ten obrázek vysoký, povinné s `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `keepContents`    | boolean                   | `false`  | `true`: rozbitý blok vypadne jako jediný předmět, který si ponechá vše, co v něm bylo, stejně jako shulkerová schránka, a když se ten předmět položí, vše se vrátí na místo. Vypadne jako on sám místo jakéhokoli seznamu `drops`, jakýmkoli nástrojem i při výbuchu, ponechá si jméno z kovadliny a nestohuje se; hráč v tvořivém režimu, který rozbije prázdný, nedostane nic. Popisek předmětu ukazuje, kolik stacků obsahuje. Nevejde se do jiného kontejneru z balíčku ani do neseného a násypka ho do bloku s `keepContents` nevloží, takže se nic nevnořuje; předmět kontejneru, který už uvnitř byl, při rozbití bloku vypadne. Jen pro bloky. `false`: obsah se rozsype jako dosud                                                                                                                                                                                                                                          |
| `ender`           | boolean                   | `false`  | `true`: otevře vlastní úložiště hráče místo slotů kontejneru, jako ender truhla. Každý kontejner s `ender`, blok nebo předmět, držený nebo nošený v slotu Baubles, otevře stejné úložiště a každý hráč do něj vkládá jen své věci, pokud `enderOwner` nevybere jiné úložiště. Úložiště se ukládá spolu se světem, jedno na hráče napříč všemi dimenzemi, zachová se i po smrti a pojme až 108 slotů; kontejner ukazuje prvních `rows` × `columns` z nich, takže menší kontejner zbytek skryje, ale neztratí. `lootTable` a `keepContents` se na něm ignorují, s chybovým řádkem, který to oznámí. Násypka nebo potrubí do něj nemůže vkládat předměty, pokud není `enderAutomation` na `true`. `false`: kontejner používá vlastní sloty                                                                                                                                                                                              |
| `contentsLine`    | boolean                   | `false`  | Jen u předmětu: `true` přidá předmětu řádek popisku `Obsahuje 3 stacky`, počítající stacky, které drží, stejně jako to už dělá blok s `keepContents`. `false` na předmětu takový řádek neukazuje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderChest`      | boolean                   | `false`  | `true` u kontejneru s `ender`, nejvýše 27 sloty, `enderOwner` `player` a bez `enderAutomation`: otevře vanilla ender truhlu vlastníka místo hráčova vlastního úložiště, dokud je vlastník online. U jiného kontejneru se to zapíše do logu a ignoruje. `false`: otevře hráčovo vlastní úložiště                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `enderAutomation` | boolean                   | `false`  | `true`, jen u bloku s `ender`: násypky, potrubí a komparátory pak pracují s úložištěm hráče, který blok položil, ať je tento hráč online, nebo ne: vkládají do něj předměty, vyndávají je a čtou, jak je plné, přes prvních `rows` × `columns` slotů. Kdo blok otevře, stále vidí své vlastní úložiště. Blok položený čímkoli jiným než hráčem, nebo položený před zapnutím této možnosti ve starší verzi, nemá vlastníka a zůstává pro automatizaci uzavřený, dokud se nerozbije a znovu nepoloží. Bez `ender` se `true` ignoruje s chybovým řádkem. `false`: násypky, potrubí a komparátory do úložiště nedosáhnou                                                                                                                                                                                                                                                                                                                 |
| `enderOwner`      | text                      | `player` | U kontejneru s `ender`: čí úložiště se otevře. `player`: úložiště toho, kdo ho otevírá. `team`: jedno úložiště sdílené týmem otevírajícího. `placer`: úložiště hráče, který blok položil, pro všechny. Bez týmu, nebo bez položícího, jako u nošeného předmětu, se otevře vlastní úložiště otevírajícího. U kontejneru bez `ender` se to zapíše do logu a ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tooltip`         | boolean                   | `false`  | `true`: předmět získá šedé řádky tooltipu o kontejneru: čí ender úložiště otevírá, co pokládá jako nebo na co se vymývá, kolik použití zbývá a slot Baubles, každý jen tam, kde platí. `false`: žádné takové řádky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `bauble`          | text                      | prázdný  | Jen u předmětu: slot Baubles, do kterého ho lze nasadit: `amulet`, `ring`, `belt`, `trinket`, `head`, `body` nebo `charm`. Batoh obvykle používá `body` nebo `charm`. Pokud Baubles není nainstalován, ignoruje se, přičemž vše ostatní u předmětu funguje dál. Každý název je jedno políčko na kartě Baubles, takže předmět s `body` pasuje do tohoto políčka a do žádného jiného; `ring` jsou dvě políčka pro prsteny a `trinket` pasuje do každého políčka. Baubles je měkká závislost: tento mód se načítá po něm, když tam je, a bez něj běží, když tam není, takže balíček uvádějící slot je bezpečný i na serveru, který o Baubles nikdy neslyšel.                                                                                                                                                                                                                                                                            |
| `blacklist`       | seznam textů              | žádný    | Předměty, které nelze vložit, jako názvy předmětů s volitelným metadatem nebo názvy rud `#`. Kliky, shift-kliky a násypky je odmítnou. Kontejnerové předměty a krabice ve stylu shulkeru, které si drží obsah, jsou už vždy odmítnuty.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `uses`            | celé číslo                | `0`      | U nošeného kontejnerového předmětu, kolikrát jde otevřít. Každé otevření spotřebuje jedno; na limitu zůstane v inventáři a odmítne se otevřít. Ukazatel ukazuje, co zbývá. `0` znamená neomezeně. Blok to ignoruje, s chybovým řádkem, který to říká                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornOut`         | text                      | `keep`   | Co udělá nošený kontejner, když mu dojdou `uses`: `keep` zůstane a odmítne se otevřít, `break` se při poslední otevření spotřebuje. Obsah úložiště endera se nikdy neztratí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

U předmětu může varianta nést vlastní objekt `container`. Klíče varianty nahradí klíče předmětu; cokoli, co vynechá, zůstane tak, jak to předmět nastavuje. Velikost, modely, `ender` a zbytek se pro každý stack čtou z jeho varianty, takže jeden předmět lze prodávat v několika velikostech. Varianta bez `container` použije předmětův. Uložené předměty žijí v datech stacku podle čísla slotu, takže stack přeměněný na větší variantu si zachová obsah.

Položený blok kontejneru může mít velikost podle své varianty. Zde má blok 3 krát 9, varianta `big` 6 krát 9 a varianta `wide` 3 krát 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Klíč      | Typ | Výchozí       | Co dělá                                                                                     |
| --------- | --- | ------------- | ------------------------------------------------------------------------------------------- |
| `rows`    | int | hodnota bloku | Řádky této varianty po položení, 1 až 9; jiné hodnoty se na to oříznou s chybovým řádkem    |
| `columns` | int | hodnota bloku | Sloupce této varianty po položení, 1 až 12; jiné hodnoty se na to oříznou s chybovým řádkem |

U varianty bloku se může měnit jen velikost; každý jiný klíč se ohlásí jako neznámý. Varianta bez `container` si nechává velikost bloku a blok bez `container` ji ignoruje s chybovým řádkem. Velikost se čte, když se kontejner položí, otevře, vylepší nebo postaví z neseného předmětu, takže `placesAs` neseného kontejneru musí mít stejnou velikost jako aspoň jedna varianta bloku a varianta se tím předmětem položí, jen když její velikost odpovídá. Vylepšení na variantu se odmítne, když je menší než vylepšovaný kontejner.

**Devět řad krát dvanáct je strop**, což je největší velikost, jakou nabízí Iron Chest, a nejvíc, co obrazovka unese. Balíček, který žádá víc, je oříznut na tuto hodnotu a chybový řádek to oznámí. Jedno upozornění k nejvyššímu: obrazovka s devíti řadami má 276 pixelů a displej 1080 s měřítkem GUI `auto` dává 270, takže se nahoře i dole ořízne o tři pixely; měřítko 3 ji ukáže celou. Iron Chest pojme devět řad, protože dodává vlastní těsnější grafiku; balíček, který chce totéž, může nastavit `guiTexture` a nakreslit si vlastní.

**Obrazovka se kreslí, nedodává se.** Kontejner o devíti sloupcích či méně a šesti řadách či méně používá vanilla obrazovku truhly tak, jak je, takže vypadá přesně jako truhla dané velikosti. Cokoli většího se při kreslení sestaví ze stejného obrázku – horní okraj, řada slotů opakovaná podle potřeby a spodek s hráčovým vlastním inventářem – takže balíček může žádat velikosti, které žádná vanilla obrazovka nepokrývá, aniž by dodával vlastní obrázek. `guiTexture` to všechno přepíše tam, kde balíček chce vlastní vzhled, a pak musí `guiWidth` a `guiHeight` říkat, jak je velký, jinak se použije kreslený obrázek a chybový řádek to oznámí.

**Co blok dělá.** Uchová obsah přes uložení a znovunačtení, při rozbití ho vyhodí, komparátoru odpovídá podle toho, jak je plný, a lze ho přejmenovat v kovadlině jako truhlu. `chestModel` mu navíc dává zvuk otevírání truhly a animaci víka, a `shulkerModel` zvuky krabice shulkeru a její zvedací víko; když jsou oba vypnuté, blok se kreslí z modelu, který uvádí tvůj vlastní `modelBlock`, takže funguje bedna, sud i skříňka.

**Ender kontejner je jedno úložiště na hráče.** Nastavení `ender` na `true` u kontejneru, který už něco obsahuje, nechá ty věci tam, kde byly: předmět je drží mimo dohled a znovu se ukážou, pokud je `ender` `false`; blok je při rozbití upustí. Nic z úložiště nejede s předmětem, takže ender batoh lze upustit, ztratit nebo vyměnit bez jeho obsahu. Bez `enderAutomation` může trychtýř stále vytáhnout, co blok držel před nastavením `ender` na `true`, a komparátor čte tyto zbytky, ne úložiště. S volbou blok pamatuje, kdo ho postavil, a vše, co trychtýř nebo roura přesunou, jde do úložiště toho hráče nebo z něj, stejného, jaké otevírají jeho váčky a ostatní ender bloky.

**Barvení truhly.** List truhly je obyčejná textura, takže ji pixelová mapa dokáže přebarvit bez kreslení jediného pixelu: `extends` ji a dej jí `tint`, pak tu mapu uveď v `chestModel` a jako `texture` modelu.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

Umístěný blok i předmět v ruce čtou tento jeden název, takže si odpovídají. Pokud ho uvedeš jen u jednoho z nich, druhý zůstane vanilla hnědý.

**Barvení krabice shulkeru.** Každá vanilková barva je už list, `minecraft:entity/shulker/shulker_<color>` se šestnácti názvy barviv (`light_blue`, `silver` pro světle šedou), takže šestnáct barev jsou šestnáct souborů kontejnerů, každý uvádí svůj list v `shulkerModel` a jako `texture` modelu. Barva, kterou vanilla nemá, je mapa pixelů, která `extends` `minecraft:textures/entity/shulker/shulker_white` s `tint`, stejně jako se přebarvuje truhla. List patří celému bloku, ne jedné z jeho `variants`. Krabice shulkeru si drží stranu, ke které je otočená, přes uložení, znovunačtení i vylepšení kontejneru; když ji rozbiješ a položíš znovu, je otočená novým směrem, jako ve vanille.

**Předmět s kontejnerem lze nosit.** Dej mu `bauble` a tam, kde je nainstalován Baubles, půjde do onoho slotu a klávesa ho otevře, aniž by sis ho sundal: ve výchozím stavu `V`, přemapovatelná pod Resource Data Pack Loader v ovládání. `B` je to, co Baubles váže na vlastní kartu, takže si klávesu nesdílejí. Opětovným stisknutím, když je nošený kontejner už otevřený, přejdeš na další, který máš na sobě, a po posledním se začne od začátku, takže jsou dosažitelné všechny nošené najednou. Klávesa se objeví, jen když je Baubles přítomen, a vše ostatní u předmětu, pravé kliknutí i jeho inventář, funguje, ať tam je, nebo ne. Baubles nemá vlastní slot pro batoh; `body` a `charm` jsou dva, které batoh obvykle používá.

**Doplňky nošeného předmětu.** Předmět s `container` lze také vyprat, položit jako blok, přejmenovat a nakreslit na nositele. Každé nastavení je volitelné a předmět bez nich se chová jako dřív. Všechna čtyři jsou pro předměty; na bloku se ignorují s chybovým řádkem.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Nastavení   | Typ             | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `washesTo`  | text            | prázdné | Pravé kliknutí na kotel s vodou tímto předmětem ho promění v předmět uvedený zde, `modid:item` nebo `modid:item:meta`, se zachovaným obsahem, názvem a vším ostatním, co je na něm uložené. Voda v kotli klesne o jednu úroveň, jako u kožené zbroje, i v kreativním režimu. Oba předměty potřebují stejné `rows`, `columns` a `ender`, jinak se zapíše chybový řádek a nic se nevypere. Plížení to přeskočí. Prázdné: kotel nedělá nic                                                                                                                                                                                                                                                                                                                                                                                              |
| `placesAs`  | text            | prázdné | Plížení a pravé kliknutí na blok tímto předmětem ho položí jako blok kontejneru uvedený zde, `modid:block`, se vším uvnitř a jeho názvem, a předmět se spotřebuje. Metadata stacku vyberou variantu bloku se stejným číslem. Blok potřebuje `keepContents` (nebo `ender`, pak i předmět potřebuje `ender`) a stejné `rows` a `columns`, jinak se zapíše chybový řádek a předmět se nepoloží. Rozbití toho bloku vrátí tento předmět i s obsahem místo vlastního předmětu bloku. Opotřebení předmětu (`uses`) zůstává v položeném bloku a vrací se s vypadlým předmětem: každé otevření bloku spotřebuje jedno použití, v tvořivém režimu žádné, a na konci platí `wornOut`, kde `break` blok odstraní a nevypadne žádný předmět, jen obsah, který v něm byl. Bez plížení se předmět otevře jako dřív. Prázdné: předmět nejde položit |
| `rename`    | logická hodnota | `false` | `true`: obrazovka předmětu dostane malé tlačítko `Aa` v titulku. Otevře textovou obrazovku; Hotovo pojmenuje předmět (až 35 znaků, jako kovadlina) a obrazovku znovu otevře s novým názvem v titulku, a prázdný název ho smaže. Funguje pro předmět v ruce, nošený ve slotu Baubles nebo v `ender`. Potřebuje tento mód na klientovi; klient bez něj tlačítko nikdy neuvidí. `false`: žádné tlačítko                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornModel` | logická hodnota | `false` | `true`, s nastaveným `bauble`: dokud je předmět nošen ve slotu Baubles, vykreslí se na zádech nositele s vlastním modelem předmětu, pro každého hráče, včetně tebe ve třetí osobě. Vykreslí se jen první takto nošený předmět a nic se nekreslí, dokud je nositel neviditelný. Potřebuje tento mód na klientovi; klient bez něj na zádech nic neuvidí a jinak se nic nemění. `false`: nic se nekreslí                                                                                                                                                                                                                                                                                                                                                                                                                                |

**Tabulka kořisti se plní při prvním použití**, ne když se blok umístí, což ho činí užitečným ve struktuře: kdo ho otevře první, dostane výsledek losování, a stejně ho vylosuje i násypka nebo komparátor, který se k němu dostane dřív. Stejnou tabulku lze použít přes `lootTable` u tvaru otisku nebo pozemku vesnice, takže balíček může tyto bloky umisťovat při generování světa a stejně je zásobit.

**Nosit lze jakýkoli předmět.** `bauble` je také klíč předmětu, nejen kontejneru, takže prsten, amulet nebo talisman kontejner nepotřebuje. Předmět jde do tohoto slotu Baubles a dokud v něm je, `wornEffects` a `wornAttributes` působí na toho, kdo ho nosí. Zbroj nepotřebuje `bauble` vůbec: stejné dva klíče platí, dokud je nošena ve svém vlastním slotu zbroje, a to funguje i bez nainstalovaných Baubles.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

Položka v `wornEffects` bere `potion`, `amplifier`, `ambient` a `showParticles`, které je tady `false`. Nemá `duration`: efekt se udržuje, dokud se předmět nosí, a po sundání vyprchá za jednu až dvě sekundy. Položka v `wornAttributes` bere `attribute`, `amount` a `operation`, kde `0` přičítá, `1` násobí základ a `2` násobí celek, a změna se sundáním předmětu odebere. Není tu `uuid`: změna je pojmenovaná podle předmětu, takže dva stejné nošené předměty sdílejí jednu změnu a nesčítají se. Efekty se čtou jednou za sekundu a atributy ze slotu Baubles také; atribut na předmětu `armor` se použije v okamžiku nasazení a odebere v okamžiku sundání a v popisku se ukáže jako každý atribut zbroje. Nic z toho se neukládá s hráčem. Zbroj držená v ruce nebo dána do špatného slotu příkazem nedělá nic. Mob nosící zbroj dostane atributy, ale ne efekty. Sundání bonusu ke zdraví sníží zdraví nositele na nové maximum. Typy slotů Curios, které může přidat moderní balíček, tu nemají obdobu, protože sloty Baubles jsou pevné, takže se složka `curioslots` v této verzi nečte.

### Vylepšení kontejneru

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Nošený kontejnerový předmět se vylepšuje cestou názvů předmětů:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Nastavení      | Typ            | Výchozí  | Co dělá                                                                                                                                                                                                           |
| -------------- | -------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | seznam objektů | žádný    | Změny, které tento předmět umí provést, každá jako `fromBlock` a `toBlock`. Použije se první záznam, jehož `fromBlock` sedí                                                                                       |
| `fromBlock`    | text           | žádný    | Blok kontejneru, na který předmět působí                                                                                                                                                                          |
| `toBlock`      | text           | žádný    | Blok kontejneru, ve který se promění. Musí mít alespoň tolik slotů                                                                                                                                                |
| `fromItem`     | text           | žádný    | Nošený kontejnerový předmět, na který cesta působí, jako název předmětu s volitelným metadatem, například `mypack:backpack:0`. Použij ho s `toItem` místo `fromBlock` a `toBlock`                                 |
| `toItem`       | text           | žádný    | Předmět kontejneru, na který se promění, zapsaný stejně. Musí mít alespoň tolik slotů                                                                                                                             |
| `consume`      | boolean        | `true`   | `true`: spotřebuje při každém vylepšení jeden předmět. `false`: žádný. Hráč v kreativním režimu žádný nespotřebuje                                                                                                |
| `unopenedLoot` | text           | `refuse` | Co dělat s kontejnerem, jehož kořist se ještě nevygenerovala. `refuse` požádá hráče, aby ho nejdřív otevřel; `carry` přenese čekající tabulku kořisti, takže se vygeneruje při prvním otevření většího kontejneru |

Každý záznam v `paths` může navíc nastavit tyto hodnoty, které určují, jak se obsah přesouvá.

| Nastavení cesty | Typ         | Výchozí     | Co dělá                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------- | ----------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`   | text        | prázdné     | Postup, který musí hráč získat, aby mohl tuto cestu použít. Bez něj to akční lišta řekne a předmět se ponechá                                                                                                                                                                                                                                                                           |
| `gate`          | název brány | prázdné     | [Brána](06-the-world-2.md#brány), která musí být otevřená, aby hráč tuto cestu mohl použít. Zavřená brána ho odmítne a předmět si ponechá                                                                                                                                                                                                                                               |
| `contents`      | text        | `container` | Co cesta přesouvá. `container` je změna mezi dvěma kontejnery tohoto načítače; `slots` přesouvá předměty přes inventář, takže funguje s jakýmkoli úložným blokem z jakéhokoli modu; `nbt` ponechává uložená data bloku beze změny, pro dva bloky, které ukládají stejně. Pravidlo o slotech u `toBlock` platí pro `container` a pro `slots`, pokud není `fewerSlots` nastaveno na `fit` |
| `linked`        | text        | `refuse`    | U cesty `slots` určuje, co dělat s dvojitou truhlou nebo jiným blokem, který sdílí úložiště s dalším. `refuse` ji odmítne; `half` vylepší jen blok, na který se kliklo. Cesta `nbt` ji odmítne vždy                                                                                                                                                                                     |
| `fewerSlots`    | text        | `refuse`    | U cesty `slots` určuje, zda je povolen cíl s menším počtem slotů, než kolik ukazuje starý blok. `refuse` ho odmítne; `fit` uloží předměty do slotů, které jsou k dispozici, a stále odmítne, pokud se nevejdou všechny                                                                                                                                                                  |
| `strict`        | boolean     | `true`      | U cesty `slots`: `true` odmítne to, co nelze přesunout přesně: tekutinu, včetně paliva, které blok drží jen v uložených datech, a blok, jehož sloty ukazují jiné předměty, než jaké ukládá. `false` přesune, co sloty ukazují                                                                                                                                                           |
| `state`         | text        | `carry`     | U cesty `slots` nebo `nbt` určuje stav nového bloku. `carry` převezme směr, osu, otočení a zaplavení starého bloku tam, kde je nový má; `named` mu dá stav zapsaný v `toBlock`, kde číslo za názvem jsou metadata, jako v `mypack:iron_chest:2`. `toBlock` s číslem se vždy bere tak, jak je zapsán                                                                                     |

**Co se přenese.** Každý předmět zůstane na svém čísle slotu spolu se směrem, vlastním jménem a zámkem. Cíl s více sloupci zobrazí stejné předměty v jiném uspořádání, protože sloty se počítají zleva doprava a shora dolů. Tabulka kořisti nastavená na cíli se u kontejneru, který už má obsah, ignoruje.

**Jak ho držet.** Drž předmět v hlavní ruce a klikni pravým tlačítkem na kontejner. Předmět v druhé ruce funguje jen při plížení s prázdnou hlavní rukou.

**Vylepšení nošeného kontejneru.** `fromItem` a `toItem` vytvoří cestu pro nošený kontejnerový předmět místo položeného bloku, zapsanou jako název předmětu a volitelné metadatum, například `mypack:backpack:1`. Drž vylepšení v hlavní ruce a kontejnerový předmět ve vedlejší, nebo ho měj nasazený ve slotu Baubles, a klikni pravým tlačítkem. Miř pryč od jakéhokoli bloku kontejneru, který si klik vezme pro sebe. Dokud se vylepšení nabíjí, místo něj se otevře kontejner ve vedlejší ruce. Předmět se změní na místě a zachová svůj obsah, název a kouzla. Odmítne, pokud má cíl méně slotů nebo je kontejner otevřený. Cesta nastavuje buď `fromBlock` a `toBlock`, nebo `fromItem` a `toItem`.

Pracovní stůl může provést stejné vylepšení bez kódu: tvarovaný recept starého kontejneru a sady dá nový a přenos na tom receptu zachová data starého stacku, včetně jeho obsahu, na výsledku:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Kdy odmítne.** Předmět zůstane u tebe a akční lišta řekne proč: špatný kontejner, menší cíl, někdo jiný ho má otevřený, kořist se ještě nevygenerovala nebo místo, které hráč nesmí měnit. Obyčejné truhly z vanilly a úložiště jiných módů se otevřou jako obvykle.

**Jiné úložiště.** Cesta `slots` vyndá předměty přes inventář a vloží je do nového bloku, takže starý blok může být vanilla truhla, sud nebo úložiště z jiného modu, a nový také. Cesta `nbt` přenese uložená data tak, jak jsou. To je bezpečné jen mezi dvěma bloky, které ukládají stejně, proto vylepšení nový blok nejdřív vyzkouší a odmítne, pokud by neudržel to, co dostal. Klíče, které na cestě nic nedělají, log pojmenuje: `linked`, `fewerSlots`, `strict` a `state` u cesty `container`, `linked` a `fewerSlots` u cesty `nbt`.

**Co vidí hráč.** Odmítnutí se zobrazí na liště akcí a předmět zůstane zachován: „Ten kontejner má někdo otevřený“, „Tento úložný prostor sdílejí dva bloky“ u dvojité truhly bez `linked: half` a „Něco uvnitř nelze přesunout“. Poslední platí pro přísnou cestu, která narazí na tekutinu, pro blok, jehož obsah nelze celý vyndat nebo vrátit, a pro cíl, který nemůže pojmout to, co v něm bylo. Kontejner, jehož kořist se ještě nevygenerovala, se odmítne na každé cestě, pokud není `unopenedLoot` nastaveno na `carry`. Přenesení čekající tabulky vyžaduje cíl, který tabulku kořisti také drží, a u cesty `slots` blok, který zatím neobsahuje žádné předměty.

**Co říká log.** Při načítání předmětů log pojmenuje cestu, která nikdy nemůže fungovat: `fromBlock` nebo `toBlock`, který není kontejner (u cesty `container`), blok, který se mění sám na sebe, `toBlock` s méně sloty (mezi kontejnery tohoto načítače), blok, který nic neobsahuje, blok, který jsou dva bloky, a proto nikdy nefunguje, a neznámý blok, kvůli kterému se záznam přeskočí. Cesta bez `fromBlock` nebo bez `toBlock` se přeskočí.

## Zvony

*bloky*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

A jeho blockstate, `assets/mypack/blockstates/village_bell.json`:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Nastavení       | Typ         | Výchozí                      | Co dělá                                                                                                                                                        |
| --------------- | ----------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | boolean     | `true`                       | `true` kreslí houpající se část z vlastního souboru modelu a houpe jí, když zvon zazvoní. `false` nakreslí celý zvon z modelů blockstate, bez jakékoli animace |
| `sound`         | název zvuku | `minecraft:block.note.bell`  | Přehraje se, když zvon zazvoní. Prázdná hodnota zvoní tiše                                                                                                     |
| `resonateSound` | název zvuku | `minecraft:block.note.chime` | Přehraje se, když zvon rezonuje, protože jsou poblíž nájezdníci. Prázdná hodnota rezonuje tiše                                                                 |

**Visí tak, jak visí herní zvon od verze 1.14.** Umístěn na vrch bloku stojí na zemi, otočený tak, jak se díváš; pod blokem visí ze stropu; u zdi visí z této zdi a mezi dvěma zdmi, když je pevná i protější strana. Vypadne, když zmizí to, co ho drží, a zvon mezi dvěma zdmi se stane zvonem na jedné zdi, když jedna z nich zmizí. Jeho hitbox sleduje ten vanilla pro každý ze čtyř případů, takže se `bounds` nečte.

**Co ho rozezvučí.** Použití na boku těla, pod trámem: u zvonu na zemi na dvou stěnách, přes které trám vede, u zvonu na zdi na dvou stěnách vedle zdi, u zvonu u stropu na libovolné straně. Vršek, spodek a cokoli nad tělem nedělají nic. Redstonový signál ho rozezvučí jednou při zapnutí a šíp, sněhová koule nebo jakýkoli jiný projektil ho rozezvučí, když zasáhne stranu, kterou by mohla zasáhnout ruka. Tělo se rozhoupe pryč od strany, na které bylo zasaženo, po dobu dvou a půl sekundy; redstonem se rozhoupe ve směru, kterým zvon směřuje.

**Co zvonění způsobí.** Vesničané do 32 bloků ho uslyší a na patnáct sekund se schovají dovnitř, k nejbližším dveřím, které jejich vesnice zná. Když je nájezdník do 32 bloků, zvon rezonuje čtvrt sekundy po zazvonění a o dvě sekundy později každý nájezdník do 48 bloků na tři sekundy zazáří, s barevnými částicemi vedle zvonu na straně, na které ten který stojí. Nájezdník je cokoli, co poslal [nájezd](08-game-modes.md#nájezdy), a vanilla illageři a čarodějnice. Zvon tohoto typu je pro každý nájezd vesnický zvon: zazvoní při příchodu každé vlny, aniž by byl uveden v `bell` nájezdu.

**Modely.** Zvon nemá vlastnost `blocks`, takže jeho blockstate je klíčován podle `facing` a `attachment`. Se `swing` nastaveným na `true` tyto modely kreslí jen rám a houpající se část je jedna další položka s názvem `body`, modelovaná v prostoru bloku tam, kde klidně visí; naklání se kolem bodu půl bloku dovnitř a tři čtvrtě bloku nahoru, stejně jako ten vanilla. Položka `inventory` je předmět, rám i tělo dohromady. Při `swing` nastaveném na `false` položka `body` neexistuje a čtyři modely rámu kreslí i zvon.

**Houpání kreslí klient.** Zazvonění se k hráčům dostane jako událost bloku, takže dedikovaný server rozhoupe zvon všem, kdo mají tento mód, a hráč bez něj zvon jen slyší. Zvuky, rezonance i záře se dějí na serveru.

## Průchody

*bloky*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Severní brána", "Starý mlýn", "Kapradinová kotlina"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Nastavení          | Typ                    | Výchozí                           | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | ---------------------- | --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | název zvuku            | `minecraft:block.beacon.activate` | Přehraje se u průchodu, když si ho hráč přidá do seznamu. Prázdné nepřehraje nic                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `travelSound`      | název zvuku            | `minecraft:block.portal.travel`   | Přehraje se na obou koncích cesty. Prázdné nepřehraje nic                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `names`            | seznam textů           | prázdný                           | Jména pro umístěné průchody. Každý si podle své pozice vezme ze seznamu jedno jméno, vždy stejné, pokud nedostal jméno jinak. Se seznamem o jednom jménu se jmenují všechny                                                                                                                                                                                                                                                                                                                         |
| `allow`            | seznam ID dimenzí      | prázdný                           | Jediné dimenze, kde tento průchod funguje a jejichž průchody vypisuje. Prázdné povoluje každou dimenzi                                                                                                                                                                                                                                                                                                                                                                                              |
| `deny`             | seznam ID dimenzí      | prázdný                           | Dimenze, kde tento průchod nefunguje a jejichž průchody nevypisuje. Má přednost před `allow`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `crossDimension`   | pravda nebo nepravda   | `true`                            | `true`: nabídka vypisuje průchody ve všech dimenzích. `false`: nabídka vypisuje jen průchody ve stejné dimenzi                                                                                                                                                                                                                                                                                                                                                                                      |
| `gate`             | název brány            | prázdné                           | [Brána](06-the-world-2.md#brány), kterou musí hráč otevřít, aby tento průchod aktivoval, otevřel jeho nabídku a cestoval k němu. Bez ní se zastávka ukáže jako zamčená. Uveď stejnou bránu u všech průchodů jedné sítě, aby se zamkla celá síť. Prázdné nežádá žádnou                                                                                                                                                                                                                               |
| `network`          | text                   | prázdné                           | Skupina, do které tento průchod patří. Průchod vypisuje a cestuje jen k průchodům vlastní sítě a nabídka ostatní vynechá. Prázdné je sdílená výchozí síť                                                                                                                                                                                                                                                                                                                                            |
| `global`           | pravda, nepravda, text | `false`                           | S `true` vidí tento průchod v nabídce každý hráč, aniž by ho aktivoval. Při `"toggle"` si průchod drží vlastní `scope` a jeho postavitel nebo operátor ho může z nabídky přepnout na globální a zpět, viz Přepnutí rozsahu. Jinak hráč vidí jen ty, které aktivoval                                                                                                                                                                                                                                 |
| `scope`            | text                   | `player`                          | Kdo sdílí zastávky: `player` vede seznam pro každého hráče, `team` sdílí, co aktivuje kterýkoli člen, s celým týmem (tým je strana ze složky `<namespace>/teams` balíčku; hráči se k ní připojí tím, že jsou uvedeni v jejím `players`, příkazem `/rdpl team join <název>`, pokud strana nenastaví `joinable` na false, samotným `/rdpl team join` k nejmenší straně s `balance` nebo losem `picks`, viz [Týmy](08-game-modes.md#kdo-se-připojí)), `global` jako výše. Bez týmu platí osobní seznam |
| `tall`             | pravda nebo nepravda   | `false`                           | `true`: dva bloky vysoký jako dveře. `false`: jeden blok vysoký. Viz [Výška a natočení](#výška-a-natočení)                                                                                                                                                                                                                                                                                                                                                                                          |
| `facing`           | pravda nebo nepravda   | `false`                           | `true`: otočí se k hráči, který ho staví, a cestující přicházejí z této strany. `false`: nenatáčí se a cestující přicházejí bez ohledu na jeho stranu. Viz [Výška a natočení](#výška-a-natočení)                                                                                                                                                                                                                                                                                                    |
| `activateParticle` | název částice          | prázdné                           | Částice zobrazené u průchodu, když si ho hráč přidá do seznamu, například `minecraft:portal`. Prázdné nezobrazí žádné                                                                                                                                                                                                                                                                                                                                                                               |
| `travelParticle`   | název částice          | prázdné                           | Částice zobrazené tam, kde hráč odchází, a tam, kde přichází. Prázdné nezobrazí žádné                                                                                                                                                                                                                                                                                                                                                                                                               |
| `carry`            | objekt                 | žádný                             | Co hráče doprovází. Viz [Přenášení](#přenášení)                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `cost`             | objekt                 | zdarma                            | Kolik cesta stojí, viz tabulky níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `menu`             | objekt                 | viz [Nabídka](#nabídka)           | Výchozí řazení nabídky a ikony jejích tlačítek, viz tabulka nabídky níže                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Náklady

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

Objekt `cost` obsahuje jednu položku pro každý druh ceny, všechny nepovinné. Když chybí všechny, cesta je zdarma.

| Část       | Bere                                                         | Když hráči něco chybí                |
| ---------- | ------------------------------------------------------------ | ------------------------------------ |
| `xp`       | Úrovně zkušeností, s `points` body                           | Cesta se odmítne                     |
| `item`     | Předměty určené `id`, z hlavního inventáře                   | Cesta se odmítne                     |
| `health`   | Půlsrdce, hráče nikdy nesníží pod jedno                      | Vezme, co zbývá, nikdy neodmítne     |
| `hunger`   | Body jídla                                                   | Vezme, co zbývá, nikdy neodmítne     |
| `cooldown` | Prosté číslo, sekundy mezi cestami, pro každého hráče zvlášť | Cesta se odmítne, dokud čas neuplyne |

| Klíč        | Typ                  | Výchozí     | Co dělá                                                                                                                                      |
| ----------- | -------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | celé číslo           | `0`         | Pevná cena každé cesty                                                                                                                       |
| `perBlocks` | celé číslo           | `0`         | Přičte jedničku za každých započatých `perBlocks` bloků vzdálenosti. `0` nepřičítá nic. U cesty mezi dimenzemi se vzdálenost počítá jako `0` |
| `dimension` | celé číslo           | `0`         | Přičte se, když cesta překračuje dimenze                                                                                                     |
| `max`       | celé číslo           | `0`         | Nejvyšší cena této části. `0` znamená bez omezení                                                                                            |
| `points`    | pravda nebo nepravda | `false`     | Jen u `xp`. `true`: cena je v bodech zkušeností. `false`: cena je v úrovních                                                                 |
| `id`        | název předmětu       | prázdné     | Jen u `item`. Registrační název předmětu, kterým se platí                                                                                    |
| `from`      | text                 | `inventory` | jen pro `item`. `inventory` bere z hlavního inventáře. `ender` bere navíc z ender truhly hráče a z ender úložných bloků, které vlastní       |

**Čekání.** Čekání začíná příchodem hráče. Ukládá se na hráči jako herní čas, od kterého je další cesta povolena, takže přežije restart, a popisek každé zastávky ukazuje zbývající sekundy. `/rdplserver portway cooldown` ho nastaví nebo smaže.

### Použití průchodu

**Použití.** Pravý klik na průchod přidá zastávku (dimenzi a pozici) do vlastního seznamu hráče, který se ukládá na hráči. Už známá zastávka to oznámí. Pak se otevře nabídka cesty. Hráč, který neotevřel bránu `gate` průchodu nebo který stojí v dimenzi, již průchod vylučuje, se to dozví a nabídka zůstane zavřená.

**Přepnutí rozsahu.** U průchodu s `"global": "toggle"` přepíná tlačítko rozsahu dole v nabídce tento jeden průchod mezi jeho vlastním `scope` (`player` nebo `team`) a globálním rozsahem. Tlačítko vidí jen hráč, který průchod postavil, a operátoři; průchod, který nepostavil žádný hráč, například ten z generování světa, ze šablony struktury nebo z `/setblock`, patří jen operátorům. Server ověřuje každé kliknutí. Přepnutí je zdarma a nemá žádnou prodlevu. Seznamy si zachovají, co se naučily, nekopírují se ani nemažou, a přepnutí zpět odstraní průchod z globálního seznamu. Omezení `allow`, `deny` a `crossDimension`, `network`, brána a cena platí pro zastávku jako dřív. Volba se ukládá s blokovým objektem průchodu a nepřenáší se se svým předmětem, když spadne. Hodnota `"toggle"` se ignoruje s varováním u předmětu průchodu a u průchodu, jehož `scope` je už `global`.

### Názvy zastávek

**Jména.** Průchod ukazuje první z těchto věcí, kterou má: vlastní jméno, jméno z `names`, nebo svou dimenzi a pozici. Vlastní jméno má, když byl předmět před umístěním pojmenován na kovadlině, nebo když šablona struktury či `/setblock` dá jeho blokovému objektu řetězec `Name`. Jméno z `names` se nikdy neukládá, takže úprava seznamu přejmenuje už umístěné průchody. Obrazovka pro přejmenování neexistuje.

**Zástupné znaky a dvojníci.** Jméno z `names` může obsahovat `{biome}`, které se změní na název biomu, ve kterém průchod stojí, například `Dark Forest`. Když mají dvě zastávky v nabídce hráče stejné jméno, každá za ním ukáže svou pozici, například `Severní brána (12, 64, -30)`, a také dimenzi, pokud jsou v různých dimenzích.

### Nabídka

**Nabídka.** Vypíše zastávky hráče, vlastní, globální a týmové zastávky jako jeden seznam, v pořadí, které hráč zvolil tlačítkem řazení: nejbližší (nejdřív aktuální dimenze, od nejbližší, pak ostatní dimenze podle ID), podle názvu A až Z (nepojmenované zastávky až na konci, podle pozice), nebo nejnověji nalezené (zastávky nalezené před touto verzí až na konci). Zastávky, které vylučuje `allow`, `deny` nebo `crossDimension`, se vynechají, stejně jako zastávky jiné `network`. Zastávka, jejíž `gate` nebo jejíž dimenzi zavírá [brána](06-the-world-2.md#brány), kterou hráč neotevřel, se ukáže jako bariéra označená jako zamčená a její výběr zobrazí odmítnutí. Popisek každé zastávky uvádí, kolik by cesta tomuto hráči stála, a zbývající sekundy čekání.

**Stránky a zapomínání.** Každá stránka ukazuje 45 zastávek. Dolní řádek obsahuje šipku na předchozí stránku, tlačítko řazení, číslo stránky, šipku na další stránku a u průchodu s `"global": "toggle"` tlačítko rozsahu, a to ve sloupcích, které jim dává `slots`. Kliknutí na tlačítko řazení přepne na další pořadí; jeho popisek ukazuje aktuální pořadí a to, které kliknutí vybere. Volba hráče se ukládá u hráče a zůstane zachována i po novém přihlášení, smrti a změně dimenze; dokud si žádnou nevybere, rozhoduje `order` z nabídky. Klik se Shiftem na zastávku z vlastního seznamu hráče ji nechá hráče zapomenout. Globální zastávky a průchod, u kterého hráč stojí, ho ignorují. Počet zastávek není omezen; nabídka přidává stránky podle potřeby.

**Hledání.** Pole vpravo nahoře v nabídce filtruje seznam, jak hráč píše, podle názvu zastávky, u zastávky bez jména podle dimenze a pozice, bez ohledu na velikost písmen. Prázdné pole ukáže všechny zastávky. Nové hledání se vrátí na první stránku a zachová zvolené řazení. Pravý klik na pole ho vymaže. Hledání se neukládá.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Klíč     | Typ            | Výchozí               | Co dělá                                                                                                                               |
| -------- | -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| order    | text           | `nearest`             | Řazení, které hráč vidí, dokud si nějaké nevybere: `nearest`, `name` nebo `newest`                                                    |
| previous | název předmětu | `minecraft:arrow`     | Ikona tlačítka předchozí stránky                                                                                                      |
| next     | název předmětu | `minecraft:arrow`     | Ikona tlačítka další stránky                                                                                                          |
| page     | název předmětu | `minecraft:paper`     | Ikona čísla stránky                                                                                                                   |
| sort     | název předmětu | `minecraft:compass`   | Ikona tlačítka řazení                                                                                                                 |
| locked   | název předmětu | `minecraft:barrier`   | Ikona zastávky, kterou hráč neodemkl                                                                                                  |
| scope    | název předmětu | `minecraft:ender_eye` | Ikona tlačítka rozsahu, zobrazí se jen u průchodu s `"global": "toggle"`                                                              |
| slots    | objekt         | viz níže              | Sloupec dolního řádku, 0 až 8, každého tlačítka podle klíčů `previous`, `sort`, `page`, `next` a `scope`. Výchozí jsou 0, 2, 4, 8 a 6 |

Funguje libovolný předmět, včetně předmětů balíčku. ID, které není předmět, se jednou zapíše do logu a zobrazí se výchozí hodnota. Nabídka tyto hodnoty převezme z průchodu nebo cestovního předmětu, který ji otevřel.

**Sloty.** Každé tlačítko si na každé stránce drží svůj sloupec, a tlačítko, které zrovna nejde použít, například šipka na předchozí stránku na první stránce, nechá svůj sloupec prázdný. Sloupec, který není celé číslo od 0 do 8, se zapíše do logu a tlačítko použije výchozí hodnotu. Tlačítka si berou sloupce v pořadí previous, sort, page, next, scope. Když je sloupec tlačítka už obsazený, přesune se na svůj výchozí sloupec, je-li volný, jinak na první volný sloupec zleva, a přesun se zapíše do logu. Tlačítko rozsahu se počítá jen u průchodu s `"global": "toggle"`.

**Cesta.** Výběr zastávky přenese hráče na volné místo o výšce dvou bloků vedle cílového průchodu: nejdřív ze strany, na kterou je natočený, má-li `facing`, pak z ostatních stran, pak nahoře (u `tall` o dva bloky výš), nakonec na nejbližším volném místě. Jezdec se sesedne a hráč přichází bez pádové vzdálenosti a bez hybnosti. Zvuk cesty a `travelParticle` zazní a zobrazí se na obou koncích. Cena se zkontroluje před cestou a strhne se až po příchodu hráče. Hráči v kreativním nebo diváckém režimu nic neplatí a na nic nečekají. Pokud cílový blok zmizel, už není průchod, nebo jeho dimenze už neexistuje, zastávka se ze seznamu odebere a hráč se to dozví.

**Ve strukturách.** Průchod má blokový objekt, který uchovává jeho jméno a u průchodu s `"toggle"` také přepnutý rozsah (`Global`) a jeho postavitele (`Placer`), takže průchod uložený v šabloně struktury `.nbt` (mapy struktur, části vesnic, umístěné struktury) funguje stejně jako ten, který postaví hráč. Průchod umístěný ze šablony si zachová uložený rozsah, ale ne svého postavitele, takže ho mohou přepnout jen operátoři. Globální průchod se připojí ke sdílenému seznamu, když se načte nebo aktivuje, a opustí ho, když se rozbije.

### Přenášení

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Klíč             | Typ                  | Výchozí | Co dělá                                                                                                                |
| ---------------- | -------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------- |
| `mount`          | pravda nebo nepravda | `false` | `true`: zvíře, které hráč řídí, cestuje s ním a hráč je na něj znovu posazen. `false`: zvíře zůstane                   |
| `leashed`        | pravda nebo nepravda | `false` | `true`: moby do 10 bloků uvázaní na vodítku k hráči cestují s ním a jsou znovu uvázáni. `false`: uvázaní moby zůstanou |
| `pets`           | pravda nebo nepravda | `false` | `true`: ochočená zvířata hráče, která nesedí a nejsou uvázaná, cestují s ním. `false`: zůstanou                        |
| `crossDimension` | pravda nebo nepravda | `true`  | `true`: nošené věci cestují i mezi dimenzemi. `false`: mezi dimenzemi se nic nepřenáší                                 |

Každá cesta hráče sesadí a cokoli dalšího, co na něm jede, zůstane pozadu.

### Výška a natočení

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` dá průchodu výšku dvou bloků jako u dveří. K umístění je potřeba místo nad ním, umístí se obě poloviny a rozbití kterékoli odebere obě a upustí jediný průchod. Zastávkou je spodní polovina a použití horní je totéž jako použití spodní. `facing` ho otočí k hráči, který ho staví, otáčí a zrcadlí ho spolu se šablonou struktury a cestující nechá přicházet z té strany, na kterou se dívá, s pohledem tím směrem.

Blok drží natočení a polovinu v metadatech, takže s kteroukoli z voleb zabere jedinou variantu a další ve `variants` se ignorují. Jeho blockstate je jako obvykle klíčovaný podle `blocks`, k tomu `facing` (`north`, `east`, `south`, `west`), kde se natáčí, a `half` (`lower`, `upper`), kde je vysoký. Šablona struktury obsahuje obě poloviny vysokého průchodu, stejně jako u dveří. Pokud balíček přináší vlastní blockstate pro vysoký průchod, potřebuje v něm pro předmět i variantu `inventory`, protože předmět používá právě ji a RDPL z blockstatu balíčku žádný model předmětu neodvozuje.

### Cestovní předměty

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Klíč      | Typ                  | Výchozí | Co dělá                                                                                                        |
| --------- | -------------------- | ------- | -------------------------------------------------------------------------------------------------------------- |
| `consume` | pravda nebo nepravda | `false` | `true`: po příchodu hráče se jeden předmět spotřebuje. Kreativní režim ho ponechá. `false`: předmět se zachová |
| `bind`    | true nebo false      | `false` | `true`: předmět se naváže na jeden průchod místo otevření nabídky. `false`: předmět otevře nabídku             |

Objekt `portway` přebírá i klíče průchodu jako bloku, které platí pro cestu: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` a `travelParticle`. Bez `bind` použití předmětu otevře nabídku se všemi zastávkami jeho sítě. Není žádný průchod, u kterého by se stálo, takže nic není označeno jako tady a vzdálenosti se počítají od hráče. Nabídka se zavře, jakmile předmět opustí tu ruku. S `bind` ho hráč ve skrčení použije na průchod své sítě, který zná, nebo na globální, a jehož `gate` otevřel, a tím ho naváže; popisek ukáže jeho jméno. Použití ve vzduchu pak cestuje k navázanému průchodu se všemi kontrolami nabídky. Nenavázaný předmět to řekne. Pokud navázaný průchod zmizel, vazba se smaže a zastávka se zapomene.

## Modely, stavy bloků a textury

*bloky a předměty*

Definice bloku nebo předmětu ho zaregistruje. To, jak *vypadá*, je pořád obyčejná sada souborů s prostředky, ve stejných složkách a ve stejném formátu, který už Minecraft používá, pod tvým vlastním namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Pojmenování variant

*modely, stavy bloků a textury*

Každý blok s více než jednou variantou dostane vlastnost zvanou `blocks`, jejíž hodnoty jsou názvy variant z definice. Soubor bloku, který registruje `ruby_ore` a `deep_ruby_ore`, tedy potřebuje blockstate s těmito dvěma variantami:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Blok s jedinou variantou si vlastnost `blocks` také ponechává, takže jeho klíč je stále `blocks=<name>`, ale jen u typů, které tuto vlastnost vůbec mají. Dvanáct typů vydá celá svá metadata na svůj tvar, drží jednu variantu a vlastnost `blocks` nenesou, takže se klíčují jen podle vlastních vlastností. Které jsou které, říká [Stavy bloků podle typu](#stavy-bloků-podle-typu).

Tam, kde má blok vlastní vlastnosti, spojují se čárkami v pořadí, v jakém je stav uvádí: `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Blok schodů nemá vlastnost `blocks`, takže se klíčuje jako `facing=east,half=bottom,shape=straight` a nic víc. Dvě vlastnosti se vynechávají záměrně: vlastní variantní vlastnost zdi a `check_decay` a `decayable` u listí, takže listí potřebuje jen `blocks=ruby_leaves`. Praporec nemá žádnou variantní vlastnost a klíčuje se `rotation=0` až `15` ve stoje, nebo `facing=north` na zdi, což pokrývají [Praporce](#praporce).

### Stavy bloků podle typu

*modely, stavy bloků a textury*

O tom, co musí soubor blockstate obsahovat, rozhodují dvě věci: zda typ nese vlastnost `blocks` a jaké má vlastní vlastnosti.

| Typ                       | Registruje                                      | Vlastnosti blockstate                                                                                                           | Varianty |
| ------------------------- | ----------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- | -------- |
| `basic`, `ore`, `falling` | jeden blok                                      | `blocks`                                                                                                                        | 16       |
| `container`               | jeden blok                                      | `blocks`                                                                                                                        | 16       |
| `flower`                  | jeden blok                                      | `blocks`                                                                                                                        | 16       |
| `portal`                  | jeden blok                                      | `blocks`                                                                                                                        | 16       |
| `portway`                 | jeden blok                                      | `blocks`, a pokud blok nastavuje `facing`, také `facing`; pokud nastavuje `tall`, také `half` (`lower`, `upper`)                | 1        |
| `fence`, `pane`           | jeden blok                                      | `blocks`, `north`, `east`, `south`, `west`                                                                                      | 16       |
| `wall`                    | jeden blok                                      | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                | 16       |
| `slab`                    | dva, `<name>` a `<name>_double`                 | půlblok `blocks` a `half`; dvojitý jen `blocks`                                                                                 | 8        |
| `log`, `pillar`           | jeden blok                                      | `blocks`, `axis`, což je `x`, `y`, `z` nebo `none`                                                                              | 4        |
| `carpet`                  | jeden blok                                      | `blocks`; model je vanilkový `block/carpet`, s texturou jako `wool`                                                             | 16       |
| `leaves`                  | jeden blok                                      | `blocks`                                                                                                                        | 4        |
| `stairs`                  | jeden blok                                      | `facing`, `half`, `shape`                                                                                                       | 1        |
| `door`                    | jeden blok                                      | `facing`, `half`, `hinge`, `open`                                                                                               | 1        |
| `trapdoor`                | jeden blok                                      | `facing`, `half`, `open`                                                                                                        | 1        |
| `fence_gate`              | jeden blok                                      | `facing`, `in_wall`, `open`                                                                                                     | 1        |
| `banner`                  | dva, `<name>` a `<name>_wall`                   | stojící `rotation`, `0` až `15`; ten na zdi `facing`                                                                            | 1        |
| `ladder`, `torch`         | jeden blok                                      | `facing`, a pochodeň přidává `up` ke čtyřem zdem                                                                                | 1        |
| `bell`                    | jeden blok                                      | `facing` a `attachment`, což je `floor`, `ceiling`, `single_wall` nebo `double_wall`, plus položka `body` pro houpající se část | 1        |
| `crop`                    | jeden blok                                      | `age`, vždy `0` až `7`, ať `maxAge` říká cokoli                                                                                 | 1        |
| `crop` s `tall`           | `<name>` a `<name>_part1` až `_part<parts - 1>` | `age`, vždy `0` až `7`, na každém bloku                                                                                         | 1        |
| `flower` s `tall`         | `<name>` a `<name>_part1` až `_part<parts - 1>` | `blocks` na každém bloku                                                                                                        | 16       |
| `cane`                    | jeden blok                                      | `age`, `0` až `15`                                                                                                              | 1        |
| `sapling`                 | jeden blok                                      | `stage`, `0` až o jedna méně než `stages`                                                                                       | 1        |
| `vine`                    | jeden blok                                      | `up`, `north`, `east`, `south`, `west`, a jen multipart                                                                         | 1        |

Čtyři vlastnosti se vynechávají za tebe, takže klíče piš bez nich: `powered` u dveří a branek, `variant` u zdí a `check_decay` a `decayable` u listí.

Plodina si ponechává osm vanilla hodnot `age`, ať je `maxAge` jakékoli, protože `maxAge` rozhoduje jen o tom, jak daleko vyroste, takže její blockstate vždy zapisuje `age=0` až `age=7`. Stejné pravidlo platí pro části vysoké plodiny: každý `<name>_part1`, `<name>_part2` a tak dále má vlastní blockstate s `age=0` až `age=7` a modely pojmenované `<name>_part<n>_stage<age>`. Viz [Vysoké rostliny](#vysoké-rostliny).

Dva typy registrují druhý blok. `<name>_double` u půlbloku potřebuje vlastní blockstate, klíčovaný podle `blocks` bez `half`, a nikdy nedostane vlastní předmět. `<name>_wall` u praporce pokrývají [Praporce](#praporce).

**Vine je jediný typ, který nemůže použít formát Forge**, protože `forge_marker` nepodporuje multipart, takže jeho blockstate je obyčejný vanilla seznam `multipart` s texturou zapečenou v modelu.

**Formát Forge je kratší a používá ho ukázkový balíček.** Vanilla blockstate vypisuje každou kombinaci jako samostatný klíč, což je u schodů čtyřicet klíčů. S `"forge_marker": 1` soubor uvádí každou vlastnost jednou a hra je kombinuje, takže stejných čtyřicet stavů je jedenáct položek:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` se slučuje do každé položky, holý název modelu, například `stairs`, znamená `minecraft:block/stairs` a `inventory` je model, který používá předmět v ruce. Tři nadřazené modely schodů, `stairs`, `inner_stairs` a `outer_stairs`, přijímají textury `bottom`, `top` a `side`.

**Propojující se typy přidávají podmodel pro každou stranu.** Plot, tabule nebo zeď mají jednu hodnotu boolean pro každý směr a `true` přilepí na sloupek další model, místo aby ho nahradil:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

Nadřazené modely jsou `fence_post` a `fence_side` s `texture`; `wall_post` a `wall_side` s `wall`, plus `block` pro případ bez sloupku; a `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` a `pane_noside_alt` s `pane` a `edge`. Každý z nich chce `"uvlock": true`.

Ostatní mají jediný nadřazený model. `cube_all` přijímá `all` a chce ho blok typu `basic`, `ore`, `falling` nebo `leaves`. `cube_column` přijímá `end` a `side`, což je `log`, otočený podle `axis`. `cross` přijímá `cross` a chce ho `flower`, `cane` nebo `sapling`; `crop` používá vlastní modely pro jednotlivé fáze. Půlblok potřebuje dva vlastní modely, spodní a horní polovinu, protože se kreslí jako tvar, ne jako krychle.

**Ukázkový balíček je praktická reference.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) obsahuje definici, blockstate a modely pro každý typ z tabulky výše, ve formátu vanilla i Forge, takže tvar, který není zřejmý, je rychlejší zkopírovat, než ho vymýšlet.

### Modely předmětů

*modely, stavy bloků a textury*

Ve výchozím stavu předmět používá to, co blockstate dává dané variantě, takže nic dalšího není potřeba. Nastavení `"itemModel": "item"` u bloku způsobí, že místo toho hledá vlastní soubor v `models/item/<block>/<variant>.json`.

Předměty jsou vždy tím druhým způsobem, protože každý předmět balíčku má podtypy:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

Cesta je registrační název předmětu a pak název varianty.

Tekutiny nepotřebují žádný model, ten se vygeneruje z textur `still` a `flow`.

### Dveře, padací dveře a branky

*modely, stavy bloků a textury*

Všechny tři vydají celá svá metadata na tvar, který nabývají, takže každý je jedna varianta, a každý má pár věcí, které stojí za to znát dřív, než začneš psát soubory.

**Nenesou vlastnost `blocks`**, takže jejich blockstate jsou klíčovány jen podle tvaru: `facing=east,half=lower,hinge=left,open=false` pro dveře, `facing=north,half=bottom,open=false` pro padací dveře, `facing=south,in_wall=false,open=false` pro branku. To je 32 klíčů, 16 a 16.

**`powered` se u dveří a branek vynechává.** Oba ho skutečně mají a oba by jinak zdvojnásobily své blockstate kvůli ose, která nemění nic, co by šlo vidět. Vynechává se za tebe, přesně tak, jak ho hra vynechává u svých vlastních dveří a branek, takže klíče piš bez něj. Padací dveře ho nikdy neměly.

**Modely nasměruj na nadřazené modely, které přijímají textury**, ne na hotové vanilla:

| Typ          | Nadřazené modely                                                                                     |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Dveře přijímají dvě textury, `bottom` a `top`; ostatní dva typy jednu, `texture`. Oba horní modely dveří sahají po `bottom`, aby polepily svou horní hranu, takže uveď obě ve všech čtyřech souborech, i když se zdá, že horní potřebují jen jednu. Varianty branek chtějí `"uvlock": true`, stejně jako ty herní.

**Jejich textury využívají každý pixel, a tohle lidi zaskočí nejčastěji.** Široké stěny dveří se mapují na `[0, 0, 16, 16]`, tedy celý obrázek, a jejich úzké hrany i vršek a spodek se berou ze stejného čtverce: sloupce 0 až 3 pro boky, 13 až 16 pro vršek a spodek. Padací dveře jsou stejné, jejich ploché stěny jsou celý obrázek a čtyři okraje se berou z řádků 13 až 16.

Nenechávej tedy žádný prázdný okraj. Pokud vyčistíš několik sloupců na jednom okraji v domnění, že tvar je užší než soubor, prořízneš uprostřed stěny štěrbinu skrz naskrz a úplně ztratíš vršek a spodek. Raději do těch okrajových pixelů nakresli rám nebo stojky a budou působit jako lemování na hranách bloku.

**Jejich předměty se liší podle typu.** Předmět dveří je plochý sprite, `item/generated` přes vlastní `textures/items/<name>.png`, protože dveře v ruce se kreslí jako obrázek, ne jako tvar. Předmět padacích dveří a branky má jako nadřazený model blokový model, spodní polovinu a zavřenou branku, což je to, co hra dělá s vlastními.

Všechny tři přijímají libovolný `material`, který jim dáš. Branka je postavena na bloku, který se sám upíná na dřevo, takže tento mód při registraci vrací materiál na tvůj, a kamenná branka se těží krumpáčem jako kámen, za který se vydává.

### Praporce

*modely, stavy bloků a textury*

Praporec je jediný typ, u kterého se tvar bloku a tvar části modelu rozcházejí, takže ho stojí za to popsat celý.

**Registruje dva bloky.** Jedna definice ti dá stojící praporec pod tvým vlastním názvem a druhý blok s názvem `<name>_wall` pro ten visící. Oba potřebují blockstate; předmět dostane jen stojící a ten předmět rozhoduje, který ze dvou umístí: stojící, když klikneš na vršek bloku, a nástěnný, když klikneš na bok. Blok na zdi nikdy neumisťuješ přímo a nepotřebuje vlastní předmět.

**Stojící potřebuje blockstate ve formátu Forge.** Jeho vlastnost je `rotation` s hodnotami `0` až `15`, protože praporec se otáčí po šestnáctinách, ne po čtvrtinách. Vanilla blockstate to vyjádřit nedokáže: jeho `y` prochází přes `ModelRotation`, který přijímá jen 0, 90, 180 a 270 a při čemkoli jiném vyhodí chybu. Formát Forge přijímá libovolný úhel, takže šestnáct položek se zapisuje jako transformace:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

…a tak dále až do `15`, každá o `-22.5` stupně dál. Znaménko odpovídá herním praporcům, které se otáčejí o mínus rotaci. Model postav čelem na jih, protože tam míří praporec umístěný hráčem, který se dívá na jih. Blok na zdi je obyčejný vanilla blockstate s obvyklými čtyřmi položkami `facing` na 0, 90, 180 a 270, protože na něm není nic zlomkového.

**Balíček přenesený z moderní řady dostane tyto věci vygenerované.** Když banner moderní řady nemá blokový stav pro 1.12.2, port vygeneruje stojící se šestnácti položkami `rotation` ukázanými výše, stav `<name>_wall` se čtyřmi položkami `facing` a plochý model předmětu z textury banneru, a zapíše to do logu portu. Blokový stav, který dodáš sám, se nechá beze změny.

**Model je skoro dva bloky vysoký.** Praporec zabírá jeden blok pro umístění a kolizi, ale kreslí se daleko za ním, a model, který končí na vršku vlastního bloku, vypadá zakrněle. Proporce vanilly, v šestnáctinách bloku, stojí za to zkopírovat přesně:

| Část         | Od     | Do      |
| ------------ | ------ | ------- |
| Sloupek      | `0`    | `28`    |
| Příčka       | `28`   | `29.33` |
| Látka        | `2.67` | `29.33` |
| Šířka látky  | `1.33` | `14.67` |
| Látka na zdi | `-13`  | `13.67` |

Stojící praporec tedy sahá do `29.33`, téměř dva bloky, a praporec na zdi visí třináct šestnáctin *pod* blokem, který ho drží. Prvky modelu mohou sahat od `-16` do `32`, takže se vejdou oba. Nástěnná podoba nemá sloupek ani příčku, jen látku.

**Látka je dvakrát tak vysoká, jak je široká, a tvoje textura musí být také.** Ta stěna měří `13.33` krát `26.67`. Namapuješ-li na ni čtvercovou texturu, vzor se stlačí na polovinu výšky. Blokové textury samy nemohou být dvakrát tak vysoké, jak jsou široké, protože cokoli nečtvercového se čte jako animace, takže cesta okolo je větší čtvercový list s látkou v jeho části: soubor 32×32 s látkou jako oblastí 16×32, adresovanou jako `"uv": [0, 0, 8, 16]`, se sloupkem a příčkou v pruzích v prostoru vedle. Souřadnice UV vždy běží od 0 do 16, ať je rozlišení souboru jakékoli, takže stejná čísla fungují v jakékoli velikosti.

**Jeho předmět chce vlastní model.** Předmět, který zdědí takto vysoký model, vyleze při obvyklém měřítku bloku ze svého slotu, takže dej `models/item/<name>.json` vlastní blok `display` se sníženým měřítkem a celým tvarem posunutým zpět do rámečku.

**Nejsou na něm žádné barvy ani vzory.** Praporec z balíčku nemá tile entity, takže nic nenese seznam vrstev, který vanilla praporce uchovávají v té své. Vzor je textura, stejně jako vzhled dveří je jejich textura, a jedna definice je jeden praporec. Barvení a skládání vzorů na něj není něco, k čemu se balíček dostane.

**Přebírá `material`, který mu dáš.** Blok, na kterém je postaven, se sám upíná na dřevo, takže tento mód při registraci vrací materiál na tvůj, a kamenný praporec se těží krumpáčem jako kámen, za který se vydává.

### Textury zapsané jako pixelové mapy

*modely, stavy bloků a textury*

Textura může být soubor JSON místo PNG. Dej ho tam, kam by šlo PNG, s `.json` na konci celého názvu, takže `textures/blocks/panel.png.json` odpovídá na každý požadavek na `textures/blocks/panel.png`. Nic jiného se nemění: modely ukazují na `mypack:blocks/panel`, jak vždy ukazovaly, a atlas, mipmapy i animace `.mcmeta` fungují, protože hra pořád dostává PNG. Komprimované vrstvy jsou pixelové mapy, které RDPL vytváří v paměti ze základní textury, a PNG v balíčku na cestě textury dané vrstvy nahradí vygenerované.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "plochý povrch",
    "d": "stín uvnitř okraje",
    "e": "vnější okraj",
    "p": "vystouplý panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Klíč      | Povinné           | Hodnota                | Výchozí | Co dělá                                                                  |
| --------- | ----------------- | ---------------------- | ------- | ------------------------------------------------------------------------ |
| `size`    | ano, nebo zděděné | `widthxheight`         |         | Kolik pixelů na šířku a na výšku                                         |
| `rows`    | ano, nebo zděděné | seznam textů           |         | Jeden řetězec na řadu pixelů, jeden znak na pixel, shora dolů            |
| `palette` | ano, nebo zděděné | objekt                 |         | Znak a k němu barva, `#RRGGBB` nebo `#AARRGGBB`                          |
| `extends` | ne                | jiná pixelová mapa     |         | Mapa, z níž tato vychází                                                 |
| `tint`    | ne                | objekt s `from` a `to` |         | Přebarví vše zděděné podél přechodu mezi dvěma barvami                   |
| `notes`   | ne                | objekt                 |         | Znak a k němu řádek říkající, k čemu slouží; dědí se a nikdy se nekreslí |

**Není co deklarovat jako název.** Název souboru je jeho cesta, přesně jako u PNG, takže mapa v `assets/mypack/textures/blocks/panel.png.json` je v modelu `mypack:blocks/panel` a mapa v `assets/mypack/textures/items/gem.png.json` je v modelu předmětu `mypack:items/gem`. Nic na pixelovou mapu neukazuje zvlášť; blok nebo předmět uvádí svou texturu tak, jak vždy, a nikdy se nedozví, které z obou dostal. Znamená to také, že složky bloků a předmětů zůstávají oddělené, jako u PNG: `textures/blocks/gem.png.json` a `textures/items/gem.png.json` jsou dvě různé textury a ukládají se do cache jako dva různé soubory.

**Libovolná velikost**, až 4096 na stranu, a obě strany se nemusí shodovat. `16x16` je obyčejná stěna bloku, `16x32` je druh vysokého pruhu, který chce polovina dveří nebo animace. Velikost se kontroluje, ne odhaduje: dej jednu řadu na každý řádek pixelů a jeden znak na každý pixel napříč, jinak je mapa odmítnuta a log uvede řadu a co našel. Znak bez barvy v paletě zůstane průhledný, takže `.` nebo mezera je díra.

**Šablony jsou jádro věci.** `extends` uvádí jinou pixelovou mapu, jako `namespace:path` nebo holou cestu ve stejném balíčku, a soubor, který ji rozšiřuje, zdědí její `size`, `rows` a `palette`. Cokoli uvede sám, vyhrává, a nemusí uvádět všechno, takže celá varianta může být hrstka barev:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

To je kompletní druhá textura: stejný tvar v purpuru, a pokud se tvar v šabloně někdy překreslí, následují ho všechny varianty. Varianta může naopak uvést vlastní `rows` a ponechat paletu šablony, což je opačný způsob: stejné barvy v jiném vzoru. Dědičnost jde až osm úrovní hluboko, smyčka se zachytí a ohlásí a mapa uvádějící šablonu, kterou nikdo neposkytuje, se ohlásí, místo aby se vykreslila prázdná.

**Která ze dvou textur je šablona**, se určuje podle toho, která z nich obsahuje víc rozlišení, ne podle toho, která byla nakreslena první. Varianta dává každému znaku jednu barvu, takže každý pixel, který šablona nazývá stejným znakem, vyjde ve variantě stejnou barvou. Ruda nakreslená na kameni proto nemůže zdědit `rows` kamene: kámen nazývá pozice teček obyčejným kamenem a nic, co varianta napíše, nerozdělí jeden znak na dva. Obrať to a funguje to. Nech šablonou být rudu, takže tóny kamene a tóny rudy mají každé své znaky, a druhá ruda jsou čtyři barvy:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Varianta, která opravdu chce jiný vzor, uvede vlastní `rows`, jak je uvedeno výše, a pak dědí jen paletu. To stojí za to, když jsou barvy podstatou a tvar je vedlejší; když je podstatou tvar, dej tvar do šablony a nech varianty uvádět barvy.

**Šablona vůbec nemusí být textura.** Mapa se hře poskytuje, jen když její cesta končí na `.png`, takže šablona v `textures/blocks/ore_template.json` je pro hru neviditelná a existuje čistě proto, aby se rozšiřovala, zatímco ta v `textures/blocks/ore_template.png.json` by odpovídala i na požadavky na `ore_template.png`. Pojmenuj sdílený tvar bez `.png` a nikdo se na něj nemůže zeptat omylem.

**Šablona může být skutečný obrázek místo mapy.** Nasměruj `extends` na PNG, které poskytuje libovolný balíček nebo samotná hra, a paleta změní význam: klíče se stanou barvami, které už v tom obrázku jsou, hodnoty barvami, které se mají dosadit na jejich místo. Nic se nevektorizuje a nepíšou se žádné `rows`, takže balíček může přebarvit texturu vanilly nebo módu přímo tam, kde je:

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

To je rubínová ruda v kameni samotné vanilly: čtyři tóny teček jsou vyměněny a každý další pixel zůstává, jak byl. Barva, kterou obrázek neobsahuje, prostě nikdy nesedí, a velikost se bere z obrázku, pokud žádnou neuvedeš, která se pak musí shodovat.

`extends` upřednostňuje pixelovou mapu: hledá mapu na dané cestě jako první a k obrázku se vrací, jen když ji žádný balíček neposkytuje. Název, který není ani jedno, se ohlásí, místo aby se vykreslil prázdný. Stavba na obrázku je práce klienta, protože se čtou vlastní prostředky hry, takže ji dedikovaný server nikdy nedělá.

**Šablonu lze obarvit místo přemalování.** `tint` uvádí dvě barvy a přebarví vše, co mapa zdědila, podél přechodu mezi nimi. Jas každé zděděné barvy je jejím místem na tomto přechodu, takže černá skončí na `from`, bílá na `to` a každý tón mezi nimi se míchá v poměru. Průhlednost zůstává beze změny. Díky tomu je šedotónová šablona plus dvě barvy kompletní varianta:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` lze vynechat, a pak je černá a obarvení se stane obyčejným násobením, ve stejném tvaru jako `tintindex` při vykreslování. Rozdíl je v tom, že tohle se jednou nakreslí do PNG a uloží do cache, takže nestojí nic za snímek a dosáhne i na texturu, kterou nic neobarvuje, ale také nemůže sledovat biom tak, jak to umí `grass` nebo `foliage`.

Šablona zůstává obyčejnou mapou: otevři ji, podívej se na ni a vykreslí se jako šeď, kterou je. Obě barvy přijímají `#RRGGBB`, `#AARRGGBB` nebo úvodní `0x` a hodnota, která není ani jedno, nechá mapu nenakreslenou, místo aby ji nakreslila špatnou barvou. Obarvení se dědí jako všechno ostatní a vyhrává první v řetězci, takže vlastní obarvení varianty přebije to, které rozšiřuje. Funguje i u obrazové šablony, kde se spouští po výměnách barev v paletě.

**Obarvení je přechod mezi dvěma barvami**, takže se hodí jen pro texturu, jejíž tóny na jednom leží. Tvar se dvěma nesouvisejícími oblastmi, kámen rudy proti jejím tečkám, takový není a chce místo toho vypsanou paletu.

**Vědět, co znaky šablony znamenají**, je ta nepříjemná část rozšiřování jedné, k čemuž slouží blok `notes` výše: znak a k němu krátký řádek, zděděný stejně jako paleta a nikdy nekreslený. Popiš znaky šablony a každý, kdo ji rozšiřuje, ví, které přepsat.

`/rdpl pixelmap <namespace:path>` pak ohlásí, jaká mapa nakonec vyšla, což je spolehlivý způsob, jak napsat variantu, aniž bys otevíral každý soubor v řetězci:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  tělo rudy, většina každé hrudky
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  stín rudy, nejtmavší tón
  a  #747474  86 pixel(s)  set by gem_ore.png.json   kámen, nejčastější tón
```

Každý znak je vypsán se svou barvou, počtem pixelů, které pokrývá, souborem v řetězci, který ji nastavil, a tím, k čemu ji podle toho souboru je. Cestu lze uvést krátce, `mypack:blocks/panel`, nebo celou. Znak s 0 pixely je takový, který paleta uvádí a řady ho nikdy nepoužívají, což je obvykle překlep v některé řadě.

**Nakreslené obrázky se uchovávají na disku** v `rdploader/pixelmap-cache`, ve složce pro každý namespace a pojmenované podle textury s hashem jejího zdroje na konci. Hash pokrývá celý řetězec, samotnou mapu i každou šablonu nad ní, takže úprava šablony změní razítko každé varianty, která z ní dědí, a všechny se překreslí. Když se mapa překreslí, její starší soubory se smetou.

Složka se také projde při každém skenování balíčků a každý obrázek, jehož mapu už žádný balíček neposkytuje, se smaže spolu s každou složkou, která zůstala prázdná. Přejmenuj texturu, odeber balíček, smaž mapu a její obrázek v cache zmizí s ní, místo aby tam zůstal napořád. Smazání celé složky nestojí nic než čas na jejich opětovné nakreslení a při skenování balíčků se přeskakuje, takže se nikdy nesplete s balíčkem.

PNG vždy vyhrává. Pokud existují `panel.png` i `panel.png.json`, poskytne se PNG a mapa se nikdy nenakreslí, takže vygenerovanou texturu lze později nahradit namalovanou, aniž by se změnilo cokoli, co na ni ukazuje.

**Nikdo nemusí tyto soubory psát ručně.** Repozitář obsahuje skripty pro celý okruh v [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap): `png_to_pixelmap.py` převede jedno PNG na mapu, `convert_pack.py` to udělá pro každou texturu, kterou balíček obsahuje, a `verify_pack.py` nakreslí mapy převedeného balíčku a porovná je s PNG, z nichž vznikly, takže lze převodu důvěřovat, než se originály odloží.

### Úskalí, která je dobré znát

*modely, stavy bloků a textury*

**Blockstate, který uvádí holý vanilla model, dědí i vanilla textury.** `normal_torch`, `ladder`, `wooden_door_*` a `wheat_stage*` nesou své vlastní textury, takže blok, který na některý ukazuje, získá vzhled vanilly, ať do blockstate napíšeš cokoli. Nadřazené modely, jako `cube_all`, `cross` a `block/crop`, berou textury z blockstate a chovají se slušně, stejně jako nadřazené modely dveří, padacích dveří a branek uvedené v [Dveře, padací dveře a branky](#dveře-padací-dveře-a-branky).

**`forge_marker: 1` nepodporuje multipart.** Blockstate pro vine musí být obyčejný vanilla multipart s texturami zapečenými v modelu, ne předávanými zvenčí.

**Názvy pocházejí z jazykového souboru a blok chce DVA z nich.** Blok nebo předmět ukazuje surový klíč, dokud mu `lang/en_us.lang` nedá název. Předmět, který držíš a umisťuješ, se klíčuje registračním názvem bloku s variantou za ním, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, a to je ten, na který si většina balíčků vzpomene. Samotný BLOK se klíčuje jen registračním názvem, `tile.mypack:ruby_ore.name=Ruby Ore`, a to je to, co čte cokoli, co se umístěného bloku ptá na jeho název, mimo jiné titulek obrazovky kontejneru. Napiš oba, jinak se předmět v ruce zobrazí správně, zatímco obrazovka, kterou otevře, má prázdný titulek.

**Typy s jedinou variantou se pojmenovávají dvakrát.** Blok, který může držet několik variant, se klíčuje jen svým registračním názvem, jak je uvedeno výše. Blok, jehož celá metadata jdou na jeho tvar, přidává za něj název varianty, takže dveře definované v `blocks/my_door.json` s jedinou variantou zvanou `my_door` jsou `tile.mypack:my_door.my_door.name=My Door`. Týká se to typů `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` a `vine`. Tam, kde má takový typ vlastní předmět, jako mají dveře a praporec, chce stejný klíč znovu pod `item.` místo `tile.`.

## Jak donutit vanillu zacházet s tvým blokem správně

*bloky a předměty*

Vanilla kontroluje své vlastní bloky podle identity na tuctu míst, takže blok z balíčku, který by evidentně měl fungovat, často nefunguje. Pokrývají to dva klíče.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** uvádí typy rostlin Forge, které tvůj blok podporuje, takže na něj lze sázet sazenice, plodiny a květiny.

**`behavesAs`** způsobí, že vanilla zachází s tvým blokem jako s některým ze svých:

| Hodnota   | Co dělá                                                                                                       |
| --------- | ------------------------------------------------------------------------------------------------------------- |
| `till`    | Motyka ho změní na ornou půdu                                                                                 |
| `path`    | Lopata ho změní na cestičku                                                                                   |
| `bush`    | Lze na něj sázet květiny, trávu a sazenice a zůstanou na něm, jako na hlíně. Totéž co `plains` v `plantTypes` |
| `animals` | Zvířata se na něm spawnují za světla, stejně jako na trávě                                                    |

### Štíty proti spawnu a počasí

Blok může zabránit spawnu mobů kolem sebe, nepustit počasí k zemi kolem sebe, nebo obojí.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** zastavuje přirozený spawn v krychli kolem bloku, `radius` bloků do každého směru, včetně nahoru a dolů. Spawnery, spawn egg, příkazy a množení fungují dál. Působí hned po položení bloku a přestane po jeho rozbití.

| Klíč       | Hodnota                     | Výchozí   | Co dělá                                                                  |
| ---------- | --------------------------- | --------- | ------------------------------------------------------------------------ |
| `radius`   | 1 až 128                    | 32        | Jak daleko blok sahá                                                     |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | Které moby se zastaví: nepřátelé, ostatní, nebo oba                      |
| `entities` | seznam ID entit             | žádný     | Zastaví jen tyto, stále v rámci `mobs`. Neznámé ID se zaloguje a vynechá |

**`blocksWeather`** nepustí déšť a sníh na každý sloupec v okruhu `radius` bloků do stran, v libovolné výšce. Nenasněží tam, včetně sezónního sněhu, voda nezamrzá, kotle se nenaplňují a blesk neudeří. Hráči s RDPL tam nevidí padat déšť ani sníh a neslyší déšť. Sníh už ležící na zemi tává. Dimenze s vlastním renderem počasí tam déšť vykreslí dál.

| Klíč     | Hodnota  | Výchozí | Co dělá                      |
| -------- | -------- | ------- | ---------------------------- |
| `radius` | 1 až 128 | 32      | Kolik bloků do stran dosáhne |

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](02-how-packs-work.md) · [Další →](03-blocks-and-items-2.md)
