[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-2.md) · [Próximo →](11-reference.md)

# Outros mods

## Universal Tweaks

*outros mods*

O Universal Tweaks se sobrepõe a vários dos ajustes vanilla deste mod. Onde se sobrepõem, este mod recua (registrado a cada vez, nomeando o que foi pulado) em vez de ter dois mods editando o mesmo método.

| O que se sobrepõe           | Quando este mod dá lugar                             |
| --------------------------- | ---------------------------------------------------- |
| `promptLeafDecay`           | O Universal Tweaks está com `Fast Leaf Decay` ligado |
| `lenientPaths`              | O Universal Tweaks está com `Lenient Paths` ligado   |
| `cactusMaxHeight`           | O Universal Tweaks está instalado                    |
| `caneMaxHeight`             | O Universal Tweaks está instalado                    |
| Retorno do portal do Nether | O Universal Tweaks está instalado                    |

Os dois primeiros leem os próprios interruptores do Universal Tweaks em `config/Universal Tweaks - Tweaks.cfg`, então desligar um ali devolve essa tarefa a este mod. O par de alturas não tem tal interruptor para ler, apenas `Cactus Size` e `Sugar Cane Size`, então este mod recua sempre que o Universal Tweaks está presente e você define a altura lá.

**Retorno do portal do Nether**: este mod registra onde você entrou no Nether e o devolve ali, em vez da busca pelo portal mais próximo do vanilla. O Universal Tweaks tem seu próprio tratamento, então isso é pulado por completo quando ele está instalado.

**Nada disso toca um pacote.** Tudo acima diz respeito a cactos, cana, folhas, caminhos e portais do próprio Minecraft. Os blocos que seu pacote define carregam o próprio comportamento, e os portais de pacote em `portals/*.json` são um sistema à parte que o Universal Tweaks nunca vê.

## Mo' Villages

*outros mods*

O Mo' Villages adiciona biomas de vilas e troca os materiais das vilas — duas coisas que os pacotes também podem definir. Ao contrário das sobreposições com o Universal Tweaks, aqui o pacote fica com a última palavra.

| O que se sobrepõe             | O que acontece                                                                                                                                                                                     |
| ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` para vilas | O Mo' Villages define seu próprio espaçamento a partir de `villageDistance` depois que este mod já pediu. Se um pacote nomeou um espaçamento, este mod devolve o seu número e avisa uma vez no log |
| `villageBlocks`               | O Mo' Villages troca os materiais das vilas por bioma e marca a troca como final. O mapa de um pacote é aplicado depois disso, então o pacote vence                                                |
| `structureBiomes` para vilas  | O Mo' Villages adiciona seus biomas à lista do próprio jogo. A whitelist de um pacote ainda decide o que sobrevive                                                                                 |

Nada aqui precisa ser ligado. Se um pacote não indica espaçamento nem mapa de blocos, o Mo' Villages fica livre para fazer o que quiser.

Duas coisas que vale saber quando ambos estão instalados. O Mo' Villages também define `minTownSeparation`, que não faz absolutamente nada na 1.12: o campo é escrito uma vez e nunca lido, nem pelo jogo nem por este mod. E os blocos de uma vila são decididos por bioma pelo Mo' Villages antes de `villageBlocks` rodar, então mapear tanto o bloco original quanto o bloco para o qual o Mo' Villages o trocou cobre uma vila de qualquer jeito, `minecraft:cobblestone=...` e `minecraft:brick_block=...` juntos.

## CoFH World

*outros mods*

Mods que exigem o CoFH World carregam sem ele, pois a exigência é removida automaticamente, exceto os mods que realmente chamam sua API e travariam.

A geração própria deles então não acontece, porque o CoFH World é quem lê seus `assets/<modid>/world/*.json`. Espera-se que um pacote cubra isso.

Na falta disso, `readCofhWorldFiles` lê esses arquivos direto dos jars dos mods e os gera por meio deste mod. Vem como `false` por padrão, e recua quando o CoFH World de verdade está instalado, que então gera normalmente. Todo gerador e distribuição do CoFH que produz algo é convertido, mapeado nas formas e dispersões acima. As formas são a geometria própria deste mod, então um lago ou um pináculo não ficará idêntico. Listas ponderadas de estruturas, tabelas de rotação e espelhamento, listas de blocos ignorados e o afunilamento das estalagmites são todos levados para o mundo. O afunilamento é reproduzido pela forma e não por fórmula, então o contorno de um pináculo fica próximo, mas não idêntico.

Traduzir os arquivos para um pacote é o caminho suportado, e a única forma de mudar o que eles geram.

## Lost Cities

*outros mods*

O Lost Cities substitui o gerador do overworld por um próprio, então qualquer coisa ligada ao gerador comum deixaria de funcionar em seus mundos. Uma compatibilidade que só é carregada quando o Lost Cities está instalado traz três coisas para esses mundos:

- `generatorOptions` molda o terreno entre e sob as cidades. O Lost Cities lê apenas as configurações de ruído, então nível do solo, nível da água, cavernas, lagos e os interruptores de estruturas saem de seus próprios perfis, e `seaLevel` não faz nada em seus mundos; o resumo no log diz isso. `terrainWorldTypes` o controla como qualquer outro tipo, comparado como `lostcities`.
- Um mundo void funciona, inclusive o que uma lista de biomas totalmente bloqueada traz. Cidades e terreno somem, e a plataforma e o spawn se comportam como em qualquer lugar.
- O `stoneBlock` de um bioma de pacote substitui a pedra sob ele, em todo tipo de paisagem que o Lost Cities tem: normal, flutuante, espaço e caverna.

As cidades em si não cabem a este mod mudar. Quão grandes e comuns são, de que são feitos os edifícios, nível do solo e da água, tudo isso fica nos próprios arquivos de perfil do Lost Cities em `config/lostcities`, e o JSON de seus edifícios passa pela sua própria configuração `assets` no mesmo lugar. Um pacote que distribui um mundo Lost Cities distribui esses arquivos junto, da mesma forma que distribui a configuração de qualquer outro mod.

`worldType` definido como `lostcities` faz de todo mundo novo um mundo Lost Cities, da mesma forma que o faz `biomesop` ou `realistic`. Forçar um tipo descarta as configurações que o mundo traria, então o mundo cai no perfil padrão do Lost Cities, e `defaultProfile` em `config/lostcities/general.cfg` nomeia qual é. No sentido contrário, um pacote que força um tipo diferente tira o Lost Cities de um jogador que o escolheu, então um pacote que pretende deixar essa escolha aberta adiciona `lostcities` a `worldTypeExceptions`.

Todo o resto nunca passou pelo gerador e funciona como em qualquer lugar: worldgen do pacote, bloqueio de minérios e biomas, espaçamento de estruturas e spawners, bedrock plana, retrogen, pré-geração, e suas duas tabelas de saque de baús sobrescrevem e injetam como quaisquer outras.

## Integração com Blast Plaster

*outros mods*

`<namespace>/blastplaster/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se empilham.

O Blast Plaster (uma dependência deste mod) cuida do comportamento pós-explosão: curar crateras bloco a bloco, derrubada que reconhece a árvore inteira, controle de drops. Sozinho, ele lê uma única config global. Conduzido por um pacote, responde **por dimensão**, e o pacote entrega a decisão em vez de pedir que os jogadores editem uma config. A derrubada de árvores das vilas também reutiliza sua geometria de árvores, e é por isso que uma árvore sobre uma estrada nova cai inteira. Sem arquivos de pacote, o Blast Plaster se comporta exatamente como se estivesse instalado sozinho.

As chaves escritas no topo do arquivo valem em toda parte; um bloco `dimensions` as sobrescreve para uma dimensão por id. Tudo o que um pacote nunca nomeia mantém o que a própria config do Blast Plaster diz, então um pacote define o punhado que lhe interessa e deixa o resto em paz.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` é o interruptor principal: `HEAL` restaura a cratera com o tempo, `EJECT_DROPS` deixa o buraco e solta cerca de um terço dos blocos (comportamento vanilla), `VISUAL_TOSS` deixa o buraco e não solta nada. Quando conduzido por um pacote, o padrão é `EJECT_DROPS` (e não o `HEAL` do Blast Plaster), então uma instalação sem configuração se comporta como o vanilla.

| Chave                                                                                                       | Valor                                | O que faz                                                                                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | O que acontece depois do estrondo                                                                                                                                                                                                                                                                                            |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true ou false                        | `true`: essas explosões são tratadas. `false`: são deixadas de lado                                                                                                                                                                                                                                                          |
| `processPlayerIgnitedTNT`                                                                                   | true ou false                        | `true`: o TNT que um jogador acendeu é tratado junto com o resto. `false`: ele é deixado de lado                                                                                                                                                                                                                             |
| `customEntitiesToHeal`                                                                                      | lista de nomes de entidades          | Explosões de outros mods, nomeadas como `modid:entity`                                                                                                                                                                                                                                                                       |
| `healFullTrees`                                                                                             | true ou false                        | `true`: uma árvore atingida por uma explosão é levada ou restaurada inteira. `false`: ela é cortada no meio                                                                                                                                                                                                                  |
| `maxTreeSize`                                                                                               | número                               | O máximo de blocos que uma árvore pode reivindicar antes de ser deixada em paz                                                                                                                                                                                                                                               |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Quanto tempo antes de a restauração começar, e quão irregular é o seu ritmo                                                                                                                                                                                                                                                  |
| `overrideBlocks`                                                                                            | true ou false                        | `true`: a restauração sobrescreve o que foi construído no buraco desde então. `false`: a restauração deixa o que foi construído ali no lugar                                                                                                                                                                                 |
| `enableFakeTossedBlocks`                                                                                    | true ou false                        | `true`: os destroços que voam da explosão. `false`: nenhum destroço voa da explosão                                                                                                                                                                                                                                          |
| `enableExplosionFlash`                                                                                      | true ou false                        | `true`: o clarão forte no instante da explosão. `false`: sem clarão                                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Quanto dura o clarão, quão forte ele brilha, quantas partículas lança e quantas vezes pulsa                                                                                                                                                                                                                                  |
| `enableExplosionSmoke`                                                                                      | true ou false                        | `true`: a coluna de fumaça depois. `false`: sem fumaça                                                                                                                                                                                                                                                                       |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Quanto tempo a fumaça persiste e quão densa fica                                                                                                                                                                                                                                                                             |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true ou false                        | `playerTNTAlwaysDrops` `true`: o TNT de um jogador sempre larga itens reais e remove os blocos, qualquer que seja o modo da explosão; `false`: ele segue o modo. `playerTNTDropFullBlocks` `true`: esses drops são os blocos inteiros, como com toque de seda; `false`: os drops normais dos blocos                          |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true ou false                        | `enableDropSuppression` `true`: nos modos de cura e de lançamento nenhum item perdido (sementes, gravetos, trepadeiras) nasce de uma explosão; `false`: eles podem nascer. `dtSpecialDrops` `true`: os blocos do Dynamic Trees largam o tronco e os gravetos simples da árvore; `false`: os itens completos do Dynamic Trees |
| `preventMobDrops`                                                                                           | true ou false                        | `true`: mobs mortos por uma explosão não largam itens. `false`: eles ainda largam itens                                                                                                                                                                                                                                      |
| `blockConversions`                                                                                          | lista de regras                      | No que um bloco destruído se transforma em vez de voltar como era, de modo que uma construção se desgasta um passo por explosão                                                                                                                                                                                              |

`blockConversions` decide no que um bloco destruído se transforma em vez de voltar como era. Uma regra se lê `<source>=<result>[@chance]`: a origem é um id de bloco, um id de bloco com meta (`minecraft:log:1`), ou um nome do dicionário de minérios com um `#` na frente; o resultado é um id de bloco, um id de bloco com meta, ou `nothing` para deixar o espaço vazio; a chance vai de 0.0 a 1.0 e o padrão é 1.0. A primeira regra que corresponde vence, então as regras específicas vão acima das amplas, e um bloco que já é o resultado de alguma regra nunca é convertido de novo — uma parede perde um passo por explosão em vez de se desgastar até não sobrar nada.

**Aparência totalmente vanilla:** `EJECT_DROPS` mais `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops`, todos como `false`. Cada chave pode ser definida por dimensão.

**Clientes vanilla** não veem nada de incomum. O clarão é o único recurso que coloca um bloco, então com `vanillaClients` definido como `true` ele é forçado a desligar; todo o resto são partículas e itens que um cliente comum entende.

Não são chaves de pacote: o log de depuração do Blast Plaster e o seu pareamento tronco-folha (a identificação de árvores deve ter uma única resposta em todo o jogo). Ambos permanecem na própria config do Blast Plaster.

## Materiais do Tinkers' Construct

*outros mods*

`<namespace>/tinker_materials/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um arquivo adiciona materiais ao Tinkers' Construct, ou à sua build Antique, e é lido na inicialização antes de o Tinkers terminar de carregar, então a moldagem de peças e as receitas do fundidor que o Tinkers monta a partir do fluido de um material o incluem. Arquivos com um `requires` que não é atendido são pulados.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

Chaves de nível superior:

| Chave             | Significado                                                                                                                                |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | Ids de mod que precisam estar carregados, como em todo arquivo de conteúdo                                                                 |
| `removeMaterials` | Ids de material a remover do Tinkers. Roda primeiro no arquivo, então um arquivo pode remover um material e adicionar outro com o mesmo id |
| `materials`       | Materiais novos, abaixo. Um id que já existe é pulado com erro; use `edits` para ele                                                       |
| `edits`           | Mudanças em materiais que já existem, abaixo. Roda depois de `materials`                                                                   |

Chaves de uma entrada de `materials`:

| Chave               | Significado                                                                                                                                                                    |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `id`                | Minúsculas, sem espaços. Obrigatória                                                                                                                                           |
| `color`             | Cor como `#RRGGBB`. Padrão branco                                                                                                                                              |
| `displayName`       | Nome mostrado no jogo. Sem ele, o Tinkers procura `material.<id>.name` em um arquivo de idioma                                                                                 |
| `craftable`         | `true` deixa o material ser feito na bancada de peças a partir dos seus itens. Padrão `false`                                                                                  |
| `fluid`             | Nome de fluido registrado; o material fica fundível. Um fluido desconhecido pula o material                                                                                    |
| `ore`               | Nome do dicionário de minérios do lingote; também o item representativo                                                                                                        |
| `repair`            | Lista de itens de reparo. Cada um tem `ore` ou `item` (com `meta` opcional), `needed` (itens consumidos, padrão 1) e `matched` (lingotes de valor de reparo que dão, padrão 1) |
| `shard`             | `{"item": "mod:name", "meta": 0}`, o item devolvido como caco (vale meio lingote)                                                                                              |
| `traits`            | Ids de traços existentes, adicionados como traços padrão                                                                                                                       |
| Blocos de atributos | Listados abaixo                                                                                                                                                                |

Os blocos de atributos são usados em `materials` e `edits`. Em uma edição, um campo omitido mantém o valor atual do material; em um material novo, ele assume o padrão.

| Chave                    | Campos (padrão)                                                                                                                                                                                                                            |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                             |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                         |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                           |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                           |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                           |
| `projectile`             | `{}`; marca o material como utilizável para cabeças de projétil. Um atributo de cabeça o adiciona por conta própria                                                                                                                        |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                          |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                         |
| `core`, `plates`, `trim` | Atributos do Construct's Armory: `core` `durability` (1.0) e `defense` (0.0); `plates` `modifier` (1.0), `durability` (0.0), `toughness` (0.0); `trim` `durability` (0.0). Pulados com erro quando o Construct's Armory não está carregado |

Chaves de uma entrada de `edits`:

| Chave               | Significado                                                                                                  |
| ------------------- | ------------------------------------------------------------------------------------------------------------ |
| `id`                | Um material existente. Um id desconhecido pula a entrada. Obrigatória                                        |
| Blocos de atributos | Substituem aquele bloco; campos omitidos ficam como estão. Um atributo que o material não tinha é adicionado |
| `traits`            | Ids de traços existentes a adicionar como traços padrão                                                      |
| `removeTraits`      | Ids de traços a remover do material, de todas as listas de atributos                                         |

As edições rodam na inicialização da RDPL. O Construct's Armory adiciona os seus traços de armadura aos materiais vanilla na própria inicialização, então remover um desses pode não pegar; os atributos de armadura não são afetados.

A RDPL não adiciona receita de fusão no fundidor para o lingote; o Tinkers monta a moldagem da peça a partir do próprio fluido. Com `vanillaClients` definido como `true`, nada daqui é registrado, como com qualquer outro conteúdo que se soma ao jogo.

Linhas de log:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` e `Loaded N Tinkers material removal(s)` quando todos os arquivos são lidos.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

Deixadas de fora:

| Item                                | Motivo                                                                                                                               |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| Definir um traço novo               | Um traço do Tinkers é código Java (uma subclasse de `ModifierTrait`), então não pode ser dado. Um material usa traços que já existem |
| Materiais ocultos                   | O Tinkers descarta materiais ocultos no fim do post-init, a menos que uma integração do Tinkers os mostre, e uma integração é código |
| Função de localizador               | É uma função de script; `displayName` cobre um nome fixo                                                                             |
| Remover um traço de todo o registro | Só a remoção de um material é dado                                                                                                   |

## Tipos de infusão do Mekanism

*outros mods*

`<namespace>/infusion_types/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um arquivo adiciona tipos de infusão ao Mekanism, os tipos de infusão que o Infusor Metalúrgico aceita, e pode fazer de itens uma fonte de um deles. Os tipos são registrados na inicialização, antes de as texturas de bloco serem montadas no atlas, então o ícone é pego do pacote sem nenhum outro passo. As pontes de receita do próprio mod alcançam então o novo tipo pelo seu nome, como `mekanism:metallurgic_infuser` faz por meio de `infuse`.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Chave      | Obrigatória | Valor            | Padrão | O que faz                                                                                                                                                                                               |
| ---------- | ----------- | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de texto   | nenhum | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes                                                                                                                       |
| `remove`   | não         | lista de texto   | nenhum | Nomes de tipos de infusão existentes a remover, escritos exatamente como o Mekanism os nomeia. Roda antes de `types`, então um arquivo pode remover um tipo e adicionar outro com o mesmo nome          |
| `name`     | sim         | texto            | nenhum | O nome do tipo. Um nome que o Mekanism já tem é registrado no log e pulado                                                                                                                              |
| `texture`  | sim         | local de recurso | nenhum | O ícone, como o caminho sob `textures/`. `mypack:blocks/infuse/sapphire` é `assets/mypack/textures/blocks/infuse/sapphire.png`, uma imagem de 16 por 16. Só o cliente precisa dela                      |
| `items`    | não         | lista de objetos | nenhum | Itens que contam como esta infusão. Cada um tem um `item`, escrito como nas outras pastas do pacote, e uma `amount` de 1 ou mais. Um item ou quantidade ruim é registrado no log e aquele item é pulado |

O nome do tipo no jogo é a chave de idioma `infuse.<nome>`, que o arquivo de idioma do pacote define. Um servidor também precisa do arquivo, já que uma máquina ou item salvo nomeia o seu tipo e o Mekanism procura esse nome ao carregar. Um erro em um tipo é registrado no log e não para os outros. Um nome em `remove` que o Mekanism não tem é registrado no log como `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it`, e uma remoção que falha como `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

## Mods de túmulos

*outros mods*

Nenhuma configuração necessária. Os itens de `player_loot` se juntam aos drops comuns da morte antes que qualquer mod de túmulo os leia, então acabam no túmulo junto com o inventário — funciona com Gravestone, GraveStone Mod, Corail Tombstone e qualquer outro que leia a lista de drops da morte. Por entrada, `dropLoose` contorna a lista de drops, de modo que os itens ficam no chão para quem matou em vez de irem para o túmulo. Chaves e a ressalva de `dropLoose`: [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores).

## Arquivos de visualizador de receitas

*outros mods*

`<namespace>/viewer/*.json` (cliente RDPL)

O nome do arquivo fica a seu critério, só a pasta importa, e vários arquivos se somam. Um arquivo de visualizador controla o que o visualizador de receitas mostra, sem mudar o jogo: acrescenta páginas de descrição, esconde itens, fluidos, receitas e categorias inteiras, adiciona pilhas de itens, diferencia variantes de um item e define catalisadores. Sem o JEI ele não faz nada; o Had Enough Items aceita plugins do JEI, então ele também lê os arquivos.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| Chave              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, namespaces ou opções `config:` que precisam estar presentes, como em todo arquivo de pacote                                                                                                                                                                                                                                                                                                                                                                                                         |
| `info`             | Cada entrada lista `items` e um `text`. O texto é uma chave de idioma, traduzida a partir de `assets/<namespace>/lang` do pacote quando a página é desenhada. Um item escrito como `#nome` é todo item daquele dicionário de minérios                                                                                                                                                                                                                                                                     |
| `hide_recipes`     | As chaves de um seletor de receitas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) escondem receitas de criação pelo id; o JEI só informa o id das receitas de criação, então as demais são escondidas pela categoria. `types` lista ids de categoria do JEI, como `minecraft.fuel` nesta linha, e esconde cada uma delas com as suas receitas. Um id que nenhum plugin carregado registra é registrado no log e a categoria continua aparecendo como antes                     |
| `add_items`        | Pilhas de itens adicionadas à lista de itens, escritas como um id de item com um `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`. O JEI mostra uma entrada por item, então uma pilha que difere do item simples apenas pelo NBT só aparece quando `subtypes` nomeia essas chaves NBT para o seu item. Um item desconhecido é registrado no log e ignorado                                                                                                                                        |
| `hide_items`       | Itens escondidos da lista de itens. Os nomes são escritos como no `names` de um arquivo `.disabled`, e `#name` aceita um nome de dicionário de minérios. Os itens continuam existindo no jogo                                                                                                                                                                                                                                                                                                             |
| `hide_fluids`      | Fluidos escondidos do JEI, pelo nome do fluido, como `lava`. Um nome que não é um fluido registrado é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                        |
| `subtypes`         | Um objeto que vai do id de um item a uma lista de chaves NBT de primeiro nível. Pilhas desse item cujos valores listados diferem ganham entradas próprias e buscas de receita próprias no JEI                                                                                                                                                                                                                                                                                                             |
| `catalysts`        | Cada entrada nomeia um id de `category` do JEI e os `items` mostrados como catalisadores, para que a página de receitas dessa categoria os mostre e uma busca por eles encontre a categoria                                                                                                                                                                                                                                                                                                               |
| `remove_catalysts` | Cada entrada nomeia um id de `category` do JEI e os `items` retirados dos seus catalisadores, de qualquer mod que os tenha adicionado; a categoria continua. Os nomes são escritos como em `hide_items`. Um id que nenhum plugin registra não casa com nada                                                                                                                                                                                                                                               |
| `hide_info`        | Itens escritos como em `hide_items`. Cada página de descrição na categoria `jei.information` do JEI que lista um deles é escondida, qualquer que seja o mod que a adicionou                                                                                                                                                                                                                                                                                                                               |
| `category_order`   | Ids de categoria do JEI. As categorias listadas vêm primeiro, nessa ordem, e as demais seguem na ordem habitual. Os arquivos se somam na ordem de carregamento                                                                                                                                                                                                                                                                                                                                            |
| `add_fluids`       | Fluidos adicionados à lista de ingredientes do JEI, pelo nome do fluido, 1000 mB cada. Um nome que não é um fluido registrado é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                              |
| `add_ingredients`  | Para tipos de ingrediente que não são itens nem fluidos. Cada entrada tem um `type`, o campo estático do `IIngredientType` de um mod escrito `package.Class.FIELD` (por exemplo `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), e `entries`, os ids únicos do JEI dos ingredientes, com um `*` no fim para um prefixo. Ele traz de volta ingredientes registrados que estavam escondidos; não cria os que o JEI nunca registrou. Um tipo ou entrada que não é encontrado é registrado no log e ignorado |
| `hide_ingredients` | Mesmas entradas de `add_ingredients`; os ingredientes que casam são escondidos do JEI. Os ingredientes continuam existindo no jogo. Também oculta fluidos, com o tipo `mezz.jei.api.ingredients.VanillaTypes.FLUID` e o id JEI de cada fluido, `fluid:` seguido do nome, como `fluid:lava`                                                                                                                                                                                                                |
| `groups`           | O JEI não tem API para grupos de itens, então um arquivo que os lista é registrado no log uma vez por recarregamento e os grupos não são mostrados                                                                                                                                                                                                                                                                                                                                                        |

`/rdpl reload` lê os arquivos de novo, porque o JEI reinicia sempre que os recursos são recarregados; F3+T faz o mesmo.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-2.md) · [Próximo →](11-reference.md)
