[Obsah](../../HOWTO.md#čeština) · [← Předchozí](06-the-world-1.md) · [Další →](07-generating-the-world.md)

## Oblasti jeskyní

*svět*

`<namespace>/caveregions/*.json`

Cesta souboru je jméno oblasti, které pak položka worldgenu uvádí v `caveRegions`. Holé jméno tam převezme namespace samotné položky.

Vymaluje pojmenované oblasti přes podzemí, protějšek herních jeskynních biomů v balíčku. Podzemí je rozděleno na zaoblené buňky, `caveRegionCells` bloků široké a `caveRegionCellsY` vysoké, oba klíče `terrain`, a každá buňka losuje jednu oblast, nebo žádnou, podle váhy. Vše, co oblast dělá, vychází deterministicky ze semene, takže chunky se navzájem shodují, aniž by se kdy zapisovalo přes hranici.

### Soubory regionů

*oblasti jeskyní*

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Klíč                | Hodnota                               | Výchozí                                                                            | Co dělá                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------- | ------------------------------------- | ---------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | celé číslo                            | `1`                                                                                | Podíl buněk, které oblast vyhraje. `0` ji vypne                                                                                                                                                                                                                                                                                                                                       |
| `minHeight`         | celé číslo                            | dno světa                                                                          | Spodek pásma, v němž oblast existuje                                                                                                                                                                                                                                                                                                                                                  |
| `maxHeight`         | celé číslo                            | `48`                                                                               | Vrch toho pásma. Buňka, jejíž střed leží mimo pásmo, oblast nikdy nevybere                                                                                                                                                                                                                                                                                                            |
| `waterLevel`        | celé číslo                            | žádný                                                                              | Připne hladinu spodní vody uvnitř oblasti na tuto výšku, místo tamních aquiferů. Zůstává pod hladinou moře a nejméně dva bloky nad hlubinnou lávou                                                                                                                                                                                                                                    |
| `skyStone`          | blok                                  | žádný                                                                              | Blok nebeské země uvnitř oblasti, místo `skyStone` biomu a světa                                                                                                                                                                                                                                                                                                                      |
| `skyIslands`        | -1.0 až 1.0                           | jako u biomu                                                                       | Jak ochotně se nebeská země uvnitř oblasti shlukuje do ostrovů, přes `skyIslands` biomu a světa                                                                                                                                                                                                                                                                                       |
| `skyThickness`      | 0.0 až 8.0                            | jako u biomu                                                                       | Jak pevné jsou nebeské ostrovy uvnitř oblasti, přes `skyThickness` biomu a světa                                                                                                                                                                                                                                                                                                      |
| `dimensions`        | seznam id dimenzí                     | všechny                                                                            | V kterých dimenzích se oblast objevuje, včetně dimenzí balíčku. Oblast s `biome` ho ukazuje jen tam, kde se biomy umisťují podle klimatu: v Overworldu, v Netheru a v dimenzi balíčku, která dědí biomy Overworldu                                                                                                                                                                    |
| `floorCover`        | blok                                  | žádný                                                                              | Nahradí svrchní blok podlah jeskyní uvnitř oblasti                                                                                                                                                                                                                                                                                                                                    |
| `floorChance`       | 0.0 až 1.0                            | `1.0`                                                                              | Kolik podlahy se pokryje                                                                                                                                                                                                                                                                                                                                                              |
| `ceilingCover`      | blok                                  | žádný                                                                              | Nahradí bloky stropů jeskyní uvnitř oblasti                                                                                                                                                                                                                                                                                                                                           |
| `ceilingChance`     | 0.0 až 1.0                            | `1.0`                                                                              | Kolik stropu                                                                                                                                                                                                                                                                                                                                                                          |
| `coverReplace`      | seznam bloků                          | herní základní kámen, rudy, dlážděný kámen, pískovec, terakota, enderit a obsidián | Co mohou pokryvy nahradit. Uvedený blok odpovídá jen sám sobě: `minecraft:stone` nepokryje i andezit, břidlici nebo tuf, takže uveď každý kámen, kterým podlaha může být                                                                                                                                                                                                              |
| `spawns`            | seznam                                | žádný                                                                              | Moby, které se spawnují uvnitř oblasti, stejné položky, jaké přijímá `spawns` biomu: `entity`, `type` (monster, creature, ambient nebo water), `weight` (`8`), `min` (`1`) a `max` (`4`) pro velikost skupiny. Místo, odkud je vidět nebe, se nechává biomu, stejně jako pokryvy                                                                                                      |
| `keepDefaultSpawns` | boolean                               | `false`                                                                            | `true`: ponechat vlastní seznam spawnů biomu vedle seznamu oblasti. `false`: seznam oblasti uvnitř oblasti zcela nahradí ten biomový                                                                                                                                                                                                                                                  |
| `structures`        | seznam                                | žádný                                                                              | Struktura umístěná jednou na buňku oblasti, v srdci buňky, přichycená k podlaze jeskyně, tak jako hra dává jeskynnímu biomu jeho orientační bod. Položky jsou šablony `namespace:name`, nebo `{ "structure": "...", "weight": 3 }` pro volbu mezi několika                                                                                                                            |
| `structureChance`   | 0.0 až 1.0                            | `1.0`                                                                              | Šance, že každá buňka oblasti svou strukturu skutečně dostane                                                                                                                                                                                                                                                                                                                         |
| `structureLoot`     | `namespace:path`                      | žádný                                                                              | Tabulka kořisti, ze které se každá truhla uvnitř umístěné struktury naplní při prvním otevření                                                                                                                                                                                                                                                                                        |
| `respawn`           | objekt                                | žádný                                                                              | Vrátí postavenou strukturu zpět poté, co ji hráči vyčistí. [Obnova struktur](07-generating-the-world.md#obnova-struktur)                                                                                                                                                                                                                                                              |
| `biome`             | název biomu                           | žádný                                                                              | Biom, který oblast hlásí uvnitř svého objemu, zapsaný jako 3D biom. Dává oblasti vlastní barvy listí, trávy a vody, hudbu a okolní zvuky a umožňuje, aby ho četlo vanilla vážení spawnů. Povrch nad tím zůstává nedotčen, protože se zapisují jen buňky, které oblast zabírá. Pokud chybí, oblast si ponechá biom, který ji obklopuje, a přesto klade své pokryvy, struktury a spawny |
| `requires`          | seznam id módů nebo namespaců balíčků | žádný                                                                              | Oblast se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                     |
| `ambientSound`      | název zvuku                           | žádný                                                                              | Zvuk přehrávaný tu a tam hráči stojícímu uvnitř oblasti, tak jako herní biomy přidávají vlastní jeskynní zvuky. Server ho posílá jen tomuto hráči                                                                                                                                                                                                                                     |
| `soundChance`       | 0.0 až 1.0                            | `0.0111`                                                                           | Šance v každém ticku, že se `ambientSound` přehraje                                                                                                                                                                                                                                                                                                                                   |
| `particle`          | název částice                         | žádný                                                                              | Částice zobrazená kolem hráče uvnitř oblasti, jedna z herních částic, které nepřijímají vlastní nastavení, například `minecraft:dripping_water`, `minecraft:happy_villager` nebo `minecraft:underwater`. Název z 1.12.2 jako `dripWater` se převede spolu s balíčkem. Ukazuje ji jen vzduch uvnitř oblasti                                                                            |
| `particleChance`    | 0.0 až 1.0                            | `0.00625`                                                                          | Hustota částic moderních biomů: asi 667 míst do 16 bloků za tick, počítaných v každém kroku po 10 ticích, a tento podíl z nich ukáže částici. Počet je omezen na 200 míst na 10 ticků, takže hodnoty nad zhruba 0,03 nic nemění                                                                                                                                                       |

### Buňky

*oblasti jeskyní*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Nastavení               | Typ               | Výchozí | Co dělá                                                                                                                                                             |
| ----------------------- | ----------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | celé číslo, bloky | `128`   | Jak široká je buňka oblasti                                                                                                                                         |
| `caveRegionCellsY`      | celé číslo, bloky | `64`    | Jak vysoká je buňka oblasti                                                                                                                                         |
| `caveRegionPlainWeight` | celé číslo        | `4`     | Váha obyčejného podzemí bez oblasti v losu každé buňky. Vyšší hodnota nechá víc podzemí bez jakékoli oblasti: u jedné oblasti s váhou 1 ji dostane asi pětina buněk |

Kolik podzemí zůstane obyčejného, určuje klíč `terrain` `caveRegionPlainWeight`, ve výchozím stavu `4`: u jediné oblasti s váhou 1 ji dostane asi pětina buněk. Pokryvy se uplatňují pod střechou, takže oblast sahající nad zem se na povrchu nikdy neukáže. Pokryvy fungují v každé jeskyni, ať ji vyhloubil jakýkoli generátor.

### Prvky v oblasti

*oblasti jeskyní*

Prvky se napojují přes dva klíče na běžných [položkách worldgenu](07-generating-the-world.md#položky-worldgenu). `caveRegions` uvádí oblasti, ve kterých se položka smí generovat, kontrolováno na umístěné pozici, takže houby, krystaly nebo cokoli jiného se objeví jen uvnitř své oblasti. `snap` nejprve přesune každý pokus svisle k nejbližšímu povrchu jeskyně: `floor` pro věci, které stojí, `ceiling` pro věci, které visí. Oblast podobná krápníkové nepotřebuje žádné nové tvary:

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

`replace` s hodnotou `minecraft:air` je důležité: to, přes co umístěný tvar zapisuje, se kontroluje proti `replace`, jehož výchozí hodnotou je kámen, takže cokoli stavěné do otevřeného prostoru jeskyně musí mít v seznamu vzduch. Stejná položka s `"snap": "floor"` a bez `hanging` vypěstuje odpovídající stalagmity. Filtr oblastí funguje s každým umístěným tvarem; `belt` a `field` umisťují podle vlastních pravidel a ignorují ho.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](06-the-world-1.md) · [Další →](07-generating-the-world.md)
