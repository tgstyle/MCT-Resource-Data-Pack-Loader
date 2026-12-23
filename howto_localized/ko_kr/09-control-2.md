[목차](../../HOWTO.md#한국어) · [← 이전](09-control-1.md) · [다음 →](10-other-mods.md)

## 그룹별 역할

*제어*

### 광석

*그룹별 역할*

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

| 설정                             | 유형                | 기본값          | 설명                                                                                                                                                                                                                                                                     |
| -------------------------------- | ------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockOres`                      | 불리언              | `false`         | `true`: `oreWhitelist`에 있는 모드를 제외하고, 모든 모드와 Minecraft의 광석 생성을 막습니다. Forge의 광석 생성 이벤트를 거치는 생성만 막을 수 있으며, Minecraft와 대부분의 모드가 해당하지만 전부는 아닙니다. `false`: 광석이 정상적으로 생성되며 아무것도 막지 않습니다 |
| `oreWhitelist`                   | 모드 id 목록        | `["minecraft"]` | `blockOres`가 `true`인 동안에도 광석 생성이 허용되는 모드                                                                                                                                                                                                                |
| `oreTypes`                       | 광석 유형 목록      | 없음            | 차단을 적용할 광석 유형이며 `COAL`, `IRON` 같은 Forge 이름으로 씁니다. 비어 있으면 모든 유형입니다                                                                                                                                                                       |
| `oreTypesAreBlacklist`           | 불리언              | `true`          | `true`이면 `oreTypes`의 유형이 막힙니다. `false`이면 그 유형만 생성됩니다                                                                                                                                                                                                |
| `blockOreDimensions`             | 정수 목록           | 없음            | 광석 차단을 적용할 차원이며, 비어 있으면 모든 차원입니다. 범위 밖의 차원은 전혀 건드리지 않으므로, 오버월드는 차단된 채로 그곳에서는 다른 모드의 광석이 생성됩니다                                                                                                       |
| `blockOreDimensionsAreBlacklist` | 불리언              | `false`         | `true`: 나열된 차원은 그대로 둡니다. `false`: 나열된 차원에만 적용됩니다                                                                                                                                                                                                 |
| `prospectItems`                  | `item=entries` 목록 | 없음            | 웅크린 플레이어가 손에 든 채 블록을 부수면 `vein` 형태의 월드젠 항목을 탐사하는 아이템입니다. 형식은 아래 문단에 있습니다                                                                                                                                                |
| `prospectItemsAreBlacklist`      | 불리언              | `false`         | `true`이면 각 아이템의 목록은 그 아이템이 읽지 않는 항목이 됩니다. `false`이면 각 아이템의 목록은 그 아이템이 읽는 항목이 됩니다                                                                                                                                         |
| `prospectWear`                   | 정수                | `2`             | 탐사로 부술 때 도구가 입는 마모가 보통의 몇 배인지 정합니다. `2`(두 배)가 허용되는 최솟값이며, 내구도가 없는 아이템은 마모되지 않습니다                                                                                                                                  |
| `prospectSlow`                   | 정수                | `2`             | 태그가 붙은 아이템을 든 웅크린 플레이어가 블록을 부수는 데 걸리는 시간이 몇 배 늘어나는지 정합니다. `1`이 보통 속도입니다                                                                                                                                                |
| `prospectDrops`                  | 불리언              | `false`         | `true`이면 탐사 모드에서 부순 블록도 드롭하고 경험치를 줍니다. `false`이면 표본이 소모됩니다                                                                                                                                                                             |

**판독.** `prospectItems` 항목은 `item=entry|entry[,radius in chunks]`로 쓰며, 모든 광맥 항목은 `item=*[,radius]`로 씁니다. 반경의 기본값은 8입니다. 이런 아이템을 손에 들고 웅크린 채 블록을 부수는 플레이어는 읽은 항목마다 `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>`라는 메시지를 받습니다. 방향은 부순 블록에서 가장 가까운 시드된 광맥까지의 여덟 방위 중 하나이며 좌표는 알려 주지 않습니다. 블록이 이미 광맥의 영향 범위 안에 있으면 `at this location`, 반경 안에 시드된 것이 없으면 `No sign of anything here`입니다. 광석 이름은 항목의 `prospectAs`로 정하고, 없으면 파일 이름을 씁니다. 판독은 생성이 하는 것과 같은 굴림을 재현하므로 아직 만들어지지 않은 땅에 대해서도 정확하며, 태그가 붙은 아이템은 툴팁에서 무엇을 탐사하는지 알려 줍니다.

### 생물 군계

*그룹별 역할*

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

| 설정                               | 유형                | 기본값        | 설명                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------- | ------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | 불리언              | `false`       | `true`: `biomeWhitelist`에 있는 모드의 생물 군계를 제외하고 모든 생물 군계의 생성을 막습니다. 차단된 생물 군계는 완성된 생물 군계 지도에서 교체되며, 이것이 바다, 버섯 섬, 메사 변종, 정글, 언덕, 해안을 막을 수 있는 유일한 방법입니다. 모두 차단하면 오버월드는 저절로 공허 월드가 됩니다. `false`: 생물 군계가 평소처럼 생성됩니다 |
| `biomeWhitelist`                   | 모드 id 목록        | `minecraft`   | `blockBiomes`가 `true`여도 생물 군계가 계속 생성되는 모드. 팩의 생물 군계는 팩의 네임스페이스를 사용합니다                                                                                                                                                                                                                            |
| `biomeNames`                       | 생물 군계 이름 목록 | 없음          | 소유자나 화이트리스트와 상관없이 이름으로 적용할 생물 군계입니다. `Birch Forest` 같은 친숙한 이름, 전체 레지스트리 이름, `mesa` 같은 경로만 쓴 이름, 또는 `#` 생물 군계 사전 유형을 대소문자 구분 없이 씁니다                                                                                                                         |
| `biomeNamesAreBlacklist`           | 불리언              | `true`        | `true`이면 `biomeNames`의 이름이 막힙니다. `false`이면 그 이름만 생성됩니다                                                                                                                                                                                                                                                           |
| `blockBiomeDimensions`             | 정수 목록           | `0`, 오버월드 | 생물 군계 차단을 적용할 차원입니다. 비어 있으면 모든 차원입니다                                                                                                                                                                                                                                                                       |
| `blockBiomeDimensionsAreBlacklist` | 불리언              | `false`       | `true`이면 차단이 나열된 차원을 건너뜁니다. `false`이면 나열된 차원에만 적용됩니다                                                                                                                                                                                                                                                    |

`blockBiomes`와 `biomeWhitelist`는 모드 단위로, `biomeNames`와 `biomeNamesAreBlacklist`는 이름 단위로 작동합니다. 차단된 생물 군계는 완성된 생물 군계 지도에서 교체되며, 바다, 버섯 섬, 메사 변종, 정글, 언덕, 해안은 모드가 편집할 수 있는 목록 밖에서 선택되므로 이것이 그 생물 군계들을 막을 수 있는 유일한 방법입니다. 모든 생물 군계를 차단하면 오버월드는 저절로 공허 월드가 됩니다. `blockBiomeDimensions`는 이 모든 것을 특정 차원으로 제한하며 비어 있으면 모든 차원입니다. `blockBiomeDimensionsAreBlacklist`는 그 목록을 제외 목록으로 바꿉니다.

`biomeNames`, `biomeWhitelist`, `flatBedrockBiomes`도 일반 이름 외에 패턴과 조합 항목을 받습니다. 아래 예시는 메사를 차단하고, 이름이 `ocean`으로 끝나는 모든 생물 군계와, 이름에 `ocean`이 들어 있으면서 춥거나 심해인 생물 군계를 차단합니다.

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

| 항목                  | 맞는 대상                                                                                                                                                        |
| --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<패턴>"}` | 전체 레지스트리 이름(예: `minecraft:deep_ocean`)이 패턴 전체와 맞는 생물 군계입니다. `biomeWhitelist`에서 이 항목은 모드 id가 아니라 생물 군계 자체를 검사합니다 |
| `{"and": [<항목>]}`   | 안에 든 모든 항목과 맞는 생물 군계입니다                                                                                                                         |
| `{"or": [<항목>]}`    | 안에 든 항목 중 하나 이상과 맞는 생물 군계입니다                                                                                                                 |

`and`나 `or` 안의 항목은 위 형식의 일반 이름이거나 다른 객체입니다. 올바르지 않은 정규 표현식은 파일, 목록, 패턴과 함께 로그에 남기고 그 항목을 무시합니다. 등록된 생물 군계와 맞지 않는 패턴도 로그에 남깁니다. 전체 표는 참조 문서를 보세요.

#### 생물 군계별 지형지물과 호수

*각 그룹이 하는 일*

**생물 군계 항목은 월드 지형지물을 뺄 수 있고 호수를 더할 수 있습니다.** `settings` 안의 `biomes` 객체는 생물 군계마다 항목을 받으며, 항목 이름은 `minecraft:plains`, 경로만 적은 `plains`, 친근한 이름, 또는 `#SANDY` 같은 `#` 생물 군계 유형입니다. `remove_features`는 그 항목이 가리키는 생물 군계에서 생성을 멈출 지형지물의 목록입니다. `lakes`는 그 생물 군계에 선택한 블록으로 된 호수를 더합니다.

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

| 키                | 타입    | 기본값 | 역할                                                                                                                                                                                      |
| ----------------- | ------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | id 목록 | 없음   | 항목이 가리키는 생물 군계에서 생성을 취소할 지형지물입니다. 아래 표에 없는 id는 알려진 id 목록과 함께 한 번 로그에 남기고 무시합니다                                                      |
| `lakes`           | 객체    | 없음   | `block`으로 된 호수를 그 생물 군계에 더합니다. 청크 채우기가 끝날 때 바닐라 호수 생성기가 배치합니다. 바닐라 물 호수와 마찬가지로 마을이 있는 청크에는 호수가 생기지 않습니다             |
| `lakes.block`     | 블록 id | 없음   | 호수를 채울 블록으로, `minecraft:water`, `minecraft:lava` 또는 다른 블록입니다. 필수입니다                                                                                                |
| `lakes.chance`    | 정수    | `4`    | 청크 `chance`개마다 하나꼴로 호수가 생깁니다. 바닐라의 `waterLakeChance`와 같으며, `1`이면 모든 청크입니다. 호수는 무작위 위치 하나에 시도하며, 놓을 자리가 없으면 아무것도 놓지 않습니다 |

| 지형지물 id                   | 생성이 멈추는 것          |
| ----------------------------- | ------------------------- |
| `minecraft:tree`              | 나무                      |
| `minecraft:flower`            | 꽃                        |
| `minecraft:grass`             | 키 큰 풀과 고사리         |
| `minecraft:dead_bush`         | 마른 덤불                 |
| `minecraft:mushroom`          | 버섯                      |
| `minecraft:big_mushroom`      | 거대 버섯                 |
| `minecraft:reed`              | 사탕수수                  |
| `minecraft:cactus`            | 선인장                    |
| `minecraft:sand`              | 모래 덩어리               |
| `minecraft:gravel`            | 자갈 덩어리               |
| `minecraft:clay`              | 점토 덩어리               |
| `minecraft:lily_pad`          | 수련                      |
| `minecraft:pumpkin`           | 호박 덩어리               |
| `minecraft:desert_well`       | 사막 우물                 |
| `minecraft:ice_spike`         | 얼음 가시                 |
| `minecraft:fossil`            | 화석                      |
| `minecraft:forest_rock`       | 이끼 낀 바위              |
| `minecraft:lake_water`        | 물 호수                   |
| `minecraft:lake_lava`         | 용암 호수                 |
| `minecraft:dungeon`           | 던전                      |
| `minecraft:animals`           | 청크와 함께 생성되는 동물 |
| `minecraft:freeze`            | 지표면의 얼음과 눈 층     |
| `minecraft:nether_fire`       | 네더의 불                 |
| `minecraft:nether_glowstone`  | 네더 발광석 덩어리        |
| `minecraft:nether_lava`       | 네더 용암                 |
| `minecraft:nether_lava_small` | 작은 네더 용암 웅덩이     |
| `minecraft:nether_magma`      | 네더 마그마               |

지형지물은 생성 중인 청크의 한 지점에 있는 생물 군계로 판단하므로, 생물 군계 경계에 걸친 청크는 그 한 생물 군계를 따라 전체가 정해집니다. `minecraft:lake_water`와 `minecraft:lake_lava`는 월드 생성기가 스스로 만드는 호수를 막고, `lakes`가 더한 호수는 그대로 남깁니다.

### 생성기

*그룹별 역할*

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

| 설정                                   | 유형                                 | 기본값        | 설명                                                                                                                                                                                                                                                         |
| -------------------------------------- | ------------------------------------ | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockWorldGenerators`                 | 불리언                               | `false`       | `true`: 다른 모드가 자체 월드 생성기로 생성하는 것을 막습니다. 모드는 이 방식으로 Forge 이벤트에 보이지 않는 것(슬라임 섬, 동굴 수정 등)을 추가합니다. 이 모드 자체의 팩 생성은 절대 막히지 않습니다. `false`: 다른 모드의 월드 생성기가 평소처럼 실행됩니다 |
| `generatorWhitelist`                   | 모드 id 목록                         | `minecraft`   | 자체 생성기를 계속 실행할 수 있는 모드                                                                                                                                                                                                                       |
| `blockedGenerators`                    | 모드 id 또는 클래스 이름 일부의 목록 | 없음          | 화이트리스트와 상관없이 완전히 차단되는 개별 생성기                                                                                                                                                                                                          |
| `blockGeneratorDimensions`             | 정수 목록                            | `0`, 오버월드 | 적용할 차원입니다. 비어 있으면 모든 차원입니다                                                                                                                                                                                                               |
| `blockGeneratorDimensionsAreBlacklist` | 불리언                               | `false`       | `true`이면 차단이 나열된 차원을 건너뜁니다. `false`이면 나열된 차원에만 적용됩니다                                                                                                                                                                           |
| `generatorTypes`                       | 유형 목록                            | 없음          | 생성기를 소유한 쪽이 아니라 생성기가 만드는 것으로 차단합니다: `ores`, `structures`, `flora`, `lakes`, `terrain`, 또는 어디에도 맞지 않은 것을 뜻하는 `unknown`                                                                                              |
| `generatorTypesAreBlacklist`           | 불리언                               | `true`        | `true`이면 `generatorTypes`의 유형이 막힙니다. `false`이면 그 유형만 생성됩니다                                                                                                                                                                              |
| `generatorTypeMap`                     | `pattern=type` 목록                  | 없음          | 클래스 이름으로는 알 수 없는 생성기의 유형입니다. 패턴은 모드 id 또는 생성기 클래스 이름의 일부입니다. 지정한 항목은 내장 단어보다 먼저 검사되므로, 단어가 잘못 읽은 생성기도 바로잡을 수 있습니다                                                           |
| `logBlockedGenerators`                 | 불리언                               | `true`        | `true`이면 각 생성기가 처음 막힐 때 그것에 부여된 유형과 함께 기록합니다. `/rdplserver generators`는 모드별, 유형별 누적 합계를 보여 줍니다. `false`이면 이 생성기에 대한 로그 줄을 쓰지 않습니다                                                            |

`blockWorldGenerators`는 다른 모드가 자체 월드 생성기로 생성하는 것을 막습니다. 모드는 이 방식으로 Forge 이벤트에 보이지 않는 것(슬라임 섬, 동굴 수정 등)을 추가합니다. `generatorWhitelist`는 지정한 모드를 남기고, `blockedGenerators`는 개별 생성기를 지정하며, 이 모드 자체의 팩 생성은 절대 막히지 않습니다. `blockGeneratorDimensions`는 이를 특정 차원으로 제한하고, `blockGeneratorDimensionsAreBlacklist`는 그 목록을 뒤집습니다.

`generatorTypes`는 어느 모드가 소유했는지가 아니라 생성기가 만드는 것으로 차단합니다: `ores`, `structures`, `flora`, `lakes`, `terrain`, 또는 어디에도 맞지 않은 것을 뜻하는 `unknown`. `generatorTypesAreBlacklist`가 방향을 정합니다. `true`이면 목록의 유형이 차단되고, `false`이면 목록의 유형만 생성됩니다. 유형은 화이트리스트와 상관없이 차단하며 `oreTypes`와 같은 방식이므로, 모든 모드의 광석 추가는 막으면서 던전과 나무는 그대로 둘 수 있습니다.

유형은 생성기의 클래스 이름에서 정해지며, 유형별로 내장된 단어 목록과 대조합니다. 대부분의 모드는 이것으로 올바르게 읽히며 `NetherOreGenerator`는 ores, `SlimeIslandGenerator`는 structures이지만, ProjectRed의 `SimpleGenHandler`나 Draconic Evolution의 `DEWorldGenHandler`처럼 특별한 의미 없는 이름의 생성기는 `unknown`이 됩니다. `generatorTypeMap`은 이를 직접 바로잡으며, 한 줄에 `pattern=type` 하나를 쓰고 패턴은 모드 id 또는 생성기 클래스 이름의 일부입니다.

```
mrtjpcore=ores
deworldgenhandler=structures
```

지정한 항목은 내장 단어보다 먼저 검사되므로, 단어가 잘못 읽은 생성기도 바로잡을 수 있습니다. `logBlockedGenerators`를 `true`로 두면 각 생성기가 처음 차단될 때 부여된 유형과 함께 로그에 기록되고, `/rdplserver generators`는 모드와 유형별 누적 합계를 보여 줍니다.

### 대체

*그룹별 역할*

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

| 설정                                     | 유형               | 기본값  | 설명                                                                                                                                                                              |
| ---------------------------------------- | ------------------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | `block=block` 목록 | 없음    | 이미 존재하는 청크에서 교체되는 블록이며, 양쪽에 메타를 선택적으로 붙일 수 있습니다. 각 청크는 불러올 때 한 번만 처리되고 청크 자체의 데이터에 표시되므로 두 번 처리되지 않습니다 |
| `blockReplacementDimensions`             | 정수 목록          | 없음    | 적용할 차원입니다. 비어 있으면 모든 차원입니다                                                                                                                                    |
| `blockReplacementDimensionsAreBlacklist` | 불리언             | `false` | `true`이면 대체가 나열된 차원을 건너뜁니다. `false`이면 나열된 차원에만 적용됩니다                                                                                                |
| `blockReplacementMinHeight`              | 정수               | `0`     | 확인하는 가장 낮은 y                                                                                                                                                              |
| `blockReplacementMaxHeight`              | 정수               | `255`   | 확인하는 가장 높은 y                                                                                                                                                              |
| `blockReplacementKey`                    | 문자열             | `0000`  | 이 값을 바꾸면 모든 청크가 대체 과정을 다시 거칩니다                                                                                                                              |

`blockReplacements`는 이미 존재하는 청크의 블록을 교체하며, 한 줄에 `block=block` 하나를 쓰고 양쪽에 메타를 선택적으로 붙일 수 있습니다.

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

각 청크는 디스크에서 불러올 때 한 번만 처리되고 청크 자체의 데이터에 표시되므로 두 번 처리되지 않습니다. 처음 생성되는 청크는 생성 중에 이웃 청크가 계속 그 안에 기록하므로, 곧바로 정리하지 않고 다음에 불러올 때 정리합니다. 탐험한 땅의 가장자리에 있는 청크는 정리되지만 표시되지 않으므로, 주변 땅이 생기면 다시 정리됩니다. `blockReplacementDimensions`와 `blockReplacementDimensionsAreBlacklist`는 적용 위치를 정하고, `blockReplacementMinHeight`와 `blockReplacementMaxHeight`는 살펴볼 월드의 높이 범위를 정하며, `blockReplacementKey`는 모든 청크가 다시 처리되도록 바꾸는 문자열입니다. `retrogen`이 `true`이든 아니든 실행되는데, 정리가 필요한 월드는 대개 새 광맥을 더하고 싶지 않은 월드이기 때문입니다. 블록만 교체합니다. 모드가 구조물로 생성한 것은 교체된 지형이 기록되지 않았으므로 이 방법으로 되돌릴 수 없습니다.

### 마을

*그룹별 역할*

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

| 설정                        | 유형                        | 기본값    | 설명                                                                                                                                                                                                                                                                     |
| --------------------------- | --------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageBlocks`             | `original=replacement` 목록 | 없음      | 마을 구조물을 짓는 데 쓰이는 블록이며, 다른 모든 모드가 손댄 뒤에 적용됩니다. 짝에는 확률과 조건을 붙일 수 있으며 그러면 규칙이 됩니다. 필드는 아래 표에 있습니다                                                                                                        |
| `villagePieces`             | 조각 이름 목록              | 없음      | 한 줄에 하나씩 쓰는 바닐라 마을 조각: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. 팩의 구획은 자체 템플릿 이름으로 지정하며, 다른 모드가 추가한 조각도 같습니다                                                       |
| `villagePiecesAreBlacklist` | 불리언                      | `true`    | `true`: 목록의 조각이 차단됩니다. `false`: 해당 조각만 생성되며, 화이트리스트는 바닐라 자체의 조각만 제거합니다                                                                                                                                                          |
| `villagePlotsLeast`         | 정수                        | `0`       | 마을이 만족하는 지어진 구획의 최소 수이며, 집, 농장, 팩 구획은 세지만 도로, 횃불, 우물은 세지 않습니다. 이보다 작게 배치된 마을은 몇 번 다시 키우며 가장 큰 배치가 채택됩니다. `0`이면 바닐라 그대로입니다                                                               |
| `villagePlotsBackRow`       | 불리언                      | `true`    | `true`: 마을이 자란 뒤 두 번째 단계에서 거리를 마주한 구획마다 그 바로 뒤에 거리를 향하는 구획을 하나 더 배치합니다. 같은 추첨과 같은 공간 검사를 거치므로 두 거리 사이 블록의 안쪽이 빈 채로 남지 않고 지어집니다. `false`: 두 거리 사이 블록의 안쪽은 빈 채로 남습니다 |
| `villagePlotsMost`          | 정수                        | `0`       | 가질 수 있는 최대 수이며, 최댓값에 이르면 건물도 도로도 더 늘지 않고 성장이 완전히 멈춥니다. `0`이면 바닐라 그대로입니다                                                                                                                                                 |
| `villageTieStreets`         | 불리언                      | `true`    | `true`이면 거리를 기존 마을까지 키울 수 없는 구역에는 그것과 정렬되는 가장 가까운 거리까지 직선의 연결 거리를 깝니다. `false`이면 그런 구역은 철거됩니다                                                                                                                 |
| `villageCitySpacing`        | 정수, 0에서 256             | `0`       | `terrainAdaptation`이 `true`일 때 `1`이면 월드의 모든 구역이 마을이 되는 연속 도시가 됩니다. 1.12.2에서는 `1`만 효과가 있으며, `0`과 다른 모든 숫자는 `structureSpacing`으로 마을을 배치하는 방식을 그대로 둡니다                                                        |
| `villageBlockSizes`         | `size=weight` 목록          | 없음      | 도시의 나란한 거리 사이 블록이 얼마나 깊은지이며, 광장 위치에서 구역마다 한 번 굴립니다. 비어 있으면 모든 블록이 팩에 포함된 가장 큰 구획에 맞춰집니다                                                                                                                   |
| `villageLayout`             | 문자열                      | 비어 있음 | 마을을 키우는 대신 그려 둔 거리 계획에 따라 마을을 배치하는 [도시 배치 맵](07-generating-the-world.md#도시-배치-맵) 하나 또는 그 가중치 목록을 지정합니다                                                                                                                |

마을은 다른 모든 구조물과 같은 `structure=value` 목록을 `villages`라는 이름으로 사용하므로, `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes`, `structureBiomesAreBlacklist`가 모두 마을에 적용됩니다. 블랙리스트가 아닌 `structureBiomes` 목록은 구조물 자체 목록에 없던 생물 군계도 추가하므로, 마을을 산지에 보낼 수 있습니다. 이때는 레지스트리 이름으로 지정하세요. 레지스트리 이름만 추가할 수 있기 때문입니다. 바닐라가 간격에서 8을 빼므로 간격의 하한은 9입니다. `villagePieces`는 같은 그룹에 속하므로 스위치 하나로 마을이 들어서는 위치와 마을을 짓는 재료를 모두 다루며, `villages` 그룹은 팩이 추가하는 구획만 다룹니다.

`villageBlocks`는 마을을 짓는 블록을 `original=replacement` 짝으로 교체합니다: `minecraft:cobblestone=mypack:ruby_brick`. 다른 모든 모드가 손댄 뒤에 적용되므로, 생물 군계마다 마을 재료를 바꾸는 모드에 대해서도 항상 팩이 우선합니다. 양쪽 모두 일반 블록 이름 또는 상태가 있는 이름을 받습니다. 도로는 `villagePathBlock`과 그 관련 설정으로 따로 지정합니다.

짝 뒤에 쉼표로 구분한 필드로 확률과 조건을 붙일 수 있으며, 그러면 단순한 교체가 아니라 규칙이 됩니다. `minecraft:cobblestone=minecraft:mossy_cobblestone,20`은 마을이 까는 조약돌의 5분의 1을 풍화시키고, `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand`는 집이 모래 위에 서 있는 곳의 바닥만 바꿉니다. 짝 뒤의 필드는 어떤 순서로 줘도 되며, 읽을 수 없는 필드를 지정한 항목은 절반만 적용되지 않고 통째로 거부됩니다.

| 필드     | 값              | 기본값 | 설명                                           |
| -------- | --------------- | ------ | ---------------------------------------------- |
| chance   | 정수, 1에서 100 | `100`  | 규칙이 적용되는 빈도이며 100 중의 값입니다     |
| `at=`    | 블록 이름       | 없음   | 건축 중인 위치에 이 블록이 이미 서 있을 때만   |
| `under=` | 블록 이름       | 없음   | 건축 중인 위치 바로 아래에 이 블록이 있을 때만 |

일반 짝은 조각이 무엇으로 지어야 하는지 게임에 물을 때 적용되므로, 해당 블록의 모든 벽이 한꺼번에 바뀝니다. 규칙은 블록이 실제로 놓이는 곳에서 한 위치씩 따져 보며, 이 때문에 확률과 조건이 의미를 가집니다. 규칙은 일반 짝이 적용된 뒤 놓이려는 그대로의 블록을 봅니다. 확률이 어느 위치에 적용되는지는 월드 시드와 위치 자체로 정해지므로, 몇 번을 생성해도 같은 월드는 항상 같은 블록을 풍화시킵니다.

도로에는 규칙이 적용되지 않으므로, 경사, 다리, 교차로 디자인은 여전히 도로가 놓은 그대로를 읽습니다. 템플릿 구획은 게임 방식으로 짓지 않고 자체 `.nbt` 파일을 놓으므로 규칙이 그 안까지는 닿지 않으며, 그 블록은 파일 자체의 것입니다. 일반 짝과 규칙 모두 `terrainAdaptation`이 `true`이든 아니든 작동합니다.

`villagePieces`는 바닐라 마을 조각인 `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`를 지정하며, `villagePiecesAreBlacklist`가 방향을 정하므로 바닐라의 밀밭은 빼고 집은 남기거나, 원하는 조각만 나열할 수 있습니다. 팩 구획은 자체 템플릿 이름으로 지정하며, 전체 이름 `mypack:big_house`, 또는 `big_house`만, 또는 원한다면 구획 자체의 이름으로 지정합니다. 따라서 팩이 구획 열 개를 제공하고, 월드 템플릿이 나머지 아홉 개를 건드리지 않고 그중 하나만 뺄 수 있습니다. 다른 모드가 추가한 조각도 마찬가지이며 Tektopia의 집이나 Recurrent Complex의 구획도 포함됩니다. 화이트리스트는 바닐라 자체의 조각만 제거하므로, 원하는 바닐라 조각을 나열해도 다른 모드의 조각이 조용히 삭제되지 않습니다. 모드 조각을 빼려면 블랙리스트를 쓰고 `tekhouse2` 같은 이름을 지정하세요.

`villagePlotsLeast`와 `villagePlotsMost`는 마을이 지어지는 구획 수의 범위를 정하며, 집, 농장, 팩 구획은 세지만 도로, 횃불, 우물은 세지 않습니다. 최솟값보다 작게 배치된 마을은 더 큰 크기로 몇 번 다시 키우고 가장 큰 배치가 채택되므로, 좁은 지형에서는 요청에 못 미칠 수도 있습니다. 최댓값에 이르면 마을은 성장이 완전히 멈추며 건물도 도로도 더 늘지 않습니다. 양쪽 중 어느 쪽이든 `0`이면 그 방향은 바닐라 동작을 유지합니다.

`villageTieStreets`는 설정하지 않으면 `true`이며, 거리를 기존 마을까지 이을 수 없는 구역을 위해 연결 거리를 놓습니다. 구역의 거리 끝 중 하나에서 정렬이 맞는 가장 가까운 기존 거리까지 이르는 전체 폭의 곧은 거리이며, 그 선이 도로 폭보다 길고, 112줄을 넘지 않으며, 어떤 조각도 없고, 나란한 거리 옆이 아니며, 터널을 지나지 않고, 걸을 수 있을 만큼 평평할 때 놓입니다. 이것이 없으면 그런 구역은 철거되는데, 이는 험한 지형의 도시를 광장과 거리 네 개로 묶어 두는 효과가 있습니다. `true`로 두면 구역이 이어져 계속 성장합니다. 평지의 도시에는 거의 필요하지 않으며, 큰 도시를 요청하는 팩이 그것을 얻도록 기본값이 `true`입니다. 험한 지형의 도시를 작게 유지하려면 `false`로 두세요.

`villageBlockSizes`는 도시의 나란한 거리 사이 블록이 얼마나 깊은지를 가중치가 있는 `size=weight` 항목으로 정합니다. `32=3`과 `64=1`이면 구역 넷 중 셋은 깊이 32인 블록으로, 나머지는 64로 배치합니다. 각 구역은 광장 위치에서 크기를 한 번 굴리므로 같은 월드는 항상 같은 조합이 됩니다. 거리는 길이를 따라 블록 두 개에 도로 폭을 더한 간격마다 옆길이 갈라지므로, 16인 구역은 촘촘한 격자이고 64인 구역은 성긴 격자입니다. 나란한 두 거리는 그 블록 수에 이웃 구역의 블록 수를 더한 만큼 떨어지므로, 32인 구역이 64인 구역 옆에 있으면 둘 사이는 96이 됩니다. 구역의 거리를 따라서는 그 깊이에 들어맞는 구획만 지어지며, 들어맞는 구획 중에서 구획의 확률은 가중치에 폭을 곱한 값이므로, 깊은 블록은 그것을 채우는 건물을 선호하고 폭 64인 구획은 깊이 32인 블록 앞에 서지 않습니다. 거리 길이와 광장 간격은 여전히 팩에 포함된 가장 큰 구획을 따르며, 이 덕분에 모든 구역이 도시에 이를 수 있습니다. 비어 있으면 모든 블록을 가장 큰 구획에 맞추고 거리는 이전처럼 끝에서만 갈라집니다.

`villageLayout`은 마을을 키우는 대신 그려 둔 거리 계획으로 마을을 배치하는 [도시 배치 맵](07-generating-the-world.md#도시-배치-맵)을 지정합니다. 비어 있으면 평소처럼 키웁니다. `mypack:downtown=3,mypack:harbor` 같은 가중치 목록을 쓰면 마을마다 맵을 하나씩 고르며, 가중치를 적지 않은 항목은 가중치 1로 계산합니다. 고르는 값은 마을의 위치와 월드 시드로 굴리므로, 같은 월드에서는 같은 자리에 항상 같은 맵이 나옵니다.

#### 마을 도로

*마을*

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

아래의 모든 설정은 `terrainAdaptation`이 `true`일 때만 효과가 있습니다. 모두 기본값이 비어 있거나 0이며, 이 경우 바닐라의 도로가 그대로 유지됩니다.

**블록 혼합.** 일부 블록 설정은 블록 하나 대신 혼합을 받습니다. 블록을 쉼표로 구분하고 각각 뒤에 공백과 가중치를 붙이며, 예를 들어 `"minecraft:stonebrick 3, minecraft:cobblestone 1"`처럼 씁니다. 가중치가 없는 블록은 한 번으로 셉니다. 놓이는 블록마다 월드 시드와 그 위치로 혼합을 굴리므로, 같은 월드는 항상 같은 무늬로 지어집니다. 혼합을 받는 설정은 `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock`, `villageSewerMossBlock`입니다. 그 밖의 모든 블록 설정은 혼합의 첫 번째 블록만 끝까지 사용합니다.

| 설정                         | 유형                         | 기본값              | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------- | ---------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathBlock`           | 블록                         | 비어 있음           | 도로 표면입니다. 비어 있으면 생물 군계가 쓸 블록을 유지하며, 모래 위에서는 사암, 메사에서는 굳은 점토, 흙 위에서는 잔디 길입니다                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathVergeBlock`      | 블록                         | 비어 있음           | 마을이 땅을 만들어야 하는 곳에서 도로 옆과 구획 아래의 지면을 채우는 블록입니다. 비어 있으면 지형을 따르며, 흙이 되었을 곳에는 생물 군계 고유의 채움 블록 위에 잔디를 얹어 놓습니다                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathVergeWaterBlock` | 블록                         | `minecraft:planks`  | 그 채움이 물 위에 서게 될 때 바뀌는 블록이며, 호수로 뻗은 갓길이 흙 기둥이 되지 않도록 합니다. 물 위에 남은 돌 문턱도 이 블록으로 꾸밉니다                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathCenterBlock`     | 블록                         | 비어 있음           | 도로 한가운데를 지나는 중앙선입니다. 비어 있으면 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathCenterDash`      | 숫자                         | `0`                 | 그 선을 점선으로 만듭니다. 선 N블록 뒤에 도로 1블록이 이어집니다. 월드 좌표에 맞춰 있으므로 한 도로 조각의 점선이 다음 조각으로 이어집니다. `0`이면 실선을 유지합니다                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathLineBlock`       | 블록                         | 비어 있음           | 도로와 보도 사이의 가장자리 선입니다. 비어 있으면 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathSidewalkBlock`   | 블록                         | 비어 있음           | 가장자리 선 바깥에 도로와 같은 높이로 까는 보도입니다. 비어 있으면 깔지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathSidewalkWidth`   | 숫자                         | `2`                 | `villagePathSidewalkBlock`이 설정되었을 때 보도 하나의 폭입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathExtraWidth`      | 숫자                         | `0`                 | 바닐라의 3을 넘어 도로 양쪽에 더하는 도로 블록 수입니다. 도로 조각 자체가 넓어지므로 집은 넓은 거리에서 물러나 서게 됩니다                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathMinimumWidth`    | 숫자                         | `0`                 | 깔 만한 가장 좁은 도로입니다. 전체 장식이 들어가지 않는 구간은 장식 없는 폭 3의 골목으로 내려가며, 이 폭 미만이면 아예 깔지 않고 마을은 그 구간을 비켜 배치됩니다. `0`이면 거부하지 않습니다                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathAlleyBlock`      | 블록                         | 비어 있음           | 골목의 표면입니다. 골목은 선과 보도를 둘 수 없을 만큼 좁은 도로입니다. 골목은 이어지는 거리의 보도 사이를 지나며 자체 보도는 없고, 거리와 만나는 곳에 횡단보도도 그리지 않습니다. 비어 있으면 도로 블록으로 골목을 깝니다                                                                                                                                                                                                                                                                                                                        |
| `villagePathAlleyChance`     | 숫자                         | `0`                 | 도로를 전체 거리로 넓히는 대신 골목으로 까는 확률(퍼센트)입니다. `0`이면 전체 거리가 들어가지 않는 곳에만 골목을 깔며, 실제로는 붐비는 첫 구역뿐입니다. 올리면 어떤 도로가 깔릴지가 바뀌므로 거리 그래프 전체의 모양이 달라집니다. 50에서 측정했을 때 갈라지는 교차로가 일곱 개 늘었으므로, 올린 뒤에는 결과를 확인하세요                                                                                                                                                                                                                        |
| `villagePathFlatRun`         | 숫자                         | `6`                 | 도로가 높이를 바꾸기 전에 한 높이를 유지하는 블록 수입니다. 월드 좌표에 맞춰 있으므로 이웃한 조각끼리 일치합니다. `0`이면 바닐라의 경사처럼 블록마다 높이가 바뀝니다                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathIntersects`      | 목록                         | 없음                | 교차로에 그리는 디자인이며, 팩의 `<namespace>/pathintersects/`에 있는 레지스트리 키로 지정합니다. 항목 하나면 모든 교차로를 똑같이 칠하고, 여러 개면 교차로마다 가중치로 하나를 고릅니다                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathDeadEnds`        | 목록                         | 없음                | 막다른 길이 막다른 골목을 만들지 않았을 때 어떻게 막을지이며 아래에 나열되어 있습니다. 항목 하나면 모든 막다른 길을 똑같이 막고, 여러 개면 월드 시드로 끝마다 하나를 굴립니다. 비어 있으면 막다른 길을 열어 둡니다                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampBlock`       | 블록 또는 데이터가 있는 블록 | `minecraft:fence`   | 도로를 따라 서는 가로등 기둥을 짓는 블록이며, 연석 위에 쌓습니다. 비어 있으면 가로등 기둥을 세우지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathLampHeight`      | 숫자                         | `3`                 | 머리 부분 아래에서 기둥이 서는 높이(블록 수)입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampTopBlock`    | 블록 또는 데이터가 있는 블록 | `minecraft:wool:15` | 기둥 맨 위의 머리 부분입니다. 비어 있으면 그대로 비워 둡니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampSideBlock`   | 블록 또는 데이터가 있는 블록 | `minecraft:torch`   | 머리 양쪽에 바깥을 향해 다는 조명입니다. 비어 있으면 달지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampStructure`   | 텍스트                       | 비어 있음           | 가로등 블록 세 개를 쌓는 대신 가로등 전체로 놓는 구조물 파일이며, `mypack:street_lamp`처럼 이름을 지정하고 그 팩의 `structures` 폴더에서 읽습니다. 가로등 위치를 중심으로 가장 낮은 계층이 연석에 오도록 놓이며, 놓이는 블록은 다른 것이 덮어쓰지 못하게 고정됩니다. 비어 있으면 블록을 쌓습니다                                                                                                                                                                                                                                                 |
| `villageWellStructure`       | 목록                         | 없음                | 우물 대신 광장의 중심 장식으로 놓는 구조물 파일이며, `mypack:plaza_spire=3`처럼 가중치가 있는 `name=weight` 항목으로 쓰고 그 팩의 `structures` 폴더에서 읽습니다. 우물 위치에서 우물마다 한 번 굴리므로 같은 우물은 항상 같은 것을 얻습니다. `empty=weight` 항목은 그 몫만큼 우물을 유지합니다. 고른 구조물은 우물의 6 x 6 바닥 면적을 중심으로 가장 낮은 계층이 광장 바닥에 오도록 놓이고, 그 아래 바닥은 포장되며, 놓이는 블록은 광장 장식이 건드리지 않게 고정됩니다. 더 넓은 구조물은 광장 고리 위로 퍼집니다. 항목이 없으면 우물을 짓습니다 |

도로는 가운데에서 바깥으로 장식됩니다. 중앙선, 도로, 가장자리 선, 보도 순입니다. 들어가지 않는 폭은 넘치지 않고 물러나므로, 좁은 구간은 도로를 잃기 전에 보도를 조용히 잃습니다.

`villagePathBlock`과 관련 설정은 `villageBlocks`보다 우선합니다. 지정한 도로 블록은 그대로 사용되며, 지도는 도로가 달리 스스로 골랐을 것에만 손댑니다. 비워 두면 지도가 결정하며, 이것이 팩이 생물 군계에 맞는 표면을 유지하면서 색만 바꾸는 방법입니다.

**가로등 블록은 데이터를 가집니다.** 세 가로등 블록은 일반 이름, 메타데이터가 있는 이름, 또는 중괄호 안의 블록 엔티티 데이터가 있는 이름(`minecraft:skull:1{SkullType:3}`)을 받습니다. 중괄호 안은 NBT로 읽어 블록이 놓인 뒤 블록 엔티티에 적용하며, 다른 모드의 가로등이 필요한 설정을 유지하는 방법이 이것입니다. 잘못된 NBT는 보고된 뒤 무시되며 가로등 건설을 멈추지 않습니다.

**막다른 길.** 막다른 골목을 만들지 않은 막다른 도로는 `villagePathDeadEnds`로 막으며, 월드 시드로 끝마다 방식 하나를 굴립니다. 블록이 설정되지 않은 방식은 굴림에서 빠지므로, `villagePathBridgeBarrierBlock`이 블록을 지정하기 전에는 `barrier`가 아무것도 막지 않고, 골목의 끝에는 `sidewalk`가 적용되지 않습니다.

| 값         | 설명                                                                        |
| ---------- | --------------------------------------------------------------------------- |
| `sidewalk` | 끝 줄을 보도 블록으로 포장합니다                                            |
| `barrier`  | 끝 줄을 따라 울타리 블록을 `villagePathBridgeBarrierHeight` 높이로 세웁니다 |

**교차로 디자인.** `villagePathIntersects`는 팩이 제공하는 파일을 지정하며, 각 파일은 두 도로가 만나는 곳에 무엇을 칠할지를 한 블록에 한 글자씩 글자 줄로 그린 작은 그림입니다.

`<namespace>/pathintersects/*.json`

파일의 경로가 디자인의 레지스트리 키이며, `villagePathIntersects`가 이를 지정합니다.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| 키       | 값                             | 기본값    | 설명                                                                                                                                                                                                  |
| -------- | ------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 문자열                         | 파일 이름 | 로그에 사용되는 이름                                                                                                                                                                                  |
| `weight` | 정수, 1 이상                   | `1`       | 여러 개가 나열되었을 때 이 디자인이 차지하는 교차로의 몫                                                                                                                                              |
| `legend` | 글자 하나와 블록을 짝지은 객체 | 없음      | 아래 역할 외에 줄에서 쓸 수 있는 글자입니다. 이미 역할인 글자는 로그 한 줄과 함께 거부됩니다                                                                                                          |
| `mouth`  | 문자열 목록                    | 없음      | 교차하는 도로 바깥의 각 접근로에 칠하는 줄입니다. 첫 줄이 교차로에 가장 가깝고 나머지는 바깥으로 이어집니다. 글자는 도로를 가로질러 이어지며, 줄이 도로 폭보다 짧으면 반복됩니다                      |
| `corner` | 문자열 목록                    | 없음      | 교차로 안쪽에 칠하는 줄입니다. 첫 줄이 교차하는 도로의 가장자리에 가장 가깝고, 한 줄 안에서는 첫 글자가 도로 자체의 가장자리에 가장 가까우며 안쪽으로 이어집니다. 그림이 닿지 않는 칸은 그대로 둡니다 |

다섯 글자는 블록이 아니라 역할이므로, 도로가 이미 입고 있는 장식을 따릅니다. `r`은 도로 표면, `l`은 가장자리 선, `s`는 보도, `.`은 블록을 정확히 그대로 두며, `c`는 예약되어 있고 도로 표면을 칠합니다. 팩이 블록을 설정하지 않은 역할은 도로 표면으로 대체되며, 그 밖의 글자는 `legend`에서 찾고 마찬가지로 없으면 도로 표면으로 대체됩니다.

교차로가 어떤 디자인을 얻는지는 월드 시드와 교차로 자체의 위치로 정해지므로, 같은 월드는 항상 같은 교차로를 칠합니다. 디자인은 거리 셋 이상이 만나는 교차로나 우물의 광장에서만 칠해지며, 거리 둘이 만나는 곳은 단순한 꺾임으로 표현됩니다.

#### 마을 다리와 부두

*마을*

| 설정                             | 유형   | 기본값                                     | 설명                                                                                                                                                                                                                               |
| -------------------------------- | ------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | 블록   | 비어 있음                                  | 지면이 맨 암반인 곳의 표면 자체이자, 물 위를 지나는 도로 아래의 부두와 다리입니다. 비어 있으면 바닐라의 자갈을 유지하며, 사막 마을에서는 사암입니다                                                                                |
| `villagePathBridgeBlock`         | 블록   | 비어 있음                                  | 도로가 물을 건널 때 쓰는 블록입니다. 비어 있으면 바닐라의 판자를 유지합니다                                                                                                                                                        |
| `villagePathBridgeBarrierBlock`  | 블록   | 비어 있음                                  | 다리 상판 양쪽 가장자리를 따라 쌓는 난간입니다. 비어 있으면 짓지 않습니다                                                                                                                                                          |
| `villagePathBridgeBarrierHeight` | 숫자   | `1`                                        | 그 난간이 서는 높이(블록 수)입니다                                                                                                                                                                                                 |
| `villagePathBridgeSidewalkBlock` | 블록   | 비어 있음                                  | 도로가 물을 건너는 곳에 보도를 깝니다. 비어 있으면 일반 보도 블록을 그대로 이어 갑니다                                                                                                                                             |
| `villagePathBridgeDrop`          | 숫자   | `0`                                        | 도로의 경사 높이가 지면에서 얼마나 떨어져야 그 아래의 낙차를 메워 채우는 대신 다리로 놓는지 정합니다. `0`이면 도로를 땅 위에 두며, 물만 다리로 건넙니다. `3`은 철도 가교가 따르는 규칙입니다. 장식만이 아니라 경사 자체가 바뀝니다 |
| `villagePathBridgeFrameBlock`    | 블록   | 비어 있음                                  | 긴 다리 위의 머리 위 틀입니다. 상판 양쪽에 기둥을 세우고 맨 위에 들보를 가로지릅니다. 틀마다 상판 아래 지면까지 교각이 내려가며, 틀이 서는 줄에는 가로등 기둥을 세우지 않습니다. 비어 있으면 짓지 않습니다                         |
| `villagePathBridgeFrameTopBlock` | 블록   | 비어 있음                                  | 그 틀의 맨 위를 가로지르는 들보입니다. 비어 있으면 `villagePathBridgeFrameBlock`을 사용합니다                                                                                                                                      |
| `villagePathBridgeFrameHeight`   | 숫자   | `4`                                        | 틀이 상판 위에 비워 두는 높이(블록 수)이며, 들보는 그보다 한 블록 위에 놓입니다                                                                                                                                                    |
| `villagePathBridgeFrameRun`      | 숫자   | `24`                                       | 다리가 틀 여러 개를 둘 만큼 길 때 틀이 몇 줄 간격으로 서는지 정합니다                                                                                                                                                              |
| `villagePathBridgeFrameLeast`    | 숫자   | `24`                                       | 틀을 얻는 가장 짧은 다리 구간입니다. 그보다 짧은 다리는 장식 없이 둡니다                                                                                                                                                           |
| `villagePathPiers`               | 목록   | 없음                                       | 물 위에서 끝나는 도로의 부두 방식이며 아래에 나열되어 있습니다. 다리로 놓인 끝부분이 부두가 되며, 항목이 여러 개면 부두마다 방식 하나를 굴립니다. 비어 있으면 그런 다리를 일반 다리로 둡니다                                       |
| `villagePathPierCargo`           | 목록   | 없음                                       | 부두 난간 안쪽을 따라 세우는 화물이며, 가중치가 있는 항목으로 아래에 나열되어 있습니다. 모든 부두의 한 줄 걸러 한 줄마다 양쪽에서 목록을 굴리므로, 가중치가 부두가 얼마나 붐비게 보일지를 정합니다. 비어 있으면 부두를 비워 둡니다 |
| `villagePathPierLoot`            | 텍스트 | `resourcedatapackloader:chests/pier_cargo` | 인벤토리가 있는 화물을 채우는 전리품 테이블이며, 처음 열 때 굴립니다. 비어 있으면 그런 화물은 빈 채로 둡니다                                                                                                                       |

**평평한 상판.** 모든 다리는 두 둑의 높이와 상관없이 끝에서 끝까지 한 높이에 놓이며, 양쪽 도로는 경사로로 그 높이에 맞춥니다.

**마른 낙차.** 도로는 `villagePathBridgeDrop`이 높이를 지정하지 않는 한 움푹 파인 곳을 단단히 메우고 물만 다리로 건넙니다. 지정하면 경사 높이가 지면에서 그 블록 수보다 더 떨어진 줄은 철도 가교가 골짜기를 건너는 방식처럼 다리발 위에 상판을 얹습니다. 장식이 아니라 경사를 바꾸므로, 이 설정으로 배치한 마을은 설정하지 않은 마을과 같지 않습니다.

**머리 위 틀.** `villagePathBridgeFrameLeast`줄 이상의 다리 구간은 `villagePathBridgeFrameBlock`이 블록을 지정하면 상판 위에 틀을 얹습니다. 양쪽에 기둥을 세우고 맨 위에 들보를 가로지르며, 그 아래 머리 높이는 `villagePathBridgeFrameHeight`블록입니다. 긴 다리에는 여러 개가 서며 `villagePathBridgeFrameRun`줄 간격으로 구간 가운데를 기준으로 대칭이 되게 배치되므로, 같은 다리는 항상 같은 틀을 얻습니다. 다른 도로가 다리를 가로지르는 줄은 열어 두며, 부두에는 틀이 전혀 없습니다. 선착장은 다리가 아니기 때문입니다.

**부두.** 물 위로 뻗어 아무것에도 닿지 않고 끝나는 도로는 `villagePathPiers`가 방식을 하나 이상 지정하면 막힌 곳 없는 다리 대신 부두가 됩니다. 항목이 여러 개면 월드 시드와 부두의 끝 위치로 부두마다 방식 하나를 굴리므로, 같은 월드는 항상 같은 부두를 짓습니다. 모든 부두는 방식과 상관없이 네 줄마다 상판 양쪽 가장자리에서 아래의 바닥까지 박은 지지 블록 말뚝 위에 섭니다. 상판은 다리 블록이고, 난간과 기둥은 난간 블록이며, 말뚝은 지지 블록입니다.

| 값          | 설명                                                                          |
| ----------- | ----------------------------------------------------------------------------- |
| `railed`    | 선이나 보도 구역 없이 맨 전체 상판을 유지하고, 먼 끝은 난간 블록으로 막습니다 |
| `pilings`   | 옆 난간을 네 줄마다 같은 지지대 위에 선 기둥으로 터 줍니다                    |
| `boardwalk` | 상판을 도로의 중심부 폭으로 좁힙니다                                          |

**부두 화물.** `villagePathPierCargo`는 부두에 화물을 세웁니다. 한 줄 걸러 한 줄마다 난간에서 한 칸 안쪽 열에 양쪽에서 목록을 한 번씩 굴리며, 이렇게 하면 상판 가운데는 걸을 수 있게 비고, 난간이 있는 끝 줄은 붐비지 않으며, 상자 둘이 맞닿으면 큰 상자 하나로 합쳐지므로 화물 둘이 나란히 서는 일이 없습니다. 더미는 모든 블록이 들어갈 수 있는 곳에만 놓이며, 같은 블록을 높이를 달리해 두 번 지정하면 부두에 크기가 다른 더미가 생깁니다.

| 값                          | 설명                                                     |
| --------------------------- | -------------------------------------------------------- |
| `<block>=<weight>`          | 블록과 위치에서 차지하는 몫이며, 한 블록 높이로 세웁니다 |
| `<block>=<weight>,<height>` | 같지만 그 블록 수만큼 쌓습니다. 1에서 8까지입니다        |
| `empty=<weight>`            | 상판에서 비워 두는 몫                                    |

상자를 비롯해 전리품 인벤토리가 있는 블록은 `villagePathPierLoot`에서 채워지며, 바닐라 상자처럼 플레이어가 처음 열 때 굴립니다. 내장 테이블은 쉽게 모을 수 있는 바다 인양품입니다. 팩은 `resourcedatapackloader` 네임스페이스 아래에 자체 `loot_tables/chests/pier_cargo.json`을 제공하거나 자체 테이블을 지정해 이를 대체합니다.

#### 마을 터널

*마을*

| 설정                          | 유형 | 기본값    | 설명                                                                                                                                                                                                                                                                                               |
| ----------------------------- | ---- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | 블록 | 비어 있음 | 도로가 언덕을 열어 자르는 대신 뚫고 지나가는 곳을 마감합니다. 굴 양쪽의 벽과 그 위의 지붕입니다. 비어 있으면 터널을 뚫지 않으며, 도로는 전처럼 언덕을 잘라 지나갑니다                                                                                                                              |
| `villagePathTunnelDepth`      | 숫자 | `10`      | 한 구간을 자르지 않고 뚫으려면 도로 표면 위에 얼마나 많은 지면이 있어야 하는지 정합니다. 그만큼 깊이 묻힌 솟은 땅이 열두 줄 이상 이어지면 높이를 유지한 채 뚫고 지나가며, 더 얕은 진입부는 열어서 자릅니다. 더 짧은 둔덕은 전처럼 자릅니다. `villagePathTunnelBlock`이 블록을 지정한 뒤에만 셉니다 |
| `villagePathTunnelLightBlock` | 블록 | 비어 있음 | 터널 지붕에 중심선을 따라 박는 조명입니다. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                                        |
| `villagePathTunnelLightRun`   | 숫자 | `8`       | 그 조명이 몇 블록 간격으로 놓이는지 정합니다. 월드 좌표에 맞춰 있으므로 한 도로 조각의 조명이 다음 조각으로 이어지며, 그 위치에 닿지 못할 만큼 짧은 터널은 가운데에 한 번만 조명이 켜집니다                                                                                                        |

**터널.** 터널 블록이 없으면 언덕을 만난 도로는 한 줄에 최대 한 블록씩 오르고, 짧은 솟은 땅에는 두 블록보다 깊게 자르지 않습니다. `villagePathTunnelBlock`이 블록을 지정하면, 도로 위로 `villagePathTunnelDepth` 이상 솟은 땅이 열두 줄 이상 이어질 때 대신 뚫습니다. 도로는 솟은 땅 전체에서 높은 쪽의 높이를 유지하고, 그만큼 지면이 덮인 모든 줄은 벽과 지붕을 마감 블록으로 한 높이 네 블록의 굴이 되며, 입구 앞의 더 얕은 줄은 진입부로 열어서 자릅니다. 너머를 볼 수 있는 언덕이 아니라 산의 면을 만난 도로도 오르지 않습니다. 도착한 높이를 유지한 채 반대쪽을 찾으며, 조각이 끝났을 위치에서 최대 98줄까지 더 찾습니다. 그 범위 안에서 찾고 그 사이 땅에 다른 조각이 없으면, 조각을 늘려 반대쪽 입구로 나오게 하므로 터널은 항상 끝까지 이어집니다. 찾지 못하면 도로는 산기슭에서 멈추고 들어가지 않습니다. 거리 전체가 통과하며 차선, 선, 보도도 모두 지나고, 지붕에서 `villagePathTunnelLightBlock`이 `villagePathTunnelLightRun`블록마다 불을 밝히는 반면, 가로등 기둥과 갓길 장식은 입구에서 멈춥니다. 교차로는 뚫지 않으므로 교차하는 거리는 항상 야외에서 도로와 만납니다. 도로가 뚫을 구간을 따라서는 구획이 놓이지 않고 거리도 갈라지지 않으므로, 집이 터널을 마주하는 일도 터널에 교차로가 뚫리는 일도 없습니다. 다른 곳에서 구획을 둘 자리를 찾지 못한 구역은 그곳에 거리를 더 적게 깝니다.

#### 마을 하수도

*마을*

| 설정                       | 유형      | 기본값            | 설명                                                                                                                                                                                                                                                                                                             |
| -------------------------- | --------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | 블록 이름 | 없음              | 마을 거리와 골목 아래에서 하수도를 마감하는 블록으로, 바닥, 양쪽 벽, 지붕입니다. 비어 있으면 하수도를 파지 않습니다                                                                                                                                                                                              |
| `villageSewerDepth`        | 숫자      | `8`               | 하수도 바닥이 거리 자체의 표면보다 얼마나 아래에 놓이는지 정합니다. 하수도는 그 아래를 지나는 거리를 따르므로, 오르막 거리는 오르막 하수도를 가집니다                                                                                                                                                            |
| `villageSewerHeight`       | 숫자      | `3`               | 통로 위에 서는 머리 위 높이(블록 수)입니다                                                                                                                                                                                                                                                                       |
| `villageSewerWidth`        | 숫자      | `5`               | 하수도의 폭이며 양쪽 벽을 포함해 가로질러 셉니다. 짝수는 수로가 가운데를 유지하도록 올림됩니다                                                                                                                                                                                                                   |
| `villageSewerWaterBlock`   | 블록 이름 | `minecraft:water` | 가운데의 수로를 채우는 것입니다. 비어 있으면 수로는 마른 채로 둡니다                                                                                                                                                                                                                                             |
| `villageSewerWalkBlock`    | 블록 이름 | 없음              | 수로 양쪽의 통로 표면에 까는 것입니다. 비어 있으면 마감 블록 위를 걷습니다                                                                                                                                                                                                                                       |
| `villageSewerLightBlock`   | 블록 이름 | 없음              | 수로 위 지붕에 조명으로 박는 블록입니다. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                                                        |
| `villageSewerLightRun`     | 숫자      | `8`               | 그 조명이 몇 블록 간격으로 놓이는지 정합니다. 월드 좌표에 맞춰 있으므로 한 도로 조각의 조명이 다음 조각으로 이어집니다                                                                                                                                                                                           |
| `villageSewerLadderBlock`  | 블록 이름 | 없음              | 맨홀 수직 통로를 오르는 데 쓰는 블록이며, 거리에서 하수도 통로까지 수직 통로를 따라 놓습니다. 비어 있으면 수직 통로를 열어 둡니다                                                                                                                                                                                |
| `villageSewerCoverBlock`   | 블록 이름 | 없음              | 맨홀을 덮는 블록이며, 동서 방향 거리에 거리나 골목이 만나는 곳마다, 그리고 그 거리가 하수도 고리를 가로지르는 광장에 면이 맞게 박습니다. 보통은 나무 다용도 문을 씁니다. 철 문은 레드스톤 신호를 받으며 플레이어가 손으로 열 수 없어서 하수도가 플레이어에게 닫힙니다. 비어 있으면 수직 통로 입구를 열어 둡니다  |
| `villageSewerMossBlock`    | 블록 이름 | 없음              | 마감에 군데군데 섞는 두 번째 블록이며, 예를 들어 일반 돌 사이의 이끼 낀 돌입니다. 비어 있으면 하수도 전체를 한 블록으로 마감합니다                                                                                                                                                                               |
| `villageSewerMossChance`   | 0에서 100 | `25`              | 마감 블록 중 몇 퍼센트가 그 두 번째 블록이 되는지 정합니다. 월드 시드로 블록 위치마다 굴리므로 같은 하수도는 항상 같게 나옵니다                                                                                                                                                                                  |
| `villageSewerVineBlock`    | 블록 이름 | 없음              | 하수도 안쪽 벽에 군데군데 매다는 블록이며, 예를 들어 덩굴입니다. 기대어 선 벽면에 붙습니다. 비어 있으면 아무것도 매달지 않습니다                                                                                                                                                                                 |
| `villageSewerVineChance`   | 0에서 100 | `20`              | 벽 옆 칸 중 몇 퍼센트에 그것이 붙는지 정합니다. 월드 시드로 블록 위치마다 굴리므로 같은 하수도는 항상 같게 매달립니다                                                                                                                                                                                            |
| `villageSewerWellEntrance` | 불리언    | `true`            | `true`이면 우물 주위 광장 고리 아래의 하수도 고리로, 모든 거리의 하수도가 이를 통과하며 동서 방향 거리가 이를 가로지르는 양쪽의 광장에 고리로 내려가는 맨홀이 있어, 하수도가 마을 중심에 입구가 있는 하나로 이어진 체계가 됩니다. `false`이면 각 거리의 하수도는 우물에서 끝나고 광장에는 내려가는 길이 없습니다 |

**하수도.** `villageSewerBlock`을 지정하면 모든 거리와 골목 아래, 해당 거리 자체의 표면에서 `villageSewerDepth`블록 아래에 하수도를 팝니다. 독자적인 망이 아니라 도로를 따릅니다. 거리가 가는 곳이면 하수도도 가고, 거리가 꺾이는 곳에서 꺾이고, 거리가 오르는 곳에서 오르며, 위의 거리가 만나므로 교차로 아래에서 두 하수도가 만납니다. 거리나 골목이 다른 도로에 막혀 끝나는 곳에서는 그 하수도가 도로 아래로 계속 뻗어 다른 하수도와 이어집니다. 막다른 골목의 둥근 끝과 다리 위로 이어지는 줄에는 하수도가 없습니다. 단면은 마감된 바닥, 가운데에 `villageSewerWaterBlock`으로 채운 수로, 양쪽에 `villageSewerWalkBlock`으로 표면을 깐 통로, `villageSewerHeight`블록의 머리 위 높이, 마감된 지붕으로 이루어지며, 양쪽 벽을 포함해 가로로 `villageSewerWidth` 폭입니다. `villageSewerLightBlock`은 `villageSewerLightRun`블록마다 수로 위 지붕에 조명을 박습니다. 하수도는 위의 거리를 건드릴 만큼 높이 오르지 않으며, 도로와 월드 바닥 사이에 공간이 없는 구간은 억지로 끼워 넣지 않고 건너뜁니다.

#### 마을 철도

*마을*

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

철도 노선은 마을 전체를 한 축으로 가로지르며 양쪽 끝의 마지막 조각 너머까지 이어지는 곧은 선로입니다. 첫 거리보다 먼저 깔리므로 마을이 그 주위로 자랍니다. 노선 위에는 집이 서지 않고, 거리는 곧게 가로질러서만 건널 수 있으며, 노선에서 갈라지는 것은 없습니다. 도로와 마찬가지로 `terrainAdaptation`이 필요합니다. `villageRailLines`의 기본값은 `0`이며, 이 경우 아무것도 깔지 않아 마을은 전혀 달라지지 않습니다.

| 설정                             | 유형                   | 기본값    | 설명                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ---------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 숫자                   | `0`       | 마을마다 몇 개의 노선이 지나는지 정합니다. `0`이면 깔지 않습니다                                                                                                                                                                                                                                               |
| `villageRailSpacing`             | 숫자                   | `48`      | 한 노선의 노반과 같은 마을의 다음 노선 사이에 비워 두는 지면의 최소 블록 수입니다. `1`이면 한 블록 간격으로 까는데, 팩이 나란한 노선의 조차장을 만드는 방법이 이것입니다                                                                                                                                       |
| `villageRailDirection`           | 텍스트                 | `any`     | 노선이 달리는 방향입니다. `ew`는 동서, `ns`는 남북, `any`는 마을마다 굴립니다. `e`, `w`, `n`, `s`도 같은 방식으로 읽습니다                                                                                                                                                                                     |
| `villageRailWidth`               | 숫자                   | `3`       | 노반의 최소 폭입니다. `3`이면 가운데에 선로 하나를, `5`이면 둘을 놓으며, 그보다 많은 선로를 요청한 노반은 그것을 담도록 넓어집니다                                                                                                                                                                             |
| `villageRailTracks`              | 숫자                   | `0`       | 한 노반에 나란히 놓고 `villageRailTrackGap` 간격으로 두는 선로의 수입니다. **노반은 그것을 모두 담도록 넓어지므로**, 선로 세 개는 세 노선이 아니라 한 노반을 함께 씁니다. `0`이면 폭 5 미만의 노반에는 선로 하나를, 더 넓은 노반에는 둘을 놓습니다                                                             |
| `villageRailTrackGap`            | 숫자                   | `2`       | 노반 위 선로가 중심에서 중심까지 몇 블록 떨어져 놓이는지 정합니다. 허용되는 최솟값인 `2`는 선로 사이에 노반 한 블록을 남기며, 맞닿은 레일처럼 서로를 향해 휘어지는 일을 막습니다                                                                                                                               |
| `villageRailBlock`               | 블록                   | 비어 있음 | 선로입니다. 비어 있으면 광산 수레가 달리는 바닐라 레일을 깔며, 다른 블록은 그대로 놓입니다                                                                                                                                                                                                                     |
| `villageRailTrackSeat`           | `auto`, `on` 또는 `in` | `auto`    | 선로가 놓이는 위치입니다. `auto`는 레일 블록을 노반 위에 얹고 다른 블록은 노반 표면에 면이 맞게 박으며, `on`은 항상 노반 위에 놓고, `in`은 항상 노반에 박습니다. 노반에 박은 선로는 광산 수레 레일 대신 철 블록이나 반 블록으로 레일 모양을 내는 방법이며, 이 경우 건널목이 포장 도로를 면이 맞게 가로지릅니다 |
| `villageRailBedBlock`            | 블록                   | 비어 있음 | 선로 아래의 노반입니다. 비어 있으면 자갈을 깝니다                                                                                                                                                                                                                                                              |
| `villageRailTieBlock`            | 블록                   | 비어 있음 | `villageRailTieRun`줄마다 노반을 가로질러 놓는 침목입니다. 비어 있으면 판자를 깝니다                                                                                                                                                                                                                           |
| `villageRailTieRun`              | 숫자                   | `2`       | 침목이 몇 줄 간격으로 놓이는지 정합니다                                                                                                                                                                                                                                                                        |
| `villageRailShoulderBlock`       | 블록                   | 비어 있음 | 노반의 가장 바깥 열을 꾸밉니다. 선로 옆의 정비용 길이며, 도로 보도에 해당하는 철도의 요소입니다. 비어 있으면 깔지 않습니다                                                                                                                                                                                     |
| `villageRailShoulderWidth`       | 숫자                   | `1`       | 그 갓길이 양쪽으로 몇 열 폭인지 정하며, `villageRailWidth` 바깥에 더해집니다                                                                                                                                                                                                                                   |
| `villageRailPowerBlock`          | 블록                   | 비어 있음 | `villageRailPowerRun`줄마다 노선에 박는 동력 선로입니다. 비어 있으면 바닐라 전동 레일을 쓰며, 레일이 아닌 블록은 그냥 그 자리에 놓입니다                                                                                                                                                                       |
| `villageRailPowerBase`           | 블록                   | 비어 있음 | 동력 선로에 동력을 공급하려고 그 아래에 두는 것입니다. 비어 있으면 레드스톤 블록을 씁니다                                                                                                                                                                                                                      |
| `villageRailPowerRun`            | 숫자                   | `0`       | 몇 줄마다 바닐라 레일 선로에 레드스톤 블록 위의 전동 레일을 박아 수레가 계속 달리게 합니다. `0`이면 동력을 주지 않으며, 바닐라 레일이 아닌 선로는 이 값을 무시합니다                                                                                                                                           |
| `villageRailSupportBlock`        | 블록                   | 비어 있음 | 가교 아래의 기둥입니다. 비어 있으면 원목을 씁니다                                                                                                                                                                                                                                                              |
| `villageRailDeckBlock`           | 블록                   | 비어 있음 | 가교가 노반을 싣는 상판입니다. 비어 있으면 판자를 씁니다                                                                                                                                                                                                                                                       |
| `villageRailBarrierBlock`        | 블록                   | 비어 있음 | 가교 상판 양쪽 가장자리를 따라 두는 난간입니다. 비어 있으면 세우지 않습니다                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameBlock`    | 블록                   | 비어 있음 | 긴 가교 위의 머리 위 틀입니다. 상판 양쪽에 기둥을 세우고 맨 위에 들보를 가로지릅니다. 틀이 있는 모든 줄은 지지 기둥도 노반까지 함께 내립니다. 비어 있으면 짓지 않습니다                                                                                                                                        |
| `villageRailBridgeFrameTopBlock` | 블록                   | 비어 있음 | 그 틀의 맨 위를 가로지르는 들보입니다. 비어 있으면 `villageRailBridgeFrameBlock`을 사용합니다                                                                                                                                                                                                                  |
| `villageRailBridgeFrameHeight`   | 숫자                   | `4`       | 틀이 상판 위에 비워 두는 높이(블록 수)이며, 들보는 그보다 한 블록 위에 놓입니다                                                                                                                                                                                                                                |
| `villageRailBridgeFrameRun`      | 숫자                   | `24`      | 가교가 틀 여러 개를 둘 만큼 길 때 틀이 몇 줄 간격으로 서는지 정합니다                                                                                                                                                                                                                                          |
| `villageRailBridgeFrameLeast`    | 숫자                   | `24`      | 틀을 얻는 가장 짧은 가교입니다. 그보다 짧은 가교는 장식 없이 둡니다                                                                                                                                                                                                                                            |
| `villageRailTunnelBlock`         | 블록                   | 비어 있음 | 노선이 언덕을 뚫고 지나가는 곳의 벽과 지붕을 마감합니다. 비어 있으면 터널을 뚫지 않고 모든 언덕을 열어서 자릅니다                                                                                                                                                                                              |
| `villageRailTunnelDepth`         | 숫자                   | `6`       | 한 구간을 자르지 않고 뚫으려면 노반 위에 얼마나 많은 지면이 있어야 하는지 정합니다. `villageRailTunnelBlock`이 필요합니다                                                                                                                                                                                      |
| `villageRailTunnelLightBlock`    | 블록                   | 비어 있음 | 철도 터널 지붕에 중심선을 따라 박는 조명입니다. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                                               |
| `villageRailTunnelLightRun`      | 숫자                   | `8`       | 그 터널 조명이 몇 블록 간격으로 놓이는지 정하며, 월드 좌표에 맞춰 있어 조각끼리 일치합니다                                                                                                                                                                                                                     |
| `villageRailClimb`               | 숫자                   | `8`       | 노선이 한 블록을 오르거나 내릴 때마다 몇 줄을 평평하게 달리는지 정합니다. `1`이면 도로만큼 가파르게 만듭니다                                                                                                                                                                                                   |
| `villageRailTail`                | 숫자                   | `48`      | 노선이 마을의 마지막 조각 너머로 양쪽 끝에서 얼마나 더 이어지는지 정합니다                                                                                                                                                                                                                                     |

**노선이 가는 곳.** 노선은 `villageRailDirection`이 지정한 축으로 나란히 달리며, 우물 광장에서 차례로 한쪽 다음 반대쪽으로 간격을 두고 놓입니다. 각 노선은 자기 노반과 다음 노선의 노반 사이에 최소 `villageRailSpacing`블록의 지면을 둡니다. 노선은 광장이나 구획을 지나지 않습니다. 첫 거리보다 먼저 깔리므로 마을의 모든 거리와 집이 노선 주위로 배치되며, 마을이 배치되고 나면 자란 마을에 양쪽 끝의 `villageRailTail`을 더한 길이로 다듬어집니다.

**경사.** 철도는 도로처럼 오르지 않습니다. 노반은 긴 구간에 걸쳐 완만하게 다듬은 지면을 따르며, `villageRailClimb`줄마다 최대 한 블록씩 높이가 바뀝니다. 지면이 세 블록보다 크게 꺼지는 곳에서는 노선이 가교 위로 달리며, `villageRailSupportBlock` 기둥이 네 줄마다 `villageRailDeckBlock`을 받치고, 골짜기뿐 아니라 물 위도 마찬가지입니다. 지면이 오르는 곳에서는 노선을 열어서 자르거나, 노반 위의 지면이 `villageRailTunnelDepth` 깊이로 열두 줄 이상 이어지면 `villageRailTunnelBlock`으로 뚫습니다. 노선 전체에서 노반 위로 네 블록이 비어 있습니다. 가교는 끝에서 끝까지 한 높이에 놓이고 양쪽 노반은 경사로로 그 높이에 맞춥니다. 가교의 수평 유지와 오르는 속도가 어긋나면 수평이 우선하며, 그 옆의 경사로는 `villageRailClimb`이 말하는 것보다 일찍 단차가 생길 수 있습니다. `villageRailBridgeFrameLeast`줄 이상의 가교는 `villageRailBridgeFrameBlock`이 블록을 지정하면 머리 위 틀을 얹으며, `villageRailBridgeFrameRun`줄 간격으로 가교 가운데를 기준으로 대칭이 되게 배치하고, 틀이 있는 모든 줄은 지지 기둥도 노반까지 함께 내립니다. 도로가 노선을 가로지르는 줄은 열어 둡니다.

**교차.** 거리는 노선을 곧게 가로질러 노반 양쪽 가장자리를 일곱 블록 이상 지나 이어집니다. 노선 위나 그 일곱 블록 안에서 끝나게 될 거리는 경사가 허락하면 노선을 건너 계속 이어지고, 그렇지 않으면 노반 일곱 블록 앞에서 멈춥니다. 노선 위에서 시작하거나 노선을 따라 달릴 거리는 거부됩니다. 교차 지점에서는 거리가 노선에 맞춰 경사지고 반대로는 되지 않으며, 양쪽에서 걸을 수 있는 자체 경사로 그 높이까지 이어집니다. 포장 도로는 표면을 유지하고 선로는 그 위로 한 블록 높이에 달리므로, 수레는 도로를 건너고 주민은 선로를 건넙니다. 언덕을 뚫은 노선은 아예 건너지 않으며, 거리가 터널 위를 지나갑니다.

**문턱.** `terrainAdaptation`이 `true`이면 마을 건물은 자신의 상자 바깥에 계단 블록을 놓지 않습니다. 바닐라가 문 앞에 놓는 문턱 계단은 빠지는데, 도로 앞면과 구획 앞마당이 스스로 문까지 지면을 이어 주기 때문입니다.

**선로.** `villageRailBlock`이 비어 있으면 선로는 노선을 따라 놓은 바닐라 레일이고, `villageRailPowerRun`은 몇 줄마다 레드스톤 블록 위에 전동 레일을 놓아 수레가 노선 전체를 달리게 합니다. 철 블록, 철창 또는 그 밖의 것을 원하는 팩은 대신 그것을 지정하며, 노선은 그 블록 그대로 꾸며집니다.

#### 마을 지하철

*마을*

| 설정                            | 유형   | 기본값    | 설명                                                                                                                                                                      |
| ------------------------------- | ------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | 숫자   | `0`       | 마을이 파는 지하 철도 노선의 수입니다. 0이면 파지 않고 아무것도 굴리지 않으므로, 마을은 지하철이 없을 때와 똑같이 배치됩니다                                              |
| `villageSubwayDepth`            | 숫자   | `24`      | 노반이 지표 아래 얼마나 깊이 놓이는지 정합니다. 노선은 그 위의 지면에서 경사가 정해지므로, 평평하게 달리지 않고 그 깊이에서 지형을 따릅니다                               |
| `villageSubwaySpacing`          | 숫자   | `64`      | 마을의 지하철 노선을 서로 얼마나 떨어뜨려 두는지 정합니다                                                                                                                 |
| `villageSubwayDirection`        | 문자열 | `any`     | 지하철 노선이 달리는 방향입니다. `ew`는 동서, `ns`는 남북, `any`는 마을마다 굴립니다                                                                                      |
| `villageSubwayWidth`            | 숫자   | `3`       | 갓길을 빼고 노반의 폭입니다                                                                                                                                               |
| `villageSubwayTracks`           | 숫자   | `0`       | 노반에 놓는 나란한 선로의 수입니다. 0이면 폭이 허락하는 만큼 놓습니다                                                                                                     |
| `villageSubwayTrackGap`         | 숫자   | `2`       | 나란한 선로 사이의 간격입니다                                                                                                                                             |
| `villageSubwayBlock`            | 블록   | 비어 있음 | 선로 블록입니다. 비어 있으면 바닐라 레일을 깝니다                                                                                                                         |
| `villageSubwayTrackSeat`        | 문자열 | `auto`    | 선로가 노반 위에 놓일지, 노반에 박힐지, 또는 `auto`로 블록이 정하게 할지 정합니다                                                                                         |
| `villageSubwayBedBlock`         | 블록   | 비어 있음 | 노반을 이루는 블록입니다. 비어 있으면 자갈을 씁니다                                                                                                                       |
| `villageSubwayTieBlock`         | 블록   | 비어 있음 | 침목으로 노반을 가로질러 놓는 블록입니다. 비어 있으면 판자를 씁니다                                                                                                       |
| `villageSubwayTieRun`           | 숫자   | `2`       | 침목이 몇 블록 간격으로 놓이는지 정합니다                                                                                                                                 |
| `villageSubwayShoulderBlock`    | 블록   | 비어 있음 | 노반 양쪽의 블록입니다. 비어 있으면 갓길을 두지 않습니다                                                                                                                  |
| `villageSubwayShoulderWidth`    | 숫자   | `1`       | 그 갓길의 폭입니다                                                                                                                                                        |
| `villageSubwayPowerBlock`       | 블록   | 비어 있음 | 동력 선로 블록입니다. 비어 있으면 바닐라 전동 레일을 씁니다                                                                                                               |
| `villageSubwayPowerBase`        | 블록   | 비어 있음 | 동력 선로를 구동하려고 그 아래에 두는 블록입니다. 비어 있으면 레드스톤 블록을 씁니다                                                                                      |
| `villageSubwayPowerRun`         | 숫자   | `0`       | 동력 선로가 몇 블록 간격으로 놓이는지 정합니다. 0이면 깔지 않습니다                                                                                                       |
| `villageSubwayTunnelBlock`      | 블록   | 비어 있음 | 굴을 마감하는 블록으로, 양쪽 벽과 그 위의 지붕입니다. 비어 있으면 굴과 역을 마감 없이 팝니다                                                                              |
| `villageSubwayTunnelLightBlock` | 블록   | 비어 있음 | 터널 지붕에 조명으로 박는 블록입니다. 비어 있으면 조명을 달지 않습니다                                                                                                    |
| `villageSubwayTunnelLightRun`   | 숫자   | `8`       | 그 조명이 몇 블록 간격으로 놓이는지 정하며, 월드 좌표에 맞춰 있어 조각끼리 일치합니다                                                                                     |
| `villageSubwayClimb`            | 숫자   | `8`       | 노선이 한 블록 오르거나 내리기 전에 몇 블록을 달리는지 정합니다                                                                                                           |
| `villageSubwayTail`             | 숫자   | `48`      | 노선이 멈추기 전에 마을 자체의 조각 너머로 얼마나 더 달리는지 정합니다                                                                                                    |
| `villageSubwaySurfaces`         | 숫자   | `25`      | 지하철 노선이 한쪽 끝에서 지표로 올라와 거기서부터 일반 철도로 이어질 100 중의 확률이며, 뒤쪽은 터널, 앞쪽은 열린 선로입니다. `0`이면 모든 지하철이 전 구간 묻혀 있습니다 |

**지표로 나오기.** `villageSubwaySurfaces`는 노선이 끝에서 끝까지 묻혀 있는 대신 한쪽 끝에서 지표로 올라와 거기서부터 일반 철도로 이어질 100 중의 확률입니다. 뒤쪽은 터널, 앞쪽은 열린 선로입니다. 오르막은 `villageSubwayClimb`을 따라 그 줄 수마다 한 블록씩 오르므로, 깊이 `villageSubwayDepth`의 노선은 경사로에만 깊이 곱하기 오르는 줄 수만큼을 쓰며 그 너머로 상당한 구간이 있어야 이름값을 합니다. 둘이 들어갈 공간이 없는 노선은 그냥 지하에 남습니다. 역이 있는 짧은 노선에서는 `villageSubwayClimb`을 올리면 둘이 들어갈 공간이 생깁니다.

#### 지하철역

*마을*

| 설정                         | 유형   | 기본값                 | 설명                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------- | ------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | 숫자   | `0`                    | 우물에 가장 가까이 노선이 지나는 줄을 중심으로 한 역 공간의 길이(블록 수)입니다. 0이면 역을 전혀 짓지 않습니다                                                                                                                                                                                                                                                                        |
| `villageSubwayStationRun`    | 숫자   | `0`                    | 우물 옆의 역 너머로 노선을 따라 다음 역들이 몇 블록 간격으로 놓이는지 정합니다. 각 역은 받아 줄 땅을 찾으려고 조금 옮겨 가며, 찾지 못한 곳에서는 생략됩니다. 0이면 그 하나만 짓습니다                                                                                                                                                                                                 |
| `villageSubwayStationRepeat` | 숫자   | `12`                   | 역 건물의 몇 계층이 반복되는지 정하며, 그래서 건물 하나가 어떤 깊이에도 맞습니다. 수직 통로는 이 구간의 통째 복사본만큼 자라고 남는 부분은 복도가 흡수합니다. 계단의 한 바퀴 단위여야 하며 아니면 계단이 이어지지 않습니다. `0`이면 건물을 늘리지 않습니다                                                                                                                            |
| `villageSubwayStationFoot`   | 숫자   | `4`                    | 반복되는 부분 앞에서 역 건물 맨 아래의 몇 계층을 한 번만 까는지 정합니다. 바닥과 승강장으로 나가는 출입구가 여기에 있습니다                                                                                                                                                                                                                                                           |
| `villageSubwayPlatformWidth` | 숫자   | `3`                    | 승강장을 만들려고 공간을 노반 양쪽으로 얼마나 넓히는지 정합니다                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayPlatformBlock` | 블록   | 비어 있음              | 승강장 바닥을 까는 블록입니다. 비어 있으면 터널 마감으로 바닥을 깝니다                                                                                                                                                                                                                                                                                                                |
| `villageSubwayStation`       | 텍스트 | 비어 있음              | 모든 역을 짓는 구조물 파일이며, `mypack:subway_station`처럼 이름을 지정하고 그 팩의 `structures` 폴더에서 읽습니다. 블록은 지은 그대로 놓이되 스펀지는 터널 마감을 대신하고 공기 칸은 파내므로, 지하에 서는 것은 설명이 아니라 지은 건물 그 자체입니다. 노선은 이 설정이 불러올 수 있는 건물을 지정할 때만 역을 얻습니다. 비어 있거나 불러올 수 없는 이름이면 역을 전혀 짓지 않습니다 |
| `villageSubwayRailingBlock`  | 블록   | `minecraft:iron_bars`  | 역 계단이 거리로 열리는 머리 부분 둘레에 두르는 난간 블록이며, 아무도 우물로 걸어 들어가지 않게 합니다. 비어 있으면 계단 머리를 난간 없이 둡니다                                                                                                                                                                                                                                      |
| `villageSubwayBenchBlock`    | 블록   | `minecraft:oak_stairs` | 역 승강장과 계단 머리 옆에 놓는 벤치의 좌석입니다. 계단 블록은 노선 반대편을 향하도록 돌려 놓으면 벤치로 보이며, 어떤 블록이든 됩니다. 비어 있으면 벤치를 두지 않습니다                                                                                                                                                                                                               |
| `villageSubwayBenchEndBlock` | 블록   | `minecraft:log`        | 역 벤치 양쪽 끝의 팔걸이입니다. 비어 있으면 좌석 양쪽 끝을 비워 둡니다                                                                                                                                                                                                                                                                                                                |
| `villageSubwayBenchLength`   | 숫자   | `5`                    | 팔걸이를 포함한 역 벤치의 길이입니다. `0`이면 벤치를 두지 않습니다                                                                                                                                                                                                                                                                                                                    |

**역.** 지하철 노선은 `villageSubwayStationLength`가 설정되고 `villageSubwayStation`이 불러올 수 있는 건물을 지정하면 우물에 가장 가깝게 지나는 곳에 역을 얻고, 노선을 따라 `villageSubwayStationRun`블록마다 역이 더 생깁니다. 각 역은 땅이 받아 줄 자리를 찾아 어느 쪽으로든 몇 블록 옮겨 가고, 이미 차지된 역과 떨어져 있으며, 쓸 만한 곳이 가까이 없으면 그냥 생략되므로 노선에 들어가는 길 없는 공간이 생기는 일은 없습니다. 역 공간은 노반을 양쪽으로 `villageSubwayPlatformWidth`만큼 넓히고, 바닥은 `villageSubwayPlatformBlock`으로 깔고, 벽과 지붕은 터널 마감으로 두르며, 조명은 터널 자체의 `villageSubwayTunnelLightBlock`과 `villageSubwayTunnelLightRun`으로 밝힙니다. 승강장에서 복도가 계단통으로 이어지고, 계단통은 도로 옆, 도로 아래가 아닌 곳, 우물 광장이나 집을 지나지 않는 곳으로 거리까지 오릅니다. 오르는 길이 너무 길어 곧게 갈 수 없으면 복도는 먼저 역 공간을 따라 되돌아갑니다. `villageSubwayRailingBlock` 난간이 거리 높이의 계단 머리를 두르고 가까운 쪽 끝은 들어가는 길로 열어 두며, `villageSubwayBenchEndBlock` 팔걸이가 달린 길이 `villageSubwayBenchLength`의 `villageSubwayBenchBlock` 벤치가 승강장과 계단 머리 옆에 다시 놓입니다.

**역을 직접 짓기.** `villageSubwayStation`은 모든 역을 짓는 구조물 파일을 지정하며, 없으면 역이 지어지지 않습니다. 팩이 설정으로 설명한 모양 대신 누군가 지은 모양을 제공하는 방법이 이것입니다. 월드에서 짓고, 구조물을 아무 블록으로나 표시하고, 내보낸 뒤 팩과 함께 배치하세요. 블록은 지은 그대로 놓이되 스펀지는 터널 마감을 대신하고 공기 칸은 파냅니다. 중간 부분이 반복되므로 건물 하나로 어떤 깊이에도 맞습니다. 맨 아래에 `villageSubwayStationFoot`계층이 한 번 놓이며 바닥과 승강장으로 가는 출입구를 담고, 그 위로 다음 `villageSubwayStationRepeat`계층의 통째 복사본이 건물이 거리에 닿을 때까지 쌓입니다. 이 구간은 계단의 한 바퀴 단위여야 하며, 아니면 복사본 둘이 이어지는 곳에서 계단이 만나지 않습니다. 건물은 거리로 열리는 자체 출입구를 가집니다.

#### 철도 연결

*마을*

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

철도 연결은 이웃한 마을을 하나의 망으로 잇습니다. 마을은 마을 격자(`structureSpacing`)의 칸마다 하나씩 세워지며, 연결은 두 칸 사이의 경계선을 따라 달립니다. 각 마을의 첫 노선은 끝부분 너머까지 지선으로 이어져 경계선까지 곧게 나가고, 경계선을 따라 놓인 간선과 직각으로 만납니다. 간선은 한 지선에서 다른 지선까지 이어지며 어느 쪽도 넘지 않습니다. `villageRailLines`가 필요하며, 지상 노선이 없는 팩에서는 `villageSubwayLines`가 필요하며, `villageRailLinks`의 기본값은 `false`입니다.

| 설정                           | 유형       | 기본값    | 설명                                                                                                                                                 |
| ------------------------------ | ---------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false | `false`   | `true`: 첫 노선이 경계선을 사이에 두고 마주 보는 이웃 마을을 잇습니다. `false`: 이웃 마을을 철도로 잇지 않습니다                                     |
| `villageRailLinkLeast`         | 숫자       | `128`     | 까는 연결의 최단 길이이며, 지선 더하기 간선 더하기 지선을 블록 수로 잽니다                                                                           |
| `villageRailLinkMost`          | 숫자       | `1024`    | 까는 연결의 최장 길이이며, 지선 더하기 간선 더하기 지선을 블록 수로 잽니다                                                                           |
| `villageRailLinkBridgeMost`    | 숫자       | `96`      | 연결에 필요할 수 있는 가장 긴 다리입니다. 더 넓은 물이나 더 깊은 낙차를 건너는 연결은 깔지 않습니다                                                  |
| `villageRailLinkTunnelMost`    | 숫자       | `192`     | `villageRailTunnelBlock`이 터널을 뚫는 곳에서 연결에 필요할 수 있는 가장 긴 터널입니다. 그보다 더 길게 뚫어야 하는 연결은 깔지 않습니다              |
| `villageRailLinkStation`       | 텍스트     | `both`    | 간선 직전 각 지선의 역입니다. `both`는 노선 양쪽에 승강장을 놓고, `one`은 간선에 도착하는 열차의 왼쪽에 승강장 하나를 놓으며, `none`은 짓지 않습니다 |
| `villageRailLinkStationLength` | 숫자       | `16`      | 역 승강장이 몇 줄 길이인지 정합니다. `0`이면 역을 짓지 않습니다                                                                                      |
| `villageRailLinkPlatformWidth` | 숫자       | `3`       | 승강장 하나의 폭(블록 수)입니다                                                                                                                      |
| `villageRailLinkPlatformBlock` | 블록       | 비어 있음 | 승강장을 짓는 블록입니다. 비어 있으면 석재 벽돌을 씁니다                                                                                             |

**연결되는 마을.** 두 마을은 이웃한 칸에 있고, 첫 노선이 둘 사이의 경계선을 가로지르는 축으로 달리며, 선로를 따라 우물에서 우물까지 잰 연결 전체 길이가 `villageRailLinkLeast`와 `villageRailLinkMost` 사이일 때만 연결됩니다. 판단의 모든 부분은 시드와 두 마을의 위치로 계산되므로, 어느 마을이나 청크가 먼저 만들어지든 결과가 같습니다. 통째로 지을 수 없는 연결은 아예 깔지 않으며 절반만 짓는 일은 없습니다. 설정이 허용하는 것보다 더 긴 다리나 터널이 필요하거나, 월드 경계를 넘거나, 삼림 대저택에 부딪히거나, `structureSeparation`이 허용하는 것보다 두 마을을 가깝게 두거나, 칸의 모서리에 너무 가까운 접합부가 생기는 연결이 그렇습니다. 간선은 실제로 세워진 마을 쪽으로만 깔립니다. `structureMost` 같은 상한이 이웃을 막거나 이웃이 유지하기에 너무 작게 자라면, 간선의 절반도, 마을 자체의 끝부분 너머의 지선도 지어지지 않습니다. 고정된 마을도 칸당 하나씩 같은 방식으로 연결되며, 고정이 둘인 칸은 어느 쪽도 연결하지 않습니다. 다른 마을은 서로를 피하듯이 자라면서 연결의 지선과 간선도 피합니다.

**경사.** 지선과 간선은 철도 노선이므로 마을 노선과 똑같이 경사를 잡고, 다리를 놓고, 터널을 뚫고, 교차하며, 위의 `villageRailClimb`과 가교 및 터널 설정을 따릅니다. 지선이 간선과 만나는 곳에서는 둘 다 평평하며 그 옆의 역도 그렇습니다.

**접합부.** 지선은 간선의 가까운 선로에만 합류합니다. 그 선로는 지선 가운데가 만나는 곳에서 끊기고, 지선의 왼쪽 선로는 왼쪽으로 휘어 들어가고 오른쪽 선로는 오른쪽으로 휘어 들어가며, 먼 쪽 선로는 곧게 지나갑니다. 선로가 둘이고 간선이 위에 놓이며 지선이 아래에서 올라오는 경우입니다.

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x`는 노반이고 `o`는 선로입니다. 두 지선이 몇 블록 안에서 서로 도착하게 되면 두 번째 마을의 첫 노선이 첫 번째에 맞춰 옆으로 옮겨 가고, 둘은 대신 십자로에서 만납니다. 각 지선은 위와 똑같이 자기 쪽 가까운 선로에만 합류하고, 간선의 두 선로는 지선 가운데에서 모두 끊기며, 어떤 레일도 다른 레일을 가로지르지 않습니다.

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

선로가 하나뿐인 간선에는 다른 지선에 내줄 두 번째 선로가 없으므로, 두 지선이 선로 하나 위에서 정면으로 만나게 되는 연결은 깔지 않습니다. 선로가 하나면 지선의 선로가 왼쪽 간선 선로로 휘어 들어가고, 그 휘어지는 곳 너머의 간선 선로는 그곳에서 끝납니다. 곡선은 모양이 고정되어 놓이므로, 바닐라 레일은 접합부가 그려진 곳에서만 방향이 바뀌고 다른 곳에서는 바뀌지 않습니다.

**역.** 접합부 앞 지선의 마지막 줄들이 역입니다. `villageRailLinkPlatformBlock` 승강장이 레일과 같은 높이로 놓이고, 바깥 가장자리를 따라 `villageSubwayRailingBlock` 난간이 둘리며, 각 승강장의 중간에 `villageSubwayBenchBlock` 벤치가 놓입니다.

**지하철.** 지하철 노선만 있는 팩에서는 연결이 마을의 첫 지하철 노선을 따릅니다. 노선은 지면에서 간선 쪽으로 올라오며, 경사로의 길이는 `villageSubwayDepth` 곱하기 `villageSubwayClimb`줄이고, 지상에서 역과 접합부에 닿습니다. 이런 마을은 한쪽, 즉 연결이 더 짧은 쪽으로만 연결되며, 간선은 `villageRail` 설정으로 지은 지상 철도입니다. 지선에 그 경사로와 역을 둘 공간이 없으면 간선이 지하철로 내려갑니다. 이때 지선과 간선을 포함한 연결 전체가 `villageSubwayDepth`의 지하에 남고, `villageSubway` 설정으로 지어지며, 역 없이 같은 접합부에서 만납니다.

#### 마을 장식

*마을*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 설정                  | 유형               | 기본값 | 설명                                                                                                                                                                          |
| --------------------- | ------------------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | `name=weight` 목록 | 없음   | 이 팩의 월드젠을 마을 도로의 갓길을 따라 흩뿌립니다. 이름은 월드젠 레지스트리 키이고, 가중치는 그 항목이 위치에서 차지하는 몫이며, `empty=weight`는 비워 두는 위치의 몫입니다 |
| `villageDecorSpacing` | 정수, 1에서 16     | `3`    | 마을 도로 양쪽을 따른 장식 위치 사이의 간격(블록 수)입니다. 1에서 16으로 제한됩니다. 간격보다 넓은 템플릿은 이웃을 비좁게 만들 수 있습니다                                    |

`villageDecor`는 팩의 월드젠을 마을 도로의 갓길을 따라 흩뿌리며, 마을이 맨 풀밭에 선 집들로 보이지 않게 하는 것이 이것입니다. 각 항목은 `name=weight`이며, 이름은 월드젠 레지스트리 키인 `mypack:street_flowers`이고, 가중치는 그 항목이 위치에서 차지하는 몫입니다. 이름 `empty`는 비워 두는 위치의 몫이며 올바르게 지정해야 하는 항목입니다. 이것이 없는 목록은 모든 갓길의 모든 위치를 채워, 마을이 거리가 아니라 묘목장이 되기 때문입니다.

위치는 도로 양쪽을 따라 `villageDecorSpacing`블록 간격(기본값 3)으로 놓이며, 월드 좌표에서 세므로 간격이 한 도로 조각에서 다음 조각으로 이어집니다. 간격보다 넓은 템플릿은 이웃을 비좁게 만들 수 있습니다. 위치가 마을의 어떤 조각 안, 도로 위, 문 앞, 또는 단단한 것 위에 선 열린 공기가 아닌 곳에 해당하면 건너뜁니다. 위치에서 무엇이 자라는지는 월드 시드와 위치 자체로 정해지므로, 같은 월드는 항상 같은 방식으로 흩뿌립니다.

이름은 `<namespace>/worldgen/*.json`의 일반 월드젠 항목을 가리키므로, `decoration`, `tree`, `imprint`가 모두 쓰이며 각각 자기 블록, 크기, 흩뿌림을 유지합니다. 여기서는 그 항목의 형태만 쓰입니다. 생물 군계, 차원, 높이, 희귀도는 그 항목이 월드 전반에 스스로 퍼지는 방식이며 마을은 이를 참조하지 않으므로, 갓길용 항목은 다른 용도로 쓰지 않고 작성하는 것이 가장 좋습니다. 갓길은 지면 위의 열린 공기이므로 이런 항목은 `replace`를 `minecraft:air`로 설정해야 합니다. `replace`를 전혀 지정하지 않은 항목은 일반 기본값 `minecraft:stone`을 받아 여기서 아무것도 세우지 못합니다.

`terrainAdaptation`이 `true`인 동안, 위치에서 자란 것은 마을 자체의 정리에 맞서 보호되므로, 갓길에 선 나무는 다음 청크를 꾸밀 때 다시 베어지지 않습니다. `false`이면 맞서 보호할 정리가 없으며 흩뿌림은 같습니다.

#### 생물 군계별 마을 설정

*마을*

**생물 군계 하나가 다르게 지을 수 있습니다.** `settings` 안의 `biomes` 객체는 지정한 생물 군계의 자체 마을 설정을 담으므로, 사막 마을은 사암 거리를, 평원 마을은 콘크리트를 까는 일이 둘이 별도 팩이 아니어도 가능합니다. 생물 군계는 `minecraft:desert` 같은 id나 `SANDY`, `SNOWY`, `MESA`, `JUNGLE` 같은 Forge 생물 군계 유형으로 지정합니다. 정확한 id가 유형보다 먼저 확인되므로, 일반 규칙을 생물 군계 하나에 대해 재정의할 수 있습니다. 섹션 안에서 지정하지 않은 모든 것은 그 위의 일반 설정으로 대체됩니다.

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

도로, 다리, 철도, 지하철, 역, 하수도가 받는 모든 블록 설정이 이것에 반응하며, 가중치 혼합 구문도 섹션 안에서 밖과 똑같이 작동합니다. 생물 군계는 조각이 지어질 때 읽고, 지면의 생물 군계가 바뀌는 곳마다 블록을 다시 가져오므로, 사막을 벗어나는 도로나 철도는 경계에서 곧바로 재료가 바뀝니다. 월드를 불러올 때 로그 한 줄에 팩이 제공한 섹션 수와 그 이름이 나오고, 디버그를 `true`로 두면 각 생물 군계가 어느 섹션을 택했는지, 또는 아무것도 택하지 않았다면 무엇에 반응했을 것인지가 나옵니다.

### Blast Plaster

*그룹별 역할*

폭발 뒤에 일어나는 일이며 `<namespace>/blastplaster/*.json`에서 읽습니다. `default`는 팩이 결정하게 하고, `global`은 팩 파일을 무시하고 Blast Plaster의 설정 위에 이 모드 자체의 기본값을 두며, `off`는 Blast Plaster를 전적으로 자체 설정에 돌려줍니다.

### 구조물

*그룹별 역할*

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

| 설정                            | 유형                                         | 기본값  | 설명                                                                                                                                                                                            |
| ------------------------------- | -------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | `structure=chunks` 목록                      | 바닐라  | 구조물이 시드되는 간격입니다. 사원, 해저 신전, 삼림 대저택, 엔드 도시, 요새에 적용되며, `mineshafts`에서는 바닐라가 그렇게 배치하므로 그 수만큼의 청크마다 하나라는 뜻입니다                    |
| `structureSeparation`           | `structure=chunks` 목록                      | 바닐라  | 같은 구조물 둘이 가질 수 있는 최소 거리입니다. 해저 신전, 삼림 대저택, 엔드 도시, 요새, 마을에 적용되며, 마을에서는 격자가 허용하는 것과 상관없이 한 마을과 다음 마을 사이의 최소 청크 수입니다 |
| `structureMinDistanceFromSpawn` | `structure=blocks` 목록                      | 바닐라  | 월드 스폰에서 얼마나 떨어져야 구조물이 생성되기 시작하는지 정합니다                                                                                                                             |
| `structureBiomes`               | `structure=biome,biome` 목록                 | 바닐라  | 구조물이 생성되는 생물 군계이며, 레지스트리 이름이나 생물 군계 사전 유형으로 지정합니다. 이 버전에서는 엔드가 하나의 생물 군계이므로 엔드 도시를 제외한 모든 구조물에 적용됩니다                |
| `structureBiomesAreBlacklist`   | `structure=true` 또는 `structure=false` 목록 | `false` | 각 구조물의 생물 군계 목록의 방향                                                                                                                                                               |
| `structureSpawns`               | `structure=entity:weight:least:most` 목록    | 바닐라  | 주변 생물 군계가 무엇을 말하든 구조물이 스폰하는 몹입니다. 사원, 해저 신전, 네더 요새만 이런 목록을 유지하며, 등호 뒤를 비운 줄은 그 구조물이 자체적으로 아무것도 스폰하지 못하게 합니다        |
| `structureSpawners`             | `structure=entity` 목록                      | 바닐라  | 바닐라 구조물 안의 몬스터 생성기가 스폰하는 것이며, 쉼표로 구분하면 몬스터 생성기마다 무작위로 하나를 고릅니다. 몬스터 생성기를 놓는 네 가지는 던전, 폐광, 네더 요새, 요새입니다                |
| `structureAt`                   | `structure=x,z` 목록                         | 없음    | 구조물을 정확한 위치에 고정합니다. [정확한 위치의 구조물](07-generating-the-world.md#정확한-위치의-구조물)을 참고하세요                                                                         |
| `structureMost`                 | `structure=count` 목록                       | 없음    | 차원이 가질 수 있는 구조물의 최대 수입니다. 마을만 읽으며, `structureAt`으로 고정한 마을은 그와 상관없이 세워집니다                                                                             |

바닐라 구조물을 차원별로 이름으로 끌 수 있습니다. 배치는 한 줄에 하나씩 `structure=value`로 쓰는 네 가지 목록으로 제어합니다. `structureSpacing`은 시드되는 간격, `structureSeparation`은 둘 사이의 최소 거리, `structureMinDistanceFromSpawn`은 얼마나 멀리서 시작하는지, `structureBiomes`와 `structureBiomesAreBlacklist`는 허용되는 곳입니다.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

모든 구조물이 모든 설정을 이해하는 것은 아닙니다. 간격은 사원, 해저 신전, 삼림 대저택, 엔드 도시, 요새에 적용되며, `mineshafts`에서는 바닐라가 그렇게 배치하므로 격자가 아니라 그 수만큼의 청크마다 하나라는 뜻입니다. 분리 거리는 해저 신전, 삼림 대저택, 엔드 도시, 요새, 마을에 적용되며, 마을에서는 격자가 허용하는 것과 상관없이 한 마을과 다음 마을 사이의 최소 청크 수입니다. `structureMost`는 차원이 가질 수 있는 구조물의 수를 `villages=100`처럼 제한합니다. 그만큼 세워지면 격자가 어디에 두든 더 이상 세워지지 않지만, `structureAt`으로 고정한 마을은 그와 상관없이 세워집니다. 마을만 이것을 읽습니다. 생물 군계는 엔드 도시를 제외한 모든 구조물에 적용되는데, 이 버전에서 엔드는 하나의 생물 군계라서 고를 것이 없기 때문입니다. 엔드 도시는 여전히 격자 안에서 자기 위치를 고릅니다. 지표가 y60에 이르는 바깥 섬 위에만 서므로, 간격을 늘리면 수가 줄어들 뿐 허공 위에 놓을 수는 없습니다. 네더 요새는 바닐라가 노출하지 않는 고정 격자에 놓이므로 생물 군계와 스폰 거리 목록만 적용됩니다. 마을은 자체 `villageSpacing`, `villageBiomes` 등을 그대로 유지합니다.

`structureSpawns`는 주변 생물 군계가 무엇을 말하든 구조물이 스폰하는 몹을 교체하며, `structure=namespace:entity:weight:least:most`로 쓰고 쉼표로 구분합니다.

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

이 버전에서는 사원, 해저 신전, 네더 요새만 이런 목록을 유지합니다. 마을은 조각 자체에서 주민을 배치하고, 폐광, 요새, 엔드 도시는 대신 몬스터 생성기와 배치된 몹을 씁니다. 위의 해저 신전처럼 등호 뒤를 비운 줄은 그 구조물이 자체적으로 아무것도 스폰하지 못하게 합니다.

`structureSpawners`는 바닐라 구조물 안의 몬스터 생성기가 스폰하는 것을 정하며, `structure=namespace:entity`로 쓰고 쉼표로 구분하면 몬스터 생성기마다 무작위로 하나를 고릅니다.

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

바닐라 구조물 네 가지가 몬스터 생성기를 놓습니다. 던전 방, 폐광 복도, 네더 요새 왕좌, 요새 차원문 방입니다. 각각 따로 적용되므로 다른 모드가 놓은 몬스터 생성기는 건드리지 않습니다. 던전은 보통 Forge를 통해 모드가 추가하는 목록에서 고르므로, 여기에 지정하면 그 선택도 대신하게 됩니다.

간격은 구조물이 시드되는 위치를 정하므로, 이미 존재하는 월드에서 바꾸면 이미 있는 것은 그대로 두고 새 구조물은 다른 격자에 놓입니다.

### 스폰

*그룹별 역할*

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

| 설정                          | 유형                    | 기본값 | 설명                                                                                                                                                                                                      |
| ----------------------------- | ----------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | 소수                    | `1.0`  | 낮의 지표에서 적대적 몹이 스폰하는 데 곱하는 배율이며 `1.0`이 바닐라입니다. 따라서 동굴은 건드리지 않고 낮의 지표 스폰을 끌 수 있습니다                                                                   |
| `surfaceNightMonsterRate`     | 소수                    | `1.0`  | 밤의 지표에 대한 같은 값                                                                                                                                                                                  |
| `undergroundDayMonsterRate`   | 소수                    | `1.0`  | 낮의 지하에 대한 같은 값                                                                                                                                                                                  |
| `undergroundNightMonsterRate` | 소수                    | `1.0`  | 밤의 지하에 대한 같은 값                                                                                                                                                                                  |
| `monsterCap`                  | 정수                    | `-1`   | 한 번에 불러올 수 있는 적대적 몹의 수입니다. 바닐라는 70이고, `-1`이면 그대로 둡니다                                                                                                                      |
| `creatureCap`                 | 정수                    | `-1`   | 수동적 동물에 대한 같은 값입니다. 바닐라는 10입니다                                                                                                                                                       |
| `ambientCap`                  | 정수                    | `-1`   | 박쥐 등에 대한 같은 값입니다. 바닐라는 15입니다                                                                                                                                                           |
| `waterCreatureCap`            | 정수                    | `-1`   | 오징어에 대한 같은 값입니다. 바닐라는 5입니다                                                                                                                                                             |
| `monsterSpawnLight`           | 정수                    | `-1`   | 바닐라 검사에 더해 적대적 몹의 스폰이 허용하는 최대 블록 밝기입니다. `0`은 횃불이 동굴을 완전히 보호하는 최신 규칙이며, `-1`은 바닐라의 확률을 유지합니다                                                 |
| `skyAnimals`                  | 불리언                  | `true` | `true`: Rubic 월드가 지형 범위 위에 생성하는 땅, 특히 하늘 섬에 수동적 몹이 자리 잡습니다. `false`: 동물과 박쥐는 아래의 지면에 머뭅니다. 몬스터 생성기는 둘 다 무시합니다                                |
| `threatItems`                 | `item=level,count` 목록 | 없음   | 소지자의 위협 점수를 올리는 아이템이며, `,each` 또는 `,batch`를 선택적으로 붙입니다. 기본값인 `each`는 `count`개까지 든 아이템마다 레벨을 더하고, `batch`는 `count`개를 온전히 든 묶음마다 한 번 더합니다 |
| `threatLevels`                | 정수 목록               | 없음   | 각 구간에 들어서는 점수이며 오름차순이므로 `10, 25, 50`이면 구간이 셋입니다. 비어 있으면 위협 수준이 꺼집니다                                                                                             |
| `threatMost`                  | 정수                    | `-1`   | 점수에 상한을 둡니다. `-1`이면 상한이 없습니다                                                                                                                                                            |
| `threatSpawnRate`             | 소수                    | `1.0`  | 최상위 구간의 소지자 128블록 안에서 적대적 몹의 스폰에 다른 배율에 더해 곱하는 배율이며, 낮은 구간은 비례한 몫을 받습니다                                                                                 |
| `threatNotice`                | 소수, 블록              | `0.0`  | 최상위 구간의 소지자를 바닐라를 포함한 적대적 몹이 몇 블록 더 멀리서 보는지 정하며, 역시 낮은 구간에 나누어집니다                                                                                         |
| `threatSays`                  | `band=message` 목록     | 없음   | 플레이어 자신의 구간이 바뀔 때 노란색으로 표시되는 줄이며, 구간 `0`은 첫 구간 아래로 돌아갈 때의 줄입니다                                                                                                 |

생물 군계별 몹 스폰 비율과 상한입니다. 적대적 몹의 스폰은 `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate`, `undergroundNightMonsterRate`로 조절되며, 각각 `1.0`이 바닐라인 배율이므로 동굴은 건드리지 않고 낮의 지표 스폰을 끌 수 있습니다. 상한은 `monsterCap`, 수동적 동물의 `creatureCap`, 박쥐 등의 `ambientCap`, 오징어의 `waterCreatureCap`이며, 바닐라는 70, 10, 15, 5이고 `-1`이면 그대로 둡니다. `monsterSpawnLight`는 바닐라 검사에 더해 적대적 몹의 스폰이 허용하는 블록 밝기를 제한합니다. `0`은 횃불이 동굴을 완전히 보호하는 최신 규칙이고, 기본값 `-1`은 바닐라의 확률을 유지합니다. `skyAnimals`는 Rubic 월드가 지형 범위 위에 생성하는 땅, 특히 하늘 섬에 수동적 몹이 자리 잡는지 정합니다. 기본값 `true`는 맨 위 블록이 어디에 있든 바닐라의 무리를 그대로 두고, `false`는 동물과 박쥐를 아래의 지면에 머물게 합니다. 몬스터 생성기는 둘 다 무시합니다.

위협 수준은 각 플레이어가 지닌 것을 점수로 매기고 월드가 그에 응답하게 합니다. `threatItems`는 셈에 들어가는 아이템을 `item=level,count` 항목으로 나열하며 끝에 `,each` 또는 `,batch`를 선택적으로 붙입니다. 기본값인 `each`는 든 아이템마다 레벨을 더하되 `count`개까지만 세고, `batch`는 `count`개를 든 묶음마다 한 번 레벨을 더하며 온전한 묶음만 셉니다. 아이템의 스택 크기보다 큰 `count`는 스택 크기로 잘리므로, 가득 찬 스택이 항목 하나가 셀 수 있는 최대입니다. 아이템에는 `minecraft:dye:4`처럼 메타데이터를 붙일 수 있습니다. 플레이어뿐 아니라 아이템을 지닌, 로드된 모든 엔티티가 소지자입니다. 플레이어의 주 인벤토리, 방어구, 보조 손, 떨어진 아이템 더미, 상자 노새나 상자가 실린 광산 수레처럼 아이템 인벤토리가 있는 모든 것, 그리고 다른 모든 몹이 든 아이템과 방어구가 포함되므로, 놓여 있거나 타거나 걸어 다니는 것 주위의 지역은 계속 위험합니다. 크리에이티브와 관전자 플레이어는 점수가 0입니다. `threatLevels`는 각 구간에 들어서는 점수로 오름차순이므로 `[10, 25, 50]`이면 구간이 셋이며, `threatMost`는 점수에 상한을 두고 `-1`이면 상한이 없습니다. 점수는 5초마다 계산됩니다. `threatSpawnRate`는 최상위 구간의 소지자 128블록 안에서 적대적 몹의 스폰을 다른 배율에 더해 조절하며, 낮은 구간은 변화의 비례한 몫을 받습니다. `2.0`이면 최상위에서 두 배가 되고 3구간 중 1구간에서는 3분의 1이 더해집니다. `threatNotice`는 최상위 구간의 소지자를 바닐라를 포함한 적대적 몹이 몇 블록 더 멀리서 보는지이며, 역시 낮은 구간에 비례해 나누어집니다. `threatSays`는 플레이어 자신의 구간이 바뀔 때 노란색으로 표시되는 줄이며 `band=message` 항목으로 쓰고, 구간 `0`은 첫 구간 아래로 돌아갈 때의 줄입니다. 엔티티 변형은 `threatLeast`를 설정하여 128블록 안의 소지자가 그 구간 이상에 있을 때만 자연 스폰되게 할 수 있습니다. 두 목록 중 어느 쪽이든 비어 있으면 위협 수준이 꺼집니다.

### 좌석 구조물

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| 설정                  | 유형                    | 기본값                                        | 설명                                                                                                                                                                       |
| --------------------- | ----------------------- | --------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | `structure=mode`의 목록 | 마을과 대저택은 `beard_thin`, 나머지는 `none` | 지형이 어떤 구조물에 어떤 방식으로 맞춰지는지 정합니다. 대상은 마을, 요새, 폐광, 기념비, 대저택이며, 모드는 `none`, `bury`, `beard_thin`, `beard_box`, `encapsulate`입니다 |

`structureAdaptation`은 지형이 어떤 구조물에 어떤 방식으로 맞춰지는지를 `structure=mode` 항목(`"mansions=bury"`, `"monuments=none"`)으로 정합니다. 대상은 마을, 요새, 폐광, 기념비, 대저택이며, 최신 버전이 쓰는 다섯 가지 모드 `none`, `bury`, `beard_thin`, `beard_box`, `encapsulate`를 사용합니다. 마을과 대저택은 따로 지정하지 않으면 `beard_thin`이고, 나머지는 이름을 적지 않으면 `none`입니다. 사원은 아직 지정할 수 없습니다. 사원은 지어지는 도중에야 스스로 자리를 잡기 때문에, 지형이 맞춰질 만한 시점에는 아직 아무것도 없기 때문입니다.

### 좌석 마을

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| 설정                | 유형   | 기본값  | 설명                                                                                                                                                                                                                                                  |
| ------------------- | ------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | 불리언 | `false` | `true`: 마을이 터를 고르고 그 위에 앉는 방식을 바꿉니다. 경사를 맞춘 도로, 자리 잡은 건물, 둔덕으로 쌓은 둘레 등 이 섹션에서 설명하는 모든 것이 해당됩니다. 이 설정이 만든 결과는 영구적입니다. `false`: 마을이 평소처럼 터를 고르고 그 위에 앉습니다 |

**이 설정이 만든 결과는 영구적입니다.** 월드가 만들어지는 시점에 지형을 바꾸므로, 저장 파일에 들어간 내용은 그대로 남습니다. 이전 빌드가 만든 마을은 새 빌드가 다시 찾아가 고치지 않습니다. 따라서 같은 시드로 서로 다른 모드 버전에서 만든 두 월드는 일치하지 않으며, 월드 안의 마을은 해당 청크가 생성된 날의 스냅숏입니다.

`terrainAdaptation`은 마을이 터를 고르고 그 위에 앉는 방식을 바꿉니다. 최신 버전이 구조물을 앉히는 방식의 취지를 가져와 더 발전시킨 것입니다. 마을은 지면 높이 차가 열 블록 이하인 청크에만 세워지며, 다른 마을에서 여덟 청크 안에는 세워지지 않습니다. 그런 청크가 없는 지역에는 아무것도 세워지지 않습니다. 우물은 자신의 바닥면이 닿는 가장 낮은 땅에 앉고 마을 전체가 이에 맞춰 이동하므로, 나머지는 모두 그 높이에서부터 평평해집니다.

도로는 놓이는 대로 경사가 맞춰집니다. 노면은 도로 폭 전체에서 가장 낮은 자연 지면을 따르고, 튀어나온 곳은 깎고 꺼진 곳은 메우며, 경사는 한 걸음에 한 블록을 넘지 않고, 짧은 골짜기는 판자로 다리를 놓습니다. 노면은 지나는 땅에 따라 달라집니다. 흙에는 흙 길, 모래에는 사암, 메사에는 굳은 점토, 돌과 자갈에는 자갈, 물 위에는 판자를 쓰므로, 사막 마을은 흙길 대신 사암 거리가 생기고 풀이 아닌 땅에서도 도로가 사라지지 않습니다. 두 도로가 만나는 곳은 두 경사 중 낮은 쪽에서 만납니다. 둘 다 닿을 수 있는 높이만이 둘 사이에 단차를 남기지 않기 때문입니다.

각 건물은 앞면이 접한 도로보다 한 블록 높게 앉습니다. 도로가 이미 놓였다면 그 도로에서, 아직 놓이지 않았다면 도로가 맞춰질 지면에서 예측해 높이를 읽습니다. 그래서 현관 계단이 노면 위에 놓이고 문은 그 뒤에 자리합니다. 바닥면의 어느 부분이든 두 블록을 넘는 인공 지반이 필요한 건물은 그 자리에 지어지지 않습니다. 건물은 자기 도로를 따라 최대 열두 블록까지 미끄러지듯 이동하며 가장 얕은 자리를 찾고, 찾지 못하면 아예 짓지 않습니다. 그래서 험한 지형의 마을은 공중에 걸친 건물 대신 더 듬성듬성한 모습이 됩니다. 건물 둘레의 고리는 내리막 쪽은 쌓아 올리고 오르막 쪽은 깎아 내며, 한 고리 바깥으로 갈 때마다 한 블록씩 더 낮아집니다.

농장은 바닐라의 지면 높이를 그대로 유지합니다. 가로등은 길 옆 갓길이 아니라 불을 밝히는 도로의 높이에 서고, 도로가 갓길보다 높이 놓인 곳에는 그 밑에 땅을 채웁니다. 바닐라의 횃불 기둥은 이것들이 대신하므로 배치에서 제외됩니다. 각 건물 밑은 아래로 가장 가까운 받침면까지, 그 면과 같은 재료로 채워집니다. 벽과 출입구는 산비탈을 열어 만들고, 지붕 위의 흙은 걷어내며, 구조물 안에 서 있는 나무는 통째로 베어 냅니다. 이때 잎은 나무와 함께 사라지지만 서 있는 가지가 아직 갖고 있는 잎은 그대로 둡니다. 대저택과 흩어져 있는 구조물(사원, 오두막, 이글루)도 자리를 잡기 전에 같은 평지 기준을 충족해야 합니다.

이 설정은 월드가 만들어지는 시점에 지형 자체를 바꾸므로, `true`로 생성한 월드는 `false`로 생성한 월드와 다릅니다. 최신 버전도 같은 경고를 싣고 있습니다. 팩이 요청하지 않으면 기본값은 `false`입니다.

### 기반암

*그룹별 역할*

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

| 설정                                | 유형                     | 기본값               | 설명                                                                                                                                                                                                                    |
| ----------------------------------- | ------------------------ | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 불리언                   | `false`              | `true`: 월드 바닥의 울퉁불퉁한 기반암을 평평한 계층으로 바꿉니다. 기본적으로 새 청크에만 적용되며, `flatBedrockRetrogen`이 `true`이면 기존 청크에도 적용됩니다. `false`: 기반암이 울퉁불퉁한 채로 남습니다              |
| `flatBedrockRetrogen`               | 불리언                   | `false`              | `true`: 이미 존재하는 청크의 기반암도 평평하게 만듭니다. 청크마다 한 번만 처리하고 그 사실을 기억하며, 되돌릴 수 없습니다. 원래 패턴은 어디에도 기록되지 않습니다. `false`: 이미 존재하는 청크는 기반암을 그대로 둡니다 |
| `flatBedrockRetrogenKey`            | 문자열                   | `0000`               | 값을 바꾸면 모든 청크가 다시 평탄화 대상이 됩니다. 이미 존재하는 청크는 `flatBedrockRetrogen`이 `true`일 때만 처리됩니다                                                                                                |
| `bedrockLayers`                     | 정수                     | `1`                  | 남겨 둘 기반암 계층의 수                                                                                                                                                                                                |
| `flatBedrockRoof`                   | 불리언                   | `false`              | `true`이면 네더 천장처럼 차원에 기반암 천장이 있는 경우 그 천장도 평평하게 만듭니다. `false`이면 기반암 천장은 울퉁불퉁한 채로 남습니다                                                                                 |
| `flatBedrockFiller`                 | 블록                     | 비어 있음            | 제거된 기반암을 대신하는 블록입니다. 비어 있으면 차원별로 돌, 네더랙, 엔드 돌을 고릅니다                                                                                                                                |
| `flatBedrockFillers`                | `dimension=block`의 목록 | 네더와 엔드의 기본값 | 차원별 채움 블록으로, 이름을 적은 차원에서는 `flatBedrockFiller`보다 우선합니다                                                                                                                                         |
| `flatBedrockDimensions`             | 정수 목록                | `0`, 오버월드        | 평탄화할 차원입니다. 비어 있으면 모든 차원입니다                                                                                                                                                                        |
| `flatBedrockDimensionsAreBlacklist` | 불리언                   | `false`              | `true`이면 목록에 있는 차원은 평탄화에서 제외됩니다. `false`이면 목록에 있는 차원에만 적용됩니다                                                                                                                        |
| `flatBedrockBiomes`                 | 생물 군계 이름 목록      | 없음                 | 평탄화할 생물 군계로, 친숙한 이름, 전체 레지스트리 이름, `mesa` 같은 경로만 쓴 이름, 또는 `#` 생물 군계 사전 유형을 대소문자 구분 없이 적습니다. 비어 있으면 모든 생물 군계입니다                                       |
| `flatBedrockBiomeTypes`             | 사전 유형의 목록         | 없음                 | `flatBedrockBiomes`와 함께 평탄화할 생물 군계 사전 유형입니다. `OCEAN`, `RIVER`, `MOUNTAIN` 등이 있습니다                                                                                                               |
| `flatBedrockBiomesAreBlacklist`     | 불리언                   | `false`              | `true`이면 목록에 있는 생물 군계는 평탄화에서 제외됩니다. `false`이면 목록에 있는 생물 군계에만 적용됩니다                                                                                                              |

`flatBedrock`은 울퉁불퉁한 계층을 차원별, 생물 군계별로 직접 고른 채움 블록의 평평한 계층으로 바꿉니다. `flatBedrockRetrogen`은 이미 존재하는 청크에도 이를 적용합니다. 되돌릴 수 없으며, 원래 패턴은 어디에도 기록되지 않습니다. `bedrockLayers`는 남겨 둘 계층의 수를 정하고, `flatBedrockRoof`는 차원에 천장이 있으면 천장에도 적용하며, `flatBedrockFiller`는 제거된 기반암을 대신할 블록입니다. 비워 두면 차원별로 고르고, 대신 `flatBedrockFillers`로 차원마다 하나씩 지정할 수 있습니다. 어느 차원과 생물 군계에 적용할지는 `flatBedrockDimensions`, `flatBedrockBiomes`, `flatBedrockBiomeTypes`가 정하며, `flatBedrockDimensionsAreBlacklist`와 `flatBedrockBiomesAreBlacklist`는 이 목록을 제외 목록으로 바꿉니다.

### 먼 곳의 느린 틱

*그룹별 역할*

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

엔티티는 서버에 가장 큰 비용을 치르게 하는데, 대부분은 플레이어 근처에 있지 않습니다. `slowDistantEntities`는 `slowDistance` 블록 안에 플레이어가 없는 청크에 `slowRate`틱마다 한 번만 틱을 줍니다. 그래서 그 안의 것들도 여전히 움직이고, 떠다니고, 타고, 사라지지만 더 느린 속도로 그럴 뿐입니다. 틱을 전혀 받지 못하는 것은 없습니다.

| 키                    | 필수   | 값                                          | 기본값                | 설명                                                                                                                                |
| --------------------- | ------ | ------------------------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | 아니요 | 불리언                                      | `true`                | `true`: 무엇이든 느리게 합니다. `false`: 아무것도 느리게 하지 않습니다                                                              |
| `slowedKinds`         | 아니요 | `items`, `experience`, `projectiles`의 목록 | `{items, experience}` | 어떤 종류에 더 적은 틱을 줄지 정합니다. 스스로 판단하는 것은 항상 대신 느려지며 여기에 적지 않습니다. 기계는 절대 느려지지 않습니다 |
| `slowDistance`        | 아니요 | 정수, 64 이상                               | `192`                 | 가장 가까운 플레이어로부터 얼마나 멀어야 청크가 느려지는지                                                                          |
| `slowRate`            | 아니요 | 정수, 1~20                                  | `4`                   | 느려진 청크에는 이 횟수마다 한 번의 틱이 주어집니다. `1`은 아무것도 느리게 하지 않습니다                                            |
| `neverSlowed`         | 아니요 | 엔티티 이름의 목록                          | 없음                  | 아무리 멀리 있어도 그대로 둡니다                                                                                                    |
| `slowRecheck`         | 아니요 | 정수, 1~100                                 | `20`                  | 가장 가까운 플레이어까지의 거리를 얼마나 자주 다시 계산하는지                                                                       |

스스로 판단하는 모든 것, 즉 어떤 모드에서 왔든 모든 몹, 동물, 주민, 골렘은 나머지와 다르게 취급되며 `slowedKinds`에는 아예 적지 않습니다. 플레이어가 걷는 모습을 볼 수 있으므로 틱을 줄이는 일은 없습니다. 대신 매 틱 그대로 틱을 받되 생각하는 빈도만 줄입니다. 다음에 무엇을 할지 정하는 두뇌 부분은 가장 비용이 큰 부분이기도 한데, 세 틱마다가 아니라 `slowRate`틱에 한 번만 호출됩니다. 움직이고, 떨어지고, 익사하고, 타고, 길을 찾는 것은 평소와 똑같이 하며, 주변에 아무도 없는 동안 마음을 덜 자주 바꿀 뿐입니다. 눈에 보이는 것이 없고, 끊기는 동작도 따라잡는 동작도 없으며, 플레이어가 다가가면 시야에 들어오기 전에 이미 평소 상태로 돌아와 있습니다. 눈치챌 수 없으므로 선택 사항이 아니며, 느리게 하기가 켜져 있으면 어디서나 적용됩니다.

틱을 덜 받는 것도 나이는 평소 속도로 먹습니다. 떨어진 아이템과 경험치 구슬은 각자 사라질 때를 정하는 카운터를 가지고 있으며, 느려진 청크가 틱을 건너뛰는 순간에도 이 카운터는 어쨌든 진행됩니다. 그래서 아이템은 이십 분이 아니라 여전히 오 분 동안 땅에 놓여 있습니다. 줄어드는 것은 매 틱 하는 일뿐이며, 지속 시간은 줄어들지 않습니다.

무언가가 일부러 로드된 상태로 붙들고 있는 청크는 아무리 멀리 있어도 느려지지 않습니다. 청크 로더가 유지하는 청크가 그런 경우이며, 청크를 유지하는 이유가 바로 그 안의 것이 계속 돌아가게 하는 데 있으므로, 주인이 다른 곳에 있는 동안 돌아가도록 둔 농장은 만들어진 속도로 작동합니다. 월드 스폰 주변의 청크는 이에 해당하지 않습니다. 아무도 그것을 요청하지 않았으므로 다른 곳과 똑같이 느려집니다.

청크 전체가 함께 느려지거나 함께 느려지지 않으므로, 그 안의 것들은 여전히 제대로 행동합니다. 아이템은 같은 더미에 쌓이고, 몹은 옆의 몹을 계속 따라갑니다. 모든 플레이어는 각자 따로 계산되므로, 혼자 멀리 떨어져 있는 사람 주변에도 어디서든 조용한 공간이 남습니다. 탑승 중이거나, 이름이 붙었거나, 길들여졌거나, 끈으로 묶였거나, 발광 중이거나, 사라지지 않게 되어 있거나, 효과를 받는 중이거나, 이미 플레이어를 쫓는 중인 것은 아무리 멀리 있어도 그대로 두며, 모든 기계도 마찬가지입니다. 모드가 추가한 월드를 포함한 모든 월드에 적용됩니다.

### 청크 작업 지켜보기

*그룹별 역할*

`worldgenDebug`를 `true`로 두면, 백 라운드마다 한 줄씩 월드가 청크 작업에 시간을 어떻게 쓰고 있는지 알려 줍니다. 새로 만든 청크 수, 놓아준 뒤 다시 가져와야 했던 청크 수, 그중 아직 기록을 기다리는 대기열이 아니라 디스크에서 가져온 수, 열린 지역 파일 수와 그것이 한꺼번에 모두 닫힌 횟수, 그리고 어느 한 시점에 가장 많이 보유한 청크 수와 처리 대기 중인 기록 수입니다. 땅을 생성하는 데 드는 시간이 생성 자체에서 나오는지, 같은 땅을 다시 가져오는 데서 나오는지 가려내는 용도이므로, 대규모 사전 생성 전에 `true`로 두고 끝난 뒤에 `false`로 두는 것이 좋습니다.

그 뒤로 세 줄이 더 이어집니다. 하나는 청크를 저장소에 다시 기록하는 작업, 하나는 청크의 조명 작업이며, 나머지 하나는 땅 만들기 자체를 지면, 게임이 그 위에 얹는 장식, 각 모드가 얹는 장식으로 나누어 가장 나쁜 다섯 개의 이름을 보여 줍니다. 그러면 느린 월드를 하나의 비용이 아니라 네 가지 별개의 비용으로 읽을 수 있고, 원인이 되는 모드를 짐작이 아니라 이름으로 확인할 수 있습니다.

### 땅을 미리 만들기

*그룹별 역할*

별도의 섹션을 가질 만큼 크므로 [사전 생성](07-generating-the-world.md#사전-생성)을 참고하세요.

### 차례를 기다리는 블록

*그룹별 역할*

물이 퍼지고, 용암이 식고, 작물이 자라는 것은 모두 어떤 일을 하기 전에 잠시 기다리는 블록이며, 게임은 이 모두를 하나의 힙에 보관합니다. 청크가 기록될 때마다 자기에게 속한 몇 개를 찾으려고 그 힙 전체를 처음부터 끝까지 훑으므로, 월드에 이런 블록이 많을수록 기록되는 청크에 해당하는 것이 하나도 없더라도 모든 기록이 느려집니다. 이제 블록들은 속한 청크별로 정렬되며, 이 정렬은 힙이 바뀌거나 라운드가 넘어가는 즉시 버려지고 다시 이루어집니다. 그래서 청크를 기록할 때는 그 청크에 관한 소수의 블록만 살펴봅니다.

### 청크 안 블록을 위한 공간 늘리기

*그룹별 역할*

청크는 조각으로 나뉘어 보관되며, 각 조각은 그 안에 있는 블록 종류의 목록을 갖고 있고 처음에는 열여섯 개 분량의 공간이 있습니다. 열여섯 개를 넘으면 더 큰 목록을 만들고 조각 안의 사천 개 블록을 모두 복사해 옮겨야 하며, 서른두 개에서 다시, 예순네 개에서 또 그렇게 해야 합니다. 몇 종류의 돌과 광석이 섞인 땅은 이 모든 단계를 넘기므로, 약간의 공간을 위해 네 번이나 복사하게 됩니다. 이제는 처음으로 공간이 모자랄 때 이 크기 중 가장 큰 것으로 바로 넘어갑니다. 복사는 네 번이 아니라 한 번이며, 곧 쓰일 조각에 몇 킬로바이트가 더 드는 정도입니다.

### 쓸 청크 준비하기

*그룹별 역할*

청크를 기록하려면 먼저 디스크에 들어가는 형태로 바꾸어야 하는데, 이때 모든 블록을 훑으면서 각각을 이름으로 표에서 찾습니다. 땅은 같은 것이 길게 이어지므로 같은 돌에 대해 같은 조회가 수천 번 반복되고, 직전 조회의 답을 그냥 기억해 두었다가 다음 블록이 같으면 다시 씁니다. 따질 것이 없어 어느 쪽이든 답이 같으므로, 이는 끌 수 있는 기능이 아닙니다.

### 청크 기록하기

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| 설정               | 유형       | 기본값 | 설명                                                                                                                                                                           |
| ------------------ | ---------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hurryWritesAbove` | 정수, 청크 | `100`  | 기록을 기다리는 완성된 청크가 몇 개를 넘으면, 기록 스레드가 청크 하나를 쓴 뒤 백분의 일 초씩 쉬던 것을 멈추고 최대한 빠르게 쓰는지 정합니다. `0`은 게임처럼 항상 쉬도록 둡니다 |

게임은 완성된 청크를 전용 스레드에서 하나씩 기록하며, 하나를 쓸 때마다 백분의 일 초씩 쉽니다. 이 때문에 디스크가 아무리 빨라도 초당 약 백 개로 제한됩니다. 누군가 플레이하는 동안에는 충분하지만, 땅을 대량으로 만드는 동안에는 한참 모자라서 기록되지 못한 청크가 메모리에 쌓입니다. `hurryWritesAbove`는 기록을 기다리는 청크가 몇 개를 넘으면 쉬는 것을 멈추고 최대한 빠르게 쓸지를 정합니다. 기본값은 `100`이며, 게임 자체가 생성을 늦추기 시작하는 지점과 일치합니다. `0`은 게임처럼 항상 쉬도록 둡니다. 대기 중인 수가 적은 동안에는 아무것도 달라지지 않으며, 이는 평범한 플레이의 모든 순간에 해당합니다.

정리가 실행될 때마다 그 내용이 한 줄로 기록됩니다. 어떤 청소기가 실행됐는지, 얼마나 걸렸는지, 전후로 얼마나 보유했는지, 그때 게임에 얼마나 여유 공간이 있었는지가 적힙니다. 이 공간이 바뀌면 그 사실도 적히는데, 공간이 늘어나는 것 자체가 이런 멈춤 중 가장 긴 것의 원인이기 때문입니다. 필요한 것보다 적은 공간으로 시작한 게임은 게임이 하는 일과 전혀 상관없는 순간에 공간을 늘리려고 반복해서 멈춥니다. 허용된 만큼의 공간으로 시작하면 이를 완전히 피할 수 있습니다.

마지막 한 줄은 지난번 확인 이후 버려진 작업용 폐기물의 양, 그 정리에 걸린 시간과 청소 횟수, 그리고 게임에 허용된 공간 중 지금 얼마를 보유하고 있는지를 알려 줍니다. 땅을 만들면 본질적으로 많은 것이 버려지는데, 모든 청크가 기록되기 전에 새 배열로 바뀌기 때문입니다. 이 정리는 라운드 도중이 아니라 라운드 사이에 이루어지므로, 위의 어떤 집계에서도 시간으로 나타나지 않고 끊김으로 나타납니다.

### 스폰 청크

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| 설정               | 유형                      | 기본값 | 설명                                                                                                                                                                                                                                                                                                                                                           |
| ------------------ | ------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | 정수, 블록                | `128`  | 월드의 스폰 지점에서 몇 블록 떨어진 곳까지 아무도 없어도 청크를 로드된 채로 유지할지 정합니다. B블록은 스폰 청크에서 사방으로 `r = (B + 8) / 16`개의 청크, 총 `(2r+1)²`개를 유지하며, 월드는 시작할 때 그 주변의 `(2r+9)²`개 청크를 준비합니다. `128`이 게임의 기본 동작으로, 289개를 유지하고 625개를 준비합니다. `0`은 아무것도 유지하거나 준비하지 않습니다 |
| `spawnChunkRadii`  | `dimension=blocks`의 목록 | 없음   | 차원별 반경으로, 이름을 적은 차원에서는 `spawnChunkRadius`보다 우선합니다                                                                                                                                                                                                                                                                                      |

게임은 모드가 항상 틱이 도는 장소를 갖도록, 아무도 없어도 월드의 스폰 지점 주변 청크를 로드된 채로 유지합니다. 사방으로 128블록, 약 289개의 청크이며 게임 안에서는 조절할 수 없습니다. `spawnChunkRadius`가 그 거리를 정합니다. `128`은 게임의 기본 동작이자 기본값이며, 더 작은 수는 더 작은 기준점을 유지하고, `0`은 아무것도 유지하지 않아 스폰 지역이 다른 곳처럼 언로드됩니다. `spawnChunkRadii`는 차원별 반경을 `dimension=blocks` 형식으로 한 줄에 하나씩 적어 정하며, 이름을 적은 차원에서는 `spawnChunkRadius`보다 우선합니다.

스폰을 유지하도록 등록된 차원만 스폰을 유지하는데, 게임 자체에서는 오버월드뿐이며 네더와 엔드는 한 번도 유지한 적이 없으므로, 이들에 대해 설정해도 달라지는 것이 없습니다. 모드가 추가한 차원은 그 모드가 요청한 경우에만 스폰을 유지하며, 그렇게 한 모드는 팩이 원하지 않은 289개의 청크를 추가로 들고 있는 경우가 많습니다. 월드가 로드된 채로 남는지 여부는 이 설정이 건드리지 않는 별개의 문제입니다. 모드가 로드 유지로 표시한 차원은 `0`이어도 계속 로드되어 있으며, 다만 청크를 유지하지 않을 뿐입니다. 스폰을 기준점으로 쓰는 대부분의 모드는 289개의 청크가 아니라 그곳에 무언가 있기만 하면 되므로, 작은 수라면 대개 모드가 계속 작동하지만 `0`은 그렇지 않습니다.

### 공허 월드

*그룹별 역할*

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

| 설정                              | 유형       | 기본값            | 설명                                                                                                                                                         |
| --------------------------------- | ---------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `voidWorld`                       | 불리언     | `false`           | `true`: 스폰 지점에 발판이 있는 빈 월드를 생성하며, 몹, 동물, 구조물, 그 밖에 모드가 그곳에 생성했을 모든 것을 막습니다. `false`: 월드가 평소처럼 생성됩니다 |
| `voidPlatformBlock`               | 블록       | `minecraft:stone` | 발판을 이루는 블록                                                                                                                                           |
| `voidPlatformSize`                | 정수, 블록 | `9`               | 발판의 너비로, 스폰 지점을 중심으로 놓이도록 홀수로 내림합니다                                                                                               |
| `voidPlatformHeight`              | 정수       | `64`              | 월드 바닥에서 발판까지의 높이                                                                                                                                |
| `voidWorldDimensions`             | 정수 목록  | `0`, 오버월드     | 비울 차원입니다. 발판은 오버월드에만 주어집니다                                                                                                              |
| `voidWorldDimensionsAreBlacklist` | 불리언     | `false`           | `true`: 나열한 차원이 그대로 남는 차원입니다. `false`: 나열한 차원만 영향을 받습니다                                                                         |

`voidWorld`는 스폰 지점에 발판이 있는 빈 월드를 생성하며, 몹, 동물, 구조물, 그 밖에 모드가 그곳에 생성했을 모든 것을 막습니다. 발판의 블록, 크기, 높이는 `voidPlatformBlock`, `voidPlatformSize`, `voidPlatformHeight`입니다. 크기는 발판이 스폰 지점 중앙에 놓이도록 홀수 블록 수로 내림합니다. `voidWorldDimensions`는 어느 월드를 비울지 고르며 기본값은 오버월드뿐이고, `voidWorldDimensionsAreBlacklist`는 이 목록을 그대로 둘 차원의 목록으로 바꿉니다. 네더와 엔드도 오버월드와 같은 방식으로 비워지며, 이 버전이 만드는 것이든 모드가 대체한 것이든 마찬가지입니다. 발판은 오버월드에만 주어지므로, 비워진 네더나 엔드로 들어가는 길은 팩이 직접 마련해야 합니다. 비워진 엔드에는 드래곤도, 수정도, 기반암 분수도 없는데, 이들을 만드는 전투가 시작되지 않기 때문입니다.

### 드래곤

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| 설정          | 유형   | 기본값 | 설명                                                                                                                                                                                                               |
| ------------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dragonFight` | 불리언 | `true` | `true`: 이 모든 것이 아예 일어납니다. 드래곤, 체력 막대, 수정, 드래곤이 서 있는 분수, 플레이어가 엔드 수정으로 시작하는 부활이 포함됩니다. `structures` 그룹에 속합니다. `false`: 이 중 아무것도 일어나지 않습니다 |

`dragonFight`는 `structures` 그룹에 속하며, 이 모든 것이 아예 일어날지를 정합니다. 드래곤, 체력 막대, 수정, 드래곤이 서 있는 분수, 플레이어가 엔드 수정으로 시작하는 부활이 포함됩니다. 비워진 엔드는 팩이 요청하지 않으면 이를 제외하고, 평범한 엔드는 팩이 달리 말하지 않으면 이를 갖추므로, `dragonFight`는 어느 쪽으로든 설정해 둘 만합니다.

### 지형

*그룹별 역할*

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

| 설정                            | 유형             | 기본값                           | 설명                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------------- | ---------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | 문자열           | 비어 있음                        | 월드를 만든 화면에서 무엇을 골랐든, 모든 새 월드를 만들 때 쓰는 월드 유형입니다. `default`, `largebiomes`, `amplified`, `customized` 또는 모드가 추가한 유형이 가능합니다. 전용 서버는 월드를 로드하기 전에 이 값을 `server.properties`의 `level-type`으로 기록하며, `level-type`이 이미 `worldTypeExceptions`에 있는 유형이면 기록하지 않습니다. 비워 두면 선택을 월드를 만드는 사람에게 맡깁니다 |
| `worldTypeExceptions`           | 월드 유형의 목록 | `flat`, `debug_all_block_states` | `worldType`이 그대로 두는 선택지                                                                                                                                                                                                                                                                                                                                                                   |
| `worldSeed`                     | 문자열           | 비어 있음                        | 모든 새 월드를 만들 때 쓰는 시드로, 직접 입력하는 것과 같은 방식으로 적습니다. 숫자는 그대로 쓰이고, 그 밖의 것은 게임이 하는 방식대로 숫자로 바뀝니다. 전용 서버는 월드를 로드하기 전에 이 값을 `server.properties`의 `level-seed`로 기록합니다                                                                                                                                                   |
| `terrainWorldTypes`             | 월드 유형의 목록 | 없음                             | 지형 설정이 적용될 월드 유형입니다. 비어 있으면 모든 유형입니다                                                                                                                                                                                                                                                                                                                                    |
| `terrainWorldTypesAreBlacklist` | 불리언           | `false`                          | `true`: 목록에 있는 월드 유형은 그대로 남습니다. `false`: 목록에 있는 월드 유형에만 적용됩니다                                                                                                                                                                                                                                                                                                     |

`worldType`은 월드를 만든 화면에서 무엇을 골랐든 새 월드가 어떤 종류의 월드가 될지 정합니다. `default`, `largebiomes`, `amplified`, `customized` 또는 `biomesop`, `realistic`처럼 모드가 추가한 유형이 가능합니다. 하나의 월드 유형을 중심으로 만든 팩은 여기에 그 이름을 적고, 모든 새 월드가 그렇게 만들어집니다. 기본값인 비어 있음은 선택을 월드를 만드는 사람에게 맡깁니다. 이미 존재하는 월드는 만들 때의 유형을 유지하며, 어떤 것도 제공하지 않는 이름은 기록만 남기고 무시됩니다. `worldTypeExceptions`는 그대로 두는 선택지를 적습니다. 처음에는 슈퍼플랫과 디버그 월드이며, 하나의 월드 유형만 원하는 팩이 테스트하는 사람에게서 슈퍼플랫을 빼앗을 생각은 거의 없기 때문입니다. 월드를 만든 사람은 월드에 들어간 뒤 팩이 유형을 골랐다는 안내를 채팅으로 한 번 받습니다. 그 메시지는 `tellWorldType`으로 정하는 설정 파일의 몫이지 팩의 몫이 아니므로, 플레이하는 사람이 자기 쪽에서 끌 수 있고 어떤 팩도 다시 켤 수 없습니다. 월드를 만들 때 사용한 설정은 유형이 바뀌면 버려집니다. 선택된 유형에 맞춰 쓰인 것이기 때문입니다.

`worldSeed`는 월드를 만든 화면에서 무엇을 입력했든 모든 새 월드를 만들 때 쓰는 시드를 정합니다. 직접 입력하는 것과 같은 방식으로 적습니다. 숫자는 그대로 쓰이고, 그 밖의 것은 게임이 단어를 숫자로 바꾸는 방식대로 숫자로 바뀝니다. 그래서 `Hollow Ridge`와 `-4172144997902289642` 모두 허용되며, 둘 다 언제나 같은 월드를 만듭니다. 기본값인 비어 있음은 선택을 월드를 만드는 사람에게 맡깁니다. 이미 존재하는 월드는 만들 때의 시드를 유지하므로, 이 설정은 새 월드가 얻는 값만 정합니다. 하나의 지도를 중심으로 만든 팩은 여기에 그 시드를 적으며, 그 팩으로 만든 모든 월드가 그 지도가 됩니다.

`generatorOptions`는 해수면, 용암 바다, 모든 지형 노이즈 등 오버월드 자체의 형태를 정하며, 사용자 지정 월드 유형이 쓰는 것과 같은 형식입니다. 월드가 만들어질 때 적용되고 그 이후에는 적용되지 않으므로, 이미 존재하는 월드는 그대로 남습니다. 자체 옵션을 이미 가진 월드는 그것을 유지하며, 로그에는 사용한 문자열이 적힙니다. 전용 서버는 월드를 로드하기 전에 이 값을 `server.properties`의 `generator-settings`로 기록합니다.

Quark의 현실적인 월드 유형처럼 자체 설정을 가지고 월드의 설정은 전혀 보지 않는 월드 유형에는 팩의 설정이 그 유형의 설정에 합쳐져 전달됩니다. 따라서 팩이 다른 것을 요구하지 않는 한 그 유형이 원래 의도한 형태가 유지됩니다.

`terrainWorldTypes`는 설정이 적용될 월드 유형을 적습니다. `default`, `customized`, `biomesop`, `realistic` 등이 있으며, `terrainWorldTypesAreBlacklist`는 이를 그대로 둘 목록으로 바꿉니다. 기본값인 비어 있음은 모든 월드 유형을 뜻합니다. 일반 월드의 형태는 정하되 모드의 월드 유형은 그 모드가 만든 그대로 두고 싶은 팩은 여기에 그 이름을 적으면 끝입니다. 아무것도 합쳐지지 않고, 아무것도 넘겨지지 않으며, 모드 자체의 사용자 지정 화면도 그대로 열립니다. 이름은 월드를 만들 때 사용한 월드 유형과 비교되므로, 여기서 아무것도 제공하지 않는 이름을 적으면 단순히 일치하지 않을 뿐 비용이 들지 않습니다.

아래의 Biomes O' Plenty에 관한 모든 내용은 그 모드가 설치된 경우에만 일어납니다. 작업이 그 모드가 있을 때만 로드되는 호환 코드로 이루어지기 때문입니다. 설치되어 있지 않으면 고를 `biomesop` 월드 유형이 없으며, 그 유형을 적은 팩은 월드가 실제로 만들어진 월드 유형을 그대로 갖게 됩니다.

Biomes O' Plenty 월드에서는 같은 설정이 그 모드가 읽는 표현으로 바뀌므로, 팩이 설정을 따로 한 벌 더 둘 필요가 없습니다. `biomeSize`는 그 모드의 다섯 가지 크기 중 하나가 되고, 노이즈와 규모 설정은 그대로 전달되며, 모드가 읽지 않는 것은 그 사실을 적은 로그 한 줄과 함께 제외됩니다. 그 모드는 사용자 지정 월드 유형보다 훨씬 적은 항목을 읽고, 해수면, 동굴, 호수, 구조물 스위치는 그 설정에서 전혀 읽지 않습니다. 그래서 이들은 대신 모드에 직접 전달되며, 팩은 다른 월드 유형에서와 똑같이 설정합니다.

스스로 정하는 것이 두 가지 있습니다. 강은 그 모드 자체의 계층에서 나오고 설정이 없으므로 `riverSize`는 거기서 아무 의미가 없습니다. 그리고 바다, 산, 지역이 실제로 어디에 있는지도 그 모드의 계층이 정하며, `landScheme`, `tempScheme`, `rainScheme`, `biomeSize`로만 접근할 수 있으므로, 팩은 사용자 지정 월드 유형이 아니라 그 모드의 방식으로 그 월드의 형태를 만듭니다. 생물 군계가 하나뿐인 월드는 여전히 팩이 만들 수 있습니다. 모든 생물 군계를 막고 원하는 하나를 템플릿의 `default`로 적으면 되며, 이는 다른 월드 유형에서와 마찬가지로 그 월드 유형에서도 똑같이 작동합니다.

그 밖에 팩이 하는 모든 것, 즉 생물 군계와 광석 막기, 블록 교체, 평평한 기반암, 구조물 배치, 자체 월드젠은 그 문자열을 거친 적이 없으므로 어떤 월드 유형에서든 똑같이 작동합니다.

#### generatorOptions 키

*모든 키와 그 기본값*

오버월드의 `generatorOptions`는 이스케이프된 문자열로 쓴 JSON 객체입니다. 생략한 키는 여기에 적힌 기본값을 유지합니다. 차원의 `overworld` 지형 유형과 `customized` 월드 유형에 적용되며, 슈퍼플랫 프리셋은 자체 형식을 유지하므로 이 표에서 다루지 않습니다.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

같은 키를 일반 JSON으로 적은 것으로, 각각 기본값을 넣었습니다:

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

| 키                        | 유형   | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                 |
| ------------------------- | ------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `coordinateScale`         | 소수   | `684.412` | 주 지형 노이즈의 가로 규모                                                                                                                                                                                                                                                                                                           |
| `heightScale`             | 소수   | `684.412` | 주 지형 노이즈의 세로 규모                                                                                                                                                                                                                                                                                                           |
| `upperLimitScale`         | 소수   | `512.0`   | 지형의 위쪽을 제한하는 노이즈의 규모                                                                                                                                                                                                                                                                                                 |
| `lowerLimitScale`         | 소수   | `512.0`   | 지형의 아래쪽을 받치는 노이즈의 규모                                                                                                                                                                                                                                                                                                 |
| `depthNoiseScaleX`        | 소수   | `200.0`   | x축 방향 깊이 노이즈의 규모                                                                                                                                                                                                                                                                                                          |
| `depthNoiseScaleZ`        | 소수   | `200.0`   | z축 방향 깊이 노이즈의 규모                                                                                                                                                                                                                                                                                                          |
| `depthNoiseScaleExponent` | 소수   | `0.5`     | 효과가 없습니다. 게임의 깊이 노이즈가 이를 무시하므로 바꿔도 아무것도 달라지지 않습니다. 이를 담은 사용자 지정 월드 문자열이 적힌 그대로 읽히도록 남겨 둔 것입니다                                                                                                                                                                   |
| `mainNoiseScaleX`         | 소수   | `80.0`    | 주 노이즈를 x축 방향으로 늘이는 정도                                                                                                                                                                                                                                                                                                 |
| `mainNoiseScaleY`         | 소수   | `160.0`   | 주 노이즈를 y축 방향으로 늘이는 정도                                                                                                                                                                                                                                                                                                 |
| `mainNoiseScaleZ`         | 소수   | `80.0`    | 주 노이즈를 z축 방향으로 늘이는 정도                                                                                                                                                                                                                                                                                                 |
| `baseSize`                | 소수   | `8.5`     | 지형의 기본 높이                                                                                                                                                                                                                                                                                                                     |
| `stretchY`                | 소수   | `12.0`    | 지형을 세로로 늘이는 정도                                                                                                                                                                                                                                                                                                            |
| `seaLevel`                | 정수   | `63`      | 바다가 차오르는 y 높이                                                                                                                                                                                                                                                                                                               |
| `useLavaOceans`           | 불리언 | `false`   | `true`: 바다를 물 대신 용암으로 채웁니다. `false`: 바다는 물로 채워집니다                                                                                                                                                                                                                                                            |
| `oceanFluid`              | 문자열 | 비어 있음 | 바다, 강, 해수면 아래를 채우는 유체입니다. `minecraft:lava`나 `mypack:molten_ruby` 같은 팩 유체 등 어떤 유체 ID든 쓸 수 있으며, 유체 블록이 있어야 합니다. 비어 있으면 물을 쓰고, `useLavaOceans`가 true이면 용암을 씁니다. 이 키는 `useLavaOceans`보다 우선합니다. 불러오지 않은 유체는 로그에 기록된 뒤 `useLavaOceans`가 정합니다 |
| `useWaterLakes`           | 불리언 | `true`    | `true`: 물 호수를 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                             |
| `waterLakeChance`         | 정수   | `4`       | 물 호수 확률로, 이 값분의 1입니다. 클수록 드뭅니다                                                                                                                                                                                                                                                                                   |
| `useLavaLakes`            | 불리언 | `true`    | `true`: 용암 호수를 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                           |
| `lavaLakeChance`          | 정수   | `80`      | 용암 호수 확률로, 이 값분의 1입니다. 클수록 드뭅니다                                                                                                                                                                                                                                                                                 |
| `useCaves`                | 불리언 | `true`    | `true`: 동굴을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                                |
| `useRavines`              | 불리언 | `true`    | `true`: 협곡을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                                |
| `useDungeons`             | 불리언 | `true`    | `true`: 던전을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                                |
| `dungeonChance`           | 정수   | `8`       | 청크당 던전 시도 횟수                                                                                                                                                                                                                                                                                                                |
| `useStrongholds`          | 불리언 | `true`    | `true`: 요새를 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                                |
| `useVillages`             | 불리언 | `true`    | `true`: 마을을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                                |
| `useMineShafts`           | 불리언 | `true`    | `true`: 폐광을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                                |
| `useTemples`              | 불리언 | `true`    | `true`: 사원, 이글루, 마녀의 오두막을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                         |
| `useMonuments`            | 불리언 | `true`    | `true`: 바다 기념비를 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                         |
| `useMansions`             | 불리언 | `true`    | `true`: 삼림 대저택을 생성합니다. `false`: 생성하지 않습니다                                                                                                                                                                                                                                                                         |
| `biomeDepthWeight`        | 소수   | `1.0`     | 각 생물 군계 고유의 기본 높이에 주는 가중치                                                                                                                                                                                                                                                                                          |
| `biomeDepthOffset`        | 소수   | `0.0`     | 모든 생물 군계의 기본 높이에 더하는 오프셋                                                                                                                                                                                                                                                                                           |
| `biomeScaleWeight`        | 소수   | `1.0`     | 각 생물 군계 고유의 높이 변화에 주는 가중치                                                                                                                                                                                                                                                                                          |
| `biomeScaleOffset`        | 소수   | `0.0`     | 모든 생물 군계의 높이 변화에 더하는 오프셋                                                                                                                                                                                                                                                                                           |
| `fixedBiome`              | 정수   | `-1`      | 모든 열이 받는 숫자 생물 군계 id입니다. -1은 없음을 뜻합니다                                                                                                                                                                                                                                                                         |
| `biomeSize`               | 정수   | `4`       | 줌 단계로 나타낸 생물 군계 크기로, 보통은 4, 거대 생물 군계는 6입니다                                                                                                                                                                                                                                                                |
| `riverSize`               | 정수   | `4`       | 줌 단계로 나타낸 강 크기                                                                                                                                                                                                                                                                                                             |
| `dirtSize`                | 정수   | `33`      | 흙: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                                  |
| `dirtCount`               | 정수   | `10`      | 흙: 청크당 광맥 수                                                                                                                                                                                                                                                                                                                   |
| `dirtMinHeight`           | 정수   | `0`       | 흙: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                                 |
| `dirtMaxHeight`           | 정수   | `256`     | 흙: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                                 |
| `gravelSize`              | 정수   | `33`      | 자갈: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                                |
| `gravelCount`             | 정수   | `8`       | 자갈: 청크당 광맥 수                                                                                                                                                                                                                                                                                                                 |
| `gravelMinHeight`         | 정수   | `0`       | 자갈: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                               |
| `gravelMaxHeight`         | 정수   | `256`     | 자갈: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                               |
| `graniteSize`             | 정수   | `33`      | 화강암: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                              |
| `graniteCount`            | 정수   | `10`      | 화강암: 청크당 광맥 수                                                                                                                                                                                                                                                                                                               |
| `graniteMinHeight`        | 정수   | `0`       | 화강암: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                             |
| `graniteMaxHeight`        | 정수   | `80`      | 화강암: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                             |
| `dioriteSize`             | 정수   | `33`      | 섬록암: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                              |
| `dioriteCount`            | 정수   | `10`      | 섬록암: 청크당 광맥 수                                                                                                                                                                                                                                                                                                               |
| `dioriteMinHeight`        | 정수   | `0`       | 섬록암: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                             |
| `dioriteMaxHeight`        | 정수   | `80`      | 섬록암: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                             |
| `andesiteSize`            | 정수   | `33`      | 안산암: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                              |
| `andesiteCount`           | 정수   | `10`      | 안산암: 청크당 광맥 수                                                                                                                                                                                                                                                                                                               |
| `andesiteMinHeight`       | 정수   | `0`       | 안산암: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                             |
| `andesiteMaxHeight`       | 정수   | `80`      | 안산암: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                             |
| `coalSize`                | 정수   | `17`      | 석탄: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                                |
| `coalCount`               | 정수   | `20`      | 석탄: 청크당 광맥 수                                                                                                                                                                                                                                                                                                                 |
| `coalMinHeight`           | 정수   | `0`       | 석탄: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                               |
| `coalMaxHeight`           | 정수   | `128`     | 석탄: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                               |
| `ironSize`                | 정수   | `9`       | 철: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                                  |
| `ironCount`               | 정수   | `20`      | 철: 청크당 광맥 수                                                                                                                                                                                                                                                                                                                   |
| `ironMinHeight`           | 정수   | `0`       | 철: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                                 |
| `ironMaxHeight`           | 정수   | `64`      | 철: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                                 |
| `goldSize`                | 정수   | `9`       | 금: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                                  |
| `goldCount`               | 정수   | `2`       | 금: 청크당 광맥 수                                                                                                                                                                                                                                                                                                                   |
| `goldMinHeight`           | 정수   | `0`       | 금: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                                 |
| `goldMaxHeight`           | 정수   | `32`      | 금: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                                 |
| `redstoneSize`            | 정수   | `8`       | 레드스톤: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                            |
| `redstoneCount`           | 정수   | `8`       | 레드스톤: 청크당 광맥 수                                                                                                                                                                                                                                                                                                             |
| `redstoneMinHeight`       | 정수   | `0`       | 레드스톤: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                           |
| `redstoneMaxHeight`       | 정수   | `16`      | 레드스톤: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                           |
| `diamondSize`             | 정수   | `8`       | 다이아몬드: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                          |
| `diamondCount`            | 정수   | `1`       | 다이아몬드: 청크당 광맥 수                                                                                                                                                                                                                                                                                                           |
| `diamondMinHeight`        | 정수   | `0`       | 다이아몬드: 가장 낮은 y 높이                                                                                                                                                                                                                                                                                                         |
| `diamondMaxHeight`        | 정수   | `16`      | 다이아몬드: 가장 높은 y 높이                                                                                                                                                                                                                                                                                                         |
| `lapisSize`               | 정수   | `7`       | 청금석: 광맥 크기(블록)                                                                                                                                                                                                                                                                                                              |
| `lapisCount`              | 정수   | `1`       | 청금석: 청크당 광맥 수                                                                                                                                                                                                                                                                                                               |
| `lapisCenterHeight`       | 정수   | `16`      | 청금석 광맥이 중심으로 삼는 y 높이                                                                                                                                                                                                                                                                                                   |
| `lapisSpread`             | 정수   | `16`      | 청금석 광맥이 중심 위아래로 퍼지는 범위                                                                                                                                                                                                                                                                                              |

### 서버

*그룹별 역할*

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

`control.server`는 이 그룹을 정합니다. 팩이 설정할 수 있는 `server.properties`의 줄들이며, 게임 모드, 난이도, LAN으로 연 월드의 명령어가 포함됩니다. 전용 서버에서는 팩이 여기서 설정한 모든 값이 서버가 시작될 때 `server.properties`에 기록되므로 파일에는 실제로 적용 중인 값이 적히고, 서버가 이미 읽은 값도 함께 설정됩니다. 싱글플레이 월드는 각 행에 적힌 대로 통합 서버가 가진 값을 따릅니다. 비어 있거나 숫자가 `-1`이면 서버 자체의 값을 그대로 두며, `control.server`가 `off`이면 모든 줄이 서버가 가진 그대로 유지됩니다.

| 설정                   | 유형                                                                 | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------- | -------------------------------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure`, `spectator` 중 하나 | 비어 있음 | 모든 새 월드를 시작하는 모드로, 싱글플레이에서는 생성 시에만 적용됩니다. 전용 서버는 시작할 때마다 모든 월드를 `server.properties`의 모드로 설정하므로, 이 경우 팩의 모드는 월드를 로드하기 전에 `server.properties`(`gamemode`와 `hardcore`)에 기록됩니다. `hardcore`는 서바이벌에 저장 파일 전체에 걸친 하드코어 플래그를 더한 것이며, `creative`는 치트도 함께 켭니다 |
| `worldLanCommands`     | 불리언                                                               | `true`    | `true`: 싱글플레이 월드를 LAN에 여는 플레이어가 접속하는 모든 사람에게 명령어 사용을 허용할 수 있습니다. `false`: LAN에 열기 화면의 치트 허용 버튼이 회색으로 바뀌고 값이 `false`로 고정되며, 월드는 `/publish`를 포함해 어떻게 요청해도 명령어 없이 열립니다                                                                                                            |
| `worldDifficulty`      | 목록                                                                 | 없음      | 난이도를 `peaceful`, `easy`, `normal`, `hard` 중 하나로 고정합니다. 난이도만 적으면 모든 차원에 적용되고, `dimension=difficulty` 줄은 해당 차원에 한해 그것을 재정의합니다. 전용 서버는 오버월드의 난이도를 `server.properties`의 `difficulty`로 기록합니다                                                                                                              |
| `worldForceGameMode`   | 불리언                                                               | 비어 있음 | `true`: 참가하는 플레이어를 매번 서버의 게임 모드로 되돌리며, `force-gamemode` 줄입니다. LAN으로 연 싱글플레이 월드도 이 값을 따릅니다. `false`: 참가하는 플레이어를 서버의 게임 모드로 되돌리지 않습니다                                                                                                                                                                |
| `worldPvp`             | 불리언                                                               | 비어 있음 | `true`이면 플레이어끼리 해칠 수 있으며, `pvp` 줄입니다. 싱글플레이 월드에도 적용됩니다. `false`이면 플레이어끼리 해칠 수 없습니다                                                                                                                                                                                                                                        |
| `worldFlight`          | 불리언                                                               | 비어 있음 | `true`: 서바이벌에서 비행하는 플레이어를 추방하지 않고 그대로 둡니다. `allow-flight` 줄입니다. 싱글플레이 월드도 이 값을 따릅니다. `false`: 서바이벌에서 비행하는 플레이어를 추방합니다                                                                                                                                                                                  |
| `worldSpawnProtection` | 정수, -1 이상                                                        | `-1`      | 스폰 지점 주변 몇 블록 안에서 관리자만 건축할 수 있는지로, `spawn-protection` 줄이며 0은 없음을 뜻합니다. 전용 서버만 스폰을 보호합니다                                                                                                                                                                                                                                  |
| `worldNether`          | 불리언                                                               | 비어 있음 | `true`: 네더에 들어갈 수 있습니다. `allow-nether` 줄입니다. `false`: 싱글플레이 월드에서도 네더를 닫습니다                                                                                                                                                                                                                                                               |
| `worldCommandBlocks`   | 불리언                                                               | 비어 있음 | `true`: 명령 블록이 실행됩니다. `enable-command-block` 줄입니다. 싱글플레이 월드는 이미 실행하며, `false`는 거기서도 막습니다                                                                                                                                                                                                                                            |
| `worldIdleTimeout`     | 정수, -1 이상                                                        | `-1`      | 플레이어가 가만히 서 있다가 추방되기까지 몇 분인지로, `player-idle-timeout` 줄이며 0은 추방하지 않음을 뜻합니다. 싱글플레이 월드도 이 값을 따릅니다                                                                                                                                                                                                                      |
| `worldMotd`            | 문자열                                                               | 비어 있음 | 서버 목록에서 서버 이름 아래에 표시되는 줄로, `motd` 줄입니다. LAN으로 연 싱글플레이 월드는 소유자와 월드 이름 대신 이것을 표시합니다                                                                                                                                                                                                                                    |
| `worldMaxSize`         | 정수, -1~29999984                                                    | `-1`      | 월드 경계가 중심에서 최대 몇 블록 바깥까지 닿을 수 있는지로, `max-world-size` 줄입니다. 싱글플레이 월드도 이 값을 따릅니다                                                                                                                                                                                                                                               |
| `worldStructures`      | 불리언                                                               | 비어 있음 | `true`이면 새 월드가 구조물을 생성하며, `generate-structures` 줄과 월드 화면의 구조물 생성 선택입니다. 월드가 만들어질 때만 적용됩니다. `false`이면 새 월드에 구조물을 생성하지 않습니다                                                                                                                                                                                 |
| `worldSpawnMonsters`   | 불리언                                                               | 비어 있음 | `true`: 적대적 몹이 스폰합니다. `spawn-monsters` 줄입니다. `false`: 싱글플레이 월드에서도 스폰을 멈춥니다                                                                                                                                                                                                                                                                |
| `worldSpawnAnimals`    | 불리언                                                               | 비어 있음 | `true`: 동물이 스폰합니다. `spawn-animals` 줄입니다. `false`: 싱글플레이 월드에서도 스폰을 멈춥니다                                                                                                                                                                                                                                                                      |
| `worldSpawnNpcs`       | 불리언                                                               | 비어 있음 | `true`: 주민이 스폰합니다. `spawn-npcs` 줄입니다. `false`: 싱글플레이 월드에서도 스폰을 멈춥니다                                                                                                                                                                                                                                                                         |
| `worldViewDistance`    | 정수, -1~32                                                          | `-1`      | 전용 서버가 각 플레이어에게 몇 청크 바깥까지 월드를 보내는지로, `view-distance` 줄입니다. 싱글플레이 월드는 대신 렌더 거리를 따릅니다                                                                                                                                                                                                                                    |
| `worldBuildHeight`     | 정수, -1~256                                                         | `-1`      | 블록을 놓을 수 있는 가장 높은 y로, `max-build-height` 줄이며 64~256 사이의 16의 배수로 반올림됩니다. 싱글플레이 월드도 이 값을 따릅니다                                                                                                                                                                                                                                  |

**`worldGameMode`**(`server` 그룹): `survival`, `hardcore`, `creative`, `adventure`, `spectator` 중 하나입니다. 월드를 만들 때만 적용되며, 이미 존재하는 월드는 건드리지 않고 이후의 모드 변경도 그대로 둡니다. `hardcore`는 서바이벌에 바닐라의 저장 파일 전체 하드코어 플래그를 더한 것이며, `creative`는 생성 화면의 체크박스처럼 치트도 함께 켭니다. 생성 화면은 모드(와 팩의 시드)가 미리 선택된 채로 열립니다. 플레이어가 거기서 바꿀 수 있지만 팩이 생성 시점에 다시 원래대로 되돌립니다. `adventure`와 `spectator`는 그 화면에서 선택할 수 없으며 월드가 만들어질 때 적용됩니다.

**`worldLanCommands`**(`server` 그룹): `true`(기본값)는 LAN 개방 화면을 바닐라와 같게 둡니다. `false`는 치트 허용 버튼을 회색으로 잠그고 `false`로 고정하므로, 월드를 LAN으로 여는 플레이어가 참가하는 모두에게 명령어를 줄 수 없습니다. 월드는 무엇이 요청하든 `/publish`를 포함해 서버 쪽에서도 명령어 없이 열립니다. LAN으로 여는 것만 관할하며, 전용 서버에는 영향이 없습니다.

**`worldDifficulty`**(`server` 그룹): `peaceful`, `easy`, `normal`, `hard` 중 하나입니다. 값만 적으면 모든 차원에 적용되고, `dimension=difficulty` 줄(`-1=hard`)은 차원별로 재정의합니다. 이 고정은 일시 정지 메뉴에서도 유지됩니다. 비어 있으면(기본값) 난이도는 플레이어에게 맡깁니다.

### 로그 기록

*그룹별 역할*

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

| 설정                   | 유형   | 기본값 | 설명                                                                                                                                   |
| ---------------------- | ------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | 불리언 | `true` | `true`이면 각 모드와 광석 유형이 처음 거부될 때 기록합니다. `false`이면 아무것도 기록하지 않습니다                                     |
| `logBlockedBiomes`     | 불리언 | `true` | `true`: 막힌 생물 군계가 무엇인지 모드별 개수를 기록합니다. `false`: 아무것도 기록하지 않습니다                                        |
| `logBlockedGenerators` | 불리언 | `true` | `true`: 각 모드와 생성기가 처음 막힐 때 기록합니다. `false`: 아무것도 기록하지 않습니다                                                |
| `logBlockedRecipes`    | 불리언 | `true` | `true`: 차단된 것을 모드별 개수로 기록합니다. `false`: 아무것도 기록하지 않습니다                                                      |
| `logBlockReplacements` | 불리언 | `true` | `true`이면 각 대체가 처음 이루어질 때 기록하고, 월드가 따라잡을 때 총계를 기록합니다. `false`이면 이 항목은 아무것도 기록하지 않습니다 |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes`, `logBlockReplacements`는 각각 무언가가 처음 거부될 때 기록을 남기므로, 없는 것을 보고 짐작하는 대신 차단 규칙이 실제로 무엇을 걸러 냈는지 볼 수 있습니다. 규칙이 아무 일도 하지 않거나 지나치게 많은 일을 하는 것 같을 때 가장 먼저 켜 볼 설정입니다.

팩이 오류를 로그에 남기면 운영자에게 채팅으로 알립니다. 모드 설정에서는 경고도 알리도록 할 수 있습니다:

| 옵션              | 카테고리 | 기본값  | 설명                                                                                                                         |
| ----------------- | -------- | ------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`  | `false` | `true`이면 운영자에게도, 경고를 기록한 팩을 한 번 알립니다(접속할 때 또는 경고가 기록되는 즉시). `false`이면 오류만 알립니다 |

### 레시피

*그룹별 역할*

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

| 설정                  | 유형                               | 기본값      | 설명                                                                                                                                                                                                                                                                                                                                                            |
| --------------------- | ---------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | 불리언                             | `false`     | `true`: `recipeWhitelist`에 있는 모드의 것을 제외한 모든 제작 레시피를 제거합니다. 화이트리스트에는 기본적으로 `minecraft`만 들어 있으므로 바닐라 레시피는 남고 다른 모든 모드의 레시피는 사라집니다. 팩 자체의 레시피를 유지하려면 팩의 네임스페이스를 적으세요. CraftTweaker와 GroovyScript가 추가한 것은 항상 남습니다. `false`: 제작 레시피를 그대로 둡니다 |
| `recipeWhitelist`     | 모드 id의 목록                     | `minecraft` | 제작 레시피가 남는 모드                                                                                                                                                                                                                                                                                                                                         |
| `blockedRecipeMods`   | 모드 id의 목록                     | 없음        | 화이트리스트와 상관없이 제작 레시피를 완전히 제거하는 모드                                                                                                                                                                                                                                                                                                      |
| `blockFurnaceRecipes` | 불리언                             | `false`     | `true`이면 화로 레시피에도 같은 방식으로 적용하며, 모드는 만들어지는 아이템에서 읽습니다. `false`이면 화로 레시피를 제거하지 않습니다                                                                                                                                                                                                                           |
| `furnaceWhitelist`    | 모드 id의 목록                     | `minecraft` | 화로 레시피가 남는 모드                                                                                                                                                                                                                                                                                                                                         |
| `blockedFurnaceMods`  | 모드 id의 목록                     | 없음        | 화로 레시피를 완전히 제거하는 모드                                                                                                                                                                                                                                                                                                                              |
| `recipeMatch`         | `recipe`, `output`, `both` 중 하나 | `recipe`    | 제작 레시피를 막을 때 모드 id를 어디서 읽을지 정합니다. 레시피 자체의 이름, 만들어지는 아이템, 또는 둘 중 하나입니다. 마지막은 둘 중 하나라도 일치하면 막고, 둘 중 하나라도 화이트리스트에 있으면 제외합니다                                                                                                                                                    |

`blockRecipes`와 `blockFurnaceRecipes`는 각자의 화이트리스트에 있는 모드를 제외한 모든 것을 제거합니다. 두 화이트리스트에는 기본적으로 `minecraft`만 들어 있으므로 바닐라 레시피는 남고 다른 모든 모드의 레시피는 사라집니다. 팩 자체의 레시피를 유지하려면 팩의 네임스페이스를 적으세요. CraftTweaker와 GroovyScript가 추가한 것은 화이트리스트와 상관없이 항상 남습니다. 화이트리스트는 `recipeWhitelist`와 `furnaceWhitelist`이며, `blockedRecipeMods`와 `blockedFurnaceMods`는 반대로 화이트리스트와 상관없이 이름을 적은 모드의 레시피를 제거합니다. `recipeMatch`는 제작 레시피를 막을 때 모드 id를 어디서 읽을지 정합니다. 기본값인 `recipe`는 레시피 자체의 이름을, `output`은 만들어지는 아이템을 사용하며, `both`는 둘 중 하나라도 일치하면 막고 둘 중 하나라도 화이트리스트에 있으면 제외합니다.

#### 레시피 다시 불러오기

*각 그룹이 하는 일*

레시피는 보통 시작할 때 한 번 읽습니다. 모드 설정의 한 항목으로 `/rdplserver reload`가 레시피를 다시 실행하게 할 수 있습니다:

| 옵션      | 카테고리 | 기본값  | 설명                                                                                                                                                                                             |
| --------- | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `recipes` | `reload` | `false` | `true`이면 `/rdplserver reload`가 조합 레시피, 화로, 광석 사전의 변경도 다시 실행합니다. 다른 모드나 스크립트가 추가한 레시피는 건드리지 않습니다. `false`이면 이런 변경에는 재시작이 필요합니다 |

레시피 전체를 바꾸는 파일은 여전히 재시작이 필요하며, 로그에 그 이름이 남습니다. 플레이어는 레시피 책과 JEI에서 바뀐 레시피를 보려면 다시 접속해야 합니다.

그 밖에 재시작을 기다리는 것도 있습니다: `kind`가 있는 엔티티 종류, 그리고 `container`가 있는 블록이나 아이템 정의입니다. 추가, 변경, 삭제된 항목마다 로그에 이름이 남습니다. 제너레이터는 팩을 스캔한 직후 다시 실행되며, 모드를 가진 서버의 플레이어는 자신의 쪽을 스스로 새로 고칩니다. `vanillaClients`가 켜져 있으면 그렇지 않습니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](09-control-1.md) · [다음 →](10-other-mods.md)
