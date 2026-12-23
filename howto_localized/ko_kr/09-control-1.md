[목차](../../HOWTO.md#한국어) · [← 이전](08-game-modes.md) · [다음 →](09-control-2.md)

# 제어

## 스크립팅

스크립트는 팩 JSON이 이름을 지정했을 때만 실행됩니다. 지정 방법은 `scriptFile`(팩 안의 `.js` 파일)이나 `script`(JSON 안에 인라인으로 쓴 JavaScript)입니다. 어떤 JSON도 이름을 대지 않은 `.js` 파일은 실행되지 않습니다. 스크립트는 ES6 JavaScript이며, 모드에 내장된 Rhino 엔진이 인터프리터 모드로 실행합니다. 이 절은 작동하는 스크립트 하나를 따라가는 안내로 시작합니다. 이어지는 참조는 이벤트, `rdpl` 객체, 스크립트가 받는 값, 작동하는 JavaScript 기능, 오류가 기록되는 곳을 다룹니다.

### 스크립트 켜기

`scripts/events/*.json` 파일에 올바른 항목이 있는 팩은 팩을 불러오자마자 스크립트를 실행하며, `/rdplserver reload`는 스크립트를 다시 불러옵니다. 이벤트 스크립트, 아이템 스크립트, `rdpl`을 끄는 설정 항목은 없으며, 스크립팅이 꺼져 있어서 스크립트를 건너뛰었다는 내용은 로그에 나오지 않습니다.

레지스트리 스크립트만 예외입니다. 레지스트리 스크립트는 게임이 로드되는 동안 실행되므로, `content` 범주의 `load`가 켜져 있고(기본값) `vanillaClients`가 꺼져 있어야(기본값) 합니다. 둘 중 하나라도 바뀌면 레지스트리 스크립트는 실행되지 않으며, 로그에도 아무 내용이 나오지 않습니다. 두 설정이 기본값일 때, 어떤 모드도 제공하지 않는 레지스트리를 가리키는 항목은 `no mod provides the registry '<name>', ignoring it`로 기록됩니다.

따라서 설치되어 있지만 아무 일도 하지 않는 스크립트는 꺼진 것이 아닙니다. 대신 팩 JSON과 로그를 확인하세요([오류가 기록되는 곳](#오류가-기록되는-곳) 참고).

### 첫 스크립트

이 팩은 상자에 든 것을 알려 줍니다. 플레이어가 상자를 부수면 액션바에 상자 안의 금 주괴 개수가 표시됩니다. 팩은 `rdploader/` 안의 zip이며, 구조는 다음과 같습니다:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta`는 흔히 쓰는 형식입니다:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json`은 이벤트 이름을 지정하고, 상자만 걸러 내며, 스크립트 파일을 가리킵니다:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

스크립트는 `block_break`가 제공하므로 `pos`(부서진 블록의 위치)와 `rdpl`을 받습니다. 이벤트 종류 표에 그렇게 나와 있습니다. `rdpl.world.scanAt`은 그 위치의 컨테이너에 든 금 주괴를 세고, `rdpl.actionbar`는 블록을 부순 플레이어에게 텍스트를 보여 줍니다.

시험해 보려면:

1. zip을 `rdploader/`에 넣고 월드를 시작하거나, 이미 실행 중인 월드에서 `/rdplserver reload`를 실행합니다.
2. 상자를 놓고, 금 주괴를 몇 개 넣은 뒤 부숩니다.
3. 액션바에 `Chest held 3 gold ingots, item handler: true`가 표시되며, 개수는 여러분이 넣은 수입니다.

아무 일도 일어나지 않으면 게임 폴더의 `logs/rdpl.log`를 여세요. 로그에는 파일 이름이 나오며, 키에 오타가 있거나, 알 수 없는 이벤트이거나, `scripts/`로 시작하지 않거나 `.js`로 끝나지 않는 `scriptFile`이 있는 항목은 건너뜁니다. 오류를 던진 스크립트는 줄 번호와 함께 `Script shrine:scripts/chest_broken.js failed: ...`로 기록됩니다.

### 더 많은 예제

아래 예제는 모두 RDPLExampleScripts 팩의 `assets/shrine/`에 있습니다. 단, 마지막 두 개는 예외입니다.

인라인 `script`는 `.js` 파일 없이 JSON 안에 짧은 스크립트를 둡니다. 스크립트의 마지막 값이 `'cancel'`이라는 문자열이면 이벤트가 취소됩니다. 이 항목은 플레이어가 막대기를 들고 양을 때리면 그 타격을 취소하고, 막대기에 2초 쿨다운을 겁니다:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

매 실행은 새 변수로 시작하므로, 무언가 기억해야 하는 스크립트는 `rdpl.data()`로 저장합니다. `player_login` 항목으로 실행되는 `scripts/login.js`는 플레이어의 방문 횟수를 셉니다:

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()`는 실행 사이에 값을 보관하는 또 다른 저장소이며, 스크립트끼리 공유하는 유일한 저장소입니다. 서버 전체에 하나뿐인 맵을 돌려주며, 모든 스크립트가 `get(key)`, `set(key, value)`, `has(key)`, `remove(key)`, `keys()`로 읽고 씁니다. `rdpl.data()`와 달리 함수를 포함해 어떤 값이든 받은 그대로 담으므로, 한 스크립트가 도우미 함수를 저장해 두면 다른 스크립트가 그것을 호출할 수 있습니다. 저장되지 않으며, `/rdplserver reload`나 서버 정지 시 비워집니다. 그래서 스크립트는 키가 없으면 다시 설정해야 합니다.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

접속한 플레이어에게 아이템만 주려는 팩에는 이벤트 항목이 필요 없습니다. `starting_items/` 폴더의 파일은 플레이어가 로그인할 때 아이템을 줍니다.

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| 키                 | 타입   | 기본값  | 의미                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | ------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 불리언 | `false` | `true`이면 아이템을 주기 전에 플레이어의 인벤토리를 비웁니다                                                                                                                                                                                                                                                                                         |
| `items`            | 목록   | 없음    | 줄 스택입니다. 각 항목은 `item`(예: `minecraft:bread`, 다른 곳과 같이 메타나 NBT를 붙일 수 있습니다)과 1 이상의 `count`(기본값 1)를 가지며, 선택 사항인 `slot`은 0에서 40까지의 숫자이거나 `head`, `chest`, `legs`, `feet`, `offhand` 중 하나입니다. 차 있는 슬롯이면 일반 지급으로 돌아가고, 잘못된 값이면 로그에 오류를 남기고 첫 빈 슬롯을 씁니다 |
| `once`             | 불리언 | `true`  | `true`: 파일이 나타난 뒤 첫 로그인 때 플레이어마다 한 번만 줍니다. `false`: 로그인할 때마다 줍니다                                                                                                                                                                                                                                                   |

`once` 플래그는 팩과 파일 이름별로 플레이어마다 저장되므로, 나중에 추가된 파일은 이미 접속했던 플레이어에게도 아이템을 줍니다. 인벤토리에 들어가지 않는 것은 플레이어의 발밑에 떨어집니다. `item`이 없거나 알 수 없는 항목은 파일 이름과 항목을 적은 로그를 남기고 건너뜁니다.

`rdpl.schedule`은 함수를 나중에 실행합니다. `scripts/altar_placed.js`는 플레이어가 오버월드에 금 블록을 놓을 때 실행됩니다. 월드 데이터, 플레이어 데이터, 팀 데이터를 읽고 쓰며, 양을 소환하고, 5초 뒤 두 번째 액션바 메시지를 보여 줍니다:

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` 스크립트는 `drops`로 몹의 드롭을 바꿉니다. 이 예제는 좀비의 드롭에서 썩은 살점을 빼고 에메랄드를 더합니다:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

반복문은 거꾸로 세므로, 스택을 제거해도 아직 확인하지 않은 스택의 인덱스가 밀리지 않습니다.

`loot_roll` 스크립트는 몹의 드롭만이 아니라 어떤 전리품 테이블에서든 작동합니다. 이 예제는 팩의 상자 테이블이 굴려질 때마다 에메랄드를 더합니다:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

레지스트리 스크립트는 게임이 로드되는 동안 아이템을 추가합니다. 항목은 `scripts/events/`가 아니라 `scripts/registries/`에 둡니다:

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

이름은 팩 자신의 네임스페이스, 여기서는 `shrine`을 써야 합니다. 아이템이 게임에서 제대로 보이려면 여전히 모델, 텍스처, 언어 항목이 필요합니다.

### 작동하는 JavaScript

엔진은 ES6 언어 수준의 Rhino이며, 해석 모드로 실행됩니다. 다음이 작동합니다:

- `var`, `let`, `const`. `let`과 `const`는 자기 블록에 범위가 한정됩니다
- 화살표 함수, 기본 매개변수, 전개 및 나머지 `...`
- 템플릿 리터럴, 예: `` `Visit ${visits}` ``
- 배열과 객체의 구조 분해 할당, 선언과 매개변수 모두
- `for...of`, `function*` 제너레이터, `Symbol`
- `Map`, `Set`, `WeakMap`, `WeakSet`
- `JSON.parse`와 `JSON.stringify`, `Math`(`**` 연산자 포함)
- `??`, `??=`, `?.`
- `includes`, `startsWith`, `repeat`, `at` 같은 문자열 메서드, `includes`, `at`, `flatMap` 같은 배열 메서드, `Object.assign`과 `Object.fromEntries`

다음은 작동하지 않습니다:

- `class`. 파서가 거부하는 예약어라서 이를 쓴 스크립트는 컴파일되지 않습니다. 대신 함수와 객체를 쓰세요.
- `async`와 `await`, 그리고 `import`와 `export`.
- 모든 스크립트에서의 `Packages`. 대신 `java(className)`를 사용하세요([스크립트가 닿을 수 있는 것](#스크립트가-닿을-수-있는-것) 참고).
- `console`, `setTimeout`, `require` 같은 브라우저와 Node 이름. 스크립트에는 이것들이 주어지지 않습니다. 기다리려면 `rdpl.schedule`을 쓰고, 보고하려면 로그를 쓰세요.

모든 실행은 새 변수 집합으로 시작합니다. 한 실행에서 설정한 `var`는 다음 실행에서 사라집니다. 계속 남아야 하는 값은 `rdpl.data()`에 두세요. 실행은 50ms가 지나면 멈추고([제한](#제한) 참고), 호출 스택이 200단계를 넘으면 실패합니다.

### 스크립트가 받는 값

각 이벤트는 스크립트에 자기만의 값을 넘겨줍니다(이벤트 종류 표 참고). 이 값들은 게임의 실제 객체이므로, 스크립트는 1.12.2 MCP 메서드 이름을 씁니다. 예: `pos.getX()`와 `player.getName()`. RDPL은 난독화된 게임 멤버에 읽기 쉬운 이름을 붙여 주며, 아래 표에 없는 메서드도 읽을 수 있는 MCP 이름이 있으면 쓸 수 있습니다. `DamageSource`처럼 게임 타입을 인수로 받는 메서드는 스크립트가 그런 객체를 만들 수 없으므로 이벤트 스크립트에서 호출할 수 없습니다.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`(블록 위치):

| 멤버                                     | 제공하는 것               |
| ---------------------------------------- | ------------------------- |
| `getX()`, `getY()`, `getZ()`             | 좌표, 숫자로              |
| `up()`, `down()`                         | 한 블록 위 또는 아래 위치 |
| `north()`, `south()`, `east()`, `west()` | 한 블록 옆 위치           |
| `add(x, y, z)`                           | 그만큼 옮겨진 위치        |

`state`(블록 상태):

| 멤버                           | 제공하는 것                           |
| ------------------------------ | ------------------------------------- |
| `getBlock()`                   | 블록                                  |
| `getBlock().getRegistryName()` | 블록의 id, 예: `minecraft:gold_block` |
| `getMaterial()`                | 블록의 재질                           |
| `isFullCube()`                 | 완전한 정육면체이면 true              |

`entity`와 `player`(플레이어는 더 많은 것을 가진 엔티티입니다):

| 멤버                                         | 제공하는 것                                        |
| -------------------------------------------- | -------------------------------------------------- |
| `getName()`                                  | 이름. 플레이어의 이름이나 몹의 이름                |
| `getEntityId()`, `getUniqueID()`             | 숫자 id와 UUID(UUID에는 `toString()`을 호출하세요) |
| `getPosition()`                              | 서 있는 블록 위치                                  |
| `posX`, `posY`, `posZ`                       | 정확한 위치, 필드로                                |
| `isDead`                                     | 제거되었으면 true                                  |
| `isBurning()`, `isSneaking()`, `isInWater()` | 불타거나, 웅크리거나, 물속에 있으면 true           |
| `getHealth()`, `getMaxHealth()`              | 살아 있는 엔티티(몹이나 플레이어)의 체력           |
| `setHealth(value)`                           | 살아 있는 엔티티의 체력을 설정                     |
| `getHeldItemMainhand()`                      | 주 손의 스택                                       |
| `getEntityWorld()`                           | 있는 월드                                          |
| `getDisplayName()`(플레이어)                 | 채팅에 표시되는 이름                               |
| `getFoodStats().getFoodLevel()`(플레이어)    | 플레이어의 허기 수치                               |
| `isCreative()`(플레이어)                     | 창의 모드이면 true                                 |
| `addExperienceLevel(n)`(플레이어)            | 플레이어에게 경험치 레벨 n개를 줍니다              |
| `getTags()`(플레이어)                        | 플레이어의 태그, `addStage`가 설정한 것을 포함     |

아이템 스택(예: `player.getHeldItemMainhand()` 또는 `drops.stack(0)`)은 `getCount()`로 개수를, `isEmpty()`로 아이템이 없으면 true를, `getItem().getRegistryName()`으로 아이템 id를, `getDisplayName()`으로 이름을 얻습니다.

일반 값:

| 이름         | 이벤트                                                | 설명                                                                                                                                     |
| ------------ | ----------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | 피해를 입힌 엔티티입니다. 추락, 화염 등의 피해라면 `null`입니다. 사용하기 전에 `null`인지 확인하세요                                     |
| `damageType` | `entity_hurt`, `loot_drop`                            | `player`, `mob`, `fall`, `lava`, `drown` 같은 텍스트                                                                                     |
| `amount`     | `entity_hurt`                                         | 피해량, 숫자                                                                                                                             |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | 차원 번호. 오버월드는 `0`, 네더는 `-1`, 엔드는 `1`입니다. `portway_travel`에서는 포털웨이 블록 id이며, 아이템이면 `from`은 비어 있습니다 |
| `from`, `to` | `entity_phase`                                        | 단계 번호. 기본 단계는 `0`, 첫 번째 단계는 `1`입니다                                                                                     |
| `tick`       | `server_tick`, `entity_tick`                          | 월드 시간입니다. `server_tick`에서는 오버월드의 것입니다                                                                                 |
| `event`      | `mod_event`                                           | `class`에 지정된 클래스의 이벤트 객체입니다. 읽을 수 있는 메서드를 쓸 수 있습니다                                                        |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | 드롭 목록입니다. 이벤트 종류 표 아래를 보세요                                                                                            |
| `hurt`       | `entity_hurt`                                         | 피해 객체입니다. 이벤트 종류 표 아래를 보세요                                                                                            |
| `swept`      | `map_reset`                                           | 초기화로 제거된 개체 수입니다                                                                                                            |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | 게이트 키입니다                                                                                                                          |
| `portal`     | `portal_lit`, `portal_travel`                         | 포털 블록의 id입니다                                                                                                                     |
| `portway`    | `portway_activate`, `portway_travel`                  | 포털웨이의 블록 id입니다                                                                                                                 |
| `network`    | `portway_activate`, `portway_travel`                  | 포털웨이의 네트워크입니다                                                                                                                |
| `container`  | `container_open`                                      | 컨테이너 블록의 id입니다                                                                                                                 |
| `board`      | `board_move`, `board_end`                             | `game board start`가 설정한 판의 이름입니다                                                                                              |
| `game`       | `board_move`, `board_end`                             | 게임 파일 이름입니다. 예를 들면 `chess`입니다                                                                                            |
| `side`       | `board_move`                                          | 움직인 쪽의 이름입니다                                                                                                                   |
| `piece`      | `board_move`                                          | 움직인 기물의 이름입니다                                                                                                                 |
| `winner`     | `board_end`                                           | 이긴 쪽의 이름이며, 무승부이면 `draw`입니다                                                                                              |
| `reason`     | `board_end`                                           | 게임이 끝난 방식입니다. 예를 들면 `checkmate`, `resign` 또는 `time`입니다                                                                |
| `table`      | `loot_roll`                                           | 굴려진 전리품 테이블의 id입니다. 예를 들면 `minecraft:chests/simple_dungeon`입니다                                                       |
| `targetType` | `loot_roll`                                           | 테이블의 용도입니다: `chest`, `block`, `entity`, `fishing` 또는 `other`이며, 경로의 앞부분으로 정해집니다                                |
| `card`       | `card_show`                                           | 카드 규칙 키입니다                                                                                                                       |
| `dimension`  | `entity_tick`                                         | 엔티티가 있는 차원 번호이며, 오버월드는 `0`입니다                                                                                        |
| `shooter`    | `projectile_hit`                                      | 발사체를 쏜 엔티티이며, 없으면 `null`입니다                                                                                              |
| `target`     | `projectile_hit`                                      | 발사체가 맞은 엔티티이며, 블록에 맞았으면 `null`입니다                                                                                   |
| `hit`        | `projectile_hit`                                      | 발사체가 맞은 것: `"entity"` 또는 `"block"`                                                                                              |
| `facing`     | `block_interact`, 아이템 스크립트                     | 면을 글로 나타낸 값입니다: `down`, `up`, `north`, `south`, `west` 또는 `east`                                                            |

`rdpl.level`은 서버 월드입니다. `rdpl.level.getBlockState(pos)`는 블록 상태를 돌려주고, `rdpl.level.getTotalWorldTime()`은 월드 시간을 돌려주며, `rdpl.level.getMoonPhase()`는 0에서 7 사이의 달 위상을 돌려줍니다. `0`은 보름달, `4`는 삭이며, 이는 스폰 조건의 `moonPhases`가 쓰는 숫자와 같습니다.

### 오류가 기록되는 곳

모든 스크립트 메시지는 게임 폴더의 `logs/rdpl.log`에 기록됩니다. 실패한 스크립트는 게임을 멈추지 않으며, 다른 스크립트도 멈추지 않습니다. 줄에 나오는 이름은 파일이면 `<namespace>:<path>`(예: `shrine:scripts/chest_broken.js`), 인라인 스크립트이면 `<entry file id>#<number>` 형식입니다.

| 경우                                     | 기록되는 줄                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 파일이 지정되었지만 없음                 | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| 컴파일 오류(오타, `class`)               | `Script <name> did not compile: <message>`, 그리고 스크립트는 다음 리로드까지 건너뜁니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| 실행 오류                                | `Script <name> failed: <message>`, 이어서 줄 번호가 있는 스크립트 스택                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| 시간 제한 초과                           | `Script <name> took longer than 50 ms, stopped`, `timeLimitMs`가 다르게 정하지 않으면 50 ms이고, 클라이언트 스크립트는 5 ms입니다                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| 꺼짐                                     | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, 스크립트가 연속으로 세 번 실패하거나 시간을 넘길 때 기록됩니다. 정상 실행이 한 번 나오면 횟수는 다시 0부터 셉니다. `<side>`는 `server` 또는 `client`입니다. 서버에서는 `disableOnError` 설정이 어떤 종류를 이렇게 끌지 정합니다. 비워 두면 `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn`, `player_login`을 뺀 모든 종류가 꺼집니다. 클라이언트 스크립트는 항상 꺼지며, 그 사실은 기록으로만 남습니다 |
| Java 클래스 없음                         | `Script <name> failed: The class <name> was not found`, `java(className)`이 존재하지 않는 클래스를 가리킬 때                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| 이 사이드에서 쓸 수 없는 클래스          | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, 클래스가 전용 서버에 없는 다른 클래스(예: 클라이언트 전용 코드)를 가리킬 때                                                                                                                                                                                                                                                                                                                                                                              |
| 인터페이스가 아님                        | `Script <name> failed: rdpl.implement: <interface> is not an interface`, `rdpl.implement`가 인터페이스가 아닌 클래스를 가리킬 때                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| 인터페이스 없음                          | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, `rdpl.implement`가 존재하지 않는 클래스를 가리킬 때                                                                                                                                                                                                                                                                                                                                                                                                                                |
| 함수 없는 구현 메서드                    | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, 테이블에 없는 메서드가 호출되었고 인터페이스에 기본 구현도 없을 때                                                                                                                                                                                                                                                                                                                                                                           |
| 서버 스레드 밖의 구현 메서드             | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, 호출은 0, false 또는 null을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                            |
| 잘못된 타입을 돌려준 구현 메서드         | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, 호출은 0, false 또는 null을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                               |
| 예약된 함수 실패                         | `Script scheduled function of <name> took longer than 50 ms, stopped`, 또는 `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| 예약 함수가 너무 많음                    | `Script scheduler: too many scheduled script functions, dropped`, 한 번만 기록됩니다. 그 뒤 `rdpl.schedule`은 큐가 빌 때까지 로그 줄 없이 함수를 더 버립니다                                                                                                                                                                                                                                                                                                                                                                                                        |
| 한 스크립트의 예약 함수가 너무 많음      | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, 큐가 빌 때까지 스크립트마다 한 번씩 기록됩니다. `N`은 `maxScheduledPerScript`이며, 그 뒤의 함수는 로그 줄 없이 버려집니다                                                                                                                                                                                                                                                                                                                                                              |
| 틱 예산 초과                             | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, 틱마다 한 번 기록됩니다. `N`은 `tickBudgetMs`입니다. 그 뒤에 시작될 스크립트 실행은 다음 틱까지 건너뛰며, 실행 시점이 된 예약 함수는 큐에서 기다립니다                                                                                                                                                                                                                                                                                                                              |
| `errorLogLimit` 초과                     | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, 스크립트마다 한 번, `N`번째 뒤의 첫 오류에서 기록됩니다. `N`은 `errorLogLimit`입니다                                                                                                                                                                                                                                                                                                                                                                                  |
| `when` 스크립트가 실패하거나 시간을 넘김 | `Entry <id> is held back: its when script <name> failed`, 제작 규칙이면 이 줄이고, `The when script <name> failed, so the entry it gates is held back`, 카드, 구역, 이벤트면 이 줄입니다. 항목은 건너뛰고 팩의 나머지는 계속 실행됩니다                                                                                                                                                                                                                                                                                                                             |
| 항목을 로드하지 못함                     | `<file id>: <reason>, ignoring it`, 이유는 이벤트 및 레지스트리 표 아래에 나열됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

컴파일되지 않은 스크립트는 `/rdplserver reload` 전까지 건너뛰므로, 파일을 고친 뒤 다시 불러오세요. 스크립트에서 `Packages`를 쓰는 것은 거부가 아닙니다. 그 이름은 거기에 없으므로, 로그에는 참조 오류와 함께 `Script <name> failed:`가 남습니다.

### 스크립트 이벤트

`<namespace>/scripts/events/*.json`

파일 이름은 자유롭게 정할 수 있습니다. 읽히는 것은 폴더뿐이며, 여러 파일은 겹쳐 적용됩니다. 파일 하나가 항목 하나입니다. 들을 이벤트, 선택적인 필터, 이벤트가 일어날 때 실행할 스크립트를 적습니다.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| 키            | 필수                             | 값                                                     | 기본값                                    | 설명                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------- | -------------------------------- | ------------------------------------------------------ | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`    | 아니요                           | 문자열 목록                                            | 없음                                      | 모든 정의에서와 같이 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션입니다                                                                                                                                                                                                                                                                                                        |
| `event`       | 예                               | 이벤트 종류                                            | 없음                                      | 들을 이벤트입니다. 아래 표에서 고릅니다                                                                                                                                                                                                                                                                                                                                                    |
| `every`       | 아니요                           | 정수, 틱                                               | `1`; `player_tick`과 `server_tick`은 `20` | 월드 시간이 이 값의 배수인 틱에만 실행합니다. 스크립트가 실행되기 전에 확인합니다. 1보다 작으면 로그에 남기고 항목을 건너뜁니다                                                                                                                                                                                                                                                            |
| `filter`      | 아니요                           | 객체                                                   | 전부                                      | 맞는 이벤트에만 스크립트를 실행합니다. 스크립트가 실행되기 전에 확인하며, 아래의 필터 키를 보세요                                                                                                                                                                                                                                                                                          |
| `script`      | 아니요                           | 텍스트                                                 | 없음                                      | 실행할 인라인 JavaScript입니다                                                                                                                                                                                                                                                                                                                                                             |
| `scriptFile`  | 아니요                           | 경로                                                   | 없음                                      | 같은 네임스페이스의 `scripts/` 아래 경로이며 `.js`로 끝납니다                                                                                                                                                                                                                                                                                                                              |
| `class`       | `mod_event`만                    | 텍스트                                                 | 없음                                      | `mod_event` 항목이 듣는 이벤트 클래스의 전체 이름입니다. 아래를 보세요                                                                                                                                                                                                                                                                                                                     |
| `bus`         | `mod_event`만                    | 텍스트                                                 | `forge`                                   | 클래스가 발행되는 이벤트 버스입니다: `forge`, `terrain_gen` 또는 `ore_gen`. 아래를 보세요                                                                                                                                                                                                                                                                                                  |
| `subclasses`  | `mod_event`만                    | 불리언                                                 | `false`                                   | `true`이면 `class`를 상속한 모든 이벤트 클래스에 대해서도 항목을 실행합니다                                                                                                                                                                                                                                                                                                                |
| `hook`        | `mod_event`만                    | 객체                                                   | 없음                                      | Forge 이벤트 대신 다른 모드의 메서드로 이벤트를 받습니다. `class`를 대신하며, 아래 "Forge 버스 밖의 훅"을 보세요                                                                                                                                                                                                                                                                           |
| `when`        | 아니요                           | 객체                                                   | 없음                                      | 다른 파일의 조건과 같으며, 대화의 `when`처럼 `advancement`, `dimension`, `objective`가 있는 `scoreAtLeast`, `team`, `data`, `gate` 등입니다. 이벤트의 플레이어에 대해 확인하며, 플레이어가 없는 이벤트는 `when`을 절대 통과하지 못합니다                                                                                                                                                   |
| `runs`        | 아니요                           | 텍스트                                                 | 없음                                      | 플레이어를 대상으로 시작합니다: `mypack:name`은 함수를 실행하고, `card:<id>`는 카드를 보여 주고, `dialog:<id>`는 대화를 열고, `command:<line>`은 명령을 실행합니다. 팩 명령도 포함합니다. `runsFor`와 `runsAs`로 시작 대상을 바꿀 수 있습니다. 플레이어가 없으면 함수는 이벤트 위치에서 실행되며, 카드나 대화는 `runsFor`가 `everyone`, `dimension`, `claim`이 아니면 로드할 때 거부됩니다 |
| `runsFor`     | 아니요                           | `player`, `team`, `dimension`, `everyone` 또는 `claim` | `player`                                  | `runs`가 시작되는 대상입니다. 올바른 `runs`가 필요하며, 값이 잘못되었거나 `runs`가 없으면 항목을 건너뜁니다. 플레이어가 없는 이벤트에서 카드나 대화를 보이려면 `everyone`, `dimension`, `claim`이 필요하며, `team`은 안 됩니다. 팀이 없는 플레이어는 한 명짜리 팀으로 칩니다                                                                                                               |
| `runsAs`      | 아니요                           | `player` 또는 `entity`                                 | `player`                                  | `runs`가 어떤 주체로 시작되는지 정합니다. 올바른 `runs`가 필요하며, 값이 잘못되었거나 `runs`가 없으면 항목을 건너뜁니다                                                                                                                                                                                                                                                                    |
| `cancel`      | 아니요                           | 불리언                                                 | `false`                                   | 가능한 곳에서 이벤트를 멈춥니다. 아래 이벤트별로 나열하며, 멈출 수 없는 이벤트에서는 로그에 남기고 무시합니다                                                                                                                                                                                                                                                                              |
| `deny`        | 아니요                           | 텍스트                                                 | 없음                                      | `when`이 실패하면 플레이어에게 보입니다. 메시지 줄로 보이거나, `card:<id>`이면 카드로 보입니다. 항목마다 최대 2초에 한 번 보입니다                                                                                                                                                                                                                                                         |
| `denyCancels` | 아니요                           | 불리언                                                 | `false`                                   | `when`이 실패하면 이벤트를 취소합니다. `when`과 취소할 수 있는 이벤트가 필요합니다                                                                                                                                                                                                                                                                                                         |
| `saveHealth`  | 아니요                           | `0`보다 큰 숫자                                        | 없음                                      | `cancel` 또는 `denyCancels`가 있는 `entity_death`에서, 저장된 엔티티가 남기는 체력입니다                                                                                                                                                                                                                                                                                                   |
| `priority`    | `class`가 있는 `mod_event`에서만 | `highest`, `high`, `normal`, `low` 또는 `lowest`       | `low`                                     | 이벤트를 듣는 우선순위입니다                                                                                                                                                                                                                                                                                                                                                               |

`script`와 `scriptFile`이 둘 다 있는 항목은 건너뛰고 오류로 로그에 남깁니다. 항목에는 `runs`, `cancel`, 스크립트 중 하나 이상이 있어야 하며, 없으면 건너뛰고 로그에 남깁니다. `when`이 실패하면 `runs`, `cancel`, 스크립트를 모두 건너뜁니다. 이때 `denyCancels`가 있는 항목은 이벤트를 취소합니다. `when` 스크립트가 실패하거나, 시간을 넘기거나, 컴파일되지 않으면 거짓으로 칩니다. 그래서 항목은 같은 방식으로 건너뛰어지며, 로그에 그 이름이 남습니다.

`assets/<namespace>/scripts/events/`에 두는 `detector_change` 항목:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

필터 키:

| 키            | 값                                                                 | 맞는 것                                                                                                                                  |
| ------------- | ------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | 차원 id 또는 그 목록                                               | 이벤트가 일어나는 차원                                                                                                                   |
| `block`       | 블록 id 또는 `#` 형식                                              | 놓이거나 부서진 블록                                                                                                                     |
| `detector`    | 감지기 이름 또는 그 목록                                           | 레드스톤 변화를 겪은 블록의 `detector` 이름                                                                                              |
| `entity`      | 엔티티 id                                                          | 이벤트가 관련된 엔티티                                                                                                                   |
| `item`        | 아이템 id 또는 `#` 형식                                            | 플레이어, 공격자 또는 설치자의 주 손에 든 아이템. 아래를 보세요                                                                          |
| `biomes`      | 생물 군계 이름, 또는 그 목록                                       | 이벤트 위치의 생물 군계이며, 카드 규칙의 `biomes`와 같은 이름을 씁니다                                                                   |
| `raid`        | 습격 id, 또는 그 목록                                              | 이벤트와 관련된 습격이며, `raid_start`, `raid_wave`, `raid_end`에서 씁니다. 네임스페이스가 없는 이름은 팩 파일의 네임스페이스를 따릅니다 |
| `caveRegions` | 동굴 지역 키, 또는 그 목록                                         | 이벤트 위치의 동굴 지역입니다. 네임스페이스가 없는 키는 팩 파일의 네임스페이스를 따릅니다                                                |
| `game`        | 게임 파일 이름, 또는 그 목록                                       | 이벤트가 관련된 보드 게임입니다. `board_move`와 `board_end`에서 쓰며, 게임 파일 이름과 같이 적습니다. 예: `chess`                        |
| `command`     | 명령 이름                                                          | 명령 이름, `command_run`에서 씁니다                                                                                                      |
| `advancement` | 발전 과제 id                                                       | 발전 과제 id, `advancement`에서 씁니다                                                                                                   |
| `button`      | `left` 또는 `right`                                                | 마우스 버튼, `block_click`에서 씁니다                                                                                                    |
| `keybind`     | 키 바인드 id, 예: `mypack:board`                                   | 눌린 키 바인드, `key_press`에서 씁니다. 키 바인드 파일을 보세요                                                                          |
| `stage`       | 스테이지 이름, 또는 목록                                           | 바뀐 스테이지입니다, `stage_change`에서 씁니다                                                                                           |
| `change`      | `added` 또는 `removed`                                             | 스테이지가 추가되었는지 제거되었는지입니다, `stage_change`에서 씁니다                                                                    |
| `food`        | `true`                                                             | 아이템이 모든 음식입니다. `item`이 쓰이는 곳이면 어디서든 동작합니다                                                                     |
| `kinds`       | `living`, `projectile`, `arrow` 또는 `nonliving`, 또는 이들의 목록 | `entity_spawn`에만 쓰는 엔티티의 종류입니다. 없으면 `living`만 맞고, 팩 몹은 living으로 칩니다                                           |
| `team`        | 팀 이름 또는 그 목록                                               | 이벤트가 다루는 플레이어나 엔티티의 팀입니다                                                                                             |
| `claim`       | 플레이어 또는 팀 이름, 또는 그 목록                                | 이벤트 위치에 있는 클레임의 소유자입니다                                                                                                 |
| `structure`   | 구조물 이름 또는 그 목록                                           | 이벤트 위치에 있는 구조물입니다                                                                                                          |
| `season`      | 계절 이름 또는 그 목록                                             | 현재 계절입니다                                                                                                                          |
| `gate`        | 게이트 키 또는 그 목록                                             | `gate_` 이벤트의 게이트입니다                                                                                                            |
| `portal`      | 블록 id 또는 그 목록                                               | `portal_lit`과 `portal_travel`의 포털 블록입니다                                                                                         |
| `portway`     | 블록 id 또는 그 목록                                               | `portway_` 이벤트의 포웨이 블록입니다                                                                                                    |
| `network`     | 네트워크 이름 또는 그 목록                                         | `portway_refused`와 `portway_arrive`의 네트워크입니다                                                                                    |
| `container`   | 블록 id 또는 그 목록                                               | `container_open`과 `container_close`의 컨테이너 블록입니다                                                                               |
| `table`       | 전리품 테이블 id 또는 그 목록                                      | `loot_roll`의 전리품 테이블입니다                                                                                                        |
| `targetType`  | `chest`, `block`, `entity`, `fishing` 또는 `other`, 또는 그 목록   | `loot_roll`의 전리품 테이블 종류입니다                                                                                                   |
| `zone`        | 구역 이름 또는 그 목록                                             | `zone_denied`의 구역입니다                                                                                                               |
| `lock`        | 잠금 이름 또는 그 목록                                             | `item_lock_hit`의 아이템 잠금입니다                                                                                                      |
| `group`       | 턴 그룹 이름 또는 그 목록                                          | `turn_start`와 `turn_end`의 턴 그룹입니다                                                                                                |
| `data`        | 데이터 키 또는 그 목록                                             | 바뀐 데이터이며 `data_change`에 해당합니다                                                                                               |

블록이 없는 이벤트는 `block` 필터와 절대 맞지 않으므로, `block` 키가 있는 `entity_hurt`, `entity_spawn`, `entity_despawn`, `player_login` 항목은 절대 실행되지 않습니다.

`item` 필터는 다음 손을 확인합니다:

- `entity_hurt`: 공격자의 주 손이며, 공격자는 몹일 수 있습니다.
- `block_break`와 `player_login`: 플레이어의 주 손입니다.
- `block_place`: 플레이어가 블록을 놓을 때 쓴 손입니다. 설치자가 플레이어가 아니면 설치자의 주 손입니다.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`와 `trade`: 이벤트와 관련된 스택이며, 사용, 제작, 줍기, 버리기 또는 거래로 받은 아이템 스택입니다. `block_harvest`와 `weight_tier`: 플레이어의 주 손입니다.

모든 이벤트 종류는 아래 값과 함께 `pos`, `entity`, `player`, `item`을 받으므로, 스크립트는 자신이 어느 이벤트에서 실행되는지 알 필요가 없습니다. `pos`는 이벤트의 위치입니다(`server_tick`과 `map_reset`에서는 월드 원점입니다). `entity`는 이벤트와 관련된 개체 또는 `null`입니다. `player`는 그 개체가 플레이어이면 그 개체이고, 그렇지 않으면 공격자나 처치자처럼 이벤트 뒤에 있는 플레이어 또는 `null`입니다. `item`은 `item` 필터가 검사하는 스택이며, 없으면 비어 있습니다. 아래 값은 이벤트가 스스로 덧붙이거나 이름 붙이는 값입니다. `mod_event`는 이벤트에서 같은 네 값을 받습니다.

이벤트 종류:

| 이벤트               | 발생 시점                                                                                                                                                                                                                                                                | 스크립트가 받는 값                                                                                                                         | `"cancel"` 작동                       |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------- |
| `block_place`        | 블록이 놓일 때                                                                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `entity`(놓은 쪽)                                                                                                  | 예                                    |
| `block_break`        | 플레이어가 블록을 부술 때                                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `player`                                                                                                           | 예                                    |
| `entity_hurt`        | 플레이어를 포함한 살아 있는 엔티티가 피해를 받기 직전입니다. 그 피해에 무적이거나, 이미 죽었거나, 화염 피해에 대해 화염 저항이 있는 엔티티에는 발생하지 않습니다                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                       | 예                                    |
| `entity_spawn`       | 몹이 처음으로 월드에 들어올 때(플레이어 제외)                                                                                                                                                                                                                            | `rdpl`, `entity`                                                                                                                           | 예, 그리고 엔티티는 나타나지 않습니다 |
| `entity_despawn`     | 몹이 디스폰될 때, 또는 엔티티 변형의 시간제 제거가 그것을 끝낼 때                                                                                                                                                                                                        | `rdpl`, `entity`                                                                                                                           | 예                                    |
| `player_login`       | 플레이어가 접속할 때                                                                                                                                                                                                                                                     | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `player_tick`        | 플레이어마다 `every` 틱마다, 틱이 끝난 뒤                                                                                                                                                                                                                                | `rdpl`, `player`, `pos`                                                                                                                    | 아니요                                |
| `server_tick`        | 서버에서 `every` 틱마다 한 번, 틱이 끝난 뒤                                                                                                                                                                                                                              | `rdpl`(오버월드), `tick`(월드 시간)                                                                                                        | 아니요                                |
| `dimension_change`   | 플레이어가 다른 차원에 도착했을 때                                                                                                                                                                                                                                       | `rdpl`, `player`, `from`, `to`(차원 번호)                                                                                                  | 아니요                                |
| `loot_drop`          | 몹이 죽고 떨어뜨린 것이 나타나려 할 때(`"cancel"`이면 떨어뜨린 것을 비웁니다)                                                                                                                                                                                            | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                        | 예                                    |
| `entity_travel`      | 엔티티가 다른 차원으로 가려 할 때                                                                                                                                                                                                                                        | `rdpl`, `entity`, `from`, `to`(차원 번호)                                                                                                  | 예, 엔티티는 제자리에 남습니다        |
| `rocket_launch`      | 로켓(Galacticraft, Extra Planets 또는 GalaxySpace)이 우주로 떠날 때입니다. 발사 관제기가 게이트와 등급 검사를 통과시킨 뒤 발사하는 경우(`"cancel"`이면 되돌립니다), 또는 행성 지도로 가는 경우입니다(`to`는 현재 차원이며, cancel은 무시됩니다)                          | `rdpl`, `entity`(로켓), `rocket`(같은 값), `player`(탑승자, 무인 로켓이면 비어 있음), `from`, `to`                                         | 예, 그리고 로켓이 되돌아갑니다        |
| `rocket_land`        | 로켓(Galacticraft, ExtraPlanets 또는 GalaxySpace)이 비행을 마치고 착륙장에 내렸을 때입니다                                                                                                                                                                               | `rdpl`, `entity`(로켓), `player`(탑승자, 무인이면 비어 있음), `to`(착륙한 차원)                                                            | 아니요                                |
| `mod_event`          | `class`가 가리키는 이벤트가 서버에서 일어날 때                                                                                                                                                                                                                           | `rdpl`, `event`, `player`                                                                                                                  | 예, 취소할 수 있는 이벤트일 때        |
| `pregen_done`        | 사전 생성이 끝났을 때입니다. 중지된 사전 생성은 발생시키지 않습니다                                                                                                                                                                                                      | `rdpl`                                                                                                                                     | 아니요                                |
| `map_reset`          | 맵 초기화가 끝났을 때입니다                                                                                                                                                                                                                                              | `rdpl`, `swept`                                                                                                                            | 아니요                                |
| `firework_burst`     | `firework`가 있는 아이템의 로켓이 터질 때입니다                                                                                                                                                                                                                          | `rdpl`, `firework`, `pos`                                                                                                                  | 아니요                                |
| `bell_ring`          | 팩의 종 블록이 울리려 할 때입니다. 클릭, 발사체 또는 레드스톤으로 울리며(`"cancel"`이면 울리지 않습니다)                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`(아무도 울리지 않았으면 없음)                                                                              | 예, 그리고 종은 조용해집니다          |
| `portal_lit`         | 차원 포털 틀에 불이 붙을 때입니다. 점화기 또는 유체로 붙습니다                                                                                                                                                                                                           | `rdpl`, `pos`(첫 포털 블록), `player`(유체이면 없음), `portal`                                                                             | 아니요                                |
| `portal_travel`      | 플레이어가 차원 포털 블록을 통과할 때입니다                                                                                                                                                                                                                              | `rdpl`, `pos`, `player`, `portal`                                                                                                          | 아니요                                |
| `gate_unlock`        | 게이트가 플레이어에게 열릴 때입니다. `gate_open`과 같은 순간입니다                                                                                                                                                                                                       | `rdpl`, `player`, `gate`                                                                                                                   | 아니요                                |
| `gate_refused`       | 게이트가 플레이어를 되돌려 보낼 때                                                                                                                                                                                                                                       | `rdpl`, `player`, `gate`                                                                                                                   | 아니요                                |
| `portway_activate`   | 플레이어가 포털웨이를 우클릭해 활성화할 때                                                                                                                                                                                                                               | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                              | 아니요                                |
| `portway_travel`     | 포털웨이 이동이 모든 검사를 통과해 곧 일어나려 할 때                                                                                                                                                                                                                     | `rdpl`, `player`, `from` (떠나는 포털웨이, 아이템이면 비어 있음), `to` (목표), `portway` (목표), `network`                                 | 예, 이동이 거부됩니다                 |
| `board_move`         | 보드 게임에서 플레이어나 컴퓨터가 수를 둘 때                                                                                                                                                                                                                             | `rdpl`, `pos`, `player` (움직인 쪽을 가진 첫 온라인 소유자, 컴퓨터가 움직였으면 비어 있음), `board`, `game`, `side`, `from`, `to`, `piece` | 아니요                                |
| `board_end`          | 보드 게임이 결과, 기권, 합의 또는 시계로 끝날 때입니다. `game board end`로 보드를 끝내면 발생하지 않습니다                                                                                                                                                               | `rdpl`, `pos`, `board`, `game`, `winner` (진영 이름 또는 `draw`), `reason`                                                                 | 아니요                                |
| `container_open`     | 플레이어가 팩 컨테이너 블록을 열 때                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `container`                                                                                                       | 예                                    |
| `gate_open`          | 플레이어에게 게이트가 열릴 때                                                                                                                                                                                                                                            | `rdpl`, `player`, `gate`                                                                                                                   | 아니요                                |
| `card_show`          | 카드 규칙이 플레이어에게 카드를 보여 줄 때                                                                                                                                                                                                                               | `rdpl`, `player`, `card`                                                                                                                   | 아니요                                |
| `hearts_change`      | 플레이어에게 하트 보상이나 손실이 주어졌을 때                                                                                                                                                                                                                            | `rdpl`, `player`, `reward` (항목의 `id`), `loss`                                                                                           | 아니요                                |
| `player_downed`      | 플레이어가 죽는 대신 쓰러질 때입니다. 쓰러짐 항목 참고                                                                                                                                                                                                                   | `rdpl`, `player`, `by` (타격을 가한 엔티티, 없으면 비어 있음)                                                                              | 아니요                                |
| `player_revived`     | 쓰러진 플레이어가 팀원에 의해 소생될 때                                                                                                                                                                                                                                  | `rdpl`, `player`, `by` (소생시킨 사람)                                                                                                     | 아니요                                |
| `exposure_level`     | 플레이어의 위험 요소 노출 단계가 올라가거나 내려갈 때                                                                                                                                                                                                                    | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                   | 아니요                                |
| `order_done`         | 작업 주문이 완료될 때입니다. 보상을 받는 플레이어마다 한 번씩 발생합니다                                                                                                                                                                                                 | `rdpl`, `player`, `sign` (주문의 `sign` 단어)                                                                                              | 아니요                                |
| `round_start`        | 팀이 배치된 뒤 라운드가 열릴 때                                                                                                                                                                                                                                          | `rdpl`                                                                                                                                     | 아니요                                |
| `round_end`          | 시간, 점수, 승자 또는 초기화 중 무엇으로든 라운드가 끝날 때                                                                                                                                                                                                              | `rdpl`, `objective` (끝난 목표), `winner` (이긴 팀이나 플레이어의 표시 이름, 없으면 비어 있음)                                             | 아니요                                |
| `team_join`          | 명령, 카드, 선택 또는 추첨으로 플레이어가 팀에 들어갈 때                                                                                                                                                                                                                 | `rdpl`, `player`, `team` (팀 이름), `teamName` (팀의 표시 이름)                                                                            | 아니요                                |
| `team_leave`         | 다른 팀으로 옮기는 경우를 포함해 플레이어가 팀을 떠날 때                                                                                                                                                                                                                 | `rdpl`, `player`, `team` (팀 이름), `teamName` (팀의 표시 이름)                                                                            | 아니요                                |
| `intro_done`         | 플레이어가 월드 인트로를 마쳤을 때                                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `player_logout`      | 플레이어가 떠날 때                                                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `player_respawn`     | 플레이어가 리스폰했을 때                                                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `player_death`       | 플레이어가 사망할 때                                                                                                                                                                                                                                                     | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                 | 아니요                                |
| `entity_death`       | 플레이어가 아닌 살아 있는 엔티티가 사망할 때                                                                                                                                                                                                                             | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                 | 예                                    |
| `entity_phase`       | 엔티티 변형이 다른 체력 단계로 넘어가거나 기본 형태로 돌아갈 때입니다. 단계 항목 참고. 플레이어에게는 발생하지 않습니다                                                                                                                                                  | `rdpl`, `entity`, `from`, `to` (단계 번호, 기본 형태는 `0`)                                                                                | 아니요                                |
| `entity_tick`        | 플레이어가 아닌 로드된 엔티티마다 `every` 틱(20)에 한 번씩 발생합니다. 필터: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                              | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                               | 아니요                                |
| `projectile_hit`     | 화살, 화염구 또는 던진 아이템이 엔티티나 블록에 맞을 때입니다. `entity`는 발사체이므로 `entity` 필터는 `minecraft:arrow`처럼 발사체를 지정합니다. 필터: `entity`, `dimension`, `biomes`                                                                                  | `rdpl`, `entity`(발사체), `shooter`, `target`, `hit`(`"entity"` 또는 `"block"`), `pos`, `player`(플레이어가 쏜 경우)                       | 예, 그리고 충돌이 멈춥니다            |
| `block_interact`     | 플레이어가 블록을 우클릭할 때                                                                                                                                                                                                                                            | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                         | 예                                    |
| `item_use`           | 플레이어가 공중이나 블록을 향해 아이템으로 우클릭할 때입니다. 블록 클릭은 블록에 대해 한 번, 아이템에 대해 다시 한 번 발생할 수 있습니다                                                                                                                                 | `rdpl`, `pos`(공중 클릭이면 null), `player`, `item`, `hand`, 그리고 블록을 클릭했을 때는 `state`                                           | 예                                    |
| `block_click`        | 플레이어가 블록을 좌클릭 또는 우클릭할 때(`"cancel"`이면 멈춥니다)                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                         | 예                                    |
| `entity_interact`    | 플레이어가 엔티티를 우클릭할 때(`"cancel"`이면 멈춥니다)                                                                                                                                                                                                                 | `rdpl`, `entity`, `player`, `hand`                                                                                                         | 예                                    |
| `chat`               | 플레이어가 채팅 메시지를 보낼 때. 텍스트 `"cancel"`을 돌려주는 스크립트는 메시지를 취소하며, 그 밖에 돌려준 텍스트는 메시지를 대신합니다                                                                                                                                 | `rdpl`, `player`, `message`                                                                                                                | 예                                    |
| `command_run`        | 명령이 실행되려 할 때(`"cancel"`이면 멈춥니다)                                                                                                                                                                                                                           | `rdpl`, `command`, `args`, `sender`, `player`(플레이어가 보냈을 때)                                                                        | 예                                    |
| `explosion`          | 폭발이 블록을 부수려 할 때. `"cancel"`이면 블록을 남기며, 엔티티는 여전히 피해를 받습니다                                                                                                                                                                                | `rdpl`, `pos`, `blocks`, `entity`                                                                                                          | 예                                    |
| `advancement`        | 플레이어가 발전 과제를 얻을 때                                                                                                                                                                                                                                           | `rdpl`, `player`, `id`                                                                                                                     | 아니요                                |
| `container_close`    | 플레이어가 팩 컨테이너 블록을 닫을 때                                                                                                                                                                                                                                    | `rdpl`, `pos`, `player`, `container`                                                                                                       | 아니요                                |
| `inventory_change`   | 플레이어 인벤토리의 슬롯이 바뀔 때. 상자 같은 창이 열려 있으면 변화는 그 창이 닫힐 때 보고됩니다                                                                                                                                                                         | `rdpl`, `player`, `slot`, `item`                                                                                                           | 아니요                                |
| `server_started`     | 서버가 시작되었을 때                                                                                                                                                                                                                                                     | `rdpl`(오버월드)                                                                                                                           | 아니요                                |
| `server_stopping`    | 서버가 곧 멈출 때                                                                                                                                                                                                                                                        | `rdpl`(오버월드)                                                                                                                           | 아니요                                |
| `level_tick`         | 각 차원에서 `every` 틱마다(20)                                                                                                                                                                                                                                           | `rdpl`, `tick`, `dimension`                                                                                                                | 아니요                                |
| `detector_change`    | `detector` 키가 있는 팩 블록의 레드스톤 전력이 켜지거나 꺼질 때. 필터: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                         | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                              | 아니요                                |
| `block_random_tick`  | 블록이 무작위 틱을 받을 때                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`                                                                                                                     | 아니요                                |
| `block_fall_start`   | 블록이 떨어지기 시작할 때                                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `entity`                                                                                                           | 아니요                                |
| `block_fall_end`     | 떨어지던 블록이 착지하여 착지 지점에 놓일 때. 블록이 대신 부서지면 발생하지 않습니다                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity`                                                                                                           | 아니요                                |
| `block_pick`         | 크리에이티브 플레이어가 가운데 버튼으로 블록을 고를 때                                                                                                                                                                                                                   | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                   | 아니요                                |
| `loot_roll`          | 전리품 테이블이 굴려져서 그 드롭이 나타나려 할 때. 상자, 블록, 몹 또는 낚시 전리품입니다. `"cancel"`이면 드롭을 비웁니다                                                                                                                                                 | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                          | 예, 그리고 드롭을 비웁니다            |
| `item_consume`       | 음식을 먹거나 음료를 마시는 등 플레이어가 아이템 사용을 마칠 때                                                                                                                                                                                                          | `rdpl`, `player`, `item`, `phase` (`"start"` 또는 `"finish"`)                                                                              | `start`일 때 예                       |
| `item_craft`         | 플레이어가 조합대나 화로에서 제작되거나 제련된 아이템을 꺼낼 때                                                                                                                                                                                                          | `rdpl`, `player`, `item`, `source` (`"craft"` 또는 `"smelt"`)                                                                              | 아니요                                |
| `item_pickup`        | 플레이어가 떨어진 아이템을 주울 때                                                                                                                                                                                                                                       | `rdpl`, `player`, `item`, `phase` (`"before"` 또는 `"after"`)                                                                              | `before`일 때 예                      |
| `item_toss`          | 플레이어가 아이템을 버릴 때                                                                                                                                                                                                                                              | `rdpl`, `player`, `item`                                                                                                                   | 예                                    |
| `block_harvest`      | 플레이어가 우클릭으로 다 자란 작물을 수확할 때입니다. 우클릭 수확 항목 참고                                                                                                                                                                                              | `rdpl`, `pos`, `state` (수확하기 전의 작물), `player`, `fortune`, `replant`                                                                | 아니요                                |
| `trade`              | 플레이어가 주민과의 거래를 마칠 때                                                                                                                                                                                                                                       | `rdpl`, `entity` (주민), `player`, `item` (플레이어가 받은 것), `bought`, `boughtSecond`, `sold` (거래의 아이템 스택)                      | 아니요                                |
| `weight_tier`        | 플레이어의 소지 무게가 아이템 무게 규칙의 다른 단계로 넘어가거나 모든 단계 밖으로 나갈 때                                                                                                                                                                                | `rdpl`, `player`, `from`, `to` (단계 번호는 `0`부터 세며, 단계가 없으면 `-1`)                                                              | 아니요                                |
| `structure_place`    | 팩의 구조물이 월드에 기록될 때입니다. 구조물 맵, 던전 또는 마을 구획이 해당합니다. 구조물마다 한 번씩, 원점이 있는 청크에서 발생하며 월드가 생성되는 동안 실행됩니다                                                                                                     | `rdpl`, `pos` (구조물의 원점), `id` (구조물의 키), `dimension`                                                                             | 아니요                                |
| `structure_respawn`  | 리스폰하는 구조물이 초기화되었을 때입니다(`respawn` 규칙이 실행됨)                                                                                                                                                                                                       | `rdpl`, `pos` (구조물의 원점), `id` (구조물의 키), `dimension`                                                                             | 아니요                                |
| `raid_start`         | 습격이 시작될 때입니다. 플레이어는 없습니다                                                                                                                                                                                                                              | `rdpl`, `raid` (습격 id), `waves` (웨이브 수)                                                                                              | 아니요                                |
| `raid_wave`          | 습격의 웨이브가 도착할 때입니다. 플레이어는 없습니다                                                                                                                                                                                                                     | `rdpl`, `raid`, `wave` (도착한 웨이브), `waves`                                                                                            | 아니요                                |
| `raid_end`           | 습격이 승리 또는 패배로 끝날 때입니다. 플레이어는 없습니다                                                                                                                                                                                                               | `rdpl`, `raid`, `wave`, `waves`, `won` (승리면 `true`)                                                                                     | 아니요                                |
| `dialog_pick`        | 플레이어가 응답을 고를 때입니다. `sets`, `runs`, `card`, `loot`이 실행된 뒤, 대화가 다음 노드로 넘어가기 전에 발생합니다                                                                                                                                                 | `rdpl`, `dialog`, `node`, `reply` (고른 번호), `text` (응답의 텍스트)                                                                      | 아니요                                |
| `dialog_end`         | 대화가 끝날 때입니다. `closes` 함수가 실행된 뒤에 발생합니다                                                                                                                                                                                                             | `rdpl`, `dialog`, `node`                                                                                                                   | 아니요                                |
| `environment_change` | 명령이나 계절에 따라 차원의 환경이 켜지거나 꺼질 때입니다. 저장된 월드를 불러올 때는 절대 발생하지 않습니다                                                                                                                                                              | `rdpl`, `dimension`, `environment` (켜진 첫 환경, 없으면 비어 있음), `entered`와 `left` (이름 목록), `pos` (차원의 스폰 지점)              | 아니요                                |
| `dice_roll`          | `/rdplserver game` 또는 `rolls`가 있는 아이템의 굴림이 알려질 때입니다. 카드 규칙이 실행된 뒤에 발생합니다                                                                                                                                                               | `rdpl`, `pos`, `player` (콘솔이나 명령 블록이면 없음), `what`, `total`                                                                     | 아니요                                |
| `key_press`          | 플레이어가 팩의 키 바인드를 누를 때입니다. 키 바인드의 `runs`가 시작된 뒤에 발생합니다. 키 바인드의 `cooldown`이 먼저 적용되므로, 쿨다운 안의 누름은 아무것도 실행하지 않습니다. 키 바인드 파일을 보세요                                                                 | `rdpl`, `player`, `keybind` (키 바인드의 id)                                                                                               | 아니요                                |
| `stage_change`       | 명령, 스크립트 또는 다른 모드로 플레이어에게 스테이지가 추가되거나 제거될 때입니다. 팩의 태그 스테이지에서 일어나며, GameStages가 있으면 그쪽에서도 일어납니다. 실제로 바뀔 때마다 한 번씩 발생하며, 플레이어가 이미 가진 스테이지를 추가하면 아무것도 발생하지 않습니다 | `rdpl`, `player`, `stage` (스테이지 이름), `change` (`"added"` 또는 `"removed"`), `added` (추가된 스테이지면 `true`)                       | 아니요                                |
| `air_click`          | 플레이어가 허공에 왼쪽 클릭을 할 때입니다. 블록도 엔티티도 맞지 않고 팔만 휘두른 경우입니다. 주 손에 대해서만 발생하며, 같은 틱에 엔티티나 블록을 맞혔거나, 서버가 플레이어의 사거리 안에서 블록을 찾았거나, 관전자인 경우에는 발생하지 않습니다                         | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                              | 아니요                                |
| `claim_enter`        | 플레이어가 클레임에 들어올 때                                                                                                                                                                                                                                            | `rdpl`, `player`, `claim`                                                                                                                  | 아니요                                |
| `claim_leave`        | 플레이어가 클레임을 떠날 때                                                                                                                                                                                                                                              | `rdpl`, `player`, `claim`                                                                                                                  | 아니요                                |
| `claim_denied`       | 클레임이 플레이어를 막을 때                                                                                                                                                                                                                                              | `rdpl`, `player`, `claim`                                                                                                                  | 아니요                                |
| `zone_denied`        | 구역 규칙이 플레이어를 막을 때. 필터: `zone`                                                                                                                                                                                                                             | `rdpl`, `player`, `zone`                                                                                                                   | 아니요                                |
| `item_lock_hit`      | 아이템 잠금이 플레이어를 막을 때. 필터: `lock`                                                                                                                                                                                                                           | `rdpl`, `player`, `lock`, `item`(잠긴 스택)                                                                                                | 아니요                                |
| `carry_pickup`       | 플레이어가 블록을 들어 옮기려고 집을 때                                                                                                                                                                                                                                  | `rdpl`, `player`, `item`(블록)                                                                                                             | 아니요                                |
| `carry_putdown`      | 플레이어가 들고 있던 블록을 내려놓을 때                                                                                                                                                                                                                                  | `rdpl`, `player`, `item`(블록)                                                                                                             | 아니요                                |
| `soulbound_keep`     | 플레이어가 영혼 귀속 아이템을 지킬 때                                                                                                                                                                                                                                    | `rdpl`, `player`, `slot`, `item`                                                                                                           | 아니요                                |
| `sleep_start`        | 플레이어가 잠자리에 들 때                                                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `sleep_end`          | 플레이어가 깰 때                                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `first_join`         | 플레이어가 처음으로 들어올 때                                                                                                                                                                                                                                            | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `data_change`        | 데이터 값이 바뀔 때. 필터: `data`                                                                                                                                                                                                                                        | `rdpl`, `player`, `data`                                                                                                                   | 아니요                                |
| `gate_spent`         | 게이트가 소모될 때. 필터: `gate`                                                                                                                                                                                                                                         | `rdpl`, `player`, `gate`                                                                                                                   | 아니요                                |
| `biome_enter`        | 플레이어가 생물 군계에 들어올 때                                                                                                                                                                                                                                         | `rdpl`, `player`, `biome`                                                                                                                  | 아니요                                |
| `structure_enter`    | 플레이어가 구조물에 들어올 때                                                                                                                                                                                                                                            | `rdpl`, `player`, `structure`                                                                                                              | 아니요                                |
| `cave_region_enter`  | 플레이어가 동굴 지역에 들어올 때                                                                                                                                                                                                                                         | `rdpl`, `player`, `region`                                                                                                                 | 아니요                                |
| `portway_refused`    | 포웨이 이동이 거부될 때. 필터: `portway`, `network`                                                                                                                                                                                                                      | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                           | 아니요                                |
| `portway_arrive`     | 플레이어가 포웨이로 도착할 때. 필터: `portway`, `network`                                                                                                                                                                                                                | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                           | 아니요                                |
| `turn_start`         | 플레이어 없이 턴이 시작될 때. 필터: `group`                                                                                                                                                                                                                              | `rdpl`, `group`                                                                                                                            | 아니요                                |
| `turn_end`           | 플레이어 없이 턴이 끝날 때. 필터: `group`                                                                                                                                                                                                                                | `rdpl`, `group`                                                                                                                            | 아니요                                |
| `season_change`      | 플레이어 없이 계절이 바뀔 때                                                                                                                                                                                                                                             | `rdpl`, `season`, `from`, `to`                                                                                                             | 아니요                                |
| `craft_denied`       | 플레이어의 제작이 막힐 때                                                                                                                                                                                                                                                | `rdpl`, `player`, `rule`, `output`                                                                                                         | 아니요                                |

최종 값이 텍스트 `"cancel"`인 스크립트는 위 표에서 그렇게 표시된 이벤트를 취소합니다. `item_consume`과 `item_pickup`은 예외입니다. 두 이벤트는 각각 두 번 발생하며 `phase`로 구분합니다. `cancel`이나 `denyCancels`가 있는 항목은 `start` 또는 `before`에 실행되고, 그 밖의 항목은 `finish` 또는 `after`에 실행됩니다. 그래서 `"cancel"`만 반환하는 스크립트는 이 두 이벤트를 취소하지 않습니다. 구역 규칙이나 다른 모드가 이미 이벤트를 취소했다면 어떤 스크립트도 그것을 보지 못합니다. `entity_despawn`은 처치, 청크 언로드, `/kill`로는 발생하지 않습니다.

필터 키가 있는 모든 이벤트는 `dimension`, `biomes`, `caveRegions`, `structure`, `season`, `claim`을 읽으며, 플레이어나 엔티티가 관련될 때는 `team`과 `rank`도 읽습니다. 예외는 두 가지입니다:

- `level_tick`, `environment_change`, `season_change`는 `dimension`과 `season`만 읽습니다.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end`와 `pack:` 이벤트는 아무것도 읽지 않습니다.

`rank`는 등급 정의의 키 하나 또는 키 목록을 받으며, 이벤트가 관련된 엔티티가 그 등급 중 하나를 가지고 있으면 일치합니다. 네임스페이스가 없는 키는 필터가 있는 팩 파일의 네임스페이스를 따릅니다. 등급이 없는 엔티티의 이벤트는 `rank`가 있는 필터와 절대 일치하지 않습니다. `rdpl.rank(entity)`는 스크립트에 같은 키를 텍스트로 주며, 등급이 없는 엔티티이면 빈 문자열을 줍니다. 몹의 등급은 월드에 들어올 때 정해지고 그 뒤에 `entity_spawn`이 실행되므로, `entity_spawn` 스크립트에서도 `rdpl.rank(entity)`가 바로 답합니다.

필터에 이벤트가 읽지 않는 키가 있으면 그 항목은 건너뛰고, 로그에 `the <event> event does not read the filter key '<key>', skipping the entry`라고 남습니다.

이 이벤트들에 대해 더 알아 둘 점:

- `entity`는 id와 `#monster`, `#creature`, `#ambient`, `#water_creature`, `#skeleton` 종류를 받습니다.
- `loot_drop`에서 `entity`는 죽은 몹이고 `item`은 그것을 처치한 쪽이 들고 있는 아이템입니다. `entity_travel`에서 `entity`는 이동하는 엔티티입니다.
- `loot_roll`은 전리품 테이블이 굴려질 때마다 한 번씩 실행되며, 사용하지 않도록 설정한 아이템의 드롭을 뺀 뒤에 실행됩니다. 모든 전리품 테이블에 대해 실행되고, 몹이 죽을 때의 테이블도 포함하므로 몹이 죽으면 `loot_drop`과 `loot_roll`이 모두 실행됩니다. `entity`는 테이블이 속한 몹이며, 상자이면 비어 있습니다. `player`는 몹을 처치했거나 상자를 연 플레이어이며, 호퍼나 명령처럼 플레이어가 굴림을 일으키지 않았다면 비어 있습니다. `pos`는 몹의 위치이고, 없으면 플레이어의 위치, 그것도 없으면 월드 원점입니다.
- `table`과 `targetType`은 값 하나 또는 목록을 받습니다. `table`은 전체 id(`shrine:chests/vault`) 또는 네임스페이스를 뺀 id(`chests/vault`)와 맞습니다. `targetType`은 경로가 `chests/`로 시작하면 `chest`, `blocks/`로 시작하면 `block`, `entities/`로 시작하면 `entity`, `gameplay/fishing`이면 `fishing`, 그 밖의 경로이면 `other`입니다.
- `loot_roll` 스크립트는 자신의 명령이 일으킨 굴림에 다시 실행되지 않습니다.
- `player_tick`과 `server_tick`은 `every`로 달리 정하지 않으면 20틱마다 실행합니다.
- `server_tick`은 오버월드의 시계에 따라 서버당 한 번 실행하며, 플레이어는 없습니다.
- `detector_change`는 월드 틱이 끝날 때, 블록의 `powered` 상태가 바뀐 뒤에 발생합니다. `state`는 뒤집힌 뒤 감지기의 상태이고 `powered`는 새 값입니다. 플레이어가 없고 취소할 수도 없으므로, `runs`의 카드나 대화에는 `runsFor`가 `everyone`, `dimension`, `claim`이어야 합니다. 전력이 있는 곳 옆에 놓인 감지기는 이미 가지고 있던 전력에 대해서는 발생하지 않습니다.

새로 추가된 이벤트 종류 중 하나의 스크립트가 실패하거나 제한 시간을 넘기면 다음 리로드 전까지 꺼지며, 로그에 `Script <name> is turned off until the next reload`라고 남습니다. 다른 이벤트의 스크립트는 계속 실행됩니다.

새로 추가된 종류:

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset`은 맵 초기화가 끝날 때 오버월드에서 한 번 발생하며, `swept`는 초기화로 제거된 엔티티 수입니다. `entity`나 `player`는 없습니다.
- `gate_open`은 플레이어에게 게이트가 열릴 때 발생하며, 카드나 명령으로 열린 경우도 포함합니다. `gate`는 게이트 키입니다. `gate_unlock`은 같은 순간에 발생합니다. `gate_refused`는 포털, 포털웨이, 컨테이너 업그레이드에서 게이트가 플레이어를 되돌려 보낼 때마다 발생합니다.
- `portal_lit`과 `portal_travel`은 포털 블록을 `portal`에 담고, `portway_activate`와 `portway_travel`은 포털웨이 블록을 `portway`와 그 `network`에 담습니다. `portway_travel`은 또한 `from`에 떠나는 포털웨이(아이템이면 비어 있음)를, `to`에 이동할 목적지를 담으며, `container_open`은 컨테이너 블록을 `container`에 담습니다. 이들 각각은 `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` 필터 키와 자신의 이름의 키를 읽습니다. `gate_open`, `gate_unlock`, `gate_refused`는 `gate`, 나머지는 `portal`, `portway`, `container`입니다. 값은 id, `ember_portal` 같은 짧은 경로, 또는 그것들의 목록입니다.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst`는 `firework`가 있는 아이템의 로켓이 터질 때 발생합니다. `firework`는 아이템 이름이고 `pos`는 터진 지점의 블록 위치입니다. `player`는 없습니다.
- `card_show`는 카드 규칙이 플레이어에게 카드를 보여준 뒤 발생합니다. `card`는 규칙의 키입니다.
- `board_move`는 수가 두어진 뒤, 그 게임이 끝나 닫히기 전에 발생합니다. `from`과 `to`는 `e2` 같은 칸을 텍스트로 나타내며, `player`는 움직인 쪽을 가진 첫 온라인 플레이어입니다. 컴퓨터가 움직였으면 비어 있습니다. `board_end`는 결과가 정해질 때 발생하며 `player`는 없습니다. 둘 다 `pos`를 보드의 시작 위치로 둡니다.
- `bell_ring`은 플레이어가 클릭했든, 발사체가 맞혔든, 레드스톤이 작동시켰든, 팩의 종 블록이 울리기 직전에 서버에서 발생합니다. `pos`와 `state`는 종의 것이고, `player`는 클릭한 플레이어입니다. 발사체나 레드스톤이면 비어 있습니다. `"cancel"`은 종을 울리지 않게 합니다. `dimension`과 함께 `block` 필터도 읽습니다.
- `projectile_hit`이 취소되면 발사체는 그대로 날아갑니다. 제거되지 않고, 피해를 주지 않으며, 박히지도 않습니다. 발사체가 지나치는 엔티티나 블록마다 이 항목이 한 번씩 실행되며, 같은 대상 안에서 이후의 틱은 취소되고 다시 실행되지 않습니다. 두꺼운 벽은 발사체가 가로지르는 블록마다 한 번씩 실행됩니다.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change`는 하트 보상이나 손실이 주어지고 하트가 적용된 뒤 발생합니다. `reward`는 항목의 `id`이고 `loss`는 손실이면 `true`입니다. `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` 필터 키를 읽으며, `player_downed`, `player_revived`, `exposure_level`도 마찬가지입니다.
- `player_downed`는 쓰러진 플레이어에 대한 카드 규칙이 실행된 뒤 발생합니다. `by`는 타격을 가한 엔티티이며, 없었으면 비어 있습니다. `player_revived`는 팀원이 플레이어를 소생시킨 뒤 발생하며, `by`는 소생시킨 사람입니다.
- `exposure_level`은 플레이어의 위험 요소 단계가 바뀔 때 카드 뒤에 발생합니다. `hazard`는 위험 요소 파일 이름이고, `from`과 `to`는 이전과 새 단계이며, `0`은 노출되지 않음입니다. 플레이어가 접속한 뒤 첫 측정값에서는 발생하지 않습니다.
- `round_start`는 라운드가 열릴 때 오버월드에서 한 번, `round_start` 카드 앞에 발생합니다. `round_end`는 라운드의 목표가 끝날 때 오버월드에서 한 번, `round_end` 카드 앞에 발생합니다. `objective`는 목표의 이름이고 `winner`는 승자의 표시 이름이며, 승자가 없으면 비어 있습니다. 둘 다 `entity`나 `player`가 없으며, 필터 키를 읽지 않습니다.
- `team_join`과 `team_leave`는 온라인인 플레이어에 대해 `team_joined`와 `team_left` 카드 뒤에 발생합니다. `team`은 팀 이름이고 `teamName`은 그 팀이 표시되는 이름입니다. 한 팀에서 다른 팀으로 옮기면 `team_leave`가 발생한 뒤 `team_join`이 발생합니다. `intro_done`은 플레이어가 월드 인트로를 마칠 때마다 발생합니다. 세 이벤트 모두 `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` 필터 키를 읽습니다.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll`은 무엇을 굴렸는지 이름이 붙는 모든 굴림에 대해 발생합니다: `coin`, `2d6` 같은 표기, 팩의 주사위, 또는 덱. `what`은 그 이름이며, 표기는 `roll` 카드 키가 읽는 방식대로 풀어 쓴 것입니다. `total`은 굴림이 나온 수입니다(덱이면 뽑힌 카드의 덱 안 위치를 1부터 셉니다). 플레이어, 팀 또는 동점 승자를 고르는 굴림은 아무것도 발생시키지 않습니다. `dimension`, `entity`, `item`, `rank`를 읽습니다.
- `order_done`은 작업 주문이 완료될 때 발생하며, 보상을 받는 플레이어마다 한 번씩, 주문 자체의 보상 뒤에 발생합니다. `sign`은 주문의 `sign` 단어이며, 없으면 비어 있습니다.
- `player_logout`은 플레이어가 서버를 떠날 때 발생합니다. `player_respawn`은 플레이어가 리스폰했거나 엔드에서 돌아온 뒤 발생합니다.
- `player_death`는 플레이어가 죽을 때, `entity_death`는 그 밖의 살아 있는 엔티티가 죽을 때 발생하며, 둘 다 드롭 전에 발생합니다. `entity_hurt`처럼 `attacker`와 `damageType`을 가집니다. `"cancel"`은 `entity_death`를 막으며, `saveHealth`가 엔티티가 남기는 체력을 정합니다. `player_death`에는 아무 일도 하지 않습니다. `entity`는 죽은 쪽입니다.
- `block_interact`는 플레이어가 블록을 우클릭할 때 서버에서 손마다 한 번씩 발생합니다. `state`, `facing`(클릭한 면을 텍스트로), `hand`를 가지며, `"cancel"`은 클릭을 막습니다. `dimension`, `entity`, `item`과 함께 `block` 필터도 읽습니다.
- `entity_hurt`는 `hurt`도 받습니다. `hurt.getAmount()`는 피해량이고, `hurt.setAmount(value)`는 그 값을 0 이상의 수로 바꿉니다. 둘 다 방어구 적용 전의 피해이므로, 방어구와 인챈트가 여전히 엔티티가 최종적으로 받는 피해를 줄입니다. 0으로 바꾸면 그 타격의 피해가 취소됩니다.
- `loot_drop`은 스크립트가 `"cancel"`을 반환하면 몹의 드롭을 모두 지웁니다.
- `block_break`는 `drops`를 받습니다. 블록의 모든 드롭을 지우는 `drops.clear()`와, 파괴 한 번마다 최대 32개까지 스택을 더하는 `drops.add(item, count)`가 있는 객체입니다. 블록이 아이템을 떨어뜨리고 파괴가 취소되지 않았을 때만 드롭을 바꿉니다.

`loot_drop`의 `drops`는 몹이 떨어뜨리는 것의 목록입니다. `drops.size()`는 스택 수를 돌려주고, `drops.stack(index)`는 그 자리의 아이템 스택을, `drops.remove(index)`는 스택 하나를 제거하며, `drops.clear()`는 모두 제거하고, `drops.add(item, count)`는 몹이 죽은 자리에 나타날 스택을 추가합니다. 스크립트는 한 번의 죽음에 최대 32개 스택까지 추가할 수 있습니다. 그 이상 추가하려 하면 `A loot_drop script can add at most 32 stacks`라는 메시지와 함께 스크립트가 멈춥니다. 알 수 없는 아이템이나 1보다 작은 개수는 `Unknown item`으로 멈춥니다. 둘 다 다른 스크립트 오류와 같습니다.

`loot_roll`의 `drops`는 굴려진 테이블의 드롭 목록이며, 같은 메서드를 씁니다. 최대 32개 스택 제한은 굴림마다 적용되며, 오류 메시지는 `A loot_roll script can add at most 32 stacks`입니다.

`mod_event`는 스크립트가 다른 모드의 이벤트나 게임 자체의 이벤트를 클래스 이름으로 듣게 합니다. 완전한 클래스 이름을 `class`에 씁니다. 다음 경우 항목은 무시되며 로그에 남습니다:

- `class`가 없음: `a mod_event needs a class`.
- 그런 클래스가 없음: `the class <name> was not found`.
- 듣기를 지원하는 이벤트 클래스가 아님: `the class <name> is not a Forge event`.
- `bus`가 알 수 없는 버스임: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- 클래스가 추상이고 `subclasses`가 `true`가 아님: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge는 대부분의 이벤트를 기본값인 `forge` 버스에서 발행합니다. `net.minecraftforge.event.terraingen` 패키지의 일부 월드 생성 이벤트는 자기 버스에서 발행됩니다. `terrain_gen` 버스에는 `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID`, `BiomeEvent$CreateDecorator`가 있고, `ore_gen` 버스에는 `OreGenEvent$Pre`, `OreGenEvent$Post`, `OreGenEvent$GenerateMinable`이 있습니다. 같은 패키지의 나머지 이벤트, 예를 들어 `PopulateChunkEvent$Pre`와 `DecorateBiomeEvent$Post`는 `forge`에 남습니다. 클래스가 발행되는 버스가 `bus`와 다른 항목은 유지되며, 로그에 `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"` 경고가 남습니다. 유지되는 항목은 모두 `mod_event hears <name> on the <bus> bus` 줄을 로그에 남겨, 각 항목이 무엇을 듣는지 보여 줍니다.

`subclasses`가 `true`가 아니라면 정확히 그 클래스만 인정합니다. `true`이면 `class`를 상속한 어떤 클래스의 이벤트도 스크립트를 실행하며, 그 경우 로그 줄은 `, and every event that extends it`로 끝납니다. 스크립트는 서버 스레드에서만 실행되며, 이벤트 엔티티의 월드나 이벤트의 월드에서 실행됩니다. 둘 다 없으면 오버월드에서 실행됩니다. 스크립트 자신이 일으킨 같은 클래스의 이벤트는 스크립트를 다시 실행하지 않습니다. 스크립트는 `rdpl`, `event`(이벤트 객체), `player`(이벤트와 관련된 플레이어, 없으면 `null`)를 받습니다. 모루 업데이트(`net.minecraftforge.event.AnvilUpdateEvent`)에서는 `player`가 모루를 사용하는 플레이어이며, 스크립트는 그 플레이어의 차원에서 실행됩니다. 마법 부여 레벨 이벤트(`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`)에서는 스크립트가 마법 부여대의 차원에서 실행되고, `pos`는 마법 부여대이며, `player`는 마법 부여대에서 8블록 이내에 있는 가장 가까운 플레이어이거나 `null`입니다. `mod_event`의 `filter`는 `dimension`을, 이벤트가 관련된 엔티티에 대해 `rank`를 받습니다. `every`와 그 밖의 키는 다른 이벤트와 같이 작동합니다. `"cancel"` 결과는 취소할 수 있는 이벤트라면 그 이벤트를 취소합니다.

#### Forge 버스 밖의 훅

일부 모드는 자체 이벤트 버스를 가지며 Forge에 발행하지 않습니다. `class` 대신 `hook`을 쓴 `mod_event` 항목은 그 버스에 리스너를 하나 등록합니다. 모드가 이를 위해 제공하는 메서드를 통해 등록하며, 모드가 리스너를 호출할 때마다 스크립트를 실행합니다.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| 키       | 필수   | 값     | 하는 일                                                                                                                                                             |
| -------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | 예     | 텍스트 | 메서드를 가진 클래스, 또는 `field`를 가진 클래스의 전체 이름입니다                                                                                                  |
| `field`  | 아니요 | 텍스트 | 메서드를 호출할 객체의 값을 가진 `class`의 정적 필드입니다. 메서드가 정적이면 빼세요                                                                                |
| `method` | 예     | 텍스트 | 리스너를 받는 메서드입니다. 매개변수가 정확히 하나여야 하며, 그 매개변수는 인터페이스여야 합니다. 오버로드가 있으면 `register(Type)`처럼 매개변수 타입까지 적으세요 |

항목은 `hook` 또는 `class` 중 하나만 가지며, 둘 다 쓸 수 없습니다. `hook`은 `mod_event`에서만 읽습니다. `every`, `dimension`과 `rank`가 있는 `filter`, 그 밖의 키는 일반 `mod_event`와 같습니다. 스크립트는 `args`(모드가 리스너에 넘긴 인수 목록)와 `rdpl`을 받으며, 인수 중 하나가 플레이어이면 `player`도 받습니다. `"cancel"` 결과는 리스너 메서드가 불리언을 돌려줄 때에만 모드에 전달됩니다.

모드가 서버 스레드에서 리스너를 호출하면 스크립트가 즉시 실행됩니다. 클라이언트 메인 스레드의 호출은 버려집니다. 서버가 실행 중일 때 다른 스레드의 호출은 256개 크기의 대기열에 들어가며, 다음 서버 틱에 실행되고, 모드는 즉시 0에 해당하는 값을 받습니다. 대기열이 가득 차면 새 호출은 버려집니다. 서버가 실행 중이 아니면 호출은 버려집니다.

서버가 시작되기 전에 아직 로드되지 않은 클래스나 값이 없는 필드는 오류가 아닙니다. 항목은 기다렸다가 서버가 시작된 뒤 한 번 더 시도합니다. 서버가 시작된 뒤의 리로드에서는 같은 경우가 즉시 거부됩니다. 리로드는 이미 리스너가 있는 훅에 두 번째 리스너를 등록하지 않습니다.

| 경우                         | 기록되는 줄                                                                                                   |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------- |
| 서버 시작 전에 준비되지 않음 | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                       |
| 리스너 등록됨, 처음 한 번    | `<id>: mod_event hook registered one listener through <key>`                                                  |
| 항목 로드됨, 로드할 때마다   | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                  |
| 클래스 없음                  | `<id>: hook class <class> was not found, ignoring it`                                                         |
| 필드 없음                    | `<id>: hook field <field> was not found in <class>, ignoring it`                                              |
| 필드를 읽을 수 없음          | `<id>: hook field <field> could not be read: <error>, ignoring it`                                            |
| 필드 값 없음                 | `<id>: hook field <field> of <class> has no value, ignoring it`                                               |
| 메서드 없음                  | `<id>: hook method <method> was not found in <class>, ignoring it`                                            |
| 오버로드가 여러 개           | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`            |
| 정적이 아니고 필드도 없음    | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                           |
| 매개변수 개수가 맞지 않음    | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                       |
| 매개변수가 인터페이스가 아님 | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                   |
| 모드의 호출이 실패함         | `<id>: the mod_event hook call <key> failed: <error>`                                                         |
| 다른 이벤트 종류에 `hook`    | `<id>: hook is only read for a mod_event, ignoring the entry`                                                 |
| `hook`과 `class`를 함께 씀   | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                            |
| `class` 또는 `method`가 없음 | `<id>: a hook needs a class and a method, ignoring it`                                                        |
| 대기열이 가득 참             | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, 몰릴 때마다 한 번 |

이 줄들에서 `<id>`는 팩 네임스페이스와 항목 파일이고, `<key>`는 클래스, 필드(있다면), 그리고 `class.field#method` 형식으로 쓴 메서드입니다. 예를 들어 `mymod.api.MyBus.INSTANCE#register`처럼 씁니다.

#### 클라이언트의 메시지

클라이언트 스크립트는 `rdpl.send(name, values)`로 서버에 메시지를 보내며, 이름이 `pack:<name>`이고 `"from": "client"`인 스크립트 이벤트 항목이 이를 받습니다. 서버는 항목이 받아들이는 메시지만 듣습니다.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

클라이언트에서는 `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })`로 보냅니다. 이름은 소문자의 `<namespace>:<path>` 형식이며, 항목의 `event`는 `pack:`에 그 이름을 붙인 값입니다.

| 키        | 필수            | 값                     | 기본값   | 하는 일                                                                                                                                                                                                                                                                                                                                                        |
| --------- | --------------- | ---------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | 아니요          | `server` 또는 `client` | `server` | `client`이면 항목은 클라이언트의 메시지만 듣고, 다른 것은 듣지 않습니다. 서버 스크립트가 낸 `pack:` 이벤트는 이 항목에 닿지 않습니다. `pack:` 이벤트에서만 읽습니다. 다른 값은 기록되고 항목은 무시됩니다                                                                                                                                                      |
| `accepts` | `from` `client` | 객체                   | 없음     | 메시지가 가질 수 있는 값으로, 이름마다 규칙이 하나입니다. 목록이면 허용되는 텍스트나 숫자입니다. `{ "min": 1, "max": 5 }`는 그 범위의 숫자이고, `{ "length": 40 }`은 그 글자 수 이하의 텍스트입니다. 이름이 붙은 값은 모두 있어야 하며, 그 밖의 값이 하나라도 있으면 메시지 전체가 버려집니다. `from`이 `client`인 항목에서만 읽으며, 없으면 항목은 무시됩니다 |
| `every`   | 아니요          | 정수(틱)               | `1`      | `from`이 `client`인 항목에서, 한 플레이어가 같은 이름으로 보내는 두 메시지 사이의 최소 시간입니다. 그보다 빨리 온 메시지는 버려지며, 기록은 남지 않습니다                                                                                                                                                                                                      |

항목의 스크립트는 메시지를 보낸 플레이어를 위해 서버에서 실행됩니다. 스크립트는 `rdpl`, `player`, `pos`(플레이어가 서 있는 블록)와 `message`를 받습니다. `message`는 검사를 통과한 값을 담은 객체입니다. 이 값들은 다른 이름으로 펼쳐지지 않으므로, 클라이언트가 `rdpl`이나 `player`를 덮어쓸 수 없습니다. 항목의 `runs`, `when`, `cancel`, `deny`는 다른 항목과 같이 작동합니다.

메시지는 텍스트, 숫자, `true` 또는 `false`로 된 평평한 객체이며, JSON으로 2048바이트 이하이고, 이름은 96자 이하입니다. `rdpl.send`는 잘못된 이름, 중첩된 값, 너무 긴 텍스트를 스크립트 오류로 거부하며 아무것도 보내지 않습니다. 서버는 맞는 항목이 없는 메시지, `accepts` 규칙을 통과하지 못한 메시지, 형식이 잘못되었거나 너무 큰 메시지를 버립니다. 버림은 다음 리로드 전까지 이름과 이유마다 한 번 기록됩니다.

`Client message '<name>' from <player> dropped: <reason>`

이유는 `no entry`, `not accepted`, `malformed` 중 하나입니다. 알 수 없는 `from`을 가진 항목, `from`이 `client`인데 `accepts`가 없는 항목, 이름이 `pack:`이 아닌 항목, `from`이 `client`가 아닌 항목에 있는 `accepts`는 기록되고 무시됩니다. `accepts`의 잘못된 규칙도 항목을 무시하게 합니다.

### 키 바인드 파일

`<namespace>/keybinds/*.json` (RDPL 클라이언트)

파일 이름은 자유롭게 정하며, 폴더만 읽고, 여러 파일이 쌓입니다. 각 파일은 키 하나를 선언합니다. 클라이언트는 그 키를 `category` 아래 조작 설정 화면에 추가합니다.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

플레이어가 키를 누르면 클라이언트는 키 바인드의 id만 서버에 보냅니다. 서버는 `runs`가 있으면 그 플레이어를 대상으로 시작하고, 그 키 바인드의 `key_press` 스크립트 항목이 있으면 그것도 실행합니다. 둘 다 `cooldown`을 기다리며, 틱 단위로 세고 클라이언트와 서버에서 모두 확인합니다. 클라이언트는 선언된 키 중 무엇이 눌렸는지만 알려 줄 수 있으므로, 키 바인드에는 클라이언트 스크립트도 허용 값 목록도 필요 없습니다.

키 바인드의 id는 네임스페이스와 `.json`을 뺀 파일 이름이며, 예를 들어 `mypack:board`입니다. `key_press` 항목은 `keybind` 필터 키로 이 id를 지정합니다.

`command`를 쓰면 바닐라 클라이언트도 팩 명령어로 같은 동작을 할 수 있습니다. 그 명령을 실행하면 키를 누른 것과 똑같이 작동하며, 같은 쿨다운, 같은 함수, 같은 `key_press` 항목이 적용됩니다.

키 바인드는 RDPL 클라이언트 기능이므로, 텍스처처럼 바닐라 클라이언트에는 그 키가 추가되지 않습니다. 1.12.2에서는 리소스 다시 불러오기로 추가된 키 바인드가 재시작 없이 나타납니다.

| 키         | 필수   | 값          | 기본값 | 역할                                                                                                                                                                                                              |
| ---------- | ------ | ----------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | 예     | 키 이름     | 없음   | 게임이 아는 키 이름, 예: `key.keyboard.g`. 알 수 없는 이름은 로그에 남고 키가 등록되지 않습니다                                                                                                                   |
| `name`     | 예     | 텍스트      | 없음   | 조작 설정 화면의 이름표입니다. `key.mypack.board` 같은 언어 키는 그곳에서 번역되며, 평범한 텍스트는 적힌 그대로 보입니다. 콜론이 있는 이름이나 다른 키 바인드가 이미 쓰는 이름은 로그에 남고 그 파일은 무시됩니다 |
| `category` | 아니요 | 텍스트      | `RDPL` | 조작 설정 화면에서 키가 놓이는 그룹                                                                                                                                                                               |
| `runs`     | 아니요 | 텍스트      | 없음   | 누르면 그 플레이어를 대상으로 시작됩니다. 스크립트 이벤트의 `runs`가 받는 형식을 따릅니다. 함수, `card:<id>`, `dialog:<id>` 또는 `command:<line>`                                                                 |
| `cooldown` | 아니요 | 정수, 틱    | `0`    | 같은 키를 두 번 누르는 사이의 최소 시간입니다. `0`보다 작은 값은 `0`으로 칩니다                                                                                                                                   |
| `command`  | 아니요 | 소문자 이름 | 없음   | 소문자, 숫자, 밑줄로 이루어진 이 이름의 팩 명령어입니다. 함수인 `runs`가 필요합니다. 그렇지 않으면 명령은 로그에 남고 버려지며, 키 바인드는 그대로 작동합니다                                                     |
| `when`     | 아니요 | 객체        | 없음   | 다른 파일이 받는 조건들로, 대화의 `when`과 같습니다. 키를 누른 것을 보내기 전에 클라이언트에서 검사합니다. 참 결과를 내는 `script` 또는 `scriptFile`도 받습니다                                                   |
| `requires` | 아니요 | 문자열 목록 | 없음   | 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션입니다. 다른 정의와 같습니다                                                                                                                              |

`key` 또는 `name`이 없는 파일은 로그에 남고 무시됩니다.

`when`이나 거짓 결과를 내는 `script`는 키를 누른 것을 보내기 전에 클라이언트에서 검사하며, 충족되지 않으면 아무것도 보내지 않습니다. 서버 전용 키가 있는 `when`이 있으면 파일 전체를 무시합니다. 기본 키나 카테고리를 바꾼 채 다시 불러오면 플레이어가 직접 바꾼 키 설정은 유지됩니다. 이름을 바꾸거나 지운 키 바인드는 목록에 남지만 재시작 전까지 아무 일도 하지 않습니다. `name`이 중복되면 오류와 함께 거부됩니다.

### 모드 이름 파일

`<namespace>/mod_names/*.json` (RDPL 클라이언트)

파일 이름은 자유롭게 정하며, 폴더만 읽고, 여러 파일이 쌓입니다. 각 파일은 로드된 모드 하나의 이름을 바꿉니다. Forge 모드 목록의 항목과, JEI와 HWYLA가 아이템 툴팁에 보여 주는 모드 이름 줄이 바뀌며, 그 줄도 같은 이름을 읽습니다.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| 키            | 필수       | 값          | 기본값 | 역할                                                                               |
| ------------- | ---------- | ----------- | ------ | ---------------------------------------------------------------------------------- |
| `mod`         | 예         | 모드 id     | 없음   | 이름을 바꿀 모드입니다. `mod`가 없는 파일은 로그에 남고 무시됩니다                 |
| `name`        | 둘 중 하나 | 텍스트      | 없음   | 모드의 새 이름입니다                                                               |
| `description` | 둘 중 하나 | 텍스트      | 없음   | 모드 목록에 나오는 모드의 새 설명입니다                                            |
| `requires`    | 아니요     | 문자열 목록 | 없음   | 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션이며, 모든 정의와 같습니다 |

파일에는 `name`과 `description` 중 하나가 최소한 있어야 합니다. 로드되지 않은 모드는 로그 줄을 남기고 무시되며, 두 파일이 같은 모드를 가리키면 나중 파일이 앞 파일을 대체합니다. 모드 이름 파일은 RDPL 클라이언트 기능이므로, 서버 설정의 `vanillaClients` 옵션이 켜져 있으면 꺼집니다.

### HUD 파일

`<namespace>/hud/*.json` (RDPL 클라이언트)

파일 이름은 자유롭게 정하며, 폴더만 읽고, 여러 파일이 쌓입니다. 각 파일은 게임 화면의 HUD에 부품 한 줄을 그립니다. 클라이언트는 서버가 보내는 동기화 값으로 그리므로, 동기화 값을 설정하는 서버 스크립트가 막대를 움직입니다. 부품이 `script` 타입이 아니라면 이를 위해 클라이언트에서 실행되는 스크립트는 없습니다. 부품이 `script` 타입이면 [HUD 스크립트](#hud-스크립트)를 보세요.

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

부품은 한 줄에 왼쪽에서 오른쪽으로, 작은 간격을 두고 놓입니다. `line`은 줄에서 자리를 차지하지 않습니다. 각 부품의 `x`와 `y`는 제자리에서 옮깁니다. 파일의 `offset`은 줄 전체를 기준점에서 옮깁니다. 쓸 수 없는 부품은 로그에 남고 건너뛰며, 쓸 수 있는 부품이 하나도 없는 파일은 로그에 남고 무시됩니다.

`value`와 `max`에서 값 전체인 `{name}`은 그 이름의 동기화된 숫자를 읽습니다. `text`에서 `{name}`은 동기화 값으로 바뀌고, `{name|fallback}`은 값이 설정되지 않은 동안 대체 텍스트를 보여 줍니다.

내장 값이 다섯 개 있으며, 부품은 `value`, `max`, `text`에서 동기화 값처럼 이름으로 읽습니다. 파일의 `show` 검사는 이들을 보지 않습니다:

| 이름            | 값                                                                                                        |
| --------------- | --------------------------------------------------------------------------------------------------------- |
| `weight`        | 아이템 무게 규칙에 따라 무게 막대가 세는 소지 무게입니다                                                  |
| `weight_max`    | 보너스를 포함한 플레이어의 무게 한도입니다                                                                |
| `season`        | 현재 계절 이름을 텍스트로 나타냅니다                                                                      |
| `day`           | 월드의 날 수입니다                                                                                        |
| `hunger`        | 플레이어의 음식 수치이며, 0에서 20까지입니다                                                              |
| `screen_width`  | GUI 크기 조정 픽셀로 된 화면의 너비                                                                       |
| `screen_height` | GUI 크기 조정 픽셀로 된 화면의 높이                                                                       |
| `mouse_x`       | GUI 크기 조정 픽셀로 된 마우스의 가로 위치입니다. 열린 화면이 없으면 마우스는 화면 중앙을 읽습니다        |
| `mouse_y`       | GUI 크기 조정 픽셀로 된 마우스의 세로 위치이며 위에서부터 셉니다. 열린 화면이 없으면 화면 중앙을 읽습니다 |

같은 이름의 동기화 값은 절대 보이지 않습니다. 내장 값이 이깁니다.

파일 키:

| 키         | 필수   | 값                                                                                                     | 기본값     | 역할                                                                            |
| ---------- | ------ | ------------------------------------------------------------------------------------------------------ | ---------- | ------------------------------------------------------------------------------- |
| `requires` | 아니요 | 문자열 목록                                                                                            | 없음       | 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션                        |
| `anchor`   | 아니요 | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` 또는 `bottom_right` | `top_left` | 줄이 화면의 어디에 놓이는지. 다른 값은 로그에 남고 파일은 무시됩니다            |
| `offset`   | 아니요 | `[x, y]`, 두 정수                                                                                      | `[0, 0]`   | 기준점에서 줄을 픽셀 단위로 옮깁니다. 다른 개수는 로그에 남고 파일은 무시됩니다 |
| `show`     | 아니요 | 객체                                                                                                   | 항상 보임  | 줄이 언제 보이는지, 아래 show 키로 정합니다                                     |
| `parts`    | 예     | 객체 목록                                                                                              | 없음       | 그릴 부품이며, 왼쪽에서 오른쪽으로 그립니다. 아래 부품 키를 보세요              |

show 키. `show`가 없으면 줄은 항상 보이며, 그릴 때마다 모든 키를 검사합니다:

| 키         | 필수   | 값                                  | 기본값 | 역할                                                                                                                                                  |
| ---------- | ------ | ----------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | 아니요 | 동기화 값 이름                      | 없음   | 아래 키가 검사하는 동기화 값입니다. `synced`가 없으면 아래 키는 아무것도 검사하지 않습니다                                                            |
| `is`       | 아니요 | 텍스트, 숫자 또는 true/false        | 없음   | `synced`와 함께: 값이 이것과 같아야 합니다                                                                                                            |
| `isNot`    | 아니요 | 텍스트, 숫자 또는 true/false        | 없음   | `synced`와 함께: 값이 이것과 같으면 안 됩니다                                                                                                         |
| `atLeast`  | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것과 같거나 그 이상이어야 합니다                                                                                    |
| `atMost`   | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것과 같거나 그 이하여야 합니다                                                                                      |
| `above`    | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것보다 커야 하며 같으면 안 됩니다                                                                                   |
| `below`    | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것보다 작아야 하며 같으면 안 됩니다                                                                                 |
| `set`      | 아니요 | 불리언                              | `true` | `synced`와 함께: `true`는 값이 설정되어 있어야 함을 뜻하며, 기본값으로 설정된 것도 칩니다. `false`는 값이 설정되지 않은 동안에만 줄을 보입니다        |
| `data`     | 아니요 | 검사 하나 또는 그 목록              | 없음   | 동기화 데이터 절의 검사와 같으며, 모든 검사가 성립해야 합니다                                                                                         |
| `stage`    | 아니요 | 스테이지 이름 또는 목록             | 없음   | 클라이언트가 나열된 스테이지를 모두 가진 동안에만 보입니다                                                                                            |
| `notStage` | 아니요 | 스테이지 이름 또는 목록             | 없음   | 클라이언트가 나열된 스테이지 중 하나라도 가지면 숨겨집니다                                                                                            |
| `holds`    | 아니요 | 아이템 id, `#` 태그 또는 `*`        | 없음   | 주 손 또는 보조 손이 맞는 아이템을 든 동안에만 보입니다                                                                                               |
| `screen`   | 아니요 | `none`, `any` 또는 화면 클래스 이름 | any    | `none`은 열린 화면이 없을 때만, `any`는 화면이 열려 있을 때만 보입니다. `GuiInventory` 같은 클래스 이름은 그 화면과 맞으며 대소문자를 가리지 않습니다 |
| `when`     | 아니요 | 객체                                | 없음   | [클라이언트 이벤트](#클라이언트-이벤트)와 같은 조건입니다. 서버 전용 키는 오류를 한 번 로그에 남기고 무시되며, 나머지 키는 그대로 적용됩니다          |

부품 키. 모든 부품은 `type`(필수), `x`, `y`(정수, 기본값 `0`)와 `alpha`(0부터 1까지, 기본값 `1`)를 받습니다:

| 키          | 쓰는 곳                           | 값                                                                           | 기본값                                                    | 역할                                                                                                                |
| ----------- | --------------------------------- | ---------------------------------------------------------------------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| `type`      | 모든 부품                         | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` 또는 `script` | 없음                                                      | 그릴 부품입니다. 다른 값은 로그에 남고 부품은 건너뜁니다. `script` 부품은 `script` 또는 `scriptFile`도 받습니다     |
| `text`      | `text`                            | `{name}` 또는 `{name\|fallback}`이 있는 텍스트                               | 빈 값                                                     | 그려지는 텍스트입니다. 너비는 텍스트에서 잽니다                                                                     |
| `texture`   | `icon`은 필수, `rectangle`은 선택 | 텍스처 경로, `namespace:path`                                                | 없음                                                      | 그려지는 그림입니다. 텍스처가 없는 icon은 로그에 남고 건너뜁니다. 텍스처가 있는 rectangle은 색 대신 그림을 그립니다 |
| `item`      | `item`은 필수                     | 아이템 id                                                                    | 없음                                                      | 그려지는 아이템입니다. 아이템이 없으면 로그에 남고 건너뜁니다                                                       |
| `value`     | `bar`                             | 숫자, 또는 동기화 숫자를 위한 `{name}`                                       | `0`                                                       | `max`에 대해 막대가 얼마나 찼는지입니다                                                                             |
| `max`       | `bar`                             | 숫자, 또는 동기화 숫자를 위한 `{name}`                                       | `100`                                                     | 막대를 채우는 값입니다                                                                                              |
| `color`     | `bar`, `rectangle`, `line`        | 16진수 색상                                                                  | `#FFFFFF`                                                 | 막대의 채움, 사각형의 색 또는 선의 색입니다                                                                         |
| `back`      | `bar`                             | 16진수 색상                                                                  | `#000000`                                                 | 막대 뒤의 배경입니다                                                                                                |
| `from`      | `gradient`                        | 16진수 색상                                                                  | `#FFFFFF`                                                 | 그라데이션의 시작 색입니다                                                                                          |
| `to`        | `gradient`; `line`은 필수         | 그라데이션은 16진수 색상, 선은 `[x, y]`                                      | 그라데이션은 `#000000`                                    | 선의 경우 끝점이며, 부품의 자리를 기준으로 합니다                                                                   |
| `direction` | `gradient`                        | `vertical` 또는 `horizontal`                                                 | `vertical`                                                | 그라데이션이 진행되는 방향입니다. 다른 값은 `vertical`로 읽습니다                                                   |
| `width`     | 텍스트를 뺀 모든 부품             | 픽셀 단위 정수                                                               | 막대 `80`; icon, item, rectangle, gradient `16`; line `1` | 부품의 너비입니다                                                                                                   |
| `height`    | 텍스트와 line을 뺀 모든 부품      | 픽셀 단위 정수                                                               | 막대 `8`; 그 밖은 `16`                                    | 부품의 높이입니다                                                                                                   |

16진수 색상은 정의의 다른 곳과 같은 형식으로, `#`이 있거나 없거나 모두 됩니다.

### 클라이언트 이벤트

`assets/<namespace>/scripts/client/*.json` (RDPL 클라이언트)

파일 이름은 자유롭게 정하며, 폴더만 읽고, 여러 파일이 쌓입니다. 클라이언트 이벤트는 클라이언트에서 실행됩니다. 각 항목은 이벤트 종류 하나와 적어도 한 가지 동작을 이름 붙입니다. 동작은 HUD 요소 보이기 또는 숨기기, 소리 재생, 디버그 줄 추가, 블록 윤곽선 색 지정, 또는 스크립트 실행입니다. 이 중 하나도 없는 항목은 로그에 남고 무시됩니다. 클라이언트 이벤트는 서버에 아무것도 보내지 않으며 `runs`나 `cooldown`이 없습니다. 누름에 반응하려면 키 바인드를, 메시지를 보내려면 클라이언트 스크립트의 `rdpl.send`를 쓰세요.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| 종류              | 발생 시점                                                                                                                    |
| ----------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | 게임이 시작된 뒤 첫 클라이언트 틱에 한 번 발생합니다. 플레이어가 없으므로 `when`이 있는 항목은 절대 실행되지 않습니다        |
| `client_login`    | 클라이언트가 월드에 들어올 때마다 발생합니다                                                                                 |
| `client_logout`   | 클라이언트가 월드를 떠날 때 발생합니다. 플레이어가 없으므로 `when`이 있는 항목은 절대 실행되지 않습니다                      |
| `client_tick`     | 플레이어에 대해 `every` 클라이언트 틱마다 발생합니다. `every`의 기본값은 `20`이며 1 이상이어야 합니다                        |
| `debug_text`      | F3 화면이 만들어질 때마다, 디버그 정보가 보이는 동안 발생합니다. `line`은 왼쪽에 추가되며, `side`를 주면 오른쪽에 추가됩니다 |
| `block_highlight` | 블록의 윤곽선을 그리려 할 때마다 발생합니다. 항목은 바닐라 윤곽선 대신 `color` 색으로 `alpha` 투명도의 상자를 그립니다       |
| `tooltip`         | 아이템 툴팁이 만들어질 때마다, 팩 자체의 툴팁 줄 뒤에 발생합니다. 스크립트만 실행됩니다                                      |
| `screen_open`     | 화면이 열리기 전에 발생하며, 화면이 닫힐 때는 발생하지 않습니다. `"cancel"`이면 화면이 열리지 않습니다                       |
| `key_press`       | 키 바인드 파일의 키가 눌릴 때, 서버가 그것을 듣는 시점에 발생합니다. 항목은 `key`에 키 바인드를 적습니다                     |
| `client_event`    | `class`에 적힌 클래스의 Forge 이벤트가 클라이언트에서 발행될 때, 플레이어가 있는 동안 발생합니다                             |

`hud_draw`는 고유한 종류가 아닙니다. HUD 파일의 스크립트 부품이며, [HUD 스크립트](#hud-스크립트)를 보세요. `screen_close`는 로드할 때 `not available on this version yet`으로 거부됩니다.

클라이언트 이벤트는 `dimension`을 담은 `filter`를 받으며, `tooltip`에서는 `item`과 `food`를, `block_highlight`에서는 `block`, `item`, `food`를 받습니다. `every`는 `client_tick`에서만 세며, 다른 종류에서는 로그에 남고 무시됩니다.

클라이언트 이벤트 키:

| 키           | 필수                    | 값                                               | 기본값    | 역할                                                                                                                                   |
| ------------ | ----------------------- | ------------------------------------------------ | --------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | 아니요                  | 문자열 목록                                      | 없음      | 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션                                                                               |
| `event`      | 예                      | 위의 열 종류 중 하나                             | 없음      | 이벤트 종류입니다. 알 수 없거나 없는 종류는 로그에 남고 항목은 무시됩니다                                                              |
| `every`      | 아니요                  | 정수 틱, 1 이상                                  | `20`      | 실행 사이의 클라이언트 틱 수입니다. `client_tick`에서만 씁니다                                                                         |
| `filter`     | 아니요                  | 객체                                             | 전부      | 위의 필터 키입니다                                                                                                                     |
| `when`       | 아니요                  | 객체                                             | 없음      | 클라이언트가 검사할 수 있는 조건입니다. 클라이언트가 읽을 수 없는 키는 항목을 거부하며, 로그에 그 키가 적힙니다 (아래를 보세요)        |
| `show`       | 아니요                  | HUD 파일 id 목록                                 | 없음      | 이 HUD 요소를 다시 보이게 합니다. 예: `mypack:mana`                                                                                    |
| `hide`       | 아니요                  | HUD 파일 id 목록                                 | 없음      | 같은 id의 `show`가 실행되기 전까지 이 HUD 요소를 숨깁니다                                                                              |
| `sound`      | 아니요                  | 소리 이벤트 id                                   | 없음      | 이 소리를 재생합니다. 등록되지 않은 id는 한 번 로그에 남고 아무것도 재생하지 않습니다                                                  |
| `volume`     | 아니요                  | 숫자                                             | `1.0`     | 소리의 음량입니다                                                                                                                      |
| `pitch`      | 아니요                  | 숫자                                             | `1.0`     | 소리의 음높이입니다                                                                                                                    |
| `line`       | `debug_text`에서 필수   | `{name}` 자리표시자가 있는 텍스트                | 없음      | 추가되는 F3 줄입니다. `debug_text`에서만 쓰며, 거기서는 필수입니다                                                                     |
| `side`       | 아니요                  | `left` 또는 `right`                              | `left`    | 줄이 들어갈 F3 열입니다. `debug_text`에서만 씁니다                                                                                     |
| `color`      | 아니요                  | 16진수 색상                                      | `#000000` | 상자의 색입니다. `block_highlight`에서만 씁니다                                                                                        |
| `alpha`      | 아니요                  | 0부터 1까지 숫자                                 | `0.4`     | 상자의 투명도입니다. `block_highlight`에서만 씁니다                                                                                    |
| `script`     | 아니요                  | 텍스트                                           | 없음      | 실행할 인라인 JavaScript입니다. 자세한 내용은 [클라이언트 스크립트](#클라이언트-스크립트)를 보세요. `scriptFile`과 함께 쓸 수 없습니다 |
| `scriptFile` | 아니요                  | 경로                                             | 없음      | 같은 네임스페이스의 `scripts/` 아래 경로이며, `.js`로 끝납니다                                                                         |
| `key`        | `key_press`에서 필수    | 키 바인드 id                                     | 없음      | 항목이 듣는 키 바인드입니다. 예: `mypack:board`. `key_press`에서만 씁니다                                                              |
| `class`      | `client_event`에서 필수 | 텍스트                                           | 없음      | 들을 이벤트 클래스의 전체 이름이며, `mod_event`에서와 같습니다. `client_event`에서만 씁니다                                            |
| `priority`   | 아니요                  | `highest`, `high`, `normal`, `low` 또는 `lowest` | `low`     | 이벤트를 듣는 우선순위입니다. `client_event`에서만 씁니다                                                                              |
| `bus`        | 아니요                  | `forge`, `terrain_gen` 또는 `ore_gen`            | `forge`   | 클래스가 발행되는 이벤트 버스입니다. `client_event`에서만 씁니다                                                                       |
| `subclasses` | 아니요                  | 불리언                                           | `false`   | `true`이면 `class`를 상속한 모든 이벤트 클래스에 대해서도 항목을 실행합니다. `client_event`에서만 씁니다                               |

클라이언트는 `biomes`, `dimension`, 시계 키, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, 스테이지 태그, `team`, `notTeam`, `anyTeam`, `dietAtLeast`를 검사할 수 있습니다. `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`와, `objective`를 `scoreAtLeast`, `luckAtLeast`, `luckAtMost`와 함께 쓰는 조건은 검사할 수 없으며, 이들을 쓰는 항목은 오류와 함께 건너뜁니다. 이런 항목은 `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`라고 로그에 남습니다. 나머지 `when` 키는 서버에서와 같이 쓰세요. `script`가 있는 `when`도 거부되며, `a client event cannot use a when script, ignoring the entry`라고 로그에 남습니다.

#### 클라이언트 스크립트

`script` 또는 `scriptFile`을 가진 클라이언트 항목은 항목의 `filter`와 `when`을 통과한 뒤, 이벤트가 발생할 때마다 클라이언트 스레드에서 스크립트를 실행합니다. 스크립트는 클라이언트 [rdpl 객체](#클라이언트-rdpl-객체), `player`(해당되는 곳에서만 값이 있으며, 그 밖에는 `null`)와 종류별 값을 받습니다:

| 종류                                                           | 스크립트가 추가로 받는 값                                                                                                                                | `"cancel"` 결과                                                       |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | 그 밖에 없습니다. `client_start`와 `client_logout`에는 플레이어가 없으므로 `player`는 `null`입니다                                                       | 항목 자체의 `show`, `hide`, `sound`를 건너뜁니다                      |
| `tooltip`                                                      | `item`(아이템 스택), `lines`(툴팁 줄의 목록이며, 스크립트가 제자리에서 고칩니다), `advanced`(F3+H가 켜져 있으면 true). `filter.item`이 아이템을 고릅니다 | 없음                                                                  |
| `screen_open`                                                  | `screen`(새 화면의 단순 클래스 이름, 예: `GuiInventory`)과 `title`(컨테이너 화면이면 컨테이너의 이름, 그 밖에는 빈 값)                                   | 화면이 열리지 않으며, 뒤의 항목도 실행되지 않습니다                   |
| `key_press`                                                    | `key`(키 바인드 id)                                                                                                                                      | 항목 자체의 `show`, `hide`, `sound`를 건너뜁니다                      |
| `debug_text`                                                   | `left`와 `right`, 팩이 F3 열에 추가하는 줄의 목록입니다. 팩 자신의 줄만 담으며, `line` 행이 먼저 옵니다. BetterF3에서도 같습니다                         | 없음                                                                  |
| `block_highlight`                                              | 보고 있는 블록의 `pos`와 `state`                                                                                                                         | 상자를 숨깁니다. 이것이 없으면 항목이 그리려던 상자가 그대로 남습니다 |
| `client_event`                                                 | `event`(이벤트 객체). 플레이어가 없는 동안 항목은 건너뜁니다                                                                                             | 취소할 수 있을 때 이벤트를 취소합니다                                 |

항목의 `show`, `hide`, `sound`를 가진 스크립트는 먼저 실행되며, `"cancel"`을 돌려주지 않는 한 그 동작들이 뒤따릅니다.

#### HUD 스크립트

`script` 타입인 HUD 파일 부품은 코드로 그립니다. 줄의 `show`는 여전히 그릴지 정하며, `script` 부품은 줄에서 자리를 차지하지 않습니다.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

`script` 부품은 `script` 또는 `scriptFile`을 받습니다. `scripts/client`에 있는 `hud_draw` 항목은 로드할 때 거부됩니다. 스크립트는 `width`와 `height`(화면의 크기)와 `draw`를 받습니다. `draw`는 그 실행 중에만 작동하며, 실행이 끝난 뒤에 쓰면 스크립트 오류가 됩니다:

| 호출                                                     | 그리는 것                                                           |
| -------------------------------------------------------- | ------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | 그 자리에 16진수 색으로 그린 텍스트                                 |
| `draw.bar(x, y, width, height, value, max, color, back)` | `max` 중 `value`만큼을 `color`로 채우고, `back` 배경 위에 그린 막대 |
| `draw.icon(texture, x, y, width, height)`                | `namespace:path` 텍스처 경로의 그림                                 |
| `draw.item(item, x, y)`                                  | 그 id의 아이템, 16 픽셀                                             |
| `draw.rect(x, y, width, height, color, alpha)`           | `alpha`(0부터 1까지)를 가진 채워진 사각형                           |

호출은 순서대로 실행되므로, 뒤의 호출이 앞의 것 위에 그립니다. `x`와 `y`는 화면 왼쪽 위에서 잰 픽셀이며, 파일의 `anchor`에서 재지 않습니다.

### 레지스트리 스크립트

`<namespace>/scripts/registries/*.json`

파일 이름은 원하는 대로 정하며 폴더만 읽고, 여러 파일을 함께 씁니다. 레지스트리 스크립트는 게임이 불러오는 동안 게임 레지스트리에 객체를 추가하며, 팩만으로는 할 수 없는 일입니다. `content` 범주의 `load`가 켜져 있으며 `vanillaClients`가 꺼져 있어야 합니다. 블록과 아이템과 같습니다.

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| 키           | 필수       | 값              | 기본값 | 설명                                                                                         |
| ------------ | ---------- | --------------- | ------ | -------------------------------------------------------------------------------------------- |
| `requires`   | 아니요     | 문자열 목록     | 없음   | 모든 정의에서와 같이 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션입니다          |
| `registry`   | 예         | 레지스트리 이름 | 없음   | 추가할 레지스트리로, Forge가 부르는 이름을 씁니다. 예: `minecraft:items`, `minecraft:blocks` |
| `script`     | 둘 중 하나 | 텍스트          | 없음   | 실행할 인라인 JavaScript입니다                                                               |
| `scriptFile` | 둘 중 하나 | 경로            | 없음   | 같은 네임스페이스의 `scripts/` 아래 경로이며 `.js`로 끝납니다                                |

스크립트는 그 레지스트리가 등록을 위해 열릴 때 한 번 실행되며, 그 전에 모든 모드가 자기 객체를 등록해 둡니다. 스크립트는 두 가지를 받습니다:

- `registry`는 메서드 하나, `register(name, object)`를 가지며, `object`를 `name`으로 추가합니다.
- `java(className)`은 완전한 클래스 이름으로 지정한 Java 클래스를 돌려주므로, 스크립트가 객체를 만들 수 있습니다. 모든 스크립트 종류가 이를 받으며, 레지스트리 스크립트에만 해당하지 않습니다. 존재하지 않는 클래스는 `The class <name> was not found`로 실패합니다.

아직 월드가 없으므로 스크립트는 `rdpl`을 받지 않습니다.

`register`는 다음 경우 메시지를 남기고 객체를 등록하지 않으며, 스크립트는 계속 실행됩니다:

- 객체가 레지스트리가 담는 종류가 아님: `is not a <type>, not registering it`
- 이름이 팩 자신의 네임스페이스에 없음: `is not in the pack namespace <namespace>, not registering it`
- 이름이 이미 쓰임: `is already registered in <registry>, skipping it`
- 레지스트리 자체가 객체를 거부함: `could not be registered`

성공하면 `Script <name> registered <id> in <registry>`라고 남깁니다.

다음 경우 항목 자체는 로그에 남기고 무시합니다:

- `registry`가 없음: `needs a registry`
- 스크립트가 없음: `needs script or scriptFile`
- 그 레지스트리를 제공하는 모드가 없음: `no mod provides the registry '<name>', ignoring it`

실패하거나 제한 시간을 넘긴 레지스트리 스크립트는 다음 리로드 전까지 꺼집니다. 이렇게 등록된 객체는 스크립트가 준 것만 가지므로, 블록이나 아이템은 여전히 자기 모델, 텍스처, 언어 항목이 필요합니다.

### 정의 어디에서나 쓰는 스크립트

많은 정의가 함수 키 옆에 스크립트를 받으며, 그때마다 같은 네 가지 스크립트 키를 씁니다:

- `script`: 스크립트를 글로 직접 적은 것입니다.
- `scriptFile`: `scripts/` 아래 `.js` 파일의 경로입니다. 예: `"scriptFile": "scripts/greet.js"`. `script`와 `scriptFile` 중 하나만 씁니다. 둘 다 쓰지 않습니다.
- `args`: 스크립트가 `args`로 읽는 값의 객체입니다. 스크립트 하나로 여러 항목을 처리할 수 있고, 항목마다 자기 값을 가집니다.
- `include`: 먼저 실행되는 `.js` 경로의 목록입니다. 같은 범위에서 실행되므로 그 함수들을 스크립트가 쓸 수 있습니다. 없는 파일은 `Script <id> not found`를 한 번 기록합니다.

키는 두 가지 형식으로 옵니다. 객체 형식에서는 함수 id를 받는 키가 `runs`와 스크립트 키를 가진 객체도 받습니다:

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

평면 형식에서는 객체가 이미 함수 키인 `runs`(게이트 만료는 `function`)를 가지고 있고, 네 가지 스크립트 키가 그 같은 객체 안에 함께 놓입니다:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 위치              | 키                                       | 형식 |
| ----------------- | ---------------------------------------- | ---- |
| 대화              | `opens`, `closes`                        | 객체 |
| 작업 지시         | `wins`                                   | 객체 |
| 월드 템플릿 설정  | `pregenRuns`, `resetRuns`                | 객체 |
| 레이드            | `starts`, `onWave`, `wins`, `loses`      | 객체 |
| 팀                | `leadRuns`                               | 객체 |
| 보드 게임 결과    | `wins`, `loses`, `draws`                 | 객체 |
| 덱, 카드 항목마다 | `runs`                                   | 객체 |
| 노출              | `onClear`, 그리고 단계의 `onEnter`       | 객체 |
| 유체 반응         | `function`                               | 객체 |
| 구역 규칙         | `enter`, `leave`                         | 객체 |
| 폭죽              | `detonate`                               | 객체 |
| 몹 계급 파일      | `runs`                                   | 평면 |
| 피해 규칙 파일    | `runs`                                   | 평면 |
| 스폰 교체 파일    | `runs`                                   | 평면 |
| 일정 파일         | `runs`                                   | 평면 |
| 식사 다양성 단계  | `runs`                                   | 평면 |
| 개체 단계 항목    | `runs`와 `leaveRuns`, 둘에 스크립트 하나 | 평면 |
| 카드              | `runs`                                   | 평면 |
| 대화 응답         | `runs`                                   | 평면 |
| 블록 드롭 규칙    | `runs`                                   | 평면 |
| 몹 드롭 항목      | `runs`                                   | 평면 |
| 게이트 만료       | `onExpire` 안의 `function`               | 평면 |
| 팩 명령           | `runs`                                   | 평면 |

함수와 스크립트가 둘 다 주어지면 함수가 먼저 실행되고, 그다음 스크립트가 실행됩니다. 카드, 대화 응답, 게이트 만료는 예외입니다. 거기서는 스크립트가 먼저 실행되며, 스크립트가 `"cancel"`을 반환하면 함수는 실행되지 않습니다.

카드, 게이트, 구역, 제작 규칙, 대화 시작이나 응답, 블록 드롭, 몹 드롭, 플레이어 전리품의 `when`은 JSON 키 옆에 `script` 멤버도 받습니다. 스크립트는 참 또는 거짓을 반환하며, 참을 반환할 때만 조건이 성립합니다. 몹 드롭에서 `when`은 몹을 판단하며, 스크립트는 그 몹을 `entity`로 봅니다.

`"cancel"`을 반환하는 스크립트는 그 트리거를 취소할 수 있는 곳에서 이벤트를 취소합니다. 피해 규칙에서는 피해가 없고, 게이트 만료에서는 플레이어가 그 체류 동안 머뭅니다. 카드에서는 카드가 취소되며, 대화 응답은 거부되고 노드를 다시 그립니다. 블록 또는 몹 드롭 스크립트에서는 드롭이 지워지고, 제작 규칙에서는 제작이 거부됩니다.

실패한 스크립트는 변화가 없는 것으로 칩니다. 그래서 깨진 스크립트가 그 주변의 정의를 망가뜨리지 않습니다. 실패할 때마다 스크립트의 스택 추적과 함께 오류를 기록하며, 모드 설정의 `errorLogLimit`에 이를 때까지 기록합니다. 그 뒤로는 다음 리로드 전까지 그 스크립트의 오류를 기록하지 않습니다. 리로드하면 `memory`, 예약된 함수, 컴파일된 스크립트가 함께 지워집니다.

### 스크립트 파일이 놓이는 곳

스크립트와 관련된 모든 것은 팩의 `scripts/` 폴더 아래에 있습니다. 이벤트 항목은 `scripts/events/`에 둡니다. `.js` 파일은 `scripts/` 아래 어디에나 둘 수 있으며, `scriptFile`이 팩 경로로 이름을 정합니다. 그래서 `"scriptFile": "scripts/trophy_altar.js"`는 `<namespace>/scripts/trophy_altar.js`를 읽습니다. 아이템과 팩 명령도 같은 방식으로 `script` 또는 `scriptFile`을 써서 스크립트를 지정합니다([아이템](03-blocks-and-items-2.md#아이템), [팩 명령어](11-reference.md#팩-명령어) 참고).

아이템 스크립트는 플레이어가 아이템으로 우클릭할 때 서버에서 실행됩니다. `rdpl`, `item`(우클릭한 손에 든 스택), `hand`(문자열 `MAIN_HAND` 또는 `OFF_HAND`), `player`, `pos`(클릭한 블록이며, 공중 클릭이면 플레이어가 서 있는 블록), `facing`(클릭한 면이며, 공중 클릭이면 플레이어가 바라보는 방향으로 `north`나 `up` 같은 텍스트)를 받습니다. `"cancel"` 결과는 아이템의 `cooldown`만 건너뜁니다. 우클릭 자체는 그대로 일어납니다.

명령 스크립트는 `rdpl`, `sender`(메서드는 [팩 명령어](11-reference.md#팩-명령어) 참고)와 인수마다 변수 하나를 받습니다.

클라이언트 스크립트 항목은 `scripts/client/`에 둡니다. 그 `.js` 파일은 다른 것과 같이 `scripts/` 아래에 있으며, `scriptFile`로 같은 방식으로 이름을 줍니다. 서버가 아니라 클라이언트가 읽으며, [클라이언트 이벤트](#클라이언트-이벤트)의 일부입니다. HUD 파일도 부품의 스크립트를 지정할 수 있으며, [HUD 스크립트](#hud-스크립트)를 보세요. F3+T는 이것들을 다시 불러옵니다. 팩을 다시 훑고, 컴파일된 스크립트, 실패 횟수, 클라이언트 `memory()`, 예약된 함수를 지운 뒤 파일을 다시 읽습니다.

### rdpl 객체

스크립트는 `rdpl`을 통해 게임에 닿습니다. 그 멤버는 다음과 같습니다:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| 멤버                                                             | 하는 일                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | 플레이어입니다. 이벤트에 플레이어가 없으면 `null`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `level`                                                          | 월드입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `runCommand(command)`                                            | 플레이어로서 명령을 실행합니다. 플레이어가 없으면 월드 스폰 지점에서 실행합니다. 권한 레벨은 설정의 `scriptLevel`(기본값 2)입니다. 성공하면 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `give(item, count)`                                              | 플레이어에게 그 아이템을 그 개수만큼 줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `actionbar(text)`                                                | 플레이어의 액션바에 텍스트를 보여 줍니다. 플레이어가 없으면 아무것도 하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `cooldown(item, time)`                                           | 그 아이템을 플레이어에게 `time`만큼 쿨다운에 둡니다. `time`은 틱 수이거나 `"500ms"`, `"1.5s"`처럼 쓴 텍스트입니다(`schedule` 참고). 플레이어가 없으면 아무것도 하지 않습니다. 알 수 없는 아이템이나, 숫자도 이런 텍스트도 아닌 시간은 플레이어 유무와 관계없이 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `card(id, "key=value", ...)`                                     | 주어진 인수로 카드를 띄웁니다. 알 수 없는 카드 id이거나 플레이어가 없으면 false를, 그 밖에는 true를 돌려줍니다. `key=value`가 아닌 인수는 무시합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `schedule(time, function)`                                       | `time`이 지난 뒤 함수를 실행하며, 최소 1틱 뒤입니다. `time`은 틱 수이거나, `"500ms"` 또는 `"0.3s"`처럼 숫자에 `ms` 또는 `s`를 붙인 텍스트이며, 소수일 수 있습니다. 텍스트는 1초를 20틱으로 치며 올림합니다. 그래서 `"3s"`는 60틱, `"500ms"`는 10틱, `"0.3s"`는 6틱, `"1ms"`는 1틱입니다. 그 밖의 텍스트, 예를 들어 `"junk"`는 스크립트 오류입니다. `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`이 기록되며 아무것도 예약되지 않습니다. 동시에 최대 1000개가 기다릴 수 있고, 그 이상은 버려집니다. 리로드나 오버월드 언로드 시 대기열이 비워집니다. 플레이어가 있는 이벤트가 예약한 함수는 실행 시점에 그 플레이어가 오프라인이면 버려집니다                           |
| `data()`, `data(player)`, `teamData(name)`                       | `get`, `set`, `has`, `remove`를 가진 저장 공간입니다. 텍스트, 숫자, true/false, 객체, 배열, 아이템 스택, NBT 컴파운드를 담으며 월드 저장에 보관됩니다. `get`은 객체나 배열을 새 사본으로 돌려주므로, 바꾼 뒤 다시 `set`해야 변경이 남습니다. 스택은 아이템 스택으로 돌아옵니다. `set`은 값이 함수나 다른 Java 객체를 담거나, `rdpl_type` 키를 가진 객체이거나, 자기 자신을 담고 있거나, 16단계보다 깊게 중첩되었거나, 저장 시 64 KB를 넘으면 스크립트 오류를 내고 키 이름을 적은 뒤 이전 값을 유지합니다. 숫자는 바이트가 아니라 숫자로 저장됩니다. `data()`는 월드의 것, `data(player)`는 플레이어의 것, `teamData(name)`은 팀의 것입니다. 월드에 저장 공간이 없으면 `data()`와 `teamData`는 `null`을 돌려주며, 플레이어가 없으면 `data(player)`는 스크립트 오류를 냅니다 |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | id(예: `minecraft:diamond`)와 개수로 아이템 스택을 만듭니다. 세 번째 인수로 메타데이터 값을 주거나, 스택의 `save()`가 돌려준 컴파운드로 만들 수 있습니다. 알 수 없는 아이템, 1보다 작은 개수, 비어 있는 저장 컴파운드는 스크립트 오류를 냅니다. 스택은 아이템 스택의 모든 메서드를 가지며, 그 `save()`는 NBT 컴파운드를 돌려주고, 이것을 `stack(saved)`에 넘기면 같은 스택이 됩니다                                                                                                                                                                                                                                                                                                                                                                                        |
| `clearData(scope)`                                               | 저장된 데이터를 비웁니다. 범위는 `"world"`, 스크립트가 실행되는 플레이어의 `"player"`, 또는 `"team:<name>"`입니다. 다른 범위는 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sync(name, value)`                                              | 플레이어의 동기화 값을 설정하며, 이벤트에 플레이어가 없으면 월드의 값을 설정합니다. 값은 텍스트, 숫자, true/false여야 하며, 아니면 호출이 스크립트 오류를 냅니다. 설정되면 true를, 동기화 규칙이 거부하면 false를 돌려주며 이유는 로그에 남깁니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `syncTo(player, name, value)`                                    | `sync`와 같으며, 다른 플레이어에 대해 합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `syncAll(name, value)`                                           | `sync`와 같으며, 월드에 대해 합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `unsync(name)`                                                   | 플레이어의 값을 지우며, 이벤트에 플레이어가 없으면 월드의 값을 지웁니다. 지울 값이 있었으면 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unsyncFor(player, name)`                                        | 다른 플레이어에 대해 `unsync`와 같습니다. 제거할 값이 있었으면 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unsyncAll(name)`                                                | 월드에 대해 `unsync`와 같습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `syncedFor(player, name)`                                        | 다른 플레이어에 대해 `synced`와 같습니다: 그 플레이어 자신의 값, 그다음 팀의 값, 그다음 월드의 값, 그다음 기본값 순입니다. 설정된 값이 없으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `synced(name)`                                                   | 읽기에서 보이는 값을 돌려줍니다. 플레이어 자신의 값, 그다음 플레이어 팀의 값, 그다음 월드의 값, 그다음 기본값 순입니다. 이벤트에 플레이어가 없으면 월드의 값, 그다음 기본값입니다. 설정된 값이 없으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | 스테이지를 확인하거나, 더하거나, 뺍니다. 스테이지는 팩의 스테이지 제공자 설정에 따라 GameStages 스테이지이거나 플레이어의 태그입니다([팩 옵션](02-how-packs-work.md#팩-옵션) 참고). 플레이어가 없으면 `hasStage`는 false를 돌려주고, 나머지 둘은 아무것도 하지 않습니다. 팩이 설정한 태그는 죽은 뒤에도 유지됩니다(GameStages가 설치되어 있으면 GameStages가 자체 스테이지를 유지합니다)                                                                                                                                                                                                                                                                                                                                                                                   |
| `score(objective)`, `setScore(objective, value)`                 | 스코어보드 목표에 대한 플레이어 점수를 읽거나 설정합니다. 플레이어가 없으면 `score`는 0을 돌려주고 `setScore`는 아무것도 하지 않습니다. `setScore`는 알 수 없는 목표에 대해 플레이어 유무와 관계없이 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `team()`                                                         | 플레이어 팀의 이름입니다. 팀이 없거나 플레이어가 없으면 빈 문자열입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamMembers()`                                                  | 플레이어 팀에 있는 온라인 플레이어의 읽기 전용 목록입니다. 플레이어가 없으면 비어 있습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `joinTeam(name)`                                                 | 팩에서 그 이름의 팀에 플레이어를 넣습니다. 팀의 자체 가입과 같아서 `team_joined`와 `team_left` 카드, `team_join`과 `team_leave` 이벤트가 발생합니다. 팩이 정의하지 않은 이름이거나 플레이어가 없으면 false를, 그 밖에는 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `teamScore(objective)`                                           | 스코어보드 목표에서 플레이어 팀의 점수입니다. 알 수 없는 목표, 팀이 없는 플레이어, 또는 플레이어가 없으면 0을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `addScore(objective, points)`                                    | 팩의 `scores` 파일에 있는 점수 목표에 플레이어의 점수를 더합니다. 킬이나 카드가 점수를 주는 방식과 같으므로 `individuals`, `teamTotals`, `ends`와 규칙의 차원이 적용되며, 점수에 도달한 라운드는 끝납니다. 팩이 점수를 매기지 않는 목표이거나, 라운드가 끝난 뒤이거나, 플레이어가 없으면 아무 일도 하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `roundRunning()`                                                 | 라운드가 진행 중이고 그 라운드가 끝나며 팀을 잠그면 true입니다. 라운드 사이이거나 그런 라운드가 없으면 false입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rank(entity)`                                                   | 엔티티가 굴린 몹 등급의 키(예: `mypack:elite`)이며, 등급이 없으면 빈 문자열입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dialog(id)`                                                     | 화자 없이 플레이어에게 그 id의 대화를 엽니다. 알 수 없는 대화 id이거나 플레이어가 없으면 false를, 그 밖에는 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `run(kind, id, args)`                                            | 플레이어를 위해 카드, 대화, 게이트, 명령, 라운드 또는 구역을 시작합니다. `args`는 카드가 받는 `key`와 `value` 쌍의 객체이며, 다른 종류는 이를 무시합니다. 팩이 그런 id를 가지고 있지 않거나 플레이어가 필요한데 없으면 false를 돌려주고 그 이유를 기록합니다. 그 밖의 종류는 `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`를 기록합니다                                                                                                                                                                                                                                                                                                                                                                  |
| `loot(table)`                                                    | `minecraft:chests/simple_dungeon`처럼 그 id의 전리품 테이블을 플레이어 위치에서 굴리고(플레이어가 없으면 월드 스폰), 스택을 목록으로 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `def(kind, id)`                                                  | `cards`나 `dialogs` 같은 그 종류 정의의 불러온 JSON을 읽기 전용으로 줍니다. 객체가 고정되어 있으므로 사본을 바꿉니다. 알 수 없는 종류, 없거나 잘못된 파일, 또는 실행 중인 스크립트가 없을 때는 `undefined`를 주고 그 이유를 기록합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `emit(name, values)`                                             | `scripts/events`에서 그 이름을 쓰는 항목에 스크립트 이벤트 `pack:<name>`을 발생시키며, `values`를 그 바인딩으로 씁니다. 그중 하나가 취소하면 true, 아니면 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `isDisabled(itemId)`                                             | 스크립트가 실행되는 차원에서 [비활성화된 블록과 아이템](04-crafting-loot-and-trade.md#비활성화된-블록과-아이템)이 이 아이템을 비활성화하면 true입니다. `minecraft:wool` 또는 `minecraft:wool:5` 같은 id를 받으며, 어떤 아이템에도 없는 id는 로그에 남기고 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hearts()`                                                       | 하트 규칙에 따른 플레이어의 하트 수입니다(예: `10`). 플레이어가 없으면 `0`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `grantHearts(id)`                                                | `when`을 무시하고, 그 `id`의 하트 보상 또는 손실을 플레이어에게 줍니다. 지급되면 true, 그런 항목이 없거나 `while_met` 항목이거나 한도에 도달했으면 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `gate(name)`                                                     | 그 키나 파일 이름의 [게이트](06-the-world-2.md#게이트)입니다. 없으면 스크립트 오류가 납니다. `open()`은 게이트가 이벤트의 플레이어를 통과시키면 true입니다. `grant(player)`는 플레이어에게 게이트를 열고, `revoke(player)`는 다시 닫습니다. `/rdplserver gate grant`와 `revoke`가 하는 일과 같습니다. 팀 게이트에서 플레이어에게 팀이 없으면 `grant`는 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hasAdvancement(id)`                                             | 플레이어가 그 발전 과제를 가지고 있으면 true입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight(player)`                                                 | 무게 막대가 세는 방식대로, 아이템 무게 규칙에 따른 플레이어의 소지 무게입니다. 무게가 정의되지 않았거나, 규칙이 세지 않는 플레이어(예: `creative`를 설정하지 않은 크리에이티브 모드 플레이어)이면 0입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weightLimit(player)`                                            | 보너스를 포함한 플레이어의 무게 한도입니다. 무게가 정의되지 않았으면 0입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.scan(player, match)`                                      | 플레이어 인벤토리와 그 안의 셜커 상자에서 맞는 아이템 개수를 셉니다. `match`는 아이템 id, `#` 형식, 또는 스택마다 호출되는 함수입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.scanAt(x, y, z, match)`                                   | 같은 개수를, 그 위치의 컨테이너 블록에 대해 셉니다. `respectClaims`가 켜져 있을 때 플레이어가 건축할 수 없는 클레임 안에서는 0입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.capability(x, y, z, type)`                                | 그 위치 블록의 핸들러를 `type`에 대해 돌려줍니다. `type`은 `"items"`, `"fluids"`, `"energy"` 중 하나입니다. 먼저 면 없이 블록에 묻고, 그다음 여섯 면 각각에 묻습니다. `"items"`는 일반 인벤토리 블록도 받습니다. 블록이 로드되지 않았거나, 그런 핸들러가 없거나, `respectClaims`가 켜져 있을 때 플레이어가 건축할 수 없는 클레임에 있거나, `type`이 그 밖의 값이면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scanAt(who, match)`                                       | 같은 개수를, 엔티티의 아이템 저장소에 대해 셉니다. `who`는 엔티티 또는 그 UUID 문자열입니다. 엔티티가 로드되지 않았거나 저장소가 없으면 0을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.capability(who, type)`                                    | 위치 형태와 같으며, 엔티티의 저장소에 대해서입니다. `who`는 엔티티 또는 그 UUID 문자열이고, `type`은 `"items"`, `"fluids"`, `"energy"` 중 하나입니다. 엔티티가 로드되지 않았거나 그 종류의 저장소가 없으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.biome(x, y, z)`                                           | 그 위치의 생물 군계 id입니다(예: `minecraft:plains`). 위치가 로드되지 않았으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.caveRegion(x, y, z)`                                      | 그 위치의 동굴 지역 키입니다(예: `mypack:crystal`). 어떤 동굴 지역에도 없거나 위치가 로드되지 않았으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `claimAt(pos)`                                                   | 그 위치에 있는 클레임 소유자의 이름이며, 없으면 빈 문자열입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.nearest(kind, x, y, z)`                                   | 그 종류의 가장 가까운 구조물을 `x`, `y`, `z`를 가진 객체로 돌려주거나 `null`을 돌려줍니다. `kind`는 RDPL이 배치한 구조물의 이름으로, `/rdpl goto`가 받는 이름과 같습니다. RDPL이 이미 기록한 위치만 읽으므로 월드를 검색하지 않습니다. 바닐라 구조물은 `/locate`로 찾습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.inStructure(x, y, z, id)`                                 | 위치가 구조물 안에 있거나 배치된 구조물에서 32블록 안에 있으면 true입니다. `id`는 바닐라 구조물 이름 또는 배치된 구조물 이름입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.dimension()`                                              | 월드 차원 특성을 읽기 전용으로 보여 주는 객체로, `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments`(사용 중인 환경 이름), `season`(계절 이름 또는 `null`)을 담습니다. 정의가 없는 차원은 바닐라 값을 보고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `playIntro()`                                                    | `when`과 `requires`가 그 플레이어에게 맞는 파일로 월드 인트로를 재생합니다. 플레이어가 이미 본 `once` 파일도 포함됩니다. 시작되면 true입니다. 플레이어가 없거나, 이미 인트로를 읽는 중이거나, 바닐라 클라이언트이거나, 적용되는 파일이 없으면 false입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environment(dimension)`                                         | 차원 id의 사용 중인 환경 이름입니다(예: `["default", "storm"]`)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `season(dimension)`                                              | 차원 id의 현재 계절 이름입니다. 계절이 없으면 `null`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.placeStructure(template, x, y, z)`                        | 그 위치에 구조물 템플릿을 놓습니다. 그런 템플릿이 없으면 false를 돌려줍니다. `respectClaims`가 켜져 있을 때 일부라도 플레이어가 건축할 수 없는 클레임에 걸치면 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.summon(id, x, y, z, nbt)`                                 | 그 위치에 선택적 NBT와 함께 엔티티를 소환합니다. 잘못된 NBT는 스크립트 오류(`Bad entity NBT`)를 내며, 엔티티를 만들 수 없거나, `respectClaims`가 켜져 있을 때 그 위치가 플레이어가 건축할 수 없는 클레임이면 false를 돌려줍니다. NBT가 비어 있으면 몹은 자연 소환과 같은 초기 설정도 받습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

#### 클라이언트 rdpl 객체

클라이언트 스크립트는 더 작은 `rdpl`을 받습니다. 서버 멤버인 `data`, `runCommand`, `give`, `summon`, `sync`와 위 표의 나머지는 거기에 없으며, 호출하면 그 이름을 적은 스크립트 오류가 납니다.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| 멤버                                | 하는 일                                                                                                                                                      |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `player`, `level`                   | 클라이언트 자신의 플레이어와 월드이며, 읽기만 합니다. `client_start`와 `client_logout`에서 `player`는 `null`입니다                                           |
| `synced(name)`                      | 서버가 이 클라이언트에 보낸 동기화 값이며, 설정되지 않았으면 `null`입니다                                                                                    |
| `memory()`                          | 클라이언트 전체가 쓰는 맵 하나이며, 모든 클라이언트 스크립트가 함께 씁니다. 리로드하거나 월드를 떠나면 비워집니다                                            |
| `chat(text)`                        | 이 플레이어에게만 보이는 채팅 한 줄을 출력합니다                                                                                                             |
| `stage(tag)`                        | 클라이언트가 그 스테이지를 가지고 있으면 true, 아니면 false입니다                                                                                            |
| `season()`                          | 서버가 이 클라이언트에 마지막으로 보낸 계절 이름입니다                                                                                                       |
| `weight()`                          | 서버가 이 클라이언트에 마지막으로 보낸 소지 무게입니다                                                                                                       |
| `keyDown(key)`                      | 그 키가 눌려 있는 동안 true이며, 키 바인드 파일이 쓰는 이름(예: `key.keyboard.left.shift`)으로 지정합니다. 알 수 없는 이름이면 false입니다                   |
| `actionbar(text)`                   | 액션바에 텍스트를 보여 줍니다                                                                                                                                |
| `toast(title, text)`                | 그 제목과 텍스트의 토스트를 보여 줍니다                                                                                                                      |
| `sound(id)`                         | 소리 이벤트를 최대 음량과 보통 음높이로 재생합니다. 등록되지 않은 id는 로그에 남고 아무것도 재생하지 않습니다                                                |
| `send(name, values)`                | 서버에 메시지를 보냅니다. [클라이언트의 메시지](#클라이언트의-메시지)를 보세요                                                                               |
| `schedule(ticks, function)`         | 그 틱 수가 지난 뒤 함수를 실행하며, 1틱보다 빨리 실행하지 않습니다. 서버의 `schedule`과 같은 시간을 받습니다. 리로드하거나 월드를 떠나면 대기열이 비워집니다 |
| `implement(interfaceName, methods)` | 리스너를 기대하는 Java 클래스를 위해 서버와 같습니다. 호출은 클라이언트 스레드에서 5 ms 제한 아래 실행됩니다                                                 |

`java(className)`도 서버와 같이 있습니다. 그리기 호출은 `rdpl`에 없으며, HUD 스크립트는 `draw`로 받습니다. [HUD 스크립트](#hud-스크립트)를 보세요.

### 스크립트가 닿을 수 있는 것

모든 스크립트는 `java(className)`을 받습니다. 이벤트 스크립트, 아이템 스크립트, 명령 실행 함수 스크립트, 예약된 함수, 레지스트리 스크립트, `calls` 스크립트가 해당합니다. 이 함수는 `net.minecraft.item.ItemFood`처럼 완전한 이름으로 지정한 클래스를 돌려주므로, 스크립트가 그 클래스의 정적 메서드를 부르거나 `new`로 객체를 만들 수 있습니다. 게임의 클래스패스에 있는 클래스라면 허용 목록 없이 어떤 것이든 요청할 수 있으며, `java.lang.Runtime`과 리플렉션 객체를 포함해 거부되는 클래스는 없습니다. 아직 로드되지 않은 클래스라면 호출이 그 클래스를 로드하고 초기화합니다. 클래스가 아닌 이름은 `The class <name> was not found`로 실패합니다. 이 사이드(서버 또는 클라이언트)에 없는 클래스가 필요한 클래스, 예를 들어 메서드가 클라이언트 전용 타입을 쓰는 클래스를 서버가 쓰려 하면 `The class <name> cannot be used on this side`로 실패합니다. 이때 빠진 클래스 이름을 적으며, 서버는 계속 실행됩니다. `Packages`는 어떤 스크립트에도 없습니다.

`rdpl.implement(interfaceName, methods)`는 완전한 이름의 인터페이스를 구현하는 Java 객체를 돌려주므로, 스크립트가 리스너를 그 인터페이스를 기대하는 Java 클래스에 넘길 수 있습니다. `methods`는 함수 속성이 인터페이스의 메서드인 객체입니다. 예를 들면 `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`와 같습니다. 이 객체에 대한 호출은 서버 스레드에서 맞는 함수를 실행하며, 다른 스크립트 실행과 같은 시간 제한과 틱 예산을 적용받습니다. 인수는 스크립트 값으로 함수에 전달되고, 함수의 결과는 메서드의 반환 타입으로 변환됩니다. 객체에 없는 메서드는 인터페이스에 기본 메서드가 있으면 그것을 실행하고, 없으면 반환 타입의 기본값(0, false 또는 null)을 돌려주며 로그에 한 줄을 남깁니다. `equals`, `hashCode`, `toString`은 객체 자신에 대해 동작합니다. 서버 스레드가 아닌 다른 스레드의 호출은 스크립트를 실행하지 않고 그 기본값을 돌려주며 로그에 한 줄을 남깁니다. 함수가 예외를 던지면 다른 스크립트 실패처럼 기록되며, 호출은 그 기본값을 돌려줍니다.

### 제한

- 실행은 50ms가 지나면 멈추며, 로그 오류에 스크립트 이름이 적힙니다. 엔진은 10000개 명령마다 시계를 확인하므로, 실행이 제한을 조금 넘길 수 있습니다.
- `try`/`catch`로도 그 제한을 넘겨서 실행을 살릴 수 없습니다.
- 오류는 스크립트의 팩 경로와 함께 기록되며, 게임을 멈추지 않습니다.
- `every`와 필터는 스크립트가 실행되기 전에 확인하므로, 맞지 않는 이벤트는 비용이 거의 들지 않습니다.
- 스크립트는 한 번 컴파일되어 `/rdplserver reload`까지 캐시됩니다.
- 클라이언트 스크립트는 실행마다 5 ms가 지나면 멈춥니다. 이를 정하는 설정은 없으며, 같은 10000개 명령 시계 확인이 적용되므로 조금 넘길 수 있습니다.
- 세 번 연속으로 실패하거나 너무 오래 실행된 스크립트는 다음 리로드 전까지 꺼집니다. 정상 실행이 한 번 나오면 횟수는 다시 셉니다. 실패는 스크립트에 대해 세어지므로, 마우스를 올릴 때마다 실패하는 `tooltip` 스크립트는 세 번 올린 뒤에 꺼집니다. 서버에서는 `disableOnError`가 어떤 종류를 이렇게 만들지 정합니다.
- 꺼졌거나 실패한 클라이언트 스크립트는 클라이언트 실행 폴더의 `logs/rdpl.log`에만 기록됩니다. 채팅으로 알리지 않습니다.
- `rdpl.send`로 보낸 메시지는 이름이 96자 이하이고 JSON으로 2048바이트 이하여야 하며, 서버는 플레이어 한 명당 `every` 틱에 하나를 받습니다. [클라이언트의 메시지](#클라이언트의-메시지)를 보세요.

### 스크립트 설정

*scripts*

이 설정은 구성 파일의 `scripts` 카테고리에 있고, `scriptLevel`은 `commands`에 있습니다. `commandLevels`는 구성 파일에 없으며, [월드 템플릿](06-the-world-1.md#월드-템플릿)의 `settings`에 넣습니다.

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| 키                      | 값                           | 기본값    | 역할                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------------- | ---------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `disableOnError`        | 이벤트 종류 목록 또는 `none` | 비어 있음 | 스크립트가 실패하거나 너무 오래 걸릴 때 다음 리로드까지 그 스크립트를 끄는 이벤트 종류입니다. 비어 있으면 기본값이 유지됩니다. 기본값은 `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn`, `player_login`을 뺀 모든 종류입니다. `none`이면 어떤 스크립트도 끄지 않습니다. 목록을 주면 기본 집합을 대신합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `errorLogLimit`         | 정수, 제한 없음은 `0`        | `0`       | 한 스크립트에 대해 로그가 이름을 붙여 적는 오류의 수입니다. 한도에 닿으면 스크립트가 그만큼 기록했다는 한 줄이 나오고, 그 뒤의 오류는 다음 리로드까지 기록되지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `timeLimitMs`           | 밀리초, 1 이상               | `50`      | 스크립트 한 번의 실행이 멈추기 전까지 걸릴 수 있는 시간입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `tickBudgetMs`          | 밀리초, 제한 없음은 `0`      | `0`       | 모든 스크립트가 서버 한 틱에 함께 쓸 수 있는 최대 시간입니다. 그 시간이 다 된 뒤 시작될 스크립트 실행은 다음 틱까지 기다리며, 실행할 시각이 된 예약 함수는 그동안 대기열에서 기다립니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `maxScheduledPerScript` | 정수, 제한 없음은 `0`        | `0`       | 한 스크립트가 한 번에 기다리게 둘 수 있는 예약 함수의 수입니다. 그 이상은 버려집니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `respectClaims`         | `true` 또는 `false`          | `false`   | `true`: `placeStructure`, `summon`, `capability`의 위치 형태, `scanAt`은 스크립트의 플레이어가 짓지 못하는 클레임 안의 자리를 거부합니다. 플레이어가 없으면 어떤 클레임이든 거부합니다. `false`는 클레임을 무시합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `stopOnCancel`          | `true` 또는 `false`          | `true`    | `true`이면 `mod_event`나 훅 항목은 처음 취소될 때 이벤트를 멈춥니다. `false`이면 나머지 항목도 계속 실행합니다. 다른 모든 이벤트는 항상 처음 취소될 때 멈춥니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `commands.scriptLevel`  | `0`~`4`                      | `2`       | `rdpl.runCommand`가 명령을 실행하는 권한 레벨입니다. `2`는 명령 블록이 할 수 있는 것을, `4`는 모든 것을 실행하게 합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `commandLevels`         | `name=level` 목록            | 비어 있음 | 월드 템플릿의 `settings`에 넣으며, 예를 들어 `["gate=3", "weight own=0", "talk open=2"]`처럼 씁니다. `/rdplserver`의 각 부분에 대한 권한 레벨이며, 부분마다 `name=level` 항목 하나를 씁니다. `goto`가 쓰는 척도를 따르며, `4`는 모든 사람에게 그 부분을 닫고, `3`은 운영자, `2`는 명령 블록을 포함하고, `0`은 누구나입니다. 목록에 없는 부분은 자체 레벨을 유지합니다. `card`, `data`, `portway`, `environment`, `season`, `portal`, `talk open`은 `2`이고, `intro`, `team`, `round`, `game`, `sneak`, `talk`, `weight own`은 `0`입니다. `weight own`은 자신의 무게를 읽는 평범한 `/rdplserver weight`입니다. `claim`, `unclaim`, `claims`는 `commandLevel` 클레임 설정의 레벨이고, 그 밖의 모든 부분은 `3`입니다. `goto`와 `game`은 `gotoLevel`과 `gameLevels`를 유지합니다. 탭 자동 완성은 보낸 사람이 실행할 수 있는 부분만 보여 줍니다 |

## 제어 계층

*제어*

생성을 멈추거나 바꾸는 모든 것은 그룹으로 묶여 있으며, 각 그룹은 설정의 `control` 범주에 키 하나를 가지고 세 가지 값 중 하나를 취합니다.

| 값        | 의미                                                             |
| --------- | ---------------------------------------------------------------- |
| `default` | 팩이 결정합니다. 팩이 비워 둔 곳은 이 모드의 기본값으로 채웁니다 |
| `global`  | 팩의 설정은 무시되고 이 모드의 기본값을 씁니다                   |
| `off`     | 그룹이 완전히 비활성화되며 어떤 팩도 활성화할 수 없습니다        |

그룹은 `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands`, `server`입니다.

설정은 **생물 군계 → 월드 템플릿 → 기본값** 순으로 결정됩니다. 설정에서는 누가 우선할지만 정하고, 값 자체는 월드 템플릿의 `settings` 블록에 넣습니다. 이전 버전은 설정에서도 값을 읽습니다. 설정에 남아 있는 값은 무시되니 월드 템플릿으로 옮기세요:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

그룹의 제어가 `default`이면 이 값이 우선하고, `global`이면 무시하고 기본값을 쓰며, `off`이면 어떤 팩이 무엇을 지정하든 그룹 전체가 아무 일도 하지 않습니다.

[목차](../../HOWTO.md#한국어) · [← 이전](08-game-modes.md) · [다음 →](09-control-2.md)
