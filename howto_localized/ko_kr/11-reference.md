[목차](../../HOWTO.md#한국어) · [← 이전](10-other-mods.md)

# 참조

## 값 목록

*참조*

위 표에서 "재료 중 하나"와 같은 말이 나올 때마다 파서가 받아들이는 이름이 이것들입니다. 인식되지 않는 것은 기록되고 기본값으로 대체됩니다.

### 허용되는 이름

*값 목록*

**블록 재질.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**소리 유형.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**지도 색상.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**렌더 계층.** `solid`, `cutout`, `cutout_mipped`, `translucent`. 비워 두면 블록이 자기 유형에 맞는 것을 고릅니다.

**희귀도.** `common`, `uncommon`, `rare`, `epic`.

**횃불 입자.** `none`, `flame`, `colored`. `colored`는 `particleColor`를 사용합니다.

**도구 종류.** `pickaxe`, `axe`, `shovel`, `sword`.

**방어구 슬롯.** `head` 또는 `helmet`, `chest` 또는 `chestplate`, `legs` 또는 `leggings`, `feet` 또는 `boots`.

**색조.** `biome`, `none`, 또는 여섯 자리 16진수 색상. 정의 안의 모든 색상은 16진수이며, 앞의 `#`는 있어도 없어도 됩니다.

**아이템 선택자.** 아이템 이름을 받는 곳(비활성화나 잠금 파일, 레시피 파일의 `inputs`, 툴팁 목록)이면 어디서든 `"@tab:<label>"`은 그 라벨의 크리에이티브 탭에 있는 모든 아이템을 뜻합니다. 예: `"@tab:buildingBlocks"`, `"@tab:tools"`. 라벨은 대소문자를 구분합니다. 알 수 없는 라벨은 선택자 이름과 알려진 라벨을 적은 오류 한 줄을 남기고 아무것도 고르지 않습니다.

**동작.** `behavesAs`에 씁니다. `till`, `path`, `bush`, `animals`.

**식물 유형.** `plantTypes`에 씁니다. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**구조물.** 월드 템플릿과 `structures` 그룹 자체의 목록에 씁니다. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, 그리고 `reccomplex`가 있으며, 마지막은 Recurrent Complex가 스스로 생성하는 모든 것, 즉 자연 구조물과 장식 대용물을 끄고 월드에 이미 서 있는 것은 건드리지 않습니다. 구조물 생성기가 아니라 채우기 단계가 배치하는 것을 가리키는 이름이 여덟 개 더 있습니다. `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice`, `animals`입니다.

**생물 유형.** 생물 군계 스폰과 비율에 씁니다. `creature`, `monster`, `ambient`, `water_creature`.

**역할.** 월드 템플릿의 `roles`에 씁니다. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. 각각은 차단이 그런 생물 군계를 제거한 뒤에도 그 역할을 채우는 생물 군계를 가리킵니다.

**광석 유형.** `oreTypes`에 씁니다. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### 생물 군계 목록 항목

*값 목록*

`biomeNames`, `biomeWhitelist`, `flatBedrockBiomes`의 모든 항목은 일반 이름이거나 아래 객체 중 하나입니다.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| 형식                  | 맞는 대상                                                                      |
| --------------------- | ------------------------------------------------------------------------------ |
| `"name"`              | 친근한 이름, 전체 레지스트리 이름, 경로만 적은 이름 또는 `#` 사전 유형입니다   |
| `{"regex": "<패턴>"}` | 전체 레지스트리 이름(예: `minecraft:ocean`)이 패턴 전체와 맞는 생물 군계입니다 |
| `{"and": [<항목>]}`   | 안에 든 모든 항목과 맞는 생물 군계입니다                                       |
| `{"or": [<항목>]}`    | 안에 든 항목 중 하나 이상과 맞는 생물 군계입니다                               |

### 월드 설정

*값 목록*

월드 템플릿의 `settings` 블록에 함께 쓰는 아래의 `terrain` 키들입니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| 설정             | 유형                 | 기본값    | 설명                                                                                                                                                                                                |
| ---------------- | -------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | 문자열               | 비어 있음 | 월드 생성 화면의 이름 입력란을 미리 채우며, 저장 폴더는 그에 따라 정해집니다. 입력란이 아직 게임의 기본값을 갖고 있을 때만 채우며, 시드와 게임 모드와 달리 이후에 다시 적용되지 않습니다            |
| `worldSpawn`     | `x,z` 또는 `x,y,z`   | 비어 있음 | 모든 새 월드가 스폰하는 위치로, 생성 시에만 적용됩니다. y를 적지 않으면 월드 유형의 지면 높이에 있는 지표를 사용합니다                                                                              |
| `worldBorder`    | 정수, 블록           | `0`       | 모든 새 월드에 주어지는 경계의 지름으로, `/worldborder set`이 받는 값입니다. `0`은 경계를 그대로 둡니다                                                                                             |
| `worldTime`      | 정수, 틱             | `-1`      | 오버월드가 고정되는 하루 중 시각으로, 틱 단위이며 /time set이 받는 값이므로 18000은 자정입니다. 시계는 멈춰서 움직이지 않으며, 새 월드와 기존 월드 모두 마찬가지입니다. `-1`은 시간이 흐르게 둡니다 |
| `weatherCeiling` | `dimension=y`의 목록 | 없음      | 비와 눈이 닿는 가장 높은 y입니다. 숫자만 적으면 모든 차원에 적용됩니다                                                                                                                              |
| `cloudHeight`    | `dimension=y`의 목록 | 없음      | 구름이 그려지는 y입니다. 숫자만 적으면 모든 차원에 적용되며, 비어 있으면 게임 자체의 높이를 유지합니다                                                                                              |

**`worldName`**(`terrain` 그룹)은 월드 생성 화면의 이름 입력란을 미리 채우며, 저장 폴더는 평소처럼 그에 따라 정해집니다. 입력란이 아직 게임의 기본값을 갖고 있을 때만 채우므로 플레이어가 입력한 이름은 절대 덮어쓰이지 않으며, 시드와 게임 모드와 달리 이후에 다시 적용되지 않습니다. 생성 시점에 입력란에 있는 것이 그대로 이름이 됩니다.

**`worldSpawn`**(`terrain` 그룹): `x,z` 또는 `x,y,z`. 생성 시에만 적용됩니다. y를 적지 않으면 월드 유형의 지면 높이에 있는 지표를 사용합니다. 정수가 아닌 항목은 보고되고 무시됩니다. 특히 슈퍼플랫에서 중요합니다. 바닐라의 스폰 탐색은 해수면에서 잔디를 찾는데 계층 쌓기에서는 이를 찾지 못해 수백 블록을 헤맬 수 있으며, `worldSpawn`이 이를 고정합니다.

**`worldBorder`**(`terrain` 그룹): 블록 단위의 경계 지름으로, `/worldborder set`이 받는 값입니다. 생성 시 적용되며, `0`(기본값)은 경계를 그대로 두고, 이후에도 명령어로 옮길 수 있습니다. 설정의 `worldBorderLimit`은 팩이 요청할 수 있는 한도를 제한합니다. 더 큰 값을 요청한 팩은 값이 깎이는 것이 아니라 거부되고 기록되므로, 팩이 관리자가 동의하지 않은 경계를 서버에 넘길 수 없습니다.

**`worldTime`**(`terrain` 그룹): `/time set`이 받는 틱 값입니다(`18000`은 자정, `6000`은 정오). 오버월드의 시계를 고정하며, 하루의 시각을 읽는 모든 것(몹 스폰, 잠자기)이 고정된 값을 봅니다. `-1`(기본값)은 시간이 흐르게 둡니다. 사용자 지정 차원의 `fixedTime`에 해당하는 오버월드 쪽 기능이며, `doDaylightCycle`과는 독립적입니다.

**`cloudHeight`**(`terrain` 그룹): 구름이 그려지는 y입니다. 숫자만 적으면 모든 차원에 적용되고, `dimension=y` 줄(`0=384`)은 차원별로 재정의합니다. 높은 건물이 있는 팩이 스카이라인이 구름을 뚫는 대신 구름 아래에 서도록 설정하는 값이며, Rubic 월드에서는 절대 y이므로 높인 천장 위에 구름을 두기에 알맞습니다. 비어 있으면(기본값) 게임 자체의 높이를 유지합니다. 오버월드에서는 128이며, Rubic 월드에서는 `terrainOffset`만큼 올라갑니다.

**`weatherCeiling`**(`terrain` 그룹): 비와 눈이 닿는 가장 높은 y입니다. 숫자만 적으면 모든 차원에 적용되고, `dimension=y` 줄(`0=128`)은 차원별로 재정의합니다. 그 위에서는 비가 내리지 않고, 눈이 쌓이지 않고, 가마솥이 차지 않고, 번개가 치지 않으며, 어떤 강수도 그려지지 않습니다. 그 아래에서는 날씨가 그대로입니다. 비어 있으면(기본값) 상한이 없습니다. 얼음은 강수가 아니라 온도에 따라 생기므로 그 선 위에서도 여전히 생깁니다.

### 월드 물리

*값 목록*

**월드 물리** — 네 개의 `terrain` 키로, 각각 바닐라의 배율(`1.0` = 변화 없음)이며, 모든 차원에 적용하는 값만 적거나 `dimension=value`로 재정의할 수 있습니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| 설정                    | 배율 대상                                                                                     | 참고                                                                                                                                  |
| ----------------------- | --------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | 플레이어, 몹, 떨어진 아이템, 떨어지는 블록, 화살, 던진 엔티티, TNT, 경험치 구슬의 낙하 가속도 | `0.17`은 달과 비슷한 값이며, 점프 궤적과 투사체 사거리는 자동으로 따라갑니다                                                          |
| `worldFallDamage`       | 낙하 피해                                                                                     | 중력이 낮은 차원에서는 대개 이것도 맞추려 합니다                                                                                      |
| `worldJumpStrength`     | 점프 속도                                                                                     | 점프 세기를 같은 방식으로 조절합니다. 점프 속도에 곱해지므로 높이는 값보다 빠르게 늘어납니다. 1.5이면 점프 높이가 대략 두 배가 됩니다 |
| `worldTerminalVelocity` | 최대 낙하 속도로, 바닐라 상한에 대한 비율입니다                                               | 겉날개 비행은 건드리지 않습니다                                                                                                       |

네 개가 모두 비어 있으면(기본값) 바닐라 물리가 유지됩니다. Galacticraft 차원에서는 중력 키가 Galacticraft 자체의 중력을 조정합니다.

### 월드 경계선

*값 목록*

**월드 경계선** — 차원을 세로로 쌓습니다. 월드의 바닥이나 천장을 통해 나가면 엔티티는 같은 x와 z에서 아래나 위의 차원으로 전달됩니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| 설정                | 값                                                       | 기본값  | 설명                                                                                                       |
| ------------------- | -------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | `dimension=target` 줄, 또는 모든 차원에 적용하는 id 하나 | 없음    | 월드 바닥을 지나 떨어질 때 들어가는 차원                                                                   |
| `worldAbove`        | 위와 같음                                                | 없음    | 생성된 꼭대기를 지나 올라갈 때 들어가는 차원으로, 네더의 건축 한계가 아니라 네더의 지붕을 뜻합니다         |
| `worldSeamEntities` | 불리언                                                   | `true`  | `true`: 아이템, 몹, 그 밖의 엔티티도 건넙니다. `false`: 플레이어만 건넙니다                                |
| `worldSeamBedrock`  | 불리언                                                   | `false` | `true`: 경계선에 기반암을 유지합니다. `false`: 경계에는 기반암이 생성되지 않으므로 파고 지나갈 수 있습니다 |

두 목록이 모두 비어 있으면(기본값) 모든 월드가 닫힌 채로 유지됩니다. 월드의 가장 바깥쪽 블록 계층이 출입구입니다. 맨 아래 계층에 들어가면 아래로, 맨 위 계층에 들어가면 다시 위로 옮겨집니다. 도착한 곳은 출입구에서 떨어진 자리이며, 아래로 이동할 때는 세 계층 안쪽, 위로 이동할 때는 한 계층 안쪽이므로 곧바로 되튕기지 않습니다. 내려올 때는 도착 지점 위의 계층도 출입구까지 모두 열어 두므로, 들어온 길이 아래에서도 보이고 돌아가는 길이 됩니다.

출입구 계층의 블록 하나를 부수면 반대편 월드가 그 너머로 보입니다. 아래 차원의 하늘이 바닥 밑에 나타나고, 위 차원의 하늘이 천장 위에 나타납니다. 이는 클라이언트에서만, 렌더 거리 안에서 그려지며 월드 자체는 전혀 바꾸지 않습니다. 운동량은 그대로 이어집니다.

플레이어가 건넌 기록은 기억됩니다. 아래로 내려가면 구멍이 표시되고, 그 근처에서 다시 올라오면 지난번에 그 구멍이 놓아준 곳에 착지하므로, 자주 쓰는 수직 통로는 항상 새로운 곳이 아니라 알려진 같은 지점으로 돌려보냅니다. 첫 번째 복귀 때 착지 지점이 정해집니다. 아래에 땅이 있으면 그 지점, 없으면 경계선에서 바깥쪽으로 한 높이씩 넓혀 가며 찾은 가장 가까운 설 곳, 그것도 없으면 구멍 바로 옆 가장자리에 파낸 공간입니다. 곧장 아래로 판 수직 통로에는 아직 자체의 턱이 없기 때문입니다. 근처에 본인의 구멍이 없는 곳에서 위로 건너면 그곳에 새 착지 지점이 만들어집니다. 아래에서 도착했는데 근처 어디에도 설 수 있는 곳이 없으면 그 열의 지표로 대체됩니다. 그 지점이 암반 안이면 발과 머리 자리를 비우며, 그 블록들을 제대로 부수어 컨테이너를 포함해 드롭되게 합니다.

각 차원에 자기 줄을 주면 연쇄가 쌓이며, 탑승자와 탈것은 따로 건넙니다.

관문은 플레이어에게 적용됩니다. 대상 차원을 해금하지 않은 플레이어는 관문의 거부 메시지를 받고, 마지막으로 서 있던 땅이나 경계선 근처의 턱으로 되돌려 보내집니다. 경계선은 블록을 놓지 않으므로 잠긴 수직 통로로 떨어져서 농사를 지을 수는 없습니다. 아이템과 몹에는 관문이 없습니다. `worldSeamEntities`가 `true`이면 누가 잃어버렸든 건너가고, `false`이면 열린 바닥을 지나 떨어져 다른 구멍에서처럼 사라집니다. `worldSeamBedrock`은 대신 바닥을 봉인하며, 기반암을 유지하는 팩은 통로를 직접 마련합니다. 흔히 `minecraft:bedrock`에 양수 `hardness`를 주는 [속성 재정의](03-blocks-and-items-2.md#속성-재정의)를 씁니다. 경계선이 생기기 전에 생성된 청크는 이미 가진 기반암을 그대로 유지합니다.

**Rubic 월드** — `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `terrainOffset`도 `terrain` 키입니다. [Rubic 월드](06-the-world-2.md#rubic-월드)를 참고하세요.

## 키 바인드, HUD, 클라이언트 이벤트 키

*참조*

네 팩 파일의 키이며, 모두 클라이언트에서 실행됩니다. 각 절의 규칙은 [키 바인드 파일](09-control-1.md#키-바인드-파일), [HUD 파일](09-control-1.md#hud-파일), [클라이언트 이벤트](09-control-1.md#클라이언트-이벤트), [레시피 뷰어 파일](10-other-mods.md#레시피-뷰어-파일)에 있습니다.

### 키 바인드 키

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| 키         | 필수   | 값          | 기본값 | 역할                                                           |
| ---------- | ------ | ----------- | ------ | -------------------------------------------------------------- |
| `requires` | 아니요 | 문자열 목록 | 없음   | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션             |
| `key`      | 예     | 키 이름     | 없음   | 눌리는 키, 예: `key.keyboard.g`                                |
| `name`     | 예     | 텍스트      | 없음   | 조작 설정 화면의 이름표이며, 언어 키는 번역됩니다              |
| `category` | 아니요 | 텍스트      | `RDPL` | 조작 설정 화면의 그룹                                          |
| `runs`     | 아니요 | 텍스트      | 없음   | 누르면 그 플레이어를 대상으로 시작됩니다                       |
| `cooldown` | 아니요 | 정수, 틱    | `0`    | 두 번 누르는 사이의 최소 시간                                  |
| `command`  | 아니요 | 소문자 이름 | 없음   | 같은 동작을 실행하는 팩 명령어이며, 함수인 `runs`가 필요합니다 |

### HUD 키

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| 위치 | 키                                    | 값                                                                                                 | 기본값               | 역할                                                                             |
| ---- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | -------------------------------------------------------------------------------- |
| 파일 | `requires`                            | 문자열 목록                                                                                        | 없음                 | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션                               |
| 파일 | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | 줄이 놓이는 위치                                                                 |
| 파일 | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | 기준점에서 줄을 옮기는 픽셀 값                                                   |
| 파일 | `show`                                | 객체                                                                                               | 항상                 | 줄이 보이는 조건                                                                 |
| 파일 | `parts`                               | 목록                                                                                               | 없음                 | 왼쪽에서 오른쪽으로 그리는 부품                                                  |
| show | `synced`                              | 동기화 값 이름                                                                                     | 없음                 | 아래 키가 검사하는 동기화 값                                                     |
| show | `is`, `isNot`                         | 텍스트, 숫자 또는 true/false                                                                       | 없음                 | 같음, 같지 않음                                                                  |
| show | `atLeast`, `atMost`, `above`, `below` | 숫자                                                                                               | 없음                 | 숫자 범위이며, `above`와 `below`는 같은 값을 포함하지 않습니다                   |
| show | `set`                                 | 불리언                                                                                             | `true`               | `false`는 값이 설정되지 않은 동안에만 보입니다                                   |
| show | `data`                                | 검사 하나 또는 목록                                                                                | 없음                 | 동기화 데이터와 같은 검사                                                        |
| show | `stage`, `notStage`                   | 스테이지 이름 또는 목록                                                                            | 없음                 | `stage`는 나열한 스테이지를 모두 가졌을 때, `notStage`는 하나도 없을 때 보입니다 |
| show | `holds`                               | 아이템 id, `#` 태그 또는 `*`                                                                       | 없음                 | 손이 맞는 것을 들고 있는 동안 보입니다                                           |
| show | `screen`                              | `none`, `any` 또는 화면 클래스 이름                                                                | any                  | 보이는 조건이 되는 열린 화면                                                     |
| 부품 | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | 없음                 | 그릴 부품                                                                        |
| 부품 | `text`                                | `{name}`이 있는 텍스트                                                                             | 빈 값                | 텍스트 부품의 글                                                                 |
| 부품 | `texture`                             | `namespace:path`                                                                                   | 없음                 | icon 또는 rectangle의 그림                                                       |
| 부품 | `item`                                | 아이템 id                                                                                          | 없음                 | 아이템 부품의 아이템                                                             |
| 부품 | `value`, `max`                        | 숫자 또는 `{name}`                                                                                 | `0`, `100`           | 막대의 채움, `max` 기준                                                          |
| 부품 | `color`                               | 16진수 색상                                                                                        | `#FFFFFF`            | 막대 채움, 사각형 또는 선의 색                                                   |
| 부품 | `back`                                | 16진수 색상                                                                                        | `#000000`            | 막대의 배경                                                                      |
| 부품 | `from`, `to`                          | 그라데이션용 16진수 색상                                                                           | `#FFFFFF`, `#000000` | 그라데이션의 시작과 끝                                                           |
| 부품 | `to`                                  | 선용 `[x, y]`                                                                                      | 없음                 | 선의 끝점, 부품 기준                                                             |
| 부품 | `direction`                           | `vertical` 또는 `horizontal`                                                                       | `vertical`           | 그라데이션이 진행되는 방향                                                       |
| 부품 | `width`, `height`                     | 픽셀 정수                                                                                          | 종류별               | 부품의 크기                                                                      |
| 부품 | `x`, `y`, `alpha`                     | 픽셀 정수; 0부터 1                                                                                 | `0`, `1`             | 미세 이동과 투명도                                                               |

### 클라이언트 이벤트 키

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| 키           | 필수                    | 값                                                                                                                                                     | 기본값    | 역할                                                                 |
| ------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | -------------------------------------------------------------------- |
| `requires`   | 아니요                  | 문자열 목록                                                                                                                                            | 없음      | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션                   |
| `event`      | 예                      | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | 없음      | 이벤트 종류                                                          |
| `every`      | 아니요                  | 정수 틱, 1 이상                                                                                                                                        | `20`      | `client_tick`에서만 씁니다                                           |
| `filter`     | 아니요                  | `dimension`, 그리고 `tooltip`에서는 `item`, `block_highlight`에서는 `block`과 `item`                                                                   | 전부      | 어떤 이벤트에 적용되는지                                             |
| `when`       | 아니요                  | 객체                                                                                                                                                   | 없음      | 클라이언트가 검사할 수 있는 조건이며, 그 밖의 키는 항목을 거부합니다 |
| `show`       | 아니요                  | HUD 파일 id 목록                                                                                                                                       | 없음      | 보일 HUD 요소                                                        |
| `hide`       | 아니요                  | HUD 파일 id 목록                                                                                                                                       | 없음      | 숨길 HUD 요소                                                        |
| `sound`      | 아니요                  | 소리 이벤트 id                                                                                                                                         | 없음      | 재생할 소리                                                          |
| `volume`     | 아니요                  | 숫자                                                                                                                                                   | `1.0`     | 소리의 음량                                                          |
| `pitch`      | 아니요                  | 숫자                                                                                                                                                   | `1.0`     | 소리의 음높이                                                        |
| `line`       | `debug_text`에서 필수   | `{name}`이 있는 텍스트                                                                                                                                 | 없음      | 추가되는 F3 줄                                                       |
| `side`       | 아니요                  | `left` 또는 `right`                                                                                                                                    | `left`    | 줄이 들어갈 F3 열                                                    |
| `color`      | 아니요                  | 16진수 색상                                                                                                                                            | `#000000` | `block_highlight`의 상자 색                                          |
| `alpha`      | 아니요                  | 0부터 1까지                                                                                                                                            | `0.4`     | `block_highlight` 상자의 투명도                                      |
| `script`     | 아니요                  | 텍스트                                                                                                                                                 | 없음      | 인라인 JavaScript이며, `scriptFile`과 함께 쓸 수 없습니다            |
| `scriptFile` | 아니요                  | `scripts/` 아래 경로이며 `.js`로 끝남                                                                                                                  | 없음      | 같은 네임스페이스의 스크립트 파일                                    |
| `key`        | `key_press`에서 필수    | 키 바인드 id                                                                                                                                           | 없음      | 항목이 듣는 키 바인드                                                |
| `class`      | `client_event`에서 필수 | 전체 이벤트 클래스 이름                                                                                                                                | 없음      | 들을 이벤트 클래스                                                   |
| `bus`        | 아니요                  | `forge`, `terrain_gen`, `ore_gen`                                                                                                                      | `forge`   | 클래스의 버스이며, `client_event`에서만 씁니다                       |
| `subclasses` | 아니요                  | 불리언                                                                                                                                                 | `false`   | `class`를 상속한 클래스에도 실행합니다                               |

클라이언트가 검사할 수 없는 `when` 키는 항목을 거부합니다. 해당하는 키는 `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, 그리고 팀, 점수, 식단 키입니다. `script`가 있는 `when`도 거부됩니다. `hud_draw`는 여기서 종류가 아니라 `script` 타입 HUD 파일 부품이며, `screen_close`는 로드할 때 거부됩니다. 스크립트: [클라이언트 이벤트](09-control-1.md#클라이언트-이벤트).

### 뷰어 키

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| 키             | 필수   | 값                                              | 기본값 | 설명                                                                        |
| -------------- | ------ | ----------------------------------------------- | ------ | --------------------------------------------------------------------------- |
| `requires`     | 아니요 | 문자열 목록                                     | 없음   | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션                          |
| `info`         | 아니요 | `items`와 `text`를 가진 객체 목록               | 없음   | 나열한 아이템의 JEI 설명 페이지. `text`는 언어 키                           |
| `hide_recipes` | 아니요 | 레시피 선택자, 그리고 JEI 카테고리 id인 `types` | 없음   | 선택자가 고른 조합 레시피를 숨기고, `types`의 카테고리를 통째로 숨김        |
| `add_items`    | 아니요 | 아이템 id 목록, `{nbt}` 허용                    | 없음   | JEI 아이템 목록에 더하는 아이템 스택; NBT만 다른 스택은 `subtypes`가 필요함 |
| `hide_items`   | 아니요 | 블록과 아이템 이름 목록, `#ore` 허용            | 없음   | JEI 아이템 목록에서 숨기는 아이템                                           |
| `hide_fluids`  | 아니요 | 유체 이름 목록                                  | 없음   | JEI 재료 목록에서 숨기는 유체                                               |
| `subtypes`     | 아니요 | 객체, 아이템 id에서 NBT 키 목록으로             | 없음   | 그 아이템의 스택을 서로 다른 항목으로 만드는 NBT 키                         |
| `catalysts`    | 아니요 | `category`와 `items`를 가진 객체 목록           | 없음   | JEI 카테고리의 촉매로 보이는 아이템                                         |
| `groups`       | 아니요 | 객체 목록                                       | 없음   | JEI에서는 지원하지 않음: 한 번 기록되고 표시되지 않음                       |

## 레시피 브리지

*참조*

RDPL이 기본으로 제공하는 레시피 브리지, 각 브리지의 `add` 호출이 받는 인수, 브리지가 빼는 기계, 그리고 브리지가 남기는 로그 줄을 정리합니다. 팩이 브리지를 쓰는 방법은 [기계 레시피](04-crafting-loot-and-trade.md#기계-레시피)에 있습니다.

### 기본 제공 브리지

*레시피 브리지*

Immersive Engineering, Mekanism과 아래 모드들의 브리지입니다. 각각 `machine_recipes` 파일에서 ID로 불리며, 인수 이름은 `add` 항목의 키입니다. 이름 뒤의 `?`는 선택 인수를 뜻합니다.

| 브리지 ID                                     | 모드                  | add 인수                                                                                                                                                                                   |
| --------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ie:alloy_furnace`                            | Immersive Engineering | `output`, `input0`, `input1`, `time`                                                                                                                                                       |
| `ie:arc_furnace`                              | Immersive Engineering | `output`, `input`, `slag`, `time`, `energy`, `additives`                                                                                                                                   |
| `ie:blast_fuel`                               | Immersive Engineering | `fuel`, `burnTime`                                                                                                                                                                         |
| `ie:blast_furnace`                            | Immersive Engineering | `output`, `input`, `time`, `slag`                                                                                                                                                          |
| `ie:blueprint`                                | Immersive Engineering | `category`, `output`, `inputs`                                                                                                                                                             |
| `ie:bottling_machine`                         | Immersive Engineering | `output`, `input`, `fluid`                                                                                                                                                                 |
| `ie:coke_oven`                                | Immersive Engineering | `output`, `input`, `time`, `creosote`                                                                                                                                                      |
| `ie:crusher`                                  | Immersive Engineering | `output`, `input`, `energy`                                                                                                                                                                |
| `ie:excavator`                                | Immersive Engineering | `name`, `weight`, `failChance`, `ores`, `chances`                                                                                                                                          |
| `ie:fermenter`                                | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                             |
| `ie:metal_press`                              | Immersive Engineering | `output`, `input`, `mold`, `energy`                                                                                                                                                        |
| `ie:mixer`                                    | Immersive Engineering | `fluidOutput`, `fluidInput`, `itemInputs`, `energy`                                                                                                                                        |
| `ie:refinery`                                 | Immersive Engineering | `output`, `input0`, `input1`, `energy`                                                                                                                                                     |
| `ie:squeezer`                                 | Immersive Engineering | `fluidOutput`, `itemOutput`, `input`, `energy`                                                                                                                                             |
| `mekanism:chemical_infuser`                   | Mekanism              | `left`, `right`, `output`                                                                                                                                                                  |
| `mekanism:combiner`                           | Mekanism              | `input`, `extra?`, `output`                                                                                                                                                                |
| `mekanism:crusher`                            | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:crystallizer`                       | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:dissolution`                        | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:enrichment`                         | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:injection`                          | Mekanism              | `input`, `gas`, `output`                                                                                                                                                                   |
| `mekanism:metallurgic_infuser`                | Mekanism              | `infuse`, `amount`, `input`, `output`                                                                                                                                                      |
| `mekanism:osmium_compressor`                  | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:oxidizer`                           | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:prc`                                | Mekanism              | `solid`, `fluid`, `gas`, `outSolid`, `outGas`, `energy`, `ticks`                                                                                                                           |
| `mekanism:purification`                       | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:sawmill`                            | Mekanism              | `input`, `primary`, `secondary?`, `chance?`                                                                                                                                                |
| `mekanism:separator`                          | Mekanism              | `fluid`, `energy`, `left`, `right`                                                                                                                                                         |
| `mekanism:solar_neutron`                      | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:thermal_evaporation`                | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `mekanism:washer`                             | Mekanism              | `input`, `output`                                                                                                                                                                          |
| `actuallyadditions:atomic_reconstructor`      | Actually Additions    | `input`, `output`, `energyUse`                                                                                                                                                             |
| `actuallyadditions:ball_of_fur`               | Actually Additions    | `output`, `chance`                                                                                                                                                                         |
| `actuallyadditions:compost`                   | Actually Additions    | `input`, `inputDisplay`, `output`, `outputDisplay`                                                                                                                                         |
| `actuallyadditions:crusher`                   | Actually Additions    | `input`, `outputOne`, `outputTwo`, `outputTwoChance`                                                                                                                                       |
| `actuallyadditions:empowerer`                 | Actually Additions    | `input`, `output`, `modifier1`, `modifier2`, `modifier3`, `modifier4`, `energyPerStand`, `time`, `particleColor`                                                                           |
| `actuallyadditions:nether_lens`               | Actually Additions    | `output`, `weight`                                                                                                                                                                         |
| `actuallyadditions:oil_generator`             | Actually Additions    | `fluidName`, `genAmount`, `genTime`                                                                                                                                                        |
| `actuallyadditions:stone_lens`                | Actually Additions    | `output`, `weight`                                                                                                                                                                         |
| `actuallyadditions:treasure_chest`            | Actually Additions    | `output`, `chance`, `minAmount`, `maxAmount`                                                                                                                                               |
| `immersivepetroleum:distillation`             | Immersive Petroleum   | `fluidOutputs`, `itemOutputs`, `input`, `energy`, `time`, `chances`                                                                                                                        |
| `immersivepetroleum:reservoir`                | Immersive Petroleum   | `name`, `fluid`, `minSize`, `maxSize`, `replenishRate`, `weight`                                                                                                                           |
| `immersivetech:boiler_liquid`                 | Immersive Technology  | `fluidInput`, `time`, `heatPerTick`, `targetHeat`                                                                                                                                          |
| `immersivetech:boiler_solid`                  | Immersive Technology  | `itemInput`, `heatPerTick`, `targetHeat`                                                                                                                                                   |
| `immersivetech:boiler_tank`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredHeat`                                                                                                                                        |
| `immersivetech:cooling_tower`                 | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `fluidInput0`, `fluidInput1`, `time`                                                                                                       |
| `immersivetech:distiller`                     | Immersive Technology  | `fluidOutput`, `fluidInput`, `itemOutput`, `energy`, `time`, `chance`                                                                                                                      |
| `immersivetech:electrolytic_crucible_battery` | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidOutput2`, `itemOutput`, `fluidInput0`, `energy`, `time`                                                                                              |
| `immersivetech:gas_turbine`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `immersivetech:heat_exchanger`                | Immersive Technology  | `fluidOutput0`, `fluidOutput1`, `fluidInput0`, `fluidInput1`, `energy`, `time`                                                                                                             |
| `immersivetech:high_pressure_steam_turbine`   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `immersivetech:melting_crucible`              | Immersive Technology  | `fluidOutput`, `itemInput`, `time`, `requiredTemp?`                                                                                                                                        |
| `immersivetech:radiator`                      | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`                                                                                                                                                        |
| `immersivetech:solar_tower`                   | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `requiredTemp?`                                                                                                                                       |
| `immersivetech:steam_turbine`                 | Immersive Technology  | `fluidOutput`, `fluidInput`, `time`, `torque?`                                                                                                                                             |
| `tconstruct:alloy`                            | Tinkers' Construct    | `result`, `inputs`                                                                                                                                                                         |
| `tconstruct:casting_basin`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                           |
| `tconstruct:casting_table`                    | Tinkers' Construct    | `output`, `cast?`, `fluid`, `amount`, `time?`, `consumesCast?`, `switchOutputs?`                                                                                                           |
| `tconstruct:drying`                           | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                  |
| `tconstruct:drying_ore`                       | Tinkers' Construct    | `input`, `output`, `time`                                                                                                                                                                  |
| `tconstruct:entity_melting`                   | Tinkers' Construct    | `entity`, `fluid`                                                                                                                                                                          |
| `tconstruct:melting`                          | Tinkers' Construct    | `input`, `fluid`, `amount`                                                                                                                                                                 |
| `tconstruct:melting_ore`                      | Tinkers' Construct    | `input`, `fluid`, `amount`                                                                                                                                                                 |
| `tconstruct:smeltery_fuel`                    | Tinkers' Construct    | `fluid`, `duration`                                                                                                                                                                        |
| `industrialforegoing:bioreactor`              | Industrial Foregoing  | `input`                                                                                                                                                                                    |
| `industrialforegoing:extractor`               | Industrial Foregoing  | `input`, `output`, `breakChance?`                                                                                                                                                          |
| `industrialforegoing:fluid_dictionary`        | Industrial Foregoing  | `input`, `output`, `ratio`                                                                                                                                                                 |
| `industrialforegoing:ore_fermenter`           | Industrial Foregoing  | `input`, `output`                                                                                                                                                                          |
| `industrialforegoing:ore_sieve`               | Industrial Foregoing  | `input`, `output`, `sieveItem`                                                                                                                                                             |
| `industrialforegoing:ore_washer`              | Industrial Foregoing  | `ore`, `input`, `output`                                                                                                                                                                   |
| `industrialforegoing:protein_reactor`         | Industrial Foregoing  | `input`                                                                                                                                                                                    |
| `industrialforegoing:sludge_refiner`          | Industrial Foregoing  | `output`, `weight`                                                                                                                                                                         |
| `industrialforegoing:straw`                   | Industrial Foregoing  | `fluid`, `name`, `potion`, `duration`, `amplifier`                                                                                                                                         |
| `industrialforegoing:laser_drill`             | Industrial Foregoing  | `output`, `lens`, `weight`, `minY`, `maxY`, `whitelist?`, `blacklist?`                                                                                                                     |
| `chisel:carving`                              | Chisel                | `group`, `output?`, `order?`                                                                                                                                                               |
| `draconicevolution:fusion`                    | Draconic Evolution    | `output`, `catalyst`, `ingredients`, `energy`, `tier?`                                                                                                                                     |
| `appliedenergistics2:charger`                 | Applied Energistics 2 | `item`, `rate`                                                                                                                                                                             |
| `appliedenergistics2:grinder`                 | Applied Energistics 2 | `input`, `output`, `turns?`, `optional?`, `optional_chance?`, `second_optional?`, `second_chance?`                                                                                         |
| `appliedenergistics2:inscriber`               | Applied Energistics 2 | `type`, `input`, `output`, `top?`, `bottom?`                                                                                                                                               |
| `forestry:bronze_engine_fuel`                 | Forestry              | `fluid`, `powerPerCycle`, `burnDuration`, `dissipationMultiplier`                                                                                                                          |
| `forestry:carpenter`                          | Forestry              | `packagingTime`, `liquid?`, `box`, `product`, `materials`                                                                                                                                  |
| `forestry:centrifuge`                         | Forestry              | `timePerItem`, `resource`, `products`                                                                                                                                                      |
| `forestry:copper_engine_fuel`                 | Forestry              | `fuel`, `powerPerCycle`, `burnDuration`                                                                                                                                                    |
| `forestry:fabricator`                         | Forestry              | `plan`, `molten`, `result`, `pattern`                                                                                                                                                      |
| `forestry:fabricator_smelting`                | Forestry              | `resource`, `molten`, `meltingPoint`                                                                                                                                                       |
| `forestry:fermenter`                          | Forestry              | `resource`, `fermentationValue`, `modifier`, `output`, `liquid?`                                                                                                                           |
| `forestry:fermenter_fuel`                     | Forestry              | `item`, `fermentPerCycle`, `burnDuration`                                                                                                                                                  |
| `forestry:generator_fuel`                     | Forestry              | `fuel`, `eu`, `rate`                                                                                                                                                                       |
| `forestry:hygroregulator`                     | Forestry              | `resource`, `transferTime`, `tempChange`, `humidChange`                                                                                                                                    |
| `forestry:moistener`                          | Forestry              | `resource`, `product`, `timePerItem`                                                                                                                                                       |
| `forestry:moistener_resource`                 | Forestry              | `item`, `product`, `stage`, `moistenerValue`                                                                                                                                               |
| `forestry:rain_substrate`                     | Forestry              | `item`, `duration?`, `speed`                                                                                                                                                               |
| `forestry:squeezer`                           | Forestry              | `timePerItem`, `resources`, `liquid`, `remnants?`, `chance?`                                                                                                                               |
| `forestry:squeezer_container`                 | Forestry              | `container`, `time`, `remnants`, `chance`                                                                                                                                                  |
| `forestry:still`                              | Forestry              | `timePerUnit`, `input`, `output`                                                                                                                                                           |
| `ic2:macerator`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:extractor`                               | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:compressor`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:centrifuge`                              | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:block_cutter`                            | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:blast_furnace`                           | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_extruding`                  | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_cutting`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:metal_former_rolling`                    | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:ore_washing`                             | IndustrialCraft 2     | `input`, `metadata`, `replace`, `outputs`                                                                                                                                                  |
| `ic2:canner_bottle`                           | IndustrialCraft 2     | `container`, `fill`, `output`                                                                                                                                                              |
| `ic2:canner_enrich`                           | IndustrialCraft 2     | `fluid`, `additive`, `output`                                                                                                                                                              |
| `ic2:fermenter`                               | IndustrialCraft 2     | `input`, `inputAmount`, `heat`, `output`, `outputAmount`                                                                                                                                   |
| `ic2:electrolyzer`                            | IndustrialCraft 2     | `input`, `inputAmount`, `euPerTick`, `ticksNeeded`, `outputs`                                                                                                                              |
| `ic2:semi_fluid_generator`                    | IndustrialCraft 2     | `fluidName`, `energyPerMb`, `energyPerTick`                                                                                                                                                |
| `ic2:fluid_heat_generator`                    | IndustrialCraft 2     | `fluidName`, `amount`, `heat`                                                                                                                                                              |
| `ic2:liquid_heatup`                           | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                      |
| `ic2:liquid_cooldown`                         | IndustrialCraft 2     | `fluidName`, `fluidOutput`, `huPerMB`                                                                                                                                                      |
| `ic2:matter_amplifier`                        | IndustrialCraft 2     | `input`, `amplification`, `metadata`, `replace`                                                                                                                                            |
| `ic2:recycler_blacklist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                    |
| `ic2:recycler_whitelist`                      | IndustrialCraft 2     | `input`                                                                                                                                                                                    |
| `ic2:scrapbox_drops`                          | IndustrialCraft 2     | `drop`, `weight`                                                                                                                                                                           |
| `ic2classic:macerator`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:compressor`                       | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:extractor`                        | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:sawmill`                          | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:massfab_amplifier`                | IC2 Classic           | `input`, `amplification`, `id`                                                                                                                                                             |
| `ic2classic:recycler`                         | IC2 Classic           | `id`, `input`, `output`                                                                                                                                                                    |
| `ic2classic:electrolyzer_charge`              | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                          |
| `ic2classic:electrolyzer_discharge`           | IC2 Classic           | `id`, `input`, `output`, `energy`                                                                                                                                                          |
| `ic2classic:fluid_generator`                  | IC2 Classic           | `fluid`, `burnTicks`, `euPerTick`                                                                                                                                                          |
| `ic2classic:rare_earth`                       | IC2 Classic           | `value`, `items`                                                                                                                                                                           |
| `ic2classic:scrapbox`                         | IC2 Classic           | `drop`, `chance`                                                                                                                                                                           |
| `ic2classic:canner`                           | IC2 Classic           | `container`, `input`, `output`, `amount?`                                                                                                                                                  |
| `ic2classic:canner_fuel`                      | IC2 Classic           | `item`, `amount?`, `multiplier?`                                                                                                                                                           |
| `extrautils2:furnace`                         | Extra Utilities 2     | `input`, `output`                                                                                                                                                                          |
| `extrautils2:crusher`                         | Extra Utilities 2     | `input`, `output`, `secondary?`, `chance?`                                                                                                                                                 |
| `extrautils2:enchanter`                       | Extra Utilities 2     | `input`, `output`, `lapis`, `energy`, `gem`                                                                                                                                                |
| `extrautils2:resonator`                       | Extra Utilities 2     | `input`, `output`, `energy`, `ownerTag`                                                                                                                                                    |
| `extrautils2:generator_tnt`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_pink`                  | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_netherstar`            | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_ender`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_dragon`                | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_ice`                   | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_death`                 | Extra Utilities 2     | `input`, `energy`, `rate`                                                                                                                                                                  |
| `extrautils2:generator_lava`                  | Extra Utilities 2     | `energy`, `rate`, `fluid`, `amount`                                                                                                                                                        |
| `extrautils2:generator_redstone`              | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `fluid`, `amount`                                                                                                                                       |
| `extrautils2:generator_slime`                 | Extra Utilities 2     | `energy`, `rate`, `item`, `count`, `item2`                                                                                                                                                 |
| `extrautils2:grid_power`                      | Extra Utilities 2     | `generator`, `multiplier`, `scaling`                                                                                                                                                       |
| `botania:apothecary`                          | Botania               | `output`, `inputs`                                                                                                                                                                         |
| `botania:brew`                                | Botania               | `brew`                                                                                                                                                                                     |
| `botania:brew_recipe`                         | Botania               | `brew`, `inputs`                                                                                                                                                                           |
| `botania:elven_trade`                         | Botania               | `outputs`, `inputs`                                                                                                                                                                        |
| `botania:flower_menu`                         | Botania               | `key`                                                                                                                                                                                      |
| `botania:flowers`                             | Botania               | `key`, `class`, `mod?`                                                                                                                                                                     |
| `botania:knowledge`                           | Botania               | `id`, `color`, `autoUnlock`                                                                                                                                                                |
| `botania:lexicon_category`                    | Botania               | `name`, `icon`, `priority`                                                                                                                                                                 |
| `botania:lexicon_entry`                       | Botania               | `name`, `category`, `icon?`, `priority?`, `knowledge?`                                                                                                                                     |
| `botania:lexicon_page`                        | Botania               | `entry`, `type`, `name`, `index?`, `resource?`, `recipe?`, `output?`, `brew?`, `bottom?`                                                                                                   |
| `botania:magnet_block`                        | Botania               | `block`, `meta`                                                                                                                                                                            |
| `botania:magnet_item`                         | Botania               | `item`                                                                                                                                                                                     |
| `botania:mana_alchemy`                        | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:mana_conjuration`                    | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:mana_infusion`                       | Botania               | `output`, `input`, `mana`                                                                                                                                                                  |
| `botania:orechid`                             | Botania               | `ore`, `weight`                                                                                                                                                                            |
| `botania:orechid_ignem`                       | Botania               | `ore`, `weight`                                                                                                                                                                            |
| `botania:pure_daisy`                          | Botania               | `input`, `output`, `time?`                                                                                                                                                                 |
| `botania:rune_altar`                          | Botania               | `output`, `mana`, `inputs`                                                                                                                                                                 |
| `astralsorcery:altar`                         | Astral Sorcery        | `tier`, `id`, `output`, `rows`, `key`, `starlight?`, `constellation?`, `outer?`, `attunement_slots`, `constellation_slots`, `trait_slots`                                                  |
| `astralsorcery:chalice_interaction`           | Astral Sorcery        | `probability`, `fluid1`, `fluid2`, `action`                                                                                                                                                |
| `astralsorcery:fountain`                      | Astral Sorcery        | `fluid`, `rarity`, `guaranteedAmount`, `additionalRandomAmount`                                                                                                                            |
| `astralsorcery:grindstone`                    | Astral Sorcery        | `recipe`                                                                                                                                                                                   |
| `astralsorcery:infusion`                      | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                       |
| `astralsorcery:infusion_low`                  | Astral Sorcery        | `output`, `input`, `consumptionChance?`, `chalices?`                                                                                                                                       |
| `astralsorcery:light_transmutation`           | Astral Sorcery        | `transmutation`, `constellation?`                                                                                                                                                          |
| `astralsorcery:lightwell`                     | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`, `color`                                                                                                                  |
| `astralsorcery:constellation_map_effect`      | Astral Sorcery        | `constellation`, `enchantments`, `potions`                                                                                                                                                 |
| `astralsorcery:aevitas_ore_perk`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:mineralis_ritual`              | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:treasure_shrine`               | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:perk_void_trash_replacement`   | Astral Sorcery        | `ore`, `weight`                                                                                                                                                                            |
| `astralsorcery:research`                      | Astral Sorcery        | `op?`, `name`, `tab`, `x`, `z`, `icon?`, `texture?`, `pages`, `connections?`, `from`, `to`                                                                                                 |
| `astralsorcery:constellation`                 | Astral Sorcery        | `type`, `name`, `color?`, `stars?`, `connections`, `phases?`, `signature?`, `constellation`                                                                                                |
| `astralsorcery:perk_tree`                     | Astral Sorcery        | `op`, `perk`, `x`, `y`, `to`, `connect`, `modifiers`, `multiplier`, `cap?`, `xp?`                                                                                                          |
| `armorplus:workbench`                         | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:high_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:ulti_tech_bench`                   | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:champion_bench`                    | ArmorPlus             | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `armorplus:lava_infuser`                      | ArmorPlus             | `input`, `output`, `xp?`                                                                                                                                                                   |
| `avaritia:extreme_crafting`                   | Avaritia              | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `avaritia:compressor`                         | Avaritia              | `name`, `output`, `cost`, `absolute?`, `ingredients`                                                                                                                                       |
| `extendedcrafting:table`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `tier?`                                                                                                                            |
| `extendedcrafting:ender`                      | Extended Crafting     | `pattern`, `key`, `ingredients`, `output`, `mirrored?`, `time?`                                                                                                                            |
| `extendedcrafting:compression`                | Extended Crafting     | `output`, `input`, `inputCount`, `catalyst`, `consumeCatalyst?`, `powerCost`, `powerRate?`                                                                                                 |
| `extendedcrafting:combination`                | Extended Crafting     | `output`, `cost`, `perTick?`, `input`, `pedestals`                                                                                                                                         |
| `betterwithmods:anvil`                        | Better With Mods      | `pattern`, `key`, `ingredients`, `output`, `mirrored?`                                                                                                                                     |
| `pyrotech:campfire`                           | Pyrotech              | `name`, `output`, `input`, `ticks`                                                                                                                                                         |
| `pyrotech:anvil`                              | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tier`, `inherit?`                                                                                                                              |
| `pyrotech:barrel`                             | Pyrotech              | `name`, `output`, `inputs`, `fluid`, `time`                                                                                                                                                |
| `pyrotech:chopping_block`                     | Pyrotech              | `name`, `output`, `input`, `chops?`, `quantities?`, `inherit?`                                                                                                                             |
| `pyrotech:compacting_bin`                     | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses?`, `inherit?`                                                                                                                               |
| `pyrotech:compost_bin`                        | Pyrotech              | `name`, `output`, `input`, `value?`                                                                                                                                                        |
| `pyrotech:crude_drying_rack`                  | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:drying_rack`                        | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:pit_kiln`                           | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                             |
| `pyrotech:soaking_pot`                        | Pyrotech              | `name`, `output`, `input`, `fluid`, `campfire`, `time`                                                                                                                                     |
| `pyrotech:tanning_rack`                       | Pyrotech              | `name`, `output`, `input`, `rainFailureItem?`, `time`                                                                                                                                      |
| `pyrotech:stone_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`, `inherit?`                                                                                                             |
| `pyrotech:brick_kiln`                         | Pyrotech              | `name`, `output`, `input`, `time`, `failureChance`, `failureItems`                                                                                                                         |
| `pyrotech:stone_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`, `inherit?`                                                                                                                                             |
| `pyrotech:brick_oven`                         | Pyrotech              | `name`, `output`, `input`, `time?`                                                                                                                                                         |
| `pyrotech:stone_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`, `inherit?`                                                                                                                                              |
| `pyrotech:brick_crucible`                     | Pyrotech              | `name`, `output`, `input`, `time`                                                                                                                                                          |
| `pyrotech:stone_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`, `inherit?`                                                                                                                        |
| `pyrotech:brick_sawmill`                      | Pyrotech              | `name`, `output`, `input`, `time`, `blade`, `woodChips`                                                                                                                                    |
| `pyrotech:worktable`                          | Pyrotech              | `name`, `recipe`, `tool?`, `toolDamage?`, `stages?`                                                                                                                                        |
| `pyrotech:worktable_blacklist`                | Pyrotech              | `recipe`                                                                                                                                                                                   |
| `pyrotech:worktable_whitelist`                | Pyrotech              | `recipe`                                                                                                                                                                                   |
| `pyrotech:pit_burn`                           | Pyrotech              | `name`, `output`, `inputMatcher`, `burnStages`, `totalBurnTimeTicks`, `fluidProduced?`, `failureChance`, `failureItems`, `requiresRefractoryBlocks`, `fluidLevelAffectsFailureChance`      |
| `pyrotech:bloomery`                           | Pyrotech              | `name`, `output`, `input`, `burnTimeTicks`, `experience`, `failureChance`, `bloomYieldMin`, `bloomYieldMax`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers`, `langKey?`, `inherit?` |
| `pyrotech:wither_forge`                       | Pyrotech              | `pyrotech:bloomery`와 같은 키                                                                                                                                                              |
| `pyrotech:bloomery_anvil`                     | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                         |
| `pyrotech:wither_forge_anvil`                 | Pyrotech              | `name`, `output`, `input`, `hits`, `type`, `tiers`                                                                                                                                         |
| `pyrotech:mechanical_compacting_bin`          | Pyrotech              | `name`, `output`, `input`, `amount`, `toolUses`                                                                                                                                            |
| `pyrotech:stages`                             | Pyrotech              | `target`, 장치 이름; `stages`, 단계 이름 또는 `and`, `or`, `not` 트리                                                                                                                      |
| `pyrotech:lists`                              | Pyrotech              | `target`, 목록 이름 여덟 개 중 하나; `item`                                                                                                                                                |
| `pyrotech:biome_speed`                        | Pyrotech              | `target`, `drying_rack` 또는 `crude_drying_rack`; `biome`; `speed`                                                                                                                         |
| `pyrotech:fuel_modifier`                      | Pyrotech              | `target`, `bloomery` 또는 `wither_forge`; `fuel`; `value`                                                                                                                                  |
| `advancedmortars:mortar`                      | Advanced Mortars      | `types`, `output`, `duration`, `secondaryOutput?`, `secondaryChance?`, `inputs`                                                                                                            |
| `advancedrocketry:arc_furnace`                | Advanced Rocketry     | `inputs?`, `fluidInputs?`, `outputs?`, `fluidOutputs?`, `time`, `power`, `outputSize?`                                                                                                     |
| `advancedrocketry:centrifuge`                 | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:chemical_reactor`           | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:crystallizer`               | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:cutting_machine`            | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:electrolyser`               | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:laser_etcher`               | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:lathe`                      | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:plate_press`                | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:precision_assembler`        | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `advancedrocketry:rolling_machine`            | Advanced Rocketry     | `advancedrocketry:arc_furnace`와 같은 키                                                                                                                                                   |
| `aether:accessory`                            | The Aether            | `item`, `type`                                                                                                                                                                             |
| `aether:enchanter`                            | The Aether            | `input`, `output`, `time`                                                                                                                                                                  |
| `aether:enchanter_fuel`                       | The Aether            | `fuel`, `time`                                                                                                                                                                             |
| `aether:freezer`                              | The Aether            | `input`, `output`, `time`                                                                                                                                                                  |
| `aether:freezer_fuel`                         | The Aether            | `fuel`, `time`                                                                                                                                                                             |
| `alchemistry:atomizer`                        | Alchemistry           | `reversible?`, `input`, `output`                                                                                                                                                           |
| `alchemistry:combiner`                        | Alchemistry           | `output`, `inputs`, `gamestage?`                                                                                                                                                           |
| `alchemistry:dissolver`                       | Alchemistry           | `input`, `reversible?`, `outputs`                                                                                                                                                          |
| `alchemistry:electrolyzer`                    | Alchemistry           | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?`                                                                                                                             |
| `alchemistry:evaporator`                      | Alchemistry           | `input`, `output`                                                                                                                                                                          |
| `alchemistry:liquifier`                       | Alchemistry           | `input`, `output`                                                                                                                                                                          |
| `arcanearchives:gem_cutting_table`            | Arcane Archives       | `recipe`, `name`, `result`, `ingredients`를 가진 객체; `ingredients`는 `stack`을 가진 객체의 목록                                                                                          |
| `arcaneworld:ritual_arena`                    | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                     |
| `arcaneworld:ritual_command`                  | Arcane World          | `name`, `key`, `commands`, `ingredients`; 추가만 가능                                                                                                                                      |
| `arcaneworld:ritual_create_item`              | Arcane World          | `name`, `key`, `result`, `ingredients`                                                                                                                                                     |
| `arcaneworld:ritual_dragon_breath`            | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                               |
| `arcaneworld:ritual_dungeon`                  | Arcane World          | `name`, `key`, `ingredients`                                                                                                                                                               |
| `arcaneworld:ritual_summon`                   | Arcane World          | `name`, `key`, `entity`, `ingredients`                                                                                                                                                     |
| `arcaneworld:ritual_time`                     | Arcane World          | `name`, `key`, `time`, `ingredients`                                                                                                                                                       |
| `arcaneworld:ritual_weather`                  | Arcane World          | `name`, `key`, `weather`, `ingredients`                                                                                                                                                    |
| `atum:kiln`                                   | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                    |
| `atum:kiln_ore`                               | Atum                  | `name`, `input`, `output`, `experience`                                                                                                                                                    |
| `atum:quern`                                  | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                     |
| `atum:quern_ore`                              | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                     |
| `atum:spinning_wheel`                         | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                     |
| `atum:spinning_wheel_ore`                     | Atum                  | `name`, `input`, `output`, `rotations`                                                                                                                                                     |
| `betterwithaddons:drying_box`                 | Better With Addons    | `input`, `output`                                                                                                                                                                          |
| `betterwithaddons:fire_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                |
| `betterwithaddons:infuser`                    | Better With Addons    | `recipe`, `spirits`                                                                                                                                                                        |
| `betterwithaddons:lure_tree`                  | Better With Addons    | `stack`, `amount`                                                                                                                                                                          |
| `betterwithaddons:packing`                    | Better With Addons    | `output`, `jeiOutput?`, `input`; Better With Mods CondensedOutputs 모듈이 필요합니다                                                                                                       |
| `betterwithaddons:rotting`                    | Better With Addons    | `match`, `time`, `baseName`, `rotted`                                                                                                                                                      |
| `betterwithaddons:sand_net`                   | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                |
| `betterwithaddons:soaking_box`                | Better With Addons    | `input`, `output`                                                                                                                                                                          |
| `betterwithaddons:spindle`                    | Better With Addons    | `outputs`, `input`, `consumesSpindle`; Better With Mods CondensedOutputs 모듈이 필요합니다                                                                                                 |
| `betterwithaddons:tatara`                     | Better With Addons    | `input`, `output`                                                                                                                                                                          |
| `betterwithaddons:transmutation`              | Better With Addons    | `input`, `spirits`, `output`                                                                                                                                                               |
| `betterwithaddons:water_net`                  | Better With Addons    | `outputs`, `input`, `sand?`                                                                                                                                                                |
| `thebetweenlands:animator`                    | The Betweenlands      | `input`, `fuel`, `life`, `result`                                                                                                                                                          |
| `thebetweenlands:compost`                     | The Betweenlands      | `amount`, `time`, `input`                                                                                                                                                                  |
| `thebetweenlands:crab_pot_bubbler`            | The Betweenlands      | `output`, `input`                                                                                                                                                                          |
| `thebetweenlands:crab_pot_silt`               | The Betweenlands      | `output`, `input`                                                                                                                                                                          |
| `thebetweenlands:druid_altar`                 | The Betweenlands      | `input1`, `input2`, `input3`, `input4`, `output`                                                                                                                                           |
| `thebetweenlands:pestle_mortar`               | The Betweenlands      | `output`, `input`                                                                                                                                                                          |
| `thebetweenlands:purifier`                    | The Betweenlands      | `output`, `input`                                                                                                                                                                          |
| `thebetweenlands:smoking_rack`                | The Betweenlands      | `output`, `time`, `input`                                                                                                                                                                  |
| `thebetweenlands:steeping_pot`                | The Betweenlands      | `output`, `fluid`, `input`                                                                                                                                                                 |
| `quarryplus:workbench`                        | Quarry Plus           | `name`, `output`, `energy`, `inputs`                                                                                                                                                       |
| `astralsorcery:light_transmutation_block`     | Astral Sorcery        | `input`, `output`, `inputDisplay`, `outputDisplay?`, `cost`, `constellation?`                                                                                                              |
| `astralsorcery:lightwell_nocolor`             | Astral Sorcery        | `catalyst`, `fluid`, `productionMultiplier`, `shatterMultiplier`                                                                                                                           |
| `betterwithaddons:lure_tree_blacklist`        | Better With Addons    | `entity`                                                                                                                                                                                   |
| `betterwithmods:cauldron`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                     |
| `betterwithmods:crucible`                     | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`, `priority?`                                                                                                                                     |
| `betterwithmods:heat`                         | Better With Mods      | `input`, `heat`                                                                                                                                                                            |
| `betterwithmods:hopper`                       | Better With Mods      | `name`, `input`, `output?`, `inWorldItemOutput?`                                                                                                                                           |
| `betterwithmods:hopper_filters`               | Better With Mods      | `name`, `filter`, `filtered?`                                                                                                                                                              |
| `betterwithmods:kiln`                         | Better With Mods      | `input`, `output`, `heat?`, `ignoreHeat?`                                                                                                                                                  |
| `betterwithmods:mill`                         | Better With Mods      | `input`, `output`, `sound?`, `ticks?`, `priority?`                                                                                                                                         |
| `betterwithmods:saw`                          | Better With Mods      | `input`, `output`                                                                                                                                                                          |
| `betterwithmods:turntable`                    | Better With Mods      | `input`, `output?`, `outputBlock?`, `rotations?`                                                                                                                                           |
| `bloodmagic:alchemy_array_catalyst`           | Blood Magic           | 없음 (제거만 가능)                                                                                                                                                                         |
| `bloodmagic:tranquility_block`                | Blood Magic           | `block`, `tranquility`                                                                                                                                                                     |
| `enderio:sagmill_grinding`                    | Ender IO              | `input`, `duration`, `chance?`, `power?`, `grinding?`                                                                                                                                      |
| `forestry:fermenter_ore`                      | Forestry              | `resource`, `fermentationValue?`, `modifier?`, `output`, `liquid?`                                                                                                                         |
| `ic2classic:canner_repair`                    | IC2 Classic           | `item`, `meta?`, `input`, `amount?`, `effect`                                                                                                                                              |
| `inspirations:anvil_breaking`                 | Inspirations          | 추가 불가                                                                                                                                                                                  |
| `inspirations:anvil_smashing`                 | Inspirations          | `input`, `output`                                                                                                                                                                          |
| `inspirations:anvil_smashing_blocks`          | Inspirations          | `input`, `output`                                                                                                                                                                          |
| `inspirations:cauldron_brewing`               | Inspirations          | `inputPotion`, `input`, `outputPotion`                                                                                                                                                     |
| `inspirations:cauldron_dye`                   | Inspirations          | `input`, `dye`, `output`, `levels`                                                                                                                                                         |
| `inspirations:cauldron_fill`                  | Inspirations          | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound`                                                                                                                             |
| `inspirations:cauldron_mix`                   | Inspirations          | `fluidInput`, `secondFluidInput`, `output`                                                                                                                                                 |
| `inspirations:cauldron_potion`                | Inspirations          | `input`, `inputPotion`, `output`, `levels`, `boiling?`                                                                                                                                     |
| `inspirations:cauldron_standard`              | Inspirations          | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound`                                                                                                                             |
| `inspirations:cauldron_transform`             | Inspirations          | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`                                                                                                                                 |
| `integrateddynamics:drying_basin`             | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                       |
| `integrateddynamics:mechanical_drying_basin`  | Integrated Dynamics   | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?`                                                                                       |
| `integrateddynamics:mechanical_squeezer`      | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                                                                                                      |
| `integrateddynamics:squeezer`                 | Integrated Dynamics   | `input`, `outputs?`, `fluid?`, `amount?`                                                                                                                                                   |
| `lazyae2:aggregator`                          | LazyAE2               | `inputs`, `output`                                                                                                                                                                         |
| `lazyae2:centrifuge`                          | LazyAE2               | `input`, `output`                                                                                                                                                                          |
| `lazyae2:energizer`                           | LazyAE2               | `input`, `output`, `energy`                                                                                                                                                                |
| `lazyae2:etcher`                              | LazyAE2               | `input`, `top?`, `bottom?`, `output`                                                                                                                                                       |
| `lightningcraft:crusher`                      | LightningCraft        | `input`, `output`                                                                                                                                                                          |
| `lightningcraft:infusion`                     | LightningCraft        | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?`                                                                                                                                     |
| `lightningcraft:transformation`               | LightningCraft        | `inputs`, `output`                                                                                                                                                                         |
| `magneticraft:crushing_table`                 | Magneticraft          | `input`, `output`                                                                                                                                                                          |
| `magneticraft:gasification_unit`              | Magneticraft          | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`                                                                                                                          |
| `magneticraft:grinder`                        | Magneticraft          | `input`, `output`, `secondary?`, `chance?`, `ticks`                                                                                                                                        |
| `magneticraft:hydraulic_press`                | Magneticraft          | `input`, `output`, `ticks`, `mode?`                                                                                                                                                        |
| `magneticraft:oil_heater`                     | Magneticraft          | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                                                                                                                                 |
| `magneticraft:refinery`                       | Magneticraft          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration`                                                                                                                  |
| `magneticraft:sieve`                          | Magneticraft          | `input`, `outputs`, `duration`                                                                                                                                                             |
| `magneticraft:sluice_box`                     | Magneticraft          | `input`, `outputs`                                                                                                                                                                         |
| `magneticraft:thermopile`                     | Magneticraft          | `state`, `temperature?`, `conductivity?`                                                                                                                                                   |
| `mysticalagriculture:reprocessor`             | Mystical Agriculture  | `output`, `input`                                                                                                                                                                          |
| `naturesaura:altar`                           | Nature's Aura         | `name?`, `input`, `output`, `catalyst?`, `aura`, `time`                                                                                                                                    |
| `naturesaura:offering`                        | Nature's Aura         | `name?`, `input`, `catalyst`, `output`                                                                                                                                                     |
| `naturesaura:ritual`                          | Nature's Aura         | `name?`, `sapling`, `output`, `time`, `input`                                                                                                                                              |
| `naturesaura:spawning`                        | Nature's Aura         | `name?`, `entity`, `aura`, `time`, `input`                                                                                                                                                 |
| `pneumaticcraft:amadron_periodic`             | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                       |
| `pneumaticcraft:amadron_static`               | PneumaticCraft        | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                                                                                                       |
| `pneumaticcraft:assembly_drill`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                          |
| `pneumaticcraft:assembly_laser`               | PneumaticCraft        | `input`, `output`                                                                                                                                                                          |
| `pneumaticcraft:explosion`                    | PneumaticCraft        | `input`, `output`, `loss_rate?`                                                                                                                                                            |
| `pneumaticcraft:heat_frame_cooling`           | PneumaticCraft        | `input`, `output`                                                                                                                                                                          |
| `pneumaticcraft:liquid_fuel`                  | PneumaticCraft        | `fluid_input`, `pressure`                                                                                                                                                                  |
| `pneumaticcraft:plastic_mixer`                | PneumaticCraft        | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?`                                                                              |
| `pneumaticcraft:pressure_chamber`             | PneumaticCraft        | `inputs`, `pressure`, `outputs`                                                                                                                                                            |
| `pneumaticcraft:refinery`                     | PneumaticCraft        | `temperature?`, `input`, `outputs`                                                                                                                                                         |
| `pneumaticcraft:thermopneumatic`              | PneumaticCraft        | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                                                                                              |
| `pneumaticcraft:xp_fluid`                     | PneumaticCraft        | `fluid_input`, `ratio`                                                                                                                                                                     |
| `primaltech:clay_kiln`                        | Primal Tech           | `input`, `output`, `cookTime?`                                                                                                                                                             |
| `primaltech:stone_anvil`                      | Primal Tech           | `input`, `output`                                                                                                                                                                          |
| `primaltech:water_saw`                        | Primal Tech           | `input`, `output`, `choppingTime?`                                                                                                                                                         |
| `primaltech:wooden_basin`                     | Primal Tech           | `inputs`, `fluid`, `amount?`, `output`                                                                                                                                                     |
| `prodigytech:atomic_reshaper`                 | ProdigyTech           | `input`, `outputs`, `weights?`, `time?`, `primordium`                                                                                                                                      |
| `prodigytech:dampener`                        | ProdigyTech           | `input`, `power`                                                                                                                                                                           |
| `prodigytech:explosion_furnace`               | ProdigyTech           | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?`                                                                                                                               |
| `prodigytech:explosive`                       | ProdigyTech           | `input`, `power`                                                                                                                                                                           |
| `prodigytech:heat_sawmill`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                        |
| `prodigytech:magnetic_reassembler`            | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                 |
| `prodigytech:ore_refinery`                    | ProdigyTech           | `input`, `output`, `time?`, `secondary?`, `chance?`                                                                                                                                        |
| `prodigytech:primordialis_reactor`            | ProdigyTech           | `input`                                                                                                                                                                                    |
| `prodigytech:rotary_grinder`                  | ProdigyTech           | `input`, `output`, `time?`                                                                                                                                                                 |
| `prodigytech:solderer`                        | ProdigyTech           | `pattern`, `input?`, `output`, `gold`, `time?`                                                                                                                                             |
| `prodigytech:zorra_bow`                       | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                     |
| `prodigytech:zorra_sword`                     | ProdigyTech           | `enchantment`, `level`                                                                                                                                                                     |
| `projecte:entity_randomizer_mobs`             | ProjectE              | `entity`                                                                                                                                                                                   |
| `projecte:entity_randomizer_peacefuls`        | ProjectE              | `entity`                                                                                                                                                                                   |
| `projecte:world_transmutation`                | ProjectE              | `input`, `output`, `alt?`                                                                                                                                                                  |
| `randomthings:anvil`                          | Random Things         | `first`, `second`, `output`, `cost`                                                                                                                                                        |
| `randomthings:imbuing`                        | Random Things         | `main`, `inputs`, `output`                                                                                                                                                                 |
| `roots:animal_harvest`                        | Roots                 | `name?`, `entity`                                                                                                                                                                          |
| `roots:animal_harvest_fish`                   | Roots                 | `name?`, `output`, `weight`                                                                                                                                                                |
| `roots:bark_carving`                          | Roots                 | `name?`, `input`, `output`                                                                                                                                                                 |
| `roots:chrysopoeia`                           | Roots                 | `name?`, `input`, `output`                                                                                                                                                                 |
| `roots:fey_crafter`                           | Roots                 | `name?`, `output`, `xp?`, `inputs`                                                                                                                                                         |
| `roots:flower_generation`                     | Roots                 | `name?`, `flower`, `allowedSoils?`                                                                                                                                                         |
| `roots:life_essence`                          | Roots                 | `entity`                                                                                                                                                                                   |
| `roots:modifiers`                             | Roots                 | `modifier?`, `spell?`, `disable_all?`                                                                                                                                                      |
| `roots:mortar`                                | Roots                 | `name?`, `output`, `inputs`, `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?`, `generate?`                                                                                       |
| `roots:moss`                                  | Roots                 | `input`, `output`                                                                                                                                                                          |
| `roots:pacifist`                              | Roots                 | `name?`, `entity`                                                                                                                                                                          |
| `roots:pyre`                                  | Roots                 | `name?`, `output`, `xp?`, `inputs`, `burnTime?`                                                                                                                                            |
| `roots:rituals`                               | Roots                 | `ritual?`, `recipe?`, `disabled?`, `properties?`, `disable_all?`                                                                                                                           |
| `roots:runic_shear_block`                     | Roots                 | `name?`, `state`, `replacement`, `output`, `display?`                                                                                                                                      |
| `roots:runic_shear_entity`                    | Roots                 | `name?`, `entity`, `output`, `cooldown?`                                                                                                                                                   |
| `roots:spells`                                | Roots                 | `spell?`, `recipe?`, `disabled?`, `properties?`, `sound?`, `costs?`, `clear_costs?`, `disable_all?`                                                                                        |
| `roots:summon_creature`                       | Roots                 | `name?`, `entity`, `inputs`                                                                                                                                                                |
| `roots:transmutation`                         | Roots                 | `name?`, `start`, `state?`, `output?`                                                                                                                                                      |
| `rustic:alchemy`                              | Rustic                | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?`                                                                                          |
| `rustic:brewing_barrel`                       | Rustic                | `output`, `input`                                                                                                                                                                          |
| `rustic:crushing_tub`                         | Rustic                | `input`, `fluid`, `amount`, `byproduct?`                                                                                                                                                   |
| `rustic:evaporating_basin`                    | Rustic                | `fluid`, `amount`, `output`, `time?`                                                                                                                                                       |
| `silentgems:chaos_altar`                      | Silent's Gems         | `output`, `cost`, `catalyst?`, `input`                                                                                                                                                     |
| `tcomplement:high_oven`                       | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                       |
| `tcomplement:high_oven_fuel`                  | Tinkers' Complement   | `input`, `time?`, `rate?`                                                                                                                                                                  |
| `tcomplement:high_oven_heating`               | Tinkers' Complement   | `input`, `output`, `temperature?`, `time?`                                                                                                                                                 |
| `tcomplement:high_oven_mixing`                | Tinkers' Complement   | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?`               |
| `tcomplement:melter`                          | Tinkers' Complement   | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                                       |
| `tcomplement:melter_blacklist`                | Tinkers' Complement   | `input`                                                                                                                                                                                    |
| `techreborn:alloy_smelter`                    | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:assembling_machine`               | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:blast_furnace`                    | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                                                                                                      |
| `techreborn:centrifuge`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:chemical_reactor`                 | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:compressor`                       | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:distillation_tower`               | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                         |
| `techreborn:extractor`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:fluid_replicator`                 | Tech Reborn           | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                                                                                              |
| `techreborn:fuel_diesel_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                          |
| `techreborn:fuel_gas_turbine`                 | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                          |
| `techreborn:fuel_plasma_generator`            | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                          |
| `techreborn:fuel_semi_fluid_generator`        | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                          |
| `techreborn:fuel_thermal_generator`           | Tech Reborn           | `fluidInput`, `energy`, `perTick`                                                                                                                                                          |
| `techreborn:fusion_reactor`                   | Tech Reborn           | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                                                                                                  |
| `techreborn:grinder`                          | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:implosion_compressor`             | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                     |
| `techreborn:industrial_electrolyzer`          | Tech Reborn           | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                                                                                                         |
| `techreborn:industrial_grinder`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                           |
| `techreborn:industrial_sawmill`               | Tech Reborn           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                                                                                                           |
| `techreborn:plate_bending_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:rolling_machine`                  | Tech Reborn           | `pattern?`, `key?`, `ingredients?`, `output`, `mirrored?`                                                                                                                                  |
| `techreborn:scrapbox`                         | Tech Reborn           | `output`, `time?`, `perTick?`                                                                                                                                                              |
| `techreborn:solid_canning_machine`            | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `techreborn:vacuum_freezer`                   | Tech Reborn           | `input`, `output`, `time?`, `perTick?`                                                                                                                                                     |
| `techreborn:wire_mill`                        | Tech Reborn           | `input`, `output`, `time`, `perTick`                                                                                                                                                       |
| `thaumcraft:arcane_shaped`                    | Thaumcraft            | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                            |
| `thaumcraft:arcane_shapeless`                 | Thaumcraft            | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                                                                                                                  |
| `thaumcraft:aspect`                           | Thaumcraft            | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                                                                                                     |
| `thaumcraft:crucible`                         | Thaumcraft            | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                                                                                                      |
| `thaumcraft:dust_trigger_block`               | Thaumcraft            | `research`, `block`, `output`                                                                                                                                                              |
| `thaumcraft:dust_trigger_ore`                 | Thaumcraft            | `research`, `ore`, `output`                                                                                                                                                                |
| `thaumcraft:entity_aspects`                   | Thaumcraft            | `entity`, `strip?`, `aspects?`                                                                                                                                                             |
| `thaumcraft:infusion`                         | Thaumcraft            | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                                                                                                               |
| `thaumcraft:loot_bag_common`                  | Thaumcraft            | `item`, `weight`                                                                                                                                                                           |
| `thaumcraft:loot_bag_rare`                    | Thaumcraft            | `item`, `weight`                                                                                                                                                                           |
| `thaumcraft:loot_bag_uncommon`                | Thaumcraft            | `item`, `weight`                                                                                                                                                                           |
| `thaumcraft:object_aspects`                   | Thaumcraft            | `object`, `strip?`, `aspects?`                                                                                                                                                             |
| `thaumcraft:research_category`                | Thaumcraft            | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                                                                                                       |
| `thaumcraft:scannable`                        | Thaumcraft            | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?`                                                                                    |
| `thaumcraft:smelting_bonus`                   | Thaumcraft            | `input`, `output`, `chance?`                                                                                                                                                               |
| `thaumcraft:warp`                             | Thaumcraft            | `item`, `amount`                                                                                                                                                                           |
| `theaurorian:moonlight_forge`                 | The Aurorian          | `input1`, `input2`, `output`                                                                                                                                                               |
| `theaurorian:scrapper`                        | The Aurorian          | `input`, `output`                                                                                                                                                                          |
| `thebetweenlands:steeping_pot_accepted`       | The Betweenlands      | `stack`                                                                                                                                                                                    |
| `thebetweenlands:steeping_pot_fluid`          | The Betweenlands      | `fluidOutput`, `meta?`, `fluid`, `input`                                                                                                                                                   |
| `woot:anvil`                                  | Woot                  | `output`, `base`, `inputs`, `preserveBase?`                                                                                                                                                |
| `woot:drops`                                  | Woot                  | `name`, `tag?`, `output`, `chance`, `size`                                                                                                                                                 |
| `woot:mob_config`                             | Woot                  | `name`, `tag?`, `value`, `key`                                                                                                                                                             |
| `woot:policy`                                 | Woot                  | `list`, `value`, `tag?`                                                                                                                                                                    |
| `woot:spawning`                               | Woot                  | `name`, `tag?`, `items?`, `fluids?`                                                                                                                                                        |

`pyrotech:bloomery`와 `pyrotech:wither_forge` 레시피에는 같은 `name`을 가진 두 번째 항목이 `pyrotech:bloomery_anvil` 또는 `pyrotech:wither_forge_anvil`에 있어야 하며, 없으면 블룸을 두드릴 수 없습니다. 레시피를 제거할 때는 두 브리지 모두에서 제거하세요. `inherit: true`인 `pyrotech:bloomery` 항목은 와이더 포지 레시피와 그 모루 레시피도 추가하며, 그렇지 않으면 아무것도 복사되지 않습니다. `fluidProduced`와 `langKey`는 항상 적으며, 유체나 텍스트를 쓰거나 없으면 `null`을 씁니다(`langKey`가 `null`이면 입력에서 키를 가져옵니다). 워크테이블 브리지는 도구 없이 레시피를 추가하며, `mirrored: false`는 모양 있는 레시피가 거울상과 맞지 않게 합니다.

`inherit` 항목은 설정하지 않으면 `false`이며, 설정하면 CraftTweaker의 `inherit`처럼 다음 단계의 기계에도 레시피를 추가합니다. 복사본은 `<네임스페이스>:<원본 기계>/<이름>`으로 이름이 붙습니다. 예를 들어 건조대 레시피 `rdpl:x`는 돌 오븐에서 `rdpl:drying_rack/x`, 벽돌 오븐에서 `rdpl:stone_oven/drying_rack/x`가 됩니다. 화강암 모루 레시피만 넘어가며(아이언클래드와 옵시디언으로), 아이언클래드 모루 레시피는 옵시디언으로만 넘어갑니다. 용광로 레시피는 Pyrotech 설정의 망치 타격 횟수로 와이더 포지 모루 레시피도 함께 얻습니다. 나무 써는 블록 레시피는 날 등급마다 하나씩, 네 개의 돌 제재소 레시피가 되며 `pyrotech:chopping_block/<이름>_tier_0`부터 `_tier_3`까지 이름이 붙고 각각 벽돌 제재소로 복사됩니다. 같은 경로로 나무 써는 블록 레시피를 추가하는 두 팩은 충돌합니다. Pyrotech 모듈이 꺼진 등급은 건너뜁니다.

`ic2:` 브리지는 실험 버전 IndustrialCraft 2에서만, `ic2classic:` 브리지는 IndustrialCraft 2 Classic에서만 로드됩니다. 둘 다 모드 id `ic2`를 쓰고, 각 브리지는 한쪽 빌드에만 있는 클래스를 지정하기 때문입니다([팩 옵션](02-how-packs-work.md#팩-옵션) 참고). `ic2:scrapbox_drops`의 스크랩 상자 드롭에는 갱신이 없습니다. 제거 후에도 남은 드롭은 예전 확률 범위를 그대로 유지합니다. `extrautils2:furnace`의 기본 제공 레시피는 바닐라 제련을 그대로 따르므로, 이 브리지의 `remove`는 이들과 절대 맞지 않습니다. 이들은 바닐라 제련([화로 레시피와 연료](04-crafting-loot-and-trade.md#화로-레시피와-연료))으로 제거하고, 브리지는 화로 전용 레시피를 추가할 때만 쓰세요.

### 제외된 기계

*레시피 브리지*

이 기계들은 아래 이유로 브리지가 없습니다.

| 계열                                                       | 브리지가 없는 이유                                                      |
| ---------------------------------------------------------- | ----------------------------------------------------------------------- |
| Immersive Engineering 열전 열원                            | 아이템이 맵의 키이므로, 이름을 붙일 입력과 결과물 쌍이 없습니다         |
| Immersive Engineering 전선과 작업대 레시피                 | 바닐라 제작 레지스트리에 있으므로 브리지가 필요 없습니다                |
| Mekanism 주변 가스                                         | 입력이 차원 ID이므로, 이름을 붙일 아이템이나 가스가 없습니다            |
| Mekanism 에너자이즈드 제련기                               | 이 기계에는 add 메서드가 없습니다                                       |
| IndustrialCraft 2 재활용기 레시피                          | 기계가 레시피를 가지지 않고, 브리지가 있는 두 목록만 있습니다           |
| IndustrialCraft 2 유체 용기 비우기와 채우기                | IndustrialCraft 2에는 이들을 위한 저장소가 없고, 기계가 직접 처리합니다 |
| IndustrialCraft 2 화로                                     | 바닐라 화로 레시피를 읽으므로 브리지가 필요 없습니다                    |
| IndustrialCraft 2 고급 제작                                | 바닐라 제작 레지스트리의 작업대 레시피입니다                            |
| IndustrialCraft 2 Classic 화로                             | 바닐라 화로 레시피를 읽으므로 브리지가 필요 없습니다                    |
| IndustrialCraft 2 Classic 고급 제작                        | 바닐라 제작 레지스트리의 작업대 레시피입니다                            |
| IndustrialCraft 2 Classic 광석 및 텔레포터 레지스트리      | 스캐너 값 표와 타일 클래스 목록이며, 기계 레시피가 아닙니다             |
| Extra Utilities 2 화로, 생존, 오버클럭 발전기              | 바닐라 연소 시간을 쓰며, 이는 Forge 연료 핸들러로 바뀝니다              |
| Extra Utilities 2 포션, 마법, 요리 발전기                  | 각각 스택으로부터 출력을 계산하므로 바꿀 목록이 없습니다                |
| Ice and Fire 번개 대장간                                   | Ice and Fire 1.12.2는 이를 위한 레시피 목록을 두지 않습니다             |
| Arcane World 사용자 정의 의식                              | 의식은 데이터가 아니라 코드입니다                                       |
| Industrial Foregoing 짚                                    | 각 짚 핸들러는 코드입니다                                               |
| Industrial Foregoing 바이오리액터와 단백질 리액터 NBT 검사 | 이를 위한 JSON 형식이 없습니다                                          |
| Roots 변형자 비용                                          | 비용은 평평한 JSON 형식이 없는 CostType 객체입니다                      |

### 브리지 로그 줄

*레시피 브리지*

각 줄은 자기가 말하는 파일이나 브리지를 적습니다. 대부분은 RDPL이 그 줄이 가리키는 항목, 호출 또는 브리지를 무시했다는 뜻이며, 정보 줄은 참고용입니다.

| 로그 줄                                                                                                                                 | 뜻                                                                                                                                                                                |
| --------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Recipe bridge <id> needs an id like ie:crusher, ignoring it`                                                                           | 브리지 파일에 `id`가 없습니다                                                                                                                                                     |
| `<file> needs class, add and list, ignoring it`                                                                                         | 브리지 파일에 필수 키 셋 중 하나가 없습니다                                                                                                                                       |
| `<file> sets machine without an adapter, ignoring it`                                                                                   | `adapter` 없이 `machine` 키가 주어졌습니다                                                                                                                                        |
| `<file> sets adapter with class, add, list, refresh or inherit, ignoring it`                                                            | `adapter` 브리지가 `class`, `add`, `list`, `refresh` 또는 `inherit`도 적었습니다                                                                                                  |
| `<file> names the adapter <name>, which this RDPL does not have or whose mod is not loaded, ignoring it`                                | 어댑터 이름이 알 수 없거나 그 모드가 로드되지 않았습니다                                                                                                                          |
| `<file> names an adapter and needs machine, ignoring it`                                                                                | `adapter` 브리지에 `machine`이 없습니다                                                                                                                                           |
| `The enderio_xml adapter has no machine <machine>, it knows <list>`                                                                     | `machine`이 `alloying`, `sagmilling`, `enchanting`, `slicing` 중 하나가 아닙니다                                                                                                  |
| `Recipe bridge machine <machine> (enderio_xml): could not <what>: <cause>`                                                              | Ender IO가 목록, 제거 또는 추가한 레시피를 거부했습니다. 그 항목은 건너뜁니다                                                                                                     |
| `Machine recipes <file>: <reason>, skipping it`                                                                                         | `enderio_xml` 항목의 개수가 틀리거나, 아이템이나 마법 부여를 알 수 없거나, 광석 이름이 비었거나, 확률이 잘못되었습니다                                                            |
| `Recipe bridge <id>: the class <class> was not found, ignoring it`                                                                      | `class`가 로드된 모드에 없습니다                                                                                                                                                  |
| `Recipe bridge <id>: the class <class> cannot be used on this side, it needs <mod>`                                                     | 그 클래스는 이 쪽에 없는 모드가 필요합니다                                                                                                                                        |
| `<file> needs list.field, ignoring it`                                                                                                  | `list`에 `field`가 없습니다                                                                                                                                                       |
| `<file>: <part> needs exactly one of method and new, ignoring it`                                                                       | 호출이 `method`와 `new`를 둘 다 적었거나 둘 다 없습니다                                                                                                                           |
| `<file>: then needs a method, ignoring the bridge's <part>`                                                                             | `then` 항목에 `method`가 없거나 `new`를 적었습니다                                                                                                                                |
| `<file>: argument <n> '<text>' is not name:kind, ignoring the bridge's <part>`                                                          | `args` 항목이 `name:kind`가 아닙니다                                                                                                                                              |
| `<file>: <arg> is <value>, which is not <kind>, skipping it`                                                                            | 기계 항목의 값이 그 인수 종류에 맞지 않습니다                                                                                                                                     |
| `Recipe bridge <id>: adding entry <n> of <file> failed: <message>`                                                                      | 그 항목을 추가하는 중 add 호출이 예외를 던졌습니다                                                                                                                                |
| `Recipe bridge <id>: refresh failed: <message>`                                                                                         | `refresh` 호출이 예외를 던졌습니다                                                                                                                                                |
| `Recipe bridge <id>: list path <field> stops at <get> (no such method), ignoring it`                                                    | 필드에 `get` 메서드가 없습니다                                                                                                                                                    |
| `Recipe bridge <id>: list.field resolves to <class>, which is not a List, Map, Multimap or array, ignoring it`                          | 필드가 RDPL이 읽을 수 있는 목록 종류가 아닙니다                                                                                                                                   |
| `Recipe bridge <id>: a map store with new needs list.key, ignoring it`                                                                  | `new`로 추가하는 맵 저장소에 `list.key`가 없습니다                                                                                                                                |
| `Recipe bridge <id>: an array store cannot grow, ignoring the add`                                                                      | 배열 저장소가 가득 차서 추가를 건너뜁니다                                                                                                                                         |
| `Recipe bridge <id>: an array store cannot shrink, ignoring the removal`                                                                | 배열 저장소를 줄이게 되는 제거는 건너뜁니다                                                                                                                                       |
| `Recipe bridge <id>: cannot read <class> at <path>, so it is never matched`                                                             | 항목의 경로를 읽을 수 없어서 그 항목은 절대 맞지 않습니다                                                                                                                         |
| `<file> has a remove object with no usable input or output text, ignoring it`                                                           | `remove` 객체에 맞출 수 있는 입력이나 결과물 텍스트가 없습니다                                                                                                                    |
| `Machine recipes <file> needs a bridge id like ie:crusher, ignoring it`                                                                 | `machine_recipes` 파일에 `bridge`가 없습니다                                                                                                                                      |
| `Machine recipes <file> skipped, bridge <id> needs <mod>`                                                                               | 정보: 브리지의 `requires` 모드가 없습니다                                                                                                                                         |
| `Machine recipes <file> name the bridge <id>, which no pack or loaded mod provides, ignoring it`                                        | 그 브리지를 제공하는 팩이나 로드된 모드가 없습니다                                                                                                                                |
| `Machine recipes <file>: a remove entry names no input, output or shape, skipping it`                                                   | `remove` 항목이 `input`도 `output`도 `shape`도 적지 않았습니다                                                                                                                    |
| `Recipe bridge <id> in <file> is already defined by <file>, ignoring it`                                                                | 두 팩이 같은 브리지 ID를 정의했습니다                                                                                                                                             |
| `Parsing error in shipped recipe bridge <id>, ignoring it: <message>`                                                                   | RDPL에 들어 있는 브리지 파일을 파싱하지 못했습니다                                                                                                                                |
| `Could not read the recipe bridges shipped with RDPL: <message>`                                                                        | RDPL에 들어 있는 레시피 브리지를 읽지 못했습니다                                                                                                                                  |
| `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`                                      | 정보: 교체가 그 브리지의 광석 이름 항목을 그대로 두었습니다                                                                                                                       |
| `Recipe bridge <id>: list.by key needs list.field to resolve to a Map, but it resolves to <class>, ignoring it`                         | `list.by`는 맵이 아닌 필드에 설정되어 있습니다                                                                                                                                    |
| `Recipe bridge <id>: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to <class>, ignoring it` | `list.kind`는 Forge 레지스트리가 아닌 필드에 설정되어 있습니다                                                                                                                    |
| `Recipe bridge <id>: the Forge registry has no names, ids and owners tables this RDPL can edit, ignoring it`                            | 레지스트리의 내부 테이블을 찾지 못해 편집할 수 없습니다                                                                                                                           |
| `Recipe bridge <id>: registering <entry> in the Forge registry failed: <message>`                                                       | 추가한 객체를 레지스트리가 거부했습니다                                                                                                                                           |
| `Recipe bridge <id>: putting <name> back into the Forge registry failed: <message>`                                                     | 다시 불러올 때 제거된 레지스트리 항목을 되돌리지 못했습니다                                                                                                                       |
| `Recipe bridge <id>: list.sort needs a List store, ignoring it`                                                                         | `list.sort`는 목록이 아닌 저장소에 설정되어 있습니다                                                                                                                              |
| `Recipe bridge <id>: list.sort path <path> does not give a number on <class>, ignoring the sort`                                        | 정렬 경로가 숫자가 아닌 값에서 끝나 순서를 그대로 둡니다                                                                                                                          |
| `Recipe bridge list.entries class <class> was not found, reading every entry`                                                           | `entries` 클래스가 불러와지지 않아 브리지가 저장소의 모든 항목을 읽습니다                                                                                                         |
| `<file> sets list.by with list.kind, ignoring it`                                                                                       | `list`가 `by`와 `kind`를 모두 설정했습니다                                                                                                                                        |
| `<file> sets refresh_with without refresh, ignoring it`                                                                                 | 브리지에 없는 refresh 호출에 값을 주었습니다                                                                                                                                      |
| `Machine recipes <file>: remove all does not work on the adapter bridge <id>, ignoring it`                                              | `{ "all": true }`를 `adapter`가 있는 브리지에 썼습니다                                                                                                                            |
| `The <adapter> adapter has no machine <machine>, it knows [<list>]`                                                                     | `appliedenergistics2_native`, `chisel_native`, `draconicevolution_native`, `industrialforegoing_native`, `ic2classic_native`, `extrautils2_native`에서 `machine`을 알 수 없습니다 |
| `Recipe bridge machine <machine> (<adapter>): could not <what>: <cause>`                                                                | `enderio_xml`과 같은 줄입니다. 모드가 거부했거나 호출이 실패하면 모든 어댑터가 씁니다                                                                                             |
| `<where>: <why>, skipping it`                                                                                                           | Applied Energistics 2, Chisel, Draconic Evolution, Industrial Foregoing 어댑터 항목이 거부되었습니다. 이미 있는 그룹이나 잘못된 높이 등이 그 예입니다                             |
| `Tinkers material in <file> needs a lowercase id with no spaces, got '<id>', skipping it`                                               | `tinker_materials` 항목의 `id`가 잘못되었습니다                                                                                                                                   |
| `Tinkers material <id> in <file> already exists, skipping it`                                                                           | Tinkers에 이미 그 ID의 재료가 있습니다                                                                                                                                            |
| `Tinkers material <id> in <file> names the fluid <fluid>, which is not registered, skipping the material`                               | 재료의 `fluid`가 등록된 유체가 아닙니다                                                                                                                                           |
| `Tinkers refused material <id> from <file>, see the Tinkers log`                                                                        | Tinkers가 그 재료를 받지 않았습니다                                                                                                                                               |
| `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`                                                   | `traits`의 이름이 Tinkers 특성이 아닙니다. 나머지 특성은 그대로 적용됩니다                                                                                                        |
| `Mekanism infusion type in <file> needs a name and a texture, skipping it`                                                              | `infusion_types` 항목에 `name` 또는 `texture`가 없습니다                                                                                                                          |
| `Mekanism infusion type <name> in <file> already exists, skipping it`                                                                   | Mekanism에 그 이름의 타입이 이미 있습니다                                                                                                                                         |
| `Mekanism infusion type <name> in <file>: could not register it: <cause>`                                                               | Mekanism이 그 타입을 거부했습니다                                                                                                                                                 |
| `Mekanism infusion type <name> in <file> has an item without a known item or an amount of 1 or more, skipping it`                       | `items` 항목에 알 수 없는 아이템이 있거나 `amount`가 잘못되었습니다. 타입 자체는 그대로 등록됩니다                                                                                |
| `Mekanism infusion types: Mekanism has no class <class>, so no infusion type is registered`                                             | 이 쪽 Mekanism에 주입 API 클래스가 없어서 주입 타입이 등록되지 않습니다                                                                                                           |

## 폴더 목록

*참조*

모든 폴더의 전체 경로와 그것을 설명하는 섹션으로의 링크는 [파일 위치](01-getting-started.md#파일-위치)에 있습니다.

## 명령어

*참조*

### 직접 만드는 명령어

*명령어*

`/rdpl`은 자신의 컴퓨터에서 실행되며, 건드리는 것이 모두 자신의 것이므로 권한이 필요하지 않습니다. 리로드는 자신이 가진 폴더를 다시 스캔하고, 블록과 아이템의 자신의 사본에 [속성 재정의](03-blocks-and-items-2.md#속성-재정의)를 다시 적용하며, 자신의 리소스를 새로 고칩니다. 서버에는 닿지 않으므로 서버의 사본은 대신 `/rdplserver reload`로 리로드합니다. 싱글플레이에서는 둘이 한 컴퓨터이므로 `/rdpl reload`는 바닐라 자체 리로드와 같이 통합 서버의 전리품 테이블, 발전 과제, 함수도 함께 리로드합니다. 서버에 이 모드가 있든 없든 어떤 서버에서나 작동합니다.

| 명령어                                                                                        | 레벨        | 설명                                                                                                                                                                                            |
| --------------------------------------------------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                  | 없음        | 로드된 모든 팩, 그 우선순위, 포함하는 내용. 팩을 클릭하면 그 안의 파일을 찾아볼 수 있습니다                                                                                                     |
| `/rdpl which <namespace:path>`                                                                | 없음        | 주어진 파일을 제공하는 팩과, 그 팩이 가리는 팩                                                                                                                                                  |
| `/rdpl reload`                                                                                | 없음        | 폴더를 다시 스캔하고, 직접 지정한 속성 값을 다시 적용하며, 자신의 리소스를 새로 고칩니다. 서버에는 닿지 않으므로 서버 쪽 사본은 `/rdplserver reload`로 리로드하고, 레시피는 재시작이 필요합니다 |
| `/rdpl reload <group>`                                                                        | 없음        | 한 종류만 리로드합니다. `textures`, `models`, `languages`, `sounds`, `shaders` 중 하나입니다                                                                                                    |
| `/rdpl unused`                                                                                | 없음        | 팩 안에 있지만 아직 아무것도 요청하지 않은 파일로, 대개 경로의 오타입니다                                                                                                                       |
| `/rdpl config unused`                                                                         | 없음        | 설치된 어떤 팩도 더 이상 정의하지 않는 `rdploader/config`의 옵션 파일                                                                                                                           |
| `/rdpl config prune`                                                                          | 없음        | 그 파일들을 삭제합니다                                                                                                                                                                          |
| `/rdpl pixelmap <namespace:path>`                                                             | 없음        | [픽셀 맵](03-blocks-and-items-1.md#픽셀-맵으로-작성한-텍스처)이 문자 하나하나 어떻게 나왔는지                                                                                                   |
| `/rdpl biome list`                                                                            | 없음        | 생성될 수 있는 모든 생물 군계와 그 id                                                                                                                                                           |
| `/rdpl biome list all`                                                                        | 없음        | 위와 같되, 아무것도 생성할 수 없는 생물 군계도 포함합니다                                                                                                                                       |
| `/rdpl biome here`                                                                            | 없음        | 현재 서 있는 생물 군계                                                                                                                                                                          |
| `/rdpl dumpregistry`                                                                          | 서버의 레벨 | 연결됨. 모든 블록과 아이템 ID를 메타 값과 기본 NBT와 함께 서버 폴더의 `rdpl-registry.txt`에 기록합니다                                                                                          |
| `/rdpl biome find <name>`                                                                     | 서버의 레벨 | 연결됨. 시드를 아는 유일한 쪽인 `/rdplserver biome find`로 전달됩니다                                                                                                                           |
| `/rdpl team`                                                                                  | 없음        | 팩이 내세운 편들과 각각의 색, 자신이 속한 편, 각 편의 리더                                                                                                                                      |
| `/rdpl team join [name]`                                                                      | 없음        | 편에 참가합니다. 팩이 열어 둔 편만 제시되며, 몹으로 이루어진 편에는 걸어 들어갈 수 없습니다. 이름을 생략하면 `balance`로 플레이어를 받는 편 중 플레이어가 가장 적은 편에 배정됩니다             |
| `/rdpl team leave`                                                                            | 없음        | 속한 편에서 나갑니다                                                                                                                                                                            |
| `/rdpl team vote <player>`                                                                    | 없음        | 팩이 투표로 리더를 정하는 경우 자신이 속한 편의 리더에게 투표합니다. 동률이면 리더가 없게 됩니다                                                                                                |
| `/rdpl team claim`                                                                            | 없음        | 팩이 리더 자리를 요청할 수 있게 허용하고 편에 리더가 없는 경우 자신이 속한 편의 리더를 맡습니다                                                                                                 |
| `/rdpl round start`                                                                           | 없음        | 팩이 라운드를 로비에 붙잡아 두는 경우(`opens.by`) 라운드를 시작합니다. 편의 리더나 관리자용입니다                                                                                               |
| `/rdpl round reset`                                                                           | 없음        | 진행 중인 라운드를 초기화하거나, 팩의 `reset`이 허용하는 대로 초기화 투표를 소집합니다. 편의 리더, 팩이 투표 소집을 허용한 편의 플레이어, 관리자용입니다                                        |
| `/rdpl round vote yes`, `no`                                                                  | 없음        | 라운드를 초기화하는 진행 중인 투표에 참여합니다. 편에 속한 플레이어용입니다                                                                                                                     |
| `/rdpl team members [side]`                                                                   | 없음        | 연결됨. 각 진영의 플레이어, 또는 지정한 진영의 플레이어입니다                                                                                                                                   |
| `/rdpl team join <side> <player>`                                                             | 서버 설정   | 연결됨. 플레이어를 즉시 진영에 넣고 `team_join`을 발동합니다. 운영자용입니다                                                                                                                    |
| `/rdpl round end`                                                                             | 서버 설정   | 연결됨. 진행 중인 라운드를 보통의 종료 절차로 끝내고 `round_end`를 발동합니다. 운영자용입니다                                                                                                   |
| `/rdpl round scores`                                                                          | 없음        | 연결됨. 이번 라운드의 각 진영 점수입니다                                                                                                                                                        |
| `/rdpl intro [player] [now]`                                                                  | 없음        | 연결됨. 다음 접속 때 인트로를 다시 재생하며, `now`를 붙이면 즉시 재생합니다. 다른 플레이어를 지정하려면 운영자 권한이 필요합니다                                                                |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | 서버의 레벨 | 연결됨. 한 글자도 바꾸지 않고 `/rdplserver`로 전달되며 그쪽이 판단하므로, 아래 표를 참고하세요                                                                                                  |

**어떤 서버 하위 명령어가 연결되어 있고 나머지는 왜 그렇지 않은지.** 서버 하위 명령어는 클라이언트에 그 이름의 고유한 의미가 없을 때에 한해 그대로 전달됩니다. `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team`, `game`은 서버의 것으로만 해석될 수 있으므로 `/rdpl`이 서버로 넘깁니다. 클라이언트에도 있는 여섯 개, `reload`, `list`, `which`, `unused`, `config`, `biome`은 자신의 팩과 클라이언트에 관한 고유한 의미를 유지하며, 이를 전달하면 그 의미가 사라집니다. `biome find`는 월드 시드를 아는 것이 서버뿐이므로 공유되는 이름 중에서도 서버에 속하는 유일한 부분이며, 그래서 그 형태만 전달되고 `biome list`와 `biome here`는 자신에게 남습니다. 이로써 권한도 정해집니다. 서버 자체의 관리자 확인이 판단하므로, 클라이언트는 이를 속일 수도 없고 조작된 답을 들을 수도 없습니다.

**`/rdpl`은 서버 명령어에도 닿습니다.** `/rdpl`이 직접 처리하지 않는 모든 것, 즉 `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team`, `game`은 `/rdplserver`로 곧장 전달되고 탭 완성에도 표시되므로, 싱글플레이에서는 입력할 명령어가 하나뿐입니다. 한 글자도 바꾸지 않고 전달되며 서버가 평소처럼 권한까지 포함해 판단하므로, 더 짧은 이름을 입력한다고 해서 열리는 것은 없습니다. 둘 다 가진 하위 명령어인 `reload`, `list`, `which`, `unused`, `biome`, `config`는 `/rdpl`에 남아 클라이언트 자신의 팩을 뜻합니다. `biome find`는 공유되는 이름 안의 유일한 예외입니다. 월드 시드를 아는 것은 서버뿐이므로 그 형태만 전달되고, `biome list`와 `biome here`는 자신의 클라이언트에서 답합니다.

**일상적인 편집:** `/rdpl reload textures`는 큰 모드팩에서 F3+T보다 훨씬 빠릅니다. F3+T도 여전히 작동하며 모든 것을 리로드합니다. 파일을 *추가*하거나 *삭제*할 때는 폴더의 내용이 바뀌므로 일반 `/rdpl reload`를 사용하세요.

### 서버 명령어

*명령어*

전용 서버에서는 `/rdplserver`가 서버 자신의 폴더 사본에 대해 같은 일을 합니다. 레벨 열은 보내는 쪽이 필요로 하는 권한 레벨입니다. `3`은 관리자, `2`는 명령 블록도 허용, `0`은 모든 플레이어이며, `4`는 관리자보다 높아 아무에게도 닿지 않습니다. 관리자 미만에게 열려 있는 것은 `intro`, `team`, `card`, `data`, 그리고 세 가지 `goto` 형태뿐이며, 그중 팩이 옮길 수 있는 것은 `goto`입니다.

#### 팩과 파일

*서버 명령어*

| 명령어                                                                        | 레벨 | 설명                                                                                                                                                                                                                                                                                        |
| ----------------------------------------------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                                                          | 3    | 서버의 폴더를 다시 스캔하고, 아래 표의 폴더를 리로드합니다                                                                                                                                                                                                                                  |
| `/rdplserver list`                                                            | 3    | 서버가 로드한 모든 팩, 그 우선순위, 포함하는 내용                                                                                                                                                                                                                                           |
| `/rdplserver which <namespace:path>`                                          | 3    | 주어진 파일을 제공하는 팩과, 그 팩이 가리는 팩                                                                                                                                                                                                                                              |
| `/rdplserver unused`                                                          | 3    | 서버의 팩 안에 있지만 아직 아무것도 요청하지 않은 파일                                                                                                                                                                                                                                      |
| `/rdplserver config unused`                                                   | 3    | 설치된 어떤 팩도 더 이상 정의하지 않는 `rdploader/config`의 옵션 파일                                                                                                                                                                                                                       |
| `/rdplserver config prune`                                                    | 3    | 그 파일들을 삭제합니다                                                                                                                                                                                                                                                                      |
| `/rdplserver dumpregistry`                                                    | 3    | 모든 블록과 아이템 ID를 메타 값, 변형, 기본 NBT와 함께 서버 폴더의 `rdpl-registry.txt`에 기록하고 경로와 개수를 알려 줍니다                                                                                                                                                                 |
| `/rdplserver weight [player]`                                                 | 3    | 플레이어가 들고 있는 무게, 한도, 단계, 이동 속도를 표시하거나, 아이템 무게가 꺼져 있다고 알립니다                                                                                                                                                                                           |
| `/rdplserver weight held`                                                     | 3    | 주 손의 아이템 무게를 보여 줍니다: 개당 무게, 스택 전체 무게, 그리고 내용물을 세는 용기라면 용기 자체만의 무게                                                                                                                                                                              |
| `/rdplserver locks [player]`                                                  | 3    | 플레이어에게 열린 [아이템 잠금](04-crafting-loot-and-trade.md#아이템-잠금) 그룹과, [레시피 잠금](04-crafting-loot-and-trade.md#레시피-잠금)이 그 플레이어에게서 막는 레시피 수(이름순 처음 열 개)를 보여 줍니다. 잠금이 정의되어 있지 않으면 그렇다고 알립니다                              |
| `/rdplserver ender <player> list`                                             | 3    | 접속 여부와 관계없이 플레이어의 [엔더 보관함](03-blocks-and-items-1.md#컨테이너) 슬롯을 나열합니다                                                                                                                                                                                          |
| `/rdplserver ender <player> give`                                             | 3    | 주 손의 아이템 스택을 플레이어의 엔더 보관함으로 옮기며, 같은 아이템 스택에 먼저 합치고, 자리가 없으면 그렇다고 알립니다                                                                                                                                                                    |
| `/rdplserver ender <player> take <slot>`                                      | 3    | 그 슬롯(1부터 셉니다)의 스택을 인벤토리로 옮기며, 들어가지 않는 것은 슬롯에 남습니다                                                                                                                                                                                                        |
| `/rdplserver ender <player> clear [slot]`                                     | 3    | 그 슬롯을 비우며, 슬롯을 주지 않으면 보관함 전체를 비웁니다                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata list world`                                           | 3    | 세계의 [스크립트 데이터](09-control-1.md#스크립팅) 키 목록을 보여 줍니다. 비어 있으면 그렇다고 알립니다                                                                                                                                                                                     |
| `/rdplserver scriptdata list player <player>`                                 | 3    | 접속 중인 그 플레이어의 스크립트 데이터 키 목록을 보여 줍니다                                                                                                                                                                                                                               |
| `/rdplserver scriptdata list team <team>`                                     | 3    | 그 팀의 스크립트 데이터 키 목록을 보여 줍니다. 팀은 팩이 정의한 팀이어야 합니다                                                                                                                                                                                                             |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3    | 키 하나의 값을 보여 줍니다. 텍스트, 숫자, 또는 true나 false입니다. 키가 설정되어 있지 않으면 거부됩니다                                                                                                                                                                                     |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3    | 키 하나를 지웁니다. 키가 설정되어 있지 않으면 거부됩니다                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3    | 그 범위의 모든 키를 지웁니다                                                                                                                                                                                                                                                                |
| `/rdplserver diet <player> [get]`                                             | 3    | 플레이어의 식단 기억에 있는 서로 다른 음식 수와, 지금까지 먹은 음식의 수를 출력합니다. 어떤 팩도 [식단](04-crafting-loot-and-trade.md#음식-다양성)을 정의하지 않으면 거부합니다                                                                                                             |
| `/rdplserver diet <player> reset`                                             | 3    | 플레이어가 먹은 음식을 시작 상태로 지운 뒤 새 수를 출력합니다                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> [get]`                                           | 3    | 플레이어의 현재 하트와 최대 체력을 출력합니다                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> reset`                                           | 3    | 라운드 초기화와 같은 방식으로 플레이어의 하트 카운터를 시작 하트로 되돌립니다. 손실 카운터는 남고 나머지는 지워집니다. 그다음 새 하트를 출력합니다                                                                                                                                          |
| `/rdplserver exposure <player> [get]`                                         | 3    | 각 [노출](05-creatures-and-hazards-2.md#노출)을 플레이어의 현재 레벨과 최고 레벨과 함께 출력합니다. 어떤 팩도 노출을 정의하지 않으면 거부합니다                                                                                                                                             |
| `/rdplserver exposure <player> reset`                                         | 3    | 플레이어의 모든 노출 레벨과 피해 타이머를 지웁니다. 아직 노출 원인 위에 서 있는 플레이어는 다음 스캔에서 레벨을 다시 얻습니다                                                                                                                                                               |
| `/rdplserver schedule list`                                                   | 3    | 각 [스케줄](05-creatures-and-hazards-1.md#예약-실행)을 id, 실행할 함수, 다음 실행 시점과 함께 나열합니다. 시점은 몇 틱 뒤인지로 나오며, `at` 스케줄이면 그 뒤로 매일, 한 번만 실행되고 이미 끝난 스케줄이면 다시는 실행되지 않음으로 나옵니다. id는 파일의 `id`이며, 없으면 파일 이름입니다 |
| `/rdplserver schedule run <id>`                                               | 3    | 그 스케줄의 함수를 조건과 상관없이 서버로서 지금 실행하며, 타이머는 그대로 둡니다                                                                                                                                                                                                           |

`/rdplserver reload`는 먼저 폴더를 다시 스캔한 뒤 이 표의 폴더를 리로드하며, [팩 명령어](#팩-명령어)를 추가하고, 제거하고, 레벨을 다시 맞춥니다. 그 밖의 것은 서버가 시작할 때 한 번 읽으므로 바꾸려면 재시작이 필요합니다. 레시피 폴더는 이 두 번째 그룹에 속합니다. `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`는 게임이 시작할 때 레시피를 만들면서 적용되며, 리로드는 이를 다시 실행하지 않습니다. `recipe_locks`만 리로드되는 레시피 폴더입니다.

| 폴더                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `/rdplserver reload`로 리로드 여부                                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 예, 게임이 자체 사본을 다시 불러옵니다                                                                                                                                                        |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | 예, 다시 스캔할 때 읽습니다                                                                                                                                                                   |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `recipe_bridges`, `machine_recipes`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 예, 리로드할 때 각각 다시 불러옵니다                                                                                                                                                          |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 예, 다시 스캔한 뒤 각각 다시 읽습니다                                                                                                                                                         |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | 아니요, 이것들은 시작할 때 읽으므로 재시작이 필요합니다                                                                                                                                       |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 예, 생성기를 다시 실행합니다. 생성기가 쓰는 `items`, `blocks`, `recipes`, `furnace` 또는 `oredict` 파일이 바뀌면 재시작이 필요합니다. [생성기](04-crafting-loot-and-trade.md#생성기)를 보세요 |

#### 월드와 생성

*서버 명령어*

| 명령어                                    | 레벨 | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3    | 차단된 광석 생성의 누적 합계로, 모드와 유형별입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver generators`                  | 3    | 차단된 월드 생성기의 누적 합계로, 모드와 유형별입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver biome`                       | 3    | 서버에서 생성될 수 있는 모든 생물 군계                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome list [all]`            | 3    | 위와 같되 각 생물 군계의 id를 함께 보여 주며, `all`은 아무것도 생성할 수 없는 생물 군계도 포함합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome here`                  | 3    | 현재 서 있는 생물 군계를 보여 주고, 이어서 동굴 지역(또는 `none`)과 그 자리의 구조물을 보여 줍니다. 콘솔은 어디에도 서 있지 않으므로 콘솔에서는 대신 플레이어를 요구합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver biome here <player>`         | 3    | 해당 플레이어 위치의 생물 군계, 동굴 지역, 구조물을 보여 줍니다. 콘솔과 스크립트가 원하는 형태입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome find <name>`           | 3    | 청크를 생성해 보지 않고 찾는, 생물 군계가 생성되는 가장 가까운 곳                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver dimensions`                  | 3    | 팩이 추가한 것을 포함한 모든 차원을 나열하며, 각 차원마다 둘째 줄에 특성(중력, 낙하 피해, 화살 중력, 하루 길이, 비, 눈), 환경과 사용 중인 환경, 계절과 날, 그리고 그 파일이 기존 차원을 덮어쓰는지 아니면 팩 고유의 차원인지를 보여 줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver vein <entry> [radius]`       | 3    | `vein` 형태의 월드젠 항목이 실행한 위치에서 그 청크 수(1~64, 기본값 8) 이내 어디에 광맥을 심는지를, 그 청크가 이미 존재하는지와 상관없이 가까운 순서로 보여 줍니다. `/rdpl vein`이 이쪽으로 전달됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3    | 기점이나 묘목 자리의 자라는 나무, 또는 그 나무가 놓은 블록 어디에서든 나무를 보여 줍니다. `grow`가 없으면 규칙이나 묘목, 고른 모양과 그 회전 및 뒤집기, 전체 중 지금까지 밟은 단계, 최종 모양의 높이와 너비, 페이즈, 방식(확률 또는 시간), 다음 단계까지의 진행도, 나이, 마지막으로 자라지 못한 이유, 소유한 블록 수와 잃은 블록 수, 줄기에서 떨어진 원목 수(온전하면 0)를 출력합니다. 쓰러진 나무는 아직 떨어뜨려야 할 나뭇잎 수를 알려 줍니다. 그곳에 나무가 없으면 `no tree at x y z`라고 합니다. `grow n`(기본 1, 최대 64)은 묘목 단계를 먼저 포함해 n단계를 한꺼번에 자라게 하며, 확률, 빛, 조건 검사는 하지 않습니다. 다만 자리 검사는 합니다. `trees`가 있고 아직 나무가 없는 묘목에서는 첫 `grow`가 나무를 시작합니다 |

#### 게이트 명령어

*서버 명령어*

| 명령어                                    | 레벨 | 설명                           |
| ----------------------------------------- | ---- | ------------------------------ |
| `/rdplserver gate list`                   | 3    | 모든 게이트와 열려 있는지 여부 |
| `/rdplserver gate check <player>`         | 3    | 플레이어가 통과한 게이트       |
| `/rdplserver gate grant <player> <gate>`  | 3    | 플레이어에게 게이트를 엽니다   |
| `/rdplserver gate revoke <player> <gate>` | 3    | 다시 닫습니다                  |

#### 동기화 데이터 명령어

*서버 명령어*

`<target>`은 `world` 또는 플레이어입니다. 플레이어는 이름이나 한 명을 고르는 선택자로 지정합니다. `<team>`은 스코어보드 팀 이름입니다. `<name>`은 값의 이름입니다. 각 명령어는 채팅으로 답하며, 규칙이 거부한 값을 설정하면 채팅과 로그에 그 사실을 남깁니다.

| 명령어                                                   | 수준 | 설명                                                                                                                                                                                   |
| -------------------------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2    | 선언된 유형으로 값을 설정합니다. 텍스트에는 공백을 넣을 수 있습니다                                                                                                                    |
| `/rdplserver data set <target> <name> <type> <value>`    | 2    | 유형(`text`, `number`, `bool`)을 함께 적어 값을 설정합니다. 파일이 없는 이름에는 유형이 필요하고, 파일이 있는 이름은 그 파일의 유형을 씁니다. `bool`은 `true`, `false`, `1`, `0`입니다 |
| `/rdplserver data add <target> <name> <amount>`          | 2    | 숫자 값에 수를 더합니다. 기본값이나 0에서 시작합니다. 숫자가 아닌 값은 거부됩니다                                                                                                      |
| `/rdplserver data remove <target> <name>`                | 2    | 값을 지우므로 기본값이나 아무것도 다시 나타납니다                                                                                                                                      |
| `/rdplserver data get <target> <name>`                   | 2    | 읽었을 때 나오는 값을 알려 줍니다. 플레이어는 자신의 값, 그다음 팀 값, 그다음 월드 값, 그다음 기본값이고, 월드는 월드 값, 그다음 기본값입니다                                          |
| `/rdplserver data list [target]`                         | 2    | 대상에 설정된 값을 나열하며, 대상을 빼면 월드입니다. 기본값은 나열하지 않습니다                                                                                                        |
| `/rdplserver data team <team> set <name> <value>`        | 2    | 팀에 선언된 값을, 선언할 때의 유형으로 설정합니다. 존재하지 않는 팀이면 거부합니다                                                                                                     |
| `/rdplserver data team <team> set <name> <type> <value>` | 2    | 플레이어의 경우와 같이 유형을 밝혀 팀 값을 설정합니다                                                                                                                                  |
| `/rdplserver data team <team> add <name> <amount>`       | 2    | 팀의 숫자 값에 수를 더합니다. 기본값 또는 0에서 시작합니다                                                                                                                             |
| `/rdplserver data team <team> remove <name>`             | 2    | 팀 값을 지워, 구성원에게 월드 값, 기본값, 또는 아무것도 다시 보이게 합니다. 더 이상 존재하지 않는 팀에도 작동합니다                                                                    |
| `/rdplserver data team <team> get <name>`                | 2    | 팀 자체 값을 알려 주고, 없으면 기본값을 알려 줍니다                                                                                                                                    |
| `/rdplserver data team <team> list`                      | 2    | 팀에 설정된 값을 나열합니다. 기본값은 나열하지 않습니다                                                                                                                                |

#### 포트웨이 명령어

*서버 명령어*

| 명령어                                                           | 레벨 | 설명                                                                                                                                                                                                                 |
| ---------------------------------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                              | 2    | 플레이어의 목록에 있는 지점                                                                                                                                                                                          |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2    | 그 위치의 포트웨이를 `scope`가 가리키는 목록에 추가합니다. 전역 포트웨이는 전역 목록에, `team` 포트웨이는 플레이어 팀의 목록에, 그 밖의 것은 플레이어 자신의 목록에 넣습니다. 차원을 생략하면 실행한 쪽의 차원입니다 |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]`    | 2    | 플레이어의 목록에서 지점 하나를 지웁니다                                                                                                                                                                             |
| `/rdplserver portway forget <player> all`                        | 2    | 플레이어의 목록을 비웁니다                                                                                                                                                                                           |
| `/rdplserver portway forget <player> network <name>`             | 2    | 한 네트워크의 지점을 지웁니다                                                                                                                                                                                        |
| `/rdplserver portway global list`                                | 2    | 모든 플레이어가 아는 정거장, 즉 `global`이 설정된 포트웨이입니다                                                                                                                                                     |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2    | 공유 전역 목록에서 정거장 하나를 지웁니다. 위치 대신 `all`과 `network <name>`을 쓸 수 있습니다                                                                                                                       |
| `/rdplserver portway team <name> list`                           | 2    | 팀이 공유하는 정류장입니다                                                                                                                                                                                           |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2    | 팀 목록에서 정류장 하나를 지웁니다. 위치 대신 `all`과 `network <name>`을 쓸 수 있습니다                                                                                                                              |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`      | 2    | 플레이어를 그 위치의 포트웨이로 보냅니다. 데려가기, 소리, 파티클, 도착 카드는 적용되고 게이트, 비용, 대기 시간은 무시됩니다                                                                                          |
| `/rdplserver portway cooldown <player> <seconds>`                | 2    | 플레이어가 다음 이동까지 기다려야 하는 시간을 정합니다. `0`이면 지웁니다                                                                                                                                             |

#### 사전 생성 명령어

*서버 명령어*

| 명령어                                | 레벨 | 설명                                                                                                                         |
| ------------------------------------- | ---- | ---------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3    | 실행한 위치에서 지정한 청크 수 이내의 모든 청크를 생성합니다. [사전 생성](07-generating-the-world.md#사전-생성)을 참고하세요 |
| `/rdplserver pregen <radius> relight` | 3    | 이미 존재하는 땅에 조명 처리만 실행합니다                                                                                    |
| `/rdplserver pregen status`           | 3    | 실행의 진행 상황입니다                                                                                                       |
| `/rdplserver pregen stop`             | 3    | 실행을 종료합니다                                                                                                            |

#### 플레이어, 팀, 라운드

*서버 명령어*

| 명령어                                                                                   | 레벨 | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0    | 다음 접속 때 월드 인트로가 다시 재생되게 하며, `now`를 붙이면 스크립트 호출 `rdpl.playIntro()`와 같이 즉시 재생합니다. 플레이어를 생략하면 실행한 본인이며, 누구나 실행할 수 있습니다. 다른 플레이어를 지정하려면 레벨 3이 필요합니다. `now`는 바닐라 클라이언트의 플레이어, 이미 인트로를 읽는 중인 플레이어, 또는 인트로 페이지가 없는 플레이어에게는 아무 일도 하지 않습니다                                                                                                                   |
| `/rdplserver sneak [on\|off]`                                                            | 0    | 자신에 대해 웅크리기 성장을 끄거나 켭니다. 환경에 `growth.sneak.toggle`이 있는 곳에서만 되며(단어 없이 실행하면 상태는 바뀌지 않습니다), 그 밖의 곳에서는 효과가 꺼져 있다고만 알려 줍니다. 누구나 실행할 수 있습니다                                                                                                                                                                                                                                                                             |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0    | 위의 `/rdpl team` 형식과 같으며, 해당 명령이 이쪽으로 전달됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver round start`                                                                | 0    | `/rdpl round start`와 같으며, 해당 명령이 이쪽으로 전달됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0    | 위의 `/rdpl round` 형식과 같으며, 해당 명령이 이쪽으로 전달됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver card <rule> [players]`                                                      | 2    | 지정한 플레이어 또는 본인에게 id나 파일 이름으로 [카드 규칙](08-game-modes.md#카드)을 보여 줍니다. `when`, `repeat`, `cooldown`은 건너뜁니다                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver card <rule> [players] key=value...`                                         | 2    | 위의 명령과 같으며, 지정한 각 `key=value`가 카드 제목과 줄의 `{key}`를 바꿉니다. `=`가 없는 단어는 앞선 쌍의 값에 속합니다                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver talk <number>`                                                              | 0    | 열려 있는 대화에서 번호로 선택지를 고릅니다. 바닐라 클라이언트의 클릭 가능한 선택지가 이것을 실행합니다. [대화](08-game-modes.md#대화)                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2    | 지정한 플레이어에게, 지정한 엔티티를 대화 상대로 삼아 대화를 엽니다. 대화는 ID나 파일 이름으로 지정합니다. 대화 상대는 같은 월드에서 8블록 이내에 있어야 합니다. [대화](08-game-modes.md#대화)                                                                                                                                                                                                                                                                                                    |
| `/rdplserver team members [side]`                                                        | 0    | 각 진영의 플레이어, 또는 지정한 진영의 플레이어를 진영 색으로 보여 줍니다. 아무도 없는 진영은 그렇다고 알립니다. `/rdpl team members`와 같으며, 그 명령으로 넘겨집니다                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver team join <side> <player>`                                                  | 3    | 그 플레이어를 지금 바로 해당 진영에 넣습니다. 플레이어가 직접 `team join`을 입력할 때와 같은 참가 과정을 거치므로 `team_join` 이벤트가 발생합니다. 라운드가 진행 중이어도 즉시 참가합니다. 알 수 없는 진영이거나 팩이 닫아 둔 진영이면 거부됩니다                                                                                                                                                                                                                                                 |
| `/rdplserver team set <player> [side]`                                                   | 3    | 그 플레이어를 지금 바로 해당 진영에 넣습니다. `team join <side> <player>`와 같은 과정을 거치므로, 떠나는 진영에는 `team_leave`가, 새 진영에는 `team_join`이 발생합니다. 진영을 지정하지 않으면 균형을 맞추는 데 가장 작은 진영으로 들어갑니다. 알 수 없는 진영이거나 팩이 닫아 둔 진영이면 거부됩니다                                                                                                                                                                                             |
| `/rdplserver team remove <player>`                                                       | 3    | 그 플레이어를 소속 진영에서 빼냅니다. 이때 `team_leave` 이벤트가 발생합니다. 플레이어가 어느 진영에도 없으면 그렇다고 알려 줍니다                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver round end`                                                                  | 3    | 진행 중인 라운드를 정상 종료 절차로 끝냅니다. 점수가 집계되고 결과가 표시되며 `round_end` 이벤트가 발생합니다. 진행 중인 라운드가 없거나 로비에 라운드가 있으면 거부됩니다                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver round scores`                                                               | 0    | 이번 라운드에서 각 진영의 점수를 진영 색으로 한 줄씩 보여 주며, 라운드의 모든 점수 목표를 나열합니다. `/rdpl round scores`와 같으며, 이 명령은 그쪽으로 넘겨집니다                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver raid list`                                                                  | 3    | 모든 차원에서 진행 중인 습격을 보여 줍니다. 습격 이름, 대상 종류, 차원, 위치, 웨이브를 나열합니다                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver raid stop [raid\|player]`                                                   | 3    | 진행 중인 습격을 중단합니다. 아무것도 지정하지 않으면 전부, 습격을 지정하면 그 습격만, 플레이어를 지정하면 그 플레이어나 그 플레이어의 기지에 대한 습격을 중단합니다. 중단된 습격은 승리나 패배 없이 끝납니다                                                                                                                                                                                                                                                                                     |
| `/rdplserver raid <습격> [플레이어 또는 x y z]`                                          | 3    | 지정한 [습격](08-game-modes.md#습격)을 플레이어 위치, 좌표, 둘 다 없으면 자신의 위치에서 마을 없이 시작합니다. `reach` 안에서 다른 습격이 진행 중이면 거부됩니다                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver raid <습격> base [플레이어]`                                                | 3    | 지정한 [습격](08-game-modes.md#습격)을 플레이어의 기지, 또는 플레이어를 지정하지 않으면 자신의 기지에서 시작합니다. [기지와 플레이어 습격](08-game-modes.md#기지와-플레이어-습격)에 설명된 대로, 조건에 맞는 기지가 없거나 그 플레이어의 기지에서 이미 습격이 진행 중이면 거부됩니다                                                                                                                                                                                                              |
| `/rdplserver raid <습격> player <플레이어>`                                              | 3    | 지정한 [습격](08-game-modes.md#습격)을 그 플레이어가 어디에 있든 그 플레이어에게 시작합니다. 그 플레이어에 대해 습격이 이미 진행 중이면 거부됩니다                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver environment [<dimension> <name>]`                                           | 2    | 차원을 그 [환경](06-the-world-1.md#환경) 중 하나로 바꾸거나, `default`로 차원 고유의 모습으로 되돌립니다. 인수 없이 쓰면 환경이 있는 차원과 각 차원이 지금 쓰는 환경을 보여 줍니다                                                                                                                                                                                                                                                                                                                |
| `/rdplserver season <dimension> [name]`                                                  | 2    | 차원의 현재 [계절](06-the-world-1.md#계절)을 며칠째인지, 그리고 연중 위치와 함께 보여 줍니다. 이름을 주면 차원의 시계를 그 계절의 첫째 날로 옮깁니다. `ownDay`를 쓰는 차원은 자기 날짜 수만 바뀌고, `worldTime`을 쓰는 차원은 오버월드의 날짜 수를 옮기므로 그 시계를 쓰는 모든 차원이 함께 바뀝니다. `totalTime`을 쓰는 차원은 그 시간을 설정할 수 없으므로 거부됩니다. 인자 없이 `/rdplserver environment`를 입력하면 각 줄 끝에 차원의 계절과 날짜도 붙습니다. 환경 변화는 1초 안에 반영됩니다 |
| `/rdplserver portal list <player>`                                                       | 2    | 플레이어가 차원마다 기억하는 포털과, 플레이어가 불을 붙인 로드된 차원들의 포털을 보여 줍니다                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2    | 플레이어가 그 차원의 기억한 포털을 잊게 합니다. 인수가 없거나 `all`이면 모든 차원의 포털을 잊게 하여, 다음 이동 때 처음부터 찾거나 새로 만듭니다. 플레이어는 접속 중이어야 합니다                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver reset`                                                                      | 3    | 라운드가 끝날 때와 같은 방식으로 맵을 되돌립니다. 모든 플레이어를 붙잡아 두고, 엔티티를 정리하고, 점수를 지우고, `resetRuns`를 실행하고, 플레이어를 `resetSendsTo`로 보낸 뒤 풀어 주며, [사전 생성](07-generating-the-world.md#사전-생성)의 초기화 설정에 따라 시작 인원으로 라운드를 엽니다. `/rdpl`에서는 전달되지 않습니다                                                                                                                                                                     |
| `/rdplserver ownership sweep [dimension]`                                                | 3    | 저장된 청크를 모두 틱마다 하나씩 로드해, 사라진 진영 블록의 해제나 제거가 아무도 가지 않는 청크에도 미치게 합니다. 차원을 주지 않으면 모든 차원을 차례로 돌고, 그다음 각 소유자가 가진 블록 수를 다시 세며, 블록을 하나도 가지지 않은 사라진 소유자는 잊습니다. 차원을 주면 그 차원만 돌고 다시 세지 않습니다. 재시작하면 멈춘 곳부터 이어집니다                                                                                                                                                  |
| `/rdplserver ownership status`                                                           | 3    | 스윕이 어디까지 진행됐는지                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver ownership cancel`                                                           | 3    | 스윕을 중단합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim`                                                                      | 0    | 서 있는 청크를 `claimWho` 설정에 따라 자신의 팀이나 자기 자신 몫으로 클레임합니다. `methods`에 `command`가 있어야 하며, 레벨은 `commandLevel`입니다                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver claim <radius>`                                                             | 0    | 자신을 중심으로 그 개수만큼 청크 반경의 정사각형 안에 있는 빈 청크를 모두 클레임합니다. 최대 `commandRadius`까지입니다. 이미 차지된 청크는 건너뛰고 응답에 세어 보여 주며, 정사각형이 한도를 넘으면 명령 전체가 거부됩니다                                                                                                                                                                                                                                                                        |
| `/rdplserver claim for <team or player>`                                                 | 2    | 서 있는 청크를 다른 팀이나 플레이어 몫으로 클레임합니다. 한도, `mustTouch`, `minDistance`, `spawnRadius`는 적용하지 않습니다. 명령의 레벨과 함께 `opLevel`도 필요합니다                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver unclaim`                                                                    | 0    | 서 있는 청크가 자신의 것이면 클레임을 해제합니다. 운영자는 이 방법으로 다른 소유자의 청크를 해제할 수 있습니다                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver unclaim <radius>`                                                           | 0    | 자신을 중심으로 그 개수만큼 청크 반경의 정사각형 안에 있는 자신의 청크를 해제합니다                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver unclaim all`                                                                | 0    | 자신의 팀 또는 자신이 가진 청크를 모두 해제합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claims`                                                                     | 0    | 자신의 클레임을 차원과 청크별로 나열합니다. 연속된 구간으로 묶고, 개수와 한도를 함께 보여 줍니다                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claims <team or player>`                                                    | 2    | 다른 소유자의 클레임을 나열합니다. `opLevel`이 필요합니다                                                                                                                                                                                                                                                                                                                                                                                                                                         |

#### 장소로 이동하기

*서버 명령어*

| 명령어                              | 레벨                 | 설명                                                                                                                                                                                                              |
| ----------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | 아직 아무도 가 보지 않은 가장 가까운 곳으로 데려갑니다. 가는 길의 땅은 생성하지 않고 찾습니다                                                                                                                     |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | 이전에 방문했는지와 관계없이, 이번 세션에서 아직 데려간 적 없는 가장 가까운 곳으로 계속 데려갑니다                                                                                                                |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | 이번 세션에서 보낸 곳을 거슬러 올라가며 바로 이전 장소로 데려갑니다                                                                                                                                               |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | `minecraft:river`처럼 id로 지정한 생물 군계에서 가장 가까운 곳의 지표로 데려갑니다. `next`와 `back`은 구조물과 같이 동작합니다. 명령 블록이나 콘솔은 레벨 설정과 상관없이 어떤 `goto`든 언제나 실행할 수 있습니다 |

#### 게임

*서버 명령어*

| 명령어                                                     | 레벨        | 설명                                                                                                                                                |
| ---------------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0           | 동전을 던집니다. 앞면은 1, 뒷면은 0으로 칩니다                                                                                                      |
| `/rdplserver game die <sides>`                             | 0           | 2면에서 1000면까지의 주사위 하나를 굴립니다                                                                                                         |
| `/rdplserver game die <name>`                              | 0           | [팩 주사위](08-game-modes.md#주사위와-덱)를 가중치에 따라 굴립니다                                                                                  |
| `/rdplserver game dice <roll>`                             | 0           | `2d6`, `d20`, `3d8-2`처럼 최대 100개의 주사위를 굴려 합산합니다. 각 주사위의 눈이 표시됩니다                                                        |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0           | 두 번 굴려 합계가 높은 쪽 또는 낮은 쪽을 택합니다. 굴림을 생략하면 `1d20`입니다                                                                     |
| `/rdplserver game pick player`                             | 0           | 접속 중인 플레이어 한 명을 무작위로 고릅니다                                                                                                        |
| `/rdplserver game pick team [team]`                        | 0           | 스코어보드 팀 하나를 무작위로 고르거나, 지정한 팀의 접속 중인 구성원 한 명을 고릅니다                                                               |
| `/rdplserver game deck draw <name>`                        | 0           | 팩 덱에 남은 카드에서 한 장을 뽑습니다                                                                                                              |
| `/rdplserver game deck left <name>`                        | 0           | 덱에 남은 카드 수입니다                                                                                                                             |
| `/rdplserver game deck shuffle <name>`                     | 2           | 모든 카드를 덱으로 되돌립니다                                                                                                                       |
| `/rdplserver game teamroll [roll]`                         | 0           | 실행한 쪽의 모든 인원이 굴려 가장 높은 쪽이 이기며, 동점이면 추첨합니다. 팀이 없으면 실행한 사람만 굴립니다                                         |
| `/rdplserver game tiebreak [objective]`                    | 2           | 목표의 최고 점수에서 동점인 쪽 중 하나를 추첨합니다. 지정한 목표를 쓰고, 없으면 `tiebreak`가 있는 첫 점수 목표, 그것도 없으면 첫 번째 목표를 씁니다 |
| `/rdplserver game board list`                              | 0           | 월드의 모든 보드를 게임, 위치, 상태와 함께 보여 줍니다                                                                                              |
| `/rdplserver game board start <game> <board> [x y z]`      | 2           | 실행한 사람이 서 있는 곳 또는 지정한 위치에 보드를 설치하고 말을 놓습니다                                                                           |
| `/rdplserver game board end <board>`                       | 2           | 보드와 말을 제거합니다                                                                                                                              |
| `/rdplserver game board show <board>`                      | 0           | 말의 배치를 랭크별 문자로 보여 주며, 각 진영의 담당자, 시간, 차례도 함께 표시합니다                                                                 |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0           | `e2 e4`처럼 칸 이름으로 말을 움직이며, 프로모션이면 바뀔 말도 지정합니다                                                                            |
| `/rdplserver game board resign <board>`                    | 0           | 게임을 포기합니다                                                                                                                                   |
| `/rdplserver game board draw <board>`                      | 0           | 무승부를 제안하거나 상대의 제안을 받아들입니다                                                                                                      |
| `/rdplserver game board takeback <board>`                  | 0           | 마지막 수를 무르기를 요청하거나 상대의 요청에 동의합니다                                                                                            |
| `/rdplserver game board ai <board> <side> <level>`         | 2           | 컴퓨터가 1에서 4까지의 레벨로 한쪽을 플레이하게 하며, 0이면 다시 돌려줍니다                                                                         |
| `/rdplserver game last [count]`                            | 0           | 최근 굴림을 최신 순으로 보여 줍니다. 기본 10개이며, 지정한 수는 최대 50까지입니다                                                                   |
| `/rdplserver game pass`                                    | 0           | 점수 파일이 차례를 돌리는 곳에서 실행한 쪽의 차례를 일찍 끝냅니다. 명령 블록이나 콘솔에서는 현재 차례인 쪽이 누구든 끝냅니다                        |
| `/rdplserver game <roll> store <objective>`                | 굴림과 동일 | 굴림의 숫자를 해당 목표에서 실행한 사람 본인의 점수로 기록합니다                                                                                    |
| `/rdplserver game <roll> audience <who>`                   | 굴림과 동일 | 굴림 결과를 누구에게 알릴지 아래 목록대로 재정의합니다                                                                                              |

모든 굴림 뒤에 `store <objective>`를 붙이면 그 숫자를 해당 목표에서 실행한 사람 본인의 점수로 기록하고, `audience <who>`를 붙이면 팩의 기본값을 재정의합니다. 값은 `self`, `team`(실행한 사람의 진영이며, 팀이 없으면 실행한 사람만), `all`, `radius <blocks>`(해당 거리 안에 있는 같은 월드의 플레이어), `silent`(기록만 함) 중 하나입니다. `/rdpl game`은 이쪽으로 전달됩니다.

### goto 사용 권한

*명령어*

**`goto` 열어 두기.** `/rdplserver`의 모든 부분은 오퍼레이터(레벨 3)가 필요합니다. 다만 `intro`와 `team`은 플레이어 본인의 명령어이므로 항상 레벨 0이고, `card`는 명령 블록이 카드를 보여 줄 수 있도록 레벨 2이며, `game`의 각 부분은 [자체 레벨](#game-사용-권한)을 가집니다. 팩이 정하는 것은 세 가지 `goto` 형식뿐이며, 각각 나머지 두 형식 및 명령어의 다른 부분과 별개로 팩에서 낮출 수 있는 자체 권한 레벨을 가집니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel`은 같은 그룹에 있으며 바닐라 `/locate`를 실행할 수 있는 사람을 정합니다. 기본값 `2`는 바닐라 본래의 값이므로 팩이 설정하기 전에는 아무것도 바뀌지 않습니다. `0`은 모든 플레이어가 실행할 수 있게 하고, `3`은 운영자에게만 맡기며, `4`는 레벨 4 운영자로 제한합니다.

| 설정              | 적용 대상                             |
| ----------------- | ------------------------------------- |
| `locateLevel`     | 바닐라 `/locate`                      |
| `gotoLevel`       | `goto <structure>`                    |
| `gotoNextLevel`   | `goto <structure> next`               |
| `gotoBackLevel`   | `goto <structure> back`               |
| `gotoPlaceLevels` | 이름을 지정한 장소 하나, 세 형식 모두 |

값은 실행하는 쪽에 필요한 권한 레벨입니다. 기본값은 `3`(오퍼레이터)입니다. `2`는 관리자에게도 허용하고, `0`은 모든 플레이어에게 엽니다. 명령 블록이나 콘솔은 레벨 설정과 상관없이 언제나 `goto`를 실행할 수 있으므로, 팩이 `/rdplserver`의 나머지를 노출하지 않고도 버튼이나 압력판에 이동 기능을 둘 수 있습니다. 세 설정은 서로 독립적입니다. 예를 들어 마을 순회를 위해 `next`는 관리자에게 열고 `back`은 오퍼레이터 전용으로 둘 수 있습니다.

`intro`가 모든 사람에게 열려 있으므로 어떤 플레이어든 `/rdplserver` 자체에는 접근할 수 있습니다. 그래서 다른 모든 하위 명령은 각자 오퍼레이터인지 확인하고 메시지와 함께 거부합니다. 탭 완성도 이에 맞춰 동작합니다. 오퍼레이터가 아닌 플레이어에게는 `intro`, 팩이 진영을 두는 경우 `team`, 레벨이 허용하면 `goto`가 제안됩니다.

`gotoPlaceLevels`는 위 예시처럼 `name=level` 항목으로 개별 장소에 대해 세 설정을 재정의합니다. 이름은 `goto` 뒤에 입력하는 것과 같으며, `Village`나 `Mansion` 같은 바닐라 이름이거나 imprint 항목의 `locateAs`로 등록한 이름입니다. 대소문자는 구분하지 않습니다. 레벨 `4`는 오퍼레이터보다 높아 그 장소를 모든 사람에게 닫으며, 나머지 `goto`는 열어 둔 채 한 장소만 숨기는 방법입니다. 포트웨이는 `goto`의 장소가 아닙니다. 포트웨이 사이의 이동은 포트웨이 자체의 키를 따르며, `gotoPlaceLevels`는 여기에 적용되지 않습니다.

항목 하나는 해당 장소의 세 형식 모두에 하나의 레벨을 정합니다. 목록에 없는 장소는 위의 세 설정을 따르며, 등록되지 않은 이름은 어떤 항목과도 일치하지 않습니다.

탭 완성도 같은 규칙을 따르므로, `goto` 뒤에는 실행한 사람이 실제로 이동할 수 있는 장소만 제안됩니다.

이 설정들은 `commands` 그룹에 있으므로, 팩이 이를 설정할 수 있는지는 설정의 `control.commands`가 정하며, 거기서 `off`로 하면 팩의 요청과 관계없이 모두 오퍼레이터 레벨로 유지됩니다.

### game 사용 권한

*명령어*

`game`의 각 부분은 자체 레벨을 가집니다. 모든 굴림은 0이고, `deck shuffle`, `tiebreak`, `board start`, `board end`, `board ai`는 2입니다. `gameLevels`는 `game` 뒤에 오는 부분을 `part=level` 항목으로 지정해 이 중 어느 것이든 바꿉니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| 설정         | 적용 대상                                                                                                                                                                                                |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | `game`의 한 부분: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass`, 또는 `board`와 그 동작(예: `board move`) |

기준은 `goto`가 쓰는 것과 같으며, `4`는 해당 부분을 모든 사람에게 닫습니다. 탭 완성은 실행한 사람이 쓸 수 있는 부분만 제안합니다. `gameLevels`는 `goto` 설정과 같은 `commands` 그룹에 있습니다.

### 팩 명령어

*명령어*

`<namespace>/commands/*.json`

파일 이름은 원하는 대로 정하며, 여러 파일을 함께 쓸 수 있습니다. 파일 하나는 `permission`이 허용한 누구나 입력할 수 있는 슬래시 명령어를 하나 추가하며, 이 명령어가 입력되면 함수를 실행합니다. 함수는 명령어를 입력한 플레이어로서 실행되고, 그 안의 명령어는 권한 수준 2로 채팅 출력 없이 실행됩니다. 콘솔이나 명령 블록에서 온 명령이면 서버로서 실행됩니다. 명령어는 서버가 시작될 때 추가되며, 그 뒤로는 `/rdplserver reload`가 명령어를 추가하고, 바꾸고, 제거합니다. 따라서 새 파일, 바뀐 파일, 삭제된 파일 모두 reload만 하면 됩니다. 파일이 없어진 명령어를 입력하면 `The command /<name> is no longer defined by any pack`라고 응답합니다.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

그리고 함수 `mypack/functions/giveruby.mcfunction`:

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| 키           | 필수                                   | 값           | 기본값    | 설명                                                                                                                                                     |
| ------------ | -------------------------------------- | ------------ | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | 아니요                                 | 텍스트       | 파일 이름 | 슬래시 뒤에 입력하는 단어로, 소문자, 숫자, 밑줄만 씁니다. 그 밖의 것은 로그에 남기고 파일을 무시합니다. 다른 명령어가 이미 쓰는 이름도 마찬가지입니다    |
| `runs`       | `runs`, `script`, `scriptFile` 중 하나 | 함수 id      | 없음      | 실행할 함수입니다. 세 키 중 어느 것도 없는 파일은 무시하고 로그에 남깁니다. 어떤 팩도 제공하지 않는 함수는 명령어를 쓸 때마다 로그에 남습니다            |
| `permission` | 아니요                                 | 정수 `0`~`4` | `2`       | 필요한 권한 수준입니다. `0`은 모든 플레이어가 쓸 수 있고, `2`는 명령 블록도 허용하며, `3`은 운영자입니다. `0`~`4` 밖의 숫자는 로그에 남기고 `2`를 씁니다 |
| `args`       | 아니요                                 | 객체 목록    | 없음      | 인수로, 입력하는 순서대로 나열합니다. 아래를 보세요                                                                                                      |
| `requires`   | 아니요                                 | 모드 id 목록 | 없음      | 목록의 모드가 모두 로드되지 않으면 파일을 건너뜁니다. `config:`와 `file:` 항목은 다른 곳에서와 같이 동작합니다                                           |
| `script`     | `runs`, `script`, `scriptFile` 중 하나 | 텍스트       | 없음      | 함수 대신 실행할 인라인 JavaScript입니다                                                                                                                 |
| `scriptFile` | `runs`, `script`, `scriptFile` 중 하나 | 경로         | 없음      | 같은 네임스페이스의 `scripts/` 아래 경로로, `.js`로 끝나야 합니다.                                                                                       |

명령어 파일에는 `runs`, `script`, `scriptFile` 중 정확히 하나가 있어야 합니다. 셋 중 하나도 없는 파일은 무시하고, 둘 이상 있는 파일도 무시하며, 두 경우 모두 로그에 남깁니다. 스크립트 명령어는 각 인수를 같은 이름의 변수로 받습니다. `int`는 정수, `number`는 소수를 포함한 숫자이고, 나머지는 텍스트이며, 인수를 생략했거나 숫자가 아니면 값이 없습니다. 인수 이름으로 `rdpl`이나 `sender`는 쓸 수 없는데, 스크립트가 이 둘도 따로 받기 때문입니다. `sender.reply(text)`는 명령어를 쓴 사람에게 답하고, `sender.getName()`은 그 이름, `sender.isPlayer()`는 플레이어인지 여부, `sender.player()`는 그 플레이어를 돌려주며 플레이어가 아니면 값이 없습니다. 스크립트가 실패하거나, 컴파일되지 않거나, 제한 시간을 넘기면 명령어는 `The command /<name> failed; the server log names the script`라고 응답하며, 스크립트는 꺼지지 않습니다.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

각 인수:

| 키         | 필수   | 값                                          | 기본값    | 설명                                                                                                                                                                                                                                                                                          |
| ---------- | ------ | ------------------------------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | 예     | 텍스트                                      |           | 함수가 `$(name)`으로 쓰는 이름으로, 소문자, 숫자, 밑줄만 씁니다. 쓸 수 없는 이름이거나 같은 이름이 두 번 나오면 로그에 남기고 그 인수를 뺍니다                                                                                                                                                |
| `type`     | 아니요 | `player`, `int`, `number`, `string`, `text` | `string`  | `player`는 접속 중인 플레이어의 이름이며 탭 완성됩니다. `int`는 정수, `number`는 아무 숫자, `string`은 단어 하나입니다. `text`는 공백을 포함한 나머지 줄이며 마지막 인수로만 쓸 수 있습니다. 그렇지 않으면 로그에 남기고 `string`이 됩니다. 알 수 없는 유형은 로그에 남기고 `string`을 씁니다 |
| `optional` | 아니요 | 참/거짓                                     | `false`   | `true`이면 플레이어가 생략할 수 있습니다. 선택 인수 뒤에 적힌 필수 인수는 로그에 남기고 선택 인수로 바꿉니다                                                                                                                                                                                  |
| `default`  | 아니요 | 텍스트                                      | 비어 있음 | 선택 인수를 생략했을 때 함수가 받는 값입니다. 생략한 `player` 인수는 명령어를 입력한 플레이어이며, 콘솔에서는 잘못된 사용법 메시지가 나오고 `default`는 무시됩니다                                                                                                                            |

인수를 너무 적게 입력하거나, 마지막 인수가 `text`가 아닌데 너무 많이 입력하면 `/giveruby [who] [count] [note]`처럼 사용법 줄을 보여 줍니다. 필수 인수는 꺾쇠 괄호, 선택 인수는 대괄호로 표시합니다. `string`이나 `text` 값이 `@`로 시작하거나 `{ } " \` 또는 줄바꿈을 포함하면 사용법 줄과 함께 거부되므로, 플레이어가 선택자나 추가 명령어 텍스트를 함수에 끼워 넣을 수 없습니다. `number` 값은 지수 표기 없이 일반 숫자로 전달됩니다. 함수가 실행되기 전에 함수 안의 모든 `$(name)`은 인수 값으로 바뀌며, 줄 단위로 처리되고 `$`로 시작하는 줄은 그 `$`가 빠집니다. 명령어에 없는 인수를 가리키는 `$(name)`은 그대로 남고, 명령어가 로드될 때 로그에 그 이름이 나옵니다. 값을 넣은 뒤 파싱할 수 없게 된 함수는 로그에 남기고 아무것도 실행하지 않습니다.

### 명령어 가드

*명령어*

`<namespace>/command_guards/*.json`

파일 이름은 원하는 대로 정하며 폴더만 읽고, 여러 파일을 함께 씁니다. 가드는 조건이 성립하는 동안 플레이어가 게임이나 다른 모드에서 명령어를 쓰지 못하게 막습니다. 시작할 때 읽고, `/rdplserver reload`로 다시 읽습니다.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| 키        | 필수   | 값                  | 기본값           | 설명                                                                                                                                                                               |
| --------- | ------ | ------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | 예     | 명령어 이름         |                  | 막을 명령어로, 슬래시 없이 씁니다(예: `home`, `tp`). 명령어의 별칭도 막힙니다. 이름이 없는 파일은 무시합니다. `rdpl`과 `rdplserver`는 막을 수 없어 파일을 무시하고 로그에 남깁니다 |
| `when`    | 아니요 | 객체                | 항상             | 이 조건이 성립하는 동안에만 가드가 명령어를 막습니다. 카드의 [시점](08-game-modes.md#시점)과 같은 키를 씁니다                                                                      |
| `unless`  | 아니요 | 객체                | 없음             | 이 조건이 성립하는 동안 가드가 명령어를 통과시키고, 그 밖의 경우에는 막습니다. `when`과 같은 키를 씁니다                                                                           |
| `message` | 아니요 | 언어 키 또는 텍스트 | 바닐라 권한 오류 | 막힌 플레이어에게 빨간색으로 표시됩니다. 공백 없이 점이 들어 있는 텍스트는 언어 키로 읽고, 그 밖의 것은 그대로 표시합니다                                                          |

명령어는 `when`이 성립하거나 `when`이 없고, 그리고 `unless`가 성립하지 않거나 `unless`가 없을 때 막힙니다. 두 키가 모두 없는 파일은 모든 플레이어에게 명령어를 막으며, 로그에 경고가 남습니다. 비어 있는 `when`이나 `unless`는 로그에 남고 무시됩니다. 가드는 플레이어에게만 적용되어 콘솔과 명령 블록은 절대 막히지 않으며, 막힐 때마다 로그에 파일, 명령어, 플레이어가 기록됩니다. 명령어를 막는 첫 가드만 메시지를 보냅니다. `unless`에는 플레이어가 명령어를 쓰기 위해 충족해야 하는 조건을, `when`에는 명령어가 닫히는 조건을 씁니다.

## 알아 두면 좋은 점

*참조*

- CraftTweaker와 GroovyScript는 RDPL 뒤에 실행되므로 그 변경 사항이 여전히 우선합니다.
- 레시피는 시작할 때만 로드되므로, 레시피를 바꾸면 리로드가 아니라 재시작이 필요합니다.
- 월드 자체 데이터 폴더에 저장된 함수는 여전히 팩의 함수보다 우선하며, 그 월드 자체의 발전 과제도 마찬가지입니다.
- 이미 생성된 구조물은 월드를 떠날 때까지 로드된 상태로 유지됩니다.
- 파일 이름의 대소문자가 중요합니다. 파일의 대소문자가 게임이 요청한 것과 맞지 않아도 RDPL은 파일을 로드하지만 경고합니다. Linux에서는 아예 찾을 수 없기 때문입니다. `packs` 설정 범주의 `warnOnCaseMismatch`로 이 경고를 끌 수 있습니다.
- `rdploader`에 `pack.png`를 넣으면 팩의 아이콘이 됩니다. 없으면 RDPL 아이콘이 표시됩니다.
- 폴더는 `config/mct_resourcedatapackloader_mixin.cfg`의 `rootDirectory` 옵션으로 옮기거나 이름을 바꿀 수 있습니다. 절대 경로도 사용할 수 있으며, 재시작이 필요합니다.
- 바닐라 모델 이름만 지정한 블록스테이트는 바닐라의 텍스처도 그대로 물려받습니다. `cube_all`이나 `cross` 같은 부모 모델은 텍스처를 블록스테이트에서 가져오므로 문제없습니다.
- `forge_marker: 1`은 멀티파트를 지원하지 않으므로, 덩굴 블록스테이트는 텍스처를 모델에 포함한 평범한 바닐라 멀티파트여야 합니다.
- Forge 로딩 화면은 어두운 색으로 그려지며, Forge의 로고 대신 이 모드의 로고가 표시됩니다. `client` 설정 범주의 `darkSplash`로 Forge 고유의 색을 되돌릴 수 있습니다. `config/splash.properties`에서 직접 정한 색은 어느 쪽이든 그대로 두며, 재시작이 필요합니다.

## 작동하지 않을 때

*참조*

**먼저 `logs/rdpl.log`를 확인하세요.** RDPL이 하는 모든 일은 메인 로그가 아니라 이곳에 기록됩니다. 발전 과제, 전리품 테이블, 레시피, 함수, 구조물 등 모든 콘텐츠는 출처 팩과 함께 기록되고, 잘못된 형식은 이유와 함께 기록됩니다.

**오류는 오퍼레이터에게 보고됩니다.** 팩이 불러오거나 실행되는 중에 오류를 일으키면(파일을 해석할 수 없거나, 스크립트가 실패하거나, 레시피나 전리품 테이블이 잘못된 경우), 접속해 있는 모든 오퍼레이터(권한 수준 2 이상)가 채팅으로 한 줄을 받습니다: "%s에서 오류가 발생했습니다. 자세한 내용은 rdpl.log를 확인하세요". 접속하지 않은 오퍼레이터는 다음에 접속할 때 받습니다. 팩마다 재로드당 한 번만 보고되며, 같은 줄이 서버가 시작된 직후 `logs/latest.log`에도 기록됩니다. 이 줄은 살펴볼 팩을 알려 주고, 무엇이 잘못됐는지는 `rdpl.log`가 말해 줍니다.

**텍스처와 기타 에셋은 다릅니다.** 요청 횟수가 너무 많아 하나씩 기록할 수 없으므로, 대신 `/rdpl unused`가 팩 안에서 아무도 요청하지 않은 파일을 나열합니다. 게임 로딩이 끝난 뒤 한 번 실행하세요. 경로가 올바른 파일은 항상 요청되므로 목록에 있는 파일은 대개 오타입니다. 다만 플레이 중인 언어가 아닌 다른 언어 파일처럼, 필요할 때만 로드되는 파일도 있다는 점을 염두에 두세요.

**내부에 `assets` 디렉터리가 없는 zip은 건너뜁니다.** `rdploader` 안의 폴더도 마찬가지이며, 로그에 그 사실이 남습니다.

**`/rdpl which minecraft:textures/blocks/stone.png`**는 어느 팩이 해당 파일을 제공하고 있는지, 그리고 무엇을 가리고 있는지 정확히 알려 줍니다.

**각 팩이 무엇을 제공하는지 보려면** `packs` 설정 범주의 `logContents`를 `true`로 두세요. 그러면 로그에 발견된 모든 팩의 이름과 유형별 파일 수가 기록됩니다. 기본값은 `false`입니다.

**이름에 `#`이 들어 있는 파일 요청**은 대개 모델의 텍스처 변수가 채워지지 않았다는 뜻입니다. 같은 범주의 `traceUnresolvedVariables`는 처음 요청될 때 스택 트레이스를 기록하여 무엇이 요청했는지 알려 줍니다. 기본값은 `false`입니다.

**생성 가속이 의심된다면** `worldgen` 설정 범주의 `disableOptimizations`가 모든 사전 생성 및 생성 최적화를 중지하므로, 그중 하나가 원인인지 확인할 수 있습니다. 기본값은 `false`이며 재시작이 필요합니다.

## 추가: 바닐라 조정

*참조*

바닐라 동작을 약간 바꾸는 옵션들이며, 각각 `tweaks` 설정 범주에서 켜고 끕니다.

| 옵션                   | 기본값  | 설명                                                                                                                                        |
| ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`: 나무를 잃은 잎이 무작위 틱을 기다리지 않고 1초 안에 사라집니다. `false`: 잎이 무작위 틱을 기다립니다                                |
| `lenientPaths`         | `true`  | `true`: 위에 블록이 있어도 아래의 흙에 흙길을 만들 수 있고, 만든 뒤 위에 블록을 놓아도 그대로 유지됩니다. `false`: 바닐라 규칙이 적용됩니다 |
| `unbreakableSpawners`  | `false` | `true`: 몬스터 생성기를 채굴하거나 폭파할 수 없습니다. `false`: 평소처럼 채굴하고 폭파할 수 있습니다                                        |
| `modernChestPlacement` | `true`  | `true`: 상자가 1.13부터의 방식대로 짝을 이룹니다. `false`: 상자가 1.12.2 배치를 유지합니다                                                  |

이 밖의 옵션은 `tweaks`가 아니라 `content` 범주에 있습니다.

| 옵션                         | 기본값    | 설명                                                                                                                          |
| ---------------------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`       | 바닐라 선인장이 자라는 높이입니다                                                                                             |
| `caneMaxHeight`              | `3`       | 바닐라 사탕수수가 자라는 높이입니다                                                                                           |
| `fluidRules`                 | `true`    | `true`: `fluid_rules/*.json`을 읽어 바닐라 물과 용암에 반응을 붙입니다. `false`: 그 파일들을 읽지 않습니다                    |
| `fluidReactionsPerChunk`     | `16`      | 청크가 틱마다 쓸 수 있는 반응 포인트입니다. 블록 변경은 1, 함수는 4, 폭발은 16을 씁니다                                       |
| `fluidReactionsPerDimension` | `256`     | 차원이 틱마다 쓸 수 있는 반응 포인트입니다. 모든 청크를 합친 값입니다                                                         |
| `fluidWatched`               | `4096`    | 차원마다 감시 목록에 둘 수 있는 유체 접촉의 최대 수입니다. 예산 때문에 보류된 반응이나 간격마다 다시 확인하는 반응에 쓰입니다 |
| `shovelPaths`                | `true`    | `true`: 삽으로 `behavesAs`가 path인 블록을 흙길로 만들고, 웅크리면 되돌립니다. `false`: 삽으로 흙길을 만들지 않습니다         |
| `shovelPathBecomes`          | 비어 있음 | 삽이 해당 블록을 무엇으로 바꾸는지를 블록 이름으로 지정합니다. 비어 있으면 흙길을 씁니다                                      |
| `shovelPathReverts`          | 비어 있음 | 삽으로 웅크릴 때 흙길을 무엇으로 되돌리는지를 블록 이름으로 지정합니다. 비어 있으면 흙을 씁니다                               |
| `hoeTilling`                 | `true`    | `true`: 괭이로 `behavesAs`가 till인 블록을 갈 수 있습니다. `false`: 괭이로 갈 수 없습니다                                     |
| `hoeTillsInto`               | 비어 있음 | 괭이가 해당 블록을 무엇으로 바꾸는지를 블록 이름으로 지정합니다. 비어 있으면 농지를 씁니다                                    |

이 밖의 두 옵션은 다른 범주에 있습니다.

| 옵션                    | 기본값  | 설명                                                                                                                                                                                                                                                                                     |
| ----------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false` | `client` 범주에 있습니다. `true`: 인벤토리와 작업대 화면에서 레시피 북 버튼을 없애고, 열려 있던 상태였더라도 레시피 북 패널을 닫힌 채로 유지합니다. `false`: 버튼이 그대로 남습니다                                                                                                      |
| `loadingScreenPercent`  | `true`  | `client` 범주에 있습니다. `true`: 월드 로딩 화면에 스폰 지역 진행률을 추가하여, 처음 로드가 느릴 때 멈춘 듯한 "지형 생성 중" 대신 진행 상황을 보여 줍니다. `false`: 진행률이 표시되지 않습니다                                                                                           |
| `fixTinkersModelErrors` | `false` | `compat` 범주에 있습니다. `true`: Tinkers' Construct와 Construct's Armory가 모든 도구, 부품, 방어구마다 기록하는 "Could not load material model" 및 "Could not load multimodel" 오류를 숨깁니다. 사용되는 모델은 바뀌지 않으며, 재시작이 필요합니다. `false`: 오류가 평소처럼 기록됩니다 |

**이 옵션들은 Universal Tweaks에 우선권을 내줍니다.** 같은 바닐라 블록을 바꾸기 때문이며, 정확한 시점은 [Universal Tweaks](10-other-mods.md#universal-tweaks)를 참고하세요.

**이 중 어느 것도 팩에는 적용되지 않습니다.** 이 옵션들은 Minecraft 자체의 선인장, 사탕수수, 잎, 흙길만 바꿉니다. 팩에서 `"type": "cane"`으로 정의한 블록은 자체 `growth` 섹션을 가지며, 다른 무엇이 설치되어 있든 지정한 높이까지 자랍니다. `lenientPaths`는 `behavesAs`를 쓰는 팩 블록에서도 같은 제한을 풀어 주는데, Universal Tweaks는 이를 건드리지 않으므로 그 절반은 어느 쪽이든 켜진 상태로 유지됩니다.

### 파괴할 수 없는 몬스터 생성기

*추가: 바닐라 조정*

`unbreakableSpawners`는 몬스터 생성기 블록에 기반암과 같은 수치, 즉 파괴할 수 없는 경도와 어떤 것도 견디지 못하는 폭발 저항을 부여합니다. 플레이어는 아무리 좋은 곡괭이로도 채굴할 수 없고, 크리퍼, TNT, `explodes`가 설정된 팩 엔티티도 몬스터 생성기를 제거하지 못합니다. 크리에이티브 모드에서는 기반암과 마찬가지로 여전히 제거할 수 있어서, 팩 제작자가 자기 건축물에서 막히는 일은 없습니다. 값은 게임 로딩이 끝날 때 한 번 설정되므로 재시작이 필요합니다.

**몬스터 생성기가 아니라 블록입니다.** 몬스터 생성기별 스위치는 없습니다. 이 옵션은 `minecraft:mob_spawner` 자체를 바꾸므로 월드의 모든 몬스터 생성기에 한꺼번에 적용됩니다. 몬스터 생성기를 배치하는 바닐라 구조물 네 가지, 모드가 배치하는 모든 몬스터 생성기, 그리고 직접 만든 팩이 배치하는 모든 몬스터 생성기가 해당됩니다.

마지막 경우가 커스텀 구조물에 대한 답입니다. `imprint` 항목으로 배치되는 `.nbt` 템플릿 안의 몬스터 생성기는 자체 타일 엔티티를 가진 평범한 몬스터 생성기 블록이므로, 옵션을 `true`로 두는 즉시 적용됩니다. 평소처럼 몬스터 생성기가 든 구조물을 만들고, 템플릿의 타일 엔티티 데이터에서 무엇을 스폰할지 정한 뒤 `unbreakableSpawners`를 `true`로 두면, 던전의 몬스터 생성기도 바닐라의 몬스터 생성기만큼 파괴할 수 없게 됩니다. 이를 위해 팩에 넣을 것은 없으며, 월드의 나머지는 파괴 가능하게 둔 채 직접 만든 것만 보호하는 방법도 없습니다.

### 상자 배치

*추가: 바닐라 조정*

`modernChestPlacement`는 상자와 함정 상자를 1.13 이후의 방식대로 배치합니다.

- 상자는 바로 왼쪽이나 오른쪽에 있는 일반 상자와, 둘이 같은 방향을 향할 때만 합쳐집니다. 다른 상자의 앞이나 뒤에 있는 상자는 결코 합쳐지지 않습니다.
- 웅크리고 놓으면 새 상자는 단일 상자로 유지됩니다. 다만 단일 상자의 옆면을 클릭하면 그 상자와 합쳐지며 같은 방향을 향하게 됩니다.
- 상자는 큰 상자 옆에 놓을 수 있으며 이때 단일 상자로 유지되므로, 벽을 따라 상자를 한 줄로 늘어놓을 수 있습니다.

각 상자는 짝을 기억하므로, 놓은 상자는 다시 로드한 뒤에도 짝을 이룬 상태 또는 단일 상태로 유지되고, 호퍼나 파이프는 맞닿은 상자에만 채우며, 한쪽 절반을 부수면 다른 쪽은 단일 상자로 남습니다. 옵션을 `true`로 두기 전에 놓은 상자나 월드 생성과 구조물이 놓은 상자는 1.12가 늘 하던 대로 짝을 이룹니다. RDPL이 없는 클라이언트는 맞닿은 단일 상자 두 개를 하나의 큰 상자처럼 그리지만, 열 때는 따로 열립니다.

## 추가: JEI 플러그인 충돌 해결

*참조*

일부 모드는 JEI의 레시피 레지스트리를 제공하는 모드의 초기화가 끝나기 전에 조회하여, 로그에 해롭지는 않지만 시끄러운 오류가 수백 건 쏟아지고 모드의 JEI 연동이 조용히 망가질 수 있습니다. RDPL은 이를 자동으로 감지하여 알림 순서를 바로잡습니다. Just Enough Items와 Had Enough Items 모두에서 동작합니다. 둘 다 설치되어 있지 않으면 아무 일도 일어나지 않습니다.

## 추가: 시작 시 오류 줄이기

*참조*

- 어떤 모드도 실제로 등록하지 않은 아이템(대개 모드 자체 설정에서 비활성화한 콘텐츠)을 참조하는 레시피는 파싱 오류를 던지는 대신 건너뜁니다. 건너뛴 수는 한 번 기록됩니다. (`skipMissingItems`)
- 스크립트가 이후 제거한 레시피를 보상으로 주는 발전 과제도 실패하지 않고 그대로 로드됩니다. 다만 그 레시피는 해금되지 않으며, 전체 내용은 한 줄로 요약됩니다. (`tolerateMissingInAdvancements`)

[목차](../../HOWTO.md#한국어) · [← 이전](10-other-mods.md)
