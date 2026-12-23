[Índice](../../HOWTO.md#português-portugal) · [← Anterior](02-how-packs-work.md) · [Seguinte →](03-blocks-and-items-2.md)

# Blocos e itens

## Blocos

*blocos e itens*

`<namespace>/blocks/*.json`

Cada chave dentro de `variants` é um bloco, registado sob o namespace do pacote: um ficheiro com `ruby_ore` e `deep_ruby_ore` regista `mypack:ruby_ore` e `mypack:deep_ruby_ore`, partilhando todas as definições que o ficheiro escreve fora de `variants`. O nome do próprio ficheiro é apenas um agrupamento.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa. Uma chave marcada para um tipo só é lida por esse tipo.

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

| Tipo         | O que obténs                                                                                                                                                                                                                                                                     |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Um bloco simples. Usado quando falta o `type`                                                                                                                                                                                                                                    |
| `ore`        | Larga algo que não é ele próprio, com fortuna e toque de seda                                                                                                                                                                                                                    |
| `falling`    | Cai como a areia ou o cascalho                                                                                                                                                                                                                                                   |
| `slab`       | Inferior, superior e duplo, e dois deles juntam-se na mão                                                                                                                                                                                                                        |
| `stairs`     | Cantos e inclinações tratados para ti                                                                                                                                                                                                                                            |
| `fence`      | Liga-se aos vizinhos e às cercas de outros mods                                                                                                                                                                                                                                  |
| `pane`       | Liga-se como as placas de vidro                                                                                                                                                                                                                                                  |
| `wall`       | Liga-se como os muros de pedregulho, com a forma de poste                                                                                                                                                                                                                        |
| `door`       | Duas casas de altura, abre à mão e responde à redstone                                                                                                                                                                                                                           |
| `trapdoor`   | Uma aba articulada no topo ou na base de um bloco, aberta à mão ou por redstone                                                                                                                                                                                                  |
| `fence_gate` | Um portão numa linha de cerca, aberto à mão ou por redstone, e rebaixado onde encontra um muro                                                                                                                                                                                   |
| `banner`     | Um estandarte num poste ou contra uma parede, dezasseis rotações de pé, com o teu próprio desenho                                                                                                                                                                                |
| `ladder`     | Escalável, colocada contra uma parede                                                                                                                                                                                                                                            |
| `torch`      | Colocação na parede e no chão, com uma partícula. Emite a `light` da variante tal como escrita, por isso uma tocha a `0` não emite nenhuma                                                                                                                                       |
| `portway`    | Adiciona-se à lista de paragens de quem o usa e abre um menu para viajar até qualquer uma delas, com limites, custos e passagens opcionais. Tem um ou dois blocos de altura e pode ficar virado para o jogador. Tem entidade de bloco                                            |
| `bell`       | Um sino como o das aldeias do jogo: toca quando usado de lado, por redstone ou quando um projétil o atinge, balança na sua armação e faz brilhar os invasores próximos. O seu blockstate traz a orientação e a forma como está pendurado                                         |
| `log`        | Roda para a face contra a qual o colocas, e traz a tag `minecraft:logs` para que o abate de árvores e o Blast Plaster o tratem como tronco                                                                                                                                       |
| `pillar`     | Roda para a face contra a qual o colocas, como o `log`, mas não traz a tag `minecraft:logs`, por isso o abate de árvores e o Blast Plaster deixam-no em paz                                                                                                                      |
| `carpet`     | Uma camada fina com um dezasseis avos de bloco de altura, como o tapete do jogo. Não pode ser colocado sobre o ar, e parte-se e solta o item quando o bloco por baixo desaparece                                                                                                 |
| `leaves`     | Decai, tosquia-se, tinge-se e larga um rebento, e traz a tag `minecraft:leaves`. Deixadas `opaque`, desenham-se sólidas, como folhas rápidas; define `"opaque": false` para ver através delas                                                                                    |
| `sapling`    | Cresce numa árvore ou numa das tuas estruturas                                                                                                                                                                                                                                   |
| `crop`       | Cresce por fases, larga uma semente e um item de produção, sementes de trigo e trigo para o que o ficheiro deixar de fora; com `tall`, vários blocos de altura                                                                                                                   |
| `flower`     | Uma planta de um bloco que assenta em solo; com `tall`, vários blocos de altura, posta inteira                                                                                                                                                                                   |
| `cane`       | Cresce para cima numa coluna, como as canas ou o cato                                                                                                                                                                                                                            |
| `vine`       | Trepa e pende dos lados dos blocos. Com `growth` cresce para baixo até `maxHeight` e, com `spread`, alcança lateralmente as paredes vizinhas; sem ele, fica como foi colocada                                                                                                    |
| `portal`     | Envia para outra dimensão tudo o que entra                                                                                                                                                                                                                                       |
| `container`  | Guarda um inventário que um jogador pode abrir, de qualquer tamanho, e pode preencher-se a partir de uma tabela de saque da primeira vez que é aberto. Desenha-se como um bloco normal ou como um baú, conforme o pacote pedir. Sem um objeto `container` tem três filas de nove |

### Chaves de ficheiro

*blocos*

| Chave                           | Obrigatório                                | Valor                                                           | Predefinição                                                                                                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------- | ------------------------------------------ | --------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | sim, exceto se `compressable` indicar `of` | objeto de nome de variante para variante                        |                                                                                                                | Um bloco por entrada. A chave é o seu nome de registo, e dá nome ao seu blockstate, aos seus modelos, às suas texturas e à sua chave de idioma                                                                                                                                                                                                                                                                                                                                                                            |
| `type`                          | não                                        | um dos tipos acima                                              | `basic`                                                                                                        | A forma que o bloco toma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `material`                      | não                                        | um dos [materiais de blocos](11-reference.md#listas-de-valores) | `rock`; `banner`: `wood`                                                                                       | O bloco faz o que esse material fazia na 1.12.2: se larga alguma coisa quando partido à mão, como os êmbolos o tratam, se a lava lhe pega fogo, se o líquido a fluir o leva e se um bloco colocado o substitui. Um `log` é sempre `wood`, `leaves` sempre `leaves`, uma `vine` `vine`, uma `torch` ou `ladder` `circuits`, uma `crop` `plants`, e `stairs` e um `wall` comportam-se como o seu `modelBlock`                                                                                                               |
| `soundType`                     | não                                        | um dos [tipos de som](11-reference.md#listas-de-valores)        | `stone`; `wood` para um `log`, `plant` para `leaves` e uma `crop`, o do `modelBlock` para `stairs` e um `wall` | Passos, quebra e colocação                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `mapColor`                      | não                                        | uma das [cores de mapa](11-reference.md#listas-de-valores)      | a do material                                                                                                  | Como aparece num mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `harvestTool`                   | não                                        | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                      | `pickaxe`                                                                                                      | Que ferramenta o colhe, escrita para ti nas tags `mineable` do jogo; `sword` vai para `resourcedatapackloader:mineable/sword`, que as ferramentas `sword` do próprio pacote extraem. Para os itens largados, só importa num material que precise de ferramenta. Tal como na 1.12.2, uma picareta também extrai `rock`, `iron` e `anvil` à velocidade máxima, e um machado `wood`, `plants` e `vine`. Qualquer outro nome, como `shears`, é registado e deixado de fora                                                    |
| `harvestToolLevel`              | não                                        | 0 a 4                                                           | `0`                                                                                                            | 0 madeira, 1 pedra, 2 ferro, 3 diamante, 4 netherite, escrito para ti nas tags `needs_*_tool`. Um bloco `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` ou `wall` ignora-o e toma o `harvestLevel` da variante, como na 1.12.2                                                                                                                                                                                                                                                           |
| `silkHarvest`                   | não                                        | booleano                                                        | `true`                                                                                                         | Se o toque de seda devolve o próprio bloco. `true`: devolve. `false`: não devolve, e o bloco larga o que largaria sem toque de seda                                                                                                                                                                                                                                                                                                                                                                                       |
| `opensWith`                     | não                                        | id de item                                                      | nenhum                                                                                                         | Faz do bloco um cofre trancado: partir o bloco larga o próprio bloco, e clicar com o botão direito com o item indicado consome um, toca o som de quebra do bloco, paga a lista `drops` da variante e remove o bloco. Qualquer outro clique mostra na barra de ação a linha `block.<pack>.<block>.locked` dos ficheiros de idioma                                                                                                                                                                                          |
| `openSound`                     | não                                        | nome de som                                                     | o som de quebra                                                                                                | O que um cofre trancado toca quando aberto em vez do seu som de quebra. Um nome da 1.12.2 continua a ser lido, ver [nomes de sons](11-reference.md#listas-de-valores)                                                                                                                                                                                                                                                                                                                                                     |
| `expDrop`                       | não                                        | objeto com `min` e `max`                                        | nenhum                                                                                                         | Experiência largada quando um jogador parte o bloco, ou um mob do pacote que recolhe experiência o escava; êmbolos, água e explosões não largam nenhuma. O Toque de Seda só a retira quando `silkHarvest` é `true`                                                                                                                                                                                                                                                                                                        |
| `creativeTab`                   | não                                        | nome de separador                                               | nenhum                                                                                                         | O separador em que aparece, ver [Separadores criativos](03-blocks-and-items-2.md#separadores-criativos)                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `renderLayer`                   | não                                        | `solid`, `cutout`, `cutout_mipped`, `translucent`               | conforme o tipo                                                                                                | Como é desenhado. Por predefinição, `cutout_mipped` para `pane` e para `leaves`, `cutout` para `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` e `bell`, `translucent` para `portal` e `solid` nos restantes (ou `cutout` quando `opaque` é false). Aplica-se também a um modelo que forneça por si; um valor definido por si prevalece                                                                                                                                                |
| `opaque`                        | não                                        | booleano                                                        | `true`                                                                                                         | `true`: bloqueia por completo a vista e a luz. `false`: não bloqueia. A predefinição é `false` para um contentor com modelo de baú; o mesmo vale para `sapling`, `flower`, `crop`, `cane` e `vine`                                                                                                                                                                                                                                                                                                                        |
| `fullCube`                      | não                                        | booleano                                                        | igual a `opaque`                                                                                               | `true`: preenche todo o seu espaço. `false`: não preenche                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `lightOpacity`                  | não                                        | 0 a 255                                                         | `255` quando opaco, caso contrário `0`                                                                         | Quanta luz absorve: 15 ou mais bloqueia-a toda, e `0` deixa a luz solar passar diretamente. Uma `slab` mantém a do próprio jogo, e um contentor com modelo de baú deixa passar a luz                                                                                                                                                                                                                                                                                                                                      |
| `slipperiness`                  | não                                        | número decimal                                                  | `0.6`                                                                                                          | O gelo é `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `flammability`                  | não                                        | número inteiro                                                  | `0`                                                                                                            | Com que facilidade o fogo o consome                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fireSpread`                    | não                                        | número inteiro                                                  | `0`                                                                                                            | Com que facilidade o fogo se espalha a partir dele                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `enchantPower`                  | não                                        | número, 0 a 15                                                  | `0`                                                                                                            | Quanta potência este bloco soma à mesa de encantamentos quando está no anel à volta da mesa, como fazem as estantes. Uma estante vale `1`; a mesa lê no máximo 15 de potência no total                                                                                                                                                                                                                                                                                                                                    |
| `explosionResistanceDivisor`    | não                                        | número decimal                                                  | `1.0`                                                                                                          | Divide a `resistance` de cada variante contra explosões                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `modelBlock`                    | não                                        | nome de bloco                                                   | `minecraft:stone`                                                                                              | Bloco cujo modelo é emprestado quando o teu não inclui textura nem modelo próprio                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `itemModel`                     | não                                        | `state`, `item`                                                 | `state`                                                                                                        | `state` segue o blockstate, `item` procura o seu próprio ficheiro, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `tint`                          | não                                        | `biome`, `none` ou uma cor hexadecimal                          | nenhum                                                                                                         | Precisa de um `tintindex` no modelo para aparecer                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `plantTypes`                    | não                                        | lista de [tipos de planta](11-reference.md#listas-de-valores)   | nenhum                                                                                                         | O que pode ser plantado nele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `needsOxygen`                   | não                                        | `true`, `false`                                                 | `true`                                                                                                         | true por predefinição; false mantém o bloco vivo em planetas do Ad Astra sem oxigénio                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `behavesAs`                     | não                                        | lista de `till`, `path`, `bush`, `animals`                      | nenhum                                                                                                         | Comportamentos do vanilla a assumir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `blocksSpawns`                  | não                                        | objeto com `radius`, `mobs`, `entities`                         | nenhum                                                                                                         | Os spawns naturais de mobs dentro de `radius` deste bloco são interrompidos. Ver [Escudos contra spawn e meteorologia](#escudos-contra-spawn-e-meteorologia)                                                                                                                                                                                                                                                                                                                                                              |
| `blocksWeather`                 | não                                        | objeto com `radius`                                             | nenhum                                                                                                         | A chuva e a neve param nas colunas dentro de `radius` deste bloco. Ver [Escudos contra spawn e meteorologia](#escudos-contra-spawn-e-meteorologia)                                                                                                                                                                                                                                                                                                                                                                        |
| `bounds`                        | não                                        | lista de seis números, 0 a 1                                    | bloco inteiro                                                                                                  | O contorno que miras, como `[x1, y1, z1, x2, y2, z2]`, e a caixa de colisão também, a menos que `collision` defina a sua                                                                                                                                                                                                                                                                                                                                                                                                  |
| `collision`                     | não                                        | `false`, ou uma lista de seis números, 0 a 1                    | o do próprio bloco                                                                                             | Aquilo em que as entidades batem e onde pousam, como `[x1, y1, z1, x2, y2, z2]`. `false`: atravessam o bloco. Uma caixa ou valor inválido regista uma linha e é ignorado.                                                                                                                                                                                                                                                                                                                                                 |
| `speedFactor`                   | não                                        | número, 0 ou mais                                               | `1`                                                                                                            | Em cada tick que uma entidade passa sobre o bloco, a sua velocidade é multiplicada por este valor. Abaixo de `1` abranda, acima de `1` acelera.                                                                                                                                                                                                                                                                                                                                                                           |
| `jumpFactor`                    | não                                        | número, 0 ou mais                                               | `1`                                                                                                            | Multiplica o salto de um mob ou jogador que salta do bloco. `0` impede o salto.                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`                      | não                                        | lista de ids de mods ou namespaces de pacotes                   | nenhum                                                                                                         | O ficheiro é ignorado, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `particle`                      | só torch                                   | `none`, `flame`, `colored`                                      | `flame`                                                                                                        | A partícula por cima de uma tocha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `particleColor`                 | só torch                                   | cor hexadecimal                                                 | `FFFFFF`                                                                                                       | Usada quando `particle` é `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `smoke`                         | só torch                                   | booleano                                                        | `true`                                                                                                         | `true`: deita fumo. `false`: não deita                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `leafSapling`                   | só leaves                                  | nome de bloco                                                   | nenhum                                                                                                         | O rebento que largam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `leafSaplingChance`             | só leaves                                  | número inteiro                                                  | `5`                                                                                                            | Probabilidade em percentagem, de 0 a 100, de uma folha partida largar o rebento. Quanto mais alta, mais vezes o larga, e cada nível de fortuna soma 2.                                                                                                                                                                                                                                                                                                                                                                    |
| `seed`                          | só crop                                    | nome de item                                                    | `minecraft:wheat_seeds`                                                                                        | O item que a planta, e o que uma colheita por amadurecer larga                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `produce`                       | só crop                                    | nome de item                                                    | `minecraft:wheat`                                                                                              | O que a colheita rende                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `maxAge`                        | só crop                                    | número inteiro                                                  | `7`                                                                                                            | Quantas fases de crescimento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `growth`                        | só plantas                                 | objeto                                                          | nenhum                                                                                                         | Ver [Crescimento](#crescimento)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `tall`                          | crop, flower                               | objeto                                                          | nenhum                                                                                                         | Vários blocos de altura. Ver [Plantas altas](#plantas-altas)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sapling`                       | só sapling                                 | objeto                                                          | nenhum                                                                                                         | Ver [Rebentos](#rebentos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `portal`                        | só portal                                  | objeto                                                          | nenhum                                                                                                         | Ver [Portais e passagens](06-the-world-1.md#portais-e-passagens)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `container`                     | só container                               | objeto                                                          | nenhum                                                                                                         | Ver [Contentores](#contentores)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway`                       | só em rotas                                | objeto                                                          | nenhum                                                                                                         | Ver [Rotas](#rotas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bell`                          | só bell                                    | objeto                                                          | nenhum                                                                                                         | Ver [Sinos](#sinos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                        | não                                        | `true` ou `false`                                               | `true`                                                                                                         | Só para `log`: `false` deixa o bloco fora da tag `minecraft:logs`, o que é o que o `pillar` faz                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight`                        | não                                        | número a partir de 0                                            | nenhum                                                                                                         | Peso transportado do item do bloco, na unidade dos ficheiros de pesos. Prevalece sobre cada entrada dos ficheiros de pesos. Ver [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                                            |
| `contactDamage`                 | não                                        | objeto                                                          | nenhum                                                                                                         | Fere as criaturas vivas que estão sobre o bloco, como o magma do vanilla faz: `amount` de dano (`1.0`, de 0 para cima) de `damageType` (`hot_floor`) a cada `every` ticks (`20`, pelo menos 1). Os fluidos usam as suas chaves `creatures` em vez disso                                                                                                                                                                                                                                                                   |
| `contactDamage.skipsFireImmune` | não                                        | booleano                                                        | `true`                                                                                                         | `true` poupa a criatura imune ao fogo ao dano. `false` fere-a também                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `contactDamage.sneakSafe`       | não                                        | booleano                                                        | `false`                                                                                                        | `true` poupa o jogador que está agachado ao dano. `false` fere-o também                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `randomTick`                    | não                                        | objeto                                                          | nenhum                                                                                                         | O bloco transforma-se noutro bloco no seu próprio tick aleatório. `becomes` é o estado de bloco em que se transforma (obrigatório), `chance` é a probabilidade por tick aleatório (`0` a `1`, predefinição `1`) e `sound` é um som tocado no bloco quando muda (predefinição nenhum). O `randomTickSpeed` do mundo tem de estar acima de 0. Aplica-se a blocos simples e aos tipos baseados neles, não a plantas, fluidos nem outros tipos com tick próprio. Um bloco com `spreadsOnto` continua a espalhar-se como antes |
| `detector`                      | não                                        | nome, como `gate_sensor`                                        | nenhum                                                                                                         | Faz o bloco comunicar as mudanças de redstone. Recebe um estado de bloco `powered`, que liga e desliga conforme a energia de redstone chega e sai dele, e dispara um evento `detector_change`. Funciona só em blocos `basic`, `ore` e `container`. Caso contrário, o RDPL regista um erro e ignora `detector`.                                                                                                                                                                                                            |
| `detectorOnPlace`               | não                                        | booleano                                                        | `false`                                                                                                        | Só com `detector`. `true`: colocar o bloco também dispara `detector_change`, esteja ou não ligado. `false`: só dispara quando a energia muda mais tarde                                                                                                                                                                                                                                                                                                                                                                   |

Um bloco com `detector` comunica as mudanças de redstone aos scripts, como um [evento `detector_change`](09-control-1.md#eventos-de-script). O seu estado `powered` fica guardado com o mundo, por isso um reinício não perde nada. Os dois estados desenham-se com a variante que o ficheiro de estados de bloco já indica, e o modelo é o mesmo para cada um, pelo que o ficheiro de estados não precisa de variantes `powered`. Um detetor colocado ao lado de energia regista-a como ligada sem disparar, a menos que `detectorOnPlace` seja `true`. Juntar `detector` a blocos já colocados carrega-os desligados, e comunicam na sua próxima atualização de vizinhança. Remover `detector` de um pacote carrega todos os detetores como o bloco simples, sem o estado `powered`.

### Camadas comprimidas

*blocos*

`compressable` empilha camadas sobre a primeira variante de um ficheiro de bloco. Essa variante é a camada 0, e cada ficheiro gera apenas um conjunto de camadas. A camada n é um bloco próprio, `<name>_compressed_<n>`, com n de 1 a 20. A dureza e a resistência crescem a cada camada, cada camada larga a si mesma, e a ferramenta e o som vêm da base.

Cada camada recebe também a etiqueta de item e bloco `c:compressed/<name>/<n>x`, e uma textura mais escura do que a da camada de baixo, com uma moldura que cresce. Uma base que arde dá a cada camada dez vezes o tempo de combustão da camada abaixo. O tempo de combustão para em 2147483647.

Um bloco `container` ou um bloco com `detector` não pode ser a base, uma vez que as camadas são blocos simples, sem nenhum dos dois. O RDPL regista um erro e não cria camadas para ele.

Um ficheiro sem bloco próprio pode comprimir um item em vez disso, com `item`. A camada 0 é então um bloco que o RDPL cria, `<name>_compressed_0`: nove do item formam-na, e ela volta a nove. A textura é a do próprio item sobre um fundo da cor do item, escurecida. Como em Additional Compression, a camada 0 tem dureza 6 e arde dez vezes mais do que um item, e as etiquetas começam em `1x` para a camada 0.

Para desenhar as camadas tu próprio, coloca um PNG onde o RDPL desenharia um: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, em que `<namespace>` é o namespace do ficheiro e `<n>` é o número da camada. O RDPL desenha apenas as camadas que os teus packs não incluem, por isso podes substituir uma camada ou todas. Para manter o escurecimento e a moldura do RDPL mas partir de outra imagem, dá ao ficheiro uma `texture` em vez disso, e cada camada é construída a partir dela.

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

| Chave     | Obrigatório                | Valor                              | Predefinição   | O que faz                                                                                                                                                                                                                                                                                                |
| --------- | -------------------------- | ---------------------------------- | -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sim                        | 1 a 20                             |                | Quantas camadas construir sobre a camada 0. Se o valor for reduzido mais tarde, os blocos colocados mantêm-se; os IDs das camadas removidas são lidos como a camada mais alta que restar                                                                                                                 |
| `of`      | só sem `variants` e `item` | `id`, ex.: `minecraft:cobblestone` | nenhum         | O bloco a comprimir num ficheiro sem `variants`: um bloco de outro modo, um bloco vanilla ou um bloco que um pack define                                                                                                                                                                                 |
| `item`    | só sem `variants` e `of`   | `id`, ex.: `minecraft:flint`       | nenhum         | O item a comprimir num ficheiro sem `variants`: um item de outro modo ou um item vanilla. A camada 0 é um bloco que o RDPL cria a partir de nove deles                                                                                                                                                   |
| `texture` | não                        | caminho da textura                 | modelo da base | A textura base a partir da qual as camadas são construídas, em vez da que o RDPL lê do modelo da base ou do item                                                                                                                                                                                         |
| `recipes` | não                        | booleano                           | `true`         | `true` adiciona as receitas `<name>_compress_<n>` e `<name>_decompress_<n>`: nove da camada n-1 numa grelha 3x3 dão uma da camada n, e uma volta a nove. Para um `item`, `_compress_0` e `_decompress_0` transformam nove itens na camada 0 e vice-versa. `false` não adiciona nenhum dos dois conjuntos |

### Chaves de variantes

*blocos*

| Chave           | Obrigatório | Valor                                | Predefinição          | O que faz                                                                                                                                                                                                            |
| --------------- | ----------- | ------------------------------------ | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | não         | número decimal                       | `1.0`                 | Quanto tempo demora a partir. A obsidiana é `50`, `-1` é inquebrável                                                                                                                                                 |
| `resistance`    | não         | número decimal                       | `5.0`                 | Resistência a explosões como a 1.12.2 a lê: o bloco fica com três quintos do valor, por isso `10` dá os `6` da pedra                                                                                                 |
| `light`         | não         | 0 a 15                               | `0`                   | Luz emitida                                                                                                                                                                                                          |
| `harvestLevel`  | não         | 0 a 4                                | `0`                   | O nível de ferramenta de um bloco `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` ou `wall`, no lugar do `harvestToolLevel` do ficheiro. Os outros tipos seguem o valor do ficheiro |
| `rarity`        | não         | `common`, `uncommon`, `rare`, `epic` | `common`              | Cor do nome na dica                                                                                                                                                                                                  |
| `maxSize`       | não         | 1 a 64                               | `64`                  | Tamanho da pilha                                                                                                                                                                                                     |
| `tags`          | não         | lista de ids de tags                 | nenhum                | Tags de blocos e itens em que esta variante é escrita, como `forge:ores/ruby` na 1.20.1 ou `c:ores/ruby` na 1.21.1. Os ficheiros de tags são gerados para ti                                                         |
| `drops`         | não         | lista de itens largados              | larga-se a si próprio | O que se obtém ao parti-lo                                                                                                                                                                                           |
| `contactDamage` | não         | objeto                               | o do ficheiro         | Substitui o `contactDamage` do ficheiro nesta variante; `{ "amount": 0 }` desliga-o                                                                                                                                  |
| `container`     | não         | objeto com `rows` e `columns`        | o do ficheiro         | Num bloco contentor, o tamanho próprio desta variante. Ver [Contentores](#contentores)                                                                                                                               |
| `portal`        | só portal   | objeto                               | o do ficheiro         | O portal próprio desta variante no lugar do do ficheiro, escrito como em [Portais e passagens](06-the-world-1.md#portais-e-passagens). O ficheiro continua a precisar de um seu                                      |

**Os nomes são permanentes.** A chave de uma variante é escrita em todos os mundos guardados que a contêm. Renomeá-la mais tarde transforma os blocos colocados em ar, a menos que uma [renomeação de registo](02-how-packs-work.md#renomeações-de-registo) mapeie o nome antigo para o novo. Um ficheiro pode conter tantas variantes quantas quiser; cada uma é um bloco por si só, e uma chave `meta` de um pacote da 1.12.2 é ignorada com uma nota no registo.

### Itens largados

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

| Chave         | Obrigatório | Valor                       | Predefinição                                | O que faz                                                                                                                                                                                                                                                                                                                         |
| ------------- | ----------- | --------------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | um dos dois | nome de bloco ou item       |                                             | O que é largado                                                                                                                                                                                                                                                                                                                   |
| `entity`      | um dos dois | nome de entidade            |                                             | Uma entidade libertada quando o bloco se parte, em vez de um item                                                                                                                                                                                                                                                                 |
| `amount`      | não         | número inteiro ou intervalo | `1`                                         | Quantos                                                                                                                                                                                                                                                                                                                           |
| `chance`      | não         | 0 a 100                     | `100`, ou `0` quando `guaranteed` é `false` | Com que frequência o item é largado                                                                                                                                                                                                                                                                                               |
| `weight`      | não         | número inteiro              | `0`                                         | Acima de zero, a entrada junta-se a um conjunto que dá exatamente um item. Ver abaixo                                                                                                                                                                                                                                             |
| `bonusChance` | não         | lista de inteiros           | nenhum                                      | Lista de probabilidades em percentagem, uma por nível de fortuna, a começar sem fortuna. Cada uma é a probabilidade de o item sair mais uma vez, a mesma quantidade de novo, sorteada com os mesmos dados de `chance`, pelo que nunca acrescenta mais de um extra. A última entrada vale também para níveis de fortuna mais altos |
| `guaranteed`  | não         | booleano                    | `true`                                      | Atalho antigo para `chance`. `true` é `100`, `false` é `0`                                                                                                                                                                                                                                                                        |

Cada entrada sem `weight` é decidida por si só, por isso um bloco com três delas pode largar as três, ou nenhuma. Dá um `weight` às entradas e deixam de ser independentes: formam um único conjunto, do qual é escolhida exatamente uma de cada vez que o bloco se parte, com probabilidades proporcionais aos pesos. Acima, o diamante e a esmeralda partilham um conjunto na proporção de um para quatro, por isso um dos dois sai sempre e é a esmeralda quatro vezes em cinco, enquanto o rubi e o carvão são decididos em separado e o peixe-prata é, mais uma vez, um caso à parte. Os itens e as entidades formam conjuntos separados, por isso um item ponderado e uma entidade ponderada não competem.

Uma entrada que indique uma `entity` liberta uma onde o bloco estava, virada para um lado aleatório, e um mob recebe o tratamento de spawn habitual para a dificuldade local, por isso chega com o equipamento e os efeitos que teria tido. `amount` decide quantas, `chance` com que frequência, `weight` coloca-a no conjunto de entidades. Acontece quando o bloco se parte, seja como for que se partiu, por isso uma explosão ou um êmbolo libertam-nas tal como uma picareta. `bonusChance` e a fortuna não significam nada para uma entidade e são ignorados.

Um item largado que nomeia tanto um `block` como uma `entity` usa a entidade e avisa no registo.

Os itens largados são escritos numa tabela de saque gerada, `loot_tables/blocks/<name>.json` sob o namespace do pacote, a menos que o pacote inclua uma sua nesse caminho, caso em que é o ficheiro do pacote que o bloco usa e `drops` não é lido.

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

| Chave             | Obrigatório | Valor                                       | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ----------- | ------------------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | não         | número inteiro, ou `{ "min": 0, "max": 2 }` | `1`                | Só cultura. Quantos itens de cultura larga uma cultura totalmente crescida, sorteados em cada colheita. Um `min` de 0 pode não largar nada. As sementes não mudam. Com `tall` e `produceFrom: all`, cada parte madura também os sorteia                                                                                                         |
| `stages`          | não         | número inteiro                              | `16`               | Fases de crescimento até estar completo. Uma vine tenta crescer num tick aleatório em cada tantos                                                                                                                                                                                                                                               |
| `spread`          | não         | número inteiro                              | `0`                | Só vine. `0` ou `1` desliga o espalhamento para os lados. Acima disso, uma vine espalha-se um bloco para o lado apenas enquanto houver menos do que este número da mesma vine, ela incluída, a dois blocos de lado e um para cima ou para baixo dela, pelo que um número mais alto a deixa crescer mais densa. Nunca vai além do bloco seguinte |
| `maxHeight`       | não         | número inteiro                              | `3`                | Cane e vine. Que altura cresce a coluna, ou até onde uma vine pende; uma vine a `1` não cresce nem se espalha                                                                                                                                                                                                                                   |
| `soil`            | não         | lista de nomes de blocos                    | o habitual do tipo | Onde assenta                                                                                                                                                                                                                                                                                                                                    |
| `drop`            | não         | nome de item                                | nenhum             | Cane e vine. O que larga quando partida; uma flor larga-se a si própria                                                                                                                                                                                                                                                                         |
| `dropCount`       | não         | número inteiro                              | `1`                | Cane e vine. Quantos                                                                                                                                                                                                                                                                                                                            |
| `needsSky`        | não         | booleano                                    | `false`            | `true`: só cresce onde o céu é visível. `false`: o céu não é necessário                                                                                                                                                                                                                                                                         |
| `needsWater`      | não         | booleano                                    | `false`            | `true`: só cresce perto de água. `false`: a água não é necessária                                                                                                                                                                                                                                                                               |
| `waterRange`      | não         | número inteiro                              | `1`                | A que distância pode estar essa água                                                                                                                                                                                                                                                                                                            |
| `damage`          | não         | booleano                                    | `false`            | `true`: fere o que lhe tocar. `false`: não fere                                                                                                                                                                                                                                                                                                 |
| `damageAmount`    | não         | número decimal, meios corações              | `1.0`              | Quanto fere                                                                                                                                                                                                                                                                                                                                     |
| `breaksNeighbors` | não         | booleano                                    | `false`            | `true`: parte blocos colocados ao lado, como o cato. `false`: não parte nenhum                                                                                                                                                                                                                                                                  |

### Plantas altas

*blocos*

Um objeto `tall` faz de uma colheita ou de uma flor uma planta de vários blocos de altura. Uma colheita sobe pelas suas partes à medida que envelhece, e uma flor é posta inteira, como uma planta dupla do vanilla.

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

| Chave         | Obrigatória | Valor                                                                            | Predefinição                                | O que faz                                                                                                                                                                                                                                                                                                           |
| ------------- | ----------- | -------------------------------------------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | não         | objeto                                                                           | nenhum                                      | Presente: a planta tem `parts` blocos de altura quando crescida. Ausente: tem um bloco                                                                                                                                                                                                                              |
| `parts`       | não         | inteiro de `2` a `4`                                                             | `3`                                         | Blocos de altura. Regista `<name>_part1` até `<name>_part<parts - 1>` ao lado da base. Um valor fora do intervalo é cortado para ele                                                                                                                                                                                |
| `rise`        | não         | lista de `parts - 1` inteiros, cada um de `1` a `maxAge`, estritamente crescente | `ceil(maxAge * n / parts)` para a parte `n` | Só colheita. A idade da base em que a parte `n` aparece. Uma lista inválida é um erro no registo e usa-se a predefinição                                                                                                                                                                                            |
| `produceFrom` | não         | `base` ou `all`                                                                  | `base`                                      | Só colheita. `base`: só a base larga colheita e sementes, e as partes não largam nada. `all`: cada parte totalmente crescida larga também uma colheita                                                                                                                                                              |
| `regrow`      | não         | booleano                                                                         | `false`                                     | Só colheita. `false`: partir qualquer parte destrói a planta toda. `true`: partir a parte `n` acima da base remove as partes `n` e seguintes e põe a idade da base em `rise[n-1] - 1`, para que voltem a crescer. Um corte nunca parte a base, por isso combina-o com `produceFrom: all` ou o corte não dá colheita |

`opaque: false` é obrigatório, porque uma colheita de conteúdo sem ele salta sozinha, e as partes leem o mesmo ficheiro de bloco. `seed` e `produce` mantêm o seu significado, e `growth.soil` e o `soil` do item de semente continuam a decidir onde a base assenta. As partes não precisam de solo nem de luz.

**Cada tipo reage a `tall` à sua maneira.**

| Tipo                      | Com `tall`                                                                                                                                                                                                                                   |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | As partes sobem com a idade da base, nas idades de `rise`                                                                                                                                                                                    |
| `flower`                  | Todas as partes são postas de uma vez, e `rise`, `regrow` e `produceFrom` são ignorados com um aviso no registo. Pôr exige blocos livres por cima, como numa planta dupla do vanilla, ou a colocação falha. O item da base é largado uma vez |
| `cane`, `vine`, `sapling` | Não suportado: `tall` é ignorado com um aviso. Uma cana e uma trepadeira já crescem uma coluna até `growth.maxHeight`, e um rebento cresce até uma árvore                                                                                    |

**Como cresce uma colheita.** Só a base faz tick e tira luz, solo e crescimento do ambiente, como sem `tall`. Quando a sua idade muda, por um tick ou por farinha de ossos, pára abaixo da primeira parte cujo bloco por cima esteja ocupado, e tenta de novo nos ticks seguintes. Cada parte é então posta ou colocada com a idade da base quando a base chega à sua idade de `rise`. Uma parte perdida por um limite de chunk ou por um comando volta no tick seguinte da base. Uma base posta por geração do mundo ou por um comando numa idade crescida recebe as suas partes da mesma maneira.

**Como parte.** Uma parte só assenta na base ou na parte de baixo. Partir qualquer coisa debaixo de uma parte larga-a, seja qual for a causa, e cada parte larga uma vez pela sua própria regra. Com `regrow` `false`, um jogador que parta uma parte parte também a base; uma parte perdida de outra maneira é recriada pela base. Partir em criativo não larga nada. A farinha de ossos usada em qualquer parte atua na base.

**Caixa e aspeto.** Nenhuma parte tem colisão. A base mantém a caixa de colheita do vanilla por idade até à sua primeira idade de `rise`, depois é um bloco inteiro, e uma parte é um bloco inteiro recuado dois píxeis de cada lado. Escolher bloco numa parte dá a semente, ou o item da base numa flor. As partes são blocos próprios, e os seus blockstates e modelos são gerados a partir das texturas indicadas em [Modelos, blockstates e texturas](#modelos-blockstates-e-texturas): `<name>_part<n>_stage<age>` para uma cultura, desenhada por `age`, e `<name>_part<n>` para uma flor, cada uma com a textura da base como alternativa. Desenha o caule na base e nas partes do meio e a espiga no topo.

### Propagação

*blocos*

Para blocos `basic` e `ore`. Um bloco que nomeia os blocos sobre os quais se espalha comporta-se como a relva a espalhar-se sobre a terra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Chave         | Obrigatório | Valor                    | Predefinição | O que faz                                                                           |
| ------------- | ----------- | ------------------------ | ------------ | ----------------------------------------------------------------------------------- |
| `spreadsOnto` | não         | lista de nomes de blocos | nenhum       | Blocos sobre os quais se espalha. O primeiro é aquele em que volta a transformar-se |

O bloco recebe ticks aleatórios e segue a relva do vanilla. Onde a luz por cima dele é 9 ou mais, faz quatro tentativas por tick num ponto aleatório até um bloco para cada lado e de três blocos abaixo a um acima. O ponto transforma-se neste bloco se for um bloco listado, se a luz por cima do ponto for 4 ou mais e se o bloco por cima dele não bloquear mais de 2 de luz. Onde a luz por cima dele é inferior a 4 e o bloco por cima dele bloqueia mais de 2 de luz, volta a transformar-se no primeiro bloco listado. `minecraft:dirt` é apenas terra simples, e `minecraft:coarse_dirt` é terra grossa.

### Rebentos

*blocos*

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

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

Uma `structure` substitui a árvore gerada por um dos teus moldes, que é a forma de construir algo que um gerador não consegue, e mais nada no bloco precisa de ser escrito. Nomeia vários em `structures` e o rebento escolhe um de cada vez que cresce, para que um bosque não seja a mesma árvore repetida:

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

| Chave        | Obrigatório | Valor                    | Predefinição           | O que faz                                                                                                                                                                                                 |
| ------------ | ----------- | ------------------------ | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | não         | lista de nomes de blocos | nenhum                 | Onde crescerá                                                                                                                                                                                             |
| `stages`     | não         | número inteiro           | `2`                    | Fases de crescimento até se tornar uma árvore                                                                                                                                                             |
| `chance`     | não         | número inteiro           | `7`                    | Uma em N por tick aleatório                                                                                                                                                                               |
| `light`      | não         | 0 a 15                   | `9`                    | Nível de luz necessário                                                                                                                                                                                   |
| `log`        | não         | nome de bloco            | `minecraft:oak_log`    | Bloco do tronco                                                                                                                                                                                           |
| `leaves`     | não         | nome de bloco            | `minecraft:oak_leaves` | Bloco das folhas                                                                                                                                                                                          |
| `height`     | não         | número inteiro           | `4`                    | Altura do tronco                                                                                                                                                                                          |
| `vines`      | não         | booleano                 | `false`                | `true`: pendurar vines das folhas. `false`: não pendura nenhuma                                                                                                                                           |
| `structure`  | não         | `namespace:name`         | nenhum                 | Crescer neste modelo em vez de numa árvore gerada                                                                                                                                                         |
| `structures` | não         | lista                    | nenhum                 | Vários modelos em que crescer, um escolhido de cada vez que cresce. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para probabilidades iguais. Substitui `structure` |

**Árvores em crescimento.** Dá ao rebento uma lista `trees` e ele já não larga a sua árvore de uma vez. Depois das suas próprias fases, começa uma árvore que cresce alguns blocos de cada vez, até à forma final que indicares. Todas as chaves abaixo são opcionais, e sem `trees` nenhuma delas é lida, pelo que o rebento funciona como acima. Com `trees` presente, `structure` e `structures` são ignoradas e o carregamento regista um aviso.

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

| Chave            | Obrigatório         | Valor                       | Predefinição                                                         | O que faz                                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ------------------- | --------------------------- | -------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trees`          | não                 | lista de entradas de árvore | nenhuma                                                              | As formas finais em que o rebento pode crescer, cada uma com um `weight` opcional (número inteiro, 1 ou mais, predefinição 1). Escolhe-se uma quando a árvore começa. Ver Entradas de árvore abaixo                                                                                                                                           |
| `steps`          | não                 | `0`, ou 4 a 64              | `0`                                                                  | Quantos passos a árvore leva do início ao tamanho completo. `0` calcula-o a partir da altura e da largura da forma escolhida, dentro de 4 a 64. Outro valor fora de 4 a 64 é limitado e regista um aviso. `stages` são as fases do próprio rebento antes de a árvore começar; `steps` é o crescimento da árvore depois disso                  |
| `blocked`        | não                 | `wait`, `reset`, `drop`     | `wait`                                                               | O que acontece quando um passo não tem espaço para os seus troncos. `wait` tenta de novo na próxima possibilidade. `reset` retira tudo o que a árvore colocou e põe o rebento de volta na fase 0. `drop` retira tudo e larga o rebento como item                                                                                              |
| `growBy`         | não                 | `chance`, `time`            | `chance`                                                             | `chance` dá um passo cada vez que passa um tick de crescimento e as condições se cumprem, com a probabilidade de `chance`. `time` dá um passo a cada `stepTicks` ticks de tempo de jogo enquanto as condições se mantiverem                                                                                                                   |
| `stepTicks`      | com `growBy` `time` | int, 1 ou mais              | nenhum                                                               | Ticks por passo no modo temporizado. As fases do próprio rebento também contam, pelo que ir do plantio à árvore completa leva `stepTicks` vezes as fases mais `steps`. Sem isto com `growBy` `time`, o rebento cresce por probabilidade e o carregamento regista um erro                                                                      |
| `catchUp`        | não                 | `world`, `pause`            | `world`                                                              | Modo temporizado com o chunk descarregado. `world` credita esse tempo quando o chunk volta a carregar, avaliado pelas condições tal como estão nesse momento. `pause` não o faz                                                                                                                                                               |
| `catchUpLimit`   | não                 | int, 0 ou mais              | `0` (sem limite)                                                     | O máximo de passos que um carregamento de chunk pode recuperar. O resto do tempo ganho é descartado                                                                                                                                                                                                                                           |
| `bonemeal`       | não                 | `step`, `time`, `off`       | rebento: uma fase por uso, como antes; árvore em crescimento: `step` | `step` dá um passo por uso, uma fase do rebento ou um passo de crescimento, sem teste de probabilidade. `time` soma `bonemealTicks` ao relógio; no modo de probabilidade funciona como `step`. `off` faz a farinha de ossos não fazer nada e não ser gasta, no rebento e na árvore. O modo de farinha de ossos do Sneak grow segue esta chave |
| `bonemealTicks`  | não                 | int, 0 ou mais              | `0`                                                                  | Ticks que cada uso soma com `bonemeal` `time`                                                                                                                                                                                                                                                                                                 |
| `bonemealChecks` | não                 | booleano                    | `false`                                                              | Se um passo de farinha de ossos também exige as condições. `true`: exige, e o espaço é sempre verificado também. `false`: não exige, e só o espaço é verificado                                                                                                                                                                               |
| `biomes`         | não                 | lista de ids de bioma       | qualquer bioma                                                       | A árvore só cresce nestes biomas                                                                                                                                                                                                                                                                                                              |
| `needsSky`       | não                 | booleano                    | `false`                                                              | Como nas plantas. `true`: a ponta em crescimento tem de ver o céu. `false`: não tem de ver                                                                                                                                                                                                                                                    |
| `needsWater`     | não                 | booleano                    | `false`                                                              | Como nas plantas. `true`: tem de haver água perto da base. `false`: não tem de haver                                                                                                                                                                                                                                                          |
| `waterRange`     | não                 | int                         | `1`                                                                  | A que distância da base se procura água                                                                                                                                                                                                                                                                                                       |

`light`, `biomes`, `needsSky` e `needsWater` são as condições, nos dois modos. `chance` só é lida quando `growBy` é `chance`; num rebento mantém o seu sentido de um em N, e cada passo de crescimento passa com as mesmas probabilidades de um em N que uma fase. A água e o bioma são verificados na base da árvore. A luz e o céu são lidos na ponta em crescimento, para que a copa da própria árvore nunca a faça ficar à sombra. As regras de água que um bloco de rebento já tem continuam a aplicar-se enquanto for rebento.

No modo temporizado, uma árvore que esteve descarregada recebe o tempo que perdeu quando o chunk carrega, avaliado pelas condições tal como estão nesse momento. Uma noite ou uma seca que caiu no tempo descarregado não é subtraída à parte. Uma árvore que cresceu no modo `time` continua a crescer com randomTickSpeed 0, mas um rebento que o worldgen ou uma estrutura colocou só começa a partir de um tick aleatório, pelo que com randomTickSpeed 0 espera.

O tronco de um molde de `structure` tem de estar sobre a sua coluna central, que é o meio da largura e da profundidade do molde, arredondado para baixo. A árvore roda e espelha em torno dessa coluna, pelo que o tronco fica onde estava o rebento em cada rotação. Um molde sem nenhum tronco a menos de um bloco da coluna é colocado inteiro de uma vez, e o mesmo acontece com um que não tenha troncos.

A farinha de ossos funciona em qualquer tronco da árvore, em todas as colunas de um tronco 2x2 e em todos os troncos acima delas, não só na base. Segue `bonemeal`, e a árvore dá um passo.

Um quadrado 2x2 de rebentos em modo temporizado faz uma só árvore: o primeiro rebento do quadrado a chegar ao seu tempo faz crescer a mega árvore, e os outros três são gastos por ela.

Se editares um molde ou a lista `trees`, ou removeres o rebento, as árvores já a crescer a partir dele param; os blocos ficam onde estão e o registo diz porquê. Um bloco do próprio tipo da árvore que um comando como `/setblock` põe no lugar de um dos seus blocos entre duas verificações conta como parte da árvore.

Uma forma com mais de 4096 blocos, ou fora de uma caixa de 48 blocos de largura, 64 de altura e 48 de profundidade em torno do início, cresce inteira de uma vez, com uma linha no registo. Essa caixa chega a 24 blocos para cada lado na horizontal, 16 para baixo e 47 para cima.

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

| Campo              | Valor                                              | Predefinição                                                                                                       | O que faz                                                                                                                                                                                  |
| ------------------ | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`        | `namespace:name` de um molde                       | nenhuma                                                                                                            | A forma final é o molde, centrado no rebento como um `structure` acima, depois espelhado e rodado em torno da sua coluna central. O tronco tem de estar sobre essa coluna                  |
| `turns`, `mirrors` | listas, como os `turns` e `mirrors` de uma imprint | só `none`                                                                                                          | Escolhidas uma vez quando a árvore começa. Só uma entrada de `structure` as lê; nas outras registam um aviso                                                                               |
| `vanilla`          | `minecraft:<name>_sapling`                         | nenhuma                                                                                                            | A forma final é a árvore que esse rebento vanilla cresceria neste sítio, com as probabilidades do próprio vanilla e a sua regra 2x2. Um id de outro mod é um erro e a entrada é descartada |
| `own`              | `true`                                             | nenhuma                                                                                                            | A forma final é a árvore que o rebento correspondente cresce por si. Um bloco teu usa a sua árvore gerada; um rebento vanilla usa a sua, como com `vanilla`                                |
| `inSteps`          | booleano                                           | `true` para `structure`, `vanilla`, e `own` em rebento vanilla ou RDPL; `false` para `own` em rebento de outro mod | `true` faz crescer a árvore em passos. `false` coloca a forma inteira quando a árvore começa, pelo que uma árvore de outro mod cresce como o mod a desenhou, a menos que optes por passos  |
| `weight`           | int, 1 ou mais                                     | `1`                                                                                                                | A sua parte na escolha                                                                                                                                                                     |

## Contentores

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

| Definição         | Tipo              | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------- | ----------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | número inteiro    | `3`          | Quantas filas de ranhuras, 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `columns`         | número inteiro    | `9`          | Quantas ranhuras numa fila, 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `lootTable`       | texto             | vazio        | Uma tabela de saque sorteada para dentro do bloco da primeira vez que algo chega ao seu conteúdo, um jogador a abri-lo, um funil, um comparador ou partindo-o, exatamente como um cofre de masmorra se preenche. Um contentor que um jogador coloca nunca a sorteia. Vazio deixa-o a começar vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `chestModel`      | booleano ou texto | `false`      | `true`: desenha-o como um baú com uma tampa que abre, com a arte do baú do vanilla; um nome de textura como `mypack:entity/chest/strongbox` usa antes a tua própria folha de baú, tanto para o bloco colocado como para o item. `false` desenha-o como um bloco normal a partir da tua própria textura. Um bloco com modelo de baú também define `opaque` como `false` por predefinição, como acontece com um baú vanilla, para que a luz não seja cortada no bloco e o baú não seja desenhado escuro                                                                                                                                                                                                                                                                                                                                                                                                             |
| `facing`          | booleano          | `false`      | `true`: o bloco colocado vira a frente, o lado norte do modelo, para o jogador. Na 1.12.2 o teu ficheiro blockstate tem de indicar as variantes, como `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; nas versões posteriores o blockstate gerado roda o modelo, e o teu próprio ficheiro também pode indicar `facing`. As estruturas também o rodam. Só para blocos; num item, ou em conjunto com `chestModel` ou `shulkerModel`, é registado um erro                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `shulkerModel`    | booleano ou texto | `false`      | `true` desenha-o como uma caixa de shulker cuja tampa sobe e roda ao abrir, com os sons de abrir e fechar da caixa de shulker do vanilla e a arte roxa original. Um nome de textura, como `minecraft:entity/shulker/shulker_red`, ou a tua própria folha com a disposição da do vanilla, desenha essa em vez disso, tanto para o bloco colocado como para o item. A caixa fica virada para o lado do bloco contra o qual foi colocada, como uma caixa de shulker do vanilla, por isso fica de pé no chão, pendura-se do teto e deita-se contra uma parede. Predefine `opaque` para `false`, como faz `chestModel`. Definir os dois desenha um baú e ignora `shulkerModel`, com uma linha de erro a dizê-lo. `false` desenha como definido em `chestModel`                                                                                                                                                         |
| `guiTexture`      | texto             | vazio        | A tua própria imagem de fundo para o ecrã. Vazio desenha uma a partir do ecrã de baú do vanilla com o tamanho de que as filas e colunas precisarem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `guiWidth`        | número inteiro    | nenhum       | A largura do ecrã, desenhada a partir do canto superior esquerdo dessa imagem lida como uma folha de 256 por 256, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiHeight`       | número inteiro    | nenhum       | A altura do ecrã, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `keepContents`    | booleano          | `false`      | `true`: partir o bloco faz com que caia como um único item que guarda tudo o que tinha lá dentro, como uma caixa de shulker, e colocar esse item devolve tudo ao sítio. Cai como ele próprio em vez de qualquer lista `drops`, com qualquer ferramenta e também numa explosão, mantém o nome dado na bigorna e não empilha; um jogador no modo criativo que parta um vazio não recebe nada. A descrição do item mostra quantas pilhas guarda. Não entra noutro contentor do pacote nem num que se leve consigo, e um funil não o consegue meter num bloco com `keepContents`, por isso nada fica encaixado dentro de outro; um item contentor que já lá estivesse cai quando o bloco é partido. Só para blocos. `false`: o conteúdo espalha-se como antes                                                                                                                                                         |
| `ender`           | booleano          | `false`      | `true` abre o armazenamento próprio do jogador em vez dos espaços do próprio contentor, como um baú do Ender. Todo o contentor com `ender` ativo, bloco ou item, na mão ou equipado num espaço do Curios, abre esse mesmo armazenamento, e o que cada jogador lá põe é só dele, a menos que `enderOwner` escolha outro armazenamento. O armazenamento é guardado com o mundo, um por jogador em todas as dimensões, e mantém-se após a morte; tem até 108 espaços, e um contentor mostra os primeiros `rows` × `columns`, por isso um mais pequeno deixa o resto fora de vista sem o perder. `lootTable` e `keepContents` são ignorados nele, com uma linha de erro a dizê-lo. Um funil ou um tubo só consegue pôr itens nele se `enderAutomation` for `true`. `false`: o contentor mantém os seus próprios espaços                                                                                               |
| `enderChest`      | booleano          | `false`      | `true`, num contentor com `ender`, no máximo 27 espaços, `enderOwner` `player` e sem `enderAutomation`: abre o baú do Ender vanilla do dono em vez do depósito do próprio jogador, enquanto o dono está ligado. Em qualquer outro contentor, é registado no log e ignorado. `false`: abre o depósito do próprio jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `enderAutomation` | booleano          | `false`      | Apenas num bloco com `ender`. `true`: funis, tubos e comparadores passam então a trabalhar com o armazenamento do jogador que colocou o bloco, esteja ele online ou não: põem itens, retiram itens e leem o quanto está cheio, nos primeiros `rows` × `columns` espaços. Quem abre o bloco continua a ver o próprio armazenamento. Um bloco colocado por algo que não seja um jogador, ou colocado antes de esta opção ser posta a `true` numa versão anterior, não tem dono e continua fechado à automação até ser partido e colocado de novo. Sem `ender`, é ignorado com uma linha de erro. `false`: funis, tubos e comparadores não chegam ao armazenamento                                                                                                                                                                                                                                                   |
| `contentsLine`    | booleano          | `false`      | Só num item: `true` acrescenta uma linha de tooltip ao item, `Guarda 3 stacks`, a contar as stacks que guarda, como já faz um bloco com `keepContents`. `false` não mostra essa linha no item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `enderOwner`      | texto             | `player`     | Num contentor com `ender`, o armazenamento que abre. `player`: o de quem o abre. `team`: um armazenamento partilhado pela equipa de quem abre. `placer`: o armazenamento do jogador que colocou o bloco, para todos. Sem equipa, ou sem colocador, como num item transportado, abre o armazenamento próprio de quem abre. Num contentor sem `ender` é registado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `tooltip`         | booleano          | `false`      | `true`: o item recebe linhas de tooltip cinzentas sobre o contentor: a quem pertence o armazenamento ender que abre, o bloco em que é colocado ou em que se transforma ao lavar, as utilizações restantes e o espaço do Curios, cada uma só onde se aplica. Com `vanillaClients` ativo, nenhuma é mostrada. `false`: nenhuma dessas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `blacklist`       | lista de texto    | nenhuma      | Itens que não podem ser metidos, como ids de item ou tags de item `#`. Cliques, cliques com shift e funis recusam-nos. Os itens de contentor e as caixas do tipo shulker que guardam o conteúdo já são sempre recusados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `uses`            | inteiro           | `0`          | Num item contentor transportado, quantas vezes pode ser aberto. Cada abertura gasta uma; no limite fica no inventário e recusa abrir. Uma barra mostra o que resta. `0` é ilimitado. Um bloco ignora-o, com uma linha de erro a dizê-lo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `wornOut`         | texto             | `keep`       | O que faz um contentor transportado quando os seus `uses` se esgotam: `keep` fica e recusa abrir-se, `break` gasta-se na última abertura. O conteúdo da arca do ender nunca se perde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `washesTo`        | texto             | vazio        | Clique com o botão direito num caldeirão com água com este item e transforma-se no item aqui indicado, `modid:item`, mantendo o conteúdo, o nome e tudo o mais guardado nele. A água do caldeirão desce um nível, como acontece com uma armadura de couro, mesmo no modo criativo. Ambos os itens precisam dos mesmos `rows`, `columns` e `ender`; caso contrário, uma linha de erro o diz e nada é lavado. Agachado, isto não acontece. Vazio: o caldeirão não faz nada                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `placesAs`        | texto             | vazio        | Agachar e clicar com o botão direito num bloco com este item pousa-o como o bloco contentor indicado aqui, `modid:block`, com tudo o que tem dentro e o seu nome, e o item é gasto. O meta da própria pilha escolhe a variante do bloco com o mesmo número. O bloco precisa de `keepContents` (ou de `ender`, e nesse caso o item precisa também de `ender`) e dos mesmos `rows` e `columns`; caso contrário, uma linha de erro o diz e o item não é colocado. Partir esse bloco devolve este item outra vez com o conteúdo, em vez do item próprio do bloco. O desgaste do item (`uses`) fica no bloco colocado e volta com o item largado: cada abertura do bloco gasta uma utilização, nenhuma no modo criativo, e no limite aplica-se `wornOut`, em que `break` remove o bloco sem largar qualquer item, só o conteúdo que guardava. Sem agachar, o item abre como antes. Vazio: o item não pode ser colocado |
| `rename`          | booleano          | `false`      | `true`: o ecrã do item ganha um pequeno botão `Aa` na barra do título. Abre um ecrã de texto; Concluído dá nome ao item (até 35 caracteres, como faz uma bigorna) e reabre o ecrã com o novo nome no título, e um nome vazio limpa-o. Funciona para um item na mão, equipado num espaço do Curios ou em `ender`. Precisa deste mod no cliente; um cliente sem ele nunca vê o botão. `false`: sem botão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `wornModel`       | booleano          | `false`      | `true`, com `curioSlot` definido: enquanto o item está equipado numa ranhura do Curios, é desenhado nas costas de quem o usa com o seu próprio modelo de item, para todos os jogadores, incluindo tu próprio em terceira pessoa. Só o primeiro desses itens equipado é desenhado, e nada é desenhado enquanto quem o usa está invisível. Precisa deste mod no cliente; um cliente sem ele não vê nada nas costas e nada mais muda. `false`: nada é desenhado                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `curioSlot`       | texto             | vazio        | Apenas num item: a ranhura do Curios em que pode ser usado, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` ou qualquer ranhura que outro mod acrescente. Uma mochila costuma usar `back`. Ignorada, com tudo o resto sobre o item a funcionar na mesma, quando o Curios não está instalado. A chave `bauble` da 1.12.2 é lida como esta e toma os nomes do Baubles: `amulet` torna-se `necklace`, `ring` dá duas ranhuras de anel, `belt`, `head`, `body` e `charm` mantêm os seus nomes, e `trinket` serve em todas essas ranhuras. Qualquer outro nome deixa o item por usar, com uma linha de erro                                                                                                                                                                                                                                                                                                |

Um bloco contentor colocado pode mudar de tamanho conforme a variante. Aqui o bloco é de 3 por 9, a variante `big` é de 6 por 9 e a variante `wide` é de 3 por 12:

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

| Chave     | Tipo | Predefinição | O que faz                                                                                                      |
| --------- | ---- | ------------ | -------------------------------------------------------------------------------------------------------------- |
| `rows`    | int  | o do bloco   | Linhas desta variante quando colocada, de 1 a 9; outros valores são cortados para isso com uma linha de erro   |
| `columns` | int  | o do bloco   | Colunas desta variante quando colocada, de 1 a 12; outros valores são cortados para isso com uma linha de erro |

Numa variante de bloco só o tamanho pode mudar; qualquer outra chave é comunicada como desconhecida. Uma variante sem `container` mantém o tamanho do bloco, e um bloco sem `container` ignora-o com uma linha de erro. O tamanho é lido quando o contentor é colocado, aberto, melhorado ou pousado a partir de um item transportado; por isso o `placesAs` de um contentor transportado precisa do mesmo tamanho de pelo menos uma variante do bloco, e uma variante só é colocada com esse item quando o tamanho corresponde. Uma melhoria para uma variante é recusada quando esta é mais pequena do que o contentor a melhorar.

**Nove filas por doze é o limite**, o máximo que um ecrã pode comportar. Um pacote que peça mais é cortado até esse limite, com uma linha de erro a dizê-lo. Um aviso sobre o mais alto: um ecrã de nove filas tem 276 píxeis, e um monitor de 1080 com a escala da GUI em `auto` dá 270, por isso o topo e a base ficam cortados em três píxeis cada; a escala 3 mostra-o inteiro.

**O ecrã é desenhado, não incluído.** Um contentor de nove colunas ou menos e seis filas ou menos usa o ecrã de baú do vanilla tal como está, por isso tem exatamente o aspeto de um baú desse tamanho. Qualquer coisa maior é montada a partir da mesma imagem no momento do desenho, o bordo superior, uma fila de ranhuras repetida até caber, e a base com o inventário do próprio jogador, por isso um pacote pode pedir tamanhos que nenhum ecrã vanilla cobre sem incluir uma imagem própria. O `guiTexture` substitui tudo isso quando um pacote quer o seu próprio aspeto, e então `guiWidth` e `guiHeight` têm de dizer qual o tamanho ou é usado o desenhado e uma linha de erro di-lo.

**O que o bloco faz.** Mantém o seu conteúdo através de uma gravação e de um recarregamento, larga-o quando partido, responde a um comparador consoante o quão cheio está, e mantém as filas e colunas com que foi criado, por isso alterá-las mais tarde no pacote deixa os contentores que já estão num mundo como estavam. Um item contentor ou um bloco contentor não pode ser colocado dentro de um contentor. O `chestModel` também lhe dá o som de abertura do baú e a animação da tampa; com `false`, o bloco desenha-se a partir da sua própria textura como qualquer outro bloco, por isso um caixote, um barril ou um armário funcionam todos.

**Um contentor do Ender é um armazenamento por jogador.** Pôr `ender` a `true` num contentor que já tem coisas deixa essas coisas onde estavam: um item mantém-nas fora de vista, e voltam a aparecer se `ender` for `false`, e um bloco larga-as quando é partido. Nada do armazenamento segue com o item, por isso uma mochila do Ender pode ser largada, perdida ou trocada sem que o conteúdo vá com ela. Sem `enderAutomation`, um funil ainda pode retirar o que o bloco guardava antes de `ender` ser posto a `true`, e um comparador lê esses restos, não o armazenamento. Com a opção, o bloco guarda quem o colocou, e tudo o que um funil ou um tubo move entra ou sai do armazenamento desse jogador, o mesmo que as bolsas dele e os outros blocos do Ender abrem.

**Colorir um baú.** A folha do baú é uma textura normal, por isso um mapa de píxeis pode recolorir a do vanilla sem desenhar um píxel: faz `extends` dela e dá-lhe um `tint`, depois indica esse mapa em `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Um item contentor é uma bolsa**, um item do tipo `container` com o mesmo objeto `container` com `rows` e `columns`; abre-se com um clique direito, e mantém o seu conteúdo ao mudar de mãos. Sem o objeto `container` tem uma única fila de nove. Dá-lhe `curioSlot` e, onde o Curios está instalado, vai para essa ranhura e uma tecla abre-o sem o tirares, `V` por predefinição, reatribuível em Resource Data Pack Loader nos controlos. Premi-la outra vez, com um contentor usado já aberto, passa para o seguinte que estás a usar e volta ao início, por isso vários usados ao mesmo tempo ficam todos acessíveis. A tecla só aparece quando o Curios está presente, e tudo o resto sobre o item, o clique direito e o seu inventário, funciona esteja ele ou não. A possibilidade de a bolsa ser usada é escrita para ti na tag do Curios dessa ranhura.

**A tabela de saque é preenchida na primeira utilização**, não quando o bloco é colocado, o que a torna útil numa estrutura: quem o abrir primeiro recebe o sorteio, e um funil ou um comparador que lhe aceda antes sorteia-a da mesma forma. A mesma tabela pode ser usada por `lootTable` numa forma de imprint ou num terreno de aldeia, por isso um pacote pode colocar estes blocos através do worldgen e abastecê-los da mesma maneira.

**Qualquer item pode ser usado.** `curioSlot` é também uma chave de item, e não só de contentor, por isso um anel, um colar ou um amuleto não precisa de contentor. O item vai para essa ranhura do Curios e, enquanto lá estiver, `wornEffects` e `wornAttributes` aplicam-se a quem o usa. A chave `bauble` da 1.12.2 é lida como `curioSlot`.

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

Uma entrada de `wornEffects` aceita `potion`, `amplifier`, `ambient` e `showParticles`, que aqui está `false` por predefinição. Não tem `duration`: o efeito mantém-se enquanto o item estiver a ser usado e desaparece um a dois segundos depois de ser retirado. Uma entrada de `wornAttributes` aceita `attribute`, `amount` e `operation`, em que `0` soma, `1` multiplica a base e `2` multiplica o total, e a alteração é retirada juntamente com o item. Não existe `uuid`: a alteração tem o nome do item, por isso dois itens iguais usados ao mesmo tempo partilham uma única alteração e não se acumulam. Ambos são lidos uma vez por segundo e nunca são guardados com o jogador.

### Melhorar um contentor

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

| Definição      | Tipo             | Predefinição | O que faz                                                                                                                                                                                                                          |
| -------------- | ---------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | lista de objetos | nenhum       | As alterações que este item pode fazer, cada uma com um `fromBlock` e um `toBlock`. É usada a primeira entrada cujo `fromBlock` coincide                                                                                           |
| `fromBlock`    | texto            | nenhum       | O bloco de contentor sobre o qual o item atua                                                                                                                                                                                      |
| `fromItem`     | texto            | nenhum       | O item de contentor transportado sobre o qual o caminho trabalha, como um id de item tipo `mypack:backpack`. Usa-o com `toItem`, em vez de `fromBlock` e `toBlock`                                                                 |
| `toItem`       | texto            | nenhum       | O item de contentor em que se transforma, escrito da mesma forma. Tem de ter pelo menos tantas ranhuras                                                                                                                            |
| `toBlock`      | texto            | nenhum       | O bloco de contentor em que se transforma. Tem de ter pelo menos tantas ranhuras                                                                                                                                                   |
| `consume`      | booleano         | `true`       | `true`: gasta um item por melhoria. `false`: não se gasta nenhum item. Um jogador em modo criativo nunca gasta nenhum                                                                                                              |
| `unopenedLoot` | texto            | `refuse`     | O que fazer com um contentor cujo saque ainda não foi sorteado. `refuse` pede ao jogador que o abra primeiro; `carry` leva consigo a tabela de saque pendente, que é então sorteada na primeira vez que o contentor maior é aberto |

Cada entrada de `paths` pode também definir estas opções, que decidem como o conteúdo se move.

| Definição do caminho | Tipo             | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------- | ---------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`           | texto            | `container`  | O que o caminho move. `container` é a troca entre dois contentores deste carregador; `slots` move os itens pelo inventário, pelo que funciona com qualquer bloco de armazenamento de qualquer mod; `nbt` mantém intactos os dados guardados da entidade do bloco, para dois blocos que guardam da mesma forma. A regra de ranhuras de `toBlock` vale em `container` e em `slots`, a menos que `fewerSlots` seja `fit` |
| `linked`             | texto            | `refuse`     | Num caminho `slots`, o que fazer com uma arca dupla ou com qualquer bloco que partilha o seu armazenamento com outro. `refuse` recusa-o; `half` melhora apenas o bloco clicado. Um caminho `nbt` recusa-o sempre                                                                                                                                                                                                      |
| `fewerSlots`         | texto            | `refuse`     | Num caminho `slots`, se um destino com menos ranhuras do que o bloco antigo mostra é aceite. `refuse` recusa-o; `fit` arruma os itens nas ranhuras que existem e continua a recusar se não couberem todos                                                                                                                                                                                                             |
| `strict`             | booleano         | `true`       | `true`: num caminho `slots`, recusa o que não consegue mover com exatidão: um fluido, incluindo combustível que um bloco guarda apenas nos dados guardados, e um bloco cujas ranhuras mostram itens diferentes dos que ele guarda. `false`: move o que as ranhuras mostram                                                                                                                                            |
| `state`              | texto            | `carry`      | Num caminho `slots` ou `nbt`, o estado do bloco novo. `carry` mantém a orientação, o eixo, a rotação e o alagamento do antigo onde o novo os tem; `named` dá-lhe o estado escrito em `toBlock`, onde os parênteses retos depois do nome indicam as suas propriedades, como em `mypack:iron_chest[facing=north]`. Um `toBlock` com parênteses retos é sempre tomado tal como está escrito                              |
| `advancement`        | texto            | vazio        | Um progresso que o jogador tem de ter obtido para usar este caminho. Sem ele, a barra de ações di-lo e o item é mantido                                                                                                                                                                                                                                                                                               |
| `gate`               | nome de passagem | vazio        | Uma [passagem](06-the-world-1.md#passagens) que tem de estar aberta para o jogador usar este caminho. Uma passagem fechada recusa-o e mantém o item                                                                                                                                                                                                                                                                   |

**O que se mantém.** Cada item fica no mesmo número de ranhura, tal como a orientação, o nome personalizado e o bloqueio. Um destino com mais colunas mostra os mesmos itens por outra ordem, porque as ranhuras contam-se da esquerda para a direita e de cima para baixo. Uma tabela de saque definida no destino é ignorada num contentor que já tenha conteúdo. Um percurso corresponde apenas ao identificador do bloco, sem metadados. O destino assume o seu estado predefinido, com a orientação copiada.

**Como o segurar.** Segura o item na mão principal e clica com o botão direito no contentor. Um item na mão secundária só funciona ao agachar com a mão principal vazia. No modo aventura abre-se o ecrã do contentor, o kit é mantido e não há troca.

**Quando recusa.** O item fica guardado e a barra de ação diz porquê: contentor errado, destino mais pequeno, outra pessoa tem-no aberto, saque ainda não sorteado ou terreno que o jogador não pode alterar. Os baús vanilla e o armazenamento de outros mods abrem como habitualmente.

**Outro armazenamento.** Um caminho `slots` tira os itens pelo inventário e coloca-os no bloco novo, pelo que o bloco antigo pode ser uma arca vanilla, um barril ou o armazenamento de outro mod, e o novo também. Um caminho `nbt` leva os dados guardados tal como estão. Isso só é seguro entre dois blocos que guardam da mesma forma, por isso a melhoria experimenta primeiro o bloco novo e recusa se ele não guardasse o que recebe. As chaves que não têm efeito num caminho são indicadas no registo: `linked`, `fewerSlots`, `strict` e `state` num caminho `container`, `linked` e `fewerSlots` num caminho `nbt`.

**O que o jogador vê.** Uma recusa surge na barra de ação e o item fica guardado: «Alguém tem esse contentor aberto», «Dois blocos partilham este armazenamento» para uma arca dupla sem `linked: half`, e «Há algo lá dentro que não pode ser movido». A última aplica-se a um caminho estrito que encontra um fluido, a um bloco cujo conteúdo não pode ser todo retirado ou devolvido e a um destino que não consegue guardar o que lá estava. Um contentor cujo saque ainda não foi sorteado é recusado em qualquer caminho, a menos que `unopenedLoot` seja `carry`. Levar uma tabela pendente exige um destino que também guarde uma tabela de saque e, num caminho `slots`, um bloco que ainda não tenha itens.

**O que o registo diz.** Quando os itens carregam, o registo indica um caminho que nunca pode funcionar: um `fromBlock` ou `toBlock` que não é um contentor (num caminho `container`), um bloco que se transforma em si próprio, um `toBlock` com menos ranhuras (entre os contentores deste carregador), um bloco que não guarda nada, um bloco que são dois blocos e por isso nunca funciona, e um bloco desconhecido, que faz a entrada ser ignorada. Um caminho sem `fromBlock` ou sem `toBlock` é ignorado.

## Tipos de ranhura do Curios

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

Um ficheiro aqui acrescenta um tipo de ranhura do Curios, ou remodela um que o Curios já tem, e um item dá-lhe o nome em `curioSlot`. O nome do ficheiro é o id da ranhura, por isso `gem.json` é a ranhura `gem`. Os jogadores veem o nome dela pela chave lang `curios.identifier.gem`, e o ícone da casa vazia é a textura em `assets/<namespace>/textures/slot/<name>.png`. A versão da 1.12.2 não tem esta pasta, porque as ranhuras do Baubles são fixas.

| Chave          | Obrigatório | Valor                                              | Predefinição       | O que faz                                                                                       |
| -------------- | ----------- | -------------------------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------- |
| `size`         | não         | int                                                | `1`                | Quantas casas a ranhura tem                                                                     |
| `order`        | não         | int                                                | o do Curios        | Onde a ranhura fica no ecrã do Curios, a mais baixa primeiro                                    |
| `icon`         | não         | `namespace:name`                                   | nenhum             | O ícone da casa vazia, de `textures/slot/<name>.png` nesse namespace                            |
| `cosmetic`     | não         | booleano                                           | `false`            | `true`: acrescenta uma casa cosmética por cada casa da ranhura. `false`: não acrescenta nenhuma |
| `dropRule`     | não         | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | o do Curios        | O que acontece aos itens que contém quando quem os usa morre                                    |
| `renderToggle` | não         | booleano                                           | o do Curios        | `true`: a ranhura tem o botão que esconde o que nela é usado. `false`: não tem                  |
| `entities`     | não         | lista de ids de entidades                          | `minecraft:player` | Quais as entidades que recebem a ranhura                                                        |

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

E o seu blockstate, `assets/mypack/blockstates/village_bell.json`, com chaves `attachment` e `facing`:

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

| Definição       | Tipo        | Predefinição                       | O que faz                                                                                                                                                                                          |
| --------------- | ----------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano    | `true`                             | `true`: desenha a parte que balança a partir de um ficheiro de modelo próprio e balança-a quando o sino toca. `false`: desenha o sino inteiro a partir dos modelos do blockstate, sem nada animado |
| `sound`         | nome de som | `minecraft:block.note_block.bell`  | Tocado quando o sino toca. Vazio toca em silêncio                                                                                                                                                  |
| `resonateSound` | nome de som | `minecraft:block.note_block.chime` | Tocado quando o sino ressoa porque há invasores por perto. Vazio ressoa em silêncio                                                                                                                |

**Pende como o sino do próprio jogo.** Colocado em cima de um bloco, assenta no chão, virado para onde estás virado; por baixo de um bloco, pende do teto; contra uma parede, pende dessa parede, e entre duas paredes quando o lado oposto também é sólido. Cai quando aquilo que o sustenta desaparece, e um sino entre duas paredes torna-se um sino de parede simples quando uma delas desaparece. A sua caixa de colisão segue a do vanilla para cada um dos quatro, por isso `bounds` não é lido.

**O que o faz tocar.** Usar o lado do corpo, abaixo da viga: num sino de chão, nas duas faces que a viga atravessa; num sino de parede, nas duas faces junto à parede; num sino de teto, em qualquer lado. O topo, a base e qualquer coisa acima do corpo não fazem nada. Um sinal de redstone faz com que toque uma vez ao ligar-se, e uma flecha, uma bola de neve ou qualquer outro projétil faz com que toque ao atingir um lado que uma mão alcançaria. O corpo balança para longe do lado em que foi atingido durante dois segundos e meio; a redstone balança-o no sentido para onde o sino está virado.

**O que faz um toque.** Os aldeões num raio de 32 blocos ouvem-no e correm para casa para se esconder durante quinze segundos, tal como o sino do próprio jogo os envia. Quando há um invasor num raio de 32 blocos, o sino ressoa um quarto de segundo depois do toque, e dois segundos mais tarde todos os invasores num raio de 48 blocos brilham durante três segundos, com partículas coloridas ao lado do sino, no lado em que cada um se encontra. Um invasor é tudo o que uma [invasão](08-game-modes.md#invasões) enviou, e os illagers e bruxas do próprio jogo. Um sino deste tipo é um sino de aldeia para todos os ataques: toca quando chega cada vaga sem ser nomeado no `bell` do ataque.

**Os modelos.** Um sino tem chaves `attachment` e `facing`, dezasseis estados no total, e `powered` fica de fora das chaves. Com `swing` `true`, esses modelos desenham apenas a armação, e a parte que balança é um ficheiro de modelo próprio, `<namespace>:block/<name>_body`: o mod carrega-o por esse caminho e o renderizador desenha-o, por isso o nome não é teu para escolher e nunca aparece no blockstate. É modelado no espaço do bloco onde o corpo repousa, e inclina-se em torno do ponto meio bloco para dentro e três quartos de bloco para cima, como o do vanilla. Com `swing` `false` não há modelo do corpo, e os dezasseis modelos de armação desenham o sino por inteiro. O modelo de item escrito para a mão desenha a armação e o corpo juntos, por isso o sino aparece inteiro na mão; inclui `models/item/<name>.json` para o desenhar de qualquer outra forma.

**O balanço é desenhado pelo cliente.** Um toque chega aos jogadores como um evento de bloco, por isso um servidor dedicado balança o sino para todos os que têm este mod, e um jogador sem ele apenas ouve o sino. Os sons, a ressonância e o brilho acontecem todos no servidor.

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
    "names": ["Portão Norte", "Moinho Velho", "Vale dos Fetos"],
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

| Definição          | Tipo                     | Predefinição                      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------------ | ------------------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | nome de som              | `minecraft:block.beacon.activate` | Toca junto da rota quando um jogador a adiciona à sua lista. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `travelSound`      | nome de som              | `minecraft:block.portal.travel`   | Toca nas duas pontas quando um jogador viaja. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `names`            | lista de textos          | vazio                             | Nomes das rotas colocadas. Cada uma escolhe um nome da lista consoante a sua posição, sempre o mesmo, a menos que tenha sido nomeada de outra forma. Com uma lista de um só nome, todas o recebem                                                                                                                                                                                                                                                                                                                                    |
| `allow`            | lista de ids de dimensão | vazio                             | As únicas dimensões em que esta rota funciona e cujas rotas ela lista. Vazio permite todas as dimensões                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `deny`             | lista de ids de dimensão | vazio                             | Dimensões em que esta rota não funciona e cujas rotas ela não lista. Prevalece sobre `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `crossDimension`   | verdadeiro ou falso      | `true`                            | `true`: o menu lista rotas de todas as dimensões. `false`: o menu lista apenas as rotas da mesma dimensão                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gate`             | nome de passagem         | vazio                             | Uma [passagem](06-the-world-1.md#passagens) que o jogador tem de ter aberto para ativar esta rota, abrir o menu dela e viajar até ela. Sem ela, a paragem aparece bloqueada. Indica a mesma passagem em todas as rotas de uma rede para bloquear a rede inteira. Vazio não exige nenhuma                                                                                                                                                                                                                                             |
| `network`          | texto                    | vazio                             | O grupo a que esta rota pertence. Uma rota só lista e só viaja para rotas da própria rede, e o menu omite as restantes. Vazio é a rede predefinida partilhada                                                                                                                                                                                                                                                                                                                                                                        |
| `global`           | verdadeiro/falso/texto   | `false`                           | Com `true`, todos os jogadores veem esta rota no menu sem a ativar. Com `"toggle"`, ela mantém o seu `scope` e quem a colocou ou um operador pode trocá-la para global e de volta pelo menu, vê Trocar o âmbito. Caso contrário, o jogador vê apenas as que ativou                                                                                                                                                                                                                                                                   |
| `scope`            | texto                    | `player`                          | Quem partilha as paragens: `player` guarda uma lista por jogador, `team` partilha o que um membro ativa com a equipa toda (uma equipa é um lado da pasta `<namespace>/teams` do pacote; os jogadores entram nele se constarem do seu `players`, com `/rdplserver team join <nome>` a menos que o lado defina `joinable` como false, com `/rdplserver team join` sozinho no menor lado com `balance`, ou pelo sorteio de `picks`, ver [Equipas](08-game-modes.md#quem-entra)), `global` como acima. Sem equipa vale uma lista pessoal |
| `tall`             | verdadeiro ou falso      | `false`                           | `true`: com dois blocos de altura, como uma porta. `false`: com um bloco de altura. Ver [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                                                                                                                  |
| `facing`           | verdadeiro ou falso      | `false`                           | `true`: fica virada para o jogador que a coloca, e os viajantes chegam por esse lado. `false`: os viajantes chegam por qualquer lado livre. Ver [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                                                          |
| `activateParticle` | nome de partícula        | vazio                             | Partículas mostradas na rota quando um jogador a adiciona à lista, como `minecraft:portal`. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `travelParticle`   | nome de partícula        | vazio                             | Partículas mostradas onde o jogador parte e onde chega. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `carry`            | objeto                   | nenhum                            | O que acompanha o jogador. Ver [Levar consigo](#levar-consigo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `cost`             | objeto                   | grátis                            | Quanto custa uma viagem, ver as tabelas abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `menu`             | objeto                   | ver [Menu](#menu)                 | A ordem inicial do menu de viagem e os ícones dos seus botões, ver a tabela do menu abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Custos

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "cooldown": 30
  }
}
```

O objeto `cost` tem uma entrada para cada tipo de preço, todas opcionais. Se faltarem todas, a viagem é grátis.

| Parte      | Cobra                                                    | Quando falta ao jogador                |
| ---------- | -------------------------------------------------------- | -------------------------------------- |
| `xp`       | Níveis de experiência, ou pontos com `points`            | A viagem é recusada                    |
| `item`     | Itens indicados por `id`, do inventário principal        | A viagem é recusada                    |
| `health`   | Meios corações, sem nunca deixar o jogador abaixo de um  | Cobra o que sobrar, nunca recusa       |
| `hunger`   | Pontos de fome                                           | Cobra o que sobrar, nunca recusa       |
| `cooldown` | Um número simples de segundos entre viagens, por jogador | A viagem é recusada até o tempo passar |

| Chave       | Tipo                | Predefinição | O que faz                                                                                                                              |
| ----------- | ------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | número inteiro      | `0`          | Preço fixo de cada viagem                                                                                                              |
| `perBlocks` | número inteiro      | `0`          | Soma um por cada `perBlocks` blocos de distância iniciados. `0` não soma nada. Numa viagem entre dimensões, a distância conta como `0` |
| `dimension` | número inteiro      | `0`          | Somado quando a viagem atravessa dimensões                                                                                             |
| `max`       | número inteiro      | `0`          | Preço máximo desta parte. `0` significa sem limite                                                                                     |
| `points`    | verdadeiro ou falso | `false`      | Só em `xp`. `true`: o preço é em pontos de experiência. `false`: o preço é em níveis                                                   |
| `id`        | nome de item        | vazio        | Só em `item`. Nome de registo do item usado no pagamento                                                                               |

**Espera.** A espera começa quando o jogador chega. É guardada no jogador como o momento do jogo em que a próxima viagem é permitida, pelo que sobrevive a um reinício, e a descrição de cada paragem mostra os segundos que faltam. `/rdplserver portway cooldown` define-a ou apaga-a.

### Usar uma rota

**Utilização.** Clicar com o botão direito numa rota adiciona a paragem (dimensão e posição) à lista própria desse jogador, guardada no jogador. Uma paragem já conhecida avisa que já está na lista. Depois abre-se o menu de viagem. O jogador que não abriu o `gate` da rota, ou que está numa dimensão que a rota exclui, é avisado e o menu fica fechado.

**Trocar o âmbito.** Numa rota com `"global": "toggle"`, o botão de âmbito na parte de baixo do menu troca só essa rota entre o próprio `scope` (`player` ou `team`) e global. Só o jogador que a colocou e os operadores veem o botão; uma rota que nenhum jogador colocou, como uma gerada pelo mundo, por um template de estrutura ou por `/setblock`, responde apenas aos operadores. O servidor verifica cada clique. A troca é gratuita e não tem tempo de espera. As listas guardam o que já aprenderam e não são copiadas nem limpas, e voltar ao âmbito original retira a rota da lista global. Os limites `allow`, `deny` e `crossDimension`, a `network`, a passagem e o custo continuam a valer para a paragem como antes. A escolha fica guardada na entidade de bloco da rota e não vem no item que ela deixa cair. `"toggle"` é ignorado com um aviso num item de rota e numa rota cujo `scope` já é `global`.

### Nomes das paragens

**Nomes.** Uma rota mostra o primeiro destes que tiver: um nome próprio, um nome de `names` ou a sua dimensão e posição. Tem nome próprio quando o item foi renomeado numa bigorna antes de ser colocado, ou quando um template de estrutura ou `/setblock` dá à sua entidade de bloco o texto `Name`. Um nome tirado de `names` nunca é guardado, pelo que editar a lista renomeia as rotas já colocadas. Não existe ecrã para renomear.

**Marcadores e gémeas.** Um nome de `names` pode conter `{biome}`, que passa a ser o nome do bioma em que a rota está, como `Dark Forest`. Quando duas paragens no menu de um jogador têm o mesmo nome, cada uma mostra a sua posição a seguir, como em `Portão Norte (12, 64, -30)`, e também a dimensão se estiverem em dimensões diferentes.

### Menu

**O menu.** Lista as paragens próprias do jogador, as globais e as da equipa numa só lista, na ordem que escolheu com o botão de ordenação: a mais próxima (primeiro as da dimensão atual, da mais próxima para a mais distante, depois as das outras dimensões por id), de A a Z pelo nome (as sem nome no fim, pela posição) ou a mais recente encontrada (as encontradas antes desta versão no fim). As paragens que `allow`, `deny` ou `crossDimension` excluem ficam de fora, e as de outra `network` também. Uma paragem cujo `gate`, ou cuja dimensão, é fechado por uma [passagem](06-the-world-1.md#passagens) que o jogador não abriu, aparece como uma barreira marcada como bloqueada, e escolhê-la mostra a recusa. A descrição de cada paragem indica quanto a viagem custaria a esse jogador e os segundos de espera que faltam.

**Páginas e esquecer.** Cada página mostra 45 paragens. A linha de baixo tem a seta da página anterior, o botão de ordenação, o número da página, a seta da página seguinte e, numa rota com `"global": "toggle"`, o botão de âmbito, nas colunas que `slots` lhes atribui. Clicar no botão de ordenação passa para a ordem seguinte; a descrição mostra a ordem atual e a que um clique escolhe. A escolha do jogador fica guardada no próprio jogador e mantém-se ao voltar a entrar, ao morrer e ao mudar de dimensão; enquanto ele não escolher, vale a `order` do menu. Clicar com Shift numa paragem própria do jogador faz com que ele a esqueça. As paragens globais e a rota em que o jogador está ignoram isso. Não há limite de paragens; o menu acrescenta páginas conforme for preciso.

**Pesquisa.** A caixa no canto superior direito do menu filtra a lista à medida que o jogador escreve, pelo nome da paragem ou, numa paragem sem nome, pela dimensão e posição, sem distinguir maiúsculas de minúsculas. Uma caixa vazia mostra todas as paragens. Uma nova pesquisa volta à primeira página e mantém a ordem escolhida. Clicar com o botão direito na caixa limpa-a. A pesquisa não fica guardada.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Chave    | Tipo         | Predefinição          | O que faz                                                                                                                                         |
| -------- | ------------ | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | texto        | `nearest`             | Ordem que o jogador vê até escolher uma: `nearest`, `name` ou `newest`                                                                            |
| previous | nome de item | `minecraft:arrow`     | Ícone do botão da página anterior                                                                                                                 |
| next     | nome de item | `minecraft:arrow`     | Ícone do botão da página seguinte                                                                                                                 |
| page     | nome de item | `minecraft:paper`     | Ícone do número da página                                                                                                                         |
| sort     | nome de item | `minecraft:compass`   | Ícone do botão de ordenação                                                                                                                       |
| locked   | nome de item | `minecraft:barrier`   | Ícone de uma paragem que o jogador não desbloqueou                                                                                                |
| scope    | nome de item | `minecraft:ender_eye` | Ícone do botão de âmbito, mostrado só numa rota com `"global": "toggle"`                                                                          |
| slots    | objeto       | vê abaixo             | Coluna da linha de baixo, de 0 a 8, de cada botão, pelas chaves `previous`, `sort`, `page`, `next` e `scope`. As predefinições são 0, 2, 4, 8 e 6 |

Qualquer item serve, incluindo os do próprio pacote. Um id que não seja um item é registado uma vez e mostra-se o predefinido. O menu toma-os da rota em bloco ou do item de viagem que o abriu.

**Slots.** Cada botão mantém a sua coluna em todas as páginas, e um que não possa ser usado de momento, como a seta da página anterior na primeira página, deixa a coluna vazia. Uma coluna que não seja um número inteiro de 0 a 8 é registada e usa-se a predefinição do botão. Os botões ocupam as colunas pela ordem previous, sort, page, next, scope. Quando a coluna de um botão já está ocupada, ele passa para a coluna predefinida se essa estiver livre; senão, para a primeira coluna livre a contar da esquerda, e a mudança é registada. O botão de âmbito só conta numa rota com `"global": "toggle"`.

**A viagem.** Escolher uma paragem teleporta o jogador para um espaço livre com dois blocos de altura junto à rota de destino: primeiro pelo lado para o qual está virada, se tiver `facing`, depois pelos outros lados, depois por cima (dois blocos acima se for `tall`) e, por fim, no ponto livre mais próximo. Quem vai montado desmonta, e o jogador chega sem distância de queda nem impulso. O som de viagem e `travelParticle` tocam e aparecem nas duas pontas. O preço é verificado antes da viagem e só é cobrado depois de o jogador chegar. Os jogadores em modo criativo ou espectador não pagam nada e não esperam nada. Se o bloco de destino já não existe, deixou de ser uma rota ou a sua dimensão deixou de existir, a paragem é removida da lista e o jogador é avisado.

**Em estruturas.** Uma rota tem uma entidade de bloco que guarda o seu nome e, numa rota `"toggle"`, o âmbito trocado (`Global`) e quem a colocou (`Placer`), pelo que uma guardada num template de estrutura `.nbt` (mapas de estruturas, peças de aldeia, estruturas colocadas) funciona como uma que um jogador coloque. Uma rota colocada a partir de um template mantém o âmbito guardado, mas não quem a colocou, pelo que só os operadores a podem trocar. Uma rota global junta-se à lista partilhada quando é carregada ou ativada e sai dela quando é partida.

### Levar consigo

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Chave            | Tipo                | Predefinição | O que faz                                                                                                                                          |
| ---------------- | ------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | verdadeiro ou falso | `false`      | `true`: a montada que o jogador controla vai junto, e o jogador é posto de novo nela. `false`: a montada fica para trás e o jogador chega sozinho  |
| `leashed`        | verdadeiro ou falso | `false`      | `true`: as criaturas a até 10 blocos presas ao jogador por uma corda vão junto e são presas de novo. `false`: as criaturas presas ficam onde estão |
| `pets`           | verdadeiro ou falso | `false`      | `true`: os animais domesticados do jogador que não estão sentados nem presos vão junto. `false`: os animais ficam onde estão                       |
| `crossDimension` | verdadeiro ou falso | `true`       | `true`: o que as opções acima levam também entra noutra dimensão. `false`: nada é levado entre dimensões                                           |

Toda a viagem faz o jogador desmontar, e qualquer outra coisa que o esteja a montar fica para trás.

### Altura e orientação

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` deixa a rota com dois blocos de altura, como uma porta. Para a colocar é preciso haver espaço por cima, coloca as duas metades, e partir qualquer uma remove as duas e larga uma única rota. A paragem é a metade de baixo, e usar a de cima equivale a usar a de baixo. `facing` vira-a para o jogador que a coloca, roda-a e espelha-a com um template de estrutura e faz os viajantes chegarem pelo lado para o qual está virada, a olhar na mesma direção.

O blockstate é indexado por `facing` (`north`, `east`, `south`, `west`) onde a rota tem orientação e por `half` (`lower`, `upper`) onde é alta, juntos por esta ordem, como em `facing=north,half=lower`. O RDPL escreve esse blockstate por ti quando o pacote não o tem. Um template de estrutura guarda as duas metades de uma rota alta, como faz com uma porta. Um pacote que traz o próprio blockstate para uma rota alta também tem de trazer `models/item/<name>.json` para o item, uma vez que o RDPL não deriva nenhum modelo de item do blockstate de um pacote.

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

| Chave     | Tipo                | Predefinição | O que faz                                                                                                |
| --------- | ------------------- | ------------ | -------------------------------------------------------------------------------------------------------- |
| `consume` | verdadeiro ou falso | `false`      | `true`: um item é gasto depois de o jogador chegar. O modo criativo mantém-no. `false`: o item é mantido |
| `bind`    | verdadeiro ou falso | `false`      | `true`: o item fica ligado a uma só rota em vez de abrir o menu. `false`: usar o item abre o menu        |

O objeto `portway` aceita também as chaves de uma rota em bloco que valem para uma viagem: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` e `travelParticle`. Sem `bind`, usar o item abre o menu com todas as paragens da rede dele. Não há rota onde estar, pelo que nada aparece como aqui, e as distâncias contam a partir do jogador. O menu fecha-se se o item sair dessa mão. Com `bind`, usar o item de cócoras numa rota da rede dele que o jogador conhece, ou numa global, e cujo `gate` ele abriu, liga o item a ela, e a descrição mostra o nome. Usar o item no ar viaja então até à rota ligada com todas as verificações que o menu faz. Um item sem ligação avisa isso. Se a rota ligada desapareceu, a ligação é desfeita e a paragem é esquecida.

## Modelos, blockstates e texturas

*blocos e itens*

Definir um bloco ou item regista-o. O seu *aspeto* é um conjunto de ficheiros de recursos nas mesmas pastas e no mesmo formato que o jogo usa, sob o teu próprio namespace, e nesta versão a maior parte deles é escrita por ti.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Inclui uma textura e o resto é gerado.** Para cada bloco cujo blockstate o pacote não inclui, o mod escreve o blockstate e os modelos de que o tipo precisa, apontando para `textures/block/<name>.png`, onde `<name>` é a chave da variante, e para cada item que não tem `models/item/<name>.json`, um modelo de item a apontar para `textures/item/<name>.png`. Um bloco sem textura nem modelo próprio toma emprestado o aspeto de `modelBlock`, pedra por predefinição, por isso nada é desenhado como o quadrado roxo e preto. Inclui um `blockstates/<name>.json` teu e o mod não gera nada para esse bloco e usa o teu; o mesmo para `models/item/<name>.json`.

| Tipo                                                       | Ficheiros de textura que procura                                                                         | Gerado a partir de                                                                                                                                                                                                                       |
| ---------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                       | `<name>`, com `<name>_top` e `<name>_bottom` para as faces superior e inferior quando o pacote os inclui | `cube_all`, ou `cube_bottom_top` quando há uma textura superior ou inferior                                                                                                                                                              |
| `flower`, `sapling`, `cane`, `leaves`, `container` sem baú | `<name>`                                                                                                 | `cube_all`, `cross` ou `leaves`                                                                                                                                                                                                          |
| `log`, `pillar`                                            | `<name>` para o lado, `<name>_top` para as pontas                                                        | `cube_column`                                                                                                                                                                                                                            |
| `carpet`                                                   | `<name>`                                                                                                 | o `carpet` do jogo, com a textura de `wool`, nunca um cubo inteiro                                                                                                                                                                       |
| `slab`                                                     | `<name>`                                                                                                 | `slab`, `slab_top` e um duplo `cube_all`                                                                                                                                                                                                 |
| `stairs`                                                   | `<name>`                                                                                                 | `stairs`, `inner_stairs`, `outer_stairs`, os quarenta estados todos escritos                                                                                                                                                             |
| `fence`                                                    | `<name>`                                                                                                 | `fence_post` e `fence_side` como multipart, e `fence_inventory` para a mão                                                                                                                                                               |
| `wall`                                                     | `<name>`                                                                                                 | os modelos de poste e lado do muro como multipart, e `wall_inventory` para a mão                                                                                                                                                         |
| `pane`                                                     | `<name>` para a placa, `<name>_top` para o rebordo                                                       | os cinco modelos de placa de vidro como multipart                                                                                                                                                                                        |
| `door`                                                     | `<name>_top` e `<name>_bottom`, ou `<name>` para ambos                                                   | os oito modelos de porta e os seus trinta e dois estados                                                                                                                                                                                 |
| `trapdoor`                                                 | `<name>`                                                                                                 | os três modelos de alçapão orientável                                                                                                                                                                                                    |
| `fence_gate`                                               | `<name>`                                                                                                 | os quatro modelos de portão, fechado e aberto, num muro e fora dele                                                                                                                                                                      |
| `ladder`, `vine`, `torch`                                  | `<name>`                                                                                                 | o modelo do próprio jogo para cada um                                                                                                                                                                                                    |
| `bell`                                                     | `<name>`                                                                                                 | as armações de sino do próprio jogo como `<name>_floor`, `<name>_ceiling`, `<name>_wall` e `<name>_between_walls`, o `pack_bell_body` do mod como `<name>_body`, e um blockstate de dezasseis estados `attachment` e `facing` sobre elas |
| `crop`                                                     | `<name>_stage0` até `<name>_stage<maxAge>`, ou `<name>` para todos                                       | um modelo `crop` por fase, com `age=0` a `7` mapeado nelas                                                                                                                                                                               |
| `crop` com `tall`                                          | para cada parte `<name>_part<n>_stage0` até `<name>_part<n>_stage7`, ou as texturas da base              | um modelo `crop` por idade em cada bloco de parte, com `age=0` a `7` mapeado nelas                                                                                                                                                       |
| `flower` com `tall`                                        | `<name>_part<n>`, ou a textura da base                                                                   | um modelo `cross` em cada bloco de parte                                                                                                                                                                                                 |
| `portal`                                                   | `<name>`, ou o do portal do Nether                                                                       | `cube_all` para um bloco `fullCube`, como um bloco de portal é na 1.12.2; três lajes de portal, uma por eixo, para um que não o seja, como a moldura de portal de uma dimensão                                                           |
| `banner`                                                   | a sua própria folha, ver [Estandartes](#estandartes)                                                     | o modelo de estandarte do jogo                                                                                                                                                                                                           |
| `container` com `chestModel`                               | a folha de baú indicada em `chestModel`                                                                  | o modelo `pack_chest` do mod                                                                                                                                                                                                             |

Cada textura é procurada em `textures/block/`, e o nome é a chave da variante, por isso um bloco registado como `ruby_ore` quer `textures/block/ruby_ore.png` e mais nada precisa de ser escrito. Um bloco cujo item é desenhado plano, uma porta, uma escada, uma tocha, um rebento, uma flor, uma cana, uma vine ou uma placa, toma `textures/item/<name>.png` para a mão quando existe e a sua textura de bloco quando não existe.

**Itens** tomam `textures/item/<name>.png` e um modelo `item/generated` gerado, ou `item/handheld` para uma ferramenta. Inclui `models/item/<name>.json` para os desenhar de qualquer outra forma.

**Fluidos** não precisam de modelo nenhum; é gerado um a partir das texturas `still` e `flow`.

**Um bloco com várias variantes são vários blocos.** Cada chave sob `variants` é registada por si, por isso cada uma tem o seu próprio blockstate, os seus próprios modelos e as suas próprias texturas, com o nome da chave. Não há um blockstate partilhado com uma propriedade `blocks`, e nada num blockstate precisa de dizer que variante é: `blockstates/ruby_ore.json` é o do minério de rubi, e `blockstates/deep_ruby_ore.json` é o do profundo.

### Escrever os teus

*modelos, blockstates e texturas*

Tudo o que é gerado pode ser substituído. Um blockstate que o pacote inclua é usado tal como está, no formato do próprio jogo: as `variants` do vanilla com chaves nas propriedades do bloco, ou `multipart`. As propriedades são as do próprio jogo para cada tipo: `axis` num log, `type` numa slab, `facing`, `half` e `shape` em stairs, `facing`, `half`, `hinge` e `open` numa porta, `facing`, `half` e `open` num alçapão, `facing`, `in_wall` e `open` num portão, `age` numa crop e numa cane, `stage` num sapling, `north`, `east`, `south`, `west` numa cerca ou placa com `up` acrescentado num muro e numa vine, `rotation` num estandarte de pé e `facing` num de parede, `axis` num portal, `facing` num portway que define `facing`, e `half` num que define `tall`, `attachment` e `facing` num sino com o seu `powered` fora das chaves. Um bloco `basic`, `ore`, `falling`, `leaves`, `flower` ou `container`, ou um portway que não define nenhum dos dois, tem um estado, com a chave `""`.

Aponta os modelos para os pais que aceitam texturas, não para os vanilla acabados: `cube_all` aceita um `all`; `cube_column` um `end` e um `side`; `cross` um `cross`; os pais de stairs `bottom`, `top` e `side`; `fence_post` e `fence_side` uma `texture`; `template_wall_post` e `template_wall_side` uma `wall`; os modelos de placa de vidro uma `pane` e uma `edge`; os pais de porta um `top` e um `bottom`; `template_orientable_trapdoor_*` e `template_fence_gate*` uma `texture`; `template_torch` uma `torch`; `crop` uma `crop`; `vine` e `ladder` o seu próprio nome. Um modelo que indique um modelo vanilla acabado como `oak_door_bottom_left` herda consigo as texturas do vanilla, diga o que disser o blockstate.

### Estandartes

*modelos, blockstates e texturas*

Um estandarte é o único tipo em que a forma do bloco e a forma do modelo se separam, por isso vale a pena detalhá-lo por inteiro.

**Regista dois blocos.** Uma definição dá o estandarte de pé com o teu nome e um segundo bloco chamado `<name>_wall` para o pendurado. Ambos precisam de um blockstate; só o de pé recebe um item, e esse item decide qual dos dois coloca: de pé quando clicas no topo de um bloco e de parede quando clicas num lado. Nunca colocas o bloco de parede diretamente e ele não precisa de um item próprio.

**O de pé roda em dezasseis avos.** A sua propriedade é `rotation`, de `0` a `15`, porque um estandarte roda em dezasseis avos e não em quartos. O `y` de um blockstate só aceita 0, 90, 180 e 270, por isso cada rotação aponta para um pequeno modelo próprio que toma o teu modelo de estandarte como pai e o roda com um `transform`:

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

…e assim por diante até `15`, cada uma `-22.5` graus mais à frente. O sinal coincide com o dos estandartes do próprio jogo, que rodam o simétrico da rotação. Constrói o modelo virado a sul, porque é para aí que aponta um estandarte colocado por um jogador a olhar para sul. O bloco de parede é um blockstate normal com as quatro entradas `facing` habituais a 0, 90, 180 e 270, já que não tem nada de fracionário. O blockstate Forge de um pacote da 1.12.2 é transformado exatamente nisto quando o pacote é convertido.

**O modelo tem quase dois blocos de altura.** Um estandarte ocupa um bloco para colocação e colisão, mas é desenhado muito para lá dele, e um modelo que termine no topo do próprio bloco parece atrofiado. As proporções do vanilla, em dezasseis avos de bloco, merecem ser copiadas exatamente:

| Parte             | De     | Até     |
| ----------------- | ------ | ------- |
| Poste             | `0`    | `28`    |
| Travessa          | `28`   | `29.33` |
| Tecido            | `2.67` | `29.33` |
| Largura do tecido | `1.33` | `14.67` |
| Tecido de parede  | `-13`  | `13.67` |

Assim, um estandarte de pé chega a `29.33`, quase dois blocos, e um estandarte de parede pende treze dezasseis avos de bloco *abaixo* do bloco que o segura. Os elementos do modelo podem ir de `-16` a `32`, por isso ambos cabem. A forma de parede não tem poste nem travessa, apenas tecido.

**O tecido tem o dobro da altura da largura, e a tua textura também tem de ter.** Essa face mede `13.33` por `26.67`. Se mapeares uma textura quadrada nela, o desenho fica espremido a metade da altura. As texturas de bloco não podem ter o dobro da altura da largura, já que tudo o que não é quadrado é lido como animação, por isso a saída é uma folha quadrada maior com o tecido numa parte dela: um ficheiro de 32×32 com o tecido numa região de 16×32, endereçada como `"uv": [0, 0, 8, 16]`, com as tiras do poste e da travessa no espaço ao lado. As coordenadas UV vão sempre de 0 a 16, seja qual for a resolução do ficheiro, por isso os mesmos números funcionam a qualquer tamanho.

**O seu item quer um modelo próprio.** Um item que herde um modelo tão alto vai rebentar com o espaço da ranhura à escala de bloco habitual, por isso dá a `models/item/<name>.json` um bloco `display` próprio, com a escala reduzida e o conjunto todo deslocado de volta para dentro do quadro.

**Sem um blockstate, é desenhado a partir de uma folha.** Um estandarte cujo pacote não inclui blockstate recebe um gerado, e o renderizador de estandartes do jogo desenha-o com a forma do estandarte do vanilla a partir da folha em `textures/entity/banner/<name>.png`, organizada como a do estandarte do vanilla. Isto é um acrescento desta versão; os blocos de pé e de parede decidem-no cada um pelo seu próprio blockstate.

**Não tem cores nem padrões.** Um estandarte de pacote não traz uma lista de camadas como os estandartes do vanilla. O desenho é a textura, tal como o aspeto de uma porta é a sua textura, e uma definição é um estandarte. Tingi-lo e empilhar padrões nele não é algo a que um pacote chegue.

**Toma o `material` que lhe deres.** Um estandarte de pedra é extraído com uma picareta como a pedra que diz ser.

### Texturas escritas como mapas de píxeis

*modelos, blockstates e texturas*

Uma textura pode ser um ficheiro JSON em vez de um PNG. Coloca-o onde o PNG iria, com `.json` no fim do nome completo, por isso `textures/block/panel.png.json` responde a todos os pedidos de `textures/block/panel.png`. Nada mais muda: os modelos apontam para `mypack:block/panel` como sempre fizeram, e o atlas, os mipmaps e um `.mcmeta` de animação funcionam todos, porque o que o jogo recebe continua a ser um PNG. O pacote de exemplo não inclui um único PNG; todas as texturas nele são um mapa. As camadas comprimidas são mapas de píxeis que o RDPL gera em memória a partir da textura base, e um PNG do pacote no caminho de textura da camada substitui o gerado.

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

| Chave     | Obrigatório     | Valor                    | Predefinição | O que faz                                                                    |
| --------- | --------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------- |
| `size`    | sim, ou herdado | `widthxheight`           |              | Quantos píxeis de largura e de altura                                        |
| `rows`    | sim, ou herdado | lista de textos          |              | Um texto por fila de píxeis, um carácter por píxel, de cima para baixo       |
| `palette` | sim, ou herdado | objeto                   |              | Um carácter para uma cor, `#RRGGBB` ou `#AARRGGBB`                           |
| `extends` | não             | outro mapa de píxeis     |              | O mapa de que este parte                                                     |
| `tint`    | não             | objeto com `from` e `to` |              | Recolore tudo o que foi herdado ao longo de uma rampa entre duas cores       |
| `notes`   | não             | objeto                   |              | Um carácter para uma linha a dizer para que serve, herdada e nunca desenhada |

**Não há nome para declarar.** O caminho do próprio ficheiro é o seu nome, exatamente como o de um PNG, por isso um mapa em `assets/mypack/textures/block/panel.png.json` é `mypack:block/panel` num modelo e um mapa em `assets/mypack/textures/item/gem.png.json` é `mypack:item/gem` num modelo de item. Nada aponta especialmente para um mapa de píxeis; um bloco ou um item indica a sua textura como sempre fez e nunca fica a saber qual dos dois recebeu. Isso significa também que as pastas de blocos e de itens se mantêm separadas, como acontece com os PNG: `textures/block/gem.png.json` e `textures/item/gem.png.json` são duas texturas diferentes e ficam em cache como dois ficheiros diferentes.

**Qualquer tamanho que queiras**, até 4096 por lado, e os dois lados não têm de coincidir. `16x16` é uma face de bloco normal, `16x32` é o tipo de tira alta que a metade de uma porta ou uma animação pede. O tamanho é verificado e não adivinhado: dá uma fila por linha de píxeis e um carácter por píxel na largura, ou o mapa é recusado e o registo indica a fila e o que encontrou. Um carácter sem cor na paleta fica transparente, por isso `.` ou um espaço é um buraco.

**Os moldes são o objetivo.** `extends` indica outro mapa de píxeis, como `namespace:path` ou um caminho simples no mesmo pacote, e o ficheiro que o estende herda o seu `size`, as suas `rows` e a sua `palette`. O que ele próprio indicar prevalece, e não precisa de indicar tudo, por isso uma variante inteira pode ser um punhado de cores:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Isso é uma segunda textura completa: a mesma forma em purpur, e se a forma for redesenhada no molde, todas as variantes a acompanham. Em alternativa, uma variante pode dar as suas próprias `rows` e manter a paleta do molde, que é o caminho inverso: as mesmas cores com outro padrão. A herança vai até oito níveis, um ciclo é detetado e comunicado, e um mapa que indica um molde que ninguém fornece é comunicado em vez de desenhado em branco.

**Qual de duas texturas é o molde** é decidido por qual delas tem mais distinções, não por qual foi desenhada primeiro. Uma variante dá uma cor a cada carácter, por isso todos os píxeis a que o molde chama o mesmo carácter saem da mesma cor na variante. Um minério desenhado sobre pedra, por isso, não pode herdar as `rows` da pedra: a pedra chama pedra simples às posições das manchas, e nada do que uma variante possa escrever divide um carácter em dois. Inverte e funciona. Deixa o minério ser o molde, de modo que os tons da pedra e os do minério tenham cada um caracteres próprios, e um segundo minério custa quatro cores:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Uma variante que realmente queira um padrão diferente dá as suas próprias `rows`, como acima, e depois herda apenas a paleta. Vale a pena quando as cores são o essencial e a forma é incidental; quando a forma é o essencial, põe a forma no molde e deixa as variantes indicarem cores.

**Um molde não precisa de ser uma textura.** Um mapa só é entregue ao jogo quando o seu caminho termina em `.png`, por isso um molde em `textures/block/ore_template.json` é invisível para o jogo e existe só para ser estendido, enquanto um em `textures/block/ore_template.png.json` responderia também a pedidos de `ore_template.png`. Dá a uma forma partilhada um nome sem o `.png` e nada a pode pedir por acidente.

**Um molde pode ser uma imagem real em vez de um mapa.** Aponta `extends` para um PNG que qualquer pacote ou o próprio jogo forneça e a paleta muda de significado: as chaves passam a ser as cores que já estão nessa imagem, e os valores, as cores a pôr no seu lugar. Nada é traçado e nenhuma `rows` é escrita, por isso um pacote pode recolorir uma textura do vanilla ou de um mod onde ela está:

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

Isto é um minério de rubi na própria pedra do vanilla: os quatro tons das manchas são trocados e todos os outros píxeis ficam como estavam. Uma cor que a imagem não contenha simplesmente nunca corresponde, e o tamanho vem da imagem a menos que indiques um, que então tem de coincidir.

`extends` dá preferência a um mapa de píxeis: procura primeiro o mapa nesse caminho e só recorre à imagem quando nenhum pacote fornece um. Um nome que não seja nenhum dos dois é comunicado em vez de desenhado em branco. Construir sobre uma imagem é trabalho do lado do cliente, já que são os recursos do próprio jogo a ser lidos, por isso um servidor dedicado nunca o faz.

**Um molde pode ser tingido em vez de repintado.** `tint` indica duas cores e recolore tudo o que o mapa herda ao longo da rampa entre elas. O brilho de cada cor herdada é o seu lugar nessa rampa: o preto cai em `from`, o branco cai em `to` e cada tom intermédio é misturado em proporção. A transparência não é tocada. Isto faz de um molde em escala de cinzentos mais duas cores uma variante completa:

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` pode ser omitido, caso em que é preto e o tint passa a ser uma multiplicação normal, com a mesma forma de um `tintindex` no momento de renderizar. A diferença é que este é desenhado uma vez no PNG e fica em cache, por isso não custa nada por fotograma e chega a uma textura que nada tinge, mas também não consegue seguir um bioma como `grass` ou `foliage` conseguem.

O molde continua a ser um mapa normal: abre-o, olha para ele, e é desenhado no cinzento que é. Ambas as cores aceitam `#RRGGBB`, `#AARRGGBB` ou um `0x` à frente, e um valor que não seja nenhum deles deixa o mapa por desenhar em vez de o desenhar na cor errada. Um tint é herdado como tudo o resto e o primeiro da cadeia prevalece, por isso o tint próprio de uma variante prevalece sobre o do mapa que ela estende. Funciona também num molde de imagem, onde corre depois das trocas de cor da paleta.

**Um tint é uma rampa entre duas cores**, por isso só serve para uma textura cujos tons se situem numa. Uma forma com duas regiões sem relação, a pedra de um minério contra as manchas, não é esse caso e pede que a paleta seja escrita por extenso.

**Saber o que significam os caracteres de um molde** é a parte incómoda de estender um, e é para isso que serve o bloco `notes` acima: um carácter para uma linha curta, herdada do mesmo modo que a paleta e nunca desenhada. Descreve os caracteres de um molde e quem o estender saberá quais substituir.

`/rdpl pixelmap <namespace:path>` indica então no que um mapa realmente resultou, o que é a forma fiável de escrever uma variante sem abrir todos os ficheiros da cadeia:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Cada carácter é listado com a sua cor, quantos píxeis cobre, que ficheiro da cadeia o definiu e para que esse ficheiro diz que serve. O caminho pode ser dado da forma curta, `mypack:block/panel`, ou por inteiro. Um carácter com 0 píxeis é um que a paleta nomeia e que as filas nunca usam, o que costuma ser um erro de escrita numa fila.

**As imagens desenhadas ficam guardadas em disco** em `rdploader/pixelmap-cache`, numa pasta por namespace e com o nome da textura seguido de um hash da sua origem. O hash cobre a cadeia inteira, o próprio mapa e todos os moldes acima dele, por isso editar um molde muda o carimbo de todas as variantes que herdam dele e todas são redesenhadas. Quando um mapa é redesenhado, os seus ficheiros mais antigos são varridos.

A pasta também é percorrida sempre que os pacotes são examinados, e qualquer imagem cujo mapa já nenhum pacote fornece é apagada, juntamente com qualquer pasta que fique vazia. Muda o nome a uma textura, remove um pacote, apaga um mapa, e a sua imagem em cache vai com ele em vez de ficar lá para sempre. Apagar a pasta inteira não custa nada além do tempo de as desenhar de novo, e é ignorada quando os pacotes são examinados, por isso nunca é confundida com um pacote.

Um PNG ganha sempre. Se existirem `panel.png` e `panel.png.json`, o PNG é entregue e o mapa nunca é desenhado, por isso uma textura gerada pode ser substituída mais tarde por uma pintada sem mudar nada do que aponta para ela.

**Ninguém tem de escrever estes ficheiros à mão.** O repositório inclui scripts para todo o percurso de ida e volta em `pixelmap/`: `png_to_pixelmap.py` transforma um PNG num mapa, `convert_pack.py` faz isso para todas as texturas que um pacote contém, e `verify_pack.py` desenha os mapas de um pacote convertido e compara-os com os PNG de que vieram, para que uma conversão possa ser verificada antes de os originais serem postos de parte.

### Armadilhas que vale a pena conhecer

*modelos, blockstates e texturas*

**Um modelo que indique um modelo vanilla acabado herda também as texturas do vanilla.** `torch`, `ladder`, `oak_door_bottom_left` e `wheat_stage0` trazem todos as suas próprias texturas, por isso um modelo que aponte para um deles fica com o aspeto do vanilla, seja o que for que ponhas ao lado. Modelos pai como `cube_all`, `cross` e `crop` tomam as texturas do modelo que os indica e comportam-se bem, e o mesmo acontece com os modelos de porta, alçapão e portão.

**Os nomes vêm do ficheiro de idioma.** Um bloco ou item mostra uma chave em bruto até `lang/en_us.json` lhe dar um nome, e as chaves são as do próprio jogo: `block.mypack.ruby_ore` para um bloco e para o item que o coloca, `item.mypack.ruby` para um item, `itemGroup.mypack.tab` para um separador criativo, `fluid_type.mypack.molten_ruby` e `fluid.mypack.molten_ruby` para um fluido, `effect.mypack.ruby_sight` para um efeito de poção, `entity.mypack.angry_cow` para uma variante de entidade, `biome.mypack.ruby_forest` para um bioma. Um nome cada; nada nesta versão quer uma chave escrita duas vezes.

## Fazer o vanilla tratar bem o teu bloco

*blocos e itens*

O vanilla verifica os seus próprios blocos por identidade numa dúzia de sítios, por isso um bloco de pacote que devia obviamente funcionar muitas vezes não funciona. Duas chaves resolvem isso.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** lista os tipos de planta que o teu bloco suporta, para que rebentos, colheitas e flores possam ser plantados nele: `plains`, `desert`, `beach`, `cave`, `water`, `nether` e `crop`. A **1.21.1** não tem tipos de planta de todo; aí, `bush` em `behavesAs` faz o que `plains` fazia, a lista de solo da própria planta decide o resto, e a chave é lida e ignorada.

**`behavesAs`** faz o vanilla tratar o teu bloco como um dos seus:

| Valor     | O que faz                                                                                                               |
| --------- | ----------------------------------------------------------------------------------------------------------------------- |
| `till`    | Uma enxada transforma-o em terra cultivada, ou no que o `hoeTillsInto` da config indicar                                |
| `path`    | Uma pá transforma-o num caminho de terra, ou no que o `shovelPathBecomes` indicar                                       |
| `bush`    | Flores, erva e rebentos podem ser plantados nele e permanecem nele, como na terra. O mesmo que `plains` em `plantTypes` |
| `animals` | Os animais fazem spawn nele sob luz, como na relva                                                                      |

### Escudos contra spawn e meteorologia

Um bloco pode impedir que mobs apareçam à sua volta, manter a meteorologia longe do chão em redor, ou as duas coisas.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** interrompe o spawn natural num cubo à volta do bloco, `radius` blocos em todas as direções, incluindo para cima e para baixo. Os spawners, os ovos de spawn, os comandos e a reprodução continuam a funcionar. Actua assim que o bloco é colocado e pára quando é partido.

| Chave      | Valor                                | Padrão    | O que faz                                                                                                                                                     |
| ---------- | ------------------------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 a 128                              | 32        | Até onde o bloco chega                                                                                                                                        |
| `mobs`     | `hostile`, `passive`, `all`          | `hostile` | Que mobs são interrompidos: monstros, todos os outros, ou ambos                                                                                               |
| `entities` | lista de ids de entidades ou `#tags` | nenhum    | Interrompe apenas estes, ainda dentro de `mobs`. Um id desconhecido é registado no log e deixado de fora. Uma `#tag` interrompe todas as entidades dessa tag. |

**`blocksWeather`** mantém a chuva e a neve fora de cada coluna dentro de `radius` blocos de largura, a qualquer altura. Não se acumula neve ali, nem a sazonal, a água não congela, os caldeirões não se enchem e os raios não caem. Os jogadores com RDPL não veem chuva ou neve a cair ali e não ouvem a chuva. A neve que já está no chão continua a derreter. Uma dimensão com o seu próprio renderizador de meteorologia continua a desenhar ali a chuva.

| Chave    | Valor   | Padrão | O que faz                         |
| -------- | ------- | ------ | --------------------------------- |
| `radius` | 1 a 128 | 32     | Quantos blocos de largura alcança |

## Itens

*blocos e itens*

`<namespace>/items/*.json`

Cada chave dentro de `variants` é um item, registado sob o namespace do pacote, por isso um ficheiro com `ruby_apple` e `dried_ruby_apple` regista `mypack:ruby_apple` e `mypack:dried_ruby_apple`; o nome do próprio ficheiro é apenas um agrupamento. O modelo de cada um é gerado a partir de `textures/item/<name>.png`, a menos que o pacote inclua `models/item/<name>.json`.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa. Uma chave marcada para um tipo só é lida por esse tipo.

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

| Tipo            | O que obténs                                                                                                                                                |
| --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`         | Um item simples. Usado quando falta o `type`                                                                                                                |
| `food`          | Comido, com fome e saturação                                                                                                                                |
| `drink`         | Bebido em vez de comido, devolvendo um recipiente vazio                                                                                                     |
| `tool`          | Picareta, machado, pá, enxada ou espada a partir de um material                                                                                             |
| `armor`         | Capacete, peitoral, calças ou botas a partir de um material                                                                                                 |
| `seed`          | Planta uma das tuas colheitas                                                                                                                               |
| `potion`        | Aplica os teus efeitos de poção quando usado                                                                                                                |
| `potion_bottle` | Guarda os teus tipos de poção e mostra-os num separador criativo                                                                                            |
| `portway`       | Viaja até uma rota: abre o menu de todas as paragens ou vai até àquela a que está ligado. Ver [Rotas](#rotas)                                               |
| `container`     | Uma bolsa: um inventário levado na mão, ou usado, ver [Contentores](#contentores)                                                                           |
| `bow`           | Um arco com durabilidade própria, item de reparação, dano da flecha, velocidade da flecha, tempo de puxar e dispersão. As suas chaves estão escritas abaixo |

Um `potion_bottle` lista o que pode guardar com `potionTypes`, uma lista de nomes de tipos de poção como `["mypack:ruby_tonic"]`. Um com a lista vazia não regista nada, e o registo avisa.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Chave       | Significado                                                                                                                                               |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Um nome de item, como outro `potion_bottle` ou `minecraft:splash_potion`. A pólvora no suporte de poções transforma este frasco nele. Predefinição nenhum |
| `lingering` | Um nome de item em que o sopro de dragão transforma a forma `splash`, por isso precisa de `splash`. Predefinição nenhum                                   |

Um item simples com `locates` é uma bússola localizadora. O clique direito procura o local mais próximo com esse nome e aponta o item para ele, e quem o segura fica a saber onde a agulha parou. O nome é uma estrutura vanilla como `Village`, o id de um bioma como `minecraft:river` ou um nome registado com `locateAs`. O item empilha só até 1, e `cooldown` define durante quanto tempo recusa outra pesquisa.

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

Um nome de `locates` que começa por `#` é uma tag de estrutura: o item encontra a estrutura mais próxima dessa tag.

O destino fica guardado na pilha, por isso o item continua a apontar para ele até ao próximo clique direito e gira em qualquer outra dimensão. A agulha é desenhada pelo modelo do próprio item, que usa a mesma substituição `angle` da bússola vanilla, uma entrada por fotograma:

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

Um item simples com `sleepingBag` é um saco-cama. Com um clique direito na face de cima de um bloco sólido, à noite, quem o segura deita-se no bloco acima. Aplicam-se as mesmas condições de uma cama: noite, uma dimensão que permita dormir e nenhuma criatura hostil a menos de oito blocos. A noite é saltada quando todos os jogadores dormem, como com as camas. Acordar não altera o ponto de reaparecimento, e o saco fica no inventário. `cooldown` impede que seja usado outra vez de imediato.

### Discos de música

*itens*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Chave                | Tipo                           | Predefinição | O que faz                                                                                   |
| -------------------- | ------------------------------ | ------------ | ------------------------------------------------------------------------------------------- |
| `jukebox`            | objeto                         | nenhum       | Obrigatório para um item `record`. Sem ele, ou sem `jukebox.sound`, o item não regista nada |
| `jukebox.sound`      | nome de som                    | nenhum       | A música que um jukebox toca                                                                |
| `jukebox.ticks`      | número inteiro, de 1 para cima | nenhum       | A duração da música em ticks. Se for omitido, a música nunca acaba sozinha                  |
| `jukebox.comparator` | número inteiro, de -1 a 15     | `-1`         | O nível de redstone que um jukebox dá enquanto o disco toca. `-1` dá o nível 1              |

### Chaves de ficheiro de itens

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

| Chave                 | Obrigatório   | Valor                                                   | Predefinição                    | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------- | ------------- | ------------------------------------------------------- | ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sim           | objeto de nome de variante para variante                |                                 | Um item por entrada. A chave é o seu nome de registo, e dá nome ao seu modelo, à sua textura e à sua chave de idioma                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `type`                | não           | um dos tipos acima                                      | `basic`                         | Que tipo o item toma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `creativeTab`         | não           | nome de separador                                       | nenhum                          | O separador em que aparece, ver [Separadores criativos](03-blocks-and-items-2.md#separadores-criativos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `material`            | tool, armor   | nome de material                                        | nenhum                          | De qual dos teus materiais é feito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                     | nenhum                          | Que ferramenta é. Uma `sword` é uma ferramenta da 1.12.2 e não uma espada vanilla: bate com 3 mais o `damage` do material, extrai os blocos cujo `harvestTool` é `sword`, aceita encantamentos de mineração, e nem varre nem corta teias de aranha                                                                                                                                                                                                                                                                                                                          |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                         | nenhum                          | Onde é usada. `helmet`, `chestplate`, `leggings` e `boots` também funcionam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `eat`                 | food          | booleano                                                | `false`                         | `true`: usa a animação de comer. `false`: não usa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `alwaysEdible`        | food          | booleano                                                | `false`                         | `true`: pode ser comido com a barra de fome cheia. `false`: só quando há fome, como no vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `useDuration`         | drink, potion | número inteiro, ticks                                   | `32`                            | Para `drink` e `potion`: quanto tempo demora a beber, em ticks (20 ticks = 1 segundo). Os outros tipos ignoram-no                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `attackReach`         | não           | número decimal, blocos                                  | `3.0`                           | Até onde chega um golpe com o item na mão principal. Vale também para o clique direito em criaturas. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `sweep`               | não           | objeto                                                  | nenhum                          | Fere também outras criaturas à volta de um golpe com força total. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `combo`               | não           | objeto                                                  | nenhum                          | Golpes dados com no máximo `window` ticks entre si percorrem `steps`. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `fireSeconds`         | não           | número inteiro, 0 ou mais                               | `0`                             | Põe em chamas a criatura atingida por este número de segundos. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fireSkips`           | não           | lista de ids ou tipos de entidade                       | nenhum                          | Criaturas que um golpe que acerta nunca põe em chamas, como as que o `finisher` já trata. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `finisher`            | não           | objeto                                                  | nenhum                          | Um golpe de acabamento contra os mobs indicados, desferido depois do golpe do jogo. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `chargeLeap`          | não           | objeto                                                  | nenhum                          | Segure o uso e largue para lançar o jogador. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `landingSlam`         | não           | objeto                                                  | nenhum                          | A queda depois de tempo suficiente no ar fere e afeta tudo por perto. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `onHit`               | não           | lista de objetos                                        | nenhum                          | Cada entrada aplica um efeito de poção e/ou dano em área quando um golpe acerta. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `unbreakable`         | não           | `true` ou `false`                                       | `false`                         | O item não sofre desgaste e não mostra barra de dano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `noBlockBreak`        | não           | booleano                                                | `false`                         | Um golpe com o item na mão principal não parte bloco nenhum, como uma espada criativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `attackSpeed`         | não           | número decimal                                          | conforme a classe de ferramenta | Em `tool`, o atributo de velocidade de ataque, como numa espada que é `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `cooldown`            | não           | número inteiro, ticks                                   | `0`                             | Em `food`, `drink` e `potion`, quanto tempo o item recusa nova utilização depois de consumido; num item com `rolls`, quanto tempo entre lançamentos; num item com `runs`, quanto tempo até ao próximo clique direito, mostrado como a animação de recarga do item do vanilla                                                                                                                                                                                                                                                                                                |
| `container`           | drink         | nome de item                                            | nenhum                          | O que fica para trás, como uma garrafa. Num item `container`, esta chave são antes as definições da própria bolsa, ver [Contentores](#contentores)                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `crop`                | seed          | nome de bloco                                           | nenhum                          | A colheita que planta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `soil`                | seed          | nome de bloco                                           | `minecraft:farmland`            | Onde pode ser plantada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rolls`               | não           | `coin`, `d6`, `2d6+1`, um dado ou um baralho            | nenhum                          | Num item simples, um clique direito lança-o como o `/rdplserver game` faria e informa o público predefinido do pacote. Ver [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                                                                                                                                                                                                                                                                                                                            |
| `rollStore`           | não           | nome de um objetivo                                     | nenhum                          | Para um item com `rolls`, o objetivo da tabela de pontuação que recebe o total do lançamento como pontuação de quem o segura a cada utilização. Um objetivo que não existe faz o lançamento ser recusado com uma linha no chat                                                                                                                                                                                                                                                                                                                                              |
| `locates`             | não           | `Village`, `minecraft:river`                            | nenhum                          | Num item simples, o clique direito procura o local mais próximo com esse nome e aponta o item para ele, como uma bússola. O nome é uma estrutura ou um bioma vanilla, ou um nome registado com `locateAs`. O item empilha só até 1. Vê o parágrafo da bússola localizadora acima                                                                                                                                                                                                                                                                                            |
| `locatesEye`          | não           | booleano                                                | `false`                         | `true`: para um item que `locates`, um clique direito que encontra o sítio também lança um olho de Ender do portador na direção dele, voando como um olho de Ender do vanilla                                                                                                                                                                                                                                                                                                                                                                                               |
| `locatesSound`        | não           | ID de evento sonoro                                     | nenhum                          | Para um item que `locates`, um som tocado ao portador a cada clique direito, como `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `locatesRange`        | não           | número inteiro, blocos                                  | `0`                             | Para um item que `locates`, a que distância pode estar o sítio, medida na horizontal a partir do portador. Um sítio mais longe conta como não encontrado. `0` não põe limite                                                                                                                                                                                                                                                                                                                                                                                                |
| `passesTurn`          | não           | booleano                                                | `false`                         | `true`: num item simples, um clique direito passa a vez de quem o segura, como o `/rdplserver game pass` faz. `false`: não passa a vez. Ver [Por turnos](08-game-modes.md#por-turnos)                                                                                                                                                                                                                                                                                                                                                                                       |
| `portway`             | portway       | objeto                                                  | nenhum                          | As definições de um item de viagem: as [chaves de rota](#rotas) que valem para uma viagem, mais `consume` e `bind`. Ver [Itens de viagem](#itens-de-viagem)                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sleepingBag`         | não           | booleano                                                | `false`                         | `true`: para um item simples, um clique direito na face de cima de um bloco deita quem o segura para dormir e salta a noite como uma cama. Nunca altera o ponto de reaparecimento e não se gasta. Só funciona onde se pode dormir. Ignorado com `locates`, `rolls` ou `passesTurn`. `false`: não deita quem o segura                                                                                                                                                                                                                                                        |
| `curioSlot`           | não           | nome de uma ranhura do Curios                           | nenhum                          | A ranhura do Curios em que o item pode ser usado, para qualquer tipo de item. Ignorada se o Curios não estiver instalado                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `wornEffects`         | não           | lista de efeitos                                        | nenhum                          | Efeitos de poção mantidos em quem usa o item enquanto ele estiver na sua ranhura do Curios, como `potion`, `amplifier`, `ambient` e `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `wornAttributes`      | não           | lista de alterações de atributos                        | nenhum                          | Alterações de atributos mantidas em quem usa o item enquanto ele estiver na sua ranhura do Curios, como `attribute`, `amount` e `operation`                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `needs`               | não           | objeto                                                  | nenhum                          | O que o jogador tem de cumprir para usar o item. Quem não cumpre não consegue clicar com o botão direito nem bater com o item, e é avisado de que ainda não o pode usar. As chaves são `advancement` e as chaves de estado do `unlock` de um portão: `team`, `notTeam`, `anyTeam`, `tag`, `objective` com `scoreAtLeast`, e `scoreOf`                                                                                                                                                                                                                                       |
| `fallImmune`          | não           | booleano                                                | `false`                         | Só armaduras. `true` numa peça `feet`: quem a veste não sofre dano de queda. Outro slot ou outro tipo regista um erro e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `explosionResistance` | não           | número decimal, de 0 a 1                                | `0`                             | Só armaduras. A parte do dano de explosão que é retirada, `0.1` são dez por cento. Somada nas peças vestidas e limitada a `1`. É retirada antes de os pontos de armadura contarem                                                                                                                                                                                                                                                                                                                                                                                           |
| `knockbackResistance` | não           | número decimal, de 0 a 1                                | `0`                             | Só armaduras. Resistência ao empurrão acrescentada enquanto a peça está vestida na sua própria ranhura; `0.6` são sessenta por cento, e `1` é imunidade total ao empurrão. Soma-se à resistência ao empurrão geral do portador e desaparece quando a peça é tirada.                                                                                                                                                                                                                                                                                                         |
| `attractItems`        | não           | objeto                                                  | nenhum                          | Puxa os itens largados na direção do portador a cada tick: numa armadura enquanto é vestida, em qualquer outro item enquanto está na mão principal                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `heldSound`           | não           | nome de som                                             | nenhum                          | Um som em ciclo para o jogador que tem o item em qualquer das mãos, como o zumbido de um sabre de luz, e que para assim que o item é trocado ou guardado. Só quem o segura o ouve, no volume máximo e sem direção. O som não precisa de outra entrada em `sounds.json` além da que indica o ficheiro                                                                                                                                                                                                                                                                        |
| `firework`            | não           | objeto                                                  | nenhum                          | Um clique direito lança ou rebenta um fogo de artifício, em qualquer tipo de item. Ver [Fogos de artifício](#fogos-de-artifício)                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `runs`                | não           | id de função                                            | nenhum                          | Para um item simples, um clique direito, no ar ou sobre um bloco, executa a função como e no sítio do portador, no servidor. Corre depois do uso fixo de `rolls`, `locates`, `passesTurn` ou `sleepingBag` quando o item o tem. Uma função que nenhum pacote fornece é registada no log e nada corre. Sem ela, um clique direito faz o que fazia antes                                                                                                                                                                                                                      |
| `script`              | não           | texto                                                   | nenhum                          | Um script a executar com clique direito, ver [Scripts](09-control-1.md#scripts). Pode ser definido junto com `runs`. Um script cujo resultado seja `"cancel"` ignora o cooldown do item                                                                                                                                                                                                                                                                                                                                                                                     |
| `scriptFile`          | não           | caminho                                                 | nenhum                          | O mesmo, como um caminho em `scripts/` que termina em `.js`, ver [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`            | não           | lista de ids de mods ou namespaces de pacotes           | nenhum                          | O ficheiro é ignorado, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight`              | não           | número a partir de 0                                    | nenhum                          | Peso transportado de um item (para um bloco, do seu item), na unidade dos ficheiros de pesos. Prevalece sobre cada entrada dos ficheiros de pesos. Ver [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                                                                       |
| `fireResistant`       | não           | booleano                                                | `false`                         | `true`: o item largado não arde no fogo nem na lava.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `rarity`              | não           | `common`, `uncommon`, `rare`, `epic` ou uma cor do chat | `common`                        | Define a raridade do item, que colore o seu nome. Uma cor como `gold` ou `dark_purple` também funciona. Ganha a qualquer `rarity` da própria variante. Um nome desconhecido regista um erro e o item fica `common`.                                                                                                                                                                                                                                                                                                                                                         |
| `rarityWhen`          | não           | lista de objetos                                        | nenhum                          | Uma raridade que depende da pilha. Cada entrada tem uma `rarity`, escrita como acima, e `nbt` (SNBT que o `minecraft:custom_data` da pilha tem de conter), `damage` (o valor de dano da pilha), ou ambos. Prevalece a primeira entrada que corresponda, sobre a `rarity`. Uma pilha com um componente `minecraft:rarity` próprio mantém-no                                                                                                                                                                                                                                  |
| `glint`               | não           | booleano                                                | sem alteração                   | `true`: o item mostra sempre o brilho de encantamento. `false`: nunca o mostra, mesmo encantado                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enchantability`      | não           | int, 0 ou mais                                          | sem alteração                   | Qualidade dos encantamentos que uma mesa dá ao item, em qualquer tipo de item. O ouro é 22. `0` impede a mesa de encantar o item. A mesa oferece só os encantamentos que servem o item                                                                                                                                                                                                                                                                                                                                                                                      |
| `full3d`              | não           | booleano                                                | pelo `type`                     | `true`: segurado como uma ferramenta ou espada. `false`: segurado como um item simples. Escolhe o pai do modelo gerado, por isso não faz nada quando o pacote traz o seu próprio modelo de item                                                                                                                                                                                                                                                                                                                                                                             |
| `attributes`          | não           | objeto                                                  | nenhum                          | Modificadores de atributo acrescentados aos do próprio item, como `{"attackDamage": 4}`. A forma longa, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, define também a `operation` (`0` soma, `1` multiplica a base, `2` multiplica o total) e o `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`. Sem `slot`, usa-se a ranhura natural do item: o da sua armadura para armaduras, a mão principal nos restantes. Os modificadores somam-se aos do item, e uma pilha que já traz modificadores de atributo próprios fica como está. |
| `repair`              | não           | `false`, ou um id de item, `#tag` ou `*`                | nenhum                          | `false` recusa a reparação na bigorna, embora dois itens iguais ainda se combinem. Um texto é o que repara o item, ao custo do vanilla. `true` ou um texto vazio regista um erro e deixa a reparação como está. O `repair` do próprio item ganha a qualquer ficheiro de regras de bigorna. Num `bow`, um texto continua a ser o material de reparação próprio do arco, como antes.                                                                                                                                                                                          |

### Fogos de artifício

*itens*

Um objeto `firework` em qualquer item, seja qual for o seu `type`, faz de um clique direito o lançamento de um foguete. O foguete é um do vanilla, por isso o seu voo, o seu rebentamento vanilla e o seu dano funcionam como de costume, e os rebentamentos de partículas do próprio item vêm por cima.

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

| Chave        | Obrigatória | Valor                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ----------- | -------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | não         | objeto                     | nenhum       | Um clique direito com o item lança ou rebenta um fogo de artifício                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `replaceUse` | não         | booleano                   | `false`      | `false`: um item com um clique direito próprio (comida, bebida, uma ferramenta, `rolls`, `locates` e assim por diante) conserva-o, e o fogo de artifício só dispara agachado. Um item sem uso próprio dispara com um clique simples. `true`: um clique simples dispara sempre e o uso próprio do item perde-se                                                                                                                                                                                                    |
| `mode`       | não         | `launch` ou `burst`        | `launch`     | `launch`: um foguete sobe durante `flight` e rebenta. `burst`: o foguete rebenta logo no alvo                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `on`         | não         | `block`, `air` ou `both`   | `block`      | `block`: clique direito num bloco, e o foguete fica na face clicada como um do vanilla. `air`: clique direito no ar, e começa 2 blocos ao longo do olhar. `both`: qualquer um                                                                                                                                                                                                                                                                                                                                     |
| `flight`     | não         | inteiro de `0` a `3`       | `1`          | Tempo de voo como no vanilla, onde `1` é cerca de um segundo                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `consume`    | não         | booleano                   | `true`       | `true`: gasta-se um item por lançamento. `false`: não se gasta nenhum item. O criativo nunca gasta nenhum                                                                                                                                                                                                                                                                                                                                                                                                         |
| `dispense`   | não         | booleano                   | `true`       | `true`: um dispensador dispara o item como foguete: `launch` do lado para onde está virado, `burst` no bloco à frente. `false`: o dispensador larga o item como faz sem `firework`                                                                                                                                                                                                                                                                                                                                |
| `explosions` | não         | lista                      | nenhuma      | Os rebentamentos vanilla, cada um com as chaves abaixo. Uma lista vazia significa nenhum rebentamento vanilla e nenhum dano vanilla                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | não         | id de função               | nenhum       | Uma função executada na posição do foguete sempre que detona, no servidor. O evento de script `firework_burst` dispara no mesmo momento. Uma função que nenhum pack fornece é registada e nada é executado. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). A função corre primeiro, depois o script, com `pos` ligado. Um script com falha é registado e não altera nada |
| `burst`      | não         | objeto ou lista de objetos | nenhum       | Os rebentamentos do próprio item: partículas do item lançadas da posição do foguete quando detona. Um único objeto conta como uma lista de um                                                                                                                                                                                                                                                                                                                                                                     |

**Chaves de uma entrada de `explosions`**

| Chave              | Obrigatória | Valor                                                    | Predefinição                    | O que faz                                                                                     |
| ------------------ | ----------- | -------------------------------------------------------- | ------------------------------- | --------------------------------------------------------------------------------------------- |
| `shape`            | não         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | `small_ball`                    | A forma vanilla desse rebentamento                                                            |
| `colors`, `fade`   | não         | lista de cores hexadecimais                              | `colors` branco, `fade` nenhuma | As cores e as cores para que se desvanece, como os corantes do vanilla                        |
| `trail`, `twinkle` | não         | booleano                                                 | `false`                         | `true`: acrescenta o rasto e a cintilação do vanilla. `false`: não acrescenta nenhum dos dois |

**Chaves de uma entrada de `burst`**

| Chave      | Obrigatória           | Valor                                    | Predefinição                                            | O que faz                                                                                                                                                                                                                                                                                          |
| ---------- | --------------------- | ---------------------------------------- | ------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sim                   | nome de item                             | nenhum                                                  | O item cujo ícone as partículas mostram. Sem ele a entrada é omitida, com um erro no registo                                                                                                                                                                                                       |
| `texture`  | não                   | caminho da textura                       | nenhum                                                  | Uma partícula desenhada a partir de uma textura em vez de um item: `mypack:particle/popcorn` é `assets/mypack/textures/particle/popcorn.png`. Precisa do RDPL no cliente; um cliente sem ele não vê nenhuma partícula desta entrada. Com `particle` e `texture` ambos definidos, é usado `texture` |
| `count`    | não                   | inteiro de `1` a `200`                   | `40`                                                    | Quantas partículas                                                                                                                                                                                                                                                                                 |
| `speed`    | não                   | decimal                                  | `0.3`                                                   | Velocidade das partículas, em blocos por tick                                                                                                                                                                                                                                                      |
| `pattern`  | não                   | `sphere`, `ring`, `fountain` ou `points` | `sphere`                                                | `sphere`: todas as direções. `ring`: um círculo horizontal plano. `fountain`: um cone para cima. `points`: a lista `points`                                                                                                                                                                        |
| `points`   | com `pattern: points` | lista de `[x, y, z]`                     | nenhum                                                  | Uma partícula por ponto, lançada nessa direção escalada para `speed`. `count` é ignorado. Sem um ponto utilizável a entrada é omitida                                                                                                                                                              |
| `spread`   | não                   | decimal de `0` a `1`                     | `0`                                                     | Variação aleatória somada a cada direção                                                                                                                                                                                                                                                           |
| `delay`    | não                   | inteiro de `0` a `40`                    | `0`                                                     | Ticks depois da detonação em que esta entrada dispara, a partir de onde o foguete rebentou                                                                                                                                                                                                         |
| `sound`    | não                   | nome de som                              | o estrondo quando `explosions` está vazio, senão nenhum | Um som que o servidor toca na detonação. O rebentamento vanilla toca o seu                                                                                                                                                                                                                         |

**Qualquer forma são dados.** Um padrão `points` aceita as direções que escreveres, por isso um coração, uma letra ou um anel de grãos não precisa de código. Dá-lhe as entradas que a forma pedir, e usa `delay` para desenhar uma depois da outra.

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

**Fabrico de um fogo de artifício**

Um pacote pode fabricar um foguete e uma estrela como receitas próprias. As receitas são dinâmicas, por isso nenhuma aparece no livro de receitas nem no JEI. Um foguete fabricado é lançado com o voo e as explosões vanilla da sua grelha, e não com o `flight` e os `explosions` do objeto `firework` do item; as suas entradas `burst` continuam a vir desse objeto. Um foguete fabricado sem estrela não tem explosões vanilla, e os `explosions` não são acrescentados, como no vanilla.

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

| Chave       | Obrigatório | Valor                                    | Predefinição                              | O que faz                                                                                                                                                       |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | sim         | `resourcedatapackloader:firework_rocket` | nenhum                                    | O tipo de receita                                                                                                                                               |
| `result`    | não         | objeto de item com `id` e `count`        | `minecraft:firework_rocket`, contagem `3` | O foguete fabricado                                                                                                                                             |
| `paper`     | não         | objeto de item                           | `minecraft:paper`                         | O único papel que a grelha aceita                                                                                                                               |
| `powder`    | não         | objeto de item                           | `minecraft:gunpowder`                     | O voo: o número de pólvora na grelha, de `1` até `maxPowder`                                                                                                    |
| `star`      | não         | objeto de item                           | `minecraft:firework_star`                 | Cada estrela na grelha acrescenta a sua explosão vanilla, a partir do seu `Explosion`. Uma estrela sem nenhuma não acrescenta nada. Qualquer número de estrelas |
| `maxPowder` | não         | número inteiro `1` a `3`                 | `3`                                       | A pólvora máxima que a grelha aceita                                                                                                                            |

**Chaves de uma receita de estrela**

| Chave                 | Obrigatório | Valor                                                    | Predefinição                                                                      | O que faz                                                                                                                                                             |
| --------------------- | ----------- | -------------------------------------------------------- | --------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | sim         | `resourcedatapackloader:firework_star`                   | nenhum                                                                            | O tipo de receita                                                                                                                                                     |
| `result`              | não         | objeto de item com `id` e `count`                        | `minecraft:firework_star`, contagem `1`                                           | A estrela fabricada                                                                                                                                                   |
| `powder`              | não         | objeto de item                                           | `minecraft:gunpowder`                                                             | Exatamente um na grelha cria uma estrela nova. Sem nenhum, a grelha desvanece uma estrela do item resultado: os seus corantes passam a ser as cores de desvanecimento |
| `shapes`              | não         | lista de objetos com `ingredient` e `shape`              | carga de fogo `large_ball`, pepita de ouro `star`, cabeça `creeper`, pena `burst` | As formas. Uma lista `shapes` definida substitui a lista vanilla. No máximo um item de forma na grelha                                                                |
| `shapes[].ingredient` | sim         | objeto de item                                           | nenhum                                                                            | O item que dá a forma                                                                                                                                                 |
| `shapes[].shape`      | sim         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | nenhum                                                                            | A forma vanilla que dá                                                                                                                                                |
| `flicker`             | não         | objeto de item                                           | `minecraft:glowstone_dust`                                                        | Acrescenta a cintilação vanilla. No máximo uma na grelha                                                                                                              |
| `trail`               | não         | objeto de item                                           | `minecraft:diamond`                                                               | Acrescenta o rasto vanilla. No máximo um na grelha                                                                                                                    |

Os corantes na grelha dão as cores, como no vanilla. Um item de estrela do pacote mostra as mesmas cores e a mesma descrição da forma que uma estrela vanilla. Um ingrediente que corresponda a duas chaves, como uma pólvora que também é uma estrela, corresponde à primeira chave verificada, por isso ingredientes de pólvora e estrela sobrepostos não são suportados.

**O gatilho é um clique direito.** Atirar e bater não são gatilhos, porque nenhuma chave de item os modela. `cooldown` é a chave de item habitual e aplica-se depois de um lançamento. Um foguete com `explosions` fere as criaturas próximas exatamente como um foguete vanilla, e com uma lista vazia não faz dano. O impulso do élitro não está coberto.

### Chaves de variantes de itens

*itens*

| Chave        | Obrigatório | Valor                                | Predefinição | O que faz                                                                                                                                                                                                                                                                 |
| ------------ | ----------- | ------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | não         | 1 a 64                               | `64`         | Tamanho da pilha                                                                                                                                                                                                                                                          |
| `rarity`     | não         | `common`, `uncommon`, `rare`, `epic` | `common`     | Cor do nome na dica                                                                                                                                                                                                                                                       |
| `healAmount` | food        | número inteiro, meias coxas          | `0`          | Fome restaurada                                                                                                                                                                                                                                                           |
| `saturation` | food        | número decimal                       | `0.0`        | Saturação restaurada                                                                                                                                                                                                                                                      |
| `tags`       | não         | lista de ids de tags                 | nenhum       | Tags de itens em que esta variante é escrita; os ficheiros de tags são gerados para ti                                                                                                                                                                                    |
| `potion`     | food, drink | `potion,duration,amplifier`          | nenhum       | Um efeito aplicado quando a variante é comida ou bebida. Uma quarta parte, `true`, torna-o ambiente. Um efeito benéfico aparece com o nome a verde na dica, seguido do amplificador em algarismos romanos quando é superior a 0, e nenhum efeito que dê mostra partículas |
| `potions`    | food, drink | lista de objetos                     | nenhum       | Vários efeitos aplicados quando a variante é comida ou bebida, cada um com `potion` (um nome de efeito), `duration` (ticks, `200`), `amplifier` (`0`) e `chance` (percentagem, `100`; cada entrada sorteia por si)                                                        |

### Armas

*itens*

Um item pode chegar mais longe do que os `3.0` blocos do jogo, ferir as criaturas à volta do seu alvo ou percorrer uma sequência de golpes. As chaves ficam no ficheiro do item, junto a `attackSpeed`. O exemplo omite as outras chaves.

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

`attackReach` é o alcance de um golpe com o item na mão principal, em blocos, acima de `0` e no máximo `64`. Vale também para o clique direito em criaturas. O modo criativo mantém o seu alcance extra por cima, e um bloco só é alcançado até onde o jogo permite.

`sweep` fere as outras criaturas à volta do alvo quando um golpe acerta com força total, isto é, acima de 90% do tempo de recarga do ataque. Aceita estas chaves:

| Chave    | Obrigatório | Valor                          | Predefinição | O que faz                                        |
| -------- | ----------- | ------------------------------ | ------------ | ------------------------------------------------ |
| `shape`  | não         | `box`, `arc`, `line`, `circle` | `box`        | A forma que escolhe as criaturas. Ver abaixo     |
| `reach`  | não         | número decimal, de 0.1 a 64    | `3.0`        | Até onde a forma chega, em blocos                |
| `angle`  | não         | número decimal, de 1 a 360     | `90.0`       | Em `arc`, a abertura do leque em graus           |
| `width`  | não         | número decimal, de 0.1 a 64    | `1.0`        | Em `line`, a largura da faixa em blocos          |
| `damage` | não         | número decimal, de 0 a 10      | `0.5`        | A parte do dano do golpe que cada criatura sofre |

- `box` é o golpe em área do próprio jogo: criaturas ao lado do alvo, a no máximo `attackReach` blocos do jogador, o do item (`3.0` sem ele). As outras chaves são ignoradas.
- `arc` é um leque à frente do jogador, com `angle` graus de abertura e `reach` blocos de comprimento, para criaturas mais ou menos à altura do jogador.
- `line` é uma faixa de `width` blocos de largura ao longo da linha de visão do jogador, com `reach` blocos de comprimento.
- `circle` são todas as criaturas a no máximo `reach` blocos do jogador, mais ou menos à sua altura, à frente ou atrás.

`combo` faz os golpes dados com no máximo `window` ticks entre si percorrerem `steps`, um passo por golpe, e recomeçarem depois do último:

| Chave    | Obrigatório | Valor                              | Predefinição | O que faz                                                          |
| -------- | ----------- | ---------------------------------- | ------------ | ------------------------------------------------------------------ |
| `window` | não         | número inteiro, ticks, no mínimo 1 | `30`         | O maior intervalo entre dois golpes que ainda conta como sequência |
| `steps`  | sim         | lista de passos                    |              | Um passo por golpe. Pelo menos um                                  |

Cada passo aceita estas chaves:

| Chave    | Obrigatório | Valor                      | Predefinição      | O que faz                                                             |
| -------- | ----------- | -------------------------- | ----------------- | --------------------------------------------------------------------- |
| `damage` | não         | número decimal, de 0 a 100 | `1.0`             | Multiplica o dano do golpe antes da armadura                          |
| `sweep`  | não         | objeto                     | o `sweep` do item | Substitui o `sweep` do item neste golpe, com as mesmas chaves de cima |

Só um golpe com força total avança um combo ou varre. Um golpe mais fraco reinicia o combo e não recebe nem o dano do passo nem uma varredura. O progresso fica guardado por jogador na memória e nunca é gravado. Sair do jogo, trocar de item ou deixar esgotar `window` reinicia-o. Uma varredura nunca fere o jogador, o alvo, aliados, espectadores nem suportes de armadura marcadores, e cada criatura sofre `damage` vezes o golpe depois do multiplicador do passo. Um golpe cujo dano base não supera o último dano do alvo é descartado pela resistência a dano antes de o multiplicador do passo ser aplicado, pelo que um passo não o pode aumentar; isto só importa com velocidade de ataque de 2 ou mais.

`fireSeconds` põe o alvo em chamas durante esse número de segundos em cada golpe do item que acerta, em segundos inteiros, `0` ou mais. `fireSkips` lista as criaturas que nunca põe em chamas, por id ou tipo (`"fireSkips": ["#skeleton"]` com um `finisher` em esqueletos), escritas como `finisher.targets`; sem `fireSeconds` não faz nada, e o registo avisa.

`finisher` desfere um segundo golpe no fim do mesmo tick, depois de o golpe do jogo ter acertado por completo, com o recuo, a varredura e o desgaste dele. Só age sobre um alvo que ainda esteja vivo nesse momento, e sobre um mob que a lista `targets` indica:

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

| Chave        | Obrigatório | Valor                                | Predefinição | O que faz                                                                                                                                                  |
| ------------ | ----------- | ------------------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sim         | lista de ids de entidade             |              | Os mobs que recebem o golpe de acabamento. Indica cada mob pelo id; as categorias `#monster`, `#creature`, `#ambient` e `#water_creature` também funcionam |
| `health`     | não         | float acima de 0                     | nenhum       | Primeiro define a vida do alvo com este valor                                                                                                              |
| `damage`     | não         | float acima de 0                     | nenhum       | Depois causa este dano, sem atacante                                                                                                                       |
| `damageType` | não         | nome de tipo de dano                 | `generic`    | O tipo de dano desse dano. Um nome sem namespace quer dizer `minecraft:`, por isso os tipos de dano próprios de um pacote também funcionam                 |
| `push`       | não         | `{ "horizontal": 0, "vertical": 0 }` | nenhum       | Um empurrão lateral aleatório de até `horizontal` para qualquer lado, e um empurrão para cima de até `vertical`, ambos de 0 a 100                          |

O golpe do jogador fica como está, por isso um abate pelo golpe de acabamento conta como do jogador: dá experiência e drops de abate de jogador, e uma entrada `damageTypes` dos [itens largados por mobs](04-crafting-loot-and-trade.md#itens-largados-por-mobs) vê o tipo de dano do acabamento. Um alvo que morra ou saia do mundo antes do fim do tick é ignorado.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` lista efeitos que são sorteados em cada golpe que acerta. Cada entrada sorteia o seu próprio `chance` uma vez por golpe. A poção vai para o alvo; com um `radius` acima de 0 vai também para cada criatura até esse número de blocos do alvo, nunca para o jogador, colegas de equipa, espectadores ou suportes de armadura marcadores. `extraDamage` é somado ao golpe no alvo e causado à parte a cada uma dessas criaturas, por isso o alvo nunca é atingido duas vezes. O dano de área não volta a disparar o item. `swept` dá também a poção a cada criatura que um `sweep` feriu.

| Chave         | Obrigatório | Valores                        | Predefinição | O que faz                                                                                             |
| ------------- | ----------- | ------------------------------ | ------------ | ----------------------------------------------------------------------------------------------------- |
| `potion`      | não         | id de poção                    | nenhum       | O efeito a aplicar. Deixa de fora para só dano; uma entrada sem `potion` nem `extraDamage` é ignorada |
| `duration`    | não         | número inteiro, de 1 para cima | `100`        | Quanto tempo dura o efeito                                                                            |
| `amplifier`   | não         | número inteiro, de 0 para cima | `0`          | O nível do efeito menos um                                                                            |
| `chance`      | não         | número decimal, de 0 a 1       | `1.0`        | Probabilidade por golpe que acerta                                                                    |
| `radius`      | não         | número decimal, de 0 a 16      | `0`          | `0` quer dizer só o alvo                                                                              |
| `extraDamage` | não         | número decimal, de 0 a 100     | `0`          | Somado ao golpe, e causado a cada criatura no raio                                                    |
| `swept`       | não         | `true` ou `false`              | `false`      | Aplica também a poção às criaturas que um `sweep` feriu                                               |
| `particles`   | não         | nome de partícula              | nenhum       | Partículas em cada criatura afetada, vistas por todos os clientes                                     |
| `sound`       | não         | id de som                      | nenhum       | Tocado uma vez no alvo                                                                                |

`unbreakable` remove a durabilidade do item, por isso nunca se desgasta e não mostra barra. `noBlockBreak` impede que um bloco se parta enquanto o item está na mão principal, em sobrevivência e criativo. Ambos funcionam nos itens RDPL e nos itens derivados.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funciona em itens `tool`. Segurar o uso carrega, e largar lança o jogador na direção em que está virado, em função do tempo que o manteve (até `maxTicks`); largar antes de `minTicks` não faz nada. Carregar abranda o andar, como puxar um arco. `landingSlam` funciona em qualquer item com chaves de arma: enquanto o item está na mão principal, conta-se o tempo no ar, e ao aterrar depois de pelo menos `minAirTicks` cada criatura dentro de `radius` blocos, exceto o jogador, colegas de equipa, espectadores e suportes de armadura marcadores, sofre `damage` vezes o tempo no ar sobre `fullAirTicks` (no máximo 1), recebe a poção, é empurrada e levantada. Um salto normal dura uns 12 ticks no ar, por isso mantém `minAirTicks` acima disso, a menos que cada salto deva bater. As duas chaves são independentes.

| Chave                      | Obrigatório | Valores                                 | Predefinição | O que faz                                                                             |
| -------------------------- | ----------- | --------------------------------------- | ------------ | ------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | não         | número inteiro, de 0 para cima          | `10`         | Ticks de manter antes de um largar lançar                                             |
| `chargeLeap.maxTicks`      | não         | número inteiro, de 1 para cima          | `40`         | Ticks de manter para o lançamento completo; abaixo de `minTicks` sobe para `minTicks` |
| `chargeLeap.upward`        | não         | número decimal, de 0 a 8                | `1.25`       | Velocidade para cima com carga completa                                               |
| `chargeLeap.forward`       | não         | número decimal, de 0 a 8                | `1.0`        | Velocidade para a frente com carga completa                                           |
| `chargeLeap.cooldown`      | não         | número inteiro de ticks, de 0 para cima | `0`          | Tempo de recarga do item depois de um lançamento                                      |
| `chargeLeap.onGround`      | não         | `true` ou `false`                       | `true`       | A carga começa e lança só enquanto estiver de pé no chão                              |
| `landingSlam.radius`       | não         | número decimal, de 0.5 a 32             | `6`          | Blocos à volta do jogador                                                             |
| `landingSlam.damage`       | não         | número decimal, de 0 a 1000             | `0`          | Dano com tempo completo no ar                                                         |
| `landingSlam.minAirTicks`  | não         | número inteiro, de 1 para cima          | `5`          | Tempo no ar necessário para um embate                                                 |
| `landingSlam.fullAirTicks` | não         | número inteiro, de 1 para cima          | `35`         | Tempo no ar para dano completo; abaixo de `minAirTicks` sobe para ele                 |
| `landingSlam.potion`       | não         | id de poção                             | nenhum       | Efeito dado a cada criatura atingida                                                  |
| `landingSlam.duration`     | não         | número inteiro de ticks, de 1 para cima | `100`        | Duração do efeito                                                                     |
| `landingSlam.amplifier`    | não         | número inteiro, de 0 para cima          | `0`          | O nível do efeito menos um                                                            |
| `landingSlam.knockback`    | não         | número decimal, de 0 a 16               | `0`          | Empurra para longe do jogador; a resistência a recuo reduz isso                       |
| `landingSlam.lift`         | não         | número decimal, de 0 a 4                | `0`          | Empurrão para cima em cada criatura                                                   |
| `landingSlam.particles`    | não         | nome de partícula                       | nenhum       | Partículas aos pés do jogador, vistas por todos os clientes                           |
| `landingSlam.sound`        | não         | id de som                               | nenhum       | Tocado uma vez aos pés do jogador                                                     |

Um `bow` é um arco próprio. Todas as chaves são opcionais, e um arco sem nenhuma delas é o arco vanilla.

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

| Chave        | Obrigatório | Valor                                   | Predefinição    | O que faz                                                                                                                                                   |
| ------------ | ----------- | --------------------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | não         | número inteiro, de 0 para cima          | `384`           | Disparos até partir. `0` nunca desgasta                                                                                                                     |
| `repair`     | não         | id de item, ou `#` e um nome de minério | nenhum          | O que o repara numa bigorna. Um nome de minério como `#gemRuby` aceita qualquer item com esse nome do dicionário de minérios                                |
| `damage`     | não         | número decimal, de 0 para cima          | `1.0`           | Multiplica o dano base da flecha. A Força soma por cima, como no vanilla                                                                                    |
| `velocity`   | não         | número decimal, de 0 para cima          | `1.0`           | Multiplica a velocidade da flecha. Uma flecha mais rápida também fere mais, como no vanilla                                                                 |
| `drawTime`   | não         | número decimal, de 0.05 para cima       | `1.0`           | Escala os 20 ticks que um puxão completo leva. `0.5` puxa em 10 ticks. A animação de puxar segue-o, por isso os valores `pull` do modelo continuam de 0 a 1 |
| `inaccuracy` | não         | número decimal, de 0 para cima          | `1.0`           | Quanto as flechas se desviam. `0` voa em linha reta                                                                                                         |
| `ammo`       | não         | lista de ids de itens                   | qualquer flecha | Só estes itens carregam o arco. Um que não seja um item de flecha dispara uma flecha simples, e é apanhado como flecha simples                              |

As chaves de arco num item de outro tipo são registadas e ignoradas. O modelo é teu: dá-lhe as substituições habituais `pull` e `pulling`, como o modelo do arco vanilla.

### Itens derivados

*itens*

`<namespace>/items/*.json`

Um item derivado é um item próprio que funciona com base no comportamento de outro item. Indicas a base com `item`, tal como uma variante de entidade indica a sua `entity`, e o ficheiro recebe uma cópia da classe e dos campos desse item com o seu próprio nome de registo. O item base fica inalterado. A partir daí, alteras as estatísticas de componentes do item com `components`, os seus campos com `set`, fazes os métodos devolverem valores fixos com `returns` e inseres o item na coleção de um mod com `addTo`. Funciona apenas com itens: um item de bloco como base é registado no log e deixado de fora, e não existem blocos derivados. O item obtém o seu modelo de `assets/<ns>/models/item/<name>.json`, como qualquer outro item.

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

| Chave         | Obrigatório | Valor                                            | Predefinição | O que faz                                                                                                                                        |
| ------------- | ----------- | ------------------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sim         | `<mod>:<item>`                                   |              | O item a copiar. Tem de estar registado quando o item derivado carrega, por isso usa `requires` para uma mod que o fornece                       |
| `components`  | não         | objeto de nome de componente para valor          | nenhum       | Altera as estatísticas de componentes do item. Ver `components` abaixo                                                                           |
| `set`         | não         | objeto de caminho de campo com pontos para valor | nenhum       | Escreve os campos reais da cópia. Ver `set` abaixo                                                                                               |
| `returns`     | não         | objeto de nome de método para constante          | nenhum       | Faz os métodos da cópia devolverem uma constante. Ver `returns` abaixo                                                                           |
| `calls`       | não         | objeto de nome de método para script             | nenhum       | Executa um script quando um método é chamado. Ver `calls` abaixo                                                                                 |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`               | nenhum       | Acrescenta o novo item a uma coleção estática de outra classe. Ver `addTo` abaixo                                                                |
| `name`        | não         | texto                                            | nenhum       | O nome apresentado, definido como o componente `minecraft:item_name` do item. Uma entrada `returns` para `getName` tem prioridade, e o log avisa |
| `creativeTab` | não         | nome do separador                                | nenhum       | O separador em que aparece                                                                                                                       |
| `requires`    | não         | lista de ids de mods                             | nenhum       | Deixa o item de fora quando uma mod listada não está carregada                                                                                   |
| `inherits`    | não         | o ficheiro do item pai                           | nenhum       | Recebe as chaves do pai. Um `components`, `set` ou `returns` do filho substitui por inteiro o do pai, não é fundido                              |

Estas chaves mantêm o seu significado habitual num item derivado: `curioSlot` (e `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` e `needs`. Um item derivado com `cooldown`, `firework`, `runs`, `script`, `scriptFile` ou `needs` executa-as num clique direito, no ar ou sobre um bloco, depois do uso próprio do item base, e um script que devolva `"cancel"` salta a recarga.

Estas chaves não fazem nada num item derivado, porque pertencem a uma classe de item RDPL que a cópia não tem. Cada uma presente é registada no log uma vez e ignorada: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` e `holds`. O seu efeito, quando existe, já está no item base, ou escreve-o com `components`, `set` e `returns`.

#### Dar nome a campos e métodos

Os campos e métodos escrevem-se com os seus nomes vanilla: `tier`, `isFoil`, `getEnchantmentValue`. O nome é procurado primeiro na classe do item base, depois em cada superclasse acima dela, e usa-se a primeira correspondência. Num método, os métodos por omissão das interfaces são procurados por último.

Um método que existe com várias listas de parâmetros tem de ser indicado com os tipos dos parâmetros entre parênteses, usando nomes simples de classes e sem espaços: `getName(ItemStack)`, ou `name(type,type)` para dois parâmetros. Basta um nome simples quando só um método o tem. Se o nome for ambíguo, o log lista as opções. Um nome que não corresponde a nada é registado no log e essa entrada é ignorada.

Estes nomes antigos são aceites como alias, para que um pacote escrito para outra versão continue a ler-se:

| Onde      | Alias                   | Lê-se como                            |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`, dentro de um tier |
| `set`     | `maxUses`               | `uses`, dentro de um tier             |
| `set`     | `efficiency`            | `speed`, dentro de um tier            |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

A maioria das estatísticas de um item 1.21.1 não são campos, mas componentes de dados: quanto dano suporta, a sua raridade, se brilha, se encanta, o que uma ferramenta minera. `components` é um objeto de nome de componente para valor. Cada valor é lido pelo codec desse componente, por isso escreve-se exatamente como o componente é escrito num comando `/give` ou num item de datapack, em JSON. `"minecraft:max_damage": 2000` define a durabilidade de uma ferramenta, e `"minecraft:tool": { ... }` escreve um componente de ferramenta completo com as suas regras. Os nomes são os nomes registados dos componentes, incluindo os de uma mod.

Os componentes começam com os do item base, e cada entrada aqui substitui um. Um valor `null` remove esse componente da cópia, por exemplo `"minecraft:tool": null` para fazer uma picareta que não escava mais depressa do que a mão nua. Um nome que não é um componente com codec, ou um valor que o codec recusa, é registado no log com a mensagem do próprio codec, e essa entrada é deixada de fora. As outras entradas continuam a aplicar-se.

As estatísticas de ferramenta e de armadura são lidas para componentes quando o item é construído, por isso alterar o objeto `tier` não as muda. Escreve `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` e semelhantes em `components`, em vez disso.

#### `set`

`set` serve apenas para campos reais: um objeto de caminhos de campos com pontos para valores. `"tier": ...` escreve o campo `tier` na cópia. `"tier.enchantmentValue": 30` entra no objeto que `tier` guarda e escreve lá. Os campos estáticos nunca são escritos, porque todos os itens partilhariam a alteração. Tudo o que é um componente vai em `components`, não aqui.

| Valor JSON          | Tipo do campo                                         | Notas                                                                                                    |
| ------------------- | ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| número              | `int`, `long`, `short`, `byte`, `float`, `double`     | Apenas números inteiros para os tipos inteiros, e o valor tem de caber no tipo                           |
| `true`, `false`     | `boolean`                                             |                                                                                                          |
| texto               | `String`, `char`                                      | Um `char` aceita um texto de um só carácter                                                              |
| texto               | um enum                                               | Um nome de constante, em maiúsculas ou minúsculas                                                        |
| texto               | um tier                                               | Um nome de tier vanilla sem dois pontos: `wood`, `stone`, `iron`, `gold`, `diamond` ou `netherite`       |
| texto               | `ResourceLocation`                                    | `mod:name`                                                                                               |
| texto               | `Component`                                           | Texto simples, mostrado tal como está escrito                                                            |
| texto               | `ItemStack`                                           | Um stack escrito como os ficheiros de pacote o escrevem noutros sítios. Não pode ficar vazio             |
| texto               | uma entrada de registo como `Item`, `Block`, `Potion` | O nome de registo. Tem de estar registado. Os campos `Holder<T>` e `Supplier<T>` destes também funcionam |
| lista               | um array, ou uma `List`, `Set` ou `Collection`        | Cada elemento segue esta tabela. Um campo de coleção é substituído por inteiro, nunca acrescentado       |
| objeto              | qualquer outro objeto                                 | Um objeto aninhado, ver abaixo                                                                           |
| texto `<ns>:<item>` | qualquer outro objeto                                 | Reutiliza o objeto que esse item derivado construiu no mesmo caminho, ver abaixo                         |
| texto `#<ns>:<tag>` | um campo `TagKey`                                     | Uma tag do registo do campo, como `#c:ingots/iron` para uma tag de itens                                 |

Os registos que um texto pode nomear são itens, blocos, fluidos, tipos de entidade, efeitos de mob, poções, sons, atributos, materiais de armadura, instrumentos, tipos de partículas e encantamentos. Um encantamento é procurado depois de o mundo estar a correr.

**Objetos aninhados.** Um objeto JSON em `set` tem as mesmas três chaves do ficheiro: `set`, `returns` e `addTo`. Altera uma cópia do objeto que o campo guarda, por isso o item base e tudo o que partilhe esse objeto mantêm o original. É cópia na escrita: só são copiados os objetos ao longo de um caminho que escreves, e cada outro campo continua a apontar para o mesmo objeto que a base.

Um tier é copiado como um novo tier, com o ingrediente de reparação mantido. Os seus campos são `uses`, `speed`, `attackDamageBonus` e `enchantmentValue`. Um campo tier também aceita um nome de tier simples, por isso `"tier": "netherite"` o define sem copiar nenhum. Escreve um tier como objeto só quando quiseres números novos. Qualquer outro enum como objeto aninhado é recusado, tal como um objeto de um pacote `java.`. Arrays e coleções não são percorridos: um caminho não pode passar por eles, e um campo de coleção é substituído por inteiro a partir de um array JSON.

Um record não é copiado como objeto, mas um caminho com pontos pode passar por ele: o record é reconstruído com o novo valor e volta a ser colocado. `"set": { "someRecord.size": 3 }` faz isso. Um nome que não é um dos campos do record é registado no log.

Um texto `"<ns>:<item>"` no lugar de um objeto reutiliza o objeto desse item derivado no mesmo caminho. Dois itens derivados podem assim partilhar um tier, e o que é nomeado é construído primeiro.

#### `returns`

`returns` é um objeto de nome de método para a constante que o método passa a devolver. A cópia substitui o método e devolve esse valor. Números, booleanos e textos escrevem-se diretamente. Um `Component` recebe texto simples, um enum recebe o nome da constante, e um stack de itens ou uma entrada de registo recebe o seu nome como texto; estes são procurados depois de todos os itens se terem registado, por isso podem nomear um item que carrega mais tarde. Um nome que ainda não esteja registado no fim é registado no log e o comportamento base mantém-se.

Um método é recusado, e a entrada deixada de fora, quando é estático, final, private, package-private fora do pacote da base, ou não tem valor de retorno. Uma constante do tipo errado também é recusada. Um objeto aninhado em `returns` só funciona com métodos sem argumentos: é uma cópia do que o método devolve, corrigida como um objeto `set` aninhado, e a cópia é o que o método devolve.

#### `calls`

`calls` executa um script quando o jogo chama um método, em vez de devolver uma constante. As chaves nomeiam métodos como em `returns`, com os tipos dos parâmetros quando o nome é sobrecarregado. Cada valor é um script escrito como qualquer outro script do RDPL: `script` para código em linha ou `scriptFile` para um ficheiro em `scripts/`.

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

| Nome   | O que o script recebe                                                                                                               |
| ------ | ----------------------------------------------------------------------------------------------------------------------------------- |
| `self` | O próprio item                                                                                                                      |
| `args` | Um array JavaScript com os argumentos do método, por ordem                                                                          |
| `rdpl` | A API de scripts. O seu mundo é o mundo entre os argumentos, se existir, senão a Superfície, e o seu jogador é o jogador entre eles |

O valor com que o script termina passa a ser o resultado do método, convertido para o tipo de retorno: um número para um tipo numérico, `true` ou `false` para um booleano, um objeto da classe certa, ou um texto para uma pilha de itens, um enum ou uma entrada de registo, da forma como `returns` os lê. Um script que termina sem valor (`undefined`), que falha, ou que devolve um valor do tipo errado deixa o método base correr, e o log diz isso uma vez por método. Um método sem valor de retorno é permitido aqui: o script corre no seu lugar, e o método base só corre se o script falhar.

O script corre apenas no servidor lógico. Quando um método é chamado num cliente, o método base corre. Um método é recusado, e a entrada deixada de fora, quando é estático, final, private ou package-private fora do pacote da base. Quando um método é nomeado em `returns` e em `calls`, `calls` tem prioridade, e o log diz isso.

#### `addTo`

`addTo` é `<fully.qualified.Class>.<member>`. O membro é um campo estático `Collection`, ou um getter estático sem argumentos escrito com os parênteses vazios, como `com.example.Registry.items()`. Quando tudo estiver registado, o novo item é acrescentado a essa coleção se ainda não estiver nela, e só se o tipo de elemento da coleção aceitar o item. Usa-o para uma mod que mantém a sua própria lista de itens, para que a cópia seja tratada como o original. Dentro de um objeto `set` aninhado, a mesma chave acrescenta esse objeto, como um tier, a uma coleção.

#### O que uma cópia não recebe

Uma cópia é um objeto separado com os campos da base copiados, por isso o seguinte não se transmite:

- Verificações de identidade como `== Items.IRON_PICKAXE`, e comparações de `getClass`. Código que testa o item base não reconhece a cópia.
- Registos associados ao item base: o seu modelo, o seu color handler, as suas tags, as suas entradas JEI e as suas receitas. Dá à cópia os seus próprios.
- Efeitos secundários do construtor, como um registo feito pelo construtor da base.
- Campos que não são nomeados em `set`. Os mutáveis continuam partilhados com a base, por isso uma lista ou um mapa num é a mesma lista ou mapa no outro.

#### Ordem e requires

Um item derivado cuja base é outro item derivado, ou que reutiliza o objeto de outro, é construído depois dele. Se os itens derivados dependem uns dos outros num ciclo, todos são registados no log e deixados de fora. Um item derivado cujo `requires` não se cumpre é saltado, por isso uma base de outra mod precisa do mesmo `requires`. Um nome de item já registado é saltado.

Três coisas deixam o item inteiro de fora: falta a base, a base é um item de bloco, ou a classe base é final.

#### Exemplo: uma cabeça de broca própria

A Immersive Engineering guarda os números de cada cabeça de broca num único objeto, `perms`, que pertence ao item da cabeça. Um item derivado copia esse objeto antes de lhe escrever, por isso uma cabeça própria não precisa de código nem de script. Copia a cabeça de aço da IE e define os números que quiseres. A broca aceita qualquer item que seja uma cabeça de broca, por isso a nova cabeça entra numa broca como as cabeças da própria IE.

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

O pacote precisa de dois ficheiros de textura além do ficheiro do item. Ambos recolorem uma textura da IE, por isso o pacote não traz nenhum PNG.

`assets/mypack/textures/item/drillhead_tungsten.png.json` é o ícone da cabeça. O item obtém o seu modelo desta textura, como qualquer item do pacote.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` é a textura que a broca desenha na sua cabeça.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

O que faz cada entrada:

| Entrada                | O que muda                                                                                                         |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `perms.drillSize`      | A largura e a altura da área que a broca escava, em blocos                                                         |
| `perms.drillDepth`     | Quantos blocos de profundidade escava                                                                              |
| `perms.drillSpeed`     | Velocidade de mineração                                                                                            |
| `perms.drillAttack`    | Dano de ataque                                                                                                     |
| `perms.maxDamage`      | Quanto desgaste a cabeça aguenta antes de se partir                                                                |
| `perms.texture`        | A textura que a broca desenha para esta cabeça: um `mod:caminho` dentro de `textures/`, sem a pasta e sem o `.png` |
| `perms.repairMaterial` | Os itens que reparam a cabeça. Uma string que começa por `#` é uma tag de itens                                    |
| `perms.drillLevel`     | O nível de mineração, um nome de tier vanilla: `wood`, `stone`, `iron`, `gold`, `diamond` ou `netherite`           |

`perms` é um campo do item da cabeça, por isso `set` entra nele e copia-o primeiro. A cabeça de aço da IE mantém os seus próprios números.

A descrição do item mostra 5x5x2, Netherite, velocidade 14, ataque 9 e durabilidade 20000, e a broca desenha a nova textura. Para mudar o próprio nível, escreve só o nome do tier. Um objeto em `perms.drillLevel` cria uma cópia do tier com os teus números, e a descrição continua a mostrar o nome do tier de origem, como Diamond.

Dá-te a cabeça e uma broca que a segure:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

Uma cópia não recebe nenhuma das receitas da cabeça de aço da IE, por isso dá à nova cabeça uma receita própria.

#### Blocos derivados

`<namespace>/blocks/*.json`

Um bloco derivado é um bloco próprio que funciona com base no comportamento de outro bloco. Funciona como um item derivado, com `block` em vez de `item`: o ficheiro recebe uma cópia da classe e dos campos do bloco base com o seu próprio nome de registo, e o bloco base fica inalterado. Um ficheiro em `blocks/` com uma chave `block` é lido como bloco derivado. A cópia tem os seus próprios estados de bloco, com as mesmas propriedades e o mesmo estado por omissão do base, e o seu próprio nome de tabela de saque, a não ser que o base indique um, além do blockstate gerado, do modelo do item e da tabela de saque, para que o bloco se desenhe como o base e largue a si próprio.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Chave         | Obrigatório | Valor                                            | Predefinição | O que faz                                                                                                                                                                                  |
| ------------- | ----------- | ------------------------------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`       | sim         | `<mod>:<block>`                                  |              | O bloco a copiar. Tem de estar registado quando o bloco derivado carrega, por isso usa `requires` para uma mod que o fornece                                                               |
| `set`         | não         | objeto de caminho de campo com pontos para valor | nenhum       | Escreve campos da cópia, como `set` num item derivado. É aplicado antes de os estados do bloco serem construídos                                                                           |
| `returns`     | não         | objeto de nome de método para constante          | nenhum       | Faz os métodos da cópia devolverem uma constante, como `returns` num item derivado                                                                                                         |
| `calls`       | não         | objeto de nome de método para script             | nenhum       | Executa um script quando o jogo chama um método da cópia, como `calls` num item derivado, por exemplo `useWithoutItem`. Um script que não devolve nada deixa o comportamento base a correr |
| `name`        | não         | texto                                            | nenhum       | O nome apresentado do bloco e do seu item. Uma entrada `getName` em `returns` tem prioridade para o bloco                                                                                  |
| `creativeTab` | não         | nome do separador                                | nenhum       | O separador criativo que lista o item do bloco                                                                                                                                             |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`               | nenhum       | Acrescenta o novo bloco a uma coleção estática de outra classe, como `addTo` num item derivado                                                                                             |
| `requires`    | não         | lista de ids de mods                             | nenhum       | Exclui o bloco quando um mod listado não está carregado                                                                                                                                    |
| `inherits`    | não         | o ficheiro do bloco pai                          | nenhum       | Recebe as chaves do pai. Um `set` do filho substitui por inteiro o do pai, não é fundido                                                                                                   |

Os nomes de campos e métodos, os objetos aninhados e as regras do que uma cópia não recebe são os de um item derivado acima. Um nome de bloco já registado é saltado. Nas linhas do log abaixo, as que dizem `Derived item {}` passam a dizer `Derived block {}` quando se trata de um bloco derivado.

Uma cópia de um bloco `container` ou detetor do pacote comporta-se como a sua base, mas as ligações de contentor não são transferidas: ficam com a base. Uma cópia de detetor dispara o nome de detetor da base. O log avisa sobre as duas situações.

#### Mensagens do log

`{}` representa um nome ou valor que o log preenche.

| Mensagem                                                                                                                  | O que significa                                                                           |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` em falta ou não é um nome de item                                                  |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` ou `components` não é um objeto                                 |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Uma chave da lista acima está num item derivado                                           |
| `An item named {} is already registered, skipping the pack definition`                                                    | O nome de registo já está ocupado                                                         |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | O item base não existe, acrescenta `requires` para a sua mod                              |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | A base é um item de bloco                                                                 |
| `A block named {} is already registered, skipping the pack definition`                                                    | O nome de registo de um bloco derivado já está ocupado                                    |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | O nome de registo do item do bloco já está ocupado, por isso o bloco não tem item próprio |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | O bloco base não tem item de bloco para copiar, por isso o bloco derivado não tem nenhum  |
| `Derived block {} could not make its item, leaving it out`                                                                | Um erro impediu o item do bloco, a stack trace segue-se                                   |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | Não foi possível ler o ficheiro blockstate do bloco base                                  |
| `Registered {} derived block(s) from packs`                                                                               | A linha de resumo, com o número de blocos derivados feitos                                |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | A classe base é final                                                                     |
| `Could not make a class for derived item {}`                                                                              | A classe da cópia não foi definida, segue o stack trace                                   |
| `Derived item {} could not be made, leaving it out`                                                                       | Outro erro parou o item, segue o stack trace                                              |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Um ciclo através de bases ou objetos reutilizados, cada item do ciclo é deixado de fora   |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` e uma entrada `getName` em `returns` estão ambos definidos                         |
| `Derived item {} could not take its components, the base components stay: {}`                                             | Aplicar os `components` do item falhou, a causa segue                                     |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | Um nome em `components` não é um componente registado, ou o componente não tem codec      |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | O codec do componente recusou o valor, a sua mensagem segue                               |
| `{} has no field named {}`                                                                                                | Um caminho em `set` não nomeia nenhum campo                                               |
| `{} has no method named {}`                                                                                               | Um nome em `returns` ou `calls` não corresponde a nenhum método                           |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Um método sobrecarregado precisa de `name(type,type)`                                     |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Duas chaves de `returns` nomeiam o mesmo método                                           |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | O método é recusado: é estático, final, private, package-private, ou não devolve nada     |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | A constante é do tipo errado para o método                                                |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Um stack ou uma entrada de registo em `returns` nomeia algo que nunca foi registado       |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Um objeto aninhado num método com parâmetros                                              |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Não há objeto de origem para copiar                                                       |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | O método devolveu null na base                                                            |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | O método é recusado: é estático, final, private ou package-private                        |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | O valor de `calls` não é um objeto com um `script` ou `scriptFile`                        |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Um método está nomeado em `returns` e em `calls`, e só o script corre                     |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Duas chaves de `calls` nomeiam o mesmo método                                             |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | O script não compilou ou lançou um erro, registado uma vez por método                     |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | O valor não se converte para o tipo de retorno do método, registado uma vez por método    |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Chamar o método na base falhou                                                            |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Escrever um campo falhou, a causa segue                                                   |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Um caminho passa por um campo que é null                                                  |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | O caminho acaba num campo estático                                                        |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Um objeto aninhado num campo que é null                                                   |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | O valor não cabe no tipo do campo, ver a tabela de valores                                |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Um objeto reutilizado não existe nesse caminho                                            |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Um caminho ou objeto aninhado entra num array ou coleção                                  |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Um enum, um record como objeto aninhado, ou um objeto `java.`, como objeto aninhado       |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | Um caminho através de um record nomeia um campo que o record não tem                      |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | Um caminho entra num campo de record que não guarda um record                             |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Um objeto aninhado tem uma chave que não é `set`, `returns` nem `addTo`                   |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Um `set` ou `returns` aninhado não é um objeto                                            |
| `Could not make a material named {} for derived item {}`                                                                  | A cópia do tier falhou                                                                    |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` não tem classe e membro                                                           |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | O membro não foi encontrado                                                               |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | O membro não é uma coleção                                                                |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | O tipo de elemento da coleção não aceita o item                                           |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` falhou, por exemplo a classe não existe                                           |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Um texto `#` num campo de tag nomeia uma tag que o registo não consegue construir         |
| `Registered {} derived item(s) from packs`                                                                                | A linha de resumo, com o número de itens feitos                                           |

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](02-how-packs-work.md) · [Seguinte →](03-blocks-and-items-2.md)
