[Índice](../../HOWTO.md#português-brasil) · [← Anterior](06-the-world-1.md) · [Próximo →](07-generating-the-world.md)

## Regiões de cavernas

*o mundo*

`<namespace>/caveregions/*.json`

O caminho do arquivo é o nome da região, que uma entrada de worldgen então cita em `caveRegions`. Um nome simples ali assume o namespace da própria entrada.

Pinta regiões nomeadas sobre o subterrâneo, a contraparte em pacote dos biomas de caverna do jogo. O subterrâneo é dividido em células arredondadas, de `caveRegionCells` blocos de largura e `caveRegionCellsY` de altura, ambas chaves de `terrain`, e cada célula sorteia uma região, ou nenhuma, por peso. Tudo o que uma região faz vem de forma determinística da seed, então os chunks concordam entre si sem nunca escrever além de uma borda.

### Arquivos de região

*regiões de cavernas*

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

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

| Chave               | Valor                                         | Padrão                                                                                             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------- | --------------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | int                                           | `1`                                                                                                | Fatia das células que esta região vence. `0` a desliga                                                                                                                                                                                                                                                                                                                                                         |
| `minHeight`         | int                                           | o fundo do mundo                                                                                   | Base da faixa em que a região existe                                                                                                                                                                                                                                                                                                                                                                           |
| `maxHeight`         | int                                           | `48`                                                                                               | Topo dessa faixa. Uma célula cujo centro fica fora da faixa nunca escolhe a região                                                                                                                                                                                                                                                                                                                             |
| `waterLevel`        | int                                           | nenhum                                                                                             | Fixa o lençol freático dentro da região nesta altura, no lugar dos aquíferos dali. Ele fica abaixo do nível do mar e pelo menos dois blocos acima da lava profunda                                                                                                                                                                                                                                             |
| `skyStone`          | bloco                                         | nenhum                                                                                             | O bloco da terra do céu dentro da região, no lugar do `skyStone` do bioma e do mundo                                                                                                                                                                                                                                                                                                                           |
| `skyIslands`        | -1.0 a 1.0                                    | o do bioma                                                                                         | Com que facilidade a terra do céu dentro da região se junta em ilhas, acima do `skyIslands` do bioma e do mundo                                                                                                                                                                                                                                                                                                |
| `skyThickness`      | 0.0 a 8.0                                     | o do bioma                                                                                         | O quanto as ilhas do céu dentro da região são sólidas, acima do `skyThickness` do bioma e do mundo                                                                                                                                                                                                                                                                                                             |
| `dimensions`        | lista de ids de dimensões                     | todas                                                                                              | Em quais dimensões a região aparece, incluindo as do próprio pacote. Uma região com `biome` só o mostra onde os biomas são colocados por clima: o overworld, o Nether e uma dimensão do pacote que herda os biomas do overworld                                                                                                                                                                                |
| `floorCover`        | bloco                                         | nenhum                                                                                             | Substitui o bloco do topo dos chãos de caverna dentro da região                                                                                                                                                                                                                                                                                                                                                |
| `floorChance`       | 0.0 a 1.0                                     | `1.0`                                                                                              | Quanto do chão é coberto                                                                                                                                                                                                                                                                                                                                                                                       |
| `ceilingCover`      | bloco                                         | nenhum                                                                                             | Substitui os blocos do teto da caverna dentro da região                                                                                                                                                                                                                                                                                                                                                        |
| `ceilingChance`     | 0.0 a 1.0                                     | `1.0`                                                                                              | Quanto do teto                                                                                                                                                                                                                                                                                                                                                                                                 |
| `coverReplace`      | lista de blocos                               | os blocos base do jogo de pedra, minério, pedregulho, arenito, terracota, pedra do End e obsidiana | O que as coberturas podem substituir. Um bloco listado corresponde apenas a si mesmo: `minecraft:stone` não cobre também andesito, ardósia abissal ou tufo, então liste toda pedra que o chão pode ter                                                                                                                                                                                                         |
| `spawns`            | lista                                         | nenhum                                                                                             | Mobs que surgem dentro da região, as mesmas entradas que o `spawns` de um bioma aceita: `entity`, `type` (monster, creature, ambient ou water), `weight` (`8`), `min` (`1`) e `max` (`4`) para o tamanho do grupo. Um ponto que enxerga o céu é deixado para o bioma, como as coberturas                                                                                                                       |
| `keepDefaultSpawns` | booleano                                      | `false`                                                                                            | `true`: mantém a lista de spawns do próprio bioma junto com a da região. `false`: a lista da região a substitui por completo dentro da região                                                                                                                                                                                                                                                                  |
| `structures`        | lista                                         | nenhum                                                                                             | Uma estrutura colocada uma vez por célula da região, no coração da célula, encaixada em um chão de caverna, como o jogo dá a um bioma de caverna seu marco. As entradas são modelos `namespace:name`, ou `{ "structure": "...", "weight": 3 }` para escolher entre vários                                                                                                                                      |
| `structureChance`   | 0.0 a 1.0                                     | `1.0`                                                                                              | A chance de cada célula da região realmente receber sua estrutura                                                                                                                                                                                                                                                                                                                                              |
| `structureLoot`     | `namespace:path`                              | nenhum                                                                                             | A tabela de saque de que todo baú dentro de uma estrutura colocada é preenchido na primeira vez em que é aberto                                                                                                                                                                                                                                                                                                |
| `respawn`           | objeto                                        | nenhum                                                                                             | Devolve a estrutura colocada quando os jogadores a limpam. [Estruturas que reaparecem](07-generating-the-world.md#estruturas-que-reaparecem)                                                                                                                                                                                                                                                                   |
| `biome`             | nome de bioma                                 | nenhum                                                                                             | O bioma que a região informa dentro de seu volume, escrito como um bioma 3D. Dá à região sua própria folhagem, cores de grama e água, música e sons ambientes, e permite que o peso de spawn do vanilla o leia. A superfície acima não é tocada, já que apenas as células que a região ocupa são escritas. Se omitido, a região mantém o bioma que a cerca e ainda coloca suas coberturas, estruturas e spawns |
| `requires`          | lista de ids de mods ou namespaces de pacotes | nenhum                                                                                             | A região é ignorada a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                        |
| `ambientSound`      | nome de som                                   | nenhum                                                                                             | Um som tocado de vez em quando para um jogador dentro da região, como os biomas do jogo adicionam seus próprios sons de caverna. Enviado pelo servidor apenas àquele jogador                                                                                                                                                                                                                                   |
| `soundChance`       | 0.0 a 1.0                                     | `0.0111`                                                                                           | A chance a cada tick de `ambientSound` tocar                                                                                                                                                                                                                                                                                                                                                                   |
| `particle`          | nome de partícula                             | nenhum                                                                                             | Uma partícula mostrada ao redor de um jogador dentro da região, uma das partículas do jogo que não aceitam configurações próprias, como `minecraft:dripping_water`, `minecraft:happy_villager` ou `minecraft:underwater`. Um nome da 1.12.2 como `dripWater` é convertido junto com seu pacote. Apenas o ar dentro da região a mostra                                                                          |
| `particleChance`    | 0.0 a 1.0                                     | `0.00625`                                                                                          | A densidade de partículas dos biomas modernos: cerca de 667 pontos num raio de 16 blocos por tick, contados a cada passo de 10 ticks, e esta parcela deles mostra a partícula. A contagem é limitada a 200 pontos a cada 10 ticks, então valores acima de cerca de 0,03 não fazem diferença                                                                                                                    |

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

| Configuração            | Tipo        | Padrão | O que faz                                                                                                                                                                                         |
| ----------------------- | ----------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | int, blocos | `128`  | Quão larga é uma célula de região                                                                                                                                                                 |
| `caveRegionCellsY`      | int, blocos | `64`   | Quão alta é uma célula de região                                                                                                                                                                  |
| `caveRegionPlainWeight` | int         | `4`    | O peso do subterrâneo simples, sem região, no sorteio de cada célula. Mais alto deixa mais subterrâneo sem região alguma: com uma única região de peso 1, cerca de um quinto das células a recebe |

Quanto do subterrâneo permanece simples é a chave de `terrain` `caveRegionPlainWeight`, padrão `4`: com uma única região de peso 1, cerca de um quinto das células recebe a região. As coberturas se aplicam sob um teto, então uma região que alcança acima do solo nunca aparece na superfície. As coberturas funcionam em toda caverna, não importa qual gerador a escavou.

### Características em uma região

*regiões de cavernas*

As características se ligam por duas chaves em [entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen) comuns. `caveRegions` lista as regiões em que uma entrada pode gerar, verificadas na posição colocada, então cogumelos, cristais ou qualquer outra coisa aparecem apenas dentro de sua região. `snap` primeiro move cada tentativa verticalmente até a superfície de caverna mais próxima: `floor` para coisas que ficam de pé, `ceiling` para coisas que pendem. Uma região do tipo espeleotema não precisa de formas novas:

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

O `replace` de `minecraft:air` importa: aquilo sobre o que uma forma colocada escreve é verificado contra `replace`, cujo padrão é pedra, então qualquer coisa construída em espaço aberto de caverna precisa que o ar esteja listado. A mesma entrada com `"snap": "floor"` e sem `hanging` faz crescer as estalagmites correspondentes. O filtro de região funciona com toda forma colocada; `belt` e `field` colocam por regras próprias e o ignoram.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](06-the-world-1.md) · [Próximo →](07-generating-the-world.md)
