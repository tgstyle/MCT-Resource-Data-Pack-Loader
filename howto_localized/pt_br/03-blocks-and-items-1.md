[Índice](../../HOWTO.md#português-brasil) · [← Anterior](02-how-packs-work.md) · [Próximo →](03-blocks-and-items-2.md)

# Blocos e itens

## Blocos

*blocos e itens*

`<namespace>/blocks/*.json`

O caminho do arquivo é o nome de registro do bloco, então `mypack/blocks/ruby_ore.json` registra `mypack:ruby_ore`. As chaves dentro de `variants` nomeiam os valores de metadados daquele único bloco; elas não são blocos próprios.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa. Uma chave marcada para um tipo é lida apenas por esse tipo.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Tipos

*blocos*

| Tipo         | O que você obtém                                                                                                                                                                                                                                                   |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | Um bloco simples. Usado quando `type` está ausente                                                                                                                                                                                                                 |
| `ore`        | Solta algo diferente de si mesmo, com fortuna e toque suave                                                                                                                                                                                                        |
| `falling`    | Cai como areia ou cascalho                                                                                                                                                                                                                                         |
| `slab`       | Inferior, superior e duplo, e dois deles se juntam na mão                                                                                                                                                                                                          |
| `stairs`     | Cantos e inclinações tratados por você                                                                                                                                                                                                                             |
| `fence`      | Conecta-se aos vizinhos e a cercas de outros mods                                                                                                                                                                                                                  |
| `pane`       | Conecta-se como painéis de vidro                                                                                                                                                                                                                                   |
| `wall`       | Conecta-se como muros de pedra, com o formato de poste                                                                                                                                                                                                             |
| `door`       | Dois blocos de altura, abre à mão e responde a redstone. Usa uma única variante, já que o restante dos metadados carrega a dobradiça, a direção e se está aberta                                                                                                   |
| `trapdoor`   | Uma aba articulada na parte de cima ou de baixo de um bloco, aberta à mão ou por redstone. Uma variante, os metadados carregam a direção, a metade e se está aberta                                                                                                |
| `fence_gate` | Um portão em uma linha de cerca, aberto à mão ou por redstone, e rebaixado onde encontra um muro. Uma variante                                                                                                                                                     |
| `banner`     | Um estandarte em um poste ou contra uma parede, dezesseis rotações em pé, com o seu próprio desenho. Registra um segundo bloco chamado `<name>_wall` para o pendurado                                                                                              |
| `ladder`     | Escalável, colocada contra uma parede                                                                                                                                                                                                                              |
| `torch`      | Colocação em parede e no chão, com uma partícula                                                                                                                                                                                                                   |
| `portway`    | Adiciona-se à lista de paradas de quem a usa e abre um menu para viajar até qualquer uma delas, inclusive entre dimensões. Sua entidade de bloco guarda apenas um nome                                                                                             |
| `bell`       | Um sino como o que as vilas têm a partir da 1.14: toca quando usado pelo lado, por redstone ou quando um projétil o atinge, balança em sua estrutura e faz saqueadores próximos brilharem. Uma variante, os metadados carregam a direção e como ele está pendurado |
| `log`        | Gira para a face contra a qual você o coloca e é registrado como `logWood` no dicionário de minérios, para que o corte de árvores e o Blast Plaster o tratem como tronco                                                                                           |
| `pillar`     | Gira para a face em que você o coloca, como `log`, mas não é registrado no dicionário de minérios, então o corte de árvores e o Blast Plaster o ignoram                                                                                                            |
| `carpet`     | Uma camada fina com um dezesseis avos de bloco de altura, como o tapete do vanilla. Não pode ser colocado sobre o ar, e quebra e solta o item quando o bloco de baixo some                                                                                         |
| `leaves`     | Apodrece, é cortada com tesoura, é tingida e solta uma muda, e é registrada como `treeLeaves` no dicionário de minérios                                                                                                                                            |
| `sapling`    | Cresce até virar uma árvore ou uma das suas estruturas                                                                                                                                                                                                             |
| `crop`       | Cresce por estágios, solta uma semente e um item de colheita; com `tall`, vários blocos de altura                                                                                                                                                                  |
| `flower`     | Uma planta de um bloco em pé sobre o solo; com `tall`, vários blocos de altura, colocada inteira de uma vez                                                                                                                                                        |
| `cane`       | Cresce para cima em uma coluna, como cana ou cacto                                                                                                                                                                                                                 |
| `vine`       | Escala e pende nos lados dos blocos                                                                                                                                                                                                                                |
| `portal`     | Envia o que entrar nele para outra dimensão                                                                                                                                                                                                                        |
| `container`  | Guarda um inventário que um jogador pode abrir, de qualquer tamanho, e pode se encher sozinho a partir de uma tabela de saque na primeira vez que é aberto. É desenhado como um bloco comum ou como um baú, conforme o pacote pedir                                |

### Chaves de arquivo

*blocos*

| Chave                        | Obrigatória                              | Valor                                                           | Padrão                                                                                                        | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------- | ---------------------------------------- | --------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`                   | sim, exceto se `compressable` citar `of` | objeto de nome de variante para variante                        |                                                                                                               | Uma entrada por valor de metadados. A chave nomeia esse valor no blockstate, no caminho do modelo e na chave de idioma. O nome de registro vem do próprio caminho do arquivo                                                                                                                                                                                                                                                                                                               |
| `type`                       | não                                      | um dos tipos acima                                              | `basic`                                                                                                       | Que forma o bloco assume                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `material`                   | não                                      | um dos [materiais de blocos](11-reference.md#listas-de-valores) | `rock`; `banner`: `wood`                                                                                      | Comportamento de mineração, pistões, fogo e líquidos                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `soundType`                  | não                                      | um dos [tipos de som](11-reference.md#listas-de-valores)        | `stone`; `wood` para um `log`, `plant` para `leaves` e um `crop`, o do `modelBlock` para `stairs` e um `wall` | Passos, quebra e colocação                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `mapColor`                   | não                                      | uma das [cores de mapa](11-reference.md#listas-de-valores)      | do material                                                                                                   | Como aparece em um mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `harvestTool`                | não                                      | `pickaxe`, `axe`, `shovel`                                      | `pickaxe`                                                                                                     | Que ferramenta o colhe                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `harvestToolLevel`           | não                                      | int, 0 ou mais                                                  | `0`                                                                                                           | 0 madeira, 1 pedra, 2 ferro, 3 diamante, e mais alto para ferramentas de um material com `harvestLevel` mais alto                                                                                                                                                                                                                                                                                                                                                                          |
| `silkHarvest`                | não                                      | booleano                                                        | `true`                                                                                                        | `true`: o toque suave devolve o próprio bloco. `false`: não devolve                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `opensWith`                  | não                                      | id de item                                                      | nenhum                                                                                                        | Faz do bloco um cofre: quebrá-lo solta o próprio bloco, e clicar com o botão direito com o item nomeado consome um, toca o som de quebra do bloco, paga a lista `drops` da variante e remove o bloco. Qualquer outro clique mostra a linha da barra de ação `tile.<pack>:<block>.<variant>.locked` dos arquivos de idioma                                                                                                                                                                  |
| `openSound`                  | não                                      | nome de som                                                     | o som de quebra                                                                                               | O que um cofre toca ao ser aberto no lugar do som de quebra                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `expDrop`                    | não                                      | objeto com `min` e `max`                                        | nenhum                                                                                                        | Experiência solta quando quebrado sem toque suave                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `creativeTab`                | não                                      | nome de aba                                                     | nenhum                                                                                                        | A aba em que aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `renderLayer`                | não                                      | `solid`, `cutout`, `cutout_mipped`, `translucent`               | conforme o tipo                                                                                               | Como é desenhado. Por padrão, `cutout_mipped` para `pane` e para `leaves`, `cutout` para `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` e `bell`, `translucent` para `portal` e `solid` nos demais (ou `cutout` quando `opaque` é false). Isso vale também para um modelo que você mesmo fornece; um valor definido por você tem prioridade                                                                                                                    |
| `opaque`                     | não                                      | booleano                                                        | `true`                                                                                                        | `true`: bloqueia por completo a visão e a luz. `false`: a visão e a luz atravessam o bloco; o padrão é `false` para `sapling`, `flower`, `crop`, `cane` e `vine`                                                                                                                                                                                                                                                                                                                           |
| `fullCube`                   | não                                      | booleano                                                        | igual a `opaque`                                                                                              | `true`: preenche todo o seu espaço. `false`: não preenche                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `lightOpacity`               | não                                      | 0 a 255                                                         | `255` quando opaco, senão `0`                                                                                 | Quanta luz absorve                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `slipperiness`               | não                                      | float                                                           | `0.6`                                                                                                         | O gelo é `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `flammability`               | não                                      | int                                                             | `0`                                                                                                           | Com que facilidade o fogo o consome                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                 | não                                      | int                                                             | `0`                                                                                                           | Com que facilidade o fogo se espalha a partir dele                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enchantPower`               | não                                      | número, de 0 a 15                                               | `0`                                                                                                           | Quanto este bloco soma ao poder de uma mesa de encantamento quando fica no anel ao redor da mesa, como fazem as estantes. Uma estante vale `1`; a mesa lê no máximo 15 de poder no total                                                                                                                                                                                                                                                                                                   |
| `explosionResistanceDivisor` | não                                      | float                                                           | `1.0`                                                                                                         | Divide a `resistance` de cada variante contra explosões                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `modelBlock`                 | não                                      | nome de bloco                                                   | `minecraft:stone`                                                                                             | Bloco cujo modelo é emprestado quando o seu não tem um                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `modelMeta`                  | não                                      | int                                                             | `0`                                                                                                           | Qual variante desse modelo                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `itemModel`                  | não                                      | `state`, `item`                                                 | `state`                                                                                                       | `state` segue o blockstate, `item` procura o próprio arquivo                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tint`                       | não                                      | `biome`, `none` ou uma cor hex                                  | nenhum                                                                                                        | Precisa de um `tintindex` no modelo para aparecer                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `plantTypes`                 | não                                      | lista de [tipos de plantas](11-reference.md#listas-de-valores)  | nenhum                                                                                                        | O que pode ser plantado nele                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `behavesAs`                  | não                                      | lista de `till`, `path`, `bush`, `animals`                      | nenhum                                                                                                        | Comportamentos vanilla a assumir                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `blocksSpawns`               | não                                      | objeto com `radius`, `mobs`, `entities`                         | nenhum                                                                                                        | Os spawns naturais de mobs dentro de `radius` deste bloco são interrompidos. Veja [Escudos contra spawn e clima](#escudos-contra-spawn-e-clima)                                                                                                                                                                                                                                                                                                                                            |
| `blocksWeather`              | não                                      | objeto com `radius`                                             | nenhum                                                                                                        | Chuva e neve param nas colunas dentro de `radius` deste bloco. Veja [Escudos contra spawn e clima](#escudos-contra-spawn-e-clima)                                                                                                                                                                                                                                                                                                                                                          |
| `bounds`                     | não                                      | lista de seis números, 0 a 1                                    | bloco inteiro                                                                                                 | O contorno que você mira, como `[x1, y1, z1, x2, y2, z2]`, e também a caixa de colisão, a menos que `collision` defina a sua própria                                                                                                                                                                                                                                                                                                                                                       |
| `collision`                  | não                                      | `false`, ou uma lista de seis números, 0 a 1                    | o próprio do bloco                                                                                            | Onde entidades batem e ficam em pé, como `[x1, y1, z1, x2, y2, z2]`. `false`: elas atravessam direto. Uma caixa ou valor inválido é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                           |
| `speedFactor`                | não                                      | número, 0 ou mais                                               | `1`                                                                                                           | A cada tick que uma entidade passa no bloco, a velocidade dela é multiplicada por este valor. Abaixo de `1` desacelera, acima de `1` acelera                                                                                                                                                                                                                                                                                                                                               |
| `jumpFactor`                 | não                                      | número, 0 ou mais                                               | `1`                                                                                                           | Multiplica o pulo de um mob ou jogador que pula deste bloco. `0` impede o pulo. Slimes e cavalos montados ignoram este valor                                                                                                                                                                                                                                                                                                                                                               |
| `requires`                   | não                                      | lista de ids de mods ou namespaces de pacotes                   | nenhum                                                                                                        | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `particle`                   | só tocha                                 | `none`, `flame`, `colored`                                      | `flame`                                                                                                       | A partícula acima de uma tocha; para partículas em qualquer bloco, veja `particles`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `particleColor`              | apenas torch                             | cor hex                                                         | `FFFFFF`                                                                                                      | Usada quando `particle` é `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `smoke`                      | apenas torch                             | booleano                                                        | `true`                                                                                                        | `true`: solta fumaça. `false`: não solta                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `contactDamage`              | não                                      | objeto                                                          | nenhum                                                                                                        | Fere o que está em pé sobre o bloco. Veja [Dano por contato e partículas](#dano-por-contato-e-partículas)                                                                                                                                                                                                                                                                                                                                                                                  |
| `particles`                  | não                                      | lista de objetos                                                | nenhum                                                                                                        | Partículas que o bloco emite por conta própria, de qualquer tipo. Veja [Dano por contato e partículas](#dano-por-contato-e-partículas)                                                                                                                                                                                                                                                                                                                                                     |
| `randomTick`                 | não                                      | objeto                                                          | nenhum                                                                                                        | O bloco vira outro bloco no próprio tick aleatório. `becomes` é o estado de bloco em que ele vira (obrigatório), `chance` é a chance por tick aleatório (`0` a `1`, padrão `1`) e `sound` é um som tocado no bloco quando ele muda (padrão nenhum). O `randomTickSpeed` do mundo precisa estar acima de 0. Vale para blocos simples e os tipos feitos sobre eles, não para plantas, fluidos ou outros tipos com tick próprio. Um bloco com `spreadsOnto` continua se espalhando como antes |
| `detector`                   | não                                      | nome, como `gate_sensor`                                        | nenhum                                                                                                        | Faz o bloco informar mudanças de redstone. Ele ganha um estado de bloco `powered`, que liga e desliga conforme a energia de redstone chega e sai dele, e dispara um evento `detector_change`. Funciona só em blocos `basic`, `ore` e `container`, com no máximo 8 variantes (metadados 0 a 7). Caso contrário, o RDPL registra um erro, ignora `detector` e mantém as variantes                                                                                                            |
| `detectorOnPlace`            | não                                      | booleano                                                        | `false`                                                                                                       | Só com `detector`. `true`: colocar o bloco também dispara `detector_change`, esteja ele energizado ou não. `false`: dispara só quando a energia dele muda depois                                                                                                                                                                                                                                                                                                                           |
| `leafSapling`                | apenas leaves                            | nome de bloco                                                   | nenhum                                                                                                        | A muda que elas soltam                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `leafSaplingChance`          | apenas leaves                            | int                                                             | `5`                                                                                                           | Chance em porcentagem, de 0 a 100, de uma folha quebrada soltar a muda. Quanto maior, mais vezes ela solta, e cada nível de fortuna soma 2                                                                                                                                                                                                                                                                                                                                                 |
| `seed`                       | apenas crop                              | nome de item                                                    | `minecraft:wheat_seeds`                                                                                       | O item que o planta e o que uma plantação imatura solta                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `produce`                    | apenas crop                              | nome de item                                                    | `minecraft:wheat`                                                                                             | O que a colheita rende                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `maxAge`                     | apenas crop                              | int                                                             | `7`                                                                                                           | Quantos estágios de crescimento                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `growth`                     | apenas plantas                           | objeto                                                          | nenhum                                                                                                        | Veja [Crescimento](#crescimento)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `tall`                       | crop, flower                             | objeto                                                          | nenhum                                                                                                        | Vários blocos de altura. Veja [Plantas altas](#plantas-altas)                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sapling`                    | apenas sapling                           | objeto                                                          | nenhum                                                                                                        | Veja [Mudas](#mudas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `needsOxygen`                | crop, flower, sapling, leaves            | booleano                                                        | `true`                                                                                                        | `true`: com o GalaxySpace, um `crop`, `flower`, `sapling` ou `leaves` murcha onde não há oxigênio. `false`: não murcha por falta de oxigênio. Veja [Oxigênio](#oxigênio)                                                                                                                                                                                                                                                                                                                   |
| `portal`                     | apenas portal                            | objeto                                                          | nenhum                                                                                                        | Veja [Portais e passagens](06-the-world-2.md#portais-e-passagens)                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `container`                  | apenas container                         | objeto                                                          | nenhum                                                                                                        | Veja [Contêineres](#contêineres)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway`                    | apenas portway                           | objeto                                                          | nenhum                                                                                                        | Veja [Rotas](#rotas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bell`                       | apenas bell                              | objeto                                                          | nenhum                                                                                                        | Veja [Sinos](#sinos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                     | não                                      | `true` ou `false`                                               | `true`                                                                                                        | Só para `log`: `false` deixa o bloco fora do nome `logWood` do dicionário de minérios, que é o que `pillar` faz                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`                     | não                                      | número a partir de 0                                            | nenhum                                                                                                        | Peso carregado do item do bloco, na unidade dos arquivos de pesos. Prevalece sobre cada entrada dos arquivos de pesos. Veja [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                 |

Um bloco com `detector` informa mudanças de redstone aos scripts, como um [evento `detector_change`](09-control-1.md#eventos-de-script). Seu estado `powered` é salvo com o mundo, então um reinício não perde nada. Os dois estados são desenhados com a variante que o arquivo de blockstate já indica, e o modelo é o mesmo para cada um, então o blockstate não precisa de variantes `powered`. Um detector colocado ao lado de energia o registra como ligado sem disparar, a menos que `detectorOnPlace` seja `true`. Adicionar `detector` a blocos já colocados os carrega desligados, e eles informam na próxima atualização de vizinho. Remover `detector` de um pacote enquanto um detector está ligado carrega esse bloco como uma variante de espaço reservado sem nome, então desligue os detectores antes de remover a chave.

### Dano por contato e partículas

*blocos*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Qualquer tipo de bloco aceita as duas chaves, exceto fluidos (use as chaves `creatures` deles). `contactDamage` fere criaturas vivas que estão em pé sobre o bloco, como o magma do vanilla faz: a cada `every` ticks, cada uma sofre `amount` de `damageType`. Um jogador agachado também é ferido, a menos que `sneakSafe` seja `true`, que é como o magma se comporta. Itens e outras entidades não vivas não são feridos. `particles` desenha cada entrada em todos os clientes perto do bloco, algumas vezes por segundo: com a `chance` dada, `count` partículas de `type` em um ponto aleatório a até `spread` blocos do centro do bloco, sobre a face de cima. O `contactDamage` ou `particles` da própria variante substitui o do arquivo. Camadas comprimidas não copiam nenhum dos dois.

| Chave                           | Obrigatório | Valores                 | Padrão      | Significado                                                                                                              |
| ------------------------------- | ----------- | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------ |
| `contactDamage.amount`          | não         | float, 0 a 1000         | `1.0`       | Dano por golpe; `0` significa nenhum                                                                                     |
| `contactDamage.damageType`      | não         | texto                   | `hot_floor` | Fonte do dano: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, ou um nome seu          |
| `contactDamage.every`           | não         | int em ticks, 1 ou mais | `20`        | Ticks entre golpes                                                                                                       |
| `contactDamage.skipsFireImmune` | não         | `true` ou `false`       | `true`      | `true`: criaturas imunes ao fogo não são feridas                                                                         |
| `contactDamage.sneakSafe`       | não         | `true` ou `false`       | `false`     | `true`: um jogador agachado não é ferido                                                                                 |
| `particles[].type`              | sim         | nome de partícula       |             | A partícula, pelos nomes que a chave `particle` de um estilo de coração aceita; uma que precise de argumentos é ignorada |
| `particles[].chance`            | não         | float, 0 a 1            | `0.2`       | Chance de uma baforada a cada vez que o jogo anima o bloco                                                               |
| `particles[].count`             | não         | int, 1 a 16             | `1`         | Partículas por baforada                                                                                                  |
| `particles[].spread`            | não         | float, 0 a 4            | `0.5`       | A que distância do centro, e a que altura acima do topo, elas aparecem                                                   |

### Camadas comprimidas

*blocos*

`compressable` empilha camadas sobre a variante de menor metadado de um arquivo de bloco. Essa variante é a camada 0, e cada arquivo gera só um conjunto de camadas. As camadas 1 a 16 usam os metadados 0 a 15 de `<name>_compressed`, e as camadas 17 a 20 usam metadados de `<name>_compressed_2`. Dureza e resistência crescem a cada camada, cada camada solta a si mesma, e ferramenta e som vêm da base.

Cada camada também recebe um nome no dicionário de minérios, `compressed<Name><n>x`, e uma textura mais escura que a da camada de baixo, com uma moldura que cresce. Uma base que queima dá a cada camada dez vezes o tempo de queima da camada abaixo.

Um bloco `container` ou um bloco com `detector` não pode ser a base, já que as camadas são blocos comuns sem nenhum dos dois. O RDPL registra um erro e não cria camadas para ele.

Um arquivo sem bloco próprio pode comprimir um item em vez disso, com `item`. A camada 0 passa a ser um bloco que o RDPL cria: nove itens formam esse bloco na receita, e dele saem nove de volta. Ele usa os metadados 0 de `<name>_compressed`, então esse bloco guarda as camadas 0 a 15 e `<name>_compressed_2` guarda o resto. Sua textura é a do próprio item sobre um fundo na cor do item, escurecida. Como no Additional Compression, a camada 0 tem dureza 6 e queima dez vezes mais que um item, e os nomes no dicionário de minérios começam em `compressed<Name>1x` na camada 0, então um arquivo com o nome do item recebe os mesmos nomes que o Additional Compression usa.

Para desenhar as camadas por conta própria, coloque um PNG onde o RDPL desenharia um: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, em que `<namespace>` é o namespace do arquivo e `<n>` é o número da camada. O RDPL desenha só as camadas que seus packs não trazem, então você pode substituir uma camada ou todas. Para manter o escurecimento e a moldura do RDPL mas começar de outra imagem, dê ao arquivo uma `texture` no lugar, e todas as camadas são feitas a partir dela.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Chave     | Obrigatória                | Valor                             | Padrão         | O que faz                                                                                                                                                                                                                                                                                                                                                              |
| --------- | -------------------------- | --------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sim, opcional com `item`   | 1 a 20                            |                | Quantas camadas construir sobre a camada 0. Com `item`, deixá-lo de fora dá só o Bloco de X. Diminuir depois mantém os blocos colocados; os metadados deles descem para a camada mais alta que sobrar                                                                                                                                                                  |
| `of`      | só sem `variants` e `item` | `id` ou `id:meta`, meta 0 a 15    | nenhum         | O bloco a comprimir num arquivo sem `variants`: um bloco de outro mod, um bloco vanilla ou um bloco que define um pacote                                                                                                                                                                                                                                               |
| `item`    | só sem `variants` e `of`   | `id` ou `id:meta`, meta 0 a 32766 | nenhum         | O item a comprimir num arquivo sem `variants`: um item de outro mod ou um item vanilla. A camada 0, o Bloco de X, é um bloco simples que o RDPL cria a partir de nove deles, a base sobre a qual as camadas comprimidas se constroem, como o pedregulho é para `of`, e não é contada em `layers`                                                                       |
| `texture` | não                        | caminho da textura                | modelo da base | A textura base de que as camadas são construídas, no lugar da que o RDPL lê do modelo da base ou do item. Necessária para um `item` com meta diferente de 0                                                                                                                                                                                                            |
| `recipes` | não                        | booleano                          | `true`         | `true` adiciona as receitas `<name>_compress_<n>` e `<name>_decompress_<n>`: nove da camada n-1 em grade 3x3 viram uma da camada n, e uma volta a nove. Para um `item`, `_compress_0` e `_decompress_0` transformam nove itens na camada 0 e vice-versa. `false` não adiciona nenhum dos dois conjuntos                                                                |
| `weight`  | não                        | `none` ou `scaled`                | `none`         | `scaled` dá a cada camada o peso da base vezes nove para cada nível de compressão, que é o peso dos nove itens que ela representa, e depois nove vezes isso para a camada seguinte. O peso base é o que o [sistema de peso](04-crafting-loot-and-trade.md#pesos-de-itens) dá ao bloco ou item base, incluindo o peso padrão. `none` deixa as camadas com o peso padrão |

### Chaves de variantes

*blocos*

| Chave           | Obrigatória | Valor                                    | Padrão           | O que faz                                                                                                                              |
| --------------- | ----------- | ---------------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | sim         | 0 a 15                                   |                  | O valor de metadados que esta variante reivindica                                                                                      |
| `hardness`      | não         | float                                    | `1.0`            | Quanto tempo leva para quebrar. A obsidiana é `50`, `-1` é inquebrável                                                                 |
| `resistance`    | não         | float                                    | `5.0`            | Resistência a explosões                                                                                                                |
| `light`         | não         | 0 a 15                                   | `0`              | Luz emitida                                                                                                                            |
| `harvestLevel`  | não         | int, 0 ou mais                           | `0`              | Substitui o nível de ferramenta desta variante. Acima de 3, só minera uma ferramenta cujo material tenha `harvestLevel` igual ou maior |
| `rarity`        | não         | `common`, `uncommon`, `rare`, `epic`     | `common`         | Cor do nome na dica                                                                                                                    |
| `maxSize`       | não         | 1 a 64                                   | `64`             | Tamanho da pilha                                                                                                                       |
| `oreDict`       | não         | lista de nomes do dicionário de minérios | nenhum           | Nomes do dicionário de minérios sob os quais esta variante é registrada                                                                |
| `drops`         | não         | lista de drops                           | solta a si mesmo | O que quebrá-lo rende                                                                                                                  |
| `contactDamage` | não         | objeto                                   | o do arquivo     | Substitui o `contactDamage` do arquivo nesta variante; `{ "amount": 0 }` o desliga                                                     |
| `particles`     | não         | lista de objetos                         | a do arquivo     | Substitui o `particles` do arquivo nesta variante; `[]` as desliga                                                                     |
| `container`     | não         | objeto com `rows` e `columns`            | o do arquivo     | Em um bloco contêiner, o tamanho próprio desta variante. Veja [Contêineres](#contêineres)                                              |

**Os metadados são permanentes.** O número que uma variante reivindica é gravado em todo mundo salvo que a contenha. Renumerar ou reordenar variantes depois transforma blocos colocados em outra coisa. Adicione variantes novas no final e nunca reutilize um número.

Um bloco `basic` pode ter dezesseis variantes; um `slab`, oito; `log` e `leaves`, quatro, porque os sinalizadores de eixo e de decaimento precisam de bits próprios; os tipos de estado único têm uma.

### Drops

*blocos*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Chave         | Obrigatória  | Valor                 | Padrão                                      | O que faz                                                                                                                                                                                                                                                                                            |
| ------------- | ------------ | --------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | uma das duas | nome de bloco ou item |                                             | O que é solto                                                                                                                                                                                                                                                                                        |
| `entity`      | uma das duas | nome de entidade      |                                             | Uma entidade liberada quando o bloco quebra, em vez de um item                                                                                                                                                                                                                                       |
| `meta`        | não          | int                   | `0`                                         | Qual variante dele                                                                                                                                                                                                                                                                                   |
| `amount`      | não          | int ou intervalo      | `1`                                         | Quantos                                                                                                                                                                                                                                                                                              |
| `chance`      | não          | 0 a 100               | `100`, ou `0` quando `guaranteed` é `false` | Com que frequência o drop acontece                                                                                                                                                                                                                                                                   |
| `weight`      | não          | int                   | `0`                                         | Acima de zero, a entrada entra em um pool que rende exatamente um drop. Veja abaixo                                                                                                                                                                                                                  |
| `bonusChance` | não          | lista de ints         | nenhum                                      | Lista de chances em porcentagem, uma por nível de fortuna, começando sem fortuna. Cada uma é a chance de o drop sair mais uma vez, na mesma quantidade, rolada nos mesmos dados de `chance`, então nunca acrescenta mais de um extra. A última entrada também vale para níveis de fortuna mais altos |
| `guaranteed`  | não          | booleano              | `true`                                      | Atalho legado para `chance`. `true` é `100`, `false` é `0`                                                                                                                                                                                                                                           |

Toda entrada sem `weight` é decidida por conta própria, então um bloco com três delas pode soltar as três ou nenhuma. Dê um `weight` às entradas e elas deixam de ser independentes: formam um único pool, do qual exatamente uma é escolhida a cada vez que o bloco quebra, com chances proporcionais aos pesos. Acima, o diamante e a esmeralda compartilham um pool na proporção de um para quatro, então um dos dois sempre sai e é a esmeralda quatro vezes em cinco, enquanto o rubi e o carvão são decididos separadamente e a traça é, de novo, um caso à parte. Itens e entidades formam pools separados, então um item ponderado e uma entidade ponderada não competem.

Uma entrada que nomeia uma `entity` solta uma onde o bloco estava, virada para um lado aleatório, e um mob recebe o tratamento de spawn habitual para a dificuldade local, então chega com o equipamento e os efeitos que teria tido. `amount` decide quantas, `chance` com que frequência, `weight` a coloca no pool de entidades. Acontece quando o bloco quebra, não importa como quebrou, então uma explosão ou um pistão as solta do mesmo jeito que uma picareta. `meta`, `bonusChance` e fortuna não significam nada para uma entidade e são ignorados.

Um drop que nomeia tanto um `block` quanto uma `entity` usa a entidade e avisa no log.

### Crescimento

*blocos*

Para `crop`, `flower`, `cane` e `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Chave             | Obrigatória | Valor                            | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ----------- | -------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | não         | int                              | `16`    | Estágios de crescimento antes de concluir                                                                                                                                                                                                                                                                                                                      |
| `spread`          | não         | int                              | `0`     | Só `vine`. `0` ou `1` desliga a propagação para os lados. Acima disso, uma trepadeira se espalha um bloco para o lado só enquanto houver menos desta quantidade da mesma trepadeira, ela incluída, a até dois blocos de distância na horizontal e um acima ou abaixo, então um número maior a deixa crescer mais densa. Ela nunca chega além do bloco seguinte |
| `maxHeight`       | não         | int                              | `3`     | Apenas cane. Que altura a coluna alcança                                                                                                                                                                                                                                                                                                                       |
| `drop`            | não         | nome de item                     | nenhum  | O que solta quando quebrado                                                                                                                                                                                                                                                                                                                                    |
| `dropCount`       | não         | int                              | `1`     | Quantos                                                                                                                                                                                                                                                                                                                                                        |
| `chance`          | não         | int, 1 ou mais                   | `1`     | Só para plantações. Uma atualização aleatória só segue para a rolagem de crescimento do próprio vanilla uma vez em cada tantas, então ela multiplica essa rolagem, não a substitui. `4` faz a plantação crescer cerca de um quarto tão rápido quanto sem a chave. Valores abaixo de 1 contam como 1. A farinha de osso ignora isso                             |
| `produceCount`    | não         | int, ou `{ "min": 0, "max": 2 }` | `1`     | Só cultivo. Quantos itens de cultivo uma plantação totalmente crescida larga, sorteados a cada colheita. Um `min` de 0 pode não largar nada. As sementes não mudam. Com `tall` e `produceFrom: all`, cada parte madura também sorteia                                                                                                                          |
| `needsSky`        | não         | booleano                         | `false` | `true`: só cresce onde o céu é visível. `false`: não precisa do céu                                                                                                                                                                                                                                                                                            |
| `needsWater`      | não         | booleano                         | `false` | `true`: só cresce perto de água. `false`: não precisa de água                                                                                                                                                                                                                                                                                                  |
| `waterRange`      | não         | int                              | `1`     | A que distância essa água pode estar                                                                                                                                                                                                                                                                                                                           |
| `damage`          | não         | booleano                         | `false` | `true`: machuca tudo o que a toca. `false`: não machuca                                                                                                                                                                                                                                                                                                        |
| `damageAmount`    | não         | float, meios corações            | `1.0`   | O quanto machuca                                                                                                                                                                                                                                                                                                                                               |
| `breaksNeighbors` | não         | booleano                         | `false` | `true`: quebra blocos colocados ao lado dela, como o cacto. `false`: não quebra                                                                                                                                                                                                                                                                                |

### Plantas altas

*blocos*

Um objeto `tall` faz de uma plantação ou de uma flor uma planta de vários blocos de altura. A plantação cresce subindo por suas partes conforme envelhece, e a flor é colocada inteira de uma vez, como uma planta dupla vanilla.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Chave         | Obrigatória | Valor                                                                             | Padrão                                      | O que faz                                                                                                                                                                                                                                                                                                     |
| ------------- | ----------- | --------------------------------------------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | não         | objeto                                                                            | nenhum                                      | Presente: a planta tem `parts` blocos de altura quando crescida. Ausente: tem um bloco                                                                                                                                                                                                                        |
| `parts`       | não         | inteiro de `2` a `4`                                                              | `3`                                         | Altura em blocos. Registra `<name>_part1` até `<name>_part<parts - 1>` ao lado da base. Um valor fora do intervalo é cortado para ele                                                                                                                                                                         |
| `rise`        | não         | lista de `parts - 1` inteiros, cada um de `1` a `maxAge`, estritamente crescentes | `ceil(maxAge * n / parts)` para a parte `n` | Só plantação. A idade da base em que a parte `n` aparece. Uma lista inválida é um erro no log e o padrão é usado                                                                                                                                                                                              |
| `produceFrom` | não         | `base` ou `all`                                                                   | `base`                                      | Só plantação. `base`: apenas a base solta colheita e sementes, e as partes não soltam nada. `all`: toda parte totalmente crescida também solta uma colheita                                                                                                                                                   |
| `regrow`      | não         | booleano                                                                          | `false`                                     | Só plantação. `false`: quebrar qualquer parte destrói a planta toda. `true`: quebrar a parte `n` acima da base remove as partes `n` e acima e leva a idade da base a `rise[n-1] - 1`, para que cresçam de novo. Um corte nunca quebra a base, então combine com `produceFrom: all` ou o corte não dá colheita |

`opaque: false` é obrigatório, pois uma plantação de conteúdo sem ele se solta sozinha, e as partes leem o mesmo arquivo de bloco. `seed` e `produce` mantêm o seu sentido, e `growth.soil` e o `soil` do item de semente ainda decidem em que a base se apoia. As partes não precisam de solo nem de luz.

**Cada tipo reage a `tall` à sua maneira.**

| Tipo                      | Com `tall`                                                                                                                                                                                                                              |
| ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | As partes sobem com a idade da base, nas idades de `rise`                                                                                                                                                                               |
| `flower`                  | Todas as partes são colocadas de uma vez, e `rise`, `regrow` e `produceFrom` são ignorados com um aviso no log. Colocar exige blocos livres acima, como numa planta dupla vanilla, ou a colocação falha. O item da base é solto uma vez |
| `cane`, `vine`, `sapling` | Não suportado: `tall` é ignorado com um aviso. Uma cana e uma trepadeira já fazem crescer uma coluna até `growth.maxHeight`, e um sapling vira uma árvore                                                                               |

**Como a plantação cresce.** Só a base recebe ticks e tira luz, solo e crescimento do ambiente como sem `tall`. Quando a idade dela muda, por um tick ou por farinha de ossos, ela para abaixo da primeira parte cujo bloco acima está ocupado, e tenta de novo nos ticks seguintes. Cada parte é então definida ou colocada com a idade da base assim que esta chega à sua idade de `rise`. Uma parte perdida na borda de um chunk ou por um comando volta no próximo tick da base. Uma base colocada pela geração do mundo ou por um comando numa idade crescida recebe suas partes da mesma forma.

**Como ela quebra.** Uma parte só se apoia na base ou na parte abaixo. Quebrar qualquer coisa sob uma parte a derruba, seja qual for a causa, e cada parte solta o seu butim pela própria regra, uma vez. Com `regrow` definido como `false`, o jogador que quebra uma parte quebra a base também; uma parte perdida de outro modo é refeita pela base. Quebrar no Criativo não solta nada. Farinha de ossos usada em qualquer parte age sobre a base.

**Caixa e aparência.** Nenhuma parte tem colisão. A base mantém a caixa de plantação do vanilla por idade até a sua primeira idade de `rise`, depois é um bloco inteiro, e uma parte é um bloco inteiro recuado dois pixels de cada lado. Pegar bloco numa parte dá a semente, ou o item da base numa flor. Cada parte tem o próprio blockstate e os próprios modelos, veja [Blockstates por tipo](#blockstates-por-tipo); desenhe o caule na base e nas partes do meio, e a espiga no topo.

### Propagação

*blocos*

Para blocos `basic` e `ore`. Um bloco que nomeia os blocos sobre os quais se espalha se comporta como a grama que se espalha sobre a terra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Chave         | Obrigatória | Valor                    | Padrão | O que faz                                                                               |
| ------------- | ----------- | ------------------------ | ------ | --------------------------------------------------------------------------------------- |
| `spreadsOnto` | não         | lista de nomes de blocos | nenhum | Blocos sobre os quais se espalha. O primeiro é aquele em que ele volta a se transformar |

O bloco recebe ticks aleatórios e segue a grama do vanilla. Onde a luz acima dele é 9 ou mais, ele faz quatro tentativas por tick em um ponto aleatório a até um bloco de cada lado e de três blocos abaixo até um acima. O ponto vira este bloco se for um bloco da lista, se a luz acima do ponto for 4 ou mais e se o bloco acima dele bloquear no máximo 2 de luz. Onde a luz acima dele é menor que 4 e o bloco acima bloqueia mais de 2 de luz, ele volta a ser o primeiro bloco da lista. `minecraft:dirt` é só terra comum; os metadados vão como terceira parte, então `minecraft:dirt:1` é terra grossa.

### Mudas

*blocos*

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

Uma `structure` substitui a árvore gerada por um dos seus modelos, que é o jeito de construir algo que um gerador não consegue, e nada mais no bloco precisa ser escrito. Nomeie vários em `structures` e a muda escolhe um a cada vez que cresce, para que um bosque não seja a mesma árvore repetida:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Chave        | Obrigatória | Valor                    | Padrão             | O que faz                                                                                                                                                                                             |
| ------------ | ----------- | ------------------------ | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | não         | lista de nomes de blocos | nenhum             | Em que ela vai crescer                                                                                                                                                                                |
| `stages`     | não         | int                      | `2`                | Estágios de crescimento antes de virar uma árvore                                                                                                                                                     |
| `chance`     | não         | int                      | `7`                | Uma em N por tick aleatório                                                                                                                                                                           |
| `light`      | não         | 0 a 15                   | `9`                | Nível de luz necessário                                                                                                                                                                               |
| `log`        | não         | nome de bloco            | `minecraft:log`    | Bloco do tronco                                                                                                                                                                                       |
| `leaves`     | não         | nome de bloco            | `minecraft:leaves` | Bloco das folhas                                                                                                                                                                                      |
| `height`     | não         | int                      | `4`                | Altura do tronco                                                                                                                                                                                      |
| `structure`  | não         | `namespace:name`         | nenhum             | Crescer para este modelo em vez de uma árvore gerada                                                                                                                                                  |
| `structures` | não         | lista                    | nenhum             | Vários modelos para os quais crescer, um escolhido a cada crescimento. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para chances iguais. Substitui `structure` |

**Crescimento de árvores.** Dê à muda uma lista `trees` e ela não solta mais a sua árvore de uma vez. Depois dos próprios estágios, ela começa uma árvore que cresce alguns blocos por vez, até a forma final que você listar. Toda chave abaixo é opcional, e sem `trees` nenhuma delas é lida, então a muda funciona como antes. Com `trees` presente, `structure` e `structures` são ignoradas e o carregamento registra um aviso.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Chave            | Obrigatória         | Valor                       | Padrão                                                              | O que faz                                                                                                                                                                                                                                                                                                                                |
| ---------------- | ------------------- | --------------------------- | ------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trees`          | não                 | lista de entradas de árvore | nenhum                                                              | As formas finais em que a muda pode crescer, cada uma com um `weight` opcional (um int, 1 ou mais, padrão 1). Uma é sorteada quando a árvore começa. Veja Entradas de árvore abaixo                                                                                                                                                      |
| `steps`          | não                 | `0`, ou de 4 a 64           | `0`                                                                 | Quantos passos a árvore leva do começo até o tamanho completo. `0` calcula a partir da altura e da largura da forma sorteada, dentro de 4 a 64. Outro valor fora de 4 a 64 é limitado e registra um aviso. `stages` são os estágios da própria muda antes da árvore começar; `steps` é o crescimento da árvore depois disso              |
| `blocked`        | não                 | `wait`, `reset`, `drop`     | `wait`                                                              | O que acontece quando um passo não tem espaço para os troncos. `wait` tenta de novo na próxima chance. `reset` tira tudo o que a árvore colocou e volta a muda para o estágio 0. `drop` tira tudo e solta a muda como item                                                                                                               |
| `growBy`         | não                 | `chance`, `time`            | `chance`                                                            | `chance` dá um passo cada vez que um tick de crescimento passa da `chance` e as condições são atendidas. `time` dá um passo a cada `stepTicks` ticks de tempo de jogo enquanto as condições valem                                                                                                                                        |
| `stepTicks`      | com `growBy` `time` | int, 1 ou mais              | nenhum                                                              | Ticks por passo no modo de tempo. Os estágios da muda também contam, então ir do plantio até a árvore completa leva `stepTicks` vezes os estágios mais `steps`. Sem ele com `growBy` `time`, a muda cresce por chance e o carregamento registra um erro                                                                                  |
| `catchUp`        | não                 | `world`, `pause`            | `world`                                                             | Modo de tempo com o chunk descarregado. `world` soma esse tempo quando o chunk carrega de novo, julgado pelas condições como estão no momento do carregamento. `pause` não soma                                                                                                                                                          |
| `catchUpLimit`   | não                 | int, 0 ou mais              | `0` (sem limite)                                                    | O máximo de passos que um carregamento de chunk pode recuperar. O resto do tempo ganho é descartado                                                                                                                                                                                                                                      |
| `bonemeal`       | não                 | `step`, `time`, `off`       | muda: um estágio por uso, como antes; árvore em crescimento: `step` | `step` dá um passo por uso, um estágio da muda ou um passo de crescimento, sem sorteio de chance. `time` soma `bonemealTicks` ao relógio; no modo chance age como `step`. `off` faz a farinha de ossos não fazer nada e não ser gasta, na muda e na árvore. O modo de farinha de ossos do crescimento ao agachar também segue esta chave |
| `bonemealTicks`  | não                 | int, 0 ou mais              | `0`                                                                 | Ticks que um uso soma com `bonemeal` `time`                                                                                                                                                                                                                                                                                              |
| `bonemealChecks` | não                 | booleano                    | `false`                                                             | `true`: um passo de farinha de ossos também precisa das condições, e o espaço continua sempre verificado. `false`: não precisa, e só o espaço é verificado                                                                                                                                                                               |
| `biomes`         | não                 | lista de ids de bioma       | qualquer bioma                                                      | A árvore só cresce nestes biomas                                                                                                                                                                                                                                                                                                         |
| `needsSky`       | não                 | booleano                    | `false`                                                             | Como nas plantas. `true`: a ponta que cresce precisa ver o céu. `false`: não precisa                                                                                                                                                                                                                                                     |
| `needsWater`     | não                 | booleano                    | `false`                                                             | Como nas plantas. `true`: a água precisa estar perto da base. `false`: não precisa                                                                                                                                                                                                                                                       |
| `waterRange`     | não                 | int                         | `1`                                                                 | Até que distância da base procurar água                                                                                                                                                                                                                                                                                                  |

`light`, `biomes`, `needsSky` e `needsWater` são as condições, nos dois modos. `chance` só é lida quando `growBy` é `chance`; numa muda ela mantém o sentido de uma em N, e cada passo de crescimento passa com as mesmas chances de uma em N que um estágio. Água e bioma são verificados na base da árvore. Luz e céu são lidos na ponta que cresce, então a copa da própria árvore nunca a deixa na sombra. As regras de água que um bloco de muda já tem continuam valendo enquanto ele for uma muda.

No modo de tempo, uma árvore descarregada recebe o tempo que perdeu quando o chunk carrega, julgado pelas condições como estão naquele momento. Uma noite ou uma seca que caiu no tempo descarregado não é descontada à parte. Uma árvore que cresceu no modo `time` continua crescendo com randomTickSpeed 0, mas uma muda que a geração do mundo ou uma estrutura colocou só começa a partir de um tick aleatório, então com randomTickSpeed 0 ela espera.

O tronco de um modelo `structure` precisa ficar na sua coluna central, que é o meio da largura e da profundidade do modelo, arredondado para baixo. A árvore gira e espelha em torno dessa coluna, então o tronco continua onde a muda estava em cada giro. Um modelo sem tronco a até um bloco da coluna é colocado inteiro de uma vez, e também um que não tenha tronco nenhum.

A farinha de ossos funciona em qualquer tronco da árvore, em cada coluna de um tronco 2x2 e em cada tronco acima dele, não só na base. Ela segue `bonemeal`, e a árvore cresce um passo.

Um quadrado 2x2 de mudas no modo de tempo faz uma árvore só: a primeira muda do quadrado a chegar ao seu tempo cresce a árvore gigante, e as outras três são gastas por ela.

Se você editar um modelo ou a lista `trees`, ou remover a muda, as árvores que já cresciam dela param de crescer; os blocos ficam onde estão e o log diz o motivo. Um bloco do mesmo tipo da árvore que um comando como `/setblock` coloca no lugar de uma árvore entre duas verificações conta como parte dela.

Uma forma com mais de 4096 blocos, ou que fique fora de uma caixa de 48 blocos de largura, 64 de altura e 48 de profundidade em volta do início, cresce inteira de uma vez, com uma linha no log. Essa caixa vai 24 blocos para cada lado, 16 para baixo e 47 para cima.

Cada entrada de árvore é uma de `structure`, `vanilla` ou `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valor                                             | Padrão                                                                                                            | O que faz                                                                                                                                                                              |
| ------------------ | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` de um modelo                     | nenhum                                                                                                            | A forma final é o modelo, centralizado na muda como um `structure` acima, depois espelhado e girado em torno da sua coluna central. O tronco precisa ficar nessa coluna                |
| `turns`, `mirrors` | listas, como em `turns` e `mirrors` de um imprint | só `none`                                                                                                         | Sorteados uma vez quando a árvore começa. Só uma entrada `structure` os lê; nas outras eles registram um aviso                                                                         |
| `vanilla`          | `minecraft:sapling:<meta>`                        | nenhum                                                                                                            | A forma final é a árvore que aquela muda do vanilla cresceria neste lugar, com as chances próprias do vanilla e a sua regra 2x2. Um id de outro mod é um erro e a entrada é descartada |
| `own`              | `true`                                            | nenhum                                                                                                            | A forma final é a árvore que a muda sorteada cresce sozinha. Um bloco seu usa a árvore gerada dele; uma muda do vanilla usa a dela, como com `vanilla`                                 |
| `inSteps`          | booleano                                          | `true` para `structure`, `vanilla` e `own` em muda do vanilla ou do RDPL; `false` para `own` em muda de outro mod | `true` faz a árvore crescer em passos. `false` coloca a forma inteira quando a árvore começa, então uma árvore de mod cresce como o mod a desenhou, a menos que você opte por passos   |
| `weight`           | int, 1 ou mais                                    | `1`                                                                                                               | A sua parcela no sorteio                                                                                                                                                               |

### Oxigênio

*blocos*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Com o `enableOxygenForPlantsAndFoods` do GalaxySpace definido como `true`, um `crop`, `flower` ou `sapling` em um mundo sem oxigênio murcha até virar um arbusto morto ou desaparece, e as `leaves` secam, onde quer que nenhuma sala vedada ou bolha de oxigênio mantenha ar ao redor deles, e em um mundo muito quente ou frio também onde quer que não haja controle térmico; `"needsOxygen": false` poupa o bloco, que vive ali como viveria no overworld.

## Contêineres

*blocos e itens*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

Um item contêiner carregado pode mudar de tamanho pela sua variante, com o objeto `container` próprio da variante:

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

Um pacote pode impedir itens de entrar em um contêiner com `blacklist`, e definir quantas vezes um item carregado abre com `uses`:

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Configuração      | Tipo              | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | ----------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | int               | `3`      | Quantas fileiras de espaços, de 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `columns`         | int               | `9`      | Quantos espaços por fileira, de 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lootTable`       | texto             | vazio    | Uma tabela de saque sorteada no bloco na primeira vez que algo alcança seu conteúdo, seja um jogador abrindo-o, um funil, um comparador ou a quebra do bloco, exatamente como um baú de masmorra é preenchido. Um contêiner colocado por um jogador nunca a sorteia. Vazio deixa o contêiner começar vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `chestModel`      | booleano ou texto | `false`  | `true`: desenha como um baú com tampa que abre, com a arte do baú vanilla; um nome de textura como `mypack:blocks/strongbox_chest` usa a sua própria folha de baú, tanto para o bloco colocado quanto para o item. Dê ao blockstate o modelo `resourcedatapackloader:pack_chest`, com o mesmo nome em `texture`, para que o item na sua mão também tenha formato de baú. Um bloco com modelo de baú também assume `opaque` como `false` por padrão, como um baú vanilla, de modo que a luz não é cortada no bloco e o baú não é desenhado escuro. `false`: desenha como um bloco comum do seu próprio modelo.                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `facing`          | booleano          | `false`  | `true`: o bloco colocado vira a frente, o lado norte do modelo, para o jogador. Na 1.12.2 o seu arquivo blockstate precisa citar as variantes, como `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; nas versões posteriores o blockstate gerado gira o modelo, e o seu próprio arquivo também pode citar `facing`. As estruturas também o giram. Só para blocos; em um item, ou junto com `chestModel` ou `shulkerModel`, um erro é registrado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `shulkerModel`    | booleano ou texto | `false`  | `true`: desenha como uma caixa de shulker cuja tampa se levanta e gira ao abrir, com os sons de abrir e fechar da caixa de shulker do vanilla e a arte roxa do vanilla; um nome de textura como `minecraft:entity/shulker/shulker_red`, ou a sua própria folha organizada como a do vanilla, desenha essa textura em vez disso, tanto para o bloco colocado quanto para o item. A caixa fica voltada para o lado do bloco em que foi colocada, como uma caixa de shulker do vanilla, então fica em pé no chão, fica de cabeça para baixo preso ao teto e fica deitada encostada em uma parede; uma colocada de qualquer outro jeito, por comando ou estrutura, fica em pé. Dê ao blockstate o modelo `resourcedatapackloader:pack_shulker`, com o mesmo nome em `texture`, para que o item na sua mão também tenha formato de caixa. Ele assume `opaque` como `false`, assim como `chestModel`. Definir os dois desenha um baú e ignora `shulkerModel`, com uma linha de erro dizendo isso. `false`: desenha como definido por `chestModel` |
| `guiTexture`      | texto             | vazio    | Sua própria imagem de fundo para a tela. Vazio desenha uma a partir da tela de baú vanilla, no tamanho que as fileiras e colunas exigirem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `guiWidth`        | int               | nenhum   | A largura dessa imagem, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `guiHeight`       | int               | nenhum   | A altura dessa imagem, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `keepContents`    | booleano          | `false`  | `true`: quebrar o bloco faz com que ele caia como um único item que guarda tudo o que tinha dentro, como uma caixa de shulker, e colocar esse item devolve tudo ao lugar. Ele cai como ele mesmo no lugar de qualquer lista `drops`, com qualquer ferramenta e também numa explosão, mantém o nome dado na bigorna e não empilha; um jogador no modo criativo que quebra um vazio não recebe nada. A dica do item mostra quantas pilhas ele guarda. Ele não entra em outro contêiner do pacote nem em um carregado, e um funil não consegue colocá-lo num bloco com `keepContents`, então nada fica aninhado; um item contêiner que já estava dentro cai quando o bloco é quebrado. Só para blocos. `false`: o conteúdo se espalha como antes                                                                                                                                                                                                                                                                                               |
| `ender`           | booleano          | `false`  | `true`: abre o armazenamento próprio do jogador no lugar dos espaços do contêiner, do jeito que um baú do End faz. Todo contêiner com `ender` como `true`, bloco ou item, segurado ou usado num espaço do Baubles, abre esse mesmo armazenamento, e o que cada jogador guarda é só dele, a menos que `enderOwner` escolha outro armazenamento. O armazenamento é salvo com o mundo, um por jogador em todas as dimensões, e mantido após a morte; comporta até 108 espaços, e um contêiner mostra os primeiros `rows` × `columns` deles, então um menor deixa o resto fora de vista sem perdê-lo. `lootTable` e `keepContents` são ignorados nele, com uma linha de erro avisando. Um funil ou um cano não consegue colocar itens nele, a menos que `enderAutomation` esteja `true`. `false`: o contêiner usa os próprios espaços                                                                                                                                                                                                           |
| `contentsLine`    | booleano          | `false`  | Só para itens: `true` acrescenta uma linha à dica do item, `Guarda 3 pilhas`, contando as pilhas que ele guarda, do jeito que um bloco com `keepContents` já faz. `false` não mostra essa linha no item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderChest`      | booleano          | `false`  | `true`, em um contêiner com `ender`, no máximo 27 espaços, `enderOwner` `player` e sem `enderAutomation`: abre o baú do fim vanilla do dono no lugar do depósito do próprio jogador, enquanto o dono está online. Em qualquer outro contêiner, é registrado no log e ignorado. `false`: abre o depósito do próprio jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `enderAutomation` | booleano          | `false`  | `true`, só para um bloco com `ender`: funis, canos e comparadores trabalham com o armazenamento do jogador que colocou o bloco, esteja ele online ou não: colocam itens, tiram itens e leem o quanto está cheio, nos primeiros `rows` × `columns` espaços. Quem abre o bloco continua vendo o próprio armazenamento. Um bloco colocado por algo que não é um jogador, ou colocado antes de esta opção ser `true` numa versão anterior, não tem dono e continua fechado para automação até ser quebrado e colocado de novo. `false`: funis, canos e comparadores não alcançam o armazenamento. Sem `ender`, `true` é ignorado com uma linha de erro                                                                                                                                                                                                                                                                                                                                                                                          |
| `enderOwner`      | texto             | `player` | Em um contêiner com `ender`, de quem é o armazenamento que abre. `player`: o de quem o abre. `team`: um armazenamento compartilhado pela equipe de quem abre. `placer`: o armazenamento do jogador que colocou o bloco, para todos. Sem equipe, ou sem colocador como um item carregado, abre o armazenamento do próprio jogador que abre. Em um contêiner sem `ender` é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tooltip`         | booleano          | `false`  | `true`: o item ganha linhas cinzas dessa dica sobre o contêiner: de quem é o armazenamento ender que ele abre, em que se transforma ou com o que é lavado, os usos restantes e o espaço do Baubles, cada um só onde se aplica. `false`: nenhuma dessas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `bauble`          | texto             | vazio    | Somente para itens: o espaço do Baubles em que ele pode ser usado — `amulet`, `ring`, `belt`, `trinket`, `head`, `body` ou `charm`. Uma mochila geralmente usa `body` ou `charm`. Ignorado, sem afetar o restante do item, quando o Baubles não está instalado. Cada nome corresponde a um quadrado da aba do Baubles, então um item que pede `body` cabe nesse quadrado e em nenhum outro; `ring` são os dois quadrados de anel e `trinket` cabe em todos os quadrados. O Baubles é uma dependência opcional: este mod carrega depois dele quando ele está presente e funciona sem ele quando não está, então um pacote que cita um espaço é seguro em um servidor que nunca ouviu falar do Baubles.                                                                                                                                                                                                                                                                                                                                       |
| `blacklist`       | lista de texto    | nenhum   | Itens que não podem ser colocados, como nomes de itens com um meta opcional ou nomes de minério com `#`. Cliques, cliques com shift e funis os recusam. Contêineres de itens e caixas de shulker que guardam seu conteúdo já são sempre recusados.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `uses`            | int               | `0`      | Em um item contêiner carregado, quantas vezes ele pode ser aberto. Cada abertura usa uma; no limite ele fica no inventário e recusa abrir. Uma barra mostra o que resta. `0` é ilimitado. Um bloco ignora isso, com uma linha de erro dizendo isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornOut`         | texto             | `keep`   | O que um contêiner carregado faz quando os `uses` acabam: `keep` fica e se recusa a abrir, `break` é gasto na última abertura. O conteúdo da loja do Ender nunca se perde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

Em um item, uma variante pode trazer o próprio objeto `container`. As chaves da variante substituem as do item; o que ela deixar de fora continua como o item define. O tamanho, os modelos, `ender` e o restante são lidos por pilha a partir da sua variante, então um item pode ser vendido em vários tamanhos. Uma variante sem `container` usa o do item. Os itens guardados ficam nos dados da pilha por número de slot, então uma pilha trocada para uma variante maior mantém o conteúdo.

Um bloco contêiner colocado pode mudar de tamanho conforme a variante. Aqui o bloco é de 3 por 9, a variante `big` é de 6 por 9 e a variante `wide` é de 3 por 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Chave     | Tipo | Padrão     | O que faz                                                                                                      |
| --------- | ---- | ---------- | -------------------------------------------------------------------------------------------------------------- |
| `rows`    | int  | o do bloco | Linhas desta variante quando colocada, de 1 a 9; outros valores são cortados para isso com uma linha de erro   |
| `columns` | int  | o do bloco | Colunas desta variante quando colocada, de 1 a 12; outros valores são cortados para isso com uma linha de erro |

Em uma variante de bloco só o tamanho pode mudar; qualquer outra chave é informada como desconhecida. Uma variante sem `container` mantém o tamanho do bloco, e um bloco sem `container` o ignora com uma linha de erro. O tamanho é lido quando o contêiner é colocado, aberto, melhorado ou posto no chão a partir de um item carregado; por isso o `placesAs` de um contêiner carregado precisa ter o mesmo tamanho de pelo menos uma variante do bloco, e uma variante só é colocada com esse item quando o tamanho dela combina. Uma melhoria para uma variante é recusada quando ela é menor que o contêiner sendo melhorado.

**Nove fileiras por doze é o limite**, que é o maior que o Iron Chest oferece e o máximo que uma tela comporta. Um pacote que pedir mais é limitado a isso, com uma linha de erro avisando. Um aviso sobre a maior delas: uma tela de nove fileiras tem 276 pixels, e um monitor 1080 com escala de GUI `auto` dá 270, então o topo e a base são cortados em três pixels cada — a escala 3 mostra tudo. O Iron Chest comporta nove fileiras porque traz sua própria arte mais compacta; um pacote que queira o mesmo pode definir `guiTexture` e desenhar a sua.

**A tela é desenhada, não incluída.** Um contêiner de nove colunas ou menos e seis fileiras ou menos usa a tela de baú vanilla como ela é, então fica exatamente como um baú desse tamanho. Qualquer coisa maior é montada a partir da mesma imagem na hora de desenhar -- a borda superior, uma fileira de espaços repetida até caber e a parte inferior com o inventário do próprio jogador -- de modo que um pacote pode pedir tamanhos que nenhuma tela vanilla cobre sem incluir uma imagem própria. `guiTexture` substitui tudo isso quando um pacote quer seu próprio visual, e então `guiWidth` e `guiHeight` precisam informar o tamanho, ou a tela desenhada é usada e uma linha de erro avisa.

**O que o bloco faz.** Ele mantém seu conteúdo ao salvar e recarregar, solta-o quando quebrado, responde a um comparador conforme o quanto está cheio e pode ser renomeado em uma bigorna como um baú. `chestModel` também lhe dá o som de abertura do baú e a animação da tampa, e `shulkerModel` dá os sons e a tampa que se levanta da caixa de shulker; com os dois desligados, o bloco é desenhado a partir do modelo que o seu próprio `modelBlock` indicar, então um caixote, um barril ou um armário funcionam.

**Um contêiner do Ender é um armazenamento por jogador.** Definir `ender` como `true` em um contêiner que já tem itens deixa esses itens onde estavam: um item os mantém fora de vista, eles reaparecem se `ender` for `false`, e um bloco os solta quando é quebrado. Nada do armazenamento viaja com o item, então uma mochila do Ender pode ser largada, perdida ou trocada sem que o conteúdo vá junto. Sem `enderAutomation`, um funil ainda pode retirar o que o bloco guardava antes de `ender` ser `true`, e um comparador lê essas sobras, não o armazenamento. Com a opção, o bloco guarda quem o colocou, e tudo o que um funil ou um cano move entra ou sai do armazenamento desse jogador, o mesmo que as bolsas dele e os outros blocos do Ender abrem.

**Colorindo um baú.** A folha do baú é uma textura comum, então um mapa de pixels pode recolorir a vanilla sem desenhar um único pixel: faça `extends` dela e dê um `tint`, depois cite esse mapa em `chestModel` e como `texture` do modelo.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

O bloco colocado e o item na sua mão leem esse mesmo nome, então combinam. Citá-lo em apenas um dos dois deixa o outro no marrom vanilla.

**Pintando uma caixa de shulker.** Cada cor do vanilla já é uma folha, `minecraft:entity/shulker/shulker_<color>`, com os dezesseis nomes de corante (`light_blue`, `silver` para cinza-claro), então dezesseis cores são dezesseis arquivos de contêiner, cada um citando a sua folha em `shulkerModel` e como `texture` do modelo. Uma cor que o vanilla não tem é um mapa de pixels que `extends` `minecraft:textures/entity/shulker/shulker_white` com um `tint`, do mesmo jeito que um baú é recolorido. A folha pertence ao bloco inteiro, não a uma das suas `variants`. Uma caixa de shulker mantém o lado para o qual está voltada ao salvar, recarregar e melhorar o contêiner; quebrá-la e colocá-la de novo a faz voltar para o novo lado, como no vanilla.

**Um item contêiner pode ser usado no corpo.** Dê a ele `bauble` e, onde o Baubles está instalado, ele vai para esse espaço e uma tecla o abre sem precisar tirá-lo — `V` por padrão, reatribuível em Resource Data Pack Loader nos controles. `B` é o que o Baubles vincula à sua própria aba, então as duas não compartilham a tecla. Pressioná-la de novo, com um contêiner usado já aberto, passa para o próximo que você estiver usando e volta ao começo, de modo que vários usados ao mesmo tempo ficam todos acessíveis. A tecla só aparece quando o Baubles está presente, e todo o resto do item, o clique direito e seu inventário, funciona com ou sem ele. O Baubles não tem espaço próprio para mochila; `body` e `charm` são os dois que uma mochila costuma usar.

**Extras de item carregado.** Um item com `container` também pode ser lavado, colocado como bloco, renomeado e desenhado em quem o veste. Toda configuração é opcional, e um item sem elas se comporta como antes. As quatro são para itens; em um bloco são ignoradas com uma linha de erro.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Configuração | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | -------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `washesTo`   | texto    | vazio   | Clique com o botão direito em um caldeirão com água usando este item e ele se transforma no item citado aqui, `modid:item` ou `modid:item:meta`, mantendo o conteúdo, o nome e tudo mais salvo nele. A água do caldeirão cai um nível, como acontece com uma armadura de couro, também no criativo. Os dois itens precisam dos mesmos `rows`, `columns` e `ender`; caso contrário uma linha de erro avisa e nada é lavado. Agachado, isso é ignorado. Vazio: o caldeirão não faz nada                                                                                                                                                                                                                                                                                                                                                                                                            |
| `placesAs`   | texto    | vazio   | Agache e clique com o botão direito em um bloco com este item e ele é colocado como o bloco de contêiner citado aqui, `modid:block`, com tudo o que está dentro e seu nome, e o item é gasto. O meta da própria pilha escolhe a variante de bloco de mesmo número. O bloco precisa de `keepContents` (ou `ender`, e então o item precisa de `ender` também) e dos mesmos `rows` e `columns`; caso contrário uma linha de erro avisa e o item não é colocado. Quebrar esse bloco solta de novo este item com o conteúdo, no lugar do item próprio do bloco. O desgaste do item (`uses`) fica no bloco colocado e volta com o item solto: cada abertura do bloco gasta um uso, nenhum no modo criativo, e no limite vale `wornOut`, em que `break` remove o bloco sem soltar nenhum item, só o conteúdo que ele guardava. Sem agachar, o item abre como antes. Vazio: o item não pode ser colocado |
| `rename`     | booleano | `false` | `true`: a tela do item ganha um pequeno botão `Aa` na barra de título. Ele abre uma tela de texto; Concluído nomeia o item (até 35 caracteres, como uma bigorna faz) e reabre a tela com o novo nome no título, e um nome vazio o limpa. Funciona para um item na mão, usado em um slot do Baubles ou em `ender`. Precisa deste mod no cliente; um cliente sem ele nunca vê o botão. `false`: sem botão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornModel`  | booleano | `false` | `true`, com `bauble` definido: enquanto o item é usado em um slot do Baubles, ele é desenhado nas costas de quem o usa, com o próprio modelo de item, para todos os jogadores, inclusive você na terceira pessoa. Só o primeiro item desse tipo usado é desenhado, e nada é desenhado enquanto quem o usa estiver invisível. Precisa deste mod no cliente; um cliente sem ele não vê nada nas costas e nada mais muda. `false`: nada é desenhado                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

**A tabela de saque é preenchida no primeiro uso**, não quando o bloco é colocado, o que a torna útil em uma estrutura: quem abrir primeiro recebe o sorteio, e um funil ou um comparador que a alcançar antes a sorteia da mesma forma. A mesma tabela pode ser usada por `lootTable` em uma forma de imprint ou em um terreno de vila, então um pacote pode colocar esses blocos pelo worldgen e abastecê-los do mesmo jeito.

**Qualquer item pode ser equipado.** `bauble` também é uma chave de item, não só de contêiner, então um anel, um amuleto ou um talismã não precisa de contêiner. O item vai para esse espaço do Baubles e, enquanto estiver nele, `wornEffects` e `wornAttributes` se aplicam a quem o usa. Um item de armadura não precisa de `bauble`: as mesmas duas chaves se aplicam enquanto ele é usado no slot de armadura próprio, e isso funciona sem o Baubles instalado.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

Uma entrada de `wornEffects` aceita `potion`, `amplifier`, `ambient` e `showParticles`, que aqui vem `false`. Ela não tem `duration`: o efeito é mantido enquanto o item estiver equipado e some de um a dois segundos depois de tirado. Uma entrada de `wornAttributes` aceita `attribute`, `amount` e `operation`, em que `0` soma, `1` multiplica a base e `2` multiplica o total, e a alteração é removida junto com o item. Não há `uuid`: a alteração leva o nome do item, então dois itens iguais equipados ao mesmo tempo compartilham uma só alteração e não se acumulam. Os efeitos são lidos uma vez por segundo, e os atributos de um slot do Baubles também; um atributo em um item `armor` é aplicado no momento em que é vestido e removido no momento em que é tirado, e aparece na sua dica como qualquer atributo de armadura. Nenhum dos dois é salvo com o jogador. Um item de armadura na mão ou colocado no slot errado por comando não faz nada. Uma criatura usando a armadura recebe os atributos, mas não os efeitos. Tirar um bônus de vida reduz a vida de quem o usava ao novo máximo. Os tipos de espaço do Curios que um pacote moderno pode adicionar não têm equivalente aqui, porque os espaços do Baubles são fixos; por isso a pasta `curioslots` não é lida nesta versão.

### Melhorando um contêiner

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Um item contêiner carregado é melhorado com um caminho de nomes de item:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Configuração   | Tipo             | Padrão   | O que faz                                                                                                                                                                                                                        |
| -------------- | ---------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | lista de objetos | nenhum   | As mudanças que este item pode fazer, cada uma com um `fromBlock` e um `toBlock`. Vale a primeira entrada cujo `fromBlock` combina                                                                                               |
| `fromBlock`    | texto            | nenhum   | O bloco de contêiner em que o item atua                                                                                                                                                                                          |
| `toBlock`      | texto            | nenhum   | O bloco de contêiner em que ele se transforma. Precisa ter pelo menos tantos espaços quanto o original                                                                                                                           |
| `fromItem`     | texto            | nenhum   | O item contêiner carregado em que o caminho atua, como um nome de item com um meta opcional, como `mypack:backpack:0`. Use com `toItem`, no lugar de `fromBlock` e `toBlock`                                                     |
| `toItem`       | texto            | nenhum   | O item de contêiner em que ele se torna, escrito do mesmo jeito. Precisa ter pelo menos tantos slots                                                                                                                             |
| `consume`      | booleano         | `true`   | `true`: gasta um item por melhoria. Um jogador no modo criativo nunca gasta nenhum. `false`: uma melhoria não gasta item                                                                                                         |
| `unopenedLoot` | texto            | `refuse` | O que fazer com um contêiner cujo saque ainda não foi sorteado. `refuse` pede ao jogador que o abra primeiro; `carry` leva junto a tabela de saque pendente, que então é sorteada na primeira vez que o contêiner maior é aberto |

Cada entrada de `paths` também pode definir estas configurações, que decidem como o conteúdo se move.

| Configuração do caminho | Tipo             | Padrão      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`           | texto            | vazio       | Um avanço que o jogador precisa ter conquistado para usar este caminho. Sem ele, a barra de ação avisa e o item é mantido                                                                                                                                                                                                                                                                                     |
| `gate`                  | nome da passagem | vazio       | Uma [passagem](06-the-world-2.md#passagens) que precisa estar aberta para o jogador usar este caminho. Uma passagem fechada o recusa e mantém o item                                                                                                                                                                                                                                                          |
| `contents`              | texto            | `container` | O que o caminho move. `container` é a troca entre dois contêineres deste carregador; `slots` move os itens pelo inventário, então funciona com qualquer bloco de armazenamento de qualquer mod; `nbt` mantém intactos os dados salvos da entidade do bloco, para dois blocos que salvam do mesmo jeito. A regra de espaços de `toBlock` vale em `container` e em `slots`, a menos que `fewerSlots` seja `fit` |
| `linked`                | texto            | `refuse`    | Em um caminho `slots`, o que fazer com um baú duplo ou com qualquer bloco que divide seu armazenamento com outro. `refuse` o recusa; `half` melhora só o bloco clicado. Um caminho `nbt` sempre o recusa                                                                                                                                                                                                      |
| `fewerSlots`            | texto            | `refuse`    | Em um caminho `slots`, se um destino com menos espaços do que o bloco antigo mostra é aceito. `refuse` o recusa; `fit` acomoda os itens nos espaços que há e ainda recusa se nem todos couberem                                                                                                                                                                                                               |
| `strict`                | booleano         | `true`      | Em um caminho `slots`, `true` recusa o que não consegue mover com exatidão: um fluido, inclusive combustível que um bloco guarda só nos dados salvos, e um bloco cujos espaços mostram itens diferentes dos que ele salva. Com `false`, move o que os espaços mostram                                                                                                                                         |
| `state`                 | texto            | `carry`     | Em um caminho `slots` ou `nbt`, o estado do bloco novo. `carry` mantém a direção, o eixo, a rotação e o alagamento do antigo onde o novo os tem; `named` dá a ele o estado escrito em `toBlock`, onde um número depois do nome é o metadado, como em `mypack:iron_chest:2`. Um `toBlock` com número é sempre tomado como está escrito                                                                         |

**O que se mantém.** Cada item continua no mesmo número de espaço, junto com a direção, o nome personalizado e a trava. Um destino com mais colunas mostra os mesmos itens em outro arranjo, porque os espaços são contados da esquerda para a direita e de cima para baixo. Uma tabela de saque definida no destino é ignorada em um contêiner que já tem conteúdo.

**Segurando o item.** Segure o item na mão principal e clique com o botão direito no contêiner. Um item na mão secundária só funciona ao agachar com a mão principal vazia.

**Melhorando um contêiner carregado.** `fromItem` e `toItem` criam um caminho para um item contêiner carregado em vez de um bloco colocado, escritos como nome de item e um meta opcional, por exemplo `mypack:backpack:1`. Segure a melhoria na mão principal e o item contêiner na outra mão, ou use-o em um slot do Baubles, e clique com o botão direito. Mire longe de qualquer bloco de contêiner, que fica com o clique para si. Enquanto a melhoria está em recarga, o contêiner da outra mão abre no lugar. O item muda no lugar e mantém seu conteúdo, nome e encantamentos. Ela se recusa quando o alvo tem menos slots ou quando o contêiner está aberto. Um caminho define `fromBlock` e `toBlock`, ou `fromItem` e `toItem`.

Uma mesa de criação pode fazer a mesma melhoria sem código: uma receita com forma do contêiner antigo e o kit dá o novo, e uma transferência nessa receita mantém no resultado os dados da pilha antiga, incluindo o conteúdo:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Quando ele recusa.** O item é mantido e a barra de ação diz o motivo: contêiner errado, destino menor, outra pessoa com ele aberto, saque ainda não sorteado ou terreno que o jogador não pode alterar. Os baús vanilla e o armazenamento de outros mods abrem normalmente.

**Outros armazenamentos.** Um caminho `slots` tira os itens pelo inventário e os coloca no bloco novo, então o bloco antigo pode ser um baú vanilla, um barril ou o armazenamento de outro mod, e o novo também. Um caminho `nbt` leva os dados salvos como estão. Isso só é seguro entre dois blocos que salvam do mesmo jeito, por isso a melhoria testa o bloco novo antes e recusa se ele não guardaria o que recebe. As chaves que não têm efeito em um caminho são citadas no registro: `linked`, `fewerSlots`, `strict` e `state` em um caminho `container`, `linked` e `fewerSlots` em um caminho `nbt`.

**O que o jogador vê.** Uma recusa aparece na barra de ação e o item é mantido: "Alguém está com esse contêiner aberto", "Dois blocos compartilham este armazenamento" para um baú duplo sem `linked: half`, e "Há algo lá dentro que não pode ser movido". A última vale para um caminho estrito que encontra um fluido, para um bloco cujo conteúdo não pode ser todo retirado ou devolvido e para um destino que não consegue guardar o que havia dentro. Um contêiner cujo saque ainda não foi sorteado é recusado em qualquer caminho, a menos que `unopenedLoot` seja `carry`. Levar junto uma tabela pendente exige um destino que também guarde uma tabela de saque e, em um caminho `slots`, um bloco que ainda não tenha itens.

**O que o registro diz.** Quando os itens carregam, o registro cita um caminho que nunca pode funcionar: um `fromBlock` ou `toBlock` que não é um contêiner (em um caminho `container`), um bloco que se transforma nele mesmo, um `toBlock` com menos espaços (entre os contêineres deste carregador), um bloco que não guarda nada, um bloco que são dois blocos e por isso nunca funciona, e um bloco desconhecido, que faz a entrada ser ignorada. Um caminho sem `fromBlock` ou sem `toBlock` é ignorado.

## Sinos

*blocos*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

E o seu blockstate, `assets/mypack/blockstates/village_bell.json`:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Configuração    | Tipo        | Padrão                       | O que faz                                                                                                                                                                                     |
| --------------- | ----------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano    | `true`                       | `true` desenha a parte oscilante a partir de um arquivo de modelo próprio e a balança quando o sino toca. `false` desenha o sino inteiro a partir dos modelos do blockstate, sem nada animado |
| `sound`         | nome de som | `minecraft:block.note.bell`  | Tocado quando o sino toca. Vazio toca em silêncio                                                                                                                                             |
| `resonateSound` | nome de som | `minecraft:block.note.chime` | Tocado quando o sino ressoa porque há invasores por perto. Vazio ressoa em silêncio                                                                                                           |

**Ele pende como o sino do próprio jogo a partir da 1.14.** Colocado sobre um bloco, fica de pé no chão, virado para o lado em que você olha; sob um bloco, pende do teto; contra uma parede, pende dessa parede, e entre duas paredes quando o lado oposto também é sólido. Ele cai quando o que o sustenta desaparece, e um sino entre duas paredes vira um sino de parede única quando uma delas some. Sua caixa de colisão segue a do vanilla para cada um dos quatro casos, então `bounds` não é lido.

**O que o faz tocar.** Usar o lado do corpo, abaixo da viga: em um sino de chão, nas duas faces que a viga atravessa; em um sino de parede, nas duas faces ao lado da parede; em um sino de teto, em qualquer lado. O topo, a base e qualquer coisa acima do corpo não fazem nada. Um sinal de redstone o faz tocar uma vez ao ser ligado, e uma flecha, uma bola de neve ou qualquer outro projétil o faz tocar ao atingir um lado que uma mão alcançaria. O corpo balança para longe do lado em que foi atingido por dois segundos e meio; a redstone o balança no sentido para o qual o sino está virado.

**O que um toque faz.** Aldeões a até 32 blocos o ouvem e entram em casa por quinze segundos, indo até a porta mais próxima que a vila deles conhece. Quando um invasor está a até 32 blocos, o sino ressoa um quarto de segundo após o toque, e dois segundos depois todo invasor a até 48 blocos brilha por três segundos, com partículas coloridas ao lado do sino, no lado em que cada um está. Um invasor é qualquer coisa enviada por uma [invasão](08-game-modes.md#invasões), além dos illagers e bruxas do próprio jogo. Um sino deste tipo é um sino de vila para toda invasão: ele toca a cada onda que chega sem precisar ser citado no `bell` da invasão.

**Os modelos.** Um sino não tem a propriedade `blocks`, então seu blockstate é indexado por `facing` e `attachment`. Com `swing` como `true`, esses modelos desenham apenas a estrutura, e a parte que balança é mais uma entrada chamada `body`, modelada no espaço do bloco onde ela repousa; ela se inclina em torno do ponto meio bloco para dentro e três quartos de bloco para cima, como a do vanilla. A entrada `inventory` é o item, estrutura e corpo juntos. Com `swing` em `false`, não há entrada `body`, e os quatro modelos de estrutura desenham o sino também.

**O balanço é desenhado pelo cliente.** Um toque chega aos jogadores como um evento de bloco, então um servidor dedicado balança o sino para todos que têm este mod, e um jogador sem ele apenas ouve o sino. Sons, ressonância e brilho acontecem todos no servidor.

## Rotas

*blocos*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Portão Norte", "Moinho Velho", "Vale das Samambaias"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Configuração       | Tipo                     | Padrão                            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | ------------------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | nome de som              | `minecraft:block.beacon.activate` | Toca junto da rota quando um jogador a adiciona à sua lista. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `travelSound`      | nome de som              | `minecraft:block.portal.travel`   | Toca nas duas pontas quando um jogador viaja. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `names`            | lista de textos          | vazio                             | Nomes das rotas colocadas. Cada uma pega um nome da lista conforme sua posição, sempre o mesmo, a menos que tenha sido nomeada de outro jeito. Com uma lista de um nome, todas o recebem                                                                                                                                                                                                                                                                                                                                       |
| `allow`            | lista de ids de dimensão | vazio                             | As únicas dimensões em que esta rota funciona e cujas rotas ela lista. Vazio permite todas as dimensões                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `deny`             | lista de ids de dimensão | vazio                             | Dimensões em que esta rota não funciona e cujas rotas ela não lista. Vence `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `crossDimension`   | verdadeiro ou falso      | `true`                            | `true`: o menu lista rotas em todas as dimensões. `false`: o menu lista apenas as rotas da mesma dimensão                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `gate`             | nome de passagem         | vazio                             | Uma [passagem](06-the-world-2.md#passagens) que o jogador precisa ter aberto para ativar esta rota, abrir o menu dela e viajar até ela. Sem ela, a parada aparece bloqueada. Indique a mesma passagem em todas as rotas de uma rede para bloquear a rede inteira. Vazio não exige nenhuma                                                                                                                                                                                                                                      |
| `network`          | texto                    | vazio                             | O grupo a que esta rota pertence. Uma rota só lista e só viaja para rotas da própria rede, e o menu omite as demais. Vazio é a rede padrão compartilhada                                                                                                                                                                                                                                                                                                                                                                       |
| `global`           | verdadeiro/falso/texto   | `false`                           | Com `true`, todo jogador vê esta rota no menu sem ativá-la. Com `"toggle"`, ela mantém o próprio `scope`, e quem a colocou ou um operador pode trocá-la para global e de volta pelo menu, veja Trocando o escopo. Caso contrário, o jogador vê só as que ativou                                                                                                                                                                                                                                                                |
| `scope`            | texto                    | `player`                          | Quem compartilha as paradas: `player` guarda uma lista por jogador, `team` compartilha o que um membro ativa com a equipe toda (uma equipe é um lado da pasta `<namespace>/teams` do pacote; os jogadores entram nele se constarem em seu `players`, com `/rdpl team join <nome>` a menos que o lado defina `joinable` como false, com `/rdpl team join` sozinho no menor lado com `balance`, ou pelo sorteio de `picks`, veja [Equipes](08-game-modes.md#quem-entra)), `global` como acima. Sem equipe vale uma lista pessoal |
| `tall`             | verdadeiro ou falso      | `false`                           | `true`: com dois blocos de altura, como uma porta. `false`: com um bloco de altura. Veja [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                                                                                                           |
| `facing`           | verdadeiro ou falso      | `false`                           | `true`: fica voltada para o jogador que a coloca, e os viajantes chegam por esse lado. `false`: não é virada para quem a coloca, e os viajantes não chegam por um lado que ela encara. Veja [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                        |
| `activateParticle` | nome de partícula        | vazio                             | Partículas mostradas na rota quando um jogador a adiciona à lista, como `minecraft:portal`. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                           |
| `travelParticle`   | nome de partícula        | vazio                             | Partículas mostradas onde o jogador sai e onde chega. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `carry`            | objeto                   | nenhum                            | O que acompanha o jogador. Veja [Levar junto](#levar-junto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `cost`             | objeto                   | grátis                            | Quanto custa uma viagem, veja as tabelas abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `menu`             | objeto                   | veja [Menu](#menu)                | A ordem inicial do menu de viagem e os ícones dos seus botões, veja a tabela do menu abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                    |

### Custos

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

O objeto `cost` tem uma entrada para cada tipo de preço, todas opcionais. Se todas faltarem, a viagem é grátis.

| Parte      | Cobra                                                    | Quando falta ao jogador                |
| ---------- | -------------------------------------------------------- | -------------------------------------- |
| `xp`       | Níveis de experiência, ou pontos com `points`            | A viagem é recusada                    |
| `item`     | Itens indicados por `id`, do inventário principal        | A viagem é recusada                    |
| `health`   | Meios corações, sem nunca deixar o jogador abaixo de um  | Cobra o que sobrar, nunca recusa       |
| `hunger`   | Pontos de fome                                           | Cobra o que sobrar, nunca recusa       |
| `cooldown` | Um número simples de segundos entre viagens, por jogador | A viagem é recusada até o tempo passar |

| Chave       | Tipo                | Padrão      | O que faz                                                                                                                                                     |
| ----------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | número inteiro      | `0`         | Preço fixo de cada viagem                                                                                                                                     |
| `perBlocks` | número inteiro      | `0`         | Soma um para cada `perBlocks` blocos de distância iniciados. `0` não soma nada. Em viagens entre dimensões, a distância conta como `0`                        |
| `dimension` | número inteiro      | `0`         | Somado quando a viagem cruza dimensões                                                                                                                        |
| `max`       | número inteiro      | `0`         | Preço máximo desta parte. `0` significa sem limite                                                                                                            |
| `points`    | verdadeiro ou falso | `false`     | Só em `xp`. `true`: o preço é em pontos de experiência. `false`: o preço é em níveis                                                                          |
| `id`        | nome de item        | vazio       | Só em `item`. Nome de registro do item usado no pagamento                                                                                                     |
| `from`      | texto               | `inventory` | Apenas `item`. `inventory` tira do inventário principal. `ender` também tira do baú do ender do jogador e dos blocos de armazenamento do ender que ele possui |

**Espera.** A espera começa quando o jogador chega. Ela é salva no jogador como o momento do jogo em que a próxima viagem é permitida, então sobrevive a uma reinicialização, e a dica de cada parada mostra os segundos que faltam. `/rdplserver portway cooldown` a define ou a apaga.

### Usar uma rota

**Uso.** Clicar com o botão direito em uma rota adiciona a parada (dimensão e posição) à lista própria daquele jogador, salva no jogador. Uma parada já conhecida avisa que já está na lista. Depois o menu de viagem se abre. O jogador que não abriu o `gate` da rota, ou que está em uma dimensão que a rota exclui, é avisado e o menu fica fechado.

**Trocando o escopo.** Em uma rota com `"global": "toggle"`, o botão de escopo na parte de baixo do menu troca só aquela rota entre o próprio `scope` (`player` ou `team`) e global. Só o jogador que a colocou e os operadores veem o botão; uma rota que nenhum jogador colocou, como uma gerada pelo mundo, por um template de estrutura ou por `/setblock`, responde apenas aos operadores. O servidor confere cada clique. A troca é gratuita e não tem tempo de espera. As listas guardam o que já aprenderam e não são copiadas nem apagadas, e voltar ao escopo original tira a rota da lista global. Os limites `allow`, `deny` e `crossDimension`, a `network`, a passagem e o custo continuam valendo para a parada como antes. A escolha é salva na entidade de bloco da rota e não vem no item que ela deixa cair. `"toggle"` é ignorado com um aviso em um item de rota e em uma rota cujo `scope` já é `global`.

### Nomes das paradas

**Nomes.** Uma rota mostra o primeiro destes que tiver: um nome próprio, um nome de `names` ou sua dimensão e posição. Ela tem nome próprio quando o item foi renomeado numa bigorna antes de ser colocado, ou quando um template de estrutura ou `/setblock` dá à sua entidade de bloco o texto `Name`. Um nome tirado de `names` nunca é salvo, então editar a lista renomeia as rotas já colocadas. Não existe tela para renomear.

**Marcadores e gêmeas.** Um nome de `names` pode conter `{biome}`, que vira o nome do bioma em que a rota está, como `Dark Forest`. Quando duas paradas no menu de um jogador têm o mesmo nome, cada uma mostra a própria posição depois dele, como em `Portão Norte (12, 64, -30)`, e também a dimensão se estiverem em dimensões diferentes.

### Menu

**O menu.** Lista as paradas próprias do jogador, as globais e as da equipe numa só lista, na ordem que ele escolheu com o botão de ordenação: a mais próxima (primeiro as da dimensão atual, da mais próxima para a mais distante, depois as das outras dimensões por id), de A a Z pelo nome (as sem nome por último, pela posição) ou a mais recente encontrada (as encontradas antes desta versão por último). As paradas que `allow`, `deny` ou `crossDimension` excluem ficam de fora, e as de outra `network` também. Uma parada cujo `gate`, ou cuja dimensão, é fechado por uma [passagem](06-the-world-2.md#passagens) que o jogador não abriu, aparece como uma barreira marcada como bloqueada, e escolhê-la mostra a recusa. A dica de cada parada informa quanto a viagem custaria a esse jogador e os segundos de espera que faltam.

**Páginas e esquecer.** Cada página mostra 45 paradas. A linha de baixo tem a seta da página anterior, o botão de ordenação, o número da página, a seta da próxima página e, em uma rota com `"global": "toggle"`, o botão de escopo, nas colunas que `slots` lhes dá. Clicar no botão de ordenação passa para a ordem seguinte; a dica mostra a ordem atual e a que um clique escolhe. A escolha do jogador é salva no próprio jogador e se mantém ao entrar de novo, ao morrer e ao mudar de dimensão; enquanto ele não escolher, vale o `order` do menu. Clicar com Shift em uma parada própria do jogador faz com que ele a esqueça. As paradas globais e a rota em que o jogador está ignoram isso. Não há limite de paradas; o menu acrescenta páginas conforme a necessidade.

**Pesquisa.** A caixa no canto superior direito do menu filtra a lista conforme o jogador digita, pelo nome da parada ou, em uma parada sem nome, pela dimensão e posição, sem diferenciar maiúsculas de minúsculas. Uma caixa vazia mostra todas as paradas. Uma nova pesquisa volta à primeira página e mantém a ordem escolhida. Clicar com o botão direito na caixa a apaga. A pesquisa não é salva.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Chave    | Tipo         | Padrão                | O que faz                                                                                                                                   |
| -------- | ------------ | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | texto        | `nearest`             | Ordem que o jogador vê até escolher uma: `nearest`, `name` ou `newest`                                                                      |
| previous | nome de item | `minecraft:arrow`     | Ícone do botão da página anterior                                                                                                           |
| next     | nome de item | `minecraft:arrow`     | Ícone do botão da próxima página                                                                                                            |
| page     | nome de item | `minecraft:paper`     | Ícone do número da página                                                                                                                   |
| sort     | nome de item | `minecraft:compass`   | Ícone do botão de ordenação                                                                                                                 |
| locked   | nome de item | `minecraft:barrier`   | Ícone de uma parada que o jogador não desbloqueou                                                                                           |
| scope    | nome de item | `minecraft:ender_eye` | Ícone do botão de escopo, mostrado só em uma rota com `"global": "toggle"`                                                                  |
| slots    | objeto       | veja abaixo           | Coluna da linha de baixo, de 0 a 8, de cada botão, pelas chaves `previous`, `sort`, `page`, `next` e `scope`. Os padrões são 0, 2, 4, 8 e 6 |

Qualquer item funciona, inclusive os do próprio pacote. Um id que não é um item é registrado uma vez e o padrão é mostrado. O menu os recebe da rota ou do item de viagem que o abriu.

**Slots.** Cada botão mantém a sua coluna em todas as páginas, e um que não pode ser usado no momento, como a seta da página anterior na primeira página, deixa a coluna vazia. Uma coluna que não seja um número inteiro de 0 a 8 é registrada e o padrão do botão é usado. Os botões ocupam as colunas na ordem previous, sort, page, next, scope. Quando a coluna de um botão já está ocupada, ele vai para a coluna padrão dele se ela estiver livre; senão, para a primeira coluna livre da esquerda, e a mudança é registrada. O botão de escopo só conta em uma rota com `"global": "toggle"`.

**A viagem.** Escolher uma parada teleporta o jogador para um espaço livre de dois blocos de altura ao lado da rota de destino: primeiro pelo lado para o qual ela está voltada, se tiver `facing`, depois pelos outros lados, depois em cima (dois blocos acima se for `tall`) e, por fim, no ponto livre mais próximo. Quem está montado desmonta, e o jogador chega sem distância de queda nem impulso. O som de viagem e `travelParticle` tocam e aparecem nas duas pontas. O preço é conferido antes da viagem e só é cobrado depois que o jogador chega. Jogadores no modo criativo ou espectador não pagam nada e não esperam nada. Se o bloco de destino não existe mais, deixou de ser uma rota ou a dimensão dele deixou de existir, a parada é removida da lista e o jogador é avisado.

**Em estruturas.** Uma rota tem uma entidade de bloco que guarda o nome dela e, numa rota `"toggle"`, o escopo trocado (`Global`) e quem a colocou (`Placer`), então uma salva dentro de um template de estrutura `.nbt` (mapas de estrutura, peças de vila, estruturas colocadas) funciona igual a uma que um jogador coloca. Uma rota colocada a partir de um template mantém o escopo salvo, mas não quem a colocou, então só os operadores podem trocá-la. Uma rota global entra na lista compartilhada quando é carregada ou ativada e sai dela quando é quebrada.

### Levar junto

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Chave            | Tipo                | Padrão  | O que faz                                                                                                                                         |
| ---------------- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | verdadeiro ou falso | `false` | `true`: a montaria que o jogador controla vai junto, e o jogador é posto de volta nela. `false`: a montaria fica para trás                        |
| `leashed`        | verdadeiro ou falso | `false` | `true`: as criaturas a até 10 blocos presas ao jogador por uma corda vão junto e são presas de novo. `false`: as criaturas presas ficam para trás |
| `pets`           | verdadeiro ou falso | `false` | `true`: os animais domesticados do jogador que não estão sentados nem presos vão junto. `false`: os animais ficam para trás                       |
| `crossDimension` | verdadeiro ou falso | `true`  | `true`: o que é levado segue o jogador para outra dimensão. `false`: nada é levado entre dimensões                                                |

Toda viagem faz o jogador desmontar, e qualquer outra coisa que o esteja montando fica para trás.

### Altura e orientação

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` deixa a rota com dois blocos de altura, como uma porta. Para colocá-la é preciso ter espaço em cima, ela coloca as duas metades, e quebrar qualquer uma remove as duas e solta uma única rota. A parada é a metade de baixo, e usar a de cima equivale a usar a de baixo. `facing` a vira para o jogador que a coloca, a gira e a espelha com um template de estrutura e faz os viajantes chegarem pelo lado para o qual ela está voltada, olhando na mesma direção.

O bloco guarda a orientação e a metade nos metadados, então com qualquer uma das duas ele usa uma única variante, e as outras de `variants` são ignoradas. Seu blockstate é indexado por `blocks` como de costume, mais `facing` (`north`, `east`, `south`, `west`) onde ela tem orientação e `half` (`lower`, `upper`) onde é alta. Um template de estrutura guarda as duas metades de uma rota alta, como faz com uma porta. Um pacote que traz o próprio blockstate para uma rota alta também precisa de uma variante `inventory` nele para o item, já que o item usa essa variante e o RDPL não deriva nenhum modelo de item do blockstate de um pacote.

### Itens de viagem

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Chave     | Tipo                | Padrão  | O que faz                                                                                               |
| --------- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------- |
| `consume` | verdadeiro ou falso | `false` | `true`: um item é gasto depois que o jogador chega. O modo criativo o mantém. `false`: o item é mantido |
| `bind`    | verdadeiro ou falso | `false` | `true`: o item fica ligado a uma só rota em vez de abrir o menu. `false`: o item abre o menu            |

O objeto `portway` também aceita as chaves de uma rota em bloco que valem para uma viagem: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` e `travelParticle`. Sem `bind`, usar o item abre o menu com todas as paradas da rede dele. Não há rota onde ficar, então nada aparece como aqui, e as distâncias contam a partir do jogador. O menu se fecha se o item sair dessa mão. Com `bind`, usar o item agachado em uma rota da rede dele que o jogador conhece, ou em uma global, e cuja `gate` ele abriu, liga o item a ela, e a dica mostra o nome. Usar o item no ar então viaja até a rota ligada com todas as verificações que o menu faz. Um item sem ligação avisa isso. Se a rota ligada sumiu, a ligação é desfeita e a parada é esquecida.

## Modelos, blockstates e texturas

*blocos e itens*

Definir um bloco ou item o registra. Sua *aparência* continua sendo um conjunto comum de arquivos de assets, nas mesmas pastas e no mesmo formato que o Minecraft já usa, sob o seu próprio namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Nomeando as variantes

*modelos, blockstates e texturas*

Todo bloco com mais de uma variante ganha uma propriedade chamada `blocks`, e seus valores são os nomes das variantes da definição. Então um arquivo de bloco que registra `ruby_ore` e `deep_ruby_ore` precisa de um blockstate com essas duas variantes:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Um bloco com uma única variante também mantém a propriedade `blocks`, então sua chave continua sendo `blocks=<nome>`, mas apenas nos tipos que têm essa propriedade. Doze tipos gastam todos os seus metadados com a forma, têm uma variante e não carregam a propriedade `blocks`, então são indexados somente pelas próprias propriedades. [Blockstates por tipo](#blockstates-por-tipo) diz qual é qual.

Quando o bloco tem propriedades próprias, elas são unidas por vírgulas na ordem em que o estado as lista: `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Um bloco de escada não tem a propriedade `blocks`, então é indexado por `facing=east,half=bottom,shape=straight` e nada mais. Duas propriedades ficam de fora de propósito: a propriedade de variante própria de um muro e o `check_decay` e `decayable` de um bloco de folhas, então as folhas precisam apenas de `blocks=ruby_leaves`. Um estandarte não tem propriedade de variante alguma e é indexado por `rotation=0` até `15` quando em pé, ou por `facing=north` em uma parede, o que [Estandartes](#estandartes) explica.

### Blockstates por tipo

*modelos, blockstates e texturas*

Duas coisas decidem o que um arquivo de blockstate precisa conter: se o tipo carrega a propriedade `blocks` e quais propriedades próprias ele tem.

| Tipo                      | Registra                                         | Propriedades do blockstate                                                                                                          | Variantes |
| ------------------------- | ------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------- | --------- |
| `basic`, `ore`, `falling` | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `container`               | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `flower`                  | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `portal`                  | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `portway`                 | um bloco                                         | `blocks`, mais `facing` se o bloco define `facing`, e `half` (`lower`, `upper`) se define `tall`                                    | 1         |
| `fence`, `pane`           | um bloco                                         | `blocks`, `north`, `east`, `south`, `west`                                                                                          | 16        |
| `wall`                    | um bloco                                         | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                    | 16        |
| `slab`                    | dois, `<nome>` e `<nome>_double`                 | a meia laje `blocks` e `half`; a dupla apenas `blocks`                                                                              | 8         |
| `log`, `pillar`           | um bloco                                         | `blocks`, `axis`, que é `x`, `y`, `z` ou `none`                                                                                     | 4         |
| `carpet`                  | um bloco                                         | `blocks`; o modelo é o `block/carpet` do vanilla, com a textura chamada `wool`                                                      | 16        |
| `leaves`                  | um bloco                                         | `blocks`                                                                                                                            | 4         |
| `stairs`                  | um bloco                                         | `facing`, `half`, `shape`                                                                                                           | 1         |
| `door`                    | um bloco                                         | `facing`, `half`, `hinge`, `open`                                                                                                   | 1         |
| `trapdoor`                | um bloco                                         | `facing`, `half`, `open`                                                                                                            | 1         |
| `fence_gate`              | um bloco                                         | `facing`, `in_wall`, `open`                                                                                                         | 1         |
| `banner`                  | dois, `<nome>` e `<nome>_wall`                   | `rotation` em pé, de `0` a `15`; o de parede `facing`                                                                               | 1         |
| `ladder`, `torch`         | um bloco                                         | `facing`, e a tocha acrescenta `up` às quatro paredes                                                                               | 1         |
| `bell`                    | um bloco                                         | `facing` e `attachment`, que é `floor`, `ceiling`, `single_wall` ou `double_wall`, mais uma entrada `body` para a parte que balança | 1         |
| `crop`                    | um bloco                                         | `age`, sempre de `0` a `7`, independentemente do `maxAge`                                                                           | 1         |
| `crop` com `tall`         | `<name>` e `<name>_part1` até `_part<parts - 1>` | `age`, sempre de `0` a `7`, em todos os blocos                                                                                      | 1         |
| `flower` com `tall`       | `<name>` e `<name>_part1` até `_part<parts - 1>` | `blocks` em todos os blocos                                                                                                         | 16        |
| `cane`                    | um bloco                                         | `age`, de `0` a `15`                                                                                                                | 1         |
| `sapling`                 | um bloco                                         | `stage`, de `0` até um a menos que `stages`                                                                                         | 1         |
| `vine`                    | um bloco                                         | `up`, `north`, `east`, `south`, `west`, e somente multipart                                                                         | 1         |

Quatro propriedades são descartadas para você, então escreva as chaves sem elas: `powered` em portas e portões, `variant` em muros, e `check_decay` e `decayable` em folhas.

Uma plantação mantém os oito valores de `age` do vanilla, qualquer que seja o `maxAge`, já que `maxAge` apenas decide até onde ela cresce; por isso seu blockstate sempre escreve de `age=0` a `age=7`. Os blocos de parte de uma plantação alta seguem a mesma regra: cada `<name>_part1`, `<name>_part2` e assim por diante tem um blockstate próprio, com `age=0` a `age=7`, e modelos chamados `<name>_part<n>_stage<age>`. Veja [Plantas altas](#plantas-altas).

Dois tipos registram um segundo bloco. O `<nome>_double` de uma laje precisa de um blockstate próprio, indexado por `blocks` sem `half`, e nunca ganha um item próprio. O `<nome>_wall` de um estandarte está explicado em [Estandartes](#estandartes).

**Vine é o único tipo que não pode usar o formato Forge**, já que `forge_marker` não suporta multipart; por isso seu blockstate é uma lista `multipart` vanilla simples, com a textura embutida no modelo.

**O formato Forge é mais curto, e é o que o pacote de exemplo usa.** Um blockstate vanilla escreve cada combinação como uma chave própria, o que para escadas dá quarenta. Com `"forge_marker": 1` o arquivo lista cada propriedade uma vez e o jogo as combina, então os mesmos quarenta estados viram onze entradas:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` é mesclado em cada entrada, um nome de modelo simples como `stairs` significa `minecraft:block/stairs`, e `inventory` é o modelo que o item na sua mão usa. Os três modelos pai de escadas, `stairs`, `inner_stairs` e `outer_stairs`, aceitam as texturas `bottom`, `top` e `side`.

**Os tipos conectáveis acrescentam um submodelo por lado.** Uma cerca, painel ou muro tem um booleano por direção, e um `true` cola outro modelo ao poste em vez de substituí-lo:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

Os modelos pai são `fence_post` e `fence_side` com uma `texture`; `wall_post` e `wall_side` com uma `wall`, mais `block` para o caso sem poste; e `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` e `pane_noside_alt` com uma `pane` e uma `edge`. Todos eles querem `"uvlock": true`.

Os demais aceitam um único modelo pai. `cube_all` aceita um `all` e é o que um bloco `basic`, `ore`, `falling` ou `leaves` quer. `cube_column` aceita um `end` e um `side`, o que serve a um `log`, girado por `axis`. `cross` aceita um `cross` e é o que um `flower`, `cane` ou `sapling` quer; uma `crop` usa seus próprios modelos por estágio. Uma laje precisa de dois modelos próprios, uma metade inferior e uma superior, já que é desenhada como uma forma e não como um cubo.

**O pacote de exemplo é a referência prática.** O [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) traz uma definição, um blockstate e modelos para cada tipo da tabela acima, nos formatos vanilla e Forge, então uma forma que não é óbvia é mais rápida de copiar do que de descobrir.

### Modelos de itens

*modelos, blockstates e texturas*

Por padrão o item usa o que o blockstate der para aquela variante, então nada mais é necessário. Definir `"itemModel": "item"` no bloco faz com que ele procure um arquivo próprio, em `models/item/<bloco>/<variante>.json`.

Os itens sempre funcionam desse segundo jeito, porque todo item de pacote tem subtipos:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

O caminho é o nome de registro do item, seguido do nome da variante.

Fluidos não precisam de modelo algum; um é gerado a partir das texturas `still` e `flow`.

### Portas, alçapões e portões de cerca

*modelos, blockstates e texturas*

Os três gastam todos os seus metadados com a forma que assumem, então cada um é uma única variante, e cada um tem algumas coisas que vale saber antes de escrever os arquivos.

**Eles não carregam a propriedade `blocks`**, então seus blockstates são indexados apenas pela forma: `facing=east,half=lower,hinge=left,open=false` para uma porta, `facing=north,half=bottom,open=false` para um alçapão, `facing=south,in_wall=false,open=false` para um portão. São 32 chaves, 16 e 16.

**`powered` fica de fora de portas e portões.** Ambos realmente a têm, e ambos dobrariam seus blockstates por um eixo que não muda nada visível. Ela é descartada para você, exatamente como o jogo a descarta de suas próprias portas e portões, então escreva as chaves sem ela. Alçapões nunca a tiveram.

**Aponte os modelos para os modelos pai que aceitam texturas**, não para os vanilla já prontos:

| Tipo         | Modelos pai                                                                                          |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Uma porta aceita duas texturas, `bottom` e `top`; os outros dois aceitam uma, `texture`. Os dois modelos de topo da porta recorrem a `bottom` para revestir a borda superior, então declare as duas nos quatro arquivos mesmo que os de topo pareçam precisar de só uma. As variantes de portão querem `"uvlock": true`, como as do próprio jogo.

**Suas texturas usam cada pixel, e é esta que pega as pessoas de surpresa.** As faces largas de uma porta são mapeadas como `[0, 0, 16, 16]`, a imagem inteira, e suas bordas estreitas, o topo e a base saem do mesmo quadrado: colunas 0 a 3 para os lados, 13 a 16 para o topo e a base. Um alçapão é igual, com as faces planas ocupando a imagem inteira e as quatro bordas tiradas das linhas 13 a 16.

Portanto, não deixe margem vazia. Se você limpar algumas colunas em uma borda, achando que a forma é mais estreita que o arquivo, abre uma fenda de lado a lado no meio da face e perde por completo o topo e a base. Desenhe a moldura ou os montantes nesses pixels de borda, e eles aparecem como acabamento nas bordas do próprio bloco.

**Seus itens variam conforme o tipo.** O de uma porta é um sprite plano, `item/generated` sobre o seu próprio `textures/items/<nome>.png`, já que uma porta na mão é desenhada como uma imagem e não como uma forma. Os de um alçapão e de um portão herdam um modelo de bloco, a metade inferior e o portão fechado, que é o que o jogo faz com os seus.

Os três aceitam o `material` que você der. Um portão é construído sobre um bloco que se fixa em madeira, então este mod restaura o material para o seu ao registrá-lo, e um portão de pedra é minerado com uma picareta como a pedra que diz ser.

### Estandartes

*modelos, blockstates e texturas*

Um estandarte é o único tipo em que a forma do bloco e a forma do modelo se separam, então vale detalhá-lo por inteiro.

**Ele registra dois blocos.** Uma definição dá o estandarte em pé com o seu nome e um segundo bloco chamado `<nome>_wall` para o pendurado. Ambos precisam de um blockstate; só o de pé ganha um item, e esse item decide qual dos dois coloca: em pé quando você clica no topo de um bloco e de parede quando clica em um lado. Você nunca coloca o bloco de parede diretamente e ele não precisa de um item próprio.

**O de pé precisa de um blockstate Forge.** Sua propriedade é `rotation`, indo de `0` a `15`, porque um estandarte gira em dezesseis avos e não em quartos. Um blockstate vanilla não consegue expressar isso: seu `y` passa por `ModelRotation`, que só aceita 0, 90, 180 e 270 e lança erro com qualquer outro valor. O formato do Forge aceita qualquer ângulo, então as dezesseis entradas são escritas como uma transformação:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

…e assim por diante até `15`, cada uma `-22.5` graus além da anterior. O sinal combina com os estandartes do próprio jogo, que giram por menos a rotação. Construa o modelo voltado para o sul, já que é para onde fica apontando um estandarte colocado por um jogador olhando para o sul. O bloco de parede é um blockstate vanilla comum, com as quatro entradas `facing` de sempre em 0, 90, 180 e 270, já que não há nada fracionário nele.

**Um pacote portado da linha moderna recebe estes itens gerados para ele.** Quando um estandarte da linha moderna não tem blockstate de 1.12.2, o port gera o blockstate em pé com as dezesseis entradas `rotation` mostradas acima, um blockstate `<name>_wall` com as quatro entradas `facing` e um modelo de item plano a partir da textura do estandarte, e anota isso no log do port. Um blockstate que você envia por conta própria é mantido como está.

**O modelo tem quase dois blocos de altura.** Um estandarte ocupa um bloco para colocação e colisão, mas é desenhado muito além dele, e um modelo que termina no topo do próprio bloco parece atrofiado. As proporções do vanilla, em dezesseis avos de bloco, merecem ser copiadas exatamente:

| Parte             | De     | Até     |
| ----------------- | ------ | ------- |
| Poste             | `0`    | `28`    |
| Travessa          | `28`   | `29.33` |
| Tecido            | `2.67` | `29.33` |
| Largura do tecido | `1.33` | `14.67` |
| Tecido de parede  | `-13`  | `13.67` |

Assim, um estandarte em pé chega a `29.33`, quase dois blocos, e um estandarte de parede pende 13/16 de bloco *abaixo* do bloco que o sustenta. Os elementos do modelo podem ir de `-16` a `32`, então ambos cabem. A forma de parede não tem poste nem travessa, apenas tecido.

**O tecido tem o dobro da altura da largura, e a sua textura também precisa ter.** Essa face mede `13.33` por `26.67`. Mapeie uma textura quadrada nela e o desenho é espremido à metade da altura. As texturas de bloco não podem ter o dobro da altura da largura, já que qualquer coisa não quadrada é lida como animação, então a saída é uma folha quadrada maior com o tecido em parte dela: um arquivo de 32×32 com o tecido numa região de 16×32, endereçada como `"uv": [0, 0, 8, 16]`, com as faixas do poste e da travessa no espaço ao lado. As coordenadas UV sempre vão de 0 a 16, qualquer que seja a resolução do arquivo, então os mesmos números funcionam em qualquer tamanho.

**Seu item quer um modelo próprio.** Um item que herda um modelo tão alto vai estourar o espaço do slot na escala de bloco habitual, então dê a `models/item/<nome>.json` um bloco `display` próprio, com a escala reduzida e o conjunto todo deslocado de volta para dentro do quadro.

**Não há cores nem padrões nele.** Um estandarte de pacote não tem entidade de bloco, então nada guarda a lista de camadas que os estandartes vanilla mantêm na sua. O desenho é a textura, do mesmo jeito que a aparência de uma porta é a sua textura, e uma definição é um estandarte. Tingi-lo ou empilhar padrões nele está fora do alcance de um pacote.

**Ele usa o `material` que você der.** O bloco em que é baseado se fixa em madeira, então este mod restaura o material para o seu ao registrá-lo, e um estandarte de pedra é minerado com uma picareta como a pedra que diz ser.

### Texturas escritas como mapas de pixels

*modelos, blockstates e texturas*

Uma textura pode ser um arquivo JSON em vez de um PNG. Coloque-o onde o PNG iria, com `.json` no fim do nome inteiro, de modo que `textures/blocks/panel.png.json` responde a todo pedido de `textures/blocks/panel.png`. Nada mais muda: os modelos apontam para `mypack:blocks/panel` como sempre, e o atlas, os mipmaps e um `.mcmeta` de animação funcionam, porque o que o jogo recebe continua sendo um PNG. Camadas comprimidas são mapas de pixels que o RDPL gera na memória a partir da textura base, e um PNG do pacote no caminho de textura da camada substitui o gerado.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Chave     | Obrigatória     | Valor                    | Padrão | O que faz                                                                     |
| --------- | --------------- | ------------------------ | ------ | ----------------------------------------------------------------------------- |
| `size`    | sim, ou herdada | `larguraxaltura`         |        | Quantos pixels de largura e de altura                                         |
| `rows`    | sim, ou herdada | lista de textos          |        | Um texto por fileira de pixels, um caractere por pixel, de cima para baixo    |
| `palette` | sim, ou herdada | objeto                   |        | Um caractere para uma cor, `#RRGGBB` ou `#AARRGGBB`                           |
| `extends` | não             | outro mapa de pixels     |        | O mapa a partir do qual este começa                                           |
| `tint`    | não             | objeto com `from` e `to` |        | Recolore tudo o que foi herdado ao longo de uma rampa entre duas cores        |
| `notes`   | não             | objeto                   |        | Um caractere para uma linha dizendo para que serve, herdada e nunca desenhada |

**Não há nome para declarar.** O caminho do próprio arquivo é o seu nome, exatamente como o de um PNG, então um mapa em `assets/mypack/textures/blocks/panel.png.json` é `mypack:blocks/panel` em um modelo, e um mapa em `assets/mypack/textures/items/gem.png.json` é `mypack:items/gem` em um modelo de item. Nada aponta para um mapa de pixels de forma especial; um bloco ou item cita sua textura como sempre fez e nunca fica sabendo qual dos dois recebeu. Isso também significa que as pastas de blocos e de itens continuam separadas, como para os PNGs: `textures/blocks/gem.png.json` e `textures/items/gem.png.json` são duas texturas diferentes e ficam em cache como dois arquivos diferentes.

**Qualquer tamanho que você quiser**, até 4096 por lado, e os dois lados não precisam coincidir. `16x16` é uma face de bloco comum, `16x32` é o tipo de faixa alta que a metade de uma porta ou uma animação pede. O tamanho é verificado e não adivinhado: dê uma fileira por linha de pixels e um caractere por pixel na largura, ou o mapa é recusado e o log informa a fileira e o que encontrou. Um caractere sem cor na paleta fica transparente, então `.` ou um espaço é um buraco.

**Os modelos são o objetivo.** `extends` cita outro mapa de pixels, como `namespace:caminho` ou um caminho simples no mesmo pacote, e o arquivo que o estende herda seu `size`, suas `rows` e sua `palette`. O que ele mesmo citar prevalece, e ele não precisa citar tudo, então uma variante inteira pode ser um punhado de cores:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Essa é uma segunda textura completa: a mesma forma em purpur, e se a forma for redesenhada no modelo, todas as variantes a acompanham. Uma variante pode, em vez disso, dar suas próprias `rows` e manter a paleta do modelo, que é o caminho inverso: as mesmas cores em outro padrão. A herança vai até oito níveis, um ciclo é detectado e reportado, e um mapa que cita um modelo que ninguém fornece é reportado em vez de desenhado em branco.

**Qual de duas texturas é o modelo** é decidido por qual delas tem mais distinções, não por qual foi desenhada primeiro. Uma variante dá uma cor a cada caractere, então todo pixel que o modelo chama pelo mesmo caractere sai da mesma cor na variante. Um minério desenhado sobre pedra, portanto, não pode herdar as `rows` da pedra: a pedra chama as posições das manchas de pedra comum, e nada que uma variante possa escrever divide um caractere em dois. Inverta e funciona. Deixe o minério ser o modelo, de modo que os tons da pedra e os do minério tenham cada um caracteres próprios, e um segundo minério custa quatro cores:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Uma variante que realmente queira um padrão diferente dá suas próprias `rows`, como acima, e então herda apenas a paleta. Isso vale a pena quando as cores são o essencial e a forma é incidental; quando a forma é o essencial, ponha a forma no modelo e deixe as variantes citarem cores.

**Um modelo não precisa ser uma textura.** Um mapa só é entregue ao jogo quando seu caminho termina em `.png`, então um modelo em `textures/blocks/ore_template.json` é invisível ao jogo e existe unicamente para ser estendido, enquanto um em `textures/blocks/ore_template.png.json` também responderia a pedidos de `ore_template.png`. Dê a uma forma compartilhada um nome sem o `.png` e nada poderá pedi-la por acidente.

**Um modelo pode ser uma imagem real em vez de um mapa.** Aponte `extends` para um PNG que qualquer pacote ou o próprio jogo forneça e a paleta muda de significado: as chaves passam a ser as cores que já estão nessa imagem, e os valores, as cores a pôr no lugar. Nada é traçado e nenhuma `rows` é escrita, então um pacote pode recolorir uma textura vanilla ou de mod onde ela está:

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Isso é um minério de rubi na própria pedra do vanilla: os quatro tons das manchas são trocados e todos os outros pixels ficam como estavam. Uma cor que a imagem não contém simplesmente nunca casa, e o tamanho vem da imagem a menos que você informe um, que então deve concordar.

`extends` dá preferência a um mapa de pixels: procura o mapa naquele caminho primeiro e só recorre à imagem quando nenhum pacote fornece um. Um nome que não é nenhum dos dois é reportado em vez de desenhado em branco. Construir sobre uma imagem é trabalho do lado do cliente, já que são os recursos do próprio jogo sendo lidos, então um servidor dedicado nunca o faz.

**Um modelo pode ser tingido em vez de repintado.** `tint` cita duas cores e recolore tudo o que o mapa herda ao longo da rampa entre elas. O brilho de cada cor herdada é o seu lugar nessa rampa: o preto cai em `from`, o branco cai em `to` e cada tom intermediário é misturado em proporção. A transparência não é tocada. Isso faz de um modelo em escala de cinza mais duas cores uma variante completa:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` pode ser omitido, caso em que é preto e o tint vira uma multiplicação comum, no mesmo formato de um `tintindex` na hora de renderizar. A diferença é que este é desenhado no PNG uma vez e fica em cache, então não custa nada por quadro e alcança uma textura que nada tinge, mas também não consegue seguir um bioma como `grass` ou `foliage` conseguem.

O modelo continua sendo um mapa comum: abra-o, olhe para ele, e ele é desenhado no cinza que é. Ambas as cores aceitam `#RRGGBB`, `#AARRGGBB` ou um `0x` na frente, e um valor que não seja nenhum deles deixa o mapa sem desenhar em vez de desenhá-lo na cor errada. Um tint é herdado como todo o resto e o primeiro da cadeia vence, então o tint próprio de uma variante prevalece sobre o do mapa que ela estende. Funciona também em um modelo de imagem, onde roda depois das trocas de cor da paleta.

**Um tint é uma rampa entre duas cores**, então só serve para uma textura cujos tons ficam sobre uma. Uma forma com duas regiões sem relação, a pedra de um minério contra as manchas, não é esse caso e pede que a paleta seja escrita por extenso.

**Saber o que os caracteres de um modelo significam** é a parte incômoda de estender um, e é para isso que serve o bloco `notes` acima: um caractere para uma linha curta, herdada do mesmo modo que a paleta e nunca desenhada. Descreva os caracteres de um modelo e quem o estender saberá quais substituir.

`/rdpl pixelmap <namespace:caminho>` então informa no que um mapa realmente resultou, o que é a forma confiável de escrever uma variante sem abrir todos os arquivos da cadeia:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Cada caractere é listado com sua cor, quantos pixels cobre, qual arquivo da cadeia o definiu e para que esse arquivo diz que ele serve. O caminho pode ser dado de forma curta, `mypack:blocks/panel`, ou por completo. Um caractere que mostra 0 pixels é um que a paleta cita e as fileiras nunca usam, o que geralmente é um erro de digitação em uma fileira.

**As imagens desenhadas ficam guardadas em disco** em `rdploader/pixelmap-cache`, em uma pasta por namespace e nomeadas com o nome da textura seguido de um hash da sua origem. O hash cobre a cadeia inteira, o próprio mapa e cada modelo acima dele, então editar um modelo muda o carimbo de toda variante que herda dele e todas são redesenhadas. Quando um mapa é redesenhado, seus arquivos mais antigos são varridos.

A pasta também é percorrida a cada vez que os pacotes são examinados, e toda imagem cujo mapa nenhum pacote mais fornece é apagada, junto com qualquer pasta que fique vazia. Renomeie uma textura, remova um pacote, apague um mapa, e sua imagem em cache vai embora junto, em vez de ficar lá para sempre. Apagar a pasta inteira não custa nada além do tempo de desenhá-las de novo, e ela é ignorada quando os pacotes são examinados, então nunca é confundida com um pacote.

Um PNG sempre vence. Se `panel.png` e `panel.png.json` existirem, o PNG é entregue e o mapa nunca é desenhado, então uma textura gerada pode ser substituída por uma pintada depois, sem mudar nada do que aponta para ela.

**Ninguém precisa escrever esses arquivos à mão.** O repositório traz scripts para todo o processo de ida e volta em [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap): `png_to_pixelmap.py` transforma um PNG em um mapa, `convert_pack.py` faz isso com todas as texturas que um pacote contém, e `verify_pack.py` desenha os mapas de um pacote convertido e os compara aos PNGs de onde vieram, de modo que se possa confiar em uma conversão antes de pôr os originais de lado.

### Armadilhas que vale conhecer

*modelos, blockstates e texturas*

**Um blockstate que cita um modelo vanilla simples herda também as texturas do vanilla.** `normal_torch`, `ladder`, `wooden_door_*` e `wheat_stage*` trazem todos suas próprias texturas, então um bloco que aponta para um deles recebe a aparência do vanilla, não importa o que você ponha no blockstate. Modelos pai como `cube_all`, `cross` e `block/crop` tiram suas texturas do blockstate e se comportam bem, assim como os modelos pai de porta, alçapão e portão listados em [Portas, alçapões e portões de cerca](#portas-alçapões-e-portões-de-cerca).

**`forge_marker: 1` não suporta multipart.** Um blockstate de vine precisa ser multipart vanilla simples, com as texturas embutidas no modelo em vez de passadas de fora.

**Os nomes vêm do arquivo de idioma, e um bloco quer DOIS deles.** Um bloco ou item mostra uma chave bruta até que `lang/en_us.lang` lhe dê um nome. O item que você segura e coloca é indexado pelo nome de registro do bloco com a variante depois, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, e esse é o que a maioria dos pacotes lembra. O BLOCO em si é indexado apenas pelo nome de registro, `tile.mypack:ruby_ore.name=Ruby Ore`, e é isso que lê qualquer coisa que pergunte o nome ao bloco colocado — a barra de título da tela de um contêiner, por exemplo. Escreva os dois, ou o item aparece certo na sua mão enquanto a tela que ele abre fica com o título em branco.

**Os tipos de variante única se nomeiam duas vezes.** Um bloco que pode ter várias variantes é indexado apenas pelo nome de registro, como acima. Um bloco cujos metadados vão todos para a forma acrescenta o nome da variante depois, então uma porta definida em `blocks/my_door.json` com uma variante chamada `my_door` é `tile.mypack:my_door.my_door.name=My Door`. Isso vale para `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` e `vine`. Onde um tipo assim tem um item próprio, como uma porta e um estandarte têm, ele quer a mesma chave de novo sob `item.` em vez de `tile.`.

## Fazendo o vanilla tratar seu bloco corretamente

*blocos e itens*

O vanilla verifica seus próprios blocos por identidade em uma dúzia de lugares, então um bloco de pacote que deveria obviamente funcionar muitas vezes não funciona. Duas chaves resolvem isso.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** lista os tipos de planta do Forge que o seu bloco suporta, para que mudas, plantações e flores possam ser plantadas nele.

**`behavesAs`** faz o vanilla tratar o seu bloco como um dos seus:

| Valor     | O que faz                                                                                                             |
| --------- | --------------------------------------------------------------------------------------------------------------------- |
| `till`    | Uma enxada o transforma em terra arada                                                                                |
| `path`    | Uma pá o transforma em caminho de grama                                                                               |
| `bush`    | Flores, grama e mudas podem ser plantadas nele e permanecem nele, como na terra. O mesmo que `plains` em `plantTypes` |
| `animals` | Animais nascem nele sob luz, como na grama                                                                            |

### Escudos contra spawn e clima

Um bloco pode impedir que mobs apareçam ao redor dele, manter o clima longe do chão em volta dele, ou as duas coisas.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** interrompe o spawn natural em um cubo ao redor do bloco, `radius` blocos em todas as direções, inclusive para cima e para baixo. Spawners, ovos de spawn, comandos e reprodução continuam funcionando. Ele começa assim que o bloco é colocado e para quando ele é quebrado.

| Chave      | Valor                       | Padrão    | O que faz                                                                                                 |
| ---------- | --------------------------- | --------- | --------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 a 128                     | 32        | Até onde o bloco alcança                                                                                  |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | Quais mobs são interrompidos: monstros, todos os outros, ou ambos                                         |
| `entities` | lista de ids de entidades   | nenhum    | Interrompe apenas estes, ainda dentro de `mobs`. Um id desconhecido é registrado no log e deixado de fora |

**`blocksWeather`** mantém chuva e neve fora de cada coluna dentro de `radius` blocos de largura, em qualquer altura. Não se acumula neve ali, nem a sazonal, a água não congela, os caldeirões não enchem e os raios não caem. Jogadores com RDPL não veem chuva ou neve caindo ali e não ouvem a chuva. A neve que já está no chão continua derretendo. Uma dimensão com seu próprio renderizador de clima ainda desenha a chuva ali.

| Chave    | Valor   | Padrão | O que faz                             |
| -------- | ------- | ------ | ------------------------------------- |
| `radius` | 1 a 128 | 32     | Quantos blocos de largura ele alcança |

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](02-how-packs-work.md) · [Próximo →](03-blocks-and-items-2.md)
