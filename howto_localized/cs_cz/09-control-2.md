[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-1.md) · [Další →](10-other-mods.md)

## Co dělá která skupina

*ovládání*

### Rudy

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Nastavení                        | Typ                   | Výchozí         | Co dělá                                                                                                                                                                                                                                                                           |
| -------------------------------- | --------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | boolean               | `false`         | `true`: zastaví generování rud všemi módy i Minecraftem, kromě módů uvedených v `oreWhitelist`. Zasáhnout lze jen generování, které prochází událostí generování rud Forge, což je Minecraft a většina modů, ale ne všechny. `false`: rudy se generují obvykle a nic se neblokuje |
| `oreWhitelist`                   | seznam id módů        | `["minecraft"]` | Módy, které smějí generovat rudy, i když je `blockOres` `true`                                                                                                                                                                                                                    |
| `oreTypes`                       | seznam typů rud       | žádný           | Na které typy rud se blokování vztahuje, zapsané jako názvy z Forge, `COAL`, `IRON`. Prázdný seznam znamená všechny typy                                                                                                                                                          |
| `oreTypesAreBlacklist`           | boolean               | `true`          | `true`: typy v `oreTypes` jsou blokované. `false`: generují se jen tyto typy                                                                                                                                                                                                      |
| `blockOreDimensions`             | seznam celých čísel   | žádný           | Dimenze, na které se blokování rud vztahuje; prázdný seznam znamená všechny. Dimenze mimo rozsah zůstane zcela nedotčená, takže rudy jiného módu se tam generují, zatímco Overworld zůstává blokovaný                                                                             |
| `blockOreDimensionsAreBlacklist` | boolean               | `false`         | `true`: uvedené dimenze zůstanou nedotčené. `false`: jen uvedené dimenze jsou dotčené                                                                                                                                                                                             |
| `prospectItems`                  | seznam `item=entries` | žádný           | Předměty, které při rozbití bloku plížícím se hráčem s takovým předmětem v ruce vyhledávají záznamy generování tvaru `vein`. Tvar zápisu je v odstavci níže                                                                                                                       |
| `prospectItemsAreBlacklist`      | boolean               | `false`         | `true`: seznam každého předmětu obsahuje záznamy, které nečte. `false`: seznam každého předmětu obsahuje záznamy, které čte                                                                                                                                                       |
| `prospectWear`                   | celé číslo            | `2`             | Kolikanásobek běžného opotřebení stojí nástroj rozbití při vyhledávání. `2`, dvojnásobek, je nejnižší povolená hodnota a předmět bez výdrže neplatí nic                                                                                                                           |
| `prospectSlow`                   | celé číslo            | `2`             | Kolikrát déle trvá plížícímu se hráči s označeným předmětem rozbít blok. `1` je normální rychlost                                                                                                                                                                                 |
| `prospectDrops`                  | boolean               | `false`         | `true`: z bloku rozbitého v režimu průzkumu stále padají předměty a zkušenosti. `false`: vzorek přijde nazmar                                                                                                                                                                     |

**Čtení.** Záznam `prospectItems` se zapisuje `item=entry|entry[,radius in chunks]`, nebo `item=*[,radius]` pro každý záznam žíly, výchozí poloměr je 8. Plížícímu se hráči, který rozbije blok s takovým předmětem v ruce, se pro každý záznam, který předmět čte, oznámí `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` — jedna z osmi světových stran od rozbitého bloku k nejbližší žíle určené seedem, nikdy ne pozice; `at this location`, když blok už leží v dosahu žíly, a `No sign of anything here`, když seed v poloměru nic neurčuje. Rudu pojmenuje `prospectAs` záznamu, jinak název jejího souboru. Čtení přehrává stejné hody, jaké dělá generování, takže platí i pro dosud nevytvořenou krajinu, a označený předmět v popisku říká, co vyhledává.

### Biomy

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Nastavení                          | Typ                 | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------- | ------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | boolean             | `false`        | `true`: zastaví generování každého biomu kromě biomů módů v `biomeWhitelist`. Blokované biomy se nahradí na hotové mapě biomů, což je jediný způsob, jak se dostat k oceánům, houbovým ostrovům, variantám mesy, džungli, kopcům a pobřeží. Zablokuj všechny a Overworld se sám stane prázdným světem. `false`: biomy se generují jako obvykle |
| `biomeWhitelist`                   | seznam id módů      | `minecraft`    | Módy, jejichž biomy se při `blockBiomes` nastaveném na `true` stále generují. Biom balíčku používá namespace balíčku                                                                                                                                                                                                                           |
| `biomeNames`                       | seznam názvů biomů  | žádný          | Biomy, na které se to vztahuje podle názvu, ať patří komukoli a ať whitelist říká cokoli. Zobrazovaný název, jako `Birch Forest`, úplný registrační název, holá cesta jako `mesa`, nebo typ slovníku biomů `#`, v jakékoli velikosti písmen                                                                                                    |
| `biomeNamesAreBlacklist`           | boolean             | `true`         | `true`: jména v `biomeNames` jsou blokována. `false`: generují se jen tato jména                                                                                                                                                                                                                                                               |
| `blockBiomeDimensions`             | seznam celých čísel | `0`, Overworld | Dimenze, na které se blokování biomů vztahuje. Prázdný seznam znamená všechny                                                                                                                                                                                                                                                                  |
| `blockBiomeDimensionsAreBlacklist` | boolean             | `false`        | `true`: blokování uvedené dimenze přeskočí. `false`: vztahuje se jen na ně                                                                                                                                                                                                                                                                     |

`blockBiomes` a `biomeWhitelist` pracují podle módu a `biomeNames` s `biomeNamesAreBlacklist` podle názvu. Blokované biomy se nahradí na hotové mapě biomů, což je jediný způsob, jak se dostat k oceánům, houbovým ostrovům, variantám mesy, džungli, kopcům a pobřeží, protože ty se vybírají mimo seznamy, které mód může upravovat. Zablokuj každý biom a Overworld se sám stane prázdným světem. `blockBiomeDimensions` omezuje vše na určité dimenze, přičemž prázdný seznam znamená všechny, a `blockBiomeDimensionsAreBlacklist` z tohoto seznamu udělá vyloučení.

`biomeNames`, `biomeWhitelist` a `flatBedrockBiomes` přijímají vedle prostých názvů i položky se vzorem a složené položky. Tohle zablokuje mesu, každý biom, jehož název končí na `ocean`, a každý biom s `ocean` v názvu, který je buď studený, nebo hluboký oceán:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Položka                  | Odpovídá                                                                                                                                           |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | Biomy, jejichž celý registrový název, například `minecraft:deep_ocean`, odpovídá celému vzoru. V `biomeWhitelist` položka testuje biom, ne id módu |
| `{"and": [<položky>]}`   | Biomy, kterým odpovídá každá položka uvnitř                                                                                                        |
| `{"or": [<položky>]}`    | Biomy, kterým odpovídá aspoň jedna položka uvnitř                                                                                                  |

Položka uvnitř `and` nebo `or` je prostý název ve shora uvedených tvarech, nebo jiný objekt. Vzor, který není platný regulární výraz, se zaloguje se souborem, seznamem a vzorem a jeho položka se ignoruje. Vzor, který neodpovídá žádnému zaregistrovanému biomu, se zaloguje také. Celou tabulku najdeš na referenční stránce.

#### Prvky a jezera podle bioma

*co dělá každá skupina*

**Položka bioma může vyřadit prvky světa a přidat jezero.** Objekt `biomes` uvnitř `settings` přijímá položku pro každý biom, pojmenovanou jeho id, holou cestou jako `plains`, přátelským názvem, nebo typem bioma `#`, jako `#SANDY`. `remove_features` jmenuje prvky, které se v těchto biomech přestanou generovat. `lakes` přidá jezero zvoleného bloku v biomech položky.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Klíč              | Typ        | Výchozí | Co dělá                                                                                                                                                                                |
| ----------------- | ---------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | seznam id  | žádný   | Prvky, jejichž generování se v biomech položky zruší. Id, které není v tabulce níže, se zaloguje jednou se známými id a ignoruje                                                       |
| `lakes`           | objekt     | žádný   | Přidá jezero z `block` v biomech položky, umístěné vanilla generátorem jezer, když se dokončí populace chunku. Chunk s vesnicí žádné nedostane, jako u vanilla vodních jezer           |
| `lakes.block`     | id bloku   | žádný   | Blok, kterým se jezero naplní: `minecraft:water`, `minecraft:lava` nebo jiný blok. Povinné                                                                                             |
| `lakes.chance`    | celé číslo | `4`     | Jeden chunk z tolika dostane jezero, jako vanilla `waterLakeChance`. `1` znamená každý chunk. Každé jezero je jeden pokus na náhodném místě a pokus, který nenajde místo, nic nepoloží |

| Id prvku                      | Co přestane generovat        |
| ----------------------------- | ---------------------------- |
| `minecraft:tree`              | Stromy                       |
| `minecraft:flower`            | Květiny                      |
| `minecraft:grass`             | Vysoká tráva a kapradí       |
| `minecraft:dead_bush`         | Suché keře                   |
| `minecraft:mushroom`          | Houby                        |
| `minecraft:big_mushroom`      | Obří houby                   |
| `minecraft:reed`              | Cukrová třtina               |
| `minecraft:cactus`            | Kaktusy                      |
| `minecraft:sand`              | Písčité skvrny               |
| `minecraft:gravel`            | Štěrkové skvrny              |
| `minecraft:clay`              | Jílové skvrny                |
| `minecraft:lily_pad`          | Lekníny                      |
| `minecraft:pumpkin`           | Dýňová pole                  |
| `minecraft:desert_well`       | Pouštní studny               |
| `minecraft:ice_spike`         | Ledové rampouchy             |
| `minecraft:fossil`            | Fosílie                      |
| `minecraft:forest_rock`       | Mechové balvany              |
| `minecraft:lake_water`        | Vodní jezera                 |
| `minecraft:lake_lava`         | Lávová jezera                |
| `minecraft:dungeon`           | Dungeony                     |
| `minecraft:animals`           | Zvířata spawnovaná s chunkem |
| `minecraft:freeze`            | Povrchový led a vrstvy sněhu |
| `minecraft:nether_fire`       | Oheň v Netheru               |
| `minecraft:nether_glowstone`  | Shluky glowstonu v Netheru   |
| `minecraft:nether_lava`       | Láva v Netheru               |
| `minecraft:nether_lava_small` | Malé lávové kapsy v Netheru  |
| `minecraft:nether_magma`      | Magma v Netheru              |

Prvek se posuzuje podle bioma v jednom bodě populovaného chunku, takže chunk na hranici biomů se řídí celý jediným biomem. `minecraft:lake_water` a `minecraft:lake_lava` zastaví jezera, která svět generuje sám, a ponechají ta, která přidá `lakes`.

### Generátory

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Nastavení                              | Typ                                  | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                             |
| -------------------------------------- | ------------------------------------ | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                              | `false`        | `true`: zastaví generování jinými módy jejich vlastními generátory světa, kterými módy přidávají to, co události Forge nikdy nevidí: slizové ostrovy, jeskynní krystaly a podobně. Vlastní generování balíčků tohoto módu se nikdy neblokuje. `false`: generátory světa ostatních módů běží obvykle |
| `generatorWhitelist`                   | seznam id módů                       | `minecraft`    | Módy, které smějí své generátory dál spouštět                                                                                                                                                                                                                                                       |
| `blockedGenerators`                    | seznam id módů nebo částí názvů tříd | žádný          | Jednotlivé generátory zablokované bez výjimky, ať whitelist říká cokoli                                                                                                                                                                                                                             |
| `blockGeneratorDimensions`             | seznam celých čísel                  | `0`, Overworld | Dimenze, na které se to vztahuje. Prázdný seznam znamená všechny                                                                                                                                                                                                                                    |
| `blockGeneratorDimensionsAreBlacklist` | boolean                              | `false`        | `true`: blokování uvedené dimenze přeskočí. `false`: vztahuje se jen na ně                                                                                                                                                                                                                          |
| `generatorTypes`                       | seznam typů                          | žádný          | Blokuje podle toho, co generátor vytváří, místo podle toho, komu patří: `ores`, `structures`, `flora`, `lakes`, `terrain`, nebo `unknown` pro ty, které nic nezařadilo                                                                                                                              |
| `generatorTypesAreBlacklist`           | boolean                              | `true`         | `true`: typy v `generatorTypes` jsou blokované. `false`: generují se jen tyto typy                                                                                                                                                                                                                  |
| `generatorTypeMap`                     | seznam `pattern=type`                | žádný          | Typy pro generátory, které název třídy nepopisuje; vzor je id módu nebo část názvu třídy generátoru. Namapované záznamy se kontrolují před vestavěnými slovy, takže opraví i generátor, který vestavěná slova zařadí špatně                                                                         |
| `logBlockedGenerators`                 | boolean                              | `true`         | `true`: zapíše do logu každý generátor s typem, který dostal, když je poprvé zablokován. `/rdplserver generators` ukazuje průběžné součty podle módu a typu. `false`: pro něj se do logu nezapisuje žádný řádek                                                                                     |

`blockWorldGenerators` zastaví generování jinými módy jejich vlastními generátory světa, kterými módy přidávají to, co události Forge nikdy nevidí: slizové ostrovy, jeskynní krystaly a podobně. `generatorWhitelist` ponechá pojmenované módy, `blockedGenerators` pojmenuje jednotlivé generátory a vlastní generování balíčků tohoto módu se nikdy neblokuje. `blockGeneratorDimensions` to omezuje na určité dimenze a `blockGeneratorDimensionsAreBlacklist` seznam obrací.

`generatorTypes` blokuje podle toho, co generátor vytváří, místo podle toho, který mód ho vlastní: `ores`, `structures`, `flora`, `lakes`, `terrain`, nebo `unknown` pro ty, které nic nezařadilo. `generatorTypesAreBlacklist` určuje směr: zapnuto, uvedené typy se blokují; vypnuto, generují se jen uvedené typy. Typ blokuje, ať whitelist říká cokoli, stejně jako `oreTypes`, takže můžeš zastavit přidávání rud všemi módy a přitom nechat jejich kobky a stromy na pokoji.

Typ se určuje z názvu třídy generátoru porovnáním s vestavěným seznamem slov pro každý typ. Většinu módů tak přečte správně, `NetherOreGenerator` jsou rudy, `SlimeIslandGenerator` jsou struktury, ale generátor, jehož název nic konkrétního neříká, například `SimpleGenHandler` z ProjectRed nebo `DEWorldGenHandler` z Draconic Evolution, skončí jako `unknown`. `generatorTypeMap` je opraví ručně, jeden `pattern=type` na řádek, kde vzor je id módu nebo část názvu třídy generátoru:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Namapované záznamy se kontrolují před vestavěnými slovy, takže opraví i generátor, který vestavěná slova zařadí špatně. Nastav `logBlockedGenerators` na `true` a každý generátor se zapíše do logu s typem, který dostal, při svém prvním zablokování, a `/rdplserver generators` ukazuje průběžné součty podle módu a typu.

### Náhrady

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Nastavení                                | Typ                  | Výchozí | Co dělá                                                                                                                                                                                                          |
| ---------------------------------------- | -------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | seznam `block=block` | žádný   | Bloky vyměněné v již existujících chuncích, s volitelnou metadatovou hodnotou na kterékoli straně. Každý chunk se zpracuje jednou při načtení a označí se ve vlastních datech, takže se nikdy nezpracuje dvakrát |
| `blockReplacementDimensions`             | seznam celých čísel  | žádný   | Dimenze, na které se to vztahuje. Prázdný seznam znamená všechny                                                                                                                                                 |
| `blockReplacementDimensionsAreBlacklist` | boolean              | `false` | `true`: nahrazování uvedené dimenze přeskočí. `false`: vztahuje se jen na ně                                                                                                                                     |
| `blockReplacementMinHeight`              | celé číslo           | `0`     | Nejnižší y, na které se dívá                                                                                                                                                                                     |
| `blockReplacementMaxHeight`              | celé číslo           | `255`   | Nejvyšší y, na které se dívá                                                                                                                                                                                     |
| `blockReplacementKey`                    | řetězec              | `0000`  | Změň ho a každý chunk projde výměnou znovu                                                                                                                                                                       |

`blockReplacements` vyměňuje bloky v již existujících chuncích, jeden `block=block` na řádek, s volitelnou metadatovou hodnotou na kterékoli straně:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Každý chunk se zpracuje jednou, při načtení z disku, a označí se ve vlastních datech chunku, takže se nikdy nezpracuje dvakrát. Chunk generovaný poprvé se vyčistí až při příštím načtení, a ne hned, protože do něj při generování ještě zapisují sousední chunky. Chunk na okraji prozkoumaného území se vyčistí, ale neoznačí, takže se vyčistí znovu, jakmile vznikne okolní terén. `blockReplacementDimensions` a `blockReplacementDimensionsAreBlacklist` volí, kde, `blockReplacementMinHeight` a `blockReplacementMaxHeight` volí pásmo světa, na které se dívat, a `blockReplacementKey` je řetězec, který změníš, aby každý chunk prošel výměnou znovu. Běží, ať je `retrogen` `true`, nebo ne, protože svět, který je třeba vyčistit, je obvykle takový, do kterého nechceš přidávat nové žíly. Vyměňuje jen bloky: to, co mód vygeneroval jako strukturu, takto vzít zpět nelze, protože terén, který nahradil, nebyl nikdy zaznamenán.

### Vesnice

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Nastavení                   | Typ                           | Výchozí | Co dělá                                                                                                                                                                                                                                                                           |
| --------------------------- | ----------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | seznam `original=replacement` | žádný   | Bloky, ze kterých se staví části vesnic, použité poté, co se k věci vyjádřily všechny ostatní módy. Dvojice může nést šanci a podmínku a pak je to pravidlo; pole jsou v tabulce níže                                                                                             |
| `villagePieces`             | seznam názvů částí            | žádný   | Vanilla části vesnic pojmenované po jedné na řádek: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Pozemek balíčku se pojmenuje podle vlastní šablony, stejně jako části přidané jinými módy                                      |
| `villagePiecesAreBlacklist` | boolean                       | `true`  | `true`: uvedené části jsou blokované. `false`: generují se jen tyto části a whitelist vždy odebírá jen vlastní části vanilly                                                                                                                                                      |
| `villagePlotsLeast`         | celé číslo                    | `0`     | Nejméně postavených pozemků, s nimiž se vesnice spokojí, počítají se domy, políčka a pozemky balíčků, ale nikdy cesty, pochodně nebo studna. Vesnice, která se rozloží menší, se několikrát znovu vypěstuje a vyhraje největší rozložení. `0` ponechá vanillu                     |
| `villagePlotsBackRow`       | boolean                       | `true`  | `true`: až vesnice vyroste, druhý průchod usadí pozemek přímo za každý pozemek, který čelí ulici, otočený k ní, se stejným losem a stejným testem místa, takže vnitřek bloku domů mezi dvěma ulicemi je zastavěn, ne holý. `false`: vnitřek bloku mezi dvěma ulicemi zůstane holý |
| `villagePlotsMost`          | celé číslo                    | `0`     | Nejvíce, kolik jich smí mít; při maximu přestane růst úplně, žádné další budovy a žádné další cesty. `0` ponechá vanillu                                                                                                                                                          |
| `villageTieStreets`         | boolean                       | `true`  | `true`: čtvrť, která nemůže napojit své ulice na stávající vesnici, dostane přímou spojovací ulici vedenou k nejbližší ulici, se kterou lícuje. `false`: taková čtvrť se zase stáhne                                                                                              |
| `villageCitySpacing`        | celé číslo, 0 až 256          | `0`     | `1` při `terrainAdaptation` nastaveném na `true` udělá z každé čtvrti světa město, souvislé velkoměsto. Na 1.12.2 mění něco jen `1`: `0` i každé jiné číslo ponechají vesnice nasazené podle `structureSpacing`                                                                   |
| `villageBlockSizes`         | seznam `size=weight`          | žádný   | Jak hluboké jsou bloky mezi rovnoběžnými ulicemi města, hodí se jednou na čtvrť z pozice jejího náměstí. Prázdný seznam nastaví každý blok na největší pozemek, který balíček dodává                                                                                              |
| `villageLayout`             | řetězec                       | prázdný | Pojmenuje [mapu rozložení města](07-generating-the-world.md#mapy-rozložení-měst), nebo vážený seznam takových map, které vesnici rozloží podle nakresleného plánu ulic, místo aby ji nechaly růst                                                                                 |

Vesnice používají stejné seznamy `structure=value` jako každá jiná struktura pod názvem `villages`, takže se jich týkají `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` i `structureBiomesAreBlacklist`. Seznam `structureBiomes`, který není blacklist, také přidá každý pojmenovaný biom, který seznam samotné struktury nikdy neobsahoval, takže vesnice lze poslat do hor; pojmenuj je k tomu registračním názvem, protože přidávat lze jen registrační názvy. Jejich rozestup má dolní mez 9, protože vanilla od něj odečítá 8. `villagePieces` patří do téže skupiny, takže jeden přepínač pokrývá vše o tom, kam vesnice patří a z čeho jsou postavené, zatímco skupina `villages` pokrývá jen pozemky, které přidá balíček.

`villageBlocks` nahrazuje bloky, ze kterých je vesnice postavena, jako dvojice `original=replacement`: `minecraft:cobblestone=mypack:ruby_brick`. Použije se poté, co se k věci vyjádřily všechny ostatní módy, takže balíček vždy vyhrává, i proti módům, které mění materiály vesnic podle biomu. Obě strany přijímají prostý název bloku nebo název se stavy. Cesty se pojmenovávají zvlášť pomocí `villagePathBlock` a jeho sourozenců.

Dvojice za sebou může nést šanci a podmínku, zapsané jako pole oddělená čárkami, a pak je to pravidlo, ne prostá výměna. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` zvětrá pětinu dlažebního kamene, který vesnice položí; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` změní podlahu jen tam, kde dům stojí na písku. Pole za dvojicí mohou jít v libovolném pořadí a záznam, který pojmenuje pole, jež nelze přečíst, se odmítne celý, místo aby se použil jen napůl.

| Pole     | Hodnota              | Výchozí | Co dělá                                             |
| -------- | -------------------- | ------- | --------------------------------------------------- |
| šance    | celé číslo, 1 až 100 | `100`   | Jak často pravidlo zabere, ze sta                   |
| `at=`    | název bloku          | žádný   | Jen tam, kde na stavěném místě již tento blok stojí |
| `under=` | název bloku          | žádný   | Jen tam, kde tento blok leží přímo pod daným místem |

Prostá dvojice se vyřizuje v místě, kde se část ptá hry, z čeho má stavět, takže mění všechny stěny z daného bloku najednou. Pravidlo se posuzuje v místě, kde je blok skutečně položen, jedno místo po druhém, a právě to dává šanci a podmínce smysl; vidí blok tak, jak se chystá být položen, poté co se vyjádřila každá prostá dvojice. Na která místa šance padne, se počítá ze seedu světa a z místa samotného, takže stejný svět vždy zvětrá stejné bloky, kolikrát se generuje.

Cesty se pravidly nikdy neřídí, takže stupně sklonu, mosty a návrhy křižovatek stále čtou cestu, kterou položily. Pozemek ze šablony pokládá vlastní soubor `.nbt`, místo aby stavěl způsobem hry, takže pravidla dovnitř nedosáhnou; jeho bloky jsou bloky souboru. Prosté dvojice i pravidla fungují, ať je `terrainAdaptation` zapnutý, nebo ne.

`villagePieces` pojmenovává vanilla části vesnic, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` a `field2`, a `villagePiecesAreBlacklist` určuje směr, takže můžeš zahodit vanilla pšeničná pole a nechat domy, nebo uvést jediné části, které chceš. Pozemek balíčku se pojmenovává podle vlastní šablony: buď plným názvem, `mypack:big_house`, nebo jen `big_house`, nebo vlastním názvem pozemku, jak ti vyhovuje. Balíček tak může dodat deset pozemků a šablona světa může jeden z nich zahodit, aniž by se dotkla ostatních devíti. Stejně tak části, které přidávají jiné módy, mezi nimi domy z Tektopia nebo pozemky z Recurrent Complex: whitelist vždy odebírá jen vlastní části vanilly, takže výčet vanilla částí, které chceš, tiše nesmaže cizí. Chceš-li zahodit módovanou část, použij blacklist a pojmenuj ji, `tekhouse2` a podobně.

`villagePlotsLeast` a `villagePlotsMost` ohraničují, kolika pozemky je vesnice postavena, počítají se domy, políčka a pozemky balíčků, nikdy cesty, pochodně nebo studna. Vesnice, která se rozloží pod minimum, se znovu vypěstuje ve větší velikosti, několik pokusů, a vyhraje největší rozložení, takže stísněný terén může stále zůstat pod zadáním. U maxima vesnice přestane růst úplně: žádné další budovy a žádné další cesty. `0` na kterémkoli konci tam ponechá chování vanilly.

`villageTieStreets`, `true`, pokud není nastaveno jinak, položí spojovací ulici pro čtvrť, která nedokáže své ulice napojit na stávající vesnici: rovnou ulici plné šířky od jednoho z konců ulic čtvrti k nejbližší stávající ulici, s níž je v jedné linii, pokud je tato linie delší, než je cesta široká, nejvýše 112 řad dlouhá, prostá všech částí, ne vedle rovnoběžné ulice, ne skrz tunel a dost rovná na chůzi. Bez ní se taková čtvrť zase odstraní, což drží město na rozbité zemi u jeho náměstí a čtyř ulic; s ní se čtvrť připojí a roste dál. Město na rovině ji potřebuje jen zřídka a je ve výchozím stavu zapnutá, aby balíček, který žádá velké město, ho dostal; vypni ji, chceš-li město na rozbité zemi udržet malé.

`villageBlockSizes` nastavuje, jak hluboké jsou bloky mezi rovnoběžnými ulicemi města, jako vážené záznamy `size=weight`: `32=3` a `64=1` položí tři čtvrti ze čtyř s bloky hlubokými 32 a zbytek s 64. Každá čtvrť si velikost hodí jednou z pozice svého náměstí, takže stejný svět vždy dostane stejnou směs. Její ulice vedou postranní ulice podél své délky na každé dva bloky plus šířku cesty, takže čtvrť 16 je jemná mřížka a čtvrť 64 hrubá, a dvě rovnoběžné ulice mezi sebou drží tolik bloků plus bloky sousední čtvrti, takže čtvrť 32 vedle čtvrti 64 nechává mezi nimi 96. Podél ulic čtvrti se staví jen pozemky, které se do hloubky vejdou, a mezi těmi, které se vejdou, je šance pozemku jeho váha krát jeho šířka, takže hluboké bloky upřednostňují budovy, které je vyplní, a pozemek širší než 64 nikdy nestojí v čele bloku hlubokého 32. Délka ulic a rozestup náměstí se dál řídí největším pozemkem, který balíček dodává, a právě to umožňuje každé čtvrti dosáhnout město. Prázdný seznam nastaví každý blok na tento největší pozemek a ulice větví jen na jejich koncích, jako dřív.

`villageLayout` pojmenovává [mapu rozložení města](07-generating-the-world.md#mapy-rozložení-měst), která vesnici rozloží podle nakresleného plánu ulic, místo aby ji nechala růst; prázdné nechá vesnici růst jako obvykle. Vážený seznam, například `mypack:downtown=3,mypack:harbor`, vybere jednu mapu pro každou vesnici, přičemž záznam bez váhy má váhu 1. Vybírá se podle pozice vesnice a semene světa, takže stejný svět dostane tutéž mapu na stejném místě.

#### Cesty vesnic

*vesnice*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Vše níže funguje jen při `terrainAdaptation` nastaveném na `true`. Každé z nich je ve výchozím stavu prázdné nebo nulové, což ponechává cesty vanilly přesně takové, jaké byly.

**Míchání bloků.** Některá nastavení bloků berou místo jednoho bloku směs: bloky oddělené čárkami, každý následovaný mezerou a váhou, jako v `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Blok bez váhy se počítá jednou. Každý položený blok hází směs ze seedu světa a svého místa, takže stejný svět vždy staví stejný vzor. Nastavení, která berou směs, jsou `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` a `villageSewerMossBlock`. Každé jiné nastavení bloku používá všude první blok směsi.

| Nastavení                    | Typ                   | Výchozí             | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------- | --------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | blok                  | prázdný             | Povrch cesty. Prázdný ponechá blok, který by použil biom, pískovec na písku, vypálený jíl v mese, cestičku z trávy na zemině                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathVergeBlock`      | blok                  | prázdný             | Blok, jímž se vyplní země vedle cesty a pod pozemkem tam, kde musí vesnice vytvořit půdu. Prázdný se řídí terénem a položí vlastní výplň biomu s trávou navrchu tam, kde by byla hlína                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathVergeWaterBlock` | blok                  | `minecraft:planks`  | Čím se ta výplň stane tam, kde stojí nad vodou, takže krajnice vynesená na jezero není sloupem hlíny. Upraví i kamenný práh, který zůstal nad vodou                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterBlock`     | blok                  | prázdný             | Středová čára uprostřed cesty. Prázdný nekreslí žádnou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterDash`      | číslo                 | `0`                 | Čárkuje tuto čáru: N bloků čáry, pak jeden cesty. Ukotveno k souřadnicím světa, takže čárky jednoho kusu cesty pokračují do dalšího. `0` ji nechá souvislou                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLineBlock`       | blok                  | prázdný             | Okrajové čáry mezi cestou a chodníkem. Prázdný nekreslí žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathSidewalkBlock`   | blok                  | prázdný             | Chodníky, položené v rovině s cestou vně okrajových čar. Prázdný nepokládá žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathSidewalkWidth`   | číslo                 | `2`                 | Jak široký je každý chodník, jakmile je nastaven `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathExtraWidth`      | číslo                 | `0`                 | Bloky cesty navíc na každé straně nad 3 z vanilly. Rozšiřuje samotné kusy cesty, takže domy stojí dál od široké ulice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathMinimumWidth`    | číslo                 | `0`                 | Nejužší cesta, která stojí za položení. Úsek, do něhož se nevejde jeho plná úprava, klesne na holou uličku široké 3; pod touto šířkou se nepoloží vůbec a vesnice se rozloží kolem něj. `0` nikdy neodmítne                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathAlleyBlock`      | blok                  | prázdný             | Povrch uličky, cesty příliš úzké, než aby nesla čáry a chodníky. Ulička vede mezi chodníky ulic, které potkává, a nenese žádné vlastní, a tam, kde potkává ulici, se nemaluje žádný přechod. Prázdný položí uličky z bloku cesty                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathAlleyChance`     | číslo                 | `0`                 | Procentuální šance, že se cesta položí jako ulička, místo aby se rozšířila na plnou ulici. `0` položí uličku jen tam, kde se plná ulice nevejde, což v praxi je jen přeplněná první čtvrť. Zvýšení mění, které cesty se kladou, a tím přetváří celý graf ulic; při 50 to stálo sedm dalších rozdělených křižovatek, takže ho zvyšuj a výsledek kontroluj                                                                                                                                                                                                                                                            |
| `villagePathFlatRun`         | číslo                 | `6`                 | Kolik bloků cesta drží jednu výšku, než se zvedne o stupeň. Ukotveno k souřadnicím světa, aby se sousední kusy shodovaly. `0` stupňuje každý blok, jako vanilla svahy                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathIntersects`      | seznam                | žádný               | Návrhy malované na křižovatkách, pojmenované klíčem z registru z `<namespace>/pathintersects/` balíčku. Jeden záznam namaluje všechny křižovatky stejně; z několika se vybírá pro každou křižovatku podle váhy                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathDeadEnds`        | seznam                | žádný               | Jak se uzavře slepá cesta, která nevytvořila ulici s obratištěm, viz seznam níže. Jeden záznam uzavře všechny slepé konce stejně; z několika se pro každý konec hodí jeden ze seedu světa. Prázdný nechá slepé konce otevřené                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampBlock`       | blok nebo blok s daty | `minecraft:fence`   | Blok, z něhož se staví sloup lampy podél cesty, naskládaný na obrubník. Prázdný nepostaví žádné sloupy lamp                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampHeight`      | číslo                 | `3`                 | Kolik bloků vysoko sloup stojí před svou hlavou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampTopBlock`    | blok nebo blok s daty | `minecraft:wool:15` | Hlava na vrcholu sloupu. Prázdný ji nechá holou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampSideBlock`   | blok nebo blok s daty | `minecraft:torch`   | Světlo zavěšené na každé straně hlavy, otočené ven. Prázdný nezavěsí žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampStructure`   | text                  | prázdný             | Soubor struktury položený jako celá lampa místo skládání tří bloků lampy, pojmenovaný `mypack:street_lamp` a čtený ze složky `structures` toho balíčku. Je vystředěn na místo lampy s nejnižší vrstvou na obrubníku a bloky, které položí, jsou drženy, aby je nic jiného nepřepsalo. Prázdný naskládá bloky                                                                                                                                                                                                                                                                                                        |
| `villageWellStructure`       | seznam                | žádný               | Soubory struktur položené jako ústřední prvek náměstí místo studny, jako vážené záznamy `name=weight` například `mypack:plaza_spire=3`, čtené ze složky `structures` toho balíčku a hozené jednou na studnu z její pozice, takže stejná studna vždy dostane tutéž. Záznam `empty=weight` ponechá studnu pro svůj podíl. Vybraná struktura je vystředěna na půdorys studny šest krát šest s nejnižší vrstvou na podlaze náměstí, ta podlaha se pod ní vydláždí a bloky, které položí, jsou drženy, aby je úprava náměstí nechala být. Širší struktura se rozprostře po okruhu náměstí. Bez záznamů se postaví studna |

Cesta se upravuje od středu ven: středová čára, pak cesta, pak okrajové čáry, pak chodníky. Šířky, které se nevejdou, ustoupí, místo aby přetekly, takže úzký úsek tiše přijde o chodník dřív než o cestu.

`villagePathBlock` a jeho sourozenci vyhrávají nad `villageBlocks`. Pojmenovaný blok cesty se použije tak, jak stojí, zatímco mapa se dotkne jen toho, co by si cesta jinak zvolila sama. Nech je prázdné a rozhoduje mapa, díky čemuž si balíček zachová biomově přesné povrchy a přesto je přebarví.

**Bloky lamp nesou data.** Tři bloky lampy berou prostý název, název s metadaty nebo název s daty blokového objektu ve složených závorkách, `minecraft:skull:1{SkullType:3}`. Závorky se čtou jako NBT a použijí se na blokový objekt po položení bloku, čímž si lampa z jiného módu uchová nastavení, která potřebuje. Špatné NBT se ohlásí a ignoruje, místo aby se stavba lampy zastavila.

**Slepé konce.** Cesta, která končí slepě bez ulice s obratištěm, se uzavře pomocí `villagePathDeadEnds`, jeden styl se hodí na každý konec ze seedu světa. Styl, jehož blok není nastaven, vypadne z hodu, takže `barrier` nic neuzavře, dokud `villagePathBridgeBarrierBlock` nepojmenuje blok, a konec uličky nikdy nevezme `sidewalk`.

| Hodnota    | Co dělá                                                                            |
| ---------- | ---------------------------------------------------------------------------------- |
| `sidewalk` | Vydláždí koncovou řadu blokem chodníku                                             |
| `barrier`  | Postaví zábranový blok podél koncové řady, `villagePathBridgeBarrierHeight` vysoký |

**Návrhy křižovatek.** `villagePathIntersects` pojmenovává soubory, které balíček dodává, každý je malý obrázek toho, co namalovat tam, kde se potkají dvě cesty, nakreslený jako řady jednotlivých znaků, jeden znak na blok.

`<namespace>/pathintersects/*.json`

Cesta souboru je klíč návrhu v registru, který pak pojmenovává `villagePathIntersects`.

```json
{
  "name": "Přechod pro chodce",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Klíč     | Hodnota              | Výchozí       | Co dělá                                                                                                                                                                                                             |
| -------- | -------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | řetězec              | název souboru | Název použitý v logu                                                                                                                                                                                                |
| `weight` | celé číslo, 1 a více | `1`           | Podíl křižovatek, který tento návrh získá, když je uvedeno několik                                                                                                                                                  |
| `legend` | objekt znaku a bloku | žádný         | Znaky, které smějí řady používat kromě rolí níže. Znak, který už je rolí, se odmítne řádkem v logu                                                                                                                  |
| `mouth`  | seznam řetězců       | žádný         | Řady malované na každém příjezdu, vně křižující cesty. První řada je ta nejbližší křižovatce a ostatní jdou směrem ven. Znaky běží přes cestu a opakují se tam, kde je řada kratší, než je cesta široká             |
| `corner` | seznam řetězců       | žádný         | Řady malované uvnitř samotné křižovatky. První řada je ta nejbližší okraji křižující cesty a v řadě je první znak ten nejbližší okraji vlastní cesty, směrem dovnitř. Buňka, kterou obrázek nezasáhne, se nechá být |

Pět znaků jsou role, ne bloky, takže se řídí tím, v čem je cesta už upravena: `r` je povrch cesty, `l` okrajová čára, `s` chodník, `.` nechá blok přesně tak, jak byl, a `c` je vyhrazeno a maluje povrch cesty. Role, jejíž blok balíček nikdy nenastavil, se vrací k povrchu cesty a jakýkoli jiný znak se vyhledá v `legend`, rovněž s návratem k povrchu cesty.

Který návrh křižovatka dostane, se počítá ze seedu světa a z pozice samotné křižovatky, takže stejný svět vždy namaluje stejné křižovatky. Návrh se maluje jen tam, kde se potkají tři nebo více ulic, na křižovatce nebo na náměstí u studny; dvě ulice, které se potkají, se vykreslí jako prosté koleno.

#### Mosty a mola vesnic

*vesnice*

| Nastavení                        | Typ    | Výchozí                                    | Co dělá                                                                                                                                                                                                                                         |
| -------------------------------- | ------ | ------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | blok   | prázdný                                    | Samotný povrch tam, kde je země holá skála, a pilíře a nohy pod cestou nad vodou. Prázdný ponechá vanilla štěrk, v pouštních vesnicích pískovec                                                                                                 |
| `villagePathBridgeBlock`         | blok   | prázdný                                    | Čím cesta překračuje vodu. Prázdný ponechá vanilla prkna                                                                                                                                                                                        |
| `villagePathBridgeBarrierBlock`  | blok   | prázdný                                    | Zábrany naskládané podél obou okrajů mostovky. Prázdný nepostaví žádné                                                                                                                                                                          |
| `villagePathBridgeBarrierHeight` | číslo  | `1`                                        | Kolik bloků vysoko tyto zábrany stojí                                                                                                                                                                                                           |
| `villagePathBridgeSidewalkBlock` | blok   | prázdný                                    | Zakryje chodník tam, kde cesta překračuje vodu. Prázdný přenese přes vodu běžný blok chodníku                                                                                                                                                   |
| `villagePathBridgeDrop`          | číslo  | `0`                                        | Jak daleko nad zemí musí stát sklon cesty, než se pokles pod ní přemostí místo vyplnění plnou hmotou. `0` drží cesty na zemi: přemosťují vodu a nic jiného. `3` je pravidlo, které sleduje železniční estakáda. Tím se mění sklon, nejen úprava |
| `villagePathBridgeFrameBlock`    | blok   | prázdný                                    | Horní rám nad dlouhým mostem: sloup po každé straně mostovky a trám napříč nahoře. Každý rám nese pilíř dolů k zemi pod mostovkou a na řadě, na níž stojí, se nezvedá žádný sloup lampy. Prázdný nepostaví žádný                                |
| `villagePathBridgeFrameTopBlock` | blok   | prázdný                                    | Trám napříč nahoře toho rámu. Prázdný použije `villagePathBridgeFrameBlock`                                                                                                                                                                     |
| `villagePathBridgeFrameHeight`   | číslo  | `4`                                        | Kolik bloků volné světlé výšky rám nad mostovkou ponechá, trám leží o jeden blok nad ní                                                                                                                                                         |
| `villagePathBridgeFrameRun`      | číslo  | `24`                                       | Po kolika řadách stojí rámy, když je most dost dlouhý pro několik                                                                                                                                                                               |
| `villagePathBridgeFrameLeast`    | číslo  | `24`                                       | Nejkratší přemostěný úsek, který rám vůbec dostane. Kratší most zůstane prostý                                                                                                                                                                  |
| `villagePathPiers`               | seznam | žádný                                      | Styly mol pro cestu, která končí slepě nad vodou, viz seznam níže. Přemostěný zbytek se stane molem; z několika záznamů se hodí jeden styl na molo. Prázdný nechá takový most prostým mostem                                                    |
| `villagePathPierCargo`           | seznam | žádný                                      | Náklad postavený podél vnitřní strany zábradlí mola, jako vážené záznamy, viz níže. Každá druhá řada každého mola hodí seznam na každé straně, takže váhy rozhodují, jak je molo zaplněné. Prázdný nechá mola holá                              |
| `villagePathPierLoot`            | text   | `resourcedatapackloader:chests/pier_cargo` | Tabulka kořisti, z níž se plní náklad s inventářem, hozená při prvním otevření. Prázdný nechá takový náklad prázdný                                                                                                                             |

**Rovná mostovka.** Každý most leží v jedné výšce od konce ke konci, ať stojí jeho dva břehy jakkoli; cesta po obou stranách k ní stoupá nebo klesá.

**Suchý pokles.** Cesta vyplní prohlubeň plnou hmotou a přemosťuje jen vodu, pokud `villagePathBridgeDrop` nezadá výšku: řada, jejíž sklon stojí o víc než tolik bloků nad zemí, se pak zakryje mostovkou na nohách, stejně jako železniční estakáda překračuje strž. Mění sklon, ne úpravu, takže vesnice položená s tímto nastavením neodpovídá vesnici položené bez něj.

**Horní rámy.** Přemostěný úsek o `villagePathBridgeFrameLeast` řadách nebo více nese rámy nad mostovkou, jakmile `villagePathBridgeFrameBlock` pojmenuje blok: sloup po každé straně a trám napříč nahoře, pod ním `villagePathBridgeFrameHeight` bloků světlé výšky. Na dlouhém mostě jich stojí několik, `villagePathBridgeFrameRun` řad od sebe a symetricky rozložené kolem středu úseku, takže stejný most vždy nese stejné rámy. Řada, kde most kříží jiná cesta, zůstane otevřená, a molo nenese rám vůbec — molo není most.

**Mola.** Cesta, která vybíhá nad vodu a končí v ničem, se stane molem, místo aby byla mostem nikam, jakmile `villagePathPiers` pojmenuje alespoň jeden styl. Z několika záznamů se jeden styl na molo hodí ze seedu světa a konce mola, takže stejný svět vždy postaví stejné molo. Každé molo stojí na pilotech z podpůrného bloku, zaražených do dna pod ním na obou okrajích mostovky v každé čtvrté řadě, ať má jakýkoli styl. Mostovka je blok mostu, zábradlí a sloupky jsou zábranový blok a piloty podpůrný blok.

| Hodnota     | Co dělá                                                                                             |
| ----------- | --------------------------------------------------------------------------------------------------- |
| `railed`    | Ponechá plnou mostovku, prostou, bez čar a pásu chodníku, a vzdálený konec uzavře zábranovým blokem |
| `pilings`   | Otevře boční zábrany do sloupků v každé čtvrté řadě, stojících nad týmiž oporami                    |
| `boardwalk` | Zúží mostovku na šířku jádra cesty                                                                  |

**Náklad na molu.** `villagePathPierCargo` staví na molo náklad. Každá druhá řada hodí seznam jednou na každé straně, o jeden sloupec dovnitř od zábradlí, což nechává střed mostovky volný k chůzi, nikdy nezaplní koncovou řadu se zábradlím a nedovolí, aby dva kusy nákladu stály vedle sebe, protože dvě dotýkající se truhly by se spojily v jednu velkou. Hromada se položí jen tam, kde se vejdou všechny její bloky, a uvedení téhož bloku dvakrát v různých výškách je způsob, jak molo dostane hromady různé velikosti.

| Hodnota                     | Co dělá                                               |
| --------------------------- | ----------------------------------------------------- |
| `<block>=<weight>`          | Blok a jeho podíl míst, postavený o výšce jedna       |
| `<block>=<weight>,<height>` | Totéž, naskládané do tolika bloků na výšku, od 1 do 8 |
| `empty=<weight>`            | Podíl mostovky ponechaný volný                        |

Blok, který nese inventář s kořistí, mezi nimi truhla, se plní z `villagePathPierLoot`, hozeno při prvním otevření hráčem stejně jako vanilla truhla. Vestavěná tabulka je snadno sebraný mořský šrot. Balíček ji nahradí dodáním vlastního `loot_tables/chests/pier_cargo.json` pod namespace `resourcedatapackloader`, nebo pojmenováním vlastní tabulky.

#### Tunely vesnic

*vesnice*

| Nastavení                     | Typ   | Výchozí | Co dělá                                                                                                                                                                                                                                                                                         |
| ----------------------------- | ----- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | blok  | prázdný | Obloží cestu tam, kde se prorazí kopcem místo jeho rozříznutí: stěny po obou stranách ražby a strop nad ní. Prázdný neraží žádné tunely a cesta kopcem prochází řezem jako dřív                                                                                                                 |
| `villagePathTunnelDepth`      | číslo | `10`    | Kolik země musí stát nad povrchem cesty, než se úsek raží místo řezání. Vyvýšenina pohřbená tak hluboko po dvanáct řad nebo více se udrží rovná a raží se skrz, její mělčí přístupy se rozříznou; kratší hrbol se řeže jako dřív. Počítá se až poté, co `villagePathTunnelBlock` pojmenuje blok |
| `villagePathTunnelLightBlock` | blok  | prázdný | Světlo zasazené do stropu tunelu podél jeho středové čáry. Prázdná hodnota nepoloží žádné světlo                                                                                                                                                                                                |
| `villagePathTunnelLightRun`   | číslo | `8`     | Kolik bloků od sebe ta světla leží. Ukotveno k souřadnicím světa, takže světla jednoho kusu cesty pokračují do dalšího; tunel příliš krátký na to, aby dosáhl na některé z těch míst, se osvětlí jednou, uprostřed                                                                              |

**Tunely.** Bez bloku tunelu cesta, která narazí na kopec, ho zdolává, nejvýše o blok na řadu, a do krátké vyvýšeniny řeže hlouběji než dva bloky. Jakmile `villagePathTunnelBlock` pojmenuje blok, vyvýšenina, která stojí `villagePathTunnelDepth` nebo více nad cestou po alespoň dvanáct řad, se místo toho raží: cesta drží úroveň vyšší strany celou vyvýšeninou, každá řada s tolika zeminy nad sebou dostane ražbu vysokou čtyři bloky s obkladovým blokem pro stěny a strop a mělčí řady před portály se rozříznou jako přístup. Cesta, která narazí na horskou stěnu místo na kopec, přes který vidí, se také nestoupá: drží úroveň, na kterou přijde, a hledá protější stranu, až 98 řad za tím, kde by kus skončil. Je-li nalezena v tomto dosahu a země mezi tím je prostá jiných částí, kus se prodlouží, aby vyšel u vzdáleného portálu, takže tunel vždy vede skrz. Není-li nalezena, cesta se zastaví u paty hory a nikdy do ní nevstoupí. Celá ulice vede skrz, jízdní pruhy, čáry i chodníky, osvětlená ze stropu `villagePathTunnelLightBlock` každých `villagePathTunnelLightRun` bloků, zatímco sloupy lamp a výzdoba krajnic končí u portálů. Křižovatka se nikdy neraží, takže příčná ulice vždy potká cestu na volném prostranství. Podél úseku, který cesta proraží, se neusazuje žádný pozemek a nevětví se z něj žádná ulice, takže dům nikdy nestojí v čele tunelu a žádná křižovatka se do něj neřeže; čtvrť, která jinde nenajde místo pro své pozemky, položí tam méně ulic.

#### Kanalizace vesnic

*vesnice*

| Nastavení                  | Typ         | Výchozí           | Co dělá                                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ----------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | název bloku | žádný             | Blok, jímž je kanalizace obložena pod ulicemi a uličkami vesnice: její podlaha, dvě stěny a strop. Prázdný nekope žádnou kanalizaci                                                                                                                                                                                                                 |
| `villageSewerDepth`        | číslo       | `8`               | Jak hluboko pod vlastním povrchem ulice leží podlaha kanalizace. Kanalizace sleduje ulici, pod níž vede, takže stoupající ulice nese stoupající kanalizaci                                                                                                                                                                                          |
| `villageSewerHeight`       | číslo       | `3`               | Kolik bloků světlé výšky stojí nad chodníkem                                                                                                                                                                                                                                                                                                        |
| `villageSewerWidth`        | číslo       | `5`               | Jak široká kanalizace je, počítáno napříč včetně dvou stěn. Sudé číslo se zaokrouhlí nahoru, aby kanál zůstal uprostřed                                                                                                                                                                                                                             |
| `villageSewerWaterBlock`   | název bloku | `minecraft:water` | Čím je vyplněn kanál uprostřed. Prázdný nechá kanál suchý                                                                                                                                                                                                                                                                                           |
| `villageSewerWalkBlock`    | název bloku | žádný             | Čím je pokryt chodník po obou stranách kanálu. Prázdný: chodí se po obkladovém bloku                                                                                                                                                                                                                                                                |
| `villageSewerLightBlock`   | název bloku | žádný             | Blok zasazený do stropu nad kanálem jako světlo. Prázdná hodnota nepoloží žádné světlo                                                                                                                                                                                                                                                              |
| `villageSewerLightRun`     | číslo       | `8`               | Kolik bloků od sebe ta světla leží. Ukotveno k souřadnicím světa, takže světla jednoho kusu cesty pokračují do dalšího                                                                                                                                                                                                                              |
| `villageSewerLadderBlock`  | název bloku | žádný             | Blok, po němž se šachta průlezu šplhá, položený dolů šachtou od ulice k chodníku kanalizace. Prázdný nechá šachtu otevřenou                                                                                                                                                                                                                         |
| `villageSewerCoverBlock`   | název bloku | žádný             | Blok kryjící průlez, zasazený v jedné rovině do ulice východ–západ všude, kde ji potkává ulice nebo ulička, a na náměstí, kde ta ulice kříží kanalizační okruh. Obvyklou volbou jsou dřevěná padací dvířka: železná berou signál redstonu a žádný hráč je nemůže otevřít rukou, což jim kanalizaci uzavře. Prázdný nechá ústí šachty otevřené       |
| `villageSewerMossBlock`    | název bloku | žádný             | Druhý blok, tu a tam přimíchaný do obkladu, například mechový kámen mezi obyčejný. Prázdný obloží kanalizaci všude jedním blokem                                                                                                                                                                                                                    |
| `villageSewerMossChance`   | 0 až 100    | `25`              | Kolik procent bloků obkladu vyjde jako ten druhý blok. Hází se na každou pozici bloku ze seedu světa, takže stejná kanalizace vždy vyjde stejně                                                                                                                                                                                                     |
| `villageSewerVineBlock`    | název bloku | žádný             | Blok zavěšený tu a tam na vnitřní straně stěn kanalizace, například liány. Přichytí se ke stěně, u které stojí. Prázdný nezavěsí nic                                                                                                                                                                                                                |
| `villageSewerVineChance`   | 0 až 100    | `20`              | Kolik procent buněk vedle stěny ho nese. Hází se na každou pozici bloku ze seedu světa, takže stejná kanalizace vždy visí stejně                                                                                                                                                                                                                    |
| `villageSewerWellEntrance` | boolean     | `true`            | `true`: smyčka kanalizace pod kruhem náměstí kolem studny, kterou prochází kanalizace každé ulice, a průlez na náměstí dolů na smyčku na každé straně, kde ji kříží ulice ve směru východ–západ, takže kanalizace tvoří jeden propojený systém se vstupem ve středu města. `false`: kanalizace každé ulice končí u studny a náměstí nemá cestu dolů |

**Kanalizace.** Pojmenování `villageSewerBlock` vykope kanalizaci pod každou ulicí a uličkou, `villageSewerDepth` bloků pod povrchem té ulice. Není to samostatná síť: sleduje cesty, takže kamkoli vedou ulice, tam vede kanalizace, zatáčí tam, kde zatáčejí ony, stoupá tam, kde stoupají ony, a dvě kanalizace se potkají pod křižovatkou, protože se potkají ulice nad nimi; kde ulice nebo ulička končí u jiné cesty, její kanalizace pokračuje pod touto cestou a spojí se s tou druhou. Obratiště a řada vedená po mostě žádnou nenesou. Průřez tvoří obložená podlaha, kanál uprostřed vyplněný `villageSewerWaterBlock`, chodník po obou stranách s povrchem z `villageSewerWalkBlock`, `villageSewerHeight` bloků světlé výšky a obložený strop, `villageSewerWidth` široký napříč včetně dvou stěn. `villageSewerLightBlock` zasadí světlo do stropu nad kanálem každých `villageSewerLightRun` bloků. Kanalizace nikdy nestoupne tak vysoko, aby narušila ulici nad sebou, a úsek bez místa mezi cestou a dnem světa se přeskočí, místo aby se zmáčkl.

#### Železnice vesnic

*vesnice*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

Železniční trať je přímý úsek kolejí, který přechází celou vesnici v jedné ose a pokračuje za její poslední částí na obou koncích. Pokládá se před první ulici, takže město roste kolem ní: na trati nestojí žádný dům, ulice ji smí křížit jen rovně skrz a nic z ní nevětví. Stejně jako cesty potřebuje `terrainAdaptation`. `villageRailLines` je ve výchozím stavu `0`, což nepoloží žádnou a vesnici ponechá přesně takovou, jaká byla.

| Nastavení                        | Typ                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------- | ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | číslo                  | `0`     | Kolik tratí vede každou vesnicí. `0` nepoloží žádnou                                                                                                                                                                                                                                                                                                     |
| `villageRailSpacing`             | číslo                  | `48`    | Nejméně bloků volné země mezi ložem jedné trati a ložem další trati téže vesnice. `1` je položí blok od sebe, čímž balíček staví seřaďovací nádraží z rovnoběžných tratí                                                                                                                                                                                 |
| `villageRailDirection`           | text                   | `any`   | Kterým směrem tratě vedou: `ew` východ–západ, `ns` sever–jih, `any` hodí směr pro každou vesnici. `e`, `w`, `n` a `s` se čtou stejně                                                                                                                                                                                                                     |
| `villageRailWidth`               | číslo                  | `3`     | Nejmenší šířka železničního lože. `3` nese jednu kolej uprostřed a `5` nese dvě; lože, od něhož se žádá víc kolejí, než se vejde, se rozšíří, aby je pojalo                                                                                                                                                                                              |
| `villageRailTracks`              | číslo                  | `0`     | Kolik kolejí nese jedno lože, vedle sebe a `villageRailTrackGap` od sebe. **Lože se rozšíří, aby pojalo všechny**, takže tři koleje sdílejí jedno lože, místo aby se staly třemi tratěmi. `0` položí jednu kolej na lože užší než pět a dvě na širší                                                                                                     |
| `villageRailTrackGap`            | číslo                  | `2`     | Kolik bloků od sebe koleje na loži leží, od středu ke středu. `2`, nejméně možné, nechává mezi nimi jeden blok lože, což jim brání zatáčet jedna do druhé, jak to dělají dotýkající se kolejnice                                                                                                                                                         |
| `villageRailBlock`               | blok                   | prázdný | Kolej. Prázdný položí vanilla kolejnice, po kterých jezdí důlní vozíky; jakýkoli jiný blok se položí tak, jak je                                                                                                                                                                                                                                         |
| `villageRailTrackSeat`           | `auto`, `on` nebo `in` | `auto`  | Kde je kolej umístěna. `auto` usadí blok kolejnice na lože a každý jiný blok zasadí zarovno do povrchu lože; `on` ji vždy položí na lože; `in` ji vždy zasadí do lože. Kolej zasazená do lože je způsob, jak balíček položí vzhled koleje ze železných bloků nebo desek místo kolejnic pro důlní vozíky, a úrovňový přejezd pak vede zarovno skrz dlažbu |
| `villageRailBedBlock`            | blok                   | prázdný | Lože pod kolejí. Prázdný položí štěrk                                                                                                                                                                                                                                                                                                                    |
| `villageRailTieBlock`            | blok                   | prázdný | Pražec položený napříč ložem každých `villageRailTieRun` řad. Prázdný položí prkna                                                                                                                                                                                                                                                                       |
| `villageRailTieRun`              | číslo                  | `2`     | Po kolika řadách leží pražce                                                                                                                                                                                                                                                                                                                             |
| `villageRailShoulderBlock`       | blok                   | prázdný | Upraví nejvzdálenější sloupce lože, údržbovou stezku vedle koleje a odpověď železnice na chodník u cesty. Prázdný nepoloží žádnou                                                                                                                                                                                                                        |
| `villageRailShoulderWidth`       | číslo                  | `1`     | Kolik sloupců široká je tato stezka na každé straně, přidaná vně `villageRailWidth`                                                                                                                                                                                                                                                                      |
| `villageRailPowerBlock`          | blok                   | prázdný | Napájená kolej zasazená do trati každých `villageRailPowerRun` řad. Prázdný použije vanilla zrychlovací kolejnici; blok, který není kolejnice, se tam prostě položí                                                                                                                                                                                      |
| `villageRailPowerBase`           | blok                   | prázdný | Co leží pod napájenou kolejí, aby ji napájelo. Prázdný použije redstonový blok                                                                                                                                                                                                                                                                           |
| `villageRailPowerRun`            | číslo                  | `0`     | Každých tolik řad se do vanilla kolejnicové trati zasadí zrychlovací kolejnice nad redstonovým blokem, aby vozík dál jel. `0` nenapájí žádnou a každá kolej kromě vanilla kolejnic to ignoruje                                                                                                                                                           |
| `villageRailSupportBlock`        | blok                   | prázdný | Sloupy pod estakádou. Prázdný použije kmeny                                                                                                                                                                                                                                                                                                              |
| `villageRailDeckBlock`           | blok                   | prázdný | Mostovka, na které estakáda nese lože. Prázdný použije prkna                                                                                                                                                                                                                                                                                             |
| `villageRailBarrierBlock`        | blok                   | prázdný | Zábrany podél obou okrajů mostovky estakády. Prázdný nepostaví žádné                                                                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameBlock`    | blok                   | prázdný | Horní rám nad dlouhou estakádou: sloup po každé straně mostovky a trám napříč nahoře. Každá řada, která ho nese, nese také své podpůrné sloupy dolů k loži. Prázdný nepostaví žádný                                                                                                                                                                      |
| `villageRailBridgeFrameTopBlock` | blok                   | prázdný | Trám napříč nahoře toho rámu. Prázdný použije `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameHeight`   | číslo                  | `4`     | Kolik bloků volné světlé výšky rám nad mostovkou ponechá, trám leží o jeden blok nad ní                                                                                                                                                                                                                                                                  |
| `villageRailBridgeFrameRun`      | číslo                  | `24`    | Po kolika řadách stojí rámy, když je estakáda dost dlouhá pro několik                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameLeast`    | číslo                  | `24`    | Nejkratší estakáda, která rám vůbec dostane. Kratší estakáda zůstane prostá                                                                                                                                                                                                                                                                              |
| `villageRailTunnelBlock`         | blok                   | prázdný | Obloží stěny a strop tam, kde trať prorazí kopec. Prázdný neraží žádné tunely a každý kopec rozřízne                                                                                                                                                                                                                                                     |
| `villageRailTunnelDepth`         | číslo                  | `6`     | Kolik země musí stát nad ložem, než se úsek raží místo řezání. Potřebuje `villageRailTunnelBlock`                                                                                                                                                                                                                                                        |
| `villageRailTunnelLightBlock`    | blok                   | prázdný | Světlo zasazené do stropu železničního tunelu podél jeho středové čáry. Prázdná hodnota nepoloží žádné světlo                                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | číslo                  | `8`     | Kolik bloků od sebe ta světla tunelu leží, ukotvená k souřadnicím světa, aby se kusy shodovaly                                                                                                                                                                                                                                                           |
| `villageRailClimb`               | číslo                  | `8`     | Kolik řad trať vede rovně na každý blok, který stoupne nebo klesne. `1` ji sklání tak prudce jako cestu                                                                                                                                                                                                                                                  |
| `villageRailTail`                | číslo                  | `48`    | Jak daleko trať pokračuje za poslední částí vesnice na obou koncích                                                                                                                                                                                                                                                                                      |

**Kudy vede trať.** Tratě vedou rovnoběžně, v ose, kterou pojmenovává `villageRailDirection`, a rozmisťují se od náměstí u studny postupně, nejprve na jednu stranu, pak na druhou, přičemž každá si drží alespoň `villageRailSpacing` bloků země mezi svým ložem a ložem další tratě. Trať nikdy neprochází náměstím ani pozemkem: pokládá se před první ulici, takže každá ulice a dům vesnice se umisťují kolem ní, a po rozložení vesnice se zkrátí na vyrostlou vesnici plus `villageRailTail` na obou koncích.

**Sklon.** Železnice nestoupá jako cesta. Její lože sleduje zemi vyhlazenou na dlouhém úseku a mění úroveň nejvýše o jeden blok každých `villageRailClimb` řad. Kde země klesne o víc než tři bloky, trať vede po estakádě, `villageRailDeckBlock` na sloupech `villageRailSupportBlock` v každé čtvrté řadě, nad vodou stejně jako nad strží. Kde země stoupá, trať se rozřízne, nebo se prorazí pomocí `villageRailTunnelBlock`, jakmile země nad ložem stojí `villageRailTunnelDepth` hluboko po dvanáct řad nebo více. Nad ložem se po celé trati drží čtyři bloky volné. Estakáda leží v jedné výšce od konce ke konci a lože po obou stranách k ní stoupá, aby tuto výšku potkalo; kde se držení estakády v rovině a stoupání neshodnou, vyhrává rovina a rampa vedle ní může stupňovat dříve, než říká `villageRailClimb`. Estakáda o `villageRailBridgeFrameLeast` řadách nebo více nese horní rámy, jakmile `villageRailBridgeFrameBlock` pojmenuje blok, `villageRailBridgeFrameRun` řad od sebe a symetricky rozložené kolem středu estakády, a každá řada, která jeden nese, nese s ním své podpůrné sloupy dolů k loži. Řada, kde trať kříží cesta, zůstane otevřená.

**Přejezdy.** Ulice kříží trať rovně skrz a vede volně za oba okraje lože o sedm bloků nebo více. Ulice, která by končila na trati nebo do těchto sedmi bloků, se přes ni protáhne, když to její sklon dovolí, a jinak se zastaví sedm bloků před ložem; ulice, která by začínala na trati nebo vedla podél ní, se odmítne. Na přejezdu se ulice přizpůsobí trati, nikdy naopak, a stoupá na tuto úroveň vlastním schůdným sklonem na obou stranách. Dlažba si ponechá povrch a kolej vede přes ni o blok výš, takže vozík přejede cestu a vesničan přejde kolej. Trať proražená kopcem se nekříží vůbec: ulice vede přes tunel.

**Prahy.** Při `terrainAdaptation` nastaveném na `true` žádná budova vesnice nepoloží schodový blok mimo svůj vlastní kvádr: schody prahu, které vanilla staví před dveře, se vynechají, protože čelo cesty a podloží pozemku nesou zem ke dveřím samy.

**Kolej.** S prázdným `villageRailBlock` je kolej vanilla kolejnice otočená podél trati a `villageRailPowerRun` položí zrychlovací kolejnici nad redstonový blok každých tolik řad, aby vozík jel po celé trati. Balíček, který chce železné bloky, mříže nebo cokoli jiného, je pojmenuje místo toho a trať se upraví s tímto blokem tak, jak je.

#### Metro vesnic

*vesnice*

| Nastavení                       | Typ     | Výchozí | Co dělá                                                                                                                                                                                    |
| ------------------------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | číslo   | `0`     | Kolik podzemních železničních tratí vesnice vykope. 0 nevykope žádnou a nic nehází, takže vesnice se rozloží přesně tak, jak by bylo bez nich                                              |
| `villageSubwayDepth`            | číslo   | `24`    | Jak hluboko pod povrchem leží lože. Trať se sklání podle země nad ní, takže sleduje krajinu v této hloubce, místo aby vedla rovně                                                          |
| `villageSubwaySpacing`          | číslo   | `64`    | Jak daleko od sebe se drží tratě metra jedné vesnice                                                                                                                                       |
| `villageSubwayDirection`        | řetězec | `any`   | Kterým směrem tratě metra vedou: `ew` východ–západ, `ns` sever–jih, nebo `any` pro hod na každou vesnici                                                                                   |
| `villageSubwayWidth`            | číslo   | `3`     | Jak široké je lože, před stezkami                                                                                                                                                          |
| `villageSubwayTracks`           | číslo   | `0`     | Kolik rovnoběžných kolejí lože nese. 0 vezme tolik, kolik šířka dovolí                                                                                                                     |
| `villageSubwayTrackGap`         | číslo   | `2`     | Jak daleko od sebe rovnoběžné koleje leží                                                                                                                                                  |
| `villageSubwayBlock`            | blok    | prázdný | Blok koleje. Prázdný položí vanilla kolejnici                                                                                                                                              |
| `villageSubwayTrackSeat`        | řetězec | `auto`  | Zda kolej leží na loži, v něm, nebo `auto`, aby rozhodl blok                                                                                                                               |
| `villageSubwayBedBlock`         | blok    | prázdný | Blok, z něhož je lože vyrobeno. Prázdný použije štěrk                                                                                                                                      |
| `villageSubwayTieBlock`         | blok    | prázdný | Blok položený napříč ložem jako pražce. Prázdný použije prkna                                                                                                                              |
| `villageSubwayTieRun`           | číslo   | `2`     | Kolik bloků od sebe pražce leží                                                                                                                                                            |
| `villageSubwayShoulderBlock`    | blok    | prázdný | Blok po obou stranách lože. Prázdný nenechá žádnou stezku                                                                                                                                  |
| `villageSubwayShoulderWidth`    | číslo   | `1`     | Jak široká je tato stezka                                                                                                                                                                  |
| `villageSubwayPowerBlock`       | blok    | prázdný | Blok napájené koleje. Prázdný použije vanilla zrychlovací kolejnici                                                                                                                        |
| `villageSubwayPowerBase`        | blok    | prázdný | Blok položený pod napájenou kolej, aby ji pohánělo. Prázdný použije redstonový blok                                                                                                        |
| `villageSubwayPowerRun`         | číslo   | `0`     | Kolik bloků od sebe napájené koleje leží. 0 nepoloží žádné                                                                                                                                 |
| `villageSubwayTunnelBlock`      | blok    | prázdný | Blok, jímž je ražba obložena: stěny po obou stranách a strop nad ní. Prázdný vykope ražbu i její stanice neobložené                                                                        |
| `villageSubwayTunnelLightBlock` | blok    | prázdný | Blok zasazený do stropu tunelu jako světlo. Prázdná hodnota nepoloží žádné světlo                                                                                                          |
| `villageSubwayTunnelLightRun`   | číslo   | `8`     | Kolik bloků od sebe ta světla leží, ukotvená k souřadnicím světa, aby se kusy shodovaly                                                                                                    |
| `villageSubwayClimb`            | číslo   | `8`     | Kolik bloků trať vede, než smí stoupnout nebo klesnout o jeden blok                                                                                                                        |
| `villageSubwayTail`             | číslo   | `48`    | Jak daleko za vlastními částmi vesnice trať vede, než se zastaví                                                                                                                           |
| `villageSubwaySurfaces`         | číslo   | `25`    | Šance ze sta, že trať metra vystoupá na jednom konci na povrch a odtud pokračuje jako běžná železnice, tunel za ní a otevřená trať před ní. `0` ponechá každé metro pohřbené po celé délce |

**Výstup na povrch.** `villageSubwaySurfaces` je šance ze sta, že trať, místo aby zůstala pohřbená od konce ke konci, vystoupá na jednom konci na povrch a odtud pokračuje jako běžná železnice — tunel za ní, otevřená trať před ní. Stoupání se řídí `villageSubwayClimb`, jeden blok na tolik řad, takže trať hluboká `villageSubwayDepth` stráví na samotné rampě hloubku krát stoupání řad a potřebuje za ní slušný úsek, aby to stálo za řeč; trať, která nemá místo pro obojí, prostě zůstane pod zemí. Na krátké trati s nádražím dává místo pro obojí zvýšení `villageSubwayClimb`.

#### Stanice metra

*vesnice*

| Nastavení                    | Typ   | Výchozí                | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------- | ----- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | číslo | `0`                    | Kolik bloků dlouhá je komora stanice, vystředěná na řadě, kde trať prochází nejblíže studně. 0 nepostaví žádné stanice                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStationRun`    | číslo | `0`                    | Kolik bloků od sebe leží další stanice podél trati, za tou u studny. Každá se kousek posune podél, aby našla zem, která ji unese, a tam, kde žádná není, se vynechá. 0 postaví jen tu jednu                                                                                                                                                                                                                                                                            |
| `villageSubwayStationRepeat` | číslo | `12`                   | Kolik vrstev stavby stanice se opakuje, takže jedna stavba slouží pro libovolnou hloubku: šachta roste o celé kopie tohoto pásu a koridor pojme, co zbyde. Musí to být celá otáčka schodiště, jinak se schodišťová ramena nespojí. `0` stavbu nikdy nenaroste                                                                                                                                                                                                          |
| `villageSubwayStationFoot`   | číslo | `4`                    | Kolik vrstev u paty stavby stanice se položí jednou, před částí, která se opakuje. Žije v nich podlaha a dveře ven na nástupiště                                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayPlatformWidth` | číslo | `3`                    | Jak daleko se komora rozevře po obou stranách lože, aby vzniklo nástupiště                                                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayPlatformBlock` | blok  | prázdný                | Blok, jímž je nástupiště podlaženo. Prázdný ho podláží obkladem tunelu                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStation`       | text  | prázdný                | Soubor struktury, z něhož se staví každá stanice, pojmenovaný `mypack:subway_station` a čtený ze složky `structures` toho balíčku. Jeho bloky se pokládají tak, jak jsou postavené, přičemž houba zastupuje obklad tunelu, a jeho vzduchové buňky se vyřezávají, takže to, co stojí pod zemí, je stavba, a ne její popis. Trať dostane stanice jen tehdy, když toto pojmenuje stavbu, která se načte: prázdný nebo název, který nelze načíst, nepostaví žádnou stanici |
| `villageSubwayRailingBlock`  | blok  | `minecraft:iron_bars`  | Blok pokládaný jako zábradlí kolem hlavy schodiště stanice tam, kde ústí na ulici, aby nikdo nespadl do studny. Prázdný nechá hlavu bez zábradlí                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayBenchBlock`    | blok  | `minecraft:oak_stairs` | Sedák laviček postavených na nástupišti stanice a vedle hlavy schodiště. Blok schodů se otočí zády k trati a čte se jako lavička; funguje libovolný blok. Prázdný lavičky vynechá                                                                                                                                                                                                                                                                                      |
| `villageSubwayBenchEndBlock` | blok  | `minecraft:log`        | Područky na každém konci lavičky ve stanici. Prázdný nechá sedák na obou koncích holý                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageSubwayBenchLength`   | číslo | `5`                    | Jak dlouhá je lavička ve stanici, včetně područek. `0` lavičky vynechá                                                                                                                                                                                                                                                                                                                                                                                                 |

**Stanice.** Trať metra dostane stanici tam, kde prochází nejblíže studně, jakmile je nastaveno `villageSubwayStationLength` a `villageSubwayStation` pojmenuje stavbu, která se načte, a další každých `villageSubwayStationRun` bloků podél ní. Každá z nich se posune o několik bloků na obě strany, aby našla místo, které země unese, vyhýbá se již zabraným stanicím a prostě se vynechá, kde poblíž nic použitelného není, takže trať nikdy nenese komoru bez cesty dovnitř. Komora je lože rozevřené o `villageSubwayPlatformWidth` po obou stranách, podlažené `villageSubwayPlatformBlock`, obezděné a zastropené obkladem tunelu a osvětlené z vlastních `villageSubwayTunnelLightBlock` a `villageSubwayTunnelLightRun` tunelu. Z nástupiště vede koridor do schodiště, které stoupá na ulici vedle cesty, nikdy ne pod ní a nikdy ne skrz náměstí u studny nebo dům; kde je stoupání příliš dlouhé na přímý průchod, koridor se nejprve otočí zpět podél komory. Zábradlí z `villageSubwayRailingBlock` obepíná hlavu schodiště na úrovni ulice s blízkým koncem ponechaným otevřeným jako vstup a lavička z `villageSubwayBenchBlock` s područkami z `villageSubwayBenchEndBlock`, `villageSubwayBenchLength` dlouhá, stojí na nástupišti a znovu vedle hlavy schodiště.

**Ruční stavba stanice.** `villageSubwayStation` pojmenovává soubor struktury, z něhož se staví každá stanice, a bez něj se žádná stanice nepostaví. Tak balíček dodá tvar, který někdo postavil, místo tvaru popsaného v nastavení. Postav ho ve světě, označ strukturu libovolným blokem, exportuj ji a umísti s balíčkem: její bloky se pokládají tak, jak jsou postavené, přičemž houba zastupuje obklad tunelu, a její vzduchové buňky se vyřezávají. Jedna stavba slouží pro libovolnou hloubku, protože její střed se opakuje — `villageSubwayStationFoot` vrstev se položí jednou dole a nesou podlahu a dveře na nástupiště, pak se naskládají celé kopie dalších `villageSubwayStationRepeat` vrstev, dokud stavba nedosáhne ulice. Tento pás musí být celá otáčka schodiště, jinak se schodišťová ramena nesetkají tam, kde se dvě kopie spojí. Stavba nese vlastní otvor na ulici.

#### Železniční spojení

*vesnice*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

Železniční spojení propojují sousední vesnice do jedné sítě. Vesnice se zakládají po jedné na buňku mřížky vesnic (`structureSpacing`) a spojení vede podél švu mezi dvěma buňkami: první trať každé vesnice pokračuje za svým koncem jako odbočka, rovně ven k švu, a potkává hlavní trať položenou podél švu v pravém úhlu. Hlavní trať vede od jedné odbočky ke druhé a nikdy za žádnou z nich. Potřebuje `villageRailLines`, nebo `villageSubwayLines` u balíčku bez povrchových tratí, a výchozí hodnota `villageRailLinks` je `false`.

| Nastavení                      | Typ        | Výchozí | Co dělá                                                                                                                                                                                          |
| ------------------------------ | ---------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLinks`             | true/false | `false` | `true`: propojí sousední vesnice, jejichž první tratě stojí proti sobě přes šev. `false`: sousední vesnice se kolejemi nepropojují                                                               |
| `villageRailLinkLeast`         | číslo      | `128`   | Nejkratší položené spojení, odbočka plus hlavní trať plus odbočka, v blocích                                                                                                                     |
| `villageRailLinkMost`          | číslo      | `1024`  | Nejdelší položené spojení, odbočka plus hlavní trať plus odbočka, v blocích                                                                                                                      |
| `villageRailLinkBridgeMost`    | číslo      | `96`    | Nejdelší most, který spojení může potřebovat. Spojení přes širší vodu nebo hlubší propast se nepoloží                                                                                            |
| `villageRailLinkTunnelMost`    | číslo      | `192`   | Nejdelší tunel, který spojení může potřebovat tam, kde `villageRailTunnelBlock` raží tunely. Spojení, které by raželo dál, se nepoloží                                                           |
| `villageRailLinkStation`       | text       | `both`  | Stanice na každé odbočce těsně před hlavní tratí: `both` položí nástupiště po obou stranách trati, `one` jediné nástupiště nalevo od vlaku přijíždějícího k hlavní trati, `none` nepostaví žádné |
| `villageRailLinkStationLength` | číslo      | `16`    | Kolik řad dlouhá jsou nástupiště stanic. `0` nepostaví žádné stanice                                                                                                                             |
| `villageRailLinkPlatformWidth` | číslo      | `3`     | Kolik bloků široké je každé nástupiště                                                                                                                                                           |
| `villageRailLinkPlatformBlock` | blok       | prázdný | Blok, z něhož jsou nástupiště postavena. Prázdný použije kamenné cihly                                                                                                                           |

**Které vesnice se spojí.** Dvě vesnice se spojí jen tehdy, když stojí v sousedních buňkách, jejich první tratě vedou v ose, která kříží šev mezi nimi, a celé spojení, měřeno od studny ke studni po trati, má mezi `villageRailLinkLeast` a `villageRailLinkMost` bloků. Každá část rozhodnutí se počítá ze seedu a ze dvou míst vesnic, takže vyjde stejně, ať se vytvoří dřív kterákoli vesnice nebo chunk. Spojení, které nelze postavit celé, se nepoloží vůbec, nikdy napůl: takové, které by potřebovalo delší most nebo tunel, než nastavení dovolují, přesahovalo by hranici světa, narazilo by na lesní sídlo, postavilo by dvě vesnice blíž, než dovoluje `structureSeparation`, nebo by přivedlo spoj příliš blízko k rohu buněk. Hlavní trať se položí jen směrem k vesnici, která byla skutečně založena: když soused zastaví strop jako `structureMost` nebo je příliš malý na to, aby se udržel, nepostaví se ani jedna polovina hlavní trati, ani odbočka za vlastním koncem vesnice. Připnuté vesnice se spojují stejně, jedna na buňku; buňka se dvěma připnutými nespojí ani jednu. Ostatní vesnice se při růstu drží stranou od odbočky a hlavní trati spojení tak, jako se drží stranou od sebe.

**Sklon.** Odbočky a hlavní tratě jsou železniční tratě a upravují se sklonem, mosty, tunely a přejezdy přesně jako trať vesnice, s `villageRailClimb` a nastaveními estakády a tunelu výše. Kde se odbočka potkává s hlavní tratí, obě leží v rovině, stejně jako stanice vedle ní.

**Křižovatka.** Odbočka se napojuje jen na nejbližší kolej hlavní trati. Ta kolej je přerušena tam, kde se s ní potkává střed odbočky, levá kolej odbočky do ní zatáčí doleva a její pravá kolej doprava a vzdálená kolej vede rovně skrz. Se dvěma kolejemi, hlavní trať nahoře a odbočka přicházející zdola:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` je železniční lože a `o` je kolej. Tam, kde by obě odbočky dorazily během několika bloků od sebe, se první trať druhé vesnice přesune, aby se zarovnala s první, a obě se potkají v křižovatce: každá odbočka se slévá jen do své vlastní nejbližší koleje přesně jako výše, obě koleje hlavní trati jsou přerušeny ve středu odbočky a žádná kolej nekříží jinou:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Hlavní trať s jedinou kolejí nemá druhou kolej, kterou by dala druhé odbočce, takže spojení, jehož odbočky by se čelně potkaly nad jedinou kolejí, se nepoloží. S jedinou kolejí koleje odbočky zatáčí do koleje hlavní trati doleva a kolej hlavní trati za tou zatáčkou o ni končí. Zatáčky se nastavují s pevnými tvary, takže vanilla kolejnice zatáčí tam, kde je křižovatka nakreslena, a nikde jinde.

**Stanice.** Poslední řady odbočky před křižovatkou jsou stanice: nástupiště z `villageRailLinkPlatformBlock` v rovině s kolejí, ohrazená po vnější hraně `villageSubwayRailingBlock`, s lavičkou z `villageSubwayBenchBlock` v půli každého nástupiště.

**Metro.** U balíčku jen s tratěmi metra nese spojení první trať metra vesnice. Trať vystoupá ze země k hlavní trati, s rampou dlouhou `villageSubwayDepth` krát `villageSubwayClimb` řad, a dosáhne stanice a křižovatky na povrchu; vesnice tohoto druhu se spojuje jen na jedné straně, té s kratším spojením, a hlavní trať je povrchová železnice postavená z nastavení `villageRail`. Kde odbočka nemá místo pro tu rampu a svou stanici, hlavní trať místo toho sestoupí k metru: celé spojení, odbočky i hlavní trať, zůstane pod zemí v `villageSubwayDepth`, postaví se z nastavení `villageSubway` a potkává se ve stejné křižovatce bez stanice.

#### Výzdoba vesnic

*vesnice*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Nastavení             | Typ                  | Výchozí | Co dělá                                                                                                                                                                                 |
| --------------------- | -------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | seznam `name=weight` | žádný   | Rozmístí vlastní worldgen balíčku podél krajnic vesnických cest. Název je klíč worldgenu v registru, váha je podíl záznamu na místech a `empty=weight` je podíl míst ponechaných holých |
| `villageDecorSpacing` | celé číslo, 1 až 16  | `3`     | Krok mezi místy výzdoby podél každé strany vesnické cesty, v blocích. Omezeno na 1 až 16. Šablona širší než rozestup může zahustit souseda                                              |

`villageDecor` rozmístí vlastní worldgen balíčku podél krajnic vesnických cest, což je to, co brání tomu, aby vesnice působila jako domy stojící v holé trávě. Každý záznam je `name=weight`: název je klíč worldgenu v registru, `mypack:street_flowers`, a váha je podíl záznamu na místech. Název `empty` je podíl míst ponechaných holých a právě ten je třeba zvolit správně, protože seznam bez něj zaplní každé místo na každé krajnici a vesnice vyjde jako školka, a ne ulice.

Místa leží podél každé strany cesty v kroku `villageDecorSpacing` bloků, ve výchozím stavu tři, počítáno ze souřadnic světa, takže rozestup přechází z jednoho kusu cesty do dalšího. Šablona širší než rozestup může zahustit souseda. Místo se přeskočí, kde leží uvnitř jakékoli části vesnice, na samotné cestě, před dveřmi nebo kde země není otevřený vzduch stojící na něčem pevném. Co na místě vyroste, se počítá ze seedu světa a ze samotného místa, takže stejný svět vždy rozmístí totéž.

Název odkazuje na běžný záznam worldgenu z `<namespace>/worldgen/*.json`, takže poslouží `decoration`, `tree` i `imprint`, a každý si ponechá vlastní bloky, velikosti a rozptyl. Používá se tu jen tvar toho záznamu: jeho biomy, dimenze, výšky a vzácnost jsou způsob, jakým se zasévá po světě obecně, a vesnice se jimi neřídí, takže záznam určený pro krajnici je nejlépe napsat jen pro ni. Krajnice je otevřený vzduch stojící na zemi, takže takový záznam chce mít `replace` nastavené na `minecraft:air`; ten, který `replace` nikdy nejmenuje, dostane obvyklou výchozí hodnotu `minecraft:stone` a tiše tu nepostaví nic.

Při `terrainAdaptation` nastaveném na `true` je vše, co na místě vyroste, chráněno před úklidem vesnice, takže strom stojící na krajnici se nepokácí znovu, když se upravuje další chunk. Při `terrainAdaptation` nastaveném na `false` není žádný úklid, před kterým by se chránilo, a rozptyl je stejný.

#### Nastavení vesnic podle biomu

*vesnice*

**Jeden biom může stavět jinak.** Objekt `biomes` uvnitř `settings` drží vlastní nastavení vesnic pro pojmenovaný biom, takže pouštní vesnice klade pískovcové ulice tam, kde ta na pláních klade beton, aniž by byla každá samostatným balíčkem. Biom pojmenuj jeho id, `minecraft:desert`, nebo typem biomu z Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` a dalšími; přesné id se bere před typy, takže obecné pravidlo lze pro jeden biom přepsat. Vše, co v sekci není pojmenováno, se vrací k prostému nastavení nad ní.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Odpovídá tomu každé nastavení bloku, které bere cesta, most, železnice, metro, stanice nebo kanalizace, a syntaxe vážené směsi funguje uvnitř sekce stejně jako vně. Biom se čte při stavbě kusu a bloky se berou znovu všude, kde země mění biom, takže cesta nebo železnice vedoucí z pouště mění materiál přímo na hranici. Řádek v logu při načtení světa říká, kolik sekcí balíček dodal, a pojmenuje je, a se zapnutým laděním každý biom říká, kterou sekci vzal, nebo že nevzal žádnou a čemu by odpovídal.

### Blast Plaster

*co dělá která skupina*

Co se stane po výbuchu, ze souborů `<namespace>/blastplaster/*.json`. `default` nechá rozhodovat balíčky, `global` ignoruje soubory balíčků a ponechá vlastní výchozí hodnoty tohoto módu nad konfigurací Blast Plaster a `off` předá Blast Plaster zcela zpět jeho vlastní konfiguraci.

### Struktury

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Nastavení                       | Typ                                            | Výchozí | Co dělá                                                                                                                                                                                                         |
| ------------------------------- | ---------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | seznam `structure=chunks`                      | vanilla | Jak daleko od sebe se struktura nasazuje. Týká se chrámů, památek, sídel, měst Endu a pevností; u `mineshafts` číslo znamená jeden chunk z tolika, protože tak je vanilla umisťuje                              |
| `structureSeparation`           | seznam `structure=chunks`                      | vanilla | Nejbližší vzdálenost dvou struktur. Týká se památek, sídel, měst Endu, pevností a vesnic, u nichž je to nejmenší počet chunků mezi jednou vesnicí a další, ať by mřížka dovolila cokoli                         |
| `structureMinDistanceFromSpawn` | seznam `structure=blocks`                      | vanilla | Jak daleko od spawnu světa se struktura začne generovat                                                                                                                                                         |
| `structureBiomes`               | seznam `structure=biome,biome`                 | vanilla | V jakých biomech se struktura generuje, podle registračního názvu nebo typu ze slovníku biomů. Týká se každé struktury kromě měst Endu, protože End je v této verzi jeden biom                                  |
| `structureBiomesAreBlacklist`   | seznam `structure=true` nebo `structure=false` | `false` | Směr seznamu biomů každé struktury                                                                                                                                                                              |
| `structureSpawns`               | seznam `structure=entity:weight:least:most`    | vanilla | Moby, které struktura spawnuje, ať říká biom kolem ní cokoli. Takový seznam si ponechávají jen chrámy, památky a netherové pevnosti; prázdný řádek za rovnítkem zastaví spawn čehokoli vlastního v té struktuře |
| `structureSpawners`             | seznam `structure=entity`                      | vanilla | Co spawnuje líheň uvnitř vanilla struktury, oddělené čárkami pro náhodný výběr na líheň. Čtyři, které ji umisťují, jsou kobky, doly, netherové pevnosti a pevnosti                                              |
| `structureAt`                   | seznam `structure=x,z`                         | žádný   | Připne strukturu na přesné místo. Viz [Struktury na přesných místech](07-generating-the-world.md#struktury-na-přesných-místech)                                                                                 |
| `structureMost`                 | seznam `structure=count`                       | žádný   | Nejvíce struktur jednoho druhu, které smí dimenze obsahovat. Čte ho jen vesnice a ta připnutá pomocí `structureAt` se založí tak či tak                                                                         |

Vanilla struktury můžeš vypnout podle názvu, pro každou dimenzi zvlášť. Umístění se řídí čtyřmi seznamy zapsanými jako `structure=value`, jeden na řádek: `structureSpacing` pro to, jak daleko od sebe se nasazují, `structureSeparation` pro nejbližší vzdálenost dvou, `structureMinDistanceFromSpawn` pro to, jak daleko ven začínají, a `structureBiomes` s `structureBiomesAreBlacklist` pro to, kde jsou povoleny.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Ne každá struktura rozumí každému nastavení. Rozestup se týká chrámů, památek, sídel, měst Endu a pevností; u `mineshafts` číslo znamená jeden chunk z tolika, a ne mřížku, protože tak je vanilla umisťuje. Oddělení se týká památek, sídel, měst Endu a pevností a vesnic, u nichž je to nejmenší počet chunků mezi jednou vesnicí a další, ať by mřížka dovolila cokoli. `structureMost` omezuje, kolik struktur jednoho druhu smí dimenze obsahovat, `villages=100`: jakmile je založeno tolik, žádná další se nezaloží, ať by ji mřížka umístila kamkoli, zatímco vesnice připnutá pomocí `structureAt` se založí tak či tak. Čte ho jen vesnice. Biomy se týkají každé struktury kromě měst Endu, protože End je v této verzi jeden biom a není mezi čím vybírat. Města Endu si stále vybírají vlastní místo v rámci mřížky: sedí jen na vnějším ostrově, jehož povrch dosahuje y60, takže zvýšení jejich rozestupu je prořídí, ale nedokáže jedno umístit nad prázdnotu. Netherové pevnosti sedí na pevné mřížce, kterou vanilla nezveřejňuje, takže se jich týkají jen seznamy biomů a vzdálenosti od spawnu. Vesnice si ponechávají vlastní `villageSpacing`, `villageBiomes` a zbytek.

`structureSpawns` nahrazuje moby, které struktura spawnuje, ať říká biom kolem ní cokoli, zapsané jako `structure=namespace:entity:weight:least:most`, oddělené čárkami:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Takový seznam si v této verzi ponechávají jen chrámy, památky a netherové pevnosti; vesnice umisťují své vesničany z jednotlivých částí samotných a doly, pevnosti a města Endu používají místo toho líhně a umístěné moby. Ponechání prázdného řádku za rovnítkem, jako u památek výše, zastaví spawn čehokoli vlastního v té struktuře.

`structureSpawners` říká, co spawnuje líheň uvnitř vanilla struktury, zapsané jako `structure=namespace:entity`, oddělené čárkami pro náhodný výběr na líheň:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Čtyři vanilla struktury umisťují líheň: místnost kobky, chodba dolu, trůn netherové pevnosti a portálová místnost pevnosti. Každá se zasahuje samostatně, takže líhně umístěné jinými módy se nikdy nedotknou. Kobky si normálně vybírají ze seznamu, do kterého módy přidávají přes Forge, takže jejich pojmenování zde tuto volbu také převezme.

Rozestup rozhoduje, kde se struktura nasazuje, takže jeho změna v již existujícím světě ponechá to, co tam je, a nové umístí na jinou mřížku.

### Spawnování

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Nastavení                     | Typ                       | Výchozí | Co dělá                                                                                                                                                                                                  |
| ----------------------------- | ------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | desetinné číslo           | `1.0`   | Násobitel nepřátelského spawnování na povrchu ve dne, `1.0` je vanilla, takže denní spawnování na povrchu lze vypnout, aniž by se sáhlo na jeskyně                                                       |
| `surfaceNightMonsterRate`     | desetinné číslo           | `1.0`   | Totéž pro povrch v noci                                                                                                                                                                                  |
| `undergroundDayMonsterRate`   | desetinné číslo           | `1.0`   | Totéž pod zemí ve dne                                                                                                                                                                                    |
| `undergroundNightMonsterRate` | desetinné číslo           | `1.0`   | Totéž pod zemí v noci                                                                                                                                                                                    |
| `monsterCap`                  | celé číslo                | `-1`    | Kolik nepřátelských mobů smí být načteno najednou. Vanilla je 70 a `-1` to nechá být                                                                                                                     |
| `creatureCap`                 | celé číslo                | `-1`    | Totéž pro pasivní zvířata. Vanilla je 10                                                                                                                                                                 |
| `ambientCap`                  | celé číslo                | `-1`    | Totéž pro netopýry a podobné. Vanilla je 15                                                                                                                                                              |
| `waterCreatureCap`            | celé číslo                | `-1`    | Totéž pro chobotnice. Vanilla je 5                                                                                                                                                                       |
| `monsterSpawnLight`           | celé číslo                | `-1`    | Nejvíce blokového světla, které nepřátelský spawn snese, nad rámec vanilla kontrol. `0` je moderní pravidlo, kde pochodeň jeskyni plně ochrání; `-1` ponechá vanilla náhodu                              |
| `skyAnimals`                  | boolean                   | `true`  | `true`: pasivní moby se usazují na zemi, kterou svět Rubic generuje nad svým oknem terénu, především na nebeských ostrovech. `false`: zvířata a netopýři zůstávají na zemi dole. Líhně ignorují obojí    |
| `threatItems`                 | seznam `item=level,count` | žádný   | Předměty, které zvyšují skóre hrozby nositele, s volitelným `,each` nebo `,batch`: `each`, výchozí, přičte úroveň za každý držený až do `count`; `batch` ji přičte jednou za každé celé `count` držených |
| `threatLevels`                | seznam celých čísel       | žádný   | Skóre, při nichž se vstupuje do každého pásma, ve vzestupném pořadí, takže `10, 25, 50` dělá tři pásma. Prázdný seznam hrozbu vypne                                                                      |
| `threatMost`                  | celé číslo                | `-1`    | Omezí skóre. `-1` ho nechá bez omezení                                                                                                                                                                   |
| `threatSpawnRate`             | desetinné číslo           | `1.0`   | Škáluje nepřátelské spawnování do 128 bloků od nositele v nejvyšším pásmu, nad rámec ostatních násobitelů, přičemž nižší pásma dostanou úměrný podíl                                                     |
| `threatNotice`                | desetinné číslo, bloky    | `0.0`   | O kolik bloků dál nepřátelské moby, včetně vanilla, vidí nositele v nejvyšším pásmu, opět rozdělené mezi nižší pásma                                                                                     |
| `threatSays`                  | seznam `band=message`     | žádný   | Řádky zobrazené žlutě, když se změní pásmo samotného hráče, přičemž pásmo `0` je řádek pro pokles zpět pod první pásmo                                                                                   |

Míry spawnování mobů a stropy, podle biomu. Nepřátelské spawnování škálují `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` a `undergroundNightMonsterRate`, každý je násobitel, kde `1.0` je vanilla, takže denní spawnování na povrchu lze vypnout, aniž by se sáhlo na jeskyně. Stropy jsou `monsterCap`, `creatureCap` pro pasivní zvířata, `ambientCap` pro netopýry a podobné a `waterCreatureCap` pro chobotnice; vanilla má 70, 10, 15 a 5 a `-1` jeden z nich nechá být. `monsterSpawnLight` omezuje blokové světlo, které nepřátelský spawn snese, nad rámec vanilla kontrol: `0` je moderní pravidlo, kde pochodeň jeskyni plně ochrání, a `-1`, výchozí, ponechá vanilla náhodu. `skyAnimals` rozhoduje, zda se pasivní moby usazují na zemi, kterou svět Rubic generuje nad svým oknem terénu, především na nebeských ostrovech: `true`, výchozí, nechá vanilla stáda všude, kde je nejvyšší blok, a `false` ponechá zvířata a netopýry na zemi dole. Líhně ignorují obojí.

Úroveň hrozby hodnotí, co každý hráč nese, a nechá svět odpovědět. `threatItems` uvádí předměty, které se počítají, jako záznamy `item=level,count` s volitelným `,each` nebo `,batch` na konci: `each`, výchozí, přičte úroveň za každý držený, přičemž počítá nejvýše `count` z nich, a `batch` přičte úroveň jednou za každých `count` držených, jen celé dávky. Počet nad velikostí stacku předmětu se zkrátí na velikost stacku, takže plný stack je nejvíc, co může jeden záznam započítat, a předmět může nést metadata jako `minecraft:dye:4`. Nositelem je každá načtená entita, která drží předměty, nejen hráči: hlavní inventář, brnění a druhá ruka hráče a s nainstalovaným Baubles i sloty, které Baubles nosí, odhozený stack, cokoli s inventářem předmětů, jako mula s truhlou nebo vozík s truhlou, a držené předměty a brnění jakéhokoli jiného mobu, takže oblast zůstává nebezpečná kolem toho, co leží, jede nebo chodí. Hráči v kreativním režimu a v režimu pozorovatele neskórují nic. `threatLevels` jsou skóre, při nichž se vstupuje do každého pásma, ve vzestupném pořadí, takže `[10, 25, 50]` dělá tři pásma, a `threatMost` omezuje skóre, přičemž `-1` ho nechá bez omezení. Skóre se bere každých pět sekund. `threatSpawnRate` škáluje nepřátelské spawnování do 128 bloků od nositele v nejvyšším pásmu, nad rámec ostatních násobitelů, a nižší pásma dostanou úměrný podíl změny: `2.0` ho nahoře zdvojnásobí a u pásma jedna ze tří přidá třetinu. `threatNotice` je, o kolik bloků dál nepřátelské moby, včetně vanilla, vidí nositele v nejvyšším pásmu, opět rozdělené úměrně mezi nižší pásma. `threatSays` jsou řádky zobrazené žlutě, když se změní pásmo samotného hráče, jako záznamy `band=message`, přičemž pásmo `0` je řádek pro pokles zpět pod první pásmo. Varianta entity může nastavit `threatLeast`, aby se spawnovala přirozeně, jen dokud v tomto pásmu nebo výše stojí nositel do 128 bloků. Kterýkoli seznam ponechaný prázdný hrozbu vypne.

### Struktury s místy k sezení

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Nastavení             | Typ                     | Výchozí                                      | Co dělá                                                                                                                                                              |
| --------------------- | ----------------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | seznam `structure=mode` | vesnice a sídla `beard_thin`, ostatní `none` | Ke kterým strukturám se terén přizpůsobuje a jak, u vesnic, pevností, dolů, monumentů a sídel. Režimy jsou `none`, `bury`, `beard_thin`, `beard_box` a `encapsulate` |

`structureAdaptation` určuje, ke kterým strukturám se terén přizpůsobuje a jak, formou položek `structure=mode`, například `"mansions=bury"` nebo `"monuments=none"`, u vesnic, pevností, dolů, monumentů a sídel, s pěti režimy, které používají moderní verze: `none`, `bury`, `beard_thin`, `beard_box` a `encapsulate`. Vesnice a sídla mají bez přepsání `beard_thin` a vše ostatní má `none`, pokud to není uvedeno. Chrámy zatím uvést nelze, protože se umisťují až při stavbě, takže terén se jim včas nemá čemu přizpůsobit.

### Vesnice s místy k sezení

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Nastavení           | Typ     | Výchozí | Co dělá                                                                                                                                                                                                                                 |
| ------------------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | boolean | `false` | `true`: přepracuje, jak si vesnice vybírají půdu a jak na ní sedí: vyrovnané cesty, usazené budovy, zvedlé prstence a vše ostatní, co tato sekce popisuje. Co položí, je trvalé. `false`: vesnice si vybírají půdu a sedí na ní obvykle |

**Co položí, je trvalé.** Mění terén při vytváření světa, takže cokoli to do uložené hry zapíše, tam zůstane. Vesnice vytvořená starším buildem se novějším nikdy znovu neprochází ani neopravuje, takže dva světy vytvořené ze stejného seedu na dvou různých verzích módu se nebudou shodovat a vesnice ve světě jsou otiskem dne, kdy se jejich chunky generovaly.

`terrainAdaptation` přepracuje, jak si vesnice vybírají půdu a jak na ní sedí; vychází z toho, jak své struktury usazují moderní verze, a jde ještě dál. Vesnice vznikne jen na chunku, jehož povrch se liší nejvýše o deset bloků, a nikdy do osmi chunků od jiné vesnice; oblasti, které takový chunk nenabízejí, nezaloží nic. Studna se usadí na nejnižší půdu, které se dotýká její půdorys, a celá vesnice se posune s ní, takže vše ostatní se vyrovnává od ní.

Cesty se vyrovnávají při pokládání: povrch sleduje nejnižší přirozenou půdu přes šířku cesty, hrbolky se odřezávají, prohlubně zasypávají, sklon nikdy nepřekročí jeden blok na krok a krátké propasti se překlenou prkny. Povrch cesty sleduje půdu, kterou prochází: travnaté cesty na zemi, pískovec na písku, vypálená hlína na mese, štěrk na kameni a na štěrku, prkna přes vodu, takže pouštní vesnice dostane pískovcové ulice místo hliněné stezky a cesty už nemizí tam, kde půda není tráva. Kde se dvě cesty kříží, setkají se v nižším z obou sklonů, protože jen úroveň, které mohou dosáhnout obě, nezanechá mezi nimi schod.

Každá budova se usadí o jeden blok nad cestu, u které stojí, přičemž výška se čte z položené cesty nebo se odhadne z půdy, na kterou se cesta vyrovná, pokud ještě nebyla postavena, takže schody u prahu spočívají na povrchu cesty a dveře jsou za nimi. Budova, jejíž půdorys by pod kteroukoli částí potřeboval více než dva bloky navezené půdy, se tam nepostaví: posune se až o dvanáct bloků podél své cesty a hledá nejmělčí místo, a pokud žádné nenajde, vypadne úplně, takže vesnice na rozbité půdě vyjdou spíš řidší než posazené na špici. Prstenec kolem budovy je na svažité straně navýšený a na straně do kopce ubraný, o další blok mělčí o prstenec dál.

Farmy si ponechávají vlastní úroveň půdy z vanilly. Pouliční lampy stojí na úrovni cesty, kterou osvětlují, ne na krajnici vedle ní, s dosypanou půdou pod nimi, kde cesta vede nad okrajem, a vanilkové pochodňové sloupky jsou z rozvržení vynechány, protože je tyto nahrazují. Pod každou budovou se půda dosype k nejbližšímu pevnému povrchu ve stejném materiálu, na kterém spočívá, stěny a dveře se vyřezávají ze svahů, hlína se sundává ze střech a každý strom stojící ve struktuře se pokácí celý, jeho listí spolu s kmenem, zatímco každý list, který stále drží stojící větev, zůstane. Sídla a roztroušené prvky (chrámy, chýše, iglú) musí před umístěním splnit stejný standard rovné půdy.

Mění samotný terén při jeho vytváření, takže svět vygenerovaný s `terrainAdaptation` na `true` se liší od světa vygenerovaného s `false`, což je stejné varování, jaké nesou moderní verze, a je `false`, pokud ji balíček nenastaví na `true`.

### Podloží

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Nastavení                           | Typ                      | Výchozí                          | Co dělá                                                                                                                                                                                                                    |
| ----------------------------------- | ------------------------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                  | `false`                          | `true`: nahradí zubaté podloží na dně světa rovnými vrstvami. Jen nové chunky, pokud `flatBedrockRetrogen` není `true`. `false`: podloží zůstane zubaté                                                                    |
| `flatBedrockRetrogen`               | boolean                  | `false`                          | `true`: zploští podloží i v chuncích, které už existují. Každý chunk se zpracuje jednou a pamatuje si to, a nejde to vrátit zpět: původní vzor se nikam neukládá. `false`: chunky, které už existují, si podloží ponechají |
| `flatBedrockRetrogenKey`            | text                     | `0000`                           | Změň ho, aby byl každý chunk znovu způsobilý k zploštění. Existující chunky se dotkne jen při zapnutém `flatBedrockRetrogen`                                                                                               |
| `bedrockLayers`                     | celé číslo               | `1`                              | Kolik vrstev podloží zůstane                                                                                                                                                                                               |
| `flatBedrockRoof`                   | boolean                  | `false`                          | `true`: zploští i strop z podloží, kde ho dimenze má, třeba strop Netheru. `false`: strop z podloží zůstane zubatý                                                                                                         |
| `flatBedrockFiller`                 | blok                     | prázdný                          | Co nahradí odebrané podloží. Prázdná hodnota vybírá podle dimenze: kámen, netherová suť, enderit                                                                                                                           |
| `flatBedrockFillers`                | seznam `dimension=block` | výchozí hodnoty pro Nether a End | Výplň pro každou dimenzi, která přepíše `flatBedrockFiller` pro uvedené dimenze                                                                                                                                            |
| `flatBedrockDimensions`             | seznam celých čísel      | `0`, Overworld                   | Dimenze, ve kterých se zploštění provede. Prázdný seznam znamená všechny                                                                                                                                                   |
| `flatBedrockDimensionsAreBlacklist` | boolean                  | `false`                          | `true`: zplošťování vynechá uvedené dimenze. `false`: platí jen pro ně                                                                                                                                                     |
| `flatBedrockBiomes`                 | seznam názvů biomů       | žádné                            | Biomy, ve kterých se zploštění provede, podle zobrazovaného nebo registračního názvu, holé cesty nebo typu slovníku biomů `#`, v jakékoli velikosti písmen. Prázdné znamená všechny biomy                                  |
| `flatBedrockBiomeTypes`             | seznam typů ze slovníku  | žádné                            | Typy ze slovníku biomů, ve kterých se zploštění provede, vedle `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` a další                                                                                                   |
| `flatBedrockBiomesAreBlacklist`     | boolean                  | `false`                          | `true`: zplošťování vynechá uvedené biomy. `false`: platí jen pro ně                                                                                                                                                       |

`flatBedrock` nahradí zubatou vrstvu rovnými, podle dimenze a podle biomu, s výplňovým blokem podle tvé volby. `flatBedrockRetrogen` to provede i v chuncích, které už existují. Nelze to vrátit zpět, původní vzor se nikam nezaznamenává. `bedrockLayers` nastavuje, kolik vrstev zůstane, `flatBedrockRoof` upraví i strop, kde ho dimenze má, a `flatBedrockFiller` je to, co nahradí odebrané podloží; když zůstane prázdné, vybírá se podle dimenze, a `flatBedrockFillers` místo toho uvádí jednu pro každou dimenzi. Kterých dimenzí a biomů se to týká, určují `flatBedrockDimensions`, `flatBedrockBiomes` a `flatBedrockBiomeTypes`, přičemž `flatBedrockDimensionsAreBlacklist` a `flatBedrockBiomesAreBlacklist` mění tyto seznamy ve výjimky.

### Pomalé tikání ve vzdálenosti

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

Entity stojí server víc než cokoli jiného a většina z nich není nikde poblíž hráče. `slowDistantEntities` dává chunku, v jehož okruhu `slowDistance` bloků není žádný hráč, jeden tick z každých `slowRate`, takže to, co v něm je, se stále pohybuje, plave, hoří a mizí, jen pomaleji. Nic není nikdy ponecháno bez ticku.

| Klíč                  | Povinné | Hodnota                                       | Výchozí               | Co dělá                                                                                                                           |
| --------------------- | ------- | --------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | ne      | boolean                                       | `true`                | `true`: zpomaluje se vůbec cokoli. `false`: nezpomaluje se nic                                                                    |
| `slowedKinds`         | ne      | seznam z `items`, `experience`, `projectiles` | `{items, experience}` | Kterým druhům se dává méně ticků. Cokoli, co přemýšlí samo, se zpomaluje vždy jinak a zde se neuvádí. Stroje se nikdy nezpomalují |
| `slowDistance`        | ne      | celé číslo, 64 a více                         | `192`                 | Jak daleko od nejbližšího hráče musí chunk být, aby se zpomalil                                                                   |
| `slowRate`            | ne      | celé číslo, 1 až 20                           | `4`                   | Zpomalenému chunku se dává jeden tick z tolika. `1` nezpomalí nic                                                                 |
| `neverSlowed`         | ne      | seznam názvů entit                            | žádné                 | Nechají se na pokoji, bez ohledu na vzdálenost                                                                                    |
| `slowRecheck`         | ne      | celé číslo, 1 až 100                          | `20`                  | Jak často se vzdálenost k nejbližšímu hráči počítá znovu                                                                          |

Cokoli, co přemýšlí samo, tedy každý mob, zvíře, vesničan a golem, ať pochází z jakéhokoli módu, se chová jinak než zbytek a v `slowedKinds` se neuvádí vůbec. Nikdy nedostává méně ticků, protože hráč může sledovat, jak chodí. Místo toho tiká každý tick a je donucen přemýšlet méně často: ta část jeho mysli, která rozhoduje, co udělá dál, což je zároveň ta nákladná, se ptá jednou za `slowRate` místo každý třetí tick. Dál se pohybuje, padá, topí se, hoří a hledá cestu přesně jako jindy, jen méně často mění názor, dokud poblíž nikdo není. Není na tom nic k vidění, žádné cukání a žádné dohánění, a ten, k němuž hráč přijde, je zpět v obvyklém stavu dřív, než je vidět. Protože si toho nelze všimnout, nejde o volbu: děje se to všude, kde je zpomalování vůbec zapnuté.

To, co dostává méně ticků, stále stárne obvyklým tempem. Upuštěný předmět i kulička zkušeností nesou vlastní čítač, který určuje, kdy zmizí, a při ticku, který zpomalený chunk nezíská, se čítač přesto posune. Předmět tedy na zemi stále leží pět minut, ne dvacet. Snižuje se jen to, co dělá v každém ticku, nikdy to, jak dlouho vydrží.

Chunk, který je něčím záměrně držen načtený, se nikdy nezpomaluje, ať je jakkoli daleko. To jsou chunky, které drží chunk loader, a celý smysl jejich držení je v tom, že to, co je v nich, běží dál, takže farma ponechaná v provozu, zatímco majitel je jinde, pracuje tempem, pro které byla postavena. Chunky kolem spawnu světa takové nejsou, protože je nikdo nepožadoval, takže se zpomalují jako kdekoli jinde.

Celý chunk se zpomaluje nebo nezpomaluje společně, takže to, co je uvnitř, se stále chová, jak má: předměty dopadnou na stejnou hromadu, mob stále následuje toho vedle sebe. Každý hráč se počítá sám za sebe, takže ten, kdo je někde sám, má kolem sebe klidný prostor, ať je kdekoli. Cokoli osedlané, pojmenované, ochočené, uvázané na vodítku, svítící, chráněné před mizením, pod účinkem efektu nebo už pronásledující hráče se ponechá na pokoji, ať je jakkoli daleko, stejně jako všechny stroje. Platí to ve všech světech, včetně těch, které přidá mód.

### Sledování práce s chunky

*co dělá která skupina*

S `worldgenDebug` nastaveným na `true` řádek každých sto kol říká, jak svět tráví svou práci s chunky: kolik chunků bylo vytvořeno nově, kolik se jich muselo načíst zpět po uvolnění, kolik z nich přišlo z disku a ne z fronty, která ještě čeká na zápis, kolik souborů regionů bylo otevřeno a jak často byly všechny najednou zavřeny, a nejvíc držených chunků a nevyřízených zápisů v kterémkoli okamžiku. Slouží k zjištění, zda generování terénu stojí čas při generování, nebo při opětovném načítání téže půdy, takže se vyplatí ho nastavit na `true` před velkým předgenerováním a poté ho nastavit na `false`.

Následují tři další řádky: jeden pro zápis chunků zpět do úložiště, jeden pro jejich osvětlení a jeden, který rozděluje tvorbu samotné krajiny na půdu, výzdobu, kterou na ni přidává hra, a výzdobu, kterou přidává každý mód, přičemž pět nejhorších je pojmenováno. Pomalý svět se tak dá číst jako čtyři oddělené náklady místo jednoho a zodpovědný mód je pojmenován místo hádání.

### Tvorba terénu předem

*co dělá která skupina*

Je dost velká na vlastní sekci, viz [Předgenerování](07-generating-the-world.md#předgenerování).

### Bloky čekající na řadu

*co dělá která skupina*

Rozlévání vody, chladnutí lávy a růst plodin jsou všechno bloky, které chvíli čekají, než něco udělají, a hra je drží všechny v jedné haldě. Při každém zápisu chunku prochází celou tuto haldu od začátku do konce a hledá těch pár, které mu patří, takže čím víc jich svět má, tím pomalejší je každý zápis, ať má zapisovaný chunk nějaké, nebo žádné. Třídí se podle toho, ve kterém chunku leží, a třídění se zahodí a provede znovu ve chvíli, kdy se halda změní nebo kolo pokročí, takže zápis chunku se dívá jen na hrstku těch, které se ho týkají.

### Zvětšování prostoru pro bloky v chunku

*co dělá která skupina*

Chunk se drží v řezech a každý řez má seznam druhů bloků, které obsahuje, začínající s místem pro šestnáct. Překročení šestnácti znamená vytvořit větší seznam a překopírovat do něj všech čtyři tisíce bloků řezu, pak znovu při třiceti dvou a znovu při šedesáti čtyřech. Půda s několika druhy kamene a rudy překročí všechny tyto meze, takže se kvůli trošce místa kopíruje čtyřikrát. Nyní se při prvním vyčerpání místa přejde rovnou na největší z těchto velikostí, což je jedno kopírování místo čtyř a stojí to pár kilobajtů na řez, který se stejně za okamžik využije.

### Příprava chunků k zápisu

*co dělá která skupina*

Než lze chunk zapsat, převede se do podoby, která jde na disk, což znamená projít každý z jeho bloků a vyhledat ho v tabulce podle názvu. Půda přichází v dlouhých řadách téhož, takže se stejné vyhledání provádí tisíckrát pro tentýž kámen, a odpověď na poslední se prostě uchová a použije znovu, když je další blok stejný. Nedá se to vypnout, protože není co zvažovat: odpověď je v obou případech stejná.

### Zapisování chunků

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Nastavení          | Typ                | Výchozí | Co dělá                                                                                                                                                                                    |
| ------------------ | ------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hurryWritesAbove` | celé číslo, chunky | `100`   | Kolik hotových chunků může čekat na zápis, než zapisovač přestane po každém odpočívat setinu sekundy a bude prostě zapisovat co nejrychleji. `0` ho nechá odpočívat vždy, jako to dělá hra |

Hra zapisuje hotové chunky ve vlastním vlákně, jeden po druhém, a po každém odpočívá setinu sekundy. To ji drží na zhruba stu chunků za sekundu bez ohledu na to, jak rychlý disk je, což stačí, dokud někdo hraje, a zdaleka ne při hromadné tvorbě terénu, takže se nezapsané chunky hromadí v paměti. `hurryWritesAbove` říká, kolik jich smí čekat, než přestane odpočívat a bude prostě zapisovat co nejrychleji. Výchozí je `100`, což odpovídá bodu, ve kterém hra sama začne brzdit generování; `0` ho nechá odpočívat vždy, jako to dělá hra. Dokud je počet čekajících malý, nic se nemění, což je každý běžný okamžik hry.

Při každém běhu úklidu se zapíše řádek, který říká, který zametač běžel, jak dlouho to trvalo, co bylo drženo před a po a kolik místa měla hra v tu chvíli. Pokud se toto místo změní, je to uvedeno, protože právě zvětšování místa způsobuje nejdelší z těchto pauz: hra spuštěná s menším místem, než nakonec potřebuje, se zastaví, aby ho zvětšila, opakovaně, v okamžicích, které nemají nic společného s tím, co dělá. Spuštění s tolika místa, kolik smí, tomu úplně zabrání.

Poslední řádek říká, kolik pracovního odpadu bylo od posledního pohledu zahozeno, jak dlouho trval jeho úklid a kolik to bylo průchodů a kolik z povoleného místa hra právě drží. Tvorba terénu ze své podstaty zahazuje velké množství, protože se každý chunk před zápisem převádí na nová pole, a ten úklid probíhá mezi koly, ne během nich, takže se projeví jako škytnutí, a ne jako čas v některém z výše uvedených počtů.

### Spawn chunky

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Nastavení          | Typ                       | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                   |
| ------------------ | ------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | celé číslo, bloky         | `128`   | Jak daleko od spawnu světa, v blocích, se chunky drží načtené, ať tam někdo je, nebo ne. B bloků drží `r = (B + 8) / 16` chunků na každou stranu od spawn chunku, celkem `(2r+1)²`, a svět při startu připraví `(2r+9)²` chunků kolem něj. `128` je to, co dělá hra, s 289 drženými a 625 připravenými, a `0` nedrží ani nepřipraví žádný |
| `spawnChunkRadii`  | seznam `dimension=blocks` | žádné   | Poloměr pro jednu dimenzi zvlášť, který přepíše `spawnChunkRadius` pro uvedené dimenze                                                                                                                                                                                                                                                    |

Hra drží chunky kolem spawnu světa načtené, ať tam někdo je, nebo ne, aby měly módy místo, které vždy tiká. Je to 128 bloků na každou stranu, zhruba 289 chunků, a ve hře se to nedá upravit. `spawnChunkRadius` tuto vzdálenost nastavuje. `128` je to, co dělá hra, a je výchozí; menší číslo drží menší kotvu a `0` nedrží vůbec žádnou, takže se oblast spawnu uvolní jako kdekoli jinde. `spawnChunkRadii` nastavuje poloměr pro jednu dimenzi zvlášť, zapsaný jako `dimension=blocks`, jeden na řádek, a přepíše `spawnChunkRadius` pro uvedené dimenze.

Spawn drží jen dimenze, která byla zaregistrována, aby ho držela, což je ve hře samotné jen Overworld; Nether a End ho nikdy nedržely, takže jejich nastavení nic nezmění. Dimenze, kterou přidá mód, ho drží jen tehdy, pokud o to mód požádal, a mód, který tak učinil, často nese druhých 289 chunků, které balíček nikdy nechtěl. Zda svět zůstává načtený vůbec, je samostatná věc, které se toto nedotýká: dimenze, kterou mód označil jako stále načtenou, zůstává načtená i při `0`, jen přestane držet chunky. Většina módů, které používají spawn jako kotvu, chce, aby tam něco bylo, ne 289 chunků, takže malé číslo je obvykle udrží v chodu, zatímco `0` ne.

### Prázdný svět

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Nastavení                         | Typ                 | Výchozí           | Co dělá                                                                                                                                                                         |
| --------------------------------- | ------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean             | `false`           | `true`: vygeneruje prázdný svět s plošinou v místě spawnu a zastaví tam moby, zvířata, struktury i vše, co by tam jinak vygeneroval mód. `false`: svět se generuje jako obvykle |
| `voidPlatformBlock`               | blok                | `minecraft:stone` | Z čeho je plošina vyrobena                                                                                                                                                      |
| `voidPlatformSize`                | celé číslo, bloky   | `9`               | Jak je plošina široká, zaokrouhleno dolů na liché číslo, aby byla vystředěná na spawn                                                                                           |
| `voidPlatformHeight`              | celé číslo          | `64`              | Jak vysoko nad dnem světa plošina leží                                                                                                                                          |
| `voidWorldDimensions`             | seznam celých čísel | `0`, Overworld    | Které dimenze se vyprázdní. Plošinu dostane jen Overworld                                                                                                                       |
| `voidWorldDimensionsAreBlacklist` | boolean             | `false`           | `true`: uvedené dimenze zůstanou nedotčené. `false`: jen uvedené dimenze se stanou prázdnými                                                                                    |

`voidWorld` vygeneruje prázdný svět s plošinou v místě spawnu a zastaví tam moby, zvířata, struktury i vše, co by tam jinak vygeneroval mód. Blok, velikost a výšku plošiny určují `voidPlatformBlock`, `voidPlatformSize` a `voidPlatformHeight`; velikost se zaokrouhlí dolů na lichý počet bloků, aby byla plošina vystředěná na spawn. `voidWorldDimensions` volí, které světy se vyprázdní, ve výchozím stavu jen Overworld, a `voidWorldDimensionsAreBlacklist` z tohoto seznamu udělá dimenze, které se mají nechat na pokoji. Nether a End se vyprázdní stejně jako Overworld, ať jde o ty, které tato verze staví, nebo o ty, kterými je nahradil mód. Plošinu dostane jen Overworld, takže cestu do vyprázdněného Netheru nebo Endu musí zajistit balíček sám. Vyprázdněný End nemá ani draka, ani krystaly, ani fontánu z podloží, protože souboj, který je staví, se nespustí.

### Drak

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Nastavení     | Typ     | Výchozí | Co dělá                                                                                                                                                                                                 |
| ------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`  | `true`: to celé se vůbec děje: drak, jeho lišta, krystaly, fontána, na které stojí, a znovuzrození, které hráč spustí pomocí end krystalů. Patří do skupiny `structures`. `false`: nic z toho se neděje |

`dragonFight` patří do skupiny `structures` a rozhoduje, zda se to celé vůbec děje: drak, jeho lišta, krystaly, fontána, na které stojí, a znovuzrození, které hráč spustí pomocí end krystalů. Vyprázdněný End ho vynechá, pokud ho balíček nepožaduje, a běžný End ho má, pokud balíček neřekne jinak, takže se vyplatí nastavit `dragonFight` oběma směry.

### Terén

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Nastavení                       | Typ               | Výchozí                          | Co dělá                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------- | ----------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | řetězec           | prázdný                          | Typ světa, ve kterém se vytvoří každý nový svět, ať bylo na obrazovce, kde vznikl, zvoleno cokoli: `default`, `largebiomes`, `amplified`, `customized` nebo typ přidaný módem. Dedikovaný server ho zapíše do `server.properties` jako `level-type` před načtením světů, pokud `level-type` již neuvádí jednu z `worldTypeExceptions`. Prázdná hodnota nechá volbu na tom, kdo svět vytváří |
| `worldTypeExceptions`           | seznam typů světa | `flat`, `debug_all_block_states` | Volby, které `worldType` ponechá platné                                                                                                                                                                                                                                                                                                                                                     |
| `worldSeed`                     | řetězec           | prázdný                          | Seed, ve kterém se vytvoří každý nový svět, zapsaný tak, jak by se napsal: číslo se použije tak, jak je, a cokoli jiného se na něj převede stejně jako ve hře. Dedikovaný server ho zapíše do `server.properties` jako `level-seed` před načtením světů                                                                                                                                     |
| `terrainWorldTypes`             | seznam typů světa | žádné                            | Kterým typům světa se nastavení terénu vůbec předává. Prázdný seznam znamená všechny                                                                                                                                                                                                                                                                                                        |
| `terrainWorldTypesAreBlacklist` | boolean           | `false`                          | `true`: uvedené typy světa jsou ty, které se nechají na pokoji. `false`: platí jen pro uvedené typy světa                                                                                                                                                                                                                                                                                   |

`worldType` rozhoduje, jaký druh světa nový svět je, ať bylo na obrazovce, kde vznikl, zvoleno cokoli: `default`, `largebiomes`, `amplified`, `customized` nebo typ přidaný módem, například `biomesop` či `realistic`. Balíček postavený kolem jednoho typu světa ho zde uvede a každý nový svět se vytvoří tímto způsobem. Prázdná hodnota, která je výchozí, nechává volbu na tom, kdo svět vytváří. Už existující svět si ponechá typ, se kterým vznikl, a název, který nic neposkytuje, se zaloguje a ignoruje. `worldTypeExceptions` uvádí volby, které zůstanou platné, nejprve plochý svět a ladicí svět, protože balíček, který chce jeden typ světa, jen zřídka míní vzít svět typu Dokonalá rovina někomu, kdo testuje, a ten, kdo svět vytváří, se po vstupu do něj jednou dozví v chatu, že balíček zvolil jeho typ. O té zprávě rozhoduje pomocí `tellWorldType` konfigurační soubor, ne balíček, takže ji hráč může vypnout sám pro sebe a žádný balíček ji nemůže zapnout zpět. Nastavení, se kterými byl svět vytvořen, se při změně typu zahodí, protože byla napsána pro typ, který byl zvolen.

`worldSeed` určuje seed, ve kterém se vytvoří každý nový svět, ať bylo na obrazovce, kde vznikl, napsáno cokoli. Zapisuje se stejně, jako by se napsal: číslo se použije tak, jak je, a cokoli jiného se převede na číslo tak, jak hra převádí slovo na číslo, takže `Hollow Ridge` i `-4172144997902289642` jsou povolené a vždy dají stejný svět. Prázdná hodnota, která je výchozí, nechává volbu na tom, kdo svět vytváří. Už existující svět si ponechá seed, se kterým vznikl, takže toto vždy rozhoduje jen o tom, co dostane nový. Balíček postavený kolem jedné mapy zde uvede její seed a každý svět vytvořený s tímto balíčkem je ta mapa.

`generatorOptions` tvaruje samotný Overworld, hladinu moře, lávové oceány a každý šum terénu, ve stejném formátu, jaký zapisuje typ světa customized. Použije se na svět při jeho vytvoření a nikdy poté, takže už existující svět zůstane přesně takový, jaký byl. Svět, který už nese vlastní volby, si je ponechá a log uvede řetězec, který byl použit. Dedikovaný server je zapíše do `server.properties` jako `generator-settings` před načtením světů.

Typu světa, který nese vlastní nastavení a nikdy se nedívá na nastavení světa, jako je realistický typ z Quarku, se nastavení balíčku sloučí s jeho vlastním, takže tvar, pro který byl postaven, zůstane, pokud balíček nepožaduje něco jiného.

`terrainWorldTypes` uvádí typy světa, kterým se nastavení vůbec předávají, `default`, `customized`, `biomesop`, `realistic` a tak dále, a `terrainWorldTypesAreBlacklist` z toho udělá seznam těch, které se mají nechat na pokoji. Prázdná hodnota, která je výchozí, znamená všechny typy světa. Balíček, který tvaruje běžný svět, ale chce typ světa z módu ponechat přesně tak, jak ho mód vytvořil, ho zde uvede a je hotov: nic se nesloučí, nic se nepředá a vlastní obrazovka přizpůsobení módu zůstane otevřená. Názvy se porovnávají s typem světa, se kterým byl svět vytvořen, takže uvedení takového, který zde nic neposkytuje, prostě nikdy nesouhlasí a nic nestojí.

Vše níže o Biomes O' Plenty se děje jen tehdy, když je tento mód nainstalován, protože práci dělá kompatibilita, která se načítá jen v jeho přítomnosti. Bez něj neexistuje typ světa `biomesop`, který by šlo vybrat, a balíčku, který nějaký uvede, zůstane ten typ světa, se kterým byl svět skutečně vytvořen.

Ve světě Biomes O' Plenty se stejná nastavení převedou na slova, která tento mód čte, takže balíček nepotřebuje druhou kopii. `biomeSize` se změní na jednu z jeho pěti velikostí, nastavení šumu a měřítka projdou tak, jak jsou, a vše, co nikdy nečte, se vynechá s řádkem v logu, který to říká. Tento mód čte mnohem méně než typ světa customized a ze svého nastavení nikdy nečte hladinu moře, jeskyně, jezera ani přepínače struktur, takže se mu předávají přímo a balíček je nastavuje stejně jako pro jakýkoli jiný svět.

Dvě věci si určuje sám. Řeky vycházejí z jeho vlastních vrstev a nemají žádné nastavení, takže `riverSize` tam nic neznamená. A kde skutečně leží oceány, hory a regiony, určují rovněž jeho vrstvy, dosažitelné jen přes `landScheme`, `tempScheme`, `rainScheme` a `biomeSize`, takže balíček tvaruje tento svět v pojmech onoho módu, ne typu světa customized. Svět z jediného biomu si balíček stále může vytvořit: zablokuj všechny biomy a jeden požadovaný uveď jako `default` šablony, což funguje na jeho typu světa stejně jako na jakémkoli jiném.

Vše ostatní, co balíček dělá, tedy blokování biomů a rud, nahrazování bloků, plochá podloží, umisťování struktur a vlastní worldgen, nikdy neprocházelo tímto řetězcem a funguje stejně na jakémkoli typu světa.

#### Klíče generatorOptions

*každý klíč a jeho výchozí hodnota*

`generatorOptions` pro Overworld je objekt JSON zapsaný jako řetězec s escapováním. Klíč, který vynechá, si ponechá zde uvedenou výchozí hodnotu. Platí pro typ terénu `overworld` u dimenze a pro typ světa `customized`; předvolba superplochého světa si ponechává vlastní formát, který tato tabulka nepokrývá.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Stejné klíče zapsané jako obyčejný JSON, každý s výchozí hodnotou:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Klíč                      | Typ             | Výchozí   | Co dělá                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------- | --------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `coordinateScale`         | desetinné číslo | `684.412` | Vodorovné měřítko hlavního šumu terénu                                                                                                                                                                                                                                                                                                                       |
| `heightScale`             | desetinné číslo | `684.412` | Svislé měřítko hlavního šumu terénu                                                                                                                                                                                                                                                                                                                          |
| `upperLimitScale`         | desetinné číslo | `512.0`   | Měřítko šumu, který terén shora omezuje                                                                                                                                                                                                                                                                                                                      |
| `lowerLimitScale`         | desetinné číslo | `512.0`   | Měřítko šumu, který terén zdola vymezuje                                                                                                                                                                                                                                                                                                                     |
| `depthNoiseScaleX`        | desetinné číslo | `200.0`   | Měřítko šumu hloubky podél osy x                                                                                                                                                                                                                                                                                                                             |
| `depthNoiseScaleZ`        | desetinné číslo | `200.0`   | Měřítko šumu hloubky podél osy z                                                                                                                                                                                                                                                                                                                             |
| `depthNoiseScaleExponent` | desetinné číslo | `0.5`     | Bez účinku: šum hloubky hry ho ignoruje, takže jeho změna nic nezmění. Zůstává zachován, aby se upravený řetězec světa, který ho obsahuje, četl tak, jak je napsán                                                                                                                                                                                           |
| `mainNoiseScaleX`         | desetinné číslo | `80.0`    | Jak moc je hlavní šum natažen podél osy x                                                                                                                                                                                                                                                                                                                    |
| `mainNoiseScaleY`         | desetinné číslo | `160.0`   | Jak moc je hlavní šum natažen podél osy y                                                                                                                                                                                                                                                                                                                    |
| `mainNoiseScaleZ`         | desetinné číslo | `80.0`    | Jak moc je hlavní šum natažen podél osy z                                                                                                                                                                                                                                                                                                                    |
| `baseSize`                | desetinné číslo | `8.5`     | Základní výška terénu                                                                                                                                                                                                                                                                                                                                        |
| `stretchY`                | desetinné číslo | `12.0`    | Jak moc je terén natažen svisle                                                                                                                                                                                                                                                                                                                              |
| `seaLevel`                | celé číslo      | `63`      | Úroveň y, do které oceány sahají                                                                                                                                                                                                                                                                                                                             |
| `useLavaOceans`           | boolean         | `false`   | `true`: naplní oceány lávou místo vody. `false`: oceány se plní vodou                                                                                                                                                                                                                                                                                        |
| `oceanFluid`              | řetězec         | prázdné   | Tekutina, z níž jsou oceány, řeky a výplň pod hladinou moře: libovolné id tekutiny, třeba `minecraft:lava` nebo tekutina z balíčku jako `mypack:molten_ruby`; musí mít blok. Prázdné znamená vodu, nebo lávu, když je `useLavaOceans` pravdivé; tento klíč má přednost před `useLavaOceans`. Nenačtená tekutina se zapíše do logu a rozhodne `useLavaOceans` |
| `useWaterLakes`           | boolean         | `true`    | `true`: generují se vodní jezera. `false`: negenerují se                                                                                                                                                                                                                                                                                                     |
| `waterLakeChance`         | celé číslo      | `4`       | Šance na vodní jezero, jedna z tolika; vyšší je vzácnější                                                                                                                                                                                                                                                                                                    |
| `useLavaLakes`            | boolean         | `true`    | `true`: generují se lávová jezera. `false`: negenerují se                                                                                                                                                                                                                                                                                                    |
| `lavaLakeChance`          | celé číslo      | `80`      | Šance na lávové jezero, jedna z tolika; vyšší je vzácnější                                                                                                                                                                                                                                                                                                   |
| `useCaves`                | boolean         | `true`    | `true`: generují se jeskyně. `false`: negenerují se                                                                                                                                                                                                                                                                                                          |
| `useRavines`              | boolean         | `true`    | `true`: generují se rokle. `false`: negenerují se                                                                                                                                                                                                                                                                                                            |
| `useDungeons`             | boolean         | `true`    | `true`: generují se kobky. `false`: negenerují se                                                                                                                                                                                                                                                                                                            |
| `dungeonChance`           | celé číslo      | `8`       | Pokusů o kobku na chunk                                                                                                                                                                                                                                                                                                                                      |
| `useStrongholds`          | boolean         | `true`    | `true`: generují se pevnosti. `false`: negenerují se                                                                                                                                                                                                                                                                                                         |
| `useVillages`             | boolean         | `true`    | `true`: generují se vesnice. `false`: negenerují se                                                                                                                                                                                                                                                                                                          |
| `useMineShafts`           | boolean         | `true`    | `true`: generují se doly. `false`: negenerují se                                                                                                                                                                                                                                                                                                             |
| `useTemples`              | boolean         | `true`    | `true`: generují se chrámy, iglú a chýše čarodějnic. `false`: negenerují se                                                                                                                                                                                                                                                                                  |
| `useMonuments`            | boolean         | `true`    | `true`: generují se oceánské monumenty. `false`: negenerují se                                                                                                                                                                                                                                                                                               |
| `useMansions`             | boolean         | `true`    | `true`: generují se lesní sídla. `false`: negenerují se                                                                                                                                                                                                                                                                                                      |
| `biomeDepthWeight`        | desetinné číslo | `1.0`     | Váha základní výšky každého biomu                                                                                                                                                                                                                                                                                                                            |
| `biomeDepthOffset`        | desetinné číslo | `0.0`     | Posun přičtený k základní výšce každého biomu                                                                                                                                                                                                                                                                                                                |
| `biomeScaleWeight`        | desetinné číslo | `1.0`     | Váha vlastního kolísání výšky každého biomu                                                                                                                                                                                                                                                                                                                  |
| `biomeScaleOffset`        | desetinné číslo | `0.0`     | Posun přičtený ke kolísání výšky každého biomu                                                                                                                                                                                                                                                                                                               |
| `fixedBiome`              | celé číslo      | `-1`      | Číselné id biomu, které dostane každý sloupec; -1 znamená žádný                                                                                                                                                                                                                                                                                              |
| `biomeSize`               | celé číslo      | `4`       | Velikost biomu v krocích zvětšení, normálně 4 a 6 pro velké biomy                                                                                                                                                                                                                                                                                            |
| `riverSize`               | celé číslo      | `4`       | Velikost řek v krocích zvětšení                                                                                                                                                                                                                                                                                                                              |
| `dirtSize`                | celé číslo      | `33`      | Hlína: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                               |
| `dirtCount`               | celé číslo      | `10`      | Hlína: žíl na chunk                                                                                                                                                                                                                                                                                                                                          |
| `dirtMinHeight`           | celé číslo      | `0`       | Hlína: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                     |
| `dirtMaxHeight`           | celé číslo      | `256`     | Hlína: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                     |
| `gravelSize`              | celé číslo      | `33`      | Štěrk: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                               |
| `gravelCount`             | celé číslo      | `8`       | Štěrk: žíl na chunk                                                                                                                                                                                                                                                                                                                                          |
| `gravelMinHeight`         | celé číslo      | `0`       | Štěrk: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                     |
| `gravelMaxHeight`         | celé číslo      | `256`     | Štěrk: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                     |
| `graniteSize`             | celé číslo      | `33`      | Žula: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                                |
| `graniteCount`            | celé číslo      | `10`      | Žula: žíl na chunk                                                                                                                                                                                                                                                                                                                                           |
| `graniteMinHeight`        | celé číslo      | `0`       | Žula: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                      |
| `graniteMaxHeight`        | celé číslo      | `80`      | Žula: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                      |
| `dioriteSize`             | celé číslo      | `33`      | Diorit: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                              |
| `dioriteCount`            | celé číslo      | `10`      | Diorit: žíl na chunk                                                                                                                                                                                                                                                                                                                                         |
| `dioriteMinHeight`        | celé číslo      | `0`       | Diorit: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                    |
| `dioriteMaxHeight`        | celé číslo      | `80`      | Diorit: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                    |
| `andesiteSize`            | celé číslo      | `33`      | Andezit: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                             |
| `andesiteCount`           | celé číslo      | `10`      | Andezit: žíl na chunk                                                                                                                                                                                                                                                                                                                                        |
| `andesiteMinHeight`       | celé číslo      | `0`       | Andezit: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                   |
| `andesiteMaxHeight`       | celé číslo      | `80`      | Andezit: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                   |
| `coalSize`                | celé číslo      | `17`      | Uhlí: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                                |
| `coalCount`               | celé číslo      | `20`      | Uhlí: žíl na chunk                                                                                                                                                                                                                                                                                                                                           |
| `coalMinHeight`           | celé číslo      | `0`       | Uhlí: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                      |
| `coalMaxHeight`           | celé číslo      | `128`     | Uhlí: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                      |
| `ironSize`                | celé číslo      | `9`       | Železo: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                              |
| `ironCount`               | celé číslo      | `20`      | Železo: žíl na chunk                                                                                                                                                                                                                                                                                                                                         |
| `ironMinHeight`           | celé číslo      | `0`       | Železo: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                    |
| `ironMaxHeight`           | celé číslo      | `64`      | Železo: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                    |
| `goldSize`                | celé číslo      | `9`       | Zlato: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                               |
| `goldCount`               | celé číslo      | `2`       | Zlato: žíl na chunk                                                                                                                                                                                                                                                                                                                                          |
| `goldMinHeight`           | celé číslo      | `0`       | Zlato: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                     |
| `goldMaxHeight`           | celé číslo      | `32`      | Zlato: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                     |
| `redstoneSize`            | celé číslo      | `8`       | Redstone: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                            |
| `redstoneCount`           | celé číslo      | `8`       | Redstone: žíl na chunk                                                                                                                                                                                                                                                                                                                                       |
| `redstoneMinHeight`       | celé číslo      | `0`       | Redstone: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                  |
| `redstoneMaxHeight`       | celé číslo      | `16`      | Redstone: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                  |
| `diamondSize`             | celé číslo      | `8`       | Diamant: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                             |
| `diamondCount`            | celé číslo      | `1`       | Diamant: žíl na chunk                                                                                                                                                                                                                                                                                                                                        |
| `diamondMinHeight`        | celé číslo      | `0`       | Diamant: nejnižší úroveň y                                                                                                                                                                                                                                                                                                                                   |
| `diamondMaxHeight`        | celé číslo      | `16`      | Diamant: nejvyšší úroveň y                                                                                                                                                                                                                                                                                                                                   |
| `lapisSize`               | celé číslo      | `7`       | Lazurit: velikost žíly v blocích                                                                                                                                                                                                                                                                                                                             |
| `lapisCount`              | celé číslo      | `1`       | Lazurit: žíl na chunk                                                                                                                                                                                                                                                                                                                                        |
| `lapisCenterHeight`       | celé číslo      | `16`      | Úroveň y, na kterou se žíly lazuritu soustředí                                                                                                                                                                                                                                                                                                               |
| `lapisSpread`             | celé číslo      | `16`      | Jak daleko nad a pod středem se žíly lazuritu rozptylují                                                                                                                                                                                                                                                                                                     |

### Server

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` rozhoduje o této skupině: řádcích `server.properties`, které smí balíček nastavit, s herním režimem, obtížností a příkazy ve světě otevřeném do LAN. Na dedikovaném serveru se každá hodnota, kterou zde balíček nastaví, zapíše při startu serveru do `server.properties`, takže soubor uvádí, co platí, a ty, které server už přečetl, se nastaví i na něm. Svět pro jednoho hráče přebírá to, co má integrovaný server, jak říká každý řádek. Prázdná hodnota, nebo `-1` u čísla, ponechá hodnotu samotného serveru, a když je `control.server` na `off`, zůstane každý řádek tak, jak ho server má.

| Nastavení              | Typ                                                              | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------- | ---------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` nebo `spectator` | prázdný | Režim, ve kterém se spustí každý nový svět, použitý jen při vytvoření ve hře pro jednoho hráče. Dedikovaný server nastaví každý svět při každém startu na režim ze `server.properties`, takže tam se režim balíčku zapíše do `server.properties` (`gamemode` a `hardcore`) před načtením světů. `hardcore` je survival plus příznak hardcore platný pro celé uložení a `creative` zároveň povolí cheaty |
| `worldLanCommands`     | boolean                                                          | `true`  | `true`: hráč, který otevře svět pro jednoho hráče do LAN, smí povolit příkazy pro všechny, kdo se připojí. `false` zašedí tlačítko Povolit cheaty na obrazovce Otevřít do LAN a drží ho na `false` a svět se otevře bez příkazů, ať se o ně žádá jakkoli, včetně `/publish`                                                                                                                             |
| `worldDifficulty`      | seznam                                                           | žádné   | Zamkne obtížnost na `peaceful`, `easy`, `normal` nebo `hard`. Samotná obtížnost platí pro každou dimenzi a řádek `dimension=difficulty` ji pro tu jednu přepíše. Dedikovaný server zapíše obtížnost Overworldu do `server.properties` jako `difficulty`                                                                                                                                                 |
| `worldForceGameMode`   | boolean                                                          | prázdný | `true`: hráč, který se připojí, je pokaždé vrácen do herního režimu serveru, řádek `force-gamemode`. Přebírá ho i svět pro jednoho hráče otevřený do LAN. `false`: připojující se hráč se do herního režimu serveru nevrací                                                                                                                                                                             |
| `worldPvp`             | boolean                                                          | prázdný | `true`: hráči si mohou ublížit, řádek `pvp`. Přebírá to i svět pro jednoho hráče. `false`: nemohou                                                                                                                                                                                                                                                                                                      |
| `worldFlight`          | boolean                                                          | prázdný | `true`: hráč, který ve survivalu létá, je ponechán na pokoji místo vyhození, řádek `allow-flight`. Přebírá ho i svět pro jednoho hráče. `false`: hráč, který ve survivalu létá, je vyhozen                                                                                                                                                                                                              |
| `worldSpawnProtection` | celé číslo, -1 nebo více                                         | `-1`    | V kolika blocích kolem spawnu smějí stavět jen operátoři, řádek `spawn-protection`, 0 znamená žádná. Spawn chrání jen dedikovaný server                                                                                                                                                                                                                                                                 |
| `worldNether`          | boolean                                                          | prázdný | `true`: lze vstoupit do Netheru, řádek `allow-nether`. `false` ho zavře i ve světě pro jednoho hráče                                                                                                                                                                                                                                                                                                    |
| `worldCommandBlocks`   | boolean                                                          | prázdný | `true`: příkazové bloky běží, řádek `enable-command-block`. Svět pro jednoho hráče je spouští už teď a `false` je tam vypne také                                                                                                                                                                                                                                                                        |
| `worldIdleTimeout`     | celé číslo, -1 nebo více                                         | `-1`    | Kolik minut smí hráč nečinně stát, než je vyhozen, řádek `player-idle-timeout`, 0 znamená nikdy. Přebírá ho i svět pro jednoho hráče                                                                                                                                                                                                                                                                    |
| `worldMotd`            | text                                                             | prázdný | Řádek zobrazený pod názvem serveru v seznamu serverů, řádek `motd`. Svět pro jednoho hráče otevřený do LAN ho zobrazí místo majitele a názvu světa                                                                                                                                                                                                                                                      |
| `worldMaxSize`         | celé číslo, -1 až 29999984                                       | `-1`    | Nejdále, v blocích od středu, kam smí hranice světa kdy sahat, řádek `max-world-size`. Přebírá ho i svět pro jednoho hráče                                                                                                                                                                                                                                                                              |
| `worldStructures`      | boolean                                                          | prázdný | `true`: nový svět generuje struktury, řádek `generate-structures` a volba Generovat struktury na obrazovce světa. Použije se na svět jen při jeho vytvoření. `false`: nový svět negeneruje žádné struktury                                                                                                                                                                                              |
| `worldSpawnMonsters`   | boolean                                                          | prázdný | `true`: spawnují se nepřátelští mobové, řádek `spawn-monsters`. `false` je zastaví i ve světě pro jednoho hráče                                                                                                                                                                                                                                                                                         |
| `worldSpawnAnimals`    | boolean                                                          | prázdný | `true`: spawnují se zvířata, řádek `spawn-animals`. `false` je zastaví i ve světě pro jednoho hráče                                                                                                                                                                                                                                                                                                     |
| `worldSpawnNpcs`       | boolean                                                          | prázdný | `true`: spawnují se vesničané, řádek `spawn-npcs`. `false` je zastaví i ve světě pro jednoho hráče                                                                                                                                                                                                                                                                                                      |
| `worldViewDistance`    | celé číslo, -1 až 32                                             | `-1`    | Do kolika chunků dedikovaný server posílá svět každému hráči, řádek `view-distance`. Svět pro jednoho hráče se místo toho řídí vykreslovací vzdáleností                                                                                                                                                                                                                                                 |
| `worldBuildHeight`     | celé číslo, -1 až 256                                            | `-1`    | Nejvyšší y, na které smí být blok položen, řádek `max-build-height`, zaokrouhleno na násobek 16 mezi 64 a 256. Přebírá ho i svět pro jednoho hráče                                                                                                                                                                                                                                                      |

**`worldGameMode`** (skupina `server`): `survival`, `hardcore`, `creative`, `adventure` nebo `spectator`. Použije se jen při vytvoření světa; existující světy zůstanou nedotčeny a pozdější změna režimu se nechává být. `hardcore` je survival plus vanilkový příznak hardcore platný pro celé uložení; `creative` zároveň povolí cheaty, jako by to udělalo zaškrtávací políčko na obrazovce vytvoření. Obrazovka vytvoření se otevře s předvybraným režimem (a seedem balíčku); hráč ho tam může změnit, ale balíček ho při vytvoření nastaví zpět. `adventure` a `spectator` se na této obrazovce nenabízejí a použijí se při vytvoření světa.

**`worldLanCommands`** (skupina `server`): `true` (výchozí) nechá obrazovku Otevřít do LAN tak, jak ji má vanilla. `false` zašedí její tlačítko Povolit cheaty a drží ho na `false`, takže hráč, který otevírá svět do LAN, nemůže dát příkazy všem, kdo se připojí. Svět se otevře bez příkazů i na straně serveru, ať se o ně žádá čímkoli, včetně `/publish`. Řídí jen otevření do LAN; dedikovaného serveru se to netýká.

**`worldDifficulty`** (skupina `server`): `peaceful`, `easy`, `normal` nebo `hard`. Samotná hodnota platí pro každou dimenzi; řádky `dimension=difficulty` (`-1=hard`) ji přepíšou pro jednotlivou dimenzi. Zámek platí i proti nabídce pauzy. Prázdná hodnota (výchozí) nechává obtížnost na hráči.

### Logování

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Nastavení              | Typ     | Výchozí | Co dělá                                                                                                             |
| ---------------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | boolean | `true`  | `true`: zapíše do logu, kdy je poprvé odmítnut každý mód a typ rudy. `false`: nic se nezapisuje                     |
| `logBlockedBiomes`     | boolean | `true`  | `true`: zapíše do logu počet zablokovaných biomů za mód. `false`: nic se nezapisuje                                 |
| `logBlockedGenerators` | boolean | `true`  | `true`: zaloguje při prvním zablokování každého módu a generátoru. `false`: nic se nezaloguje                       |
| `logBlockedRecipes`    | boolean | `true`  | `true`: zapíše do logu počet zablokovaných receptů podle módu. `false`: nic se nezapíše                             |
| `logBlockReplacements` | boolean | `true`  | `true`: zapíše do logu, kdy se poprvé provede každá náhrada, a součet, když svět dožene. `false`: nic se nezapisuje |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` a `logBlockReplacements` každé loguje první odmítnutí čehokoli, takže vidíš, co pravidlo blokování skutečně zachytilo, a nemusíš hádat podle toho, co chybí. Jsou to první věci, které nastavit na `true`, když se zdá, že pravidlo nedělá nic, nebo dělá příliš mnoho.

Operátoři se dozvědí v chatu, když balíček zaloguje chyby. Konfigurace modu je může informovat i o varováních:

| Volba             | Kategorie | Výchozí | Co dělá                                                                                                                                                                  |
| ----------------- | --------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tellOpsWarnings` | `packs`   | `false` | `true`: operátoři se také jednou dozvědí, které balíčky zalogovaly varování, když se připojí, nebo hned, jakmile se varování zaloguje. `false`: dozvědí se jen o chybách |

### Recepty

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Nastavení             | Typ                            | Výchozí     | Co dělá                                                                                                                                                                                                                                                                                                                                                                     |
| --------------------- | ------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | boolean                        | `false`     | `true`: odstraní každý výrobní recept kromě receptů módů v `recipeWhitelist`. Whitelist ve výchozím stavu obsahuje jen `minecraft`, takže vanilla recepty zůstanou a recepty všech ostatních módů zmizí; uveď namespace vlastního balíčku, aby si ponechal své recepty. Přírůstky z CraftTweakeru a GroovyScriptu vždy přežijí. `false`: výrobní recepty zůstanou, jak jsou |
| `recipeWhitelist`     | seznam id módů                 | `minecraft` | Módy, jejichž výrobní recepty přežijí                                                                                                                                                                                                                                                                                                                                       |
| `blockedRecipeMods`   | seznam id módů                 | žádné       | Módy, jejichž výrobní recepty se odstraní rovnou, ať říká whitelist cokoli                                                                                                                                                                                                                                                                                                  |
| `blockFurnaceRecipes` | boolean                        | `false`     | `true`: totéž pro recepty pece, přičemž mód se čte z vyráběného předmětu. `false`: žádný recept pece se neodstraní                                                                                                                                                                                                                                                          |
| `furnaceWhitelist`    | seznam id módů                 | `minecraft` | Módy, jejichž recepty do pece přežijí                                                                                                                                                                                                                                                                                                                                       |
| `blockedFurnaceMods`  | seznam id módů                 | žádné       | Módy, jejichž recepty do pece se odstraní rovnou                                                                                                                                                                                                                                                                                                                            |
| `recipeMatch`         | `recipe`, `output` nebo `both` | `recipe`    | Odkud se čte id módu při blokování výrobních receptů: z názvu samotného receptu, z předmětu, který vyrábí, nebo z obojího, kdy se blokuje, když sedí kterékoli, a ušetří se, když je kterékoli ve whitelistu                                                                                                                                                                |

`blockRecipes` a `blockFurnaceRecipes` odstraní vše kromě módů v jejich whitelistech. Oba whitelisty ve výchozím stavu obsahují jen `minecraft`, takže vanilla recepty zůstanou a recepty všech ostatních módů zmizí; uveď namespace vlastního balíčku, aby si ponechal své recepty. Přírůstky z CraftTweakeru a GroovyScriptu vždy přežijí, ať říká whitelist cokoli. Whitelisty jsou `recipeWhitelist` a `furnaceWhitelist`; `blockedRecipeMods` a `blockedFurnaceMods` fungují opačně a odstraní recepty uvedeného módu, ať říká whitelist cokoli. `recipeMatch` rozhoduje, odkud se čte id módu při blokování výrobních receptů: `recipe`, výchozí, používá název samotného receptu, `output` používá předmět, který vyrábí, a `both` blokuje, když sedí kterékoli, a ušetří, když je kterékoli ve whitelistu.

#### Přenačítání receptů

*co která skupina dělá*

Recepty se běžně načtou jednou, při startu. Jedno nastavení v konfiguraci modu nechá `/rdplserver reload`, aby je spustil znovu:

| Volba     | Kategorie | Výchozí | Co dělá                                                                                                                                                                                                      |
| --------- | --------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `recipes` | `reload`  | `false` | `true`: `/rdplserver reload` znovu spustí i změny receptů na výrobu, pecí a slovníku rud. Recepty, které přidal jiný mod nebo skript, se nedotknou. `false`: pro kteroukoli z těchto změn je potřeba restart |

Soubor, který nahrazuje celý recept, stále vyžaduje restart a log ho jmenuje. Hráči se musí znovu připojit, aby viděli změněné recepty v knize receptů a v JEI.

Několik dalších věcí také čeká na restart: typ entity s `kind` a definice bloku nebo předmětu s `container`. Log jmenuje každou, která byla přidána, změněna nebo odstraněna. Generátory se znovu spustí hned po prohledání balíčků a hráči na serveru, kteří mají mod, si svou stranu obnoví sami. Při zapnutém `vanillaClients` to nedělají.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-1.md) · [Další →](10-other-mods.md)
