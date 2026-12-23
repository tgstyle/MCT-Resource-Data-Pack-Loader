[Índice](../../HOWTO.md#português-brasil) · [← Anterior](05-creatures-and-hazards-2.md) · [Próximo →](06-the-world-2.md)

# O mundo

## Modelos de mundo

*o mundo*

`<namespace>/worldtemplates/*.json`

O caminho do arquivo é o nome do modelo, que a opção de config `worldTemplate` pode citar para escolhê-lo diretamente.

Reúne a forma de um mundo em um único arquivo, para que um pacote entregue um mundo inteiro de uma vez.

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

| Chave        | Obrigatória | Valor                                                                          | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | ----------- | ------------------------------------------------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`       | não         | texto                                                                          | o nome do arquivo  | Mostrado no log e nos relatórios                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `default`    | não         | nome de bioma ou `void`                                                        | `void`             | O que preenche um bioma que o bloqueio removeu                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `roles`      | não         | objeto de função para bioma                                                    | nenhum             | Biomas que preenchem funções específicas, como oceano ou rio                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structures` | não         | objeto de [nome de estrutura](11-reference.md#listas-de-valores) para booleano | nenhum             | Estruturas vanilla definidas como `true` ou `false`                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `settings`   | não         | objeto                                                                         | nenhum             | As configurações que o modelo dá a este mod, como `oreWhitelist` ou `pregenOnNewWorld`. `pregenRuns` roda quando uma pré-geração termina, e `resetRuns` quando um reset roda. Cada um aceita um id de função, ou um objeto com `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função roda primeiro, depois o script, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição); um script que falha é registrado no log e não altera nada |
| `dimensions` | não         | lista de ids ou nomes                                                          | todas as dimensões | A quais dimensões se aplica, por id ou `namespace:name` de um arquivo de dimensão do pacote                                                                                                                                                                                                                                                                                                                                                                                                      |
| `gameRules`  | não         | objeto de id de dimensão para regras                                           | nenhum             | Regras de jogo por id de dimensão, como em [Regras do jogo](#regras-do-jogo), colocadas sob os arquivos `gamerules`. Só contam as dimensões que a lista `dimensions` do modelo cobre                                                                                                                                                                                                                                                                                                             |

Uma configuração que vai em `settings` existe só ali: a config não tem chave para ela. Uma chave no nível superior que não está na tabela, e um nome em `settings` que não é uma configuração, são registrados como aviso, para todo modelo que o pacote traz e não só o ativo, então um erro de digitação aparece logo. Quando um grupo `control` está em `global` ou `off`, o log diz que as configurações do modelo ativo não são lidas para ele.

Qual modelo está ativo é decidido pela opção de config `worldTemplate`. Deixada em `auto`, vence o pacote de maior prioridade que entregar um, na mesma ordem que todo o resto segue. Citar um modelo ali o escolhe diretamente.

## Regras do jogo

*o mundo*

`<namespace>/gamerules/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se acumulam.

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

Cada chave é o id do mundo ao qual as regras pertencem: `0` para o overworld, `-1` para o nether, `1` para o end, e o que um mod usar para os seus. Os valores são textos, como no comando `/gamerule`, então `"false"` em vez de `false`. Elas são aplicadas a mundos novos. Um arquivo de dimensão carrega as mesmas regras num bloco `gameRules`, que só se aplica àquele mundo. Uma regra alterada no jogo, pelo `/gamerule` de um operador ou por outro mod, é salva com o mundo e prevalece sobre o valor do pacote depois de reiniciar; voltá-la ao valor do pacote descarta a alteração salva. O `gameRules` de um modelo de mundo fica sob esses arquivos, e o `gameRules` de um arquivo de dimensão fica acima deles. O `rules.gameRules` de um ambiente é sobreposto a todos eles enquanto estiver ligado; uma mudança de `/gamerule` de um operador vence todo valor do pacote e se mantém através das trocas de ambiente, mesmo quando voltada ao valor do pacote, até o pacote parar de sobrepor essa regra à dimensão.

## Biomas

*o mundo*

`<namespace>/biomes/*.json`

O caminho do arquivo é o nome de registro do bioma, então `mypack/biomes/ruby_forest.json` registra `mypack:ruby_forest`. `name` é apenas o que o jogador vê.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa.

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

### O bioma

*biomas*

| Chave       | Obrigatória | Valor                                         | Padrão              | O que faz                                                                                                                                                                                                                                              |
| ----------- | ----------- | --------------------------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`      | não         | texto                                         | o nome do arquivo   | Nome mostrado ao jogador                                                                                                                                                                                                                               |
| `id`        | não         | int                                           | atribuído para você | Id fixo do bioma. Só defina se precisar que seja estável                                                                                                                                                                                               |
| `inherits`  | não         | nome do arquivo (`ns:caminho` ou `caminho`)   | nenhum              | Começa de outro arquivo de bioma e sobrescreve o que mudar. Biomas do vanilla são nomeados com `baseBiome`                                                                                                                                             |
| `types`     | não         | lista de tipos do dicionário                  | estimado            | Registra o bioma sob esses tipos, como `FOREST`, `COLD`, `WET` ou `NETHER`, para que outros mods o encontrem. Se omitido, o Forge estima da melhor forma a partir da quantidade de árvores, altura, temperatura, precipitação e bloco do solo do bioma |
| `baseBiome` | não         | nome de bioma                                 | nenhum              | Um bioma existente de onde copiar configurações                                                                                                                                                                                                        |
| `requires`  | não         | lista de ids de mods ou namespaces de pacotes | nenhum              | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                               |

### Clima

*biomas*

| Chave         | Obrigatória | Valor        | Padrão  | O que faz                                                  |
| ------------- | ----------- | ------------ | ------- | ---------------------------------------------------------- |
| `temperature` | não         | float        | `0.5`   | Abaixo de 0.15 neva, acima de 1.0 é quente como um deserto |
| `rainfall`    | não         | float, 0 a 1 | `0.5`   | Quão úmido é                                               |
| `rain`        | não         | booleano     | `true`  | `true`: há clima de qualquer tipo. `false`: nunca há clima |
| `snow`        | não         | booleano     | `false` | `true`: a chuva cai como neve. `false`: não cai            |

### Solo e cores

*biomas*

| Chave             | Obrigatória | Valor         | Padrão        | O que faz                                                                      |
| ----------------- | ----------- | ------------- | ------------- | ------------------------------------------------------------------------------ |
| `baseHeight`      | não         | float         | `0.1`         | Altura do terreno. O nível do mar é 0, planícies 0.125                         |
| `heightVariation` | não         | float         | `0.2`         | Quão acidentado é                                                              |
| `topBlock`        | não         | nome de bloco | grama         | O bloco da superfície                                                          |
| `fillerBlock`     | não         | nome de bloco | terra         | Logo abaixo da superfície                                                      |
| `stoneBlock`      | não         | nome de bloco | pedra         | O grosso do solo                                                               |
| `waterColor`      | não         | cor hex       | `FFFFFF`      | Tonalidade da água                                                             |
| `grassColor`      | não         | cor hex       | do clima      | Tonalidade da grama, no lugar da cor que a temperatura e a precipitação dariam |
| `foliageColor`    | não         | cor hex       | do clima      | Tonalidade das folhas, do mesmo modo                                           |
| `snowColor`       | não         | cor hex       | a da dimensão | Tonalidade da neve no chão, acima do `snowColor` da dimensão                   |

### Decoração e spawns

*biomas*

| Chave               | Obrigatória | Valor                                                                                              | Padrão               | O que faz                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------- | ----------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `decoration`        | não         | objeto                                                                                             | contagens do vanilla | Contagens por chunk. Os nomes que ele lê são `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` e `waterlily`, mais `falls`, onde acima de zero significa que lagos e nascentes são gerados, e `extratreechance`, a porcentagem de chance de mais uma árvore. Qualquer outro nome é registrado no log e ignorado |
| `spawns`            | não         | lista de objetos                                                                                   | lista do vanilla     | Veja abaixo                                                                                                                                                                                                                                                                                                                                                                    |
| `keepDefaultSpawns` | não         | booleano                                                                                           | `false`              | `true`: mantém a lista do vanilla junto com a sua. `false`: só a sua lista é usada                                                                                                                                                                                                                                                                                             |
| `spawnChance`       | não         | float, abaixo de 1                                                                                 | `0.1`                | A probabilidade de outro rebanho ser colocado enquanto o terreno é criado pela primeira vez. O jogo continua sorteando enquanto tiver sucesso, então 1 nunca para e preenche o mundo até acabar o espaço. Qualquer valor igual ou acima de 0.99 é recusado e 0.99 é usado                                                                                                      |
| `spawnRates`        | não         | objeto de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` para um multiplicador | nenhum               | Com que frequência mobs hostis surgem aqui, no lugar das configurações globais. Veja abaixo                                                                                                                                                                                                                                                                                    |

Uma entrada de spawn recebe `entity` (obrigatória), `type` (`creature`, um dos [tipos de criatura](11-reference.md#listas-de-valores)), `weight` (`10`), `min` (`1`) e `max` (`min`).

`spawnRates` trata apenas de mobs hostis, e de mais nada. Ele recebe quatro chaves e nenhuma outra: `surfaceDay` e `surfaceNight` para onde o céu pode ser visto, `undergroundDay` e `undergroundNight` para onde não pode. Cada uma é um multiplicador de com que frequência um mob hostil pode aparecer: `1` é a taxa normal, `0` os impede por completo, abaixo de 1 reduz algumas tentativas, e acima de 1 deixa passar tentativas que o jogo de outra forma teria recusado, então `2` é o dobro. Uma chave omitida significa que o bioma não decide, e a configuração global para aquele momento e lugar é usada no lugar. Qualquer outra coisa escrita aqui não é uma chave e é ignorada, então uma taxa com o nome de um tipo de criatura não faz absolutamente nada.

### Editando um bioma existente

*biomas*

Um arquivo de bioma nomeado para um bioma já registrado, como `minecraft/biomes/plains.json` para `minecraft:plains`, não define um bioma novo. Ele altera o que já existe. Qualquer bioma registrado pode ser editado, inclusive o de outro mod. Um arquivo nomeado para um bioma não registrado do `minecraft` ou de um mod carregado é registrado no log e ignorado.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Chave        | Obrigatória | Valor            | Padrão      | O que faz                                                                                                                                                                                                                                                  |
| ------------ | ----------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | não         | lista de objetos | nenhum      | Entradas acrescentadas às listas de spawn do bioma. O que o bioma já spawna continua, e `keepDefaultSpawns` não tem efeito aqui                                                                                                                            |
| `decoration` | não         | objeto           | como estava | Define as contagens por chunk que ele nomeia, com os mesmos nomes de um bioma novo. Uma contagem que ele não nomeia mantém o valor. `pumpkins`, `desertwells`, `ice`, `fossils` e `rocks` são para um bioma novo e são registrados no log e ignorados aqui |

Toda outra chave é para um bioma novo e é registrada no log e ignorada aqui.

### Onde gera

*biomas*

| Chave         | Obrigatória | Valor                                    | Padrão | O que faz                                                                                        |
| ------------- | ----------- | ---------------------------------------- | ------ | ------------------------------------------------------------------------------------------------ |
| `placement`   | não         | objeto                                   | nenhum | Onde ele é gerado. Veja abaixo                                                                   |
| `villageType` | não         | `oak`, `sandstone`, `acacia` ou `spruce` | nenhum | Com o que uma vila construída aqui é feita. Vazio, constrói com carvalho, como faria sem a chave |

`placement`:

| Chave          | Obrigatória | Valor    | Padrão  | O que faz                                                          |
| -------------- | ----------- | -------- | ------- | ------------------------------------------------------------------ |
| `climate`      | não         | texto    | nenhum  | A qual grupo climático do vanilla ele se junta                     |
| `weight`       | não         | int      | `10`    | Com que frequência é escolhido em relação aos vizinhos             |
| `villages`     | não         | booleano | `false` | `true`: vilas podem ser geradas. `false`: não podem                |
| `villageSpawn` | não         | booleano | `true`  | `true`: aldeões podem surgir nelas. `false`: não surgem            |
| `strongholds`  | não         | booleano | `false` | `true`: fortalezas podem ser geradas. `false`: não podem           |
| `playerSpawn`  | não         | booleano | `false` | `true`: o spawn do mundo pode ser colocado aqui. `false`: não pode |

### Faixas de altura e ilhas flutuantes

*biomas*

| Chave          | Obrigatória | Valor                    | Padrão                  | O que faz                                                                                                                                                                                                                                                                                                                                    |
| -------------- | ----------- | ------------------------ | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | não         | int                      | nenhum                  | O menor y que este bioma domina como bioma 3D. Definir qualquer uma das alturas transforma o bioma em uma faixa: a coluna mantém o seu próprio bioma fora dela, e dentro dela cada célula de 4 por 4 por 4 do mundo informa este. Somente mundos rubic, e aplicado conforme o terreno é criado, então o terreno existente mantém o que tinha |
| `maxHeight`    | não         | int                      | nenhum                  | O maior y dessa faixa                                                                                                                                                                                                                                                                                                                        |
| `replaces`     | não         | lista de nomes de biomas | todos os biomas         | Restringe a faixa às colunas cujo bioma próprio está nomeado aqui, de modo que uma faixa alpina possa ficar sobre montanhas e nada mais                                                                                                                                                                                                      |
| `skyStone`     | não         | nome de bloco            | a configuração do mundo | O bloco de que as ilhas flutuantes são feitas sob a superfície onde este bioma se aplica. Em uma faixa, `topBlock` e `fillerBlock` pintam a superfície da ilha com ele, então uma faixa é a forma de dar a um trecho de céu ilhas só suas                                                                                                    |
| `skyIslands`   | não         | float, `-1` a `1`        | a configuração do mundo | O limiar das ilhas onde este bioma se aplica. Quanto menor, mais terra se reúne                                                                                                                                                                                                                                                              |
| `skyThickness` | não         | float, `0` a `8`         | a configuração do mundo | Quão sólidas são as ilhas onde este bioma se aplica                                                                                                                                                                                                                                                                                          |

### Crateras

*biomas*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Um objeto `craters` abre bacias redondas no solo onde quer que este bioma esteja, como a Lua é cheia de crateras. Sem ele, o bioma não tem nenhuma. As crateras fazem parte do terreno como ele é gerado pela primeira vez, colocadas a partir da seed do mundo, e o terreno que já existe mantém o que tinha. Uma cratera existe inteira ou não existe, nunca cortada na divisa de um chunk: se uma cratera perto de uma vila se forma é decidido na primeira vez que qualquer um de seus chunks é gerado e fica guardado no save, então todo chunk posterior concorda, inclusive depois de reiniciar. Elas funcionam em toda dimensão em que o bioma aparece, seja uma do mundo principal, do Nether, do End ou plana, tanto nas dimensões próprias de um pack quanto nas do vanilla, e não precisam de nenhum outro mod.

O bioma no meio de uma cratera decide se ela se forma e de que tamanho é, então uma cratera perto da borda do bioma avança um pouco no bioma vizinho. A bacia é cavada da superfície do solo para baixo, mais funda no meio e subindo de forma íngreme até a borda, e depois a passada de superfície do terreno passa por cima do fundo. Onde essa passada coloca solo de bioma, como no mundo principal, o `topBlock` e o `fillerBlock` do bioma o cobrem; o Nether, o End e uma dimensão plana não colocam nenhum, então ali o fundo é a pedra ou a camada abaixo. Debaixo d'água ou de lava, a bacia se enche desse líquido. Uma cratera nunca cava através do último bloco sólido de uma coluna.

Uma cratera nunca se forma a menos de 12 blocos de uma vila, suas estradas, as ruas da cidade e as ligações ferroviárias, incluindo as que ainda faltam colocar, nem de um [mapa de estruturas](07-generating-the-world.md#mapas-de-estruturas), para que fiquem sobre o terreno para o qual foram planejados. Isso vale para as vilas dos geradores do vanilla, do Biomes O' Plenty e do Realistic Terrain Generation.

| Chave       | Obrigatória | Valor            | Padrão | O que faz                                                                                         |
| ----------- | ----------- | ---------------- | ------ | ------------------------------------------------------------------------------------------------- |
| `chance`    | não         | float, `0` a `1` | `0.1`  | Qual a probabilidade de cada chunk conter o centro de uma cratera. `0` desliga as crateras        |
| `minRadius` | não         | int, `2` a `64`  | `8`    | O menor raio de cratera, em blocos                                                                |
| `maxRadius` | não         | int, `2` a `64`  | `16`   | O maior, nunca abaixo de `minRadius`. Cada cratera escolhe o raio de forma uniforme entre os dois |
| `depth`     | não         | int, `1` a `32`  | `6`    | Quantos blocos de profundidade tem o meio da bacia. Em direção à borda ela fica mais rasa         |

### Temperatura por altura

*biomas*

**Temperatura por altura.** Um bioma esfria conforme sobe, o que põe neve no topo das montanhas e impede a chuva acima de uma linha. Três chaves de `terrain` movem essa curva, o que importa em um mundo rubic, onde o solo pode ficar muito acima ou abaixo da altura que o jogo presume. Os padrões são o que o jogo faz, então um pacote que os deixa em paz não muda nada.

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

| Chave                          | Valor | Padrão      | O que faz                                                                                                                                        |
| ------------------------------ | ----- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `biomeTemperatureCenterY`      | int   | `64`        | A altura a partir da qual a curva é medida. Nela ou abaixo dela, um bioma informa a sua própria `temperature` sem alteração                      |
| `biomeTemperatureHeightFactor` | float | `-0.001667` | Quanto a temperatura se move por bloco acima dessa altura, os 0.05 em 30 blocos do próprio jogo. Negativo esfria com a altitude, positivo aquece |
| `biomeTemperatureScaleMaxY`    | int   | `256`       | A altura em que a curva para, para que um mundo mais alto que o do próprio jogo não continue esfriando até o teto                                |

## Dimensões

*o mundo*

`<namespace>/dimensions/*.json`

O caminho do arquivo nomeia a dimensão para `suffix`, cujo padrão é `DIM_<name>`. A dimensão em si é encontrada pelo seu `id`, que é o número ao qual todo o resto se refere.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa.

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

### Nível superior

*dimensões*

| Chave        | Obrigatória | Valor                                         | Padrão       | O que faz                                                                           |
| ------------ | ----------- | --------------------------------------------- | ------------ | ----------------------------------------------------------------------------------- |
| `id`         | sim         | int                                           |              | O id da dimensão. Não pode conflitar com outro mod                                  |
| `suffix`     | não         | texto                                         | `DIM_<name>` | A pasta de salvamento                                                               |
| `inherits`   | não         | nome do arquivo (`ns:caminho` ou `caminho`)   | nenhum       | Começa de outro arquivo de dimensão e sobrescreve o que mudar                       |
| `keepLoaded` | não         | booleano                                      | `false`      | `true`: mantém-na carregada quando ninguém está nela. `false`: não fica carregada   |
| `gameRules`  | não         | objeto                                        | nenhum       | Regras que se aplicam somente aqui                                                  |
| `darkDamage` | não         | objeto                                        | nenhum       | Fere os jogadores parados no escuro. Veja [Dano por escuridão](#dano-por-escuridão) |
| `skyEvents`  | no          | lista de objetos                              | nenhum       | Estrelas cadentes e meteoros. Veja [Eventos do céu](#eventos-do-céu)                |
| `requires`   | não         | lista de ids de mods ou namespaces de pacotes | nenhum       | O arquivo é ignorado a menos que todos estejam presentes                            |

### Dimensões existentes

*dimensões*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Um arquivo cujo `id` é uma dimensão que já existe, como `0` para o overworld, `-1` para o nether, `1` para o End ou uma dimensão que outro mod registra, altera essa dimensão em vez de adicionar uma nova. Cada chave que o arquivo escreve se aplica ali, e cada chave que ele omite mantém o comportamento próprio da dimensão, então os dados de nível e os chunks dela ficam como estão e um save existente continua carregando.

Com o Galacticraft carregado, os planetas e luas que ele e os seus addons colocam no mapa também contam como existentes, mesmo que o Galacticraft só os registre quando o mundo começa, então `-28` altera a Lua. O tipo de dimensão de uma estação espacial altera cada estação desse tipo e nenhuma outra: `-27` cobre as estações do overworld, e as estações mantidas carregadas são `-26`, que precisa de um arquivo próprio. O id de uma estação específica é escolhido por mundo, então não pode ser nomeado, e `keepLoaded` em um arquivo de tipo de estação não faz nada.

`terrain.type` troca o gerador: os chunks gerados a partir de então saem dele, e `generatorOptions` e `structures` se aplicam junto com ele (com `overworld`, `generatorOptions` é o objeto JSON das [chaves de generatorOptions](09-control-2.md#as-chaves-de-generatoroptions); um preset de mundo superplano mantém seu próprio formato); sem `terrain.type`, essas duas são omitidas e o log avisa. Um bloco `biomes` muda os biomas dos chunks gerados a partir de então. `suffix` é ignorado, já que a pasta do save continua sendo a da própria dimensão. A linha `dimensions.existing` do resumo lista cada arquivo aplicado dessa forma.

Um `sun` ou um `moon` que define só `texture` troca a imagem no céu da própria dimensão, e a lua mantém as suas fases. Definir `bodies`, `stars`, `sun.size`, `moon.size` ou `moon.phases` como `false` substitui o céu inteiro [pelo do RDPL](#o-renderizador-do-céu).

### O bloco `terrain`

*dimensões*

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

| Chave              | Obrigatória | Valor                                                | Padrão            | O que faz                                                                                                                                              |
| ------------------ | ----------- | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`             | não         | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Qual gerador a constrói                                                                                                                                |
| `generatorOptions` | não         | texto                                                | nenhum            | O texto do gerador: com `overworld`, o JSON destas [chaves](09-control-2.md#as-chaves-de-generatoroptions); com `flat`, um preset de mundo superplano  |
| `structures`       | não         | booleano                                             | `true`            | `true`: as estruturas vanilla geram. `false`: não geram                                                                                                |
| `fillBlock`        | não         | id de bloco                                          | `minecraft:stone` | Para `cave`, a rocha de que o mundo é feito. Os minérios vanilla só substituem pedra, então outro bloco não recebe nenhum                              |
| `seaLevel`         | não         | int, de 0 a 255                                      | `32`              | Para `cave`, todo espaço aberto abaixo deste nível é mar. `0` não deixa mar                                                                            |
| `seaFluid`         | não         | id de fluido                                         | `minecraft:water` | Para `cave`, o fluido de que o mar é feito                                                                                                             |
| `waterLakeChance`  | não         | int, 0 ou mais                                       | `0`               | Para `cave`, a chance de um lago de água em cada chunk: `10` é 1 em 10, `1` é um em cada chunk. `0` não cria nenhum                                    |
| `lavaLakeChance`   | não         | int, 0 ou mais                                       | `0`               | Para `cave`, o mesmo para um lago de lava. Um simples 1 em N, diferente do `lavaLakeChance` de `generatorOptions`                                      |
| `dungeonAttempts`  | não         | int, 0 ou mais                                       | `0`               | Para `cave`, quantas vezes por chunk uma masmorra vanilla é tentada. A maioria das tentativas não acha espaço e não coloca nada; o overworld tenta `8` |

`cave` constrói um mundo fechado com 256 blocos de altura: a bedrock fecha o chão e o teto, cada um com uma a cinco camadas de espessura, aleatoriamente, e tudo o que fica no meio é `fillBlock`, aberto pelas cavernas e túneis próprios do RDPL. `generatorOptions` não faz nada para ele. Com `structures` como `true`, as minas atravessam a rocha.

Lagos e masmorras são posicionados antes da decoração própria do bioma, e as [configurações de estrutura](#modelos-de-mundo) `waterlakes`, `lavalakes` e `dungeons` de um template de mundo ainda os desligam. Estalactites e estalagmites não precisam de uma chave de terreno: use duas [entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen) do tipo `spire` cujo `dimensions` aponte para a caverna, uma com `"snap": "ceiling"` e `"hanging": true`, outra com `"snap": "floor"`, ambas com `"replace": ["minecraft:air"]` e `attempts` como a quantidade por chunk, como no [exemplo do dripstone](06-the-world-2.md#regiões-de-cavernas).

### O bloco `biomes`

*dimensões*

| Chave       | Obrigatória     | Valor                       | Padrão             | O que faz                                                                                                                                                                  |
| ----------- | --------------- | --------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | não             | `inherit`, `single`, `list` | `inherit`          | `inherit` usa o mapa de biomas normal, `single` usa um único bioma em toda parte, `list` distribui os biomas de `biomeList` pela dimensão como o mapa de biomas normal faz |
| `biome`     | quando `single` | nome de bioma               | `minecraft:plains` | Qual é esse bioma                                                                                                                                                          |
| `biomeList` | quando `list`   | lista de nomes de bioma     | nenhum             | Os únicos biomas que `list` usa, em regiões de tamanho e variedade comparáveis às do mapa normal                                                                           |

### O bloco `sky`

*dimensões*

| Chave              | Obrigatória | Valor               | Padrão  | O que faz                                                                                                                                                                                                                                                         |
| ------------------ | ----------- | ------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | não         | booleano            | `true`  | `true`: a luz do dia chega nela. `false`: não chega                                                                                                                                                                                                               |
| `surfaceWorld`     | não         | booleano            | `true`  | Se mapas e bússolas se comportam como no overworld. `true`: comportam. `false`: não se comportam                                                                                                                                                                  |
| `respawn`          | não         | booleano            | `true`  | Se os jogadores renascem aqui. `true`: renascem. `false`: não renascem                                                                                                                                                                                            |
| `respawnDimension` | não         | int                 | nenhum  | Onde renascem no lugar                                                                                                                                                                                                                                            |
| `spawning`         | não         | booleano            | `true`  | `true`: mobs surgem. `false`: não surgem                                                                                                                                                                                                                          |
| `nether`           | não         | booleano            | `false` | `true`: tratada como o nether para portais e tetos. `false`: não é                                                                                                                                                                                                |
| `beds`             | não         | booleano            | `true`  | `true`: as camas funcionam normalmente. `false`: as camas explodem                                                                                                                                                                                                |
| `waterVaporizes`   | não         | booleano            | `false` | `true`: a água colocada evapora: baldes e dispensadores geram vapor em vez de água, gelo quebrado ou derretido não deixa nada, e a lava flui como no Nether. A água que já está no mundo ou gerada pelo terreno permanece. `false`: a água colocada continua água |
| `cloudHeight`      | não         | int                 | `128`   | Onde ficam as nuvens                                                                                                                                                                                                                                              |
| `cloudColor`       | não         | cor hex             | nenhum  | Tonalidade das nuvens                                                                                                                                                                                                                                             |
| `cloudSpeed`       | não         | float               | `1.0`   | Com que velocidade as nuvens se deslocam. `0` as mantém paradas, um valor negativo as inverte                                                                                                                                                                     |
| `cloudLayers`      | não         | lista de objetos    | nenhum  | Várias camadas de nuvens. Veja [Neblina, luz, nuvens e calor](#neblina-luz-nuvens-e-calor)                                                                                                                                                                        |
| `groundLevel`      | não         | int                 | `63`    | Nível do mar, usado para o horizonte e as buscas de spawn                                                                                                                                                                                                         |
| `movementFactor`   | não         | float               | `1.0`   | Razão de distância para o overworld. O nether usa 8                                                                                                                                                                                                               |
| `fogColor`         | não         | cor hex ou `sample` | nenhum  | Tonalidade da neblina ao meio-dia. Escurece à noite como a neblina do vanilla. `sample` mistura o céu com o solo ao redor do jogador                                                                                                                              |
| `showFog`          | não         | booleano            | `false` | `true`: neblina espessa, como no Nether. `false`: sem neblina espessa                                                                                                                                                                                             |
| `fogDensity`       | não         | float, 0 a 1        | `0.0`   | Quão espessa é a neblina. `0` mantém a distância do vanilla, `1` a fecha em 8 blocos                                                                                                                                                                              |
| `fogGroundWeight`  | não         | float, 0 a 1        | `0.5`   | Com `fogColor: sample`, quanto o solo conta em relação ao céu                                                                                                                                                                                                     |
| `skyColor`         | não         | cor hex             | nenhum  | Tonalidade do céu ao meio-dia. Escurece à noite e fica cinza na chuva e na tempestade como o céu do vanilla                                                                                                                                                       |
| `fixedTime`        | não         | int, ticks          | nenhum  | Trava a hora do dia                                                                                                                                                                                                                                               |
| `sunriseColors`    | não         | booleano            | `true`  | Se o nascer e o pôr do sol são tingidos. `true`: são. `false`: não são                                                                                                                                                                                            |
| `ambientLight`     | não         | float, 0 a 1        | `0.0`   | Luz mínima em toda parte                                                                                                                                                                                                                                          |
| `darkness`         | não         | objeto              | nenhum  | Remove o mínimo de luz para que lugares sem iluminação fiquem pretos. Veja [Escuridão total](#escuridão-total)                                                                                                                                                    |
| `nightVisionColor` | não         | cor hex             | nenhum  | Enquanto o jogador tem Visão Noturna, o céu e a névoa assumem esta cor, desaparecendo conforme o efeito acaba. Desenhado só no cliente                                                                                                                            |
| `nightVisionFog`   | não         | booleano            | `true`  | `true`: `nightVisionColor` colore a névoa assim como o céu. `false`: só o céu recebe a cor, e a névoa clareia sob Visão Noturna do mesmo jeito que no vanilla. Desenhado somente no cliente                                                                       |
| `lightSkyColor`    | não         | cor hex             | nenhum  | Tonalidade da luz do dia em blocos e mobs                                                                                                                                                                                                                         |
| `lightBlockColor`  | não         | cor hex             | nenhum  | Tonalidade da luz de tochas e de outras luzes de blocos                                                                                                                                                                                                           |
| `skyFactor`        | não         | float, 0 a 1        | `1.0`   | Quão brilhante a luz do dia parece. Desenhado apenas no cliente, então o spawn de mobs não muda                                                                                                                                                                   |
| `starBrightness`   | não         | float, 0 a 1        | nenhum  | Quão brilhantes são as estrelas                                                                                                                                                                                                                                   |
| `sunBrightness`    | não         | float, 0 a 1        | `1.0`   | Quão brilhante o sol é desenhado                                                                                                                                                                                                                                  |
| `moonBrightness`   | não         | float, 0 a 1        | `1.0`   | Quão brilhante a lua é desenhada e, com `bodies`, todos os corpos que não definem o próprio `brightness`                                                                                                                                                          |
| `heat`             | não         | objeto              | nenhum  | Uma distorção de calor sobre a visão. Veja [Neblina, luz, nuvens e calor](#neblina-luz-nuvens-e-calor)                                                                                                                                                            |
| `renderSky`        | não         | booleano            | `true`  | `true`: o céu, o sol, a lua e as estrelas são desenhados. `false`: nada desenha o céu, o sol, a lua nem as estrelas, restando a cor da neblina                                                                                                                    |
| `renderClouds`     | não         | booleano            | `true`  | `true`: nuvens são desenhadas. `false`: nenhuma nuvem é desenhada                                                                                                                                                                                                 |
| `renderWeather`    | não         | booleano            | `true`  | `true`: chuva e neve são desenhadas. `false`: nenhuma chuva ou neve é desenhada                                                                                                                                                                                   |
| `sun`              | não         | objeto              | nenhum  | O seu próprio sol. Veja [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                           |
| `bodies`           | não         | lista de objetos    | nenhum  | Planetas e luas pendurados no céu. Veja [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                           |
| `stars`            | não         | objeto              | nenhum  | O seu próprio campo de estrelas. Veja [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                             |

### O renderizador do céu

*dimensões*

Definir qualquer um entre `sun`, `moon`, `bodies` ou `stars` troca o céu do vanilla pelo próprio do RDPL, que desenha a mesma cúpula, o mesmo brilho do nascer do sol e o mesmo vazio do vanilla, mas toma o sol, os outros corpos e as estrelas do pacote. Ele é desenhado apenas no cliente, e um servidor dedicado nunca o carrega. `renderSky: false` ainda vence e não desenha nada, e `renderClouds: false` é como se faz um céu sem nuvens.

Sem `bodies`, a lua do vanilla e as suas fases permanecem. Com `bodies`, a lista é tudo o que não for o sol, então uma lista vazia é um céu sem lua.

Um corpo ou o sol pode esperar pela pesquisa. Dê a ele `gate`, o nome de uma [passagem](06-the-world-2.md#passagens), e ele fica fora do céu do jogador até que essa passagem esteja aberta para ele. A passagem não precisa de `dimension`. Uma lista que um ambiente dá substitui a lista da dimensão, passagens e tudo.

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

`roll` gira o sol, a lua ou um corpo em torno do centro da própria imagem, no sentido horário como se vê, e `spin` o mantém girando esses graus por segundo de tempo de jogo, somados a `roll`. A imagem mantém o ângulo em relação à trajetória que percorre. `tilt` afasta o sol ou a lua vanilla da trajetória do sol, para o norte quando positivo, como `bodies[].tilt` faz com um corpo. O anel de um corpo não gira com a imagem, e o sol do céu próprio do AsmodeusCore não é girado. As chaves de `moon` são ignoradas quando `bodies` é definido.

`sun.color` tinge o sol e `sun.auraColor` espalha ao redor dele um brilho suave, uma névoa solar. Ambos se atenuam com a chuva e com `sunBrightness`, como o sol. Funcionam no céu do vanilla de uma [dimensão existente](#dimensões-existentes), no céu do Overworld do AsmodeusCore e em um [corpo do Galacticraft](#corpos-do-galacticraft), além de no céu próprio do RDPL, e uma [janela de tempo](#o-bloco-time) pode alterá-los por parte do dia. Um corpo feito para ser uma estrela recebe o mesmo brilho e as mesmas linhas do sol.

| Chave                  | Obrigatória | Valor                              | Padrão           | O que faz                                                                                                                                                                                                                                                                                                |
| ---------------------- | ----------- | ---------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | não         | caminho de textura                 | o sol do vanilla | A imagem do sol                                                                                                                                                                                                                                                                                          |
| `sun.size`             | não         | float                              | `30`             | Metade da largura do sol a uma distância de 100. `0` o oculta                                                                                                                                                                                                                                            |
| `sun.color`            | não         | cor hex                            | branco           | Tonalidade do sol                                                                                                                                                                                                                                                                                        |
| `sun.gate`             | não         | nome de passagem                   | nenhum           | Oculta o sol de cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem mostra o sol e registra um erro                                                                                                                                                              |
| `sun.auraColor`        | não         | cor hex                            | nenhum           | Cor do brilho ao redor do sol. Sem ela, não há brilho                                                                                                                                                                                                                                                    |
| `sun.auraSize`         | não         | float                              | `1.5`            | Raio do brilho como múltiplo de `sun.size`. `0` o oculta. Sem efeito sem `sun.auraColor`                                                                                                                                                                                                                 |
| `sun.auraHorizon`      | não         | float, graus                       | `0`              | Quando definido, o brilho some conforme a altura do sol: cheio no horizonte e nulo a esse número de graus acima dele. `0` mantém o brilho constante                                                                                                                                                      |
| `sun.lineCount`        | não         | int, 0 a 64                        | `0`              | Quantidade de linhas finas que irradiam do sol, distribuídas por igual a partir do ponto médio de suas bordas. Com `8`, sai uma linha de cada canto e de cada ponto médio de borda. `0` não desenha nenhuma                                                                                              |
| `sun.lineStart`        | não         | float, 0 a 1000                    | `0.25`           | Onde as linhas começam, como múltiplo de `sun.size`, medido até a borda do quadrado. `0.25` é a borda visível da textura do sol vanilla, `1` é a borda completa do quad da textura                                                                                                                       |
| `sun.lineLength`       | não         | float, 0 a 1000                    | `3`              | Até onde cada linha se estende além do início, como múltiplo de `sun.size`. A linha esmaece até sumir no fim. As linhas acompanham a inclinação e a rotação do sol e esmaecem com a chuva, mas não no horizonte, então linhas longas podem subir acima do horizonte enquanto o sol está logo abaixo dele |
| `sun.lineWidth`        | não         | float, 0 a 10                      | `0.02`           | Largura total da linha como fração de `sun.size`                                                                                                                                                                                                                                                         |
| `sun.lineColor`        | não         | cor hex                            | `#40C0C0C0`      | Cor das linhas. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca. O alfa define a intensidade no início da linha                                                                                                                                                                                  |
| `moon.texture`         | não         | caminho de textura                 | a lua do vanilla | A imagem da lua: uma folha com as suas oito fases, quatro na largura e duas na altura, como o `moon_phases.png` do vanilla, a menos que `moon.phases` seja `false`                                                                                                                                       |
| `moon.phases`          | não         | booleano                           | `true`           | `true` lê a imagem da lua como uma folha de oito fases, quatro na largura e duas na altura. `false` desenha a imagem inteira como uma lua a cada noite e move a dimensão para o céu próprio do RDPL                                                                                                      |
| `moon.size`            | não         | float                              | `20`             | Metade da largura da lua a uma distância de 100. `0` a oculta. Com `bodies`, não é usado                                                                                                                                                                                                                 |
| `bodies[].texture`     | sim         | caminho de textura                 |                  | A imagem do corpo                                                                                                                                                                                                                                                                                        |
| `bodies[].size`        | não         | float                              | `20`             | Metade da sua largura a uma distância de 100. A lua do vanilla é `20`                                                                                                                                                                                                                                    |
| `bodies[].angle`       | não         | float, graus                       | `180`            | Quão adiante na trajetória do sol ele fica, atrás do sol. `180` é onde está a lua do vanilla. Com `followsTime` como `false`, é medido a partir do ponto diretamente acima, então `0` é o zênite e `90` o horizonte                                                                                      |
| `bodies[].tilt`        | não         | float, graus                       | `0`              | Quão afastado da trajetória do sol ele fica, para o norte ou o sul. `angle` corre ao longo da trajetória, `tilt` a atravessa                                                                                                                                                                             |
| `bodies[].body`        | não         | nome                               | nenhum           | Um corpo celeste do pacote, pelo nome ou pelo nome do arquivo. Se definir um `ring`, o mesmo anel é desenhado ao redor deste corpo, por trás e pela frente                                                                                                                                               |
| `sun.tilt`             | não         | float, graus                       | `0`              | Quanto o sol fica afastado da trajetória, para o norte ou o sul, como `bodies[].tilt` num corpo                                                                                                                                                                                                          |
| `sun.roll`             | não         | float, graus                       | `0`              | Gira a imagem do sol em torno do próprio centro, no sentido horário                                                                                                                                                                                                                                      |
| `sun.spin`             | não         | float, graus por segundo           | `0`              | Continua girando a imagem, somado a `roll`. Negativo gira ao contrário                                                                                                                                                                                                                                   |
| `sun.flip`             | não         | `horizontal`, `vertical` ou `both` | nenhum           | Espelha a imagem: `horizontal` da esquerda para a direita, `vertical` de cima para baixo, `both` nos dois sentidos. Maiúsculas e minúsculas tanto faz. Qualquer outro valor registra um aviso e a imagem fica sem espelho                                                                                |
| `moon.tilt`            | não         | float, graus                       | `0`              | Quanto a lua vanilla fica afastada da trajetória, como `sun.tilt`. Ignorado com `bodies`                                                                                                                                                                                                                 |
| `moon.roll`            | não         | float, graus                       | `0`              | Gira a imagem da lua em torno do próprio centro, no sentido horário. Ignorado com `bodies`                                                                                                                                                                                                               |
| `moon.spin`            | não         | float, graus por segundo           | `0`              | Continua girando a imagem da lua, como `sun.spin`. Ignorado com `bodies`                                                                                                                                                                                                                                 |
| `moon.flip`            | não         | `horizontal`, `vertical` ou `both` | nenhum           | Espelha a imagem da lua, como `sun.flip`. Com `bodies`, não é usado                                                                                                                                                                                                                                      |
| `bodies[].roll`        | não         | float, graus                       | `0`              | Gira a imagem em torno do próprio centro, no sentido horário. Um anel de `body` fica como está                                                                                                                                                                                                           |
| `bodies[].spin`        | não         | float, graus por segundo           | `0`              | Continua girando a imagem, somado a `roll`. Negativo gira ao contrário                                                                                                                                                                                                                                   |
| `bodies[].flip`        | não         | `horizontal`, `vertical` ou `both` | nenhum           | Espelha a sua imagem, como `sun.flip`. Um anel de `body` fica como está                                                                                                                                                                                                                                  |
| `bodies[].followsTime` | não         | booleano                           | `true`           | `true`: ele gira junto com o sol. `false`: ele fica parado no céu em vez de girar junto com o sol                                                                                                                                                                                                        |
| `bodies[].gate`        | não         | nome de passagem                   | nenhum           | Esconde o corpo de cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem mostra o corpo e registra um erro                                                                                                                                                         |
| `bodies[].brightness`  | não         | float, 0 a 1                       | `moonBrightness` | Quão claro este corpo é desenhado, no lugar de `moonBrightness` e não multiplicado por ele. Se omitido, o corpo usa `moonBrightness`                                                                                                                                                                     |
| `bodies[].auraColor`   | não         | cor hex                            | nenhum           | Cor de um brilho ao redor do corpo, como [`sun.auraColor`](#o-renderizador-do-céu). Sem ele, não há brilho                                                                                                                                                                                               |
| `bodies[].auraSize`    | não         | float                              | `1.5`            | Raio do brilho como múltiplo de `bodies[].size`, como `sun.auraSize`. `0` o oculta. Sem efeito sem `bodies[].auraColor`                                                                                                                                                                                  |
| `bodies[].auraHorizon` | não         | float, graus                       | `0`              | Quando definido, o brilho some conforme a altura do corpo, como `sun.auraHorizon`. `0` mantém o brilho constante                                                                                                                                                                                         |
| `bodies[].lineCount`   | não         | int, 0 a 64                        | `0`              | Quantidade de linhas finas que irradiam do corpo, como `sun.lineCount`. `0` não desenha nenhuma                                                                                                                                                                                                          |
| `bodies[].lineStart`   | não         | float, 0 a 1000                    | `0.25`           | Onde as linhas começam, como múltiplo de `bodies[].size`, como `sun.lineStart`                                                                                                                                                                                                                           |
| `bodies[].lineLength`  | não         | float, 0 a 1000                    | `3`              | Até onde cada linha se estende além do início, como múltiplo de `bodies[].size`, como `sun.lineLength`. A linha esmaece até sumir no fim                                                                                                                                                                 |
| `bodies[].lineWidth`   | não         | float, 0 a 10                      | `0.02`           | Largura total da linha como fração de `bodies[].size`, como `sun.lineWidth`                                                                                                                                                                                                                              |
| `bodies[].lineColor`   | não         | cor hex                            | `#40C0C0C0`      | Cor das linhas, como `sun.lineColor`. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca                                                                                                                                                                                                            |
| `stars.count`          | não         | int                                | `1500`           | Quantas estrelas                                                                                                                                                                                                                                                                                         |
| `stars.size`           | não         | float                              | `0.15`           | A menor estrela; a maior é dois terços maior ainda                                                                                                                                                                                                                                                       |

### Neblina, luz, nuvens e calor

*dimensões*

Essas chaves ficam no bloco `sky` ao lado das mais antigas, que continuam funcionando como antes. Todas são desenhadas apenas no cliente, então um servidor dedicado as ignora e nenhum save muda.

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

`fogColor: "sample"` lê os blocos do topo em um quadrado de 33 por 33 blocos ao redor do jogador uma vez por segundo, ilumina as cores de mapa deles para a hora do dia e as mistura com a cor do céu. A neblina se ajusta suavemente a cada nova amostra. `fogDensity` funciona com uma cor de neblina amostrada, uma definida ou nenhuma. Debaixo d'água, na lava e sob cegueira, a neblina do vanilla permanece.

`lightSkyColor` e `lightBlockColor` tingem o mapa de luz, então todo bloco iluminado e todo mob assume a tonalidade. `skyFactor` escala quão brilhante a luz do dia parece, enquanto o nível de luz que o servidor conta para spawn e plantações continua o mesmo.

Sem `cloudLayers`, `cloudSpeed` muda a velocidade da única camada do vanilla em `cloudHeight`. Com `cloudLayers`, cada entrada é uma camada própria, e `cloudHeight`, `cloudSpeed` e `cloudColor` preenchem o que uma entrada deixa de fora. `renderClouds: false` ainda não desenha nenhuma.

`sunBrightness` e `moonBrightness` esmaecem o sol e a lua além do esmaecimento da chuva do vanilla, no céu do vanilla e no seu próprio do [renderizador do céu](#o-renderizador-do-céu).

`fogDimsSky` permite que uma neblina densa oculte o céu. O sol, a lua, os corpos e as estrelas do [seu próprio céu](#o-renderizador-do-céu), a [skybox e a aurora](#skybox-aurora-e-arco-íris) desvanecem na proporção de `fogDimsSky` vezes a densidade da neblina em vigor, inclusive a de uma [janela de tempo](#o-bloco-time), e a skybox assume a cor da neblina conforme desvanece. O arco-íris não desvanece com ela.

`heat` coloca uma distorção ondulada sobre a visão enquanto o jogador está em um bioma pelo menos tão quente quanto `minTemperature`. Um deserto é 2.0 e planícies são 0.8. A distorção surge e se dissipa ao longo de alguns segundos e fica desligada debaixo d'água. Ela precisa de suporte a shaders da placa de vídeo e fica desligada enquanto outro shader de tela cheia, como a visão de espectador, está ativo.

`mode` define onde a distorção aparece. `screen` distorce uma faixa fixa na parte inferior da tela, para onde quer que o jogador olhe. `world` acompanha o terreno: o que está a menos de `startDistance` blocos continua nítido, a distorção vai aumentando em direção à borda distante da distância de renderização, onde a névoa se fecha, e o céu nunca é afetado, seja o jogador olhando para baixo, para a frente ou para cima.

| Chave                  | Obrigatória | Valor           | Padrão        | O que faz                                                                                              |
| ---------------------- | ----------- | --------------- | ------------- | ------------------------------------------------------------------------------------------------------ |
| `cloudLayers[].height` | não         | float           | `cloudHeight` | Onde a camada fica                                                                                     |
| `cloudLayers[].speed`  | não         | float           | `cloudSpeed`  | Com que velocidade se desloca. `0` a mantém parada, um valor negativo a inverte                        |
| `cloudLayers[].color`  | não         | cor hex         | `cloudColor`  | A sua tonalidade                                                                                       |
| `heat.strength`        | não         | float, 0 a 1    | `0.1`         | Quão forte é a distorção                                                                               |
| `heat.minTemperature`  | não         | float           | `1.5`         | A temperatura de bioma mais baixa que provoca distorção                                                |
| `heat.dayOnly`         | não         | booleano        | `true`        | `true`: a ondulação esmaece com a luz do dia e some à noite. `false`: ela não esmaece com a luz do dia |
| `heat.mode`            | não         | texto           | `screen`      | Onde a distorção aparece, `screen` ou `world`                                                          |
| `heat.startDistance`   | não         | float           | `32`          | No modo `world`, a quantos blocos de distância a distorção começa                                      |
| `fogDimsSky`           | não         | float, de 0 a 1 | `0`           | Quanto a neblina apaga o céu. `0` o deixa como está                                                    |

### Escuridão total

*dimensões*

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

`darkness` remove a luz mínima que o jogo acrescenta em todo lugar, então uma caverna ou um cômodo sem tocha fica preto e só a luz dos blocos e a do céu aparecem. Sem a chave, a dimensão fica como sempre foi. Funciona nas dimensões do próprio RDPL e, por meio de um arquivo para uma [dimensão existente](#dimensões-existentes), no overworld, no Nether, no End e nas dimensões de outros mods; uma dimensão sem esse arquivo mantém a luz de sempre. É desenhada só no cliente, então o nível de luz que o servidor conta para o surgimento de mobs e para as plantações continua o mesmo.

`mode` decide o que acontece com a luz do céu à noite. `full` também a reduz a nada. `block` mantém a luz noturna do céu do vanilla e remove só o mínimo sob a luz dos blocos. `moon` define a luz noturna do céu pela lua: `moonLight` traz cinco valores para 0, 25, 50, 75 e 100% de lua visível, de `0` (preto) a `1` (claro como o dia), então com `0` a lua nova é escuridão total.

No Nether, `darkness` também remove o mínimo de luz próprio dele, que é mais alto, a não ser que o arquivo defina `ambientLight`, que então decide. No End, o brilho uniforme, que clareia tudo um pouco, continua; com `endGlow` em `false`, ele também some. A visão noturna continua iluminando o escuro.

`grayNight`, nos modos `block` e `moon`, desenha em cinza os lugares iluminados pelo céu em vez do leve azul da noite do vanilla; no modo `block`, também os clareia um pouco. No modo `full`, o mesmo cinza aparece enquanto o jogador tem visão noturna. `gamma` trava o ajuste de brilho nesse valor enquanto o jogador está na dimensão, e o controle deslizante das configurações de vídeo o mostra e não se move.

| Chave                | Obrigatória | Valor                    | Padrão                           | O que faz                                                                                                 |
| -------------------- | ----------- | ------------------------ | -------------------------------- | --------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | não         | texto                    | `full`                           | `full`, `block` ou `moon`, como descrito acima                                                            |
| `darkness.moonLight` | não         | lista de 5 floats, 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | No modo `moon`, a luz noturna do céu com 0, 25, 50, 75 e 100% de lua                                      |
| `darkness.grayNight` | não         | booleano                 | `false`                          | `true`: luz noturna do céu cinza nos modos `block` e `moon`. `false`: a luz do céu não fica cinza à noite |
| `darkness.endGlow`   | não         | booleano                 | `true`                           | `true`: no End, mantém o brilho uniforme. `false`: o remove                                               |
| `darkness.gamma`     | não         | float, 0 a 1             | nenhum                           | Trava o ajuste de brilho nesta dimensão                                                                   |

### Neve, fluidos, estrelas e raios

*dimensões*

Estas chaves também ficam no bloco `sky` e também são desenhadas apenas no cliente.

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

`birchTint` multiplica à parte a cor das folhas de bétula. Se faltar, as folhas de bétula usam `foliageTint` como as demais.

`grassTint` multiplica a cor da grama, da grama alta, das samambaias e da cana-de-açúcar, e `foliageTint` a das folhas e das trepadeiras. Com o `tintMode` padrão, a cor própria do bioma continua aparecendo, e as duas chaves funcionam dentro do `sky` de um ambiente, que é como uma estação muda as plantas. Itens na mão e nos menus mantêm suas cores.

`tintMode` define como `grassTint`, `foliageTint` e `birchTint` se combinam com a cor própria da planta. `multiply`, o padrão, as multiplica, então a cor do bioma continua aparecendo. `overlay` mantém o claro e o escuro do bioma, mas puxa a cor na direção do tingimento, e um cinza médio `#808080` a deixa mais ou menos como estava. `absolute` pinta a própria cor do tingimento em todos os biomas, à parte o sombreamento da textura; as folhas de bétula e de abeto, que o vanilla desenha numa cor fixa, também a recebem, então um `birchTint` absoluto dá às folhas de bétula a sua própria cor. Um tingimento que não é informado mantém a cor própria da planta em todos os modos.

`snowColor` tinge as camadas de neve e os blocos de neve no chão. O `snowColor` próprio de um bioma tem prioridade sobre o da dimensão, e as cores se misturam nas bordas entre biomas, como acontece com a grama.

`waterFogColor` e `lavaFogColor` substituem a cor da neblina que a câmera vê debaixo d'água ou dentro da lava. A noite, a profundidade e a visão noturna continuam escurecendo ou clareando essa cor, como fazem com a cor vanilla.

`starColor` tinge as estrelas, no céu vanilla e no seu próprio, do [renderizador do céu](#o-renderizador-do-céu). `starTwinkle` faz as estrelas cintilarem: elas se dividem em oito grupos que escurecem e clareiam cada um no seu ritmo, e o valor diz o quanto escurecem; com `1`, um grupo some por completo no ponto mais baixo.

`lightningColor` tinge os raios.

| Chave            | Obrigatória | Valor                               | Padrão        | O que faz                                                                                                        |
| ---------------- | ----------- | ----------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------- |
| `snowColor`      | não         | cor hex                             | branco        | Tonalidade das camadas e dos blocos de neve                                                                      |
| `waterFogColor`  | não         | cor hex                             | `050533`      | Cor da neblina debaixo d'água                                                                                    |
| `lavaFogColor`   | não         | cor hex                             | `991A00`      | Cor da neblina na lava                                                                                           |
| `starColor`      | não         | cor hex                             | branco        | Tonalidade das estrelas                                                                                          |
| `starTwinkle`    | não         | float, 0 a 1                        | `0.0`         | O quanto as estrelas escurecem ao cintilar. `0` as mantém firmes                                                 |
| `grassTint`      | não         | cor hex                             | branco        | Multiplica a cor da grama, da grama alta, das samambaias e da cana-de-açúcar, conforme `tintMode`                |
| `foliageTint`    | não         | cor hex                             | branco        | Multiplica a cor das folhas e das trepadeiras, conforme `tintMode`                                               |
| `birchTint`      | não         | cor hex                             | `foliageTint` | Multiplica a cor das folhas de bétula, conforme `tintMode`                                                       |
| `tintMode`       | não         | `multiply`, `overlay` ou `absolute` | `multiply`    | Como as três tonalidades da planta se combinam com a cor própria dela: multiplicando, sobrepondo ou substituindo |
| `lightningColor` | não         | cor hex                             | `737380`      | Tonalidade dos raios                                                                                             |

### Skybox, aurora e arco-íris

*dimensões*

Essas chaves também ficam no bloco `sky`, e também são desenhadas só no cliente.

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

`skybox.yaw` gira o skybox no sentido horário visto de cima, `skybox.pitch` o inclina em torno do eixo leste-oeste e `skybox.roll` em torno do eixo norte-sul, e `skybox.spin` o mantém girando em torno do próprio polo, depois de `pitch` e `roll`, em graus por segundo de tempo de jogo; um valor positivo o gira no sentido horário visto de cima, como `yaw`. Com `skybox.followsTime` como `true`, ele gira ao longo do dia junto com as estrelas. `aurora.yaw` gira as cortinas no sentido horário visto de cima. O arco-íris, o brilho do nascer e do pôr do sol e as estrelas não giram.

Uma única imagem envolvendo o céu inteiro no lugar das seis faces:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` pinta suas próprias imagens no céu, atrás do brilho do amanhecer, do sol, da lua e das estrelas. Informe as seis faces de um cubo como caminhos de textura completos, dispostas como o cubo aberto: `up` encosta na borda de cima de `north`, `down` na borda de baixo, `west` fica à esquerda e `east` à direita, com `south` depois de `east`. Ou informe só `panorama`, uma imagem 2:1 que envolve o céu inteiro: a borda esquerda aponta para o norte e ela segue no sentido horário pelo leste, sul e oeste; a linha de cima fica bem no alto e a de baixo bem embaixo. Uma skybox sem uma das faces e sem panorama é deixada de fora, com um erro no log.

`aurora` pendura cortinas luminosas baixas sobre o céu do norte durante a noite. Elas ondulam devagar, surgem quando o sol se põe e somem de dia e na chuva. `color` é a cor na base delas e `topColor` aquela em que se apagam no alto.

`rainbow` mostra um arco-íris do lado oposto ao sol quando a chuva para durante o dia. Ele se apaga nos dois minutos seguintes ao fim da chuva, e uma nova pancada o desfaz.

Skybox, aurora e arco-íris podem, cada um, esperar pela pesquisa, como um [corpo](#o-renderizador-do-céu) pode. Dê a eles `gate`, o nome de uma [passagem](06-the-world-2.md#passagens), e eles só aparecem quando essa passagem estiver aberta para o jogador. Para o arco-íris, escreva um objeto no lugar de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Nenhuma chave vanilla dá a uma dimensão suas próprias imagens de céu, uma aurora ou um arco-íris, então essas chaves funcionam igual em todas as versões.

| Chave                | Obrigatória | Valor                              | Padrão   | O que faz                                                                                                                                                                                                     |
| -------------------- | ----------- | ---------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | não         | caminho de textura                 | nenhum   | Uma face do cubo: `up`, `down`, `north`, `east`, `south` ou `west`. As seis são necessárias                                                                                                                   |
| `skybox.panorama`    | não         | caminho de textura                 | nenhum   | Uma imagem que envolve o céu inteiro, no lugar das faces                                                                                                                                                      |
| `skybox.yaw`         | não         | float, graus                       | `0`      | Gira o skybox no sentido horário visto de cima                                                                                                                                                                |
| `skybox.pitch`       | não         | float, graus                       | `0`      | Inclina o skybox em torno do eixo leste-oeste                                                                                                                                                                 |
| `skybox.roll`        | não         | float, graus                       | `0`      | Inclina o skybox em torno do eixo norte-sul                                                                                                                                                                   |
| `skybox.spin`        | não         | float, graus por segundo           | `0`      | Continua girando o skybox em torno do próprio polo, depois de `pitch` e `roll`                                                                                                                                |
| `skybox.flip`        | não         | `horizontal`, `vertical` ou `both` | nenhum   | Espelha o skybox inteiro do mesmo jeito: `horizontal` da esquerda para a direita, `vertical` de cima para baixo, `both` nos dois sentidos. Qualquer outro valor registra um aviso e o skybox fica sem espelho |
| `skybox.followsTime` | não         | booleano                           | `false`  | `true`: a skybox gira ao longo do dia junto com as estrelas. `false`: ela não gira                                                                                                                            |
| `aurora.color`       | não         | cor hex                            | `40FF90` | Cor na base das cortinas                                                                                                                                                                                      |
| `aurora.topColor`    | não         | cor hex                            | `8040FF` | Cor no alto, onde as cortinas se apagam                                                                                                                                                                       |
| `aurora.yaw`         | não         | float, graus                       | `0`      | Gira as cortinas no sentido horário visto de cima. `0` é o norte                                                                                                                                              |
| `rainbow`            | não         | booleano ou objeto                 | `false`  | `true` ou um objeto: mostra um arco-íris depois da chuva. `false`: nenhum arco-íris                                                                                                                           |
| `skybox.gate`        | não         | nome de passagem                   | nenhum   | Oculta a skybox de cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem a mostra e registra um erro                                                                    |
| `aurora.gate`        | não         | nome de passagem                   | nenhum   | O mesmo para a aurora                                                                                                                                                                                         |
| `rainbow.gate`       | não         | nome de passagem                   | nenhum   | O mesmo para o arco-íris                                                                                                                                                                                      |

### O bloco `physics`

*dimensões*

| Chave          | Obrigatória | Valor             | Padrão          | O que faz                                                                     |
| -------------- | ----------- | ----------------- | --------------- | ----------------------------------------------------------------------------- |
| `gravity`      | não         | float, acima de 0 | `1.0`           | Aceleração de queda aqui, como multiplicador do vanilla. `0.17` é como na lua |
| `fallDamage`   | não         | float, acima de 0 | `1.0`           | Dano de queda aqui, como multiplicador                                        |
| `arrowGravity` | não         | float, acima de 0 | segue `gravity` | Com que rapidez as flechas caem aqui, como multiplicador                      |

São os mesmos multiplicadores de [Física do mundo](11-reference.md#física-do-mundo), definidos na dimensão. Uma linha `dimension=value` de um modelo de mundo para esta dimensão ainda vence; um valor simples de modelo de mundo cobre apenas as dimensões que não definem nada próprio. Em um [corpo do Galacticraft](#corpos-do-galacticraft), o Galacticraft os aplica.

### Dano por escuridão

*dimensões*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Um jogador parado onde a luz está igual ou abaixo de `brightness` leva `damage` a cada `interval` ticks. Jogadores no modo criativo ou espectador ficam de fora, e todos ficam de fora quando o mod Grue está instalado. Aí o Grue caça no escuro; acrescente o id da dimensão à lista de permissões do Grue. `brightness` é a luz em que o jogador está, de 0 a 1: com `ambientLight` em `0`, `0.05` equivale a cerca de nível de luz 2 ou menos. O dano ignora a armadura, e só o servidor o calcula, então os jogadores sem o mod também o sofrem.

| Chave                    | Obrigatória | Valor                            | Padrão | O que faz                                                                                                                                                                   |
| ------------------------ | ----------- | -------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | não         | float, acima de 0                | `2.0`  | Vida tirada por golpe. `2.0` é um coração                                                                                                                                   |
| `darkDamage.interval`    | não         | int, ticks, 1 ou mais            | `100`  | Ticks entre um golpe e outro. `100` são 5 segundos                                                                                                                          |
| `darkDamage.brightness`  | não         | float, de 0 a 1                  | `0.05` | Fere nesta luz ou em uma mais escura                                                                                                                                        |
| `darkDamage.immunity`    | não         | nome de poção                    | nenhum | Um jogador com este efeito não recebe dano de escuridão. Igual ao `immunity` de [exposição](05-creatures-and-hazards-2.md#exposições)                                       |
| `darkDamage.immuneItems` | não         | lista de nomes de item           | nenhum | Um jogador que use ou segure qualquer um destes (slots de armadura, as duas mãos e os slots de Baubles) não recebe dano de escuridão. Um nome também pode ser `#ore` ou `*` |
| `darkDamage.immuneTeams` | não         | lista de nomes de time do placar | nenhum | Membros destes times não recebem dano de escuridão                                                                                                                          |

### Eventos do céu

*dimensões*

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

Uma estrela pode levar luz com `lightBlock`, como em `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: cerca de duas vezes por segundo, enquanto uma estrela caída deste evento está no chão ou caindo na dimensão, esse bloco é posto na célula de ar onde ela está, e é removido assim que a estrela se move ou é pega. Faça de `lightBlock` um bloco invisível com um nível de `light` e sem colisão (`opaque` e `fullCube` false, `lightOpacity` 0, `bounds` pequenos). O jogo só lembra das células iluminadas enquanto está rodando, então depois de reiniciar um bloco de luz que sobrou fica até algo o remover; dê ao bloco um `randomTick` (uma chave de bloco) que o transforme em `minecraft:air` (por exemplo com `chance` `0.5`) para ele sumir sozinho. Um meteoro não precisa dessa chave, pois o `block` que cai pode ser um bloco com nível de `light`.

`afterVisit` troca a chance depois que qualquer jogador esteve na dimensão citada, em qualquer momento desde o começo do mundo: a dimensão é um nome ou id como nas listas `dimensions`, e a `chance` dela aceita as mesmas duas formas da do evento (um número, ou `day` e `night`); se omitida, fica a do evento. Até lá vale a `chance` do próprio evento.

A cada minuto, cada jogador tem uma `chance` de ver uma estrela cadente: um item do tipo `item` aparece a 16 a 48 blocos de distância, `height` blocos acima dele, e cai até o chão com um rastro de partículas, onde qualquer um pode pegá-lo. Estrelas são itens comuns caídos e o rastro são partículas comuns, então jogadores sem o mod também as veem. A rolagem é feita para cada jogador da dimensão, e só enquanto a dimensão (ou o seu [ambiente](#ambientes)) lista o evento. A estrela cadente é um item normal, então é salva com o mundo como qualquer outro drop; depois de um reinício ela continua onde caiu, mas sem rastro.

Um meteoro é um bloco que cai riscando o céu e atinge o chão: ele explode, deixa uma estrutura e pode trazer criaturas consigo. Ele cai a até `radius` blocos do jogador para quem a rolagem foi feita. Se esse ponto estiver fora de terreno carregado, o meteoro espera e atinge na primeira vez em que o ponto for carregado, então meteoros também caem onde ninguém está; `locateAs` torna cada meteoro localizável com `/locate <nome>`, inclusive os que estão esperando. `keepOff` impede que um segundo meteoro caia perto de um recente. Nenhum meteoro cai durante os primeiros `graceDays` dias do mundo. Um meteoro no ar quando o servidor para, ou quando a sua área é descarregada, é salvo com o mundo e continua caindo, com o seu rastro, quando a área é carregada de novo; o que ele faz no impacto é decidido quando é rolado. Meteoros são blocos que caem, partículas, explosões e texto de chat comuns, então jogadores sem o mod também os veem, desde que `block` seja um bloco do vanilla.

| Chave                               | Obrigatório | Valor                                             | Padrão            | O que faz                                                                                                                         |
| ----------------------------------- | ----------- | ------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | sim         | `star`, `meteor`                                  | nenhum            | O tipo do evento. Entradas de outro tipo são ignoradas                                                                            |
| `skyEvents[].item`                  | sim         | id de item                                        | nenhum            | O item que cai. Só estrelas                                                                                                       |
| `skyEvents[].chance`                | não         | float, 0 a 1, ou { "day": float, "night": float } | `0.3`             | Chance por jogador a cada vez. `1` é sempre. A forma com objeto dá uma chance de dia e outra de noite                             |
| `skyEvents[].per`                   | não         | `player_minute`                                   | `player_minute`   | Com que frequência a chance é rolada: uma vez por minuto para cada jogador                                                        |
| `skyEvents[].night`                 | não         | booleano                                          | `false`           | `true` faz o evento acontecer só à noite (chance de dia igual a 0)                                                                |
| `skyEvents[].height`                | não         | `[min, max]`, 1 a 256                             | `[32, 64]`        | Blocos acima do jogador onde aparece uma estrela, ou acima do chão onde aparece um meteoro                                        |
| `skyEvents[].sound`                 | não         | id de som                                         | nenhum            | Som tocado perto do jogador quando uma estrela cai, ou onde um meteoro atinge                                                     |
| `skyEvents[].trail`                 | não         | nome de partícula                                 | nenhum            | Partícula deixada ao longo da queda, como `fireworksSpark`                                                                        |
| `skyEvents[].lightBlock`            | não         | id de bloco                                       | nenhum            | Só estrelas. Um bloco posto, para dar luz, na célula de ar onde uma estrela está ou cai, e removido quando ela se move ou some    |
| `skyEvents[].afterVisit.dimension`  | não         | nome ou id de dimensão                            | nenhum            | Depois que qualquer jogador visitou esta dimensão, `afterVisit.chance` substitui `chance`. Obrigatório quando `afterVisit` é dado |
| `skyEvents[].afterVisit.chance`     | não         | float, 0 a 1, ou { "day": float, "night": float } | a do evento       | A chance usada depois da visita. `night` em `true` no evento continua zerando o valor do dia                                      |
| `skyEvents[].graceDays`             | não         | número inteiro, 0 ou mais                         | `0`               | Só meteoros. Dias no início do mundo em que nenhum meteoro cai                                                                    |
| `skyEvents[].radius`                | não         | número inteiro, 0 a 100000                        | `128`             | Só meteoros. Blocos a partir do jogador onde o meteoro pode cair                                                                  |
| `skyEvents[].block`                 | não         | id de bloco                                       | `minecraft:magma` | Só meteoros. O bloco que cai                                                                                                      |
| `skyEvents[].keepOff.chunks`        | não         | número inteiro                                    | `0`               | Só meteoros. Nenhum outro meteoro cai a até esta quantidade de chunks deste. `0` desliga                                          |
| `skyEvents[].keepOff.ticks`         | não         | número inteiro                                    | `0`               | Só meteoros. Por quanto tempo `keepOff.chunks` vale, em ticks                                                                     |
| `skyEvents[].structures`            | não         | array de objetos                                  | nenhum            | Só meteoros. Estruturas deixadas no impacto, uma escolhida por peso, centralizada no ponto de impacto                             |
| `skyEvents[].structures[].template` | sim         | id de template de estrutura                       | nenhum            | A estrutura                                                                                                                       |
| `skyEvents[].structures[].weight`   | não         | número inteiro, 1 ou mais                         | `1`               | Quão provável é ser escolhida                                                                                                     |
| `skyEvents[].explosion`             | não         | float, 0 a 16                                     | `0`               | Só meteoros. Força da explosão no impacto (TNT é 4). `0` não tem explosão                                                         |
| `skyEvents[].summons`               | não         | array de objetos                                  | nenhum            | Só meteoros. Criaturas que aparecem no impacto                                                                                    |
| `skyEvents[].summons[].entity`      | sim         | id de entidade                                    | nenhum            | A criatura                                                                                                                        |
| `skyEvents[].summons[].min`         | não         | número inteiro, 0 a 64                            | `1`               | O menor número que aparece                                                                                                        |
| `skyEvents[].summons[].max`         | não         | número inteiro, 0 a 64                            | `min`             | O maior número que aparece                                                                                                        |
| `skyEvents[].message`               | não         | texto                                             | nenhum            | Só meteoros. Linha de chat enviada a todos os jogadores da dimensão no impacto                                                    |
| `skyEvents[].locateAs`              | não         | nome                                              | nenhum            | Só meteoros. Nome sob o qual `/locate` encontra o meteoro                                                                         |

### O bloco `time`

*dimensões*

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

`windows` altera algumas chaves de `sky` e `weather` por parte de cada dia: aqui, neblina à noite, uma neblina mais leve e um sol vermelho e enevoado perto do amanhecer, e chuva só à noite. `from` e `to` são horas do dia na escala usual de 24000 ticks, em que 0 é o nascer do sol, 6000 o meio-dia, 12000 o pôr do sol e 18000 a meia-noite, e se esticam com `dayLength`, então 13000 é sempre logo depois do pôr do sol. Uma janela cujo `from` é maior que o `to` atravessa a meia-noite. Onde as janelas se sobrepõem, vale a primeira da lista. Com `fixedTime` a hora do dia nunca se move, então uma janela sempre vale ou nunca vale.

As mudanças de neblina e de sol se misturam em um ou dois segundos quando uma janela começa e termina. Fora de todas as janelas, valem as chaves da própria dimensão.

| Chave                             | Obrigatória | Valor               | Padrão        | O que faz                                                                                                                                |
| --------------------------------- | ----------- | ------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | não         | int, ticks          | `24000`       | Quanto dura um dia e uma noite aqui. A fase da lua ainda gira uma vez a cada 24000 ticks                                                 |
| `windows[].from`                  | sim         | int, 0 a 24000      |               | Hora do dia em que a janela começa                                                                                                       |
| `windows[].to`                    | sim         | int, 0 a 24000      |               | Hora do dia em que ela termina                                                                                                           |
| `windows[].sky.fogDensity`        | não         | float, 0 a 1        | a da dimensão | [`fogDensity`](#o-bloco-sky) durante a janela                                                                                            |
| `windows[].sky.fogColor`          | não         | cor hex ou `sample` | a da dimensão | [`fogColor`](#o-bloco-sky) durante a janela                                                                                              |
| `windows[].sky.sun.color`         | não         | cor hex             | a da dimensão | [`sun.color`](#o-renderizador-do-céu) durante a janela                                                                                   |
| `windows[].sky.sun.auraColor`     | não         | cor hex             | a da dimensão | [`sun.auraColor`](#o-renderizador-do-céu) durante a janela                                                                               |
| `windows[].weather.precipitation` | não         | `false`             | o da dimensão | `false`: a chuva e as tempestades se dissipam e não voltam enquanto durar a janela                                                       |
| `windows[].weather.alwaysRain`    | não         | booleano            | a da dimensão | `true`: [`alwaysRain`](#o-bloco-weather) é `true` durante a janela. `false`: [`alwaysRain`](#o-bloco-weather) é `false` durante a janela |

Qualquer outra chave em uma janela é ignorada com um erro no log, assim como `precipitation: true` ou `alwaysRain: true` em uma dimensão cujo `precipitation` é `false`.

### O bloco `weather`

*dimensões*

| Chave                   | Obrigatória | Valor                   | Padrão                   | O que faz                                                                                                                                                                                                                                   |
| ----------------------- | ----------- | ----------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | não         | booleano                | `true`                   | `true`: o clima segue o ciclo. `false`: nunca chove, neva nem há tempestade aqui                                                                                                                                                            |
| `lightning`             | não         | booleano                | `true`                   | `true`: chuva e tempestades vêm com raios. `false`: chuva e tempestades vêm sem raios                                                                                                                                                       |
| `snow`                  | não         | booleano                | `true`                   | `true`: a neve se acumula. `false`: a neve nunca se acumula                                                                                                                                                                                 |
| `freeze`                | não         | booleano                | `true`                   | `true`: a água congela em lugares frios. `false`: a água nunca congela                                                                                                                                                                      |
| `alwaysRain`            | não         | booleano                | `false`                  | `true`: chove aqui o tempo todo, sem períodos de céu limpo, à frente de qualquer `cycle`. `false`: o `cycle` define o clima como de costume. Não é usado quando `precipitation` é `false`                                                   |
| `cycle.rainTicks`       | não         | int ou `[min, max]`     | `[1000, 4600]`           | Quanto dura um aguaceiro                                                                                                                                                                                                                    |
| `cycle.clearTicks`      | não         | int ou `[min, max]`     | `[1000, 3000]`           | Quanto dura o período seco entre aguaceiros                                                                                                                                                                                                 |
| `cycle.maxStrength`     | não         | float, acima de 0 até 1 | `0.6`                    | O máximo de intensidade que um aguaceiro alcança. Cada aguaceiro varia entre um quarto disso e o valor inteiro. Durante uma tempestade com trovões, a chuva ignora este valor e chega à força total                                         |
| `cycle.thunderTicks`    | não         | int ou `[min, max]`     | nenhum                   | Quanto dura uma tempestade com trovões. Sem ele, o ciclo nunca tem tempestade                                                                                                                                                               |
| `cycle.calmTicks`       | não         | int ou `[min, max]`     | `[12000, 180000]`        | Quanto dura a calmaria entre tempestades                                                                                                                                                                                                    |
| `cycle.thunderStrength` | não         | float, acima de 0 até 1 | `1`                      | Quão escura fica uma tempestade. Raios só caem acima de `0.9`                                                                                                                                                                               |
| `rain.particle`         | não         | nome de partícula       | `droplet`                | O que espirra onde a chuva cai                                                                                                                                                                                                              |
| `rain.sound`            | não         | nome de som             | `minecraft:weather.rain` | O som da chuva                                                                                                                                                                                                                              |
| `rain.volume`           | não         | float                   | `0.2`                    | O seu volume, reduzido à metade quando a chuva cai acima de você                                                                                                                                                                            |
| `rain.interval`         | não         | int                     | `3`                      | Quão raramente o som toca; maior é mais esparso, `0` o toca a cada oportunidade                                                                                                                                                             |
| `rain.color`            | não         | cor hex                 | `#FFFFFF`                | Tonalidade da chuva que cai                                                                                                                                                                                                                 |
| `rain.snowColor`        | não         | cor hex                 | `#FFFFFF`                | Tonalidade da neve que cai                                                                                                                                                                                                                  |
| `rain.colorMode`        | não         | `multiply` ou `solid`   | `multiply`               | Como `rain.color` se combina com a textura da chuva: `multiply` tinge os riscos cinza-azulados, então cores vivas saem escuras; `solid` desenha os riscos em `rain.color`, mantendo forma e transparência; a luz da noite ainda os escurece |
| `rain.angle`            | não         | float, 0 a 180          | `0`                      | Graus a partir da vertical para baixo: `90` sopra de lado, `180` sobe reto para cima. É desenhada inclinada no máximo 75 graus                                                                                                              |
| `rain.heading`          | não         | float, graus            | `0`                      | Para onde sopra: `0` sul, `90` oeste, `180` norte, `270` leste                                                                                                                                                                              |
| `rain.splashColor`      | não         | cor hex                 | sem tonalidade           | Tonalidade dos respingos onde a chuva cai. Sem ela, ficam sem tonalidade                                                                                                                                                                    |
| `rain.splashUpward`     | não         | booleano                | `false`                  | `true`: a chuva que sobe (`angle` acima de `90`) continua respingando no chão e tocando o seu som. `false`: a chuva que sobe não respinga nem toca o seu som                                                                                |
| `wind.gust`             | não         | float, 0 a 90           | `15`                     | Graus que uma rajada soma a `angle` no auge, sem nunca passar da horizontal                                                                                                                                                                 |
| `wind.every`            | não         | int ou `[min, max]`     | `[200, 600]`             | Ticks de uma rajada até a seguinte                                                                                                                                                                                                          |
| `wind.swing`            | não         | float, 0 a 180          | `30`                     | Graus que uma rajada desvia `heading` para um dos lados                                                                                                                                                                                     |

Um bloco `wind` deixa a chuva com rajadas. De vez em quando, uma rajada a inclina até `gust` graus a mais e desvia sua direção até `swing` graus para um lado; ela cresce e se desfaz em até quatro segundos, e as rajadas vêm a cada `every` ticks. A chuva e a neve se inclinam junto, e as partículas de ambiente da dimensão derivam para onde a chuva se inclina, com ou sem rajadas. Um bloco `wind` sem bloco `rain` dá à chuva os valores padrão.

As outras dimensões compartilham a chuva do overworld. Um `cycle` dá a esta um clima próprio: aguaceiros vêm e vão nos tempos acima, seja o que for que o overworld esteja fazendo. Com `thunderTicks` ela também tem tempestades, em tempos próprios; uma tempestade que encontra um aguaceiro leva o aguaceiro à força total, escurece o céu e, com `lightning` como `true`, traz raios. `weatherCeiling` em um [modelo de mundo](#modelos-de-mundo) ainda limita a altura que a chuva alcança. Uma [janela de tempo](#o-bloco-time) com `precipitation: false` deixa a chuva para o resto do dia: um temporal que já está caindo se dissipa em poucos segundos e o clima espera a janela terminar; uma com `alwaysRain` faz chover a cântaros na sua parte do dia.

Um bloco `rain` muda o aspecto e o som da chuva e da neve aqui, com ou sem um `cycle`; sem um, elas têm o aspecto e o som do vanilla. Funciona do mesmo modo em um planeta ou lua do Galacticraft.

### O bloco `ambience`

*dimensões*

| Chave            | Obrigatória | Valor               | Padrão           | O que faz                                                                                                                                                                                                                |
| ---------------- | ----------- | ------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `music`          | não         | nome de som         | nenhum           | Música tocada aqui no lugar das faixas de sempre, no criativo também. Ao chegar, a faixa atual é cortada                                                                                                                 |
| `musicDelay`     | não         | int ou `[min, max]` | `[12000, 24000]` | Ticks de silêncio entre duas faixas                                                                                                                                                                                      |
| `loopSound`      | não         | nome de som         | nenhum           | Um som que toca em loop enquanto você está aqui, subindo ao chegar e sumindo ao sair                                                                                                                                     |
| `ambientSound`   | não         | nome de som         | nenhum           | Um som tocado de vez em quando, como os biomas modernos adicionam os seus. Enviado pelo servidor só a esse jogador                                                                                                       |
| `soundChance`    | não         | 0.0 a 1.0           | `0.0111`         | A chance por tick de `ambientSound` tocar                                                                                                                                                                                |
| `particle`       | não         | nome de partícula   | nenhum           | Uma partícula flutuando no ar ao seu redor, um dos nomes de partícula do jogo, como `depthsuspend`, `townaura`, `reddust` ou `mobSpellAmbient`                                                                           |
| `particleChance` | não         | 0.0 a 1.0           | `0.00625`        | Sua densidade, contada como nos biomas modernos: a cada tick cerca de 667 pontos num raio de 16 blocos e outros 667 num raio de 32 são tentados, e cada um que não é um bloco inteiro mostra a partícula com esta chance |
| `particleColor`  | não         | cor hex             | nenhum           | A cor de uma partícula que aceita uma: `reddust`, `mobSpell` e `mobSpellAmbient`                                                                                                                                         |

Um bloco `ambience` dá à dimensão música, sons e partículas flutuantes próprios, como um bioma moderno tem. A opção de vídeo “Partículas” reduz as partículas como faz com as do vanilla, e os sons de caverna do jogo continuam tocando.

### Ambientes

*dimensões*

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

`environments` dá à dimensão outras aparências para trocar enquanto o jogo roda. Cada uma é um conjunto de chaves `sky` e `ambience` sobreposto às da dimensão: uma chave que ela deixa de fora mantém o valor da dimensão, um objeto como `sun` ou `aurora` se mescla com o da dimensão, e uma lista como `cloudLayers` ou `bodies` substitui a da dimensão. Definir `sun`, `moon`, `bodies` ou `stars` traz o [renderizador do céu](#o-renderizador-do-céu), e `renderSky`, `renderClouds` e `renderWeather` ligam e desligam os do vanilla. Um ambiente também pode dar [`windows` de tempo](#o-bloco-time), que vêm antes dos da dimensão onde se sobrepõem. Ele não pode mudar `dayLength` ali: um `time.dayLength` em um ambiente é ignorado com um erro no log, e `rules.dayLength`, abaixo, é a chave para isso.

`/rdplserver environment <dimension> <name>` passa a dimensão para um ambiente, e `default` devolve a aparência própria dela; `/rdplserver environment` lista cada dimensão que tem ambientes e o que cada uma está usando. O comando precisa do nível de permissão 2, então uma função pode executá-lo: o `runs` de uma [regra de carta](08-game-modes.md#cartas), um turno ou uma rodada de pontuação, uma invasão ou um bloco de comando podem mudar o céu assim, numa hora do dia, num dia, depois de um tempo de jogo ou em qualquer outro gatilho. A dimensão é o número do seu `id`. O ambiente em uso é salvo com o mundo, então um reinício o mantém, e o servidor o envia a cada jogador ao entrar e a todos quando ele muda. As [janelas de horário](#o-bloco-time) continuam valendo por cima.

Um ambiente com `layered` em `true` não substitui o ambiente da dimensão inteira em uso, como uma estação: ele é ligado ao lado, como um com `biomes`, e cobre a dimensão inteira ou os `biomes` dele. As chaves que ele omite vêm do ambiente abaixo, então uma lua de sangue que dá só um `skyColor` mantém o tom da estação, e uma que dá só `crops` mantém os `saplings` da estação. `fade` é o número de ticks em que a densidade da neblina, a cor da neblina e a cor do sol entram aos poucos quando o ambiente liga e saem quando ele desliga; o padrão `0` muda tudo de uma vez.

Um ambiente com `biomes` vale só nesses biomas. `/rdplserver environment <dimension> <name>` o liga junto com o que a dimensão inteira usa, e `/rdplserver environment <dimension> <name> off` o desliga de novo; `off` no ambiente da dimensão inteira devolve a aparência própria dela. Vários podem estar ligados ao mesmo tempo, e onde os biomas deles se sobrepõem vence o último ligado. Um jogador que está em um desses biomas o vê, e no resto a dimensão fica como antes. Cada ambiente em uso é listado, salvo e enviado do mesmo jeito.

Um ambiente também pode informar `structures`, ao lado de `biomes` ou no lugar dele, com as mesmas entradas do `structures` de uma [regra de card](08-game-modes.md#cartas): `Village`, `Temple` e as outras estruturas do jogo, um nome de estrutura próprio de um pack, ou `plot:<id>` para um lote de vila de um pack. Ele então cobre só os lugares dentro de uma dessas estruturas, e com `biomes` e `structures` juntos, só os lugares que atendem aos dois. A resposta para um bloco é calculada uma vez e mantida até que as vilas do mundo mudem ou o servidor reinicie. Só as chaves do servidor (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` e `raids`) seguem `structures`; `sky` e `ambience` de um ambiente assim não são mostrados por lugar, já que o cliente não conhece as estruturas.

Um ambiente também pode ter um bloco `spawning`, que muda o surgimento natural na dimensão enquanto o ambiente estiver ligado. As chaves de taxa e de limite têm os nomes e os significados de [Spawn](09-control-2.md#spawn) e substituem os valores do mundo e dos biomas. `weights` ajusta a frequência com que um mob citado é escolhido: `10` o torna dez vezes mais provável e `0` o impede de aparecer sozinho. Com `biomes`, o bloco vale só ali, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Um limite conta o tipo de mob na dimensão inteira, como o vanilla faz, mas segura os novos surgimentos só onde o bloco vale. Uma chave que o bloco omite mantém o valor de sempre. Desligar o ambiente encerra tudo isso na hora: os mobs que já surgiram ficam. As taxas valem onde quer que valham as taxas de surgimento do mundo, inclusive para mobs de spawners; os limites e os pesos afetam só o surgimento natural, e ovos e comandos nunca são afetados.

Um ambiente também pode ter um bloco `growth`, que acelera ou desacelera o crescimento na dimensão enquanto o ambiente estiver ligado. `crops` abrange plantações, caules, cacau, verruga do Nether, cana-de-açúcar, cactos, flores de chorus e qualquer planta de mod que cresça pelo evento de plantações do Forge; `saplings` abrange mudas que crescem até virar árvores; `animals` define a rapidez com que filhotes crescem; `breeding` define em quanto tempo animais que acabaram de procriar podem procriar de novo, e com `0` os animais alimentados deixam de ter filhotes. Cada uma é um multiplicador de `0` a `100`: `1` é a velocidade de sempre, `0.5` a metade, `2` o dobro e `0` a interrompe. Acima de 1, uma planta ganha chances extras de crescimento cada vez que o jogo a escolhe para crescer, então luz, solo e água continuam valendo. Farinha de osso, alimentação e comandos nunca são afetados. Com `biomes`, o bloco vale só ali, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Uma chave que o bloco omite mantém a velocidade de sempre. Desligar o ambiente restaura a velocidade de sempre na hora; o que já cresceu fica.

Dentro de `growth`, `byBlock` define a velocidade de um bloco de plantação ou de muda, ou de um grupo, no lugar do valor de `crops` ou `saplings`: um id de bloco como `minecraft:wheat`, ou `#nome` para um nome do dicionário de minérios (ore dictionary) como `#treeSapling`, com um número de `0` a `100`. Um id de bloco vence um `#nome`, e quando dois `#nome` combinam, vence o que foi escrito primeiro. Um `#nome` só é procurado na primeira vez que é preciso e vale para os blocos dos itens dessa entrada do dicionário; o nome de uma semente, como `#cropWheat`, alcança a plantação que ela planta. `tooltip` mostra a velocidade em uma semente, uma muda ou o item de uma plantação: `here` dá a do ambiente em que quem segura o item está, `year` acrescenta uma linha para cada estação da dimensão, e `off`, o padrão, não mostra nada. `waiver` aumenta a velocidade das plantas que têm um bloco da lista acima delas, como vidro sobre uma plantação de inverno: enquanto um dos `blocks` estiver a `within` blocos ou menos logo acima da planta, ela cresce a `scale` em vez da velocidade do ambiente, para os `kinds` indicados. Com `clear` como `true`, nenhum bloco entre a planta e o bloco da lista pode ser totalmente opaco, então um teto de lajes de pedra no meio encerra a exceção. Animais e reprodução nunca usam `byBlock` nem `waiver`.

`water` faz as plantas que ele cobre precisarem de um fluido da lista por perto. Sem `blocks`, ele cobre todos os blocos de plantação e de caule, inclusive as plantações de pacote, e todos os blocos de muda, inclusive as mudas de pacote; cacto, cana-de-açúcar, verruga do Nether, coro, cacau e as plantas de outros mods só são cobertos quando `blocks` os nomeia, e `except` tira blocos de novo. Uma planta conta como irrigada quando um bloco de um dos `fluids` está a `within` blocos ou menos na horizontal e a `height` camadas acima ou abaixo dela, encontrado pelo nome de fluido do Forge, então `mymod:molten` procura o fluido `molten`; água correndo conta como a sua fonte, e `flowing: false` conta só blocos de fonte. `shape` é `box` ou `diamond`. Enquanto não houver água, a velocidade da planta, dada pelo ambiente, por `byBlock` ou por `waiver`, é multiplicada por `scale`: `0`, o padrão, faz a planta parar de crescer, e `0.25` faz crescer a um quarto. `farmland` conta a terra agrícola hidratada sob a planta como água, e `rain` conta a chuva que cai sobre a planta; com `waiver` como `true`, uma planta coberta pelo `waiver` do próprio ambiente não precisa de água. Com `bonemeal` como `true`, a farinha de ossos numa planta coberta sem água é recusada e não é gasta. Com `breaks` como `true`, uma planta coberta sem água se solta e larga o seu saque na próxima vez que o jogo a escolher para crescer, em vez de apenas parar de crescer. Plantas em chunks que não estão carregados nunca são afetadas. A RDPL nunca deixa as plantações vanilla encharcadas, então uma planta dentro d'água não conta como chave. As mudas do Dynamic Trees crescem pelo código delas, então `water` nunca muda o crescimento delas nem as quebra; uma listada em `blocks` só é afetada por `bonemeal`. Com `tooltip` como `true`, a semente ou a muda na mão mostra se há água onde quem a segura está.

Dentro de `growth`, `sneak` faz o agachar do jogador fazer crescer as plantas ao redor dele. Cada vez que um jogador começa a agachar no chão, cada planta a até `radius` blocos para os lados e até `height` blocos para cima ou para baixo tem `chance` de crescer, até `most` plantas, das mais próximas para as mais distantes. Com `mode` `bonemeal`, a planta cresce como se tivesse recebido farinha de ossos, independentemente da luz; com `tick`, ela recebe `ticks` ticks aleatórios (um por padrão), que ainda seguem a luz e as outras regras de crescimento e costumam movê-la menos. Com `mode` `auto`, uma planta que aceita farinha de ossos cresce assim, e qualquer outra planta que recebe ticks aleatórios (cana-de-açúcar, cacto, um caule maduro) recebe `ticks` ticks aleatórios, até 16, que também é quantos ticks aleatórios o modo `tick` dá. Sem `blocks`, as plantas são plantações, caules, cacau, verruga do nether e mudas (mudas do Dynamic Trees incluídas); `blocks` substitui isso por uma lista de ids de bloco ou `#nome` (um nome do dicionário de minérios, como `#treeSapling`), e `except` lista blocos que nunca crescem, mesmo quando `blocks` ou o padrão os incluiriam. Uma planta cuja velocidade de crescimento neste ambiente é `0`, por `crops`, `saplings`, `byBlock` ou um `waiver`, não cresce com o agachar; outras velocidades não mudam isso. `hunger` faz cada agachar que fez algo crescer custar essa quantidade de pontos de comida, tirados direto do nível de comida; um agachar é ignorado enquanto o nível de comida do jogador estiver abaixo disso, e jogadores no criativo não pagam nada. `cooldown` é o menor número de ticks entre dois agachares de um mesmo jogador que contam, então segurar a tecla ou apertá-la rápido não faz crescer nada a mais. `particles` mostra a faísca de farinha de ossos em cada planta que cresceu, `sound` adiciona um som de grama (1.12.2 não tem som de farinha de ossos), e `gameModes` limita quais modos de jogo contam; espectadores nunca contam. `items` faz um agachar contar só enquanto o jogador segura um item correspondente em qualquer mão, `equipment` só enquanto cada slot listado tiver um item correspondente, e `enchantment` também exige que cada um desses itens tenha esse encantamento; `damage` tira essa durabilidade de cada um desses itens para cada planta que cresceu, e os itens de um jogador no criativo não perdem nada. `grass` permite que um jogador com um bloco de grama na mão secundária transforme a terra na área em grama, com `chance`. `toggle` permite que cada jogador ligue e desligue o efeito para si com `/rdplserver sneak off` e `/rdplserver sneak on` (sem palavra nenhuma não muda nada); a escolha fica guardada, e o comando só informa que está desligado onde `toggle` não é `true`. `radius` pode chegar a 16, e uma caixa maior custa mais, então `most` ainda limita as plantas que crescem por agachar. Só funciona em um servidor ou em um servidor integrado, e um jogador falso (uma máquina agindo como jogador) nunca conta.

Um ambiente também pode ter um bloco `mobs`, que muda os mobs da dimensão enquanto o ambiente está ligado, por exemplo para um evento como uma lua de sangue. `entities` nomeia os mobs que ele muda, por id ou por tipo com `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`, e cobre todos os monstros quando fica de fora. `except` nomeia mobs que o bloco deixa em paz, na mesma forma, e só um mob que `entities` cobre é afetado por ele. `fireImmune` com `true` impede que os mobs peguem fogo, por luz solar, fogo ou lava, enquanto o ambiente estiver ligado. `mobs` também pode ser uma lista desses objetos, cada um com o seu próprio `entities`; um mob pega o primeiro objeto da lista que o cobre. `health`, `damage` e `speed` multiplicam a vida máxima do mob, o dano do seu ataque corpo a corpo e a sua velocidade de caminhada; a vida atual do mob acompanha o máximo. `equipment` dá a cada mob um item em um espaço que ele tenha vazio, com a chance de ele soltar o item ao morrer. O ambiente que um mob recebe é decidido onde ele está quando aparece ou é carregado, e de novo para cada mob carregado sempre que um ambiente é trocado, com `biomes` e sobreposições valendo como no céu. Um mob mantém a mudança enquanto esse ambiente continuar ligado, inclusive depois de reiniciar. Quando o ambiente é desligado, a vida, o dano e a velocidade voltam ao normal, e o equipamento que o ambiente deu some se o mob ainda o tiver. `effects` dá a cada mob efeitos de poção enquanto o ambiente estiver ligado, cada um com um `potion` (id) e um `amplifier` (0 é o nível I), sem partículas; um mob que já tem aquela poção mantém a sua, e mobs mortos-vivos não recebem regeneração nem veneno. Eles somem quando o ambiente é desligado. `effectPool` funciona como `effects`, mas cada mob recebe no máximo um efeito, escolhido ao acaso do pool, e a sua `chance` decide se o mob recebe algum. Com `vanish` como `true`, os mobs somem sem drops quando o ambiente é desligado, ou quando um mob é carregado depois de o ambiente ter terminado, como um despawn faria: um mob que nunca faz despawn, como um com nome dado por etiqueta ou um que pegou um item, fica e volta ao normal. `targets` lista ids de entidade que os mobs caçam enquanto o ambiente estiver ligado, incluindo `minecraft:player`, então um lobo com `"targets": ["minecraft:player"]` passa a atacar jogadores com olhos vermelhos. Só um mob que anda e tem um ataque próprio, como um lobo, aranha ou zumbi, age sobre isso, e um mob domesticado nunca age. Quando o ambiente é desligado, o mob desiste da caçada, e um lobo se acalma. Flechas, bolas de fogo e explosões mantêm o seu dano, e os jogadores nunca são alterados.

Um ambiente também pode levar um bloco `loot`, que troca uma tabela de saque por outra enquanto o ambiente está ativo: o que os mobs soltam, a pesca, as recompensas de avanços e os baús e carrinhos com baú que um mundo gera. Um baú é preenchido na primeira vez que é aberto, então o ambiente ativo nesse momento decide o que há nele. Uma tabela ligada a `minecraft:empty` não solta nada. Um bloco `trades` lista trocas na forma de [Trocas](04-crafting-loot-and-trade.md#trocas); um aldeão cuja profissão ele nomeia oferece essas trocas, até o nível dele, no lugar das próprias enquanto o ambiente está ativo, e recebe as próprias de volta quando é desativado. Cada aldeão guarda as duas: trocas feitas, ofertas esgotadas e reposições continuam de onde estavam quando o ambiente volta, mesmo após reiniciar. É preciso dar trocas de nível 1 para cada profissão listada, senão um aldeão novo dessa profissão não tem nada a oferecer. Comerciantes ambulantes nunca são alterados. Com `biomes` e sobreposições, como no céu.

Um ambiente também pode ter um bloco `rules`, que muda como o mundo funciona enquanto ele está ligado. `dayLength` estica o dia como faz [`time.dayLength`](#o-bloco-time); `weather` mantém o clima em `clear`, `rain` ou `thunder`; e `weatherSpeed` faz o clima da dimensão ir e vir mais rápido ou mais devagar, com `0` mantendo-o como está. `thunderSpeed` faz o mesmo só para a calmaria entre as tempestades, então `2` traz tempestades cerca de duas vezes mais vezes e `0` não deixa nenhuma começar, enquanto uma tempestade já em curso segue o seu curso. Coloque-o no ambiente de cada estação para dar a cada estação o seu próprio trovão: um ambiente de estação que cobre a dimensão inteira o define para essa estação, enquanto um limitado por `biomes` não pode tê-lo; sem um `weather.cycle`, ele acelera o clima do overworld, que as outras dimensões compartilham. `difficulty` substitui aqui a dificuldade do mundo, antes de `worldDifficulty`, e `localDifficulty` define a dificuldade local, de `0` a `6.75`, que decide com que frequência os mobs nascem com armadura ou pegam itens. `daylight` escala quão brilhante o servidor considera o sol, de `0` a `1`: com `0` o servidor trata o dia como noite, então os mortos-vivos param de queimar, os monstros nascem na superfície, camas podem ser usadas e os sensores de luz do dia caem para a saída noturna. Com `sleep` como `false` ninguém consegue dormir, e quem está dormindo acorda; `wakeAt` define a hora do dia em que uma noite de sono termina, e só move o relógio no overworld, como o pulo do vanilla. Coloque `sleep` como `false` no mesmo `rules` para manter as camas fechadas. O céu que os jogadores veem não muda; escureça-o com as chaves `sky` do ambiente. `sleep`, `localDifficulty` e `snow` seguem `biomes` e as sobreposições, como no céu; as outras chaves cobrem a dimensão inteira, então um ambiente com `biomes` que informe uma delas é registrado no log e a chave é ignorada. Um `weather` de `rain` ou `thunder` numa dimensão cujo `precipitation` seja `false` também é registrado no log e ignorado. Desligar o ambiente restaura tudo de uma vez; o clima volta aos poucos em alguns segundos.

Dentro de `rules`, `snow` decide onde a neve se acumula e onde a água congela enquanto o ambiente está ligado. `place` e `freeze` aceitam cada um um de quatro valores. `default` mantém o `weather.snow` ou o `weather.freeze` da dimensão e o teste de bioma frio do vanilla. `biome` mantém o teste de bioma frio, mas ignora um `false` no bloco `weather` da dimensão. `any` deixa qualquer bioma receber neve ou gelo, por mais quente que seja, e também ignora esse `false`. `never` impede. `chill` baixa a temperatura de todos os biomas, para neve e gelo, em tanto quanto informado, depois que a altura já a baixou como no vanilla; assim um bioma modded neva no inverno sem estar listado. O vanilla neva abaixo de 0,15: planícies têm 0,8, uma floresta 0,7, uma taiga 0,25, então um `chill` de 0,7 neva nas planícies, enquanto 0,5 neva só em terreno alto ali. Flocos de neve então caem no lugar da chuva. Um `chill` grande neva também em desertos e outros biomas secos. A neve ainda só se acumula enquanto chove, e a água congela até com o tempo limpo, como no vanilla; continuam necessários céu aberto, luz de bloco abaixo de 10 e um chão onde a neve possa ficar. Com `whenDry`, a neve também se acumula sem chuva, ao redor de cada jogador, na área onde o jogo atualiza os blocos, mais ou menos na velocidade com que a chuva a acumularia. `melt: always` derrete os blocos de `meltBlocks` no topo de cada coluna nessa mesma área, independentemente da luz ou do bioma. Uma camada de neve perde uma camada por vez, e o gelo vira água, ou some onde o `waterVaporizes` da dimensão está `true`. Qualquer outro bloco da lista, como `minecraft:snow`, é removido. Com `meltArea: loaded`, o degelo cobre todo chunk carregado da dimensão, com ou sem jogador por perto, no lugar da área ao redor dos jogadores; ele nunca derrete uma coluna vizinha a um chunk que não esteja carregado. `meltChance` é a velocidade com que uma coluna derrete: com `1`, ela derrete mais ou menos tão frequentemente quanto a chuva lhe acrescentaria uma camada, e `16` é dezesseis vezes isso; o padrão é dezesseis vezes mais lento. Com `melt: always`, o `whenDry` não faz nada. Nada é salvo: quando o ambiente é desligado, o degelo para onde estiver, e o que já derreteu ou se assentou fica como está.

Um ambiente também pode ter uma lista `skyEvents`, que substitui os [eventos do céu](#eventos-do-céu) da dimensão enquanto o ambiente estiver ligado; uma lista vazia os desliga.

Um ambiente também pode levar um bloco `raids`, que muda as [invasões](08-game-modes.md#invasões) da dimensão enquanto ele está ativo. Com `every`, cada jogador mantém uma contagem dos ticks que passa onde o ambiente está ativo. Quando ela chega a `every`, uma das invasões nomeadas em `start` começa nele, como se ele levasse o seu `omen`: na vila em que ele está, ou ao redor dele quando a invasão tem `anywhere`. Se a invasão não puder começar ali, a contagem fica cheia e o relógio tenta de novo a cada segundo. Toda invasão que começa zera a contagem de todo jogador a até `reach` dela, então `every` é o menor tempo entre invasões. `waves` e `points` multiplicam o número de ondas e os pontos de toda invasão que começa sob o ambiente, inclusive a do `omen` e a de `/rdplserver raid`. Os dois são arredondados, e uma invasão sempre tem pelo menos uma onda; depois do fim da lista da própria invasão, a última onda vem de novo. Uma invasão mantém as ondas e os pontos com que começou, mesmo que o ambiente seja desligado, e eles são salvos com ela. Com `biomes`, o relógio é julgado onde o jogador está, e as ondas e os pontos no centro da invasão. Onde vários ambientes se sobrepõem, vale o que foi ligado por último. A contagem fica em pausa onde nenhum ambiente dá `every`, e é salva com o jogador, uma contagem por dimensão.

| Chave                                                  | Obrigatória  | Valor                                        | Padrão                                      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | -------------------------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | não          | objeto                                       | nenhum                                      | Um ambiente. O nome é uma palavra só, qualquer uma menos `default`                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.biomes`                           | não          | lista de nomes de biomas                     | todos os biomas                             | Nomes de biomas como `minecraft:desert`, ou `#TYPE` para um tipo de bioma do Forge como `#SNOWY`. O ambiente passa a valer só nesses biomas                                                                                                                                                                                                                                                                                |
| `environments.<name>.layered`                          | não          | true ou false                                | `false`                                     | `true`: ligado, o ambiente não toma o lugar da estação ou de outro ambiente da dimensão inteira em uso, ele fica por cima. Uma chave que ele omite, de `sky` ou `ambience`, de `growth` ou `spawning`, ou um bloco inteiro `mobs`, `loot`, `trades` ou `raids`, mantém o valor do ambiente de baixo. Ele cobre a dimensão inteira ou os `biomes` dele. As `rules` de um ambiente assim seguem as regras de um com `biomes` |
| `environments.<name>.fade`                             | não          | número inteiro de ticks, 0 a 1200            | `0`                                         | Ticks que o céu leva para entrar quando o ambiente liga e para sair quando desliga (um sobreposto ou de bioma muda aos poucos quando o jogador o vê começar ou terminar). A densidade e a cor da neblina e a cor do sol mudam aos poucos; toda outra chave do céu muda de uma vez. `0` muda de uma vez                                                                                                                     |
| `environments.<name>.sky`                              | não          | objeto                                       | nenhum                                      | Chaves do [bloco `sky`](#o-bloco-sky), menos as que o mundo define uma vez ao carregar: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` e `ambientLight`                                                                                                                                                        |
| `environments.<name>.ambience`                         | não          | objeto                                       | nenhum                                      | Chaves do [bloco `ambience`](#o-bloco-ambience)                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.time.windows`                     | não          | lista de objetos                             | nenhum                                      | [Janelas de tempo](#o-bloco-time) adicionadas antes das da dimensão. Nenhuma outra chave de `time` pode ser dada aqui                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning`                         | não          | objeto                                       | nenhum                                      | As chaves de taxa e de limite de [Spawn](09-control-2.md#spawn), mais `weights` e `minDistance`                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.spawning.weights`                 | não          | objeto de id de entidade para multiplicador  | nenhum                                      | Ajusta o peso desse mob em cada lista de surgimento em que ele está; `0` impede que surja naturalmente                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.spawning.minDistance`             | não          | número, 0 a 128                              | 24 do vanilla                               | A distância mínima em que um mob gerado pelo mundo pode aparecer de um jogador, em blocos                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | não          | objeto                                       | nenhum                                      | Velocidades de `crops`, `saplings`, `mushrooms`, `grass`, `animals` e `breeding`                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.crops`                     | não          | número de 0 a 100                            | `1`                                         | Velocidade de crescimento das plantações; `0` a interrompe                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.saplings`                  | não          | número de 0 a 100                            | `1`                                         | Velocidade de crescimento das mudas; `0` a interrompe                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.mushrooms`                 | não          | número, 0 a 100                              | `1`                                         | Quão rápido cogumelos pequenos se espalham; `0` para o processo                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.grass`                     | não          | número, 0 a 100                              | `1`                                         | Quão rápido blocos de grama se espalham sobre a terra; `0` para o processo. Grama no escuro ainda vira terra. A grama alta não tem crescimento próprio: ela só se espalha com osso de bônus, então `grass` a cobre                                                                                                                                                                                                         |
| `environments.<name>.growth.animals`                   | não          | número de 0 a 100                            | `1`                                         | Rapidez com que os filhotes crescem; `0` os mantém filhotes                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.breeding`                  | não          | número de 0 a 100                            | `1`                                         | Rapidez com que a espera após procriar acaba; `0` impede a procriação                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.byBlock`                   | não          | objeto de id de bloco ou `#nome` para número | nenhum                                      | Velocidade de um bloco de plantação ou de muda, ou de um grupo, no lugar de `crops` ou `saplings`. Um id de bloco vence um `#nome`; entre dois `#nome`, vence o escrito primeiro; um `#nome` é um nome do dicionário de minérios                                                                                                                                                                                           |
| `environments.<name>.growth.tooltip`                   | não          | `"off"`, `"here"`, `"year"`                  | `"off"`                                     | Mostra a velocidade em sementes, mudas e itens de plantação: `here` para o ambiente em que quem segura o item está, `year` acrescenta uma linha por estação                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver`                    | não          | objeto                                       | nenhum                                      | Substitui a velocidade de crescimento de uma planta enquanto um bloco da lista estiver acima dela                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.blocks`             | com `waiver` | lista de ids de bloco ou `#nome`             | nenhum                                      | Os blocos que contam                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.within`             | não          | número inteiro de 1 a 64                     | `8`                                         | Quantos blocos acima da planta são procurados                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | não          | número de 0 a 100                            | `1`                                         | A velocidade usada no lugar enquanto a exceção vale                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.kinds`              | não          | lista de `crops`, `saplings`                 | ambos                                       | Quais tipos a exceção abrange                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.clear`              | não          | `true` ou `false`                            | `false`                                     | `true` exige que nenhum bloco entre a planta e o bloco da lista seja totalmente opaco; `false` conta o bloco seja o que for que houver no meio                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water`                     | não          | objeto                                       | nenhum                                      | Faz as plantações e as mudas precisarem de um fluido da lista por perto; sem ele, nada muda                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.within`              | não          | número inteiro de 1 a 16                     | `4`                                         | Quantos blocos na horizontal são procurados pelo fluido                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.fluids`              | não          | lista de ids de fluido                       | `["minecraft:water"]`                       | Os fluidos que contam, pelo nome de fluido do Forge; água correndo conta como fonte. Sem nenhum fluido utilizável, volta para a água                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.kinds`               | não          | lista de `crops`, `saplings`                 | ambos                                       | Quais tipos precisam de água                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.blocks`              | não          | lista de ids de bloco ou `#nome`             | plantações, caules e mudas                  | Quando indicado, só estes blocos precisam de água, no lugar do conjunto usual                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.except`              | não          | lista de ids de bloco ou `#nome`             | nenhum                                      | Blocos que nunca precisam de água                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | não          | número de 0 a 1                              | `0`                                         | Multiplica a velocidade enquanto não houver água; `0` para o crescimento                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.flowing`             | não          | `true` ou `false`                            | `true`                                      | `true`: blocos em movimento do fluido também contam. `false`: conta só blocos de fonte                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.height`              | não          | número inteiro de 0 a 4                      | `1`                                         | Quantas camadas acima e abaixo da planta são procuradas                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.shape`               | não          | `"box"`, `"diamond"`                         | `"box"`                                     | `box` procura num quadrado em volta da planta; `diamond`, num losango                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.farmland`            | não          | `true` ou `false`                            | `false`                                     | `true` conta a terra agrícola hidratada sob a planta como água, quando água está entre os `fluids`. `false`: a terra agrícola hidratada não conta                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.breaks`              | não          | `true` ou `false`                            | `false`                                     | `true` faz uma planta coberta sem água se soltar e largar o seu saque na próxima tentativa de crescimento. `false`: a planta coberta sem água fica como está                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak`                     | não          | objeto                                       | nenhum                                      | Agachar faz crescer plantas próximas; todas as chaves abaixo são opcionais                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.chance`              | não          | número maior que 0, até 1                    | `0.25`                                      | Chance de uma planta crescer por agachada                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.radius`              | não          | número inteiro de 1 a 16                     | `3`                                         | Blocos para cada lado do jogador                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.height`              | não          | número inteiro de 0 a 2                      | `1`                                         | Blocos acima e abaixo dos pés do jogador                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | não          | lista de ids de bloco ou `#nome`             | cultivos e mudas                            | As plantas que crescem (`#nome` é um nome do dicionário de minérios)                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.grass`               | não          | `true` ou `false`                            | `false`                                     | `true`: com um bloco de grama na mão secundária, a terra na área vira grama. `false`: a terra não vira grama                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.toggle`              | não          | `true` ou `false`                            | `false`                                     | `true`: jogadores podem ligar e desligar o efeito para si com `/rdplserver sneak`. `false`: jogadores não podem desligá-lo                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.except`              | não          | lista de ids de bloco ou `#nome`             | nenhum                                      | Blocos que nunca crescem                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.mode`                | não          | `"bonemeal"`, `"tick"`, `"auto"`             | `"bonemeal"`                                | Crescimento com farinha de ossos, ticks aleatórios, ou farinha de ossos onde funciona e ticks aleatórios no resto                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.ticks`               | não          | número inteiro de 1 a 16                     | `1`                                         | Ticks aleatórios por planta nos modos `tick` e `auto`                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.hunger`              | não          | número de 0 a 20                             | `0`                                         | Pontos de comida que um agachar que fez algo crescer custa; abaixo disso o agachar é ignorado                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.cooldown`            | não          | número inteiro de 4 a 600                    | `10`                                        | Ticks entre dois agachares que contam                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.most`                | não          | número inteiro de 1 a 256                    | `64`                                        | Máximo de plantas que crescem por agachar                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.particles`           | não          | `true` ou `false`                            | `true`                                      | Faísca de farinha de ossos nas plantas que cresceram                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.sound`               | não          | `true` ou `false`                            | `false`                                     | `true`: som de grama nas plantas que cresceram (1.12.2 não tem som de farinha de ossos). `false`: sem som                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.gameModes`           | não          | lista de `survival`, `creative`, `adventure` | os três                                     | Modos de jogo em que o agachar conta                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.items`               | não          | lista de ids de item ou `#nome`              | nenhum                                      | O agachar só conta enquanto um item correspondente estiver em uma das mãos (`#nome` é um nome do dicionário de minérios)                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.equipment`           | não          | objeto de slot para id de item ou `#nome`    | nenhum                                      | Cada slot listado (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) precisa ter um item correspondente                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.enchantment`         | não          | id de encantamento                           | nenhum                                      | Cada item correspondente precisa tê-lo                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.damage`              | não          | número inteiro de 0 a 64                     | `0`                                         | Durabilidade tirada de cada item correspondente por planta que cresce                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.rain`                | não          | `true` ou `false`                            | `false`                                     | `true`: conta a chuva que cai sobre a planta como água. `false`: a chuva não conta                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.bonemeal`            | não          | `true` ou `false`                            | `false`                                     | `true`: recusa a farinha de ossos numa planta coberta sem água, e a farinha não é gasta. `false`: a farinha de ossos funciona nela sem água, e é gasta como de costume                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.waiver`              | não          | `true` ou `false`                            | `false`                                     | `true`: levanta a exigência de água onde o `waiver` do ambiente se aplica à planta. `false`: a exigência de água continua                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs`                             | não          | objeto ou lista de objetos                   | nenhum                                      | Muda os mobs enquanto o ambiente está ligado                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.entities`                    | não          | lista de ids de entidade ou tipos            | `["#monster"]`                              | Ids como `minecraft:zombie`, ou `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.except`                      | não          | lista de ids de entidade ou tipos            | nenhum                                      | Mobs que o bloco não muda, mesmo que `entities` os cubra                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.fireImmune`                  | não          | true ou false                                | `false`                                     | `true`: os mobs não pegam fogo enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.health`                      | não          | número maior que 0                           | `1`                                         | Multiplica a vida máxima                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.damage`                      | não          | número de 0 em diante                        | `1`                                         | Multiplica o dano do ataque corpo a corpo                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.speed`                       | não          | número de 0 em diante                        | `1`                                         | Multiplica a velocidade de caminhada; `0` deixa o mob parado                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.equipment`                   | não          | objeto de espaço para item                   | nenhum                                      | Espaços `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; só um espaço vazio é preenchido                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.equipment.<slot>.item`       | sim          | id de item                                   | nenhum                                      | O item dado                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | não          | número de 0 a 1                              | `0.085`                                     | Chance de o item cair quando o mob morre                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effects`                     | não          | lista de objetos                             | nenhum                                      | Efeitos de poção que os mobs carregam enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effects[].potion`            | sim          | id de poção                                  | nenhum                                      | O efeito, como `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effects[].amplifier`         | não          | número inteiro de 0 a 255                    | `0`                                         | O nível do efeito menos um                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effectPool`                  | não          | objeto                                       | nenhum                                      | Dá a cada mob no máximo um efeito sorteado de `effects`, uma vez, quando o ambiente o alcança pela primeira vez; como `effects`, dura enquanto o ambiente durar, e um mob que já tem essa poção fica com a dele                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.chance`           | não          | número 0 a 1                                 | `1`                                         | A chance de um mob receber algum efeito do grupo. `0.45` deixa 55 por cento dos mobs sem nenhum                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.effects`          | sim          | lista de objetos                             | nenhum                                      | O grupo. Cada entrada aceita `potion` (obrigatório), `amplifier` (0 a 255, padrão `0`) e `weight` (número inteiro a partir de 1, padrão `1`); uma entrada é escolhida em proporção ao peso dela                                                                                                                                                                                                                            |
| `environments.<name>.mobs.vanish`                      | não          | true ou false                                | `false`                                     | `true`: os mobs somem quando o ambiente termina, a menos que nunca façam despawn                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.targets`                     | não          | lista de ids de entidade                     | nenhum                                      | Mobs, ou `minecraft:player`, que os mobs caçam enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.loot`                             | não          | objeto de id de tabela para id de tabela     | nenhum                                      | Troca cada tabela citada pela indicada enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.trades`                           | não          | lista de trocas                              | nenhum                                      | Entradas como em [Trocas](04-crafting-loot-and-trade.md#trocas); aldeões de uma profissão listada oferecem só estas, até o nível deles                                                                                                                                                                                                                                                                                     |
| `environments.<name>.trades[].profession`              | sim          | id da profissão                              | nenhum                                      | Com `career`, `level`, `buy`, `buySecondary`, `sell` e `maxUses` como em [Trocas](04-crafting-loot-and-trade.md#trocas)                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules`                            | não          | objeto                                       | nenhum                                      | Regras do mundo enquanto o ambiente está ligado                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.dayLength`                  | não          | inteiro maior que 0                          | própria                                     | Duração de um dia, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.weather`                    | não          | `clear`, `rain`, `thunder`                   | nenhum                                      | Mantém o clima, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weatherSpeed`               | não          | número de 0 a 100                            | `1`                                         | Velocidade com que o clima muda, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.thunderSpeed`               | não          | número, 0 a 100                              | `1`                                         | Quão rápido a calmaria entre as tempestades acaba; `0` não inicia nenhuma; só para a dimensão inteira, então por estação em um ambiente de estação sem `biomes`                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.difficulty`                 | não          | `peaceful`…`hard`                            | nenhum                                      | Dificuldade, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.localDifficulty`            | não          | número de 0 a 6.75                           | do vanilla                                  | Dificuldade local                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | não          | booleano                                     | `true`                                      | `true`: jogadores podem dormir. `false`: ninguém consegue dormir                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.wakeAt`                     | não          | inteiro de 0 a 23999                         | `0`                                         | Hora do dia em que o sono termina, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.gameRules`                  | não          | objeto de regra de jogo para valor           | nenhum                                      | Regras de jogo enquanto o ambiente estiver ligado, só para a dimensão inteira; uma mudança salva de `/gamerule` feita por um op prevalece                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.daylight`                   | não          | número, 0 a 1                                | `1`                                         | Escala o brilho do sol como o servidor o avalia; `0` faz o dia contar como noite para mobs, camas e sensores, só para a dimensão inteira                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.rain`                       | não          | `default`, `never`, `always`                 | `default`                                   | Onde chove enquanto o ambiente está ligado; segue `biomes`. `never`: aqui não cai chuva. `always`: quando chove no mundo, chove aqui também, em qualquer bioma e nunca como neve. O clima em si não muda                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow`                       | não          | objeto                                       | nenhum                                      | Neve e gelo enquanto o ambiente está ligado; segue `biomes`                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.place`                 | não          | `default`, `biome`, `any`, `never`           | `default`                                   | Onde a neve se acumula: como a dimensão diz, só pelo teste de bioma frio, em todo bioma ou em nenhum                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.freeze`                | não          | `default`, `biome`, `any`, `never`           | `default`                                   | O mesmo para a água que congela                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.whenDry`               | não          | booleano                                     | `false`                                     | `true`: a neve também se acumula sem chuva, ao redor dos jogadores. `false`: a neve se acumula só com chuva                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.melt`                  | não          | `never`, `always`, `warm`                    | `never`                                     | `always` derrete os `meltBlocks` ao redor dos jogadores, independentemente da luz ou do bioma. `warm` só os derrete onde a temperatura, contando a altura e `chill`, é de pelo menos 0.15, então os picos altos mantêm a neve                                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltChance`            | não          | número acima de 0, até 16                    | `0.0625`                                    | Quão rápido uma coluna derrete; `1` é a taxa com que a chuva acumula neve                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.meltArea`              | não          | `players`, `loaded`                          | `players`                                   | `players` derrete ao redor dos jogadores; `loaded` derrete em todo chunk carregado                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.snow.chill`                 | não          | número, 0 a 2.5                              | `0`                                         | Baixa a temperatura de cada bioma para neve e gelo, com a altura contada como no vanilla                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.meltBlocks`            | não          | lista de IDs de bloco                        | `["minecraft:snow_layer", "minecraft:ice"]` | O que derrete: uma camada de neve perde uma camada, o gelo vira água (nada com `waterVaporizes`), qualquer outro bloco é removido                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids`                            | não          | objeto                                       | nenhum                                      | Muda as invasões: `every`, `start`, `waves` e `points`                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.every`                      | não          | inteiro maior que 0                          | nenhum                                      | Ticks que um jogador passa aqui antes de uma invasão começar nele. Exige `start`                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids.start`                      | com `every`  | id de invasão ou lista de ids                | nenhum                                      | A invasão que o relógio inicia, ou as invasões entre as quais ele escolhe ao acaso                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.raids.waves`                      | não          | número maior que 0, até 100                  | `1`                                         | Multiplica quantas ondas uma invasão envia                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.points`                     | não          | número de 0 a 100                            | `1`                                         | Multiplica os pontos que uma invasão vencida paga                                                                                                                                                                                                                                                                                                                                                                          |

Qualquer outra chave num ambiente, ou uma das chaves `sky` acima, é ignorada com um erro no log. Um mundo salvo com um ambiente que o pacote não nomeia mais volta à aparência própria da dimensão.

### Estações

*dimensões*

Uma estação é um ambiente, e `seasons` liga e desliga os ambientes da dimensão em um ciclo anual.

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

Biomas podem seguir um ciclo próprio com `tracks`, e `exclude` mantém as estações fora de alguns biomas:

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

Cada entrada de `order` nomeia um ambiente, ou uma lista de nomes para alternar juntos, e as entradas se revezam, cada uma por `days` dias, antes de o ciclo recomeçar. Uma lista só pode ter um ambiente que cubra a dimensão inteira; os demais precisam de `biomes`, como `autumnlocal` acima. O bloco `environments` precisa estar no mesmo arquivo de dimensão.

`start` é um número inteiro de dias, `0` por padrão, pelo qual o ciclo é adiantado: com `"start": 2` e `"days": 2`, o dia 0 do mundo já cai na segunda entrada de `order`, e o progresso do ano se desloca junto. Um número negativo o desloca para trás.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` define em que as estações contam os dias. `worldTime`, o padrão, é o relógio do Overworld, então um comando ou uma cama que mude a hora muda a estação. `totalTime` conta os ticks que o mundo já rodou, algo que `/time set` e dormir nunca alteram. `ownDay` conta os dias com um contador próprio que o RDPL salva junto com o mundo, um por dimensão: ele avança um a cada virada de dia do Overworld, e um salto de `/time set` ou `/time add` de vários dias não o move, enquanto uma noite dormida conta como um dia. Um mundo que ainda não tem contador o inicia no dia atual.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Um dia são 24000 ticks do relógio do Overworld, o mesmo dia que o gatilho `day` das cartas conta, em qualquer dimensão que tenha estações. O dia 0 começa a primeira estação. O servidor verifica uma vez por segundo, com a dimensão carregada ou não: quando a estação muda, desliga os ambientes da anterior e liga os da próxima, e registra `Dimension X enters the season 'name' on day N` no log, com o primeiro nome da entrada. Ele só mexe nos nomes listados em `order`.

Com o relógio padrão, um comando ou uma cama que mova o tempo também move a estação, e um mundo carrega na estação a que seu dia pertence. Com ownDay, a estação é a que o contador salvo indica, e um mundo carrega nela. Um ambiente ligado à mão se mantém até a próxima mudança de estação. Um ambiente de bioma se sobrepõe às configurações da dimensão, não à estação, então repete qualquer tonalidade que queira manter. `rules.weatherSpeed` só age no Overworld ou em uma dimensão com `weather.cycle`.

| Chave                     | Obrigatória    | Valor                                             | Padrão         | O que faz                                                                                                                      |
| ------------------------- | -------------- | ------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `seasons`                 | não            | objeto                                            | nenhum         | Liga e desliga os ambientes da dimensão em um ciclo anual                                                                      |
| `seasons.days`            | com `seasons`  | inteiro maior que 0                               | nenhum         | Dias que cada estação dura                                                                                                     |
| `seasons.start`           | não            | número inteiro                                    | 0              | Dias em que o ciclo é adiantado; negativo o atrasa                                                                             |
| `seasons.clock`           | não            | `worldTime`, `totalTime`, `ownDay`                | `worldTime`    | Com o que as estações contam os dias: a hora do Overworld, os ticks que o mundo já rodou ou um contador próprio de dias salvo  |
| `seasons.order`           | com `seasons`  | lista de nomes de ambientes ou de listas de nomes | nenhum         | As estações em ordem. Uma entrada que é lista alterna seus ambientes juntos                                                    |
| `seasons.tracks`          | não            | lista de objetos                                  | nenhum         | Biomas com um ciclo próprio, no lugar de `order`                                                                               |
| `seasons.tracks[].biomes` | com uma trilha | lista de nomes de bioma                           | nenhum         | Nomes de bioma como `minecraft:desert`, ou `#TYPE` para um tipo de bioma do Forge. A trilha cobre apenas esses biomas          |
| `seasons.tracks[].days`   | não            | número inteiro acima de 0                         | `seasons.days` | Dias que dura cada estação da trilha                                                                                           |
| `seasons.tracks[].order`  | com uma trilha | lista de nomes de ambiente, ou de listas de nomes | nenhum         | As estações da trilha, em sequência. Cada nome é um ambiente sem `biomes` que nenhuma outra `order` ou trilha usa              |
| `seasons.exclude`         | não            | lista de nomes de bioma                           | nenhum         | Biomas onde as estações não alteram a velocidade de crescimento nem a tonalidade de grama, folhagem e bétula                   |
| `seasons.excludeRules`    | não            | booleano                                          | `false`        | `true`: o `rules`, o `spawning` e o `raids` de uma estação também ficam de fora dos biomas excluídos. `false`: eles se aplicam |

Uma trilha dá aos biomas que ela nomeia um ciclo próprio, no lugar do `order` principal: as entradas da trilha se revezam, cada uma pelos `days` da trilha, independentemente do que o ciclo principal faça, e um ambiente de trilha cobre apenas os biomas da trilha. Seus nomes precisam ser ambientes do mesmo arquivo de dimensão, sem `biomes` próprios, e nenhum nome pode estar no `order` principal ou em outra trilha. Um ambiente de trilha só deixa os outros blocos de ambiente da dimensão de lado onde não tem um próprio: nos seus biomas ele substitui como um todo o `growth`, `rules`, `sky` e o resto da estação, então um ambiente de trilha sem `rules` não traz neve sazonal ali, e um com `growth` limita as plantações às plantas que lista, como faz `byBlock` acima. Quando dois ambientes cobrem o mesmo bioma, vale o que foi ligado por último, como no céu. As trilhas seguem o mesmo relógio do `order`; o relógio de estação, o sensor, a dica `year` e a configuração de cartão `season` leem apenas o `order`.

`exclude` lista biomas, por nome ou `#TYPE` como em `biomes`, onde os ambientes de estação não se aplicam ao crescimento das plantas nem à tonalidade de grama, folhagem e bétula: nenhuma velocidade de crescimento vinda da estação, seja a própria, de uma trilha ou de um ambiente de bioma, e a cor simples do bioma. A tonalidade própria da dimensão e um ambiente ligado à mão ainda valem, e o céu segue a estação como antes. Os blocos `rules`, `spawning` e `raids` da estação também seguem, a menos que `excludeRules` seja `true`: aí os biomas excluídos também não recebem nenhum deles de uma estação. `exclude` prevalece sobre uma trilha que nomeie o mesmo bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Relógio de estações

*itens*

Um item com `seasonClock` é um relógio de estações. O modelo dele lê a estação por dois predicados, e um clique direito diz a quem o segura a estação e o dia em que está.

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

E o modelo dele, `assets/mypack/models/item/season_clock.json`, com um quadro para cada uma de quatro estações:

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

| Chave                   | Obrigatória | Valor                        | Padrão             | O que faz                                                                                                            |
| ----------------------- | ----------- | ---------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | não         | `true` ou objeto             | nenhum             | Faz do item um relógio de estações. `true` lê a dimensão em que está quem o segura                                   |
| `seasonClock.dimension` | não         | nome de registro da dimensão | a de quem o segura | De qual dimensão ele mostra as estações                                                                              |
| `seasonClock.message`   | não         | booleano                     | `true`             | `true`: um clique direito diz a quem o segura a estação e o dia em que está. `false`: um clique direito não diz nada |

| Predicado     | Valor                 | O que faz                                                                                                                                                    |
| ------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:year`   | decimal de 0 a 1      | Quanto do ano já passou: o número da estação mais a fração dos dias dela já decorridos, dividido pelo número de estações. 0 onde a dimensão não tem estações |
| `rdpl:season` | inteiro a partir de 0 | O número da estação, 0 para a primeira entrada de `order`. Permite escolher quadros por estação em vez de por fração. 0 onde a dimensão não tem estações     |

Uma substituição vale quando o predicado alcança o seu valor, e vence a última que vale, então elas vão do menor para o maior, como na bússola localizadora com `angle`. Onde a dimensão não tem estações, a mensagem diz isso.

### Sensor de estações

*blocos*

Um bloco do tipo `seasonSensor` emite sinal de redstone conforme a estação de uma dimensão, e um comparador lê o mesmo número. Ele confere o relógio a cada 100 ticks.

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

Um sensor que dá 15 no inverno e 0 em todas as outras estações, um dos quatro que um pacote pode montar para as quatro estações:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

E o blockstate dele, `assets/mypack/blockstates/season_sensor.json`, com uma entrada para cada potência de 0 a 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Chave                    | Obrigatória   | Valor                                           | Padrão                                  | O que faz                                                                                                                                                                      |
| ------------------------ | ------------- | ----------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasonSensor`           | com esse tipo | objeto                                          | nenhum                                  | Um bloco que emite sinal de redstone conforme a estação                                                                                                                        |
| `seasonSensor.dimension` | não           | nome de registro da dimensão                    | a do próprio bloco                      | De qual dimensão ele lê as estações                                                                                                                                            |
| `seasonSensor.output`    | não           | objeto, nome da estação para potência de 1 a 15 | distribuição uniforme entre as estações | A potência de cada estação. Uma estação omitida recebe `others` ou, sem ele, `(índice + 1) * 15 / quantidade`, arredondado para baixo, então quatro estações dão 3, 7, 11 e 15 |
| `seasonSensor.others`    | não           | número, 0 a 15                                  | distribuição uniforme entre as estações | A potência de toda estação que `output` deixa de fora. `0` faz um sensor que liga apenas nas estações que ele lista                                                            |

A potência é o estado de bloco `power`, então o blockstate precisa de uma variante para cada um dos 16 valores. Os nomes das variantes são exatamente `power=0` até `power=15`: o bloco não tem outra propriedade, então não há parte `blocks=` nem `variant=`. Uma dimensão sem estações o deixa em 0. Uma estação em `output` é nomeada pelo primeiro ambiente da sua entrada em `order`.

## Corpos do Galacticraft

*o mundo*

`<namespace>/celestial/*.json` e o bloco `galacticraft` de `<namespace>/dimensions/*.json`

Com o Galacticraft instalado, um pacote pode colocar os seus próprios sistemas estelares, planetas, luas, cinturões de asteroides e estações espaciais no mapa estelar do Galacticraft, e fazer de uma dimensão do pacote um lugar para onde um foguete voa. Sem o Galacticraft, nada disso é usado: os arquivos de `celestial/` são ignorados e uma dimensão com um bloco `galacticraft` não é registrada, e o log avisa.

O nome de um corpo no mapa vem do arquivo de lang do pacote, sob a chave que o Galacticraft usa: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` ou, para uma estação, `satellite.<name>`. Um subsistema usa `planet.<name>`, e um cinturão de asteroides usa `planet.<name>` ao redor de uma estrela e `moon.<name>` ao redor de um planeta, subsistema ou lua. Uma galáxia usa `galaxy.<name>`, mostrado na lista de galáxias e acima de seus sistemas.

### Sistemas estelares e corpos apenas de mapa

*corpos do Galacticraft*

`<namespace>/celestial/*.json`

Um arquivo aqui é um sistema estelar, um subsistema, ou um planeta ou lua que fica no mapa sem lugar para pousar.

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

| Chave         | Obrigatória     | Valor                                         | Padrão                 | O que faz                                                                                                                                                                               |
| ------------- | --------------- | --------------------------------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sim             | `system`, `planet`, `subsystem`, `moon`       |                        | O que o arquivo cria                                                                                                                                                                    |
| `galaxy`      | não             | texto, `a-z`, `0-9` e `_`                     | `milky_way`            | A galáxia de um sistema. Um nome que nenhum sistema usou ainda cria uma galáxia nova, com seu próprio mapa                                                                              |
| `galaxyImage` | não             | caminho de textura                            | a imagem da Via Láctea | O ícone da galáxia na lista de galáxias. O primeiro sistema da galáxia o define; lido só com o GalaxySpace                                                                              |
| `mapPosition` | para um sistema | `[x, y]` ou `[x, y, z]`                       |                        | Onde o sistema fica no mapa da galáxia. O Galacticraft multiplica o valor por 500, e a órbita externa de Sol chega a cerca de 0,33, então um sistema próximo usa valores menores que 1. |
| `star`        | não             | objeto de [chaves de mapa](#chaves-de-mapa)   |                        | A estrela do sistema, desenhada no seu centro                                                                                                                                           |
| `requires`    | não             | lista de ids de mods ou namespaces de pacotes | nenhum                 | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                |

Um planeta, subsistema ou lua aqui recebe as [chaves de mapa](#chaves-de-mapa) com um `tier` padrão de `0`. Eles entram no mapa depois de todos os sistemas, primeiro os subsistemas, depois os planetas, depois as luas, então cada um pode orbitar um corpo do mesmo pacote.

Com o GalaxySpace, o mapa de galáxias do AsmodeusCore lista cada galáxia que contém um sistema e alterna entre elas, desenhando uma galáxia por vez, então uma `mapPosition` vale dentro de sua própria galáxia. Um corpo em uma galáxia diferente daquela de onde seu foguete parte exige o nível de foguete mais alto. O mapa próprio do Galacticraft não alterna galáxias: desenha todos os sistemas juntos, seja qual for a galáxia, e a galáxia aparece só como o nome acima do sistema.

Uma lua, ou um cinturão de asteroides, pode citar outra lua como `parent`. Ela orbita essa lua no mapa galáctico, com a órbita centrada na lua, e aparece quando essa lua está selecionada, assim como as luas de um planeta aparecem quando o planeta está selecionado. A lua citada pode vir de qualquer arquivo de `celestial/` ou dimensão, em qualquer ordem.

Um subsistema é uma segunda estrela que orbita a estrela do sistema. O Galacticraft o trata como um planeta, então ele orbita como um, mas o mapa o desenha com o ícone do Sol, seu `tier` é sempre `-1` e ele não tem dimensão, então nenhum foguete voa até lá. Só uma lua ou um cinturão de asteroides pode nomeá-lo como `parent`; um planeta ou uma estação espacial que faça isso fica fora do mapa, e o log diz por quê. Com o GalaxySpace, o mapa do AsmodeusCore o trata como uma estrela e desenha ao redor dele o brilho da sua `starColor` de `galaxyspace`.

### Chaves de mapa

*corpos do Galacticraft*

Todo corpo, seja um arquivo de `celestial/`, a `star` de um sistema ou o bloco `galacticraft` de uma dimensão, posiciona-se no mapa com estas chaves.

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

| Chave            | Obrigatória             | Valor                    | Padrão                                                                     | O que faz                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | ----------------------- | ------------------------ | -------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`           | não                     | texto                    | o nome do arquivo                                                          | O nome do corpo, que a sua chave de lang e todo `parent` usam                                                                                                                                                                                                                                                                                                      |
| `parent`         | para uma lua ou estação | nome                     | `sol` para um planeta, subsistema ou cinturão                              | O sistema que um planeta ou subsistema orbita, o planeta, subsistema ou lua que uma lua orbita, o planeta ou lua que uma estação orbita, ou um sistema, planeta, subsistema ou lua para um cinturão de asteroides                                                                                                                                                  |
| `icon`           | não                     | caminho de textura       | o ícone de Marte, Lua, Sol, asteroide ou estação do Galacticraft           | A imagem no mapa                                                                                                                                                                                                                                                                                                                                                   |
| `relativeSize`   | não                     | float                    | `1.0`, uma lua ou estação `0.2667`                                         | Seu tamanho no mapa                                                                                                                                                                                                                                                                                                                                                |
| `distance`       | não                     | float                    | `1.0`, uma lua `13`, uma estação `9`                                       | A que distância ele orbita                                                                                                                                                                                                                                                                                                                                         |
| `scaledDistance` | não                     | float                    | `distance`                                                                 | Não muda nada que dê para ver nos corpos do RDPL. O mapa do Galacticraft posiciona e ordena os corpos só por `distance`. O único leitor é o AsmodeusCore, que usa a diferença entre os dois para desenhar uma faixa de anéis em volta de um corpo cuja cor de anel é um dos seus próprios valores marcadores, e um `ringColor` hexadecimal nunca pode ser um deles |
| `orbitTime`      | não                     | float, anos              | `1.0`, uma lua `100`, uma estação `20`                                     | Quanto tempo leva uma órbita no mapa. Negativo gira no sentido contrário                                                                                                                                                                                                                                                                                           |
| `phaseShift`     | não                     | float, radianos          | `0`, uma estação espaçada                                                  | Onde na órbita ele começa. Uma estação sem esse valor começa 2.4 radianos depois da última estação ao redor do mesmo planeta, incluindo as estações das suas luas, para que duas nunca dividam o mesmo ponto                                                                                                                                                       |
| `spin`           | não                     | float, graus por segundo | `0`                                                                        | Mantém o ícone girando em torno do centro dele no mapa, no sentido horário, como o `spin` de um corpo do céu faz. Negativo gira no sentido contrário. O `ring` não gira junto                                                                                                                                                                                      |
| `ring`           | não                     | caminho de textura       | nenhum                                                                     | Apenas planetas e luas. Uma imagem só do anel, visto de viés e mais larga que alta, desenhada no mapa ao redor do corpo, por trás e pela frente, como o GalaxySpace faz com Saturno. Um anel embutido em `icon` espremeria o planeta no quadrado do ícone. Um [corpo do céu](#o-bloco-sky) que cite este corpo mostra o mesmo anel                                 |
| `ringSize`       | não                     | float                    | `2.5`                                                                      | A largura do anel como múltiplo da largura do corpo no mapa                                                                                                                                                                                                                                                                                                        |
| `ringFront`      | não                     | texto                    | `bottom`                                                                   | Qual metade da imagem `ring` passa na frente do corpo: `bottom`, `top`, `left` ou `right`. A metade oposta é desenhada atrás. O padrão serve a um anel inclinado mais largo que alto; um anel quase vertical, mais alto que largo, usa `left` ou `right`, para que a imagem seja desenhada inteira. Qualquer outro valor é registrado no log e usa-se `bottom`     |
| `ringColor`      | não                     | cor hex                  | `19E599`                                                                   | A linha da órbita, onde o mapa desenha uma                                                                                                                                                                                                                                                                                                                         |
| `tier`           | não                     | int                      | `1` para uma dimensão, o do seu pai para uma estação, `0` nos demais casos | O nível de foguete que o mapa mostra que ele exige. Com o GalaxySpace, o mapa do AsmodeusCore calcula o nível pela distância, e um corpo ao redor de outra estrela exige o nível máximo, a menos que `enableNewTierSystem` esteja `false` em `config/AsmodeusCore/core.conf`                                                                                       |

### O bloco `galacticraft`

*corpos do Galacticraft*

`<namespace>/dimensions/*.json`

Um bloco `galacticraft` em um arquivo de dimensão faz dessa dimensão um planeta ou lua próprio, ou um [cinturão de asteroides](#cinturões-de-asteroides) ou uma [estação espacial](#estações-espaciais). Tudo fora do bloco, o céu, a física, o tempo e o clima, continua sendo da dimensão e funciona igual com ou sem o Galacticraft; o bloco guarda apenas o que o Galacticraft lê.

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

O bloco recebe as [chaves de mapa](#chaves-de-mapa), mais:

| Chave             | Obrigatória | Valor                                    | Padrão                         | O que faz                                                                                                                                                    |
| ----------------- | ----------- | ---------------------------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`            | não         | `planet`, `moon`, `asteroids`, `station` | `planet`                       | O que a dimensão é                                                                                                                                           |
| `reachable`       | não         | booleano                                 | `true`                         | `true`: foguetes podem chegar até ela. `false`: ela está no mapa, mas nenhum foguete vai até lá                                                              |
| `minTier`         | não         | int                                      | `tier`                         | O menor nível de foguete que pode pousar                                                                                                                     |
| `landing`         | não         | `lander`, `parachute`, `balloons`        | `lander`                       | Como um jogador desce. `balloons` precisa do Galacticraft Planets e vira um lander sem ele. O `disableLander` do Galacticraft força `parachute`              |
| `landingHeight`   | não         | float                                    | `900`, um paraquedas `250`     | A altura em que um jogador chega                                                                                                                             |
| `arrival`         | não         | `departure`, `spawn`                     | `departure`                    | Pousa acima de onde o foguete decolou ou acima do spawn desta dimensão                                                                                       |
| `exitHeight`      | não         | float                                    | `-1`                           | A altura em que um foguete que sai desta dimensão a deixa. Acima de `0` define a altura; `-1` mantém o padrão `1200`, ou o teto de um mundo rubic mais `944` |
| `rocketGui`       | não         | caminho de textura                       | a do overworld do Galacticraft | A tela de voo                                                                                                                                                |
| `checklist`       | não         | lista de textos                          | nenhum                         | Chaves de checklist do Galacticraft mostradas antes do lançamento                                                                                            |
| `meteorFrequency` | não         | float                                    | de `density`                   | Quão raramente os meteoros caem: perto de cada jogador, cerca de uma vez a cada este valor multiplicado por 750 ticks. `0` os impede                         |
| `fuelMultiplier`  | não         | float                                    | `1.0`                          | Combustível que um foguete queima ao partir daqui                                                                                                            |
| `soundReduction`  | não         | float                                    | de `density`                   | Quanto o som é abafado neste ar                                                                                                                              |
| `solarEnergy`     | não         | float                                    | `1.0`                          | Produção dos painéis solares aqui                                                                                                                            |
| `netherPortals`   | não         | booleano                                 | `false`                        | `true`: portais do Nether acendem aqui. `false`: não acendem aqui                                                                                            |

| Chave de `atmosphere` | Obrigatória | Valor                                                                                   | Padrão                   | O que faz                                                                                             |
| --------------------- | ----------- | --------------------------------------------------------------------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------- |
| `gases`               | não         | lista de `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | nenhum                   | A composição do ar. Sem nenhum gás é vácuo, e o fogo precisa de `OXYGEN`                              |
| `breathable`          | não         | booleano                                                                                | oxigênio e sem CO2       | `true`: os jogadores respiram sem traje. `false`: precisam de traje                                   |
| `corrosive`           | não         | booleano                                                                                | `false`                  | `true`: corrói a armadura sem um controlador de escudo. `false`: não corrói a armadura                |
| `temperature`         | não         | float                                                                                   | `0`                      | O nível térmico do Galacticraft. Abaixo de 0 é frio e acima é quente; o isolamento térmico o compensa |
| `wind`                | não         | float                                                                                   | `1.0` com gases, `0` sem | Move bandeiras e aciona a energia eólica                                                              |
| `density`             | não         | float                                                                                   | `1.0`                    | Quão denso é o ar. Define os padrões de meteoros e de som                                             |

| Chave de `dungeon` | Obrigatória | Valor           | Padrão | O que faz                                                |
| ------------------ | ----------- | --------------- | ------ | -------------------------------------------------------- |
| `spacing`          | não         | int, blocos     | `0`    | Distância entre masmorras do Galacticraft. `0` é nenhuma |
| `chest`            | não         | tabela de saque | nenhum | O saque nos baús delas                                   |

O Galacticraft só constrói as suas masmorras no seu próprio terreno, então `dungeon` só importa onde algo executa o gerador de masmorras do Galacticraft; o terreno do RDPL não o faz.

O visual e o som da chuva em um planeta ficam por conta do bloco [`weather.rain`](#o-bloco-weather) da própria dimensão, como no exemplo acima.

**Quem registra a dimensão.** A dimensão de um corpo alcançável é registrada pelo Galacticraft, para que foguetes e clientes multiplayer a vejam; uma com `reachable: false` é registrada pelo RDPL. Se o corpo não puder ser colocado, porque o seu pai é desconhecido ou o seu nome já está em uso, a dimensão não é registrada, e o log diz o motivo.

### Cinturões de asteroides

*corpos do Galacticraft*

`<namespace>/dimensions/*.json`

Uma dimensão cujo bloco `galacticraft` tem `kind: "asteroids"` é um cinturão de asteroides: o campo de asteroides do próprio Galacticraft, gerado em um vazio. Ela precisa do Galacticraft Planets e de um `terrain` do tipo `void`; sem um dos dois a dimensão não é registrada, e o log diz o motivo.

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

O `parent` de um cinturão é um sistema estelar, um planeta, um subsistema ou uma lua. Ao redor de um sistema ele fica no mapa como um planeta, e ao redor de um planeta, subsistema ou lua como uma lua. Ele aceita todas as chaves do [bloco `galacticraft`](#o-bloco-galacticraft) exceto estas, que um cinturão ignora:

| Chave           | Em um cinturão                                                                                                 |
| --------------- | -------------------------------------------------------------------------------------------------------------- |
| `landing`       | Um jogador chega em uma cápsula de entrada no asteroide mais próximo, como no cinturão do próprio Galacticraft |
| `landingHeight` | A cápsula de entrada define a sua própria altura                                                               |
| `arrival`       | A cápsula de entrada escolhe o asteroide                                                                       |
| `dungeon`       | Um cinturão de pacote não tem bases abandonadas                                                                |

Um cinturão aceita também uma chave própria, que o mapa do Galacticraft e o do AsmodeusCore desenham:

| Chave       | Obrigatória | Valor | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                       |
| ----------- | ----------- | ----- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | não         | float | `0`    | A largura com que a zona do cinturão é desenhada no mapa, nas unidades de `distance` e centrada na sua órbita, com borda e preenchimento em `ringColor`. `0` desenha só a linha da órbita. O cinturão do próprio Galacticraft é desenhado com 0,08 vez a sua distância de largura. O mapa do AsmodeusCore mostra a zona só enquanto as zonas dele estão ligadas |

O céu, a gravidade, o tempo e o clima são as chaves da própria dimensão, como em qualquer planeta de pacote. Cinco delas têm padrões diferentes em um cinturão, para combinar com os do próprio Galacticraft:

| Chave                                | Sem ela                                                                                                              |
| ------------------------------------ | -------------------------------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, então a neblina e o horizonte são pretos                                                                   |
| `sky.renderClouds`                   | `false`                                                                                                              |
| `sky.sunriseColors`                  | `false`, um cinturão não tem pôr do sol                                                                              |
| `sky.sun`, `sky.bodies`, `sky.stars` | O céu de asteroides do próprio Galacticraft é desenhado: um pequeno sol branco, sem lua e um campo de estrelas denso |
| `time.dayLength`                     | Sem dia: o sol fica parado no horizonte e é sempre dia                                                               |

Definir qualquer uma das chaves `sun`, `bodies` ou `stars` desenha o céu do pacote em seu lugar, e `sky.renderSky` como `false` continua sem desenhar nenhum. Definir `time.dayLength`, mesmo como `24000`, ou `sky.fixedTime` dá ao cinturão um dia próprio.

### Estações espaciais

*corpos do Galacticraft*

`<namespace>/dimensions/*.json`

Um arquivo de dimensão cujo bloco `galacticraft` tem `kind: "station"` permite que os jogadores construam uma estação espacial em órbita de qualquer planeta ou lua que um foguete alcance, inclusive de outro mod, a menos que já tenha uma estação espacial própria, pelo próprio botão do mapa do Galacticraft e pela sua própria dimensão de órbita. O arquivo é o tipo de estação, não uma estação: cada estação que um jogador constrói é uma dimensão própria, que o Galacticraft cria e mantém.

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

| Chave       | Obrigatória | Valor                              | Padrão                                       | O que faz                                                                                                                                                                                                                                                                                       |
| ----------- | ----------- | ---------------------------------- | -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | sim         | `station`                          |                                              | Faz do arquivo uma estação                                                                                                                                                                                                                                                                      |
| `parent`    | sim         | nome                               |                                              | O planeta ou lua que ela orbita: qualquer um alcançável, inclusive de outro mod, que não tenha uma estação espacial própria. A estação de uma lua orbita a lua no mapa e aparece quando a lua está selecionada                                                                                  |
| `tier`      | não         | int                                | o do pai                                     | O nível de foguete que alcança a estação                                                                                                                                                                                                                                                        |
| `showName`  | não         | booleano                           | `false`                                      | `true`: o mapa lista cada estação sob o `name` deste arquivo onde o Galacticraft escreve `Station: <owner>`; a linha do dono permanece. Uma estação que o dono renomeou mantém o nome do dono. `false`: o mapa mostra só a linha `Station: <owner>` do Galacticraft, sem o `name` deste arquivo |
| `recipe`    | não         | objeto de ingrediente e quantidade | a receita de estação do próprio Galacticraft | Quanto custa construir uma. Um ingrediente é um nome do dicionário de minérios, `modid:item` ou `modid:item:meta`                                                                                                                                                                               |
| `checklist` | não         | lista de textos                    | nenhum                                       | Chaves de checklist do Galacticraft mostradas antes do lançamento                                                                                                                                                                                                                               |

As outras [chaves de mapa](#chaves-de-mapa) posicionam a estação no mapa. Nada mais do bloco `galacticraft` se aplica: uma estação usa o ar, a gravidade e a chegada que o próprio Galacticraft define para estações.

Fora do bloco, uma estação lê estas chaves de dimensão e nenhuma outra, exceto `physics`:

| Chave                                                           | Sem ela                                               |
| --------------------------------------------------------------- | ----------------------------------------------------- |
| `id`                                                            | Obrigatória. A estação usa este id e o seguinte       |
| `sky.skyColor`, `sky.fogColor`                                  | As cores de órbita do Galacticraft                    |
| `sky.starBrightness`                                            | As estrelas de órbita do Galacticraft                 |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | O céu de órbita do Galacticraft, com o seu pai abaixo |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                |
| `time.dayLength`                                                | `24000`                                               |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Aplicado a toda estação do arquivo, veja abaixo       |

A linha `physics` é a única exceção a “nenhuma outra”: o código de física procura a dimensão de uma estação pelo arquivo da estação, então toda estação construída a partir do arquivo recebe os valores de `physics`.

**Ids.** `id` e `id + 1` são ids de tipo de dimensão, não a dimensão da estação; ambos precisam estar livres. Cada estação construída recebe o próximo id de dimensão livre no momento em que é construída, e o Galacticraft guarda esse id, o dono e o nome da estação no save do mundo, então a estação volta com o mesmo id após uma reinicialização. A pasta dela no save é a do Galacticraft, `DIM_SPACESTATION<id>`.

**Um tipo de estação por corpo.** Um planeta ou lua que já tem uma estação, de outro pacote ou outro mod, a mantém: a segunda não é registrada, e o log avisa.

### GalaxySpace e ExtraPlanets

*corpos do Galacticraft*

`<namespace>/celestial/*.json` e o bloco `galacticraft` de `<namespace>/dimensions/*.json`

Dois complementos do Galacticraft leem de um corpo mais do que o Galacticraft lê. Um objeto `galaxyspace`, em um planeta ou lua de `celestial/`, na `star` de um sistema ou no bloco `galacticraft` de uma dimensão, tem efeito quando o GalaxySpace está instalado. Um objeto `extraplanets`, somente no bloco `galacticraft` de uma dimensão, tem efeito quando o ExtraPlanets está instalado. Sem o complemento, o seu objeto não faz nada e o log avisa uma vez para o corpo, que ainda é criado como um corpo comum do Galacticraft. Um planeta pode orbitar um sistema do GalaxySpace, como `tauceti`, `barnards`, `acentauri` ou `proxima`, com ou sem esses objetos.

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

A `gravity` e o `dayLength` de uma dimensão também são o que o GalaxySpace mostra para o corpo e usa nele; não precisam de chave própria.

| Chave de `galaxyspace` | Obrigatória | Valor                                                                                            | Padrão                           | O que faz                                                                                                                                                                                                          |
| ---------------------- | ----------- | ------------------------------------------------------------------------------------------------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pressure`             | não         | float                                                                                            | `0`                              | Pressão do ar. Acima de `10` causa náusea, acima de `25` lentidão, acima de `35` cegueira e acima de `45` dano, a menos que a armadura do GalaxySpace ou a sua config o impeça                                     |
| `radiation`            | não         | booleano                                                                                         | `false`                          | `true`: radiação solar se acumula em um jogador sob a luz do dia e céu aberto, a menos que a sua armadura o proteja. `false`: nenhuma radiação solar se acumula                                                    |
| `class`                | não         | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | nenhum                           | A classe de planeta que o mapa e o livro-guia do GalaxySpace mostram                                                                                                                                               |
| `orbitEccentricity`    | não         | `[x, y]`                                                                                         | `[0, 0]`                         | Estica a órbita que o mapa do GalaxySpace desenha ao longo de cada eixo. `0` ou menos deixa esse eixo redondo                                                                                                      |
| `orbitOffset`          | não         | `[x, y]`                                                                                         | `[0, 0]`                         | Move o centro dessa órbita                                                                                                                                                                                         |
| `freezeBlocks`         | não         | booleano                                                                                         | `true`                           | `true`: o metano líquido e o hélio-hidrogênio do GalaxySpace colocados fora de ar selado viram fogo sob calor intenso ou somem sob frio intenso; a água nunca é alterada. `false`: esses fluidos não são alterados |
| `thermalVariation`     | não         | float                                                                                            | `0`                              | Quanto o nível térmico oscila entre o meio-dia e a meia-noite, como uma fração de `atmosphere.temperature`, ou por esse valor quando ela é `0`. Precisa do sistema térmico avançado do GalaxySpace                 |
| `solarWind`            | não         | float                                                                                            | o tamanho da estrela ao quadrado | Produção dos painéis de vento solar do GalaxySpace aqui                                                                                                                                                            |
| `weather`              | não         | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | nenhum                           | Uma tempestade que vem e vai. Uma tempestade de poeira fere quem estiver sob céu aberto, a chuva de meteoros faz cair meteoros, uma tempestade de raios faz cair raios                                             |
| `weatherFrequency`     | não         | float                                                                                            | `1`                              | Raridade da tempestade de raios: cerca de um raio a cada (valor × 100) verificações, então quanto maior o valor, mais rara; abaixo de 0,01 não há nenhum. Só com `weather` `LIGHTNING_STORM`                       |
| `starType`             | não         | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | nenhum                           | O tipo de uma estrela, mostrado no mapa do GalaxySpace                                                                                                                                                             |
| `starColor`            | não         | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, ou uma classe `M1` a `O3`      | nenhum                           | A classe de cor de uma estrela, mostrada no mapa do GalaxySpace                                                                                                                                                    |
| `auraColor`            | não         | cor hex                                                                                          | a cor de `starColor`             | A cor do brilho em volta de uma estrela no mapa do GalaxySpace, no lugar da cor de `starColor`                                                                                                                     |
| `habitableZone`        | não         | `[distance, width]`                                                                              | `[0, 0]`                         | A faixa ao redor de uma estrela que o mapa do GalaxySpace marca como habitável                                                                                                                                     |

`starType`, `starColor`, `auraColor` e `habitableZone` são lidos apenas na `star` de um sistema ou em um subsistema, e `orbitEccentricity` e `orbitOffset` também em um subsistema; os demais, apenas em um planeta ou lua. O GalaxySpace desenha as suas tempestades por planeta, então a tempestade de um pacote age, mas não mostra um céu próprio.

| Chave de `extraplanets` | Obrigatória | Valor                                                          | Padrão                                            | O que faz                                                                                                                                                      |
| ----------------------- | ----------- | -------------------------------------------------------------- | ------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`              | não         | int, `0` a `100`                                               | nenhum                                            | Pressão do ExtraPlanets. Acima de `0` fere um jogador sem traje espacial do ExtraPlanets e aparece no seu HUD                                                  |
| `radiation`             | não         | int, `0` a `100`                                               | o padrão do ExtraPlanets para outros complementos | Radiação do ExtraPlanets, que se acumula em um jogador cujo nível de traje não a cobre                                                                         |
| `temperatureDay`        | não         | float                                                          | `atmosphere.temperature`                          | O nível térmico de dia, na escala do ExtraPlanets, que vai de cerca de `-140` a `100`. Precisa da opção de isolamento térmico dos níveis 3 e 4 do ExtraPlanets |
| `temperatureNight`      | não         | float                                                          | `temperatureDay`                                  | O nível térmico de noite                                                                                                                                       |
| `lander`                | não         | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | o lander do Galacticraft                          | O lander do ExtraPlanets em que um jogador desce, onde `landing` é `lander`                                                                                    |

### Alterar os corpos de outro mod

*corpos do Galacticraft*

`<namespace>/celestial/*.json`

Um arquivo com `kind` `override` altera a aparência no mapa de um corpo que o Galacticraft ou outro mod já registrou, em vez de adicionar um. Ele é aplicado depois que todos os mods carregam, então também alcança os planetas do próprio Galacticraft, que terminam a configuração tarde. Sem o Galacticraft, o arquivo é ignorado.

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

| Chave         | Obrigatória | Valor                                     | Padrão                       | O que faz                                                                                                                                            |
| ------------- | ----------- | ----------------------------------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sim         | `override`                                |                              | Faz do arquivo uma alteração em um corpo que já existe                                                                                               |
| `body`        | sim         | chave de tradução                         |                              | O corpo a alterar, na forma de chave do Galacticraft, como `star.sol` ou `planet.saturn`                                                             |
| `icon`        | não         | caminho de textura                        | o do próprio corpo           | A imagem no mapa                                                                                                                                     |
| `ring`        | não         | caminho de textura                        | o do próprio corpo, se tiver | Apenas planeta ou lua. Uma imagem só do anel, na forma que a chave de mapa `ring` aceita. É desenhada no lugar de qualquer anel que o corpo já tenha |
| `ringSize`    | não         | float                                     | `2.5`                        | A largura do anel como múltiplo da largura do corpo no mapa                                                                                          |
| `ringFront`   | não         | texto                                     | `bottom`                     | Qual metade da imagem `ring` passa na frente do corpo, como na chave de mapa `ringFront`                                                             |
| `galaxyspace` | não         | objeto                                    |                              | `starType`, `starColor` e `auraColor`, lidos como em [GalaxySpace e ExtraPlanets](#galaxyspace-e-extraplanets). Precisam do GalaxySpace              |
| `requires`    | não         | lista de ids de mod ou namespaces de pack | nenhum                       | O arquivo é ignorado a menos que todos estejam presentes                                                                                             |

O `body` é a chave do nome do corpo: `star.<name>` para a estrela principal de um sistema, `planet.<name>`, `moon.<name>` ou `satellite.<name>`. Os corpos do próprio Galacticraft são `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (módulo Asteroids), `moon.moon` e `satellite.spacestation.overworld`. Maiúsculas e minúsculas não importam, então `planet.saturn` também encontra o `Saturn` do ExtraPlanets. Todo corpo com essa chave é alterado, e uma chave que não corresponde a nenhum é registrada como erro. O `starType` e o `starColor` de uma estrela substituem apenas esses valores e mantêm o resto do que o GalaxySpace guarda dela, como a zona habitável.

O nome de um corpo e o texto do seu painel de informações não são definidos aqui. Eles vêm das chaves de lang `<type>.<name>` e `gui.message.<name>.<line>.<0 or 1>.name`, em que a linha é `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` ou `meansurfacetemp`. Um arquivo de lang no pack os sobrescreve como qualquer outro. Ao contrário de `body`, uma chave de lang mantém as maiúsculas e minúsculas com que o mod registrou o corpo: o Mercury do ExtraPlanets é `planet.Mercury`.

O que aparece onde:

| Alteração | Mapa do Galacticraft | Mapa do GalaxySpace                                        | Mapa do ExtraPlanets                             |
| --------- | -------------------- | ---------------------------------------------------------- | ------------------------------------------------ |
| `icon`    | sim                  | sim, e a lista de galáxias lê o ícone da estrela principal | sim                                              |
| aura      | não                  | sim                                                        | não                                              |
| anel      | sim                  | sim, no lugar do anel que o GalaxySpace desenha            | sim, no lugar do anel que o ExtraPlanets desenha |

Um override deixa algumas coisas como estão: a descrição de um corpo nos mapas do GalaxySpace e do ExtraPlanets, que eles calculam a partir dos próprios dados, a aura de um buraco negro, que continua invisível, e a cor da linha da órbita. Um anel não pode ser removido, apenas substituído. O céu que um jogador vê dentro da dimensão de outro mod é desenhado por esse mod, então só um arquivo do pack no mesmo caminho de asset da textura do próprio mod o alcança.

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](05-creatures-and-hazards-2.md) · [Próximo →](06-the-world-2.md)
