[Índice](../../HOWTO.md#português-portugal) · [← Anterior](06-the-world.md) · [Seguinte →](08-game-modes.md)

# Gerar o mundo

## Entradas de worldgen

*gerar o mundo*

`<namespace>/worldgen/*.json`

O caminho do ficheiro nomeia a entrada, e as formas `belt`, `field` e `vein` geram o seu ruído a partir dele, pelo que renomear um ficheiro move o que ele gera.

Descreve algo que se gera. Cada entrada é uma **forma** colocada por uma **dispersão**, filtrada por onde lhe é permitido estar.

```json
{
  "block": "mypack:ruby_ore",
  "blocks": [
    { "block": "mypack:ruby_ore", "weight": 80 },
    { "block": "minecraft:magenta_wool", "weight": 20 }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": ["minecraft:overworld"],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:windswept_hills"],
  "biomeTypes": ["mountain"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "prospectAs": "Ruby",
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Só `block` é obrigatório; tudo o resto pode ser omitido e assume a predefinição. `blocks` substitui `block` quando um só não chega e tem o seu próprio exemplo mais abaixo.

### O que coloca

*entradas de worldgen*

| Chave      | Obrigatório | Valor                               | Predefinição            | O que faz                                                                                       |
| ---------- | ----------- | ----------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------- |
| `block`    | sim         | nome de bloco                       |                         | O que é colocado                                                                                |
| `blocks`   | não         | lista de objetos                    | nenhum                  | Uma lista ponderada, usada em vez de um bloco. Ver abaixo                                       |
| `size`     | não         | número inteiro ou intervalo         | `8`                     | Quantos blocos uma tentativa coloca, ou quão grande é uma forma com raio                        |
| `attempts` | não         | número inteiro ou intervalo         | `8`                     | Quantas vezes tenta por chunk                                                                   |
| `replace`  | não         | lista de nomes de blocos ou objetos | `["minecraft:stone"]`   | O que pode substituir. Ver abaixo                                                               |
| `adjacent` | não         | lista de nomes de blocos ou objetos | nenhum                  | Só coloca onde um destes está entre os 26 blocos que tocam o ponto. Mesmas formas que `replace` |
| `sparse`   | não         | booleano                            | `false`                 | `true`: dispersa os blocos em vez de os juntar. `false`: junta-os                               |
| `shape`    | não         | objeto                              | `{ "type": "cluster" }` | A forma que toma. Ver [Formas](#formas)                                                         |
| `spread`   | não         | objeto                              | `{ "type": "even" }`    | Onde é posta. Ver [Dispersões](#dispersões)                                                     |

### Onde pode gerar

*entradas de worldgen*

| Chave                    | Obrigatório | Valor                    | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------ | ----------- | ------------------------ | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | não         | número inteiro           | `0`                | O y mais baixo em que coloca                                                                                                                                                                                                                                                                                                                                                              |
| `maxHeight`              | não         | número inteiro           | `64`               | O y mais alto em que coloca                                                                                                                                                                                                                                                                                                                                                               |
| `dimensions`             | não         | lista de ids de dimensão | todas as dimensões | Em que dimensões corre                                                                                                                                                                                                                                                                                                                                                                    |
| `dimensionsAreBlacklist` | não         | booleano                 | `false`            | `true`: as dimensões listadas são as que evita. `false`: só corre nelas                                                                                                                                                                                                                                                                                                                   |
| `biomes`                 | não         | lista de nomes de bioma  | todos os biomas    | Em que biomas é gerada. Um nome simples é lido primeiro no namespace do próprio pacote, depois como `minecraft`                                                                                                                                                                                                                                                                           |
| `biomeTypes`             | não         | lista de tipos de bioma  | nenhum             | Biomas por palavra de tipo, como `forest` ou `nether`                                                                                                                                                                                                                                                                                                                                     |
| `biomesAreBlacklist`     | não         | booleano                 | `false`            | `true`: os biomas e tipos de bioma listados são os que evita. `false`: só corre neles                                                                                                                                                                                                                                                                                                     |
| `minTemperature`         | não         | número decimal           | `-100.0`           | O bioma mais frio em que gera                                                                                                                                                                                                                                                                                                                                                             |
| `maxTemperature`         | não         | número decimal           | `100.0`            | O bioma mais quente em que gera                                                                                                                                                                                                                                                                                                                                                           |
| `minRainfall`            | não         | número decimal           | `-100.0`           | O bioma mais seco em que gera                                                                                                                                                                                                                                                                                                                                                             |
| `maxRainfall`            | não         | número decimal           | `100.0`            | O bioma mais húmido em que gera                                                                                                                                                                                                                                                                                                                                                           |
| `minDistanceFromSpawn`   | não         | número inteiro, blocos   | `0`                | A que distância do spawn do mundo antes de começar                                                                                                                                                                                                                                                                                                                                        |
| `caveRegions`            | não         | lista de nomes de região | nenhum             | Só gera dentro destas [regiões de cavernas](06-the-world.md#regiões-de-cavernas)                                                                                                                                                                                                                                                                                                          |
| `snap`                   | não         | `floor` ou `ceiling`     | nenhum             | Move primeiro cada tentativa na vertical até ao chão ou ao teto de caverna mais próximo                                                                                                                                                                                                                                                                                                   |
| `snapDepth`              | não         | número inteiro           | `0`                | Quão além da superfície `snap` depois se move, para baixo a partir de um chão e para cima a partir de um teto. `0` fica no espaço aberto contra a superfície, `1` é o próprio bloco da superfície, `2` o que está atrás dele. O que pode sobrescrever continua a ser governado por `replace`, pelo que é assim que um pacote faz uma faixa de um bloco logo sob o solo e não em cima dele |

### Placas de superfície e seguidores

*entradas de worldgen*

| Chave             | Obrigatório | Valor                             | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | ----------- | --------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | não         | lista de `block=weight`           | nenhum             | Blocos deixados espalhados à superfície sobre um filão que se gerou, para que um jogador perceba o que há debaixo do solo; escolhe-os de acordo com o conteúdo do filão. `empty=weight` deixa um sítio vazio. Uma entrada sem peso, ou com peso inferior a 1, é registada e deixada de fora, e nenhum é deixado nas ruas e nos edifícios de uma aldeia ou de uma cidade                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `indicatorCount`  | não         | número inteiro ou intervalo       | `1`                | Quantos sítios à superfície recebe cada filão gerado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `indicatorSpread` | não         | número inteiro, blocos            | `0`                | Até onde, para lá da área do filão, pode cair um indicador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `then`            | não         | lista de `name=weight` ou objetos | nenhum             | Entradas de worldgen que crescem a partir desta logo depois de ela se gerar, ligadas a ela: a origem do seguidor fica logo fora do bordo deste filão, na direção que `thenSpread` e `thenDepth` dão, pelo que os dois se tocam. Uma entrada é `name=weight`, ou um objeto com `name`, `weight` e os seus próprios `spread` e `depth` (inteiro ou intervalo) que substituem os do filão apenas para esse seguidor, de modo que uma lista possa mandar uma ponta de diamante para baixo e um ramo para o lado. Um nome simples é lido no namespace deste pacote, `empty=weight` não põe nada na fila. Um seguidor mantém a sua própria forma, blocos, tamanho e `replace`, mas dispensa as suas próprias tentativas, hipótese, faixa de altura e portões de bioma, e pode ele próprio trazer `then`, tão fundo quanto o pacote quiser; uma entrada que já se tenha gerado na mesma cadeia interrompe-a |
| `thenCount`       | não         | número inteiro ou intervalo       | `1`                | Quantos seguidores diferentes são escolhidos dessa lista por filão gerado, cada entrada no máximo uma vez, pelo que uma contagem igual ao tamanho da lista faz crescer todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `thenSpread`      | não         | número inteiro, blocos            | o raio da forma    | Quanto para o lado pode inclinar-se a direção em que um seguidor cresce, sorteado de menos este valor a mais este valor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `thenDepth`       | não         | número inteiro ou intervalo       | `0`                | Quanto para baixo (negativo) ou para cima se inclina a direção. `0` sem inclinação lateral pendura o seguidor a direito para baixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `prospectAs`      | não         | texto                             | o nome do ficheiro | Como um item de prospeção dá nome a esta entrada na sua leitura, p. ex. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

### Retrogen e requisitos

*entradas de worldgen*

| Chave         | Obrigatório | Valor                                         | Predefinição      | O que faz                                                                                 |
| ------------- | ----------- | --------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------- |
| `retrogen`    | não         | booleano                                      | `false`           | `true`: gera também em chunks que já existem. `false`: só os chunks que ainda não existem |
| `retrogenKey` | não         | texto                                         | a chave da config | Substitui a chave de retrogen só para esta entrada                                        |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum            | A entrada é ignorada, a menos que todos estejam presentes                                 |

### Blocos ponderados

*entradas de worldgen*

`blocks` substitui `block` quando uma entrada não chega. Os pesos são relativos, pelo que 80 e 20 é quatro para um.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| Chave        | Obrigatório | Valor                            | Predefinição | O que faz                                                                                  |
| ------------ | ----------- | -------------------------------- | ------------ | ------------------------------------------------------------------------------------------ |
| `block`      | sim         | nome de bloco                    |              | O que é colocado                                                                           |
| `weight`     | não         | número inteiro                   | `1`          | Com que frequência este é escolhido face aos outros                                        |
| `properties` | não         | objeto de propriedade para valor | nenhum       | Propriedades do estado do bloco por nome, para um estado diferente do predefinido do bloco |

`block` continua a ser obrigatório no nível superior do ficheiro mesmo quando se usa `blocks`; a primeira entrada é um bom valor para lá pôr.

### Alvos de substituição

*entradas de worldgen*

`replace` é uma lista, e cada entrada tem uma de duas formas.

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| Forma  | Exemplo                                                           | O que corresponde            |
| ------ | ----------------------------------------------------------------- | ---------------------------- |
| Nome   | `"minecraft:stone"`                                               | Todos os estados desse bloco |
| Objeto | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | Apenas esse estado           |

Um nome da 1.12.2 com metadados no fim, `minecraft:stone:3`, corresponde a todos os estados do bloco e di-lo no registo, uma vez que os blocos que tinham metadados são agora blocos separados: escreve `minecraft:diorite`. Usa `"minecraft:air"` para gerar em espaço aberto.

### Blocos adjacentes

*entradas de worldgen*

`adjacent` aceita as mesmas formas que `replace` e acrescenta-lhe uma segunda condição: o sítio só é usado quando pelo menos um dos 26 blocos que lhe tocam, faces, arestas e cantos, corresponde à lista. Se for omitido, nada é verificado.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Isto coloca enxofre em arenito apenas onde ele já está aberto a uma caverna ou à superfície, e deixa em paz o arenito enterrado. Os vizinhos em chunks que ainda não existem são tratados como não correspondentes em vez de serem lidos, pelo que a verificação nunca faz um chunk gerar-se.

Todas as formas a respeitam, já que faz parte de decidir se um único bloco pode ser tomado. Um `geode` indica a sua crosta e o seu enchimento em separado, e esses dois são colocados sem a verificação.

Uma entrada que indique apenas blocos que não estão registados é ignorada com um erro em vez de gerar em todo o lado.

### Entradas de seguidores

*entradas de worldgen*

Uma entrada na lista `then` de uma entrada de worldgen é um nome com um peso, ou um objeto quando esse seguidor precisa de uma direção própria.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Chave    | Obrigatório | Valor                       | Predefinição              | O que faz                                                                                               |
| -------- | ----------- | --------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------- |
| `name`   | sim         | nome de entrada             |                           | A entrada de worldgen que cresce a partir desta. Um nome simples é lido no namespace deste pacote       |
| `weight` | não         | número inteiro              | `1`                       | Com que frequência este seguidor é escolhido face aos outros da lista                                   |
| `spread` | não         | número inteiro, blocos      | o `thenSpread` da entrada | Quanto para o lado pode inclinar-se a direção deste seguidor, apenas para esta entrada                  |
| `depth`  | não         | número inteiro ou intervalo | o `thenDepth` da entrada  | Quanto para baixo, negativo, ou para cima se inclina a direção deste seguidor, apenas para esta entrada |

`name=weight` é a forma curta de um objeto só com esses dois, e `empty=weight` não põe nada na fila. Como `spread` e `depth` são por entrada, uma lista pode mandar uma ponta de diamante a direito para baixo e um ramo para o lado a partir do mesmo filão.

## Formas

*gerar o mundo*

Um bloco `shape` com um `type`. As chaves que não estão listadas para um tipo são ignoradas por ele.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa. Uma chave marcada para um tipo só é lida por esse tipo.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "fill": "minecraft:glowstone",
    "middle": "minecraft:calcite",
    "budding": "minecraft:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "minecraft:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.2,
    "surface": ["minecraft:grass_block"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "minecraft:chests/simple_dungeon",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass_block"] }
}
```

| Tipo         | O que faz                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | A bolha predefinida, um filão de minério. Usa `size`                                                                                                                                                                                                                                                                                                                                                                |
| `largevein`  | Um filão longo e sinuoso com ramos. Usa `size`                                                                                                                                                                                                                                                                                                                                                                      |
| `plate`      | Um disco plano                                                                                                                                                                                                                                                                                                                                                                                                      |
| `geode`      | Uma bolsa oca com uma crosta                                                                                                                                                                                                                                                                                                                                                                                        |
| `decoration` | Dispersão à superfície, como flores ou cogumelos. Usa `size`                                                                                                                                                                                                                                                                                                                                                        |
| `tree`       | Uma árvore inteira                                                                                                                                                                                                                                                                                                                                                                                                  |
| `vines`      | Trepadeiras sobre o que já lá está. Usa `size`                                                                                                                                                                                                                                                                                                                                                                      |
| `basin`      | Uma bacia que se aprofunda para o meio                                                                                                                                                                                                                                                                                                                                                                              |
| `spire`      | Uma coluna afunilada                                                                                                                                                                                                                                                                                                                                                                                                |
| `nodule`     | Uma bola irregular                                                                                                                                                                                                                                                                                                                                                                                                  |
| `vent`       | Uma coluna estreita que pára quando bate em alguma coisa                                                                                                                                                                                                                                                                                                                                                            |
| `imprint`    | Um dos teus modelos `.nbt`. Um que caiba dentro de um chunk é ajustado para ficar inteiro no chunk que está a ser construído, em vez de chegar a um vizinho que ainda não foi feito, seja qual for o lado para que esteja virado; um maior do que um chunk só é colocado onde o terreno à sua volta já existe                                                                                                       |
| `belt`       | Um aglomerado que abrange vários chunks, para regiões de pedra                                                                                                                                                                                                                                                                                                                                                      |
| `field`      | Filões calculados para todos os blocos de uma vez, partilhando a sua forma com os grupos de dureza                                                                                                                                                                                                                                                                                                                  |
| `vein`       | Um depósito calculado como um campo de ruído com semente à volta de uma origem, como o Immersive Geology faz: cada chunk escreve a sua própria fatia de cada filão cujo alcance de 24 blocos o toque, pelo que nada se propaga em cascata, e `/rdplserver vein` consegue dizer onde um filão vai ficar antes de a terra ser feita. Usa `size`, `attempts`, `rarity` e a faixa de altura; `pattern` escolhe o aspeto |
| `spring`     | Um fluido a escorrer de uma parede de caverna: colocado onde há rocha por cima, por baixo e em três lados com um lado aberto, e posto a fluir                                                                                                                                                                                                                                                                       |

### Tamanho e forma

*formas*

| Chave           | Usado por                                      | Valor                        | Predefinição                       | O que faz                                                                                                                                                                                |
| --------------- | ---------------------------------------------- | ---------------------------- | ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | todos                                          | uma das formas acima         | `cluster`                          | Que forma                                                                                                                                                                                |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | número inteiro ou intervalo  | `6`, `32` para belt                | Quão largo é                                                                                                                                                                             |
| `height`        | plate, geode, basin, spire, vent, tree         | número inteiro ou intervalo  | `1`, `8` para geode, `5` para tree | Quão alto ou espesso é                                                                                                                                                                   |
| `width`         | geode                                          | número inteiro ou intervalo  | `12`                               | A extensão total da bolsa                                                                                                                                                                |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                           | A sua base                                                                                                                                                                               |
| `slim`          | plate, largevein, nodule                       | booleano                     | `false`                            | `true`: Plate: uma camada mais fina. Largevein: ramos de um só bloco. Nodule: casca oca. `false`: a forma normal de cada                                                                 |
| `hanging`       | spire, vent                                    | booleano                     | `false`                            | `true`: cresce para baixo a partir de um teto em vez de para cima a partir de um piso. `false`: cresce para cima a partir de um piso                                                     |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                         | Como a largura diminui em direção à ponta. `straight` estreita de forma uniforme, `bell` mantém a largura em baixo e depois cai, `needle` afina logo numa ponta comprida                 |
| `outline`       | geode                                          | nome de bloco                | nenhum                             | O bloco da crosta                                                                                                                                                                        |
| `fill`          | geode                                          | nome de bloco                | nenhum                             | O que preenche o meio. Se for omitido, o meio fica oco                                                                                                                                   |
| `middle`        | geode                                          | nome de bloco                | nenhum                             | Uma casca entre o corpo e `outline`, a calcite do geodo de ametista do jogo                                                                                                              |
| `budding`       | geode                                          | nome de bloco                | nenhum                             | Posto no lugar dos blocos do corpo virados para o meio oco, tal como a ametista brotante. Precisa de `fill`                                                                              |
| `buddingChance` | geode                                          | 0.0 a 1.0                    | `0.083`                            | Quantos desses blocos do corpo brotam                                                                                                                                                    |
| `crystal`       | geode                                          | nome de bloco                | nenhum                             | Feito crescer no oco ao lado de um bloco `budding`, como um aglomerado de ametista                                                                                                       |
| `crystalChance` | geode                                          | 0.0 a 1.0                    | `0.35`                             | Em quantos desses sítios cresce um                                                                                                                                                       |
| `crack`         | geode                                          | 0.0 a 1.0                    | `0`                                | A probabilidade de um geodo estar aberto: um tubo desde o meio até ao exterior, através de todas as camadas de um lado, preenchido com `fill`. Os geodos de ametista do jogo usam `0.95` |

### Colocação

*formas*

| Chave              | Usado por               | Valor                       | Predefinição             | O que faz                                                                                                                                                                                                                          |
| ------------------ | ----------------------- | --------------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | lista de blocos             | nenhum                   | Sobre o que assentará. Spire: o bloco em que a base tem de assentar, ou do qual fica suspensa quando `hanging` é `true`. Uma entrada nomeia um bloco ou um estado, nas formas de um [alvo de substituição](#alvos-de-substituição) |
| `whole`            | spire, vent             | booleano                    | `false`                  | `true`: só é colocado onde cabem todos os seus blocos. `false`: coloca os blocos que cabem e ignora os restantes                                                                                                                   |
| `seeSky`           | decoration              | booleano                    | `true`                   | `true`: só coloca onde o céu é visível. `false`: o céu não tem de ser visível                                                                                                                                                      |
| `checkStay`        | decoration              | booleano                    | `true`                   | `true`: só coloca onde o bloco sobreviveria. `false`: não é feita nenhuma verificação de sobrevivência                                                                                                                             |
| `stackHeight`      | decoration              | número inteiro ou intervalo | `1`                      | Quantos empilhar uns sobre os outros                                                                                                                                                                                               |
| `scatterX`         | decoration, tree        | número inteiro              | `8`                      | Até onde se desvia para os lados                                                                                                                                                                                                   |
| `scatterY`         | decoration, tree        | número inteiro              | `4`                      | Até onde se desvia na vertical                                                                                                                                                                                                     |
| `scatterZ`         | decoration, tree        | número inteiro              | `8`                      | Até onde se desvia para os lados                                                                                                                                                                                                   |
| `rarity`           | qualquer                | número inteiro              | nenhum (`400` para belt) | Uma colocação por este número de chunks. Num belt isto espaça os belts; em qualquer outra forma controla a entrada inteira, de modo que só um chunk em tantos sorteie sequer as suas `attempts`. `field` ignora-o                  |
| `rarityIsPerChunk` | qualquer                | booleano                    | `false`                  | `true`: transforma `rarity` em quantas colocações cada chunk recebe. `false`: `rarity` é uma colocação por cada tantos chunks, como acima                                                                                          |

### Árvores

*formas*

| Chave    | Usado por | Valor         | Predefinição | O que faz                                                        |
| -------- | --------- | ------------- | ------------ | ---------------------------------------------------------------- |
| `log`    | tree      | nome de bloco | nenhum       | O bloco do tronco                                                |
| `leaves` | tree      | nome de bloco | nenhum       | O bloco das folhas                                               |
| `vines`  | tree      | booleano      | `false`      | `true`: pendura trepadeiras das folhas. `false`: sem trepadeiras |

Uma `tree` sem `log` nem `leaves` não gera nada, e di-lo no registo. Indicar uma `structure`, ou várias em `structures`, planta esse modelo em cada ponto em vez de fazer crescer uma, e então não é preciso `log` nem `leaves`; uma árvore de modelo lê `turns`, `mirrors`, `integrity`, `lootTable` e `locateAs` exatamente como um `imprint` faz.

### Colocar modelos

*formas*

| Chave              | Usado por     | Valor                                     | Predefinição | O que faz                                                                                                                                                                                                                                                                                             |
| ------------------ | ------------- | ----------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | imprint, tree | `namespace:name`                          | nenhum       | O modelo a colocar                                                                                                                                                                                                                                                                                    |
| `integrity`        | imprint, tree | 1 a 100                                   | `100`        | Percentagem dos blocos do modelo que realmente aparecem                                                                                                                                                                                                                                               |
| `lootTable`        | imprint, tree | `namespace:path`                          | nenhum       | A tabela de saque de que se enche todo o baú dentro do modelo colocado, da primeira vez que é aberto, e qualquer outro contentor que aceite uma, incluindo uma caixa de shulker ou o cofre de um mod. Abrange `structure` e todas as entradas de `structures`; cada baú sorteia a sua própria semente |
| `respawn`          | imprint       | objeto                                    | nenhum       | Devolve o modelo colocado depois de os jogadores o limparem. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                                                                                                                                  |
| `structures`       | imprint, tree | lista                                     | nenhum       | Vários modelos entre os quais escolher, um colocado de cada vez. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para probabilidades iguais. Substitui `structure`                                                                                                |
| `turns`            | imprint, tree | lista                                     | qualquer     | Em que sentido pode ser colocado: `none`, `quarter`, `half`, `threequarter`. As entradas podem trazer um `weight`. Omitido, as quatro são igualmente prováveis                                                                                                                                        |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | nenhum       | A rotação que uma entrada de objeto de `turns` indica, como em `{ "turn": "half", "weight": 2 }`                                                                                                                                                                                                      |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | nenhum       | O espelhamento que uma entrada de objeto de `mirrors` indica, como em `{ "mirror": "leftright", "weight": 2 }`                                                                                                                                                                                        |
| `mirrors`          | imprint, tree | lista                                     | nenhum       | Espelha-o também: `none`, `leftright`, `frontback`, com `weight` opcional. Uma entrada que indique o seu próprio peso escreve-se `{ "mirror": "leftright", "weight": 2 }`, e uma entrada de `turns` o mesmo com `turn`                                                                                |
| `at`               | imprint       | dois inteiros, x e z                      | nenhum       | Coloca exatamente uma vez nessas coordenadas de bloco à superfície, quando esse chunk se gera, em vez de por acaso. Ver [Estruturas em locais exatos](#estruturas-em-locais-exatos)                                                                                                                   |
| `locateAs`         | imprint, tree | texto                                     | nenhum       | Regista todas as estruturas que esta entrada coloca sob esse nome, para que `/rdplserver locate <name>` encontre a mais próxima. Ver [Encontrar estruturas colocadas](#encontrar-estruturas-colocadas)                                                                                                |

Para uma forma que nenhum tipo integrado cubra, `imprint` é o caminho: constrói-a como um modelo `.nbt` e coloca-o, com `structures` para o variar, `turns` e `mirrors` para o rodar, e `integrity` para o dissolver em algo mais rugoso do que o ficheiro que desenhaste.

### Estruturas em locais exatos

*formas*

As estruturas do vanilla fixam-se em sítios exatos com `structureAt` nas definições de `terrain`, como entradas `structure=x,z`, uma por linha: `"structureAt": ["villages=1000,-500"]`. **O x e o z são coordenadas de bloco, não de chunk**, e a estrutura gera-se no chunk que contém esse bloco. Com `terrainAdaptation` a traçar as aldeias como ruas de cidade, o poço de uma aldeia fixada fica nesse mesmo bloco, ou o mais perto dele que o seu bairro permitir quando o bloco está a poucos blocos do limite do bairro; as outras estruturas, e as aldeias traçadas sem ele, começam onde o jogo as começaria nesse chunk. Uma entrada por instância pretendida. O seu espaçamento, separação, distância mínima ao spawn e verificações de terreno plano ficam todos de lado, pelo que o sítio é responsabilidade do pacote, e duas fixações a menos de um chunk de distância põem duas estruturas no mesmo chunk. Depois de fundada, a estrutura assenta no solo do seu chunk pelas regras habituais.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| Definição     | Tipo                     | Predefinição | O que faz                                                                                                                                                                                                                                                                                |
| ------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | lista de `structure=x,z` | nenhum       | Fixa uma estrutura do vanilla num ponto exato, uma entrada por instância desejada. O x e o z são coordenadas de bloco, e a estrutura gera-se no chunk que contém esse bloco; o seu espaçamento, separação, distância mínima ao spawn e verificações de terreno plano ficam todos de lado |

Uma entrada `imprint` fixa-se da mesma maneira com `"at": [x, z]` na sua forma, colocando exatamente uma vez nessas coordenadas à superfície quando esse chunk se gera, em vez de por acaso. Combina-se com `locateAs`, pelo que uma estrutura fixada também pode ser encontrada.

### Encontrar estruturas colocadas

*formas*

Uma entrada `imprint` com `"locateAs": "Crypt"` regista todas as estruturas que coloca sob esse nome, e `/rdplserver locate Crypt` aponta então para a mais próxima, com o nome oferecido ao completar com Tab; `/rdplserver goto Crypt` leva-te até lá. Só se podem encontrar estruturas que já se tenham gerado, já que as estruturas de pacotes são colocadas por acaso à medida que os chunks são feitos, e não numa grelha que o jogo pudesse prever. Os nomes ficam guardados no mundo, pelo que sobrevivem a reinícios e funcionam em servidores. Um nome registado assim também pode receber a sua própria permissão com `gotoPlaceLevels`, de modo que um pacote decide quem pode ser levado até às suas próprias estruturas separadamente das do vanilla.

### Chaves de campos e filões

*formas*

| Chave       | Usado por   | Valor                         | Predefinição            | O que faz                                                                                                                                                                                                                                                                  |
| ----------- | ----------- | ----------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | objeto                        | `{ "type": "speckle" }` | Como o campo é calculado. As mesmas chaves que o `field` de um grupo de dureza, descritas em [O campo](03-blocks-and-items-2.md#o-campo): `speckle` com `chances` e `spread`, ou `seeded` com `cell`, `seeds`, `reach`, `arms` e `armReach`                                |
| `threshold` | field, vein | 0.0 a 1.0                     | `0.5` (`0.4` para vein) | Quão forte tem de ser o campo num bloco antes de ser colocado. Mais baixo preenche mais                                                                                                                                                                                    |
| `fade`      | field       | número inteiro                | `0`                     | Esbate o topo da faixa em vez de a terminar plana: ao longo deste número de blocos do topo do intervalo de altura, a probabilidade de colocação de cada bloco vai diminuindo passo a passo, o mesmo aspeto que o motor dá a `deepStone` onde ele encontra o mundo por cima |
| `pattern`   | vein        | `default`, `banded` ou `tube` | `default`               | O aspeto do depósito: uma bolha deformada, camadas empilhadas a cada poucos blocos, ou tubos ocos que serpenteiam pela rocha                                                                                                                                               |
| `density`   | vein        | 0.0 a 1.0                     | `1.0`                   | A parte dos blocos elegíveis que são realmente colocados, uma moeda ao ar por bloco                                                                                                                                                                                        |
| `rich`      | vein        | nome de bloco                 | nenhum                  | Colocado de `richAt` para cima no intervalo do campo acima de `threshold`, o coração do depósito, em vez dos blocos da entrada                                                                                                                                             |
| `poor`      | vein        | nome de bloco                 | nenhum                  | Colocado nos dois quintos inferiores desse intervalo, a orla, em vez dos blocos da entrada; o meio são os blocos da própria entrada. Se um dos níveis for omitido, coloca ali os blocos da entrada                                                                         |
| `richAt`    | vein        | 0.0 a 1.0                     | `0.88`                  | Onde começa o nível rico nesse intervalo: `0.88` limita o bloco rico ao oitavo mais forte do depósito, um número mais baixo engorda o núcleo rico, `1.0` não deixa nenhum bloco rico                                                                                       |
| `poorAt`    | vein        | 0.0 a 1.0                     | `0.4`                   | Onde começam os blocos da própria entrada: abaixo disto coloca-se o bloco `poor`, pelo que `0.4` dá uma orla dos dois quintos inferiores e `0.0` não deixa orla pobre. Limitado a `richAt`                                                                                 |

Um filão `field` é a única forma que se descreve em vez de se escolher. Corre a mesma rede que os grupos de dureza usam, pelo que `seeded` com alguns braços dá nós com gavinhas que se estendem para os vizinhos, o que é um filão e não uma bolha, e `threshold` decide quanto dele é sólido o suficiente para colocar:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

As chaves vão num objeto `field` próprio, não ao lado de `type`, já que `type` na forma já diz `field`.

### Cinturas

*formas*

Um `belt` é uma bola muito maior do que um chunk, usada para regiões de pedra e não para filões de minério. O seu `radius` é o tamanho da bola (predefinição 32), e cada chunk calcula por si onde começam as bolas próximas, a partir da semente do mundo e do nome da própria entrada, pelo que um belt sai inteiro seja qual for a ordem em que os chunks se geram e nunca se escreve nada num chunk vizinho.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Um belt ignora `attempts` e `spread`, já que é colocado por chunk e não por tentativa. `minHeight` e `maxHeight` são a faixa em que ficam os centros, e a bola chega a `radius` para lá dessa faixa. `replace` decide o que come, `biomes` e os limites de temperatura e pluviosidade são verificados no centro, pelo que um belt ou aparece por inteiro ou não aparece, em vez de ser cortado no limite de um bioma.

O custo cresce com o cubo de `radius`, e uma `rarity` baixa multiplica-o, pelo que se deve começar pelas predefinições e aumentar o raio devagar.

### Campos

*formas*

Um `field` não coloca nada num ponto e tudo de uma vez. Em vez de escolher um ponto e construir uma forma à volta dele, faz uma pergunta a cada bloco do chunk, entre `minHeight` e `maxHeight`, e coloca onde a resposta seja pelo menos `threshold`. A pergunta é a mesma que os grupos de dureza fazem, pelo que os dois descrevem os mesmos filões, e um pacote pode fazer um grupo e uma entrada que concordem.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Chave       | Obrigatório | Valor     | Predefinição | O que faz                                                                              |
| ----------- | ----------- | --------- | ------------ | -------------------------------------------------------------------------------------- |
| `threshold` | não         | 0.0 a 1.0 | `0.5`        | Quão forte tem de ser o campo antes de um bloco ser colocado                           |
| `field`     | sim         | objeto    | nenhum       | O mesmo objeto que um grupo de dureza aceita, com os mesmos tipos `speckle` e `seeded` |

Um `threshold` baixo leva a maior parte do campo e dá veios largos, um alto leva apenas o meio de cada mancha e dá pequenas bolsas dispersas. Com `speckle` obtêm-se muitas pintas minúsculas, com `seeded` obtêm-se manchas mais redondas ou, quando tem braços, nós com gavinhas que se estendem entre eles.

Tal como um belt, um field ignora `attempts` e `spread`, já que é consultado por chunk e não por tentativa, e nunca escreve num chunk vizinho. É calculado a partir da semente do mundo e do nome da própria entrada, pelo que a mesma semente dá sempre os mesmos filões, e duas entradas com nomes diferentes nunca se alinham. `replace`, `adjacent`, `biomes` e os limites de clima aplicam-se todos como de costume.

## Dispersões

*gerar o mundo*

Um bloco `spread` com um `type`.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa. Uma chave marcada para um tipo só é lida por esse tipo.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Tipo        | Onde coloca as coisas                                                 |
| ----------- | --------------------------------------------------------------------- |
| `even`      | Em qualquer ponto entre as alturas, de forma uniforme. A predefinição |
| `centered`  | Ponderado para uma altura, rareando com a distância                   |
| `sprawl`    | Filões fractais que abrangem um intervalo de alturas                  |
| `terrain`   | Seguindo a superfície                                                 |
| `cavern`    | Nos pisos ou tetos das cavernas                                       |
| `submerged` | Debaixo de água ou de outro fluido                                    |

| Chave               | Usado por | Valor                    | Predefinição                          | O que faz                                                                                                                                                                                                                                                                         |
| ------------------- | --------- | ------------------------ | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | todos     | uma das dispersões acima | `even`                                | Que dispersão                                                                                                                                                                                                                                                                     |
| `center`            | centered  | número inteiro           | o ponto médio do intervalo de alturas | A altura em torno da qual se agrupa                                                                                                                                                                                                                                               |
| `range`             | centered  | número inteiro           | metade do intervalo de alturas        | A que distância dessa altura chega                                                                                                                                                                                                                                                |
| `smoothness`        | centered  | 1 a 8                    | `2`                                   | Quantos sorteios de `range` são somados. A faixa chega a cerca de `range` vezes metade deste número a partir de `center`, por isso cada sorteio alarga-a, e mais filões juntam-se perto de `center` dentro dela. No valor predefinido `2`, a faixa chega a `range` para cada lado |
| `veinHeight`        | sprawl    | número inteiro           | o intervalo de alturas                | Quão alto é um filão                                                                                                                                                                                                                                                              |
| `veinDiameter`      | sprawl    | número inteiro           | `12`                                  | Quão largo é um filão                                                                                                                                                                                                                                                             |
| `verticalDensity`   | sprawl    | 1 a 100                  | `16`                                  | Quão sólido é na vertical                                                                                                                                                                                                                                                         |
| `horizontalDensity` | sprawl    | 1 a 100                  | `32`                                  | Quão sólido é na horizontal                                                                                                                                                                                                                                                       |
| `offsetMin`         | terrain   | número inteiro           | `0`                                   | O deslocamento mais baixo em relação à superfície                                                                                                                                                                                                                                 |
| `offsetMax`         | terrain   | número inteiro           | `offsetMin`                           | O deslocamento mais alto em relação à superfície                                                                                                                                                                                                                                  |
| `ceiling`           | cavern    | booleano                 | `false`                               | `true`: fixa-se ao teto da caverna em vez de ao piso. `false`: fixa-se ao piso                                                                                                                                                                                                    |

## Mapas de estruturas

*gerar o mundo*

Um mapa de estruturas junta modelos num único edifício com nome, numa grelha, muito para lá do limite de 48 blocos de um único ficheiro `.nbt`. Cada camada é desenhada como filas de caracteres isolados, um carácter por célula, e empilha-se uma altura de célula acima da camada anterior. No máximo 8 camadas de 8 por 8 células, o que, com a célula predefinida de 32, dá 256 blocos de lado.

`<namespace>/structuremaps/*.json`

```json
{
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "dimensions": ["minecraft:overworld"],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

```json
{
  "cell": 32,
  "at": [1000, -500],
  "layers": [
    { "palette": { "a": "mypack:keep_base" }, "map": ["a"] }
  ]
}
```

Um mapa também pode afundar-se sob o terreno e preencher os spawners e os baús que os seus modelos contêm:

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

| Definição                | Tipo                     | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------ | ------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`                   | número                   | `32`         | O passo da grelha em blocos, até 48. Um modelo mais pequeno do que a célula fica no canto da célula, pelo que as peças de tamanho inteiro se encostam sem juntas                                                                                                                                                                                                                                        |
| `ground`                 | número                   | `0`          | Que camada tem o piso à superfície do terreno. As camadas anteriores escavam para baixo, e é assim que um edifício ganha caves                                                                                                                                                                                                                                                                          |
| `at`                     | dois números             | nenhum       | Fixa uma cópia em coordenadas de bloco exatas, tal como `structureAt` fixa uma aldeia                                                                                                                                                                                                                                                                                                                   |
| `spacing`                | número                   | `0`          | Espalha cópias numa grelha com este número de chunks de distância, com variação sorteada a partir da semente do mundo. `0` não espalha nenhuma, pelo que um mapa só com `at` se constrói exatamente uma vez                                                                                                                                                                                             |
| `chance`                 | número                   | `100`        | A percentagem dos pontos da grelha que constroem uma cópia                                                                                                                                                                                                                                                                                                                                              |
| `depth`                  | número ou dois números   | nenhum       | Afunda a construção sob o terreno: o piso da camada `ground` fica este número de blocos abaixo da superfície amostrada, em vez de ficar nela. Dois números são um mínimo e um máximo, e cada cópia sorteia o seu a partir da semente do mundo. Aplica-se às cópias que o mapa espalha ou fixa com `at`; um mapa que uma aldeia ou uma cidade coloca continua a assentar a camada `ground` na superfície |
| `spawners`               | lista de ids de entidade | nenhum       | O mob de cada spawner dos modelos do mapa que foi guardado sem nenhum ou apenas com um porco. Uma entrada pode levar um peso, como `id=2`; um spawner guardado com um mob que não seja um porco mantém-no. Um id que nada regista (a variante de entidade de um pacote enquanto `vanillaClients` está `true`) fica fora do sorteio                                                                      |
| `loot`                   | id de tabela de saque    | nenhum       | A tabela de saque de cada baú e baú armadilhado dos modelos do mapa que foi guardado sem tabela de saque e sem itens; um baú guardado com qualquer um dos dois mantém-no                                                                                                                                                                                                                                |
| `respawn`                | objeto                   | nenhum       | Devolve a construção depois de os jogadores a limparem. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                                                                                                                                                                                                                                         |
| `dimensions`             | lista de ids de dimensão | todas        | Onde o mapa se pode construir, incluindo as dimensões do próprio pacote                                                                                                                                                                                                                                                                                                                                 |
| `dimensionsAreBlacklist` | true/false               | `false`      | `true`: `dimensions` nomeia as dimensões a saltar. `false`: nomeia as únicas em que construir                                                                                                                                                                                                                                                                                                           |
| `biomes`                 | lista de ids de biomas   | todos        | Biomas em que o mapa pode construir, verificados no meio da sua pegada. Um nome sem namespace corresponde ao bioma desse nome em qualquer namespace, e `#` indica uma tag de bioma                                                                                                                                                                                                                      |
| `biomeTypes`             | lista de texto           | todos        | Tipos de bioma (`FOREST`, `SANDY`, `OCEAN`) em que o mapa pode construir, somados a `biomes`                                                                                                                                                                                                                                                                                                            |
| `biomesAreBlacklist`     | true/false               | `false`      | `true`: `biomes` e `biomeTypes` são os a evitar. `false`: são os a usar                                                                                                                                                                                                                                                                                                                                 |
| `minDistanceFromSpawn`   | número                   | `0`          | Nenhuma cópia é construída a menos de tantos blocos do spawn do mundo                                                                                                                                                                                                                                                                                                                                   |
| `noOceans`               | true/false               | `false`      | `true`: nenhuma cópia é construída onde o meio da pegada é um bioma oceânico                                                                                                                                                                                                                                                                                                                            |
| `layers`                 | lista                    | nenhum       | As camadas, de baixo para cima, cada uma com um `palette` e um `map`                                                                                                                                                                                                                                                                                                                                    |

Uma paleta indica modelos pela chave de registo a partir de `<namespace>/structures/` de um pacote.

| Valor                                       | O que faz                                                                                                                                                                       |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | Todas as células `a` dessa camada colocam este modelo                                                                                                                           |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Cada célula `a` sorteia a lista por peso, a partir da semente do mundo e do ponto da célula, pelo que duas cópias do edifício diferem mas o mesmo mundo constrói sempre o mesmo |
| `.`                                         | Uma célula vazia, nada é colocado                                                                                                                                               |

Cada cópia sorteia uma das quatro orientações a partir da semente do mundo e o edifício inteiro roda em conjunto, modelos incluídos, pelo que as paredes que se encontram entre células continuam a encontrar-se; um mapa roda mas nunca é espelhado. A camada do solo assenta na superfície do terreno amostrada sob o meio do edifício, e o mapa inteiro partilha essa altura única. Um mapa espalhado é, para o jogo, uma estrutura por si só, colocada através de um conjunto de estruturas escrito por ti, pelo que cada chunk constrói apenas a sua fatia da grelha e um edifício que abrange muitos chunks surge sem geração em cascata, seja qual for a ordem em que os chunks carregam. Uma [parcela de aldeia](#parcelas-de-aldeias) do tipo `template` também pode indicar um mapa como `structure`, o que faz do conjunto um edifício da cidade.

Um mapa escava o terreno: cada bloco que um modelo contém, ar incluído, substitui o que lá estava, enquanto uma célula vazia ou o espaço em redor de um modelo mais pequeno continua sólido, por isso dê a cada sala o seu ar no modelo e a um poço as suas células até à superfície.

## Estruturas que reaparecem

*gerar o mundo*

Uma estrutura pode voltar depois de os jogadores a limparem: os baús voltam a ser abastecidos, os spawners são repostos, os mobs regressam e as paredes partidas podem ser reconstruídas. Acrescenta um objeto `respawn` a um mapa de estruturas, a uma região de cavernas, a uma parcela de aldeia ou ao `shape` de uma entrada de worldgen `imprint`.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Definição        | Tipo       | Predefinição | O que faz                                                                                                                                                                                                                                 |
| ---------------- | ---------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | número     | nenhum       | Segundos de uma reposição até à seguinte, contados desde que a estrutura foi construída. Mínimo `10`; `0` desliga a reaparição. Obrigatório                                                                                               |
| `playerDistance` | número     | `64`         | Não há reposição enquanto um jogador estiver a menos destes blocos da estrutura, até `256`; volta a tentar 15 segundos depois                                                                                                             |
| `loot`           | texto      | `emptied`    | Quais baús voltam a ser abastecidos com a tabela de saque com que foram construídos, como se indica abaixo                                                                                                                                |
| `spawners`       | booleano   | `true`       | `true`: repõe cada spawner tal como foi construído, com mob e tempos. `false`: os spawners não são repostos                                                                                                                               |
| `mobs`           | booleano   | `true`       | `true`: repõe os mobs que o modelo contém. Só para imprint e regiões de cavernas. `false`: os mobs não são repostos                                                                                                                       |
| `mobCap`         | número     | `0`          | O máximo de tipos de mob do modelo vivos na estrutura depois de uma reposição, até `64`. `0` é tantos quantos o modelo tiver                                                                                                              |
| `rebuild`        | texto      | `none`       | Quais blocos são repostos, como se indica abaixo                                                                                                                                                                                          |
| `keepPortals`    | true/false | `false`      | `true`: uma reposição deixa intacto cada bloco de portal e cada bloco de portway que esteja na estrutura, para que um portão colocado nela sobreviva. Aplica-se a mapas de estruturas, aldeias, imprints, regiões de cavernas e masmorras |
| `skipClaimed`    | true/false | `false`      | `true`: não há reposição enquanto algum chunk que a estrutura cobre estiver reivindicado por um jogador ou equipa; volta a tentar 15 segundos depois                                                                                      |

| Valor               | O que faz                                                                                                                 |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Os baús ficam como estão                                                                                                  |
| `loot: "emptied"`   | Só um baú sem nada dentro volta a ser abastecido; um que ainda tenha itens mantém-nos                                     |
| `loot: "all"`       | Todos os baús são esvaziados e abastecidos de novo                                                                        |
| `rebuild: "none"`   | Nenhum bloco é reposto                                                                                                    |
| `rebuild: "broken"` | Um bloco do modelo só é reposto onde agora há ar ou algo substituível, para que as construções dos jogadores se mantenham |
| `rebuild: "full"`   | Todos os blocos do modelo são colocados de novo, por cima do que lá estiver                                               |

Só voltam a ser abastecidos os baús que tinham uma tabela de saque quando a estrutura foi construída. Uma reposição espera até que todos os chunks ocupados pela estrutura estejam carregados e nunca carrega nem gera nenhum; uma estrutura em terreno descarregado é reposta quando um jogador voltar a aproximar-se. As estruturas construídas antes de o pacote acrescentar `respawn` não são registadas. Tudo corre no servidor, por isso os jogadores não precisam de ter nada instalado.

## Masmorras procedurais

*a gerar o mundo*

Uma masmorra é um edifício enterrado, de vários níveis, feito de salas, corredores e poços. O mod planeia-a a partir da semente do mundo em vez de a carimbar a partir de modelos, por isso a mesma semente dá sempre a mesma masmorra. Cada chunk escreve apenas a sua parte da masmorra, e um chunk nunca carrega nem gera um vizinho para acabar a sua parte. O RDPL não traz nenhum tema de masmorra, por isso um pacote tem de fornecer pelo menos um, ou as masmorras não colocam nada. O aspeto, as criaturas e o saque de uma masmorra vêm todos do seu tema.

`<namespace>/dungeons/*.json` para masmorras, `<namespace>/dungeonthemes/*.json` para temas

### Ficheiro da masmorra

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": ["minecraft:overworld"],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["ocean", "river"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" }
}
```

| Chave                    | Tipo                             | Predefinição                     | O que faz                                                                                                                                                                                                                                           |
| ------------------------ | -------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                       | `false`                          | `true`: a masmorra também é construída nos chunks gravados antes de existir, quando a definição `retrogen` está ativa. Cada chunk a regista com um token próprio, e um chunk que um mapa de estruturas reclame é saltado. Ver [Retrogen](#retrogen) |
| `name`                   | texto                            | o nome do ficheiro               | Nome nos registos                                                                                                                                                                                                                                   |
| `themes`                 | lista de `id` ou `id=peso`       | nenhum, obrigatório              | A reserva de temas. Cada local sorteia dela um tema. Um tema que o bioma, a dimensão ou a altura do local recusem fica de fora. Se não sobrar nenhum, o local não recebe masmorra                                                                   |
| `dimensions`             | lista de ids de dimensão         | o Overworld                      | Dimensões onde a masmorra pode gerar                                                                                                                                                                                                                |
| `dimensionsAreBlacklist` | true/false                       | `false`                          | `true`: transforma `dimensions` na lista das dimensões a evitar. `false`: `dimensions` é a lista das dimensões a permitir                                                                                                                           |
| `chance`                 | 1 a 100                          | `75`                             | Percentagem dos locais que têm uma masmorra, sorteada uma vez por local a partir da semente do mundo                                                                                                                                                |
| `minDistance`            | 0 a 100000 blocos                | `600`                            | Distância mínima entre dois locais desta masmorra, ou do seu `group`, medida pelo maior de x e z                                                                                                                                                    |
| `group`                  | texto                            | o id da própria masmorra         | As masmorras de um mesmo grupo mantêm os locais afastados pelo maior `minDistance` do grupo                                                                                                                                                         |
| `minDistanceFromSpawn`   | 0 a 100000 blocos                | `0`                              | Um local tão perto do spawn do mundo é recusado                                                                                                                                                                                                     |
| `noOceans`               | true/false                       | `true`                           | `true`: recusa um local cujo bioma central seja um oceano. `false`: um local com oceano no centro é permitido                                                                                                                                       |
| `biomes`                 | lista de ids de biomas           | nenhum                           | Filtro de biomas, como nas entradas de worldgen                                                                                                                                                                                                     |
| `biomeTypes`             | lista de tipos de bioma          | nenhum                           | Filtro de biomas por palavra de tipo, como `ocean` ou `river`. Os temas acrescentam os seus próprios filtros                                                                                                                                        |
| `biomesAreBlacklist`     | true/false                       | `false`                          | `true`: transforma `biomes` e `biomeTypes` nos biomas a evitar. `false`: `biomes` e `biomeTypes` são os biomas a permitir                                                                                                                           |
| `at`                     | `[x, z]`, ou uma lista deles     | nenhum                           | Fixa uma masmorra em coordenadas de blocos exatas. Ignora `chance`, `minDistance` e o filtro de biomas, tal como `at` fixa um mapa de estrutura                                                                                                     |
| `locateAs`               | texto                            | nenhum                           | Regista cada local com este nome, para que `/locate <nome>` encontre um. Funciona antes de o chunk ter sido gerado                                                                                                                                  |
| `sizes`                  | lista de objetos de tamanho      | os quatro tamanhos incorporados  | O sorteio de tamanho de cada local. Ver a tabela de tamanhos                                                                                                                                                                                        |
| `shrink`                 | 0 a 100 por cento                | `0`                              | O campo de cada nível é esta percentagem mais estreito do que o de cima, até um mínimo de metade da pegada                                                                                                                                          |
| `surfaceBuffer`          | 0 a 64 blocos                    | `7`                              | Cobertura sólida entre o teto do nível de cima e a superfície                                                                                                                                                                                       |
| `minY`                   | y do bloco                       | o piso do mundo                  | O piso mais baixo que um nível pode ter. Os níveis que já não cabem não são construídos                                                                                                                                                             |
| `levelHeight`            | `[mín, máx]`, 4 a 64             | `[5, 8]`                         | Altura em blocos de um nível, do piso ao teto. A altura sorteada é por nível. As salas ficam limitadas a ela menos 2                                                                                                                                |
| `roomSize`               | `[mín, máx]`, 3 a 64             | `[5, 15]`                        | Intervalo de largura e profundidade das salas. Um mínimo abaixo da largura do corredor mais 2 sobe até lá, e o registo assim o diz                                                                                                                  |
| `corridor`               | `{ "width", "height" }`          | `{ 3, 3 }`                       | Tamanho das ligações entre salas. A largura vai de 1 a 5. A altura vai de 2 até ao `levelHeight` mais baixo menos 2                                                                                                                                 |
| `loops`                  | 0 a 100 por cento                | `25`                             | Ligações extra entre salas, para além da árvore de expansão, como percentagem dos pares de vizinhos possíveis                                                                                                                                       |
| `rolls`                  | objeto de elemento para grau     | nenhum                           | Graus dos 13 sorteios, como se lista abaixo. Sorteado uma vez por masmorra. Um sorteio que falte é `none`                                                                                                                                           |
| `roomKinds`              | lista de objetos de tipo de sala | um `hall`                        | Os tipos de sala com o seu peso. Ver Tipos de sala                                                                                                                                                                                                  |
| `entrance`               | objeto                           | `{ "types": ["simple"] }`        | Como a masmorra chega à superfície. Ver Entrada, chefe e poços                                                                                                                                                                                      |
| `boss`                   | objeto                           | nenhum                           | A sala do chefe. Ver Entrada, chefe e poços                                                                                                                                                                                                         |
| `shafts`                 | lista de `type` ou `type=peso`   | `ladder`                         | Os tipos de ligação entre níveis: `ladder`, `spiral` e `stairs`                                                                                                                                                                                     |
| `difficulty`             | nome de predefinição ou objeto   | `"norm"`                         | Quantas salas têm criaturas, como sobem os níveis e com que frequência aparecem spawners. Ver a tabela de predefinições                                                                                                                             |
| `support`                | objeto, `true` ou `false`        | `{ "depth": 8 }`                 | Até onde uma coluna é preenchida para baixo a partir de um piso sobre ar ou líquido. `false` desliga esta passagem                                                                                                                                  |
| `decay`                  | objeto                           | `{ "base": 15, "perDepth": 20 }` | Força dos blocos de decadência: `base` é o início e `perDepth` acresce com a profundidade. Cada um vai de 0 a 100                                                                                                                                   |
| `levelRules`             | lista                            | nenhum                           | Substituições por profundidade. Ver Regras de profundidade                                                                                                                                                                                          |
| `respawn`                | objeto                           | nenhum                           | O mesmo objeto de Estruturas que reaparecem. Aplica-se à masmorra inteira                                                                                                                                                                           |

Os objetos de tamanho definem a forma de cada tamanho. As chaves de um tamanho são:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Chave         | Tipo                  | Predefinição                    | O que faz                                                                                                                                                                                                                                                                               |
| ------------- | --------------------- | ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto                 | `size` e a sua posição          | Nome nos registos                                                                                                                                                                                                                                                                       |
| `weight`      | 1 a 1000000           | `1`                             | A parte do tamanho no sorteio de tamanhos                                                                                                                                                                                                                                               |
| `footprint`   | 48 a 176 blocos       | `112`                           | Lado do campo quadrado onde assentam os níveis                                                                                                                                                                                                                                          |
| `levels`      | `[mín, máx]`, 1 a 64  | `[4, 7]`                        | Número de níveis, sorteado de forma uniforme                                                                                                                                                                                                                                            |
| `rooms`       | `[mín, máx]`, 1 a 400 | `[15, 30]`                      | Salas por nível, sorteadas de forma uniforme                                                                                                                                                                                                                                            |
| `maxRoomSize` | 3 a 64                | o máximo `roomSize` da masmorra | Maior largura ou profundidade de uma sala comum neste tamanho. Não pode exceder o máximo `roomSize` da masmorra; abaixo do seu mínimo é ignorado. As salas de modelo e o `size` de um chefe mantêm o seu próprio tamanho, e um tipo de sala cujo `minSize` seja maior torna-se um salão |

Uma predefinição de dificuldade define os valores por omissão do lado das criaturas de uma masmorra. Um objeto pode indicar um `preset` como base e depois alterar qualquer uma das chaves abaixo.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Predefinição ou chave | Spawners | Promoção | Tier máximo | Tier de nó | Tier de chefe | Blocos por spawner | Criaturas da entrada |
| --------------------- | -------- | -------- | ----------- | ---------- | ------------- | ------------------ | -------------------- |
| `baby`                | 30       | 0        | 0           | 0          | 0             | 371                | `false`              |
| `noob`                | 40       | 10       | 1           | 1          | 1             | 248                | `false`              |
| `norm`                | 50       | 20       | 1           | 1          | 2             | 180                | `false`              |
| `hard`                | 60       | 30       | 2           | 2          | 3             | 136                | `true`               |
| `nuts`                | 70       | 50       | 2           | 2          | 4             | 50                 | `true`               |

Cada chave que um objeto deixe de fora vem da sua predefinição, e de `norm` quando não indique nenhuma. Os tiers vão de 0 para `common` até 4 para `boss`.

| Chave              | Tipo                 | Predefinição    | O que faz                                                                                                                                                                                 |
| ------------------ | -------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | nome de predefinição | `norm`          | A predefinição que as outras chaves alteram                                                                                                                                               |
| `spawners`         | 0 a 100              | da predefinição | Percentagem das salas que recebem criaturas                                                                                                                                               |
| `promote`          | 0 a 100              | da predefinição | Probabilidade, em percentagem por passo, de o tier de criaturas de uma sala subir um nível                                                                                                |
| `maxTier`          | 0 a 4                | da predefinição | Tier mais alto até onde a promoção eleva uma sala comum; nenhuma sala do nível mais fundo fica abaixo de metade dele, arredondada para baixo, e os níveis acima sobem para lá por degraus |
| `nodeTier`         | 0 a 4                | da predefinição | Tier mais baixo das salas onde se juntam vários caminhos                                                                                                                                  |
| `bossTier`         | 0 a 4                | da predefinição | Tier mais alto até onde a promoção eleva essas salas de junção; a sala do chefe toma o seu tier do mob do chefe                                                                           |
| `blocksPerSpawner` | 1 a 100000           | da predefinição | Densidade de spawners, em blocos de masmorra por spawner                                                                                                                                  |
| `entranceMobs`     | true ou false        | da predefinição | `true`: a sala de entrada recebe criaturas quando o seu tipo de sala não define um número de spawners. `false`: não recebe nenhuma nesse caso                                             |

Cada um dos 13 sorteios indica uma funcionalidade. Um grau define a probabilidade de a funcionalidade aparecer, como mostra a tabela seguinte.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Sorteio       | O que controla                                                                                                                        |
| ------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Uma sala pode abrir um sumidouro até à superfície                                                                                     |
| `liquids`     | Poças em poços e em algumas salas                                                                                                     |
| `subrooms`    | Paredes divisórias que partem uma sala em duas                                                                                        |
| `islands`     | Ilhas que ficam de pé dentro de poços                                                                                                 |
| `pillars`     | Pilares nas salas                                                                                                                     |
| `symmetry`    | Um gémeo espelhado de um pilar ou de uma poça                                                                                         |
| `variability` | Uma sala pode escolher outra variante de bloco do seu tema                                                                            |
| `degeneracy`  | Quanta decadência tomam os blocos da sala                                                                                             |
| `complexity`  | Quantas funcionalidades cada sala tenta obter                                                                                         |
| `vertical`    | Quanto variam as alturas das salas dentro de um nível, e com que frequência uma sala afunda um ou dois blocos abaixo do piso do nível |
| `entrances`   | Poços extra das salas do nível de cima até à superfície, usados quando `entrance.extra` não está definido                             |
| `fences`      | Vedações à volta de poços e sumidouros                                                                                                |
| `naturals`    | Uma sala de caixa simples passa a ser uma sala de gruta                                                                               |

| Grau     | Probabilidade |
| -------- | ------------- |
| `none`   | 0             |
| `few`    | 10            |
| `some`   | 30            |
| `plenty` | 50            |
| `heaps`  | 90            |
| `always` | 100           |

Um grau também se escreve como objeto de pesos, como `{ "none": 5, "few": 30 }`, que sorteia um grau por masmorra conforme o peso. Um objeto só com zeros é um erro e é ignorado.

### Tipos de sala

Os tipos de sala definem o que cada sala tem. Uma masmorra sem `roomKinds` recebe um único tipo `hall` simples.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Chave                  | Tipo                                               | Predefinição                | O que faz                                                                                                                                                                       |
| ---------------------- | -------------------------------------------------- | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | texto                                              | obrigatório                 | O nome nos registos. `hall` é a sala simples                                                                                                                                    |
| `weight`               | 1 a 1000000                                        | `1`                         | A parte do tipo no sorteio de cada sala                                                                                                                                         |
| `minLevel`, `maxLevel` | 0 a 64                                             | qualquer nível              | Os níveis onde pode aparecer, contando do topo a partir de 0                                                                                                                    |
| `maxPerDungeon`        | 0 a 100000                                         | nenhum                      | O maior número de salas deste tipo numa masmorra. Aplicado durante o planeamento, para que o limite se cumpra exatamente                                                        |
| `maxPerLevel`          | 0 a 100000                                         | nenhum                      | O maior número de salas deste tipo num nível                                                                                                                                    |
| `minSize`              | `[x, z]`                                           | o mínimo de tamanho de sala | A menor pegada de que o tipo precisa. Uma sala num espaço pequeno demais recua para `hall`                                                                                      |
| `height`               | `[mín, máx]`, 3 a 64                               | a altura do nível menos 2   | Altura interior da sala                                                                                                                                                         |
| `shapes`               | lista de `type` ou `type=peso`                     | `box`                       | A forma da sala: `box`, `pillared`, `ring`, `pit`, `cross` ou `cave`                                                                                                            |
| `templates`            | lista de `id` ou `id=peso`                         | nenhum                      | Modelos de estrutura para este tipo. Cada sala do tipo sorteia um. Ver Modelos nas masmorras                                                                                    |
| `yOffset`              | -64 a 64                                           | `0`                         | A que altura acima do piso do nível fica a linha 0 do modelo                                                                                                                    |
| `turns`                | lista de `none`, `quarter`, `half`, `threequarter` | qualquer                    | As rotações que um modelo pode tomar, como num imprint                                                                                                                          |
| `decor`                | lista de nomes de decoradores                      | nenhum                      | Os decoradores do tema a correr na sala. Ver Decoradores do tema                                                                                                                |
| `mobs`                 | texto                                              | `common`                    | O tier de criaturas ou o grupo de spawn do tema para os spawners da sala                                                                                                        |
| `loot`                 | texto                                              | `basic`                     | O conjunto de saque do tema para os baús da sala                                                                                                                                |
| `spawners`             | 0 a 100 por cento, ou `[mín, máx]`                 | de `difficulty`             | Spawners por sala. Um número é uma probabilidade, e um par é um intervalo de contagem                                                                                           |
| `chests`               | 0 a 100 por cento, ou `[mín, máx]`                 | de `difficulty`             | Baús por sala, nas mesmas formas que `spawners`                                                                                                                                 |
| `rolls`                | objeto                                             | os sorteios da masmorra     | Substituições de graus só para este tipo                                                                                                                                        |
| `decay`                | 0 a 100 por cento, ou true/false                   | `0`                         | Percentagem somada à força de decadência nas salas deste tipo. Num tipo de modelo, `true` deixa a decadência tocar nos blocos do próprio modelo, o que por omissão não acontece |
| `node`                 | true/false                                         | `false`                     | `true`: marca a sala como um nó, que recebe um tier de criaturas mais alto e um baú extra. `false`: a sala não é um nó                                                          |

### Entrada, chefe e poços

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Chave                       | Tipo                                                  | Predefinição                            | O que faz                                                                                                                                             |
| --------------------------- | ----------------------------------------------------- | --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | lista de `simple`, `spiral` ou `toproom`, com `=peso` | `simple`                                | Como o topo da masmorra chega à superfície                                                                                                            |
| `entrance.topRoomTemplates` | lista de `id` ou `id=peso`                            | nenhum, um edifício ou ruína processual | Modelos para uma sala do topo. Usado com `toproom`                                                                                                    |
| `entrance.extra`            | grau (ver a tabela dos sorteios)                      | o sorteio `entrances`                   | A probabilidade de um segundo poço das salas do nível de cima até à superfície                                                                        |
| `boss.templates`            | lista de `id` ou `id=peso`                            | nenhum                                  | Modelos para a sala do chefe                                                                                                                          |
| `boss.size`                 | `[mín, máx]`, 3 a 64                                  | nenhum                                  | Pegada da sala do chefe                                                                                                                               |
| `boss.height`               | `[mín, máx]`, 3 a 64                                  | nenhum                                  | Altura interior da sala do chefe                                                                                                                      |
| `boss.mob`                  | nome de tier ou de grupo de spawn                     | `boss`                                  | As criaturas do spawner da sala do chefe                                                                                                              |
| `boss.loot`                 | nome de conjunto de saque                             | `boss`                                  | O conjunto de saque do único baú da sala do chefe                                                                                                     |
| `boss.decor`                | lista de nomes de decorador                           | nenhum                                  | Os decoradores do tema que correm na sala do chefe, como `decor` faz num tipo de sala. Não correm numa sala do chefe construída a partir de um modelo |
| `boss.count`                | 1 a 16                                                | `1`                                     | Spawners na sala do chefe                                                                                                                             |
| `shafts`                    | lista de `type` ou `type=peso`                        | `ladder`                                | O tipo de ligação entre dois níveis: `ladder`, `spiral` ou `stairs`                                                                                   |

Uma masmorra sem `boss` não tem sala de chefe: todas as salas do nível mais fundo são salas comuns.

### Regras de profundidade

Uma regra de nível muda algumas chaves para os níveis a partir de uma dada profundidade para baixo. `fromDepth` vai de 0.0 no nível de cima a 1.0 no nível de baixo. A última regra no nível ou acima da profundidade de um nível ganha, uma chave de cada vez.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Chave        | Tipo                             | Predefinição       | O que faz                                                                                             |
| ------------ | -------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------- |
| `fromDepth`  | 0.0 a 1.0                        | obrigatório        | A profundidade onde a regra começa. Uma regra sem ela, ou fora do intervalo, fica de fora             |
| `theme`      | id de tema                       | o tema da masmorra | O tema destes níveis                                                                                  |
| `rolls`      | objeto                           | nenhum             | Substituições de graus para estes níveis                                                              |
| `difficulty` | nome de predefinição ou objeto   | nenhum             | Uma dificuldade para estes níveis                                                                     |
| `decay`      | objeto                           | nenhum             | Um objeto de decadência para estes níveis                                                             |
| `lootBonus`  | número                           | nenhum             | Somado a cada nível de baú nestes níveis                                                              |
| `roomKinds`  | lista de objetos de tipo de sala | nenhum             | Tipos de sala para estes níveis. Uma regra com esta chave não acrescenta o `hall` simples por omissão |

### Temas

Um tema é um aspeto: os blocos de cada parte da masmorra, as criaturas, o saque e os decoradores. O ficheiro do tema é um único objeto.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": ["minecraft:overworld"],
  "biomeTypes": ["forest=3", "plains", "hills"],
  "notBiomeTypes": ["sandy"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_fields"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 },
               { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
    "floors": [ { "block": "minecraft:stone_bricks" } ],
    "ceilings": [ { "block": "minecraft:stone_bricks" } ],
    "pillars": [ { "block": "minecraft:stone_brick_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:cobweb"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Chave                                                | Tipo                                      | Predefinição           | O que faz                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------- | ----------------------------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                                               | texto                                     | o nome do ficheiro     | Nome nos registos                                                                                                                                                                                                                                                                                                             |
| `weight`                                             | número                                    | `1`                    | A parte do tema no sorteio de temas de uma masmorra                                                                                                                                                                                                                                                                           |
| `dimensions`, `dimensionsAreBlacklist`               | lista de ids, true/false                  | todas as dimensões     | Filtro de dimensões, como numa masmorra                                                                                                                                                                                                                                                                                       |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | listas; as entradas podem ser `nome=peso` | todos os biomas        | Filtro de biomas por nome e por tipo, e as duas exclusões. Um peso é a parte desse bioma, por isso se pode montar uma reserva por bioma a partir de vários temas                                                                                                                                                              |
| `minY`, `maxY`                                       | y do bloco                                | os limites da masmorra | A faixa onde têm de estar os pisos de topo e de baixo da masmorra. Um local sem sala nela perde o tema                                                                                                                                                                                                                        |
| `blocks`                                             | objeto de listas                          | `walls` obrigatório    | As famílias de blocos, como mostra a tabela seguinte. Cada entrada é um objeto de bloco                                                                                                                                                                                                                                       |
| `mobs`                                               | objeto de tier para lista                 | nenhum                 | As criaturas de cada tier. Ver Tiers de criaturas                                                                                                                                                                                                                                                                             |
| `spawnGroups`                                        | lista                                     | nenhum                 | Grupos com nome de criaturas, com um intervalo de profundidade e os tipos de sala onde entram                                                                                                                                                                                                                                 |
| `loot`                                               | objeto de conjunto para lista             | nenhum                 | As entradas de baú de cada conjunto de saque. Ver Conjuntos de saque                                                                                                                                                                                                                                                          |
| `lootLevels`                                         | 1 a 12                                    | `6`                    | O nível de baú mais alto. O nível do baú vem da profundidade, escalada para este valor, mais `lootBonus`                                                                                                                                                                                                                      |
| `lootBonus`                                          | número                                    | `0`                    | Somado a cada nível de baú do tema                                                                                                                                                                                                                                                                                            |
| `swampy`                                             | true/false                                | `false`                | `true`: o piso de cada sala comum (não as salas de entrada, de chefe, de caverna ou de poço, nem uma sala construída a partir de um modelo) é o bloco `liquid` do tema, ao nível da superfície por onde se anda. Os degraus de porta, os poços de acesso e os pilares ficam secos. `false`: os pisos ficam secos              |
| `swampPercent`                                       | 1 a 100                                   | `100`                  | Usada com `swampy`. A parte do piso que é líquida. `100`: todo o piso, como `swampy` sozinho. Menos: poças redondas separadas com cerca de cinco blocos de largura e um de profundidade, com piso seco entre elas, colocadas por uma semente da sala. Os degraus de porta, os poços de acesso e os pilares ficam sempre secos |
| `decorators`                                         | objeto de nome para decorador             | nenhum                 | Decoradores que os tipos de sala, e o `boss` da masmorra, podem indicar em `decor`. Ver Decoradores do tema                                                                                                                                                                                                                   |
| `rolls`, `difficulty`, `decay`                       | como numa masmorra                        | nenhum                 | Valores por omissão do tema. Vence o valor próprio da masmorra, depois as regras de profundidade                                                                                                                                                                                                                              |
| `append`                                             | texto ou lista de ids de temas            | nenhum                 | Torna o ficheiro um acrescento a esses temas. Ver Acrescentos a temas                                                                                                                                                                                                                                                         |

Um objeto de bloco aceita `block`, o id do bloco, e opcionalmente `weight`, que por omissão é 1 e nunca é menos de 1, e `properties`, um mapa de nomes de estado do bloco para valores. Cada masmorra escolhe um bloco por família, e o sorteio `variability` deixa uma sala escolher outro.

As famílias de blocos e as suas alternativas:

| Família    | Usada para                                                         | Se o tema não a indicar                       |
| ---------- | ------------------------------------------------------------------ | --------------------------------------------- |
| `walls`    | Paredes das salas. Obrigatória em todos os temas                   | nenhuma, o ficheiro é ignorado                |
| `floors`   | Pisos das salas                                                    | o bloco de `walls`                            |
| `ceilings` | Tetos das salas                                                    | o bloco de `walls`                            |
| `pillars`  | Pilares e as peças de pilar das salas                              | o bloco de `walls`                            |
| `fencing`  | Vedações à volta de poços e sumidouros                             | o bloco de `walls`                            |
| `liquid`   | Poças                                                              | água                                          |
| `cave`     | Salas de gruta                                                     | o bloco de `walls`                            |
| `air`      | Espaço aberto dentro de salas e corredores                         | ar                                            |
| `support`  | Colunas sob um piso sobre ar ou líquido, e sob a entrada           | o bloco de `floors`                           |
| `stairs`   | Poços de escada                                                    | escadas de pedra lavrada                      |
| `slabs`    | Poços em espiral e de escada, onde as escadas precisam de uma laje | uma laje de pedra lavrada lisa                |
| `decay`    | Os blocos gastos, do mais leve ao pior                             | nenhum, por isso a decadência não coloca nada |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Tiers de criaturas

Os tiers de criaturas seguem esta ordem, de 0 a 4: `common`, `hard`, `brute`, `elite` e `boss`. Um tier sem criaturas cai para o tier inferior seguinte que as tenha. Se não sobrar nenhum, o spawner não é colocado. O `mobs` de um tipo de sala indica um tier ou um grupo de spawn, e `difficulty` define até onde sobem os tiers nas salas.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Uma entrada de criatura é um id de entidade, com um sufixo `=peso` opcional e um sufixo `{nbt}` opcional escrito depois do id. Um id que nada regista fica de fora do sorteio.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Chave                  | Tipo                            | Predefinição | O que faz                                                                                                |
| ---------------------- | ------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------- |
| `name`                 | texto                           | obrigatório  | O nome que o `mobs` de um tipo de sala usa para escolher este grupo                                      |
| `mobs`                 | lista de ids de entidades       | nenhum       | As criaturas do grupo, como num tier                                                                     |
| `weight`               | número, pelo menos 1            | `1`          | A parte do grupo no sorteio                                                                              |
| `minDepth`, `maxDepth` | 0.0 a 1.0                       | `0.0`, `1.0` | O intervalo de profundidade onde o grupo aparece. Os dois trocam de lugar se forem escritos ao contrário |
| `kinds`                | lista de nomes de tipos de sala | qualquer     | Os tipos de sala onde o grupo pode aparecer                                                              |
| `tier`                 | um dos cinco nomes de tier      | nenhum       | Um tier a que pertencem as criaturas do grupo. Um tier desconhecido é descartado                         |

#### Conjuntos de saque

Cada conjunto de saque é uma lista de entradas. Um baú tira as suas entradas do conjunto que a sala indica, que é `basic` por omissão para uma sala e `boss` para a sala do chefe. Os conjuntos `weak`, `basic`, `treasure` e `boss` são os incorporados, e um pacote pode acrescentar os seus.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Chave      | Tipo                  | Predefinição   | O que faz                                                                              |
| ---------- | --------------------- | -------------- | -------------------------------------------------------------------------------------- |
| `table`    | id de tabela de saque | obrigatório    | A tabela de saque, do vanilla ou do pacote, que o baú sorteia                          |
| `weight`   | número, pelo menos 1  | `1`            | A parte da entrada entre as que o nível do baú permite                                 |
| `minLevel` | 0 ou mais             | `0`            | O nível de baú mais baixo em que a entrada é usada                                     |
| `maxLevel` | número                | qualquer nível | O nível de baú mais alto em que a entrada é usada. Não pode estar abaixo de `minLevel` |

#### Decoradores do tema

Um decorador é um objeto com um `type`, um `block` (um id, ou uma lista de ids) e os números que o tipo lê. Um tipo de sala corre os decoradores que indica em `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Chave  | Valor            | Predefinição | O que faz                                                                                                                                                                                                                                                       |
| ------ | ---------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` ou `room` | `cell`       | Como é usada uma lista `block` com várias entradas. `cell`: cada bloco colocado escolhe a sua própria entrada, por isso misturam-se. `room`: cada sala escolhe uma entrada e todos os blocos deste decorador nessa sala a usam, como uma cor de tapete por sala |

| Tipo         | Números que lê (predefinição)    | O que coloca                                                                                                                                                                                                                                                                                                         |
| ------------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)          | Sequências de quatro blocos ao longo das paredes, cada uma com altura `height`, e `gap` blocos entre sequências                                                                                                                                                                                                      |
| `floorPatch` | `percent` (10)                   | Blocos no piso, na percentagem indicada das células do piso                                                                                                                                                                                                                                                          |
| `scatter`    | `per100` (3), `on` (floor)       | Blocos ao acaso no piso, no teto ou nas paredes, `per100` em 100 de probabilidade por célula                                                                                                                                                                                                                         |
| `pillarsRow` | `height` (3), `gap` (2)          | Uma fila de pilares ao meio da sala, com altura `height`, espaçados de `gap`                                                                                                                                                                                                                                         |
| `bannerLine` | `gap` (4), `height` (2)          | Blocos pendurados nas paredes a cada `gap` blocos, a `height` acima do piso                                                                                                                                                                                                                                          |
| `torchLine`  | `gap` (4), `height` (2)          | Tochas penduradas nas paredes da mesma forma que uma linha de estandartes                                                                                                                                                                                                                                            |
| `painting`   | `gap` (4), `height` (2), `art`   | Quadros pendurados nas paredes a cada `gap` blocos, a `height` acima do piso. Não precisa de `block`. `art` é o id de um quadro ou uma lista deles, e cada lugar usa um que caiba na parede. Sem `art`, são usados todos os quadros que um jogador pode colocar. Com `pick` em `room`, cada sala usa um único quadro |
| `fill`       | `per100` (3), `loot` obrigatório | Baús nas células das paredes, `per100` em 100 de probabilidade por célula, cheios a partir do conjunto de saque indicado                                                                                                                                                                                             |

Um `fill` sem conjunto de `loot` fica de fora, e um `on` de `scatter` que não seja `floor`, `ceiling` ou `wall` é descartado, por isso o scatter cai no piso.

### Acréscimos a temas

Um acréscimo soma-se a um ou mais temas sem os substituir. O seu ficheiro tem uma chave `append`, e as chaves que escreve são fundidas em cada tema indicado.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:mossy_stone_bricks", "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Os acréscimos são aplicados depois de todos os temas base de todos os pacotes carregarem, pela ordem das suas chaves de recurso, por isso o resultado não depende da ordem dos ficheiros.
- Num acréscimo, as chaves de lista são as que recebem entradas: famílias de `blocks`, tiers de `mobs`, conjuntos de `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` e `spawnGroups`.
- Uma chave de lista chamada `remove:` seguida da chave tira entradas em vez disso. `"remove:walls"` tira uma entrada de walls pelo seu id de bloco, e `"remove:decorators"` tira um decorador pelo nome.
- As chaves escalares só substituem o valor base quando o acréscimo as escreve: `weight`, `minY`, `maxY`, `lootLevels` e `lootBonus`. As chaves `rolls`, `difficulty` e `decay` também substituem, quando escritas.
- `name`, `dimensions` e `dimensionsAreBlacklist` ficam como o tema base os tem.
- Um acréscimo cujo alvo não nomeia nenhum tema de nenhum pacote é ignorado, com um erro registado. Um acréscimo que deixaria um tema sem walls não é aplicado.

### Colocar masmorras

Os locais são escolhidos a partir da semente do mundo. Um local é recusado quando um filtro falha, e um local recusado é saltado, não tentado de novo. Os filtros de bioma, dimensão e altura são os da própria masmorra, e um tema acrescenta os seus nos `dimensions`, nas listas de biomas e nos `minY` e `maxY` do tema.

- `dimensions` e `biomes` filtram onde a masmorra pode gerar, tal como fazem as entradas de worldgen.
- `noOceans` recusa um local cujo bioma central seja um oceano. Por omissão é `true`.
- `minDistance` mantém os locais de uma masmorra afastados. `group` deixa várias masmorras partilharem esse espaçamento, e cada uma mantém o maior `minDistance` do grupo.
- `at` fixa cópias em coordenadas exatas e ignora `chance`, `minDistance` e o filtro de biomas.
- `locateAs` regista todos os locais sob um nome para `/locate`. Encontra um local mesmo antes de o chunk ter sido gerado.

Uma masmorra reclama apenas a pegada da sua entrada, por isso as aldeias ficam longe dela. Sobre como uma estrutura colocada é encontrada e como o mapa é organizado, ver [Onde pode gerar](#onde-pode-gerar) e [Encontrar estruturas colocadas](#encontrar-estruturas-colocadas).

### Modelos nas masmorras

Um tipo de sala pode indicar modelos `.nbt` da pasta `<namespace>/structures/` do pacote. Cada sala desse tipo sorteia um modelo por peso. A sala toma o tamanho do modelo, rodado pela rotação da sala, e as rotações que pode tomar estão listadas em `turns`. A linha 0 do modelo fica `yOffset` blocos acima do piso do nível. Sobre como os modelos são escritos e colocados, ver [Colocar modelos](#colocar-modelos).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Masmorras que reaparecem

Uma masmorra usa o mesmo objeto `respawn` que uma estrutura, e a reposição aplica-se à masmorra inteira. Cada fatia de chunks da masmorra fica registada como a sua própria reconstrução, por isso uma reposição espera que cada chunk esteja carregado, como em qualquer estrutura. Ver [Estruturas que reaparecem](#estruturas-que-reaparecem) para o que cada chave faz.

### Notas

- Uma masmorra é escrita um chunk de cada vez, e nenhum chunk carrega ou gera os vizinhos para acabar a sua parte.
- A mesma semente dá a mesma masmorra, e o tema e o tamanho de um local vêm da semente do mundo.
- Um `depth` numa regra de nível ou num grupo de criaturas é uma fração de 0.0 no nível de cima a 1.0 no nível de baixo, não uma contagem de blocos.
- Os `biomeTypes` de um tema são palavras de tipo em qualquer caixa, como `ocean`, `forest` e `plains`, ou um id de tag de bioma, como `minecraft:is_forest`.

## Parcelas de aldeias

*gerar o mundo*

`<namespace>/villages/*.json`

O caminho do ficheiro é o nome da parcela, que `villagePieces` pode depois indicar para a manter ou descartar.

Um ficheiro aqui acrescenta uma peça que as cidades e aldeias do pacote podem construir. Há dois tipos, escolhidos com `type`.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa. Uma chave marcada para um tipo só é lida por esse tipo.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "apron": 2,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:oak_log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "lootTable": "minecraft:chests/village/village_toolsmith",
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "ground": "minecraft:dirt",
  "requires": ["mypack"]
}
```

### Cada parcela

*parcelas de aldeias*

| Chave        | Usado por | Valor                                         | Predefinição     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | --------- | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | todos     | `farm` ou `template`                          | `farm`           | Que tipo de parcela                                                                                                                                                                                                                                                                                                                                                                                                       |
| `weight`     | todos     | número inteiro                                | `3`              | Com que frequência esta parcela é escolhida face às outras do pacote                                                                                                                                                                                                                                                                                                                                                      |
| `leastCount` | todos     | número inteiro                                | `1`              | Mínimo por bairro: um bairro assenta parcelas ao longo das suas ruas até um limite sorteado entre o `leastCount` mais baixo e o `mostCount` mais alto das parcelas que pode construir, ambos aumentados em 16, ou num trigésimo segundo de `villagePlotsLeast` quando for mais, enquanto uma cidade cresce. As parcelas atrás de outras parcelas não contam                                                               |
| `mostCount`  | todos     | número inteiro                                | `4`              | O topo desse sorteio                                                                                                                                                                                                                                                                                                                                                                                                      |
| `width`      | todos     | número inteiro                                | `7`              | Tamanho ao longo da rua                                                                                                                                                                                                                                                                                                                                                                                                   |
| `height`     | todos     | número inteiro                                | `4`              | Altura libertada acima do solo                                                                                                                                                                                                                                                                                                                                                                                            |
| `depth`      | todos     | número inteiro                                | `9`              | Tamanho a partir da rua, para dentro                                                                                                                                                                                                                                                                                                                                                                                      |
| `apron`      | todos     | número inteiro                                | `2`              | Quanto o solo pode estar fora do nível da rua sob a parcela antes de ela ser recusada ou deslizada ao longo da sua rua: esse número de blocos de aterro por baixo, ou de corte numa elevação por cima, e não mais do que isso entre o canto mais alto e o mais baixo. Uma parcela larga em colinas precisa de mais. Se for alto, a parcela faz socalcos diretamente na encosta, o que no sítio errado devora uma montanha |
| `ground`     | todos     | nome de bloco                                 | `minecraft:dirt` | O que é compactado por baixo numa encosta                                                                                                                                                                                                                                                                                                                                                                                 |
| `requires`   | todos     | lista de ids de mods ou namespaces de pacotes | nenhum           | A parcela é deixada de fora, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                          |

As parcelas são o que as cidades do próprio pacote constroem ao longo das suas ruas, e todas as parcelas `template` juntam-se também às aldeias do próprio jogo como uma das suas casas, com entrada a meio da frente. Sem nenhum ficheiro de parcelas, uma cidade constrói as casas de aldeia do próprio jogo para o tipo de aldeia do bioma de cada bairro. `weight` decide qual das tuas parcelas é escolhida quando uma rua pede uma, e `villagePieces` nas definições de `villages` indica as parcelas que um modelo mantém, como `mypack:smithy`, `smithy` ou a estrutura que a parcela constrói. A forma como as próprias ruas são traçadas, decoradas, atravessadas por pontes, túneis e linhas férreas é o que as definições `village*` determinam em [O que faz cada grupo](09-control-1.md#o-que-faz-cada-grupo).

### Quintas

*parcelas de aldeias*

Uma `farm` é um campo descrito em vez de programado: uma parcela do tamanho que pedires, contornada por um bloco, preenchida com filas de solo separadas por canais de água, plantada com uma cultura escolhida por bloco a partir da tua lista.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:oak_log",
  "water": true,
  "rowWidth": 2
}
```

| Chave      | Usado por | Valor                    | Predefinição         | O que faz                                                               |
| ---------- | --------- | ------------------------ | -------------------- | ----------------------------------------------------------------------- |
| `crops`    | farm      | lista de nomes de blocos | trigo                | Plantadas uma por bloco, numa fase de crescimento aleatória             |
| `edge`     | farm      | nome de bloco            | `minecraft:oak_log`  | A moldura à volta da parcela                                            |
| `soil`     | farm      | nome de bloco            | `minecraft:farmland` | De que são feitas as filas                                              |
| `water`    | farm      | booleano                 | `true`               | `true`: põe um canal de água entre as filas. `false`: sem canal de água |
| `rowWidth` | farm      | número inteiro           | `2`                  | Quão larga é cada fila de solo                                          |

### Construído a partir de modelos

*parcelas de aldeias*

Um `template` coloca antes uma das tuas estruturas `.nbt`, virada para a rua.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Um `template` cujo `structure` nomeia um dos teus [mapas de estruturas](#mapas-de-estruturas) coloca o conjunto completo como terreno. O tamanho do terreno vem então do mapa, da sua área e das camadas empilhadas vezes a célula, pelo que `width`, `height`, `depth` e `integrity` não são lidos. As camadas anteriores ao `ground` do mapa escavam para baixo como subterrâneos, e as células ponderadas da paleta continuam a ser sorteadas por edifício, pelo que duas torres do mesmo mapa podem ser diferentes.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Chave            | Usada por | Valor            | Predefinição | O que faz                                                                                                                                                                           |
| ---------------- | --------- | ---------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template  | `namespace:name` | nenhum       | O modelo a colocar, ou um dos teus mapas de estruturas, que então define o tamanho do terreno                                                                                       |
| `integrity`      | template  | 1 a 100          | `100`        | Percentagem dos blocos do modelo que aparecem                                                                                                                                       |
| `lootTable`      | template  | `namespace:path` | nenhum       | A tabela de saque com que todos os baús dentro do modelo colocado são preenchidos da primeira vez que são abertos. Um terreno que indique um mapa de estruturas é deixado como está |
| `respawn`        | template  | objeto           | nenhum       | Devolve a parcela depois de os jogadores a limparem. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                        |
| `villagers`      | todos     | número inteiro   | `0`          | Quantas pessoas o terreno faz aparecer                                                                                                                                              |
| `villagerEntity` | todos     | `namespace:name` | um aldeão    | Quem lá vive, como uma variante de entidade tua                                                                                                                                     |
| `villagerX`      | todos     | número inteiro   | `1`          | Onde aparecem, ao longo do terreno                                                                                                                                                  |
| `villagerY`      | todos     | número inteiro   | `1`          | Onde aparecem, acima do piso                                                                                                                                                        |
| `villagerZ`      | todos     | número inteiro   | `1`          | Onde aparecem, para dentro do terreno                                                                                                                                               |
| `profession`     | todas     | `namespace:name` | aleatória    | A profissão que todos os aldeões da parcela assumem. Uma parcela que indique uma profissão gera aldeões comuns quando `villagerEntity` estiver vazio                                |
| `orderSign`      | template  | texto            | nenhum       | A palavra `sign` de uma ordem, sem distinguir maiúsculas. O terreno ergue essa placa e a ordem abre no baú ao lado, só para trabalhadores livres                                    |
| `orderX`         | template  | número inteiro   | `1`          | Onde a placa fica, ao longo do terreno                                                                                                                                              |
| `orderY`         | template  | número inteiro   | `1`          | Onde a placa fica, acima do piso                                                                                                                                                    |
| `orderZ`         | template  | número inteiro   | `1`          | Onde a placa fica, para dentro do terreno                                                                                                                                           |

## Mapas de disposição de cidades

*gerar o mundo*

Um mapa de cidade desenha a planta das ruas de uma cidade numa grelha, um carácter por célula, e a cidade é traçada a partir do desenho em vez de sorteada. As ruas, as praças e as parcelas saem como as mesmas peças que uma cidade sorteada usa, pelo que todas as opções de rua, ponte, túnel, metro, esgoto, candeeiro e peça central de praça se aplicam sem alteração. `villageLayout` indica um [mapa de disposição de cidade](#mapas-de-disposição-de-cidades) que traça a aldeia a partir de uma planta de ruas desenhada, em vez de a deixar crescer; vazio cresce como de costume. Uma lista ponderada como `mypack:downtown=3,mypack:harbor` escolhe um mapa por aldeia, e uma entrada sem peso pesa 1, sorteada a partir da posição da aldeia e da semente do mundo, pelo que o mesmo mundo dá sempre o mesmo mapa no mesmo sítio.

`<namespace>/citymaps/*.json`

```json
{
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:red_concrete" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Definição  | Tipo   | Predefinição | O que faz                                                                                                                                                                                                                                             |
| ---------- | ------ | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`     | número | `48`         | O passo da grelha em blocos, de 8 a 128. As ruas correm pelo meio das suas células à largura de rua do pacote e as parcelas ficam centradas nas suas, pelo que uma célula precisa de comportar a parcela mais larga mais espaço para dar frente à rua |
| `palette`  | objeto | nenhum       | O que cada carácter traça, listado abaixo                                                                                                                                                                                                             |
| `map`      | lista  | nenhum       | As filas, até 64 por 64 células. Uma fila mais curta do que a mais larga fica aberta depois do seu fim                                                                                                                                                |
| `settings` | objeto | nenhum       | Definições de cidade só para este mapa, com os nomes que um modelo de mundo usa, como `villagePathCenterBlock`. Prevalecem sobre as do modelo, e as definições do próprio bioma continuam a prevalecer sobre elas                                     |

| Valor                                                                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Uma sequência de células de rua ao longo de uma fila ou coluna torna-se uma única rua à largura do pacote. Onde uma sequência de fila cruza uma de coluna, o cruzamento é pintado como qualquer outro. Uma célula de rua isolada, sem sequência em nenhum dos eixos, é traçada como um pequeno troço ao longo da fila                                                                                                                                                                                                                             |
| `"+": "plaza"`                                                          | Uma praça com a sua peça central. As sequências atravessam as células da praça, pelo que as ruas se encontram na praça, e uma praça num cruzamento ergue a sua peça central `villageWellStructure` no meio do cruzamento, como uma rotunda. A primeira praça do ficheiro é o centro da própria cidade, o que fixa o mapa no sítio onde a cidade é fundada; um mapa sem nenhuma fica centrado aí                                                                                                                                                   |
| `"a": "alley"`                                                          | Uma sequência estreita. Os edifícios dão frente para ela, mas ela não liga nada, a regra da viela como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `"J": "junction"`                                                       | Uma célula de rua traçada nas duas direções, pelo que lá se ergue um cruzamento mesmo quando o desenho só passa por ela num sentido. O braço que a atravessa tem uma célula de comprimento                                                                                                                                                                                                                                                                                                                                                        |
| `"b": "bulb"`                                                           | Uma célula de rua que acaba num cul-de-sac. Quando um mapa tem uma célula bulb, só as pontas de rua que ficam em células bulb recebem um; um mapa sem nenhuma dá um cul-de-sac a três em cada quatro becos sem saída, sorteados a partir da semente do mundo. Um cul-de-sac só é assente onde nenhuma parcela, outra rua, linha férrea ou peça central de praça esteja ao seu alcance: encolhe para caber, até ficar um pouco mais largo do que a rua, e uma ponta sem espaço para nenhum tamanho continua a ser uma ponta simples                |
| `"E": { "kind": "elevated", "height": 8 }`                              | Uma célula de rua elevada para um tabuleiro `height` blocos, de 2 a 64, acima do solo mais alto sob o seu troço de células elevadas unidas, com uma rampa de um bloco por fila em cada ponta. Um cruzamento de ruas dentro do troço sobe com ele, e as parcelas ao longo dela ficam no chão. Um troço cujo tabuleiro ou rampas chegassem a uma linha férrea ou à peça central da praça fica ao nível do solo, com uma linha no registo. Qualquer valor pode ser escrito assim como objeto, com `kind` a indicar a palavra                         |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Uma rua traçada e pavimentada com as suas próprias chaves de rua, que prevalecem sobre as do mapa e do modelo. A sua largura segue o seu próprio `villagePathExtraWidth`, `villagePathSidewalkWidth` e linha, e a sua superfície, linhas e passeios seguem as suas próprias chaves de bloco, pelo que uma avenida ou uma ruela se desenha com uma marca própria. Uma sequência assume as chaves da primeira célula que defina alguma. Por mais larga ou estreita que seja, uma rua desenhada continua a ser uma rua: nunca é tomada por uma viela |
| `"T": "mypack:tower"`                                                   | Uma célula de parcela, traçada a partir dessa definição de parcela, centrada na célula e virada para a rua mais próxima                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | O mesmo, sorteado por peso a partir da semente do mundo e do sítio da célula, pelo que o mesmo mundo traça sempre a mesma parcela aí                                                                                                                                                                                                                                                                                                                                                                                                              |
| `"g": "grow"`                                                           | Deixada ao traçado sorteado, que preenche essas células e se espalha para fora a partir do mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `.` ou `open`                                                           | Terreno aberto, nada traçado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

Cada mapa sorteia uma das quatro orientações a partir da semente do mundo e roda por inteiro, pelo que uma planta se lê da mesma forma de qualquer lado. As ruas são traçadas primeiro, pelo que uma parcela que se sobrepusesse a uma rua ou a outra parcela é deixada aberta com uma linha no registo, e um nome de parcela que nenhum pacote forneça deixa a célula aberta da mesma maneira. O mapa não muda a forma como as peças são decoradas: as chaves de rua, `villageBlocks`, os candeeiros e a peça central da praça leem-se como numa cidade sorteada.

## Cidade contínua

*gerar o mundo*

Uma cidade contínua não tem limite. Com `villageCitySpacing` em `1`, cada bairro do mundo é uma cidade própria: uma praça com o poço ao centro e ruas que saem dela e se unem às ruas dos bairros à volta. A cidade continua a ser gerada para onde quer que os jogadores vão, sem campo aberto entre as cidades.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Definição             | Tipo                      | Predefinição | O que faz                                                                                                                                                                                                                   |
| --------------------- | ------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | booleano                  | `false`      | `true`: traça as ruas de cidade do próprio RDPL. Uma cidade contínua precisa de `true`. `false`: não traça ruas de cidade                                                                                                   |
| `villageCitySpacing`  | número inteiro, 0 a 256   | `16`         | `1` faz de cada bairro uma cidade, e é isso que torna a cidade contínua. Um número maior semeia cidades separadas que terminam no seu limite                                                                                |
| `villageBlockSizes`   | lista de `size=weight`    | vazio        | A profundidade dos quarteirões entre ruas paralelas, sorteada uma vez por bairro, pelo que a cidade mistura grelhas finas e grossas                                                                                         |
| `villagePlotsMost`    | número inteiro, 0 ou mais | `0`          | O máximo de parcelas que um bairro assenta. 0 não define limite                                                                                                                                                             |
| `villagePlotsBackRow` | booleano                  | `true`       | `true`: assenta uma parcela atrás de cada parcela que dá frente para uma rua, para que o interior de cada quarteirão fique construído. `false`: não assenta fila de trás, pelo que o interior de cada quarteirão fica vazio |

Todas as outras definições de rua, desde os blocos da estrada até aos candeeiros, pontes, túneis e esgotos, decoram uma cidade contínua como decoram qualquer outra. `villagePlotsLeast` não tem efeito, já que cada bairro já é uma cidade inteira. Um bairro cujo plano tenha duas ou menos parcelas e poços fica vazio, como qualquer cidade tão pequena.

**Como as ruas se encontram.** Cada bairro traça a sua cruz principal, as duas ruas que se cruzam no seu poço, no mesmo sítio dentro do bairro. As ruas da cruz dos bairros vizinhos alinham-se assim em avenidas retas que seguem pelo mundo fora, e as ruas que saem de cada praça juntam-se às do bairro seguinte. O poço de um bairro nunca muda de sítio, seja qual for a forma como os vizinhos são traçados.

**O que custa.** Cada chunk de uma cidade contínua é construído, pelo que o terreno novo custa em todo o lado o que custa o centro de uma grande cidade: colocar os edifícios e iluminá-los. Um jogador a voar depressa ultrapassa a geração, e a taxa de ticks desce enquanto se geram novos bairros. Pré-gerar o terreno onde os jogadores começam, com `pregenOnNewWorld` ou `/rdplserver pregen`, e uma distância de renderização moderada mantêm isto sob controlo, mas o TPS continua mais baixo do que num mundo normal enquanto os jogadores exploram terreno novo. O mundo guardado cresce com o terreno explorado, como qualquer terra construída. O jogo mantém no máximo 1024 planos de bairro em memória e volta a fazer a partir da semente, exatamente como antes, um plano que tenha largado quando voltar a precisar dele.

## Retrogen

*gerar o mundo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Definição             | Tipo     | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | -------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booleano | `false`      | `true`: recupera os chunks guardados antes de uma entrada existir, em todas as entradas de worldgen marcadas com `"retrogen": true`. `false`: os chunks que já existem são deixados em paz. Os chunks são marcados à medida que se geram de qualquer das formas, pelo que pôr isto a `true` mais tarde só toca em chunks mais antigos do que o pacote |
| `adoptExistingChunks` | booleano | `false`      | O que acontece da primeira vez que um chunk antigo é visto. `true`: é carimbado como se este pacote já o tivesse gerado e nunca é recuperado. `false`: é recuperado como qualquer outro. Para preencher um mundo existente, põe `retrogen` a `true` e este a `false`                                                                                  |

Uma entrada com `"retrogen": true` é gerada nos chunks que foram guardados antes de a teres adicionado. Cada chunk regista o que já recebeu, pelo que nada é feito duas vezes.

A marca da entrada apenas marca uma entrada como elegível. A recuperação é aplicada quando a definição `retrogen` é `true`, que um pacote define no seu bloco `settings`, e vem com `false` por predefinição. A par dela, `adoptExistingChunks` decide o que acontece da primeira vez que um chunk antigo é visto: `true`, o chunk é carimbado como se este pacote já o tivesse gerado e nunca é recuperado; `false`, é recuperado como qualquer outro. Pôr `retrogen` a `true` com `adoptExistingChunks` também a `true` não faz nada, porque todos os chunks antigos são dados como resolvidos antes de poderem entrar na fila. Para preencher um mundo existente, põe `retrogen` a `true` e `adoptExistingChunks` a `false` em conjunto. `retrogenChunksPerTick` na config, com predefinição `2`, é o número de chunks antigos recuperados em cada tick.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

Alterar `retrogenKey` na config torna todos os chunks elegíveis de novo, o que acrescenta os novos filões por cima dos antigos, pelo que a densidade duplica. Isto é deliberado, e é por isso que a chave é manual.

## Pré-geração

*gerar o mundo*

Criar a terra de um mundo com antecedência, para que ninguém gere chunks enquanto joga: sem lag de chunks, um tamanho conhecido em disco e uma única espera logo no início, em vez de uma primeira hora aos soluços.

Os primeiros 12 chunks à volta do spawn são sempre tratados, digam o que disser um pacote, porque o jogo faz exatamente isso por si antes de alguém entrar. `pregenOnNewWorld` define até onde ir para lá disso, e o comando executa uma à mão.

`/rdplserver pregen <radius>` cria todos os chunks dentro desse número de chunks do sítio onde é executado. `status` diz em que ponto vai e `stop` termina-o. O terreno é pedido ao sistema de chunks do próprio jogo, `pregenChunksInFlight` chunks de cada vez, um ficheiro de região de 32 por 32 chunks de cada vez, com as regiões tomadas em anéis a partir do meio e os chunks de uma região inteira ao longo de uma curva de Hilbert, cada região concluída antes de começar a seguinte, e volta iluminado e terminado, pelo que não há nenhuma passagem de iluminação a executar depois.

Enquanto uma execução decorre, todos ficam retidos: transformados em espetadores, mantidos no sítio, com uma linha a pulsar a meio do ecrã e o progresso na barra de ação, o céu parado à volta, todas as criaturas e máquinas de todas as dimensões congeladas, e a hora e a meteorologia da dimensão que está a ser criada mantidas onde estavam. O modo com que cada jogador chegou é gravado no jogador no momento em que fica retido, de modo que um jogo guardado a meio da execução, uma falha ou uma nova entrada nunca deixa ninguém preso como espetador; o fim da execução devolve exatamente o modo que tirou, ou o `worldGameMode` do pacote quando há um, sobrevivência para `hardcore`. Um cliente com o mod vê o ecrã com nevoeiro enquanto retido e o logótipo a surgir depois; um cliente vanilla vê apenas a retenção simples. O quanto cada dimensão foi criada fica guardado no mundo, pelo que um mundo concluído nunca volta a correr. O fim é comunicado a todos antes de se fazer a cópia de segurança do mundo, e uma execução iniciada pela consola ou por um bloco de comandos comunica aí as suas contagens.

Num pacote, estas chaves vão no bloco `settings` de um [modelo de mundo](06-the-world.md#modelos-de-mundo), como qualquer outra chave de `chunks`. Todas elas aparecem, com `pregenBorderLimit` como a única ausência, já que só a config a contém:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"],
    "hiddenToasts": ["periodic_notification"]
  }
}
```

### O que é feito

*pré-geração*

`config/resourcedatapackloader-common.toml`

```toml
[chunks]
pregenBorderLimit = 8192
```

| Chave                         | O que faz                                                                                                                                                                                                                                  | Porquê defini-la                                                                                          |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Raio em chunks criado à volta do spawn antes de alguém jogar. 12 é o mínimo e 0 significa esse mínimo e não nada, já que o jogo cria de qualquer maneira 12 chunks à volta do spawn por si. Aumenta-o para chegar mais longe do que o jogo | Define até onde um pacote chega para lá do terreno que o jogo já cria                                     |
| `pregenDimensions`            | Que dimensões são criadas, por id, por ordem, cada uma à volta do seu próprio spawn                                                                                                                                                        | Acrescenta o Nether, o End ou as tuas próprias dimensões                                                  |
| `pregenAllDimensions`         | Todas as dimensões que o servidor tem, em vez de uma lista, a Superfície primeiro e as restantes por ordem de id. `false`: só as dimensões em `pregenDimensions` são geradas                                                               | Pacotes com muitas dimensões. As dimensões de todos os mods contam, por isso atenção ao tamanho           |
| `pregenDimensionsWhenEntered` | Estas são criadas da primeira vez que alguém lá põe os pés, retendo todos outra vez até acabar                                                                                                                                             | Dimensões que a maioria dos jogadores nunca visita; quem nunca lá vai não paga nada                       |
| `pregenToBorder`              | Preenche cada dimensão até à sua fronteira do mundo em vez de um raio, centrado na fronteira. `false`: preenche até ao raio que `pregenOnNewWorld` define, à volta do spawn                                                                | Mundos delimitados                                                                                        |
| `pregenBorderLimit`           | Até onde pode chegar uma fronteira, em chunks para cada lado, antes de a execução ser recusada. Só na config, nunca uma chave de pacote                                                                                                    | Uma salvaguarda contra uma execução descontrolada; aumenta-o apenas sabendo o tempo e o disco que permite |

Executa-a tu mesmo antes de distribuir, ao raio que vai ser distribuído, do princípio ao fim. Os chunks crescem com o quadrado do raio, 63 para cada lado são dezasseis mil chunks, 500 passam de um milhão, pelo que a pasta de regiões e o tempo real do teu mundo de teste são os números honestos a pôr diante dos jogadores. Não distribuas um raio que nunca foi executado.

### Como se comporta uma partida

*pré-geração*

| Chave                  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | Porquê defini-la                                                      |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| `pregenResume`         | Uma execução parada ou interrompida retoma de onde ficou. A dimensão, o centro e o raio da execução são gravados no mundo quando ela começa, e a contagem até ao momento a cada dez segundos, pelo que uma falha, um corte de energia ou uma saída a meio da execução retomam todos, no carregamento seguinte, a cerca de dez segundos de onde pararam. Uma execução parada de propósito, por comando ou pelo watchdog de bloqueio, fica parada. `false`: a execução recomeça desde o início | Execuções longas em servidores; as pequenas recomeçam barato sem isto |
| `pregenChunksInFlight` | Quantos chunks a execução pede ao jogo de uma vez. Mais mantém as threads de geração mais ocupadas e o servidor menos reativo para quem está retido a ver                                                                                                                                                                                                                                                                                                                                    | Aumenta num servidor vazio, diminui num onde haja gente a jogar       |

### O que os jogadores veem

*pré-geração*

| Chave                                                          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Porquê defini-la                                                                                                                                                    |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | As mensagens de cada fase. A primeira pode conter `%d` para a percentagem e, a seguir, `%s` para o nome da dimensão, ou `%1$d` e `%2$s` para os pôr por qualquer ordem. Mantidas nas predefinições, falam o idioma de cada jogador                                                                                                                                                                                                                                                                                                                                | Reformula-as na voz do teu pacote, dá nome à dimensão quando se criam várias, ou silencia-as                                                                        |
| `pregenSpectatingSays`                                         | A linha de retenção a meio do ecrã enquanto se cria terreno. Mantida na predefinição, fala o idioma de cada jogador; vazia, não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                       | Mantém-na abaixo de cerca de trinta e cinco caracteres ou as janelas pequenas cortam-na                                                                             |
| `pregenLogo`                                                   | Onde fica o logótipo quando a pré-geração termina: `left`, `center` ou `right`, acima do texto a meio do ecrã, mostrado durante alguns segundos e depois a desvanecer-se com o nevoeiro                                                                                                                                                                                                                                                                                                                                                                           | É sempre mostrado; uma palavra desconhecida é lida como `center`                                                                                                    |
| `welcomeSays`                                                  | A saudação verde, mostrada em cada início de sessão e depois da pré-geração. Uma entrada simples é a linha para todo o lado; uma entrada `dimension=message` substitui-a para essa dimensão e saúda também cada chegada lá, p. ex. `"minecraft:the_nether=Welcome to the Nether!"`. A dimensão também pode ser escrita como `0`, `-1` ou `1` da 1.12.2, e ninguém que chegue enquanto se cria terreno é saudado. Uma mensagem vazia depois do `=` silencia essa dimensão; uma lista vazia não mostra nada. Mantida na predefinição, fala o idioma de cada jogador | Uma linha simples dá nome ao teu pacote; acrescenta linhas de dimensão para dar um tema a cada mundo. Mantém as linhas abaixo de cerca de trinta e cinco caracteres |
| `saysCard`                                                     | Mostra as linhas que este mod diz, as boas-vindas, a nota de criação de terreno que um jogador que entra a meio da execução recebe e o fim da execução (o progresso em curso continua na barra de ação), e as linhas de ameaça, como uma carta no canto inferior direito em vez de no chat. A carta desliza para dentro, fica oito segundos e desvanece-se, e aparece também sobre um ecrã aberto. `false`: as linhas vão para o chat                                                                                                                             | Liga-o quando o chat estiver cheio ou quando as linhas devam parecer parte do mundo e não conversa                                                                  |
| `saysIcon`                                                     | Um item desenhado na carta, p. ex. `minecraft:compass`. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Dá à carta o emblema do teu pacote                                                                                                                                  |
| `saysColor`                                                    | A cor de fundo da carta em hexadecimal, p. ex. `1E2630`. Vazio usa um cinzento-ardósia escuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Combina com a paleta do teu pacote                                                                                                                                  |
| `saysImage`                                                    | Um PNG dos assets de cliente do pacote, p. ex. `rubyworld:textures/gui/card.png`, esticado sobre a carta como fundo e desenhado por cima da cor. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                         | Dá à carta um painel pintado; mantém a imagem larga e baixa, é esticada ao que o texto precisar                                                                     |
| `saysBackground`                                               | `true`: desenha o painel da carta, a sua borda e a faixa de cor, e o fundo escuro por trás das boas-vindas e das notas a meio do ecrã enquanto um jogador está retido. `false`: deixa apenas o texto, que mantém a sombra, e `saysImage` se houver uma                                                                                                                                                                                                                                                                                                            | Deixa as linhas flutuar sobre o mundo, ou deixa um `saysImage` pintado ficar sozinho                                                                                |
| `saysFont`                                                     | A fonte em que o texto da carta é desenhado, indicada como `namespace:name`, p. ex. `rubyworld:runes`. Vazio usa a fonte do RDPL, `resourcedatapackloader:rdpl`. O ficheiro que indica é descrito em Cartas                                                                                                                                                                                                                                                                                                                                                       | Dá à carta o tipo de letra do teu próprio pacote                                                                                                                    |
| `toasts`                                                       | Quais dos toasts do jogo, os pop-ups no canto superior direito, são mostrados. `true` mostra todos e `false` nenhum; uma lista mostra apenas os tipos que indica: `advancements`, `recipes` para as receitas desbloqueadas, `tutorial` para as dicas de como jogar, `system` para os avisos do próprio jogo e `other` para todos os toasts que os restantes não cobrem, como os de outros mods. A predefinição não mostra nenhum. O cliente de um jogador assume o valor quando ele entra                                                                         | Mantém `["advancements"]` quando o teu pacote guia os jogadores com progressos e o resto atrapalha                                                                  |
| `hiddenToasts`                                                 | Toasts que nunca são mostrados, mesmo quando `toasts` mostra o seu tipo. Um toast de sistema é indicado pelo seu id em minúsculas, como `periodic_notification`, e qualquer outro toast pelo nome completo da classe, também os de mods, como `net.minecraft.client.gui.components.toasts.TutorialToast`. O servidor envia a lista a cada jogador quando entra. Os nomes vanilla estão listados por baixo desta tabela. Um id de sistema desconhecido fica registado como erro em `logs/rdpl.log`, por isso uma gralha aparece aí.                                | Silencia os avisos que o teu pacote não quer, como os periódicos                                                                                                    |

Nomes vanilla dos toasts para `hiddenToasts`. Na 26.1.2 os ids de sistema são `narrator_toggle`, `world_backup`, `pack_load_failure`, `world_access_failure`, `pack_copy_failure`, `file_drop_failure`, `periodic_notification`, `low_disk_space`, `chunk_load_failure`, `chunk_save_failure` e `unsecure_server_warning`, e na 26.2, na 26.3 e na 26.4.1 é acrescentado `friend_system_notification`. Os outros toasts são `AdvancementToast`, `RecipeToast` e `TutorialToast`, com `FriendToast` acrescentado na 26.2, na 26.3 e na 26.4.1. `NowPlayingToast` não se pode esconder na 26.x.

### Cópia de segurança e reposição do mapa

*pré-geração*

| Chave                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | Porquê defini-la                                                                              |
| ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `pregenBackup`          | Copia o mundo para uma cópia de segurança intacta quando a pré-geração termina, com os jogadores ainda retidos. A geração é então paga uma só vez: uma reposição posterior, ou um mundo novo com o mesmo pacote e a mesma semente, restaura a cópia em vez de gerar outra vez, o que é muito mais rápido do que pré-gerar duas vezes. A cópia é guardada fora do mundo, em `rdpl-pristine/<world>` a seu lado, para que as cópias de segurança de outro mod não a levem consigo e ela não apareça numa pasta que elas gerem. Uma cópia cujos pacotes já não coincidem com os carregados é deitada fora e refeita a partir do mundo atual, pelo que uma alteração de pacote nunca repõe o mapa de outra pessoa. `false`: nenhuma cópia é feita, e uma reposição ou um mundo novo gera outra vez | `false`                                                                                       |
| `pregenBackupSays`      | A linha a meio do ecrã mostrada aos jogadores enquanto essa cópia é feita, com a percentagem a seguir. Vazio não mostra nada e a cópia é feita em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `Pack requested world backup`                                                                 |
| `resetSays`             | A linha a meio do ecrã mostrada aos jogadores enquanto `/rdplserver reset` ou o fim de uma ronda repõe o mapa. Vazio repõe em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | `Pack requested map reset`                                                                    |
| `resetSendsTo`          | Para onde os jogadores são levados por uma reposição: `spawn`, uma posição como `x,y,z` ou `x,z`, em que a altura é uma acima do nível do mar, ou qualquer das duas atrás de `dimension:` para os enviar para outro mundo, a dimensão por id ou como `0`, `-1` ou `1` da 1.12.2, que é como uma reposição deixa todos num lobby em vez de os devolver à arena                                                                                                                                                                                                                                                                                                                                                                                                                                  | `spawn`                                                                                       |
| `resetRuns`             | Uma função executada depois de uma reposição ter limpado o mapa, indicada como `namespace:path`. É isto que constrói de novo a arena, já que um pacote que fez o seu mapa a partir de uma função pode simplesmente executá-la uma segunda vez. Vazio não executa nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | vazio                                                                                         |
| `resetClearsEntities`   | Remove todas as entidades que não são jogadores. Mobs, itens largados e experiência desaparecem, o que deixa o mapa como começou. `false`: as entidades ficam onde estão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | `true`                                                                                        |
| `resetClearsScores`     | Põe a zero todos os objetivos que o pacote mantém, para que uma nova partida comece do zero. As próprias equipas mantêm-se. `false`: os objetivos mantêm as suas pontuações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `true`                                                                                        |
| `resetClearsInventory`  | Esvazia o inventário de todos os jogadores, armadura e mão secundária incluídas, para que uma ronda comece com o que o mapa distribui e não com o que a anterior deixou. Os `gives` de um lado são distribuídos outra vez logo a seguir. `false`: os inventários mantêm-se                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `false`                                                                                       |
| `resetClearsExperience` | Põe a experiência de todos os jogadores no nível zero. `false`: a experiência mantém-se                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | `false`                                                                                       |
| `resetClearsGates`      | Esquece os desbloqueios e as contagens de portões de cada equipa, para que os portões das equipas voltem a ficar fechados. Os portões guardados para um só jogador ou para o mundo inteiro não são mexidos. `false`: os portões mantêm-se.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `false`                                                                                       |
| `resetClearsCards`      | Esquece quais as cartas de uma vez por mundo que dispararam, para que possam disparar outra vez na ronda seguinte. `false`: as cartas ficam gastas.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                                                                                       |
| `resetClearsData`       | Esvazia os dados que os scripts guardam, os do mundo, os de cada jogador e os de cada equipa, tal como `data()`, `data(player)` e `teamData(name)` os guardam. `false`: os dados mantêm-se.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `false`                                                                                       |
| `resetClearsClaims`     | Liberta cada chunk reivindicado, cada âncora e cada reivindicação em fila em todas as dimensões. `false`: as reivindicações mantêm-se.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | `false`                                                                                       |
| `resetClearsOwnership`  | Esquece todo o registo de donos. Usa-o com `resetClearsClaims`, porque as reivindicações sem dono ficam a apontar para ninguém. `false`: os donos mantêm-se.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `false`                                                                                       |
| `resetClearsEnderChest` | Esvazia o baú de ender de cada jogador. Um jogador que esteve offline na reposição tem esvaziado, na sua próxima entrada, o que estiver marcado para limpar entre inventário, experiência e baú de ender, para que ninguém guarde o que a ronda anterior deixou. `false`: os baús de ender mantêm-se.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                                                                       |
| `spawnChunkRadius`      | A que distância do ponto de spawn, em blocos, os chunks são mantidos carregados, haja ou não um jogador lá, arredondada para chunks inteiros: `(blocks + 8) / 16` para cada lado, pelo que a predefinição `128` mantém 8. Quando um mundo começa, a Superfície prepara um quadrado 4 chunks mais largo para cada lado do que isso antes de o servidor ficar pronto. `0` não prepara nem mantém nenhum. O RDPL mantém-nos com os seus próprios tickets de chunk, pelo que na 1.21.1 a regra de jogo `spawnChunkRadius` não faz nada enquanto esta chave estiver em vigor                                                                                                                                                                                                                        | Manter uma máquina ou uma quinta no spawn a funcionar, ou desligar os chunks de spawn com `0` |
| `spawnChunkRadii`       | Um raio para a Superfície escrito como `dimension=blocks`, como em `minecraft:overworld=64`, que substitui `spawnChunkRadius`. Só a Superfície tem chunks de spawn, pelo que uma entrada para qualquer outra dimensão não altera nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Dimensionar a área de spawn num pacote que define os seus raios por dimensão                  |

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](06-the-world.md) · [Seguinte →](08-game-modes.md)
