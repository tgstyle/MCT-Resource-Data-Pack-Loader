[Índice](../../HOWTO.md#português-brasil) · [← Anterior](06-the-world.md) · [Próximo →](08-game-modes.md)

# Gerando o mundo

## Entradas de worldgen

*gerando o mundo*

`<namespace>/worldgen/*.json`

O caminho do arquivo nomeia a entrada, e as formas `belt`, `field` e `vein` semeiam seu ruído a partir dele, então renomear um arquivo muda o que ele gera.

Descreve algo que gera. Toda entrada é uma **forma** colocada por uma **dispersão**, filtrada por onde é permitida.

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

Apenas `block` é obrigatório; tudo o mais pode ser omitido e assume seu padrão. `blocks` substitui `block` quando um só não basta e tem seu próprio exemplo abaixo.

### O que coloca

*entradas de worldgen*

| Chave      | Obrigatória | Valor                               | Padrão                  | O que faz                                                                                         |
| ---------- | ----------- | ----------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------- |
| `block`    | sim         | nome de bloco                       |                         | O que é colocado                                                                                  |
| `blocks`   | não         | lista de objetos                    | nenhum                  | Uma lista ponderada, usada no lugar de um bloco. Veja abaixo                                      |
| `size`     | não         | int ou intervalo                    | `8`                     | Quantos blocos uma tentativa coloca, ou quão grande é uma forma com raio                          |
| `attempts` | não         | int ou intervalo                    | `8`                     | Quantas vezes por chunk ela tenta                                                                 |
| `replace`  | não         | lista de nomes de blocos ou objetos | `["minecraft:stone"]`   | O que ela pode substituir. Veja abaixo                                                            |
| `adjacent` | não         | lista de nomes de blocos ou objetos | nenhum                  | Só coloca onde um destes estiver entre os 26 blocos que tocam o ponto. Mesmas formas de `replace` |
| `sparse`   | não         | booleano                            | `false`                 | `true`: espalha os blocos em vez de agrupá-los. `false`: os blocos ficam agrupados                |
| `shape`    | não         | objeto                              | `{ "type": "cluster" }` | A forma que ela assume. Veja [Formas](#formas)                                                    |
| `spread`   | não         | objeto                              | `{ "type": "even" }`    | Onde ela é posta. Veja [Dispersões](#dispersões)                                                  |

### Onde pode gerar

*entradas de worldgen*

| Chave                    | Obrigatória | Valor                     | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------------ | ----------- | ------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `minHeight`              | não         | int                       | `0`                | O menor y em que ela coloca                                                                                                                                                                                                                                                                                                                                                          |
| `maxHeight`              | não         | int                       | `64`               | O maior y em que ela coloca                                                                                                                                                                                                                                                                                                                                                          |
| `dimensions`             | não         | lista de ids de dimensões | todas as dimensões | Em quais dimensões ela roda                                                                                                                                                                                                                                                                                                                                                          |
| `dimensionsAreBlacklist` | não         | booleano                  | `false`            | `true`: as dimensões listadas são as que devem ser evitadas. `false`: roda somente nelas                                                                                                                                                                                                                                                                                             |
| `biomes`                 | não         | lista de nomes de biomas  | todos os biomas    | Em quais biomas ela roda. Um nome sem namespace é lido primeiro no namespace do pack e depois como `minecraft`                                                                                                                                                                                                                                                                       |
| `biomeTypes`             | não         | lista de tipos de biomas  | nenhum             | Biomas por palavra de tipo, como `forest` ou `nether`                                                                                                                                                                                                                                                                                                                                |
| `biomesAreBlacklist`     | não         | booleano                  | `false`            | `true`: os biomas e tipos listados são os que devem ser evitados. `false`: roda somente neles                                                                                                                                                                                                                                                                                        |
| `minTemperature`         | não         | float                     | `-100.0`           | O bioma mais frio em que ela gera                                                                                                                                                                                                                                                                                                                                                    |
| `maxTemperature`         | não         | float                     | `100.0`            | O bioma mais quente em que ela gera                                                                                                                                                                                                                                                                                                                                                  |
| `minRainfall`            | não         | float                     | `-100.0`           | O bioma mais seco em que ela gera                                                                                                                                                                                                                                                                                                                                                    |
| `maxRainfall`            | não         | float                     | `100.0`            | O bioma mais úmido em que ela gera                                                                                                                                                                                                                                                                                                                                                   |
| `minDistanceFromSpawn`   | não         | int, blocos               | `0`                | A que distância do spawn do mundo ela começa                                                                                                                                                                                                                                                                                                                                         |
| `caveRegions`            | não         | lista de nomes de regiões | nenhum             | Gera apenas dentro destas [regiões de cavernas](06-the-world.md#regiões-de-cavernas)                                                                                                                                                                                                                                                                                                 |
| `snap`                   | não         | `floor` ou `ceiling`      | nenhum             | Move cada tentativa verticalmente primeiro até o chão ou teto de caverna mais próximo                                                                                                                                                                                                                                                                                                |
| `snapDepth`              | não         | int                       | `0`                | Quão além da superfície o `snap` então move, para baixo a partir de um chão e para cima a partir de um teto. `0` fica no espaço aberto junto à superfície, `1` é o próprio bloco da superfície, `2` o que está atrás dele. O que ela pode sobrescrever ainda é governado por `replace`, então é assim que um pacote coloca um bloco em faixas logo abaixo do solo em vez de por cima |

### Sinais de superfície e seguidores

*entradas de worldgen*

| Chave             | Obrigatória | Valor                             | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ----------- | --------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | não         | lista de `block=weight`           | nenhum            | Blocos deixados espalhados na superfície sobre um veio que gerou, para que um jogador saiba o que há sob o solo; escolha-os para combinar com o conteúdo do veio. `empty=weight` deixa um ponto vazio. Uma entrada sem peso, ou com peso abaixo de 1, é registrada no log e deixada de fora, e nenhuma é deixada nas ruas e construções de uma vila ou cidade                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `indicatorCount`  | não         | int ou intervalo                  | `1`               | Quantos pontos de superfície cada veio gerado recebe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `indicatorSpread` | não         | int, blocos                       | `0`               | Quão além da pegada do veio um indicador pode cair                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `then`            | não         | lista de `name=weight` ou objetos | nenhum            | Entradas de worldgen que crescem a partir desta logo depois que ela gera, ligadas a ela: a origem do seguidor é posta logo fora da borda deste veio, na direção que `thenSpread` e `thenDepth` dão, de modo que os dois se toquem. Uma entrada é `name=weight`, ou um objeto com `name`, `weight` e seus próprios `spread` e `depth` (int ou intervalo) que substituem os do veio apenas para aquele seguidor, então uma lista pode mandar uma ponta de diamante para baixo e um ramo para o lado. Um nome simples é lido no namespace deste pacote, `empty=weight` não enfileira nada. Um seguidor mantém sua própria forma, blocos, tamanho e `replace`, mas pula suas próprias tentativas, chance, faixa de altura e filtros de bioma, e pode ele mesmo ter `then`, tão fundo quanto o pacote quiser; uma entrada que já gerou na mesma cadeia a interrompe |
| `thenCount`       | não         | int ou intervalo                  | `1`               | Quantos seguidores diferentes são escolhidos dessa lista por veio gerado, cada entrada no máximo uma vez, então uma contagem igual ao tamanho da lista faz crescer todos eles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `thenSpread`      | não         | int, blocos                       | o raio da forma   | Quanto para o lado pode se inclinar a direção em que um seguidor cresce, sorteada de menos este valor a mais este valor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `thenDepth`       | não         | int ou intervalo                  | `0`               | Quanto para baixo (negativo) ou para cima a direção se inclina. `0` sem inclinação lateral faz o seguidor pender reto para baixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `prospectAs`      | não         | texto                             | o nome do arquivo | Como um item de prospecção nomeia esta entrada em sua leitura, p. ex. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

### Retrogen e requisitos

*entradas de worldgen*

| Chave         | Obrigatória | Valor                                         | Padrão                  | O que faz                                                                                   |
| ------------- | ----------- | --------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------- |
| `retrogen`    | não         | booleano                                      | `false`                 | `true`: também gera em chunks que já existem. `false`: somente chunks que ainda não existem |
| `retrogenKey` | não         | texto                                         | a chave da configuração | Substitui a chave de retrogen apenas para esta entrada                                      |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum                  | A entrada é ignorada a menos que todos estejam presentes                                    |

### Blocos ponderados

*entradas de worldgen*

`blocks` substitui `block` quando uma entrada não basta. Os pesos são relativos, então 80 e 20 é quatro para um.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| Chave        | Obrigatória | Valor                            | Padrão | O que faz                                                                             |
| ------------ | ----------- | -------------------------------- | ------ | ------------------------------------------------------------------------------------- |
| `block`      | sim         | nome de bloco                    |        | O que é colocado                                                                      |
| `weight`     | não         | int                              | `1`    | Com que frequência este é escolhido em relação aos outros                             |
| `properties` | não         | objeto de propriedade para valor | nenhum | Propriedades de estado do bloco por nome, para um estado diferente do padrão do bloco |

`block` ainda é obrigatório no nível superior do arquivo mesmo quando `blocks` é usado; a primeira entrada é um bom valor para colocar ali.

### Alvos de substituição

*entradas de worldgen*

`replace` é uma lista, e cada entrada aceita uma de duas formas.

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| Forma  | Exemplo                                                           | O que corresponde         |
| ------ | ----------------------------------------------------------------- | ------------------------- |
| Nome   | `"minecraft:stone"`                                               | Todo estado daquele bloco |
| Objeto | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | Apenas aquele estado      |

Um nome da 1.12.2 com metadado no fim, `minecraft:stone:3`, corresponde a todo estado do bloco e avisa no log, já que os blocos que carregavam metadado agora são blocos separados: escreva `minecraft:diorite`. Use `"minecraft:air"` para gerar em espaço aberto.

### Blocos adjacentes

*entradas de worldgen*

`adjacent` aceita as mesmas formas de `replace` e soma uma segunda condição a ela: o ponto só é usado quando pelo menos um dos 26 blocos que o tocam, faces, arestas e cantos, corresponde à lista. Se omitido, nada é verificado.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Isso coloca enxofre no arenito apenas onde ele já está aberto para uma caverna ou para a superfície, e deixa em paz o arenito enterrado. Vizinhos em chunks que ainda não existem são tratados como não correspondentes em vez de serem lidos, então a verificação nunca faz um chunk ser gerado.

Toda forma a respeita, já que ela faz parte de decidir se um único bloco pode ser tomado. Um `geode` nomeia sua crosta e seu preenchimento separadamente, e esses dois são colocados sem a verificação.

Uma entrada que nomeia apenas blocos que não estão registrados é ignorada com um erro em vez de gerar em todo lugar.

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

| Chave    | Obrigatória | Valor            | Padrão                    | O que faz                                                                                               |
| -------- | ----------- | ---------------- | ------------------------- | ------------------------------------------------------------------------------------------------------- |
| `name`   | sim         | nome de entrada  |                           | A entrada de worldgen que cresce a partir desta. Um nome simples é lido no namespace deste pacote       |
| `weight` | não         | int              | `1`                       | Com que frequência este seguidor é escolhido em relação aos outros da lista                             |
| `spread` | não         | int, blocos      | o `thenSpread` da entrada | Quanto para o lado a direção deste seguidor pode se inclinar, apenas para esta entrada                  |
| `depth`  | não         | int ou intervalo | o `thenDepth` da entrada  | Quanto para baixo, negativo, ou para cima a direção deste seguidor se inclina, apenas para esta entrada |

`name=weight` é a forma curta de um objeto com apenas esses dois, e `empty=weight` não enfileira nada. Como `spread` e `depth` são por entrada, uma lista pode mandar uma ponta de diamante reto para baixo e um ramo para o lado a partir do mesmo veio.

## Formas

*gerando o mundo*

Um bloco `shape` com um `type`. Chaves não listadas para um tipo são ignoradas por ele.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa. Uma chave marcada para um tipo é lida apenas por esse tipo.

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

| Tipo         | O que produz                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cluster`    | A bolha padrão, um veio de minério. Usa `size`                                                                                                                                                                                                                                                                                                                                                         |
| `largevein`  | Um veio longo e sinuoso com ramos. Usa `size`                                                                                                                                                                                                                                                                                                                                                          |
| `plate`      | Um disco plano                                                                                                                                                                                                                                                                                                                                                                                         |
| `geode`      | Uma bolsa oca com uma crosta                                                                                                                                                                                                                                                                                                                                                                           |
| `decoration` | Espalhamento na superfície, como flores ou cogumelos. Usa `size`                                                                                                                                                                                                                                                                                                                                       |
| `tree`       | Uma árvore inteira                                                                                                                                                                                                                                                                                                                                                                                     |
| `vines`      | Trepadeiras sobre o que já está ali. Usa `size`                                                                                                                                                                                                                                                                                                                                                        |
| `basin`      | Uma bacia que se aprofunda em direção ao meio                                                                                                                                                                                                                                                                                                                                                          |
| `spire`      | Uma coluna que afina                                                                                                                                                                                                                                                                                                                                                                                   |
| `nodule`     | Uma bola irregular                                                                                                                                                                                                                                                                                                                                                                                     |
| `vent`       | Uma coluna estreita que para quando bate em algo                                                                                                                                                                                                                                                                                                                                                       |
| `imprint`    | Um dos seus modelos `.nbt`. Um que cabe dentro de um chunk é deslocado para que caia inteiro no chunk em construção, em vez de alcançar um vizinho que ainda não foi feito, não importa o sentido em que esteja girado; um maior que um chunk só é colocado onde o terreno ao redor já existe                                                                                                          |
| `belt`       | Um cluster que abrange vários chunks, para regiões de pedra                                                                                                                                                                                                                                                                                                                                            |
| `field`      | Veios calculados para todo bloco de uma vez, compartilhando sua forma com os grupos de dureza                                                                                                                                                                                                                                                                                                          |
| `vein`       | Um depósito calculado como um campo de ruído semeado ao redor de uma origem, como o Immersive Geology faz: cada chunk escreve sua própria fatia de todo veio cujo alcance de 24 blocos o toca, então nada se propaga em cascata, e `/rdplserver vein` pode dizer onde um veio estará antes que a terra seja feita. Usa `size`, `attempts`, `rarity` e a faixa de altura; `pattern` escolhe a aparência |
| `spring`     | Um fluido vazando de uma parede de caverna: colocado onde há rocha acima, abaixo e em três lados com um lado aberto, e posto para fluir                                                                                                                                                                                                                                                                |

### Tamanho e forma

*formas*

| Chave           | Usado por                                      | Valor                        | Padrão                             | O que faz                                                                                                                                                                      |
| --------------- | ---------------------------------------------- | ---------------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`          | todos                                          | uma das formas acima         | `cluster`                          | Qual forma                                                                                                                                                                     |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | int ou intervalo             | `6`, `32` em belt                  | Quão larga ela é                                                                                                                                                               |
| `height`        | plate, geode, basin, spire, vent, tree         | int ou intervalo             | `1`, `8` para geode, `5` para tree | Quão alta ou espessa ela é                                                                                                                                                     |
| `width`         | geode                                          | int ou intervalo             | `12`                               | A extensão total da bolsa                                                                                                                                                      |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                           | Sua pegada                                                                                                                                                                     |
| `slim`          | plate, largevein, nodule                       | booleano                     | `false`                            | `true`: Plate: uma camada mais fina. Largevein: ramos de um bloco só. Nodule: casca oca. `false`: a forma normal de cada uma                                                   |
| `hanging`       | spire, vent                                    | booleano                     | `false`                            | `true`: cresce para baixo a partir de um teto em vez de para cima a partir de um chão. `false`: cresce para cima a partir de um chão                                           |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                         | Como a largura diminui em direção à ponta. `straight` estreita de modo uniforme, `bell` mantém sua largura embaixo e depois cai, `needle` afina de imediato em uma ponta longa |
| `outline`       | geode                                          | nome de bloco                | nenhum                             | O bloco da crosta                                                                                                                                                              |
| `fill`          | geode                                          | nome de bloco                | nenhum                             | O que preenche o meio. Se omitido, o meio é oco                                                                                                                                |
| `middle`        | geode                                          | nome de bloco                | nenhum                             | Uma casca entre o corpo e `outline`, a calcita do geodo de ametista do jogo                                                                                                    |
| `budding`       | geode                                          | nome de bloco                | nenhum                             | Trocado pelos blocos do corpo voltados para o meio oco, como a ametista em brotamento faz. Precisa de `fill`                                                                   |
| `buddingChance` | geode                                          | 0.0 a 1.0                    | `0.083`                            | Quantos desses blocos do corpo brotam                                                                                                                                          |
| `crystal`       | geode                                          | nome de bloco                | nenhum                             | Crescido no oco ao lado de um bloco `budding`, como um aglomerado de ametista                                                                                                  |
| `crystalChance` | geode                                          | 0.0 a 1.0                    | `0.35`                             | Quantos desses pontos fazem crescer um                                                                                                                                         |
| `crack`         | geode                                          | 0.0 a 1.0                    | `0`                                | A chance de um geodo estar rachado: um tubo do meio para fora por todas as camadas em um lado, preenchido com `fill`. Os geodos de ametista do jogo usam `0.95`                |

### Posicionamento

*formas*

| Chave              | Usado por               | Valor                   | Padrão                   | O que faz                                                                                                                                                                                                                              |
| ------------------ | ----------------------- | ----------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | lista de nomes de bloco | nenhum                   | Sobre o que será colocado. Spire: o bloco em que a base deve se apoiar, ou do qual fica pendurada quando `hanging` é `true`. Uma entrada nomeia um bloco ou um estado, nas formas de um [alvo de substituição](#alvos-de-substituição) |
| `whole`            | spire, vent             | booleano                | `false`                  | `true`: é colocado só onde todos os seus blocos cabem. `false`: coloca os blocos que cabem e pula o resto                                                                                                                              |
| `seeSky`           | decoration              | booleano                | `true`                   | `true`: só coloca onde o céu é visível. `false`: o céu não precisa estar visível                                                                                                                                                       |
| `checkStay`        | decoration              | booleano                | `true`                   | `true`: só coloca onde o bloco sobreviveria. `false`: nenhuma verificação de sobrevivência é feita                                                                                                                                     |
| `stackHeight`      | decoration              | int ou intervalo        | `1`                      | Quantos empilhar um sobre o outro                                                                                                                                                                                                      |
| `scatterX`         | decoration, tree        | int                     | `8`                      | Quão longe ela vagueia para o lado                                                                                                                                                                                                     |
| `scatterY`         | decoration, tree        | int                     | `4`                      | Quão longe ela vagueia na vertical                                                                                                                                                                                                     |
| `scatterZ`         | decoration, tree        | int                     | `8`                      | Quão longe ela vagueia para o lado                                                                                                                                                                                                     |
| `rarity`           | qualquer                | int                     | nenhum (`400` para belt) | Uma colocação a cada tantos chunks. Em um belt isso espaça os belts; em qualquer outra forma ele controla a entrada inteira, de modo que apenas um chunk em tantos sorteia suas `attempts`. `field` o ignora                           |
| `rarityIsPerChunk` | qualquer                | booleano                | `false`                  | `true`: `rarity` é quantas colocações cada chunk recebe. `false`: `rarity` é uma colocação a cada este número de chunks, como acima                                                                                                    |

### Árvores

*formas*

| Chave    | Usado por | Valor         | Padrão  | O que faz                                                        |
| -------- | --------- | ------------- | ------- | ---------------------------------------------------------------- |
| `log`    | tree      | nome de bloco | nenhum  | O bloco do tronco                                                |
| `leaves` | tree      | nome de bloco | nenhum  | O bloco das folhas                                               |
| `vines`  | tree      | booleano      | `false` | `true`: pendura trepadeiras das folhas. `false`: sem trepadeiras |

Uma `tree` sem `log` ou `leaves` não gera nada, e avisa no log. Nomear uma `structure`, ou várias em `structures`, planta esse modelo em cada ponto em vez de fazer crescer uma, e então nenhum `log` ou `leaves` é necessário; uma árvore de modelo lê `turns`, `mirrors`, `integrity`, `lootTable` e `locateAs` exatamente como um `imprint` faz.

### Colocando modelos

*formas*

| Chave              | Usado por     | Valor                                     | Padrão   | O que faz                                                                                                                                                                                                                                                                                   |
| ------------------ | ------------- | ----------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | imprint, tree | `namespace:name`                          | nenhum   | O modelo a colocar                                                                                                                                                                                                                                                                          |
| `integrity`        | imprint, tree | 1 a 100                                   | `100`    | Porcentagem dos blocos do modelo que realmente aparecem                                                                                                                                                                                                                                     |
| `lootTable`        | imprint, tree | `namespace:path`                          | nenhum   | A tabela de saque de que todo baú dentro do modelo colocado é preenchido na primeira vez em que é aberto, e qualquer outro contêiner que aceite uma, entre eles uma shulker box ou um engradado de mod. Cobre `structure` e toda entrada de `structures`; cada baú sorteia sua própria seed |
| `respawn`          | imprint       | objeto                                    | nenhum   | Devolve o modelo colocado quando os jogadores o limpam. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                                                                                                                             |
| `structures`       | imprint, tree | lista                                     | nenhum   | Vários modelos para escolher, um colocado a cada vez. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para chances iguais. Substitui `structure`                                                                                                        |
| `turns`            | imprint, tree | lista                                     | qualquer | Em que sentido ele pode ser colocado: `none`, `quarter`, `half`, `threequarter`. As entradas podem carregar um `weight`. Se omitido, os quatro são igualmente prováveis                                                                                                                     |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | nenhum   | A rotação que uma entrada de objeto de `turns` nomeia, como em `{ "turn": "half", "weight": 2 }`                                                                                                                                                                                            |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | nenhum   | O espelhamento que uma entrada de objeto de `mirrors` nomeia, como em `{ "mirror": "leftright", "weight": 2 }`                                                                                                                                                                              |
| `mirrors`          | imprint, tree | lista                                     | nenhum   | Também o espelha: `none`, `leftright`, `frontback`, com `weight` opcional. Uma entrada que nomeia seu próprio peso é escrita `{ "mirror": "leftright", "weight": 2 }`, e uma entrada de `turns` da mesma forma com `turn`                                                                   |
| `at`               | imprint       | dois ints, x e z                          | nenhum   | Coloca exatamente uma vez nessas coordenadas de bloco na superfície, quando aquele chunk gera, em vez de por acaso. Veja [Estruturas em locais exatos](#estruturas-em-locais-exatos)                                                                                                        |
| `locateAs`         | imprint, tree | texto                                     | nenhum   | Registra toda estrutura que esta entrada coloca sob esse nome, para que `/rdplserver locate <name>` encontre a mais próxima. Veja [Encontrando estruturas colocadas](#encontrando-estruturas-colocadas)                                                                                     |

Para uma forma que nenhum tipo embutido cobre, `imprint` é o caminho: construa-a como um modelo `.nbt` e coloque-o, com `structures` para variá-lo, `turns` e `mirrors` para girá-lo e `integrity` para dissolvê-lo em algo mais áspero do que o arquivo que você desenhou.

### Estruturas em locais exatos

*formas*

Estruturas do vanilla são fixadas em pontos exatos com `structureAt` nas configurações de `terrain`, como entradas `structure=x,z`, uma por linha: `"structureAt": ["villages=1000,-500"]`. **O x e o z são coordenadas de bloco, não de chunk**, e a estrutura gera no chunk que contém esse bloco. Com `terrainAdaptation` dispondo as vilas como ruas de cidade, o poço de uma vila fixada fica naquele próprio bloco, ou o mais perto dele que seu distrito permitir quando o bloco está a poucos blocos da borda do distrito; outras estruturas, e vilas dispostas sem ele, começam onde o jogo as começaria naquele chunk. Uma entrada por instância desejada. Seu espaçamento, separação, distância mínima do spawn e verificações de terreno plano ficam todos de lado, então o ponto é responsabilidade do pacote, e duas fixações a menos de um chunk de distância põem duas estruturas no mesmo chunk. A estrutura se assenta no solo em seu chunk pelas regras de sempre depois de fundada.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| Configuração  | Tipo                     | Padrão | O que faz                                                                                                                                                                                                                                                                             |
| ------------- | ------------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | lista de `structure=x,z` | nenhum | Fixa uma estrutura do vanilla em um ponto exato, uma entrada por instância desejada. O x e o z são coordenadas de bloco, e a estrutura gera no chunk que contém esse bloco; seu espaçamento, separação, distância mínima do spawn e verificações de terreno plano ficam todos de lado |

Uma entrada `imprint` fixa da mesma forma com `"at": [x, z]` em sua forma, colocando exatamente uma vez nessas coordenadas na superfície quando aquele chunk gera, em vez de por acaso. Ela se combina com `locateAs`, então uma estrutura fixada também pode ser encontrada.

### Encontrando estruturas colocadas

*formas*

Uma entrada `imprint` com `"locateAs": "Crypt"` registra toda estrutura que ela coloca sob esse nome, e `/rdplserver locate Crypt` então aponta para a mais próxima, com o nome oferecido no autocompletar com Tab; `/rdplserver goto Crypt` leva você até lá. Apenas estruturas que já foram geradas podem ser encontradas, já que as estruturas de pacote são colocadas por acaso conforme os chunks são feitos, e não em uma grade que o jogo poderia prever. Os nomes vivem no save do mundo, então sobrevivem a reinicializações e funcionam em servidores. Um nome registrado assim também pode receber sua própria permissão com `gotoPlaceLevels`, de modo que um pacote decide quem pode ser levado às suas próprias estruturas separadamente das do vanilla.

### Chaves de campos e veios

*formas*

| Chave       | Usado por   | Valor                         | Padrão                  | O que faz                                                                                                                                                                                                                                           |
| ----------- | ----------- | ----------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | objeto                        | `{ "type": "speckle" }` | Como o campo é calculado. As mesmas chaves do `field` de um grupo de dureza, descritas em [O campo](03-blocks-and-items-2.md#o-campo): `speckle` com `chances` e `spread`, ou `seeded` com `cell`, `seeds`, `reach`, `arms` e `armReach`            |
| `threshold` | field, vein | 0.0 a 1.0                     | `0.5` (`0.4` para vein) | Quão forte o campo precisa estar em um bloco antes de ele ser colocado. Mais baixo preenche mais                                                                                                                                                    |
| `fade`      | field       | int                           | `0`                     | Esmaece a parte de cima da faixa em vez de terminá-la reta: nos últimos tantos blocos da faixa de altura, as chances de cada bloco ser colocado diminuem passo a passo, o mesmo visual que o motor dá a `deepStone` onde ele encontra o mundo acima |
| `pattern`   | vein        | `default`, `banded` ou `tube` | `default`               | A aparência do depósito: uma bolha deformada, camadas empilhadas a cada poucos blocos, ou tubos ocos serpenteando pela rocha                                                                                                                        |
| `density`   | vein        | 0.0 a 1.0                     | `1.0`                   | A parcela dos blocos qualificados que são realmente colocados, uma moeda por bloco                                                                                                                                                                  |
| `rich`      | vein        | nome de bloco                 | nenhum                  | Colocado de `richAt` para cima na faixa do campo acima de `threshold`, o coração do depósito, no lugar dos blocos da entrada                                                                                                                        |
| `poor`      | vein        | nome de bloco                 | nenhum                  | Colocado nos dois quintos inferiores dessa faixa, a franja, no lugar dos blocos da entrada; o meio são os blocos da própria entrada. Qualquer camada omitida coloca ali os blocos da entrada                                                        |
| `richAt`    | vein        | 0.0 a 1.0                     | `0.88`                  | Onde a camada rica começa nessa faixa: `0.88` mantém o bloco rico no oitavo mais forte do depósito, um número menor engorda o núcleo rico, `1.0` não deixa nenhum bloco rico                                                                        |
| `poorAt`    | vein        | 0.0 a 1.0                     | `0.4`                   | Onde os blocos da própria entrada começam: abaixo disso o bloco `poor` é colocado, então `0.4` dá uma franja dos dois quintos inferiores e `0.0` não deixa franja pobre. Limitado a `richAt`                                                        |

Um veio `field` é a única forma que você descreve em vez de escolher. Ele roda a mesma malha que os grupos de dureza usam, então `seeded` com alguns braços dá nós com tentáculos alcançando seus vizinhos, que é um veio e não uma bolha, e `threshold` decide quanto dele é sólido o bastante para ser colocado:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

As chaves vão em um objeto `field` próprio, não ao lado de `type`, já que `type` na forma já diz `field`.

### Cinturões

*formas*

Um `belt` é uma bola muito maior que um chunk, usada para regiões de pedra e não para veios de minério. Seu `radius` é o tamanho da bola (padrão 32), e cada chunk calcula por si mesmo onde as bolas próximas começam, a partir da seed do mundo e do nome da própria entrada, então um belt sai inteiro não importa como os chunks sejam gerados e nada nunca é escrito em um chunk vizinho.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Um belt ignora `attempts` e `spread`, já que é colocado por chunk e não por tentativa. `minHeight` e `maxHeight` são a faixa em que os centros ficam, e a bola alcança `radius` além dessa faixa. `replace` decide o que ele consome, `biomes` e os limites de temperatura e chuva são verificados no centro, então um belt aparece por inteiro ou não aparece, em vez de ser cortado na borda de um bioma.

O custo cresce com o cubo de `radius`, e uma `rarity` baixa o multiplica, então comece pelos padrões e aumente o raio devagar.

### Campos

*formas*

Um `field` não coloca nada em um ponto e coloca tudo de uma vez. Em vez de escolher um local e construir uma forma ao redor dele, ele faz uma pergunta a cada bloco do chunk, entre `minHeight` e `maxHeight`, e coloca onde a resposta for no mínimo `threshold`. A pergunta é a mesma que os grupos de dureza fazem, então os dois descrevem os mesmos veios, e um pacote pode criar um grupo e uma entrada que concordam entre si.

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

| Chave       | Obrigatória | Valor     | Padrão | O que faz                                                                              |
| ----------- | ----------- | --------- | ------ | -------------------------------------------------------------------------------------- |
| `threshold` | não         | 0.0 a 1.0 | `0.5`  | Qual a intensidade que o campo precisa ter para que um bloco seja colocado             |
| `field`     | sim         | objeto    | nenhum | O mesmo objeto que um grupo de dureza aceita, com os mesmos tipos `speckle` e `seeded` |

Um `threshold` baixo aproveita a maior parte do campo e gera filões amplos; um alto aproveita só o centro de cada aglomerado e gera bolsões pequenos e espalhados. Com `speckle` você obtém muitos pontinhos minúsculos; com `seeded`, manchas mais arredondadas ou, quando ganha braços, nós com ramificações se estendendo entre eles.

Como um belt, um campo ignora `attempts` e `spread`, já que é consultado por chunk e não por tentativa, e nunca escreve em um chunk vizinho. Ele é calculado a partir da seed do mundo e do nome da própria entrada, então a mesma seed sempre gera os mesmos veios, e duas entradas com nomes diferentes nunca coincidem. `replace`, `adjacent`, `biomes` e os limites de clima se aplicam normalmente.

## Dispersões

*gerando o mundo*

Um bloco `spread` com um `type`.

Todas as chaves, mostradas de uma só vez. Um arquivo real escreve apenas as de que precisa. Uma chave marcada para um tipo é lida somente por esse tipo.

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

| Tipo        | Onde coloca as coisas                                           |
| ----------- | --------------------------------------------------------------- |
| `even`      | Em qualquer ponto entre as alturas, de forma uniforme. O padrão |
| `centered`  | Ponderado em torno de uma altura, rareando com a distância      |
| `sprawl`    | Veios fractais que abrangem uma faixa de altura                 |
| `terrain`   | Acompanhando a superfície                                       |
| `cavern`    | No piso ou no teto das cavernas                                 |
| `submerged` | Debaixo d'água ou de outro fluido                               |

| Chave               | Usado por | Valor                    | Padrão                         | O que faz                                                                                                                                                                                                                                                          |
| ------------------- | --------- | ------------------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`              | todos     | uma das dispersões acima | `even`                         | Qual dispersão                                                                                                                                                                                                                                                     |
| `center`            | centered  | int                      | ponto médio da faixa de altura | A altura em torno da qual se concentra                                                                                                                                                                                                                             |
| `range`             | centered  | int                      | metade da faixa de altura      | Até onde se estende a partir dessa altura                                                                                                                                                                                                                          |
| `smoothness`        | centered  | 1 a 8                    | `2`                            | Quantos sorteios de `range` são somados. A faixa alcança cerca de `range` vezes metade deste número a partir de `center`, então cada sorteio a alarga, e mais veios se juntam perto de `center` dentro dela. No padrão `2`, a faixa alcança `range` para cada lado |
| `veinHeight`        | sprawl    | int                      | a faixa de altura              | A altura de um veio                                                                                                                                                                                                                                                |
| `veinDiameter`      | sprawl    | int                      | `12`                           | A largura de um veio                                                                                                                                                                                                                                               |
| `verticalDensity`   | sprawl    | 1 a 100                  | `16`                           | O quão maciço é na vertical                                                                                                                                                                                                                                        |
| `horizontalDensity` | sprawl    | 1 a 100                  | `32`                           | O quão maciço é na horizontal                                                                                                                                                                                                                                      |
| `offsetMin`         | terrain   | int                      | `0`                            | Menor deslocamento em relação à superfície                                                                                                                                                                                                                         |
| `offsetMax`         | terrain   | int                      | `offsetMin`                    | Maior deslocamento em relação à superfície                                                                                                                                                                                                                         |
| `ceiling`           | cavern    | booleano                 | `false`                        | `true`: fixar no teto da caverna em vez de no piso. `false`: fixar no piso                                                                                                                                                                                         |

## Mapas de estruturas

*gerando o mundo*

Um mapa de estruturas compõe modelos em uma única construção nomeada sobre uma grade, muito além do limite de 48 blocos de um único arquivo `.nbt`. Cada camada é desenhada como linhas de caracteres isolados, um caractere por célula, e se empilha uma altura de célula acima da camada anterior. No máximo 8 camadas de 8 por 8 células, o que, com a célula padrão de 32, dá 256 blocos de lado.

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

Um mapa também pode afundar sob o terreno e preencher os spawners e os baús que seus modelos contêm:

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

| Configuração             | Tipo                     | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------ | ------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cell`                   | número                   | `32`    | O passo da grade em blocos, até 48. Um modelo menor que a célula fica no canto da célula, de modo que peças de tamanho total se encaixam sem emendas                                                                                                                                                                                                                                                         |
| `ground`                 | número                   | `0`     | Qual camada assenta na superfície do terreno. As camadas anteriores cavam para baixo, e é assim que uma construção ganha porões                                                                                                                                                                                                                                                                              |
| `at`                     | dois números             | nenhum  | Fixa uma cópia em coordenadas exatas de bloco, como `structureAt` fixa uma vila                                                                                                                                                                                                                                                                                                                              |
| `spacing`                | número                   | `0`     | Espalha cópias em uma grade com essa quantidade de chunks de distância, com variação sorteada a partir da seed do mundo. `0` não espalha nenhuma, então um mapa só com `at` constrói exatamente uma vez                                                                                                                                                                                                      |
| `chance`                 | número                   | `100`   | A porcentagem dos pontos da grade que constroem uma cópia                                                                                                                                                                                                                                                                                                                                                    |
| `depth`                  | número ou dois números   | nenhum  | Afunda a construção sob o terreno: o piso da camada `ground` fica esta quantidade de blocos abaixo da superfície amostrada, em vez de ficar nela. Dois números são um mínimo e um máximo, e cada cópia sorteia o seu a partir da semente do mundo. Vale para as cópias que o mapa espalha ou fixa com `at`; um mapa que uma vila ou uma cidade posiciona continua assentando a camada `ground` na superfície |
| `spawners`               | lista de ids de entidade | nenhum  | O mob de cada spawner dos modelos do mapa que foi salvo sem nenhum ou apenas com um porco. Uma entrada pode levar um peso, como `id=2`; um spawner salvo com um mob que não seja um porco o mantém. Um id que nada registra (a variante de entidade de um pacote enquanto `vanillaClients` é `true`) fica fora do sorteio                                                                                    |
| `loot`                   | id de tabela de saque    | nenhum  | A tabela de saque de cada baú e baú armadilhado dos modelos do mapa que foi salvo sem tabela de saque e sem itens; um baú salvo com qualquer um dos dois o mantém                                                                                                                                                                                                                                            |
| `respawn`                | objeto                   | nenhum  | Devolve a construção quando os jogadores a limpam. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                                                                                                                                                                                                                                                   |
| `dimensions`             | lista de ids de dimensão | todas   | Onde o mapa pode ser construído, incluindo as dimensões do próprio pacote                                                                                                                                                                                                                                                                                                                                    |
| `dimensionsAreBlacklist` | true/false               | `false` | `true`: `dimensions` nomeia as dimensões a pular. `false`: nomeia as únicas em que construir                                                                                                                                                                                                                                                                                                                 |
| `biomes`                 | lista de ids de bioma    | todos   | Biomas em que o mapa pode ser construído, verificados no meio da sua área. Um nome sem namespace corresponde ao bioma desse nome em qualquer namespace, e `#` indica uma tag de bioma                                                                                                                                                                                                                        |
| `biomeTypes`             | lista de texto           | todos   | Tipos de bioma (`FOREST`, `SANDY`, `OCEAN`) em que o mapa pode ser construído, somados a `biomes`                                                                                                                                                                                                                                                                                                            |
| `biomesAreBlacklist`     | true/false               | `false` | `true`: `biomes` e `biomeTypes` são os a evitar. `false`: são os a usar                                                                                                                                                                                                                                                                                                                                      |
| `minDistanceFromSpawn`   | número                   | `0`     | Nenhuma cópia é construída mais perto do que essa quantidade de blocos do spawn do mundo                                                                                                                                                                                                                                                                                                                     |
| `noOceans`               | true/false               | `false` | `true`: nenhuma cópia é construída onde o meio da área é um bioma oceânico                                                                                                                                                                                                                                                                                                                                   |
| `layers`                 | lista                    | nenhum  | As camadas, de baixo para cima, cada uma com um `palette` e um `map`                                                                                                                                                                                                                                                                                                                                         |

Uma paleta nomeia modelos pela chave de registro, a partir do `<namespace>/structures/` de um pacote.

| Valor                                       | O que faz                                                                                                                                                                             |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | Toda célula `a` dessa camada coloca este modelo                                                                                                                                       |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Cada célula `a` sorteia da lista por peso, a partir da seed do mundo e da posição da célula, de modo que duas cópias da construção diferem, mas o mesmo mundo sempre constrói a mesma |
| `.`                                         | Uma célula vazia, nada é colocado                                                                                                                                                     |

Cada cópia sorteia uma das quatro orientações a partir da seed do mundo e a construção inteira gira junto, modelos incluídos, de modo que paredes que se encontram entre células continuam se encontrando; um mapa gira, mas nunca é espelhado. A camada do solo assenta na superfície do terreno amostrada sob o meio da construção, e o mapa inteiro compartilha essa única altura. Um mapa espalhado é, para o jogo, uma estrutura por si só, colocada por meio de um conjunto de estruturas escrito para você, de modo que cada chunk constrói apenas a sua fatia da grade e uma construção que abrange muitos chunks surge sem geração em cascata, em qualquer ordem em que os chunks carreguem. Um [terreno de vila](#terrenos-de-vilas) do tipo `template` também pode nomear um mapa como seu `structure`, o que faz do composto um prédio da cidade.

Um mapa escava o terreno: cada bloco que um modelo contém, ar incluído, substitui o que havia ali, enquanto uma célula vazia ou o espaço ao redor de um modelo menor continua sólido, então dê a cada sala o seu ar no modelo e a um poço as suas células até a superfície.

## Estruturas que reaparecem

*gerando o mundo*

Uma estrutura pode voltar depois que os jogadores a limparam: seus baús são reabastecidos, seus spawners são reiniciados, seus mobs retornam e paredes quebradas podem ser reconstruídas. Adicione um objeto `respawn` a um mapa de estruturas, a uma região de cavernas, a um terreno de vila ou ao `shape` de uma entrada de worldgen `imprint`.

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

| Configuração     | Tipo       | Padrão    | O que faz                                                                                                                                                                                                                              |
| ---------------- | ---------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | número     | nenhum    | Segundos de um reinício até o seguinte, contados desde que a estrutura foi construída. Mínimo `10`; `0` desliga a reaparição. Obrigatório                                                                                              |
| `playerDistance` | número     | `64`      | Nenhum reinício acontece enquanto um jogador estiver a menos desta quantidade de blocos da estrutura, até `256`; tenta de novo 15 segundos depois                                                                                      |
| `loot`           | texto      | `emptied` | Quais baús são reabastecidos com a tabela de saque com que foram construídos, como listado abaixo                                                                                                                                      |
| `spawners`       | booleano   | `true`    | `true`: coloca cada spawner de volta como foi construído, com mob e tempos. `false`: os spawners não são recolocados                                                                                                                   |
| `mobs`           | booleano   | `true`    | `true`: coloca de volta os mobs que o modelo contém. Só para imprint e regiões de cavernas. `false`: os mobs não são recolocados                                                                                                       |
| `mobCap`         | número     | `0`       | O máximo de tipos de mob do modelo vivos na estrutura depois de um reinício, até `64`. `0` é quantos o modelo contiver                                                                                                                 |
| `rebuild`        | texto      | `none`    | Quais blocos são colocados de volta, como listado abaixo                                                                                                                                                                               |
| `keepPortals`    | true/false | `false`   | `true`: uma reconstrução deixa sozinhos todos os blocos de portal e de portway que estão na estrutura, para que um portão colocado nela sobreviva. Vale para mapas de estrutura, vilarejos, impressões, regiões de caverna e masmorras |
| `skipClaimed`    | true/false | `false`   | `true`: nenhuma reinicialização acontece enquanto algum chunk que a estrutura cobre estiver reivindicado por um jogador ou equipe; ela tenta de novo 15 segundos depois                                                                |

| Valor               | O que faz                                                                                                                                |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Os baús ficam como estão                                                                                                                 |
| `loot: "emptied"`   | Só um baú sem nada dentro é reabastecido; um que ainda tenha itens os mantém                                                             |
| `loot: "all"`       | Todo baú é esvaziado e reabastecido                                                                                                      |
| `rebuild: "none"`   | Nenhum bloco é colocado de volta                                                                                                         |
| `rebuild: "broken"` | Um bloco do modelo só é colocado de volta onde agora há ar ou algo substituível, para que as construções dos jogadores sejam preservadas |
| `rebuild: "full"`   | Todo bloco do modelo é colocado de novo, por cima do que estiver ali                                                                     |

Só reabastecem os baús que tinham uma tabela de saque quando a estrutura foi construída. Um reinício espera até que todos os chunks cobertos pela estrutura estejam carregados e nunca carrega nem gera um chunk; uma estrutura em terreno descarregado reinicia quando um jogador voltar a se aproximar dela. Estruturas construídas antes de o pacote adicionar `respawn` não são acompanhadas. Tudo roda no servidor, então os jogadores não precisam ter nada instalado.

## Dungeons procedurais

*geração do mundo*

Um dungeon é um edifício subterrâneo de vários níveis, feito de salas, corredores e poços. O mod o planeja a partir da seed do mundo em vez de montá-lo a partir de modelos, então a mesma seed gera o mesmo dungeon. Cada chunk escreve apenas a sua parte do dungeon, e um chunk nunca carrega nem gera um vizinho para terminar a sua parte. A RDPL não traz nenhum tema de dungeon, então um pacote precisa fornecer pelo menos um, senão os seus dungeons não colocam nada. A aparência, os mobs e o saque de um dungeon vêm todos do tema.

`<namespace>/dungeons/*.json` para dungeons, `<namespace>/dungeonthemes/*.json` para temas

### Arquivo do dungeon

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

| Chave                    | Tipo                               | Padrão                           | O que faz                                                                                                                                                                                                                                                   |
| ------------------------ | ---------------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                         | `false`                          | `true`: o dungeon também é construído em chunks salvos antes de ele existir, quando a configuração `retrogen` está ligada. Cada chunk o registra com um token próprio, e um chunk que um mapa de estruturas reivindica é pulado. Veja [Retrogen](#retrogen) |
| `name`                   | texto                              | o nome do arquivo                | Nome nos logs                                                                                                                                                                                                                                               |
| `themes`                 | lista de `id` ou `id=peso`         | nenhum, obrigatório              | O conjunto de temas. Cada local sorteia um tema dele. Um tema que o bioma, a dimensão ou a altura do local recusa fica de fora. Se nenhum sobrar, o local não recebe dungeon                                                                                |
| `dimensions`             | lista de ids de dimensão           | o Overworld                      | Dimensões em que o dungeon pode gerar                                                                                                                                                                                                                       |
| `dimensionsAreBlacklist` | true/false                         | `false`                          | `true`: transforma `dimensions` na lista de dimensões a evitar. `false`: `dimensions` é a lista de dimensões permitidas                                                                                                                                     |
| `chance`                 | 1 a 100                            | `75`                             | Percentual de locais que têm um dungeon, sorteado uma vez por local a partir da seed do mundo                                                                                                                                                               |
| `minDistance`            | 0 a 100000 blocos                  | `600`                            | Menor distância entre dois locais deste dungeon, ou do seu `group`, medida no maior entre x e z                                                                                                                                                             |
| `group`                  | texto                              | o id próprio do dungeon          | Dungeons do mesmo grupo mantêm os locais afastados pelo maior `minDistance` do grupo                                                                                                                                                                        |
| `minDistanceFromSpawn`   | 0 a 100000 blocos                  | `0`                              | Um local tão perto do spawn do mundo é recusado                                                                                                                                                                                                             |
| `noOceans`               | true/false                         | `true`                           | `true`: recusa um local cujo bioma central é um oceano. `false`: um local com oceano no centro é permitido                                                                                                                                                  |
| `biomes`                 | lista de ids de bioma              | nenhum                           | Filtro de bioma, como nas entradas de worldgen                                                                                                                                                                                                              |
| `biomeTypes`             | lista de tipos de bioma            | nenhum                           | Filtro de bioma por palavra de tipo, como `ocean` ou `river`. Os temas acrescentam os próprios filtros                                                                                                                                                      |
| `biomesAreBlacklist`     | true/false                         | `false`                          | `true`: transforma `biomes` e `biomeTypes` nos biomas a evitar. `false`: `biomes` e `biomeTypes` são os biomas permitidos                                                                                                                                   |
| `at`                     | `[x, z]`, ou uma lista deles       | nenhum                           | Fixa um dungeon em coordenadas de bloco exatas. Pula `chance`, `minDistance` e o filtro de bioma, do mesmo jeito que `at` fixa um mapa de estruturas                                                                                                        |
| `locateAs`               | texto                              | nenhum                           | Registra cada local sob este nome, para que `/locate <nome>` encontre um. Funciona antes de o chunk ser gerado                                                                                                                                              |
| `sizes`                  | lista de objetos de tamanho        | os quatro tamanhos embutidos     | O sorteio de tamanho de cada local. Veja a tabela de tamanhos                                                                                                                                                                                               |
| `shrink`                 | 0 a 100 por cento                  | `0`                              | O campo de cada nível é esta porcentagem mais estreito que o de cima, até um mínimo de metade da pegada                                                                                                                                                     |
| `surfaceBuffer`          | 0 a 64 blocos                      | `7`                              | Cobertura sólida entre o teto do nível de cima e a superfície                                                                                                                                                                                               |
| `minY`                   | y do bloco                         | o piso do mundo                  | O piso mais baixo que um nível pode ter. Níveis que não cabem mais não são construídos                                                                                                                                                                      |
| `levelHeight`            | `[min, max]`, 4 a 64               | `[5, 8]`                         | Altura em blocos de um nível, do piso ao teto. A altura sorteada é por nível. Os cômodos são limitados a ela menos 2                                                                                                                                        |
| `roomSize`               | `[min, max]`, 3 a 64               | `[5, 15]`                        | Faixa de largura e profundidade dos cômodos. Um mínimo abaixo da largura do corredor mais 2 sobe para esse valor, e o log avisa                                                                                                                             |
| `corridor`               | `{ "width", "height" }`            | `{ 3, 3 }`                       | Tamanho das ligações entre cômodos. A largura vai de 1 a 5. A altura vai de 2 até o `levelHeight` mais baixo menos 2                                                                                                                                        |
| `loops`                  | 0 a 100 por cento                  | `25`                             | Ligações extras entre cômodos além da árvore de cobertura, como parcela dos pares de vizinhos possíveis                                                                                                                                                     |
| `rolls`                  | objeto de elemento para grau       | nenhum                           | Graus para os 13 sorteios, listados abaixo. Sorteado uma vez por dungeon. Um sorteio omitido é `none`                                                                                                                                                       |
| `roomKinds`              | lista de objetos de tipo de cômodo | um `hall`                        | Os cômodos tipados e os seus pesos. Veja Tipos de cômodo                                                                                                                                                                                                    |
| `entrance`               | objeto                             | `{ "types": ["simple"] }`        | Como o dungeon chega à superfície. Veja Entrada, chefe e poços                                                                                                                                                                                              |
| `boss`                   | objeto                             | nenhum                           | O cômodo do chefe. Veja Entrada, chefe e poços                                                                                                                                                                                                              |
| `shafts`                 | lista de `type` ou `type=peso`     | `ladder`                         | Os tipos de ligação entre níveis: `ladder`, `spiral` e `stairs`                                                                                                                                                                                             |
| `difficulty`             | nome de predefinição ou objeto     | `"norm"`                         | Quantos cômodos têm mobs, como os tiers sobem e com que frequência aparecem os spawners. Veja a tabela de predefinições                                                                                                                                     |
| `support`                | objeto, `true` ou `false`          | `{ "depth": 8 }`                 | Até que profundidade uma coluna é preenchida abaixo de um piso sobre ar ou líquido. `false` desliga a passagem                                                                                                                                              |
| `decay`                  | objeto                             | `{ "base": 15, "perDepth": 20 }` | Força dos blocos de deterioração: `base` é o início e `perDepth` soma com a profundidade. Cada um vai de 0 a 100                                                                                                                                            |
| `levelRules`             | lista                              | nenhum                           | Substituições por profundidade. Veja Regras de profundidade                                                                                                                                                                                                 |
| `respawn`                | objeto                             | nenhum                           | O mesmo objeto de Estruturas que reaparecem. Vale para o dungeon inteiro                                                                                                                                                                                    |

Os objetos de tamanho definem a forma de cada tamanho. As chaves de um tamanho são:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Chave         | Tipo                  | Padrão                             | O que faz                                                                                                                                                                                                                                                                           |
| ------------- | --------------------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto                 | `size` e a sua posição             | Nome nos logs                                                                                                                                                                                                                                                                       |
| `weight`      | 1 a 1000000           | `1`                                | A parcela do tamanho no sorteio de tamanhos                                                                                                                                                                                                                                         |
| `footprint`   | 48 a 176 blocos       | `112`                              | Lado do campo quadrado onde os níveis ficam                                                                                                                                                                                                                                         |
| `levels`      | `[min, max]`, 1 a 64  | `[4, 7]`                           | Quantidade de níveis, sorteada uniformemente                                                                                                                                                                                                                                        |
| `rooms`       | `[min, max]`, 1 a 400 | `[15, 30]`                         | Cômodos por nível, sorteados uniformemente                                                                                                                                                                                                                                          |
| `maxRoomSize` | 3 to 64               | o máximo de `roomSize` da masmorra | Maior largura ou profundidade de um cômodo comum neste tamanho. Não pode passar do máximo de `roomSize` da masmorra; abaixo do mínimo dela, é ignorado. Cômodos de modelo e o `size` de um chefe mantêm o próprio tamanho, e um tipo de cômodo cujo `minSize` é maior vira um salão |

Uma predefinição de dificuldade define os padrões do lado dos mobs de um dungeon. Um objeto pode nomear um `preset` como base e depois alterar qualquer uma das chaves abaixo.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Predefinição ou chave | Spawners | Promover | Tier máximo | Tier do nó | Tier do chefe | Blocos por spawner | Mobs na entrada |
| --------------------- | -------- | -------- | ----------- | ---------- | ------------- | ------------------ | --------------- |
| `baby`                | 30       | 0        | 0           | 0          | 0             | 371                | `false`         |
| `noob`                | 40       | 10       | 1           | 1          | 1             | 248                | `false`         |
| `norm`                | 50       | 20       | 1           | 1          | 2             | 180                | `false`         |
| `hard`                | 60       | 30       | 2           | 2          | 3             | 136                | `true`          |
| `nuts`                | 70       | 50       | 2           | 2          | 4             | 50                 | `true`          |

Cada chave que um objeto deixa de fora vem da sua predefinição, e de `norm` quando ele não nomeia nenhuma. Os tiers vão de 0 para `common` até 4 para `boss`.

| Chave              | Tipo                 | Padrão          | O que faz                                                                                                                                                                                    |
| ------------------ | -------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | nome de predefinição | `norm`          | A predefinição que as outras chaves alteram                                                                                                                                                  |
| `spawners`         | 0 a 100              | da predefinição | Percentual de cômodos que recebem mobs                                                                                                                                                       |
| `promote`          | 0 a 100              | da predefinição | Chance percentual, a cada passo, de o tier de mob de um cômodo subir um                                                                                                                      |
| `maxTier`          | 0 a 4                | da predefinição | Tier mais alto a que a promoção eleva um cômodo comum; nenhum cômodo do nível mais fundo fica abaixo da metade, arredondada para baixo, e os níveis acima sobem em direção a isso, em passos |
| `nodeTier`         | 0 a 4                | da predefinição | Tier mais baixo dos cômodos onde vários caminhos se encontram                                                                                                                                |
| `bossTier`         | 0 a 4                | da predefinição | Tier mais alto a que a promoção eleva esses cômodos de encontro; o cômodo do chefe pega o tier do mob do chefe                                                                               |
| `blocksPerSpawner` | 1 a 100000           | da predefinição | Densidade de spawners, em blocos de dungeon por spawner                                                                                                                                      |
| `entranceMobs`     | true ou false        | da predefinição | `true`: o cômodo de entrada recebe mobs quando o seu tipo não define uma quantidade de spawners. `false`: não recebe nenhum nesse caso                                                       |

Os 13 sorteios nomeiam cada um uma característica. Um grau define a chance de a característica aparecer, como mostra a tabela a seguir.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Sorteio       | O que controla                                                                                                                           |
| ------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Um cômodo pode abrir um buraco até a superfície                                                                                          |
| `liquids`     | Poças em fossos e em alguns cômodos                                                                                                      |
| `subrooms`    | Paredes divisórias que partem um cômodo em dois                                                                                          |
| `islands`     | Ilhas em pé nos fossos                                                                                                                   |
| `pillars`     | Pilares nos cômodos                                                                                                                      |
| `symmetry`    | Um gêmeo espelhado de um pilar ou de uma poça                                                                                            |
| `variability` | Um cômodo pode escolher outra variante de bloco do seu tema                                                                              |
| `degeneracy`  | Quanto de deterioração os blocos do cômodo recebem                                                                                       |
| `complexity`  | Quantas características cada cômodo tenta ter                                                                                            |
| `vertical`    | Quanto variam as alturas dos cômodos dentro de um nível, e com que frequência um cômodo afunda um ou dois blocos abaixo do piso do nível |
| `entrances`   | Poços extras de outros cômodos do nível de cima até a superfície, usados quando `entrance.extra` não está definido                       |
| `fences`      | Cercas em volta de fossos e buracos                                                                                                      |
| `naturals`    | Um salão de caixa simples vira um cômodo de caverna                                                                                      |

| Grau     | Chance |
| -------- | ------ |
| `none`   | 0      |
| `few`    | 10     |
| `some`   | 30     |
| `plenty` | 50     |
| `heaps`  | 90     |
| `always` | 100    |

Um grau também pode ser escrito como um objeto de pesos, como `{ "none": 5, "few": 30 }`, que sorteia um grau por dungeon pelo peso. Um objeto só com zeros é um erro e é ignorado.

### Tipos de cômodo

Os tipos de cômodo definem o que cada cômodo guarda. Um dungeon sem `roomKinds` recebe um único tipo `hall` simples.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Chave                  | Tipo                                               | Padrão                        | O que faz                                                                                                                                                                               |
| ---------------------- | -------------------------------------------------- | ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | texto                                              | obrigatório                   | O nome nos logs. `hall` é o cômodo simples                                                                                                                                              |
| `weight`               | 1 a 1000000                                        | `1`                           | A parcela do tipo no sorteio de cada cômodo                                                                                                                                             |
| `minLevel`, `maxLevel` | 0 a 64                                             | qualquer nível                | Os níveis em que pode aparecer, contando do topo a partir de 0                                                                                                                          |
| `maxPerDungeon`        | 0 a 100000                                         | nenhum                        | O máximo de cômodos deste tipo em um dungeon. Aplicado no planejamento, então o limite vale exatamente                                                                                  |
| `maxPerLevel`          | 0 a 100000                                         | nenhum                        | O máximo de cômodos deste tipo em um nível                                                                                                                                              |
| `minSize`              | `[x, z]`                                           | o mínimo do tamanho do cômodo | A menor pegada que o tipo precisa. Um cômodo em um espaço pequeno demais cai para `hall`                                                                                                |
| `height`               | `[min, max]`, 3 a 64                               | a altura do nível menos 2     | Altura interna do cômodo                                                                                                                                                                |
| `shapes`               | lista de `type` ou `type=peso`                     | `box`                         | A forma do cômodo: `box`, `pillared`, `ring`, `pit`, `cross` ou `cave`                                                                                                                  |
| `templates`            | lista de `id` ou `id=peso`                         | nenhum                        | Modelos de estrutura para este tipo. Cada cômodo do tipo sorteia um. Veja Modelos em dungeons                                                                                           |
| `yOffset`              | -64 a 64                                           | `0`                           | Quanto acima do piso do nível fica a linha 0 do modelo                                                                                                                                  |
| `turns`                | lista de `none`, `quarter`, `half`, `threequarter` | qualquer                      | As rotações que um modelo pode fazer, como num imprint                                                                                                                                  |
| `decor`                | lista de nomes de decoradores                      | nenhum                        | Os decoradores do tema a rodar no cômodo. Veja Decoradores do tema                                                                                                                      |
| `mobs`                 | texto                                              | `common`                      | O tier de mob ou o grupo de spawn do tema para os spawners do cômodo                                                                                                                    |
| `loot`                 | texto                                              | `basic`                       | O conjunto de saque do tema para os baús do cômodo                                                                                                                                      |
| `spawners`             | 0 a 100 por cento, ou `[min, max]`                 | de `difficulty`               | Spawners por cômodo. Um número é uma chance, e um par é uma faixa de quantidade                                                                                                         |
| `chests`               | 0 a 100 por cento, ou `[min, max]`                 | de `difficulty`               | Baús por cômodo, nas mesmas formas de `spawners`                                                                                                                                        |
| `rolls`                | objeto                                             | os sorteios do dungeon        | Substituições de grau só para este tipo                                                                                                                                                 |
| `decay`                | 0 a 100 por cento, ou true/false                   | `0`                           | Percentual somado à força de deterioração nos cômodos deste tipo. Em um tipo com modelo, `true` deixa a deterioração atingir os blocos do próprio modelo, o que por padrão não acontece |
| `node`                 | true/false                                         | `false`                       | `true`: marca o cômodo como um nó, que recebe um tier de mob mais alto e um baú a mais. `false`: o cômodo não é um nó                                                                   |

### Entrada, chefe e poços

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Chave                       | Tipo                                                  | Padrão                                    | O que faz                                                                                                                                   |
| --------------------------- | ----------------------------------------------------- | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | lista de `simple`, `spiral` ou `toproom`, com `=peso` | `simple`                                  | Como o topo do dungeon chega à superfície                                                                                                   |
| `entrance.topRoomTemplates` | lista de `id` ou `id=peso`                            | nenhum, um prédio procedural ou uma ruína | Modelos para um cômodo de topo. Usados com `toproom`                                                                                        |
| `entrance.extra`            | grau (veja a tabela de sorteios)                      | o sorteio `entrances`                     | A chance de um segundo poço de outros cômodos do nível de cima até a superfície                                                             |
| `boss.templates`            | lista de `id` ou `id=peso`                            | nenhum                                    | Modelos para o cômodo do chefe                                                                                                              |
| `boss.size`                 | `[min, max]`, 3 a 64                                  | nenhum                                    | Pegada do cômodo do chefe                                                                                                                   |
| `boss.height`               | `[min, max]`, 3 a 64                                  | nenhum                                    | Altura interna do cômodo do chefe                                                                                                           |
| `boss.mob`                  | nome de tier ou de grupo de spawn                     | `boss`                                    | Os mobs do spawner do cômodo do chefe                                                                                                       |
| `boss.loot`                 | nome de conjunto de saque                             | `boss`                                    | O conjunto de saque do único baú do cômodo do chefe                                                                                         |
| `boss.decor`                | lista de nomes de decorador                           | nenhum                                    | Os decoradores do tema que rodam no cômodo do chefe, como `decor` faz em um tipo de cômodo. Não rodam em um cômodo do chefe feito de modelo |
| `boss.count`                | 1 a 16                                                | `1`                                       | Spawners no cômodo do chefe                                                                                                                 |
| `shafts`                    | lista de `type` ou `type=peso`                        | `ladder`                                  | O tipo de ligação entre dois níveis: `ladder`, `spiral` ou `stairs`                                                                         |

Um dungeon sem `boss` não tem cômodo do chefe: todo cômodo do nível mais baixo é um cômodo comum.

### Regras de profundidade

Uma regra de nível altera algumas chaves para os níveis a partir de uma profundidade dada para baixo. `fromDepth` vai de 0.0 no nível de cima a 1.0 no nível de baixo. Vale a última regra em ou acima da profundidade do nível, uma chave de cada vez.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Chave        | Tipo                               | Padrão            | O que faz                                                                                        |
| ------------ | ---------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------ |
| `fromDepth`  | 0.0 a 1.0                          | obrigatório       | A profundidade em que a regra começa. Uma regra sem ela, ou fora da faixa, fica de fora          |
| `theme`      | id de tema                         | o tema do dungeon | O tema para estes níveis                                                                         |
| `rolls`      | objeto                             | nenhum            | Substituições de grau para estes níveis                                                          |
| `difficulty` | nome de predefinição ou objeto     | nenhum            | Uma dificuldade para estes níveis                                                                |
| `decay`      | objeto                             | nenhum            | Um objeto de deterioração para estes níveis                                                      |
| `lootBonus`  | número                             | nenhum            | Somado a cada nível de baú nestes níveis                                                         |
| `roomKinds`  | lista de objetos de tipo de cômodo | nenhum            | Tipos de cômodo para estes níveis. Uma regra com esta chave não adiciona o `hall` padrão simples |

### Temas

Um tema é um aspecto: os blocos de cada parte do dungeon, os mobs, o saque e os decoradores. O arquivo do tema é um único objeto.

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

| Chave                                                | Tipo                                      | Padrão                | O que faz                                                                                                                                                                                                                                                                                                                |
| ---------------------------------------------------- | ----------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`                                               | texto                                     | o nome do arquivo     | Nome nos logs                                                                                                                                                                                                                                                                                                            |
| `weight`                                             | número                                    | `1`                   | A parcela do tema no sorteio de temas de um dungeon                                                                                                                                                                                                                                                                      |
| `dimensions`, `dimensionsAreBlacklist`               | lista de ids, true/false                  | todas as dimensões    | Filtro de dimensão, como em um dungeon                                                                                                                                                                                                                                                                                   |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | listas, as entradas podem ser `name=peso` | todos os biomas       | Filtro de bioma por nome, por tipo, e as duas exclusões. Um peso é a parcela daquele bioma, então um conjunto por bioma pode ser montado a partir de vários temas                                                                                                                                                        |
| `minY`, `maxY`                                       | y do bloco                                | os limites do dungeon | A faixa em que os pisos mais alto e mais baixo do dungeon devem ficar. Um local que não tem cômodo nela perde o tema                                                                                                                                                                                                     |
| `blocks`                                             | objeto de listas                          | `walls` obrigatório   | As famílias de blocos, como mostra a tabela abaixo. Cada entrada é um objeto de bloco                                                                                                                                                                                                                                    |
| `mobs`                                               | objeto de tier para lista                 | nenhum                | Os mobs de cada tier. Veja Tiers de mob                                                                                                                                                                                                                                                                                  |
| `spawnGroups`                                        | lista                                     | nenhum                | Grupos nomeados de mobs, com uma faixa de profundidade e os tipos de cômodo em que entram                                                                                                                                                                                                                                |
| `loot`                                               | objeto de conjunto para lista             | nenhum                | As entradas de baú de cada conjunto de saque. Veja Conjuntos de saque                                                                                                                                                                                                                                                    |
| `lootLevels`                                         | 1 a 12                                    | `6`                   | O nível de baú mais alto. O nível do baú vem da profundidade, escalado para isto, mais `lootBonus`                                                                                                                                                                                                                       |
| `lootBonus`                                          | número                                    | `0`                   | Somado a cada nível de baú do tema                                                                                                                                                                                                                                                                                       |
| `swampy`                                             | true/false                                | `false`               | `true`: o piso de todo cômodo comum (não os de entrada, de chefe, de caverna ou de poço, nem um cômodo feito de modelo) é o bloco `liquid` do tema, no mesmo nível da superfície por onde se anda. Degraus de porta, poços e pilares ficam secos. `false`: os pisos ficam secos                                          |
| `swampPercent`                                       | 1 a 100                                   | `100`                 | Usada com `swampy`. A parte do piso que é líquida. `100`: o piso inteiro, como `swampy` sozinho. Menos: poças redondas separadas com uns cinco blocos de largura e um de profundidade, com piso seco entre elas, posicionadas por uma semente do cômodo. Degraus de porta, poços e pilares ficam secos de qualquer forma |
| `decorators`                                         | objeto de nome para decorador             | nenhum                | Decoradores que os tipos de cômodo, e o `boss` da masmorra, podem nomear em `decor`. Veja Decoradores do tema                                                                                                                                                                                                            |
| `rolls`, `difficulty`, `decay`                       | como em um dungeon                        | nenhum                | Padrões do tema. Vale o valor próprio do dungeon, depois as regras de profundidade                                                                                                                                                                                                                                       |
| `append`                                             | texto ou lista de ids de tema             | nenhum                | Transforma o arquivo em um acréscimo a esses temas. Veja Acréscimos a temas                                                                                                                                                                                                                                              |

Um objeto de bloco recebe `block`, que é o id do bloco, e opcionalmente `weight`, que por padrão é 1 e vale pelo menos 1, e `properties`, um mapa de nomes de estado do bloco para valores. Cada dungeon escolhe um bloco por família, e o sorteio `variability` permite que um cômodo escolha outro.

As famílias de blocos e os seus substitutos:

| Família    | Usada para                                                         | Se o tema não a define                       |
| ---------- | ------------------------------------------------------------------ | -------------------------------------------- |
| `walls`    | Paredes dos cômodos. Obrigatória em todo tema                      | nenhuma, o arquivo é ignorado                |
| `floors`   | Pisos dos cômodos                                                  | o bloco de paredes                           |
| `ceilings` | Tetos dos cômodos                                                  | o bloco de paredes                           |
| `pillars`  | Pilares, e as peças de pilar dos cômodos                           | o bloco de paredes                           |
| `fencing`  | Cercas em volta de fossos e buracos                                | o bloco de paredes                           |
| `liquid`   | Poças                                                              | água                                         |
| `cave`     | Cômodos de caverna                                                 | o bloco de paredes                           |
| `air`      | Espaço aberto dentro de cômodos e corredores                       | ar                                           |
| `support`  | Colunas sob um piso sobre ar ou líquido, e sob a entrada           | o bloco de pisos                             |
| `stairs`   | Poços de escada                                                    | escadas de tijolo de pedra                   |
| `slabs`    | Poços em espiral e de escada, onde as escadas precisam de uma laje | uma laje lisa de tijolo de pedra             |
| `decay`    | Os blocos gastos, de leve ao pior                                  | nenhum, então a deterioração não coloca nada |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Tiers de mob

Os tiers de mob seguem esta ordem, de 0 a 4: `common`, `hard`, `brute`, `elite` e `boss`. Um tier sem mobs cai para o tier mais baixo que tenha algum. Se nenhum sobrar, o spawner não é colocado. O campo `mobs` de um tipo de cômodo nomeia um tier ou um grupo de spawn, e `difficulty` define até que tier os cômodos sobem.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Uma entrada de mob é um id de entidade, com um `=peso` opcional e um sufixo `{nbt}` opcional escrito depois do id. Um id que nada registra fica de fora do sorteio.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Chave                  | Tipo                             | Padrão       | O que faz                                                                                     |
| ---------------------- | -------------------------------- | ------------ | --------------------------------------------------------------------------------------------- |
| `name`                 | texto                            | obrigatório  | O nome que o `mobs` de um tipo de cômodo usa para escolher este grupo                         |
| `mobs`                 | lista de ids de entidade         | nenhum       | Os mobs do grupo, como em um tier                                                             |
| `weight`               | número, pelo menos 1             | `1`          | A parcela do grupo no sorteio                                                                 |
| `minDepth`, `maxDepth` | 0.0 a 1.0                        | `0.0`, `1.0` | A faixa de profundidade em que o grupo aparece. Os dois são trocados se escritos ao contrário |
| `kinds`                | lista de nomes de tipo de cômodo | qualquer     | Os tipos de cômodo em que o grupo pode aparecer                                               |
| `tier`                 | um dos cinco nomes de tier       | nenhum       | Um tier a que os mobs do grupo pertencem. Um tier desconhecido é descartado                   |

#### Conjuntos de saque

Cada conjunto de saque é uma lista de entradas. Um baú pega as suas entradas do conjunto que o seu cômodo nomeia, que para um cômodo comum é `basic` por padrão e para o cômodo do chefe é `boss`. Os conjuntos `weak`, `basic`, `treasure` e `boss` são os embutidos, e um pacote pode acrescentar os seus.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Chave      | Tipo                  | Padrão         | O que faz                                                                        |
| ---------- | --------------------- | -------------- | -------------------------------------------------------------------------------- |
| `table`    | id de tabela de saque | obrigatório    | A tabela de saque, do vanilla ou do pacote, que o baú sorteia                    |
| `weight`   | número, pelo menos 1  | `1`            | A parcela da entrada entre as entradas que o nível do baú permite                |
| `minLevel` | 0 ou mais             | `0`            | O menor nível de baú em que a entrada é usada                                    |
| `maxLevel` | número                | qualquer nível | O maior nível de baú em que a entrada é usada. Não pode ser menor que `minLevel` |

#### Decoradores do tema

Um decorador é um objeto com um `type`, um `block` (um id, ou uma lista de ids) e os números que o seu tipo lê. Um tipo de cômodo roda os decoradores que nomeia em `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Chave  | Valor            | Padrão | O que faz                                                                                                                                                                                                                                                     |
| ------ | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` ou `room` | `cell` | Como uma lista `block` com várias entradas é usada. `cell`: cada bloco colocado escolhe a própria entrada, então elas se misturam. `room`: cada cômodo escolhe uma entrada e todo bloco deste decorador nesse cômodo a usa, como uma cor de tapete por cômodo |

| Tipo         | Números que lê (padrão)          | O que coloca                                                                                                                                                                                                                                                                                                              |
| ------------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)          | Sequências de quatro blocos ao longo das paredes, cada uma com `height` de altura, com `gap` blocos entre as sequências                                                                                                                                                                                                   |
| `floorPatch` | `percent` (10)                   | Blocos no piso na porcentagem indicada das células do piso                                                                                                                                                                                                                                                                |
| `scatter`    | `per100` (3), `on` (floor)       | Blocos ao acaso no piso, no teto ou nas paredes, `per100` em 100 de chance por célula                                                                                                                                                                                                                                     |
| `pillarsRow` | `height` (3), `gap` (2)          | Uma fileira de pilares no meio do cômodo, com `height` de altura, espaçados por `gap`                                                                                                                                                                                                                                     |
| `bannerLine` | `gap` (4), `height` (2)          | Blocos pendurados nas paredes a cada `gap` blocos, `height` acima do piso                                                                                                                                                                                                                                                 |
| `torchLine`  | `gap` (4), `height` (2)          | Tochas penduradas nas paredes do mesmo jeito que uma linha de bandeiras                                                                                                                                                                                                                                                   |
| `painting`   | `gap` (4), `height` (2), `art`   | Pinturas penduradas nas paredes a cada `gap` blocos, `height` acima do piso. Não precisa de `block`. `art` é o id de uma pintura ou uma lista deles, e cada lugar usa uma que caiba na parede. Sem `art`, são usadas todas as pinturas que um jogador pode colocar. Com `pick` em `room`, cada sala usa uma única pintura |
| `fill`       | `per100` (3), `loot` obrigatório | Baús nas células das paredes, `per100` em 100 de chance por célula, cheios do conjunto de saque nomeado                                                                                                                                                                                                                   |

Um `fill` sem conjunto `loot` fica de fora, e um `scatter` com `on` que não seja `floor`, `ceiling` ou `wall` é descartado, então o scatter cai no piso.

### Acréscimos a temas

Um acréscimo soma-se a um ou mais temas sem substituí-los. O seu arquivo tem uma chave `append`, e as chaves que ele escreve são mescladas em cada tema nomeado.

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

- Os acréscimos são aplicados depois que todos os temas base de todo pacote carregam, na ordem das suas chaves de recurso, então o resultado não depende da ordem dos arquivos.
- Em um acréscimo, as chaves de lista recebem adições em: famílias de `blocks`, tiers de `mobs`, conjuntos de `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` e `spawnGroups`.
- Uma chave de lista chamada `remove:` seguida da sua chave tira entradas em vez de acrescentar. `"remove:walls"` tira uma entrada de paredes pelo seu id de bloco, e `"remove:decorators"` tira um decorador pelo nome.
- Chaves escalares substituem o valor base só quando o acréscimo as escreve: `weight`, `minY`, `maxY`, `lootLevels` e `lootBonus`. As chaves `rolls`, `difficulty` e `decay` também substituem, quando escritas.
- `name`, `dimensions` e `dimensionsAreBlacklist` ficam como o tema base os tem.
- Um acréscimo cujo alvo não nomeia nenhum tema de pacote algum é pulado com um erro no log. Um acréscimo que deixasse um tema sem paredes não é aplicado.

### Colocando dungeons

Os locais são escolhidos a partir da seed do mundo. Um local é recusado quando um filtro falha, e um local recusado é pulado em vez de tentado de novo. Os filtros de bioma, dimensão e altura são os do próprio dungeon, e um tema acrescenta os seus em `dimensions`, nas listas de biomas e em `minY` e `maxY`.

- `dimensions` e `biomes` filtram onde o dungeon pode gerar, como fazem as entradas de worldgen.
- `noOceans` recusa um local cujo bioma central é um oceano. Vem como `true` por padrão.
- `minDistance` mantém os locais de um mesmo dungeon afastados. `group` permite que vários dungeons dividam esse espaçamento, e cada um mantém o maior `minDistance` do grupo.
- `at` fixa cópias em coordenadas exatas e pula `chance`, `minDistance` e o filtro de bioma.
- `locateAs` registra cada local sob um nome para `/locate`. Encontra um local mesmo antes de o chunk ser gerado.

Um dungeon ocupa só a pegada da sua entrada, então as vilas ficam longe dele. Para saber como uma estrutura colocada é encontrada e como o mapa é organizado, veja [Onde pode gerar](#onde-pode-gerar) e [Encontrando estruturas colocadas](#encontrando-estruturas-colocadas).

### Modelos em dungeons

Um tipo de cômodo pode nomear modelos `.nbt` de `<namespace>/structures/` do pacote. Cada cômodo desse tipo sorteia um modelo pelo peso. O cômodo assume o tamanho do modelo, girado pela rotação do cômodo, e as rotações que ele pode assumir estão listadas em `turns`. A linha 0 do modelo fica `yOffset` blocos acima do piso do nível. Para saber como os modelos são escritos e colocados, veja [Colocando modelos](#colocando-modelos).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Dungeons que reaparecem

Um dungeon usa o mesmo objeto `respawn` de uma estrutura, e a redefinição vale para o dungeon inteiro. Cada fatia de chunk do dungeon é registrada como uma reconstrução própria, então uma redefinição espera cada chunk carregar, como para qualquer estrutura. Veja [Estruturas que reaparecem](#estruturas-que-reaparecem) para o que cada chave faz.

### Notas

- Um dungeon é escrito um chunk por vez, e nenhum chunk carrega ou gera os seus vizinhos para terminar a sua parte.
- A mesma seed dá o mesmo dungeon, e o tema e o tamanho de um local vêm da seed do mundo.
- Uma `depth` em uma regra de nível ou em um grupo de spawn é uma fração de 0.0 no nível de cima a 1.0 no nível de baixo, não uma contagem de blocos.
- Os `biomeTypes` de um tema são palavras de tipo em qualquer caixa, como `ocean`, `forest` e `plains`, ou um id de tag de bioma, como `minecraft:is_forest`.

## Terrenos de vilas

*gerando o mundo*

`<namespace>/villages/*.json`

O caminho do arquivo é o nome do terreno, que `villagePieces` pode então citar para mantê-lo ou descartá-lo.

Um arquivo aqui adiciona uma peça que as cidades e vilas do pacote podem construir. Há dois tipos, escolhidos com `type`.

Todas as chaves, mostradas de uma só vez. Um arquivo real escreve apenas as que precisa. Uma chave marcada para um tipo é lida somente por esse tipo.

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

### Cada terreno

*terrenos de vilas*

| Chave        | Usado por | Valor                                         | Padrão           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------ | --------- | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`       | todos     | `farm` ou `template`                          | `farm`           | Qual tipo de terreno                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight`     | todos     | int                                           | `3`              | Com que frequência este terreno é escolhido em relação aos demais do pacote                                                                                                                                                                                                                                                                                                                                                    |
| `leastCount` | todos     | int                                           | `1`              | Mínimo por distrito: um distrito acomoda terrenos ao longo de suas ruas até um limite sorteado entre o menor `leastCount` e o maior `mostCount` dos terrenos que pode construir, ambos aumentados em 16, ou em um trinta e dois avos de `villagePlotsLeast` quando for maior, enquanto uma cidade cresce. Terrenos atrás de outros terrenos não contam                                                                         |
| `mostCount`  | todos     | int                                           | `4`              | O topo desse sorteio                                                                                                                                                                                                                                                                                                                                                                                                           |
| `width`      | todos     | int                                           | `7`              | Tamanho ao longo da rua                                                                                                                                                                                                                                                                                                                                                                                                        |
| `height`     | todos     | int                                           | `4`              | Altura liberada acima do solo                                                                                                                                                                                                                                                                                                                                                                                                  |
| `depth`      | todos     | int                                           | `9`              | Tamanho a partir da rua, para dentro                                                                                                                                                                                                                                                                                                                                                                                           |
| `apron`      | todos     | int                                           | `2`              | O quanto o solo pode ficar fora do nível da rua sob o terreno antes que ele seja recusado ou deslizado ao longo da rua: essa quantidade de blocos de aterro sob ele, ou de corte em uma elevação acima, e não mais do que isso entre seu canto mais alto e o mais baixo. Um terreno largo em colinas precisa de mais. Se for alto demais, o terreno vira terraços direto na encosta, o que no lugar errado devora uma montanha |
| `ground`     | todos     | nome de bloco                                 | `minecraft:dirt` | O que é compactado por baixo em uma encosta                                                                                                                                                                                                                                                                                                                                                                                    |
| `requires`   | todos     | lista de ids de mods ou namespaces de pacotes | nenhum           | O terreno é deixado de fora, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                               |

Terrenos são o que as cidades do próprio pacote constroem ao longo de suas ruas, e todo terreno `template` também se junta às vilas do próprio jogo como uma de suas casas, com entrada no meio da frente. Sem nenhum arquivo de terreno, uma cidade constrói as casas de vila do próprio jogo para o tipo de vila do bioma de cada distrito. `weight` decide qual dos seus terrenos é escolhido quando uma rua pede um, e `villagePieces` nas configurações de `villages` nomeia os terrenos que um modelo mantém, como `mypack:smithy`, `smithy` ou a estrutura que o terreno constrói. Como as próprias ruas são traçadas, decoradas, atravessadas por pontes, túneis e trilhos é o que as configurações `village*` definem em [O que cada grupo faz](09-control-1.md#o-que-cada-grupo-faz).

### Fazendas

*terrenos de vilas*

Uma `farm` é um campo descrito em vez de codificado: um terreno do tamanho que você pedir, contornado por um bloco, preenchido com fileiras de solo separadas por canais de água, plantado com uma cultura escolhida por bloco a partir da sua lista.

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

| Chave      | Usado por | Valor                    | Padrão               | O que faz                                                                      |
| ---------- | --------- | ------------------------ | -------------------- | ------------------------------------------------------------------------------ |
| `crops`    | farm      | lista de nomes de blocos | trigo                | Plantadas uma por bloco, em um estágio de crescimento aleatório                |
| `edge`     | farm      | nome de bloco            | `minecraft:oak_log`  | A moldura ao redor do terreno                                                  |
| `soil`     | farm      | nome de bloco            | `minecraft:farmland` | Do que as fileiras são feitas                                                  |
| `water`    | farm      | booleano                 | `true`               | `true`: colocar um canal de água entre as fileiras. `false`: sem canal de água |
| `rowWidth` | farm      | int                      | `2`                  | A largura de cada fileira de solo                                              |

### Construído a partir de modelos

*terrenos de vilas*

Um `template` coloca, em vez disso, uma das suas estruturas `.nbt`, virada para a rua.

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

Um `template` cujo `structure` nomeia um dos seus [mapas de estruturas](#mapas-de-estruturas) coloca o composto inteiro como terreno. O tamanho do terreno passa então a vir do mapa, sua área e suas camadas empilhadas vezes a célula, de modo que `width`, `height`, `depth` e `integrity` não são lidos. As camadas antes do `ground` do mapa cavam para baixo como porões, e células ponderadas da paleta ainda são sorteadas por construção, então duas torres do mesmo mapa podem ser diferentes.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Chave            | Usado por | Valor            | Padrão    | O que faz                                                                                                                                                           |
| ---------------- | --------- | ---------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template  | `namespace:name` | nenhum    | O modelo a colocar, ou um dos seus mapas de estruturas, que então define o tamanho do terreno                                                                       |
| `integrity`      | template  | 1 a 100          | `100`     | Porcentagem dos blocos do modelo que aparecem                                                                                                                       |
| `lootTable`      | template  | `namespace:path` | nenhum    | A tabela de saque da qual todo baú dentro do modelo colocado é preenchido na primeira vez em que é aberto. Um terreno que nomeia um mapa de estruturas fica de fora |
| `respawn`        | template  | objeto           | nenhum    | Devolve o terreno quando os jogadores o limpam. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                             |
| `villagers`      | todos     | int              | `0`       | Quantas pessoas o terreno gera                                                                                                                                      |
| `villagerEntity` | todos     | `namespace:name` | um aldeão | Quem mora ali, como uma variante de entidade sua                                                                                                                    |
| `villagerX`      | todos     | int              | `1`       | Onde aparecem, ao longo do terreno                                                                                                                                  |
| `villagerY`      | todos     | int              | `1`       | Onde aparecem, acima do piso                                                                                                                                        |
| `villagerZ`      | todos     | int              | `1`       | Onde aparecem, para dentro do terreno                                                                                                                               |
| `profession`     | todos     | `namespace:name` | aleatória | A profissão que cada aldeão do terreno assume. Um terreno que nomeia uma profissão gera aldeões comuns quando `villagerEntity` está vazio                           |
| `orderSign`      | template  | texto            | nenhum    | A palavra `sign` de uma ordem, sem diferenciar maiúsculas. O terreno ergue essa placa e a ordem abre no baú ao lado, só para trabalhadores livres                   |
| `orderX`         | template  | int              | `1`       | Onde a placa fica, ao longo do terreno                                                                                                                              |
| `orderY`         | template  | int              | `1`       | Onde a placa fica, acima do piso                                                                                                                                    |
| `orderZ`         | template  | int              | `1`       | Onde a placa fica, para dentro do terreno                                                                                                                           |

## Mapas de layout de cidades

*gerando o mundo*

Um mapa de cidade desenha a planta de ruas de uma cidade em uma grade, um caractere por célula, e a cidade é traçada a partir do desenho em vez de sorteada. Ruas, praças e terrenos saem como as mesmas peças que uma cidade sorteada usa, então toda opção de rua, ponte, túnel, metrô, esgoto, poste de luz e peça central de praça se aplica sem alteração. O modelo de mundo nomeia o mapa em `villageLayout`.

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

| Configuração | Tipo   | Padrão | O que faz                                                                                                                                                                                                                                          |
| ------------ | ------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`       | número | `48`   | O passo da grade em blocos, de 8 a 128. As ruas correm pelo meio de suas células na largura de rua do pacote e os terrenos ficam centralizados nas suas, então uma célula precisa comportar o terreno mais largo mais espaço para dar frente à rua |
| `palette`    | objeto | nenhum | O que cada caractere traça, listado abaixo                                                                                                                                                                                                         |
| `map`        | lista  | nenhum | As linhas, até 64 por 64 células. Uma linha mais curta que a mais larga fica aberta depois do seu fim                                                                                                                                              |
| `settings`   | objeto | nenhum | Configurações de cidade só para este mapa, com os nomes que um modelo de mundo usa, como `villagePathCenterBlock`. Elas prevalecem sobre as do modelo, e as configurações do próprio bioma ainda prevalecem sobre elas                             |

| Valor                                                                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"#": "street"`                                                         | Uma sequência de células de rua ao longo de uma linha ou coluna vira uma única rua na largura do pacote. Onde uma sequência de linha cruza uma de coluna, o cruzamento é pintado como qualquer outro. Uma célula de rua isolada, sem sequência em nenhum dos eixos, é traçada como um pequeno trecho ao longo da linha                                                                                                                                                                                                                     |
| `"+": "plaza"`                                                          | Uma praça com sua peça central. As sequências atravessam as células da praça, então as ruas se encontram na praça, e uma praça em um cruzamento ergue sua peça central `villageWellStructure` no meio do cruzamento, como uma rotatória. A primeira praça do arquivo é o centro da própria cidade, o que fixa o mapa onde a cidade é fundada; um mapa sem praça é centralizado ali                                                                                                                                                         |
| `"a": "alley"`                                                          | Uma sequência estreita. Prédios dão frente para ela, mas ela não liga nada, a regra do beco como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `"J": "junction"`                                                       | Uma célula de rua traçada nas duas direções, de modo que um cruzamento se ergue ali mesmo quando o desenho passa por ela em um só sentido. O braço que a atravessa tem uma célula de comprimento                                                                                                                                                                                                                                                                                                                                           |
| `"b": "bulb"`                                                           | Uma célula de rua que termina em um beco sem saída com retorno. Quando um mapa tem uma célula bulb, só as pontas de rua que ficam em células bulb ganham um; um mapa sem nenhuma dá retorno a três em cada quatro pontas mortas, sorteadas a partir da seed do mundo. Um retorno só é assentado onde nenhum terreno, outra rua, ferrovia ou peça central de praça esteja ao seu alcance: ele encolhe para caber, até ficar um pouco mais largo que a rua, e uma ponta sem espaço em qualquer tamanho continua uma ponta simples            |
| `"E": { "kind": "elevated", "height": 8 }`                              | Uma célula de rua elevada a um tabuleiro `height` blocos, de 2 a 64, acima do solo mais alto sob o seu trecho de células elevadas unidas, com uma rampa de um bloco por linha em cada ponta. Um cruzamento de rua dentro do trecho sobe com ele, e os terrenos ao longo dela permanecem no chão. Um trecho cujo tabuleiro ou rampas alcançariam uma ferrovia ou a peça central da praça permanece no nível do solo, com uma linha no log. Qualquer valor pode ser escrito como objeto desta forma, com `kind` dando o nome da palavra      |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Uma rua traçada e pavimentada com suas próprias chaves de rua, que prevalecem sobre as do mapa e do modelo. Sua largura segue seu próprio `villagePathExtraWidth`, `villagePathSidewalkWidth` e linha, e sua superfície, linhas e calçadas seguem suas próprias chaves de bloco, de modo que uma avenida ou uma travessa é desenhada com uma marca própria. Uma sequência assume as chaves da primeira célula que define alguma. Por mais larga ou estreita que seja, uma rua desenhada continua sendo uma rua: nunca é tomada por um beco |
| `"T": "mypack:tower"`                                                   | Uma célula de terreno, traçada a partir dessa definição de terreno, centralizada na célula e voltada para a rua mais próxima                                                                                                                                                                                                                                                                                                                                                                                                               |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | O mesmo, sorteado por peso a partir da seed do mundo e da posição da célula, de modo que o mesmo mundo sempre traça o mesmo terreno ali                                                                                                                                                                                                                                                                                                                                                                                                    |
| `"g": "grow"`                                                           | Deixada para o layout sorteado, que preenche essas células e se espalha para fora a partir do mapa                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `.` ou `open`                                                           | Terreno aberto, nada traçado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

Todo mapa sorteia uma das quatro orientações a partir da seed do mundo e gira inteiro, de modo que uma planta se lê igual de qualquer lado. As ruas são traçadas primeiro, então um terreno que sobreporia uma rua ou outro terreno é deixado aberto com uma linha no log, e um nome de terreno que nenhum pacote fornece deixa a célula aberta do mesmo modo. O mapa não muda a forma como as peças são decoradas: as chaves de rua, `villageBlocks`, os postes e a peça central da praça se leem como em uma cidade sorteada.

## Cidade contínua

*gerando o mundo*

Uma cidade contínua não tem borda. Com `villageCitySpacing` em `1`, todo distrito do mundo é uma cidade própria: uma praça com o poço no centro e ruas saindo dela que se unem às ruas dos distritos ao redor. A cidade continua sendo gerada para onde quer que os jogadores vão, sem campo aberto entre as cidades.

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

| Configuração          | Tipo                   | Padrão  | O que faz                                                                                                                                                                                                                           |
| --------------------- | ---------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | booleano               | `false` | `true`: assenta as ruas de cidade próprias do RDPL. Uma cidade contínua precisa dele como `true`. `false`: nenhuma rua de cidade é assentada                                                                                        |
| `villageCitySpacing`  | int, 0 a 256           | `16`    | `1` faz de todo distrito uma cidade, e é isso que torna a cidade contínua. Um número maior semeia cidades separadas que terminam na própria borda                                                                                   |
| `villageBlockSizes`   | lista de `size=weight` | vazio   | Qual a profundidade dos quarteirões entre ruas paralelas, sorteada uma vez por distrito, de modo que a cidade mistura grades finas e grossas                                                                                        |
| `villagePlotsMost`    | int, 0 ou mais         | `0`     | O máximo de terrenos que um distrito acomoda. 0 não define teto                                                                                                                                                                     |
| `villagePlotsBackRow` | booleano               | `true`  | `true`: acomoda um terreno atrás de todo terreno voltado para uma rua, para que o interior de cada quarteirão também seja construído. `false`: nenhuma fileira de fundo é acomodada, então o interior de cada quarteirão fica vazio |

Todas as outras configurações de rua, dos blocos da pista a postes, pontes, túneis e esgotos, vestem uma cidade contínua como vestem qualquer outra. `villagePlotsLeast` não tem efeito, já que todo distrito já é uma cidade inteira. Um distrito cujo plano tem dois ou menos terrenos e poços fica vazio, como qualquer cidade desse tamanho.

**Como as ruas se encontram.** Todo distrito traça sua cruz principal, as duas ruas que se cruzam no seu poço, no mesmo lugar dentro do distrito. Por isso as ruas da cruz de distritos vizinhos se alinham em avenidas retas que seguem pelo mundo todo, e as ruas que saem de cada praça se unem às do distrito seguinte. O poço de um distrito nunca muda de lugar, não importa como os vizinhos sejam traçados.

**Quanto custa.** Todo chunk de uma cidade contínua é construído, então terreno novo custa em toda parte o que custa o centro de uma cidade grande: colocar os prédios e iluminá-los. Um jogador voando rápido ultrapassa a geração, e a taxa de ticks cai enquanto distritos novos são gerados. Pré-gerar o terreno onde os jogadores começam, com `pregenOnNewWorld` ou `/rdplserver pregen`, e uma distância de visão moderada mantêm isso sob controle, mas o TPS continua mais baixo que em um mundo comum enquanto os jogadores exploram terreno novo. O save cresce com o terreno explorado, como qualquer terreno construído. O jogo mantém no máximo 1024 planos de distrito na memória e refaz a partir da seed, exatamente como antes, um plano que liberou quando precisa dele de novo.

## Retrogen

*gerando o mundo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Configuração          | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                       |
| --------------------- | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booleano | `false` | `true`: atualiza chunks salvos antes de uma entrada existir, em toda entrada de worldgen marcada com `"retrogen": true`. `false`: chunks que já existem são deixados em paz. Os chunks são marcados à medida que são gerados de qualquer forma, então definir isto como `true` depois só afeta chunks mais antigos que o pacote |
| `adoptExistingChunks` | booleano | `false` | `true`: na primeira vez que um chunk antigo é visto, ele é carimbado como se este pacote já o tivesse gerado e nunca é atualizado. `false`: é atualizado como qualquer outro. Para preencher um mundo existente, defina `retrogen` como `true` e este como `false`                                                              |

Uma entrada com `"retrogen": true` é gerada em chunks que foram salvos antes de você a adicionar. Cada chunk registra o que já recebeu, então nada é feito duas vezes.

A flag da entrada apenas marca uma entrada como elegível. A atualização acontece quando a configuração `retrogen` é `true`, que um pacote define em seu bloco `settings`, e vem como `false` por padrão. Junto dela, `adoptExistingChunks` decide o que acontece na primeira vez que um chunk antigo é visto: `true`, o chunk é carimbado como se este pacote já o tivesse gerado e nunca é atualizado; `false`, é atualizado como qualquer outro. Definir `retrogen` como `true` enquanto `adoptExistingChunks` também está `true` não faz nada, porque todo chunk antigo é dado como resolvido antes de poder entrar na fila. Para preencher um mundo existente, defina `retrogen` como `true` e `adoptExistingChunks` como `false` juntos. `retrogenChunksPerTick` na config, com padrão `2`, é quantos chunks antigos são atualizados a cada tick.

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

Mudar `retrogenKey` na config torna todo chunk elegível de novo, o que adiciona os novos veios por cima dos antigos, então a densidade dobra. Isso é proposital, e é por isso que a chave é manual.

## Pré-geração

*gerando o mundo*

Criar o terreno de um mundo com antecedência, para que ninguém gere chunks enquanto joga: sem lag de chunks, um tamanho conhecido em disco e uma única espera no início em vez de uma primeira hora de travadas.

Os primeiros 12 chunks ao redor do spawn são sempre tratados, seja o que for que um pacote diga, porque o jogo faz exatamente isso por conta própria antes de qualquer um entrar. `pregenOnNewWorld` define até onde ir além disso, e o comando executa uma pré-geração à mão.

`/rdplserver pregen <radius>` cria todo chunk dentro dessa quantidade de chunks do ponto onde é executado. `status` diz em que ponto está e `stop` o encerra. O terreno é pedido ao sistema de chunks do próprio jogo, `pregenChunksInFlight` chunks por vez, um arquivo de região de 32 por 32 chunks por vez, com as regiões tomadas em anéis a partir do meio e os chunks de uma região inteira ao longo de uma curva de Hilbert, cada região concluída antes de começar a próxima, e volta iluminado e finalizado, então não há passagem de iluminação para rodar depois.

Enquanto uma execução está em andamento, todos ficam retidos: viram espectadores, mantidos no lugar, com uma linha pulsante no meio da tela e o progresso na barra de ação, o céu parado ao redor, toda criatura e máquina em toda dimensão congelada, e o tempo e o clima da dimensão que está sendo criada mantidos onde estavam. O modo em que cada jogador chegou é gravado no jogador no momento em que é retido, de modo que um save feito no meio da execução, uma falha do jogo ou uma reentrada nunca deixa ninguém preso como espectador; ao terminar, a execução devolve exatamente o modo que tirou, ou o `worldGameMode` do pacote quando houver um, sobrevivência para `hardcore`. Um cliente com o mod vê a tela com neblina enquanto retido e o logo surgindo depois; um cliente vanilla vê apenas a retenção simples. O quanto cada dimensão foi criada é salvo no mundo, então um mundo concluído nunca roda de novo. O fim é anunciado a todos antes de o backup do mundo ser feito, e uma execução iniciada pelo console ou por um bloco de comando reporta seus números de volta ali.

Em um pacote, estas entram no bloco `settings` de um [modelo de mundo](06-the-world.md#modelos-de-mundo), como toda outra chave de `chunks`. Todas elas mostradas, com `pregenBorderLimit` como a única ausência, já que só a config a guarda:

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

| Chave                         | O que faz                                                                                                                                                                                                                                   | Por que definir                                                                                    |
| ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Raio em chunks criado ao redor do spawn antes que alguém jogue. 12 é o piso e 0 significa esse piso, e não nada, já que o jogo cria 12 chunks ao redor do spawn por conta própria de qualquer forma. Aumente para ir além do que o jogo faz | Define até onde um pacote alcança além do terreno que o jogo já cria                               |
| `pregenDimensions`            | Quais dimensões são criadas, por id, em ordem, cada uma ao redor do seu próprio spawn                                                                                                                                                       | Adicione o Nether, o End ou as suas próprias dimensões                                             |
| `pregenAllDimensions`         | Toda dimensão que o servidor possui em vez de uma lista, o overworld primeiro e as demais em ordem de id. `false`: só as dimensões em `pregenDimensions` são geradas                                                                        | Pacotes com muitas dimensões. As dimensões de todos os mods contam, então cuidado com o tamanho    |
| `pregenDimensionsWhenEntered` | Estas são criadas na primeira vez que alguém pisa nelas, retendo todos de novo até terminar                                                                                                                                                 | Dimensões que a maioria dos jogadores nunca visita; quem nunca vai não paga nada                   |
| `pregenToBorder`              | Preencher cada dimensão até a borda do mundo em vez de um raio, centrado na borda. `false`: preenche até o raio que `pregenOnNewWorld` define, em volta do spawn                                                                            | Mundos limitados                                                                                   |
| `pregenBorderLimit`           | O quanto uma borda pode se estender, em chunks para cada lado, antes que a execução seja recusada. Apenas config, nunca uma chave de pacote                                                                                                 | Uma proteção contra execuções descontroladas; aumente só sabendo o tempo e o disco que ela permite |

Execute você mesmo antes de distribuir, no raio que será distribuído, do começo ao fim. Os chunks crescem com o quadrado do raio, 63 para cada lado são dezesseis mil chunks, 500 passa de um milhão, então a pasta de regiões e o tempo real do seu mundo de teste são os números honestos para mostrar aos jogadores. Não distribua um raio que nunca foi executado.

### Como uma execução se comporta

*pré-geração*

| Chave                  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Por que definir                                                              |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- |
| `pregenResume`         | Uma execução parada ou interrompida continua de onde parou. A dimensão, o centro e o raio da execução são gravados no save quando ela começa, e a contagem até o momento a cada dez segundos, então uma falha do jogo, um corte de energia ou uma saída no meio da execução retomam, no carregamento seguinte, a cerca de dez segundos de onde pararam. Uma execução parada de propósito, por comando ou pelo watchdog de travamento, continua parada. `false`: a execução recomeça do início | Execuções longas em servidores; execuções pequenas reiniciam barato sem isto |
| `pregenChunksInFlight` | Quantos chunks a execução pede ao jogo de uma vez. Mais mantém as threads de geração mais ocupadas e o servidor menos responsivo para quem está retido assistindo                                                                                                                                                                                                                                                                                                                             | Aumente em um servidor vazio, diminua em um onde há gente jogando            |

### O que os jogadores veem

*pré-geração*

| Chave                                                          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Por que definir                                                                                                                                                   |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | As mensagens de cada etapa. A primeira pode conter `%d` para a porcentagem e, depois dele, `%s` para o nome da dimensão, ou `%1$d` e `%2$s` para pô-los em qualquer ordem. Mantidas nos padrões, elas falam o idioma de cada jogador                                                                                                                                                                                                                                                                                                                               | Reescreva-as na voz do seu pacote, nomeie a dimensão quando várias são criadas, ou silencie-as                                                                    |
| `pregenSpectatingSays`                                         | A linha de retenção no meio da tela enquanto o terreno é criado. Mantida no padrão, fala o idioma de cada jogador; vazia, não mostra nada                                                                                                                                                                                                                                                                                                                                                                                                                          | Mantenha abaixo de cerca de trinta e cinco caracteres, ou janelas pequenas a cortam                                                                               |
| `pregenLogo`                                                   | Onde o logo fica quando a pré-geração termina: `left`, `center` ou `right`, acima do texto no meio da tela, exibido por alguns segundos e depois desaparecendo junto com a neblina                                                                                                                                                                                                                                                                                                                                                                                 | É sempre exibido; uma palavra desconhecida é lida como `center`                                                                                                   |
| `welcomeSays`                                                  | A saudação verde, exibida a cada login e após a pré-geração. Uma entrada simples é a linha para todos os lugares; uma entrada `dimension=message` a substitui para essa dimensão e também saúda toda chegada ali, por exemplo `"minecraft:the_nether=Welcome to the Nether!"`. A dimensão também pode ser escrita como `0`, `-1` ou `1` da 1.12.2, e ninguém que chegue enquanto o terreno está sendo criado é saudado. Uma mensagem vazia depois do `=` silencia essa dimensão; uma lista vazia não mostra nada. Mantida no padrão, fala o idioma de cada jogador | Uma linha simples dá nome ao seu pacote; adicione linhas por dimensão para dar tema a cada mundo. Mantenha as linhas abaixo de cerca de trinta e cinco caracteres |
| `saysCard`                                                     | Mostra as linhas que este mod diz, as boas-vindas, a nota de criação de terreno que um jogador que entra no meio da execução recebe e o fim da execução (o progresso em andamento continua na barra de ação), e as linhas de ameaça, como uma carta no canto inferior direito em vez de no chat. A carta desliza para dentro, permanece oito segundos e some, e aparece também sobre uma tela aberta. `false`: as linhas vão para o chat                                                                                                                           | Ligue quando o chat estiver movimentado ou quando as linhas devam parecer parte do mundo, e não conversa                                                          |
| `saysIcon`                                                     | Um item desenhado na carta, por exemplo `minecraft:compass`. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | Dê à carta o emblema do seu pacote                                                                                                                                |
| `saysColor`                                                    | A cor de fundo da carta em hex, por exemplo `1E2630`. Vazio usa um cinza-ardósia escuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Combine com a paleta do seu pacote                                                                                                                                |
| `saysImage`                                                    | Um PNG dos assets de cliente do pacote, por exemplo `rubyworld:textures/gui/card.png`, esticado sobre a carta como fundo e desenhado sobre a cor. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                         | Dê à carta um painel pintado; mantenha a imagem larga e baixa, ela é esticada para o que o texto precisar                                                         |
| `saysBackground`                                               | `true`: desenha o painel da carta, sua borda e a faixa de cor, e o fundo escuro atrás das boas-vindas e das notas no meio da tela enquanto um jogador está retido. `false`: deixa apenas o texto, que mantém sua sombra, e `saysImage` se houver um                                                                                                                                                                                                                                                                                                                | Deixe as linhas flutuarem sobre o mundo, ou deixe um `saysImage` pintado se sustentar sozinho                                                                     |
| `saysFont`                                                     | A fonte em que o texto da carta é desenhado, nomeada como `namespace:name`, por exemplo `rubyworld:runes`. Vazio usa a fonte do RDPL, `resourcedatapackloader:rdpl`. O arquivo que ela nomeia é descrito em Cartas                                                                                                                                                                                                                                                                                                                                                 | Dê à carta a tipografia do seu próprio pacote                                                                                                                     |
| `toasts`                                                       | Quais dos toasts do jogo, os pop-ups no canto superior direito, são exibidos. `true` mostra todos e `false` nenhum; uma lista mostra apenas os tipos que nomeia: `advancements`, `recipes` para receitas desbloqueadas, `tutorial` para as dicas de como jogar, `system` para os avisos do próprio jogo e `other` para todo toast que os demais não cobrem, como os de outros mods. O padrão não mostra nenhum. O cliente de um jogador assume o valor quando ele entra                                                                                            | Mantenha `["advancements"]` quando seu pacote guia os jogadores com avanços e o resto só atrapalha                                                                |
| `hiddenToasts`                                                 | Toasts que nunca aparecem, mesmo quando `toasts` mostra o tipo deles. Um toast do sistema é nomeado pelo seu id em minúsculas, como `periodic_notification`, e qualquer outro toast pelo nome completo da classe, inclusive os de mods, como `net.minecraft.client.gui.components.toasts.TutorialToast`. O servidor envia a lista a cada jogador quando ele entra. Os nomes vanilla estão listados abaixo desta tabela. Um id de sistema desconhecido é registrado como erro em `logs/rdpl.log`, então um erro de digitação aparece ali.                           | Silencie os avisos que o seu pacote não quer, como os periódicos                                                                                                  |

Nomes vanilla dos toasts para `hiddenToasts`. Na 26.1.2 os ids de sistema são `narrator_toggle`, `world_backup`, `pack_load_failure`, `world_access_failure`, `pack_copy_failure`, `file_drop_failure`, `periodic_notification`, `low_disk_space`, `chunk_load_failure`, `chunk_save_failure` e `unsecure_server_warning`, e as 26.2, 26.3 e 26.4.1 acrescentam `friend_system_notification`. Os outros toasts são `AdvancementToast`, `RecipeToast` e `TutorialToast`, com `FriendToast` acrescentado nas 26.2, 26.3 e 26.4.1. `NowPlayingToast` não pode ser ocultado na 26.x.

### Backup e redefinição do mapa

*pré-geração*

| Chave                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | Por que definir                                                                            |
| ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------ |
| `pregenBackup`          | Copia o mundo para um backup intocado quando a pré-geração termina, com os jogadores ainda retidos. A geração é então paga uma só vez: uma redefinição posterior, ou um novo mundo com o mesmo pacote e a mesma seed, restaura a cópia em vez de gerar de novo, o que é muito mais rápido do que pré-gerar duas vezes. A cópia é mantida fora do save, em `rdpl-pristine/<world>` ao lado dele, para que os backups de outro mod não a varram e ela não apareça em uma pasta que eles gerenciam. Uma cópia cujos pacotes não correspondem mais aos carregados é descartada e refeita a partir do mundo em uso, então uma mudança de pacote nunca redefine para o mapa de outra pessoa. `false`: nenhuma cópia é feita, e um reset ou um novo mundo gera de novo | `false`                                                                                    |
| `pregenBackupSays`      | A linha no meio da tela exibida aos jogadores enquanto essa cópia é feita, com a porcentagem depois dela. Vazio não mostra nada e a cópia é feita em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `Pack requested world backup`                                                              |
| `resetSays`             | A linha no meio da tela exibida aos jogadores enquanto `/rdplserver reset` ou o fim de uma rodada recoloca o mapa. Vazio redefine em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `Pack requested map reset`                                                                 |
| `resetSendsTo`          | Para onde os jogadores são levados por uma redefinição: `spawn`, uma posição como `x,y,z` ou `x,z`, onde a altura é um acima do nível do mar, ou qualquer uma das duas atrás de `dimension:` para enviá-los a outro mundo, a dimensão por id ou como `0`, `-1` ou `1` da 1.12.2, que é como uma redefinição deixa todos em um lobby em vez de voltar à arena                                                                                                                                                                                                                                                                                                                                                                                                    | `spawn`                                                                                    |
| `resetRuns`             | Uma função executada depois que uma redefinição limpou o mapa, nomeada `namespace:path`. É isto que constrói a arena de novo, já que um pacote que fez seu mapa a partir de uma função pode simplesmente executá-la uma segunda vez. Vazio não executa nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | vazio                                                                                      |
| `resetClearsEntities`   | Remove toda entidade que não é jogador. Mobs, itens soltos e experiência somem, o que deixa o mapa como começou. `false`: as entidades são deixadas no lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `true`                                                                                     |
| `resetClearsScores`     | Zera todo objetivo que o pacote mantém, para que uma nova partida comece do zero. As equipes em si são mantidas. `false`: os objetivos mantêm suas pontuações                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `true`                                                                                     |
| `resetClearsInventory`  | Esvazia o inventário de todo jogador, armadura e mão secundária incluídas, para que uma rodada comece com o que o mapa distribui e não com o que a anterior deixou. O `gives` de um lado é distribuído de novo logo em seguida. `false`: os inventários são mantidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                                                                                    |
| `resetClearsExperience` | Volta a experiência de todo jogador ao nível zero. `false`: a experiência é mantida                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                                                                                    |
| `resetClearsGates`      | Esquece as liberações e as contagens de portão de cada equipe, então os portões de equipe voltam a ficar trancados. Portões mantidos para um único jogador ou para o mundo inteiro não são mexidos. `false`: os portões são mantidos.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | `false`                                                                                    |
| `resetClearsCards`      | Esquece quais cartas de uma vez por mundo já dispararam, para que elas possam disparar de novo na próxima rodada. `false`: as cartas continuam gastas.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                                                                    |
| `resetClearsData`       | Esvazia os dados que os scripts guardam (os do mundo, os de cada jogador e os de cada equipe), do jeito que `data()`, `data(player)` e `teamData(name)` os guardam. `false`: os dados são mantidos.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                                                                                    |
| `resetClearsClaims`     | Libera cada chunk reivindicado, âncora e reivindicação na fila em todas as dimensões. `false`: as reivindicações são mantidas.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `false`                                                                                    |
| `resetClearsOwnership`  | Esquece cada registro de dono. Use junto com `resetClearsClaims`, pois reivindicações sem os donos ficam apontando para ninguém. `false`: os donos são mantidos.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `false`                                                                                    |
| `resetClearsEnderChest` | Esvazia o baú de ender de cada jogador. Quem estava offline na reinicialização tem o que quer que esteja marcado para limpar (inventário, experiência ou baú de ender) esvaziado no próximo login, então ninguém guarda o que a última rodada deixou. `false`: os baús de ender são mantidos.                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `false`                                                                                    |
| `spawnChunkRadius`      | A que distância do ponto de spawn, em blocos, os chunks são mantidos carregados, haja ou não um jogador ali, arredondado para chunks inteiros: `(blocks + 8) / 16` para cada lado, então o padrão `128` mantém 8. Quando um mundo começa, o overworld prepara um quadrado 4 chunks mais largo para cada lado do que isso antes de o servidor ficar pronto. `0` não prepara nem mantém nenhum. O RDPL os mantém com seus próprios tickets de chunk, então na 1.21.1 a regra de jogo `spawnChunkRadius` não faz nada enquanto esta chave estiver em vigor                                                                                                                                                                                                         | Manter uma máquina ou fazenda no spawn funcionando, ou desligar os chunks de spawn com `0` |
| `spawnChunkRadii`       | Um raio para o overworld escrito como `dimension=blocks`, como em `minecraft:overworld=64`, que substitui `spawnChunkRadius`. Só o overworld tem chunks de spawn, então uma entrada para qualquer outra dimensão não muda nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Dimensionar a área de spawn em um pacote que define seus raios por dimensão                |

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](06-the-world.md) · [Próximo →](08-game-modes.md)
