[Índice](../../HOWTO.md#português-portugal) · [← Anterior](02-how-packs-work.md) · [Seguinte →](03-blocks-and-items-2.md)

# Blocos e itens

## Blocos

*blocos e itens*

`<namespace>/blocks/*.json`

O caminho do ficheiro é o nome de registo do bloco, por isso `mypack/blocks/ruby_ore.json` regista `mypack:ruby_ore`. As chaves dentro de `variants` dão nome aos valores de metadados desse bloco; não são blocos por si.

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

| Tipo         | O que obténs                                                                                                                                                                                                                                                         |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Um bloco simples. Usado quando `type` não existe                                                                                                                                                                                                                     |
| `ore`        | Larga algo diferente de si próprio, com fortuna e toque de seda                                                                                                                                                                                                      |
| `falling`    | Cai como a areia ou o cascalho                                                                                                                                                                                                                                       |
| `slab`       | Inferior, superior e dupla, e duas delas juntam-se na mão                                                                                                                                                                                                            |
| `stairs`     | Cantos e inclinações tratados por ti                                                                                                                                                                                                                                 |
| `fence`      | Liga-se aos vizinhos e às cercas de outros mods                                                                                                                                                                                                                      |
| `pane`       | Liga-se como os painéis de vidro                                                                                                                                                                                                                                     |
| `wall`       | Liga-se como os muros de pedregulho, com a forma de poste                                                                                                                                                                                                            |
| `door`       | Com dois blocos de altura, abre-se à mão e responde à redstone. Usa uma só variante, já que o resto dos metadados guarda a dobradiça, a orientação e se está aberta                                                                                                  |
| `trapdoor`   | Uma aba articulada na parte de cima ou de baixo de um bloco, aberta à mão ou por redstone. Uma só variante; os metadados guardam a orientação, a metade e se está aberto                                                                                             |
| `fence_gate` | Um portão numa linha de cerca, aberto à mão ou por redstone, e rebaixado onde encontra um muro. Uma só variante                                                                                                                                                      |
| `banner`     | Um estandarte num poste ou contra uma parede, dezasseis rotações em pé, com um desenho teu. Regista um segundo bloco chamado `<name>_wall` para o pendurado                                                                                                          |
| `ladder`     | Pode ser escalada, colocada contra uma parede                                                                                                                                                                                                                        |
| `torch`      | Colocação na parede e no chão, com uma partícula                                                                                                                                                                                                                     |
| `portway`    | Adiciona-se à lista de paragens de quem a usa e abre um menu para viajar até qualquer uma delas, mesmo entre dimensões. A sua entidade de bloco guarda apenas um nome                                                                                                |
| `bell`       | Um sino como o que as aldeias têm a partir da 1.14: toca quando é usado de lado, por redstone ou quando um projétil o atinge, baloiça na sua estrutura e faz brilhar os invasores próximos. Uma só variante; os metadados guardam a orientação e como está pendurado |
| `log`        | Roda para a face contra a qual o colocas e é registado como `logWood` no dicionário de minérios, para que o abate de árvores e o Blast Plaster o tratem como tronco                                                                                                  |
| `pillar`     | Roda para a face contra a qual o colocas, como `log`, mas não é registado no dicionário de minérios, por isso o abate de árvores e o Blast Plaster ignoram-no                                                                                                        |
| `carpet`     | Uma camada fina com um dezasseis avos de bloco de altura, como a carpete do vanilla. Não pode ser colocado sobre o ar, e parte-se e larga o item quando o bloco de baixo desaparece                                                                                  |
| `leaves`     | Decai, pode ser cortada com tesouras, tinge-se e larga um rebento, e é registada como `treeLeaves` no dicionário de minérios                                                                                                                                         |
| `sapling`    | Cresce até se tornar uma árvore ou uma das tuas estruturas                                                                                                                                                                                                           |
| `crop`       | Cresce por fases, larga uma semente e um item de colheita; com `tall`, vários blocos de altura                                                                                                                                                                       |
| `flower`     | Uma planta de um bloco assente em solo; com `tall`, vários blocos de altura, posta inteira                                                                                                                                                                           |
| `cane`       | Cresce para cima numa coluna, como os canaviais ou o cato                                                                                                                                                                                                            |
| `vine`       | Trepa e pende dos lados dos blocos                                                                                                                                                                                                                                   |
| `portal`     | Envia tudo o que entra para outra dimensão                                                                                                                                                                                                                           |
| `container`  | Guarda um inventário que um jogador pode abrir, de qualquer tamanho, e pode preencher-se a si próprio a partir de uma tabela de saque na primeira vez que é aberto. Desenha-se como um bloco normal ou como um baú, conforme o pacote pedir                          |

### Chaves de ficheiro

*blocos*

| Chave                        | Obrigatório                                | Valor                                                          | Predefinição                                                                                                  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | ------------------------------------------ | -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | sim, exceto se `compressable` indicar `of` | objeto de nome de variante para variante                       |                                                                                                               | Uma entrada por valor de metadados. A chave dá nome a esse valor no blockstate, no caminho do modelo e na chave de idioma. O nome de registo vem do caminho do próprio ficheiro                                                                                                                                                                                                                                                                                                                                           |
| `type`                       | não                                        | um dos tipos acima                                             | `basic`                                                                                                       | Que forma assume o bloco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `material`                   | não                                        | um dos [materiais de bloco](11-reference.md#listas-de-valores) | `rock`; `banner`: `wood`                                                                                      | Comportamento de mineração, pistões, fogo e líquidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `soundType`                  | não                                        | um dos [tipos de som](11-reference.md#listas-de-valores)       | `stone`; `wood` para um `log`, `plant` para `leaves` e um `crop`, o do `modelBlock` para `stairs` e um `wall` | Passos, quebra e colocação                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `mapColor`                   | não                                        | uma das [cores de mapa](11-reference.md#listas-de-valores)     | do material                                                                                                   | Como aparece num mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `harvestTool`                | não                                        | `pickaxe`, `axe`, `shovel`                                     | `pickaxe`                                                                                                     | Que ferramenta o colhe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `harvestToolLevel`           | não                                        | inteiro, 0 ou mais                                             | `0`                                                                                                           | 0 madeira, 1 pedra, 2 ferro, 3 diamante, e mais alto para ferramentas de um material com `harvestLevel` mais alto                                                                                                                                                                                                                                                                                                                                                                                                         |
| `silkHarvest`                | não                                        | booleano                                                       | `true`                                                                                                        | `true`: o toque de seda devolve o próprio bloco. `false`: não o devolve                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `opensWith`                  | não                                        | id de item                                                     | nenhum                                                                                                        | Faz do bloco um cofre: partir o bloco larga o próprio bloco, e clicar com o botão direito com o item indicado consome um, toca o som de quebra do bloco, paga a lista `drops` da variante e remove o bloco. Qualquer outro clique mostra na barra de ação a linha `tile.<pack>:<block>.<variant>.locked` dos ficheiros de idioma                                                                                                                                                                                          |
| `openSound`                  | não                                        | nome de som                                                    | o som de quebra                                                                                               | O que um cofre toca ao ser aberto em vez do seu som de quebra                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `expDrop`                    | não                                        | objeto com `min` e `max`                                       | nenhum                                                                                                        | Experiência largada quando é partido sem toque de seda                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `creativeTab`                | não                                        | nome de separador                                              | nenhum                                                                                                        | O separador em que aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `renderLayer`                | não                                        | `solid`, `cutout`, `cutout_mipped`, `translucent`              | adequado ao tipo                                                                                              | Como é desenhado. Por predefinição, `cutout_mipped` para `pane` e para `leaves`, `cutout` para `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` e `bell`, `translucent` para `portal` e `solid` nos restantes (ou `cutout` quando `opaque` é false). Aplica-se também a um modelo que forneça por si; um valor definido por si prevalece                                                                                                                                                        |
| `opaque`                     | não                                        | booleano                                                       | `true`                                                                                                        | `true`: bloqueia por completo a visão e a luz. `false`: a visão e a luz passam por ele; a predefinição é `false` para `sapling`, `flower`, `crop`, `cane` e `vine`                                                                                                                                                                                                                                                                                                                                                        |
| `fullCube`                   | não                                        | booleano                                                       | igual a `opaque`                                                                                              | `true`: preenche todo o seu espaço. `false`: não o preenche                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `lightOpacity`               | não                                        | 0 a 255                                                        | `255` quando opaco, senão `0`                                                                                 | Quanta luz absorve                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `slipperiness`               | não                                        | número decimal                                                 | `0.6`                                                                                                         | O gelo é `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `flammability`               | não                                        | número inteiro                                                 | `0`                                                                                                           | Com que facilidade o fogo o consome                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fireSpread`                 | não                                        | número inteiro                                                 | `0`                                                                                                           | Com que facilidade o fogo se espalha a partir dele                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `enchantPower`               | não                                        | número, 0 a 15                                                 | `0`                                                                                                           | Quanta potência este bloco soma à mesa de encantamentos quando está no anel à volta da mesa, como fazem as estantes. Uma estante vale `1`; a mesa lê no máximo 15 de potência no total                                                                                                                                                                                                                                                                                                                                    |
| `explosionResistanceDivisor` | não                                        | número decimal                                                 | `1.0`                                                                                                         | Divide o `resistance` de cada variante contra explosões                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `modelBlock`                 | não                                        | nome de bloco                                                  | `minecraft:stone`                                                                                             | Bloco cujo modelo é emprestado quando o teu não tem nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `modelMeta`                  | não                                        | número inteiro                                                 | `0`                                                                                                           | Que variante desse modelo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `itemModel`                  | não                                        | `state`, `item`                                                | `state`                                                                                                       | `state` segue o blockstate, `item` procura o seu próprio ficheiro                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `tint`                       | não                                        | `biome`, `none`, ou uma cor hexadecimal                        | nenhum                                                                                                        | Precisa de um `tintindex` no modelo para aparecer                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `plantTypes`                 | não                                        | lista de [tipos de planta](11-reference.md#listas-de-valores)  | nenhum                                                                                                        | O que pode ser plantado nele                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `behavesAs`                  | não                                        | lista de `till`, `path`, `bush`, `animals`                     | nenhum                                                                                                        | Comportamentos vanilla a adotar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `blocksSpawns`               | não                                        | objeto com `radius`, `mobs`, `entities`                        | nenhum                                                                                                        | Os spawns naturais de mobs dentro de `radius` deste bloco são interrompidos. Ver [Escudos contra spawn e meteorologia](#escudos-contra-spawn-e-meteorologia)                                                                                                                                                                                                                                                                                                                                                              |
| `blocksWeather`              | não                                        | objeto com `radius`                                            | nenhum                                                                                                        | A chuva e a neve param nas colunas dentro de `radius` deste bloco. Ver [Escudos contra spawn e meteorologia](#escudos-contra-spawn-e-meteorologia)                                                                                                                                                                                                                                                                                                                                                                        |
| `bounds`                     | não                                        | lista de seis números, de 0 a 1                                | bloco inteiro                                                                                                 | O contorno em que miras, como `[x1, y1, z1, x2, y2, z2]`, e também a caixa de colisão, a menos que `collision` defina a sua própria                                                                                                                                                                                                                                                                                                                                                                                       |
| `collision`                  | não                                        | `false`, ou uma lista de seis números, de 0 a 1                | o próprio do bloco                                                                                            | Aquilo em que as entidades batem e onde pisam, como `[x1, y1, z1, x2, y2, z2]`. `false`: atravessam-no sem obstáculo. Uma caixa ou valor inválido é registado e ignorado                                                                                                                                                                                                                                                                                                                                                  |
| `speedFactor`                | não                                        | número, 0 ou mais                                              | `1`                                                                                                           | Em cada tick que uma entidade passa no bloco, a sua velocidade é multiplicada por este valor. Abaixo de `1` abranda, acima de `1` acelera                                                                                                                                                                                                                                                                                                                                                                                 |
| `jumpFactor`                 | não                                        | número, 0 ou mais                                              | `1`                                                                                                           | Multiplica o salto de um mob ou jogador que salta a partir do bloco. `0` impede o salto. Slimes e cavalos montados ignoram-no                                                                                                                                                                                                                                                                                                                                                                                             |
| `requires`                   | não                                        | lista de ids de mods ou namespaces de pacotes                  | nenhum                                                                                                        | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `particle`                   | só em tochas                               | `none`, `flame`, `colored`                                     | `flame`                                                                                                       | A partícula por cima de uma tocha; para partículas em qualquer bloco, ver `particles`                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `particleColor`              | só em tochas                               | cor hexadecimal                                                | `FFFFFF`                                                                                                      | Usada quando `particle` é `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `smoke`                      | só em tochas                               | booleano                                                       | `true`                                                                                                        | `true`: deita fumo. `false`: não deita                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `contactDamage`              | não                                        | objeto                                                         | nenhum                                                                                                        | Fere o que está em pé sobre o bloco. Ver [Dano por contacto e partículas](#dano-por-contacto-e-partículas)                                                                                                                                                                                                                                                                                                                                                                                                                |
| `particles`                  | não                                        | lista de objetos                                               | nenhum                                                                                                        | Partículas que o bloco liberta por si, de qualquer tipo. Ver [Dano por contacto e partículas](#dano-por-contacto-e-partículas)                                                                                                                                                                                                                                                                                                                                                                                            |
| `randomTick`                 | não                                        | objeto                                                         | nenhum                                                                                                        | O bloco transforma-se noutro bloco no seu próprio tick aleatório. `becomes` é o estado de bloco em que se transforma (obrigatório), `chance` é a probabilidade por tick aleatório (`0` a `1`, predefinição `1`) e `sound` é um som tocado no bloco quando muda (predefinição nenhum). O `randomTickSpeed` do mundo tem de estar acima de 0. Aplica-se a blocos simples e aos tipos baseados neles, não a plantas, fluidos nem outros tipos com tick próprio. Um bloco com `spreadsOnto` continua a espalhar-se como antes |
| `detector`                   | não                                        | nome, como `gate_sensor`                                       | nenhum                                                                                                        | Faz o bloco comunicar as mudanças de redstone. Recebe um estado de bloco `powered`, que liga e desliga conforme a energia de redstone chega e sai dele, e dispara um evento `detector_change`. Funciona só em blocos `basic`, `ore` e `container`, com no máximo 8 variantes (meta 0 a 7). Caso contrário, o RDPL regista um erro e ignora `detector`, e mantém as variantes                                                                                                                                              |
| `detectorOnPlace`            | não                                        | booleano                                                       | `false`                                                                                                       | Só com `detector`. `true`: colocar o bloco também dispara `detector_change`, esteja ou não ligado. `false`: só dispara quando a energia muda mais tarde                                                                                                                                                                                                                                                                                                                                                                   |
| `leafSapling`                | só em folhas                               | nome de bloco                                                  | nenhum                                                                                                        | O rebento que largam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `leafSaplingChance`          | só em folhas                               | número inteiro                                                 | `5`                                                                                                           | Probabilidade em percentagem, de 0 a 100, de uma folha partida largar o rebento. Quanto mais alta, mais vezes o larga, e cada nível de fortuna soma 2                                                                                                                                                                                                                                                                                                                                                                     |
| `seed`                       | só em culturas                             | nome de item                                                   | `minecraft:wheat_seeds`                                                                                       | O item que a planta e o que uma cultura por amadurecer larga                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `produce`                    | só em culturas                             | nome de item                                                   | `minecraft:wheat`                                                                                             | O que a colheita rende                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `maxAge`                     | só em culturas                             | número inteiro                                                 | `7`                                                                                                           | Quantas fases de crescimento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `growth`                     | só em plantas                              | objeto                                                         | nenhum                                                                                                        | Ver [Crescimento](#crescimento)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `tall`                       | crop, flower                               | objeto                                                         | nenhum                                                                                                        | Vários blocos de altura. Ver [Plantas altas](#plantas-altas)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sapling`                    | só em rebentos                             | objeto                                                         | nenhum                                                                                                        | Ver [Rebentos](#rebentos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `needsOxygen`                | culturas, flores, rebentos, folhas         | booleano                                                       | `true`                                                                                                        | `true`: com o GalaxySpace, um `crop`, `flower`, `sapling` ou `leaves` murcha onde não há oxigénio. `false`: não murcha por falta de oxigénio. Ver [Oxigénio](#oxigénio)                                                                                                                                                                                                                                                                                                                                                   |
| `portal`                     | só em portais                              | objeto                                                         | nenhum                                                                                                        | Ver [Portais e passagens](06-the-world-2.md#portais-e-passagens)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `container`                  | só em contentores                          | objeto                                                         | nenhum                                                                                                        | Ver [Contentores](#contentores)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `portway`                    | só em rotas                                | objeto                                                         | nenhum                                                                                                        | Ver [Rotas](#rotas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bell`                       | só em sinos                                | objeto                                                         | nenhum                                                                                                        | Ver [Sinos](#sinos)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                     | não                                        | `true` ou `false`                                              | `true`                                                                                                        | Só para `log`: `false` deixa o bloco fora do nome `logWood` do dicionário de minérios, que é o que `pillar` faz                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight`                     | não                                        | número a partir de 0                                           | nenhum                                                                                                        | Peso transportado do item do bloco, na unidade dos ficheiros de pesos. Prevalece sobre cada entrada dos ficheiros de pesos. Ver [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                                            |

Um bloco com `detector` comunica as mudanças de redstone aos scripts, como um [evento `detector_change`](09-control-1.md#eventos-de-script). O seu estado `powered` fica guardado com o mundo, por isso um reinício não perde nada. Os dois estados desenham-se com a variante que o ficheiro de estados de bloco já indica, e o modelo é o mesmo para cada um, pelo que o ficheiro de estados não precisa de variantes `powered`. Um detetor colocado junto de energia regista-a como ligada, sem disparar, a menos que `detectorOnPlace` seja `true`. Juntar `detector` a blocos já colocados carrega-os desligados, e comunicam na sua próxima atualização de vizinhança. Remover `detector` de um pacote enquanto um detetor está ligado carrega esse bloco como uma variante de marcador sem nome, por isso desligue os detetores antes de retirar a chave.

### Dano por contacto e partículas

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

Qualquer tipo de bloco aceita as duas chaves, exceto os fluidos (usa as chaves `creatures` deles). `contactDamage` fere as criaturas vivas que estão em pé sobre o bloco, como o magma do vanilla faz: a cada `every` ticks, cada uma sofre `amount` de `damageType`. Um jogador agachado também é ferido, a menos que `sneakSafe` seja `true`, que é como o magma se comporta. Os itens e outras entidades não vivas não são feridos. `particles` desenha cada entrada em todos os clientes perto do bloco, algumas vezes por segundo: com o `chance` indicado, `count` partículas do tipo `type` num ponto aleatório a menos de `spread` blocos do centro do bloco, sobre a sua face superior. O `contactDamage` ou o `particles` próprio de uma variante substitui o do ficheiro. As camadas comprimidas não copiam nenhum dos dois.

| Chave                           | Obrigatório | Valores                     | Predefinição | Significado                                                                                                                |
| ------------------------------- | ----------- | --------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | não         | decimal, 0 a 1000           | `1.0`        | Dano por golpe; `0` significa nenhum                                                                                       |
| `contactDamage.damageType`      | não         | texto                       | `hot_floor`  | Fonte do dano: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, ou um nome da tua escolha |
| `contactDamage.every`           | não         | inteiro em ticks, 1 ou mais | `20`         | Ticks entre golpes                                                                                                         |
| `contactDamage.skipsFireImmune` | não         | `true` ou `false`           | `true`       | `true`: as criaturas imunes ao fogo não são feridas                                                                        |
| `contactDamage.sneakSafe`       | não         | `true` ou `false`           | `false`      | `true`: um jogador agachado não é ferido                                                                                   |
| `particles[].type`              | sim         | nome de partícula           |              | A partícula, pelos nomes que a chave `particle` de um estilo de coração aceita; uma que precise de argumentos é ignorada   |
| `particles[].chance`            | não         | decimal, 0 a 1              | `0.2`        | Probabilidade de uma baforada cada vez que o jogo anima o bloco                                                            |
| `particles[].count`             | não         | inteiro, 1 a 16             | `1`          | Partículas por baforada                                                                                                    |
| `particles[].spread`            | não         | decimal, 0 a 4              | `0.5`        | Distância do centro, e distância acima da face superior, a que aparecem                                                    |

### Camadas comprimidas

*blocos*

`compressable` empilha camadas sobre a variante de menor metadado de um ficheiro de bloco. Essa variante é a camada 0, e cada ficheiro gera apenas um conjunto de camadas. As camadas 1 a 16 usam os metadados 0 a 15 de `<name>_compressed`, e as camadas 17 a 20 usam metadados de `<name>_compressed_2`. A dureza e a resistência crescem a cada camada, cada camada larga a si mesma, e a ferramenta e o som vêm da base.

Cada camada recebe também um nome no dicionário de minérios, `compressed<Name><n>x`, e uma textura mais escura do que a da camada de baixo, com uma moldura que cresce. Uma base que arde dá a cada camada dez vezes o tempo de combustão da camada abaixo.

Um bloco `container` ou um bloco com `detector` não pode ser a base, uma vez que as camadas são blocos simples, sem nenhum dos dois. O RDPL regista um erro e não cria camadas para ele.

Um ficheiro sem bloco próprio pode comprimir um item em vez disso, com `item`. A camada 0 passa a ser um bloco que o RDPL cria: nove itens criam-no na receita, e dele saem nove de volta. Usa os metadados 0 de `<name>_compressed`, por isso esse bloco guarda as camadas 0 a 15 e `<name>_compressed_2` guarda o resto. A textura é a do próprio item sobre um fundo da cor do item, escurecida. Tal como no Additional Compression, a camada 0 tem dureza 6 e arde dez vezes mais do que um item, e os nomes do dicionário de minérios começam em `compressed<Name>1x` na camada 0, pelo que um ficheiro com o nome do item recebe os mesmos nomes que o Additional Compression usa.

Para desenhar as camadas tu próprio, coloca um PNG onde o RDPL desenharia um: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, em que `<namespace>` é o namespace do ficheiro e `<n>` é o número da camada. O RDPL desenha apenas as camadas que os teus packs não incluem, por isso podes substituir uma camada ou todas. Para manter o escurecimento e a moldura do RDPL mas partir de outra imagem, dá ao ficheiro uma `texture` em vez disso, e cada camada é construída a partir dela.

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

| Chave     | Obrigatório                | Valor                             | Predefinição   | O que faz                                                                                                                                                                                                                                                                                                                                                                         |
| --------- | -------------------------- | --------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sim, opcional com `item`   | 1 a 20                            |                | Quantas camadas construir sobre a camada 0. Com `item`, se o omitir, fica só o Bloco de X. Se o valor for reduzido mais tarde, os blocos colocados mantêm-se; os metadados deles descem para a camada mais alta que restar                                                                                                                                                        |
| `of`      | só sem `variants` e `item` | `id` ou `id:meta`, meta 0 a 15    | nenhum         | O bloco a comprimir num ficheiro sem `variants`: um bloco de outro modo, um bloco vanilla ou um bloco que um pack define                                                                                                                                                                                                                                                          |
| `item`    | só sem `variants` e `of`   | `id` ou `id:meta`, meta 0 a 32766 | nenhum         | O item a comprimir num ficheiro sem `variants`: um item de outro modo ou um item vanilla. A camada 0, o Bloco de X, é um bloco simples que o RDPL cria a partir de nove deles, a base sobre a qual as camadas comprimidas assentam, como a pedra arredondada é para `of`, e não é contada em `layers`                                                                             |
| `texture` | não                        | caminho da textura                | modelo da base | A textura base a partir da qual as camadas são construídas, em vez da que o RDPL lê do modelo da base ou do item. Necessária para um `item` com meta diferente de 0                                                                                                                                                                                                               |
| `recipes` | não                        | booleano                          | `true`         | `true` adiciona as receitas `<name>_compress_<n>` e `<name>_decompress_<n>`: nove da camada n-1 numa grelha 3x3 dão uma da camada n, e uma volta a nove. Para um `item`, `_compress_0` e `_decompress_0` transformam nove itens na camada 0 e vice-versa. `false` não adiciona nenhum dos dois conjuntos                                                                          |
| `weight`  | não                        | `none` ou `scaled`                | `none`         | `scaled` dá a cada camada o peso da base vezes nove por cada nível de compressão, que é o peso dos nove itens que representa, e depois nove vezes esse peso para a camada seguinte. O peso base é o que o [sistema de pesos](04-crafting-loot-and-trade.md#pesos-de-itens) dá ao bloco ou item base, incluindo o peso predefinido. `none` deixa as camadas com o peso predefinido |

### Chaves de variantes

*blocos*

| Chave           | Obrigatório | Valor                                    | Predefinição               | O que faz                                                                                                                                   |
| --------------- | ----------- | ---------------------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | sim         | 0 a 15                                   |                            | O valor de metadados que esta variante reivindica                                                                                           |
| `hardness`      | não         | número decimal                           | `1.0`                      | Quanto tempo demora a partir. A obsidiana é `50`, `-1` é inquebrável                                                                        |
| `resistance`    | não         | número decimal                           | `5.0`                      | Resistência a explosões                                                                                                                     |
| `light`         | não         | 0 a 15                                   | `0`                        | Luz emitida                                                                                                                                 |
| `harvestLevel`  | não         | inteiro, 0 ou mais                       | `0`                        | Substitui o nível de ferramenta desta variante. Acima de 3, só a minera uma ferramenta cujo `harvestLevel` do material seja igualmente alto |
| `rarity`        | não         | `common`, `uncommon`, `rare`, `epic`     | `common`                   | Cor do nome na dica                                                                                                                         |
| `maxSize`       | não         | 1 a 64                                   | `64`                       | Tamanho da pilha                                                                                                                            |
| `oreDict`       | não         | lista de nomes do dicionário de minérios | nenhum                     | Nomes do dicionário de minérios com que esta variante é registada                                                                           |
| `drops`         | não         | lista de itens largados                  | deixa cair o próprio bloco | O que se obtém ao parti-lo                                                                                                                  |
| `contactDamage` | não         | objeto                                   | o do ficheiro              | Substitui o `contactDamage` do ficheiro nesta variante; `{ "amount": 0 }` desliga-o                                                         |
| `particles`     | não         | lista de objetos                         | a do ficheiro              | Substitui as `particles` do ficheiro nesta variante; `[]` desliga-as                                                                        |
| `container`     | não         | objeto com `rows` e `columns`            | o do ficheiro              | Num bloco contentor, o tamanho próprio desta variante. Ver [Contentores](#contentores)                                                      |

**Os metadados são permanentes.** O número que uma variante reivindica fica gravado em todos os mundos guardados que a contenham. Renumerar ou reordenar variantes mais tarde transforma os blocos colocados noutra coisa. Acrescenta novas variantes no fim e nunca reutilizes um número.

Um bloco `basic` pode ter dezasseis variantes; um `slab`, oito; `log` e `leaves`, quatro, porque os indicadores de eixo e de degradação precisam de bits próprios; os tipos de estado único têm uma.

### Itens largados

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

| Chave         | Obrigatório | Valor                       | Predefinição                                | O que faz                                                                                                                                                                                                                                                                                                                  |
| ------------- | ----------- | --------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | um dos dois | nome de bloco ou item       |                                             | O que é largado                                                                                                                                                                                                                                                                                                            |
| `entity`      | um dos dois | nome de entidade            |                                             | Uma entidade libertada quando o bloco se parte, em vez de um item                                                                                                                                                                                                                                                          |
| `meta`        | não         | número inteiro              | `0`                                         | Que variante dele                                                                                                                                                                                                                                                                                                          |
| `amount`      | não         | número inteiro ou intervalo | `1`                                         | Quantos                                                                                                                                                                                                                                                                                                                    |
| `chance`      | não         | 0 a 100                     | `100`, ou `0` quando `guaranteed` é `false` | Com que frequência o item é largado                                                                                                                                                                                                                                                                                        |
| `weight`      | não         | número inteiro              | `0`                                         | Acima de zero, a entrada junta-se a um conjunto que dá exatamente um item. Ver abaixo                                                                                                                                                                                                                                      |
| `bonusChance` | não         | lista de inteiros           | nenhum                                      | Lista de probabilidades em percentagem, uma por nível de fortuna, a começar sem fortuna. Cada uma é a probabilidade de o item sair mais uma vez, na mesma quantidade, lançada nos mesmos dados de `chance`, pelo que nunca acrescenta mais do que um extra. A última entrada também vale para níveis de fortuna mais altos |
| `guaranteed`  | não         | booleano                    | `true`                                      | Atalho antigo para `chance`. `true` é `100`, `false` é `0`                                                                                                                                                                                                                                                                 |

Cada entrada sem `weight` é decidida por si só, por isso um bloco com três delas pode largar as três, ou nenhuma. Dá um `weight` às entradas e deixam de ser independentes: formam um único conjunto, do qual é escolhida exatamente uma de cada vez que o bloco se parte, com probabilidades proporcionais aos pesos. Acima, o diamante e a esmeralda partilham um conjunto na proporção de um para quatro, por isso um dos dois sai sempre e é a esmeralda quatro vezes em cinco, enquanto o rubi e o carvão são decididos em separado e o peixe-prata é, mais uma vez, um caso à parte. Os itens e as entidades formam conjuntos separados, por isso um item ponderado e uma entidade ponderada não competem.

Uma entrada que nomeia uma `entity` liberta uma no local onde o bloco estava, virada para um lado aleatório, e um mob recebe o tratamento de spawn habitual para a dificuldade local, pelo que chega com o equipamento e os efeitos que teria tido. `amount` decide quantas, `chance` com que frequência, e `weight` coloca-a no conjunto de entidades. Acontece quando o bloco se parte, seja de que forma for, por isso uma explosão ou um pistão libertam-nas tal como uma picareta. `meta`, `bonusChance` e a fortuna não significam nada para uma entidade e são ignorados.

Um item largado que nomeia tanto um `block` como uma `entity` usa a entidade e avisa no registo.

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

| Chave             | Obrigatório | Valor                                       | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | ------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | não         | número inteiro                              | `16`         | Fases de crescimento até ficar concluído                                                                                                                                                                                                                                                                                                                               |
| `spread`          | não         | número inteiro                              | `0`          | Só `vine`. `0` ou `1` desativa a propagação para os lados. Acima disso, uma trepadeira espalha-se um bloco para o lado apenas enquanto houver menos desta quantidade da mesma trepadeira, ela incluída, a até dois blocos de distância na horizontal e um acima ou abaixo, pelo que um número mais alto a deixa crescer mais densa. Nunca chega além do bloco seguinte |
| `maxHeight`       | não         | número inteiro                              | `3`          | Apenas cane. Que altura atinge a coluna                                                                                                                                                                                                                                                                                                                                |
| `drop`            | não         | nome de item                                | nenhum       | O que larga quando é partido                                                                                                                                                                                                                                                                                                                                           |
| `dropCount`       | não         | número inteiro                              | `1`          | Quantos                                                                                                                                                                                                                                                                                                                                                                |
| `chance`          | não         | inteiro, 1 ou mais                          | `1`          | Apenas para culturas. Um tick aleatório só avança para o sorteio de crescimento do vanilla uma vez em cada tantas, por isso multiplica esse sorteio, não o substitui. `4` faz a cultura crescer cerca de um quarto tão depressa como sem a chave. Valores abaixo de 1 contam como 1. A farinha de osso ignora-a                                                        |
| `produceCount`    | não         | número inteiro, ou `{ "min": 0, "max": 2 }` | `1`          | Só cultura. Quantos itens de cultura larga uma cultura totalmente crescida, sorteados em cada colheita. Um `min` de 0 pode não largar nada. As sementes não mudam. Com `tall` e `produceFrom: all`, cada parte madura também os sorteia                                                                                                                                |
| `needsSky`        | não         | booleano                                    | `false`      | `true`: só cresce onde o céu é visível. `false`: o céu não é necessário                                                                                                                                                                                                                                                                                                |
| `needsWater`      | não         | booleano                                    | `false`      | `true`: só cresce perto de água. `false`: a água não é necessária                                                                                                                                                                                                                                                                                                      |
| `waterRange`      | não         | número inteiro                              | `1`          | A que distância pode estar essa água                                                                                                                                                                                                                                                                                                                                   |
| `damage`          | não         | booleano                                    | `false`      | `true`: fere o que lhe tocar. `false`: não fere                                                                                                                                                                                                                                                                                                                        |
| `damageAmount`    | não         | número decimal, meios corações              | `1.0`        | Quanto magoa                                                                                                                                                                                                                                                                                                                                                           |
| `breaksNeighbors` | não         | booleano                                    | `false`      | `true`: parte blocos colocados ao lado, como o cato. `false`: não parte nenhum                                                                                                                                                                                                                                                                                         |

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

**Como parte.** Uma parte só assenta na base ou na parte de baixo. Partir qualquer coisa debaixo de uma parte larga-a, seja qual for a causa, e cada parte larga uma vez pela sua própria regra. Com `regrow` definido como `false`, um jogador que parta uma parte parte também a base; uma parte perdida de outra maneira é recriada pela base. Partir em criativo não larga nada. A farinha de ossos usada em qualquer parte atua na base.

**Caixa e aspeto.** Nenhuma parte tem colisão. A base mantém a caixa de colheita do vanilla por idade até à sua primeira idade de `rise`, depois é um bloco inteiro, e uma parte é um bloco inteiro recuado dois píxeis de cada lado. Escolher bloco numa parte dá a semente, ou o item da base numa flor. Cada parte tem o seu próprio blockstate e modelos, ver [Blockstates por tipo](#blockstates-por-tipo); desenha o caule na base e nas partes do meio e a espiga no topo.

### Propagação

*blocos*

Para blocos `basic` e `ore`. Um bloco que nomeia os blocos sobre os quais se espalha comporta-se como a relva a espalhar-se sobre a terra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Chave         | Obrigatório | Valor                    | Predefinição | O que faz                                                                           |
| ------------- | ----------- | ------------------------ | ------------ | ----------------------------------------------------------------------------------- |
| `spreadsOnto` | não         | lista de nomes de blocos | nenhum       | Blocos sobre os quais se espalha. O primeiro é aquele em que volta a transformar-se |

O bloco recebe ticks aleatórios e segue a relva do vanilla. Onde a luz acima dele é 9 ou mais, faz quatro tentativas por tick num ponto aleatório até um bloco para cada lado e de três blocos abaixo até um acima. O ponto transforma-se neste bloco se for um bloco da lista, se a luz acima do ponto for 4 ou mais e se o bloco acima dele bloquear no máximo 2 de luz. Onde a luz acima dele é inferior a 4 e o bloco acima bloqueia mais de 2 de luz, volta a ser o primeiro bloco da lista. `minecraft:dirt` é apenas terra comum; os metadados vão numa terceira parte, por isso `minecraft:dirt:1` é terra grossa.

### Rebentos

*blocos*

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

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

Uma `structure` substitui a árvore gerada por um dos teus moldes, que é a forma de construir algo que um gerador não consegue, e mais nada no bloco precisa de ser escrito. Nomeia vários em `structures` e o rebento escolhe um de cada vez que cresce, para que um bosque não seja a mesma árvore repetida:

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

| Chave        | Obrigatório | Valor                    | Predefinição       | O que faz                                                                                                                                                                                                           |
| ------------ | ----------- | ------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | não         | lista de nomes de blocos | nenhum             | Onde pode crescer                                                                                                                                                                                                   |
| `stages`     | não         | número inteiro           | `2`                | Fases de crescimento antes de se tornar uma árvore                                                                                                                                                                  |
| `chance`     | não         | número inteiro           | `7`                | Uma em N por tick aleatório                                                                                                                                                                                         |
| `light`      | não         | 0 a 15                   | `9`                | Nível de luz necessário                                                                                                                                                                                             |
| `log`        | não         | nome de bloco            | `minecraft:log`    | Bloco do tronco                                                                                                                                                                                                     |
| `leaves`     | não         | nome de bloco            | `minecraft:leaves` | Bloco das folhas                                                                                                                                                                                                    |
| `height`     | não         | número inteiro           | `4`                | Altura do tronco                                                                                                                                                                                                    |
| `structure`  | não         | `namespace:name`         | nenhum             | Cresce para este molde em vez de uma árvore gerada                                                                                                                                                                  |
| `structures` | não         | lista                    | nenhum             | Vários moldes para os quais crescer, escolhendo-se um de cada vez que cresce. Cada entrada é `{ "structure": "namespace:name", "weight": 3 }`, ou um nome simples para probabilidades iguais. Substitui `structure` |

**Árvores em crescimento.** Dá ao rebento uma lista `trees` e ele já não larga a sua árvore de uma vez. Depois das suas próprias fases, começa uma árvore que cresce alguns blocos de cada vez, até à forma final que indicares. Todas as chaves abaixo são opcionais, e sem `trees` nenhuma delas é lida, pelo que o rebento funciona como acima. Com `trees` presente, `structure` e `structures` são ignoradas e o carregamento regista um aviso.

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
| `bonemealChecks` | não                 | booleano                    | `false`                                                              | `true`: um passo de farinha de ossos também exige as condições. `false`: não exige. O espaço é sempre verificado                                                                                                                                                                                                                              |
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
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valor                                              | Predefinição                                                                                                       | O que faz                                                                                                                                                                                  |
| ------------------ | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`        | `namespace:name` de um molde                       | nenhuma                                                                                                            | A forma final é o molde, centrado no rebento como um `structure` acima, depois espelhado e rodado em torno da sua coluna central. O tronco tem de estar sobre essa coluna                  |
| `turns`, `mirrors` | listas, como os `turns` e `mirrors` de uma imprint | só `none`                                                                                                          | Escolhidas uma vez quando a árvore começa. Só uma entrada de `structure` as lê; nas outras registam um aviso                                                                               |
| `vanilla`          | `minecraft:sapling:<meta>`                         | nenhuma                                                                                                            | A forma final é a árvore que esse rebento vanilla cresceria neste sítio, com as probabilidades do próprio vanilla e a sua regra 2x2. Um id de outro mod é um erro e a entrada é descartada |
| `own`              | `true`                                             | nenhuma                                                                                                            | A forma final é a árvore que o rebento correspondente cresce por si. Um bloco teu usa a sua árvore gerada; um rebento vanilla usa a sua, como com `vanilla`                                |
| `inSteps`          | booleano                                           | `true` para `structure`, `vanilla`, e `own` em rebento vanilla ou RDPL; `false` para `own` em rebento de outro mod | `true` faz crescer a árvore em passos. `false` coloca a forma inteira quando a árvore começa, pelo que uma árvore de outro mod cresce como o mod a desenhou, a menos que optes por passos  |
| `weight`           | int, 1 ou mais                                     | `1`                                                                                                                | A sua parte na escolha                                                                                                                                                                     |

### Oxigénio

*blocos*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Com o `enableOxygenForPlantsAndFoods` do GalaxySpace a `true`, um `crop`, `flower` ou `sapling` num mundo sem oxigénio murcha até se tornar um arbusto morto ou desaparece, e as `leaves` secam, onde quer que nenhuma sala selada ou bolha de oxigénio mantenha ar à sua volta, e num mundo muito quente ou frio também onde quer que não haja controlo térmico; `"needsOxygen": false` poupa o bloco, que vive ali como viveria no Overworld.

## Contentores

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

Um item contentor transportado pode mudar de tamanho consoante a sua variante, com o objeto `container` próprio da variante:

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

Um pacote pode impedir que itens entrem num contentor com `blacklist`, e definir quantas vezes um contentor transportado abre com `uses`:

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

| Definição         | Tipo              | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------- | ----------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | número inteiro    | `3`          | Quantas filas de ranhuras, de 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `columns`         | número inteiro    | `9`          | Quantas ranhuras por fila, de 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lootTable`       | texto             | vazio        | Uma tabela de saque sorteada no bloco na primeira vez que algo acede ao seu conteúdo, seja um jogador a abri-lo, um funil, um comparador ou a sua destruição, exatamente como um baú de masmorra é preenchido. Um contentor colocado por um jogador nunca a sorteia. Vazio deixa-o a começar vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `chestModel`      | booleano ou texto | `false`      | `true`: desenha-se como um baú com tampa que abre, com a arte do baú do vanilla; um nome de textura como `mypack:blocks/strongbox_chest` usa a tua própria folha de baú, tanto para o bloco colocado como para o item. Dá ao blockstate o modelo `resourcedatapackloader:pack_chest`, com o mesmo nome em `texture`, para que o item que tens na mão também tenha forma de baú. Um bloco com modelo de baú também assume `opaque` como `false` por predefinição, como um baú do vanilla, para que a luz não seja cortada no bloco e o baú não seja desenhado escuro. `false`: desenha-se como um bloco normal a partir do teu próprio modelo.                                                                                                                                                                                                                                                                                                                                                                             |
| `facing`          | booleano          | `false`      | `true`: o bloco colocado vira a frente, o lado norte do modelo, para o jogador. Na 1.12.2 o teu ficheiro blockstate tem de indicar as variantes, como `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; nas versões posteriores o blockstate gerado roda o modelo, e o teu próprio ficheiro também pode indicar `facing`. As estruturas também o rodam. Só para blocos; num item, ou em conjunto com `chestModel` ou `shulkerModel`, é registado um erro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `shulkerModel`    | booleano ou texto | `false`      | `true`: desenha como uma caixa de shulker cuja tampa se levanta e roda ao abrir, com os sons de abertura e fecho da caixa de shulker do vanilla e a arte roxa do vanilla; um nome de textura como `minecraft:entity/shulker/shulker_red`, ou a tua própria folha disposta como a do vanilla, desenha essa em vez disso, tanto para o bloco colocado como para o item. A caixa fica virada para o lado do bloco contra o qual foi colocada, como faz uma caixa de shulker do vanilla, por isso fica de pé num chão, fica de cabeça para baixo num teto e fica deitada contra uma parede; uma colocada de outra forma, por comando ou estrutura, fica de pé. Dá ao blockstate o modelo `resourcedatapackloader:pack_shulker`, com o mesmo nome em `texture`, para que o item na tua mão também tenha forma de caixa. Por predefinição, `opaque` é `false`, como em `chestModel`. Definir ambos desenha um baú e ignora `shulkerModel`, com uma linha de erro a dizê-lo. `false`: desenha conforme definido por `chestModel` |
| `guiTexture`      | texto             | vazio        | A tua própria imagem de fundo para o ecrã. Vazio desenha uma a partir do ecrã de baú do vanilla, com o tamanho de que as filas e colunas precisarem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `guiWidth`        | número inteiro    | nenhum       | A largura dessa imagem, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `guiHeight`       | número inteiro    | nenhum       | A altura dessa imagem, obrigatória com `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `keepContents`    | booleano          | `false`      | `true`: partir o bloco faz com que caia como um único item que guarda tudo o que tinha lá dentro, como uma caixa de shulker, e colocar esse item devolve tudo ao sítio. Cai como ele próprio em vez de qualquer lista `drops`, com qualquer ferramenta e também numa explosão, mantém o nome dado na bigorna e não empilha; um jogador no modo criativo que parta um vazio não recebe nada. A descrição do item mostra quantas pilhas guarda. Não entra noutro contentor do pacote nem num que se leve consigo, e um funil não o consegue meter num bloco com `keepContents`, por isso nada fica encaixado dentro de outro; um item contentor que já lá estivesse cai quando o bloco é partido. Só para blocos. `false`: o conteúdo espalha-se como antes                                                                                                                                                                                                                                                                 |
| `ender`           | booleano          | `false`      | `true`: abre o armazenamento próprio do jogador em vez dos espaços do contentor, tal como um baú do End. Todo o contentor com `ender` ativo, bloco ou item, na mão ou usado num espaço do Baubles, abre esse mesmo armazenamento, e o que cada jogador lá põe é só dele, a menos que `enderOwner` escolha outro armazenamento. O armazenamento é guardado com o mundo, um por jogador em todas as dimensões, e mantém-se depois da morte; tem até 108 espaços, e um contentor mostra os primeiros `rows` × `columns` deles, por isso um mais pequeno deixa o resto fora de vista sem o perder. `lootTable` e `keepContents` são ignorados nele, com uma linha de erro a dizê-lo. Um funil ou um tubo não consegue pôr itens nele, a menos que `enderAutomation` seja `true`. `false`: o contentor usa os seus próprios espaços                                                                                                                                                                                            |
| `contentsLine`    | booleano          | `false`      | Apenas num item: `true` acrescenta à descrição do item uma linha, `Guarda 3 pilhas`, que conta as pilhas que guarda, como já faz um bloco com `keepContents`. `false` não mostra essa linha no item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `enderChest`      | booleano          | `false`      | `true`, num contentor com `ender`, no máximo 27 espaços, `enderOwner` `player` e sem `enderAutomation`: abre o baú do Ender vanilla do dono em vez do depósito do próprio jogador, enquanto o dono estiver ligado. Em qualquer outro contentor, é registado no log e ignorado. `false`: abre o depósito do próprio jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enderAutomation` | booleano          | `false`      | `true`, só num bloco com `ender`: funis, tubos e comparadores passam a trabalhar com o armazenamento do jogador que colocou o bloco, esteja ele online ou não: metem itens, tiram itens e leem o quão cheio está, nos primeiros `rows` × `columns` espaços. Quem abre o bloco continua a ver o seu próprio armazenamento. Um bloco colocado por algo que não é um jogador, ou colocado antes de esta opção ser ativada numa versão anterior, não tem dono e fica fechado à automação até ser partido e colocado de novo. Sem `ender`, `true` é ignorado com uma linha de erro. `false`: funis, tubos e comparadores não chegam ao armazenamento                                                                                                                                                                                                                                                                                                                                                                           |
| `enderOwner`      | texto             | `player`     | Num contentor com `ender`, o armazenamento que abre. `player`: o de quem o abre. `team`: um armazenamento partilhado pela equipa de quem abre. `placer`: o armazenamento do jogador que colocou o bloco, para todos. Sem equipa, ou sem colocador, como num item transportado, abre o armazenamento próprio de quem abre. Num contentor sem `ender` é registado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `tooltip`         | booleano          | `false`      | `true`: o item recebe linhas de dica a cinzento sobre o contentor: de quem é o armazenamento ender que abre, o que coloca como ou lava para, as utilizações que restam e o espaço do Baubles, cada uma só onde se aplica. `false`: sem essas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bauble`          | texto             | vazio        | Apenas para itens: a ranhura do Baubles onde pode ser usado, que é `amulet`, `ring`, `belt`, `trinket`, `head`, `body` ou `charm`. Uma mochila costuma usar `body` ou `charm`. Ignorado, sem afetar o resto do item, quando o Baubles não está instalado. Cada nome corresponde a um quadrado do separador do Baubles, por isso um item que pede `body` cabe nesse quadrado e em nenhum outro; `ring` são os dois quadrados de anel e `trinket` cabe em todos os quadrados. O Baubles é uma dependência opcional: este mod carrega depois dele quando está presente e funciona sem ele quando não está, por isso um pacote que nomeia uma ranhura é seguro num servidor que nunca ouviu falar do Baubles.                                                                                                                                                                                                                                                                                                                 |
| `blacklist`       | lista de texto    | nenhum       | Itens que não podem ser colocados, como nomes de itens com um meta opcional ou nomes de minérios com `#`. Cliques, cliques com shift e funis recusam-nos. Os itens contentores e as caixas do tipo shulker que guardam o seu conteúdo já são sempre recusados.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `uses`            | inteiro           | `0`          | Num item contentor transportado, quantas vezes pode ser aberto. Cada abertura gasta uma; no limite fica no inventário e recusa abrir. Uma barra mostra o que resta. `0` é ilimitado. Um bloco ignora-o, com uma linha de erro a dizê-lo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `wornOut`         | texto             | `keep`       | O que acontece a um contentor transportado quando os seus `uses` se esgotam: `keep` fica e recusa abrir, `break` gasta-se na última abertura. O conteúdo do armazenamento ender nunca se perde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

Num item, uma variante pode ter o seu próprio objeto `container`. As chaves da variante substituem as do item; o que ela deixar de fora mantém-se como o item o define. O tamanho, os modelos, `ender` e o resto são lidos por pilha a partir da sua variante, por isso um só item pode ser vendido em vários tamanhos. Uma variante sem `container` usa o do item. Os itens guardados ficam nos dados da pilha por número de slot, por isso uma pilha trocada por uma variante maior mantém o seu conteúdo.

Um bloco contentor colocado pode mudar de tamanho conforme a variante. Aqui o bloco é de 3 por 9, a variante `big` é de 6 por 9 e a variante `wide` é de 3 por 12:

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

| Chave     | Tipo | Predefinição | O que faz                                                                                                      |
| --------- | ---- | ------------ | -------------------------------------------------------------------------------------------------------------- |
| `rows`    | int  | o do bloco   | Linhas desta variante quando colocada, de 1 a 9; outros valores são cortados para isso com uma linha de erro   |
| `columns` | int  | o do bloco   | Colunas desta variante quando colocada, de 1 a 12; outros valores são cortados para isso com uma linha de erro |

Numa variante de bloco só o tamanho pode mudar; qualquer outra chave é comunicada como desconhecida. Uma variante sem `container` mantém o tamanho do bloco, e um bloco sem `container` ignora-o com uma linha de erro. O tamanho é lido quando o contentor é colocado, aberto, melhorado ou pousado a partir de um item transportado; por isso o `placesAs` de um contentor transportado precisa do mesmo tamanho de pelo menos uma variante do bloco, e uma variante só é colocada com esse item quando o tamanho corresponde. Uma melhoria para uma variante é recusada quando esta é mais pequena do que o contentor a melhorar.

**Nove filas por doze é o limite**, que é o maior que o Iron Chest oferece e o máximo que um ecrã consegue comportar. Um pacote que peça mais é limitado a isso, com uma linha de erro a avisar. Um aviso sobre o maior: um ecrã de nove filas tem 276 píxeis, e um monitor 1080 com escala de GUI `auto` dá 270, por isso o topo e a base são cortados em três píxeis cada; a escala 3 mostra-o inteiro. O Iron Chest comporta nove filas porque traz a sua própria arte mais compacta; um pacote que queira o mesmo pode definir `guiTexture` e desenhar a sua.

**O ecrã é desenhado, não fornecido.** Um contentor de nove colunas ou menos e seis filas ou menos usa o ecrã de baú do vanilla tal como está, por isso fica exatamente como um baú desse tamanho. Qualquer coisa maior é montada a partir da mesma imagem no momento de desenhar, com a margem superior, uma fila de ranhuras repetida até caber e a parte de baixo com o inventário do próprio jogador, de modo que um pacote pode pedir tamanhos que nenhum ecrã do vanilla cobre sem incluir uma imagem própria. `guiTexture` substitui tudo isto quando um pacote quer o seu próprio aspeto, e então `guiWidth` e `guiHeight` têm de indicar o tamanho, ou é usado o ecrã desenhado e uma linha de erro avisa.

**O que o bloco faz.** Mantém o seu conteúdo ao guardar e recarregar, larga-o quando é partido, responde a um comparador consoante o quão cheio está e pode ser renomeado numa bigorna como um baú. `chestModel` dá-lhe também o som de abertura do baú e a animação da tampa, e `shulkerModel` os sons da caixa de shulker e a sua tampa que se levanta; desligados, o bloco é desenhado a partir de qualquer modelo que o teu próprio `modelBlock` indique, por isso um caixote, um barril ou um armário funcionam.

**Um contentor do Ender é um armazenamento por jogador.** Pôr `ender` a `true` num contentor que já tem coisas deixa essas coisas onde estavam: um item mantém-nas fora de vista, e voltam a aparecer se `ender` for `false`, e um bloco larga-as quando é partido. Nada do armazenamento segue com o item, por isso uma mochila do Ender pode ser largada, perdida ou trocada sem que o conteúdo vá com ela. Sem `enderAutomation`, um funil ainda pode retirar o que o bloco guardava antes de `ender` ser posto a `true`, e um comparador lê esses restos, não o armazenamento. Com a opção, o bloco guarda quem o colocou, e tudo o que um funil ou um tubo move entra ou sai do armazenamento desse jogador, o mesmo que as bolsas dele e os outros blocos do Ender abrem.

**Colorir um baú.** A folha do baú é uma textura normal, por isso um mapa de píxeis pode recolorir a do vanilla sem desenhar um único píxel: faz `extends` dela e dá-lhe um `tint`, depois indica esse mapa em `chestModel` e como `texture` do modelo.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

O bloco colocado e o item que tens na mão leem esse mesmo nome, por isso combinam. Indicá-lo em apenas um dos dois deixa o outro no castanho do vanilla.

**Colorir uma caixa de shulker.** Cada cor do vanilla já é uma folha, `minecraft:entity/shulker/shulker_<color>` com os dezasseis nomes de corantes (`light_blue`, `silver` para cinzento-claro), por isso dezasseis cores são dezasseis ficheiros de contentor, cada um a indicar a sua folha em `shulkerModel` e como `texture` do modelo. Uma cor que o vanilla não tem é um mapa de pixels que `extends` `minecraft:textures/entity/shulker/shulker_white` com um `tint`, da mesma forma que um baú é recolorido. A folha pertence ao bloco inteiro, não a uma das suas `variants`. Uma caixa de shulker mantém o lado para que está virada através de um guardar, de um recarregar e de uma melhoria do contentor; ao partir e voltar a colocá-la, fica virada da nova forma, como no vanilla.

**Um item contentor pode ser usado no corpo.** Dá-lhe `bauble` e, onde o Baubles está instalado, vai para essa ranhura e uma tecla abre-o sem o retirares: `V` por predefinição, reatribuível em Resource Data Pack Loader nos controlos. `B` é o que o Baubles associa ao seu próprio separador, por isso as duas não partilham a tecla. Premi-la outra vez, com um contentor usado já aberto, passa para o seguinte que estiveres a usar e volta ao início, de modo que vários usados ao mesmo tempo ficam todos acessíveis. A tecla só aparece quando o Baubles está presente, e tudo o resto no item, o clique direito e o seu inventário, funciona com ou sem ele. O Baubles não tem ranhura própria para mochila; `body` e `charm` são as duas que uma mochila costuma usar.

**Extras de item transportado.** Um item com `container` pode também ser lavado, pousado como bloco, renomeado e desenhado em quem o usa. Cada definição é opcional, e um item sem elas comporta-se como antes. As quatro são para itens; num bloco são ignoradas, com uma linha de erro.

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

| Definição   | Tipo     | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------- | -------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | texto    | vazio        | Clicar com o botão direito num caldeirão com água usando este item transforma-o no item indicado aqui, `modid:item` ou `modid:item:meta`, mantendo o seu conteúdo, nome e tudo o mais guardado nele. A água do caldeirão desce um nível, como acontece com uma armadura de couro, também no modo criativo. Os dois itens precisam dos mesmos `rows`, `columns` e `ender`; caso contrário, uma linha de erro o diz e nada é lavado. Agachar impede esta ação. Vazio: um caldeirão não faz nada                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `placesAs`  | texto    | vazio        | Agachar e clicar com o botão direito num bloco com este item pousa-o como o bloco contentor indicado aqui, `modid:block`, com tudo o que tem dentro e o seu nome, e o item é gasto. O meta da própria pilha escolhe a variante do bloco com o mesmo número. O bloco precisa de `keepContents` (ou de `ender`, e nesse caso o item precisa também de `ender`) e dos mesmos `rows` e `columns`; caso contrário, uma linha de erro o diz e o item não é colocado. Partir esse bloco devolve este item outra vez com o conteúdo, em vez do item próprio do bloco. O desgaste do item (`uses`) fica no bloco colocado e volta com o item largado: cada abertura do bloco gasta uma utilização, nenhuma no modo criativo, e no limite aplica-se `wornOut`, em que `break` remove o bloco sem largar qualquer item, só o conteúdo que guardava. Sem agachar, o item abre como antes. Vazio: o item não pode ser colocado |
| `rename`    | booleano | `false`      | `true`: o ecrã do item ganha um pequeno botão `Aa` na barra de título. Abre um ecrã de texto; Concluído dá nome ao item (até 35 caracteres, como faz uma bigorna) e reabre o ecrã com o novo nome no título, e um nome vazio limpa-o. Funciona para um item na mão, usado numa ranhura do Baubles ou em `ender`. Precisa deste mod no cliente; um cliente sem ele nunca vê um botão. `false`: sem botão                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `wornModel` | booleano | `false`      | `true`, com `bauble` definido: enquanto o item é usado numa ranhura do Baubles é desenhado nas costas de quem o usa, com o seu próprio modelo de item, para todos os jogadores, incluindo tu próprio em terceira pessoa. Só o primeiro item desses usado é desenhado, e nada é desenhado enquanto quem o usa estiver invisível. Precisa deste mod no cliente; um cliente sem ele não vê nada nas costas e nada mais muda. `false`: nada é desenhado                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

**A tabela de saque é preenchida na primeira utilização**, não quando o bloco é colocado, o que a torna útil numa estrutura: quem o abrir primeiro recebe o sorteio, e um funil ou um comparador que lhe aceda antes sorteia-a da mesma forma. A mesma tabela pode ser usada por `lootTable` numa forma de imprint ou num terreno de aldeia, por isso um pacote pode colocar estes blocos através do worldgen e abastecê-los da mesma maneira.

**Qualquer item pode ser usado.** `bauble` é também uma chave de item, e não só de contentor, por isso um anel, um amuleto ou um talismã não precisa de contentor. O item vai para essa ranhura do Baubles e, enquanto lá estiver, `wornEffects` e `wornAttributes` aplicam-se a quem o usa. Um item de armadura não precisa de `bauble`: as mesmas duas chaves aplicam-se enquanto é usado na sua própria ranhura de armadura, e isso funciona sem o Baubles instalado.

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

Uma entrada de `wornEffects` aceita `potion`, `amplifier`, `ambient` e `showParticles`, que aqui é `false`. Não tem `duration`: o efeito mantém-se enquanto o item estiver a ser usado e desaparece um a dois segundos depois de ser retirado. Uma entrada de `wornAttributes` aceita `attribute`, `amount` e `operation`, em que `0` soma, `1` multiplica a base e `2` multiplica o total, e a alteração é retirada com o item. Não existe `uuid`: a alteração tem o nome do item, por isso dois itens iguais usados ao mesmo tempo partilham uma única alteração e não se acumulam. Os efeitos são lidos uma vez por segundo, e os atributos de uma ranhura do Baubles também; um atributo num item `armor` é aplicado no momento em que é vestido e retirado no momento em que é tirado, e aparece na sua descrição como qualquer atributo de armadura. Nenhum dos dois é guardado com o jogador. Um item de armadura na mão ou posto na ranhura errada com um comando não faz nada. Um mob que use a armadura recebe os atributos, mas não os efeitos. Retirar um bónus de vida baixa a vida de quem o usa para o novo máximo. Os tipos de ranhura do Curios que um pacote moderno pode acrescentar não têm equivalente aqui, porque as ranhuras do Baubles são fixas, por isso a pasta `curioslots` não é lida nesta versão.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Um item contentor transportado é melhorado com um caminho de nomes de itens:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Definição      | Tipo             | Predefinição | O que faz                                                                                                                                                                                                                          |
| -------------- | ---------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | lista de objetos | nenhum       | As alterações que este item pode fazer, cada uma com um `fromBlock` e um `toBlock`. É usada a primeira entrada cujo `fromBlock` coincide                                                                                           |
| `fromBlock`    | texto            | nenhum       | O bloco de contentor sobre o qual o item atua                                                                                                                                                                                      |
| `toBlock`      | texto            | nenhum       | O bloco de contentor em que se transforma. Tem de ter pelo menos tantas ranhuras                                                                                                                                                   |
| `fromItem`     | texto            | nenhum       | O item contentor transportado em que o caminho atua, como nome de item com um meta opcional, por exemplo `mypack:backpack:0`. Usa-o com `toItem`, em vez de `fromBlock` e `toBlock`                                                |
| `toItem`       | texto            | nenhum       | O item de contentor em que se transforma, escrito da mesma forma. Tem de ter pelo menos tantas ranhuras                                                                                                                            |
| `consume`      | booleano         | `true`       | `true`: gasta um item por melhoria. `false`: não se gasta nenhum item. Um jogador em modo criativo nunca gasta nenhum                                                                                                              |
| `unopenedLoot` | texto            | `refuse`     | O que fazer com um contentor cujo saque ainda não foi sorteado. `refuse` pede ao jogador que o abra primeiro; `carry` leva consigo a tabela de saque pendente, que é então sorteada na primeira vez que o contentor maior é aberto |

Cada entrada de `paths` pode também definir estas opções, que decidem como o conteúdo se move.

| Definição do caminho | Tipo             | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------- | ---------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`        | texto            | vazio        | Um progresso que o jogador tem de ter obtido para usar este caminho. Sem ele, a barra de ações di-lo e o item é mantido                                                                                                                                                                                                                                                                                               |
| `gate`               | nome de passagem | vazio        | Uma [passagem](06-the-world-2.md#passagens) que tem de estar aberta para o jogador usar este caminho. Uma passagem fechada recusa-o e mantém o item                                                                                                                                                                                                                                                                   |
| `contents`           | texto            | `container`  | O que o caminho move. `container` é a troca entre dois contentores deste carregador; `slots` move os itens pelo inventário, pelo que funciona com qualquer bloco de armazenamento de qualquer mod; `nbt` mantém intactos os dados guardados da entidade do bloco, para dois blocos que guardam da mesma forma. A regra de ranhuras de `toBlock` vale em `container` e em `slots`, a menos que `fewerSlots` seja `fit` |
| `linked`             | texto            | `refuse`     | Num caminho `slots`, o que fazer com uma arca dupla ou com qualquer bloco que partilha o seu armazenamento com outro. `refuse` recusa-o; `half` melhora apenas o bloco clicado. Um caminho `nbt` recusa-o sempre                                                                                                                                                                                                      |
| `fewerSlots`         | texto            | `refuse`     | Num caminho `slots`, se um destino com menos ranhuras do que o bloco antigo mostra é aceite. `refuse` recusa-o; `fit` arruma os itens nas ranhuras que existem e continua a recusar se não couberem todos                                                                                                                                                                                                             |
| `strict`             | booleano         | `true`       | `true`: num caminho `slots`, recusa o que não consegue mover com exatidão: um fluido, incluindo combustível que um bloco guarda apenas nos dados guardados, e um bloco cujas ranhuras mostram itens diferentes dos que ele guarda. Com `false`, move o que as ranhuras mostram                                                                                                                                        |
| `state`              | texto            | `carry`      | Num caminho `slots` ou `nbt`, o estado do bloco novo. `carry` mantém a orientação, o eixo, a rotação e o alagamento do antigo onde o novo os tem; `named` dá-lhe o estado escrito em `toBlock`, onde um número depois do nome são os metadados, como em `mypack:iron_chest:2`. Um `toBlock` com número é sempre tomado tal como está escrito                                                                          |

**O que se mantém.** Cada item fica no mesmo número de ranhura, tal como a orientação, o nome personalizado e o bloqueio. Um destino com mais colunas mostra os mesmos itens por outra ordem, porque as ranhuras contam-se da esquerda para a direita e de cima para baixo. Uma tabela de saque definida no destino é ignorada num contentor que já tenha conteúdo.

**Como o segurar.** Segura o item na mão principal e clica com o botão direito no contentor. Um item na mão secundária só funciona ao agachar com a mão principal vazia.

**Melhorar um contentor transportado.** `fromItem` e `toItem` criam um caminho para um item contentor transportado em vez de um bloco colocado, escrito como nome do item e meta opcional, por exemplo `mypack:backpack:1`. Segura a melhoria na mão principal e o item contentor na mão secundária, ou usa-o numa ranhura do Baubles, e clica com o botão direito. Aponta para longe de qualquer bloco contentor, que fica com o clique para si. Enquanto a melhoria está em recarga, o contentor na mão secundária abre em vez disso. O item muda no próprio lugar e mantém o seu conteúdo, nome e encantamentos. Recusa-se quando o alvo tem menos slots ou quando o contentor está aberto. Um caminho define `fromBlock` e `toBlock`, ou `fromItem` e `toItem`.

Uma mesa de fabrico pode fazer a mesma melhoria sem código: uma receita com forma do contentor antigo e do kit dá o novo, e uma transferência nessa receita mantém os dados da pilha antiga, incluindo o conteúdo, no resultado:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Quando recusa.** O item fica guardado e a barra de ação diz porquê: contentor errado, destino mais pequeno, outra pessoa tem-no aberto, saque ainda não sorteado ou terreno que o jogador não pode alterar. Os baús vanilla e o armazenamento de outros mods abrem como habitualmente.

**Outro armazenamento.** Um caminho `slots` tira os itens pelo inventário e coloca-os no bloco novo, pelo que o bloco antigo pode ser uma arca vanilla, um barril ou o armazenamento de outro mod, e o novo também. Um caminho `nbt` leva os dados guardados tal como estão. Isso só é seguro entre dois blocos que guardam da mesma forma, por isso a melhoria experimenta primeiro o bloco novo e recusa se ele não guardasse o que recebe. As chaves que não têm efeito num caminho são indicadas no registo: `linked`, `fewerSlots`, `strict` e `state` num caminho `container`, `linked` e `fewerSlots` num caminho `nbt`.

**O que o jogador vê.** Uma recusa surge na barra de ação e o item fica guardado: «Alguém tem esse contentor aberto», «Dois blocos partilham este armazenamento» para uma arca dupla sem `linked: half`, e «Há algo lá dentro que não pode ser movido». A última aplica-se a um caminho estrito que encontra um fluido, a um bloco cujo conteúdo não pode ser todo retirado ou devolvido e a um destino que não consegue guardar o que lá estava. Um contentor cujo saque ainda não foi sorteado é recusado em qualquer caminho, a menos que `unopenedLoot` seja `carry`. Levar uma tabela pendente exige um destino que também guarde uma tabela de saque e, num caminho `slots`, um bloco que ainda não tenha itens.

**O que o registo diz.** Quando os itens carregam, o registo indica um caminho que nunca pode funcionar: um `fromBlock` ou `toBlock` que não é um contentor (num caminho `container`), um bloco que se transforma em si próprio, um `toBlock` com menos ranhuras (entre os contentores deste carregador), um bloco que não guarda nada, um bloco que são dois blocos e por isso nunca funciona, e um bloco desconhecido, que faz a entrada ser ignorada. Um caminho sem `fromBlock` ou sem `toBlock` é ignorado.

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

| Definição       | Tipo        | Predefinição                 | O que faz                                                                                                                                                                                         |
| --------------- | ----------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano    | `true`                       | `true`: desenha a parte que balança a partir de um ficheiro de modelo próprio e balança-a quando o sino toca. `false` desenha o sino inteiro a partir dos modelos do blockstate, sem nada animado |
| `sound`         | nome de som | `minecraft:block.note.bell`  | Tocado quando o sino toca. Vazio toca em silêncio                                                                                                                                                 |
| `resonateSound` | nome de som | `minecraft:block.note.chime` | Tocado quando o sino ressoa porque há invasores por perto. Vazio ressoa em silêncio                                                                                                               |

**Pende como o sino do próprio jogo a partir da 1.14.** Colocado sobre um bloco, fica de pé no chão, virado para o lado em que olhas; debaixo de um bloco, pende do teto; contra uma parede, pende dessa parede, e entre duas paredes quando o lado oposto também é sólido. Cai quando aquilo que o segura desaparece, e um sino entre duas paredes passa a sino de parede única quando uma delas desaparece. A sua caixa de colisão segue a do vanilla para cada um dos quatro casos, por isso `bounds` não é lido.

**O que o faz tocar.** Usar o lado do corpo, abaixo da viga: num sino de chão, nas duas faces que a viga atravessa; num sino de parede, nas duas faces junto à parede; num sino de teto, em qualquer lado. O topo, a base e qualquer coisa acima do corpo não fazem nada. Um sinal de redstone faz com que toque uma vez ao ligar-se, e uma flecha, uma bola de neve ou qualquer outro projétil faz com que toque ao atingir um lado que uma mão alcançaria. O corpo balança para longe do lado em que foi atingido durante dois segundos e meio; a redstone balança-o no sentido para onde o sino está virado.

**O que faz um toque.** Os aldeões num raio de 32 blocos ouvem-no e entram em casa durante quinze segundos, indo até à porta mais próxima que a sua aldeia conhece. Quando há um invasor num raio de 32 blocos, o sino ressoa um quarto de segundo após o toque, e dois segundos depois todos os invasores num raio de 48 blocos brilham durante três segundos, com partículas coloridas junto ao sino, no lado em que cada um se encontra. Um invasor é tudo o que uma [invasão](08-game-modes.md#invasões) enviou, além dos illagers e das bruxas do próprio jogo. Um sino deste tipo é um sino de aldeia para todos os ataques: toca a cada vaga que chega sem precisar de ser indicado no `bell` do ataque.

**Os modelos.** Um sino não tem a propriedade `blocks`, por isso o seu blockstate é indexado por `facing` e `attachment`. Com `swing` a `true`, esses modelos desenham apenas a estrutura, e a parte que balança é mais uma entrada chamada `body`, modelada no espaço do bloco onde repousa; inclina-se em torno do ponto situado meio bloco para dentro e três quartos de bloco para cima, como o do vanilla. A entrada `inventory` é o item, estrutura e corpo juntos. Com `swing` a `false` não há entrada `body`, e os quatro modelos de estrutura desenham também o sino.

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

| Definição          | Tipo                     | Predefinição                      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------------------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `activateSound`    | nome de som              | `minecraft:block.beacon.activate` | Toca junto da rota quando um jogador a adiciona à sua lista. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `travelSound`      | nome de som              | `minecraft:block.portal.travel`   | Toca nas duas pontas quando um jogador viaja. Vazio não toca nada                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `names`            | lista de textos          | vazio                             | Nomes das rotas colocadas. Cada uma escolhe um nome da lista consoante a sua posição, sempre o mesmo, a menos que tenha sido nomeada de outra forma. Com uma lista de um só nome, todas o recebem                                                                                                                                                                                                                                                                                                                        |
| `allow`            | lista de ids de dimensão | vazio                             | As únicas dimensões em que esta rota funciona e cujas rotas ela lista. Vazio permite todas as dimensões                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `deny`             | lista de ids de dimensão | vazio                             | Dimensões em que esta rota não funciona e cujas rotas ela não lista. Prevalece sobre `allow`                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `crossDimension`   | verdadeiro ou falso      | `true`                            | `true`: o menu lista rotas de todas as dimensões. `false`: o menu lista apenas as rotas da mesma dimensão                                                                                                                                                                                                                                                                                                                                                                                                                |
| `gate`             | nome de passagem         | vazio                             | Uma [passagem](06-the-world-2.md#passagens) que o jogador tem de ter aberto para ativar esta rota, abrir o menu dela e viajar até ela. Sem ela, a paragem aparece bloqueada. Indica a mesma passagem em todas as rotas de uma rede para bloquear a rede inteira. Vazio não exige nenhuma                                                                                                                                                                                                                                 |
| `network`          | texto                    | vazio                             | O grupo a que esta rota pertence. Uma rota só lista e só viaja para rotas da própria rede, e o menu omite as restantes. Vazio é a rede predefinida partilhada                                                                                                                                                                                                                                                                                                                                                            |
| `global`           | verdadeiro/falso/texto   | `false`                           | Com `true`, todos os jogadores veem esta rota no menu sem a ativar. Com `"toggle"`, ela mantém o seu `scope` e quem a colocou ou um operador pode trocá-la para global e de volta pelo menu, ver Trocar o âmbito. Caso contrário, o jogador vê apenas as que ativou                                                                                                                                                                                                                                                      |
| `scope`            | texto                    | `player`                          | Quem partilha as paragens: `player` guarda uma lista por jogador, `team` partilha o que um membro ativa com a equipa toda (uma equipa é um lado da pasta `<namespace>/teams` do pacote; os jogadores entram nele se constarem do seu `players`, com `/rdpl team join <nome>` a menos que o lado defina `joinable` como false, com `/rdpl team join` sozinho no menor lado com `balance`, ou pelo sorteio de `picks`, ver [Equipas](08-game-modes.md#quem-entra)), `global` como acima. Sem equipa vale uma lista pessoal |
| `tall`             | verdadeiro ou falso      | `false`                           | `true`: com dois blocos de altura, como uma porta. `false`: com um bloco de altura. Ver [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                                                                                                      |
| `facing`           | verdadeiro ou falso      | `false`                           | `true`: fica virada para o jogador que a coloca, e os viajantes chegam por esse lado. `false`: os viajantes chegam por qualquer lado livre. Ver [Altura e orientação](#altura-e-orientação)                                                                                                                                                                                                                                                                                                                              |
| `activateParticle` | nome de partícula        | vazio                             | Partículas mostradas na rota quando um jogador a adiciona à lista, como `minecraft:portal`. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                     |
| `travelParticle`   | nome de partícula        | vazio                             | Partículas mostradas onde o jogador parte e onde chega. Vazio não mostra nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `carry`            | objeto                   | nenhum                            | O que acompanha o jogador. Ver [Levar consigo](#levar-consigo)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `cost`             | objeto                   | grátis                            | Quanto custa uma viagem, ver as tabelas abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `menu`             | objeto                   | ver [Menu](#menu)                 | A ordem inicial do menu de viagem e os ícones dos seus botões, ver a tabela do menu abaixo                                                                                                                                                                                                                                                                                                                                                                                                                               |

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

O objeto `cost` tem uma entrada para cada tipo de preço, todas opcionais. Se faltarem todas, a viagem é grátis.

| Parte      | Cobra                                                    | Quando falta ao jogador                |
| ---------- | -------------------------------------------------------- | -------------------------------------- |
| `xp`       | Níveis de experiência, ou pontos com `points`            | A viagem é recusada                    |
| `item`     | Itens indicados por `id`, do inventário principal        | A viagem é recusada                    |
| `health`   | Meios corações, sem nunca deixar o jogador abaixo de um  | Cobra o que sobrar, nunca recusa       |
| `hunger`   | Pontos de fome                                           | Cobra o que sobrar, nunca recusa       |
| `cooldown` | Um número simples de segundos entre viagens, por jogador | A viagem é recusada até o tempo passar |

| Chave       | Tipo                | Predefinição | O que faz                                                                                                                                                    |
| ----------- | ------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `amount`    | número inteiro      | `0`          | Preço fixo de cada viagem                                                                                                                                    |
| `perBlocks` | número inteiro      | `0`          | Soma um por cada `perBlocks` blocos de distância iniciados. `0` não soma nada. Numa viagem entre dimensões, a distância conta como `0`                       |
| `dimension` | número inteiro      | `0`          | Somado quando a viagem atravessa dimensões                                                                                                                   |
| `max`       | número inteiro      | `0`          | Preço máximo desta parte. `0` significa sem limite                                                                                                           |
| `points`    | verdadeiro ou falso | `false`      | Só em `xp`. `true`: o preço é em pontos de experiência. `false`: o preço é em níveis                                                                         |
| `id`        | nome de item        | vazio        | Só em `item`. Nome de registo do item usado no pagamento                                                                                                     |
| `from`      | texto               | `inventory`  | Só `item`. `inventory` tira do inventário principal. `ender` tira também do baú de ender do jogador e dos blocos de armazenamento de ender que lhe pertencem |

**Espera.** A espera começa quando o jogador chega. É guardada no jogador como o momento do jogo em que a próxima viagem é permitida, pelo que sobrevive a um reinício, e a descrição de cada paragem mostra os segundos que faltam. `/rdplserver portway cooldown` define-a ou apaga-a.

### Usar uma rota

**Utilização.** Clicar com o botão direito numa rota adiciona a paragem (dimensão e posição) à lista própria desse jogador, guardada no jogador. Uma paragem já conhecida avisa que já está na lista. Depois abre-se o menu de viagem. O jogador que não abriu o `gate` da rota, ou que está numa dimensão que a rota exclui, é avisado e o menu fica fechado.

**Trocar o âmbito.** Numa rota com `"global": "toggle"`, o botão de âmbito na parte de baixo do menu troca só essa rota entre o próprio `scope` (`player` ou `team`) e global. Só o jogador que a colocou e os operadores veem o botão; uma rota que nenhum jogador colocou, como uma gerada pelo mundo, por um template de estrutura ou por `/setblock`, responde apenas aos operadores. O servidor verifica cada clique. A troca é gratuita e não tem tempo de espera. As listas guardam o que já aprenderam e não são copiadas nem limpas, e voltar ao âmbito original retira a rota da lista global. Os limites `allow`, `deny` e `crossDimension`, a `network`, a passagem e o custo continuam a valer para a paragem como antes. A escolha fica guardada na entidade de bloco da rota e não vem no item que ela deixa cair. `"toggle"` é ignorado com um aviso num item de rota e numa rota cujo `scope` já é `global`.

### Nomes das paragens

**Nomes.** Uma rota mostra o primeiro destes que tiver: um nome próprio, um nome de `names` ou a sua dimensão e posição. Tem nome próprio quando o item foi renomeado numa bigorna antes de ser colocado, ou quando um template de estrutura ou `/setblock` dá à sua entidade de bloco o texto `Name`. Um nome tirado de `names` nunca é guardado, pelo que editar a lista renomeia as rotas já colocadas. Não existe ecrã para renomear.

**Marcadores e gémeas.** Um nome de `names` pode conter `{biome}`, que passa a ser o nome do bioma em que a rota está, como `Dark Forest`. Quando duas paragens no menu de um jogador têm o mesmo nome, cada uma mostra a sua posição a seguir, como em `Portão Norte (12, 64, -30)`, e também a dimensão se estiverem em dimensões diferentes.

### Menu

**O menu.** Lista as paragens próprias do jogador, as globais e as da equipa numa só lista, na ordem que escolheu com o botão de ordenação: a mais próxima (primeiro as da dimensão atual, da mais próxima para a mais distante, depois as das outras dimensões por id), de A a Z pelo nome (as sem nome no fim, pela posição) ou a mais recente encontrada (as encontradas antes desta versão no fim). As paragens que `allow`, `deny` ou `crossDimension` excluem ficam de fora, e as de outra `network` também. Uma paragem cujo `gate`, ou cuja dimensão, é fechado por uma [passagem](06-the-world-2.md#passagens) que o jogador não abriu, aparece como uma barreira marcada como bloqueada, e escolhê-la mostra a recusa. A descrição de cada paragem indica quanto a viagem custaria a esse jogador e os segundos de espera que faltam.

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
| slots    | objeto       | ver abaixo            | Coluna da linha de baixo, de 0 a 8, de cada botão, pelas chaves `previous`, `sort`, `page`, `next` e `scope`. As predefinições são 0, 2, 4, 8 e 6 |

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
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` deixa a rota com dois blocos de altura, como uma porta. Para a colocar é preciso haver espaço por cima, coloca as duas metades, e partir qualquer uma remove as duas e larga uma única rota. A paragem é a metade de baixo, e usar a de cima equivale a usar a de baixo. `facing` vira-a para o jogador que a coloca, roda-a e espelha-a com um template de estrutura e faz os viajantes chegarem pelo lado para o qual está virada, a olhar na mesma direção.

O bloco guarda a orientação e a metade nos metadados, pelo que com qualquer uma das duas usa uma única variante, e as outras de `variants` são ignoradas. O seu blockstate é indexado por `blocks` como de costume, mais `facing` (`north`, `east`, `south`, `west`) onde tem orientação e `half` (`lower`, `upper`) onde é alta. Um template de estrutura guarda as duas metades de uma rota alta, tal como faz com uma porta. Um pacote que traz o próprio blockstate para uma rota alta também precisa de uma variante `inventory` nele para o item, uma vez que o item usa essa variante e o RDPL não deriva nenhum modelo de item do blockstate de um pacote.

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
| `bind`    | verdadeiro ou falso | `false`      | `true`: o item fica ligado a uma só rota em vez de abrir o menu. `false`: o item abre o menu             |

O objeto `portway` aceita também as chaves de uma rota em bloco que valem para uma viagem: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` e `travelParticle`. Sem `bind`, usar o item abre o menu com todas as paragens da rede dele. Não há rota onde estar, pelo que nada aparece como aqui, e as distâncias contam a partir do jogador. O menu fecha-se se o item sair dessa mão. Com `bind`, usar o item de cócoras numa rota da rede dele que o jogador conhece, ou numa global, e cujo `gate` ele abriu, liga o item a ela, e a descrição mostra o nome. Usar o item no ar viaja então até à rota ligada com todas as verificações que o menu faz. Um item sem ligação avisa isso. Se a rota ligada desapareceu, a ligação é desfeita e a paragem é esquecida.

## Modelos, blockstates e texturas

*blocos e itens*

Definir um bloco ou item regista-o. O seu *aspeto* continua a ser um conjunto normal de ficheiros de assets, nas mesmas pastas e no mesmo formato que o Minecraft já usa, sob o teu próprio namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Dar nome às variantes

*modelos, blockstates e texturas*

Todos os blocos com mais de uma variante ganham uma propriedade chamada `blocks`, e os seus valores são os nomes das variantes da definição. Assim, um ficheiro de bloco que regista `ruby_ore` e `deep_ruby_ore` precisa de um blockstate com essas duas variantes:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Um bloco com uma única variante também mantém a propriedade `blocks`, por isso a sua chave continua a ser `blocks=<name>`, mas apenas nos tipos que têm essa propriedade. Doze tipos gastam todos os seus metadados na forma, têm uma variante e não trazem a propriedade `blocks`, por isso são indexados apenas pelas suas próprias propriedades. [Blockstates por tipo](#blockstates-por-tipo) diz qual é qual.

Quando o bloco tem propriedades próprias, estas são unidas por vírgulas pela ordem em que o estado as lista: `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Um bloco de escadas não tem a propriedade `blocks`, por isso é indexado por `facing=east,half=bottom,shape=straight` e mais nada. Duas propriedades ficam de fora de propósito: a propriedade de variante própria de um muro e o `check_decay` e o `decayable` de um bloco de folhas, pelo que as folhas precisam apenas de `blocks=ruby_leaves`. Um estandarte não tem qualquer propriedade de variante e é indexado por `rotation=0` até `15` quando está de pé, ou por `facing=north` numa parede, o que [Estandartes](#estandartes) explica.

### Blockstates por tipo

*modelos, blockstates e texturas*

Duas coisas decidem o que um ficheiro de blockstate tem de conter: se o tipo traz a propriedade `blocks` e quais as propriedades próprias que tem.

| Tipo                      | Regista                                          | Propriedades do blockstate                                                                                                          | Variantes |
| ------------------------- | ------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------- | --------- |
| `basic`, `ore`, `falling` | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `container`               | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `flower`                  | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `portal`                  | um bloco                                         | `blocks`                                                                                                                            | 16        |
| `portway`                 | um bloco                                         | `blocks`, mais `facing` se o bloco definir `facing`, e `half` (`lower`, `upper`) se definir `tall`                                  | 1         |
| `fence`, `pane`           | um bloco                                         | `blocks`, `north`, `east`, `south`, `west`                                                                                          | 16        |
| `wall`                    | um bloco                                         | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                    | 16        |
| `slab`                    | dois, `<name>` e `<name>_double`                 | a meia laje `blocks` e `half`; a dupla apenas `blocks`                                                                              | 8         |
| `log`, `pillar`           | um bloco                                         | `blocks`, `axis`, que é `x`, `y`, `z` ou `none`                                                                                     | 4         |
| `carpet`                  | um bloco                                         | `blocks`; o modelo é o `block/carpet` do vanilla, com a textura chamada `wool`                                                      | 16        |
| `leaves`                  | um bloco                                         | `blocks`                                                                                                                            | 4         |
| `stairs`                  | um bloco                                         | `facing`, `half`, `shape`                                                                                                           | 1         |
| `door`                    | um bloco                                         | `facing`, `half`, `hinge`, `open`                                                                                                   | 1         |
| `trapdoor`                | um bloco                                         | `facing`, `half`, `open`                                                                                                            | 1         |
| `fence_gate`              | um bloco                                         | `facing`, `in_wall`, `open`                                                                                                         | 1         |
| `banner`                  | dois, `<name>` e `<name>_wall`                   | `rotation` de pé, `0` a `15`; o de parede `facing`                                                                                  | 1         |
| `ladder`, `torch`         | um bloco                                         | `facing`, e uma tocha acrescenta `up` às quatro paredes                                                                             | 1         |
| `bell`                    | um bloco                                         | `facing` e `attachment`, que é `floor`, `ceiling`, `single_wall` ou `double_wall`, mais uma entrada `body` para a parte que balança | 1         |
| `crop`                    | um bloco                                         | `age`, sempre de `0` a `7`, diga o que disser `maxAge`                                                                              | 1         |
| `crop` com `tall`         | `<name>` e `<name>_part1` até `_part<parts - 1>` | `age`, sempre de `0` a `7`, em todos os blocos                                                                                      | 1         |
| `flower` com `tall`       | `<name>` e `<name>_part1` até `_part<parts - 1>` | `blocks` em todos os blocos                                                                                                         | 16        |
| `cane`                    | um bloco                                         | `age`, de `0` a `15`                                                                                                                | 1         |
| `sapling`                 | um bloco                                         | `stage`, de `0` até menos um do que `stages`                                                                                        | 1         |
| `vine`                    | um bloco                                         | `up`, `north`, `east`, `south`, `west`, e apenas multipart                                                                          | 1         |

Quatro propriedades são descartadas por ti, por isso escreve as chaves sem elas: `powered` em portas e portões, `variant` em muros, e `check_decay` e `decayable` em folhas.

Uma plantação mantém os oito valores de `age` do vanilla, seja qual for o `maxAge`, já que `maxAge` apenas decide até onde cresce, pelo que o seu blockstate escreve sempre `age=0` até `age=7`.

Dois tipos registam um segundo bloco. O `<name>_double` de uma laje precisa de um blockstate próprio, indexado por `blocks` sem `half`, e nunca recebe um item próprio. O `<name>_wall` de um estandarte está explicado em [Estandartes](#estandartes).

**Vine é o único tipo que não pode usar o formato Forge**, já que `forge_marker` não suporta multipart; por isso o seu blockstate é uma lista `multipart` simples do vanilla, com a textura embutida no modelo.

**O formato Forge é mais curto, e é o que o pacote de exemplo usa.** Um blockstate do vanilla escreve cada combinação como uma chave própria, o que para escadas dá quarenta. Com `"forge_marker": 1` o ficheiro lista cada propriedade uma vez e o jogo combina-as, pelo que os mesmos quarenta estados passam a onze entradas:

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

`defaults` é fundido em cada entrada, um nome de modelo simples como `stairs` significa `minecraft:block/stairs`, e `inventory` é o modelo que o item na tua mão usa. Os três modelos pai das escadas, `stairs`, `inner_stairs` e `outer_stairs`, aceitam as texturas `bottom`, `top` e `side`.

**Os tipos de ligação acrescentam um submodelo por lado.** Uma cerca, painel ou muro tem um booleano por direção, e um `true` cola outro modelo ao poste em vez de o substituir:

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

Os restantes aceitam um único modelo pai. `cube_all` aceita um `all` e é o que um bloco `basic`, `ore`, `falling` ou `leaves` quer. `cube_column` aceita um `end` e um `side`, o que serve a um `log`, rodado por `axis`. `cross` aceita um `cross` e é o que um `flower`, `cane` ou `sapling` quer; um `crop` usa os seus próprios modelos por fase. Uma laje precisa de dois modelos próprios, uma metade inferior e uma superior, já que é desenhada como uma forma e não como um cubo.

**O pacote de exemplo é a referência prática.** O [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) traz uma definição, um blockstate e modelos para cada tipo da tabela acima, nos formatos do vanilla e do Forge, por isso uma forma que não seja óbvia é mais rápida de copiar do que de descobrir.

### Modelos de itens

*modelos, blockstates e texturas*

Por predefinição o item usa o que o blockstate der para essa variante, por isso não é preciso mais nada. Definir `"itemModel": "item"` no bloco faz com que procure antes um ficheiro próprio, em `models/item/<block>/<variant>.json`.

Os itens funcionam sempre da segunda forma, porque todos os itens de pacote têm subtipos:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

O caminho é o nome de registo do item, seguido do nome da variante.

Os fluidos não precisam de qualquer modelo; é gerado um a partir das texturas `still` e `flow`.

### Portas, alçapões e portões de cerca

*modelos, blockstates e texturas*

Os três gastam todos os seus metadados na forma que assumem, por isso cada um é uma única variante, e cada um tem algumas coisas que vale a pena saber antes de escreveres os ficheiros.

**Não trazem a propriedade `blocks`**, por isso os seus blockstates são indexados apenas pela forma: `facing=east,half=lower,hinge=left,open=false` para uma porta, `facing=north,half=bottom,open=false` para um alçapão, `facing=south,in_wall=false,open=false` para um portão. São 32 chaves, 16 e 16.

**`powered` fica de fora das portas e dos portões.** Ambos a têm realmente, e ambos duplicariam os seus blockstates por causa de um eixo que não muda nada de visível. É descartada por ti, tal como o jogo a descarta das suas próprias portas e portões, por isso escreve as chaves sem ela. Os alçapões nunca a tiveram.

**Aponta os modelos para os modelos pai que aceitam texturas**, não para os do vanilla já prontos:

| Tipo         | Modelos pai                                                                                          |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Uma porta aceita duas texturas, `bottom` e `top`; as outras duas aceitam uma, `texture`. Os dois modelos de topo da porta recorrem a `bottom` para revestir a aresta superior, por isso declara as duas nos quatro ficheiros, mesmo que os de topo pareçam precisar de só uma. As variantes de portão querem `"uvlock": true`, tal como as do próprio jogo.

**As suas texturas usam todos os píxeis, e é esta que apanha as pessoas de surpresa.** As faces largas de uma porta são mapeadas como `[0, 0, 16, 16]`, a imagem inteira, e as suas arestas estreitas, o topo e a base saem do mesmo quadrado: colunas 0 a 3 para os lados, 13 a 16 para o topo e a base. Um alçapão é igual, com as faces planas a ocuparem a imagem inteira e as quatro bordas tiradas das linhas 13 a 16.

Por isso, não deixes margem vazia. Se limpares algumas colunas numa aresta, a pensar que a forma é mais estreita do que o ficheiro, abres uma fenda de lado a lado no meio da face e perdes por completo o topo e a base. Desenha antes a moldura ou os montantes nesses píxeis de aresta, e eles aparecem como acabamento nas arestas do próprio bloco.

**Os seus itens variam consoante o tipo.** O de uma porta é um sprite plano, `item/generated` sobre o seu próprio `textures/items/<name>.png`, já que uma porta na mão é desenhada como uma imagem e não como uma forma. Os de um alçapão e de um portão herdam antes um modelo de bloco, a metade inferior e o portão fechado, que é o que o jogo faz com os seus.

Os três aceitam o `material` que lhes deres. Um portão é construído sobre um bloco que se fixa em madeira, por isso este mod repõe o material para o teu ao registá-lo, e um portão de pedra é minerado com uma picareta como a pedra que diz ser.

### Estandartes

*modelos, blockstates e texturas*

Um estandarte é o único tipo em que a forma do bloco e a forma do modelo se separam, por isso vale a pena detalhá-lo por inteiro.

**Regista dois blocos.** Uma definição dá o estandarte de pé com o teu nome e um segundo bloco chamado `<name>_wall` para o pendurado. Ambos precisam de um blockstate; só o de pé recebe um item, e esse item decide qual dos dois coloca: de pé quando clicas no topo de um bloco e de parede quando clicas num lado. Nunca colocas o bloco de parede diretamente e ele não precisa de um item próprio.

**O de pé precisa de um blockstate Forge.** A sua propriedade é `rotation`, indo de `0` a `15`, porque um estandarte roda em dezasseis avos e não em quartos. Um blockstate do vanilla não consegue exprimir isso: o seu `y` passa por `ModelRotation`, que só aceita 0, 90, 180 e 270 e lança um erro com qualquer outro valor. O formato do Forge aceita qualquer ângulo, por isso as dezasseis entradas são escritas como uma transformação:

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

…e assim por diante até `15`, cada uma `-22.5` graus mais à frente. O sinal coincide com o dos estandartes do próprio jogo, que rodam por menos a rotação. Constrói o modelo virado para sul, já que é para aí que fica a apontar um estandarte colocado por um jogador a olhar para sul. O bloco de parede é um blockstate normal do vanilla, com as quatro entradas `facing` habituais em 0, 90, 180 e 270, já que não tem nada de fracionário.

**Um pacote portado da linha moderna recebe estes ficheiros escritos para si.** Quando um estandarte da linha moderna não tem um blockstate de 1.12.2, o port gera o de pé, com as dezasseis entradas `rotation` mostradas acima, um blockstate `<name>_wall` com as quatro entradas `facing`, e um modelo de item plano a partir da textura do estandarte, e regista-o no log do port. Um blockstate que envias tu próprio fica como está.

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

**Não tem cores nem padrões.** Um estandarte de pacote não tem entidade de bloco, por isso nada guarda a lista de camadas que os estandartes do vanilla mantêm na sua. O desenho é a textura, tal como o aspeto de uma porta é a sua textura, e uma definição é um estandarte. Tingi-lo ou empilhar padrões nele está fora do alcance de um pacote.

**Usa o `material` que lhe deres.** O bloco em que se baseia fixa-se em madeira, por isso este mod repõe o material para o teu ao registá-lo, e um estandarte de pedra é minerado com uma picareta como a pedra que diz ser.

### Texturas escritas como mapas de píxeis

*modelos, blockstates e texturas*

Uma textura pode ser um ficheiro JSON em vez de um PNG. Coloca-o onde iria o PNG, com `.json` no fim do nome inteiro, de modo que `textures/blocks/panel.png.json` responde a todos os pedidos de `textures/blocks/panel.png`. Mais nada muda: os modelos apontam para `mypack:blocks/panel` como sempre, e o atlas, os mipmaps e um `.mcmeta` de animação funcionam, porque o que o jogo recebe continua a ser um PNG. As camadas comprimidas são mapas de píxeis que o RDPL gera em memória a partir da textura base, e um PNG do pacote no caminho de textura da camada substitui o gerado.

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

| Chave     | Obrigatório     | Valor                    | Predefinição | O que faz                                                                    |
| --------- | --------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------- |
| `size`    | sim, ou herdado | `widthxheight`           |              | Quantos píxeis de largura e de altura                                        |
| `rows`    | sim, ou herdado | lista de textos          |              | Um texto por fila de píxeis, um carácter por píxel, de cima para baixo       |
| `palette` | sim, ou herdado | objeto                   |              | Um carácter para uma cor, `#RRGGBB` ou `#AARRGGBB`                           |
| `extends` | não             | outro mapa de píxeis     |              | O mapa de que este parte                                                     |
| `tint`    | não             | objeto com `from` e `to` |              | Recolore tudo o que foi herdado ao longo de uma rampa entre duas cores       |
| `notes`   | não             | objeto                   |              | Um carácter para uma linha a dizer para que serve, herdada e nunca desenhada |

**Não há nome para declarar.** O caminho do próprio ficheiro é o seu nome, exatamente como o de um PNG, por isso um mapa em `assets/mypack/textures/blocks/panel.png.json` é `mypack:blocks/panel` num modelo, e um mapa em `assets/mypack/textures/items/gem.png.json` é `mypack:items/gem` num modelo de item. Nada aponta para um mapa de píxeis de forma especial; um bloco ou item indica a sua textura como sempre fez e nunca fica a saber qual dos dois recebeu. Isto significa também que as pastas de blocos e de itens continuam separadas, como para os PNG: `textures/blocks/gem.png.json` e `textures/items/gem.png.json` são duas texturas diferentes e ficam em cache como dois ficheiros diferentes.

**Qualquer tamanho que queiras**, até 4096 por lado, e os dois lados não têm de coincidir. `16x16` é uma face de bloco normal, `16x32` é o tipo de tira alta que a metade de uma porta ou uma animação pede. O tamanho é verificado e não adivinhado: dá uma fila por linha de píxeis e um carácter por píxel na largura, ou o mapa é recusado e o registo indica a fila e o que encontrou. Um carácter sem cor na paleta fica transparente, por isso `.` ou um espaço é um buraco.

**Os moldes são o objetivo.** `extends` indica outro mapa de píxeis, como `namespace:path` ou um caminho simples no mesmo pacote, e o ficheiro que o estende herda o seu `size`, as suas `rows` e a sua `palette`. O que ele próprio indicar prevalece, e não precisa de indicar tudo, por isso uma variante inteira pode ser um punhado de cores:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Isso é uma segunda textura completa: a mesma forma em purpur, e se a forma for redesenhada no molde, todas as variantes a acompanham. Em alternativa, uma variante pode dar as suas próprias `rows` e manter a paleta do molde, que é o caminho inverso: as mesmas cores com outro padrão. A herança vai até oito níveis, um ciclo é detetado e comunicado, e um mapa que indica um molde que ninguém fornece é comunicado em vez de desenhado em branco.

**Qual de duas texturas é o molde** é decidido por qual delas tem mais distinções, não por qual foi desenhada primeiro. Uma variante dá uma cor a cada carácter, por isso todos os píxeis a que o molde chama o mesmo carácter saem da mesma cor na variante. Um minério desenhado sobre pedra, por isso, não pode herdar as `rows` da pedra: a pedra chama pedra simples às posições das manchas, e nada do que uma variante possa escrever divide um carácter em dois. Inverte e funciona. Deixa o minério ser o molde, de modo que os tons da pedra e os do minério tenham cada um caracteres próprios, e um segundo minério custa quatro cores:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Uma variante que realmente queira um padrão diferente dá as suas próprias `rows`, como acima, e depois herda apenas a paleta. Vale a pena quando as cores são o essencial e a forma é incidental; quando a forma é o essencial, põe a forma no molde e deixa as variantes indicarem cores.

**Um molde não precisa de ser uma textura.** Um mapa só é entregue ao jogo quando o seu caminho termina em `.png`, por isso um molde em `textures/blocks/ore_template.json` é invisível para o jogo e existe unicamente para ser estendido, enquanto um em `textures/blocks/ore_template.png.json` responderia também a pedidos de `ore_template.png`. Dá a uma forma partilhada um nome sem o `.png` e nada poderá pedi-la por acidente.

**Um molde pode ser uma imagem real em vez de um mapa.** Aponta `extends` para um PNG que qualquer pacote ou o próprio jogo forneça e a paleta muda de significado: as chaves passam a ser as cores que já estão nessa imagem, e os valores, as cores a pôr no seu lugar. Nada é traçado e nenhuma `rows` é escrita, por isso um pacote pode recolorir uma textura do vanilla ou de um mod onde ela está:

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

Isto é um minério de rubi na própria pedra do vanilla: os quatro tons das manchas são trocados e todos os outros píxeis ficam como estavam. Uma cor que a imagem não contenha simplesmente nunca corresponde, e o tamanho vem da imagem a menos que indiques um, que então tem de coincidir.

`extends` dá preferência a um mapa de píxeis: procura primeiro o mapa nesse caminho e só recorre à imagem quando nenhum pacote fornece um. Um nome que não seja nenhum dos dois é comunicado em vez de desenhado em branco. Construir sobre uma imagem é trabalho do lado do cliente, já que são os recursos do próprio jogo a ser lidos, por isso um servidor dedicado nunca o faz.

**Um molde pode ser tingido em vez de repintado.** `tint` indica duas cores e recolore tudo o que o mapa herda ao longo da rampa entre elas. O brilho de cada cor herdada é o seu lugar nessa rampa: o preto cai em `from`, o branco cai em `to` e cada tom intermédio é misturado em proporção. A transparência não é tocada. Isto faz de um molde em escala de cinzentos mais duas cores uma variante completa:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` pode ser omitido, caso em que é preto e o tint passa a ser uma multiplicação normal, com a mesma forma de um `tintindex` no momento de renderizar. A diferença é que este é desenhado uma vez no PNG e fica em cache, por isso não custa nada por fotograma e chega a uma textura que nada tinge, mas também não consegue seguir um bioma como `grass` ou `foliage` conseguem.

O molde continua a ser um mapa normal: abre-o, olha para ele, e é desenhado no cinzento que é. Ambas as cores aceitam `#RRGGBB`, `#AARRGGBB` ou um `0x` à frente, e um valor que não seja nenhum deles deixa o mapa por desenhar em vez de o desenhar na cor errada. Um tint é herdado como tudo o resto e o primeiro da cadeia prevalece, por isso o tint próprio de uma variante prevalece sobre o do mapa que ela estende. Funciona também num molde de imagem, onde corre depois das trocas de cor da paleta.

**Um tint é uma rampa entre duas cores**, por isso só serve para uma textura cujos tons se situem numa. Uma forma com duas regiões sem relação, a pedra de um minério contra as manchas, não é esse caso e pede que a paleta seja escrita por extenso.

**Saber o que significam os caracteres de um molde** é a parte incómoda de estender um, e é para isso que serve o bloco `notes` acima: um carácter para uma linha curta, herdada do mesmo modo que a paleta e nunca desenhada. Descreve os caracteres de um molde e quem o estender saberá quais substituir.

`/rdpl pixelmap <namespace:path>` indica então no que um mapa realmente resultou, o que é a forma fiável de escrever uma variante sem abrir todos os ficheiros da cadeia:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Cada carácter é listado com a sua cor, quantos píxeis cobre, que ficheiro da cadeia o definiu e para que esse ficheiro diz que serve. O caminho pode ser dado de forma curta, `mypack:blocks/panel`, ou por completo. Um carácter que mostra 0 píxeis é um que a paleta indica e as filas nunca usam, o que costuma ser um erro de escrita numa fila.

**As imagens desenhadas ficam guardadas em disco** em `rdploader/pixelmap-cache`, numa pasta por namespace e com o nome da textura seguido de um hash da sua origem. O hash cobre a cadeia inteira, o próprio mapa e todos os moldes acima dele, por isso editar um molde muda o carimbo de todas as variantes que herdam dele e todas são redesenhadas. Quando um mapa é redesenhado, os seus ficheiros mais antigos são varridos.

A pasta também é percorrida sempre que os pacotes são examinados, e qualquer imagem cujo mapa já nenhum pacote fornece é apagada, juntamente com qualquer pasta que fique vazia. Muda o nome a uma textura, remove um pacote, apaga um mapa, e a sua imagem em cache vai com ele em vez de ficar lá para sempre. Apagar a pasta inteira não custa nada além do tempo de as desenhar de novo, e é ignorada quando os pacotes são examinados, por isso nunca é confundida com um pacote.

Um PNG ganha sempre. Se existirem `panel.png` e `panel.png.json`, o PNG é entregue e o mapa nunca é desenhado, por isso uma textura gerada pode ser substituída mais tarde por uma pintada sem mudar nada do que aponta para ela.

**Ninguém tem de escrever estes ficheiros à mão.** O repositório traz scripts para todo o processo de ida e volta em [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap): `png_to_pixelmap.py` transforma um PNG num mapa, `convert_pack.py` faz isso a todas as texturas que um pacote contém, e `verify_pack.py` desenha os mapas de um pacote convertido e compara-os com os PNG de onde vieram, de modo que se possa confiar numa conversão antes de pôr os originais de lado.

### Armadilhas que vale a pena conhecer

*modelos, blockstates e texturas*

**Um blockstate que indica um modelo simples do vanilla herda também as texturas do vanilla.** `normal_torch`, `ladder`, `wooden_door_*` e `wheat_stage*` trazem todos as suas próprias texturas, por isso um bloco que aponta para um deles recebe o aspeto do vanilla, não importa o que ponhas no blockstate. Modelos pai como `cube_all`, `cross` e `block/crop` tiram as suas texturas do blockstate e comportam-se bem, tal como os modelos pai de porta, alçapão e portão listados em [Portas, alçapões e portões de cerca](#portas-alçapões-e-portões-de-cerca).

**`forge_marker: 1` não suporta multipart.** Um blockstate de vine tem de ser multipart simples do vanilla, com as texturas embutidas no modelo em vez de passadas de fora.

**Os nomes vêm do ficheiro de idioma, e um bloco quer DOIS.** Um bloco ou item mostra uma chave em bruto até que `lang/en_us.lang` lhe dê um nome. O item que seguras e colocas é indexado pelo nome de registo do bloco com a variante a seguir, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, e esse é o que a maioria dos pacotes recorda. O BLOCO em si é indexado apenas pelo nome de registo, `tile.mypack:ruby_ore.name=Ruby Ore`, e é isso que lê tudo o que pergunta o nome ao bloco colocado, como a barra de título do ecrã de um contentor. Escreve os dois, ou o item aparece certo na tua mão enquanto o ecrã que ele abre fica com o título em branco.

**Os tipos de variante única nomeiam-se duas vezes.** Um bloco que pode ter várias variantes é indexado apenas pelo nome de registo, como acima. Um bloco cujos metadados vão todos para a forma acrescenta a seguir o nome da variante, por isso uma porta definida em `blocks/my_door.json` com uma variante chamada `my_door` é `tile.mypack:my_door.my_door.name=My Door`. Isto aplica-se a `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` e `vine`. Onde um tipo destes tem um item próprio, como uma porta e um estandarte têm, quer a mesma chave outra vez sob `item.` em vez de `tile.`.

## Fazer o vanilla tratar bem o teu bloco

*blocos e itens*

O vanilla verifica os seus próprios blocos por identidade numa dúzia de sítios, por isso um bloco de pacote que devia obviamente funcionar muitas vezes não funciona. Duas chaves resolvem isso.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** lista os tipos de planta do Forge que o teu bloco suporta, para que rebentos, plantações e flores possam ser plantados nele.

**`behavesAs`** faz o vanilla tratar o teu bloco como um dos seus:

| Valor     | O que faz                                                                                                               |
| --------- | ----------------------------------------------------------------------------------------------------------------------- |
| `till`    | Uma enxada transforma-o em terra de cultivo                                                                             |
| `path`    | Uma pá transforma-o em caminho de relva                                                                                 |
| `bush`    | Flores, erva e rebentos podem ser plantados nele e permanecem nele, como na terra. O mesmo que `plains` em `plantTypes` |
| `animals` | Os animais fazem spawn nele sob luz, como na relva                                                                      |

### Escudos contra spawn e meteorologia

Um bloco pode impedir que mobs apareçam à sua volta, manter a meteorologia longe do chão em redor, ou as duas coisas.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** interrompe o spawn natural num cubo à volta do bloco, `radius` blocos em todas as direções, incluindo para cima e para baixo. Os spawners, os ovos de spawn, os comandos e a reprodução continuam a funcionar. Actua assim que o bloco é colocado e pára quando é partido.

| Chave      | Valor                       | Padrão    | O que faz                                                                                                |
| ---------- | --------------------------- | --------- | -------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 a 128                     | 32        | Até onde o bloco chega                                                                                   |
| `mobs`     | `hostile`, `passive`, `all` | `hostile` | Que mobs são interrompidos: monstros, todos os outros, ou ambos                                          |
| `entities` | lista de ids de entidades   | nenhum    | Interrompe apenas estes, ainda dentro de `mobs`. Um id desconhecido é registado no log e deixado de fora |

**`blocksWeather`** mantém a chuva e a neve fora de cada coluna dentro de `radius` blocos de largura, a qualquer altura. Não se acumula neve ali, nem a sazonal, a água não congela, os caldeirões não se enchem e os raios não caem. Os jogadores com RDPL não veem chuva ou neve a cair ali e não ouvem a chuva. A neve que já está no chão continua a derreter. Uma dimensão com o seu próprio renderizador de meteorologia continua a desenhar ali a chuva.

| Chave    | Valor   | Padrão | O que faz                         |
| -------- | ------- | ------ | --------------------------------- |
| `radius` | 1 a 128 | 32     | Quantos blocos de largura alcança |

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](02-how-packs-work.md) · [Seguinte →](03-blocks-and-items-2.md)
