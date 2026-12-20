[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)

# Outros mods

## Integração com o Blast Plaster

*outros mods*

`<namespace>/blastplaster/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

O Blast Plaster trata do comportamento pós-explosão: reparação de crateras bloco a bloco, abate de árvores inteiras, controlo de itens largados. Por si só lê uma config global. Quando conduzido por um pacote, responde **por dimensão**, e o pacote traz a decisão em vez de pedir aos jogadores que editem uma config. Sem ficheiros de pacote, ou sem o Blast Plaster instalado, nada aqui faz nada, e a pasta é ignorada com uma linha no registo.

As chaves escritas no topo do ficheiro aplicam-se em todo o lado; um bloco `dimensions` substitui-as para uma dimensão pelo id. Tudo o que um pacote nunca indica mantém o que a própria config do Blast Plaster diz, de modo que um pacote define as poucas que lhe interessam e deixa as restantes em paz.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` é o interruptor principal: `HEAL` restaura a cratera ao longo do tempo, `EJECT_DROPS` deixa o buraco e larga cerca de um terço dos blocos (comportamento do vanilla), `VISUAL_TOSS` deixa o buraco e não larga nada. Quando conduzido por um pacote, a predefinição é `EJECT_DROPS` (não o `HEAL` do Blast Plaster), pelo que uma instalação sem configuração se comporta como o vanilla.

| Chave                                                                                                       | Valor                                | O que faz                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | O que acontece depois do estrondo                                                                                                                                                                                                                                                                               |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true ou false                        | `true`: essas explosões são tratadas. `false`: são deixadas em paz                                                                                                                                                                                                                                              |
| `processPlayerIgnitedTNT`                                                                                   | true ou false                        | `true`: o TNT que um jogador acendeu é tratado com os restantes. `false`: fica de fora                                                                                                                                                                                                                          |
| `customEntitiesToHeal`                                                                                      | lista de nomes de entidades          | Explosões de outros mods, indicadas como `modid:entity`                                                                                                                                                                                                                                                         |
| `healFullTrees`                                                                                             | true ou false                        | `true`: uma árvore cortada por uma explosão é levada ou restaurada por inteiro. `false`: é cortada a direito                                                                                                                                                                                                    |
| `maxTreeSize`                                                                                               | número                               | O máximo de blocos que uma árvore pode reclamar antes de ser deixada em paz                                                                                                                                                                                                                                     |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Quanto tempo antes de a reparação começar, e quão irregular é o seu ritmo                                                                                                                                                                                                                                       |
| `overrideBlocks`                                                                                            | true ou false                        | `true`: a reparação sobrescreve o que entretanto foi construído no buraco. `false`: a reparação deixa isso em paz                                                                                                                                                                                               |
| `enableFakeTossedBlocks`                                                                                    | true ou false                        | `true`: os destroços voam da explosão. `false`: não voa destroço nenhum                                                                                                                                                                                                                                         |
| `enableExplosionFlash`                                                                                      | true ou false                        | `true`: o clarão brilhante no momento da explosão. `false`: sem clarão                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Quanto tempo dura o clarão, quão intensamente arde, quantas partículas lança e quantas vezes pulsa                                                                                                                                                                                                              |
| `enableExplosionSmoke`                                                                                      | true ou false                        | `true`: a coluna de fumo que se segue. `false`: sem fumo                                                                                                                                                                                                                                                        |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Quanto tempo o fumo persiste e quão espesso se ergue                                                                                                                                                                                                                                                            |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true ou false                        | `playerTNTAlwaysDrops` `true`: o TNT de um jogador deixa sempre itens reais e remove os blocos, seja qual for o modo de explosão; `false`: segue o modo. `playerTNTDropFullBlocks` `true`: os itens largados são os blocos inteiros, como com toque de seda; `false`: os itens normais do bloco                 |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true ou false                        | `enableDropSuppression` `true`: nos modos de reparação e de lançamento nenhum item solto (sementes, paus, trepadeiras) nasce de uma explosão; `false`: podem nascer. `dtSpecialDrops` `true`: os blocos do Dynamic Trees largam o tronco simples da árvore e paus; `false`: os itens completos do Dynamic Trees |
| `preventMobDrops`                                                                                           | true ou false                        | `true`: os mobs mortos por uma explosão não largam nada. `false`: largam na mesma                                                                                                                                                                                                                               |
| `blockConversions`                                                                                          | lista de regras                      | Em que um bloco explodido se transforma em vez de voltar como era, de modo que uma construção se desgasta um passo por explosão                                                                                                                                                                                 |

`blockConversions` decide em que se transforma um bloco explodido em vez de voltar como era. Uma regra lê-se `<source>=<result>[@chance]`: a origem é um id de bloco, ou uma tag de bloco com um `#` à frente; o resultado é um id de bloco, ou `nothing` para deixar o espaço vazio; a probabilidade vai de 0.0 a 1.0 e é 1.0 por predefinição. Ganha a primeira regra que coincidir, pelo que as regras específicas vão acima das gerais, e um bloco que já é o resultado de alguma regra nunca é convertido outra vez: uma parede perde um passo por explosão em vez de se desgastar até nada.

**Aspeto totalmente vanilla:** `EJECT_DROPS` mais `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops`, todos `false`. Cada chave pode ser definida por dimensão.

**Os clientes vanilla** não veem nada de invulgar. O clarão é a única funcionalidade que coloca um bloco, pelo que com `vanillaClients` definido como `true` é forçado a `false`; tudo o resto são partículas e itens que um cliente simples entende.

Não são chaves de pacote: o registo de depuração do Blast Plaster e o seu emparelhamento de tronco para folhas (a identificação de árvores tem de ser uma única resposta em todo o jogo). Ambos ficam na config do próprio Blast Plaster.

## Ficheiros de visualizador de receitas

*outros mods*

`data/<namespace>/viewer/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros somam-se. Um ficheiro de visualizador molda o que o visualizador de receitas mostra sem mudar o jogo: acrescenta páginas de descrição, oculta itens, fluidos, receitas e categorias inteiras, acrescenta pilhas de itens, distingue variantes de um item, indica catalisadores e reúne itens em grupos. Funciona com o JEI, o REI e o EMI, e não faz nada sem um deles; a tabela depois das chaves indica o que cada visualizador lê.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Chave              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, namespaces ou opções `config:` que têm de estar presentes, como em todos os ficheiros do pacote                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `info`             | Cada entrada lista `items` e um `text`. O texto é uma chave de idioma, traduzida a partir de `assets/<namespace>/lang` do pacote quando a página é apresentada. Um item escrito como `#nome` representa todos os itens dessa tag de itens                                                                                                                                                                                                                                                                                 |
| `hide_recipes`     | As chaves de um seletor de receitas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) ocultam receitas de fabrico pelo id; as outras receitas são ocultadas pela sua categoria. `types` lista ids como `minecraft:fuel` e oculta cada um deles com as suas receitas; a tabela depois das chaves indica que tipo de id cada visualizador aceita. Um id que nenhum plugin carregado regista é registado no log e a categoria continua a ser mostrada como antes                             |
| `add_items`        | Pilhas de itens acrescentadas à lista de itens, escritas como um id de item com `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`; o NBT passa a ser dados do item, e as chaves que o jogo não tem componente para ficam como dados personalizados. O JEI mostra uma entrada por item, pelo que uma pilha que só difere do item simples pelos dados personalizados aparece apenas quando `subtypes` indica essas chaves para o seu item. Um item desconhecido é registado no log e ignorado                        |
| `hide_items`       | Itens ocultos da lista de itens. Os nomes escrevem-se como no `names` de um ficheiro desativado, e `#nome` aceita uma tag de item. Os itens continuam no jogo                                                                                                                                                                                                                                                                                                                                                             |
| `hide_fluids`      | Fluidos ocultos do JEI, pelo id do fluido, como `minecraft:lava`; um nome sem namespace é lido como `minecraft`. Um nome que não é um fluido registado é registado no log e ignorado                                                                                                                                                                                                                                                                                                                                      |
| `subtypes`         | Um objeto de id de item para uma lista de chaves de dados personalizados de topo. As pilhas desse item cujos valores indicados diferem ganham entradas próprias e consultas de receitas próprias no JEI                                                                                                                                                                                                                                                                                                                   |
| `catalysts`        | Cada entrada indica um id de `category` do JEI e os `items` mostrados como catalisadores dessa categoria, para que a página de receitas da categoria os mostre e uma pesquisa por eles encontre a categoria                                                                                                                                                                                                                                                                                                               |
| `groups`           | Cada entrada tem um `id`, um `name` que é uma chave de idioma, e `items` escritos como em `hide_items`. O REI mostra-os como entradas recolhíveis na lista de itens. O JEI e o EMI não têm API para grupos de itens, por isso um ficheiro que os lista é registado no log e os grupos não são mostrados                                                                                                                                                                                                                   |
| `remove_catalysts` | Cada entrada indica um id de `category` do JEI, ou do próprio visualizador como `minecraft:smelting`, e os `items` retirados dos seus catalisadores, sejam quais forem os mods que os acrescentaram; a categoria mantém-se. Os nomes escrevem-se como em `hide_items`. Um id que nenhum plugin regista não corresponde a nada                                                                                                                                                                                             |
| `hide_info`        | Itens escritos como em `hide_items`. Cada página de descrição na categoria de informação do JEI que liste um deles fica escondida, seja qual for o mod que a acrescentou                                                                                                                                                                                                                                                                                                                                                  |
| `category_order`   | Ids de categorias, do JEI ou do próprio visualizador como `minecraft:smelting`. As categorias indicadas vêm primeiro, nessa ordem, e as restantes seguem na sua ordem habitual. Os ficheiros acumulam-se por ordem de carregamento                                                                                                                                                                                                                                                                                        |
| `add_fluids`       | Fluidos acrescentados à lista de ingredientes pelo id do fluido, como `minecraft:water`, 1000 mB cada. Um nome sem namespace é lido como `minecraft`. Um id que não é um fluido registado é registado no log e ignorado                                                                                                                                                                                                                                                                                                   |
| `add_ingredients`  | Cada entrada tem um `type` e `entries`. O tipo é um campo estático do JEI escrito `package.Classe.CAMPO`, como `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, ou um id de tipo de entrada do REI ou do EMI, como `minecraft:item` ou `minecraft:fluid`. As entradas são ids de registo, com um `*` final para um prefixo. Traz de volta apenas o que um ficheiro do visualizador escondeu no mesmo carregamento, nunca o que outro mod escondeu; um tipo ou entrada que não é encontrado é registado no log e ignorado |
| `hide_ingredients` | Mesmas entradas que `add_ingredients`; os ingredientes correspondentes ficam escondidos do visualizador. Os ingredientes continuam no jogo. Um tipo de fluido do JEI é `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` com o id de cada fluido, como `minecraft:lava`                                                                                                                                                                                                                                                   |

O que cada visualizador lê:

| Chave              | JEI                                          | REI                                                                                                                                                            | EMI                                                                                                                                      |
| ------------------ | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `hide_recipes`     | sim, `types` aceita ids de categorias do JEI | sim, `types` aceita ids de tipos de receita ou ids de categorias do REI; um id de vanilla do JEI como `minecraft:fuel` passa a `minecraft:plugins/fuel` do REI | sim, para receitas do gestor de receitas do jogo, pelas chaves do seletor ou por `types`; `types` aceita também ids de categorias do EMI |
| `add_items`        | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `hide_items`       | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `hide_fluids`      | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `subtypes`         | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `catalysts`        | sim                                          | sim                                                                                                                                                            | sim, `category` aceita um id de categoria do EMI                                                                                         |
| `groups`           | não                                          | sim, como entradas recolhíveis                                                                                                                                 | não, registado no log como não suportado                                                                                                 |
| `remove_catalysts` | sim                                          | sim                                                                                                                                                            | sim, aplicado depois de todos os plugins terem registado, por isso uma bancada que um mod acrescente mais tarde fica                     |
| `hide_info`        | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `category_order`   | sim                                          | sim, colocado à frente na ordem de categorias do REI para a sessão; o REI só a grava na sua configuração quando o REI grava                                    | sim                                                                                                                                      |
| `add_fluids`       | sim                                          | sim                                                                                                                                                            | sim                                                                                                                                      |
| `add_ingredients`  | igual a `hide_ingredients`                   | igual a `hide_ingredients`; um acrescento prevalece sobre uma ocultação da mesma entrada                                                                       | igual a `hide_ingredients`                                                                                                               |
| `hide_ingredients` | sim                                          | sim, tipo `minecraft:item` ou `minecraft:fluid` ou qualquer id de tipo de entrada do REI                                                                       | sim para itens e fluidos; qualquer outro tipo é registado no log e ignorado                                                              |

Os ficheiros são lidos sempre que o visualizador de receitas arranca, pelo que uma alteração só aparece depois de o visualizador reiniciar.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)
