[Obsah](../../HOWTO.md#čeština) · [← Předchozí](02-how-packs-work.md) · [Další →](03-blocks-and-items-2.md)

# Bloky a předměty

## Bloky

*bloky a předměty*

`<namespace>/blocks/*.json`

Každý klíč uvnitř `variants` je blok, registrovaný pod namespace balíčku: soubor obsahující `ruby_ore` a `deep_ruby_ore` zaregistruje `mypack:ruby_ore` a `mypack:deep_ruby_ore`, které sdílejí každé nastavení, jež soubor píše mimo `variants`. Název samotného souboru je jen seskupení.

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Typy

*bloky*

| Typ          | Co dostaneš                                                                                                                                                                                                                                       |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Obyčejný blok. Použije se, když `type` chybí                                                                                                                                                                                                      |
| `ore`        | Dropne něco jiného než sám sebe, se štěstím a hedvábným dotekem                                                                                                                                                                                   |
| `falling`    | Padá jako písek nebo štěrk                                                                                                                                                                                                                        |
| `slab`       | Spodní, horní a dvojitá, a dvě se spojí v ruce                                                                                                                                                                                                    |
| `stairs`     | Rohy a svahy vyřešené za tebe                                                                                                                                                                                                                     |
| `fence`      | Připojuje se k sousedům i k plotům z jiných módů                                                                                                                                                                                                  |
| `pane`       | Připojuje se jako skleněné tabule                                                                                                                                                                                                                 |
| `wall`       | Připojuje se jako zídky z dlažebního kamene, s tvarem sloupku                                                                                                                                                                                     |
| `door`       | Vysoké dva bloky, otevírá se rukou a reaguje na redstone                                                                                                                                                                                          |
| `trapdoor`   | Výklopná klapka na horní nebo spodní straně bloku, otevíraná rukou nebo redstonem                                                                                                                                                                 |
| `fence_gate` | Branka v řadě plotu, otevíraná rukou nebo redstonem a snížená tam, kde se setkává se zdí                                                                                                                                                          |
| `banner`     | Praporec na sloupku nebo na zdi, šestnáct stojících natočení, nesoucí tvůj vlastní vzor                                                                                                                                                           |
| `ladder`     | Lze po něm lézt, umisťuje se na zeď                                                                                                                                                                                                               |
| `torch`      | Umístění na zeď i na zem, s částicí. Vydává `light` varianty tak, jak je napsáno, takže pochodeň s `0` nesvítí                                                                                                                                    |
| `portway`    | Zapíše se do vlastního seznamu zastávek každého hráče, který ho použije, a otevře nabídku cesty na kteroukoli z nich, s volitelnými omezeními, cenami a branami. Je vysoký jeden nebo dva bloky a může se natočit k hráči. Má blokový objekt      |
| `bell`       | Zvon jako ten ve vesnicích hry: zvoní, když se použije na jeho bok, redstonem nebo když do něj narazí projektil, houpá se ve svém rámu a rozzáří poblíž nájezdníky. Jeho blockstate nese směr a způsob zavěšení                                   |
| `log`        | Natáčí se k ploše, o kterou ho opíráš, a nese tag `minecraft:logs`, takže kácení stromů a Blast Plaster s ním zacházejí jako s kmenem                                                                                                             |
| `pillar`     | Natáčí se k ploše, o kterou ho opíráš, stejně jako `log`, ale nenese tag `minecraft:logs`, takže ho kácení stromů a Blast Plaster nechávají být                                                                                                   |
| `carpet`     | Tenká vrstva vysoká šestnáctinu bloku, jako vanilkový koberec. Nelze ji položit nad vzduch a rozbije se a vypadne, když zmizí blok pod ní                                                                                                         |
| `leaves`     | Opadává, stříhá se, barví se a dropí sazenici, a nese tag `minecraft:leaves`. Ponechány `opaque` se kreslí plné, jako rychlé listí; nastav `"opaque": false`, aby bylo skrz ně vidět                                                              |
| `sapling`    | Vyroste ve strom nebo v jednu z tvých struktur                                                                                                                                                                                                    |
| `crop`       | Roste po fázích, dropí semeno a produkt, pšeničná semínka a pšenici pro to, co soubor vynechá; s `tall` několik bloků vysoká                                                                                                                      |
| `flower`     | Jednobloková rostlina stojící na půdě; s `tall` několik bloků vysoká, pokládá se celá                                                                                                                                                             |
| `cane`       | Roste nahoru ve sloupci, jako rákos nebo kaktus                                                                                                                                                                                                   |
| `vine`       | Šplhá a visí po stranách bloků. S `growth` roste dolů až do `maxHeight` a se `spread` se rozšiřuje do stran na sousední zdi; bez něj zůstane, jak byla umístěna                                                                                   |
| `portal`     | Pošle cokoli, co do něj vejde, do jiné dimenze                                                                                                                                                                                                    |
| `container`  | Drží inventář, který hráč může otevřít, libovolné velikosti, a při prvním otevření se může naplnit z tabulky kořisti. Kreslí se jako obyčejný blok nebo jako truhla, podle toho, co balíček chce. Bez objektu `container` drží tři řady po devíti |

### Klíče souboru

*bloky*

| Klíč                            | Povinné                                | Hodnota                                                   | Výchozí                                                                                          | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | -------------------------------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | ano, pokud `compressable` neuvádí `of` | objekt názvu varianty na variantu                         |                                                                                                  | Jeden blok na záznam. Klíč je jeho název v registru a pojmenovává jeho blockstate, modely, textury a jazykový klíč                                                                                                                                                                                                                                                                                                                                   |
| `type`                          | ne                                     | jeden z typů výše                                         | `basic`                                                                                          | Jaký tvar blok má                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `material`                      | ne                                     | jeden z [materiálů bloků](11-reference.md#seznamy-hodnot) | `rock`; `banner`: `wood`                                                                         | Blok se chová tak, jak se choval ten materiál v 1.12.2: zda po rozbití rukou něco dropne, jak s ním zacházejí písty, zda ho láva zapálí, zda ho tekoucí kapalina smyje a zda ho umístěný blok nahradí. `log` je vždy `wood`, `leaves` vždy `leaves`, `vine` `vine`, `torch` nebo `ladder` `circuits`, `crop` `plants` a `stairs` a `wall` se chovají podle svého `modelBlock`                                                                        |
| `soundType`                     | ne                                     | jeden z [typů zvuku](11-reference.md#seznamy-hodnot)      | `stone`; `wood` pro `log`, `plant` pro `leaves` a `crop`, u `stairs` a `wall` ten z `modelBlock` | Kroky, rozbíjení a pokládání                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `mapColor`                      | ne                                     | jedna z [barev mapy](11-reference.md#seznamy-hodnot)      | z materiálu                                                                                      | Jak vypadá na mapě                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `harvestTool`                   | ne                                     | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                | `pickaxe`                                                                                        | Jaký nástroj ho těží, zapsáno za tebe do tagů `mineable` hry; `sword` jde do `resourcedatapackloader:mineable/sword`, který těží vlastní nástroje `sword` balíčku. U dropů záleží jen u materiálu, který potřebuje nástroj. Stejně jako v 1.12.2 krumpáč těží `rock`, `iron` a `anvil` plnou rychlostí a sekera `wood`, `plants` a `vine`. Jakýkoli jiný název, například `shears`, se zapíše do logu a vynechá                                      |
| `harvestToolLevel`              | ne                                     | 0 až 4                                                    | `0`                                                                                              | 0 dřevo, 1 kámen, 2 železo, 3 diamant, 4 netherit, zapsáno za tebe do tagů `needs_*_tool`. Blok `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` nebo `wall` ho ignoruje a bere `harvestLevel` varianty, jako v 1.12.2                                                                                                                                                                                               |
| `silkHarvest`                   | ne                                     | boolean                                                   | `true`                                                                                           | `true`: hedvábný dotek vrátí samotný blok. `false`: hedvábný dotek samotný blok nevrátí                                                                                                                                                                                                                                                                                                                                                              |
| `opensWith`                     | ne                                     | id předmětu                                               | žádný                                                                                            | Udělá z bloku zamčenou schránku: rozbití dropne samotný blok a kliknutí pravým tlačítkem pojmenovaným předmětem jeden spotřebuje, přehraje zvuk rozbití bloku, vyplatí seznam `drops` varianty a blok odstraní. Jakékoli jiné kliknutí ukáže na liště akcí řádek `block.<pack>.<block>.locked` z jazykových souborů                                                                                                                                  |
| `openSound`                     | ne                                     | název zvuku                                               | zvuk rozbití                                                                                     | Co zamčená schránka přehraje při otevření místo zvuku rozbití. Název z 1.12.2 se stále čte, viz [názvy zvuků](11-reference.md#seznamy-hodnot)                                                                                                                                                                                                                                                                                                        |
| `expDrop`                       | ne                                     | objekt s `min` a `max`                                    | žádný                                                                                            | Zkušenosti, které vypadnou, když blok rozbije hráč nebo ho vykope mob balíčku, který sbírá zkušenosti; písty, voda a výbuchy žádné neupustí. Hedvábný dotek je odebere, jen když je `silkHarvest` `true`                                                                                                                                                                                                                                             |
| `creativeTab`                   | ne                                     | název karty                                               | žádný                                                                                            | Karta, na které se objeví, viz [Karty kreativního režimu](03-blocks-and-items-2.md#karty-kreativního-režimu)                                                                                                                                                                                                                                                                                                                                         |
| `renderLayer`                   | ne                                     | `solid`, `cutout`, `cutout_mipped`, `translucent`         | podle typu                                                                                       | Jak se kreslí. Na 26.x má účinek jen `translucent` a `solid` u `leaves`, které se pak kreslí bez mezer, jako rychlé listí ve hře; jinak se `solid`, `cutout` a `cutout_mipped` přijímají, ale kreslí se stejně. Hra kreslí každou stěnu podle průhlednosti její textury, takže výchozí hodnota není potřeba                                                                                                                                          |
| `opaque`                        | ne                                     | boolean                                                   | `true`                                                                                           | `true` zcela blokuje výhled a světlo, `false` ne; výchozí je `false` pro kontejner s modelem truhly; totéž platí pro `sapling`, `flower`, `crop`, `cane` a `vine`                                                                                                                                                                                                                                                                                    |
| `fullCube`                      | ne                                     | boolean                                                   | stejné jako `opaque`                                                                             | `true`: vyplňuje celý svůj prostor. `false`: nevyplňuje                                                                                                                                                                                                                                                                                                                                                                                              |
| `lightOpacity`                  | ne                                     | 0 až 255                                                  | `255`, když je neprůhledný, jinak `0`                                                            | Kolik světla pohltí: 15 a více zastaví všechno a `0` pustí sluneční světlo rovnou skrz. `slab` si ponechá hodnotu samotné hry a kontejner s modelem truhly světlo propouští                                                                                                                                                                                                                                                                          |
| `slipperiness`                  | ne                                     | desetinné číslo                                           | `0.6`                                                                                            | Led má `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `flammability`                  | ne                                     | celé číslo                                                | `0`                                                                                              | Jak ochotně ho oheň spaluje                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fireSpread`                    | ne                                     | celé číslo                                                | `0`                                                                                              | Jak ochotně se z něj oheň šíří                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `enchantPower`                  | ne                                     | číslo, 0 až 15                                            | `0`                                                                                              | Kolik tento blok přidá síle zaklínacího stolu, když stojí v kruhu kolem stolu, jako to dělají knihovny. Knihovna má `1`; stůl počítá nejvýše 15 síly celkem                                                                                                                                                                                                                                                                                          |
| `explosionResistanceDivisor`    | ne                                     | desetinné číslo                                           | `1.0`                                                                                            | Dělí `resistance` každé varianty proti výbuchům                                                                                                                                                                                                                                                                                                                                                                                                      |
| `modelBlock`                    | ne                                     | název bloku                                               | `minecraft:stone`                                                                                | Blok, jehož model se vypůjčí, když tvůj nedodává žádnou texturu ani vlastní model                                                                                                                                                                                                                                                                                                                                                                    |
| `itemModel`                     | ne                                     | `state`, `item`                                           | `state`                                                                                          | `state` sleduje blockstate, `item` hledá vlastní soubor, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                   |
| `tint`                          | ne                                     | `biome`, `none` nebo hexadecimální barva                  | žádný                                                                                            | K zobrazení potřebuje v modelu `tintindex`                                                                                                                                                                                                                                                                                                                                                                                                           |
| `plantTypes`                    | ne                                     | seznam [typů rostlin](11-reference.md#seznamy-hodnot)     | žádný                                                                                            | Co se na něm dá sázet                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `behavesAs`                     | ne                                     | seznam `till`, `path`, `bush`, `animals`                  | žádný                                                                                            | Vanilla chování, která převezme                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `blocksSpawns`                  | ne                                     | objekt s `radius`, `mobs`, `entities`                     | žádný                                                                                            | Přirozený spawn mobů v okruhu `radius` kolem tohoto bloku je zastaven. Viz [Štíty proti spawnu a počasí](#štíty-proti-spawnu-a-počasí)                                                                                                                                                                                                                                                                                                               |
| `blocksWeather`                 | ne                                     | objekt s `radius`                                         | žádný                                                                                            | Déšť a sníh se zastaví ve sloupcích v okruhu `radius` kolem tohoto bloku. Viz [Štíty proti spawnu a počasí](#štíty-proti-spawnu-a-počasí)                                                                                                                                                                                                                                                                                                            |
| `bounds`                        | ne                                     | seznam šesti čísel, 0 až 1                                | celý blok                                                                                        | Obrys, na který míříš, jako `[x1, y1, z1, x2, y2, z2]`, a kolizní box také, pokud `collision` nenastaví vlastní                                                                                                                                                                                                                                                                                                                                      |
| `collision`                     | ne                                     | `false`, nebo seznam šesti čísel, 0 až 1                  | vlastní blok                                                                                     | Kolizní tvar, o který entity narážejí a na kterém stojí, zapsaný jako `[x1, y1, z1, x2, y2, z2]`. `false`: entity jím procházejí. Neplatný box nebo hodnota se zaloguje a ignoruje                                                                                                                                                                                                                                                                   |
| `speedFactor`                   | ne                                     | číslo, 0 nebo více                                        | `1`                                                                                              | Za každý tick, který entita na bloku stráví, se její rychlost vynásobí tímto číslem. Pod `1` zpomalí, nad `1` zrychlí                                                                                                                                                                                                                                                                                                                                |
| `jumpFactor`                    | ne                                     | číslo, 0 nebo více                                        | `1`                                                                                              | Násobí výšku skoku moba nebo hráče, který se odráží z bloku. `0` skákání znemožní                                                                                                                                                                                                                                                                                                                                                                    |
| `requires`                      | ne                                     | seznam id módů nebo namespace balíčků                     | žádný                                                                                            | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                                    |
| `particle`                      | jen pochodeň                           | `none`, `flame`, `colored`                                | `flame`                                                                                          | Částice nad pochodní                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `particleColor`                 | jen pochodeň                           | hexadecimální barva                                       | `FFFFFF`                                                                                         | Použije se, když je `particle` `colored`                                                                                                                                                                                                                                                                                                                                                                                                             |
| `smoke`                         | jen pochodeň                           | boolean                                                   | `true`                                                                                           | `true`: kouří. `false`: nekouří                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `leafSapling`                   | jen listí                              | název bloku                                               | žádný                                                                                            | Sazenice, kterou dropují                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `leafSaplingChance`             | jen listí                              | celé číslo                                                | `5`                                                                                              | Procentuální šance, 0 až 100, že rozbitý list dropne sazenici. Vyšší hodnota ji dropne častěji a každá úroveň Štěstí přidává 2                                                                                                                                                                                                                                                                                                                       |
| `seed`                          | jen plodina                            | název předmětu                                            | `minecraft:wheat_seeds`                                                                          | Předmět, který ji sází, a to, co nezralá plodina dropne                                                                                                                                                                                                                                                                                                                                                                                              |
| `produce`                       | jen plodina                            | název předmětu                                            | `minecraft:wheat`                                                                                | Co sklizeň vydá                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `maxAge`                        | jen plodina                            | celé číslo                                                | `7`                                                                                              | Kolik růstových fází                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `growth`                        | jen rostliny                           | objekt                                                    | žádný                                                                                            | Viz [Růst](#růst)                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tall`                          | plodina, květina                       | objekt                                                    | žádný                                                                                            | Několik bloků vysoká. Viz [Vysoké rostliny](#vysoké-rostliny)                                                                                                                                                                                                                                                                                                                                                                                        |
| `sapling`                       | jen sazenice                           | objekt                                                    | žádný                                                                                            | Viz [Sazenice](#sazenice)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `portal`                        | jen portál                             | objekt                                                    | žádný                                                                                            | Viz [Portály a brány](06-the-world.md#portály-a-brány)                                                                                                                                                                                                                                                                                                                                                                                               |
| `container`                     | jen kontejner                          | objekt                                                    | žádný                                                                                            | Viz [Kontejnery](#kontejnery)                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `portway`                       | jen průchod                            | objekt                                                    | žádný                                                                                            | Viz [Průchody](#průchody)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `tagged`                        | ne                                     | `true` nebo `false`                                       | `true`                                                                                           | Jen pro `log`: `false` nechá blok mimo tag `minecraft:logs`, což dělá `pillar`                                                                                                                                                                                                                                                                                                                                                                       |
| `bell`                          | jen zvon                               | objekt                                                    | žádný                                                                                            | Viz [Zvony](#zvony)                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight`                        | ne                                     | číslo od 0                                                | žádný                                                                                            | Nesená váha předmětu bloku v jednotce souborů vah. Přebíjí všechny záznamy souborů vah. Viz [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                                                                                                                                                                                             |
| `contactDamage`                 | ne                                     | objekt                                                    | žádný                                                                                            | Ubližuje živým tvorům, kteří stojí na bloku, jako to dělá vanilla magma: `amount` poškození (`1.0`, 0 a více) typu `damageType` (`hot_floor`) každých `every` ticků (`20`, nejméně 1). Tekutiny místo toho používají své klíče `creatures`                                                                                                                                                                                                           |
| `contactDamage.skipsFireImmune` | ne                                     | boolean                                                   | `true`                                                                                           | `true` ušetří tvora odolného vůči ohni od poškození. `false` ubližuje i jemu                                                                                                                                                                                                                                                                                                                                                                         |
| `contactDamage.sneakSafe`       | ne                                     | boolean                                                   | `false`                                                                                          | `true` ušetří plížícího se hráče od poškození. `false` ubližuje i jemu                                                                                                                                                                                                                                                                                                                                                                               |
| `randomTick`                    | ne                                     | objekt                                                    | žádný                                                                                            | Blok se při svém vlastním náhodném ticku změní v jiný blok. `becomes` je stav bloku, ve který se změní (povinné), `chance` je šance na jeden náhodný tick (`0` až `1`, výchozí `1`) a `sound` je zvuk přehraný u bloku při změně (výchozí žádný). `randomTickSpeed` světa musí být nad 0. Platí pro obyčejné bloky a typy na nich postavené, ne pro rostliny, tekutiny ani jiné typy s vlastním tickem. Blok se `spreadsOnto` se šíří dál jako dříve |
| `detector`                      | ne                                     | název, například `gate_sensor`                            | žádný                                                                                            | Blok hlásí změny redstonu. Dostane stav bloku `powered`, který se zapne a vypne, jak se k němu redstonový signál dostává a odchází, a spouští událost `detector_change`. Funguje jen u bloků `basic`, `ore` a `container`. Jinak RDPL zaloguje chybu a `detector` ignoruje                                                                                                                                                                           |
| `detectorOnPlace`               | ne                                     | boolean                                                   | `false`                                                                                          | Jen u `detector`. `true`: položení bloku spustí také `detector_change`, ať je napájený, nebo ne. `false`: spustí se jen tehdy, když se jeho napájení později změní                                                                                                                                                                                                                                                                                   |

Blok s `detector` hlásí změny redstonu skriptům jako [událost `detector_change`](09-control-1.md#události-skriptů). Jeho stav `powered` se ukládá se světem, takže restart nic neztratí. Oba stavy se vykreslí s variantou, kterou už soubor blockstate uvádí, a model je pro každý stejný, takže blockstate nepotřebuje varianty `powered`. Detektor položený vedle napájení si zaznamená, že je napájený, ale událost nespustí, pokud `detectorOnPlace` není `true`. Přidání `detector` k blokům, které už stojí, je načte nenapájené a začnou hlásit při své další aktualizaci sousedů. Odebrání `detector` z balíčku načte každý detektor jako obyčejný blok, bez jeho stavu `powered`.

### Komprimované vrstvy

*bloky*

`compressable` skládá vrstvy na soubor bloku. První varianta souboru je vrstva 0 a každá vrstva n od 1 do 20 je vlastní blok `<name>_compressed_<n>`. Proto na soubor připadá jen jedna sada vrstev. Tvrdost i odolnost rostou s každou vrstvou, každá vrstva dropne sama sebe a nástroj i zvuk se berou ze základu.

Každá vrstva dostane také tag položky a bloku `c:compressed/<name>/<n>x` a texturu tmavší než vrstva pod ní, s rostoucím rámečkem. Základ, který hoří, dává každé vrstvě desetinásobek doby hoření vrstvy pod ní, nejvýše 2147483647.

Blok `container` ani blok s `detector` nemůže být základem, protože vrstvy jsou obyčejné bloky bez obojího. RDPL zapíše chybu a pro něj žádné vrstvy nevytvoří.

Soubor bez vlastního bloku může místo toho komprimovat položku, pomocí `item`. Vrstva 0 je pak blok, který RDPL vytvoří, `<name>_compressed_0`: devět položek z něj vyrobí jeden a ten se vyrobí zpět na devět. Jeho textura je vlastní textura položky na pozadí v barvě položky, ztmavená. Jako u Additional Compression má vrstva 0 tvrdost 6 a hoří desetkrát déle než jedna položka, a tagy začínají na `1x` pro vrstvu 0.

Chcete-li vrstvy nakreslit sami, přidejte PNG na místo, kde by je RDPL nakreslil: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, kde `<namespace>` je jmenný prostor souboru a `<n>` je číslo vrstvy. RDPL kreslí jen vrstvy, které vaše balíčky nedodávají, takže můžete nahradit jednu vrstvu nebo všechny. Chcete-li zachovat ztmavení a rámeček RDPL, ale začít z jiného obrázku, dejte souboru místo toho `texture` a každá vrstva se z něj sestaví.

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
  "variants": { "slate": { "hardness": 1.5 } },
  "compressable": { "layers": 9 }
}
```

| Klíč      | Povinné                     | Hodnota                                 | Výchozí       | Co dělá                                                                                                                                                                                                                                                    |
| --------- | --------------------------- | --------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | ano                         | 1 až 20                                 |               | Kolik vrstev postavit nad vrstvu 0. Snížení později ponechá položené bloky; ID odebraných vrstev se čtou jako nejvyšší zbývající vrstva                                                                                                                    |
| `of`      | jen bez `variants` a `item` | `id`, například `minecraft:cobblestone` | žádný         | Blok, který se komprimuje v souboru bez `variants`: blok jiného modu, vanilla blok nebo blok, který definuje pack                                                                                                                                          |
| `item`    | jen bez `variants` a `of`   | `id`, například `minecraft:flint`       | žádný         | Položka, která se komprimuje v souboru bez `variants`: položka jiného modu nebo vanilla položka. Vrstva 0 je blok, který RDPL vytvoří z devíti kusů                                                                                                        |
| `texture` | ne                          | cesta k textuře                         | model základu | Základní textura, ze které se vrstvy staví, použitá místo textury, kterou RDPL čte z modelu základu nebo položky                                                                                                                                           |
| `recipes` | ne                          | boolean                                 | `true`        | `true` přidá recepty `<name>_compress_<n>` a `<name>_decompress_<n>`: devět z vrstvy n-1 ve tvaru 3x3 na jednu z vrstvy n a jedna zpět na devět. U `item` mění `_compress_0` a `_decompress_0` devět položek na vrstvu 0 a zpět. `false` nepřidá ani jeden |

### Klíče variant

*bloky*

| Klíč            | Povinné    | Hodnota                              | Výchozí         | Co dělá                                                                                                                                                                                     |
| --------------- | ---------- | ------------------------------------ | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | ne         | desetinné číslo                      | `1.0`           | Jak dlouho trvá ho rozbít. Obsidián má `50`, `-1` je nerozbitný                                                                                                                             |
| `resistance`    | ne         | desetinné číslo                      | `5.0`           | Odolnost proti výbuchu tak, jak ji čte 1.12.2: blok si ponechá tři pětiny hodnoty, takže `10` dá kameni jeho `6`                                                                            |
| `light`         | ne         | 0 až 15                              | `0`             | Vyzařované světlo                                                                                                                                                                           |
| `harvestLevel`  | ne         | 0 až 4                               | `0`             | Úroveň nástroje bloku `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` nebo `wall`, místo `harvestToolLevel` souboru. Ostatní typy se řídí hodnotou souboru |
| `rarity`        | ne         | `common`, `uncommon`, `rare`, `epic` | `common`        | Barva názvu v popisku                                                                                                                                                                       |
| `maxSize`       | ne         | 1 až 64                              | `64`            | Velikost stacku                                                                                                                                                                             |
| `tags`          | ne         | seznam id tagů                       | žádný           | Tagy bloků a předmětů, do kterých se tato varianta zapíše, například `forge:ores/ruby` na 1.20.1 nebo `c:ores/ruby` na 1.21.1. Soubory tagů se generují za tebe                             |
| `drops`         | ne         | seznam dropů                         | dropne sám sebe | Co rozbití vydá                                                                                                                                                                             |
| `contactDamage` | ne         | objekt                               | ze souboru      | Nahradí `contactDamage` souboru pro tuto variantu; `{ "amount": 0 }` ho vypne                                                                                                               |
| `container`     | ne         | objekt s `rows` a `columns`          | hodnota souboru | U bloku kontejneru vlastní velikost této varianty. Viz [Kontejnery](#kontejnery)                                                                                                            |
| `portal`        | jen portál | objekt                               | ze souboru      | Vlastní portál této varianty místo portálu souboru, zapsaný jako v [Portály a brány](06-the-world.md#portály-a-brány). Soubor stále potřebuje vlastní                                       |

**Názvy jsou trvalé.** Klíč varianty se zapíše do každého uloženého světa, který ji obsahuje. Pozdější přejmenování promění umístěné bloky ve vzduch, pokud [přejmenování v registru](02-how-packs-work.md#přejmenování-v-registru) nepřiřadí starý název novému. Soubor může držet tolik variant, kolik chce; každá je samostatný blok a klíč `meta` z balíčku pro 1.12.2 se ignoruje s poznámkou v logu.

### Dropy

*bloky*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Klíč          | Povinné       | Hodnota                   | Výchozí                                       | Co dělá                                                                                                                                                                                                                                                                                   |
| ------------- | ------------- | ------------------------- | --------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | jedno ze dvou | název bloku nebo předmětu |                                               | Co vypadne                                                                                                                                                                                                                                                                                |
| `entity`      | jedno ze dvou | název entity              |                                               | Entita vypuštěná při rozbití bloku, místo předmětu                                                                                                                                                                                                                                        |
| `amount`      | ne            | celé číslo nebo rozsah    | `1`                                           | Kolik                                                                                                                                                                                                                                                                                     |
| `chance`      | ne            | 0 až 100                  | `100`, nebo `0`, když je `guaranteed` `false` | Jak často k dropu vůbec dojde                                                                                                                                                                                                                                                             |
| `weight`      | ne            | celé číslo                | `0`                                           | Nad nulou položka vstoupí do banku, který dá právě jeden drop. Viz níže                                                                                                                                                                                                                   |
| `bonusChance` | ne            | seznam celých čísel       | žádný                                         | Seznam procentuálních šancí, jedna na úroveň Štěstí počínaje úrovní bez Štěstí. Každá je šance, že drop padne ještě jednou, stejné množství znovu, losovaná na stejných kostkách jako `chance`, takže nikdy nepřidá víc než jeden navíc. Poslední položka platí i pro vyšší úrovně Štěstí |
| `guaranteed`  | ne            | boolean                   | `true`                                        | Starší zkratka pro `chance`. `true` je `100`, `false` je `0`                                                                                                                                                                                                                              |

Každá položka bez `weight` se rozhoduje sama za sebe, takže blok se třemi takovými položkami může dropnout všechny tři, nebo žádnou. Dej položkám `weight` a přestanou být nezávislé: vytvoří jeden bank, z něhož se při každém rozbití bloku vybere právě jedna, přičemž šance odpovídají poměru vah. Ve výše uvedeném příkladu sdílejí diamant a smaragd bank v poměru jedna ku čtyřem, takže vždy vypadne jeden z nich a smaragd v pěti případech ze čtyř, zatímco rubín a uhlí se rozhodují zvlášť a rybenka je opět samostatná věc. Předměty a entity se sdružují odděleně, takže vážený předmět a vážená entita spolu nesoutěží.

Záznam, který uvádí `entity`, vypustí jednu tam, kde blok stál, otočenou náhodným směrem, a moba dostane obvyklé spawnovací zacházení podle místní obtížnosti, takže přijde s výbavou a efekty, které by měl. `amount` rozhoduje kolik, `chance` jak často, `weight` ho zařadí do banku entit. Děje se to při rozbití bloku, ať se rozbil jakkoli, takže výbuch nebo píst je vypustí stejně jako krumpáč. `bonusChance` a štěstí entitě nic neříkají a ignorují se.

Drop, který uvádí `block` i `entity`, použije entitu a napíše to do logu.

Dropy se zapíšou do vygenerované tabulky kořisti, `loot_tables/blocks/<name>.json` pod namespace balíčku, pokud balíček nedodává vlastní na téže cestě; v tom případě blok používá soubor balíčku a `drops` se nečte.

### Růst

*bloky*

Pro `crop`, `flower`, `cane` a `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Klíč              | Povinné | Hodnota                                   | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                          |
| ----------------- | ------- | ----------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `produceCount`    | ne      | celé číslo, nebo `{ "min": 0, "max": 2 }` | `1`                  | Jen plodina. Kolik kusů plodiny vydá plně vyrostlá plodina, losuje se při každé sklizni. `min` 0 může nevydat nic. Semena se nemění. S `tall` a `produceFrom: all` ho losuje i každá zralá část                                                                                                  |
| `stages`          | ne      | celé číslo                                | `16`                 | Růstové fáze, než je hotovo. Liána se pokusí vyrůst při jednom náhodném tiku z tolika                                                                                                                                                                                                            |
| `spread`          | ne      | celé číslo                                | `0`                  | Jen liána. `0` nebo `1` vypne šíření do stran. Nad tím se liána rozšíří o jeden blok do strany, jen dokud stojí méně než tolik stejných lián, včetně ní samé, do dvou bloků do stran a jednoho nahoru či dolů od ní, takže vyšší číslo ji nechá růst hustěji. Nikdy nesahá dál než na další blok |
| `maxHeight`       | ne      | celé číslo                                | `3`                  | Třtina a liána. Jak vysoký sloupec roste, nebo jak daleko liána visí dolů; liána s `1` neroste ani se nešíří                                                                                                                                                                                     |
| `soil`            | ne      | seznam názvů bloků                        | obvyklá pro daný typ | Na čem stojí                                                                                                                                                                                                                                                                                     |
| `drop`            | ne      | název předmětu                            | žádný                | Třtina a liána. Co dropne při rozbití; květina dropne sama sebe                                                                                                                                                                                                                                  |
| `dropCount`       | ne      | celé číslo                                | `1`                  | Třtina a liána. Kolik                                                                                                                                                                                                                                                                            |
| `needsSky`        | ne      | boolean                                   | `false`              | `true`: roste jen tam, kde je vidět obloha. `false`: oblohu nepotřebuje                                                                                                                                                                                                                          |
| `needsWater`      | ne      | boolean                                   | `false`              | `true`: roste jen poblíž vody. `false`: vodu nepotřebuje                                                                                                                                                                                                                                         |
| `waterRange`      | ne      | celé číslo                                | `1`                  | Jak daleko smí ta voda být                                                                                                                                                                                                                                                                       |
| `damage`          | ne      | boolean                                   | `false`              | `true`: zraňuje cokoli, co se jí dotkne. `false`: nezraňuje                                                                                                                                                                                                                                      |
| `damageAmount`    | ne      | desetinné číslo, půlsrdce                 | `1.0`                | Jak moc zraňuje                                                                                                                                                                                                                                                                                  |
| `breaksNeighbors` | ne      | boolean                                   | `false`              | `true`: rozbíjí bloky umístěné vedle, jako kaktus. `false`: nerozbíjí                                                                                                                                                                                                                            |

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

**Jak se láme.** Část stojí jen na základu nebo na části pod sebou. Rozbití čehokoli pod částí ji shodí, z jakékoli příčiny, a každá část dropne jednou podle svého pravidla. S `regrow` nastaveným na `false` hráč, který rozbije část, rozbije i základ; část ztracenou jinak základ dopěstuje zpět. Rozbití v kreativu nedropne nic. Kostní moučka použitá na kteroukoli část působí na základ.

**Rámeček a vzhled.** Žádná část nemá kolizi. Základ si drží vanilla rámeček plodiny podle věku až do svého prvního věku z `rise`, pak je to plný blok, a část je plný blok zmenšený o dva pixely z každé strany. Výběr bloku na části dá semínko, u květiny předmět základu. Části jsou samostatné bloky a jejich blockstaty a modely se generují z textur pojmenovaných v [Modely, stavy bloků a textury](#modely-stavy-bloků-a-textury): `<name>_part<n>_stage<age>` u plodiny, kreslená podle `age`, a `<name>_part<n>` u květiny, obojí s texturou základu jako záložní. Stonek nakresli na základ a střední části a klas na vrchní.

### Šíření

*bloky*

Pro bloky typu `basic` a `ore`. Blok, který uvádí bloky, na něž se šíří, se chová jako tráva šířící se na hlínu.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Klíč          | Povinné | Hodnota            | Výchozí | Co dělá                                                        |
| ------------- | ------- | ------------------ | ------- | -------------------------------------------------------------- |
| `spreadsOnto` | ne      | seznam názvů bloků | žádný   | Bloky, na něž se šíří. První z nich je to, na co se vrací zpět |

Blok přijímá náhodné tiky a řídí se vanilla trávou. Kde je světlo nad ním 9 nebo víc, udělá na tik čtyři pokusy na náhodné místo až o jeden blok do každé strany a od tří bloků pod ním do jednoho nad ním. Místo se promění v tento blok, pokud je to uvedený blok, světlo nad místem je 4 nebo víc a blok nad ním blokuje nejvýše 2 světla. Kde je světlo nad ním pod 4 a blok nad ním blokuje víc než 2 světla, promění se zpět v první uvedený blok. `minecraft:dirt` je jen obyčejná hlína a `minecraft:coarse_dirt` je hrubá hlína.

### Sazenice

*bloky*

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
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

| Klíč         | Povinné | Hodnota            | Výchozí                | Co dělá                                                                                                                                                                                    |
| ------------ | ------- | ------------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `soil`       | ne      | seznam názvů bloků | žádný                  | Na čem poroste                                                                                                                                                                             |
| `stages`     | ne      | celé číslo         | `2`                    | Růstové fáze, než se stane stromem                                                                                                                                                         |
| `chance`     | ne      | celé číslo         | `7`                    | Jeden z N na náhodný tik                                                                                                                                                                   |
| `light`      | ne      | 0 až 15            | `9`                    | Potřebná úroveň světla                                                                                                                                                                     |
| `log`        | ne      | název bloku        | `minecraft:oak_log`    | Blok kmene                                                                                                                                                                                 |
| `leaves`     | ne      | název bloku        | `minecraft:oak_leaves` | Blok listí                                                                                                                                                                                 |
| `height`     | ne      | celé číslo         | `4`                    | Výška kmene                                                                                                                                                                                |
| `vines`      | ne      | boolean            | `false`                | `true`: nechá z listí viset liány. `false`: liány nevěší                                                                                                                                   |
| `structure`  | ne      | `namespace:name`   | žádný                  | Vyroste v tuto šablonu místo vygenerovaného stromu                                                                                                                                         |
| `structures` | ne      | seznam             | žádný                  | Několik šablon, do nichž vyroste, při každém růstu se vybere jedna. Každý záznam je `{ "structure": "namespace:name", "weight": 3 }` nebo holý název pro stejné šance. Přebíjí `structure` |

**Rostoucí stromy.** Dej sazenici seznam `trees` a ta už nespadne jako celý strom. Po vlastních fázích začne strom, který roste po několika blocích, až do konečného tvaru, který uvedeš. Každý klíč níže je volitelný a bez `trees` se žádný z nich nečte, takže sazenice funguje jako výše. Když je `trees` přítomen, `structure` a `structures` se ignorují a načtení zapíše jedno varování.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
| `bonemealChecks` | ne                | logická hodnota         | `false`                                                           | `true`: krok kostní moučkou potřebuje i podmínky. `false`: nepotřebuje, ale místo se vždy kontroluje                                                                                                                                                                                                         |
| `biomes`         | ne                | seznam id biomů         | jakýkoli biom                                                     | Strom roste jen v těchto biomech                                                                                                                                                                                                                                                                             |
| `needsSky`       | ne                | logická hodnota         | `false`                                                           | `true`: jako u rostlin, růstový vrchol musí vidět oblohu. `false`: oblohu nepotřebuje                                                                                                                                                                                                                        |
| `needsWater`     | ne                | logická hodnota         | `false`                                                           | `true`: jako u rostlin, voda musí být blízko základu. `false`: vodu nepotřebuje                                                                                                                                                                                                                              |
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Pole               | Hodnota                                    | Výchozí                                                                                                        | Co dělá                                                                                                                                                              |
| ------------------ | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` šablony                   | žádný                                                                                                          | Konečný tvar je šablona, vycentrovaná na sazenici jako `structure` výše, pak zrcadlená a otočená kolem svého středového sloupce. Kmen na tomto sloupci musí stát     |
| `turns`, `mirrors` | seznamy, jako u `turns` a `mirrors` otisku | jen `none`                                                                                                     | Vybere se jednou, když strom začne. Čte je jen položka `structure`; jinde zapíšou jedno varování                                                                     |
| `vanilla`          | `minecraft:<name>_sapling`                 | žádný                                                                                                          | Konečný tvar je strom, který by na tomto místě vyrostl z té vanilla sazenice, s vanilla šancemi a jejím pravidlem 2x2. Id z jiného modu je chyba a položka se zahodí |
| `own`              | `true`                                     | žádný                                                                                                          | Konečný tvar je strom, který sám vyroste přiřazená sazenice. Tvůj blok použije svůj vygenerovaný strom; vanilla sazenice použije svůj vlastní, jako u `vanilla`      |
| `inSteps`          | logická hodnota                            | `true` u `structure`, `vanilla` a `own` na vanilla nebo RDPL sazenici; `false` u `own` na sazenici jiného modu | `true` roste strom po krocích. `false` postaví tvar celý, když strom začne, takže modový strom roste tak, jak ho jeho mod nakreslil, pokud se nerozhodneš jinak      |
| `weight`           | celé číslo, 1 nebo více                    | `1`                                                                                                            | Jeho podíl při výběru                                                                                                                                                |

## Kontejnery

*bloky a předměty*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Nastavení         | Typ               | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rows`            | celé číslo        | `3`      | Kolik řad slotů, 1 až 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `columns`         | celé číslo        | `9`      | Kolik slotů v řadě, 1 až 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootTable`       | text              | prázdný  | Tabulka kořisti losovaná do bloku poprvé, když se cokoli dostane k jeho obsahu, hráč ho otevře, násypka, komparátor nebo jeho rozbití, přesně jako se plní truhla v dungeonu. Kontejner, který hráč umístí, ji nikdy nelosuje. Prázdná hodnota ho nechá začít prázdný                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `chestModel`      | boolean nebo text | `false`  | `true`: kreslí se jako truhla s víkem, které se otevírá, s vanilla grafikou truhly; název textury jako `mypack:entity/chest/strongbox` použije místo toho tvůj vlastní list truhly, pro umístěný blok i pro předmět. `false`: kreslí se jako obyčejný blok z tvé vlastní textury. Blok s modelem truhly má také `opaque` ve výchozím stavu `false`, jako vanilla truhla, takže se na bloku neodřízne světlo a truhla se nekreslí tmavá                                                                                                                                                                                                                                                                                                                                                                                               |
| `facing`          | boolean           | `false`  | `true`: položený blok se otočí přední stranou, tedy severní stranou modelu, k hráči. Na 1.12.2 musí varianty uvést váš soubor blockstate, například `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; na novějších verzích model otáčí vygenerovaný blockstate a `facing` může uvést i váš vlastní. Otáčejí ho i struktury. Jen pro blok; na předmětu nebo společně s `chestModel` či `shulkerModel` se zapíše chyba                                                                                                                                                                                                                                                                                                                                                                            |
| `shulkerModel`    | boolean nebo text | `false`  | `true` ji kreslí jako krabici shulkeru, jejíž víko se při otevírání zvedá a otáčí, se zvuky otevírání a zavírání vanilla shulkerové schránky a s vanilla grafikou fialové barvy; název textury, například `minecraft:entity/shulker/shulker_red`, nebo vlastní list rozložený jako vanilla ji nakreslí místo toho, pro umístěný blok i pro předmět. Schránka je obrácená ke straně bloku, na kterou byla umístěna, jako vanilla shulkerová schránka, takže na podlaze stojí, na stropě visí a u stěny leží na boku. Výchozí `opaque` je `false`, jako u `chestModel`. Když nastavíte obojí, kreslí se truhla a `shulkerModel` se ignoruje, s chybovým řádkem v logu. `false` kreslí podle `chestModel`                                                                                                                               |
| `guiTexture`      | text              | prázdný  | Tvůj vlastní obrázek pozadí obrazovky. Prázdná hodnota ho nakreslí z vanilla obrazovky truhly v takové velikosti, jakou řady a sloupce potřebují                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `guiWidth`        | celé číslo        | žádný    | Jak široká je obrazovka, kreslená od levého horního rohu toho obrázku čteného jako list 256 na 256, povinné s `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `guiHeight`       | celé číslo        | žádný    | Jak vysoká je obrazovka, povinné s `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `keepContents`    | boolean           | `false`  | `true`: rozbitý blok vypadne jako jediný předmět, který si ponechá vše, co v něm bylo, stejně jako shulkerová schránka, a když se ten předmět položí, vše se vrátí na místo. Vypadne jako on sám místo jakéhokoli seznamu `drops`, jakýmkoli nástrojem i při výbuchu, ponechá si jméno z kovadliny a nestohuje se; hráč v tvořivém režimu, který rozbije prázdný, nedostane nic. Popisek předmětu ukazuje, kolik stacků obsahuje. Nevejde se do jiného kontejneru z balíčku ani do neseného a násypka ho do bloku s `keepContents` nevloží, takže se nic nevnořuje; předmět kontejneru, který už uvnitř byl, při rozbití bloku vypadne. Jen pro bloky; `false`: obsah se rozsype jako dosud                                                                                                                                          |
| `ender`           | boolean           | `false`  | `true` otevře vlastní úložiště hráče místo vlastních slotů kontejneru, jako truhla Endera. `false` ponechá kontejner s vlastními sloty. Každý kontejner s `ender`, blok i předmět, držený nebo nošený v Curios slotu, otevře stejné úložiště, a co kdo vloží, patří jen jemu, pokud `enderOwner` nezvolí jiné úložiště. Úložiště se ukládá se světem, jedno na hráče napříč všemi dimenzemi, zachová se po smrti a má až 108 slotů; kontejner ukazuje prvních `rows` × `columns` z nich, takže menší kontejner ostatní skryje, aniž by o ně přišel. `lootTable` a `keepContents` se u něj ignorují, s chybovým řádkem, který to oznámí. Trychtýř nebo roura do něj nemohou vkládat předměty, pokud `enderAutomation` není `true`                                                                                                     |
| `enderAutomation` | boolean           | `false`  | `true`, jen u bloku s `ender`: trychtýře, roury a komparátory pak pracují s úložištěm hráče, který blok položil, ať je online, nebo ne: vkládají do něj předměty, vybírají je a čtou, jak je plné, přes prvních `rows` × `columns` slotů. Kdokoli blok otevře, stále vidí své vlastní úložiště. Blok položený jiným než hráčem, nebo položený dříve, než bylo tohle `true`, ve starší verzi, nemá vlastníka a zůstává pro automatiku uzavřený, dokud se nerozbije a nepoloží znovu. Bez `ender` se ignoruje s chybovým řádkem. `false`: trychtýř nebo roura do něj nemohou vkládat předměty                                                                                                                                                                                                                                          |
| `contentsLine`    | boolean           | `false`  | Jen u předmětu: `true` přidá předmětu řádek popisku `Obsahuje 3 stacky`, počítající stacky, které drží, stejně jako to už dělá blok s `keepContents`. `false` na předmětu takový řádek neukazuje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderChest`      | boolean           | `false`  | `true` u kontejneru s `ender`, nejvýše 27 sloty, `enderOwner` `player` a bez `enderAutomation`: otevře vanilla ender truhlu vlastníka místo hráčova vlastního úložiště, dokud je vlastník online. U jiného kontejneru se to zapíše do logu a ignoruje. `false`: otevře hráčovo vlastní úložiště                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `enderOwner`      | text              | `player` | U kontejneru s `ender`: čí úložiště se otevře. `player`: úložiště toho, kdo ho otevírá. `team`: jedno úložiště sdílené týmem otevírajícího. `placer`: úložiště hráče, který blok položil, pro všechny. Bez týmu, nebo bez položícího, jako u nošeného předmětu, se otevře vlastní úložiště otevírajícího. U kontejneru bez `ender` se to zapíše do logu a ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tooltip`         | boolean           | `false`  | `true`: předmět dostane šedé řádky nápovědy o kontejneru: čí úložiště ender otevírá, jako co pokládá nebo na co se čistí, zbývající použití a Curios slot, každý jen tam, kde platí. Při zapnutém `vanillaClients` se žádný nezobrazí. `false`: žádné takové řádky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `blacklist`       | seznam textu      | žádný    | Předměty, které nejdou vložit, jako id předmětů nebo `#` tagy předmětů. Kliky, shift-kliky a násypky je odmítnou. Kontejnerové předměty a schránky typu shulkeru, které si ponechávají obsah, jsou už odmítány vždy                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `uses`            | celé číslo        | `0`      | U nošeného kontejnerového předmětu, kolikrát jde otevřít. Každé otevření spotřebuje jedno; na limitu zůstane v inventáři a odmítne se otevřít. Ukazatel ukazuje, co zbývá. `0` znamená neomezeně. Blok to ignoruje, s chybovým řádkem, který to říká                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornOut`         | text              | `keep`   | Co udělá nošený kontejner, když mu dojdou `uses`: `keep` zůstane a odmítne se otevřít, `break` se při poslední otevření spotřebuje. Obsah úložiště endera se nikdy neztratí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `washesTo`        | text              | prázdný  | Pravý klik na kotel s vodou tímto předmětem ho promění v předmět uvedený zde, `modid:item`, přičemž si ponechá obsah, jméno a vše ostatní, co je na něm uloženo. Voda v kotli klesne o jednu úroveň, jako u kožené zbroje, i v kreativním režimu. Oba předměty musí mít stejné `rows`, `columns` a `ender`, jinak chybový řádek v logu to řekne a nic se nevypere. Plížení to přeskočí. Prázdné: kotel nedělá nic                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `placesAs`        | text              | prázdné  | Plížení a pravé kliknutí na blok tímto předmětem ho položí jako blok kontejneru uvedený zde, `modid:block`, se vším uvnitř a jeho názvem, a předmět se spotřebuje. Metadata stacku vyberou variantu bloku se stejným číslem. Blok potřebuje `keepContents` (nebo `ender`, pak i předmět potřebuje `ender`) a stejné `rows` a `columns`, jinak se zapíše chybový řádek a předmět se nepoloží. Rozbití toho bloku vrátí tento předmět i s obsahem místo vlastního předmětu bloku. Opotřebení předmětu (`uses`) zůstává v položeném bloku a vrací se s vypadlým předmětem: každé otevření bloku spotřebuje jedno použití, v tvořivém režimu žádné, a na konci platí `wornOut`, kde `break` blok odstraní a nevypadne žádný předmět, jen obsah, který v něm byl. Bez plížení se předmět otevře jako dřív. Prázdné: předmět nejde položit |
| `rename`          | boolean           | `false`  | `true`: obrazovka předmětu dostane malé tlačítko `Aa` v liště nadpisu. Otevře textovou obrazovku; Hotovo pojmenuje předmět (až 35 znaků, jako kovadlina) a obrazovku znovu otevře s novým jménem v nadpisu, prázdné jméno ho smaže. Funguje pro předmět v ruce, nošený ve slotu Curios nebo v `ender`. Potřebuje tento mód na klientovi; klient bez něj tlačítko nikdy neuvidí. `false`: žádné tlačítko                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornModel`       | boolean           | `false`  | `true`, s nastaveným `curioSlot`: když je předmět nošen ve slotu Curios, kreslí se na zádech nositele s vlastním modelem předmětu, pro každého hráče, včetně vás samotných ve třetí osobě. Kreslí se jen první takto nošený předmět a nic se nekreslí, když je nositel neviditelný. Potřebuje tento mód na klientovi; klient bez něj na zádech nic nevidí a nic jiného se nemění. `false`: nic se nekreslí                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `curioSlot`       | text              | prázdný  | Jen u předmětu: slot Curios, do kterého ho lze nasadit, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` nebo libovolný slot, který přidá jiný mód. Batoh obvykle bere `back`. Ignoruje se, přičemž všechno ostatní o předmětu dál funguje, když Curios není nainstalován. Klíč `bauble` z 1.12.2 se čte jako tento a bere názvy Baubles: `amulet` se stane `necklace`, `ring` dá dva sloty na prsten, `belt`, `head`, `body` a `charm` si ponechají názvy a `trinket` pasuje do každého z těchto slotů. Jakýkoli jiný název nechá předmět nenošený s chybovým řádkem                                                                                                                                                                                                                                                     |

Položený blok kontejneru může mít velikost podle své varianty. Zde má blok 3 krát 9, varianta `big` 6 krát 9 a varianta `wide` 3 krát 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Klíč      | Typ | Výchozí       | Co dělá                                                                                     |
| --------- | --- | ------------- | ------------------------------------------------------------------------------------------- |
| `rows`    | int | hodnota bloku | Řádky této varianty po položení, 1 až 9; jiné hodnoty se na to oříznou s chybovým řádkem    |
| `columns` | int | hodnota bloku | Sloupce této varianty po položení, 1 až 12; jiné hodnoty se na to oříznou s chybovým řádkem |

U varianty bloku se může měnit jen velikost; každý jiný klíč se ohlásí jako neznámý. Varianta bez `container` si nechává velikost bloku a blok bez `container` ji ignoruje s chybovým řádkem. Velikost se čte, když se kontejner položí, otevře, vylepší nebo postaví z neseného předmětu, takže `placesAs` neseného kontejneru musí mít stejnou velikost jako aspoň jedna varianta bloku a varianta se tím předmětem položí, jen když její velikost odpovídá. Vylepšení na variantu se odmítne, když je menší než vylepšovaný kontejner.

**Devět řad krát dvanáct je strop**, nejvíc, co obrazovka unese. Balíček, který žádá víc, se na něj ořízne s chybovým řádkem, který to říká. Jedno upozornění k nejvyšší: obrazovka s devíti řadami měří 276 pixelů a displej 1080 při měřítku GUI `auto` dává 270, takže se nahoře a dole ořízne o tři pixely; měřítko 3 ji ukáže celou.

**Obrazovka se kreslí, nedodává.** Kontejner o devíti sloupcích nebo méně a šesti řadách nebo méně používá vanilla obrazovku truhly tak, jak je, takže vypadá přesně jako truhla té velikosti. Cokoli většího se při kreslení sestaví ze stejného obrázku, horní okraj, řada slotů opakovaná podle potřeby a spodek s hráčovým vlastním inventářem, takže balíček může žádat velikosti, které žádná vanilla obrazovka nepokrývá, aniž by dodával vlastní obrázek. `guiTexture` to všechno přebíjí tam, kde balíček chce vlastní vzhled, a pak `guiWidth` a `guiHeight` musí říct, jak je velký, jinak se použije nakreslený a chybový řádek to oznámí.

**Co blok dělá.** Zachová obsah přes uložení a znovunačtení, dropne ho při rozbití, odpovídá komparátoru podle zaplnění a pamatuje si řady a sloupce, s nimiž vznikl, takže jejich pozdější změna v balíčku nechá kontejnery už ve světě tak, jak byly. Předmět kontejneru ani blok kontejneru nelze vložit do kontejneru. `chestModel` mu dává také zvuk otevření truhly a animaci víka; bez něj se blok kreslí ze své vlastní textury jako každý jiný blok, takže bedna, sud i skříňka fungují.

**Ender kontejner je jedno úložiště na hráče.** Nastavení `ender` na `true` u kontejneru, který už něco obsahuje, nechá ty věci tam, kde jsou: předmět je drží mimo dohled a znovu se objeví, když je `ender` `false`; blok je při rozbití vyhodí. Obsah úložiště není v předmětu, takže ender batoh můžete zahodit, ztratit nebo vyměnit a jeho obsah nepůjde s ním. Bez `enderAutomation` může násypka stále vytáhnout, co blok obsahoval před nastavením `ender` na `true`, a komparátor čte tyto zbytky, ne úložiště. S ním si blok pamatuje, kdo ho postavil, a vše, co násypka nebo roura přesune, jde dovnitř nebo ven z úložiště toho hráče, stejného, jaké otevírají jeho váčky a další ender bloky.

**Barvení truhly.** List truhly je obyčejná textura, takže ji pixelová mapa dokáže přebarvit bez kreslení jediného pixelu: `extends` ji a dej jí `tint`, pak tu mapu pojmenuj v `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Předmět kontejneru je váček**, předmět typu `container` nesoucí stejný objekt `container` s `rows` a `columns`; otevře se pravým kliknutím a obsah si drží, i když mění majitele. Bez objektu `container` drží jednu řadu po devíti. Dej mu `curioSlot` a tam, kde je Curios nainstalován, půjde do toho slotu a klávesa ho otevře, aniž by se sundal, ve výchozím stavu `V`, přenastavitelná pod Resource Data Pack Loader v ovládání. Další stisk, když je nošený kontejner už otevřený, přejde na další, který neseš, a obtočí se, takže jsou dosažitelné všechny, které máš najednou na sobě. Klávesa se objeví jen tehdy, když je přítomno Curios, a všechno ostatní o předmětu, pravé kliknutí i jeho inventář, funguje, ať je, či není. Nositelnost váčku se za tebe zapíše do tagu Curios pro ten slot.

**Tabulka kořisti se plní při prvním použití**, ne když se blok umístí, což ho činí užitečným ve struktuře: kdo ho otevře první, dostane výsledek losování, a stejně ho vylosuje i násypka nebo komparátor, který se k němu dostane dřív. Stejnou tabulku lze použít přes `lootTable` u tvaru otisku nebo pozemku vesnice, takže balíček může tyto bloky umisťovat při generování světa a stejně je zásobit.

**Nosit lze jakýkoli předmět.** `curioSlot` je také klíč předmětu, nejen kontejneru, takže prsten, náhrdelník nebo talisman kontejner nepotřebuje. Předmět jde do tohoto slotu Curios a dokud v něm je, `wornEffects` a `wornAttributes` působí na toho, kdo ho nosí. Klíč `bauble` z 1.12.2 se čte jako `curioSlot`.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

Položka v `wornEffects` bere `potion`, `amplifier`, `ambient` a `showParticles`, které je tady `false`. Nemá `duration`: efekt se udržuje, dokud se předmět nosí, a po sundání vyprchá za jednu až dvě sekundy. Položka v `wornAttributes` bere `attribute`, `amount` a `operation`, kde `0` přičítá, `1` násobí základ a `2` násobí celek, a změna se sundáním předmětu odebere. Není tu `uuid`: změna je pojmenovaná podle předmětu, takže dva stejné nošené předměty sdílejí jednu změnu a nesčítají se. Obojí se čte jednou za sekundu a nikdy se neukládá s hráčem.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Nastavení      | Typ            | Výchozí  | Co dělá                                                                                                                                                                                                           |
| -------------- | -------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | seznam objektů | žádný    | Změny, které tento předmět umí provést, každá jako `fromBlock` a `toBlock`. Použije se první záznam, jehož `fromBlock` sedí                                                                                       |
| `fromBlock`    | text           | žádný    | Blok kontejneru, na který předmět působí                                                                                                                                                                          |
| `toBlock`      | text           | žádný    | Blok kontejneru, ve který se promění. Musí mít alespoň tolik slotů                                                                                                                                                |
| `fromItem`     | text           | žádný    | Nesený předmět kontejneru, se kterým cesta pracuje, jako id předmětu, například `mypack:backpack`. Používá se s `toItem` místo `fromBlock` a `toBlock`                                                            |
| `toItem`       | text           | žádný    | Předmět kontejneru, na který se promění, zapsaný stejně. Musí mít alespoň tolik slotů                                                                                                                             |
| `consume`      | boolean        | `true`   | `true`: spotřebuje při každém vylepšení jeden předmět. `false`: žádný předmět se nespotřebuje. Hráč v kreativním režimu žádný nespotřebuje                                                                        |
| `unopenedLoot` | text           | `refuse` | Co dělat s kontejnerem, jehož kořist se ještě nevygenerovala. `refuse` požádá hráče, aby ho nejdřív otevřel; `carry` přenese čekající tabulku kořisti, takže se vygeneruje při prvním otevření většího kontejneru |

Každý záznam v `paths` může navíc nastavit tyto hodnoty, které určují, jak se obsah přesouvá.

| Nastavení cesty | Typ         | Výchozí     | Co dělá                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------- | ----------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`      | text        | `container` | Co cesta přesouvá. `container` je změna mezi dvěma kontejnery tohoto načítače; `slots` přesouvá předměty přes inventář, takže funguje s jakýmkoli úložným blokem z jakéhokoli modu; `nbt` ponechává uložená data bloku beze změny, pro dva bloky, které ukládají stejně. Pravidlo o slotech u `toBlock` platí pro `container` a pro `slots`, pokud není `fewerSlots` nastaveno na `fit` |
| `linked`        | text        | `refuse`    | U cesty `slots` určuje, co dělat s dvojitou truhlou nebo jiným blokem, který sdílí úložiště s dalším. `refuse` ji odmítne; `half` vylepší jen blok, na který se kliklo. Cesta `nbt` ji odmítne vždy                                                                                                                                                                                     |
| `fewerSlots`    | text        | `refuse`    | U cesty `slots` určuje, zda je povolen cíl s menším počtem slotů, než kolik ukazuje starý blok. `refuse` ho odmítne; `fit` uloží předměty do slotů, které jsou k dispozici, a stále odmítne, pokud se nevejdou všechny                                                                                                                                                                  |
| `strict`        | boolean     | `true`      | `true`: u cesty `slots` odmítne to, co nelze přesunout přesně: tekutinu, včetně paliva, které blok drží jen v uložených datech, a blok, jehož sloty ukazují jiné předměty, než jaké ukládá. `false`: přesune, co sloty ukazují                                                                                                                                                          |
| `state`         | text        | `carry`     | U cesty `slots` nebo `nbt` určuje stav nového bloku. `carry` převezme směr, osu, otočení a zaplavení starého bloku tam, kde je nový má; `named` mu dá stav zapsaný v `toBlock`. `toBlock` se závorkami se vždy bere tak, jak je zapsán                                                                                                                                                  |
| `advancement`   | text        | prázdné     | Postup, který musí hráč získat, aby mohl tuto cestu použít. Bez něj to akční lišta řekne a předmět se ponechá                                                                                                                                                                                                                                                                           |
| `gate`          | název brány | prázdné     | [Brána](06-the-world.md#brány), která musí být otevřená, aby hráč tuto cestu mohl použít. Zavřená brána ho odmítne a předmět si ponechá                                                                                                                                                                                                                                                 |

**Co se přenese.** Každý předmět zůstane na svém čísle slotu spolu se směrem, vlastním jménem a zámkem. Cíl s více sloupci zobrazí stejné předměty v jiném uspořádání, protože sloty se počítají zleva doprava a shora dolů. Tabulka kořisti nastavená na cíli se u kontejneru, který už má obsah, ignoruje. Cesta se shoduje jen podle ID bloku, bez metadat. Cíl dostane svůj výchozí stav se zkopírovaným směrem.

**Jak ho držet.** Drž předmět v hlavní ruce a klikni pravým tlačítkem na kontejner. Předmět v druhé ruce funguje jen při plížení s prázdnou hlavní rukou. V dobrodružném režimu se otevře obrazovka kontejneru, sada zůstane zachována a nic se nevymění.

**Kdy odmítne.** Předmět zůstane u tebe a akční lišta řekne proč: špatný kontejner, menší cíl, někdo jiný ho má otevřený, kořist se ještě nevygenerovala nebo místo, které hráč nesmí měnit. Obyčejné truhly z vanilly a úložiště jiných módů se otevřou jako obvykle.

**Jiné úložiště.** Cesta `slots` vyndá předměty přes inventář a vloží je do nového bloku, takže starý blok může být vanilla truhla, sud nebo úložiště z jiného modu, a nový také. Cesta `nbt` přenese uložená data tak, jak jsou. To je bezpečné jen mezi dvěma bloky, které ukládají stejně, proto vylepšení nový blok nejdřív vyzkouší a odmítne, pokud by neudržel to, co dostal. Klíče, které na cestě nic nedělají, log pojmenuje: `linked`, `fewerSlots`, `strict` a `state` u cesty `container`, `linked` a `fewerSlots` u cesty `nbt`.

**Co vidí hráč.** Odmítnutí se zobrazí na liště akcí a předmět zůstane zachován: „Ten kontejner má někdo otevřený“, „Tento úložný prostor sdílejí dva bloky“ u dvojité truhly bez `linked: half` a „Něco uvnitř nelze přesunout“. Poslední platí pro přísnou cestu, která narazí na tekutinu, pro blok, jehož obsah nelze celý vyndat nebo vrátit, a pro cíl, který nemůže pojmout to, co v něm bylo. Kontejner, jehož kořist se ještě nevygenerovala, se odmítne na každé cestě, pokud není `unopenedLoot` nastaveno na `carry`. Přenesení čekající tabulky vyžaduje cíl, který tabulku kořisti také drží, a u cesty `slots` blok, který zatím neobsahuje žádné předměty.

**Co říká log.** Při načítání předmětů log pojmenuje cestu, která nikdy nemůže fungovat: `fromBlock` nebo `toBlock`, který není kontejner (u cesty `container`), blok, který se mění sám na sebe, `toBlock` s méně sloty (mezi kontejnery tohoto načítače), blok, který nic neobsahuje, blok, který jsou dva bloky, a proto nikdy nefunguje, a neznámý blok, kvůli kterému se záznam přeskočí. Cesta bez `fromBlock` nebo bez `toBlock` se přeskočí.

## Typy slotů Curios

*předměty*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

Soubor tady přidá typ slotu Curios nebo upraví slot, který Curios už má, a předmět ho uvede v `curioSlot`. Název souboru je id slotu, takže `gem.json` je slot `gem`. Hráči vidí jeho název z klíče lang `curios.identifier.gem` a ikona prázdného pole je textura v `assets/<namespace>/textures/slot/<name>.png`. Verze pro 1.12.2 takovou složku nemá, protože sloty Baubles jsou pevné.

| Klíč           | Povinné | Hodnota                                            | Výchozí            | Co dělá                                                                     |
| -------------- | ------- | -------------------------------------------------- | ------------------ | --------------------------------------------------------------------------- |
| `size`         | ne      | celé číslo                                         | `1`                | Kolik polí slot má                                                          |
| `order`        | ne      | celé číslo                                         | výchozí z Curios   | Kde slot leží na obrazovce Curios, nejnižší první                           |
| `icon`         | ne      | `namespace:name`                                   | žádná              | Ikona prázdného pole z `textures/slot/<name>.png` v tomto namespace         |
| `cosmetic`     | ne      | boolean                                            | `false`            | `true`: přidá kosmetické pole ke každému poli slotu. `false`: nepřidá žádné |
| `dropRule`     | ne      | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | výchozí z Curios   | Co se stane s předměty v něm, když nositel zemře                            |
| `renderToggle` | ne      | boolean                                            | výchozí z Curios   | `true`: slot má tlačítko, které skryje, co se v něm nosí. `false`: nemá ho  |
| `entities`     | ne      | seznam id entit                                    | `minecraft:player` | Které entity slot dostanou                                                  |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

A jeho blockstate, `assets/mypack/blockstates/village_bell.json`, klíčovaný podle `attachment` a `facing`:

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Nastavení       | Typ         | Výchozí                            | Co dělá                                                                                                                                                         |
| --------------- | ----------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | boolean     | `true`                             | `true`: kreslí houpající se část z vlastního souboru modelu a houpe jí, když zvon zazvoní. `false` nakreslí celý zvon z modelů blockstate, bez jakékoli animace |
| `sound`         | název zvuku | `minecraft:block.note_block.bell`  | Přehraje se, když zvon zazvoní. Prázdná hodnota zvoní tiše                                                                                                      |
| `resonateSound` | název zvuku | `minecraft:block.note_block.chime` | Přehraje se, když zvon rezonuje, protože jsou poblíž nájezdníci. Prázdná hodnota rezonuje tiše                                                                  |

**Visí tak, jako vanilla zvon.** Umístěný na vršek bloku stojí na zemi, otočený tak, jak se díváš; pod blokem visí ze stropu; u zdi visí z té zdi a mezi dvěma zdmi, když je plná i protější strana. Spadne, když zmizí to, co ho drží, a zvon mezi dvěma zdmi se stane zvonem na jedné zdi, když jedna z nich zmizí. Jeho hit box se řídí vanillou pro každý ze čtyř případů, takže `bounds` se nečte.

**Co ho rozezvučí.** Použití na boku těla, pod trámem: u zvonu na zemi na dvou stěnách, přes které trám vede, u zvonu na zdi na dvou stěnách vedle zdi, u zvonu u stropu na libovolné straně. Vršek, spodek a cokoli nad tělem nedělají nic. Redstonový signál ho rozezvučí jednou při zapnutí a šíp, sněhová koule nebo jakýkoli jiný projektil ho rozezvučí, když zasáhne stranu, kterou by mohla zasáhnout ruka. Tělo se rozhoupe pryč od strany, na které bylo zasaženo, po dobu dvou a půl sekundy; redstonem se rozhoupe ve směru, kterým zvon směřuje.

**Co dělá zazvonění.** Vesničané do 32 bloků ho uslyší a běží domů schovat se na patnáct sekund, tak jako je posílá vanilla zvon. Když je do 32 bloků nájezdník, zvon rezonuje čtvrt sekundy po zazvonění a o dvě sekundy později každý nájezdník do 48 bloků na tři sekundy září, s barevnými částicemi vedle zvonu na straně, na které každý stojí. Nájezdník je kdokoli, koho poslal [nájezd](08-game-modes.md#nájezdy), a illageři a čarodějnice samotné hry. Zvon tohoto typu je vesnický zvon pro každý nájezd: zazvoní při příchodu každé vlny, aniž by byl pojmenován v `bell` nájezdu.

**Modely.** Zvon se klíčuje podle `attachment` a `facing`, celkem šestnáct stavů, a `powered` se z klíčů vynechává. Při `swing` nastaveném na `true` tyto modely kreslí jen rám a houpající se část je samostatný soubor modelu, `<namespace>:block/<name>_body`: mód ho načte podle té cesty a vykreslovač ho nakreslí, takže název si nevybíráš a v blockstate se nikdy neobjeví. Je modelován v prostoru bloku tam, kde tělo spočívá, a naklání se kolem bodu půl bloku dovnitř a tři čtvrtě bloku nahoru, jako ten vanilla. Při `swing` nastaveném na `false` žádný model těla není a šestnáct modelů rámu nakreslí zvon celý. Model předmětu psaný pro ruku kreslí rám a tělo dohromady, takže zvon je v ruce vidět celý; chceš-li ho kreslit jinak, dodej `models/item/<name>.json`.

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Nastavení          | Typ                    | Výchozí                           | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------ | ---------------------- | --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | název zvuku            | `minecraft:block.beacon.activate` | Přehraje se u průchodu, když si ho hráč přidá do seznamu. Prázdné nepřehraje nic                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `travelSound`      | název zvuku            | `minecraft:block.portal.travel`   | Přehraje se na obou koncích cesty. Prázdné nepřehraje nic                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `names`            | seznam textů           | prázdný                           | Jména pro umístěné průchody. Každý si podle své pozice vezme ze seznamu jedno jméno, vždy stejné, pokud nedostal jméno jinak. Se seznamem o jednom jménu se jmenují všechny                                                                                                                                                                                                                                                                                                                                     |
| `allow`            | seznam ID dimenzí      | prázdný                           | Jediné dimenze, kde tento průchod funguje a jejichž průchody vypisuje. Prázdné povoluje každou dimenzi                                                                                                                                                                                                                                                                                                                                                                                                          |
| `deny`             | seznam ID dimenzí      | prázdný                           | Dimenze, kde tento průchod nefunguje a jejichž průchody nevypisuje. Má přednost před `allow`                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `crossDimension`   | pravda nebo nepravda   | `true`                            | `true`: nabídka vypisuje průchody ve všech dimenzích. `false`: nabídka vypisuje jen průchody ve stejné dimenzi                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gate`             | název brány            | prázdné                           | [Brána](06-the-world.md#brány), kterou musí hráč otevřít, aby tento průchod aktivoval, otevřel jeho nabídku a cestoval k němu. Bez ní se zastávka ukáže jako zamčená. Uveď stejnou bránu u všech průchodů jedné sítě, aby se zamkla celá síť. Prázdné nežádá žádnou                                                                                                                                                                                                                                             |
| `network`          | text                   | prázdné                           | Skupina, do které tento průchod patří. Průchod vypisuje a cestuje jen k průchodům vlastní sítě a nabídka ostatní vynechá. Prázdné je sdílená výchozí síť                                                                                                                                                                                                                                                                                                                                                        |
| `global`           | pravda, nepravda, text | `false`                           | S `true` vidí tento průchod v nabídce každý hráč, aniž by ho aktivoval. Při `"toggle"` si průchod drží vlastní `scope` a jeho postavitel nebo operátor ho může z nabídky přepnout na globální a zpět, viz Přepnutí rozsahu. Jinak hráč vidí jen ty, které aktivoval                                                                                                                                                                                                                                             |
| `scope`            | text                   | `player`                          | Kdo sdílí zastávky: `player` vede seznam pro každého hráče, `team` sdílí, co aktivuje kterýkoli člen, s celým týmem (tým je strana ze složky `<namespace>/teams` balíčku; hráči se k ní připojí tím, že jsou uvedeni v jejím `players`, příkazem `/rdplserver team join <název>`, pokud strana nenastaví `joinable` na false, samotným `/rdplserver team join` k nejmenší straně s `balance` nebo losem `picks`, viz [Týmy](08-game-modes.md#kdo-se-připojí)), `global` jako výše. Bez týmu platí osobní seznam |
| `tall`             | pravda nebo nepravda   | `false`                           | `true`: dva bloky vysoký jako dveře. `false`: jeden blok vysoký. Viz [Výška a natočení](#výška-a-natočení)                                                                                                                                                                                                                                                                                                                                                                                                      |
| `facing`           | pravda nebo nepravda   | `false`                           | `true`: otočí se k hráči, který ho staví, a cestující přicházejí z této strany. `false`: cestující přicházejí z kterékoli volné strany. Viz [Výška a natočení](#výška-a-natočení)                                                                                                                                                                                                                                                                                                                               |
| `activateParticle` | název částice          | prázdné                           | Částice zobrazené u průchodu, když si ho hráč přidá do seznamu, například `minecraft:portal`. Prázdné nezobrazí žádné                                                                                                                                                                                                                                                                                                                                                                                           |
| `travelParticle`   | název částice          | prázdné                           | Částice zobrazené tam, kde hráč odchází, a tam, kde přichází. Prázdné nezobrazí žádné                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `carry`            | objekt                 | žádný                             | Co hráče doprovází. Viz [Přenášení](#přenášení)                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `cost`             | objekt                 | zdarma                            | Kolik cesta stojí, viz tabulky níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `menu`             | objekt                 | viz [Nabídka](#nabídka)           | Výchozí řazení nabídky a ikony jejích tlačítek, viz tabulka nabídky níže                                                                                                                                                                                                                                                                                                                                                                                                                                        |

### Náklady

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| Klíč        | Typ                  | Výchozí | Co dělá                                                                                                                                      |
| ----------- | -------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | celé číslo           | `0`     | Pevná cena každé cesty                                                                                                                       |
| `perBlocks` | celé číslo           | `0`     | Přičte jedničku za každých započatých `perBlocks` bloků vzdálenosti. `0` nepřičítá nic. U cesty mezi dimenzemi se vzdálenost počítá jako `0` |
| `dimension` | celé číslo           | `0`     | Přičte se, když cesta překračuje dimenze                                                                                                     |
| `max`       | celé číslo           | `0`     | Nejvyšší cena této části. `0` znamená bez omezení                                                                                            |
| `points`    | pravda nebo nepravda | `false` | Jen u `xp`. `true`: ceny jsou v bodech zkušeností, jen pro `xp`. `false`: ceny jsou v úrovních                                               |
| `id`        | název předmětu       | prázdné | Jen u `item`. Registrační název předmětu, kterým se platí                                                                                    |

**Čekání.** Čekání začíná příchodem hráče. Ukládá se na hráči jako herní čas, od kterého je další cesta povolena, takže přežije restart, a popisek každé zastávky ukazuje zbývající sekundy. `/rdplserver portway cooldown` ho nastaví nebo smaže.

### Použití průchodu

**Použití.** Pravý klik na průchod přidá zastávku (dimenzi a pozici) do vlastního seznamu hráče, který se ukládá na hráči. Už známá zastávka to oznámí. Pak se otevře nabídka cesty. Hráč, který neotevřel bránu `gate` průchodu nebo který stojí v dimenzi, již průchod vylučuje, se to dozví a nabídka zůstane zavřená.

**Přepnutí rozsahu.** U průchodu s `"global": "toggle"` přepíná tlačítko rozsahu dole v nabídce tento jeden průchod mezi jeho vlastním `scope` (`player` nebo `team`) a globálním rozsahem. Tlačítko vidí jen hráč, který průchod postavil, a operátoři; průchod, který nepostavil žádný hráč, například ten z generování světa, ze šablony struktury nebo z `/setblock`, patří jen operátorům. Server ověřuje každé kliknutí. Přepnutí je zdarma a nemá žádnou prodlevu. Seznamy si zachovají, co se naučily, nekopírují se ani nemažou, a přepnutí zpět odstraní průchod z globálního seznamu. Omezení `allow`, `deny` a `crossDimension`, `network`, brána a cena platí pro zastávku jako dřív. Volba se ukládá s blokovým objektem průchodu a nepřenáší se se svým předmětem, když spadne. Hodnota `"toggle"` se ignoruje s varováním u předmětu průchodu a u průchodu, jehož `scope` je už `global`.

### Názvy zastávek

**Jména.** Průchod ukazuje první z těchto věcí, kterou má: vlastní jméno, jméno z `names`, nebo svou dimenzi a pozici. Vlastní jméno má, když byl předmět před umístěním pojmenován na kovadlině, nebo když šablona struktury či `/setblock` dá jeho blokovému objektu řetězec `Name`. Jméno z `names` se nikdy neukládá, takže úprava seznamu přejmenuje už umístěné průchody. Obrazovka pro přejmenování neexistuje.

**Zástupné znaky a dvojníci.** Jméno z `names` může obsahovat `{biome}`, které se změní na název biomu, ve kterém průchod stojí, například `Dark Forest`. Když mají dvě zastávky v nabídce hráče stejné jméno, každá za ním ukáže svou pozici, například `Severní brána (12, 64, -30)`, a také dimenzi, pokud jsou v různých dimenzích.

### Nabídka

**Nabídka.** Vypíše zastávky hráče, vlastní, globální a týmové zastávky jako jeden seznam, v pořadí, které hráč zvolil tlačítkem řazení: nejbližší (nejdřív aktuální dimenze, od nejbližší, pak ostatní dimenze podle ID), podle názvu A až Z (nepojmenované zastávky až na konci, podle pozice), nebo nejnověji nalezené (zastávky nalezené před touto verzí až na konci). Zastávky, které vylučuje `allow`, `deny` nebo `crossDimension`, se vynechají, stejně jako zastávky jiné `network`. Zastávka, jejíž `gate` nebo jejíž dimenzi zavírá [brána](06-the-world.md#brány), kterou hráč neotevřel, se ukáže jako bariéra označená jako zamčená a její výběr zobrazí odmítnutí. Popisek každé zastávky uvádí, kolik by cesta tomuto hráči stála, a zbývající sekundy čekání.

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

| Klíč             | Typ                  | Výchozí | Co dělá                                                                                                                          |
| ---------------- | -------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | pravda nebo nepravda | `false` | `true`: zvíře, které hráč řídí, cestuje s ním a hráč je na něj znovu posazen. `false`: zvíře zůstane a hráč přijde sám           |
| `leashed`        | pravda nebo nepravda | `false` | `true`: moby do 10 bloků uvázaní na vodítku k hráči cestují s ním a jsou znovu uvázáni. `false`: uvázaní moby zůstanou, kde jsou |
| `pets`           | pravda nebo nepravda | `false` | `true`: ochočená zvířata hráče, která nesedí a nejsou uvázaná, cestují s ním. `false`: zůstanou, kde jsou                        |
| `crossDimension` | pravda nebo nepravda | `true`  | `true`: cokoli, co výše nese, jde i do jiné dimenze. `false`: mezi dimenzemi se nic nepřenáší                                    |

Každá cesta hráče sesadí a cokoli dalšího, co na něm jede, zůstane pozadu.

### Výška a natočení

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` dá průchodu výšku dvou bloků jako u dveří. K umístění je potřeba místo nad ním, umístí se obě poloviny a rozbití kterékoli odebere obě a upustí jediný průchod. Zastávkou je spodní polovina a použití horní je totéž jako použití spodní. `facing` ho otočí k hráči, který ho staví, otáčí a zrcadlí ho spolu se šablonou struktury a cestující nechá přicházet z té strany, na kterou se dívá, s pohledem tím směrem.

Blockstate je klíčovaný podle `facing` (`north`, `east`, `south`, `west`), kde se natáčí, a `half` (`lower`, `upper`), kde je vysoká, spojených v tomto pořadí, například `facing=north,half=lower`. RDPL tento blockstate napíše za tebe, když ho balíček nemá. Šablona struktury obsahuje obě poloviny vysokého průchodu, stejně jako u dveří. Balíček, který přináší vlastní blockstate pro vysoký průchod, musí pro předmět přidat i `models/item/<name>.json`, protože RDPL z blockstatu balíčku žádný model předmětu neodvozuje.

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
| `consume` | pravda nebo nepravda | `false` | `true`: po příchodu hráče se jeden předmět spotřebuje. `false`: předmět se ponechá. Kreativní režim ho ponechá |
| `bind`    | pravda nebo nepravda | `false` | `true`: předmět se naváže na jeden průchod místo otevření nabídky. `false`: použití předmětu otevře nabídku    |

Objekt `portway` přebírá i klíče průchodu jako bloku, které platí pro cestu: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` a `travelParticle`. Bez `bind` použití předmětu otevře nabídku se všemi zastávkami jeho sítě. Není žádný průchod, u kterého by se stálo, takže nic není označeno jako tady a vzdálenosti se počítají od hráče. Nabídka se zavře, jakmile předmět opustí tu ruku. S `bind` ho hráč ve skrčení použije na průchod své sítě, který zná, nebo na globální, a jehož `gate` otevřel, a tím ho naváže; popisek ukáže jeho jméno. Použití ve vzduchu pak cestuje k navázanému průchodu se všemi kontrolami nabídky. Nenavázaný předmět to řekne. Pokud navázaný průchod zmizel, vazba se smaže a zastávka se zapomene.

## Modely, stavy bloků a textury

*bloky a předměty*

Definováním bloku nebo předmětu se registruje. Jak *vypadá*, je sada souborů assetů ve stejných složkách a ve stejném formátu, jaký hra používá, pod tvým vlastním namespace, a na této verzi je většina z nich napsána za tebe.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Dodej texturu a zbytek se vygeneruje.** Pro každý blok, jehož blockstate balíček nedodává, mód zapíše blockstate a modely, které typ potřebuje, ukazující na `textures/block/<name>.png`, kde `<name>` je klíč varianty, a pro každý předmět, který nemá `models/item/<name>.json`, model předmětu ukazující na `textures/item/<name>.png`. Blok, který nemá ani texturu, ani vlastní model, si půjčí vzhled `modelBlock`, ve výchozím stavu kámen, takže se nikdy nic nevykreslí jako fialovo-černý čtverec. Dodej vlastní `blockstates/<name>.json` a mód pro ten blok nevygeneruje nic a použije tvůj; totéž platí pro `models/item/<name>.json`.

| Typ                                                           | Hledané soubory textur                                                                         | Generováno z                                                                                                                                                                                                 |
| ------------------------------------------------------------- | ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`, `ore`, `falling`, `portway`                          | `<name>`, s `<name>_top` a `<name>_bottom` pro horní a spodní stěnu tam, kde je balíček dodává | `cube_all`, nebo `cube_bottom_top`, když je přítomna horní nebo spodní textura                                                                                                                               |
| `flower`, `sapling`, `cane`, `leaves`, `container` bez truhly | `<name>`                                                                                       | `cube_all`, `cross` nebo `leaves`                                                                                                                                                                            |
| `log`, `pillar`                                               | `<name>` pro bok, `<name>_top` pro konce                                                       | `cube_column`                                                                                                                                                                                                |
| `carpet`                                                      | `<name>`                                                                                       | `carpet` ze hry s texturou jako `wool`, nikdy plná krychle                                                                                                                                                   |
| `slab`                                                        | `<name>`                                                                                       | `slab`, `slab_top` a dvojitý `cube_all`                                                                                                                                                                      |
| `stairs`                                                      | `<name>`                                                                                       | `stairs`, `inner_stairs`, `outer_stairs`, všech čtyřicet stavů vypsáno                                                                                                                                       |
| `fence`                                                       | `<name>`                                                                                       | `fence_post` a `fence_side` jako multipart a `fence_inventory` pro ruku                                                                                                                                      |
| `wall`                                                        | `<name>`                                                                                       | šablony sloupku a strany zdi jako multipart a `wall_inventory` pro ruku                                                                                                                                      |
| `pane`                                                        | `<name>` pro tabuli, `<name>_top` pro hranu                                                    | pět šablon skleněné tabule jako multipart                                                                                                                                                                    |
| `door`                                                        | `<name>_top` a `<name>_bottom`, nebo `<name>` pro obojí                                        | osm modelů dveří a jejich dvaatřicet stavů                                                                                                                                                                   |
| `trapdoor`                                                    | `<name>`                                                                                       | tři orientovatelné modely padacích dveří                                                                                                                                                                     |
| `fence_gate`                                                  | `<name>`                                                                                       | čtyři modely branky, zavřené a otevřené, ve zdi a mimo ni                                                                                                                                                    |
| `ladder`, `vine`, `torch`                                     | `<name>`                                                                                       | vlastní šablona hry pro každý                                                                                                                                                                                |
| `bell`                                                        | `<name>`                                                                                       | vlastní rámy zvonu hry jako `<name>_floor`, `<name>_ceiling`, `<name>_wall` a `<name>_between_walls`, `pack_bell_body` módu jako `<name>_body` a blockstate šestnácti stavů `attachment` a `facing` nad nimi |
| `crop`                                                        | `<name>_stage0` až `<name>_stage<maxAge>`, nebo `<name>` pro všechny                           | jeden model `crop` na fázi, na ně namapované `age=0` až `7`                                                                                                                                                  |
| `crop` s `tall`                                               | pro každou část `<name>_part<n>_stage0` až `<name>_part<n>_stage7`, nebo textury základu       | jeden model `crop` na věk na každém bloku části, na ně namapované `age=0` až `7`                                                                                                                             |
| `flower` s `tall`                                             | `<name>_part<n>`, nebo textura základu                                                         | jeden model `cross` na každém bloku části                                                                                                                                                                    |
| `portal`                                                      | `<name>`, nebo textura netherového portálu                                                     | `cube_all` pro blok `fullCube`, jako je portálový blok v 1.12.2; tři portálové desky, jedna na osu, pro ten, který není, například rámový portál dimenze                                                     |
| `banner`                                                      | vlastní list, viz [Praporce](#praporce)                                                        | model praporce hry                                                                                                                                                                                           |
| `container` s `chestModel`                                    | list truhly pojmenovaný v `chestModel`                                                         | model `pack_chest` módu                                                                                                                                                                                      |

Každá textura se hledá pod `textures/block/` a název je klíč varianty, takže blok registrovaný jako `ruby_ore` chce `textures/block/ruby_ore.png` a nic dalšího se psát nemusí. Blok, jehož předmět se kreslí plochý, dveře, žebřík, pochodeň, sazenice, květina, rákos, liána nebo tabule, bere pro ruku `textures/item/<name>.png`, když existuje, a texturu bloku, když ne.

**Předměty** berou `textures/item/<name>.png` a vygenerovaný model `item/generated`, nebo `item/handheld` pro nástroj. Dodej `models/item/<name>.json`, aby se kreslil jakkoli jinak.

**Tekutiny** žádný model nepotřebují; jeden se vygeneruje z textur `still` a `flow`.

**Blok s několika variantami je několik bloků.** Každý klíč pod `variants` se registruje zvlášť, takže každý má vlastní blockstate, vlastní modely a vlastní textury, pojmenované podle klíče. Neexistuje žádný sdílený blockstate nesoucí vlastnost `blocks` a nic v blockstate nemusí říkat, o kterou variantu jde: `blockstates/ruby_ore.json` patří rubínové rudě a `blockstates/deep_ruby_ore.json` té hluboké.

### Psaní vlastních

*modely, stavy bloků a textury*

Všechno vygenerované lze nahradit. Blockstate, který balíček dodává, se použije tak, jak je, ve formátu samotné hry: vanilla `variants` klíčované podle vlastností bloku, nebo `multipart`. Vlastnosti jsou pro každý typ ty z hry: `axis` u kmene, `type` u desky, `facing`, `half` a `shape` u schodů, `facing`, `half`, `hinge` a `open` u dveří, `facing`, `half` a `open` u padacích dveří, `facing`, `in_wall` a `open` u branky, `age` u plodiny a rákosu, `stage` u sazenice, `north`, `east`, `south`, `west` u plotu nebo tabule s přidaným `up` u zdi a liány, `rotation` u stojícího praporce a `facing` u nástěnného, `axis` u portálu, `facing` u portway, který nastavuje `facing`, a `half` u toho, který nastavuje `tall`, `attachment` a `facing` u zvonu s vynechaným `powered` z klíčů. Blok `basic`, `ore`, `falling`, `leaves`, `flower` nebo `container` nebo portway, který nenastavuje ani jednu z těchto vlastností, má jeden stav, klíčovaný `""`.

Ukaž modely na rodiče, kteří berou textury, ne na hotové vanilla: `cube_all` bere `all`; `cube_column` `end` a `side`; `cross` `cross`; rodiče schodů `bottom`, `top` a `side`; `fence_post` a `fence_side` `texture`; `template_wall_post` a `template_wall_side` `wall`; šablony skleněné tabule `pane` a `edge`; rodiče dveří `top` a `bottom`; `template_orientable_trapdoor_*` a `template_fence_gate*` `texture`; `template_torch` `torch`; `crop` `crop`; `vine` a `ladder` svůj vlastní název. Model jmenující hotový vanilla model jako `oak_door_bottom_left` zdědí vanilla textury s sebou, ať blockstate říká cokoli.

### Praporce

*modely, stavy bloků a textury*

Praporec je jediný typ, u kterého se tvar bloku a tvar části modelu rozcházejí, takže ho stojí za to popsat celý.

**Registruje dva bloky.** Jedna definice ti dá stojící praporec pod tvým vlastním názvem a druhý blok s názvem `<name>_wall` pro ten visící. Oba potřebují blockstate; předmět dostane jen stojící a ten předmět rozhoduje, který ze dvou umístí: stojící, když klikneš na vršek bloku, a nástěnný, když klikneš na bok. Blok na zdi nikdy neumisťuješ přímo a nepotřebuje vlastní předmět.

**Stojící se otáčí po šestnáctinách.** Jeho vlastnost je `rotation`, běžící od `0` do `15`, protože praporec se otáčí po šestnáctinách, ne po čtvrtinách. `y` blockstate přijímá jen 0, 90, 180 a 270, takže každá rotace ukazuje na malý vlastní model, který bere tvůj model praporce jako rodiče a otáčí ho pomocí `transform`:

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

…a tak dále do `15`, každý o `-22.5` stupně dál. Znaménko odpovídá praporcům samotné hry, které se otáčejí o mínus rotaci. Postav model směrem na jih, protože tam míří praporec umístěný hráčem, který se dívá na jih. Nástěnný blok je obyčejný blockstate s obvyklými čtyřmi záznamy `facing` na 0, 90, 180 a 270, protože na něm není nic zlomkového. Forge blockstate balíčku z 1.12.2 se přesně na tohle převede, když se balíček převádí.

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

**Bez blockstate se kreslí z listu.** Praporec, k němuž balíček nedodává blockstate, dostane vygenerovaný a vykreslovač praporců hry ho nakreslí v tvaru vanilla praporce z listu na `textures/entity/banner/<name>.png`, rozloženého tak, jak je ten vanilla. Toto je přídavek této verze; stojící i nástěnný blok o tom rozhodují každý svým blockstate.

**Nemá žádné barvy ani vzory.** Praporec balíčku nenese seznam vrstev jako vanilla praporce. Vzor je textura, stejně jako vzhled dveří je jejich textura, a jedna definice je jeden praporec. Barvení a skládání vzorů na něj balíček nedokáže ovlivnit.

**Bere `material`, který mu dáš.** Kamenný praporec se těží krumpáčem jako kámen, za který se prohlašuje.

### Textury zapsané jako pixelové mapy

*modely, stavy bloků a textury*

Textura může být soubor JSON místo PNG. Dej ho tam, kam by šlo PNG, s `.json` na konci celého názvu, takže `textures/block/panel.png.json` odpovídá na každý požadavek na `textures/block/panel.png`. Nic dalšího se nemění: modely ukazují na `mypack:block/panel` jako vždy a atlas, mipmapy i animační `.mcmeta` fungují, protože to, co hra dostane, je stále PNG. Příkladový balíček nedodává jediné PNG; každá textura v něm je mapa. Komprimované vrstvy jsou pixelové mapy, které RDPL vytváří v paměti ze základní textury, a PNG v balíčku na cestě textury dané vrstvy nahradí vygenerované.

```json
{
  "extends": "mypack:textures/block/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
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

**Není co deklarovat jako název.** Cesta samotného souboru je jeho název, přesně jako u PNG, takže mapa v `assets/mypack/textures/block/panel.png.json` je `mypack:block/panel` v modelu a mapa v `assets/mypack/textures/item/gem.png.json` je `mypack:item/gem` v modelu předmětu. Nic neukazuje na pixelovou mapu zvláštním způsobem; blok nebo předmět pojmenovává svou texturu tak, jak vždy, a nikdy se nedozví, kterou ze dvou dostal. Znamená to také, že složky bloků a předmětů zůstávají oddělené, jako u PNG: `textures/block/gem.png.json` a `textures/item/gem.png.json` jsou dvě různé textury a ukládají se do cache jako dva různé soubory.

**Libovolná velikost**, až 4096 na stranu, a obě strany se nemusí shodovat. `16x16` je obyčejná stěna bloku, `16x32` je druh vysokého pruhu, který chce polovina dveří nebo animace. Velikost se kontroluje, ne odhaduje: dej jednu řadu na každý řádek pixelů a jeden znak na každý pixel napříč, jinak je mapa odmítnuta a log uvede řadu a co našel. Znak bez barvy v paletě zůstane průhledný, takže `.` nebo mezera je díra.

**Šablony jsou jádro věci.** `extends` uvádí jinou pixelovou mapu, jako `namespace:path` nebo holou cestu ve stejném balíčku, a soubor, který ji rozšiřuje, zdědí její `size`, `rows` a `palette`. Cokoli uvede sám, vyhrává, a nemusí uvádět všechno, takže celá varianta může být hrstka barev:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

To je kompletní druhá textura: stejný tvar v purpuru, a pokud se tvar v šabloně někdy překreslí, následují ho všechny varianty. Varianta může naopak uvést vlastní `rows` a ponechat paletu šablony, což je opačný způsob: stejné barvy v jiném vzoru. Dědičnost jde až osm úrovní hluboko, smyčka se zachytí a ohlásí a mapa uvádějící šablonu, kterou nikdo neposkytuje, se ohlásí, místo aby se vykreslila prázdná.

**Která ze dvou textur je šablona**, se určuje podle toho, která z nich obsahuje víc rozlišení, ne podle toho, která byla nakreslena první. Varianta dává každému znaku jednu barvu, takže každý pixel, který šablona nazývá stejným znakem, vyjde ve variantě stejnou barvou. Ruda nakreslená na kameni proto nemůže zdědit `rows` kamene: kámen nazývá pozice teček obyčejným kamenem a nic, co varianta napíše, nerozdělí jeden znak na dva. Obrať to a funguje to. Nech šablonou být rudu, takže tóny kamene a tóny rudy mají každé své znaky, a druhá ruda jsou čtyři barvy:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Varianta, která opravdu chce jiný vzor, uvede vlastní `rows`, jak je uvedeno výše, a pak dědí jen paletu. To stojí za to, když jsou barvy podstatou a tvar je vedlejší; když je podstatou tvar, dej tvar do šablony a nech varianty uvádět barvy.

**Šablona vůbec nemusí být textura.** Mapa se hře servíruje, jen když její cesta končí na `.png`, takže šablona v `textures/block/ore_template.json` je pro hru neviditelná a existuje čistě proto, aby se rozšiřovala, zatímco ta v `textures/block/ore_template.png.json` by odpovídala i na požadavky na `ore_template.png`. Pojmenuj sdílený tvar bez `.png` a nikdo se o něj nemůže zeptat omylem.

**Šablona může být skutečný obrázek místo mapy.** Nasměruj `extends` na PNG, které poskytuje libovolný balíček nebo samotná hra, a paleta změní význam: klíče se stanou barvami, které už v tom obrázku jsou, hodnoty barvami, které se mají dosadit na jejich místo. Nic se nevektorizuje a nepíšou se žádné `rows`, takže balíček může přebarvit texturu vanilly nebo módu přímo tam, kde je:

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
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
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` lze vynechat, a pak je černá a obarvení se stane obyčejným násobením, ve stejném tvaru jako `tintindex` při vykreslování. Rozdíl je v tom, že tohle se jednou nakreslí do PNG a uloží do cache, takže nestojí nic za snímek a dosáhne i na texturu, kterou nic neobarvuje, ale také nemůže sledovat biom tak, jak to umí `grass` nebo `foliage`.

Šablona zůstává obyčejnou mapou: otevři ji, podívej se na ni a vykreslí se jako šeď, kterou je. Obě barvy přijímají `#RRGGBB`, `#AARRGGBB` nebo úvodní `0x` a hodnota, která není ani jedno, nechá mapu nenakreslenou, místo aby ji nakreslila špatnou barvou. Obarvení se dědí jako všechno ostatní a vyhrává první v řetězci, takže vlastní obarvení varianty přebije to, které rozšiřuje. Funguje i u obrazové šablony, kde se spouští po výměnách barev v paletě.

**Obarvení je přechod mezi dvěma barvami**, takže se hodí jen pro texturu, jejíž tóny na jednom leží. Tvar se dvěma nesouvisejícími oblastmi, kámen rudy proti jejím tečkám, takový není a chce místo toho vypsanou paletu.

**Vědět, co znaky šablony znamenají**, je ta nepříjemná část rozšiřování jedné, k čemuž slouží blok `notes` výše: znak a k němu krátký řádek, zděděný stejně jako paleta a nikdy nekreslený. Popiš znaky šablony a každý, kdo ji rozšiřuje, ví, které přepsat.

`/rdpl pixelmap <namespace:path>` pak ohlásí, jaká mapa nakonec vyšla, což je spolehlivý způsob, jak napsat variantu, aniž bys otevíral každý soubor v řetězci:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  tělo rudy, většina každé hrudky
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  stín rudy, nejtmavší tón
  a  #747474  86 pixel(s)  set by gem_ore.png.json   kámen, nejčastější tón
```

Každý znak je vypsán se svou barvou, kolik pixelů pokrývá, který soubor v řetězci ho nastavil a k čemu podle toho souboru slouží. Cesta může být zadána zkráceně, `mypack:block/panel`, nebo celá. Znak s 0 pixely je takový, který paleta jmenuje a řady nikdy nepoužívají, což je obvykle překlep v řadě.

**Nakreslené obrázky se uchovávají na disku** v `rdploader/pixelmap-cache`, ve složce pro každý namespace a pojmenované podle textury s hashem jejího zdroje na konci. Hash pokrývá celý řetězec, samotnou mapu i každou šablonu nad ní, takže úprava šablony změní razítko každé varianty, která z ní dědí, a všechny se překreslí. Když se mapa překreslí, její starší soubory se smetou.

Složka se také projde při každém skenování balíčků a každý obrázek, jehož mapu už žádný balíček neposkytuje, se smaže spolu s každou složkou, která zůstala prázdná. Přejmenuj texturu, odeber balíček, smaž mapu a její obrázek v cache zmizí s ní, místo aby tam zůstal napořád. Smazání celé složky nestojí nic než čas na jejich opětovné nakreslení a při skenování balíčků se přeskakuje, takže se nikdy nesplete s balíčkem.

PNG vždy vyhrává. Pokud existují `panel.png` i `panel.png.json`, poskytne se PNG a mapa se nikdy nenakreslí, takže vygenerovanou texturu lze později nahradit namalovanou, aniž by se změnilo cokoli, co na ni ukazuje.

**Tyto soubory nikdo nemusí psát ručně.** Repozitář dodává skripty pro celou cestu tam a zpět v `pixelmap/`: `png_to_pixelmap.py` převede jedno PNG na mapu, `convert_pack.py` to udělá pro každou texturu, kterou balíček obsahuje, a `verify_pack.py` nakreslí mapy převedeného balíčku a porovná je s PNG, z nichž vznikly, takže se převodu dá věřit, než se originály odloží.

### Úskalí, která je dobré znát

*modely, stavy bloků a textury*

**Model jmenující hotový vanilla model zdědí i vanilla textury.** `torch`, `ladder`, `oak_door_bottom_left` a `wheat_stage0` všechny nesou vlastní textury, takže model, který na jeden ukazuje, dostane vzhled vanilly, ať vedle něj uvedeš cokoli. Rodičovské modely jako `cube_all`, `cross` a `crop` berou textury z modelu, který je jmenuje, a chovají se, stejně jako šablony dveří, padacích dveří a branek.

**Názvy pocházejí z jazykového souboru.** Blok nebo předmět ukazuje surový klíč, dokud mu `lang/en_us.json` nedá název, a klíče jsou ty z hry: `block.mypack.ruby_ore` pro blok a předmět, který ho umisťuje, `item.mypack.ruby` pro předmět, `itemGroup.mypack.tab` pro kartu kreativního režimu, `fluid_type.mypack.molten_ruby` a `fluid.mypack.molten_ruby` pro tekutinu, `effect.mypack.ruby_sight` pro efekt lektvaru, `entity.mypack.angry_cow` pro variantu entity, `biome.mypack.ruby_forest` pro biom. Každý jednou; nic na této verzi nechce klíč psaný dvakrát.

## Jak donutit vanillu zacházet s tvým blokem správně

*bloky a předměty*

Vanilla kontroluje své vlastní bloky podle identity na tuctu míst, takže blok z balíčku, který by evidentně měl fungovat, často nefunguje. Pokrývají to dva klíče.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** vypisuje typy rostlin, které tvůj blok podporuje, takže na něm lze sázet sazenice, plodiny a květiny: `plains`, `desert`, `beach`, `cave`, `water`, `nether` a `crop`. **1.21.1** žádné typy rostlin nemá; tam `bush` v `behavesAs` dělá to, co dělalo `plains`, o zbytku rozhoduje seznam půd samotné rostliny a klíč se přečte a ignoruje.

**`behavesAs`** způsobí, že vanilla zachází s tvým blokem jako s některým ze svých:

| Hodnota   | Co dělá                                                                                                       |
| --------- | ------------------------------------------------------------------------------------------------------------- |
| `till`    | Motyka ho promění v ornici, nebo v to, co pojmenovává `hoeTillsInto` v konfiguraci                            |
| `path`    | Lopata ho promění v cestičku, nebo v to, co pojmenovává `shovelPathBecomes`                                   |
| `bush`    | Lze na něj sázet květiny, trávu a sazenice a zůstanou na něm, jako na hlíně. Totéž co `plains` v `plantTypes` |
| `animals` | Zvířata se na něm spawnují za světla, stejně jako na trávě                                                    |

### Štíty proti spawnu a počasí

Blok může zabránit spawnu mobů kolem sebe, nepustit počasí k zemi kolem sebe, nebo obojí.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** zastavuje přirozený spawn v krychli kolem bloku, `radius` bloků do každého směru, včetně nahoru a dolů. Spawnery, spawn egg, příkazy a množení fungují dál. Působí hned po položení bloku a přestane po jeho rozbití.

| Klíč       | Hodnota                      | Výchozí   | Co dělá                                                                                                             |
| ---------- | ---------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 až 128                     | 32        | Jak daleko blok sahá                                                                                                |
| `mobs`     | `hostile`, `passive`, `all`  | `hostile` | Které moby se zastaví: nepřátelé, ostatní, nebo oba                                                                 |
| `entities` | seznam ID entit nebo `#tagy` | žádný     | Zastaví jen tyto, stále v rámci `mobs`. `#tag` zastaví každou entitu v daném tagu. Neznámé ID se zaloguje a vynechá |

**`blocksWeather`** nepustí déšť a sníh na každý sloupec v okruhu `radius` bloků do stran, v libovolné výšce. Nenasněží tam, včetně sezónního sněhu, voda nezamrzá, kotle se nenaplňují a blesk neudeří. Hráči s RDPL tam nevidí padat déšť ani sníh a neslyší déšť. Sníh už ležící na zemi tává. Dimenze s vlastním renderem počasí tam déšť vykreslí dál.

| Klíč     | Hodnota  | Výchozí | Co dělá                      |
| -------- | -------- | ------- | ---------------------------- |
| `radius` | 1 až 128 | 32      | Kolik bloků do stran dosáhne |

## Předměty

*bloky a předměty*

`<namespace>/items/*.json`

Každý klíč uvnitř `variants` je předmět, registrovaný pod namespace balíčku, takže soubor obsahující `ruby_apple` a `dried_ruby_apple` zaregistruje `mypack:ruby_apple` a `mypack:dried_ruby_apple`; název samotného souboru je jen seskupení. Model každého se vygeneruje z `textures/item/<name>.png`, pokud balíček nedodává `models/item/<name>.json`.

Každý klíč, ukázaný najednou. Skutečný soubor obsahuje jen ty, které potřebuje. Klíč označený pro jeden typ čte jen tento typ.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Typy předmětů

*předměty*

| Typ             | Co dostaneš                                                                                                                        |
| --------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `basic`         | Obyčejný předmět. Použije se, když `type` chybí                                                                                    |
| `food`          | Jí se, s hladem a sytostí                                                                                                          |
| `drink`         | Pije se místo jedení, vrací prázdný kontejner                                                                                      |
| `tool`          | Krumpáč, sekera, lopata, motyka nebo meč z materiálu                                                                               |
| `armor`         | Helma, hrudní plát, kalhoty nebo boty z materiálu                                                                                  |
| `seed`          | Zasadí jednu z tvých plodin                                                                                                        |
| `potion`        | Při použití aplikuje tvé efekty lektvarů                                                                                           |
| `potion_bottle` | Drží tvé typy lektvarů a ukazuje je na kartě kreativního režimu                                                                    |
| `portway`       | Cestuje k průchodu: otevře nabídku všech zastávek, nebo jde k tomu, na který je navázaný. Viz [Průchody](#průchody)                |
| `container`     | Váček: inventář nesený v ruce nebo nošený, viz [Kontejnery](#kontejnery)                                                           |
| `bow`           | Luk s vlastní výdrží, předmětem na opravu, poškozením šípu, rychlostí šípu, dobou tažení a rozptylem. Jeho klíče jsou popsány níže |

`potion_bottle` uvádí, co může obsahovat, pomocí `potionTypes`, pole názvů typů lektvarů, například `["mypack:ruby_tonic"]`. Ten s prázdným seznamem nic nezaregistruje a log to oznámí.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Klíč        | Význam                                                                                                                                                    |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Název předmětu, například jiný `potion_bottle` nebo `minecraft:splash_potion`. Střelný prach ve varném stojanu promění tuto lahvičku v něj. Výchozí žádný |
| `lingering` | Název předmětu, na který dech draka promění podobu `splash`, takže potřebuje `splash`. Výchozí žádný                                                      |

Prostý předmět s `locates` je lokátorový kompas. Pravé kliknutí vyhledá nejbližší místo tohoto jména a namíří na ně předmět, přičemž držitel se dozví, kde se střelka usadila. Název je vanilla struktura jako `Village`, id biomu jako `minecraft:river` nebo název zaregistrovaný přes `locateAs`. Předmět se skládá po 1 a `cooldown` určuje, jak dlouho odmítá další hledání.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Název `locates` začínající `#` je tag struktur: předmět najde nejbližší strukturu z tohoto tagu.

Cíl je uložen v předmětu jako komponenta `minecraft:lodestone_tracker`, takže předmět na něj ukazuje až do dalšího pravého kliknutí a v jiné dimenzi se točí. Střelku kreslí vlastní definice předmětu, která větví podle vlastnosti `minecraft:compass` s cílem `lodestone`, po jednom záznamu na snímek, stejně jako vanilla kompas:

`assets/mypack/items/seeker.json`

```json
{
  "model": {
    "type": "minecraft:range_dispatch",
    "property": "minecraft:compass",
    "target": "lodestone",
    "scale": 32.0,
    "entries": [
      { "threshold": 0.0, "model": { "type": "minecraft:model", "model": "mypack:item/seeker_16" } },
      { "threshold": 0.5, "model": { "type": "minecraft:model", "model": "mypack:item/seeker_17" } },
      { "threshold": 1.5, "model": { "type": "minecraft:model", "model": "mypack:item/seeker_18" } }
    ]
  }
}
```

Obyčejný předmět s `sleepingBag` je spacák. Pravým kliknutím na horní stranu pevného bloku se držitel v noci položí na blok nad ním. Platí stejné podmínky jako u postele: noc, dimenze, která spánek povoluje, a žádné nepřátelské stvoření do osmi bloků. Noc se přeskočí, když spí všichni hráči, stejně jako u postelí. Probuzení nezmění bod oživení a spacák zůstane v inventáři. `cooldown` brání tomu, aby se dal hned znovu použít.

### Hudební disky

*předměty*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Klíč                 | Typ                  | Výchozí | Co dělá                                                                                    |
| -------------------- | -------------------- | ------- | ------------------------------------------------------------------------------------------ |
| `jukebox`            | objekt               | žádný   | Povinné pro předmět `record`. Bez něj, nebo bez `jukebox.sound`, se předmět nezaregistruje |
| `jukebox.sound`      | název zvuku          | žádný   | Píseň, kterou hraje hrací skříňka                                                          |
| `jukebox.ticks`      | celé číslo, 1 a více | žádný   | Délka písně v tiktech. Pokud se vynechá, píseň sama nikdy neskončí                         |
| `jukebox.comparator` | celé číslo, -1 až 15 | `-1`    | Úroveň redstonu, kterou hrací skříňka dává, dokud disk hraje. `-1` dá úroveň 1             |

### Klíče souboru předmětu

*předměty*

`<namespace>/items/*.json`

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ],
  "variants": {
    "commlink": { "meta": 0, "maxSize": 1 }
  }
}
```

| Klíč                  | Povinné       | Hodnota                                               | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------- | ------------- | ----------------------------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | ano           | objekt názvu varianty na variantu                     |                      | Jeden předmět na záznam. Klíč je jeho název v registru a pojmenovává jeho model, texturu a jazykový klíč                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `type`                | ne            | jeden z typů výše                                     | `basic`              | Jaký typ předmět má                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `creativeTab`         | ne            | název karty                                           | žádný                | Karta, na které se objeví, viz [Karty kreativního režimu](03-blocks-and-items-2.md#karty-kreativního-režimu)                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `material`            | tool, armor   | název materiálu                                       | žádný                | Z kterého z tvých materiálů je vyroben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                   | žádný                | Jaký je to nástroj. `sword` je nástroj z 1.12.2, ne vanilla meč: udeří za 3 plus `damage` materiálu, těží bloky, jejichž `harvestTool` je `sword`, bere těžební kouzla a ani nezametá, ani neřeže pavučiny                                                                                                                                                                                                                                                                                                                         |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                       | žádný                | Kde se nosí. Fungují i `helmet`, `chestplate`, `leggings` a `boots`                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `eat`                 | food          | boolean                                               | `false`              | `true`: používá animaci jedení. `false`: nepoužívá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `alwaysEdible`        | food          | boolean                                               | `false`              | `true`: lze sníst i při plné liště hladu. `false`: jen když má hráč hlad, jako ve vanille                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `useDuration`         | drink, potion | celé číslo, ticky                                     | `32`                 | Pro `drink` a `potion`: jak dlouho trvá pití, v tickech (20 ticků = 1 sekunda). Ostatní typy ho ignorují                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `attackReach`         | ne            | desetinné číslo, bloky                                | `3.0`                | Jak daleko sahá úder s předmětem v hlavní ruce. Platí i pro pravé kliknutí na tvory. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `sweep`               | ne            | objekt                                                | žádný                | Zraní i další tvory kolem úderu v plné síle. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `combo`               | ne            | objekt                                                | žádný                | Údery do `window` ticků po sobě procházejí `steps`. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fireSeconds`         | ne            | celé číslo, sekundy                                   | `0`                  | Zapálí tvora na tolik sekund, když úder zasáhne. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `fireSkips`           | ne            | seznam id entit nebo druhů                            | žádný                | Tvory, které zásah nikdy nezapálí, například ty, které už řeší `finisher`. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `finisher`            | ne            | objekt                                                | žádný                | Dorážka proti odpovídajícím mobům po úderu. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `chargeLeap`          | ne            | objekt                                                | žádný                | Podržení použití a puštění vystřelí hráče vpřed. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `landingSlam`         | ne            | objekt                                                | žádný                | Dopad po dostatečném čase ve vzduchu ublíží a zasáhne všechno v okolí. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `onHit`               | ne            | pole objektů                                          | žádný                | Každá položka použije účinek lektvaru a/nebo plošné poškození, když zásah dopadne. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unbreakable`         | ne            | `true` nebo `false`                                   | `false`              | Předmět se neopotřebuje a neukazuje lištu poškození                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `noBlockBreak`        | ne            | boolean                                               | `false`              | Švih předmětem v hlavní ruce neroztříští žádný blok, stejně jako kreativní meč                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `attackSpeed`         | ne            | desetinné číslo                                       | podle třídy nástroje | U `tool` atribut rychlosti útoku, tak jako je u meče `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `cooldown`            | ne            | celé číslo, ticky                                     | `0`                  | U `food`, `drink` a `potion`, jak dlouho předmět po spotřebování odmítá opětovné použití; u předmětu, který `rolls`, jak dlouho mezi hody; u předmětu, který `runs`, jak dlouho do dalšího pravého kliknutí, zobrazené jako vanilla odpočet předmětu                                                                                                                                                                                                                                                                               |
| `container`           | drink         | název předmětu                                        | žádný                | Co zůstane, například láhev. U předmětu `container` je tento klíč místo toho vlastním nastavením váčku, viz [Kontejnery](#kontejnery)                                                                                                                                                                                                                                                                                                                                                                                              |
| `crop`                | seed          | název bloku                                           | žádný                | Plodina, kterou sází                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `soil`                | seed          | název bloku                                           | `minecraft:farmland` | Na co ji lze zasadit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `rolls`               | ne            | `coin`, `d6`, `2d6+1`, kostka nebo balíček            | žádný                | U obyčejného předmětu pravé kliknutí hodí tak, jako by to udělalo `/rdplserver game`, a oznámí to výchozímu publiku balíčku. Viz [Kostky a balíčky karet](08-game-modes.md#kostky-a-balíčky-karet)                                                                                                                                                                                                                                                                                                                                 |
| `rollStore`           | ne            | název cíle skóre                                      | žádný                | Pro předmět s `rolls`: cíl skóre, do kterého se při každém použití uloží součet hodu jako skóre držitele. Neexistující cíl hod odmítne řádkem v chatu                                                                                                                                                                                                                                                                                                                                                                              |
| `curioSlot`           | ne            | název slotu Curios                                    | žádný                | Slot Curios, do kterého lze předmět nasadit, u předmětu libovolného typu. Bez nainstalovaného Curios se ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `locatesEye`          | ne            | boolean                                               | `false`              | `true`: u předmětu, který `locates`, pravé kliknutí, které místo najde, také hodí od držitele k němu očko enderu, které letí jako vanilla očko enderu                                                                                                                                                                                                                                                                                                                                                                              |
| `locatesSound`        | ne            | id zvukové události                                   | žádný                | U předmětu, který `locates`, zvuk přehraný držiteli při každém pravém kliknutí, například `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                      |
| `locatesRange`        | ne            | celé číslo, bloky                                     | `0`                  | U předmětu, který `locates`, jak daleko smí být místo, měřeno vodorovně od držitele. Místo dál se počítá jako nenalezené. `0` nenastaví žádný limit                                                                                                                                                                                                                                                                                                                                                                                |
| `wornEffects`         | ne            | seznam efektů                                         | žádný                | Efekty lektvaru držené na nositeli, dokud je předmět ve svém slotu Curios, jako `potion`, `amplifier`, `ambient` a `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornAttributes`      | ne            | seznam změn atributů                                  | žádný                | Změny atributů držené na nositeli, dokud je předmět ve svém slotu Curios, jako `attribute`, `amount` a `operation`                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `runs`                | ne            | ID funkce                                             | žádný                | U prostého předmětu pravé kliknutí, ve vzduchu nebo na bloku, spustí funkci jako držitel a u držitele, na serveru. Běží až po pevném použití `rolls`, `locates`, `passesTurn`, `sleepingBag` nebo `seasonClock`, pokud je předmět má. Funkce, kterou žádný balíček neposkytuje, se zapíše do logu a nic se nespustí. Bez ní pravé kliknutí dělá, co dělalo dřív                                                                                                                                                                    |
| `script`              | ne            | text                                                  | žádný                | Skript spuštěný při pravém kliknutí, viz [Skriptování](09-control-1.md#skriptování). Lze nastavit spolu s `runs`. Skript, jehož výsledek je `"cancel"`, přeskočí cooldown předmětu                                                                                                                                                                                                                                                                                                                                                 |
| `scriptFile`          | ne            | cesta                                                 | žádný                | Totéž jako cesta pod `scripts/` končící na `.js`, viz [Skriptování](09-control-1.md#skriptování)                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `firework`            | ne            | objekt                                                | žádný                | Pravé kliknutí odpálí nebo spustí ohňostroj, u předmětu jakéhokoli typu. Viz [Ohňostroje](#ohňostroje)                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `needs`               | ne            | objekt                                                | žádný                | Co musí hráč splnit, aby předmět vůbec mohl použít. Hráč, který to nesplní, s předmětem nepravým kliknutím ani úderem nic neudělá a dostane zprávu, že ho zatím použít nemůže. Klíče jsou `advancement` a trvalé klíče `unlock` brány: `team`, `notTeam`, `anyTeam`, `tag`, `objective` s `scoreAtLeast` a `scoreOf`                                                                                                                                                                                                               |
| `fallImmune`          | ne            | boolean                                               | `false`              | Jen brnění. `true` u kusu `feet`: kdo ho nosí, nedostane žádné poškození pádem. Jiný slot nebo jiný typ zapíše do logu chybu a klíč se ignoruje                                                                                                                                                                                                                                                                                                                                                                                    |
| `explosionResistance` | ne            | desetinné číslo, 0 až 1                               | `0`                  | Jen brnění. Podíl poškození od výbuchu, který se odečte; `0.1` je deset procent. Sčítá se přes nošené kusy a omezuje se na `1`. Odečítá se dřív, než se počítají body brnění                                                                                                                                                                                                                                                                                                                                                       |
| `knockbackResistance` | ne            | desetinné číslo, 0 až 1                               | `0`                  | Jen brnění. Odolnost proti odhození, která se přidá, dokud je kus nasazený ve svém slotu. `0.6` je šedesát procent, `1` znamená žádnou. Přičte se k obecné odolnosti nositele proti odhození a při sundání kusu zmizí                                                                                                                                                                                                                                                                                                              |
| `attractItems`        | ne            | objekt                                                | žádný                | Přitahuje upuštěné předměty k držiteli každý tik: u brnění, dokud se nosí, u jakéhokoli jiného předmětu, dokud je v hlavní ruce                                                                                                                                                                                                                                                                                                                                                                                                    |
| `heldSound`           | ne            | název zvuku                                           | žádný                | Zvuk, který se ve smyčce přehrává hráči držícímu předmět v kterékoli ruce, třeba bzučení světelného meče, a skončí, jakmile předmět vymění nebo odloží. Slyší ho jen držitel, v plné hlasitosti a bez směru. Zvuk nepotřebuje jiný záznam v `sounds.json` než ten, který jmenuje soubor                                                                                                                                                                                                                                            |
| `locates`             | ne            | `Village`, `minecraft:river`                          | žádný                | U prostého předmětu najde pravé kliknutí nejbližší místo tohoto jména a namíří na ně předmět jako kompas. Název je vanilla struktura nebo biom, případně název zaregistrovaný přes `locateAs`. Předmět se skládá po 1. Viz odstavec o lokátorovém kompasu výše                                                                                                                                                                                                                                                                     |
| `passesTurn`          | ne            | boolean                                               | `false`              | `true`: u obyčejného předmětu pravé kliknutí předá tah držitele, jako to dělá `/rdplserver game pass`. `false`: nepředá. Viz [Střídání tahů](08-game-modes.md#střídání-tahů)                                                                                                                                                                                                                                                                                                                                                       |
| `portway`             | portway       | objekt                                                | žádný                | Nastavení cestovního předmětu: [klíče průchodu](#průchody), které platí pro cestu, plus `consume` a `bind`. Viz [Cestovní předměty](#cestovní-předměty)                                                                                                                                                                                                                                                                                                                                                                            |
| `sleepingBag`         | ne            | boolean                                               | `false`              | `true`: u obyčejného předmětu pravé kliknutí na horní stranu bloku uloží držitele ke spánku a noc se přeskočí jako u postele. Nenastavuje bod oživení a nespotřebuje se. Funguje jen tam, kde je spánek povolen. Ignoruje se s `locates`, `rolls` nebo `passesTurn`. `false`: nikoho ke spánku neuloží                                                                                                                                                                                                                             |
| `requires`            | ne            | seznam id módů nebo namespace balíčků                 | žádný                | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight`              | ne            | číslo od 0                                            | žádný                | Nesená váha jednoho tohoto předmětu (u bloku jeho předmětu) v jednotce souborů vah. Přebíjí všechny záznamy souborů vah. Viz [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                                                                                                                                                                                                                                          |
| `fireResistant`       | ne            | logická hodnota                                       | `false`              | `true`: upuštěný předmět nehoří v ohni ani v lávě. `false` odolnost vůči ohni odebere                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `rarity`              | ne            | `common`, `uncommon`, `rare`, `epic` nebo barva chatu | `common`             | Nastaví vzácnost předmětu, která barví jeho jméno. Funguje i barva jako `gold` nebo `dark_purple`. Přebíjí `rarity` každé varianty. Neznámý název zaloguje chybu a předmět bude `common`                                                                                                                                                                                                                                                                                                                                           |
| `rarityWhen`          | ne            | seznam objektů                                        | žádná                | Vzácnost závislá na svazku. Každá položka má `rarity`, zapsanou jako výše, a `nbt` (SNBT, které `minecraft:custom_data` svazku musí obsahovat), `damage` (hodnota poškození svazku), nebo obojí. První položka, která sedí, vyhraje nad `rarity`. Svazek s vlastní komponentou `minecraft:rarity` si ji ponechá                                                                                                                                                                                                                    |
| `glint`               | ne            | boolean                                               | beze změny           | `true`: předmět vždy ukazuje lesk kouzla. `false`: nikdy, ani když je začarovaný                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantability`      | ne            | int, 0 nebo více                                      | beze změny           | Jak dobrá kouzla dá předmětu zaklínací stůl, u jakéhokoli druhu předmětu. Zlato je 22. `0` stůl od začarování odradí. Stůl nabídne jen kouzla, která se k předmětu hodí                                                                                                                                                                                                                                                                                                                                                            |
| `full3d`              | ne            | boolean                                               | podle `type`         | `true`: drží se jako nástroj nebo meč. `false`: drží se jako obyčejný předmět. Vybírá rodiče vygenerovaného modelu, takže nic nedělá, když balíček dodává vlastní model předmětu                                                                                                                                                                                                                                                                                                                                                   |
| `attributes`          | ne            | objekt                                                | žádný                | Modifikátory atributů přidané k vlastním atributům předmětu, například `{"attackDamage": 4}`. Dlouhý tvar `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` nastaví navíc `operation` (`0` přidá, `1` násobí základ, `2` násobí součet) a `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` nebo `head`. Bez slotu se použije výchozí slot předmětu: slot brnění u brnění, jinak hlavní ruka. Modifikátory se přičtou k vlastním a stack, který už nese vlastní modifikátory atributů, zůstane beze změny |
| `repair`              | ne            | `false`, nebo id předmětu, `#tag` nebo `*`            | žádný                | `false` odebere komponentu opravitelnosti, takže kovadlina opravu odmítne, i když se dva stejné předměty stále spojí. Jakékoli jiné id předmětu, `#tag` nebo `*` nastaví komponentu opravitelnosti s cenou jako ve vanille. `true` nebo prázdný řetězec zaloguje chybu a oprava zůstane beze změny. Vlastní `repair` předmětu přebíjí jakékoli pravidlo souboru kovadliny. U `bow` řetězec zůstává vlastním materiálem opravy luku, jako dřív                                                                                      |

### Ohňostroje

*předměty*

Objekt `firework` na jakémkoli předmětu, ať je jeho `type` jakýkoli, způsobí, že pravé kliknutí vypustí raketu. Raketa je vanilla, takže její let, vanilla výbuch i poškození fungují jako obvykle a vlastní částicové výbuchy předmětu přijdou navíc.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Klíč         | Povinný | Hodnota                    | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------ | ------- | -------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | ne      | objekt                     | žádný    | Pravé kliknutí předmětem vypustí nebo odpálí ohňostroj                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `replaceUse` | ne      | boolean                    | `false`  | `false`: předmět s vlastním pravým kliknutím (jídlo, pití, nástroj, `rolls`, `locates` a podobně) si ho ponechá a ohňostroj vystřelí jen při plížení. Předmět bez vlastního použití vystřelí obyčejným kliknutím. `true`: obyčejné kliknutí vždy vystřelí a vlastní použití předmětu se ztratí                                                                                                                                                                                                             |
| `mode`       | ne      | `launch` nebo `burst`      | `launch` | `launch`: raketa stoupá po dobu `flight` a pak vybuchne. `burst`: raketa vybuchne hned na cíli                                                                                                                                                                                                                                                                                                                                                                                                             |
| `on`         | ne      | `block`, `air` nebo `both` | `block`  | `block`: pravý klik na blok a raketa stojí na kliknuté straně jako ta vanilla. `air`: pravý klik do vzduchu a začne 2 bloky ve směru pohledu. `both`: obojí                                                                                                                                                                                                                                                                                                                                                |
| `flight`     | ne      | int `0` až `3`             | `1`      | Doba letu jako ve vanille, kde `1` je asi sekunda                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `consume`    | ne      | boolean                    | `true`   | Při každém vypuštění se spotřebuje jeden předmět. V kreativu se nespotřebuje                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `dispense`   | ne      | boolean                    | `true`   | `true`: dávkovač vystřelí předmět jako raketu: `launch` ze strany, kam míří, `burst` na blok před sebou. `false`: dávkovač předmět vyhodí jako bez `firework`                                                                                                                                                                                                                                                                                                                                              |
| `explosions` | ne      | seznam                     | žádný    | Vanilla výbuchy, každý s klíči níže. Prázdný seznam znamená žádný vanilla výbuch a žádné vanilla poškození                                                                                                                                                                                                                                                                                                                                                                                                 |
| `detonate`   | ne      | id funkce nebo objekt      | žádný    | Funkce spuštěná na pozici rakety při každé detonaci, na serveru. Ve stejný okamžik se spustí událost skriptu `firework_burst`. Funkce, kterou žádný balíček nedodává, se zapíše do logu a nic se nespustí. Objektová forma bere `runs`, `script` nebo `scriptFile`, `args` a `include`, vše nepovinné, jak je uvedeno v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Nejdřív běží funkce, potom skript, s navázaným `pos`. Skript, který selže, se zaloguje a nic nezmění |
| `burst`      | ne      | objekt nebo seznam objektů | žádný    | Vlastní výbuchy předmětu: částice předmětu vymrštěné z místa rakety při detonaci. Jeden objekt se počítá jako seznam o jednom prvku                                                                                                                                                                                                                                                                                                                                                                        |

**Klíče záznamu `explosions`**

| Klíč               | Povinný | Hodnota                                                    | Výchozí                     | Co dělá                                                         |
| ------------------ | ------- | ---------------------------------------------------------- | --------------------------- | --------------------------------------------------------------- |
| `shape`            | ne      | `small_ball`, `large_ball`, `star`, `creeper` nebo `burst` | `small_ball`                | Vanilla tvar toho výbuchu                                       |
| `colors`, `fade`   | ne      | seznam hex barev                                           | `colors` bílá, `fade` žádná | Barvy a barvy, do kterých přechází, jako vanilla barviva        |
| `trail`, `twinkle` | ne      | boolean                                                    | `false`                     | `true`: přidá vanilla stopu a třpyt. `false`: nepřidá ani jedno |

**Klíče záznamu `burst`**

| Klíč       | Povinný             | Hodnota                                    | Výchozí                                           | Co dělá                                                                                                                                                                                                                                                                       |
| ---------- | ------------------- | ------------------------------------------ | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | ano                 | název předmětu                             | žádný                                             | Předmět, jehož ikonu částice ukazují. Bez něj se záznam vynechá s chybou v logu                                                                                                                                                                                               |
| `texture`  | ne                  | cesta k textuře                            | žádný                                             | Částice nakreslená z textury místo předmětu: `mypack:particle/popcorn` je `assets/mypack/textures/particle/popcorn.png`. Potřebuje RDPL na klientovi; klient bez něj u tohoto záznamu žádnou částici nevidí. Když jsou nastaveny `particle` i `texture`, použije se `texture` |
| `count`    | ne                  | int `1` až `200`                           | `40`                                              | Kolik částic                                                                                                                                                                                                                                                                  |
| `speed`    | ne                  | float                                      | `0.3`                                             | Rychlost částic v blocích za tick                                                                                                                                                                                                                                             |
| `pattern`  | ne                  | `sphere`, `ring`, `fountain` nebo `points` | `sphere`                                          | `sphere`: všemi směry. `ring`: plochý vodorovný kruh. `fountain`: kužel nahoru. `points`: seznam `points`                                                                                                                                                                     |
| `points`   | s `pattern: points` | seznam `[x, y, z]`                         | žádný                                             | Jedna částice na bod, vymrštěná tím směrem a přepočtená na `speed`. `count` se ignoruje. Bez použitelného bodu se záznam vynechá                                                                                                                                              |
| `spread`   | ne                  | float `0` až `1`                           | `0`                                               | Náhodný rozptyl přidaný ke každému směru                                                                                                                                                                                                                                      |
| `delay`    | ne                  | int `0` až `40`                            | `0`                                               | Ticky po detonaci, kdy se záznam spustí, z místa, kde raketa vybuchla                                                                                                                                                                                                         |
| `sound`    | ne                  | název zvuku                                | výbuch, když je `explosions` prázdné, jinak žádný | Zvuk, který server přehraje při detonaci. Vanilla výbuch přehraje svůj vlastní                                                                                                                                                                                                |

**Libovolný tvar jsou data.** Vzor `points` bere směry, které napíšeš, takže srdce, písmeno nebo prstenec zrníček nepotřebuje žádný kód. Dej mu tolik záznamů, kolik tvar potřebuje, a pomocí `delay` kresli jeden po druhém.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Výroba ohňostroje**

Balíček může vyrobit raketu a hvězdu jako vlastní recepty. Recepty jsou dynamické, takže ani jeden není v knize receptů ani v JEI. Vyrobená raketa vzlétne s letem a vanilkovými výbuchy z mřížky, ne s `flight` a `explosions` objektu `firework` předmětu, a její vlastní položky `burst` stále pocházejí z tohoto objektu. Vyrobená raketa bez hvězdy nemá žádné vanilkové výbuchy a `explosions` se nepřidají, jako ve vanille.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Klíče receptu ohňostrojové rakety**

| Klíč        | Povinný | Hodnota                                  | Výchozí                                | Co dělá                                                                                                                   |
| ----------- | ------- | ---------------------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `type`      | ano     | `resourcedatapackloader:firework_rocket` | žádný                                  | Typ receptu                                                                                                               |
| `result`    | ne      | objekt předmětu s `id` a `count`         | `minecraft:firework_rocket`, počet `3` | Vyrobená raketa                                                                                                           |
| `paper`     | ne      | objekt předmětu                          | `minecraft:paper`                      | Jeden papír, který mřížka přijme                                                                                          |
| `powder`    | ne      | objekt předmětu                          | `minecraft:gunpowder`                  | Let: počet prachu v mřížce, od `1` do `maxPowder`                                                                         |
| `star`      | ne      | objekt předmětu                          | `minecraft:firework_star`              | Každá hvězda v mřížce přidá svůj vanilkový výbuch z jejího `Explosion`. Hvězda bez něj nepřidá nic. Libovolný počet hvězd |
| `maxPowder` | ne      | celé číslo `1` až `3`                    | `3`                                    | Nejvíc prachu, který mřížka přijme                                                                                        |

**Klíče receptu ohňostrojové hvězdy**

| Klíč                  | Povinný | Hodnota                                                    | Výchozí                                                                                 | Co dělá                                                                                                                                              |
| --------------------- | ------- | ---------------------------------------------------------- | --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | ano     | `resourcedatapackloader:firework_star`                     | žádný                                                                                   | Typ receptu                                                                                                                                          |
| `result`              | ne      | objekt předmětu s `id` a `count`                           | `minecraft:firework_star`, počet `1`                                                    | Vyrobená hvězda                                                                                                                                      |
| `powder`              | ne      | objekt předmětu                                            | `minecraft:gunpowder`                                                                   | Přesně jeden v mřížce vytvoří novou hvězdu. Bez něj mřížka vytvoří přechod jedné hvězdy výsledného předmětu: její barviva se stanou barvami přechodu |
| `shapes`              | ne      | seznam objektů s `ingredient` a `shape`                    | ohnivý náboj `large_ball`, zlatý oblázek `star`, hlava kreepera `creeper`, pero `burst` | Tvary. Uvedené `shapes` nahradí vanilkový seznam. V mřížce nejvýš jeden předmět tvaru                                                                |
| `shapes[].ingredient` | ano     | objekt předmětu                                            | žádný                                                                                   | Předmět, který dává tvar                                                                                                                             |
| `shapes[].shape`      | ano     | `small_ball`, `large_ball`, `star`, `creeper` nebo `burst` | žádný                                                                                   | Vanilkový tvar, který dává                                                                                                                           |
| `flicker`             | ne      | objekt předmětu                                            | `minecraft:glowstone_dust`                                                              | Přidá vanilkové blikání. V mřížce nejvýš jeden                                                                                                       |
| `trail`               | ne      | objekt předmětu                                            | `minecraft:diamond`                                                                     | Přidá vanilkovou stopu. V mřížce nejvýš jeden                                                                                                        |

Barviva v mřížce dávají barvy jako ve vanille. Hvězdový předmět z balíčku ukazuje stejné barvy a tooltip tvaru jako vanilková hvězda. Ingredience, která odpovídá dvěma klíčům, například prach, který je zároveň hvězdou, odpovídá prvnímu zkontrolovanému klíči, takže překrývající se ingredience prachu a hvězdy se nepodporují.

**Spouštěčem je pravé kliknutí.** Házení a bití spouštěče nejsou, protože je žádný klíč předmětu nemodeluje. `cooldown` je obyčejný klíč předmětu a použije se po vypuštění. Raketa s `explosions` zraní okolní tvory přesně jako vanilla raketa a s prázdným seznamem nezpůsobí žádné poškození. Zrychlení elytrou není pokryto.

### Klíče variant předmětů

*předměty*

| Klíč         | Povinné      | Hodnota                              | Výchozí  | Co dělá                                                                                                                                                                                                                                               |
| ------------ | ------------ | ------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | ne           | 1 až 64                              | `64`     | Velikost stacku                                                                                                                                                                                                                                       |
| `rarity`     | ne           | `common`, `uncommon`, `rare`, `epic` | `common` | Barva názvu v popisku                                                                                                                                                                                                                                 |
| `healAmount` | food         | celé číslo, půlky kuřecích stehen    | `0`      | Obnovený hlad                                                                                                                                                                                                                                         |
| `saturation` | food         | desetinné číslo                      | `0.0`    | Obnovená sytost                                                                                                                                                                                                                                       |
| `tags`       | ne           | seznam id tagů                       | žádný    | Tagy předmětů, do kterých se tato varianta zapíše; soubory tagů se generují za tebe                                                                                                                                                                   |
| `potion`     | food, drink  | `potion,duration,amplifier`          | žádný    | Efekt aplikovaný, když se varianta sní nebo vypije. Čtvrtá část, `true`, z něj udělá ambientní. Prospěšný efekt je v popisku pojmenován zeleně, následovaný zesílením římskými číslicemi, když je nad 0, a žádný efekt, který dává, neukazuje částice |
| `potions`    | jídlo, nápoj | seznam objektů                       | žádný    | Několik efektů, které se použijí, když se varianta sní nebo vypije, každý s `potion` (název efektu), `duration` (ticky, `200`), `amplifier` (`0`) a `chance` (procenta, `100`; každá položka se losuje sama za sebe)                                  |

### Zbraně

*předměty*

Předmět může dosáhnout dál než výchozích `3.0` bloků, zranit tvory kolem svého cíle nebo procházet řetězec úderů. Klíče patří do souboru předmětu vedle `attackSpeed`. Příklad ostatní klíče vynechává.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` je dosah úderu s předmětem v hlavní ruce v blocích, nad `0` a nejvýše `64`. Platí i pro pravé kliknutí na tvory. Kreativní režim si ponechává svůj bonus dosahu navíc a k bloku se dosáhne jen tak daleko, jak hra dovolí.

`sweep` zraní další tvory kolem cíle, když úder dopadne v plné síle, tedy nad 90 % obnovy útoku. Má tyto klíče:

| Klíč     | Povinné | Hodnota                        | Výchozí | Co dělá                                         |
| -------- | ------- | ------------------------------ | ------- | ----------------------------------------------- |
| `shape`  | ne      | `box`, `arc`, `line`, `circle` | `box`   | Tvar, který vybírá tvory. Viz níže              |
| `reach`  | ne      | desetinné číslo, 0.1 až 64     | `3.0`   | Jak daleko tvar sahá, v blocích                 |
| `angle`  | ne      | desetinné číslo, 1 až 360      | `90.0`  | U `arc` šířka výseče ve stupních                |
| `width`  | ne      | desetinné číslo, 0.1 až 64     | `1.0`   | U `line` šířka pruhu v blocích                  |
| `damage` | ne      | desetinné číslo, 0 až 10       | `0.5`   | Podíl poškození úderu, který každý tvor dostane |

- `box` je vlastní vlna hry: tvory vedle cíle, nejvýše `attackReach` předmětu od hráče (bez něj `3.0`). Ostatní klíče se ignorují.
- `arc` je výseč před hráčem široká `angle` stupňů a dlouhá `reach` bloků, pro tvory zhruba ve výšce hráče.
- `line` je pruh široký `width` bloků podél hráčova pohledu, dlouhý `reach` bloků.
- `circle` jsou všichni tvorové do `reach` bloků od hráče, zhruba ve výšce hráče, před ním i za ním.

`combo` způsobí, že údery zasazené do `window` ticků po sobě procházejí `steps`, jeden krok na úder, a po posledním začínají znovu:

| Klíč     | Povinné | Hodnota                      | Výchozí | Co dělá                                                      |
| -------- | ------- | ---------------------------- | ------- | ------------------------------------------------------------ |
| `window` | ne      | celé číslo, ticky, nejméně 1 | `30`    | Nejdelší odstup dvou úderů, který se ještě počítá do řetězce |
| `steps`  | ano     | seznam kroků                 |         | Jeden krok na úder. Alespoň jeden                            |

Každý krok má tyto klíče:

| Klíč     | Povinné | Hodnota                   | Výchozí          | Co dělá                                                              |
| -------- | ------- | ------------------------- | ---------------- | -------------------------------------------------------------------- |
| `damage` | ne      | desetinné číslo, 0 až 100 | `1.0`            | Násobí poškození úderu před brněním                                  |
| `sweep`  | ne      | objekt                    | `sweep` předmětu | Nahradí `sweep` předmětu pro tento úder, se stejnými klíči jako výše |

Kombo se posouvá a vlna se spouští jen úderem v plné síle. Slabší úder kombo vynuluje a nedostane ani poškození kroku, ani vlnu. Postup se drží u každého hráče v paměti a nikdy se neukládá. Odhlášení, přepnutí na jiný předmět nebo vypršení `window` ho vynuluje. Vlna nikdy nezraní hráče, cíl, spojence, pozorovatele ani značkovací stojany na zbroj a každý tvor dostane `damage` násobek úderu po násobiči kroku. Úder, jehož základní poškození není vyšší než poslední poškození cíle, zahodí odolnost proti zranění dříve, než se použije násobič kroku, takže ho krok nemůže zvýšit; týká se to jen rychlosti útoku 2 a více.

`fireSeconds` zapálí cíl na tolik sekund při každém zasaženém úderu předmětu, v celých sekundách, `0` nebo více. `fireSkips` vyjmenuje tvory, které nikdy nezapálí, podle id nebo druhu (`"fireSkips": ["#skeleton"]` s `finisher` na kostrách), zapsané jako `finisher.targets`; bez `fireSeconds` nedělá nic a log to říká.

`finisher` zasadí druhý úder odpovídajícím mobům, až po vanilla úderu a na konci téhož ticku. Vanilla úder si tak zachová odhození, zametání a opotřebení výdrže a hráč dostane zkušenost i dropy. Cíl, který mezitím zemřel nebo se odnačetl, se přeskočí.

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:bogged", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Klíč         | Povinný | Hodnota                  | Výchozí   | Co dělá                                                                                                      |
| ------------ | ------- | ------------------------ | --------- | ------------------------------------------------------------------------------------------------------------ |
| `targets`    | ano     | seznam id entit a druhů  | žádný     | Moby, které to dostanou, jako u zámků spawnu. Každý kostlivec je vypsán podle id                             |
| `health`     | ne      | desetinné číslo nad 0    | žádný     | Nejdřív nastaví zdraví cíle na tuto hodnotu                                                                  |
| `damage`     | ne      | desetinné číslo nad 0    | žádný     | Pak způsobí toto pevné poškození bez útočníka                                                                |
| `damageType` | ne      | název typu poškození     | `generic` | Zdroj toho poškození. Název bez jmenného prostoru znamená `minecraft:`; neznámý název spadne na `generic`    |
| `push`       | ne      | `{horizontal, vertical}` | `0`, `0`  | Náhodný bočný impuls až do `horizontal` na každou stranu a impuls nahoru až do `vertical`, každý od 0 do 100 |

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` vyjmenuje efekty, které se losují při každém zasaženém úderu. Každý záznam losuje svou vlastní `chance` jednou za úder. Lektvar jde na cíl; s `radius` nad 0 jde i na každého tvora do tolika bloků od cíle, nikdy na hráče, spoluhráče, diváky ani neviditelné stojany brnění. `extraDamage` se přidá k úderu na cíli a způsobí se zvlášť každému z těch tvorů, takže cíl nikdy nedostane zásah dvakrát. Poškození v oblasti předmět znovu nespustí. `swept` dá lektvar také každému tvorovi, kterému `sweep` ublížil.

| Klíč          | Povinné | Hodnoty                     | Výchozí | Význam                                                                                                              |
| ------------- | ------- | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------- |
| `potion`      | ne      | id lektvaru                 | žádný   | Efekt, který se použije. Vynechejte ho, jde-li jen o poškození; záznam bez `potion` i bez `extraDamage` se přeskočí |
| `duration`    | ne      | celé číslo, ticky, 1 a více | `100`   | Jak dlouho efekt trvá                                                                                               |
| `amplifier`   | ne      | celé číslo, 0 a více        | `0`     | Úroveň efektu minus jedna                                                                                           |
| `chance`      | ne      | desetinné číslo, 0 až 1     | `1.0`   | Šance při každém zasaženém úderu                                                                                    |
| `radius`      | ne      | desetinné číslo, 0 až 16    | `0`     | `0` znamená jen cíl                                                                                                 |
| `extraDamage` | ne      | desetinné číslo, 0 až 100   | `0`     | Přidá se k úderu a způsobí se každému tvorovi v okruhu                                                              |
| `swept`       | ne      | `true` nebo `false`         | `false` | Lektvar dá i tvorům, kterým `sweep` ublížil                                                                         |
| `particles`   | ne      | název částice               | žádný   | Částice na každém zasaženém tvorovi, vidí je každý klient                                                           |
| `sound`       | ne      | id zvuku                    | žádný   | Přehraje se jednou na cíli                                                                                          |

`unbreakable` odebere předmětu trvanlivost, takže se nikdy neopotřebuje a nezobrazuje lištu. `noBlockBreak` zabrání rozbití bloku, zatímco je předmět v hlavní ruce, v přežití i v kreativním režimu. Obojí funguje u předmětů RDPL i u odvozených předmětů.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funguje na předmětech `tool`. Podržení použití nabíjí a puštění vystřelí hráče směrem, kam se dívá, podle toho, jak dlouho držel (nejvýše `maxTicks`); puštění před `minTicks` nic neudělá. Nabíjení zpomaluje chůzi, stejně jako tažení luku. `landingSlam` funguje na libovolném předmětu s klíči zbraně: dokud předmět drží v hlavní ruce, počítá se čas strávený ve vzduchu a při dopadu po aspoň `minAirTicks` je každý tvor do `radius` bloků od hráče, kromě hráče, spoluhráčů, diváků a neviditelných stojanů brnění, zraněn za `damage` násobené poměrem času ve vzduchu k `fullAirTicks` (nejvýše 1), dostane lektvar, je odhozen pryč a nadzvednut. Obyčejný skok má kolem 12 ticků ve vzduchu, takže `minAirTicks` nastavte výš, pokud nemá každý skok dopadat úderem. Oba klíče jsou nezávislé.

| Klíč                       | Povinné | Hodnoty                        | Výchozí | Význam                                                                |
| -------------------------- | ------- | ------------------------------ | ------- | --------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | ne      | celé číslo, 0 a více           | `10`    | Ticky držení, než puštění vystřelí                                    |
| `chargeLeap.maxTicks`      | ne      | celé číslo, 1 a více           | `40`    | Ticky držení pro plný výstřel; pod `minTicks` se zvedne na `minTicks` |
| `chargeLeap.upward`        | ne      | desetinné číslo, 0 až 8        | `1.25`  | Rychlost nahoru při plném nabití                                      |
| `chargeLeap.forward`       | ne      | desetinné číslo, 0 až 8        | `1.0`   | Rychlost vpřed při plném nabití                                       |
| `chargeLeap.cooldown`      | ne      | celé číslo v tiktech, 0 a více | `0`     | Ochlazení předmětu po výstřelu                                        |
| `chargeLeap.onGround`      | ne      | `true` nebo `false`            | `true`  | Nabíjení začne a výstřel se provede jen ve stání na zemi              |
| `landingSlam.radius`       | ne      | desetinné číslo, 0.5 až 32     | `6`     | Bloky kolem hráče                                                     |
| `landingSlam.damage`       | ne      | desetinné číslo, 0 až 1000     | `0`     | Poškození při plném čase ve vzduchu                                   |
| `landingSlam.minAirTicks`  | ne      | celé číslo, 1 a více           | `5`     | Čas ve vzduchu potřebný pro dopad                                     |
| `landingSlam.fullAirTicks` | ne      | celé číslo, 1 a více           | `35`    | Čas ve vzduchu pro plné poškození; pod `minAirTicks` se zvedne na něj |
| `landingSlam.potion`       | ne      | id lektvaru                    | žádný   | Efekt dostane každý zasažený tvor                                     |
| `landingSlam.duration`     | ne      | celé číslo v tiktech, 1 a více | `100`   | Délka efektu                                                          |
| `landingSlam.amplifier`    | ne      | celé číslo, 0 a více           | `0`     | Úroveň efektu minus jedna                                             |
| `landingSlam.knockback`    | ne      | desetinné číslo, 0 až 16       | `0`     | Odhození od hráče; odolnost vůči odhození ho zmenšuje                 |
| `landingSlam.lift`         | ne      | desetinné číslo, 0 až 4        | `0`     | Vzhůru tlak na každého tvora                                          |
| `landingSlam.particles`    | ne      | název částice                  | žádný   | Částice u nohou hráče, vidí je každý klient                           |
| `landingSlam.sound`        | ne      | id zvuku                       | žádný   | Přehraje se jednou u nohou hráče                                      |

`bow` je tvůj vlastní luk. Každý klíč je nepovinný a luk bez nich je vanilla luk.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Klíč         | Povinné | Hodnota                            | Výchozí      | Co dělá                                                                                                                                       |
| ------------ | ------- | ---------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | ne      | celé číslo, 0 a více               | `384`        | Počet výstřelů, než se rozbije. `0` se nikdy neopotřebuje                                                                                     |
| `repair`     | ne      | id předmětu, nebo `#` a název rudy | žádný        | Co ho opraví na kovadlině. Název rudy, jako `#gemRuby`, přijme jakýkoli předmět s tímto názvem ve slovníku rud                                |
| `damage`     | ne      | desetinné číslo, 0 a více          | `1.0`        | Násobí základní poškození šípu. Síla se připočítává navrch, jako ve vanille                                                                   |
| `velocity`   | ne      | desetinné číslo, 0 a více          | `1.0`        | Násobí rychlost šípu. Rychlejší šíp také víc zraní, jako ve vanille                                                                           |
| `drawTime`   | ne      | desetinné číslo, 0.05 a více       | `1.0`        | Mění 20 ticků, které trvá plné natažení. `0.5` natáhne za 10 ticků. Animace tažení to sleduje, takže hodnoty `pull` modelu dál běží od 0 do 1 |
| `inaccuracy` | ne      | desetinné číslo, 0 a více          | `1.0`        | Jak daleko šípy uhýbají. `0` letí rovně                                                                                                       |
| `ammo`       | ne      | seznam id předmětů                 | jakýkoli šíp | Jen tyto předměty luk nabijí. Předmět, který není šípem, vystřelí obyčejný šíp a sebere se jako obyčejný šíp                                  |

Klíče luku na předmětu jiného typu se zapíší do logu a ignorují se. Model je váš: dejte mu obvyklá přepsání `pull` a `pulling`, jako to dělá model vanilla luku.

### Odvozené předměty

*předměty*

`<namespace>/items/*.json`

Odvozený předmět je samostatný předmět s vlastním názvem, který funguje podle chování jiného předmětu. Základ uvedeš klíčem `item`, stejně jako varianta entity uvádí svou `entity`, a soubor dostane kopii třídy a polí toho předmětu pod svým registračním názvem, s přenesenými komponentami základu. Základní předmět zůstane beze změny. Odtud měníš data předmětu v `components`, jeho skutečná pole pomocí `set`, necháš metody vracet pevné hodnoty pomocí `returns` a předmět přidáš do seznamu módu pomocí `addTo`. Blokový předmět jako základ se zaloguje a vynechá: zkopíruj jeho blok odvozeným blokem, popsaným za touto sekcí. Předmět získá model z definice modelu předmětu `assets/<ns>/items/<name>.json` jako každý jiný předmět.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantable": { "value": 30 }
  },
  "set": {
    "canCombineRepair": false
  },
  "returns": {
    "isFoil": true
  }
}
```

| Klíč          | Povinné | Hodnota                                  | Výchozí | Co dělá                                                                                                                                |
| ------------- | ------- | ---------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | ano     | `<mod>:<item>`                           |         | Předmět ke zkopírování. Musí být zaregistrován, když se odvozený předmět načítá, takže pro modu, která ho poskytuje, použij `requires` |
| `components`  | ne      | objekt id komponenty a hodnoty           | žádný   | Mění datové komponenty předmětu. Viz `components` níže                                                                                 |
| `set`         | ne      | objekt cesty k poli s tečkami a hodnotou | žádný   | Zapisuje pole kopie. Viz `set` níže                                                                                                    |
| `returns`     | ne      | objekt názvu metody a konstanty          | žádný   | Nechá metody kopie vracet konstantu. Viz `returns` níže                                                                                |
| `calls`       | ne      | objekt názvu metody a skriptu            | žádný   | Spustí skript, když hra zavolá metodu. Viz `calls` níže                                                                                |
| `addTo`       | ne      | `<fully.qualified.Class>.<member>`       | žádný   | Přidá nový předmět do statické kolekce jiné třídy. Viz `addTo` níže                                                                    |
| `name`        | ne      | text                                     | žádný   | Zobrazovaný název, jako u variant entit. Stane se komponentou `minecraft:item_name`. Bez něj má předmět svůj překladový klíč           |
| `creativeTab` | ne      | název záložky                            | žádný   | Záložka, ve které se předmět objeví                                                                                                    |
| `requires`    | ne      | seznam ID modů                           | žádný   | Vynechá předmět, když uvedená mod není načtena                                                                                         |
| `inherits`    | ne      | soubor rodičovského předmětu             | žádný   | Převezme klíče rodiče. `components`, `set` nebo `returns` potomka nahradí celé, neslučují se                                           |

Tyto klíče si na odvozeném předmětu zachovávají obvyklý význam: `curioSlot` (a jeho starší název `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` a `needs`. Odvozený předmět s `cooldown`, `firework`, `runs`, `script`, `scriptFile` nebo `needs` je spustí při pravém kliknutí, ve vzduchu nebo na bloku, po vlastním použití základního předmětu, a skript, který vrátí `"cancel"`, přeskočí cooldown.

Tyto klíče na odvozeném předmětu nedělají nic, protože patří do třídy předmětu RDPL, kterou kopie nemá. Každý přítomný klíč se zaloguje jednou a ignoruje: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `passesTurn`, `record` a `seasonClock`. Jejich účinek, pokud nějaký je, už je v datových komponentách základního předmětu, nebo ho napíšeš pomocí `components`, `set` a `returns`.

#### `components`

Většina toho, co předmět v této verzi dělá, je datová komponenta, ne pole: výdrž, vzácnost, lesk začarování, schopnost přijmout začarování, pravidla nástroje, jídlo, modifikátory atributů. Piš je do `components`, což je objekt s id komponenty a hodnotou. Každou hodnotu čte kodek dané komponenty, takže se zapisuje přesně tak, jak se stejná komponenta píše v datapackovém předmětu nebo v příkazu `/give`. Samotné id nastaví komponentu, a id s `!` na začátku ji z kopie odstraní bez ohledu na hodnotu, jako v `"!minecraft:food": {}`.

Kopie začíná se všemi komponentami základu. Název předmětu a jeho model (vlastní registrační název) se pak nastaví a `components` se použijí jako poslední, takže přebijí všechno předtím. Komponenta, jejíž id není známé nebo se neukládá spolu se stacky, se odmítne. Hodnota, kterou její kodek nedokáže přečíst, se odmítne se zprávou kodeku. V obou případech se vynechá jen tato položka a zbytek předmětu se postaví.

| Příklad komponenty      | Hodnota                                                      | Co dělá                              |
| ----------------------- | ------------------------------------------------------------ | ------------------------------------ |
| `minecraft:max_damage`  | celé číslo                                                   | Výdrž                                |
| `minecraft:rarity`      | `common`, `uncommon`, `rare`, `epic`                         | Barva názvu                          |
| `minecraft:enchantable` | `{ "value": 30 }`                                            | Jak snadno přijme začarování         |
| `minecraft:tool`        | objekt s `rules`, `default_mining_speed`, `damage_per_block` | Co těží a jak rychle                 |
| `minecraft:item_name`   | textová komponenta                                           | Název. Přebije `name` a log to hlásí |

Jakákoli jiná trvalá komponenta funguje stejně. Protože `set` ke komponentě nedosáhne, hodnota uložená v záznamu, jako pravidla nástroje nebo modifikátory atributů, se mění tady a nikdy pomocí `set`.

#### Pojmenování polí a metod

Pole a metody se píší oficiálními názvy, které hra používá, například `canCombineRepair` nebo `isFoil`. Název se hledá nejdřív ve třídě základního předmětu, pak v každé nadtřídě nad ní, a použije se první shoda.

Metoda, která existuje s více seznamy parametrů, se musí pojmenovat s typy parametrů v závorkách, s jednoduchými názvy tříd a bez mezer: `use(Level,Player,InteractionHand)`, nebo `name(type,type)` pro dva parametry. Prostý název stačí, když ho má jen jedna metoda. Je-li název nejednoznačný, log vypíše možnosti. Název, který neodpovídá ničemu, se zaloguje a tato položka se přeskočí. Na dedikovaném serveru se název v `returns`, který žádná metoda třídy nemá, přeskočí bez záznamu v logu, protože metoda může existovat jen na klientu.

#### `set`

`set` je objekt s tečkovými cestami k polím a hodnotami, a to jen pro skutečná pole třídy předmětu. `"canCombineRepair": false` zapíše pole s tímto názvem na kopii. `"stats.level": 5` vstoupí do objektu, který drží `stats`, a zapíše tam. Statická pole se nikdy nezapisují, protože by každý předmět sdílel tu změnu.

| Hodnota JSON       | Typ pole                                                                                     | Poznámky                                                                           |
| ------------------ | -------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| číslo              | `int`, `long`, `short`, `byte`, `float`, `double`                                            | Celá čísla jen pro celočíselné typy, a hodnota se musí vejít do typu               |
| `true`, `false`    | `boolean`                                                                                    |                                                                                    |
| text               | `String`, `char`                                                                             | `char` přijímá text o jednom znaku                                                 |
| text               | výčet                                                                                        | Název konstanty, velkými nebo malými písmeny                                       |
| text               | `ToolMaterial`                                                                               | Konstanta `ToolMaterial` bez dvojtečky, například `iron` nebo `netherite`          |
| text               | `Identifier`                                                                                 | `mod:name`                                                                         |
| text               | `ItemStack`                                                                                  | Stack zapsaný tak, jak ho packy zapisují jinde. Nesmí vyjít prázdný                |
| text               | `Item`, `Block`, `Fluid`, `SoundEvent`, `MobEffect`, `EntityType`, `Potion` nebo `Attribute` | Název v registru. Musí být zaregistrován                                           |
| pole               | pole, nebo `List`, `Set` či `Collection`                                                     | Každý prvek sleduje tuto tabulku. Pole kolekce se nahradí celé, nikdy se nepřidává |
| objekt             | jakýkoli jiný objekt                                                                         | Vnořený objekt, viz níže                                                           |
| text `<ns>:<item>` | jakýkoli jiný objekt                                                                         | Znovupoužije objekt, který odvozený předmět postavil na stejné cestě, viz níže     |
| text `#<ns>:<tag>` | pole `TagKey`                                                                                | Tag z registru daného pole, například `#c:ingots/iron`                             |

**Vnořené objekty.** Objekt JSON pod `set` má stejné tři klíče jako soubor: `set`, `returns` a `addTo`. Mění kopii objektu, který pole drží, takže základní předmět a vše ostatní, co ten objekt sdílí, si zachová původní. Je to kopie při zápisu: kopírují se jen objekty podél cesty, kterou zapisuješ, a každé jiné pole ukazuje na stejný objekt jako základ.

Pole a kolekce se neprocházejí: cesta jimi nemůže vést a pole kolekce se nahrazuje celé z pole JSON. Výčet jako vnořený objekt je odmítnut, stejně jako záznam, což je podoba, v jaké je ve verzi většina vanilla dat (pro ta použij `components`), a objekt z balíčku `java.`.

Text `"<ns>:<item>"` místo objektu znovupoužije objekt toho odvozeného předmětu na stejné cestě. Dva odvozené předměty tak mohou sdílet jeden objekt a ten jmenovaný se postaví první.

#### `returns`

`returns` je objekt s názvem metody a konstantou, kterou metoda nyní vrací. Kopie metodu přepíše a vrátí tuto hodnotu. Použij to pro chování, které je metodou a ne komponentou nebo polem, například `isFoil`. Čísla, booleany a texty se zapisují přímo. Výčet bere název konstanty, stack předmětů nebo položka registru svůj název jako text, a hledají se až po registraci všech předmětů, takže mohou jmenovat předmět, který se načte později. Název, který na konci stále není zaregistrován, se zaloguje a základní chování zůstane.

Metoda je odmítnuta a položka vynechána, když je statická, final, private, package-private mimo balíček základu, nebo nemá návratovou hodnotu. Konstanta špatného typu je rovněž odmítnuta. Vnořený objekt pod `returns` funguje jen pro metody bez argumentů: je to kopie toho, co metoda vrací, upravená jako vnořený objekt `set`, a kopie je to, co metoda předá dál.

#### `calls`

`calls` spustí skript, když hra zavolá metodu, místo aby vrátila konstantu. Klíče pojmenovávají metody stejně jako `returns`, s typy parametrů, když je název přetížený. Každá hodnota je skript napsaný jako každý jiný skript RDPL: `script` pro vložený kód nebo `scriptFile` pro soubor v `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "useOn": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Název  | Co skript dostane                                                                                                |
| ------ | ---------------------------------------------------------------------------------------------------------------- |
| `self` | Samotný předmět                                                                                                  |
| `args` | JavaScriptové pole argumentů metody v pořadí                                                                     |
| `rdpl` | Skriptové API. Jeho svět je svět mezi argumenty, pokud nějaký je, jinak overworld, a jeho hráč je hráč mezi nimi |

Hodnota, kterou skript skončí, se stane výsledkem metody, převedeným na návratový typ: číslo pro číselný typ, `true` nebo `false` pro logický typ, objekt správné třídy, nebo text pro stack předmětů, výčet nebo položku registru, stejně jako je čte `returns`. Skript, který skončí bez hodnoty (`undefined`), selže, nebo vrátí hodnotu špatného typu, nechá běžet základní metodu, a log to řekne jednou pro každou metodu. Metoda bez návratové hodnoty je tu povolena: skript běží na jejím místě a základní metoda poběží, jen když skript selže.

Skript běží jen na logickém serveru. Když se metoda volá na klientu, běží základní metoda. Metoda se odmítne a položka se vynechá, když je statická, `final`, `private`, nebo `package-private` mimo balíček základu. Když je jedna metoda pojmenována v `returns` i v `calls`, `calls` vyhraje a log to řekne.

#### `addTo`

`addTo` je `<fully.qualified.Class>.<member>`. Členem je statické pole `Collection`, nebo statický getter bez argumentů zapsaný s prázdnými závorkami, například `com.example.Registry.items()`. Jakmile se vše zaregistruje, nový předmět se přidá do té kolekce, pokud v ní ještě není, a jen když typ prvků kolekce předmět přijímá. Použij to pro modu, která vede vlastní seznam předmětů, aby se s kopií zacházelo jako s originálem.

#### Co kopie nedostane

Kopie je samostatný objekt se zkopírovanými poli základu, takže tyto věci se nepřenesou:

- Kontroly identity jako `== ModItems.X` a porovnání `getClass`. Kód, který testuje základní předmět, kopii nepozná.
- Registrace vázané na základní předmět: jeho tagy, jeho recepty a cokoli, co k němu mod připojil podle předmětu. Kopii dej vlastní.
- Vedlejší účinky konstruktoru, například registrace, kterou udělal konstruktor základu.
- Pole, která nejsou uvedena v `set`. Měnitelná zůstávají sdílená se základem, takže seznam nebo mapa v jednom je stejný seznam nebo mapa v druhém.

#### Pořadí a requires

Odvozený předmět, jehož základ je jiný odvozený předmět, nebo který znovupoužívá cizí objekt, se staví až po něm. Závisí-li odvozené předměty na sobě v cyklu, všechny se zalogují a vynechají. Odvozený předmět, jehož `requires` není splněno, se přeskočí, takže základ z jiné mody potřebuje stejné `requires`. Název předmětu, který je už zaregistrován, se přeskočí.

Čtyři věci vynechají celý předmět: chybí základ, základ je blokový předmět, třída základu je final, zapečetěná nebo záznam, nebo třída základu pochází z modulu, který RDPL nevidí. Základ bez komponent, které by se daly zkopírovat, se vynechá také.

Jakmile server nastartuje, každý odvozený předmět se ještě jednou zkontroluje. Ten, který vyšel bez svého názvu, modelu nebo komponent základu, se zaloguje jako chyba.

#### Příklad: předmět z modu, který drží své hodnoty v objektu

Některé mody drží čísla předmětu v jednom objektu, který předmět nese, a ne v komponentách. Odvozený předmět před zápisem zkopíruje ten objekt, takže varianta nepotřebuje žádný kód. Zkopíruj předmět, pole objektu nastav tečkovanou cestou přes `set` a dej kopii vlastní ikonu. Názvy níže jsou příklad: `othermod`, `power_blade` a `stats` zastupují skutečné názvy předmětu a polí z modu.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "stats.power": 12,
    "stats.cooldown": 8.5,
    "stats.repairTag": "#c:ingots/iron",
    "stats.material": "diamond"
  }
}
```

| Položka           | Co mění                                                                              |
| ----------------- | ------------------------------------------------------------------------------------ |
| `stats.power`     | Celočíselné pole objektu                                                             |
| `stats.cooldown`  | Desetinné pole                                                                       |
| `stats.repairTag` | Pole tagu. Text začínající `#` je tag z registru daného pole, zde předmětů           |
| `stats.material`  | Pole, které drží materiál nástroje, zapsaný jako holý název konstanty `ToolMaterial` |

Základní předmět si nechá svá vlastní čísla. Ikonu kopie dej do `assets/mypack/textures/item/power_blade_plus.png` a její model do `assets/mypack/items/power_blade_plus.json`. Kopie nedostane recepty základu, takže jí dej vlastní.

#### Zprávy logu

`{}` znamená název nebo hodnotu, kterou log doplní.

| Zpráva                                                                                                                    | Co to znamená                                                                          |
| ------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` chybí nebo není názvem předmětu                                                 |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `components`, `set` nebo `returns` není objekt                                         |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Klíč z výše uvedeného seznamu je u odvozeného předmětu                                 |
| `An item named {} is already registered, skipping the pack definition`                                                    | Registrační název je už obsazen                                                        |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | Základní předmět neexistuje, přidej `requires` pro jeho modu                           |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | Základ je blokový předmět, odvozený blok udělej z jeho bloku                           |
| `Derived item {} is based on {}, a final or sealed class or a record, so it cannot be copied`                             | Třídu základu nelze rozšířit                                                           |
| `Derived item {} is based on {}, whose module cannot see RDPL, so it cannot be copied`                                    | Třída základu pochází z modulu, který RDPL nedosáhne                                   |
| `Could not make a class for derived item {}`                                                                              | Třídu kopie se nepodařilo definovat, následuje stack trace                             |
| `Derived item {} could not be made, leaving it out`                                                                       | Jiná chyba předmět zastavila, například základ bez komponent, následuje stack trace    |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Cyklus přes základy nebo znovupoužité objekty, každý předmět v cyklu se vynechá        |
| `Derived item {} gives both a name and an item_name component, the component wins`                                        | `name` i `minecraft:item_name` v `components` jsou nastaveny                           |
| `Derived item {} sets component {}, which is not a persistent component, leaving it out`                                  | Id v `components` je neznámé, nebo se komponenta neukládá se stacky                    |
| `Derived item {} sets component {} to {}, which is not valid: {}, leaving it out`                                         | Kodek komponenty hodnotu odmítl, následuje jeho zpráva                                 |
| `Derived item {} did not get the components of {}, it may be missing its name, model or other data`                       | Kontrola po startu serveru našla kopii bez komponent                                   |
| `{} has no field named {}`                                                                                                | Cesta v `set` nejmenuje žádné pole                                                     |
| `{} has no method named {}`                                                                                               | Název v `returns` nebo `calls` neodpovídá žádné metodě                                 |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Přetížená metoda potřebuje `name(type,type)`                                           |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Dva klíče `returns` pojmenovávají tutéž metodu                                         |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | Metoda je odmítnuta: je statická, final, private, package-private, nebo nic nevrací    |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | Konstanta je pro metodu špatného typu                                                  |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Stack nebo položka registru v `returns` pojmenovává něco, co se nikdy nezaregistrovalo |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Vnořený objekt u metody s parametry                                                    |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | Metoda je odmítnuta: je statická, final, private nebo package-private                  |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | Hodnota `calls` není objekt s jedním `script` nebo `scriptFile`                        |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Jedna metoda je pojmenována v obou klíčích a běží jen skript                           |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Dva klíče `calls` pojmenovávají tutéž metodu                                           |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Skript se nezkompiloval nebo vyhodil chybu, logováno jednou pro každou metodu          |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | Hodnotu nelze převést na návratový typ metody, logováno jednou pro každou metodu       |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Není zdrojový objekt, ze kterého by se kopírovalo                                      |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | Metoda na základu vrátila null                                                         |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Volání metody na základu selhalo                                                       |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Zápis do pole selhal, následuje příčina                                                |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Cesta vede přes pole, které je null                                                    |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Cesta končí na statickém poli                                                          |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Vnořený objekt u pole, které je null                                                   |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | Hodnota se nevejde do typu pole, viz tabulka hodnot                                    |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Znovupoužitý objekt na této cestě neexistuje                                           |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Cesta nebo vnořený objekt vede do pole nebo kolekce                                    |
| `Derived item {} changes {}, a record, which cannot be copied, use the components key`                                    | Záznam jako vnořený objekt, použij klíč `components`                                   |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Výčet, nebo objekt `java.`, jako vnořený objekt                                        |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Vnořený objekt má klíč jiný než `set`, `returns` a `addTo`                             |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Vnořený `set` nebo `returns` není objekt                                               |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` nemá třídu a člen                                                              |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Člen nebyl nalezen                                                                     |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Člen není kolekce                                                                      |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Typ prvků kolekce předmět nepřijímá                                                    |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` selhalo, například třída neexistuje                                            |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Text `#` v poli tagu nejmenuje žádný tag, který registr zná                            |
| `Registered {} derived item(s) from packs`                                                                                | Souhrnný řádek s počtem vytvořených předmětů                                           |

### Odvozené bloky

`<namespace>/blocks/*.json`

Odvozený blok je skutečný blok s vlastním registračním názvem, který funguje podle chování jiného bloku. Funguje jako odvozený předmět, jen s `block` místo `item`: soubor dostane kopii třídy a polí základního bloku pod vlastním registračním názvem, s vlastními stavy bloku, a základní blok zůstane nezměněný. Soubor v `blocks/` s klíčem `block` se čte jako odvozený blok.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0 }
}
```

| Klíč          | Povinné | Hodnota                                  | Výchozí | Co dělá                                                                                                                         |
| ------------- | ------- | ---------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | ano     | `<mod>:<block>`                          |         | Blok ke zkopírování. Musí být zaregistrován, když se odvozený blok načítá, takže pro mód, který ho poskytuje, použij `requires` |
| `set`         | ne      | objekt cesty k poli s tečkami a hodnotou | žádný   | Zapisuje pole kopie, zapsané jako `set` u odvozeného předmětu                                                                   |
| `returns`     | ne      | objekt názvu metody a konstanty          | žádný   | Nechá metody kopie vracet konstantu, zapsanou jako `returns` u odvozeného předmětu                                              |
| `calls`       | ne      | objekt názvu metody a skriptu            | žádný   | Spustí skript, když hra zavolá metodu kopie, zapsaný jako `calls` u odvozeného předmětu                                         |
| `name`        | ne      | text                                     | žádný   | Zobrazovaný název bloku                                                                                                         |
| `creativeTab` | ne      | název záložky                            | žádný   | Záložka, ve které se blok objeví                                                                                                |
| `addTo`       | ne      | `<fully.qualified.Class>.<member>`       | žádný   | Přidá nový blok do statické kolekce jiné třídy, zapsané jako `addTo` u odvozeného předmětu                                      |
| `requires`    | ne      | seznam ID modů                           | žádný   | Vynechá blok, když uvedený mód není načten                                                                                      |
| `inherits`    | ne      | soubor rodičovského bloku                | žádný   | Převezme klíče rodiče. `set` potomka nahradí celý `set` rodiče, neslučuje se                                                    |

Názvy polí a metod, vnořené objekty a pravidla pro to, co kopie nedostane, jsou stejná jako u odvozeného předmětu výše. Blok, jehož registrační název je už obsazen, se přeskočí. Blok dostane vlastní předmět pod stejným názvem, zkopírovaný z předmětu základního bloku a zobrazený v `creativeTab`, pojmenovaný podle `name`, pokud je zadáno. Skript `calls` běží za metodou bloku, kterou pojmenuje, a základní chování zůstane, když skript nedá odpověď. Blok se rozbije sám, s tabulkou kořisti základního bloku a jejími podmínkami, pokud základní blok nejmenuje vlastní tabulku kořisti. U odvozeného bloku se řádky logu výše, které říkají `Derived item {}`, čtou jako `Derived block {}`.

Kopie bloku `container` nebo detektoru z balíčku se chová jako jeho základ, ale propojení kontejneru se nepřenáší: zůstávají u základu. Kopie detektoru spouští pod názvem základu. Log varuje u obojího.

| Zpráva                                                                                | Co to znamená                                                                      |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| `Derived block {} names no block to copy, ignoring it`                                | `block` chybí nebo není názvem bloku                                               |
| `Derived block {} is based on {}, which nothing registers, leaving it out`            | Základní blok neexistuje, přidej `requires` pro jeho mód                           |
| `A block named {} is already registered, skipping the pack definition`                | Registrační název bloku je obsazen                                                 |
| `Registered {} derived block(s) from packs`                                           | Souhrnný řádek s počtem vytvořených bloků                                          |
| `An item named {} is already registered, the derived block keeps no item of its own`  | Registrační název bloku je obsazen předmětem, takže blok nemá vlastní předmět      |
| `Derived block {} has no item, because its base {} has no block item, leaving it out` | Základní blok nemá předmět, který by se zkopíroval, takže odvozený blok nemá žádný |
| `Derived block {} could not make its item, leaving it out`                            | Zkopírování předmětu základního bloku selhalo                                      |
| `Derived block {} gives both a name and returns for getName, the returns wins`        | `name` a položka `returns` pro `getName` jsou obě nastaveny, vyhrává `returns`     |

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](02-how-packs-work.md) · [Další →](03-blocks-and-items-2.md)
