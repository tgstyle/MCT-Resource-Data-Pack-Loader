[목차](../../HOWTO.md#한국어) · [← 이전](06-the-world-1.md) · [다음 →](07-generating-the-world.md)

## 동굴 지역

*월드*

`<namespace>/caveregions/*.json`

파일의 경로가 곧 지역의 이름이며, 월드젠 항목이 `caveRegions`에서 이 이름을 지정합니다. 거기서 접두사 없이 쓴 이름은 그 항목 자체의 네임스페이스를 사용합니다.

지하에 이름 붙은 지역을 칠하는 것으로, 게임의 동굴 생물 군계에 해당하는 팩의 기능입니다. 지하는 너비가 `caveRegionCells`, 높이가 `caveRegionCellsY`블록인 둥근 셀로 나뉘며, 둘 다 `terrain` 키이고, 각 셀은 가중치에 따라 지역 하나를, 또는 아무것도 아님을 추첨합니다. 지역이 하는 모든 일은 시드에서 결정적으로 나오므로, 경계를 넘어 쓰지 않고도 청크끼리 서로 일치합니다.

### 지역 파일

*동굴 지역*

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 작성합니다.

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

| 키                  | 값                                  | 기본값                                                             | 설명                                                                                                                                                                                                                                                                                                                     |
| ------------------- | ----------------------------------- | ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `weight`            | 정수                                | `1`                                                                | 이 지역이 따내는 셀의 몫. `0`은 끕니다                                                                                                                                                                                                                                                                                   |
| `minHeight`         | 정수                                | 월드 바닥                                                          | 지역이 존재하는 구간의 아래쪽                                                                                                                                                                                                                                                                                            |
| `maxHeight`         | 정수                                | `48`                                                               | 그 구간의 위쪽. 중심이 구간 밖에 있는 셀은 이 지역을 절대 고르지 않습니다                                                                                                                                                                                                                                                |
| `waterLevel`        | 정수                                | 없음                                                               | 지역 안의 지하수면을 이 높이에 고정하며, 그곳의 대수층을 대신합니다. 해수면 아래에 머물고 깊은 용암에서 최소 두 블록 위에 있습니다                                                                                                                                                                                       |
| `skyStone`          | 블록                                | 없음                                                               | 지역 안 하늘 땅의 블록으로, 생물 군계와 월드의 `skyStone`보다 우선합니다                                                                                                                                                                                                                                                 |
| `skyIslands`        | -1.0에서 1.0                        | 생물 군계의 값                                                     | 지역 안의 하늘 땅이 얼마나 쉽게 섬으로 모이는지로, 생물 군계와 월드의 `skyIslands`보다 우선합니다                                                                                                                                                                                                                        |
| `skyThickness`      | 0.0에서 8.0                         | 생물 군계의 값                                                     | 지역 안의 하늘섬이 얼마나 단단한지로, 생물 군계와 월드의 `skyThickness`보다 우선합니다                                                                                                                                                                                                                                   |
| `dimensions`        | 차원 id의 목록                      | 전부                                                               | 지역이 나타나는 차원이며, 팩 자체의 차원도 포함됩니다. `biome`이 있는 지역은 생물 군계가 기후로 배치되는 곳, 곧 오버월드, 네더, 오버월드의 생물 군계를 물려받는 팩 차원에서만 그것을 보여 줍니다                                                                                                                         |
| `floorCover`        | 블록                                | 없음                                                               | 지역 안 동굴 바닥의 맨 위 블록을 대체합니다                                                                                                                                                                                                                                                                              |
| `floorChance`       | 0.0에서 1.0                         | `1.0`                                                              | 바닥의 얼마만큼이 덮이는지                                                                                                                                                                                                                                                                                               |
| `ceilingCover`      | 블록                                | 없음                                                               | 지역 안 동굴 천장 블록을 대체합니다                                                                                                                                                                                                                                                                                      |
| `ceilingChance`     | 0.0에서 1.0                         | `1.0`                                                              | 천장의 얼마만큼이 덮이는지                                                                                                                                                                                                                                                                                               |
| `coverReplace`      | 블록의 목록                         | 게임의 기본 돌, 광석, 조약돌, 사암, 테라코타, 엔드 돌, 흑요석 블록 | 덮개가 대체할 수 있는 것. 나열한 블록은 그 자신하고만 일치합니다. `minecraft:stone`은 안산암, 심층암, 응회암까지 덮지 않으므로, 바닥이 될 수 있는 모든 돌을 나열하세요                                                                                                                                                   |
| `spawns`            | 목록                                | 없음                                                               | 지역 안에서 스폰되는 몹으로, 생물 군계의 `spawns`가 받는 것과 같은 항목입니다. `entity`, `type`(monster, creature, ambient, water), `weight`(`8`), 무리 크기를 뜻하는 `min`(`1`)과 `max`(`4`). 하늘이 보이는 곳은 덮개와 마찬가지로 생물 군계에 맡깁니다                                                                 |
| `keepDefaultSpawns` | 불리언                              | `false`                                                            | `true`이면 지역의 목록과 함께 생물 군계 자체의 스폰 목록도 유지합니다. `false`이면 지역 안에서는 지역의 목록이 그것을 완전히 대체합니다                                                                                                                                                                                  |
| `structures`        | 목록                                | 없음                                                               | 지역 셀마다 한 번, 셀의 중심에서 동굴 바닥에 맞춰 배치되는 구조물로, 게임이 동굴 생물 군계에 랜드마크를 주는 방식과 같습니다. 항목은 `namespace:name` 템플릿이거나, 여럿 중에서 고르려면 `{ "structure": "...", "weight": 3 }`입니다                                                                                     |
| `structureChance`   | 0.0에서 1.0                         | `1.0`                                                              | 지역의 각 셀이 실제로 구조물을 받을 확률                                                                                                                                                                                                                                                                                 |
| `structureLoot`     | `namespace:path`                    | 없음                                                               | 배치된 구조물 안의 모든 상자가 처음 열릴 때 채워지는 전리품 테이블                                                                                                                                                                                                                                                       |
| `respawn`           | 오브젝트                            | 없음                                                               | 플레이어가 비운 뒤 배치된 구조물을 다시 나타나게 합니다. [구조물 리스폰](07-generating-the-world.md#구조물-리스폰)                                                                                                                                                                                                       |
| `biome`             | 생물 군계 이름                      | 없음                                                               | 지역이 자기 부피 안에서 보고하는 생물 군계로, 3D 생물 군계로 기록됩니다. 지역에 자체 잎, 풀, 물의 색, 음악, 주변 소리를 주고 바닐라 스폰 가중치가 이를 읽게 합니다. 지역이 차지한 셀만 기록되므로 위의 지표는 건드리지 않습니다. 생략하면 지역은 주변 생물 군계를 그대로 유지하며 덮개, 구조물, 스폰은 여전히 적용합니다 |
| `requires`          | 모드 id 또는 팩 네임스페이스의 목록 | 없음                                                               | 모두 있지 않으면 지역을 건너뜁니다                                                                                                                                                                                                                                                                                       |
| `ambientSound`      | 소리 이름                           | 없음                                                               | 지역 안에 서 있는 플레이어에게 이따금 재생되는 소리로, 게임의 생물 군계가 자체 동굴 소리를 더하는 방식과 같습니다. 서버가 그 플레이어에게만 보냅니다                                                                                                                                                                     |
| `soundChance`       | 0.0에서 1.0                         | `0.0111`                                                           | 매 틱 `ambientSound`가 재생될 확률                                                                                                                                                                                                                                                                                       |
| `particle`          | 파티클 이름                         | 없음                                                               | 지역 안의 플레이어 주위에 보이는 파티클로, `minecraft:dripping_water`, `minecraft:happy_villager`, `minecraft:underwater`처럼 자체 설정을 받지 않는 게임의 파티클 중 하나입니다. `dripWater` 같은 1.12.2 이름은 팩과 함께 변환됩니다. 지역 안의 공기에서만 보입니다                                                      |
| `particleChance`    | 0.0에서 1.0                         | `0.00625`                                                          | 최신 생물 군계의 파티클 밀도: 10틱 단위로 세어, 틱마다 16블록 이내의 약 667곳 중 이 비율이 파티클을 보여 줍니다. 개수는 10틱당 200곳으로 제한되므로 약 0.03을 넘는 값은 차이가 없습니다                                                                                                                                  |

### 셀

*동굴 지역*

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

| 설정                    | 유형       | 기본값 | 설명                                                                                                                                                             |
| ----------------------- | ---------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | 정수, 블록 | `128`  | 지역 셀의 너비                                                                                                                                                   |
| `caveRegionCellsY`      | 정수, 블록 | `64`   | 지역 셀의 높이                                                                                                                                                   |
| `caveRegionPlainWeight` | 정수       | `4`    | 각 셀의 추첨에서 지역이 없는 일반 지하의 가중치. 높일수록 지역이 없는 지하가 더 많이 남습니다. 가중치 1인 지역이 하나뿐이면 셀의 약 5분의 1이 그 지역을 받습니다 |

지하의 얼마만큼이 일반으로 남는지는 `caveRegionPlainWeight`라는 `terrain` 키이며 기본값은 `4`입니다. 가중치 1인 지역이 하나뿐이면 셀의 약 5분의 1이 그 지역을 받습니다. 덮개는 지붕 아래에서 적용되므로 지표 위에 닿는 지역도 지표에는 절대 나타나지 않습니다. 덮개는 어느 생성기가 깎았든 모든 동굴에서 작동합니다.

### 지역의 피처

*동굴 지역*

피처는 일반 [월드젠 항목](07-generating-the-world.md#월드젠-항목)의 키 두 개로 연결됩니다. `caveRegions`는 항목이 생성될 수 있는 지역을 나열하며 배치 위치에서 검사하므로, 버섯, 수정 등 무엇이든 해당 지역 안에서만 나타납니다. `snap`은 각 시도를 먼저 가장 가까운 동굴 표면으로 수직 이동시킵니다. 서 있는 것에는 `floor`, 매달린 것에는 `ceiling`을 씁니다. 점적석 같은 지역에는 새로운 모양이 필요하지 않습니다.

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

`minecraft:air`를 `replace`에 두는 것이 중요합니다. 배치된 모양이 덮어쓰는 대상은 기본값이 돌인 `replace`와 대조해 확인되므로, 열린 동굴 공간에 짓는 것은 공기를 목록에 넣어야 합니다. 같은 항목에 `"snap": "floor"`를 쓰고 `hanging`을 빼면 그에 맞는 석순이 자랍니다. 지역 필터는 배치되는 모든 모양에서 작동하며, `belt`와 `field`는 자체 규칙으로 배치하므로 이를 무시합니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](06-the-world-1.md) · [다음 →](07-generating-the-world.md)
