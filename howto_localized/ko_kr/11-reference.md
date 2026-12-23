[목차](../../HOWTO.md#한국어) · [← 이전](10-other-mods.md)

# 참조

## 값 목록

*참조*

### 허용되는 이름

*값 목록*

위 표에서 "재료 중 하나"와 같은 말이 나올 때마다 파서가 받아들이는 이름이 이것들입니다. 인식되지 않는 것은 기록되고 기본값으로 대체됩니다.

**블록 재질.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. 게임 자체에는 더 이상 재질이 없으며, 각 이름은 1.12.2에서 그 재질이 하던 일을 합니다. 지도 색상, 무언가를 드롭하려면 도구가 필요한지, 피스톤이 어떻게 다루는지, 용암이 불을 붙이는지, 흐르는 액체가 쓸어 가는지, 놓은 블록이 그것을 대체하는지를 정합니다.

**소리 유형.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**지도 색상.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**렌더 계층.** `solid`, `cutout`, `cutout_mipped`, `translucent`. 비워 두면 블록이 자기 유형에 맞는 것을 고릅니다.

**희귀도.** `common`, `uncommon`, `rare`, `epic`.

**횃불 입자.** `none`, `flame`, `colored`. `colored`는 `particleColor`를 사용합니다.

**도구 종류.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**방어구 슬롯.** `head` 또는 `helmet`, `chest` 또는 `chestplate`, `legs` 또는 `leggings`, `feet` 또는 `boots`.

**색조.** `biome`, `none`, 또는 여섯 자리 16진수 색상. 정의 안의 모든 색상은 16진수이며, 앞의 `#`는 있어도 없어도 됩니다.

**아이템 선택자.** 목록이 아이템 이름을 받는 곳(비활성화 또는 잠금 파일, 레시피 파일의 `inputs`, 툴팁 목록)이라면 어디서든 `"@tab:<id>"`는 그 id를 가진 크리에이티브 탭의 모든 아이템을 뜻합니다. 예를 들어 `"@tab:building_blocks"`나 `"@tab:minecraft:tools_and_utilities"`처럼 씁니다. 네임스페이스를 적지 않으면 `minecraft`로 봅니다. 알 수 없는 탭은 선택자와 알려진 탭 목록을 담은 오류를 한 번 로그에 남기며, 아무것도 선택하지 않습니다.

`behavesAs`의 **동작.** `till`, `path`, `bush`, `animals`.

`plantTypes`의 **식물 유형.** `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. 1.20.1 전용이며, 1.21.1은 이 키를 읽되 무시합니다.

**생물 군계 유형**은 표에서 "생물 군계 유형의 목록"이라고 하는 곳 어디서나 생물 군계 태그를 대신하는 단어이며, `biomeTypes`, 생물 군계의 `types`, 템플릿의 `roles`, `biomes` 섹션에서 쓰입니다. `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. 바닐라 단어는 `minecraft:is_*` 태그에, 나머지는 관례 태그에 대응하며, 1.20.1에서는 `forge:is_*`, 1.21.1에서는 `c:is_*`입니다. `minecraft:is_forest`나 `#minecraft:is_forest`처럼 풀어 쓴 태그는 그대로 받아들입니다. 대소문자는 구분하지 않으므로 1.12.2의 `FOREST`도 여전히 읽힙니다.

월드 템플릿의 `roles`에 쓰는 **역할.** 위의 생물 군계 유형 단어 중 아무거나 쓸 수 있습니다. 각각 차단으로 제거된 뒤 그 태그를 가진 생물 군계를 채울 생물 군계를 지정하므로, `"ocean": "mypack:ruby_ocean"`은 바다가 차단된 모든 곳에 루비 바다를 둡니다.

월드 템플릿의 `structures`와 `structures` 그룹 자체의 목록에 쓰는 **구조물.** 1.12.2 이름인 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, 또는 게임이나 모드가 제공하는 모든 구조물 세트(예: `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`). 1.12.2 이름은 그것이 가리키던 세트로 읽으므로, `temples`는 사막 피라미드, 정글 신전, 이글루, 늪 오두막을 합친 것입니다. 1.12.2 populate 이름도 이 버전의 월드에서 그것이 가리키는 부분으로 읽습니다. `caves`는 동굴 카버(노이즈 동굴은 `noiseCaves`), `ravines`는 협곡, `dungeons`는 몬스터 방, `lavalakes`는 용암 호수, `netherlava`는 네더의 노출된 용암 샘, `fire`는 네더의 불 덩어리, `glowstone`은 네더의 발광석, `ice`는 얼어붙은 맨 위 계층, `animals`는 청크가 만들어질 때 놓이는 동물입니다. `waterlakes`는 받아들이지만 아무 일도 하지 않으며, 이 버전에는 물 호수가 없기 때문입니다.

생물 스폰과 비율에 쓰는 **생물 종류.** `creature`, `monster`, `ambient`, `water`. 엔티티 변형의 스폰은 `water_ambient`나 `underground_water_creature`처럼 이 버전의 다른 목록도 이름으로 받습니다.

`oreTypes`의 **광석 유형.** `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, 그 밖의 광석에는 `CUSTOM`.

엔티티 변형의 `immuneTo`에 쓰는 **피해 유형.** 대소문자와 밑줄 유무에 관계없이 씁니다. 1.12.2 이름은 각각 그곳에서 다루던 것을 그대로 다룹니다. `inFire`(모닥불 포함), `onFire`(아무도 쏘지 않은 화염구 포함), `lava`, `hotFloor`, `inWall`(월드 경계 포함), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld`(`/kill` 포함), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, 생물의 타격, 라마의 침, 셜커의 탄환, 위더의 해골에 쓰는 `mob`, 플레이어의 타격에 쓰는 `player`, 침대처럼 아무도 일으키지 않은 폭발에 쓰는 `explosion`, 크리퍼나 점화된 TNT처럼 생물이나 플레이어가 일으킨 폭발에 쓰는 `explosion.player`입니다. 이 버전 자체의 피해에도 이름이 있습니다. 두 종류의 불타는 피해에 모두 쓰는 `fire`, `lightning`, `void`, `freeze`, `dryOut`, `sweetBerry`입니다. 그 외는 `minecraft:sonic_boom`이나 모드 자체의 것 같은 피해 유형 id로 읽습니다.

엔티티 변형의 `sounds`, 보관함의 `openSound`, 포털의 `sound`에 쓰는 **소리 이름.** 게임의 것이든 모드의 것이든, 팩이 `sounds`로 추가한 것이든 등록된 모든 소리 이벤트를 쓸 수 있습니다. 1.12.2 이름은 그 소리가 지금 가진 이름으로 읽으므로, `entity.endermen.scream`은 `entity.enderman.scream`을, `block.cloth.step`은 `block.wool.step`을, `entity.small_slime.squish`는 `entity.slime.squish_small`을, `record.cat`은 `music_disc.cat`을 재생합니다. 이 버전에서 없어진 앵무새의 흉내 네 가지, 즉 엔더맨, 북극곰, 늑대, 좀비 피글린의 흉내는 아무것도 재생하지 않습니다.

### 생물 군계 항목

*값 목록*

`biomeNames`, `biomeWhitelist`, `flatBedrockBiomes`의 모든 항목은 평범한 이름이거나 아래 객체 중 하나입니다.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| 형식                     | 맞는 것                                                                                     |
| ------------------------ | ------------------------------------------------------------------------------------------- |
| `"name"`                 | 친숙한 이름 또는 전체 레지스트리 이름                                                       |
| `"#tag"`                 | `#minecraft:is_ocean` 같은 생물 군계 태그에 든 생물 군계, 또는 생물 군계 유형 단어 `#ocean` |
| `{"regex": "<pattern>"}` | 전체 레지스트리 이름(예: `minecraft:ocean`)이 패턴 전체와 맞는 생물 군계                    |
| `{"and": [<entries>]}`   | 안의 항목을 모두 만족하는 생물 군계                                                         |
| `{"or": [<entries>]}`    | 안의 항목 중 하나 이상을 만족하는 생물 군계                                                 |

## 키 바인드, HUD, 클라이언트 이벤트 키

*참조*

다섯 팩 파일의 키이며, 모두 클라이언트에서 실행됩니다. 각 절의 규칙은 [키 바인드 파일](09-control-1.md#키-바인드-파일), [모드 이름 파일](09-control-1.md#모드-이름-파일), [HUD 파일](09-control-1.md#hud-파일), [클라이언트 이벤트](09-control-1.md#클라이언트-이벤트), [레시피 뷰어 파일](10-other-mods.md#레시피-뷰어-파일)에 있습니다.

### 키 바인드 키

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| 키         | 필수   | 값          | 기본값 | 역할                                                                                                                                                                                                                   |
| ---------- | ------ | ----------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | 아니요 | 문자열 목록 | 없음   | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션                                                                                                                                                                     |
| `key`      | 예     | 키 이름     | 없음   | 눌리는 키, 예: `key.keyboard.g` 또는 `key.mouse.left`                                                                                                                                                                  |
| `name`     | 예     | 텍스트      | 없음   | 조작 설정 화면의 이름표이며, 언어 키는 번역됩니다                                                                                                                                                                      |
| `category` | 아니요 | 텍스트      | `RDPL` | 조작 설정 화면의 그룹                                                                                                                                                                                                  |
| `runs`     | 아니요 | 텍스트      | 없음   | 누르면 그 플레이어를 대상으로 시작됩니다                                                                                                                                                                               |
| `cooldown` | 아니요 | 정수, 틱    | `0`    | 두 번 누르는 사이의 최소 시간                                                                                                                                                                                          |
| `command`  | 아니요 | 소문자 이름 | 없음   | 같은 동작을 실행하는 팩 명령어입니다. 함수인 `runs`가 필요하며, `/reload` 또는 재시작 뒤에 나타납니다                                                                                                                  |
| `when`     | 아니요 | 객체        | 없음   | 클라이언트가 검사할 수 있는 조건입니다. 조건이 충족되지 않는 동안 누르기는 아무것도 보내지 않습니다. 서버만 검사할 수 있는 키가 있으면 파일 전체를 무시합니다. 카드의 [시점](08-game-modes.md#시점)과 같은 키를 씁니다 |

다시 불러오기는 바뀐 키나 카테고리를 적용하고, 플레이어가 다시 지정한 키는 유지합니다. 새 키 바인드나 이름이 바뀐 키 바인드는 재시작이 필요합니다. 삭제되거나 이름이 바뀐 키 바인드는 게임을 재시작할 때까지 조작 화면에 남아 아무 동작도 하지 않으며, 로그에 이를 한 번 알립니다.

### 모드 이름 키

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| 키            | 필수       | 값          | 기본값 | 역할                                                           |
| ------------- | ---------- | ----------- | ------ | -------------------------------------------------------------- |
| `requires`    | 아니요     | 문자열 목록 | 없음   | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션             |
| `mod`         | 예         | 모드 id     | 없음   | 이름을 바꿀 로드된 모드입니다. 로드되지 않은 모드는 무시됩니다 |
| `name`        | 둘 중 하나 | 텍스트      | 없음   | 모드 목록과 JEI, HWYLA 툴팁 줄의 새 이름                       |
| `description` | 둘 중 하나 | 텍스트      | 없음   | 모드 목록의 새 설명                                            |

### HUD 키

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| 위치 | 키                                    | 값                                                                                                 | 기본값               | 역할                                                                                                                   |
| ---- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| 파일 | `requires`                            | 문자열 목록                                                                                        | 없음                 | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션                                                                     |
| 파일 | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | 줄이 놓이는 위치                                                                                                       |
| 파일 | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | 기준점에서 줄을 옮기는 픽셀 값                                                                                         |
| 파일 | `show`                                | 객체                                                                                               | 항상                 | 줄이 보이는 조건                                                                                                       |
| 파일 | `parts`                               | 목록                                                                                               | 없음                 | 왼쪽에서 오른쪽으로 그리는 부품                                                                                        |
| show | `synced`                              | 동기화 값 이름                                                                                     | 없음                 | 아래 키가 검사하는 동기화 값                                                                                           |
| show | `is`, `isNot`                         | 텍스트, 숫자 또는 `true`/`false`                                                                   | 없음                 | 같음, 같지 않음                                                                                                        |
| show | `atLeast`, `atMost`, `above`, `below` | 숫자                                                                                               | 없음                 | 숫자 범위이며, `above`와 `below`는 같은 값을 포함하지 않습니다                                                         |
| show | `set`                                 | 불리언                                                                                             | `true`               | `false`는 값이 설정되지 않은 동안에만 보입니다                                                                         |
| show | `data`                                | 검사 하나 또는 목록                                                                                | 없음                 | 동기화 데이터와 같은 검사                                                                                              |
| show | `stage`, `notStage`                   | 스테이지 이름 또는 목록                                                                            | 없음                 | `stage`는 나열한 스테이지를 모두 가질 때 보이고, `notStage`는 하나라도 가지면 숨습니다                                 |
| show | `holds`                               | 아이템 id, `#` 태그 또는 `*`                                                                       | 없음                 | 주 손 또는 보조 손에 맞는 아이템을 든 동안 보입니다                                                                    |
| show | `screen`                              | `none`, `any` 또는 화면 클래스 이름                                                                | `any`                | 화면이 열려 있는지에 따른 조건                                                                                         |
| show | `when`                                | 객체                                                                                               | 없음                 | 카드의 [시점](08-game-modes.md#시점) 키 중 클라이언트가 검사할 수 있는 것입니다. 서버 전용 키는 로그에 남고 무시됩니다 |
| 부품 | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | 없음                 | 그릴 부품                                                                                                              |
| 부품 | `script`, `scriptFile`                | JavaScript 또는 `scripts/` 아래의 경로                                                             | 없음                 | `script` 부품이 실행하는 것입니다. [HUD 스크립트](09-control-1.md#hud-스크립트)를 보세요                               |
| 부품 | `text`                                | `{name}`이 있는 텍스트                                                                             | 빈 값                | 텍스트 부품의 글                                                                                                       |
| 부품 | `texture`                             | `namespace:path`                                                                                   | 없음                 | icon 또는 rectangle의 그림                                                                                             |
| 부품 | `item`                                | 아이템 id                                                                                          | 없음                 | 아이템 부품의 아이템                                                                                                   |
| 부품 | `value`, `max`                        | 숫자 또는 `{name}`                                                                                 | `0`, `100`           | 막대의 채움, `max` 기준                                                                                                |
| 부품 | `color`                               | 16진수 색상                                                                                        | `#FFFFFF`            | 막대 채움, 사각형 또는 선의 색                                                                                         |
| 부품 | `back`                                | 16진수 색상                                                                                        | `#000000`            | 막대의 배경                                                                                                            |
| 부품 | `from`, `to`                          | 그라데이션용 16진수 색상                                                                           | `#FFFFFF`, `#000000` | 그라데이션의 시작과 끝                                                                                                 |
| 부품 | `to`                                  | 선용 `[x, y]`                                                                                      | 없음                 | 선의 끝점, 부품 기준                                                                                                   |
| 부품 | `direction`                           | `vertical` 또는 `horizontal`                                                                       | `vertical`           | 그라데이션이 진행되는 방향                                                                                             |
| 부품 | `width`, `height`                     | 픽셀 정수                                                                                          | 종류별               | 부품의 크기                                                                                                            |
| 부품 | `x`, `y`, `alpha`                     | 픽셀 정수; 0부터 1                                                                                 | `0`, `1`             | 미세 이동과 투명도                                                                                                     |

부품은 다음 내장 이름을 동기화 값처럼 읽습니다: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight`(소지 무게), `weight_max`, `season`(텍스트), `day`, `hunger`. 같은 이름의 동기화 값은 보이지 않으며, `show`의 `synced`와 `data` 검사는 내장 값을 보지 않습니다.

### 클라이언트 이벤트 키

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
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
| `sound`      | 아니요                  | 소리 이벤트 id                                                                                                                                         | 없음      | UI 카테고리로, 위치 없이 재생할 소리                                 |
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
| `bus`        | 아니요                  | `forge`                                                                                                                                                | `forge`   | 클래스의 버스이며, `client_event`에서만 씁니다. `forge`만 받습니다   |
| `subclasses` | 아니요                  | 불리언                                                                                                                                                 | `false`   | `class`를 상속한 클래스에도 실행합니다                               |
| `priority`   | 아니요                  | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`     | 리스너가 버스에서 놓이는 위치입니다. `client_event`에서만 씁니다     |

클라이언트가 검사할 수 없는 `when` 키는 항목을 거부합니다. 해당하는 키는 `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, 그리고 점수와 행운 키입니다. `script`가 있는 `when`도 거부됩니다. `hud_draw`는 여기서 종류가 아니라 `script` 타입 HUD 파일 부품이며, `screen_close`는 로드할 때 거부됩니다. 스크립트: [클라이언트 이벤트](09-control-1.md#클라이언트-이벤트).

### 뷰어 키

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| 키               | 필수   | 값                                                              | 기본값  | 역할                                                                                                                                                                                                                                                          |
| ---------------- | ------ | --------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | 아니요 | 문자열 목록                                                     | 없음    | 있어야 하는 모드, 네임스페이스 또는 `config:` 옵션                                                                                                                                                                                                            |
| `info`           | 아니요 | `items`와 `text`를 가진 객체의 목록                             | 없음    | 나열한 아이템의 JEI 설명 페이지입니다. `text`는 언어 키입니다. `items`에는 `*`를 쓸 수 없습니다                                                                                                                                                               |
| `hide_recipes`   | 아니요 | 레시피 선택자, 그리고 JEI 카테고리 id인 `types`와 `anyCategory` | 없음    | 선택자가 고른 제작 레시피와 `types`의 모든 카테고리를 숨깁니다. `anyCategory`: `true`이면 `inputs`와 `outputs`를 모든 JEI 카테고리의 레시피에 적용하되 아이템 스택으로만 판단합니다. `names`, `regex`, `namespaces`, `groups`는 여전히 제작 레시피만 고릅니다 |
| `anyCategory`    | 아니요 | `true` 또는 `false`, `hide_recipes` 안에서                      | `false` | `hide_recipes`를 보세요                                                                                                                                                                                                                                       |
| `add_items`      | 아니요 | 아이템 id의 목록, `{nbt}` 허용                                  | 없음    | JEI 아이템 목록에 더할 아이템 스택. 사용자 지정 데이터만 다른 것은 `subtypes`가 필요                                                                                                                                                                          |
| `hide_items`     | 아니요 | 블록 및 아이템 이름의 목록, `#tag`와 `*` 허용                   | 없음    | JEI 아이템 목록에서 숨길 아이템입니다. `*`는 모든 아이템입니다                                                                                                                                                                                                |
| `withPlacedForm` | 아니요 | `true` 또는 `false`                                             | `false` | `true`이면 `hide_items`의 각 아이템에 대해, 그 아이템이 놓일 때의 형태인 아이템도 함께 숨깁니다                                                                                                                                                               |
| `hide_fluids`    | 아니요 | 유체 id의 목록                                                  | 없음    | JEI 재료 목록에서 숨길 유체                                                                                                                                                                                                                                   |
| `subtypes`       | 아니요 | 객체, 아이템 id에서 사용자 지정 데이터 키 목록으로              | 없음    | 아이템 스택을 서로 다른 항목으로 구별하는 사용자 지정 데이터 키                                                                                                                                                                                               |
| `catalysts`      | 아니요 | `category`와 `items`를 가진 객체의 목록                         | 없음    | JEI 카테고리의 촉매로 보일 아이템                                                                                                                                                                                                                             |
| `groups`         | 아니요 | 객체의 목록                                                     | 없음    | JEI에서는 지원하지 않음: 로그에 한 번 남고 표시되지 않음                                                                                                                                                                                                      |
| `drops`          | 아니요 | `true` 또는 `false`                                             | `false` | `true`이면 `mob_drops`나 `block_drops` 파일이 주는 각 아이템에 JEI 설명 페이지를 더해, 어디서 떨어지는지 나열합니다. 전용 서버의 플레이어는 클라이언트 자신의 팩에서 오는 페이지를 봅니다                                                                     |
| `categories`     | 아니요 | 카테고리 객체 목록                                              | 없음    | 자신의 JEI 카테고리를 추가합니다. 아래를 보세요                                                                                                                                                                                                               |

자신만의 카테고리:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| 위치     | 키          | 필수   | 값                    | 기본값 | 역할                                                                                                                         |
| -------- | ----------- | ------ | --------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------- |
| category | `id`        | 예     | 텍스트                | 없음   | 카테고리 이름을 정합니다. JEI에서는 `resourcedatapackloader:viewer_<id>`가 됩니다. 소문자, 숫자, `/`, `.`, `_`, `-`만 씁니다 |
| category | `title`     | 아니요 | 언어 키 또는 텍스트   | id     | 탭의 제목입니다                                                                                                              |
| category | `icon`      | 아니요 | 아이템 id             | 없음   | 탭의 그림입니다                                                                                                              |
| category | `rows`      | 예     | 행 객체 목록          | 없음   | 행마다 레시피 하나입니다                                                                                                     |
| category | `catalysts` | 아니요 | 아이템 id 목록        | 없음   | 카테고리의 촉매로 보이는 아이템입니다                                                                                        |
| row      | `inputs`    | 예     | 1에서 9개의 아이템 id | 없음   | 들어가는 것입니다                                                                                                            |
| row      | `outputs`   | 예     | 1에서 9개의 아이템 id | 없음   | 나오는 것입니다                                                                                                              |
| row      | `text`      | 아니요 | 언어 키 또는 텍스트   | 없음   | 레시피와 함께 보이는 한 줄입니다                                                                                             |

`id`가 없거나 쓸 수 있는 행이 없는 카테고리는 건너뜁니다. `inputs`나 `outputs`가 없거나 둘 중 하나가 9개를 넘는 행도 건너뜁니다. 이유는 로그에 남습니다. JEI에는 팩이 가진 세계 내 변환 종류마다 카테고리도 추가됩니다: `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion`, `resourcedatapackloader:piston`이며, 뷰어 파일은 필요 없습니다. `when`이나 스크립트가 있는 변환은 조건부로 표시됩니다.

## 폴더 목록

*참조*

모든 폴더의 전체 경로와 그것을 설명하는 섹션으로의 링크는 [파일 위치](01-getting-started.md#파일-위치)에 있습니다.

## 명령어

*참조*

### 직접 만드는 명령어

*명령어*

`/rdpl`은 내 컴퓨터에서 실행되며 권한이 필요 없습니다. 건드리는 모든 것이 내 것이기 때문입니다. 리로드는 내가 가진 폴더를 다시 훑고 내 리소스를 새로 고칩니다. 서버에는 닿지 않으므로, 서버의 복사본은 `/rdplserver reload`로 리로드합니다. 싱글플레이에서는 둘이 같은 컴퓨터이므로, `/rdpl reload`는 내 [속성 재정의](03-blocks-and-items-2.md#속성-재정의)를 다시 적용하고 팀을 다시 편성하는 명령이기도 합니다.

| 명령어                                                                                                     | 레벨      | 설명                                                                                                                                                                                |
| ---------------------------------------------------------------------------------------------------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | 없음      | 로드된 모든 팩과 그 우선순위, 담고 있는 것입니다. 팩을 클릭하면 그 안의 파일을 찾아볼 수 있습니다                                                                                   |
| `/rdpl which <namespace:path>`                                                                             | 없음      | 주어진 파일을 제공하는 팩과, 그 팩이 가리는 팩입니다                                                                                                                                |
| `/rdpl reload`                                                                                             | 없음      | 폴더를 다시 훑고 모든 것을 리로드하며, 게임 자체의 리소스 리로드도 포함합니다                                                                                                       |
| `/rdpl reload <group>`                                                                                     | 없음      | 한 종류만 리로드합니다. `textures`, `models`, `languages`, `sounds`, `shaders` 중 하나입니다                                                                                        |
| `/rdpl unused`                                                                                             | 없음      | 팩 안에서 아직 아무도 요청하지 않은 파일로, 대개 경로의 오타입니다                                                                                                                  |
| `/rdpl config unused`                                                                                      | 없음      | 설치된 어떤 팩도 더는 정의하지 않는 `rdploader/config`의 옵션 파일입니다                                                                                                            |
| `/rdpl config prune`                                                                                       | 없음      | 그 파일을 삭제합니다                                                                                                                                                                |
| `/rdpl pixelmap <namespace:path>`                                                                          | 없음      | [픽셀 맵](03-blocks-and-items-1.md#픽셀-맵으로-작성한-텍스처)이 글자 하나하나까지 어떻게 나왔는지입니다                                                                             |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | 없음      | 생성될 수 있는 모든 생물 군계와 그 id입니다. `all`은 아무것도 생성할 수 없는 것도 포함합니다                                                                                        |
| `/rdpl biome here`                                                                                         | 없음      | 내가 서 있는 생물 군계의 이름, id, 번호입니다                                                                                                                                       |
| `/rdpl biome find <name>`                                                                                  | 서버의 것 | 연결됩니다. 말 그대로 `/rdplserver`에 넘겨져 그쪽이 판단하므로 아래 표를 참고하세요                                                                                                 |
| `/rdpl dumpregistry`                                                                                       | 서버의 것 | 연결됨. 모든 블록과 아이템 ID를 블록 상태와 기본 컴포넌트와 함께 서버 폴더의 `rdpl-registry.txt`에 기록합니다                                                                       |
| `/rdpl team`                                                                                               | 없음      | 팩이 내세운 편들과 각각의 색, 자신이 속한 편, 각 편의 리더                                                                                                                          |
| `/rdpl team join [name]`                                                                                   | 없음      | 편에 참가합니다. 팩이 열어 둔 편만 제시되며, 몹으로 이루어진 편에는 걸어 들어갈 수 없습니다. 이름을 생략하면 `balance`로 플레이어를 받는 편 중 플레이어가 가장 적은 편에 배정됩니다 |
| `/rdpl team leave`                                                                                         | 없음      | 속한 편에서 나갑니다                                                                                                                                                                |
| `/rdpl team vote <player>`                                                                                 | 없음      | 팩이 투표로 리더를 정하는 경우 자신이 속한 편의 리더에게 투표합니다. 동률이면 리더가 없게 됩니다                                                                                    |
| `/rdpl team claim`                                                                                         | 없음      | 팩이 리더 자리를 요청할 수 있게 허용하고 편에 리더가 없는 경우 자신이 속한 편의 리더를 맡습니다                                                                                     |
| `/rdpl team members [side]`                                                                                | 서버의 것 | 연결됩니다. 각 편에 있는 플레이어, 또는 지정한 편의 플레이어입니다                                                                                                                  |
| `/rdpl round end`                                                                                          | 서버 설정 | 연결됨. 진행 중인 라운드를 보통의 종료 절차로 끝내고 `round_end`를 발동합니다. 운영자용입니다                                                                                       |
| `/rdpl round scores`                                                                                       | 서버의 것 | 연결됩니다. 이번 라운드에서 각 편의 점수입니다                                                                                                                                      |
| `/rdpl intro [player] [now]`                                                                               | 서버의 것 | 연결됩니다. 다음 접속 때 소개를 다시 재생하며, `now`를 붙이면 바로 재생합니다. 다른 플레이어가 쓰려면 오퍼레이터 권한이 필요합니다                                                  |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | 서버의 것 | 연결됩니다. 말 그대로 `/rdplserver`에 넘겨져 그쪽이 판단하므로 아래 표를 참고하세요                                                                                                 |

**연결된 서버 하위 명령어와 그렇지 않은 이유.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game`은 월드, 플레이어, 라운드를 아는 것이 서버뿐이므로 서버의 것일 수밖에 없고, 그래서 `/rdpl`이 그대로 넘깁니다. 싱글플레이에서는 이 중 하나 뒤의 탭 완성이 `/rdplserver`가 제안할 것을 제안하고, 서버에서는 `goto`가 바닐라 구조물 이름을 제안합니다. 나머지인 `reload`, `list`, `which`, `unused`, `config`, `pixelmap`, `biome`은 내 팩과 내 클라이언트에 대한 자체 의미를 유지합니다. 연결된 명령어는 서버 자체의 권한 검사가 판단하므로, 클라이언트가 이를 속일 수도, 꾸며 낸 답을 들을 수도 없습니다.

**평소 편집:** F3+T는 텍스처, 모델, 언어 파일을, `/reload`는 서버의 데이터를 다시 불러옵니다. 파일을 *추가*하거나 *삭제*할 때는 폴더의 내용이 바뀌므로 `/rdpl reload`를 사용하세요.

### 서버 명령어

*명령어*

전용 서버에서 `/rdplserver`는 서버 자체의 폴더 복사본에 대해 같은 일을 합니다. 레벨 열은 실행하는 쪽에 필요한 권한 레벨입니다. `3`은 오퍼레이터, `2`는 명령 블록도 허용, `0`은 모든 플레이어이며, `4`는 오퍼레이터보다 높아 아무에게도 닿지 않습니다.

#### 팩과 파일

*서버 명령어*

| 명령어                                  | 레벨 | 설명                                                                                                                          |
| --------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3    | 서버의 폴더를 다시 훑고 모든 것을 리로드한 뒤, 팀과 목표를 다시 편성합니다                                                    |
| `/rdplserver list`                      | 3    | 서버가 로드한 모든 팩과 그 우선순위, 담고 있는 것입니다                                                                       |
| `/rdplserver which <namespace:path>`    | 3    | 주어진 파일을 제공하는 팩과, 그 팩이 가리는 팩입니다                                                                          |
| `/rdplserver unused`                    | 3    | 서버의 팩 안에서 아직 아무도 요청하지 않은 파일입니다                                                                         |
| `/rdplserver config unused`             | 3    | 설치된 어떤 팩도 더는 정의하지 않는 `rdploader/config`의 옵션 파일입니다                                                      |
| `/rdplserver config prune`              | 3    | 그 파일을 삭제합니다                                                                                                          |
| `/rdplserver dumpregistry`              | 3    | 모든 블록과 아이템 ID를 블록 상태와 기본 컴포넌트와 함께 서버 폴더의 `rdpl-registry.txt`에 기록하고 경로와 개수를 알려 줍니다 |
| `/rdplserver pixelmap <namespace:path>` | 3    | 픽셀 맵이 어떻게 나왔는지입니다                                                                                               |

`/rdplserver reload`는 이제 스폰 잠금과 레시피 잠금도 다시 불러옵니다.

#### 월드와 생성

*서버 명령어*

| 명령어                                    | 레벨 | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ---- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3    | 차단된 광석 생성의 모드별, 유형별 누계입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver generators`                  | 3    | 차단된 월드 생성기의 모드별, 유형별 누계입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome list [all]`            | 3    | 서버에서 생성될 수 있는 모든 생물 군계의 번호, id, 이름입니다. `all`은 아무것도 생성할 수 없는 것도 포함합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver biome`                       | 3    | 내가 서 있는 생물 군계와 팩이 그것을 어떻게 다루는지입니다. id, 번호, 이름, `blockBiomes`가 `true`인지, 어느 월드 템플릿이 활성인지, 그리고 지면, 그 아래 블록, y 40의 돌입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome here [player]`         | 3    | 나 또는 지정한 플레이어가 서 있는 생물 군계의 이름, id, 번호입니다. 콘솔은 플레이어를 지정합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome find <name>`           | 3    | 해당 id 또는 표시 이름과 일치하는 생물 군계가 생성되는 6400블록 이내의 가장 가까운 곳으로, 그 좌표와 실행한 곳으로부터의 거리입니다. 그렇게 가까운 곳이 없거나 이름이 어떤 생물 군계와도 일치하지 않으면 그렇게 알려 줍니다. `/rdpl biome find`가 여기로 전달합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver dimensions`                  | 3    | 팩이 추가한 것을 포함한 모든 차원입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver vein <entry> [radius]`       | 3    | `vein` 형태의 월드젠 항목이 실행한 곳에서 그 청크 수(1~64, 기본 8) 이내에 광맥을 시드하는 곳을, 그 청크가 아직 존재하는지와 관계없이 가까운 순으로 보여 줍니다. `/rdpl vein`이 여기로 전달합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3    | 기점이나 묘목 자리의 자라는 나무, 또는 그 나무가 놓은 블록 어디에서든 나무를 보여 줍니다. `grow`가 없으면 규칙이나 묘목, 고른 모양과 그 회전 및 뒤집기, 전체 중 지금까지 밟은 단계, 최종 모양의 높이와 너비, 페이즈, 방식(확률 또는 시간), 다음 단계까지의 진행도, 나이, 마지막으로 자라지 못한 이유, 소유한 블록 수와 잃은 블록 수, 줄기에서 떨어진 원목 수(온전하면 0)를 출력합니다. 쓰러진 나무는 아직 떨어뜨려야 할 나뭇잎 수를 알려 줍니다. 그곳에 나무가 없으면 `no tree at x y z`라고 합니다. `grow n`(기본 1, 최대 64)은 묘목 단계를 먼저 포함해 n단계를 한꺼번에 자라게 하며, 확률, 빛, 조건 검사는 하지 않습니다. 다만 자리 검사는 합니다. `trees`가 있고 아직 나무가 없는 묘목에서는 첫 `grow`가 나무를 시작합니다 |

#### 게이트 명령어

*서버 명령어*

| 명령어                                    | 레벨 | 설명                                                |
| ----------------------------------------- | ---- | --------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3    | 모든 게이트와 그 차원, 범위, 열려 있는지 여부입니다 |
| `/rdplserver gate check <player>`         | 3    | 플레이어가 통과한 게이트입니다                      |
| `/rdplserver gate grant <player> <gate>`  | 3    | 플레이어에게 게이트를 엽니다                        |
| `/rdplserver gate revoke <player> <gate>` | 3    | 다시 닫습니다                                       |

#### 동기화 데이터 명령어

*서버 명령어*

`<target>`은 `world` 또는 플레이어입니다. 플레이어는 이름이나 한 명을 고르는 선택자로 지정합니다. `<name>`은 값의 이름입니다. 각 명령어는 채팅으로 답하며, 규칙이 거부한 값을 설정하면 채팅과 로그에 그 사실을 남깁니다.

| 명령어                                                | 수준 | 설명                                                                                                                                                                                   |
| ----------------------------------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2    | 선언된 유형으로 값을 설정합니다. 텍스트에는 공백을 넣을 수 있습니다                                                                                                                    |
| `/rdplserver data set <target> <name> <type> <value>` | 2    | 유형(`text`, `number`, `bool`)을 함께 적어 값을 설정합니다. 파일이 없는 이름에는 유형이 필요하고, 파일이 있는 이름은 그 파일의 유형을 씁니다. `bool`은 `true`, `false`, `1`, `0`입니다 |
| `/rdplserver data add <target> <name> <amount>`       | 2    | 숫자 값에 수를 더합니다. 기본값이나 0에서 시작합니다. 숫자가 아닌 값은 거부됩니다                                                                                                      |
| `/rdplserver data remove <target> <name>`             | 2    | 값을 지우므로 기본값이나 아무것도 다시 나타납니다                                                                                                                                      |
| `/rdplserver data get <target> <name>`                | 2    | 읽었을 때 나오는 값을 알려 줍니다. 플레이어는 자신의 값, 그다음 월드 값, 그다음 기본값이고, 월드는 월드 값, 그다음 기본값입니다                                                        |
| `/rdplserver data list [target]`                      | 2    | 대상에 설정된 값을 나열하며, 대상을 빼면 월드입니다. 기본값은 나열하지 않습니다                                                                                                        |
| `/rdplserver data team <team> set <name> <value>`     | 2    | 팀에 선언된 값을, 선언할 때의 유형으로 설정합니다. 존재하지 않는 팀이면 거부합니다                                                                                                     |

#### 포트웨이 명령어

*서버 명령어*

| 명령어                                                        | 레벨 | 설명                                                                                                                        |
| ------------------------------------------------------------- | ---- | --------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2    | 플레이어의 목록에 있는 지점                                                                                                 |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2    | 그 위치의 포트웨이를 플레이어의 목록에 추가합니다. 차원을 생략하면 실행한 쪽의 차원입니다                                   |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2    | 플레이어의 목록에서 지점 하나를 지웁니다                                                                                    |
| `/rdplserver portway forget <player> all`                     | 2    | 플레이어의 목록을 비웁니다                                                                                                  |
| `/rdplserver portway forget <player> network <name>`          | 2    | 한 네트워크의 지점을 지웁니다                                                                                               |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2    | 플레이어를 그 위치의 포트웨이로 보냅니다. 데려가기, 소리, 파티클, 도착 카드는 적용되고 게이트, 비용, 대기 시간은 무시됩니다 |
| `/rdplserver portway cooldown <player> <seconds>`             | 2    | 플레이어가 다음 이동까지 기다려야 하는 시간을 정합니다. `0`이면 지웁니다                                                    |

#### 사전 생성 명령어

*서버 명령어*

| 명령어                        | 레벨 | 설명                                                                                                                 |
| ----------------------------- | ---- | -------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3    | 실행한 곳에서 그 청크 수 이내의 모든 청크를 만듭니다. [사전 생성](07-generating-the-world.md#사전-생성)을 참고하세요 |
| `/rdplserver pregen status`   | 3    | 실행이 얼마나 진행되었는지입니다                                                                                     |
| `/rdplserver pregen stop`     | 3    | 실행을 끝냅니다                                                                                                      |

#### 플레이어, 팀, 라운드

*서버 명령어*

| 명령어                                                                                   | 레벨 | 설명                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------- | ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0    | 다음 접속 때 월드 소개를 다시 재생하게 하며, `now`를 붙이면 스크립트 호출 `rdpl.playIntro()`와 같이 즉시 재생합니다. 플레이어를 생략하면 자기 자신이며, 어떤 플레이어든 실행할 수 있습니다. 다른 플레이어를 지정하려면 레벨 3이 필요합니다. `now`는 바닐라 클라이언트의 플레이어, 이미 소개를 읽고 있는 플레이어, 그들을 위한 페이지가 없는 플레이어에게는 아무 일도 하지 않습니다. 어떤 팩에도 소개가 없으면 거부됩니다 |
| `/rdplserver sneak [on\|off]`                                                            | 0    | 자신에 대해 웅크리기 성장을 끄거나 켭니다. 환경에 `growth.sneak.toggle`이 있는 곳에서만 되며(단어 없이 실행하면 상태는 바뀌지 않습니다), 그 밖의 곳에서는 효과가 꺼져 있다고만 알려 줍니다. 누구나 실행할 수 있습니다                                                                                                                                                                                                    |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0    | 팩이 편성한 진영과 그 진영에 들어가고 나가는 방법으로, 팩이 진영을 편성하는 동안에만 제공됩니다. [팀](08-game-modes.md#팀)을 참고하세요                                                                                                                                                                                                                                                                                  |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0    | 팩이 로비에 붙잡아 둔 라운드를 시작하고, 진행 중인 라운드를 초기화하거나 그렇게 할지 투표를 부르고, 투표에 참여합니다. 팩의 점수 계산이 허용하는 범위에서이며 시작은 플레이어만 할 수 있습니다. 팩이 점수를 기록하는 동안에만 플레이어에게 제공됩니다. [점수 계산](08-game-modes.md#점수-계산)을 참고하세요                                                                                                              |
| `/rdplserver card <rule> [players]`                                                      | 2    | 지정한 플레이어 또는 본인에게 id나 파일 이름으로 [카드 규칙](08-game-modes.md#카드)을 보여 줍니다. `when`, `repeat`, `cooldown`은 건너뜁니다                                                                                                                                                                                                                                                                             |
| `/rdplserver card <rule> [players] key=value...`                                         | 2    | 위의 명령과 같으며, 지정한 각 `key=value`가 카드 제목과 줄의 `{key}`를 바꿉니다. `=`가 없는 단어는 앞선 쌍의 값에 속합니다                                                                                                                                                                                                                                                                                               |
| `/rdplserver talk <number>`                                                              | 0    | 열려 있는 대화에서 번호로 선택지를 고릅니다. 바닐라 클라이언트의 클릭 가능한 선택지가 이것을 실행합니다. [대화](08-game-modes.md#대화)                                                                                                                                                                                                                                                                                   |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2    | 지정한 플레이어에게, 지정한 엔티티를 대화 상대로 삼아 대화를 엽니다. 대화는 ID나 파일 이름으로 지정합니다. 대화 상대는 같은 월드에서 8블록 이내에 있어야 합니다. [대화](08-game-modes.md#대화)                                                                                                                                                                                                                           |
| `/rdplserver raid <습격> [플레이어 또는 x y z]`                                          | 3    | 지정한 [습격](08-game-modes.md#습격)을 플레이어 위치, 좌표, 둘 다 없으면 자신의 위치에서 마을 없이 시작합니다. `reach` 안에서 다른 습격이 진행 중이면 거부됩니다                                                                                                                                                                                                                                                         |
| `/rdplserver raid <습격> base [플레이어]`                                                | 3    | 지정한 [습격](08-game-modes.md#습격)을 플레이어의 기지, 또는 플레이어를 지정하지 않으면 자신의 기지에서 시작합니다. [기지와 플레이어 습격](08-game-modes.md#기지와-플레이어-습격)에 설명된 대로, 조건에 맞는 기지가 없거나 그 플레이어의 기지에서 이미 습격이 진행 중이면 거부됩니다                                                                                                                                     |
| `/rdplserver raid <습격> player <플레이어>`                                              | 3    | 지정한 [습격](08-game-modes.md#습격)을 그 플레이어가 어디에 있든 그 플레이어에게 시작합니다. 그 플레이어에 대해 습격이 이미 진행 중이면 거부됩니다                                                                                                                                                                                                                                                                       |
| `/rdplserver season <dimension> [name]`                                                  | 2    | 그 차원의 현재 [계절](06-the-world.md#계절)을 날짜와 한 해 안의 위치와 함께 보여 줍니다. 이름을 붙이면 차원의 시계를 그 계절의 첫째 날로 옮깁니다. `ownDay`인 차원은 자기 날짜 수만 바뀌고, `worldTime`인 차원은 오버월드의 날짜 수를 옮기므로 그 시계를 쓰는 모든 차원이 함께 옮겨지며, `totalTime`인 차원은 그 시계를 옮길 수 없으므로 거부됩니다                                                                      |
| `/rdplserver team members [side]`                                                        | 0    | 각 편의 플레이어, 또는 지정한 편의 플레이어를 그 편의 색으로 보여 줍니다. 아무도 없는 편은 그렇다고 알립니다                                                                                                                                                                                                                                                                                                             |
| `/rdplserver round scores`                                                               | 0    | 이번 라운드의 각 편 점수를 편마다 그 편의 색으로 한 줄씩 적으며, 라운드의 모든 점수 목표를 나열합니다                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver locks [player]`                                                             | 3    | 플레이어에게 열린 [아이템 잠금](04-crafting-loot-and-trade.md#아이템-잠금) 그룹과, [레시피 잠금](04-crafting-loot-and-trade.md#레시피-잠금)이 그 플레이어에게서 막는 레시피 수(이름순 처음 열 개)를 보여 줍니다. 잠금이 정의되어 있지 않으면 그렇다고 알립니다                                                                                                                                                           |
| `/rdplserver weight [player]`                                                            | 3    | 플레이어가 지닌 무게, 한도, 등급, 이동 속도를 보여 주며, 아이템 무게가 꺼져 있으면 그렇다고 알립니다                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver weight held`                                                                | 3    | 주 손의 아이템 무게를 보여 줍니다: 개당 무게, 스택 전체 무게, 그리고 내용물을 세는 용기라면 용기 자체만의 무게                                                                                                                                                                                                                                                                                                           |
| `/rdplserver scriptdata list world`                                                      | 3    | 세계의 [스크립트 데이터](09-control-1.md#스크립팅) 키 목록을 보여 줍니다. 비어 있으면 그렇다고 알립니다                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver scriptdata list player <player>`                                            | 3    | 접속 중인 그 플레이어의 스크립트 데이터 키 목록을 보여 줍니다                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver scriptdata list team <team>`                                                | 3    | 그 팀의 스크립트 데이터 키 목록을 보여 줍니다. 팀은 팩이 정의한 팀이어야 합니다                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3    | 키 하나의 값을 보여 줍니다. 텍스트, 숫자, 또는 true나 false입니다. 키가 설정되어 있지 않으면 거부됩니다                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3    | 키 하나를 지웁니다. 키가 설정되어 있지 않으면 거부됩니다                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3    | 그 범위의 모든 키를 지웁니다                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver diet <player> [get]`                                                        | 3    | 플레이어의 식단 기억에 있는 서로 다른 음식 수와, 지금까지 먹은 음식의 수를 출력합니다. 어떤 팩도 [식단](04-crafting-loot-and-trade.md#음식-다양성)을 정의하지 않으면 거부합니다                                                                                                                                                                                                                                          |
| `/rdplserver diet <player> reset`                                                        | 3    | 플레이어가 먹은 음식을 시작 상태로 지운 뒤 새 수를 출력합니다                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver hearts <player> [get]`                                                      | 3    | 플레이어의 현재 하트와 최대 체력을 출력합니다                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver hearts <player> reset`                                                      | 3    | 라운드 초기화와 같은 방식으로 플레이어의 하트 카운터를 시작 하트로 되돌립니다. 손실 카운터는 남고 나머지는 지워집니다. 그다음 새 하트를 출력합니다                                                                                                                                                                                                                                                                       |
| `/rdplserver exposure <player> [get]`                                                    | 3    | 각 [노출](05-creatures-and-hazards.md#노출)을 플레이어의 현재 레벨과 최고 레벨과 함께 출력합니다. 어떤 팩도 노출을 정의하지 않으면 거부합니다                                                                                                                                                                                                                                                                            |
| `/rdplserver exposure <player> reset`                                                    | 3    | 플레이어의 모든 노출 레벨과 피해 타이머를 지웁니다. 아직 노출 원인 위에 서 있는 플레이어는 다음 스캔에서 레벨을 다시 얻습니다                                                                                                                                                                                                                                                                                            |
| `/rdplserver schedule list`                                                              | 3    | 각 [스케줄](05-creatures-and-hazards.md#예약-실행)을 id, 실행할 함수, 다음 실행 시점과 함께 나열합니다. 시점은 몇 틱 뒤인지로 나오며, `at` 스케줄이면 그 뒤로 매일, 한 번만 실행되고 이미 끝난 스케줄이면 다시는 실행되지 않음으로 나옵니다. id는 파일의 `id`이며, 없으면 파일 이름입니다                                                                                                                                |
| `/rdplserver schedule run <id>`                                                          | 3    | 그 스케줄의 함수를 조건과 상관없이 서버로서 지금 실행하며, 타이머는 그대로 둡니다                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver portal list <player>`                                                       | 2    | 플레이어가 차원마다 기억하는 포털과, 플레이어가 불을 붙인 로드된 차원들의 포털을 보여 줍니다                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2    | 플레이어가 그 차원의 기억한 포털을 잊게 합니다. 인수가 없거나 `all`이면 모든 차원의 포털을 잊게 하여, 다음 이동 때 처음부터 찾거나 새로 만듭니다. 플레이어는 접속 중이어야 합니다                                                                                                                                                                                                                                        |
| `/rdplserver portway global list`                                                        | 2    | 모든 플레이어가 아는 정거장, 즉 `global`이 설정된 포트웨이입니다                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2    | 공유 전역 목록에서 정거장 하나를 지웁니다. 위치 대신 `all`과 `network <name>`을 쓸 수 있습니다                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver portway team <name> list`                                                   | 2    | 팀이 공유하는 정류장입니다                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver environment [<dimension> <name>]`                                           | 2    | 차원을 그 [환경](06-the-world.md#환경) 중 하나로 바꾸거나, `default`로 차원 고유의 모습으로 되돌립니다. 인수 없이 쓰면 환경이 있는 차원과 각 차원이 지금 쓰는 환경을 보여 줍니다                                                                                                                                                                                                                                         |
| `/rdplserver reset`                                                                      | 3    | 라운드가 끝날 때와 같은 방식으로 맵을 되돌립니다. 모든 플레이어를 붙잡아 두고, 엔티티를 정리하고, 점수를 지우고, `resetRuns`를 실행하고, 플레이어를 `resetSendsTo`로 보낸 뒤 풀어 주며, [사전 생성](07-generating-the-world.md#사전-생성)의 초기화 설정에 따라 시작 인원으로 라운드를 엽니다. `/rdpl`에서는 전달되지 않습니다                                                                                            |
| `/rdplserver ownership sweep [dimension]`                                                | 3    | 저장된 청크를 모두 틱마다 하나씩 로드해, 사라진 진영 블록의 해제나 제거가 아무도 가지 않는 청크에도 미치게 합니다. 차원을 주지 않으면 모든 차원을 차례로 돌고, 그다음 각 소유자가 가진 블록 수를 다시 세며, 블록을 하나도 가지지 않은 사라진 소유자는 잊습니다. 차원을 주면 그 차원만 돌고 다시 세지 않습니다. 재시작하면 멈춘 곳부터 이어집니다                                                                         |
| `/rdplserver ownership status`                                                           | 3    | 스윕이 어디까지 진행됐는지                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver ownership cancel`                                                           | 3    | 스윕을 중단합니다                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claim`                                                                      | 0    | 서 있는 청크를 `claimWho` 설정에 따라 자신의 팀이나 자기 자신 몫으로 클레임합니다. `methods`에 `command`가 있어야 하며, 레벨은 `commandLevel`입니다                                                                                                                                                                                                                                                                      |
| `/rdplserver claim <radius>`                                                             | 0    | 자신을 중심으로 그 개수만큼 청크 반경의 정사각형 안에 있는 빈 청크를 모두 클레임합니다. 최대 `commandRadius`까지입니다. 이미 차지된 청크는 건너뛰고 응답에 세어 보여 주며, 정사각형이 한도를 넘으면 명령 전체가 거부됩니다                                                                                                                                                                                               |
| `/rdplserver claim for <team or player>`                                                 | 2    | 서 있는 청크를 다른 팀이나 플레이어 몫으로 클레임합니다. 한도, `mustTouch`, `minDistance`, `spawnRadius`는 적용하지 않습니다. 명령의 레벨과 함께 `opLevel`도 필요합니다                                                                                                                                                                                                                                                  |
| `/rdplserver unclaim`                                                                    | 0    | 서 있는 청크가 자신의 것이면 클레임을 해제합니다. 운영자는 이 방법으로 다른 소유자의 청크를 해제할 수 있습니다                                                                                                                                                                                                                                                                                                           |
| `/rdplserver unclaim <radius>`                                                           | 0    | 자신을 중심으로 그 개수만큼 청크 반경의 정사각형 안에 있는 자신의 청크를 해제합니다                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver unclaim all`                                                                | 0    | 자신의 팀 또는 자신이 가진 청크를 모두 해제합니다                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver claims`                                                                     | 0    | 자신의 클레임을 차원과 청크별로 나열합니다. 연속된 구간으로 묶고, 개수와 한도를 함께 보여 줍니다                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claims <team or player>`                                                    | 2    | 다른 소유자의 클레임을 나열합니다. `opLevel`이 필요합니다                                                                                                                                                                                                                                                                                                                                                                |

#### 장소로 이동하기

*서버 명령어*

| 명령어                              | 레벨                 | 설명                                                                                                                                                                                                                                                                                                  |
| ----------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | 팩이 해당 `locateAs` 이름으로 배치한 가장 가까운 구조물입니다                                                                                                                                                                                                                                         |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | 아직 아무도 가 보지 않은 가장 가까운 곳으로 데려가며, 가는 길의 땅은 생성하지 않고 찾습니다. 팩이 `locateAs`로 등록한 장소는 방문 여부와 관계없이 배치된 가장 가까운 곳입니다. `temple`은 흩어진 모든 피처를 뜻하며, 사막과 정글 신전, 마녀 오두막, 이글루입니다. 땅이 만들어지는 동안에는 거부됩니다 |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | 이번 세션에서 데려간 적 없는 가장 가까운 곳으로, 이전에 방문한 적이 있든 없든 계속 데려갑니다. 내 주변 8청크 이내는 건너뛰며, 팩의 장소라면 128블록보다 먼 가장 가까운 곳입니다                                                                                                                       |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | 직전의 곳으로 데려가며, 이번 세션에서 보낸 곳들을 거슬러 되짚습니다                                                                                                                                                                                                                                   |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | `minecraft:river`처럼 id로 지정한 생물 군계에서 가장 가까운 곳의 지표로 데려갑니다. `next`와 `back`은 구조물과 똑같이 작동합니다. 함수나 명령 블록은 어떤 `goto`든 레벨 2로 실행할 수 있습니다                                                                                                        |

#### 게임

*서버 명령어*

| 명령어                                                     | 레벨             | 설명                                                                                                                                       |
| ---------------------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver game coin`                                    | 0                | 동전을 던집니다. 앞면은 1, 뒷면은 0으로 칩니다                                                                                             |
| `/rdplserver game die <sides>`                             | 0                | 면이 2개에서 1000개인 주사위 하나를 굴립니다                                                                                               |
| `/rdplserver game die <name>`                              | 0                | [팩 주사위](08-game-modes.md#주사위와-덱)를 그 가중치대로 굴립니다                                                                         |
| `/rdplserver game dice <roll>`                             | 0                | 최대 100개의 주사위를 굴려 합산하며, `2d6`, `d20`, `3d8-2` 같은 형식입니다. 각 주사위가 표시됩니다                                         |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0                | 두 번 굴려 합계가 더 높은 쪽, 또는 더 낮은 쪽을 택합니다. 굴림을 생략하면 `1d20`입니다                                                     |
| `/rdplserver game pick player`                             | 0                | 접속 중인 플레이어 한 명을 무작위로 고릅니다                                                                                               |
| `/rdplserver game pick team [team]`                        | 0                | 스코어보드 팀 하나를 무작위로 고르거나, 지정한 팀에서 접속 중인 멤버 한 명을 고릅니다                                                      |
| `/rdplserver game deck draw <name>`                        | 0                | 팩 덱에 남은 카드에서 한 장을 뽑습니다                                                                                                     |
| `/rdplserver game deck left <name>`                        | 0                | 덱에 남은 카드의 수입니다                                                                                                                  |
| `/rdplserver game deck shuffle <name>`                     | 2                | 모든 카드를 되돌려 놓습니다                                                                                                                |
| `/rdplserver game teamroll [roll]`                         | 0                | 실행한 사람의 진영 전원이 굴려 가장 높은 쪽이 이기며, 동점은 추첨합니다. 팀이 없으면 실행한 사람 혼자 굴립니다                             |
| `/rdplserver game tiebreak [objective]`                    | 2                | 목표의 맨 위에서 동점인 진영 중 하나를 추첨합니다. 지정한 목표, 없으면 `tiebreak`가 있는 첫 점수 목표, 그것도 없으면 첫 목표입니다         |
| `/rdplserver game board list`                              | 0                | 월드의 모든 보드와 그 게임, 위치, 상태입니다                                                                                               |
| `/rdplserver game board start <game> <board> [x y z]`      | 2                | 실행한 사람이 서 있는 곳이나 지정한 위치에 보드를 설치하고 말을 놓습니다                                                                   |
| `/rdplserver game board end <board>`                       | 2                | 보드와 그 말을 제거합니다                                                                                                                  |
| `/rdplserver game board show <board>`                      | 0                | 위치를 랭크별 글자로 보여 주며, 각 진영을 누가 맡는지, 시간, 누구의 차례인지도 표시합니다                                                  |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0                | `e2 e4`처럼 칸 이름으로 말을 옮기며, 프로모션으로 바뀔 말을 지정할 수 있습니다                                                             |
| `/rdplserver game board resign <board>`                    | 0                | 게임을 포기합니다                                                                                                                          |
| `/rdplserver game board draw <board>`                      | 0                | 무승부를 제안하거나 상대편의 제안을 받아들입니다                                                                                           |
| `/rdplserver game board takeback <board>`                  | 0                | 마지막 수를 무르자고 요청하거나 상대편의 요청에 동의합니다                                                                                 |
| `/rdplserver game board ai <board> <side> <level>`         | 2                | 컴퓨터가 1에서 4 사이의 레벨로 한 진영을 맡게 하며, 0이면 돌려줍니다                                                                       |
| `/rdplserver game <roll> store <objective>`                | 해당 굴림의 레벨 | 굴림의 숫자를 해당 목표에 대한 실행한 사람 본인의 점수로 기록합니다                                                                        |
| `/rdplserver game <roll> audience <who>`                   | 해당 굴림의 레벨 | 표 아래에 설명한 대로, 그 굴림에 한해 팩의 기본 대상을 재정의합니다                                                                        |
| `/rdplserver game last [count]`                            | 0                | 최근 굴림을 최신순으로 보여 줍니다. 10개, 또는 최대 50개까지 지정한 개수입니다                                                             |
| `/rdplserver ender <player> list`                          | 3                | 접속 여부와 관계없이 플레이어의 [엔더 보관함](03-blocks-and-items-1.md#컨테이너) 슬롯을 나열합니다                                         |
| `/rdplserver ender <player> give`                          | 3                | 주 손의 아이템 스택을 플레이어의 엔더 보관함으로 옮기며, 같은 아이템 스택에 먼저 합치고, 자리가 없으면 그렇다고 알립니다                   |
| `/rdplserver ender <player> take <slot>`                   | 3                | 그 슬롯(1부터 셉니다)의 스택을 인벤토리로 옮기며, 들어가지 않는 것은 슬롯에 남습니다                                                       |
| `/rdplserver ender <player> clear [slot]`                  | 3                | 그 슬롯을 비우며, 슬롯을 주지 않으면 보관함 전체를 비웁니다                                                                                |
| `/rdplserver game pass`                                    | 0                | 점수 파일이 차례를 돌리는 곳에서 실행한 사람 진영의 차례를 일찍 끝냅니다. 명령 블록이나 콘솔에서 실행하면 지금 차례인 쪽의 차례를 끝냅니다 |

모든 굴림 뒤에 `store <objective>`를 붙이면 그 숫자를 해당 목표에서 실행한 사람 본인의 점수로 기록하고, `audience <who>`를 붙이면 팩의 기본값을 재정의합니다. 값은 `self`, `team`(실행한 사람의 진영이며, 팀이 없으면 실행한 사람만), `all`, `radius <blocks>`(해당 거리 안에 있는 같은 월드의 플레이어), `silent`(기록만 함) 중 하나입니다. `/rdpl game`은 이쪽으로 전달됩니다.

### goto 사용 권한

*명령어*

**`goto` 열어 주기.** `/rdplserver`의 모든 부분은 오퍼레이터, 즉 레벨 3이 필요합니다. 1.12.2와 같이 어떤 플레이어든 실행할 수 있는 `intro`, `team`, `round`와, 부분마다 [자체 레벨](#game-사용-권한)을 가지는 `game`은 예외입니다. 세 가지 `goto` 형식은 팩이 정하는 유일한 것으로, 각각 다른 둘 및 나머지 명령어와 별개로 팩이 낮출 수 있는 자체 권한 레벨을 가집니다. `reset`을 플레이어가 쓸 수 있게 하려는 팩은 레벨 3으로 실행되는 명령 블록이나 함수에 둡니다.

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

값은 실행하는 쪽에 필요한 권한 레벨입니다. `3`(오퍼레이터)이 기본값입니다. `2`는 명령 블록도 허용하므로, 팩이 `/rdplserver`의 나머지를 노출하지 않고 버튼이나 압력판에 이동을 달 수 있습니다. `0`은 모든 플레이어에게 엽니다. 세 설정은 서로 독립적이어서, 예를 들어 마을 순회를 위해 `next`는 명령 블록에 열어 두고 `back`은 오퍼레이터 전용으로 둘 수 있습니다. 0보다 작은 값은 0으로, 4보다 큰 값은 4로 취급하고, 오퍼레이터에게는 설정과 관계없이 항상 `goto` 자체가 제안됩니다.

`gotoPlaceLevels`는 위 예시처럼 `name=level` 항목으로 개별 장소에 대해 세 설정을 재정의합니다. 이름은 `goto` 뒤에 입력하는 것으로, `village`나 `mansion` 같은 바닐라 이름이거나 `imprint` 항목의 `locateAs`로 등록한 이름입니다. 대소문자는 구분하지 않고 일치시킵니다. 레벨 `4`는 오퍼레이터보다 높아 그 장소를 모두에게 닫으며, `goto`의 나머지는 열어 둔 채 한 곳만 숨기는 방법입니다. 포트웨이는 `goto`의 장소가 아닙니다. 포트웨이 사이의 이동은 포트웨이 자체의 키를 따르며, `gotoPlaceLevels`는 여기에 적용되지 않습니다.

항목 하나는 그 장소의 세 형식 모두에 하나의 레벨을 정합니다. 목록에 없는 장소는 위의 세 설정으로 돌아가고, 등록되지 않은 이름은 절대 일치하지 않습니다. 탭 완성도 같은 규칙을 따르므로, `goto` 뒤에는 실행한 사람이 실제로 데려갈 수 있는 장소만 제안됩니다.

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

파일 이름은 자유롭게 정할 수 있으며 여러 파일이 쌓입니다. 파일 하나는 `permission`이 허용한 누구나 입력할 수 있는 슬래시 명령어 하나를 추가하며, 타입이 있는 인자를 받고, 사용되면 함수를 실행합니다. 함수는 명령어를 입력한 플레이어로서 실행되며, 그 안의 명령어는 권한 수준 2로 채팅 출력 없이 실행됩니다. 명령어가 콘솔이나 명령 블록에서 왔다면 서버로서 실행됩니다. 명령어는 서버가 명령어를 등록할 때 추가됩니다.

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
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| 키                | 필수                                   | 값                     | 기본값    | 설명                                                                                                                                                     |
| ----------------- | -------------------------------------- | ---------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | 아니요                                 | 텍스트                 | 파일 이름 | 슬래시 뒤에 입력하는 단어로, 소문자, 숫자, 밑줄만 씁니다. 그 밖의 것은 로그에 남기고 파일을 무시합니다. 다른 명령어가 이미 쓰는 이름도 마찬가지입니다    |
| `runs`            | `runs`, `script`, `scriptFile` 중 하나 | 함수 id                | 없음      | 실행할 함수입니다. 세 키 중 어느 것도 없는 파일은 무시하고 로그에 남깁니다. 어떤 팩도 제공하지 않는 함수는 명령어를 쓸 때마다 로그에 남습니다            |
| `permission`      | 아니요                                 | 정수 `0`~`4`           | `2`       | 필요한 권한 수준입니다. `0`은 모든 플레이어가 쓸 수 있고, `2`는 명령 블록도 허용하며, `3`은 운영자입니다. `0`~`4` 밖의 숫자는 로그에 남기고 `2`를 씁니다 |
| `args`            | 아니요                                 | 객체 목록              | 없음      | 인수로, 입력하는 순서대로 나열합니다. 아래를 보세요                                                                                                      |
| `requires`        | 아니요                                 | 모드 id 목록           | 없음      | 목록의 모드가 모두 로드되지 않으면 파일을 건너뜁니다. `config:`와 `file:` 항목은 다른 곳에서와 같이 동작합니다                                           |
| `script`          | `runs`, `script`, `scriptFile` 중 하나 | 텍스트                 | 없음      | 함수 대신 실행할 인라인 JavaScript입니다                                                                                                                 |
| `scriptFile`      | `runs`, `script`, `scriptFile` 중 하나 | 경로                   | 없음      | 같은 네임스페이스의 `scripts/` 아래 경로로, `.js`로 끝나야 합니다                                                                                        |
| `side`            | 아니요                                 | `server` 또는 `client` | `server`  | `client`이면 플레이어 자신의 게임에서 실행되는 명령어가 됩니다. 아래를 보세요                                                                            |
| `show`, `hide`    | 아니요                                 | HUD 파일 id 목록       | 없음      | `side`가 `client`일 때만: 보이거나 숨길 HUD 요소입니다                                                                                                   |
| `sound`           | 아니요                                 | 사운드 이벤트 id       | 없음      | `side`가 `client`일 때만: 재생할 사운드입니다                                                                                                            |
| `volume`, `pitch` | 아니요                                 | 숫자                   | `1.0`     | `side`가 `client`일 때만: 사운드가 재생되는 방식입니다                                                                                                   |

명령어 파일에는 `runs`, `script`, `scriptFile` 중 정확히 하나가 있어야 합니다. 예외는 `show`, `hide`, `sound`가 있는 클라이언트 명령어로, 이때는 아무것도 필요하지 않습니다. 셋 중 하나도 없는 파일은 무시되고, 둘 이상 있는 파일도 무시되며, 두 경우 모두 로그에 남습니다. 스크립트 명령어는 각 인수를 같은 이름의 변수로 받습니다. `int`는 정수, `number`는 소수를 포함한 숫자이고, 나머지는 텍스트이며, 인수를 생략했거나 숫자가 아니면 값이 없습니다. 인수 이름으로 `rdpl`이나 `sender`는 쓸 수 없는데, 스크립트가 이 둘도 따로 받기 때문입니다. `sender.reply(text)`는 명령어를 쓴 사람에게 답하고, `sender.getName()`은 그 이름, `sender.isPlayer()`는 플레이어인지 여부, `sender.player()`는 그 플레이어를 돌려주며 플레이어가 아니면 값이 없습니다. 스크립트가 실패하거나, 컴파일되지 않거나, 제한 시간을 넘기면 명령어는 `The command /<name> failed; the server log names the script`라고 응답하며, 스크립트는 꺼지지 않습니다.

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

인자를 너무 적게 입력하거나, 마지막 인자가 `text`가 아닌데 너무 많이 입력하면, `/giveruby [who] [count] [note]`처럼 사용법 줄을 보여 줍니다. 필수 인자는 꺾쇠괄호로, 선택 인자는 대괄호로 표시합니다. `@`로 시작하거나 `{ } " \` 중 하나 또는 줄바꿈을 담은 `string`이나 `text` 값은 사용법 줄과 함께 거부되므로, 플레이어는 선택자나 추가 명령 텍스트를 함수에 끼워 넣을 수 없습니다. `number`는 평범한 숫자로 풀어 써서 넘깁니다. 인자는 실제 명령어 인자이므로 플레이어는 입력하는 동안 그것을 보며, 맞지 않는 값은 함수가 실행되기 전에 거부됩니다. 함수는 인자를 매크로로 받습니다. 그것을 쓰는 각 줄은 맨 앞에 `$`를 붙여 적습니다(예: `$say Welcome $(who)`). 그러면 `$(who)`는 그 값으로 바뀝니다. `$`가 없는 줄은 그대로 실행되며, `$(name)`은 적힌 대로 남습니다. 값을 넣은 뒤 더 이상 구문 분석이 되지 않는 함수는 로그에 기록되고 아무것도 실행되지 않습니다.

클라이언트 명령은 플레이어 자신의 게임에서 실행되므로 누구나 쓸 수 있으며, `permission`으로 제한되지 않습니다. `runs`는 쓸 수 없습니다. 서버 명령과 같은 이름을 가진 클라이언트 명령은 다시 불러온 뒤 서버가 명령을 다시 보낼 때까지 탭 완성 목록에서 빠집니다.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

스크립트가 있으면 스크립트가 먼저 실행됩니다. 스크립트는 클라이언트의 스크립트 객체 `rdpl`에서 `player`와 인수를 받으므로, `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()`, `rdpl.weight()`를 쓸 수 있습니다. `"cancel"` 결과이면 파일의 `show`, `hide`, `sound`를 건너뜁니다. `show`, `hide`, `sound`, `volume`, `pitch` 중 하나라도 쓰는 서버 명령어는 로그에 남고 무시됩니다. `vanillaClients`가 켜져 있으면 클라이언트 명령어는 없습니다.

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

| 키        | 필수   | 값                  | 기본값                          | 설명                                                                                                                                                                               |
| --------- | ------ | ------------------- | ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `guard`   | 예     | 명령어 이름         |                                 | 막을 명령어로, 슬래시 없이 씁니다(예: `home`, `tp`). 명령어의 별칭도 막힙니다. 이름이 없는 파일은 무시합니다. `rdpl`과 `rdplserver`는 막을 수 없어 파일을 무시하고 로그에 남깁니다 |
| `when`    | 아니요 | 객체                | 항상                            | 이 조건이 성립하는 동안에만 가드가 명령어를 막습니다. 카드의 [시점](08-game-modes.md#시점)과 같은 키를 씁니다                                                                      |
| `unless`  | 아니요 | 객체                | 없음                            | 이 조건이 성립하는 동안 가드가 명령어를 통과시키고, 그 밖의 경우에는 막습니다. `when`과 같은 키를 씁니다                                                                           |
| `message` | 아니요 | 언어 키 또는 텍스트 | 바닐라의 알 수 없는 명령어 문구 | 차단된 플레이어에게 빨간색으로 보입니다. 공백 없이 점이 들어 있는 텍스트는 언어 키로 읽고, 그 밖의 것은 그대로 보입니다                                                            |

명령어는 `when`이 성립하거나 `when`이 없고, 그리고 `unless`가 성립하지 않거나 `unless`가 없을 때 막힙니다. 두 키가 모두 없는 파일은 모든 플레이어에게 명령어를 막으며, 로그에 경고가 남습니다. 비어 있는 `when`이나 `unless`는 로그에 남고 무시됩니다. 가드는 플레이어에게만 적용되어 콘솔과 명령 블록은 절대 막히지 않으며, 막힐 때마다 로그에 파일, 명령어, 플레이어가 기록됩니다. 명령어를 막는 첫 가드만 메시지를 보냅니다. `unless`에는 플레이어가 명령어를 쓰기 위해 충족해야 하는 조건을, `when`에는 명령어가 닫히는 조건을 씁니다.

## 알아 두면 좋은 점

*참조*

- KubeJS와 CraftTweaker는 RDPL 뒤에 실행되므로, 그쪽의 변경이 여전히 우선합니다.
- 레시피, 전리품 테이블, 발전 과제, 함수는 게임 자체의 데이터 파일이라서, 수정한 내용은 `/reload`가, 새 파일은 `/rdpl reload`가 반영합니다. 레시피 교체와 제작 규칙은 레시피와 함께 읽으므로 `/reload`로 그 변경도 반영됩니다.
- 두 팩이 같은 것에 같은 이름을 쓰면 나중 팩이 이기며, 로그에 `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`라고 남습니다.
- 취소하는 `mod_event` 또는 `hook` 스크립트 항목은, 다른 모든 스크립트 이벤트와 같이 그 뒤의 항목을 멈춥니다. `scripts` 설정 범주의 `stopOnCancel`이 `false`이면 모든 항목을 실행하며, 그중 하나라도 취소되면 취소됩니다.
- 이미 생성된 구조물은 월드를 떠날 때까지 로드된 상태로 유지됩니다.
- 파일 이름의 대소문자가 중요합니다. 파일의 대소문자가 게임이 요청한 것과 맞지 않아도 RDPL은 파일을 불러오지만 경고를 남깁니다. Linux에서는 아예 찾을 수 없기 때문입니다.
- `rdploader`에 `pack.png`를 넣으면 팩의 아이콘이 됩니다. 없으면 RDPL 아이콘이 표시됩니다.
- 폴더는 `config/resourcedatapackloader-common.toml`의 `rootDirectory` 옵션으로 옮기거나 이름을 바꿀 수 있습니다. 절대 경로도 쓸 수 있으며, 재시작이 필요합니다.
- 완성된 바닐라 모델을 지정하는 모델은 바닐라의 텍스처도 상속합니다. `cube_all`이나 `cross` 같은 부모 모델은 자신을 지정한 모델에서 텍스처를 가져오므로 문제없습니다.
- `tweaks` 범주의 `privacy`가 `true`인 동안(기본값입니다) 게임의 텔레메트리가 꺼집니다. 텔레메트리 이벤트를 보내거나 기록하지 않습니다. `privacy`가 `false`이면 게임은 평소와 같이 텔레메트리를 보냅니다.
- 보안 채팅을 강제하지 않는 서버에 접속해도 아무것도 표시되지 않도록, 보안 채팅 경고 토스트는 `hiddenToasts`로 기본 숨겨집니다. 이 토스트의 id인 `unsecure_server_warning`은 서버의 목록이 도착하기 전에 나타나므로, 각 플레이어의 `hiddenToasts` 설정이 그것을 결정합니다.
- 바뀐 팩 옵션은 그것이 바꾸는 월드가 기억합니다. 변경으로 월드가 가진 콘텐츠가 등록되지 않은 채 남게 되면, 월드를 다시 열기 전에 게임의 `backups` 폴더에 월드를 백업하고, 그 백업이 실패하면 닫힌 채로 둡니다.

## 작동하지 않을 때

*참조*

**먼저 `logs/rdpl.log`를 확인하세요.** RDPL이 하는 모든 일은 메인 로그가 아니라 이곳에 기록됩니다. 발전 과제, 전리품 테이블, 레시피, 함수, 구조물 등 모든 콘텐츠는 출처 팩과 함께 기록되고, 잘못된 형식은 이유와 함께 기록됩니다.

**오류는 오퍼레이터에게 보고됩니다.** 팩이 불러오거나 실행되는 중에 오류를 일으키면(파일을 해석할 수 없거나, 스크립트가 실패하거나, 레시피나 전리품 테이블이 잘못된 경우), 접속해 있는 모든 오퍼레이터(권한 수준 2 이상)가 채팅으로 한 줄을 받습니다: "%s에서 오류가 발생했습니다. 자세한 내용은 rdpl.log를 확인하세요". 접속하지 않은 오퍼레이터는 다음에 접속할 때 받습니다. 팩마다 재로드당 한 번만 보고되며, 같은 줄이 서버가 시작된 직후 `logs/latest.log`에도 기록됩니다. 이 줄은 살펴볼 팩을 알려 주고, 무엇이 잘못됐는지는 `rdpl.log`가 말해 줍니다.

**텍스처와 기타 에셋은 다릅니다.** 요청 횟수가 너무 많아 하나씩 기록할 수 없으므로, 대신 `/rdpl unused`가 팩 안에서 아무도 요청하지 않은 파일을 나열합니다. 게임 로딩이 끝난 뒤 한 번 실행하세요. 경로가 올바른 파일은 항상 요청되므로 목록에 있는 파일은 대개 오타입니다. 다만 플레이 중인 언어가 아닌 다른 언어 파일처럼, 필요할 때만 로드되는 파일도 있다는 점을 염두에 두세요.

**내부에 `assets`나 `data` 디렉터리가 없는 zip은 건너뛰며,** `rdploader`의 폴더도 마찬가지이고 로그에 그렇게 남습니다. 최상위가 이를 감싼 폴더 하나인 zip도 같은 방식으로 건너뜁니다.

**`/rdpl which minecraft:textures/block/stone.png`**는 어느 팩이 파일을 제공하고 있고 무엇을 가리고 있는지 정확히 알려 줍니다.

**1.12.2용으로 작성된 팩은 포워드 포트를 거쳐 읽힙니다.** [1.12.2용으로 작성된 팩](02-how-packs-work.md#1122용으로-작성된-팩)을 참고하세요. 로그에 옮기거나, 빼거나, 가져오지 못한 모든 파일이 이름과 함께 남습니다.

## 추가: 바닐라 조정

*참조*

바닐라 동작을 약간 바꾸는 옵션들이며, 각각 `tweaks` 설정 범주에서 켜고 끕니다.

| 옵션                   | 기본값  | 설명                                                                                                                                                                       |
| ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`이면 나무를 잃은 잎이 무작위 틱을 기다리지 않고 1초 안에 사라집니다. `false`이면 나뭇잎이 무작위 틱을 기다립니다                                                     |
| `lenientPaths`         | `true`  | `true`이면 블록 아래에도 흙길을 만들 수 있고, 그 위에 블록을 놓아도 흙길이 그대로 남습니다. `false`이면 그 위에 블록을 놓을 때 흙길이 흙으로 바뀝니다                      |
| `unbreakableSpawners`  | `false` | `true`이면 몬스터 생성기를 채굴하거나 폭파할 수 없습니다. 크리에이티브 모드에서는 여전히 제거됩니다. 재시작이 필요합니다. `false`이면 생성기를 채굴하고 폭파할 수 있습니다 |
| `experimentalWarning`  | `false` | `true`이면 월드를 만들거나 열 때 게임의 실험적 설정 경고를 표시합니다. `false`이면 진행을 누른 것처럼 처리합니다                                                           |
| `privacy`              | `true`  | `true`이면 게임의 텔레메트리를 끕니다. [알아 두면 좋은 점](#알아-두면-좋은-점)을 참고하세요. `false`이면 텔레메트리를 게임이 설정한 그대로 둡니다                          |
| `hideRecipeBookButton` | `false` | `true`이면 인벤토리와 제작대 화면에서 레시피 책 버튼을 없애고 패널을 닫아 둡니다. `false`이면 버튼과 패널이 그대로 있습니다                                                |
| `darkSplash`           | `true`  | `true`이면 팩 로더의 로고가 있는 어두운 로딩 화면이며, 게임의 모노크롬 로고 옵션이 다음 시작부터 `true`로 설정됩니다. `false`이면 로딩 화면이 게임 자체의 것입니다         |

`tweaks`가 아니라 `content` 범주에 있는 것이 여덟 개 더 있습니다.

| 옵션                         | 기본값 | 설명                                                                                                                                                   |
| ---------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cactusMaxHeight`            | `3`    | 바닐라 선인장이 자라는 높이입니다                                                                                                                      |
| `caneMaxHeight`              | `3`    | 바닐라 사탕수수가 자라는 높이입니다                                                                                                                    |
| `fluidRules`                 | `true` | `true`이면 `fluid_rules/*.json`을 읽어 바닐라 물과 용암에 반응을 붙입니다. `false`이면 그 파일들을 읽지 않으며 바닐라 물과 용암에 반응이 붙지 않습니다 |
| `fluidReactionsPerChunk`     | `16`   | 청크가 틱마다 쓸 수 있는 반응 포인트입니다. 블록 변경은 1, 함수는 4, 폭발은 16을 씁니다                                                                |
| `fluidReactionsPerDimension` | `256`  | 차원이 틱마다 쓸 수 있는 반응 포인트입니다. 모든 청크를 합친 값입니다                                                                                  |
| `fluidWatched`               | `4096` | 차원마다 감시 목록에 둘 수 있는 유체 접촉의 최대 수입니다. 예산 때문에 보류된 반응이나 간격마다 다시 확인하는 반응에 쓰입니다                          |
| `shovelPaths`                | `true` | `true`이면 삽으로 `behavesAs`가 path인 블록을 흙길로 만들고, 웅크리면 되돌립니다. `false`이면 삽으로 흙길을 만들지 않습니다                            |
| `hoeTilling`                 | `true` | `true`이면 괭이로 `behavesAs`가 till인 블록을 갈 수 있게 합니다. `false`이면 괭이로 그 블록을 갈 수 없습니다                                           |

**이 중 어느 것도 팩에는 미치지 않습니다.** 이 옵션들은 Minecraft 자체의 선인장, 사탕수수, 잎, 흙길만 바꿉니다. 팩이 `"type": "cane"`으로 정의한 블록은 자체 `growth` 섹션을 가지며, 다른 무엇이 설치되어 있든 지정한 높이까지 자랍니다.

### 파괴할 수 없는 몬스터 생성기

*추가: 바닐라 조정*

`unbreakableSpawners`는 몬스터 생성기 블록에 기반암의 수치, 즉 파괴할 수 없는 경도와 무엇도 견디지 못하는 폭발 저항을 줍니다. 플레이어는 아무리 좋은 곡괭이로도 채굴할 수 없고, 크리퍼도 TNT도 `explodes`하는 팩 엔티티도 제거하지 못합니다. 크리에이티브 모드에서는 기반암과 마찬가지로 여전히 제거되므로, 팩 제작자가 자신의 건축물에서 쫓겨나는 일은 없습니다. 블록의 수치가 등록될 때 정해지므로 재시작이 필요합니다.

**몬스터 생성기가 아니라 블록입니다.** 몬스터 생성기별 스위치는 없습니다. 이 옵션은 `minecraft:spawner` 자체를 바꾸므로 월드의 모든 몬스터 생성기에 한꺼번에 적용되며, 몬스터 생성기를 놓는 바닐라 구조물, 모드가 놓는 것, 내 팩이 놓는 것이 모두 포함됩니다. `imprint` 항목이 놓는 내 `.nbt` 템플릿 안의 몬스터 생성기는 자체 블록 엔티티를 가진 평범한 몬스터 생성기 블록이므로, `unbreakableSpawners`가 `true`이면 그 즉시 적용 대상이 됩니다.

## 이어지지 않은 키

*참조*

1.12.2 팩이 쓸 수 있지만 이 버전은 읽지 않는 것과 그 이유입니다. 이를 쓴 팩도 로드되지만 키는 아무 일도 하지 않습니다. *아직 이어지지 않음*이라고 적힌 행은 해당 부분이 포팅된 뒤 1.12.2에 추가되었으며 아직 넘어와야 합니다. 다른 모든 행은 이 엔진에서 넘어올 수 없거나 넘어올 필요가 없습니다. *26.3부터*라고 표시된 행은 26.3 팩이 쓸 수 있지만 구버전 형식이 담을 수 없는 것이고, *26.3으로*라고 표시된 행은 구버전 팩이 쓸 수 있지만 26.3이 담을 수 없는 것이며, *26.4.1부터*라고 표시된 행은 26.4.1 팩이 쓸 수 있지만 26.3과 그 이전 형식이 담을 수 없는 것이고, *26.4.1로*라고 표시된 행은 구버전 팩이 쓸 수 있지만 26.4.1이 담을 수 없는 것이며, 로그에 버려지는 항목마다 이름이 남습니다. 이 표는 각 라인이 움직이는 대로 최신으로 유지됩니다.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| 키                                                                                                                                                                  | 위치                                                                                          | 이유                                                                                                                                                                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | 블록, 아이템, 월드젠, 블록 드롭                                                               | 플래트닝 이후 id에는 메타데이터가 없습니다. 포트는 모든 `name:meta`를 게임의 데이터 픽서에 통과시키고 키를 버립니다                                                                                                                                                                           |
| `oreDict`                                                                                                                                                           | 블록, 아이템, 화로, 연료, 엔티티 저장소 필터                                                  | 광석 사전은 없어졌습니다. 포트는 이를 관례 태그에 대한 `tags`로 바꾸고, 연료나 저장소 필터 항목의 경우 `tag`로 바꿉니다                                                                                                                                                                       |
| `galacticraft`                                                                                                                                                      | 엔티티 변형                                                                                   | 이 버전에는 Galacticraft가 없으므로, 변형에는 설정할 로켓 단계, 연료 탱크, 화물, 탑재물이 없습니다                                                                                                                                                                                            |
| `oreDictionary`                                                                                                                                                     | 설정                                                                                          | 광석 사전은 없어졌으므로 끌 광석 사전 파일이 남아 있지 않습니다. 태그가 그 역할을 하며, 포트가 팩의 `oreDict`에서 태그를 써 줍니다                                                                                                                                                            |
| `modelMeta`                                                                                                                                                         | 블록                                                                                          | 모델은 변형별로 생성되므로 이를 대응시킬 메타데이터가 없습니다                                                                                                                                                                                                                                |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | 설정                                                                                          | 데이터 팩은 같은 이름으로 하나를 배포해 바닐라 레시피나 발전 과제를 대체합니다                                                                                                                                                                                                                |
| `#CONSTANT` 아이템 이름                                                                                                                                             | 레시피                                                                                        | 레시피 상수는 1.12.2 모드의 `_constants.json`에 있었는데, 어떤 팩도 이를 갖고 있지 않고 이 버전의 어떤 모드에도 없습니다. 상수가 가리키던 아이템이나 태그를 직접 적으세요                                                                                                                     |
| `pickaxe`, `axe`, `shovel`, `hoe`, `sword` 이외의 `harvestTool`                                                                                                     | 속성 재정의                                                                                   | 여기서 도구는 블록 태그로 채굴하며, 태그가 있는 것은 그 다섯 가지뿐입니다. 1.12.2 모드가 만들어 낸 도구 종류는 적을 태그가 없으므로 블록의 도구는 그대로 두고 로그에 그렇게 남습니다                                                                                                          |
| `careers`                                                                                                                                                           | 주민                                                                                          | 1.14 이후로 직업 분류(career)는 없으므로, 각 career는 별도의 주민 파일이 됩니다                                                                                                                                                                                                               |
| `career`                                                                                                                                                            | 거래, 엔티티                                                                                  | career는 없으니 직업 자체를 적으세요. career와 함께 바닐라 1.12.2 직업을 지정한 거래는 그 career가 된 직업으로 갑니다                                                                                                                                                                         |
| `gameLoopFunction`                                                                                                                                                  | 게임 규칙                                                                                     | 이 게임 규칙은 없어졌습니다. `#minecraft:tick` 함수 태그가 매 틱 함수를 실행하며, 포트가 하나를 써 줍니다                                                                                                                                                                                     |
| `id`                                                                                                                                                                | 생물 군계, 차원                                                                               | 생물 군계와 차원은 숫자가 아니라 리소스 위치로 구분합니다                                                                                                                                                                                                                                     |
| `suffix`, `keepLoaded`                                                                                                                                              | 차원                                                                                          | 저장 폴더는 차원의 이름을 따릅니다. 스폰 청크가 있는 것은 오버월드뿐이므로, 계속 로드되어 있어야 하는 차원은 `forceload`를 씁니다                                                                                                                                                             |
| `baseHeight`, `heightVariation`                                                                                                                                     | 생물 군계                                                                                     | 지형 높이는 생물 군계가 아니라 노이즈 설정에 속합니다                                                                                                                                                                                                                                         |
| `placement.villageSpawn`                                                                                                                                            | 생물 군계                                                                                     | 주민은 마을 구조물 자체와 함께 옵니다                                                                                                                                                                                                                                                         |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | Rubic 월드                                                                                    | Rubic 월드는 256블록 월드를 넘어서는 1.12.2의 방법이었습니다. 여기서는 차원의 `minHeight`와 `maxHeight`가 크기를 정하고 청크 시스템이 이를 스트리밍합니다                                                                                                                                     |
| `rubicHeightLimit`                                                                                                                                                  | Rubic 월드                                                                                    | Rubic 월드의 높이 상한은 Rubic 월드와 함께 사라졌습니다. 대신 차원의 `minHeight`와 `maxHeight`가 크기를 정하며, 올릴 별도의 상한은 없습니다                                                                                                                                                   |
| `regionCacheLimit`                                                                                                                                                  | Rubic 월드                                                                                    | Rubic 월드 자체의 열린 리전 파일 캐시는 Rubic 월드와 함께 사라졌습니다. 여기의 청크 시스템이 자체 파일을 관리합니다                                                                                                                                                                           |
| `deepRavines`, `oreVeins`                                                                                                                                           | 깊은 월드                                                                                     | 엔진 자체의 지형이 이미 y 0 아래에서도 돌아가며, 자체 협곡과 큰 광맥이 있습니다                                                                                                                                                                                                               |
| customized `generatorOptions`에서 39보다 큰 번호의 `fixedBiome`                                                                                                     | 설정                                                                                          | 이 버전이 대응시킬 수 없는 생물 군계를 가리킵니다                                                                                                                                                                                                                                             |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | 설정                                                                                          | 여기서 월드 유형은 월드 프리셋이며, 월드 템플릿이 자체 유형을 지정합니다                                                                                                                                                                                                                      |
| 슈퍼플랫 문자열의 `lake`와 `dungeon`                                                                                                                                | 설정, 차원                                                                                    | 게임에는 1.18 이후 물 호수가 없고, 오버월드의 waterLakeChance만 이를 되살립니다. 평평한 월드의 던전은 `decoration`과 함께 오며 단독으로는 오지 않습니다                                                                                                                                       |
| `flat` 또는 `void` 차원의 `biomes` 소스인 `inherit`                                                                                                                 | 차원                                                                                          | 평평한 생성기는 생물 군계 하나만 가지므로, 그런 차원은 슈퍼플랫 문자열이 지정한 것, 없으면 평원을 씁니다                                                                                                                                                                                      |
| `flatBedrockDimensions` 또는 `voidWorldDimensions`에 있는, 다른 모드가 코드로 정의한 차원                                                                           | 설정                                                                                          | 기반암과 공허는 생성된 월드 프리셋, 팩 자체의 차원 파일, 그리고 `data/<namespace>/dimension` 아래의 차원 파일로 다른 모드가 정의한 차원에는 그 파일의 생성된 재정의에 기록됩니다. 다른 모드가 코드로 만든 차원은 손이 닿지 않으며, RDPL이 이름을 밝힌 경고를 기록하고 그 지형은 그대로 둡니다 |
| `worldType`으로 쓴 모드의 월드 유형 또는 `debug_all_block_states`                                                                                                   | 설정                                                                                          | 월드 유형은 이제 월드 프리셋이며, 형태를 잡은 월드는 게임 자체의 default, large biomes, amplified, flat 노이즈 위에 지어집니다. 디버그 월드에는 형태를 잡을 지형이 없습니다                                                                                                                   |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | 사전 생성                                                                                     | 1.12.2 청크 기록기와 재조명 단계를 조정하던 것입니다. 여기의 청크 시스템은 땅을 만들면서 조명하고 자체 일정에 따라 기록합니다                                                                                                                                                                 |
| `readCofhWorldFiles`                                                                                                                                                | 설정                                                                                          | CoFH World와 그 자체 파일 형식은 이 엔진에 없습니다. 1.12.2가 이미 권장했듯이 그 파일을 팩으로 옮겨 쓰는 것이 여전히 건너가는 방법입니다                                                                                                                                                      |
| `villagePathLamp*`의 `name:meta`                                                                                                                                    | 마을                                                                                          | id에는 메타데이터가 없으므로 가로등 블록은 대괄호 안의 상태로 적으며, 중괄호 안의 블록 데이터는 여전히 읽힙니다                                                                                                                                                                               |
| `shears`나 모드 도구 종류를 지정하는 `harvestTool`                                                                                                                  | 블록                                                                                          | 여기서 도구는 종류 이름이 아니라 블록 태그를 읽으므로, 그에 응답하는 것이 없습니다. 모드 도구 자체의 블록 태그를 변형의 `tags` 아래에 적으세요                                                                                                                                                |
| `creativeTab`에 있는 다른 모드의 탭 이름                                                                                                                            | 블록, 아이템, 유체                                                                            | 탭은 이제 id로 구분하므로, 이름만 적으면 팩 자체의 탭으로 읽힙니다. 모드의 탭을 `modid:main`처럼 id로 적으세요                                                                                                                                                                                |
| `modernChestPlacement`                                                                                                                                              | 바닐라 조정                                                                                   | 게임은 1.13부터 상자를 이렇게 짝지어 왔습니다. 상자는 두 상자가 같은 방향을 향할 때만 옆의 외상자와 합쳐지고, 웅크리면 외상자로 남습니다                                                                                                                                                      |
| `loadingScreenPercent`                                                                                                                                              | 설정                                                                                          | 게임 자체의 월드 로딩 화면이 이미 스폰 지역이 얼마나 준비되었는지 보여 줍니다                                                                                                                                                                                                                 |
| `disableOptimizations`                                                                                                                                              | 설정                                                                                          | 그 엔진용으로 쓰였고 여기에는 대응하는 것이 없는, 1.12.2 사전 생성과 생성 최적화를 멈추게 하던 것입니다                                                                                                                                                                                       |
| `fixTinkersModelErrors`                                                                                                                                             | 설정                                                                                          | 1.12.2판 Tinkers' Construct와 Construct's Armory가 모든 도구, 부품, 방어구마다 기록하던 모델 오류를 잠재우던 것입니다. 그 수정은 해당 판 안으로 들어가 있었으므로 여기에는 작용할 대상이 없습니다                                                                                             |
| `achievement.` 기준                                                                                                                                                 | 점수 계산, 함수                                                                               | 업적은 발전 과제가 되었고, 발전 과제에는 셀 점수가 없습니다. `stat.` 기준은 그것이 된 통계로 읽습니다                                                                                                                                                                                         |
| `toggledownfall`, `stats`                                                                                                                                           | 함수                                                                                          | 이 명령어들은 없어졌습니다. `weather`가 설정할 날씨를 지정하고, `execute store`가 명령어의 결과를 보관합니다                                                                                                                                                                                  |
| `gamerule gameLoopFunction`과 팩이 만들어 낸 게임 규칙                                                                                                              | 함수                                                                                          | 어떤 게임 규칙이 존재하는지는 게임이 정합니다. 포트는 게임 규칙 파일의 `gameLoopFunction`을 `#minecraft:tick` 태그로 바꾸지만, 이를 설정하는 명령어 줄은 직접 제거하도록 남겨 둡니다                                                                                                          |
| 여러 블록이나 아이템이 된 데이터 값 `-1` 또는 `*`가 붙은 이름                                                                                                       | 함수: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | 이제 하나의 테스트는 블록이나 아이템 하나를 지정합니다. 의도한 하나를, 또는 `#minecraft:wool` 같은 태그를 적으세요                                                                                                                                                                            |
| 블록의 1.12.2 전체 상태가 아닌 `name=value` 쌍으로 적은 블록 상태와, 다른 모드의 블록이나 아이템에 붙인 데이터 값                                                   | 함수                                                                                          | 데이터 픽서는 1.12.2의 전체 상태만 알고, 다른 모드의 메타데이터는 대응하는 플래트닝 이름이 없습니다                                                                                                                                                                                           |
| `footstep`과 `take` 파티클, `locate Temple`, 대상이 둘 이상인 `spreadplayers`                                                                                       | 함수                                                                                          | 파티클은 없어졌고, 신전은 이제 구조물 네 개이며, `spreadplayers`는 대상 인수를 하나만 받습니다                                                                                                                                                                                                |
| `debug_functions`                                                                                                                                                   | 노이즈 설정, *26.3부터*                                                                       | 26.2 이하에는 디버그 밀도 함수가 없으므로 목록이 버려집니다                                                                                                                                                                                                                                   |
| `aquifers`의 `exclusion`과 `surface_level`                                                                                                                          | 노이즈 설정, *26.3부터*                                                                       | 26.2 이하는 둘 다 내장되어 있으므로 팩 자체의 것은 버려집니다                                                                                                                                                                                                                                 |
| `noise_router`의 기후 축이 아닌 것을 지정하는 `spawn_target` 항목                                                                                                   | 노이즈 설정, *26.3부터*                                                                       | 구버전의 스폰 대상은 기후 축 다섯 개만 다루므로 그 항목은 버려집니다                                                                                                                                                                                                                          |
| `material_rule`로 배치하는 광맥                                                                                                                                     | 노이즈 설정, *26.3부터*                                                                       | 26.2는 머티리얼 규칙으로 광맥을 배치할 수 없으므로 버려집니다                                                                                                                                                                                                                                 |
| 동굴 카버 자체의 `count`, `thickness`, `weird_thickness_bias`, `start_vertical_radius_multiplier`                                                                   | 카버, *26.3부터*                                                                              | 26.2는 이를 설정할 수 없으므로 바닐라 오버월드나 네더의 동굴 모양이 쓰입니다                                                                                                                                                                                                                  |
| 수정자로 쓴 `creature_world_gen_spawn_probability`와 그 차원의 값에 덧붙이는 속성                                                                                   | 생물 군계, *26.3부터*                                                                         | 26.2는 단순한 값만 받으므로 기본 스폰 확률이 유지되고, 생물 군계 자체의 값이 차원의 값을 대체합니다                                                                                                                                                                                           |
| 서로 다른 x와 z 오프셋, 그리고 false로 둔 `normalize`                                                                                                               | 배치 피처, 노이즈, *26.3부터*                                                                 | 26.2는 두 축을 같은 양으로 퍼뜨리므로 둘 다 x 오프셋을 쓰며, 노이즈는 항상 정규화합니다                                                                                                                                                                                                       |
| 26.2에 없는 피처 유형, 또는 26.2에 없는 블록으로 만든 26.3 피처                                                                                                     | 피처, 생물 군계, *26.3부터*                                                                   | 그런 피처는 아무것도 배치하지 않으며, 생물 군계는 26.2에 대응하는 것이 없는 26.3 배치 피처를 뺍니다                                                                                                                                                                                           |
| `straw_bed_rule`, 그리고 침대 규칙의 `destroy_on_leave`                                                                                                             | 환경 속성, *26.3부터*                                                                         | 26.2에는 두 규칙이 모두 없으므로 둘 다 버려집니다                                                                                                                                                                                                                                             |
| 도자기 장식 중 개수나 컴포넌트가 있는 아이템                                                                                                                        | 데이터 파일, 함수, *26.3부터*                                                                 | 26.2는 단순한 아이템만 읽으므로 개수와 컴포넌트가 버려집니다                                                                                                                                                                                                                                  |
| `compute`, `posteffect`, `item fill`, `item override`, `execute if slots`, 그리고 `swing`의 애니메이션                                                              | 함수, *26.3부터*                                                                              | 26.2에는 이 명령어들이 없으므로 해당 줄이 버려지며, `swing` 줄은 유지되어 단순하게 휘두릅니다                                                                                                                                                                                                 |
| `up`이 아닌 `shade_direction_override`, 그리고 `trim_overrides`                                                                                                     | 모델, 장비 에셋, *26.3부터*                                                                   | 26.2는 그런 요소를 보통대로 음영 처리하며, 장비별 장식 팔레트는 장식 재료의 `override_armor_assets`에서 읽습니다                                                                                                                                                                              |
| 양조된 아이템의 컴포넌트, 그리고 양조 재료로 쓰는 태그나 아이템 목록                                                                                                | 양조 레시피, *26.3부터*                                                                       | 26.2 양조 레시피는 둘 다 지정할 수 없습니다. 컴포넌트는 버려지고, 태그나 목록으로 양조하는 레시피는 통째로 버려집니다                                                                                                                                                                         |
| 26.2에 형식이 없는 숫자 제공자, 그리고 0이 아닌 대체값                                                                                                              | 전리품 테이블, 프레디케이트, 아이템 수정자, *26.3부터*                                        | 제공자는 0이 되고, 없는 점수나 저장된 숫자는 0으로 대체됩니다                                                                                                                                                                                                                                 |
| `blocks`와 `state` 이외의 블록 조건 테스트, 26.2가 하나만 읽는 곳의 id 집합, 프레디케이트나 아이템 수정자의 태그, 이름 있는 구조물로 가는 탐험가 지도               | 전리품 테이블, 프레디케이트, 아이템 수정자, *26.3부터*                                        | 테스트는 버려지고, 첫 번째 id만 유지되며, 태그는 그것이 지정하는 id 하나로 읽히고, 지도는 보물 구조물로 이어집니다                                                                                                                                                                            |
| 엔티티 장비 프레디케이트의 `saddle`                                                                                                                                 | 프레디케이트, 발전 과제, *26.4.1부터*                                                         | 26.3에는 안장 슬롯 검사가 없으므로 키는 버려지고 로그에 파일 이름이 남습니다                                                                                                                                                                                                                  |
| `minecraft:tooltip_display`에서 false로 둔 `split_lines`                                                                                                            | 아이템 컴포넌트, *26.4.1부터*                                                                 | 26.3은 항상 줄을 나누므로 키는 버려지고 로그에 이름이 남습니다                                                                                                                                                                                                                                |
| 유체 상태를 지정한 블록 프레디케이트의 `minecraft:matching_fluids`에 있는 `state`                                                                                   | 배치 피처, 프레디케이트, *26.4.1부터*                                                         | 26.3은 유체만 맞춰 보므로 상태는 버려지고 로그에 이름이 남습니다                                                                                                                                                                                                                              |
| 숫자가 아닌 앵커 객체인 `from_coordinate`나 `to_coordinate`를 가진 `minecraft:gradient`                                                                             | 밀도 함수, *26.4.1부터*                                                                       | 26.3은 숫자만 읽으므로 앵커는 오버월드 범위(최저 블록 -64, 높이 384, 해수면 63)에 맞춰 풀리고, 로그에 파일과 앵커가 남습니다                                                                                                                                                                  |
| `minecraft:straight_trunk_placer`에서 1이 아닌 `trunk_width`                                                                                                        | 피처, *26.4.1부터*                                                                            | 26.3의 줄기는 항상 너비가 1블록이므로 키는 버려지고 로그에 이름이 남습니다                                                                                                                                                                                                                    |
| 단일, 피처, 목록 풀 요소의 `corner_constraint`                                                                                                                      | 구조물 조각 풀, *26.4.1부터*                                                                  | 26.3에는 모서리 제약이 없으므로 키는 버려지고 로그에 이름이 남습니다                                                                                                                                                                                                                          |
| 폭발 효과에서 빠진 파티클이나 소리, 소리 변형에서 빠진 소리, sulfur cube의 `hit_sound`와 `push_sound`                                                               | 마법 부여, 몹 소리 변형, *26.4.1부터*                                                         | 26.3은 이것들을 적어야 합니다. 빠진 폭발 파티클은 바닐라 폭발 파티클이 되고, 빠진 소리는 무음이 되며, 로그에 각각 이름이 남습니다                                                                                                                                                             |
| `minecraft:dispense_behavior` 컴포넌트, 그리고 `block_sound_set/`와 `dispense_behavior/` 데이터 폴더                                                                | 아이템 컴포넌트, 데이터 파일, *26.4.1부터*                                                    | 26.3에는 이것들이 없으므로 컴포넌트는 버려지고 로그에 각 폴더 이름이 남습니다. 폴더는 팩에 그대로 남으며 26.3은 읽지 않습니다                                                                                                                                                                 |
| `base_block`이 종유석이 아닌 `minecraft:large_speleothem`, 기본값이 아닌 `minecraft:speleothem_cluster`의 `placement_options`, 그리고 `minecraft:crevasse`          | 피처, *26.4.1부터*                                                                            | 26.3은 종유석과 기본값만 만들므로 나머지는 버려지고, crevasse 피처는 아무것도 배치하지 않는 피처가 되며, 로그에 각각 이름이 남습니다                                                                                                                                                          |
| `swimmable` 유체 태그                                                                                                                                               | 태그, *26.4.1부터*                                                                            | 26.3은 이를 읽지 않으므로 그 파일은 효과가 없고, 로그에 이름이 남습니다                                                                                                                                                                                                                       |
| sulfur cube 원형의 `location_based_effects`                                                                                                                         | 몹, *26.4.1부터*                                                                              | 26.3에는 그런 목록이 없으므로 비어 있지 않으면 버려집니다                                                                                                                                                                                                                                     |
| `spawn_target`의 `depth`와 `offset`, 그리고 `noise_router`의 축을 인라인으로 지정한 스폰 대상                                                                       | 노이즈 설정, *26.3으로*                                                                       | 26.3의 스폰 대상은 둘 다 담을 수 없으므로 버려집니다                                                                                                                                                                                                                                          |
| `ore_veins_enabled`, 그리고 `noise_router`의 `vein_toggle`, `vein_ridged`, `vein_gap`                                                                               | 노이즈 설정, *26.3으로*                                                                       | 26.3은 노이즈 라우터로 광맥을 만들지 않으므로 버려집니다                                                                                                                                                                                                                                      |
| `replaceable`과 `lava_level`                                                                                                                                        | 카버, *26.3으로*                                                                              | 26.3은 둘 다 노이즈 설정에 맡기므로 카버 자체의 것은 버려집니다                                                                                                                                                                                                                               |
| 노이즈의 y 방향 이동, 그리고 음수 옥타브 진폭                                                                                                                       | 밀도 함수, 노이즈, *26.3으로*                                                                 | 26.3 노이즈는 y 방향으로 이동할 수 없으며 진폭의 크기를 대신 씁니다                                                                                                                                                                                                                           |
| `override_armor_assets`, 그리고 `map_color` 색조                                                                                                                    | 장식 재료, 아이템 모델, *26.3으로*                                                            | 26.3은 장비별 장식 팔레트를 각 장비 에셋의 `trim_overrides`에서 읽고 `map_color`를 없앴으므로, 그 색조는 기본 색을 씁니다                                                                                                                                                                     |
| `temperature`                                                                                                                                                       | 유체, *26.4.1로*                                                                              | 26.4.1 유체에는 온도가 없으므로 유체마다 경고를 한 번씩 남기고 그 키는 버려집니다                                                                                                                                                                                                             |
| 돌이 아닐 때의 노이즈 설정 파일 `default_block`                                                                                                                     | 노이즈 설정, *26.4.1로*                                                                       | 26.4.1에는 기본 블록이 없으므로 키는 제거되고, 단단한 땅을 채울 것은 재질 규칙이 정하며, 로그에 블록 이름이 남습니다                                                                                                                                                                          |
| `viscosity`                                                                                                                                                         | 유체, *26.4.1로*                                                                              | 26.4.1 유체에는 자체 점성이 없으며, 퍼지는 속도만 정하고 그 밖에는 아무도 읽지 않습니다                                                                                                                                                                                                       |
| `isWaterLike`                                                                                                                                                       | 유체, *26.4.1로*                                                                              | 26.4.1 유체에는 그런 속성이 없으므로 키는 아무 일도 하지 않습니다                                                                                                                                                                                                                             |
| `density`의 크기                                                                                                                                                    | 유체, *26.4.1로*                                                                              | 26.4.1 유체에는 밀도가 없으므로 부호만 남으며, 음수 밀도는 여전히 유체를 떠오르게 합니다                                                                                                                                                                                                      |

[목차](../../HOWTO.md#한국어) · [← 이전](10-other-mods.md)
