[목차](../../HOWTO.md#한국어) · [← 이전](08-game-modes.md) · [다음 →](09-control-2.md)

# 제어

## 스크립팅

팩 JSON이 이름을 지정한 스크립트만 실행됩니다. 지정은 `scriptFile`(팩 안의 `.js` 파일)이나 `script`(JSON 안에 직접 쓴 JavaScript)로 합니다. JSON이 이름을 대지 않은 `.js` 파일은 결코 실행되지 않습니다.

스크립트는 ES6 JavaScript입니다. RDPL은 모드에 내장된 Rhino 엔진으로 인터프리터 모드에서 실행합니다.

이 절은 동작하는 스크립트 하나를 따라가는 안내로 시작하고, 이어서 참조 내용을 줍니다. 이벤트, `rdpl` 객체, 스크립트가 받는 값, 작동하는 JavaScript, 오류가 가는 곳을 다룹니다.

### 스크립트 켜기

올바른 항목이 있는 `scripts/events/*.json` 파일을 가진 팩은 팩이 로드되는 즉시 스크립트를 실행하며, `/rdplserver reload`는 다시 불러옵니다.

게임의 설정 파일 어디에도 이벤트 스크립트, 아이템 스크립트, `rdpl`을 끄는 항목은 없으며, 스크립트가 꺼져 있거나 허용되지 않아 건너뛰었다고 적는 로그 줄도 없습니다.

레지스트리 스크립트만 예외입니다. 게임이 로드되는 동안 실행되므로 `content` 범주에서 `load`가 켜져 있어야 하고(기본값), `vanillaClients`가 꺼져 있어야 합니다(기본값). 둘 중 하나라도 바뀌면 레지스트리 스크립트는 실행되지 않으며, 그렇다고 알리는 줄도 없습니다. `load`가 켜져 있고 `vanillaClients`가 꺼져 있을 때, 어느 모드도 제공하지 않는 레지스트리를 가리키는 항목은 `no mod provides the registry '<name>', ignoring it`로 기록됩니다.

그러므로 설치되어 있지만 아무 일도 하지 않는 스크립트는 꺼져 있는 것이 아닙니다. 대신 팩 JSON과 로그를 확인하세요([오류가 가는 곳](#오류가-가는-곳) 참고).

### 첫 번째 스크립트

이 팩은 금괴가 든 상자를 하나 씁니다. 플레이어가 상자를 부수면 액션바에 상자가 담고 있던 금괴 수가 표시됩니다. 팩은 `rdploader/`에 들어가는 zip 파일이며, 구조는 다음과 같습니다:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta`는 흔히 쓰는 형식입니다:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json`은 이벤트를 지정하고, 상자로 필터를 걸고, 스크립트 파일을 가리킵니다:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

`block_break`가 `pos`(부서진 블록의 위치)와 `rdpl`을 넘겨주므로 스크립트는 둘을 받습니다. 이벤트 종류 표에 나와 있습니다. `rdpl.world.scanAt`은 그 위치의 컨테이너에 든 금괴 수를 세고, `rdpl.actionbar`는 블록을 부순 플레이어에게 텍스트를 보여 줍니다.

직접 해 보려면:

1. zip 파일을 `rdploader/`에 넣고 월드를 시작하거나, 이미 실행 중인 월드에서 `/rdplserver reload`를 입력합니다.
2. 상자를 놓고, 금괴를 몇 개 넣은 뒤 부숩니다.
3. 액션바에 `Chest held 3 gold ingots, item handler: true`가 표시되며, 개수는 실제 수입니다.

아무 일도 없으면 게임 폴더의 `logs/rdpl.log`를 여세요. 키에 오타가 있거나, 알 수 없는 이벤트이거나, `scripts/`로 시작하고 `.js`로 끝나지 않는 `scriptFile`이 있는 항목은 파일 이름과 함께 거기에 기록되고 그 항목은 건너뜁니다. 실패한 스크립트는 줄 번호와 함께 `Script shrine:scripts/chest_broken.js failed: ...`로 기록됩니다.

### 더 많은 예제

아래 예제는 마지막 두 개를 빼고 모두 RDPLExampleScripts 팩의 `data/shrine/` 아래에 있습니다.

인라인 `script`는 `.js` 파일 없이 짧은 스크립트를 JSON 안에 둡니다. 스크립트의 마지막 값이 결과를 결정합니다. 텍스트 `'cancel'`로 끝나면 이벤트를 취소합니다. 이 항목은 플레이어가 막대기를 들고 있을 때 양을 때리는 것을 막고, 막대기에 2초 쿨다운을 겁니다:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

실행할 때마다 변수가 새로 시작되므로, 무언가를 기억해야 하는 스크립트는 `rdpl.data()`로 저장합니다. `player_login` 항목으로 실행되는 `scripts/login.js`는 플레이어의 방문 횟수를 셉니다:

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
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

접속한 플레이어에게 아이템만 주려는 팩에는 이벤트 항목이 필요 없습니다. `starting_items/` 폴더의 파일은 플레이어가 접속할 때 아이템을 줍니다:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| 키                 | 타입   | 기본값  | 설명                                                                                                                                                                                                                                                                                                                                                              |
| ------------------ | ------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | 불리언 | `false` | `true`이면 아이템을 주기 전에 플레이어의 인벤토리를 비웁니다                                                                                                                                                                                                                                                                                                      |
| `items`            | 목록   | 없음    | 지급할 스택입니다. 각 항목은 `item`(예: `minecraft:bread`, 다른 곳처럼 추가 데이터를 붙일 수 있음)과 1 이상인 `count`(기본 1), 그리고 선택 사항인 `slot`을 가집니다. `slot`은 0부터 40까지의 숫자이거나 `head`, `chest`, `legs`, `feet`, `offhand` 중 하나입니다. 이미 차 있는 슬롯이면 일반 지급으로 넘어가며, 잘못된 값이면 오류를 기록하고 첫 빈 슬롯을 씁니다 |
| `once`             | 불리언 | `true`  | `true`이면 파일이 나타난 뒤 처음 접속할 때 각 플레이어가 아이템을 받고 다시는 받지 않습니다. `false`이면 접속할 때마다 줍니다.                                                                                                                                                                                                                                    |

`once` 표시는 팩과 파일 이름별로 플레이어마다 저장되므로, 나중에 추가한 파일은 이미 접속한 적 있는 플레이어에게도 아이템을 줍니다. 인벤토리에 들어가지 않는 아이템은 플레이어 발밑에 떨어집니다. 아이템이 없거나 알 수 없는 항목은 파일 이름과 항목을 로그에 남기고 건너뜁니다.

`rdpl.schedule`은 함수를 나중에 실행합니다. `scripts/altar_placed.js`는 플레이어가 오버월드에 금블록을 놓을 때 실행되며, 월드의 데이터, 플레이어의 데이터, 팀의 데이터를 쓰고, 양을 소환하고, 5초 뒤에 두 번째 액션바 메시지를 보여 줍니다:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

`loot_drop` 스크립트는 `drops`로 몹이 떨어뜨리는 것을 바꿉니다. 이 예제는 좀비의 드롭에서 썩은 살점을 빼고 에메랄드를 하나 더합니다:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

`loot_roll` 스크립트는 몹의 드롭만이 아니라 모든 전리품 테이블의 결과에 작동합니다. 이 예제는 팩의 상자 테이블 `data/shrine/loot_tables/chests/vault.json`의 모든 굴림에 스크립트 `data/shrine/scripts/vault_roll.js`로 에메랄드를 하나 더합니다:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

반복문은 거꾸로 세며, 스택을 빼도 아직 확인하지 않은 스택의 자리가 밀리지 않게 합니다.

레지스트리 스크립트는 게임이 로드되는 동안 아이템을 추가합니다. 항목은 `scripts/events/`가 아니라 `scripts/registries/`에 둡니다:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

이름은 팩 자체의 네임스페이스에 있어야 하며, 여기서는 `shrine`입니다. 아이템이 게임에서 제대로 보이려면 여전히 모델, 텍스처, 언어 항목이 필요합니다.

### 작동하는 JavaScript

엔진은 Rhino이며 ES6 언어 수준으로 설정되고 해석 모드로 실행됩니다. 다음은 작동합니다:

- `var`, `let`, `const`. `let`과 `const`는 자신이 속한 블록 범위로 한정됩니다
- 화살표 함수, 기본 매개변수, 전개 및 나머지 연산자 `...`
- 템플릿 리터럴(예: `` `Visit ${visits}` ``)
- 배열과 객체의 구조 분해(선언과 매개변수 모두)
- `for...of`, `function*`를 쓴 제너레이터, `Symbol`
- `Map`, `Set`, `WeakMap`, `WeakSet`
- `JSON.parse`와 `JSON.stringify`, `Math`(`**` 연산자 포함)
- `??`, `??=`, `?.`
- `includes`, `startsWith`, `repeat`, `at` 같은 문자열 메서드, `includes`, `at`, `flatMap` 같은 배열 메서드, `Object.assign`과 `Object.fromEntries`

다음은 작동하지 않습니다:

- `class`. 파서가 거부하는 예약어이므로 이를 쓴 스크립트는 컴파일되지 않습니다. 대신 함수와 객체를 쓰세요.
- `async`와 `await`, 그리고 `import`와 `export`.
- 모든 스크립트의 `Packages`. 대신 `java(className)`을 쓰세요([스크립트가 닿을 수 있는 것](#스크립트가-닿을-수-있는-것) 참고).
- `console`, `setTimeout`, `require` 같은 브라우저와 Node의 이름. 스크립트에는 주어지지 않습니다. 기다릴 때는 `setTimeout` 대신 `rdpl.schedule`을 쓰세요.

실행할 때마다 변수가 새로 시작합니다. 한 실행에서 설정한 `var`는 다음 실행에서 사라집니다. 오래 남아야 하는 값은 `rdpl.data()`에 두세요.

실행은 약 50ms 뒤에 멈춥니다([제한](#제한) 참고). 호출 스택이 200단계를 넘으면 실패합니다.

### 스크립트가 받는 값

이벤트마다 스크립트에 고유한 값을 넘깁니다(이벤트 종류 표 참고). 이 값들은 게임 자체의 객체이므로, 스크립트는 `pos.getX()`나 `player.getScoreboardName()`처럼 게임의 Mojang 메서드 이름을 호출합니다. RDPL은 난독화된 게임 멤버에 대해 읽을 수 있는 이름을 매핑합니다.

아래 표는 흔한 메서드를 보여 주지만, Mojang 이름이 있는 메서드라면 어느 것이든 작동합니다. 예외는 `DamageSource`처럼 게임 타입을 인수로 받는 메서드입니다. 스크립트가 그런 객체를 만들 수 없으므로 이벤트 스크립트는 그것을 호출할 수 없습니다.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos`(블록 위치):

| 멤버                                     | 제공하는 값                 |
| ---------------------------------------- | --------------------------- |
| `getX()`, `getY()`, `getZ()`             | 좌표를 숫자로               |
| `above()`, `below()`                     | 한 블록 위 또는 아래의 위치 |
| `north()`, `south()`, `east()`, `west()` | 한 블록 옆의 위치           |
| `offset(x, y, z)`                        | 그만큼 이동한 위치          |

`state`(블록 상태):

| 멤버                            | 제공하는 값                                                  |
| ------------------------------- | ------------------------------------------------------------ |
| `getBlock()`                    | 블록                                                         |
| `String(state.getBlock())`      | `Block{...}` 안의 블록 id, 예: `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | 블록의 번역 키, 예: `block.minecraft.gold_block`             |
| `isAir()`                       | 공기 블록이면 true                                           |

`entity`와 `player`(플레이어는 더 많은 기능을 가진 엔티티입니다):

| 멤버                                            | 제공하는 값                                                                     |
| ----------------------------------------------- | ------------------------------------------------------------------------------- |
| `getName()`                                     | 텍스트 컴포넌트로서의 이름. 평문으로 받으려면 여기서 `getString()`을 호출하세요 |
| `getScoreboardName()`                           | 스코어보드가 쓰는 이름인, 평문 형태의 플레이어 이름                             |
| `getId()`, `getUUID()`                          | 숫자 id와 UUID(`toString()`을 호출해 문자열로 바꿈)                             |
| `blockPosition()`                               | 서 있는 블록의 위치                                                             |
| `getX()`, `getY()`, `getZ()`                    | 정확한 위치를 숫자로                                                            |
| `isRemoved()`                                   | 제거되었으면 true                                                               |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | 상태 값                                                                         |
| `getHealth()`, `getMaxHealth()`                 | 살아 있는 엔티티(몹이나 플레이어)의 체력                                        |
| `setHealth(value)`                              | 살아 있는 엔티티의 체력을 설정                                                  |
| `getMainHandItem()`                             | 주손에 든 아이템 스택                                                           |
| `level()`                                       | 있는 월드                                                                       |
| `getDisplayName()`                              | 채팅에 표시되는 이름(텍스트 컴포넌트)                                           |
| `getFoodData().getFoodLevel()` (플레이어)       | 플레이어의 허기 수치                                                            |
| `isCreative()` (플레이어)                       | creative 모드이면 true                                                          |
| `giveExperienceLevels(n)` (플레이어)            | 레벨을 줌                                                                       |
| `getTags()`                                     | 엔티티의 태그. `addStage`가 플레이어에 설정한 태그도 포함                       |

아이템 스택(예: `player.getMainHandItem()`이나 `drops.stack(0)`)에는 다음 메서드가 있습니다:

- `getCount()`는 스택에 든 아이템의 개수를 돌려줍니다.
- `isEmpty()`는 스택에 아이템이 없으면 true를 돌려줍니다.
- `getItem().getDescriptionId()`는 아이템의 번역 키(예: `item.minecraft.rotten_flesh`)를 돌려줍니다.
- `getHoverName()`은 스택의 이름을 텍스트 컴포넌트로 돌려줍니다.

단순 값:

| 이름         | 이벤트                              | 설명                                                                                                                                                                                                                                                       |
| ------------ | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | 공격한 엔티티이며, 낙하나 화염 등의 피해라면 `null`입니다. 쓰기 전에 확인하세요                                                                                                                                                                            |
| `damageType` | `entity_hurt`, `loot_drop`          | 텍스트, 피해 종류의 메시지 id(예: `player`, `mob`, `fall`, `lava`, `drown`)                                                                                                                                                                                |
| `amount`     | `entity_hurt`                       | 피해량을 숫자로                                                                                                                                                                                                                                            |
| `from`, `to` | `dimension_change`, `entity_travel` | 차원 이름(예: `minecraft:overworld`, `minecraft:the_nether`)                                                                                                                                                                                               |
| `tick`       | `server_tick`, `entity_tick`        | 월드 시간입니다. `server_tick`에서는 오버월드의 것입니다                                                                                                                                                                                                   |
| `event`      | `mod_event`                         | `class`에 적힌 클래스의 이벤트 객체입니다. 읽을 수 있는 메서드를 쓸 수 있습니다                                                                                                                                                                            |
| `drops`      | `loot_drop`, `loot_roll`            | 드롭 목록입니다. 이벤트 종류 표 아래를 보세요                                                                                                                                                                                                              |
| `dimension`  | `entity_tick`                       | 엔티티가 있는 차원 id입니다. 예: `minecraft:overworld`                                                                                                                                                                                                     |
| `shooter`    | `projectile_hit`                    | 발사체를 쏜 엔티티이며, 없으면 `null`입니다                                                                                                                                                                                                                |
| `target`     | `projectile_hit`                    | 발사체가 맞은 엔티티이며, 블록에 맞았으면 `null`입니다                                                                                                                                                                                                     |
| `hit`        | `projectile_hit`                    | 발사체가 맞은 것: `"entity"` 또는 `"block"`                                                                                                                                                                                                                |
| `table`      | `loot_roll`                         | 굴려진 전리품 표의 id입니다. 예: `minecraft:chests/simple_dungeon`                                                                                                                                                                                         |
| `targetType` | `loot_roll`                         | 표가 무엇을 위한 것인지이며, 경로의 앞부분에서 가져옵니다. 아래를 참고하세요                                                                                                                                                                               |
| `hurt`       | `entity_hurt`                       | 피해 객체입니다. `hurt.getAmount()`는 피해량이고, `hurt.setAmount(value)`는 그 값을 0 이상의 수로 바꿉니다. 둘 다 방어구 적용 전의 피해이므로, 방어구와 인챈트가 여전히 엔티티가 최종적으로 받는 피해를 줄입니다. 0으로 바꾸면 그 타격의 피해가 취소됩니다 |
| `swept`      | `map_reset`                         | 초기화로 제거된 개체 수입니다                                                                                                                                                                                                                              |
| `board`      | `board_move`, `board_end`           | `game board start`가 설정한 판의 이름입니다                                                                                                                                                                                                                |
| `game`       | `board_move`, `board_end`           | 게임 파일 이름입니다. 예를 들면 `chess`입니다                                                                                                                                                                                                              |
| `side`       | `board_move`                        | 움직인 쪽의 이름입니다                                                                                                                                                                                                                                     |
| `piece`      | `board_move`                        | 움직인 기물의 이름입니다                                                                                                                                                                                                                                   |
| `winner`     | `board_end`                         | 이긴 쪽의 이름이며, 무승부이면 `draw`입니다                                                                                                                                                                                                                |
| `reason`     | `board_end`                         | 게임이 끝난 방식입니다. 예를 들면 `checkmate`, `resign` 또는 `time`입니다                                                                                                                                                                                  |
| `card`       | `card_show`                         | 카드 규칙 키입니다                                                                                                                                                                                                                                         |
| `facing`     | `block_interact`, 아이템 스크립트   | 면을 글로 나타낸 값입니다: `down`, `up`, `north`, `south`, `west` 또는 `east`                                                                                                                                                                              |

`rdpl.level`은 서버 월드입니다. `rdpl.level.getBlockState(pos)`는 블록 상태를, `rdpl.level.getGameTime()`은 게임 시간을 줍니다.

### 오류가 가는 곳

스크립트 메시지는 모두 게임 폴더의 `logs/rdpl.log`로 갑니다. 실패한 스크립트가 게임을 죽이는 일은 없으며, 다른 스크립트를 멈추지도 않습니다. 줄에 나오는 이름은 파일이면 `<namespace>:<path>`(예: `shrine:scripts/chest_broken.js`), 인라인 스크립트면 `<entry file id>#<number>` 형식입니다.

| 경우                                     | 로그 줄                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 파일이 지정됐지만 없음                   | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| 컴파일 오류(오타, `class`)               | `Script <name> did not compile: <message>`이며, 다음 다시 불러오기 전까지 스크립트를 건너뜀                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| 실행 중 오류                             | `Script <name> failed: <message>`, 이어서 줄 번호가 붙은 스크립트 스택                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| 시간 제한 초과                           | `Script <name> took longer than 50 ms, stopped`, `timeLimitMs`가 다르게 정하지 않으면 50 ms이고, 클라이언트 스크립트는 5 ms입니다                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| 꺼짐                                     | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, 스크립트가 연속으로 세 번 실패하거나 시간을 넘길 때 기록됩니다. 정상 실행이 한 번 나오면 횟수는 다시 0부터 셉니다. `<side>`는 `server` 또는 `client`입니다. 서버에서는 `disableOnError` 설정이 어떤 종류를 이렇게 끌지 정합니다. 비워 두면 `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn`, `player_login`을 뺀 모든 종류가 꺼집니다. 클라이언트 스크립트는 항상 꺼지며, 그 사실은 기록으로만 남습니다 |
| 자바 클래스를 찾지 못함                  | `Script <name> failed: The class <name> was not found`, `java(className)`이 존재하지 않는 클래스를 가리킬 때 기록됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| 이쪽에서 쓸 수 없는 클래스               | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, 전용 서버에 없는 클래스를 필요로 하는 클래스일 때 기록됩니다                                                                                                                                                                                                                                                                                                                                                                                             |
| 인터페이스가 아님                        | `Script <name> failed: rdpl.implement: <interface> is not an interface`, `rdpl.implement`가 인터페이스가 아닌 클래스를 가리킬 때 기록됩니다                                                                                                                                                                                                                                                                                                                                                                                                                         |
| 인터페이스 없음                          | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, `rdpl.implement`가 존재하지 않는 클래스를 가리킬 때 기록됩니다                                                                                                                                                                                                                                                                                                                                                                                                                     |
| 함수가 없는 메서드                       | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, 표에 없는 메서드가 호출되고 인터페이스에 기본 구현이 없을 때 기록됩니다                                                                                                                                                                                                                                                                                                                                                                      |
| 서버 스레드가 아닌 곳의 메서드           | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, 호출은 0에 해당하는 값을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                               |
| 잘못된 타입을 반환한 메서드              | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, 호출은 0에 해당하는 값을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                  |
| 예약된 함수 실패                         | `Script scheduled function took longer than 50 ms, stopped`, 또는 `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `when` 스크립트가 실패하거나 시간을 넘김 | `Entry <id> is held back: its when script <name> failed`, 제작 규칙이면 이 줄이고, `The when script <name> failed, so the entry it gates is held back`, 카드, 구역, 이벤트면 이 줄입니다. 항목은 건너뛰고 팩의 나머지는 계속 실행됩니다                                                                                                                                                                                                                                                                                                                             |
| 항목을 불러오지 못함                     | `<file id>: <reason>, ignoring it`, 원인은 이벤트 표와 레지스트리 표 아래에 나열되어 있습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| 예약 함수가 너무 많음                    | `Script scheduler: too many scheduled script functions, dropped`, 한 번만 기록되며, 그 뒤로 `rdpl.schedule`은 줄 없이 추가 함수를 버리고 다시 불러올 때까지 그렇게 합니다                                                                                                                                                                                                                                                                                                                                                                                           |
| 한 스크립트의 예약 함수가 너무 많음      | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, 큐가 빌 때까지 스크립트마다 한 번씩 기록됩니다. `N`은 `maxScheduledPerScript`이며, 그 뒤의 함수는 로그 줄 없이 버려집니다                                                                                                                                                                                                                                                                                                                                                              |
| 틱 예산 초과                             | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, 틱마다 한 번 기록됩니다. `N`은 `tickBudgetMs`입니다. 그 뒤에 시작될 스크립트 실행은 다음 틱까지 건너뛰며, 실행 시점이 된 예약 함수는 큐에서 기다립니다                                                                                                                                                                                                                                                                                                                              |
| `errorLogLimit` 초과                     | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, 스크립트마다 한 번, `N`번째 뒤의 첫 오류에서 기록됩니다. `N`은 `errorLogLimit`입니다                                                                                                                                                                                                                                                                                                                                                                                  |

컴파일되지 않은 스크립트는 `/rdplserver reload`를 할 때까지 실패 상태로 남습니다. 파일을 고친 뒤 다시 불러오세요.

스크립트에서 `Packages`를 쓰는 것은 거부된 접근이 아닙니다. 그 이름이 아예 없으므로, 로그에는 참조 오류와 함께 `Script <name> failed:`가 적힙니다.

### 스크립트 이벤트

`data/<namespace>/scripts/events/*.json`

파일 이름은 자유롭게 정할 수 있습니다. RDPL은 폴더 안의 JSON 파일을 모두 읽으며, 여러 파일의 항목이 모두 적용됩니다. 파일 하나가 항목 하나입니다. 들을 이벤트, 선택적인 필터, 이벤트가 일어날 때 실행할 스크립트를 적습니다.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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
| `bus`         | `mod_event`만                    | 텍스트                                                 | `forge`                                   | 클래스가 발행되는 이벤트 버스입니다. 이 버전에서는 `forge`만 받습니다                                                                                                                                                                                                                                                                                                                      |
| `subclasses`  | `mod_event`만                    | 참/거짓                                                | `false`                                   | `true`이면 `class`를 상속한 모든 이벤트 클래스에 대해서도 항목을 실행합니다                                                                                                                                                                                                                                                                                                                |
| `hook`        | `mod_event`만                    | 객체                                                   | 없음                                      | Forge 이벤트 대신 다른 모드의 메서드로 이벤트를 받습니다. `class`를 대신하며, 아래 Forge 버스 밖의 훅에서 설명합니다                                                                                                                                                                                                                                                                       |
| `when`        | 아니요                           | 객체                                                   | 없음                                      | 다른 파일이 받는 조건을 그대로 씁니다. 대화의 `when`과 같으며, `advancement`, `dimension`, `objective`가 있는 `scoreAtLeast`, `team`, `data`, `gate` 등이 있습니다. 이벤트의 플레이어를 기준으로 확인하므로, 플레이어가 없는 이벤트는 `when`을 통과하지 못합니다                                                                                                                           |
| `runs`        | 아니요                           | 텍스트                                                 | 없음                                      | 플레이어를 대상으로 시작합니다: `mypack:name`은 함수를 실행하고, `card:<id>`는 카드를 보여 주고, `dialog:<id>`는 대화를 열고, `command:<line>`은 명령을 실행합니다. 팩 명령도 포함합니다. `runsFor`와 `runsAs`로 시작 대상을 바꿀 수 있습니다. 플레이어가 없으면 함수는 이벤트 위치에서 실행되며, 카드나 대화는 `runsFor`가 `everyone`, `dimension`, `claim`이 아니면 로드할 때 거부됩니다 |
| `runsFor`     | 아니요                           | `player`, `team`, `dimension`, `everyone` 또는 `claim` | `player`                                  | `runs`가 시작되는 대상입니다. 올바른 `runs`가 필요하며, 값이 잘못되었거나 `runs`가 없으면 항목을 건너뜁니다. 플레이어가 없는 이벤트에서 카드나 대화를 보이려면 `everyone`, `dimension`, `claim`이 필요하며, `team`은 안 됩니다. 팀이 없는 플레이어는 한 명짜리 팀으로 칩니다                                                                                                               |
| `runsAs`      | 아니요                           | `player` 또는 `entity`                                 | `player`                                  | `runs`가 어떤 주체로 시작되는지 정합니다. 올바른 `runs`가 필요하며, 값이 잘못되었거나 `runs`가 없으면 항목을 건너뜁니다                                                                                                                                                                                                                                                                    |
| `cancel`      | 아니요                           | 참/거짓                                                | `false`                                   | 가능한 이벤트에서 이벤트를 취소합니다. 취소할 수 있는 이벤트는 아래에 나열했으며, 취소할 수 없는 이벤트에서는 로그에 남기고 무시합니다                                                                                                                                                                                                                                                     |
| `deny`        | 아니요                           | 텍스트                                                 | 없음                                      | `when`이 실패하면 플레이어에게 보여 줍니다. 메시지 줄로 보여 주며, `card:<id>`이면 카드로 보여 줍니다. 항목마다 2초에 한 번까지만 보여 줍니다                                                                                                                                                                                                                                              |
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

| 키            | 값                                                                 | 맞는 것                                                                                                                                    |
| ------------- | ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`   | 차원 id 또는 그 목록                                               | 이벤트가 일어나는 차원                                                                                                                     |
| `block`       | 블록 id 또는 `#` 형식                                              | 놓이거나 부서진 블록                                                                                                                       |
| `detector`    | 감지기 이름 또는 그 목록                                           | 레드스톤 변화를 겪은 블록의 `detector` 이름                                                                                                |
| `entity`      | 엔티티 id                                                          | 이벤트가 관련된 엔티티                                                                                                                     |
| `item`        | 아이템 id 또는 `#` 형식                                            | 플레이어, 공격자, 또는 놓은 쪽의 주손에 든 아이템. 아래를 보세요                                                                           |
| `biomes`      | 바이옴 이름 또는 그 목록                                           | 이벤트 위치의 바이옴입니다. 카드 규칙의 `biomes`에 적는 이름과 같습니다                                                                    |
| `raid`        | 습격 id 또는 그 목록                                               | 이벤트가 관련된 습격입니다. `raid_start`, `raid_wave`, `raid_end`에서 씁니다. 네임스페이스가 없는 이름은 팩 파일의 네임스페이스를 따릅니다 |
| `caveRegions` | 동굴 구역 키 또는 그 목록                                          | 이벤트 위치의 동굴 구역입니다. 네임스페이스가 없는 키는 팩 파일의 네임스페이스를 따릅니다                                                  |
| `rank`        | 등급 키 또는 그 목록                                               | 이벤트가 관련된 엔티티가 가진 등급입니다. 아래를 보세요. 네임스페이스가 없는 키는 팩 파일의 네임스페이스를 따릅니다                        |
| `gate`        | 관문 이름 또는 그 목록                                             | 이벤트가 관련된 관문입니다. `gate_` 이벤트에서 씁니다                                                                                      |
| `portal`      | 포탈 이름 또는 그 목록                                             | 이벤트가 관련된 포탈입니다. `portal_lit`과 `portal_travel`에서 씁니다                                                                      |
| `portway`     | 포트웨이 이름 또는 그 목록                                         | 이벤트가 관련된 포트웨이입니다. `portway_` 이벤트에서 씁니다                                                                               |
| `container`   | 컨테이너 이름 또는 그 목록                                         | 이벤트가 관련된 팩 컨테이너입니다. `container_open`과 `container_close`에서 씁니다                                                         |
| `game`        | 게임 파일 이름, 또는 그 목록                                       | 이벤트가 관련된 보드 게임입니다. `board_move`와 `board_end`에서 쓰며, 게임 파일 이름과 같이 적습니다. 예: `chess`                          |
| `command`     | 명령 이름                                                          | 명령 이름, `command_run`에서 씁니다                                                                                                        |
| `advancement` | 발전 과제 id                                                       | 발전 과제 id, `advancement`에서 씁니다                                                                                                     |
| `button`      | `left` 또는 `right`                                                | 마우스 버튼, `block_click`에서 씁니다                                                                                                      |
| `keybind`     | 키 바인드 id, 예: `mypack:board`                                   | 눌린 키 바인드, `key_press`에서 씁니다. 키 바인드 파일을 보세요                                                                            |
| `stage`       | 스테이지 이름, 또는 목록                                           | 바뀐 스테이지입니다, `stage_change`에서 씁니다                                                                                             |
| `change`      | `added` 또는 `removed`                                             | 스테이지가 추가되었는지 제거되었는지입니다, `stage_change`에서 씁니다                                                                      |
| `food`        | `true`                                                             | 아이템이 모든 음식입니다. `item`이 쓰이는 곳이면 어디서든 동작합니다                                                                       |
| `kinds`       | `living`, `projectile`, `arrow` 또는 `nonliving`, 또는 이들의 목록 | `entity_spawn`에만 쓰는 엔티티의 종류입니다. 없으면 `living`만 맞고, 팩 몹은 living으로 칩니다                                             |
| `team`        | 팀 이름 또는 그 목록                                               | 이벤트가 다루는 플레이어나 엔티티의 팀입니다                                                                                               |
| `claim`       | 플레이어 또는 팀 이름, 또는 그 목록                                | 이벤트 위치에 있는 클레임의 소유자입니다                                                                                                   |
| `structure`   | 구조물 이름 또는 그 목록                                           | 이벤트 위치에 있는 구조물입니다                                                                                                            |
| `season`      | 계절 이름 또는 그 목록                                             | 현재 계절입니다                                                                                                                            |
| `network`     | 네트워크 이름 또는 그 목록                                         | `portway_refused`와 `portway_arrive`의 네트워크입니다                                                                                      |
| `table`       | 전리품 테이블 id 또는 그 목록                                      | `loot_roll`의 전리품 테이블입니다                                                                                                          |
| `targetType`  | `chest`, `block`, `entity`, `fishing` 또는 `other`, 또는 그 목록   | `loot_roll`의 전리품 테이블 종류입니다                                                                                                     |
| `zone`        | 구역 이름 또는 그 목록                                             | `zone_denied`의 구역입니다                                                                                                                 |
| `lock`        | 잠금 이름 또는 그 목록                                             | `item_lock_hit`의 아이템 잠금입니다                                                                                                        |
| `group`       | 턴 그룹 이름 또는 그 목록                                          | `turn_start`와 `turn_end`의 턴 그룹입니다                                                                                                  |
| `data`        | 데이터 키 또는 그 목록                                             | 바뀐 데이터이며 `data_change`에 해당합니다                                                                                                 |

블록이 없는 이벤트는 `block` 필터와 결코 맞지 않습니다. 따라서 `block` 키가 있는 `entity_hurt`, `entity_spawn`, `entity_despawn` 또는 `player_login` 항목은 결코 실행되지 않습니다.

`item` 필터는 다음 손들을 확인합니다:

- `entity_hurt`와 `loot_drop`: 공격자의 주손이며, 공격자는 몹일 수 있습니다
- `block_break`, `player_login`, `block_harvest`, `weight_tier`: 플레이어의 주손입니다
- `block_place`: 플레이어가 블록을 놓은 손입니다. 놓은 쪽이 플레이어가 아니면 놓은 쪽의 주손입니다
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`: 사용, 제작, 줍기, 버리기 또는 거래에서 받은, 이벤트가 관련된 스택입니다

모든 이벤트 종류는 아래 값 외에 `pos`, `entity`, `player`, `item`을 함께 받으므로, 스크립트는 자기가 어느 이벤트에 실행되는지 알 필요가 없습니다. `pos`는 이벤트의 위치입니다(`server_tick`과 `map_reset`은 월드 원점). `entity`는 이벤트가 관련된 엔티티이거나 `null`입니다. `player`는 그 엔티티가 플레이어이면 그 엔티티이고, 아니면 공격자나 살해자처럼 이벤트 뒤의 플레이어이거나 `null`입니다. `item`은 `item` 필터가 확인하는 스택이며, 없으면 비어 있습니다. 아래 값은 이벤트가 스스로 더하거나 이름 짓는 값입니다. `mod_event`는 그 이벤트에서 같은 네 값을 받습니다.

이벤트 종류:

| 이벤트               | 발생 시점                                                                                                                                                                                                                                                                | 스크립트가 받는 값                                                                                                                         | `"cancel"` 작동                       |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------- |
| `block_place`        | 블록이 놓일 때                                                                                                                                                                                                                                                           | `rdpl`, `pos`, `state`, `entity`(놓은 쪽)                                                                                                  | 예                                    |
| `block_break`        | 플레이어가 블록을 부술 때                                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `player`                                                                                                           | 예                                    |
| `entity_hurt`        | 플레이어를 포함한 살아 있는 엔티티가 피해를 받기 직전입니다. 그 피해에 무적이거나, 이미 죽었거나, 화염 저항이 있어 화염 피해에 면역인 엔티티는 제외됩니다                                                                                                                | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                               | 예                                    |
| `entity_spawn`       | 몹이 처음으로 월드에 들어올 때(플레이어 제외)                                                                                                                                                                                                                            | `rdpl`, `entity`                                                                                                                           | 예, 그리고 엔티티는 나타나지 않습니다 |
| `entity_despawn`     | 몹이 디스폰될 때, 또는 엔티티 변형의 시간제 제거가 그것을 끝낼 때                                                                                                                                                                                                        | `rdpl`, `entity`                                                                                                                           | 예                                    |
| `entity_tick`        | 플레이어가 아닌 로드된 엔티티마다 `every` 틱(20)에 한 번씩 발생합니다. 필터: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                              | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                               | 아니요                                |
| `projectile_hit`     | 화살, 화염구 또는 던진 아이템이 엔티티나 블록에 맞을 때입니다. `entity`는 발사체이므로 `entity` 필터는 `minecraft:arrow`처럼 발사체를 지정합니다. 필터: `entity`, `dimension`, `biomes`                                                                                  | `rdpl`, `entity`(발사체), `shooter`, `target`, `hit`(`"entity"` 또는 `"block"`), `pos`, `player`(플레이어가 쏜 경우)                       | 예, 그리고 충돌이 멈춥니다            |
| `player_login`       | 플레이어가 접속할 때                                                                                                                                                                                                                                                     | `rdpl`, `player`                                                                                                                           | 아니요                                |
| `player_tick`        | 플레이어마다 `every` 틱마다, 틱이 끝난 뒤                                                                                                                                                                                                                                | `rdpl`, `player`, `pos`                                                                                                                    | 아니요                                |
| `server_tick`        | 서버에서 `every` 틱마다 한 번, 틱이 끝난 뒤                                                                                                                                                                                                                              | `rdpl`(오버월드), `tick`(월드 시간)                                                                                                        | 아니요                                |
| `dimension_change`   | 플레이어가 다른 차원에 도착함                                                                                                                                                                                                                                            | `rdpl`, `player`, `from`, `to`(`minecraft:the_nether`처럼 차원 이름)                                                                       | 아니요                                |
| `loot_drop`          | 몹이 죽었고 그 드롭이 곧 나타나려 함(`"cancel"`이면 드롭을 지움)                                                                                                                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType`(피해 종류의 메시지 ID), `drops`                                                                 | 예                                    |
| `loot_roll`          | 전리품 표가 굴려져 그 드롭이 곧 나타나려 할 때입니다. 상자, 블록, 몹, 낚시 잡이, 선물, 물물 교환 또는 땅 파기에 해당합니다. `"cancel"`이면 드롭을 비웁니다                                                                                                               | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                          | 예, 드롭을 비웁니다                   |
| `entity_travel`      | 엔티티가 다른 차원으로 가려 함                                                                                                                                                                                                                                           | `rdpl`, `entity`, `from`, `to`(`minecraft:the_nether`처럼 차원 이름)                                                                       | 예, 엔티티는 제자리에 남음            |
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
| `block_interact`     | 플레이어가 블록을 우클릭할 때                                                                                                                                                                                                                                            | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                         | 예                                    |
| `item_use`           | 플레이어가 공중이나 블록을 향해 아이템으로 우클릭할 때입니다. 블록 클릭은 블록에 대해 한 번, 아이템에 대해 다시 한 번 발생할 수 있습니다                                                                                                                                 | `rdpl`, `pos`(공중 클릭이면 null), `player`, `item`, `hand`, 그리고 블록을 클릭했을 때는 `state`                                           | 예                                    |
| `block_click`        | 플레이어가 블록을 왼쪽 또는 오른쪽으로 클릭할 때(`"cancel"`이면 멈춥니다)                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                         | 예                                    |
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
| `sleep_start`        | 게임 자체 검사보다 먼저 플레이어가 침대를 사용하려 할 때 발생하므로, 게임이 이후 수면을 거부해도 발생합니다                                                                                                                                                              | `rdpl`, `player`                                                                                                                           | 아니요                                |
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

최종 값이 텍스트 `"cancel"`인 스크립트는 표에서 `"cancel"`이 작동한다고 적힌 이벤트를 취소합니다. `item_consume`과 `item_pickup`은 예외로, 각각 두 번 발생하며 `phase`로 구분합니다. `cancel` 또는 `denyCancels`가 있는 항목은 `start` 또는 `before`에서, 그 밖의 항목은 `finish` 또는 `after`에서 실행되므로, `"cancel"`만 반환하는 스크립트는 이 두 이벤트를 취소하지 못합니다. 구역 규칙이나 다른 모드가 이미 취소한 이벤트는 스크립트에 닿지 않습니다. `entity_despawn`은 처치, 청크 언로드, `/kill`로는 실행되지 않으며, Peaceful이 몹을 제거할 때도 실행되지 않습니다.

필터 키가 있는 모든 이벤트는 `dimension`, `biomes`, `caveRegions`, `structure`, `season`, `claim`을 읽으며, 플레이어나 엔티티가 관련될 때는 `team`과 `rank`도 읽습니다. 예외는 두 가지입니다:

- `level_tick`, `environment_change`, `season_change`는 `dimension`과 `season`만 읽습니다.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end`와 `pack:` 이벤트는 아무것도 읽지 않습니다.

새 종류는 필터 키 일부만 읽습니다:

- `player_tick`, `dimension_change`, `chat`, `inventory_change`는 `dimension`, `item`, `biomes`, `caveRegions`를 읽습니다.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join`, `craft_denied`는 `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`를 읽습니다.
- `gate_spent`는 `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `gate`를 읽습니다. `zone_denied`는 같은 키에 `zone`을, `item_lock_hit`은 `lock`을, `data_change`는 `data`를 더해 읽고, `portway_refused`와 `portway_arrive`는 `portway`와 `network`를 더해 읽습니다.
- `turn_start`와 `turn_end`는 `dimension`과 `group`을 읽고, `season_change`는 `dimension`과 `season`을 읽습니다.
- `loot_roll`은 `dimension`, `entity`, `table`, `targetType`을 읽습니다.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn`은 모든 키를 읽습니다.
- `block_click`은 `dimension`, `block`, `item`, `biomes`, `caveRegions`, `button`을 읽습니다.
- `block_random_tick`, `block_fall_start`, `block_fall_end`는 `dimension`, `block`, `biomes`, `caveRegions`를 읽고, `block_pick`은 `dimension`, `block`, `item`, `biomes`를 읽습니다.
- `bell_ring`은 `dimension`과 `block`을 읽습니다.
- `entity_tick`과 `explosion`은 `dimension`, `entity`, `biomes`, `caveRegions`를 읽고, `projectile_hit`는 `dimension`, `entity`, `biomes`를 읽습니다. 여기서 `entity`는 발사체를 가리킵니다.
- `structure_place`, `structure_respawn`, `firework_burst`는 `dimension`, `biomes`, `caveRegions`를 읽고, `environment_change`와 `level_tick`은 `dimension`을 읽습니다.
- `raid_start`, `raid_wave`, `raid_end`는 `dimension`과 `raid`를 읽습니다.
- `gate_open`, `gate_unlock`, `gate_refused`는 `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `gate`를 읽습니다. `portal_lit`과 `portal_travel`은 같은 키에 `portal`을, `portway_activate`와 `portway_travel`은 `portway`를, `container_open`은 `container`를 더해 읽습니다. `container_close`는 `container`만 읽습니다.
- `board_move`와 `board_end`는 `dimension`과 `game`을 읽고, `command_run`은 `dimension`과 `command`를, `advancement`는 `dimension`과 `advancement`를 읽습니다.
- `mod_event`는 `dimension`과 `rank`를 읽습니다.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end`와 팩이 직접 이름 짓는 스크립트 이벤트는 필터 키를 읽지 않습니다.
- `key_press`는 `dimension`과 `keybind`를 읽습니다.
- `stage_change`는 `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage`, `change`를 읽습니다.
- `air_click`은 `dimension`, `item`, `biomes`, `caveRegions`를 읽습니다.

`rank`는 등급 정의의 키 또는 키 목록을 받으며, 이벤트가 관련된 엔티티가 그 등급 중 하나를 가지고 있으면 맞습니다. 네임스페이스가 없는 키는 필터가 있는 팩 파일의 네임스페이스를 따릅니다. 등급이 없는 엔티티의 이벤트는 `rank` 필터와 결코 맞지 않습니다. `rdpl.rank(entity)`는 스크립트에 같은 키를 텍스트로 주며, 등급이 없는 엔티티에는 빈 문자열을 줍니다.

필터에 이벤트가 읽지 않는 키가 있으면 그 항목은 건너뛰며, 로그에는 `the <event> event does not read the filter key '<key>', skipping the entry`라고 남습니다.

필터 키와 타이밍에 대한 참고:

- `entity`는 엔티티 id, 종류 `#monster`, `#creature`, `#ambient`, `#water_creature`, 그리고 `#minecraft:skeletons`처럼 네임스페이스가 있는 엔티티 타입 태그를 받습니다.
- `loot_drop`에서 `entity`는 죽은 몹이고 `item`은 그를 죽인 자가 든 것입니다. `entity_travel`에서 `entity`는 이동하는 엔티티입니다.
- `loot_roll`은 전리품 테이블을 굴릴 때마다 한 번씩 발생하며, 비활성화된 아이템의 드롭과 전리품 제거가 걷어 내는 항목이 사라진 뒤에 발생합니다. 게임의 전리품 테이블 호출을 거쳐 굴려지는 모든 테이블에 발생하며, 몹이 죽을 때의 테이블도 포함하므로 몹이 죽으면 `loot_drop`과 `loot_roll`이 모두 발생합니다. `entity`는 테이블이 속한 몹이며, 상자의 경우 비어 있습니다. `player`는 몹을 죽였거나 상자를 연 플레이어이며, 어떤 플레이어도 굴림을 일으키지 않았다면 비어 있습니다. `pos`는 몹의 위치이고, 없으면 플레이어의 위치, 그것도 없으면 월드 원점입니다.
- `table`과 `targetType`은 하나의 값 또는 목록을 받습니다. `table`은 전체 ID(`shrine:chests/vault`)나 네임스페이스를 뺀 ID(`chests/vault`)와 맞습니다.
- `loot_roll` 스크립트는 자기 명령이 일으킨 굴림에는 다시 실행되지 않습니다.
- `player_tick`과 `server_tick`은 `every`가 다르게 정하지 않으면 20틱마다 실행됩니다.
- `projectile_hit`이 취소되면 발사체는 그대로 날아갑니다. 제거되지 않고, 피해를 주지 않으며, 박히지도 않습니다. 발사체가 지나치는 엔티티나 블록마다 이 항목이 한 번씩 실행되며, 같은 대상 안에서 이후의 틱은 취소되고 다시 실행되지 않습니다. 두꺼운 벽은 발사체가 가로지르는 블록마다 한 번씩 실행됩니다.
- `server_tick`은 서버 전체에 대해 간격마다 한 번씩, 오버월드의 시계에 따라 실행되며 플레이어는 없습니다.
- `detector_change`는 블록의 `powered` 상태가 바뀐 뒤, 월드 틱이 끝날 때 발생합니다. `state`는 뒤집힌 뒤의 감지기 상태이고 `powered`는 새 값입니다. 플레이어가 없고 취소할 수도 없으므로, `runs`의 카드나 대화에는 `runsFor`가 `everyone`, `dimension` 또는 `claim`이어야 합니다. 전력 옆에 놓인 감지기는 이미 가지고 있던 전력에 대해서는 발생하지 않습니다.

새 종류(`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`)의 스크립트가 실패하거나 제한 시간을 넘기면 다음 리로드 전까지 꺼지고, 로그에 `Script <name> is turned off until the next reload`라고 남습니다. 이전 종류의 스크립트는 계속 실행됩니다.

`loot_drop` 스크립트에서 `drops`는 몹이 떨어뜨리는 것의 목록입니다:

- `drops.size()`는 스택의 개수를 돌려줍니다.
- `drops.stack(index)`는 그 인덱스의 아이템 스택을 돌려줍니다.
- `drops.remove(index)`는 그 인덱스의 스택을 제거합니다.
- `drops.clear()`는 모든 스택을 제거합니다.
- `drops.add(item, count)`는 몹이 죽은 자리에 나타나는 스택을 추가합니다.

스크립트는 한 번의 죽음마다 최대 32개의 스택을 추가할 수 있습니다. 그보다 더 추가하면 `A loot_drop script can add at most 32 stacks` 메시지의 오류가 납니다. 알 수 없는 아이템이나 1보다 작은 개수는 `Unknown item` 메시지의 오류가 납니다. 둘 다 다른 스크립트 오류처럼 스크립트를 멈춥니다.

`loot_roll`에서 `drops`는 굴려진 표의 목록이며, 같은 메서드를 가집니다. 32개 스택 제한은 굴림마다 적용되며, 오류 메시지는 `A loot_roll script can add at most 32 stacks`입니다.

`targetType`은 굴려진 표의 경로 앞부분에서 가져오며, `chest`, `block`, `entity`, `fishing`, `gift`, `barter` 또는 `archaeology`입니다. 그 밖의 경로를 가진 표는 `other` 유형입니다.

`mod_event`는 스크립트가 다른 모드의 이벤트나 게임 자체의 이벤트를 클래스 이름으로 듣게 합니다. 전체 클래스 이름을 `class`에 씁니다. RDPL은 다음 경우 문제를 기록하고 항목을 무시합니다:

- `class`가 없음: `a mod_event needs a class`
- 그런 클래스가 없음: `the class <name> was not found`
- 들을 수 있는 이벤트 클래스가 아님: `the class <name> is not a Forge event`
- `bus`가 알 수 없는 버스임: `the bus <bus> is not known, use one of forge, ignoring it`.
- 클래스가 추상이고 `subclasses`가 `true`가 아님: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

스크립트가 들을 수 있는 이벤트는 모두 `forge` 버스에서 발행됩니다. 모드 버스에서 발행되는 클래스(`IModBusEvent`를 구현하며, 예를 들어 `ModConfigEvent$Loading`)는 게임 로드 중, 팩을 읽기 전에 실행되므로, 로그에 `<name> is posted on the mod bus, never on the forge bus, so this entry never runs` 경고가 남습니다. 유지되는 항목은 모두 `mod_event hears <name> on the forge bus` 줄을 로그에 남겨, 각 항목이 무엇을 듣는지 보여 줍니다.

`subclasses`가 `true`가 아니라면 정확히 그 클래스만 인정됩니다. `true`이면 `class`를 상속한 어떤 클래스의 이벤트도 스크립트를 실행하며, 그 경우 로그 줄은 `, and every event that extends it`로 끝납니다.

스크립트는 서버 스레드에서만 실행됩니다. 이벤트의 엔티티나 월드가 있는 월드에서 실행되며, 둘 다 없으면 오버월드에서 실행됩니다. 스크립트 자신이 같은 클래스의 다른 이벤트를 일으키면, 그 이벤트는 스크립트를 다시 실행하지 않습니다.

스크립트는 `rdpl`, `event`(이벤트 객체), `player`(이벤트와 관련된 플레이어, 없으면 `null`)를 받습니다. `every`와 다른 키는 다른 이벤트와 같이 동작합니다. `"cancel"` 결과는 취소할 수 있는 이벤트일 때 그 이벤트를 취소합니다.

#### Forge 버스 밖의 훅

일부 모드는 자체 이벤트 버스를 가지며 Forge에 발행하지 않습니다. `class` 대신 `hook`을 쓴 `mod_event` 항목은 그 버스에 리스너를 하나 등록합니다. 모드가 이를 위해 제공하는 메서드를 통해 등록하고, 모드가 리스너를 부를 때마다 스크립트를 실행합니다.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| 키       | 필수   | 값     | 하는 일                                                                                                                                                        |
| -------- | ------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | 예     | 텍스트 | 메서드가 들어 있는 클래스, 또는 `field`가 들어 있는 클래스의 전체 이름입니다                                                                                   |
| `field`  | 아니요 | 텍스트 | `class`의 정적 필드이며, 그 값이 메서드를 호출할 객체가 됩니다. 메서드가 정적이면 빼세요                                                                       |
| `method` | 예     | 텍스트 | 리스너를 받는 메서드입니다. 매개변수가 정확히 하나여야 하며, 그 매개변수는 인터페이스여야 합니다. 여러 오버로드 중 하나는 `register(Type)`처럼 이름을 붙이세요 |

항목은 `hook` 또는 `class` 중 하나만 가지며, 둘 다 쓸 수 없습니다. `hook`은 `mod_event`에서만 읽습니다. `every`, `dimension`과 `rank`가 있는 `filter`, 그 밖의 키는 일반 `mod_event`와 같이 동작합니다. 스크립트는 모드가 리스너에 넘긴 인수 목록 `args`와 `rdpl`을 받습니다. 인수 중 하나가 플레이어이면 `player`도 받습니다. `"cancel"` 결과는 리스너 메서드가 불리언을 돌려줄 때에만 모드에 전달됩니다.

모드가 서버 스레드에서 리스너를 부르면 스크립트는 즉시 실행됩니다. 클라이언트 메인 스레드에서 온 호출은 버려집니다. 서버가 실행 중일 때 다른 스레드에서 온 호출은 256개까지 대기열에 들어가고, 다음 서버 틱에 실행됩니다. 모드는 그 자리에서 기본값(0 또는 false)을 돌려받습니다. 대기열이 가득 차면 새 호출은 버려집니다. 서버가 실행 중이 아니면 호출은 버려집니다.

서버가 시작되기 전에는 아직 로드되지 않은 클래스나 아직 값이 없는 필드가 오류가 아닙니다. 그 항목은 기다렸다가 서버가 시작된 뒤 한 번 더 시도합니다. 서버가 시작된 뒤의 다시 불러오기에서는 같은 경우가 즉시 거부됩니다. 다시 불러올 때 이미 리스너가 있는 훅에는 두 번째 리스너를 등록하지 않습니다.

| 경우                         | 로그                                                                                                          |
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

이 줄들에서 `<id>`는 팩 네임스페이스와 항목 파일이며, `<key>`는 클래스, 있다면 필드, 그리고 `class.field#method` 형태로 쓴 메서드입니다. 예를 들어 `mymod.api.MyBus.INSTANCE#register`입니다.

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

`data/<namespace>/keybinds/*.json` (RDPL 클라이언트)

파일 이름은 자유롭게 정하며, 폴더만 읽고, 여러 파일이 쌓입니다. 각 파일은 키 하나를 선언합니다. 클라이언트는 그 키를 `category` 아래 조작 설정 화면에 추가합니다.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

플레이어가 키를 누르면 클라이언트는 키 바인드의 id만 서버에 보냅니다. 서버는 `runs`가 있으면 그 플레이어를 대상으로 시작하고, 그 키 바인드의 `key_press` 스크립트 항목이 있으면 그것도 실행합니다. 둘 다 `cooldown`을 기다리며, 틱 단위로 세고 클라이언트와 서버에서 모두 확인합니다. 클라이언트는 선언된 키 중 무엇이 눌렸는지만 알려 줄 수 있으므로, 키 바인드에는 클라이언트 스크립트도 허용 값 목록도 필요 없습니다.

키 바인드의 id는 네임스페이스와 `.json`을 뺀 파일 이름이며, 예를 들어 `mypack:board`입니다. `key_press` 항목은 `keybind` 필터 키로 이 id를 지정합니다.

`command`를 쓰면 바닐라 클라이언트도 팩 명령어로 같은 동작을 할 수 있습니다. 그 명령을 실행하면 키를 누른 것과 똑같이 작동하며, 같은 쿨다운, 같은 함수, 같은 `key_press` 항목이 적용됩니다. 이 명령은 `/reload` 또는 재시작 뒤에 나타나며, `/rdplserver reload`만으로는 나타나지 않습니다.

키 바인드는 RDPL 클라이언트 기능이므로, 텍스처처럼 바닐라 클라이언트에는 그 키가 추가되지 않습니다. 게임이 실행 중일 때 키 바인드 파일을 추가하거나 제거하면 재시작이 필요합니다.

| 키         | 필수   | 값             | 기본값 | 역할                                                                                                                                                                                                              |
| ---------- | ------ | -------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | 예     | 바닐라 키 이름 | 없음   | 바닐라 키 이름, 예: `key.keyboard.g` 또는 `key.mouse.left`. 마우스 버튼도 됩니다. 알 수 없는 이름은 로그에 남고 키가 등록되지 않습니다                                                                            |
| `name`     | 예     | 텍스트         | 없음   | 조작 설정 화면의 이름표입니다. `key.mypack.board` 같은 언어 키는 그곳에서 번역되며, 평범한 텍스트는 적힌 그대로 보입니다. 콜론이 있는 이름이나 다른 키 바인드가 이미 쓰는 이름은 로그에 남고 그 파일은 무시됩니다 |
| `category` | 아니요 | 텍스트         | `RDPL` | 조작 설정 화면에서 키가 놓이는 그룹                                                                                                                                                                               |
| `runs`     | 아니요 | 텍스트         | 없음   | 누르면 그 플레이어를 대상으로 시작됩니다. 스크립트 이벤트의 `runs`가 받는 형식을 따릅니다. 함수, `card:<id>`, `dialog:<id>` 또는 `command:<line>`                                                                 |
| `cooldown` | 아니요 | 정수, 틱       | `0`    | 같은 키를 두 번 누르는 사이의 최소 시간입니다. `0`보다 작은 값은 `0`으로 칩니다                                                                                                                                   |
| `command`  | 아니요 | 소문자 이름    | 없음   | 소문자, 숫자, 밑줄로 이루어진 이 이름의 팩 명령어입니다. 함수인 `runs`가 필요합니다. 그렇지 않으면 명령은 로그에 남고 버려지며, 키 바인드는 그대로 작동합니다                                                     |
| `when`     | 아니요 | 객체           | 없음   | 다른 파일이 받는 조건들로, 대화의 `when`과 같습니다. 키를 누른 것을 보내기 전에 클라이언트에서 검사합니다. 참 결과를 내는 `script` 또는 `scriptFile`도 받습니다                                                   |
| `requires` | 아니요 | 문자열 목록    | 없음   | 있어야 하는 모드 id, 팩 네임스페이스 또는 `config:` 옵션입니다. 다른 정의와 같습니다                                                                                                                              |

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

`data/<namespace>/hud/*.json` (RDPL 클라이언트)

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

| 키         | 필수   | 값                                  | 기본값 | 역할                                                                                                                                                     |
| ---------- | ------ | ----------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | 아니요 | 동기화 값 이름                      | 없음   | 아래 키가 검사하는 동기화 값입니다. `synced`가 없으면 아래 키는 아무것도 검사하지 않습니다                                                               |
| `is`       | 아니요 | 텍스트, 숫자 또는 true/false        | 없음   | `synced`와 함께: 값이 이것과 같아야 합니다                                                                                                               |
| `isNot`    | 아니요 | 텍스트, 숫자 또는 true/false        | 없음   | `synced`와 함께: 값이 이것과 같으면 안 됩니다                                                                                                            |
| `atLeast`  | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것과 같거나 그 이상이어야 합니다                                                                                       |
| `atMost`   | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것과 같거나 그 이하여야 합니다                                                                                         |
| `above`    | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것보다 커야 하며 같으면 안 됩니다                                                                                      |
| `below`    | 아니요 | 숫자                                | 없음   | `synced`와 함께: 값이 숫자이고, 이것보다 작아야 하며 같으면 안 됩니다                                                                                    |
| `set`      | 아니요 | 불리언                              | `true` | `synced`와 함께: `true`는 값이 설정되어 있어야 함을 뜻하며, 기본값으로 설정된 것도 칩니다. `false`는 값이 설정되지 않은 동안에만 줄을 보입니다           |
| `data`     | 아니요 | 검사 하나 또는 그 목록              | 없음   | 동기화 데이터 절의 검사와 같으며, 모든 검사가 성립해야 합니다                                                                                            |
| `stage`    | 아니요 | 스테이지 이름 또는 목록             | 없음   | 클라이언트가 나열된 스테이지를 모두 가진 동안에만 보입니다                                                                                               |
| `notStage` | 아니요 | 스테이지 이름 또는 목록             | 없음   | 클라이언트가 나열된 스테이지 중 하나라도 가지면 숨습니다                                                                                                 |
| `holds`    | 아니요 | 아이템 id, `#` 태그 또는 `*`        | 없음   | 주 손 또는 보조 손이 맞는 아이템을 든 동안에만 보입니다                                                                                                  |
| `screen`   | 아니요 | `none`, `any` 또는 화면 클래스 이름 | `any`  | `none`은 열린 화면이 없을 때만, `any`는 화면이 열려 있을 때만 보입니다. `InventoryScreen` 같은 클래스 이름은 그 화면과 맞으며 대소문자를 가리지 않습니다 |
| `when`     | 아니요 | 객체                                | 없음   | [클라이언트 이벤트](#클라이언트-이벤트)와 같은 조건입니다. 서버 전용 키는 오류를 한 번 로그에 남기고 무시되며, 나머지 키는 그대로 적용됩니다             |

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

`data/<namespace>/scripts/client/*.json` (RDPL 클라이언트)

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
```

| 종류              | 발생 시점                                                                                                                    |
| ----------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | 게임이 시작된 뒤 첫 클라이언트 틱에 한 번 발생합니다. 플레이어가 없으므로 `when`이 있는 항목은 결코 실행되지 않습니다        |
| `client_login`    | 클라이언트가 월드에 들어올 때마다 발생합니다                                                                                 |
| `client_logout`   | 클라이언트가 월드를 떠날 때 발생합니다. 플레이어가 없으므로 `when`이 있는 항목은 결코 실행되지 않습니다                      |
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
| `sound`      | 아니요                  | 소리 이벤트 id                                   | 없음      | UI 카테고리로, 위치 없이 이 소리를 재생합니다. 등록되지 않은 id는 한 번 로그에 남고 아무것도 재생하지 않습니다                         |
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
| `bus`        | 아니요                  | `forge`                                          | `forge`   | 클래스가 발행되는 이벤트 버스입니다. `forge`만 받으며, 다른 버스는 로그에 남고 항목은 무시됩니다. `client_event`에서만 씁니다          |
| `subclasses` | 아니요                  | 불리언                                           | `false`   | `true`이면 `class`를 상속한 모든 이벤트 클래스에 대해서도 항목을 실행합니다. `client_event`에서만 씁니다                               |

클라이언트는 `biomes`, `dimension`, 시계 키, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, 스테이지 태그, `team`, `notTeam`, `anyTeam`, `dietAtLeast`를 검사할 수 있습니다. `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`와, `objective`를 `scoreAtLeast`, `luckAtLeast`, `luckAtMost`와 함께 쓰는 조건은 검사할 수 없으며, 이들을 쓰는 항목은 오류와 함께 건너뜁니다. 이런 항목은 `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`라고 로그에 남습니다. 나머지 `when` 키는 서버에서와 같이 쓰세요. `script`가 있는 `when`도 거부되며, `a client event cannot use a when script, ignoring the entry`라고 로그에 남습니다.

#### 클라이언트 스크립트

`script` 또는 `scriptFile`을 가진 클라이언트 항목은 항목의 `filter`와 `when`을 통과한 뒤, 이벤트가 발생할 때마다 클라이언트 스레드에서 스크립트를 실행합니다. 스크립트는 클라이언트 [rdpl 객체](#클라이언트-rdpl-객체), `player`(해당되는 곳에서만 값이 있으며, 그 밖에는 `null`)와 종류별 값을 받습니다:

| 종류                                                           | 스크립트가 추가로 받는 값                                                                                                                                | `"cancel"` 결과                                                       |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | 그 밖에 없습니다. `client_start`와 `client_logout`에는 플레이어가 없으므로 `player`는 `null`입니다                                                       | 항목 자체의 `show`, `hide`, `sound`를 건너뜁니다                      |
| `tooltip`                                                      | `item`(아이템 스택), `lines`(툴팁 줄의 목록이며, 스크립트가 제자리에서 고칩니다), `advanced`(F3+H가 켜져 있으면 true). `filter.item`이 아이템을 고릅니다 | 없음                                                                  |
| `screen_open`                                                  | `screen`(새 화면의 단순 클래스 이름, 예: `InventoryScreen`)과 `title`(화면의 `getTitle()` 텍스트이며, 비어 있을 수 있습니다)                             | 화면이 열리지 않으며, 뒤의 항목도 실행되지 않습니다                   |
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

`data/<namespace>/scripts/registries/*.json`

파일 이름은 자유롭게 정할 수 있습니다. RDPL은 폴더 안의 JSON 파일을 모두 읽으며, 여러 파일의 항목이 모두 적용됩니다. 레지스트리 스크립트는 게임이 로드되는 동안 게임 내장 레지스트리 중 하나에 객체를 추가하며, 팩만으로는 할 수 없는 일입니다. 블록과 아이템처럼 `content` 범주에서 `load`가 켜져 있고 `vanillaClients`가 꺼져 있어야 합니다.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| 키           | 필수       | 값              | 기본값 | 설명                                                                                                                              |
| ------------ | ---------- | --------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | 예         | 레지스트리 이름 | 없음   | 추가할 레지스트리이며, 예로 `minecraft:item`이나 `minecraft:block`이 있습니다. 게임 자체의 내장 레지스트리에만 추가할 수 있습니다 |
| `script`     | 둘 중 하나 | 텍스트          | 없음   | 실행할 인라인 JavaScript입니다                                                                                                    |
| `scriptFile` | 둘 중 하나 | 경로            | 없음   | 같은 네임스페이스의 `scripts/` 아래 경로이며 `.js`로 끝납니다                                                                     |

스크립트는 그 레지스트리가 등록을 위해 열릴 때 한 번 실행되며, 모든 모드가 자기 것을 등록한 뒤입니다. 스크립트는 두 가지를 받습니다:

- `registry`에는 메서드가 하나 있습니다, `register(name, object)`. `object`를 `name`으로 추가합니다.
- `java(className)`은 전체 이름으로 Java 클래스를 돌려주므로 스크립트가 객체를 만들 수 있습니다. 모든 스크립트 종류가 이를 받으며, 레지스트리 스크립트에만 있는 것이 아닙니다. 존재하지 않는 클래스는 `The class <name> was not found`로 실패합니다.

아직 월드가 없으므로 스크립트는 `rdpl`을 받지 않습니다.

다음 경우 `register`는 로그에 메시지를 남기고 객체를 건너뛰며, 스크립트는 계속 실행됩니다:

- 객체가 레지스트리가 담는 종류가 아닐 때: `is not a <type>, not registering it`
- 이름이 올바른 id가 아닐 때: `could not be registered: not a valid name`
- 이름이 팩 자체의 네임스페이스에 없을 때: `is not in the pack namespace <namespace>, not registering it`
- 이름이 이미 쓰일 때: `is already registered in <registry>, skipping it`
- 레지스트리 자체가 객체를 거부할 때: `could not be registered`

성공하면 `Script <name> registered <id> in <registry>`가 로그에 남습니다.

다음 경우 RDPL은 항목을 로그에 남기고 무시합니다:

- `registry`가 없음: `needs a registry`
- 항목에 스크립트가 없음: `needs script or scriptFile`
- 스크립트가 그 레지스트리에 추가할 수 없음: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- 어느 모드도 그 레지스트리를 제공하지 않음: `no mod provides the registry '<name>', ignoring it`

실패하거나 시간 제한을 넘긴 스크립트는 다음 다시 불러오기 전까지 꺼집니다.

이런 방식으로 등록된 객체는 스크립트가 준 것만 가집니다. 블록이나 아이템은 여전히 자체 모델, 텍스처, 언어 항목이 필요합니다.

### 정의 어디에서나 쓰는 스크립트

많은 정의가 함수 키 옆에 스크립트 키를 함께 받으며, 그 키는 언제나 같은 네 개입니다:

- `script`: 텍스트로 직접 쓴 스크립트입니다.
- `scriptFile`: `scripts/` 아래 `.js` 파일의 경로입니다. 예: `"scriptFile": "scripts/greet.js"`. `script`나 `scriptFile` 중 하나만 씁니다.
- `args`: 스크립트가 `args`로 읽는 값의 객체입니다. 스크립트 하나가 여러 항목을 맡을 수 있으며, 항목마다 자신의 값을 가집니다.
- `include`: 먼저 같은 범위에서 실행되는 `.js` 경로 목록입니다. 그래서 그 안의 함수를 스크립트가 쓸 수 있습니다. 없는 경로는 `Script <id> not found`를 한 번 기록합니다.

키는 두 가지 형식으로 나옵니다. 객체 형식에서는 함수 ID를 받는 키가 `runs`와 스크립트 키를 담은 객체도 받습니다:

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

평평한 형식에서는 객체가 이미 함수 키인 `runs`(게이트 만료는 `function`)를 가지고 있고, 네 개의 스크립트 키가 같은 객체 안에 그 옆에 놓입니다:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| 위치                 | 키                                       | 형식   |
| -------------------- | ---------------------------------------- | ------ |
| 대화                 | `opens`, `closes`                        | 객체   |
| 작업 지시            | `wins`                                   | 객체   |
| 월드 템플릿 설정     | `pregenRuns`, `resetRuns`                | 객체   |
| 습격                 | `starts`, `onWave`, `wins`, `loses`      | 객체   |
| 팀                   | `leadRuns`                               | 객체   |
| 보드 게임 결과       | `wins`, `loses`, `draws`                 | 객체   |
| 덱, 카드마다 한 항목 | `runs`                                   | 객체   |
| 노출                 | `onClear`, 그리고 레벨의 `onEnter`       | 객체   |
| 유체 반응            | `function`                               | 객체   |
| 구역 규칙            | `enter`, `leave`                         | 객체   |
| 불꽃놀이             | `detonate`                               | 객체   |
| 몹 등급 파일         | `runs`                                   | 평평함 |
| 피해 규칙 파일       | `runs`                                   | 평평함 |
| 스폰 교체 파일       | `runs`                                   | 평평함 |
| 예약 실행 파일       | `runs`                                   | 평평함 |
| 음식 다양성 단계     | `runs`                                   | 평평함 |
| 엔티티 페이즈 진입   | `runs`와 `leaveRuns`, 둘에 스크립트 하나 | 평평함 |
| 카드                 | `runs`                                   | 평평함 |
| 대화 응답            | `runs`                                   | 평평함 |
| 블록 드롭 규칙       | `runs`                                   | 평평함 |
| 몹 드롭 항목         | `runs`                                   | 평평함 |
| 게이트 만료          | `function`, `onExpire` 안                | 평평함 |
| 팩 명령              | `runs`                                   | 평평함 |

함수와 스크립트가 둘 다 주어지면 함수가 먼저 실행되고 그다음 스크립트가 실행됩니다. 카드, 대화 응답, 게이트 만료만은 예외입니다. 그곳에서는 스크립트가 먼저 실행되며, `"cancel"`을 반환하면 함수는 실행되지 않습니다.

카드, 게이트, 구역, 제작 규칙, 대화 시작이나 응답, 블록 드롭, 몹 드롭, 플레이어 전리품의 `when`도 JSON 키 옆에 `script` 멤버를 받습니다. 스크립트는 true나 false를 반환하며, true를 반환할 때만 조건이 성립합니다. 몹 드롭에서 `when`은 몹을 판단하며, 스크립트는 그 몹을 `entity`로 봅니다.

스크립트가 `"cancel"`을 반환하면 그 트리거가 취소할 수 있는 이벤트를 취소합니다. 피해 규칙은 피해를 없애고, 게이트 만료는 플레이어가 그 체류의 나머지 동안 머물게 하며, 카드는 취소되고, 대화 응답은 거부되어 노드를 다시 그리며, 블록이나 몹 드롭 스크립트는 드롭을 지우고, 제작 규칙은 제작을 거부합니다.

실패한 스크립트는 변화가 없는 것으로 치므로, 깨진 스크립트가 그 둘레의 정의를 깨뜨리지 않습니다. 실패할 때마다 스크립트의 스택 트레이스와 함께 오류가 기록되며, 모드 설정의 `errorLogLimit`까지만 기록됩니다. 그 뒤로는 다음 다시 불러오기 전까지 스크립트 오류를 기록하지 않습니다. 다시 불러오면 `memory`, 예약 함수, 컴파일된 스크립트가 함께 비워집니다.

### 스크립트 파일이 놓이는 곳

스크립트와 관련된 모든 것은 팩의 `scripts/` 폴더 아래에 있습니다. 이벤트 항목은 `scripts/events/`에 둡니다. `.js` 파일은 `scripts/` 아래 어디에나 둘 수 있으며, `scriptFile` 값은 네임스페이스 폴더 안의 경로입니다. 그래서 `"scriptFile": "scripts/trophy_altar.js"`는 `<namespace>/scripts/trophy_altar.js`를 읽습니다.

다음도 같은 방식으로 `script` 또는 `scriptFile`을 써서 스크립트를 지정합니다:

- 아이템([아이템](03-blocks-and-items-1.md#아이템) 참고)
- 레시피 교체 파일([레시피 교체](04-crafting-loot-and-trade.md#레시피-교체) 참고)
- 팩 명령([팩 명령어](11-reference.md#팩-명령어) 참고)

아이템 스크립트는 플레이어가 그 아이템으로 우클릭할 때 서버에서 실행됩니다. `rdpl`, `item`(그 손에 든 스택), `hand`(문자열 `MAIN_HAND` 또는 `OFF_HAND`)를 받습니다. 결과가 `"cancel"`이면 아이템의 `cooldown`만 건너뜁니다. 우클릭 자체는 취소되지 않습니다.

명령 스크립트는 `rdpl`, `sender`([팩 명령어](11-reference.md#팩-명령어) 참고, 메서드는 거기 있습니다)와 인수마다 하나의 변수를 받습니다.

클라이언트 스크립트 항목은 `scripts/client/`에 둡니다. 그 `.js` 파일은 다른 것과 같이 `scripts/` 아래에 있으며, `scriptFile`로 같은 방식으로 이름을 줍니다. 서버가 아니라 클라이언트가 읽으며, [클라이언트 이벤트](#클라이언트-이벤트)의 일부입니다. HUD 파일도 부품의 스크립트를 지정할 수 있으며, [HUD 스크립트](#hud-스크립트)를 보세요. F3+T는 이것들을 다시 불러옵니다. 팩을 다시 훑고, 컴파일된 스크립트, 실패 횟수, 클라이언트 `memory()`, 예약된 함수를 지운 뒤 파일을 다시 읽습니다.

### rdpl 객체

스크립트는 `rdpl`을 통해 게임에 닿습니다. 그 멤버는 다음과 같습니다:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| 멤버                                                 | 하는 일                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | 플레이어입니다. 이벤트에 플레이어가 없으면 `null`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `level`                                              | 월드입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `runCommand(command)`                                | 플레이어로서 명령을 실행합니다. 플레이어가 없으면 월드 스폰 지점에서 권한 레벨 2로 실행합니다. 성공하면 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `give(item, count)`                                  | 플레이어에게 그 아이템을 그 개수만큼 줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `actionbar(text)`                                    | 플레이어의 액션바에 텍스트를 보여 줍니다. 플레이어가 없으면 아무것도 하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `cooldown(item, time)`                               | 플레이어에게 그 아이템을 그 시간만큼 쿨다운에 둡니다. 시간은 틱 수이거나 `"500ms"`, `"1.5s"` 같은 텍스트입니다(`schedule` 참고). 플레이어가 없으면 아무것도 하지 않습니다. 알 수 없는 아이템이나, 숫자도 이런 텍스트도 아닌 시간은 플레이어 유무와 상관없이 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `card(id, "key=value", ...)`                         | 인수와 함께 카드를 플레이어에게 띄웁니다. 알 수 없는 카드 id이거나 플레이어가 없으면 false를, 그 밖에는 true를 돌려줍니다. `key=value`가 아닌 인수는 무시합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `schedule(time, function)`                           | 그 시간이 지난 뒤, 그리고 최소 1틱 뒤에 함수를 실행합니다. 시간은 틱 수이거나, 숫자에 `ms` 또는 `s`를 붙인 텍스트이며 소수도 쓸 수 있습니다(예: `"500ms"`, `"0.3s"`). 텍스트는 초당 20틱으로 셈하며 올림하므로, `"3s"`는 60틱, `"500ms"`는 10틱, `"0.3s"`는 6틱, `"1ms"`는 1틱입니다. `"junk"` 같은 그 밖의 텍스트는 스크립트 오류이며, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`가 기록되고 아무것도 예약되지 않습니다. 동시에 최대 1000개의 함수가 기다릴 수 있으며, 그 이상은 버립니다. 다시 불러오기나 서버 정지 시 대기열이 비워집니다. 플레이어가 있는 이벤트가 예약한 함수는, 실행 시점에 그 플레이어가 접속해 있지 않으면 버려집니다                                                      |
| `data()`, `data(player)`, `teamData(name)`           | `get`, `set`, `has`, `remove`를 가진 영구 저장소입니다. 텍스트, 숫자, true/false, 객체, 배열, 아이템 스택, NBT 컴파운드를 담을 수 있으며 월드 저장 파일에 보관됩니다. `get`은 객체나 배열을 새 사본으로 돌려주므로, 바꾼 뒤에는 다시 `set`해야 변경이 남습니다. 아이템 스택은 아이템 스택으로 돌아옵니다. 값이 함수나 그 밖의 Java 객체를 담거나, `rdpl_type` 키를 가진 객체이거나, 자기 자신을 포함하거나, 16단계를 넘게 중첩되었거나, 저장했을 때 64KB를 넘으면 `set`은 스크립트 오류를 내고 키 이름을 적은 뒤 이전 값을 유지합니다. 숫자는 바이트가 아니라 숫자로 저장됩니다. `data()`는 월드의 것, `data(player)`는 플레이어의 것, `teamData(name)`은 팀의 것입니다. 월드에 저장 공간이 없으면 `data()`와 `teamData`는 `null`을 돌려줍니다. 플레이어가 없으면 `data(player)`는 스크립트 오류를 냅니다 |
| `clearData(scope)`                                   | 저장된 데이터를 비웁니다. 범위는 `"world"`, 스크립트가 실행되는 플레이어의 `"player"`, 또는 `"team:<name>"`입니다. 그 밖의 범위는 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `stack(item, count)`, `stack(saved)`                 | id(예: `minecraft:diamond`)와 개수로, 또는 `data()`에 저장한 NBT 컴파운드 같은 저장된 아이템 스택으로 아이템 스택을 만듭니다. 알 수 없는 아이템, 1보다 작은 개수, 빈 저장 컴파운드는 스크립트 오류를 냅니다. 이 버전에는 `stack(item, count, meta)`가 없습니다. 아이템에는 메타데이터가 없으므로, `minecraft:white_wool`처럼 아이템 자체를 지정하세요. 이 스택은 아이템 스택의 모든 메서드를 가집니다                                                                                                                                                                                                                                                                                                                                                                                                     |
| `sync(name, value)`                                  | 플레이어의 동기화 값을 설정하며, 이벤트에 플레이어가 없으면 월드의 값을 설정합니다. 값은 텍스트, 숫자, true/false입니다. 설정되면 true를, 규칙이 거부하면 false를 돌려주며 로그에 남깁니다. 그 밖의 값은 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `syncTo(player, name, value)`                        | 다른 플레이어에 대해 같은 일을 합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncAll(name, value)`                               | 월드에 대해 같은 일을 합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unsync(name)`                                       | 플레이어의 값을 지우며, 이벤트에 플레이어가 없으면 월드의 값을 지웁니다. 값이 있었으면 true를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `synced(name)`                                       | 동기화된 값을 읽습니다. 플레이어 자신의 값, 그다음 월드 값, 그다음 기본값 순입니다. 이벤트에 플레이어가 없으면 월드 값을, 그다음 기본값을 확인합니다. 설정된 값이 없으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | 스테이지를 확인하거나, 더하거나, 뺍니다. 스테이지는 팩의 스테이지 제공자 설정에 따라 GameStages 스테이지이거나 플레이어의 태그입니다([팩 옵션](02-how-packs-work.md#팩-옵션) 참고). 플레이어가 없으면 `hasStage`는 false를 돌려주고 나머지 둘은 아무것도 하지 않습니다. 팩이 설정한 태그는 죽어도 유지됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `teamMembers()`                                      | 플레이어 팀에 있는 온라인 플레이어의 읽기 전용 목록입니다. 플레이어가 없으면 비어 있습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `score(objective)`, `setScore(objective, value)`     | 플레이어의 스코어보드 목표 점수를 읽거나 설정합니다. 플레이어가 없으면 `score`는 0을 돌려주고 `setScore`는 아무것도 하지 않습니다. `setScore`는 알 수 없는 목표에 대해 플레이어 유무와 상관없이 스크립트 오류를 냅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `addScore(objective, points)`                        | 팩의 `scores` 파일에 있는 점수 목표에 플레이어의 점수를 더합니다. 킬이나 카드가 점수를 주는 방식과 같으므로 `individuals`, `teamTotals`, `ends`와 규칙의 차원이 적용되며, 점수에 도달한 라운드는 끝납니다. 팩이 점수를 매기지 않는 목표이거나, 라운드가 끝난 뒤이거나, 플레이어가 없으면 아무 일도 하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hasAdvancement(id)`                                 | 플레이어가 그 발전 과제를 가지고 있으면 true입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `rank(entity)`                                       | 엔티티가 굴린 몹 등급의 키(예: `mypack:elite`)이며, 등급이 없으면 빈 문자열입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hearts()`                                           | 하트 규칙에 따른 플레이어의 하트 수입니다(예: `10`). 플레이어가 없으면 `0`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight(player)`                                     | 무게 막대가 세는 방식대로, 아이템 무게 규칙에 따른 플레이어의 소지 무게입니다. 무게가 정의되지 않았거나, 규칙이 세지 않는 플레이어(예: `creative`를 설정하지 않은 크리에이티브 모드 플레이어)이면 0입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.scan(player, match)`                          | 플레이어 인벤토리와 그 안의 셜커 상자에서 맞는 아이템 개수를 셉니다. `match`는 아이템 id, `#` 형식, 또는 스택마다 호출되는 함수입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.scanAt(x, y, z, match)`                       | 같은 것을, 그 위치의 용기 블록에 대해 합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.scanAt(who, match)`                           | 같은 개수를, 엔티티의 아이템 저장소에 대해 셉니다. `who`는 엔티티 또는 그 UUID 문자열입니다. 엔티티가 로드되지 않았거나 저장소가 없으면 0을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.capability(x, y, z, type)`                    | 그 위치 블록의 핸들러를 `"items"`, `"fluids"`, `"energy"`에 대해 돌려줍니다. 먼저 면이 없는 상태로 블록에 묻고, 그다음 여섯 면 각각에 묻습니다. `"items"`는 일반 인벤토리 블록이면 어느 것에도 작동합니다. 청크가 로드되지 않았거나, 블록에 그런 핸들러가 없거나, `type`이 그 밖의 값이면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.biome(x, y, z)`                               | 그 위치의 생물 군계 id입니다(예: `minecraft:plains`). 위치가 로드되지 않았으면 `null`을 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.nearest(kind, x, y, z)`                       | 그 종류의 가장 가까운 구조물을 `x`, `y`, `z`를 가진 객체로 돌려주거나 `null`을 돌려줍니다. `kind`는 RDPL이 배치한 구조물의 이름으로, `/rdpl goto`가 받는 이름과 같습니다. RDPL이 이미 기록한 위치만 읽으므로 월드를 검색하지 않습니다. 바닐라 구조물은 `/locate`로 찾습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.dimension()`                                  | 월드 차원 특성을 읽기 전용으로 보여 주는 객체로, `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments`(사용 중인 환경 이름), `season`(계절 이름 또는 `null`)을 담습니다. 정의가 없는 차원은 바닐라 값을 보고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environment(dimension)`                             | 차원 id의 사용 중인 환경 이름입니다(예: `["default", "storm"]`)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `season(dimension)`                                  | 차원 id의 현재 계절 이름입니다. 계절이 없으면 `null`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `claimAt(pos)`                                       | 그 위치에 있는 클레임 소유자의 이름이며, 없으면 빈 문자열입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.placeStructure(template, x, y, z)`            | 그 위치에 구조물 템플릿을 놓습니다. 그런 템플릿이 없으면 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.summon(id, x, y, z, nbt)`                     | 그 위치에 엔티티를 소환합니다. NBT는 선택 사항입니다. 잘못된 NBT는 스크립트 오류(`Bad entity NBT`)를 냅니다. 엔티티를 만들 수 없으면 false를 돌려줍니다. NBT가 비어 있으면 몹은 `/summon` 명령과 같은 소환 설정도 받습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `run(kind, id, args)`                                | 플레이어를 위해 카드, 대화, 게이트, 명령, 라운드 또는 구역을 시작합니다. `args`는 카드가 받는 `key`와 `value` 쌍의 객체입니다. 다른 종류는 이를 무시합니다. 팩에 그런 id가 없거나 필요한 플레이어가 없으면 false를 돌려주고 그 이유를 기록합니다. 그 밖의 종류는 `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`를 기록하고 아무것도 시작하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                    |
| `loot(table)`                                        | 그 id의 전리품 테이블(예: `minecraft:chests/simple_dungeon`)을 플레이어의 위치에서 굴리고(플레이어가 없으면 월드 스폰 지점), 아이템 스택을 목록으로 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `def(kind, id)`                                      | 그 종류의 정의, 예를 들어 `cards`나 `dialogs`의 불러온 JSON을 읽기 전용으로 돌려줍니다. 객체는 고정되어 있으므로 사본을 바꾸세요. 알 수 없는 종류, 없거나 잘못된 파일, 또는 실행 중인 스크립트가 없을 때는 `undefined`를 돌려주고 그 이유를 기록합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `emit(name, values)`                                 | `scripts/events`에서 그 이름을 쓰는 항목에 대해 스크립트 이벤트 `pack:<name>`을 발생시키며, `values`를 바인딩으로 넘깁니다. 그중 하나가 취소하면 true를, 아니면 false를 돌려줍니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

#### 클라이언트 rdpl 객체

클라이언트 스크립트는 더 작은 `rdpl`을 받습니다. 서버 멤버인 `data`, `runCommand`, `give`, `summon`, `sync`와 위 표의 나머지는 거기에 없으며, 호출하면 그 이름을 적은 스크립트 오류가 납니다.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

이벤트 스크립트, 아이템 스크립트, 예약된 함수는 `java` 외에 다음을 받습니다:

- `rdpl` 객체
- 이벤트가 넘겨주는 값(이벤트 종류 표 참고)
- 그 객체들의 메서드가 돌려주는 것

모든 스크립트 종류가 `java(className)`을 받습니다. 전체 이름의 클래스를 돌려주므로(예: `net.minecraft.world.item.Item`), 스크립트가 그 클래스의 정적 메서드를 부르거나 `new`로 객체를 만들 수 있습니다. 게임의 클래스패스에서 찾을 수 있는 클래스라면 허용 목록 없이 모두 불러올 수 있으며, `java.lang.Runtime`이나 리플렉션 객체를 포함해 거부되는 클래스는 없습니다. 아직 로드되지 않은 클래스면 이 호출이 그 클래스를 로드하고 초기화합니다. 클래스가 아닌 이름이면 `The class <name> was not found`로 실패합니다. 현재 쪽에 없는 클래스가 필요한 클래스, 예를 들어 전용 서버에서 클라이언트 전용 타입을 이름으로 쓰는 클래스는 `The class <name> cannot be used on this side`로 실패합니다. 이때 필요한 클래스 이름이 로그에 남으며 서버는 계속 실행됩니다. `Packages`는 어떤 스크립트에도 없습니다.

`rdpl.implement(interfaceName, methods)`는 전체 이름이 주어진 인터페이스를 구현하는 Java 객체를 돌려주므로, 스크립트가 리스너를 기대하는 Java 클래스에 넘길 수 있습니다. `methods`는 함수 속성이 인터페이스의 메서드가 되는 객체입니다. 예: `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. 이 객체의 메서드를 부르면 대응하는 함수가 서버 스레드에서, 다른 스크립트 실행과 같은 시간 제한과 틱 예산 안에서 실행됩니다. 인수는 스크립트 값으로 함수에 전달되며, 결과는 메서드의 반환 타입으로 바뀝니다. 객체에 없는 메서드는 인터페이스에 기본 메서드가 있으면 그것을 실행하고, 없으면 반환 타입의 기본값(0, false 또는 null)을 돌려주며 로그에 한 줄을 남깁니다. `equals`, `hashCode`, `toString`은 객체 자신에게 적용됩니다. 서버 스레드가 아닌 곳에서 온 호출은 스크립트를 실행하지 않고 기본값을 돌려주며 로그에 한 줄을 남깁니다. 함수가 실패하면 다른 스크립트 실패와 같이 기록되며, 호출은 기본값을 돌려줍니다.

### 제한

- 실행은 50ms가 지나면 멈추며, 로그 오류에 스크립트 이름이 적힙니다. 엔진은 10000개의 명령마다 시계를 확인하므로, 실행이 제한을 조금 넘길 수 있습니다.
- `try`/`catch`로는 그 제한을 넘어 실행을 살릴 수 없습니다.
- 오류는 스크립트의 팩 경로와 함께 로그에 기록됩니다. 게임을 멈추지 않습니다.
- `every`와 필터는 스크립트가 실행되기 전에 확인되므로, 맞지 않는 항목은 비용이 거의 들지 않습니다.
- 스크립트는 한 번 컴파일되어 `/rdplserver reload`까지 캐시됩니다.
- 클라이언트 스크립트는 실행마다 5 ms가 지나면 멈춥니다. 이를 정하는 설정은 없으며, 같은 10000개 명령 시계 확인이 적용되므로 조금 넘길 수 있습니다.
- 세 번 연속으로 실패하거나 너무 오래 실행된 스크립트는 다음 리로드 전까지 꺼집니다. 정상 실행이 한 번 나오면 횟수는 다시 셉니다. 실패는 스크립트에 대해 세어지므로, 마우스를 올릴 때마다 실패하는 `tooltip` 스크립트는 세 번 올린 뒤에 꺼집니다. 서버에서는 `disableOnError`가 어떤 종류를 이렇게 만들지 정합니다.
- 꺼졌거나 실패한 클라이언트 스크립트는 클라이언트 실행 폴더의 `logs/rdpl.log`에만 기록됩니다. 채팅으로 알리지 않습니다.
- `rdpl.send`로 보낸 메시지는 이름이 96자 이하이고 JSON으로 2048바이트 이하여야 하며, 서버는 플레이어 한 명당 `every` 틱에 하나를 받습니다. [클라이언트의 메시지](#클라이언트의-메시지)를 보세요.

이 한도는 설정의 `scripts` 분류에서 정합니다:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| 설정                    | 유형                         | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                     |
| ----------------------- | ---------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | 이벤트 종류 목록 또는 `none` | 비어 있음 | 스크립트가 실패하거나 너무 오래 걸릴 때 다음 리로드까지 그 스크립트를 끄는 이벤트 종류입니다. 비어 있으면 기본값이 유지됩니다. 기본값은 `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn`, `player_login`을 뺀 모든 종류입니다. `none`이면 어떤 스크립트도 끄지 않습니다. 목록을 주면 기본 집합을 대신합니다 |
| `errorLogLimit`         | 정수, 제한 없음은 `0`        | `0`       | 한 스크립트에 대해 로그가 이름을 붙여 적는 오류의 수입니다. 한도에 닿으면 스크립트가 그만큼 기록했다는 한 줄이 나오고, 그 뒤의 오류는 다음 리로드까지 기록되지 않습니다                                                                                                                                                                  |
| `timeLimitMs`           | 밀리초, 1 이상               | `50`      | 스크립트 한 번의 실행이 멈추기 전까지 걸릴 수 있는 시간입니다                                                                                                                                                                                                                                                                            |
| `tickBudgetMs`          | 밀리초, 제한 없음은 `0`      | `0`       | 모든 스크립트가 서버 한 틱에 함께 쓸 수 있는 최대 시간입니다. 그 시간이 다 된 뒤 시작될 스크립트 실행은 다음 틱까지 기다리며, 실행할 시각이 된 예약 함수는 그동안 대기열에서 기다립니다                                                                                                                                                  |
| `maxScheduledPerScript` | 정수, 제한 없음은 `0`        | `0`       | 한 스크립트가 한 번에 기다리게 둘 수 있는 예약 함수의 수입니다. 그 이상은 버려집니다                                                                                                                                                                                                                                                     |
| `respectClaims`         | `true` 또는 `false`          | `false`   | `true`: `placeStructure`, `summon`, `capability`의 위치 형태, `scanAt`은 스크립트의 플레이어가 짓지 못하는 클레임 안의 자리를 거부합니다. 플레이어가 없으면 어떤 클레임이든 거부합니다. `false`는 클레임을 무시합니다                                                                                                                    |
| `stopOnCancel`          | `true` 또는 `false`          | `true`    | `true`이면 `mod_event`나 훅 항목은 처음 취소될 때 이벤트를 멈춥니다. `false`이면 나머지 항목도 계속 실행합니다. 다른 모든 이벤트는 항상 처음 취소될 때 멈춥니다                                                                                                                                                                          |

## 제어 계층

*제어*

생성을 멈추거나 바꾸는 모든 것은 그룹으로 묶여 있으며, 각 그룹은 설정의 `control` 범주에 키 하나를 가지고 세 가지 값 중 하나를 취합니다.

| 값        | 의미                                                             |
| --------- | ---------------------------------------------------------------- |
| `default` | 팩이 결정합니다. 팩이 비워 둔 곳은 이 모드의 기본값으로 채웁니다 |
| `global`  | 팩의 설정은 무시되고 이 모드의 기본값을 씁니다                   |
| `off`     | 그룹이 완전히 비활성화되며 어떤 팩도 활성화할 수 없습니다        |

그룹은 `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands`, `server`입니다.

설정은 **생물 군계 섹션 → 월드 템플릿 → 기본값** 순서로 결정됩니다. 설정에서는 누가 우선할지만 정하고, 값 자체는 월드 템플릿의 `settings` 블록에 넣습니다. 이전 버전은 설정에서도 값을 읽습니다. 설정에 남아 있는 값은 무시되니 월드 템플릿으로 옮기세요:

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

그룹의 제어가 `default`이면 이 값이 우선하고, `global`이면 무시하고 기본값을 쓰며, `off`이면 어떤 팩이 무슨 말을 하든 그룹 전체가 아무것도 하지 않습니다. 템플릿이 지정했지만 아무도 읽지 않는 키는 로그에 한 번 경고하며, `biomes` 섹션에 있는 마을 설정이 아닌 키도 마찬가지입니다.

설정 파일은 `config/resourcedatapackloader-common.toml`입니다. 아래에서 **설정 전용**으로 표시된 모든 키는 그곳의 해당 범주 아래에서 같은 이름이며, 목록은 게임의 설정 형식이 쓰는 TOML 목록으로 씁니다.

## 그룹별 역할

*제어*

아래의 모든 설정은 해당 그룹을 거쳐 읽히므로, 그룹의 `control` 키가 팩의 값을 읽을지 여부를 정합니다. 팩이 지정할 수 있는 설정은 월드 템플릿의 `settings` 블록에 같은 이름으로 나타나며, **설정 전용**으로 표시된 것은 설정에서만 읽고 팩이 이를 쓰면 경고와 함께 무시됩니다.

### 광석

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores`가 이 그룹을 제어합니다. 모드별, 광석 유형별로 광석 생성을 막습니다.

| 설정                             | 유형             | 기본값          | 설명                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ---------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | 불리언           | `false`         | `true`: 모든 모드와 Minecraft 자체가 광석을 생성하지 못하게 합니다. oreWhitelist에 있는 모드만 계속 생성합니다. 광석은 게임의 광석 또는 흩어진 광석 피처 위에 만들어진 배치 피처이며, 1.12.2가 광석 이벤트를 발생시켰던 것과 같은 것으로, Minecraft와 대부분 모드의 광석, 흙, 자갈, 돌 종류를 포함합니다. 팩 자체의 월드젠 항목은 이 설정이나 oreTypes로 절대 막히지 않습니다. `false`: 막히는 광석은 없습니다 |
| `logBlockedOres`                 | 불리언           | `true`          | `true`이면 각 모드와 광석 유형이 처음 거부될 때 기록합니다. `false`이면 아무것도 기록하지 않습니다                                                                                                                                                                                                                                                                                                             |
| `oreWhitelist`                   | 모드 id 목록     | `["minecraft"]` | `blockOres`가 `true`인 동안에도 광석 생성이 허용되는 모드                                                                                                                                                                                                                                                                                                                                                      |
| `prospectItems`                  | 목록             | 비어 있음       | 웅크린 플레이어가 그 아이템으로 블록을 부술 때 광맥 모양의 월드젠 항목을 탐사하는 아이템으로, item=entry\|entry[,radius in chunks] 또는 item=*[,radius] 형식이며 예: minecraft:compass=iron_vein\|coal_seam, mypack:rod=*,12. 판독 결과에는 광석 이름과 나침반 방향이 나옵니다                                                                                                                                 |
| `prospectItemsAreBlacklist`      | 불리언           | `false`         | `true`이면 각 아이템의 목록은 그 아이템이 읽지 않는 항목이 됩니다. `false`이면 각 아이템의 목록은 그 아이템이 읽는 항목이 됩니다                                                                                                                                                                                                                                                                               |
| `prospectDrops`                  | 불리언           | `false`         | `true`이면 탐사 모드에서 부순 블록도 드롭하고 경험치를 줍니다. `false`이면 표본이 소모됩니다                                                                                                                                                                                                                                                                                                                   |
| `prospectSlow`                   | 정수, 1에서 100  | `2`             | 태그가 붙은 아이템을 든 웅크린 플레이어가 블록을 부수는 데 몇 배 더 걸리는지. `1`은 보통 속도입니다                                                                                                                                                                                                                                                                                                            |
| `prospectWear`                   | 정수, 2에서 1000 | `2`             | 탐사로 부수면 도구가 보통 마모의 몇 배를 입는지. `2`, 즉 두 배가 허용되는 최소이며, 내구도가 없는 아이템은 마모되지 않습니다                                                                                                                                                                                                                                                                                   |
| `oreTypes`                       | 목록             | 비어 있음       | 누가 생성하든, 화이트리스트와 상관없이 이것이 적용되는 광석 유형. 알려진 유형: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, 그 밖의 모든 광석은 CUSTOM                                                                                                                                                               |
| `oreTypesAreBlacklist`           | 불리언           | `true`          | `true`이면 `oreTypes`의 유형이 막힙니다. `false`이면 그 유형만 생성됩니다                                                                                                                                                                                                                                                                                                                                      |
| `blockOreDimensions`             | 목록             | 비어 있음       | 광석 차단이 적용되는 차원이며, 비어 있으면 모든 차원입니다. 범위 밖의 차원은 전혀 건드리지 않으므로 오버월드는 막힌 채로 두고 그곳에서는 다른 모드의 광석이 생성됩니다                                                                                                                                                                                                                                         |
| `blockOreDimensionsAreBlacklist` | 불리언           | `false`         | `true`: 나열된 차원은 그대로 둡니다. `false`: 나열된 차원에만 적용됩니다                                                                                                                                                                                                                                                                                                                                       |

### 생물 군계

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes`가 이 그룹을 제어합니다. 모드별, 이름별로 생물 군계를 막고, 무엇이 그것을 대체하는지를 정합니다.

| 설정                               | 유형         | 기본값                    | 설명                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------- | ------------ | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | 불리언       | `true`                    | `true`: 막힌 생물 군계가 무엇인지 모드별 개수를 기록합니다. `false`: 아무것도 기록하지 않습니다                                                                                                                                                                                                                                                      |
| `blockBiomes`                      | 불리언       | `false`                   | `true`: biomeWhitelist의 모드를 제외한 모든 생물 군계가 생성되지 못하게 합니다. 막힌 생물 군계는 공허 생물 군계가 되거나 월드 템플릿의 역할과 대체 설정이 지정하는 것이 됩니다. 월드 템플릿이 공허이고 역할이 없으며 기본값이 공허인 상태에서 모든 생물 군계를 막으면 voidWorldDimensions는 공허 월드가 됩니다. `false`: 막히는 생물 군계는 없습니다 |
| `biomeWhitelist`                   | 모드 id 목록 | `["minecraft"]`           | `blockBiomes`가 `true`인 동안에도 생물 군계가 생성되는 모드. 팩 생물 군계는 팩의 네임스페이스를 씁니다                                                                                                                                                                                                                                               |
| `biomeNames`                       | 목록         | 비어 있음                 | 이것이 적용되는 생물 군계로, minecraft:birch_forest 같은 id나 Birch Forest 같은 게임이 표시하는 이름으로 지정합니다. 블랙리스트이면 누가 소유하든 막히고, 화이트리스트이면 `blockBiomes`가 `true`인 동안 나열된 생물 군계도 해당 모드가 biomeWhitelist에 있어야 합니다                                                                               |
| `biomeNamesAreBlacklist`           | 불리언       | `true`                    | `true`이면 `biomeNames`의 이름이 막힙니다. `false`이면 그 이름만 생성됩니다                                                                                                                                                                                                                                                                          |
| `blockBiomeDimensions`             | 목록         | `["minecraft:overworld"]` | 생물 군계 차단이 적용되는 차원. 비어 있으면 모든 차원입니다                                                                                                                                                                                                                                                                                          |
| `blockBiomeDimensionsAreBlacklist` | 불리언       | `false`                   | `true`이면 차단이 나열된 차원을 건너뜁니다. `false`이면 나열된 차원에만 적용됩니다                                                                                                                                                                                                                                                                   |

`biomeNames`, `biomeWhitelist`, `flatBedrockBiomes`는 평범한 이름 말고도 패턴과 조합 항목을 받습니다. 아래 예시는 badlands와, 레지스트리 이름이 `ocean`으로 끝나는 모든 생물 군계를 막습니다. 그리고 이름에 `ocean`이 들어 있으며 심해 또는 차가운 바다인 생물 군계도 막습니다:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| 항목                     | 맞는 것                                                                                                                                                    |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | 친숙한 이름 또는 전체 레지스트리 이름이며, 대소문자는 가리지 않습니다                                                                                      |
| `"#tag"`                 | `#minecraft:is_ocean` 같은 생물 군계 태그나 `#ocean` 같은 생물 군계 유형 단어에 든 생물 군계입니다. `biomeWhitelist`에는 들어가지 않습니다                 |
| `{"regex": "<pattern>"}` | 전체 레지스트리 이름(예: `minecraft:deep_ocean`)이 패턴 전체와 맞는 생물 군계입니다. `biomeWhitelist`에서는 항목이 모드 id가 아니라 생물 군계를 검사합니다 |
| `{"and": [<entries>]}`   | 안의 항목을 모두 만족하는 생물 군계                                                                                                                        |
| `{"or": [<entries>]}`    | 안의 항목 중 하나 이상을 만족하는 생물 군계                                                                                                                |

`and`나 `or` 안의 항목은 평범한 이름이거나 다른 객체입니다. 정규식으로 올바르지 않은 패턴은 파일, 목록, 패턴과 함께 기록되고 그 항목은 무시됩니다. 등록된 생물 군계와 맞지 않는 패턴도 기록됩니다. 전체 표는 참고 페이지를 보세요.

#### 생물 군계별 지형과 호수

*그룹별 역할*

**생물 군계 항목은 월드 지형을 빼고 호수를 더할 수 있습니다.** `settings` 안의 `biomes` 객체는 생물 군계마다 항목을 받으며, 그 이름은 id 또는 친숙한 이름입니다. `remove_features`는 항목이 가리키는 생물 군계에서 생성되지 않을 지형의 목록입니다. `lakes`는 그곳에 고른 블록의 호수를 더합니다.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| 키                | 타입    | 기본값 | 설명                                                                                                                                                                                           |
| ----------------- | ------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | id 목록 | 없음   | 항목이 가리키는 생물 군계에서 `minecraft:trees_plains`처럼 id로 지정한 배치된 지형이 생성되지 않게 합니다. 게임, 모드 또는 팩의 어떤 배치된 지형과도 맞지 않는 id는 한 번 기록되고 무시됩니다. |
| `lakes`           | 객체    | 없음   | 항목이 가리키는 생물 군계에 `block` 블록의 호수를 자체 배치 지형으로 더합니다. 용암 호수는 땅속에, 그 밖의 블록의 호수는 지표면에 놓입니다.                                                    |
| `lakes.block`     | 블록 id | 없음   | 호수를 채울 블록으로, `minecraft:water`, `minecraft:lava` 또는 다른 블록입니다. 필수입니다.                                                                                                    |
| `lakes.chance`    | 정수    | `4`    | 이 숫자만큼의 청크마다 호수 하나가 생깁니다. `1`이면 모든 청크입니다. 1 이상의 정수가 아닌 값은 기록되고 `4`를 씁니다.                                                                         |

### 생성기

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators`가 이 그룹을 제어합니다. 다른 모드의 월드 생성을 모드별, 만드는 것별로 막습니다. 생성기는 배치 피처이며 id의 네임스페이스가 소유합니다. Minecraft 자체의 피처, 이 모드의 피처, 팩의 월드젠 항목은 절대 막히지 않습니다.

| 설정                                   | 유형                        | 기본값                    | 설명                                                                                                                                                                                                                                                                     |
| -------------------------------------- | --------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockWorldGenerators`                 | 불리언                      | `false`                   | `true`: 모든 모드가 자체 배치 피처로 생성하지 못하게 하며, 모드가 슬라임 섬이나 동굴 수정 같은 것을 추가하는 방식입니다. generatorWhitelist에 있는 모드만 계속 생성합니다. `false`: 막히는 생성기는 없습니다                                                             |
| `generatorWhitelist`                   | 모드 id 목록                | `["minecraft"]`           | `blockWorldGenerators`가 `true`인 동안에도 생성이 허용되는 모드                                                                                                                                                                                                          |
| `blockedGenerators`                    | 모드 id 또는 id 일부의 목록 | 비어 있음                 | 화이트리스트와 관계없이 모드 id 또는 배치 피처 id의 일부로 완전히 막는 개별 생성기                                                                                                                                                                                       |
| `blockGeneratorDimensions`             | 목록                        | `["minecraft:overworld"]` | 생성기 차단이 적용되는 차원. 비어 있으면 모든 차원입니다                                                                                                                                                                                                                 |
| `blockGeneratorDimensionsAreBlacklist` | 불리언                      | `false`                   | `true`이면 차단이 나열된 차원을 건너뜁니다. `false`이면 나열된 차원에만 적용됩니다                                                                                                                                                                                       |
| `generatorTypes`                       | 목록                        | 비어 있음                 | 생성기를 누가 소유하든, 화이트리스트와 상관없이 이것이 적용되는 유형: `ores`, `structures`, `flora`, `lakes`, `terrain`, 또는 어느 것에도 맞지 않은 것을 뜻하는 `unknown`. 유형은 피처 id의 단어에서 나오므로 `crystal_ore`는 ores이고 `slime_island`는 structures입니다 |
| `generatorTypesAreBlacklist`           | 불리언                      | `true`                    | `true`이면 `generatorTypes`의 유형이 막힙니다. `false`이면 그 유형만 생성됩니다                                                                                                                                                                                          |
| `generatorTypeMap`                     | `pattern=type`의 목록       | 비어 있음                 | id가 설명하지 않는 생성기의 유형으로, 패턴은 모드 id나 피처 id의 일부입니다. 예: mymod=ores. 매핑된 항목은 내장 단어보다 먼저 검사되므로, 단어가 잘못 읽은 것도 바로잡습니다                                                                                             |
| `logBlockedGenerators`                 | 불리언                      | `true`                    | `true`이면 각 생성기가 처음 막힐 때 그것에 부여된 유형과 함께 기록합니다. `/rdplserver generators`는 모드별, 유형별 누적 합계를 보여 줍니다. `false`이면 이 생성기에 대한 로그 줄을 쓰지 않습니다                                                                        |

### 대체

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements`가 이 그룹을 제어합니다. 이미 존재하는 청크의 블록 대체입니다.

| 설정                                     | 유형                 | 기본값    | 설명                                                                                                                                                                                                                               |
| ---------------------------------------- | -------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | 목록                 | 비어 있음 | 청크가 로드될 때 교체되는 블록으로, 양쪽에 선택적 상태를 붙인 block=block 형식이며 예: minecraft:andesite=minecraft:stone, minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. 새 청크를 포함해 모든 청크에 한 번씩 적용됩니다 |
| `blockReplacementDimensions`             | 목록                 | 비어 있음 | 이것이 적용되는 차원. 비어 있으면 모든 차원입니다                                                                                                                                                                                  |
| `blockReplacementDimensionsAreBlacklist` | 불리언               | `false`   | `true`이면 대체가 나열된 차원을 건너뜁니다. `false`이면 나열된 차원에만 적용됩니다                                                                                                                                                 |
| `blockReplacementMinHeight`              | 정수, -2032에서 2031 | `-64`     | 살펴보는 가장 낮은 y                                                                                                                                                                                                               |
| `blockReplacementMaxHeight`              | 정수, -2032에서 2031 | `319`     | 살펴보는 가장 높은 y                                                                                                                                                                                                               |
| `blockReplacementKey`                    | 문자열               | `0000`    | 이것을 바꾸면 모든 청크가 대체를 다시 거칩니다                                                                                                                                                                                     |
| `logBlockReplacements`                   | 불리언               | `true`    | `true`이면 각 대체가 처음 이루어질 때 기록하고, 월드가 따라잡을 때 총계를 기록합니다. `false`이면 이 항목은 아무것도 기록하지 않습니다                                                                                             |

### 마을과 도시

*그룹별 역할*

`control.villages`가 이 그룹을 제어합니다. 팩이 까는 도시와 마을의 거리로, 모양, 꾸밈, 다리, 터널, 철도, 구획, 광장을 포함합니다.

#### 마을 도로

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**블록 혼합.** 일부 블록 설정은 블록 하나 대신 혼합을 받습니다. 쉼표로 구분한 블록 뒤에 각각 공백과 가중치를 붙이며, `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`처럼 씁니다. 가중치가 없는 블록은 한 번으로 셉니다. 놓이는 블록마다 월드 시드와 그 위치로 혼합을 추첨하므로, 같은 월드는 항상 같은 무늬를 짓습니다. 혼합을 받는 설정은 `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock`, `villageSewerMossBlock`입니다. 다른 모든 블록 설정은 혼합의 첫 번째 블록만 끝까지 씁니다.

| 설정                       | 유형                 | 기본값                 | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------- | -------------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | 문자열               | 비어 있음              | terrainAdaptation이 도시 도로를 깔 때의 도로 표면. 비어 있으면 생물 군계가 쓰는 블록을 유지하며, 모래 위에는 사암, 악지 위에는 테라코타, 흙 위에는 흙길입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathExtraWidth`    | 정수, 0 이상         | `0`                    | terrainAdaptation이 도로를 깔 때 기본 3 너머로 양쪽에 더하는 도로 너비 블록 수. 거리 자체를 넓히므로, 거리 사이의 블록은 넓은 도로에서 물러나 서게 됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageBlockSizes`        | `size=weight`의 목록 | 비어 있음              | 도시의 평행한 거리 사이의 블록이 얼마나 깊은지로, 광장 위치로부터 구역마다 한 번 추첨합니다. 비어 있으면 모든 블록을 팩이 제공하는 가장 큰 구획에 맞춥니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villageCitySpacing`       | 정수, 0에서 256      | `16`                   | 도시 구역이 서로 얼마나 떨어져 배치되는지로, 구획에서 정해지는 구역 단위입니다(가장 큰 구획의 두 배에 광장과 양쪽 거리를 더해 16블록 단위로 올림하며 최소 96). 이 수만큼 한 변을 가진 정사각형마다 구역 하나가 도시를 품고, 1이면 모든 구역이 도시이며, 중앙에 우물이 있는 광장과 그곳에서 뻗어 다음 구역의 거리와 이어지는 거리를 갖습니다. 0은 배치하지 않습니다. 팩이 설정하지 않으면 `structureSpacing` villages=chunks가 정하며 최소 9청크입니다. 정사각형은 가장 평평한 구역, 즉 가장 높은 곳과 낮은 곳의 차가 10블록 이하이고 마을 생물 군계(`structureBiomes` villages=가 고름)에 있으며 삼림 대저택이 시작될 수 있는 곳이 아닌 구역에 도시를 세웁니다. `structureSeparation`, `structureMinDistanceFromSpawn`, `structureMost` villages=는 마을을 묶어 두던 방식 그대로 도시를 서로 떨어뜨리고, `structureAt` villages=x,z는 고정한 곳에만 도시를 세웁니다. 도시는 첫 우물에서 닿는 범위 안의 구역 중 지면이 6블록 이하로 오르고 수면 위에 있는 곳으로만 자라며, 구획과 우물이 둘 이하인 도시는 짓지 않습니다 |
| `villagePathAlleyBlock`    | 블록                 | 비어 있음              | 골목의 표면으로, 차선과 보도를 둘 수 없을 만큼 좁은 도로입니다. 골목은 만나는 거리의 보도 사이를 지나가며 자체 보도는 없고, 거리와 만나는 곳에는 횡단보도가 칠해지지 않습니다. 비어 있으면 도로 블록으로 골목을 깝니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathAlleyChance`   | 정수, 0 이상         | `0`                    | 거리가 전체 너비가 아니라 골목으로 깔릴 확률(퍼센트). 0이면 골목을 깔지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathMinimumWidth`  | 정수, 0 이상         | `0`                    | 허용되는 가장 좁은 거리. 이보다 좁게 깔리게 될 거리는 아예 깔리지 않으며 구역은 그 틈을 피해 배치됩니다. 0이면 거부하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathFlatRun`       | 정수, 0 이상         | `6`                    | 거리가 단차를 두기 전에 각 경사를 최소 이 블록 수만큼 유지하며, 조각 사이에서 구간이 일치하도록 월드 좌표에 맞춰집니다. 0 또는 1이면 거리가 블록마다 단차를 둘 수 있습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePlotsLeast`        | 정수, 0 이상         | `0`                    | 도시가 몇 개의 구획까지 자라는지: 구획이 최소 이 수만큼 될 때까지 중심 주위로 고리 모양으로 구역이 추가되며, villagePlotsMost를 넘지 않습니다. 0이면 중심 구역만 깝니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePlotsMost`         | 정수, 0 이상         | `0`                    | 도시가 가질 수 있는 구획의 최대 수: 이를 넘게 될 구역 앞에서 성장이 멈추고 어느 구역도 이보다 많이 배치하지 않으며, 이에 도달한 구역은 구획이 접하지 않는 골목을 뺍니다. 0은 상한을 두지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePlotsBackRow`      | 불리언               | `true`                 | `true`: 마을이 자란 뒤 두 번째 단계에서 거리를 마주한 구획마다 그 바로 뒤에 거리를 향하는 구획을 하나 더 배치합니다. 같은 추첨과 같은 공간 검사를 거치므로 두 거리 사이 블록의 안쪽이 빈 채로 남지 않고 지어집니다. `false`: 두 거리 사이 블록의 안쪽은 빈 채로 남습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villageTieStreets`        | 불리언               | `true`                 | `true`이면 거리를 기존 마을까지 키울 수 없는 구역에는 그것과 정렬되는 가장 가까운 거리까지 직선의 연결 거리를 깝니다. `false`이면 그런 구역은 철거됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villageLayout`            | 문자열               | 비어 있음              | 구역을 계획하는 대신 배치하는 도시 맵으로, mypack:downtown처럼 이름을 짓고 그 팩의 citymaps 폴더에서 읽습니다. 비어 있으면 평소처럼 구역을 계획합니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathCenterBlock`   | 블록                 | 비어 있음              | 도로 한가운데를 따라 내려가는 중앙선. 비어 있으면 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathCenterDash`    | 정수, 0 이상         | `0`                    | 그 선을 점선으로 만듭니다: 선 N블록, 다음에 도로 한 블록. 월드 좌표에 맞춰져 한 도로 조각의 점선이 다음 조각으로 이어집니다. `0`이면 실선입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathLineBlock`     | 블록                 | 비어 있음              | 도로와 보도 사이의 가장자리선. 비어 있으면 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathSidewalkBlock` | 블록                 | 비어 있음              | 가장자리선 바깥에 도로와 같은 높이로 까는 보도. 비어 있으면 깔지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathSidewalkWidth` | 정수, 0 이상         | `2`                    | `villagePathSidewalkBlock`이 설정되었을 때 각 보도의 너비                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathLampBlock`     | 문자열               | `minecraft:oak_fence`  | 거리를 따라 서는 가로등 기둥을 짓는 블록으로, 연석 위에 villagePathLampHeight만큼 쌓습니다. 거리나 골목은 양쪽 끝에 하나씩, 다른 거리와 만나는 곳에 하나, 그 사이에 7에서 12블록마다 하나를 낮은 쪽에 세우며 반대쪽에는 낮은 쪽에 자리가 없을 때만 세우고, 막다른 원형 길은 가장자리를 가로등으로 두릅니다. 다리 위, 터널 안, 문에서 2블록 이내에는 세우지 않습니다. 비어 있으면 가로등을 세우지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathLampHeight`    | 정수, 1 이상         | `3`                    | 머리에 이르기 전까지 기둥이 몇 블록 높이로 서는지                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathLampTopBlock`  | 블록                 | `minecraft:black_wool` | 기둥 꼭대기의 머리. 비어 있으면 그대로 둡니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampSideBlock` | 블록                 | `minecraft:torch`      | 머리 양옆에 바깥을 향해 매다는 조명. 비어 있으면 매달지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampStructure` | 문자열               | 비어 있음              | 가로등 블록 셋을 쌓는 대신 가로등 전체로 배치하는 구조물 파일로, `mypack:street_lamp`처럼 이름을 짓고 그 팩의 `structures` 폴더에서 읽습니다. 가로등 위치에 중심을 맞추고 가장 낮은 층이 연석에 오며, 놓이는 블록은 다른 것이 덮어쓰지 못하게 고정됩니다. 비어 있으면 블록을 쌓습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageWellStructure`     | 목록                 | 비어 있음              | 모든 광장의 중앙 장식으로 배치하는 구조물 파일로, mypack:plaza_spire=3처럼 name=weight 형식의 가중치 항목을 한 줄에 하나씩 쓰고 광장마다 한 번 추첨합니다. villagePathBlock으로 비우고 바닥을 깐 6블록 정사각형의 가운데에 놓이며 가장 낮은 층이 그 바닥에 옵니다. 비어 있거나, empty 몫이 나오거나, 불러올 수 없는 구조물이면 그곳에 게임 자체의 우물을 짓습니다. name=weight 형식이 아닌 항목은 제외됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathDeadEnds`      | 목록                 | 비어 있음              | 막다른 거리를 닫는 방식으로, 한 줄에 항목 하나이며 끝마다 추첨합니다. sidewalk는 끝 행을 보도 블록으로 포장하고, barrier는 villagePathBridgeBarrierBlock을 villagePathBridgeBarrierHeight 높이로 그 행을 따라 세우며, 다른 항목은 무시됩니다. 막다른 원형 길이 생기지 않은 끝만 닫으며, 블록이 설정되지 않은 방식은 추첨에서 빠지고, 골목 끝은 barrier만 받습니다. 비어 있으면 그런 끝을 열어 둡니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathIntersects`    | 목록                 | 비어 있음              | 교차로에 칠하는 디자인으로, 팩의 `<namespace>/pathintersects/`에서 레지스트리 키로 지정합니다. 항목 하나는 모든 교차로를 똑같이 칠하고, 여럿이면 교차로마다 가중치에 따라 고릅니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

**교차로 디자인.** `villagePathIntersects`는 팩이 제공하는 파일을 지정하며, 각 파일은 도로가 만나는 곳에 무엇을 칠할지를 한 글자가 한 블록인 글자 행으로 그린 작은 그림입니다.

`<namespace>/pathintersects/*.json`

파일의 경로가 디자인의 레지스트리 키이며, `villagePathIntersects`가 이를 지정합니다.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| 키       | 값                                   | 기본값    | 설명                                                                                                                                                                                            |
| -------- | ------------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | 문자열                               | 파일 이름 | 디자인의 라벨. 디자인이 칠해지는 방식은 바꾸지 않습니다                                                                                                                                         |
| `weight` | 정수, 1 이상                         | `1`       | 여러 디자인이 나열되었을 때 이 디자인이 차지하는 교차로의 몫                                                                                                                                    |
| `legend` | 글자 하나를 블록으로 대응시키는 객체 | 없음      | 아래의 역할 외에 행이 쓸 수 있는 글자. 이미 역할인 글자는 로그 한 줄과 함께 거부됩니다                                                                                                          |
| `mouth`  | 문자열 목록                          | 없음      | 교차하는 도로 바깥, 각 진입로에 칠하는 행. 첫 행이 교차로에 가장 가까우며 나머지는 바깥으로 이어집니다. 글자는 도로를 가로질러 나열되고, 행이 도로 너비보다 짧으면 반복됩니다                   |
| `corner` | 문자열 목록                          | 없음      | 교차로 안쪽에 칠하는 행. 첫 행이 교차하는 도로의 가장자리에 가장 가깝고, 한 행 안에서는 첫 글자가 도로 자체의 가장자리에 가장 가까우며 안쪽으로 이어집니다. 그림이 닿지 않는 셀은 그대로 둡니다 |

다섯 글자는 블록이 아니라 역할이므로 도로가 이미 꾸며진 것을 따릅니다. `r`은 도로 표면, `l`은 가장자리선, `s`는 보도, `.`는 블록을 있던 그대로 두며, `c`는 예약되어 있고 도로 표면을 칠합니다. 팩이 블록을 설정하지 않은 역할은 도로 표면으로 대체되고, 다른 글자는 `legend`에서 찾으며 이 역시 없으면 도로 표면으로 대체됩니다. `mouth`와 `corner`가 둘 다 없는 디자인은 로그 한 줄과 함께 제외됩니다.

교차로가 어떤 디자인을 얻는지는 월드 시드와 교차로 자체의 위치로 정해지므로, 같은 월드는 항상 같은 교차로를 칠합니다. 디자인은 거리 셋 이상이 만나는 교차로나 우물의 광장에서만 칠해지며, 거리 둘이 만나는 곳은 단순한 꺾임으로 표현됩니다.

#### 마을 다리와 부두

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| 설정                             | 유형         | 기본값                                     | 설명                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | ------------ | ------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | 문자열       | 비어 있음                                  | 지면이 맨 암반인 곳의 표면 자체이자, 물 위를 지나는 거리 아래의 부두와 다리. 비어 있으면 바닐라 자갈을 유지하며, 사막 도시에서는 사암입니다                                                                                                                                                                                               |
| `villagePathBridgeBlock`         | 문자열       | 비어 있음                                  | 거리나 부두가 물을 건너는 데 쓰는 블록. 비어 있으면 마을 나무의 판자로 상판을 깝니다. 사바나 마을에서는 아카시아, 타이가 마을에서는 가문비나무, 그 밖에는 참나무입니다                                                                                                                                                                    |
| `villagePathBridgeSidewalkBlock` | 블록         | 비어 있음                                  | 도로가 물을 건너는 곳의 보도 상판을 깝니다. 비어 있으면 일반 보도 블록을 그대로 건너편으로 잇습니다                                                                                                                                                                                                                                       |
| `villagePathBridgeBarrierBlock`  | 블록         | 비어 있음                                  | 다리 상판의 양쪽 가장자리를 따라 쌓는 난간. 상판이 지면에 닿은 곳에는 세우지 않습니다. 비어 있으면 짓지 않습니다                                                                                                                                                                                                                          |
| `villagePathBridgeBarrierHeight` | 정수, 1 이상 | `1`                                        | 그 난간이 몇 블록 높이로 서는지                                                                                                                                                                                                                                                                                                           |
| `villagePathBridgeDrop`          | 정수, 0 이상 | `0`                                        | 도로의 경사 높이가 지면에서 얼마나 떨어져야 그 아래의 낙차를 단단히 채우는 대신 다리로 놓는지. `0`은 도로를 지면에 두며, 물만 다리로 건너고 다른 곳은 다리로 놓지 않습니다. `3`은 철도 가교가 따르는 규칙입니다. 꾸밈만이 아니라 경사 자체를 옮깁니다                                                                                     |
| `villagePathVergeBlock`          | 문자열       | 비어 있음                                  | 도시가 땅을 만들어야 하는 곳에서 거리 옆과 구획 아래 지면을 채우는 블록: 구획 사이의 홈과, 틈을 가로지르는 거리까지 내려가는 채움이며, 그곳의 거리가 다리이면 대신 villagePathBridgeBlock으로 상판을 깝니다. 비어 있으면 서 있는 지면을 따르며, 모래, 테라코타, 자갈, 또는 흙이 될 곳에서는 위에 잔디가 있는 흙입니다                     |
| `villagePathVergeWaterBlock`     | 블록         | `minecraft:oak_planks`                     | 그 채움이 물 위에 서게 될 때 바뀌는 것으로, 호수로 뻗어 나간 갓길이 흙 기둥이 되지 않게 합니다. 물 위에 남은 돌 계단도 이것으로 꾸밉니다                                                                                                                                                                                                  |
| `villagePathBridgeFrameBlock`    | 블록         | 비어 있음                                  | 긴 다리 위의 머리 위 틀: 상판 양쪽에 세우는 기둥과 맨 위를 가로지르는 들보. 틀마다 상판 아래 지면까지 지지 기둥을 내리고, 틀이 서 있는 행에는 가로등 기둥을 세우지 않습니다. 비어 있으면 짓지 않습니다                                                                                                                                    |
| `villagePathBridgeFrameTopBlock` | 블록         | 비어 있음                                  | 그 틀의 맨 위를 가로지르는 들보. 비어 있으면 `villagePathBridgeFrameBlock`을 사용합니다                                                                                                                                                                                                                                                   |
| `villagePathBridgeFrameHeight`   | 정수, 1 이상 | `4`                                        | 틀이 상판 위에 비워 두는 머리 위 공간의 블록 수이며, 들보는 그 한 블록 위에 놓입니다                                                                                                                                                                                                                                                      |
| `villagePathBridgeFrameRun`      | 정수, 1 이상 | `24`                                       | 다리가 여럿을 둘 만큼 길 때 틀이 몇 행 간격으로 서는지. 다리가 놓인 구간의 가운데를 기준으로 대칭이 되게 퍼집니다                                                                                                                                                                                                                         |
| `villagePathBridgeFrameLeast`    | 정수, 1 이상 | `24`                                       | 틀을 얻는 가장 짧은 다리 구간. 그보다 짧은 다리는 그대로 둡니다                                                                                                                                                                                                                                                                           |
| `villagePathPiers`               | 목록         | 비어 있음                                  | 물 위에서 막다른 거리의 부두 양식: 다리가 놓인 끝부분이 아무 데도 닿지 않는 다리 대신 부두가 됩니다. 양식은 railed, pilings, boardwalk이며 항목이 여럿이면 부두마다 하나를 추첨합니다. 비어 있으면 그런 끝부분은 평범한 다리로 남습니다                                                                                                   |
| `villagePathPierCargo`           | 목록         | 비어 있음                                  | 부두 난간 안쪽을 따라 세워 두는 화물로, block=weight 항목, 쌓으려면 block=weight,height, 비워 두는 몫이면 empty=weight입니다. 블록은 대괄호 안에 상태를 가질 수 있고, 방향이 있는 블록은 부두 가운데를 향합니다. 1에서 8이 아닌 높이는 한 블록으로 세웁니다. 나머지 행마다 양쪽에서 목록을 추첨합니다. 비어 있으면 부두를 맨몸으로 둡니다 |
| `villagePathPierLoot`            | 문자열       | `resourcedatapackloader:chests/pier_cargo` | 인벤토리가 있는 화물 블록을 채우는 전리품 테이블로, 처음 열릴 때 추첨합니다. 팩은 그 이름으로 자체 전리품 테이블을 제공해 내장 테이블을 대체할 수 있습니다. 비어 있으면 비워 둡니다                                                                                                                                                       |

#### 마을 터널

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| 설정                          | 유형         | 기본값    | 설명                                                                                                                                                                                                                                                                           |
| ----------------------------- | ------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathTunnelBlock`      | 문자열       | 비어 있음 | 거리가 언덕을 열어젖히는 대신 뚫고 지나가는 곳에서 거리를 두르는 블록: 뚫은 굴 양옆의 벽과 그 위의 지붕입니다. 비어 있으면 터널을 뚫지 않고 거리가 언덕을 오르게 합니다                                                                                                        |
| `villagePathTunnelDepth`      | 정수, 1 이상 | `10`      | 한 구간을 깎는 대신 뚫으려면 도로 표면 위에 지면이 얼마나 서 있어야 하는지. 그만큼 깊이 묻힌 솟은 땅이 열두 행 이상 이어지면 수평을 유지한 채 뚫고 지나가며 얕은 접근로는 열어젖히고, 더 짧은 둔덕은 이전처럼 깎습니다. `villagePathTunnelBlock`이 블록을 지정했을 때만 셉니다 |
| `villagePathTunnelLightBlock` | 블록         | 비어 있음 | 터널 지붕의 중심선을 따라 박는 조명. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                          |
| `villagePathTunnelLightRun`   | 정수, 1 이상 | `8`       | 그 조명이 몇 블록 간격으로 놓이는지. 월드 좌표에 맞춰져 한 도로 조각의 조명이 다음 조각으로 이어지며, 그 위치에 닿지 못할 만큼 짧은 터널은 가운데에 한 번 밝힙니다                                                                                                             |

#### 마을 하수도

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| 설정                       | 유형         | 기본값            | 설명                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ------------ | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | 블록 이름    | 비어 있음         | 마을의 거리와 골목 아래에서 하수도를 두르는 블록: 바닥, 두 벽, 지붕입니다. 비어 있으면 하수도를 파지 않습니다                                                                                                                                                                                                                    |
| `villageSewerDepth`        | 정수, 4 이상 | `8`               | 하수도 바닥이 거리 자체 표면 아래 얼마나 깊이 있는지. 하수도는 그 아래를 지나는 거리를 따르므로, 오르는 거리는 오르는 하수도를 지닙니다. `villageSewerBlock`이 필요합니다                                                                                                                                                        |
| `villageSewerHeight`       | 정수, 2 이상 | `3`               | 통로 위에 머리 위 공간이 몇 블록인지                                                                                                                                                                                                                                                                                             |
| `villageSewerWidth`        | 정수, 3 이상 | `5`               | 두 벽을 포함해 가로질러 센 하수도의 너비. 짝수는 수로가 가운데를 차지하도록 올림합니다                                                                                                                                                                                                                                           |
| `villageSewerWaterBlock`   | 블록 이름    | `minecraft:water` | 가운데 수로를 채우는 것. 비어 있으면 수로가 마릅니다                                                                                                                                                                                                                                                                             |
| `villageSewerWalkBlock`    | 블록 이름    | 비어 있음         | 수로 양옆의 통로 표면을 까는 것. 비어 있으면 두르는 블록 위를 걷습니다                                                                                                                                                                                                                                                           |
| `villageSewerLightBlock`   | 블록 이름    | 비어 있음         | 수로 위 지붕에 조명으로 박는 블록. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                                                                              |
| `villageSewerLightRun`     | 정수, 1 이상 | `8`               | 그 조명이 몇 블록 간격으로 놓이는지. 월드 좌표에 맞춰져 한 도로 조각의 조명이 다음 조각으로 이어집니다                                                                                                                                                                                                                           |
| `villageSewerLadderBlock`  | 문자열       | 비어 있음         | 거리에서 하수도 지붕까지 맨홀 수직 통로를 따라 설치해 오르내리는 블록. 비어 있으면 수직 통로를 열어 둡니다                                                                                                                                                                                                                       |
| `villageSewerCoverBlock`   | 블록 이름    | 비어 있음         | 맨홀을 덮는 블록으로, 동서 방향 거리에서 거리나 골목이 만나는 곳마다, 그리고 그 거리가 하수도 고리를 가로지르는 광장에 면이 맞게 박힙니다. 나무 다락문이 일반적인 선택입니다. 철 다락문은 레드스톤 신호를 받아야 하고 플레이어가 손으로 열 수 없어 플레이어에게 하수도를 닫아 버립니다. 비어 있으면 수직 통로 입구를 열어 둡니다 |
| `villageSewerMossBlock`    | 블록 이름    | 비어 있음         | 두르는 블록에 군데군데 섞는 두 번째 블록으로, 예를 들어 평범한 돌 사이의 이끼 낀 돌입니다. 비어 있으면 하수도를 끝까지 한 블록으로 두릅니다                                                                                                                                                                                      |
| `villageSewerMossChance`   | 0에서 100    | `25`              | 두르는 블록 중 몇 퍼센트가 그 두 번째 블록이 되는지. 월드 시드로 블록 위치마다 추첨하므로 같은 하수도는 항상 같게 나옵니다                                                                                                                                                                                                       |
| `villageSewerVineBlock`    | 블록 이름    | 비어 있음         | 하수도 벽 안쪽에 군데군데 매다는 블록으로, 예를 들어 덩굴입니다. 기대어 선 벽에 달라붙습니다. 비어 있으면 아무것도 매달지 않습니다                                                                                                                                                                                               |
| `villageSewerVineChance`   | 0에서 100    | `20`              | 벽 옆 셀 중 몇 퍼센트에 그것이 달리는지. 월드 시드로 블록 위치마다 추첨하므로 같은 하수도는 항상 같게 매달립니다                                                                                                                                                                                                                 |
| `villageSewerWellEntrance` | 불리언       | `true`            | `true`이면 우물 주위 광장 고리 아래의 하수도 고리로, 모든 거리의 하수도가 이를 통과하며 동서 방향 거리가 이를 가로지르는 양쪽의 광장에 고리로 내려가는 맨홀이 있어, 하수도가 마을 중심에 입구가 있는 하나로 이어진 체계가 됩니다. `false`이면 각 거리의 하수도는 우물에서 끝나고 광장에는 내려가는 길이 없습니다                 |

**하수도.** `villageSewerBlock`을 지정하면 모든 거리와 골목 아래, 그 거리 자체 표면에서 `villageSewerDepth`블록 아래에 하수도를 팝니다. 독자적인 망이 아니라 거리를 따르므로, 거리가 가는 곳이면 어디든 하수도가 가고, 거리가 오르는 곳에서 오르며, 위의 거리가 만나므로 두 하수도는 사거리 아래에서 만납니다. 거리나 골목이 다른 거리에 닿아 끝나면 그 하수도는 그 아래로 이어져 합류합니다. 막다른 원형 길과 다리 위에 놓인 구간에는 없습니다. 단면은 두른 바닥, `villageSewerWaterBlock`으로 채운 가운데 수로, `villageSewerWalkBlock`으로 표면을 깐 양옆 통로, `villageSewerHeight`블록의 머리 위 공간, 두른 지붕이며 두 벽을 포함해 `villageSewerWidth` 너비이고, `villageSewerLightBlock`은 `villageSewerLightRun`블록마다 수로 위 지붕에 조명을 박습니다. 지하철 굴이 거리 아래나 그 옆에서 하수도의 깊이를 지나는 곳에서는 하수도가 그 굴을 가로질러 벽으로 막히고, 그곳의 선로는 그대로 둡니다. 거리의 하수도는 `villageSewerWellEntrance`가 `true`이면 우물 주위의 고리에서, `false`이면 우물 자체에서 멈춥니다. 하수도는 그 위의 거리를 건드릴 만큼 높이 올라오지 않으며, 거리와 월드 바닥 사이에 공간이 없는 구간은 짜 넣지 않고 건너뜁니다.

#### 마을 철도

*마을과 도시*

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
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| 설정                             | 유형                   | 기본값    | 설명                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ---------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | 정수, 0 이상           | `0`       | 도시를 지나는 철도 노선의 수로, 마을이 그 주위로 자라도록 어떤 거리보다 먼저 깔리며 각 노선은 도시의 길이만큼 이어집니다. villageCitySpacing이 1이면 모든 구역이 도시이며 각자 노선을 가집니다. 0이면 깔지 않습니다                                                                                            |
| `villageRailSpacing`             | 정수, 1 이상           | `48`      | 한 철도 노선의 노반과 같은 도시의 다음 노선 사이에 비워 두는 지면의 최소 블록 수. 1이면 한 블록 간격으로 깔며, 팩이 평행한 노선의 조차장을 짓는 방법입니다                                                                                                                                                     |
| `villageRailDirection`           | 문자열                 | `any`     | 노선이 달리는 방향: `ew`는 동서, `ns`는 남북, `any`는 도시마다 추첨합니다. `e`, `w`, `n`, `s`도 같게 읽습니다                                                                                                                                                                                                  |
| `villageRailWidth`               | 정수, 3 이상           | `3`       | 노반의 최소 너비. `3`은 가운데에 선로 하나, `5`는 둘을 담으며, 그보다 많은 선로를 요청한 노반은 그것을 담도록 넓어집니다                                                                                                                                                                                       |
| `villageRailBlock`               | 블록                   | 비어 있음 | 선로입니다. 비어 있으면 광산 수레가 달리는 바닐라 레일을 깔며, 다른 블록은 그대로 놓입니다                                                                                                                                                                                                                     |
| `villageRailTrackSeat`           | `auto`, `on` 또는 `in` | `auto`    | 선로가 놓이는 위치입니다. `auto`는 레일 블록을 노반 위에 얹고 다른 블록은 노반 표면에 면이 맞게 박으며, `on`은 항상 노반 위에 놓고, `in`은 항상 노반에 박습니다. 노반에 박은 선로는 광산 수레 레일 대신 철 블록이나 반 블록으로 레일 모양을 내는 방법이며, 이 경우 건널목이 포장 도로를 면이 맞게 가로지릅니다 |
| `villageRailBedBlock`            | 블록                   | 비어 있음 | 선로 아래의 노반입니다. 비어 있으면 자갈을 깝니다                                                                                                                                                                                                                                                              |
| `villageRailTieBlock`            | 문자열                 | 비어 있음 | villageRailTieRun행마다 노반을 가로질러 까는 침목. 비어 있으면 참나무 판자를 깝니다                                                                                                                                                                                                                            |
| `villageRailTieRun`              | 정수, 1 이상           | `2`       | 침목이 몇 행 간격으로 놓이는지                                                                                                                                                                                                                                                                                 |
| `villageRailTracks`              | 정수, 0 이상           | `0`       | 한 노반이 나란히, `villageRailTrackGap` 간격으로 담는 선로의 수. **노반은 그 모두를 담도록 넓어지므로** 선로 셋은 세 노선이 되지 않고 하나의 노반을 공유합니다. `0`은 너비 5 미만의 노반에는 선로 하나, 더 넓은 노반에는 둘을 깝니다                                                                           |
| `villageRailTrackGap`            | 정수, 2 이상           | `2`       | 노반에서 선로가 중심 간 몇 블록 간격으로 놓이는지. 허용되는 최소인 `2`는 둘 사이에 노반 한 블록을 남기며, 맞닿은 레일처럼 서로 휘어 이어지는 것을 막아 줍니다                                                                                                                                                  |
| `villageRailShoulderBlock`       | 블록                   | 비어 있음 | 노반의 가장 바깥 열을 꾸밉니다. 선로 옆의 정비용 길이며, 도로 보도에 해당하는 철도의 요소입니다. 비어 있으면 깔지 않습니다                                                                                                                                                                                     |
| `villageRailShoulderWidth`       | 정수, 0 이상           | `1`       | `villageRailWidth` 바깥에 더해지는 양쪽 갓길의 열 너비. `villageRailShoulderBlock`이 필요합니다                                                                                                                                                                                                                |
| `villageRailPowerBlock`          | 블록                   | 비어 있음 | `villageRailPowerRun`줄마다 노선에 박는 동력 선로입니다. 비어 있으면 바닐라 전동 레일을 쓰며, 레일이 아닌 블록은 그냥 그 자리에 놓입니다                                                                                                                                                                       |
| `villageRailPowerBase`           | 블록                   | 비어 있음 | 동력 선로에 동력을 공급하려고 그 아래에 두는 것입니다. 비어 있으면 레드스톤 블록을 씁니다                                                                                                                                                                                                                      |
| `villageRailPowerRun`            | 정수, 0 이상           | `0`       | 몇 행마다 레드스톤 블록 위의 전동 레일을 바닐라 레일 선로에 박아 수레가 계속 굴러가게 합니다. `0`은 동력을 주지 않으며, 바닐라 레일이 아닌 선로는 이를 무시합니다                                                                                                                                              |
| `villageRailClimb`               | 정수, 1 이상           | `8`       | 선로가 한 블록 오르거나 내려갈 때마다 몇 행을 수평으로 달리는지. `1`은 도로만큼 가파르게 경사를 줍니다                                                                                                                                                                                                         |
| `villageRailTail`                | 정수, 0 이상           | `48`      | 철도 노선이 양쪽 끝에서 도시의 마지막 구역을 지나 얼마나 더 이어지는지                                                                                                                                                                                                                                         |
| `villageRailSupportBlock`        | 문자열                 | 비어 있음 | 노선이 물이나 낙차 위를 지나는 곳의 가교 아래 기둥 블록. 비어 있으면 참나무 원목을 씁니다                                                                                                                                                                                                                      |
| `villageRailDeckBlock`           | 문자열                 | 비어 있음 | 가교가 노반을 싣는 상판. 비어 있으면 참나무 판자를 씁니다                                                                                                                                                                                                                                                      |
| `villageRailBarrierBlock`        | 블록                   | 비어 있음 | 가교 상판 양쪽 가장자리를 따라 두는 난간입니다. 비어 있으면 세우지 않습니다                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameBlock`    | 블록                   | 비어 있음 | 긴 가교 위의 머리 위 틀입니다. 상판 양쪽에 기둥을 세우고 맨 위에 들보를 가로지릅니다. 틀이 있는 모든 줄은 지지 기둥도 노반까지 함께 내립니다. 비어 있으면 짓지 않습니다                                                                                                                                        |
| `villageRailBridgeFrameTopBlock` | 블록                   | 비어 있음 | 그 틀의 맨 위를 가로지르는 들보입니다. 비어 있으면 `villageRailBridgeFrameBlock`을 사용합니다                                                                                                                                                                                                                  |
| `villageRailBridgeFrameHeight`   | 정수, 2 이상           | `4`       | 틀이 상판 위에 비워 두는 머리 위 공간의 블록 수이며, 들보는 그 한 블록 위에 놓입니다                                                                                                                                                                                                                           |
| `villageRailBridgeFrameRun`      | 정수, 2 이상           | `24`      | 가교가 여럿을 둘 만큼 길 때 틀이 몇 행 간격으로 서는지                                                                                                                                                                                                                                                         |
| `villageRailBridgeFrameLeast`    | 정수, 2 이상           | `24`      | 틀을 얻는 가장 짧은 가교. 그보다 짧은 가교는 그대로 둡니다                                                                                                                                                                                                                                                     |
| `villageRailTunnelBlock`         | 문자열                 | 비어 있음 | 철도 노선이 언덕을 오르는 대신 뚫고 지나가는 곳에서 노선을 두르는 블록. 비어 있으면 터널을 뚫지 않습니다                                                                                                                                                                                                       |
| `villageRailTunnelDepth`         | 정수, 1 이상           | `6`       | 한 구간을 깎는 대신 뚫으려면 노반 위에 지면이 얼마나 서 있어야 하는지. `villageRailTunnelBlock`이 필요합니다                                                                                                                                                                                                   |
| `villageRailTunnelLightBlock`    | 블록                   | 비어 있음 | 철도 터널 지붕에 중심선을 따라 박는 조명입니다. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                                               |
| `villageRailTunnelLightRun`      | 정수, 1 이상           | `8`       | 그 터널 조명이 몇 블록 간격으로 놓이는지. 월드 좌표에 맞춰져 조각끼리 일치합니다                                                                                                                                                                                                                               |

**노선이 지나는 곳.** 노선은 `villageRailDirection`이 지정하는 축을 따라 평행하게 달리며, 도시의 첫 우물에서부터 먼저 한쪽, 다음에 반대쪽의 순서로 간격을 두고 놓이고, 각 노선은 자기 노반과 다음 노선의 노반 사이에 최소 `villageRailSpacing`블록의 지면을 둡니다. 철도는 광장과 그 주변 구획에서 떨어져 시작하고 거리를 따라 놓일 곳에서는 옆으로 비켜나며, 지하철은 우물의 행에서 시작해 `villageSubwaySpacing` 이내의 가장 가까운 거리로 옮겨 가므로 도로 아래를 달립니다. 노선은 구획보다 먼저 깔리므로 열린 선로 위에는 구획이 서지 않으며, 도시의 길이만큼 이어지고 양쪽 끝에서 마지막 구역을 지나 `villageRailTail`만큼 더 이어지다가, 길을 막는 다른 도시의 7블록 앞에서 멈춥니다. 노선이 지나는 모든 구역은 도시가 그곳까지 자랐는지와 관계없이 자기 구간을 깝니다.

**경사.** 철도는 거리처럼 오르지 않습니다. 노반은 긴 구간에 걸쳐 평탄해진 지면을 따르며, 최대 `villageRailClimb`행마다 한 블록씩만 높이가 바뀝니다. 지하철은 그 아래 `villageSubwayDepth`의 지면을 따르며, 노선을 따라 어디에서도 그 깊이를 유지할 수 없는 노선, 즉 두르는 데 필요한 월드 바닥 위 6블록의 공간 위에서 깊이를 확보하지 못하는 노선은 아예 깔리지 않습니다. 지면이 3블록 넘게 꺼지거나 물이 덮은 곳에서는 노선이 가교 위를 달립니다. `villageRailDeckBlock`의 상판 위나 안에 선로를 두고 침목과 갓길은 없으며, 양쪽 가장자리 아래에 네 행마다 `villageRailSupportBlock` 기둥을 세우고 각 기둥은 최대 24블록 아래의 단단한 지면까지 내려갑니다. 지면이 오르는 곳에서는 노선을 열어젖히거나, 노반 위의 지면이 열두 행 이상 `villageRailTunnelDepth` 깊이로 서 있으면 `villageRailTunnelBlock`으로 뚫고 지나가며, 굴은 지면 블록이 여전히 지붕을 이루는 한 계속됩니다. 3블록 이내에 물이 있는 열린 절개지는 물이 있는 높이까지 터널 라이닝으로 벽을 두르고, 꺼지는 곳에서는 노반 옆 지면을 메웁니다. 노선 전체에 걸쳐 노반 위 4블록은 비워 둡니다. 가교는 처음부터 끝까지 한 높이에 놓이며 양쪽의 노반이 그 높이에 맞추어 경사지게 이어집니다. 가교를 수평으로 유지하는 것과 오르는 비율이 어긋나면 수평이 우선하며, 그 옆 경사로는 `villageRailClimb`가 말하는 것보다 일찍 단차가 질 수 있습니다. `villageRailBridgeFrameLeast`행 이상의 가교는 `villageRailBridgeFrameBlock`이 블록을 지정하면 `villageRailBridgeFrameRun`행 간격으로 가교 가운데를 기준으로 대칭이 되게 머리 위 틀을 얹으며, 틀이 있는 모든 행은 지지 기둥도 함께 얹습니다. 거리가 노선을 가로지르는 행에는 틀이 없습니다.

**건널목.** 거리는 노선을 곧장 가로지릅니다. 건널목에서는 노선이 거리를 가로질러 양옆으로 한 행씩 더 수평을 유지하고, 거리가 노선에 맞춰 경사지며, 그 반대는 결코 없고, 자기 경사로 그 높이까지 이어집니다. 포장은 표면을 유지하고 선로는 그 위를 한 블록 높이로 가로지르며, `villageRailTrackSeat`가 선로를 노반에 박도록 설정하면 면이 맞게 박히므로, 수레는 거리를 건너고 주민은 선로를 건넙니다. 노선 위로 6블록 이상 높이에 있는 거리 아래를 뚫고 지나는 노선은 아예 건널목이 되지 않습니다. 거리는 자기 경사를 유지하며 터널 위를 지나갑니다. 그 높이는 어떤 건널목, 우물, 철도가 고정하기 전에, 한 행에 최대 한 블록씩 오르도록 평탄해진 거리의 지면으로 읽습니다.

**문 앞 계단.** 구획의 모든 문 앞 계단은 지면이 꺼지는 곳에서는 지면으로 메우고, 물 위에 남은 돌 계단은 `villagePathVergeWaterBlock`으로 꾸밉니다.

**선로.** `villageRailBlock`이 비어 있으면 선로는 노선을 따라 돌린 바닐라 레일이며, `villageRailPowerRun`은 몇 행마다 레드스톤 블록 위에 켜진 전동 레일을 두어 수레가 노선 전체를 달리게 합니다. 노반에 박은 선로에는 전동 레일이 없습니다. 철 블록, 철창, 또는 다른 것을 원하는 팩은 대신 그것을 지정합니다. 원목처럼 축이 있는 블록은 노선을 따라 돌려 놓이고, 다른 블록은 그대로 놓입니다. 모든 철도, 지하철, 역, 하수도 블록은 대괄호 안에 상태를 가질 수 있으며, 가중치 혼합을 블록마다 추첨하는 설정은 위의 블록 혼합이 알려 줍니다.

#### 마을 지하철

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| 설정                            | 유형            | 기본값    | 설명                                                                                                                                                                                                                                                             |
| ------------------------------- | --------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | 정수, 0 이상    | `0`       | 도시가 파는 지하 철도 노선의 수. 0이면 파지 않고 아무것도 추첨하지 않으므로, 도시는 지하철이 없을 때와 정확히 같게 배치됩니다                                                                                                                                    |
| `villageSubwayDepth`            | 정수, 6 이상    | `24`      | 노반이 지표 아래 얼마나 깊이 있는지. 노선은 그 위의 지면으로부터 경사를 주므로 수평으로 달리는 대신 그 깊이에서 땅을 따릅니다                                                                                                                                    |
| `villageSubwaySpacing`          | 정수, 1 이상    | `64`      | 도시의 지하철 노선을 서로 얼마나 떨어뜨리는지                                                                                                                                                                                                                    |
| `villageSubwayDirection`        | 문자열          | `any`     | 지하철 노선이 달리는 방향: ew는 동서, ns는 남북, any는 도시마다 추첨                                                                                                                                                                                             |
| `villageSubwayWidth`            | 정수, 3 이상    | `3`       | 갓길을 제외한 노반의 너비                                                                                                                                                                                                                                        |
| `villageSubwayBlock`            | 블록            | 비어 있음 | 선로 블록. 비어 있으면 바닐라 레일을 깝니다                                                                                                                                                                                                                      |
| `villageSubwayTrackSeat`        | 문자열          | `auto`    | 선로를 노반 위에 놓을지, 노반에 박을지, 또는 `auto`로 블록이 정하게 할지                                                                                                                                                                                         |
| `villageSubwayBedBlock`         | 블록            | 비어 있음 | 노반을 이루는 블록. 비어 있으면 자갈을 씁니다                                                                                                                                                                                                                    |
| `villageSubwayTieBlock`         | 블록            | 비어 있음 | 노반을 가로질러 침목으로 까는 블록. 비어 있으면 판자를 씁니다                                                                                                                                                                                                    |
| `villageSubwayTieRun`           | 정수, 1 이상    | `2`       | 침목이 몇 블록 간격으로 놓이는지                                                                                                                                                                                                                                 |
| `villageSubwayTracks`           | 정수, 0 이상    | `0`       | 노반이 담는 평행한 선로의 수. 0은 너비가 허용하는 만큼 담습니다                                                                                                                                                                                                  |
| `villageSubwayTrackGap`         | 정수, 2 이상    | `2`       | 평행한 선로가 얼마나 떨어져 놓이는지                                                                                                                                                                                                                             |
| `villageSubwayShoulderBlock`    | 블록            | 비어 있음 | 노반 양옆의 블록. 비어 있으면 갓길을 두지 않습니다                                                                                                                                                                                                               |
| `villageSubwayShoulderWidth`    | 정수, 0 이상    | `1`       | 그 갓길의 너비                                                                                                                                                                                                                                                   |
| `villageSubwayPowerBlock`       | 블록            | 비어 있음 | 동력 선로 블록. 비어 있으면 바닐라 전동 레일을 씁니다                                                                                                                                                                                                            |
| `villageSubwayPowerBase`        | 블록            | 비어 있음 | 동력 선로를 구동하려고 그 아래에 두는 블록. 비어 있으면 레드스톤 블록을 씁니다                                                                                                                                                                                   |
| `villageSubwayPowerRun`         | 정수, 0 이상    | `0`       | 동력 선로가 몇 블록 간격으로 놓이는지. 0이면 깔지 않습니다                                                                                                                                                                                                       |
| `villageSubwayTunnelBlock`      | 문자열          | 비어 있음 | 굴을 두르는 블록: 양옆의 벽과 그 위의 지붕입니다. 비어 있으면 굴과 역을 두르지 않고 팝니다                                                                                                                                                                       |
| `villageSubwayTunnelLightBlock` | 블록            | 비어 있음 | 터널 지붕에 조명으로 박는 블록. 비어 있으면 조명을 달지 않습니다                                                                                                                                                                                                 |
| `villageSubwayTunnelLightRun`   | 정수, 1 이상    | `8`       | 그 조명이 몇 블록 간격으로 놓이는지. 월드 좌표에 맞춰져 조각끼리 일치합니다                                                                                                                                                                                      |
| `villageSubwayClimb`            | 정수, 1 이상    | `8`       | 노선이 한 블록 오르내리기 전에 몇 블록을 달리는지                                                                                                                                                                                                                |
| `villageSubwayTail`             | 정수, 0 이상    | `48`      | 노선이 멈추기 전에 도시 자체의 조각을 지나 얼마나 더 달리는지                                                                                                                                                                                                    |
| `villageSubwaySurfaces`         | 정수, 0에서 100 | `25`      | 지하철 노선이 한쪽 끝에서 지표로 올라와 그곳부터 일반 철도로 이어질 확률(백분율)로, 뒤쪽은 터널이고 앞쪽은 열린 선로입니다. 오르는 데는 블록당 villageSubwayClimb행이 들므로 깊은 노선은 올라오는 데 긴 구간을 씁니다. 0이면 모든 지하철을 전 구간 땅속에 둡니다 |

**지상으로 올라오기.** `villageSubwaySurfaces`는 노선이 끝에서 끝까지 땅속에 머무는 대신 한쪽 끝에서 지표로 올라와 그곳부터 일반 철도로 이어질 확률(백분율)입니다. 뒤쪽은 터널이고 앞쪽은 열린 선로입니다. 오르는 데는 `villageSubwayClimb`가 적용되어 그 행 수마다 한 블록이므로, `villageSubwayDepth` 깊이의 노선은 경사로만으로도 깊이에 오르는 비율을 곱한 만큼의 행을 쓰며 그 이름에 걸맞으려면 그 너머로 충분한 구간이 필요합니다. 둘을 다 둘 공간이 없는 노선은 그냥 땅속에 머뭅니다. 오르기는 노선이 아래를 지나는 거리의 먼 쪽 끝보다 가깝지 않은 곳에서 시작하므로, 도시의 거리를 뚫고 올라오지 않고 거리 너머에서 올라오며, 올라오는 구간에 서 있는 구획은 길을 비켜 줍니다. 역은 오르기가 정해진 뒤에 확정되고 경사로를 피합니다. `villageSubwayTunnelBlock`이 비어 있으면 굴, 역, 계단은 두르지 않고 팝니다.

#### 지하철역

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| 설정                         | 유형         | 기본값                 | 설명                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------- | ------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayStationLength` | 정수, 0 이상 | `0`                    | 역 공간의 길이(블록 수)이며, 노선이 우물에서 가장 가까이 지나는 행을 중심으로 합니다. 0이면 역을 전혀 만들지 않습니다                                                                                                                                                                                                                                                    |
| `villageSubwayStationRun`    | 정수, 0 이상 | `0`                    | 도시의 첫 우물에서 가장 가까운 역 다음에, 노선을 따라 다음 역들이 몇 블록 간격으로 놓이는지입니다. 0이면 우물 옆의 역 하나만 만듭니다                                                                                                                                                                                                                                    |
| `villageSubwayPlatformWidth` | 정수, 0 이상 | `3`                    | 승강장을 만들기 위해 노반 양쪽으로 공간을 얼마나 넓게 파내는지입니다                                                                                                                                                                                                                                                                                                     |
| `villageSubwayPlatformBlock` | 블록         | 비어 있음              | 승강장 바닥에 까는 블록입니다. 비어 있으면 터널 내벽으로 바닥을 깝니다                                                                                                                                                                                                                                                                                                   |
| `villageSubwayRailingBlock`  | 블록         | `minecraft:iron_bars`  | 역 계단이 거리로 열리는 입구 둘레에 두르는 블록으로, 아무도 우물로 걸어 들어가지 않게 합니다. 비어 있으면 입구에 난간을 두르지 않습니다                                                                                                                                                                                                                                  |
| `villageSubwayBenchBlock`    | 블록         | `minecraft:oak_stairs` | 역 승강장과 계단 입구 옆에 놓는 벤치의 좌석입니다. 계단 블록은 노선의 반대쪽을 향하도록 돌려 놓아 벤치처럼 보이며, 어떤 블록이든 쓸 수 있습니다. 비어 있으면 벤치를 만들지 않습니다                                                                                                                                                                                      |
| `villageSubwayBenchEndBlock` | 블록         | `minecraft:oak_log`    | 역 벤치의 양쪽 끝에 놓는 팔걸이입니다. 비어 있으면 좌석의 양쪽 끝이 그대로 드러납니다                                                                                                                                                                                                                                                                                    |
| `villageSubwayBenchLength`   | 정수, 0~32   | `5`                    | 팔걸이를 포함한 역 벤치의 길이입니다. `0`이면 벤치를 만들지 않습니다                                                                                                                                                                                                                                                                                                     |
| `villageSubwayStation`       | 문자열       | 비어 있음              | 역으로 쓸 팩의 structures 폴더의 구조물로, 수직 통로, 계단, 거리에서 들어오는 길이 여기에 담깁니다. 월드에서 직접 짓고 구조물 블록으로 저장한 뒤 그 파일을 팩에 복사하세요. 단단한 칸은 그대로 놓이고 공기 칸은 파내므로, 모양이 설명이 아니라 지은 그대로가 됩니다. 비어 있으면 역을 전혀 만들지 않고, 불러올 수 없는 이름은 오류를 한 번 기록하고 역을 만들지 않습니다 |
| `villageSubwayStationFoot`   | 정수, 0~64   | `4`                    | 반복되는 부분 앞에 한 번만 까는, 역 구조물 아래쪽의 계층 수입니다. 바닥과 승강장으로 나가는 출입구가 여기에 있습니다                                                                                                                                                                                                                                                     |
| `villageSubwayStationRepeat` | 정수, 0~64   | `12`                   | 역 구조물에서 반복되는 계층 수로, 하나의 구조물이 어떤 깊이에도 맞도록 수직 통로는 이 띠를 통째로 복사한 만큼 늘어나고 남는 길이는 복도가 흡수합니다. 계단이 정확히 한 바퀴를 돌아야 하며, 그렇지 않으면 계단이 이어지지 않습니다. `0`이면 구조물을 늘리지 않습니다                                                                                                      |

**역.** 지하철 노선에 역이 생기려면 `villageSubwayStation`이 불러올 수 있는 구조물을 지정해야 합니다. 비어 있으면 역 공간도, 계단도, 들어오는 길도 없고, 불러올 수 없는 이름은 오류를 한 번 기록하고 역을 만들지 않습니다. 구조물을 지정하면 `villageSubwayStationLength`와 `villageSubwayPlatformWidth`가 설정되어 있는 한 노선에는 도시의 첫 우물이 있는 행에 역이 생기고, 그 뒤로 `villageSubwayStationRun`블록마다 역이 더 생깁니다. 각 역은 양쪽으로 최대 48블록까지 움직이며 구조물을 놓을 자리를 찾는데, 그 자리는 노선을 따라 그 자리의 길이 전체에 걸쳐 이어지는 거리 옆이어야 하고, 모든 거리, 우물, 광장에서 벗어나 있어야 하며, 이미 확보된 역에서 역의 길이에 7블록을 더한 만큼 이상 떨어져 있어야 합니다. 그 자리에 서 있는 구획은 자리를 내어 주고, 그런 자리가 없는 역은 빠집니다. 역이 없는 노선은 공간을 열지 않으므로, 들어갈 길이 없는 공간이 생기는 일은 없습니다. 역 공간은 길이 방향으로 수평을 유지합니다. 노반을 `villageSubwayPlatformWidth`만큼 양쪽으로 파내고, 바닥은 `villageSubwayPlatformBlock`으로 깔며, 벽과 지붕은 터널 내벽으로 두르고, 터널 자체의 `villageSubwayTunnelLightBlock`과 `villageSubwayTunnelLightRun`으로 불을 밝히며, 구멍 양쪽 끝은 가로질러 막습니다. 승강장에서 복도가 역 구조물까지 이어지고, 구조물은 도로 밑이 아니라 도로 옆에서 거리로 올라갑니다. 구조물이 올라오는 높이는 8블록 이내에서 가장 가까운 거리의 지면 높이(그 위에 올린 상판이나 경사로가 아니라 그 거리가 땅에서 유지하는 높이)이고, 거리가 없으면 땅의 높이입니다. 도시를 지을 때 이 높이가 승강장보다 3블록 미만으로만 높은 경우, 구조물을 늘려도 올라갈 수 없는 경우, 승강장까지의 복도가 32블록을 넘는 경우에는 그 역을 빼며, 이유는 로그에 남습니다. 그 거리와 구조물 사이의 땅은 같은 높이로 맞추어, 꺼진 곳은 메우고 머리 위는 비우므로 역에는 도로에서 걸어 들어갑니다. `villageSubwayBenchBlock`으로 만든, `villageSubwayBenchEndBlock` 팔걸이가 달린 `villageSubwayBenchLength` 길이의 벤치가 승강장에 놓입니다.

**역을 직접 짓기.** `villageSubwayStation`은 역으로 쓸 구조물 파일을 지정하며, 이것이 팩에 설정으로 설명한 모양이 아니라 누군가 직접 지은 모양을 담아 배포하는 방법입니다. 월드에서 짓고, 구조물 블록으로 저장한 뒤(역 전체와 그 안의 공기가 들어가는 크기로 하고 ‘개체 포함’을 켭니다), 월드의 `generated/<namespace>/structures/` 폴더에 있는 파일을 팩의 `<namespace>/structures/` 폴더로 복사해 팩과 함께 두세요. 역이 트인 곳에는 구조물 공허 공간이 아니라 공기를 사용하세요. 블록은 지은 그대로 놓이고, 스펀지 칸은 터널 내벽이 되며, 공기 칸은 파내고, 그 안에 서 있던 것(광산 수레나 갑옷 거치대)도 함께 따라옵니다. 역이 들어설 자리의 모서리를 기준으로 놓입니다. 구조물의 가운데 부분이 반복되므로 하나의 구조물이 어떤 깊이에도 맞습니다. 바닥과 승강장으로 가는 출입구를 담은 `villageSubwayStationFoot` 계층이 맨 아래에 한 번 깔리고, 그 위에 다음 `villageSubwayStationRepeat` 계층이 구조물이 거리에 닿을 때까지 통째로 복사되어 쌓입니다. 이 띠는 계단이 정확히 한 바퀴를 돌아야 하며, 그렇지 않으면 두 복사본이 이어지는 곳에서 계단이 만나지 않습니다. 높이가 2블록인 복도가 출입구에서 승강장까지 내려가며, 낙차가 길어 곧게 갈 수 없는 곳에서는 공간을 따라 되돌아 꺾입니다. 구조물 머리 위의 땅은 8블록 높이까지 비워지고, 거리 높이의 입구에는 `villageSubwayRailingBlock` 난간이 둘리며, 그 옆에 벤치가 놓입니다. 불러올 수 없는 구조물은 어디에도 역을 만들지 않고 오류를 한 번 기록하며, 구조물이 거리까지 올라올 수 없는 역은 도시를 계획할 때 공간 없이 빠지고 이유가 기록됩니다. 구조물은 거리로 나가는 자체 입구를 포함합니다.

#### 철도 연결

*마을과 도시*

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
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| 설정                           | 유형         | 기본값    | 설명                                                                                                                                                                                                                      |
| ------------------------------ | ------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false   | `false`   | `true`: 이음매를 사이에 두고 첫 노선이 서로 마주 보는 이웃 도시를 연결합니다. `villageRailLines`가 필요하며, 지상 노선이 없는 팩에서는 `villageSubwayLines`가 필요합니다. `false`: 이음매를 건너는 연결을 만들지 않습니다 |
| `villageRailLinkLeast`         | 정수, 0 이상 | `128`     | 깔리는 연결의 최소 길이이며, 지선과 간선과 지선을 합친 블록 수입니다                                                                                                                                                      |
| `villageRailLinkMost`          | 정수, 0 이상 | `1024`    | 깔리는 연결의 최대 길이이며, 지선과 간선과 지선을 합친 블록 수입니다                                                                                                                                                      |
| `villageRailLinkBridgeMost`    | 정수, 0 이상 | `96`      | 연결에 필요할 수 있는 다리의 최대 길이입니다. 이보다 넓은 물이나 깊은 낙차를 건너는 연결은 깔지 않습니다                                                                                                                  |
| `villageRailLinkTunnelMost`    | 정수, 0 이상 | `192`     | `villageRailTunnelBlock`이 터널을 뚫는 곳에서 연결에 필요할 수 있는 터널의 최대 길이입니다. 이보다 멀리 뚫어야 하는 연결은 깔지 않습니다                                                                                  |
| `villageRailLinkStation`       | 문자열       | `both`    | 간선 바로 앞 각 지선에 두는 역입니다. `both`는 노선 양쪽에 승강장을 하나씩, `one`은 간선에 들어오는 열차 기준 왼쪽에 승강장 하나를 놓고, `none`은 만들지 않습니다                                                         |
| `villageRailLinkStationLength` | 정수, 0 이상 | `16`      | 역 승강장의 길이(행 수)입니다. `0`이면 역을 만들지 않습니다                                                                                                                                                               |
| `villageRailLinkPlatformWidth` | 정수, 0 이상 | `3`       | 각 승강장의 너비(블록 수)입니다                                                                                                                                                                                           |
| `villageRailLinkPlatformBlock` | 블록         | 비어 있음 | 승강장을 짓는 블록입니다. 비어 있으면 석재 벽돌을 씁니다                                                                                                                                                                  |

**연결이란.** 철도 연결은 이웃 도시를 하나의 네트워크로 잇습니다. 도시는 도시 격자(`villageCitySpacing`)의 칸마다 하나씩 세워지며, 연결은 두 칸 사이의 이음매를 따라 놓입니다. 각 도시의 첫 노선은 끝을 지나 지선으로 이어져 이음매까지 곧게 뻗고, 이음매를 따라 직각으로 깔린 간선과 만납니다. 간선은 한 지선에서 다른 지선까지만 이어지고 어느 쪽도 넘어가지 않습니다. `villageRailLines`가 필요하며, 지상 노선이 없는 팩에서는 `villageSubwayLines`가 필요하고, 기본값은 `false`입니다.

**연결되는 도시.** 두 도시는 이웃한 칸에 서 있고, 첫 노선이 둘 사이의 이음매를 가로지르는 축으로 달리며, 우물에서 우물까지 선로를 따라 잰 연결 전체의 길이가 `villageRailLinkLeast`와 `villageRailLinkMost` 블록 사이일 때만 연결됩니다. 결정의 모든 부분은 시드와 두 도시의 위치에서 계산되므로, 어느 도시나 청크가 먼저 만들어지든 결과가 같습니다. 통째로 지을 수 없는 연결은 반만 짓는 일 없이 아예 깔지 않습니다. 설정이 허용하는 것보다 긴 다리나 터널이 필요한 경우, 월드 경계를 넘어가는 경우, 삼림 대저택에 부딪히는 경우, 두 도시가 `structureSeparation`이 허용하는 것보다 가까워지는 경우, 접합부가 칸의 모서리에 너무 가까워지는 경우가 그렇습니다. 간선은 실제로 세워진 도시 쪽으로만 깔립니다. `structureMost` 같은 상한이 이웃을 막거나 이웃이 너무 작게 자라 유지되지 못하면, 간선의 어느 쪽 절반도, 도시 자체의 끝을 지나는 지선도 지어지지 않습니다. 고정된 도시도 칸마다 하나씩 같은 방식으로 연결되며, 고정 도시가 둘인 칸은 어느 쪽도 연결되지 않습니다. 다른 도시는 서로 피하는 것과 같은 방식으로, 자라면서 연결의 지선과 간선을 피합니다.

**경사.** 지선과 간선은 철도 노선이며, 위에서 설명한 `villageRailClimb`와 구름다리 및 터널 설정으로 도시 노선과 똑같이 경사를 맞추고, 다리를 놓고, 터널을 뚫고, 교차시킵니다. 지선이 간선과 만나는 곳은 둘 다 평평하며, 그 옆의 역도 마찬가지입니다.

**접합부.** 지선은 간선의 가까운 선로에만 합류합니다. 그 선로는 지선 가운데가 만나는 곳에서 끊기고, 지선의 왼쪽 선로는 왼쪽으로 휘어 들어가고 오른쪽 선로는 오른쪽으로 휘어 들어가며, 먼 쪽 선로는 곧게 지나갑니다. 선로가 둘이고 간선이 위에 놓이며 지선이 아래에서 올라오는 경우입니다.

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x`는 노반이고 `o`는 선로입니다. 두 지선이 서로 몇 블록 안에서 도착하게 되면 두 번째 도시의 첫 노선이 첫 번째에 맞춰 옆으로 옮겨 가고, 둘은 교차로에서 만납니다. 각 지선은 위와 똑같이 자기 쪽 가까운 선로로만 합류하고, 간선의 두 선로는 모두 지선 가운데에서 끊기며, 어떤 선로도 다른 선로를 가로지르지 않습니다.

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

**지하철.** 지하철 노선만 있는 팩에서는 연결이 도시의 첫 지하철 노선을 따라갑니다. 노선은 간선을 향해 땅 밖으로 올라오는데, 경사로의 길이는 `villageSubwayDepth`에 `villageSubwayClimb`를 곱한 만큼의 행이며, 지표에서 역과 접합부에 닿습니다. 이런 도시는 한쪽, 즉 연결이 더 짧은 쪽으로만 연결되고, 간선은 `villageRail` 설정으로 짓는 지상 철도입니다. 지선에 그 경사로와 역을 둘 공간이 없는 곳에서는 간선이 대신 지하철로 내려갑니다. 지선과 간선 모두 연결 전체가 `villageSubwayDepth`의 지하에 머물고, `villageSubway` 설정으로 지어지며, 역 없이 같은 접합부에서 만납니다.

#### 마을 장식

*마을과 도시*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| 설정                  | 유형       | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ---------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageDecor`        | 목록       | 비어 있음 | 도시 거리를 따라 흩뿌리는 장식으로, 팩의 월드젠을 가리키는 name=weight 쌍입니다(예: mypack:street_flowers=2). 이름 empty는 비워 두는 자리의 비율이며, name=weight 형식이 아닌 항목은 제외됩니다. 거리 양쪽 가장자리를 villageDecorSpacing블록마다(기본 세 블록) 목록을 굴려 결정하며, 높이에 관계없이 그곳의 지면에 놓이지만 터널 안, 구획 아래, 광장, 문에서 2블록 이내에는 놓이지 않습니다. 비어 있으면 아무것도 흩뿌리지 않습니다 |
| `villageDecorSpacing` | 정수, 1~16 | `3`       | 거리 양쪽을 따라 놓이는 장식 자리 사이의 간격(블록)입니다. 1에서 16 사이로 제한됩니다. 간격보다 넓은 템플릿은 이웃과 겹칠 수 있습니다                                                                                                                                                                                                                                                                                                |

### 구조물

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures`가 이 그룹을 정합니다. 꺼 둘 바닐라 구조물, 그 간격, 분리 거리, 스폰 거리, 생물 군계, 스폰, 고정 위치, 지형 적응이 포함됩니다.

| 설정                            | 유형                                           | 기본값                                                                   | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | 목록                                           | 비어 있음                                                                | 바닐라 구조물이 얼마나 멀리 떨어져 시드되는지를 청크 단위로, structure=chunks 항목으로 적습니다. 1.12.2 이름인 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities, villages나 pillager_outposts 같은 구조물 세트 id를 쓸 수 있습니다. mineshafts는 그 수만큼의 청크에 하나이고, strongholds는 고리 사이의 거리입니다. 네더 요새는 자체 격자를 유지하며 netherbridges 간격이 여기에 미치지 않습니다                                                                                                                                                                                                                                            |
| `structureSeparation`           | 목록                                           | 비어 있음                                                                | 같은 구조물 두 개가 가질 수 있는 최소 거리를 청크 단위로, structure=chunks 항목으로 적습니다. strongholds는 고리의 퍼짐입니다. temples, mineshafts, netherbridges는 자체 분리 거리를 유지하며 여기에 미치지 않습니다. monuments는 분리 거리가 간격만큼 크면 간격보다 1 작게 낮추고, 이는 로그에 남습니다                                                                                                                                                                                                                                                                                                                                                                   |
| `structureMost`                 | 목록                                           | 비어 있음                                                                | 한 차원이 가질 수 있는 마을의 최대 수를 villages=count 형식으로 적습니다(예: villages=100). 다른 구조물에는 상한이 없습니다. 그만큼 세워지면 어떤 청크도 더는 세우지 않으며, structureAt로 고정한 청크는 예외입니다. 0이거나 항목이 없으면 상한이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureSpawners`             | `structure=entity`의 목록                      | 비어 있음                                                                | 바닐라 구조물 안의 몬스터 생성기가 스폰하는 것으로, 쉼표로 구분하면 몬스터 생성기마다 무작위로 하나를 고릅니다. 몬스터 생성기를 놓는 것은 던전, 폐광, 네더 요새, 요새의 네 가지입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `structureMinDistanceFromSpawn` | 목록                                           | 비어 있음                                                                | 구조물이 월드 스폰에서 얼마나 멀리 떨어져 시작하는지를 블록 단위로, structure=blocks 항목으로 적습니다. 월드의 스폰 지점에서 재며, 새 월드가 아직 스폰을 정하는 중이면 팩의 worldSpawn이 설정되어 있을 때는 그 지점에서, 아니면 월드 원점에서 잽니다                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureBiomes`               | 목록                                           | 비어 있음                                                                | 구조물이 생성될 수 있는 곳을 structure=biome,biome 항목으로 적으며, 생물 군계 id, 자작나무 숲처럼 게임이 보여 주는 이름, desert 같은 바닐라 이름, SANDY 같은 생물 군계 유형을 쓸 수 있습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureBiomesAreBlacklist`   | `structure=true` 또는 `structure=false`의 목록 | 비어 있음                                                                | 각 구조물의 생물 군계 목록이 어느 방향인지입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureSpawns`               | 목록                                           | 비어 있음                                                                | 생물 군계가 무엇이라 하든 구조물이 스폰하는 몹을 structure=namespace:entity:weight:least:most 항목으로, 쉼표로 구분해 적습니다. 이 목록은 몹의 종류에 관계없이 구조물 자체의 몹 목록을 통째로 대체하며, =뒤가 비어 있으면 아무것도 스폰하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureAt`                   | `structure=x,z`의 목록                         | 비어 있음                                                                | 구조물을 정확한 위치에 고정합니다. [정확한 위치의 구조물](07-generating-the-world.md#정확한-위치의-구조물)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureAdaptation`           | 목록                                           | mansions는 `beard_thin`이고, 다른 모든 구조물은 바닐라 적응을 유지합니다 | 지형이 구조물에 적응하는 방식을 structure=mode 항목으로 적으며, 모드는 none, bury, beard_thin, beard_box, encapsulate입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `terrainAdaptation`             | 불리언                                         | `false`                                                                  | `true`: RDPL 자체의 도시 거리를 깔되 모든 움푹한 곳 위에 기둥으로 세우지 않고 지형에 맞추어 앉히며, villagePath와 villageRail 옵션도 함께 읽습니다. 지형이 바뀌므로 `true`로 만든 월드는 `false`로 만든 월드와 다릅니다. 도시는 villageCitySpacing이 정하는 대로 시드되며, 0이면 하나도 없습니다. `false`: RDPL은 자체 도시 거리를 깔지 않습니다                                                                                                                                                                                                                                                                                                                           |
| `villagePieces`                 | 목록                                           | 비어 있음                                                                | 여기에 이름을 적은 마을 구획으로, 한 줄에 하나씩 villages 파일의 전체 id(예: mypack:smithy), 그 이름만, 또는 템플릿 구획이 짓는 구조물의 이름으로 적습니다. `villagePiecesAreBlacklist`가 `true`이면 여기에 적은 구조물은 게임이 불러오는 어느 곳에서든 비워지며, minecraft:village/plains/houses/plains_small_house_1처럼 게임 자체의 마을 집도 포함됩니다                                                                                                                                                                                                                                                                                                                |
| `villagePiecesAreBlacklist`     | 불리언                                         | `true`                                                                   | `true`이면 villagePieces의 구획이 막힙니다. `false`이면 그 구획만 지어집니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villageBlocks`                 | 목록                                           | 비어 있음                                                                | 마을 구획을 짓는 블록을 original=replacement 쌍으로 적습니다(예: minecraft:cobblestone=mypack:ruby_brick). 양쪽 모두 대괄호로 상태를 붙일 수 있으며, 원본은 그 상태와 정확히 일치해야 합니다. 쌍에는 100 중 확률을 덧붙일 수 있고(minecraft:cobblestone=minecraft:mossy_cobblestone,20), 블록이 놓이는 자리에서 월드 시드로 계산합니다. at=block은 그 블록이 서 있는 곳에만, under=block은 그 위에서만 적용합니다. 확률이나 조건이 없는 쌍이 먼저 적용되므로 조건이 있는 쌍이 그 결과를 풍화시킬 수 있습니다. 도시가 짓는 농장과 게임 자체의 마을 집에 적용되며, 거리, 우물, 가로등, 템플릿 구획의 구조물에는 적용되지 않습니다. 비어 있으면 모든 블록이 놓인 그대로입니다 |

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
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning`이 이 그룹을 정합니다. 몹 스폰 상한, 적대적 몹 스폰 비율, 빛 상한이 포함됩니다.

| 설정                          | 유형                  | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------- | --------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | 소수, 0.0~4.0         | `1.0`     | 낮 지표에서 적대적 몹 스폰에 곱하는 배율로 `1.0`이 바닐라이므로, 동굴은 건드리지 않고 낮 지표 스폰만 끌 수 있습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `surfaceNightMonsterRate`     | 소수, 0.0~4.0         | `1.0`     | 밤의 지표에 대한 같은 값입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `undergroundDayMonsterRate`   | 소수, 0.0~4.0         | `1.0`     | 낮의 지하에 대한 같은 값입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `undergroundNightMonsterRate` | 소수, 0.0~4.0         | `1.0`     | 밤의 지하에 대한 같은 값입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `monsterCap`                  | 정수, -1~1000         | `-1`      | 한 번에 로드될 수 있는 적대적 몹의 수입니다. 바닐라는 70이며, `-1`이면 그대로 둡니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creatureCap`                 | 정수, -1~1000         | `-1`      | 수동적인 동물에 대한 같은 값입니다. 바닐라는 10입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ambientCap`                  | 정수, -1~1000         | `-1`      | 박쥐 등에 대한 같은 값입니다. 바닐라는 15입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `waterCreatureCap`            | 정수, -1~1000         | `-1`      | 오징어에 대한 같은 값입니다. 바닐라는 5입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `monsterSpawnLight`           | 정수, -1~15           | `-1`      | 바닐라 검사에 더해, 적대적 몹이 여전히 스폰할 수 있는 가장 밝은 블록 빛 수준입니다. -1이면 바닐라 규칙만 따릅니다. 몬스터 생성기에는 영향이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `skyAnimals`                  | 불리언                | `true`    | `true`: 바닐라 지형 위의 하늘 땅, 특히 하늘섬에 몬스터가 아닌 몹이 자연 스폰합니다. `false`: 동물, 박쥐, 그 밖의 몬스터가 아닌 모든 몹은 아래 지면에 머뭅니다. 몬스터 생성기에는 영향이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `threatItems`                 | 목록                  | 비어 있음 | 플레이어의 위협 수준을 올리는 아이템을 item=level,count 항목으로 적고, 끝에 ,each 또는 ,batch를 덧붙일 수 있습니다(예: minecraft:diamond_sword=5,1 또는 minecraft:diamond=1,16,batch). 기본값인 each는 들고 있는 하나마다 수준을 더하되 count개까지만 세고, batch는 count개를 들 때마다 수준을 한 번 더합니다. 아이템 묶음 크기를 넘는 count는 묶음 크기로 잘립니다. 아이템을 든 로드된 모든 엔티티가 운반자가 됩니다. 플레이어의 메인 인벤토리, 갑옷, 보조 손, 떨어진 아이템 묶음, 짐 노새나 상자 광산 수레처럼 아이템 인벤토리가 있는 것, 다른 몹이 든 아이템과 갑옷이 그렇습니다. 비어 있으면 위협 수준이 꺼집니다. |
| `threatLevels`                | 목록                  | 비어 있음 | 각 구간에 진입하는 점수로 오름차순이므로, `10, 25, 50`이면 세 구간이 됩니다. 비어 있으면 위협 수준이 꺼집니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `threatMost`                  | 정수, -1~100000       | `-1`      | 점수의 상한입니다. `-1`이면 상한이 없습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatSpawnRate`             | 소수, 0.0~8.0         | `1.0`     | 최상위 구간의 운반자로부터 128블록 이내에서 적대적 몹 스폰에 다른 비율과 별개로 곱하며, 낮은 구간은 그에 비례한 몫을 받습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `threatNotice`                | 소수, 0.0~64.0        | `0.0`     | 바닐라 몹을 포함한 적대적 몹이 최상위 구간의 운반자를 몇 블록 더 멀리서 보는지이며, 이것도 낮은 구간에 나누어집니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `threatSays`                  | `band=message`의 목록 | 비어 있음 | 플레이어 본인의 구간이 바뀔 때 노란색으로 표시되는 문구로, 구간 `0`은 첫 구간 아래로 내려갈 때의 문구입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

### 기반암

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock`이 이 그룹을 정합니다. 평평한 기반암과 그 차원 및 생물 군계 목록입니다.

| 설정                                | 유형                     | 기본값                                                                                   | 설명                                                                                                                                                                                                                    |
| ----------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | 불리언                   | `false`                                                                                  | `true`: 월드 바닥의 울퉁불퉁한 기반암을 평평한 계층으로 바꿉니다. `flatBedrockRetrogen`이 `true`가 아니면 새 청크에만 적용됩니다. `false`: 기반암을 울퉁불퉁한 채로 둡니다                                              |
| `flatBedrockDimensions`             | 목록                     | `["minecraft:overworld"]`                                                                | 평탄화할 차원을 id로 적습니다. 비어 있으면 모든 차원입니다. 다른 모드가 차원 파일로 정의한 차원도 id로 작동하며, 코드로 만든 차원은 경고를 기록하고 그대로 둡니다                                                       |
| `flatBedrockDimensionsAreBlacklist` | 불리언                   | `false`                                                                                  | `true`이면 목록에 있는 차원은 평탄화에서 제외됩니다. `false`이면 목록에 있는 차원에만 적용됩니다                                                                                                                        |
| `bedrockLayers`                     | 정수, 1~5                | `1`                                                                                      | 남겨 둘 기반암 계층의 수                                                                                                                                                                                                |
| `flatBedrockBiomes`                 | 생물 군계 이름의 목록    | 비어 있음                                                                                | 평탄화할 생물 군계로, 친숙한 이름이나 레지스트리 이름으로 적습니다. 비어 있으면 모든 생물 군계입니다                                                                                                                    |
| `flatBedrockBiomesAreBlacklist`     | 불리언                   | `false`                                                                                  | `true`이면 목록에 있는 생물 군계는 평탄화에서 제외됩니다. `false`이면 목록에 있는 생물 군계에만 적용됩니다                                                                                                              |
| `flatBedrockRoof`                   | 불리언                   | `false`                                                                                  | `true`이면 네더 천장처럼 차원에 기반암 천장이 있는 경우 그 천장도 평평하게 만듭니다. `false`이면 기반암 천장은 울퉁불퉁한 채로 남습니다                                                                                 |
| `flatBedrockFiller`                 | 블록                     | 비어 있음                                                                                | 제거된 기반암을 대신하는 블록입니다. 비어 있으면 차원별로 돌, 네더랙, 엔드 돌을 고릅니다                                                                                                                                |
| `flatBedrockFillers`                | `dimension=block`의 목록 | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | 차원별 채움 블록으로, 이름을 적은 차원에서는 `flatBedrockFiller`보다 우선합니다                                                                                                                                         |
| `flatBedrockBiomeTypes`             | 목록                     | 비어 있음                                                                                | flatBedrockBiomes와 함께 기반암을 평탄화할 생물 군계 유형으로, minecraft:is_ocean 같은 생물 군계 태그나 OCEAN 같은 1.12.2 유형 이름으로 적습니다. flatBedrockBiomesAreBlacklist도 여기에 적용됩니다                     |
| `flatBedrockRetrogen`               | 불리언                   | `false`                                                                                  | `true`: 이미 존재하는 청크의 기반암도 평평하게 만듭니다. 청크마다 한 번만 처리하고 그 사실을 기억하며, 되돌릴 수 없습니다. 원래 패턴은 어디에도 기록되지 않습니다. `false`: 이미 존재하는 청크는 기반암을 그대로 둡니다 |
| `flatBedrockRetrogenKey`            | 문자열                   | `0000`                                                                                   | 값을 바꾸면 모든 청크가 다시 기반암 평탄화 대상이 됩니다                                                                                                                                                                |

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

`control.entities`가 이 그룹을 정합니다. 모든 플레이어에게서 먼 엔티티의 느려진 속도입니다.

| 설정                  | 유형          | 기본값                    | 설명                                                                                                                                                                                                                                                                                                                     |
| --------------------- | ------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `slowDistantEntities` | 불리언        | `true`                    | `true`: 모든 플레이어에게서 먼 엔티티를 덜 자주 틱합니다. 틱을 받지 못하는 것은 없으며, 더 느린 속도로 틱될 뿐입니다. `false`: 모든 엔티티가 전 속도로 틱합니다                                                                                                                                                          |
| `slowedKinds`         | 목록          | `["items", "experience"]` | 틱을 덜 받는 종류입니다. items, experience, projectiles가 있으며, projectiles는 화살, 삼지창, 던진 눈덩이, 달걀, 물약, 경험치 병, 엔더 진주, 라마의 침입니다. 스스로 판단하는 것은 여기에 적지 않아도 항상 대신 느려지며, 다음에 할 일을 덜 자주 고를 뿐 매 틱 움직이는 것은 그대로입니다. 기계는 절대 느려지지 않습니다 |
| `slowDistance`        | 정수, 64~4096 | `192`                     | 가장 가까운 플레이어에게서 몇 블록 떨어지면 청크가 느려지는지입니다. 게임은 64블록 너머의 대부분의 엔티티를 플레이어에게 알리지 않으므로, 그보다 작은 값은 의미가 없습니다                                                                                                                                               |
| `slowRate`            | 정수, 1~20    | `4`                       | 느려진 청크는 이 수만큼의 틱마다 한 틱을 받습니다. 1이면 전혀 느려지지 않고, 20이면 초당 한 번입니다                                                                                                                                                                                                                     |
| `neverSlowed`         | 목록          | 비어 있음                 | 얼마나 멀리 있든 그대로 두는 엔티티로, namespace:name으로 적습니다                                                                                                                                                                                                                                                       |
| `slowRecheck`         | 정수, 1~100   | `20`                      | 가장 가까운 플레이어까지의 거리를 다시 계산하는 주기(틱)입니다. 모든 플레이어가 각자 기준으로 계산되므로, 멀리 혼자 있는 사람도 자기 주변의 조용한 공간을 갖습니다                                                                                                                                                       |

### 땅, 보류, 모드가 알리는 내용

*그룹별 역할*

`control.chunks`가 이 그룹을 정합니다. 스폰 청크 반경, 사전 생성, Retrogen과 초기화, 환영 문구, 알림 카드, 게임의 토스트입니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| 설정                          | 유형            | 기본값                                   | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------- | --------------- | ---------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | 불리언          | `false`                                  | `true`: `"retrogen": true`인 월드젠 항목에 대해 이미 존재하는 청크를 따라잡게 합니다. `false`: 이미 존재하는 청크는 그대로 둡니다. 청크는 어느 쪽이든 생성될 때 표시되므로, 나중에 `true`로 바꾸면 팩보다 오래된 청크만 건드립니다                                                                                                                                                                                                                                                                                          |
| `adoptExistingChunks`         | 불리언          | `false`                                  | `true`: 이미 존재하는 청크를 이 팩이 생성한 것처럼 취급해, Retrogen 대상으로 남겨 두지 않고 표시합니다. 같은 광석을 이미 생성하던 모드를 교체할 때는 `true`로 두면 Retrogen이 그것을 두 배로 만들지 않습니다. 나중에 추가된 월드젠 항목은 여전히 그 청크에 Retrogen으로 생성됩니다. `false`: 이미 존재하는 청크는 Retrogen 대상으로 남겨 둡니다                                                                                                                                                                             |
| `saysCard`                    | 불리언          | `false`                                  | `true`: 이 모드가 하는 말, 즉 환영 문구, 도중에 접속한 플레이어가 받는 땅 생성 안내, 실행의 마지막(진행 상황은 계속 액션바에 표시됨), 위협 문구를 채팅 대신 오른쪽 아래 모서리의 카드로 보여 줍니다. 카드는 미끄러져 들어와 8초 동안 머문 뒤 사라지며, 화면이 열려 있어도 그 위에 표시됩니다. `false`: 그 문구들은 채팅으로 보여 줍니다                                                                                                                                                                                     |
| `saysIcon`                    | 문자열          | 비어 있음                                | 카드에 그리는 아이템입니다(예: minecraft:compass). 비어 있으면 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `saysColor`                   | 문자열          | 비어 있음                                | 카드의 배경색을 16진수로 적습니다(예: 1E2630). 비어 있으면 어두운 슬레이트색을 씁니다                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `saysImage`                   | 문자열          | 비어 있음                                | 팩의 클라이언트 에셋에 있는 PNG를 카드 배경으로 늘려 그리며(예: rubyworld:textures/gui/card.png), 색상 위에 그립니다. 비어 있으면 그리지 않습니다                                                                                                                                                                                                                                                                                                                                                                           |
| `saysBackground`              | 불리언          | `true`                                   | `true`: 카드의 패널, 테두리, 색상 줄무늬와 환영 문구 및 보류 안내 뒤의 어두운 배경을 그립니다. `false`: 그림자가 있는 글자만 남고, saysImage가 설정되어 있으면 그것도 남습니다                                                                                                                                                                                                                                                                                                                                              |
| `saysFont`                    | 문자열          | 비어 있음                                | 카드 글자의 글꼴로, namespace:name으로 적습니다(예: 팩의 assets/rubyworld/font/runes.json이면 rubyworld:runes). 비어 있으면 RDPL 글꼴을 씁니다                                                                                                                                                                                                                                                                                                                                                                              |
| `toasts`                      | 불리언          | `false`                                  | `true`이면 발전 과제, 해금한 레시피, 튜토리얼 힌트, 시스템 알림에 대해 오른쪽 위 모서리에 뜨는 게임의 토스트를 다른 모드의 토스트까지 포함해 표시합니다. `false`이면 하나도 표시하지 않습니다. 다음에 접속하는 월드나 서버부터 적용됩니다. 월드 템플릿이 대신 표시할 종류를 나열할 수 있습니다                                                                                                                                                                                                                              |
| `hiddenToasts`                | 목록            | `["unsecure_server_warning"]`            | `toasts`가 그 종류를 표시하더라도 절대 나타나지 않는 토스트입니다. 시스템 토스트는 소문자 id로, 그 밖의 토스트는 모드 토스트를 포함해 전체 클래스 이름으로 적습니다. 서버의 목록은 각 플레이어가 접속할 때 전달되며, `unsecure_server_warning`은 그 목록이 도착하기 전에 나타나므로 그 토스트는 각 플레이어가 가진 목록이 결정합니다. 다음에 접속하는 월드나 서버부터 적용됩니다. 월드 템플릿은 같은 목록을 `hiddenToasts`로 설정합니다                                                                                     |
| `pregenOnNewWorld`            | 정수, 0~8192    | `0`                                      | 새 월드에서 아무도 플레이하기 전에 스폰 주변 몇 청크까지 땅을 만들어 두는지입니다. 게임은 스폰 주변 12청크를 스스로 만들므로 12가 하한이며, 0은 아무것도 하지 않는 것이 아니라 그 하한을 뜻합니다. 게임이 어차피 만들 땅을 조금씩 흘러들게 두지 않고 한 번에 정리해서 채택하고 조명합니다. 게임이 만드는 것보다 멀리 가려면 값을 올리세요                                                                                                                                                                                   |
| `pregenToBorder`              | 불리언          | `false`                                  | `true`: 새 월드의 땅을 정해진 청크 수 대신 월드 경계까지, 스폰이 아닌 경계를 중심으로 만듭니다. 경계를 한 번도 좁힌 적이 없는 월드는 닿을 경계가 없으므로 건너뜁니다. `false`: 땅을 스폰 주변의 정해진 청크 수만큼 만듭니다                                                                                                                                                                                                                                                                                                 |
| `pregenAllDimensions`         | 불리언          | `false`                                  | `true`이면 pregenDimensions에 있는 차원만이 아니라 서버가 가진 모든 차원(모드 차원 포함)의 땅을 오버월드부터 나머지는 id 순서로 만듭니다. pregenDimensionsWhenEntered에 이름이 있는 차원은 여전히 첫 방문자를 기다립니다. `false`이면 pregenDimensions에 있는 차원만 땅을 만듭니다                                                                                                                                                                                                                                          |
| `pregenResume`                | 불리언          | `false`                                  | `true`: 중단되었거나 도중에 끊긴 실행은 다음에 월드를 로드할 때 처음부터 다시 시작하지 않고 멈춘 곳에서 이어집니다. `false`: 처음부터 다시 시작합니다                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenChunksInFlight`        | 정수, 1~512     | `32`                                     | 땅 생성 실행이 게임에 한 번에 요청하는 청크 수입니다. 많을수록 생성 스레드가 더 바쁘게 돌지만, 대기 중인 사람에게 서버가 덜 반응합니다                                                                                                                                                                                                                                                                                                                                                                                      |
| `pregenBackup`                | 불리언          | `false`                                  | `true`이면 플레이어가 아직 붙잡혀 있는 동안 사전 생성이 끝나면 월드를 깨끗한 백업으로 복사합니다. 초기화 때 복원하는 것이 이 복사본이며, 팩이 더는 맞지 않는 복사본은 버리고 새로 보관합니다. `false`이면 백업을 만들지 않습니다                                                                                                                                                                                                                                                                                            |
| `resetClearsEntities`         | 불리언          | `true`                                   | `true`: 맵을 초기화할 때 플레이어가 아닌 모든 엔티티를 제거합니다. `false`: 엔티티를 그대로 둡니다                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetClearsScores`           | 불리언          | `true`                                   | `true`: 맵을 초기화할 때 팩이 유지하는 모든 목표를 0으로 되돌려, 새 경기가 0에서 시작하게 합니다. 팀 자체는 유지됩니다. `false`: 점수를 그대로 둡니다                                                                                                                                                                                                                                                                                                                                                                       |
| `resetClearsInventory`        | 불리언          | `false`                                  | `true`이면 맵을 초기화할 때 갑옷과 보조 손을 포함해 모든 플레이어의 인벤토리를 비웁니다. `false`이면 인벤토리를 그대로 둡니다                                                                                                                                                                                                                                                                                                                                                                                               |
| `resetClearsExperience`       | 불리언          | `false`                                  | `true`이면 맵을 초기화할 때 모든 플레이어의 경험치를 레벨 0으로 되돌립니다. `false`이면 경험치를 그대로 둡니다                                                                                                                                                                                                                                                                                                                                                                                                              |
| `spawnChunkRadius`            | 정수, 0~1024    | `128`                                    | 플레이어가 있든 없든 스폰 지점에서 몇 블록 거리까지 청크를 로드된 상태로 유지하는지이며, (블록 + 8) / 16으로 각 방향 청크 수로 반올림하므로 128이면 각 방향 8청크를 유지합니다. 월드가 시작될 때 오버월드는 서버가 준비되기 전에 각 방향으로 4청크 더 넓은 정사각형을 준비하며, 128에서는 25 x 25청크입니다. 0이면 아무것도 준비하거나 유지하지 않아, 스폰 지역도 다른 곳처럼 언로드됩니다. RDPL이 자체 티켓으로 청크를 유지하므로, 이 키가 적용되는 동안 1.21.1에서는 spawnChunkRadius 게임 규칙이 아무 일도 하지 않습니다 |
| `spawnChunkRadii`             | 목록            | 비어 있음                                | 오버월드의 반경을 dimension=blocks로 적으며(예: minecraft:overworld=64), spawnChunkRadius보다 우선합니다. 스폰 청크가 있는 것은 오버월드뿐이므로 다른 차원의 항목은 아무것도 바꾸지 않습니다                                                                                                                                                                                                                                                                                                                                |
| `welcomeSays`                 | 목록            | `[WELCOME]`                              | 접속할 때마다, 그리고 사전 생성 뒤에 초록색으로 표시되는 환영 문구입니다. 이름 없는 항목은 모든 곳에 쓰이는 문구이고, dimension=message 항목은 그 차원에서 이를 대체하며 그곳에 도착하는 모든 사람도 맞이합니다(예: minecraft:the_nether=Welcome to the Nether!). =뒤의 메시지가 비어 있으면 그 차원을 조용히 하고, 목록이 비어 있으면 아무것도 표시하지 않습니다. 이 기본값 그대로이면 각 플레이어의 언어로 말합니다                                                                                                       |
| `pregenBorderLimit`           | 정수, 1~1875000 | `8192`                                   | 땅 생성이 거부되기 전에 경계가 어느 쪽으로든 닿을 수 있는 가장 먼 거리(청크)입니다. 실수로 몇 주씩 돌아가는 일을 막기 위한 것이며 올리라고 있는 값이 아니고, 팩이 설정할 수 없습니다. 8192 정사각형에는 2억 6,800만 청크가 들어갑니다 **설정 전용.**                                                                                                                                                                                                                                                                        |
| `pregenDimensions`            | 목록            | `["minecraft:overworld"]`                | 새 월드에서 땅을 만드는 차원을 id로, 적은 순서대로 하나씩 차례로 적습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenDimensionsWhenEntered` | 목록            | 비어 있음                                | 땅을 미리 만들지 않고 누군가 처음 발을 들일 때 같은 범위로 만드는 차원으로, 끝날 때까지 모두를 같은 방식으로 붙잡아 둡니다. 여기와 pregenDimensions에 모두 있는 차원은 그냥 미리 만들어집니다                                                                                                                                                                                                                                                                                                                               |
| `pregenRunningSays`           | 문자열          | `World pregeneration running, %d%% done` | 월드가 생성되는 동안 플레이어가 보는 진행 메시지로, %d는 백분율이고 두 번째 %s는 차원입니다. 비어 있으면 아무 말도 하지 않습니다. 이 기본값 그대로이면 각 플레이어의 언어로 말합니다                                                                                                                                                                                                                                                                                                                                        |
| `pregenFinishedSays`          | 문자열          | `World pregeneration finished`           | 생성이 끝날 때 플레이어가 보는 메시지입니다. 비어 있으면 아무 말도 하지 않습니다. 이 기본값 그대로이면 각 플레이어의 언어로 말합니다                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenStoppedSays`           | 문자열          | `World pregeneration stopped`            | 생성이 일찍 중단될 때 플레이어가 보는 메시지입니다. 비어 있으면 아무 말도 하지 않습니다. 이 기본값 그대로이면 각 플레이어의 언어로 말합니다                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenSpectatingSays`        | 문자열          | `Spectating until the world is ready`    | 월드 생성 중에 관전 모드로 붙잡힌 플레이어가 보는 화면 가운데 메시지입니다. 비어 있으면 아무것도 표시하지 않습니다. 이 기본값 그대로이면 각 플레이어의 언어로 말합니다                                                                                                                                                                                                                                                                                                                                                      |
| `pregenLogo`                  | 문자열          | `center`                                 | 사전 생성이 끝날 때 로고가 서는 위치로, 화면 가운데 글자 위의 left, center, right입니다. 항상 표시되며, 알 수 없는 단어는 center로 읽습니다                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenBackupSays`            | 문자열          | `Pack requested world backup`            | 그 백업이 복사되는 동안 플레이어가 보는 화면 가운데 메시지입니다. 비어 있으면 아무것도 표시하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `resetSays`                   | 문자열          | `Pack requested map reset`               | /rdpl reset이 맵을 되돌리는 동안 플레이어에게 보이는 화면 가운데 문구입니다. 비어 있으면 조용히 초기화합니다                                                                                                                                                                                                                                                                                                                                                                                                                |
| `resetSendsTo`                | 문자열          | `spawn`                                  | 초기화 뒤 플레이어를 보낼 곳으로, spawn, x,y,z 형식의 위치, 또는 다른 월드로 보내는 dimension:x,y,z입니다                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetRuns`                   | 문자열          | 비어 있음                                | 초기화가 맵을 비운 뒤에 실행할 함수로, namespace:path로 적습니다. 비어 있으면 아무것도 실행하지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                    |

### 공허 월드

*그룹별 역할*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld`가 이 그룹을 정합니다. 공허 월드 생성과 그 승강장입니다.

| 설정                              | 유형             | 기본값                    | 설명                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------------------------- | ---------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | 불리언           | `false`                   | `true`: 나열한 차원을 스폰 지점의 승강장만 있고 살아 있는 것이 없는 빈 공간으로 생성합니다. 바닐라 세 차원은 생성된 프리셋으로, 팩 자체의 차원 파일은 그 파일로 처리하며, 나열된 다른 차원은 땅이 만들어질 때 비워집니다. 이 값은 월드가 만들어질 때 월드와 함께 저장되므로, 나중에 `true`나 `false`로 바꿔도 이미 있는 월드는 그대로입니다. `false`: 나열한 차원을 보통대로 생성합니다 |
| `voidWorldDimensions`             | 목록             | `["minecraft:overworld"]` | 공허로 만들 차원을 id로 적습니다. 비어 있으면 없음이고, `voidWorldDimensionsAreBlacklist`가 `true`이면 모든 차원입니다. 다른 모드가 차원 파일로 정의한 차원도 그 파일의 생성된 재정의를 통해 id로 작동하며, 코드로 만든 차원은 경고를 기록하고 그대로 둡니다                                                                                                                            |
| `voidWorldDimensionsAreBlacklist` | 불리언           | `false`                   | `true`: 나열한 차원이 그대로 남는 차원입니다. `false`: 나열한 차원만 영향을 받습니다                                                                                                                                                                                                                                                                                                    |
| `voidPlatformBlock`               | 블록             | `minecraft:stone`         | 승강장을 만드는 블록입니다                                                                                                                                                                                                                                                                                                                                                              |
| `voidPlatformHeight`              | 정수, -2032~2031 | `64`                      | 공허 월드 승강장이 놓이는 y입니다                                                                                                                                                                                                                                                                                                                                                       |
| `voidPlatformSize`                | 정수, 1 이상     | `9`                       | 승강장의 너비로, 스폰을 중심으로 놓이도록 홀수로 내림합니다                                                                                                                                                                                                                                                                                                                             |
| `voidWorld`                       | 문자열           | `default`                 | 공허 월드 생성과 그 승강장 [default\|global\|off]                                                                                                                                                                                                                                                                                                                                       |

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

| 설정          | 유형   | 기본값 | 설명                                                                                                                                                                                                |
| ------------- | ------ | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | 불리언 | `true` | `true`: 드래곤, 체력 막대, 수정, 드래곤이 서 있는 분수, 플레이어가 엔드 수정으로 시작하는 부활까지 이 모든 것이 일어납니다. `false`: 이 중 아무것도 일어나지 않습니다. `structures` 그룹에 속합니다 |

`dragonFight`는 `structures` 그룹에 속하며, 이 모든 것이 아예 일어날지를 정합니다. 드래곤, 체력 막대, 수정, 드래곤이 서 있는 분수, 플레이어가 엔드 수정으로 시작하는 부활이 포함됩니다. 비워진 엔드는 팩이 요청하지 않으면 이를 제외하고, 평범한 엔드는 팩이 달리 말하지 않으면 이를 갖추므로, `dragonFight`는 어느 쪽으로든 설정해 둘 만합니다.

[목차](../../HOWTO.md#한국어) · [← 이전](08-game-modes.md) · [다음 →](09-control-2.md)
