[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-2.md) · [Próximo →](11-reference.md)

# Outros mods

## Integração com Blast Plaster

*outros mods*

`<namespace>/blastplaster/*.json`

O nome do arquivo é de sua escolha, apenas a pasta é lida, e vários arquivos se acumulam.

O Blast Plaster cuida do comportamento pós-explosão: cura de crateras bloco a bloco, derrubada de árvores consciente da árvore inteira, controle de drops. Sozinho, ele lê uma única config global. Conduzido por um pacote, responde **por dimensão**, e o pacote entrega a decisão em vez de pedir aos jogadores que editem uma config. Sem arquivos de pacote, ou sem o Blast Plaster instalado, nada aqui faz coisa alguma, e a pasta é ignorada com uma linha no log.

As chaves escritas no topo do arquivo valem em toda parte; um bloco `dimensions` as substitui para uma dimensão, por id. Tudo que um pacote nunca nomeia mantém o que a própria config do Blast Plaster diz, então um pacote define o punhado que lhe importa e deixa o resto em paz.

Todas as chaves, mostradas de uma vez. Um arquivo de verdade escreve só as de que precisa.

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

`explosionMode` é a chave principal: `HEAL` restaura a cratera com o tempo, `EJECT_DROPS` deixa o buraco e solta cerca de um terço dos blocos (comportamento vanilla), `VISUAL_TOSS` deixa o buraco e não solta nada. Quando conduzido por um pacote, o padrão é `EJECT_DROPS` (não o `HEAL` do Blast Plaster), de modo que uma instalação sem configuração se comporta como o vanilla.

| Chave                                                                                                       | Valor                                | O que faz                                                                                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | O que acontece depois do estrondo                                                                                                                                                                                                                                                                                            |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true ou false                        | `true`: essas explosões são tratadas. `false`: são deixadas de lado                                                                                                                                                                                                                                                          |
| `processPlayerIgnitedTNT`                                                                                   | true ou false                        | `true`: o TNT que um jogador acendeu é tratado junto com o resto. `false`: ele é deixado de lado                                                                                                                                                                                                                             |
| `customEntitiesToHeal`                                                                                      | lista de nomes de entidades          | Explosões de outros mods, nomeadas como `modid:entity`                                                                                                                                                                                                                                                                       |
| `healFullTrees`                                                                                             | true ou false                        | `true`: uma árvore atingida por uma explosão é levada ou restaurada inteira. `false`: ela é cortada no meio                                                                                                                                                                                                                  |
| `maxTreeSize`                                                                                               | número                               | O máximo de blocos que uma árvore pode reivindicar antes de ser deixada em paz                                                                                                                                                                                                                                               |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Quanto tempo antes de a restauração começar, e quão irregular é o seu ritmo                                                                                                                                                                                                                                                  |
| `overrideBlocks`                                                                                            | true ou false                        | `true`: a restauração sobrescreve o que foi construído no buraco desde então. `false`: a restauração deixa isso como está                                                                                                                                                                                                    |
| `enableFakeTossedBlocks`                                                                                    | true ou false                        | `true`: os destroços voam da explosão. `false`: nenhum destroço voa para fora                                                                                                                                                                                                                                                |
| `enableExplosionFlash`                                                                                      | true ou false                        | `true`: o clarão forte no instante da explosão. `false`: sem clarão                                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Quanto o clarão dura, quão forte ele brilha, quantas partículas lança e quantas vezes pulsa                                                                                                                                                                                                                                  |
| `enableExplosionSmoke`                                                                                      | true ou false                        | `true`: a coluna de fumaça depois. `false`: sem fumaça                                                                                                                                                                                                                                                                       |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Quanto a fumaça permanece e quão densa ela fica                                                                                                                                                                                                                                                                              |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true ou false                        | `playerTNTAlwaysDrops` `true`: o TNT de um jogador sempre larga itens reais e remove os blocos, qualquer que seja o modo da explosão; `false`: ele segue o modo. `playerTNTDropFullBlocks` `true`: esses drops são os blocos inteiros, como com toque de seda; `false`: os drops normais dos blocos                          |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true ou false                        | `enableDropSuppression` `true`: nos modos de cura e de lançamento nenhum item perdido (sementes, gravetos, trepadeiras) nasce de uma explosão; `false`: eles podem nascer. `dtSpecialDrops` `true`: os blocos do Dynamic Trees largam o tronco e os gravetos simples da árvore; `false`: os itens completos do Dynamic Trees |
| `preventMobDrops`                                                                                           | true ou false                        | `true`: mobs mortos por uma explosão não largam nada. `false`: eles ainda largam itens                                                                                                                                                                                                                                       |
| `blockConversions`                                                                                          | lista de regras                      | Em que um bloco atingido se transforma em vez de voltar como era, de modo que uma construção se desgasta um passo por explosão                                                                                                                                                                                               |

`blockConversions` decide em que um bloco atingido se transforma em vez de voltar como era. Uma regra se lê `<source>=<result>[@chance]`: a origem é um id de bloco, ou uma tag de bloco com um `#` na frente; o resultado é um id de bloco, ou `nothing` para deixar o espaço vazio; a chance vai de 0.0 a 1.0 e o padrão é 1.0. A primeira regra que coincide vence, então as regras específicas vão acima das amplas, e um bloco que já é o resultado de alguma regra nunca é convertido de novo — uma parede cede um passo por explosão em vez de se desgastar até sumir.

**Aparência totalmente vanilla:** `EJECT_DROPS` mais `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops`, todos `false`. Cada chave pode ser definida por dimensão.

**Clientes vanilla** não veem nada de incomum. O clarão é o único recurso que coloca um bloco, então com `vanillaClients` definido como `true` ele é forçado a desligar; todo o resto são partículas e itens que um cliente puro entende.

Não são chaves de pacote: o log de depuração do Blast Plaster e o seu pareamento tronco-folhas (a identificação de árvores deve ter uma resposta só no jogo todo). Ambos ficam na config do próprio Blast Plaster.

## Arquivos de visualizador de receitas

*outros mods*

`data/<namespace>/viewer/*.json` (cliente RDPL)

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um arquivo de visualização muda o que o visualizador de receitas mostra sem mudar o jogo: ele acrescenta páginas de descrição, esconde itens, fluidos, receitas e categorias inteiras, adiciona pilhas de itens, diferencia variantes de um item, nomeia catalisadores e reúne itens em grupos. Ele funciona com JEI, REI e EMI e não faz nada sem um deles; a tabela depois das chaves diz o que cada visualizador lê.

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

| Chave              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, namespaces ou opções `config:` que precisam estar presentes, como em todo arquivo de pacote                                                                                                                                                                                                                                                                                                                                                                                                          |
| `info`             | Cada entrada lista `items` e um `text`. O texto é uma chave de idioma, traduzida a partir de `assets/<namespace>/lang` do pacote quando a página é desenhada. Um item escrito como `#name` é todo item daquela tag de itens                                                                                                                                                                                                                                                                                |
| `hide_recipes`     | As chaves de um seletor de receitas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) escondem receitas de criação pelo id; as demais receitas são escondidas pela sua categoria. `types` lista ids como `minecraft:fuel` e esconde cada uma delas com as suas receitas; a tabela depois das chaves diz que tipo de id cada visualizador aceita. Um id que nenhum plugin carregado registra é registrado no log e a categoria continua aparecendo como antes               |
| `add_items`        | Pilhas de itens acrescentadas à lista de itens, escritas como um id de item com `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`; o NBT vira dado do item, e chaves que o jogo não tem como componente são mantidas como dado personalizado. O JEI mostra uma entrada por item, então uma pilha que difere do item puro só por dado personalizado aparece apenas quando `subtypes` nomeia essas chaves para o seu item. Um item desconhecido é registrado no log e pulado                          |
| `hide_items`       | Itens escondidos da lista de itens. Os nomes são escritos como no `names` de um arquivo desativado, e `#name` pega uma tag de item. Os itens continuam no jogo                                                                                                                                                                                                                                                                                                                                             |
| `hide_fluids`      | Fluidos escondidos do JEI, pelo id do fluido, como `minecraft:lava`; um nome sem namespace é lido como `minecraft`. Um nome que não é um fluido registrado é registrado no log e pulado                                                                                                                                                                                                                                                                                                                    |
| `subtypes`         | Um objeto que vai do id de item a uma lista de chaves de dado personalizado de primeiro nível. Pilhas desse item cujos valores listados diferem ganham entradas próprias e buscas de receita próprias no JEI                                                                                                                                                                                                                                                                                               |
| `catalysts`        | Cada entrada nomeia um id de `category` do JEI e os `items` mostrados como seus catalisadores, de modo que a página de receitas daquela categoria mostra os catalisadores e uma busca por eles encontra a categoria                                                                                                                                                                                                                                                                                        |
| `groups`           | Cada entrada tem um `id`, um `name` que é uma chave de idioma, e `items` escritos como em `hide_items`. O REI mostra os grupos como entradas recolhíveis na lista de itens. O JEI e o EMI não têm API para grupos de itens, então um arquivo que os lista é registrado no log e os grupos não são mostrados                                                                                                                                                                                                |
| `remove_catalysts` | Cada entrada nomeia um id de `category` do JEI, o do próprio visualizador como `minecraft:smelting`, e os `items` retirados dos seus catalisadores, de qualquer mod que os tenha adicionado; a categoria continua. Os nomes são escritos como em `hide_items`. Um id que nenhum plugin registra não casa com nada                                                                                                                                                                                          |
| `hide_info`        | Itens escritos como em `hide_items`. Cada página de descrição na categoria de informações do JEI que lista um deles é escondida, qualquer que seja o mod que a adicionou                                                                                                                                                                                                                                                                                                                                   |
| `category_order`   | Ids de categoria, do próprio visualizador como `minecraft:smelting`. As categorias listadas vêm primeiro, nessa ordem, e as demais seguem na ordem habitual. Os arquivos se somam na ordem de carregamento                                                                                                                                                                                                                                                                                                 |
| `add_fluids`       | Fluidos adicionados à lista de ingredientes pelo id do fluido, como `minecraft:water`, 1000 mB cada. Um nome sem namespace é lido como `minecraft`. Um id que não é um fluido registrado é registrado no log e ignorado                                                                                                                                                                                                                                                                                    |
| `add_ingredients`  | Cada entrada tem um `type` e `entries`. O tipo é um campo estático do JEI escrito `package.Class.FIELD`, como `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, ou um id de tipo de entrada do REI ou do EMI, como `minecraft:item` ou `minecraft:fluid`. As entradas são ids de registro, com um `*` no fim como curinga. Traz de volta apenas o que um arquivo de visualização escondeu na mesma carga, nunca o que outro mod escondeu; um tipo ou entrada não encontrado é registrado no log e ignorado |
| `hide_ingredients` | Mesmas entradas de `add_ingredients`; os ingredientes que casam são escondidos do visualizador. Os ingredientes continuam existindo no jogo. Um tipo de fluido do JEI é `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` com o id de cada fluido, como `minecraft:lava`                                                                                                                                                                                                                                   |

O que cada visualizador lê:

| Chave              | JEI                                         | REI                                                                                                                                                   | EMI                                                                                                                                          |
| ------------------ | ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `hide_recipes`     | sim, `types` recebe ids de categoria do JEI | sim, `types` recebe ids de tipo de receita ou de categoria do REI; um id de vanilla do JEI como `minecraft:fuel` vira `minecraft:plugins/fuel` no REI | sim, para receitas do gerenciador de receitas do jogo, pelas chaves do seletor ou por `types`; `types` também recebe ids de categoria do EMI |
| `add_items`        | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `hide_items`       | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `hide_fluids`      | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `subtypes`         | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `catalysts`        | sim                                         | sim                                                                                                                                                   | sim, `category` recebe um id de categoria do EMI                                                                                             |
| `groups`           | não                                         | sim, como entradas recolhíveis                                                                                                                        | não, registrado no log como não suportado                                                                                                    |
| `remove_catalysts` | sim                                         | sim                                                                                                                                                   | sim, aplicado depois que todos os plugins registraram, então um posto de trabalho que um mod adiciona depois continua                        |
| `hide_info`        | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `category_order`   | sim                                         | sim, colocado primeiro na ordem de categorias do REI para a sessão; o REI salva no próprio config só quando o REI salva                               | sim                                                                                                                                          |
| `add_fluids`       | sim                                         | sim                                                                                                                                                   | sim                                                                                                                                          |
| `add_ingredients`  | igual a `hide_ingredients`                  | igual a `hide_ingredients`; uma adição vence um esconder da mesma entrada                                                                             | igual a `hide_ingredients`                                                                                                                   |
| `hide_ingredients` | sim                                         | sim, tipo `minecraft:item` ou `minecraft:fluid` ou qualquer id de tipo de entrada do REI                                                              | sim para itens e fluidos; qualquer outro tipo é registrado no log e ignorado                                                                 |

Os arquivos são lidos sempre que o visualizador de receitas inicia, então uma mudança só aparece quando ele é reiniciado.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-2.md) · [Próximo →](11-reference.md)
