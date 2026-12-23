[목차](../../HOWTO.md#한국어) · [← 이전](05-creatures-and-hazards-2.md) · [다음 →](06-the-world-2.md)

# 월드

## 월드 템플릿

*월드*

`<namespace>/worldtemplates/*.json`

파일의 경로가 템플릿의 이름이며, `worldTemplate` 설정 옵션에 이 이름을 적어 템플릿을 직접 선택할 수 있습니다.

월드의 형태를 파일 하나에 모아서, 팩이 월드 전체를 한 번에 제공할 수 있게 합니다.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": [0],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" }
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| 키           | 필수   | 값                                                           | 기본값    | 설명                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------ | ------ | ------------------------------------------------------------ | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | 아니요 | 문자열                                                       | 파일 이름 | 로그와 보고서에 표시됩니다                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `default`    | 아니요 | 생물 군계 이름 또는 `void`                                   | `void`    | 차단으로 제거된 생물 군계를 채우는 것                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `roles`      | 아니요 | 역할에서 생물 군계로의 객체                                  | 없음      | 바다나 강처럼 특정 역할을 맡는 생물 군계                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structures` | 아니요 | [구조물 이름](11-reference.md#값-목록)에서 불리언으로의 객체 | 없음      | `true` 또는 `false`로 정하는 바닐라 구조물                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `settings`   | 아니요 | 객체                                                         | 없음      | 템플릿이 이 모드에 지정하는 설정 값으로, `oreWhitelist`나 `pregenOnNewWorld` 같은 것입니다. `pregenRuns`는 사전 생성(pregen)이 끝날 때, `resetRuns`는 초기화가 실행될 때 실행됩니다. 각각 함수 id를 받거나, `runs`, `script` 또는 `scriptFile`, `args`, `include`를 가진 객체를 받습니다(모두 선택 사항). 함수가 먼저 실행되고 그다음 스크립트가 실행되며, [정의 어디에서나 쓰는 스크립트](09-control-1.md#정의-어디에서나-쓰는-스크립트)와 같습니다. 실패한 스크립트는 기록되고 아무것도 바꾸지 않습니다 |
| `dimensions` | 아니요 | id 또는 이름 목록                                            | 모든 차원 | 이 템플릿이 적용되는 차원. 차원 id 또는 팩 차원 파일의 `namespace:name`으로 적습니다                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `gameRules`  | 아니요 | 차원 id에서 규칙으로 가는 객체                               | 없음      | [게임 규칙](#게임-규칙)에서처럼 차원 id별 게임 규칙이며, `gamerules` 파일 아래에 깔립니다. 템플릿의 `dimensions` 목록이 덮는 차원만 적용됩니다                                                                                                                                                                                                                                                                                                                                                            |

`settings`에 넣는 설정은 그곳에만 있으며, config에는 같은 키가 없습니다. 최상위에 표에 없는 키가 있거나 `settings`의 이름이 설정이 아니면, 활성 템플릿만이 아니라 팩이 제공하는 모든 템플릿에 대해 경고로 기록되므로 오타가 바로 드러납니다. `control` 그룹이 `global`이나 `off`이면, 로그에는 그 그룹에 대해 활성 템플릿의 설정을 읽지 않는다고 기록됩니다.

어떤 템플릿이 활성화되는지는 `worldTemplate` 설정 옵션이 결정합니다. `auto`로 두면 템플릿을 제공하는 팩 중 우선순위가 가장 높은 팩의 것이 적용되며, 다른 모든 것과 같은 순서를 따릅니다. 여기에 템플릿 이름을 적으면 그 템플릿이 바로 선택됩니다.

## 게임 규칙

*월드*

`<namespace>/gamerules/*.json`

파일 이름은 자유롭게 정하며 폴더만 읽고, 여러 파일이 겹쳐 적용됩니다.

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

각 키는 규칙이 속한 월드의 id입니다. 오버월드는 `0`, 네더는 `-1`, 엔드는 `1`이고, 모드가 자체적으로 쓰는 값도 가능합니다. 값은 `/gamerule` 명령어에서처럼 문자열이므로 `false`가 아니라 `"false"`로 적습니다. 이 규칙은 새 월드에 적용됩니다. 차원 파일에는 같은 규칙을 `gameRules` 블록에 담을 수 있으며, 이 블록은 그 월드에만 적용됩니다. 게임 안에서 OP의 `/gamerule`이나 다른 모드로 바꾼 규칙은 월드와 함께 저장되고, 재시작 뒤에도 팩의 값보다 우선합니다. 팩의 값으로 되돌리면 저장된 변경은 사라집니다. 월드 템플릿의 `gameRules`는 `gamerules` 파일 아래에, 차원 파일의 `gameRules`는 그 위에 놓입니다. 환경의 `rules.gameRules`는 환경이 켜져 있는 동안 이 모든 것 위에 덮입니다. OP의 `/gamerule` 변경은 팩의 모든 값보다 우선하며, 팩의 값으로 되돌려도 환경이 전환될 때 유지되고, 팩이 그 규칙을 차원 위에 덮지 않게 될 때까지 계속 유지됩니다.

## 생물 군계

*월드*

`<namespace>/biomes/*.json`

파일의 경로가 생물 군계의 레지스트리 이름이므로, `mypack/biomes/ruby_forest.json`은 `mypack:ruby_forest`를 등록합니다. `name`은 플레이어에게 표시되는 이름일 뿐입니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 적습니다.

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### 해당 생물 군계

*생물 군계*

| 키          | 필수   | 값                                | 기본값    | 설명                                                                                                                                                                                   |
| ----------- | ------ | --------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | 아니요 | 문자열                            | 파일 이름 | 플레이어에게 표시되는 이름                                                                                                                                                             |
| `id`        | 아니요 | 정수                              | 자동 할당 | 고정 생물 군계 id. 안정적으로 유지해야 할 때만 설정하세요                                                                                                                              |
| `inherits`  | 아니요 | 파일 이름(`ns:path` 또는 `path`)  | 없음      | 다른 바이옴 파일에서 시작해 다른 부분만 덮어씀. 바닐라 바이옴은 대신 `baseBiome`으로 지정                                                                                              |
| `types`     | 아니요 | 사전 유형 목록                    | 추정      | 생물 군계를 `FOREST`, `COLD`, `WET`, `NETHER` 같은 유형으로 등록해 다른 모드가 찾을 수 있게 합니다. 생략하면 Forge가 생물 군계의 나무 수, 높이, 온도, 강수량, 지면 블록으로 추정합니다 |
| `baseBiome` | 아니요 | 생물 군계 이름                    | 없음      | 설정을 복사해 올 기존 생물 군계                                                                                                                                                        |
| `requires`  | 아니요 | 모드 id 또는 팩 네임스페이스 목록 | 없음      | 모두 존재하지 않으면 파일을 건너뜁니다                                                                                                                                                 |

### 기후

*생물 군계*

| 키            | 필수   | 값            | 기본값  | 설명                                                         |
| ------------- | ------ | ------------- | ------- | ------------------------------------------------------------ |
| `temperature` | 아니요 | 소수          | `0.5`   | 0.15 미만이면 눈이 내리고, 1.0을 넘으면 사막처럼 뜨겁습니다  |
| `rainfall`    | 아니요 | 소수, 0에서 1 | `0.5`   | 얼마나 습한지                                                |
| `rain`        | 아니요 | 불리언        | `true`  | `true`이면 날씨가 일어나고, `false`이면 날씨가 아예 없습니다 |
| `snow`        | 아니요 | 불리언        | `false` | `true`: 비가 눈으로 내립니다. `false`: 내리지 않습니다       |

### 지면과 색상

*생물 군계*

| 키                | 필수   | 값          | 기본값      | 설명                                                         |
| ----------------- | ------ | ----------- | ----------- | ------------------------------------------------------------ |
| `baseHeight`      | 아니요 | 소수        | `0.1`       | 지형 높이. 해수면이 0, 평원이 0.125입니다                    |
| `heightVariation` | 아니요 | 소수        | `0.2`       | 구릉이 많은 정도                                             |
| `topBlock`        | 아니요 | 블록 이름   | 잔디 블록   | 지표 블록                                                    |
| `fillerBlock`     | 아니요 | 블록 이름   | 흙          | 지표 바로 아래                                               |
| `stoneBlock`      | 아니요 | 블록 이름   | 돌          | 지반의 대부분                                                |
| `waterColor`      | 아니요 | 16진수 색상 | `FFFFFF`    | 물 색조                                                      |
| `grassColor`      | 아니요 | 16진수 색상 | 기후에 따름 | 풀 색조. 기온과 강수량으로 정해지는 색 대신 적용됩니다       |
| `foliageColor`    | 아니요 | 16진수 색상 | 기후에 따름 | 잎 색조, 같은 방식                                           |
| `snowColor`       | 아니요 | 16진수 색상 | 차원의 값   | 지면에 쌓인 눈의 색조이며, 차원의 `snowColor`보다 우선합니다 |

### 장식과 스폰

*생물 군계*

| 키                  | 필수   | 값                                                                                   | 기본값      | 설명                                                                                                                                                                                                                                                                                                                          |
| ------------------- | ------ | ------------------------------------------------------------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | 아니요 | 객체                                                                                 | 바닐라 개수 | 청크당 개수입니다. 읽는 이름은 `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay`, `waterlily`이며, 이 밖에 0보다 크면 호수와 샘이 생성되는 `falls`, 나무 하나가 더 생길 확률(퍼센트)인 `extratreechance`가 있습니다. 그 밖의 이름은 로그에 기록되고 무시됩니다 |
| `spawns`            | 아니요 | 객체 목록                                                                            | 바닐라 목록 | 아래를 참고하세요                                                                                                                                                                                                                                                                                                             |
| `keepDefaultSpawns` | 아니요 | 불리언                                                                               | `false`     | `true`이면 바닐라의 목록을 내 목록과 함께 유지합니다. `false`이면 내 목록만 씁니다                                                                                                                                                                                                                                            |
| `spawnChance`       | 아니요 | 소수, 1 미만                                                                         | `0.1`       | 땅이 처음 만들어질 때 무리가 하나 더 배치될 가능성입니다. 게임은 성공하는 동안 계속 굴리므로 1이면 끝나지 않고 공간이 다 찰 때까지 월드를 채웁니다. 0.99 이상은 거부되고 0.99가 사용됩니다                                                                                                                                    |
| `spawnRates`        | 아니요 | `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight`에서 배율로의 객체 | 없음        | 이 생물 군계에서 적대적 몹이 스폰되는 빈도로, 전역 설정 대신 적용됩니다. 아래를 참고하세요                                                                                                                                                                                                                                    |

스폰 항목은 `entity`(필수), `type`(`creature`, [생물 유형](11-reference.md#값-목록) 중 하나), `weight`(`10`), `min`(`1`), `max`(`min`)를 받습니다.

`spawnRates`는 적대적 몹에만 해당하며 그 밖의 것에는 영향이 없습니다. 키는 네 개뿐이고 다른 키는 받지 않습니다. 하늘이 보이는 곳에는 `surfaceDay`와 `surfaceNight`, 보이지 않는 곳에는 `undergroundDay`와 `undergroundNight`를 씁니다. 각각 적대적 몹이 나타날 수 있는 빈도에 곱하는 배율로, `1`은 평소 빈도, `0`은 완전히 막음, 1 미만은 시도 일부를 줄임, 1 초과는 게임이 원래 거부했을 시도를 통과시키므로 `2`면 두 배입니다. 키를 생략하면 생물 군계가 정하지 않는다는 뜻이며, 해당 시간과 장소의 전역 설정이 대신 쓰입니다. 여기에 적은 그 밖의 것은 키가 아니므로 무시되며, 생물 유형의 이름을 딴 비율은 아무 효과가 없습니다.

### 기존 생물 군계 편집하기

*생물 군계*

`minecraft/biomes/plains.json`처럼 `minecraft:plains`에 해당하는 이미 등록된 생물 군계의 이름을 가진 생물 군계 파일은 새 생물 군계를 정의하지 않고, 그 생물 군계를 바꿉니다. 다른 모드의 생물 군계를 포함해 등록된 생물 군계는 모두 편집할 수 있습니다. `minecraft`나 로드된 모드의 네임스페이스를 쓰면서 등록되지 않은 생물 군계 이름을 가진 파일은 로그에 남기고 무시합니다.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| 키           | 필수   | 값        | 기본값 | 설명                                                                                                                                                                                                                 |
| ------------ | ------ | --------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | 아니요 | 객체 목록 | 없음   | 생물 군계의 스폰 목록에 더할 항목입니다. 생물 군계가 원래 스폰하던 것은 그대로 남으며, 여기서는 `keepDefaultSpawns`가 아무 효과가 없습니다                                                                           |
| `decoration` | 아니요 | 객체      | 그대로 | 이름을 적은 청크당 개수만 바꿉니다. 새 생물 군계와 같은 이름을 쓰며, 적지 않은 개수는 그대로 유지됩니다. `pumpkins`, `desertwells`, `ice`, `fossils`, `rocks`는 새 생물 군계용이라 여기서는 로그에 남기고 무시합니다 |

그 밖의 모든 키는 새 생물 군계용이라 여기서는 로그에 남기고 무시합니다.

### 생성되는 위치

*생물 군계*

| 키            | 필수   | 값                                         | 기본값 | 설명                                                                        |
| ------------- | ------ | ------------------------------------------ | ------ | --------------------------------------------------------------------------- |
| `placement`   | 아니요 | 객체                                       | 없음   | 생성되는 위치. 아래를 참고하세요                                            |
| `villageType` | 아니요 | `oak`, `sandstone`, `acacia` 또는 `spruce` | 없음   | 이곳에 서는 마을을 짓는 재료. 비워 두면 키가 없을 때와 같이 오크로 짓습니다 |

`placement`:

| 키             | 필수   | 값     | 기본값  | 설명                                                                       |
| -------------- | ------ | ------ | ------- | -------------------------------------------------------------------------- |
| `climate`      | 아니요 | 문자열 | 없음    | 합류하는 바닐라 기후 그룹                                                  |
| `weight`       | 아니요 | 정수   | `10`    | 이웃과 비교해 선택되는 빈도                                                |
| `villages`     | 아니요 | 불리언 | `false` | `true`: 마을이 생성될 수 있습니다. `false`: 생성되지 않습니다              |
| `villageSpawn` | 아니요 | 불리언 | `true`  | `true`: 그 안에서 주민이 스폰될 수 있습니다. `false`: 스폰되지 않습니다    |
| `strongholds`  | 아니요 | 불리언 | `false` | `true`: 요새가 생성될 수 있습니다. `false`: 생성되지 않습니다              |
| `playerSpawn`  | 아니요 | 불리언 | `false` | `true`: 월드 스폰이 여기에 배치될 수 있습니다. `false`: 배치될 수 없습니다 |

### 높이 구간과 하늘섬

*생물 군계*

| 키             | 필수   | 값                  | 기본값         | 설명                                                                                                                                                                                                                                                                                                              |
| -------------- | ------ | ------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | 아니요 | 정수                | 없음           | 이 생물 군계가 3D 생물 군계로 적용되는 가장 낮은 y입니다. 둘 중 하나라도 설정하면 생물 군계가 구간이 됩니다. 구간 밖에서는 열이 원래 생물 군계를 유지하고, 구간 안에서는 월드의 4×4×4 셀 모두가 이 생물 군계로 보고됩니다. Rubic 월드 전용이며 땅이 만들어질 때 적용되므로, 이미 있는 땅은 기존 상태를 유지합니다 |
| `maxHeight`    | 아니요 | 정수                | 없음           | 구간의 가장 높은 y                                                                                                                                                                                                                                                                                                |
| `replaces`     | 아니요 | 생물 군계 이름 목록 | 모든 생물 군계 | 구간을 원래 생물 군계가 여기에 적힌 열로 한정합니다. 예를 들어 고산 구간을 산 위에만 둘 수 있습니다                                                                                                                                                                                                               |
| `skyStone`     | 아니요 | 블록 이름           | 월드 설정      | 이 생물 군계가 적용되는 곳에서 하늘섬의 표면 아래를 이루는 블록입니다. 구간에서는 `topBlock`과 `fillerBlock`이 이 블록 위의 섬 표면을 칠하므로, 구간을 쓰면 하늘의 한 구역에만 고유한 섬을 만들 수 있습니다                                                                                                       |
| `skyIslands`   | 아니요 | 소수, `-1`에서 `1`  | 월드 설정      | 이 생물 군계가 적용되는 곳의 섬 기준값. 낮을수록 땅이 더 많이 모입니다                                                                                                                                                                                                                                            |
| `skyThickness` | 아니요 | 소수, `0`에서 `8`   | 월드 설정      | 이 생물 군계가 적용되는 곳에서 섬이 얼마나 단단한지                                                                                                                                                                                                                                                               |

### 크레이터

*생물 군계*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

`craters` 객체는 달 표면이 크레이터투성이인 것처럼, 이 생물 군계가 있는 곳의 지면에 둥근 웅덩이를 팝니다. 이 객체가 없으면 그 생물 군계에는 크레이터가 없습니다. 크레이터는 지형이 처음 만들어질 때의 일부로, 월드 시드에서 배치되며, 이미 있는 지형은 원래 모습 그대로 남습니다. 크레이터는 온전하게 있거나 아예 없으며, 청크 경계에서 잘리는 일은 없습니다. 마을 근처에 크레이터가 생길지는 그 청크 중 하나가 처음 만들어질 때 정해져 세이브에 저장되므로, 이후의 모든 청크가 같은 결과를 따르며 재시작 후에도 같습니다. 생물 군계가 나타나는 모든 차원에서 작동하며, 오버월드, 네더, 엔드, 평지 월드 어디든, 팩 고유의 차원이든 바닐라 차원이든 같고, 다른 모드는 필요 없습니다.

크레이터가 생길지와 그 크기는 크레이터 중심에 있는 생물 군계가 정하므로, 생물 군계 가장자리 근처의 크레이터는 옆 생물 군계 쪽으로 조금 걸쳐집니다. 웅덩이는 지면에서 아래로 파이며, 중심이 가장 깊고 가장자리로 갈수록 가파르게 올라가고, 그 뒤 지형 자체의 지표 처리가 바닥 위를 지나갑니다. 그 처리가 오버월드처럼 생물 군계의 지면을 까는 곳에서는 생물 군계의 `topBlock`과 `fillerBlock`이 바닥을 덮으며, 네더, 엔드, 평지 차원은 지면을 깔지 않으므로 바닥은 그 아래의 돌이나 층 그대로입니다. 물이나 용암 속에서는 웅덩이가 그 액체로 채워집니다. 크레이터는 기둥의 마지막 단단한 블록을 뚫고 파지 않습니다.

크레이터는 마을, 그 길, 도시 거리, 철도 연결(아직 깔아야 할 것 포함), 또는 [구조물 맵](07-generating-the-world.md#구조물-맵)에서 12블록 이내에는 생기지 않으므로, 그것들은 계획된 지면 위에 서 있습니다. 이는 바닐라, Biomes O' Plenty, Realistic Terrain Generation 생성기의 마을에 해당합니다.

| 키          | 필수   | 값                 | 기본값 | 설명                                                                                                       |
| ----------- | ------ | ------------------ | ------ | ---------------------------------------------------------------------------------------------------------- |
| `chance`    | 아니요 | 소수, `0`에서 `1`  | `0.1`  | 각 청크에 크레이터의 중심이 있을 확률. `0`이면 크레이터가 꺼집니다                                         |
| `minRadius` | 아니요 | 정수, `2`에서 `64` | `8`    | 가장 작은 크레이터 반지름(블록 단위)                                                                       |
| `maxRadius` | 아니요 | 정수, `2`에서 `64` | `16`   | 가장 큰 반지름으로, `minRadius`보다 작을 수 없습니다. 각 크레이터는 둘 사이에서 균등하게 반지름을 고릅니다 |
| `depth`     | 아니요 | 정수, `1`에서 `32` | `6`    | 웅덩이 중심의 깊이(블록 수). 가장자리로 갈수록 얕아집니다                                                  |

### 높이별 온도

*생물 군계*

**높이별 온도.** 생물 군계는 높아질수록 차가워지며, 이 때문에 산꼭대기에 눈이 내리고 일정 높이 위에서는 비가 그칩니다. `terrain` 키 세 개가 이 곡선을 움직이며, 지면이 게임의 가정보다 훨씬 높거나 낮을 수 있는 Rubic 월드에서 의미가 있습니다. 기본값은 게임의 동작과 같으므로, 건드리지 않는 팩은 아무것도 달라지지 않습니다.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| 키                             | 값   | 기본값      | 설명                                                                                                                                    |
| ------------------------------ | ---- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | 정수 | `64`        | 곡선을 재는 기준 높이. 이 높이 이하에서는 생물 군계가 자신의 `temperature`를 그대로 보고합니다                                          |
| `biomeTemperatureHeightFactor` | 소수 | `-0.001667` | 기준 높이 위로 블록 하나당 온도가 얼마나 변하는지로, 게임 자체의 30블록당 0.05입니다. 음수면 고도에 따라 차가워지고 양수면 따뜻해집니다 |
| `biomeTemperatureScaleMaxY`    | 정수 | `256`       | 곡선이 멈추는 높이. 게임 기본보다 높은 월드가 천장까지 계속 차가워지지 않게 합니다                                                      |

## 차원

*월드*

`<namespace>/dimensions/*.json`

파일의 경로가 `suffix`에 쓰이는 차원 이름이 되며, 기본값은 `DIM_<name>`입니다. 차원 자체는 `id`로 찾으므로, 다른 모든 곳이 가리키는 것은 이 숫자입니다.

모든 키를 한꺼번에 보여 줍니다. 실제 파일에는 필요한 키만 적습니다.

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### 최상위

*차원*

| 키           | 필수   | 값                                | 기본값       | 설명                                                                                        |
| ------------ | ------ | --------------------------------- | ------------ | ------------------------------------------------------------------------------------------- |
| `id`         | 예     | 정수                              |              | 차원 id. 다른 모드와 겹치면 안 됩니다                                                       |
| `suffix`     | 아니요 | 문자열                            | `DIM_<name>` | 저장 폴더                                                                                   |
| `inherits`   | 아니요 | 파일 이름(`ns:path` 또는 `path`)  | 없음         | 다른 차원 파일에서 시작해 다른 부분만 덮어씀                                                |
| `keepLoaded` | 아니요 | 불리언                            | `false`      | `true`: 아무도 없을 때도 로드된 상태로 유지합니다. `false`: 로드된 상태로 유지하지 않습니다 |
| `gameRules`  | 아니요 | 객체                              | 없음         | 이 차원에만 적용되는 규칙                                                                   |
| `darkDamage` | 아니요 | 객체                              | 없음         | 어둠 속에 서 있는 플레이어에게 피해를 줍니다. [어둠 피해](#어둠-피해)를 참고하세요          |
| `skyEvents`  | 아니요 | 객체 배열                         | 없음         | 떨어지는 별과 운석입니다. [하늘 이벤트](#하늘-이벤트)를 보세요                              |
| `requires`   | 아니요 | 모드 id 또는 팩 네임스페이스 목록 | 없음         | 모두 존재하지 않으면 파일을 건너뜁니다                                                      |

### 기존 차원

*차원*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

`id`가 이미 있는 차원인 파일은 차원을 새로 추가하는 대신 그 차원을 변경합니다. 오버월드의 `0`, 네더의 `-1`, 엔드의 `1`, 다른 모드가 등록한 차원이 모두 해당합니다. 파일에 적은 키는 모두 그곳에 적용되고, 적지 않은 키는 차원의 원래 동작을 유지하므로 레벨 데이터와 청크는 그대로이며 기존 세이브도 계속 로드됩니다.

Galacticraft가 로드된 상태에서는 Galacticraft와 그 애드온이 지도에 추가하는 행성과 위성도 존재하는 것으로 계산됩니다. Galacticraft는 월드가 시작될 때에야 이것들을 등록하지만, `-28`은 달을 바꿉니다. 우주 정거장의 차원 유형은 그 유형의 정거장 전부를 바꾸고 다른 것은 바꾸지 않습니다. `-27`은 오버월드의 정거장을 다루며, 계속 로드된 상태로 두는 정거장은 `-26`이고 이것은 별도의 파일이 필요합니다. 정거장 하나의 고유 ID는 월드마다 정해지므로 지정할 수 없고, 정거장 유형 파일의 `keepLoaded`는 아무 효과도 없습니다.

`terrain.type`은 생성기를 바꾸므로, 그 이후에 생성되는 청크는 새 생성기가 만듭니다. `generatorOptions`와 `structures`도 함께 적용됩니다(`overworld`의 `generatorOptions`는 [generatorOptions 키](09-control-2.md#generatoroptions-키)의 JSON 객체이며, 슈퍼플랫 프리셋은 자체 형식을 유지합니다). `terrain.type`이 없으면 이 둘은 무시되고 로그에 그렇게 기록됩니다. `biomes` 블록은 그 이후에 생성되는 청크의 생물 군계를 바꿉니다. 저장 폴더는 차원 고유의 것을 그대로 쓰므로 `suffix`는 무시됩니다. 요약의 `dimensions.existing` 줄에 이렇게 적용된 파일이 모두 나열됩니다.

`texture`만 설정한 `sun` 또는 `moon`은 차원 고유의 하늘에서 그림만 바꾸며, 달은 위상을 유지합니다. `bodies`, `stars`, `sun.size`, `moon.size`, `moon.phases`를 `false`로 설정하면 하늘 전체가 [RDPL 자체 렌더러](#하늘-렌더러)로 대체됩니다.

### `terrain` 블록

*차원*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| 키                 | 필수   | 값                                                   | 기본값            | 설명                                                                                                                                      |
| ------------------ | ------ | ---------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | 아니요 | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | 어떤 생성기로 만드는지                                                                                                                    |
| `generatorOptions` | 아니요 | 문자열                                               | 없음              | 생성기 문자열: `overworld`는 [이 키들](09-control-2.md#generatoroptions-키)의 JSON, `flat`은 슈퍼플랫 프리셋                              |
| `structures`       | 아니요 | 불리언                                               | `true`            | `true`이면 바닐라 구조물이 생성되고, `false`이면 생성되지 않습니다                                                                        |
| `fillBlock`        | 아니요 | 블록 ID                                              | `minecraft:stone` | `cave`일 때 세계를 이루는 암석. 바닐라 광석은 돌만 바꾸므로 다른 블록에서는 광석이 생기지 않습니다                                        |
| `seaLevel`         | 아니요 | 정수, 0에서 255                                      | `32`              | `cave`일 때 이 높이보다 아래의 모든 빈 공간이 바다가 됩니다. `0`이면 바다가 없습니다                                                      |
| `seaFluid`         | 아니요 | 유체 ID                                              | `minecraft:water` | `cave`일 때 바다를 채우는 유체                                                                                                            |
| `waterLakeChance`  | 아니요 | int, 0 이상                                          | `0`               | `cave`에서, 청크마다 물 호수가 생길 확률. `10`이면 10분의 1, `1`이면 모든 청크에 생깁니다. `0`이면 생기지 않습니다                        |
| `lavaLakeChance`   | 아니요 | int, 0 이상                                          | `0`               | `cave`에서, 용암 호수에 대해서도 같습니다. `generatorOptions`의 `lavaLakeChance`와 달리 단순히 N분의 1입니다                              |
| `dungeonAttempts`  | 아니요 | 정수, 0 이상                                         | `0`               | `cave`에서 청크마다 바닐라 던전을 시도하는 횟수입니다. 대부분의 시도는 공간을 찾지 못해 아무것도 놓지 않으며, 오버월드는 `8`번 시도합니다 |

`cave`는 높이 256블록의 닫힌 세계를 만듭니다. 바닥과 천장은 모두 기반암으로 막히며, 그 두께는 각각 무작위로 1에서 5블록입니다. 그 사이는 모두 `fillBlock`이고, RDPL 자체의 동굴과 통로가 뚫립니다. `cave`에서는 `generatorOptions`가 아무 일도 하지 않습니다. `structures`가 `true`이면 광산 갱도가 암석 사이를 지나갑니다.

호수와 던전은 바이옴 고유의 장식보다 먼저 배치되며, 월드 템플릿의 `waterlakes`, `lavalakes`, `dungeons` [구조 설정](#월드-템플릿)으로 여전히 끌 수 있습니다. 종유석과 석순에는 지형 키가 필요 없습니다. `dimensions`가 동굴을 가리키는 `spire` [월드 생성 항목](07-generating-the-world.md#월드젠-항목) 두 개를 쓰면 됩니다. 하나는 `"snap": "ceiling"`과 `"hanging": true`, 다른 하나는 `"snap": "floor"`로 두고, 둘 다 `"replace": ["minecraft:air"]`를 넣으며 `attempts`는 청크당 개수로 씁니다. [종유석 예시](06-the-world-2.md#동굴-지역)를 보세요.

### `biomes` 블록

*차원*

| 키          | 필수          | 값                          | 기본값             | 설명                                                                                                                                                                            |
| ----------- | ------------- | --------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | 아니요        | `inherit`, `single`, `list` | `inherit`          | `inherit`는 일반 생물 군계 맵을 쓰고, `single`은 모든 곳에 생물 군계 하나만 쓰며, `list`는 `biomeList`의 생물 군계들을 일반 생물 군계 맵과 같은 방식으로 차원 전체에 퍼뜨립니다 |
| `biome`     | `single`일 때 | 생물 군계 이름              | `minecraft:plains` | 어느 생물 군계인지                                                                                                                                                              |
| `biomeList` | `list`일 때   | 생물 군계 이름 목록         | 없음               | `list`가 쓰는 유일한 생물 군계로, 일반 맵과 비슷한 크기와 다양성의 지역으로 나뉩니다                                                                                            |

### `sky` 블록

*차원*

| 키                 | 필수   | 값                        | 기본값  | 설명                                                                                                                                                                                                                                                       |
| ------------------ | ------ | ------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | 아니요 | 불리언                    | `true`  | `true`이면 햇빛이 닿고, `false`이면 닿지 않습니다                                                                                                                                                                                                          |
| `surfaceWorld`     | 아니요 | 불리언                    | `true`  | `true`이면 지도와 나침반이 오버월드처럼 동작하고, `false`이면 그렇지 않습니다                                                                                                                                                                              |
| `respawn`          | 아니요 | 불리언                    | `true`  | `true`이면 플레이어가 여기서 리스폰하고, `false`이면 리스폰하지 않습니다                                                                                                                                                                                   |
| `respawnDimension` | 아니요 | 정수                      | 없음    | 대신 리스폰하는 곳                                                                                                                                                                                                                                         |
| `spawning`         | 아니요 | 불리언                    | `true`  | `true`: 몹이 스폰됩니다. `false`: 스폰되지 않습니다                                                                                                                                                                                                        |
| `nether`           | 아니요 | 불리언                    | `false` | `true`: 포털과 천장에서 네더로 취급합니다. `false`: 그렇지 않습니다                                                                                                                                                                                        |
| `beds`             | 아니요 | 불리언                    | `true`  | `true`이면 침대가 평소처럼 작동합니다. `false`이면 침대가 폭발합니다                                                                                                                                                                                       |
| `waterVaporizes`   | 아니요 | 불리언                    | `false` | `true`이면 설치한 물이 증발합니다. 양동이와 디스펜서는 물 대신 증기를 만들고, 부수거나 녹은 얼음은 아무것도 남기지 않으며, 용암은 네더에서처럼 흐릅니다. 이미 월드에 있거나 지형이 만든 물은 그대로 남습니다. `false`이면 설치한 물도 그대로 물로 남습니다 |
| `cloudHeight`      | 아니요 | 정수                      | `128`   | 구름이 있는 높이                                                                                                                                                                                                                                           |
| `cloudColor`       | 아니요 | 16진수 색상               | 없음    | 구름 색조                                                                                                                                                                                                                                                  |
| `cloudSpeed`       | 아니요 | 소수                      | `1.0`   | 구름이 흐르는 속도. `0`이면 정지하고 음수면 반대로 흐릅니다                                                                                                                                                                                                |
| `cloudLayers`      | 아니요 | 객체 목록                 | 없음    | 구름 계층 여러 개. [안개, 빛, 구름, 열기](#안개-빛-구름-열기)를 참고하세요                                                                                                                                                                                 |
| `groundLevel`      | 아니요 | 정수                      | `63`    | 해수면으로, 수평선과 스폰 탐색에 쓰입니다                                                                                                                                                                                                                  |
| `movementFactor`   | 아니요 | 소수                      | `1.0`   | 오버월드와의 거리 비율. 네더는 8을 씁니다                                                                                                                                                                                                                  |
| `fogColor`         | 아니요 | 16진수 색상 또는 `sample` | 없음    | 정오의 안개 색조. 바닐라 안개처럼 밤에 어두워집니다. `sample`은 하늘과 플레이어 주변의 지면을 섞습니다                                                                                                                                                     |
| `showFog`          | 아니요 | 불리언                    | `false` | `true`이면 네더처럼 짙은 안개가 낍니다. `false`이면 짙은 안개가 없습니다                                                                                                                                                                                   |
| `fogDensity`       | 아니요 | 소수, 0에서 1             | `0.0`   | 안개가 얼마나 짙은지. `0`은 바닐라 거리를 유지하고, `1`은 8블록까지 좁힙니다                                                                                                                                                                               |
| `fogGroundWeight`  | 아니요 | 소수, 0에서 1             | `0.5`   | `fogColor: sample`일 때 하늘에 비해 지면이 얼마나 반영되는지                                                                                                                                                                                               |
| `skyColor`         | 아니요 | 16진수 색상               | 없음    | 정오의 하늘 색조. 바닐라 하늘처럼 밤에 어두워지고 비와 뇌우에 회색빛을 띱니다                                                                                                                                                                              |
| `fixedTime`        | 아니요 | 정수, 틱                  | 없음    | 하루 중 시각을 고정합니다                                                                                                                                                                                                                                  |
| `sunriseColors`    | 아니요 | 불리언                    | `true`  | `true`이면 일출과 일몰에 색조를 입히고, `false`이면 입히지 않습니다                                                                                                                                                                                        |
| `ambientLight`     | 아니요 | 소수, 0에서 1             | `0.0`   | 어디서나 적용되는 최소 밝기                                                                                                                                                                                                                                |
| `darkness`         | 아니요 | 객체                      | 없음    | 최소 밝기를 없애 빛이 없는 곳을 캄캄하게 만듭니다. [완전한 어둠](#완전한-어둠)을 참고하세요                                                                                                                                                                |
| `nightVisionColor` | 아니요 | 16진수 색상               | 없음    | 플레이어에게 야간 투시 효과가 있는 동안 하늘과 안개가 이 색이 되며, 효과가 끝나갈수록 옅어집니다. 클라이언트에서만 그려집니다                                                                                                                              |
| `nightVisionFog`   | 아니요 | 불리언                    | `true`  | `true`: `nightVisionColor`가 하늘뿐 아니라 안개에도 색을 입힙니다. `false`: 하늘에만 색이 입혀지고, 안개는 바닐라처럼 야간 투시 아래에서 밝아집니다. 클라이언트에서만 그려집니다                                                                           |
| `lightSkyColor`    | 아니요 | 16진수 색상               | 없음    | 블록과 몹에 비치는 햇빛의 색조                                                                                                                                                                                                                             |
| `lightBlockColor`  | 아니요 | 16진수 색상               | 없음    | 횃불 빛과 그 밖의 블록 광원의 색조                                                                                                                                                                                                                         |
| `skyFactor`        | 아니요 | 소수, 0에서 1             | `1.0`   | 햇빛이 얼마나 밝아 보이는지. 클라이언트에서만 그려지므로 몹 스폰은 달라지지 않습니다                                                                                                                                                                       |
| `starBrightness`   | 아니요 | 소수, 0에서 1             | 없음    | 별의 밝기                                                                                                                                                                                                                                                  |
| `sunBrightness`    | 아니요 | 소수, 0에서 1             | `1.0`   | 태양이 그려지는 밝기                                                                                                                                                                                                                                       |
| `moonBrightness`   | 아니요 | 소수, 0에서 1             | `1.0`   | 달이 그려지는 밝기이며, `bodies`를 쓰면 자체 `brightness`를 설정하지 않은 모든 천체에 적용됩니다                                                                                                                                                           |
| `heat`             | 아니요 | 객체                      | 없음    | 시야에 겹치는 아지랑이. [안개, 빛, 구름, 열기](#안개-빛-구름-열기)를 참고하세요                                                                                                                                                                            |
| `renderSky`        | 아니요 | 불리언                    | `true`  | `true`이면 하늘, 태양, 달, 별을 그립니다. `false`이면 아무것도 그리지 않고 안개 색만 남습니다                                                                                                                                                              |
| `renderClouds`     | 아니요 | 불리언                    | `true`  | `true`이면 구름을 그립니다. `false`이면 구름을 그리지 않습니다                                                                                                                                                                                             |
| `renderWeather`    | 아니요 | 불리언                    | `true`  | `true`이면 비와 눈을 그립니다. `false`이면 비나 눈을 그리지 않습니다                                                                                                                                                                                       |
| `sun`              | 아니요 | 객체                      | 없음    | 직접 만든 태양. [하늘 렌더러](#하늘-렌더러)를 참고하세요                                                                                                                                                                                                   |
| `bodies`           | 아니요 | 객체 목록                 | 없음    | 하늘에 걸린 행성과 위성. [하늘 렌더러](#하늘-렌더러)를 참고하세요                                                                                                                                                                                          |
| `stars`            | 아니요 | 객체                      | 없음    | 직접 만든 별밭. [하늘 렌더러](#하늘-렌더러)를 참고하세요                                                                                                                                                                                                   |

### 하늘 렌더러

*차원*

`sun`, `moon`, `bodies`, `stars` 중 하나라도 설정하면 바닐라 하늘 대신 RDPL 자체 하늘이 쓰입니다. 돔, 일출 빛, 공허는 바닐라와 같게 그리지만 태양, 그 밖의 천체, 별은 팩에서 가져옵니다. 클라이언트에서만 그려지며 전용 서버는 이를 로드하지 않습니다. `renderSky: false`는 여전히 우선하여 아무것도 그리지 않고, 구름 없는 하늘은 `renderClouds: false`로 만듭니다.

`bodies`가 없으면 바닐라 달과 그 위상이 그대로 남습니다. `bodies`가 있으면 목록이 태양을 제외한 모든 천체이므로, 빈 목록은 달 없는 하늘이 됩니다.

천체는 연구를 기다릴 수 있습니다. `gate`에 [게이트](06-the-world-2.md#게이트)의 이름을 주면, 그 게이트가 플레이어에게 열릴 때까지 해당 플레이어의 하늘에 나타나지 않습니다. 게이트에는 `dimension`이 필요 없습니다. 환경이 주는 목록은 차원의 목록을 게이트까지 포함해 대체합니다.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll`은 태양, 달 또는 천체를 그 그림의 중심을 축으로, 보이는 대로 시계 방향으로 돌리고, `spin`은 게임 시간 1초마다 그 도수만큼 계속 돌리며 `roll`에 더해집니다. 그림은 지나가는 경로에 대한 각도를 유지합니다. `tilt`는 태양이나 바닐라 달을 태양의 경로에서 벗어나게 하며, 양수면 북쪽으로 갑니다. 천체의 `bodies[].tilt`와 같습니다. 천체의 고리는 그림과 함께 돌지 않고, AsmodeusCore 자체 하늘의 태양도 돌지 않습니다. `bodies`를 지정하면 `moon` 키는 무시됩니다.

`sun.color`는 태양에 색조를 입히고, `sun.auraColor`는 그 둘레에 은은한 빛, 곧 태양 아지랑이를 깔아 줍니다. 둘 다 태양처럼 비와 `sunBrightness`에 따라 옅어집니다. [기존 차원](#기존-차원)의 바닐라 하늘, AsmodeusCore의 오버월드 하늘, [Galacticraft 천체](#galacticraft-천체)는 물론 RDPL 자체 하늘에서도 작동하며, [시간 구간](#time-블록)으로 하루의 일부 동안만 바꿀 수도 있습니다. 별로 쓰이는 천체는 태양과 같은 빛과 선을 받습니다.

| 키                     | 필수   | 값                                       | 기본값           | 설명                                                                                                                                                                                                                                                                    |
| ---------------------- | ------ | ---------------------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | 아니요 | 텍스처 경로                              | 바닐라 태양      | 태양의 그림                                                                                                                                                                                                                                                             |
| `sun.size`             | 아니요 | 소수                                     | `30`             | 거리 100에서 태양 너비의 절반. `0`이면 숨깁니다                                                                                                                                                                                                                         |
| `sun.color`            | 아니요 | 16진수 색상                              | 흰색             | 태양의 색조                                                                                                                                                                                                                                                             |
| `sun.gate`             | 아니요 | 게이트 이름                              | 없음             | 이 게이트가 플레이어에게 열릴 때까지 각 플레이어에게 태양을 숨깁니다. 게이트가 없는 이름이면 태양을 보여 주고 오류를 로그에 남깁니다                                                                                                                                    |
| `sun.auraColor`        | 아니요 | 16진수 색상                              | 없음             | 태양 둘레 빛의 색. 없으면 빛이 생기지 않습니다                                                                                                                                                                                                                          |
| `sun.auraSize`         | 아니요 | 소수                                     | `1.5`            | 빛의 반지름을 `sun.size`의 배수로 정합니다. `0`이면 숨깁니다. `sun.auraColor`가 없으면 효과가 없습니다                                                                                                                                                                  |
| `sun.auraHorizon`      | 아니요 | 소수, 도                                 | `0`              | 지정하면 빛이 태양 높이에 따라 약해집니다. 지평선에서 가장 강하고 그 위로 이 각도만큼 올라가면 사라집니다. `0`이면 빛이 일정하게 유지됩니다                                                                                                                             |
| `sun.lineCount`        | 아니요 | 정수, 0 ~ 64                             | `0`              | 태양에서 사방으로 뻗는 가는 선의 개수입니다. 태양 가장자리의 중점에서 시작해 같은 간격으로 배치됩니다. `8`이면 각 모서리와 각 변의 중점에서 하나씩 나옵니다. `0`이면 선을 그리지 않습니다                                                                               |
| `sun.lineStart`        | 아니요 | 소수, 0 ~ 1000                           | `0.25`           | 선이 시작되는 위치를 `sun.size`의 배수로 지정하며, 정사각형의 가장자리까지 잰 값입니다. `0.25`는 바닐라 태양 텍스처에서 보이는 가장자리이고, `1`은 텍스처 사각형의 전체 가장자리입니다                                                                                  |
| `sun.lineLength`       | 아니요 | 소수, 0 ~ 1000                           | `3`              | 각 선이 시작점에서 얼마나 멀리 뻗는지를 `sun.size`의 배수로 지정합니다. 선은 끝에서 서서히 사라집니다. 선은 태양의 기울기와 회전을 따르고 비가 오면 흐려지지만 지평선에서는 흐려지지 않으므로, 태양이 지평선 바로 아래에 있을 때 긴 선이 지평선 위로 올라올 수 있습니다 |
| `sun.lineWidth`        | 아니요 | 소수, 0 ~ 10                             | `0.02`           | 선의 전체 너비를 `sun.size`에 대한 비율로 지정합니다                                                                                                                                                                                                                    |
| `sun.lineColor`        | 아니요 | 16진수 색상                              | `#40C0C0C0`      | 선의 색상입니다. 8자리는 ARGB이고 6자리는 완전 불투명을 뜻합니다. 알파는 선의 시작점에서의 세기를 정합니다                                                                                                                                                              |
| `moon.texture`         | 아니요 | 텍스처 경로                              | 바닐라 달        | 달의 그림. 바닐라 `moon_phases.png`처럼 8가지 위상을 가로 4개, 세로 2개로 담은 시트이며, `moon.phases`가 `false`인 경우는 예외입니다                                                                                                                                    |
| `moon.phases`          | 아니요 | 불리언                                   | `true`           | `true`이면 달의 그림을 8가지 위상을 가로 4개, 세로 2개로 담은 시트로 읽습니다. `false`이면 그림 전체를 매일 밤 하나의 달로 그리고, 차원을 RDPL 자체 하늘로 옮깁니다                                                                                                     |
| `moon.size`            | 아니요 | 소수                                     | `20`             | 거리 100에서 달 너비의 절반. `0`이면 숨깁니다. `bodies`와 함께 쓰면 무시됩니다                                                                                                                                                                                          |
| `bodies[].texture`     | 예     | 텍스처 경로                              |                  | 천체의 그림                                                                                                                                                                                                                                                             |
| `bodies[].size`        | 아니요 | 소수                                     | `20`             | 거리 100에서 너비의 절반. 바닐라 달은 `20`입니다                                                                                                                                                                                                                        |
| `bodies[].angle`       | 아니요 | 소수, 도                                 | `180`            | 태양 뒤쪽으로 태양의 경로를 따라 얼마나 떨어져 있는지. `180`이 바닐라 달의 위치입니다. `followsTime`을 `false`로 두면 바로 머리 위에서부터 재므로 `0`이 천정, `90`이 지평선입니다                                                                                       |
| `bodies[].tilt`        | 아니요 | 소수, 도                                 | `0`              | 태양의 경로에서 북쪽이나 남쪽으로 얼마나 벗어나 있는지. `angle`은 경로를 따라, `tilt`는 경로를 가로질러 움직입니다                                                                                                                                                      |
| `bodies[].body`        | 아니요 | 이름                                     | 없음             | 이름이나 파일 이름으로 지정하는 팩 천체. `ring`이 설정되어 있으면 같은 고리가 이 천체 주위에 그 뒤와 앞으로 그려집니다                                                                                                                                                  |
| `sun.tilt`             | 아니요 | 소수, 도                                 | `0`              | 태양이 경로에서 북쪽이나 남쪽으로 얼마나 벗어나 있는지. 천체의 `bodies[].tilt`와 같습니다                                                                                                                                                                               |
| `sun.roll`             | 아니요 | 소수, 도                                 | `0`              | 태양 그림을 그 중심을 축으로 시계 방향으로 돌립니다                                                                                                                                                                                                                     |
| `sun.spin`             | 아니요 | 소수, 도/초                              | `0`              | 그림을 계속 돌립니다. `roll`에 더해집니다. 음수면 반대로 돕니다                                                                                                                                                                                                         |
| `sun.flip`             | 아니요 | `horizontal`, `vertical`, `both` 중 하나 | 없음             | 그림을 거울처럼 뒤집습니다. `horizontal`은 좌우, `vertical`은 상하, `both`는 둘 다입니다. 대소문자는 구분하지 않습니다. 그 밖의 값은 경고를 남기고 뒤집지 않고 그립니다                                                                                                 |
| `moon.tilt`            | 아니요 | 소수, 도                                 | `0`              | 바닐라 달이 경로에서 얼마나 벗어나 있는지. `sun.tilt`와 같습니다. `bodies`가 있으면 무시됩니다                                                                                                                                                                          |
| `moon.roll`            | 아니요 | 소수, 도                                 | `0`              | 달 그림을 그 중심을 축으로 시계 방향으로 돌립니다. `bodies`가 있으면 무시됩니다                                                                                                                                                                                         |
| `moon.spin`            | 아니요 | 소수, 도/초                              | `0`              | 달 그림을 계속 돌립니다. `sun.spin`과 같습니다. `bodies`가 있으면 무시됩니다                                                                                                                                                                                            |
| `moon.flip`            | 아니요 | `horizontal`, `vertical`, `both` 중 하나 | 없음             | 달 그림을 `sun.flip`처럼 뒤집습니다. `bodies`와 함께 쓰면 무시됩니다                                                                                                                                                                                                    |
| `bodies[].roll`        | 아니요 | 소수, 도                                 | `0`              | 그림을 그 중심을 축으로 시계 방향으로 돌립니다. `body`의 고리는 그대로입니다                                                                                                                                                                                            |
| `bodies[].spin`        | 아니요 | 소수, 도/초                              | `0`              | 그림을 계속 돌립니다. `roll`에 더해집니다. 음수면 반대로 돕니다                                                                                                                                                                                                         |
| `bodies[].flip`        | 아니요 | `horizontal`, `vertical`, `both` 중 하나 | 없음             | 그림을 `sun.flip`처럼 뒤집습니다. `body`의 고리는 그대로입니다                                                                                                                                                                                                          |
| `bodies[].followsTime` | 아니요 | 불리언                                   | `true`           | `true`이면 태양과 함께 돕니다. `false`이면 태양과 함께 돌지 않고 하늘에 가만히 걸려 있습니다                                                                                                                                                                            |
| `bodies[].gate`        | 아니요 | 게이트 이름                              | 없음             | 이 게이트가 그 플레이어에게 열릴 때까지 각 플레이어에게서 천체를 숨깁니다. 어떤 게이트에도 없는 이름은 천체를 표시하고 오류를 기록합니다                                                                                                                                |
| `bodies[].brightness`  | 아니요 | 소수, 0 ~ 1                              | `moonBrightness` | 이 천체를 그릴 때의 밝기입니다. `moonBrightness` 대신 쓰이며 곱해지지 않습니다. 생략하면 천체는 `moonBrightness`를 따릅니다                                                                                                                                             |
| `bodies[].auraColor`   | 아니요 | 16진수 색상                              | 없음             | 천체 둘레 빛의 색입니다. [`sun.auraColor`](#하늘-렌더러)와 같습니다. 없으면 빛이 생기지 않습니다                                                                                                                                                                        |
| `bodies[].auraSize`    | 아니요 | 소수                                     | `1.5`            | 빛의 반지름을 `bodies[].size`의 배수로 정합니다. `sun.auraSize`와 같습니다. `0`이면 숨깁니다. `bodies[].auraColor`가 없으면 효과가 없습니다                                                                                                                             |
| `bodies[].auraHorizon` | 아니요 | 소수, 도                                 | `0`              | 지정하면 빛이 천체의 높이에 따라 약해집니다. `sun.auraHorizon`과 같습니다. `0`이면 빛이 일정하게 유지됩니다                                                                                                                                                             |
| `bodies[].lineCount`   | 아니요 | 정수, 0 ~ 64                             | `0`              | 천체에서 사방으로 뻗는 가는 선의 개수입니다. `sun.lineCount`와 같습니다. `0`이면 선을 그리지 않습니다                                                                                                                                                                   |
| `bodies[].lineStart`   | 아니요 | 소수, 0 ~ 1000                           | `0.25`           | 선이 시작되는 위치를 `bodies[].size`의 배수로 지정합니다. `sun.lineStart`와 같습니다                                                                                                                                                                                    |
| `bodies[].lineLength`  | 아니요 | 소수, 0 ~ 1000                           | `3`              | 각 선이 시작점에서 얼마나 멀리 뻗는지를 `bodies[].size`의 배수로 지정합니다. `sun.lineLength`와 같습니다. 선은 끝에서 서서히 사라집니다                                                                                                                                 |
| `bodies[].lineWidth`   | 아니요 | 소수, 0 ~ 10                             | `0.02`           | 선의 전체 너비를 `bodies[].size`에 대한 비율로 지정합니다. `sun.lineWidth`와 같습니다                                                                                                                                                                                   |
| `bodies[].lineColor`   | 아니요 | 16진수 색상                              | `#40C0C0C0`      | 선의 색상입니다. `sun.lineColor`와 같습니다. 8자리는 ARGB이고 6자리는 완전 불투명을 뜻합니다                                                                                                                                                                            |
| `stars.count`          | 아니요 | 정수                                     | `1500`           | 별의 수                                                                                                                                                                                                                                                                 |
| `stars.size`           | 아니요 | 소수                                     | `0.15`           | 가장 작은 별. 가장 큰 별은 그보다 3분의 2만큼 더 큽니다                                                                                                                                                                                                                 |

### 안개, 빛, 구름, 열기

*차원*

이 키들은 `sky` 블록 안에서 기존 키 옆에 놓이며, 기존 키는 예전처럼 계속 동작합니다. 모두 클라이언트에서만 그려지므로 전용 서버는 이를 무시하고 세이브는 달라지지 않습니다.

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"`은 플레이어 주변 33 x 33블록 영역의 맨 위 블록을 초당 한 번 읽어, 그 맵 색상을 하루 중 시각에 맞게 밝힌 뒤 하늘 색과 섞습니다. 안개는 새 샘플 쪽으로 서서히 바뀝니다. `fogDensity`는 샘플링한 안개 색, 지정한 안개 색, 안개 색 없음 어느 쪽과도 함께 쓸 수 있습니다. 물속, 용암 속, 실명 상태에서는 바닐라 안개가 그대로 유지됩니다.

`lightSkyColor`와 `lightBlockColor`는 라이트맵에 색조를 입히므로, 빛을 받는 모든 블록과 몹이 그 색조를 띱니다. `skyFactor`는 햇빛이 얼마나 밝아 보이는지를 조절하며, 서버가 스폰과 작물에 쓰는 빛 레벨은 그대로입니다.

`cloudLayers`가 없으면 `cloudSpeed`는 `cloudHeight`에 있는 바닐라 계층 하나의 속도를 바꿉니다. `cloudLayers`가 있으면 각 항목이 독립된 계층이며, 항목이 생략한 값은 `cloudHeight`, `cloudSpeed`, `cloudColor`로 채워집니다. `renderClouds: false`는 여전히 구름을 전혀 그리지 않습니다.

`sunBrightness`와 `moonBrightness`는 바닐라의 비 페이드에 더해 태양과 달을 흐리게 하며, 바닐라 하늘과 [하늘 렌더러](#하늘-렌더러)의 자체 하늘 모두에 적용됩니다.

`fogDimsSky`를 쓰면 짙은 안개가 하늘을 가릴 수 있습니다. [자체 하늘](#하늘-렌더러)의 태양, 달, 천체, 별과 [스카이박스 및 오로라](#스카이박스-오로라-무지개)는 작용 중인 안개 밀도에 `fogDimsSky`를 곱한 만큼 흐려지며, [시간 창](#time-블록)의 것도 포함됩니다. 스카이박스는 흐려지면서 안개 색을 띱니다. 무지개는 이에 따라 흐려지지 않습니다.

`heat`는 플레이어가 `minTemperature` 이상으로 따뜻한 생물 군계에 서 있는 동안 시야에 물결치는 아지랑이를 겹칩니다. 사막은 2.0, 평원은 0.8입니다. 아지랑이는 몇 초에 걸쳐 나타나고 사라지며 물속에서는 꺼져 있습니다. 그래픽 카드의 셰이더 지원이 필요하고, 관전 시점처럼 다른 전체 화면 셰이더가 켜져 있는 동안에는 꺼져 있습니다.

`mode`는 아지랑이가 나타나는 곳을 정합니다. `screen`은 플레이어가 어디를 보든 화면 아래쪽에 고정된 띠를 일렁이게 합니다. `world`는 대신 땅을 따라갑니다. `startDistance`블록보다 가까운 지형은 선명하게 유지되고, 안개가 모여드는 렌더 거리의 먼 가장자리 쪽으로 아지랑이가 짙어지며, 플레이어가 아래, 정면, 위 어디를 보든 하늘은 일렁이지 않습니다.

| 키                     | 필수   | 값            | 기본값        | 설명                                                                                                |
| ---------------------- | ------ | ------------- | ------------- | --------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | 아니요 | 소수          | `cloudHeight` | 계층이 있는 높이                                                                                    |
| `cloudLayers[].speed`  | 아니요 | 소수          | `cloudSpeed`  | 흐르는 속도. `0`이면 정지하고 음수면 반대로 흐릅니다                                                |
| `cloudLayers[].color`  | 아니요 | 16진수 색상   | `cloudColor`  | 계층의 색조                                                                                         |
| `heat.strength`        | 아니요 | 소수, 0에서 1 | `0.1`         | 아지랑이의 세기                                                                                     |
| `heat.minTemperature`  | 아니요 | 소수          | `1.5`         | 아지랑이가 생기는 가장 낮은 생물 군계 온도                                                          |
| `heat.dayOnly`         | 아니요 | 불리언        | `true`        | `true`이면 아지랑이가 햇빛과 함께 옅어져 밤에는 사라집니다. `false`이면 낮에도 밤에도 줄지 않습니다 |
| `heat.mode`            | 아니요 | 문자열        | `screen`      | 아지랑이가 나타나는 곳, `screen` 또는 `world`                                                       |
| `heat.startDistance`   | 아니요 | 소수          | `32`          | `world` 모드에서 아지랑이가 시작되는 거리(블록)                                                     |
| `fogDimsSky`           | 아니요 | 실수, 0에서 1 | `0`           | 안개가 하늘을 얼마나 흐리게 할지 정합니다. `0`이면 하늘을 건드리지 않습니다                         |

### 완전한 어둠

*차원*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness`는 게임이 어디에나 더하는 최소 밝기를 없앱니다. 그래서 횃불이 없는 동굴이나 방은 캄캄해지고, 블록 빛과 하늘 빛만 보입니다. 이 키를 빼면 차원은 늘 보이던 대로입니다. RDPL 자체 차원에서 쓸 수 있고, [기존 차원](#기존-차원)용 파일을 통해 오버월드, 네더, 엔드, 다른 모드의 차원에서도 쓸 수 있습니다. 그런 파일이 없는 차원은 평소 밝기를 그대로 유지합니다. 클라이언트에서만 그려지므로 서버가 몹 스폰과 작물 성장에 세는 밝기는 그대로입니다.

`mode`는 밤의 하늘 빛을 어떻게 할지 정합니다. `full`은 밤의 하늘 빛도 없앱니다. `block`은 바닐라의 밤 하늘 빛을 그대로 두고 블록 빛의 하한만 없앱니다. `moon`은 밤의 하늘 빛을 달에 맞춥니다. `moonLight`에는 달이 0, 25, 50, 75, 100% 보일 때의 다섯 값을 `0`(캄캄함)부터 `1`(낮처럼 밝음)까지 적습니다. `0`이면 달이 보이지 않는 밤은 완전히 어둡습니다.

네더에서는 `darkness`가 네더 자체의 더 높은 하한도 없앱니다. 다만 파일에 `ambientLight`가 있으면 그 값이 정합니다. 엔드에서는 모든 것을 조금 밝히는 고르게 퍼진 은은한 빛이 남습니다. `endGlow`를 `false`로 하면 그 빛도 없앱니다. 야간 투시는 여전히 어둠을 밝힙니다.

`grayNight`는 `block`과 `moon` 모드에서 하늘 빛이 닿는 곳을 바닐라 밤의 옅은 파란색 대신 회색으로 그립니다. `block` 모드에서는 조금 더 밝게도 합니다. `full` 모드에서는 플레이어에게 야간 투시가 있는 동안 같은 회색이 됩니다. `gamma`는 플레이어가 그 차원에 있는 동안 밝기 설정을 그 값으로 고정하며, 비디오 설정의 슬라이더는 그 값을 보여 주고 움직이지 않습니다.

| 키                   | 필수   | 값                         | 기본값                           | 설명                                                                                                          |
| -------------------- | ------ | -------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | 아니요 | 문자열                     | `full`                           | `full`, `block`, `moon` 중 하나. 위 설명 참고                                                                 |
| `darkness.moonLight` | 아니요 | 0에서 1 사이 소수 5개 목록 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | `moon` 모드에서 달이 0, 25, 50, 75, 100%일 때의 밤 하늘 빛                                                    |
| `darkness.grayNight` | 아니요 | 불리언                     | `false`                          | `true`이면 `block`과 `moon` 모드에서 밤 하늘 빛을 회색으로 바꿉니다. `false`이면 밤 하늘 빛이 회색이 아닙니다 |
| `darkness.endGlow`   | 아니요 | 불리언                     | `true`                           | `true`이면 엔드의 고르게 퍼진 은은한 빛을 남깁니다. `false`이면 없앱니다                                      |
| `darkness.gamma`     | 아니요 | 소수, 0에서 1              | 없음                             | 이 차원에서 밝기 설정을 고정합니다                                                                            |

### 눈, 유체, 별, 번개

*차원*

이 키들도 `sky` 블록 안에 놓이며, 마찬가지로 클라이언트에서만 그려집니다.

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint`는 자작나무 잎의 색에만 곱해집니다. 지정하지 않으면 자작나무 잎도 다른 잎처럼 `foliageTint`를 따릅니다.

`grassTint`는 풀, 키 큰 풀, 고사리, 사탕수수의 색을, `foliageTint`는 나뭇잎과 덩굴의 색을 물들입니다. 기본 `tintMode`에서는 생물 군계 고유의 색이 여전히 비쳐 보입니다. 두 키 모두 환경의 `sky` 안에서 동작하며, 계절이 식물의 색을 바꾸는 방식이 이것입니다. 손에 든 아이템과 메뉴 속 아이템은 색이 바뀌지 않습니다.

`tintMode`는 `grassTint`, `foliageTint`, `birchTint`가 식물 고유의 색과 만나는 방식을 정합니다. 기본값인 `multiply`는 곱하기 연산을 하므로 생물 군계의 색이 여전히 비쳐 보입니다. `overlay`는 생물 군계의 밝고 어두운 정도를 유지하면서 색을 틴트 쪽으로 끌어당기며, 중간 회색 `#808080`이면 거의 원래대로 둡니다. `absolute`는 텍스처의 음영을 제외하면 모든 생물 군계에서 틴트 색 자체를 칠합니다. 바닐라가 고정된 한 가지 색으로 그리는 자작나무와 가문비나무 잎도 이 색을 받으므로, `absolute` 상태의 `birchTint`는 자작나무에 고유한 색을 줍니다. 지정하지 않은 틴트는 모든 모드에서 식물 고유의 색을 유지합니다.

`snowColor`는 지면의 눈 층과 눈 블록에 색조를 입힙니다. 생물 군계 자체의 `snowColor`가 차원의 값보다 우선하며, 색은 풀과 마찬가지로 생물 군계 경계에서 섞입니다.

`waterFogColor`와 `lavaFogColor`는 물속이나 용암 속에서 카메라가 보는 안개 색을 대체합니다. 밤, 깊이, 야간 투시는 바닐라 색에 대해서와 마찬가지로 이 색도 어둡게 하거나 밝게 합니다.

`starColor`는 바닐라 하늘과 [하늘 렌더러](#하늘-렌더러)의 자체 하늘 모두에서 별에 색조를 입힙니다. `starTwinkle`은 별을 반짝이게 합니다. 별은 여덟 그룹으로 나뉘어 각자의 속도로 어두워졌다 밝아지며, 값은 얼마나 깊이 어두워지는지를 나타내므로 `1`이면 한 그룹이 가장 어두운 지점에서 완전히 사라집니다.

`lightningColor`는 번개에 색조를 입힙니다.

| 키               | 필수   | 값                                    | 기본값        | 설명                                                                                             |
| ---------------- | ------ | ------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------ |
| `snowColor`      | 아니요 | 16진수 색상                           | 흰색          | 눈 층과 눈 블록의 색조                                                                           |
| `waterFogColor`  | 아니요 | 16진수 색상                           | `050533`      | 물속 안개 색                                                                                     |
| `lavaFogColor`   | 아니요 | 16진수 색상                           | `991A00`      | 용암 속 안개 색                                                                                  |
| `starColor`      | 아니요 | 16진수 색상                           | 흰색          | 별 색조                                                                                          |
| `starTwinkle`    | 아니요 | 소수, 0에서 1                         | `0.0`         | 반짝일 때 별이 얼마나 깊이 어두워지는지. `0`이면 일정하게 유지됩니다                             |
| `grassTint`      | 아니요 | 16진수 색상                           | 흰색          | 풀, 키 큰 풀, 고사리, 사탕수수의 색을 `tintMode`에 따라 물들입니다                               |
| `foliageTint`    | 아니요 | 16진수 색상                           | 흰색          | 나뭇잎과 덩굴의 색을 `tintMode`에 따라 물들입니다                                                |
| `birchTint`      | 아니요 | 16진수 색상                           | `foliageTint` | 자작나무 잎의 색을 `tintMode`에 따라 물들입니다                                                  |
| `tintMode`       | 아니요 | `multiply`, `overlay` 또는 `absolute` | `multiply`    | 세 가지 식물 색조가 식물 자체의 색과 만나는 방식입니다: 곱하거나, 덧씌우거나, 그 색을 대신합니다 |
| `lightningColor` | 아니요 | 16진수 색상                           | `737380`      | 번개 색조                                                                                        |

### 스카이박스, 오로라, 무지개

*차원*

이 키들도 `sky` 블록 안에 놓이며, 마찬가지로 클라이언트에서만 그려집니다.

```json
{
  "sky": {
    "skybox": {
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox.yaw`는 스카이박스를 위에서 볼 때 시계 방향으로 돌리고, `skybox.pitch`는 동서 축을, `skybox.roll`은 남북 축을 중심으로 기울이며, `skybox.spin`은 자체 극을 축으로 게임 시간 1초당 도수만큼 `pitch`와 `roll` 뒤에 계속 돌립니다. 양수는 `yaw`처럼 위에서 볼 때 시계 방향입니다. `skybox.followsTime`을 `true`로 두면 별과 함께 하루 동안 돕니다. `aurora.yaw`는 커튼을 위에서 볼 때 시계 방향으로 돌립니다. 무지개, 일출·일몰의 노을, 별은 돌지 않습니다.

여섯 면 대신 하늘 전체를 감싸는 이미지 한 장을 쓰는 경우:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox`는 일출 빛, 태양, 달, 별 뒤의 하늘에 직접 만든 이미지를 그립니다. 정육면체의 여섯 면을 전체 텍스처 경로로 모두 지정하며, 정육면체를 펼친 배치를 따릅니다. `up`은 `north`의 윗변과, `down`은 아랫변과 맞닿고, `west`는 그 왼쪽, `east`는 오른쪽에 있으며, `south`는 `east` 다음에 이어집니다. 또는 면 대신 `panorama`만 지정할 수도 있습니다. 하늘 전체를 감싸는 2:1 이미지 한 장으로, 왼쪽 가장자리가 북쪽을 향하고 시계 방향으로 동쪽, 남쪽, 서쪽을 지나며, 맨 윗줄은 바로 위, 맨 아랫줄은 바로 아래입니다. 면이 빠져 있고 `panorama`도 없는 스카이박스는 제외되며 로그에 오류가 기록됩니다.

`aurora`는 밤에 북쪽 하늘 낮은 곳에 빛나는 커튼을 드리웁니다. 커튼은 천천히 일렁이고 해가 질 때 서서히 나타나며, 낮과 비 오는 날에는 사라집니다. `color`는 커튼 아랫부분의 색이고 `topColor`는 위쪽에서 옅어지며 이어지는 색입니다.

`rainbow`는 낮에 비가 그치면 태양 반대편에 무지개를 보여 줍니다. 비가 끝난 뒤 2분에 걸쳐 사라지며, 새 소나기가 오면 지워집니다.

스카이박스, 오로라, 무지개도 [천체](#하늘-렌더러)처럼 각각 연구를 기다릴 수 있습니다. `gate`에 [게이트](06-the-world-2.md#게이트)의 이름을 주면, 그 게이트가 플레이어에게 열렸을 때만 보입니다. 무지개는 `true` 대신 객체를 쓰면 됩니다.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

바닐라에는 차원 고유의 하늘 이미지, 오로라, 무지개를 지정하는 키가 없으므로 이 키들은 모든 버전에서 똑같이 동작합니다.

| 키                   | 필수   | 값                                       | 기본값   | 설명                                                                                                                                                      |
| -------------------- | ------ | ---------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | 아니요 | 텍스처 경로                              | 없음     | 정육면체의 한 면: `up`, `down`, `north`, `east`, `south`, `west`. 여섯 면을 모두 지정하세요                                                               |
| `skybox.panorama`    | 아니요 | 텍스처 경로                              | 없음     | 하늘 전체를 감싸는 이미지 한 장으로, 면 대신 쓰입니다                                                                                                     |
| `skybox.yaw`         | 아니요 | 소수, 도                                 | `0`      | 스카이박스를 위에서 볼 때 시계 방향으로 돌립니다                                                                                                          |
| `skybox.pitch`       | 아니요 | 소수, 도                                 | `0`      | 스카이박스를 동서 축을 중심으로 기울입니다                                                                                                                |
| `skybox.roll`        | 아니요 | 소수, 도                                 | `0`      | 스카이박스를 남북 축을 중심으로 기울입니다                                                                                                                |
| `skybox.spin`        | 아니요 | 소수, 도/초                              | `0`      | 스카이박스를 자체 극을 축으로 계속 돌립니다. `pitch`와 `roll` 뒤에 적용됩니다                                                                             |
| `skybox.flip`        | 아니요 | `horizontal`, `vertical`, `both` 중 하나 | 없음     | 스카이박스 전체를 같은 방식으로 뒤집습니다. `horizontal`은 좌우, `vertical`은 상하, `both`는 둘 다입니다. 그 밖의 값은 경고를 남기고 뒤집지 않고 그립니다 |
| `skybox.followsTime` | 아니요 | 불리언                                   | `false`  | `true`이면 스카이박스가 하루 동안 별과 함께 돕니다. `false`이면 돌지 않습니다                                                                             |
| `aurora.color`       | 아니요 | 16진수 색상                              | `40FF90` | 커튼 아랫부분의 색                                                                                                                                        |
| `aurora.topColor`    | 아니요 | 16진수 색상                              | `8040FF` | 커튼이 옅어지는 위쪽의 색                                                                                                                                 |
| `aurora.yaw`         | 아니요 | 소수, 도                                 | `0`      | 커튼을 위에서 볼 때 시계 방향으로 돌립니다. `0`은 북쪽                                                                                                    |
| `rainbow`            | 아니요 | 불리언 또는 객체                         | `false`  | `true` 또는 객체이면 비가 온 뒤 무지개를 보여 줍니다. `false`이면 무지개를 보여 주지 않습니다                                                             |
| `skybox.gate`        | 아니요 | 게이트 이름                              | 없음     | 이 게이트가 플레이어에게 열릴 때까지 각 플레이어에게 스카이박스를 숨깁니다. 게이트가 없는 이름이면 스카이박스를 보여 주고 오류를 로그에 남깁니다          |
| `aurora.gate`        | 아니요 | 게이트 이름                              | 없음     | 오로라도 같습니다                                                                                                                                         |
| `rainbow.gate`       | 아니요 | 게이트 이름                              | 없음     | 무지개도 같습니다                                                                                                                                         |

### `physics` 블록

*차원*

| 키             | 필수   | 값           | 기본값           | 설명                                                                       |
| -------------- | ------ | ------------ | ---------------- | -------------------------------------------------------------------------- |
| `gravity`      | 아니요 | 소수, 0 초과 | `1.0`            | 이곳의 낙하 가속도로, 바닐라에 대한 배율입니다. `0.17`이면 달과 비슷합니다 |
| `fallDamage`   | 아니요 | 소수, 0 초과 | `1.0`            | 이곳의 낙하 피해로, 배율입니다                                             |
| `arrowGravity` | 아니요 | 소수, 0 초과 | `gravity`를 따름 | 이곳에서 화살이 떨어지는 속도로, 배율입니다                                |

[월드 물리](11-reference.md#월드-물리)와 같은 배율이며, 차원에 설정합니다. 이 차원에 대한 월드 템플릿의 `dimension=value` 줄이 여전히 우선하고, 이름 없는 월드 템플릿 값은 자체 값을 설정하지 않은 차원에만 적용됩니다. [Galacticraft 천체](#galacticraft-천체)에서는 Galacticraft가 이 값을 적용합니다.

### 어둠 피해

*차원*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

빛의 밝기가 `brightness` 이하인 곳에 서 있는 플레이어는 `interval` 틱마다 `damage`만큼 피해를 받습니다. 크리에이티브 모드와 관전자 모드 플레이어는 대상이 아니며, Grue 모드가 설치되어 있으면 모든 플레이어가 대상이 아닙니다. 그때는 Grue가 어둠 속에서 대신 사냥합니다. 차원의 ID를 Grue 자체의 차원 화이트리스트에 추가하세요. `brightness`는 플레이어가 서 있는 곳의 빛의 밝기로, 0에서 1 사이입니다. `ambientLight`가 `0`이면 `0.05`는 대략 빛 수준 2 이하를 뜻합니다. 피해는 방어구를 무시하며, 서버만 계산하므로 모드가 없는 플레이어도 피해를 받습니다.

| 키                       | 필수   | 값                      | 기본값 | 설명                                                                                                                                                |
| ------------------------ | ------ | ----------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | 아니요 | 소수, 0 초과            | `2.0`  | 한 번에 잃는 체력. `2.0`은 하트 한 개입니다                                                                                                         |
| `darkDamage.interval`    | 아니요 | 정수, 틱, 1 이상        | `100`  | 피해 사이의 틱 수. `100`은 5초입니다                                                                                                                |
| `darkDamage.brightness`  | 아니요 | 소수, 0에서 1           | `0.05` | 이 밝기 이하에서 피해를 받습니다                                                                                                                    |
| `darkDamage.immunity`    | 아니요 | 포션 이름               | 없음   | 이 효과가 있는 플레이어는 어둠 피해를 받지 않습니다. [노출](05-creatures-and-hazards-2.md#노출)의 `immunity`와 같습니다                             |
| `darkDamage.immuneItems` | 아니요 | 아이템 이름 목록        | 없음   | 방어구 슬롯, 양손, Baubles 슬롯 중 어느 하나를 착용하거나 들고 있는 플레이어는 어둠 피해를 받지 않습니다. 이름에는 `#ore` 또는 `*`도 쓸 수 있습니다 |
| `darkDamage.immuneTeams` | 아니요 | 스코어보드 팀 이름 목록 | 없음   | 이 팀의 구성원은 어둠 피해를 받지 않습니다                                                                                                          |

### 하늘 이벤트

*차원*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

별은 `lightBlock`으로 빛을 낼 수 있습니다. 예: `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`. 이 이벤트로 떨어진 별이 차원에 놓여 있거나 떨어지는 동안, 1초에 두 번쯤 별이 있는 공기 칸에 그 블록이 놓이고, 별이 움직이거나 주워지면 바로 제거됩니다. `lightBlock`은 `light` 레벨이 있고 충돌이 없는 보이지 않는 블록으로 만드세요(`opaque`와 `fullCube`는 false, `lightOpacity`는 0, 작은 `bounds`). 게임은 실행 중에만 빛나는 칸을 기억하므로, 다시 시작하면 남은 빛 블록은 무언가가 치울 때까지 남습니다. 블록에 `minecraft:air`로 바뀌는 `randomTick`(블록 키, 예를 들어 `chance`를 `0.5`로)을 주면 저절로 사라집니다. 운석에는 이 키가 필요 없습니다. 떨어지는 `block`을 `light` 레벨이 있는 블록으로 하면 되기 때문입니다.

`afterVisit`은 월드가 시작된 뒤 언제든 어느 플레이어가 지정한 차원에 다녀온 후의 확률을 바꿉니다. 차원은 `dimensions` 목록과 같은 이름이나 id이고, 그 `chance`는 이벤트의 것과 같은 두 형태(숫자, 또는 `day`와 `night`)를 받습니다. 생략하면 이벤트의 값이 유지됩니다. 그 전까지는 이벤트 자체의 `chance`가 쓰입니다.

1분마다 모든 플레이어에게 `chance` 확률로 별똥별이 떨어집니다. `item` 종류의 아이템이 플레이어에게서 16~48블록 떨어진 곳, 플레이어 위 `height` 블록 높이에 나타나 파티클 자취를 남기며 땅에 떨어지고, 누구나 주울 수 있습니다. 별은 평범한 드롭 아이템이고 자취는 평범한 파티클이므로, 모드가 없는 플레이어에게도 보입니다. 굴림은 차원 안의 플레이어마다 이루어지며, 차원(또는 그 [환경](#환경))에 이 이벤트가 나열된 동안에만 이루어집니다. 떨어진 별은 일반 아이템이므로 다른 드롭과 마찬가지로 월드와 함께 저장됩니다. 재시작 후에도 떨어진 자리에 그대로 놓여 있지만 자취는 보이지 않습니다.

운석은 아래로 날아와 떨어지는 블록입니다. 폭발하고, 구조물을 남기며, 생물도 데려올 수 있습니다. 운석은 굴림이 이루어진 플레이어에게서 `radius` 블록 이내에 떨어집니다. 그 지점이 불러와지지 않은 땅이면 운석은 기다렸다가 그 지점이 처음 불러와질 때 떨어지므로, 아무도 없는 곳에도 떨어집니다. `locateAs`를 쓰면 기다리는 운석도 포함해 모든 운석을 `/locate <name>`으로 찾을 수 있습니다. `keepOff`는 최근 운석 근처에 두 번째 운석이 떨어지지 않게 합니다. 월드의 처음 `graceDays`일 동안에는 운석이 떨어지지 않습니다. 서버가 멈추거나 지역이 언로드될 때 공중에 있던 운석은 월드와 함께 저장되고, 지역이 다시 불러와지면 자취를 남기며 떨어지기를 이어갑니다. 충돌 시 무엇을 할지는 굴림할 때 정해집니다. 운석은 일반 낙하 블록, 파티클, 폭발, 채팅 문구이므로, `block`이 바닐라 블록인 한 모드가 없는 플레이어에게도 보입니다.

| 키                                  | 필수   | 값                                                    | 기본값            | 설명                                                                                                            |
| ----------------------------------- | ------ | ----------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | 예     | `star`, `meteor`                                      | 없음              | 이벤트의 종류. 다른 종류의 항목은 무시됩니다                                                                    |
| `skyEvents[].item`                  | 예     | 아이템 id                                             | 없음              | 떨어지는 아이템. 별에만 해당합니다                                                                              |
| `skyEvents[].chance`                | 아니요 | float, 0에서 1, 또는 { "day": float, "night": float } | `0.3`             | 플레이어마다 매번 적용되는 확률. `1`이면 매번 일어납니다. 객체 형식은 낮과 밤의 확률을 따로 줍니다              |
| `skyEvents[].per`                   | 아니요 | `player_minute`                                       | `player_minute`   | 확률을 굴리는 주기. 플레이어마다 1분에 한 번입니다                                                              |
| `skyEvents[].night`                 | 아니요 | 불리언                                                | `false`           | `true`이면 이 이벤트는 밤에만 일어납니다(낮 확률은 0)                                                           |
| `skyEvents[].height`                | 아니요 | `[min, max]`, 1에서 256                               | `[32, 64]`        | 별이 나타나는 플레이어 위 블록 높이, 또는 운석이 나타나는 지면 위 블록 높이                                     |
| `skyEvents[].sound`                 | 아니요 | 사운드 id                                             | 없음              | 별이 떨어질 때 플레이어 근처에서, 또는 운석이 떨어질 때 그 지점에서 재생되는 소리                               |
| `skyEvents[].trail`                 | 아니요 | 파티클 이름                                           | 없음              | 떨어지는 경로를 따라 남는 파티클. 예: `fireworksSpark`                                                          |
| `skyEvents[].lightBlock`            | 아니요 | 블록 id                                               | 없음              | 별에만 적용. 별이 놓여 있거나 떨어지는 공기 칸에 빛을 내려고 놓는 블록으로, 별이 움직이거나 사라지면 제거됩니다 |
| `skyEvents[].afterVisit.dimension`  | 아니요 | 차원 이름 또는 id                                     | 없음              | 어느 플레이어든 이 차원을 방문하면 `afterVisit.chance`가 `chance`를 대신합니다. `afterVisit`을 쓰면 필수입니다  |
| `skyEvents[].afterVisit.chance`     | 아니요 | 실수 0~1, 또는 { "day": 실수, "night": 실수 }         | 이벤트의 값       | 방문 후에 쓰는 확률. 이벤트의 `night`가 `true`이면 낮 값은 그대로 0이 됩니다                                    |
| `skyEvents[].graceDays`             | 아니요 | 정수, 0 이상                                          | `0`               | 운석 전용. 월드 시작 시 운석이 떨어지지 않는 날 수                                                              |
| `skyEvents[].radius`                | 아니요 | 정수, 0에서 100000                                    | `128`             | 운석 전용. 운석이 떨어질 수 있는, 플레이어에게서 블록 단위 거리                                                 |
| `skyEvents[].block`                 | 아니요 | 블록 id                                               | `minecraft:magma` | 운석 전용. 떨어지는 블록                                                                                        |
| `skyEvents[].keepOff.chunks`        | 아니요 | 정수                                                  | `0`               | 운석 전용. 이 운석에서 이 개수의 청크 이내에는 다른 운석이 떨어지지 않습니다. `0`이면 끕니다                    |
| `skyEvents[].keepOff.ticks`         | 아니요 | 정수                                                  | `0`               | 운석 전용. `keepOff.chunks`가 유지되는 시간(틱)                                                                 |
| `skyEvents[].structures`            | 아니요 | 객체 배열                                             | 없음              | 운석 전용. 충돌 지점에 남는 구조물. 가중치에 따라 하나가 뽑히며, 충돌 지점을 중심으로 놓입니다                  |
| `skyEvents[].structures[].template` | 예     | 구조물 템플릿 id                                      | 없음              | 구조물                                                                                                          |
| `skyEvents[].structures[].weight`   | 아니요 | 정수, 1 이상                                          | `1`               | 뽑힐 확률                                                                                                       |
| `skyEvents[].explosion`             | 아니요 | float, 0에서 16                                       | `0`               | 운석 전용. 충돌 지점에서 폭발의 세기(TNT는 4). `0`이면 폭발이 없습니다                                          |
| `skyEvents[].summons`               | 아니요 | 객체 배열                                             | 없음              | 운석 전용. 충돌 지점에 나타나는 생물                                                                            |
| `skyEvents[].summons[].entity`      | 예     | 엔티티 id                                             | 없음              | 생물                                                                                                            |
| `skyEvents[].summons[].min`         | 아니요 | 정수, 0에서 64                                        | `1`               | 나타나는 최소 수                                                                                                |
| `skyEvents[].summons[].max`         | 아니요 | 정수, 0에서 64                                        | `min`             | 나타나는 최대 수                                                                                                |
| `skyEvents[].message`               | 아니요 | 텍스트                                                | 없음              | 운석 전용. 충돌 시 차원의 모든 플레이어에게 보내는 채팅 한 줄                                                   |
| `skyEvents[].locateAs`              | 아니요 | 이름                                                  | 없음              | 운석 전용. `/locate`가 운석을 찾을 때 쓰는 이름                                                                 |

### `time` 블록

*차원*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows`는 매일 일부 시간대에만 `sky`와 `weather`의 몇몇 키를 바꿉니다. 여기서는 밤에는 안개, 새벽에는 옅은 안개와 붉게 흐려진 태양, 비는 밤에만 내립니다. `from`과 `to`는 24000틱을 한 바퀴로 하는 일반적인 눈금의 하루 중 시각으로, 0이 일출, 6000이 정오, 12000이 일몰, 18000이 자정입니다. `dayLength`에 맞춰 늘어나므로 13000은 언제나 일몰 직후입니다. `from`이 `to`보다 큰 구간은 자정을 넘어 이어집니다. 구간이 겹치면 목록에서 먼저 나오는 것이 적용됩니다. `fixedTime`이 있으면 하루 중 시각이 움직이지 않으므로, 구간은 항상 적용되거나 전혀 적용되지 않습니다.

안개와 태양의 변화는 구간이 시작하고 끝날 때 1~2초에 걸쳐 서서히 바뀝니다. 모든 구간 밖에서는 차원 자체의 키가 적용됩니다.

| 키                                | 필수   | 값                        | 기본값    | 설명                                                                                                                                 |
| --------------------------------- | ------ | ------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | 아니요 | 정수, 틱                  | `24000`   | 이곳에서 낮과 밤 한 번이 지속되는 시간. 달의 위상은 여전히 24000틱마다 한 바퀴 돕니다                                                |
| `windows[].from`                  | 예     | 정수, 0에서 24000         |           | 구간이 시작되는 시각                                                                                                                 |
| `windows[].to`                    | 예     | 정수, 0에서 24000         |           | 구간이 끝나는 시각                                                                                                                   |
| `windows[].sky.fogDensity`        | 아니요 | 소수, 0에서 1             | 차원의 값 | 구간 동안의 [`fogDensity`](#sky-블록)                                                                                                |
| `windows[].sky.fogColor`          | 아니요 | 16진수 색상 또는 `sample` | 차원의 값 | 구간 동안의 [`fogColor`](#sky-블록)                                                                                                  |
| `windows[].sky.sun.color`         | 아니요 | 16진수 색상               | 차원의 값 | 구간 동안의 [`sun.color`](#하늘-렌더러)                                                                                              |
| `windows[].sky.sun.auraColor`     | 아니요 | 16진수 색상               | 차원의 값 | 구간 동안의 [`sun.auraColor`](#하늘-렌더러)                                                                                          |
| `windows[].weather.precipitation` | 아니요 | `false`                   | 차원의 값 | `false`이면 비와 폭풍이 잦아들고 그 구간 동안은 오지 않습니다                                                                        |
| `windows[].weather.alwaysRain`    | 아니요 | 불리언                    | 차원의 값 | `true`: 구간 동안의 [`alwaysRain`](#weather-블록)은 `true`입니다. `false`: 구간 동안의 [`alwaysRain`](#weather-블록)은 `false`입니다 |

구간 안의 그 밖의 키는 로그에 오류를 남기고 무시되며, `precipitation`이 `false`인 차원에서의 `precipitation: true`나 `alwaysRain: true`도 마찬가지입니다.

### `weather` 블록

*차원*

| 키                      | 필수   | 값                      | 기본값                   | 설명                                                                                                                                                                                                                                |
| ----------------------- | ------ | ----------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | 아니요 | 불리언                  | `true`                   | `true`: 날씨는 주기가 정한 대로 돌아갑니다. `false`: 이곳에서는 비, 눈, 폭풍이 전혀 오지 않습니다                                                                                                                                   |
| `lightning`             | 아니요 | 불리언                  | `true`                   | `true`이면 비와 폭풍이 번개와 함께 옵니다. `false`이면 번개 없이 옵니다                                                                                                                                                             |
| `snow`                  | 아니요 | 불리언                  | `true`                   | `true`이면 눈이 쌓입니다. `false`이면 눈이 쌓이지 않습니다                                                                                                                                                                          |
| `freeze`                | 아니요 | 불리언                  | `true`                   | `true`: 추운 곳에서 물이 얼어붙습니다. `false`: 물이 얼지 않습니다                                                                                                                                                                  |
| `alwaysRain`            | 아니요 | 불리언                  | `false`                  | `true`이면 맑은 때 없이 이곳에 항상 비가 내리며, 어떤 `cycle`보다도 우선합니다. `false`이면 `cycle`이 평소대로 날씨를 정합니다. `precipitation`이 `false`이면 무시됩니다                                                            |
| `cycle.rainTicks`       | 아니요 | 정수 또는 `[min, max]`  | `[1000, 4600]`           | 소나기가 지속되는 시간                                                                                                                                                                                                              |
| `cycle.clearTicks`      | 아니요 | 정수 또는 `[min, max]`  | `[1000, 3000]`           | 소나기 사이의 맑은 기간이 지속되는 시간                                                                                                                                                                                             |
| `cycle.maxStrength`     | 아니요 | 소수, 0 초과 1 이하     | `0.6`                    | 소나기가 가장 세게 오는 정도. 소나기마다 이 값의 4분의 1에서 전부 사이를 오갑니다. 뇌우가 치는 동안에는 비가 이 값을 무시하고 최대 세기까지 강해집니다                                                                              |
| `cycle.thunderTicks`    | 아니요 | 정수 또는 `[min, max]`  | 없음                     | 뇌우가 지속되는 시간. 없으면 주기가 뇌우를 일으키지 않습니다                                                                                                                                                                        |
| `cycle.calmTicks`       | 아니요 | 정수 또는 `[min, max]`  | `[12000, 180000]`        | 뇌우 사이의 고요한 기간이 지속되는 시간                                                                                                                                                                                             |
| `cycle.thunderStrength` | 아니요 | 소수, 0 초과 1 이하     | `1`                      | 뇌우가 얼마나 어두워지는지. 번개는 `0.9`를 넘을 때만 칩니다                                                                                                                                                                         |
| `rain.particle`         | 아니요 | 파티클 이름             | `droplet`                | 비가 떨어지는 곳에 튀는 것                                                                                                                                                                                                          |
| `rain.sound`            | 아니요 | 소리 이름               | `minecraft:weather.rain` | 빗소리                                                                                                                                                                                                                              |
| `rain.volume`           | 아니요 | 소수                    | `0.2`                    | 소리 크기로, 비가 머리 위로 내리면 절반이 됩니다                                                                                                                                                                                    |
| `rain.interval`         | 아니요 | 정수                    | `3`                      | 소리가 얼마나 드물게 재생되는지. 높을수록 드물고, `0`이면 기회마다 재생합니다                                                                                                                                                       |
| `rain.color`            | 아니요 | 16진수 색상             | `#FFFFFF`                | 내리는 비의 색조                                                                                                                                                                                                                    |
| `rain.snowColor`        | 아니요 | 16진수 색상             | `#FFFFFF`                | 내리는 눈의 색조                                                                                                                                                                                                                    |
| `rain.colorMode`        | 아니요 | `multiply` 또는 `solid` | `multiply`               | `rain.color`가 비 텍스처와 어떻게 합쳐지는지 정합니다. `multiply`는 회청색 줄무늬에 색을 곱하므로 밝은 색은 어둡게 나옵니다. `solid`는 줄무늬의 모양과 투명도를 유지한 채 `rain.color`로 그립니다. 밤의 빛은 여전히 어둡게 만듭니다 |
| `rain.angle`            | 아니요 | 소수, 0에서 180         | `0`                      | 수직 아래에서부터의 각도: `90`은 옆으로 불고 `180`은 곧장 위로 솟습니다. 최대 75도까지만 기울어진 채 그려집니다                                                                                                                     |
| `rain.heading`          | 아니요 | 소수, 도                | `0`                      | 부는 방향: `0`은 남쪽, `90`은 서쪽, `180`은 북쪽, `270`은 동쪽                                                                                                                                                                      |
| `rain.splashColor`      | 아니요 | 16진수 색상             | 색조 없음                | 비가 떨어지는 곳에 생기는 물방울의 색조. 없으면 물방울에 색조가 입혀지지 않습니다                                                                                                                                                   |
| `rain.splashUpward`     | 아니요 | 불리언                  | `false`                  | `true`: 솟아오르는 비(`angle`이 `90` 초과)도 여전히 지면에 튀고 소리를 재생합니다. `false`: 솟아오르는 비는 튀지도 소리를 내지도 않습니다                                                                                           |
| `wind.gust`             | 아니요 | 소수, 0에서 90          | `15`                     | 돌풍이 절정일 때 `angle`에 더하는 각도로, 수평을 넘지 않습니다                                                                                                                                                                      |
| `wind.every`            | 아니요 | 정수 또는 `[min, max]`  | `[200, 600]`             | 한 돌풍에서 다음 돌풍까지의 틱                                                                                                                                                                                                      |
| `wind.swing`            | 아니요 | 소수, 0에서 180         | `30`                     | 돌풍이 `heading`을 양쪽으로 흔드는 각도                                                                                                                                                                                             |

`wind` 블록은 비에 돌풍을 일으킵니다. 이따금 돌풍이 비를 최대 `gust`도 더 기울이고 방향을 한쪽으로 최대 `swing`도 틀며, 4초 안에 일어났다 잦아듭니다. 돌풍은 `every`틱 간격으로 옵니다. 비와 눈도 함께 기울고, 차원의 환경 파티클도 돌풍 여부와 관계없이 비가 기운 방향으로 흘러갑니다. `rain` 블록 없이 `wind` 블록만 있으면 비에 기본값이 적용됩니다.

다른 차원은 오버월드의 비를 공유합니다. `cycle`은 이 차원에 자체 날씨를 줍니다. 오버월드의 상태와 관계없이 위의 타이밍으로 소나기가 오고 갑니다. `thunderTicks`가 있으면 자체 타이밍으로 뇌우도 칩니다. 뇌우가 소나기와 겹치면 소나기가 최대 세기가 되고, 하늘이 어두워지며, `lightning`이 `true`이면 번개가 칩니다. [월드 템플릿](#월드-템플릿)의 `weatherCeiling`은 여전히 비가 닿는 최대 높이를 제한합니다. `precipitation: false`인 [시간 구간](#time-블록)은 비를 그날의 나머지 시간으로 한정합니다. 이미 내리던 소나기는 몇 초 안에 잦아들고 날씨는 구간이 끝날 때까지 기다리며, `alwaysRain`인 구간은 그 시간대에 비가 쏟아지게 합니다.

`rain` 블록은 `cycle`이 있든 없든 이곳에서 비와 눈이 보이고 들리는 방식을 바꾸며, 없으면 바닐라와 같게 보이고 들립니다. Galacticraft 행성이나 위성에서도 똑같이 동작합니다.

### `ambience` 블록

*차원*

| 키               | 필수   | 값                     | 기본값           | 설명                                                                                                                                                                           |
| ---------------- | ------ | ---------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `music`          | 아니요 | 소리 이름              | 없음             | 평소 트랙 대신 이곳에서 재생되는 음악으로, 크리에이티브에서도 재생됩니다. 도착하면 이전 트랙이 중간에 끊깁니다                                                                 |
| `musicDelay`     | 아니요 | 정수 또는 `[min, max]` | `[12000, 24000]` | 두 트랙 사이의 정적 틱                                                                                                                                                         |
| `loopSound`      | 아니요 | 소리 이름              | 없음             | 이곳에 있는 동안 반복되는 소리로, 도착할 때 서서히 커지고 떠날 때 서서히 작아집니다                                                                                            |
| `ambientSound`   | 아니요 | 소리 이름              | 없음             | 최신 생물 군계가 자체 소리를 더하는 방식처럼 이따금 재생되는 소리. 서버가 해당 플레이어에게만 보냅니다                                                                         |
| `soundChance`    | 아니요 | 0.0에서 1.0            | `0.0111`         | 매 틱 `ambientSound`가 재생될 확률                                                                                                                                             |
| `particle`       | 아니요 | 파티클 이름            | 없음             | 주변 공중에 떠다니는 파티클로, `depthsuspend`, `townaura`, `reddust`, `mobSpellAmbient` 같은 게임의 파티클 이름 중 하나                                                        |
| `particleChance` | 아니요 | 0.0에서 1.0            | `0.00625`        | 파티클의 밀도로, 최신 생물 군계와 같은 방식으로 셉니다. 매 틱 16블록 이내의 약 667곳과 32블록 이내의 667곳을 시도하며, 꽉 찬 블록이 아닌 곳마다 이 확률로 파티클을 보여 줍니다 |
| `particleColor`  | 아니요 | 16진수 색상            | 없음             | 색조를 받는 파티클(`reddust`, `mobSpell`, `mobSpellAmbient`)의 색조                                                                                                            |

`ambience` 블록은 최신 생물 군계처럼 차원에 고유한 음악, 소리, 떠다니는 파티클을 줍니다. 파티클 비디오 설정은 바닐라 파티클과 마찬가지로 파티클을 줄이며, 게임의 동굴 소리는 계속 재생됩니다.

### 환경

*차원*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments`는 게임 도중에 바꿀 수 있는 다른 모습을 차원에 줍니다. 각 환경은 차원 자체의 `sky`와 `ambience` 키 위에 덮는 키 묶음입니다. 빠진 키는 차원의 값을 그대로 쓰고, `sun`이나 `aurora` 같은 객체는 차원의 객체와 합쳐지며, `cloudLayers`나 `bodies` 같은 목록은 차원의 목록을 대신합니다. `sun`, `moon`, `bodies`, `stars`를 정하면 [하늘 렌더러](#하늘-렌더러)가 쓰이고, `renderSky`, `renderClouds`, `renderWeather`는 바닐라 렌더링을 껐다가 다시 켭니다. 환경은 [시간 `windows`](#time-블록)도 줄 수 있으며, 겹치는 곳에서는 차원 자체의 창보다 앞에 놓입니다. 환경에서는 `dayLength`를 바꿀 수 없습니다. 환경의 `time.dayLength`는 로그에 오류를 남기며 무시되고, 이를 위한 키는 아래의 `rules.dayLength`입니다.

`/rdplserver environment <dimension> <name>`은 차원을 한 환경으로 바꾸고, `default`는 차원 고유의 모습으로 되돌립니다. `/rdplserver environment`만 쓰면 환경이 있는 차원과 각 차원이 지금 쓰는 환경을 보여 줍니다. 권한 레벨 2 명령이라 함수에서 실행할 수 있으므로, [카드 규칙](08-game-modes.md#카드)의 `runs`, 점수 계산의 턴이나 라운드, 습격, 명령 블록이 하루 중 특정 시간, 특정 날, 일정한 플레이 시간 뒤나 다른 어떤 트리거로든 하늘을 바꿀 수 있습니다. 차원은 `id`의 숫자로 지정합니다. 사용 중인 환경은 월드와 함께 저장되므로 재시작해도 유지되고, 서버는 접속하는 플레이어마다, 그리고 바뀔 때는 모두에게 보냅니다. [시간 창](#time-블록)은 그 위에 계속 적용됩니다.

`layered`가 `true`인 환경은 계절처럼 쓰이고 있는 차원 전체 환경을 대신하지 않습니다. `biomes`가 있는 환경처럼 그 옆에서 켜지며, 차원 전체 또는 자신의 `biomes`를 덮습니다. 생략한 키는 아래 환경에서 가져오므로, `skyColor`만 준 붉은 달은 계절의 색조를 유지하고, `crops`만 준 것은 계절의 `saplings`를 유지합니다. `fade`는 환경이 켜질 때 안개 농도, 안개 색, 태양 색이 서서히 나타나고 꺼질 때 서서히 사라지는 데 걸리는 틱 수입니다. 기본값 `0`은 한꺼번에 바꿉니다.

`biomes`가 있는 환경은 그 생물 군계 안에서만 적용됩니다. `/rdplserver environment <dimension> <name>`은 차원 전체가 쓰는 환경은 그대로 두고 그것을 함께 켜며, `/rdplserver environment <dimension> <name> off`는 다시 끕니다. 차원 전체가 쓰는 환경에 `off`를 쓰면 차원이 고유의 모습으로 돌아갑니다. 여러 개를 동시에 켤 수 있고, 생물 군계가 겹치는 곳에서는 마지막에 켠 것이 우선합니다. 그 생물 군계 중 하나에 서 있는 플레이어에게는 그것이 보이고, 다른 곳에서는 차원이 전과 같이 보입니다. 사용 중인 모든 환경은 같은 방식으로 목록에 나오고, 저장되고, 전송됩니다.

환경은 `biomes`와 함께 또는 대신 `structures`를 지정할 수도 있습니다. 항목은 [카드 규칙](08-game-modes.md#카드)의 `structures`와 같습니다. `Village`, `Temple` 등 게임의 다른 구조물, 팩 고유의 구조물 이름, 또는 팩의 마을 구역을 가리키는 `plot:<id>`를 쓸 수 있습니다. 그러면 환경은 그 구조물 중 하나 안의 장소에만 적용되며, `biomes`와 `structures`를 함께 쓰면 둘 다 만족하는 장소에만 적용됩니다. 블록에 대한 답은 한 번 계산되어, 월드의 마을이 바뀌거나 서버가 재시작될 때까지 유지됩니다. `structures`를 따르는 것은 서버 키(`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules`, `raids`)뿐입니다. 이런 환경의 `sky`와 `ambience`는 장소별로 표시되지 않는데, 클라이언트는 구조물을 알지 못하기 때문입니다.

환경에는 `spawning` 블록도 둘 수 있으며, 환경이 켜져 있는 동안 차원의 자연 스폰을 바꿉니다. 비율과 상한 키는 [스폰](09-control-2.md#스폰)과 이름과 뜻이 같고, 월드와 생물 군계의 값을 대체합니다. `weights`는 이름을 든 몹이 뽑히는 빈도를 조정합니다. `10`이면 열 배 더 잘 뽑히고, `0`이면 저절로는 스폰되지 않습니다. `biomes`가 있으면 이 블록은 그 안에서만 적용되고, 여러 환경이 겹치는 곳에서는 하늘과 마찬가지로 마지막에 켠 것이 정합니다. 상한은 바닐라처럼 차원 전체에서 몹 종류를 세지만, 새 스폰을 막는 것은 블록이 적용되는 곳에서만입니다. 블록에서 뺀 키는 평소 값을 그대로 씁니다. 환경을 끄면 이 모든 것이 곧바로 끝납니다. 이미 스폰된 몹은 남습니다. 비율은 월드의 스폰 비율이 적용되는 곳이라면 어디든 적용되며 스포너에서 나온 몹도 포함됩니다. 상한과 가중치는 자연 스폰에만 영향을 주고, 알과 명령은 결코 영향을 받지 않습니다.

환경에는 `growth` 블록도 둘 수 있으며, 환경이 켜져 있는 동안 차원의 성장 속도를 높이거나 늦춥니다. `crops`는 작물, 줄기, 카카오, 네더 와트, 사탕수수, 선인장, 코러스 꽃, 그리고 Forge의 작물 성장 이벤트로 자라는 모드 식물에 적용되고, `saplings`는 묘목이 나무로 자라는 속도, `animals`는 새끼 동물이 어른이 되는 속도, `breeding`은 번식한 동물이 다시 번식할 수 있게 되기까지의 속도에 적용됩니다. `breeding`이 `0`이면 먹이를 먹여도 새끼가 태어나지 않습니다. 각 값은 `0`부터 `100`까지의 배수로, `1`은 평소 속도, `0.5`는 절반, `2`는 두 배, `0`은 멈춤입니다. 1보다 크면 게임이 식물을 성장시키려고 고를 때마다 성장 기회가 추가로 주어지므로 빛, 흙, 물 조건은 그대로 따집니다. 뼛가루, 먹이 주기, 명령은 결코 영향을 받지 않습니다. `biomes`가 있으면 이 블록은 그 안에서만 적용되고, 여러 환경이 겹치는 곳에서는 하늘과 마찬가지로 마지막에 켠 것이 정합니다. 블록에서 뺀 키는 평소 속도를 그대로 씁니다. 환경을 끄면 평소 속도로 곧바로 돌아오며, 이미 자란 것은 그대로 남습니다.

`growth` 안에서 `byBlock`은 작물 또는 묘목 블록 하나, 또는 그룹의 속도를 `crops`나 `saplings` 값 대신 정합니다. 키는 `minecraft:wheat` 같은 블록 ID이거나, `#treeSapling` 같은 광물 사전 이름을 뜻하는 `#이름`이고, 값은 `0`부터 `100`까지의 수입니다. 블록 ID가 `#이름`보다 우선하며, `#이름` 두 개가 모두 맞으면 먼저 적은 쪽이 이깁니다. `#이름`은 처음 필요할 때 찾아보며, 그 광물 사전 항목에 든 아이템의 블록에 해당합니다. `#cropWheat` 같은 씨앗의 이름은 그 씨앗이 심는 작물에 닿습니다. `tooltip`은 씨앗, 묘목, 작물 아이템에 속도를 보여 줍니다. `here`는 들고 있는 사람이 서 있는 환경의 속도, `year`는 거기에 차원의 계절마다 한 줄을 더하며, 기본값 `off`는 아무것도 보여 주지 않습니다. `waiver`는 목록에 있는 블록이 위에 놓인 식물의 속도를 끌어올립니다. 겨울 작물 위의 유리가 그 예입니다. `blocks` 중 하나가 식물 바로 위 `within`칸 이내에 있는 동안, 식물은 `kinds`에 적은 종류에 한해 환경의 속도 대신 `scale`로 자랍니다. `clear`를 `true`로 두면 식물과 목록의 블록 사이에 완전히 불투명한 블록이 없어야 하므로, 그 사이에 돌 반 블록 지붕이 있으면 예외가 끝납니다. 동물과 번식은 `byBlock`도 `waiver`도 쓰지 않습니다.

`water`는 자신이 덮는 식물이 가까이에 목록의 유체가 있어야 하게 합니다. `blocks`가 없으면 팩 작물을 포함한 모든 작물 블록과 줄기 블록, 팩 묘목을 포함한 모든 묘목 블록을 덮고, 선인장, 사탕수수, 네더 사마귀, 코러스, 코코아와 다른 모드의 식물은 `blocks`에 이름이 있을 때만 덮습니다. `except`는 블록을 다시 뺍니다. 식물은 `fluids`에 든 유체의 블록이 식물에서 옆으로 `within`칸 이내, 위아래로 `height`층 이내에 있을 때 물이 있는 것으로 칩니다. 유체는 Forge 유체 이름으로 찾으므로 `mymod:molten`은 `molten` 유체를 찾습니다. 흐르는 물은 수원으로 치며, `flowing: false`이면 수원 블록만 셉니다. `shape`는 `box` 또는 `diamond`입니다. 물이 없는 동안에는 환경, `byBlock` 또는 `waiver`가 준 식물의 속도에 `scale`을 곱하며, 기본값 `0`은 성장을 멈추고 `0.25`는 4분의 1 속도로 자라게 합니다. `farmland`를 `true`로 두면 식물 아래의 젖은 농지를 물로 치고, `rain`을 `true`로 두면 식물에 내리는 비를 물로 칩니다. `waiver`를 `true`로 두면 환경의 `waiver`가 적용되는 식물은 물이 필요 없습니다. `bonemeal`을 `true`로 두면 물이 없는 덮인 식물에 뼛가루를 주는 것이 거부되며 뼛가루도 줄지 않습니다. `breaks`를 `true`로 두면 물이 없는 덮인 식물은 게임이 다음 성장 시도 때 떨어져 나가고 전리품을 떨어뜨립니다. 성장이 그냥 멈추는 것과 다릅니다. 로드되지 않은 청크의 식물은 멈추거나 부서지지 않습니다. RDPL은 바닐라 작물을 물에 잠기게 만들지 않으므로, 물속에 선 식물은 물 조건을 대신하지 못합니다. Dynamic Trees 묘목은 자체 코드로 자라므로 `water`가 성장을 바꾸지 않고 부수지도 않습니다. `blocks`에 든 묘목은 `bonemeal`의 영향만 받습니다. `tooltip`을 `true`로 두면 들고 있는 씨앗이나 묘목에 들고 있는 사람이 선 자리에 물이 있는지 보입니다.

`growth` 안에서 `sneak`은 플레이어가 웅크릴 때 주변 식물을 자라게 합니다. 플레이어가 땅 위에서 웅크리기 시작할 때마다, `radius` 칸 안의 좌우 식물과 `height` 칸 안의 위아래 식물 각각이 `chance` 확률로 자라며, 가까운 식물부터 최대 `most`개까지 자랍니다. `mode`가 `bonemeal`이면 식물은 빛과 상관없이 뼛가루를 받은 것처럼 자랍니다. `tick`이면 `ticks`번의 무작위 틱(기본값은 한 번)을 받는데, 이는 여전히 빛과 다른 성장 규칙을 따르며 보통 더 적게 자라게 합니다. `auto`이면 뼛가루를 받는 식물은 그렇게 자라고, 무작위 틱을 받는 다른 식물(사탕수수, 선인장, 익은 줄기 등)은 최대 16까지의 `ticks`번 무작위 틱을 받습니다. 이는 `tick` 모드가 주는 무작위 틱 수이기도 합니다. `blocks`가 없으면 식물은 작물, 줄기, 코코아, 네더 사마귀, 묘목이며(Dynamic Trees 묘목 포함), `blocks`는 블록 ID 또는 `#name`(`#treeSapling` 같은 광물 사전 이름) 목록으로 이를 대신하고, `except`는 `blocks`나 기본값이 고르더라도 절대 자라지 않는 블록을 나열합니다. 이 환경에서 성장 속도가 `0`인 식물(`crops`, `saplings`, `byBlock` 또는 `waiver`로 정한 것)은 웅크리기로 자라지 않으며, 다른 속도는 이를 바꾸지 않습니다. `hunger`는 무언가를 자라게 한 웅크리기마다 그만큼의 음식 포인트를 소모하며, 음식 수치에서 곧바로 빠집니다. 플레이어의 음식 수치가 그보다 낮으면 웅크리기는 무시되며, 창조 모드 플레이어는 아무것도 내지 않습니다. `cooldown`은 한 플레이어의 셈에 드는 두 웅크리기 사이의 최소 틱 수이므로, 키를 누르고 있거나 빠르게 두드려도 추가로 자라는 것은 없습니다. `particles`는 자란 식물마다 뼛가루 반짝임을 보여 주고, `sound`는 풀 소리를 더하며(1.12.2에는 뼛가루 소리가 없습니다), `gameModes`는 셈에 드는 게임 모드를 제한합니다. 관전자는 언제나 셈에 들지 않습니다. `items`는 플레이어가 양손 중 하나에 맞는 아이템을 들고 있을 때만 웅크리기를 셈에 넣고, `equipment`는 나열된 모든 슬롯에 맞는 아이템이 있을 때만 셈에 넣으며, `enchantment`는 그 아이템들이 각각 해당 마법 부여를 지니도록 추가로 요구합니다. `damage`는 자란 식물마다 맞는 아이템 각각의 내구도를 그만큼 깎으며, 창조 모드 플레이어의 아이템은 깎이지 않습니다. `grass`를 `true`로 두면 보조 손에 잔디 블록을 든 플레이어가 범위 안의 흙을 `chance` 확률로 잔디로 바꿀 수 있습니다. `toggle`을 `true`로 두면 각 플레이어가 `/rdplserver sneak off`와 `/rdplserver sneak on`으로 자신의 효과를 끄고 켤 수 있습니다(단어 없이 실행하면 상태는 바뀌지 않습니다). 선택은 기억되며, 명령은 `toggle`이 `true`가 아닌 곳에서만 효과가 꺼져 있다고 알려 줍니다. `radius`는 16까지 될 수 있고 범위가 커질수록 비용이 늘어나므로, `most`는 여전히 웅크리기마다 자라는 식물 수를 제한합니다. 서버나 통합 서버에서만 작동하며, 가짜 플레이어(플레이어 역할을 하는 기계)는 절대 셈에 들지 않습니다.

환경에는 `mobs` 블록도 넣을 수 있습니다. 환경이 켜져 있는 동안 차원의 몹을 바꾸며, 블러드문 같은 이벤트에 쓸 수 있습니다. `entities`는 바꿀 몹을 id로, 또는 `#monster`, `#creature`, `#ambient`, `#water_creature`, `#skeleton` 종류로 지정하며, 생략하면 모든 몬스터가 대상입니다. `except`는 같은 형식으로 이 블록이 건드리지 않을 몹을 지정하며, 이 블록은 `entities`가 포함하는 몹에만 적용됩니다. `fireImmune`을 `true`로 설정하면 환경이 켜져 있는 동안 햇빛, 불, 용암으로 몹이 불에 타지 않습니다. `mobs`는 각각 자체 `entities`를 가진 객체의 목록일 수도 있으며, 몹은 자신을 포함하는 목록의 첫 객체를 받습니다. `health`, `damage`, `speed`는 몹의 최대 체력, 근접 공격 피해, 걷는 속도에 곱해지며, 몹의 현재 체력은 최대 체력에 맞춰 늘어나거나 줄어듭니다. `equipment`는 몹이 비워 둔 슬롯에 아이템을 주고, 몹이 죽을 때 그 아이템을 떨어뜨릴 확률도 정합니다. 몹이 어느 환경을 받을지는 생성되거나 불러와질 때 서 있는 곳에서 정해지며, 환경이 전환될 때마다 불러와진 모든 몹에 대해 다시 정해집니다. `biomes`와 겹침 처리는 하늘과 같습니다. 몹은 그 환경이 켜져 있는 동안 재시작 후에도 변화를 유지합니다. 환경이 꺼지면 체력, 피해, 속도가 원래대로 돌아가고, 환경이 준 장비는 몹이 여전히 들고 있다면 사라집니다. `effects`는 환경이 켜져 있는 동안 몹에게 포션 효과를 주며, 각각 `potion` id와 `amplifier`(0은 I 단계)를 가집니다. 입자는 표시되지 않습니다. 몹이 이미 그 포션을 가지고 있다면 자기 것을 유지하며, 언데드 몹은 재생이나 독을 받지 않습니다. 환경이 꺼지면 이 효과도 사라집니다. `effectPool`은 `effects`와 같지만, 몹마다 풀에서 무작위로 고른 효과를 최대 하나만 받으며, `chance`가 몹이 효과를 받을지 여부를 정합니다. `vanish`를 `true`로 설정하면, 환경이 꺼질 때 또는 환경이 끝난 뒤 불러와진 몹은 바닐라의 소멸처럼 드롭 없이 사라집니다. 다만 이름표로 이름이 붙은 몹이나 아이템을 주운 몹처럼 원래 소멸하지 않는 몹은 남아서 정상 상태로 돌아갑니다. `targets`는 환경이 켜져 있는 동안 몹이 사냥할 엔티티 id 목록이며, `minecraft:player`도 넣을 수 있습니다. 예를 들어 `"targets": ["minecraft:player"]`를 쓴 늑대는 눈이 빨개지며 플레이어를 공격합니다. 자체 공격이 있는 걸어 다니는 몹(늑대, 거미, 좀비 등)만 이것을 따르며, 길들여진 몹은 따르지 않습니다. 환경이 꺼지면 몹은 사냥을 그만두고, 늑대는 진정됩니다. 화살, 화염구, 폭발의 피해는 그대로 유지되며, 플레이어는 결코 바뀌지 않습니다.

환경에는 `loot` 블록도 넣을 수 있으며, 환경이 켜져 있는 동안 전리품 테이블 하나를 다른 것으로 바꿉니다. 몹의 드롭, 낚시, 발전 과제 보상, 그리고 월드가 생성하는 상자와 상자 마인카트가 대상입니다. 상자는 처음 열 때 채워지므로, 그 순간 켜져 있는 환경이 안에 든 것을 정합니다. 테이블을 `minecraft:empty`에 연결하면 아무것도 떨어지지 않습니다. `trades` 블록은 [거래](04-crafting-loot-and-trade.md#거래)와 같은 형식으로 거래를 나열합니다. 이 블록이 직업을 언급한 주민은 환경이 켜져 있는 동안 자신의 거래 대신 그 거래를 자신의 레벨까지 제공하고, 환경이 꺼지면 자신의 거래를 되찾습니다. 각 주민은 둘 다 기억합니다. 이루어진 거래, 매진된 제안, 재입고는 환경이 돌아왔을 때 멈췄던 곳에서 이어지며, 재시작을 거쳐도 마찬가지입니다. 나열하는 직업마다 레벨 1 거래를 넣어야 하며, 그렇지 않으면 그 직업의 새 주민은 제공할 것이 없습니다. 떠돌이 상인은 바뀌지 않습니다. `biomes`와 겹침은 하늘과 같습니다.

환경은 `rules` 블록도 가질 수 있으며, 환경이 켜져 있는 동안 월드가 돌아가는 방식을 바꿉니다. `dayLength`는 [`time.dayLength`](#time-블록)처럼 하루를 늘리고, `weather`는 날씨를 `clear`, `rain`, `thunder` 중 하나로 고정하며, `weatherSpeed`는 차원의 날씨가 오가는 속도를 높이거나 낮춥니다(`0`이면 현재 날씨 그대로 둡니다). `thunderSpeed`는 뇌우 사이의 고요한 시간에만 같은 작용을 하므로, `2`는 뇌우를 약 두 배 자주 오게 하고 `0`은 아예 시작하지 못하게 합니다. 이미 진행 중인 뇌우는 끝까지 갑니다. 계절마다 고유한 천둥을 주려면 각 계절의 환경에 넣으세요. 차원 전체를 덮는 계절 환경은 그 계절에 이 값을 설정하지만, `biomes`로 제한된 환경은 이 값을 가질 수 없습니다. `weather.cycle`이 없으면 다른 차원이 공유하는 오버월드의 날씨를 빠르게 합니다. `difficulty`는 여기서 월드의 난이도를 `worldDifficulty`보다 먼저 대체하고, `localDifficulty`는 지역 난이도를 `0`에서 `6.75`까지 정해 몹이 방어구를 입고 스폰하거나 아이템을 주울 빈도를 결정합니다. `sleep`을 `false`로 두면 아무도 잘 수 없고 자고 있던 플레이어는 깨어납니다. `wakeAt`은 하룻밤의 수면이 끝나는 시각을 정하며, 바닐라의 건너뛰기처럼 시계는 오버월드에서만 움직입니다. `daylight`는 서버가 태양을 얼마나 밝게 여기는지를 `0`에서 `1`까지 조절합니다. `0`이면 서버는 낮을 밤으로 취급하므로, 언데드가 타지 않고, 몬스터가 지표에 스폰하며, 침대를 쓸 수 있고, 일광 센서는 밤의 출력으로 떨어집니다. 같은 `rules`에서 `sleep`을 `false`로 두면 침대는 계속 닫힌 상태로 남습니다. 플레이어가 보는 하늘은 바뀌지 않으며, 환경의 `sky` 키로 어둡게 할 수 있습니다. `sleep`, `localDifficulty`, `snow`는 `biomes`와 겹침을 하늘과 같게 따르고, 나머지 키는 차원 전체에 적용됩니다. 따라서 `biomes`가 있는 환경이 그런 키를 주면 로그에 기록되고 그 키는 무시됩니다. `precipitation`이 `false`인 차원에서 `weather`가 `rain`이나 `thunder`이면 이 역시 로그에 기록되고 무시됩니다. 환경을 끄면 모든 것이 한 번에 복원되며, 날씨는 몇 초에 걸쳐 되돌아옵니다.

`rules` 안에서 `snow`는 환경이 켜져 있는 동안 눈이 쌓이는 곳과 물이 어는 곳을 정합니다. `place`와 `freeze`는 각각 네 가지 값 중 하나를 가집니다. `default`는 차원의 `weather.snow` 또는 `weather.freeze`와 바닐라의 추운 바이옴 판정을 그대로 둡니다. `biome`은 추운 바이옴 판정은 유지하지만, 차원의 `weather` 블록에 있는 `false`는 무시합니다. `any`는 바이옴이 아무리 따뜻해도 모든 바이옴이 눈이나 얼음을 받게 하며, 그 `false`도 무시합니다. `never`는 이를 막습니다. `chill`은 높이가 바닐라처럼 온도를 낮춘 뒤, 모든 바이옴의 온도를 그만큼 더 낮추어 눈과 얼음에 적용합니다. 그래서 목록에 없는 모드 바이옴도 겨울에는 눈이 옵니다. 바닐라는 온도가 0.15 미만일 때 눈이 옵니다. 평원은 0.8, 숲은 0.7, 타이가는 0.25이므로, `chill`이 0.7이면 평원에 눈이 오고 0.5이면 그곳의 높은 지대에만 눈이 옵니다. 그러면 비 대신 눈송이가 내립니다. `chill`을 크게 주면 사막과 다른 건조한 바이옴에도 눈이 옵니다. 눈은 여전히 비가 올 때만 쌓이며, 물은 바닐라에서처럼 맑은 날씨에도 얼지만, 하늘이 트여 있어야 하고 블록 빛이 10 미만이어야 하며 눈이 얹힐 수 있는 땅이어야 한다는 조건은 그대로입니다. `whenDry`를 `true`로 두면 비가 없어도 각 플레이어 주변, 게임이 블록을 틱하는 구역에서 비가 쌓을 만한 속도로 눈이 쌓입니다. `melt: always`는 같은 구역의 각 기둥 맨 위에서 `meltBlocks`의 블록을 빛이나 바이옴과 관계없이 녹입니다. 눈 층은 한 번에 한 층씩 줄고, 얼음은 물이 되거나, 차원의 `waterVaporizes`가 `true`인 곳에서는 사라집니다. `minecraft:snow` 같은 목록의 다른 블록은 제거됩니다. `meltArea: loaded`이면 녹는 범위가 플레이어 주변 대신 차원의 불러와진 모든 청크로 확장되며, 플레이어가 근처에 있든 없든 적용됩니다. 불러와지지 않은 청크에 맞닿은 기둥은 절대 녹이지 않습니다. `meltChance`는 기둥이 녹는 속도입니다. `1`이면 비가 그 기둥에 한 층을 더하는 만큼 자주 녹고, `16`이면 그보다 열여섯 배 자주 녹습니다. 기본값은 그보다 열여섯 배 느립니다. `melt: always`일 때는 `whenDry`가 아무 일도 하지 않습니다. 아무것도 저장되지 않습니다. 환경이 꺼지면 녹는 작업은 그 자리에서 멈추며, 이미 녹거나 쌓인 것은 그대로 남습니다.

환경은 `skyEvents` 목록도 가질 수 있으며, 환경이 켜져 있는 동안 차원의 [하늘 이벤트](#하늘-이벤트)를 대체합니다. 빈 목록이면 하늘 이벤트를 끕니다.

환경에는 `raids` 블록도 넣을 수 있으며, 환경이 켜져 있는 동안 차원의 [습격](08-game-modes.md#습격)을 바꿉니다. `every`를 쓰면 각 플레이어는 환경이 켜진 곳에서 보낸 틱 수를 셉니다. 그 수가 `every`에 이르면 `start`에 적은 습격 중 하나가 그 플레이어에게서 시작됩니다. 마치 그 습격의 `omen`을 지닌 것처럼, 플레이어가 있는 마을에서, 또는 습격에 `anywhere`가 있으면 플레이어 주위에서 시작됩니다. 습격이 거기서 시작될 수 없으면 수는 가득 찬 채로 남고 시계는 매초 다시 시도합니다. 습격이 시작될 때마다 `reach` 안에 있는 모든 플레이어의 수가 0으로 돌아가므로, `every`는 습격과 습격 사이의 최단 시간입니다. `waves`와 `points`는 환경 아래에서 시작되는 모든 습격의 웨이브 수와 점수에 곱해지며, `omen`으로 시작된 습격과 `/rdplserver raid`로 시작된 습격도 포함합니다. 둘 다 반올림되며 습격에는 언제나 웨이브가 하나 이상 있습니다. 습격 자체 목록의 끝을 넘으면 마지막 웨이브가 다시 옵니다. 습격은 환경이 꺼져도 시작할 때의 웨이브 수와 점수를 유지하며, 이는 습격과 함께 저장됩니다. `biomes`가 있으면 시계는 플레이어가 선 곳에서, 웨이브 수와 점수는 습격의 중심에서 판단합니다. 여러 환경이 겹치는 곳에서는 마지막에 켠 환경이 결정합니다. `every`를 주는 환경이 없는 곳에서는 수가 멈추며, 플레이어와 함께 차원마다 하나씩 저장됩니다.

| 키                                                     | 필수                 | 값                                            | 기본값                                      | 설명                                                                                                                                                                                                                                                                                                                                                         |
| ------------------------------------------------------ | -------------------- | --------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `environments.<name>`                                  | 아니요               | 객체                                          | 없음                                        | 환경 하나. 이름은 한 단어이며 `default`만 아니면 됩니다                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.biomes`                           | 아니요               | 생물 군계 이름의 목록                         | 모든 생물 군계                              | `minecraft:desert` 같은 생물 군계 이름, 또는 `#SNOWY` 같은 Forge 생물 군계 유형을 가리키는 `#TYPE`. 그러면 환경은 이 생물 군계 안에서만 적용됩니다                                                                                                                                                                                                           |
| `environments.<name>.layered`                          | 아니요               | true 또는 false                               | `false`                                     | `true`: 켜진 환경이 쓰이고 있는 계절이나 다른 차원 전체 환경의 자리를 차지하지 않고 그 위에 겹쳐집니다. 생략한 키는 `sky`나 `ambience`, `growth`나 `spawning`의 키이든, `mobs`, `loot`, `trades`, `raids` 블록 전체이든 아래 환경의 값을 유지합니다. 차원 전체 또는 자신의 `biomes`를 덮습니다. 이런 환경의 `rules`는 `biomes`가 있는 환경의 규칙을 따릅니다 |
| `environments.<name>.fade`                             | 아니요               | 틱 정수, 0~1200                               | `0`                                         | 환경이 켜질 때 하늘이 나타나고 꺼질 때 사라지는 데 걸리는 틱(겹친 환경이나 생물 군계 환경은 플레이어가 그 시작이나 끝을 볼 때 서서히 바뀝니다). 안개 농도와 색, 태양 색이 서서히 바뀌고, 하늘의 다른 키는 모두 한꺼번에 바뀝니다. `0`은 모두 한꺼번에 바꿉니다                                                                                               |
| `environments.<name>.sky`                              | 아니요               | 객체                                          | 없음                                        | [`sky` 블록](#sky-블록)의 키. 단, 월드를 불러올 때 한 번만 정해지는 `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime`, `ambientLight`는 빼고요                                                                                                      |
| `environments.<name>.ambience`                         | 아니요               | 객체                                          | 없음                                        | [`ambience` 블록](#ambience-블록)의 키                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | 아니요               | 객체 목록                                     | 없음                                        | 차원 자체의 창보다 앞에 추가되는 [시간 창](#time-블록)입니다. 여기에는 다른 `time` 키를 줄 수 없습니다                                                                                                                                                                                                                                                       |
| `environments.<name>.spawning`                         | 아니요               | 객체                                          | 없음                                        | [스폰](09-control-2.md#스폰)의 비율 키와 상한 키, 그리고 `weights`와 `minDistance`                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning.weights`                 | 아니요               | 엔티티 ID에서 배수로 가는 객체                | 없음                                        | 그 몹이 들어 있는 모든 스폰 목록에서 가중치를 조정합니다. `0`이면 자연적으로 스폰되지 않습니다                                                                                                                                                                                                                                                               |
| `environments.<name>.spawning.minDistance`             | 아니요               | 숫자, 0에서 128                               | 바닐라의 24                                 | 월드가 스폰하는 몹이 플레이어에게 나타날 수 있는 가장 가까운 거리(블록)                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth`                           | 아니요               | 객체                                          | 없음                                        | `crops`, `saplings`, `mushrooms`, `grass`, `animals`, `breeding`의 속도                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.crops`                     | 아니요               | 숫자, 0~100                                   | `1`                                         | 작물 성장 속도. `0`이면 멈춥니다                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.saplings`                  | 아니요               | 숫자, 0~100                                   | `1`                                         | 묘목 성장 속도. `0`이면 멈춥니다                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.mushrooms`                 | 아니요               | 숫자, 0에서 100                               | `1`                                         | 작은 버섯이 퍼지는 속도. `0`이면 멈춥니다                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.grass`                     | 아니요               | 숫자, 0에서 100                               | `1`                                         | 풀 블록이 흙으로 퍼지는 속도. `0`이면 멈춥니다. 어둠 속의 풀도 여전히 흙으로 바뀝니다. 키 큰 풀은 자체 성장이 없고 뼛가루로만 퍼지므로 `grass`가 함께 다룹니다                                                                                                                                                                                               |
| `environments.<name>.growth.animals`                   | 아니요               | 숫자, 0~100                                   | `1`                                         | 새끼 동물이 자라는 속도. `0`이면 계속 새끼로 남습니다                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.breeding`                  | 아니요               | 숫자, 0~100                                   | `1`                                         | 번식 뒤 대기 시간이 줄어드는 속도. `0`이면 번식이 멈춥니다                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.byBlock`                   | 아니요               | 블록 ID 또는 `#이름`에서 수로 가는 객체       | 없음                                        | 작물 또는 묘목 블록 하나, 또는 그룹의 속도로, `crops`나 `saplings` 대신 쓰입니다. 블록 ID가 `#이름`보다 우선하고, `#이름` 둘이 맞으면 먼저 적은 쪽이 이깁니다. `#이름`은 광물 사전 이름입니다                                                                                                                                                                |
| `environments.<name>.growth.tooltip`                   | 아니요               | `"off"`, `"here"`, `"year"`                   | `"off"`                                     | 씨앗, 묘목, 작물 아이템에 속도를 보여 줍니다. `here`는 들고 있는 사람이 서 있는 환경, `year`는 계절마다 한 줄을 더합니다                                                                                                                                                                                                                                     |
| `environments.<name>.growth.waiver`                    | 아니요               | 객체                                          | 없음                                        | 목록에 있는 블록이 위에 있는 동안 식물의 성장 속도를 대신합니다                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.blocks`             | `waiver`가 있으면 예 | 블록 ID 또는 `#이름`의 목록                   | 없음                                        | 대상이 되는 블록                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.within`             | 아니요               | 1부터 64까지의 정수                           | `8`                                         | 식물 위로 몇 칸까지 찾는지                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.scale`              | 아니요               | 0부터 100까지의 수                            | `1`                                         | 예외가 적용되는 동안 대신 쓰는 속도                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.kinds`              | 아니요               | `crops`, `saplings`의 목록                    | 둘 다                                       | 예외가 다루는 종류                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.clear`              | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`는 식물과 목록의 블록 사이에 완전히 불투명한 블록이 없어야 합니다. `false`는 사이에 무엇이 있든 그 블록을 셉니다                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak`                     | 아니요               | 객체                                          | 없음                                        | 웅크리면 주변 식물이 자랍니다. 아래의 모든 키는 선택 사항입니다                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.chance`              | 아니요               | 0보다 크고 1 이하인 수                        | `0.25`                                      | 웅크릴 때마다 식물 하나가 자랄 확률                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.radius`              | 아니요               | 1부터 16까지의 정수                           | `3`                                         | 플레이어 좌우 각각의 칸 수                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.height`              | 아니요               | 0부터 2까지의 정수                            | `1`                                         | 플레이어 발 위아래의 칸 수                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | 아니요               | 블록 ID 또는 `#이름`의 목록                   | 작물과 묘목                                 | 자라는 식물 (`#이름`은 광물 사전 이름입니다)                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.except`              | 아니요               | 블록 ID 또는 `#이름`의 목록                   | 없음                                        | 절대 자라지 않는 블록                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.mode`                | 아니요               | `"bonemeal"`, `"tick"`, `"auto"`              | `"bonemeal"`                                | 뼛가루 성장, 무작위 틱, 또는 뼛가루가 통하는 곳은 뼛가루, 그 밖은 무작위 틱                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.ticks`               | 아니요               | 1부터 16까지의 정수                           | `1`                                         | `tick`과 `auto` 모드에서 식물 하나에 주는 무작위 틱                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.hunger`              | 아니요               | 0부터 20까지의 수                             | `0`                                         | 무언가 자라게 한 웅크리기 한 번당 드는 음식 포인트. 그보다 낮으면 웅크리기는 무시됩니다                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.cooldown`            | 아니요               | 4부터 600까지의 정수                          | `10`                                        | 셈에 드는 두 웅크리기 사이의 틱 수                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.most`                | 아니요               | 1부터 256까지의 정수                          | `64`                                        | 웅크리기 한 번에 자라는 최대 식물 수                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.particles`           | 아니요               | `true` 또는 `false`                           | `true`                                      | `true`이면 자란 식물 위에 뼛가루 반짝임이 보입니다. `false`이면 반짝임이 없습니다                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.sound`               | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`: 자란 식물에서 나는 풀 소리 (1.12.2에는 뼛가루 소리가 없습니다). `false`: 소리가 없습니다                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.gameModes`           | 아니요               | `survival`, `creative`, `adventure`의 목록    | 셋 모두                                     | 웅크리기가 셈에 드는 게임 모드                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.items`               | 아니요               | 아이템 ID 또는 `#이름`의 목록                 | 없음                                        | 양손 중 하나에 아이템이 들려 있을 때만 웅크리기가 셈에 듭니다 (`#이름`은 광물 사전 이름입니다)                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.equipment`           | 아니요               | 슬롯에서 아이템 ID 또는 `#이름`으로 가는 객체 | 없음                                        | 나열된 모든 슬롯(`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`)에 맞는 아이템이 있어야 합니다                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.enchantment`         | 아니요               | 마법 부여 ID                                  | 없음                                        | 맞는 아이템마다 그 마법 부여가 있어야 합니다                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.damage`              | 아니요               | 0부터 64까지의 정수                           | `0`                                         | 자란 식물마다 맞는 아이템 각각에서 깎이는 내구도                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.grass`               | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 보조 손에 잔디 블록이 있을 때 범위 안의 흙이 잔디가 됩니다. `false`이면 그렇지 않습니다                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.toggle`              | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 플레이어가 `/rdplserver sneak`로 자신의 효과를 끄고 켤 수 있습니다. `false`이면 끄고 켤 수 없습니다                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water`                     | 아니요               | 객체                                          | 없음                                        | 작물과 묘목이 가까이에 목록의 유체를 필요로 하게 합니다. 없으면 아무것도 바뀌지 않습니다                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.within`              | 아니요               | 1부터 16까지의 정수                           | `4`                                         | 유체를 옆으로 몇 칸까지 찾는지                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.fluids`              | 아니요               | 유체 ID의 목록                                | `["minecraft:water"]`                       | Forge 유체 이름으로 세는 유체이며, 흐르는 유체는 수원으로 칩니다. 쓸 수 있는 유체가 없으면 물로 돌아갑니다                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.kinds`               | 아니요               | `crops`, `saplings`의 목록                    | 둘 다                                       | 물이 필요한 종류                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.blocks`              | 아니요               | 블록 ID 또는 `#이름`의 목록                   | 작물, 줄기, 묘목                            | 적으면 이 블록들만 물이 필요하며, 보통의 작물, 줄기, 묘목 대신입니다                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.except`              | 아니요               | 블록 ID 또는 `#이름`의 목록                   | 없음                                        | 물이 필요 없는 블록                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | 아니요               | 0부터 1까지의 수                              | `0`                                         | 물이 없는 동안 속도에 곱하는 값. `0`이면 성장을 멈춥니다                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.flowing`             | 아니요               | `true` 또는 `false`                           | `true`                                      | `true`: 그 유체의 흐르는 블록도 함께 셉니다. `false`: 수원 블록만 셉니다                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.height`              | 아니요               | 0부터 4까지의 정수                            | `1`                                         | 식물 위와 아래로 몇 층을 찾는지                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.shape`               | 아니요               | `"box"`, `"diamond"`                          | `"box"`                                     | `box`는 식물 주변의 정사각형, `diamond`는 마름모 모양으로 찾습니다                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.farmland`            | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`: 식물 아래의 젖은 농지를 물로 칩니다. 물이 `fluids` 목록의 유체에 있을 때만. `false`: 젖은 농지는 세지 않습니다                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.rain`                | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 식물에 내리는 비를 물로 칩니다. `false`이면 비는 물로 치지 않습니다                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.bonemeal`            | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 물이 없는 덮인 식물에 뼛가루 쓰기를 거부하며, 뼛가루는 줄지 않습니다. `false`이면 뼛가루를 평소대로 씁니다                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.waiver`              | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 환경의 `waiver`가 적용되는 식물은 물이 필요 없습니다. `false`이면 물이 필요한 상태가 그대로 남습니다                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.breaks`              | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`: 물이 없는 덮인 식물이 다음 성장 시도 때 떨어져 나가고 전리품을 떨어뜨립니다. `false`: 물이 없는 덮인 식물은 그대로 둡니다                                                                                                                                                                                                                            |
| `environments.<name>.mobs`                             | 아니요               | 객체 또는 객체 목록                           | 없음                                        | 환경이 켜져 있는 동안 몹을 바꿉니다                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.entities`                    | 아니요               | 엔티티 ID 또는 종류 목록                      | `["#monster"]`                              | `minecraft:zombie` 같은 ID, 또는 `#monster`, `#creature`, `#ambient`, `#water_creature`, `#skeleton`                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.except`                      | 아니요               | 엔티티 id 또는 종류 목록                      | 없음                                        | `entities`가 포함하더라도 이 블록이 바꾸지 않는 몹                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.fireImmune`                  | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 환경이 켜져 있는 동안 몹이 불에 붙지 않습니다                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.health`                      | 아니요               | 0보다 큰 숫자                                 | `1`                                         | 최대 체력에 곱합니다                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.damage`                      | 아니요               | 0 이상의 숫자                                 | `1`                                         | 근접 공격 피해에 곱합니다                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.speed`                       | 아니요               | 0 이상의 숫자                                 | `1`                                         | 걷는 속도에 곱합니다. `0`이면 몹이 제자리에 묶입니다                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.equipment`                   | 아니요               | 슬롯에서 아이템으로 가는 객체                 | 없음                                        | 슬롯은 `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`이며, 비어 있는 슬롯만 채워집니다                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.equipment.<slot>.item`       | 예                   | 아이템 ID                                     | 없음                                        | 주어지는 아이템                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | 아니요               | 숫자, 0~1                                     | `0.085`                                     | 몹이 죽을 때 아이템을 떨어뜨릴 확률                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effects`                     | 아니요               | 객체 목록                                     | 없음                                        | 환경이 켜져 있는 동안 몹이 지니는 포션 효과                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.effects[].potion`            | 예                   | 포션 id                                       | 없음                                        | 효과 종류이며, 예를 들어 `minecraft:resistance`입니다                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.effects[].amplifier`         | 아니요               | 0~255 사이의 정수                             | `0`                                         | 효과 레벨에서 1을 뺀 값                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool`                  | 아니요               | 객체                                          | 없음                                        | 환경이 처음 닿을 때 한 번, 각 몹에게 `effects`에서 무작위로 고른 효과를 최대 하나 줍니다. `effects`처럼 환경이 이어지는 동안 유지되며, 이미 그 물약이 있는 몹은 자기 것을 유지합니다                                                                                                                                                                         |
| `environments.<name>.mobs.effectPool.chance`           | 아니요               | 숫자 0~1                                      | `1`                                         | 몹이 모음에서 효과를 받을 확률. `0.45`이면 몹의 55퍼센트는 아무것도 받지 않습니다                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.effects`          | 예                   | 객체 목록                                     | 없음                                        | 모음. 각 항목은 `potion`(필수), `amplifier`(0~255, 기본값 `0`), `weight`(1 이상의 정수, 기본값 `1`)를 받으며, 가중치에 비례해 하나가 선택됩니다                                                                                                                                                                                                              |
| `environments.<name>.mobs.vanish`                      | 아니요               | `true` 또는 `false`                           | `false`                                     | `true`이면 환경이 끝날 때 몹이 사라집니다. 원래 소멸하지 않는 몹은 예외입니다                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.targets`                     | 아니요               | 엔티티 id 목록                                | 없음                                        | 환경이 켜져 있는 동안 몹이 사냥할 대상입니다. 몹 또는 `minecraft:player`를 넣습니다                                                                                                                                                                                                                                                                          |
| `environments.<name>.loot`                             | 아니요               | 테이블 ID 쌍의 객체                           | 없음                                        | 환경이 켜져 있는 동안 지정한 각 테이블을 주어진 테이블로 바꿉니다                                                                                                                                                                                                                                                                                            |
| `environments.<name>.trades`                           | 아니요               | 거래 목록                                     | 없음                                        | 항목은 [거래](04-crafting-loot-and-trade.md#거래)와 같습니다. 목록에 있는 직업의 주민은 자신의 레벨까지 이 거래만 제공합니다                                                                                                                                                                                                                                 |
| `environments.<name>.trades[].profession`              | 예                   | 직업 ID                                       | 없음                                        | `career`, `level`, `buy`, `buySecondary`, `sell`, `maxUses`는 [거래](04-crafting-loot-and-trade.md#거래)와 같습니다                                                                                                                                                                                                                                          |
| `environments.<name>.rules`                            | 아니요               | 객체                                          | 없음                                        | 환경이 켜져 있는 동안 월드의 동작을 바꿉니다                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.dayLength`                  | 아니요               | 0보다 큰 정수                                 | 차원의 값                                   | 하루의 길이. 차원 전체에만 적용                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.weather`                    | 아니요               | `clear`, `rain`, `thunder`                    | 없음                                        | 날씨를 고정합니다. 차원 전체에만 적용                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.weatherSpeed`               | 아니요               | 숫자, 0~100                                   | `1`                                         | 날씨가 바뀌는 속도. 차원 전체에만 적용                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.thunderSpeed`               | 아니요               | 0~100 사이의 숫자                             | `1`                                         | 뇌우 사이의 고요한 시간이 얼마나 빨리 끝나는지 정합니다. `0`이면 뇌우가 아예 시작되지 않습니다. 차원 전체에만 적용되며, `biomes`가 없는 계절 환경에서는 계절마다 적용됩니다                                                                                                                                                                                  |
| `environments.<name>.rules.difficulty`                 | 아니요               | `peaceful`…`hard`                             | 없음                                        | 난이도. 차원 전체에만 적용                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.localDifficulty`            | 아니요               | 숫자, 0~6.75                                  | 바닐라 값                                   | 지역 난이도                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.sleep`                      | 아니요               | 불리언                                        | `true`                                      | `true`이면 잘 수 있습니다. `false`이면 아무도 잘 수 없습니다                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.wakeAt`                     | 아니요               | 정수, 0~23999                                 | `0`                                         | 수면이 끝나는 시각. 차원 전체에만 적용                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.gameRules`                  | 아니요               | 게임 규칙 이름과 값의 객체                    | 없음                                        | 환경이 켜져 있는 동안의 게임 규칙입니다. 차원 전체에만 적용되며, 운영자가 저장한 `/gamerule` 변경이 우선합니다                                                                                                                                                                                                                                               |
| `environments.<name>.rules.daylight`                   | 아니요               | 0~1 사이의 숫자                               | `1`                                         | 서버가 판단하는 태양 밝기를 조절합니다. `0`이면 몹, 침대, 센서에게 낮이 밤으로 취급됩니다. 차원 전체에만 적용됩니다                                                                                                                                                                                                                                          |
| `environments.<name>.rules.rain`                       | 아니요               | `default`, `never`, `always`                  | `default`                                   | 환경이 켜져 있는 동안 비가 내리는 곳. `biomes`를 따름. `never`이면 이곳에는 비가 내리지 않음. `always`이면 세계에 비가 올 때 어떤 생물 군계든 이곳에도 비가 내리며 눈으로 바뀌지 않음. 날씨 자체는 바뀌지 않음                                                                                                                                               |
| `environments.<name>.rules.snow`                       | 아니요               | 객체                                          | 없음                                        | 환경이 켜져 있는 동안의 눈과 얼음. `biomes`를 따름                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.place`                 | 아니요               | `default`, `biome`, `any`, `never`            | `default`                                   | 눈이 쌓이는 곳. 차원의 설정대로, 추운 바이옴 판정만으로, 모든 바이옴에, 또는 어디에도 쌓이지 않음                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.freeze`                | 아니요               | `default`, `biome`, `any`, `never`            | `default`                                   | 물이 어는 곳에도 같은 방식                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.whenDry`               | 아니요               | 참 또는 거짓                                  | `false`                                     | `true`이면 비가 없어도 플레이어 주변에 눈이 쌓임. `false`이면 눈은 비가 올 때만 쌓임                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.snow.melt`                  | 아니요               | `never`, `always`, `warm`                     | `never`                                     | `always`는 플레이어 주변의 `meltBlocks`를 빛이나 바이옴과 관계없이 녹임. `warm`은 높이와 `chill`을 반영한 온도가 0.15 이상인 곳에서만 녹이므로 높은 봉우리의 눈은 남음                                                                                                                                                                                       |
| `environments.<name>.rules.snow.meltChance`            | 아니요               | 0보다 크고 16 이하인 숫자                     | `0.0625`                                    | 기둥이 녹는 속도입니다. `1`은 비가 눈을 쌓는 속도와 같습니다                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.meltArea`              | 아니요               | `players`, `loaded`                           | `players`                                   | `players`이면 플레이어 주변에서 녹고, `loaded`이면 로드된 모든 청크에서 녹습니다                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.chill`                 | 아니요               | 0~2.5 사이의 숫자                             | `0`                                         | 눈과 얼음을 위해 모든 생물 군계의 온도를 낮춥니다. 높이는 바닐라와 같은 방식으로 계산합니다                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.meltBlocks`            | 아니요               | 블록 ID 목록                                  | `["minecraft:snow_layer", "minecraft:ice"]` | 녹는 것: 눈 층은 한 층씩 줄고, 얼음은 물이 됨(`waterVaporizes`가 있으면 사라짐), 그 밖의 블록은 제거됨                                                                                                                                                                                                                                                       |
| `environments.<name>.raids`                            | 아니요               | 객체                                          | 없음                                        | 습격을 바꿉니다: `every`, `start`, `waves`, `points`                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.raids.every`                      | 아니요               | 0보다 큰 정수                                 | 없음                                        | 습격이 시작되기까지 플레이어가 여기서 보내는 틱 수. `start`가 필요합니다                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.start`                      | `every`와 함께       | 습격 id 또는 그 목록                          | 없음                                        | 시계가 시작하는 습격, 또는 시계가 무작위로 고르는 습격 목록                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.waves`                      | 아니요               | 0보다 큰 숫자, 최대 100                       | `1`                                         | 습격이 보내는 웨이브 수에 곱합니다                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids.points`                     | 아니요               | 숫자, 0~100                                   | `1`                                         | 이긴 습격이 주는 점수에 곱합니다                                                                                                                                                                                                                                                                                                                             |

환경 안의 다른 키나 위에 적은 `sky` 키는 로그에 오류를 남기고 무시됩니다. 팩이 더 이상 정의하지 않는 환경으로 저장된 월드는 차원 고유의 모습으로 돌아갑니다.

### 계절

*차원*

계절은 환경의 하나이며, `seasons`는 차원의 환경을 1년 주기로 켜고 끕니다.

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

생물 군계는 `tracks`로 자체 주기를 따를 수 있고, `exclude`는 일부 생물 군계에서 계절을 제외합니다:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`order`의 각 항목은 환경 이름 하나이거나 함께 전환할 이름 목록입니다. 항목은 차례로 각각 `days`일씩 이어지고, 한 바퀴를 돌면 처음부터 다시 시작합니다. 목록에는 차원 전체에 적용되는 환경을 하나만 넣을 수 있고, 나머지는 위의 `autumnlocal`처럼 `biomes`가 필요합니다. `environments` 블록은 같은 차원 파일에 있어야 합니다.

`start`는 주기를 앞으로 옮기는 일수(정수)이며 기본값은 `0`입니다. `"start": 2`이고 `"days": 2`이면 월드의 0일차는 이미 `order`의 두 번째 항목에 놓이며, 연간 진행도 함께 옮겨집니다. 음수이면 뒤로 옮겨집니다.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock`은 계절이 어떤 것을 기준으로 날을 셀지 정합니다. 기본값인 `worldTime`은 오버월드의 시계이므로, 시간을 움직이는 명령어나 침대는 계절도 움직입니다. `totalTime`은 월드가 흐른 틱 수를 세며, `/time set`이나 수면으로는 바뀌지 않습니다. `ownDay`는 RDPL이 차원마다 월드와 함께 저장하는 자체 날짜 카운터로 날을 셉니다. 오버월드의 하루가 넘어갈 때마다 하나씩 올라가며, `/time set`이나 `/time add`로 여러 날을 건너뛰어도 올라가지 않습니다. 반면 잠을 자고 넘긴 밤은 하루로 칩니다. 카운터가 아직 없는 월드는 현재 날부터 세기 시작합니다.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

하루는 오버월드 시계의 24000틱이며, 카드 트리거 `day`가 세는 날과 같습니다. 계절이 어느 차원에 있든 마찬가지입니다. 0일째에 첫 계절이 시작됩니다. 서버는 차원이 불러와져 있는지와 상관없이 1초에 한 번 확인합니다. 계절이 바뀌면 지난 계절의 환경을 끄고 다음 계절의 환경을 켜며, 로그에 `Dimension X enters the season 'name' on day N`을 남깁니다. 이름은 항목의 첫 번째 이름입니다. `order`에 적힌 이름만 건드립니다.

기본 시계에서는 시간을 움직이는 명령어나 침대가 계절도 움직이며, 월드는 그날이 속한 계절로 불러와집니다. `ownDay`에서는 계절이 저장된 카운터가 가리키는 곳에 있으며, 월드는 그 계절로 불러와집니다. 손으로 전환한 환경은 다음 계절이 바뀔 때까지 유지됩니다. 생물 군계 환경은 계절이 아니라 차원 자체의 설정 위에 겹쳐지므로, 유지하려는 색조가 있다면 그 환경에서 다시 적어야 합니다. `rules.weatherSpeed`는 오버월드나 `weather.cycle`이 있는 차원에서만 작동합니다.

| 키                        | 필수             | 값                                    | 기본값         | 설명                                                                                                                         |
| ------------------------- | ---------------- | ------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `seasons`                 | 아니요           | 객체                                  | 없음           | 차원의 환경을 1년 주기로 켜고 끕니다                                                                                         |
| `seasons.days`            | `seasons`와 함께 | 0보다 큰 정수                         | 없음           | 각 계절이 이어지는 일수                                                                                                      |
| `seasons.start`           | 아니요           | 정수                                  | 0              | 주기를 앞으로 옮기는 일수입니다. 음수이면 뒤로 옮깁니다                                                                      |
| `seasons.clock`           | 아니요           | `worldTime`, `totalTime`, `ownDay`    | `worldTime`    | 계절이 날을 세는 기준입니다. 오버월드의 시간, 월드가 흐른 틱 수, 또는 자체 저장 날짜 카운터 중 하나입니다                    |
| `seasons.order`           | `seasons`와 함께 | 환경 이름 또는 이름 목록의 배열       | 없음           | 계절의 순서. 목록 항목은 그 환경들을 함께 전환합니다                                                                         |
| `seasons.tracks`          | 아니요           | 객체 목록                             | 없음           | 자체 주기를 가진 생물 군계이며, `order` 대신 씁니다                                                                          |
| `seasons.tracks[].biomes` | 트랙이 있을 때   | 생물 군계 이름 목록                   | 없음           | `minecraft:desert` 같은 생물 군계 이름, 또는 Forge 생물 군계 타입인 `#TYPE`입니다. 트랙은 여기 적힌 생물 군계에만 적용됩니다 |
| `seasons.tracks[].days`   | 아니요           | 0보다 큰 정수                         | `seasons.days` | 트랙의 각 계절이 지속되는 일수                                                                                               |
| `seasons.tracks[].order`  | 트랙이 있을 때   | 환경 이름 목록, 또는 이름 목록의 목록 | 없음           | 트랙의 계절이 차례로 돌아가는 순서입니다. 각 이름은 `biomes`가 없고, 다른 `order`나 트랙에서 쓰지 않는 환경이어야 합니다     |
| `seasons.exclude`         | 아니요           | 생물 군계 이름 목록                   | 없음           | 계절이 성장 속도와 풀, 나뭇잎, 자작나무 색조를 바꾸지 않는 생물 군계입니다                                                   |
| `seasons.excludeRules`    | 아니요           | 불리언                                | `false`        | `true`이면 계절의 `rules`, `spawning`, `raids`도 제외된 생물 군계에서 빠집니다. `false`이면 적용됩니다                       |

트랙은 이름을 적은 생물 군계에 기본 `order` 대신 자체 주기를 줍니다. 트랙의 항목들이 차례로 돌아가며 각각 트랙의 `days`만큼 지속되고, 기본 주기가 어떻든 상관없습니다. 트랙 환경은 트랙의 생물 군계에만 적용됩니다. 트랙 환경의 이름은 같은 차원 파일에 있으면서 자체 `biomes`가 없는 환경이어야 하며, 기본 `order`나 다른 트랙에 있는 이름은 쓸 수 없습니다. 트랙 환경은 자체 설정이 없는 부분에서만 차원의 다른 환경 블록을 그대로 둡니다. 즉 트랙 생물 군계에서는 계절의 `growth`, `rules`, `sky` 등을 통째로 대체하므로, `rules`가 없는 트랙 환경은 그곳에 계절에 따른 눈을 내리지 않으며, `growth`가 있는 트랙 환경은 위의 `byBlock`처럼 나열한 식물로만 작물을 제한합니다. 같은 생물 군계를 두 환경이 덮으면 나중에 켜진 환경이 이기며, 하늘과 같은 방식입니다. 트랙은 `order`와 같은 시계를 따릅니다. 계절 시계, 센서, `year` 툴팁, `season` 카드 설정은 `order`만 읽습니다.

`exclude`는 `biomes`와 같이 이름이나 `#TYPE`으로 생물 군계를 적으며, 그곳에서는 계절 환경이 식물 성장과 풀, 나뭇잎, 자작나무 색조에 적용되지 않습니다. 계절에 따른 성장 속도는 계절 자체의 것이든, 트랙의 것이든, 생물 군계 환경의 것이든 없고, 생물 군계의 기본 색만 남습니다. 차원 자체의 색조와 손으로 전환한 환경은 그대로 적용되며, 하늘은 전과 같이 계절을 따릅니다. 계절의 `rules`, `spawning`, `raids` 블록도 여전히 적용되며, `excludeRules`가 `true`이면 제외된 생물 군계는 이들도 계절에서 받지 않습니다. 같은 생물 군계를 이름으로 적은 트랙보다 `exclude`가 우선합니다.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### 계절 시계

*아이템*

`seasonClock`이 있는 아이템은 계절 시계가 됩니다. 모델은 두 가지 조건자로 계절을 읽고, 우클릭하면 들고 있는 사람에게 현재 계절과 그 계절의 며칠째인지 알려 줍니다.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

그리고 이 아이템의 모델 `assets/mypack/models/item/season_clock.json`은 네 계절마다 프레임 하나씩 둡니다.

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| 키                      | 필수   | 값               | 기본값                | 설명                                                                                                             |
| ----------------------- | ------ | ---------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | 아니요 | `true` 또는 객체 | 없음                  | 아이템을 계절 시계로 만듭니다. `true`는 들고 있는 사람이 있는 차원을 읽습니다                                    |
| `seasonClock.dimension` | 아니요 | 차원 등록 이름   | 들고 있는 사람의 차원 | 어느 차원의 계절을 보여 줄지 정합니다                                                                            |
| `seasonClock.message`   | 아니요 | 불리언           | `true`                | `true`이면 우클릭하면 들고 있는 사람에게 계절과 그 계절의 며칠째인지 알려 줍니다. `false`이면 알려 주지 않습니다 |

| 조건자        | 값                 | 설명                                                                                                                               |
| ------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | 0에서 1까지의 소수 | 한 해가 얼마나 지났는지입니다. 계절 번호에 그 계절에서 지난 날수의 비율을 더하고 계절 수로 나눈 값입니다. 계절이 없는 차원에서는 0 |
| `rdpl:season` | 0 이상의 정수      | 계절 번호이며, `order`의 첫 항목이 0입니다. 비율 대신 계절별로 프레임을 고를 수 있습니다. 계절이 없는 차원에서는 0                 |

재정의는 조건자가 그 값에 이르면 적용되고, 적용되는 것 중 마지막이 쓰입니다. 그래서 위치 탐지 나침반이 `angle`로 하듯이 낮은 값부터 높은 값 순으로 적습니다. 계절이 없는 차원에서는 메시지가 그렇게 알려 줍니다.

### 계절 감지기

*블록*

유형이 `seasonSensor`인 블록은 차원의 계절에 따라 레드스톤 신호를 내보내고, 비교기도 같은 수를 읽습니다. 100틱마다 시계를 확인합니다.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

겨울에는 15, 다른 모든 계절에는 0을 내는 센서입니다. 팩이 네 계절을 위해 만들 수 있는 네 가지 중 하나입니다:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

그리고 이 블록의 블록 상태 `assets/mypack/blockstates/season_sensor.json`에는 0부터 15까지 세기마다 항목 하나씩 적습니다.

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| 키                       | 필수         | 값                                   | 기본값             | 설명                                                                                                                                                      |
| ------------------------ | ------------ | ------------------------------------ | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | 이 유형일 때 | 객체                                 | 없음               | 계절에 따라 레드스톤 신호를 내는 블록                                                                                                                     |
| `seasonSensor.dimension` | 아니요       | 차원 등록 이름                       | 블록 자신의 차원   | 어느 차원의 계절을 읽을지 정합니다                                                                                                                        |
| `seasonSensor.output`    | 아니요       | 계절 이름에서 세기(1~15)로 가는 객체 | 계절에 고르게 나눔 | 계절별 세기입니다. 빠진 계절은 `others`를 받고, `others`가 없으면 `(번호 + 1) * 15 / 계절 수`를 내림한 값을 받습니다. 계절이 넷이면 3, 7, 11, 15가 됩니다 |
| `seasonSensor.others`    | 아니요       | 0~15 사이의 숫자                     | 계절에 고르게 나눔 | `output`에서 빠진 모든 계절의 세기입니다. `0`이면 나열한 계절에서만 켜지는 센서가 됩니다                                                                  |

세기는 블록 상태 `power`이므로 블록 상태에는 16개 값마다 변형이 필요합니다. 변형 이름은 정확히 `power=0`부터 `power=15`까지이며, 블록에 다른 속성이 없으므로 `blocks=`나 `variant=` 부분은 없습니다. 계절이 없는 차원은 0으로 둡니다. `output`의 계절은 `order` 항목의 첫 번째 환경 이름으로 지정합니다.

## Galacticraft 천체

*월드*

`<namespace>/celestial/*.json` 및 `<namespace>/dimensions/*.json`의 `galacticraft` 블록

Galacticraft가 설치되어 있으면 팩이 자체 항성계, 행성, 위성, 소행성대, 우주 정거장을 Galacticraft 성도에 올릴 수 있고, 팩 차원을 로켓이 날아가는 장소로 만들 수 있습니다. Galacticraft가 없으면 이 모두 건너뜁니다. `celestial/` 파일은 무시되고 `galacticraft` 블록이 있는 차원은 등록되지 않으며, 로그에 그렇게 기록됩니다.

성도에 표시되는 천체의 이름은 팩의 언어 파일에서 Galacticraft가 쓰는 키로 가져옵니다. `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>`이며, 정거장은 `satellite.<name>`입니다. 하위 항성계는 `planet.<name>`을 쓰고, 소행성대는 항성 주위에서는 `planet.<name>`, 행성, 하위 항성계, 위성 주위에서는 `moon.<name>`을 씁니다. 은하는 `galaxy.<name>`을 쓰며, 은하 목록과 그 항성계들 위에 표시됩니다.

### 항성계와 맵 전용 천체

*Galacticraft 천체*

`<namespace>/celestial/*.json`

여기의 파일은 항성계, 하위 항성계, 또는 착륙할 곳이 없이 성도에만 놓이는 행성이나 위성입니다.

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| 키            | 필수        | 값                                      | 기본값        | 설명                                                                                                                                           |
| ------------- | ----------- | --------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | 예          | `system`, `planet`, `subsystem`, `moon` |               | 파일이 만드는 것                                                                                                                               |
| `galaxy`      | 아니요      | 문자열, `a-z`, `0-9`, `_`               | `milky_way`   | 항성계의 은하. 아직 어떤 항성계도 쓰지 않은 이름은 고유의 맵을 가진 새 은하를 시작합니다                                                       |
| `galaxyImage` | 아니요      | 텍스처 경로                             | 은하수의 그림 | 은하 목록에서 은하의 타일. 은하의 첫 항성계가 설정하며, GalaxySpace와 함께일 때만 읽습니다                                                     |
| `mapPosition` | 항성계일 때 | `[x, y]` 또는 `[x, y, z]`               |               | 항성계가 은하 맵에 놓이는 위치. Galacticraft는 값에 500을 곱하고, Sol의 바깥 궤도는 약 0.33에 이르므로 가까운 항성계는 1보다 작은 값을 씁니다. |
| `star`        | 아니요      | [맵 키](#맵-키)의 객체                  |               | 항성계의 항성으로, 중심에 그려집니다                                                                                                           |
| `requires`    | 아니요      | 모드 id 또는 팩 네임스페이스 목록       | 없음          | 모두 존재하지 않으면 파일을 건너뜁니다                                                                                                         |

여기의 행성, 하위 항성계, 위성은 `tier` 기본값이 `0`인 [맵 키](#맵-키)를 받습니다. 모든 항성계 다음에 하위 항성계, 행성, 위성 순으로 맵에 올라가므로, 각각 같은 팩의 천체 주위를 돌 수 있습니다.

GalaxySpace를 쓰면 AsmodeusCore의 은하 맵은 항성계가 있는 모든 은하를 나열하고 그 사이를 전환하며 한 번에 은하 하나만 그리므로, `mapPosition`은 자기 은하 안에서만 의미가 있습니다. 로켓이 출발하는 은하가 아닌 다른 은하의 천체에는 최상위 로켓 티어가 필요합니다. Galacticraft 자체 맵에는 은하 전환이 없습니다. 은하와 관계없이 모든 항성계를 함께 그리며, 은하는 항성계 위의 이름으로만 나타납니다.

위성이나 소행성대는 다른 위성을 `parent`로 지정할 수 있습니다. 그러면 은하 맵에서 그 위성을 돌고 궤도 고리는 그 위성을 중심으로 하며, 행성의 위성이 그 행성을 선택했을 때 표시되듯이 그 위성을 선택했을 때 표시됩니다. 지정하는 위성은 어느 `celestial/` 파일이나 차원에서 와도 되고, 순서도 상관없습니다.

하위 항성계는 항성계의 항성을 도는 두 번째 항성입니다. Galacticraft는 이를 행성으로 다루므로 행성처럼 공전하지만, 맵은 태양 아이콘으로 그리고, 티어는 항상 `-1`이며, 차원이 없어 로켓이 가지 않습니다. 위성이나 소행성대만 이를 `parent`로 지정할 수 있고, 행성이나 우주 정거장이 지정하면 맵에서 제외되며 로그에 이유가 기록됩니다. GalaxySpace를 쓰면 AsmodeusCore의 맵은 이를 항성으로 취급해, `galaxyspace`의 `starColor`로 정한 광채를 그 주위에 그립니다.

### 맵 키

*Galacticraft 천체*

모든 천체는 `celestial/` 파일이든, 항성계의 `star`든, 차원의 `galacticraft` 블록이든 이 키로 맵에서 자신의 위치를 정합니다.

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| 키               | 필수                  | 값                  | 기본값                                               | 설명                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | --------------------- | ------------------- | ---------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | 아니요                | 문자열              | 파일 이름                                            | 천체의 이름으로, 언어 키와 모든 `parent`가 이를 씁니다                                                                                                                                                                                                                                                                                    |
| `parent`         | 위성 또는 정거장일 때 | 이름                | 행성, 하위 항성계, 소행성대는 `sol`                  | 행성이나 하위 항성계가 도는 항성계, 위성이 도는 행성, 하위 항성계, 위성, 정거장이 도는 행성이나 위성, 소행성대가 도는 항성계, 행성, 하위 항성계, 위성                                                                                                                                                                                     |
| `icon`           | 아니요                | 텍스처 경로         | Galacticraft의 화성, 달, 태양, 소행성, 정거장 아이콘 | 맵에 표시되는 그림                                                                                                                                                                                                                                                                                                                        |
| `relativeSize`   | 아니요                | 소수                | `1.0`, 위성이나 정거장은 `0.2667`                    | 맵에서의 크기                                                                                                                                                                                                                                                                                                                             |
| `distance`       | 아니요                | 소수                | `1.0`, 위성은 `13`, 정거장은 `9`                     | 얼마나 멀리서 도는지                                                                                                                                                                                                                                                                                                                      |
| `scaledDistance` | 아니요                | 소수                | `distance`                                           | RDPL 천체에서는 눈에 보이는 변화가 없습니다. Galacticraft의 맵은 천체를 `distance`만으로 배치하고 정렬합니다. 이 값을 읽는 것은 AsmodeusCore뿐이며, 두 값의 차이를 이용해 고리 색이 자체 마커 값 중 하나인 천체 둘레에 고리 띠를 그리는데, 16진수 `ringColor`는 그 값이 될 수 없습니다                                                    |
| `orbitTime`      | 아니요                | 소수, 년            | `1.0`, 위성은 `100`, 정거장은 `20`                   | 맵에서 궤도를 한 바퀴 도는 데 걸리는 시간. 음수면 거꾸로 돕니다                                                                                                                                                                                                                                                                           |
| `phaseShift`     | 아니요                | 소수, 라디안        | `0`, 정거장은 간격을 둠                              | 궤도의 어디에서 시작하는지. 값이 없는 정거장은 같은 행성 주위의 마지막 정거장(그 위성의 정거장 포함)보다 2.4라디안 더 나아간 지점에서 시작하므로, 두 정거장이 같은 자리를 차지하지 않습니다                                                                                                                                               |
| `spin`           | 아니요                | 소수, 초당 각도(도) | `0`                                                  | 맵에서 아이콘을 중심을 축으로 시계 방향으로 돌립니다. 하늘 천체의 `spin`과 같습니다. 음수면 반대 방향으로 돕니다. `ring`은 이와 함께 돌지 않습니다                                                                                                                                                                                        |
| `ring`           | 아니요                | 텍스처 경로         | 없음                                                 | 행성이나 위성에만 해당합니다. 고리만 담은 그림으로, 비스듬하게 보여 가로가 세로보다 길며, GalaxySpace가 토성에 하듯 맵에서 천체 주위에 그 뒤와 앞으로 그려집니다. `icon`에 고리를 넣어 구우면 행성이 아이콘의 정사각형 안으로 찌그러집니다. 이 천체를 지정하는 [하늘 천체](#sky-블록)도 같은 고리를 보여 줍니다                           |
| `ringSize`       | 아니요                | 소수                | `2.5`                                                | 맵에서 천체 너비에 대한 배수로 나타낸 고리의 너비                                                                                                                                                                                                                                                                                         |
| `ringFront`      | 아니요                | 텍스트              | `bottom`                                             | `ring` 그림의 어느 절반이 천체 앞을 지나갈지 정합니다. `bottom`, `top`, `left`, `right` 중 하나이며, 반대쪽 절반은 천체 뒤에 그려집니다. 기본값은 너비가 높이보다 큰 기울어진 고리에 맞습니다. 높이가 너비보다 큰 거의 수직인 고리에는 `left` 또는 `right`를 쓰면 그림 전체가 그려집니다. 다른 값은 로그에 기록되고 `bottom`이 사용됩니다 |
| `ringColor`      | 아니요                | 16진수 색상         | `19E599`                                             | 맵이 궤도선을 그리는 경우의 궤도선                                                                                                                                                                                                                                                                                                        |
| `tier`           | 아니요                | 정수                | 차원은 `1`, 정거장은 부모의 값, 그 외는 `0`          | 맵이 필요하다고 표시하는 로켓 티어. GalaxySpace를 쓰면 AsmodeusCore의 맵은 대신 거리로 티어를 계산하며, 다른 항성 주위의 천체는 `config/AsmodeusCore/core.conf`에서 `enableNewTierSystem`이 `false`가 아닌 한 최상위 티어가 필요합니다                                                                                                    |

### `galacticraft` 블록

*Galacticraft 천체*

`<namespace>/dimensions/*.json`

차원 파일의 `galacticraft` 블록은 그 차원을 독립된 행성이나 위성, 또는 [소행성대](#소행성대)나 [우주 정거장](#우주-정거장)으로 만듭니다. 블록 밖의 모든 것, 즉 하늘, 물리, 시간, 날씨는 그대로 차원의 것으로 남아 Galacticraft가 있든 없든 똑같이 동작하며, 블록에는 Galacticraft가 읽는 것만 들어 있습니다.

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

이 블록은 [맵 키](#맵-키)를 받으며, 다음이 더해집니다.

| 키                | 필수   | 값                                       | 기본값                    | 설명                                                                                                                                                     |
| ----------------- | ------ | ---------------------------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`            | 아니요 | `planet`, `moon`, `asteroids`, `station` | `planet`                  | 차원이 무엇인지                                                                                                                                          |
| `reachable`       | 아니요 | 불리언                                   | `true`                    | `true`: 로켓이 갈 수 있습니다. `false`: 맵에는 있지만 어떤 로켓도 가지 않습니다                                                                          |
| `minTier`         | 아니요 | 정수                                     | `tier`                    | 착륙할 수 있는 가장 낮은 로켓 티어                                                                                                                       |
| `landing`         | 아니요 | `lander`, `parachute`, `balloons`        | `lander`                  | 플레이어가 내려오는 방식. `balloons`는 Galacticraft Planets가 필요하며 없으면 착륙선이 됩니다. Galacticraft의 `disableLander`는 `parachute`를 강제합니다 |
| `landingHeight`   | 아니요 | 소수                                     | `900`, 낙하산은 `250`     | 플레이어가 도착하는 높이                                                                                                                                 |
| `arrival`         | 아니요 | `departure`, `spawn`                     | `departure`               | 로켓이 이륙한 곳 위로 착륙하거나, 이 차원의 스폰 위로 착륙합니다                                                                                         |
| `exitHeight`      | 아니요 | 소수                                     | `-1`                      | 이 차원을 떠나는 로켓이 차원을 벗어나는 높이. `0`보다 크면 그 높이가 되고, `-1`은 표준 `1200` 또는 Rubic 월드의 천장에 `944`를 더한 값을 유지합니다      |
| `rocketGui`       | 아니요 | 텍스처 경로                              | Galacticraft의 오버월드용 | 비행 화면                                                                                                                                                |
| `checklist`       | 아니요 | 문자열 목록                              | 없음                      | 발사 전에 표시되는 Galacticraft 체크리스트 키                                                                                                            |
| `meteorFrequency` | 아니요 | 소수                                     | `density`에서 결정        | 유성이 얼마나 드물게 떨어지는지로, 각 플레이어 근처에서 약 750틱의 이 값 배마다 한 번입니다. `0`이면 멈춥니다                                            |
| `fuelMultiplier`  | 아니요 | 소수                                     | `1.0`                     | 이곳에서 출발하는 로켓이 태우는 연료                                                                                                                     |
| `soundReduction`  | 아니요 | 소수                                     | `density`에서 결정        | 이 공기에서 소리가 얼마나 작아지는지                                                                                                                     |
| `solarEnergy`     | 아니요 | 소수                                     | `1.0`                     | 이곳의 태양광 패널 출력                                                                                                                                  |
| `netherPortals`   | 아니요 | 불리언                                   | `false`                   | `true`: 네더 포털이 여기서 켜집니다. `false`: 켜지지 않습니다                                                                                            |

| `atmosphere` 키 | 필수   | 값                                                                                    | 기본값                          | 설명                                                                                      |
| --------------- | ------ | ------------------------------------------------------------------------------------- | ------------------------------- | ----------------------------------------------------------------------------------------- |
| `gases`         | 아니요 | `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON`의 목록 | 없음                            | 공기 구성. 없으면 진공이며, 불은 `OXYGEN`이 필요합니다                                    |
| `breathable`    | 아니요 | 불리언                                                                                | 산소가 있고 CO2가 없음          | `true`: 플레이어가 우주복 없이 숨을 쉽니다. `false`: 우주복이 필요합니다                  |
| `corrosive`     | 아니요 | 불리언                                                                                | `false`                         | `true`: 실드 컨트롤러가 없으면 방어구를 갉아먹습니다. `false`: 방어구를 갉아먹지 않습니다 |
| `temperature`   | 아니요 | 소수                                                                                  | `0`                             | Galacticraft의 열 레벨. 0 미만은 춥고 그 이상은 덥습니다. 열 패딩이 이에 대응합니다       |
| `wind`          | 아니요 | 소수                                                                                  | 기체가 있으면 `1.0`, 없으면 `0` | 깃발을 움직이고 풍력을 발생시킵니다                                                       |
| `density`       | 아니요 | 소수                                                                                  | `1.0`                           | 공기가 얼마나 짙은지. 유성과 소리의 기본값을 정합니다                                     |

| `dungeon` 키 | 필수   | 값            | 기본값 | 설명                                      |
| ------------ | ------ | ------------- | ------ | ----------------------------------------- |
| `spacing`    | 아니요 | 정수, 블록    | `0`    | Galacticraft 던전 사이의 거리. `0`은 없음 |
| `chest`      | 아니요 | 전리품 테이블 | 없음   | 던전 상자에 든 전리품                     |

Galacticraft는 자체 지형에서만 던전을 만들므로, `dungeon`은 Galacticraft의 던전 생성기를 실행하는 곳에서만 의미가 있으며 RDPL 지형은 해당하지 않습니다.

행성에서 비가 보이고 들리는 방식은 위 예시처럼 차원 자체의 [`weather.rain`](#weather-블록) 블록입니다.

**차원을 등록하는 쪽.** 도달 가능한 천체의 차원은 로켓과 멀티플레이 클라이언트가 볼 수 있도록 Galacticraft가 등록하고, `reachable: false`인 차원은 RDPL이 등록합니다. 부모를 알 수 없거나 이름이 이미 쓰이고 있어 천체를 놓을 수 없으면 차원이 등록되지 않으며 로그에 이유가 기록됩니다.

### 소행성대

*Galacticraft 천체*

`<namespace>/dimensions/*.json`

`galacticraft` 블록에 `kind: "asteroids"`가 있는 차원은 소행성대입니다. 빈 공허에 생성되는 Galacticraft 자체의 소행성 지대입니다. Galacticraft Planets와 `void` 유형의 `terrain`이 필요하며, 둘 중 하나라도 없으면 차원이 등록되지 않고 로그에 이유가 기록됩니다.

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

소행성대의 `parent`는 항성계, 행성, 하위 항성계, 위성 중 하나입니다. 항성계 주위에서는 행성처럼, 행성, 하위 항성계, 위성 주위에서는 위성처럼 맵에 놓입니다. [`galacticraft` 블록](#galacticraft-블록)의 모든 키를 받지만 다음은 예외이며, 소행성대는 이를 무시합니다.

| 키              | 소행성대에서                                                                                   |
| --------------- | ---------------------------------------------------------------------------------------------- |
| `landing`       | 플레이어는 Galacticraft 자체 소행성대에서처럼 가장 가까운 소행성에 진입 포드를 타고 도착합니다 |
| `landingHeight` | 진입 포드가 자체 높이를 정합니다                                                               |
| `arrival`       | 진입 포드가 소행성을 고릅니다                                                                  |
| `dungeon`       | 팩 소행성대에는 버려진 기지가 없습니다                                                         |

소행성대는 자체 키도 하나 받으며, Galacticraft의 맵과 AsmodeusCore의 맵 모두 이를 그립니다.

| 키          | 필수   | 값   | 기본값 | 설명                                                                                                                                                                                                                                                                                         |
| ----------- | ------ | ---- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | 아니요 | 소수 | `0`    | 맵에서 소행성대 구역을 얼마나 넓게 그리는지로, `distance` 단위이고 궤도를 중심으로 하며 테두리와 채움은 `ringColor`입니다. `0`이면 단순한 궤도선을 그립니다. Galacticraft 자체 소행성대는 거리의 0.08배 너비로 그려집니다. AsmodeusCore의 맵은 구역 표시가 켜져 있을 때만 구역을 보여 줍니다 |

하늘, 중력, 시간, 날씨는 다른 팩 행성과 마찬가지로 차원 자체의 키입니다. 이 중 다섯 가지는 Galacticraft 자체와 맞추기 위해 소행성대에서 기본값이 다릅니다.

| 키                                   | 없을 때                                                                          |
| ------------------------------------ | -------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`이므로 안개와 수평선이 검습니다                                          |
| `sky.renderClouds`                   | `false`                                                                          |
| `sky.sunriseColors`                  | `false`, 소행성대에는 일몰이 없습니다                                            |
| `sky.sun`, `sky.bodies`, `sky.stars` | Galacticraft 자체의 소행성 하늘이 그려집니다: 작은 흰 태양, 달 없음, 빽빽한 별밭 |
| `time.dayLength`                     | 낮이 없습니다: 태양이 수평선에 가만히 있고 항상 낮입니다                         |

`sun`, `bodies`, `stars` 중 하나라도 설정하면 팩의 하늘이 대신 그려지며, `sky.renderSky`를 `false`로 두면 여전히 아무것도 그리지 않습니다. `time.dayLength`를 `24000`으로라도 설정하거나 `sky.fixedTime`을 설정하면 소행성대는 자체 낮을 가집니다.

### 우주 정거장

*Galacticraft 천체*

`<namespace>/dimensions/*.json`

`galacticraft` 블록에 `kind: "station"`이 있는 차원 파일은 플레이어가 Galacticraft 자체 맵 버튼과 자체 궤도 차원을 통해 로켓이 도달하는 모든 행성이나 위성(다른 모드의 것 포함) 주위의 궤도에, 그곳에 이미 자체 우주 정거장이 없다면 우주 정거장을 지을 수 있게 합니다. 파일은 정거장 하나가 아니라 정거장의 종류입니다. 플레이어가 짓는 정거장마다 Galacticraft가 만들고 유지하는 자체 차원이 됩니다.

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| 키          | 필수   | 값                     | 기본값                          | 설명                                                                                                                                                                                                                                                                                             |
| ----------- | ------ | ---------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`      | 예     | `station`              |                                 | 파일을 정거장으로 만듭니다                                                                                                                                                                                                                                                                       |
| `parent`    | 예     | 이름                   |                                 | 정거장이 도는 행성이나 위성: 자체 우주 정거장이 없는, 도달 가능한 모든 것(다른 모드의 것 포함). 위성의 정거장은 맵에서 그 위성을 돌며 위성을 선택하면 표시됩니다                                                                                                                                 |
| `tier`      | 아니요 | 정수                   | 부모의 값                       | 정거장에 도달하는 로켓 티어                                                                                                                                                                                                                                                                      |
| `showName`  | 아니요 | 불리언                 | `false`                         | `true`: 맵이 Galacticraft가 `Station: <owner>`라고 쓰는 곳에 각 정거장을 이 파일의 `name` 아래에 나열하며, 소유자 줄은 남습니다. 소유자가 이름을 바꾼 정거장은 소유자가 정한 이름을 유지합니다. `false`: 맵은 Galacticraft의 `Station: <owner>` 줄만 보여 주며, 이 파일의 `name`은 쓰지 않습니다 |
| `recipe`    | 아니요 | 재료에서 개수로의 객체 | Galacticraft 자체 정거장 레시피 | 정거장 하나를 짓는 데 드는 비용. 재료는 광석 사전 이름, `modid:item`, `modid:item:meta` 중 하나입니다                                                                                                                                                                                            |
| `checklist` | 아니요 | 문자열 목록            | 없음                            | 발사 전에 표시되는 Galacticraft 체크리스트 키                                                                                                                                                                                                                                                    |

나머지 [맵 키](#맵-키)는 정거장을 맵에 놓습니다. `galacticraft` 블록의 다른 것은 적용되지 않습니다. 정거장은 Galacticraft 자체 정거장의 공기, 중력, 도착 방식을 가집니다.

블록 밖에서 정거장은 다음 차원 키만 읽으며, `physics`만 예외입니다:

| 키                                                              | 없을 때                                              |
| --------------------------------------------------------------- | ---------------------------------------------------- |
| `id`                                                            | 필수입니다. 정거장은 이 id와 그다음 id를 씁니다      |
| `sky.skyColor`, `sky.fogColor`                                  | Galacticraft의 궤도 색상                             |
| `sky.starBrightness`                                            | Galacticraft의 궤도 별                               |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Galacticraft의 궤도 하늘이며, 아래에 부모가 보입니다 |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                               |
| `time.dayLength`                                                | `24000`                                              |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | 파일의 모든 정거장에 적용되며, 아래를 참고하세요     |

`physics` 행은 "그 밖의 키는 읽지 않는다"는 규칙의 유일한 예외입니다. 물리 코드는 정거장의 차원을 정거장의 파일을 통해 찾으므로, 그 파일로 지어진 모든 정거장이 `physics` 값을 받습니다.

**id.** `id`와 `id + 1`은 정거장의 차원이 아니라 차원 유형 id이며, 둘 다 비어 있어야 합니다. 지어진 정거장은 지어지는 순간 다음으로 비어 있는 차원 id를 받고, Galacticraft가 그 id, 소유자, 정거장 이름을 월드 세이브에 보관하므로 재시작 후에도 정거장은 같은 id로 돌아옵니다. 저장 폴더는 Galacticraft의 `DIM_SPACESTATION<id>`입니다.

**천체당 정거장 종류는 하나.** 다른 팩이나 다른 모드가 만든 정거장이 이미 있는 행성이나 위성은 그 정거장을 유지합니다. 두 번째 것은 등록되지 않으며 로그에 그렇게 기록됩니다.

### GalaxySpace와 ExtraPlanets

*Galacticraft 천체*

`<namespace>/celestial/*.json` 및 `<namespace>/dimensions/*.json`의 `galacticraft` 블록

Galacticraft 애드온 두 개는 Galacticraft보다 천체에 대해 더 많은 것을 읽습니다. `galaxyspace` 객체는 `celestial/`의 행성이나 위성, 항성계의 `star`, 차원의 `galacticraft` 블록에 쓸 수 있으며 GalaxySpace가 설치되어 있을 때 적용됩니다. `extraplanets` 객체는 차원의 `galacticraft` 블록에만 쓸 수 있으며 ExtraPlanets가 설치되어 있을 때 적용됩니다. 애드온이 없으면 해당 객체는 아무 일도 하지 않고, 천체마다 한 번 로그에 그렇게 기록되며, 천체는 평범한 Galacticraft 천체로 만들어집니다. 행성은 이 객체가 있든 없든 `tauceti`, `barnards`, `acentauri`, `proxima` 같은 GalaxySpace 항성계를 돌 수 있습니다.

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

차원의 `gravity`와 `dayLength`는 GalaxySpace가 천체에 대해 표시하고 사용하는 값이기도 하므로, 별도의 키가 필요 없습니다.

| `galaxyspace` 키    | 필수   | 값                                                                                               | 기본값           | 설명                                                                                                                                                                                 |
| ------------------- | ------ | ------------------------------------------------------------------------------------------------ | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pressure`          | 아니요 | 소수                                                                                             | `0`              | 기압. `10`을 넘으면 멀미, `25`를 넘으면 구속, `35`를 넘으면 실명, `45`를 넘으면 피해를 주며, GalaxySpace 방어구나 그 설정이 막는 경우는 예외입니다                                   |
| `radiation`         | 아니요 | 불리언                                                                                           | `false`          | `true`: 태양 복사선으로, 탁 트인 하늘 아래 햇빛 속에 서 있는 플레이어에게 쌓이며 방어구가 막아 주면 쌓이지 않습니다. `false`: 태양 복사선이 쌓이지 않습니다                          |
| `class`             | 아니요 | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | 없음             | GalaxySpace 맵과 안내서가 보여 주는 행성 등급                                                                                                                                        |
| `orbitEccentricity` | 아니요 | `[x, y]`                                                                                         | `[0, 0]`         | GalaxySpace 맵이 그리는 궤도를 각 축을 따라 늘립니다. `0` 이하이면 그 축은 둥글게 남습니다                                                                                           |
| `orbitOffset`       | 아니요 | `[x, y]`                                                                                         | `[0, 0]`         | 그 궤도의 중심을 옮깁니다                                                                                                                                                            |
| `freezeBlocks`      | 아니요 | 불리언                                                                                           | `true`           | `true`: 밀폐된 공기 밖에 설치한 GalaxySpace의 액체 메탄과 헬륨-수소가 강한 열에서는 불로 변하고 강한 추위에서는 사라지며, 물은 바뀌지 않습니다. `false`: 그 유체들은 바뀌지 않습니다 |
| `thermalVariation`  | 아니요 | 소수                                                                                             | `0`              | 정오와 자정 사이에 열 레벨이 흔들리는 폭으로, `atmosphere.temperature`에 대한 비율이며 그 값이 `0`이면 이 값 그대로입니다. GalaxySpace의 고급 열 시스템이 필요합니다                 |
| `solarWind`         | 아니요 | 소수                                                                                             | 항성 크기의 제곱 | 이곳에서 GalaxySpace 태양풍 패널의 출력                                                                                                                                              |
| `weather`           | 아니요 | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | 없음             | 찾아왔다가 그치기를 반복하는 폭풍. 먼지 폭풍은 탁 트인 하늘 아래 선 대상에게 피해를 주고, 운석우는 유성을 떨어뜨리며, 번개 폭풍은 번개를 내리칩니다                                  |
| `weatherFrequency`  | 아니요 | 소수                                                                                             | `1`              | 번개 폭풍의 희귀도: (값 × 100)번 검사할 때마다 약 한 번 번개를 내리치며, 값이 클수록 드물어집니다. 0.01 미만이면 발생하지 않습니다. `weather`가 `LIGHTNING_STORM`일 때만 적용됩니다  |
| `starType`          | 아니요 | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | 없음             | 항성의 유형으로, GalaxySpace 맵에 표시됩니다                                                                                                                                         |
| `starColor`         | 아니요 | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue` 또는 `M1`에서 `O3`까지의 등급   | 없음             | 항성의 색상 등급으로, GalaxySpace 맵에 표시됩니다                                                                                                                                    |
| `auraColor`         | 아니요 | 16진수 색상                                                                                      | `starColor`의 색 | GalaxySpace 맵에서 항성 주위 광채의 색으로, `starColor` 색 대신 쓰입니다                                                                                                             |
| `habitableZone`     | 아니요 | `[distance, width]`                                                                              | `[0, 0]`         | GalaxySpace 맵이 거주 가능으로 표시하는 항성 주위의 띠                                                                                                                               |

`starType`, `starColor`, `auraColor`, `habitableZone`은 항성계의 `star`나 하위 항성계에서만 읽고, `orbitEccentricity`와 `orbitOffset`은 하위 항성계에서도 읽으며, 나머지는 행성이나 위성에서만 읽습니다. GalaxySpace는 폭풍을 행성별로 그리므로, 팩의 폭풍은 작용하지만 자체 하늘은 보여 주지 않습니다.

| `extraplanets` 키  | 필수   | 값                                                             | 기본값                                   | 설명                                                                                                                          |
| ------------------ | ------ | -------------------------------------------------------------- | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `pressure`         | 아니요 | 정수, `0`에서 `100`                                            | 없음                                     | ExtraPlanets 기압. `0`보다 크면 ExtraPlanets 우주복이 없는 플레이어에게 피해를 주며 HUD에 표시됩니다                          |
| `radiation`        | 아니요 | 정수, `0`에서 `100`                                            | 다른 애드온에 대한 ExtraPlanets의 기본값 | ExtraPlanets 방사선으로, 우주복 티어가 막지 못하는 플레이어에게 쌓입니다                                                      |
| `temperatureDay`   | 아니요 | 소수                                                           | `atmosphere.temperature`                 | 낮의 열 레벨로, 대략 `-140`에서 `100`까지인 ExtraPlanets의 척도를 씁니다. ExtraPlanets의 티어 3과 4 열 패딩 옵션이 필요합니다 |
| `temperatureNight` | 아니요 | 소수                                                           | `temperatureDay`                         | 밤의 열 레벨                                                                                                                  |
| `lander`           | 아니요 | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | Galacticraft의 착륙선                    | `landing`이 `lander`일 때 플레이어가 타고 내려오는 ExtraPlanets 착륙선                                                        |

### 다른 모드의 천체 변경하기

*Galacticraft 천체*

`<namespace>/celestial/*.json`

`kind`가 `override`인 파일은 천체를 새로 추가하는 대신, Galacticraft나 다른 모드가 이미 등록한 천체가 지도에서 보이는 모습을 바꿉니다. 모든 모드가 로드된 뒤에 적용되므로, 설정을 늦게 마치는 Galacticraft 자체의 행성에도 닿습니다. Galacticraft가 없으면 파일은 건너뜁니다.

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| 키            | 필수   | 값                                | 기본값                    | 설명                                                                                                                                            |
| ------------- | ------ | --------------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | 예     | `override`                        |                           | 파일을 이미 있는 천체에 대한 변경으로 만듭니다                                                                                                  |
| `body`        | 예     | 번역 키                           |                           | 변경할 천체로, `star.sol`이나 `planet.saturn`처럼 Galacticraft의 키 형식입니다                                                                  |
| `icon`        | 아니요 | 텍스처 경로                       | 천체 자체의 것            | 지도에 보이는 그림                                                                                                                              |
| `ring`        | 아니요 | 텍스처 경로                       | 천체 자체의 것(있는 경우) | 행성이나 위성만 해당합니다. 고리만 그린 그림으로, 지도의 `ring` 키가 받는 형식입니다. 천체에 이미 있는 고리 대신 그려집니다                     |
| `ringSize`    | 아니요 | 소수                              | `2.5`                     | 지도에서 천체 너비에 대한 배수로 나타낸 고리의 너비                                                                                             |
| `ringFront`   | 아니요 | 텍스트                            | `bottom`                  | `ring` 그림에서 천체 앞을 지나갈 절반을 정합니다. 지도 키의 `ringFront`와 같습니다                                                              |
| `galaxyspace` | 아니요 | 객체                              |                           | `starType`, `starColor`, `auraColor`로, [GalaxySpace와 ExtraPlanets](#galaxyspace와-extraplanets)에서와 같게 읽습니다. GalaxySpace가 필요합니다 |
| `requires`    | 아니요 | 모드 ID 또는 팩 네임스페이스 목록 | 없음                      | 모두 있지 않으면 파일을 건너뜁니다                                                                                                              |

`body`는 천체 이름의 키입니다. 항성계의 주성은 `star.<name>`, 그 밖에는 `planet.<name>`, `moon.<name>`, `satellite.<name>`입니다. Galacticraft 자체의 천체는 `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids`(Asteroids 모듈), `moon.moon`, `satellite.spacestation.overworld`입니다. 대소문자는 구분하지 않으므로 `planet.saturn`은 ExtraPlanets의 `Saturn`도 찾습니다. 그 키를 가진 천체는 모두 바뀌고, 어느 것과도 맞지 않는 키는 오류로 기록됩니다. 항성의 `starType`과 `starColor`는 해당 값만 바꾸고, 생명체 거주 가능 영역처럼 GalaxySpace가 그 항성에 대해 갖고 있는 나머지는 그대로 둡니다.

천체의 이름과 정보 패널의 글은 여기서 설정하지 않습니다. 둘은 lang 키 `<type>.<name>`과 `gui.message.<name>.<line>.<0 or 1>.name`에서 오며, line은 `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere`, `meansurfacetemp` 중 하나입니다. 팩의 lang 파일은 다른 것과 마찬가지로 이를 덮어씁니다. `body`와 달리 lang 키는 모드가 천체를 등록한 대소문자를 그대로 유지합니다. ExtraPlanets의 Mercury는 `planet.Mercury`입니다.

어디에 무엇이 보이는지:

| 변경   | Galacticraft 지도 | GalaxySpace 지도                                | ExtraPlanets 지도                   |
| ------ | ----------------- | ----------------------------------------------- | ----------------------------------- |
| `icon` | 예                | 예, 그리고 은하 목록은 주성의 아이콘을 읽습니다 | 예                                  |
| 오라   | 아니요            | 예                                              | 아니요                              |
| 고리   | 예                | 예, GalaxySpace가 그리는 고리 대신              | 예, ExtraPlanets가 그리는 고리 대신 |

override가 그대로 두는 것이 몇 가지 있습니다. GalaxySpace와 ExtraPlanets 지도의 천체 설명(각자 자기 데이터로 계산합니다), 보이지 않는 채로 남는 블랙홀의 오라, 궤도선의 색입니다. 고리는 없앨 수 없고 바꿀 수만 있습니다. 플레이어가 다른 모드의 차원 안에서 보는 하늘은 그 모드가 그리므로, 모드 자체 텍스처와 같은 에셋 경로에 둔 팩 파일만 닿습니다.

[목차](../../HOWTO.md#한국어) · [← 이전](05-creatures-and-hazards-2.md) · [다음 →](06-the-world-2.md)
