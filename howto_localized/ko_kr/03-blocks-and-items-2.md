[목차](../../HOWTO.md#한국어) · [← 이전](03-blocks-and-items-1.md) · [다음 →](04-crafting-loot-and-trade.md)

## 아이템

*블록과 아이템*

`<namespace>/items/*.json`

파일의 경로가 아이템의 레지스트리 이름이므로 `mypack/items/ruby.json`은 `mypack:ruby`를 등록합니다. `variants` 안의 키는 그 아이템 하나의 메타데이터 값에 이름을 붙이며, 각 변형의 모델은 `models/item/ruby/<key>.json`에 둡니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 작성합니다. 한 유형용으로 표시된 키는 그 유형만 읽습니다.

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
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### 아이템 유형

*아이템*

| 유형                | 얻는 것                                                                                                                                     |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | 일반 아이템. `type`이 없을 때 사용됩니다                                                                                                    |
| `food`              | 먹는 아이템. 허기와 포화도가 있습니다                                                                                                       |
| `drink`             | 먹는 대신 마시며, 빈 컨테이너를 돌려줍니다                                                                                                  |
| `tool`              | 재질로 만든 곡괭이, 도끼, 삽, 검                                                                                                            |
| `armor`             | 재질로 만든 투구, 흉갑, 레깅스, 부츠                                                                                                        |
| `seed`              | 직접 만든 작물 중 하나를 심습니다                                                                                                           |
| `potion`            | 사용하면 직접 만든 물약 효과를 적용합니다                                                                                                   |
| `portway`           | 포트웨이로 이동합니다. 모든 지점의 메뉴를 열거나, 묶인 포트웨이로 갑니다. [포트웨이](03-blocks-and-items-1.md#포트웨이) 참고                |
| `potion_bottle`     | 직접 만든 물약 유형을 담고 크리에이티브 탭에 표시합니다                                                                                     |
| `container_upgrade` | 설치된 컨테이너를 내용물을 그대로 둔 채 더 큰 컨테이너로 바꿉니다. [컨테이너 업그레이드](03-blocks-and-items-1.md#컨테이너-업그레이드) 참고 |
| `rocket`            | Galacticraft 로켓 변형 중 하나를 발사대에 설치합니다                                                                                        |
| `record`            | 주크박스에서 재생되는 음반입니다. `jukebox` 키는 아래에 적습니다                                                                            |
| `bow`               | 고유 내구도, 수리 아이템, 화살 피해, 화살 속도, 당기는 시간과 흩어짐을 가진 활입니다. 키는 아래에 적습니다                                  |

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

`rocket`은 `rocket`으로 설치할 엔티티 변형의 이름을 지정합니다. Galacticraft가 필요하며, Galacticraft가 없거나 `rocket`이 없으면 아무것도 등록되지 않고 로그에 그 사실이 남습니다. 엔티티 변형의 Galacticraft 로켓을 참고하세요.

`record`는 음반입니다. `jukebox` 객체는 노래의 이름과 주크박스에서 어떻게 동작하는지 정합니다.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| 키                   | 필수   | 값           | 기본값                    | 설명                                                                                                                                                                                 |
| -------------------- | ------ | ------------ | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `jukebox.sound`      | 예     | 사운드 id    | 없음                      | 주크박스가 재생하는 노래입니다. 없으면 오류가 로그에 남고 아이템은 등록되지 않습니다                                                                                                 |
| `jukebox.ticks`      | 아니요 | 정수, 1 이상 | 노래는 스스로 끝나지 않음 | 노래의 길이를 틱으로 적습니다. 1.12.2의 주크박스는 노래를 스스로 끝내지 않으므로 1.12.2는 이 값을 무시합니다                                                                         |
| `jukebox.comparator` | 아니요 | 0에서 15     | 아래 참고                 | 주크박스에 디스크가 들어 있을 때 비교기가 읽는 단계입니다. 빼면 1.12.2는 바닐라 단계를 유지하고, 1.20.1 이상은 1을 줍니다. 0에서 15 밖의 값은 로그에 기록되고 빠진 것으로 취급합니다 |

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

`locates`가 있는 일반 아이템은 위치 탐색 나침반입니다. 오른쪽 클릭하면 그 이름의 가장 가까운 장소를 찾아 아이템이 그쪽을 가리키고, 들고 있는 플레이어에게 바늘이 어디에 멈췄는지 알려 줍니다. 이름은 `Village` 같은 바닐라 구조물, `minecraft:river` 같은 바이옴 ID, 또는 `locateAs`로 등록한 이름입니다. 아이템은 1개까지만 겹쳐지며, `cooldown`은 다음 탐색을 거부하는 시간을 정합니다.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

목표는 스택에 저장되므로 다음에 오른쪽 클릭할 때까지 아이템이 계속 그곳을 가리키고, 다른 차원에서는 바늘이 빙빙 돕니다. 바늘은 아이템 자체의 모델이 그리며, 바닐라 나침반과 같은 `angle` 오버라이드를 써서 프레임마다 항목 하나씩 둡니다.

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

`sleepingBag`이 있는 일반 아이템은 침낭입니다. 밤에 단단한 블록의 윗면을 우클릭하면 소지자가 그 위 블록에 눕습니다. 침대와 같은 조건이 필요합니다. 밤이어야 하고, 잠을 잘 수 있는 차원이어야 하며, 8블록 이내에 적대적인 생물이 없어야 합니다. 모든 플레이어가 잠들면 침대와 마찬가지로 밤이 넘어갑니다. 일어나도 스폰 지점은 바뀌지 않고, 침낭은 인벤토리에 남습니다. `cooldown`은 바로 다시 쓰지 못하게 합니다.

### 아이템 파일 키

*아이템*

`<namespace>/items/*.json`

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
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

`#`으로 시작하는 `locates` 이름은 태그입니다. 이 버전에는 구조물 태그가 없으므로, 아이템은 `locates` 없이 등록되고 로그에 그 사실이 남습니다.

| 키                    | 필수              | 값                                                           | 기본값               | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | 예                | 변형 이름에서 변형으로 가는 객체                             |                      | 메타데이터 값마다 항목 하나. 키는 블록 상태, 모델 경로, 언어 키에서 그 값의 이름이 됩니다. 레지스트리 이름은 파일 자체의 경로에서 가져옵니다                                                                                                                                                                                                                                                                                                                                                              |
| `type`                | 아니요            | 위의 유형 중 하나                                            | `basic`              | 아이템이 갖는 유형                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `creativeTab`         | 아니요            | 탭 이름                                                      | 없음                 | 아이템이 나타나는 탭                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `material`            | tool, armor       | 재질 이름                                                    | 없음                 | 만들어지는 재질 중 하나                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `toolClass`           | 도구              | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | 없음                 | 도구 종류입니다. `hoe`는 재질로 만든 바닐라 괭이이며, 게임의 괭이처럼 땅을 갈고 `attackSpeed`는 적용되지 않습니다                                                                                                                                                                                                                                                                                                                                                                                         |
| `durability`          | 활                | 정수, 0 이상                                                 | `384`                | 활이 부서지기 전까지의 발사 횟수입니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `repair`              | 활                | 아이템 ID 또는 `#` 광석 사전 이름                            | 없음                 | 활을 수리하는 재료입니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `damage`              | 활                | 실수                                                         | `1.0`                | 화살 피해량에 곱해집니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `velocity`            | 활                | 실수                                                         | `1.0`                | 화살 속도에 곱해집니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `drawTime`            | 활                | 실수                                                         | `1.0`                | 완전히 당기는 시간을 배율로 조정합니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `inaccuracy`          | 활                | 실수                                                         | `1.0`                | 화살이 빗나가는 정도입니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ammo`                | 활                | 아이템 ID 목록                                               | 모든 화살            | 활에 장전하는 아이템입니다. [아이템 종류](#아이템-유형)를 참고합니다                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | 없음                 | 착용 위치. `helmet`, `chestplate`, `leggings`, `boots`도 작동합니다                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `eat`                 | 음식              | 불리언                                                       | `false`              | `true`이면 먹는 애니메이션을 씁니다. `false`이면 쓰지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `alwaysEdible`        | 음식              | 불리언                                                       | `false`              | `true`이면 허기 막대가 가득 차도 먹을 수 있습니다. `false`이면 바닐라처럼 배고플 때만 먹을 수 있습니다                                                                                                                                                                                                                                                                                                                                                                                                    |
| `useDuration`         | drink, potion     | 정수, 틱                                                     | `32`                 | `drink`와 `potion`용입니다. 마시는 데 걸리는 시간(틱, 20틱 = 1초)입니다. 다른 유형은 무시합니다                                                                                                                                                                                                                                                                                                                                                                                                           |
| `attackReach`         | 아니요            | 소수, 블록                                                   | `3.0`                | 주 손에 든 아이템으로 친 타격이 닿는 거리. 몹을 오른쪽 클릭할 때도 적용됩니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                         |
| `sweep`               | 아니요            | 객체                                                         | 없음                 | 최대 강도의 타격 주변에 있는 다른 몹에게도 피해를 줍니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `combo`               | 아니요            | 객체                                                         | 없음                 | `window`틱 이내에 이어서 친 타격이 `steps`를 차례로 밟습니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fireSeconds`         | 아니요            | 정수, 0 이상                                                 | `0`                  | 적중한 타격이 대상을 이 초 동안 불태웁니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fireSkips`           | 아니요            | 개체 ID 또는 종류 목록                                       | 없음                 | 타격이 맞아도 불을 붙이지 않는 몹으로, 예를 들어 `finisher`가 이미 처리하는 몹들입니다. [무기](#무기)를 참고하세요                                                                                                                                                                                                                                                                                                                                                                                        |
| `finisher`            | 아니요            | 객체                                                         | 없음                 | 나열한 몹에게 주는 마무리 타격. 게임의 타격 이후 틱이 끝날 때 적용됩니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                              |
| `chargeLeap`          | 아니요            | 객체                                                         | 없음                 | 사용 키를 누르고 있다가 놓으면 플레이어를 날려 보냅니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `landingSlam`         | 아니요            | 객체                                                         | 없음                 | 공중에 충분히 떠 있다가 착지하면 피해를 입고, 주변의 모든 것에 영향을 줍니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fallImmune`          | 아니요            | 불리언                                                       | `false`              | 방어구 전용입니다. `feet` 부위에서 `true`이면 착용자가 낙하 피해를 입지 않습니다. 다른 부위나 다른 유형은 오류 로그를 남기고 키를 무시합니다.                                                                                                                                                                                                                                                                                                                                                             |
| `explosionResistance` | 아니요            | 소수, 0~1                                                    | `0`                  | 방어구 전용입니다. 폭발 피해에서 빼는 비율이며, `0.1`은 10퍼센트입니다. 착용한 부위들의 값을 더하고 `1`을 넘지 않게 합니다. 방어도 수치가 계산되기 전에 빠집니다.                                                                                                                                                                                                                                                                                                                                         |
| `knockbackResistance` | 아니요            | 소수, 0~1                                                    | `0`                  | 방어구 전용입니다. 이 부위를 착용하는 동안 더해지는 넉백 저항입니다. `0.6`은 60퍼센트이고, `1`이면 넉백을 전혀 받지 않습니다. 착용자의 기본 넉백 저항에 더해지며, 벗으면 사라집니다.                                                                                                                                                                                                                                                                                                                      |
| `attractItems`        | 아니요            | 객체                                                         | 없음                 | 떨어진 아이템을 매 틱 소지자 쪽으로 끌어당깁니다. 방어구는 착용 중일 때, 그 밖의 아이템은 주손에 들고 있을 때 끌어당깁니다. 아래를 참고하세요                                                                                                                                                                                                                                                                                                                                                             |
| `heldSound`           | 아니요            | 소리 이름                                                    | 없음                 | 아이템을 어느 손에든 들고 있는 플레이어에게 반복 재생되는 소리로, 광선검의 웅웅거림 같은 것이며, 아이템을 바꾸거나 집어넣으면 바로 멈춥니다. 들고 있는 본인만 최대 음량으로 방향 없이 듣습니다. `sounds.json`에는 파일을 지정하는 항목 외에 다른 항목이 필요 없습니다                                                                                                                                                                                                                                     |
| `onHit`               | 아니요            | 객체 배열                                                    | 없음                 | 타격이 맞을 때마다 각 항목이 포션 효과 및/또는 범위 피해를 적용합니다. [무기](#무기) 참고                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `unbreakable`         | 아니요            | `true` 또는 `false`                                          | `false`              | 아이템은 마모되지 않으며 내구도 막대도 보이지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `noBlockBreak`        | 아니요            | `true` 또는 `false`                                          | `false`              | 주손에 든 아이템으로 휘둘러도 블록이 부서지지 않습니다. 창의 모드 검과 같습니다                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `attackSpeed`         | 아니요            | 소수                                                         | 도구 종류에 맞게     | `tool`의 공격 속도 속성이며, 검은 `-2.4`입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `cooldown`            | 아니요            | 정수, 틱                                                     | `0`                  | `food`, `drink`, `potion`에서는 아이템을 소비한 뒤 다시 쓸 수 없는 시간이며, 그 뒤 `runs`와 `script`가 한 번 실행됩니다. `rolls`가 있는 아이템에서는 굴림 사이의 시간입니다. `runs`가 있는 아이템에서는 다음 우클릭까지의 시간으로, 바닐라 아이템 쿨다운 소진 표시로 보입니다                                                                                                                                                                                                                             |
| `container`           | food, drink       | 아이템 이름                                                  | 없음                 | 아이템 스택의 마지막 한 개를 소비하면 돌려주는, 병이나 그릇 같은 남는 아이템                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `crop`                | seed              | 블록 이름                                                    | 없음                 | 심는 작물                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `soil`                | seed              | 블록 이름                                                    | `minecraft:farmland` | 심을 수 있는 땅                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway`             | portway           | 객체                                                         | 없음                 | 이동 아이템의 설정: 이동에 쓰이는 [포트웨이 키](03-blocks-and-items-1.md#포트웨이)와 `consume`, `bind`. [이동 아이템](03-blocks-and-items-1.md#이동-아이템) 참고                                                                                                                                                                                                                                                                                                                                          |
| `upgrade`             | container_upgrade | 객체                                                         | 없음                 | 컨테이너 업그레이드 아이템의 설정: `paths`, `consume`, `unopenedLoot`. [컨테이너 업그레이드](03-blocks-and-items-1.md#컨테이너-업그레이드) 참고                                                                                                                                                                                                                                                                                                                                                           |
| `rocket`              | rocket            | `namespace:name`                                             | 없음                 | 설치하는 엔티티 변형                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rolls`               | 아니요            | `coin`, `d6`, `2d6+1`, 주사위 또는 덱                        | 없음                 | 일반 아이템에서 우클릭하면 `/rdplserver game`이 하는 것처럼 굴리고 팩의 기본 대상에게 알립니다. [주사위와 덱](08-game-modes.md#주사위와-덱)을 참고하세요                                                                                                                                                                                                                                                                                                                                                  |
| `rollStore`           | 아니요            | 목표 이름                                                    | 없음                 | `rolls`가 있는 아이템에서, 사용할 때마다 굴림 합계를 들고 있는 사람의 점수로 받는 스코어보드 목표. 없는 목표를 적으면 채팅 한 줄로 굴림을 거부합니다                                                                                                                                                                                                                                                                                                                                                      |
| `bauble`              | 아니요            | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | 없음                 | 아이템을 착용할 수 있는 Baubles 슬롯이며 아이템 유형은 상관없습니다. Baubles가 설치되어 있지 않으면 무시됩니다                                                                                                                                                                                                                                                                                                                                                                                            |
| `wornEffects`         | 아니요            | 효과 목록                                                    | 없음                 | 아이템이 Baubles 슬롯에 있는 동안 착용자에게 유지되는 물약 효과이며, `potion`, `amplifier`, `ambient`, `showParticles`로 씁니다                                                                                                                                                                                                                                                                                                                                                                           |
| `wornAttributes`      | 아니요            | 속성 변경 목록                                               | 없음                 | 아이템이 Baubles 슬롯에 있는 동안 착용자에게 유지되는 속성 변경이며, `attribute`, `amount`, `operation`으로 씁니다                                                                                                                                                                                                                                                                                                                                                                                        |
| `locates`             | 아니요            | `Village`, `minecraft:river`                                 | 없음                 | 일반 아이템에서 오른쪽 클릭하면 그 이름의 가장 가까운 장소를 찾아 나침반처럼 아이템이 그쪽을 가리킵니다. 이름은 바닐라 구조물이나 바이옴, 또는 `locateAs`로 등록한 이름입니다. 아이템은 1개까지만 겹쳐집니다. 위의 위치 탐색 나침반 문단을 참고하세요                                                                                                                                                                                                                                                     |
| `locatesEye`          | 아니요            | 불리언                                                       | `false`              | `true`: `locates`를 가진 아이템에서, 장소를 찾은 우클릭은 보유자에게서 그쪽으로 바닐라 엔더의 눈처럼 날아가는 엔더의 눈도 던집니다                                                                                                                                                                                                                                                                                                                                                                        |
| `locatesSound`        | 아니요            | 사운드 이벤트 ID                                             | 없음                 | `locates`를 가진 아이템에서, 우클릭할 때마다 보유자에게 재생되는 소리. `minecraft:entity.endereye.launch` 같은 값입니다                                                                                                                                                                                                                                                                                                                                                                                   |
| `locatesRange`        | 아니요            | 정수, 블록                                                   | `0`                  | `locates`를 가진 아이템에서, 장소까지 갈 수 있는 거리의 한계입니다. 보유자에게서 수평으로 잽니다. 그보다 먼 장소는 찾지 못한 것으로 칩니다. `0`이면 한계가 없습니다                                                                                                                                                                                                                                                                                                                                       |
| `passesTurn`          | 아니요            | 불리언                                                       | `false`              | 일반 아이템에서 우클릭하면 `/rdplserver game pass`처럼 소지자의 차례를 넘깁니다. `false`면 넘기지 않습니다. [번갈아 진행하기](08-game-modes.md#번갈아-진행하기)를 참고하세요                                                                                                                                                                                                                                                                                                                              |
| `sleepingBag`         | 아니요            | 불리언                                                       | `false`              | `true`: 일반 아이템에서 단단한 블록의 윗면을 우클릭하면 보유자가 그 위에 누워 침대처럼 밤을 건너뜁니다. 스폰 지점은 바꾸지 않으며 소모되지도 않습니다. 잠을 잘 수 있는 곳에서만 작동합니다. `locates`, `rolls`, `passesTurn`이 있으면 무시됩니다. `false`: 우클릭해도 눕지 않습니다                                                                                                                                                                                                                       |
| `firework`            | 아니요            | 객체                                                         | 없음                 | 우클릭하면 폭죽을 쏘아 올리거나 터뜨립니다. 어떤 유형의 아이템에도 쓸 수 있습니다. [폭죽](#폭죽) 참고                                                                                                                                                                                                                                                                                                                                                                                                     |
| `runs`                | 아니요            | 함수 id                                                      | 없음                 | 우클릭하면(공중이든 블록 위든) 서버에서 보유자로서 보유자의 위치에서 함수를 실행합니다. 일반 아이템에서 동작하며, 아이템에 `rolls`, `locates`, `passesTurn`, `sleepingBag`이 있으면 그 고정 사용 뒤에 실행됩니다. 도구, 방어구, 용기 아이템은 자신의 우클릭을 그대로 유지합니다. 음식, 음료, 물약 아이템은 소비된 뒤에 실행되며, `"cancel"`을 반환하는 스크립트는 쿨다운을 건너뜁니다. 팩이 제공하지 않는 함수는 로그에 기록되며 아무것도 실행되지 않습니다. 이 키가 없으면 우클릭은 전과 같이 동작합니다 |
| `script`              | 아니요            | 텍스트                                                       | 없음                 | 우클릭할 때 실행할 스크립트입니다. [스크립팅](09-control-1.md#스크립팅)을 참고하세요. `runs`와 함께 설정할 수 있습니다. 결과가 `"cancel"`인 스크립트는 아이템의 쿨다운을 건너뜁니다                                                                                                                                                                                                                                                                                                                       |
| `needs`               | 아니요            | 객체                                                         | 없음                 | 플레이어가 아이템을 아예 쓰려면 충족해야 하는 조건입니다. 조건을 충족하지 못한 플레이어는 아이템으로 우클릭하거나 때릴 수 없으며, 아직 쓸 수 없다는 메시지를 받습니다. 키는 `advancement`와, 게이트 `unlock`의 상시 키인 `team`, `notTeam`, `anyTeam`, `tag`, `scoreAtLeast`를 가진 `objective`, `scoreOf`입니다. 위의 예시를 참고하세요                                                                                                                                                                  |
| `scriptFile`          | 아니요            | 경로                                                         | 없음                 | 위와 같되, `scripts/` 아래의 `.js`로 끝나는 경로로 적습니다. [스크립팅](09-control-1.md#스크립팅)을 참고하세요                                                                                                                                                                                                                                                                                                                                                                                            |
| `requires`            | 아니요            | 모드 id 또는 팩 네임스페이스 목록                            | 없음                 | 모두 있지 않으면 파일을 건너뜁니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `weight`              | 아니요            | 0 이상의 숫자                                                | 없음                 | 이 아이템(블록이면 그 블록의 아이템)이 들고 다니는 무게. 무게 파일의 단위로 표시합니다. 모든 무게 파일 항목보다 우선합니다. [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게) 참고                                                                                                                                                                                                                                                                                                                 |
| `fireResistant`       | 아니요            | 불리언                                                       | `false`              | `true`이면 떨어진 이 아이템은 불이나 용암에 타지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `rarity`              | 아니요            | `common`, `uncommon`, `rare`, `epic` 또는 채팅 색상          | `common`             | 아이템의 희귀도로, 이름의 색을 정합니다. `gold`나 `dark_purple` 같은 색상도 쓸 수 있습니다. 변형마다 가진 `rarity`보다 우선합니다. 알 수 없는 이름은 오류를 기록하고 아이템은 `common`이 됩니다                                                                                                                                                                                                                                                                                                           |
| `rarityWhen`          | 아니요            | 객체 목록                                                    | 없음                 | 스택에 따라 달라지는 희귀도입니다. 각 항목은 위에서처럼 쓴 `rarity`와 `nbt`(스택의 데이터가 반드시 포함해야 하는 SNBT), `damage`(스택의 메타데이터), 또는 둘 다를 가집니다. 일치하는 첫 항목이 `rarity`보다 우선합니다                                                                                                                                                                                                                                                                                    |
| `glint`               | 아니요            | 불리언                                                       | 변경 없음            | `true`: 아이템이 항상 인챈트 광택을 보입니다. `false`: 인챈트되어 있어도 절대 보이지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enchantability`      | 아니요            | 정수, 0 이상                                                 | 변경 없음            | 테이블이 아이템에 주는 마법 부여의 수준입니다. 모든 종류의 아이템에 적용됩니다. 금은 22입니다                                                                                                                                                                                                                                                                                                                                                                                                             |
| `full3d`              | 아니요            | 불리언                                                       | 변경 없음            | `true`: 도구나 검처럼 듭니다. `false`: 일반 아이템처럼 듭니다                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `attributes`          | 아니요            | 객체                                                         | 없음                 | 아이템 자체의 속성에 더해지는 속성 수정자입니다. 예: `{"generic.attackDamage": 4}`. 긴 형식 `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`는 `operation`(`0`~`2`)과 `slot`도 정합니다. `slot`은 `mainhand`, `offhand`, `feet`, `legs`, `chest`, `head` 중 하나입니다. 슬롯을 적지 않으면 아이템의 기본 슬롯을 씁니다. 방어구는 해당 방어구 슬롯, 방패는 보조 손, 그 밖은 주 손입니다. 수정자는 아이템 자체 값에 더해지므로, 공격력 +4를 준 철검은 `1 + 5 + 4 = 10`으로 표시됩니다  |
| `repair`              | 아니요            | `false`, 또는 아이템 id, `ns:id:meta`, `#ore` 또는 `*`       | 없음                 | `false`이면 모루 수리를 막습니다. 같은 아이템 두 개를 합치는 것은 여전히 됩니다. 문자열은 이 아이템을 고치는 재료이며 바닐라 비용을 듭니다. `true` 또는 빈 문자열은 오류를 기록하고 수리 규칙은 그대로 둡니다. 아이템 자체의 `repair`가 모루 규칙 파일보다 우선하며, 모루 스위치가 꺼져 있어도 동작합니다. `bow`에서 문자열은 전과 같이 활 자체의 수리 재료로 남습니다                                                                                                                                    |

`attractItems`는 `radius`를 블록 단위로 받습니다(`4.0`, 0.5~32). `strength`는 매 틱 아이템을 당기는 세기로, 틱 제곱당 블록 단위입니다(`0.004`, 0.0001~0.2. 중력은 0.04입니다). 아직 주울 수 없는 아이템은 건드리지 않습니다. `attractItems`가 있는 조각 두 개는 각각 당기므로 효과가 더해집니다. 범위 밖의 값을 설정한 키는 로그에 오류를 남기고 기본값을 씁니다.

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
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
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

| 키           | 필수   | 값                     | 기본값   | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ------ | ---------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | 아니요 | 객체                   | 없음     | 아이템을 우클릭하면 폭죽을 쏘아 올리거나 터뜨립니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `replaceUse` | 아니요 | 불리언                 | `false`  | `false`: 자기 우클릭 동작이 있는 아이템(음식, 음료, 도구, `rolls`, `locates` 등)은 그것을 유지하며, 폭죽은 웅크리고 있을 때만 발사됩니다. 자기 사용 동작이 없는 아이템은 그냥 클릭해도 발사됩니다. `true`: 그냥 클릭하면 항상 발사되고 아이템 본래의 사용 동작은 사라집니다                                                                                                                                                                                                                                            |
| `mode`       | 아니요 | `launch` 또는 `burst`  | `launch` | `launch`: 로켓이 `flight` 동안 올라가다 터집니다. `burst`: 로켓이 목표 지점에서 즉시 터집니다                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `on`         | 아니요 | `block`, `air`, `both` | `block`  | `block`: 블록을 우클릭하면 로켓이 바닐라처럼 클릭한 면에 섭니다. `air`: 공중에서 우클릭하면 시선 방향으로 2블록 나아간 곳에서 시작합니다. `both`: 둘 다                                                                                                                                                                                                                                                                                                                                                                |
| `flight`     | 아니요 | `0`~`3`의 정수         | `1`      | 바닐라와 같은 비행 시간이며, `1`이 약 1초입니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `consume`    | 아니요 | 불리언                 | `true`   | `true`: 발사할 때마다 아이템을 하나 씁니다. 크리에이티브에서는 쓰지 않습니다. `false`: 아이템을 쓰지 않습니다                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dispense`   | 아니요 | 불리언                 | `true`   | `true`이면 발사기가 아이템을 로켓으로 쏩니다. `launch`는 바라보는 쪽으로, `burst`는 앞의 블록에서 터집니다. `false`이면 발사기는 `firework`가 없을 때처럼 아이템을 떨어뜨립니다                                                                                                                                                                                                                                                                                                                                        |
| `explosions` | 아니요 | 목록                   | 없음     | 바닐라 폭발이며, 각각 아래 키를 가집니다. 빈 목록은 바닐라 폭발도 바닐라 피해도 없다는 뜻입니다                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `detonate`   | 아니요 | 함수 id 또는 객체      | 없음     | 로켓이 터질 때마다 로켓의 위치에서 서버가 실행하는 함수입니다. 같은 순간에 `firework_burst` 스크립트 이벤트도 발생합니다. 어떤 팩도 제공하지 않는 함수는 로그에 남고 아무것도 실행되지 않습니다. 객체 형식은 `runs`, `script` 또는 `scriptFile`, `args`, `include`를 받으며, 모두 선택 사항입니다([정의 어디에서나 쓰는 스크립트](09-control-1.md#정의-어디에서나-쓰는-스크립트) 참고). 함수가 먼저 실행되고, 그다음 스크립트가 `pos`를 바인딩한 채 실행됩니다. 실패한 스크립트는 로그에 남고 아무것도 바꾸지 않습니다 |
| `burst`      | 아니요 | 객체 또는 객체 목록    | 없음     | 아이템 고유의 폭발: 터질 때 로켓의 위치에서 흩어지는 아이템 입자입니다. 객체 하나는 항목이 하나인 목록으로 취급됩니다                                                                                                                                                                                                                                                                                                                                                                                                  |

**`explosions` 항목의 키**

| 키                 | 필수   | 값                                                     | 기본값                         | 설명                                                                |
| ------------------ | ------ | ------------------------------------------------------ | ------------------------------ | ------------------------------------------------------------------- |
| `shape`            | 아니요 | `small_ball`, `large_ball`, `star`, `creeper`, `burst` | `small_ball`                   | 그 폭발의 바닐라 모양                                               |
| `colors`, `fade`   | 아니요 | 16진수 색 목록                                         | `colors`는 흰색, `fade`는 없음 | 색과 그 색에서 변해 가는 색이며, 바닐라 염료와 같습니다             |
| `trail`, `twinkle` | 아니요 | 불리언                                                 | `false`                        | `true`이면 바닐라의 꼬리와 반짝임을 넣고, `false`이면 넣지 않습니다 |

**`burst` 항목의 키**

| 키         | 필수                   | 값                                     | 기본값                                         | 설명                                                                                                                                                                                                                                                                             |
| ---------- | ---------------------- | -------------------------------------- | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | `texture`가 없을 때 예 | 아이템 이름                            | 없음                                           | 입자가 아이콘으로 보여 주는 아이템. `texture`가 설정되지 않았다면 필수이며, 없으면 그 항목은 로그에 오류를 남기고 제외됩니다                                                                                                                                                     |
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
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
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

| 키          | 필수   | 값                                       | 기본값                          | 하는 일                                                                                                                         |
| ----------- | ------ | ---------------------------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | 예     | `resourcedatapackloader:firework_rocket` | 없음                            | 조합법 종류                                                                                                                     |
| `result`    | 아니요 | `item`과 `count`를 가진 아이템 객체      | `minecraft:fireworks`, 개수 `3` | 제작되는 로켓                                                                                                                   |
| `paper`     | 아니요 | 아이템 객체                              | `minecraft:paper`               | 격자가 받는 종이 한 장                                                                                                          |
| `powder`    | 아니요 | 아이템 객체                              | `minecraft:gunpowder`           | 비행: 격자에 있는 화약의 개수이며, `1`부터 `maxPowder`까지입니다                                                                |
| `star`      | 아니요 | 아이템 객체                              | `minecraft:firework_charge`     | 격자의 별마다 `Explosion`에서 가져온 바닐라 폭발을 더합니다. 폭발이 없는 별은 아무것도 더하지 않습니다. 별은 몇 개든 가능합니다 |
| `maxPowder` | 아니요 | 정수 `1`~`3`                             | `3`                             | 격자가 받는 화약의 최대 개수                                                                                                    |

**폭죽 별 조합법의 키**

| 키                    | 필수   | 값                                                         | 기본값                                                               | 하는 일                                                                                                                      |
| --------------------- | ------ | ---------------------------------------------------------- | -------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `type`                | 예     | `resourcedatapackloader:firework_star`                     | 없음                                                                 | 조합법 종류                                                                                                                  |
| `result`              | 아니요 | `item`과 `count`를 가진 아이템 객체                        | `minecraft:firework_charge`, 개수 `1`                                | 제작되는 별                                                                                                                  |
| `powder`              | 아니요 | 아이템 객체                                                | `minecraft:gunpowder`                                                | 격자에 정확히 하나 있으면 새 별을 만듭니다. 없으면 격자는 결과 아이템의 별 하나를 페이드시키며, 그 염료가 페이드 색이 됩니다 |
| `shapes`              | 아니요 | `ingredient`와 `shape`를 가진 객체 목록                    | 화염 장약 `large_ball`, 금 조각 `star`, 머리 `creeper`, 깃털 `burst` | 모양입니다. 나열한 `shapes`는 바닐라 목록을 대체합니다. 격자에는 모양 아이템이 최대 하나입니다                               |
| `shapes[].ingredient` | 예     | 아이템 객체                                                | 없음                                                                 | 모양을 주는 아이템                                                                                                           |
| `shapes[].shape`      | 예     | `small_ball`, `large_ball`, `star`, `creeper` 또는 `burst` | 없음                                                                 | 주는 바닐라 모양                                                                                                             |
| `flicker`             | 아니요 | 아이템 객체                                                | `minecraft:glowstone_dust`                                           | 바닐라 반짝임을 더합니다. 격자에 최대 하나입니다                                                                             |
| `trail`               | 아니요 | 아이템 객체                                                | `minecraft:diamond`                                                  | 바닐라 잔상을 더합니다. 격자에 최대 하나입니다                                                                               |

격자의 염료가 바닐라와 같이 색을 정합니다. 팩의 별 아이템은 바닐라 별과 같은 색과 모양 툴팁을 보여 줍니다. 두 키에 맞는 재료, 예를 들어 화약이면서 별이기도 한 재료는 먼저 확인되는 키에 맞으므로, 화약과 별 재료가 겹치는 경우는 지원하지 않습니다.

**발동 조건은 우클릭입니다.** 던지기와 때리기는 발동 조건이 아닙니다. 이를 나타내는 아이템 키가 없기 때문입니다. `cooldown`은 일반 아이템 키이며 발사 뒤에 적용됩니다. `explosions`가 있는 로켓은 바닐라 로켓과 똑같이 주변 생물에게 피해를 주며, 목록이 비어 있으면 피해가 없습니다. 겉날개 가속은 다루지 않습니다.

### 파생 아이템

*아이템*

`<namespace>/items/*.json`

파생 아이템은 다른 아이템의 동작을 그대로 이어받아 움직이는 독립된 아이템입니다. 엔티티 변형이 `entity`로 원본을 지정하듯, 여기서는 `item`으로 원본 아이템을 지정합니다. 파일에는 원본 아이템의 클래스와 필드를 복사한 사본이 들어가며, 그 사본은 자체 레지스트리 이름으로 등록됩니다. 원본 아이템은 바뀌지 않습니다. 이후 `set`으로 필드를 바꾸고, `returns`로 메서드가 고정값을 반환하게 하고, `addTo`로 아이템을 Mod의 컬렉션에 넣을 수 있습니다. 원본이 블록 아이템이면 로그에 기록된 뒤 제외되므로, 그 블록은 아래의 파생 블록으로 복사하세요. 아이템 모델은 다른 아이템과 같이 `assets/<ns>/models/item/<name>.json`에서 가져옵니다.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| 키            | 필수   | 값                                 | 기본값 | 설명                                                                                                                                 |
| ------------- | ------ | ---------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | 예     | `<mod>:<item>`                     |        | 복사할 아이템입니다. 파생 아이템을 읽을 때 이미 등록되어 있어야 하므로, 그 아이템을 제공하는 Mod에는 `requires`를 사용하세요         |
| `set`         | 아니요 | 필드 경로와 값의 객체              | 없음   | 사본의 필드를 씁니다. 아래 `set` 참고                                                                                                |
| `returns`     | 아니요 | 메서드 이름과 상수의 객체          | 없음   | 사본의 메서드가 상수를 반환하게 합니다. 아래 `returns` 참고                                                                          |
| `calls`       | 아니요 | 메서드 이름과 스크립트의 객체      | 없음   | 메서드가 불릴 때 스크립트를 실행합니다. 아래 `calls` 참고                                                                            |
| `addTo`       | 아니요 | `<fully.qualified.Class>.<member>` | 없음   | 새 아이템을 다른 클래스의 정적 컬렉션에 추가합니다. 아래 `addTo` 참고                                                                |
| `name`        | 아니요 | 텍스트                             | 없음   | 표시 이름입니다. 엔티티 변형과 같습니다. `returns`에 `getItemStackDisplayName` 항목이 있으면 그쪽이 우선하며, 로그에 경고가 남습니다 |
| `creativeTab` | 아니요 | 탭 이름                            | 없음   | 아이템이 나타날 탭입니다                                                                                                             |
| `requires`    | 아니요 | Mod ID 배열                        | 없음   | 나열된 Mod 중 하나라도 로드되지 않으면 아이템을 제외합니다                                                                           |
| `inherits`    | 아니요 | 부모 아이템 파일                   | 없음   | 부모의 키를 물려받습니다. 자식의 `set`은 부모의 `set`을 통째로 대체하며, 병합되지 않습니다                                           |

파생 아이템에서도 다음 키는 평소와 같은 뜻을 가집니다: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile`, `needs`. `cooldown`, `firework`, `runs`, `script`, `scriptFile` 또는 `needs`가 있는 파생 아이템은 공중이든 블록 위든 우클릭할 때 원본 아이템 고유의 사용 뒤에 이것들을 실행하며, `"cancel"`을 반환하는 스크립트는 쿨다운을 건너뜁니다.

다음 키는 파생 아이템에서 아무 일도 하지 않습니다. 이 키들은 사본이 갖지 않는 RDPL 아이템 클래스에 속합니다. 있는 키는 각각 한 번씩 로그에 남고 무시됩니다: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`. 이 키들의 효과가 있다면 그 효과는 이미 원본 아이템에 있거나, `set`과 `returns`로 직접 작성할 수 있습니다.

#### 필드와 메서드 이름

필드와 메서드는 난독화된 이름이 아니라 읽기 쉬운 바닐라 이름으로 씁니다: `maxDamage`, `efficiency`, `getRarity`. 이름은 먼저 원본 아이템의 클래스에서 찾고, 그다음 위쪽의 각 상위 클래스에서 찾습니다. 처음 맞는 것을 사용합니다.

매개변수 목록이 다른 메서드가 여러 개 있으면, 괄호 안에 매개변수 타입을 넣어 이름을 지정해야 합니다. 클래스는 단순 이름을 쓰고 공백은 넣지 않습니다: `getItemStackDisplayName(ItemStack)`, 매개변수가 두 개면 `name(type,type)`. 같은 이름의 메서드가 하나뿐이면 이름만으로 충분합니다. 이름이 모호하면 로그에 후보가 나열됩니다. 어디에도 맞지 않는 이름은 로그에 기록되고 그 항목은 건너뜁니다.

#### `set`

`set`은 점으로 구분한 필드 경로와 값의 객체입니다. `"maxDamage": 2000`은 사본의 `maxDamage` 필드를 씁니다. `"toolMaterial.enchantability": 30`은 `toolMaterial`이 가진 객체 안으로 들어가 거기에 씁니다. 정적 필드는 쓰지 않습니다. 모든 아이템이 같은 값을 공유하게 되기 때문입니다.

| JSON 값              | 필드 타입                                         | 비고                                                                         |
| -------------------- | ------------------------------------------------- | ---------------------------------------------------------------------------- |
| 숫자                 | `int`, `long`, `short`, `byte`, `float`, `double` | 정수 타입에는 정수만 쓸 수 있으며, 값이 타입 범위에 들어가야 합니다          |
| `true`, `false`      | `boolean`                                         |                                                                              |
| 문자열               | `String`, `char`                                  | `char`는 한 글자짜리 문자열을 받습니다                                       |
| 문자열               | 열거형                                            | 상수 이름입니다. 대문자든 소문자든 상관없습니다                              |
| 문자열               | `ResourceLocation`                                | `mod:name`                                                                   |
| 문자열               | `ItemStack`                                       | 팩 파일에서 다른 곳의 스택을 쓰는 방식과 같습니다. 비어 있으면 안 됩니다     |
| 문자열               | `Item`, `Block`, `Potion` 같은 레지스트리 항목    | 레지스트리 이름입니다. 등록되어 있어야 합니다                                |
| 배열                 | 배열, 또는 `List`, `Set`, `Collection`            | 각 요소는 이 표를 따릅니다. 컬렉션 필드에는 추가되지 않고 통째로 대체됩니다  |
| 객체                 | 그 밖의 객체                                      | 중첩된 객체입니다. 아래를 참고하세요                                         |
| 문자열 `<ns>:<item>` | 그 밖의 객체                                      | 같은 위치에서 다른 파생 아이템이 만든 객체를 재사용합니다. 아래를 참고하세요 |

**중첩된 객체.** `set` 아래의 JSON 객체는 파일과 같은 세 키, `set`, `returns`, `addTo`를 가질 수 있습니다. 필드가 가진 객체의 사본을 바꾸므로, 원본 아이템과 그 객체를 공유하는 다른 것은 원래 값을 유지합니다. 이는 쓰기 시점 복사(copy on write)입니다. 쓰는 경로 위의 객체만 복사되고, 나머지 필드는 원본과 같은 객체를 계속 가리킵니다.

도구 재질과 방어구 재질은 수리 아이템을 유지한 채 새 열거 상수로 복사됩니다. 그 밖의 열거형을 중첩 객체로 지정하면 거부되며, `java.` 패키지의 객체도 마찬가지입니다. 배열과 컬렉션 안으로는 들어가지 않습니다. 경로가 그 안을 지날 수 없고, 컬렉션 필드는 JSON 배열로 통째로 대체됩니다.

객체 자리에 문자열 `"<ns>:<item>"`을 쓰면, 같은 위치에 있는 그 파생 아이템의 객체를 재사용합니다. 이렇게 하면 두 파생 아이템이 재질 하나를 공유할 수 있으며, 이름이 지정된 쪽이 먼저 만들어집니다.

**생성자가 이미 복사한 값.** `ItemTool`, `ItemSword`, `ItemArmor`는 생성자에서 재질을 한 번 읽고 그 숫자를 자기 필드에 보관합니다. 중첩된 재질을 바꿔도 이 값은 바뀌지 않습니다. 아이템에서 직접 설정하세요: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness`, 그리고 `toolClasses` 안의 채굴 레벨입니다. 중첩된 재질은 나중에 읽히는 부분만 바꿉니다. 인챈트 가능 수치, 수리 아이템, 도구 재질 이름이 여기에 해당합니다.

#### `returns`

`returns`는 메서드 이름과, 그 메서드가 이제 반환할 상수의 객체입니다. 사본은 메서드를 덮어쓰고 그 값을 돌려줍니다. 숫자, 불리언, 문자열은 그대로 씁니다. 열거형은 상수 이름을, 아이템 스택이나 레지스트리 항목은 이름을 문자열로 씁니다. 이것들은 모든 아이템이 등록된 뒤에 찾으므로, 나중에 로드되는 아이템의 이름도 지정할 수 있습니다. 끝까지 등록되지 않은 이름은 로그에 기록되고 원래 동작이 유지됩니다.

메서드가 정적(static), final, private이거나, 원본 패키지 밖의 패키지 전용이거나, 반환 값이 없으면 그 메서드는 거부되고 항목은 제외됩니다. 잘못된 타입의 상수도 거부됩니다. `returns` 아래의 중첩 객체는 인수가 없는 메서드에서만 쓸 수 있습니다. 메서드가 반환하는 객체의 사본이며, 중첩된 `set` 객체와 같은 방식으로 패치되고, 메서드는 그 사본을 돌려줍니다.

#### `calls`

`calls`는 상수를 돌려주는 대신, 게임이 메서드를 부를 때 스크립트를 실행합니다. 키는 `returns`와 같은 방식으로 메서드를 가리키며, 이름이 오버로드되어 있으면 매개변수 타입을 씁니다. 각 값은 다른 RDPL 스크립트처럼 쓰는 스크립트이며, 인라인 코드는 `script`, `scripts/` 아래 파일은 `scriptFile`로 지정합니다.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| 이름   | 스크립트가 받는 것                                                                                              |
| ------ | --------------------------------------------------------------------------------------------------------------- |
| `self` | 아이템 자신                                                                                                     |
| `args` | 메서드 인수를 순서대로 담은 JavaScript 배열                                                                     |
| `rdpl` | 스크립트 API입니다. 월드는 인수 중의 월드(있다면)이고, 없으면 오버월드이며, 플레이어는 인수 중의 플레이어입니다 |

스크립트가 마지막으로 내는 값이 메서드의 결과가 되며, 반환 타입으로 변환됩니다. 숫자 타입이면 숫자, 불리언이면 `true` 또는 `false`, 맞는 클래스의 객체, 아이템 스택이나 enum, 레지스트리 항목이면 문자열로 바뀌며, `returns`가 읽는 방식과 같습니다. 값 없이 끝나거나(`undefined`), 실패하거나, 잘못된 타입의 값을 돌려주는 스크립트는 원본 메서드가 실행되게 두며, 로그에 메서드마다 한 번 기록됩니다. 반환 값이 없는 메서드도 여기서 허용되며, 이 경우 스크립트가 그 자리에서 실행되고 원본 메서드는 스크립트가 실패할 때만 실행됩니다.

스크립트는 논리 서버에서만 실행됩니다. 클라이언트에서 메서드가 불리면 원본 메서드가 실행됩니다. 정적, final, private이거나 원본 패키지 밖의 package-private인 메서드는 거부되어 항목에서 빠집니다. 한 메서드가 `returns`와 `calls`에 모두 있으면 `calls`가 우선하며, 로그에 그렇게 기록됩니다.

#### `addTo`

`addTo`는 `<fully.qualified.Class>.<member>` 형태입니다. 멤버는 정적 `Collection` 필드이거나, `com.example.Registry.items()`처럼 빈 괄호를 붙여 쓴 인수 없는 정적 getter입니다. 모든 등록이 끝나면, 새 아이템이 아직 그 컬렉션에 없을 때에 한해 추가됩니다. 단, 컬렉션의 요소 타입이 그 아이템을 받아들이는 경우에만 추가됩니다. 자체 아이템 목록을 가진 Mod에서 사용하면, 사본이 원본과 같은 방식으로 다뤄집니다.

#### 사본이 받지 못하는 것

사본은 원본의 필드를 복사한 별도의 객체입니다. 따라서 다음은 이어지지 않습니다:

- `== ModItems.X` 같은 동일성 검사와 `getClass` 비교. 원본 아이템을 검사하는 코드는 사본을 알아보지 못합니다.
- 원본 아이템을 키로 삼는 등록. 모델, 색상 핸들러, 광석 사전 항목, JEI 하위 타입, 레시피가 여기에 해당합니다. 사본에는 별도로 등록하세요.
- 생성자의 부수 효과. 예를 들어 원본 생성자가 했던 등록입니다.
- `set`에서 지정하지 않은 필드. 가변 필드는 원본과 공유된 상태로 남으므로, 한쪽의 리스트나 맵은 다른 쪽과 같은 리스트나 맵이 됩니다.

하위 타입이 있는 원본은 그것을 유지하며, 메타데이터 0에 모델 하나가 붙습니다. 사본이 단일 아이템이라면 `set`에 `"hasSubtypes": false`를 쓰세요.

#### 순서와 requires

원본이 다른 파생 아이템이거나, 다른 파생 아이템의 객체를 재사용하는 파생 아이템은 그 뒤에 만들어집니다. 파생 아이템끼리 순환 참조로 서로 의존하면, 그 전부가 로그에 기록되고 제외됩니다. `requires` 조건을 충족하지 않는 파생 아이템은 건너뛰므로, 다른 Mod의 원본은 같은 `requires`가 필요합니다. 이미 등록된 아이템 이름은 건너뜁니다.

다음 세 경우에는 아이템 전체가 제외됩니다. 원본이 없을 때, 원본이 블록 아이템일 때(그럴 때는 파생 블록을 쓰세요), 원본 클래스가 final일 때입니다. RDPL이 볼 수 없는 클래스 로더로 로드된 클래스도 똑같이 제외됩니다.

#### 예시: 수치를 필드에 담는 Mod 아이템

일부 Mod는 아이템의 수치를 평범한 필드에 담거나, 아이템이 가진 재질에 담아 둡니다. 파생 아이템은 아이템을 복사할 때 그 필드를 함께 가져가므로, 변형을 만드는 데 코드가 필요 없습니다. 아이템을 복사하고 `set`으로 바꿀 필드를 지정하세요. 아래 이름들은 예시입니다. `othermod`, `power_blade`와 필드 이름은 실제 Mod의 이름을 대신합니다.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| 항목           | 바뀌는 것                                                            |
| -------------- | -------------------------------------------------------------------- |
| `maxDamage`    | 정수 필드입니다                                                      |
| `attackDamage` | 소수 필드입니다                                                      |
| `toolMaterial` | 도구 재질을 담는 필드입니다. enum이므로 문자열은 상수 이름입니다     |
| `repairStack`  | `ItemStack` 필드이며 `mod:item` 또는 `mod:item:meta` 형식으로 씁니다 |

기본 아이템은 자기 수치를 그대로 유지합니다. 사본의 아이콘은 `assets/mypack/textures/items/power_blade_plus.png`에, 모델은 `assets/mypack/models/item/power_blade_plus.json`에 둡니다. 사본은 원본의 레시피와 광물 사전(ore dictionary) 항목을 받지 않으므로 따로 만들어 주세요.

#### 파생 블록

`<namespace>/blocks/*.json`

파생 블록은 다른 블록의 동작을 이어받아 움직이는 독립된 블록입니다. 파생 아이템과 같은 방식이며, `item` 대신 `block`을 씁니다. 파일에는 원본 블록의 클래스와 필드를 복사한 사본이 들어가며 자체 레지스트리 이름으로 등록되고, 원본 블록은 바뀌지 않습니다. `blocks/` 폴더의 파일에 `block` 키가 있으면 파생 블록으로 읽습니다. 블록은 원본 블록의 블록 상태와 모델로 그려지며, 파생 블록의 아이템은 같은 레지스트리 이름으로 된 원본 블록 아이템의 사본이라서 원본 아이템의 모델을 보여 줍니다. 원본에 아이템이 없으면 아이템 없는 파생 블록이 됩니다.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| 키            | 필수   | 값                                 | 기본값 | 설명                                                                                                                   |
| ------------- | ------ | ---------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------- |
| `block`       | 예     | `<mod>:<block>`                    |        | 복사할 블록입니다. 파생 블록을 읽을 때 이미 등록되어 있어야 하므로, 그 블록을 제공하는 Mod에는 `requires`를 사용하세요 |
| `set`         | 아니요 | 필드 경로와 값의 객체              | 없음   | 사본의 필드를 씁니다. 파생 아이템의 `set`과 같이 씁니다                                                                |
| `returns`     | 아니요 | 메서드 이름과 상수의 객체          | 없음   | 사본의 메서드가 상수를 반환하게 합니다. 파생 아이템의 `returns`와 같이 씁니다                                          |
| `calls`       | 아니요 | 메서드 이름과 스크립트의 객체      | 없음   | 게임이 사본의 메서드를 부를 때 스크립트를 실행합니다. 파생 아이템의 `calls`와 같이 씁니다                              |
| `addTo`       | 아니요 | `<fully.qualified.Class>.<member>` | 없음   | 새 블록을 다른 클래스의 정적 컬렉션에 추가합니다. 파생 아이템의 `addTo`와 같이 씁니다                                  |
| `name`        | 아니요 | 텍스트                             | 없음   | 표시 이름입니다. `returns`에 `getLocalizedName()` 항목이 있으면 그쪽이 우선합니다                                      |
| `creativeTab` | 아니요 | 탭 이름                            | 없음   | 블록이 나타날 탭입니다                                                                                                 |
| `requires`    | 아니요 | Mod id의 배열                      | 없음   | 나열한 Mod가 로드되지 않으면 블록을 제외합니다                                                                         |
| `inherits`    | 아니요 | 부모 블록 파일                     | 없음   | 부모의 키를 물려받습니다. 자식의 `set`은 부모의 것과 합쳐지지 않고 통째로 바뀝니다                                     |

필드와 메서드 이름, 중첩 객체, 사본이 받지 않는 것에 대한 규칙은 위의 파생 아이템과 같습니다. 이미 등록된 블록 이름은 건너뜁니다. 파생 블록에는 자체 모델 파일이 필요 없으며, 원본의 레시피나 광물 사전 항목은 복사되지 않습니다.

팩 `container`나 감지기 블록의 복사본은 기반 블록처럼 동작하지만, 컨테이너 연결은 옮겨지지 않고 기반 블록에 남습니다. 감지기 복사본은 기반 블록의 감지기 이름으로 이벤트를 발생시킵니다. 로그에는 두 경우 모두 경고가 기록됩니다.

파생 블록의 `calls`는 블록 클래스의 메서드를 런타임 이름으로 가리키며, 이름이 오버로드되어 있으면 매개변수 타입을 씁니다. 값은 파생 아이템과 똑같이 스크립트입니다. 아래 블록은 우클릭에 응답하고, 스크립트로 자신의 경도를 설정합니다.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| 이름   | 스크립트가 받는 것                                                                                                                           |
| ------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | 파생 블록 자신                                                                                                                               |
| `args` | 메서드 인수를 순서대로 담은 JavaScript 배열                                                                                                  |
| `rdpl` | 스크립트 API입니다. 월드는 인수 중의 월드(`World`, 또는 월드인 `IBlockAccess`)이고, 없으면 오버월드이며, 플레이어는 인수 중의 플레이어입니다 |

결과는 메서드의 반환 타입으로 변환됩니다. `undefined`를 돌려주거나, 실패하거나, 잘못된 타입을 돌려주는 스크립트는 파생 아이템과 같이 원본 메서드가 실행되게 둡니다. 스크립트는 논리 서버에서만 실행되며, 클라이언트에서 이루어진 호출은 원본 메서드를 실행합니다.

#### 로그 메시지

`{}`는 로그가 채우는 이름이나 값을 뜻합니다. 파생 블록의 경우 `Derived item {}`로 시작하는 줄은 `Derived block {}`으로 읽습니다.

| 메시지                                                                                                                    | 뜻                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item`이 없거나 아이템 이름이 아닙니다                                              |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` 또는 `returns`가 객체가 아닙니다                                              |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | 위 목록에 있는 키가 파생 아이템에 있습니다                                          |
| `An item named {} is already registered, skipping the pack definition`                                                    | 레지스트리 이름이 이미 사용 중입니다                                                |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | 원본 아이템이 없습니다. 그 Mod의 `requires`를 추가하세요                            |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | 원본이 블록 아이템입니다. 그 블록으로 파생 블록을 만드세요                          |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | 원본 클래스가 final입니다                                                           |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | 원본 클래스가 RDPL에 닿지 않는 클래스 로더에서 로드되었습니다                       |
| `Could not make a class for derived item {}`                                                                              | 사본의 클래스를 정의하지 못했습니다. 스택 트레이스가 이어집니다                     |
| `Derived item {} could not be made, leaving it out`                                                                       | 다른 오류로 아이템이 멈췄습니다. 스택 트레이스가 이어집니다                         |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | 원본이나 재사용 객체를 따라가다 순환이 생겼습니다. 그 안의 모든 아이템이 제외됩니다 |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name`과 `returns`의 `getItemStackDisplayName` 항목이 둘 다 설정되었습니다          |
| `{} has no field named {}`                                                                                                | `set`의 경로가 필드와 맞지 않습니다                                                 |
| `{} has no method named {}`                                                                                               | `returns`나 `calls`의 이름과 맞는 메서드가 없습니다                                 |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | 오버로드된 메서드에는 `name(type,type)`이 필요합니다                                |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | `returns`의 키 두 개가 같은 메서드를 가리킵니다                                     |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | 메서드가 거부되었습니다. 정적, final, private, 패키지 전용이거나 반환 값이 없습니다 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | 상수의 타입이 메서드와 맞지 않습니다                                                |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | `returns`의 스택이나 레지스트리 항목이 등록되지 않은 것을 가리킵니다                |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | 인수가 있는 메서드에 중첩 객체를 지정했습니다                                       |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | 복사할 원본 객체가 없습니다                                                         |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | 메서드가 정적, final, private 또는 package-private이어서 거부됩니다                 |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | `calls` 값이 `script` 또는 `scriptFile` 하나를 가진 객체가 아닙니다                 |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | 한 메서드가 두 키에 모두 있으며, 스크립트만 실행됩니다                              |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | 같은 메서드를 가리키는 `calls` 키가 두 개 있습니다                                  |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | 스크립트가 컴파일되지 않았거나 오류를 던졌습니다. 메서드마다 한 번 기록됩니다       |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | 값을 메서드의 반환 타입으로 바꿀 수 없습니다. 메서드마다 한 번 기록됩니다           |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | 원본에서 메서드가 null을 반환했습니다                                               |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | 원본에서 메서드를 호출하지 못했습니다                                               |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | 필드에 쓰지 못했습니다. 원인이 이어집니다                                           |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | 경로가 null인 필드를 지납니다                                                       |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | 경로가 정적 필드에서 끝납니다                                                       |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | null인 필드에 중첩 객체를 지정했습니다                                              |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | 값이 필드 타입에 맞지 않습니다. 값 표를 참고하세요                                  |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | 재사용할 객체가 그 위치에 없습니다                                                  |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | 경로나 중첩 객체가 배열 또는 컬렉션 안으로 들어갑니다                               |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | 재질이 아닌 열거형, 또는 `java.` 객체를 중첩 객체로 지정했습니다                    |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | 중첩 객체에 `set`, `returns`, `addTo` 외의 키가 있습니다                            |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | 중첩된 `set` 또는 `returns`가 객체가 아닙니다                                       |
| `Could not make a material named {} for derived item {}`                                                                  | 도구 또는 방어구 재질의 사본을 만들지 못했습니다                                    |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo`에 클래스와 멤버가 없습니다                                                  |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | 멤버를 찾지 못했습니다                                                              |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | 멤버가 컬렉션이 아닙니다                                                            |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | 컬렉션의 요소 타입이 그 아이템을 받아들이지 않습니다                                |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo`가 실패했습니다. 예를 들어 클래스가 없습니다                                 |
| `Registered {} derived item(s) from packs`                                                                                | 만들어진 아이템 수를 담은 요약 줄입니다                                             |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | 원본 블록이 없습니다. 그 Mod에 `requires`를 추가하세요                              |
| `A block named {} is already registered, skipping the pack definition`                                                    | 블록의 레지스트리 이름이 이미 쓰이고 있습니다                                       |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | 파생 블록의 레지스트리 이름이 아이템에 이미 쓰이고 있습니다                         |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | 원본 블록에 아이템이 없어서 파생 블록도 아이템을 갖지 않습니다                      |
| `Registered {} derived block(s) from packs`                                                                               | 만들어진 블록 수를 담은 요약 줄입니다                                               |

### 아이템 변형 키

*아이템*

| 키           | 필수        | 값                                   | 기본값   | 설명                                                                                                                                                                                           |
| ------------ | ----------- | ------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | 예          | 0~15                                 |          | 이 변형이 차지하는 메타데이터 값                                                                                                                                                               |
| `maxSize`    | 아니요      | 1~64                                 | `64`     | 스택 크기                                                                                                                                                                                      |
| `rarity`     | 아니요      | `common`, `uncommon`, `rare`, `epic` | `common` | 툴팁에 표시되는 이름 색상                                                                                                                                                                      |
| `healAmount` | food, drink | 정수, 닭다리 반 개 단위              | `0`      | 회복하는 허기                                                                                                                                                                                  |
| `saturation` | food, drink | 소수                                 | `0.0`    | 회복하는 포화도                                                                                                                                                                                |
| `oreDict`    | 아니요      | 광석 사전 이름 목록                  | 없음     | 이 변형이 등록되는 광석 사전 이름                                                                                                                                                              |
| `potion`     | food, drink | `potion,duration,amplifier`          | 없음     | 변형을 먹거나 마실 때 적용되는 효과. 네 번째 부분 `true`를 쓰면 환경 효과가 됩니다. 이로운 효과는 툴팁에 이름이 표시됩니다                                                                     |
| `potions`    | food, drink | 객체 목록                            | 없음     | 변형을 먹거나 마실 때 적용되는 여러 효과입니다. 각 항목은 `potion`(효과 이름), `duration`(틱, 기본 `200`), `amplifier`(기본 `0`), `chance`(퍼센트, 기본 `100`; 각 항목이 따로 굴림)을 가집니다 |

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
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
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

`fireSeconds`는 아이템의 타격이 적중할 때마다 대상을 그 초 동안 불태웁니다. 단위는 정수 초이며 `0` 이상입니다. `fireSkips`는 불을 붙이지 않을 몹을 id나 종류로 나열하며(예: `finisher`가 스켈레톤을 대상으로 할 때 `"fireSkips": ["#skeleton"]`), `finisher.targets`처럼 적습니다. `fireSeconds`가 없으면 아무 일도 하지 않으며, 로그에 그렇게 남습니다.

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

`finisher`는 게임 자체의 타격이 적중한 뒤에 마무리 타격을 추가합니다. 게임의 타격은 그대로 유지되어 넉백, 휩쓸기, 내구도 감소가 모두 일어나며, 처치는 여전히 플레이어에게 돌아가므로 경험치와 플레이어 처치 드롭도 평소처럼 나옵니다. 서버 틱이 끝날 때 아직 살아 있는 각 대상은 피해 무적 시간이 초기화되고, `health`와 `damage`를 받아 밀려납니다. 그 전에 죽었거나, 언로드되었거나, 제거된 대상은 건너뜁니다.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| 키           | 필수   | 값                                       | 기본값    | 설명                                                                                                                                                  |
| ------------ | ------ | ---------------------------------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | 예     | 엔티티 ID 목록                           |           | 마무리 타격을 받을 몹. 스켈레톤은 ID로 하나씩 적습니다. `#monster`, `#creature`, `#ambient`, `#water_creature`, `#skeleton` 종류도 사용할 수 있습니다 |
| `health`     | 아니요 | 0보다 큰 실수                            | 없음      | 먼저 대상의 체력을 이 값으로 설정합니다                                                                                                               |
| `damage`     | 아니요 | 0보다 큰 실수                            | 없음      | 그다음 공격자 없이 이 고정 피해를 줍니다                                                                                                              |
| `damageType` | 아니요 | 피해원 이름                              | `generic` | 그 피해의 출처: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, 또는 그 밖의 이름                      |
| `push`       | 아니요 | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | 좌우 어느 쪽으로든 `horizontal`까지, 위쪽으로 `vertical`까지 무작위 충격을 줍니다. 각각 0에서 64 사이입니다                                           |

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

## 유체

*블록과 아이템*

`<namespace>/fluids/*.json`

`name`이 재정의하지 않는 한 파일의 경로가 유체의 레지스트리 이름입니다.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| 키            | 필수   | 값                                   | 기본값             | 설명                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------ | ------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | 아니요 | 문자열                               | 파일 이름          | 유체의 레지스트리 이름                                                                                                                                                                                                                                                                                                                                  |
| `still`       | 아니요 | 텍스처 경로                          | 바닐라 물(정지)    | 정지한 유체의 텍스처                                                                                                                                                                                                                                                                                                                                    |
| `flow`        | 아니요 | 텍스처 경로                          | 바닐라 물(흐름)    | 흐르는 유체의 텍스처                                                                                                                                                                                                                                                                                                                                    |
| `color`       | 아니요 | 16진수 색상                          | 없음               | 그 텍스처에 적용되는 색조                                                                                                                                                                                                                                                                                                                               |
| `bucket`      | 아니요 | 불리언                               | `true`             | `true`: 유체용 양동이를 등록합니다. `false`: 양동이를 등록하지 않습니다                                                                                                                                                                                                                                                                                 |
| `luminosity`  | 아니요 | 0~15                                 | `0`                | 방출하는 빛                                                                                                                                                                                                                                                                                                                                             |
| `density`     | 아니요 | 정수                                 | `1000`             | 음수이면 기체처럼 위로 뜹니다                                                                                                                                                                                                                                                                                                                           |
| `temperature` | 아니요 | 정수, 켈빈                           | `300`              | 물은 300, 용암은 1300                                                                                                                                                                                                                                                                                                                                   |
| `viscosity`   | 아니요 | 정수                                 | `1000`             | 얼마나 느리게 흐르는지. 물은 1000, 용암은 6000                                                                                                                                                                                                                                                                                                          |
| `gaseous`     | 아니요 | 불리언                               | `false`            | `true`: 기체로 취급됩니다. `false`: 기체로 취급하지 않습니다                                                                                                                                                                                                                                                                                            |
| `creativeTab` | 아니요 | 탭 이름                              | 없음               | 양동이가 나타나는 탭입니다. 유체의 블록도 같은 탭에 들어가며, 여기서 지정한 탭을 어떤 파일도 정의하지 않으면 새로 만듭니다                                                                                                                                                                                                                              |
| `rarity`      | 아니요 | `common`, `uncommon`, `rare`, `epic` | `common`           | 유체의 희귀도입니다                                                                                                                                                                                                                                                                                                                                     |
| `overlay`     | 아니요 | 텍스처 경로                          | 없음               | 유리처럼 단단한 면에 닿아 있는 유체의 옆면에 그려지는 텍스처입니다                                                                                                                                                                                                                                                                                      |
| `fillSound`   | 아니요 | 소리 이름                            | 양동이 채우기 소리 | 유체를 떠 올릴 때 재생됩니다. 존재하지 않는 소리는 로그에 기록되고 기본값이 쓰입니다                                                                                                                                                                                                                                                                    |
| `emptySound`  | 아니요 | 소리 이름                            | 양동이 비우기 소리 | 유체를 쏟을 때 재생됩니다. 같은 대체 규칙이 적용됩니다                                                                                                                                                                                                                                                                                                  |
| `isFinite`    | 아니요 | 불리언                               | `false`            | `true`: 월드의 유체는 근원에서 흐르는 대신 고정된 양이 퍼지며 점점 얇아집니다. `block` 설정 중 `potions`, `quantaPerBlock`과 흐름 속도는 적용되지만, [흐름](#흐름), [생명체](#생명체), [떨어진 아이템](#떨어진-아이템), [반응](#반응) 아래의 다른 규칙은 이 유체에 닿지 않습니다. `false`: 일반 유체입니다                                              |
| `block`       | 아니요 | 객체 또는 `false`                    |                    | `false`: 이 유체에는 월드에 블록이 생기지 않습니다. 아래를 참고하세요. 객체이면 유체 블록입니다. `material`(`water`), `flammability`(`0`), `fireSpread`(`0`), `quantaPerBlock`(`0`), `potions`(없음, 그 안에 서 있는 대상에게 주는 효과 목록이며 각각 `potion,duration,amplifier` 형식으로 쓰고 선택 사항인 네 번째 부분 `true`는 환경 효과를 뜻합니다) |
| `requires`    | 아니요 | 모드 id 또는 팩 네임스페이스 목록    | 없음               | 모두 있지 않으면 파일을 건너뜁니다                                                                                                                                                                                                                                                                                                                      |

`"block": false`인 유체는 월드에 블록이 없습니다. 탱크, 제작법, 양동이를 위해 존재하며, 그 양동이는 쏟을 수 없습니다. `block`을 빼거나 객체를 적으면 전과 같이 동작합니다.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

### 흐름

흐름 키는 `block` 안에서 `material` 옆에 둡니다. 빠뜨린 키는 유체 자신의 값을 그대로 유지하므로, 이 키가 하나도 없는 유체는 지금과 같이 흐릅니다.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| 키            | 필수   | 값           | 기본값               | 설명                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------ | ------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | 아니요 | 정수, 1 이상 | `viscosity`에서      | 흐름 단계 사이의 틱 수입니다. 흐름에 한해 `viscosity`보다 우선합니다                                                                                                                                                                                                                                                            |
| `spread`      | 아니요 | 정수, 1~15   | `quantaPerBlock`에서 | 원천이 옆으로 닿는 블록 수입니다. `quantaPerBlock`보다 우선합니다. 최신 버전은 7에서 멈추고 경고를 기록합니다                                                                                                                                                                                                                   |
| `infinite`    | 아니요 | 불리언       | `false`              | `true`이면 흐르는 블록 옆에 원천이 두 개 있고, 그 너머에 고체나 원천이 있으면 새 원천이 생깁니다. `false`이면 새 원천을 만들지 않습니다                                                                                                                                                                                         |
| `byDimension` | 아니요 | 행 목록      | 없음                 | `dimensions`가 맞고, 설정한 경우 `environments`도 맞는 첫 번째 행이 적용됩니다. 각 행에는 `dimensions`가 있어야 하며 `environments`, `flowTicks`, `spread`, `infinite`를 설정할 수 있습니다. 빠뜨린 키는 유체의 값으로 돌아갑니다                                                                                               |
| `rain`        | 아니요 | 객체         | 없음(꺼짐)           | 비가 내리는 바이옴에서 하늘이 트인 곳에 비가 내리면, 이 유체가 흐르는 블록을 수원으로 바꿉니다. 유체 규칙 파일의 `rain`과 같은 항목을 씁니다(`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`). `maxLevel`은 15까지입니다. `material`이 `water` 또는 `lava`인 유체에서 동작합니다 |
| `infiniteIn`  | 아니요 | 객체         | 없음                 | `biomes`와 `dimensions` 중 하나 또는 둘 다입니다. `infinite`가 `false`여도, 흐르는 블록 옆 두 수원이 여기 적은 바이옴이나 차원에서 새 수원을 만들게 합니다. `infinite`에 더해질 뿐이며 없애지는 않습니다                                                                                                                        |

### 생명체

생명체 키는 `block.creatures` 안에 두며, 유체 안에 있는 살아 있는 엔티티에 적용됩니다. 빠뜨린 키는 유체의 물질이 지금 하는 동작을 그대로 유지합니다.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| 키            | 필수   | 값           | 기본값                                  | 설명                                                                                                                                                                                                                                       |
| ------------- | ------ | ------------ | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `damage`      | 아니요 | 실수         | 없음, 용암에서는 4                      | `damageEvery` 틱마다 주는 피해입니다. 용암 물질에서 `damage`나 `fireSeconds`를 설정하면 내장된 용암 화상이 꺼지고, 이 키들만으로 정해집니다                                                                                                |
| `damageEvery` | 아니요 | 정수, 1 이상 | `20`                                    | 타격 사이의 틱 수입니다. 엔티티 자신의 틱 수로 셉니다                                                                                                                                                                                      |
| `damageType`  | 아니요 | 문자열       | `generic`                               | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic` 중 하나입니다. 1.12.2에서는 다른 이름도 그 이름의 피해 근원을 만듭니다. 최신 버전은 피해 유형 ID를 받으며, 모르는 ID는 오류를 기록하고 `generic`을 씁니다 |
| `fireSeconds` | 아니요 | 정수, 0 이상 | `0`, 용암에서는 15                      | 엔티티에 이 초만큼 불을 붙입니다. 화염 면역 엔티티는 건너뜁니다                                                                                                                                                                            |
| `drown`       | 아니요 | 불리언       | 물에서는 `true`, 그 밖에는 `false`      | `true`이면 머리가 유체에 잠길 때 공기가 줄어듭니다. 공기 막대에 표시됩니다. `false`이면 공기가 줄어들지 않습니다                                                                                                                           |
| `swim`        | 아니요 | 불리언       | 물에서는 `true`, 그 밖에는 `false`      | `true`이면 헤엄치는 동작입니다. 물처럼 불을 끄고 낙하 거리도 초기화합니다. `false`이면 이 중 어느 것도 일어나지 않습니다                                                                                                                   |
| `push`        | 아니요 | 실수, 0 이상 | 물에서는 물의 흐름 밀림, 그 밖에는 꺼짐 | 이 배율로 흐름을 따라 엔티티를 밉니다. `0`이면 꺼집니다                                                                                                                                                                                    |
| `drag`        | 아니요 | 실수, 0~1    | 없음                                    | 틱마다 엔티티의 움직임에 곱합니다. `0.6`이면 어느 줄에서든 용암처럼 느려집니다                                                                                                                                                             |

### 떨어진 아이템

아이템 키는 `block.items` 안에 두며, 유체 안에 떨어져 있는 아이템에 적용됩니다. 빠뜨린 키는 유체의 물질이 지금 하는 동작을 그대로 유지합니다.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| 키         | 필수   | 값             | 기본값                               | 설명                                                                                       |
| ---------- | ------ | -------------- | ------------------------------------ | ------------------------------------------------------------------------------------------ |
| `burn`     | 아니요 | 불리언         | 용암에서는 `true`, 그 밖에는 `false` | `true`이면 아이템이 파괴될 때까지 화상 피해를 줍니다. `false`이면 화상 피해가 없습니다     |
| `dissolve` | 아니요 | 실수, 0~1      | `0`                                  | 검사할 때마다 아이템이 파괴될 확률입니다. 아이템이 움직일 때마다 틱당 한 번 검사합니다     |
| `immune`   | 아니요 | 아이템 ID 목록 | 없음                                 | 불타거나 녹지 않는 아이템입니다. 표류와 부력은 여전히 이 아이템들을 움직입니다             |
| `drift`    | 아니요 | 실수           | 없음                                 | 흐름을 따라 추가로 미는 힘입니다. 고인 유체에는 흐름이 없으므로 그곳에서는 효과가 없습니다 |
| `buoyancy` | 아니요 | 실수           | 없음                                 | 틱마다 위쪽 움직임에 더해집니다. `0.05`면 중력을 이깁니다                                  |

26.1.2에서는 키를 아무것도 설정하지 않으면 떨어진 아이템이 유체 안에서 가라앉습니다. 자세한 내용은 「버전별 참고 사항」을 보십시오.

### 반응

반응은 `block.reactions` 안에 규칙의 목록으로 둡니다. 규칙은 유체에 닿아 있는 블록이나 유체를 찾고, 찾으면 무언가를 바꿉니다. 규칙은 목록 순서대로 시도되며, 한 번의 검사에서 발동하는 규칙은 최대 하나입니다. `chance`에서 빗나간 규칙은 다음 규칙에게 기회를 넘깁니다.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

이 예시의 블록 ID는 최신 이름입니다.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| 키               | 필수   | 값                                                  | 기본값       | 설명                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------- | ------ | --------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | 예     | 블록 ID, 유체 ID, `#태그`, 또는 이들의 목록         | 없음         | 유체가 찾는 블록이나 유체입니다. 유체 ID는 그 원천과 흐르는 블록 모두와 맞습니다. 아무것도 가리키지 않는 항목은 오류를 한 번 기록하고, 쓸 수 있는 항목이 없는 규칙은 버려집니다                                                                                                                                                                                                                |
| `faces`          | 아니요 | `down`, `up`, `north`, `south`, `west`, `east` 목록 | 여섯 면 모두 | 유체의 어느 면을 셀지 정합니다. 그 순서에서 처음 맞는 면을 씁니다                                                                                                                                                                                                                                                                                                                              |
| `chance`         | 아니요 | 실수, 0~1                                           | `1`          | 검사할 때마다 굴립니다. 빗나가면 다음 규칙을 시도합니다                                                                                                                                                                                                                                                                                                                                        |
| `interval`       | 아니요 | 정수, 20 이상                                       | 꺼짐         | 고인 접촉을 이 틱 수마다 다시 확인합니다. 없으면 고인 웅덩이는 전혀 반응하지 않습니다. 아래 참고를 보십시오                                                                                                                                                                                                                                                                                    |
| `becomes`        | 아니요 | 블록 상태                                           | 없음         | 닿은 블록이 바뀌는 대상입니다                                                                                                                                                                                                                                                                                                                                                                  |
| `drops`          | 아니요 | 불리언                                              | `false`      | `true`이면 `becomes`가 블록을 바꿀 때 닿은 블록이 아이템을 떨어뜨립니다. `false`이면 아이템을 떨어뜨리지 않습니다                                                                                                                                                                                                                                                                              |
| `source`         | 아니요 | 블록 상태                                           | 없음         | 이 자리가 원천일 때 바뀌는 대상입니다. `minecraft:air`는 유체를 없앱니다                                                                                                                                                                                                                                                                                                                       |
| `flowing`        | 아니요 | 블록 상태                                           | 없음         | 이 자리가 흐르고 있을 때 바뀌는 대상입니다                                                                                                                                                                                                                                                                                                                                                     |
| `explosion`      | 아니요 | 객체                                                | 없음         | 폭발입니다. `power`(0보다 큰 실수, 필수), `fire`(`false`), `grief`(`true`), `at`(`touching` 또는 `self`, 기본값 `touching`). `grief`가 `false`이면 엔티티에는 피해를 주지만 블록은 남깁니다                                                                                                                                                                                                    |
| `sound`          | 아니요 | 소리 ID                                             | 없음         | 그 자리에서 재생됩니다                                                                                                                                                                                                                                                                                                                                                                         |
| `particles`      | 아니요 | 파티클 이름                                         | 없음         | 그 자리에서 서버가 보냅니다                                                                                                                                                                                                                                                                                                                                                                    |
| `function`       | 아니요 | 함수 id 또는 객체                                   | 없음         | 그 자리에서, 그 차원에서, 권한 수준 2로, 출력 없이 실행됩니다. 객체 형식은 `runs`, `script` 또는 `scriptFile`, `args`, `include`를 받으며, 모두 선택 사항입니다. 함수가 먼저 실행되고, 그다음 스크립트가 `pos`와 `state`를 바인딩한 채 실행됩니다([정의 어디에서나 쓰는 스크립트](09-control-1.md#정의-어디에서나-쓰는-스크립트) 참고). 실패한 스크립트는 로그에 남고 아무것도 바꾸지 않습니다 |
| `dimensions`     | 아니요 | 차원 이름 목록                                      | 모두         | 이 차원에서만 규칙을 시도합니다. `byDimension`과 같은 이름입니다                                                                                                                                                                                                                                                                                                                               |
| `environments`   | 아니요 | 환경 이름 목록                                      | 모두         | 이 환경 중 하나가 유체 위치에서 활성일 때만 규칙을 시도합니다. `dimensions`도 설정하면 둘 다 맞아야 합니다                                                                                                                                                                                                                                                                                     |
| `respectsClaims` | 아니요 | 불리언                                              | `false`      | `true`: 반응이 클레임된 청크에는 아무것도 놓지 않습니다                                                                                                                                                                                                                                                                                                                                        |

`becomes`, `source`, `flowing`, `explosion`, `sound`, `particles`, `function` 중 어느 것도 없는 규칙은 오류와 함께 버려집니다.

고인 웅덩이는 규칙이 `interval`을 설정하지 않으면 반응하지 않습니다. 설정이 없으면 유체가 흐를 때, 놓일 때, 이웃이 바뀔 때 규칙을 검사하는데, 웅덩이에 맞대어 놓은 블록에는 이것으로 충분합니다. `interval`이 있으면 서버는 랜덤 틱으로 고인 접촉을 찾아 감시 목록에 넣고, 접촉이 사라질 때까지 `interval` 틱마다 하나씩 다시 확인합니다. 월드를 불러올 때 이미 있던 접촉은 평균 약 1365틱(68초) 뒤에 찾습니다. 랜덤 틱에는 가까이 있는 플레이어가 필요하며, `randomTickSpeed`가 0이면 찾기가 멈춥니다. 감시 목록은 저장되지 않으므로 재시작 후 다시 찾기 시작합니다.

반응은 틱마다 초기화되는 예산을 씁니다. 기본값은 청크당 16포인트, 차원당 256포인트이며, 둘 다 설정 파일에서 정합니다. 블록 변경은 1, 함수는 4, 폭발은 16을 씁니다. 예산을 넘은 검사는 다음 틱에 다시 시도됩니다. 전체 예산보다 비용이 큰 반응은, 아직 아무것도 쓰지 않은 청크에서 혼자 실행됩니다. 감시 목록이 가득 차면(기본 차원당 4096) 그 검사는 버려지고, 세션마다 경고가 한 번 기록됩니다. 설정으로 이 한도를 올리거나 내릴 수 있습니다.

`#`로 시작하는 이름은 태그입니다. 최신 버전에서는 `#minecraft:logs`처럼 블록 태그와 맞습니다. 1.12.2에는 블록 태그가 없으므로, 거기서 `#`은 대신 광석 사전 이름으로 읽히고, 작은 표가 대응하는 바닐라 태그를 바꿉니다. 예를 들어 `#minecraft:logs`는 `logWood`가 됩니다. 알 수 없는 `#`은 오류를 기록하고 아무것과도 맞지 않습니다.

### 물과 용암의 규칙

`<namespace>/fluid_rules/*.json`

이 파일은 Mixin 없이 바닐라 물이나 용암에 반응을 붙입니다. `fluid` 키가 유체를 정하고(`minecraft:water` 또는 `minecraft:lava`), `reactions`에는 위 반응 표와 같은 목록을 씁니다. 바닐라 유체에 대한 규칙에는 `interval`이 없습니다. RDPL이 그 유체들에 쓸 수 있는 타이머를 갖고 있지 않기 때문입니다. 규칙은 접촉이 생기거나 바뀔 때 발동합니다. 바닐라 자체의 물과 용암 섞임이 먼저 실행되며, 팩은 이를 막을 수 없습니다.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

팩의 유체가 자기 접촉을 위해 이 파일을 필요로 하지는 않습니다. 그 유체 자신의 `reactions`가 이미 닿는 바닐라 유체를 지정하고 있습니다.

`rain`을 쓰면 비가 얕은 물을 원천으로 바꿉니다. 바닐라가 눈이나 가마솥을 위해 열을 고를 때마다, 그 열이 플레이어 근처의 로드된 청크에 있고 그곳에 비가 내리고 있으면, 그 열 맨 위의 흐르는 물이 하늘이 트인 곳에서 원천이 될 수 있습니다. 여러 파일이 `rain`을 가지고 있으면, 열과 맞는 첫 번째 파일이 결정합니다.

이 규칙들은 `vanillaClients`와 함께 작동합니다. 서버 쪽 상태일 뿐이므로, 일반 클라이언트는 팩에서 아무것도 필요로 하지 않습니다. 서버가 등록하지 않은 블록을 이름으로 지정한 규칙은 그 오류와 함께 버려집니다.

| 키                    | 필수   | 값                 | 기본값        | 설명                                                                                                                                                                                                                                 |
| --------------------- | ------ | ------------------ | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | 아니요 | 객체               | 없음 (바닐라) | `fluid`는 `minecraft:water`여야 합니다. 흐르는 블록 옆의 원천 두 개는 나열한 장소에서만 세 번째 원천을 만들고, 다른 곳에서는 절대 만들지 않습니다. 키를 빼면 어디서나 바닐라 규칙입니다. 용암 파일은 이 키를 오류와 함께 무시합니다. |
| `infinite.biomes`     | 아니요 | 텍스트 목록        | 모든 바이옴   | 바이옴 ID, 또는 `#`에 이어서 BiomeDictionary 유형(예: `#OCEAN`)입니다.                                                                                                                                                               |
| `infinite.dimensions` | 아니요 | 텍스트 목록        | 모든 차원     | `byDimension`과 같은 이름입니다. 두 목록을 모두 주면 그 장소는 둘 다와 맞아야 합니다.                                                                                                                                                |
| `rain`                | 아니요 | 객체               | 없음 (꺼짐)   | `fluid`는 `minecraft:water`여야 합니다. 위에서 설명한 대로, 비가 내리는 동안 흐르는 물을 원천으로 바꿉니다. 용암 파일은 이 키를 오류와 함께 무시하고, 그 안의 알 수 없는 키는 오류와 함께 항목을 버립니다.                           |
| `rain.biomes`         | 아니요 | 텍스트 목록        | 모든 바이옴   | `infinite.biomes`와 같습니다.                                                                                                                                                                                                        |
| `rain.dimensions`     | 아니요 | 텍스트 목록        | 모든 차원     | `infinite.dimensions`와 같습니다.                                                                                                                                                                                                    |
| `rain.chance`         | 아니요 | 1 이상의 정수      | 160           | 선택된 열 중 이 수만큼에 하나가 변환됩니다. 낮을수록 빠릅니다. 1이면 선택된 열 모두가 변환됩니다.                                                                                                                                    |
| `rain.maxLevel`       | 아니요 | 1부터 7까지의 정수 | 4             | 레벨 1부터 이 레벨까지의 흐르는 물이 변환됩니다. 레벨 1은 원천 옆에 있고 7은 가장 얇은 가장자리입니다. 떨어지는 물은 절대 변환되지 않습니다.                                                                                         |
| `rain.minHeight`      | 아니요 | 정수               | 없음          | 물 블록이 있을 수 있는 가장 낮은 Y입니다.                                                                                                                                                                                            |
| `rain.maxHeight`      | 아니요 | 정수               | 없음          | 물 블록이 있을 수 있는 가장 높은 Y입니다.                                                                                                                                                                                            |
| `rain.seaLevel`       | 아니요 | true 또는 false    | false         | `true`이면 월드의 해수면 이하에 있는 물만 변환됩니다. `false`이면 어느 높이의 물이든 변환됩니다.                                                                                                                                     |
| `rain.inClaims`       | 아니요 | true 또는 false    | true          | `true`이면 클레임 안의 물도 다른 물과 똑같이 변환됩니다. `false`이면 클레임 안의 물은 절대 변환되지 않습니다.                                                                                                                        |

### 버전별 참고 사항

- **도달 거리.** 1.12.2는 `spread`를 15까지 받습니다. 최신 버전은 7에서 멈추고 경고를 한 번 기록합니다. 최신 버전의 유체 수위는 8단계뿐이기 때문입니다.
- **용암 속 아이템.** 1.12.2에서는 용암 물질 유체에 떨어진 아이템이 타면서 튀고, 불타는 소리가 납니다. 최신 버전에서는 튀지 않습니다.
- **가라앉는 아이템.** 1.12.2와 26.1.2에서는 키를 아무것도 설정하지 않으면 떨어진 아이템이 유체 안에서 가라앉습니다. 1.20.1, 1.21.1, 26.2에서는 천천히 뜹니다. `buoyancy`를 설정하면 모든 줄이 같아집니다.
- **움직임 키.** `drag`, `drift`, `buoyancy`는 게임 자체의 유체 코드가 아니라 모드가 모든 줄에서 적용합니다. `push`도 1.12.2에서는 모드가 적용하며, 최신 버전에서는 유체의 흐름을 정합니다. 팩이 다른 클라이언트는 어떤 콘텐츠가 어긋날 때와 마찬가지로 위치가 되돌아가는(러버밴딩) 현상을 겪습니다.
- **용암 유체와 움직임.** 1.12.2에서는 용암 유체가 용암 물리 법칙으로 생물을 움직입니다. 다만 연소를 대체하는 생물 또는 아이템 키가 있으면 육지에서처럼 움직입니다. 최신 버전에서는 물이 아닌 모든 유체에서 생물이 물 물리 법칙으로 움직입니다.
- **유체 안의 시야.** 머리가 유체에 잠기면, 용암 물질은 시야를 약 1블록까지 흐리게 하고, 그 밖의 물질은 약 20블록까지 흐리게 합니다. `drown`이 켜져 있거나, 물 물질에서 `drown`을 빠뜨린 경우 수중 오버레이가 그려집니다.

## 재질, 탭, 소리, 광석 사전

*블록과 아이템*

`<namespace>/materials/*.json`

파일의 경로가 재질의 이름이며, 도구나 방어구 아이템이 `material`에서 이 이름을 지정합니다.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| 키               | 필수   | 값                           | 기본값                  | 설명                                                                                                                                                  |
| ---------------- | ------ | ---------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | 아니요 | 0 이상의 정수                | `1`                     | 도구 등급. 0 나무, 1 돌, 2 철, 3 다이아몬드이며, 더 높은 등급은 더 높은 값을 요구하는 모드 블록이나 팩 블록을 캘 수 있습니다                          |
| `durability`     | 아니요 | 정수                         | `250`                   | 부서지기 전까지의 사용 횟수                                                                                                                           |
| `efficiency`     | 아니요 | 소수                         | `6.0`                   | 채굴 속도. 다이아몬드는 8                                                                                                                             |
| `damage`         | 아니요 | 소수                         | `2.0`                   | 공격 피해 보너스                                                                                                                                      |
| `enchantability` | 아니요 | 정수                         | `14`                    | 마법 부여의 질. 금은 22                                                                                                                               |
| `repairItem`     | 아니요 | 아이템 이름, 또는 `#oreName` | 없음                    | 모루에서 수리하는 데 쓰는 것. `#`으로 시작하는 값은 광석 사전 이름이므로, 그 이름으로 등록된 아이템이면 무엇이든 수리에 쓸 수 있습니다(`#netherStar`) |
| `reduction`      | 아니요 | 정수 네 개의 목록            |                         | 방어 점수, 부츠, 레깅스, 흉갑, 투구 순서                                                                                                              |
| `toughness`      | 아니요 | 소수                         | `0.0`                   | 다이아몬드처럼 방어 강도                                                                                                                              |
| `equipSound`     | 아니요 | 소리 이름                    | `item.armor.equip_iron` | 방어구를 착용할 때 나는 소리                                                                                                                          |
| `armorTexture`   | 아니요 | 텍스처 접두사                | 파일 이름               | 착용한 방어구 텍스처                                                                                                                                  |
| `requires`       | 아니요 | 문자열 목록                  | 없음                    | 모두 있어야 하는 모드 ID, 팩 네임스페이스 또는 `config:` 옵션입니다. 하나라도 없으면 파일을 건너뜁니다                                                |

### 크리에이티브 탭

*재질, 탭, 소리, 광석 사전*

`<namespace>/tabs/*.json`

`label`이 재정의하지 않는 한 파일의 경로가 탭의 이름이며, 블록, 아이템, 유체가 `creativeTab`에서 이 이름을 지정합니다.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| 키         | 필수   | 값          | 기본값    | 설명                                                                                                                     |
| ---------- | ------ | ----------- | --------- | ------------------------------------------------------------------------------------------------------------------------ |
| `label`    | 아니요 | 문자열      | 파일 이름 | 탭의 id. 블록과 아이템이 `creativeTab`에서 이를 지정하며, 표시되는 이름은 언어 파일의 `itemGroup.<label>`에서 가져옵니다 |
| `icon`     | 아니요 | 아이템 이름 | 없음      | 탭에 표시되는 아이템                                                                                                     |
| `requires` | 아니요 | 문자열 목록 | 없음      | 모두 있어야 하는 모드 ID, 팩 네임스페이스 또는 `config:` 옵션입니다. 하나라도 없으면 파일을 건너뜁니다                   |

탭은 서버가 시작될 때 한 번 읽히므로, 바꾸면 재시작해야 합니다. `/rdpl reload`도 `/rdplserver reload`도 다시 읽지 않습니다.

### 소리

*재질, 탭, 소리, 광석 사전*

`<namespace>/sounds/*.json`

파일 이름은 마음대로 정할 수 있고 폴더만 읽으며, 여러 파일이 겹쳐 적용됩니다.

여기의 파일은 파일 이름과 같은 이름의 소리 이벤트를 등록하며, 파일의 내용은 읽지 않습니다. 오디오는 팩 자체의 바닐라 형식 `assets/<namespace>/sounds.json`에서 가져오므로 둘 다 제공하세요.

소리는 서버가 시작될 때 한 번 읽히므로, 바꾸면 재시작해야 합니다. `/rdpl reload`도 `/rdplserver reload`도 다시 읽지 않습니다.

### 광석 사전

*재질, 탭, 소리, 광석 사전*

`<namespace>/oredict/*.json`

파일 이름은 마음대로 정할 수 있고 폴더만 읽으며, 여러 파일이 겹쳐 적용됩니다.

이미 존재하는 아이템에 광석 사전 이름을 추가합니다. 모든 키는 광석 사전 이름이고 값은 그 이름으로 등록되는 아이템이므로, 파일에는 고정된 키가 없습니다. 팩 자체의 블록과 아이템은 대신 변형의 `oreDict`에 자신의 이름을 지정합니다.

`-`로 시작하는 키는 추가 대신 제거합니다. `"-ingotCopper": ["thermalfoundation:material:128"]`은 그 아이템을 해당 이름에서 빼고, `["*"]`는 그 이름을 비웁니다. 그 이름을 쓰던 레시피는 즉시 그 아이템과 일치하지 않게 되며, 그것이 의도입니다. 아무것도 등록하지 않은 이름과 그 이름이 가지고 있지 않은 아이템은 오류와 함께 거부됩니다. 바닐라가 `plankWood`를 등록하듯 모든 메타데이터로 등록된 항목은 어떤 메타데이터를 지정하든 통째로 제거되며 로그에 그 사실이 남습니다. 같은 뜻임을 분명히 하려면 `:*`를 붙여 지정하세요.

**패턴으로 복사하기.** `tag` 키가 있는 파일은 이름을 나열하지 않습니다. 등록 이름이 패턴과 맞는 모든 아이템을 하나의 광석 사전 이름에 추가하므로, 팩은 구성원을 하나하나 적지 않고도 이름을 채울 수 있습니다. 이 파일의 다른 키는 광석 사전 이름으로 읽지 않습니다.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| 키         | 필수   | 값             | 기본값 | 설명                                                                                                                                                                                                                                                                  |
| ---------- | ------ | -------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | 예     | 광석 사전 이름 |        | 아이템을 받을 이름입니다. `forge:ingots/copper`처럼 콜론이 있는 이름은 광석 사전 이름이 있으면 그 이름으로 바뀝니다. 없으면 이 버전에 광석 사전 이름이 없다고 로그에 남기고 파일은 무시합니다                                                                         |
| `matches`  | 예     | 정규 표현식    |        | 각 아이템의 등록 이름 `namespace:path`에 대해 검색으로 시험하는 자바 패턴입니다. `^`로 시작하거나 `$`로 끝나지 않으면 이름 어디에서든 맞습니다. 패턴이 없거나 올바른 식이 아니면 파일은 무시되고 로그에 그렇게 남습니다                                               |
| `from`     | 아니요 | 광석 사전 이름 | 없음   | 이 이름 아래에 이미 등록된 아이템만 복사하며, 그 자리에서 가진 메타데이터와 함께 복사합니다. 빼면 게임의 모든 아이템을 시험하고, 맞는 아이템은 모든 메타데이터에 대해 `tag`에 합류합니다. 구성원이 없는 `from` 이름은 로그에 오류를 남기고 아무것도 복사하지 않습니다 |
| `requires` | 아니요 | 문자열 목록    | 없음   | 모두 있어야 하는 모드 ID, 팩 네임스페이스 또는 `config:` 옵션입니다. 하나라도 없으면 파일을 건너뜁니다                                                                                                                                                                |

이 복사는 모든 모드가 아이템을 등록한 뒤, 위의 일반 파일을 적용한 뒤에 한 번 실행됩니다. 아무것도 맞지 않는 패턴은 경고로 기록되며 그 파일은 아무 일도 하지 않습니다. 설정의 `content.oreDictionary`는 이 폴더 전체를 끕니다.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| 키                  | 필수   | 값               | 기본값 | 설명                                                                      |
| ------------------- | ------ | ---------------- | ------ | ------------------------------------------------------------------------- |
| 광석 사전 이름      | 예     | 아이템 이름 목록 |        | 그 이름으로 등록되는 아이템. 메타데이터는 세 번째 부분, `"mypack:ruby:1"` |
| `_`로 시작하는 이름 | 아니요 | 아무 값          |        | 건너뜁니다. 파일에 자기 자신을 위한 메모를 남길 수 있습니다               |

광석 사전은 서버가 시작될 때 한 번 읽히므로, 바꾸면 재시작해야 합니다. `/rdpl reload`도 `/rdplserver reload`도 다시 읽지 않습니다.

## 속성 재정의

*블록과 아이템*

`<namespace>/overrides/<target>/<name>.json`

경로가 대상을 지정합니다. `overrides/` 뒤의 모든 부분이 변경할 블록, 아이템, 물약 유형의 네임스페이스와 이름입니다.

다른 모든 곳에서는 팩이 파일을 교체하거나 추가합니다. 재정의는 둘 다 하지 않고, 이미 존재하는 바닐라나 모드의 블록, 아이템, 물약 유형의 속성을 파일은 건드리지 않은 채 바꿉니다. 경로가 대상을 지정하므로 `overrides/minecraft/stone.json`은 `minecraft:stone`을 바꾸고, `overrides/tconstruct/<name>.json`은 그 모드의 블록을 같은 방식으로 바꿉니다.

재정의 파일은 경로 대신 선택자를 쓸 수 있습니다: `"items": [...]`, `"blocks": [...]` 또는 `"fluids": [...]`입니다. 선택자가 있으면 경로는 대상을 정하지 않고 파일 이름 역할만 합니다. 아이템 키는 선택된 모든 아이템에, 블록 키는 선택된 모든 블록에, [유체 키](#유체-속성)는 선택된 모든 유체에 닿습니다. 아이템과 블록 항목은 아이템 선택자와 같은 형식을 씁니다. id, `ns:*`, `ns:id:meta`, `#ore`, `@tab:<name>`입니다. `effects`는 경로로만 쓸 수 있어서, 선택자 파일에 있으면 오류와 함께 무시됩니다. `weight`는 각 아이템 자체의 id를 기준으로 하므로 선택자와도 동작합니다.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 작성합니다.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### 블록 속성

*속성 재정의*

모든 키는 선택 사항이며 파일은 지정한 것만 바꾸므로, `overrides/minecraft/stone.json`에 `hardness`, `light`, `soundType`만 있으면 돌이 거의 즉시 캐지고, 빛나며, 유리 같은 소리가 납니다. 파일 하나에 블록, 아이템, 물약 키를 함께 담을 수 있습니다. 대상이 블록일 때는 다음이 적용됩니다.

| 키              | 값                                 | 설명                                                                                                                                                                                                     |
| --------------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | 소수                               | 채굴 시간, 블록 정의가 받는 값과 같습니다                                                                                                                                                                |
| `resistance`    | 소수                               | 폭발 저항                                                                                                                                                                                                |
| `slipperiness`  | 소수                               | `0.6`은 일반 땅, `0.98`은 얼음                                                                                                                                                                           |
| `light`         | `0`~`15`                           | 방출하는 빛                                                                                                                                                                                              |
| `lightOpacity`  | `0`~`255`                          | 블록이 막는 빛의 양                                                                                                                                                                                      |
| `soundType`     | 소리 유형 중 하나                  | 걷기, 설치, 파괴 소리                                                                                                                                                                                    |
| `harvestTool`   | 도구 종류                          | 캐는 데 쓰는 것. `harvestToolLevel`(기본값 `0`)이 등급을 정합니다                                                                                                                                        |
| `flammability`  | 정수                               | 얼마나 쉽게 타서 없어지는지. `fireSpread`(기본값 `5`)는 불이 얼마나 쉽게 번지는지                                                                                                                        |
| `blocksSpawns`  | 객체                               | 블록 정의의 [스폰 방패](03-blocks-and-items-1.md#스폰과-날씨-차단)와 같은 `radius`, `mobs`, `entities`로, 블록 주변의 자연 스폰을 막습니다. 블록 자체 정의가 설정한 방패는 이것으로 바뀝니다             |
| `blocksWeather` | 객체                               | 블록 정의의 [날씨 방패](03-blocks-and-items-1.md#스폰과-날씨-차단)와 같은 `radius`로, 블록 주변의 비와 눈을 막습니다. 블록 자체 정의가 설정한 방패는 이것으로 바뀝니다                                   |
| `randomTick`    | 객체                               | 블록이 무작위 틱에 다른 블록으로 바뀝니다. `becomes`, `chance`, `sound`는 블록 정의의 [`randomTick`](03-blocks-and-items-1.md#파일-키)과 같습니다. 블록 자체의 무작위 틱이 있으면 그것이 먼저 실행됩니다 |
| `collision`     | `false` 또는 0~1 사이 숫자 여섯 개 | 엔티티가 부딪히는 상자를 바꿉니다. 블록 정의의 [`collision`](03-blocks-and-items-1.md#파일-키)과 같이 씁니다. `false`이면 통과합니다. 펜스, 계단, 판유리처럼 자체 상자를 만드는 블록에서도 동작합니다    |
| `speedFactor`   | 0 이상의 숫자                      | 엔티티가 블록 위에 있는 매 틱마다 속도에 이 값을 곱합니다. 블록 정의의 [`speedFactor`](03-blocks-and-items-1.md#파일-키)와 같습니다                                                                      |
| `jumpFactor`    | 0 이상의 숫자                      | 블록에서 뛰어오르는 몹이나 플레이어의 점프에 곱해집니다. 블록 정의의 [`jumpFactor`](03-blocks-and-items-1.md#파일-키)와 같습니다                                                                         |
| `creativeTab`   | 탭 이름                            | 블록을 그 탭으로 옮깁니다                                                                                                                                                                                |

### 아이템 속성

*속성 재정의*

대상이 아이템일 때는 다음이 적용됩니다.

| 키               | 값                                                     | 설명                                                                                                                                                                                                                                                                                                   |
| ---------------- | ------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `maxStackSize`   | `1`~`64`                                               | 스택 크기                                                                                                                                                                                                                                                                                              |
| `maxDamage`      | 정수                                                   | 내구도                                                                                                                                                                                                                                                                                                 |
| `containerItem`  | 아이템 이름                                            | 양동이처럼 제작대에 남는 아이템                                                                                                                                                                                                                                                                        |
| `food`           | 객체                                                   | 아이템을 먹을 수 있게 합니다. 아래를 참고하세요                                                                                                                                                                                                                                                        |
| `weight`         | 0 이상의 숫자                                          | 이 아이템(블록이면 그 블록의 아이템)이 들고 다니는 무게. 무게 파일의 단위로 표시합니다. 모든 무게 파일 항목보다 우선합니다. [아이템 무게](04-crafting-loot-and-trade.md#아이템-무게) 참고                                                                                                              |
| `fireResistant`  | `true` 또는 `false`                                    | 떨어진 이 아이템은 불이나 용암에 타지 않습니다. 팩 아이템의 값을 이 키 하나에 대해서만 바꿉니다                                                                                                                                                                                                        |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` 또는 채팅 색상    | 팩 아이템의 `rarity`를 이 키 하나에 대해서만 바꿉니다. 변형마다 가진 `rarity`보다 우선합니다. 알 수 없는 이름은 오류를 기록하고 아이템은 `common`이 됩니다                                                                                                                                             |
| `rarityWhen`     | 객체 목록                                              | 스택의 데이터나 메타데이터에 따른 희귀도로, [아이템 파일](#아이템-파일-키)과 같은 형식으로 씁니다. 이 항목들은 팩 아이템 자체의 것보다 먼저 시도됩니다                                                                                                                                                 |
| `glint`          | `true` 또는 `false`                                    | 인챈트 광택을 강제로 켜거나 끕니다                                                                                                                                                                                                                                                                     |
| `full3d`         | `true` 또는 `false`                                    | `true`이면 도구처럼, `false`이면 일반 아이템처럼 듭니다                                                                                                                                                                                                                                                |
| `enchantability` | 정수, 0 이상                                           | 테이블이 이 아이템에 주는 마법 부여의 수준입니다. 모든 아이템에 적용됩니다. 금은 22입니다                                                                                                                                                                                                              |
| `creativeTab`    | 탭 이름                                                | 아이템을 그 탭으로 옮깁니다                                                                                                                                                                                                                                                                            |
| `harvestLevels`  | 도구 종류에서 레벨로의 객체                            | 이름을 붙인 도구 종류마다 아이템의 수확 레벨을 정합니다. 예를 들어 `pickaxe`처럼 씁니다                                                                                                                                                                                                                |
| `attributes`     | 객체                                                   | 팩 아이템의 `attributes`를 이 키 하나에 대해서만 바꿉니다. 아이템 파일과 같은 형식을 받습니다. `{"generic.attackDamage": 4}`, 또는 `amount`, `operation`(`0`~`2`), `slot`(`mainhand`, `offhand`, `feet`, `legs`, `chest`, `head`)을 쓰는 긴 형식입니다. 슬롯을 적지 않으면 아이템의 기본 슬롯을 씁니다 |
| `repair`         | `false`, 또는 아이템 id, `ns:id:meta`, `#ore` 또는 `*` | 팩 아이템의 `repair`를 이 키 하나에 대해서만 바꿉니다. `false`이면 모루 수리를 막습니다. `true` 또는 빈 문자열은 오류를 기록하고 수리 규칙은 그대로 둡니다                                                                                                                                             |

블록이면서 아이템인 이름, 즉 설치할 수 있는 모든 블록의 아이템은 파일 하나에서 두 그룹을 모두 받습니다.

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

`overrides/minecraft/planks.json`에서 이렇게 하면 나무 판자가 흙만큼 빠르게 캐지고 먹을 수 있게 됩니다. `food`는 `heal`(`1`), `saturation`(`0.6`), `alwaysEdible`(`false`, `true`이면 허기 막대가 가득 차 있어도 먹을 수 있음), `effects`를 받으며, `effects`의 항목은 물약 유형과 똑같이 작성합니다. 이미 음식인 아이템은 새 `heal`, `saturation`, `alwaysEdible`을 받으며, 그런 아이템의 `effects`는 지원되지 않고 로그에 그 사실이 남습니다. 먹을 수 있게 된 아이템이 블록을 설치하는 경우에는 블록을 조준하면 설치되므로 먹으려면 하늘을 조준하세요. 이것은 버그가 아니라 바닐라의 사용 순서입니다.

### 유체 속성

*속성 재정의*

`fluids` 목록이 있는 파일은 이미 있는 유체를 바꿉니다. 목록에는 유체 이름을 적거나, 모든 유체를 뜻하는 `*`를 씁니다. 아래 키는 이런 파일에서만 적용됩니다:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| 키                | 값                                       | 역할                                                        |
| ----------------- | ---------------------------------------- | ----------------------------------------------------------- |
| `temperature`     | 정수, 켈빈                               | 유체의 온도입니다                                           |
| `density`         | 정수                                     | 음수이면 위로 떠오릅니다                                    |
| `viscosity`       | 정수                                     | 얼마나 느리게 흐르는지입니다                                |
| `luminosity`      | `0`부터 `15`까지                         | 내보내는 빛의 세기입니다                                    |
| `gaseous`         | `true` 또는 `false`                      | 기체로 취급할지 여부입니다                                  |
| `color`           | 16진수 색상                              | 유체의 색조입니다                                           |
| `rarity`          | `common`, `uncommon`, `rare` 또는 `epic` | 유체의 희귀도입니다                                         |
| `unlocalizedName` | 텍스트                                   | 유체를 표시할 이름으로, 언어 키 `fluid.<text>`에서 읽습니다 |

### 물약 유형 효과

*속성 재정의*

파일 최상위의 `effects`는 물약 유형의 효과 목록을 통째로 다시 씁니다.

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

`overrides/minecraft/swiftness.json`에서 신속의 물약은 이제 공중 부양을 부여합니다. 각 항목은 `potion`(필수), `duration`(`3600`), `amplifier`(`0`), `ambient`(`false`), `showParticles`(`true`)를 받으며 `potion_types/`와 같고, 목록은 비어 있을 수 없습니다.

### 다른 모드, 리로드, 제한

*속성 재정의*

다른 모드가 소유한 대상은 `requires`에 그 모드를 넣어 두면 좋습니다. 그러면 모드가 설치되어 있지 않을 때 대상이 없다고 보고되지 않고 파일이 조용히 건너뛰어집니다.

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

재정의는 실시간으로 적용됩니다. 원래 값은 첫 변경 전에 기억되므로, 팩을 비활성화하고 `/rdpl reload`를 실행하면 모든 것이 원래대로 돌아가며 재시작이 필요 없고, 월드에 들어올 때마다 같은 일이 일어납니다. 대상마다 파일은 하나입니다. 두 팩이 같은 것을 재정의하면 나중 팩의 파일이 앞의 파일을 통째로 교체하며 로그에 그 사실이 남습니다.

`randomTick`도 마찬가지입니다. 리로드로 추가되거나 제거된 규칙은 바로 적용되며, 이미 로드된 청크와 새로 로드되는 청크 모두에 적용됩니다.

알아 둘 한계가 둘 있습니다. 자체 코드가 속성을 계산하는 블록이나 아이템은 그 뒤의 필드를 무시하므로 재정의는 적용되지만 아무것도 바뀌지 않습니다. 바닐라에서는 계단의 폭발 저항에서만 이렇지만 모드는 어디서든 그럴 수 있습니다. 그리고 먹을 수 있게 만든 아이템은 자체 우클릭 동작이 없는 아이템에서만 작동하며, 사용할 때 이미 무언가를 하는 아이템은 계속 그 동작을 합니다.

재정의는 채굴 속도, 빛, 먹기가 모두 플레이어의 화면에서 일어나므로 서버뿐 아니라 클라이언트에도 팩이 필요하며, 따라서 서버 측 팩에는 맞지 않습니다. `content` 설정 카테고리의 `overrides`는 이 폴더를 완전히 끕니다.

**`/rdplserver reload`가 다시 읽는 것.** 실행 중인 월드에서 다시 읽는 폴더입니다: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness`(그룹이며, 블록을 바꾸는 월드 생성 단계는 아닙니다), `raids`, `ranks`, `fluids`(바닐라 유체 규칙), `orders`, `disabled`(숨기거나 막는 아이템과 블록이며, 이미 제거된 조합법은 아닙니다), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights`, 그리고 몹 드롭입니다. 팩 변경으로만 조건이 참이 되는 핸들러는 리로드 끝에 등록됩니다. `weights`를 비우면 모든 클라이언트의 무게 표시가 한 번에 지워집니다.

**재시작이 필요한 것.** `materials`, `tabs`, `sounds`, `oredict`, 컨테이너, 포트웨이, 업그레이드의 블록과 아이템 파일, `entities`(엔티티 변형), 교역 게이트의 데이터, 월드 생성의 경도 블록 교체, 비활성 파일이 이미 제거한 조합법과 채워진 생성기, `worldgen` 아래의 모든 것, 그리고 `celestial`, `dimensions`, 스테이션 파일입니다. 이 중 하나를 바꾸고 리로드해도 서버를 다시 시작하기 전까지는 아무 일도 없습니다.

## 경도 그룹

*블록과 아이템*

`<namespace>/hardness/*.json`

파일의 경로는 로그에서 그룹의 이름으로만 쓰이고 다른 용도는 없으므로, 여러 파일이 겹쳐 적용됩니다.

블록 그룹에 블록 위치마다 굴린 채굴 시간 배율을 부여합니다. 블록 자체는 절대 바뀌지 않습니다. 아무것도 등록되지 않고 월드에 아무것도 기록되지 않으며, 팩 없이 연 월드는 일반 바닐라입니다.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### 채굴과 발파

*경도 그룹*

| 키                | 필수   | 값                                   | 기본값    | 설명                                                                                                                                                                                                                                |
| ----------------- | ------ | ------------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | 예     | 블록 이름 또는 객체 목록             |           | 그룹. 월드젠 `replace`와 같은 세 가지 형식                                                                                                                                                                                          |
| `except`          | 아니요 | 블록 이름 또는 객체 목록             | 없음      | `blocks`에 무엇이 있든 그룹에서 다시 뺍니다                                                                                                                                                                                         |
| `miningTime`      | 아니요 | 숫자, 또는 `min`과 `max`가 있는 객체 | `1.0`     | 블록을 부수는 데 몇 배 더 오래 걸리는지. 플레이어와 `digs` 몹 모두에 적용됩니다                                                                                                                                                     |
| `blastResistance` | 아니요 | 숫자, 또는 `min`과 `max`가 있는 객체 | `1.0`     | 블록의 폭발 저항에 곱합니다                                                                                                                                                                                                         |
| `buckets`         | 아니요 | 1~256                                | `10`      | 범위를 몇 단계로 나눌지                                                                                                                                                                                                             |
| `minHeight`       | 아니요 | 정수                                 | `0`       | 이보다 아래에서는 굴림이 가장 단단한 단계입니다                                                                                                                                                                                     |
| `maxHeight`       | 아니요 | 정수                                 | `255`     | 이보다 위에서는 굴림이 가장 단단한 단계입니다                                                                                                                                                                                       |
| `unbreakable`     | 아니요 | 불리언                               | `false`   | `true`이면 `miningTime`이 무엇이든 생존과 모험 모드의 플레이어와 `digs` 몹은 그룹의 블록을 부수지 못합니다. 창의 모드는 여전히 부술 수 있고, 폭발은 `blastResistance`를 따릅니다. `false`이면 `miningTime`이 정한 속도로 부서집니다 |
| `field`           | 아니요 | 객체                                 | 아래 참고 | 굴림이 뭉치는 모양                                                                                                                                                                                                                  |
| `requires`        | 아니요 | 모드 id 또는 팩 네임스페이스 목록    | 없음      | 모두 있지 않으면 파일을 건너뜁니다                                                                                                                                                                                                  |

숫자 하나는 그룹의 모든 블록에 같은 배율을 주며 아무것도 굴리지 않습니다. `min`과 `max`는 위치마다 굴립니다. 필드가 비어 있는 곳에서는 `max`, 덩어리 한가운데에서는 `min`이며, 그 사이의 단계는 `buckets`가 정합니다.

### 모험 모드 채굴과 해금

*경도 그룹*

| 키            | 필수   | 값               | 기본값  | 설명                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | ------ | ---------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | 아니요 | 불리언           | `false` | `true`이면 블록을 다 캐도 그 자리에 남습니다. 드롭, 경험치, 도구 마모, 부수는 소리는 모두 일어나고 블록은 다시 캘 수 있도록 남으므로, 이 그룹은 `miningTime`이 정하는 속도로 끝없이 캘 수 있는 광맥이 됩니다. `block_break` 스크립트 이벤트가 드롭보다 먼저 발생하며, 이를 취소하는 스크립트는 아무것도 드롭되지 않은 채 채굴을 멈춥니다. 크리에이티브는 평소처럼 제거합니다. `false`이면 블록은 평소처럼 캐져서 사라집니다  |
| `adventure`   | 아니요 | 객체             | 없음    | 아무것도 부수어지지 않는 모험 모드에서 이 그룹을 부술 수 있는 대상. `tools`는 그중 하나를 손에 들어야 하는 아이템 목록이며, 비어 있으면 무엇을 들어도 됩니다. `teams`, `players`, `entities`는 누구인지를 정하는데, 팀은 이름으로, 플레이어는 이름으로, 몹은 `digs` 작업용 엔티티 id로 지정하며, 셋이 모두 비어 있으면 도구를 든 누구나 부술 수 있습니다. 서바이벌과 크리에이티브는 영향을 받지 않습니다                     |
| `advancement` | 아니요 | `namespace:path` | 없음    | 플레이어가 그 발전 과제를 달성한 뒤에야 그룹이 그 플레이어에게 적용됩니다. 두 그룹이 같은 블록을 지정할 수 있으며 하나는 발전 과제가 있고 하나는 없으면 해금된 쪽이 이깁니다. 달성하지 못한 플레이어는 일반 그룹을 받고, 없으면 바닐라를 받습니다. 몹은 발전 과제를 갖지 않으므로 발전 과제가 걸린 그룹은 `digs` 작업에 영향을 주지 않으며, 어떤 플레이어에도 속하지 않는 폭발 저항과 텍스처 굴림은 일반 그룹에서 가져옵니다 |
| `becomes`     | 아니요 | 객체             | 없음    | 어느 플레이어든 `advancement`를 달성하는 순간 그룹의 블록이 월드 전체에서 다른 블록으로 바뀝니다. `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. 로드된 모든 청크를 즉시 훑고, 나중에 로드되는 청크는 들어오는 대로 훑으며, 나중에 만들어지는 청크는 광석이 배치된 직후에 훑으므로 이전 블록은 완전히 사라집니다. 새 블록에 자체 그룹을 주면 캐는 방식을 바꿀 수 있습니다                             |

### 대상과 위치

*경도 그룹*

| 키                                                                                                      | 필수   | 값                      | 기본값  | 하는 일                                                                                                                                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ------ | ----------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | 아니요 | 조합법 잠금과 같은 형식 | 없음    | 그룹이 플레이어에게 집계되기 위해 필요한 신분입니다. 조합법 잠금과 같은 방식으로 확인하며, 둘 다 설정하면 `advancement`와 함께 확인합니다. 몹은 신분이 없으므로 그런 그룹은 `digs` 작업에 도달하지 못합니다                                                                    |
| `dimensions`                                                                                            | 아니요 | 차원 이름 또는 id 목록  | 모두    | 그룹은 이 차원에서만 집계됩니다. `dimensionsAreBlacklist`가 `true`이면 이 차원을 뺀 곳에서만 집계됩니다. 유체의 `byDimension`과 같은 이름이며 숫자 id도 쓸 수 있습니다. 채굴 속도, 폭발 저항, 텍스처 굴림이 모두 이를 따르며, 그 밖에서는 `becomes`가 블록을 건드리지 않습니다 |
| `dimensionsAreBlacklist`                                                                                | 아니요 | 불리언                  | `false` | `true`: `dimensions`는 피할 차원을 나열합니다. `false`: 쓸 차원만 나열합니다                                                                                                                                                                                                   |
| `environments`                                                                                          | 아니요 | 환경 이름의 목록        | 무관    | 이 그룹은 블록이 있는 곳에서 이 환경 중 하나가 활성화되어 있을 때만 적용됩니다. `dimensions`도 설정되어 있으면 둘 다 맞아야 합니다. 채굴 속도, 폭발 저항, 텍스처 굴림이 모두 이를 따릅니다                                                                                     |

폭발 저항과 텍스처 굴림은 어떤 플레이어의 몫도 아니므로, 자격(standing)이 있는 그룹은 이 값을 주지 않습니다.

### 해당 필드

*경도 그룹*

굴림은 블록마다 완전히 따로 이루어지지 않습니다. 그러면 단단함과 무른 정도가 모양 없는 잡음일 뿐이기 때문입니다. `field`가 어떤 모양이 될지 정하고, `type`이 거기에 이르는 두 방식 중 하나를 고릅니다.

```json
{
  "field": { "type": "speckle" }
}
```

| 키     | 필수   | 값                      | 기본값    | 설명                      |
| ------ | ------ | ----------------------- | --------- | ------------------------- |
| `type` | 아니요 | `speckle` 또는 `seeded` | `speckle` | 아래 둘 중 어느 쪽을 쓸지 |

#### speckle

*해당 필드*

블록마다 자신의 단계를 뽑으며, 면 하나 떨어진 블록이 더 약한 단계를 넘겨줄 수 있습니다. 그 결과 대부분 블록 하나짜리인 촘촘하고 고운 점이 생기고, 점이 만나는 곳에는 가끔 더 큰 덩어리가 생깁니다. 이 모드가 참고한 모드의 채굴 느낌에 두 방식 중 더 가깝습니다.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| 키        | 필수   | 값                | 기본값                                 | 설명                                                                                             |
| --------- | ------ | ----------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------ |
| `chances` | 아니요 | 정수 목록, 천분율 | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | 블록이 각 단계에서 시작하는 빈도, 가장 무른 단계가 마지막. 남는 것은 모두 가장 단단한 단계입니다 |
| `spread`  | 아니요 | 0.0~1.0           | `0.15`                                 | 단계가 옆 블록으로 한 단계 약하게 또는 세 단계 약하게 이어지는 빈도                              |

목록은 가장 무른 단계가 마지막으로 읽히므로 마지막 항목이 가장 무른 단계이고 첫 항목은 가장 단단한 단계의 바로 위입니다. 위 숫자의 합은 천분율로 190이므로 블록 열 개 중 여덟 개쯤은 자기 단계를 뽑지 못하고 가장 단단한 단계에서 시작합니다. 그러면 `spread`가 이 중 일부를 끌어올려 가장 단단한 단계에 남는 것이 열 개 중 일곱 개를 조금 넘는 수준이 되고, 나머지는 더 무른 단계들에 흩어집니다.

#### seeded

*해당 필드*

시드는 월드와 위치에서 계산된 격자 위에 놓이며, 블록의 단계는 가장 가까운 시드와의 거리에서 나옵니다. 그 결과 개수는 적지만 더 크고 둥글며 서로 이어지는 덩어리가 생기고, 가지를 뻗을 수도 있습니다.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| 키         | 필수   | 값         | 기본값 | 설명                         |
| ---------- | ------ | ---------- | ------ | ---------------------------- |
| `cell`     | 아니요 | 정수, 블록 | `8`    | 시드 사이의 거리             |
| `seeds`    | 아니요 | 1~4        | `1`    | 셀마다 시드 수               |
| `reach`    | 아니요 | 소수, 블록 | `3.0`  | 시드의 영향이 미치는 거리    |
| `arms`     | 아니요 | 0~6        | `0`    | 시드마다 뻗어 나가는 가지 수 |
| `armReach` | 아니요 | 소수, 블록 | `0.0`  | 가지가 미치는 거리           |

`arms`를 생략하면 덩어리가 둥글게 나옵니다. 시드에 가지를 주면 덩굴손이 달린 매듭이 되고, 이웃한 매듭의 가지가 서로를 향해 뻗으므로 덩어리가 아니라 광맥이 됩니다. `reach`는 `cell`의 절반보다 크게 유지하세요. 그렇지 않으면 덩어리끼리 닿지 못하고 사이에 아무것도 없는 별개의 공이 생깁니다.

### 표시하기

*경도 그룹*

배율은 그 자체로는 눈에 보이지 않습니다. 어떤 블록이 단단한지 플레이어가 볼 수 있게 하려면, 블록에 버킷마다 변형 하나씩, 모두 같은 가중치로, 가장 단단한 것부터 나열한 블록 상태를 주세요.

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

마인크래프트는 이미 블록의 위치에서 변형을 고르는데, 경도 그룹이 그 자리에 버킷을 넘겨주므로 텍스처와 배율은 항상 일치합니다.

세 가지가 맞아야 하며, 틀렸을 때 어느 것도 스스로 알려 주지 않습니다.

**`buckets` 개수만큼의 항목, 모두 같은 가중치.** 버킷은 목록 안의 자리로 쓰이므로, 길이가 다른 목록이나 가중치가 다른 목록은 조용히 엉뚱한 텍스처를 가리킵니다.

**앞에 `block/`이 없는 모델 이름.** 블록 상태가 `block/`을 스스로 붙이므로 `"model": "mypack:step_stone"`은 `models/block/step_stone.json`의 파일을 읽습니다. `mypack:block/step_stone`이라고 쓰면 `models/block/block/step_stone.json`을 찾는데, 그 파일이 없으므로 항목이 아무 말 없이 버려집니다.

**게임이 요청하는 것과 같은 키.** 모든 블록이 속성이 읽히는 대로 키를 갖는 것은 아닙니다. 바닐라 돌은 모든 것을 `variant=stone`이 아니라 `normal` 아래에 키로 두므로, `variant=stone`만 쓰는 재정의는 병합은 되지만 게임이 전혀 참조하지 않습니다. 두 키를 모두 쓰는 것은 안전합니다. 병합은 키 단위이고 팩이 이전 것보다 우선하기 때문입니다.

`worldgenDebug`를 `true`로 설정하면 월드에 들어갈 때 모든 경도 그룹을 구워진 모델과 대조하여 검사하며, 블록 상태 이름, 남은 변형 수, 각 변형이 최종적으로 가진 텍스처, 게임이 거기에 이르기까지 병합한 팩을 알려 줍니다. 위 세 가지 중 어느 것이든 찾는 가장 빠른 방법이며, 공유 블록 상태를 재정의하여 그룹이 지정하지 않은 상태가 바뀐 경우에도 경고합니다.

### 영향이 미치지 않는 범위

*경도 그룹*

바뀌는 것은 플레이어 본인의 채굴뿐입니다. 블록을 부수는 기계는 블록의 경도를 직접 읽으므로 영향을 받지 않습니다. 플레이어가 설치한 블록도 다른 블록과 똑같이 굴림을 받는데, 굴림은 블록이 아니라 장소에 속하기 때문이며, 다른 곳으로 옮긴 블록은 그 새 장소가 정하는 대로 따릅니다.

## 풀 씨앗

*블록과 아이템*

`<namespace>/grass_seeds/*.json`

파일의 경로는 로그에 이름으로만 남고 다른 곳에서는 읽지 않으므로, 여러 파일이 함께 쌓입니다.

높은 풀을 부수었을 때 나올 수 있는 씨앗 목록을 바꿉니다. 팩은 자신의 씨앗을 목록에 더하거나, 바닐라 씨앗을 목록에서 뺄 수 있습니다.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| 키             | 타입           | 기본값 | 설명                                                                                                                                                           |
| -------------- | -------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | 목록           | 없음   | 더할 씨앗입니다. 각 항목은 아래 키를 가진 객체입니다.                                                                                                          |
| `add[].item`   | 아이템 id      | 없음   | 씨앗 아이템으로, `namespace:name` 또는 `namespace:name:meta` 형식입니다. 알 수 없는 아이템이면 파일 이름과 id를 적은 로그 한 줄을 남기고 그 항목을 건너뜁니다. |
| `add[].weight` | 숫자           | `10`   | 목록의 다른 씨앗에 비해 나올 가능성입니다. 바닐라 밀 씨앗의 가중치는 10입니다. 1 아래로 내려가지 않습니다.                                                     |
| `remove`       | 아이템 id 목록 | 없음   | 목록에서 뺄 씨앗 아이템입니다. 바닐라 씨앗도 포함합니다. 맞는 항목이 없는 `remove`는 아무것도 맞지 않았다는 로그를 남깁니다.                                   |
| `requires`     | 목록           | 없음   | 적용되려면 모두 로드되어 있어야 하는 팩 id입니다.                                                                                                              |

모든 파일의 제거가 먼저 실행되고 그다음 모든 파일의 추가가 실행되므로, 한 파일에서 제거하고 다른 파일에서 추가한 씨앗은 남습니다. 목록은 리로드 전에 게임의 원래 목록으로 되돌아가므로, 팩을 빼면 밀 씨앗이 복원됩니다.

---

[목차](../../HOWTO.md#한국어) · [← 이전](03-blocks-and-items-1.md) · [다음 →](04-crafting-loot-and-trade.md)
