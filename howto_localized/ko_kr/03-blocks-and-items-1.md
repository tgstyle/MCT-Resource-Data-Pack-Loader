[목차](../../HOWTO.md#한국어) · [← 이전](02-how-packs-work.md) · [다음 →](03-blocks-and-items-2.md)

# 블록과 아이템

## 블록

*블록과 아이템*

`<namespace>/blocks/*.json`

`variants` 안의 각 키가 블록이며 팩의 네임스페이스로 등록됩니다. `ruby_ore`와 `deep_ruby_ore`를 담은 파일은 `mypack:ruby_ore`와 `mypack:deep_ruby_ore`를 등록하며, 파일이 `variants` 밖에 쓰는 모든 설정을 공유합니다. 파일 자체의 이름은 묶음일 뿐입니다.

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

### 유형

*블록*

| 유형         | 얻는 것                                                                                                                                                                                                        |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | 평범한 블록. `type`이 없을 때 쓰입니다                                                                                                                                                                         |
| `ore`        | 자기 자신이 아닌 것을 드롭하며, 행운과 섬세한 손길을 적용합니다                                                                                                                                                |
| `falling`    | 모래나 자갈처럼 떨어집니다                                                                                                                                                                                     |
| `slab`       | 아래, 위, 이중 반 블록이 있으며 손에 든 두 개가 합쳐집니다                                                                                                                                                     |
| `stairs`     | 모서리와 경사를 알아서 처리합니다                                                                                                                                                                              |
| `fence`      | 이웃한 울타리와, 다른 모드의 울타리와도 연결됩니다                                                                                                                                                             |
| `pane`       | 유리판처럼 연결됩니다                                                                                                                                                                                          |
| `wall`       | 조약돌 담처럼 연결되며 기둥 모양이 있습니다                                                                                                                                                                    |
| `door`       | 블록 두 개 높이이며, 손으로 열고 레드스톤에 반응합니다                                                                                                                                                         |
| `trapdoor`   | 블록의 위나 아래에 달린 경첩 달린 문짝으로, 손이나 레드스톤으로 엽니다                                                                                                                                         |
| `fence_gate` | 울타리 줄에 놓이는 문으로, 손이나 레드스톤으로 열며 담에 닿는 곳에서는 낮아집니다                                                                                                                              |
| `banner`     | 기둥이나 벽에 걸리는 현수막으로, 서 있는 회전이 열여섯 가지이며 직접 만든 무늬를 담습니다                                                                                                                      |
| `ladder`     | 오를 수 있으며 벽에 붙여 설치합니다                                                                                                                                                                            |
| `torch`      | 벽과 바닥에 설치할 수 있고 파티클이 있습니다. 변형의 `light`를 적힌 그대로 내므로 `0`인 횃불은 빛을 내지 않습니다                                                                                              |
| `portway`    | 사용한 플레이어의 지점 목록에 자신을 추가하고, 그중 어디로든 이동하는 메뉴를 엽니다. 제한, 비용, 게이트를 정할 수 있습니다. 높이는 1칸이나 2칸이고 플레이어를 향하게 할 수도 있습니다. 블록 엔티티가 있습니다  |
| `bell`       | 게임의 마을에 있는 것과 같은 종으로, 옆면을 사용하거나 레드스톤이나 발사체가 맞으면 울리고, 틀 안에서 흔들리며, 근처의 습격자를 발광하게 합니다. 블록 상태가 방향과 매달린 방식을 담습니다                     |
| `log`        | 설치한 면을 향해 회전하며, 나무 베기와 Blast Plaster가 줄기로 취급하도록 `minecraft:logs` 태그를 가집니다                                                                                                      |
| `pillar`     | `log`처럼 설치한 면을 향해 회전하지만 `minecraft:logs` 태그는 갖지 않으므로, 나무 베기와 Blast Plaster가 건드리지 않습니다                                                                                     |
| `carpet`     | 블록 높이의 16분의 1인 얇은 층으로, 바닐라 카펫과 같습니다. 공중에는 놓을 수 없고, 아래 블록이 사라지면 부서지며 아이템을 떨어뜨립니다                                                                         |
| `leaves`     | 썩고, 가위로 깎이고, 색조가 입혀지고, 묘목을 드롭하며, `minecraft:leaves` 태그를 가집니다. `opaque`로 두면 빠른 그래픽의 잎처럼 불투명하게 그려지며, 속이 비쳐 보이게 하려면 `"opaque": false`로 설정하세요    |
| `sapling`    | 나무나 여러분의 구조물 중 하나로 자랍니다                                                                                                                                                                      |
| `crop`       | 단계를 거쳐 자라고, 씨앗과 수확물 아이템을 드롭하며, 파일에 빠진 쪽은 밀 씨앗과 밀이 됩니다. `tall`을 쓰면 여러 블록 높이가 됩니다                                                                             |
| `flower`     | 흙 위에 서 있는 한 블록짜리 식물. `tall`을 쓰면 여러 블록 높이가 되며 통째로 설치됩니다                                                                                                                        |
| `cane`       | 사탕수수나 선인장처럼 기둥 모양으로 위로 자랍니다                                                                                                                                                              |
| `vine`       | 블록의 옆면에 기어오르며 매달립니다. `growth`가 있으면 `maxHeight`까지 아래로 자라고 `spread`가 있으면 옆으로 이웃한 벽까지 뻗으며, 없으면 설치된 그대로 있습니다                                              |
| `portal`     | 걸어 들어온 것을 다른 차원으로 보냅니다                                                                                                                                                                        |
| `container`  | 플레이어가 열 수 있는 인벤토리를 가지며 크기는 자유롭고, 처음 열릴 때 전리품 테이블로 스스로 채울 수 있습니다. 팩이 요청하는 대로 일반 블록이나 상자처럼 그려집니다. `container` 객체가 없으면 9칸 세 줄입니다 |

### 파일 키

*블록*

| 키                              | 필수                                       | 값                                                | 기본값                                                                                      | 설명                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | ------------------------------------------ | ------------------------------------------------- | ------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | 예, 단 `compressable`에 `of`가 있으면 아님 | 변형 이름에서 변형으로 가는 객체                  |                                                                                             | 항목마다 블록 하나. 키가 레지스트리 이름이며 블록 상태, 모델, 텍스처, 언어 키의 이름도 정합니다                                                                                                                                                                                                                                                                                                                   |
| `type`                          | 아니요                                     | 위 유형 중 하나                                   | `basic`                                                                                     | 블록이 취하는 모양                                                                                                                                                                                                                                                                                                                                                                                                |
| `material`                      | 아니요                                     | [블록 재질](11-reference.md#값-목록) 중 하나      | `rock`; `banner`: `wood`                                                                    | 블록이 1.12.2에서 그 재질이 하던 대로 동작합니다. 손으로 부쉈을 때 무언가 드롭하는지, 피스톤이 어떻게 다루는지, 용암이 불을 붙이는지, 흐르는 액체가 쓸어 가는지, 설치한 블록이 대체하는지가 그에 해당합니다. `log`는 항상 `wood`, `leaves`는 항상 `leaves`, `vine`은 `vine`, `torch`나 `ladder`는 `circuits`, `crop`은 `plants`이고, `stairs`와 `wall`은 `modelBlock`처럼 동작합니다                              |
| `soundType`                     | 아니요                                     | [소리 유형](11-reference.md#값-목록) 중 하나      | `stone`, `log`는 `wood`, `leaves`와 `crop`은 `plant`, `stairs`와 `wall`은 `modelBlock`의 것 | 발걸음, 부수기, 설치 소리                                                                                                                                                                                                                                                                                                                                                                                         |
| `mapColor`                      | 아니요                                     | [지도 색상](11-reference.md#값-목록) 중 하나      | 재질에서                                                                                    | 지도에서 보이는 모습                                                                                                                                                                                                                                                                                                                                                                                              |
| `harvestTool`                   | 아니요                                     | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`        | `pickaxe`                                                                                   | 어떤 도구로 수확하는지이며 게임의 `mineable` 태그에 대신 기록됩니다. `sword`는 팩 자체의 `sword` 도구가 캐는 `resourcedatapackloader:mineable/sword`에 들어갑니다. 드롭에는 도구가 필요한 재질에서만 의미가 있습니다. 1.12.2와 마찬가지로 곡괭이는 `rock`, `iron`, `anvil`도 최고 속도로 캐고, 도끼는 `wood`, `plants`, `vine`을 최고 속도로 캡니다. `shears` 같은 다른 이름은 로그에 남기고 제외합니다           |
| `harvestToolLevel`              | 아니요                                     | 0~4                                               | `0`                                                                                         | 0 나무, 1 돌, 2 철, 3 다이아몬드, 4 네더라이트이며 `needs_*_tool` 태그에 대신 기록됩니다. `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab`, `wall` 블록은 이를 무시하고 1.12.2처럼 변형의 `harvestLevel`을 따릅니다                                                                                                                                                               |
| `silkHarvest`                   | 아니요                                     | 불리언                                            | `true`                                                                                      | `true`이면 섬세한 손길이 블록 자체를 돌려줍니다. `false`이면 돌려주지 않고, 섬세한 손길 없이 부쉈을 때처럼 블록이 드롭됩니다                                                                                                                                                                                                                                                                                      |
| `opensWith`                     | 아니요                                     | 아이템 id                                         | 없음                                                                                        | 블록을 잠금 상자로 만듭니다. 부수면 블록 자체를 드롭하고, 지정한 아이템으로 우클릭하면 하나를 소모하고 블록의 부서지는 소리를 내며 변형의 `drops` 목록을 지급하고 블록을 제거합니다. 다른 클릭은 언어 파일의 액션바 문구 `block.<pack>.<block>.locked`를 보여 줍니다                                                                                                                                              |
| `openSound`                     | 아니요                                     | 소리 이름                                         | 부서지는 소리                                                                               | 잠금 상자가 열릴 때 부서지는 소리 대신 내는 소리입니다. 1.12.2 이름도 여전히 읽으며, [소리 이름](11-reference.md#값-목록)을 참고하세요                                                                                                                                                                                                                                                                            |
| `expDrop`                       | 아니요                                     | `min`과 `max`가 있는 객체                         | 없음                                                                                        | 플레이어가 블록을 부수거나 경험치를 모으는 팩 몹이 파낼 때 드롭하는 경험치입니다. 피스톤, 물, 폭발은 드롭하지 않습니다. 섬세한 손길은 `silkHarvest`가 `true`일 때만 이를 없앱니다                                                                                                                                                                                                                                 |
| `creativeTab`                   | 아니요                                     | 탭 이름                                           | 없음                                                                                        | 나타나는 탭이며 [크리에이티브 탭](03-blocks-and-items-2.md#크리에이티브-탭)을 참고하세요                                                                                                                                                                                                                                                                                                                          |
| `renderLayer`                   | 아니요                                     | `solid`, `cutout`, `cutout_mipped`, `translucent` | 유형에 맞게                                                                                 | 그려지는 방식. 기본값은 `pane`과 `leaves`는 `cutout_mipped`, `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor`, `bell`은 `cutout`, `portal`은 `translucent`, 그 밖에는 `solid`입니다(`opaque`가 false이면 `cutout`). 직접 넣은 모델에도 적용되며, 지정한 값이 우선합니다                                                                                                         |
| `opaque`                        | 아니요                                     | 불리언                                            | `true`                                                                                      | `true`이면 시선과 빛을 완전히 막습니다. `false`이면 막지 않습니다. 상자 모델을 쓰는 컨테이너는 기본값이 `false`입니다. `sapling`, `flower`, `crop`, `cane`, `vine`의 기본값도 `false`입니다                                                                                                                                                                                                                       |
| `fullCube`                      | 아니요                                     | 불리언                                            | `opaque`와 같음                                                                             | `true`이면 자기 공간을 가득 채웁니다. `false`이면 채우지 않습니다                                                                                                                                                                                                                                                                                                                                                 |
| `lightOpacity`                  | 아니요                                     | 0~255                                             | 불투명하면 `255`, 아니면 `0`                                                                | 빛을 얼마나 흡수하는지: 15 이상이면 모두 막고 `0`이면 햇빛이 그대로 통과합니다. `slab`은 게임 자체의 값을 유지하고, 상자 모델 컨테이너는 빛을 통과시킵니다                                                                                                                                                                                                                                                        |
| `slipperiness`                  | 아니요                                     | 소수                                              | `0.6`                                                                                       | 얼음은 `0.98`입니다                                                                                                                                                                                                                                                                                                                                                                                               |
| `flammability`                  | 아니요                                     | 정수                                              | `0`                                                                                         | 불이 얼마나 쉽게 태우는지                                                                                                                                                                                                                                                                                                                                                                                         |
| `fireSpread`                    | 아니요                                     | 정수                                              | `0`                                                                                         | 불이 그 블록에서 얼마나 쉽게 번지는지                                                                                                                                                                                                                                                                                                                                                                             |
| `enchantPower`                  | 아니요                                     | 0~15                                              | `0`                                                                                         | 이 블록이 마법 부여대 둘레 고리에 놓일 때 마법 부여대의 힘에 더해지는 값입니다. 책장과 같은 방식입니다. 책장은 `1`이며, 마법 부여대는 모두 합해 최대 15의 힘까지만 읽습니다.                                                                                                                                                                                                                                      |
| `explosionResistanceDivisor`    | 아니요                                     | 소수                                              | `1.0`                                                                                       | 폭발에 대한 각 변형의 `resistance`를 나눕니다                                                                                                                                                                                                                                                                                                                                                                     |
| `modelBlock`                    | 아니요                                     | 블록 이름                                         | `minecraft:stone`                                                                           | 자체 텍스처나 모델이 없을 때 모델을 빌려 오는 블록                                                                                                                                                                                                                                                                                                                                                                |
| `itemModel`                     | 아니요                                     | `state`, `item`                                   | `state`                                                                                     | `state`는 블록 상태를 따르고, `item`은 자체 파일 `models/item/<name>.json`을 찾습니다                                                                                                                                                                                                                                                                                                                             |
| `tint`                          | 아니요                                     | `biome`, `none`, 또는 16진수 색                   | 없음                                                                                        | 표시하려면 모델에 `tintindex`가 필요합니다                                                                                                                                                                                                                                                                                                                                                                        |
| `plantTypes`                    | 아니요                                     | [식물 유형](11-reference.md#값-목록) 목록         | 없음                                                                                        | 그 위에 심을 수 있는 것                                                                                                                                                                                                                                                                                                                                                                                           |
| `needsOxygen`                   | 아니요                                     | `true`, `false`                                   | `true`                                                                                      | 기본값은 true이며, false로 하면 산소가 없는 Ad Astra 행성에서도 이 블록이 사라지지 않음                                                                                                                                                                                                                                                                                                                           |
| `behavesAs`                     | 아니요                                     | `till`, `path`, `bush`, `animals` 목록            | 없음                                                                                        | 따라 할 바닐라 동작                                                                                                                                                                                                                                                                                                                                                                                               |
| `blocksSpawns`                  | 아니요                                     | `radius`, `mobs`, `entities`를 가진 객체          | 없음                                                                                        | 이 블록에서 `radius` 안의 자연 몹 스폰을 막습니다. [스폰과 날씨 차단](#스폰과-날씨-차단) 참고                                                                                                                                                                                                                                                                                                                     |
| `blocksWeather`                 | 아니요                                     | `radius`를 가진 객체                              | 없음                                                                                        | 이 블록에서 `radius` 안에 있는 기둥의 비와 눈을 막습니다. [스폰과 날씨 차단](#스폰과-날씨-차단) 참고                                                                                                                                                                                                                                                                                                              |
| `bounds`                        | 아니요                                     | 0~1 사이 숫자 여섯 개의 목록                      | 전체 블록                                                                                   | 조준할 때 보이는 윤곽선이며 `[x1, y1, z1, x2, y2, z2]` 형식입니다. `collision`이 따로 정하지 않는 한 충돌 상자도 같습니다                                                                                                                                                                                                                                                                                         |
| `collision`                     | 아니요                                     | `false`, 또는 0~1 사이 숫자 여섯 개의 목록        | 블록의 값                                                                                   | 엔티티가 부딪히고 그 위에 서는 상자이며 `[x1, y1, z1, x2, y2, z2]` 형식입니다. `false`이면 엔티티가 그대로 통과합니다. 올바르지 않은 상자나 값은 로그에 남고 무시됩니다.                                                                                                                                                                                                                                          |
| `speedFactor`                   | 아니요                                     | 0 이상의 숫자                                     | `1`                                                                                         | 엔티티가 블록 위에 있는 매 틱마다 속도에 이 값을 곱합니다. `1`보다 작으면 느려지고 `1`보다 크면 빨라집니다.                                                                                                                                                                                                                                                                                                       |
| `jumpFactor`                    | 아니요                                     | 0 이상의 숫자                                     | `1`                                                                                         | 이 블록에서 뛰어내리는 몹이나 플레이어의 점프에 곱해집니다. `0`이면 점프가 멈춥니다.                                                                                                                                                                                                                                                                                                                              |
| `requires`                      | 아니요                                     | 모드 id 또는 팩 네임스페이스 목록                 | 없음                                                                                        | 모두 있지 않으면 파일을 건너뜁니다                                                                                                                                                                                                                                                                                                                                                                                |
| `particle`                      | 횃불만                                     | `none`, `flame`, `colored`                        | `flame`                                                                                     | 횃불 위의 파티클                                                                                                                                                                                                                                                                                                                                                                                                  |
| `particleColor`                 | 횃불만                                     | 16진수 색                                         | `FFFFFF`                                                                                    | `particle`이 `colored`일 때 쓰입니다                                                                                                                                                                                                                                                                                                                                                                              |
| `smoke`                         | 횃불만                                     | 불리언                                            | `true`                                                                                      | `true`이면 연기를 냅니다. `false`이면 내지 않습니다                                                                                                                                                                                                                                                                                                                                                               |
| `leafSapling`                   | 잎만                                       | 블록 이름                                         | 없음                                                                                        | 드롭하는 묘목                                                                                                                                                                                                                                                                                                                                                                                                     |
| `leafSaplingChance`             | 잎만                                       | 정수                                              | `5`                                                                                         | 잎을 부쉈을 때 묘목이 드롭할 확률(퍼센트, 0~100). 높을수록 더 자주 드롭하며, 행운 레벨마다 2가 더해집니다                                                                                                                                                                                                                                                                                                         |
| `seed`                          | 작물만                                     | 아이템 이름                                       | `minecraft:wheat_seeds`                                                                     | 심는 아이템이며 덜 익은 작물이 드롭하는 것                                                                                                                                                                                                                                                                                                                                                                        |
| `produce`                       | 작물만                                     | 아이템 이름                                       | `minecraft:wheat`                                                                           | 수확하면 얻는 것                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxAge`                        | 작물만                                     | 정수                                              | `7`                                                                                         | 성장 단계 수                                                                                                                                                                                                                                                                                                                                                                                                      |
| `growth`                        | 식물만                                     | 객체                                              | 없음                                                                                        | [성장](#성장)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                                        |
| `tall`                          | 작물, 꽃                                   | 객체                                              | 없음                                                                                        | 여러 블록 높이가 됩니다. [키 큰 식물](#키-큰-식물) 참고                                                                                                                                                                                                                                                                                                                                                           |
| `sapling`                       | 묘목만                                     | 객체                                              | 없음                                                                                        | [묘목](#묘목)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                                        |
| `portal`                        | 포털만                                     | 객체                                              | 없음                                                                                        | [포털과 게이트](06-the-world-1.md#포털과-게이트)를 참고하세요                                                                                                                                                                                                                                                                                                                                                     |
| `container`                     | 컨테이너만                                 | 객체                                              | 없음                                                                                        | [컨테이너](#컨테이너)를 참고하세요                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`                       | 포트웨이 전용                              | 객체                                              | 없음                                                                                        | [포트웨이](#포트웨이) 참고                                                                                                                                                                                                                                                                                                                                                                                        |
| `bell`                          | 종만                                       | 객체                                              | 없음                                                                                        | [종](#종)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                                            |
| `tagged`                        | 아니요                                     | `true` 또는 `false`                               | `true`                                                                                      | `log` 전용입니다. `false`면 블록이 `minecraft:logs` 태그에 들어가지 않으며, `pillar`가 바로 이렇게 동작합니다                                                                                                                                                                                                                                                                                                     |
| `weight`                        | 아니요                                     | 0 이상의 숫자                                     | 없음                                                                                        | 블록 아이템이 들고 다니는 무게. 무게 파일의 단위로 표시합니다. 모든 무게 파일 항목보다 우선합니다. [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게) 참고                                                                                                                                                                                                                                                  |
| `contactDamage`                 | 아니요                                     | 객체                                              | 없음                                                                                        | 바닐라 마그마 블록처럼 블록 위에 선 생물에게 피해를 줍니다. `damageType`(`hot_floor`) 종류의 피해를 `every` 틱(`20`, 최소 1)마다 `amount`만큼(`1.0`, 0 이상) 줍니다. 유체는 대신 `creatures` 키를 씁니다.                                                                                                                                                                                                         |
| `contactDamage.skipsFireImmune` | 아니요                                     | 불리언                                            | `true`                                                                                      | `true`면 화염 면역 생물은 피해를 입지 않습니다. `false`면 면역이어도 피해를 입습니다.                                                                                                                                                                                                                                                                                                                             |
| `contactDamage.sneakSafe`       | 아니요                                     | 불리언                                            | `false`                                                                                     | `true`면 웅크린 플레이어는 피해를 입지 않습니다. `false`면 웅크려도 피해를 입습니다.                                                                                                                                                                                                                                                                                                                              |
| `randomTick`                    | 아니요                                     | 객체                                              | 없음                                                                                        | 블록이 자신의 무작위 틱에서 다른 블록으로 바뀝니다. `becomes`는 바뀔 블록 상태(필수), `chance`는 무작위 틱마다의 확률(`0`~`1`, 기본값 `1`), `sound`는 바뀔 때 블록에서 나는 소리(기본값 없음)입니다. 월드의 `randomTickSpeed`가 0보다 커야 합니다. 일반 블록과 이를 바탕으로 한 유형에 적용되며, 식물, 유체 및 자체 틱이 있는 다른 유형에는 적용되지 않습니다. `spreadsOnto`가 있는 블록은 이전처럼 계속 퍼집니다 |
| `detector`                      | 아니요                                     | 이름, 예: `gate_sensor`                           | 없음                                                                                        | 블록이 레드스톤 변화를 알리게 합니다. 레드스톤 전력이 닿거나 떠날 때 켜지고 꺼지는 `powered` 블록 상태를 얻고, `detector_change` 이벤트를 발생시킵니다. `basic`, `ore`, `container` 블록에만 동작합니다. 그렇지 않으면 RDPL이 오류를 기록하고 `detector`를 무시합니다                                                                                                                                             |
| `detectorOnPlace`               | 아니요                                     | 불리언                                            | `false`                                                                                     | `detector`가 있을 때만 적용됩니다. `true`: 블록을 놓을 때도 전력 여부와 관계없이 `detector_change`를 발생시킵니다. `false`: 나중에 전력이 바뀔 때만 발생시킵니다                                                                                                                                                                                                                                                  |

`detector`가 있는 블록은 레드스톤 변화를 스크립트에 알립니다. 이는 [`detector_change` 이벤트](09-control-1.md#스크립트-이벤트)로 전달됩니다. `powered` 상태는 월드와 함께 저장되므로 재시작해도 잃지 않습니다. 두 상태 모두 블록스테이트 파일이 이미 지정한 변형으로 그려지고 모델도 같으므로, 블록스테이트에 `powered` 변형이 필요하지 않습니다. `detectorOnPlace`가 `true`가 아니면, 전력이 있는 곳 옆에 놓인 감지기는 이벤트를 발생시키지 않고 powered 상태로 기록합니다. 이미 놓인 블록에 `detector`를 추가하면 전력이 없는 상태로 불러오며, 다음 이웃 업데이트 때 알립니다. 팩에서 `detector`를 제거하면 모든 감지기를 `powered` 상태 없이 일반 블록으로 불러옵니다.

### 압축 레이어

*블록*

`compressable`은 블록 파일의 첫 번째 변형 위에 레이어를 쌓습니다. 그 변형이 레이어 0이 되며, 파일마다 한 세트만 만들어집니다. 레이어 n은 자체 블록 `<name>_compressed_<n>`이 되며, n은 1~20입니다. 경도와 폭발 저항은 레이어마다 올라가고, 각 레이어는 자기 자신을 드롭하며, 도구와 소리는 기반 블록에서 가져옵니다.

각 레이어에는 아이템과 블록 태그 `c:compressed/<name>/<n>x`도 붙고, 한 단계 아래 레이어보다 어둡고 테두리가 커지는 텍스처를 씁니다. 불에 타는 기반 블록이라면 각 레이어의 연소 시간은 바로 아래 레이어의 10배입니다. 연소 시간은 2147483647에서 멈춥니다.

`container` 블록이나 `detector`가 있는 블록은 기반이 될 수 없습니다. 레이어는 둘 중 어느 것도 없는 일반 블록이기 때문입니다. RDPL은 오류를 기록하고 해당 블록에 대해 레이어를 만들지 않습니다.

블록이 없는 파일은 대신 `item`으로 아이템을 압축할 수 있습니다. 이때 레이어 0은 RDPL이 만드는 블록 `<name>_compressed_0`이 되며, 아이템 아홉 개로 만들 수 있고 다시 아홉 개로 되돌릴 수 있습니다. 텍스처는 아이템 자체의 텍스처를 아이템 색 배경 위에 어둡게 그린 것입니다. Additional Compression과 마찬가지로 레이어 0은 경도 6이며, 연소 시간은 아이템 하나의 10배이고, 태그는 레이어 0에서 `1x`부터 시작합니다.

레이어를 직접 그리려면, RDPL이 그렸을 자리에 PNG를 넣으면 됩니다: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`. 여기서 `<namespace>`는 파일의 네임스페이스이고 `<n>`은 레이어 번호입니다. RDPL은 팩에 들어 있지 않은 레이어만 그리므로, 레이어 하나 또는 전부를 바꿀 수 있습니다. RDPL의 어둡게 하는 처리와 테두리는 그대로 두고 다른 그림에서 시작하고 싶다면, 대신 파일에 `texture`를 주세요. 그러면 모든 레이어가 그것으로 만들어집니다.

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| 키        | 필수                            | 값                                | 기본값             | 설명                                                                                                                                                                                                                                                                                                     |
| --------- | ------------------------------- | --------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | 예                              | 1~20                              |                    | 레이어 0 위에 만들 레이어 수입니다. 나중에 줄여도 설치된 블록은 유지되며, 제거된 레이어의 ID는 남은 가장 높은 레이어로 읽힙니다                                                                                                                                                                          |
| `of`      | `variants`와 `item`이 없을 때만 | `id`(예: `minecraft:cobblestone`) | 없음               | `variants`가 없는 파일에서 압축할 블록입니다. 다른 모드의 블록, 바닐라 블록 또는 팩이 정의한 블록을 지정합니다                                                                                                                                                                                           |
| `item`    | `variants`와 `of`가 없을 때만   | `id`(예: `minecraft:flint`)       | 없음               | `variants`가 없는 파일에서 압축할 아이템입니다. 다른 모드의 아이템이나 바닐라 아이템을 지정합니다. 레이어 0은 이 아이템 아홉 개로 만들어지는 RDPL 블록입니다                                                                                                                                             |
| `texture` | 아니요                          | 텍스처 경로                       | 기반 모델의 텍스처 | 레이어를 만드는 기반 텍스처입니다. RDPL이 기반 모델이나 아이템 모델에서 읽는 텍스처 대신 사용합니다                                                                                                                                                                                                      |
| `recipes` | 아니요                          | 불리언                            | `true`             | `true`이면 레시피 `<name>_compress_<n>`과 `<name>_decompress_<n>`을 추가합니다. 레이어 n-1 아홉 개를 3x3으로 배치하면 레이어 n 하나가 되고, 그 반대도 됩니다. `item`의 경우 `_compress_0`과 `_decompress_0`은 아이템 아홉 개를 레이어 0으로 바꾸고 그 반대도 합니다. `false`이면 둘 다 추가하지 않습니다 |

### 변형 키

*블록*

| 키              | 필수   | 값                                   | 기본값           | 설명                                                                                                                                                                                    |
| --------------- | ------ | ------------------------------------ | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | 아니요 | 소수                                 | `1.0`            | 부수는 데 걸리는 시간. 흑요석은 `50`이고 `-1`은 부술 수 없음입니다                                                                                                                      |
| `resistance`    | 아니요 | 소수                                 | `5.0`            | 1.12.2가 읽는 방식의 폭발 저항: 블록은 수치의 5분의 3을 유지하므로 `10`이면 돌의 `6`이 됩니다                                                                                           |
| `light`         | 아니요 | 0~15                                 | `0`              | 방출하는 빛                                                                                                                                                                             |
| `harvestLevel`  | 아니요 | 0~4                                  | `0`              | `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab`, `wall` 블록의 도구 등급이며 파일의 `harvestToolLevel` 대신 쓰입니다. 다른 유형은 파일의 값을 따릅니다 |
| `rarity`        | 아니요 | `common`, `uncommon`, `rare`, `epic` | `common`         | 툴팁의 이름 색                                                                                                                                                                          |
| `maxSize`       | 아니요 | 1~64                                 | `64`             | 스택 크기                                                                                                                                                                               |
| `tags`          | 아니요 | 태그 id 목록                         | 없음             | 이 변형이 기록되는 블록 태그와 아이템 태그이며, 1.20.1의 `forge:ores/ruby`나 1.21.1의 `c:ores/ruby` 같은 것입니다. 태그 파일은 자동으로 생성됩니다                                      |
| `drops`         | 아니요 | 드롭 목록                            | 자기 자신을 드롭 | 부수면 얻는 것                                                                                                                                                                          |
| `contactDamage` | 아니요 | 객체                                 | 파일의 것        | 이 변형에서 파일의 `contactDamage`를 대신합니다. `{ "amount": 0 }`으로 끌 수 있습니다.                                                                                                  |
| `container`     | 아니요 | `rows`와 `columns`가 있는 객체       | 파일의 값        | 컨테이너 블록에서 이 변형만의 크기. [컨테이너](#컨테이너)를 참고하세요                                                                                                                  |
| `portal`        | 포털만 | 객체                                 | 파일의 것        | 파일의 포털 대신 쓰는 이 변형 자체의 포털이며, [포털과 게이트](06-the-world-1.md#포털과-게이트)와 같은 방식으로 적습니다. 파일에는 여전히 자체 포털이 하나 필요합니다                   |

**이름은 영구적입니다.** 변형의 키는 그것을 담은 모든 저장된 월드에 기록됩니다. 나중에 이름을 바꾸면 [레지스트리 이름 변경](02-how-packs-work.md#레지스트리-이름-변경)으로 옛 이름을 새 이름에 대응시키지 않는 한 설치된 블록이 공기로 바뀝니다. 파일은 변형을 원하는 만큼 담을 수 있으며, 각각이 별개의 블록이고, 1.12.2 팩의 `meta` 키는 로그에 메모를 남기고 무시됩니다.

### 드롭

*블록*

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

| 키            | 필수       | 값                    | 기본값                                | 설명                                                                                                                                                                                                                                              |
| ------------- | ---------- | --------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 둘 중 하나 | 블록 또는 아이템 이름 |                                       | 드롭되는 것                                                                                                                                                                                                                                       |
| `entity`      | 둘 중 하나 | 엔티티 이름           |                                       | 블록이 부서질 때 아이템 대신 내보내는 엔티티                                                                                                                                                                                                      |
| `amount`      | 아니요     | 정수 또는 범위        | `1`                                   | 개수                                                                                                                                                                                                                                              |
| `chance`      | 아니요     | 0~100                 | `100`, `guaranteed`가 `false`이면 `0` | 드롭이 아예 일어날 확률                                                                                                                                                                                                                           |
| `weight`      | 아니요     | 정수                  | `0`                                   | 0보다 크면 이 항목은 정확히 하나만 드롭하는 풀에 들어갑니다. 아래를 참고하세요                                                                                                                                                                    |
| `bonusChance` | 아니요     | 정수 목록             | 없음                                  | 행운 레벨마다 하나씩 퍼센트 확률을 적은 목록으로, 행운이 없는 경우부터 시작합니다. 각 값은 드롭이 같은 양만큼 한 번 더 나올 확률이며 `chance`와 같은 주사위로 굴리므로, 추가분은 최대 한 번입니다. 마지막 항목은 더 높은 행운 레벨에도 적용됩니다 |
| `guaranteed`  | 아니요     | 불리언                | `true`                                | `chance`의 예전 줄임 표기. `true`이면 `100`, `false`이면 `0`                                                                                                                                                                                      |

`weight`가 없는 항목은 각각 독립적으로 결정되므로, 항목이 셋인 블록은 셋 모두를 드롭할 수도, 아무것도 드롭하지 않을 수도 있습니다. 항목에 `weight`를 주면 더 이상 독립적이지 않게 되어 하나의 풀을 이루며, 블록이 부서질 때마다 풀에서 정확히 하나가 가중치 비율에 따라 선택됩니다. 위 예에서 다이아몬드와 에메랄드는 1 대 4의 비율로 한 풀을 공유하므로 둘 중 하나는 항상 나오고, 5번 중 4번은 에메랄드입니다. 루비와 석탄은 따로 결정되며 좀벌레는 또 별개입니다. 아이템과 엔티티는 풀이 따로 있으므로, 가중치가 붙은 아이템과 가중치가 붙은 엔티티는 서로 경쟁하지 않습니다.

`entity`를 지정한 항목은 블록이 있던 자리에서 엔티티를 임의의 방향을 보게 하여 내보내며, 몹에는 해당 지역 난이도에 맞는 일반 스폰 처리가 적용되어 원래 가졌을 장비와 효과를 갖고 나타납니다. `amount`는 몇 마리인지, `chance`는 얼마나 자주인지를 정하고, `weight`는 엔티티 풀에 넣습니다. 블록이 부서질 때 어떤 방식으로 부서졌든 일어나므로, 폭발이나 피스톤도 곡괭이와 똑같이 엔티티를 풀어 놓습니다. `bonusChance`와 행운은 엔티티에는 의미가 없어 무시됩니다.

`block`과 `entity`를 모두 지정한 드롭은 엔티티를 사용하며, 이 사실을 로그에 남깁니다.

드롭은 팩의 네임스페이스 아래 `loot_tables/blocks/<name>.json`이라는 생성된 전리품 테이블에 기록됩니다. 단, 팩이 그 경로에 자체 파일을 제공하면 블록은 팩의 파일을 사용하며 `drops`는 읽지 않습니다.

### 성장

*블록*

`crop`, `flower`, `cane`, `vine`용입니다.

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

| 키                | 필수   | 값                                  | 기본값         | 설명                                                                                                                                                                                                                                                                           |
| ----------------- | ------ | ----------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `produceCount`    | 아니요 | 정수, 또는 `{ "min": 0, "max": 2 }` | `1`            | 작물 전용입니다. 완전히 자란 작물이 수확할 때마다 작물 아이템을 몇 개 떨어뜨릴지 정합니다. 매번 굴려서 정합니다. `min`이 0이면 아무것도 떨어뜨리지 않을 수 있습니다. 씨앗은 그대로입니다. `tall`과 `produceFrom: all`을 함께 쓰면 익은 부분마다 이 값을 따로 굴립니다.         |
| `stages`          | 아니요 | 정수                                | `16`           | 다 자라기까지의 성장 단계 수. 덩굴은 무작위 틱 이 횟수 중 한 번 자라려고 시도합니다                                                                                                                                                                                            |
| `spread`          | 아니요 | 정수                                | `0`            | 덩굴 전용. `0` 또는 `1`이면 옆으로 퍼지기가 꺼집니다. 그보다 크면, 자신을 포함한 같은 덩굴이 옆으로 두 블록, 위아래로 한 블록 안에 이 수보다 적게 서 있는 동안에만 덩굴이 옆으로 한 블록 퍼집니다. 그래서 수가 클수록 더 빽빽하게 자랍니다. 다음 블록보다 멀리는 닿지 않습니다 |
| `maxHeight`       | 아니요 | 정수                                | `3`            | 사탕수수와 덩굴용. 기둥이 얼마나 높이 자라는지, 또는 덩굴이 얼마나 아래로 늘어지는지. `1`인 덩굴은 자라지도 퍼지지도 않습니다                                                                                                                                                  |
| `soil`            | 아니요 | 블록 이름 목록                      | 유형의 일반 값 | 그 위에 서는 것                                                                                                                                                                                                                                                                |
| `drop`            | 아니요 | 아이템 이름                         | 없음           | 사탕수수와 덩굴용. 부서질 때 드롭하는 것이며 꽃은 자기 자신을 드롭합니다                                                                                                                                                                                                       |
| `dropCount`       | 아니요 | 정수                                | `1`            | 사탕수수와 덩굴용. 몇 개인지                                                                                                                                                                                                                                                   |
| `needsSky`        | 아니요 | 불리언                              | `false`        | `true`이면 하늘이 보이는 곳에서만 자랍니다. `false`이면 하늘이 필요하지 않습니다                                                                                                                                                                                               |
| `needsWater`      | 아니요 | 불리언                              | `false`        | `true`이면 물 가까이에서만 자랍니다. `false`이면 물이 필요하지 않습니다                                                                                                                                                                                                        |
| `waterRange`      | 아니요 | 정수                                | `1`            | 그 물이 얼마나 멀리 있어도 되는지                                                                                                                                                                                                                                              |
| `damage`          | 아니요 | 불리언                              | `false`        | `true`이면 닿는 것에 피해를 줍니다. `false`이면 피해를 주지 않습니다                                                                                                                                                                                                           |
| `damageAmount`    | 아니요 | 소수, 반 칸 하트                    | `1.0`          | 피해량                                                                                                                                                                                                                                                                         |
| `breaksNeighbors` | 아니요 | 불리언                              | `false`        | `true`이면 선인장처럼 옆에 설치한 블록을 부숩니다. `false`이면 부수지 않습니다                                                                                                                                                                                                 |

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

**상자와 모양.** 어느 부분에도 충돌이 없습니다. 기본 블록은 첫 `rise` age까지는 바닐라 작물의 age별 상자를 그대로 쓰고 그 뒤에는 꽉 찬 블록이 되며, 부분은 사방을 2픽셀씩 안으로 줄인 꽉 찬 블록입니다. 부분에서 블록 선택을 하면 씨앗이, 꽃이면 기본 블록의 아이템이 나옵니다. 부분은 저마다 독립된 블록이며, 블록 상태와 모델은 [모델, 블록 상태, 텍스처](#모델-블록-상태-텍스처)에 나온 텍스처로 생성됩니다. 작물은 `age`별로 그리는 `<name>_part<n>_stage<age>`, 꽃은 `<name>_part<n>`이며, 둘 다 없으면 기본 블록의 텍스처를 씁니다. 줄기는 기본 블록과 가운데 부분에, 이삭은 맨 위에 그립니다.

### 확산

*블록*

`basic` 블록과 `ore` 블록용입니다. 퍼질 대상 블록을 지정한 블록은 풀이 흙으로 퍼지듯 동작합니다.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| 키            | 필수   | 값             | 기본값 | 설명                                                      |
| ------------- | ------ | -------------- | ------ | --------------------------------------------------------- |
| `spreadsOnto` | 아니요 | 블록 이름 목록 | 없음   | 퍼질 대상 블록. 첫 번째 블록은 되돌아갈 블록이기도 합니다 |

이 블록은 무작위 틱을 받으며 바닐라 잔디를 따릅니다. 위쪽 빛이 9 이상인 곳에서는 틱마다 네 번, 좌우 한 블록까지와 세 블록 아래부터 한 블록 위까지의 임의의 지점에 시도합니다. 그 지점이 나열된 블록이고, 그 지점 위의 빛이 4 이상이며, 그 위의 블록이 막는 빛이 2 이하이면 그 지점이 이 블록으로 바뀝니다. 위쪽 빛이 4 미만이고 그 위의 블록이 2를 넘는 빛을 막는 곳에서는 나열된 첫 번째 블록으로 되돌아갑니다. `minecraft:dirt`는 일반 흙만, `minecraft:coarse_dirt`는 거친 흙만 가리킵니다.

### 묘목

*블록*

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 작성합니다.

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

`structure`는 생성된 나무를 템플릿 중 하나로 대체하며, 생성기로는 만들 수 없는 것을 만드는 방법이고 블록에 달리 작성할 것은 없습니다. 대신 `structures` 아래에 여러 개를 지정하면 묘목이 자랄 때마다 그중 하나를 고르므로, 숲이 같은 나무만 반복되지 않습니다.

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| 키           | 필수   | 값               | 기본값                 | 설명                                                                                                                                                                                        |
| ------------ | ------ | ---------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | 아니요 | 블록 이름 목록   | 없음                   | 자랄 수 있는 땅                                                                                                                                                                             |
| `stages`     | 아니요 | 정수             | `2`                    | 나무가 되기까지의 성장 단계 수                                                                                                                                                              |
| `chance`     | 아니요 | 정수             | `7`                    | 무작위 틱마다 N분의 1                                                                                                                                                                       |
| `light`      | 아니요 | 0~15             | `9`                    | 필요한 빛 밝기                                                                                                                                                                              |
| `log`        | 아니요 | 블록 이름        | `minecraft:oak_log`    | 줄기 블록                                                                                                                                                                                   |
| `leaves`     | 아니요 | 블록 이름        | `minecraft:oak_leaves` | 잎 블록                                                                                                                                                                                     |
| `height`     | 아니요 | 정수             | `4`                    | 줄기 높이                                                                                                                                                                                   |
| `vines`      | 아니요 | 불리언           | `false`                | `true`이면 잎에서 덩굴을 늘어뜨립니다. `false`이면 늘어뜨리지 않습니다                                                                                                                      |
| `structure`  | 아니요 | `namespace:name` | 없음                   | 생성된 나무 대신 이 템플릿으로 자랍니다                                                                                                                                                     |
| `structures` | 아니요 | 목록             | 없음                   | 자랄 수 있는 템플릿 여러 개이며, 자랄 때마다 하나가 선택됩니다. 각 항목은 `{ "structure": "namespace:name", "weight": 3 }`이거나, 같은 확률이면 이름만 적습니다. `structure`보다 우선합니다 |

**나무 키우기.** 묘목에 `trees` 목록을 주면 나무를 한 덩어리로 떨어뜨리지 않습니다. 묘목 자체의 단계가 끝나면 나무를 시작해 몇 블록씩 자라게 하며, 여러분이 적은 최종 모양까지 키웁니다. 아래 키는 모두 선택 사항이고, `trees`가 없으면 그중 어떤 키도 읽히지 않으므로 묘목은 위에서 설명한 대로 동작합니다. `trees`가 있으면 `structure`와 `structures`는 무시되며, 불러올 때 경고 한 줄이 남습니다.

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
| `bonemealChecks` | 아니요                 | 불리언                  | `false`                                                    | 뼈가루 단계도 조건을 요구할지 여부입니다. `true`이면 요구하며 자리도 언제나 확인합니다. `false`이면 요구하지 않고 자리만 확인합니다                                                                                                                                                                                      |
| `biomes`         | 아니요                 | 생물 군계 id 목록       | 모든 생물 군계                                             | 나무가 이 생물 군계들에서만 자랍니다                                                                                                                                                                                                                                                                                     |
| `needsSky`       | 아니요                 | 불리언                  | `false`                                                    | 식물과 같습니다. `true`이면 자라는 끝이 하늘을 보고 있어야 합니다. `false`이면 하늘이 필요하지 않습니다                                                                                                                                                                                                                  |
| `needsWater`     | 아니요                 | 불리언                  | `false`                                                    | 식물과 같습니다. `true`이면 물이 밑동 근처에 있어야 합니다. `false`이면 물이 필요하지 않습니다                                                                                                                                                                                                                           |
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| 필드               | 값                                             | 기본값                                                                                               | 설명                                                                                                                                                    |
| ------------------ | ---------------------------------------------- | ---------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` 형식의 템플릿                 | 없음                                                                                                 | 최종 모양은 위의 `structure`처럼 묘목을 중심으로 놓인 템플릿이며, 그다음 중앙 기둥을 기준으로 뒤집히고 돌아갑니다. 줄기는 그 기둥 위에 서 있어야 합니다 |
| `turns`, `mirrors` | 목록. 임프린트의 `turns`, `mirrors`와 같습니다 | `none`만                                                                                             | 나무가 시작할 때 한 번 고릅니다. `structure` 항목만 이 키를 읽으며, 다른 곳에서는 경고 한 줄을 남깁니다                                                 |
| `vanilla`          | `minecraft:<name>_sapling`                     | 없음                                                                                                 | 최종 모양은 이 자리에서 그 바닐라 묘목이 키울 나무이며, 바닐라의 확률과 2x2 규칙을 그대로 따릅니다. 다른 모드의 id는 오류이며 그 항목은 버려집니다      |
| `own`              | `true`                                         | 없음                                                                                                 | 최종 모양은 맞은 묘목이 스스로 키우는 나무입니다. 여러분의 블록은 자체 생성 나무를, 바닐라 묘목은 `vanilla`와 같이 자신의 나무를 씁니다                 |
| `inSteps`          | 불리언                                         | `structure`, `vanilla`는 `true`, `own`은 바닐라나 RDPL 묘목이면 `true`, 다른 모드의 묘목이면 `false` | `true`면 단계별로 자랍니다. `false`면 나무가 시작할 때 모양을 통째로 놓으므로, 모드 나무는 그 모드가 그린 대로 자라며 직접 켜기 전까지는 그렇습니다     |
| `weight`           | 정수, 1 이상                                   | `1`                                                                                                  | 뽑기에서의 비율                                                                                                                                         |

## 컨테이너

*블록과 아이템*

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

| 설정              | 유형               | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | ------------------ | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | 정수               | `3`       | 칸의 줄 수, 1~9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `columns`         | 정수               | `9`       | 한 줄의 칸 수, 1~12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lootTable`       | 문자열             | 비어 있음 | 무언가가 내용물에 처음 닿을 때, 즉 플레이어가 열거나 깔때기나 비교기가 닿거나 부술 때 블록에 굴려 넣는 전리품 테이블이며, 던전 상자가 채워지는 방식과 똑같습니다. 플레이어가 설치한 컨테이너는 굴리지 않습니다. 비워 두면 빈 채로 시작합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `chestModel`      | 불리언 또는 문자열 | `false`   | `true`이면 뚜껑이 열리는 상자로 그리고 바닐라 상자 그림을 씁니다. `mypack:entity/chest/strongbox` 같은 텍스처 이름은 설치된 블록과 아이템 모두에 대해 대신 여러분의 상자 시트를 씁니다. `false`이면 자체 텍스처로 그린 일반 블록입니다. 상자 모델 블록은 바닐라 상자처럼 `opaque`의 기본값도 `false`이므로 블록에서 빛이 끊기지 않고 상자가 어둡게 그려지지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `facing`          | 불리언             | `false`   | `true`이면 놓인 블록이 앞면(모델의 북쪽 면)을 플레이어 쪽으로 돌립니다. 1.12.2에서는 블록스테이트 파일에 `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`와 같은 변형을 적어야 합니다. 이후 버전에서는 생성된 블록스테이트가 모델을 돌리며, 직접 만든 블록스테이트 파일에도 `facing`을 적을 수 있습니다. 구조물도 이 방향을 돌립니다. 블록 전용이며, 아이템에 쓰거나 `chestModel` 또는 `shulkerModel`과 함께 쓰면 오류가 기록됩니다                                                                                                                                                                                                                                                                                                                                               |
| `shulkerModel`    | 불리언 또는 문자열 | `false`   | `true`이면 셜커 상자로 그립니다. 열릴 때 뚜껑이 들리며 돌아가고, 바닐라 셜커 상자의 여닫는 소리와 보라색 바닐라 그림을 씁니다. `minecraft:entity/shulker/shulker_red` 같은 텍스처 이름을 쓰면 그것을 대신 그리며, 바닐라와 같은 배치의 자체 시트도 됩니다. 설치된 블록과 아이템 모두에 적용됩니다. 바닐라 셜커 상자처럼 설치된 면을 향하므로 바닥에서는 서고, 천장에서는 매달리고, 벽에서는 눕습니다. `chestModel`과 마찬가지로 `opaque`의 기본값은 `false`입니다. 둘 다 켜면 상자로 그리고 `shulkerModel`은 무시하며, 오류 줄로 그렇다고 알립니다. `false`이면 `chestModel`의 설정대로 그립니다.                                                                                                                                                                                                                      |
| `guiTexture`      | 문자열             | 비어 있음 | 화면에 쓰는 자체 배경 이미지입니다. 비워 두면 바닐라 상자 화면에서 줄과 칸에 필요한 크기로 그립니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiWidth`        | 정수               | 없음      | 화면의 너비이며, 그 이미지를 256×256 시트로 읽어 왼쪽 위부터 그립니다. `guiTexture`와 함께 필수입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `guiHeight`       | 정수               | 없음      | 화면의 높이이며 `guiTexture`와 함께 필수입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `keepContents`    | 불리언             | `false`   | `true`이면 블록을 부수면 안에 든 것을 모두 담은 아이템 하나로 드롭되며, 셜커 상자처럼 그 아이템을 설치하면 내용물이 그대로 돌아옵니다. 어떤 도구로 부수든, 폭발로 부서지든 `drops` 목록 대신 블록 자체가 드롭되고, 모루에서 붙인 이름도 유지되며, 겹쳐지지 않습니다. 크리에이티브 모드 플레이어가 빈 블록을 부수면 아무것도 드롭되지 않습니다. 아이템 툴팁에 몇 칸이 차 있는지 표시됩니다. 팩의 다른 보관함이나 들고 다니는 보관함에는 넣을 수 없고, 깔때기로도 `keepContents` 블록에 넣을 수 없으므로 중첩되지 않습니다. 이미 안에 있던 보관함 아이템은 블록을 부술 때 밖으로 떨어집니다. 블록 전용입니다. `false`이면 지금처럼 내용물이 쏟아집니다                                                                                                                                                                   |
| `ender`           | 불리언             | `false`   | `true`이면 컨테이너 자체의 칸 대신 플레이어 고유의 보관함을 엽니다. 엔더 상자와 같습니다. `ender`를 설정한 컨테이너는 블록이든 아이템이든, 손에 들었든 Curios 슬롯에 착용했든 모두 같은 보관함을 열며, `enderOwner`가 다른 보관함을 고르지 않는 한 각 플레이어가 넣은 것은 그 플레이어만의 것입니다. 보관함은 월드와 함께 저장되며, 플레이어마다 모든 차원에 걸쳐 하나씩 있고, 죽어도 유지됩니다. 최대 108칸을 가지며, 컨테이너는 앞쪽 `rows` × `columns` 칸을 보여 주므로, 더 작은 컨테이너는 나머지를 잃지 않고 보이지 않게 둡니다. 여기서는 `lootTable`과 `keepContents`가 무시되며 그 사실을 알리는 오류 줄이 남습니다. 호퍼나 파이프는 `enderAutomation`이 `true`일 때만 여기에 아이템을 넣을 수 있습니다. `false`이면 컨테이너가 자체 칸을 씁니다                                                                |
| `enderAutomation` | 불리언             | `false`   | `ender`를 설정한 블록에만 해당합니다. `true`이면 호퍼, 파이프, 비교기는 블록을 설치한 플레이어의 보관함으로 동작합니다. 그 플레이어가 접속 중이든 아니든 상관없습니다. 아이템을 넣고, 꺼내고, 얼마나 찼는지 읽는데, 앞쪽 `rows` × `columns` 칸이 대상입니다. 블록을 여는 사람은 여전히 자신의 보관함을 봅니다. 플레이어가 아닌 다른 것이 설치했거나, 이 옵션이 `true`로 설정되기 전 이전 버전에서 설치된 블록은 주인이 없으며, 부수고 다시 설치할 때까지 자동화를 받지 않습니다. `ender` 없이 설정하면 오류 줄과 함께 무시됩니다. `false`이면 호퍼, 파이프, 비교기는 보관함에 닿지 못합니다                                                                                                                                                                                                                            |
| `contentsLine`    | 불리언             | `false`   | 아이템 전용입니다. `true`이면 아이템에 `Holds 3 stacks` 같은 툴팁 줄을 더해 담고 있는 스택 수를 보여 줍니다. `keepContents`가 있는 블록이 이미 하는 방식과 같습니다. `false`이면 그런 줄을 보여 주지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enderChest`      | 불리언             | `false`   | `true`: `ender`가 있고 27칸 이하이며 `enderOwner`가 `player`이고 `enderAutomation`이 없는 컨테이너에서, 주인이 접속해 있는 동안 플레이어 자신의 저장소 대신 주인의 바닐라 엔더 상자를 엽니다. 다른 컨테이너에서는 로그에 남기고 무시합니다. `false`: 플레이어 자신의 저장소를 엽니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enderOwner`      | 텍스트             | `player`  | `ender` 컨테이너에서 열리는 보관함의 주인을 정합니다. `player`: 여는 사람 각자의 보관함. `team`: 여는 사람의 팀이 공유하는 보관함 하나. `placer`: 블록을 놓은 플레이어의 보관함을 모두가 함께 씁니다. 팀이 없거나, 들고 다니는 아이템처럼 놓은 사람이 없으면 여는 사람 자신의 보관함이 열립니다. `ender`가 없는 컨테이너에서는 로그에 남기고 무시합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tooltip`         | 불리언             | `false`   | `true`이면 아이템에 컨테이너에 대한 회색 툴팁 줄이 붙습니다. 어느 플레이어의 엔더 보관함을 여는지, 배치되는 대상이나 씻기는 대상, 남은 사용 횟수, Curios 슬롯에 관한 줄이며 각각 해당되는 경우에만 나옵니다. `vanillaClients`가 켜져 있으면 아무것도 표시되지 않습니다. `false`이면 그런 줄이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `blacklist`       | 텍스트 목록        | 없음      | 넣을 수 없는 아이템으로, 아이템 id 또는 `#`을 붙인 아이템 태그로 적습니다. 클릭, 쉬프트 클릭, 호퍼가 넣지 못하게 막습니다. 안의 내용을 유지하는 컨테이너 아이템과 셜커 상자 계열은 이미 항상 거부됩니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `uses`            | 정수               | `0`       | 들고 다니는 컨테이너 아이템을 열 수 있는 횟수입니다. 열 때마다 1씩 사용하며, 한도에 도달하면 인벤토리에 남고 열리지 않습니다. 막대가 남은 횟수를 보여 줍니다. `0`은 무제한입니다. 블록은 이를 무시하며, 이를 알리는 오류 줄이 표시됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `wornOut`         | 문자열             | `keep`    | 휴대용 컨테이너의 `uses`가 다 떨어지면 어떻게 할지 정합니다. `keep`은 남아서 열리지 않게 하고, `break`는 마지막으로 열 때 소모되어 사라집니다. 보관함의 내용물은 결코 잃지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `washesTo`        | 문자열             | 비어 있음 | 물이 든 가마솥을 이 아이템으로 우클릭하면 여기 적은 `modid:item` 아이템으로 바뀝니다. 내용물, 이름, 그 밖에 저장된 모든 것은 그대로 옮겨집니다. 가마솥의 물은 가죽 갑옷을 씻을 때처럼 한 단계 줄며, 크리에이티브에서도 마찬가지입니다. 두 아이템의 `rows`, `columns`, `ender`가 같아야 하며, 다르면 오류 줄로 알리고 아무것도 씻지 않습니다. 웅크리면 이 동작을 건너뜁니다. 비워 두면 가마솥은 아무 일도 하지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                |
| `placesAs`        | 텍스트             | 비어 있음 | 이 아이템을 든 채 블록을 웅크리고 우클릭하면, 여기에 적힌 컨테이너 블록(`modid:block`)으로 내려놓아지며, 내용물과 이름이 그대로 옮겨지고 아이템은 소모됩니다. 스택의 메타가 같은 번호의 블록 변형을 고릅니다. 블록에는 `keepContents`(또는 `ender`이면 아이템도 `ender`이어야 함)와 같은 `rows`, `columns`가 필요하며, 그렇지 않으면 오류 줄이 표시되고 아이템은 놓이지 않습니다. 이 블록을 부수면 블록 자체의 아이템 대신 이 아이템이 내용물과 함께 다시 떨어집니다. 아이템의 마모(`uses`)는 놓인 블록에 남아 있다가 떨어진 아이템과 함께 돌아옵니다. 블록을 열 때마다 한 번씩 소모되고(크리에이티브에서는 소모되지 않음), 한도에 이르면 `wornOut`이 적용되며 `break`는 블록을 없애고 아이템 없이 안에 든 내용물만 떨어뜨립니다. 웅크리지 않으면 아이템은 이전과 같이 열립니다. 비어 있으면 아이템을 놓을 수 없습니다 |
| `rename`          | 불리언             | `false`   | `true`이면 아이템의 화면 제목 줄에 작은 `Aa` 버튼이 생깁니다. 누르면 텍스트 화면이 열리고, 완료를 누르면 아이템 이름을 정합니다(모루처럼 최대 35자). 제목에 새 이름이 바로 보이며, 이름을 비우면 지워집니다. 손에 들었거나, Curios 슬롯에 착용했거나, `ender`인 경우에 쓸 수 있습니다. 클라이언트에 이 모드가 있어야 하며, 없으면 버튼이 보이지 않습니다. `false`이면 버튼이 없습니다.                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornModel`       | 불리언             | `false`   | `true`이고 `curioSlot`이 설정되어 있으면, 아이템이 Curios 슬롯에 착용된 동안 착용자의 등에 아이템 자체 모델로 그려집니다. 모든 플레이어에게 보이며, 3인칭 시점의 자신에게도 보입니다. 착용된 것 중 처음 하나만 그리며, 착용자가 투명하면 아무것도 그리지 않습니다. 클라이언트에 이 모드가 있어야 하며, 없으면 등에 아무것도 보이지 않고 다른 것은 바뀌지 않습니다. `false`이면 그리지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `curioSlot`       | 문자열             | 비어 있음 | 아이템 전용: 착용할 수 있는 Curios 슬롯이며 `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` 또는 다른 모드가 추가한 슬롯입니다. 배낭은 보통 `back`을 씁니다. Curios가 설치되어 있지 않으면 무시되며 아이템의 나머지 기능은 모두 계속 동작합니다. 1.12.2의 키 `bauble`은 이것으로 읽히고 Baubles 이름을 받습니다. `amulet`은 `necklace`가 되고, `ring`은 반지 슬롯 둘을 주며, `belt`, `head`, `body`, `charm`은 이름을 유지하고, `trinket`은 그 모든 슬롯에 맞습니다. 다른 이름은 오류 줄을 남기고 아이템을 착용하지 못하게 둡니다                                                                                                                                                                                                                                                                          |

설치한 컨테이너 블록은 변형에 따라 크기가 달라질 수 있습니다. 여기서 블록은 3×9, `big` 변형은 6×9, `wide` 변형은 3×12입니다:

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

| 키        | 유형 | 기본값    | 설명                                                                                |
| --------- | ---- | --------- | ----------------------------------------------------------------------------------- |
| `rows`    | int  | 블록의 값 | 설치했을 때 이 변형의 행 수, 1~9. 그 밖의 값은 오류 줄을 남기고 이 범위로 잘립니다  |
| `columns` | int  | 블록의 값 | 설치했을 때 이 변형의 열 수, 1~12. 그 밖의 값은 오류 줄을 남기고 이 범위로 잘립니다 |

블록 변형에서는 크기만 바꿀 수 있으며, 다른 키는 알 수 없는 키로 보고됩니다. `container`가 없는 변형은 블록의 크기를 유지하고, `container`가 없는 블록은 오류 줄을 남기고 이를 무시합니다. 크기는 컨테이너를 설치하거나, 열거나, 업그레이드하거나, 들고 다니던 아이템에서 내려놓을 때 읽습니다. 따라서 휴대 컨테이너의 `placesAs`는 블록의 변형 중 적어도 하나와 크기가 같아야 하며, 크기가 맞는 변형만 그 아이템으로 설치됩니다. 업그레이드하려는 컨테이너보다 작은 변형으로의 업그레이드는 거부됩니다.

**9줄 × 12칸이 상한입니다.** 화면이 담을 수 있는 최대치입니다. 더 많이 요청한 팩은 그 상한으로 줄어들며 이를 알리는 오류 줄이 남습니다. 가장 큰 것에 대한 경고가 하나 있습니다. 9줄 화면은 276픽셀인데 1080 디스플레이에서 GUI 크기 `auto`는 270을 주므로 위아래가 각각 3픽셀씩 잘립니다. 크기 3이면 전부 보입니다.

**화면은 배포하는 것이 아니라 그려집니다.** 9칸 이하, 6줄 이하의 컨테이너는 바닐라 상자 화면을 그대로 쓰므로 그 크기의 상자와 똑같이 보입니다. 그보다 큰 것은 같은 이미지를 그릴 때 이어 붙여 조립합니다. 위쪽 테두리, 크기에 맞게 반복한 칸 줄, 플레이어 자신의 인벤토리가 있는 아래쪽이며, 그래서 팩은 자체 이미지를 배포하지 않고도 바닐라 화면에 없는 크기를 요청할 수 있습니다. 팩이 자체 모습을 원하면 `guiTexture`가 이 모두를 대체하며, 그때는 `guiWidth`와 `guiHeight`로 크기를 알려야 하고 그렇지 않으면 그려진 화면이 쓰이며 오류 줄이 그렇게 알립니다.

**블록이 하는 일.** 내용물은 저장하고 다시 불러와도 유지되고, 부수면 드롭하며, 비교기에는 얼마나 찼는지로 응답하고, 만들어질 때의 줄과 칸을 유지하므로 나중에 팩에서 이를 바꾸어도 이미 월드에 있는 컨테이너는 그대로 남습니다. 컨테이너 아이템이나 컨테이너 블록은 컨테이너 안에 넣을 수 없습니다. `chestModel`은 상자의 열리는 소리와 뚜껑 애니메이션도 줍니다. 꺼 두면 블록은 다른 블록처럼 자체 텍스처로 그려지므로 궤짝, 통, 수납장 모두 가능합니다.

**엔더 컨테이너는 플레이어마다 보관함이 하나입니다.** 이미 무언가 들어 있는 컨테이너에 `ender`를 `true`로 설정해도 그 내용물은 제자리에 남습니다. 아이템은 내용물을 보이지 않게 두고, `ender`가 `false`이면 다시 나타나며, 블록은 부서질 때 내용물을 떨어뜨립니다. 보관함의 내용물은 아이템에 실려 다니지 않으므로, 엔더 배낭은 내용물을 잃지 않고 버리거나 잃어버리거나 거래할 수 있습니다. `enderAutomation`이 없으면 호퍼는 `ender`를 `true`로 설정하기 전에 블록이 가지고 있던 것을 여전히 꺼낼 수 있고, 비교기는 보관함이 아니라 그 잔여물을 읽습니다. `enderAutomation`이 `true`이면 블록은 설치한 플레이어를 기억하고, 호퍼나 파이프가 옮기는 모든 것은 그 플레이어의 보관함으로 들어가거나 나옵니다. 그것은 그 플레이어의 주머니와 다른 엔더 블록이 여는 것과 같은 보관함입니다.

**상자 색 바꾸기.** 상자 시트는 일반 텍스처이므로 픽셀 맵으로 한 픽셀도 그리지 않고 바닐라 시트의 색을 바꿀 수 있습니다. 그것을 `extends`하고 `tint`를 준 다음, 그 맵의 이름을 `chestModel`에 쓰세요.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**컨테이너 아이템은 주머니입니다.** 같은 `container` 블록에 `rows`와 `columns`를 넣은 `container` 유형의 아이템이며, 우클릭으로 열고 손에서 손으로 넘어가도 내용물을 유지합니다. `container` 객체가 없으면 9칸 한 줄입니다. `curioSlot`을 주고 Curios가 설치되어 있으면 그 슬롯에 들어가며, 벗지 않고도 키로 열 수 있고 기본은 `V`이며 조작 설정의 Resource Data Pack Loader 아래에서 바꿀 수 있습니다. 착용한 컨테이너가 이미 열려 있을 때 다시 누르면 착용 중인 다음 컨테이너로 넘어가고 끝에서 처음으로 돌아가므로, 여러 개를 동시에 착용해도 모두 열 수 있습니다. 이 키는 Curios가 있을 때만 나타나며, 우클릭과 인벤토리 같은 아이템의 나머지 기능은 있든 없든 동작합니다. 주머니를 착용할 수 있다는 정보는 그 슬롯의 Curios 태그에 자동으로 기록됩니다.

**전리품 테이블은 블록을 설치할 때가 아니라 처음 사용할 때 채워집니다.** 구조물에서 유용한 이유가 바로 이것입니다. 처음 여는 사람이 굴림을 받고, 깔때기나 비교기가 먼저 접근해도 똑같이 굴립니다. 같은 테이블을 임프린트 모양이나 마을 구획의 `lootTable`로도 쓸 수 있으므로, 팩은 월드 생성으로 이 컨테이너를 배치하고 같은 방식으로 채울 수 있습니다.

**모든 아이템을 착용할 수 있습니다.** `curioSlot`은 컨테이너 전용이 아니라 아이템 키이기도 해서, 반지나 목걸이, 부적에 컨테이너가 필요하지 않습니다. 아이템은 그 Curios 슬롯에 들어가고, 들어가 있는 동안 `wornEffects`와 `wornAttributes`가 착용한 사람에게 적용됩니다. 1.12.2의 키 `bauble`은 `curioSlot`으로 읽힙니다.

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

`wornEffects`의 항목은 `potion`, `amplifier`, `ambient`, `showParticles`를 받으며, `showParticles`는 여기서 `false`입니다. `duration`은 없습니다. 효과는 아이템을 착용하는 동안 유지되고, 벗은 뒤 1~2초 지나면 사라집니다. `wornAttributes`의 항목은 `attribute`, `amount`, `operation`을 받으며, `0`은 더하기, `1`은 기본값에 곱하기, `2`는 합계에 곱하기이고, 변경은 아이템을 벗을 때 함께 제거됩니다. `uuid`는 없습니다. 변경은 아이템 이름을 따라 지어지므로, 같은 아이템 두 개를 함께 착용해도 변경 하나를 공유하며 중첩되지 않습니다. 둘 다 1초에 한 번 읽히고 플레이어와 함께 저장되지 않습니다.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| 설정           | 유형      | 기본값   | 설명                                                                                                                                                                                                 |
| -------------- | --------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | 객체 목록 | 없음     | 이 아이템이 일으킬 수 있는 변화로, 각각 `fromBlock`과 `toBlock`으로 이루어집니다. `fromBlock`이 일치하는 첫 항목이 쓰입니다                                                                          |
| `fromBlock`    | 문자열    | 없음     | 아이템이 작용하는 컨테이너 블록                                                                                                                                                                      |
| `fromItem`     | 문자열    | 없음     | 경로가 작용하는 휴대용 컨테이너 아이템으로, `mypack:backpack`처럼 아이템 id로 적습니다. `fromBlock`과 `toBlock` 대신 `toItem`과 함께 씁니다.                                                         |
| `toItem`       | 문자열    | 없음     | 바뀌는 컨테이너 아이템으로, 같은 방식으로 적습니다. 슬롯이 최소한 같은 수만큼은 있어야 합니다.                                                                                                       |
| `toBlock`      | 문자열    | 없음     | 바뀌는 컨테이너 블록. 슬롯이 최소한 같은 수만큼은 있어야 합니다                                                                                                                                      |
| `consume`      | 불리언    | `true`   | `true`이면 업그레이드할 때마다 아이템을 하나 소모합니다. `false`이면 아이템을 소모하지 않습니다. 크리에이티브 모드의 플레이어는 소모하지 않습니다                                                    |
| `unopenedLoot` | 문자열    | `refuse` | 전리품이 아직 굴려지지 않은 컨테이너를 어떻게 할지 정합니다. `refuse`는 플레이어에게 먼저 열어 보라고 알립니다. `carry`는 대기 중인 전리품 테이블을 옮기므로, 더 큰 컨테이너를 처음 열 때 굴려집니다 |

`paths`의 각 항목은 다음 설정도 둘 수 있으며, 내용물을 어떻게 옮길지 정합니다.

| 경로 설정     | 유형        | 기본값      | 설명                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ----------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`    | 문자열      | `container` | 경로가 무엇을 옮기는지 정합니다. `container`는 이 로더의 컨테이너 두 개 사이의 변경이고, `slots`는 인벤토리를 거쳐 아이템을 옮기므로 어떤 모드의 보관용 블록에도 쓸 수 있으며, `nbt`는 블록 엔티티의 저장 데이터를 그대로 두는 방식으로 저장 방식이 같은 두 블록에 맞습니다. `toBlock`의 슬롯 규칙은 `container`에 적용되고, `fewerSlots`가 `fit`이 아니면 `slots`에도 적용됩니다 |
| `linked`      | 문자열      | `refuse`    | `slots` 경로에서 큰 상자나 다른 블록과 보관함을 함께 쓰는 블록을 어떻게 할지 정합니다. `refuse`는 거부하고, `half`는 클릭한 블록만 업그레이드합니다. `nbt` 경로는 항상 거부합니다                                                                                                                                                                                                 |
| `fewerSlots`  | 문자열      | `refuse`    | `slots` 경로에서 이전 블록이 보여 주는 것보다 슬롯이 적은 대상을 허용할지 정합니다. `refuse`는 거부하고, `fit`은 있는 슬롯에 아이템을 채워 넣되 다 들어가지 않으면 그래도 거부합니다                                                                                                                                                                                              |
| `strict`      | 불리언      | `true`      | `true`이면 `slots` 경로에서 정확히 옮길 수 없는 것을 거부합니다. 유체(블록이 저장 데이터에만 담아 둔 연료 포함)와, 슬롯에 보이는 아이템이 저장된 아이템과 다른 블록이 해당합니다. `false`이면 슬롯에 보이는 것을 옮깁니다                                                                                                                                                         |
| `state`       | 문자열      | `carry`     | `slots` 또는 `nbt` 경로에서 새 블록의 상태를 정합니다. `carry`는 새 블록에 있는 범위에서 이전 블록의 방향, 축, 회전, 물에 잠긴 상태를 이어받고, `named`는 `toBlock`에 적힌 상태를 줍니다. 이름 뒤의 대괄호 안에 속성을 적으며 `mypack:iron_chest[facing=north]`처럼 씁니다. 대괄호가 붙은 `toBlock`은 언제나 적힌 그대로 쓰입니다                                                 |
| `advancement` | 텍스트      | 비어 있음   | 플레이어가 이 경로를 사용하려면 획득해야 하는 발전 과제입니다. 없으면 행동 막대에 이를 알리고 아이템은 그대로 유지합니다                                                                                                                                                                                                                                                          |
| `gate`        | 게이트 이름 | 비어 있음   | 플레이어가 이 경로를 사용하려면 열려 있어야 하는 [게이트](06-the-world-1.md#게이트)입니다. 닫힌 게이트는 이 경로를 거부하며 아이템은 그대로 유지합니다                                                                                                                                                                                                                            |

**옮겨지는 것.** 모든 아이템은 방향, 사용자 지정 이름, 잠금과 함께 같은 슬롯 번호에 그대로 남습니다. 열이 더 많은 대상은 슬롯을 왼쪽에서 오른쪽, 위에서 아래로 세기 때문에 같은 아이템이 다른 배열로 보입니다. 대상에 지정된 전리품 테이블은 이미 내용물이 있는 컨테이너에서는 무시됩니다. 경로는 블록 ID만으로 일치하며 메타데이터는 쓰지 않습니다. 대상은 기본 상태를 가지며 방향만 복사됩니다.

**손에 드는 법.** 아이템을 주로 쓰는 손에 들고 컨테이너를 우클릭하세요. 보조 손의 아이템은 주로 쓰는 손이 빈 채로 웅크릴 때만 작동합니다. 모험 모드에서는 컨테이너 화면이 열리고, 키트는 그대로 남으며, 맞바꾸기는 일어나지 않습니다.

**거부되는 경우.** 아이템은 그대로 남고 액션바에 이유가 표시됩니다. 맞지 않는 컨테이너, 더 작은 대상, 다른 사람이 열어 둠, 전리품이 아직 굴려지지 않음, 플레이어가 바꿀 수 없는 땅이 그 경우입니다. 바닐라 상자와 다른 모드의 저장소는 평소처럼 열립니다.

**다른 보관함.** `slots` 경로는 인벤토리를 거쳐 아이템을 꺼내 새 블록에 넣으므로, 이전 블록은 바닐라 상자나 통, 다른 모드의 보관함이어도 되고 새 블록도 마찬가지입니다. `nbt` 경로는 저장 데이터를 그대로 옮깁니다. 이는 저장 방식이 같은 두 블록 사이에서만 안전하므로, 업그레이드는 먼저 새 블록을 시험해 보고 받은 내용을 지키지 못하면 거부합니다. 경로에서 아무 효과가 없는 키는 로그에 남습니다. `container` 경로의 `linked`, `fewerSlots`, `strict`, `state`와 `nbt` 경로의 `linked`, `fewerSlots`입니다.

**플레이어에게 보이는 것.** 거부되면 액션바에 표시되고 아이템은 그대로 남습니다. "다른 사람이 해당 보관함을 열어 두었습니다", `linked: half`가 없는 큰 상자에는 "두 블록이 이 보관함을 함께 쓰고 있습니다", 그리고 "안에 옮길 수 없는 것이 있습니다"입니다. 마지막 것은 strict 경로가 유체를 만났을 때, 블록의 내용물을 전부 꺼내거나 되돌릴 수 없을 때, 대상이 원래 들어 있던 것을 담을 수 없을 때 나옵니다. 전리품이 아직 굴려지지 않은 컨테이너는 `unopenedLoot`가 `carry`가 아닌 한 모든 경로에서 거부됩니다. 대기 중인 테이블을 옮기려면 대상도 전리품 테이블을 지닐 수 있어야 하고, `slots` 경로에서는 블록에 아직 아이템이 없어야 합니다.

**로그에 남는 것.** 아이템을 불러올 때 결코 동작할 수 없는 경로가 로그에 남습니다. 컨테이너가 아닌 `fromBlock`이나 `toBlock`(`container` 경로일 때), 자기 자신으로의 변경, 슬롯이 더 적은 `toBlock`(이 로더의 컨테이너끼리일 때), 아무것도 담지 않는 블록, 블록 두 개로 이루어져 결코 동작하지 않는 블록, 그리고 알 수 없는 블록이며 이때는 그 항목을 건너뜁니다. `fromBlock`이나 `toBlock`이 없는 경로는 건너뜁니다.

## Curios 슬롯 종류

*아이템*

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

여기에 파일을 두면 Curios 슬롯 종류를 추가하거나, Curios에 이미 있는 종류를 고칠 수 있으며, 아이템은 `curioSlot`에서 그 이름을 씁니다. 파일 이름이 슬롯의 id이므로 `gem.json`은 `gem` 슬롯입니다. 플레이어에게 보이는 이름은 lang 키 `curios.identifier.gem`에서 오고, 빈 칸 아이콘은 `assets/<namespace>/textures/slot/<name>.png`의 텍스처입니다. 1.12.2 버전에는 이 폴더가 없는데, Baubles 슬롯이 고정이기 때문입니다.

| 키             | 필수   | 값                                                 | 기본값             | 설명                                                                               |
| -------------- | ------ | -------------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------- |
| `size`         | 아니요 | 정수                                               | `1`                | 슬롯의 칸 수                                                                       |
| `order`        | 아니요 | 정수                                               | Curios 기본값      | Curios 화면에서 슬롯이 놓이는 위치, 낮을수록 앞                                    |
| `icon`         | 아니요 | `namespace:name`                                   | 없음               | 빈 칸 아이콘, 해당 네임스페이스의 `textures/slot/<name>.png`                       |
| `cosmetic`     | 아니요 | 불리언                                             | `false`            | `true`이면 슬롯의 칸마다 외형용 칸을 추가합니다. `false`이면 추가하지 않습니다     |
| `dropRule`     | 아니요 | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | Curios 기본값      | 착용자가 죽었을 때 안에 든 아이템이 어떻게 되는지                                  |
| `renderToggle` | 아니요 | 불리언                                             | Curios 기본값      | `true`이면 슬롯에 착용한 것을 숨기는 버튼이 있고, `false`이면 그런 버튼이 없습니다 |
| `entities`     | 아니요 | 엔티티 id 목록                                     | `minecraft:player` | 슬롯을 받는 엔티티                                                                 |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

그리고 `attachment`와 `facing`을 키로 하는 블록 상태 `assets/mypack/blockstates/village_bell.json`입니다:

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

| 설정            | 유형      | 기본값                             | 설명                                                                                                                                             |
| --------------- | --------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `swing`         | 불리언    | `true`                             | `true`이면 흔들리는 부분을 자체 모델 파일로 그리고 종이 울릴 때 흔듭니다. `false`이면 종 전체를 블록 상태의 모델로 그리며 움직이는 것은 없습니다 |
| `sound`         | 소리 이름 | `minecraft:block.note_block.bell`  | 종이 울릴 때 재생됩니다. 비워 두면 소리 없이 울립니다                                                                                            |
| `resonateSound` | 소리 이름 | `minecraft:block.note_block.chime` | 습격자가 가까이 있어 종이 공명할 때 재생됩니다. 비워 두면 소리 없이 공명합니다                                                                   |

**게임 자체의 종과 같은 방식으로 매달립니다.** 블록 위에 설치하면 바닥에 서며 보는 방향으로 돌아가고, 블록 아래에 설치하면 천장에 매달리며, 벽에 설치하면 그 벽에 매달리고, 반대쪽도 단단하면 두 벽 사이에 매달립니다. 붙잡고 있던 것이 없어지면 드롭하며, 두 벽 사이의 종은 한쪽이 없어지면 벽 하나에 달린 종이 됩니다. 네 가지 모두 충돌 상자가 바닐라를 따르므로 `bounds`는 읽지 않습니다.

**종을 울리는 것.** 종 아래쪽 보 밑의 몸체 옆면을 사용하는 경우입니다. 바닥 종은 보가 가로지르는 두 면, 벽 종은 벽 옆의 두 면, 천장 종은 어느 면이든 해당합니다. 위쪽, 아래쪽, 몸체 위의 어느 곳도 반응하지 않습니다. 레드스톤 신호는 켜지는 순간 한 번 울리고, 화살, 눈덩이 등 모든 발사체는 손이 닿을 수 있는 옆면에 맞았을 때 종을 울립니다. 몸체는 맞은 면의 반대쪽으로 2.5초 동안 흔들리고, 레드스톤으로 울릴 때는 종이 향한 방향을 따라 흔들립니다.

**종을 울린 뒤에 일어나는 일.** 32블록 안의 주민은 그 소리를 듣고 게임 자체의 종이 보낼 때처럼 집으로 달려가 15초 동안 숨습니다. 32블록 안에 습격자가 있으면 종이 울린 뒤 4분의 1초 후에 공명하고, 2초 뒤 48블록 안의 모든 습격자가 3초 동안 발광하며 각자 선 쪽의 종 옆에 색깔 파티클이 나타납니다. 습격자는 [습격](08-game-modes.md#습격)이 보낸 모든 것과 게임 자체의 일리저와 마녀입니다. 이 유형의 종은 모든 습격에 대해 마을 종입니다. 습격의 `bell`에 이름을 적지 않아도 웨이브가 올 때마다 울립니다.

**모델.** 종은 `attachment`와 `facing`을 키로 모두 열여섯 가지 상태가 있으며 `powered`는 키에서 뺍니다. `swing`이 `true`이면 그 모델들은 틀만 그리고, 흔들리는 부분은 `<namespace>:block/<name>_body`라는 자체 모델 파일입니다. 모드가 그 경로로 로드해 렌더러가 그리므로 이름은 여러분이 고를 수 없고 블록 상태에는 나타나지 않습니다. 몸체가 놓이는 블록 공간에서 모델링하며, 바닐라와 마찬가지로 안쪽으로 반 블록, 위로 4분의 3 블록 되는 지점을 중심으로 기웁니다. `swing`을 `false`로 두면 몸체 모델이 없고, 열여섯 개의 틀 모델이 종 전체를 그립니다. 손에 드는 모습용 아이템 모델은 틀과 몸체를 함께 그리므로 종이 손에서 통째로 보이며, 다르게 그리려면 `models/item/<name>.json`을 넣으세요.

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

| 설정               | 유형                 | 기본값                            | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | -------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | 소리 이름            | `minecraft:block.beacon.activate` | 플레이어가 목록에 추가할 때 포트웨이 위치에서 재생됩니다. 비워 두면 아무것도 재생되지 않습니다                                                                                                                                                                                                                                                                                                                                                                                       |
| `travelSound`      | 소리 이름            | `minecraft:block.portal.travel`   | 플레이어가 이동할 때 양쪽 끝에서 재생됩니다. 비워 두면 아무것도 재생되지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                    |
| `names`            | 텍스트 목록          | 비어 있음                         | 설치된 포트웨이의 이름입니다. 각각 위치에 따라 목록에서 이름을 하나 가져오며, 다른 방법으로 이름이 붙지 않았다면 늘 같은 이름입니다. 하나만 넣으면 모두 같은 이름이 됩니다                                                                                                                                                                                                                                                                                                           |
| `allow`            | 차원 ID 목록         | 비어 있음                         | 이 포트웨이가 작동하고 그 차원의 포트웨이를 목록에 보여 주는 차원을 이것으로만 한정합니다. 비어 있으면 모든 차원을 허용합니다                                                                                                                                                                                                                                                                                                                                                        |
| `deny`             | 차원 ID 목록         | 비어 있음                         | 이 포트웨이가 작동하지 않고 그 차원의 포트웨이도 목록에 보여 주지 않는 차원입니다. `allow`보다 우선합니다                                                                                                                                                                                                                                                                                                                                                                            |
| `crossDimension`   | 참 또는 거짓         | `true`                            | `true`이면 모든 차원의 포트웨이를 메뉴에 나열합니다. `false`이면 메뉴에 같은 차원의 포트웨이만 나열됩니다                                                                                                                                                                                                                                                                                                                                                                            |
| `gate`             | 게이트 이름          | 비어 있음                         | 플레이어가 이 포트웨이를 활성화하고 메뉴를 열고 이곳으로 이동하려면 열어 두어야 하는 [게이트](06-the-world-1.md#게이트)입니다. 열지 않았으면 지점이 잠긴 것으로 표시됩니다. 네트워크의 모든 포트웨이에 같은 게이트를 주면 네트워크 전체를 잠글 수 있습니다. 비어 있으면 요구하지 않습니다                                                                                                                                                                                            |
| `network`          | 문자열               | 비어 있음                         | 이 포트웨이가 속한 그룹입니다. 포트웨이는 자기 네트워크의 포트웨이만 목록에 보여 주고 그곳으로만 이동할 수 있으며, 나머지는 메뉴에서 빠집니다. 비어 있으면 공용 기본 네트워크입니다                                                                                                                                                                                                                                                                                                  |
| `global`           | 참, 거짓 또는 텍스트 | `false`                           | `true`이면 모든 플레이어가 활성화하지 않아도 메뉴에서 이 포트웨이를 봅니다. `"toggle"`이면 포트웨이가 자기 `scope`를 유지하고, 설치한 플레이어나 운영자가 메뉴에서 글로벌로 바꾸거나 되돌릴 수 있습니다(「범위 바꾸기」 참고). 아니면 플레이어는 자신이 활성화한 것만 봅니다                                                                                                                                                                                                         |
| `scope`            | 텍스트               | `player`                          | 정차지를 공유하는 범위입니다. `player`는 플레이어마다 목록을 두고, `team`은 구성원이 활성화한 것을 팀 전체가 공유하며(팀은 팩의 `<namespace>/teams` 폴더에 있는 진영으로, `players`에 올라 있거나, 진영이 `joinable`을 false로 두지 않았다면 `/rdplserver team join <name>`으로, `/rdplserver team join`만 입력해 `balance`가 켜진 가장 작은 진영에, 또는 `picks` 추첨으로 참가합니다. [팀](08-game-modes.md#참가자) 참고), `global`은 위와 같습니다. 팀이 없으면 개인 목록을 씁니다 |
| `tall`             | 참 또는 거짓         | `false`                           | `true`이면 문처럼 높이가 2칸이 됩니다. `false`이면 높이가 1칸입니다. [높이와 방향](#높이와-방향) 참고                                                                                                                                                                                                                                                                                                                                                                                |
| `facing`           | 참 또는 거짓         | `false`                           | `true`이면 설치한 플레이어를 향하고, 이동해 온 플레이어는 그쪽에 도착합니다. `false`이면 설치한 플레이어를 향하지 않으며, 이동해 온 플레이어는 그 면을 향해 도착하지 않습니다. [높이와 방향](#높이와-방향) 참고                                                                                                                                                                                                                                                                      |
| `activateParticle` | 파티클 이름          | 비어 있음                         | 플레이어가 지점 목록에 추가할 때 포트웨이에 보여 주는 파티클입니다. 예: `minecraft:portal`. 비어 있으면 보여 주지 않습니다                                                                                                                                                                                                                                                                                                                                                           |
| `travelParticle`   | 파티클 이름          | 비어 있음                         | 플레이어가 떠나는 곳과 도착하는 곳에 보여 주는 파티클입니다. 비어 있으면 보여 주지 않습니다                                                                                                                                                                                                                                                                                                                                                                                          |
| `carry`            | 객체                 | 없음                              | 플레이어와 함께 데려가는 것입니다. [데려가기](#데려가기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `cost`             | 객체                 | 무료                              | 이동 비용입니다. 아래 표를 참고하세요                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `menu`             | 객체                 | [메뉴](#메뉴) 참고                | 이동 메뉴의 처음 정렬 순서와 버튼 아이콘입니다. 아래 메뉴 표를 참고하세요                                                                                                                                                                                                                                                                                                                                                                                                            |

### 비용

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| 키          | 유형         | 기본값    | 설명                                                                                                                                            |
| ----------- | ------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | 정수         | `0`       | 이동마다 붙는 고정 비용                                                                                                                         |
| `perBlocks` | 정수         | `0`       | 거리가 `perBlocks`블록에 이를 때마다(나머지도 한 번으로 셉니다) 1을 더합니다. `0`이면 더하지 않습니다. 차원 사이의 이동은 거리를 `0`으로 칩니다 |
| `dimension` | 정수         | `0`       | 이동이 차원을 넘나들 때 더해집니다                                                                                                              |
| `max`       | 정수         | `0`       | 이 항목의 최고 비용입니다. `0`은 제한 없음입니다                                                                                                |
| `points`    | 참 또는 거짓 | `false`   | `xp` 전용. `true`이면 레벨 대신 경험치 포인트로 값을 매기고, `false`이면 레벨로 값을 매깁니다                                                   |
| `id`        | 아이템 이름  | 비어 있음 | `item` 전용. 비용으로 낼 아이템의 레지스트리 이름입니다                                                                                         |

**대기 시간.** 대기 시간은 플레이어가 도착한 때부터 시작됩니다. 다음 이동이 허용되는 게임 시각으로 플레이어에게 저장되므로 재시작해도 남아 있고, 각 지점의 툴팁에 남은 초가 나옵니다. `/rdplserver portway cooldown`으로 설정하거나 지울 수 있습니다.

### 포트웨이 사용하기

**사용 방법.** 포트웨이를 우클릭하면 그 차원과 위치가 해당 플레이어 자신의 지점 목록에 추가됩니다. 목록은 플레이어에게 저장됩니다. 이미 아는 지점이면 그렇다고 알려 줍니다. 그다음 이동 메뉴가 열립니다. 포트웨이의 `gate`를 열지 않은 플레이어나 포트웨이가 제외하는 차원에 있는 플레이어에게는 그 사실을 알려 주고 메뉴는 열리지 않습니다.

**범위 바꾸기.** `"global": "toggle"` 포트웨이에서는 메뉴 맨 아래의 범위 버튼으로 이 포트웨이 하나를 자기 `scope`(`player` 또는 `team`)와 글로벌 사이에서 바꿀 수 있습니다. 버튼은 포트웨이를 설치한 플레이어와 운영자만 봅니다. 월드 생성, 구조물 템플릿 또는 `/setblock`으로 놓인 것처럼 어떤 플레이어도 설치하지 않은 포트웨이는 운영자만 다룰 수 있습니다. 서버는 클릭할 때마다 확인합니다. 바꾸는 데는 비용이 없고 쿨다운도 없습니다. 목록은 이미 알게 된 지점을 그대로 유지하며 복사하거나 지우지 않고, 되돌리면 포트웨이가 글로벌 목록에서 빠집니다. `allow`, `deny`, `crossDimension` 제한, `network`, 게이트, 비용은 지점에 전과 같이 적용됩니다. 선택은 포트웨이의 블록 엔티티에 저장되며, 떨어뜨린 아이템에는 따라가지 않습니다. `"toggle"`은 포트웨이 아이템이나 `scope`가 이미 `global`인 포트웨이에서는 경고와 함께 무시됩니다.

### 지점 이름

**이름.** 포트웨이는 가진 것 중 다음 순서로 첫 번째를 보여 줍니다. 자신의 이름, `names`의 이름, 차원과 위치 순입니다. 자신의 이름이 있는 경우는 설치하기 전에 아이템을 모루에서 이름 바꾼 때, 또는 구조물 템플릿이나 `/setblock`이 블록 엔티티에 문자열 `Name`을 준 때입니다. `names`에서 가져온 이름은 저장되지 않으므로, 목록을 고치면 이미 설치된 포트웨이의 이름도 바뀝니다. 이름을 바꾸는 화면은 없습니다.

**토큰과 쌍둥이 지점.** `names`의 이름에는 `{biome}`를 넣을 수 있으며, 포트웨이가 있는 바이옴의 이름(예: `Dark Forest`)으로 바뀝니다. 플레이어의 메뉴에서 두 지점의 이름이 같으면 각각 이름 뒤에 위치가 붙고(예: `북문 (12, 64, -30)`), 차원이 다르면 차원도 붙습니다.

### 메뉴

**메뉴.** 플레이어의 지점을 보여 줍니다. 플레이어 자신의 지점, 글로벌 지점, 팀 지점을 하나의 목록으로 묶어 플레이어가 정렬 버튼으로 고른 순서대로 보여 줍니다. 순서는 가까운 순(현재 차원의 지점이 먼저 가까운 순으로, 그다음 다른 차원을 ID 순으로), 이름 A에서 Z 순(이름 없는 지점은 맨 뒤에, 위치 순), 새로 찾은 순(이 버전 이전에 찾은 지점이 맨 뒤) 중 하나입니다. `allow`, `deny`, `crossDimension`이 제외하는 지점과 다른 `network`의 지점은 빠집니다. `gate`나 차원이, 플레이어가 열지 않은 [게이트](06-the-world-1.md#게이트)에 막혀 있는 지점은 잠김 표시가 붙은 배리어로 나타나고, 고르면 거부 메시지가 나옵니다. 각 지점의 툴팁에는 그 플레이어에게 이동 비용이 얼마나 드는지와 남은 대기 시간(초)이 나옵니다.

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
| `crossDimension` | 참 또는 거짓 | `true`  | `true`이면 차원을 넘을 때 데려가는 것들이 플레이어를 따라갑니다. `false`이면 차원을 넘을 때는 아무것도 데려가지 않습니다   |

이동하면 플레이어는 항상 탈것에서 내리고, 플레이어에게 타고 있던 다른 것은 남습니다.

### 높이와 방향

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall`이면 포트웨이가 문처럼 높이 2칸이 됩니다. 설치하려면 위에 공간이 필요하고, 위아래 두 반쪽이 함께 놓이며, 어느 쪽을 부수든 둘 다 사라지고 포트웨이 하나만 떨어집니다. 지점은 아래쪽 반이고, 위쪽 반을 사용하는 것은 아래쪽 반을 사용하는 것과 같습니다. `facing`이면 설치한 플레이어를 향하고, 구조물 템플릿에 맞춰 회전하고 반전되며, 이동해 온 플레이어는 포트웨이가 향한 쪽에서 같은 방향을 보며 도착합니다.

블록 상태는 방향이 있으면 `facing`(`north`, `east`, `south`, `west`), 높으면 `half`(`lower`, `upper`)를 이 순서로 쉼표로 이어 `facing=north,half=lower`처럼 정합니다. 팩에 블록 상태가 없으면 RDPL이 대신 써 줍니다. 구조물 템플릿은 문과 마찬가지로 높은 포트웨이의 두 반쪽을 모두 담습니다. 팩이 높은 포트웨이용 블록 상태를 직접 제공한다면 아이템용 `models/item/<name>.json`도 함께 제공해야 합니다. RDPL은 팩의 블록 상태에서 아이템 모델을 만들어 내지 않기 때문입니다.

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
| `bind`    | 참 또는 거짓 | `false` | `true`이면 메뉴를 여는 대신 아이템을 포트웨이 하나에 묶습니다. `false`이면 아이템이 메뉴를 엽니다                        |

`portway` 객체에는 이동에 쓰이는 포트웨이 블록의 키도 쓸 수 있습니다: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound`, `travelParticle`. `bind`가 없으면 아이템을 사용할 때 그 네트워크의 모든 지점이 나온 메뉴가 열립니다. 서 있는 포트웨이가 없으므로 현재 위치 표시는 나오지 않고, 거리는 플레이어를 기준으로 셉니다. 아이템이 그 손을 떠나면 메뉴가 닫힙니다. `bind`가 있으면, 그 네트워크의 포트웨이 중 플레이어가 아는 것이나 글로벌인 것으로서 플레이어가 `gate`를 연 것에 웅크린 채 아이템을 사용하면 묶이고, 툴팁에 이름이 나옵니다. 그다음 공중에서 아이템을 사용하면 메뉴와 같은 확인을 모두 거쳐 묶인 포트웨이로 이동합니다. 묶지 않은 아이템은 그렇다고 알려 줍니다. 묶인 포트웨이가 사라졌으면 묶임이 풀리고 그 지점은 잊힙니다.

## 모델, 블록 상태, 텍스처

*블록과 아이템*

블록이나 아이템을 정의하면 등록됩니다. 그것이 *어떻게 보이는지*는 게임이 쓰는 것과 같은 폴더, 같은 형식으로 자체 네임스페이스 아래에 두는 에셋 파일 모음이며, 이 버전에서는 대부분 자동으로 만들어집니다.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**텍스처만 넣으면 나머지는 생성됩니다.** 팩이 블록 상태를 제공하지 않는 모든 블록에 대해 모드는 유형에 필요한 블록 상태와 모델을 기록하며, `<name>`이 변형의 키인 `textures/block/<name>.png`를 가리킵니다. `models/item/<name>.json`이 없는 모든 아이템에는 `textures/item/<name>.png`를 가리키는 아이템 모델을 기록합니다. 텍스처도 모델도 없는 블록은 기본이 돌인 `modelBlock`의 모습을 빌려 오므로, 보라색과 검은색 정사각형으로 그려지는 일은 없습니다. 자체 `blockstates/<name>.json`을 넣으면 모드는 그 블록에 아무것도 생성하지 않고 여러분의 것을 쓰며, `models/item/<name>.json`도 마찬가지입니다.

| 유형                                                           | 찾는 텍스처 파일                                                                          | 생성 원본                                                                                                                                                                                               |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                           | `<name>`, 위쪽 면과 아래쪽 면은 팩이 제공하면 `<name>_top`과 `<name>_bottom`              | `cube_all`, 위나 아래 텍스처가 있으면 `cube_bottom_top`                                                                                                                                                 |
| `flower`, `sapling`, `cane`, `leaves`, 상자가 없는 `container` | `<name>`                                                                                  | `cube_all`, `cross`, `leaves`                                                                                                                                                                           |
| `log`, `pillar`                                                | 옆면은 `<name>`, 양 끝은 `<name>_top`                                                     | `cube_column`                                                                                                                                                                                           |
| `carpet`                                                       | `<name>`                                                                                  | 게임의 `carpet`에 텍스처를 `wool`로 쓰며, 꽉 찬 큐브는 절대 아닙니다                                                                                                                                    |
| `slab`                                                         | `<name>`                                                                                  | `slab`, `slab_top`, `cube_all` 이중 반 블록                                                                                                                                                             |
| `stairs`                                                       | `<name>`                                                                                  | `stairs`, `inner_stairs`, `outer_stairs`, 마흔 가지 상태를 모두 기록                                                                                                                                    |
| `fence`                                                        | `<name>`                                                                                  | 멀티파트로서의 `fence_post`와 `fence_side`, 손에 드는 모습용 `fence_inventory`                                                                                                                          |
| `wall`                                                         | `<name>`                                                                                  | 멀티파트로서의 담 기둥과 옆면 템플릿, 손에 드는 모습용 `wall_inventory`                                                                                                                                 |
| `pane`                                                         | 판은 `<name>`, 가장자리는 `<name>_top`                                                    | 멀티파트로서의 유리판 템플릿 다섯 개                                                                                                                                                                    |
| `door`                                                         | `<name>_top`과 `<name>_bottom`, 또는 둘 다에 `<name>`                                     | 문 모델 여덟 개와 서른두 가지 상태                                                                                                                                                                      |
| `trapdoor`                                                     | `<name>`                                                                                  | 방향을 정할 수 있는 다락문 모델 세 개                                                                                                                                                                   |
| `fence_gate`                                                   | `<name>`                                                                                  | 닫힘과 열림, 담에 붙은 것과 아닌 것의 울타리 문 모델 네 개                                                                                                                                              |
| `ladder`, `vine`, `torch`                                      | `<name>`                                                                                  | 각각에 대한 게임 자체의 템플릿                                                                                                                                                                          |
| `bell`                                                         | `<name>`                                                                                  | 게임 자체의 종 틀 `<name>_floor`, `<name>_ceiling`, `<name>_wall`, `<name>_between_walls`, 모드의 `pack_bell_body`를 `<name>_body`로, 그 위에 얹은 열여섯 가지 `attachment`와 `facing` 상태의 블록 상태 |
| `crop`                                                         | `<name>_stage0`부터 `<name>_stage<maxAge>`까지, 또는 전부에 `<name>`                      | 단계마다 `crop` 모델 하나, `age=0`~`7`을 그에 대응                                                                                                                                                      |
| `crop`(`tall` 사용)                                            | 부분마다 `<name>_part<n>_stage0`부터 `<name>_part<n>_stage7`까지, 또는 기본 블록의 텍스처 | 모든 부분 블록에 age마다 `crop` 모델 하나, `age=0`~`7`을 그에 대응                                                                                                                                      |
| `flower`(`tall` 사용)                                          | `<name>_part<n>`, 또는 기본 블록의 텍스처                                                 | 모든 부분 블록에 `cross` 모델 하나                                                                                                                                                                      |
| `portal`                                                       | `<name>`, 또는 네더 포털의 것                                                             | `fullCube` 블록에는 1.12.2의 포털 블록처럼 `cube_all`, 아닌 경우, 예를 들어 차원의 프레임 포털에는 축마다 하나씩 포털 반 블록 세 개                                                                     |
| `banner`                                                       | 자체 시트, [현수막](#현수막) 참고                                                         | 게임의 현수막 모델                                                                                                                                                                                      |
| `container`와 `chestModel`                                     | `chestModel`에 지정한 상자 시트                                                           | 모드의 `pack_chest` 모델                                                                                                                                                                                |

모든 텍스처는 `textures/block/` 아래에서 찾으며 이름은 변형의 키이므로, `ruby_ore`로 등록된 블록은 `textures/block/ruby_ore.png`를 원하고 그 밖에는 쓸 것이 없습니다. 아이템이 납작하게 그려지는 블록, 즉 문, 사다리, 횃불, 묘목, 꽃, 사탕수수, 덩굴, 유리판은 손에 드는 모습에 `textures/item/<name>.png`가 있으면 그것을, 없으면 블록 텍스처를 씁니다.

**아이템**은 `textures/item/<name>.png`와 생성된 `item/generated` 모델을 사용하며, 도구는 `item/handheld`를 사용합니다. 다르게 그리려면 `models/item/<name>.json`을 넣으세요.

**유체**는 모델이 전혀 필요 없으며, `still`과 `flow` 텍스처에서 생성됩니다.

**변형이 여럿인 블록은 블록이 여럿입니다.** `variants` 아래의 각 키는 따로 등록되므로 각자 키 이름을 딴 자체 블록 상태, 모델, 텍스처를 가집니다. `blocks` 속성을 담은 공유 블록 상태는 없으며, 블록 상태 안에 어느 변형인지 말해 줄 것은 없습니다. `blockstates/ruby_ore.json`은 루비 광석의 것이고 `blockstates/deep_ruby_ore.json`은 심층 광석의 것입니다.

### 직접 작성하기

*모델, 블록 상태, 텍스처*

생성된 모든 것은 교체할 수 있습니다. 팩이 제공하는 블록 상태는 게임 자체의 형식 그대로 쓰입니다. 블록의 속성을 키로 하는 바닐라 `variants`이거나 `multipart`입니다. 속성은 유형마다 게임 자체의 것입니다. 통나무는 `axis`, 반 블록은 `type`, 계단은 `facing`, `half`, `shape`, 문은 `facing`, `half`, `hinge`, `open`, 다락문은 `facing`, `half`, `open`, 울타리 문은 `facing`, `in_wall`, `open`, 작물과 사탕수수는 `age`, 묘목은 `stage`, 울타리나 유리판은 `north`, `east`, `south`, `west`에 담과 덩굴은 `up`이 더해지고, 서 있는 현수막은 `rotation`, 벽 현수막은 `facing`, 포털은 `axis`, portway는 `facing`(`facing`을 설정한 것)과 `half`(`tall`을 설정한 것), 종은 `attachment`와 `facing`이며 `powered`는 키에서 뺍니다. `basic`, `ore`, `falling`, `leaves`, `flower`, `container` 블록, 또는 `facing`과 `tall`을 모두 설정하지 않은 portway는 상태가 하나이며 키는 `""`입니다.

모델은 완성된 바닐라 모델이 아니라 텍스처를 받는 부모를 가리키게 하세요. `cube_all`은 `all`을, `cube_column`은 `end`와 `side`를, `cross`는 `cross`를, 계단 부모는 `bottom`, `top`, `side`를, `fence_post`와 `fence_side`는 `texture`를, `template_wall_post`와 `template_wall_side`는 `wall`을, 유리판 템플릿은 `pane`과 `edge`를, 문 부모는 `top`과 `bottom`을, `template_orientable_trapdoor_*`와 `template_fence_gate*`는 `texture`를, `template_torch`는 `torch`를, `crop`은 `crop`을, `vine`과 `ladder`는 자기 이름을 받습니다. `oak_door_bottom_left`처럼 완성된 바닐라 모델을 지정한 모델은 블록 상태와 상관없이 바닐라의 텍스처를 함께 상속합니다.

### 현수막

*모델, 블록 상태, 텍스처*

현수막은 블록의 모양과 모델 부분의 모양이 서로 다른 유일한 유형이므로 전체를 풀어서 설명할 가치가 있습니다.

**블록 두 개를 등록합니다.** 정의 하나로 자신의 이름을 가진 서 있는 현수막과, 걸리는 현수막을 위한 `<name>_wall`이라는 두 번째 블록이 생깁니다. 둘 다 블록 상태가 필요하지만 아이템은 서 있는 쪽만 받으며, 그 아이템이 둘 중 어느 것을 설치할지 정합니다. 블록의 윗면을 클릭하면 서 있는 현수막을, 옆면을 클릭하면 벽 현수막을 설치합니다. 벽 블록은 직접 설치할 일이 없고 자체 아이템도 필요 없습니다.

**서 있는 현수막은 16분의 1 단위로 돌아갑니다.** 속성은 `rotation`이며 `0`부터 `15`까지 갑니다. 현수막은 4분의 1이 아니라 16분의 1 단위로 돌기 때문입니다. 블록 상태 자체의 `y`는 0, 90, 180, 270만 받으므로, 각 회전은 여러분의 현수막 모델을 부모로 삼고 `transform`으로 돌리는 작은 자체 모델을 가리킵니다:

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

…`15`까지 이어지며, 하나씩 `-22.5`도 더 돕니다. 부호는 회전의 음수만큼 도는 게임 자체의 현수막과 맞습니다. 모델은 남쪽을 향하게 만드세요. 남쪽을 보는 플레이어가 설치한 현수막이 그 방향을 가리키게 되기 때문입니다. 벽 블록은 0, 90, 180, 270의 일반적인 네 `facing` 항목을 가진 평범한 블록 상태이며, 분수 단위로 도는 것이 없기 때문입니다. 1.12.2 팩의 Forge 블록 상태는 팩이 변환될 때 정확히 이 형태로 바뀝니다.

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

**블록 상태가 없으면 시트에서 그려집니다.** 팩이 블록 상태를 제공하지 않는 현수막은 생성된 블록 상태를 얻고, 게임의 현수막 렌더러가 `textures/entity/banner/<name>.png`의 시트에서 바닐라 현수막의 모양으로 그립니다. 시트의 배치는 바닐라 현수막과 같습니다. 이것은 이 버전에서 추가된 기능이며, 서 있는 블록과 벽 블록은 각각 자신의 블록 상태로 이를 결정합니다.

**색이나 무늬는 없습니다.** 팩 현수막은 바닐라 현수막처럼 층 목록을 담지 않습니다. 문의 모습이 그 텍스처이듯 무늬가 곧 텍스처이며, 정의 하나가 현수막 하나입니다. 염색하거나 무늬를 겹쳐 쌓는 것은 팩이 할 수 없습니다.

**지정한 `material`을 따릅니다.** 돌 현수막은 이름대로 돌처럼 곡괭이로 캡니다.

### 픽셀 맵으로 작성한 텍스처

*모델, 블록 상태, 텍스처*

텍스처는 PNG 대신 JSON 파일일 수 있습니다. PNG가 있었을 자리에 전체 이름 끝에 `.json`을 붙여 두면 되므로, `textures/block/panel.png.json`이 `textures/block/panel.png`에 대한 모든 요청에 응답합니다. 그 밖에는 달라지는 것이 없습니다. 모델은 늘 하던 대로 `mypack:block/panel`을 가리키고, 아틀라스, 밉맵, 애니메이션 `.mcmeta`도 모두 동작하는데, 게임이 받는 것은 여전히 PNG이기 때문입니다. 예시 팩은 PNG를 하나도 제공하지 않으며, 그 안의 모든 텍스처가 맵입니다. 압축 레이어는 RDPL이 기반 텍스처로부터 메모리에서 만드는 픽셀 맵입니다. 레이어의 텍스처 경로에 팩의 PNG가 있으면 생성된 것 대신 그 PNG가 쓰입니다.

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

| 키        | 필수          | 값                        | 기본값 | 설명                                                                 |
| --------- | ------------- | ------------------------- | ------ | -------------------------------------------------------------------- |
| `size`    | 예, 또는 상속 | `widthxheight`            |        | 가로와 세로 픽셀 수                                                  |
| `rows`    | 예, 또는 상속 | 문자열 목록               |        | 픽셀 행마다 문자열 하나, 픽셀마다 문자 하나, 위에서 아래로           |
| `palette` | 예, 또는 상속 | 객체                      |        | 문자 하나에 색 하나, `#RRGGBB` 또는 `#AARRGGBB`                      |
| `extends` | 아니요        | 다른 픽셀 맵              |        | 이 맵이 출발점으로 삼는 맵                                           |
| `tint`    | 아니요        | `from`과 `to`가 있는 객체 |        | 상속한 모든 색을 두 색 사이의 그러데이션에 따라 다시 칠합니다        |
| `notes`   | 아니요        | 객체                      |        | 문자 하나에 그 용도를 설명하는 줄 하나. 상속되며 그려지지는 않습니다 |

**선언할 이름은 없습니다.** 파일 자체의 경로가 PNG와 똑같이 그 이름이므로, `assets/mypack/textures/block/panel.png.json`의 맵은 모델에서 `mypack:block/panel`이고, `assets/mypack/textures/item/gem.png.json`의 맵은 아이템 모델에서 `mypack:item/gem`입니다. 픽셀 맵을 특별히 가리키는 것은 없습니다. 블록이나 아이템은 늘 하던 대로 텍스처 이름을 쓰며 둘 중 어느 쪽을 받았는지 알지 못합니다. 즉 PNG에서처럼 블록 폴더와 아이템 폴더가 따로 유지된다는 뜻이기도 합니다. `textures/block/gem.png.json`과 `textures/item/gem.png.json`은 서로 다른 두 텍스처이며 서로 다른 두 파일로 캐시됩니다.

**원하는 크기로 만들 수 있습니다.** 한 변이 최대 4096까지이며 두 변이 같지 않아도 됩니다. `16x16`은 일반 블록 면이고, `16x32`는 문 반쪽이나 애니메이션에 쓰는 키 큰 띠입니다. 크기는 추측하지 않고 검사합니다. 픽셀 줄마다 행 하나, 가로 픽셀마다 문자 하나를 주지 않으면 맵이 거부되고, 로그에 어느 행에서 무엇을 발견했는지 남습니다. 팔레트에 색이 없는 문자는 투명으로 남으므로 `.`이나 공백은 구멍이 됩니다.

**템플릿이 핵심입니다.** `extends`는 `namespace:path` 형식이나 같은 팩 안의 경로만으로 다른 픽셀 맵을 지정하며, 이를 확장하는 파일은 그 맵의 `size`, `rows`, `palette`를 상속합니다. 직접 지정한 것이 우선하고 모두 지정할 필요는 없으므로, 변형 전체가 색 몇 개로 끝날 수도 있습니다.

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

이것이 완전한 두 번째 텍스처입니다. 퍼퍼 소재로 같은 모양이며, 템플릿의 모양을 나중에 다시 그리면 모든 변형이 따라갑니다. 변형이 대신 자체 `rows`를 지정하고 템플릿의 팔레트를 유지할 수도 있으며, 이는 반대 방식으로 같은 색에 다른 무늬를 쓰는 경우입니다. 상속은 최대 여덟 단계까지 가능하고, 순환은 감지되어 보고되며, 아무도 제공하지 않는 템플릿을 지정한 맵은 빈 채로 그려지지 않고 보고됩니다.

**두 텍스처 중 어느 쪽이 템플릿인가**는 어느 쪽을 먼저 그렸는지가 아니라 어느 쪽이 더 많은 구분을 담고 있는지로 정합니다. 변형은 문자마다 색을 하나씩 주므로, 템플릿이 같은 문자라고 부르는 모든 픽셀은 변형에서도 같은 색이 됩니다. 따라서 돌 위에 그린 광석은 돌의 `rows`를 상속할 수 없습니다. 돌은 점이 있는 위치를 평범한 돌이라고 부르며, 변형이 쓸 수 있는 어떤 것도 문자 하나를 둘로 나눌 수 없기 때문입니다. 뒤집으면 됩니다. 광석을 템플릿으로 삼아 돌의 색조와 광석의 색조가 각자의 문자를 갖게 하면, 두 번째 광석은 색 네 개로 끝납니다.

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

정말로 다른 무늬를 원하는 변형은 위에서처럼 자체 `rows`를 지정하고 팔레트만 상속합니다. 색이 핵심이고 모양이 부수적일 때 해 볼 만합니다. 모양이 핵심이면 모양은 템플릿에 두고 변형은 색만 지정하게 하세요.

**템플릿이 꼭 텍스처일 필요는 없습니다.** 맵은 경로가 `.png`로 끝날 때만 게임에 제공되므로, `textures/block/ore_template.json`의 템플릿은 게임에 보이지 않고 오직 확장되기 위해서만 존재하는 반면, `textures/block/ore_template.png.json`은 `ore_template.png`에 대한 요청에도 응답합니다. 공유하는 모양에는 `.png` 없이 이름을 붙이면 아무도 실수로 요청할 수 없습니다.

**템플릿은 맵 대신 실제 이미지일 수도 있습니다.** `extends`가 모든 팩이나 게임 자체가 제공하는 PNG를 가리키면 팔레트의 의미가 바뀝니다. 키는 그 이미지에 이미 있는 색이 되고 값은 그 자리에 넣을 색이 됩니다. 아무것도 따라 그리지 않고 `rows`도 쓰지 않으므로, 팩은 바닐라나 모드 텍스처를 그 자리에서 다시 칠할 수 있습니다.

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

이것은 바닐라 자체의 돌에 박힌 루비 광석입니다. 점의 네 가지 색조를 바꾸었고 나머지 픽셀은 그대로입니다. 이미지에 없는 색은 그냥 일치하지 않으며, 크기는 이미지에서 가져오고 지정할 수도 있지만 지정하면 일치해야 합니다.

`extends`는 픽셀 맵을 우선합니다. 그 경로에서 맵을 먼저 찾고, 어떤 팩도 제공하지 않을 때만 이미지로 넘어갑니다. 둘 다 아닌 이름은 빈 채로 그려지지 않고 보고됩니다. 이미지를 바탕으로 만드는 것은 게임 자체 리소스를 읽는 클라이언트 측 작업이므로 전용 서버는 이 작업을 하지 않습니다.

**템플릿은 다시 칠하는 대신 색조를 입힐 수 있습니다.** `tint`는 두 색을 지정해 맵이 상속한 모든 것을 그 사이의 그러데이션에 따라 다시 칠합니다. 상속한 각 색의 밝기가 그러데이션 위의 위치가 되므로, 검은색은 `from`에, 흰색은 `to`에 놓이고 그 사이의 모든 색조는 비율에 따라 섞입니다. 투명도는 그대로 둡니다. 그래서 회색조 템플릿에 색 두 개만 있으면 완전한 변형이 됩니다.

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from`은 생략할 수 있으며, 그러면 검은색이 되고 틴트는 렌더링 시점의 `tintindex`와 같은 모양의 일반적인 곱하기가 됩니다. 차이는 이 방식이 PNG에 한 번 그려져 캐시되므로 프레임당 비용이 없고 아무것도 색조를 입히지 않는 텍스처에도 적용되지만, `grass`나 `foliage`처럼 생물 군계를 따르지는 못한다는 점입니다.

템플릿은 그대로 일반 맵으로 남습니다. 열어 보면 그 자체의 회색으로 그려집니다. 두 색 모두 `#RRGGBB`, `#AARRGGBB`, 또는 앞에 `0x`를 붙인 형식을 받으며, 어느 쪽도 아닌 값은 잘못된 색으로 그리지 않고 맵을 그리지 않은 채 둡니다. 틴트도 다른 것처럼 상속되고 상속 사슬에서 가장 먼저 만나는 것이 우선하므로, 변형 자체의 틴트가 확장하는 대상의 틴트를 이깁니다. 이미지 템플릿에서도 작동하며 이때는 팔레트의 색 교체 뒤에 실행됩니다.

**틴트는 두 색 사이의 그러데이션**이므로 색조가 그 위에 놓이는 텍스처에만 맞습니다. 광석의 돌과 점처럼 서로 관련 없는 두 영역이 있는 모양은 해당하지 않으며, 팔레트를 직접 풀어 써야 합니다.

**템플릿의 문자가 무엇을 뜻하는지 아는 것**은 템플릿을 확장할 때 까다로운 부분이며, 위의 `notes` 블록이 그 때문에 있습니다. 문자 하나에 짧은 설명 한 줄을 달며, 팔레트와 같은 방식으로 상속되고 그려지지는 않습니다. 템플릿의 문자에 이름을 붙이면 확장하는 사람이 무엇을 재정의할지 알 수 있습니다.

`/rdpl pixelmap <namespace:path>`는 맵이 실제로 어떻게 나왔는지 알려 주며, 사슬의 모든 파일을 열지 않고 변형을 작성하는 믿을 만한 방법입니다.

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  광석 본체, 모든 덩어리의 대부분
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  광석 그림자, 가장 어두운 색조
  a  #747474  86 pixel(s)  set by gem_ore.png.json   돌, 가장 흔한 색조
```

모든 문자가 색, 덮는 픽셀 수, 사슬에서 어느 파일이 지정했는지, 그 파일이 무엇에 쓰는 것이라고 하는지와 함께 나열됩니다. 경로는 `mypack:block/panel`처럼 짧게 줄여 쓰거나 전체로 쓸 수 있습니다. 픽셀이 0개로 표시되는 문자는 팔레트에 이름이 있지만 행에서는 쓰이지 않는 것이며, 대개 행의 오타입니다.

**그려진 이미지는 디스크에 보관됩니다.** `rdploader/pixelmap-cache`에 네임스페이스마다 폴더를 두고, 텍스처 이름 뒤에 원본의 해시를 붙인 이름으로 저장합니다. 해시는 맵 자체와 그 위의 모든 템플릿까지 사슬 전체를 포함하므로, 템플릿을 고치면 그것을 상속하는 모든 변형의 스탬프가 바뀌어 모두 다시 그려집니다. 맵을 다시 그리면 이전 파일은 정리됩니다.

이 폴더는 팩을 스캔할 때마다 훑어보며, 어떤 팩도 더 이상 제공하지 않는 맵의 이미지는 삭제되고 비게 된 폴더도 함께 삭제됩니다. 텍스처 이름을 바꾸거나 팩을 빼거나 맵을 삭제하면, 캐시된 이미지가 영원히 남지 않고 함께 사라집니다. 폴더 전체를 삭제해도 다시 그리는 시간 외에는 비용이 없으며, 이 폴더는 팩을 스캔할 때 건너뛰므로 팩으로 오인되는 일이 없습니다.

PNG가 항상 우선합니다. `panel.png`와 `panel.png.json`이 둘 다 있으면 PNG가 제공되고 맵은 그려지지 않으므로, 생성된 텍스처를 나중에 직접 그린 것으로 바꾸어도 그것을 가리키는 어떤 것도 바꿀 필요가 없습니다.

**이 파일들을 손으로 작성할 필요는 없습니다.** 저장소에는 `pixelmap/`에 전체 왕복 과정을 위한 스크립트가 들어 있습니다. `png_to_pixelmap.py`는 PNG 하나를 맵으로 바꾸고, `convert_pack.py`는 팩이 가진 모든 텍스처에 대해 그렇게 하며, `verify_pack.py`는 변환된 팩의 맵을 그려 원래 PNG와 비교하므로, 원본을 치우기 전에 변환을 믿을 수 있습니다.

### 알아 둘 함정

*모델, 블록 상태, 텍스처*

**완성된 바닐라 모델을 지정한 모델은 바닐라의 텍스처도 상속합니다.** `torch`, `ladder`, `oak_door_bottom_left`, `wheat_stage0`은 모두 자체 텍스처를 지니므로, 그중 하나를 가리키는 모델은 옆에 무엇을 적든 바닐라의 모습을 얻습니다. `cube_all`, `cross`, `crop` 같은 부모 모델은 자신을 지정한 모델에서 텍스처를 받아 올바르게 동작하며, 문, 다락문, 울타리 문 템플릿도 마찬가지입니다.

**이름은 언어 파일에서 옵니다.** 블록이나 아이템은 `lang/en_us.json`이 이름을 줄 때까지 원시 키를 보여 주며, 키는 게임 자체의 것입니다. 블록과 그것을 설치하는 아이템은 `block.mypack.ruby_ore`, 아이템은 `item.mypack.ruby`, 크리에이티브 탭은 `itemGroup.mypack.tab`, 유체는 `fluid_type.mypack.molten_ruby`와 `fluid.mypack.molten_ruby`, 물약 효과는 `effect.mypack.ruby_sight`, 엔티티 변형은 `entity.mypack.angry_cow`, 생물 군계는 `biome.mypack.ruby_forest`입니다. 이름은 하나씩이며, 이 버전에서는 키를 두 번 적어야 하는 것이 없습니다.

## 바닐라가 블록을 제대로 처리하게 하기

*블록과 아이템*

바닐라는 십여 곳에서 자체 블록을 동일성으로 확인하므로, 당연히 작동해야 할 팩 블록이 작동하지 않는 일이 많습니다. 키 두 개로 해결됩니다.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`**는 블록이 지원하는 식물 유형을 나열하여, 묘목, 작물, 꽃을 그 위에 심을 수 있게 합니다: `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. **1.21.1**에는 식물 유형이 전혀 없습니다. 거기서는 `behavesAs`의 `bush`가 `plains`가 하던 일을 하고, 나머지는 식물 자신의 흙 목록이 정하며, 이 키는 읽은 뒤 무시됩니다.

**`behavesAs`**는 바닐라가 블록을 자체 블록 중 하나처럼 취급하게 합니다.

| 값        | 설명                                                                                      |
| --------- | ----------------------------------------------------------------------------------------- |
| `till`    | 괭이로 농지로 바꾸거나, 설정의 `hoeTillsInto`가 지정하는 것으로 바꿉니다                  |
| `path`    | 삽으로 흙 길로 바꾸거나, `shovelPathBecomes`가 지정하는 것으로 바꿉니다                   |
| `bush`    | 꽃, 풀, 묘목을 흙처럼 그 위에 심을 수 있고 유지됩니다. `plantTypes`의 `plains`와 같습니다 |
| `animals` | 풀 위에서처럼 밝은 곳에서 동물이 스폰합니다                                               |

### 스폰과 날씨 차단

블록은 주변의 몹 스폰을 막거나, 주변 땅에 날씨가 닿지 않게 하거나, 둘 다 할 수 있습니다.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`**는 블록을 중심으로 한 정육면체 범위에서 자연 스폰을 막습니다. 범위는 위와 아래를 포함해 모든 방향으로 `radius` 블록입니다. 스포너, 스폰 알, 명령어, 번식은 그대로 작동합니다. 블록을 놓는 순간 적용되고, 부수면 멈춥니다.

| 키         | 값                          | 기본값    | 역할                                                                                                                                                       |
| ---------- | --------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1~128                       | 32        | 블록이 닿는 거리                                                                                                                                           |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | 막을 몹: 몬스터, 그 밖의 몹, 또는 둘 다                                                                                                                    |
| `entities` | 엔티티 ID 또는 종류의 목록  | 없음      | 이것들만 막으며, 여전히 `mobs` 안에서만 적용됩니다. 알 수 없는 ID는 로그에 남기고 제외합니다. `#monster`처럼 종류를 쓰면 그 종류의 엔티티를 모두 막습니다. |

**`blocksWeather`**는 `radius` 블록 안의 모든 기둥에서 높이와 상관없이 비와 눈을 막습니다. 그곳에는 계절 눈을 포함해 눈이 쌓이지 않고, 물은 얼지 않으며, 가마솥은 차지 않고, 번개도 치지 않습니다. RDPL을 쓰는 플레이어에게는 그곳에 내리는 비와 눈이 보이지 않고 빗소리도 들리지 않습니다. 이미 땅에 쌓인 눈은 계속 녹습니다. 자체 날씨 렌더러가 있는 차원은 그곳에도 비를 그립니다.

| 키       | 값    | 기본값 | 역할                |
| -------- | ----- | ------ | ------------------- |
| `radius` | 1~128 | 32     | 가로로 닿는 블록 수 |

## 아이템

*블록과 아이템*

`<namespace>/items/*.json`

`variants` 안의 각 키가 아이템이며 팩의 네임스페이스로 등록됩니다. `ruby_apple`과 `dried_ruby_apple`을 담은 파일은 `mypack:ruby_apple`과 `mypack:dried_ruby_apple`을 등록하며, 파일 자체의 이름은 묶음일 뿐입니다. 팩이 `models/item/<name>.json`을 제공하지 않으면 각 아이템의 모델은 `textures/item/<name>.png`에서 생성됩니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 것만 씁니다. 특정 유형용으로 표시된 키는 그 유형만 읽습니다.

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
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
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

### 아이템 유형

*아이템*

| 유형            | 얻는 것                                                                                                    |
| --------------- | ---------------------------------------------------------------------------------------------------------- |
| `basic`         | 평범한 아이템. `type`이 없을 때 쓰입니다                                                                   |
| `food`          | 먹을 수 있으며 허기와 포화도가 있습니다                                                                    |
| `drink`         | 먹지 않고 마시며, 빈 용기를 돌려줍니다                                                                     |
| `tool`          | 재질로 만드는 곡괭이, 도끼, 삽, 괭이, 검                                                                   |
| `armor`         | 재질로 만드는 투구, 흉갑, 레깅스, 부츠                                                                     |
| `seed`          | 여러분의 작물 하나를 심습니다                                                                              |
| `potion`        | 사용하면 여러분의 물약 효과를 적용합니다                                                                   |
| `potion_bottle` | 여러분의 물약 유형을 담으며 크리에이티브 탭에 표시합니다                                                   |
| `portway`       | 포트웨이로 이동합니다. 모든 지점의 메뉴를 열거나, 묶인 포트웨이로 갑니다. [포트웨이](#포트웨이) 참고       |
| `container`     | 주머니: 손에 들거나 착용하는 인벤토리이며 [컨테이너](#컨테이너) 참고                                       |
| `bow`           | 고유 내구도, 수리 아이템, 화살 피해, 화살 속도, 당기는 시간과 흩어짐을 가진 활입니다. 키는 아래에 적습니다 |

`potion_bottle`은 `potionTypes`로 담을 수 있는 것을 나열하며, 이는 `["mypack:ruby_tonic"]` 같은 물약 유형 이름의 배열입니다. 목록이 비어 있으면 아무것도 등록되지 않고 로그에 그 사실이 남습니다.

```json
{
 "type": "potion_bottle",
 "potionTypes": ["mypack:ruby_tonic"],
 "splash": "mypack:splash_bottle",
 "lingering": "mypack:lingering_bottle"
}
```

| 키          | 뜻                                                                                                                                       |
| ----------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | `potion_bottle`이나 `minecraft:splash_potion` 같은 다른 아이템 이름입니다. 양조대의 화약은 이 병을 이 아이템으로 바꿉니다. 기본값은 없음 |
| `lingering` | 용의 숨결이 `splash` 형태를 이 아이템으로 바꿉니다. 그래서 `splash`가 필요합니다. 기본값은 없음                                          |

`locates`가 있는 일반 아이템은 위치 탐색 나침반입니다. 오른쪽 클릭하면 그 이름의 가장 가까운 장소를 찾아 아이템이 그쪽을 가리키고, 들고 있는 플레이어에게 바늘이 어디에 멈췄는지 알려 줍니다. 이름은 `Village` 같은 바닐라 구조물, `minecraft:river` 같은 바이옴 ID, 또는 `locateAs`로 등록한 이름입니다. 아이템은 1개까지만 겹쳐지며, `cooldown`은 다음 탐색을 거부하는 시간을 정합니다.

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

`locates` 이름이 `#`으로 시작하면 구조물 태그입니다. 아이템은 그 태그에 속한 가장 가까운 구조물을 찾습니다.

목표는 스택에 저장되므로 다음에 오른쪽 클릭할 때까지 아이템이 계속 그곳을 가리키고, 다른 차원에서는 바늘이 빙빙 돕니다. 바늘은 아이템 자체의 모델이 그리며, 바닐라 나침반과 같은 `angle` 오버라이드를 써서 프레임마다 항목 하나씩 둡니다.

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

`sleepingBag`이 있는 일반 아이템은 침낭입니다. 밤에 단단한 블록의 윗면을 우클릭하면 소지자가 그 위 블록에 눕습니다. 침대와 같은 조건이 필요합니다. 밤이어야 하고, 잠을 잘 수 있는 차원이어야 하며, 8블록 이내에 적대적인 생물이 없어야 합니다. 모든 플레이어가 잠들면 침대와 마찬가지로 밤이 넘어갑니다. 일어나도 스폰 지점은 바뀌지 않고, 침낭은 인벤토리에 남습니다. `cooldown`은 바로 다시 쓰지 못하게 합니다.

### 음악 디스크

*아이템*

```json
{
 "type": "record",
 "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| 키                   | 타입         | 기본값 | 설명                                                                                            |
| -------------------- | ------------ | ------ | ----------------------------------------------------------------------------------------------- |
| `jukebox`            | 객체         | 없음   | `record` 아이템에 필수입니다. 이것이 없거나 `jukebox.sound`가 없으면 아이템이 등록되지 않습니다 |
| `jukebox.sound`      | 소리 이름    | 없음   | 주크박스가 재생하는 곡입니다                                                                    |
| `jukebox.ticks`      | 정수, 1 이상 | 없음   | 곡의 길이를 틱으로 적습니다. 빼면 곡이 저절로 끝나지 않습니다                                   |
| `jukebox.comparator` | 정수, -1~15  | `-1`   | 디스크가 재생되는 동안 주크박스가 내는 레드스톤 신호 세기입니다. `-1`이면 1을 냅니다            |

### 아이템 파일 키

*아이템*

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
    "commlink": {}
  }
}
```

| 키                    | 필수          | 값                                                  | 기본값               | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ------------- | --------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`            | 예            | 변형 이름에서 변형으로 가는 객체                    |                      | 항목마다 아이템 하나. 키가 레지스트리 이름이며 모델, 텍스처, 언어 키의 이름도 정합니다                                                                                                                                                                                                                                                                                                                                                                                               |
| `type`                | 아니요        | 위 유형 중 하나                                     | `basic`              | 아이템이 취하는 유형                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `creativeTab`         | 아니요        | 탭 이름                                             | 없음                 | 나타나는 탭이며 [크리에이티브 탭](03-blocks-and-items-2.md#크리에이티브-탭)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                                             |
| `material`            | 도구, 방어구  | 재질 이름                                           | 없음                 | 여러분의 재질 중 무엇으로 만드는지                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `toolClass`           | 도구          | `pickaxe`, `axe`, `shovel`, `sword`                 | 없음                 | 어떤 도구인지. `sword`는 바닐라 검이 아니라 1.12.2의 도구로, 3에 재질의 `damage`를 더한 피해를 주고, `harvestTool`이 `sword`인 블록을 캐며, 채굴 마법 부여를 받고, 휩쓸기도 거미줄 베기도 하지 않습니다                                                                                                                                                                                                                                                                              |
| `slot`                | 방어구        | `head`, `chest`, `legs`, `feet`                     | 없음                 | 착용하는 위치. `helmet`, `chestplate`, `leggings`, `boots`도 됩니다                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `eat`                 | 음식          | 불리언                                              | `false`              | `true`이면 먹는 애니메이션을 씁니다. `false`이면 먹는 애니메이션이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                          |
| `alwaysEdible`        | 음식          | 불리언                                              | `false`              | `true`이면 허기 막대가 가득 차도 먹을 수 있습니다. `false`이면 바닐라처럼 배고플 때만 먹을 수 있습니다                                                                                                                                                                                                                                                                                                                                                                               |
| `useDuration`         | drink, potion | 정수, 틱                                            | `32`                 | `drink`와 `potion` 전용: 마시는 데 걸리는 시간(틱, 20틱 = 1초). 다른 타입은 무시합니다                                                                                                                                                                                                                                                                                                                                                                                               |
| `attackReach`         | 아니요        | 소수, 블록                                          | `3.0`                | 주 손에 든 아이템으로 친 타격이 닿는 거리. 몹을 오른쪽 클릭할 때도 적용됩니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                    |
| `sweep`               | 아니요        | 객체                                                | 없음                 | 최대 강도의 타격 주변에 있는 다른 몹에게도 피해를 줍니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                         |
| `combo`               | 아니요        | 객체                                                | 없음                 | `window`틱 이내에 이어서 친 타격이 `steps`를 차례로 밟습니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                     |
| `fireSeconds`         | 아니요        | 정수, 0 이상                                        | `0`                  | 맞힌 몹을 이 초만큼 불에 붙입니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `fireSkips`           | 아니요        | 엔티티 id 또는 종류의 목록                          | 없음                 | 타격이 맞아도 불을 붙이지 않는 생물입니다. `finisher`가 이미 처리하는 생물 같은 경우입니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                       |
| `finisher`            | 아니요        | 객체                                                | 없음                 | 나열된 몹에게 게임 자체의 타격 뒤에 가하는 마무리 타격. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                           |
| `chargeLeap`          | 아니요        | 객체                                                | 없음                 | 사용 키를 누르고 있다가 놓으면 플레이어를 날려 보냅니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                          |
| `landingSlam`         | 아니요        | 객체                                                | 없음                 | 공중에 충분히 떠 있다가 착지하면 피해를 입고, 주변의 모든 것에 영향을 줍니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                     |
| `onHit`               | 아니요        | 객체 배열                                           | 없음                 | 타격이 맞을 때마다 각 항목이 포션 효과 및/또는 범위 피해를 적용합니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                            |
| `unbreakable`         | 아니요        | `true` 또는 `false`                                 | `false`              | 아이템은 마모되지 않으며 내구도 막대도 보이지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `noBlockBreak`        | 아니요        | 불리언                                              | `false`              | 주손에 든 아이템으로 휘두르면 블록을 부수지 않습니다. 크리에이티브 검과 같습니다                                                                                                                                                                                                                                                                                                                                                                                                     |
| `attackSpeed`         | 아니요        | 소수                                                | 도구 종류에 맞게     | `tool`에서 공격 속도 속성이며, 검은 `-2.4`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `cooldown`            | 아니요        | 정수, 틱                                            | `0`                  | `food`, `drink`, `potion`에서는 소비한 뒤 아이템이 재사용을 거부하는 시간이며, `rolls`가 있는 아이템에서는 굴림 사이의 간격이며, `runs`가 있는 아이템에서는 다음 우클릭까지 기다리는 시간으로 바닐라 아이템 쿨다운 표시처럼 보입니다                                                                                                                                                                                                                                                 |
| `container`           | 음료          | 아이템 이름                                         | 없음                 | 병처럼 남는 것. `container` 아이템에서는 이 키가 주머니 자체의 설정이 되며, [컨테이너](#컨테이너)를 참고하세요                                                                                                                                                                                                                                                                                                                                                                       |
| `crop`                | 씨앗          | 블록 이름                                           | 없음                 | 심는 작물                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `soil`                | 씨앗          | 블록 이름                                           | `minecraft:farmland` | 심을 수 있는 땅                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rolls`               | 아니요        | `coin`, `d6`, `2d6+1`, 주사위 또는 덱               | 없음                 | 일반 아이템에서 우클릭하면 `/rdplserver game`처럼 굴리고 팩의 기본 대상에게 알립니다. [주사위와 덱](08-game-modes.md#주사위와-덱)을 참고하세요                                                                                                                                                                                                                                                                                                                                       |
| `rollStore`           | 아니요        | 목표 이름                                           | 없음                 | `rolls`가 있는 아이템에서, 사용할 때마다 굴림 합계를 들고 있는 사람의 점수로 받는 스코어보드 목표. 없는 목표를 적으면 채팅 한 줄로 굴림을 거부합니다                                                                                                                                                                                                                                                                                                                                 |
| `portway`             | portway       | 객체                                                | 없음                 | 이동 아이템의 설정: 이동에 쓰이는 [포트웨이 키](#포트웨이)와 `consume`, `bind`. [이동 아이템](#이동-아이템) 참고                                                                                                                                                                                                                                                                                                                                                                     |
| `wornEffects`         | 아니요        | 효과 목록                                           | 없음                 | 아이템이 Curios 슬롯에 있는 동안 착용자에게 유지되는 물약 효과이며, `potion`, `amplifier`, `ambient`, `showParticles`로 씁니다                                                                                                                                                                                                                                                                                                                                                       |
| `wornAttributes`      | 아니요        | 속성 변경 목록                                      | 없음                 | 아이템이 Curios 슬롯에 있는 동안 착용자에게 유지되는 속성 변경이며, `attribute`, `amount`, `operation`으로 씁니다                                                                                                                                                                                                                                                                                                                                                                    |
| `locates`             | 아니요        | `Village`, `minecraft:river`                        | 없음                 | 일반 아이템에서 오른쪽 클릭하면 그 이름의 가장 가까운 장소를 찾아 나침반처럼 아이템이 그쪽을 가리킵니다. 이름은 바닐라 구조물이나 바이옴, 또는 `locateAs`로 등록한 이름입니다. 아이템은 1개까지만 겹쳐집니다. 위의 위치 탐색 나침반 문단을 참고하세요                                                                                                                                                                                                                                |
| `locatesEye`          | 아니요        | 불리언                                              | `false`              | `true`: `locates`를 가진 아이템에서, 장소를 찾은 우클릭은 보유자에게서 그쪽으로 바닐라 엔더의 눈처럼 날아가는 엔더의 눈도 던집니다                                                                                                                                                                                                                                                                                                                                                   |
| `locatesSound`        | 아니요        | 사운드 이벤트 id                                    | 없음                 | `locates`를 가진 아이템에서, 우클릭할 때마다 보유자에게 재생되는 소리. `minecraft:entity.ender_eye.launch` 같은 값입니다                                                                                                                                                                                                                                                                                                                                                             |
| `locatesRange`        | 아니요        | 정수, 블록                                          | `0`                  | `locates`를 가진 아이템에서, 장소까지 갈 수 있는 거리의 한계입니다. 보유자에게서 수평으로 잽니다. 그보다 먼 장소는 찾지 못한 것으로 칩니다. `0`이면 한계가 없습니다                                                                                                                                                                                                                                                                                                                  |
| `curioSlot`           | 아니요        | Curios 슬롯 이름                                    | 없음                 | 아이템을 착용할 수 있는 Curios 슬롯이며 아이템 유형은 상관없습니다. Curios가 설치되어 있지 않으면 무시됩니다                                                                                                                                                                                                                                                                                                                                                                         |
| `firework`            | 아니요        | 객체                                                | 없음                 | 우클릭하면 폭죽을 쏘아 올리거나 터뜨립니다. 어떤 유형의 아이템에도 쓸 수 있습니다. [폭죽](#폭죽) 참고                                                                                                                                                                                                                                                                                                                                                                                |
| `runs`                | 아니요        | 함수 id                                             | 없음                 | 우클릭하면(공중이든 블록 위든) 보유자로서, 보유자 위치에서 서버 함수를 실행합니다. 일반 아이템에서 동작하며, `rolls`, `locates`, `passesTurn`, `sleepingBag`이 있으면 그 고정 사용 뒤에 실행됩니다. 팩이 제공하지 않는 함수는 로그에 기록되며 아무것도 실행되지 않습니다. 이 키가 없으면 우클릭은 전과 같이 동작합니다                                                                                                                                                               |
| `needs`               | 아니요        | 객체                                                | 없음                 | 플레이어가 아이템을 쓰려면 충족해야 하는 조건입니다. 충족하지 못하면 아이템으로 우클릭하거나 공격할 수 없고, 아직 쓸 수 없다는 말을 듣습니다. 키는 `advancement`와, 관문 `unlock`의 상태 키인 `team`, `notTeam`, `anyTeam`, `tag`, `objective`(`scoreAtLeast`와 함께), `scoreOf`입니다.                                                                                                                                                                                              |
| `fallImmune`          | 아니요        | 불리언                                              | `false`              | 방어구 전용입니다. `feet` 부위에서 `true`이면 착용자가 낙하 피해를 입지 않습니다. 다른 부위나 다른 유형은 오류 로그를 남기고 키를 무시합니다.                                                                                                                                                                                                                                                                                                                                        |
| `explosionResistance` | 아니요        | 소수, 0~1                                           | `0`                  | 방어구 전용입니다. 폭발 피해에서 빼는 비율이며, `0.1`은 10퍼센트입니다. 착용한 부위들의 값을 더하고 `1`을 넘지 않게 합니다. 방어도 수치가 계산되기 전에 빠집니다.                                                                                                                                                                                                                                                                                                                    |
| `knockbackResistance` | 아니요        | 0~1 사이 소수                                       | `0`                  | 방어구 전용입니다. 아이템이 자기 슬롯에 입혀져 있는 동안 넉백 저항을 더하며, `0.6`은 60퍼센트, `1`이면 전혀 밀리지 않습니다. 착용자의 일반 넉백 저항에 더해지며 벗으면 사라집니다.                                                                                                                                                                                                                                                                                                   |
| `attractItems`        | 아니요        | 객체                                                | 없음                 | 매 틱 떨어진 아이템을 플레이어 쪽으로 끌어당깁니다. 방어구는 착용하는 동안, 다른 아이템은 주 손에 들고 있는 동안 작동합니다.                                                                                                                                                                                                                                                                                                                                                         |
| `heldSound`           | 아니요        | 소리 이름                                           | 없음                 | 아이템을 어느 손에든 들고 있는 플레이어에게 반복 재생되는 소리로, 광선검의 웅웅거림 같은 것이며, 아이템을 바꾸거나 집어넣으면 바로 멈춥니다. 들고 있는 본인만 최대 음량으로 방향 없이 듣습니다. `sounds.json`에는 파일을 지정하는 항목 외에 다른 항목이 필요 없습니다                                                                                                                                                                                                                |
| `script`              | 아니요        | 텍스트                                              | 없음                 | 우클릭할 때 실행할 스크립트입니다. [스크립팅](09-control-1.md#스크립팅)을 참고하세요. `runs`와 함께 설정할 수 있습니다. 결과가 `"cancel"`인 스크립트는 아이템의 쿨다운을 건너뜁니다                                                                                                                                                                                                                                                                                                  |
| `scriptFile`          | 아니요        | 경로                                                | 없음                 | 위와 같되, `scripts/` 아래의 `.js`로 끝나는 경로입니다. [스크립팅](09-control-1.md#스크립팅)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                            |
| `passesTurn`          | 아니요        | 불리언                                              | `false`              | `true`이면 일반 아이템에서 우클릭하면 `/rdplserver game pass`처럼 든 사람의 턴을 넘깁니다. `false`이면 우클릭으로 턴을 넘기지 않습니다. [번갈아 진행하기](08-game-modes.md#번갈아-진행하기)를 참고하세요                                                                                                                                                                                                                                                                             |
| `sleepingBag`         | 아니요        | 불리언                                              | `false`              | `true`이면 일반 아이템에서 블록 윗면을 우클릭하면 소지자가 그 위에 누워 자고, 침대처럼 밤을 넘깁니다. 스폰 지점은 바꾸지 않고 소모되지 않습니다. 잠을 잘 수 있는 곳에서만 작동하며, `locates`, `rolls`, `passesTurn`이 있으면 무시됩니다. `false`이면 우클릭해도 눕지 않습니다                                                                                                                                                                                                       |
| `requires`            | 아니요        | 모드 id 또는 팩 네임스페이스 목록                   | 없음                 | 모두 있지 않으면 파일을 건너뜁니다                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `weight`              | 아니요        | 0 이상의 숫자                                       | 없음                 | 이 아이템(블록이면 그 블록의 아이템)이 들고 다니는 무게. 무게 파일의 단위로 표시합니다. 모든 무게 파일 항목보다 우선합니다. [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게) 참고                                                                                                                                                                                                                                                                                            |
| `fireResistant`       | 아니요        | 불리언                                              | `false`              | `true`이면 떨어뜨린 아이템이 불이나 용암에 타지 않습니다.                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `rarity`              | 아니요        | `common`, `uncommon`, `rare`, `epic` 또는 채팅 색상 | `common`             | 아이템의 희귀도를 정하며 이름 색이 이에 따라 바뀝니다. `gold`나 `dark_purple` 같은 색상도 쓸 수 있습니다. 변형 자체의 `rarity`보다 우선합니다. 알 수 없는 이름이면 오류 로그를 남기고 아이템은 `common`이 됩니다                                                                                                                                                                                                                                                                     |
| `rarityWhen`          | 아니요        | 객체 목록                                           | 없음                 | 스택에 따라 달라지는 희귀도입니다. 각 항목은 위에서처럼 쓴 `rarity`와 `nbt`(스택의 `minecraft:custom_data`가 반드시 포함해야 하는 SNBT), `damage`(스택의 손상 값), 또는 둘 다를 가집니다. 일치하는 첫 항목이 `rarity`보다 우선합니다. 스택에 `minecraft:rarity` 구성 요소가 따로 있으면 그것을 유지합니다                                                                                                                                                                            |
| `glint`               | 아니요        | 불리언                                              | 변경 없음            | `true`: 아이템이 항상 인챈트 광택을 보입니다. `false`: 인챈트되어 있어도 절대 보이지 않습니다                                                                                                                                                                                                                                                                                                                                                                                        |
| `enchantability`      | 아니요        | 정수, 0 이상                                        | 변경 없음            | 테이블이 아이템에 주는 마법 부여의 수준입니다. 금은 22입니다. 아이템을 마법 부여 가능하게 만들지는 않습니다. 테이블은 여전히 쌓이지 않고 내구도가 있는 아이템, 또는 마법 부여 규칙이 허용한 아이템만 받으며, 그 아이템에 맞는 마법 부여만 제시합니다                                                                                                                                                                                                                                 |
| `full3d`              | 아니요        | 불리언                                              | `type`에 따름        | `true`: 도구나 검처럼 듭니다. `false`: 일반 아이템처럼 듭니다. 생성된 모델의 부모를 고르므로, 팩이 자체 아이템 모델을 제공하면 아무 일도 하지 않습니다                                                                                                                                                                                                                                                                                                                               |
| `attributes`          | 아니요        | 객체                                                | 없음                 | 아이템 고유 속성에 더할 속성 수정자입니다. 예: `{"attackDamage": 4}`. 자세히 쓰면 `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`처럼 `operation`(`0`은 더하기, `1`은 기본값에 곱하기, `2`는 합계에 곱하기)과 `slot`(`mainhand`, `offhand`, `feet`, `legs`, `chest`, `head`)도 정합니다. `slot`을 빼면 방어구는 방어구 슬롯을, 그 밖의 아이템은 주 손을 씁니다. 수정자는 아이템 고유 수정자에 더해지며, 이미 자체 속성 수정자를 가진 스택은 건드리지 않습니다. |
| `repair`              | 아니요        | `false`, 아이템 id, `#태그` 또는 `*`                | 없음                 | `false`이면 모루 수리를 거부하지만 같은 아이템 두 개는 여전히 합칠 수 있습니다. 문자열이면 그것이 아이템을 수리하며 바닐라 비용이 듭니다. `true`나 빈 문자열이면 오류 로그를 남기고 수리 규칙은 그대로 둡니다. 아이템 자체의 `repair`가 모루 규칙 파일보다 우선합니다. `bow`에서는 문자열이 이전과 같이 활 고유의 수리 재료로 남습니다.                                                                                                                                              |

### 폭죽

*아이템*

어떤 `type`의 아이템이든 `firework` 객체를 쓰면 우클릭으로 로켓을 쏘아 올립니다. 로켓은 바닐라의 것이라 비행, 바닐라 폭발, 피해가 평소처럼 동작하고, 그 위에 아이템 고유의 입자 폭발이 더해집니다.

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

| 키           | 필수   | 값                     | 기본값   | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------ | ------ | ---------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | 아니요 | 객체                   | 없음     | 아이템을 우클릭하면 폭죽을 쏘아 올리거나 터뜨립니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `replaceUse` | 아니요 | 불리언                 | `false`  | `false`: 자기 우클릭 동작이 있는 아이템(음식, 음료, 도구, `rolls`, `locates` 등)은 그것을 유지하며, 폭죽은 웅크리고 있을 때만 발사됩니다. 자기 사용 동작이 없는 아이템은 그냥 클릭해도 발사됩니다. `true`: 그냥 클릭하면 항상 발사되고 아이템 본래의 사용 동작은 사라집니다                                                                                                                                                                                                                                                       |
| `mode`       | 아니요 | `launch` 또는 `burst`  | `launch` | `launch`: 로켓이 `flight` 동안 올라가다 터집니다. `burst`: 로켓이 목표 지점에서 즉시 터집니다                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `on`         | 아니요 | `block`, `air`, `both` | `block`  | `block`: 블록을 우클릭하면 로켓이 바닐라처럼 클릭한 면에 섭니다. `air`: 공중에서 우클릭하면 시선 방향으로 2블록 나아간 곳에서 시작합니다. `both`: 둘 다                                                                                                                                                                                                                                                                                                                                                                           |
| `flight`     | 아니요 | `0`~`3`의 정수         | `1`      | 바닐라와 같은 비행 시간이며, `1`이 약 1초입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `consume`    | 아니요 | 불리언                 | `true`   | `true`이면 발사할 때마다 아이템을 하나 씁니다. 크리에이티브에서는 쓰지 않습니다. `false`이면 아이템을 쓰지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                               |
| `dispense`   | 아니요 | 불리언                 | `true`   | `true`이면 발사기가 아이템을 로켓으로 쏩니다. `launch`는 바라보는 쪽으로, `burst`는 앞의 블록에서 터집니다. `false`이면 발사기는 `firework`가 없을 때처럼 아이템을 떨어뜨립니다                                                                                                                                                                                                                                                                                                                                                   |
| `explosions` | 아니요 | 목록                   | 없음     | 바닐라 폭발이며, 각각 아래 키를 가집니다. 빈 목록은 바닐라 폭발도 바닐라 피해도 없다는 뜻입니다                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `detonate`   | 아니요 | 함수 id 또는 객체      | 없음     | 로켓이 터질 때마다 로켓의 위치에서 서버가 실행하는 함수입니다. 같은 순간에 `firework_burst` 스크립트 이벤트도 발생합니다. 어떤 팩도 제공하지 않는 함수는 로그에 남고 아무것도 실행되지 않습니다. 객체 형태는 `runs`, `script` 또는 `scriptFile`, `args`, `include`를 받으며 모두 선택 사항입니다. 형식은 [정의 어디에서나 쓰는 스크립트](09-control-1.md#정의-어디에서나-쓰는-스크립트)와 같습니다. 함수가 먼저 실행되고 그다음 스크립트가 실행되며, `pos`가 바인딩됩니다. 실패한 스크립트는 로그에 남고 아무것도 바꾸지 않습니다 |
| `burst`      | 아니요 | 객체 또는 객체 목록    | 없음     | 아이템 고유의 폭발: 터질 때 로켓의 위치에서 흩어지는 아이템 입자입니다. 객체 하나는 항목이 하나인 목록으로 취급됩니다                                                                                                                                                                                                                                                                                                                                                                                                             |

**`explosions` 항목의 키**

| 키                 | 필수   | 값                                                     | 기본값                         | 설명                                                                   |
| ------------------ | ------ | ------------------------------------------------------ | ------------------------------ | ---------------------------------------------------------------------- |
| `shape`            | 아니요 | `small_ball`, `large_ball`, `star`, `creeper`, `burst` | `small_ball`                   | 그 폭발의 바닐라 모양                                                  |
| `colors`, `fade`   | 아니요 | 16진수 색 목록                                         | `colors`는 흰색, `fade`는 없음 | 색과 그 색에서 변해 가는 색이며, 바닐라 염료와 같습니다                |
| `trail`, `twinkle` | 아니요 | 불리언                                                 | `false`                        | `true`이면 바닐라의 꼬리와 반짝임을 줍니다. `false`이면 둘 다 없습니다 |

**`burst` 항목의 키**

| 키         | 필수                   | 값                                     | 기본값                                         | 설명                                                                                                                                                                                                                                                                             |
| ---------- | ---------------------- | -------------------------------------- | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | 예                     | 아이템 이름                            | 없음                                           | 입자가 아이콘으로 보여 주는 아이템. 없으면 그 항목은 로그에 오류를 남기고 제외됩니다                                                                                                                                                                                             |
| `texture`  | 아니요                 | 텍스처 경로                            | 없음                                           | 아이템 대신 텍스처에서 그린 입자입니다. `mypack:particle/popcorn`은 `assets/mypack/textures/particle/popcorn.png`를 뜻합니다. 클라이언트에 RDPL이 있어야 하며, 없는 클라이언트에서는 이 항목의 입자가 보이지 않습니다. `particle`과 `texture`를 함께 쓰면 `texture`가 사용됩니다 |
| `count`    | 아니요                 | `1`~`200`의 정수                       | `40`                                           | 입자 수                                                                                                                                                                                                                                                                          |
| `speed`    | 아니요                 | 실수                                   | `0.3`                                          | 입자 속도, 틱당 블록 수                                                                                                                                                                                                                                                          |
| `pattern`  | 아니요                 | `sphere`, `ring`, `fountain`, `points` | `sphere`                                       | `sphere`: 모든 방향. `ring`: 수평으로 납작한 원. `fountain`: 위로 향한 원뿔. `points`: `points` 목록                                                                                                                                                                             |
| `points`   | `pattern: points`일 때 | `[x, y, z]` 목록                       | 없음                                           | 점마다 입자 하나를, 그 방향으로 `speed`에 맞춰 날립니다. `count`는 무시됩니다. 쓸 수 있는 점이 없으면 그 항목은 제외됩니다                                                                                                                                                       |
| `spread`   | 아니요                 | `0`~`1`의 실수                         | `0`                                            | 각 방향에 더하는 무작위 흔들림                                                                                                                                                                                                                                                   |
| `delay`    | 아니요                 | `0`~`40`의 정수                        | `0`                                            | 폭발한 뒤 몇 틱 만에 이 항목이, 로켓이 터진 자리에서 발동하는지                                                                                                                                                                                                                  |
| `sound`    | 아니요                 | 소리 이름                              | `explosions`가 비어 있으면 폭발음, 아니면 없음 | 폭발 시 서버가 재생하는 소리. 바닐라 폭발은 자기 소리를 냅니다                                                                                                                                                                                                                   |

**어떤 모양이든 데이터입니다.** `points` 패턴은 적어 준 방향을 그대로 쓰므로 하트, 글자, 옥수수 알갱이의 고리도 코드가 필요 없습니다. 모양에 필요한 만큼 항목을 주고, `delay`를 쓰면 차례로 그릴 수 있습니다.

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

**폭죽 제작**

팩은 로켓과 별을 각자의 조합법으로 만들 수 있습니다. 이 조합법은 동적이므로 조합법 책이나 JEI에는 나타나지 않습니다. 제작된 로켓은 격자에서 얻은 비행과 바닐라 폭발로 발사되며, 아이템의 `firework` 객체의 `flight`와 `explosions`는 쓰지 않습니다. 다만 자체 `burst` 항목은 여전히 그 객체에서 가져옵니다. 별이 없는 제작 로켓에는 바닐라 폭발이 없으며, 바닐라와 같이 `explosions`도 추가되지 않습니다.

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

**폭죽 로켓 조합법의 키**

| 키          | 필수   | 값                                       | 기본값                                | 하는 일                                                                                                                         |
| ----------- | ------ | ---------------------------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | 예     | `resourcedatapackloader:firework_rocket` | 없음                                  | 조합법 종류                                                                                                                     |
| `result`    | 아니요 | `id`와 `count`를 가진 아이템 객체        | `minecraft:firework_rocket`, 개수 `3` | 제작되는 로켓                                                                                                                   |
| `paper`     | 아니요 | 아이템 객체                              | `minecraft:paper`                     | 격자가 받는 종이 한 장                                                                                                          |
| `powder`    | 아니요 | 아이템 객체                              | `minecraft:gunpowder`                 | 비행: 격자에 있는 화약의 개수이며, `1`부터 `maxPowder`까지입니다                                                                |
| `star`      | 아니요 | 아이템 객체                              | `minecraft:firework_star`             | 격자의 별마다 `Explosion`에서 가져온 바닐라 폭발을 더합니다. 폭발이 없는 별은 아무것도 더하지 않습니다. 별은 몇 개든 가능합니다 |
| `maxPowder` | 아니요 | 정수 `1`~`3`                             | `3`                                   | 격자가 받는 화약의 최대 개수                                                                                                    |

**폭죽 별 조합법의 키**

| 키                    | 필수   | 값                                                         | 기본값                                                               | 하는 일                                                                                                                      |
| --------------------- | ------ | ---------------------------------------------------------- | -------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `type`                | 예     | `resourcedatapackloader:firework_star`                     | 없음                                                                 | 조합법 종류                                                                                                                  |
| `result`              | 아니요 | `id`와 `count`를 가진 아이템 객체                          | `minecraft:firework_star`, 개수 `1`                                  | 제작되는 별                                                                                                                  |
| `powder`              | 아니요 | 아이템 객체                                                | `minecraft:gunpowder`                                                | 격자에 정확히 하나 있으면 새 별을 만듭니다. 없으면 격자는 결과 아이템의 별 하나를 페이드시키며, 그 염료가 페이드 색이 됩니다 |
| `shapes`              | 아니요 | `ingredient`와 `shape`를 가진 객체 목록                    | 화염 장약 `large_ball`, 금 조각 `star`, 머리 `creeper`, 깃털 `burst` | 모양입니다. 나열한 `shapes`는 바닐라 목록을 대체합니다. 격자에는 모양 아이템이 최대 하나입니다                               |
| `shapes[].ingredient` | 예     | 아이템 객체                                                | 없음                                                                 | 모양을 주는 아이템                                                                                                           |
| `shapes[].shape`      | 예     | `small_ball`, `large_ball`, `star`, `creeper` 또는 `burst` | 없음                                                                 | 주는 바닐라 모양                                                                                                             |
| `flicker`             | 아니요 | 아이템 객체                                                | `minecraft:glowstone_dust`                                           | 바닐라 반짝임을 더합니다. 격자에 최대 하나입니다                                                                             |
| `trail`               | 아니요 | 아이템 객체                                                | `minecraft:diamond`                                                  | 바닐라 잔상을 더합니다. 격자에 최대 하나입니다                                                                               |

격자의 염료가 바닐라와 같이 색을 정합니다. 팩의 별 아이템은 바닐라 별과 같은 색과 모양 툴팁을 보여 줍니다. 두 키에 맞는 재료, 예를 들어 화약이면서 별이기도 한 재료는 먼저 확인되는 키에 맞으므로, 화약과 별 재료가 겹치는 경우는 지원하지 않습니다.

**발동 조건은 우클릭입니다.** 던지기와 때리기는 발동 조건이 아닙니다. 그것을 나타내는 아이템 키가 없기 때문입니다. `cooldown`은 일반 아이템 키이며 발사 뒤에 적용됩니다. `explosions`가 있는 로켓은 바닐라 로켓과 똑같이 주변 생물에게 피해를 주고, 빈 목록이면 피해가 없습니다. 겉날개 가속은 다루지 않습니다.

### 아이템 변형 키

*아이템*

| 키           | 필수        | 값                                   | 기본값   | 설명                                                                                                                                                                                                            |
| ------------ | ----------- | ------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | 아니요      | 1~64                                 | `64`     | 스택 크기                                                                                                                                                                                                       |
| `rarity`     | 아니요      | `common`, `uncommon`, `rare`, `epic` | `common` | 툴팁의 이름 색                                                                                                                                                                                                  |
| `healAmount` | 음식        | 정수, 반 칸 닭다리                   | `0`      | 회복하는 허기                                                                                                                                                                                                   |
| `saturation` | 음식        | 소수                                 | `0.0`    | 회복하는 포화도                                                                                                                                                                                                 |
| `tags`       | 아니요      | 태그 id 목록                         | 없음     | 이 변형이 기록되는 아이템 태그이며 태그 파일은 자동으로 생성됩니다                                                                                                                                              |
| `potion`     | 음식, 음료  | `potion,duration,amplifier`          | 없음     | 변형을 먹거나 마실 때 적용되는 효과. 네 번째 부분 `true`는 환경 효과로 만듭니다. 이로운 효과는 툴팁에서 초록색으로 이름이 표시되고 증폭이 0보다 크면 로마 숫자가 뒤따르며, 어떤 효과도 파티클을 보이지 않습니다 |
| `potions`    | food, drink | 객체 목록                            | 없음     | 변형을 먹거나 마실 때 적용되는 여러 효과입니다. 각 항목은 `potion`(효과 이름), `duration`(틱, 기본 `200`), `amplifier`(기본 `0`), `chance`(퍼센트, 기본 `100`; 각 항목이 따로 굴림)을 가집니다                  |

### 무기

*아이템*

아이템은 게임 기본값인 `3.0`블록보다 멀리 닿게 하거나, 대상 주변의 몹에게도 피해를 주거나, 연속 공격의 단계를 차례로 밟게 할 수 있습니다. 키는 아이템 파일의 `attackSpeed` 옆에 씁니다. 예시에서는 나머지 키를 생략했습니다.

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

`attackReach`는 주 손에 든 아이템으로 친 타격이 닿는 거리이며 단위는 블록입니다. `0`보다 크고 `64` 이하여야 합니다. 몹을 오른쪽 클릭할 때도 적용됩니다. 크리에이티브 모드의 추가 사거리는 그 위에 그대로 더해지며, 블록은 게임이 허용하는 거리까지만 닿습니다.

`sweep`은 타격이 최대 강도, 즉 공격 쿨다운의 90%를 넘어 명중했을 때 대상 주변의 다른 몹에게도 피해를 줍니다. 키는 다음과 같습니다.

| 키       | 필수   | 값                             | 기본값 | 설명                                |
| -------- | ------ | ------------------------------ | ------ | ----------------------------------- |
| `shape`  | 아니요 | `box`, `arc`, `line`, `circle` | `box`  | 몹을 고르는 모양. 아래를 참고하세요 |
| `reach`  | 아니요 | 소수, 0.1에서 64               | `3.0`  | 모양이 닿는 거리(블록)              |
| `angle`  | 아니요 | 소수, 1에서 360                | `90.0` | `arc`에서 부채꼴의 너비(도)         |
| `width`  | 아니요 | 소수, 0.1에서 64               | `1.0`  | `line`에서 띠의 너비(블록)          |
| `damage` | 아니요 | 소수, 0에서 10                 | `0.5`  | 각 몹이 받는, 타격 피해에 대한 비율 |

- `box`는 게임 자체의 휩쓸기입니다. 대상 옆에 있고 플레이어로부터 아이템의 `attackReach` 이내(없으면 `3.0`)인 몹이 대상입니다. 나머지 키는 무시됩니다.
- `arc`는 플레이어 앞의 부채꼴로, 너비가 `angle`도, 길이가 `reach`블록입니다. 플레이어와 거의 같은 높이의 몹이 대상입니다.
- `line`은 플레이어의 시선을 따라 너비 `width`블록, 길이 `reach`블록으로 뻗는 띠입니다.
- `circle`은 플레이어로부터 `reach`블록 이내에 있는 거의 같은 높이의 모든 몹으로, 앞이든 뒤든 대상이 됩니다.

`combo`는 `window`틱 이내에 이어서 친 타격이 한 번마다 `steps`의 단계를 차례로 밟고, 마지막 단계 뒤에는 처음부터 다시 시작하게 합니다.

| 키       | 필수   | 값               | 기본값 | 설명                                                    |
| -------- | ------ | ---------------- | ------ | ------------------------------------------------------- |
| `window` | 아니요 | 정수, 틱, 1 이상 | `30`   | 연속으로 치는 것으로 인정되는, 두 타격 사이의 최대 간격 |
| `steps`  | 예     | 단계 목록        |        | 타격 한 번에 단계 하나. 최소 하나                       |

각 단계의 키는 다음과 같습니다.

| 키       | 필수   | 값              | 기본값           | 설명                                                           |
| -------- | ------ | --------------- | ---------------- | -------------------------------------------------------------- |
| `damage` | 아니요 | 소수, 0에서 100 | `1.0`            | 방어구 계산 전에 타격 피해에 곱하는 배율                       |
| `sweep`  | 아니요 | 객체            | 아이템의 `sweep` | 이 타격에 한해 아이템의 `sweep`을 대체하며, 키는 위와 같습니다 |

콤보가 진행되고 휩쓸기가 일어나는 것은 최대 강도의 타격뿐입니다. 더 약한 타격은 콤보를 초기화하고, 단계 피해도 휩쓸기도 받지 못합니다. 진행 상황은 플레이어마다 메모리에만 보관되며 저장되지 않습니다. 접속 종료, 다른 아이템으로 바꾸기, `window` 경과가 있으면 초기화됩니다. 휩쓸기는 플레이어, 대상, 아군, 관전자, 마커 갑옷 거치대에는 닿지 않으며, 각 몹은 단계 배율을 곱한 뒤의 타격에 `damage`를 곱한 만큼 피해를 받습니다. 기본 피해가 대상의 직전 피해보다 크지 않은 타격은 단계 배율이 적용되기 전에 피해 무적 시간에 막히므로 단계로 올릴 수 없습니다. 공격 속도가 2 이상일 때만 해당됩니다.

`fireSeconds`는 아이템의 타격이 맞을 때마다 대상을 그 초 동안 불태웁니다. 온전한 초 단위이며 `0` 이상입니다. `fireSkips`는 불이 붙지 않는 몹을 id나 종류로 나열하며, `finisher.targets`와 함께 적습니다(예: 스켈레톤에 finisher를 걸 때 `"fireSkips": ["#skeleton"]`). `fireSeconds`가 없으면 아무 일도 하지 않으며 로그에 그렇게 남습니다.

`finisher`는 같은 틱이 끝날 때, 게임 자체의 타격이 완전히 들어간 뒤에 두 번째 타격을 한 번 더 줍니다. 넉백, 휩쓸기, 내구도 소모도 그대로 따릅니다. 그 시점에 아직 살아 있는 대상에게만 작용하며, `targets`에 적힌 몹에 한해서만 작용합니다.

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| 키           | 필수   | 값                                   | 기본값    | 설명                                                                                                                                |
| ------------ | ------ | ------------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | 예     | 엔티티 ID 목록                       |           | 마무리 타격을 받을 몹. 몹은 모두 ID로 나열합니다. `#monster`, `#creature`, `#ambient`, `#water_creature` 같은 종류도 쓸 수 있습니다 |
| `health`     | 아니요 | 0보다 큰 소수                        | 없음      | 먼저 대상의 체력을 이 값으로 설정합니다                                                                                             |
| `damage`     | 아니요 | 0보다 큰 소수                        | 없음      | 그다음 공격자 없이 이만큼의 피해를 줍니다                                                                                           |
| `damageType` | 아니요 | 피해 종류 이름                       | `generic` | 그 피해의 종류입니다. 네임스페이스가 없는 이름은 `minecraft:`가 되므로, 팩 고유의 피해 종류도 쓸 수 있습니다                        |
| `push`       | 아니요 | `{ "horizontal": 0, "vertical": 0 }` | 없음      | 좌우로는 `horizontal`까지, 위로는 `vertical`까지 무작위로 밀어냅니다. 둘 다 0에서 100 사이입니다                                    |

플레이어 자신의 타격은 그대로 남으므로, 마무리 타격으로 죽은 몹도 플레이어의 킬로 칩니다. 경험치와 플레이어 킬 드롭을 주며, [몹 드롭](04-crafting-loot-and-trade.md#몹-드롭)의 `damageTypes` 항목은 마무리 타격의 피해 종류를 봅니다. 틱이 끝나기 전에 죽거나 월드를 떠난 대상은 건너뜁니다.

```json
{
 "onHit": [
 { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
 ]
}
```

`onHit`는 맞은 타격마다 굴리는 효과를 나열합니다. 항목마다 타격 한 번에 자체 `chance`를 한 번 굴립니다. 물약은 대상에게 가고, `radius`가 0보다 크면 대상에서 그 블록 거리 안의 모든 생물에게도 갑니다. 플레이어, 팀원, 관전자, 마커 갑옷 거치대에게는 가지 않습니다. `extraDamage`는 대상의 타격에 더해지고, 반경 안의 생물 각각에게 따로 들어가므로 대상이 두 번 맞지는 않습니다. 범위 피해는 아이템을 다시 발동시키지 않습니다. `swept`가 참이면 `sweep`으로 피해를 입은 모든 생물에게도 물약을 줍니다.

| 키            | 필수   | 값                  | 기본값  | 설명                                                                                        |
| ------------- | ------ | ------------------- | ------- | ------------------------------------------------------------------------------------------- |
| `potion`      | 아니요 | 물약 id             | 없음    | 적용할 효과입니다. 피해만 줄 때는 빼세요. `potion`도 `extraDamage`도 없는 항목은 건너뜁니다 |
| `duration`    | 아니요 | 정수, 틱, 1 이상    | `100`   | 효과가 지속되는 시간입니다                                                                  |
| `amplifier`   | 아니요 | 정수, 0 이상        | `0`     | 효과 레벨에서 1을 뺀 값입니다                                                               |
| `chance`      | 아니요 | 소수, 0~1           | `1.0`   | 맞은 타격마다의 확률입니다                                                                  |
| `radius`      | 아니요 | 소수, 0~16          | `0`     | `0`이면 대상에게만 적용합니다                                                               |
| `extraDamage` | 아니요 | 소수, 0~100         | `0`     | 타격에 더해지며, 반경 안의 생물 각각에게도 줍니다                                           |
| `swept`       | 아니요 | `true` 또는 `false` | `false` | `sweep`으로 피해를 입은 생물에게도 물약을 줍니다                                            |
| `particles`   | 아니요 | 입자 이름           | 없음    | 영향받는 생물마다 나타나는 입자이며, 모든 클라이언트에 보입니다                             |
| `sound`       | 아니요 | 소리 id             | 없음    | 대상에게서 한 번 재생됩니다                                                                 |

`unbreakable`은 아이템의 내구도를 없애므로 절대 닳지 않으며 내구도 막대도 보이지 않습니다. `noBlockBreak`는 아이템을 주손에 든 동안 생존과 창의 모드 모두에서 블록이 부서지지 않게 합니다. 둘 다 RDPL 아이템과 파생 아이템에서 동작합니다.

```json
{
 "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
 "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap`은 `tool` 아이템에서 작동합니다. 사용 키를 누르고 있다가 놓으면, 누른 시간에 따라(최대 `maxTicks`까지) 플레이어가 바라보는 쪽으로 튀어 나갑니다. `minTicks`보다 일찍 놓으면 아무 일도 없습니다. 충전하는 동안에는 활을 당길 때처럼 걸음이 느려집니다. `landingSlam`은 무기 키가 있는 아이템이면 어떤 것에서도 작동합니다. 아이템을 주 손에 든 동안 공중에 머문 시간을 세고, `minAirTicks` 이상 공중에 있다가 착지하면 플레이어, 팀원, 관전자, 마커 갑옷 거치대를 제외한 `radius` 블록 안의 모든 생물이 공중 시간 대비 `fullAirTicks`(최대 1)만큼의 `damage`를 받고, 물약을 받고, 밀려나고 떠오릅니다. 평범한 점프는 공중에 약 12틱 머무르므로, 모든 점프가 내려찍기가 되기를 원하지 않는다면 `minAirTicks`를 그보다 높게 두세요. 두 키는 서로 독립적입니다.

| 키                         | 필수   | 값                  | 기본값 | 설명                                                                                  |
| -------------------------- | ------ | ------------------- | ------ | ------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | 아니요 | 정수, 0 이상        | `10`   | 놓을 때 도약이 일어나기 전까지 누르고 있어야 하는 틱입니다                            |
| `chargeLeap.maxTicks`      | 아니요 | 정수, 1 이상        | `40`   | 완전한 도약에 필요한 누르는 틱입니다. `minTicks`보다 낮으면 `minTicks`까지 올라갑니다 |
| `chargeLeap.upward`        | 아니요 | 소수, 0~8           | `1.25` | 완전히 충전했을 때의 위쪽 속도입니다                                                  |
| `chargeLeap.forward`       | 아니요 | 소수, 0~8           | `1.0`  | 완전히 충전했을 때의 앞쪽 속도입니다                                                  |
| `chargeLeap.cooldown`      | 아니요 | 정수, 틱, 0 이상    | `0`    | 도약 후 아이템에 걸리는 쿨다운입니다                                                  |
| `chargeLeap.onGround`      | 아니요 | `true` 또는 `false` | `true` | 땅에 서 있을 때만 충전이 시작되고 도약합니다                                          |
| `landingSlam.radius`       | 아니요 | 소수, 0.5~32        | `6`    | 플레이어 주변의 블록 반경입니다                                                       |
| `landingSlam.damage`       | 아니요 | 소수, 0~1000        | `0`    | 공중 시간이 가득 찼을 때의 피해입니다                                                 |
| `landingSlam.minAirTicks`  | 아니요 | 정수, 1 이상        | `5`    | 내려찍기에 필요한 공중 시간입니다                                                     |
| `landingSlam.fullAirTicks` | 아니요 | 정수, 1 이상        | `35`   | 최대 피해에 필요한 공중 시간입니다. `minAirTicks`보다 낮으면 그 값까지 올라갑니다     |
| `landingSlam.potion`       | 아니요 | 물약 id             | 없음   | 맞은 생물마다 주는 효과입니다                                                         |
| `landingSlam.duration`     | 아니요 | 정수, 틱, 1 이상    | `100`  | 효과의 길이입니다                                                                     |
| `landingSlam.amplifier`    | 아니요 | 정수, 0 이상        | `0`    | 효과 레벨에서 1을 뺀 값입니다                                                         |
| `landingSlam.knockback`    | 아니요 | 소수, 0~16          | `0`    | 플레이어에게서 밀어냅니다. 넉백 저항이 이를 줄입니다                                  |
| `landingSlam.lift`         | 아니요 | 소수, 0~4           | `0`    | 생물마다 위로 미는 힘입니다                                                           |
| `landingSlam.particles`    | 아니요 | 입자 이름           | 없음   | 플레이어 발밑의 입자이며, 모든 클라이언트에 보입니다                                  |
| `landingSlam.sound`        | 아니요 | 소리 id             | 없음   | 플레이어 발밑에서 한 번 재생됩니다                                                    |

`bow`는 여러분만의 활입니다. 모든 키는 선택 사항이며, 키가 하나도 없는 `bow`는 바닐라 활과 같습니다.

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

| 키           | 필수   | 값                              | 기본값    | 설명                                                                                                                                           |
| ------------ | ------ | ------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | 아니요 | 정수, 0 이상                    | `384`     | 부서지기 전까지의 발사 횟수입니다. `0`이면 절대 닳지 않습니다                                                                                  |
| `repair`     | 아니요 | 아이템 id, 또는 `#`과 광석 이름 | 없음      | 모루에서 수리하는 것입니다. `#gemRuby` 같은 광석 이름은 그 광석 사전 이름을 가진 아무 아이템이나 받습니다                                      |
| `damage`     | 아니요 | 소수, 0 이상                    | `1.0`     | 화살의 기본 피해에 곱합니다. 힘은 바닐라처럼 그 위에 더해집니다                                                                                |
| `velocity`   | 아니요 | 소수, 0 이상                    | `1.0`     | 화살의 속도에 곱합니다. 더 빠른 화살은 바닐라처럼 더 세게 맞힙니다                                                                             |
| `drawTime`   | 아니요 | 소수, 0.05 이상                 | `1.0`     | 완전히 당기는 데 걸리는 20틱에 곱합니다. `0.5`면 10틱에 당깁니다. 당기는 애니메이션도 이를 따르므로 모델의 `pull` 값은 여전히 0~1로 움직입니다 |
| `inaccuracy` | 아니요 | 소수, 0 이상                    | `1.0`     | 화살이 빗나가는 정도입니다. `0`이면 곧게 날아갑니다                                                                                            |
| `ammo`       | 아니요 | 아이템 id 목록                  | 아무 화살 | 이 아이템들만 활을 장전합니다. 화살 아이템이 아닌 것은 일반 화살을 쏘며, 일반 화살로 주워집니다                                                |

다른 유형의 아이템에 있는 `bow` 키는 로그에 남고 무시됩니다. 모델은 여러분이 만듭니다. 바닐라 활의 모델처럼 `pull`과 `pulling` 오버라이드를 주면 됩니다.

### 파생 아이템

*아이템*

`<namespace>/items/*.json`

파생 아이템은 다른 아이템의 동작을 그대로 이어받아 움직이는 독립된 아이템입니다. 엔티티 변형이 `entity`로 원본을 지정하듯, 여기서는 `item`으로 원본 아이템을 지정합니다. 파일에는 원본 아이템의 클래스와 필드를 복사한 사본이 들어가며, 그 사본은 자체 레지스트리 이름으로 등록됩니다. 원본 아이템은 바뀌지 않습니다. 이후 `components`로 아이템의 컴포넌트 능력치를 바꾸고, `set`으로 필드를 바꾸고, `returns`로 메서드가 고정값을 반환하게 하고, `addTo`로 아이템을 Mod의 컬렉션에 넣을 수 있습니다. 아이템에만 적용되며, 원본이 블록 아이템이면 로그에 기록된 뒤 제외됩니다. 파생 블록은 지원하지 않습니다. 아이템 모델은 다른 아이템과 같이 `assets/<ns>/models/item/<name>.json`에서 가져옵니다.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| 키            | 필수   | 값                                  | 기본값 | 설명                                                                                                                                               |
| ------------- | ------ | ----------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | 예     | `<mod>:<item>`                      |        | 복사할 아이템입니다. 파생 아이템을 읽을 때 이미 등록되어 있어야 하므로, 그 아이템을 제공하는 Mod에는 `requires`를 사용하세요                       |
| `components`  | 아니요 | 컴포넌트 이름과 값의 객체           | 없음   | 아이템의 컴포넌트 능력치를 바꿉니다. 아래 `components` 참고                                                                                        |
| `set`         | 아니요 | 점으로 구분한 필드 경로와 값의 객체 | 없음   | 사본의 실제 필드를 씁니다. 아래 `set` 참고                                                                                                         |
| `returns`     | 아니요 | 메서드 이름과 상수의 객체           | 없음   | 사본의 메서드가 상수를 반환하게 합니다. 아래 `returns` 참고                                                                                        |
| `calls`       | 아니요 | 메서드 이름과 스크립트의 객체       | 없음   | 메서드가 호출될 때 스크립트를 실행합니다. 아래 `calls` 참고                                                                                        |
| `addTo`       | 아니요 | `<fully.qualified.Class>.<member>`  | 없음   | 새 아이템을 다른 클래스의 정적 컬렉션에 추가합니다. 아래 `addTo` 참고                                                                              |
| `name`        | 아니요 | 텍스트                              | 없음   | 표시 이름입니다. 아이템의 `minecraft:item_name` 컴포넌트로 설정됩니다. `returns`에 `getName` 항목이 있으면 그쪽이 우선하며, 로그에 경고가 남습니다 |
| `creativeTab` | 아니요 | 탭 이름                             | 없음   | 아이템이 나타날 탭입니다                                                                                                                           |
| `requires`    | 아니요 | Mod ID 배열                         | 없음   | 나열된 Mod 중 하나라도 로드되지 않으면 아이템을 제외합니다                                                                                         |
| `inherits`    | 아니요 | 부모 아이템 파일                    | 없음   | 부모의 키를 물려받습니다. 자식의 `components`, `set`, `returns`는 부모의 것을 통째로 대체하며, 병합되지 않습니다                                   |

파생 아이템에서도 다음 키는 평소와 같은 뜻을 가집니다: `curioSlot`(옛 이름 `bauble` 포함), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile`, `needs`. `cooldown`, `firework`, `runs`, `script`, `scriptFile` 또는 `needs`가 있는 파생 아이템은 공중이든 블록 위든 우클릭할 때 원본 아이템 고유의 사용 뒤에 이것들을 실행하며, `"cancel"`을 반환하는 스크립트는 쿨다운을 건너뜁니다.

다음 키는 파생 아이템에서 아무 일도 하지 않습니다. RDPL 아이템 클래스에 속하는 키이며, 사본은 그 클래스를 갖고 있지 않기 때문입니다. 들어 있는 키는 각각 한 번만 로그에 남고 무시됩니다: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock`, `holds`. 효과가 있는 키라면 그 효과는 이미 원본 아이템에 있거나, `components`, `set`, `returns`로 직접 써야 합니다.

#### 필드와 메서드 이름

필드와 메서드는 바닐라 이름으로 씁니다: `tier`, `isFoil`, `getEnchantmentValue`. 이름은 먼저 원본 아이템의 클래스에서 찾고, 그다음 위쪽의 각 상위 클래스에서 찾습니다. 처음 맞는 것을 사용합니다. 메서드는 인터페이스의 기본 메서드를 맨 마지막에 찾습니다.

매개변수 목록이 다른 메서드가 여러 개 있으면, 괄호 안에 매개변수 타입을 넣어 이름을 지정해야 합니다. 클래스는 단순 이름을 쓰고 공백은 넣지 않습니다: `getName(ItemStack)`, 매개변수가 두 개면 `name(type,type)`. 같은 이름의 메서드가 하나뿐이면 이름만으로 충분합니다. 이름이 모호하면 로그에 후보가 나열됩니다. 어디에도 맞지 않는 이름은 로그에 기록되고 그 항목은 건너뜁니다.

이전 버전의 팩이 계속 읽히도록 예전 이름도 별칭으로 받아들입니다:

| 위치      | 별칭                    | 읽는 이름                             |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | 도구 재질 안의 `enchantmentValue`     |
| `set`     | `maxUses`               | 도구 재질 안의 `uses`                 |
| `set`     | `efficiency`            | 도구 재질 안의 `speed`                |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

1.21.1 아이템의 대부분은 필드가 아니라 데이터 컴포넌트에 담겨 있습니다. 피해를 얼마나 받는지, 희귀도가 어떤지, 빛나는지, 인챈트가 되는지, 도구가 무엇을 캐는지가 그렇습니다. `components`는 컴포넌트 이름과 값의 객체입니다. 각 값은 그 컴포넌트의 코덱이 읽으므로, `/give` 명령이나 데이터 팩 아이템에서 쓰는 것과 똑같이 JSON으로 씁니다. `"minecraft:max_damage": 2000`은 도구가 받는 피해의 한도를 정하고, `"minecraft:tool": { ... }`은 규칙이 든 도구 컴포넌트 전체를 씁니다. 이름은 등록된 컴포넌트 이름이며, Mod가 등록한 것도 포함됩니다.

사본은 원본 아이템의 컴포넌트로 시작하고, 여기 적은 항목이 각각 하나씩 대체합니다. 값을 `null`로 주면 그 컴포넌트가 사본에서 제거됩니다. 예를 들어 `"minecraft:tool": null`은 맨손보다 빠르게 캘 수 없는 곡괭이를 만듭니다. 코덱이 있는 컴포넌트가 아닌 이름이나 코덱이 거부하는 값은 코덱의 메시지와 함께 로그에 기록되고, 그 항목만 제외됩니다. 나머지 항목은 그대로 적용됩니다.

도구와 방어구의 능력치는 아이템을 만들 때 컴포넌트로 읽히므로, `tier` 객체를 바꿔도 달라지지 않습니다. 대신 `components`에 `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` 등을 쓰세요.

#### `set`

`set`은 실제 필드만 받습니다. 점으로 구분한 필드 경로와 값의 객체입니다. `"tier": ...`는 사본의 `tier` 필드를 씁니다. `"tier.enchantmentValue": 30`은 `tier`가 가진 객체 안으로 들어가 거기에 씁니다. 정적 필드는 쓰지 않습니다. 모든 아이템이 같은 값을 공유하게 되기 때문입니다. 컴포넌트에 해당하는 것은 `set`이 아니라 `components`에 씁니다.

| JSON 값              | 필드 타입                                         | 비고                                                                                                 |
| -------------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| 숫자                 | `int`, `long`, `short`, `byte`, `float`, `double` | 정수 타입에는 정수만 쓸 수 있으며, 값이 타입 범위에 들어가야 합니다                                  |
| `true`, `false`      | `boolean`                                         |                                                                                                      |
| 문자열               | `String`, `char`                                  | `char`는 한 글자짜리 문자열을 받습니다                                                               |
| 문자열               | 열거형                                            | 상수 이름입니다. 대문자든 소문자든 상관없습니다                                                      |
| 문자열               | 도구 재질                                         | 콜론이 없는 바닐라 도구 재질 이름입니다: `wood`, `stone`, `iron`, `gold`, `diamond` 또는 `netherite` |
| 문자열               | `ResourceLocation`                                | `mod:name`                                                                                           |
| 문자열               | `Component`                                       | 있는 그대로 쓰는 일반 텍스트입니다                                                                   |
| 문자열               | `ItemStack`                                       | 팩 파일에서 다른 곳의 스택을 쓰는 방식과 같습니다. 비어 있으면 안 됩니다                             |
| 문자열               | `Item`, `Block`, `Potion` 같은 레지스트리 항목    | 레지스트리 이름입니다. 등록되어 있어야 합니다. 이런 항목의 `Holder<T>`와 `Supplier<T>` 필드도 됩니다 |
| 배열                 | 배열, 또는 `List`, `Set`, `Collection`            | 각 요소는 이 표를 따릅니다. 컬렉션 필드에는 추가되지 않고 통째로 대체됩니다                          |
| 객체                 | 그 밖의 객체                                      | 중첩된 객체입니다. 아래를 참고하세요                                                                 |
| 문자열 `<ns>:<item>` | 그 밖의 객체                                      | 같은 위치에서 다른 파생 아이템이 만든 객체를 재사용합니다. 아래를 참고하세요                         |
| 문자열 `#<ns>:<tag>` | `TagKey` 필드                                     | 필드 레지스트리의 태그입니다. 아이템 태그라면 `#c:ingots/iron`과 같습니다                            |

문자열로 이름을 쓸 수 있는 레지스트리는 아이템, 블록, 유체, 엔티티 타입, 몹 효과, 물약, 소리, 속성, 방어구 재질, 악기, 파티클 타입, 인챈트입니다. 인챈트는 월드가 실행 중일 때 찾습니다.

**중첩된 객체.** `set` 아래의 JSON 객체는 파일과 같은 세 키, `set`, `returns`, `addTo`를 가질 수 있습니다. 필드가 가진 객체의 사본을 바꾸므로, 원본 아이템과 그 객체를 공유하는 다른 것은 원래 값을 유지합니다. 이는 쓰기 시점 복사(copy on write)입니다. 쓰는 경로 위의 객체만 복사되고, 나머지 필드는 원본과 같은 객체를 계속 가리킵니다.

도구 재질은 수리 재료를 유지한 새 도구 재질로 복사됩니다. 그 필드는 `uses`, `speed`, `attackDamageBonus`, `enchantmentValue`입니다. 도구 재질 필드는 평범한 도구 재질 이름도 받으므로, `"tier": "netherite"`처럼 쓰면 복사 없이 그 재질로 설정됩니다. 새 수치가 필요할 때에만 재질을 객체로 쓰세요. 그 밖의 열거형을 중첩 객체로 지정하면 거부되며, `java.` 패키지의 객체도 마찬가지입니다. 배열과 컬렉션 안으로는 들어가지 않습니다. 경로가 그 안을 지날 수 없고, 컬렉션 필드는 JSON 배열로 통째로 대체됩니다.

레코드는 객체로 복사되지 않지만, 점으로 이은 경로는 레코드 안을 지날 수 있습니다. 그때는 레코드가 새 값으로 다시 만들어져 들어갑니다. `"set": { "someRecord.size": 3 }`이 그렇습니다. 레코드의 필드가 아닌 이름은 로그에 기록됩니다.

객체 자리에 문자열 `"<ns>:<item>"`을 쓰면, 같은 위치에 있는 그 파생 아이템의 객체를 재사용합니다. 이렇게 하면 두 파생 아이템이 도구 재질 하나를 공유할 수 있으며, 이름이 지정된 쪽이 먼저 만들어집니다.

#### `returns`

`returns`는 메서드 이름과, 그 메서드가 이제 반환할 상수의 객체입니다. 사본은 메서드를 덮어쓰고 그 값을 돌려줍니다. 숫자, 불리언, 문자열은 그대로 씁니다. `Component`는 일반 텍스트를, 열거형은 상수 이름을, 아이템 스택이나 레지스트리 항목은 이름을 문자열로 씁니다. 이것들은 모든 아이템이 등록된 뒤에 찾으므로, 나중에 로드되는 아이템의 이름도 지정할 수 있습니다. 끝까지 등록되지 않은 이름은 로그에 기록되고 원래 동작이 유지됩니다.

메서드가 정적(static), final, private이거나, 원본 패키지 밖의 패키지 전용이거나, 반환 값이 없으면 그 메서드는 거부되고 항목은 제외됩니다. 잘못된 타입의 상수도 거부됩니다. `returns` 아래의 중첩 객체는 인수가 없는 메서드에서만 쓸 수 있습니다. 메서드가 반환하는 객체의 사본이며, 중첩된 `set` 객체와 같은 방식으로 패치되고, 메서드는 그 사본을 돌려줍니다.

#### `calls`

`calls`는 상수를 돌려주는 대신, 게임이 메서드를 호출할 때 스크립트를 실행합니다. 키는 `returns`와 같은 방식으로 메서드를 가리키며, 이름이 중복되면 매개변수 타입을 붙입니다. 각 값은 다른 RDPL 스크립트와 같이 쓴 스크립트입니다. 인라인 코드는 `script`, `scripts/` 아래의 파일은 `scriptFile`로 지정합니다.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 이름   | 스크립트가 받는 것                                                                                                  |
| ------ | ------------------------------------------------------------------------------------------------------------------- |
| `self` | 아이템 자신                                                                                                         |
| `args` | 메서드 인수의 JavaScript 배열이며, 순서대로입니다                                                                   |
| `rdpl` | 스크립트 API입니다. 인수 중에 월드가 있으면 그 월드이고, 없으면 오버월드입니다. 플레이어는 인수 중의 플레이어입니다 |

스크립트가 마지막에 내는 값은 메서드의 결과가 되며, 반환 타입에 맞게 바뀝니다. 숫자 타입이면 숫자, 불리언이면 `true` 또는 `false`, 알맞은 클래스의 객체, 또는 아이템 스택, 열거형, 레지스트리 항목이면 문자열이 되며, `returns`가 값을 읽는 방식과 같습니다. 값이 없이(`undefined`) 끝나거나, 실패하거나, 잘못된 타입의 값을 내면 기본 메서드가 그대로 실행되며, 로그에 메서드마다 한 번 그 사실이 남습니다. 반환 값이 없는 메서드도 여기서 허용됩니다. 스크립트가 그 자리에서 실행되며, 기본 메서드는 스크립트가 실패한 경우에만 실행됩니다.

스크립트는 논리 서버에서만 실행됩니다. 클라이언트에서 메서드가 호출되면 기본 메서드가 실행됩니다. 정적, final, private이거나 원본 패키지 밖의 패키지 전용인 메서드는 거부되며 항목은 빠집니다. 한 메서드가 `returns`와 `calls` 양쪽에 있으면 `calls`가 우선하며, 로그에 그 사실이 남습니다.

#### `addTo`

`addTo`는 `<fully.qualified.Class>.<member>` 형태입니다. 멤버는 정적 `Collection` 필드이거나, `com.example.Registry.items()`처럼 빈 괄호를 붙여 쓴 인수 없는 정적 getter입니다. 모든 등록이 끝나면, 새 아이템이 아직 그 컬렉션에 없을 때에 한해 추가됩니다. 단, 컬렉션의 요소 타입이 그 아이템을 받아들이는 경우에만 추가됩니다. 자체 아이템 목록을 가진 모드에서 쓰면 사본이 원본과 같은 방식으로 다뤄집니다. 중첩된 `set` 객체 안에서 같은 키를 쓰면, 그 객체(예: 도구 재질)가 컬렉션에 추가됩니다.

#### 사본이 받지 못하는 것

사본은 원본의 필드를 복사한 별도의 객체입니다. 따라서 다음은 이어지지 않습니다:

- `== Items.IRON_PICKAXE` 같은 동일성 검사와 `getClass` 비교. 원본 아이템을 검사하는 코드는 사본을 알아보지 못합니다.
- 원본 아이템을 키로 삼는 등록. 모델, 색상 핸들러, 태그, JEI 항목, 레시피가 여기에 해당합니다. 사본에는 별도로 등록하세요.
- 생성자의 부수 효과. 예를 들어 원본 생성자가 했던 등록입니다.
- `set`에서 지정하지 않은 필드. 가변 필드는 원본과 공유된 상태로 남으므로, 한쪽의 리스트나 맵은 다른 쪽과 같은 리스트나 맵이 됩니다.

#### 순서와 requires

원본이 다른 파생 아이템이거나, 다른 파생 아이템의 객체를 재사용하는 파생 아이템은 그 뒤에 만들어집니다. 파생 아이템끼리 순환 참조로 서로 의존하면, 그 전부가 로그에 기록되고 제외됩니다. `requires` 조건을 충족하지 않는 파생 아이템은 건너뛰므로, 다른 Mod의 원본은 같은 `requires`가 필요합니다. 이미 등록된 아이템 이름은 건너뜁니다.

다음 세 경우에는 아이템 전체가 제외됩니다. 원본이 없을 때, 원본이 블록 아이템일 때, 원본 클래스가 final일 때입니다.

#### 예: 직접 만드는 드릴 헤드

Immersive Engineering은 드릴 헤드의 수치를 모두 `perms`라는 객체 하나에 담고, 그 객체는 헤드 아이템이 가집니다. 파생 아이템은 쓰기 전에 그 객체를 복사하므로, 직접 만든 헤드에는 코드나 스크립트가 필요 없습니다. IE의 강철 헤드를 복사하고 원하는 수치를 설정하세요. 드릴은 드릴 헤드인 아이템이라면 무엇이든 받으므로, 새 헤드도 IE의 헤드처럼 드릴에 끼울 수 있습니다.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

팩에는 아이템 파일 말고도 텍스처 파일 두 개가 필요합니다. 둘 다 IE의 텍스처 색을 바꾸므로, 팩에 PNG 파일은 들어가지 않습니다.

`assets/mypack/textures/item/drillhead_tungsten.png.json`은 헤드의 아이콘입니다. 아이템은 다른 팩 아이템과 마찬가지로 이 텍스처에서 모델을 가져옵니다.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json`은 드릴이 헤드 위에 그리는 텍스처입니다.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

각 항목이 하는 일은 다음과 같습니다:

| 항목                   | 바꾸는 것                                                                                                   |
| ---------------------- | ----------------------------------------------------------------------------------------------------------- |
| `perms.drillSize`      | 드릴이 깨는 영역의 가로와 세로 너비(블록 단위)                                                              |
| `perms.drillDepth`     | 깨는 깊이(블록 수)                                                                                          |
| `perms.drillSpeed`     | 채굴 속도                                                                                                   |
| `perms.drillAttack`    | 공격 피해                                                                                                   |
| `perms.maxDamage`      | 헤드가 부서지기 전까지 견디는 마모량                                                                        |
| `perms.texture`        | 드릴이 이 헤드에 그리는 텍스처입니다. `textures/` 아래의 `mod:path` 형태이며, 폴더와 `.png`는 쓰지 않습니다 |
| `perms.repairMaterial` | 헤드를 수리하는 아이템입니다. `#`으로 시작하는 문자열은 아이템 태그입니다                                   |
| `perms.drillLevel`     | 채굴 레벨이며, 바닐라 도구 재질 이름입니다: `wood`, `stone`, `iron`, `gold`, `diamond` 또는 `netherite`     |

`perms`는 헤드 아이템의 필드이므로, `set`은 그 안으로 들어가 먼저 복사합니다. IE의 강철 헤드는 원래 수치를 그대로 유지합니다.

헤드의 툴팁에는 5x5x2, Netherite, 속도 14, 공격 9, 내구도 20000이 표시되며, 드릴은 새 텍스처를 그립니다. 레벨 자체를 바꾸려면 재질 이름만 쓰세요. `perms.drillLevel` 아래에 객체를 쓰면 그 재질을 여러분의 수치로 복사하며, 툴팁에는 여전히 원래 재질의 이름(예: Diamond)이 표시됩니다.

헤드와, 그 헤드를 담은 드릴을 직접 받으려면:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

사본은 IE 강철 헤드의 레시피를 하나도 받지 않으므로, 새 헤드에는 별도의 레시피를 주세요.

#### 파생 블록

`<namespace>/blocks/*.json`

파생 블록은 다른 블록의 동작을 이어받아 움직이는, 그 자체로 독립된 블록입니다. 파생 아이템과 같은 방식으로 동작하며, `item` 대신 `block`으로 원본을 지정합니다. 파일에는 원본 블록의 클래스와 필드를 복사한 사본이 들어가며, 그 사본은 자체 레지스트리 이름을 가집니다. 원본 블록은 바뀌지 않습니다. `block` 키가 있는 `blocks/` 안의 파일은 파생 블록으로 읽힙니다. 사본은 원본과 같은 속성과 기본 상태를 가진 자체 블록 상태를 얻으며, 원본이 이름을 정하지 않았다면 자체 전리품 테이블 이름을 얻습니다. 생성되는 블록 상태, 아이템 모델, 전리품 테이블도 함께 얻으므로, 사본은 원본처럼 그려지고 자기 자신을 떨어뜨립니다.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| 키            | 필수   | 값                                  | 기본값 | 하는 일                                                                                                                                                                                           |
| ------------- | ------ | ----------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | 예     | `<mod>:<block>`                     |        | 복사할 블록입니다. 파생 블록이 로드될 때 등록되어 있어야 하므로, 그것을 제공하는 모드에는 `requires`를 쓰세요                                                                                     |
| `set`         | 아니요 | 점으로 구분한 필드 경로와 값의 객체 | 없음   | 사본의 필드를 씁니다. 파생 아이템의 `set`과 같이 쓰며, 블록 상태를 만들기 전에 적용됩니다                                                                                                         |
| `returns`     | 아니요 | 메서드 이름과 상수의 객체           | 없음   | 사본의 메서드가 상수를 반환하게 합니다. 파생 아이템의 `returns`와 같이 쓰입니다                                                                                                                   |
| `calls`       | 아니요 | 메서드 이름과 스크립트의 객체       | 없음   | 게임이 사본의 메서드를 호출할 때 스크립트를 실행합니다. 파생 아이템의 `calls`와 같이 쓰며, 예를 들어 `useWithoutItem`이 있습니다. 아무것도 돌려주지 않는 스크립트는 기본 동작을 그대로 실행합니다 |
| `name`        | 아니요 | 텍스트                              | 없음   | 블록과 그 아이템의 표시 이름입니다. 블록에는 `returns`의 `getName` 항목이 우선합니다                                                                                                              |
| `creativeTab` | 아니요 | 탭 이름                             | 없음   | 블록의 아이템을 나열하는 창작 탭입니다                                                                                                                                                            |
| `addTo`       | 아니요 | `<fully.qualified.Class>.<member>`  | 없음   | 새 블록을 다른 클래스의 정적 컬렉션에 추가합니다. 파생 아이템의 `addTo`와 같이 쓰입니다                                                                                                           |
| `requires`    | 아니요 | 모드 id의 배열                      | 없음   | 나열된 모드가 로드되지 않으면 블록을 빼 둡니다                                                                                                                                                    |
| `inherits`    | 아니요 | 부모 블록 파일                      | 없음   | 부모의 키를 물려받습니다. 자식의 `set`은 부모의 것을 통째로 대체하며, 병합되지 않습니다                                                                                                           |

필드와 메서드 이름, 중첩 객체, 사본이 받지 못하는 것에 대한 규칙은 위 파생 아이템과 같습니다. 이미 등록된 블록 이름은 건너뜁니다. 파생 블록에서는 아래 로그 표의 `Derived item {}` 줄이 `Derived block {}`으로 읽힙니다.

팩 `container`나 감지기 블록의 복사본은 기반 블록처럼 동작하지만, 컨테이너 연결은 옮겨지지 않고 기반 블록에 남습니다. 감지기 복사본은 기반 블록의 감지기 이름으로 이벤트를 발생시킵니다. 로그에는 두 경우 모두 경고가 기록됩니다.

#### 로그 메시지

`{}`는 로그가 채우는 이름이나 값을 뜻합니다.

| 메시지                                                                                                                    | 뜻                                                                                       |
| ------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item`이 없거나 아이템 이름이 아닙니다                                                   |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` 또는 `components`가 객체가 아닙니다                            |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 위 목록에 있는 키가 파생 아이템에 있습니다                                               |
| `An item named {} is already registered, skipping the pack definition`                                                    | 레지스트리 이름이 이미 사용 중입니다                                                     |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 원본 아이템이 없습니다. 그 모드의 `requires`를 추가하세요                                |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | 원본이 블록 아이템입니다                                                                 |
| `A block named {} is already registered, skipping the pack definition`                                                    | 파생 블록의 레지스트리 이름이 이미 쓰이고 있습니다                                       |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 블록의 아이템 레지스트리 이름이 이미 쓰이고 있어서, 블록은 자체 아이템을 갖지 못합니다   |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 원본 블록에 복사할 블록 아이템이 없으므로, 파생 블록에도 아이템이 없습니다               |
| `Derived block {} could not make its item, leaving it out`                                                                | 오류가 블록의 아이템을 막았습니다. 스택 트레이스가 뒤따릅니다                            |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | 원본 블록의 블록 상태 파일을 읽을 수 없었습니다                                          |
| `Registered {} derived block(s) from packs`                                                                               | 요약 줄이며, 만든 파생 블록의 수를 적습니다                                              |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 원본 클래스가 final입니다                                                                |
| `Could not make a class for derived item {}`                                                                              | 사본의 클래스를 정의하지 못했습니다. 스택 트레이스가 이어집니다                          |
| `Derived item {} could not be made, leaving it out`                                                                       | 다른 오류로 아이템이 멈췄습니다. 스택 트레이스가 이어집니다                              |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 원본이나 재사용 객체를 따라가다 순환이 생겼습니다. 그 안의 모든 아이템이 제외됩니다      |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name`과 `returns`의 `getName` 항목이 둘 다 설정되었습니다                               |
| `Derived item {} could not take its components, the base components stay: {}`                                             | 아이템의 `components`를 적용하지 못했습니다. 원래 컴포넌트가 유지되며, 원인이 이어집니다 |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | `components`의 이름이 코덱이 있는 컴포넌트가 아닙니다                                    |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | 컴포넌트의 코덱이 값을 거부했습니다. 코덱의 메시지가 이어집니다                          |
| `{} has no field named {}`                                                                                                | `set`의 경로가 필드와 맞지 않습니다                                                      |
| `{} has no method named {}`                                                                                               | `returns` 또는 `calls`의 이름과 맞는 메서드가 없습니다                                   |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 오버로드된 메서드에는 `name(type,type)`이 필요합니다                                     |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | `returns`의 키 두 개가 같은 메서드를 가리킵니다                                          |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | 메서드가 거부되었습니다. 정적, final, private, 패키지 전용이거나 반환 값이 없습니다      |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 상수의 타입이 메서드와 맞지 않습니다                                                     |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns`의 스택이나 레지스트리 항목이 등록되지 않은 것을 가리킵니다                     |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 인수가 있는 메서드에 중첩 객체를 지정했습니다                                            |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | 복사할 원본 객체가 없습니다                                                              |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 원본에서 메서드가 null을 반환했습니다                                                    |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | 메서드가 정적, final, private 또는 패키지 전용이라서 거부됩니다                          |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` 값이 `script` 또는 `scriptFile` 하나를 가진 객체가 아닙니다                      |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 한 메서드가 두 키에 모두 있어서, 스크립트만 실행됩니다                                   |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | `calls` 키 두 개가 같은 메서드를 가리킵니다                                              |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | 스크립트가 컴파일되지 않았거나 오류를 던졌습니다. 메서드마다 한 번 기록됩니다            |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 그 값을 메서드의 반환 타입으로 바꿀 수 없습니다. 메서드마다 한 번 기록됩니다             |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 원본에서 메서드를 호출하지 못했습니다                                                    |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | 필드에 쓰지 못했습니다. 원인이 이어집니다                                                |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 경로가 null인 필드를 지납니다                                                            |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 경로가 정적 필드에서 끝납니다                                                            |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | null인 필드에 중첩 객체를 지정했습니다                                                   |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 값이 필드 타입에 맞지 않습니다. 값 표를 참고하세요                                       |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 재사용할 객체가 그 위치에 없습니다                                                       |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 경로나 중첩 객체가 배열 또는 컬렉션 안으로 들어갑니다                                    |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 열거형, 레코드, 또는 `java.` 객체를 중첩 객체로 지정했습니다                             |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | 레코드를 지나는 경로가 레코드에 없는 필드를 가리킵니다                                   |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | 경로가 레코드가 아닌 필드를 지납니다                                                     |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | 중첩 객체에 `set`, `returns`, `addTo` 외의 키가 있습니다                                 |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | 중첩된 `set` 또는 `returns`가 객체가 아닙니다                                            |
| `Could not make a material named {} for derived item {}`                                                                  | 도구 재질 복사에 실패했습니다                                                            |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo`에 클래스와 멤버가 없습니다                                                       |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | 멤버를 찾지 못했습니다                                                                   |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | 멤버가 컬렉션이 아닙니다                                                                 |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | 컬렉션의 요소 타입이 그 아이템을 받아들이지 않습니다                                     |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo`가 실패했습니다. 예를 들어 클래스가 없습니다                                      |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | 태그 필드의 `#` 문자열이 레지스트리가 만들 수 없는 태그를 가리킵니다                     |
| `Registered {} derived item(s) from packs`                                                                                | 요약 줄입니다. 만들어진 파생 아이템 수가 함께 적힙니다                                   |

[목차](../../HOWTO.md#한국어) · [← 이전](02-how-packs-work.md) · [다음 →](03-blocks-and-items-2.md)
