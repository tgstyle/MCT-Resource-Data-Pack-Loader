[목차](../../HOWTO.md#한국어) · [← 이전](02-how-packs-work.md) · [다음 →](03-blocks-and-items-2.md)

# 블록과 아이템

## 블록

*블록과 아이템*

`<namespace>/blocks/*.json`

파일의 경로가 블록의 레지스트리 이름이므로, `mypack/blocks/ruby_ore.json`은 `mypack:ruby_ore`를 등록합니다. `variants` 안의 키는 그 블록 하나의 메타데이터 값에 이름을 붙이며, 별개의 블록이 아닙니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 것만 씁니다. 특정 유형용으로 표시된 키는 그 유형만 읽습니다.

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

### 유형

*블록*

| 유형         | 얻는 것                                                                                                                                                                                                              |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | 평범한 블록. `type`이 없을 때 사용됩니다                                                                                                                                                                             |
| `ore`        | 자기 자신이 아닌 것을 드롭하며, 행운과 섬세한 손길을 따릅니다                                                                                                                                                        |
| `falling`    | 모래나 자갈처럼 떨어집니다                                                                                                                                                                                           |
| `slab`       | 아래쪽, 위쪽, 이중 형태가 있으며, 들고 있는 반 블록을 겹쳐 놓으면 합쳐집니다                                                                                                                                         |
| `stairs`     | 모서리와 경사를 알아서 처리합니다                                                                                                                                                                                    |
| `fence`      | 이웃한 블록과, 다른 모드의 울타리와도 연결됩니다                                                                                                                                                                     |
| `pane`       | 유리판처럼 연결됩니다                                                                                                                                                                                                |
| `wall`       | 조약돌 담장처럼 연결되며 기둥 모양이 있습니다                                                                                                                                                                        |
| `door`       | 두 블록 높이이고, 손으로 열리며 레드스톤에 반응합니다. 변형 하나를 사용하는데, 나머지 메타데이터가 경첩, 방향, 열림 여부를 담기 때문입니다                                                                           |
| `trapdoor`   | 블록의 위쪽이나 아래쪽에 달린 경첩 덮개로, 손이나 레드스톤으로 열립니다. 변형 하나이며, 메타데이터가 방향, 위아래 절반, 열림 여부를 담습니다                                                                         |
| `fence_gate` | 울타리 줄의 문으로, 손이나 레드스톤으로 열리고 담장과 만나는 곳에서는 낮아집니다. 변형 하나                                                                                                                          |
| `banner`     | 기둥이나 벽에 달린 현수막으로, 서 있을 때 회전 방향이 열여섯 가지이고 직접 만든 디자인을 담습니다. 벽에 걸린 것을 위해 `<name>_wall`이라는 두 번째 블록을 등록합니다                                                 |
| `ladder`     | 오를 수 있으며 벽에 붙여 설치합니다                                                                                                                                                                                  |
| `torch`      | 벽과 바닥에 설치할 수 있으며 파티클이 있습니다                                                                                                                                                                       |
| `portway`    | 사용한 플레이어의 지점 목록에 자신을 추가하고, 그중 어디로든 차원을 넘어 이동하는 메뉴를 엽니다. 블록 엔티티는 이름만 보관합니다                                                                                     |
| `bell`       | 1.14 이후 마을에 있는 것과 같은 종입니다. 옆면에 사용하거나, 레드스톤으로, 또는 발사체가 맞으면 울리고, 틀 안에서 흔들리며, 근처의 습격자가 빛나게 합니다. 변형 하나이며, 메타데이터가 방향과 매달린 방식을 담습니다 |
| `log`        | 설치한 면을 향해 회전하며, 광석 사전에 `logWood`로 등록되어 나무 베기와 Blast Plaster가 이를 줄기로 취급합니다                                                                                                       |
| `pillar`     | `log`처럼 설치한 면을 향해 회전하지만 광석 사전에는 등록되지 않으므로, 나무 베기와 Blast Plaster의 대상이 되지 않습니다                                                                                              |
| `carpet`     | 바닐라 카펫처럼 높이가 블록의 16분의 1인 얇은 블록입니다. 공기 위에는 설치할 수 없고, 아래 블록이 사라지면 부서지며 아이템을 떨어뜨립니다                                                                            |
| `leaves`     | 자연 소멸하고, 가위로 깎이고, 색조가 입혀지며, 묘목을 드롭하고, 광석 사전에 `treeLeaves`로 등록됩니다                                                                                                                |
| `sapling`    | 나무로, 또는 직접 만든 구조물 중 하나로 자랍니다                                                                                                                                                                     |
| `crop`       | 단계를 거쳐 자라며 씨앗과 수확물 아이템을 드롭합니다. `tall`을 쓰면 여러 블록 높이가 됩니다                                                                                                                          |
| `flower`     | 흙 위에 서는 한 블록짜리 식물. `tall`을 쓰면 여러 블록 높이가 되며 통째로 설치됩니다                                                                                                                                 |
| `cane`       | 사탕수수나 선인장처럼 기둥 모양으로 위로 자랍니다                                                                                                                                                                    |
| `vine`       | 블록의 옆면을 타고 오르며 매달립니다                                                                                                                                                                                 |
| `portal`     | 걸어 들어오는 모든 것을 다른 차원으로 보냅니다                                                                                                                                                                       |
| `container`  | 플레이어가 열 수 있는 인벤토리를 담으며, 크기는 자유이고, 처음 열 때 전리품 테이블로 스스로 채울 수 있습니다. 일반 블록이나 상자 중 팩이 요청하는 쪽으로 그려집니다                                                  |

### 파일 키

*블록*

| 키                           | 필수                                       | 값                                                | 기본값                                                                                      | 설명                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | ------------------------------------------ | ------------------------------------------------- | ------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | 예, 단 `compressable`에 `of`가 있으면 아님 | 변형 이름별 변형 객체                             |                                                                                             | 메타데이터 값마다 항목 하나. 키는 블록 상태, 모델 경로, 언어 키에서 그 값의 이름이 됩니다. 레지스트리 이름은 파일 자체의 경로에서 나옵니다                                                                                                                                                                                                                                                                        |
| `type`                       | 아니요                                     | 위 유형 중 하나                                   | `basic`                                                                                     | 블록이 취하는 모양                                                                                                                                                                                                                                                                                                                                                                                                |
| `material`                   | 아니요                                     | [블록 재질](11-reference.md#값-목록) 중 하나      | `rock`; `banner`: `wood`                                                                    | 채굴 동작, 피스톤, 불, 액체                                                                                                                                                                                                                                                                                                                                                                                       |
| `soundType`                  | 아니요                                     | [소리 유형](11-reference.md#값-목록) 중 하나      | `stone`. `log`는 `wood`, `leaves`와 `crop`은 `plant`, `stairs`와 `wall`은 `modelBlock`의 것 | 발소리, 파괴음, 설치음                                                                                                                                                                                                                                                                                                                                                                                            |
| `mapColor`                   | 아니요                                     | [지도 색상](11-reference.md#값-목록) 중 하나      | 재질에 따름                                                                                 | 지도에서 보이는 모습                                                                                                                                                                                                                                                                                                                                                                                              |
| `harvestTool`                | 아니요                                     | `pickaxe`, `axe`, `shovel`                        | `pickaxe`                                                                                   | 이를 수확하는 도구                                                                                                                                                                                                                                                                                                                                                                                                |
| `harvestToolLevel`           | 아니요                                     | 정수, 0 이상                                      | `0`                                                                                         | 0 나무, 1 돌, 2 철, 3 다이아몬드, 그 이상은 더 높은 재질 도구의 `harvestLevel`을 따릅니다                                                                                                                                                                                                                                                                                                                         |
| `silkHarvest`                | 아니요                                     | 불리언                                            | `true`                                                                                      | `true`: 섬세한 손길이 블록 자체를 돌려줍니다. `false`: 돌려주지 않습니다                                                                                                                                                                                                                                                                                                                                          |
| `opensWith`                  | 아니요                                     | 아이템 id                                         | 없음                                                                                        | 블록을 잠금 상자로 만듭니다. 부수면 블록 자체를 드롭하고, 지정된 아이템으로 우클릭하면 하나를 소비하고, 블록의 파괴음을 재생하고, 변형의 `drops` 목록을 지급하고, 블록을 제거합니다. 다른 클릭은 언어 파일의 액션바 줄 `tile.<pack>:<block>.<variant>.locked`를 표시합니다                                                                                                                                        |
| `openSound`                  | 아니요                                     | 소리 이름                                         | 부술 때의 소리                                                                              | 잠금 상자가 열릴 때 파괴음 대신 재생하는 소리                                                                                                                                                                                                                                                                                                                                                                     |
| `expDrop`                    | 아니요                                     | `min`과 `max`가 있는 객체                         | 없음                                                                                        | 섬세한 손길 없이 부쉈을 때 드롭하는 경험치                                                                                                                                                                                                                                                                                                                                                                        |
| `creativeTab`                | 아니요                                     | 탭 이름                                           | 없음                                                                                        | 나타나는 탭                                                                                                                                                                                                                                                                                                                                                                                                       |
| `renderLayer`                | 아니요                                     | `solid`, `cutout`, `cutout_mipped`, `translucent` | 유형에 맞게                                                                                 | 그려지는 방식. 기본값은 `pane`과 `leaves`는 `cutout_mipped`, `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor`, `bell`은 `cutout`, `portal`은 `translucent`, 그 밖에는 `solid`입니다(`opaque`가 false이면 `cutout`). 직접 넣은 모델에도 적용되며, 지정한 값이 우선합니다                                                                                                                 |
| `opaque`                     | 아니요                                     | 불리언                                            | `true`                                                                                      | `true`: 시야와 빛을 완전히 가립니다. `false`: 시야와 빛이 그곳을 통과하며, `sapling`, `flower`, `crop`, `cane`, `vine`의 기본값은 `false`입니다                                                                                                                                                                                                                                                                   |
| `fullCube`                   | 아니요                                     | 불리언                                            | `opaque`와 같음                                                                             | `true`: 자기 공간을 가득 채웁니다. `false`: 채우지 않습니다                                                                                                                                                                                                                                                                                                                                                       |
| `lightOpacity`               | 아니요                                     | 0~255                                             | 불투명하면 `255`, 아니면 `0`                                                                | 빛을 흡수하는 정도                                                                                                                                                                                                                                                                                                                                                                                                |
| `slipperiness`               | 아니요                                     | 소수                                              | `0.6`                                                                                       | 얼음은 `0.98`입니다                                                                                                                                                                                                                                                                                                                                                                                               |
| `flammability`               | 아니요                                     | 정수                                              | `0`                                                                                         | 불이 얼마나 쉽게 태우는지                                                                                                                                                                                                                                                                                                                                                                                         |
| `fireSpread`                 | 아니요                                     | 정수                                              | `0`                                                                                         | 불이 여기서 얼마나 쉽게 번지는지                                                                                                                                                                                                                                                                                                                                                                                  |
| `enchantPower`               | 아니요                                     | 0~15                                              | `0`                                                                                         | 이 블록이 마법 부여대 둘레 고리에 놓일 때 마법 부여대의 힘에 더해지는 값입니다. 책장과 같은 방식입니다. 책장은 `1`이며, 마법 부여대는 모두 합해 최대 15의 힘까지만 읽습니다.                                                                                                                                                                                                                                      |
| `explosionResistanceDivisor` | 아니요                                     | 소수                                              | `1.0`                                                                                       | 폭발에 대한 각 변형의 `resistance`를 나눕니다                                                                                                                                                                                                                                                                                                                                                                     |
| `modelBlock`                 | 아니요                                     | 블록 이름                                         | `minecraft:stone`                                                                           | 자기 모델이 없을 때 빌려 오는 블록의 모델                                                                                                                                                                                                                                                                                                                                                                         |
| `modelMeta`                  | 아니요                                     | 정수                                              | `0`                                                                                         | 그 모델의 어느 변형인지                                                                                                                                                                                                                                                                                                                                                                                           |
| `itemModel`                  | 아니요                                     | `state`, `item`                                   | `state`                                                                                     | `state`는 블록 상태를 따르고, `item`은 자체 파일을 찾습니다                                                                                                                                                                                                                                                                                                                                                       |
| `tint`                       | 아니요                                     | `biome`, `none` 또는 16진수 색상                  | 없음                                                                                        | 표시되려면 모델에 `tintindex`가 필요합니다                                                                                                                                                                                                                                                                                                                                                                        |
| `plantTypes`                 | 아니요                                     | [식물 유형](11-reference.md#값-목록) 목록         | 없음                                                                                        | 위에 심을 수 있는 것                                                                                                                                                                                                                                                                                                                                                                                              |
| `behavesAs`                  | 아니요                                     | `till`, `path`, `bush`, `animals`의 목록          | 없음                                                                                        | 가져올 바닐라 동작                                                                                                                                                                                                                                                                                                                                                                                                |
| `blocksSpawns`               | 아니요                                     | `radius`, `mobs`, `entities`를 가진 객체          | 없음                                                                                        | 이 블록에서 `radius` 안의 자연 몹 스폰을 막습니다. [스폰과 날씨 차단](#스폰과-날씨-차단) 참고                                                                                                                                                                                                                                                                                                                     |
| `blocksWeather`              | 아니요                                     | `radius`를 가진 객체                              | 없음                                                                                        | 이 블록에서 `radius` 안에 있는 기둥의 비와 눈을 막습니다. [스폰과 날씨 차단](#스폰과-날씨-차단) 참고                                                                                                                                                                                                                                                                                                              |
| `bounds`                     | 아니요                                     | 0~1 사이 숫자 여섯 개의 목록                      | 전체 블록                                                                                   | 겨냥할 때 보이는 외곽선이며, `collision`이 따로 정하지 않으면 충돌 상자도 됩니다. `[x1, y1, z1, x2, y2, z2]` 형식입니다                                                                                                                                                                                                                                                                                           |
| `collision`                  | 아니요                                     | `false` 또는 0~1 사이 숫자 여섯 개의 목록         | 블록 자체                                                                                   | 엔티티가 부딪히고 서는 상자이며 `[x1, y1, z1, x2, y2, z2]` 형식으로 적습니다. `false`이면 엔티티가 통과합니다. 올바르지 않은 상자나 값은 기록하고 무시합니다                                                                                                                                                                                                                                                      |
| `speedFactor`                | 아니요                                     | 0 이상의 숫자                                     | `1`                                                                                         | 엔티티가 블록 위에 있는 매 틱마다 속도에 이 값을 곱합니다. `1`보다 작으면 느려지고, 크면 빨라집니다                                                                                                                                                                                                                                                                                                               |
| `jumpFactor`                 | 아니요                                     | 0 이상의 숫자                                     | `1`                                                                                         | 블록에서 점프하는 몹이나 플레이어의 점프 힘에 곱합니다. `0`이면 점프할 수 없습니다. 슬라임과 탑승 중인 말은 영향을 받지 않습니다                                                                                                                                                                                                                                                                                  |
| `requires`                   | 아니요                                     | 모드 id 또는 팩 네임스페이스 목록                 | 없음                                                                                        | 모두 있지 않으면 파일을 건너뜁니다                                                                                                                                                                                                                                                                                                                                                                                |
| `particle`                   | 횃불 전용                                  | `none`, `flame`, `colored`                        | `flame`                                                                                     | 횃불 위에 뜨는 파티클입니다. 모든 블록의 파티클은 `particles`를 참고합니다                                                                                                                                                                                                                                                                                                                                        |
| `particleColor`              | 횃불 전용                                  | 16진수 색상                                       | `FFFFFF`                                                                                    | `particle`이 `colored`일 때 사용됩니다                                                                                                                                                                                                                                                                                                                                                                            |
| `smoke`                      | 횃불 전용                                  | 불리언                                            | `true`                                                                                      | `true`: 연기가 납니다. `false`: 나지 않습니다                                                                                                                                                                                                                                                                                                                                                                     |
| `contactDamage`              | 아니요                                     | 객체                                              | 없음                                                                                        | 블록 위에 서 있는 대상에게 피해를 줍니다. [접촉 피해와 파티클](#접촉-피해와-파티클)을 참고합니다                                                                                                                                                                                                                                                                                                                  |
| `particles`                  | 아니요                                     | 객체 목록                                         | 없음                                                                                        | 블록이 스스로 내는 파티클이며, 모든 종류에 해당합니다. [접촉 피해와 파티클](#접촉-피해와-파티클)을 참고합니다                                                                                                                                                                                                                                                                                                     |
| `randomTick`                 | 아니요                                     | 객체                                              | 없음                                                                                        | 블록이 자신의 무작위 틱에서 다른 블록으로 바뀝니다. `becomes`는 바뀔 블록 상태(필수), `chance`는 무작위 틱마다의 확률(`0`~`1`, 기본값 `1`), `sound`는 바뀔 때 블록에서 나는 소리(기본값 없음)입니다. 월드의 `randomTickSpeed`가 0보다 커야 합니다. 일반 블록과 이를 바탕으로 한 유형에 적용되며, 식물, 유체 및 자체 틱이 있는 다른 유형에는 적용되지 않습니다. `spreadsOnto`가 있는 블록은 이전처럼 계속 퍼집니다 |
| `detector`                   | 아니요                                     | 이름, 예: `gate_sensor`                           | 없음                                                                                        | 블록이 레드스톤 변화를 알리게 합니다. 레드스톤 전력이 닿거나 떠날 때 켜지고 꺼지는 `powered` 블록 상태를 얻고, `detector_change` 이벤트를 발생시킵니다. `basic`, `ore`, `container` 블록에만 동작하며, 변형은 최대 8개(메타 0~7)입니다. 그렇지 않으면 RDPL이 오류를 기록하고 `detector`를 무시하며 변형은 그대로 둡니다                                                                                           |
| `detectorOnPlace`            | 아니요                                     | 불리언                                            | `false`                                                                                     | `detector`가 있을 때만 적용됩니다. `true`: 블록을 놓을 때도 전력 여부와 관계없이 `detector_change`를 발생시킵니다. `false`: 나중에 전력이 바뀔 때만 발생시킵니다                                                                                                                                                                                                                                                  |
| `leafSapling`                | 나뭇잎 전용                                | 블록 이름                                         | 없음                                                                                        | 떨어뜨리는 묘목                                                                                                                                                                                                                                                                                                                                                                                                   |
| `leafSaplingChance`          | 나뭇잎 전용                                | 정수                                              | `5`                                                                                         | 부러진 잎이 묘목을 떨어뜨릴 확률(퍼센트, 0에서 100)입니다. 높을수록 더 자주 떨어뜨리며, 행운 레벨 하나마다 2가 더해집니다                                                                                                                                                                                                                                                                                         |
| `seed`                       | 작물 전용                                  | 아이템 이름                                       | `minecraft:wheat_seeds`                                                                     | 심는 아이템이며, 덜 자란 작물이 드롭하는 것                                                                                                                                                                                                                                                                                                                                                                       |
| `produce`                    | 작물 전용                                  | 아이템 이름                                       | `minecraft:wheat`                                                                           | 수확하면 얻는 것                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxAge`                     | 작물 전용                                  | 정수                                              | `7`                                                                                         | 성장 단계의 수                                                                                                                                                                                                                                                                                                                                                                                                    |
| `growth`                     | 식물 전용                                  | 객체                                              | 없음                                                                                        | [성장](#성장) 참고                                                                                                                                                                                                                                                                                                                                                                                                |
| `tall`                       | 작물, 꽃                                   | 객체                                              | 없음                                                                                        | 여러 블록 높이가 됩니다. [키 큰 식물](#키-큰-식물) 참고                                                                                                                                                                                                                                                                                                                                                           |
| `sapling`                    | 묘목 전용                                  | 객체                                              | 없음                                                                                        | [묘목](#묘목) 참고                                                                                                                                                                                                                                                                                                                                                                                                |
| `needsOxygen`                | 작물, 꽃, 묘목, 나뭇잎                     | 불리언                                            | `true`                                                                                      | `true`: GalaxySpace 사용 시 `crop`, `flower`, `sapling`, `leaves`가 산소가 없는 곳에서 시듭니다. `false`: 산소가 없어서 시들지 않습니다. [산소](#산소) 참고                                                                                                                                                                                                                                                       |
| `portal`                     | 포털 전용                                  | 객체                                              | 없음                                                                                        | [포털과 게이트](06-the-world-2.md#포털과-게이트) 참고                                                                                                                                                                                                                                                                                                                                                             |
| `container`                  | 컨테이너 전용                              | 객체                                              | 없음                                                                                        | [컨테이너](#컨테이너) 참고                                                                                                                                                                                                                                                                                                                                                                                        |
| `portway`                    | 포트웨이 전용                              | 객체                                              | 없음                                                                                        | [포트웨이](#포트웨이) 참고                                                                                                                                                                                                                                                                                                                                                                                        |
| `bell`                       | 종 전용                                    | 객체                                              | 없음                                                                                        | [종](#종) 참고                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tagged`                     | 아니요                                     | `true` 또는 `false`                               | `true`                                                                                      | `log` 전용입니다. `false`로 하면 `pillar`처럼 블록이 광석 사전의 `logWood`에 들어가지 않습니다                                                                                                                                                                                                                                                                                                                    |
| `weight`                     | 아니요                                     | 0 이상의 숫자                                     | 없음                                                                                        | 블록 아이템이 들고 다니는 무게. 무게 파일의 단위로 표시합니다. 모든 무게 파일 항목보다 우선합니다. [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게) 참고                                                                                                                                                                                                                                                  |

`detector`가 있는 블록은 레드스톤 변화를 스크립트에 알립니다. 이는 [`detector_change` 이벤트](09-control-1.md#스크립트-이벤트)로 전달됩니다. `powered` 상태는 월드와 함께 저장되므로 재시작해도 잃지 않습니다. 두 상태 모두 블록스테이트 파일이 이미 지정한 변형으로 그려지고 모델도 같으므로, 블록스테이트에 `powered` 변형이 필요하지 않습니다. `detectorOnPlace`가 `true`가 아니면, 전력이 있는 곳 옆에 놓인 감지기는 이벤트를 발생시키지 않고 powered 상태로 기록합니다. 이미 놓인 블록에 `detector`를 추가하면 전력이 없는 상태로 불러오며, 다음 이웃 업데이트 때 알립니다. 감지기에 전력이 들어와 있는 동안 팩에서 `detector`를 제거하면 그 블록은 이름 없는 임시 변형으로 불러오므로, 키를 제거하기 전에 감지기의 전력을 먼저 끄세요.

### 접촉 피해와 파티클

*블록*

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

모든 블록 종류가 두 키를 모두 받으며, 유체는 예외입니다(유체는 `creatures` 키를 사용합니다). `contactDamage`는 바닐라 마그마와 같이 블록 위에 서 있는 살아 있는 생물에게 피해를 줍니다. `every` 틱마다 각 생물이 `damageType`으로 `amount`만큼 피해를 입습니다. `sneakSafe`가 `true`가 아니면 웅크린 플레이어도 피해를 입으며, 이것이 마그마의 동작 방식입니다. 아이템과 기타 생명이 없는 엔티티는 피해를 입지 않습니다. `particles`는 항목마다 블록 근처의 모든 클라이언트에 초당 몇 차례씩 그려집니다. 주어진 `chance`에 따라, 블록 중심에서 `spread` 블록 이내의 임의의 지점, 윗면 위에 `type` 파티클을 `count`개 만듭니다. 변형의 자체 `contactDamage` 또는 `particles`는 파일의 값을 대체합니다. 압축 레이어는 둘 다 복사하지 않습니다.

| 키                              | 필수   | 값                  | 기본값      | 의미                                                                                                                     |
| ------------------------------- | ------ | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------ |
| `contactDamage.amount`          | 아니요 | 실수, 0~1000        | `1.0`       | 타격당 피해량입니다. `0`이면 피해가 없습니다                                                                             |
| `contactDamage.damageType`      | 아니요 | 텍스트              | `hot_floor` | 피해 원인: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic` 중 하나, 또는 직접 정한 이름 |
| `contactDamage.every`           | 아니요 | 정수(틱), 1 이상    | `20`        | 피해 사이의 틱 수입니다                                                                                                  |
| `contactDamage.skipsFireImmune` | 아니요 | `true` 또는 `false` | `true`      | `true`: 화염 면역 생물은 피해를 입지 않습니다                                                                            |
| `contactDamage.sneakSafe`       | 아니요 | `true` 또는 `false` | `false`     | `true`: 웅크린 플레이어는 피해를 입지 않습니다                                                                           |
| `particles[].type`              | 예     | 파티클 이름         |             | 파티클입니다. 하트 스타일의 `particle` 키가 받는 이름으로 지정하며, 인자가 필요한 파티클은 건너뜁니다                    |
| `particles[].chance`            | 아니요 | 실수, 0~1           | `0.2`       | 게임이 블록을 애니메이션할 때마다 파티클이 나올 확률입니다                                                               |
| `particles[].count`             | 아니요 | 정수, 1~16          | `1`         | 한 번에 나오는 파티클 수입니다                                                                                           |
| `particles[].spread`            | 아니요 | 실수, 0~4           | `0.5`       | 파티클이 중심에서 얼마나 떨어지고 윗면 위로 얼마나 올라와 나타나는지 정합니다                                            |

### 압축 레이어

*블록*

`compressable`은 블록 파일에서 가장 낮은 메타 값을 가진 변형 위에 레이어를 쌓습니다. 그 변형이 레이어 0이 되며, 파일마다 한 세트만 만들어집니다. 레이어 1~16은 `<name>_compressed`의 메타 0~15가 되고, 레이어 17~20은 `<name>_compressed_2`의 메타가 됩니다. 경도와 폭발 저항은 레이어마다 올라가고, 각 레이어는 자기 자신을 드롭하며, 도구와 소리는 기반 블록에서 가져옵니다.

각 레이어에는 광석 사전 이름 `compressed<Name><n>x`도 붙고, 한 단계 아래 레이어보다 어둡고 테두리가 커지는 텍스처를 씁니다. 불에 타는 기반 블록이라면 각 레이어의 연소 시간은 바로 아래 레이어의 10배입니다.

`container` 블록이나 `detector`가 있는 블록은 기반이 될 수 없습니다. 레이어는 둘 중 어느 것도 없는 일반 블록이기 때문입니다. RDPL은 오류를 기록하고 해당 블록에 대해 레이어를 만들지 않습니다.

자체 블록이 없는 파일은 대신 `item`으로 아이템 하나를 압축할 수 있습니다. 그러면 레이어 0은 RDPL이 만드는 블록이 되며, 아이템 아홉 개로 만들어지고 이 블록에서 다시 아홉 개가 나옵니다. `<name>_compressed`의 메타 0을 쓰므로 이 블록이 레이어 0~15를 담고, `<name>_compressed_2`가 나머지를 담습니다. 텍스처는 아이템 자체의 텍스처를 아이템 색 배경 위에 어둡게 깐 것입니다. Additional Compression과 마찬가지로 레이어 0의 경도는 6이고 연소 시간은 아이템 하나의 10배이며, 광석 사전 이름은 레이어 0에서 `compressed<Name>1x`부터 시작하므로 아이템 이름을 쓴 파일은 Additional Compression과 같은 이름을 얻습니다.

레이어를 직접 그리려면, RDPL이 그렸을 자리에 PNG를 넣으면 됩니다: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`. 여기서 `<namespace>`는 파일의 네임스페이스이고 `<n>`은 레이어 번호입니다. RDPL은 팩에 들어 있지 않은 레이어만 그리므로, 레이어 하나 또는 전부를 바꿀 수 있습니다. RDPL의 어둡게 하는 처리와 테두리는 그대로 두고 다른 그림에서 시작하고 싶다면, 대신 파일에 `texture`를 주세요. 그러면 모든 레이어가 그것으로 만들어집니다.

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

| 키        | 필수                            | 값                                | 기본값             | 설명                                                                                                                                                                                                                                                                                                                               |
| --------- | ------------------------------- | --------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | 예, `item`이 있으면 생략 가능   | 1~20                              |                    | 레이어 0 위에 만들 레이어 수입니다. `item`을 쓰면 생략했을 때 X 블록만 만들어집니다. 나중에 줄여도 설치된 블록은 유지되며, 그 메타는 남은 가장 높은 레이어까지 줄어듭니다                                                                                                                                                          |
| `of`      | `variants`와 `item`이 없을 때만 | `id` 또는 `id:meta`(메타 0~15)    | 없음               | `variants`가 없는 파일에서 압축할 블록입니다. 다른 모드의 블록, 바닐라 블록 또는 팩이 정의한 블록을 지정합니다                                                                                                                                                                                                                     |
| `item`    | `variants`와 `of`가 없을 때만   | `id` 또는 `id:meta`(메타 0~32766) | 없음               | `variants`가 없는 파일에서 압축할 아이템입니다. 다른 모드의 아이템이나 바닐라 아이템을 지정합니다. 레이어 0, 즉 X 블록은 이 아이템 아홉 개로 RDPL이 만드는 일반 블록이며, `of`에서 조약돌이 하는 것처럼 압축된 레이어의 바탕이 되고 `layers`에는 세지 않습니다                                                                     |
| `texture` | 아니요                          | 텍스처 경로                       | 기반 모델의 텍스처 | 레이어를 만드는 기반 텍스처입니다. RDPL이 기반 블록 또는 아이템 모델에서 읽는 텍스처 대신 사용합니다. 메타가 0이 아닌 `item`에 필요합니다                                                                                                                                                                                          |
| `recipes` | 아니요                          | 불리언                            | `true`             | `true`이면 레시피 `<name>_compress_<n>`과 `<name>_decompress_<n>`을 추가합니다. 레이어 n-1 아홉 개를 3x3으로 배치하면 레이어 n 하나가 되고, 그 반대도 됩니다. `item`의 경우 `_compress_0`과 `_decompress_0`은 아이템 아홉 개를 레이어 0으로 바꾸고, 그 반대도 합니다. `false`이면 둘 다 추가하지 않습니다                          |
| `weight`  | 아니요                          | `none` 또는 `scaled`              | `none`             | `scaled`는 각 레이어에 기반 무게에 압축 단계마다 9를 곱한 무게를 줍니다. 이는 그 레이어가 대표하는 아이템 9개의 무게이며, 다음 레이어는 그 값의 9배입니다. 기반 무게는 [무게 시스템](04-crafting-loot-and-trade.md#아이템-무게)이 기반 블록이나 아이템에 주는 값으로, 기본 무게도 포함합니다. `none`은 레이어를 기본 무게로 둡니다 |

### 변형 키

*블록*

| 키              | 필수   | 값                                   | 기본값           | 설명                                                                                                               |
| --------------- | ------ | ------------------------------------ | ---------------- | ------------------------------------------------------------------------------------------------------------------ |
| `meta`          | 예     | 0~15                                 |                  | 이 변형이 차지하는 메타데이터 값                                                                                   |
| `hardness`      | 아니요 | 소수                                 | `1.0`            | 부수는 데 걸리는 시간. 흑요석은 `50`, `-1`은 파괴 불가                                                             |
| `resistance`    | 아니요 | 소수                                 | `5.0`            | 폭발 저항                                                                                                          |
| `light`         | 아니요 | 0~15                                 | `0`              | 방출하는 빛                                                                                                        |
| `harvestLevel`  | 아니요 | 정수, 0 이상                         | `0`              | 이 변형의 도구 등급을 재정의합니다. 3을 넘으면 재질의 `harvestLevel`이 그만큼 높은 도구만 이 블록을 캘 수 있습니다 |
| `rarity`        | 아니요 | `common`, `uncommon`, `rare`, `epic` | `common`         | 툴팁에 표시되는 이름 색상                                                                                          |
| `maxSize`       | 아니요 | 1~64                                 | `64`             | 스택 크기                                                                                                          |
| `oreDict`       | 아니요 | 광석 사전 이름 목록                  | 없음             | 이 변형이 등록되는 광석 사전 이름                                                                                  |
| `drops`         | 아니요 | 드롭 목록                            | 자기 자신을 드롭 | 부수었을 때 얻는 것                                                                                                |
| `contactDamage` | 아니요 | 객체                                 | 파일의 것        | 이 변형에서 파일의 `contactDamage`를 대신합니다. `{ "amount": 0 }`으로 끌 수 있습니다.                             |
| `particles`     | 아니요 | 객체 목록                            | 파일의 값        | 이 변형에서 파일의 `particles`를 대체합니다. `[]`이면 파티클을 끕니다                                              |
| `container`     | 아니요 | `rows`와 `columns`가 있는 객체       | 파일의 값        | 컨테이너 블록에서 이 변형만의 크기. [컨테이너](#컨테이너)를 참고하세요                                             |

**메타데이터는 영구적입니다.** 변형이 차지하는 번호는 그 변형을 포함하는 모든 저장된 월드에 기록됩니다. 나중에 변형의 번호를 다시 매기거나 순서를 바꾸면 이미 설치된 블록이 다른 것으로 바뀝니다. 새 변형은 끝에 추가하고, 한 번 쓴 번호는 다시 쓰지 마세요.

`basic` 블록은 변형을 16개, `slab`은 8개, `log`와 `leaves`는 4개까지 가질 수 있습니다. 축과 부패 플래그가 각각 비트를 필요로 하기 때문입니다. 단일 상태 유형은 변형을 1개만 가집니다.

### 드롭

*블록*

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

| 키            | 필수       | 값                    | 기본값                                | 설명                                                                                                                                                                                                                                             |
| ------------- | ---------- | --------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`       | 둘 중 하나 | 블록 또는 아이템 이름 |                                       | 드롭되는 것                                                                                                                                                                                                                                      |
| `entity`      | 둘 중 하나 | 엔티티 이름           |                                       | 블록이 부서질 때 아이템 대신 내보내는 엔티티                                                                                                                                                                                                     |
| `meta`        | 아니요     | 정수                  | `0`                                   | 그것의 어느 변형인지                                                                                                                                                                                                                             |
| `amount`      | 아니요     | 정수 또는 범위        | `1`                                   | 개수                                                                                                                                                                                                                                             |
| `chance`      | 아니요     | 0~100                 | `100`, `guaranteed`가 `false`이면 `0` | 드롭이 아예 일어날 확률                                                                                                                                                                                                                          |
| `weight`      | 아니요     | 정수                  | `0`                                   | 0보다 크면 이 항목은 정확히 하나만 드롭하는 풀에 들어갑니다. 아래를 참고하세요                                                                                                                                                                   |
| `bonusChance` | 아니요     | 정수 목록             | 없음                                  | 행운 레벨마다 하나씩, 행운이 없는 경우부터 시작하는 퍼센트 확률 목록입니다. 각각은 드롭이 같은 양만큼 한 번 더 나올 확률이며 `chance`와 같은 주사위로 굴리므로, 추가되는 것은 최대 한 번분입니다. 마지막 항목은 더 높은 행운 레벨에도 적용됩니다 |
| `guaranteed`  | 아니요     | 불리언                | `true`                                | `chance`의 예전 줄임 표기. `true`이면 `100`, `false`이면 `0`                                                                                                                                                                                     |

`weight`가 없는 항목은 각각 독립적으로 결정되므로, 항목이 셋인 블록은 셋 모두를 드롭할 수도, 아무것도 드롭하지 않을 수도 있습니다. 항목에 `weight`를 주면 더 이상 독립적이지 않게 되어 하나의 풀을 이루며, 블록이 부서질 때마다 풀에서 정확히 하나가 가중치 비율에 따라 선택됩니다. 위 예에서 다이아몬드와 에메랄드는 1 대 4의 비율로 한 풀을 공유하므로 둘 중 하나는 항상 나오고, 5번 중 4번은 에메랄드입니다. 루비와 석탄은 따로 결정되며 좀벌레는 또 별개입니다. 아이템과 엔티티는 풀이 따로 있으므로, 가중치가 붙은 아이템과 가중치가 붙은 엔티티는 서로 경쟁하지 않습니다.

`entity`를 지정한 항목은 블록이 있던 자리에 엔티티를 무작위 방향으로 내보내며, 몹은 해당 지역 난이도에 맞는 일반 스폰 처리를 받으므로 원래 가졌을 장비와 효과를 갖고 나타납니다. `amount`는 개수를, `chance`는 확률을 정하고, `weight`는 엔티티 풀에 넣습니다. 블록이 어떤 방식으로 부서지든 부서지는 순간에 일어나므로, 폭발이나 피스톤도 곡괭이와 똑같이 엔티티를 내보냅니다. `meta`, `bonusChance`, 행운은 엔티티에는 의미가 없으므로 무시됩니다.

`block`과 `entity`를 모두 지정한 드롭은 엔티티를 사용하며, 이 사실을 로그에 남깁니다.

### 성장

*블록*

`crop`, `flower`, `cane`, `vine`용입니다.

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

| 키                | 필수   | 값                                  | 기본값  | 설명                                                                                                                                                                                                                                                                          |
| ----------------- | ------ | ----------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | 아니요 | 정수                                | `16`    | 다 자라기까지의 성장 단계 수                                                                                                                                                                                                                                                  |
| `spread`          | 아니요 | 정수                                | `0`     | `vine` 전용입니다. `0` 또는 `1`이면 옆으로 퍼지지 않습니다. 그보다 크면, 같은 `vine`(자기 자신 포함)이 옆으로 2블록, 위아래로 1블록 이내에 이 수보다 적게 있을 때만 옆으로 한 블록 퍼집니다. 그래서 수가 클수록 더 빽빽하게 자랍니다. 바로 다음 블록보다 멀리는 닿지 않습니다 |
| `maxHeight`       | 아니요 | 정수                                | `3`     | 사탕수수 전용. 줄기가 자라는 높이                                                                                                                                                                                                                                             |
| `drop`            | 아니요 | 아이템 이름                         | 없음    | 부수었을 때 드롭하는 것                                                                                                                                                                                                                                                       |
| `dropCount`       | 아니요 | 정수                                | `1`     | 개수                                                                                                                                                                                                                                                                          |
| `chance`          | 아니요 | 정수, 1 이상                        | `1`     | 작물 전용입니다. 무작위 틱이 바닐라의 자체 성장 판정으로 넘어가는 것은 이 횟수 중 한 번뿐이므로, 그 판정을 대체하지 않고 곱합니다. `4`이면 키가 없을 때보다 약 4분의 1 속도로 자랍니다. 1 미만의 값은 1로 취급합니다. 뼛가루는 이 값을 무시합니다                             |
| `produceCount`    | 아니요 | 정수, 또는 `{ "min": 0, "max": 2 }` | `1`     | 작물 전용입니다. 완전히 자란 작물이 수확할 때마다 작물 아이템을 몇 개 떨어뜨릴지 정합니다. 매번 굴려서 정합니다. `min`이 0이면 아무것도 떨어뜨리지 않을 수 있습니다. 씨앗은 그대로입니다. `tall`과 `produceFrom: all`을 함께 쓰면 익은 부분마다 이 값을 따로 굴립니다.        |
| `needsSky`        | 아니요 | 불리언                              | `false` | `true`이면 하늘이 보이는 곳에서만 자랍니다. `false`이면 하늘이 필요하지 않습니다                                                                                                                                                                                              |
| `needsWater`      | 아니요 | 불리언                              | `false` | `true`이면 물 가까이에서만 자랍니다. `false`이면 물이 필요하지 않습니다                                                                                                                                                                                                       |
| `waterRange`      | 아니요 | 정수                                | `1`     | 그 물이 있을 수 있는 거리                                                                                                                                                                                                                                                     |
| `damage`          | 아니요 | 불리언                              | `false` | `true`이면 닿는 것에 피해를 줍니다. `false`이면 피해를 주지 않습니다                                                                                                                                                                                                          |
| `damageAmount`    | 아니요 | 소수, 반 칸 하트 단위               | `1.0`   | 피해량                                                                                                                                                                                                                                                                        |
| `breaksNeighbors` | 아니요 | 불리언                              | `false` | `true`이면 선인장처럼 옆에 설치한 블록을 부숩니다. `false`이면 부수지 않습니다                                                                                                                                                                                                |

### 키 큰 식물

*블록*

`tall` 객체를 쓰면 작물이나 꽃이 여러 블록 높이가 됩니다. 작물은 자라면서 부분들을 따라 위로 올라가고, 꽃은 바닐라의 두 칸짜리 식물처럼 통째로 설치됩니다.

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

| 키            | 필수   | 값                                                           | 기본값                                | 설명                                                                                                                                                                                                                                                                                                    |
| ------------- | ------ | ------------------------------------------------------------ | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | 아니요 | 객체                                                         | 없음                                  | 있으면 다 자란 식물이 `parts` 블록 높이가 됩니다. 없으면 한 블록입니다                                                                                                                                                                                                                                  |
| `parts`       | 아니요 | `2`~`4`의 정수                                               | `3`                                   | 블록 높이. 기본 블록 옆에 `<name>_part1`부터 `<name>_part<parts - 1>`까지 등록합니다. 범위를 벗어난 값은 범위 안으로 잘립니다                                                                                                                                                                           |
| `rise`        | 아니요 | `parts - 1`개의 정수 목록, 각각 `1`~`maxAge`이며 엄격히 증가 | 부분 `n`에 `ceil(maxAge * n / parts)` | 작물 전용. 부분 `n`이 나타나는 기본 블록의 age. 잘못된 목록은 로그에 오류를 남기고 기본값을 씁니다                                                                                                                                                                                                      |
| `produceFrom` | 아니요 | `base` 또는 `all`                                            | `base`                                | 작물 전용. `base`: 기본 블록만 수확물과 씨앗을 드롭하고, 부분은 아무것도 드롭하지 않습니다. `all`: 다 자란 부분도 각각 수확물을 하나 드롭합니다                                                                                                                                                         |
| `regrow`      | 아니요 | 불리언                                                       | `false`                               | 작물 전용. `false`: 어느 부분을 부수든 식물 전체가 부서집니다. `true`: 기본 블록 위의 부분 `n`을 부수면 부분 `n` 이상이 제거되고 기본 블록의 age가 `rise[n-1] - 1`로 되돌아가 다시 자랍니다. 잘라도 기본 블록은 부서지지 않으므로 `produceFrom: all`과 함께 쓰지 않으면 잘라도 수확물이 나오지 않습니다 |

`opaque: false`는 필수입니다. 이것이 없는 직접 만든 작물은 저절로 떨어져 나가고, 부분도 같은 블록 파일을 읽기 때문입니다. `seed`와 `produce`의 뜻은 그대로이며, 기본 블록이 서는 땅은 여전히 `growth.soil`과 씨앗 아이템의 `soil`이 정합니다. 부분에는 흙도 빛도 필요 없습니다.

**유형마다 `tall`에 반응하는 방식이 다릅니다.**

| 유형                      | `tall`을 쓰면                                                                                                                                                                                                                            |
| ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | 부분이 기본 블록의 age에 따라 `rise`에 적힌 age에서 올라옵니다                                                                                                                                                                           |
| `flower`                  | 모든 부분이 한꺼번에 설치되며, `rise`, `regrow`, `produceFrom`은 로그에 경고를 남기고 무시됩니다. 설치하려면 바닐라의 두 칸짜리 식물처럼 위쪽 블록이 비어 있어야 하며, 아니면 설치에 실패합니다. 기본 블록의 아이템은 한 번만 드롭합니다 |
| `cane`, `vine`, `sapling` | 지원하지 않음: `tall`은 경고를 남기고 무시됩니다. 사탕수수와 덩굴은 이미 `growth.maxHeight`까지 기둥으로 자라고, 묘목은 나무로 자라기 때문입니다                                                                                         |

**작물이 자라는 방식.** 틱을 받고 환경에서 빛, 흙, 성장을 가져오는 것은 기본 블록뿐이며, `tall`이 없을 때와 같습니다. 틱이나 뼛가루로 age가 바뀌면, 위 블록이 막혀 있는 첫 부분 바로 앞에서 멈추고 이후 틱에서 다시 시도합니다. 각 부분은 기본 블록이 `rise` age에 이르면 기본 블록의 age로 설정되거나 설치됩니다. 청크 경계나 명령으로 사라진 부분은 기본 블록의 다음 틱에 돌아옵니다. 월드 생성이나 명령으로 다 자란 age에 놓인 기본 블록도 같은 방식으로 부분을 얻습니다.

**부서지는 방식.** 부분은 기본 블록이나 그 아래 부분 위에만 설 수 있습니다. 부분 아래의 무엇이든 부서지면 이유와 관계없이 부분이 드롭하며, 각 부분은 자기 규칙에 따라 한 번만 드롭합니다. `regrow`가 `false`이면 플레이어가 부분을 부수면 기본 블록도 함께 부서지고, 다른 이유로 사라진 부분은 기본 블록이 다시 키웁니다. 크리에이티브에서 부수면 아무것도 드롭하지 않습니다. 어느 부분에 뼛가루를 써도 기본 블록에 적용됩니다.

**상자와 모양.** 어느 부분에도 충돌이 없습니다. 기본 블록은 첫 `rise` age까지는 바닐라 작물의 age별 상자를 그대로 쓰고 그 뒤에는 꽉 찬 블록이 되며, 부분은 사방을 2픽셀씩 안으로 줄인 꽉 찬 블록입니다. 부분에서 블록 선택을 하면 씨앗이, 꽃이면 기본 블록의 아이템이 나옵니다. 모든 부분에 자기 블록 상태와 모델이 있으니 [유형별 블록 상태](#유형별-블록-상태)를 참고하세요. 줄기는 기본 블록과 가운데 부분에, 이삭은 맨 위에 그립니다.

### 확산

*블록*

`basic` 블록과 `ore` 블록용입니다. 퍼질 대상 블록을 지정한 블록은 풀이 흙으로 퍼지듯 동작합니다.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| 키            | 필수   | 값             | 기본값 | 설명                                                      |
| ------------- | ------ | -------------- | ------ | --------------------------------------------------------- |
| `spreadsOnto` | 아니요 | 블록 이름 목록 | 없음   | 퍼질 대상 블록. 첫 번째 블록은 되돌아갈 블록이기도 합니다 |

이 블록은 무작위 틱을 받으며 바닐라 잔디를 따릅니다. 위쪽 빛 밝기가 9 이상이면 틱마다 네 번, 좌우 한 블록 범위와 아래 세 블록에서 위 한 블록까지의 무작위 위치를 시도합니다. 그 위치가 지정된 블록이고, 그 위쪽 빛 밝기가 4 이상이며, 그 위의 블록이 막는 빛이 2 이하이면 그 위치가 이 블록으로 바뀝니다. 위쪽 빛 밝기가 4 미만이고 위의 블록이 막는 빛이 2를 넘으면, 지정된 첫 번째 블록으로 되돌아갑니다. `minecraft:dirt`는 일반 흙만 가리키며, 메타데이터는 세 번째 부분에 넣으므로 `minecraft:dirt:1`은 거친 흙입니다.

### 묘목

*블록*

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 작성합니다.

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

`structure`는 생성된 나무를 템플릿 중 하나로 대체하며, 생성기로는 만들 수 없는 것을 만드는 방법이고 블록에 달리 작성할 것은 없습니다. 대신 `structures` 아래에 여러 개를 지정하면 묘목이 자랄 때마다 그중 하나를 고르므로, 숲이 같은 나무만 반복되지 않습니다.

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

| 키           | 필수   | 값               | 기본값             | 설명                                                                                                                                                                                  |
| ------------ | ------ | ---------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | 아니요 | 블록 이름 목록   | 없음               | 자랄 수 있는 땅                                                                                                                                                                       |
| `stages`     | 아니요 | 정수             | `2`                | 나무가 되기까지의 성장 단계 수                                                                                                                                                        |
| `chance`     | 아니요 | 정수             | `7`                | 무작위 틱마다 N분의 1                                                                                                                                                                 |
| `light`      | 아니요 | 0~15             | `9`                | 필요한 빛 밝기                                                                                                                                                                        |
| `log`        | 아니요 | 블록 이름        | `minecraft:log`    | 줄기 블록                                                                                                                                                                             |
| `leaves`     | 아니요 | 블록 이름        | `minecraft:leaves` | 잎 블록                                                                                                                                                                               |
| `height`     | 아니요 | 정수             | `4`                | 줄기 높이                                                                                                                                                                             |
| `structure`  | 아니요 | `namespace:name` | 없음               | 생성된 나무 대신 이 템플릿으로 자랍니다                                                                                                                                               |
| `structures` | 아니요 | 목록             | 없음               | 자랄 템플릿 여러 개 중 자랄 때마다 하나를 고릅니다. 각 항목은 `{ "structure": "namespace:name", "weight": 3 }` 형식이거나, 확률이 같은 이름 하나만 씁니다. `structure`를 재정의합니다 |

**나무 키우기.** 묘목에 `trees` 목록을 주면 나무를 한 덩어리로 떨어뜨리지 않습니다. 묘목 자체의 단계가 끝나면 나무를 시작해 몇 블록씩 자라게 하며, 여러분이 적은 최종 모양까지 키웁니다. 아래 키는 모두 선택 사항이고, `trees`가 없으면 그중 어떤 키도 읽히지 않으므로 묘목은 위에서 설명한 대로 동작합니다. `trees`가 있으면 `structure`와 `structures`는 무시되며, 불러올 때 경고 한 줄이 남습니다.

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

| 키               | 필수                   | 값                      | 기본값                                                     | 설명                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ---------------------- | ----------------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | 아니요                 | 나무 항목 목록          | 없음                                                       | 묘목이 자랄 수 있는 최종 모양들이며, 각각 선택 사항인 `weight`(정수, 1 이상, 기본값 1)를 가집니다. 나무가 시작할 때 하나를 고릅니다. 아래 나무 항목 참고                                                                                                                                                                 |
| `steps`          | 아니요                 | `0`, 또는 4~64          | `0`                                                        | 나무가 시작부터 완전한 크기가 되기까지 밟는 단계 수. `0`이면 고른 모양의 높이와 너비로 계산하며, 4~64 안에서 정합니다. 4~64 밖의 다른 값은 그 범위로 맞춰지고 경고 한 줄을 남깁니다. `stages`는 나무가 시작하기 전 묘목 자체의 단계이고, `steps`는 그 뒤 나무의 성장입니다                                               |
| `blocked`        | 아니요                 | `wait`, `reset`, `drop` | `wait`                                                     | 한 단계가 원목을 놓을 자리가 없을 때 벌어지는 일. `wait`는 다음 확률 틱에 다시 시도합니다. `reset`은 나무가 놓은 것을 모두 없애고 묘목을 0단계로 되돌립니다. `drop`은 모두 없애고 묘목을 아이템으로 떨어뜨립니다                                                                                                         |
| `growBy`         | 아니요                 | `chance`, `time`        | `chance`                                                   | `chance`는 성장 틱이 `chance`를 지나고 조건이 맞을 때마다 한 단계를 밟습니다. `time`은 조건이 맞는 동안 게임 시간의 `stepTicks` 틱마다 한 단계를 밟습니다                                                                                                                                                                |
| `stepTicks`      | `growBy`가 `time`일 때 | 정수, 1 이상            | 없음                                                       | 시간 방식에서 한 단계당 틱 수. 묘목 자체의 단계도 세므로, 심고 완전한 나무가 되기까지는 `stepTicks`에 단계 수를 곱한 값에 `steps`를 더한 만큼 걸립니다. `growBy`가 `time`인데 없으면 묘목은 확률로 자라고, 로드 시 오류 한 줄이 남습니다                                                                                 |
| `catchUp`        | 아니요                 | `world`, `pause`        | `world`                                                    | 청크가 언로드된 동안의 시간 방식. `world`는 그 시간을 청크가 다시 로드될 때 인정하며, 판정은 로드 시점의 조건으로 합니다. `pause`는 인정하지 않습니다                                                                                                                                                                    |
| `catchUpLimit`   | 아니요                 | 정수, 0 이상            | `0` (제한 없음)                                            | 청크 로드 한 번이 따라잡을 수 있는 최대 단계 수. 남은 시간은 버려집니다                                                                                                                                                                                                                                                  |
| `bonemeal`       | 아니요                 | `step`, `time`, `off`   | 묘목: 전과 같이 사용 한 번에 한 단계 / 자라는 나무: `step` | `step`은 사용 한 번에 한 단계를 줍니다. 묘목 단계든 성장 단계든, 확률 판정 없이 한 단계입니다. `time`은 시계에 `bonemealTicks`를 더하며, 확률 방식에서는 `step`처럼 작동합니다. `off`는 뼈가루가 아무 일도 하지 않고 소모되지도 않게 하며, 묘목과 나무 모두에 적용됩니다. 스니크 그로우의 뼈가루 방식은 이 키를 따릅니다 |
| `bonemealTicks`  | 아니요                 | 정수, 0 이상            | `0`                                                        | `bonemeal`이 `time`일 때 사용 한 번이 더하는 틱 수                                                                                                                                                                                                                                                                       |
| `bonemealChecks` | 아니요                 | 불리언                  | `false`                                                    | `true`이면 뼈가루 단계도 조건을 요구합니다. `false`이면 요구하지 않습니다. 자리는 언제나 확인합니다                                                                                                                                                                                                                      |
| `biomes`         | 아니요                 | 생물 군계 id 목록       | 모든 생물 군계                                             | 나무가 이 생물 군계들에서만 자랍니다                                                                                                                                                                                                                                                                                     |
| `needsSky`       | 아니요                 | 불리언                  | `false`                                                    | `true`이면 식물과 같이 자라는 끝이 하늘을 보고 있어야 합니다. `false`이면 하늘이 필요하지 않습니다                                                                                                                                                                                                                       |
| `needsWater`     | 아니요                 | 불리언                  | `false`                                                    | `true`이면 식물과 같이 물이 밑동 근처에 있어야 합니다. `false`이면 물이 필요하지 않습니다                                                                                                                                                                                                                                |
| `waterRange`     | 아니요                 | 정수                    | `1`                                                        | 밑동에서 물을 찾을 범위                                                                                                                                                                                                                                                                                                  |

`light`, `biomes`, `needsSky`, `needsWater`는 두 방식 모두에서 적용되는 조건입니다. `chance`는 `growBy`가 `chance`일 때만 읽히며, 묘목에서는 기존처럼 N분의 1의 뜻을 유지하고, 성장 단계마다 묘목 단계와 같은 N분의 1 확률을 통과합니다. 물과 생물 군계는 나무의 밑동에서 확인합니다. 빛과 하늘은 자라는 끝에서 읽으므로 나무 자신의 나뭇잎이 그늘을 드리우지 않습니다. 묘목 블록이 이미 가진 물 규칙은 묘목인 동안 그대로 적용됩니다.

시간 방식에서는 언로드된 나무가 놓친 시간을, 청크가 로드될 때 그 순간의 조건으로 판정해 받습니다. 언로드된 시간에 있었던 밤이나 건조한 기간은 따로 빼지 않습니다. `time` 방식으로 자라는 나무는 randomTickSpeed 0에서도 계속 자랍니다. 하지만 월드젠이나 구조물이 놓은 묘목은 무작위 틱에서만 시작하므로, randomTickSpeed 0이면 기다립니다.

`structure` 템플릿의 줄기는 중앙 기둥 위에 서 있어야 합니다. 중앙 기둥은 템플릿 너비와 깊이의 가운데이며, 소수점은 내림합니다. 나무는 그 기둥을 중심으로 돌고 뒤집히므로, 어떤 회전에서도 줄기가 묘목이 있던 자리에 남습니다. 기둥에서 한 블록 이내에 원목이 없는 템플릿은 통째로 한 번에 놓이며, 원목이 전혀 없는 템플릿도 그렇습니다.

뼈가루는 줄기의 원목이라면 어디에나 작용합니다. 밑동만이 아니라 2x2 줄기의 모든 열과 그 위의 모든 원목에도 작용합니다. `bonemeal` 키를 따르며, 나무는 한 단계 자랍니다.

시간 방식 묘목 네 개가 2x2로 모이면 나무 하나가 됩니다. 정사각형에서 가장 먼저 시간이 찬 묘목이 큰 나무를 키우고, 나머지 세 묘목은 그 나무에 쓰여 사라집니다.

템플릿이나 `trees` 목록을 고치거나 묘목을 제거하면, 그 묘목에서 자라던 나무는 더 이상 자라지 않습니다. 블록은 그 자리에 그대로 남고 로그에 이유가 기록됩니다. `/setblock` 같은 명령이 두 번의 확인 사이에 나무 자리에 같은 종류의 블록을 놓으면, 그 블록은 나무의 일부로 칩니다.

전체 모양이 4096블록을 넘거나, 시작점 주변으로 너비 48, 높이 64, 깊이 48블록인 상자 밖이면, 한 번에 통째로 자라고 로그 한 줄이 남습니다. 그 상자는 좌우로 각 24블록, 아래로 16블록, 위로 47블록까지 닿습니다.

각 나무 항목은 `structure`, `vanilla`, `own` 중 하나입니다:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| 필드               | 값                                             | 기본값                                                                                               | 설명                                                                                                                                                         |
| ------------------ | ---------------------------------------------- | ---------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`        | `namespace:name` 형식의 템플릿                 | 없음                                                                                                 | 최종 모양은 위의 `structure`처럼 묘목을 중심으로 놓인 템플릿이며, 그다음 중앙 기둥을 기준으로 뒤집히고 돌아갑니다. 줄기는 그 기둥 위에 서 있어야 합니다      |
| `turns`, `mirrors` | 목록. 임프린트의 `turns`, `mirrors`와 같습니다 | `none`만                                                                                             | 나무가 시작할 때 한 번 고릅니다. `structure` 항목만 이 키를 읽으며, 다른 곳에서는 경고 한 줄을 남깁니다                                                      |
| `vanilla`          | `minecraft:sapling:<meta>`                     | 없음                                                                                                 | 최종 모양은 이 자리에서 그 바닐라 묘목이 키울 나무이며, 바닐라의 확률과 2x2 규칙을 그대로 따릅니다. 다른 모드의 id는 오류이며 그 항목은 버려집니다           |
| `own`              | `true`                                         | 없음                                                                                                 | 최종 모양은 맞은 묘목이 스스로 키우는 나무입니다. 여러분의 블록은 자체 생성 나무를, 바닐라 묘목은 `vanilla`와 같이 자신의 나무를 씁니다                      |
| `inSteps`          | 불리언                                         | `structure`, `vanilla`는 `true`, `own`은 바닐라나 RDPL 묘목이면 `true`, 다른 모드의 묘목이면 `false` | `true`면 단계별로 자랍니다. `false`면 나무가 시작할 때 모양을 통째로 놓으므로, 모드 나무는 그 모드가 그린 대로 자라며 직접 `true`로 두기 전까지는 그렇습니다 |
| `weight`           | 정수, 1 이상                                   | `1`                                                                                                  | 뽑기에서의 비율                                                                                                                                              |

### 산소

*블록*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

GalaxySpace의 `enableOxygenForPlantsAndFoods`가 `true`이면, 산소가 없는 월드에서 `crop`, `flower`, `sapling`은 시든 덤불로 변하거나 사라지고 `leaves`는 말라 버립니다. 주변에 공기를 유지하는 밀폐된 방이나 산소 거품이 없는 곳에서 그렇고, 매우 뜨겁거나 추운 월드에서는 온도 조절이 없는 곳에서도 그렇습니다. `"needsOxygen": false`를 지정하면 그 블록은 영향을 받지 않아 오버월드에서처럼 그곳에서 살아갑니다.

## 컨테이너

*블록과 아이템*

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

들고 다니는 컨테이너 아이템은 변형의 고유 `container` 객체로 크기를 바꿀 수 있습니다:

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

팩은 `blacklist`로 컨테이너에 넣을 수 없는 아이템을 지정할 수 있고, `uses`로 들고 다니는 컨테이너를 여는 횟수를 정할 수 있습니다:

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

| 설정              | 유형               | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | ------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 정수               | `3`       | 슬롯 행 수, 1~9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `columns`         | 정수               | `9`       | 한 행의 슬롯 수, 1~12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `lootTable`       | 문자열             | 비어 있음 | 무언가가 내용물에 처음 접근할 때 블록에 굴려 채우는 전리품 테이블입니다. 플레이어가 여는 경우, 깔때기, 비교기, 부수는 경우가 해당하며, 던전 상자가 채워지는 것과 똑같습니다. 플레이어가 설치한 컨테이너에는 굴리지 않습니다. 비워 두면 빈 상태로 시작합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `chestModel`      | 불리언 또는 문자열 | `false`   | `true`: 뚜껑이 열리는 상자로 그립니다. `true`는 바닐라 상자 아트워크를 사용하고, `mypack:blocks/strongbox_chest` 같은 텍스처 이름은 설치된 블록과 아이템 모두에 직접 만든 상자 시트를 사용합니다. 블록 상태에는 모델 `resourcedatapackloader:pack_chest`를 지정하고 `texture` 아래에 같은 이름을 넣으면, 손에 든 아이템도 상자 모양이 됩니다. 상자 모델 블록은 바닐라 상자처럼 `opaque`도 기본값이 `false`이므로, 블록에서 빛이 차단되지 않고 상자가 어둡게 그려지지 않습니다. `false`: 직접 만든 모델의 일반 블록으로 그립니다.                                                                                                                                                                                                                                                                                              |
| `facing`          | 불리언             | `false`   | `true`이면 놓인 블록이 앞면(모델의 북쪽 면)을 플레이어 쪽으로 돌립니다. 1.12.2에서는 블록스테이트 파일에 `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`와 같은 변형을 적어야 합니다. 이후 버전에서는 생성된 블록스테이트가 모델을 돌리며, 직접 만든 블록스테이트 파일에도 `facing`을 적을 수 있습니다. 구조물도 이 방향을 돌립니다. 블록 전용이며, 아이템에 쓰거나 `chestModel` 또는 `shulkerModel`과 함께 쓰면 오류가 기록됩니다                                                                                                                                                                                                                                                                                                                                                      |
| `shulkerModel`    | 불리언 또는 텍스트 | `false`   | `true`: 뚜껑이 열리면서 들리고 돌아가는 셜커 상자로 그립니다. 바닐라 셜커 상자의 여닫는 소리와 보라색 바닐라 그림을 사용합니다. `minecraft:entity/shulker/shulker_red` 같은 텍스처 이름이나, 바닐라와 같은 배열로 만든 직접 만든 시트를 주면 그것을 대신 그리며, 놓인 블록과 아이템 모두에 적용됩니다. 바닐라 셜커 상자와 같이 블록을 놓은 면을 향하므로, 바닥에서는 서고, 천장에서는 거꾸로 매달리며, 벽에서는 옆으로 눕습니다. 명령어나 구조물 등 다른 방식으로 놓인 것은 서 있습니다. 손에 든 아이템도 상자 모양이 되도록 블록 상태에 `resourcedatapackloader:pack_shulker` 모델을 주고, `texture`에 같은 이름을 적습니다. `chestModel`과 같이 `opaque`의 기본값은 `false`입니다. 둘 다 설정하면 상자로 그려지고 `shulkerModel`은 무시되며, 이를 알리는 오류 줄이 표시됩니다. `false`: `chestModel`에 설정된 대로 그립니다 |
| `guiTexture`      | 문자열             | 비어 있음 | 화면에 쓸 직접 만든 배경 이미지입니다. 비어 있으면 행과 열에 필요한 크기로 바닐라 상자 화면에서 만든 그림을 사용합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `guiWidth`        | 정수               | 없음      | 그 이미지의 너비, `guiTexture`를 쓸 때 필수                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `guiHeight`       | 정수               | 없음      | 그 이미지의 높이, `guiTexture`를 쓸 때 필수                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `keepContents`    | 불리언             | `false`   | `true`이면 블록을 부수면 안에 든 것을 모두 담은 아이템 하나로 드롭되며, 셜커 상자처럼 그 아이템을 설치하면 내용물이 그대로 돌아옵니다. 어떤 도구로 부수든, 폭발로 부서지든 `drops` 목록 대신 블록 자체가 드롭되고, 모루에서 붙인 이름도 유지되며, 겹쳐지지 않습니다. 크리에이티브 모드 플레이어가 빈 블록을 부수면 아무것도 드롭되지 않습니다. 아이템 툴팁에 몇 칸이 차 있는지 표시됩니다. 팩의 다른 보관함이나 들고 다니는 보관함에는 넣을 수 없고, 깔때기로도 `keepContents` 블록에 넣을 수 없으므로 중첩되지 않습니다. 이미 안에 있던 보관함 아이템은 블록을 부술 때 밖으로 떨어집니다. 블록 전용입니다. `false`이면 지금처럼 내용물이 쏟아집니다                                                                                                                                                                          |
| `ender`           | 불리언             | `false`   | `true`: 플레이어 본인만의 보관함을 컨테이너 자체의 슬롯 대신 엽니다. 엔더 상자와 같습니다. `ender`를 설정한 컨테이너는 블록이든 아이템이든, 손에 들었든 Baubles 슬롯에 착용했든 모두 같은 보관함을 열며, `enderOwner`가 다른 보관함을 고르지 않는 한 각 플레이어가 넣은 것은 그 플레이어만의 것입니다. 보관함은 월드와 함께 저장되며 차원과 관계없이 플레이어마다 하나이고, 죽어도 유지됩니다. 최대 108칸을 담으며, 컨테이너는 그중 앞의 `rows` × `columns`칸만 보여 주므로, 더 작은 컨테이너는 나머지를 잃지 않고 보이지 않게 둡니다. 이 컨테이너에서는 `lootTable`과 `keepContents`가 무시되며, 그 사실을 알리는 오류 줄이 남습니다. `enderAutomation`이 `true`가 아니면 호퍼나 파이프로는 이 컨테이너에 아이템을 넣을 수 없습니다. `false`: 컨테이너가 자기 슬롯을 사용합니다                                              |
| `contentsLine`    | 불리언             | `false`   | 아이템 전용입니다. `true`이면 아이템에 `Holds 3 stacks` 같은 툴팁 줄을 더해 담고 있는 스택 수를 보여 줍니다. `keepContents`가 있는 블록이 이미 하는 방식과 같습니다. `false`이면 그런 줄을 보여 주지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enderChest`      | 불리언             | `false`   | `true`: `ender`가 있고 27칸 이하이며 `enderOwner`가 `player`이고 `enderAutomation`이 없는 컨테이너에서, 주인이 접속해 있는 동안 플레이어 자신의 저장소 대신 주인의 바닐라 엔더 상자를 엽니다. 다른 컨테이너에서는 로그에 남기고 무시합니다. `false`: 플레이어 자신의 저장소를 엽니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `enderAutomation` | 불리언             | `false`   | `true`: `ender`가 설정된 블록에만 해당합니다. 그러면 호퍼, 파이프, 비교기는 플레이어가 블록을 설치했을 때의 그 플레이어 보관함에서 작동하며, 그 플레이어가 접속 중인지는 상관없습니다. 앞의 `rows` × `columns`칸에 아이템을 넣고, 꺼내고, 얼마나 찼는지 읽습니다. 블록을 여는 사람은 여전히 자신의 보관함을 봅니다. 플레이어가 아닌 다른 것이 설치했거나, 이 설정을 `true`로 두기 전의 이전 버전에서 설치된 블록은 소유자가 없어서, 부수고 다시 설치하기 전까지 자동화에 대해 닫혀 있습니다. `ender` 없이 설정하면 오류 줄과 함께 무시됩니다. `false`: 호퍼, 파이프, 비교기가 보관함에 닿지 않습니다                                                                                                                                                                                                                          |
| `enderOwner`      | 텍스트             | `player`  | `ender` 컨테이너에서 열리는 보관함의 주인을 정합니다. `player`: 여는 사람 각자의 보관함. `team`: 여는 사람의 팀이 공유하는 보관함 하나. `placer`: 블록을 놓은 플레이어의 보관함을 모두가 함께 씁니다. 팀이 없거나, 들고 다니는 아이템처럼 놓은 사람이 없으면 여는 사람 자신의 보관함이 열립니다. `ender`가 없는 컨테이너에서는 로그에 남기고 무시합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tooltip`         | 불리언             | `false`   | `true`: 아이템에 컨테이너에 관한 회색 툴팁 줄이 붙습니다. 이 줄은 어느 플레이어의 엔더 보관함을 여는지, 무엇으로 놓이거나 무엇으로 씻기는지, 남은 사용 횟수와 Baubles 슬롯을 보여 주며, 각 줄은 해당하는 경우에만 나옵니다. `false`: 그런 줄이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bauble`          | 문자열             | 비어 있음 | 아이템 전용. 착용할 수 있는 Baubles 슬롯으로, `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` 중 하나입니다. 배낭은 보통 `body` 또는 `charm`을 사용합니다. Baubles가 설치되어 있지 않으면 아이템의 나머지 기능은 모두 그대로 작동하고 이 값만 무시됩니다. 각 이름은 Baubles 탭의 칸 하나에 해당하므로 `body`를 요청한 아이템은 그 칸에만 맞습니다. `ring`은 반지 칸 두 개이고 `trinket`은 모든 칸에 맞습니다. Baubles는 소프트 의존성입니다. 있으면 이 모드가 그 뒤에 로드되고, 없으면 없는 대로 실행되므로, Baubles를 전혀 모르는 서버에서도 슬롯을 지정한 팩이 안전합니다.                                                                                                                                                                                                                                     |
| `blacklist`       | 텍스트 목록        | 없음      | 넣을 수 없는 아이템입니다. 메타가 선택적으로 붙은 아이템 이름이나 `#`으로 시작하는 광석 사전 이름으로 씁니다. 클릭, 쉬프트 클릭, 호퍼는 이를 거부합니다. 내용물을 보관하는 컨테이너 아이템과 셜커 상자류는 이미 항상 거부됩니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `uses`            | 정수               | `0`       | 들고 다니는 컨테이너 아이템을 열 수 있는 횟수입니다. 열 때마다 1씩 사용하며, 한도에 도달하면 인벤토리에 남고 열리지 않습니다. 막대가 남은 횟수를 보여 줍니다. `0`은 무제한입니다. 블록은 이를 무시하며, 이를 알리는 오류 줄이 표시됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `wornOut`         | 문자열             | `keep`    | 휴대용 컨테이너의 `uses`가 다 떨어지면 어떻게 할지 정합니다. `keep`은 남아서 열리지 않게 하고, `break`는 마지막으로 열 때 소모되어 사라집니다. 보관함의 내용물은 결코 잃지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |

아이템에서 변형은 자체 `container` 객체를 가질 수 있습니다. 변형의 키는 아이템의 키를 대체하며, 변형이 빼둔 값은 아이템이 설정한 대로 남습니다. 크기, 모델, `ender` 등은 스택마다 변형에서 읽으므로 한 아이템을 여러 크기로 판매할 수 있습니다. `container`가 없는 변형은 아이템의 것을 사용합니다. 저장된 아이템은 스택 데이터에 슬롯 번호별로 들어 있으므로, 더 큰 변형으로 바뀐 스택도 내용물을 유지합니다.

설치한 컨테이너 블록은 변형에 따라 크기가 달라질 수 있습니다. 여기서 블록은 3×9, `big` 변형은 6×9, `wide` 변형은 3×12입니다:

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

| 키        | 유형 | 기본값    | 설명                                                                                |
| --------- | ---- | --------- | ----------------------------------------------------------------------------------- |
| `rows`    | int  | 블록의 값 | 설치했을 때 이 변형의 행 수, 1~9. 그 밖의 값은 오류 줄을 남기고 이 범위로 잘립니다  |
| `columns` | int  | 블록의 값 | 설치했을 때 이 변형의 열 수, 1~12. 그 밖의 값은 오류 줄을 남기고 이 범위로 잘립니다 |

블록 변형에서는 크기만 바꿀 수 있으며, 다른 키는 알 수 없는 키로 보고됩니다. `container`가 없는 변형은 블록의 크기를 유지하고, `container`가 없는 블록은 오류 줄을 남기고 이를 무시합니다. 크기는 컨테이너를 설치하거나, 열거나, 업그레이드하거나, 들고 다니던 아이템에서 내려놓을 때 읽습니다. 따라서 휴대 컨테이너의 `placesAs`는 블록의 변형 중 적어도 하나와 크기가 같아야 하며, 크기가 맞는 변형만 그 아이템으로 설치됩니다. 업그레이드하려는 컨테이너보다 작은 변형으로의 업그레이드는 거부됩니다.

**9행 12열이 상한입니다.** Iron Chest가 제공하는 가장 큰 크기이자 화면이 담을 수 있는 최대치입니다. 더 큰 값을 요청한 팩은 이 상한으로 잘리며, 그 사실을 알리는 오류 줄이 남습니다. 가장 큰 크기에 대한 주의 사항이 하나 있습니다. 9행 화면의 높이는 276픽셀인데 1080 디스플레이의 GUI 크기 `auto`는 270이므로 위아래가 각각 3픽셀씩 잘립니다. 크기 3으로 설정하면 전체가 보입니다. Iron Chest가 9행을 맞출 수 있는 것은 더 촘촘한 자체 아트워크를 함께 제공하기 때문이며, 같은 것을 원하는 팩은 `guiTexture`를 설정하고 직접 그릴 수 있습니다.

**화면은 제공되는 것이 아니라 그려집니다.** 9열 이하, 6행 이하의 컨테이너는 바닐라 상자 화면을 그대로 사용하므로 해당 크기의 상자와 똑같이 보입니다. 그보다 큰 컨테이너는 같은 이미지에서 그릴 때 조립됩니다. 위쪽 가장자리, 크기에 맞게 반복한 슬롯 행, 플레이어 인벤토리가 있는 아래쪽을 이어 붙이므로, 팩이 이미지를 따로 제공하지 않아도 바닐라 화면에 없는 크기를 요청할 수 있습니다. 팩이 자체 외형을 원하면 `guiTexture`가 이 모든 것을 재정의하며, 이때 `guiWidth`와 `guiHeight`로 크기를 알려야 합니다. 그렇지 않으면 그려진 화면이 사용되고 이를 알리는 오류 줄이 남습니다.

**블록의 동작.** 저장하고 다시 불러와도 내용물을 유지하고, 부수면 내용물을 떨어뜨리며, 채워진 정도를 비교기에 알려 주고, 상자처럼 모루에서 이름을 바꿀 수 있습니다. `chestModel`을 켜면 상자의 여닫는 소리와 뚜껑 애니메이션을 얻고, `shulkerModel`을 켜면 셜커 상자의 소리와 들어 올리는 뚜껑을 얻습니다. 둘 다 끄면 블록은 직접 정한 `modelBlock` 모델로 그려지므로, 나무 상자, 통, 수납장 모두 사용할 수 있습니다.

**엔더 컨테이너는 플레이어마다 보관함이 하나입니다.** 이미 무언가 들어 있는 컨테이너에 `ender`를 `true`로 설정해도 그 내용물은 제자리에 남습니다. 아이템은 내용물을 보이지 않게 두고, `ender`가 `false`이면 다시 나타나며, 블록은 부서질 때 내용물을 떨어뜨립니다. 보관함의 내용물은 아이템에 실려 다니지 않으므로, 엔더 배낭은 내용물을 잃지 않고 버리거나 잃어버리거나 거래할 수 있습니다. `enderAutomation`이 없으면 호퍼는 `ender`를 `true`로 설정하기 전에 블록이 가지고 있던 것을 여전히 꺼낼 수 있고, 비교기는 보관함이 아니라 그 잔여물을 읽습니다. `enderAutomation`이 `true`이면 블록은 설치한 플레이어를 기억하고, 호퍼나 파이프가 옮기는 모든 것은 그 플레이어의 보관함으로 들어가거나 나옵니다. 그것은 그 플레이어의 주머니와 다른 엔더 블록이 여는 것과 같은 보관함입니다.

**상자 색 입히기.** 상자 시트는 일반 텍스처이므로 픽셀 맵으로 픽셀 하나 그리지 않고 바닐라 상자의 색을 바꿀 수 있습니다. 이를 `extends`하고 `tint`를 지정한 다음, 그 맵의 이름을 `chestModel`과 모델의 `texture`에 넣으세요.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

설치된 블록과 손에 든 아이템은 그 이름 하나를 읽으므로 서로 일치합니다. 둘 중 하나에만 지정하면 다른 하나는 바닐라의 갈색으로 남습니다.

**셜커 상자 색칠하기.** 바닐라의 각 색상은 이미 시트로 있으며, `minecraft:entity/shulker/shulker_<색>` 형태이고 염료 이름 16개(`light_blue`, 밝은 회색은 `silver`)를 씁니다. 따라서 16가지 색은 16개의 컨테이너 파일이며, 각 파일이 `shulkerModel`과 모델의 `texture`에 자기 시트를 지정합니다. 바닐라에 없는 색은 `minecraft:textures/entity/shulker/shulker_white`를 `extends`하고 `tint`를 준 픽셀 맵으로 만들며, 상자를 재색칠하는 방식과 같습니다. 시트는 블록 전체에 속하며, 그 `variants` 중 하나에만 속하지 않습니다. 셜커 상자는 저장, 다시 불러오기, 컨테이너 업그레이드를 거쳐도 향하던 면을 유지하며, 부수고 다시 놓으면 바닐라와 같이 새로 놓은 방향으로 향합니다.

**컨테이너 아이템은 착용할 수 있습니다.** `bauble`을 지정하면 Baubles가 설치된 곳에서 그 슬롯에 들어가며, 벗지 않고도 키 하나로 열 수 있습니다. 기본 키는 `V`이며 조작 설정의 Resource Data Pack Loader 항목에서 바꿀 수 있습니다. `B`는 Baubles가 자체 탭에 할당한 키이므로 두 키는 겹치지 않습니다. 착용한 컨테이너가 이미 열려 있을 때 다시 누르면 착용 중인 다음 컨테이너로 넘어가고 끝에 이르면 처음으로 돌아오므로, 여러 개를 동시에 착용해도 모두 열 수 있습니다. 키는 Baubles가 있을 때만 나타나며, 아이템의 나머지 기능인 우클릭과 인벤토리는 Baubles 유무와 상관없이 작동합니다. Baubles에는 배낭 전용 슬롯이 없으며, 배낭은 보통 `body`와 `charm` 둘 중 하나를 사용합니다.

**들고 다니는 아이템의 추가 기능.** `container`가 있는 아이템은 씻을 수 있고, 블록으로 내려놓을 수 있으며, 이름을 바꿀 수 있고, 착용자에게 그려질 수도 있습니다. 모든 설정은 선택 사항이며, 이들이 없는 아이템은 이전과 같이 작동합니다. 네 가지 모두 아이템용이며, 블록에서는 무시되고 오류 줄이 표시됩니다.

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

| 설정        | 유형   | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------- | ------ | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | 텍스트 | 비어 있음 | 물이 든 가마솥을 이 아이템으로 우클릭하면, 여기에 적힌 아이템(`modid:item` 또는 `modid:item:meta`)으로 바뀌며, 저장된 내용물, 이름, 그 밖의 모든 저장 데이터를 유지합니다. 가마솥의 물은 가죽 갑옷을 씻을 때처럼 한 단계 줄어들며, 창의 모드에서도 마찬가지입니다. 두 아이템은 같은 `rows`, `columns`, `ender` 값을 가져야 하며, 그렇지 않으면 오류 줄이 표시되고 아무것도 씻기지 않습니다. 웅크리면 이 동작을 건너뜁니다. 비어 있으면 가마솥은 아무 일도 하지 않습니다                                                                                                                                                                                                                                                                                                                                                |
| `placesAs`  | 텍스트 | 비어 있음 | 이 아이템을 든 채 블록을 웅크리고 우클릭하면, 여기에 적힌 컨테이너 블록(`modid:block`)으로 내려놓아지며, 내용물과 이름이 그대로 옮겨지고 아이템은 소모됩니다. 스택의 메타가 같은 번호의 블록 변형을 고릅니다. 블록에는 `keepContents`(또는 `ender`이면 아이템도 `ender`이어야 함)와 같은 `rows`, `columns`가 필요하며, 그렇지 않으면 오류 줄이 표시되고 아이템은 놓이지 않습니다. 이 블록을 부수면 블록 자체의 아이템 대신 이 아이템이 내용물과 함께 다시 떨어집니다. 아이템의 마모(`uses`)는 놓인 블록에 남아 있다가 떨어진 아이템과 함께 돌아옵니다. 블록을 열 때마다 한 번씩 소모되고(크리에이티브에서는 소모되지 않음), 한도에 이르면 `wornOut`이 적용되며 `break`는 블록을 없애고 아이템 없이 안에 든 내용물만 떨어뜨립니다. 웅크리지 않으면 아이템은 이전과 같이 열립니다. 비어 있으면 아이템을 놓을 수 없습니다 |
| `rename`    | 불리언 | `false`   | `true`: 아이템 화면의 제목 표시줄에 작은 `Aa` 버튼이 생깁니다. 누르면 텍스트 화면이 열리고, 완료를 누르면 아이템 이름이 정해지며(모루와 같이 최대 35자), 새 이름이 제목에 표시된 채 화면이 다시 열립니다. 이름을 비우면 이름이 지워집니다. 손에 든 아이템, Baubles 슬롯에 착용한 아이템, `ender`에 든 아이템에서 동작합니다. 클라이언트에도 이 모드가 있어야 하며, 없는 클라이언트에는 버튼이 보이지 않습니다. `false`: 버튼이 없습니다                                                                                                                                                                                                                                                                                                                                                                                |
| `wornModel` | 불리언 | `false`   | `true`이고 `bauble`이 설정된 경우: 아이템이 Baubles 슬롯에 착용된 동안 착용자의 등에 아이템 자체 모델로 그려지며, 모든 플레이어에게 보이고 3인칭 시점의 본인도 포함됩니다. 착용된 것 중 처음 하나만 그려지며, 착용자가 투명 상태이면 아무것도 그리지 않습니다. 클라이언트에도 이 모드가 있어야 하며, 없는 클라이언트는 등에 아무것도 보지 못하고 나머지는 달라지지 않습니다. `false`: 아무것도 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                         |

**전리품 테이블은 블록을 설치할 때가 아니라 처음 사용할 때 채워집니다.** 구조물에서 유용한 이유가 바로 이것입니다. 처음 여는 사람이 굴림을 받고, 깔때기나 비교기가 먼저 접근해도 똑같이 굴립니다. 같은 테이블을 임프린트 모양이나 마을 구획의 `lootTable`로도 쓸 수 있으므로, 팩은 월드 생성으로 이 컨테이너를 배치하고 같은 방식으로 채울 수 있습니다.

**모든 아이템을 착용할 수 있습니다.** `bauble`은 컨테이너 키뿐 아니라 아이템 키이기도 하므로, 반지, 목걸이, 부적에는 컨테이너가 필요하지 않습니다. 아이템은 해당 Baubles 슬롯에 들어가며, 들어가 있는 동안 `wornEffects`와 `wornAttributes`가 착용자에게 적용됩니다. 갑옷 아이템에는 `bauble`이 전혀 필요 없습니다. 같은 두 키가 자신의 갑옷 슬롯에 착용된 동안 적용되며, Baubles가 설치되지 않아도 작동합니다.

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

`wornEffects`의 항목은 `potion`, `amplifier`, `ambient`, `showParticles`를 받으며, 여기서 `showParticles`는 `false`입니다. `duration`은 없습니다. 효과는 아이템을 착용하는 동안 계속 유지되며, 벗은 뒤 1~2초 후에 사라집니다. `wornAttributes`의 항목은 `attribute`, `amount`, `operation`을 받습니다. `operation`에서 `0`은 더하기, `1`은 기본값에 곱하기, `2`는 합계에 곱하기이며, 변경은 아이템을 벗을 때 함께 해제됩니다. `uuid`는 없습니다. 변경은 아이템 이름에 따라 명명되므로, 같은 아이템 두 개를 동시에 착용해도 변경을 하나 공유하며 중첩되지 않습니다. 효과는 1초에 한 번씩 읽히고, 속성은 Baubles 슬롯에서도 같이 읽힙니다. `armor` 아이템의 속성은 착용하는 순간 적용되고 벗는 순간 해제되며, 다른 갑옷 속성과 같이 툴팁에 표시됩니다. 둘 다 플레이어와 함께 저장되지 않습니다. 손에 든 갑옷 아이템이나 명령어로 잘못된 슬롯에 넣은 갑옷 아이템은 아무 일도 하지 않습니다. 갑옷을 입은 몹은 속성은 받지만 효과는 받지 않습니다. 체력 보너스를 벗으면 착용자의 체력이 새 최대치까지 내려갑니다. 최신 버전 팩이 추가할 수 있는 Curios 슬롯 종류는 여기에 대응하는 것이 없으며, Baubles 슬롯은 고정이므로 이 버전에서는 `curioslots` 폴더를 읽지 않습니다.

### 컨테이너 업그레이드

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

들고 다니는 컨테이너 아이템은 아이템 이름의 경로로 업그레이드됩니다:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| 설정           | 유형      | 기본값   | 설명                                                                                                                                                                                                 |
| -------------- | --------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | 객체 목록 | 없음     | 이 아이템이 일으킬 수 있는 변화로, 각각 `fromBlock`과 `toBlock`으로 이루어집니다. `fromBlock`이 일치하는 첫 항목이 쓰입니다                                                                          |
| `fromBlock`    | 문자열    | 없음     | 아이템이 작용하는 컨테이너 블록                                                                                                                                                                      |
| `toBlock`      | 문자열    | 없음     | 바뀌는 컨테이너 블록. 슬롯이 최소한 같은 수만큼은 있어야 합니다                                                                                                                                      |
| `fromItem`     | 텍스트    | 없음     | 경로가 작용하는 들고 다니는 컨테이너 아이템입니다. 메타가 선택적으로 붙은 아이템 이름(예: `mypack:backpack:0`)으로 씁니다. `fromBlock`과 `toBlock` 대신 `toItem`과 함께 사용합니다                   |
| `toItem`       | 문자열    | 없음     | 바뀌는 컨테이너 아이템으로, 같은 방식으로 적습니다. 슬롯이 최소한 같은 수만큼은 있어야 합니다.                                                                                                       |
| `consume`      | 불리언    | `true`   | `true`이면 업그레이드할 때마다 아이템을 하나 소모하고, `false`이면 소모하지 않습니다. 크리에이티브 모드의 플레이어는 소모하지 않습니다                                                               |
| `unopenedLoot` | 문자열    | `refuse` | 전리품이 아직 굴려지지 않은 컨테이너를 어떻게 할지 정합니다. `refuse`는 플레이어에게 먼저 열어 보라고 알립니다. `carry`는 대기 중인 전리품 테이블을 옮기므로, 더 큰 컨테이너를 처음 열 때 굴려집니다 |

`paths`의 각 항목은 다음 설정도 둘 수 있으며, 내용물을 어떻게 옮길지 정합니다.

| 경로 설정     | 유형        | 기본값      | 설명                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ----------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement` | 텍스트      | 비어 있음   | 플레이어가 이 경로를 사용하려면 획득해야 하는 발전 과제입니다. 없으면 행동 막대에 이를 알리고 아이템은 그대로 유지합니다                                                                                                                                                                                                                                                          |
| `gate`        | 게이트 이름 | 비어 있음   | 플레이어가 이 경로를 사용하려면 열려 있어야 하는 [게이트](06-the-world-2.md#게이트)입니다. 닫힌 게이트는 이 경로를 거부하며 아이템은 그대로 유지합니다                                                                                                                                                                                                                            |
| `contents`    | 문자열      | `container` | 경로가 무엇을 옮기는지 정합니다. `container`는 이 로더의 컨테이너 두 개 사이의 변경이고, `slots`는 인벤토리를 거쳐 아이템을 옮기므로 어떤 모드의 보관용 블록에도 쓸 수 있으며, `nbt`는 블록 엔티티의 저장 데이터를 그대로 두는 방식으로 저장 방식이 같은 두 블록에 맞습니다. `toBlock`의 슬롯 규칙은 `container`에 적용되고, `fewerSlots`가 `fit`이 아니면 `slots`에도 적용됩니다 |
| `linked`      | 문자열      | `refuse`    | `slots` 경로에서 큰 상자나 다른 블록과 보관함을 함께 쓰는 블록을 어떻게 할지 정합니다. `refuse`는 거부하고, `half`는 클릭한 블록만 업그레이드합니다. `nbt` 경로는 항상 거부합니다                                                                                                                                                                                                 |
| `fewerSlots`  | 문자열      | `refuse`    | `slots` 경로에서 이전 블록이 보여 주는 것보다 슬롯이 적은 대상을 허용할지 정합니다. `refuse`는 거부하고, `fit`은 있는 슬롯에 아이템을 채워 넣되 다 들어가지 않으면 그래도 거부합니다                                                                                                                                                                                              |
| `strict`      | 불리언      | `true`      | `true`이면 `slots` 경로에서 정확히 옮길 수 없는 것을 거부합니다. 유체(블록이 저장 데이터에만 담아 둔 연료 포함)와, 슬롯에 보이는 아이템이 저장된 아이템과 다른 블록이 해당합니다. `false`이면 슬롯에 보이는 것을 옮깁니다                                                                                                                                                         |
| `state`       | 문자열      | `carry`     | `slots` 또는 `nbt` 경로에서 새 블록의 상태를 정합니다. `carry`는 새 블록에 있는 범위에서 이전 블록의 방향, 축, 회전, 물에 잠긴 상태를 이어받고, `named`는 `toBlock`에 적힌 상태를 줍니다. 이름 뒤의 숫자가 메타데이터이며 `mypack:iron_chest:2`처럼 씁니다. 숫자가 붙은 `toBlock`은 언제나 적힌 그대로 쓰입니다                                                                   |

**옮겨지는 것.** 모든 아이템은 방향, 사용자 지정 이름, 잠금과 함께 같은 슬롯 번호에 그대로 남습니다. 열이 더 많은 대상은 슬롯을 왼쪽에서 오른쪽, 위에서 아래로 세기 때문에 같은 아이템이 다른 배열로 보입니다. 대상에 지정된 전리품 테이블은 이미 내용물이 있는 컨테이너에서는 무시됩니다.

**손에 드는 법.** 아이템을 주로 쓰는 손에 들고 컨테이너를 우클릭하세요. 보조 손의 아이템은 주로 쓰는 손이 빈 채로 웅크릴 때만 작동합니다.

**들고 다니는 컨테이너 업그레이드.** `fromItem`과 `toItem`은 배치된 블록이 아니라 들고 다니는 컨테이너 아이템에 대한 경로를 만듭니다. 아이템 이름과 선택적 메타로 씁니다(예: `mypack:backpack:1`). 업그레이드 아이템은 주손에, 컨테이너 아이템은 보조손에 들거나 Baubles 슬롯에 착용한 상태에서 우클릭합니다. 컨테이너 블록은 클릭을 자체적으로 가져가므로, 컨테이너 블록에서 떨어진 곳을 바라봅니다. 업그레이드가 쿨다운 중이면 보조손의 컨테이너가 대신 열립니다. 아이템은 그 자리에서 바뀌며 내용물, 이름, 마법 부여를 유지합니다. 대상의 슬롯이 더 적거나 컨테이너가 열려 있으면 거부합니다. 경로는 `fromBlock`과 `toBlock`, 또는 `fromItem`과 `toItem` 중 하나를 설정합니다.

크래프팅 격자로도 코드 없이 같은 업그레이드를 만들 수 있습니다. 이전 컨테이너와 키트로 된 모양 있는 레시피가 새 컨테이너를 주며, 그 레시피의 transfer는 이전 스택의 데이터를 내용물까지 포함해 결과물에 유지합니다:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**거부되는 경우.** 아이템은 그대로 남고 액션바에 이유가 표시됩니다. 맞지 않는 컨테이너, 더 작은 대상, 다른 사람이 열어 둠, 전리품이 아직 굴려지지 않음, 플레이어가 바꿀 수 없는 땅이 그 경우입니다. 바닐라 상자와 다른 모드의 저장소는 평소처럼 열립니다.

**다른 보관함.** `slots` 경로는 인벤토리를 거쳐 아이템을 꺼내 새 블록에 넣으므로, 이전 블록은 바닐라 상자나 통, 다른 모드의 보관함이어도 되고 새 블록도 마찬가지입니다. `nbt` 경로는 저장 데이터를 그대로 옮깁니다. 이는 저장 방식이 같은 두 블록 사이에서만 안전하므로, 업그레이드는 먼저 새 블록을 시험해 보고 받은 내용을 지키지 못하면 거부합니다. 경로에서 아무 효과가 없는 키는 로그에 남습니다. `container` 경로의 `linked`, `fewerSlots`, `strict`, `state`와 `nbt` 경로의 `linked`, `fewerSlots`입니다.

**플레이어에게 보이는 것.** 거부되면 액션바에 표시되고 아이템은 그대로 남습니다. "다른 사람이 해당 보관함을 열어 두었습니다", `linked: half`가 없는 큰 상자에는 "두 블록이 이 보관함을 함께 쓰고 있습니다", 그리고 "안에 옮길 수 없는 것이 있습니다"입니다. 마지막 것은 strict 경로가 유체를 만났을 때, 블록의 내용물을 전부 꺼내거나 되돌릴 수 없을 때, 대상이 원래 들어 있던 것을 담을 수 없을 때 나옵니다. 전리품이 아직 굴려지지 않은 컨테이너는 `unopenedLoot`가 `carry`가 아닌 한 모든 경로에서 거부됩니다. 대기 중인 테이블을 옮기려면 대상도 전리품 테이블을 지닐 수 있어야 하고, `slots` 경로에서는 블록에 아직 아이템이 없어야 합니다.

**로그에 남는 것.** 아이템을 불러올 때 결코 동작할 수 없는 경로가 로그에 남습니다. 컨테이너가 아닌 `fromBlock`이나 `toBlock`(`container` 경로일 때), 자기 자신으로의 변경, 슬롯이 더 적은 `toBlock`(이 로더의 컨테이너끼리일 때), 아무것도 담지 않는 블록, 블록 두 개로 이루어져 결코 동작하지 않는 블록, 그리고 알 수 없는 블록이며 이때는 그 항목을 건너뜁니다. `fromBlock`이나 `toBlock`이 없는 경로는 건너뜁니다.

## 종

*블록*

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

그리고 이 블록의 블록 상태 `assets/mypack/blockstates/village_bell.json`입니다.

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

| 설정            | 유형      | 기본값                       | 설명                                                                                                                                             |
| --------------- | --------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `swing`         | 불리언    | `true`                       | `true`이면 흔들리는 부분을 자체 모델 파일로 그리고 종이 울릴 때 흔듭니다. `false`이면 종 전체를 블록 상태의 모델로 그리며 움직이는 것은 없습니다 |
| `sound`         | 소리 이름 | `minecraft:block.note.bell`  | 종이 울릴 때 재생됩니다. 비워 두면 소리 없이 울립니다                                                                                            |
| `resonateSound` | 소리 이름 | `minecraft:block.note.chime` | 습격자가 가까이 있어 종이 공명할 때 재생됩니다. 비워 두면 소리 없이 공명합니다                                                                   |

**1.14 이후 게임의 종과 같은 방식으로 매달립니다.** 블록 위에 설치하면 바닥에 서고 보고 있는 방향에 맞춰 돌아가며, 블록 아래에 설치하면 천장에 매달리고, 벽에 설치하면 그 벽에 매달리며, 반대쪽도 단단한 블록이면 두 벽 사이에 매달립니다. 종을 지탱하던 것이 사라지면 떨어지고, 두 벽 사이의 종은 한쪽이 사라지면 한쪽 벽 종이 됩니다. 네 경우 모두 히트 박스가 바닐라를 따르므로 `bounds`는 읽지 않습니다.

**종을 울리는 것.** 종 아래쪽 보 밑의 몸체 옆면을 사용하는 경우입니다. 바닥 종은 보가 가로지르는 두 면, 벽 종은 벽 옆의 두 면, 천장 종은 어느 면이든 해당합니다. 위쪽, 아래쪽, 몸체 위의 어느 곳도 반응하지 않습니다. 레드스톤 신호는 켜지는 순간 한 번 울리고, 화살, 눈덩이 등 모든 발사체는 손이 닿을 수 있는 옆면에 맞았을 때 종을 울립니다. 몸체는 맞은 면의 반대쪽으로 2.5초 동안 흔들리고, 레드스톤으로 울릴 때는 종이 향한 방향을 따라 흔들립니다.

**종이 울리면 일어나는 일.** 32블록 이내의 주민이 소리를 듣고 15초 동안 자신의 마을이 아는 가장 가까운 문으로 들어가 실내로 피합니다. 32블록 이내에 습격자가 있으면 종은 울린 지 0.25초 뒤에 공명하고, 그 2초 뒤에는 48블록 이내의 모든 습격자가 3초 동안 빛나며, 습격자가 서 있는 쪽의 종 옆에 색깔 있는 파티클이 나타납니다. 습격자는 [습격](08-game-modes.md#습격)이 보낸 모든 대상과 게임의 일리저, 마녀를 가리킵니다. 이 유형의 종은 모든 습격에서 마을 종으로 취급되어, 습격의 `bell`에 지정하지 않아도 각 웨이브가 도착할 때 울립니다.

**모델.** 종에는 `blocks` 속성이 없으므로 블록 상태의 키는 `facing`과 `attachment`입니다. `swing`이 `true`이면 이 모델들은 프레임만 그리고, 흔들리는 부분은 `body`라는 이름의 항목 하나가 더 맡습니다. 이것은 가만히 있을 때의 모습으로 블록 공간에서 모델링하며, 바닐라처럼 안쪽으로 반 블록, 위로 4분의 3 블록 되는 지점을 중심으로 기웁니다. `inventory` 항목은 프레임과 몸체를 합친 아이템입니다. `swing`이 `false`이면 `body` 항목은 없고, 네 가지 프레임 모델이 종 전체도 그립니다.

**흔들림은 클라이언트가 그립니다.** 종 울림은 블록 이벤트로 플레이어에게 전달되므로, 전용 서버는 이 모드를 가진 모든 사람에게 종을 흔들어 보이며 모드가 없는 플레이어는 종소리만 듣습니다. 소리, 공명, 발광은 모두 서버에서 일어납니다.

## 포트웨이

*블록*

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
    "names": ["북문", "오래된 물레방앗간", "고사리 골짜기"],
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

| 설정               | 유형                 | 기본값                            | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------ | -------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | 소리 이름            | `minecraft:block.beacon.activate` | 플레이어가 목록에 추가할 때 포트웨이 위치에서 재생됩니다. 비워 두면 아무것도 재생되지 않습니다                                                                                                                                                                                                                                                                                                                                                                           |
| `travelSound`      | 소리 이름            | `minecraft:block.portal.travel`   | 플레이어가 이동할 때 양쪽 끝에서 재생됩니다. 비워 두면 아무것도 재생되지 않습니다                                                                                                                                                                                                                                                                                                                                                                                        |
| `names`            | 텍스트 목록          | 비어 있음                         | 설치된 포트웨이의 이름입니다. 각각 위치에 따라 목록에서 이름을 하나 가져오며, 다른 방법으로 이름이 붙지 않았다면 늘 같은 이름입니다. 하나만 넣으면 모두 같은 이름이 됩니다                                                                                                                                                                                                                                                                                               |
| `allow`            | 차원 ID 목록         | 비어 있음                         | 이 포트웨이가 작동하고 그 차원의 포트웨이를 목록에 보여 주는 차원을 이것으로만 한정합니다. 비어 있으면 모든 차원을 허용합니다                                                                                                                                                                                                                                                                                                                                            |
| `deny`             | 차원 ID 목록         | 비어 있음                         | 이 포트웨이가 작동하지 않고 그 차원의 포트웨이도 목록에 보여 주지 않는 차원입니다. `allow`보다 우선합니다                                                                                                                                                                                                                                                                                                                                                                |
| `crossDimension`   | 참 또는 거짓         | `true`                            | `true`이면 모든 차원의 포트웨이를 메뉴에 나열합니다. `false`이면 메뉴에 같은 차원의 포트웨이만 나열됩니다                                                                                                                                                                                                                                                                                                                                                                |
| `gate`             | 게이트 이름          | 비어 있음                         | 플레이어가 이 포트웨이를 활성화하고 메뉴를 열고 이곳으로 이동하려면 열어 두어야 하는 [게이트](06-the-world-2.md#게이트)입니다. 열지 않았으면 지점이 잠긴 것으로 표시됩니다. 네트워크의 모든 포트웨이에 같은 게이트를 주면 네트워크 전체를 잠글 수 있습니다. 비어 있으면 요구하지 않습니다                                                                                                                                                                                |
| `network`          | 문자열               | 비어 있음                         | 이 포트웨이가 속한 그룹입니다. 포트웨이는 자기 네트워크의 포트웨이만 목록에 보여 주고 그곳으로만 이동할 수 있으며, 나머지는 메뉴에서 빠집니다. 비어 있으면 공용 기본 네트워크입니다                                                                                                                                                                                                                                                                                      |
| `global`           | 참, 거짓 또는 텍스트 | `false`                           | `true`이면 모든 플레이어가 활성화하지 않아도 메뉴에서 이 포트웨이를 봅니다. `"toggle"`이면 포트웨이가 자기 `scope`를 유지하고, 설치한 플레이어나 운영자가 메뉴에서 글로벌로 바꾸거나 되돌릴 수 있습니다(「범위 바꾸기」 참고). 아니면 플레이어는 자신이 활성화한 것만 봅니다                                                                                                                                                                                             |
| `scope`            | 텍스트               | `player`                          | 정차지를 공유하는 범위입니다. `player`는 플레이어마다 목록을 두고, `team`은 구성원이 활성화한 것을 팀 전체가 공유하며(팀은 팩의 `<namespace>/teams` 폴더에 있는 진영으로, `players`에 올라 있거나, 진영이 `joinable`을 false로 두지 않았다면 `/rdpl team join <name>`으로, `/rdpl team join`만 입력해 `balance`가 켜진 가장 작은 진영에, 또는 `picks` 추첨으로 참가합니다. [팀](08-game-modes.md#참가자) 참고), `global`은 위와 같습니다. 팀이 없으면 개인 목록을 씁니다 |
| `tall`             | 참 또는 거짓         | `false`                           | `true`이면 문처럼 높이가 2칸이 됩니다. `false`이면 높이가 1칸입니다. [높이와 방향](#높이와-방향) 참고                                                                                                                                                                                                                                                                                                                                                                    |
| `facing`           | 참 또는 거짓         | `false`                           | `true`이면 설치한 플레이어를 향하고, 이동해 온 플레이어는 그쪽에 도착합니다. `false`이면 방향을 바꾸지 않으며, 도착 방향은 면과 상관없습니다. [높이와 방향](#높이와-방향) 참고                                                                                                                                                                                                                                                                                           |
| `activateParticle` | 파티클 이름          | 비어 있음                         | 플레이어가 지점 목록에 추가할 때 포트웨이에 보여 주는 파티클입니다. 예: `minecraft:portal`. 비어 있으면 보여 주지 않습니다                                                                                                                                                                                                                                                                                                                                               |
| `travelParticle`   | 파티클 이름          | 비어 있음                         | 플레이어가 떠나는 곳과 도착하는 곳에 보여 주는 파티클입니다. 비어 있으면 보여 주지 않습니다                                                                                                                                                                                                                                                                                                                                                                              |
| `carry`            | 객체                 | 없음                              | 플레이어와 함께 데려가는 것입니다. [데려가기](#데려가기) 참고                                                                                                                                                                                                                                                                                                                                                                                                            |
| `cost`             | 객체                 | 무료                              | 이동 비용입니다. 아래 표를 참고하세요                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `menu`             | 객체                 | [메뉴](#메뉴) 참고                | 이동 메뉴의 처음 정렬 순서와 버튼 아이콘입니다. 아래 메뉴 표를 참고하세요                                                                                                                                                                                                                                                                                                                                                                                                |

### 비용

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

`cost` 객체에는 비용 종류마다 항목이 하나씩 있고, 모두 생략할 수 있습니다. 모두 생략하면 이동은 무료입니다.

| 항목       | 가져가는 것                                     | 플레이어가 부족할 때                   |
| ---------- | ----------------------------------------------- | -------------------------------------- |
| `xp`       | 경험치 레벨. `points`를 쓰면 경험치 포인트      | 이동을 거부합니다                      |
| `item`     | `id`로 지정한 아이템(기본 인벤토리에서)         | 이동을 거부합니다                      |
| `health`   | 반 칸 하트. 플레이어를 1 아래로 내리지 않습니다 | 남은 만큼만 가져가고 거부하지 않습니다 |
| `hunger`   | 허기 포인트                                     | 남은 만큼만 가져가고 거부하지 않습니다 |
| `cooldown` | 이동과 이동 사이의 초 단위 숫자. 플레이어별     | 시간이 지날 때까지 이동을 거부합니다   |

| 키          | 유형         | 기본값      | 설명                                                                                                                                                 |
| ----------- | ------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | 정수         | `0`         | 이동마다 붙는 고정 비용                                                                                                                              |
| `perBlocks` | 정수         | `0`         | 거리가 `perBlocks`블록에 이를 때마다(나머지도 한 번으로 셉니다) 1을 더합니다. `0`이면 더하지 않습니다. 차원 사이의 이동은 거리를 `0`으로 칩니다      |
| `dimension` | 정수         | `0`         | 이동이 차원을 넘나들 때 더해집니다                                                                                                                   |
| `max`       | 정수         | `0`         | 이 항목의 최고 비용입니다. `0`은 제한 없음입니다                                                                                                     |
| `points`    | 참 또는 거짓 | `false`     | `xp` 전용. `true`이면 레벨 대신 경험치 포인트로 값을 매기고, `false`이면 레벨로 값을 매깁니다                                                        |
| `id`        | 아이템 이름  | 비어 있음   | `item` 전용. 비용으로 낼 아이템의 레지스트리 이름입니다                                                                                              |
| `from`      | 텍스트       | `inventory` | `item`에만 해당합니다. `inventory`는 주 인벤토리에서 가져옵니다. `ender`는 플레이어의 엔더 상자와, 플레이어가 소유한 엔더 저장 블록에서도 가져옵니다 |

**대기 시간.** 대기 시간은 플레이어가 도착한 때부터 시작됩니다. 다음 이동이 허용되는 게임 시각으로 플레이어에게 저장되므로 재시작해도 남아 있고, 각 지점의 툴팁에 남은 초가 나옵니다. `/rdplserver portway cooldown`으로 설정하거나 지울 수 있습니다.

### 포트웨이 사용하기

**사용 방법.** 포트웨이를 우클릭하면 그 차원과 위치가 해당 플레이어 자신의 지점 목록에 추가됩니다. 목록은 플레이어에게 저장됩니다. 이미 아는 지점이면 그렇다고 알려 줍니다. 그다음 이동 메뉴가 열립니다. 포트웨이의 `gate`를 열지 않은 플레이어나 포트웨이가 제외하는 차원에 있는 플레이어에게는 그 사실을 알려 주고 메뉴는 열리지 않습니다.

**범위 바꾸기.** `"global": "toggle"` 포트웨이에서는 메뉴 맨 아래의 범위 버튼으로 이 포트웨이 하나를 자기 `scope`(`player` 또는 `team`)와 글로벌 사이에서 바꿀 수 있습니다. 버튼은 포트웨이를 설치한 플레이어와 운영자만 봅니다. 월드 생성, 구조물 템플릿 또는 `/setblock`으로 놓인 것처럼 어떤 플레이어도 설치하지 않은 포트웨이는 운영자만 다룰 수 있습니다. 서버는 클릭할 때마다 확인합니다. 바꾸는 데는 비용이 없고 쿨다운도 없습니다. 목록은 이미 알게 된 지점을 그대로 유지하며 복사하거나 지우지 않고, 되돌리면 포트웨이가 글로벌 목록에서 빠집니다. `allow`, `deny`, `crossDimension` 제한, `network`, 게이트, 비용은 지점에 전과 같이 적용됩니다. 선택은 포트웨이의 블록 엔티티에 저장되며, 떨어뜨린 아이템에는 따라가지 않습니다. `"toggle"`은 포트웨이 아이템이나 `scope`가 이미 `global`인 포트웨이에서는 경고와 함께 무시됩니다.

### 지점 이름

**이름.** 포트웨이는 가진 것 중 다음 순서로 첫 번째를 보여 줍니다. 자신의 이름, `names`의 이름, 차원과 위치 순입니다. 자신의 이름이 있는 경우는 설치하기 전에 아이템을 모루에서 이름 바꾼 때, 또는 구조물 템플릿이나 `/setblock`이 블록 엔티티에 문자열 `Name`을 준 때입니다. `names`에서 가져온 이름은 저장되지 않으므로, 목록을 고치면 이미 설치된 포트웨이의 이름도 바뀝니다. 이름을 바꾸는 화면은 없습니다.

**토큰과 쌍둥이 지점.** `names`의 이름에는 `{biome}`를 넣을 수 있으며, 포트웨이가 있는 바이옴의 이름(예: `Dark Forest`)으로 바뀝니다. 플레이어의 메뉴에서 두 지점의 이름이 같으면 각각 이름 뒤에 위치가 붙고(예: `북문 (12, 64, -30)`), 차원이 다르면 차원도 붙습니다.

### 메뉴

**메뉴.** 플레이어의 지점을 보여 줍니다. 플레이어 자신의 지점, 글로벌 지점, 팀 지점을 하나의 목록으로 묶어 플레이어가 정렬 버튼으로 고른 순서대로 보여 줍니다. 순서는 가까운 순(현재 차원의 지점이 먼저 가까운 순으로, 그다음 다른 차원을 ID 순으로), 이름 A에서 Z 순(이름 없는 지점은 맨 뒤에, 위치 순), 새로 찾은 순(이 버전 이전에 찾은 지점이 맨 뒤) 중 하나입니다. `allow`, `deny`, `crossDimension`이 제외하는 지점과 다른 `network`의 지점은 빠집니다. `gate`나 차원이, 플레이어가 열지 않은 [게이트](06-the-world-2.md#게이트)에 막혀 있는 지점은 잠김 표시가 붙은 배리어로 나타나고, 고르면 거부 메시지가 나옵니다. 각 지점의 툴팁에는 그 플레이어에게 이동 비용이 얼마나 드는지와 남은 대기 시간(초)이 나옵니다.

**페이지와 잊기.** 한 페이지에는 지점 45곳이 나옵니다. 맨 아래 줄에는 이전 페이지 화살표, 정렬 버튼, 페이지 번호, 다음 페이지 화살표가 놓이고, `"global": "toggle"` 포트웨이에서는 범위 버튼도 놓입니다. 각 버튼은 `slots`가 정해 주는 열에 놓입니다. 정렬 버튼을 클릭하면 다음 순서로 바뀌고, 툴팁에는 현재 순서와 클릭하면 고를 순서가 표시됩니다. 플레이어의 선택은 플레이어에게 저장되어 재접속, 죽음, 차원 이동 후에도 유지됩니다. 고르기 전까지는 메뉴의 `order`가 정합니다. 플레이어 자신의 지점을 Shift+클릭하면 그 지점을 잊습니다. 글로벌 지점과 플레이어가 서 있는 포트웨이에는 적용되지 않습니다. 지점 수에는 제한이 없으며, 메뉴는 필요한 만큼 페이지를 늘립니다.

**검색.** 메뉴 오른쪽 위의 입력 칸은 플레이어가 입력하는 대로 목록을 거릅니다. 지점의 이름으로 거르고, 이름이 없는 지점은 차원과 위치로 거릅니다. 대소문자는 구분하지 않습니다. 입력 칸이 비어 있으면 모든 지점을 보여 줍니다. 새로 검색하면 첫 페이지로 돌아가지만 고른 정렬 순서는 유지됩니다. 입력 칸을 오른쪽 클릭하면 내용이 지워집니다. 검색어는 저장되지 않습니다.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| 키       | 타입        | 기본값                | 설명                                                                                                                                       |
| -------- | ----------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| order    | 문자열      | `nearest`             | 플레이어가 고르기 전까지 보이는 정렬 순서입니다. `nearest`, `name`, `newest` 중 하나                                                       |
| previous | 아이템 이름 | `minecraft:arrow`     | 이전 페이지 버튼의 아이콘입니다                                                                                                            |
| next     | 아이템 이름 | `minecraft:arrow`     | 다음 페이지 버튼의 아이콘입니다                                                                                                            |
| page     | 아이템 이름 | `minecraft:paper`     | 페이지 번호의 아이콘입니다                                                                                                                 |
| sort     | 아이템 이름 | `minecraft:compass`   | 정렬 버튼의 아이콘입니다                                                                                                                   |
| locked   | 아이템 이름 | `minecraft:barrier`   | 플레이어가 아직 열지 않은 지점의 아이콘입니다                                                                                              |
| scope    | 아이템 이름 | `minecraft:ender_eye` | 범위 버튼의 아이콘입니다. `"global": "toggle"` 포트웨이에서만 보입니다                                                                     |
| slots    | 객체        | 아래 참고             | 각 버튼이 맨 아래 줄에서 차지하는 열(0~8)입니다. 키 `previous`, `sort`, `page`, `next`, `scope`로 지정합니다. 기본값은 0, 2, 4, 8, 6입니다 |

모든 아이템을 쓸 수 있으며, 팩의 자체 아이템도 포함됩니다. 아이템이 아닌 ID는 한 번 기록되고 기본값이 표시됩니다. 메뉴는 이 값을 메뉴를 연 포트웨이나 이동 아이템에서 가져옵니다.

**슬롯.** 각 버튼은 모든 페이지에서 자기 열을 유지하고, 지금 쓸 수 없는 버튼(예: 첫 페이지의 이전 페이지 화살표)은 열을 비워 둡니다. 0부터 8까지의 정수가 아닌 열은 로그에 기록되고 해당 버튼의 기본값이 쓰입니다. 버튼은 previous, sort, page, next, scope 순서로 열을 차지합니다. 버튼의 열이 이미 차 있으면 자기 기본 열이 비어 있을 때 그곳으로 가고, 아니면 왼쪽에서 처음 빈 열로 가며, 이동은 로그에 기록됩니다. 범위 버튼은 `"global": "toggle"` 포트웨이에서만 계산됩니다.

**이동.** 지점을 고르면 목표 포트웨이 옆의 높이 2칸짜리 빈 공간으로 플레이어가 순간이동합니다. `facing`이 있으면 바라보는 쪽 옆면, 나머지 옆면, 위(`tall`이면 2칸 위), 가장 가까운 빈 자리 순으로 찾습니다. 탈것을 타고 있으면 내리고, 낙하 거리와 속도는 이어지지 않습니다. 이동 소리와 `travelParticle`이 양쪽 끝에서 재생되고 나타납니다. 비용은 이동 전에 확인하고 플레이어가 도착한 뒤에야 가져갑니다. 크리에이티브나 관전 모드의 플레이어는 아무것도 내지 않고 기다리지도 않습니다. 목표 블록이 사라졌거나 더 이상 포트웨이가 아니거나 그 차원이 더 이상 없으면 그 지점은 목록에서 제거되고 플레이어에게 알려 줍니다.

**구조물 안에서.** 포트웨이의 블록 엔티티는 이름을 보관하고, `"toggle"` 포트웨이는 바뀐 범위(`Global`)와 설치한 플레이어(`Placer`)도 보관하므로, 구조물 `.nbt` 템플릿(구조물 지도, 마을 조각, 설치된 구조물)에 저장된 포트웨이도 플레이어가 놓은 것과 똑같이 작동합니다. 템플릿에서 설치된 포트웨이는 저장된 범위를 유지하지만 설치한 플레이어는 유지하지 않으므로, 운영자만 바꿀 수 있습니다. 글로벌 포트웨이는 불러올 때나 활성화할 때 공용 목록에 들어가고, 부서지면 목록에서 빠집니다.

### 데려가기

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| 키               | 타입         | 기본값  | 설명                                                                                                                       |
| ---------------- | ------------ | ------- | -------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | 참 또는 거짓 | `false` | `true`이면 플레이어가 조종하는 탈것이 함께 이동하고, 플레이어는 다시 그 위에 탑니다. `false`이면 탈것은 뒤에 남습니다      |
| `leashed`        | 참 또는 거짓 | `false` | `true`이면 플레이어에게 끈으로 묶인 10칸 이내의 몹이 함께 이동하고 다시 묶입니다. `false`이면 끈에 묶인 몹은 뒤에 남습니다 |
| `pets`           | 참 또는 거짓 | `false` | `true`이면 앉아 있거나 묶여 있지 않은 플레이어의 길들인 반려동물이 함께 이동합니다. `false`이면 반려동물은 뒤에 남습니다   |
| `crossDimension` | 참 또는 거짓 | `true`  | `true`이면 데려가는 것이 차원을 넘을 때도 함께 갑니다. `false`이면 차원을 넘을 때는 아무것도 데려가지 않습니다             |

이동하면 플레이어는 항상 탈것에서 내리고, 플레이어에게 타고 있던 다른 것은 남습니다.

### 높이와 방향

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall`이면 포트웨이가 문처럼 높이 2칸이 됩니다. 설치하려면 위에 공간이 필요하고, 위아래 두 반쪽이 함께 놓이며, 어느 쪽을 부수든 둘 다 사라지고 포트웨이 하나만 떨어집니다. 지점은 아래쪽 반이고, 위쪽 반을 사용하는 것은 아래쪽 반을 사용하는 것과 같습니다. `facing`이면 설치한 플레이어를 향하고, 구조물 템플릿에 맞춰 회전하고 반전되며, 이동해 온 플레이어는 포트웨이가 향한 쪽에서 같은 방향을 보며 도착합니다.

블록은 방향과 반쪽을 메타데이터에 담으므로, 둘 중 하나라도 설정하면 변형은 하나만 쓰이고 `variants`의 나머지는 무시됩니다. 블록 상태는 평소처럼 `blocks`로 정하고, 방향이 있으면 `facing`(`north`, `east`, `south`, `west`), 높으면 `half`(`lower`, `upper`)도 씁니다. 구조물 템플릿은 문과 마찬가지로 높은 포트웨이의 두 반쪽을 모두 담습니다. 팩이 높은 포트웨이용 블록 상태를 직접 제공한다면 아이템용으로 `inventory` 변형도 함께 넣어야 합니다. 아이템은 이 변형을 쓰고, RDPL은 팩의 블록 상태에서 아이템 모델을 만들어 내지 않기 때문입니다.

### 이동 아이템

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

| 키        | 타입         | 기본값  | 설명                                                                                                                     |
| --------- | ------------ | ------- | ------------------------------------------------------------------------------------------------------------------------ |
| `consume` | 참 또는 거짓 | `false` | `true`이면 플레이어가 도착한 뒤 아이템 하나를 소모합니다. 크리에이티브에서는 유지됩니다. `false`이면 아이템을 유지합니다 |
| `bind`    | 참 또는 거짓 | `false` | `true`: 메뉴를 여는 대신 아이템을 포트웨이 하나에 묶습니다. `false`: 아이템이 메뉴를 엽니다                              |

`portway` 객체에는 이동에 쓰이는 포트웨이 블록의 키도 쓸 수 있습니다: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound`, `travelParticle`. `bind`가 없으면 아이템을 사용할 때 그 네트워크의 모든 지점이 나온 메뉴가 열립니다. 서 있는 포트웨이가 없으므로 현재 위치 표시는 나오지 않고, 거리는 플레이어를 기준으로 셉니다. 아이템이 그 손을 떠나면 메뉴가 닫힙니다. `bind`가 있으면, 그 네트워크의 포트웨이 중 플레이어가 아는 것이나 글로벌인 것으로서 플레이어가 `gate`를 연 것에 웅크린 채 아이템을 사용하면 묶이고, 툴팁에 이름이 나옵니다. 그다음 공중에서 아이템을 사용하면 메뉴와 같은 확인을 모두 거쳐 묶인 포트웨이로 이동합니다. 묶지 않은 아이템은 그렇다고 알려 줍니다. 묶인 포트웨이가 사라졌으면 묶임이 풀리고 그 지점은 잊힙니다.

## 모델, 블록 상태, 텍스처

*블록과 아이템*

블록이나 아이템을 정의하면 등록됩니다. *모양*은 여전히 마인크래프트가 이미 사용하는 것과 같은 폴더와 같은 형식의 일반 에셋 파일 묶음이며, 자신의 네임스페이스 아래에 둡니다.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### 변형 이름 짓기

*모델, 블록 상태, 텍스처*

변형이 둘 이상인 모든 블록에는 `blocks`라는 속성이 생기며, 그 값은 정의에 있는 변형 이름입니다. 따라서 `ruby_ore`와 `deep_ruby_ore`를 등록하는 블록 파일에는 이 두 변형이 있는 블록 상태가 필요합니다.

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

변형이 하나뿐인 블록도 `blocks` 속성을 유지하므로 키는 여전히 `blocks=<name>`이지만, 이는 그 속성이 아예 있는 유형에서만 해당합니다. 열두 가지 유형은 메타데이터 전체를 자신의 모양에 쓰기 때문에 변형이 하나이고 `blocks` 속성이 없으므로, 자체 속성만으로 키를 구성합니다. 어느 유형이 어느 쪽인지는 [유형별 블록 상태](#유형별-블록-상태)에서 설명합니다.

블록에 고유한 속성이 있으면 상태가 나열하는 순서대로 쉼표로 이어 `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`처럼 씁니다. 계단 블록에는 `blocks` 속성이 없으므로 `facing=east,half=bottom,shape=straight`만으로 키를 구성합니다. 두 속성은 일부러 뺍니다. 담장의 자체 변형 속성과, 잎 블록의 `check_decay` 및 `decayable`이므로, 잎은 `blocks=ruby_leaves`만 있으면 됩니다. 현수막에는 변형 속성이 아예 없으며, 서 있는 경우 `rotation=0`에서 `15`까지, 벽에 걸린 경우 `facing=north`로 키를 구성하는데, 이는 [현수막](#현수막)에서 다룹니다.

### 유형별 블록 상태

*모델, 블록 상태, 텍스처*

블록 상태 파일에 무엇이 들어가야 하는지는 두 가지가 결정합니다. 그 유형이 `blocks` 속성을 가지는지, 그리고 자체 속성이 무엇인지입니다.

| 유형                      | 등록되는 것                                          | 블록 상태 속성                                                                                                             | 변형 |
| ------------------------- | ---------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------- | ---- |
| `basic`, `ore`, `falling` | 블록 하나                                            | `blocks`                                                                                                                   | 16   |
| `container`               | 블록 하나                                            | `blocks`                                                                                                                   | 16   |
| `flower`                  | 블록 하나                                            | `blocks`                                                                                                                   | 16   |
| `portal`                  | 블록 하나                                            | `blocks`                                                                                                                   | 16   |
| `portway`                 | 블록 하나                                            | `blocks`, `facing`은 `facing`을 설정한 블록에만, `half`(`lower`, `upper`)는 `tall`을 설정한 블록에만                       | 1    |
| `fence`, `pane`           | 블록 하나                                            | `blocks`, `north`, `east`, `south`, `west`                                                                                 | 16   |
| `wall`                    | 블록 하나                                            | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                           | 16   |
| `slab`                    | 둘, `<name>`과 `<name>_double`                       | 반 블록은 `blocks`와 `half`, 더블은 `blocks`만                                                                             | 8    |
| `log`, `pillar`           | 블록 하나                                            | `blocks`, `axis`(`x`, `y`, `z`, `none` 중 하나)                                                                            | 4    |
| `carpet`                  | 블록 하나                                            | `blocks`. 모델은 바닐라의 `block/carpet`이며 텍스처는 `wool`로 전달됩니다                                                  | 16   |
| `leaves`                  | 블록 하나                                            | `blocks`                                                                                                                   | 4    |
| `stairs`                  | 블록 하나                                            | `facing`, `half`, `shape`                                                                                                  | 1    |
| `door`                    | 블록 하나                                            | `facing`, `half`, `hinge`, `open`                                                                                          | 1    |
| `trapdoor`                | 블록 하나                                            | `facing`, `half`, `open`                                                                                                   | 1    |
| `fence_gate`              | 블록 하나                                            | `facing`, `in_wall`, `open`                                                                                                | 1    |
| `banner`                  | 둘, `<name>`과 `<name>_wall`                         | 서 있는 쪽은 `rotation`(`0`~`15`), 벽 쪽은 `facing`                                                                        | 1    |
| `ladder`, `torch`         | 블록 하나                                            | `facing`, 횃불은 네 벽에 더해 `up`이 추가됨                                                                                | 1    |
| `bell`                    | 블록 하나                                            | `facing`과 `attachment`(`floor`, `ceiling`, `single_wall`, `double_wall` 중 하나), 그리고 흔들리는 부분을 위한 `body` 항목 | 1    |
| `crop`                    | 블록 하나                                            | `age`, `maxAge`와 관계없이 항상 `0`~`7`                                                                                    | 1    |
| `crop`(`tall` 사용)       | `<name>`과 `<name>_part1`부터 `_part<parts - 1>`까지 | `age`, 모든 블록에서 항상 `0`~`7`                                                                                          | 1    |
| `flower`(`tall` 사용)     | `<name>`과 `<name>_part1`부터 `_part<parts - 1>`까지 | 모든 블록에 `blocks`                                                                                                       | 16   |
| `cane`                    | 블록 하나                                            | `age`, `0`~`15`                                                                                                            | 1    |
| `sapling`                 | 블록 하나                                            | `stage`, `0`에서 `stages`보다 하나 작은 값까지                                                                             | 1    |
| `vine`                    | 블록 하나                                            | `up`, `north`, `east`, `south`, `west`, 그리고 멀티파트만                                                                  | 1    |

네 가지 속성은 자동으로 제외되므로 키를 쓸 때 빼세요. 문과 게이트의 `powered`, 담장의 `variant`, 잎의 `check_decay`와 `decayable`입니다.

작물은 `maxAge`와 관계없이 바닐라의 `age` 값 여덟 개를 그대로 유지합니다. `maxAge`는 어디까지 자라는지만 정하기 때문에, 작물의 블록 상태에는 항상 `age=0`부터 `age=7`까지 씁니다. 키 큰 작물의 부분 블록도 같은 규칙을 따릅니다. `<name>_part1`, `<name>_part2` 등 각각이 자기 블록 상태를 가지며 `age=0`부터 `age=7`까지 쓰고, 모델 이름은 `<name>_part<n>_stage<age>`입니다. [키 큰 식물](#키-큰-식물)을 참고하세요.

두 유형은 블록을 하나 더 등록합니다. 반 블록의 `<name>_double`에는 `half` 없이 `blocks`를 키로 하는 별도의 블록 상태가 필요하며 아이템은 따로 생기지 않습니다. 현수막의 `<name>_wall`은 [현수막](#현수막)에서 다룹니다.

**덩굴은 Forge 형식을 쓸 수 없는 유일한 유형입니다.** `forge_marker`가 멀티파트를 지원하지 않기 때문에, 덩굴의 블록 상태는 텍스처를 모델에 포함시킨 일반 바닐라 `multipart` 목록입니다.

**Forge 형식이 더 짧으며, 예시 팩이 사용하는 형식입니다.** 바닐라 블록 상태는 모든 조합을 각각의 키로 풀어 쓰며, 계단의 경우 마흔 개나 됩니다. `"forge_marker": 1`을 쓰면 파일이 속성마다 한 번씩만 나열하고 게임이 조합하므로, 같은 마흔 개 상태를 항목 열한 개로 쓸 수 있습니다.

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

`defaults`는 모든 항목에 병합되고, `stairs` 같은 모델 이름만 쓰면 `minecraft:block/stairs`를 뜻하며, `inventory`는 손에 든 아이템이 사용하는 모델입니다. 계단 부모 모델인 `stairs`, `inner_stairs`, `outer_stairs`는 `bottom`, `top`, `side` 텍스처를 받습니다.

**연결되는 유형은 면마다 서브모델을 추가합니다.** 울타리, 판유리, 담장에는 방향마다 불리언이 하나씩 있으며, `true`이면 기둥을 대체하는 것이 아니라 기둥에 다른 모델을 덧붙입니다.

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

부모 모델은 `texture`를 받는 `fence_post`와 `fence_side`, `wall`을 받고 기둥이 없는 경우를 위해 `block`도 받는 `wall_post`와 `wall_side`, 그리고 `pane`과 `edge`를 받는 `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside`, `pane_noside_alt`입니다. 이 모두에 `"uvlock": true`가 필요합니다.

나머지는 부모 모델이 하나뿐입니다. `cube_all`은 `all`을 받으며 `basic`, `ore`, `falling`, `leaves` 블록에 쓰는 모델입니다. `cube_column`은 `end`와 `side`를 받으며 `log`용이고 `axis`에 따라 돌아갑니다. `cross`는 `cross`를 받으며 `flower`, `cane`, `sapling`에 쓰는 모델이고, `crop`은 단계마다 자체 모델을 사용합니다. 반 블록은 큐브가 아니라 모양으로 그려지므로, 아래쪽 반과 위쪽 반 두 가지 자체 모델이 필요합니다.

**예시 팩이 실제 사례를 보여 주는 참고 자료입니다.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip)에는 위 표의 모든 유형에 대한 정의, 블록 상태, 모델이 바닐라 형식과 Forge 형식 모두로 들어 있으므로, 분명하지 않은 모양은 직접 알아내는 것보다 복사하는 편이 빠릅니다.

### 아이템 모델

*모델, 블록 상태, 텍스처*

기본적으로 아이템은 블록 상태가 그 변형에 지정한 모델을 사용하므로 달리 필요한 것이 없습니다. 블록에 `"itemModel": "item"`을 설정하면 대신 `models/item/<block>/<variant>.json`에 있는 자체 파일을 찾습니다.

아이템은 모든 팩 아이템에 하위 유형이 있으므로 항상 이 두 번째 방식을 따릅니다.

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

경로는 아이템의 레지스트리 이름 뒤에 변형 이름이 붙은 형태입니다.

유체는 모델이 전혀 필요 없으며, `still`과 `flow` 텍스처로 하나가 생성됩니다.

### 문, 다락문, 울타리 문

*모델, 블록 상태, 텍스처*

세 가지 모두 메타데이터 전체를 자신의 모양에 쓰므로 각각 변형이 하나이며, 파일을 작성하기 전에 알아 둘 점이 몇 가지 있습니다.

**`blocks` 속성이 없으므로** 블록 상태는 모양만으로 키를 구성합니다. 문은 `facing=east,half=lower,hinge=left,open=false`, 다락문은 `facing=north,half=bottom,open=false`, 게이트는 `facing=south,in_wall=false,open=false` 형식입니다. 키는 모두 32개이며 16개와 16개입니다.

**문과 게이트에서는 `powered`를 생략합니다.** 둘 다 실제로 이 속성을 가지고 있으며, 그대로 두면 눈에 보이는 차이가 없는 축 때문에 블록 상태가 두 배로 늘어납니다. 게임이 자체 문과 게이트에서 이 속성을 빼는 것과 똑같이 자동으로 제외되므로, 키를 쓸 때 빼세요. 다락문에는 처음부터 없었습니다.

**완성된 바닐라 모델이 아니라 텍스처를 받는 부모 모델을 가리키세요.**

| 유형         | 부모 모델                                                                                            |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

문은 `bottom`과 `top` 두 텍스처를 받고, 나머지 둘은 `texture` 하나를 받습니다. 문의 위쪽 모델 둘은 윗가장자리 면에 `bottom`을 사용하므로, 위쪽 모델에는 하나만 필요해 보여도 네 파일 모두에 둘 다 선언하세요. 게이트 변형에는 게임의 자체 게이트처럼 `"uvlock": true`가 필요합니다.

**이 블록들의 텍스처는 모든 픽셀을 사용하며, 사람들이 가장 많이 걸려 넘어지는 부분입니다.** 문의 넓은 면은 이미지 전체인 `[0, 0, 16, 16]`에 매핑되고, 좁은 가장자리와 위아래 면도 같은 정사각형에서 나옵니다. 옆면은 0~3열, 위아래 면은 13~16열입니다. 다락문도 마찬가지로 평평한 면이 이미지 전체이고 네 테두리는 13~16행에서 가져옵니다.

그러니 빈 여백을 남기지 마세요. 모양이 파일보다 좁다고 생각해 한쪽 가장자리의 몇 열을 비우면 면 한가운데가 갈라진 것처럼 잘리고 위아래 면이 통째로 사라집니다. 대신 프레임이나 문틀을 그 가장자리 픽셀에 그리면 블록 가장자리의 장식으로 보입니다.

**아이템은 유형마다 다릅니다.** 문의 아이템은 평평한 스프라이트로, 자체 `textures/items/<name>.png` 위의 `item/generated`입니다. 손에 든 문은 모양이 아니라 그림으로 그려지기 때문입니다. 다락문과 게이트의 아이템은 대신 블록 모델을 부모로 삼는데, 각각 아래쪽 반과 닫힌 게이트이며 게임이 자체 블록에 하는 방식과 같습니다.

세 가지 모두 지정한 `material`을 그대로 따릅니다. 게이트는 스스로 나무에 고정되는 블록을 바탕으로 만들어지므로, 이 모드는 등록할 때 재질을 지정한 것으로 되돌리며, 돌 게이트는 이름 그대로 돌처럼 곡괭이로 캡니다.

### 현수막

*모델, 블록 상태, 텍스처*

현수막은 블록의 모양과 모델 부분의 모양이 서로 다른 유일한 유형이므로 전체를 풀어서 설명할 가치가 있습니다.

**블록 두 개를 등록합니다.** 정의 하나로 자신의 이름을 가진 서 있는 현수막과, 걸리는 현수막을 위한 `<name>_wall`이라는 두 번째 블록이 생깁니다. 둘 다 블록 상태가 필요하지만 아이템은 서 있는 쪽만 받으며, 그 아이템이 둘 중 어느 것을 설치할지 정합니다. 블록의 윗면을 클릭하면 서 있는 현수막을, 옆면을 클릭하면 벽 현수막을 설치합니다. 벽 블록은 직접 설치할 일이 없고 자체 아이템도 필요 없습니다.

**서 있는 현수막에는 Forge 블록 상태가 필요합니다.** 속성은 `rotation`으로 `0`~`15`이며, 현수막은 사분원이 아니라 16분원 단위로 돌기 때문입니다. 바닐라 블록 상태는 이를 표현할 수 없습니다. `y`가 `ModelRotation`을 거치는데, 이는 0, 90, 180, 270만 받으며 다른 값은 예외를 던집니다. Forge 형식은 임의의 각도를 받으므로 열여섯 항목을 변환으로 작성합니다.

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

…이런 식으로 `15`까지 이어지며, 항목마다 `-22.5`도씩 더 돌아갑니다. 부호는 회전값의 음수만큼 도는 게임의 자체 현수막과 일치합니다. 모델은 남쪽을 향하게 만드세요. 남쪽을 보는 플레이어가 설치한 현수막이 가리키게 되는 방향이기 때문입니다. 벽 블록은 0, 90, 180, 270의 일반적인 `facing` 항목 네 개를 쓴 일반 바닐라 블록 상태이며, 분수 각도가 전혀 없기 때문입니다.

**최신 라인에서 옮겨 온 팩에는 다음 항목이 자동으로 작성됩니다.** 최신 라인의 현수막에 1.12.2 블록 상태가 없으면, 포트는 위에 나온 16개의 `rotation` 항목을 가진 서 있는 블록 상태와, 4개의 `facing` 항목을 가진 `<name>_wall` 블록 상태를 생성하고, 현수막 텍스처로 평평한 아이템 모델을 만들며, 포트 로그에 이를 기록합니다. 직접 제공한 블록 상태는 그대로 둡니다.

**모델의 높이는 블록 두 개에 가깝습니다.** 현수막은 설치와 충돌에서는 블록 하나를 차지하지만 그 훨씬 바깥까지 그려지므로, 자기 블록의 맨 위에서 끝나는 모델은 왜소해 보입니다. 바닐라의 비율을 블록의 16분의 1 단위로 그대로 따라 하는 것이 좋습니다.

| 부분    | 시작   | 끝      |
| ------- | ------ | ------- |
| 기둥    | `0`    | `28`    |
| 가로대  | `28`   | `29.33` |
| 천      | `2.67` | `29.33` |
| 천 너비 | `1.33` | `14.67` |
| 벽 천   | `-13`  | `13.67` |

따라서 서 있는 현수막은 `29.33`, 즉 거의 블록 두 개 높이까지 닿고, 벽 현수막은 그것을 지탱하는 블록의 16분의 13만큼 *아래*로 늘어집니다. 모델 요소는 `-16`에서 `32`까지 둘 수 있으므로 둘 다 들어갑니다. 벽 형태에는 기둥과 가로대가 없고 천뿐입니다.

**천은 너비의 두 배 높이이며, 텍스처도 그래야 합니다.** 그 면은 `13.33` 대 `26.67`입니다. 정사각형 텍스처를 매핑하면 무늬가 절반 높이로 찌그러집니다. 정사각형이 아닌 것은 모두 애니메이션으로 읽히므로 블록 텍스처 자체를 너비의 두 배 높이로 만들 수는 없습니다. 그래서 더 큰 정사각형 시트에 천을 일부분으로 배치하는 방법을 씁니다. 32×32 파일에 천을 16×32 영역으로 두고 `"uv": [0, 0, 8, 16]`으로 지정하며, 기둥과 가로대 띠는 그 옆 공간에 둡니다. UV 좌표는 파일 해상도와 관계없이 항상 0~16이므로 같은 숫자가 어떤 크기에서도 통합니다.

**아이템에는 자체 모델이 필요합니다.** 이렇게 키가 큰 모델을 상속하는 아이템은 일반적인 블록 배율에서 슬롯 밖으로 삐져나오므로, `models/item/<name>.json`에 자체 `display` 블록을 두어 배율을 줄이고 전체를 프레임 안으로 되돌려 이동시키세요.

**색상이나 무늬는 없습니다.** 팩 현수막에는 블록 엔티티가 없으므로 바닐라 현수막이 자신의 것에 보관하는 계층 목록을 담을 곳이 없습니다. 문의 모양이 곧 텍스처인 것처럼 디자인이 곧 텍스처이며, 정의 하나가 현수막 하나입니다. 염색하거나 무늬를 겹쳐 쌓는 것은 팩이 할 수 있는 일이 아닙니다.

**지정한 `material`을 따릅니다.** 이 블록이 바탕으로 삼는 블록은 스스로 나무에 고정되므로, 이 모드는 등록할 때 재질을 지정한 것으로 되돌리며, 돌 현수막은 이름 그대로 돌처럼 곡괭이로 캡니다.

### 픽셀 맵으로 작성한 텍스처

*모델, 블록 상태, 텍스처*

텍스처는 PNG 대신 JSON 파일일 수 있습니다. PNG가 있었을 위치에 전체 이름 뒤에 `.json`을 붙여 두면 되므로, `textures/blocks/panel.png.json`은 `textures/blocks/panel.png`에 대한 모든 요청에 응답합니다. 그 밖에는 달라지는 것이 없습니다. 모델은 예전처럼 `mypack:blocks/panel`을 가리키며, 게임이 받는 것은 여전히 PNG이므로 아틀라스, 밉맵, 애니메이션 `.mcmeta`도 모두 작동합니다. 압축 레이어는 RDPL이 기반 텍스처로부터 메모리에서 만드는 픽셀 맵입니다. 레이어의 텍스처 경로에 팩의 PNG가 있으면 생성된 것 대신 그 PNG가 쓰입니다.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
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

| 키        | 필수          | 값                        | 기본값 | 설명                                                                 |
| --------- | ------------- | ------------------------- | ------ | -------------------------------------------------------------------- |
| `size`    | 예, 또는 상속 | `widthxheight`            |        | 가로와 세로 픽셀 수                                                  |
| `rows`    | 예, 또는 상속 | 문자열 목록               |        | 픽셀 행마다 문자열 하나, 픽셀마다 문자 하나, 위에서 아래로           |
| `palette` | 예, 또는 상속 | 객체                      |        | 문자 하나에 색 하나, `#RRGGBB` 또는 `#AARRGGBB`                      |
| `extends` | 아니요        | 다른 픽셀 맵              |        | 이 맵이 출발점으로 삼는 맵                                           |
| `tint`    | 아니요        | `from`과 `to`가 있는 객체 |        | 상속한 모든 색을 두 색 사이의 그러데이션에 따라 다시 칠합니다        |
| `notes`   | 아니요        | 객체                      |        | 문자 하나에 그 용도를 설명하는 줄 하나. 상속되며 그려지지는 않습니다 |

**선언할 이름이 없습니다.** 파일 자체의 경로가 PNG의 경로와 똑같이 곧 이름이므로, `assets/mypack/textures/blocks/panel.png.json`의 맵은 모델에서 `mypack:blocks/panel`이고, `assets/mypack/textures/items/gem.png.json`의 맵은 아이템 모델에서 `mypack:items/gem`입니다. 픽셀 맵을 따로 가리키는 것은 없습니다. 블록이나 아이템은 예전처럼 텍스처 이름을 지정할 뿐이며 어느 쪽을 받았는지 알지 못합니다. 이는 PNG와 마찬가지로 블록 폴더와 아이템 폴더가 분리된 채로 유지된다는 뜻이기도 합니다. `textures/blocks/gem.png.json`과 `textures/items/gem.png.json`은 서로 다른 두 텍스처이며 서로 다른 두 파일로 캐시됩니다.

**원하는 크기로 만들 수 있습니다.** 한 변이 최대 4096까지이며 두 변이 같지 않아도 됩니다. `16x16`은 일반 블록 면이고, `16x32`는 문 반쪽이나 애니메이션에 쓰는 키 큰 띠입니다. 크기는 추측하지 않고 검사합니다. 픽셀 줄마다 행 하나, 가로 픽셀마다 문자 하나를 주지 않으면 맵이 거부되고, 로그에 어느 행에서 무엇을 발견했는지 남습니다. 팔레트에 색이 없는 문자는 투명으로 남으므로 `.`이나 공백은 구멍이 됩니다.

**템플릿이 핵심입니다.** `extends`는 `namespace:path` 형식이나 같은 팩 안의 경로만으로 다른 픽셀 맵을 지정하며, 이를 확장하는 파일은 그 맵의 `size`, `rows`, `palette`를 상속합니다. 직접 지정한 것이 우선하고 모두 지정할 필요는 없으므로, 변형 전체가 색 몇 개로 끝날 수도 있습니다.

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

이것이 완전한 두 번째 텍스처입니다. 퍼퍼 소재로 같은 모양이며, 템플릿의 모양을 나중에 다시 그리면 모든 변형이 따라갑니다. 변형이 대신 자체 `rows`를 지정하고 템플릿의 팔레트를 유지할 수도 있으며, 이는 반대 방식으로 같은 색에 다른 무늬를 쓰는 경우입니다. 상속은 최대 여덟 단계까지 가능하고, 순환은 감지되어 보고되며, 아무도 제공하지 않는 템플릿을 지정한 맵은 빈 채로 그려지지 않고 보고됩니다.

**두 텍스처 중 어느 쪽이 템플릿인가**는 어느 쪽을 먼저 그렸는지가 아니라 어느 쪽이 더 많은 구분을 담고 있는지로 정합니다. 변형은 문자마다 색을 하나씩 주므로, 템플릿이 같은 문자라고 부르는 모든 픽셀은 변형에서도 같은 색이 됩니다. 따라서 돌 위에 그린 광석은 돌의 `rows`를 상속할 수 없습니다. 돌은 점이 있는 위치를 평범한 돌이라고 부르며, 변형이 쓸 수 있는 어떤 것도 문자 하나를 둘로 나눌 수 없기 때문입니다. 뒤집으면 됩니다. 광석을 템플릿으로 삼아 돌의 색조와 광석의 색조가 각자의 문자를 갖게 하면, 두 번째 광석은 색 네 개로 끝납니다.

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

정말로 다른 무늬를 원하는 변형은 위에서처럼 자체 `rows`를 지정하고 팔레트만 상속합니다. 색이 핵심이고 모양이 부수적일 때 해 볼 만합니다. 모양이 핵심이면 모양은 템플릿에 두고 변형은 색만 지정하게 하세요.

**템플릿은 텍스처일 필요가 전혀 없습니다.** 맵은 경로가 `.png`로 끝날 때만 게임에 제공되므로, `textures/blocks/ore_template.json`의 템플릿은 게임에 보이지 않고 오직 확장되기 위해서만 존재하며, `textures/blocks/ore_template.png.json`은 `ore_template.png` 요청에도 응답합니다. 공유 모양에 `.png`를 붙이지 않고 이름을 지으면 아무도 실수로 요청할 수 없습니다.

**템플릿은 맵 대신 실제 이미지일 수도 있습니다.** `extends`가 모든 팩이나 게임 자체가 제공하는 PNG를 가리키면 팔레트의 의미가 바뀝니다. 키는 그 이미지에 이미 있는 색이 되고 값은 그 자리에 넣을 색이 됩니다. 아무것도 따라 그리지 않고 `rows`도 쓰지 않으므로, 팩은 바닐라나 모드 텍스처를 그 자리에서 다시 칠할 수 있습니다.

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

이것은 바닐라 자체의 돌에 박힌 루비 광석입니다. 점의 네 가지 색조를 바꾸었고 나머지 픽셀은 그대로입니다. 이미지에 없는 색은 그냥 일치하지 않으며, 크기는 이미지에서 가져오고 지정할 수도 있지만 지정하면 일치해야 합니다.

`extends`는 픽셀 맵을 우선합니다. 그 경로에서 맵을 먼저 찾고, 어떤 팩도 제공하지 않을 때만 이미지로 넘어갑니다. 둘 다 아닌 이름은 빈 채로 그려지지 않고 보고됩니다. 이미지를 바탕으로 만드는 것은 게임 자체 리소스를 읽는 클라이언트 측 작업이므로 전용 서버는 이 작업을 하지 않습니다.

**템플릿은 다시 칠하는 대신 색조를 입힐 수 있습니다.** `tint`는 두 색을 지정해 맵이 상속한 모든 것을 그 사이의 그러데이션에 따라 다시 칠합니다. 상속한 각 색의 밝기가 그러데이션 위의 위치가 되므로, 검은색은 `from`에, 흰색은 `to`에 놓이고 그 사이의 모든 색조는 비율에 따라 섞입니다. 투명도는 그대로 둡니다. 그래서 회색조 템플릿에 색 두 개만 있으면 완전한 변형이 됩니다.

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from`은 생략할 수 있으며, 그러면 검은색이 되고 틴트는 렌더링 시점의 `tintindex`와 같은 모양의 일반적인 곱하기가 됩니다. 차이는 이 방식이 PNG에 한 번 그려져 캐시되므로 프레임당 비용이 없고 아무것도 색조를 입히지 않는 텍스처에도 적용되지만, `grass`나 `foliage`처럼 생물 군계를 따르지는 못한다는 점입니다.

템플릿은 그대로 일반 맵으로 남습니다. 열어 보면 그 자체의 회색으로 그려집니다. 두 색 모두 `#RRGGBB`, `#AARRGGBB`, 또는 앞에 `0x`를 붙인 형식을 받으며, 어느 쪽도 아닌 값은 잘못된 색으로 그리지 않고 맵을 그리지 않은 채 둡니다. 틴트도 다른 것처럼 상속되고 상속 사슬에서 가장 먼저 만나는 것이 우선하므로, 변형 자체의 틴트가 확장하는 대상의 틴트를 이깁니다. 이미지 템플릿에서도 작동하며 이때는 팔레트의 색 교체 뒤에 실행됩니다.

**틴트는 두 색 사이의 그러데이션**이므로 색조가 그 위에 놓이는 텍스처에만 맞습니다. 광석의 돌과 점처럼 서로 관련 없는 두 영역이 있는 모양은 해당하지 않으며, 팔레트를 직접 풀어 써야 합니다.

**템플릿의 문자가 무엇을 뜻하는지 아는 것**은 템플릿을 확장할 때 까다로운 부분이며, 위의 `notes` 블록이 그 때문에 있습니다. 문자 하나에 짧은 설명 한 줄을 달며, 팔레트와 같은 방식으로 상속되고 그려지지는 않습니다. 템플릿의 문자에 이름을 붙이면 확장하는 사람이 무엇을 재정의할지 알 수 있습니다.

`/rdpl pixelmap <namespace:path>`는 맵이 실제로 어떻게 나왔는지 알려 주며, 사슬의 모든 파일을 열지 않고 변형을 작성하는 믿을 만한 방법입니다.

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  광석 본체, 모든 덩어리의 대부분
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  광석 그림자, 가장 어두운 색조
  a  #747474  86 pixel(s)  set by gem_ore.png.json   돌, 가장 흔한 색조
```

모든 문자가 색, 차지하는 픽셀 수, 사슬의 어느 파일이 지정했는지, 그 파일이 용도를 무엇이라고 하는지와 함께 나열됩니다. 경로는 `mypack:blocks/panel`처럼 짧게 써도 되고 전체로 써도 됩니다. 픽셀이 0개로 표시된 문자는 팔레트에는 이름이 있지만 행에서 쓰이지 않는 것으로, 대개 행의 오타입니다.

**그려진 이미지는 디스크에 보관됩니다.** `rdploader/pixelmap-cache`에 네임스페이스마다 폴더를 두고, 텍스처 이름 뒤에 원본의 해시를 붙인 이름으로 저장합니다. 해시는 맵 자체와 그 위의 모든 템플릿까지 사슬 전체를 포함하므로, 템플릿을 고치면 그것을 상속하는 모든 변형의 스탬프가 바뀌어 모두 다시 그려집니다. 맵을 다시 그리면 이전 파일은 정리됩니다.

이 폴더는 팩을 스캔할 때마다 훑어보며, 어떤 팩도 더 이상 제공하지 않는 맵의 이미지는 삭제되고 비게 된 폴더도 함께 삭제됩니다. 텍스처 이름을 바꾸거나 팩을 빼거나 맵을 삭제하면, 캐시된 이미지가 영원히 남지 않고 함께 사라집니다. 폴더 전체를 삭제해도 다시 그리는 시간 외에는 비용이 없으며, 이 폴더는 팩을 스캔할 때 건너뛰므로 팩으로 오인되는 일이 없습니다.

PNG가 항상 우선합니다. `panel.png`와 `panel.png.json`이 둘 다 있으면 PNG가 제공되고 맵은 그려지지 않으므로, 생성된 텍스처를 나중에 직접 그린 것으로 바꾸어도 그것을 가리키는 어떤 것도 바꿀 필요가 없습니다.

**이 파일들을 손으로 작성할 필요는 없습니다.** 저장소가 [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap)에 전체 왕복 과정을 위한 스크립트를 제공합니다. `png_to_pixelmap.py`는 PNG 하나를 맵으로 바꾸고, `convert_pack.py`는 팩이 가진 모든 텍스처에 대해 이를 수행하며, `verify_pack.py`는 변환된 팩의 맵을 그려 원래 PNG와 비교하므로, 원본을 치워 두기 전에 변환을 믿을 수 있는지 확인할 수 있습니다.

### 알아 둘 함정

*모델, 블록 상태, 텍스처*

**바닐라 모델 이름만 지정한 블록 상태는 바닐라의 텍스처까지 상속합니다.** `normal_torch`, `ladder`, `wooden_door_*`, `wheat_stage*`는 모두 자체 텍스처를 가지고 있으므로, 이 중 하나를 가리키는 블록은 블록 상태에 무엇을 쓰든 바닐라의 모습이 됩니다. `cube_all`, `cross`, `block/crop` 같은 부모 모델은 텍스처를 블록 상태에서 가져오므로 문제가 없으며, [문, 다락문, 울타리 문](#문-다락문-울타리-문)에 나열된 문, 다락문, 게이트 부모 모델도 마찬가지입니다.

**`forge_marker: 1`은 멀티파트를 지원하지 않습니다.** 덩굴 블록 상태는 텍스처를 전달하지 않고 모델에 포함시킨 일반 바닐라 멀티파트여야 합니다.

**이름은 언어 파일에서 오며, 블록에는 이름이 두 개 필요합니다.** 블록이나 아이템은 `lang/en_us.lang`에서 이름을 주기 전까지 원시 키로 표시됩니다. 손에 들고 설치하는 아이템의 키는 블록의 레지스트리 이름 뒤에 변형이 붙은 `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`이며, 대부분의 팩이 기억하는 것은 이쪽입니다. 블록 자체의 키는 레지스트리 이름만 쓴 `tile.mypack:ruby_ore.name=Ruby Ore`이며, 설치된 블록에 이름을 묻는 모든 것이 이를 읽습니다. 컨테이너 화면의 제목 표시줄도 여기에 포함됩니다. 둘 다 작성하세요. 그렇지 않으면 손에 든 아이템은 제대로 읽히는데 그 아이템이 여는 화면의 제목은 비어 있게 됩니다.

**변형이 하나인 유형은 이름을 두 번 짓습니다.** 변형이 여러 개일 수 있는 블록은 위에서처럼 레지스트리 이름만으로 키를 구성합니다. 메타데이터 전체를 모양에 쓰는 블록은 그 뒤에 변형 이름이 붙으므로, `blocks/my_door.json`에 정의되고 변형이 `my_door` 하나인 문은 `tile.mypack:my_door.my_door.name=My Door`입니다. 이는 `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling`, `vine`에 해당합니다. 문과 현수막처럼 이런 유형이 자체 아이템을 가지는 경우, `tile.`이 아니라 `item.` 아래에서 같은 키가 한 번 더 필요합니다.

## 바닐라가 블록을 제대로 처리하게 하기

*블록과 아이템*

바닐라는 십여 곳에서 자체 블록을 동일성으로 확인하므로, 당연히 작동해야 할 팩 블록이 작동하지 않는 일이 많습니다. 키 두 개로 해결됩니다.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`**는 블록이 지원하는 Forge 식물 유형을 나열하므로, 묘목, 작물, 꽃을 그 위에 심을 수 있습니다.

**`behavesAs`**는 바닐라가 블록을 자체 블록 중 하나처럼 취급하게 합니다.

| 값        | 설명                                                                                      |
| --------- | ----------------------------------------------------------------------------------------- |
| `till`    | 괭이로 농지로 바꿀 수 있습니다                                                            |
| `path`    | 삽으로 흙길로 바꿀 수 있습니다                                                            |
| `bush`    | 꽃, 풀, 묘목을 흙처럼 그 위에 심을 수 있고 유지됩니다. `plantTypes`의 `plains`와 같습니다 |
| `animals` | 풀 위에서처럼 밝은 곳에서 동물이 스폰합니다                                               |

### 스폰과 날씨 차단

블록은 주변의 몹 스폰을 막거나, 주변 땅에 날씨가 닿지 않게 하거나, 둘 다 할 수 있습니다.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`**는 블록을 중심으로 한 정육면체 범위에서 자연 스폰을 막습니다. 범위는 위와 아래를 포함해 모든 방향으로 `radius` 블록입니다. 스포너, 스폰 알, 명령어, 번식은 그대로 작동합니다. 블록을 놓는 순간 적용되고, 부수면 멈춥니다.

| 키         | 값                          | 기본값    | 역할                                                                                         |
| ---------- | --------------------------- | --------- | -------------------------------------------------------------------------------------------- |
| `radius`   | 1~128                       | 32        | 블록이 닿는 거리                                                                             |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | 막을 몹: 몬스터, 그 밖의 몹, 또는 둘 다                                                      |
| `entities` | 엔티티 ID 목록              | 없음      | 이것들만 막으며, 여전히 `mobs` 안에서만 적용됩니다. 알 수 없는 ID는 로그에 남기고 제외합니다 |

**`blocksWeather`**는 `radius` 블록 안의 모든 기둥에서 높이와 상관없이 비와 눈을 막습니다. 그곳에는 계절 눈을 포함해 눈이 쌓이지 않고, 물은 얼지 않으며, 가마솥은 차지 않고, 번개도 치지 않습니다. RDPL을 쓰는 플레이어에게는 그곳에 내리는 비와 눈이 보이지 않고 빗소리도 들리지 않습니다. 이미 땅에 쌓인 눈은 계속 녹습니다. 자체 날씨 렌더러가 있는 차원은 그곳에도 비를 그립니다.

| 키       | 값    | 기본값 | 역할                |
| -------- | ----- | ------ | ------------------- |
| `radius` | 1~128 | 32     | 가로로 닿는 블록 수 |

[목차](../../HOWTO.md#한국어) · [← 이전](02-how-packs-work.md) · [다음 →](03-blocks-and-items-2.md)
