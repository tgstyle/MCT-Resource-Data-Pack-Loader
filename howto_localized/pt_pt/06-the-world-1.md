[Índice](../../HOWTO.md#português-portugal) · [← Anterior](05-creatures-and-hazards-2.md) · [Seguinte →](06-the-world-2.md)

# O mundo

## Modelos de mundo

*o mundo*

`<namespace>/worldtemplates/*.json`

O caminho do ficheiro é o nome do modelo, que a opção de config `worldTemplate` pode indicar para o escolher diretamente.

Reúne a forma de um mundo num único ficheiro, para que um pacote entregue um mundo inteiro de uma só vez.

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

| Chave        | Obrigatório | Valor                                                                          | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------ | ----------- | ------------------------------------------------------------------------------ | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | não         | texto                                                                          | o nome do ficheiro | Mostrado no registo e nos relatórios                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `default`    | não         | nome de bioma ou `void`                                                        | `void`             | O que preenche um bioma que o bloqueio removeu                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `roles`      | não         | objeto de função para bioma                                                    | nenhum             | Biomas que preenchem funções específicas, como oceano ou rio                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structures` | não         | objeto de [nome de estrutura](11-reference.md#listas-de-valores) para booleano | nenhum             | Estruturas vanilla com `true` ou `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `settings`   | não         | objeto                                                                         | nenhum             | As definições que o modelo dá a este mod, como `oreWhitelist` ou `pregenOnNewWorld`. `pregenRuns` corre quando uma pré-geração termina e `resetRuns` quando uma reposição corre. Cada um aceita um id de função, ou um objeto com `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função corre primeiro e depois o script, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição); um script que falha é registado e não altera nada |
| `dimensions` | não         | lista de ids ou nomes                                                          | todas as dimensões | A que dimensões se aplica, por id ou `namespace:name` de um ficheiro de dimensão do pacote                                                                                                                                                                                                                                                                                                                                                                                                    |
| `gameRules`  | não         | objeto de id de dimensão para regras                                           | nenhum             | Regras de jogo por id de dimensão, como em [Regras do jogo](#regras-do-jogo), colocadas sob os ficheiros `gamerules`. Só contam as dimensões que a lista `dimensions` do modelo abrange                                                                                                                                                                                                                                                                                                       |

Uma definição que vai em `settings` existe apenas ali: a configuração não tem chave para ela. Uma chave no nível superior que não está na tabela, e um nome em `settings` que não é uma definição, são registados como aviso, para cada modelo que um pacote traz e não só para o ativo, para que um erro de escrita apareça logo. Quando um grupo `control` está em `global` ou `off`, o log diz que as definições do modelo ativo não são lidas para ele.

O modelo ativo é decidido pela opção de config `worldTemplate`. Deixada em `auto`, vence o pacote de maior prioridade que entregar um, pela mesma ordem que tudo o resto segue. Indicar aí um modelo escolhe-o diretamente.

## Regras do jogo

*o mundo*

`<namespace>/gamerules/*.json`

O nome do ficheiro és tu quem escolhe, só a pasta é lida, e vários ficheiros acumulam-se.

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

Cada chave é o id do mundo a que as regras pertencem: `0` para a Superfície, `-1` para o Nether, `1` para o End, e o que um mod usar para os seus. Os valores são texto, como no comando `/gamerule`, por isso `"false"` em vez de `false`. Aplicam-se a mundos novos. Um ficheiro de dimensão traz as mesmas regras num bloco `gameRules`, que só se aplica a esse mundo. Uma regra alterada no jogo, pelo `/gamerule` de um operador ou por outro mod, é guardada com o mundo e prevalece sobre o valor do pacote depois de um reinício; repô-la no valor do pacote descarta a alteração guardada. O `gameRules` de um modelo de mundo fica por baixo destes ficheiros, e o `gameRules` de um ficheiro de dimensão fica por cima deles. O `rules.gameRules` de um ambiente sobrepõe-se a todos eles enquanto estiver ativo; uma alteração de `/gamerule` feita por um operador vence todos os valores do pacote e mantém-se nas mudanças de ambiente, mesmo quando é reposta no valor do pacote, até o pacote deixar de sobrepor essa regra à dimensão.

## Biomas

*o mundo*

`<namespace>/biomes/*.json`

O caminho do ficheiro é o nome de registo do bioma, pelo que `mypack/biomes/ruby_forest.json` regista `mypack:ruby_forest`. `name` é apenas o que é mostrado ao jogador.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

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

| Chave       | Obrigatório | Valor                                         | Predefinição              | O que faz                                                                                                                                                                                                                                                               |
| ----------- | ----------- | --------------------------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto                                         | o nome do ficheiro        | Nome mostrado ao jogador                                                                                                                                                                                                                                                |
| `id`        | não         | número inteiro                                | atribuído automaticamente | Id fixo do bioma. Só o definas se precisares que seja estável                                                                                                                                                                                                           |
| `inherits`  | não         | nome do ficheiro (`ns:caminho` ou `caminho`)  | nenhum                    | Parte de outro ficheiro de bioma e substitui o que mudar. Os biomas do vanilla são nomeados com `baseBiome`                                                                                                                                                             |
| `types`     | não         | lista de tipos do dicionário                  | estimados                 | Regista o bioma sob estes tipos, como `FOREST`, `COLD`, `WET` ou `NETHER`, para que outros mods o encontrem. Se forem omitidos, o Forge estima-os da melhor forma a partir do número de árvores, da altura, da temperatura, da precipitação e do bloco do solo do bioma |
| `baseBiome` | não         | nome de bioma                                 | nenhum                    | Um bioma existente de onde copiar definições                                                                                                                                                                                                                            |
| `requires`  | não         | lista de ids de mods ou namespaces de pacotes | nenhum                    | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                                                                                               |

### Clima

*biomas*

| Chave         | Obrigatório | Valor                 | Predefinição | O que faz                                                  |
| ------------- | ----------- | --------------------- | ------------ | ---------------------------------------------------------- |
| `temperature` | não         | número decimal        | `0.5`        | Abaixo de 0.15 neva, acima de 1.0 é quente como um deserto |
| `rainfall`    | não         | número decimal, 0 a 1 | `0.5`        | Quão húmido é                                              |
| `rain`        | não         | booleano              | `true`       | Se há meteorologia de todo: `true` há, `false` nunca há    |
| `snow`        | não         | booleano              | `false`      | `true`: a chuva cai como neve. `false`: não cai            |

### Solo e cores

*biomas*

| Chave             | Obrigatório | Valor           | Predefinição  | O que faz                                                                      |
| ----------------- | ----------- | --------------- | ------------- | ------------------------------------------------------------------------------ |
| `baseHeight`      | não         | número decimal  | `0.1`         | Altura do terreno. O nível do mar é 0, as planícies 0.125                      |
| `heightVariation` | não         | número decimal  | `0.2`         | Quão acidentado é                                                              |
| `topBlock`        | não         | nome de bloco   | relva         | O bloco da superfície                                                          |
| `fillerBlock`     | não         | nome de bloco   | terra         | Logo abaixo da superfície                                                      |
| `stoneBlock`      | não         | nome de bloco   | pedra         | A maior parte do solo                                                          |
| `waterColor`      | não         | cor hexadecimal | `FFFFFF`      | Tonalidade da água                                                             |
| `grassColor`      | não         | cor hexadecimal | do clima      | Tonalidade da relva, no lugar da cor que a temperatura e a precipitação dariam |
| `foliageColor`    | não         | cor hexadecimal | do clima      | Tonalidade das folhas, do mesmo modo                                           |
| `snowColor`       | não         | cor hexadecimal | a da dimensão | Tonalidade da neve no chão, sobrepondo-se ao `snowColor` da dimensão           |

### Decoração e spawns

*biomas*

| Chave               | Obrigatório | Valor                                                                                              | Predefinição         | O que faz                                                                                                                                                                                                                                                                                                                                                               |
| ------------------- | ----------- | -------------------------------------------------------------------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | não         | objeto                                                                                             | contagens do vanilla | Contagens por chunk. Os nomes que lê são `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` e `waterlily`, mais `falls`, em que acima de zero significa que são gerados lagos e nascentes, e `extratreechance`, a probabilidade percentual de mais uma árvore. Qualquer outro nome é registado e ignorado |
| `spawns`            | não         | lista de objetos                                                                                   | lista do vanilla     | Ver abaixo                                                                                                                                                                                                                                                                                                                                                              |
| `keepDefaultSpawns` | não         | booleano                                                                                           | `false`              | `true`: mantém a lista do vanilla ao lado da tua. `false`: só a tua é usada                                                                                                                                                                                                                                                                                             |
| `spawnChance`       | não         | número decimal, abaixo de 1                                                                        | `0.1`                | A probabilidade de ser colocada mais uma manada quando o terreno é criado pela primeira vez. O jogo continua a sortear enquanto tiver sucesso, pelo que 1 nunca pára e enche o mundo até acabar o espaço. Qualquer valor igual ou superior a 0.99 é recusado e é usado 0.99                                                                                             |
| `spawnRates`        | não         | objeto de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` para um multiplicador | nenhum               | Com que frequência surgem aqui mobs hostis, no lugar das definições globais. Ver abaixo                                                                                                                                                                                                                                                                                 |

Uma entrada de spawn aceita `entity` (obrigatória), `type` (`creature`, um dos [tipos de criatura](11-reference.md#listas-de-valores)), `weight` (`10`), `min` (`1`) e `max` (`min`).

`spawnRates` trata apenas de mobs hostis, e de mais nada. Aceita quatro chaves e nenhuma outra: `surfaceDay` e `surfaceNight` para onde o céu se pode ver, `undergroundDay` e `undergroundNight` para onde não se pode. Cada uma é um multiplicador da frequência com que um mob hostil pode aparecer: `1` é a taxa normal, `0` impede-os por completo, abaixo de 1 reduz algumas tentativas, e acima de 1 deixa passar tentativas que o jogo, de outro modo, teria recusado, pelo que `2` é o dobro. Uma chave omitida significa que o bioma não decide, e é usada a definição global para essa hora e esse lugar. Qualquer outra coisa escrita aqui não é uma chave e é ignorada, pelo que uma taxa com o nome de um tipo de criatura não faz absolutamente nada.

### Editar um bioma existente

*biomas*

Um ficheiro de bioma com o nome de um bioma já registado, como `minecraft/biomes/plains.json` para `minecraft:plains`, não define um bioma novo. Altera o que existe. Qualquer bioma registado pode ser editado, incluindo o de outro mod. Um ficheiro com o nome de um bioma não registado do `minecraft` ou de um mod carregado regista um erro no log e é ignorado.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Chave        | Obrigatório | Valor            | Predefinição | O que faz                                                                                                                                                                                                                                             |
| ------------ | ----------- | ---------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | não         | lista de objetos | nenhum       | Entradas acrescentadas às listas de spawn do bioma. O que o bioma já cria mantém-se, e `keepDefaultSpawns` não tem efeito aqui                                                                                                                        |
| `decoration` | não         | objeto           | como estava  | Define as contagens por chunk que indica, com os mesmos nomes de um bioma novo. Uma contagem que não indica mantém o seu valor. `pumpkins`, `desertwells`, `ice`, `fossils` e `rocks` são para um bioma novo e são registados no log e ignorados aqui |

Qualquer outra chave é para um bioma novo e é registada no log e ignorada aqui.

### Onde gera

*biomas*

| Chave         | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                            |
| ------------- | ----------- | ---------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------- |
| `placement`   | não         | objeto                                   | nenhum       | Onde é gerado. Ver abaixo                                                                            |
| `villageType` | não         | `oak`, `sandstone`, `acacia` ou `spruce` | nenhum       | Com que é construída uma aldeia que fique aqui. Vazio, constrói com carvalho, como faria sem a chave |

`placement`:

| Chave          | Obrigatório | Valor          | Predefinição | O que faz                                                          |
| -------------- | ----------- | -------------- | ------------ | ------------------------------------------------------------------ |
| `climate`      | não         | texto          | nenhum       | A que grupo climático do vanilla se junta                          |
| `weight`       | não         | número inteiro | `10`         | Com que frequência é escolhido em relação aos vizinhos             |
| `villages`     | não         | booleano       | `false`      | `true`: podem ser geradas aldeias. `false`: não são geradas        |
| `villageSpawn` | não         | booleano       | `true`       | `true`: podem surgir aldeões nelas. `false`: não surgem            |
| `strongholds`  | não         | booleano       | `false`      | `true`: podem ser geradas fortalezas. `false`: não são geradas     |
| `playerSpawn`  | não         | booleano       | `false`      | `true`: o spawn do mundo pode ser colocado aqui. `false`: não pode |

### Faixas de altura e ilhas flutuantes

*biomas*

| Chave          | Obrigatório | Valor                      | Predefinição         | O que faz                                                                                                                                                                                                                                                                                                                                          |
| -------------- | ----------- | -------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | não         | número inteiro             | nenhum               | O menor y que este bioma domina como bioma 3D. Definir qualquer uma das alturas transforma o bioma numa faixa: a coluna mantém o seu próprio bioma fora dela, e dentro dela cada célula de 4 por 4 por 4 do mundo indica este. Apenas em mundos rubic, e aplicado à medida que o terreno é criado, pelo que o terreno existente mantém o que tinha |
| `maxHeight`    | não         | número inteiro             | nenhum               | O maior y dessa faixa                                                                                                                                                                                                                                                                                                                              |
| `replaces`     | não         | lista de nomes de biomas   | todos os biomas      | Restringe a faixa às colunas cujo bioma próprio é indicado aqui, de modo que uma faixa alpina possa ficar sobre montanhas e mais nada                                                                                                                                                                                                              |
| `skyStone`     | não         | nome de bloco              | a definição do mundo | O bloco de que as ilhas flutuantes são feitas, sob a superfície, onde este bioma se aplica. Numa faixa, `topBlock` e `fillerBlock` pintam com ele a superfície da ilha, pelo que uma faixa é a forma de dar a um troço de céu ilhas só suas                                                                                                        |
| `skyIslands`   | não         | número decimal, `-1` a `1` | a definição do mundo | O limiar das ilhas onde este bioma se aplica. Quanto mais baixo, mais terra se junta                                                                                                                                                                                                                                                               |
| `skyThickness` | não         | número decimal, `0` a `8`  | a definição do mundo | Quão sólidas são as ilhas onde este bioma se aplica                                                                                                                                                                                                                                                                                                |

### Crateras

*biomas*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Um objeto `craters` abre bacias redondas no solo onde quer que este bioma esteja, como a Lua é cheia de crateras. Sem ele, o bioma não tem nenhuma. As crateras fazem parte do terreno como é gerado pela primeira vez, colocadas a partir da seed do mundo, e o terreno que já existe mantém o que tinha. Uma cratera existe inteira ou não existe, nunca cortada no limite de um chunk: se uma cratera perto de uma aldeia se forma é decidido na primeira vez que qualquer um dos seus chunks é gerado e fica guardado no save, pelo que todos os chunks seguintes concordam, mesmo depois de reiniciar. Funcionam em todas as dimensões em que o bioma aparece, seja uma do mundo principal, do Nether, do End ou plana, tanto nas dimensões próprias de um pack como nas do vanilla, e não precisam de nenhum outro mod.

O bioma no meio de uma cratera decide se ela se forma e de que tamanho é, por isso uma cratera junto ao limite do bioma avança um pouco no bioma vizinho. A bacia é escavada da superfície do solo para baixo, mais funda no meio e subindo de forma íngreme até à borda, e depois a passagem de superfície do terreno corre por cima do fundo. Onde essa passagem coloca solo de bioma, como no mundo principal, o `topBlock` e o `fillerBlock` do bioma cobrem-no; o Nether, o End e uma dimensão plana não colocam nenhum, por isso aí o fundo é a pedra ou a camada por baixo. Debaixo de água ou de lava, a bacia enche-se desse líquido. Uma cratera nunca escava através do último bloco sólido de uma coluna.

Uma cratera nunca se forma a menos de 12 blocos de uma aldeia, das suas estradas, das ruas da cidade e das ligações ferroviárias, incluindo as que ainda faltam colocar, nem de um [mapa de estruturas](07-generating-the-world.md#mapas-de-estruturas), para que fiquem sobre o terreno para o qual foram planeados. Isto vale para as aldeias dos geradores do vanilla, do Biomes O' Plenty e do Realistic Terrain Generation.

| Chave       | Obrigatório | Valor                      | Predefinição | O que faz                                                                                         |
| ----------- | ----------- | -------------------------- | ------------ | ------------------------------------------------------------------------------------------------- |
| `chance`    | não         | número decimal, `0` a `1`  | `0.1`        | Qual a probabilidade de cada chunk conter o centro de uma cratera. `0` desliga as crateras        |
| `minRadius` | não         | número inteiro, `2` a `64` | `8`          | O menor raio de cratera, em blocos                                                                |
| `maxRadius` | não         | número inteiro, `2` a `64` | `16`         | O maior, nunca abaixo de `minRadius`. Cada cratera escolhe o raio de forma uniforme entre os dois |
| `depth`     | não         | número inteiro, `1` a `32` | `6`          | Quantos blocos de profundidade tem o meio da bacia. Em direção à borda fica mais rasa             |

### Temperatura por altura

*biomas*

**Temperatura por altura.** Um bioma arrefece à medida que sobe, o que põe neve no topo das montanhas e impede a chuva acima de uma linha. Três chaves de `terrain` movem essa curva, o que importa num mundo rubic, onde o solo pode ficar muito acima ou abaixo da altura que o jogo presume. As predefinições são o que o jogo faz, pelo que um pacote que as deixe em paz não muda nada.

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

| Chave                          | Valor          | Predefinição | O que faz                                                                                                                                             |
| ------------------------------ | -------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | número inteiro | `64`         | A altura a partir da qual a curva é medida. Nessa altura ou abaixo dela, um bioma indica a sua própria `temperature` sem alterações                   |
| `biomeTemperatureHeightFactor` | número decimal | `-0.001667`  | Quanto a temperatura varia por cada bloco acima dessa altura, os 0.05 em 30 blocos do próprio jogo. Negativo arrefece com a altitude, positivo aquece |
| `biomeTemperatureScaleMaxY`    | número inteiro | `256`        | A altura em que a curva termina, para que um mundo mais alto do que o do próprio jogo não continue a arrefecer até ao seu teto                        |

## Dimensões

*o mundo*

`<namespace>/dimensions/*.json`

O caminho do ficheiro dá nome à dimensão para `suffix`, cuja predefinição é `DIM_<name>`. A própria dimensão é encontrada pelo seu `id`, que é o número a que tudo o resto se refere.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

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

| Chave        | Obrigatório | Valor                                         | Predefinição | O que faz                                                                           |
| ------------ | ----------- | --------------------------------------------- | ------------ | ----------------------------------------------------------------------------------- |
| `id`         | sim         | número inteiro                                |              | O id da dimensão. Não pode colidir com o de outro mod                               |
| `suffix`     | não         | texto                                         | `DIM_<name>` | A pasta da gravação                                                                 |
| `inherits`   | não         | nome do ficheiro (`ns:caminho` ou `caminho`)  | nenhum       | Parte de outro ficheiro de dimensão e substitui o que mudar                         |
| `keepLoaded` | não         | booleano                                      | `false`      | `true`: mantém-na carregada quando não está lá ninguém. `false`: não fica carregada |
| `gameRules`  | não         | objeto                                        | nenhum       | Regras que se aplicam apenas aqui                                                   |
| `darkDamage` | não         | objeto                                        | nenhum       | Fere os jogadores parados no escuro. Ver [Dano por escuridão](#dano-por-escuridão)  |
| `skyEvents`  | não         | lista de objetos                              | nenhum       | Estrelas cadentes e meteoros. Ver [Eventos do céu](#eventos-do-céu)                 |
| `requires`   | não         | lista de ids de mods ou namespaces de pacotes | nenhum       | O ficheiro é ignorado a menos que todos estejam presentes                           |

### Dimensões existentes

*dimensões*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Um ficheiro cujo `id` é o de uma dimensão que já existe, como `0` para a Superfície, `-1` para o Nether, `1` para o End ou uma dimensão que outro mod registe, altera essa dimensão em vez de acrescentar uma. Todas as chaves que o ficheiro escreve aplicam-se aí, e todas as que omite mantêm o comportamento próprio da dimensão, pelo que os seus dados de nível e chunks ficam como estão e uma gravação existente continua a carregar.

Com o Galacticraft carregado, os planetas e luas que ele e os seus addons colocam no mapa também contam como existentes, embora o Galacticraft só os registe quando o mundo arranca, pelo que `-28` altera a Lua. O tipo de dimensão de uma estação espacial altera cada estação desse tipo e nenhuma outra: `-27` cobre as estações da Superfície, e as estações mantidas carregadas são `-26`, que precisa de um ficheiro próprio. O id de uma estação específica é escolhido por mundo, pelo que não pode ser indicado, e `keepLoaded` num ficheiro de tipo de estação não faz nada.

`terrain.type` troca o gerador, pelo que os chunks gerados a partir daí vêm dele, e `generatorOptions` e `structures` aplicam-se juntamente com ele (para `overworld`, `generatorOptions` é o objeto JSON das [chaves de generatorOptions](09-control-2.md#as-chaves-de-generatoroptions); uma predefinição de mundo superplano mantém o seu próprio formato); sem `terrain.type`, esses dois são ignorados e o registo di-lo. Um bloco `biomes` altera os biomas dos chunks gerados a partir daí. `suffix` é ignorado, já que a pasta da gravação continua a ser a da própria dimensão. A linha `dimensions.existing` do resumo lista todos os ficheiros aplicados desta forma.

Um `sun` ou `moon` que defina apenas uma `texture` troca a imagem no céu da própria dimensão, e a lua mantém as suas fases. Definir `bodies`, `stars`, `sun.size`, `moon.size` ou `moon.phases` como `false` substitui todo o céu pelo [do próprio RDPL](#o-renderizador-do-céu).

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

| Chave              | Obrigatório | Valor                                                | Predefinição      | O que faz                                                                                                                                                                       |
| ------------------ | ----------- | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | não         | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Que gerador a constrói                                                                                                                                                          |
| `generatorOptions` | não         | texto                                                | nenhum            | A cadeia de texto do gerador: para `overworld`, o JSON das [chaves seguintes](09-control-2.md#as-chaves-de-generatoroptions); para `flat`, uma predefinição de mundo superplano |
| `structures`       | não         | booleano                                             | `true`            | Se as estruturas vanilla são geradas: `true` são, `false` não são                                                                                                               |
| `fillBlock`        | não         | id de bloco                                          | `minecraft:stone` | Para `cave`, a rocha de que o mundo é feito. Os minérios vanilla só substituem pedra, por isso outro bloco não recebe nenhum                                                    |
| `seaLevel`         | não         | número inteiro, de 0 a 255                           | `32`              | Para `cave`, todo o espaço aberto abaixo deste nível é mar. `0` não deixa mar                                                                                                   |
| `seaFluid`         | não         | id de fluido                                         | `minecraft:water` | Para `cave`, o fluido de que é feito o mar                                                                                                                                      |
| `waterLakeChance`  | não         | inteiro, 0 ou mais                                   | `0`               | Em `cave`, a probabilidade de um lago de água em cada chunk: `10` é 1 em 10, `1` é um em cada chunk. `0` não gera nenhum                                                        |
| `lavaLakeChance`   | não         | inteiro, 0 ou mais                                   | `0`               | Em `cave`, o mesmo para um lago de lava. Um simples 1 em N, ao contrário do `lavaLakeChance` de `generatorOptions`                                                              |
| `dungeonAttempts`  | não         | int, 0 ou mais                                       | `0`               | Em `cave`, quantas vezes por chunk se tenta uma masmorra vanilla. A maioria das tentativas não encontra espaço e não põe nada; o overworld tenta `8`                            |

`cave` constrói um mundo fechado com 256 blocos de altura: a bedrock fecha o chão e o teto, cada um com uma a cinco camadas de espessura, ao acaso, e tudo o que fica entre eles é `fillBlock`, aberto pelas grutas e túneis próprios do RDPL. `generatorOptions` não faz nada para ele. Com `structures` a `true`, as minas atravessam a rocha.

Os lagos e as masmorras são colocados antes da decoração própria do bioma, e um `waterlakes`, `lavalakes` e `dungeons` de um modelo de mundo, nas [definições de estrutura](#modelos-de-mundo), continuam a desligá-los. Estalactites e estalagmites não precisam de chave de terreno: dois [entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen) `spire` cujo `dimensions` indica a caverna, um com `"snap": "ceiling"` e `"hanging": true`, outro com `"snap": "floor"`, ambos com `"replace": ["minecraft:air"]` e `attempts` como a contagem por chunk, como no [exemplo da pedra pingada](06-the-world-2.md#regiões-de-cavernas).

### O bloco `biomes`

*dimensões*

| Chave       | Obrigatório  | Valor                       | Predefinição       | O que faz                                                                                                                                                                  |
| ----------- | ------------ | --------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | não          | `inherit`, `single`, `list` | `inherit`          | `inherit` usa o mapa de biomas normal, `single` usa um só bioma em toda a parte, `list` distribui pela dimensão os biomas de `biomeList`, tal como o mapa de biomas normal |
| `biome`     | com `single` | nome de bioma               | `minecraft:plains` | Que bioma é esse                                                                                                                                                           |
| `biomeList` | com `list`   | lista de nomes de biomas    | nenhum             | Os únicos biomas que `list` usa, em regiões de tamanho e variedade comparáveis às do mapa normal                                                                           |

### O bloco `sky`

*dimensões*

| Chave              | Obrigatório | Valor                       | Predefinição | O que faz                                                                                                                                                                                                                                                                                      |
| ------------------ | ----------- | --------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | não         | booleano                    | `true`       | Se a luz do dia lá chega: `true` chega, `false` não chega                                                                                                                                                                                                                                      |
| `surfaceWorld`     | não         | booleano                    | `true`       | Se os mapas e as bússolas se comportam como na Superfície: `true` comportam-se, `false` não se comportam                                                                                                                                                                                       |
| `respawn`          | não         | booleano                    | `true`       | Se os jogadores renascem aqui: `true` renascem, `false` não renascem                                                                                                                                                                                                                           |
| `respawnDimension` | não         | número inteiro              | nenhum       | Onde renascem em alternativa                                                                                                                                                                                                                                                                   |
| `spawning`         | não         | booleano                    | `true`       | `true`: surgem mobs. `false`: não surgem                                                                                                                                                                                                                                                       |
| `nether`           | não         | booleano                    | `false`      | `true`: tratada como o Nether para portais e tetos. `false`: não é                                                                                                                                                                                                                             |
| `beds`             | não         | booleano                    | `true`       | `true`: as camas funcionam como normalmente. `false`: as camas explodem                                                                                                                                                                                                                        |
| `waterVaporizes`   | não         | booleano                    | `false`      | `true`: a água colocada vaporiza-se: os baldes e os dispensadores produzem vapor em vez de água, o gelo partido ou derretido não deixa nada, e a lava flui como no Nether. A água que já estava no mundo ou que foi feita pelo terreno mantém-se. `false`: a água colocada continua a ser água |
| `cloudHeight`      | não         | número inteiro              | `128`        | Onde ficam as nuvens                                                                                                                                                                                                                                                                           |
| `cloudColor`       | não         | cor hexadecimal             | nenhum       | Tonalidade das nuvens                                                                                                                                                                                                                                                                          |
| `cloudSpeed`       | não         | número decimal              | `1.0`        | Com que velocidade as nuvens se deslocam. `0` mantém-nas paradas, um valor negativo inverte-as                                                                                                                                                                                                 |
| `cloudLayers`      | não         | lista de objetos            | nenhum       | Várias camadas de nuvens. Ver [Nevoeiro, luz, nuvens e calor](#nevoeiro-luz-nuvens-e-calor)                                                                                                                                                                                                    |
| `groundLevel`      | não         | número inteiro              | `63`         | Nível do mar, usado para o horizonte e para as pesquisas de spawn                                                                                                                                                                                                                              |
| `movementFactor`   | não         | número decimal              | `1.0`        | Razão de distância em relação à Superfície. O Nether usa 8                                                                                                                                                                                                                                     |
| `fogColor`         | não         | cor hexadecimal ou `sample` | nenhum       | Tonalidade do nevoeiro ao meio-dia. Escurece à noite como o nevoeiro vanilla. `sample` mistura o céu com o solo à volta do jogador                                                                                                                                                             |
| `showFog`          | não         | booleano                    | `false`      | `true`: nevoeiro espesso, como no Nether. `false`: sem nevoeiro espesso                                                                                                                                                                                                                        |
| `fogDensity`       | não         | número decimal, 0 a 1       | `0.0`        | Quão espesso é o nevoeiro. `0` mantém a distância vanilla, `1` fecha-a até 8 blocos                                                                                                                                                                                                            |
| `fogGroundWeight`  | não         | número decimal, 0 a 1       | `0.5`        | Com `fogColor: sample`, quanto conta o solo em relação ao céu                                                                                                                                                                                                                                  |
| `skyColor`         | não         | cor hexadecimal             | nenhum       | Tonalidade do céu ao meio-dia. Escurece à noite e acinzenta com chuva e trovoada, como o céu vanilla                                                                                                                                                                                           |
| `fixedTime`        | não         | número inteiro, ticks       | nenhum       | Fixa a hora do dia                                                                                                                                                                                                                                                                             |
| `sunriseColors`    | não         | booleano                    | `true`       | Se o nascer e o pôr do sol são tingidos: `true` são, `false` não são                                                                                                                                                                                                                           |
| `ambientLight`     | não         | número decimal, 0 a 1       | `0.0`        | Luz mínima em toda a parte                                                                                                                                                                                                                                                                     |
| `darkness`         | não         | objeto                      | nenhum       | Retira o mínimo de luz para que os locais sem iluminação fiquem negros. Ver [Escuridão total](#escuridão-total)                                                                                                                                                                                |
| `nightVisionColor` | não         | cor hexadecimal             | nenhum       | Enquanto o jogador tem Visão Noturna, o céu e o nevoeiro tomam esta cor, desvanecendo-se à medida que o efeito acaba. Desenhado apenas no cliente                                                                                                                                              |
| `nightVisionFog`   | não         | true ou false               | `true`       | `true`: `nightVisionColor` pinta o nevoeiro tal como o céu. `false`: só o céu a usa, e o nevoeiro fica mais claro com Visão Noturna como no vanilla. Desenhado só no cliente                                                                                                                   |
| `lightSkyColor`    | não         | cor hexadecimal             | nenhum       | Tonalidade da luz do dia sobre blocos e mobs                                                                                                                                                                                                                                                   |
| `lightBlockColor`  | não         | cor hexadecimal             | nenhum       | Tonalidade da luz de tochas e de outra luz de blocos                                                                                                                                                                                                                                           |
| `skyFactor`        | não         | número decimal, 0 a 1       | `1.0`        | Quão brilhante parece a luz do dia. Desenhada apenas no cliente, pelo que o spawn de mobs não muda                                                                                                                                                                                             |
| `starBrightness`   | não         | número decimal, 0 a 1       | nenhum       | Quão brilhantes são as estrelas                                                                                                                                                                                                                                                                |
| `sunBrightness`    | não         | número decimal, 0 a 1       | `1.0`        | Quão brilhante é desenhado o sol                                                                                                                                                                                                                                                               |
| `moonBrightness`   | não         | número decimal, 0 a 1       | `1.0`        | Quão brilhante é desenhada a lua e, com `bodies`, todos os corpos que não definem o seu próprio `brightness`                                                                                                                                                                                   |
| `heat`             | não         | objeto                      | nenhum       | Uma cintilação de calor sobre a vista. Ver [Nevoeiro, luz, nuvens e calor](#nevoeiro-luz-nuvens-e-calor)                                                                                                                                                                                       |
| `renderSky`        | não         | booleano                    | `true`       | `true`: o céu, o sol, a lua e as estrelas são desenhados. `false`: nada desenha o céu, o sol, a lua nem as estrelas, ficando a cor do nevoeiro                                                                                                                                                 |
| `renderClouds`     | não         | booleano                    | `true`       | `true`: desenham-se nuvens. `false`: não se desenham nuvens                                                                                                                                                                                                                                    |
| `renderWeather`    | não         | booleano                    | `true`       | `true`: desenham-se chuva e neve. `false`: não se desenha chuva nem neve                                                                                                                                                                                                                       |
| `sun`              | não         | objeto                      | nenhum       | O teu próprio sol. Ver [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                                                         |
| `bodies`           | não         | lista de objetos            | nenhum       | Planetas e luas pendurados no céu. Ver [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                                         |
| `stars`            | não         | objeto                      | nenhum       | O teu próprio campo de estrelas. Ver [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                                           |

### O renderizador do céu

*dimensões*

Definir qualquer um de `sun`, `moon`, `bodies` ou `stars` troca o céu vanilla pelo do próprio RDPL, que desenha a mesma cúpula, o mesmo brilho do nascer do sol e o mesmo vazio que o vanilla, mas obtém o sol, os outros corpos e as estrelas do pacote. É desenhado apenas no cliente, e um servidor dedicado nunca o carrega. `renderSky: false` continua a prevalecer e não desenha nada, e `renderClouds: false` é como se faz um céu sem nuvens.

Sem `bodies`, a lua vanilla e as suas fases mantêm-se. Com `bodies`, a lista é tudo exceto o sol, pelo que uma lista vazia é um céu sem lua.

Um corpo ou o sol pode esperar pela investigação. Dá-lhe `gate`, o nome de uma [passagem](06-the-world-2.md#passagens), e fica fora do céu de um jogador até essa passagem estar aberta para ele. A passagem não precisa de `dimension`. Uma lista que um ambiente dá substitui a lista da dimensão, passagens incluídas.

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

`roll` roda o sol, a lua ou um corpo em torno do centro da própria imagem, no sentido horário tal como se vê, e `spin` mantém-no a rodar esses graus por segundo de tempo de jogo, somados a `roll`. A imagem mantém o ângulo em relação à trajetória que percorre. `tilt` afasta o sol ou a lua vanilla da trajetória do sol, para norte quando positivo, como `bodies[].tilt` faz com um corpo. O anel de um corpo não roda com a imagem, e o sol do céu próprio do AsmodeusCore não é rodado. As chaves de `moon` são ignoradas quando `bodies` está definido.

`sun.color` dá uma cor ao sol e `sun.auraColor` espalha à volta dele um brilho suave, uma névoa solar. Ambos se atenuam com a chuva e com `sunBrightness`, tal como o sol. Funcionam no céu vanilla de uma [dimensão existente](#dimensões-existentes), no céu da Superfície do AsmodeusCore e num [corpo do Galacticraft](#corpos-do-galacticraft), bem como no céu próprio do RDPL, e uma [janela de tempo](#o-bloco-time) pode alterá-los durante parte do dia. Um corpo pensado como estrela recebe o mesmo brilho e as mesmas linhas do sol.

| Chave                  | Obrigatório | Valor                              | Predefinição     | O que faz                                                                                                                                                                                                                                                                                                                |
| ---------------------- | ----------- | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sun.texture`          | não         | caminho da textura                 | o sol vanilla    | A imagem do sol                                                                                                                                                                                                                                                                                                          |
| `sun.size`             | não         | número decimal                     | `30`             | Metade da largura do sol a uma distância de 100. `0` esconde-o                                                                                                                                                                                                                                                           |
| `sun.color`            | não         | cor hexadecimal                    | branco           | Tonalidade do sol                                                                                                                                                                                                                                                                                                        |
| `sun.gate`             | não         | nome de passagem                   | nenhum           | Esconde o sol de cada jogador até esta passagem estar aberta para ele. Um nome que nenhuma passagem tem mostra o sol e regista um erro no log                                                                                                                                                                            |
| `sun.auraColor`        | não         | cor hexadecimal                    | nenhum           | Cor do brilho à volta do sol. Sem ela, não há brilho                                                                                                                                                                                                                                                                     |
| `sun.auraSize`         | não         | número decimal                     | `1.5`            | Raio do brilho como múltiplo de `sun.size`. `0` esconde-o. Sem efeito sem `sun.auraColor`                                                                                                                                                                                                                                |
| `sun.auraHorizon`      | não         | número decimal, graus              | `0`              | Quando definido, o brilho esbate-se com a altura do sol: total no horizonte e nulo a este número de graus acima dele. `0` mantém o brilho constante                                                                                                                                                                      |
| `sun.lineCount`        | não         | número inteiro, 0 a 64             | `0`              | Número de linhas finas que irradiam do sol, distribuídas de modo uniforme a partir do ponto médio dos seus bordos. Com `8`, sai uma linha de cada canto e de cada ponto médio de bordo. `0` não desenha nenhuma                                                                                                          |
| `sun.lineStart`        | não         | número decimal, 0 a 1000           | `0.25`           | Onde as linhas começam, como múltiplo de `sun.size`, medido até ao bordo do quadrado. `0.25` é o bordo visível da textura do sol vanilla, `1` é o bordo completo do quad da textura                                                                                                                                      |
| `sun.lineLength`       | não         | número decimal, 0 a 1000           | `3`              | Até onde cada linha se estende para lá do início, como múltiplo de `sun.size`. A linha esbate-se até desaparecer no fim. As linhas acompanham a inclinação e a rotação do sol e esbatem-se com a chuva, mas não no horizonte, pelo que linhas longas podem subir acima do horizonte enquanto o sol está logo abaixo dele |
| `sun.lineWidth`        | não         | número decimal, 0 a 10             | `0.02`           | Largura total da linha como fração de `sun.size`                                                                                                                                                                                                                                                                         |
| `sun.lineColor`        | não         | cor hexadecimal                    | `#40C0C0C0`      | Cor das linhas. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca. O alfa define a intensidade no início da linha                                                                                                                                                                                                  |
| `moon.texture`         | não         | caminho da textura                 | a lua do vanilla | A imagem da lua: uma folha com as suas oito fases, quatro na horizontal e duas na vertical, como o `moon_phases.png` do vanilla, a não ser que `moon.phases` seja `false`                                                                                                                                                |
| `moon.phases`          | não         | booleano                           | `true`           | `true` lê a imagem da lua como uma folha com oito fases, quatro na horizontal e duas na vertical. `false` desenha a imagem inteira como uma lua em cada noite, e passa a dimensão para o céu próprio do RDPL                                                                                                             |
| `moon.size`            | não         | número decimal                     | `20`             | Metade da largura da lua a uma distância de 100. `0` esconde-a. Ignorado com `bodies`                                                                                                                                                                                                                                    |
| `bodies[].texture`     | sim         | caminho da textura                 |                  | A imagem do corpo                                                                                                                                                                                                                                                                                                        |
| `bodies[].size`        | não         | número decimal                     | `20`             | Metade da sua largura a uma distância de 100. A lua vanilla é `20`                                                                                                                                                                                                                                                       |
| `bodies[].angle`       | não         | número decimal, graus              | `180`            | A que distância ao longo da trajetória do sol fica atrás dele. `180` é onde está a lua vanilla. Com `followsTime` a `false`, mede-se a partir do ponto mais alto, pelo que `0` é o zénite e `90` o horizonte                                                                                                             |
| `bodies[].tilt`        | não         | número decimal, graus              | `0`              | A que distância fica da trajetória do sol, para norte ou para sul. `angle` corre ao longo da trajetória, `tilt` atravessa-a                                                                                                                                                                                              |
| `bodies[].body`        | não         | nome                               | nenhum           | Um corpo celeste do pacote, pelo nome ou pelo nome do ficheiro. Se definir um `ring`, o mesmo anel é desenhado à volta deste corpo, por trás e pela frente dele                                                                                                                                                          |
| `sun.tilt`             | não         | número decimal, graus              | `0`              | A que distância o sol fica da trajetória, para norte ou para sul, como `bodies[].tilt` num corpo                                                                                                                                                                                                                         |
| `sun.roll`             | não         | número decimal, graus              | `0`              | Roda a imagem do sol em torno do próprio centro, no sentido horário                                                                                                                                                                                                                                                      |
| `sun.spin`             | não         | número decimal, graus por segundo  | `0`              | Continua a rodar a imagem, somado a `roll`. Negativo roda ao contrário                                                                                                                                                                                                                                                   |
| `sun.flip`             | não         | `horizontal`, `vertical` ou `both` | nenhum           | Espelha a imagem: `horizontal` da esquerda para a direita, `vertical` de cima para baixo, `both` nos dois sentidos. Maiúsculas e minúsculas são indiferentes. Qualquer outro valor regista um aviso e a imagem fica sem espelho                                                                                          |
| `moon.tilt`            | não         | número decimal, graus              | `0`              | A que distância a lua vanilla fica da trajetória, como `sun.tilt`. Ignorado com `bodies`                                                                                                                                                                                                                                 |
| `moon.roll`            | não         | número decimal, graus              | `0`              | Roda a imagem da lua em torno do próprio centro, no sentido horário. Ignorado com `bodies`                                                                                                                                                                                                                               |
| `moon.spin`            | não         | número decimal, graus por segundo  | `0`              | Continua a rodar a imagem da lua, como `sun.spin`. Ignorado com `bodies`                                                                                                                                                                                                                                                 |
| `moon.flip`            | não         | `horizontal`, `vertical` ou `both` | nenhum           | Espelha a imagem da lua, como `sun.flip`. Ignorado com `bodies`                                                                                                                                                                                                                                                          |
| `bodies[].roll`        | não         | número decimal, graus              | `0`              | Roda a imagem em torno do próprio centro, no sentido horário. Um anel de `body` fica como está                                                                                                                                                                                                                           |
| `bodies[].spin`        | não         | número decimal, graus por segundo  | `0`              | Continua a rodar a imagem, somado a `roll`. Negativo roda ao contrário                                                                                                                                                                                                                                                   |
| `bodies[].flip`        | não         | `horizontal`, `vertical` ou `both` | nenhum           | Espelha a sua imagem, como `sun.flip`. Um anel de `body` fica como está                                                                                                                                                                                                                                                  |
| `bodies[].followsTime` | não         | booleano                           | `true`           | `true`: gira com o sol. `false`: fica parado no céu em vez de girar com o sol                                                                                                                                                                                                                                            |
| `bodies[].gate`        | não         | nome de passagem                   | nenhum           | Oculta o corpo a cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem mostra o corpo e regista um erro                                                                                                                                                                            |
| `bodies[].brightness`  | não         | float, 0 a 1                       | `moonBrightness` | Quão claro este corpo é desenhado, no lugar de `moonBrightness` e não multiplicado por ele. Se omitido, o corpo usa `moonBrightness`                                                                                                                                                                                     |
| `bodies[].auraColor`   | não         | cor hexadecimal                    | nenhum           | Cor de um brilho à volta do corpo, como [`sun.auraColor`](#o-renderizador-do-céu). Sem ela, não há brilho                                                                                                                                                                                                                |
| `bodies[].auraSize`    | não         | número decimal                     | `1.5`            | Raio do brilho como múltiplo de `bodies[].size`, como `sun.auraSize`. `0` esconde-o. Sem efeito sem `bodies[].auraColor`                                                                                                                                                                                                 |
| `bodies[].auraHorizon` | não         | número decimal, graus              | `0`              | Quando definido, o brilho esbate-se com a altura do corpo, como `sun.auraHorizon`. `0` mantém o brilho constante                                                                                                                                                                                                         |
| `bodies[].lineCount`   | não         | número inteiro, 0 a 64             | `0`              | Número de linhas finas que irradiam do corpo, como `sun.lineCount`. `0` não desenha nenhuma                                                                                                                                                                                                                              |
| `bodies[].lineStart`   | não         | número decimal, 0 a 1000           | `0.25`           | Onde as linhas começam, como múltiplo de `bodies[].size`, como `sun.lineStart`                                                                                                                                                                                                                                           |
| `bodies[].lineLength`  | não         | número decimal, 0 a 1000           | `3`              | Até onde cada linha se estende para lá do início, como múltiplo de `bodies[].size`, como `sun.lineLength`. A linha esbate-se até desaparecer no fim                                                                                                                                                                      |
| `bodies[].lineWidth`   | não         | número decimal, 0 a 10             | `0.02`           | Largura total da linha como fração de `bodies[].size`, como `sun.lineWidth`                                                                                                                                                                                                                                              |
| `bodies[].lineColor`   | não         | cor hexadecimal                    | `#40C0C0C0`      | Cor das linhas, como `sun.lineColor`. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca                                                                                                                                                                                                                            |
| `stars.count`          | não         | número inteiro                     | `1500`           | Quantas estrelas                                                                                                                                                                                                                                                                                                         |
| `stars.size`           | não         | número decimal                     | `0.15`           | A menor estrela; a maior é ainda dois terços maior                                                                                                                                                                                                                                                                       |

### Nevoeiro, luz, nuvens e calor

*dimensões*

Estas chaves ficam no bloco `sky`, ao lado das mais antigas, que continuam a funcionar como antes. São todas desenhadas apenas no cliente, pelo que um servidor dedicado as ignora e nenhuma gravação muda.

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

`fogColor: "sample"` lê os blocos de topo numa área de 33 por 33 blocos à volta do jogador uma vez por segundo, ilumina as suas cores de mapa para a hora do dia e mistura-as com a cor do céu. O nevoeiro suaviza-se em direção a cada nova amostra. `fogDensity` funciona com uma cor de nevoeiro amostrada, definida ou nenhuma. Debaixo de água, na lava e quando cego, mantém-se o nevoeiro vanilla.

`lightSkyColor` e `lightBlockColor` tingem o mapa de luz, pelo que todos os blocos iluminados e mobs adquirem a tonalidade. `skyFactor` regula o brilho da luz do dia, enquanto o nível de luz que o servidor conta para o spawn e para as culturas se mantém igual.

Sem `cloudLayers`, `cloudSpeed` altera a velocidade da única camada vanilla em `cloudHeight`. Com `cloudLayers`, cada entrada é uma camada própria, e `cloudHeight`, `cloudSpeed` e `cloudColor` preenchem o que uma entrada omita. `renderClouds: false` continua a não desenhar nenhuma.

`sunBrightness` e `moonBrightness` esbatem o sol e a lua por cima do esbatimento vanilla da chuva, tanto no céu vanilla como no teu próprio, de [O renderizador do céu](#o-renderizador-do-céu).

`fogDimsSky` deixa o nevoeiro denso esconder o céu. O sol, a lua, os corpos e as estrelas do [seu próprio céu](#o-renderizador-do-céu), o [skybox e a aurora](#skybox-aurora-e-arco-íris) desvanecem-se por `fogDimsSky` vezes a densidade do nevoeiro em vigor, incluindo a de uma [janela de tempo](#o-bloco-time), e o skybox toma a cor do nevoeiro à medida que desaparece. O arco-íris não desvanece com ele.

`heat` cria uma cintilação ondulada sobre a vista enquanto o jogador está num bioma pelo menos tão quente como `minTemperature`. Um deserto tem 2.0 e as planícies 0.8. A cintilação aparece e desaparece gradualmente ao longo de alguns segundos e fica desativada debaixo de água. Precisa de suporte de shaders da placa gráfica e fica desativada enquanto outro shader de ecrã inteiro, como uma vista de espectador, estiver ativo.

`mode` decide onde a cintilação incide. `screen` deforma uma faixa fixa na parte inferior do ecrã, para onde quer que o jogador olhe. `world` segue antes o terreno: o terreno mais próximo do que `startDistance` blocos fica nítido, a cintilação acumula-se em direção ao limite da distância de renderização onde o nevoeiro se fecha, e o céu nunca cintila, quer o jogador olhe para baixo, em frente ou para cima.

| Chave                  | Obrigatório | Valor                 | Predefinição  | O que faz                                                                                                     |
| ---------------------- | ----------- | --------------------- | ------------- | ------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | não         | número decimal        | `cloudHeight` | Onde fica a camada                                                                                            |
| `cloudLayers[].speed`  | não         | número decimal        | `cloudSpeed`  | Com que velocidade se desloca. `0` mantém-na parada, um valor negativo inverte-a                              |
| `cloudLayers[].color`  | não         | cor hexadecimal       | `cloudColor`  | A sua tonalidade                                                                                              |
| `heat.strength`        | não         | número decimal, 0 a 1 | `0.1`         | Quão forte é a cintilação                                                                                     |
| `heat.minTemperature`  | não         | número decimal        | `1.5`         | A temperatura de bioma mais baixa que cintila                                                                 |
| `heat.dayOnly`         | não         | booleano              | `true`        | `true`: a cintilação esbate-se com a luz do dia e desaparece à noite. `false`: não se esbate com a luz do dia |
| `heat.mode`            | não         | texto                 | `screen`      | Onde a cintilação incide, `screen` ou `world`                                                                 |
| `heat.startDistance`   | não         | número decimal        | `32`          | No modo `world`, a quantos blocos de distância a cintilação começa                                            |
| `fogDimsSky`           | não         | float, de 0 a 1       | `0`           | Quanto o nevoeiro desvanece o céu. `0` deixa-o como está                                                      |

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

`darkness` retira a luz mínima que o jogo acrescenta em todo o lado, pelo que uma gruta ou uma divisão sem tocha fica negra e só se vê a luz dos blocos e a do céu. Sem a chave, a dimensão fica como sempre foi. Funciona nas dimensões do próprio RDPL e, através de um ficheiro para uma [dimensão existente](#dimensões-existentes), na Superfície, no Nether, no End e nas dimensões de outros mods; uma dimensão sem esse ficheiro mantém a luz habitual. É desenhada apenas no cliente, pelo que o nível de luz que o servidor conta para o aparecimento de mobs e para as culturas se mantém.

`mode` decide o que acontece à luz do céu durante a noite. `full` reduz também essa luz a nada. `block` mantém a luz noturna do céu do vanilla e retira apenas o mínimo sob a luz dos blocos. `moon` define a luz noturna do céu pela lua: `moonLight` contém cinco valores para 0, 25, 50, 75 e 100% de lua visível, de `0` (negro) a `1` (claro como de dia), pelo que, com `0`, a lua nova é escuridão total.

No Nether, `darkness` retira também o mínimo de luz próprio, mais alto, a menos que o ficheiro defina `ambientLight`, que então decide. No End, o brilho uniforme, que aclara tudo um pouco, mantém-se; com `endGlow` a `false`, também desaparece. A visão noturna continua a iluminar o escuro.

`grayNight`, nos modos `block` e `moon`, desenha a cinzento os locais iluminados pelo céu em vez do ligeiro azul da noite do vanilla; no modo `block`, também os aclara um pouco. No modo `full`, o mesmo cinzento aparece enquanto o jogador tiver visão noturna. `gamma` fixa a definição de brilho nesse valor enquanto o jogador estiver na dimensão, e o controlo deslizante das definições de vídeo mostra-o e não se move.

| Chave                | Obrigatório | Valor                              | Predefinição                     | O que faz                                                                                                       |
| -------------------- | ----------- | ---------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | não         | texto                              | `full`                           | `full`, `block` ou `moon`, como acima                                                                           |
| `darkness.moonLight` | não         | lista de 5 números decimais, 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | No modo `moon`, a luz noturna do céu com 0, 25, 50, 75 e 100% de lua                                            |
| `darkness.grayNight` | não         | booleano                           | `false`                          | `true`: luz noturna do céu cinzenta nos modos `block` e `moon`. `false`: a luz do céu não fica cinzenta à noite |
| `darkness.endGlow`   | não         | booleano                           | `true`                           | `true`: no End, mantém o brilho uniforme. `false`: retira-o                                                     |
| `darkness.gamma`     | não         | número decimal, 0 a 1              | nenhum                           | Fixa a definição de brilho nesta dimensão                                                                       |

### Neve, fluidos, estrelas e relâmpagos

*dimensões*

Estas chaves ficam também no bloco `sky`, e também elas são desenhadas apenas no cliente.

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

`birchTint` tinge, por si só, a cor das folhas de bétula. Se for omitido, as folhas de bétula recebem o `foliageTint`, tal como todas as outras folhas.

`grassTint` tinge a cor da relva, da relva alta, dos fetos e da cana-de-açúcar, e `foliageTint` a das folhas e das trepadeiras. Com o `tintMode` por defeito, a cor própria do bioma continua a ver-se, e as duas chaves funcionam dentro do `sky` de um ambiente, que é como uma estação muda as plantas. Os itens na mão e nos menus mantêm as suas cores.

`tintMode` define como `grassTint`, `foliageTint` e `birchTint` se combinam com a cor própria da planta. `multiply`, o valor por defeito, multiplica-as, por isso a cor do bioma continua a ver-se. `overlay` mantém os claros e escuros do bioma, mas puxa-o para a cor de tonalidade, e um cinzento médio `#808080` deixa-o mais ou menos como estava. `absolute` pinta a própria cor de tonalidade em todos os biomas, à parte o sombreado da textura; as folhas de bétula e de abeto, que o vanilla desenha numa cor fixa, também a recebem, pelo que um `birchTint` absoluto dá às bétulas a sua própria cor. Uma tonalidade omitida mantém a cor própria da planta em todos os modos.

`snowColor` tinge as camadas de neve e os blocos de neve no chão. O `snowColor` próprio de um bioma prevalece sobre o da dimensão, e as cores misturam-se nas fronteiras entre biomas como a relva.

`waterFogColor` e `lavaFogColor` substituem a cor do nevoeiro que a câmara vê debaixo de água ou na lava. A noite, a profundidade e a visão noturna continuam a escurecê-la ou a clareá-la como fazem com a cor vanilla.

`starColor` tinge as estrelas, tanto no céu vanilla como no teu próprio, de [O renderizador do céu](#o-renderizador-do-céu). `starTwinkle` faz com que cintilem: as estrelas dividem-se em oito grupos que escurecem e clareiam cada um ao seu ritmo, e o valor é a profundidade a que escurecem, pelo que com `1` um grupo desaparece por completo no seu ponto mais baixo.

`lightningColor` tinge os raios.

| Chave            | Obrigatório | Valor                               | Predefinição  | O que faz                                                                                                    |
| ---------------- | ----------- | ----------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------ |
| `snowColor`      | não         | cor hexadecimal                     | branco        | Tonalidade das camadas de neve e dos blocos de neve                                                          |
| `waterFogColor`  | não         | cor hexadecimal                     | `050533`      | Cor do nevoeiro debaixo de água                                                                              |
| `lavaFogColor`   | não         | cor hexadecimal                     | `991A00`      | Cor do nevoeiro na lava                                                                                      |
| `starColor`      | não         | cor hexadecimal                     | branco        | Tonalidade das estrelas                                                                                      |
| `starTwinkle`    | não         | número decimal, 0 a 1               | `0.0`         | Quanto escurecem as estrelas ao cintilar. `0` mantém-nas estáveis                                            |
| `grassTint`      | não         | cor hexadecimal                     | branco        | Tinge a relva, a relva alta, os fetos e a cana-de-açúcar, conforme o `tintMode`                              |
| `foliageTint`    | não         | cor hexadecimal                     | branco        | Tinge as folhas e as trepadeiras, conforme o `tintMode`                                                      |
| `birchTint`      | não         | cor hexadecimal                     | `foliageTint` | Tinge as folhas de bétula, conforme o `tintMode`                                                             |
| `tintMode`       | não         | `multiply`, `overlay` ou `absolute` | `multiply`    | Como as três cores de planta se juntam à cor própria da planta: multiplicadas, sobrepostas ou a substituí-la |
| `lightningColor` | não         | cor hexadecimal                     | `737380`      | Tonalidade dos raios                                                                                         |

### Skybox, aurora e arco-íris

*dimensões*

Estas chaves ficam também no bloco `sky`, e também elas são desenhadas apenas no cliente.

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

`skybox.yaw` roda o skybox no sentido horário visto de cima, `skybox.pitch` inclina-o em torno do eixo este-oeste e `skybox.roll` em torno do eixo norte-sul, e `skybox.spin` mantém-no a rodar em torno do próprio polo, depois de `pitch` e `roll`, em graus por segundo de tempo de jogo; um valor positivo roda-o no sentido horário visto de cima, como `yaw`. Com `skybox.followsTime` a `true`, roda ao longo do dia com as estrelas. `aurora.yaw` roda as cortinas no sentido horário visto de cima. O arco-íris, o brilho do nascer e do pôr do sol e as estrelas não rodam.

Uma única imagem a envolver o céu todo em vez das seis faces:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` pinta as tuas próprias imagens no céu, por trás do brilho do nascer do sol, do sol, da lua e das estrelas. Indica as seis faces de um cubo como caminhos completos de textura, dispostas como o cubo se desdobra: `up` encontra o limite superior de `north`, `down` o seu limite inferior, `west` fica à sua esquerda e `east` à sua direita, com `south` depois de `east`. Ou indica apenas `panorama`, uma imagem 2:1 enrolada em todo o céu: o seu limite esquerdo está virado a norte e corre no sentido horário por este, sul e oeste, a sua linha superior é a vertical para cima e a inferior a vertical para baixo. Uma skybox com uma face em falta e sem panorama é ignorada, com um erro no registo.

`aurora` pendura cortinas luminosas baixas sobre o céu do norte à noite. Ondulam lentamente, surgem gradualmente quando o sol se põe, e desaparecem de dia e com chuva. `color` é a cor na base e `topColor` a cor em que se esbatem no topo.

`rainbow` mostra um arco-íris oposto ao sol quando a chuva pára durante o dia. Esbate-se ao longo dos dois minutos seguintes ao fim da chuva, e uma nova aguaceira apaga-o.

O skybox, a aurora e o arco-íris podem cada um esperar pela investigação, como um [corpo](#o-renderizador-do-céu) pode. Dá-lhe `gate`, o nome de uma [passagem](06-the-world-2.md#passagens), e só aparece quando essa passagem estiver aberta para o jogador. Para o arco-íris, escreva um objeto em vez de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Nenhuma chave vanilla dá a uma dimensão as suas próprias imagens de céu, uma aurora ou um arco-íris, pelo que estas funcionam da mesma forma em todas as versões.

| Chave                | Obrigatório | Valor                              | Predefinição | O que faz                                                                                                                                                                                                    |
| -------------------- | ----------- | ---------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `skybox.<face>`      | não         | caminho da textura                 | nenhum       | Uma face do cubo: `up`, `down`, `north`, `east`, `south` ou `west`. Indica as seis                                                                                                                           |
| `skybox.panorama`    | não         | caminho da textura                 | nenhum       | Uma imagem enrolada em todo o céu, usada no lugar das faces                                                                                                                                                  |
| `skybox.yaw`         | não         | número decimal, graus              | `0`          | Roda o skybox no sentido horário visto de cima                                                                                                                                                               |
| `skybox.pitch`       | não         | número decimal, graus              | `0`          | Inclina o skybox em torno do eixo este-oeste                                                                                                                                                                 |
| `skybox.roll`        | não         | número decimal, graus              | `0`          | Inclina o skybox em torno do eixo norte-sul                                                                                                                                                                  |
| `skybox.spin`        | não         | número decimal, graus por segundo  | `0`          | Continua a rodar o skybox em torno do próprio polo, depois de `pitch` e `roll`                                                                                                                               |
| `skybox.flip`        | não         | `horizontal`, `vertical` ou `both` | nenhum       | Espelha o skybox inteiro da mesma forma: `horizontal` da esquerda para a direita, `vertical` de cima para baixo, `both` nos dois sentidos. Qualquer outro valor regista um aviso e o skybox fica sem espelho |
| `skybox.followsTime` | não         | booleano                           | `false`      | `true`: a skybox roda ao longo do dia com as estrelas. `false`: não roda                                                                                                                                     |
| `aurora.color`       | não         | cor hexadecimal                    | `40FF90`     | Cor na base das cortinas                                                                                                                                                                                     |
| `aurora.topColor`    | não         | cor hexadecimal                    | `8040FF`     | Cor no topo, onde as cortinas se esbatem                                                                                                                                                                     |
| `aurora.yaw`         | não         | número decimal, graus              | `0`          | Roda as cortinas no sentido horário visto de cima. `0` é o norte                                                                                                                                             |
| `rainbow`            | não         | booleano ou objeto                 | `false`      | `true` ou um objeto: mostra um arco-íris depois da chuva. `false`: não há arco-íris                                                                                                                          |
| `skybox.gate`        | não         | nome de passagem                   | nenhum       | Esconde o skybox de cada jogador até esta passagem estar aberta para ele. Um nome que nenhuma passagem tem mostra-o e regista um erro no log                                                                 |
| `aurora.gate`        | não         | nome de passagem                   | nenhum       | O mesmo para a aurora                                                                                                                                                                                        |
| `rainbow.gate`       | não         | nome de passagem                   | nenhum       | O mesmo para o arco-íris                                                                                                                                                                                     |

### O bloco `physics`

*dimensões*

| Chave          | Obrigatório | Valor                      | Predefinição    | O que faz                                                                       |
| -------------- | ----------- | -------------------------- | --------------- | ------------------------------------------------------------------------------- |
| `gravity`      | não         | número decimal, acima de 0 | `1.0`           | Aceleração da queda aqui, como multiplicador do vanilla. `0.17` é como a da Lua |
| `fallDamage`   | não         | número decimal, acima de 0 | `1.0`           | Dano de queda aqui, como multiplicador                                          |
| `arrowGravity` | não         | número decimal, acima de 0 | segue `gravity` | Com que rapidez caem aqui as flechas, como multiplicador                        |

Estes são os mesmos multiplicadores que em [Física do mundo](11-reference.md#física-do-mundo), definidos na dimensão. Uma linha `dimension=value` de um modelo de mundo para esta dimensão continua a prevalecer; um valor simples de um modelo de mundo abrange apenas as dimensões que não definam nada de seu. Num [corpo do Galacticraft](#corpos-do-galacticraft), é o Galacticraft que os aplica.

### Dano por escuridão

*dimensões*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Um jogador parado onde a luz está ao nível de `brightness` ou abaixo sofre `damage` a cada `interval` ticks. Os jogadores em modo criativo ou espectador ficam isentos, e todos ficam isentos quando o mod Grue está instalado. Aí o Grue caça no escuro; acrescenta o id da dimensão à lista branca de dimensões do Grue. `brightness` é a luz em que o jogador está, de 0 a 1: com `ambientLight` em `0`, `0.05` é cerca do nível de luz 2 ou menos. O dano ignora a armadura, e só o servidor o calcula, por isso sofrem-no também os jogadores sem o mod.

| Chave                    | Obrigatório | Valor                                   | Predefinição | O que faz                                                                                                                                                                        |
| ------------------------ | ----------- | --------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | não         | número decimal, acima de 0              | `2.0`        | Vida tirada por golpe. `2.0` é um coração                                                                                                                                        |
| `darkDamage.interval`    | não         | número inteiro, ticks, 1 ou mais        | `100`        | Ticks entre um golpe e o seguinte. `100` são 5 segundos                                                                                                                          |
| `darkDamage.brightness`  | não         | número decimal, de 0 a 1                | `0.05`       | Fere nesta luz ou em menos                                                                                                                                                       |
| `darkDamage.immunity`    | não         | nome de poção                           | nenhum       | Um jogador com este efeito não sofre dano de escuridão. Igual ao `immunity` de [exposição](05-creatures-and-hazards-2.md#exposições)                                             |
| `darkDamage.immuneItems` | não         | lista de nomes de itens                 | nenhum       | Um jogador que use ou segure qualquer um destes (ranhuras de armadura, as duas mãos e as ranhuras de Baubles) não sofre dano de escuridão. Um nome também pode ser `#ore` ou `*` |
| `darkDamage.immuneTeams` | não         | lista de nomes de equipas de scoreboard | nenhum       | Os membros destas equipas não sofrem dano de escuridão                                                                                                                           |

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

Uma estrela pode trazer luz com `lightBlock`, como em `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: cerca de duas vezes por segundo, enquanto uma estrela caída deste evento está no chão ou a cair na dimensão, esse bloco é posto na célula de ar onde ela está, e é retirado assim que a estrela se move ou é apanhada. Faz de `lightBlock` um bloco invisível com um nível de `light` e sem colisão (`opaque` e `fullCube` false, `lightOpacity` 0, `bounds` pequenos). O jogo só se lembra das células iluminadas enquanto está a correr, por isso após um reinício um bloco de luz esquecido fica até algo o retirar; dá ao bloco um `randomTick` (uma chave de bloco) que o transforme em `minecraft:air` (por exemplo com `chance` `0.5`) para desaparecer sozinho. Um meteoro não precisa desta chave, pois o `block` que cai pode ser um bloco com nível de `light`.

`afterVisit` troca a probabilidade depois de qualquer jogador ter estado na dimensão indicada, em qualquer momento desde o início do mundo: a dimensão é um nome ou id como nas listas `dimensions`, e a sua `chance` aceita as mesmas duas formas da do evento (um número, ou `day` e `night`); se for omitida, fica a do evento. Até lá vale a `chance` do próprio evento.

A cada minuto, cada jogador tem uma `chance` de ver cair uma estrela: um item do tipo `item` aparece entre 16 e 48 blocos de distância, `height` blocos acima deles, e cai ao chão com um rasto de partículas, onde qualquer pessoa o pode apanhar. As estrelas são itens largados normais e o rasto são partículas normais, por isso os jogadores sem o mod também as veem. O sorteio é feito para cada jogador na dimensão, e só enquanto a dimensão (ou o seu [ambiente](#ambientes)) listar o evento. A estrela cadente é um item normal, por isso fica guardada com o mundo como qualquer outro item largado; depois de um reinício continua onde caiu, mas sem rasto.

Um meteoro é um bloco em queda que risca o céu e cai com força: explode, deixa uma estrutura e pode trazer criaturas consigo. Cai a menos de `radius` blocos do jogador para quem o sorteio foi feito. Se esse ponto estiver fora de terreno carregado, o meteoro espera e atinge na primeira vez que o ponto for carregado, por isso os meteoros também caem onde ninguém está; `locateAs` torna cada meteoro localizável com `/locate <name>`, incluindo os que estão à espera. `keepOff` impede que um segundo meteoro caia perto de um recente. Nenhum meteoro cai durante os primeiros `graceDays` dias do mundo. Um meteoro no ar quando o servidor para, ou quando a sua área é descarregada, é guardado com o mundo e continua a cair, com o seu rasto, quando a área voltar a ser carregada; o que faz ao impacto é decidido quando é sorteado. Os meteoros são blocos em queda, partículas, explosões e texto de chat normais, por isso os jogadores sem o mod também os veem, desde que `block` seja um bloco do vanilla.

| Chave                               | Obrigatório | Valor                                             | Predefinição      | O que faz                                                                                                                                 |
| ----------------------------------- | ----------- | ------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | sim         | `star`, `meteor`                                  | nenhum            | O tipo de evento. As entradas de outro tipo são ignoradas                                                                                 |
| `skyEvents[].item`                  | sim         | id de item                                        | nenhum            | O item que cai. Só estrelas                                                                                                               |
| `skyEvents[].chance`                | não         | float, 0 a 1, ou { "day": float, "night": float } | `0.3`             | Probabilidade por jogador de cada vez. `1` é sempre. A forma de objeto dá uma probabilidade de dia e outra de noite                       |
| `skyEvents[].per`                   | não         | `player_minute`                                   | `player_minute`   | Com que frequência a probabilidade é sorteada: uma vez por minuto para cada jogador                                                       |
| `skyEvents[].night`                 | não         | booleano                                          | `false`           | `true` deixa o evento acontecer só de noite (probabilidade de dia de 0)                                                                   |
| `skyEvents[].height`                | não         | `[min, max]`, 1 a 256                             | `[32, 64]`        | Blocos acima do jogador onde aparece uma estrela, ou acima do chão onde aparece um meteoro                                                |
| `skyEvents[].sound`                 | não         | id de som                                         | nenhum            | Som tocado perto do jogador quando cai uma estrela, ou onde um meteoro atinge                                                             |
| `skyEvents[].trail`                 | não         | nome de partícula                                 | nenhum            | Partícula deixada ao longo da queda, como `fireworksSpark`                                                                                |
| `skyEvents[].lightBlock`            | não         | id de bloco                                       | nenhum            | Só estrelas. Um bloco posto, para dar luz, na célula de ar onde uma estrela está ou cai, e retirado quando ela se move ou desaparece      |
| `skyEvents[].afterVisit.dimension`  | não         | nome ou id de dimensão                            | nenhum            | Depois de qualquer jogador ter visitado esta dimensão, `afterVisit.chance` substitui `chance`. Obrigatório quando `afterVisit` é indicado |
| `skyEvents[].afterVisit.chance`     | não         | float, 0 a 1, ou { "day": float, "night": float } | a do evento       | A probabilidade usada depois da visita. `night` a `true` no evento continua a anular o valor do dia                                       |
| `skyEvents[].graceDays`             | não         | número inteiro, 0 ou mais                         | `0`               | Só meteoros. Dias no início do mundo em que nenhum meteoro cai                                                                            |
| `skyEvents[].radius`                | não         | número inteiro, 0 a 100000                        | `128`             | Só meteoros. Blocos a partir do jogador onde o meteoro pode cair                                                                          |
| `skyEvents[].block`                 | não         | id de bloco                                       | `minecraft:magma` | Só meteoros. O bloco que cai                                                                                                              |
| `skyEvents[].keepOff.chunks`        | não         | número inteiro                                    | `0`               | Só meteoros. Nenhum outro meteoro cai dentro deste número de chunks deste. `0` desliga                                                    |
| `skyEvents[].keepOff.ticks`         | não         | número inteiro                                    | `0`               | Só meteoros. Por quanto tempo `keepOff.chunks` se mantém, em ticks                                                                        |
| `skyEvents[].structures`            | não         | array de objetos                                  | nenhum            | Só meteoros. Estruturas deixadas no impacto, uma escolhida por peso, centrada no ponto de impacto                                         |
| `skyEvents[].structures[].template` | sim         | id de modelo de estrutura                         | nenhum            | A estrutura                                                                                                                               |
| `skyEvents[].structures[].weight`   | não         | número inteiro, 1 ou mais                         | `1`               | Quão provável é ser escolhida                                                                                                             |
| `skyEvents[].explosion`             | não         | float, 0 a 16                                     | `0`               | Só meteoros. Força da explosão no impacto (o TNT é 4). `0` é nenhuma                                                                      |
| `skyEvents[].summons`               | não         | array de objetos                                  | nenhum            | Só meteoros. Criaturas que aparecem no impacto                                                                                            |
| `skyEvents[].summons[].entity`      | sim         | id de entidade                                    | nenhum            | A criatura                                                                                                                                |
| `skyEvents[].summons[].min`         | não         | número inteiro, 0 a 64                            | `1`               | O menor número que aparece                                                                                                                |
| `skyEvents[].summons[].max`         | não         | número inteiro, 0 a 64                            | `min`             | O maior número que aparece                                                                                                                |
| `skyEvents[].message`               | não         | texto                                             | nenhum            | Só meteoros. Linha de chat enviada a todos os jogadores da dimensão no impacto                                                            |
| `skyEvents[].locateAs`              | não         | nome                                              | nenhum            | Só meteoros. Nome com que o `/locate` encontra o meteoro                                                                                  |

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

`windows` altera algumas chaves de `sky` e `weather` durante parte de cada dia: aqui, nevoeiro à noite, um nevoeiro mais leve e um sol vermelho e enevoado perto do amanhecer, e chuva só à noite. `from` e `to` são horas do dia na escala habitual de 24000 ticks, em que 0 é o nascer do sol, 6000 o meio-dia, 12000 o pôr do sol e 18000 a meia-noite, e esticam-se com `dayLength`, pelo que 13000 é sempre logo a seguir ao pôr do sol. Uma janela cujo `from` é maior do que o `to` passa da meia-noite. Onde as janelas se sobrepõem, conta a primeira da lista. Com `fixedTime` a hora do dia nunca se move, pelo que uma janela ou se aplica sempre ou nunca.

As alterações de nevoeiro e de sol esbatem-se em um ou dois segundos quando uma janela começa e termina. Fora de todas as janelas aplicam-se as chaves da própria dimensão.

| Chave                             | Obrigatório | Valor                       | Predefinição  | O que faz                                                                                                      |
| --------------------------------- | ----------- | --------------------------- | ------------- | -------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | não         | número inteiro, ticks       | `24000`       | Quanto dura aqui um dia e uma noite. A fase da lua continua a mudar uma vez a cada 24000 ticks                 |
| `windows[].from`                  | sim         | número inteiro, 0 a 24000   |               | Hora do dia em que a janela começa                                                                             |
| `windows[].to`                    | sim         | número inteiro, 0 a 24000   |               | Hora do dia em que termina                                                                                     |
| `windows[].sky.fogDensity`        | não         | número decimal, 0 a 1       | a da dimensão | [`fogDensity`](#o-bloco-sky) durante a janela                                                                  |
| `windows[].sky.fogColor`          | não         | cor hexadecimal ou `sample` | a da dimensão | [`fogColor`](#o-bloco-sky) durante a janela                                                                    |
| `windows[].sky.sun.color`         | não         | cor hexadecimal             | a da dimensão | [`sun.color`](#o-renderizador-do-céu) durante a janela                                                         |
| `windows[].sky.sun.auraColor`     | não         | cor hexadecimal             | a da dimensão | [`sun.auraColor`](#o-renderizador-do-céu) durante a janela                                                     |
| `windows[].weather.precipitation` | não         | `false`                     | o da dimensão | `false`: a chuva e as tempestades desvanecem-se e ficam de fora durante a janela                               |
| `windows[].weather.alwaysRain`    | não         | booleano                    | a da dimensão | `true`: [`alwaysRain`](#o-bloco-weather) fica `true` durante a janela. `false`: fica `false` durante a janela. |

Qualquer outra chave numa janela é ignorada com um erro no log, tal como `precipitation: true` ou `alwaysRain: true` numa dimensão cujo `precipitation` está a `false`.

### O bloco `weather`

*dimensões*

| Chave                   | Obrigatório | Valor                            | Predefinição             | O que faz                                                                                                                                                                                                                                                      |
| ----------------------- | ----------- | -------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | não         | booleano                         | `true`                   | `true`: o tempo corre como o ciclo o define. `false`: nunca chove, neva nem há tempestades aqui                                                                                                                                                                |
| `lightning`             | não         | booleano                         | `true`                   | `true`: a chuva e as tempestades vêm com relâmpagos. `false`: vêm sem relâmpagos                                                                                                                                                                               |
| `snow`                  | não         | booleano                         | `true`                   | `true`: a neve assenta. `false`: a neve nunca assenta                                                                                                                                                                                                          |
| `freeze`                | não         | booleano                         | `true`                   | `true`: a água congela em sítios frios. `false`: a água nunca congela                                                                                                                                                                                          |
| `alwaysRain`            | não         | booleano                         | `false`                  | `true`: chove aqui sempre, sem períodos limpos, antes de qualquer `cycle`. `false`: o `cycle` define o tempo como habitualmente. Ignorado quando `precipitation` é `false`                                                                                     |
| `cycle.rainTicks`       | não         | número inteiro ou `[min, max]`   | `[1000, 4600]`           | Quanto dura uma aguaceira                                                                                                                                                                                                                                      |
| `cycle.clearTicks`      | não         | número inteiro ou `[min, max]`   | `[1000, 3000]`           | Quanto dura o período seco entre aguaceiras                                                                                                                                                                                                                    |
| `cycle.maxStrength`     | não         | número decimal, acima de 0 até 1 | `0.6`                    | A maior intensidade que uma aguaceira atinge. Cada aguaceira oscila entre um quarto disto e a totalidade. Durante uma trovoada, a chuva ignora este valor e atinge a força total                                                                               |
| `cycle.thunderTicks`    | não         | número inteiro ou `[min, max]`   | nenhum                   | Quanto dura uma trovoada. Sem isto, o ciclo nunca tem tempestades                                                                                                                                                                                              |
| `cycle.calmTicks`       | não         | número inteiro ou `[min, max]`   | `[12000, 180000]`        | Quanto dura a calmaria entre tempestades                                                                                                                                                                                                                       |
| `cycle.thunderStrength` | não         | número decimal, acima de 0 até 1 | `1`                      | Quão escura fica uma tempestade. Os relâmpagos caem apenas acima de `0.9`                                                                                                                                                                                      |
| `rain.particle`         | não         | nome de partícula                | `droplet`                | O que salpica onde a chuva cai                                                                                                                                                                                                                                 |
| `rain.sound`            | não         | nome de som                      | `minecraft:weather.rain` | O som da chuva                                                                                                                                                                                                                                                 |
| `rain.volume`           | não         | número decimal                   | `0.2`                    | O seu volume, reduzido a metade quando a chuva cai por cima de ti                                                                                                                                                                                              |
| `rain.interval`         | não         | número inteiro                   | `3`                      | Quão raramente o som toca; mais alto é mais espaçado, `0` toca-o a cada oportunidade                                                                                                                                                                           |
| `rain.color`            | não         | cor hexadecimal                  | `#FFFFFF`                | Tonalidade da chuva a cair                                                                                                                                                                                                                                     |
| `rain.snowColor`        | não         | cor hexadecimal                  | `#FFFFFF`                | Tonalidade da neve a cair                                                                                                                                                                                                                                      |
| `rain.colorMode`        | não         | `multiply` ou `solid`            | `multiply`               | Como `rain.color` se combina com a textura da chuva: `multiply` tinge os riscos cinzento-azulados, pelo que as cores vivas saem escuras; `solid` desenha os riscos em `rain.color`, mantendo a forma e a transparência; a luz da noite continua a escurecê-los |
| `rain.angle`            | não         | número decimal, 0 a 180          | `0`                      | Graus a partir da vertical: `90` sopra de lado, `180` sobe na vertical. É desenhada inclinada, no máximo, 75 graus                                                                                                                                             |
| `rain.heading`          | não         | número decimal, graus            | `0`                      | Para onde sopra: `0` sul, `90` oeste, `180` norte, `270` este                                                                                                                                                                                                  |
| `rain.splashColor`      | não         | cor hexadecimal                  | sem tonalidade           | Tonalidade dos salpicos onde a chuva cai. Sem ela, não têm tonalidade                                                                                                                                                                                          |
| `rain.splashUpward`     | não         | booleano                         | `false`                  | `true`: a chuva que sobe (`angle` acima de `90`) continua a salpicar no chão e a tocar o seu som. `false`: a chuva que sobe não salpica nem toca o seu som                                                                                                     |
| `wind.gust`             | não         | número decimal, 0 a 90           | `15`                     | Graus que uma rajada acrescenta a `angle` no seu pico, nunca além da horizontal                                                                                                                                                                                |
| `wind.every`            | não         | número inteiro ou `[min, max]`   | `[200, 600]`             | Ticks de uma rajada à seguinte                                                                                                                                                                                                                                 |
| `wind.swing`            | não         | número decimal, 0 a 180          | `30`                     | Graus que uma rajada desvia `heading` para cada lado                                                                                                                                                                                                           |

Um bloco `wind` torna a chuva rajada. De vez em quando, uma rajada inclina-a até `gust` graus mais e desvia a sua direção até `swing` graus para um lado, intensificando-se e desvanecendo em quatro segundos; as rajadas surgem com `every` ticks de intervalo. A chuva e a neve inclinam-se com ela, e as partículas ambiente da dimensão derivam no sentido para onde a chuva se inclina, com ou sem rajadas. Um bloco `wind` sem bloco `rain` dá à chuva as suas predefinições.

As outras dimensões partilham a chuva da Superfície. Um `cycle` dá a esta uma meteorologia própria: as aguaceiras vêm e vão segundo os tempos acima, faça a Superfície o que fizer. Com `thunderTicks` também há tempestades, com tempos próprios; uma tempestade que encontre uma aguaceira leva-a à força máxima, escurece o céu e, com `lightning` a `true`, traz relâmpagos. `weatherCeiling` num [modelo de mundo](#modelos-de-mundo) continua a limitar a altura a que a chuva chega. Uma [janela de tempo](#o-bloco-time) com `precipitation: false` deixa a chuva para o resto do dia: um aguaceiro que já esteja a cair dissipa-se em poucos segundos e o tempo espera até a janela terminar; uma com `alwaysRain` faz chover a cântaros na sua parte do dia.

Um bloco `rain` altera o aspeto e o som da chuva e da neve aqui, com ou sem `cycle`; sem ele têm o aspeto e o som do vanilla. Funciona da mesma forma num planeta ou lua do Galacticraft.

### O bloco `ambience`

*dimensões*

| Chave            | Obrigatório | Valor                          | Predefinição     | O que faz                                                                                                                                                                                                                                    |
| ---------------- | ----------- | ------------------------------ | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | não         | nome de som                    | nenhum           | Música reproduzida aqui no lugar das faixas habituais, também em criativo. Ao chegar, corta a faixa anterior                                                                                                                                 |
| `musicDelay`     | não         | número inteiro ou `[min, max]` | `[12000, 24000]` | Ticks de silêncio entre duas faixas                                                                                                                                                                                                          |
| `loopSound`      | não         | nome de som                    | nenhum           | Um som que se repete enquanto estiveres aqui, surgindo gradualmente quando chegas e desvanecendo quando sais                                                                                                                                 |
| `ambientSound`   | não         | nome de som                    | nenhum           | Um som reproduzido de vez em quando, à maneira dos biomas modernos que acrescentam os seus. Enviado pelo servidor apenas a esse jogador                                                                                                      |
| `soundChance`    | não         | 0.0 a 1.0                      | `0.0111`         | A probabilidade, em cada tick, de `ambientSound` tocar                                                                                                                                                                                       |
| `particle`       | não         | nome de partícula              | nenhum           | Uma partícula a flutuar no ar à tua volta, um dos nomes de partículas do jogo, como `depthsuspend`, `townaura`, `reddust` ou `mobSpellAmbient`                                                                                               |
| `particleChance` | não         | 0.0 a 1.0                      | `0.00625`        | A sua densidade, contada como os biomas modernos a contam: em cada tick são tentados cerca de 667 pontos num raio de 16 blocos e mais 667 num raio de 32, e cada um que não seja um bloco completo mostra a partícula com esta probabilidade |
| `particleColor`  | não         | cor hexadecimal                | nenhum           | A tonalidade de uma partícula que a aceite: `reddust`, `mobSpell` e `mobSpellAmbient`                                                                                                                                                        |

Um bloco `ambience` dá à dimensão a sua própria música, sons e partículas a flutuar, como um bioma moderno os tem. A definição de vídeo Partículas reduz as partículas como faz com as do vanilla, e os sons de caverna do jogo continuam a tocar.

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

`environments` dá à dimensão outras aparências para mudar durante o jogo. Cada uma é um conjunto de chaves `sky` e `ambience` posto por cima das da dimensão: uma chave que fica de fora mantém o valor da dimensão, um objeto como `sun` ou `aurora` junta-se ao da dimensão, e uma lista como `cloudLayers` ou `bodies` substitui a dela. Definir `sun`, `moon`, `bodies` ou `stars` traz o [renderizador do céu](#o-renderizador-do-céu), e `renderSky`, `renderClouds` e `renderWeather` desligam e voltam a ligar os do vanilla. Um ambiente também pode dar [janelas de tempo](#o-bloco-time) `windows`, que vêm antes das da dimensão onde se sobrepõem. Não pode mudar `dayLength` aí: um `time.dayLength` num ambiente é ignorado com um erro no log, e `rules.dayLength` abaixo é a chave para isso.

`/rdplserver environment <dimension> <name>` muda a dimensão para um ambiente, e `default` devolve-lhe o seu próprio aspeto; `/rdplserver environment` lista cada dimensão que tem ambientes e o que cada uma está a usar. O comando precisa do nível de permissão 2, por isso uma função pode executá-lo: o `runs` de uma [regra de carta](08-game-modes.md#cartas), um turno ou uma ronda de pontuação, uma incursão ou um bloco de comandos podem assim mudar o céu, a uma hora do dia, num dia, depois de algum tempo de jogo ou com qualquer outro gatilho. A dimensão é o número do seu `id`. O ambiente em uso é guardado com o mundo, por isso um reinício mantém-no, e o servidor envia-o a cada jogador quando entra e a todos quando muda. As [janelas de tempo](#o-bloco-time) continuam a aplicar-se por cima.

Um ambiente com `layered` a `true` não substitui o ambiente de toda a dimensão em uso, como uma estação: é ligado ao lado, como um com `biomes`, e cobre toda a dimensão ou os seus `biomes`. As chaves que omite vêm do ambiente por baixo, por isso uma lua de sangue que só dá um `skyColor` mantém o tom da estação, e uma que só dá `crops` mantém os `saplings` da estação. `fade` é o número de ticks em que a densidade do nevoeiro, a cor do nevoeiro e a cor do sol entram aos poucos quando o ambiente se liga e saem quando se desliga; a predefinição `0` muda-os de uma vez.

Um ambiente com `biomes` aplica-se só a esses biomas. `/rdplserver environment <dimension> <name>` liga-o a par do que a dimensão inteira usa, e `/rdplserver environment <dimension> <name> off` desliga-o outra vez; `off` no ambiente da dimensão inteira devolve-lhe o seu próprio aspeto. Podem estar vários ligados ao mesmo tempo, e onde os seus biomas se sobrepõem ganha o último a ser ligado. Um jogador que esteja num desses biomas vê-o, e no resto a dimensão fica como estava. Cada ambiente em uso é listado, guardado e enviado da mesma forma.

Um ambiente também pode indicar `structures`, ao lado de `biomes` ou em vez dele, com as mesmas entradas que o `structures` de uma [regra de card](08-game-modes.md#cartas): `Village`, `Temple` e as restantes estruturas do jogo, o nome de estrutura próprio de um pacote, ou `plot:<id>` para um lote de aldeia de um pacote. Abrange então só os sítios dentro de uma dessas estruturas, e com `biomes` e `structures` ao mesmo tempo, só os sítios que cumprem as duas condições. A resposta para um bloco é calculada uma vez e guardada até as aldeias do mundo mudarem ou o servidor reiniciar. Só as chaves do servidor (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` e `raids`) seguem `structures`; o `sky` e o `ambience` de um ambiente assim não são mostrados por sítio, já que o cliente não conhece as estruturas.

Um ambiente também pode ter um bloco `spawning`, que altera o surgimento natural na dimensão enquanto o ambiente estiver ligado. As chaves de taxa e de limite têm os nomes e os significados de [Spawn](09-control-2.md#spawn) e substituem os valores do mundo e dos biomas. `weights` ajusta a frequência com que um mob indicado é escolhido: `10` torna-o dez vezes mais provável e `0` impede-o de surgir sozinho. Com `biomes`, o bloco aplica-se só aí, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Um limite conta o tipo de mob na dimensão inteira, como o vanilla faz, mas trava os novos surgimentos só onde o bloco se aplica. Uma chave que o bloco omite mantém o valor habitual. Desligar o ambiente termina tudo isto de imediato: os mobs que já surgiram ficam. As taxas valem em qualquer lugar onde valham as taxas de surgimento do mundo, incluindo os mobs de spawners; os limites e os pesos afetam só o surgimento natural, e os ovos e os comandos nunca são afetados.

Um ambiente também pode ter um bloco `growth`, que acelera ou abranda o crescimento na dimensão enquanto o ambiente estiver ligado. `crops` abrange as culturas, os caules, o cacau, a verruga do Nether, a cana-de-açúcar, os catos, as flores de chorus e qualquer planta de um mod que cresça através do evento de culturas do Forge; `saplings` abrange as mudas que crescem até se tornarem árvores; `animals` define a rapidez com que as crias crescem; `breeding` define ao fim de quanto tempo os animais que acabaram de procriar o podem voltar a fazer, e com `0` os animais alimentados deixam de ter crias. Cada uma é um multiplicador de `0` a `100`: `1` é a velocidade habitual, `0.5` metade, `2` o dobro e `0` interrompe-o. Acima de 1, uma planta ganha hipóteses extra de crescimento sempre que o jogo a escolhe para crescer, pelo que a luz, o solo e a água continuam a contar. A farinha de ossos, a alimentação e os comandos nunca são afetados. Com `biomes`, o bloco aplica-se só aí, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Uma chave que o bloco omite mantém a velocidade habitual. Desligar o ambiente repõe de imediato a velocidade habitual; o que já cresceu fica.

Dentro de `growth`, `byBlock` define a velocidade de um bloco de cultura ou de rebento, ou de um grupo, no lugar do valor de `crops` ou `saplings`: um id de bloco como `minecraft:wheat`, ou `#nome` para um nome do dicionário de minérios (ore dictionary) como `#treeSapling`, com um número de `0` a `100`. Um id de bloco sobrepõe-se a um `#nome`, e quando dois `#nome` coincidem, ganha o que foi escrito primeiro. Um `#nome` só é procurado na primeira vez que é preciso e vale para os blocos dos itens dessa entrada do dicionário; o nome de uma semente, como `#cropWheat`, chega à cultura que ela planta. `tooltip` mostra a velocidade numa semente, num rebento ou no item de uma cultura: `here` dá a do ambiente em que está quem o segura, `year` acrescenta uma linha por cada estação da dimensão, e `off`, o valor por omissão, não mostra nada. `waiver` aumenta a velocidade das plantas que têm um bloco da lista por cima, como vidro sobre uma cultura de inverno: enquanto um dos `blocks` estiver a `within` blocos ou menos mesmo por cima da planta, ela cresce a `scale` em vez da velocidade do ambiente, para os `kinds` indicados. Com `clear` a `true`, nenhum bloco entre a planta e o bloco da lista pode ser totalmente opaco, pelo que um teto de lajes de pedra pelo meio termina a exceção. Os animais e a reprodução nunca usam `byBlock` nem `waiver`.

`water` faz com que as plantas que cobre precisem de um fluido da lista por perto. Sem `blocks`, cobre todos os blocos de cultura e de caule, incluindo as culturas de pacote, e todos os blocos de rebento, incluindo os rebentos de pacote; cato, cana-de-açúcar, verruga do Nether, coro, cacau e as plantas de outros mods só ficam abrangidas quando `blocks` as indica, e `except` retira outra vez blocos. Uma planta conta como regada quando um bloco de um dos `fluids` fica a `within` blocos ou menos na horizontal e a `height` camadas acima ou abaixo dela, encontrado pelo nome do fluido no Forge, por isso `mymod:molten` procura o fluido `molten`; a água a correr conta como fonte, e `flowing: false` conta apenas blocos de fonte. `shape` é `box` ou `diamond`. Enquanto não houver água, a velocidade da planta, dada pelo ambiente, por `byBlock` ou por `waiver`, é multiplicada por `scale`: `0`, o valor por omissão, faz a planta parar de crescer, e `0.25` faz crescer a um quarto. `farmland` conta a terra agrícola hidratada por baixo da planta como água, e `rain` conta a chuva que cai sobre a planta; com `waiver` a `true`, uma planta abrangida pelo `waiver` do próprio ambiente não precisa de água. Com `bonemeal` a `true`, a farinha de ossos numa planta abrangida sem água é recusada e não se gasta. Com `breaks` a `true`, uma planta abrangida sem água solta-se e deixa cair o seu saque na próxima tentativa de crescimento, em vez de apenas parar de crescer. As plantas em chunks não carregados nunca são afetadas. A RDPL nunca torna as culturas de origem encharcadas, por isso uma planta dentro de água não conta como chave. Os rebentos do Dynamic Trees crescem pelo código próprio, pelo que `water` nunca lhes altera o crescimento nem os parte; um indicado em `blocks` só é afetado por `bonemeal`. Com `tooltip` a `true`, a semente ou o rebento na mão mostra se há água onde quem o segura está.

Dentro de `growth`, `sneak` faz o agachar do jogador fazer crescer as plantas à volta dele. Cada vez que um jogador começa a agachar-se no chão, cada planta a até `radius` blocos para os lados e até `height` blocos para cima ou para baixo tem `chance` de crescer, até `most` plantas, das mais próximas para as mais distantes. Com `mode` `bonemeal`, a planta cresce como se tivesse recebido pó de osso, seja qual for a luz; com `tick`, recebe `ticks` ticks aleatórios (um por omissão), que continuam a seguir a luz e as outras regras de crescimento e costumam movê-la menos. Com `mode` `auto`, uma planta que aceita pó de osso cresce assim, e qualquer outra planta que recebe ticks aleatórios (cana-de-açúcar, cato, um caule maduro) recebe `ticks` ticks aleatórios, até 16, que é também quantos ticks aleatórios dá o modo `tick`. Sem `blocks`, as plantas são culturas, caules, cacau, verruga do Nether e rebentos (incluindo os rebentos do Dynamic Trees); `blocks` substitui isso por uma lista de ids de bloco ou `#nome` (um nome do dicionário de minérios, como `#treeSapling`), e `except` lista os blocos que nunca crescem, mesmo quando `blocks` ou o padrão os incluiriam. Uma planta cuja velocidade de crescimento neste ambiente é `0`, por `crops`, `saplings`, `byBlock` ou um `waiver`, não cresce com o agachar; as outras velocidades não mudam isso. `hunger` faz cada agachar que fez crescer algo custar essa quantidade de pontos de comida, tirados diretamente do nível de comida; um agachar é ignorado enquanto o nível de comida do jogador estiver abaixo disso, e os jogadores no modo criativo não pagam nada. `cooldown` é o número mínimo de ticks entre dois agachares de um mesmo jogador que contam, pelo que manter a tecla premida ou carregar nela depressa não faz crescer nada a mais. `particles` mostra a faísca de pó de osso em cada planta que cresceu, `sound` acrescenta um som de relva (1.12.2 não tem som de pó de osso), e `gameModes` limita os modos de jogo que contam; os espectadores nunca contam. `items` faz um agachar contar só enquanto o jogador tiver um item correspondente em qualquer mão, `equipment` só enquanto cada slot listado tiver um item correspondente, e `enchantment` exige também que cada um desses itens tenha esse encantamento; `damage` tira essa durabilidade a cada um desses itens por cada planta que cresceu, e os itens de um jogador no modo criativo não perdem nada. `grass` permite que um jogador com um bloco de relva na mão secundária transforme a terra na área em relva, com `chance`. `toggle` permite que cada jogador ligue e desligue o efeito para si com `/rdplserver sneak off` e `/rdplserver sneak on` (sem palavra nenhuma não muda nada); a escolha fica guardada, e o comando só informa que está desligado onde `toggle` não é `true`. `radius` pode chegar a 16, e uma caixa maior custa mais, pelo que `most` continua a limitar as plantas que crescem por agachar. Só funciona num servidor ou num servidor integrado, e um jogador falso (uma máquina a agir como jogador) nunca conta.

Um ambiente também pode ter um bloco `mobs`, que altera os mobs da dimensão enquanto o ambiente está ativo, por exemplo para um evento como uma lua de sangue. `entities` indica os mobs que ele altera por id, ou por tipo com `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`, e abrange todos os monstros quando é omitido. `except` indica os mobs que o bloco deixa em paz, na mesma forma, e só um mob que `entities` abranja é afetado por ele. `fireImmune` com `true` impede os mobs de arder, pelo sol, fogo ou lava, enquanto o ambiente estiver ativo. `mobs` pode também ser uma lista destes objetos, cada um com o seu `entities`; um mob usa o primeiro objeto da lista que o abranja. `health`, `damage` e `speed` multiplicam a vida máxima do mob, o dano do seu ataque corpo a corpo e a sua velocidade a andar; a vida atual do mob acompanha o máximo. `equipment` dá a cada mob um item numa ranhura que esteja vazia, com a probabilidade de o largar ao morrer. O ambiente que um mob recebe é decidido no sítio onde ele está quando aparece ou é carregado, e de novo para cada mob carregado sempre que um ambiente é mudado; `biomes` e as sobreposições valem como no céu. Um mob mantém a alteração enquanto esse ambiente continuar ativo, mesmo depois de um reinício. Quando o ambiente é desativado, a vida, o dano e a velocidade voltam ao normal, e o equipamento que o ambiente deu desaparece se o mob ainda o tiver. `effects` dá a cada mob efeitos de poção enquanto o ambiente estiver ativo, cada um com um id de `potion` e um `amplifier` (0 é o nível I), sem partículas; um mob que já tenha essa poção mantém a sua, e os mobs mortos-vivos não recebem regeneração nem veneno. Desaparecem quando o ambiente é desativado. `effectPool` funciona como `effects`, mas cada mob recebe no máximo um efeito, escolhido ao acaso da lista, e o seu `chance` decide se o mob recebe algum. Com `vanish` a `true`, os mobs desaparecem sem drops quando o ambiente é desativado, ou quando um deles é carregado depois de ele ter terminado, como faria um despawn: um mob que nunca faz despawn, como um com nome de etiqueta ou um que apanhou um item, fica e volta ao normal. `targets` indica ids de entidades que os mobs caçam enquanto o ambiente está ativo, incluindo `minecraft:player`, pelo que um lobo com `"targets": ["minecraft:player"]` passa a atacar jogadores com olhos vermelhos. Só um mob andante com um ataque próprio, como um lobo, uma aranha ou um zombie, age sobre isso, e um domesticado nunca. Quando o ambiente é desativado, o mob desiste da caçada, e um lobo acalma-se. As flechas, as bolas de fogo e as explosões mantêm o seu dano, e os jogadores nunca são alterados.

Um ambiente também pode levar um bloco `loot`, que troca uma tabela de saque por outra enquanto o ambiente está ativo: o que os mobs largam, a pesca, as recompensas de conquistas e os baús e vagonetas com baú que um mundo gera. Um baú é preenchido a primeira vez que é aberto, por isso o ambiente ativo nesse momento decide o que lá está. Uma tabela associada a `minecraft:empty` não larga nada. Um bloco `trades` lista trocas na forma de [Trocas](04-crafting-loot-and-trade.md#trocas); um aldeão cuja profissão ele nomeia oferece essas trocas, até ao nível dele, em vez das suas enquanto o ambiente está ativo, e volta a ter as suas quando é desativado. Cada aldeão guarda as duas: as trocas feitas, as ofertas esgotadas e as reposições continuam de onde estavam quando o ambiente volta, mesmo após reiniciar. É preciso dar trocas de nível 1 para cada profissão listada, senão um aldeão novo dessa profissão não tem nada para oferecer. Os comerciantes ambulantes nunca são alterados. Com `biomes` e sobreposições, como no céu.

Um ambiente também pode ter um bloco `rules`, que altera o funcionamento do mundo enquanto está ativo. `dayLength` estica o dia como faz [`time.dayLength`](#o-bloco-time), `weather` mantém o clima em `clear`, `rain` ou `thunder`, e `weatherSpeed` faz o clima da dimensão ir e vir mais depressa ou mais devagar, com `0` a mantê-lo como está; `thunderSpeed` faz o mesmo só para a calmaria entre trovoadas, pelo que `2` traz tempestades cerca de duas vezes mais vezes e `0` não deixa nenhuma começar, enquanto uma tempestade já em curso segue o seu curso. Põe-no no ambiente de cada estação para dar a cada estação os seus trovões: um ambiente de estação que abranja a dimensão inteira define-o para essa estação, enquanto um limitado por `biomes` não o pode ter; sem um `weather.cycle`, acelera o clima do overworld, que as outras dimensões partilham. `difficulty` substitui aqui a dificuldade do mundo, antes de `worldDifficulty`, e `localDifficulty` define a dificuldade local, de `0` a `6.75`, que decide com que frequência os mobs nascem com armadura ou apanham itens. Com `sleep` a `false` ninguém consegue dormir, e quem está a dormir acorda; `wakeAt` define a hora do dia em que uma noite de sono termina, e só move o relógio no overworld, como o salto do vanilla. `daylight` ajusta o brilho com que o servidor considera o sol, de `0` a `1`: com `0` o servidor trata o dia como noite, pelo que os mortos-vivos deixam de arder, os monstros nascem à superfície, as camas podem ser usadas e os sensores de luz do dia descem para a saída noturna. Põe `sleep` a `false` no mesmo `rules` para manter as camas fechadas. O céu que os jogadores veem não muda; escureça-o com as chaves `sky` do ambiente. `sleep`, `localDifficulty` e `snow` seguem `biomes` e as sobreposições, como no céu; as outras chaves abrangem a dimensão inteira, pelo que um ambiente com `biomes` que defina uma delas fica registado no log e a chave é ignorada. Um `weather` de `rain` ou `thunder` numa dimensão cujo `precipitation` seja `false` também fica registado e é ignorado. Desativar o ambiente repõe tudo de uma vez; o clima volta aos poucos, em alguns segundos.

Dentro de `rules`, `snow` decide onde a neve assenta e onde a água congela enquanto o ambiente está ativo. `place` e `freeze` aceitam cada um um de quatro valores. `default` mantém o `weather.snow` ou o `weather.freeze` da dimensão e o teste de bioma frio do vanilla. `biome` mantém o teste de bioma frio, mas ignora um `false` no bloco `weather` da dimensão. `any` deixa qualquer bioma receber neve ou gelo, por mais quente que seja, e ignora também esse `false`. `never` impede. `chill` baixa a temperatura de todos os biomas nesse valor para a neve e o gelo, depois de a altura a ter baixado como no vanilla, pelo que um bioma de mod neva no inverno sem estar listado. O vanilla neva abaixo de 0.15: as planícies são 0.8, uma floresta 0.7, uma taiga 0.25, pelo que um `chill` de 0.7 neva nas planícies, enquanto 0.5 só neva nas zonas altas. Os flocos caem então em vez da chuva. Um `chill` grande neva também nos desertos e noutros biomas secos. A neve só assenta enquanto chove, e a água congela mesmo com tempo limpo, como no vanilla; continuam a ser necessários céu aberto, luz de bloco abaixo de 10 e um chão onde a neve possa assentar. Com `whenDry`, a neve assenta também sem chuva, à volta de cada jogador, na área onde o jogo atualiza os blocos, mais ou menos à velocidade com que a chuva a acrescentaria. `melt: always` derrete os blocos de `meltBlocks` no topo de cada coluna nessa mesma área, independentemente da luz ou do bioma. Uma camada de neve perde uma camada de cada vez, e o gelo passa a água, ou desaparece onde o `waterVaporizes` da dimensão está a `true`. Qualquer outro bloco da lista, como `minecraft:snow`, é removido. Com `meltArea: loaded`, o degelo abrange todos os chunks carregados da dimensão, com ou sem jogador perto, em vez da área à volta dos jogadores; nunca derrete uma coluna junto a um chunk que não esteja carregado. `meltChance` indica a rapidez com que uma coluna derrete: com `1`, mais ou menos tão frequentemente como a chuva lhe acrescentaria uma camada, até `16` para dezasseis vezes isso, e o valor por defeito é dezasseis vezes mais lento. Com `melt: always`, o `whenDry` não faz nada. Nada fica guardado: quando o ambiente se desliga, o degelo para onde está, e o que já derreteu ou assentou fica como está.

Um ambiente também pode ter uma lista `skyEvents`, que substitui os [eventos do céu](#eventos-do-céu) da dimensão enquanto o ambiente está ativo; uma lista vazia desliga-os.

Um ambiente também pode levar um bloco `raids`, que altera as [invasões](08-game-modes.md#invasões) da dimensão enquanto está ativo. Com `every`, cada jogador mantém uma contagem dos ticks que passa onde o ambiente está ativo. Quando chega a `every`, uma das invasões indicadas em `start` começa nele, como se trouxesse o seu `omen`: na aldeia em que se encontra, ou à sua volta quando a invasão tem `anywhere`. Se a invasão não puder começar aí, a contagem fica cheia e o relógio tenta de novo a cada segundo. Qualquer invasão que comece repõe a contagem a 0 de todos os jogadores a até `reach` dela, pelo que `every` é o tempo mínimo entre invasões. `waves` e `points` multiplicam o número de vagas e os pontos de cada invasão que começa sob o ambiente, incluindo a do `omen` e a de `/rdplserver raid`. Ambos são arredondados, e uma invasão tem sempre pelo menos uma vaga; depois do fim da lista própria da invasão, a sua última vaga volta a vir. Uma invasão mantém as vagas e os pontos com que começou, mesmo que o ambiente se desative, e ficam guardados com ela. Com `biomes`, o relógio é avaliado onde o jogador está, e as vagas e os pontos no centro da invasão. Onde vários ambientes se sobrepõem, decide o que foi ativado em último. A contagem fica em pausa onde nenhum ambiente dê `every`, e é guardada com o jogador, uma contagem por dimensão.

| Chave                                                  | Obrigatório  | Valor                                        | Predefinição                                | O que faz                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | -------------------------------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | não          | objeto                                       | nenhum                                      | Um ambiente. O nome é uma só palavra, qualquer uma exceto `default`                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.biomes`                           | não          | lista de nomes de biomas                     | todos os biomas                             | Nomes de biomas como `minecraft:desert`, ou `#TYPE` para um tipo de bioma do Forge como `#SNOWY`. O ambiente passa a aplicar-se só a esses biomas                                                                                                                                                                                                                                                          |
| `environments.<name>.layered`                          | não          | true ou false                                | `false`                                     | `true`: ligado, o ambiente não toma o lugar da estação ou de outro ambiente de toda a dimensão em uso, fica por cima. Uma chave que omite, de `sky` ou `ambience`, de `growth` ou `spawning`, ou um bloco inteiro `mobs`, `loot`, `trades` ou `raids`, mantém o valor do ambiente de baixo. Cobre toda a dimensão ou os seus `biomes`. As `rules` de um ambiente assim seguem as regras de um com `biomes` |
| `environments.<name>.fade`                             | não          | número inteiro de ticks, 0 a 1200            | `0`                                         | Ticks que o céu leva a entrar quando o ambiente se liga e a sair quando se desliga (um sobreposto ou de bioma muda aos poucos quando o jogador o vê começar ou acabar). A densidade e a cor do nevoeiro e a cor do sol mudam aos poucos; todas as outras chaves do céu mudam de uma vez. `0` muda de uma vez                                                                                               |
| `environments.<name>.sky`                              | não          | objeto                                       | nenhum                                      | Chaves do [bloco `sky`](#o-bloco-sky), exceto as que o mundo fixa uma vez ao carregar: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` e `ambientLight`                                                                                                                                         |
| `environments.<name>.ambience`                         | não          | objeto                                       | nenhum                                      | Chaves do [bloco `ambience`](#o-bloco-ambience)                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.time.windows`                     | não          | lista de objetos                             | nenhum                                      | [Janelas de tempo](#o-bloco-time) adicionadas antes das da dimensão. Nenhuma outra chave de `time` pode ser dada aqui                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning`                         | não          | objeto                                       | nenhum                                      | As chaves de taxa e de limite de [Spawn](09-control-2.md#spawn), mais `weights` e `minDistance`                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.spawning.weights`                 | não          | objeto de id de entidade para multiplicador  | nenhum                                      | Ajusta o peso desse mob em cada lista de surgimento em que consta; `0` impede-o de surgir naturalmente                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.spawning.minDistance`             | não          | número, 0 a 128                              | o 24 do vanilla                             | A distância mínima a que um mob gerado pelo mundo pode aparecer de um jogador, em blocos                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth`                           | não          | objeto                                       | nenhum                                      | Velocidades de `crops`, `saplings`, `mushrooms`, `grass`, `animals` e `breeding`                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.crops`                     | não          | número de 0 a 100                            | `1`                                         | Velocidade de crescimento das culturas; `0` interrompe-o                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.saplings`                  | não          | número de 0 a 100                            | `1`                                         | Velocidade de crescimento das mudas; `0` interrompe-o                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.mushrooms`                 | não          | número, 0 a 100                              | `1`                                         | Velocidade com que os cogumelos pequenos se espalham; `0` impede-o                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.grass`                     | não          | número, 0 a 100                              | `1`                                         | Velocidade com que os blocos de relva se espalham para a terra; `0` impede-o. A relva na escuridão continua a virar terra. A relva alta não tem crescimento próprio: espalha-se só com farinha de ossos, por isso `grass` a abrange                                                                                                                                                                        |
| `environments.<name>.growth.animals`                   | não          | número de 0 a 100                            | `1`                                         | Rapidez com que as crias crescem; `0` mantém-nas crias                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.breeding`                  | não          | número de 0 a 100                            | `1`                                         | Rapidez com que a espera após procriar acaba; `0` impede a procriação                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.byBlock`                   | não          | objeto de id de bloco ou `#nome` para número | nenhum                                      | Velocidade de um bloco de cultura ou de rebento, ou de um grupo, no lugar de `crops` ou `saplings`. Um id de bloco sobrepõe-se a um `#nome`; entre dois `#nome`, ganha o escrito primeiro; um `#nome` é um nome do dicionário de minérios                                                                                                                                                                  |
| `environments.<name>.growth.tooltip`                   | não          | `"off"`, `"here"`, `"year"`                  | `"off"`                                     | Mostra a velocidade em sementes, rebentos e itens de cultura: `here` para o ambiente em que está quem o segura, `year` acrescenta uma linha por estação                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver`                    | não          | objeto                                       | nenhum                                      | Substitui a velocidade de crescimento de uma planta enquanto um bloco da lista estiver por cima dela                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.blocks`             | com `waiver` | lista de ids de bloco ou `#nome`             | nenhum                                      | Os blocos que contam                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.within`             | não          | número inteiro de 1 a 64                     | `8`                                         | Quantos blocos por cima da planta são procurados                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.scale`              | não          | número de 0 a 100                            | `1`                                         | A velocidade usada em vez da normal enquanto a exceção vale                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.kinds`              | não          | lista de `crops`, `saplings`                 | ambos                                       | Que tipos a exceção abrange                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.clear`              | não          | `true` ou `false`                            | `false`                                     | `true` exige que nenhum bloco entre a planta e o bloco da lista seja totalmente opaco; `false` conta o bloco, haja o que houver pelo meio                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water`                     | não          | objeto                                       | nenhum                                      | Faz as culturas e os rebentos precisarem de um fluido da lista por perto; sem ele, nada muda                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.within`              | não          | número inteiro de 1 a 16                     | `4`                                         | Quantos blocos na horizontal se procura o fluido                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.fluids`              | não          | lista de ids de fluido                       | `["minecraft:water"]`                       | Os fluidos que contam, pelo nome do fluido no Forge; a água a correr conta como fonte. Sem nenhum fluido utilizável, volta à água                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.kinds`               | não          | lista de `crops`, `saplings`                 | ambos                                       | Que tipos precisam de água                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.blocks`              | não          | lista de ids de bloco ou `#nome`             | culturas, caules e rebentos                 | Quando indicado, só estes blocos precisam de água, em vez do conjunto habitual                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.except`              | não          | lista de ids de bloco ou `#nome`             | nenhum                                      | Blocos que nunca precisam de água                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | não          | número de 0 a 1                              | `0`                                         | Multiplica a velocidade enquanto não houver água; `0` para o crescimento                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.flowing`             | não          | `true` ou `false`                            | `true`                                      | `true`: os blocos a correr do fluido também contam. `false` conta apenas blocos de fonte                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.height`              | não          | número inteiro de 0 a 4                      | `1`                                         | Quantas camadas acima e abaixo da planta são procuradas                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.shape`               | não          | `"box"` ou `"diamond"`                       | `"box"`                                     | `box` procura num quadrado à volta da planta; `diamond`, num losango                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.items`               | não          | lista de ids de item ou `#nome`              | nenhum                                      | O agachar só conta enquanto um item correspondente estiver numa das mãos (`#nome` é um nome do dicionário de minérios)                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.breaks`              | não          | `true` ou `false`                            | `false`                                     | `true` faz uma planta abrangida sem água soltar-se e deixar cair o seu saque na próxima tentativa de crescimento. `false`: a planta abrangida sem água fica como está                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak`                     | não          | objeto                                       | nenhum                                      | Agachar faz crescer as plantas à volta; todas as chaves abaixo são opcionais                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.chance`              | não          | número maior que 0, até 1                    | `0.25`                                      | Probabilidade de uma planta crescer por agachar                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.radius`              | não          | número inteiro de 1 a 16                     | `3`                                         | Blocos para cada lado do jogador                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.height`              | não          | número inteiro de 0 a 2                      | `1`                                         | Blocos acima e abaixo dos pés do jogador                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | não          | lista de ids de bloco ou `#nome`             | culturas e rebentos                         | As plantas que crescem (`#nome` é um nome do dicionário de minérios)                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.enchantment`         | não          | id de encantamento                           | nenhum                                      | Cada item correspondente tem de o ter                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.damage`              | não          | número inteiro de 0 a 64                     | `0`                                         | Durabilidade gasta de cada item correspondente por planta que cresce                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.grass`               | não          | `true` ou `false`                            | `false`                                     | `true`: com um bloco de relva na mão secundária, a terra na área passa a relva. `false`: não passa                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.toggle`              | não          | `true` ou `false`                            | `false`                                     | `true`: os jogadores podem ligar e desligar o efeito para si com `/rdplserver sneak`. `false`: não o podem fazer                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.except`              | não          | lista de ids de bloco ou `#nome`             | nenhum                                      | Blocos que nunca crescem                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.mode`                | não          | `"bonemeal"`, `"tick"`, `"auto"`             | `"bonemeal"`                                | Crescimento com pó de osso, ticks aleatórios, ou pó de osso onde funciona e ticks aleatórios no resto                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.ticks`               | não          | número inteiro de 1 a 16                     | `1`                                         | Ticks aleatórios por planta nos modos `tick` e `auto`                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.hunger`              | não          | número de 0 a 20                             | `0`                                         | Pontos de comida que um agachar que fez crescer algo custa; abaixo disso o agachar é ignorado                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.cooldown`            | não          | número inteiro de 4 a 600                    | `10`                                        | Ticks entre dois agachares que contam                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.most`                | não          | número inteiro de 1 a 256                    | `64`                                        | Máximo de plantas que crescem por agachar                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.particles`           | não          | `true` ou `false`                            | `true`                                      | Faísca de pó de osso nas plantas que cresceram                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.sound`               | não          | `true` ou `false`                            | `false`                                     | `true`: som de relva nas plantas que cresceram (1.12.2 não tem som de pó de osso). `false`: sem som                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.gameModes`           | não          | lista de `survival`, `creative`, `adventure` | os três                                     | Modos de jogo em que o agachar conta                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.farmland`            | não          | `true` ou `false`                            | `false`                                     | `true` conta a terra agrícola hidratada por baixo da planta como água, quando a água é um dos `fluids`. `false`: a terra agrícola hidratada não conta                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.equipment`           | não          | objeto de slot para id de item ou `#nome`    | nenhum                                      | Cada slot listado (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) tem de ter um item correspondente                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.rain`                | não          | `true` ou `false`                            | `false`                                     | `true` conta a chuva que cai sobre a planta como água. `false`: a chuva não conta                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.bonemeal`            | não          | `true` ou `false`                            | `false`                                     | `true` recusa a farinha de ossos numa planta abrangida sem água, e a farinha não se gasta. `false`: a farinha de ossos é usada na planta como habitualmente                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.waiver`              | não          | `true` ou `false`                            | `false`                                     | `true` levanta a exigência de água onde o `waiver` do ambiente se aplica à planta. `false`: a exigência de água mantém-se                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs`                             | não          | objeto ou lista de objetos                   | nenhum                                      | Altera os mobs enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.entities`                    | não          | lista de ids de entidade ou tipos            | `["#monster"]`                              | Ids como `minecraft:zombie`, ou `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.except`                      | não          | lista de ids de entidade ou tipos            | nenhum                                      | Mobs que o bloco não altera, mesmo que `entities` os abranja                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.fireImmune`                  | não          | true ou false                                | `false`                                     | `true`: os mobs não ardem enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.health`                      | não          | número maior que 0                           | `1`                                         | Multiplica a vida máxima                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.damage`                      | não          | número a partir de 0                         | `1`                                         | Multiplica o dano do ataque corpo a corpo                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.speed`                       | não          | número a partir de 0                         | `1`                                         | Multiplica a velocidade a andar; `0` deixa o mob parado                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.equipment`                   | não          | objeto de ranhura para item                  | nenhum                                      | Ranhuras `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; só uma ranhura vazia é preenchida                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.equipment.<slot>.item`       | sim          | id de item                                   | nenhum                                      | O item dado                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | não          | número de 0 a 1                              | `0.085`                                     | Probabilidade de o item cair quando o mob morre                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effects`                     | não          | lista de objetos                             | nenhum                                      | Efeitos de poção que os mobs têm enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effects[].potion`            | sim          | id de poção                                  | nenhum                                      | O efeito, como `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effects[].amplifier`         | não          | número inteiro de 0 a 255                    | `0`                                         | O nível do efeito menos um                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.effectPool`                  | não          | objeto                                       | nenhum                                      | Dá a cada mob no máximo um efeito sorteado de `effects`, uma vez, quando o ambiente o alcança pela primeira vez; tal como `effects`, dura enquanto o ambiente durar, e um mob que já tem essa poção fica com a sua                                                                                                                                                                                         |
| `environments.<name>.mobs.effectPool.chance`           | não          | número 0 a 1                                 | `1`                                         | A probabilidade de um mob receber algum efeito do conjunto. `0.45` deixa 55 por cento dos mobs sem nenhum                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.effectPool.effects`          | sim          | lista de objetos                             | nenhum                                      | O conjunto. Cada entrada aceita `potion` (obrigatório), `amplifier` (0 a 255, predefinição `0`) e `weight` (número inteiro a partir de 1, predefinição `1`); uma entrada é escolhida em proporção ao seu peso                                                                                                                                                                                              |
| `environments.<name>.mobs.vanish`                      | não          | true ou false                                | `false`                                     | `true`: os mobs desaparecem quando o ambiente termina, a menos que nunca façam despawn                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.targets`                     | não          | lista de ids de entidade                     | nenhum                                      | Mobs, ou `minecraft:player`, que os mobs caçam enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.loot`                             | não          | objeto de id de tabela para id de tabela     | nenhum                                      | Troca cada tabela indicada pela dada enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.trades`                           | não          | lista de trocas                              | nenhum                                      | Entradas como em [Trocas](04-crafting-loot-and-trade.md#trocas); os aldeões de uma profissão listada oferecem só estas, até ao nível deles                                                                                                                                                                                                                                                                 |
| `environments.<name>.trades[].profession`              | sim          | id da profissão                              | nenhum                                      | Com `career`, `level`, `buy`, `buySecondary`, `sell` e `maxUses` como em [Trocas](04-crafting-loot-and-trade.md#trocas)                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules`                            | não          | objeto                                       | nenhum                                      | Regras do mundo enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.dayLength`                  | não          | inteiro maior que 0                          | própria                                     | Duração de um dia, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.weather`                    | não          | `clear`, `rain`, `thunder`                   | nenhum                                      | Mantém o clima, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weatherSpeed`               | não          | número de 0 a 100                            | `1`                                         | Velocidade a que o clima muda, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.thunderSpeed`               | não          | número, 0 a 100                              | `1`                                         | Velocidade com que a calmaria entre trovoadas acaba; `0` não deixa começar nenhuma; só a dimensão inteira, pelo que por estação num ambiente de estação sem `biomes`                                                                                                                                                                                                                                       |
| `environments.<name>.rules.difficulty`                 | não          | `peaceful`…`hard`                            | nenhum                                      | Dificuldade, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.localDifficulty`            | não          | número de 0 a 6.75                           | do vanilla                                  | Dificuldade local                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | não          | booleano                                     | `true`                                      | `true`: os jogadores podem dormir. `false`: ninguém consegue dormir                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.wakeAt`                     | não          | inteiro de 0 a 23999                         | `0`                                         | Hora do dia em que o sono termina, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.gameRules`                  | não          | objeto de regra de jogo para valor           | nenhum                                      | Regras de jogo enquanto o ambiente está ativo, só na dimensão inteira; uma alteração guardada de `/gamerule` de um operador prevalece                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.daylight`                   | não          | número, 0 a 1                                | `1`                                         | Ajusta o brilho do sol tal como o servidor o avalia; `0` faz o dia contar como noite para mobs, camas e sensores, só na dimensão inteira                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.rain`                       | não          | `default`, `never`, `always`                 | `default`                                   | Onde chove enquanto o ambiente está ativo; segue `biomes`. `never`: aqui não cai chuva. `always`: quando chove no mundo, também chove aqui, em qualquer bioma e nunca sob a forma de neve. A meteorologia em si não muda                                                                                                                                                                                   |
| `environments.<name>.rules.snow`                       | não          | objeto                                       | nenhum                                      | Neve e gelo enquanto o ambiente está ativo; segue `biomes`                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.place`                 | não          | `default`, `biome`, `any`, `never`           | `default`                                   | Onde a neve assenta: como a dimensão diz, só pelo teste de bioma frio, em todo o bioma ou em nenhum                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.freeze`                | não          | `default`, `biome`, `any`, `never`           | `default`                                   | O mesmo para a água que congela                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.whenDry`               | não          | booleano                                     | `false`                                     | `true`: a neve também assenta sem chuva, à volta dos jogadores. `false`: a neve assenta só com chuva                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.melt`                  | não          | `never`, `always`, `warm`                    | `never`                                     | `always` derrete os `meltBlocks` à volta dos jogadores, independentemente da luz ou do bioma. `warm` só os derrete onde a temperatura, contando a altura e `chill`, é de pelo menos 0.15, pelo que os picos altos mantêm a neve                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltChance`            | não          | número acima de 0, até 16                    | `0.0625`                                    | Com que rapidez uma coluna derrete; `1` é a taxa a que a chuva acrescenta neve                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.meltArea`              | não          | `players`, `loaded`                          | `players`                                   | `players` derrete à volta dos jogadores; `loaded` derrete em todos os chunks carregados                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.snow.chill`                 | não          | número, 0 a 2.5                              | `0`                                         | Baixa a temperatura de todos os biomas para a neve e o gelo, contando a altura como no vanilla                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.meltBlocks`            | não          | lista de IDs de blocos                       | `["minecraft:snow_layer", "minecraft:ice"]` | O que derrete: uma camada de neve perde uma camada, o gelo passa a água (nada com `waterVaporizes`), qualquer outro bloco é removido                                                                                                                                                                                                                                                                       |
| `environments.<name>.raids`                            | não          | objeto                                       | nenhum                                      | Altera as invasões: `every`, `start`, `waves` e `points`                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.raids.every`                      | não          | inteiro maior que 0                          | nenhum                                      | Ticks que um jogador passa aqui antes de uma invasão começar nele. Requer `start`                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids.start`                      | com `every`  | id de invasão ou lista de ids                | nenhum                                      | A invasão que o relógio inicia, ou as invasões entre as quais escolhe ao acaso                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.waves`                      | não          | número maior que 0, até 100                  | `1`                                         | Multiplica quantas vagas uma invasão envia                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.points`                     | não          | número de 0 a 100                            | `1`                                         | Multiplica os pontos que uma invasão vencida paga                                                                                                                                                                                                                                                                                                                                                          |

Qualquer outra chave num ambiente, ou uma das chaves `sky` acima, é ignorada com um erro no registo. Um mundo guardado com um ambiente que o pacote já não nomeia volta ao aspeto próprio da dimensão.

### Estações

*dimensões*

Uma estação é um ambiente, e `seasons` liga e desliga os ambientes da dimensão num ciclo anual.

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

Os biomas podem seguir um ciclo próprio com `tracks`, e `exclude` mantém as estações fora de alguns biomas:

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

Cada entrada de `order` nomeia um ambiente, ou uma lista de nomes para alternar em conjunto, e as entradas revezam-se, cada uma durante `days` dias, antes de o ciclo recomeçar. Uma lista só pode ter um ambiente que cubra a dimensão inteira; os restantes precisam de `biomes`, como `autumnlocal` acima. O bloco `environments` tem de estar no mesmo ficheiro de dimensão.

`start` é um número inteiro de dias, `0` por defeito, em que o ciclo é adiantado: com `"start": 2` e `"days": 2`, o dia 0 do mundo já está na segunda entrada de `order`, e o progresso do ano desloca-se com ele. Um número negativo desloca-o para trás.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` define em que contam os dias as estações. `worldTime`, a predefinição, é o relógio do Overworld, por isso um comando ou uma cama que mova a hora move também a estação. `totalTime` conta os ticks que o mundo já correu, que `/time set` e dormir nunca alteram. `ownDay` conta os dias com um contador próprio que o RDPL guarda com o mundo, um por dimensão: avança um de cada vez que o dia do Overworld muda, e um salto de `/time set` ou `/time add` por vários dias não o move, enquanto uma noite passada a dormir conta um dia. Um mundo que ainda não tem contador começa-o no dia atual.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Um dia são 24000 ticks do relógio do Overworld, o mesmo dia que o gatilho `day` das cartas conta, em qualquer dimensão que tenha estações. O dia 0 começa a primeira estação. O servidor verifica uma vez por segundo, com a dimensão carregada ou não: quando a estação muda, desliga os ambientes da anterior e liga os da seguinte, e regista `Dimension X enters the season 'name' on day N` no registo, com o primeiro nome da entrada. Só mexe nos nomes listados em `order`.

Um comando ou uma cama que mova o relógio move também a estação, e um mundo carrega na estação a que o seu dia pertence. Com `ownDay`, a estação é a que o contador guardado indica, e um mundo carrega nela. Um ambiente ligado à mão mantém-se até à próxima mudança de estação. Um ambiente de bioma é colocado sobre as definições próprias da dimensão, não sobre a estação, pelo que repete qualquer tonalidade que queira manter. `rules.weatherSpeed` só atua no Overworld ou numa dimensão com `weather.cycle`.

| Chave                     | Obrigatório   | Valor                                              | Predefinição   | O que faz                                                                                                                       |
| ------------------------- | ------------- | -------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`                 | não           | objeto                                             | nenhum         | Liga e desliga os ambientes da dimensão num ciclo anual                                                                         |
| `seasons.days`            | com `seasons` | inteiro maior que 0                                | nenhum         | Dias que cada estação dura                                                                                                      |
| `seasons.start`           | não           | número inteiro                                     | 0              | Dias de quanto o ciclo é avançado; um valor negativo atrasa-o                                                                   |
| `seasons.clock`           | não           | `worldTime`, `totalTime`, `ownDay`                 | `worldTime`    | Em que contam os dias as estações: a hora do Overworld, os ticks que o mundo já correu, ou um contador de dias próprio guardado |
| `seasons.order`           | com `seasons` | lista de nomes de ambientes ou de listas de nomes  | nenhum         | As estações por ordem. Uma entrada que é lista alterna os seus ambientes em conjunto                                            |
| `seasons.tracks`          | não           | lista de objetos                                   | nenhum         | Biomas com um ciclo próprio, em vez de `order`                                                                                  |
| `seasons.tracks[].biomes` | com track     | lista de nomes de biomas                           | nenhum         | Nomes de biomas como `minecraft:desert`, ou `#TYPE` para um tipo de bioma do Forge. A track cobre apenas estes biomas           |
| `seasons.tracks[].days`   | não           | número inteiro acima de 0                          | `seasons.days` | Dias que dura cada estação da track                                                                                             |
| `seasons.tracks[].order`  | com track     | lista de nomes de ambientes, ou de listas de nomes | nenhum         | As estações da track, por turnos. Cada nome é um ambiente sem `biomes` que nenhuma outra ordem ou track nomeia                  |
| `seasons.exclude`         | não           | lista de nomes de biomas                           | nenhum         | Biomas onde as estações não alteram a velocidade de crescimento nem a tonalidade da relva, folhagem e bétula                    |
| `seasons.excludeRules`    | não           | booleano                                           | `false`        | `true`: as `rules`, `spawning` e `raids` de uma estação também ficam de fora dos biomas excluídos. `false`: aplicam-se          |

Uma track dá aos biomas que nomeia um ciclo próprio, em vez do `order` principal: as entradas da track alternam, cada uma durante os `days` da track, aconteça o que acontecer ao ciclo principal, e um ambiente de track cobre apenas os biomas da track. Os seus nomes têm de ser ambientes do mesmo ficheiro de dimensão sem `biomes` próprios, e nenhum nome pode estar no `order` principal ou noutra track. Um ambiente de track deixa os outros blocos de ambiente da dimensão em paz apenas onde não tem blocos seus: nos seus biomas substitui por inteiro o `growth`, `rules`, `sky` e o resto da estação, pelo que um ambiente de track sem `rules` não traz ali neve sazonal, e um com `growth` limita as culturas às plantas que lista, como o `byBlock` faz acima. Quando dois ambientes cobrem o mesmo bioma, ganha o que foi ligado por último, como acontece com o céu. As tracks seguem o mesmo relógio que o `order`; o relógio das estações, o sensor, a dica `year` e a definição de cartão `season` leem apenas o `order`.

`exclude` lista biomas, por nome ou `#TYPE` como em `biomes`, onde os ambientes de estação não se aplicam ao crescimento das plantas nem à tonalidade da relva, folhagem e bétula: nenhuma velocidade de crescimento vinda de uma estação, seja a sua própria, a de uma track ou a de um ambiente de bioma, e a cor simples do bioma. A tonalidade própria da dimensão e um ambiente ligado à mão continuam a aplicar-se, e o céu continua a seguir a estação como antes. O mesmo vale para os blocos `rules`, `spawning` e `raids` da estação, a não ser que `excludeRules` seja `true`: nesse caso, os biomas excluídos também não recebem nenhum destes da estação. `exclude` ganha a uma track que nomeie o mesmo bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Relógio das estações

*itens*

Um item com `seasonClock` é um relógio das estações. O modelo dele lê a estação através de dois predicados, e um clique direito diz a quem o segura a estação e o dia em que vai.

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

E o modelo dele, `assets/mypack/models/item/season_clock.json`, com uma imagem para cada uma de quatro estações:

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

| Chave                   | Obrigatório | Valor                       | Predefinição       | O que faz                                                                                                                            |
| ----------------------- | ----------- | --------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `seasonClock`           | não         | `true` ou objeto            | nenhum             | Faz do item um relógio das estações. `true` lê a dimensão em que está quem o segura                                                  |
| `seasonClock.dimension` | não         | nome de registo da dimensão | a de quem o segura | De que dimensão mostra as estações                                                                                                   |
| `seasonClock.message`   | não         | booleano                    | `true`             | `true`: um clique direito diz a quem o segura a estação e o dia dentro dela. `false`: um clique direito não diz nada a quem o segura |

| Predicado     | Valor                 | O que faz                                                                                                                                                     |
| ------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | decimal de 0 a 1      | Quanto do ano já passou: o número da estação mais a fração dos dias dela já decorridos, a dividir pelo número de estações. 0 onde a dimensão não tem estações |
| `rdpl:season` | inteiro a partir de 0 | O número da estação, 0 para a primeira entrada de `order`. Permite escolher imagens por estação em vez de por fração. 0 onde a dimensão não tem estações      |

Uma substituição aplica-se quando o predicado atinge o seu valor, e ganha a última que se aplica, por isso vão do menor para o maior, como na bússola localizadora com `angle`. Onde a dimensão não tem estações, a mensagem di-lo.

### Sensor das estações

*blocos*

Um bloco do tipo `seasonSensor` emite sinal de redstone conforme a estação de uma dimensão, e um comparador lê o mesmo número. Verifica o relógio de 100 em 100 ticks.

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

Um sensor que dá 15 no inverno e 0 em todas as outras estações, um de quatro que um pacote pode construir para as quatro estações:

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

| Chave                    | Obrigatório   | Valor                                           | Predefinição                         | O que faz                                                                                                                                                                           |
| ------------------------ | ------------- | ----------------------------------------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | com esse tipo | objeto                                          | nenhum                               | Um bloco que emite sinal de redstone conforme a estação                                                                                                                             |
| `seasonSensor.dimension` | não           | nome de registo da dimensão                     | a do próprio bloco                   | De que dimensão lê as estações                                                                                                                                                      |
| `seasonSensor.output`    | não           | objeto, nome da estação para potência de 1 a 15 | distribuição uniforme pelas estações | A potência de cada estação. Uma estação omitida recebe `others`, ou, sem ele, `(índice + 1) * 15 / quantidade`, arredondado por defeito, por isso quatro estações dão 3, 7, 11 e 15 |
| `seasonSensor.others`    | não           | número, de 0 a 15                               | distribuição uniforme pelas estações | A potência de cada estação que `output` deixa de fora. `0` faz um sensor que só está ligado nas estações que lista                                                                  |

A potência é o estado de bloco `power`, por isso o blockstate precisa de uma variante para cada um dos 16 valores. Os nomes das variantes são exatamente `power=0` a `power=15`: o bloco não tem outra propriedade, por isso não há parte `blocks=` nem `variant=`. Uma dimensão sem estações deixa-o em 0. Uma estação em `output` é designada pelo primeiro ambiente da sua entrada em `order`.

## Corpos do Galacticraft

*o mundo*

`<namespace>/celestial/*.json` e o bloco `galacticraft` de `<namespace>/dimensions/*.json`

Com o Galacticraft instalado, um pacote pode pôr os seus próprios sistemas estelares, planetas, luas, cinturas de asteroides e estações espaciais no mapa estelar do Galacticraft, e fazer de uma dimensão do pacote um lugar para onde um foguetão voa. Sem o Galacticraft, tudo isso é ignorado: os ficheiros de `celestial/` são ignorados e uma dimensão com um bloco `galacticraft` não é registada, e o registo di-lo.

O nome de um corpo no mapa vem do ficheiro de lang do pacote, sob a chave que o Galacticraft usa: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` ou, para uma estação, `satellite.<name>`. Um subsistema usa `planet.<name>`, e uma cintura de asteroides usa `planet.<name>` à volta de uma estrela e `moon.<name>` à volta de um planeta, subsistema ou lua. Uma galáxia usa `galaxy.<name>`, mostrada na lista de galáxias e por cima dos seus sistemas.

### Sistemas estelares e corpos só de mapa

*corpos do Galacticraft*

`<namespace>/celestial/*.json`

Um ficheiro aqui é um sistema estelar, um subsistema, ou um planeta ou lua que fica no mapa sem lugar onde aterrar.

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

| Chave         | Obrigatório     | Valor                                         | Predefinição           | O que faz                                                                                                                                                                                    |
| ------------- | --------------- | --------------------------------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sim             | `system`, `planet`, `subsystem`, `moon`       |                        | O que o ficheiro cria                                                                                                                                                                        |
| `galaxy`      | não             | texto, `a-z`, `0-9` e `_`                     | `milky_way`            | A galáxia de um sistema. Um nome que nenhum sistema tenha usado ainda inicia uma nova galáxia, com o seu próprio mapa                                                                        |
| `galaxyImage` | não             | caminho da textura                            | a imagem da Via Láctea | O mosaico da galáxia na lista de galáxias. É definido pelo primeiro sistema de uma galáxia; lido apenas com o GalaxySpace                                                                    |
| `mapPosition` | para um sistema | `[x, y]` ou `[x, y, z]`                       |                        | Onde o sistema fica no mapa da galáxia. O Galacticraft multiplica o valor por 500, e a órbita exterior de Sol chega a cerca de 0,33, pelo que um sistema próximo usa valores inferiores a 1. |
| `star`        | não             | objeto de [chaves de mapa](#chaves-de-mapa)   |                        | A estrela do sistema, desenhada no seu centro                                                                                                                                                |
| `requires`    | não             | lista de ids de mods ou namespaces de pacotes | nenhum                 | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                    |

Um planeta, subsistema ou lua aqui aceita as [chaves de mapa](#chaves-de-mapa) com um `tier` predefinido de `0`. Vão para o mapa depois de todos os sistemas, primeiro os subsistemas, depois os planetas, depois as luas, pelo que cada um pode orbitar um corpo do mesmo pacote.

Com o GalaxySpace, o mapa de galáxias do AsmodeusCore lista todas as galáxias que contêm um sistema e alterna entre elas, desenhando uma galáxia de cada vez, pelo que um `mapPosition` conta dentro da sua própria galáxia. Um corpo numa galáxia diferente daquela de onde parte o seu foguetão precisa do nível máximo de foguetão. O mapa do próprio Galacticraft não tem alternância de galáxias: desenha todos os sistemas em conjunto, seja qual for a galáxia, e a galáxia aparece apenas como o nome por cima do sistema.

Uma lua, ou uma cintura de asteroides, pode indicar outra lua como `parent`. Orbita essa lua no mapa da galáxia, com o anel da sua órbita centrado na lua, e aparece quando essa lua é selecionada, tal como as luas de um planeta aparecem quando o planeta é selecionado. A lua que indica pode vir de qualquer ficheiro `celestial/` ou dimensão, por qualquer ordem.

Um subsistema é uma segunda estrela que orbita a estrela do sistema. O Galacticraft trata-o como um planeta, pelo que orbita como um, mas o mapa desenha-o com o ícone do Sol, o seu nível é sempre `-1` e não tem dimensão, pelo que nenhum foguetão voa para lá. Só uma lua ou uma cintura de asteroides pode indicá-lo como `parent`; um planeta ou estação espacial que o faça fica fora do mapa, e o registo diz porquê. Com o GalaxySpace, o mapa do AsmodeusCore trata-o como uma estrela e desenha à sua volta o brilho do seu `starColor` de `galaxyspace`.

### Chaves de mapa

*corpos do Galacticraft*

Todos os corpos, seja um ficheiro de `celestial/`, a `star` de um sistema ou o bloco `galacticraft` de uma dimensão, colocam-se no mapa com estas chaves.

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

| Chave            | Obrigatório             | Valor                             | Predefinição                                                                    | O que faz                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | ----------------------- | --------------------------------- | ------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`           | não                     | texto                             | o nome do ficheiro                                                              | O nome do corpo, que a sua chave de lang e todos os `parent` usam                                                                                                                                                                                                                                                                                                        |
| `parent`         | para uma lua ou estação | nome                              | `sol` para um planeta, subsistema ou cintura                                    | O sistema que um planeta ou subsistema orbita, o planeta, subsistema ou lua que uma lua orbita, o planeta ou lua que uma estação orbita, ou um sistema, planeta, subsistema ou lua para uma cintura de asteroides                                                                                                                                                        |
| `icon`           | não                     | caminho da textura                | o ícone de Marte, da Lua, do Sol, de asteroide ou de estação do Galacticraft    | A imagem no mapa                                                                                                                                                                                                                                                                                                                                                         |
| `relativeSize`   | não                     | número decimal                    | `1.0`, uma lua ou estação `0.2667`                                              | O seu tamanho no mapa                                                                                                                                                                                                                                                                                                                                                    |
| `distance`       | não                     | número decimal                    | `1.0`, uma lua `13`, uma estação `9`                                            | A que distância orbita                                                                                                                                                                                                                                                                                                                                                   |
| `scaledDistance` | não                     | número decimal                    | `distance`                                                                      | Não muda nada que se veja nos corpos do RDPL. O mapa do Galacticraft posiciona e ordena os corpos apenas por `distance`. O único leitor é o AsmodeusCore, que usa a diferença entre os dois para desenhar uma faixa de anéis à volta de um corpo cuja cor de anel é um dos seus próprios valores marcadores, e um `ringColor` hexadecimal nunca pode ser um deles        |
| `orbitTime`      | não                     | número decimal, anos              | `1.0`, uma lua `100`, uma estação `20`                                          | Quanto tempo demora uma órbita no mapa. Negativo corre ao contrário                                                                                                                                                                                                                                                                                                      |
| `phaseShift`     | não                     | número decimal, radianos          | `0`, uma estação espaçada                                                       | Onde da sua órbita começa. Uma estação sem ele começa 2.4 radianos depois da última estação à volta do mesmo planeta, incluindo as estações das suas luas, para que duas não partilhem o mesmo ponto                                                                                                                                                                     |
| `spin`           | não                     | número decimal, graus por segundo | `0`                                                                             | Mantém o ícone a rodar em torno do centro no mapa, no sentido dos ponteiros do relógio, como o `spin` de um corpo do céu. Negativo roda no sentido contrário. O `ring` não roda com ele                                                                                                                                                                                  |
| `ring`           | não                     | caminho da textura                | nenhum                                                                          | Apenas para um planeta ou lua. Uma imagem só do anel, vista de viés e mais larga do que alta, desenhada à volta do corpo no mapa, por trás e pela frente dele, como o GalaxySpace faz com o de Saturno. Um anel integrado em `icon` comprimiria o planeta no quadrado do ícone. Um [corpo do céu](#o-bloco-sky) que indique este corpo mostra o mesmo anel               |
| `ringSize`       | não                     | número decimal                    | `2.5`                                                                           | A largura do anel como múltiplo da largura do corpo no mapa                                                                                                                                                                                                                                                                                                              |
| `ringFront`      | não                     | texto                             | `bottom`                                                                        | Qual metade da imagem `ring` passa à frente do corpo: `bottom`, `top`, `left` ou `right`. A metade oposta é desenhada por trás. O valor predefinido serve um anel inclinado mais largo que alto; um anel quase vertical, mais alto que largo, usa `left` ou `right`, para que a imagem seja desenhada inteira. Qualquer outro valor é registado no log e usa-se `bottom` |
| `ringColor`      | não                     | cor hexadecimal                   | `19E599`                                                                        | A linha da órbita, onde o mapa desenha uma                                                                                                                                                                                                                                                                                                                               |
| `tier`           | não                     | número inteiro                    | `1` para uma dimensão, o do seu `parent` para uma estação, `0` nos outros casos | O nível de foguetão que o mapa mostra que precisa. Com o GalaxySpace, o mapa do AsmodeusCore calcula antes o nível a partir da distância, e um corpo à volta de outra estrela precisa do nível máximo, a menos que `enableNewTierSystem` esteja a `false` em `config/AsmodeusCore/core.conf`                                                                             |

### O bloco `galacticraft`

*corpos do Galacticraft*

`<namespace>/dimensions/*.json`

Um bloco `galacticraft` num ficheiro de dimensão faz dessa dimensão um planeta ou lua próprio, ou uma [cintura de asteroides](#cinturas-de-asteroides) ou uma [estação espacial](#estações-espaciais). Tudo o que fica fora do bloco, o céu, a física, o tempo e a meteorologia, continua a ser da dimensão e funciona da mesma forma com ou sem o Galacticraft; o bloco contém apenas o que o Galacticraft lê.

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

O bloco aceita as [chaves de mapa](#chaves-de-mapa), mais:

| Chave             | Obrigatório | Valor                                    | Predefinição                    | O que faz                                                                                                                                                    |
| ----------------- | ----------- | ---------------------------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`            | não         | `planet`, `moon`, `asteroids`, `station` | `planet`                        | O que é a dimensão                                                                                                                                           |
| `reachable`       | não         | booleano                                 | `true`                          | `true`: os foguetões chegam lá. `false`: está no mapa mas nenhum foguetão vai lá                                                                             |
| `minTier`         | não         | número inteiro                           | `tier`                          | O nível de foguetão mais baixo que pode aterrar                                                                                                              |
| `landing`         | não         | `lander`, `parachute`, `balloons`        | `lander`                        | Como um jogador desce. `balloons` precisa do Galacticraft Planets e é um módulo de aterragem sem ele. O `disableLander` do Galacticraft força `parachute`    |
| `landingHeight`   | não         | número decimal                           | `900`, um paraquedas `250`      | A altura a que um jogador chega                                                                                                                              |
| `arrival`         | não         | `departure`, `spawn`                     | `departure`                     | Aterrar por cima do local de onde o foguetão descolou, ou por cima do spawn desta dimensão                                                                   |
| `exitHeight`      | não         | número decimal                           | `-1`                            | A altura a que um foguetão que sai desta dimensão a deixa. Acima de `0` define a altura; `-1` mantém o padrão `1200`, ou o teto de um mundo rubic mais `944` |
| `rocketGui`       | não         | caminho da textura                       | o da Superfície do Galacticraft | O ecrã de voo                                                                                                                                                |
| `checklist`       | não         | lista de textos                          | nenhum                          | Chaves da lista de verificação do Galacticraft mostradas antes do lançamento                                                                                 |
| `meteorFrequency` | não         | número decimal                           | de `density`                    | Quão raramente caem meteoros: junto a cada jogador, cerca de uma vez por este número de vezes 750 ticks. `0` impede-os                                       |
| `fuelMultiplier`  | não         | número decimal                           | `1.0`                           | Combustível que um foguetão gasta ao partir daqui                                                                                                            |
| `soundReduction`  | não         | número decimal                           | de `density`                    | Quanto mais baixo é o som neste ar                                                                                                                           |
| `solarEnergy`     | não         | número decimal                           | `1.0`                           | Produção dos painéis solares aqui                                                                                                                            |
| `netherPortals`   | não         | booleano                                 | `false`                         | `true`: os portais do Nether acendem-se aqui. `false`: não se acendem aqui                                                                                   |

| Chave de `atmosphere` | Obrigatório | Valor                                                                                   | Predefinição                  | O que faz                                                                                               |
| --------------------- | ----------- | --------------------------------------------------------------------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------- |
| `gases`               | não         | lista de `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | nenhum                        | O ar. Nenhum é vácuo, e o fogo precisa de `OXYGEN`                                                      |
| `breathable`          | não         | booleano                                                                                | oxigénio e sem CO2            | `true`: os jogadores respiram sem fato. `false`: precisam de fato                                       |
| `corrosive`           | não         | booleano                                                                                | `false`                       | `true`: corrói a armadura sem um controlador de escudo. `false`: não corrói a armadura                  |
| `temperature`         | não         | número decimal                                                                          | `0`                           | O nível térmico do Galacticraft. Abaixo de 0 é frio e acima é quente; o isolamento térmico responde-lhe |
| `wind`                | não         | número decimal                                                                          | `1.0` com gases, `0` sem eles | Move bandeiras e alimenta a energia eólica                                                              |
| `density`             | não         | número decimal                                                                          | `1.0`                         | Quão espesso é o ar. Define as predefinições de meteoros e de som                                       |

| Chave de `dungeon` | Obrigatório | Valor                  | Predefinição | O que faz                                                |
| ------------------ | ----------- | ---------------------- | ------------ | -------------------------------------------------------- |
| `spacing`          | não         | número inteiro, blocos | `0`          | Distância entre masmorras do Galacticraft. `0` é nenhuma |
| `chest`            | não         | tabela de saque        | nenhum       | O saque nos seus baús                                    |

O Galacticraft só constrói as suas masmorras no seu próprio terreno, pelo que `dungeon` só importa onde algo execute o gerador de masmorras do Galacticraft; o terreno do RDPL não o faz.

O aspeto e o som da chuva num planeta são do próprio bloco [`weather.rain`](#o-bloco-weather) da dimensão, como no exemplo acima.

**Quem regista a dimensão.** A dimensão de um corpo alcançável é registada pelo Galacticraft, para que os foguetões e os clientes multijogador a vejam; uma com `reachable: false` é registada pelo RDPL. Se o corpo não puder ser colocado, porque o seu `parent` é desconhecido ou o seu nome já está em uso, a dimensão não é registada, e o registo diz porquê.

### Cinturas de asteroides

*corpos do Galacticraft*

`<namespace>/dimensions/*.json`

Uma dimensão cujo bloco `galacticraft` tem `kind: "asteroids"` é uma cintura de asteroides: o campo de asteroides do próprio Galacticraft, gerado num vazio. Precisa do Galacticraft Planets e de um `terrain` do tipo `void`; sem qualquer um deles a dimensão não é registada, e o registo diz porquê.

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

O `parent` de uma cintura é um sistema estelar, um planeta, um subsistema ou uma lua. À volta de um sistema fica no mapa como um planeta, e à volta de um planeta, subsistema ou lua como uma lua. Aceita todas as chaves do [bloco `galacticraft`](#o-bloco-galacticraft) exceto estas, que uma cintura ignora:

| Chave           | Numa cintura                                                                                                |
| --------------- | ----------------------------------------------------------------------------------------------------------- |
| `landing`       | Um jogador chega numa cápsula de entrada no asteroide mais próximo, como na cintura do próprio Galacticraft |
| `landingHeight` | A cápsula de entrada define a sua própria altura                                                            |
| `arrival`       | A cápsula de entrada escolhe o asteroide                                                                    |
| `dungeon`       | Uma cintura de um pacote não tem bases abandonadas                                                          |

Uma cintura aceita ainda uma chave só sua, que tanto o mapa do Galacticraft como o do AsmodeusCore desenham:

| Chave       | Obrigatório | Valor          | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                             |
| ----------- | ----------- | -------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | não         | número decimal | `0`          | Quão larga é desenhada no mapa a zona da cintura, nas unidades de `distance` e centrada na sua órbita, com contorno e preenchimento em `ringColor`. `0` desenha a linha de órbita simples. A cintura do próprio Galacticraft é desenhada com 0.08 vezes a sua distância de largura. O mapa do AsmodeusCore só mostra a zona enquanto as suas zonas estiverem ativadas |

O céu, a gravidade, o tempo e a meteorologia são chaves da própria dimensão, como em qualquer planeta de um pacote. Cinco delas têm uma predefinição diferente numa cintura, para corresponder à do próprio Galacticraft:

| Chave                                | Sem ela                                                                                                              |
| ------------------------------------ | -------------------------------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, pelo que o nevoeiro e o horizonte são pretos                                                               |
| `sky.renderClouds`                   | `false`                                                                                                              |
| `sky.sunriseColors`                  | `false`, uma cintura não tem pôr do sol                                                                              |
| `sky.sun`, `sky.bodies`, `sky.stars` | É desenhado o céu de asteroides do próprio Galacticraft: um pequeno sol branco, sem lua e um campo de estrelas denso |
| `time.dayLength`                     | Sem dia: o sol fica parado no horizonte e é sempre de dia                                                            |

Definir qualquer um de `sun`, `bodies` ou `stars` desenha antes o céu do pacote, e `sky.renderSky` a `false` continua a não desenhar nenhum. Definir `time.dayLength`, mesmo como `24000`, ou `sky.fixedTime` dá à cintura um dia próprio.

### Estações espaciais

*corpos do Galacticraft*

`<namespace>/dimensions/*.json`

Um ficheiro de dimensão cujo bloco `galacticraft` tem `kind: "station"` permite aos jogadores construir uma estação espacial em órbita de qualquer planeta ou lua que um foguetão alcance, incluindo os de outro mod, a menos que já tenha uma estação espacial própria, através do botão do mapa do próprio Galacticraft e da sua própria dimensão de órbita. O ficheiro é o tipo de estação, não uma estação: cada estação que um jogador constrói é uma dimensão própria, que o Galacticraft cria e mantém.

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

| Chave       | Obrigatório | Valor                              | Predefinição                                 | O que faz                                                                                                                                                                                                                                                                                         |
| ----------- | ----------- | ---------------------------------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | sim         | `station`                          |                                              | Faz do ficheiro uma estação                                                                                                                                                                                                                                                                       |
| `parent`    | sim         | nome                               |                                              | O planeta ou lua que orbita: qualquer um alcançável, incluindo os de outro mod, que não tenha uma estação espacial própria. A estação de uma lua orbita a lua no mapa e aparece quando a lua é selecionada                                                                                        |
| `tier`      | não         | número inteiro                     | o do `parent`                                | O nível de foguetão que chega à estação                                                                                                                                                                                                                                                           |
| `showName`  | não         | booleano                           | `false`                                      | `true`: o mapa lista cada estação sob o `name` deste ficheiro onde o Galacticraft escreve `Station: <owner>`; a linha do dono mantém-se. Uma estação renomeada pelo dono mantém o nome do dono. `false`: o mapa mostra só a linha `Station: <owner>` do Galacticraft, sem o `name` deste ficheiro |
| `recipe`    | não         | objeto de ingrediente e quantidade | a receita de estação do próprio Galacticraft | O que custa construir uma. Um ingrediente é um nome do dicionário de minérios, `modid:item` ou `modid:item:meta`                                                                                                                                                                                  |
| `checklist` | não         | lista de textos                    | nenhum                                       | Chaves da lista de verificação do Galacticraft mostradas antes do lançamento                                                                                                                                                                                                                      |

As outras [chaves de mapa](#chaves-de-mapa) colocam a estação no mapa. Nada mais no bloco `galacticraft` se aplica: uma estação tem o ar, a gravidade e a chegada de estação do próprio Galacticraft.

Fora do bloco, uma estação lê estas chaves de dimensão e nenhuma outra, exceto `physics`:

| Chave                                                           | Sem ela                                                        |
| --------------------------------------------------------------- | -------------------------------------------------------------- |
| `id`                                                            | Obrigatório. A estação ocupa este id e o seguinte              |
| `sky.skyColor`, `sky.fogColor`                                  | As cores de órbita do Galacticraft                             |
| `sky.starBrightness`                                            | As estrelas de órbita do Galacticraft                          |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | O céu de órbita do Galacticraft, com o seu corpo-pai por baixo |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                         |
| `time.dayLength`                                                | `24000`                                                        |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Aplicadas a todas as estações do ficheiro, ver abaixo          |

A linha `physics` é a única exceção ao "nenhuma outra": o código de física procura a dimensão de uma estação através do ficheiro da estação, por isso cada estação construída a partir do ficheiro recebe os seus valores de `physics`.

**Ids.** `id` e `id + 1` são ids de tipo de dimensão, não a dimensão da estação; ambos têm de estar livres. Cada estação construída recebe o id de dimensão livre seguinte no momento em que é construída, e o Galacticraft guarda esse id, o dono e o nome da estação na gravação do mundo, pelo que a estação volta com o mesmo id depois de um reinício. A sua pasta de gravação é a do Galacticraft, `DIM_SPACESTATION<id>`.

**Um tipo de estação por corpo.** Um planeta ou lua que já tenha uma estação, de outro pacote ou de outro mod, mantém-na: a segunda não é registada, e o registo di-lo.

### GalaxySpace e ExtraPlanets

*corpos do Galacticraft*

`<namespace>/celestial/*.json` e o bloco `galacticraft` de `<namespace>/dimensions/*.json`

Dois extras do Galacticraft leem mais sobre um corpo do que o Galacticraft. Um objeto `galaxyspace`, num planeta ou lua de `celestial/`, na `star` de um sistema ou no bloco `galacticraft` de uma dimensão, tem efeito quando o GalaxySpace está instalado. Um objeto `extraplanets`, apenas no bloco `galacticraft` de uma dimensão, tem efeito quando o ExtraPlanets está instalado. Sem o extra, o seu objeto não faz nada e o registo di-lo uma vez por corpo, que continua a ser criado como um corpo simples do Galacticraft. Um planeta pode orbitar um sistema do GalaxySpace, como `tauceti`, `barnards`, `acentauri` ou `proxima`, com ou sem estes objetos.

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

O `gravity` e o `dayLength` de uma dimensão são também o que o GalaxySpace mostra para o corpo e usa para ele; não precisam de chave própria.

| Chave de `galaxyspace` | Obrigatório | Valor                                                                                            | Predefinição                     | O que faz                                                                                                                                                                                                                                    |
| ---------------------- | ----------- | ------------------------------------------------------------------------------------------------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`             | não         | número decimal                                                                                   | `0`                              | Pressão do ar. Acima de `10` provoca náusea, acima de `25` lentidão, acima de `35` cegueira e acima de `45` dano, a menos que a armadura do GalaxySpace ou a sua config o impeça                                                             |
| `radiation`            | não         | booleano                                                                                         | `false`                          | `true`: radiação solar, que se acumula num jogador que esteja à luz do dia sob céu aberto a menos que a sua armadura o proteja. `false`: não se acumula radiação solar                                                                       |
| `class`                | não         | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | nenhum                           | A classe de planeta que o mapa do GalaxySpace e o livro-guia mostram                                                                                                                                                                         |
| `orbitEccentricity`    | não         | `[x, y]`                                                                                         | `[0, 0]`                         | Estica a órbita que o mapa do GalaxySpace desenha ao longo de cada eixo. `0` ou menos deixa esse eixo redondo                                                                                                                                |
| `orbitOffset`          | não         | `[x, y]`                                                                                         | `[0, 0]`                         | Desloca o centro dessa órbita                                                                                                                                                                                                                |
| `freezeBlocks`         | não         | booleano                                                                                         | `true`                           | `true`: o metano líquido e o hélio-hidrogénio líquido do GalaxySpace colocados fora de ar selado se transformam em fogo com calor intenso ou desaparecem com frio intenso; a água nunca é alterada. `false`: esses fluidos não são alterados |
| `thermalVariation`     | não         | número decimal                                                                                   | `0`                              | Quanto oscila o nível térmico entre o meio-dia e a meia-noite, como fração de `atmosphere.temperature`, ou por este valor quando esta é `0`. Precisa do sistema térmico avançado do GalaxySpace                                              |
| `solarWind`            | não         | número decimal                                                                                   | o tamanho da estrela ao quadrado | Produção dos painéis de vento solar do GalaxySpace aqui                                                                                                                                                                                      |
| `weather`              | não         | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | nenhum                           | Uma tempestade que vem e vai. Uma tempestade de poeira magoa quem estiver sob céu aberto, a chuva meteórica larga meteoros, uma tempestade de relâmpagos faz cair raios                                                                      |
| `weatherFrequency`     | não         | número decimal                                                                                   | `1`                              | Raridade da tempestade de relâmpagos: cerca de um raio por cada (valor × 100) verificações, por isso quanto maior o valor, mais rara; abaixo de 0,01 não há nenhum. Só com `weather` `LIGHTNING_STORM`                                       |
| `starType`             | não         | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | nenhum                           | O tipo de uma estrela, mostrado no mapa do GalaxySpace                                                                                                                                                                                       |
| `starColor`            | não         | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, ou uma classe `M1` a `O3`      | nenhum                           | A classe de cor de uma estrela, mostrada no mapa do GalaxySpace                                                                                                                                                                              |
| `auraColor`            | não         | cor hexadecimal                                                                                  | a cor de `starColor`             | A cor do brilho à volta de uma estrela no mapa do GalaxySpace, no lugar da cor de `starColor`                                                                                                                                                |
| `habitableZone`        | não         | `[distance, width]`                                                                              | `[0, 0]`                         | A faixa à volta de uma estrela que o mapa do GalaxySpace marca como habitável                                                                                                                                                                |

`starType`, `starColor`, `auraColor` e `habitableZone` são lidos apenas na `star` de um sistema ou num subsistema, e `orbitEccentricity` e `orbitOffset` também num subsistema; os restantes apenas num planeta ou lua. O GalaxySpace desenha as suas tempestades por planeta, pelo que a tempestade de um pacote atua mas não mostra um céu próprio.

| Chave de `extraplanets` | Obrigatório | Valor                                                          | Predefinição                                      | O que faz                                                                                                                                                    |
| ----------------------- | ----------- | -------------------------------------------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pressure`              | não         | número inteiro, `0` a `100`                                    | nenhum                                            | Pressão do ExtraPlanets. Acima de `0` magoa um jogador sem um fato espacial do ExtraPlanets, e aparece no seu HUD                                            |
| `radiation`             | não         | número inteiro, `0` a `100`                                    | a predefinição do ExtraPlanets para outros extras | Radiação do ExtraPlanets, que se acumula num jogador cujo nível de fato não a cobre                                                                          |
| `temperatureDay`        | não         | número decimal                                                 | `atmosphere.temperature`                          | O nível térmico de dia, na escala do ExtraPlanets, que vai de cerca de `-140` a `100`. Precisa da opção de isolamento térmico de nível 3 e 4 do ExtraPlanets |
| `temperatureNight`      | não         | número decimal                                                 | `temperatureDay`                                  | O nível térmico de noite                                                                                                                                     |
| `lander`                | não         | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | o módulo de aterragem do Galacticraft             | O módulo de aterragem do ExtraPlanets em que um jogador desce, onde `landing` é `lander`                                                                     |

### Alterar os corpos de outro mod

*corpos do Galacticraft*

`<namespace>/celestial/*.json`

Um ficheiro com `kind` `override` altera o aspeto no mapa de um corpo que o Galacticraft ou outro mod já registou, em vez de acrescentar um. É aplicado depois de todos os mods carregarem, pelo que também chega aos planetas do próprio Galacticraft, que terminam a configuração tarde. Sem o Galacticraft, o ficheiro é ignorado.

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

| Chave         | Obrigatório | Valor                                     | Predefinição                 | O que faz                                                                                                                                            |
| ------------- | ----------- | ----------------------------------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sim         | `override`                                |                              | Faz do ficheiro uma alteração a um corpo que já existe                                                                                               |
| `body`        | sim         | chave de tradução                         |                              | O corpo a alterar, na forma de chave do Galacticraft, como `star.sol` ou `planet.saturn`                                                             |
| `icon`        | não         | caminho da textura                        | o do próprio corpo           | A imagem no mapa                                                                                                                                     |
| `ring`        | não         | caminho da textura                        | o do próprio corpo, se tiver | Apenas planeta ou lua. Uma imagem só do anel, na forma que a chave de mapa `ring` aceita. É desenhada no lugar de qualquer anel que o corpo já tenha |
| `ringSize`    | não         | número decimal                            | `2.5`                        | A largura do anel como múltiplo da largura do corpo no mapa                                                                                          |
| `ringFront`   | não         | texto                                     | `bottom`                     | Qual metade da imagem `ring` passa à frente do corpo, como na chave de mapa `ringFront`                                                              |
| `galaxyspace` | não         | objeto                                    |                              | `starType`, `starColor` e `auraColor`, lidos como em [GalaxySpace e ExtraPlanets](#galaxyspace-e-extraplanets). Precisam do GalaxySpace              |
| `requires`    | não         | lista de ids de mod ou namespaces de pack | nenhum                       | O ficheiro é ignorado a menos que todos estejam presentes                                                                                            |

O `body` é a chave do nome do corpo: `star.<name>` para a estrela principal de um sistema, `planet.<name>`, `moon.<name>` ou `satellite.<name>`. Os corpos do próprio Galacticraft são `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (módulo Asteroids), `moon.moon` e `satellite.spacestation.overworld`. Maiúsculas e minúsculas não importam, pelo que `planet.saturn` também encontra o `Saturn` do ExtraPlanets. Todo o corpo com essa chave é alterado, e uma chave que não corresponde a nenhum é registada como erro. O `starType` e o `starColor` de uma estrela substituem apenas esses valores e mantêm o resto do que o GalaxySpace guarda dela, como a zona habitável.

O nome de um corpo e o texto do seu painel de informação não são definidos aqui. Vêm das chaves de lang `<type>.<name>` e `gui.message.<name>.<line>.<0 or 1>.name`, em que a linha é `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` ou `meansurfacetemp`. Um ficheiro de lang no pack substitui-as como qualquer outro. Ao contrário de `body`, uma chave de lang mantém as maiúsculas e minúsculas com que o mod registou o corpo: o Mercury do ExtraPlanets é `planet.Mercury`.

O que aparece onde:

| Alteração | Mapa do Galacticraft | Mapa do GalaxySpace                                        | Mapa do ExtraPlanets                             |
| --------- | -------------------- | ---------------------------------------------------------- | ------------------------------------------------ |
| `icon`    | sim                  | sim, e a lista de galáxias lê o ícone da estrela principal | sim                                              |
| aura      | não                  | sim                                                        | não                                              |
| anel      | sim                  | sim, no lugar do anel que o GalaxySpace desenha            | sim, no lugar do anel que o ExtraPlanets desenha |

Um override deixa algumas coisas como estão: a descrição de um corpo nos mapas do GalaxySpace e do ExtraPlanets, que eles calculam a partir dos próprios dados, a aura de um buraco negro, que continua invisível, e a cor da linha da órbita. Um anel não pode ser removido, apenas substituído. O céu que um jogador vê dentro da dimensão de outro mod é desenhado por esse mod, pelo que só um ficheiro do pack no mesmo caminho de asset da textura do próprio mod o alcança.

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](05-creatures-and-hazards-2.md) · [Seguinte →](06-the-world-2.md)
