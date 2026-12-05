[Índice](../../HOWTO.md#português-portugal) · [← Anterior](06-the-world-1.md) · [Seguinte →](07-generating-the-world.md)

## Regiões de cavernas

*o mundo*

`<namespace>/caveregions/*.json`

O caminho do ficheiro é o nome da região, que uma entrada de worldgen depois indica em `caveRegions`. Um nome simples ali assume o namespace da própria entrada.

Pinta regiões nomeadas sobre o subsolo, o equivalente em pacote dos biomas de caverna do jogo. O subsolo é dividido em células arredondadas, de `caveRegionCells` blocos de largura e `caveRegionCellsY` de altura, ambas chaves `terrain`, e cada célula sorteia uma região, ou nenhuma, por peso. Tudo o que uma região faz vem de forma determinística da semente, pelo que os chunks concordam entre si sem nunca escrever através de uma fronteira.

### Ficheiros de região

*regiões de cavernas*

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Chave               | Valor                                         | Predefinição                                                                                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------- | --------------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | número inteiro                                | `1`                                                                                                | Parte das células que esta região ganha. `0` desliga-a                                                                                                                                                                                                                                                                                                                                                         |
| `minHeight`         | número inteiro                                | o piso do mundo                                                                                    | Fundo da faixa em que a região existe                                                                                                                                                                                                                                                                                                                                                                          |
| `maxHeight`         | número inteiro                                | `48`                                                                                               | Topo dessa faixa. Uma célula cujo centro fica fora da faixa nunca escolhe a região                                                                                                                                                                                                                                                                                                                             |
| `waterLevel`        | número inteiro                                | nenhum                                                                                             | Fixa o nível freático dentro da região a esta altura, no lugar dos aquíferos de lá. Fica abaixo do nível do mar e pelo menos dois blocos acima da lava profunda                                                                                                                                                                                                                                                |
| `skyStone`          | bloco                                         | nenhum                                                                                             | O bloco da terra do céu dentro da região, no lugar do `skyStone` do bioma e do mundo                                                                                                                                                                                                                                                                                                                           |
| `skyIslands`        | -1.0 a 1.0                                    | o do bioma                                                                                         | Com que facilidade a terra do céu dentro da região se reúne em ilhas, por cima do `skyIslands` do bioma e do mundo                                                                                                                                                                                                                                                                                             |
| `skyThickness`      | 0.0 a 8.0                                     | o do bioma                                                                                         | Quão sólidas são as ilhas do céu dentro da região, por cima do `skyThickness` do bioma e do mundo                                                                                                                                                                                                                                                                                                              |
| `dimensions`        | lista de ids de dimensão                      | todas                                                                                              | Em que dimensões a região aparece, as do próprio pacote incluídas. Uma região com um `biome` só o mostra onde os biomas são colocados pelo clima: a Superfície, o Nether e uma dimensão de pacote que herda os biomas da Superfície                                                                                                                                                                            |
| `floorCover`        | bloco                                         | nenhum                                                                                             | Substitui o bloco de topo do chão das cavernas dentro da região                                                                                                                                                                                                                                                                                                                                                |
| `floorChance`       | 0.0 a 1.0                                     | `1.0`                                                                                              | Que parte do chão é coberta                                                                                                                                                                                                                                                                                                                                                                                    |
| `ceilingCover`      | bloco                                         | nenhum                                                                                             | Substitui os blocos do teto das cavernas dentro da região                                                                                                                                                                                                                                                                                                                                                      |
| `ceilingChance`     | 0.0 a 1.0                                     | `1.0`                                                                                              | Que parte do teto                                                                                                                                                                                                                                                                                                                                                                                              |
| `coverReplace`      | lista de blocos                               | os blocos de pedra base, minério, pedregulho, arenito, terracota, pedra do End e obsidiana do jogo | O que as coberturas podem substituir. Um bloco listado corresponde apenas a si próprio: `minecraft:stone` não cobre também andesito, ardósia ou tufo, pelo que lista todas as pedras que o chão pode ser                                                                                                                                                                                                       |
| `spawns`            | lista                                         | nenhum                                                                                             | Mobs que aparecem dentro da região, as mesmas entradas que os `spawns` de um bioma aceitam: `entity`, `type` (monster, creature, ambient ou water), `weight` (`8`), `min` (`1`) e `max` (`4`) para o tamanho do grupo. Um sítio que veja o céu fica a cargo do bioma, como as coberturas                                                                                                                       |
| `keepDefaultSpawns` | booleano                                      | `false`                                                                                            | `true`: mantém a lista de spawn do próprio bioma ao lado da da região. `false`: a lista da região substitui-a por inteiro dentro da região                                                                                                                                                                                                                                                                     |
| `structures`        | lista                                         | nenhum                                                                                             | Uma estrutura colocada uma vez por célula de região, no coração da célula, ajustada a um chão de caverna, como o jogo dá a um bioma de caverna o seu marco. As entradas são modelos `namespace:name`, ou `{ "structure": "...", "weight": 3 }` para escolher entre vários                                                                                                                                      |
| `structureChance`   | 0.0 a 1.0                                     | `1.0`                                                                                              | A probabilidade de cada célula da região receber realmente a sua estrutura                                                                                                                                                                                                                                                                                                                                     |
| `structureLoot`     | `namespace:path`                              | nenhum                                                                                             | A tabela de saque de que se enche cada baú dentro de uma estrutura colocada da primeira vez que é aberto                                                                                                                                                                                                                                                                                                       |
| `respawn`           | objeto                                        | nenhum                                                                                             | Devolve a estrutura colocada depois de os jogadores a limparem. [Estruturas que reaparecem](07-generating-the-world.md#estruturas-que-reaparecem)                                                                                                                                                                                                                                                              |
| `biome`             | nome de bioma                                 | nenhum                                                                                             | O bioma que a região comunica dentro do seu volume, escrito como bioma 3D. Dá à região as suas próprias cores de folhagem, relva e água, música e sons ambiente, e deixa a ponderação de spawn vanilla lê-lo. A superfície acima fica intacta, já que só são escritas as células que a região ocupa. Se omitido, a região mantém o bioma que a rodeia e continua a pôr as suas coberturas, estruturas e spawns |
| `requires`          | lista de ids de mods ou namespaces de pacotes | nenhum                                                                                             | A região é ignorada a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                        |
| `ambientSound`      | nome de som                                   | nenhum                                                                                             | Um som tocado de vez em quando a um jogador dentro da região, como os biomas do jogo acrescentam os seus sons de caverna. Enviado pelo servidor só a esse jogador                                                                                                                                                                                                                                              |
| `soundChance`       | 0.0 a 1.0                                     | `0.0111`                                                                                           | A probabilidade, em cada tick, de `ambientSound` tocar                                                                                                                                                                                                                                                                                                                                                         |
| `particle`          | nome de partícula                             | nenhum                                                                                             | Uma partícula mostrada à volta de um jogador dentro da região, uma das partículas do jogo que não levam definições próprias, como `minecraft:dripping_water`, `minecraft:happy_villager` ou `minecraft:underwater`. Um nome do 1.12.2 como `dripWater` é convertido com o seu pacote. Só o ar dentro da região a mostra                                                                                        |
| `particleChance`    | 0.0 a 1.0                                     | `0.00625`                                                                                          | A densidade de partículas dos biomas modernos: cerca de 667 pontos num raio de 16 blocos por tick, contados em cada passo de 10 ticks, e esta parte deles mostra a partícula. A contagem está limitada a 200 pontos por 10 ticks, por isso valores acima de cerca de 0,03 não fazem diferença                                                                                                                  |

### Células

*regiões de cavernas*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Definição               | Tipo                   | Predefinição | O que faz                                                                                                                                                                                     |
| ----------------------- | ---------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | número inteiro, blocos | `128`        | Quão larga é uma célula de região                                                                                                                                                             |
| `caveRegionCellsY`      | número inteiro, blocos | `64`         | Quão alta é uma célula de região                                                                                                                                                              |
| `caveRegionPlainWeight` | número inteiro         | `4`          | O peso do subsolo simples, sem região, no sorteio de cada célula. Mais alto deixa mais subsolo sem qualquer região: com uma única região de peso 1, cerca de um quinto das células recebem-na |

A quantidade de subsolo que fica simples é a chave `terrain` `caveRegionPlainWeight`, por predefinição `4`: com uma única região de peso 1, cerca de um quinto das células recebem a região. As coberturas aplicam-se sob um teto, pelo que uma região que chegue acima do solo nunca se mostra à superfície. As coberturas funcionam em todas as cavernas, seja qual for o gerador que a escavou.

### Características numa região

*regiões de cavernas*

As características ligam-se através de duas chaves em [entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen) comuns. `caveRegions` lista as regiões em que uma entrada se pode gerar, verificadas na posição colocada, pelo que cogumelos, cristais ou qualquer outra coisa aparecem apenas dentro da sua região. `snap` move primeiro cada tentativa na vertical até à superfície de caverna mais próxima: `floor` para o que está de pé, `ceiling` para o que pende. Uma região ao estilo da pedra pingada não precisa de formas novas:

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

O `replace` de `minecraft:air` é importante: aquilo sobre que uma forma colocada escreve é verificado contra `replace`, cuja predefinição é pedra, pelo que tudo o que seja construído em espaço aberto de caverna precisa de ter o ar listado. A mesma entrada com `"snap": "floor"` e sem `hanging` faz crescer as estalagmites correspondentes. O filtro de região funciona com todas as formas colocadas; `belt` e `field` colocam-se pelas suas próprias regras e ignoram-no.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](06-the-world-1.md) · [Seguinte →](07-generating-the-world.md)
