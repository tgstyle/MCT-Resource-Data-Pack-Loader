[Содержание](../../HOWTO.md#русский) · [← Назад](09-control-1.md) · [Далее →](10-other-mods.md)

## Что делает каждая группа

*управление*

### Руды

*что делает каждая группа*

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

| Настройка                        | Тип                   | По умолчанию    | Что делает                                                                                                                                                                                                                                                                                          |
| -------------------------------- | --------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | boolean               | `false`         | Запрещает генерацию руды всем — и модам, и самому Minecraft, — кроме тех, что перечислены в `oreWhitelist`. Затронуть можно только генерацию, идущую через событие генерации руды Forge: это Minecraft и большинство модов, но не все. `false`: руда генерируется как обычно, ничего не блокируется |
| `oreWhitelist`                   | список id модов       | `["minecraft"]` | Моды, которым при `blockOres` в значении `true` по-прежнему разрешено генерировать руду                                                                                                                                                                                                             |
| `oreTypes`                       | список типов руды     | нет             | К каким типам руды это относится, в написании Forge: `COAL`, `IRON`. Пустой список означает все типы                                                                                                                                                                                                |
| `oreTypesAreBlacklist`           | boolean               | `true`          | `true`: перечисленные в `oreTypes` типы блокируются. `false`: генерируются только они                                                                                                                                                                                                               |
| `blockOreDimensions`             | список int            | нет             | Измерения, в которых блокируется руда, пустой список означает все. Измерение вне области действия не трогают вовсе: руда другого мода спокойно генерируется там, пока Верхний мир остаётся заблокированным                                                                                          |
| `blockOreDimensionsAreBlacklist` | boolean               | `false`         | `true`: перечисленные измерения как раз и оставляют в покое. `false`: затрагиваются только перечисленные измерения                                                                                                                                                                                  |
| `prospectItems`                  | список `item=entries` | нет             | Предметы, которые ведут разведку записей worldgen формы `vein`, когда крадущийся игрок ломает ими блок. Написание — в абзаце ниже                                                                                                                                                                   |
| `prospectItemsAreBlacklist`      | boolean               | `false`         | `true`: список каждого предмета становится перечнем записей, которые он не читает. `false`: список каждого предмета — перечень записей, которые он читает                                                                                                                                           |
| `prospectWear`                   | int                   | `2`             | Во сколько раз больше обычного износа получает инструмент при разведочном разрушении блока. `2`, то есть вдвое, — минимум, а предмету без прочности это ничего не стоит                                                                                                                             |
| `prospectSlow`                   | int                   | `2`             | Во сколько раз дольше крадущийся игрок с помеченным предметом ломает блок. `1` — обычная скорость                                                                                                                                                                                                   |
| `prospectDrops`                  | boolean               | `false`         | `true`: блок, сломанный в режиме разведки, всё равно роняет предметы и даёт опыт. `false`: проба расходуется                                                                                                                                                                                        |

**Чтение.** Запись `prospectItems` пишется как `item=entry|entry[,radius in chunks]` или `item=*[,radius]` для всех записей vein, радиус по умолчанию 8. Игрок, крадучись ломающий блок с таким предметом в руке, для каждой читаемой записи получает `Возможная находка: <руда> <направление> отсюда, <глубже | выше | примерно на этой глубине>` — одно из восьми направлений компаса от сломанного блока к ближайшей заложенной жиле, никогда не координаты; `прямо здесь`, если блок уже лежит в пределах жилы, и `Здесь ничто ни на что не указывает`, если в радиусе ничего не заложено. Руда называется по `prospectAs` записи, иначе по имени файла. Чтение повторяет те же броски, что делает генерация, поэтому верно и для ещё не созданной земли, а помеченный предмет говорит во всплывающей подсказке, что он ищет.

### Биомы

*что делает каждая группа*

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

| Настройка                          | Тип                | По умолчанию     | Что делает                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------- | ------------------ | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockBiomes`                      | boolean            | `false`          | Запрещает генерацию любых биомов, кроме биомов модов из `biomeWhitelist`. Заблокированные биомы заменяются на готовой карте биомов — единственный способ достать океаны, грибные острова, разновидности меса, джунгли, холмы и побережья. Заблокируйте все — и Верхний мир сам собой станет пустым. `false`: биомы генерируются как обычно |
| `biomeWhitelist`                   | список id модов    | `minecraft`      | Моды, чьи биомы генерируются и при `blockBiomes` в значении `true`. Биом пака использует пространство имён пака                                                                                                                                                                                                                            |
| `biomeNames`                       | список имён биомов | нет              | Биомы, к которым это относится, по имени — кому бы они ни принадлежали и что бы ни говорил белый список. Понятное имя вроде `Birch Forest`, полное имя в реестре, короткий путь вроде `mesa` или тип словаря биомов с `#`, в любом регистре букв                                                                                           |
| `biomeNamesAreBlacklist`           | boolean            | `true`           | `true`: имена из `biomeNames` блокируются. `false`: генерируются только они                                                                                                                                                                                                                                                                |
| `blockBiomeDimensions`             | список int         | `0`, Верхний мир | Измерения, в которых блокируются биомы. Пустой список означает все                                                                                                                                                                                                                                                                         |
| `blockBiomeDimensionsAreBlacklist` | boolean            | `false`          | `true`: блокировка пропускает названные измерения. `false`: действует только на них                                                                                                                                                                                                                                                        |

`blockBiomes` и `biomeWhitelist` работают по модам, а `biomeNames` вместе с `biomeNamesAreBlacklist` — по именам. Заблокированные биомы заменяются на уже готовой карте биомов. Только так и добраться до океанов, грибных островов, разновидностей меса, джунглей, холмов и берегов: их выбирают вне списков, доступных моду. Заблокируйте все биомы — и Верхний мир сам собой станет пустым. `blockBiomeDimensions` ограничивает всё это определёнными измерениями, пустой список означает все, а `blockBiomeDimensionsAreBlacklist` превращает его в исключение.

`biomeNames`, `biomeWhitelist` и `flatBedrockBiomes` принимают также записи-шаблоны и составные записи вместе с обычными именами. Этот пример блокирует мезу, каждый биом, имя которого заканчивается на `ocean`, и каждый биом со словом `ocean` в имени, если он холодный или это глубокий океан:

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

| Запись                  | Подходит                                                                                                                                                    |
| ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<шаблон>"}` | Биомы, полное имя реестра которых, например `minecraft:deep_ocean`, целиком подходит под шаблон. В `biomeWhitelist` запись проверяет сам биом, а не id мода |
| `{"and": [<записи>]}`   | Биомы, которые подходят под каждую запись внутри                                                                                                            |
| `{"or": [<записи>]}`    | Биомы, которые подходят хотя бы под одну запись внутри                                                                                                      |

Запись внутри `and` или `or` — это обычное имя в перечисленных выше формах или другой объект. Шаблон, который не является допустимым регулярным выражением, пишется в лог вместе с файлом, списком и шаблоном, а его запись игнорируется. Шаблон, не совпавший ни с одним зарегистрированным биомом, тоже пишется в лог. Полную таблицу см. на справочной странице.

#### Особенности и озёра по биомам

*что делает каждая группа*

**Запись биома может убирать особенности мира и добавлять озеро.** Объект `biomes` внутри `settings` принимает по записи на биом, который назван своим id, коротким путём вроде `plains`, понятным именем или типом биома с `#`, например `#SANDY`. `remove_features` перечисляет особенности, которые перестают генерироваться в названных биомах. `lakes` добавляет озеро из выбранного блока в тех же биомах.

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

| Ключ              | Тип         | По умолчанию | Что делает                                                                                                                                                                                         |
| ----------------- | ----------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | список id   | нет          | Особенности, генерация которых отменяется в биомах, названных в записи. Id, которого нет в таблице ниже, пишется в лог один раз вместе со списком известных id и игнорируется                      |
| `lakes`           | объект      | нет          | Добавляет озеро из `block` в биомах, названных в записи; ставится ванильным генератором озёр, когда заканчивается заселение чанка. Чанк с деревней озёр не получает, как и ванильные водяные озёра |
| `lakes.block`     | id блока    | нет          | Блок, которым заполняется озеро: `minecraft:water`, `minecraft:lava` или любой другой блок. Обязательно                                                                                            |
| `lakes.chance`    | целое число | `4`          | Озеро получает один чанк из указанного числа, как `waterLakeChance` в ванили. `1` — каждый чанк. Каждое озеро — одна попытка в случайном месте, а попытка без места для озера ничего не ставит     |

| Id особенности                | Что перестаёт генерироваться           |
| ----------------------------- | -------------------------------------- |
| `minecraft:tree`              | Деревья                                |
| `minecraft:flower`            | Цветы                                  |
| `minecraft:grass`             | Высокая трава и папоротники            |
| `minecraft:dead_bush`         | Мёртвые кусты                          |
| `minecraft:mushroom`          | Грибы                                  |
| `minecraft:big_mushroom`      | Огромные грибы                         |
| `minecraft:reed`              | Сахарный тростник                      |
| `minecraft:cactus`            | Кактусы                                |
| `minecraft:sand`              | Песчаные пятна                         |
| `minecraft:gravel`            | Гравийные пятна                        |
| `minecraft:clay`              | Глиняные пятна                         |
| `minecraft:lily_pad`          | Кувшинки                               |
| `minecraft:pumpkin`           | Тыквенные пятна                        |
| `minecraft:desert_well`       | Пустынные колодцы                      |
| `minecraft:ice_spike`         | Ледяные шипы                           |
| `minecraft:fossil`            | Окаменелости                           |
| `minecraft:forest_rock`       | Замшелые валуны                        |
| `minecraft:lake_water`        | Водяные озёра                          |
| `minecraft:lake_lava`         | Лавовые озёра                          |
| `minecraft:dungeon`           | Подземелья                             |
| `minecraft:animals`           | Животные, появляющиеся вместе с чанком |
| `minecraft:freeze`            | Поверхностный лёд и снежные слои       |
| `minecraft:nether_fire`       | Огонь Нижнего мира                     |
| `minecraft:nether_glowstone`  | Скопления светокамня Нижнего мира      |
| `minecraft:nether_lava`       | Лава Нижнего мира                      |
| `minecraft:nether_lava_small` | Малые карманы лавы Нижнего мира        |
| `minecraft:nether_magma`      | Магма Нижнего мира                     |

Особенность оценивается по биому в одной точке заселяемого чанка, так что чанк на границе биомов следует за одним биомом целиком. `minecraft:lake_water` и `minecraft:lake_lava` отключают озёра, которые генератор мира создаёт сам, и не трогают те, что добавляет `lakes`.

### Генераторы

*что делает каждая группа*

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

| Настройка                              | Тип                                     | По умолчанию     | Что делает                                                                                                                                                                                                                                                                                                        |
| -------------------------------------- | --------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                                 | `false`          | Запрещает другим модам генерировать через их собственные генераторы мира — именно так моды добавляют то, чего события Forge никогда не видят: слизневые острова, пещерные кристаллы и прочее. Собственная генерация паков этого мода не блокируется никогда. `false`: генераторы других модов работают как обычно |
| `generatorWhitelist`                   | список id модов                         | `minecraft`      | Моды, которым по-прежнему разрешено запускать свои генераторы                                                                                                                                                                                                                                                     |
| `blockedGenerators`                    | список id модов или частей имени класса | нет              | Отдельные генераторы, блокируемые начисто, что бы ни говорил белый список                                                                                                                                                                                                                                         |
| `blockGeneratorDimensions`             | список int                              | `0`, Верхний мир | Измерения, к которым это относится. Пустой список означает все                                                                                                                                                                                                                                                    |
| `blockGeneratorDimensionsAreBlacklist` | boolean                                 | `false`          | `true`: блокировка пропускает названные измерения. `false`: действует только на них                                                                                                                                                                                                                               |
| `generatorTypes`                       | список типов                            | нет              | Блокирует по тому, что генератор делает, а не по тому, чей он: `ores`, `structures`, `flora`, `lakes`, `terrain` или `unknown` для тех, что не подошли ни под один тип                                                                                                                                            |
| `generatorTypesAreBlacklist`           | boolean                                 | `true`           | `true`: типы из `generatorTypes` блокируются. `false`: генерируются только они                                                                                                                                                                                                                                    |
| `generatorTypeMap`                     | список `pattern=type`                   | нет              | Типы для генераторов, которых имя класса не описывает; шаблон — id мода или часть имени класса генератора. Заданные записи проверяются раньше встроенных слов, поэтому исправляют и те, что слова читают неверно                                                                                                  |
| `logBlockedGenerators`                 | boolean                                 | `true`           | `true`: записывает в лог каждый генератор с присвоенным ему типом при первой блокировке. `/rdplserver generators` показывает текущие итоги по модам и типам. `false`: ничего не пишется в лог                                                                                                                     |

`blockWorldGenerators` не даёт другим модам генерировать через их собственные генераторы мира. Именно так моды добавляют то, чего события Forge не видят: слизневые острова, пещерные кристаллы и подобное. `generatorWhitelist` сохраняет названные моды, `blockedGenerators` называет отдельные, а собственная генерация паков этого мода не блокируется никогда. `blockGeneratorDimensions` ограничивает это определёнными измерениями, а `blockGeneratorDimensionsAreBlacklist` инвертирует список.

`generatorTypes` блокирует по тому, что генератор делает, а не по тому, какому моду он принадлежит: `ores`, `structures`, `flora`, `lakes`, `terrain` либо `unknown` для неопознанных. `generatorTypesAreBlacklist` задаёт направление: `true`: перечисленные типы блокируются; `false`: генерируются только перечисленные. Тип блокирует независимо от белого списка, ровно как это делает `oreTypes`, поэтому можно запретить всем модам добавлять руду, оставив их подземелья и деревья.

Тип берётся из имени класса генератора: его сверяют со встроенным списком слов для каждого типа. Большинство модов читается верно: `NetherOreGenerator` — это ores, `SlimeIslandGenerator` — structures. А генератор с ничего не говорящим именем, вроде `SimpleGenHandler` у ProjectRed или `DEWorldGenHandler` у Draconic Evolution, выходит как `unknown`. `generatorTypeMap` исправляет такие вручную, по одной записи `pattern=type` на строку, где шаблон — это id мода или часть имени класса генератора:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Сопоставленные записи проверяются раньше встроенных слов и исправляют в том числе неверно опознанный генератор. Задайте `logBlockedGenerators` в значении `true` — и при первой блокировке каждый генератор попадёт в лог с присвоенным типом. Текущие счётчики по модам и типам покажет `/rdplserver generators`.

### Замены

*что делает каждая группа*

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

| Настройка                                | Тип                  | По умолчанию | Что делает                                                                                                                                                                                                            |
| ---------------------------------------- | -------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | список `block=block` | нет          | Блоки, заменяемые в уже существующих чанках, с необязательной метадатой с любой стороны. Каждый чанк обрабатывается один раз при загрузке и помечается в собственных данных, поэтому никогда не обрабатывается дважды |
| `blockReplacementDimensions`             | список int           | нет          | Измерения, к которым это относится. Пустой список означает все                                                                                                                                                        |
| `blockReplacementDimensionsAreBlacklist` | boolean              | `false`      | `true`: замена пропускает названные измерения. `false`: действует только на них                                                                                                                                       |
| `blockReplacementMinHeight`              | int                  | `0`          | Самый низкий рассматриваемый y                                                                                                                                                                                        |
| `blockReplacementMaxHeight`              | int                  | `255`        | Самый высокий рассматриваемый y                                                                                                                                                                                       |
| `blockReplacementKey`                    | строка               | `0000`       | Измените его — и каждый чанк снова пройдёт замену                                                                                                                                                                     |

`blockReplacements` заменяет блоки в уже существующих чанках, по одной записи `block=block` на строку, с необязательными метаданными с любой стороны:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Каждый чанк обрабатывается один раз, при загрузке с диска, и помечается в своих данных, чтобы это не сделали дважды. Чанк, генерируемый впервые, чистится не сразу, а при следующей загрузке: пока он генерируется, соседние чанки ещё пишут в него. Чанк на краю освоенной земли чистится, но не помечается, поэтому его почистят снова, когда земля вокруг появится. `blockReplacementDimensions` и `blockReplacementDimensionsAreBlacklist` выбирают где. `blockReplacementMinHeight` и `blockReplacementMaxHeight` — полосу мира, в которую смотреть. А `blockReplacementKey` — строка, которую меняют, чтобы все чанки прошли замену заново. Работает независимо от `retrogen`: мир, требующий уборки, обычно как раз тот, куда новые жилы добавлять не хочется. Заменяются только блоки. То, что мод сгенерировал как структуру, так не убрать: заменённый ею рельеф нигде не записан.

### Деревни

*что делает каждая группа*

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

| Настройка                   | Тип                           | По умолчанию | Что делает                                                                                                                                                                                                                                                                                        |
| --------------------------- | ----------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | список `original=replacement` | нет          | Блоки, из которых строятся части деревни; применяются после всех остальных модов. Пара может нести шанс и условие — тогда это правило; поля перечислены в таблице ниже                                                                                                                            |
| `villagePieces`             | список имён частей            | нет          | Ванильные части деревни, по одной на строку: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Участок пака называется по его собственному шаблону, как и части, добавленные другими модами                                                          |
| `villagePiecesAreBlacklist` | boolean                       | `true`       | `true`: перечисленные части блокируются. `false`: генерируются только они, и белый список всегда убирает только ванильные части                                                                                                                                                                   |
| `villagePlotsLeast`         | int                           | `0`          | Наименьшее число построенных участков, на которое соглашается деревня: дома, поля и участки пака, но никогда дороги, факелы или колодец. Деревня, разложенная меньше, отращивается заново несколько раз, и побеждает самая крупная раскладка. `0` оставляет ваниль                                |
| `villagePlotsBackRow`       | boolean                       | `true`       | `true`: второй проход ставит участок прямо позади каждого участка, выходящего на улицу, лицом к нему, с тем же броском и той же проверкой места, чтобы середина квартала между двумя улицами застраивалась, а не пустовала. `false`: середина квартала между двумя улицами остаётся незастроенной |
| `villagePlotsMost`          | int                           | `0`          | Наибольшее число участков, которое ей позволено; на пределе она перестаёт расти вовсе — ни зданий, ни дорог. `0` оставляет ваниль                                                                                                                                                                 |
| `villageTieStreets`         | boolean                       | `true`       | `true`: район, который не может дорастить свои улицы до стоящей деревни, получает прямую связующую улицу до ближайшей улицы, с которой он совпадает по линии. `false`: такой район разбирают обратно                                                                                              |
| `villageCitySpacing`        | int, от 0 до 256              | `0`          | `1` при `terrainAdaptation` в значении `true` делает каждый район мира городом — сплошной город. На 1.12.2 что-то меняет только `1`: при `0` и любом другом числе деревни засеваются по `structureSpacing`                                                                                        |
| `villageBlockSizes`         | список `size=weight`          | нет          | Насколько глубоки кварталы между параллельными улицами города; разыгрывается по разу на район из положения его площади. Пустой список задаёт каждому кварталу размер самого большого участка пака                                                                                                 |
| `villageLayout`             | строка                        | пусто        | Называет [план города](07-generating-the-world.md#планы-городов) или взвешенный список таких планов, по которому деревня раскладывается по нарисованной схеме улиц вместо роста                                                                                                                   |

Деревни используют те же списки `structure=value`, что и любая другая структура, под именем `villages`, так что на них действуют `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` и `structureBiomesAreBlacklist`. Список `structureBiomes`, если он не чёрный, ещё и добавляет названные биомы, которых в собственном списке структуры не было. Так деревни можно отправить в горы. Называйте биомы по имени в реестре: добавлять умеют только такие имена. Их шаг имеет нижнюю границу 9, потому что ваниль вычитает из него 8. `villagePieces` принадлежит той же группе, так что один переключатель охватывает и то, где стоят деревни, и то, из чего они построены. Группа `villages` отвечает только за добавленные паком участки.

`villageBlocks` заменяет блоки, из которых строится деревня, парами `оригинал=замена`: `minecraft:cobblestone=mypack:ruby_brick`. Он применяется после всех остальных модов, так что пак всегда побеждает, даже против модов, меняющих материалы деревни по биому. Обе стороны принимают простое имя блока или имя с состояниями. Дороги задаются отдельно через `villagePathBlock` и родственные ему настройки.

За парой могут стоять шанс и условие, записанные полями через запятую, и тогда это уже правило, а не простая замена. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` состарит пятую часть булыжника, который кладёт деревня; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` сменит пол только там, где дом стоит на песке. Поля после пары идут в любом порядке, а запись, назвавшая поле, которое не удалось прочесть, отбрасывается целиком, а не применяется наполовину.

| Поле     | Значение         | По умолчанию | Что делает                                                 |
| -------- | ---------------- | ------------ | ---------------------------------------------------------- |
| шанс     | int, от 1 до 100 | `100`        | Как часто правило срабатывает, из ста                      |
| `at=`    | имя блока        | нет          | Только там, где на застраиваемом месте уже стоит этот блок |
| `under=` | имя блока        | нет          | Только там, где этот блок лежит прямо под местом           |

Простая пара отвечает там, где часть спрашивает у игры, из чего ей строиться, и потому меняет сразу все стены из этого блока. Правило же взвешивается там, где блок действительно кладётся, место за местом, — только это и придаёт смысл шансу и условию, — и видит блок таким, каким он вот-вот встанет, то есть уже после простой пары. На какие места падает шанс, вычисляется из сида мира и самого места, поэтому один и тот же мир всегда старит одни и те же блоки, сколько бы раз его ни создавали.

Дороги правилам не подчиняются, чтобы уклоны, мосты и узоры перекрёстков по-прежнему читали ту дорогу, которую сами и уложили. Участок-шаблон кладёт свой собственный файл `.nbt`, а не строит способом игры, так что внутрь него правила не достают: его блоки — блоки файла. И простые пары, и правила работают независимо от того, равен ли `terrainAdaptation` `true`.

`villagePieces` называет ванильные части деревни: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` и `field2`. Направление задаёт `villagePiecesAreBlacklist`. Можно убрать ванильные пшеничные поля, оставив дома, или перечислить только нужные части. Участок пака называется по его собственному шаблону: либо полным именем, `mypack:big_house`, либо просто `big_house`, либо, если удобнее, именем самого участка. Пак может нести десять участков, а шаблон мира уберёт один из них, не трогая остальные девять. Части из других модов — тоже, будь то дома Tektopia или участки Recurrent Complex: белый список убирает только ванильные части, так что, перечислив нужные ванильные, вы не удалите заодно чужие. Чтобы убрать часть из мода, возьмите чёрный список и назовите её, например `tekhouse2`.

`villagePlotsLeast` и `villagePlotsMost` ограничивают, из скольких участков строится деревня. Считаются дома, поля и участки из паков, но не дороги, факелы и колодец. Деревня, у которой участков меньше минимума, закладывается заново в большем размере, несколько попыток, и побеждает самая крупная планировка, так что на тесной местности деревня всё же может не дотянуть до заданного. При максимуме деревня перестаёт расти совсем: ни новых зданий, ни новых дорог. `0` оставляет соответствующую границу как в ванильной игре.

`villageTieStreets`, по умолчанию `true`, прокладывает соединительную улицу для района, который не может дорастить свои улицы до уже построенной деревни: прямую улицу полной ширины от одного из концов улиц района до ближайшей построенной улицы, с которой он лежит на одной линии, если эта линия длиннее ширины дороги, не длиннее 112 рядов, свободна от любых частей, не проходит рядом с параллельной улицей, не идёт через тоннель и достаточно ровная для ходьбы. Без неё такой район сносится, что и оставляет город на изрезанной земле только с площадью и четырьмя улицами; с ней район присоединяется и растёт дальше. Городу на ровной земле она нужна редко, и по умолчанию стоит `true`, чтобы пак, которому нужен большой город, его получил; задайте `false`, чтобы город на пересечённой местности остался маленьким.

`villageBlockSizes` задаёт глубину кварталов между параллельными улицами города взвешенными записями `размер=вес`: `32=3` и `64=1` закладывают три района из четырёх с кварталами глубиной 32, а остальные с 64. Каждый район выбирает свой размер один раз по положению своей площади, так что один и тот же мир всегда получает одну и ту же смесь. Его улицы ответвляют боковые улицы по всей длине через каждые два квартала плюс ширину дороги, так что район на 16 получается мелкой сеткой, а район на 64 крупной, а две параллельные улицы держат между собой столько блоков плюс размер соседнего района, так что район на 32 рядом с районом на 64 оставляет 96 между ними. Вдоль улиц района строятся только участки, которые помещаются в эту глубину, а среди подходящих шанс участка равен его весу, умноженному на ширину, так что глубокие кварталы предпочитают здания, которые их заполняют, и участок шириной 64 никогда не выходит на квартал глубиной 32. Длина улиц и расстояние между площадями по-прежнему берутся от самого большого участка пака, именно это позволяет каждому району дотянуться до города. Пустой список задаёт каждому кварталу размер этого самого большого участка и ответвляет улицы, как и раньше, только на концах.

`villageLayout` называет [план города](07-generating-the-world.md#планы-городов), по которому деревня размечается по нарисованной схеме улиц вместо роста; пусто — растёт как обычно. Взвешенный список вроде `mypack:downtown=3,mypack:harbor` выбирает один план на деревню; запись без веса имеет вес 1. Выбор берётся от позиции деревни и сида мира, так что в одном и том же мире на одном месте всегда выпадает один и тот же план.

#### Деревенские дороги

*деревни*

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

Всё, что ниже, действует только пока `terrainAdaptation` в значении `true`. Каждая из этих настроек по умолчанию пуста или равна нулю, и ванильные дороги остаются ровно такими, какими были.

**Смешивание блоков.** Некоторые настройки блоков принимают смесь вместо одного блока: блоки через запятую, после каждого пробел и вес, например `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Блок без веса считается один раз. Каждый блок выбирается из смеси по сиду мира и своей позиции, так что один и тот же мир всегда строит один и тот же узор. Смесь принимают `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` и `villageSewerMossBlock`. Все остальные настройки блоков везде используют первый блок смеси.

| Настройка                    | Тип                     | По умолчанию        | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------- | ----------------------- | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | блок                    | пусто               | Поверхность дороги. Пусто оставляет блок, который выбрал бы биом: песчаник по песку, обожжённую глину в биомах меса, тропинку по земле                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathVergeBlock`      | блок                    | пусто               | Блок, которым засыпается земля рядом с дорогой и под участком там, где деревне приходится создавать сушу. Пусто — следовать рельефу, укладывая наполнитель самого биома с травой сверху там, где была бы земля                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathVergeWaterBlock` | блок                    | `minecraft:planks`  | Чем становится эта засыпка там, где стоит над водой, чтобы вынесенная на озеро обочина не была земляным столбом. Им же отделывается каменная ступень, оставшаяся над водой                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathCenterBlock`     | блок                    | пусто               | Осевая линия посередине дороги. Пусто не рисует её                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathCenterDash`      | число                   | `0`                 | Делает линию прерывистой: N блоков линии, затем один дороги. Привязано к мировым координатам, поэтому штрихи одного участка продолжаются в следующем. `0` оставляет линию сплошной                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathLineBlock`       | блок                    | пусто               | Краевые линии между дорогой и тротуаром. Пусто не рисует их                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathSidewalkBlock`   | блок                    | пусто               | Тротуары, уложенные вровень с дорогой за краевыми линиями. Пусто не укладывает их                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathSidewalkWidth`   | число                   | `2`                 | Ширина каждого тротуара, если задан `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathExtraWidth`      | число                   | `0`                 | Дополнительные блоки дороги с каждой стороны сверх ванильных 3. Расширяет сами дорожные части, так что дома отступают от широкой улицы                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathMinimumWidth`    | число                   | `0`                 | Самая узкая дорога, которую стоит класть. Участок, не вмещающий полное обустройство, падает до простого прохода в 3 блока; не дотянув и до этой ширины, он не кладётся вовсе, и деревня выстраивается вокруг. `0` не отказывает никогда                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathAlleyBlock`      | блок                    | пусто               | Покрытие прохода — дороги, слишком узкой для линий и тротуаров. Проход идёт между тротуарами улиц, к которым выходит, и своих не имеет; на стыке с улицей переход не рисуется. Пусто кладёт проходы блоком дороги                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathAlleyChance`     | число                   | `0`                 | Вероятность в процентах, что дорога будет положена проходом, а не расширена до полной улицы. `0` кладёт проход только там, где полная улица не помещается, то есть на практике лишь в тесном первом квартале. Большее значение меняет то, какие дороги кладутся, и тем самым перестраивает всю сеть улиц; при 50 это стоило семи дополнительных разделённых перекрёстков, так что повышайте и проверяйте результат                                                                                                                                                                                                    |
| `villagePathFlatRun`         | число                   | `6`                 | Сколько блоков дорога держит одну высоту, прежде чем шагнуть. Привязано к мировым координатам, чтобы соседние участки сходились. `0` шагает каждый блок, как ванильные склоны                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathIntersects`      | список                  | нет                 | Узоры, наносимые на перекрёстках; называются ключом реестра из папки `<namespace>/pathintersects/` пака. Одна запись красит все перекрёстки одинаково; несколько выбираются на каждый перекрёсток по весу                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathDeadEnds`        | список                  | нет                 | Чем закрывается дорога, оканчивающаяся тупиком, если она не выросла в разворотное кольцо; варианты ниже. Одна запись закрывает все тупики одинаково, несколько — разыгрывают по одной на тупик из сида мира. Пусто оставляет тупики открытыми                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampBlock`       | блок или блок с данными | `minecraft:fence`   | Блок, из которого складывается фонарный столб у дороги, на бордюре. Пусто не ставит фонарей                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampHeight`      | число                   | `3`                 | Сколько блоков в высоту стоит столб до своей головы                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampTopBlock`    | блок или блок с данными | `minecraft:wool:15` | Голова на вершине столба. Пусто оставляет его голым                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampSideBlock`   | блок или блок с данными | `minecraft:torch`   | Светильник, висящий с каждой стороны головы наружу. Пусто не вешает ничего                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathLampStructure`   | текст                   | пусто               | Файл структуры, ставящийся как весь фонарь вместо складывания трёх блоков фонаря, с именем `mypack:street_lamp`, читаемый из папки `structures` этого пака. Центрируется на месте фонаря нижним слоем на бордюре, а положенные блоки удерживаются, чтобы их ничто не перезаписало. Пусто складывает блоки                                                                                                                                                                                                                                                                                                             |
| `villageWellStructure`       | список                  | нет                 | Файлы структур, ставящиеся в центр площади вместо колодца, взвешенными записями `name=weight` вроде `mypack:plaza_spire=3`, читаемые из папки `structures` этого пака и разыгрываемые один раз на колодец по его положению, так что один и тот же колодец всегда получает одну и ту же. Запись `empty=weight` оставляет колодец на эту долю. Выбранная центрируется на площадке колодца шесть на шесть нижним слоем на полу площади, пол под ним мостится, а положенные блоки удерживаются, чтобы оформление площади их не трогало. Более широкая структура ложится и на кольцо площади. Без записей строится колодец |

Дорога обустраивается от середины наружу: осевая линия, затем дорога, затем краевые линии, затем тротуары. Ширины, которые не помещаются, отступают, а не вылезают: узкий участок тихо теряет тротуар прежде, чем потеряет дорогу.

`villagePathBlock` и его соседи побеждают `villageBlocks`. Названный дорожный блок берётся как есть, а карта трогает лишь то, что дорога выбрала бы сама. Оставьте их пустыми — решает карта, и именно так пак сохраняет поверхность по биому и всё равно её перекрашивает.

**Блоки фонаря несут данные.** Три блока фонаря принимают простое имя, имя с метаданными или имя с данными блочной сущности в фигурных скобках, `minecraft:skull:1{SkullType:3}`. Скобки читаются как NBT и применяются к блочной сущности после установки блока — так фонарь из другого мода сохраняет нужные ему настройки. Негодный NBT записывается в лог и пропускается, а не срывает постройку фонаря.

**Тупики.** Дорога, оканчивающаяся тупиком и не выросшая в разворотное кольцо, закрывается через `villagePathDeadEnds`, на каждый тупик из сида мира разыгрывается один вид. Вид, чей блок не задан, выбывает из розыгрыша: `barrier` ничего не закрывает, пока `villagePathBridgeBarrierBlock` не назовёт блок, а конец прохода никогда не берёт `sidewalk`.

| Значение   | Что делает                                                                       |
| ---------- | -------------------------------------------------------------------------------- |
| `sidewalk` | Мостит последний ряд блоком тротуара                                             |
| `barrier`  | Ставит блок перил вдоль последнего ряда высотой `villagePathBridgeBarrierHeight` |

**Узоры перекрёстков.** `villagePathIntersects` называет файлы, которые поставляет пак; каждый из них — небольшая картинка того, что рисуется там, где встречаются две дороги, записанная строками из одиночных символов, по символу на блок.

`<namespace>/pathintersects/*.json`

Путь файла — это ключ реестра узора, который `villagePathIntersects` затем называет.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Ключ     | Значение                    | По умолчанию | Что делает                                                                                                                                                                                                                              |
| -------- | --------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | строка                      | имя файла    | Имя, которое пишется в лог                                                                                                                                                                                                              |
| `weight` | int, от 1                   | `1`          | Доля перекрёстков, которые достаются этому узору, когда названо несколько                                                                                                                                                               |
| `legend` | объект «один символ → блок» | нет          | Символы, которые строки могут использовать помимо ролей ниже. Символ, уже занятый ролью, отклоняется с записью в лог                                                                                                                    |
| `mouth`  | список строк                | нет          | Ряды, которые рисуются на каждом подъезде, за пределами пересекающей дороги. Первый ряд ближе всего к перекрёстку, остальные идут наружу. Символы идут поперёк дороги и повторяются там, где ряд короче ширины дороги                   |
| `corner` | список строк                | нет          | Ряды, которые рисуются внутри самого перекрёстка. Первый ряд ближе всего к краю пересекающей дороги, а в ряду первый символ ближе всего к краю своей дороги, дальше внутрь. Клетка, до которой картинка не достаёт, остаётся нетронутой |

Пять символов задают не блок, а роль, и потому следуют за тем, чем дорога уже покрыта: `r` — покрытие дороги, `l` — краевая линия, `s` — тротуар, `.` оставляет блок ровно таким, каким он был, а `c` зарезервирован и рисует покрытие дороги. Роль, блок для которой пак не задавал, откатывается к покрытию дороги, а любой другой символ ищется в `legend` и тоже откатывается к покрытию дороги.

Какой узор достанется перекрёстку, вычисляется из сида мира и положения самого перекрёстка, поэтому один и тот же мир всегда рисует одинаковые перекрёстки. Узор рисуется только там, где сходятся три и более улиц, на перекрёстке или на площади у колодца; там, где встречаются лишь две улицы, получается простой поворот.

#### Деревенские мосты и причалы

*деревни*

| Настройка                        | Тип    | По умолчанию                               | Что делает                                                                                                                                                                                                                                                              |
| -------------------------------- | ------ | ------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | блок   | пусто                                      | Сама поверхность там, где под ней голый камень, а также опоры и стойки под дорогой над водой. Пусто оставляет ванильный гравий, в пустынных деревнях — песчаник                                                                                                         |
| `villagePathBridgeBlock`         | блок   | пусто                                      | Чем дорога пересекает воду. Пусто оставляет ванильные доски                                                                                                                                                                                                             |
| `villagePathBridgeBarrierBlock`  | блок   | пусто                                      | Перила, сложенные по обоим краям настила моста. Пусто не строит их                                                                                                                                                                                                      |
| `villagePathBridgeBarrierHeight` | число  | `1`                                        | Насколько высоки эти перила                                                                                                                                                                                                                                             |
| `villagePathBridgeSidewalkBlock` | блок   | пусто                                      | Настилает тротуар там, где дорога пересекает воду. Пусто переносит через мост обычный блок тротуара                                                                                                                                                                     |
| `villagePathBridgeDrop`          | число  | `0`                                        | Насколько полотно дороги должно стоять над грунтом, чтобы провал под ним перекрывался мостом, а не засыпался. `0` держит дороги на земле: они мостят только воду. `3` — правило, по которому идёт железнодорожная эстакада. Это меняет саму трассу, а не только отделку |
| `villagePathBridgeFrameBlock`    | блок   | пусто                                      | Рама над длинным мостом: по стойке с каждой стороны настила и балка поверху. Каждая рама опирается на опору, спускающуюся под настилом до земли, и в её ряду фонарный столб не ставится. Пусто — не строит ни одной                                                     |
| `villagePathBridgeFrameTopBlock` | блок   | пусто                                      | Балка поверху этой рамы. Пусто — берётся `villagePathBridgeFrameBlock`                                                                                                                                                                                                  |
| `villagePathBridgeFrameHeight`   | число  | `4`                                        | Сколько блоков свободной высоты рама оставляет над настилом; балка лежит на блок выше                                                                                                                                                                                   |
| `villagePathBridgeFrameRun`      | число  | `24`                                       | Через сколько рядов стоят рамы, когда мост достаточно длинный для нескольких                                                                                                                                                                                            |
| `villagePathBridgeFrameLeast`    | число  | `24`                                       | Самый короткий мостовой участок, который вообще получает раму. Более короткий мост остаётся простым                                                                                                                                                                     |
| `villagePathPiers`               | список | нет                                        | Виды причалов для дороги, обрывающейся над водой, перечислены ниже. Мостовой хвост становится причалом; из нескольких записей на каждый причал разыгрывается один вид. Пусто оставляет такой мост обычным мостом                                                        |
| `villagePathPierCargo`           | список | нет                                        | Груз, стоящий с внутренней стороны перил причала, взвешенными записями, перечисленными ниже. Каждый второй ряд причала разыгрывает список с обеих сторон, так что веса решают, насколько плотно заставлен причал. Пусто оставляет причалы пустыми                       |
| `villagePathPierLoot`            | текст  | `resourcedatapackloader:chests/pier_cargo` | Таблица лута, из которой наполняется груз с инвентарём, разыгрываемая при первом открытии. Пусто оставляет такой груз пустым                                                                                                                                            |

**Ровный настил.** Любой мост лежит на одной высоте от начала до конца, как бы ни стояли его берега; дорога по обе стороны поднимается ему навстречу.

**Сухой провал.** Дорога засыпает низину и мостит только воду, пока `villagePathBridgeDrop` не назовёт высоту: ряд, полотно которого стоит над грунтом выше неё, получает настил на опорах — так железнодорожная эстакада пересекает овраг. Это меняет саму трассу, а не только отделку, поэтому деревня, заложенная с этой настройкой, не совпадёт с заложенной без него.

**Рамы над настилом.** Мостовой участок длиной от `villagePathBridgeFrameLeast` рядов несёт рамы над настилом, как только `villagePathBridgeFrameBlock` называет блок: по стойке с каждой стороны и балка поверху, с `villagePathBridgeFrameHeight` блоками свободной высоты под ней. На длинном мосту их стоит несколько — через `villagePathBridgeFrameRun` рядов, симметрично относительно середины участка, так что один и тот же мост всегда несёт одни и те же рамы. Ряд, где мост пересекает другая дорога, остаётся свободным, а причал не несёт рам вовсе — причал не мост.

**Причалы.** Дорога, выбежавшая на воду и упёршаяся в пустоту, становится причалом, а не мостом в никуда, как только `villagePathPiers` называет хотя бы один вид. Из нескольких записей на каждый причал разыгрывается один вид по сиду мира и концу причала, поэтому один и тот же мир всегда строит один и тот же причал. Любой причал стоит на сваях из блока основания, забитых до дна по обоим краям настила через каждые четыре ряда, каким бы ни был его вид. Настил — блок моста, перила и столбы — блок перил, сваи — блок основания.

| Значение    | Что делает                                                                                                   |
| ----------- | ------------------------------------------------------------------------------------------------------------ |
| `railed`    | Сохраняет настил во всю ширину, гладкий, без линий и полосы тротуара, и закрывает дальний конец блоком перил |
| `pilings`   | Размыкает боковые перила в столбы через каждые четыре ряда, встающие прямо над теми же сваями                |
| `boardwalk` | Сужает настил до основной ширины дороги                                                                      |

**Груз на причале.** `villagePathPierCargo` ставит на причал груз. Каждый второй ряд разыгрывает список по разу с каждой стороны, на один столбец внутрь от перил, поэтому середина настила остаётся проходимой, закрытый конечный ряд — свободным, а два груза никогда не встают вплотную: два сундука рядом слились бы в один двойной. Штабель ставится лишь там, где помещается каждый его блок, а назвать один и тот же блок дважды с разной высотой — способ получить штабели разного размера.

| Значение                    | Что делает                                         |
| --------------------------- | -------------------------------------------------- |
| `<block>=<weight>`          | Блок и его доля мест, ставится высотой в один блок |
| `<block>=<weight>,<height>` | Он же, сложенный в штабель такой высоты, от 1 до 8 |
| `empty=<weight>`            | Доля настила, остающаяся свободной                 |

Блок с инвентарём для лута, сундук в том числе, наполняется из `villagePathPierLoot` и разыгрывается при первом открытии, как это делает ванильный сундук. Встроенная таблица — легко добываемые дары моря. Пак заменяет её, поставив свою `loot_tables/chests/pier_cargo.json` в пространстве имён `resourcedatapackloader` или назвав собственную таблицу.

#### Деревенские тоннели

*деревни*

| Настройка                     | Тип   | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------------------- | ----- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | блок  | пусто        | Облицовывает дорогу там, где она пробивает холм насквозь вместо того, чтобы прорезать его: стены по обе стороны прохода и свод над ним. Пусто не пробивает тоннелей, и дорога, как и прежде, прорезает холм                                                                                                                                                                               |
| `villagePathTunnelDepth`      | число | `10`         | Сколько грунта должно стоять над полотном дороги, чтобы участок пробивался, а не прорезался. Возвышенность, лежащая настолько глубоко над дорогой на протяжении двенадцати рядов и больше, держится ровно и пробивается насквозь, а её более пологие подходы прорезаются; более короткий бугор прорезается, как и прежде. Учитывается только когда `villagePathTunnelBlock` называет блок |
| `villagePathTunnelLightBlock` | блок  | пусто        | Светильник, встроенный в свод тоннеля по его осевой линии. Пусто не ставит ни одного                                                                                                                                                                                                                                                                                                      |
| `villagePathTunnelLightRun`   | число | `8`          | Через сколько блоков стоят эти светильники. Привязано к мировым координатам, поэтому светильники одного участка дороги продолжаются на следующем; тоннель, слишком короткий, чтобы дотянуться до одной из этих точек, освещается один раз, посередине                                                                                                                                     |

**Тоннели.** Без блока тоннеля дорога, встретив холм, взбирается на него не больше чем на блок за ряд и прорезает короткую возвышенность не глубже двух блоков. Когда `villagePathTunnelBlock` называет блок, возвышенность, стоящая над дорогой на `villagePathTunnelDepth` или больше на протяжении не меньше двенадцати рядов, пробивается насквозь: дорога держит уровень более высокой стороны через всю возвышенность, каждый ряд с таким слоем грунта над ним получает проход высотой в четыре блока с блоком облицовки в стенах и своде, а более пологие ряды перед порталами прорезаются как подходы. Дорога, встретившая не холм, за которым видно другую сторону, а горный склон, тоже на него не взбирается: она держит уровень, с которым подошла, и ищет другую сторону, до 98 рядов дальше того места, где участок дороги закончился бы. Если она найдена в этих пределах и земля между ними свободна от других частей, участок удлиняется до портала на другой стороне, так что тоннель всегда проходит насквозь. Если нет, дорога останавливается у подножия горы и никогда в неё не заходит. Улица проходит целиком, полосы, линии и тротуары вместе, освещённая из свода блоком `villagePathTunnelLightBlock` через каждые `villagePathTunnelLightRun` блоков, а фонарные столбы и украшения обочин обрываются у порталов. Перекрёсток никогда не пробивается, поэтому пересекающая улица всегда встречает дорогу под открытым небом. Вдоль участка, который дорога пробьёт, участки не размещаются и улицы от него не ответвляются, поэтому дом никогда не выходит на тоннель и перекрёсток никогда не врезается в него; район, не нашедший места для своих участков в другом месте, прокладывает там меньше улиц.

#### Деревенская канализация

*деревни*

| Настройка                  | Тип         | По умолчанию      | Что делает                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------- | ----------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | имя блока   | нет               | Блок, которым выложен коллектор под улицами и переулками деревни: пол, обе стены и потолок. Пусто — коллекторы не роются                                                                                                                                                                                                                                                    |
| `villageSewerDepth`        | число       | `8`               | Насколько ниже поверхности улицы лежит пол коллектора. Коллектор следует за своей улицей, поэтому поднимающаяся улица несёт поднимающийся коллектор                                                                                                                                                                                                                         |
| `villageSewerHeight`       | число       | `3`               | Сколько блоков высоты стоит над дорожкой                                                                                                                                                                                                                                                                                                                                    |
| `villageSewerWidth`        | число       | `5`               | Какой ширины идёт коллектор, считая поперёк вместе с обеими стенами. Чётное число округляется вверх, чтобы жёлоб остался посередине                                                                                                                                                                                                                                         |
| `villageSewerWaterBlock`   | имя блока   | `minecraft:water` | Чем заполнен жёлоб посередине. Пусто оставляет его сухим                                                                                                                                                                                                                                                                                                                    |
| `villageSewerWalkBlock`    | имя блока   | нет               | Чем покрыты дорожки по обе стороны жёлоба. Пусто — идти по блоку обкладки                                                                                                                                                                                                                                                                                                   |
| `villageSewerLightBlock`   | имя блока   | нет               | Блок, вставляемый в потолок над жёлобом как светильник. Пусто — без освещения                                                                                                                                                                                                                                                                                               |
| `villageSewerLightRun`     | число       | `8`               | Через сколько блоков стоят эти светильники. Привязаны к мировым координатам, поэтому светильники одного участка дороги продолжаются в следующем                                                                                                                                                                                                                             |
| `villageSewerLadderBlock`  | имя блока   | нет               | Блок, по которому поднимаются в шахте люка, ставится по шахте от улицы до дорожки коллектора. Пусто оставляет шахту открытой                                                                                                                                                                                                                                                |
| `villageSewerCoverBlock`   | имя блока   | нет               | Блок, закрывающий люк, ставится вровень с улицей, идущей с востока на запад, там, где к ней примыкает улица или проход, и на площади, где эта улица пересекает кольцо канализации. Обычный выбор — деревянный люк: железный требует сигнала редстоуна, и открыть его рукой нельзя, так что коллектор для игроков закрыт. Пусто оставляет устье шахты открытым               |
| `villageSewerMossBlock`    | имя блока   | нет               | Второй блок, который местами подмешивается в обкладку, например замшелый камень среди обычного. Пусто — коллектор выложен одним блоком целиком                                                                                                                                                                                                                              |
| `villageSewerMossChance`   | от 0 до 100 | `25`              | Какой процент блоков обкладки выходит этим вторым блоком. Разыгрывается для каждой позиции блока от сида мира, поэтому один и тот же коллектор всегда выглядит одинаково                                                                                                                                                                                                    |
| `villageSewerVineBlock`    | имя блока   | нет               | Блок, который местами висит изнутри на стенах коллектора, например лозы. Цепляется за ту стену, у которой стоит. Пусто — ничего не висит                                                                                                                                                                                                                                    |
| `villageSewerVineChance`   | от 0 до 100 | `20`              | Какой процент клеток у стены его несёт. Разыгрывается для каждой позиции блока от сида мира, поэтому один и тот же коллектор всегда увит одинаково                                                                                                                                                                                                                          |
| `villageSewerWellEntrance` | boolean     | `true`            | `true`: кольцо канализации под кольцом площади вокруг колодца, через которое проходит канализация каждой улицы, и по люку на площади вниз на это кольцо там, где его пересекает улица, идущая с востока на запад, чтобы канализация была одной связной системой со входом в центре города. `false`: канализация каждой улицы кончается у колодца, а с площади нет пути вниз |

**Коллекторы.** Если задан `villageSewerBlock`, под каждой улицей и каждым переулком прокладывается коллектор, на `villageSewerDepth` блоков ниже её собственной поверхности. Это не отдельная сеть: он следует за улицами, поэтому идёт всюду, куда идут они, поворачивает там, где поворачивают они, поднимается там, где поднимаются они, и два коллектора встречаются под перекрёстком, потому что встречаются улицы над ними; где улица или переулок упирается в другую дорогу, его коллектор продолжается под ней, пока не соединится с её коллектором. Площадка тупика и ряд, вынесенный на мост, коллектора не несут. Сечение — выложенный пол, жёлоб посередине, заполненный `villageSewerWaterBlock`, по обе стороны дорожка из `villageSewerWalkBlock`, `villageSewerHeight` блоков высоты и выложенный потолок, шириной `villageSewerWidth` поперёк вместе с обеими стенами. `villageSewerLightBlock` вставляет светильник в потолок над жёлобом через каждые `villageSewerLightRun` блоков. Коллектор никогда не поднимается настолько, чтобы потревожить улицу над ним, а участок, где между дорогой и дном мира нет места, пропускается, а не сжимается.

#### Деревенские железные дороги

*деревни*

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

Железнодорожная линия — это прямой отрезок пути, который пересекает всю деревню по одной оси и уходит за её крайний элемент с обоих концов. Она прокладывается до первой улицы, так что посёлок растёт вокруг неё: ни один дом не стоит на линии, улица может пересечь её только прямо насквозь, и от неё ничего не ответвляется. Как и дорогам, ей нужна `terrainAdaptation`. `villageRailLines` по умолчанию `0`, то есть линий нет и деревня остаётся ровно такой, какой была.

| Настройка                        | Тип                   | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                |
| -------------------------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | число                 | `0`          | Сколько линий проходит через каждую деревню. `0` не прокладывает ни одной                                                                                                                                                                                                                                                 |
| `villageRailSpacing`             | число                 | `48`         | Наименьшее число блоков чистой земли между полотном одной линии и полотном следующей в той же деревне. `1` кладёт их в блоке друг от друга — так пак строит станцию из параллельных линий                                                                                                                                 |
| `villageRailDirection`           | текст                 | `any`        | Куда идут линии: `ew` с востока на запад, `ns` с севера на юг, `any` разыгрывает для каждой деревни. `e`, `w`, `n` и `s` читаются так же                                                                                                                                                                                  |
| `villageRailWidth`               | число                 | `3`          | Наименьшая ширина полотна. `3` несёт один путь посередине, `5` — два; полотно, от которого просят больше путей, чем помещается, расширяется, чтобы их нести                                                                                                                                                               |
| `villageRailTracks`              | число                 | `0`          | Сколько путей несёт одно полотно — рядом друг с другом, с шагом `villageRailTrackGap`. **Полотно расширяется, чтобы вместить их все**, так что три пути делят одно полотно, а не превращаются в три линии. `0` кладёт один путь на полотно уже пяти блоков и два на более широкое                                         |
| `villageRailTrackGap`            | число                 | `2`          | На сколько блоков расходятся пути на полотне, от оси до оси. `2` — минимум — оставляет между ними один блок полотна, и именно это не даёт им заворачивать друг в друга, как это делают соприкасающиеся рельсы                                                                                                             |
| `villageRailBlock`               | блок                  | пусто        | Путь. Пусто кладёт ванильные рельсы, по которым ездят вагонетки; любой другой блок кладётся как есть                                                                                                                                                                                                                      |
| `villageRailTrackSeat`           | `auto`, `on` или `in` | `auto`       | Где лежит путь. `auto` кладёт рельсовый блок на полотно, а любой другой — заподлицо в его поверхность; `on` всегда кладёт сверху; `in` всегда утапливает. Утопленный путь — это способ выложить вид железной дороги из железных блоков или плит вместо вагонеточных рельсов, и переезд тогда проходит вровень с покрытием |
| `villageRailBedBlock`            | блок                  | пусто        | Полотно под путём. Пусто кладёт гравий                                                                                                                                                                                                                                                                                    |
| `villageRailTieBlock`            | блок                  | пусто        | Шпала, укладываемая поперёк полотна каждые `villageRailTieRun` рядов. Пусто кладёт доски                                                                                                                                                                                                                                  |
| `villageRailTieRun`              | число                 | `2`          | Через сколько рядов лежат шпалы                                                                                                                                                                                                                                                                                           |
| `villageRailShoulderBlock`       | блок                  | пусто        | Отделка крайних столбцов полотна: служебная дорожка вдоль пути, железнодорожный аналог тротуара. Пусто — не кладёт ничего                                                                                                                                                                                                 |
| `villageRailShoulderWidth`       | число                 | `1`          | Сколько столбцов эта обочина занимает с каждой стороны; добавляется снаружи `villageRailWidth`                                                                                                                                                                                                                            |
| `villageRailPowerBlock`          | блок                  | пусто        | Ускоряющий путь, вставляемый в линию каждые `villageRailPowerRun` рядов. Пусто — ванильный энергорельс; блок, который не является рельсом, просто кладётся туда                                                                                                                                                           |
| `villageRailPowerBase`           | блок                  | пусто        | Что лежит под ускоряющим путём, питая его. Пусто — блок редстоуна                                                                                                                                                                                                                                                         |
| `villageRailPowerRun`            | число                 | `0`          | Через столько рядов в ванильный путь ставится энергорельс над блоком редстоуна, чтобы вагонетка не останавливалась. `0` не ставит ни одного, а любой путь, кроме ванильных рельсов, это игнорирует                                                                                                                        |
| `villageRailSupportBlock`        | блок                  | пусто        | Опоры под эстакадой. Пусто берёт брёвна                                                                                                                                                                                                                                                                                   |
| `villageRailDeckBlock`           | блок                  | пусто        | Настил, на котором эстакада несёт полотно. Пусто берёт доски                                                                                                                                                                                                                                                              |
| `villageRailBarrierBlock`        | блок                  | пусто        | Ограждения вдоль обоих краёв настила эстакады. Пусто не ставит ничего                                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameBlock`    | блок                  | пусто        | Рама над длинной эстакадой: по стойке с каждого края настила и балка поверху. Каждый ряд с рамой получает и свои опоры до самого дна. Пусто не строит ничего                                                                                                                                                              |
| `villageRailBridgeFrameTopBlock` | блок                  | пусто        | Балка поверх такой рамы. Пусто берёт `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                        |
| `villageRailBridgeFrameHeight`   | число                 | `4`          | Сколько блоков свободной высоты рама оставляет над настилом; балка лежит на блок выше                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameRun`      | число                 | `24`         | Через сколько рядов стоят рамы, когда эстакада достаточно длинна для нескольких                                                                                                                                                                                                                                           |
| `villageRailBridgeFrameLeast`    | число                 | `24`         | Самая короткая эстакада, которая вообще получает раму. Более короткая остаётся простой                                                                                                                                                                                                                                    |
| `villageRailTunnelBlock`         | блок                  | пусто        | Облицовывает стены и свод там, где линия пробивает холм. Пусто не роет тоннелей и прорезает каждый холм насквозь                                                                                                                                                                                                          |
| `villageRailTunnelDepth`         | число                 | `6`          | Сколько грунта должно стоять над полотном, чтобы участок пробивался, а не прорезался. Нужен `villageRailTunnelBlock`                                                                                                                                                                                                      |
| `villageRailTunnelLightBlock`    | блок                  | пусто        | Светильник, вставляемый в свод железнодорожного тоннеля по его осевой линии. Пусто — без света                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | число                 | `8`          | Через сколько блоков стоят эти тоннельные светильники; привязаны к мировым координатам, чтобы части совпадали                                                                                                                                                                                                             |
| `villageRailClimb`               | число                 | `8`          | Сколько рядов линия идёт ровно на каждый блок подъёма или спуска. `1` делает её такой же крутой, как дорога                                                                                                                                                                                                               |
| `villageRailTail`                | число                 | `48`         | Насколько линия уходит за крайний элемент деревни с каждого конца                                                                                                                                                                                                                                                         |

**Где проходит линия.** Линии идут параллельно, по оси, названной в `villageRailDirection`, и расставляются от площади с колодцем по очереди, сначала по одну сторону, потом по другую, каждая сохраняет не меньше `villageRailSpacing` блоков земли между своим полотном и полотном следующей линии. Линия никогда не проходит через площадь или участок: она прокладывается до первой улицы, так что каждая улица и каждый дом деревни ставятся вокруг неё, а когда деревня разложена, линия обрезается по выросшей деревне плюс `villageRailTail` с каждого конца.

**Уклон.** Железная дорога не взбирается, как дорога. Её полотно следует грунту, сглаженному на длинном отрезке, и меняет высоту не больше чем на блок раз в `villageRailClimb` рядов. Там, где грунт уходит вниз больше чем на три блока, линия идёт по эстакаде — `villageRailDeckBlock` на опорах из `villageRailSupportBlock` каждые четыре ряда, над водой так же, как над оврагом. Там, где грунт поднимается, линия прорезается, или пробивается `villageRailTunnelBlock`, как только грунт над полотном стоит на глубину `villageRailTunnelDepth` двенадцать рядов и больше. Вдоль всей линии над полотном остаются свободными четыре блока. Эстакада лежит на одной высоте от начала до конца, а полотно по обе стороны поднимается ей навстречу; там, где ровная высота и темп подъёма спорят, побеждает высота, и пандус рядом может взять ступень раньше, чем велит `villageRailClimb`. Эстакада длиной от `villageRailBridgeFrameLeast` рядов несёт рамы над настилом, как только `villageRailBridgeFrameBlock` называет блок, — через `villageRailBridgeFrameRun` рядов, симметрично относительно середины эстакады, и каждый ряд с рамой получает вместе с ней и свои опоры до самого дна. Ряд, где линию пересекает дорога, остаётся свободным.

**Переезды.** Улица пересекает линию прямо насквозь и выходит за оба края полотна на семь блоков и больше. Улица, которая закончилась бы на линии или в пределах этих семи блоков, проводится через неё дальше, если позволяет уклон, а иначе останавливается за семь блоков до полотна; улица, которая началась бы на линии или пошла бы вдоль неё, отклоняется. На переезде улица подгоняется под уровень линии, а не наоборот, и поднимается к нему с обеих сторон своим проходимым уклоном. Покрытие сохраняет поверхность, а путь идёт поверх него на блок выше, так что вагонетка пересекает дорогу, а житель — путь. Линия, пробитая сквозь холм, не пересекается вовсе: улица проходит над тоннелем.

**Пороги.** При `terrainAdaptation` в значении `true` ни одно здание деревни не кладёт блок ступеней за пределами своей рамки: ванильные ступени перед дверью опускаются, потому что фронт улицы и отмостка участка сами подводят грунт к двери.

**Путь.** При пустом `villageRailBlock` путь — это ванильный рельс, повёрнутый вдоль линии, а `villageRailPowerRun` ставит через столько-то рядов энергорельс над блоком редстоуна, чтобы вагонетка проехала всю линию. Пак, которому нужны железные блоки, решётки или что-то ещё, называет их вместо этого, и линия отделывается этим блоком как он есть.

#### Деревенское метро

*деревни*

| Настройка                       | Тип    | По умолчанию | Что делает                                                                                                                                                                                                  |
| ------------------------------- | ------ | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | число  | `0`          | Сколько подземных железнодорожных линий копает деревня. 0 не копает ни одной и ничего не разыгрывает, поэтому деревня строится ровно так, как строилась бы без них                                          |
| `villageSubwayDepth`            | число  | `24`         | Насколько глубоко под поверхностью лежит полотно. Линия выравнивается по земле над ней, поэтому следует рельефу на этой глубине, а не идёт горизонтально                                                    |
| `villageSubwaySpacing`          | число  | `64`         | Насколько далеко друг от друга держатся линии метро одной деревни                                                                                                                                           |
| `villageSubwayDirection`        | строка | `any`        | В какую сторону идут линии метро: `ew` с востока на запад, `ns` с севера на юг, или `any`, чтобы разыгрывать для каждой деревни                                                                             |
| `villageSubwayWidth`            | число  | `3`          | Какой ширины полотно, без обочин                                                                                                                                                                            |
| `villageSubwayTracks`           | число  | `0`          | Сколько параллельных путей несёт полотно. 0 берёт столько, сколько позволяет ширина                                                                                                                         |
| `villageSubwayTrackGap`         | число  | `2`          | Насколько далеко друг от друга лежат параллельные пути                                                                                                                                                      |
| `villageSubwayBlock`            | блок   | пусто        | Блок рельсов. Пусто — кладутся ванильные рельсы                                                                                                                                                             |
| `villageSubwayTrackSeat`        | строка | `auto`       | Лежат ли рельсы на полотне, в нём, или `auto`, чтобы решал сам блок                                                                                                                                         |
| `villageSubwayBedBlock`         | блок   | пусто        | Блок, из которого сделано полотно. Пусто — гравий                                                                                                                                                           |
| `villageSubwayTieBlock`         | блок   | пусто        | Блок, укладываемый поперёк полотна как шпалы. Пусто — доски                                                                                                                                                 |
| `villageSubwayTieRun`           | число  | `2`          | Через сколько блоков стоят шпалы                                                                                                                                                                            |
| `villageSubwayShoulderBlock`    | блок   | пусто        | Блок по обе стороны полотна. Пусто — обочины нет                                                                                                                                                            |
| `villageSubwayShoulderWidth`    | число  | `1`          | Какой ширины эта обочина                                                                                                                                                                                    |
| `villageSubwayPowerBlock`       | блок   | пусто        | Блок ускоряющих рельсов. Пусто — ванильные ускоряющие рельсы                                                                                                                                                |
| `villageSubwayPowerBase`        | блок   | пусто        | Блок, ставимый под ускоряющие рельсы, чтобы их питать. Пусто — блок редстоуна                                                                                                                               |
| `villageSubwayPowerRun`         | число  | `0`          | Через сколько блоков стоят ускоряющие рельсы. 0 не кладёт ни одного                                                                                                                                         |
| `villageSubwayTunnelBlock`      | блок   | пусто        | Блок, которым выложена выработка: стены по обе стороны и свод над ней. Пусто — выработка и её станции копаются без облицовки                                                                                |
| `villageSubwayTunnelLightBlock` | блок   | пусто        | Блок, вставляемый в свод тоннеля как светильник. Пусто — не освещается                                                                                                                                      |
| `villageSubwayTunnelLightRun`   | число  | `8`          | Через сколько блоков стоят эти светильники, привязано к мировым координатам, чтобы куски сходились                                                                                                          |
| `villageSubwayClimb`            | число  | `8`          | Сколько блоков линия идёт, прежде чем ей позволено подняться или опуститься на один блок                                                                                                                    |
| `villageSubwayTail`             | число  | `48`         | Насколько далеко за собственные куски деревни уходит линия, прежде чем закончиться                                                                                                                          |
| `villageSubwaySurfaces`         | число  | `25`         | Шанс из ста, что линия метро на одном конце поднимется на поверхность и пойдёт дальше как обычная железная дорога — тоннель позади, открытый путь впереди. `0` держит каждое метро под землёй по всей длине |

**Выход на поверхность.** `villageSubwaySurfaces` — это шанс из ста, что линия не останется закопанной на всю длину, а поднимется на поверхность с одного конца и пойдёт дальше как обычная железная дорога: тоннель позади, открытый путь впереди. Подъём подчиняется `villageSubwayClimb` — блок на столько-то рядов, так что линия глубиной `villageSubwayDepth` тратит на один только пандус глубину, умноженную на подъём, рядов, и ей нужен ещё добрый отрезок после него, чтобы название себя оправдало; линия, где не хватает места на то и другое, просто остаётся под землёй. На короткой линии со станцией место для обоих даёт увеличенный `villageSubwayClimb`.

#### Станции метро

*деревни*

| Настройка                    | Тип   | По умолчанию           | Что делает                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | ----- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | число | `0`                    | Какой длины в блоках зал станции, по центру того ряда, где линия проходит ближе всего к колодцу. 0 не строит станций вовсе                                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayStationRun`    | число | `0`                    | Через сколько блоков стоят следующие станции вдоль линии, после той, что у колодца. Каждая немного сдвигается вдоль, чтобы найти землю, которая её выдержит, и пропускается там, где такой нет. 0 строит только ту одну                                                                                                                                                                                                                                                 |
| `villageSubwayStationRepeat` | число | `12`                   | Сколько слоёв постройки станции повторяются, чтобы одна постройка подошла для любой глубины: шахта растёт целыми копиями этой полосы, а коридор вбирает остаток. Это должен быть полный оборот лестницы, иначе марши не сойдутся. `0` никогда не наращивает постройку                                                                                                                                                                                                   |
| `villageSubwayStationFoot`   | число | `4`                    | Сколько слоёв в основании постройки станции кладётся один раз, до той части, что повторяется. Здесь лежат пол и проход на платформу                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayPlatformWidth` | число | `3`                    | Насколько зал расширяется по обе стороны полотна, чтобы получилась платформа                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayPlatformBlock` | блок  | пусто                  | Блок, которым вымощена платформа. Пусто — она мостится облицовкой тоннеля                                                                                                                                                                                                                                                                                                                                                                                               |
| `villageSubwayStation`       | текст | пусто                  | Файл постройки, из которого строится каждая станция, названный `mypack:subway_station` и читаемый из папки `structures` этого пака. Его блоки кладутся так, как построены, губка при этом означает облицовку тоннеля, а воздушные ячейки вырубаются, так что под землёй стоит сама постройка, а не её описание. Станции на линии появляются, только если здесь названа постройка, которая загружается: пусто или имя, которое не удаётся загрузить, — станций нет вовсе |
| `villageSubwayRailingBlock`  | блок  | `minecraft:iron_bars`  | Блок, которым огорожена голова лестницы станции там, где она выходит на улицу, чтобы никто не свалился в шахту. Пусто — голова остаётся без ограждения                                                                                                                                                                                                                                                                                                                  |
| `villageSubwayBenchBlock`    | блок  | `minecraft:oak_stairs` | Сиденье скамей, ставимых на платформе станции и рядом с головой её лестницы. Блок ступеней разворачивается спиной к линии и читается как скамья; годится любой блок. Пусто — скамей нет                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchEndBlock` | блок  | `minecraft:log`        | Подлокотники по краям станционной скамьи. Пусто — сиденье остаётся голым с обоих концов                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchLength`   | число | `5`                    | Какой длины станционная скамья, вместе с подлокотниками. `0` убирает скамьи                                                                                                                                                                                                                                                                                                                                                                                             |

**Станции.** Линия метро получает станцию там, где она проходит ближе всего к колодцу, как только задан `villageSubwayStationLength` и `villageSubwayStation` называет загружаемую постройку, а дальше по линии — через каждые `villageSubwayStationRun` блоков. Каждая из них смещается на несколько блоков в ту или другую сторону, чтобы найти место, которое примет её, держится в стороне от уже занятых станций и просто не строится там, где подходящего места рядом нет, — так что на линии никогда не окажется зала без входа. Зал — это полотно, раскрытое на `villageSubwayPlatformWidth` в обе стороны, вымощенное блоком `villageSubwayPlatformBlock`, со стенами и сводом из облицовки тоннеля и освещённый по собственным настройкам тоннеля `villageSubwayTunnelLightBlock` и `villageSubwayTunnelLightRun`. С платформы коридор ведёт к лестничному стволу, который выходит на поверхность рядом с дорогой, никогда под ней, и никогда через площадь колодца или дом; там, где подъём слишком велик для прямого хода, коридор сначала возвращается вдоль зала. Ограждение из `villageSubwayRailingBlock` окружает верх лестницы на уровне улицы, оставляя ближнюю сторону открытой как вход, а скамья из `villageSubwayBenchBlock` с подлокотниками из `villageSubwayBenchEndBlock`, длиной `villageSubwayBenchLength`, стоит на платформе и ещё раз рядом с верхом лестницы.

**Как построить станцию вручную.** `villageSubwayStation` называет файл структуры, из которого строится каждая станция; без него станций нет. Так пак поставляет форму, которую кто-то построил, а не описанную настройками. Постройте её в мире, отметьте любым блоком, экспортируйте и положите вместе с паком: её блоки лягут так, как построены, губка при этом означает облицовку тоннеля, а воздушные ячейки будут вырублены. Одна постройка годится на любую глубину, потому что её середина повторяется: `villageSubwayStationFoot` слоёв кладётся внизу один раз и несёт пол и дверь на платформу, затем целыми копиями складываются следующие `villageSubwayStationRepeat` слоёв, пока постройка не достанет до улицы. Эта полоса должна быть целым оборотом лестницы, иначе марши не сойдутся на стыке двух копий. Свой выход на улицу у постройки уже есть.

#### Железнодорожные связи между деревнями

*деревни*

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

Железнодорожные связи объединяют соседние деревни в одну сеть. Деревни закладываются по одной на ячейку деревенской сетки (`structureSpacing`), и связь проходит по шву между двумя ячейками: первая линия каждой деревни продолжается за свой конец ответвлением прямо до шва и встречает под прямым углом магистраль, проложенную вдоль шва. Магистраль идёт от одного ответвления до другого и никогда дальше них. Нужен `villageRailLines`, или `villageSubwayLines` в паке без наземных линий; по умолчанию `villageRailLinks` равен `false`.

| Настройка                      | Тип                | По умолчанию | Что делает                                                                                                                                                                                  |
| ------------------------------ | ------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | `true` или `false` | `false`      | Соединяет соседние деревни, чьи первые линии смотрят друг на друга через шов. `false`: соседние деревни рельсами не соединяются                                                             |
| `villageRailLinkLeast`         | число              | `128`        | Самая короткая прокладываемая связь — ответвление, магистраль и ответвление вместе, в блоках                                                                                                |
| `villageRailLinkMost`          | число              | `1024`       | Самая длинная прокладываемая связь — ответвление, магистраль и ответвление вместе, в блоках                                                                                                 |
| `villageRailLinkBridgeMost`    | число              | `96`         | Самый длинный мост, который может понадобиться связи. Связь через более широкую воду или более глубокий провал не прокладывается                                                            |
| `villageRailLinkTunnelMost`    | число              | `192`        | Самый длинный тоннель, который может понадобиться связи там, где `villageRailTunnelBlock` пробивает тоннели. Связь, которой пришлось бы бурить дальше, не прокладывается                    |
| `villageRailLinkStation`       | текст              | `both`       | Станция на каждом ответвлении прямо перед магистралью: `both` кладёт платформу по обе стороны линии, `one` — одну платформу слева от поезда, идущего к магистрали, `none` не строит станций |
| `villageRailLinkStationLength` | число              | `16`         | Сколько рядов в длину занимают платформы. `0` не строит станций                                                                                                                             |
| `villageRailLinkPlatformWidth` | число              | `3`          | Ширина каждой платформы в блоках                                                                                                                                                            |
| `villageRailLinkPlatformBlock` | блок               | пусто        | Блок, из которого построены платформы. Пусто — каменные кирпичи                                                                                                                             |

**Какие деревни связываются.** Две деревни связываются, только если они стоят в соседних ячейках, их первые линии идут по оси, пересекающей шов между ними, и вся связь, измеренная по пути от колодца до колодца, имеет длину от `villageRailLinkLeast` до `villageRailLinkMost` блоков. Каждая часть этого решения выводится из сида и мест двух деревень, поэтому оно выходит одинаковым, какая бы деревня или какой бы чанк ни появился первым. Связь, которую нельзя построить целиком, не прокладывается вовсе и никогда не строится наполовину: та, которой нужен мост или тоннель длиннее разрешённого, которая вышла бы за границу мира, наткнулась бы на лесной особняк, поставила бы две деревни ближе, чем позволяет `structureSeparation`, или подвела бы примыкание слишком близко к углу ячеек. Магистраль прокладывается только к деревне, которая действительно заложена: если ограничение вроде `structureMost` не даёт соседу появиться или он остаётся слишком маленьким, не строится ни половина магистрали, ни ответвление за собственный конец деревни. Закреплённые деревни связываются так же, по одной на ячейку; ячейка с двумя закреплёнными деревнями не связывает ни одну. Другие деревни, разрастаясь, держатся в стороне от ответвлений и магистрали связи так же, как держатся в стороне друг от друга.

**Уклон.** Ответвления и магистрали — это железнодорожные линии, и их уклон, эстакады, тоннели и переезды устроены точно так же, как у деревенской линии, с `villageRailClimb` и настройками эстакад и тоннелей выше. Там, где ответвление встречает магистраль, обе лежат ровно, как и станция рядом.

**Примыкание.** Ответвление вливается только в ближний путь магистрали. Этот путь разорван там, где в него упирается середина ответвления, левый путь ответвления сворачивает в него налево, правый — направо, а дальний путь идёт прямо насквозь. С двумя путями, магистраль сверху, ответвление подходит снизу:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` — полотно, `o` — путь. Там, где два ответвления пришли бы в нескольких блоках друг от друга, первая линия второй деревни сдвигается вровень с первой, и они встречаются на перекрёстке: каждое ответвление, как и выше, вливается только в свой ближний путь, оба пути магистрали разорваны напротив середины ответвления, и ни один рельс не пересекает другой:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

У однопутной магистрали нет второго пути для другого ответвления, поэтому связь, чьи ответвления встретились бы лоб в лоб на одном пути, не прокладывается. С одним путём путь ответвления сворачивает в путь магистрали налево, а путь магистрали за этой кривой упирается в неё. Кривые ставятся с заданной формой, поэтому ванильные рельсы поворачивают ровно там, где нарисовано примыкание, и больше нигде.

**Станции.** Последние ряды ответвления перед примыканием — это станция: платформы из `villageRailLinkPlatformBlock` вровень с рельсом, огороженные по внешнему краю `villageSubwayRailingBlock`, со скамьёй из `villageSubwayBenchBlock` посередине каждой платформы.

**Метро.** В паке только с линиями метро связь несёт первую линию метро деревни. Линия выходит из-под земли навстречу магистрали по пандусу длиной `villageSubwayDepth`, умноженное на `villageSubwayClimb` рядов, и достигает станции и примыкания уже на поверхности; такая деревня связывается только с одной стороны — с той, где связь короче, а магистраль наземная и строится из настроек `villageRail`. Там, где ответвлению не хватает места для этого пандуса и станции, магистраль сама спускается к метро: вся связь — ответвления и магистраль — остаётся под землёй на глубине `villageSubwayDepth`, строится из настроек `villageSubway` и сходится в том же примыкании, без станции.

#### Деревенское убранство

*деревни*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Настройка             | Тип                  | По умолчанию | Что делает                                                                                                                                                                      |
| --------------------- | -------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | список `name=weight` | нет          | Рассыпает собственную генерацию пака по обочинам деревенских дорог. Имя — ключ реестра worldgen, вес — доля мест этой записи, а `empty=weight` — доля мест, оставленных пустыми |
| `villageDecorSpacing` | int, от 1 до 16      | `3`          | Шаг между местами декора вдоль каждой стороны деревенской дороги, в блоках. Ограничен диапазоном от 1 до 16. Шаблон шире шага может теснить соседний                            |

`villageDecor` рассыпает собственную генерацию пака по обочинам деревенских дорог — именно это и снимает впечатление, будто дома стоят в голой траве. Каждая запись имеет вид `name=weight`: имя — это ключ реестра записи генерации, `mypack:street_flowers`, а вес — её доля мест. Имя `empty` — доля мест, которые останутся пустыми, и именно её важно задать правильно: список без неё заполнит каждое место на каждой обочине, и деревня выйдет питомником, а не улицей.

Места идут вдоль каждой стороны дороги с шагом `villageDecorSpacing` блоков, по умолчанию три, отсчёт идёт от координат мира, поэтому шаг переходит с одного куска дороги на следующий. Шаблон, который шире шага, может теснить соседний. Место пропускается, если попадает внутрь любой части деревни, на саму дорогу, перед дверью или туда, где земля не открытый воздух над чем-то твёрдым. Что вырастет на месте, вычисляется из сида мира и самого места, поэтому один и тот же мир всегда рассыпает одинаково.

Имя указывает на обычную запись генерации из `<namespace>/worldgen/*.json`, так что годятся и `decoration`, и `tree`, и `imprint`, и каждая сохраняет свои блоки, размеры и разброс. Здесь берётся только форма этой записи: её биомы, измерения, высоты и редкость — это то, как она сеет себя по миру сама, и деревня к ним не обращается, поэтому запись для обочины лучше писать больше ни для чего. Обочина — это открытый воздух над землёй, поэтому такой записи нужен `replace`, равный `minecraft:air`; та, что `replace` не называет вовсе, получает обычное значение по умолчанию `minecraft:stone` и молча ничего здесь не ставит.

Пока `terrainAdaptation` в значении `true`, выросшее на месте удерживается от собственной уборки деревни, и дерево на обочине не срубят снова, когда будут прибирать следующий чанк. При `terrainAdaptation` в значении `false` уборки нет и удерживать не от чего, а рассыпается всё так же.

#### Настройки деревень по биому

*деревни*

**Один биом может строиться иначе.** Объект `biomes` внутри `settings` держит собственные деревенские настройки для названного биома, поэтому деревня в пустыне кладёт песчаниковые улицы там, где равнинная кладёт бетон, и ни одна из них не становится отдельным паком. Называйте биом по его id, `minecraft:desert`, или по типу биома Forge — `SANDY`, `SNOWY`, `MESA`, `JUNGLE` и остальным; точный id смотрится раньше типов, поэтому общее правило можно переопределить для одного биома. Всё, что в разделе не названо, откатывается к обычной настройке выше.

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

Этому подчиняется любая блочная настройка дороги, моста, железной дороги, метро, станции или канализации, а взвешенная запись смеси работает внутри раздела так же, как и снаружи. Биом читается при постройке куска, и блоки берутся заново везде, где земля меняет биом, поэтому дорога или железная дорога, выходящая из пустыни, меняет материал точно на границе. Строка в логе при загрузке мира говорит, сколько разделов поставил пак, и называет их; с отладкой каждый биом сообщает, какой раздел он взял, либо что не взял ни одного и какому из них соответствовал бы.

### Blast Plaster

*что делает каждая группа*

Что происходит после взрыва, из `<namespace>/blastplaster/*.json`. `default` отдаёт решение пакам, `global` не смотрит на файлы пака и оставляет поверх конфига Blast Plaster значения по умолчанию этого мода, а `off` полностью возвращает Blast Plaster его собственному конфигу.

### Строения

*что делает каждая группа*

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

| Настройка                       | Тип                                           | По умолчанию | Что делает                                                                                                                                                                                                                 |
| ------------------------------- | --------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | список `structure=chunks`                     | ваниль       | Как далеко друг от друга сеется структура. Действует на храмы, монументы, особняки, города Края и крепости; для `mineshafts` число означает один чанк из стольких — именно так их ставит ваниль                            |
| `structureSeparation`           | список `structure=chunks`                     | ваниль       | Насколько близко могут оказаться две структуры. Действует на монументы, особняки, города Края, крепости и деревни, для которых это наименьшее число чанков между одной деревней и следующей, что бы ни позволяла сетка     |
| `structureMinDistanceFromSpawn` | список `structure=blocks`                     | ваниль       | Как далеко от точки появления мира структура начинает генерироваться                                                                                                                                                       |
| `structureBiomes`               | список `structure=biome,biome`                | ваниль       | В каких биомах генерируется структура, по имени в реестре или типу словаря биомов. Действует на любую структуру, кроме городов Края: Край в этой версии — один биом                                                        |
| `structureBiomesAreBlacklist`   | список `structure=true` или `structure=false` | `false`      | Направление списка биомов для каждой структуры                                                                                                                                                                             |
| `structureSpawns`               | список `structure=entity:weight:least:most`   | ваниль       | Мобы, которых порождает структура, что бы ни говорил биом вокруг. Такой список ведут только храмы, монументы и крепости Нижнего мира; пустая строка после знака равенства запрещает этой структуре порождать что-либо своё |
| `structureSpawners`             | список `structure=entity`                     | ваниль       | Что порождает спавнер внутри ванильной структуры; через запятую — случайный выбор для каждого спавнера. Ставят спавнер четыре: подземелья, шахты, крепости Нижнего мира и крепости                                         |
| `structureAt`                   | список `structure=x,z`                        | нет          | Закрепляет структуру в точном месте. См. [Структуры в точных местах](07-generating-the-world.md#структуры-в-точных-местах)                                                                                                 |
| `structureMost`                 | список `structure=count`                      | нет          | Сколько структур одного вида может держать измерение. Это значение читают только деревни, и закреплённая через `structureAt` основывается всё равно                                                                        |

Ванильные структуры можно выключить по имени, для каждого измерения отдельно. Размещением управляют четыре списка вида `structure=value`, по одному на строку. `structureSpacing` — насколько далеко друг от друга они засеваются. `structureSeparation` — ближайшее допустимое расстояние между двумя. `structureMinDistanceFromSpawn` — с какого удаления они начинаются. `structureBiomes` вместе с `structureBiomesAreBlacklist` — где им разрешено быть.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Не каждая структура понимает каждую настройку. Шаг действует на храмы, монументы, особняки, города Края и крепости. Для `mineshafts` число означает один чанк из стольких, а не сетку: именно так их размещает ваниль. Разделение действует на монументы, особняки, города Края и крепости, а также на деревни, для которых это наименьшее число чанков между одной деревней и следующей, что бы ни допускала сетка. `structureMost` ограничивает, сколько структур одного вида может быть в измерении, `villages=100`: как только столько основано, новые не основываются, куда бы их ни ставила сетка, а деревня, закреплённая через `structureAt`, основывается всё равно. Читают его только деревни. Биомы действуют на все структуры, кроме городов Края, потому что Край в этой версии — один биом и выбирать не из чего. Города Края всё равно сами выбирают место внутри сетки. Садятся они только на внешний остров, чья поверхность достаёт до y60. Увеличение шага их разрежает, но над пустотой не поставит. Крепости Нижнего мира сидят на фиксированной сетке, скрытой ванилью. На них действуют только списки биомов и расстояния от точки появления. У деревень свои `villageSpacing`, `villageBiomes` и остальное.

`structureSpawns` заменяет порождаемых структурой мобов, что бы ни говорил биом вокруг; записывается как `structure=namespace:entity:weight:least:most`, через запятую:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Такой список в этой версии есть только у храмов, монументов и крепостей Нижнего мира. Деревни расставляют жителей из самих частей, а шахты, крепости и города Края обходятся спавнерами и расставленными мобами. Пустая строка после знака равенства, как у monuments выше, останавливает собственный спавн этой структуры.

`structureSpawners` говорит, кого порождает спавнер внутри ванильной структуры; записывается как `structure=namespace:entity`, через запятую для случайного выбора на каждый спавнер:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Спавнер ставят четыре ванильные структуры: комната подземелья, коридор шахты, тронный зал крепости Нижнего мира и зал портала крепости. Каждая затрагивается отдельно, поэтому спавнеры, поставленные другими модами, не трогают никогда. Подземелья обычно выбирают из списка, куда моды добавляют через Forge, так что если назвать их здесь, этот выбор тоже переходит к вашему списку.

Шаг решает, где структура засевается, поэтому его изменение в уже существующем мире оставляет то, что там есть, и ставит новые по другой сетке.

### Спавн мобов

*что делает каждая группа*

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

| Настройка                     | Тип                       | По умолчанию | Что делает                                                                                                                                                                                                                    |
| ----------------------------- | ------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | float                     | `1.0`        | Множитель появления враждебных на поверхности днём, `1.0` — ваниль, так что дневное появление на поверхности можно отключить, не трогая пещеры                                                                                |
| `surfaceNightMonsterRate`     | float                     | `1.0`        | То же для поверхности ночью                                                                                                                                                                                                   |
| `undergroundDayMonsterRate`   | float                     | `1.0`        | То же под землёй днём                                                                                                                                                                                                         |
| `undergroundNightMonsterRate` | float                     | `1.0`        | То же под землёй ночью                                                                                                                                                                                                        |
| `monsterCap`                  | int                       | `-1`         | Сколько враждебных может быть загружено одновременно. В ванили 70, а `-1` оставляет как есть                                                                                                                                  |
| `creatureCap`                 | int                       | `-1`         | То же для мирных животных. В ванили 10                                                                                                                                                                                        |
| `ambientCap`                  | int                       | `-1`         | То же для летучих мышей и подобных. В ванили 15                                                                                                                                                                               |
| `waterCreatureCap`            | int                       | `-1`         | То же для спрутов. В ванили 5                                                                                                                                                                                                 |
| `monsterSpawnLight`           | int                       | `-1`         | Наибольший уровень блочного света, который терпит появление враждебного, поверх ванильных проверок. `0` — современное правило, при котором факел полностью защищает пещеру; `-1` оставляет ванильный бросок                   |
| `skyAnimals`                  | boolean                   | `true`       | `true`: мирные мобы селятся на земле, которую мир Rubic генерирует выше окна рельефа, прежде всего на небесных островах. `false`: животные и летучие мыши остаются на земле внизу. Спавнеры не смотрят ни на то, ни на другое |
| `threatItems`                 | список `item=level,count` | нет          | Предметы, поднимающие счёт угрозы носителя, с необязательным `,each` или `,batch`: `each`, по умолчанию, добавляет уровень за каждый предмет вплоть до `count`; `batch` — по разу за каждые полные `count` штук               |
| `threatLevels`                | список int                | нет          | Счёт, с которого начинается каждая полоса, по возрастанию, так что `10, 25, 50` даёт три полосы. Пусто — уровень угрозы выключен                                                                                              |
| `threatMost`                  | int                       | `-1`         | Ограничивает счёт. `-1` — без ограничения                                                                                                                                                                                     |
| `threatSpawnRate`             | float                     | `1.0`        | Масштабирует появление враждебных в пределах 128 блоков от носителя в верхней полосе, поверх остальных множителей; нижние полосы берут пропорциональную долю                                                                  |
| `threatNotice`                | float, блоки              | `0.0`        | На сколько блоков дальше враждебные мобы, включая ванильных, видят носителя в верхней полосе; тоже распределяется по нижним полосам                                                                                           |
| `threatSays`                  | список `band=message`     | нет          | Строки, показываемые жёлтым, когда полоса самого игрока меняется; полоса `0` — строка для падения ниже первой                                                                                                                 |

Частота и пределы спавна мобов, по биомам. Спавн враждебных масштабируется через `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` и `undergroundNightMonsterRate`. Каждый — множитель, где `1.0` это ваниль. Дневной спавн на поверхности можно выключить, не трогая пещеры. Пределы — это `monsterCap`, `creatureCap` для мирных животных, `ambientCap` для летучих мышей и подобного, `waterCreatureCap` для спрутов. Ванильные значения: 70, 10, 15 и 5. `-1` оставляет предел в покое. `monsterSpawnLight` вдобавок к ванильным проверкам ограничивает освещение от блоков, при котором враждебный моб ещё может заспавниться: `0` — современное правило, когда факел полностью защищает пещеру, а `-1`, по умолчанию, оставляет ванильный бросок. `skyAnimals` решает, селятся ли мирные мобы на земле, которую мир Rubic создаёт над своим окном рельефа, прежде всего на небесных островах: `true`, по умолчанию, оставляет ванильные стада там, где лежит верхний блок, а `false` держит животных и летучих мышей на земле под окном. Спавнеры не смотрят ни на то, ни на другое.

Уровень угрозы оценивает, что носит каждый игрок, и даёт миру ответить. `threatItems` перечисляет учитываемые предметы записями `item=level,count` с необязательным `,each` или `,batch` в конце: `each`, по умолчанию, добавляет уровень за каждый предмет, но считает не больше `count` штук, а `batch` добавляет уровень один раз за каждые `count` штук, только целыми партиями. `count` выше размера стопки предмета урезается до размера стопки, так что полная стопка — самое большее, что может учесть одна запись, а предмет может нести метаданные, как `minecraft:dye:4`. Носителем считается каждая загруженная сущность с предметами, а не только игроки: основной инвентарь, броня и вторая рука игрока, при установленном Baubles — слоты, которые он занимает, выброшенная стопка, всё с инвентарём предметов, как мул с сундуком или грузовая вагонетка, и предметы в руках и броня любого другого моба, так что область остаётся опасной вокруг того, что там лежит, едет или ходит. Игроки в творческом режиме и наблюдатели не набирают ничего. `threatLevels` — очки, с которых начинается каждая полоса, по возрастанию, так что `[10, 25, 50]` даёт три полосы, а `threatMost` ограничивает очки, `-1` оставляет их без предела. Очки снимаются каждые пять секунд. `threatSpawnRate` масштабирует спавн враждебных мобов в пределах 128 блоков от носителя в верхней полосе, поверх остальных множителей, а нижние полосы получают пропорциональную долю изменения: `2.0` удваивает его наверху и добавляет треть в первой полосе из трёх. `threatNotice` — на сколько блоков дальше враждебные мобы, включая ванильных, замечают носителя в верхней полосе, снова пропорционально разделённые по нижним полосам. `threatSays` — строки, показываемые жёлтым при смене собственной полосы игрока, записями `band=message`, где полоса `0` — строка для падения ниже первой полосы. Вариант сущности может задать `threatLeast`, чтобы спавниться естественным образом лишь пока носитель в пределах 128 блоков находится в этой полосе или выше. Пустой любой из двух списков выключает уровень угрозы.

### Посадка структур

*что делает каждая группа*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Настройка             | Тип                     | По умолчанию                                      | Что делает                                                                                                                                                         |
| --------------------- | ----------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureAdaptation` | список `structure=mode` | деревни и особняки `beard_thin`, остальное `none` | К каким структурам подстраивается рельеф и как: деревни, крепости, шахты, монументы и особняки. Режимы — `none`, `bury`, `beard_thin`, `beard_box` и `encapsulate` |

`structureAdaptation` решает, к каким структурам подстраивается рельеф и как; записывается как `structure=mode`, например `"mansions=bury"`, `"monuments=none"`, и охватывает деревни, крепости, шахты, монументы и особняки. Режимов пять, те же, что в современных версиях: `none`, `bury`, `beard_thin`, `beard_box` и `encapsulate`. Деревни и особняки идут как `beard_thin`, если не переопределено, а всё остальное — как `none`, если не названо. Храмы пока назвать нельзя, потому что они ставят себя только по мере постройки, и рельефу попросту не к чему подстраиваться вовремя.

### Посадка деревень

*что делает каждая группа*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Настройка           | Тип     | По умолчанию | Что делает                                                                                                                                                                                                                                                             |
| ------------------- | ------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | boolean | `false`      | `true`: переделывает то, как деревни выбирают землю и садятся на неё: выровненные дороги, посаженные здания, обвалованные кольца и всё остальное, что описано в этом разделе. Уложенное остаётся навсегда. `false`: деревни выбирают землю и садятся на неё как обычно |

**Уложенное остаётся навсегда.** Она перекраивает рельеф прямо во время создания мира, поэтому всё, что она поместила в сохранение, там и останется. Деревню из старой сборки новая не переделает и не починит, поэтому два мира на одном сиде, созданные на разных версиях мода, не совпадут, а деревни в мире — снимок того дня, когда сгенерировались эти чанки.

`terrainAdaptation` переделывает то, как деревни выбирают землю и садятся на неё; перенесено по духу из того, как современные версии сажают свои структуры, и доведено дальше. Деревня закладывается только в чанке, где земля меняется не больше чем на десять блоков, и никогда ближе восьми чанков к другой деревне; области, где такого чанка нет, не закладывают ничего. Колодец садится на самую низкую землю, которой касается его собственное основание, и вся деревня смещается вместе с ним, так что всё остальное выравнивается уже от него.

Дороги планируются по мере укладки. Поверхность следует самой низкой естественной земле по всей ширине дороги: бугры срезаются, ямы засыпаются. Уклон не превышает одного блока на шаг, а короткие провалы перекрываются досками. Покрытие дороги подбирается под землю, по которой она идёт: тропинки по земле, песчаник по песку, обожжённая глина в биомах меса, гравий по камню и по гравию, доски над водой. Деревня в пустыне получает песчаниковые улицы вместо просёлка, и дороги больше не пропадают там, где земля не трава. Там, где две дороги пересекаются, они сходятся на меньшей из двух высот: только высота, до которой дотягиваются обе, не оставляет между ними ступени.

Каждая постройка садится на блок выше дороги, к которой обращена. Уровень берут с уже уложенной дороги либо предсказывают, на какую землю она ляжет. Ступени у порога поэтому лежат на поверхности дороги, а дверь стоит за ними. Постройка, под которой где-либо понадобилось бы больше двух блоков подсыпанной земли, здесь не строится: она сдвигается вдоль дороги до двенадцати блоков в поисках самой пологой посадки и снимается совсем, если такой нет. Деревни на изломанной земле выходят реже, зато без построек на постаментах. Кольцо вокруг постройки подсыпается со стороны склона вниз и срезается со стороны вверх, ещё на блок мельче кольцом дальше.

Фермы сохраняют ванильный уровень земли. Фонарные столбы стоят на высоте дороги, которую освещают, а не обочины рядом, и под ними досыпается земля там, где дорога идёт выше обочины; ванильные факельные столбы в план не попадают, потому что эти их заменяют. Земля под каждой постройкой досыпается до ближайшей опоры тем же материалом, на котором постройка стоит. Стены и дверные проёмы прорезаются в склонах, земля снимается с крыш. Любое дерево, стоящее в постройке, срубается целиком: листва уходит вместе со стволом, но листва уцелевшей ветки остаётся при ней. Особняки и разбросанные постройки (храмы, хижины, иглу) подчиняются тому же требованию ровной земли, прежде чем им позволят встать.

Это переделывает сам рельеф по ходу создания. Мир, сгенерированный при `terrainAdaptation` в значении `true`, отличается от сгенерированного при `false` — то же предупреждение несут и современные версии. По умолчанию стоит `false`, пока пак не попросит.

### Коренная порода

*что делает каждая группа*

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

| Настройка                           | Тип                     | По умолчанию                     | Что делает                                                                                                                                                                                                           |
| ----------------------------------- | ----------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                 | `false`                          | Заменяет рваный коренной слой у дна мира ровными слоями. Только новые чанки, пока `flatBedrockRetrogen` не `true`. `false`: коренной слой остаётся рваным                                                            |
| `flatBedrockRetrogen`               | boolean                 | `false`                          | `true`: выравнивает бедрок и в уже существующих чанках. Каждый чанк обрабатывается один раз и это запоминает; отменить нельзя — исходный рисунок нигде не записан. `false`: существующие чанки сохраняют свой бедрок |
| `flatBedrockRetrogenKey`            | текст                   | `0000`                           | Измените его, чтобы каждый чанк снова подходил для выравнивания. Уже существующие чанки затрагиваются только при `flatBedrockRetrogen` в значении `true`                                                             |
| `bedrockLayers`                     | int                     | `1`                              | Сколько слоёв коренной породы остаётся                                                                                                                                                                               |
| `flatBedrockRoof`                   | boolean                 | `false`                          | `true`: выравнивает и потолок из бедрока там, где он у измерения есть, например крышу Нижнего мира. `false`: потолок остаётся как есть                                                                               |
| `flatBedrockFiller`                 | блок                    | пусто                            | Чем заменяется убранная коренная порода. Пусто — выбор по измерению: камень, адский камень, камень Края                                                                                                              |
| `flatBedrockFillers`                | список `dimension=блок` | значения для Нижнего мира и Края | Заполнитель для отдельного измерения; перекрывает `flatBedrockFiller` для названных измерений                                                                                                                        |
| `flatBedrockDimensions`             | список int              | `0`, Верхний мир                 | Измерения, в которых выравнивается. Пустой список означает все                                                                                                                                                       |
| `flatBedrockDimensionsAreBlacklist` | boolean                 | `false`                          | `true`: выравнивание пропускает названные измерения. `false`: действует только на них                                                                                                                                |
| `flatBedrockBiomes`                 | список имён биомов      | нет                              | Биомы, в которых выравнивается коренная порода, по обычному имени, полному имени в реестре, короткому пути или типу словаря биомов с `#`, в любом регистре букв. Пусто — любой биом                                  |
| `flatBedrockBiomeTypes`             | список типов словаря    | нет                              | Типы словаря биомов, в которых выравнивается, вместе с `flatBedrockBiomes`: `OCEAN`, `RIVER`, `MOUNTAIN` и прочие                                                                                                    |
| `flatBedrockBiomesAreBlacklist`     | boolean                 | `false`                          | `true`: выравнивание пропускает названные биомы. `false`: действует только на них                                                                                                                                    |

`flatBedrock` заменяет неровный слой ровными, по измерениям и по биомам, с блоком-заполнителем на ваш выбор. `flatBedrockRetrogen` делает то же с уже существующими чанками. Отменить это нельзя: исходный узор нигде не записан. `bedrockLayers` задаёт, сколько слоёв остаётся. `flatBedrockRoof` делает и потолок там, где он у измерения есть. `flatBedrockFiller` — то, чем заменяется убранная коренная порода: оставьте пустым, чтобы выбирать по измерению, либо назовите свой для каждого через `flatBedrockFillers`. Каких измерений и биомов это касается, задают `flatBedrockDimensions`, `flatBedrockBiomes` и `flatBedrockBiomeTypes`, а `flatBedrockDimensionsAreBlacklist` и `flatBedrockBiomesAreBlacklist` превращают эти списки в исключения.

### Замедление вдали

*что делает каждая группа*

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

Сущности стоят серверу дороже всего остального, и большинство из них далеко от любого игрока. `slowDistantEntities` даёт чанку без игрока в пределах `slowDistance` блоков один тик из `slowRate`. Всё в нём по-прежнему движется, плавает, горит и исчезает — только медленнее. Ни одна сущность не остаётся совсем без тиков.

| Ключ                  | Обяз. | Значение                                       | По умолчанию          | Что делает                                                                                                                       |
| --------------------- | ----- | ---------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | нет   | boolean                                        | `true`                | `true`: замедляется вообще всё. `false`: не замедляется ничего                                                                   |
| `slowedKinds`         | нет   | список из `items`, `experience`, `projectiles` | `{items, experience}` | Каким видам достаётся меньше тиков. Всё, что думает само, замедляется иначе и здесь не называется. Машины не замедляются никогда |
| `slowDistance`        | нет   | int, от 64                                     | `192`                 | На каком удалении от ближайшего игрока чанк замедляется                                                                          |
| `slowRate`            | нет   | int, от 1 до 20                                | `4`                   | Один тик из стольких достаётся замедленному чанку. `1` не замедляет ничего                                                       |
| `neverSlowed`         | нет   | список имён сущностей                          | нет                   | Их не трогают, как бы далеко они ни были                                                                                         |
| `slowRecheck`         | нет   | int, от 1 до 100                               | `20`                  | Как часто заново вычисляется расстояние до ближайшего игрока                                                                     |

Всё, что думает само, обрабатывается иначе и в `slowedKinds` не называется вовсе. Это любой моб, животное, житель и голем, из какого бы мода он ни был. Тиков ему не урезают никогда, потому что игрок может увидеть, как он идёт. Вместо этого он тикает каждый тик, но думает реже. Ту часть его разума, что решает, чем заняться дальше, — она же и самая дорогая, — спрашивают один раз из `slowRate`, а не каждый третий тик. Он так же движется, падает, тонет, горит и прокладывает путь, просто реже меняет решение, пока рядом никого нет. Смотреть тут не на что: ни шагов рывками, ни догоняния. Тот, к кому игрок подойдёт, вернётся к обычному поведению раньше, чем попадёт в поле зрения. Раз это нельзя заметить, это и не выбор: происходит везде, где замедление включено вообще.

То, чему урезают тики, всё равно стареет обычным темпом. У выброшенного предмета и у сферы опыта свой счётчик исчезновения. Его двигают даже в тот тик, который замедленный чанк не берёт. Так что предмет по-прежнему лежит на земле пять минут, а не двадцать. Уменьшается только то, что он делает каждый тик, но никогда не то, сколько он живёт.

Намеренно удерживаемый чанк не замедляется никогда, как бы далеко он ни был. Это чанки, которые держит чанклоадер. Весь смысл его держать — чтобы внутри всё продолжало работать. Ферма, оставленная без хозяина, работает в расчётном темпе. Чанки вокруг точки появления мира к ним не относятся, потому что их никто не просил, поэтому они замедляются как везде.

Чанк замедляется или не замедляется целиком, поэтому то, что внутри, ведёт себя как должно: предметы падают в ту же кучу, моб по-прежнему идёт за соседним. Каждый игрок считается сам за себя, поэтому у того, кто ушёл в одиночку, вокруг остаётся тихое место, где бы он ни был. Кое-что оставляют в покое, как бы далеко оно ни было: то, на чём едут, что названо, приручено, на поводке, светится, защищено от исчезновения, под эффектом или уже гонится за игроком. Машины — тоже. Это касается любого мира, включая добавленный модом.

### Наблюдение за работой с чанками

*что делает каждая группа*

При `worldgenDebug` в значении `true` строка каждые сто раундов говорит, на что мир тратит работу с чанками. Сколько чанков создано с нуля и сколько пришлось вернуть после того, как их отпустили. Сколько из возвращённых пришло с диска, а не из очереди, ещё ждущей записи. Сколько файлов регионов открывалось и как часто их закрывали все разом. И наибольшее число удерживаемых чанков и незавершённых записей за всё время. Всё это написано ради одного вопроса: где генерация земли тратит время — в самой генерации или в возвращении той же земли обратно. Задайте `true` перед большой предгенерацией, а после неё `false`.

За ней идут ещё три строки. Одна про запись чанков в хранилище, одна про их освещение. Третья разделяет создание самой земли на грунт, убранство от игры и убранство от каждого мода, с названными худшими пятью. Тогда медленный мир читается как четыре отдельные статьи расходов, а не одна, и ответственный мод называется, а не угадывается.

### Создание земли заранее

*что делает каждая группа*

Достаточно велико, чтобы иметь собственный раздел, см. [Предгенерация](07-generating-the-world.md#предгенерация).

### Блоки, ждущие своей очереди

*что делает каждая группа*

Растекание воды, застывание лавы и рост посевов — всё это блоки, которые чего-то ждут, прежде чем сработать. Игра держит их в одной куче. При каждой записи чанка она проходит эту кучу от края до края в поисках тех немногих, что принадлежат ему. Чем больше их в мире, тем медленнее каждая запись — даже если в записываемом чанке их нет вовсе. Теперь они отсортированы по своему чанку. Сортировка выбрасывается и делается заново, как только куча меняется или раунд идёт дальше. Запись чанка смотрит лишь на горстку вокруг.

### Запас для блоков в чанке

*что делает каждая группа*

Чанк хранится срезами, и каждый срез держит список видов блоков в нём, начиная с места на шестнадцать. Переход за шестнадцать означает создание списка побольше и копирование всех четырёх тысяч блоков среза, потом снова на тридцати двух и снова на шестидесяти четырёх. Земля с несколькими сортами камня и руды проходит все эти пороги, поэтому это делается четырежды ради небольшого запаса. Теперь при первом же переполнении берётся сразу самый крупный из этих размеров: одно копирование вместо четырёх, ценой нескольких килобайт на срез, который через мгновение и так пойдёт в дело.

### Подготовка чанков к записи

*что делает каждая группа*

Прежде чем записать чанк, его переводят в дисковую форму. Это проход по каждому блоку с поиском каждого в таблице по имени. Земля идёт длинными участками одного и того же, и один поиск повторяется тысячи раз ради одного камня. Теперь ответ на предыдущий сохраняется и берётся снова, если следующий блок тот же. Выключить это нельзя, потому что взвешивать нечего: ответ в обоих случаях один и тот же.

### Запись чанков

*что делает каждая группа*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Настройка          | Тип        | По умолчанию | Что делает                                                                                                                                                                                        |
| ------------------ | ---------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | int, чанки | `100`        | Сколько готовых чанков может ждать записи, прежде чем писатель перестанет отдыхать сотую долю секунды после каждого и начнёт писать так быстро, как может. `0` — отдыхать всегда, как делает игра |

Игра пишет готовые чанки в собственном потоке, по одному, отдыхая сотую долю секунды после каждого. Это держит её примерно на сотне чанков в секунду, каким бы быстрым ни был диск. Пока кто-то играет, этого достаточно. Пока земля создаётся пачками — близко не достаточно, и незаписанные чанки копятся в памяти. `hurryWritesAbove` говорит, сколько может ждать, прежде чем она перестанет отдыхать и начнёт писать так быстро, как может. `100` — значение по умолчанию, совпадающее с точкой, где игра сама начинает придерживать генерацию; `0` оставляет отдых всегда, как делает игра. Пока ждущих немного — а это каждый обычный момент игры, — не меняется ничего.

На каждую уборку мусора пишется своя строка: какой сборщик отработал, сколько занял, сколько было занято до и после и сколько места у игры было на тот момент. Если это место меняется, об этом говорят: рост места сам по себе и вызывает самые долгие из этих пауз. Игра, запущенная с меньшим местом, чем ей в итоге нужно, будет останавливаться ради его наращивания снова и снова — в моменты, никак не связанные с тем, чем она занята. Запуск с максимально разрешённым местом избавляет от этого полностью.

Последняя строка говорит, сколько рабочего мусора выброшено с прошлого раза, сколько заняла уборка и во сколько проходов. И какую долю разрешённого места игра держит сейчас. Создание земли по своей природе выбрасывает очень много: каждый чанк перед записью превращается в свежие массивы. Уборка идёт между раундами, а не во время них, и потому проявляется как рывок, а не как время в счётчиках выше.

### Чанки точки появления

*что делает каждая группа*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Настройка          | Тип                       | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------ | ------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | int, блоки                | `128`        | На каком расстоянии от точки появления мира, в блоках, чанки держатся загруженными независимо от того, есть ли там кто-нибудь. B блоков держат `r = (B + 8) / 16` чанков в каждую сторону от чанка появления, всего `(2r+1)²`, а при запуске мир подготавливает вокруг него `(2r+9)²` чанков. `128` — как делает игра: 289 удерживаемых и 625 подготовленных, а `0` — не держать и не подготавливать ни одного |
| `spawnChunkRadii`  | список `dimension=blocks` | нет          | Радиус для отдельного измерения; перекрывает `spawnChunkRadius` для названных измерений                                                                                                                                                                                                                                                                                                                        |

Игра держит чанки вокруг точки появления загруженными независимо от того, есть там кто-то или нет: модам нужно место, которое тикает всегда. Это 128 блоков в каждую сторону, около 289 чанков, и в самой игре это не настраивается. `spawnChunkRadius` задаёт это расстояние. `128` — то, что делает игра, и значение по умолчанию; меньшее число держит меньший якорь, а `0` не держит ничего, так что область появления выгружается как любая другая. `spawnChunkRadii` задаёт радиус для отдельного измерения, записью `dimension=blocks`, по одной на строку, и перекрывает `spawnChunkRadius` для названных измерений.

Держит их только измерение, зарегистрированное как хранящее свою точку появления, а в самой игре это лишь Верхний мир: ни Нижний мир, ни Край их никогда не держали, так что задавать им это бессмысленно. Измерение, добавленное модом, держит их, только если мод об этом попросил, а мод, который попросил, часто тащит вторые 289 чанков, которых пак никогда не хотел. Остаётся ли мир загруженным вообще — отдельная вещь, которой это не касается: измерение, помеченное модом как остающееся загруженным, остаётся загруженным и при `0`, оно просто перестаёт держать чанки. Большинству модов, использующих точку появления как якорь, нужно, чтобы там что-то было, а не 289 чанков этого, так что небольшое число обычно оставляет их работать, а `0` нет.

### Пустой мир

*что делает каждая группа*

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

| Настройка                         | Тип        | По умолчанию      | Что делает                                                                                                                                                                            |
| --------------------------------- | ---------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean    | `false`           | Генерирует пустой мир с площадкой в точке появления и не даёт появляться мобам, животным, структурам и всему, что иначе сгенерировал бы там мод. `false`: мир генерируется как обычно |
| `voidPlatformBlock`               | блок       | `minecraft:stone` | Из чего сделана площадка                                                                                                                                                              |
| `voidPlatformSize`                | int, блоки | `9`               | Ширина площадки; округляется вниз до нечётного числа, чтобы она стояла по центру точки появления                                                                                      |
| `voidPlatformHeight`              | int        | `64`              | На какой высоте над дном мира стоит площадка                                                                                                                                          |
| `voidWorldDimensions`             | список int | `0`, Верхний мир  | Какие измерения опустошаются. Площадку получает только Верхний мир                                                                                                                    |
| `voidWorldDimensionsAreBlacklist` | boolean    | `false`           | `true`: названные измерения как раз и оставляют в покое. `false`: пустыми делаются только названные измерения                                                                         |

`voidWorld` генерирует пустой мир с площадкой в точке появления. Мобы, животные, структуры и всё, что иначе сгенерировал бы мод, останавливаются. Блок, размер и высота площадки — это `voidPlatformBlock`, `voidPlatformSize` и `voidPlatformHeight`; размер округляется вниз до нечётного числа блоков, чтобы площадка стояла по центру точки появления. `voidWorldDimensions` выбирает, какие миры опустошаются, по умолчанию только обычный, а `voidWorldDimensionsAreBlacklist` превращает список в тот, что надо оставить в покое. Нижний мир и Край опустошаются так же, как обычный. Неважно, те ли это, что строит эта версия, или те, которыми их заменил мод. Площадка даётся только Верхнему миру — путь в опустошённый Нижний мир или Край пак обеспечивает сам. В опустошённом Крае нет ни дракона, ни кристаллов, ни фонтана из коренной породы: бой, который их строит, так и не начинается.

### Дракон

*что делает каждая группа*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Настройка     | Тип     | По умолчанию | Что делает                                                                                                                                                                                                                          |
| ------------- | ------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`       | `true`: происходит всё это вообще: дракон, полоса босса, кристаллы, фонтан, на котором он стоит, и возрождение, которое игрок запустил бы кристаллами Края. `false`: ничего из этого не происходит. Принадлежит группе `structures` |

`dragonFight` принадлежит группе `structures` и решает, происходит ли всё это вообще. Дракон, полоса босса, кристаллы, фонтан под ним и возрождение, которое игрок запустил бы кристаллами Края. Опустошённый Край обходится без него, пока пак не попросит, а обычный Край его имеет, пока пак не скажет иначе, так что `dragonFight` стоит задавать в обе стороны.

### Рельеф

*что делает каждая группа*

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

| Настройка                       | Тип               | По умолчанию                     | Что делает                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------------------- | ----------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | строка            | пусто                            | Тип мира, с которым создаётся каждый новый мир, что бы ни выбрали на экране создания: `default`, `largebiomes`, `amplified`, `customized` или добавленный модом. Выделенный сервер записывает его в `server.properties` как `level-type` до загрузки миров, если только `level-type` уже не называет один из `worldTypeExceptions`. Пусто — выбор остаётся за тем, кто создаёт мир |
| `worldTypeExceptions`           | список типов мира | `flat`, `debug_all_block_states` | Выборы, которые `worldType` оставляет в силе                                                                                                                                                                                                                                                                                                                                       |
| `worldSeed`                     | строка            | пусто                            | Сид, с которым создаётся каждый новый мир, записанный так, как его вводили бы: число берётся как есть, всё остальное превращается в число так же, как это делает игра. Выделенный сервер записывает его в `server.properties` как `level-seed` до загрузки миров                                                                                                                   |
| `terrainWorldTypes`             | список типов мира | нет                              | Каким типам мира вообще передаются настройки рельефа. Пусто — всем                                                                                                                                                                                                                                                                                                                 |
| `terrainWorldTypesAreBlacklist` | boolean           | `false`                          | `true`: названные типы мира как раз и оставляют в покое. `false`: правило действует только на названные типы мира                                                                                                                                                                                                                                                                  |

`worldType` решает, каким будет новый мир, что бы ни выбрали на экране создания: `default`, `largebiomes`, `amplified`, `customized` или добавленный модом вроде `biomesop` или `realistic`. Пак, построенный вокруг одного типа мира, называет его здесь, и каждый новый мир создаётся таким. Пусто, значение по умолчанию, оставляет выбор тому, кто создаёт мир. Уже существующий мир сохраняет свой тип, а незнакомое имя попадает в лог и игнорируется. `worldTypeExceptions` называет выборы, которые остаются в силе, — для начала плоский мир и отладочный, — потому что пак, которому нужен один тип мира, редко хочет отнять суперплоский у того, кто что-то тестирует; а тому, кто создаёт мир, в чате, уже внутри, сообщают, что тип выбрал пак. Это сообщение определяет конфиг через `tellWorldType`, а не пак, поэтому играющий может выключить его для себя, и никакой пак не включит обратно. При смене типа настройки, с которыми создавался мир, отбрасываются: писались они под прежний тип.

`worldSeed` решает, с каким сидом создаётся каждый новый мир, что бы ни набрали на экране создания. Пишется так же, как набирался бы: число используется как есть, а всё остальное превращается в число тем же способом, каким игра превращает слово в число, поэтому и `Hollow Ridge`, и `-4172144997902289642` допустимы и оба всегда дают один и тот же мир. Пусто, значение по умолчанию, оставляет выбор тому, кто создаёт мир. Уже существующий мир сохраняет сид, с которым создан, поэтому это решает только то, что достанется новому. Пак, построенный вокруг одной карты, называет её сид здесь, и каждый мир, созданный с этим паком, — эта карта.

`generatorOptions` формирует сам Верхний мир: уровень моря, лавовые океаны и все шумы рельефа, в том же формате, который пишет тип мира customized. Применяется к миру при создании и никогда после, поэтому уже существующий мир остаётся ровно таким, каким был. Мир, уже несущий собственные настройки, их сохраняет, а лог называет использованную строку. Выделенный сервер записывает их в `server.properties` как `generator-settings` до загрузки миров.

Тип мира, который несёт собственные настройки и никогда не смотрит на настройки мира, — как делает realistic у Quark, — получает настройки пака, влитые в собственные, поэтому форма, ради которой он строился, сохраняется, пока пак не попросит другого.

`terrainWorldTypes` называет типы мира, которым настройки отдаются вообще: `default`, `customized`, `biomesop`, `realistic` и так далее, а `terrainWorldTypesAreBlacklist` превращает это в список тех, кого надо оставить в покое. Пусто, значение по умолчанию, означает все типы мира. Пак, который формирует обычный мир, но хочет оставить тип мира от мода ровно таким, каким мод его сделал, называет его здесь — и на этом всё: ничего не вливается, ничего не передаётся, а собственный экран настройки мода остаётся открытым. Имена сверяются с тем типом мира, с которым мир был создан, так что названный здесь несуществующий тип просто никогда не совпадёт и ничего не стоит.

Всё сказанное ниже про Biomes O' Plenty происходит только если этот мод установлен, потому что работу делает совместимость, которая грузится только при его наличии. Без него нет и типа мира `biomesop`, чтобы его выбрать, а пак, который его называет, остаётся с тем типом мира, с которым мир на самом деле создан.

В мире Biomes O' Plenty те же настройки переводятся в слова, которые читает этот мод — второй их копии паку не нужно. `biomeSize` становится одним из его пяти размеров, настройки шума и масштаба проходят как есть, а всё, чего он не читает, опускается со строкой в логе об этом. Этот мод читает намного меньше, чем тип мира customized, и вообще никогда не читает из своих настроек уровень моря, пещеры, озёра и переключатели структур — их передают ему напрямую, а пак задаёт их так же, как для любого другого мира.

Две вещи он решает сам. Реки выходят из его собственных слоёв и настройки не имеют, поэтому `riverSize` там ничего не значит. И где на самом деле сидят океаны, горы и области — это тоже его слои, достижимые только через `landScheme`, `tempScheme`, `rainScheme` и `biomeSize` — пак формирует тот мир в терминах того мода, а не типа мира customized. Мир из одного биома паку по-прежнему доступен: заблокируйте все биомы и назовите нужный как `default` шаблона — это работает на его типе мира так же, как на любом другом.

Всё остальное, что делает пак, — блокировка биомов и руды, замена блоков, плоская коренная порода, размещение структур, собственная генерация, — через эту строку не проходило вовсе и работает одинаково на любом типе мира.

#### Ключи generatorOptions

*каждый ключ и его значение по умолчанию*

Для Верхнего мира `generatorOptions` — это JSON-объект, записанный строкой с экранированными кавычками. Ключ, которого в нём нет, сохраняет значение по умолчанию из этой таблицы. Он действует для типа рельефа `overworld` у измерения и для типа мира `customized`; пресет суперплоского мира сохраняет собственный формат, которого эта таблица не касается.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Те же ключи, записанные обычным JSON, каждый со значением по умолчанию:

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

| Ключ                      | Тип     | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------- | ------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | float   | `684.412`    | Горизонтальный масштаб основного шума рельефа                                                                                                                                                                                                                                                                                                                         |
| `heightScale`             | float   | `684.412`    | Вертикальный масштаб основного шума рельефа                                                                                                                                                                                                                                                                                                                           |
| `upperLimitScale`         | float   | `512.0`      | Масштаб шума, ограничивающего рельеф сверху                                                                                                                                                                                                                                                                                                                           |
| `lowerLimitScale`         | float   | `512.0`      | Масштаб шума, ограничивающего рельеф снизу                                                                                                                                                                                                                                                                                                                            |
| `depthNoiseScaleX`        | float   | `200.0`      | Масштаб шума глубины по x                                                                                                                                                                                                                                                                                                                                             |
| `depthNoiseScaleZ`        | float   | `200.0`      | Масштаб шума глубины по z                                                                                                                                                                                                                                                                                                                                             |
| `depthNoiseScaleExponent` | float   | `0.5`        | Не действует: шум глубины в игре его игнорирует, так что его изменение ничего не меняет. Оставлен, чтобы настроенная строка мира, которая его содержит, читалась как написана                                                                                                                                                                                         |
| `mainNoiseScaleX`         | float   | `80.0`       | Насколько основной шум растянут по x                                                                                                                                                                                                                                                                                                                                  |
| `mainNoiseScaleY`         | float   | `160.0`      | Насколько основной шум растянут по y                                                                                                                                                                                                                                                                                                                                  |
| `mainNoiseScaleZ`         | float   | `80.0`       | Насколько основной шум растянут по z                                                                                                                                                                                                                                                                                                                                  |
| `baseSize`                | float   | `8.5`        | Базовая высота рельефа                                                                                                                                                                                                                                                                                                                                                |
| `stretchY`                | float   | `12.0`       | Насколько рельеф растянут по вертикали                                                                                                                                                                                                                                                                                                                                |
| `seaLevel`                | int     | `63`         | Высота Y, до которой заполнены океаны                                                                                                                                                                                                                                                                                                                                 |
| `useLavaOceans`           | boolean | `false`      | `true`: океаны заливаются лавой вместо воды. `false`: океаны заполняются водой                                                                                                                                                                                                                                                                                        |
| `oceanFluid`              | строка  | пусто        | Жидкость, из которой состоят океаны, реки и заполнение ниже уровня моря: любой id жидкости, например `minecraft:lava` или жидкость из пака вроде `mypack:molten_ruby`; у неё должен быть блок. Пусто — вода, а при `useLavaOceans`, равном true, — лава; этот ключ главнее `useLavaOceans`. Незагруженная жидкость записывается в лог, и тогда решает `useLavaOceans` |
| `useWaterLakes`           | boolean | `true`       | `true`: водные озёра генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                           |
| `waterLakeChance`         | int     | `4`          | Шанс водных озёр, один к стольким; чем больше, тем реже                                                                                                                                                                                                                                                                                                               |
| `useLavaLakes`            | boolean | `true`       | `true`: лавовые озёра генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                          |
| `lavaLakeChance`          | int     | `80`         | Шанс лавовых озёр, один к стольким; чем больше, тем реже                                                                                                                                                                                                                                                                                                              |
| `useCaves`                | boolean | `true`       | `true`: пещеры генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                                 |
| `useRavines`              | boolean | `true`       | `true`: овраги генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                                 |
| `useDungeons`             | boolean | `true`       | `true`: подземелья генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                             |
| `dungeonChance`           | int     | `8`          | Попыток создать подземелье на чанк                                                                                                                                                                                                                                                                                                                                    |
| `useStrongholds`          | boolean | `true`       | `true`: крепости генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                               |
| `useVillages`             | boolean | `true`       | `true`: деревни генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                                |
| `useMineShafts`           | boolean | `true`       | `true`: заброшенные шахты генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                      |
| `useTemples`              | boolean | `true`       | `true`: храмы, иглу и хижины ведьм генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                             |
| `useMonuments`            | boolean | `true`       | `true`: океанские монументы генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                    |
| `useMansions`             | boolean | `true`       | `true`: лесные особняки генерируются. `false`: не генерируются                                                                                                                                                                                                                                                                                                        |
| `biomeDepthWeight`        | float   | `1.0`        | Вес собственной базовой высоты каждого биома                                                                                                                                                                                                                                                                                                                          |
| `biomeDepthOffset`        | float   | `0.0`        | Смещение, добавляемое к базовой высоте каждого биома                                                                                                                                                                                                                                                                                                                  |
| `biomeScaleWeight`        | float   | `1.0`        | Вес собственного разброса высот каждого биома                                                                                                                                                                                                                                                                                                                         |
| `biomeScaleOffset`        | float   | `0.0`        | Смещение, добавляемое к разбросу высот каждого биома                                                                                                                                                                                                                                                                                                                  |
| `fixedBiome`              | int     | `-1`         | Числовой ID биома, который получает каждая колонна; -1 означает «нет»                                                                                                                                                                                                                                                                                                 |
| `biomeSize`               | int     | `4`          | Размер биомов в шагах увеличения: обычно 4, для больших биомов 6                                                                                                                                                                                                                                                                                                      |
| `riverSize`               | int     | `4`          | Размер рек в шагах увеличения                                                                                                                                                                                                                                                                                                                                         |
| `dirtSize`                | int     | `33`         | Земля: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                           |
| `dirtCount`               | int     | `10`         | Земля: жил на чанк                                                                                                                                                                                                                                                                                                                                                    |
| `dirtMinHeight`           | int     | `0`          | Земля: минимальная высота Y                                                                                                                                                                                                                                                                                                                                           |
| `dirtMaxHeight`           | int     | `256`        | Земля: максимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `gravelSize`              | int     | `33`         | Гравий: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                          |
| `gravelCount`             | int     | `8`          | Гравий: жил на чанк                                                                                                                                                                                                                                                                                                                                                   |
| `gravelMinHeight`         | int     | `0`          | Гравий: минимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `gravelMaxHeight`         | int     | `256`        | Гравий: максимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `graniteSize`             | int     | `33`         | Гранит: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                          |
| `graniteCount`            | int     | `10`         | Гранит: жил на чанк                                                                                                                                                                                                                                                                                                                                                   |
| `graniteMinHeight`        | int     | `0`          | Гранит: минимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `graniteMaxHeight`        | int     | `80`         | Гранит: максимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `dioriteSize`             | int     | `33`         | Диорит: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                          |
| `dioriteCount`            | int     | `10`         | Диорит: жил на чанк                                                                                                                                                                                                                                                                                                                                                   |
| `dioriteMinHeight`        | int     | `0`          | Диорит: минимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `dioriteMaxHeight`        | int     | `80`         | Диорит: максимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `andesiteSize`            | int     | `33`         | Андезит: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                         |
| `andesiteCount`           | int     | `10`         | Андезит: жил на чанк                                                                                                                                                                                                                                                                                                                                                  |
| `andesiteMinHeight`       | int     | `0`          | Андезит: минимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `andesiteMaxHeight`       | int     | `80`         | Андезит: максимальная высота Y                                                                                                                                                                                                                                                                                                                                        |
| `coalSize`                | int     | `17`         | Уголь: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                           |
| `coalCount`               | int     | `20`         | Уголь: жил на чанк                                                                                                                                                                                                                                                                                                                                                    |
| `coalMinHeight`           | int     | `0`          | Уголь: минимальная высота Y                                                                                                                                                                                                                                                                                                                                           |
| `coalMaxHeight`           | int     | `128`        | Уголь: максимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `ironSize`                | int     | `9`          | Железо: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                          |
| `ironCount`               | int     | `20`         | Железо: жил на чанк                                                                                                                                                                                                                                                                                                                                                   |
| `ironMinHeight`           | int     | `0`          | Железо: минимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `ironMaxHeight`           | int     | `64`         | Железо: максимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `goldSize`                | int     | `9`          | Золото: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                          |
| `goldCount`               | int     | `2`          | Золото: жил на чанк                                                                                                                                                                                                                                                                                                                                                   |
| `goldMinHeight`           | int     | `0`          | Золото: минимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `goldMaxHeight`           | int     | `32`         | Золото: максимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `redstoneSize`            | int     | `8`          | Редстоун: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                        |
| `redstoneCount`           | int     | `8`          | Редстоун: жил на чанк                                                                                                                                                                                                                                                                                                                                                 |
| `redstoneMinHeight`       | int     | `0`          | Редстоун: минимальная высота Y                                                                                                                                                                                                                                                                                                                                        |
| `redstoneMaxHeight`       | int     | `16`         | Редстоун: максимальная высота Y                                                                                                                                                                                                                                                                                                                                       |
| `diamondSize`             | int     | `8`          | Алмазы: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                          |
| `diamondCount`            | int     | `1`          | Алмазы: жил на чанк                                                                                                                                                                                                                                                                                                                                                   |
| `diamondMinHeight`        | int     | `0`          | Алмазы: минимальная высота Y                                                                                                                                                                                                                                                                                                                                          |
| `diamondMaxHeight`        | int     | `16`         | Алмазы: максимальная высота Y                                                                                                                                                                                                                                                                                                                                         |
| `lapisSize`               | int     | `7`          | Лазурит: размер жилы в блоках                                                                                                                                                                                                                                                                                                                                         |
| `lapisCount`              | int     | `1`          | Лазурит: жил на чанк                                                                                                                                                                                                                                                                                                                                                  |
| `lapisCenterHeight`       | int     | `16`         | Высота Y, вокруг которой центрированы жилы лазурита                                                                                                                                                                                                                                                                                                                   |
| `lapisSpread`             | int     | `16`         | Насколько жилы лазурита разбросаны выше и ниже центра                                                                                                                                                                                                                                                                                                                 |

### Сервер

*что делает каждая группа*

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

Эту группу решает `control.server`: строки `server.properties`, которые может задать пак, а также игровой режим, сложность и команды в мире, открытом для сети. На выделенном сервере каждое значение, заданное паком здесь, записывается в `server.properties` при запуске сервера, так что файл показывает, что действует, а то, что сервер уже прочитал, выставляется ему и напрямую. Одиночный мир принимает то, что есть у встроенного сервера, как сказано в каждой строке. Пусто, а для чисел `-1`, оставляет значение сервера, а при `control.server`, равном `off`, каждая строка остаётся такой, какой её задал сервер.

| Настройка              | Тип                                                             | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------- | --------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` или `spectator` | пусто        | Режим, в котором запускается каждый новый мир; в одиночной игре применяется только при создании. Выделенный сервер при каждом запуске ставит всем мирам режим из своего `server.properties`, поэтому там режим пака записывается в `server.properties` (`gamemode` и `hardcore`) до загрузки миров. `hardcore` — это выживание плюс флаг хардкора, общий для всего сохранения, а `creative` вдобавок включает читы |
| `worldLanCommands`     | boolean                                                         | `true`       | `true`: игрок, открывающий одиночный мир для сети, может разрешить пользоваться командами всем, кто зайдёт. `false`: делает кнопку читов на экране «Открыть для сети» серой и неактивной и держит её в значении `false`; мир тогда открывается без команд, как бы это ни запрашивалось, включая `/publish`                                                                                                         |
| `worldDifficulty`      | список                                                          | нет          | Закрепляет сложность: `peaceful`, `easy`, `normal` или `hard`. Сложность без измерения действует на все измерения, а строка `dimension=difficulty` перекрывает её для этого измерения. Выделенный сервер записывает сложность Верхнего мира в `server.properties` как `difficulty`                                                                                                                                 |
| `worldForceGameMode`   | boolean                                                         | пусто        | `true`: возвращать входящего игрока каждый раз в игровой режим сервера, строка `force-gamemode`. Одиночный мир, открытый для сети, тоже это принимает. `false`: входящего игрока в игровой режим сервера не возвращают                                                                                                                                                                                             |
| `worldPvp`             | boolean                                                         | пусто        | `true`: игроки могут ранить друг друга, строка `pvp`. Одиночный мир тоже это принимает. `false`: не могут                                                                                                                                                                                                                                                                                                          |
| `worldFlight`          | boolean                                                         | пусто        | `true`: оставлять в покое, а не выкидывать игрока, который летает в режиме выживания, строка `allow-flight`. Одиночный мир тоже это принимает. `false`: игрока, летающего в режиме выживания, выкидывают                                                                                                                                                                                                           |
| `worldSpawnProtection` | int, -1 и больше                                                | `-1`         | Сколько блоков вокруг точки появления могут застраивать только операторы, строка `spawn-protection`, 0 — без защиты. Точку появления защищает только выделенный сервер                                                                                                                                                                                                                                             |
| `worldNether`          | boolean                                                         | пусто        | `true`: в Нижний мир можно попасть, строка `allow-nether`. `false` закрывает его и в одиночном мире                                                                                                                                                                                                                                                                                                                |
| `worldCommandBlocks`   | boolean                                                         | пусто        | `true`: командные блоки работают, строка `enable-command-block`. В одиночном мире они и так работают, а `false` отключает их и там                                                                                                                                                                                                                                                                                 |
| `worldIdleTimeout`     | int, -1 и больше                                                | `-1`         | Сколько минут игрок может бездействовать, прежде чем его выкинут, строка `player-idle-timeout`, 0 — никогда. Одиночный мир тоже это принимает                                                                                                                                                                                                                                                                      |
| `worldMotd`            | текст                                                           | пусто        | Строка под названием сервера в списке серверов, строка `motd`. Одиночный мир, открытый для сети, показывает её вместо имени владельца и названия мира                                                                                                                                                                                                                                                              |
| `worldMaxSize`         | int, от -1 до 29999984                                          | `-1`         | Как далеко, в блоках от центра, может заходить граница мира, строка `max-world-size`. Одиночный мир тоже это принимает                                                                                                                                                                                                                                                                                             |
| `worldStructures`      | boolean                                                         | пусто        | `true`: новый мир генерирует структуры, строка `generate-structures` и выбор «Генерация структур» на экране мира. Применяется только при создании мира. `false`: новый мир не генерирует структуры                                                                                                                                                                                                                 |
| `worldSpawnMonsters`   | boolean                                                         | пусто        | `true`: появляются враждебные мобы, строка `spawn-monsters`. `false` останавливает их и в одиночном мире                                                                                                                                                                                                                                                                                                           |
| `worldSpawnAnimals`    | boolean                                                         | пусто        | `true`: появляются животные, строка `spawn-animals`. `false` останавливает их и в одиночном мире                                                                                                                                                                                                                                                                                                                   |
| `worldSpawnNpcs`       | boolean                                                         | пусто        | `true`: появляются жители, строка `spawn-npcs`. `false` останавливает их и в одиночном мире                                                                                                                                                                                                                                                                                                                        |
| `worldViewDistance`    | int, от -1 до 32                                                | `-1`         | На сколько чанков вокруг игрока выделенный сервер отправляет ему мир, строка `view-distance`. Одиночный мир вместо этого следует дальности прорисовки                                                                                                                                                                                                                                                              |
| `worldBuildHeight`     | int, от -1 до 256                                               | `-1`         | Самая высокая y, на которую можно поставить блок, строка `max-build-height`, округляется до кратного 16 от 64 до 256. Одиночный мир тоже это принимает                                                                                                                                                                                                                                                             |

**`worldGameMode`** (группа `server`): `survival`, `hardcore`, `creative`, `adventure` или `spectator`. Применяется только при создании мира; существующие миры не трогаются, как и смена режима потом. `hardcore` — выживание плюс ванильный флаг хардкора, общий для всего сохранения; `creative` заодно открывает команды, как галочка на экране создания. Экран создания открывается с уже выставленным режимом (и сидом пака); игрок волен поменять их там, но при создании пак вернёт своё. `adventure` и `spectator` на этом экране не предлагаются и ставятся в момент создания мира.

**`worldLanCommands`** (группа `server`): `true` (по умолчанию) оставляет экран «Открыть для сети» таким, как в ванильной игре. `false` делает на нём кнопку читов серой и неактивной и держит её выключенной, так что игрок, открывший мир для сети, не сможет выдать команды всем, кто зайдёт. На стороне сервера мир тогда тоже открывается без команд, кто бы о них ни просил, включая `/publish`. Настройка касается только открытия для сети; выделенный сервер она не затрагивает.

**`worldDifficulty`** (группа `server`): `peaceful`, `easy`, `normal` или `hard`. Значение без измерения действует во всех измерениях; строки `dimension=difficulty` (`-1=hard`) перекрывают его по измерениям. Фиксация держится и против меню паузы. Пустое значение (по умолчанию) оставляет сложность игроку.

### Логирование

*что делает каждая группа*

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

| Настройка              | Тип     | По умолчанию | Что делает                                                                                                                        |
| ---------------------- | ------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | boolean | `true`       | `true`: писать в лог первую блокировку каждого мода и типа руды. `false`: ничего не пишется в лог                                 |
| `logBlockedBiomes`     | boolean | `true`       | `true`: писать в лог число заблокированных биомов по каждому моду. `false`: в лог ничего не пишется                               |
| `logBlockedGenerators` | boolean | `true`       | `true`: записывает первую блокировку каждого мода и генератора. `false`: ничего не записывается                                   |
| `logBlockedRecipes`    | boolean | `true`       | `true`: записывает по каждому моду, что было заблокировано. `false`: счёт в лог не пишется                                        |
| `logBlockReplacements` | boolean | `true`       | `true`: писать в лог первое выполнение каждой замены и общий итог, когда мир нагоняет обработку. `false`: ничего не пишется в лог |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` и `logBlockReplacements` каждый раз записывают в лог первый случай, когда что-то отвергли, чтобы вы видели, что правило блокировки на самом деле поймало, а не гадали по тому, чего не хватает. Это первое, что стоит включить, когда правило вроде бы не делает ничего или делает слишком много.

Операторам пишут в чат, когда пак записывает ошибки. Конфиг мода может сообщать им и о предупреждениях:

| Настройка         | Категория | По умолчанию | Что делает                                                                                                                                                                 |
| ----------------- | --------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`   | `false`      | `true`: операторам также один раз сообщается, какие паки записали предупреждения, при входе или как только предупреждение записано. `false`: им сообщают только об ошибках |

### Рецепты

*что делает каждая группа*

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

| Настройка             | Тип                           | По умолчанию | Что делает                                                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | ----------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | boolean                       | `false`      | `true`: убирает все рецепты верстака, кроме рецептов модов из `recipeWhitelist`. В белом списке по умолчанию только `minecraft`, так что ванильные рецепты остаются, а рецепты всех остальных модов убираются; впишите пространство имён своего пака, чтобы сохранить его рецепты. Добавления CraftTweaker и GroovyScript выживают всегда. `false`: рецепты верстака остаются как есть |
| `recipeWhitelist`     | список id модов               | `minecraft`  | Моды, чьи рецепты верстака выживают                                                                                                                                                                                                                                                                                                                                                    |
| `blockedRecipeMods`   | список id модов               | нет          | Моды, чьи рецепты верстака убираются начисто, что бы ни говорил белый список                                                                                                                                                                                                                                                                                                           |
| `blockFurnaceRecipes` | boolean                       | `false`      | `true`: то же для рецептов печи; мод читается по производимому предмету. `false`: ни один рецепт печи не убирается                                                                                                                                                                                                                                                                     |
| `furnaceWhitelist`    | список id модов               | `minecraft`  | Моды, чьи рецепты печи выживают                                                                                                                                                                                                                                                                                                                                                        |
| `blockedFurnaceMods`  | список id модов               | нет          | Моды, чьи рецепты печи убираются начисто                                                                                                                                                                                                                                                                                                                                               |
| `recipeMatch`         | `recipe`, `output` или `both` | `recipe`     | Откуда читается id мода при блокировке рецептов верстака: из имени самого рецепта, из производимого предмета или из обоих — тогда блокирует, если совпало любое, и щадит, если любое в белом списке                                                                                                                                                                                    |

`blockRecipes` и `blockFurnaceRecipes` удаляют всё, кроме модов из их белых списков. В обоих белых списках по умолчанию только `minecraft`, так что ванильные рецепты остаются, а рецепты всех остальных модов убираются; впишите пространство имён собственного пака, чтобы сохранить его рецепты. Добавления CraftTweaker и GroovyScript выживают всегда, что бы ни говорил белый список. Белые списки — это `recipeWhitelist` и `furnaceWhitelist`; `blockedRecipeMods` и `blockedFurnaceMods` работают в обратную сторону и удаляют рецепты названного мода, что бы ни говорил белый список. `recipeMatch` решает, откуда читается id мода при блокировке рецептов крафта: `recipe`, значение по умолчанию, берёт имя самого рецепта, `output` — предмет, который он делает, а `both` блокирует, если совпало любое, и щадит, если любое есть в белом списке.

#### Перезагрузка рецептов

*что делает каждая группа*

Рецепты обычно читаются один раз, при запуске. Одна настройка в конфиге мода позволяет `/rdplserver reload` прочитать их заново:

| Настройка | Категория | По умолчанию | Что делает                                                                                                                                                                                                                   |
| --------- | --------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload`  | `false`      | `true`: `/rdplserver reload` также заново применяет изменения рецептов крафта, печки и словаря руд. Рецепты, добавленные другим модом или скриптом, не затрагиваются. `false`: для любого из этих изменений нужен перезапуск |

Файл, который заменяет целый рецепт, всё равно требует перезапуска, и лог его называет. Игрокам нужно перезайти, чтобы увидеть изменённые рецепты в книге рецептов и JEI.

Несколько других вещей тоже ждут перезапуска: тип сущности с `kind` и определение блока или предмета с `container`. Лог называет каждое, что было добавлено, изменено или удалено. Генераторы запускаются заново сразу после сканирования паков, а игроки на сервере, у которых есть мод, обновляют свою сторону сами. При включённом `vanillaClients` они этого не делают.

---

[Содержание](../../HOWTO.md#русский) · [← Назад](09-control-1.md) · [Далее →](10-other-mods.md)
