[Índice](../../HOWTO.md#português-brasil) · [← Anterior](06-the-world-2.md) · [Próximo →](08-game-modes.md)

# Gerando o mundo

## Entradas de worldgen

*gerando o mundo*

`<namespace>/worldgen/*.json`

O caminho do arquivo nomeia a entrada, e as formas `belt` e `field` semeiam seu ruído a partir dele, então renomear um arquivo muda o que ele gera.

Descreve algo que gera. Toda entrada é uma **forma** colocada por uma **dispersão**, filtrada por onde é permitida.

```json
{
  "block": "mypack:ruby_ore",
  "meta": 0,
  "blocks": [
    { "block": "mypack:ruby_ore", "meta": 0, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "magenta" } }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": [0],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:extreme_hills"],
  "biomeTypes": ["MOUNTAIN"],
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
  "prospectAs": "Hematite",
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Só `block` é obrigatória; todo o resto pode ser omitido e assume seu padrão. `blocks` substitui `block` quando um só não basta e tem seu próprio exemplo abaixo.

### O que coloca

*entradas de worldgen*

| Chave      | Obrigatória | Valor                              | Padrão                  | O que faz                                                                                                 |
| ---------- | ----------- | ---------------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------- |
| `block`    | sim         | nome de bloco                      |                         | O que é colocado                                                                                          |
| `meta`     | não         | int                                | `0`                     | Qual variante desse bloco                                                                                 |
| `blocks`   | não         | lista de objetos                   | nenhum                  | Uma lista ponderada, usada no lugar de um único bloco. Veja abaixo                                        |
| `size`     | não         | int ou intervalo                   | `8`                     | Quantos blocos uma tentativa coloca, ou quão grande é uma forma com raio                                  |
| `attempts` | não         | int ou intervalo                   | `8`                     | Quantas vezes por chunk ele tenta                                                                         |
| `sparse`   | não         | booleano                           | `false`                 | `true`: espalha os blocos em vez de agrupá-los. `false`: eles ficam agrupados                             |
| `shape`    | não         | objeto                             | `{ "type": "cluster" }` | A forma que ele assume. Veja [Formas](#formas)                                                            |
| `spread`   | não         | objeto                             | `{ "type": "even" }`    | Onde é colocado. Veja [Dispersões](#dispersões)                                                           |
| `replace`  | não         | lista de nomes de bloco ou objetos | `["minecraft:stone"]`   | O que ele pode substituir. Veja abaixo                                                                    |
| `adjacent` | não         | lista de nomes de bloco ou objetos | nenhum                  | Só coloca onde um destes estiver entre os 26 blocos que tocam o ponto. As mesmas três formas de `replace` |

### Onde pode gerar

*entradas de worldgen*

| Chave                    | Obrigatória | Valor                        | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------ | ----------- | ---------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | não         | int                          | `0`                | O menor y em que ele colocará                                                                                                                                                                                                                                                                                                                                                    |
| `maxHeight`              | não         | int                          | `64`               | O maior y em que ele colocará                                                                                                                                                                                                                                                                                                                                                    |
| `snap`                   | não         | `floor` ou `ceiling`         | nenhum             | Move cada tentativa na vertical, primeiro, até o piso ou teto de caverna mais próximo                                                                                                                                                                                                                                                                                            |
| `snapDepth`              | não         | int                          | `0`                | Quão além da superfície `snap` então se move, para baixo a partir de um piso e para cima a partir de um teto. `0` fica no espaço aberto junto à superfície, `1` é o próprio bloco da superfície, `2` o que está atrás dele. O que ele pode sobrescrever continua regido por `replace`, então é assim que um pacote faz uma faixa de um bloco logo sob o chão em vez de sobre ele |
| `dimensions`             | não         | lista de ids ou nomes        | todas as dimensões | Em quais dimensões ele roda, por id ou `namespace:name` de um arquivo de dimensão do pacote                                                                                                                                                                                                                                                                                      |
| `dimensionsAreBlacklist` | não         | booleano                     | `false`            | `true`: transforma essa lista na das que devem ser evitadas. `false`: essa lista é a das dimensões permitidas                                                                                                                                                                                                                                                                    |
| `biomes`                 | não         | lista de nomes de bioma      | todos os biomas    | Em quais biomas ele roda. Um nome sem namespace é lido primeiro no namespace do pack e depois como `minecraft`                                                                                                                                                                                                                                                                   |
| `biomeTypes`             | não         | lista de tipos do dicionário | nenhum             | Biomas por tipo, como `FOREST` ou `NETHER`                                                                                                                                                                                                                                                                                                                                       |
| `biomesAreBlacklist`     | não         | booleano                     | `false`            | `true`: transforma essas listas nas das que devem ser evitadas. `false`: essas listas são as dos biomas permitidos                                                                                                                                                                                                                                                               |
| `minTemperature`         | não         | float                        | `-100.0`           | O bioma mais frio em que ele gerará                                                                                                                                                                                                                                                                                                                                              |
| `maxTemperature`         | não         | float                        | `100.0`            | O bioma mais quente em que ele gerará                                                                                                                                                                                                                                                                                                                                            |
| `minRainfall`            | não         | float                        | `-100.0`           | O bioma mais seco em que ele gerará                                                                                                                                                                                                                                                                                                                                              |
| `maxRainfall`            | não         | float                        | `100.0`            | O bioma mais úmido em que ele gerará                                                                                                                                                                                                                                                                                                                                             |
| `minDistanceFromSpawn`   | não         | int, blocos                  | `0`                | A que distância do spawn do mundo ele começa                                                                                                                                                                                                                                                                                                                                     |
| `caveRegions`            | não         | lista de nomes de região     | nenhum             | Só gera dentro destas [regiões de cavernas](06-the-world-2.md#regiões-de-cavernas)                                                                                                                                                                                                                                                                                               |

### Placas de superfície e seguidores

*entradas de worldgen*

| Chave             | Obrigatória | Valor                             | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ----------- | --------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | não         | lista de `block=weight`           | nenhum            | Blocos deixados espalhados na superfície sobre um veio que gerou, para que o jogador saiba o que há sob o chão; escolha-os de acordo com o conteúdo do veio. `empty=weight` deixa um ponto limpo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `indicatorCount`  | não         | int ou intervalo                  | `1`               | Quantos pontos de superfície cada veio gerado recebe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `indicatorSpread` | não         | int, blocos                       | `0`               | Quão além da pegada do veio um indicador pode cair                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `then`            | não         | lista de `name=weight` ou objetos | nenhum            | Entradas de worldgen que crescem a partir desta logo depois que ela gera, ligadas a ela: a origem do seguidor é posta logo fora da borda deste veio, na direção que `thenSpread` e `thenDepth` dão, de modo que os dois se tocam. Uma entrada é `name=weight`, ou um objeto com `name`, `weight` e seus próprios `spread` e `depth` (int ou intervalo) que substituem os do veio só para aquele seguidor, então uma lista pode mandar uma ponta de diamante para baixo e um ramo para o lado. Um nome simples é lido no namespace deste pacote, `empty=weight` não enfileira nada. Um seguidor mantém sua própria forma, blocos, tamanho e `replace`, mas pula suas próprias tentativas, chance, faixa de altura e filtros de bioma, e pode ele mesmo carregar `then`, tão fundo quanto o pacote quiser; uma entrada que já gerou na mesma cadeia a interrompe |
| `thenCount`       | não         | int ou intervalo                  | `1`               | Quantos seguidores diferentes são escolhidos dessa lista por veio gerado, cada entrada no máximo uma vez, então uma contagem igual ao tamanho da lista faz crescer todos eles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `thenSpread`      | não         | int, blocos                       | o raio da forma   | Quanto para os lados a direção em que um seguidor cresce pode se inclinar, sorteado de menos este valor a mais este valor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `thenDepth`       | não         | int ou intervalo                  | `0`               | Quanto a direção se inclina para baixo (negativo) ou para cima. `0` sem inclinação lateral faz o seguidor pender reto para baixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `prospectAs`      | não         | texto                             | o nome do arquivo | Como um item de prospecção nomeia esta entrada em sua leitura, p. ex. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

### Retrogen e requisitos

*entradas de worldgen*

| Chave         | Obrigatória | Valor                                         | Padrão            | O que faz                                                                                            |
| ------------- | ----------- | --------------------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------- |
| `retrogen`    | não         | booleano                                      | `false`           | `true`: também gera em chunks que já existem. `false`: chunks que já existem são deixados como estão |
| `retrogenKey` | não         | texto                                         | a chave da config | Substitui a chave de retrogen apenas para esta entrada                                               |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum            | A entrada é ignorada, a menos que todos estejam presentes                                            |

### Blocos ponderados

*entradas de worldgen*

`blocks` substitui `block` quando uma única entrada não basta. Os pesos são relativos, então 80 e 20 equivalem a quatro para um.

```json
{
  "blocks": [
    { "block": "minecraft:wool", "meta": 2, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "lime" } }
  ]
}
```

| Chave        | Obrigatória | Valor                            | Padrão | O que faz                                                                     |
| ------------ | ----------- | -------------------------------- | ------ | ----------------------------------------------------------------------------- |
| `block`      | sim         | nome do bloco                    |        | O que é colocado                                                              |
| `meta`       | não         | int                              | `0`    | Qual variante                                                                 |
| `weight`     | não         | int                              | `1`    | Com que frequência este é escolhido em relação aos outros                     |
| `properties` | não         | objeto de propriedade para valor | nenhum | Propriedades do estado do bloco por nome, para estados sem metadados próprios |

`block` e `meta` continuam obrigatórios no nível superior do arquivo mesmo quando `blocks` é usado; a primeira entrada é um bom valor para colocar ali.

### Alvos de substituição

*entradas de worldgen*

`replace` é uma lista, e cada entrada aceita uma de três formas.

```json
{
  "replace": [
    "minecraft:stone",
    "minecraft:stone:3",
    { "block": "minecraft:stone", "properties": { "variant": "andesite" } },
    { "block": "minecraft:stone", "meta": 5 }
  ]
}
```

| Forma           | Exemplo                                                                   | O que corresponde                    |
| --------------- | ------------------------------------------------------------------------- | ------------------------------------ |
| Nome            | `"minecraft:stone"`                                                       | Todos os estados desse bloco         |
| Nome e metadado | `"minecraft:stone:3"`                                                     | Apenas esse metadado, aqui o diorito |
| Objeto          | `{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }` | Apenas esse estado                   |

A forma de objeto também aceita `meta` no lugar de `properties`, o que equivale à forma com dois-pontos. Use `"minecraft:air"` para gerar em espaço aberto.

### Blocos adjacentes

*entradas de worldgen*

`adjacent` aceita as mesmas três formas que `replace` e acrescenta uma segunda condição: o ponto só é usado quando pelo menos um dos 26 blocos que o tocam, faces, arestas e cantos, corresponde à lista. Se omitido, nada é verificado.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Isso coloca enxofre no arenito apenas onde ele já está aberto para uma caverna ou para a superfície, e deixa em paz o arenito enterrado. Vizinhos em chunks que ainda não existem são tratados como não correspondentes em vez de serem lidos, então a verificação nunca faz um chunk ser gerado.

Toda forma respeita essa condição, já que ela faz parte da decisão de poder ou não usar um único bloco. Um `geode` nomeia separadamente sua crosta e seu preenchimento, e esses dois são colocados sem a verificação.

Uma entrada que nomeia apenas blocos não registrados é ignorada com um erro, em vez de gerar em todo lugar.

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
| `name`   | sim         | nome da entrada  |                           | A entrada de worldgen que cresce a partir desta. Um nome simples é lido no namespace deste pacote       |
| `weight` | não         | int              | `1`                       | Com que frequência este seguidor é escolhido em relação aos outros da lista                             |
| `spread` | não         | int, blocos      | o `thenSpread` da entrada | Quanto a direção deste seguidor pode se inclinar para os lados, apenas para esta entrada                |
| `depth`  | não         | int ou intervalo | o `thenDepth` da entrada  | Quanto para baixo, negativo, ou para cima a direção deste seguidor se inclina, apenas para esta entrada |

`name=weight` é a forma curta de um objeto com apenas esses dois, e `empty=weight` não enfileira nada. Como `spread` e `depth` valem por entrada, uma mesma lista pode mandar a ponta de um diamante direto para baixo e um ramo para o lado a partir do mesmo veio.

## Formas

*gerando o mundo*

Um bloco `shape` com um `type`. Chaves não listadas para um tipo são ignoradas por ele.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa. Uma chave marcada para um tipo é lida somente por esse tipo.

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
    "middle": "mypack:calcite",
    "budding": "mypack:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "mypack:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.95,
    "fill": "minecraft:glowstone",
    "surface": ["minecraft:grass"],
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
    "lootTable": "mypack:chests/crypt",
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

| Tipo         | O que produz                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | O aglomerado padrão, um veio de minério. Usa `size`                                                                                                                                                                                                                                                                                                                                                                     |
| `largevein`  | Um veio longo e sinuoso com ramificações. Usa `size`                                                                                                                                                                                                                                                                                                                                                                    |
| `plate`      | Um disco plano                                                                                                                                                                                                                                                                                                                                                                                                          |
| `geode`      | Uma bolsa oca com uma crosta                                                                                                                                                                                                                                                                                                                                                                                            |
| `decoration` | Dispersão na superfície, como flores ou cogumelos. Usa `size`                                                                                                                                                                                                                                                                                                                                                           |
| `tree`       | Uma árvore inteira                                                                                                                                                                                                                                                                                                                                                                                                      |
| `vines`      | Trepadeiras sobre o que já existe. Usa `size`                                                                                                                                                                                                                                                                                                                                                                           |
| `basin`      | Uma bacia que se aprofunda em direção ao meio                                                                                                                                                                                                                                                                                                                                                                           |
| `spire`      | Uma coluna afilada                                                                                                                                                                                                                                                                                                                                                                                                      |
| `nodule`     | Uma bola irregular                                                                                                                                                                                                                                                                                                                                                                                                      |
| `vent`       | Uma coluna estreita que para ao encontrar algo                                                                                                                                                                                                                                                                                                                                                                          |
| `imprint`    | Um dos seus modelos `.nbt`. Um que cabe dentro de um chunk é deslocado para ser colocado inteiro no chunk em construção, em vez de invadir um vizinho que ainda não foi criado, seja qual for o lado para o qual esteja virado; um maior que um chunk só é colocado onde o terreno ao redor já existe                                                                                                                   |
| `belt`       | Um aglomerado que abrange vários chunks, para regiões de pedra                                                                                                                                                                                                                                                                                                                                                          |
| `field`      | Veios calculados para todos os blocos de uma vez, compartilhando sua forma com os grupos de dureza                                                                                                                                                                                                                                                                                                                      |
| `vein`       | Um depósito calculado como um campo de ruído com semente em torno de uma origem, do jeito que o Immersive Geology faz: cada chunk grava a sua própria fatia de todo veio cujo alcance de 24 blocos o toca, então nada se propaga em cascata, e `/rdplserver vein` consegue dizer onde um veio estará antes de o terreno ser criado. Usa `size`, `attempts`, `rarity` e a faixa de altura; `pattern` escolhe a aparência |
| `spring`     | Um fluido vazando de uma parede de caverna: colocado onde há rocha acima, abaixo e em três lados, com um lado aberto, e posto para fluir                                                                                                                                                                                                                                                                                |

### Tamanho e forma

*formas*

| Chave           | Usada por                                      | Valor                        | Padrão                             | O que faz                                                                                                                                                                               |
| --------------- | ---------------------------------------------- | ---------------------------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | todos                                          | uma das formas acima         | `cluster`                          | Qual forma                                                                                                                                                                              |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | inteiro ou intervalo         | `6`, `32` para belt                | Quão larga é. O máximo é `8` para plate, spire, nodule e vent, `16` para basin; um valor acima do máximo registra um aviso e é cortado até ele. Um belt não tem máximo                  |
| `height`        | plate, geode, basin, spire, vent, tree         | int ou intervalo             | `1`, `8` para geode, `5` para tree | Quão alta ou espessa é                                                                                                                                                                  |
| `width`         | geode                                          | int ou intervalo             | `12`                               | A extensão total da bolsa                                                                                                                                                               |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                           | Sua base                                                                                                                                                                                |
| `slim`          | plate, largevein, nodule                       | booleano                     | `false`                            | `true`: Plate: uma camada mais fina. Largevein: ramos de um único bloco. Nodule: casca oca. `false`: plate e largevein mantêm a espessura e os ramos inteiros, e nodule continua sólido |
| `hanging`       | spire, vent                                    | booleano                     | `false`                            | `true`: cresce para baixo a partir de um teto em vez de para cima a partir de um chão. `false`: cresce para cima a partir de um chão                                                    |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                         | Como a largura diminui em direção à ponta. `straight` estreita de modo uniforme, `bell` mantém a largura embaixo e depois cai, `needle` afina de imediato até uma ponta longa           |
| `outline`       | geode                                          | nome do bloco                | nenhum                             | O bloco da crosta                                                                                                                                                                       |
| `fill`          | geode                                          | nome do bloco                | nenhum                             | O que preenche o meio. Se omitido, o meio fica oco                                                                                                                                      |
| `middle`        | geode                                          | nome do bloco                | nenhum                             | Uma casca entre o corpo e `outline`, a calcita de um geodo de ametista moderno                                                                                                          |
| `budding`       | geode                                          | nome do bloco                | nenhum                             | Colocado no lugar dos blocos do corpo voltados para o meio oco, como a ametista brotante. Requer `fill`                                                                                 |
| `buddingChance` | geode                                          | 0.0 a 1.0                    | `0.083`                            | Quantos desses blocos do corpo brotam                                                                                                                                                   |
| `crystal`       | geode                                          | nome do bloco                | nenhum                             | Crescido no oco ao lado de um bloco `budding`, como um aglomerado de ametista                                                                                                           |
| `crystalChance` | geode                                          | 0.0 a 1.0                    | `0.35`                             | Em quantos desses pontos cresce um                                                                                                                                                      |
| `crack`         | geode                                          | 0.0 a 1.0                    | `0`                                | A chance de um geodo estar aberto: um tubo do meio para fora, atravessando todas as camadas de um lado, preenchido com `fill`. Os geodos de ametista modernos usam `0.95`               |

### Posicionamento

*formas*

| Chave              | Usada por               | Valor                   | Padrão                   | O que faz                                                                                                                                                                                                                                                    |
| ------------------ | ----------------------- | ----------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surface`          | decoration, tree, spire | lista de nomes de bloco | nenhum                   | Sobre o que será colocado. Spire: o bloco em que a base deve se apoiar, ou do qual fica pendurada quando `hanging` é `true`. Uma entrada nomeia um bloco, um estado ou um valor de metadado, nas formas de um [alvo de substituição](#alvos-de-substituição) |
| `whole`            | spire, vent             | booleano                | `false`                  | `true`: é colocado só onde todos os seus blocos cabem. `false`: coloca os blocos que cabem e pula o resto                                                                                                                                                    |
| `seeSky`           | decoration              | booleano                | `true`                   | `true`: só coloca onde o céu é visível. `false`: coloca onde couber, com céu ou sem                                                                                                                                                                          |
| `checkStay`        | decoration              | booleano                | `true`                   | `true`: só coloca onde o bloco sobreviveria. `false`: coloca sem essa verificação                                                                                                                                                                            |
| `stackHeight`      | decoration              | int ou intervalo        | `1`                      | Quantos empilhar uns sobre os outros                                                                                                                                                                                                                         |
| `scatterX`         | decoration, tree        | int                     | `8`                      | Quanto se desloca para os lados                                                                                                                                                                                                                              |
| `scatterY`         | decoration, tree        | int                     | `4`                      | Quanto se desloca na vertical                                                                                                                                                                                                                                |
| `scatterZ`         | decoration, tree        | int                     | `8`                      | Quanto se desloca para os lados                                                                                                                                                                                                                              |
| `rarity`           | qualquer                | int                     | nenhum (`400` para belt) | Uma colocação a cada tantos chunks. Em um belt, isso espaça os belts; em qualquer outra forma, controla a entrada inteira, de modo que apenas um chunk em tantos sorteia seus `attempts`. `field` a ignora                                                   |
| `rarityIsPerChunk` | qualquer                | booleano                | `false`                  | `true`: transforma `rarity` em quantas colocações cada chunk recebe. `false`: `rarity` continua sendo a chance habitual                                                                                                                                      |

### Árvores

*formas*

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass"] }
}
```

Uma `tree` sem `log` ou `leaves` não gera nada, e avisa isso no log. Nomear uma `structure`, ou várias em `structures`, planta esse modelo em cada ponto em vez de fazer crescer uma árvore, e então `log` e `leaves` não são necessários; uma árvore baseada em modelo lê `turns`, `mirrors`, `integrity`, `lootTable` e `locateAs` exatamente como um `imprint`.

| Chave    | Usada por | Valor         | Padrão  | O que faz                                                        |
| -------- | --------- | ------------- | ------- | ---------------------------------------------------------------- |
| `log`    | tree      | nome do bloco | nenhum  | O bloco do tronco                                                |
| `leaves` | tree      | nome do bloco | nenhum  | O bloco das folhas                                               |
| `vines`  | tree      | booleano      | `false` | `true`: pendura trepadeiras das folhas. `false`: sem trepadeiras |

### Colocando modelos

*formas*

| Chave        | Usada por     | Valor            | Padrão   | O que faz                                                                                                                                                                                                                                                                                               |
| ------------ | ------------- | ---------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`  | imprint, tree | `namespace:name` | nenhum   | O modelo a colocar                                                                                                                                                                                                                                                                                      |
| `integrity`  | imprint, tree | 1 a 100          | `100`    | Porcentagem dos blocos do modelo que de fato aparecem                                                                                                                                                                                                                                                   |
| `lootTable`  | imprint, tree | `namespace:path` | nenhum   | A tabela de saque da qual todo baú dentro do modelo colocado é preenchido na primeira vez que é aberto, e qualquer outro contêiner que aceite uma, incluindo uma caixa de shulker ou o engradado de um mod. Cobre `structure` e todas as entradas de `structures`; cada baú sorteia sua própria semente |
| `respawn`    | imprint       | objeto           | nenhum   | Devolve o modelo colocado quando os jogadores o limpam. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                                                                                                                                         |
| `structures` | imprint, tree | lista            | nenhum   | Vários modelos para escolher, um colocado a cada vez. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para chances iguais. Substitui `structure`                                                                                                                    |
| `turns`      | imprint, tree | lista            | qualquer | Em que sentido pode ser colocado: `none`, `quarter`, `half`, `threequarter`. As entradas podem ter um `weight`. Se omitido, os quatro são igualmente prováveis                                                                                                                                          |
| `mirrors`    | imprint, tree | lista            | nenhum   | Espelha também: `none`, `leftright`, `frontback`, com `weight` opcional. Uma entrada que nomeia seu próprio peso é um objeto com `mirror` e `weight`, como `{ "mirror": "leftright", "weight": 2 }`, e uma entrada de `turns` do mesmo modo com `turn`                                                  |
| `at`         | imprint       | dois ints, x e z | nenhum   | Coloca exatamente uma vez nessas coordenadas de bloco na superfície, quando esse chunk é gerado, em vez de por sorteio. Veja [Estruturas em locais exatos](#estruturas-em-locais-exatos)                                                                                                                |
| `locateAs`   | imprint, tree | texto            | nenhum   | Registra toda estrutura que esta entrada coloca com esse nome, de modo que `/locate <name>` encontra a mais próxima. Veja [Encontrando estruturas colocadas](#encontrando-estruturas-colocadas)                                                                                                         |

Para uma forma que nenhum tipo integrado cobre, `imprint` é o caminho: construa-a como um modelo `.nbt` e coloque-o, com `structures` para variá-lo, `turns` e `mirrors` para girá-lo e `integrity` para dissolvê-lo em algo mais áspero que o arquivo que você desenhou.

### Estruturas em locais exatos

*formas*

Estruturas vanilla são fixadas em pontos exatos com `structureAt` nas configurações de `terrain`, como entradas `structure=x,z`, uma por linha: `"structureAt": ["villages=1000,-500"]`. **O x e o z são coordenadas de bloco, não de chunk**, e a estrutura é gerada no chunk que contém esse bloco; o poço de uma vila fica nesse próprio bloco, enquanto outras estruturas começam onde o jogo as começaria nesse chunk. Uma entrada por instância desejada. Seu espaçamento, separação, distância mínima de spawn e verificações de terreno plano ficam todos de lado, então o ponto é responsabilidade do pacote, e dois pontos fixados a menos de um chunk de distância colocam duas estruturas no mesmo chunk. Depois de fundada, a estrutura se assenta no chão do seu chunk pelas regras habituais.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500", "Fortress=-2000,300"]
  }
}
```

| Configuração  | Tipo                     | Padrão | O que faz                                                                                                                                                                                                                                                                              |
| ------------- | ------------------------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | lista de `structure=x,z` | nenhum | Fixa uma estrutura vanilla em um ponto exato, uma entrada por instância desejada. O x e o z são coordenadas de bloco, e a estrutura é gerada no chunk que contém esse bloco; seu espaçamento, separação, distância mínima de spawn e verificações de terreno plano ficam todos de lado |

Uma entrada `imprint` é fixada do mesmo modo com `"at": [x, z]` em sua forma, colocando exatamente uma vez nessas coordenadas na superfície quando esse chunk é gerado, em vez de por sorteio. Ela se combina com `locateAs`, então uma estrutura fixada também pode ser encontrada com /locate.

### Encontrando estruturas colocadas

*formas*

Uma entrada `imprint` com `"locateAs": "Crypt"` registra toda estrutura que coloca sob esse nome, e `/locate Crypt` então aponta para a mais próxima, com o nome oferecido no preenchimento com Tab. Só estruturas que já foram geradas podem ser encontradas, já que as estruturas de pacotes são colocadas por sorteio à medida que os chunks são criados, e não em uma grade que o jogo poderia prever. Os nomes ficam no save do mundo, então sobrevivem a reinicializações e funcionam em servidores. Um nome registrado assim também pode receber sua própria permissão com `gotoPlaceLevels`, de modo que um pacote decide separadamente de quem pode ser levado às suas próprias estruturas, à parte das vanilla.

Uma busca de estrutura encontra estruturas vanilla apenas onde o gerador da dimensão é o do overworld, do nether ou do end (`Village`, `Mansion`, `Temple`, `Mineshaft`, `Stronghold` e `Monument` no overworld, `Fortress` no nether, `EndCity` no end); um gerador plano, vazio ou outro não tem o que buscar, então esses nomes não encontram nada ali. Enquanto uma busca roda, um segundo `/locate` ou `/goto` responde que uma busca já está em andamento e não inicia outra. Os lugares lembrados de um nome contam cada ponto uma vez, e o mais próximo é medido na horizontal, ignorando a altura.

### Chaves de campos e veios

*formas*

| Chave       | Usada por   | Valor                         | Padrão                  | O que faz                                                                                                                                                                                                                                                 |
| ----------- | ----------- | ----------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | objeto                        | `{ "type": "speckle" }` | Como o campo é calculado. Mesmas chaves do `field` de um grupo de dureza, descritas em [O campo](03-blocks-and-items-2.md#o-campo): `speckle` com `chances` e `spread`, ou `seeded` com `cell`, `seeds`, `reach`, `arms` e `armReach`                     |
| `threshold` | field, vein | 0.0 a 1.0                     | `0.5` (`0.4` para vein) | Quão forte o campo precisa ser em um bloco para que ele seja colocado. Menor preenche mais                                                                                                                                                                |
| `fade`      | field       | int                           | `0`                     | Esmaece o topo da faixa em vez de terminá-la reta: ao longo deste número de blocos do topo do intervalo de altura, a chance de cada bloco ser colocado diminui passo a passo, o mesmo visual que o motor dá a `deepStone` onde ele encontra o mundo acima |
| `pattern`   | vein        | `default`, `banded` ou `tube` | `default`               | A aparência do depósito: um blob deformado, camadas empilhadas a cada poucos blocos ou tubos ocos serpenteando pela rocha                                                                                                                                 |
| `density`   | vein        | 0.0 a 1.0                     | `1.0`                   | A parcela dos blocos qualificados que são de fato colocados, uma moeda por bloco                                                                                                                                                                          |
| `rich`      | vein        | nome do bloco                 | nenhum                  | Colocado no quinto superior do intervalo do campo acima de `threshold`, o coração do depósito, no lugar dos blocos da entrada                                                                                                                             |
| `poor`      | vein        | nome do bloco                 | nenhum                  | Colocado nos dois quintos inferiores desse intervalo, a franja, no lugar dos blocos da entrada; o meio são os blocos da própria entrada. Se uma das faixas for omitida, os blocos da entrada são colocados ali                                            |
| `richAt`    | vein        | 0.0 a 1.0                     | `0.88`                  | Onde a faixa rica começa nesse intervalo: `0.88` limita o bloco rico ao oitavo mais forte do depósito, um número menor engorda o núcleo rico, `1.0` não deixa nenhum bloco rico                                                                           |
| `poorAt`    | vein        | 0.0 a 1.0                     | `0.4`                   | Onde os blocos da própria entrada começam: abaixo disso o bloco `poor` é colocado, então `0.4` dá uma franja dos dois quintos inferiores e `0.0` não deixa franja pobre. Limitado a `richAt`                                                              |

### Cinturões

*formas*

Um `belt` é uma bola muito maior que um chunk, usada para regiões de pedra e não para veios de minério. Seu `radius` é o tamanho da bola, e cada chunk calcula por conta própria onde começam as bolas próximas a ele, a partir da semente do mundo e do nome da própria entrada, de modo que um cinturão sai inteiro seja qual for a ordem de geração dos chunks, e nada é jamais gravado em um chunk vizinho.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Um belt ignora `attempts` e `spread`, já que é colocado por chunk e não por tentativa. `minHeight` e `maxHeight` são a faixa em que ficam os centros, e a bola se estende por `radius` além dessa faixa. `replace` decide o que ele consome, `biomes` e os limites de temperatura e precipitação são verificados no centro, então um cinturão aparece inteiro ou não aparece, em vez de ser cortado na borda de um bioma.

O custo cresce com o cubo de `radius`, e um `rarity` baixo o multiplica, então comece pelos padrões e aumente o raio devagar.

### Campos

*formas*

Um `field` não coloca nada em um ponto e tudo de uma vez. Em vez de escolher um ponto e construir uma forma em torno dele, ele faz uma pergunta a cada bloco do chunk, entre `minHeight` e `maxHeight`, e coloca onde a resposta é pelo menos `threshold`. A pergunta é a mesma que os grupos de dureza fazem, então os dois descrevem os mesmos veios, e um pacote pode criar um grupo e uma entrada que concordam.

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
| `threshold` | não         | 0.0 a 1.0 | `0.5`  | Quão forte o campo precisa ser antes de um bloco ser colocado                          |
| `field`     | sim         | objeto    | nenhum | O mesmo objeto que um grupo de dureza aceita, com os mesmos tipos `speckle` e `seeded` |

Um `threshold` baixo toma a maior parte do campo e dá veios largos; um alto toma apenas o miolo de cada aglomerado e dá pequenos bolsões espalhados. Com `speckle` você obtém muitas pintinhas minúsculas; com `seeded` obtém manchas mais redondas ou, com braços, nós com tentáculos se estendendo entre eles.

Como um belt, um field ignora `attempts` e `spread`, já que é consultado por chunk e não por tentativa, e nunca grava em um chunk vizinho. Ele é calculado a partir da semente do mundo e do nome da própria entrada, então a mesma semente sempre dá os mesmos veios, e duas entradas com nomes diferentes nunca se alinham. `replace`, `adjacent`, `biomes` e os limites de clima se aplicam como de costume.

Um veio de `field` é a única forma que você descreve em vez de escolher. Ele roda a mesma malha que os grupos de dureza usam, então `seeded` com alguns braços dá nós com tentáculos se estendendo em direção aos vizinhos, o que é um veio e não um blob, e `threshold` decide quanto dele é sólido o bastante para ser colocado:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

As chaves vão em um objeto `field` próprio, e não ao lado de `type`, já que `type` na forma já diz `field`.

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
| `smoothness`        | centered  | 1 a 8                    | `2`                            | Quantos sorteios de `range` são somados. A faixa chega a cerca de `range` vezes metade deste número a partir de `center`, então cada sorteio a alarga, e dentro dela mais veios se juntam perto de `center`. No padrão `2`, a faixa chega a `range` para cada lado |
| `veinHeight`        | sprawl    | int                      | a faixa de altura              | A altura de um veio                                                                                                                                                                                                                                                |
| `veinDiameter`      | sprawl    | int                      | `12`                           | A largura de um veio                                                                                                                                                                                                                                               |
| `verticalDensity`   | sprawl    | 1 a 100                  | `16`                           | O quão maciço é na vertical                                                                                                                                                                                                                                        |
| `horizontalDensity` | sprawl    | 1 a 100                  | `32`                           | O quão maciço é na horizontal                                                                                                                                                                                                                                      |
| `offsetMin`         | terrain   | int                      | `0`                            | Menor deslocamento em relação à superfície                                                                                                                                                                                                                         |
| `offsetMax`         | terrain   | int                      | `offsetMin`                    | Maior deslocamento em relação à superfície                                                                                                                                                                                                                         |
| `ceiling`           | cavern    | booleano                 | `false`                        | `true`: fixar no teto da caverna em vez de no piso. `false`: fixar no piso da caverna                                                                                                                                                                              |

## Mapas de estruturas

*gerando o mundo*

Um mapa de estruturas compõe modelos em uma única construção nomeada sobre uma grade, muito além do limite de 32 blocos de um único arquivo `.nbt`. Cada camada é desenhada como linhas de caracteres únicos, um caractere por célula, e fica empilhada uma altura de célula acima da camada anterior. No máximo 8 camadas de 8 por 8 células, o que, com a célula padrão de 32, dá 256 blocos de lado, a altura de construção do vanilla.

`<namespace>/structuremaps/*.json`

```json
{
  "name": "Castle",
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "at": [128, -64],
  "dimensions": [0],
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

Um mapa pode ser mantido em biomas escolhidos e longe do ponto de spawn:

```json
{
  "cell": 32,
  "spacing": 48,
  "chance": 40,
  "biomeTypes": ["FOREST", "PLAINS"],
  "noOceans": true,
  "minDistanceFromSpawn": 200,
  "dimensions": [-1],
  "dimensionsAreBlacklist": true,
  "layers": [
    {
      "palette": { "a": "mypack:ruin" },
      "map": ["a"]
    }
  ]
}
```

| Configuração             | Tipo                     | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------ | ------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`                   | texto                    | o nome do arquivo | Como o mapa é chamado nos logs                                                                                                                                                                                                                                                                                                                                                                               |
| `cell`                   | número                   | `32`              | O passo da grade em blocos, até 48. Um modelo menor que a célula fica no canto da célula, de modo que peças de tamanho total se encaixam sem emendas                                                                                                                                                                                                                                                         |
| `ground`                 | número                   | `0`               | Qual camada assenta na superfície do terreno. As camadas anteriores a ela escavam para baixo, e é assim que uma construção ganha porões                                                                                                                                                                                                                                                                      |
| `at`                     | dois números             | nenhum            | Fixa uma cópia em coordenadas de bloco exatas, do mesmo modo que `structureAt` fixa uma vila                                                                                                                                                                                                                                                                                                                 |
| `spacing`                | número                   | `0`               | Espalha cópias em uma grade com este tanto de chunks de distância, com variação a partir da semente do mundo. `0` não espalha nenhuma, então um mapa só com `at` constrói exatamente uma vez                                                                                                                                                                                                                 |
| `chance`                 | número                   | `100`             | A porcentagem de pontos da grade que constroem uma cópia                                                                                                                                                                                                                                                                                                                                                     |
| `depth`                  | número ou dois números   | nenhum            | Afunda a construção sob o terreno: o piso da camada `ground` fica esta quantidade de blocos abaixo da superfície amostrada, em vez de ficar nela. Dois números são um mínimo e um máximo, e cada cópia sorteia o seu a partir da semente do mundo. Vale para as cópias que o mapa espalha ou fixa com `at`; um mapa que uma vila ou uma cidade posiciona continua assentando a camada `ground` na superfície |
| `spawners`               | lista de ids de entidade | nenhum            | O mob de cada spawner dos modelos do mapa que foi salvo sem nenhum ou apenas com um porco. Uma entrada pode levar um peso, como `id=2`; um spawner salvo com um mob que não seja um porco o mantém. Um id que nada registra (a variante de entidade de um pacote enquanto `vanillaClients` está `true`) fica fora do sorteio                                                                                 |
| `loot`                   | id de tabela de saque    | nenhum            | A tabela de saque de cada baú e baú armadilhado dos modelos do mapa que foi salvo sem tabela de saque e sem itens; um baú salvo com qualquer um dos dois o mantém                                                                                                                                                                                                                                            |
| `respawn`                | objeto                   | nenhum            | Devolve a construção quando os jogadores a limpam. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                                                                                                                                                                                                                                                   |
| `dimensions`             | lista                    | todas             | Dimensões em que o mapa pode ser construído, por id ou `namespace:name` de um arquivo de dimensão do pacote                                                                                                                                                                                                                                                                                                  |
| `dimensionsAreBlacklist` | true/false               | `false`           | `true`: `dimensions` nomeia as dimensões a pular. `false`: nomeia as únicas em que construir                                                                                                                                                                                                                                                                                                                 |
| `biomes`                 | lista de ids de bioma    | todos             | Biomas em que o mapa pode ser construído, verificados no meio da sua área. Um nome sem namespace é procurado primeiro no namespace do pacote                                                                                                                                                                                                                                                                 |
| `biomeTypes`             | lista de texto           | todos             | Tipos de bioma (`FOREST`, `SANDY`, `OCEAN`) em que o mapa pode ser construído, somados a `biomes`                                                                                                                                                                                                                                                                                                            |
| `biomesAreBlacklist`     | true/false               | `false`           | `true`: `biomes` e `biomeTypes` são os a evitar. `false`: são os a usar                                                                                                                                                                                                                                                                                                                                      |
| `minDistanceFromSpawn`   | número                   | `0`               | Nenhuma cópia é construída mais perto do que essa quantidade de blocos do spawn do mundo                                                                                                                                                                                                                                                                                                                     |
| `noOceans`               | true/false               | `false`           | `true`: nenhuma cópia é construída onde o meio da área é um bioma oceânico                                                                                                                                                                                                                                                                                                                                   |
| `layers`                 | lista                    | nenhum            | As camadas, de baixo para cima, cada uma com um `palette` e um `map`                                                                                                                                                                                                                                                                                                                                         |

Uma paleta nomeia modelos pela chave de registro, a partir de `<namespace>/structures/` de um pacote.

| Valor                                       | O que faz                                                                                                                                                                        |
| ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | Toda célula `a` dessa camada coloca este modelo                                                                                                                                  |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Cada célula `a` sorteia na lista por peso, a partir da semente do mundo e do ponto da célula, então duas cópias da construção diferem, mas o mesmo mundo sempre constrói a mesma |
| `.`                                         | Uma célula vazia, nada é colocado                                                                                                                                                |

Toda cópia sorteia uma das quatro orientações a partir da semente do mundo e a construção inteira gira junto, modelos incluídos, de modo que paredes que se encontram entre células continuam se encontrando. A camada de chão assenta na superfície amostrada do terreno sob o meio da construção. Cada chunk constrói apenas a sua própria fatia da grade, então uma construção que abrange muitos chunks chega sem geração em cascata, seja qual for a ordem em que os chunks carregam. Um [terreno de vila](#terrenos-de-vilas) do tipo `template` também pode nomear um mapa como seu `structure`, o que faz do composto uma construção da vila.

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

| Configuração     | Tipo       | Padrão    | O que faz                                                                                                                                                                                                                                                                                |
| ---------------- | ---------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | número     | nenhum    | Segundos de um reinício até o seguinte, contados desde que a estrutura foi construída. Mínimo `10`; `0` desliga a reaparição. Obrigatório                                                                                                                                                |
| `playerDistance` | número     | `64`      | Nenhum reinício acontece enquanto um jogador estiver a menos desta quantidade de blocos da estrutura, até `256`; tenta de novo 15 segundos depois                                                                                                                                        |
| `loot`           | texto      | `emptied` | Quais baús são reabastecidos com a tabela de saque com que foram construídos, como listado abaixo                                                                                                                                                                                        |
| `spawners`       | booleano   | `true`    | `true`: coloca cada spawner de volta como foi construído, com mob e tempos. `false`: os spawners não são colocados de volta                                                                                                                                                              |
| `mobs`           | booleano   | `true`    | `true`: coloca de volta os mobs que o modelo contém, apenas em imprints, regiões de cavernas e mapas de estruturas. `false`: os mobs não são colocados de volta                                                                                                                          |
| `mobCap`         | número     | `0`       | O máximo de tipos de mob do modelo vivos na estrutura depois de um reinício, até `64`. `0` é quantos o modelo contiver. Um valor fora de `0` a `64` é registrado e `0` é usado. Conta cada mob que o modelo contém, e atua apenas em imprints, regiões de cavernas e mapas de estruturas |
| `keepPortals`    | true/false | `false`   | `true`: uma reconstrução deixa sozinhos todos os blocos de portal e de portway que estão na estrutura, para que um portão colocado nela sobreviva. Vale para mapas de estrutura, vilarejos, impressões, regiões de caverna e masmorras                                                   |
| `skipClaimed`    | true/false | `false`   | `true`: nenhuma reinicialização acontece enquanto algum chunk que a estrutura cobre estiver reivindicado por um jogador ou equipe; ela tenta de novo 15 segundos depois                                                                                                                  |
| `rebuild`        | texto      | `none`    | Quais blocos são colocados de volta, como listado abaixo                                                                                                                                                                                                                                 |

| Valor               | O que faz                                                                                                                                |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Os baús ficam como estão                                                                                                                 |
| `loot: "emptied"`   | Só um baú sem nada dentro é reabastecido; um que ainda tenha itens os mantém                                                             |
| `loot: "all"`       | Todo baú é esvaziado e reabastecido                                                                                                      |
| `rebuild: "none"`   | Nenhum bloco é colocado de volta                                                                                                         |
| `rebuild: "broken"` | Um bloco do modelo só é colocado de volta onde agora há ar ou algo substituível, para que as construções dos jogadores sejam preservadas |
| `rebuild: "full"`   | Todo bloco do modelo é colocado de novo, por cima do que estiver ali                                                                     |

Uma reconstrução que mantém os portais e espera as reivindicações terminarem:

```json
{
  "respawn": { "after": 1200, "rebuild": "full", "keepPortals": true, "skipClaimed": true }
}
```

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
  "dimensions": [0],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["OCEAN", "RIVER"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20], "maxRoomSize": 9 },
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
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" },
  "retrogen": true
}
```

| Chave                    | Tipo                               | Padrão                           | O que faz                                                                                                                                                                                                                                                   |
| ------------------------ | ---------------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                         | `false`                          | `true`: o dungeon também é construído em chunks salvos antes de ele existir, quando a configuração `retrogen` está ligada. Cada chunk o registra com um token próprio, e um chunk que um mapa de estruturas reivindica é pulado. Veja [Retrogen](#retrogen) |
| `requires`               | lista de strings                   | nenhum                           | Ids de mod, namespaces do pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                               |
| `name`                   | texto                              | o nome do arquivo                | Nome nos logs                                                                                                                                                                                                                                               |
| `themes`                 | lista de `id` ou `id=peso`         | nenhum, obrigatório              | O conjunto de temas. Cada local sorteia um tema dele. Um tema que o bioma, a dimensão ou a altura do local recusa fica de fora. Se nenhum sobrar, o local não recebe dungeon                                                                                |
| `dimensions`             | lista de ids ou nomes              | `[0]`, o Overworld               | Dimensões em que o dungeon pode gerar, por id ou `namespace:name` de um arquivo de dimensão do pacote                                                                                                                                                       |
| `dimensionsAreBlacklist` | true/false                         | `false`                          | `true`: transforma `dimensions` na lista de dimensões a evitar. `false`: `dimensions` lista as únicas dimensões em que ele pode gerar                                                                                                                       |
| `chance`                 | 1 a 100                            | `75`                             | Percentual de locais que têm um dungeon, sorteado uma vez por local a partir da seed do mundo                                                                                                                                                               |
| `minDistance`            | 0 a 100000 blocos                  | `600`                            | Menor distância entre dois locais deste dungeon, ou do seu `group`, medida no maior entre x e z                                                                                                                                                             |
| `group`                  | texto                              | o id próprio do dungeon          | Dungeons do mesmo grupo mantêm os locais afastados pelo maior `minDistance` do grupo                                                                                                                                                                        |
| `minDistanceFromSpawn`   | 0 a 100000 blocos                  | `0`                              | Um local tão perto do spawn do mundo é recusado                                                                                                                                                                                                             |
| `noOceans`               | true/false                         | `true`                           | `true`: recusa um local cujo bioma central é um oceano. `false`: locais em oceano são permitidos                                                                                                                                                            |
| `biomes`                 | lista de ids de bioma              | nenhum                           | Filtro de bioma, como nas entradas de worldgen                                                                                                                                                                                                              |
| `biomeTypes`             | lista de nomes de tipo de bioma    | nenhum                           | Filtro de bioma por tipo, como `OCEAN` ou `RIVER`. Os temas acrescentam os próprios filtros                                                                                                                                                                 |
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
| `node`                 | true/false                                         | `false`                       | `true`: marca o cômodo como um nó, que recebe um tier de mob mais alto e um baú a mais. `false`: um cômodo comum                                                                        |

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
| `boss.count`                | 1 a 16                                                | `1`                                       | Spawners no cômodo do chefe                                                                                                                 |
| `boss.decor`                | lista de nomes de decorador                           | nenhum                                    | Os decoradores do tema que rodam no cômodo do chefe, como `decor` faz em um tipo de cômodo. Não rodam em um cômodo do chefe feito de modelo |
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
  "dimensions": [0],
  "biomeTypes": ["FOREST=3", "PLAINS", "HILLS"],
  "notBiomeTypes": ["SANDY"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_island"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "weight": 5 },
               { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
    "floors": [ { "block": "minecraft:stonebrick" } ],
    "ceilings": [ { "block": "minecraft:stonebrick" } ],
    "pillars": [ { "block": "minecraft:stone_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" },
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
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "chance": 60, "kinds": ["library"] }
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
    "carpet": { "type": "floorPatch", "block": ["minecraft:carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:web"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Chave                                                | Tipo                                      | Padrão                | O que faz                                                                                                                                                                                                                                                                                                                |
| ---------------------------------------------------- | ----------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                           | lista de strings                          | nenhum                | Ids de mod, namespaces do pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                            |
| `name`                                               | texto                                     | o nome do arquivo     | Nome nos logs                                                                                                                                                                                                                                                                                                            |
| `weight`                                             | número                                    | `1`                   | A parcela do tema no sorteio de temas de um dungeon                                                                                                                                                                                                                                                                      |
| `dimensions`, `dimensionsAreBlacklist`               | lista de ids ou nomes, true/false         | todas as dimensões    | Filtro de dimensão, como em um dungeon, por ids ou `namespace:name`                                                                                                                                                                                                                                                      |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | listas, as entradas podem ser `name=peso` | todos os biomas       | Filtro de bioma por nome, por tipo, e as duas exclusões. Um peso é a parcela daquele bioma, então um conjunto por bioma pode ser montado a partir de vários temas                                                                                                                                                        |
| `minY`, `maxY`                                       | y do bloco                                | os limites do dungeon | A faixa em que os pisos mais alto e mais baixo do dungeon devem ficar. Um local que não tem cômodo nela perde o tema                                                                                                                                                                                                     |
| `blocks`                                             | objeto de listas                          | `walls` obrigatório   | As famílias de blocos, como mostra a tabela abaixo. Cada entrada é um objeto de bloco                                                                                                                                                                                                                                    |
| `mobs`                                               | objeto de tier para lista                 | nenhum                | Os mobs de cada tier. Veja Tiers de mob                                                                                                                                                                                                                                                                                  |
| `spawnGroups`                                        | lista                                     | nenhum                | Grupos nomeados de mobs, com uma faixa de profundidade, os tipos de cômodo em que entram e uma `chance` de 0 a 100 (padrão 100) de que um grupo seja considerado para um spawner. Um grupo que a chance derruba é pulado, como um fora da sua faixa de profundidade                                                      |
| `loot`                                               | objeto de conjunto para lista             | nenhum                | As entradas de baú de cada conjunto de saque. Veja Conjuntos de saque                                                                                                                                                                                                                                                    |
| `lootLevels`                                         | 1 a 12                                    | `6`                   | O nível de baú mais alto. O nível do baú vem da profundidade, escalado para isto, mais `lootBonus`                                                                                                                                                                                                                       |
| `lootBonus`                                          | número                                    | `0`                   | Somado a cada nível de baú do tema                                                                                                                                                                                                                                                                                       |
| `swampy`                                             | true/false                                | `false`               | `true`: o piso de todo cômodo comum (não os de entrada, de chefe, de caverna ou de poço, nem um cômodo feito de modelo) é o bloco `liquid` do tema, no mesmo nível da superfície por onde se anda. Degraus de porta, poços e pilares ficam secos. `false`: os pisos ficam secos                                          |
| `swampPercent`                                       | 1 a 100                                   | `100`                 | Usada com `swampy`. A parte do piso que é líquida. `100`: o piso inteiro, como `swampy` sozinho. Menos: poças redondas separadas com uns cinco blocos de largura e um de profundidade, com piso seco entre elas, posicionadas por uma semente do cômodo. Degraus de porta, poços e pilares ficam secos de qualquer forma |
| `decorators`                                         | objeto de nome para decorador             | nenhum                | Decoradores que os tipos de cômodo, e o `boss` da masmorra, podem nomear em `decor`. Veja Decoradores do tema                                                                                                                                                                                                            |
| `rolls`, `difficulty`, `decay`                       | como em um dungeon                        | nenhum                | Padrões do tema. Vale o valor próprio do dungeon, depois as regras de profundidade                                                                                                                                                                                                                                       |
| `append`                                             | texto ou lista de ids de tema             | nenhum                | Transforma o arquivo em um acréscimo a esses temas. Veja Acréscimos a temas                                                                                                                                                                                                                                              |

Um objeto de bloco recebe `block`, que é o id do bloco, e opcionalmente `meta`, que por padrão é 0, `weight`, que por padrão é 1 e vale pelo menos 1, e `properties`, um mapa de nomes de estado do bloco para valores. Cada dungeon escolhe um bloco por família, e o sorteio `variability` permite que um cômodo escolha outro.

Uma entrada de família também pode ser escrita como texto, `id`, `id:meta`, `id=weight` ou `id:meta=weight`, e o `block` de um objeto pode levar o meta como sufixo, `minecraft:wool:14`. Um bloco que nada registra, como um de um mod que não está instalado, é deixado de fora com uma linha de log, e a família recorre ao próximo, como mostra a tabela seguinte.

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
  "walls": [ { "block": "minecraft:stonebrick", "weight": 5 }, { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
  "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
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
  "carpet": { "type": "floorPatch", "block": ["minecraft:carpet@14", "minecraft:carpet@11", "minecraft:carpet@5"], "percent": 100, "pick": "room" },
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
    "walls": [ { "block": "minecraft:stonebrick", "meta": 1, "weight": 4 } ],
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
- Os `biomeTypes` de um tema são os nomes do dicionário de biomas do 1.12.2, em maiúsculas, como `OCEAN`, `FOREST` e `PLAINS`.

## Terrenos de vilas

*gerando o mundo*

`<namespace>/villages/*.json`

O caminho do arquivo é o nome do terreno, que `villagePieces` pode então nomear para mantê-lo ou descartá-lo.

Um arquivo aqui acrescenta uma peça que as vilas podem construir, junto com as do vanilla. Dois tipos, escolhidos com `type`.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa. Uma chave marcada para um tipo é lida somente por esse tipo.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "profession": "minecraft:farmer",
  "career": 1,
  "ground": "minecraft:dirt",
  "apron": 2,
  "requires": ["mypack"]
}
```

### Cada terreno

*terrenos de vilas*

| Chave        | Usada por | Valor                                         | Padrão           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------ | --------- | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`       | todos     | `farm` ou `template`                          | `farm`           | Que tipo de terreno                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`     | todos     | int                                           | `3`              | Com que frequência este terreno é escolhido em relação aos outros do pacote                                                                                                                                                                                                                                                                                                                                                    |
| `leastCount` | todos     | int                                           | `1`              | O mínimo por vila, antes de somar o tamanho da vila                                                                                                                                                                                                                                                                                                                                                                            |
| `mostCount`  | todos     | int                                           | `4`              | O máximo por vila, antes de somar o tamanho da vila                                                                                                                                                                                                                                                                                                                                                                            |
| `width`      | todos     | int                                           | `7`              | Tamanho ao longo do caminho                                                                                                                                                                                                                                                                                                                                                                                                    |
| `height`     | todos     | int                                           | `4`              | Altura liberada acima do chão                                                                                                                                                                                                                                                                                                                                                                                                  |
| `depth`      | todos     | int                                           | `9`              | Tamanho afastando-se do caminho                                                                                                                                                                                                                                                                                                                                                                                                |
| `apron`      | todos     | int                                           | `2`              | Quanto o chão pode diferir do nível da estrada sob o terreno antes de ser recusado ou deslizado ao longo da estrada: esse tanto de blocos de aterro sob ele, ou de corte em uma elevação acima dele, e não mais que isso entre seu canto mais alto e o mais baixo. Um terreno largo em colinas precisa de mais. Se for muito alto, o terreno forma terraços direto em uma encosta, o que, no lugar errado, devora uma montanha |
| `ground`     | todos     | nome do bloco                                 | `minecraft:dirt` | O que é compactado por baixo em uma encosta                                                                                                                                                                                                                                                                                                                                                                                    |
| `requires`   | todos     | lista de ids de mods ou namespaces de pacotes | nenhum           | O terreno é deixado de fora, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                               |

Todo terreno de pacote é oferecido às vilas como uma única entrada, então `weight` decide qual dos seus terrenos é escolhido quando uma vila pede um. Qual terreno uma colocação usou é gravado nos dados da própria vila, de modo que ela é reconstruída corretamente ao carregar.

### Fazendas

*terrenos de vilas*

Uma `farm` é o campo do vanilla, descrito em vez de codificado: um terreno do tamanho que você pedir, contornado por um bloco, preenchido com fileiras de solo separadas por canais de água, plantado com uma cultura escolhida por bloco a partir da sua lista.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:log",
  "water": true,
  "rowWidth": 2
}
```

| Chave      | Usada por | Valor                   | Padrão               | O que faz                                                                                                     |
| ---------- | --------- | ----------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------- |
| `crops`    | farm      | lista de nomes de bloco | trigo                | Plantada uma por bloco, em um estágio de crescimento aleatório                                                |
| `edge`     | farm      | nome do bloco           | `minecraft:log`      | A moldura ao redor do terreno                                                                                 |
| `soil`     | farm      | nome do bloco           | `minecraft:farmland` | Do que as fileiras são feitas                                                                                 |
| `water`    | farm      | booleano                | `true`               | `true`: coloca um canal de água entre as fileiras. `false`: nenhum canal de água é colocado entre as fileiras |
| `rowWidth` | farm      | int                     | `2`                  | Quão larga é cada fileira de solo                                                                             |

### Construído a partir de modelos

*terrenos de vilas*

Um `template` coloca, em vez disso, uma das suas estruturas `.nbt`, virada para o caminho da vila.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "lootTable": "mypack:chests/smithy",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Um `template` cujo `structure` nomeia um dos seus [mapas de estruturas](#mapas-de-estruturas) coloca o composto inteiro como terreno. O tamanho do terreno vem então do mapa, sua área e suas camadas empilhadas vezes a célula, então `width`, `height`, `depth` e `integrity` não são lidos. As camadas anteriores ao `ground` do mapa escavam para baixo como porões, e as células ponderadas da paleta ainda são sorteadas por construção, então duas torres do mesmo mapa podem ser diferentes.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Chave            | Usada por | Valor            | Padrão    | O que faz                                                                                                                                                               |
| ---------------- | --------- | ---------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template  | `namespace:name` | nenhum    | O modelo a colocar, ou um dos seus mapas de estruturas, que então define o tamanho do terreno                                                                           |
| `integrity`      | template  | 1 a 100          | `100`     | Porcentagem dos blocos do modelo que aparecem                                                                                                                           |
| `lootTable`      | template  | `namespace:path` | nenhum    | A tabela de saque da qual todo baú dentro do modelo colocado é preenchido na primeira vez que é aberto. Um terreno que nomeia um mapa de estruturas é deixado como está |
| `respawn`        | template  | objeto           | nenhum    | Devolve o terreno quando os jogadores o limpam. [Estruturas que reaparecem](#estruturas-que-reaparecem)                                                                 |
| `villagers`      | todos     | int              | `0`       | Quantas pessoas o terreno gera                                                                                                                                          |
| `villagerEntity` | todos     | `namespace:name` | um aldeão | Quem mora ali, como uma variante de entidade sua                                                                                                                        |
| `villagerX`      | todos     | int              | `1`       | Onde aparecem, ao longo do terreno                                                                                                                                      |
| `villagerY`      | todos     | int              | `1`       | Onde aparecem, acima do piso                                                                                                                                            |
| `villagerZ`      | todos     | int              | `1`       | Onde aparecem, para dentro do terreno                                                                                                                                   |
| `profession`     | todos     | `namespace:name` | aleatória | A profissão que cada aldeão do terreno assume. Um terreno que nomeia uma profissão gera aldeões comuns quando `villagerEntity` está vazio                               |
| `career`         | todos     | inteiro          | aleatória | A carreira dentro dessa profissão, contada a partir de `1`, com as suas primeiras trocas. Um número além das carreiras da profissão assume a última                     |
| `orderSign`      | template  | texto            | nenhum    | A palavra `sign` de uma ordem, sem diferenciar maiúsculas. O terreno ergue essa placa e a ordem abre no baú ao lado, só para trabalhadores livres                       |
| `orderX`         | template  | int              | `1`       | Onde a placa fica, ao longo do terreno                                                                                                                                  |
| `orderY`         | template  | int              | `1`       | Onde a placa fica, acima do piso                                                                                                                                        |
| `orderZ`         | template  | int              | `1`       | Onde a placa fica, para dentro do terreno                                                                                                                               |

## Mapas de layout de cidades

*gerando o mundo*

Um mapa de cidade desenha a planta das ruas de uma vila em uma grade, um caractere por célula, e a vila é disposta a partir do desenho em vez de crescer. Ruas, praças e terrenos saem como as mesmas peças que uma vila crescida usa, então toda opção de estrada, ponte, cais, beco sem saída, poste de luz, cul-de-sac e peça central de praça se aplica sem alterações. O modelo de mundo nomeia o mapa em `villageLayout`.

`<namespace>/citymaps/*.json`

```json
{
  "name": "Downtown",
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:concrete:14" },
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

| Configuração | Tipo   | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ------ | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | texto  | o nome do arquivo | Como o mapa é chamado nos logs                                                                                                                                                                                                                                                                                                                                                                                       |
| `cell`       | número | `48`              | O passo da grade em blocos, de 8 a 128. As estradas correm pelo meio de suas células, na largura de estrada do pacote, e os terrenos ficam centralizados nas suas, então uma célula precisa do maior terreno mais espaço para dar de frente para a rua                                                                                                                                                               |
| `palette`    | objeto | nenhum            | O que cada caractere dispõe, listado abaixo                                                                                                                                                                                                                                                                                                                                                                          |
| `map`        | lista  | nenhum            | As linhas, até 64 por 64 células. Uma linha mais curta que a mais larga fica aberta depois do seu fim                                                                                                                                                                                                                                                                                                                |
| `settings`   | objeto | nenhum            | Configurações de vila apenas para este mapa, sob os nomes que um modelo de mundo usa, como `villagePathCenterBlock`. Elas prevalecem sobre as do modelo, e as configurações de vila do próprio bioma ainda prevalecem sobre elas. As chaves que decidem onde as vilas começam, como `villageCitySpacing`, são lidas apenas das configurações de vila do pacote, então o `settings` de um mapa nunca se aplica a elas |

| Valor                                                                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Uma sequência de células de rua ao longo de uma linha ou coluna vira uma caixa de estrada na largura de estrada do pacote. Onde uma sequência de linha cruza uma de coluna, o cruzamento é pintado como qualquer outro. Uma célula de rua isolada, sem sequência em nenhum eixo, é disposta como um pequeno toco ao longo da linha                                                                                                                                                                                                                       |
| `"+": "plaza"`                                                          | Um poço com seu anel de praça. As sequências passam por células de praça, então as ruas se encontram no poço, e uma praça em um cruzamento ergue seu poço, ou sua peça central `villageWellStructure`, no meio do cruzamento como uma rotatória. A primeira praça do arquivo é o poço da própria vila, o que fixa o mapa no ponto onde a vila é fundada; um mapa sem nenhuma fica centralizado ali                                                                                                                                                       |
| `"a": "alley"`                                                          | Uma passagem estreita. Construções dão de frente para ela, mas ela não conecta nada, a regra do beco como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `"J": "junction"`                                                       | Uma célula de rua disposta nas duas direções, de modo que um cruzamento se ergue ali mesmo onde o desenho passa em apenas um sentido. O braço que a atravessa tem uma célula de comprimento                                                                                                                                                                                                                                                                                                                                                              |
| `"b": "bulb"`                                                           | Uma célula de rua que termina em um cul-de-sac. Quando um mapa tem uma célula bulb, apenas pontas de estrada situadas em células bulb recebem um bulb, e todas as que têm espaço para isso recebem; um mapa sem ela mantém três pontas em quatro                                                                                                                                                                                                                                                                                                         |
| `"E": { "kind": "elevated", "height": 8 }`                              | Uma célula de rua elevada a um deck `height` blocos, de 2 a 64, acima do terreno mais alto sob seu trecho de células elevadas unidas, com uma rampa de um bloco por linha em cada ponta. Um cruzamento de ruas dentro do trecho sobe com ele. Um trecho cujo deck ou rampas alcançariam uma linha que uma ferrovia ou um poço mantém em seu próprio nível permanece ao nível do chão, com uma linha no log. Qualquer valor pode ser escrito como objeto dessa forma, com `kind` nomeando a palavra                                                       |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Uma rua disposta e pavimentada com suas próprias chaves de estrada, que prevalecem sobre as do mapa e do modelo. Sua largura segue seu próprio `villagePathExtraWidth`, `villagePathSidewalkWidth` e linha, e sua superfície, linhas e calçadas seguem suas próprias chaves de bloco, então uma avenida ou uma viela é desenhada com uma marca própria. Uma sequência usa as chaves de sua primeira célula que define alguma. Por mais larga ou estreita que seja, uma rua desenhada continua sendo uma rua: nunca é tomada por um beco ou um cul-de-sac |
| `"T": "mypack:tower"`                                                   | Uma célula de terreno, disposta a partir dessa definição de terreno, centralizada na célula e voltada para a rua mais próxima                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | O mesmo, sorteado por peso a partir da semente do mundo e do ponto da célula, então o mesmo mundo sempre dispõe o mesmo terreno ali                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `"g": "grow"`                                                           | Deixada para o crescimento. Com `villagePlotsLeast` definido, os distritos crescidos e o preenchimento de ruas ocupam essas células e se espalham para fora a partir do mapa; sem ele, a célula permanece aberta                                                                                                                                                                                                                                                                                                                                         |
| `.`                                                                     | Terreno aberto, nada disposto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

Todo mapa sorteia uma das quatro orientações a partir da semente do mundo e gira inteiro, de modo que uma planta se lê igual de qualquer lado. As estradas são dispostas primeiro, então um terreno que se sobreporia a uma estrada ou a outro terreno é deixado aberto com uma linha no log, e um nome de terreno que nenhum pacote fornece deixa sua célula aberta do mesmo modo. O mapa não muda como as peças são vestidas: as chaves de estrada, `villageBlocks`, os postes de luz e a substituição do poço são todos lidos como em uma vila crescida. Nada cresce a partir de um mapa desenhado: nenhum beco é preenchido ao lado de suas ruas, e as pontas de suas estradas recebem seus bulbs, três em quatro como de costume ou como suas células bulb determinam, mas nenhuma casa ao longo delas.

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

| Configuração          | Tipo                   | Padrão  | O que faz                                                                                                                                                                                                                                      |
| --------------------- | ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | booleano               | `false` | `true`: assenta as ruas de cidade próprias do RDPL. Uma cidade contínua precisa dele `true`. `false`: nenhuma rua de cidade própria do RDPL é assentada                                                                                        |
| `villageCitySpacing`  | int, 0 a 256           | `0`     | `1` faz de todo distrito uma cidade, e é isso que torna a cidade contínua. Na 1.12.2 só `1` muda alguma coisa: `0` e qualquer outro número mantêm as vilas semeadas por `structureSpacing` como antes                                          |
| `villageBlockSizes`   | lista de `size=weight` | vazio   | Qual a profundidade dos quarteirões entre ruas paralelas, sorteada uma vez por distrito, de modo que a cidade mistura grades finas e grossas                                                                                                   |
| `villagePlotsMost`    | int, 0 ou mais         | `0`     | O máximo de terrenos que um distrito acomoda. 0 não define teto                                                                                                                                                                                |
| `villagePlotsBackRow` | booleano               | `true`  | `true`: acomoda um terreno atrás de todo terreno voltado para uma rua, para que o interior de cada quarteirão também seja construído. `false`: nenhum terreno é acomodado atrás deles, então o interior de cada quarteirão fica sem construção |

Um distrito é um quadrado do mundo com o dobro da largura do maior terreno, mais uma praça e uma rua de cada lado, arredondado para 16 blocos e nunca abaixo de 96. Todas as outras configurações de rua, dos blocos da pista a postes, pontes, túneis e esgotos, vestem uma cidade contínua como vestem qualquer outra. `villagePlotsLeast` não tem efeito, já que todo distrito já é uma cidade inteira. Um distrito cujo plano tem dois ou menos terrenos e poços fica vazio, como qualquer cidade desse tamanho.

**Como as ruas se encontram.** Todo distrito funda seu poço no mesmo chunk do distrito e leva sua cruz principal, as duas ruas que se cruzam no seu poço, até a borda do distrito. Por isso as ruas da cruz de distritos vizinhos se alinham em avenidas retas que seguem pelo mundo todo, e se encontram na costura entre dois distritos sem que um olhe para o outro. Nada que um distrito traça passa da sua borda, então um distrito sai igual não importa qual vizinho foi gerado primeiro, e o seu poço nunca muda de lugar.

**Quanto custa.** Todo chunk de uma cidade contínua é construído, então terreno novo custa em toda parte o que custa o centro de uma cidade grande: colocar os prédios e iluminá-los. Um jogador voando rápido ultrapassa a geração, e a taxa de ticks cai enquanto distritos novos são gerados. Pré-gerar o terreno onde os jogadores começam, com `pregenOnNewWorld` ou `/rdplserver pregen`, e uma distância de visão moderada mantêm isso sob controle, mas o TPS continua mais baixo que em um mundo comum enquanto os jogadores exploram terreno novo. O save cresce com o terreno explorado, como qualquer terreno construído. O jogo mantém na memória só as vilas a até 96 chunks de um jogador ou do spawn, guarda as outras junto ao registro de vilas do save e lê uma de volta, exatamente como era, quando o terreno perto dela é gerado de novo.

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

| Configuração          | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                         |
| --------------------- | -------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booleano | `false` | `true`: atualiza chunks salvos antes de uma entrada existir, para toda entrada de worldgen marcada com `"retrogen": true`. Com `false`, os chunks que já existem são deixados em paz                                                                                              |
| `adoptExistingChunks` | booleano | `false` | O que acontece na primeira vez que um chunk antigo é visto: `true`: ele é carimbado como se este pacote já o tivesse gerado e nunca é atualizado; `false`: é atualizado como qualquer outro. Para preencher um mundo existente, defina `retrogen` como `true` e este como `false` |

Uma entrada com `"retrogen": true` é gerada em chunks que foram salvos antes de você a adicionar. Cada chunk registra o que já recebeu, então nada é feito duas vezes.

O sinalizador da entrada apenas marca uma entrada como elegível. A atualização acontece quando a configuração `retrogen` é `true`, que um pacote define em seu bloco `settings`, e vem como `false` por padrão. Junto dela, `adoptExistingChunks` decide o que acontece na primeira vez que um chunk antigo é visto: `true`, o chunk é marcado como se este pacote já o tivesse gerado e nunca é atualizado; `false`, é atualizado como qualquer outro. Definir `retrogen` como `true` enquanto `adoptExistingChunks` também está `true` não faz nada, porque todo chunk antigo é descartado antes de poder entrar na fila. Para preencher um mundo existente, defina `retrogen` como `true` e `adoptExistingChunks` como `false` ao mesmo tempo.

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

Mudar `retrogenKey` na config torna todo chunk elegível de novo, o que acrescenta os novos veios por cima dos antigos, então a densidade dobra. Isso é deliberado, e é por isso que a chave é manual.

Uma [masmorra](#dungeons-procedurais) participa do mesmo modo com `"retrogen": true` no seu arquivo, `false` por padrão. Ela é construída em chunks salvos que nunca a tiveram, cada masmorra com um token próprio, e um chunk que um mapa de estruturas reivindica fica como está. Uma masmorra só tem parte em um chunk que o seu sítio alcança, então a maioria dos chunks não recebe nada.

```json
{
  "themes": ["mypack:stone_crypt"],
  "retrogen": true
}
```

Quando uma passada alcançou todos os chunks na fila, o cartão integrado `rdpl:retrogen_done` aparece para todos online, se um pacote define um cartão com esse id. Veja [Regras integradas](08-game-modes.md#regras-integradas).

Quantos chunks salvos são atualizados por tick é definido por `retrogenChunksPerTick`, na categoria `worldgen` da configuração, com `2` por padrão. Um valor maior termina antes, mas trava mais.

## Pré-geração

*gerando o mundo*

Criar o terreno de um mundo com antecedência, para que ninguém gere chunks durante o jogo: sem lag de chunks, um tamanho conhecido em disco e uma única espera no início em vez de uma primeira hora engasgada.

Os primeiros 12 chunks ao redor do spawn são sempre assumidos, seja o que for que um pacote diga, porque o jogo cria exatamente essa quantidade sozinho antes de qualquer um entrar. Deixado em paz, esse terreno chega sem iluminação e é vestido um chunk por vez conforme o jogador o percorre; assumido, ele é finalizado em uma única passada e o jogador pousa em um terreno já pronto. `pregenOnNewWorld` define até onde ir além disso, e o comando executa uma pré-geração manualmente.

`/rdplserver pregen <radius>` cria todo chunk dentro desse número de chunks do ponto onde é executado. `status` diz em que ponto está, `stop` a encerra, e `<radius> relight` executa apenas a passada de iluminação sobre um terreno que já existe, vestindo as junções que a execução não conseguiu alcançar e deixando em paz qualquer coisa nunca criada.

Enquanto uma execução está em andamento, todos ficam retidos: transformados em espectadores, mantidos no lugar, com uma linha pulsante no meio da tela e o mundo pausado ao redor. O modo em que cada jogador chegou é gravado no jogador no momento em que ele é retido, então um save feito no meio da execução, uma falha ou uma reconexão nunca deixa ninguém preso como espectador; o fim da execução devolve exatamente o modo que tirou, ou o `worldGameMode` do pacote quando um está definido. O progresso é anunciado a cada décimo do caminho, cada execução reilumina o seu próprio quadrado ao terminar e, quando tudo está pronto, os jogadores são liberados e recebidos. Uma execução que termina, e não uma que é interrompida, também roda a função `pregenRuns` do pacote e dispara o [evento de script](09-control-1.md#eventos-de-script) `pregen_done`. Até onde cada dimensão foi criada fica salvo no mundo, então um mundo concluído nunca roda de novo, a menos que algum dos arquivos em que o terreno de uma dimensão vive desapareça do disco, o que é percebido e faz essa dimensão ser refeita.

Em um pacote, essas chaves vão no bloco `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo), como qualquer outra chave de `chunks`. Todas elas mostradas, com `pregenBorderLimit` sendo a única ausente, já que apenas a config a contém:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": [0, -1],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": [1],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenKeepLoaded": 2048,
    "pregenPauseAbove": 2000,
    "pregenMillisPerRound": 200,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenRelightSays": "Lighting your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "pregenRuns": "rubyworld:after_pregen",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "welcomeSays": ["Welcome to Ruby World!", "-1=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"]
  }
}
```

### O que é feito

*pré-geração*

`config/mct_resourcedatapackloader_mixin.cfg`

```ini
chunks {
    I:pregenBorderLimit=8192
}
```

| Chave                         | O que faz                                                                                                                                                                                                                                                                                                                                                                   | Por que defini-la                                                                                        |
| ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Raio em chunks criados ao redor do spawn antes de alguém jogar. 12 é o piso e 0 significa esse piso em vez de nada, já que o jogo cria 12 chunks ao redor do spawn por conta própria de qualquer jeito: a execução assume esse terreno e o ilumina em uma única passada em vez de deixá-lo chegar aos poucos atrás do jogador. Aumente para ir mais longe do que o jogo vai | Define até onde um pacote chega além do terreno que o jogo já cria                                       |
| `pregenDimensions`            | Quais dimensões são criadas, em ordem, cada uma ao redor do seu próprio spawn, por id ou `namespace:name` de um arquivo de dimensão do pacote                                                                                                                                                                                                                               | Adicione o nether, o end ou suas próprias dimensões                                                      |
| `pregenAllDimensions`         | Toda dimensão registrada em vez de uma lista, começando pelo overworld                                                                                                                                                                                                                                                                                                      | Pacotes com muitas dimensões. As dimensões de todos os mods contam, então cuidado com o tamanho          |
| `pregenDimensionsWhenEntered` | Estas são criadas na primeira vez que alguém pisa nelas, retendo todos de novo até terminar. Ids ou `namespace:name` de um arquivo de dimensão do pacote                                                                                                                                                                                                                    | Dimensões que a maioria dos jogadores nunca visita; quem nunca vai não paga nada                         |
| `pregenToBorder`              | Preenche cada dimensão até a sua borda do mundo em vez de um raio                                                                                                                                                                                                                                                                                                           | Mundos delimitados                                                                                       |
| `pregenBorderLimit`           | Até onde uma borda pode chegar antes de a execução ser recusada. Apenas config, nunca uma chave de pacote                                                                                                                                                                                                                                                                   | Uma proteção contra uma execução descontrolada; aumente apenas sabendo o tempo e o disco que ela permite |

### Como uma partida se comporta

*pré-geração*

| Chave                  | O que faz                                                                                                                                                                                                                                                                                                                                                                        | Por que defini-la                                                                    |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------ |
| `pregenResume`         | Uma execução parada ou interrompida continua de onde parou. A dimensão, o centro e o raio da execução são gravados no save quando ela começa, então uma falha, uma queda de energia ou uma saída no meio da execução retomam, no próximo carregamento, a cerca de dez segundos de onde pararam. Uma execução parada de propósito, por comando ou pelo watchdog, permanece parada | Execuções longas em servidores; execuções pequenas reiniciam barato sem isso         |
| `pregenKeepLoaded`     | Chunks mantidos carregados atrás da execução para que os vizinhos de um chunk estejam à mão quando ele é vestido e iluminado                                                                                                                                                                                                                                                     | Aumente se a reiluminação informar muitos chunks deixados para depois; custa memória |
| `pregenPauseAbove`     | A execução descansa quando tantos chunks estão esperando para serem gravados                                                                                                                                                                                                                                                                                                     | Diminua para um disco lento                                                          |
| `pregenMillisPerRound` | Quanto tempo cada tick pode gastar criando terreno                                                                                                                                                                                                                                                                                                                               | Aumente em um mundo vazio, diminua em um servidor onde as pessoas estão jogando      |

A pré-geração tem seu próprio caminho rápido para a iluminação, e ele se retira quando um motor de luz como Alfheim ou Phosphor está instalado, deixando esse motor fazer o trabalho. De um jeito ou de outro, você acaba com um terreno finalizado e totalmente iluminado.

Execute você mesmo antes de distribuir, no raio que será distribuído, do começo ao fim. Os chunks crescem com o quadrado do raio, 63 em qualquer sentido são dezesseis mil chunks, 500 são mais de um milhão, a cerca de dez quilobytes cada, então a pasta de regiões do seu mundo de teste e o tempo de relógio são os números honestos a colocar diante dos jogadores. Não distribua um raio que nunca foi executado.

### O que os jogadores veem

*pré-geração*

| Chave                                                                               | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                              | Por que defini-la                                                                                                                                               |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenRelightSays`, `pregenFinishedSays`, `pregenStoppedSays` | As mensagens de chat de cada etapa. As duas primeiras podem conter `%d` para a porcentagem e, depois dele, `%s` para o nome da dimensão, ou `%1$d` e `%2$s` para colocá-los em qualquer ordem, e sempre terminam com ` - ETA 00:00:00` para essa passada, que não é uma configuração. Concluída e parada são ditas uma vez, quando tudo o que foi pedido está pronto, terminando com ` - Total time 00:00:00` para o conjunto, que também não é uma configuração       | Reescreva-as na voz do seu pacote, nomeie a dimensão quando várias são criadas ou silencie-as                                                                   |
| `pregenSpectatingSays`                                                              | A linha de retenção no meio da tela enquanto o terreno é criado. Deixada no padrão, ela fala o idioma de cada jogador; vazia, não mostra nada                                                                                                                                                                                                                                                                                                                          | Mantenha abaixo de cerca de trinta e cinco caracteres, ou janelas pequenas a cortam                                                                             |
| `pregenLogo`                                                                        | Onde o logo fica quando a pré-geração termina: `left`, `center` ou `right`, acima do texto do meio da tela, exibido por alguns segundos e depois desaparecendo junto com a neblina                                                                                                                                                                                                                                                                                     | É sempre exibido; uma palavra desconhecida é lida como `center`                                                                                                 |
| `welcomeSays`                                                                       | A saudação verde, exibida em todo login e após a pré-geração. Uma entrada simples é a linha para todo lugar; uma entrada `dimension=message` a substitui para essa dimensão e também saúda toda chegada ali, por exemplo `"-1=Welcome to the Nether!"`. Uma mensagem vazia depois do `=` silencia essa dimensão; uma lista vazia não mostra nada. Deixada no padrão, ela fala o idioma de cada jogador                                                                 | Uma linha simples nomeia seu pacote; adicione linhas de dimensão para dar um tema a cada mundo. Mantenha as linhas abaixo de cerca de trinta e cinco caracteres |
| `saysCard`                                                                          | Mostra as linhas que este mod diz, as boas-vindas, o progresso da pré-geração e as linhas de ameaça, como uma carta no canto inferior direito em vez de no chat. A carta desliza para dentro, permanece oito segundos e esmaece, e aparece também sobre uma tela aberta                                                                                                                                                                                                | Ligue quando o chat estiver movimentado ou as linhas devam parecer parte do mundo e não conversa                                                                |
| `saysIcon`                                                                          | Um item desenhado na carta, por exemplo `minecraft:compass`. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                                                                                                                  | Dê à carta o emblema do seu pacote                                                                                                                              |
| `saysColor`                                                                         | A cor de fundo da carta em hexadecimal, por exemplo `1E2630`. Vazio usa um cinza-ardósia escuro                                                                                                                                                                                                                                                                                                                                                                        | Combine com a paleta do seu pacote                                                                                                                              |
| `saysImage`                                                                         | Um PNG dos assets de cliente do pacote, por exemplo `rubyworld:textures/gui/card.png`, esticado sobre a carta como fundo e desenhado sobre a cor. Vazio não desenha nenhum                                                                                                                                                                                                                                                                                             | Dê à carta um painel pintado; mantenha a imagem larga e baixa, ela é esticada para o que o texto precisar                                                       |
| `saysBackground`                                                                    | Desenha o painel da carta, sua borda e a faixa de cor, e o fundo escuro atrás das boas-vindas e das notas no meio da tela enquanto um jogador está retido. Com `false`, sobra apenas o texto, que mantém sua sombra, e `saysImage` se houver um definido                                                                                                                                                                                                               | Deixe as linhas flutuarem sobre o mundo, ou deixe um `saysImage` pintado se sustentar sozinho                                                                   |
| `saysFont`                                                                          | A fonte em que o texto da carta é desenhado, nomeada como `namespace:name`, por exemplo `rubyworld:runes`. Vazio usa a fonte do RDPL, `resourcedatapackloader:rdpl`. O arquivo que ela nomeia é descrito em Cartas                                                                                                                                                                                                                                                     | Dê à carta a tipografia própria do seu pacote                                                                                                                   |
| `toasts`                                                                            | Quais dos toasts do jogo, os pop-ups no canto superior direito, são exibidos. `true` mostra todos e `false` nenhum; uma lista mostra apenas os tipos que nomeia: `advancements`, `recipes` para receitas desbloqueadas, `tutorial` para as dicas de como jogar, `system` para os avisos do próprio jogo e `other` para todo toast que os demais não cobrem, como os de outros mods. O padrão não mostra nenhum. O cliente de um jogador adota o valor quando ele entra | Mantenha `["advancements"]` quando seu pacote guia os jogadores com avanços e o resto atrapalha                                                                 |

### Backup e redefinição do mapa

*pré-geração*

| Chave                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Por que defini-la             |
| ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------- |
| `pregenBackup`          | Copia o mundo para um backup intocado assim que a pré-geração termina, enquanto os jogadores ainda estão retidos. A geração é então paga uma única vez: uma redefinição posterior, ou um mundo novo com o mesmo pacote e semente, restaura a cópia em vez de gerar de novo, o que é muito mais rápido do que pré-gerar duas vezes. A cópia é mantida fora do save, em `rdpl-pristine/<world>` ao lado dele, de modo que os backups de outro mod não a levem junto e ela não apareça em uma pasta que eles gerenciam. Uma cópia cujos pacotes não correspondem mais aos carregados é descartada e refeita a partir do mundo em mãos, então uma mudança de pacote nunca redefine para o mapa de outra pessoa | `false`                       |
| `pregenBackupSays`      | A linha no meio da tela exibida aos jogadores enquanto essa cópia é feita, com a porcentagem depois dela. Vazio não mostra nada e a cópia é feita em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `Pack requested world backup` |
| `resetSays`             | A linha no meio da tela exibida aos jogadores enquanto `/rdplserver reset` ou o fim de uma rodada recoloca o mapa no lugar. Vazio redefine em silêncio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `Pack requested map reset`    |
| `resetSendsTo`          | Para onde os jogadores são levados por uma redefinição: `spawn`, uma posição como `x,y,z`, ou `dimension:x,y,z` para enviá-los a outro mundo, que é como uma redefinição deixa todos em um lobby em vez de voltar para a arena                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `spawn`                       |
| `resetRuns`             | Uma função executada depois que uma redefinição limpou o mapa, nomeada como `namespace:path`. É isso que reconstrói a arena, já que um pacote que criou seu mapa a partir de uma função pode simplesmente executá-la uma segunda vez. Vazio não executa nada                                                                                                                                                                                                                                                                                                                                                                                                                                               | vazio                         |
| `pregenRuns`            | Uma função executada quando uma pré-geração termina, nomeada `namespace:path`, depois que a linha de término é exibida e antes de os jogadores serem liberados. Uma execução interrompida não a executa. Vazio não executa nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | vazio                         |
| `resetClearsEntities`   | Remove toda entidade que não seja um jogador. Mobs, itens soltos e experiência somem, o que deixa o mapa como começou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `true`                        |
| `resetClearsScores`     | Volta a zero todo objetivo que o pacote mantém, para que uma nova partida comece do zero. As próprias equipes são mantidas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | `true`                        |
| `resetClearsInventory`  | Esvazia o inventário de todo jogador, armadura e mão secundária incluídas, para que uma rodada comece com o que o mapa distribui e não com o que a última deixou. O `gives` de um lado é entregue de novo logo depois                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsGates`      | Esquece os desbloqueios e as contagens de passagens de todas as equipes, então as passagens de equipe voltam a ficar trancadas. Passagens mantidas para um único jogador ou para o mundo inteiro são deixadas de lado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsCards`      | Esquece quais cartas de uma vez por mundo já dispararam, para que possam disparar de novo na próxima rodada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `false`                       |
| `resetClearsData`       | Esvazia os dados que os scripts guardam, os do mundo, os de cada jogador e os de cada equipe, como `data()`, `data(player)` e `teamData(name)` os armazenam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `false`                       |
| `resetClearsClaims`     | Libera cada chunk reivindicado, âncora e reivindicação na fila, em todas as dimensões                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsOwnership`  | Esquece todo registro de dono. Use junto com `resetClearsClaims`, já que reivindicações sem seus donos ficam apontando para ninguém                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        | `false`                       |
| `resetClearsEnderChest` | Esvazia o baú do fim de cada jogador. Um jogador que ficou offline durante a redefinição tem esvaziado, no próximo login, o que estiver marcado para limpar entre inventário, experiência e baú do fim, para que ninguém guarde o que sobrou da última rodada                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                       |
| `resetClearsExperience` | Volta a experiência de todo jogador ao nível zero                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                       |

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](06-the-world-2.md) · [Próximo →](08-game-modes.md)
