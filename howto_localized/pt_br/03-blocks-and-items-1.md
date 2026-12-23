[Índice](../../HOWTO.md#português-brasil) · [← Anterior](02-how-packs-work.md) · [Próximo →](03-blocks-and-items-2.md)

# Blocos e itens

## Blocos

*blocos e itens*

`<namespace>/blocks/*.json`

Cada chave dentro de `variants` é um bloco, registrado sob o namespace do pacote: um arquivo contendo `ruby_ore` e `deep_ruby_ore` registra `mypack:ruby_ore` e `mypack:deep_ruby_ore`, compartilhando toda configuração que o arquivo escreve fora de `variants`. O nome do arquivo em si é só um agrupamento.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve só as de que precisa. Uma chave marcada para um tipo é lida apenas por esse tipo.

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Tipos

*blocos*

| Tipo         | O que você obtém                                                                                                                                                                                                                                                                     |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | Um bloco simples. Usado quando `type` está ausente                                                                                                                                                                                                                                   |
| `ore`        | Solta algo diferente de si mesmo, com Fortuna e Toque Suave                                                                                                                                                                                                                          |
| `falling`    | Cai como areia ou cascalho                                                                                                                                                                                                                                                           |
| `slab`       | Inferior, superior e dupla, e duas delas se fundem na mão                                                                                                                                                                                                                            |
| `stairs`     | Cantos e rampas tratados para você                                                                                                                                                                                                                                                   |
| `fence`      | Conecta-se aos vizinhos e a cercas de outros mods                                                                                                                                                                                                                                    |
| `pane`       | Conecta-se como os painéis de vidro                                                                                                                                                                                                                                                  |
| `wall`       | Conecta-se como os muros de pedregulho, com o formato de poste                                                                                                                                                                                                                       |
| `door`       | Duas de altura, abre à mão e responde à redstone                                                                                                                                                                                                                                     |
| `trapdoor`   | Uma aba articulada na parte superior ou inferior de um bloco, aberta à mão ou por redstone                                                                                                                                                                                           |
| `fence_gate` | Um portão em uma linha de cerca, aberto à mão ou por redstone, e rebaixado onde encontra um muro                                                                                                                                                                                     |
| `banner`     | Um estandarte em um poste ou contra uma parede, dezesseis rotações em pé, com o seu próprio desenho                                                                                                                                                                                  |
| `ladder`     | Escalável, colocada contra uma parede                                                                                                                                                                                                                                                |
| `torch`      | Posicionamento em parede e no chão, com uma partícula. Emite a `light` da variante como escrita, então uma tocha em `0` não emite nada                                                                                                                                               |
| `portway`    | Adiciona-se à lista de paradas de quem o usa e abre um menu para viajar até qualquer uma delas, com limites, custos e passagens opcionais. Tem um ou dois blocos de altura e pode ficar voltado para o jogador. Tem entidade de bloco                                                |
| `bell`       | Um sino como o das vilas do jogo: toca quando usado de lado, por redstone ou quando um projétil o atinge, balança em sua estrutura e faz saqueadores próximos brilharem. O blockstate dele guarda a direção e como ele está pendurado                                                |
| `log`        | Gira para a face contra a qual você o coloca e carrega a tag `minecraft:logs`, para que a derrubada de árvores e o Blast Plaster o tratem como tronco                                                                                                                                |
| `pillar`     | Gira para a face contra a qual você o coloca, como o `log`, mas não carrega a tag `minecraft:logs`, então a derrubada de árvores e o Blast Plaster o deixam em paz                                                                                                                   |
| `carpet`     | Uma camada fina com um dezesseis avos de bloco de altura, como o tapete do jogo. Não pode ser colocado sobre o ar, e quebra e solta o item quando o bloco de baixo some                                                                                                              |
| `leaves`     | Apodrece, é cortada com tesoura, recebe tonalidade e solta uma muda, e carrega a tag `minecraft:leaves`. Deixadas `opaque`, são desenhadas sólidas, como folhas rápidas; defina `"opaque": false` para ver através delas                                                             |
| `sapling`    | Cresce em uma árvore ou em uma das suas estruturas                                                                                                                                                                                                                                   |
| `crop`       | Cresce por estágios, solta uma semente e um item de produção, sementes de trigo e trigo para o que o arquivo deixar de fora; com `tall`, vários blocos de altura                                                                                                                     |
| `flower`     | Uma planta de um bloco em pé sobre o solo; com `tall`, vários blocos de altura, colocada inteira de uma vez                                                                                                                                                                          |
| `cane`       | Cresce para cima em uma coluna, como a cana-de-açúcar ou o cacto                                                                                                                                                                                                                     |
| `vine`       | Sobe e pende nas laterais dos blocos. Com `growth`, cresce para baixo até `maxHeight` e, com `spread`, alcança os lados nas paredes vizinhas; sem ele, fica como foi colocada                                                                                                        |
| `portal`     | Envia quem entra para outra dimensão                                                                                                                                                                                                                                                 |
| `container`  | Guarda um inventário que um jogador pode abrir, de qualquer tamanho, e pode se preencher a partir de uma tabela de saque na primeira vez que é aberto. É desenhado como um bloco comum ou como um baú, conforme o pacote pedir. Sem um objeto `container`, tem três fileiras de nove |

### Chaves de arquivo

*blocos*

| Chave                           | Obrigatória                              | Valor                                                          | Padrão                                                                                                          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------- | ---------------------------------------- | -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`                      | sim, exceto se `compressable` citar `of` | objeto de nome de variante para variante                       |                                                                                                                 | Um bloco por entrada. A chave é o nome de registro dele e nomeia seu blockstate, seus modelos, suas texturas e sua chave de lang                                                                                                                                                                                                                                                                                                                                                           |
| `type`                          | não                                      | um dos tipos acima                                             | `basic`                                                                                                         | Qual forma o bloco assume                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `material`                      | não                                      | um dos [materiais de bloco](11-reference.md#listas-de-valores) | `rock`; `banner`: `wood`                                                                                        | O bloco faz o que aquele material fazia na 1.12.2: se solta algo quando quebrado à mão, como os pistões o tratam, se a lava o incendeia, se um líquido em fluxo o leva embora e se um bloco colocado o substitui. Um `log` é sempre `wood`, `leaves` sempre `leaves`, uma `vine` `vine`, uma `torch` ou `ladder` `circuits`, uma `crop` `plants`, e `stairs` e uma `wall` se comportam como o seu `modelBlock`                                                                             |
| `soundType`                     | não                                      | um dos [tipos de som](11-reference.md#listas-de-valores)       | `stone`; `wood` para um `log`, `plant` para `leaves` e uma `crop`, o do `modelBlock` para `stairs` e uma `wall` | Passos, quebra e colocação                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `mapColor`                      | não                                      | uma das [cores de mapa](11-reference.md#listas-de-valores)     | a do material                                                                                                   | Como aparece em um mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `harvestTool`                   | não                                      | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                     | `pickaxe`                                                                                                       | Qual ferramenta o colhe, escrito para você nas tags `mineable` do jogo; `sword` vai para `resourcedatapackloader:mineable/sword`, que as ferramentas `sword` do próprio pacote mineram. Para drops, só importa em um material que exige ferramenta. Como na 1.12.2, uma picareta também minera `rock`, `iron` e `anvil` em velocidade máxima, e um machado `wood`, `plants` e `vine`. Qualquer outro nome, como `shears`, é registrado no log e deixado de fora                            |
| `harvestToolLevel`              | não                                      | 0 a 4                                                          | `0`                                                                                                             | 0 madeira, 1 pedra, 2 ferro, 3 diamante, 4 netherite, escrito para você nas tags `needs_*_tool`. Um bloco `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` ou `wall` o ignora e usa o `harvestLevel` da variante, como na 1.12.2                                                                                                                                                                                                                           |
| `silkHarvest`                   | não                                      | booleano                                                       | `true`                                                                                                          | `true`: o Toque Suave devolve o próprio bloco. `false`: não devolve, e o bloco cai como cairia sem o Toque Suave                                                                                                                                                                                                                                                                                                                                                                           |
| `opensWith`                     | não                                      | id de item                                                     | nenhum                                                                                                          | Faz do bloco uma caixa trancada: quebrá-lo solta o próprio bloco, e clicar com o botão direito com o item nomeado consome um, toca o som de quebra do bloco, paga a lista de `drops` da variante e remove o bloco. Qualquer outro clique mostra a linha da barra de ação `block.<pack>.<block>.locked` dos arquivos de lang                                                                                                                                                                |
| `openSound`                     | não                                      | nome de som                                                    | o som de quebra                                                                                                 | O que uma caixa trancada toca ao ser aberta, em vez do som de quebra. Um nome da 1.12.2 ainda é lido, veja [nomes de sons](11-reference.md#listas-de-valores)                                                                                                                                                                                                                                                                                                                              |
| `expDrop`                       | não                                      | objeto com `min` e `max`                                       | nenhum                                                                                                          | Experiência solta quando um jogador quebra o bloco, ou quando um mob do pacote que coleta experiência o escava; pistões, água e explosões não soltam nenhuma. O Toque Suave a remove só quando `silkHarvest` é `true`                                                                                                                                                                                                                                                                      |
| `creativeTab`                   | não                                      | nome de aba                                                    | nenhum                                                                                                          | A aba em que aparece, veja [Abas criativas](03-blocks-and-items-2.md#abas-criativas)                                                                                                                                                                                                                                                                                                                                                                                                       |
| `renderLayer`                   | não                                      | `solid`, `cutout`, `cutout_mipped`, `translucent`              | conforme o tipo                                                                                                 | Como é desenhado. Por padrão, `cutout_mipped` para `pane` e para `leaves`, `cutout` para `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` e `bell`, `translucent` para `portal` e `solid` nos demais (ou `cutout` quando `opaque` é false). Isso vale também para um modelo que você mesmo fornece; um valor definido por você tem prioridade                                                                                                            |
| `opaque`                        | não                                      | booleano                                                       | `true`                                                                                                          | `true`: bloqueia por completo a visão e a luz. `false`: não bloqueia. Num contêiner com modelo de baú, o padrão é `false`; o mesmo vale para `sapling`, `flower`, `crop`, `cane` e `vine`                                                                                                                                                                                                                                                                                                  |
| `fullCube`                      | não                                      | booleano                                                       | igual a `opaque`                                                                                                | `true`: preenche todo o seu espaço. `false`: não preenche                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `lightOpacity`                  | não                                      | 0 a 255                                                        | `255` quando opaco, senão `0`                                                                                   | Quanta luz absorve: 15 ou mais bloqueia toda ela, e `0` deixa a luz do sol passar direto. Uma `slab` mantém a do próprio jogo, e um contêiner com modelo de baú deixa a luz passar                                                                                                                                                                                                                                                                                                         |
| `slipperiness`                  | não                                      | float                                                          | `0.6`                                                                                                           | O gelo é `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `flammability`                  | não                                      | int                                                            | `0`                                                                                                             | Com que facilidade o fogo o consome                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                    | não                                      | int                                                            | `0`                                                                                                             | Com que facilidade o fogo se espalha a partir dele                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enchantPower`                  | não                                      | número, de 0 a 15                                              | `0`                                                                                                             | Quanto este bloco soma ao poder de uma mesa de encantamento quando fica no anel ao redor da mesa, como fazem as estantes. Uma estante vale `1`; a mesa lê no máximo 15 de poder no total                                                                                                                                                                                                                                                                                                   |
| `explosionResistanceDivisor`    | não                                      | float                                                          | `1.0`                                                                                                           | Divide a `resistance` de cada variante contra explosões                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `modelBlock`                    | não                                      | nome de bloco                                                  | `minecraft:stone`                                                                                               | Bloco cujo modelo é emprestado quando o seu não traz textura nem modelo próprio                                                                                                                                                                                                                                                                                                                                                                                                            |
| `itemModel`                     | não                                      | `state`, `item`                                                | `state`                                                                                                         | `state` segue o blockstate, `item` procura o próprio arquivo, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tint`                          | não                                      | `biome`, `none` ou uma cor hex                                 | nenhum                                                                                                          | Precisa de um `tintindex` no modelo para aparecer                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `plantTypes`                    | não                                      | lista de [tipos de plantas](11-reference.md#listas-de-valores) | nenhum                                                                                                          | O que pode ser plantado nele                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `needsOxygen`                   | não                                      | `true`, `false`                                                | `true`                                                                                                          | true por padrão; false mantém o bloco vivo em planetas do Ad Astra sem oxigênio                                                                                                                                                                                                                                                                                                                                                                                                            |
| `behavesAs`                     | não                                      | lista de `till`, `path`, `bush`, `animals`                     | nenhum                                                                                                          | Comportamentos do vanilla a assumir                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `blocksSpawns`                  | não                                      | objeto com `radius`, `mobs`, `entities`                        | nenhum                                                                                                          | Os spawns naturais de mobs dentro de `radius` deste bloco são interrompidos. Veja [Escudos contra spawn e clima](#escudos-contra-spawn-e-clima)                                                                                                                                                                                                                                                                                                                                            |
| `blocksWeather`                 | não                                      | objeto com `radius`                                            | nenhum                                                                                                          | Chuva e neve param nas colunas dentro de `radius` deste bloco. Veja [Escudos contra spawn e clima](#escudos-contra-spawn-e-clima)                                                                                                                                                                                                                                                                                                                                                          |
| `bounds`                        | não                                      | lista de seis números, 0 a 1                                   | bloco inteiro                                                                                                   | O contorno em que você mira, como `[x1, y1, z1, x2, y2, z2]`, e a caixa de colisão também, a menos que `collision` defina a sua                                                                                                                                                                                                                                                                                                                                                            |
| `collision`                     | não                                      | `false`, ou uma lista de seis números, 0 a 1                   | o próprio do bloco                                                                                              | Onde as entidades batem e ficam em pé, como `[x1, y1, z1, x2, y2, z2]`. `false`: elas atravessam direto. Uma caixa ou valor inválido é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                        |
| `speedFactor`                   | não                                      | número, 0 ou mais                                              | `1`                                                                                                             | A cada tick que uma entidade passa no bloco, a velocidade dela é multiplicada por este valor. Abaixo de `1` desacelera, acima de `1` acelera                                                                                                                                                                                                                                                                                                                                               |
| `jumpFactor`                    | não                                      | número, 0 ou mais                                              | `1`                                                                                                             | Multiplica o pulo de um mob ou jogador que pula deste bloco. `0` impede o pulo                                                                                                                                                                                                                                                                                                                                                                                                             |
| `requires`                      | não                                      | lista de ids de mods ou namespaces de pacotes                  | nenhum                                                                                                          | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `particle`                      | só tocha                                 | `none`, `flame`, `colored`                                     | `flame`                                                                                                         | A partícula acima de uma tocha                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `particleColor`                 | só tocha                                 | cor hex                                                        | `FFFFFF`                                                                                                        | Usada quando `particle` é `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `smoke`                         | só tocha                                 | booleano                                                       | `true`                                                                                                          | `true`: solta fumaça. `false`: não solta                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `leafSapling`                   | só folhas                                | nome de bloco                                                  | nenhum                                                                                                          | A muda que soltam                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `leafSaplingChance`             | só folhas                                | int                                                            | `5`                                                                                                             | Chance em porcentagem, de 0 a 100, de uma folha quebrada soltar a muda. Quanto mais alta, mais vezes ela cai, e cada nível de Fortuna soma 2.                                                                                                                                                                                                                                                                                                                                              |
| `seed`                          | só cultivo                               | nome de item                                                   | `minecraft:wheat_seeds`                                                                                         | O item que o planta e o que um cultivo imaturo solta                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `produce`                       | só cultivo                               | nome de item                                                   | `minecraft:wheat`                                                                                               | O que a colheita rende                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `maxAge`                        | só cultivo                               | int                                                            | `7`                                                                                                             | Quantos estágios de crescimento                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `growth`                        | só plantas                               | objeto                                                         | nenhum                                                                                                          | Veja [Crescimento](#crescimento)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `tall`                          | crop, flower                             | objeto                                                         | nenhum                                                                                                          | Vários blocos de altura. Veja [Plantas altas](#plantas-altas)                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sapling`                       | só muda                                  | objeto                                                         | nenhum                                                                                                          | Veja [Mudas](#mudas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `portal`                        | só portal                                | objeto                                                         | nenhum                                                                                                          | Veja [Portais e passagens](06-the-world-1.md#portais-e-passagens)                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `container`                     | só contêiner                             | objeto                                                         | nenhum                                                                                                          | Veja [Contêineres](#contêineres)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway`                       | apenas portway                           | objeto                                                         | nenhum                                                                                                          | Veja [Rotas](#rotas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bell`                          | só sino                                  | objeto                                                         | nenhum                                                                                                          | Veja [Sinos](#sinos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                        | não                                      | `true` ou `false`                                              | `true`                                                                                                          | Só para `log`: `false` deixa o bloco fora da tag `minecraft:logs`, que é o que o `pillar` faz                                                                                                                                                                                                                                                                                                                                                                                              |
| `weight`                        | não                                      | número a partir de 0                                           | nenhum                                                                                                          | Peso carregado do item do bloco, na unidade dos arquivos de pesos. Prevalece sobre cada entrada dos arquivos de pesos. Veja [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                 |
| `contactDamage`                 | não                                      | objeto                                                         | nenhum                                                                                                          | Fere criaturas vivas que ficam sobre o bloco, como a lava magma do vanilla: `amount` de dano (`1.0`, de 0 para cima) do tipo `damageType` (`hot_floor`) a cada `every` ticks (`20`, no mínimo 1). Fluidos usam as chaves `creatures` no lugar                                                                                                                                                                                                                                              |
| `contactDamage.skipsFireImmune` | não                                      | booleano                                                       | `true`                                                                                                          | `true` poupa do dano uma criatura imune a fogo. `false` fere essa criatura também                                                                                                                                                                                                                                                                                                                                                                                                          |
| `contactDamage.sneakSafe`       | não                                      | booleano                                                       | `false`                                                                                                         | `true` poupa do dano um jogador agachado. `false` fere o jogador também                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `randomTick`                    | não                                      | objeto                                                         | nenhum                                                                                                          | O bloco vira outro bloco no próprio tick aleatório. `becomes` é o estado de bloco em que ele vira (obrigatório), `chance` é a chance por tick aleatório (`0` a `1`, padrão `1`) e `sound` é um som tocado no bloco quando ele muda (padrão nenhum). O `randomTickSpeed` do mundo precisa estar acima de 0. Vale para blocos simples e os tipos feitos sobre eles, não para plantas, fluidos ou outros tipos com tick próprio. Um bloco com `spreadsOnto` continua se espalhando como antes |
| `detector`                      | não                                      | nome, como `gate_sensor`                                       | nenhum                                                                                                          | Faz o bloco informar mudanças de redstone. Ele ganha um estado de bloco `powered`, que liga e desliga conforme a energia de redstone chega e sai dele, e dispara um evento `detector_change`. Funciona só em blocos `basic`, `ore` e `container`. Caso contrário, o RDPL registra um erro e ignora `detector`                                                                                                                                                                              |
| `detectorOnPlace`               | não                                      | booleano                                                       | `false`                                                                                                         | Só com `detector`. `true`: colocar o bloco também dispara `detector_change`, esteja ele energizado ou não. `false`: dispara só quando a energia dele muda depois                                                                                                                                                                                                                                                                                                                           |

Um bloco com `detector` informa mudanças de redstone aos scripts, como um [evento `detector_change`](09-control-1.md#eventos-de-script). Seu estado `powered` é salvo com o mundo, então um reinício não perde nada. Os dois estados são desenhados com a variante que o arquivo de blockstate já indica, e o modelo é o mesmo para cada um, então o blockstate não precisa de variantes `powered`. Um detector colocado ao lado de energia o registra como ligado sem disparar, a não ser que `detectorOnPlace` seja `true`. Adicionar `detector` a blocos já colocados os carrega desligados, e eles informam na próxima atualização de vizinho. Remover `detector` de um pacote carrega todos os detectores como o bloco simples, sem o estado `powered`.

### Camadas comprimidas

*blocos*

`compressable` empilha camadas sobre a primeira variante de um arquivo de bloco. Essa variante é a camada 0, e cada arquivo gera só um conjunto de camadas. A camada n é um bloco próprio, `<name>_compressed_<n>`, com n de 1 a 20. Dureza e resistência crescem a cada camada, cada camada solta a si mesma, e ferramenta e som vêm da base.

Cada camada também recebe a tag de item e bloco `c:compressed/<name>/<n>x`, e uma textura mais escura que a da camada de baixo, com uma moldura que cresce. Uma base que queima dá a cada camada dez vezes o tempo de queima da camada abaixo. O tempo de queima para em 2147483647.

Um bloco `container` ou um bloco com `detector` não pode ser a base, já que as camadas são blocos comuns sem nenhum dos dois. O RDPL registra um erro e não cria camadas para ele.

Um arquivo sem bloco próprio pode comprimir um item em vez disso, com `item`. A camada 0 é então um bloco que o RDPL cria, `<name>_compressed_0`: nove do item montam essa camada, e ela volta a nove. A textura é a do próprio item sobre um fundo na cor do item, escurecida. Como em Additional Compression, a camada 0 tem dureza 6 e queima dez vezes mais que um item, e as tags começam em `1x` para a camada 0.

Para desenhar as camadas por conta própria, coloque um PNG onde o RDPL desenharia um: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, em que `<namespace>` é o namespace do arquivo e `<n>` é o número da camada. O RDPL desenha só as camadas que seus packs não trazem, então você pode substituir uma camada ou todas. Para manter o escurecimento e a moldura do RDPL mas começar de outra imagem, dê ao arquivo uma `texture` no lugar, e todas as camadas são feitas a partir dela.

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| Chave     | Obrigatória                | Valor                              | Padrão         | O que faz                                                                                                                                                                                                                                                                                               |
| --------- | -------------------------- | ---------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sim                        | 1 a 20                             |                | Quantas camadas construir sobre a camada 0. Diminuir depois mantém os blocos colocados; os IDs das camadas removidas são lidos como a camada mais alta que sobrar                                                                                                                                       |
| `of`      | só sem `variants` e `item` | `id`, ex.: `minecraft:cobblestone` | nenhum         | O bloco a comprimir num arquivo sem `variants`: um bloco de outro mod, um bloco vanilla ou um bloco que define um pacote                                                                                                                                                                                |
| `item`    | só sem `variants` e `of`   | `id`, ex.: `minecraft:flint`       | nenhum         | O item a comprimir num arquivo sem `variants`: um item de outro mod ou um item vanilla. A camada 0 é um bloco que o RDPL cria a partir de nove deles                                                                                                                                                    |
| `texture` | não                        | caminho da textura                 | modelo da base | A textura base de que as camadas são construídas, no lugar da que o RDPL lê do modelo da base ou do item                                                                                                                                                                                                |
| `recipes` | não                        | booleano                           | `true`         | `true` adiciona as receitas `<name>_compress_<n>` e `<name>_decompress_<n>`: nove da camada n-1 em grade 3x3 viram uma da camada n, e uma volta a nove. Para um `item`, `_compress_0` e `_decompress_0` transformam nove itens na camada 0 e vice-versa. `false` não adiciona nenhum dos dois conjuntos |

### Chaves de variantes

*blocos*

| Chave           | Obrigatória | Valor                                | Padrão           | O que faz                                                                                                                                                                                                       |
| --------------- | ----------- | ------------------------------------ | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | não         | float                                | `1.0`            | Quanto tempo leva para quebrar. A obsidiana é `50`, `-1` é inquebrável                                                                                                                                          |
| `resistance`    | não         | float                                | `5.0`            | Resistência a explosões como a 1.12.2 a lê: o bloco mantém três quintos do valor, então `10` dá os `6` da pedra                                                                                                 |
| `light`         | não         | 0 a 15                               | `0`              | Luz emitida                                                                                                                                                                                                     |
| `harvestLevel`  | não         | 0 a 4                                | `0`              | O nível de ferramenta de um bloco `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` ou `wall`, no lugar do `harvestToolLevel` do arquivo. Outros tipos seguem o valor do arquivo |
| `rarity`        | não         | `common`, `uncommon`, `rare`, `epic` | `common`         | Cor do nome na dica de ferramenta                                                                                                                                                                               |
| `maxSize`       | não         | 1 a 64                               | `64`             | Tamanho da pilha                                                                                                                                                                                                |
| `tags`          | não         | lista de ids de tags                 | nenhum           | Tags de bloco e de item em que esta variante é gravada, como `forge:ores/ruby` na 1.20.1 ou `c:ores/ruby` na 1.21.1. Os arquivos de tag são gerados para você                                                   |
| `drops`         | não         | lista de drops                       | solta a si mesmo | O que quebrá-lo rende                                                                                                                                                                                           |
| `contactDamage` | não         | objeto                               | o do arquivo     | Substitui o `contactDamage` do arquivo nesta variante; `{ "amount": 0 }` o desliga                                                                                                                              |
| `container`     | não         | objeto com `rows` e `columns`        | o do arquivo     | Em um bloco contêiner, o tamanho próprio desta variante. Veja [Contêineres](#contêineres)                                                                                                                       |
| `portal`        | só portal   | objeto                               | o do arquivo     | O portal próprio desta variante no lugar do do arquivo, escrito como em [Portais e passagens](06-the-world-1.md#portais-e-passagens). O arquivo ainda precisa de um próprio                                     |

**Os nomes são permanentes.** A chave de uma variante é gravada em todo mundo salvo que a contenha. Renomeá-la depois transforma os blocos colocados em ar, a menos que uma [renomeação de registro](02-how-packs-work.md#renomeações-de-registro) mapeie o nome antigo para o novo. Um arquivo pode conter quantas variantes quiser; cada uma é um bloco próprio, e uma chave `meta` de um pacote da 1.12.2 é ignorada com uma nota no log.

### Drops

*blocos*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Chave         | Obrigatória  | Valor                 | Padrão                                      | O que faz                                                                                                                                                                                                                                                                                               |
| ------------- | ------------ | --------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | uma das duas | nome de bloco ou item |                                             | O que é solto                                                                                                                                                                                                                                                                                           |
| `entity`      | uma das duas | nome de entidade      |                                             | Uma entidade liberada quando o bloco quebra, em vez de um item                                                                                                                                                                                                                                          |
| `amount`      | não          | int ou intervalo      | `1`                                         | Quantos                                                                                                                                                                                                                                                                                                 |
| `chance`      | não          | 0 a 100               | `100`, ou `0` quando `guaranteed` é `false` | Com que frequência o drop acontece                                                                                                                                                                                                                                                                      |
| `weight`      | não          | int                   | `0`                                         | Acima de zero, a entrada entra em um grupo que rende exatamente um drop. Veja abaixo                                                                                                                                                                                                                    |
| `bonusChance` | não          | lista de ints         | nenhum                                      | Lista de chances em porcentagem, uma por nível de Fortuna, começando sem Fortuna. Cada uma é a chance de o drop sair mais uma vez, a mesma quantidade de novo, sorteada nos mesmos dados de `chance`, então nunca soma mais de um extra. A última entrada vale também para níveis de Fortuna mais altos |
| `guaranteed`  | não          | booleano              | `true`                                      | Atalho legado para `chance`. `true` é `100`, `false` é `0`                                                                                                                                                                                                                                              |

Toda entrada sem `weight` é decidida por conta própria, então um bloco com três delas pode soltar as três, ou nenhuma. Dê um `weight` às entradas e elas deixam de ser independentes: formam um único grupo, do qual exatamente uma é escolhida cada vez que o bloco quebra, com as chances proporcionais aos pesos. Acima, o diamante e a esmeralda dividem um grupo na proporção de um para quatro, então um dos dois sempre sai e é a esmeralda quatro vezes em cinco, enquanto o rubi e o carvão são decididos separadamente e a traça é um caso à parte. Itens e entidades formam grupos separados, então um item ponderado e uma entidade ponderada não competem.

Uma entrada que nomeia uma `entity` libera uma onde o bloco estava, virada para uma direção aleatória, e um mob recebe o tratamento de spawn habitual para a dificuldade local, então chega com o equipamento e os efeitos que teria tido. `amount` decide quantas, `chance` com que frequência, `weight` a coloca no grupo de entidades. Acontece quando o bloco quebra, seja como for que quebrou, então uma explosão ou um pistão as solta do mesmo modo que uma picareta. `bonusChance` e a Fortuna não significam nada para uma entidade e são ignorados.

Um drop que nomeia tanto um `block` quanto uma `entity` usa a entidade e avisa no log.

Os drops são gravados em uma tabela de saque gerada, `loot_tables/blocks/<name>.json` sob o namespace do pacote, a menos que o pacote traga uma própria nesse caminho, caso em que o arquivo do pacote é o que o bloco usa e `drops` não é lido.

### Crescimento

*blocos*

Para `crop`, `flower`, `cane` e `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Chave             | Obrigatória | Valor                            | Padrão          | O que faz                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | ----------- | -------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | não         | int, ou `{ "min": 0, "max": 2 }` | `1`             | Só cultivo. Quantos itens de cultivo uma plantação totalmente crescida larga, sorteados a cada colheita. Um `min` de 0 pode não largar nada. As sementes não mudam. Com `tall` e `produceFrom: all`, cada parte madura também sorteia                                                                                                              |
| `stages`          | não         | int                              | `16`            | Estágios de crescimento até ficar pronta. Uma videira tenta crescer em um tick aleatório a cada tantos                                                                                                                                                                                                                                             |
| `spread`          | não         | int                              | `0`             | Só videira. `0` ou `1` desliga o espalhamento para os lados. Acima disso, uma videira se espalha um bloco para o lado apenas enquanto houver menos que esse tanto da mesma videira, ela incluída, a até dois blocos de lado e um para cima ou para baixo dela, então um número maior a deixa crescer mais densa. Ela nunca passa do bloco seguinte |
| `maxHeight`       | não         | int                              | `3`             | Cana e videira. Até que altura a coluna cresce, ou até onde uma videira pende para baixo; uma videira com `1` não cresce nem se espalha                                                                                                                                                                                                            |
| `soil`            | não         | lista de nomes de blocos         | o usual do tipo | Sobre o que ela fica                                                                                                                                                                                                                                                                                                                               |
| `drop`            | não         | nome de item                     | nenhum          | Cana e videira. O que solta ao ser quebrada; uma flor solta a si mesma                                                                                                                                                                                                                                                                             |
| `dropCount`       | não         | int                              | `1`             | Cana e videira. Quantos                                                                                                                                                                                                                                                                                                                            |
| `needsSky`        | não         | booleano                         | `false`         | `true`: só cresce onde o céu é visível. `false`: não precisa do céu                                                                                                                                                                                                                                                                                |
| `needsWater`      | não         | booleano                         | `false`         | `true`: só cresce perto de água. `false`: não precisa de água                                                                                                                                                                                                                                                                                      |
| `waterRange`      | não         | int                              | `1`             | A que distância essa água pode estar                                                                                                                                                                                                                                                                                                               |
| `damage`          | não         | booleano                         | `false`         | `true`: machuca tudo o que a toca. `false`: não machuca                                                                                                                                                                                                                                                                                            |
| `damageAmount`    | não         | float, meios corações            | `1.0`           | O quanto machuca                                                                                                                                                                                                                                                                                                                                   |
| `breaksNeighbors` | não         | booleano                         | `false`         | `true`: quebra blocos colocados ao lado dela, como o cacto. `false`: não quebra                                                                                                                                                                                                                                                                    |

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

**Como ela quebra.** Uma parte só se apoia na base ou na parte abaixo. Quebrar qualquer coisa sob uma parte a derruba, seja qual for a causa, e cada parte solta o seu butim pela própria regra, uma vez. Com `regrow` `false`, o jogador que quebra uma parte quebra a base também; uma parte perdida de outro modo é refeita pela base. Quebrar no Criativo não solta nada. Farinha de ossos usada em qualquer parte age sobre a base.

**Caixa e aparência.** Nenhuma parte tem colisão. A base mantém a caixa de plantação do vanilla por idade até a sua primeira idade de `rise`, depois é um bloco inteiro, e uma parte é um bloco inteiro recuado dois pixels de cada lado. Pegar bloco numa parte dá a semente, ou o item da base numa flor. As partes são blocos próprios, e seus blockstates e modelos são gerados a partir das texturas citadas em [Modelos, blockstates e texturas](#modelos-blockstates-e-texturas): `<name>_part<n>_stage<age>` para uma plantação, desenhada por `age`, e `<name>_part<n>` para uma flor, cada uma usando a textura da base como reserva. Desenhe o caule na base e nas partes do meio, e a espiga no topo.

### Propagação

*blocos*

Para blocos `basic` e `ore`. Um bloco que nomeia os blocos sobre os quais se espalha se comporta como a grama que se espalha sobre a terra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Chave         | Obrigatória | Valor                    | Padrão | O que faz                                                                               |
| ------------- | ----------- | ------------------------ | ------ | --------------------------------------------------------------------------------------- |
| `spreadsOnto` | não         | lista de nomes de blocos | nenhum | Blocos sobre os quais se espalha. O primeiro é aquele em que ele volta a se transformar |

O bloco recebe ticks aleatórios e segue a grama do vanilla. Onde a luz acima dele é 9 ou mais, ele faz quatro tentativas por tick em um ponto aleatório a até um bloco de cada lado e de três blocos abaixo até um acima. O ponto vira este bloco se for um bloco da lista, se a luz acima do ponto for 4 ou mais e se o bloco acima dele bloquear no máximo 2 de luz. Onde a luz acima dele é menor que 4 e o bloco acima bloqueia mais de 2 de luz, ele volta a ser o primeiro bloco da lista. `minecraft:dirt` é só terra comum e `minecraft:coarse_dirt` é terra grossa.

### Mudas

*blocos*

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
    "structure": "mypack:ruby_tree"
  }
}
```

Uma `structure` substitui a árvore gerada por um dos seus modelos, que é o jeito de construir algo que um gerador não consegue, e nada mais no bloco precisa ser escrito. Nomeie várias em `structures` e a muda escolhe uma a cada crescimento, de modo que um bosque não seja a mesma árvore repetida:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| Chave        | Obrigatória | Valor                    | Padrão                 | O que faz                                                                                                                                                                                         |
| ------------ | ----------- | ------------------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | não         | lista de nomes de blocos | nenhum                 | Sobre o que ela vai crescer                                                                                                                                                                       |
| `stages`     | não         | int                      | `2`                    | Estágios de crescimento até virar árvore                                                                                                                                                          |
| `chance`     | não         | int                      | `7`                    | 1 em N por tick aleatório                                                                                                                                                                         |
| `light`      | não         | 0 a 15                   | `9`                    | Nível de luz necessário                                                                                                                                                                           |
| `log`        | não         | nome de bloco            | `minecraft:oak_log`    | Bloco do tronco                                                                                                                                                                                   |
| `leaves`     | não         | nome de bloco            | `minecraft:oak_leaves` | Bloco das folhas                                                                                                                                                                                  |
| `height`     | não         | int                      | `4`                    | Altura do tronco                                                                                                                                                                                  |
| `vines`      | não         | booleano                 | `false`                | `true`: pendura videiras nas folhas. `false`: não pendura videiras                                                                                                                                |
| `structure`  | não         | `namespace:name`         | nenhum                 | Cresce neste modelo em vez de uma árvore gerada                                                                                                                                                   |
| `structures` | não         | lista                    | nenhum                 | Vários modelos nos quais crescer, um escolhido a cada crescimento. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para chances iguais. Substitui `structure` |

**Crescimento de árvores.** Dê à muda uma lista `trees` e ela não solta mais a sua árvore de uma vez. Depois dos próprios estágios, ela começa uma árvore que cresce alguns blocos por vez, até a forma final que você listar. Toda chave abaixo é opcional, e sem `trees` nenhuma delas é lida, então a muda funciona como antes. Com `trees` presente, `structure` e `structures` são ignoradas e o carregamento registra um aviso.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valor                                             | Padrão                                                                                                            | O que faz                                                                                                                                                                              |
| ------------------ | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` de um modelo                     | nenhum                                                                                                            | A forma final é o modelo, centralizado na muda como um `structure` acima, depois espelhado e girado em torno da sua coluna central. O tronco precisa ficar nessa coluna                |
| `turns`, `mirrors` | listas, como em `turns` e `mirrors` de um imprint | só `none`                                                                                                         | Sorteados uma vez quando a árvore começa. Só uma entrada `structure` os lê; nas outras eles registram um aviso                                                                         |
| `vanilla`          | `minecraft:<name>_sapling`                        | nenhum                                                                                                            | A forma final é a árvore que aquela muda do vanilla cresceria neste lugar, com as chances próprias do vanilla e a sua regra 2x2. Um id de outro mod é um erro e a entrada é descartada |
| `own`              | `true`                                            | nenhum                                                                                                            | A forma final é a árvore que a muda sorteada cresce sozinha. Um bloco seu usa a árvore gerada dele; uma muda do vanilla usa a dela, como com `vanilla`                                 |
| `inSteps`          | booleano                                          | `true` para `structure`, `vanilla` e `own` em muda do vanilla ou do RDPL; `false` para `own` em muda de outro mod | `true` faz a árvore crescer em passos. `false` coloca a forma inteira quando a árvore começa, então uma árvore de mod cresce como o mod a desenhou, a menos que você opte por passos   |
| `weight`           | int, 1 ou mais                                    | `1`                                                                                                               | A sua parcela no sorteio                                                                                                                                                               |

## Contêineres

*blocos e itens*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Configuração      | Tipo              | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------- | ----------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rows`            | int               | `3`      | Quantas fileiras de espaços, de 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `columns`         | int               | `9`      | Quantos espaços por fileira, de 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `lootTable`       | texto             | vazio    | Uma tabela de saque sorteada no bloco na primeira vez que algo alcança seu conteúdo, seja um jogador abrindo-o, um funil, um comparador ou a quebra do bloco, exatamente como um baú de masmorra é preenchido. Um contêiner colocado por um jogador nunca a sorteia. Vazio deixa o contêiner começar vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `chestModel`      | booleano ou texto | `false`  | `true` desenha como um baú com tampa que abre, com a arte do baú vanilla; um nome de textura como `mypack:entity/chest/strongbox` usa a sua própria folha de baú, tanto para o bloco colocado quanto para o item. `false` desenha como um bloco comum a partir de uma textura sua. Um bloco com modelo de baú também tem `opaque` como `false` por padrão, como um baú vanilla, de modo que a luz não é cortada no bloco e o baú não é desenhado escuro                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `facing`          | booleano          | `false`  | `true`: o bloco colocado vira a frente, o lado norte do modelo, para o jogador. Na 1.12.2 o seu arquivo blockstate precisa citar as variantes, como `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; nas versões posteriores o blockstate gerado gira o modelo, e o seu próprio arquivo também pode citar `facing`. As estruturas também o giram. Só para blocos; em um item, ou junto com `chestModel` ou `shulkerModel`, um erro é registrado                                                                                                                                                                                                                                                                                                                                                                                                            |
| `shulkerModel`    | booleano ou texto | `false`  | `true` desenha como uma caixa de shulker cuja tampa sobe e gira ao abrir, com os sons de abrir e fechar da caixa de shulker vanilla e a arte roxa vanilla; um nome de textura como `minecraft:entity/shulker/shulker_red`, ou sua própria folha no layout da vanilla, desenha essa no lugar, tanto para o bloco colocado quanto para o item. A caixa fica voltada para o lado do bloco onde foi colocada, como uma caixa de shulker vanilla, então fica em pé no chão, pendurada no teto e deitada contra a parede. Ela define `opaque` como `false` por padrão, como faz `chestModel`. Definir os dois desenha um baú e ignora `shulkerModel`, com uma linha de erro avisando. `false` desenha como definido em `chestModel`                                                                                                                                                                    |
| `guiTexture`      | texto             | vazio    | Sua própria imagem de fundo para a tela. Vazio desenha uma a partir da tela do baú vanilla, no tamanho que as fileiras e colunas exigirem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `guiWidth`        | int               | nenhum   | Largura da tela, desenhada a partir do canto superior esquerdo dessa imagem lida como uma folha de 256 por 256, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `guiHeight`       | int               | nenhum   | Altura da tela, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `keepContents`    | booleano          | `false`  | `true`: quebrar o bloco faz com que ele caia como um único item que guarda tudo o que tinha dentro, como uma caixa de shulker, e colocar esse item devolve tudo ao lugar. Ele cai como ele mesmo no lugar de qualquer lista `drops`, com qualquer ferramenta e também numa explosão, mantém o nome dado na bigorna e não empilha; um jogador no modo criativo que quebra um vazio não recebe nada. A dica do item mostra quantas pilhas ele guarda. Ele não entra em outro contêiner do pacote nem em um carregado, e um funil não consegue colocá-lo num bloco com `keepContents`, então nada fica aninhado; um item contêiner que já estava dentro cai quando o bloco é quebrado. Só para blocos. `false`: o conteúdo se espalha como antes                                                                                                                                                    |
| `ender`           | booleano          | `false`  | `true` abre o armazenamento próprio do jogador no lugar dos espaços do próprio contêiner, como um baú do Ender. Todo contêiner com `ender` em `true`, bloco ou item, segurado ou equipado em um espaço do Curios, abre esse mesmo armazenamento, e o que cada jogador põe nele é só dele, a não ser que `enderOwner` escolha outro armazenamento. O armazenamento é salvo com o mundo, um por jogador em todas as dimensões, e é mantido após a morte; tem até 108 espaços, e um contêiner mostra os primeiros `rows` × `columns` deles, então um menor deixa o resto fora de vista sem perdê-lo. `lootTable` e `keepContents` são ignorados nele, com uma linha de erro dizendo isso. Um funil ou um cano só consegue colocar itens nele se `enderAutomation` estiver `true`. `false`: o contêiner mantém os próprios espaços                                                                   |
| `enderAutomation` | booleano          | `false`  | Apenas em um bloco com `ender`. `true`: funis, canos e comparadores passam então a trabalhar com o armazenamento do jogador que colocou o bloco, esteja ele online ou não: colocam itens, retiram itens e leem o quanto está cheio, nos primeiros `rows` × `columns` espaços. Quem abre o bloco continua vendo o próprio armazenamento. Um bloco colocado por qualquer coisa que não seja um jogador, ou colocado antes de esta opção ser `true` em uma versão anterior, não tem dono e continua fechado à automação até ser quebrado e colocado de novo. Sem `ender`, ele é ignorado com uma linha de erro. `false`: funis, canos e comparadores não alcançam o armazenamento                                                                                                                                                                                                                   |
| `contentsLine`    | booleano          | `false`  | Só para itens: `true` acrescenta uma linha à dica do item, `Guarda 3 pilhas`, contando as pilhas que ele guarda, do jeito que um bloco com `keepContents` já faz. `false` não mostra essa linha no item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `enderChest`      | booleano          | `false`  | `true`, em um contêiner com `ender`, no máximo 27 espaços, `enderOwner` `player` e sem `enderAutomation`: abre o baú do fim vanilla do dono no lugar do depósito do próprio jogador, enquanto o dono está online. Em qualquer outro contêiner, é registrado no log e ignorado. `false`: abre o depósito do próprio jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `enderOwner`      | texto             | `player` | Em um contêiner com `ender`, de quem é o armazenamento que abre. `player`: o de quem o abre. `team`: um armazenamento compartilhado pela equipe de quem abre. `placer`: o armazenamento do jogador que colocou o bloco, para todos. Sem equipe, ou sem colocador como um item carregado, abre o armazenamento do próprio jogador que abre. Em um contêiner sem `ender` é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `tooltip`         | booleano          | `false`  | `true`: o item recebe linhas cinzas de tooltip sobre o contêiner: de qual jogador é o armazenamento do Ender que ele abre, em que se transforma ou com o que coloca ao ser lavado, os usos restantes e o slot do Curios, cada um só onde se aplica. Com `vanillaClients` ativado, nenhuma é mostrada. `false`: nenhuma linha assim                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `blacklist`       | lista de texto    | nenhum   | Itens que não podem ser colocados, como ids de item ou tags de item com `#`. Cliques, cliques com shift e funis os recusam. Itens de contêiner e caixas do tipo shulker que guardam o conteúdo já são sempre recusados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `uses`            | int               | `0`      | Em um item contêiner carregado, quantas vezes ele pode ser aberto. Cada abertura usa uma; no limite ele fica no inventário e recusa abrir. Uma barra mostra o que resta. `0` é ilimitado. Um bloco ignora isso, com uma linha de erro dizendo isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `wornOut`         | texto             | `keep`   | O que um contêiner carregado faz quando os `uses` acabam: `keep` fica e se recusa a abrir, `break` é gasto na última abertura. O conteúdo da loja do Ender nunca se perde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `washesTo`        | texto             | vazio    | Clique com o botão direito em um caldeirão com água usando este item e ele vira o item de nome `modid:item` aqui, mantendo o conteúdo, o nome e tudo o mais salvo nele. A água do caldeirão cai um nível, como acontece com uma armadura de couro, também no criativo. Os dois itens precisam dos mesmos `rows`, `columns` e `ender`, senão uma linha de erro avisa e nada é lavado. Agachado, isso não acontece. Vazio: o caldeirão não faz nada                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `placesAs`        | texto             | vazio    | Agache e clique com o botão direito em um bloco com este item e ele é colocado como o bloco de contêiner citado aqui, `modid:block`, com tudo o que está dentro e seu nome, e o item é gasto. O meta da própria pilha escolhe a variante de bloco de mesmo número. O bloco precisa de `keepContents` (ou `ender`, e então o item precisa de `ender` também) e dos mesmos `rows` e `columns`; caso contrário uma linha de erro avisa e o item não é colocado. Quebrar esse bloco solta de novo este item com o conteúdo, no lugar do item próprio do bloco. O desgaste do item (`uses`) fica no bloco colocado e volta com o item solto: cada abertura do bloco gasta um uso, nenhum no modo criativo, e no limite vale `wornOut`, em que `break` remove o bloco sem soltar nenhum item, só o conteúdo que ele guardava. Sem agachar, o item abre como antes. Vazio: o item não pode ser colocado |
| `rename`          | booleano          | `false`  | `true`: a tela do item ganha um pequeno botão `Aa` na barra de título. Ele abre uma tela de texto; Concluído dá nome ao item (até 35 caracteres, como faz a bigorna) e reabre a tela com o novo nome no título, e um nome vazio o limpa. Funciona com o item na mão, vestido em um slot do Curios ou `ender`. Precisa deste mod no cliente; um cliente sem ele nunca vê o botão. `false`: sem botão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornModel`       | booleano          | `false`  | `true`, com `curioSlot` definido: enquanto o item está vestido em um slot do Curios, ele é desenhado nas costas do usuário com o próprio modelo de item, para todos os jogadores, inclusive você na terceira pessoa. Só o primeiro desses itens vestido é desenhado, e nada é desenhado enquanto o usuário estiver invisível. Precisa deste mod no cliente; um cliente sem ele não vê nada nas costas e nada mais muda. `false`: nada é desenhado                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `curioSlot`       | texto             | vazio    | Somente para itens: o espaço do Curios em que ele pode ser equipado, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` ou qualquer espaço que outro mod adicione. Uma mochila normalmente usa `back`. Ignorado, sem afetar o resto do funcionamento do item, quando o Curios não está instalado. A chave `bauble` da 1.12.2 é lida como esta e aceita os nomes do Baubles: `amulet` vira `necklace`, `ring` dá dois espaços de anel, `belt`, `head`, `body` e `charm` mantêm seus nomes, e `trinket` serve em todos esses espaços. Qualquer outro nome deixa o item sem poder ser equipado, com uma linha de erro                                                                                                                                                                                                                                                                      |

Um bloco contêiner colocado pode mudar de tamanho conforme a variante. Aqui o bloco é de 3 por 9, a variante `big` é de 6 por 9 e a variante `wide` é de 3 por 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Chave     | Tipo | Padrão     | O que faz                                                                                                      |
| --------- | ---- | ---------- | -------------------------------------------------------------------------------------------------------------- |
| `rows`    | int  | o do bloco | Linhas desta variante quando colocada, de 1 a 9; outros valores são cortados para isso com uma linha de erro   |
| `columns` | int  | o do bloco | Colunas desta variante quando colocada, de 1 a 12; outros valores são cortados para isso com uma linha de erro |

Em uma variante de bloco só o tamanho pode mudar; qualquer outra chave é informada como desconhecida. Uma variante sem `container` mantém o tamanho do bloco, e um bloco sem `container` o ignora com uma linha de erro. O tamanho é lido quando o contêiner é colocado, aberto, melhorado ou posto no chão a partir de um item carregado; por isso o `placesAs` de um contêiner carregado precisa ter o mesmo tamanho de pelo menos uma variante do bloco, e uma variante só é colocada com esse item quando o tamanho dela combina. Uma melhoria para uma variante é recusada quando ela é menor que o contêiner sendo melhorado.

**Nove fileiras por doze é o teto**, o máximo que uma tela comporta. Um pacote que pedir mais é limitado a isso, com uma linha de erro avisando. Um aviso sobre a mais alta: uma tela de nove fileiras tem 276 pixels, e um monitor 1080 com escala de GUI `auto` dá 270, então o topo e a base são cortados em três pixels cada; com a escala 3 ela aparece inteira.

**A tela é desenhada, não distribuída.** Um contêiner de nove colunas ou menos e seis fileiras ou menos usa a tela do baú vanilla como está, então fica exatamente como um baú desse tamanho. Qualquer coisa maior é montada a partir da mesma imagem na hora de desenhar: a borda superior, uma fileira de espaços repetida até caber e a parte de baixo com o inventário do próprio jogador, de modo que um pacote pode pedir tamanhos que nenhuma tela vanilla cobre sem distribuir imagem própria. `guiTexture` substitui tudo isso quando um pacote quer sua própria aparência, e então `guiWidth` e `guiHeight` precisam informar o tamanho, ou a tela desenhada é usada e uma linha de erro avisa.

**O que o bloco faz.** Ele mantém seu conteúdo ao salvar e recarregar, solta-o ao ser quebrado, responde a um comparador de acordo com o quanto está cheio e guarda as fileiras e colunas com que foi criado, de modo que mudá-las depois no pacote deixa como estavam os contêineres que já existem em um mundo. Um item contêiner ou um bloco contêiner não pode ser colocado dentro de um contêiner. `chestModel` também lhe dá o som de abertura do baú e a animação da tampa; desativado, o bloco é desenhado a partir da própria textura como qualquer outro, então um caixote, um barril ou um armário funcionam.

**Um contêiner do Ender é um armazenamento por jogador.** Definir `ender` como `true` em um contêiner que já tem itens deixa esses itens onde estavam: um item os mantém fora de vista, eles reaparecem se `ender` for `false`, e um bloco os solta quando é quebrado. Nada do armazenamento viaja com o item, então uma mochila do Ender pode ser largada, perdida ou trocada sem que o conteúdo vá junto. Sem `enderAutomation`, um funil ainda pode retirar o que o bloco guardava antes de `ender` ser `true`, e um comparador lê essas sobras, não o armazenamento. Com a opção, o bloco guarda quem o colocou, e tudo o que um funil ou um cano move entra ou sai do armazenamento desse jogador, o mesmo que as bolsas dele e os outros blocos do Ender abrem.

**Colorindo um baú.** A folha do baú é uma textura comum, então um mapa de pixels pode recolorir a vanilla sem desenhar um pixel: use `extends` nela, dê-lhe um `tint` e então nomeie esse mapa em `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Um item contêiner é uma bolsa**, um item do tipo `container` com o mesmo bloco `container` contendo `rows` e `columns`; abra-a com o botão direito, e ela mantém o conteúdo ao trocar de mãos. Sem o objeto `container`, ela tem uma única fileira de nove. Dê-lhe `curioSlot` e, onde o Curios estiver instalado, ela vai nesse espaço e uma tecla a abre sem precisar tirá-la, `V` por padrão, redefinível em Resource Data Pack Loader nos controles. Pressioná-la de novo, com um contêiner equipado já aberto, passa para o próximo que você tiver equipado e volta ao primeiro no fim, de modo que vários equipados ao mesmo tempo ficam todos ao alcance. A tecla só aparece quando o Curios está presente, e tudo o mais sobre o item, o botão direito e seu inventário, funciona com ou sem ele. O fato de a bolsa poder ser equipada é escrito para você na tag do Curios para esse espaço.

**A tabela de saque é preenchida no primeiro uso**, não quando o bloco é colocado, o que a torna útil em uma estrutura: quem abrir primeiro recebe o sorteio, e um funil ou um comparador que a alcançar antes a sorteia da mesma forma. A mesma tabela pode ser usada por `lootTable` em uma forma de imprint ou em um terreno de vila, de modo que um pacote pode colocar esses contêineres por worldgen e abastecê-los do mesmo jeito.

**Qualquer item pode ser equipado.** `curioSlot` também é uma chave de item, não só de contêiner, então um anel, um colar ou um amuleto não precisa de contêiner. O item vai para esse espaço do Curios e, enquanto estiver nele, `wornEffects` e `wornAttributes` se aplicam a quem o usa. A chave `bauble` da 1.12.2 é lida como `curioSlot`.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

Uma entrada de `wornEffects` aceita `potion`, `amplifier`, `ambient` e `showParticles`, que aqui é `false`. Ela não tem `duration`: o efeito é mantido enquanto o item estiver equipado e some de um a dois segundos depois de tirado. Uma entrada de `wornAttributes` aceita `attribute`, `amount` e `operation`, em que `0` soma, `1` multiplica a base e `2` multiplica o total, e a alteração é removida junto com o item. Não há `uuid`: a alteração leva o nome do item, então dois itens iguais equipados ao mesmo tempo compartilham uma só alteração e não se acumulam. Ambos são lidos uma vez por segundo e nunca são salvos com o jogador.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Configuração   | Tipo             | Padrão   | O que faz                                                                                                                                                                                                                        |
| -------------- | ---------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | lista de objetos | nenhum   | As mudanças que este item pode fazer, cada uma com um `fromBlock` e um `toBlock`. Vale a primeira entrada cujo `fromBlock` combina                                                                                               |
| `fromBlock`    | texto            | nenhum   | O bloco de contêiner em que o item atua                                                                                                                                                                                          |
| `fromItem`     | texto            | nenhum   | O item de contêiner carregado em que o caminho trabalha, como um id de item como `mypack:backpack`. Use com `toItem`, no lugar de `fromBlock` e `toBlock`                                                                        |
| `toItem`       | texto            | nenhum   | O item de contêiner em que ele se torna, escrito do mesmo jeito. Precisa ter pelo menos tantos slots                                                                                                                             |
| `toBlock`      | texto            | nenhum   | O bloco de contêiner em que ele se transforma. Precisa ter pelo menos tantos espaços quanto o original                                                                                                                           |
| `consume`      | booleano         | `true`   | `true`: gasta um item por melhoria. Um jogador no modo criativo nunca gasta nenhum. `false`: uma melhoria não gasta item                                                                                                         |
| `unopenedLoot` | texto            | `refuse` | O que fazer com um contêiner cujo saque ainda não foi sorteado. `refuse` pede ao jogador que o abra primeiro; `carry` leva junto a tabela de saque pendente, que então é sorteada na primeira vez que o contêiner maior é aberto |

Cada entrada de `paths` também pode definir estas configurações, que decidem como o conteúdo se move.

| Configuração do caminho | Tipo             | Padrão      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`              | texto            | `container` | O que o caminho move. `container` é a troca entre dois contêineres deste carregador; `slots` move os itens pelo inventário, então funciona com qualquer bloco de armazenamento de qualquer mod; `nbt` mantém intactos os dados salvos da entidade do bloco, para dois blocos que salvam do mesmo jeito. A regra de espaços de `toBlock` vale em `container` e em `slots`, a menos que `fewerSlots` seja `fit` |
| `linked`                | texto            | `refuse`    | Em um caminho `slots`, o que fazer com um baú duplo ou com qualquer bloco que divide seu armazenamento com outro. `refuse` o recusa; `half` melhora só o bloco clicado. Um caminho `nbt` sempre o recusa                                                                                                                                                                                                      |
| `fewerSlots`            | texto            | `refuse`    | Em um caminho `slots`, se um destino com menos espaços do que o bloco antigo mostra é aceito. `refuse` o recusa; `fit` acomoda os itens nos espaços que há e ainda recusa se nem todos couberem                                                                                                                                                                                                               |
| `strict`                | booleano         | `true`      | `true`: em um caminho `slots`, recusa o que não consegue mover com exatidão: um fluido, inclusive combustível que um bloco guarda só nos dados salvos, e um bloco cujos espaços mostram itens diferentes dos que ele salva. `false`: move o que os espaços mostram                                                                                                                                            |
| `state`                 | texto            | `carry`     | Em um caminho `slots` ou `nbt`, o estado do bloco novo. `carry` mantém a direção, o eixo, a rotação e o alagamento do antigo onde o novo os tem; `named` dá a ele o estado escrito em `toBlock`, onde os colchetes depois do nome trazem suas propriedades, como em `mypack:iron_chest[facing=north]`. Um `toBlock` com colchetes é sempre tomado como está escrito                                           |
| `advancement`           | texto            | vazio       | Um avanço que o jogador precisa ter conquistado para usar este caminho. Sem ele, a barra de ação avisa e o item é mantido                                                                                                                                                                                                                                                                                     |
| `gate`                  | nome da passagem | vazio       | Uma [passagem](06-the-world-1.md#passagens) que precisa estar aberta para o jogador usar este caminho. Uma passagem fechada o recusa e mantém o item                                                                                                                                                                                                                                                          |

**O que se mantém.** Cada item continua no mesmo número de espaço, junto com a direção, o nome personalizado e a trava. Um destino com mais colunas mostra os mesmos itens em outro arranjo, porque os espaços são contados da esquerda para a direita e de cima para baixo. Uma tabela de saque definida no destino é ignorada em um contêiner que já tem conteúdo. Um caminho corresponde apenas ao id do bloco, sem metadados. O destino assume seu estado padrão, com a direção copiada.

**Segurando o item.** Segure o item na mão principal e clique com o botão direito no contêiner. Um item na mão secundária só funciona ao agachar com a mão principal vazia. No modo aventura, a tela do contêiner abre, o kit é mantido e não há troca.

**Quando ele recusa.** O item é mantido e a barra de ação diz o motivo: contêiner errado, destino menor, outra pessoa com ele aberto, saque ainda não sorteado ou terreno que o jogador não pode alterar. Os baús vanilla e o armazenamento de outros mods abrem normalmente.

**Outros armazenamentos.** Um caminho `slots` tira os itens pelo inventário e os coloca no bloco novo, então o bloco antigo pode ser um baú vanilla, um barril ou o armazenamento de outro mod, e o novo também. Um caminho `nbt` leva os dados salvos como estão. Isso só é seguro entre dois blocos que salvam do mesmo jeito, por isso a melhoria testa o bloco novo antes e recusa se ele não guardaria o que recebe. As chaves que não têm efeito em um caminho são citadas no registro: `linked`, `fewerSlots`, `strict` e `state` em um caminho `container`, `linked` e `fewerSlots` em um caminho `nbt`.

**O que o jogador vê.** Uma recusa aparece na barra de ação e o item é mantido: "Alguém está com esse contêiner aberto", "Dois blocos compartilham este armazenamento" para um baú duplo sem `linked: half`, e "Há algo lá dentro que não pode ser movido". A última vale para um caminho estrito que encontra um fluido, para um bloco cujo conteúdo não pode ser todo retirado ou devolvido e para um destino que não consegue guardar o que havia dentro. Um contêiner cujo saque ainda não foi sorteado é recusado em qualquer caminho, a menos que `unopenedLoot` seja `carry`. Levar junto uma tabela pendente exige um destino que também guarde uma tabela de saque e, em um caminho `slots`, um bloco que ainda não tenha itens.

**O que o registro diz.** Quando os itens carregam, o registro cita um caminho que nunca pode funcionar: um `fromBlock` ou `toBlock` que não é um contêiner (em um caminho `container`), um bloco que se transforma nele mesmo, um `toBlock` com menos espaços (entre os contêineres deste carregador), um bloco que não guarda nada, um bloco que são dois blocos e por isso nunca funciona, e um bloco desconhecido, que faz a entrada ser ignorada. Um caminho sem `fromBlock` ou sem `toBlock` é ignorado.

## Tipos de espaço do Curios

*itens*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

Um arquivo aqui adiciona um tipo de espaço do Curios, ou remodela um que o Curios já tem, e um item o nomeia em `curioSlot`. O nome do arquivo é o id do espaço, então `gem.json` é o espaço `gem`. Os jogadores veem o nome dele pela chave lang `curios.identifier.gem`, e o ícone do quadro vazio é a textura em `assets/<namespace>/textures/slot/<name>.png`. A versão da 1.12.2 não tem essa pasta, porque os espaços do Baubles são fixos.

| Chave          | Obrigatória | Valor                                              | Padrão             | O que faz                                                                                      |
| -------------- | ----------- | -------------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------- |
| `size`         | não         | int                                                | `1`                | Quantos quadros o espaço tem                                                                   |
| `order`        | não         | int                                                | o do Curios        | Onde o espaço fica na tela do Curios, o menor primeiro                                         |
| `icon`         | não         | `namespace:name`                                   | nenhum             | O ícone do quadro vazio, de `textures/slot/<name>.png` nesse namespace                         |
| `cosmetic`     | não         | booleano                                           | `false`            | `true`: adiciona um quadro cosmético para cada quadro do espaço. `false`: não adiciona nenhum  |
| `dropRule`     | não         | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | o do Curios        | O que acontece com os itens nele quando quem os usa morre                                      |
| `renderToggle` | não         | booleano                                           | o do Curios        | `true`: o espaço tem o botão que esconde o que está equipado nele. `false`: não tem esse botão |
| `entities`     | não         | lista de ids de entidades                          | `minecraft:player` | Quais entidades recebem o espaço                                                               |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

E seu blockstate, `assets/mypack/blockstates/village_bell.json`, com chaves `attachment` e `facing`:

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Configuração    | Tipo        | Padrão                             | O que faz                                                                                                                                                                                       |
| --------------- | ----------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano    | `true`                             | `true`: desenha a parte oscilante a partir de um arquivo de modelo próprio e a balança quando o sino toca. `false`: desenha o sino inteiro a partir dos modelos do blockstate, sem nada animado |
| `sound`         | nome de som | `minecraft:block.note_block.bell`  | Tocado quando o sino soa. Vazio toca em silêncio                                                                                                                                                |
| `resonateSound` | nome de som | `minecraft:block.note_block.chime` | Tocado quando o sino ressoa porque há invasores por perto. Vazio ressoa em silêncio                                                                                                             |

**Ele fica pendurado como o sino do próprio jogo.** Colocado sobre um bloco, fica no chão, virado para onde você olha; sob um bloco, pende do teto; contra uma parede, pende dessa parede, e entre duas paredes quando o lado oposto também é sólido. Cai quando o que o sustenta some, e um sino entre duas paredes vira um sino de parede única quando uma delas desaparece. Sua caixa de colisão segue a do vanilla para cada um dos quatro, então `bounds` não é lido.

**O que o faz tocar.** Usar o lado do corpo, abaixo da viga: um sino de chão nas duas faces que a viga atravessa, um sino de parede nas duas faces ao lado da parede, um sino de teto em qualquer lado. O topo, a base e qualquer coisa acima do corpo não fazem nada. Um sinal de redstone o faz tocar uma vez ao ligar, e uma flecha, uma bola de neve ou qualquer outro projétil o faz tocar ao atingir um lado que uma mão alcançaria. O corpo balança para longe do lado em que foi atingido por dois segundos e meio; a redstone o balança no sentido para onde o sino aponta.

**O que um toque faz.** Aldeões a até 32 blocos o ouvem e correm para casa para se esconder por quinze segundos, como o sino do próprio jogo os manda fazer. Quando um invasor está a até 32 blocos, o sino ressoa um quarto de segundo depois do toque, e dois segundos depois todo invasor a até 48 blocos brilha por três segundos, com partículas coloridas ao lado do sino, do lado em que cada um está. Um invasor é qualquer coisa enviada por uma [invasão](08-game-modes.md#invasões), mais os illagers e bruxas do próprio jogo. Um sino deste tipo é um sino de vila para toda invasão: ele toca a cada onda que chega, sem precisar ser nomeado em `bell` na invasão.

**Os modelos.** Um sino é indexado por `attachment` e `facing`, dezesseis estados no total, e `powered` fica fora das chaves. Com `swing` `true`, esses modelos desenham apenas a armação, e a parte oscilante é um arquivo de modelo próprio, `<namespace>:block/<name>_body`: o mod o carrega por esse caminho e o renderizador o desenha, então o nome não é seu para escolher e nunca aparece no blockstate. Ele é modelado no espaço do bloco onde o corpo repousa e inclina em torno do ponto a meio bloco para dentro e três quartos de bloco para cima, como o do vanilla. Com `swing` definido como `false` não há modelo de corpo, e os dezesseis modelos de armação desenham o sino inteiro. O modelo de item escrito para a mão desenha a armação e o corpo juntos, então o sino aparece inteiro na mão; distribua `models/item/<name>.json` para desenhá-lo de outro jeito.

**A oscilação é desenhada pelo cliente.** Um toque chega aos jogadores como um evento de bloco, então um servidor dedicado balança o sino para todos que têm este mod, e um jogador sem ele apenas ouve o sino. Sons, ressonância e brilho acontecem todos no servidor.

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Configuração       | Tipo                     | Padrão                            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ------------------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | nome de som              | `minecraft:block.beacon.activate` | Toca junto da rota quando um jogador a adiciona à sua lista. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `travelSound`      | nome de som              | `minecraft:block.portal.travel`   | Toca nas duas pontas quando um jogador viaja. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `names`            | lista de textos          | vazio                             | Nomes das rotas colocadas. Cada uma pega um nome da lista conforme sua posição, sempre o mesmo, a menos que tenha sido nomeada de outro jeito. Com uma lista de um nome, todas o recebem                                                                                                                                                                                                                                                                                                                                                   |
| `allow`            | lista de ids de dimensão | vazio                             | As únicas dimensões em que esta rota funciona e cujas rotas ela lista. Vazio permite todas as dimensões                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `deny`             | lista de ids de dimensão | vazio                             | Dimensões em que esta rota não funciona e cujas rotas ela não lista. Vence `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `crossDimension`   | verdadeiro ou falso      | `true`                            | `true`: o menu lista rotas em todas as dimensões. `false`: o menu lista apenas as rotas da mesma dimensão                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gate`             | nome de passagem         | vazio                             | Uma [passagem](06-the-world-1.md#passagens) que o jogador precisa ter aberto para ativar esta rota, abrir o menu dela e viajar até ela. Sem ela, a parada aparece bloqueada. Indique a mesma passagem em todas as rotas de uma rede para bloquear a rede inteira. Vazio não exige nenhuma                                                                                                                                                                                                                                                  |
| `network`          | texto                    | vazio                             | O grupo a que esta rota pertence. Uma rota só lista e só viaja para rotas da própria rede, e o menu omite as demais. Vazio é a rede padrão compartilhada                                                                                                                                                                                                                                                                                                                                                                                   |
| `global`           | verdadeiro/falso/texto   | `false`                           | Com `true`, todo jogador vê esta rota no menu sem ativá-la. Com `"toggle"`, ela mantém o próprio `scope`, e quem a colocou ou um operador pode trocá-la para global e de volta pelo menu, veja Trocando o escopo. Caso contrário, o jogador vê só as que ativou                                                                                                                                                                                                                                                                            |
| `scope`            | texto                    | `player`                          | Quem compartilha as paradas: `player` guarda uma lista por jogador, `team` compartilha o que um membro ativa com a equipe toda (uma equipe é um lado da pasta `<namespace>/teams` do pacote; os jogadores entram nele se constarem em seu `players`, com `/rdplserver team join <nome>` a menos que o lado defina `joinable` como false, com `/rdplserver team join` sozinho no menor lado com `balance`, ou pelo sorteio de `picks`, veja [Equipes](08-game-modes.md#quem-entra)), `global` como acima. Sem equipe vale uma lista pessoal |
| `tall`             | verdadeiro ou falso      | `false`                           | `true`: com dois blocos de altura, como uma porta. `false`: com um bloco de altura. Veja [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                                                                                                                       |
| `facing`           | verdadeiro ou falso      | `false`                           | `true`: fica voltada para o jogador que a coloca, e os viajantes chegam por esse lado. `false`: não é virada para quem a coloca, e os viajantes não chegam por um lado que ela encara. Veja [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                    |
| `activateParticle` | nome de partícula        | vazio                             | Partículas mostradas na rota quando um jogador a adiciona à lista, como `minecraft:portal`. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `travelParticle`   | nome de partícula        | vazio                             | Partículas mostradas onde o jogador sai e onde chega. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `carry`            | objeto                   | nenhum                            | O que acompanha o jogador. Veja [Levar junto](#levar-junto)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `cost`             | objeto                   | grátis                            | Quanto custa uma viagem, veja as tabelas abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `menu`             | objeto                   | veja [Menu](#menu)                | A ordem inicial do menu de viagem e os ícones dos seus botões, veja a tabela do menu abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                |

### Custos

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| Chave       | Tipo                | Padrão  | O que faz                                                                                                                              |
| ----------- | ------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | número inteiro      | `0`     | Preço fixo de cada viagem                                                                                                              |
| `perBlocks` | número inteiro      | `0`     | Soma um para cada `perBlocks` blocos de distância iniciados. `0` não soma nada. Em viagens entre dimensões, a distância conta como `0` |
| `dimension` | número inteiro      | `0`     | Somado quando a viagem cruza dimensões                                                                                                 |
| `max`       | número inteiro      | `0`     | Preço máximo desta parte. `0` significa sem limite                                                                                     |
| `points`    | verdadeiro ou falso | `false` | Só em `xp`. `true`: o preço é em pontos de experiência. `false`: o preço é em níveis                                                   |
| `id`        | nome de item        | vazio   | Só em `item`. Nome de registro do item usado no pagamento                                                                              |

**Espera.** A espera começa quando o jogador chega. Ela é salva no jogador como o momento do jogo em que a próxima viagem é permitida, então sobrevive a uma reinicialização, e a dica de cada parada mostra os segundos que faltam. `/rdplserver portway cooldown` a define ou a apaga.

### Usar uma rota

**Uso.** Clicar com o botão direito em uma rota adiciona a parada (dimensão e posição) à lista própria daquele jogador, salva no jogador. Uma parada já conhecida avisa que já está na lista. Depois o menu de viagem se abre. O jogador que não abriu o `gate` da rota, ou que está em uma dimensão que a rota exclui, é avisado e o menu fica fechado.

**Trocando o escopo.** Em uma rota com `"global": "toggle"`, o botão de escopo na parte de baixo do menu troca só aquela rota entre o próprio `scope` (`player` ou `team`) e global. Só o jogador que a colocou e os operadores veem o botão; uma rota que nenhum jogador colocou, como uma gerada pelo mundo, por um template de estrutura ou por `/setblock`, responde apenas aos operadores. O servidor confere cada clique. A troca é gratuita e não tem tempo de espera. As listas guardam o que já aprenderam e não são copiadas nem apagadas, e voltar ao escopo original tira a rota da lista global. Os limites `allow`, `deny` e `crossDimension`, a `network`, a passagem e o custo continuam valendo para a parada como antes. A escolha é salva na entidade de bloco da rota e não vem no item que ela deixa cair. `"toggle"` é ignorado com um aviso em um item de rota e em uma rota cujo `scope` já é `global`.

### Nomes das paradas

**Nomes.** Uma rota mostra o primeiro destes que tiver: um nome próprio, um nome de `names` ou sua dimensão e posição. Ela tem nome próprio quando o item foi renomeado numa bigorna antes de ser colocado, ou quando um template de estrutura ou `/setblock` dá à sua entidade de bloco o texto `Name`. Um nome tirado de `names` nunca é salvo, então editar a lista renomeia as rotas já colocadas. Não existe tela para renomear.

**Marcadores e gêmeas.** Um nome de `names` pode conter `{biome}`, que vira o nome do bioma em que a rota está, como `Dark Forest`. Quando duas paradas no menu de um jogador têm o mesmo nome, cada uma mostra a própria posição depois dele, como em `Portão Norte (12, 64, -30)`, e também a dimensão se estiverem em dimensões diferentes.

### Menu

**O menu.** Lista as paradas próprias do jogador, as globais e as da equipe numa só lista, na ordem que ele escolheu com o botão de ordenação: a mais próxima (primeiro as da dimensão atual, da mais próxima para a mais distante, depois as das outras dimensões por id), de A a Z pelo nome (as sem nome por último, pela posição) ou a mais recente encontrada (as encontradas antes desta versão por último). As paradas que `allow`, `deny` ou `crossDimension` excluem ficam de fora, e as de outra `network` também. Uma parada cujo `gate`, ou cuja dimensão, é fechado por uma [passagem](06-the-world-1.md#passagens) que o jogador não abriu, aparece como uma barreira marcada como bloqueada, e escolhê-la mostra a recusa. A dica de cada parada informa quanto a viagem custaria a esse jogador e os segundos de espera que faltam.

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
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` deixa a rota com dois blocos de altura, como uma porta. Para colocá-la é preciso ter espaço em cima, ela coloca as duas metades, e quebrar qualquer uma remove as duas e solta uma única rota. A parada é a metade de baixo, e usar a de cima equivale a usar a de baixo. `facing` a vira para o jogador que a coloca, a gira e a espelha com um template de estrutura e faz os viajantes chegarem pelo lado para o qual ela está voltada, olhando na mesma direção.

O blockstate é indexado por `facing` (`north`, `east`, `south`, `west`) onde a rota tem orientação e por `half` (`lower`, `upper`) onde é alta, juntos nessa ordem, como em `facing=north,half=lower`. O RDPL escreve esse blockstate para você quando o pacote não o tem. Um template de estrutura guarda as duas metades de uma rota alta, como faz com uma porta. Um pacote que traz o próprio blockstate para uma rota alta também precisa trazer `models/item/<name>.json` para o item, já que o RDPL não deriva nenhum modelo de item do blockstate de um pacote.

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

Definir um bloco ou item o registra. A aparência dele é um conjunto de arquivos de recursos nas mesmas pastas e no mesmo formato que o jogo usa, sob o seu próprio namespace, e nesta versão a maioria deles é escrita para você.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Distribua uma textura e o resto é gerado.** Para todo bloco cujo blockstate o pacote não distribui, o mod escreve o blockstate e os modelos de que o tipo precisa, apontando para `textures/block/<name>.png`, onde `<name>` é a chave da variante, e para todo item sem `models/item/<name>.json`, um modelo de item apontando para `textures/item/<name>.png`. Um bloco sem textura nem modelo próprio toma emprestada a aparência de `modelBlock`, pedra por padrão, então nada nunca é renderizado como o quadrado roxo e preto. Distribua um `blockstates/<name>.json` seu e o mod não gera nada para esse bloco e usa o seu; o mesmo vale para `models/item/<name>.json`.

| Tipo                                                       | Arquivos de textura que procura                                                                          | Gerado a partir de                                                                                                                                                                                                                       |
| ---------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                       | `<name>`, com `<name>_top` e `<name>_bottom` para as faces de cima e de baixo onde o pacote as distribui | `cube_all`, ou `cube_bottom_top` quando há uma textura de topo ou de base                                                                                                                                                                |
| `flower`, `sapling`, `cane`, `leaves`, `container` sem baú | `<name>`                                                                                                 | `cube_all`, `cross` ou `leaves`                                                                                                                                                                                                          |
| `log`, `pillar`                                            | `<name>` para o lado, `<name>_top` para as pontas                                                        | `cube_column`                                                                                                                                                                                                                            |
| `carpet`                                                   | `<name>`                                                                                                 | o `carpet` do jogo, com a textura como `wool`, nunca um cubo inteiro                                                                                                                                                                     |
| `slab`                                                     | `<name>`                                                                                                 | `slab`, `slab_top` e um duplo `cube_all`                                                                                                                                                                                                 |
| `stairs`                                                   | `<name>`                                                                                                 | `stairs`, `inner_stairs`, `outer_stairs`, os quarenta estados escritos por extenso                                                                                                                                                       |
| `fence`                                                    | `<name>`                                                                                                 | `fence_post` e `fence_side` como multipart, e `fence_inventory` para a mão                                                                                                                                                               |
| `wall`                                                     | `<name>`                                                                                                 | os modelos de poste e lado do muro como multipart, e `wall_inventory` para a mão                                                                                                                                                         |
| `pane`                                                     | `<name>` para o painel, `<name>_top` para a borda                                                        | os cinco modelos de painel de vidro como multipart                                                                                                                                                                                       |
| `door`                                                     | `<name>_top` e `<name>_bottom`, ou `<name>` para ambos                                                   | os oito modelos de porta e seus trinta e dois estados                                                                                                                                                                                    |
| `trapdoor`                                                 | `<name>`                                                                                                 | os três modelos orientáveis de alçapão                                                                                                                                                                                                   |
| `fence_gate`                                               | `<name>`                                                                                                 | os quatro modelos de portão, fechado e aberto, em um muro e fora dele                                                                                                                                                                    |
| `ladder`, `vine`, `torch`                                  | `<name>`                                                                                                 | o modelo do próprio jogo para cada um                                                                                                                                                                                                    |
| `bell`                                                     | `<name>`                                                                                                 | as armações de sino do próprio jogo como `<name>_floor`, `<name>_ceiling`, `<name>_wall` e `<name>_between_walls`, o `pack_bell_body` do mod como `<name>_body`, e um blockstate de dezesseis estados `attachment` e `facing` sobre eles |
| `crop`                                                     | `<name>_stage0` até `<name>_stage<maxAge>`, ou `<name>` para todos                                       | um modelo `crop` por estágio, com `age=0` a `7` mapeado neles                                                                                                                                                                            |
| `crop` com `tall`                                          | para cada parte `<name>_part<n>_stage0` até `<name>_part<n>_stage7`, ou as texturas da base              | um modelo `crop` por idade em cada bloco de parte, com `age=0` a `7` mapeado nelas                                                                                                                                                       |
| `flower` com `tall`                                        | `<name>_part<n>`, ou a textura da base                                                                   | um modelo `cross` em cada bloco de parte                                                                                                                                                                                                 |
| `portal`                                                   | `<name>`, ou a do portal do Nether                                                                       | `cube_all` para um bloco `fullCube`, como um bloco de portal é na 1.12.2; três lajes de portal, uma por eixo, para um que não seja, como o portal de moldura de uma dimensão                                                             |
| `banner`                                                   | sua própria folha, veja [Estandartes](#estandartes)                                                      | o modelo de estandarte do jogo                                                                                                                                                                                                           |
| `container` com `chestModel`                               | a folha de baú nomeada em `chestModel`                                                                   | o modelo `pack_chest` do mod                                                                                                                                                                                                             |

Toda textura é procurada em `textures/block/`, e o nome é a chave da variante, então um bloco registrado como `ruby_ore` quer `textures/block/ruby_ore.png` e nada mais precisa ser escrito. Um bloco cujo item é desenhado plano, uma porta, uma escada, uma tocha, uma muda, uma flor, uma cana, uma videira ou um painel, usa `textures/item/<name>.png` na mão quando existe e a textura do bloco quando não existe.

**Itens** usam `textures/item/<name>.png` e um modelo `item/generated` gerado, ou `item/handheld` para uma ferramenta. Distribua `models/item/<name>.json` para desenhá-lo de outro jeito.

**Fluidos** não precisam de modelo algum; um é gerado a partir das texturas `still` e `flow`.

**Um bloco com várias variantes são vários blocos.** Cada chave em `variants` é registrada por conta própria, então cada uma tem seu próprio blockstate, seus próprios modelos e suas próprias texturas, nomeados conforme a chave. Não existe blockstate compartilhado com uma propriedade `blocks`, e nada em um blockstate precisa dizer qual variante ele é: `blockstates/ruby_ore.json` é o do minério de rubi, e `blockstates/deep_ruby_ore.json` é o do profundo.

### Escrevendo os seus

*modelos, blockstates e texturas*

Tudo o que é gerado pode ser substituído. Um blockstate distribuído pelo pacote é usado como está, no formato do próprio jogo: o `variants` do vanilla indexado pelas propriedades do bloco, ou `multipart`. As propriedades são as do próprio jogo para cada tipo: `axis` em um tronco, `type` em uma laje, `facing`, `half` e `shape` em escadas, `facing`, `half`, `hinge` e `open` em uma porta, `facing`, `half` e `open` em um alçapão, `facing`, `in_wall` e `open` em um portão, `age` em uma plantação e em uma cana, `stage` em uma muda, `north`, `east`, `south`, `west` em uma cerca ou um painel, com `up` acrescentado em um muro e em uma videira, `rotation` em um estandarte de chão e `facing` em um de parede, `axis` em um portal, `facing` em um portway que define `facing`, e `half` em um que define `tall`, `attachment` e `facing` em um sino, com `powered` fora das chaves. Um bloco `basic`, `ore`, `falling`, `leaves`, `flower` ou `container`, ou um portway que não define nenhum dos dois, tem um único estado, com a chave `""`.

Aponte os modelos para os pais que recebem texturas, não para os vanilla já prontos: `cube_all` recebe um `all`; `cube_column` um `end` e um `side`; `cross` um `cross`; os pais de escadas `bottom`, `top` e `side`; `fence_post` e `fence_side` um `texture`; `template_wall_post` e `template_wall_side` um `wall`; os modelos de painel de vidro um `pane` e um `edge`; os pais de porta um `top` e um `bottom`; `template_orientable_trapdoor_*` e `template_fence_gate*` um `texture`; `template_torch` um `torch`; `crop` um `crop`; `vine` e `ladder` o próprio nome. Um modelo que nomeia um modelo vanilla pronto, como `oak_door_bottom_left`, herda junto as texturas do vanilla, diga o que disser o blockstate.

### Estandartes

*modelos, blockstates e texturas*

Um estandarte é o único tipo em que a forma do bloco e a forma do modelo se separam, então vale detalhá-lo por completo.

**Ele registra dois blocos.** Uma definição dá o estandarte de chão com o seu nome e um segundo bloco chamado `<name>_wall` para o de parede. Ambos precisam de blockstate; só o de chão recebe um item, e esse item decide qual dos dois coloca: de chão quando você clica no topo de um bloco e de parede quando clica em um lado. Você nunca coloca o bloco de parede diretamente, e ele não precisa de item próprio.

**O de chão gira em dezesseis avos.** Sua propriedade é `rotation`, de `0` a `15`, porque um estandarte gira em dezesseis avos e não em quartos. O `y` de um blockstate só aceita 0, 90, 180 e 270, então cada rotação aponta para um pequeno modelo próprio que toma o seu modelo de estandarte como pai e o gira com um `transform`:

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

…e assim por diante até `15`, cada um `-22.5` graus além do anterior. O sinal corresponde ao dos estandartes do próprio jogo, que giram pelo negativo da rotação. Construa o modelo virado para o sul, já que é para onde um estandarte colocado por um jogador olhando para o sul acaba apontando. O bloco de parede é um blockstate comum com as quatro entradas usuais de `facing` em 0, 90, 180 e 270, já que não há nada fracionário nele. O blockstate Forge de um pacote 1.12.2 é transformado exatamente nisto quando o pacote é convertido.

**O modelo tem quase dois blocos de altura.** Um estandarte ocupa um bloco para colocação e colisão, mas é desenhado bem fora dele, e um modelo que termina no topo do próprio bloco parece atrofiado. As proporções do vanilla, em dezesseis avos de bloco, vale copiá-las exatamente:

| Parte           | De     | Até     |
| --------------- | ------ | ------- |
| Poste           | `0`    | `28`    |
| Travessa        | `28`   | `29.33` |
| Pano            | `2.67` | `29.33` |
| Largura do pano | `1.33` | `14.67` |
| Pano de parede  | `-13`  | `13.67` |

Então um estandarte de chão chega a `29.33`, quase dois blocos, e um estandarte de parede pende treze dezesseis avos *abaixo* do bloco que o segura. Os elementos do modelo podem ir de `-16` a `32`, então ambos cabem. A forma de parede não tem poste nem travessa, só pano.

**O pano tem o dobro da altura da largura, e sua textura também precisa ter.** Essa face mede `13.33` por `26.67`. Mapeie uma textura quadrada nela e o desenho é espremido à metade da altura. As texturas de bloco não podem ter o dobro da altura da largura, já que qualquer coisa não quadrada é lida como animação, então o jeito de contornar é uma folha quadrada maior com o pano em parte dela: um arquivo de 32×32 contendo o pano como uma região de 16×32, endereçada como `"uv": [0, 0, 8, 16]`, com as faixas do poste e da travessa no espaço ao lado. As coordenadas UV sempre vão de 0 a 16, qualquer que seja a resolução do arquivo, então os mesmos números funcionam em qualquer tamanho.

**O item dele quer um modelo próprio.** Um item que herda um modelo tão alto vai estourar para fora do seu espaço na escala usual de bloco, então dê a `models/item/<name>.json` um bloco `display` próprio, com a escala reduzida e o conjunto todo transladado de volta para dentro do quadro.

**Sem blockstate, é desenhado a partir de uma folha.** Um estandarte cujo pacote não distribui blockstate recebe um gerado, e o renderizador de estandartes do jogo o desenha na forma do estandarte vanilla a partir da folha em `textures/entity/banner/<name>.png`, organizada como a do estandarte vanilla. Isto é um acréscimo desta versão; os blocos de chão e de parede decidem isso cada um pelo seu próprio blockstate.

**Não há cores nem padrões nele.** Um estandarte de pacote não tem uma lista de camadas como os estandartes vanilla. O desenho é a textura, do mesmo modo que a aparência de uma porta é a sua textura, e uma definição é um estandarte. Tingi-lo e empilhar padrões nele não é algo que um pacote consiga alcançar.

**Ele usa o `material` que você der.** Um estandarte de pedra é minerado com picareta como a pedra que diz ser.

### Texturas escritas como mapas de pixels

*modelos, blockstates e texturas*

Uma textura pode ser um arquivo JSON em vez de um PNG. Coloque-o onde o PNG iria, com `.json` no fim do nome inteiro, de modo que `textures/block/panel.png.json` responde a toda requisição por `textures/block/panel.png`. Nada mais muda: os modelos apontam para `mypack:block/panel` como sempre, e o atlas, os mipmaps e um `.mcmeta` de animação funcionam, porque o que o jogo recebe ainda é um PNG. O pacote de exemplo não distribui nenhum PNG; toda textura nele é um mapa. Camadas comprimidas são mapas de pixels que o RDPL gera na memória a partir da textura base, e um PNG do pacote no caminho de textura da camada substitui o gerado.

```json
{
  "extends": "mypack:textures/block/panel_template",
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
| `size`    | sim, ou herdado | `larguraxaltura`         |        | Quantos pixels de largura e de altura                                         |
| `rows`    | sim, ou herdado | lista de textos          |        | Um texto por fileira de pixels, um caractere por pixel, de cima para baixo    |
| `palette` | sim, ou herdado | objeto                   |        | Um caractere para uma cor, `#RRGGBB` ou `#AARRGGBB`                           |
| `extends` | não             | outro mapa de pixels     |        | O mapa a partir do qual este começa                                           |
| `tint`    | não             | objeto com `from` e `to` |        | Recolore tudo o que foi herdado ao longo de uma rampa entre duas cores        |
| `notes`   | não             | objeto                   |        | Um caractere para uma linha dizendo para que serve, herdada e nunca desenhada |

**Não há nome a declarar.** O próprio caminho do arquivo é o seu nome, exatamente como o de um PNG, então um mapa em `assets/mypack/textures/block/panel.png.json` é `mypack:block/panel` em um modelo, e um mapa em `assets/mypack/textures/item/gem.png.json` é `mypack:item/gem` em um modelo de item. Nada aponta para um mapa de pixels de forma especial; um bloco ou um item nomeia sua textura como sempre fez e nunca fica sabendo qual dos dois recebeu. Isso também significa que as pastas de blocos e de itens continuam separadas, como para PNGs: `textures/block/gem.png.json` e `textures/item/gem.png.json` são duas texturas diferentes e são guardadas em cache como dois arquivos diferentes.

**Qualquer tamanho que você quiser**, até 4096 de cada lado, e os dois lados não precisam coincidir. `16x16` é uma face de bloco comum, `16x32` é o tipo de faixa alta que a metade de uma porta ou uma animação pede. O tamanho é verificado, não adivinhado: dê uma fileira por linha de pixels e um caractere por pixel na largura, ou o mapa é recusado e o log informa a fileira e o que encontrou. Um caractere sem cor na paleta fica transparente, então `.` ou um espaço é um buraco.

**Os modelos são o ponto central.** `extends` nomeia outro mapa de pixels, como `namespace:path` ou um caminho simples no mesmo pacote, e o arquivo que o estende herda seu `size`, suas `rows` e sua `palette`. Tudo o que ele mesmo nomear prevalece, e ele não precisa nomear tudo, então uma variante inteira pode ser um punhado de cores:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Isso é uma segunda textura completa: a mesma forma em purpur, e se a forma for redesenhada no modelo, todas as variantes a acompanham. Uma variante pode, em vez disso, dar suas próprias `rows` e manter a paleta do modelo, que é o caminho inverso, as mesmas cores em um padrão diferente. A herança vai até oito níveis de profundidade, um ciclo é detectado e reportado, e um mapa que nomeia um modelo que nada fornece é reportado em vez de desenhado em branco.

**Qual de duas texturas é o modelo** é decidido por qual delas contém mais distinções, não por qual foi desenhada primeiro. Uma variante dá uma cor a cada caractere, então todo pixel que o modelo chama pelo mesmo caractere sai da mesma cor na variante. Um minério desenhado sobre pedra, portanto, não pode herdar as `rows` da pedra: a pedra chama as posições das manchas de pedra comum, e nada que uma variante possa escrever divide um caractere em dois. Inverta e funciona. Faça do minério o modelo, de modo que os tons da pedra e os tons do minério tenham cada um caracteres próprios, e um segundo minério são quatro cores:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Uma variante que realmente queira um padrão diferente dá suas próprias `rows`, como acima, e então herda apenas a paleta. Vale a pena quando as cores são o ponto e a forma é incidental; quando a forma é o ponto, ponha a forma no modelo e deixe as variantes nomearem cores.

**Um modelo não precisa ser uma textura.** Um mapa só é servido ao jogo quando seu caminho termina em `.png`, então um modelo em `textures/block/ore_template.json` é invisível para o jogo e existe apenas para ser estendido, enquanto um em `textures/block/ore_template.png.json` também responderia a requisições por `ore_template.png`. Nomeie uma forma compartilhada sem o `.png` e nada pode pedi-la por acidente.

**Um modelo pode ser uma imagem real em vez de um mapa.** Aponte `extends` para um PNG que qualquer pacote ou o próprio jogo forneça e a paleta muda de significado: as chaves passam a ser as cores já presentes nessa imagem, e os valores, as cores a pôr no lugar. Nada é traçado e nenhuma `rows` é escrita, então um pacote pode recolorir uma textura do vanilla ou de um mod onde ela está:

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Isso é um minério de rubi na pedra do próprio vanilla: os quatro tons das manchas são trocados e todos os outros pixels ficam como estavam. Uma cor que a imagem não contém simplesmente nunca corresponde, e o tamanho vem da imagem, a menos que você nomeie um, que então deve concordar.

`extends` dá preferência a um mapa de pixels: procura primeiro o mapa nesse caminho e só recorre à imagem quando nenhum pacote fornece um. Um nome que não é nenhum dos dois é reportado em vez de desenhado em branco. Construir sobre uma imagem é trabalho do lado do cliente, já que são os recursos do próprio jogo sendo lidos, então um servidor dedicado nunca faz isso.

**Um modelo pode ser tingido em vez de repintado.** `tint` nomeia duas cores e recolore tudo o que o mapa herda ao longo da rampa entre elas. O brilho de cada cor herdada é o seu lugar nessa rampa, então o preto cai em `from`, o branco cai em `to`, e todo tom intermediário é misturado em proporção. A transparência é deixada intacta. Isso faz de um modelo em tons de cinza mais duas cores uma variante completa:

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` pode ser omitido, caso em que é preto e o tint vira uma multiplicação comum, com a mesma forma de um `tintindex` na hora de renderizar. A diferença é que este é desenhado no PNG uma única vez e guardado em cache, então não custa nada por quadro e alcança uma textura que nada tinge, mas também não consegue acompanhar um bioma como `grass` ou `foliage` conseguem.

O modelo continua sendo um mapa comum: abra-o, olhe para ele, e ele é desenhado como o cinza que é. As duas cores aceitam `#RRGGBB`, `#AARRGGBB` ou um `0x` no início, e um valor que não seja nenhum desses deixa o mapa sem desenho em vez de desenhá-lo na cor errada. Um tint é herdado como todo o resto e o primeiro da cadeia prevalece, então o tint da própria variante vence o do que ela estende. Funciona também em um modelo de imagem, onde roda depois das trocas de cor da paleta.

**Um tint é uma rampa entre duas cores**, então só serve a uma textura cujos tons estejam em uma. Uma forma com duas regiões sem relação, a pedra de um minério contra suas manchas, não é esse caso, e quer a paleta escrita por extenso.

**Saber o que significam os caracteres de um modelo** é a parte incômoda de estender um, e é para isso que serve o bloco `notes` acima: um caractere para uma linha curta, herdado como a paleta é e nunca desenhado. Rotule os caracteres de um modelo e quem o estender sabe quais substituir.

`/rdpl pixelmap <namespace:path>` então informa em que um mapa realmente resultou, que é o jeito confiável de escrever uma variante sem abrir todos os arquivos da cadeia:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Todo caractere é listado com sua cor, quantos pixels cobre, qual arquivo da cadeia o definiu e para que esse arquivo diz que ele serve. O caminho pode ser dado de forma curta, `mypack:block/panel`, ou completa. Um caractere com 0 pixels é um que a paleta nomeia e as fileiras nunca usam, o que geralmente é um erro de digitação em uma fileira.

**As imagens desenhadas são mantidas em disco** em `rdploader/pixelmap-cache`, em uma pasta por namespace e nomeadas com o nome da textura seguido de um hash da sua origem. O hash cobre a cadeia inteira, o próprio mapa e todos os modelos acima dele, então editar um modelo muda o carimbo de toda variante que herda dele, e todas são redesenhadas. Quando um mapa é redesenhado, seus arquivos mais antigos são varridos.

A pasta também é percorrida a cada vez que os pacotes são examinados, e qualquer imagem cujo mapa nenhum pacote fornece mais é apagada, junto com qualquer pasta que fique vazia. Renomeie uma textura, retire um pacote, apague um mapa, e a imagem em cache vai junto em vez de ficar parada para sempre. Apagar a pasta inteira não custa nada além do tempo de desenhá-las de novo, e ela é ignorada quando os pacotes são examinados, então nunca é confundida com um pacote.

Um PNG sempre vence. Se `panel.png` e `panel.png.json` existirem, o PNG é servido e o mapa nunca é desenhado, de modo que uma textura gerada pode ser substituída por uma pintada depois sem mudar nada do que aponta para ela.

**Ninguém precisa escrever esses arquivos à mão.** O repositório traz scripts para todo o processo de ida e volta em `pixelmap/`: `png_to_pixelmap.py` transforma um PNG em um mapa, `convert_pack.py` faz isso para toda textura que um pacote contém, e `verify_pack.py` desenha os mapas de um pacote convertido e os compara com os PNGs de onde vieram, de modo que se pode confiar em uma conversão antes de os originais serem postos de lado.

### Armadilhas que vale conhecer

*modelos, blockstates e texturas*

**Um modelo que nomeia um modelo vanilla pronto herda também as texturas do vanilla.** `torch`, `ladder`, `oak_door_bottom_left` e `wheat_stage0` carregam todos suas próprias texturas, então um modelo que aponta para um deles fica com a aparência do vanilla, não importa o que você ponha ao lado. Modelos pais como `cube_all`, `cross` e `crop` tomam suas texturas do modelo que os nomeia e se comportam bem, e o mesmo vale para os modelos de porta, alçapão e portão.

**Os nomes vêm do arquivo de idioma.** Um bloco ou item mostra uma chave crua até que `lang/en_us.json` lhe dê um nome, e as chaves são as do próprio jogo: `block.mypack.ruby_ore` para um bloco e o item que o coloca, `item.mypack.ruby` para um item, `itemGroup.mypack.tab` para uma aba criativa, `fluid_type.mypack.molten_ruby` e `fluid.mypack.molten_ruby` para um fluido, `effect.mypack.ruby_sight` para um efeito de poção, `entity.mypack.angry_cow` para uma variante de entidade, `biome.mypack.ruby_forest` para um bioma. Um nome para cada um; nada nesta versão quer uma chave escrita duas vezes.

## Fazendo o vanilla tratar seu bloco corretamente

*blocos e itens*

O vanilla verifica seus próprios blocos por identidade em uma dúzia de lugares, então um bloco de pacote que obviamente deveria funcionar muitas vezes não funciona. Duas chaves resolvem.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** lista os tipos de planta que seu bloco suporta, para que mudas, plantações e flores possam ser plantadas nele: `plains`, `desert`, `beach`, `cave`, `water`, `nether` e `crop`. A **1.21.1** não tem tipos de planta; lá `bush` em `behavesAs` faz o que `plains` fazia, a própria lista de solos da planta decide o resto, e a chave é lida e ignorada.

**`behavesAs`** faz o vanilla tratar seu bloco como um dos seus:

| Valor     | O que faz                                                                                                             |
| --------- | --------------------------------------------------------------------------------------------------------------------- |
| `till`    | Uma enxada o transforma em terra arada, ou no que `hoeTillsInto` na config nomear                                     |
| `path`    | Uma pá o transforma em um caminho de terra, ou no que `shovelPathBecomes` nomear                                      |
| `bush`    | Flores, grama e mudas podem ser plantadas nele e permanecem nele, como na terra. O mesmo que `plains` em `plantTypes` |
| `animals` | Animais nascem nele com luz, como na grama                                                                            |

### Escudos contra spawn e clima

Um bloco pode impedir que mobs apareçam ao redor dele, manter o clima longe do chão em volta dele, ou as duas coisas.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** interrompe o spawn natural em um cubo ao redor do bloco, `radius` blocos em todas as direções, inclusive para cima e para baixo. Spawners, ovos de spawn, comandos e reprodução continuam funcionando. Ele começa assim que o bloco é colocado e para quando ele é quebrado.

| Chave      | Valor                                | Padrão    | O que faz                                                                                                                                                     |
| ---------- | ------------------------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 a 128                              | 32        | Até onde o bloco alcança                                                                                                                                      |
| `mobs`     | `hostile`, `passive`, `all`          | `hostile` | Quais mobs são interrompidos: monstros, todos os outros, ou ambos                                                                                             |
| `entities` | lista de ids de entidades ou `#tags` | nenhum    | Interrompe apenas estes, ainda dentro de `mobs`. Um id desconhecido é registrado no log e deixado de fora. Um `#tag` interrompe todas as entidades dessa tag. |

**`blocksWeather`** mantém chuva e neve fora de cada coluna dentro de `radius` blocos de largura, em qualquer altura. Não se acumula neve ali, nem a sazonal, a água não congela, os caldeirões não enchem e os raios não caem. Jogadores com RDPL não veem chuva ou neve caindo ali e não ouvem a chuva. A neve que já está no chão continua derretendo. Uma dimensão com seu próprio renderizador de clima ainda desenha a chuva ali.

| Chave    | Valor   | Padrão | O que faz                             |
| -------- | ------- | ------ | ------------------------------------- |
| `radius` | 1 a 128 | 32     | Quantos blocos de largura ele alcança |

## Itens

*blocos e itens*

`<namespace>/items/*.json`

Cada chave dentro de `variants` é um item, registrado sob o namespace do pacote, então um arquivo contendo `ruby_apple` e `dried_ruby_apple` registra `mypack:ruby_apple` e `mypack:dried_ruby_apple`; o nome do arquivo é apenas um agrupamento. O modelo de cada um é gerado a partir de `textures/item/<name>.png`, a menos que o pacote distribua `models/item/<name>.json`.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa. Uma chave marcada para um tipo é lida apenas por esse tipo.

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
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Tipos de itens

*itens*

| Tipo            | O que você obtém                                                                                                                            |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`         | Um item simples. Usado quando `type` está ausente                                                                                           |
| `food`          | Comido, com fome e saturação                                                                                                                |
| `drink`         | Bebido em vez de comido, devolvendo um recipiente vazio                                                                                     |
| `tool`          | Picareta, machado, pá, enxada ou espada a partir de um material                                                                             |
| `armor`         | Capacete, peitoral, calças ou botas a partir de um material                                                                                 |
| `seed`          | Planta uma das suas plantações                                                                                                              |
| `potion`        | Aplica seus efeitos de poção quando usado                                                                                                   |
| `potion_bottle` | Contém seus tipos de poção e os mostra em uma aba criativa                                                                                  |
| `portway`       | Viaja até uma rota: abre o menu de todas as paradas ou vai até aquela a que está ligado. Veja [Rotas](#rotas)                               |
| `container`     | Uma bolsa: um inventário carregado na mão, ou equipado, veja [Contêineres](#contêineres)                                                    |
| `bow`           | Um arco com durabilidade própria, item de reparo, dano, velocidade, tempo de puxada e dispersão de flecha. Suas chaves são descritas abaixo |

Um `potion_bottle` lista o que pode conter com `potionTypes`, uma lista de nomes de tipos de poção como `["mypack:ruby_tonic"]`. Um com lista vazia não registra nada, e o log avisa.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Chave       | Significado                                                                                                                                    |
| ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Nome de item, como outro `potion_bottle` ou `minecraft:splash_potion`. Pólvora no suporte de poções transforma este frasco nele. Padrão nenhum |
| `lingering` | Nome de item em que o sopro do dragão transforma a forma `splash`, por isso exige `splash`. Padrão nenhum                                      |

Um item simples com `locates` é uma bússola localizadora. O clique direito procura o lugar mais próximo com esse nome e aponta o item para ele, e quem o segura é informado de onde a agulha parou. O nome é uma estrutura vanilla como `Village`, o id de um bioma como `minecraft:river` ou um nome registrado com `locateAs`. O item empilha até 1, e `cooldown` define por quanto tempo ele recusa outra busca.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Um nome de `locates` que começa com `#` é uma tag de estrutura: o item encontra a estrutura mais próxima dentro dessa tag.

O destino fica guardado na pilha, então o item continua apontando para ele até o próximo clique direito e gira em qualquer outra dimensão. A agulha é desenhada pelo modelo do próprio item, que usa a mesma substituição `angle` da bússola vanilla, uma entrada por quadro:

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Um item simples com `sleepingBag` é um saco de dormir. Com um clique direito na face de cima de um bloco sólido, à noite, quem o segura se deita no bloco acima. Valem as mesmas condições de uma cama: noite, uma dimensão que permita dormir e nenhuma criatura hostil a até oito blocos. A noite é pulada quando todos os jogadores dormem, como com as camas. Acordar não muda o ponto de renascimento, e o saco continua no inventário. `cooldown` impede que ele seja usado de novo logo em seguida.

### Discos de música

*itens*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Chave                | Tipo           | Padrão | O que faz                                                                                    |
| -------------------- | -------------- | ------ | -------------------------------------------------------------------------------------------- |
| `jukebox`            | objeto         | nenhum | Obrigatório para um item `record`. Sem ele, ou sem `jukebox.sound`, o item não registra nada |
| `jukebox.sound`      | nome de som    | nenhum | A música que um jukebox toca                                                                 |
| `jukebox.ticks`      | int, 1 ou mais | nenhum | Duração da música em ticks. Se omitido, a música nunca termina sozinha                       |
| `jukebox.comparator` | int, -1 a 15   | `-1`   | O nível de redstone que um jukebox emite enquanto o disco toca. `-1` emite nível 1           |

### Chaves de arquivo de itens

*itens*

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
  ],
  "variants": {
    "commlink": {}
  }
}
```

| Chave                 | Obrigatória   | Valor                                                   | Padrão                          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------------------- | ------------- | ------------------------------------------------------- | ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sim           | objeto de nome de variante para variante                |                                 | Um item por entrada. A chave é seu nome de registro, e nomeia seu modelo, sua textura e sua chave de lang                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `type`                | não           | um dos tipos acima                                      | `basic`                         | Qual tipo o item assume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creativeTab`         | não           | nome de aba                                             | nenhum                          | A aba em que aparece, veja [Abas criativas](03-blocks-and-items-2.md#abas-criativas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `material`            | tool, armor   | nome de material                                        | nenhum                          | De qual dos seus materiais ele é feito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                     | nenhum                          | Qual ferramenta é. Uma `sword` é uma ferramenta da 1.12.2 e não uma espada vanilla: ela causa 3 mais o `damage` do material, minera os blocos cujo `harvestTool` é `sword`, aceita encantamentos de mineração, e não varre nem corta teias de aranha                                                                                                                                                                                                                                                                                                            |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                         | nenhum                          | Onde é usada. `helmet`, `chestplate`, `leggings` e `boots` também funcionam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `eat`                 | food          | booleano                                                | `false`                         | `true`: usa a animação de comer. `false`: sem animação de comer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `alwaysEdible`        | food          | booleano                                                | `false`                         | `true`: pode ser comido com a barra de fome cheia. `false`: só com fome, como no vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `useDuration`         | drink, potion | int, ticks                                              | `32`                            | Para `drink` e `potion`: quanto tempo leva para beber, em ticks (20 ticks = 1 segundo). Os outros tipos ignoram                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `attackReach`         | não           | float, blocos                                           | `3.0`                           | Até onde chega um golpe com o item na mão principal. Vale também para o clique direito em criaturas. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `sweep`               | não           | objeto                                                  | nenhum                          | Fere também outras criaturas ao redor de um golpe com força total. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `combo`               | não           | objeto                                                  | nenhum                          | Golpes dados com no máximo `window` ticks entre si percorrem `steps`. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fireSeconds`         | não           | int, 0 ou mais                                          | `0`                             | Põe em chamas a criatura atingida por esse número de segundos. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `fireSkips`           | não           | lista de ids ou tipos de entidade                       | nenhum                          | Criaturas que um golpe que acerta nunca põe em chamas, como as que o `finisher` já trata. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `finisher`            | não           | objeto                                                  | nenhum                          | Um golpe de acabamento contra os mobs listados, desferido depois do golpe do jogo. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chargeLeap`          | não           | objeto                                                  | nenhum                          | Segure o uso e solte para lançar o jogador. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `landingSlam`         | não           | objeto                                                  | nenhum                          | A queda depois de tempo suficiente no ar fere e afeta tudo por perto. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `onHit`               | não           | lista de objetos                                        | nenhum                          | Cada entrada aplica um efeito de poção e/ou dano em área quando um golpe acerta. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `unbreakable`         | não           | `true` ou `false`                                       | `false`                         | O item não sofre desgaste e não mostra barra de dano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `noBlockBreak`        | não           | booleano                                                | `false`                         | Um golpe com o item na mão principal não quebra bloco nenhum, como uma espada criativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `attackSpeed`         | não           | float                                                   | conforme a classe da ferramenta | Para `tool`, o atributo de velocidade de ataque, como na espada, que é `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cooldown`            | não           | int, ticks                                              | `0`                             | Para `food`, `drink` e `potion`, por quanto tempo o item recusa novo uso depois de consumido; num item com `rolls`, o tempo entre rolagens; num item com `runs`, o tempo até o próximo clique direito, mostrado como a varredura de recarga do item vanilla                                                                                                                                                                                                                                                                                                     |
| `container`           | drink         | nome de item                                            | nenhum                          | O que fica para trás, como uma garrafa. Em um item `container`, esta chave são as configurações da própria bolsa, veja [Contêineres](#contêineres)                                                                                                                                                                                                                                                                                                                                                                                                              |
| `crop`                | seed          | nome de bloco                                           | nenhum                          | A plantação que ele planta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `soil`                | seed          | nome de bloco                                           | `minecraft:farmland`            | Onde pode ser plantado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `rolls`               | não           | `coin`, `d6`, `2d6+1`, um dado ou um baralho            | nenhum                          | Num item simples, um clique direito rola como `/rdplserver game` faria e conta ao público padrão do pacote. Veja [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                                                                                                                                                                                                                                                                                                                          |
| `rollStore`           | não           | nome de um objetivo                                     | nenhum                          | Para um item com `rolls`, o objetivo do placar que recebe o total da rolagem como pontuação de quem o segura a cada uso. Um objetivo que não existe faz a rolagem ser recusada com uma linha no chat                                                                                                                                                                                                                                                                                                                                                            |
| `portway`             | portway       | objeto                                                  | nenhum                          | As configurações de um item de viagem: as [chaves de rota](#rotas) que valem para uma viagem, mais `consume` e `bind`. Veja [Itens de viagem](#itens-de-viagem)                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornEffects`         | não           | lista de efeitos                                        | nenhum                          | Efeitos de poção mantidos em quem usa o item enquanto ele estiver no seu espaço do Curios, como `potion`, `amplifier`, `ambient` e `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornAttributes`      | não           | lista de alterações de atributos                        | nenhum                          | Alterações de atributos mantidas em quem usa o item enquanto ele estiver no seu espaço do Curios, como `attribute`, `amount` e `operation`                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `locates`             | não           | `Village`, `minecraft:river`                            | nenhum                          | Em um item simples, o clique direito procura o lugar mais próximo com esse nome e aponta o item para ele, como uma bússola. O nome é uma estrutura ou um bioma vanilla, ou um nome registrado com `locateAs`. O item empilha até 1. Veja o parágrafo da bússola localizadora acima                                                                                                                                                                                                                                                                              |
| `locatesEye`          | não           | booleano                                                | `false`                         | `true`: para um item com `locates`, um clique direito que acha o lugar também lança um olho de ender a partir de quem o segura, na direção dele, voando como um olho de ender vanilla faz                                                                                                                                                                                                                                                                                                                                                                       |
| `locatesSound`        | não           | id de evento de som                                     | nenhum                          | Para um item com `locates`, um som tocado para quem o segura a cada clique direito, como `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `locatesRange`        | não           | int, blocos                                             | `0`                             | Para um item com `locates`, a que distância o lugar pode estar, medida na horizontal a partir de quem o segura. Um lugar mais distante conta como não encontrado. `0` não põe limite                                                                                                                                                                                                                                                                                                                                                                            |
| `curioSlot`           | não           | nome de um espaço do Curios                             | nenhum                          | O espaço do Curios em que o item pode ser equipado, para qualquer tipo de item. Ignorado se o Curios não estiver instalado                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `firework`            | não           | objeto                                                  | nenhum                          | Um clique direito lança ou explode um fogo de artifício, para qualquer tipo de item. Veja [Fogos de artifício](#fogos-de-artifício)                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `runs`                | não           | ID de função                                            | nenhum                          | Num item simples, um clique direito, no ar ou num bloco, executa a função como e no lugar de quem o segura, no servidor. Ela roda depois do uso fixo de `rolls`, `locates`, `passesTurn` ou `sleepingBag`, quando o item tem um. Uma função que nenhum pacote fornece é registrada no log e nada roda. Sem ela, um clique direito faz o que fazia antes                                                                                                                                                                                                         |
| `needs`               | não           | objeto                                                  | nenhum                          | O que o jogador precisa cumprir para usar o item. Quem não cumpre não consegue clicar com o direito nem atacar com o item, e é avisado de que ainda não pode usá-lo. As chaves são `advancement` e as chaves de estado do `unlock` de um portão: `team`, `notTeam`, `anyTeam`, `tag`, `objective` com `scoreAtLeast`, e `scoreOf`                                                                                                                                                                                                                               |
| `fallImmune`          | não           | booleano                                                | `false`                         | Só armadura. `true` numa peça `feet`: quem a veste não sofre dano de queda. Outro slot ou outro tipo registra um erro e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `explosionResistance` | não           | float, 0 a 1                                            | `0`                             | Só armadura. A parcela do dano de explosão que é descontada: `0.1` são dez por cento. Somada entre as peças vestidas e limitada a `1`. É descontada antes dos pontos de armadura contarem                                                                                                                                                                                                                                                                                                                                                                       |
| `knockbackResistance` | não           | float, de 0 a 1                                         | `0`                             | Só armadura. Resistência a knockback somada enquanto a peça está vestida no próprio slot, `0.6` são sessenta por cento, e `1` é nenhuma. Soma-se à resistência a knockback genérica de quem a veste e some quando a peça sai                                                                                                                                                                                                                                                                                                                                    |
| `attractItems`        | não           | objeto                                                  | nenhum                          | Puxa itens largados na direção de quem o tem, a cada tick: na armadura enquanto é vestida, em qualquer outro item enquanto está na mão principal                                                                                                                                                                                                                                                                                                                                                                                                                |
| `heldSound`           | não           | nome de som                                             | nenhum                          | Um som em loop para o jogador que segura o item em qualquer das mãos, como o zumbido de um sabre de luz, e que para assim que o item é trocado ou guardado. Só quem segura ouve, em volume máximo e sem direção. O som não precisa de entrada em `sounds.json` além da que nomeia o arquivo                                                                                                                                                                                                                                                                     |
| `script`              | não           | texto                                                   | nenhum                          | Um script a rodar no clique direito, veja [Scripts](09-control-1.md#scripts). Pode ser definido junto com `runs`. Um script cujo resultado é `"cancel"` pula a recarga do item                                                                                                                                                                                                                                                                                                                                                                                  |
| `scriptFile`          | não           | caminho                                                 | nenhum                          | O mesmo, como um caminho sob `scripts/` terminando em `.js`, veja [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `passesTurn`          | não           | booleano                                                | `false`                         | `true`: num item simples, um clique direito passa a vez de quem o segura, como `/rdplserver game pass` faz. `false`: um clique direito não passa a vez. Veja [Turnos](08-game-modes.md#turnos)                                                                                                                                                                                                                                                                                                                                                                  |
| `sleepingBag`         | não           | booleano                                                | `false`                         | `true`: num item simples, um clique direito na face de cima de um bloco deita quem o segura para dormir e pula a noite como uma cama. Nunca muda o ponto de renascimento e não é consumido. Só funciona onde se pode dormir. Ignorado com `locates`, `rolls` ou `passesTurn`. `false`: um clique direito não deita ninguém                                                                                                                                                                                                                                      |
| `requires`            | não           | lista de ids de mods ou namespaces de pacotes           | nenhum                          | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `weight`              | não           | número a partir de 0                                    | nenhum                          | Peso carregado de um item (para um bloco, do seu item), na unidade dos arquivos de pesos. Prevalece sobre cada entrada dos arquivos de pesos. Veja [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                                                               |
| `fireResistant`       | não           | booleano                                                | `false`                         | `true`: o item largado não queima no fogo nem na lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `rarity`              | não           | `common`, `uncommon`, `rare`, `epic` ou uma cor do chat | `common`                        | Define a raridade do item, que colore o nome dele. Uma cor como `gold` ou `dark_purple` também funciona. Prevalece sobre a `rarity` de cada variante. Um nome desconhecido registra um erro no log e o item fica `common`                                                                                                                                                                                                                                                                                                                                       |
| `rarityWhen`          | não           | lista de objetos                                        | nenhum                          | Uma raridade que depende da pilha. Cada entrada tem uma `rarity`, escrita como acima, e `nbt` (SNBT que o `minecraft:custom_data` da pilha deve conter), `damage` (o valor de dano da pilha), ou ambos. A primeira entrada que casar vence, sobre `rarity`. Uma pilha com o próprio componente `minecraft:rarity` mantém esse                                                                                                                                                                                                                                   |
| `glint`               | não           | booleano                                                | inalterado                      | `true`: o item sempre mostra o brilho de encantamento. `false`: nunca mostra, mesmo encantado                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantability`      | não           | int, 0 ou mais                                          | inalterado                      | Quão bons são os encantamentos que uma mesa dá ao item, em qualquer tipo de item. Ouro é 22. `0` impede que uma mesa o encante. A mesa oferece só encantamentos que cabem no item                                                                                                                                                                                                                                                                                                                                                                               |
| `full3d`              | não           | booleano                                                | conforme `type`                 | `true`: segurado como uma ferramenta ou espada. `false`: segurado como um item comum. Escolhe o pai do modelo gerado, então não faz nada quando o pacote traz o próprio modelo do item                                                                                                                                                                                                                                                                                                                                                                          |
| `attributes`          | não           | objeto                                                  | nenhum                          | Modificadores de atributo somados aos do próprio item, como `{"attackDamage": 4}`. A forma longa, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, também define a `operation` (`0` soma, `1` multiplica a base, `2` multiplica o total) e o `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`. Sem slot, usa-se o slot natural do item: o de armadura, para armadura, e a mão principal nos demais. Os modificadores somam-se aos do item, e uma pilha que já traz modificadores de atributo próprios é deixada como está |
| `repair`              | não           | `false`, ou um id de item, `#tag` ou `*`                | nenhum                          | `false` recusa o reparo na bigorna, embora dois itens iguais ainda se combinem. Um texto diz com o que se repara o item, pelo custo do vanilla. `true` ou um texto vazio registra um erro no log e deixa o reparo como está. O `repair` do próprio item prevalece sobre qualquer arquivo de regras de bigorna. Num `bow`, um texto continua sendo o material de reparo do próprio arco, como antes                                                                                                                                                              |

### Fogos de artifício

*itens*

Um objeto `firework` em qualquer item, seja qual for o seu `type`, faz o clique direito lançar um foguete. O foguete é um foguete vanilla, então o voo, a explosão vanilla e o dano funcionam como de costume, e as explosões de partículas do próprio item vêm por cima.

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
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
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

| Chave        | Obrigatória | Valor                      | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------ | ----------- | -------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `firework`   | não         | objeto                     | nenhum   | Um clique direito com o item lança ou explode um fogo de artifício                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `replaceUse` | não         | booleano                   | `false`  | `false`: um item que já tem um clique direito próprio (comida, bebida, ferramenta, `rolls`, `locates` e assim por diante) o mantém, e o fogo de artifício só dispara agachado. Um item sem uso próprio dispara com um clique simples. `true`: um clique simples sempre dispara e o uso próprio do item se perde                                                                                                                                                                                                                |
| `mode`       | não         | `launch` ou `burst`        | `launch` | `launch`: um foguete sobe durante `flight` e explode. `burst`: o foguete explode de imediato no alvo                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `on`         | não         | `block`, `air` ou `both`   | `block`  | `block`: clique direito em um bloco, e o foguete fica de pé na face clicada como um vanilla. `air`: clique direito no ar, e ele parte 2 blocos adiante na direção do olhar. `both`: qualquer um dos dois                                                                                                                                                                                                                                                                                                                       |
| `flight`     | não         | inteiro de `0` a `3`       | `1`      | Tempo de voo como no vanilla, em que `1` é cerca de um segundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `consume`    | não         | booleano                   | `true`   | `true`: um item é gasto a cada lançamento. No Criativo nunca se gasta nenhum. `false`: nenhum item é gasto                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `dispense`   | não         | booleano                   | `true`   | `true`: um dispensador dispara o item como um foguete: `launch` pelo lado para o qual aponta, `burst` no bloco à frente. `false`: o dispensador solta o item como faz sem `firework`                                                                                                                                                                                                                                                                                                                                           |
| `explosions` | não         | lista                      | nenhum   | As explosões vanilla, cada uma com as chaves abaixo. Uma lista vazia significa nenhuma explosão vanilla e nenhum dano vanilla                                                                                                                                                                                                                                                                                                                                                                                                  |
| `detonate`   | não         | id de função ou objeto     | nenhum   | Uma função executada na posição do foguete a cada detonação, no servidor. O evento de script `firework_burst` dispara no mesmo instante. Uma função que nenhum pacote fornece é registrada no log e nada roda. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). A função roda primeiro, depois o script, com `pos` vinculado. Um script que falha é registrado no log e não altera nada |
| `burst`      | não         | objeto ou lista de objetos | nenhum   | As explosões do próprio item: partículas do item lançadas da posição do foguete quando ele detona. Um único objeto conta como uma lista de um                                                                                                                                                                                                                                                                                                                                                                                  |

**Chaves de uma entrada de `explosions`**

| Chave              | Obrigatória | Valor                                                    | Padrão                         | O que faz                                                                 |
| ------------------ | ----------- | -------------------------------------------------------- | ------------------------------ | ------------------------------------------------------------------------- |
| `shape`            | não         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | `small_ball`                   | A forma vanilla dessa explosão                                            |
| `colors`, `fade`   | não         | lista de cores hexadecimais                              | `colors` branco, `fade` nenhum | As cores e as cores para as quais elas esmaecem, como os corantes vanilla |
| `trail`, `twinkle` | não         | booleano                                                 | `false`                        | `true`: o rastro e a cintilação do vanilla. `false`: nem um nem outro     |

**Chaves de uma entrada de `burst`**

| Chave      | Obrigatória           | Valor                                    | Padrão                                                  | O que faz                                                                                                                                                                                                                                                                        |
| ---------- | --------------------- | ---------------------------------------- | ------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sim                   | nome de item                             | nenhum                                                  | O item cujo ícone as partículas mostram. Sem ele a entrada é descartada com um erro no log                                                                                                                                                                                       |
| `texture`  | não                   | caminho de textura                       | nenhum                                                  | Uma partícula desenhada a partir de uma textura em vez de um item: `mypack:particle/popcorn` é `assets/mypack/textures/particle/popcorn.png`. Precisa do RDPL no cliente; um cliente sem ele não vê partícula desta entrada. Com `particle` e `texture` juntos, usa-se `texture` |
| `count`    | não                   | inteiro de `1` a `200`                   | `40`                                                    | Quantas partículas                                                                                                                                                                                                                                                               |
| `speed`    | não                   | decimal                                  | `0.3`                                                   | Velocidade das partículas, em blocos por tick                                                                                                                                                                                                                                    |
| `pattern`  | não                   | `sphere`, `ring`, `fountain` ou `points` | `sphere`                                                | `sphere`: em todas as direções. `ring`: um círculo horizontal plano. `fountain`: um cone para cima. `points`: a lista `points`                                                                                                                                                   |
| `points`   | com `pattern: points` | lista de `[x, y, z]`                     | nenhum                                                  | Uma partícula por ponto, lançada naquela direção escalada para `speed`. `count` é ignorado. Sem um ponto utilizável a entrada é descartada                                                                                                                                       |
| `spread`   | não                   | decimal de `0` a `1`                     | `0`                                                     | Variação aleatória somada a cada direção                                                                                                                                                                                                                                         |
| `delay`    | não                   | inteiro de `0` a `40`                    | `0`                                                     | Ticks após a detonação em que esta entrada dispara, a partir de onde o foguete explodiu                                                                                                                                                                                          |
| `sound`    | não                   | nome de som                              | a explosão quando `explosions` está vazia, senão nenhum | Um som que o servidor toca na detonação. A explosão vanilla toca o seu próprio                                                                                                                                                                                                   |

**Qualquer forma é um dado.** Um padrão `points` usa as direções que você escrever, então um coração, uma letra ou um anel de grãos dispensa código. Dê a ele quantas entradas a forma pedir, e use `delay` para desenhar uma depois da outra.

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

**Fabricação de fogos de artifício**

Um pacote pode criar um foguete e uma estrela como receitas próprias. As receitas são dinâmicas, então nenhuma aparece no livro de receitas nem no JEI. Um foguete criado é lançado com o voo e as explosões vanilla vindas da grade, não com `flight` e `explosions` do objeto `firework` do item, e suas próprias entradas de `burst` continuam vindo desse objeto. Um foguete criado sem estrela não tem explosões vanilla, e `explosions` não são adicionadas, como no vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Chaves de uma receita de foguete**

| Chave       | Obrigatório | Valor                                    | Padrão                                    | O que faz                                                                                                                                        |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`      | sim         | `resourcedatapackloader:firework_rocket` | nenhum                                    | O tipo da receita                                                                                                                                |
| `result`    | não         | objeto de item com `id` e `count`        | `minecraft:firework_rocket`, contagem `3` | O foguete criado                                                                                                                                 |
| `paper`     | não         | objeto de item                           | `minecraft:paper`                         | O único papel que a grade aceita                                                                                                                 |
| `powder`    | não         | objeto de item                           | `minecraft:gunpowder`                     | O voo: a quantidade de pólvora na grade, de `1` a `maxPowder`                                                                                    |
| `star`      | não         | objeto de item                           | `minecraft:firework_star`                 | Cada estrela na grade soma a explosão vanilla dela, vinda do seu `Explosion`. Uma estrela sem ela não soma nada. Qualquer quantidade de estrelas |
| `maxPowder` | não         | int de `1` a `3`                         | `3`                                       | A maior quantidade de pólvora que a grade aceita                                                                                                 |

**Chaves de uma receita de estrela**

| Chave                 | Obrigatório | Valor                                                    | Padrão                                                                            | O que faz                                                                                                                                               |
| --------------------- | ----------- | -------------------------------------------------------- | --------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | sim         | `resourcedatapackloader:firework_star`                   | nenhum                                                                            | O tipo da receita                                                                                                                                       |
| `result`              | não         | objeto de item com `id` e `count`                        | `minecraft:firework_star`, contagem `1`                                           | A estrela criada                                                                                                                                        |
| `powder`              | não         | objeto de item                                           | `minecraft:gunpowder`                                                             | Exatamente uma na grade cria uma nova estrela. Sem nenhuma, a grade desbota uma estrela do item resultado: seus corantes viram as cores de desbotamento |
| `shapes`              | não         | lista de objetos com `ingredient` e `shape`              | carga de fogo `large_ball`, pepita de ouro `star`, cabeça `creeper`, pena `burst` | As formas. Um `shapes` listado substitui a lista vanilla. No máximo um item de forma na grade                                                           |
| `shapes[].ingredient` | sim         | objeto de item                                           | nenhum                                                                            | O item que dá a forma                                                                                                                                   |
| `shapes[].shape`      | sim         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | nenhum                                                                            | A forma vanilla que ele dá                                                                                                                              |
| `flicker`             | não         | objeto de item                                           | `minecraft:glowstone_dust`                                                        | Adiciona a cintilação vanilla. No máximo uma na grade                                                                                                   |
| `trail`               | não         | objeto de item                                           | `minecraft:diamond`                                                               | Adiciona o rastro vanilla. No máximo um na grade                                                                                                        |

Os corantes na grade dão as cores, como no vanilla. Um item de estrela de pacote mostra as mesmas cores e a mesma dica de forma de uma estrela vanilla. Um ingrediente que combina com duas chaves, como uma pólvora que também é uma estrela, combina com a primeira chave verificada, então ingredientes de pólvora e estrela sobrepostos não são suportados.

**O gatilho é um clique direito.** Arremessar e bater não são gatilhos, pois nenhuma chave de item os descreve. `cooldown` é a chave de item comum e vale depois de um lançamento. Um foguete com `explosions` fere as criaturas próximas exatamente como um foguete vanilla, e com uma lista vazia não causa dano algum. O impulso do élitro não está coberto.

### Chaves de variantes de itens

*itens*

| Chave        | Obrigatória | Valor                                | Padrão   | O que faz                                                                                                                                                                                                                                                                        |
| ------------ | ----------- | ------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | não         | 1 a 64                               | `64`     | Tamanho da pilha                                                                                                                                                                                                                                                                 |
| `rarity`     | não         | `common`, `uncommon`, `rare`, `epic` | `common` | Cor do nome na dica de ferramenta                                                                                                                                                                                                                                                |
| `healAmount` | food        | int, meias coxas                     | `0`      | Fome restaurada                                                                                                                                                                                                                                                                  |
| `saturation` | food        | float                                | `0.0`    | Saturação restaurada                                                                                                                                                                                                                                                             |
| `tags`       | não         | lista de ids de tags                 | nenhum   | Tags de item em que esta variante é escrita; os arquivos de tag são gerados para você                                                                                                                                                                                            |
| `potion`     | food, drink | `potion,duration,amplifier`          | nenhum   | Um efeito aplicado quando a variante é comida ou bebida. Uma quarta parte, `true`, o torna ambiente. Um efeito benéfico aparece em verde na dica de ferramenta, seguido do amplificador em algarismos romanos quando é maior que 0, e nenhum efeito que ele dê mostra partículas |
| `potions`    | food, drink | lista de objetos                     | nenhum   | Vários efeitos aplicados quando a variante é comida ou bebida, cada um com `potion` (um nome de efeito), `duration` (ticks, `200`), `amplifier` (`0`) e `chance` (porcentagem, `100`; cada entrada sorteia por conta própria)                                                    |

### Armas

*itens*

Um item pode alcançar mais longe que os `3.0` blocos do jogo, ferir as criaturas ao redor do seu alvo ou percorrer uma sequência de golpes. As chaves ficam no arquivo do item, ao lado de `attackSpeed`. O exemplo omite as outras chaves.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` é o alcance de um golpe com o item na mão principal, em blocos, acima de `0` e no máximo `64`. Vale também para o clique direito em criaturas. O modo criativo mantém seu alcance extra por cima, e um bloco só é alcançado até onde o jogo permite.

`sweep` fere as outras criaturas ao redor do alvo quando um golpe acerta com força total, ou seja, acima de 90% do tempo de recarga do ataque. Ele aceita estas chaves:

| Chave    | Obrigatória | Valor                          | Padrão | O que faz                                         |
| -------- | ----------- | ------------------------------ | ------ | ------------------------------------------------- |
| `shape`  | não         | `box`, `arc`, `line`, `circle` | `box`  | A forma que escolhe as criaturas. Veja abaixo     |
| `reach`  | não         | float, de 0.1 a 64             | `3.0`  | Até onde a forma alcança, em blocos               |
| `angle`  | não         | float, de 1 a 360              | `90.0` | Em `arc`, a abertura do leque em graus            |
| `width`  | não         | float, de 0.1 a 64             | `1.0`  | Em `line`, a largura da faixa em blocos           |
| `damage` | não         | float, de 0 a 10               | `0.5`  | A parte do dano do golpe que cada criatura recebe |

- `box` é o golpe em área do próprio jogo: criaturas ao lado do alvo, a no máximo `attackReach` blocos do jogador, o do item (`3.0` sem ele). As outras chaves são ignoradas.
- `arc` é um leque na frente do jogador, com `angle` graus de abertura e `reach` blocos de comprimento, para criaturas mais ou menos na altura do jogador.
- `line` é uma faixa de `width` blocos de largura ao longo da linha de visão do jogador, com `reach` blocos de comprimento.
- `circle` são todas as criaturas a no máximo `reach` blocos do jogador, mais ou menos na altura dele, na frente ou atrás.

`combo` faz os golpes dados com no máximo `window` ticks entre si percorrerem `steps`, um passo por golpe, e recomeçarem depois do último:

| Chave    | Obrigatória | Valor                   | Padrão | O que faz                                                          |
| -------- | ----------- | ----------------------- | ------ | ------------------------------------------------------------------ |
| `window` | não         | int, ticks, no mínimo 1 | `30`   | O maior intervalo entre dois golpes que ainda conta como sequência |
| `steps`  | sim         | lista de passos         |        | Um passo por golpe. Pelo menos um                                  |

Cada passo aceita estas chaves:

| Chave    | Obrigatória | Valor             | Padrão            | O que faz                                                             |
| -------- | ----------- | ----------------- | ----------------- | --------------------------------------------------------------------- |
| `damage` | não         | float, de 0 a 100 | `1.0`             | Multiplica o dano do golpe antes da armadura                          |
| `sweep`  | não         | objeto            | o `sweep` do item | Substitui o `sweep` do item neste golpe, com as mesmas chaves de cima |

Só um golpe com força total avança um combo ou varre. Um golpe mais fraco reinicia o combo e não recebe nem o dano do passo nem uma varredura. O progresso fica guardado por jogador na memória e nunca é salvo. Sair do jogo, trocar de item ou deixar `window` esgotar o reinicia. Uma varredura nunca fere o jogador, o alvo, aliados, espectadores nem suportes de armadura marcadores, e cada criatura recebe `damage` vezes o golpe depois do multiplicador do passo. Um golpe cujo dano base não supera o último dano do alvo é descartado pela resistência a dano antes de o multiplicador do passo ser aplicado, então um passo não pode aumentá-lo; isso só importa com velocidade de ataque 2 ou mais.

`fireSeconds` põe o alvo em chamas pelo número de segundos indicado a cada golpe do item que acerta, em segundos inteiros, `0` ou mais. `fireSkips` lista as criaturas que nunca são postas em chamas, por id ou tipo (`"fireSkips": ["#skeleton"]` com um finisher em esqueletos), escrito como `finisher.targets`; sem `fireSeconds` ele não faz nada, e o log avisa isso.

`finisher` desfere um segundo golpe no fim do mesmo tick, depois que o golpe do jogo acertou por completo, com o recuo, o varrer e o desgaste dele. Só age sobre um alvo que ainda esteja vivo nesse momento, e sobre um mob que a lista `targets` nomeia:

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Chave        | Obrigatória | Valor                                | Padrão    | O que faz                                                                                                                                                 |
| ------------ | ----------- | ------------------------------------ | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sim         | lista de ids de entidade             |           | Os mobs que recebem o golpe de acabamento. Liste cada mob pelo id; as categorias `#monster`, `#creature`, `#ambient` e `#water_creature` também funcionam |
| `health`     | não         | float acima de 0                     | nenhum    | Primeiro define a vida do alvo com este valor                                                                                                             |
| `damage`     | não         | float acima de 0                     | nenhum    | Depois causa este dano, sem atacante                                                                                                                      |
| `damageType` | não         | nome de tipo de dano                 | `generic` | O tipo de dano desse dano. Um nome sem namespace significa `minecraft:`, então os tipos de dano próprios de um pacote também funcionam                    |
| `push`       | não         | `{ "horizontal": 0, "vertical": 0 }` | nenhum    | Um empurrão lateral aleatório de até `horizontal` para qualquer lado, e um empurrão para cima de até `vertical`, ambos de 0 a 100                         |

O golpe do jogador continua como está, então um abate pelo golpe de acabamento conta como do jogador: dá experiência e drops de abate por jogador, e uma entrada `damageTypes` dos [drops de mobs](04-crafting-loot-and-trade.md#drops-de-mobs) enxerga o tipo de dano do acabamento. Um alvo que morre ou sai do mundo antes do fim do tick é ignorado.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` lista efeitos sorteados a cada golpe que acerta. Cada entrada sorteia o próprio `chance` uma vez por golpe. A poção vai para o alvo; com `radius` acima de 0, vai também para cada criatura até esses blocos do alvo, nunca para o jogador, companheiros de equipe, espectadores nem suportes de armadura marcadores. `extraDamage` é somado ao golpe no alvo e causado separadamente em cada uma dessas criaturas, então o alvo nunca é atingido duas vezes. Dano em área não aciona o item de novo. `swept` também dá a poção a cada criatura que um `sweep` feriu.

| Chave         | Obrigatória | Valor                 | Padrão  | O que faz                                                                                     |
| ------------- | ----------- | --------------------- | ------- | --------------------------------------------------------------------------------------------- |
| `potion`      | não         | id de poção           | nenhum  | O efeito a aplicar. Omita para só dano; uma entrada sem `potion` nem `extraDamage` é ignorada |
| `duration`    | não         | int, ticks, 1 ou mais | `100`   | Por quanto tempo o efeito dura                                                                |
| `amplifier`   | não         | int, 0 ou mais        | `0`     | O nível do efeito menos um                                                                    |
| `chance`      | não         | float, 0 a 1          | `1.0`   | Chance por golpe que acerta                                                                   |
| `radius`      | não         | float, 0 a 16         | `0`     | `0` significa só o alvo                                                                       |
| `extraDamage` | não         | float, 0 a 100        | `0`     | Somado ao golpe, e causado a cada criatura no raio                                            |
| `swept`       | não         | `true` ou `false`     | `false` | Também aplica a poção às criaturas que um `sweep` feriu                                       |
| `particles`   | não         | nome de partícula     | nenhum  | Partículas em cada criatura afetada, vistas por todos os clientes                             |
| `sound`       | não         | id de som             | nenhum  | Tocado uma vez no alvo                                                                        |

`unbreakable` remove a durabilidade do item, então ele nunca se desgasta e não mostra barra. `noBlockBreak` impede que um bloco quebre enquanto o item está na mão principal, em sobrevivência e no criativo. Os dois funcionam em itens RDPL e em itens derivados.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funciona em itens `tool`. Segurar o uso carrega, e soltar lança o jogador na direção em que ele olha, em proporção ao tempo que segurou (até `maxTicks`); soltar antes de `minTicks` não faz nada. Carregar deixa o andar mais lento, como puxar um arco. `landingSlam` funciona em qualquer item com chaves de arma: enquanto o item está na mão principal, o tempo no ar é contado, e ao pousar depois de pelo menos `minAirTicks`, cada criatura dentro de `radius` blocos, exceto o jogador, companheiros de equipe, espectadores e suportes de armadura marcadores, sofre `damage` vezes o tempo no ar sobre `fullAirTicks` (no máximo 1), recebe a poção, é empurrada para longe e erguida. Um pulo comum tem cerca de 12 ticks no ar, então mantenha `minAirTicks` acima disso, a menos que todo pulo deva bater. As duas chaves são independentes.

| Chave                      | Obrigatória | Valor                   | Padrão | O que faz                                                                              |
| -------------------------- | ----------- | ----------------------- | ------ | -------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | não         | int, 0 ou mais          | `10`   | Ticks segurando antes de soltar lançar                                                 |
| `chargeLeap.maxTicks`      | não         | int, 1 ou mais          | `40`   | Ticks segurando para o lançamento completo; abaixo de `minTicks`, sobe para `minTicks` |
| `chargeLeap.upward`        | não         | float, 0 a 8            | `1.25` | Velocidade para cima com carga total                                                   |
| `chargeLeap.forward`       | não         | float, 0 a 8            | `1.0`  | Velocidade para frente com carga total                                                 |
| `chargeLeap.cooldown`      | não         | int em ticks, 0 ou mais | `0`    | Recarga do item depois de um lançamento                                                |
| `chargeLeap.onGround`      | não         | `true` ou `false`       | `true` | A carga começa e lança só enquanto o jogador está em pé no chão                        |
| `landingSlam.radius`       | não         | float, 0.5 a 32         | `6`    | Blocos ao redor do jogador                                                             |
| `landingSlam.damage`       | não         | float, 0 a 1000         | `0`    | Dano com tempo de ar total                                                             |
| `landingSlam.minAirTicks`  | não         | int, 1 ou mais          | `5`    | Tempo no ar necessário para um impacto                                                 |
| `landingSlam.fullAirTicks` | não         | int, 1 ou mais          | `35`   | Tempo no ar para dano total; abaixo de `minAirTicks`, sobe para ele                    |
| `landingSlam.potion`       | não         | id de poção             | nenhum | Efeito dado a cada criatura atingida                                                   |
| `landingSlam.duration`     | não         | int em ticks, 1 ou mais | `100`  | Duração do efeito                                                                      |
| `landingSlam.amplifier`    | não         | int, 0 ou mais          | `0`    | O nível do efeito menos um                                                             |
| `landingSlam.knockback`    | não         | float, 0 a 16           | `0`    | Empurrão para longe do jogador; a resistência a recuo o reduz                          |
| `landingSlam.lift`         | não         | float, 0 a 4            | `0`    | Empurrão para cima em cada criatura                                                    |
| `landingSlam.particles`    | não         | nome de partícula       | nenhum | Partículas aos pés do jogador, vistas por todos os clientes                            |
| `landingSlam.sound`        | não         | id de som               | nenhum | Tocado uma vez aos pés do jogador                                                      |

Um `bow` é um arco seu. Todas as chaves são opcionais, e um arco sem nenhuma delas é o arco vanilla.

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

| Chave        | Obrigatória | Valor                                   | Padrão          | O que faz                                                                                                                                                          |
| ------------ | ----------- | --------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `durability` | não         | int, 0 ou mais                          | `384`           | Disparos antes de quebrar. `0` nunca desgasta                                                                                                                      |
| `repair`     | não         | id de item, ou `#` e um nome de minério | nenhum          | O que o repara na bigorna. Um nome de minério como `#gemRuby` aceita qualquer item com esse nome no dicionário de minérios                                         |
| `damage`     | não         | float, 0 ou mais                        | `1.0`           | Multiplica o dano base da flecha. O poder soma por cima, como no vanilla                                                                                           |
| `velocity`   | não         | float, 0 ou mais                        | `1.0`           | Multiplica a velocidade da flecha. Flecha mais rápida também bate mais forte, como no vanilla                                                                      |
| `drawTime`   | não         | float, 0.05 ou mais                     | `1.0`           | Escala os 20 ticks que uma puxada completa leva. `0.5` puxa em 10 ticks. A animação de puxar segue isso, então os valores `pull` do modelo continuam indo de 0 a 1 |
| `inaccuracy` | não         | float, 0 ou mais                        | `1.0`           | O quanto as flechas se desviam. `0` voa reto                                                                                                                       |
| `ammo`       | não         | lista de ids de item                    | qualquer flecha | Só estes itens carregam o arco. Um que não é item de flecha dispara uma flecha comum e é recolhido como flecha comum                                               |

As chaves de `bow` em um item de outro tipo são registradas no log e ignoradas. O modelo é seu: dê as sobreposições usuais `pull` e `pulling`, como faz o modelo do arco vanilla.

### Itens derivados

*itens*

`<namespace>/items/*.json`

Um item derivado é um item próprio que roda sobre o comportamento de outro item. Dê o nome da base com `item`, do mesmo jeito que uma variante de entidade nomeia a sua com `entity`, e o arquivo recebe uma cópia da classe e dos campos desse item sob o nome de registro próprio. O item base não muda. A partir daí você muda os valores de componente do item com `components`, muda os campos com `set`, faz métodos devolverem valores fixos com `returns` e põe o item numa coleção de outra classe do mod com `addTo`. Funciona só com itens: um item de bloco como base é registrado no log e deixado de fora, e não existem blocos derivados. O item pega o modelo de `assets/<ns>/models/item/<name>.json` como qualquer outro item.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| Chave         | Obrigatória | Valor                                           | Padrão | O que faz                                                                                                                                                  |
| ------------- | ----------- | ----------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sim         | `<mod>:<item>`                                  |        | O item a copiar. Ele precisa estar registrado quando o item derivado carrega, então use `requires` para um mod que o fornece                               |
| `components`  | não         | objeto de nome de componente para valor         | nenhum | Altera os valores de componente do item. Veja `components` abaixo                                                                                          |
| `set`         | não         | objeto de caminho de campo com ponto para valor | nenhum | Escreve campos reais da cópia. Veja `set` abaixo                                                                                                           |
| `returns`     | não         | objeto de nome de método para constante         | nenhum | Faz métodos da cópia devolverem uma constante. Veja `returns` abaixo                                                                                       |
| `calls`       | não         | objeto de nome de método para script            | nenhum | Executa um script quando um método é chamado. Veja `calls` abaixo                                                                                          |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`              | nenhum | Adiciona o item novo a uma coleção estática de outra classe. Veja `addTo` abaixo                                                                           |
| `name`        | não         | texto                                           | nenhum | O nome de exibição, definido como o componente `minecraft:item_name` do item. Uma entrada `returns` para `getName` tem prioridade sobre ele, e o log avisa |
| `creativeTab` | não         | nome da aba                                     | nenhum | A aba em que aparece                                                                                                                                       |
| `requires`    | não         | lista de ids de mods                            | nenhum | Deixa o item de fora quando um mod listado não está carregado                                                                                              |
| `inherits`    | não         | o arquivo do item pai                           | nenhum | Pega as chaves do pai. Um `components`, `set` ou `returns` do filho substitui o do pai inteiro, não é mesclado                                             |

Estas chaves mantêm o sentido habitual em um item derivado: `curioSlot` (e `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` e `needs`. Um item derivado com `cooldown`, `firework`, `runs`, `script`, `scriptFile` ou `needs` os executa com um clique direito, no ar ou sobre um bloco, depois do uso próprio do item base, e um script que retorna `"cancel"` pula a recarga.

Estas chaves não fazem nada em um item derivado, pois pertencem a uma classe de item do RDPL que a cópia não tem. Cada uma presente é registrada no log uma vez e ignorada: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` e `holds`. O efeito delas, quando existe, já está no item base, ou você o escreve com `components`, `set` e `returns`.

#### Nomeando campos e métodos

Campos e métodos são escritos com os nomes do vanilla: `tier`, `isFoil`, `getEnchantmentValue`. O nome é procurado primeiro na classe do item base, depois em cada superclasse acima dela, e vale a primeira correspondência. Para um método, os métodos padrão das interfaces são procurados por último.

Um método que existe com várias listas de parâmetros precisa ser nomeado com os tipos dos parâmetros entre parênteses, usando os nomes simples das classes e sem espaços: `getName(ItemStack)`, ou `name(type,type)` para dois parâmetros. Um nome simples basta quando só um método tem esse nome. Se o nome for ambíguo, o log lista as opções. Um nome que não corresponde a nada é registrado no log e aquela entrada é pulada.

Estes nomes antigos são aceitos como apelidos, então um pacote escrito para outra versão continua sendo lido:

| Onde      | Apelido                 | Lido como                             |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`, dentro de um tier |
| `set`     | `maxUses`               | `uses`, dentro de um tier             |
| `set`     | `efficiency`            | `speed`, dentro de um tier            |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

A maior parte das estatísticas de um item da 1.21.1 não são campos, e sim componentes de dados: quanto de durabilidade ele tem, a raridade, se brilha, se pode ser encantado, o que uma ferramenta minera. `components` é um objeto de nome de componente para valor. Cada valor é lido pelo codec daquele componente, então é escrito exatamente como o componente aparece num comando `/give` ou num item de datapack, em JSON. `"minecraft:max_damage": 2000` define a durabilidade da ferramenta, e `"minecraft:tool": { ... }` escreve um componente de ferramenta inteiro com as regras dele. Os nomes são os nomes de componente registrados, inclusive os de um mod.

Os componentes começam iguais aos do item base, e cada entrada aqui substitui um deles. Um valor `null` remove aquele componente da cópia, por exemplo `"minecraft:tool": null` para fazer uma picareta que não minera mais rápido que a mão nua. Um nome que não é componente com codec, ou um valor que o codec recusa, é registrado no log com a mensagem do próprio codec, e aquela entrada fica de fora. As outras entradas continuam valendo.

As estatísticas de ferramenta e de armadura são lidas para os componentes quando o item é montado, então mudar o objeto `tier` não muda essas. Escreva `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` e as demais em `components`.

#### `set`

`set` é só para campos reais: um objeto de caminhos de campo com ponto para valores. `"tier": ...` escreve o campo `tier` na cópia. `"tier.enchantmentValue": 30` entra no objeto guardado por `tier` e escreve ali. Campos estáticos nunca são escritos, porque todos os itens compartilhariam a mudança. Tudo o que é componente vai em `components`, não aqui.

| Valor JSON           | Tipo do campo                                           | Observações                                                                                                     |
| -------------------- | ------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| número               | `int`, `long`, `short`, `byte`, `float`, `double`       | Só números inteiros para os tipos inteiros, e o valor precisa caber no tipo                                     |
| `true`, `false`      | `boolean`                                               |                                                                                                                 |
| string               | `String`, `char`                                        | Um `char` aceita uma string de um caractere                                                                     |
| string               | um enum                                                 | Um nome de constante, em maiúsculas ou minúsculas                                                               |
| string               | um tier                                                 | Um nome de tier do vanilla, sem dois-pontos: `wood`, `stone`, `iron`, `gold`, `diamond` ou `netherite`          |
| string               | `ResourceLocation`                                      | `mod:name`                                                                                                      |
| string               | `Component`                                             | Texto puro, mostrado como está escrito                                                                          |
| string               | `ItemStack`                                             | Uma pilha escrita do jeito que os arquivos do pacote escrevem pilhas em outros lugares. Ela não pode sair vazia |
| string               | uma entrada de registro, como `Item`, `Block`, `Potion` | O nome de registro. Ela precisa estar registrada. Campos `Holder<T>` e `Supplier<T>` desses também funcionam    |
| array                | um array, ou uma `List`, `Set` ou `Collection`          | Cada elemento segue esta tabela. Um campo de coleção é substituído inteiro, nunca acrescentado                  |
| objeto               | qualquer outro objeto                                   | Um objeto aninhado, veja abaixo                                                                                 |
| string `<ns>:<item>` | qualquer outro objeto                                   | Reaproveita o objeto que o item derivado construiu naquele mesmo caminho, veja abaixo                           |
| string `#<ns>:<tag>` | um campo `TagKey`                                       | Uma tag do registro do campo, como `#c:ingots/iron` para uma tag de item                                        |

Os registros que uma string pode citar são itens, blocos, fluidos, tipos de entidade, efeitos de mob, poções, sons, atributos, materiais de armadura, instrumentos, tipos de partícula e encantamentos. Um encantamento é procurado quando o mundo já está rodando.

**Objetos aninhados.** Um objeto JSON em `set` tem as mesmas três chaves do arquivo: `set`, `returns` e `addTo`. Ele altera uma cópia do objeto que o campo guarda, então o item base e tudo o mais que compartilha esse objeto mantêm o original. É cópia na escrita: só os objetos ao longo de um caminho que você escreve são copiados, e cada outro campo continua apontando para o mesmo objeto da base.

Um tier é copiado como um novo tier com o item de reparo mantido. Os campos dele são `uses`, `speed`, `attackDamageBonus` e `enchantmentValue`. Um campo tier também aceita um nome de tier simples, então `"tier": "netherite"` o define sem copiar nenhum. Escreva um tier como objeto só quando quiser números novos. Qualquer outro enum como objeto aninhado é recusado, assim como um objeto de pacote `java.`. Arrays e coleções não são percorridos: um caminho não pode passar por eles, e um campo de coleção é substituído inteiro a partir de um array JSON.

Um `record` não é copiado como objeto, mas um caminho com ponto pode passar por ele: o record é refeito com o novo valor e colocado de volta. `"set": { "someRecord.size": 3 }` faz isso. Um nome que não é um dos campos do record é registrado no log.

Uma string `"<ns>:<item>"` no lugar de um objeto reaproveita o objeto daquele item derivado no mesmo caminho. Dois itens derivados podem compartilhar um mesmo tier desse jeito, e o citado é construído primeiro.

#### `returns`

`returns` é um objeto de nome de método para a constante que o método passa a devolver. A cópia sobrescreve o método e devolve esse valor. Números, booleanos e strings são escritos direto. Um `Component` recebe texto puro, um enum recebe o nome da constante, e uma pilha de item ou uma entrada de registro recebe o nome como string; eles são procurados depois que todos os itens foram registrados, então podem citar um item que carrega depois. Um nome que ainda não está registrado no fim é registrado no log e o comportamento base continua.

Um método é recusado, e a entrada deixada de fora, quando é estático, final, privado, de pacote fora do pacote da base, ou não tem valor de retorno. Uma constante do tipo errado também é recusada. Um objeto aninhado em `returns` funciona só para métodos sem argumentos: é uma cópia do que o método devolve, ajustada como um objeto de `set` aninhado, e a cópia é o que o método devolve.

#### `calls`

`calls` executa um script quando o jogo chama um método, em vez de devolver uma constante. As chaves nomeiam métodos do mesmo jeito que `returns`, com os tipos dos parâmetros quando o nome é sobrecarregado. Cada valor é um script escrito como qualquer outro script do RDPL: `script` para código inline ou `scriptFile` para um arquivo em `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nome   | O que o script recebe                                                                                                                      |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `self` | O próprio item                                                                                                                             |
| `args` | Um array JavaScript com os argumentos do método, na ordem                                                                                  |
| `rdpl` | A API de scripts. Ela usa o mundo que estiver entre os argumentos, ou o overworld se não houver nenhum, e o jogador que estiver entre eles |

O valor com que o script termina vira o resultado do método, convertido para o tipo de retorno: um número para um tipo numérico, `true` ou `false` para um booleano, um objeto da classe certa, ou um texto para uma pilha de item, um enum ou uma entrada de registro, do mesmo jeito que `returns` os lê. Um script que termina sem valor (`undefined`), que falha ou que devolve um valor de tipo errado deixa o método base rodar, e o log avisa uma vez por método. Um método sem valor de retorno é aceito aqui: o script roda no lugar dele, e o método base roda só se o script falhar.

O script roda só no servidor lógico. Quando um método é chamado em um cliente, o método base roda. Um método é recusado, e a entrada deixada de fora, quando é estático, final, privado ou de pacote fora do pacote da base. Quando um método aparece em `returns` e em `calls`, `calls` vence e o log avisa.

#### `addTo`

`addTo` é `<fully.qualified.Class>.<member>`. O membro é um campo estático `Collection`, ou um getter estático sem argumentos escrito com os parênteses vazios, como `com.example.Registry.items()`. Quando tudo estiver registrado, o item novo é adicionado a essa coleção se ainda não estiver nela, e só quando o tipo de elemento da coleção aceita o item. Use para um mod que mantém a sua própria lista de itens, para que a cópia seja tratada como o original. Dentro de um objeto `set` aninhado, a mesma chave adiciona esse objeto, como um tier, a uma coleção.

#### O que uma cópia não recebe

Uma cópia é um objeto separado com os campos da base copiados, então o seguinte não passa para ela:

- Verificações de identidade como `== Items.IRON_PICKAXE`, e comparações de `getClass`. Código que testa pelo item base não reconhece a cópia.
- Registros indexados pelo item base: o modelo, o manipulador de cor, as tags dele, as entradas do JEI e as receitas. Dê à cópia os seus próprios.
- Efeitos colaterais do construtor, como um registro que o construtor da base fez.
- Campos que não aparecem em `set`. Os mutáveis continuam compartilhados com a base, então uma lista ou mapa em um é a mesma lista ou mapa no outro.

#### Ordem e requires

Um item derivado cuja base é outro item derivado, ou que reaproveita o objeto de outro, é construído depois dele. Se itens derivados dependerem uns dos outros em um ciclo, todos são registrados no log e deixados de fora. Um item derivado cujo `requires` não é atendido é pulado, então uma base de outro mod precisa do mesmo `requires`. Um nome de item já registrado é pulado.

Três coisas deixam o item inteiro de fora: a base não existe, a base é um item de bloco, ou a classe base é final.

#### Exemplo: uma cabeça de broca personalizada

O Immersive Engineering guarda todos os números de uma cabeça de broca em um único objeto, `perms`, que o item da cabeça possui. Um item derivado copia esse objeto antes de escrever nele, então uma cabeça sua não precisa de código nem de script. Copie a cabeça de aço do IE e altere os números que quiser. A broca aceita qualquer item que seja uma cabeça de broca, então a nova cabeça entra na broca como as cabeças do próprio IE.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

O pacote precisa de dois arquivos de textura além do arquivo do item. Os dois recolorem uma textura do IE, então o pacote não traz nenhum PNG.

`assets/mypack/textures/item/drillhead_tungsten.png.json` é o ícone da cabeça. O item pega o seu modelo dessa textura, como qualquer item de pacote.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` é a textura que a broca desenha na cabeça.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

O que cada entrada faz:

| Entrada                | O que altera                                                                                                |
| ---------------------- | ----------------------------------------------------------------------------------------------------------- |
| `perms.drillSize`      | A largura e a altura da área que a broca quebra, em blocos                                                  |
| `perms.drillDepth`     | Quantos blocos de profundidade ela quebra                                                                   |
| `perms.drillSpeed`     | Velocidade de mineração                                                                                     |
| `perms.drillAttack`    | Dano de ataque                                                                                              |
| `perms.maxDamage`      | Quanto desgaste a cabeça aguenta antes de quebrar                                                           |
| `perms.texture`        | A textura que a broca desenha para esta cabeça: um `mod:path` em `textures/`, sem a pasta e sem o `.png`    |
| `perms.repairMaterial` | Os itens que reparam a cabeça. Uma string que começa com `#` é uma tag de item                              |
| `perms.drillLevel`     | O nível de mineração, um nome de tier do vanilla: `wood`, `stone`, `iron`, `gold`, `diamond` ou `netherite` |

`perms` é um campo do item da cabeça, então `set` entra nele e o copia primeiro. A cabeça de aço do IE mantém os próprios números.

A dica da cabeça mostra 5x5x2, Netherite, velocidade 14, ataque 9 e durabilidade 20000, e a broca desenha a nova textura. Para mudar o nível em si, escreva só o nome do tier. Um objeto em `perms.drillLevel` faz uma cópia do tier com os seus números, e a dica continua mostrando o nome do tier de origem, como Diamond.

Para se dar a cabeça e uma broca que a segure:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

Uma cópia não recebe nenhuma receita da cabeça de aço do IE, então dê à nova cabeça uma receita própria.

#### Blocos derivados

`<namespace>/blocks/*.json`

Um bloco derivado é um bloco próprio que roda sobre o comportamento de outro bloco. Ele funciona como um item derivado, com `block` no lugar de `item`: o arquivo recebe uma cópia da classe e dos campos do bloco base sob o próprio nome de registro, e o bloco base fica inalterado. Um arquivo em `blocks/` com uma chave `block` é lido como bloco derivado. A cópia recebe os próprios estados de bloco, com as mesmas propriedades e o mesmo estado padrão da base, e o próprio nome de tabela de saque, a menos que a base nomeie um, além do blockstate gerado, do modelo do item e da tabela de saque, para que o bloco seja desenhado como a base e solte a si mesmo.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Chave         | Obrigatória | Valor                                           | Padrão | O que faz                                                                                                                                                                                     |
| ------------- | ----------- | ----------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | sim         | `<mod>:<block>`                                 |        | O bloco a copiar. Ele precisa estar registrado quando o bloco derivado carrega, então use `requires` para um mod que o fornece                                                                |
| `set`         | não         | objeto de caminho de campo com ponto para valor | nenhum | Escreve campos da cópia, como o `set` de um item derivado. É aplicado antes de os estados de bloco serem montados                                                                             |
| `returns`     | não         | objeto de nome de método para constante         | nenhum | Faz métodos da cópia devolverem uma constante, como o `returns` de um item derivado                                                                                                           |
| `calls`       | não         | objeto de nome de método para script            | nenhum | Executa um script quando o jogo chama um método da cópia, como o `calls` de um item derivado, por exemplo `useWithoutItem`. Um script que não devolve nada deixa o comportamento base rodando |
| `name`        | não         | texto                                           | nenhum | O nome de exibição do bloco e do seu item. Uma entrada `getName` em `returns` vence para o bloco                                                                                              |
| `creativeTab` | não         | nome da aba                                     | nenhum | A aba criativa que lista o item do bloco                                                                                                                                                      |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`              | nenhum | Adiciona o bloco novo a uma coleção estática de outra classe, como o `addTo` de um item derivado                                                                                              |
| `requires`    | não         | lista de ids de mods                            | nenhum | Deixa o bloco de fora quando um mod listado não está carregado                                                                                                                                |
| `inherits`    | não         | o arquivo do bloco pai                          | nenhum | Pega as chaves do pai. Um `set` do filho substitui o do pai inteiro, não é mesclado                                                                                                           |

Nomes de campos e métodos, objetos aninhados e as regras do que uma cópia não recebe são os de um item derivado acima. Um nome de bloco já registrado é pulado. Para um bloco derivado, as linhas do log abaixo que dizem `Derived item {}` passam a dizer `Derived block {}`.

Uma cópia de um bloco `container` ou detector do pacote se comporta como sua base, mas os vínculos de contêiner não são copiados: eles ficam com a base. Uma cópia de detector dispara o nome de detector da base. O log avisa sobre ambos.

#### Mensagens do log

`{}` representa um nome ou valor que o log preenche.

| Mensagem                                                                                                                  | O que significa                                                                                 |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` está ausente ou não é um nome de item                                                    |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` ou `components` não é um objeto                                       |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Uma chave da lista acima está num item derivado                                                 |
| `An item named {} is already registered, skipping the pack definition`                                                    | O nome de registro já está em uso                                                               |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | O item base não existe; adicione `requires` para o mod dele                                     |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | A base é um item de bloco                                                                       |
| `A block named {} is already registered, skipping the pack definition`                                                    | O nome de registro de um bloco derivado já está em uso                                          |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | O nome de registro do item do bloco já está em uso, então o bloco não tem item                  |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | O bloco base não tem item para copiar, então o bloco derivado não tem nenhum                    |
| `Derived block {} could not make its item, leaving it out`                                                                | Um erro impediu o item do bloco; o stack trace segue                                            |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | Não foi possível ler o arquivo de blockstate do bloco base                                      |
| `Registered {} derived block(s) from packs`                                                                               | A linha de resumo, com a quantidade de blocos derivados criados                                 |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | A classe base é final                                                                           |
| `Could not make a class for derived item {}`                                                                              | Falhou a definição da classe da cópia; o stack trace segue                                      |
| `Derived item {} could not be made, leaving it out`                                                                       | Outro erro impediu o item; o stack trace segue                                                  |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Um ciclo entre bases ou objetos reaproveitados; cada item nele é deixado de fora                |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` e uma entrada `getName` em `returns` estão ambos definidos                               |
| `Derived item {} could not take its components, the base components stay: {}`                                             | Aplicar os `components` do item falhou; a causa segue                                           |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | Um nome em `components` não é um componente registrado, ou o componente não tem codec           |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | O codec do componente recusou o valor; a mensagem dele segue                                    |
| `{} has no field named {}`                                                                                                | Um caminho em `set` não nomeia campo algum                                                      |
| `{} has no method named {}`                                                                                               | Um nome em `returns` ou `calls` não corresponde a método algum                                  |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Um método sobrecarregado precisa de `name(type,type)`                                           |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Duas chaves de `returns` nomeiam o mesmo método                                                 |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | O método é recusado: é estático, final, privado, de pacote, ou não devolve nada                 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | A constante é do tipo errado para o método                                                      |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Uma pilha ou entrada de registro em `returns` cita algo que nunca foi registrado                |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Um objeto aninhado em um método com parâmetros                                                  |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Não há objeto de origem para copiar                                                             |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | O método devolveu null na base                                                                  |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | O método é recusado: é estático, final, privado ou de pacote                                    |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | O valor de `calls` não é um objeto com um `script` ou um `scriptFile`                           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Um método aparece nas duas chaves, e só o script roda                                           |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Duas chaves de `calls` nomeiam o mesmo método                                                   |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | O script não compilou ou gerou um erro; registrado uma vez por método                           |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | O valor não pode ser convertido para o tipo de retorno do método; registrado uma vez por método |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Chamar o método na base falhou                                                                  |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Escrever um campo falhou; a causa segue                                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Um caminho passa por um campo que é null                                                        |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | O caminho termina em um campo estático                                                          |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Um objeto aninhado em um campo que é null                                                       |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | O valor não cabe no tipo do campo; veja a tabela de valores                                     |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Um objeto reaproveitado não existe naquele caminho                                              |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Um caminho ou objeto aninhado entra em um array ou coleção                                      |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Um enum, um `record` como objeto aninhado, ou um objeto `java.`                                 |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | Um caminho por um record nomeia um campo que o record não tem                                   |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | Um caminho entra em um campo de record que não guarda um record                                 |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Um objeto aninhado tem uma chave além de `set`, `returns` e `addTo`                             |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Um `set` ou `returns` aninhado não é um objeto                                                  |
| `Could not make a material named {} for derived item {}`                                                                  | A cópia do tier falhou                                                                          |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` não tem classe e membro                                                                 |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | O membro não foi encontrado                                                                     |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | O membro não é uma coleção                                                                      |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | O tipo de elemento da coleção não aceita o item                                                 |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` falhou, por exemplo a classe não existe                                                 |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Uma string `#` em um campo de tag cita uma tag que o registro não consegue montar               |
| `Registered {} derived item(s) from packs`                                                                                | A linha de resumo, com a quantidade de itens criados                                            |

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](02-how-packs-work.md) · [Próximo →](03-blocks-and-items-2.md)
