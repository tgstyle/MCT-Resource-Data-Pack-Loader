[Índice](../../HOWTO.md#português-brasil) · [← Anterior](01-getting-started.md) · [Próximo →](03-blocks-and-items-1.md)

# Como os pacotes funcionam

## Como as definições funcionam

*como os pacotes funcionam*

As pastas de um pacote fazem duas coisas: algumas descrevem coisas novas, e as demais substituem arquivos que o jogo ou um mod já tem, o que é tratado em [O que você pode substituir](#o-que-você-pode-substituir). Para o primeiro tipo, o caminho é a identidade: um arquivo em `assets/mypack/blocks/ruby_ore.json` registra um bloco chamado `mypack:ruby_ore`.

O registro acontece na menor prioridade que o Forge oferece, então se um mod de verdade registra o mesmo nome, o mod vence e seu arquivo é ignorado. Nada aqui pode substituir um mod.

Quando dois pacotes definem o mesmo id, o último pacote na ordem de carregamento prevalece e o log informa qual deles foi substituído. Os nomes de equipes e de objetivos de pontuação são a exceção: o primeiro é mantido e o log informa o posterior como erro.

**Onde fica o limite.** Tudo que precisa de uma tile entity, uma GUI, um inventário ou lógica própria por tick precisa de um mod de verdade. Tudo que não chega a isso está liberado.

### Seu namespace é o seu mod

*como as definições funcionam*

O namespace que você escolhe é, para todos os efeitos práticos, um id de mod. Nada é carregado como mod e ele nunca aparece na lista de mods, mas tudo que lê um id de mod lê o seu:

- Os nomes de registro são `mypack:ruby_ore`, exatamente como os de um mod, e são gravados em todo mundo salvo que os contenha.
- As listas de permissão de minérios, biomas, geradores e receitas no bloco `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo) o reconhecem, então `"oreWhitelist": ["mypack"]` mantém seu minério e os blocos de todos os outros.
- `/rdpl which`, `/rdplserver oregen` e os relatórios agrupam tudo por ele.
- O JEI, o dicionário de minérios e as consultas de outros mods o veem do mesmo jeito.

Portanto escolha um nome no começo e nunca o mude. Renomear um namespace deixa órfão tudo que já foi colocado em um mundo, igual a um mod que muda de id; é para reparar isso que `registry_remap` existe.

Isso vale nos dois sentidos: `requires` aceita um namespace de pacote tão bem quanto um id de mod instalado, então um pacote pode depender de outro e ser ignorado quando ele não estiver instalado.

**Um mod ausente interrompe o jogo, como acontece com a dependência de um mod de verdade.** Todo id de mod nomeado por um `requires` em qualquer lugar dos seus pacotes é entregue ao Forge como dependência deste mod, antes de qualquer coisa carregar. Se um não estiver instalado, você recebe a tela padrão de Mods Ausentes nomeando o que é necessário, em um cliente ou em um servidor dedicado, e nada é gerado nem registrado nesse meio-tempo.

Um *pacote* ausente é diferente. Namespaces de pacotes não são mods, então nunca chegam a essa verificação: a definição é ignorada, uma linha vai para `logs/rdpl.log` nomeando o que faltava, e o jogo continua. Se um bloco que você esperava não está na aba criativa, essa linha do log é o primeiro lugar para olhar.

`requires` aceita apenas ids simples. Não há sintaxe de intervalo de versões, então ele pode dizer que um mod precisa estar presente, mas não qual versão.

Os dois ids do próprio mod, `resourcedatapackloader` e `resourcedatapackloader_mixin`, são reservados. Definir conteúdo sob eles é ignorado e registrado no log, porque isso reivindicaria a posse de coisas que este mod registra. Substituir os assets do próprio mod continua permitido; só registrar conteúdo ali não é.

Toda tabela abaixo segue as convenções de [Lendo as tabelas](01-getting-started.md#lendo-as-tabelas).

A maioria das definições também aceita `requires`, uma lista de ids de mods ou namespaces de pacotes que precisam estar presentes, ou o arquivo é ignorado.

### Opções de pacotes

*como as definições funcionam*

Um pacote pode ter uma pasta `config` ao lado de `assets`, contendo arquivos JSON de opções verdadeiro/falso com seus padrões:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Um arquivo com `"hide": true` no nível superior mantém as opções daquele pacote fora da tela de opções e do arquivo gerado por completo, enquanto as opções ainda controlam o conteúdo em seus padrões. Duas situações pedem isso: conteúdo que não está pronto para distribuição e pacotes modelo, em que as opções são a engrenagem que mantém as definições unidas, e não uma escolha que alguém deva fazer. Remova a chave para publicá-los. O mesmo funciona por opção: `"hide": true` dentro do objeto de uma opção oculta apenas aquela, de modo que um pacote concluído pode ter um interruptor para conteúdo inacabado, ou uma passagem de modelo, sem que nenhum dos dois apareça:

    { "enablePackB": { "default": false, "hide": true } }

Como uma opção oculta não pode ser alternada, uma oculta com padrão true fica, na prática, forçada como `true`, para conteúdo que precisa ficar conectado ao mecanismo de opções mas não é uma escolha.

Uma opção também pode ser um objeto com uma descrição, exibida sob o nome dela na tela de opções:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

Todas as chaves que um arquivo de opções aceita:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Chave                      | Obrigatória | Valor                 | Padrão                       | O que faz                                                                                                                                                                                                                          |
| -------------------------- | ----------- | --------------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| um nome de opção           | sim         | booleano ou um objeto |                              | `true`: a opção começa `true` e o seu conteúdo entra desde o início. `false`: ela começa `false` e o conteúdo fica de fora até o jogador alterá-la. Um objeto carrega as três chaves abaixo                                        |
| `hide` no nível superior   | não         | booleano              | `false`                      | `true`: mantém as opções deste pacote fora da tela de opções e do arquivo gerado por completo, enquanto ainda controlam o conteúdo em seus padrões. `false`: as opções aparecem na tela de opções e são gravadas no arquivo gerado |
| `default`                  | sim         | booleano              |                              | O valor da opção até o usuário alterá-lo. Um objeto sem um `default` booleano é ignorado, com um aviso                                                                                                                             |
| `hide` dentro de uma opção | não         | booleano              | `false`                      | `true`: oculta apenas aquela opção, de modo que ela não pode ser alternada e permanece em seu padrão. `false`: mostra a opção na tela de opções, onde ela pode ser alternada                                                       |
| `description`              | não         | texto                 | nenhum                       | Exibida sob o nome da opção na tela de opções                                                                                                                                                                                      |
| `stages` no nível superior | não         | objeto                | `{"provider": "gamestages"}` | Não é uma opção: define onde ficam os estágios. `provider` é `gamestages` ou `tags`; veja o parágrafo abaixo                                                                                                                       |

O objeto `stages` do nível superior não é lido como uma opção. Ele decide o que são os estágios com que `hasStage`, `addStage`, `removeStage` e as condições de estágio trabalham. `gamestages`, o padrão, faz deles estágios do GameStages quando o GameStages está instalado, de modo que os comandos do próprio GameStages e as checagens de estágio de outros mods também os enxergam. `tags`, ou um jogo sem GameStages, faz deles tags no jogador. O primeiro pacote que define `provider` decide: um pacote posterior que nomeie outro é registrado em log e ignorado, e o mesmo vale para um valor desconhecido. O pacote raiz não é lido para isso.

Na inicialização, os arquivos de opções do pacote viram uma config real que pertence ao usuário, com o nome do pacote, `rdploader/config/PackA.json`, criado com os padrões do pacote e mesclado nas atualizações do pacote, de modo que as opções novas chegam sem tocar no que o usuário já definiu. As alterações valem no próximo início do jogo, exceto numa opção que só uma [passagem de idioma](04-crafting-loot-and-trade.md#passagens-de-idioma) lê, que vale assim que você aperta Concluído. As opções pertencem apenas a pacotes nomeados, isto é, zips, já que o arquivo gerado leva o nome do pacote; arquivos soltos em `rdploader/assets` não têm nome de pacote e não carregam opções, então compacte o conteúdo solto em um pacote nomeado se ele precisar de um interruptor.

Se um desses arquivos não for um JSON válido, ele é reescrito com os padrões do pacote e o seu arquivo antigo é mantido ao lado dele como `<pack>.json.bak`, e o log informa isso. O arquivo de configuração do próprio mod também recebe backup antes que as chaves que o mod não tem mais sejam removidas dele: a primeira cópia termina em `.bak`, e as seguintes levam data e hora no nome para que a primeira não seja sobrescrita.

A lista `requires` de qualquer definição pode então nomear uma opção com uma entrada `config:`: `"requires": ["config:enableTestingContent"]` registra aquele conteúdo apenas enquanto a opção for true, exatamente como um mod ausente o ignoraria. Um nome simples verifica o arquivo de todos os pacotes, e todo pacote que o define precisa concordar; `"config:PackA:enableTestingContent"` nomeia um só pacote. Uma opção que nenhum pacote define conta como false e gera um aviso uma única vez.

Uma entrada `file:` condiciona a um arquivo ou pasta existente dentro da pasta do jogo, para acoplar conteúdo a algo fora dos pacotes do próprio RDPL, como o pacote de recursos de outro mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registra o conteúdo apenas enquanto esse arquivo exato estiver instalado. O caminho é relativo à pasta do jogo, sempre com barras normais, e não pode conter `..`.

Uma entrada `class:` condiciona a uma classe Java estar presente, pelo nome completo: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` registra o conteúdo apenas enquanto essa classe puder ser encontrada. Ela diferencia dois mods que compartilham um mesmo id de mod, como o IC2 e o IC2 Classic, por uma classe que só um deles tem. A classe é procurada sem ser executada, e a resposta fica guardada durante a sessão.

### Herdando definições

*como as definições funcionam*

Uma definição de bloco ou de item pode partir de outra do mesmo tipo com `"inherits"`, nomeando o nome de registro de qualquer variante, e então substituir o que for diferente:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

O filho copia todos os atributos do arquivo do pai e da variante nomeada, a ordem dos arquivos nunca importa, as cadeias são resolvidas começando pelo pai, e um círculo ou um pai ausente é registrado no log e deixa o filho como foi escrito. Os campos que o filho escreve substituem o valor herdado; as propriedades aninhadas das variantes são substituídas uma a uma, mas listas como `requires` são substituídas por inteiro, então escreva a lista completa que deseja. Blocos herdam apenas de blocos e itens apenas de itens.

Arquivos de dimensão e de bioma herdam do mesmo jeito, só que por arquivo e não por variante. `"inherits"` nomeia outro arquivo do mesmo tipo, como `namespace:caminho` ou só o caminho no mesmo namespace, e o filho começa de uma cópia dele:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

As chaves que o filho escreve substituem o valor herdado, exceto que um objeto de nível superior como `terrain`, `biomes`, `sky` ou `placement` é mesclado um nível abaixo: as chaves do filho vencem e as outras do pai ficam. Tudo o que está dentro dessas chaves, e toda lista, é substituído por inteiro. `id` e `suffix` nunca são herdados, então um filho de dimensão ainda precisa do seu próprio `id`. `requires` é herdado como qualquer lista, por isso escreva `"requires": []` para esvaziá-lo. As cadeias são resolvidas a partir do pai, a ordem dos arquivos nunca importa, e um ciclo ou um pai ausente é registrado em `rdpl.log` e deixa o filho como foi escrito. Quando dois packs têm o mesmo nome de arquivo, o pack que o vence fornece o pai. Um bioma que parte de um bioma do vanilla usa `baseBiome`; `inherits` nomeia apenas arquivos de bioma do RDPL.

### Modelos de blocos e itens

*como as definições funcionam*

Um pai pode ser um modelo puro que nunca entra no jogo, já que a herança lê os próprios arquivos de definição, e não o que foi registrado. Condicione o modelo a uma opção oculta que fica forçada como `false`, e ele não registra nada enquanto seus atributos continuam herdáveis:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

O modelo nunca é registrado, enquanto `jacks_ore` é registrado com o material, o som, a ferramenta, a aba, os drops de experiência e a resistência do modelo, substituindo apenas a dureza. O filho precisa escrever o próprio `requires`, aqui esvaziado para uma lista vazia, porque senão herda o do pai e desapareceria junto com ele. Um pai de dimensão ou de bioma pode ser um modelo do mesmo jeito, bloqueado pela mesma opção forçada como `false`; uma dimensão modelo ainda precisa de um `id`, então dê a ela um que nenhuma dimensão use.

## O que você pode substituir

*como os pacotes funcionam*

- **Qualquer coisa na pasta de assets de um mod**, texturas, modelos, blockstates, arquivos de idioma, sons, fontes, textos de splash, livros-guia, manuais
- **Avanços e tabelas de saque**, no lado do servidor, então funcionam em servidores dedicados também
- **Receitas**, substitua a receita de um mod ou adicione a sua
- **Modelos de estruturas**, os arquivos `.nbt` que os mods usam para prédios gerados, em `<namespace>/structures/`
- **Funções**, os arquivos `.mcfunction` em `<namespace>/functions/`
- **Renomeações de registro**, mantenha mundos antigos funcionando quando um mod renomeia um bloco ou item
- **Remoções de receitas**, exclua uma receita de criação por nome, namespace ou resultado
- **Trocas de receitas**, troque um item por outro em toda receita de criação e de fornalha que o use, veja [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)
- **Blocos e itens desativados**, retire qualquer bloco ou item de jogo, veja [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)
- **Injeções de saque**, adicione um pool a uma tabela de saque em vez de substituir tudo; um arquivo pode trazer `requires`, uma lista de ids de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, e é ignorado caso contrário
- **Remoções de saque**, retire uma entrada ou um item de uma tabela de saque, ou esvazie-a, sem substituir a tabela
- **Saque de jogadores**, sorteie uma tabela de saque quando um jogador morre, além do que ele carregava ou no lugar disso
- **Itens vinculados à alma**, mantenha os itens marcados após a morte e o renascimento
- **Drops de blocos**, acrescente ou substitua o que qualquer bloco solta quando um jogador o quebra
- **Alimentos de reprodução**, adicione alimentos com que um animal se reproduz e, em alguns animais, que ele segue; veja [Alimentos de reprodução](04-crafting-loot-and-trade.md#alimentos-de-reprodução)
- **Propriedades de blocos, itens e poções existentes**, dureza, luz, tamanhos de pilha, comida em qualquer coisa, os efeitos de uma poção, veja [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)
- **Mobs existentes**, atributos, tarefas, sons, flags e spawns de um mob que o jogo ou um mod já tem, veja [Alterando um mob existente](05-creatures-and-hazards-1.md#alterando-um-mob-existente)
- **Nomes do dicionário de minérios, receitas de fornalha, tempos de queima de combustíveis, abas criativas e eventos de som**

Cada uma dessas pastas também tem um interruptor na config, para que um modpack possa definir uma como `false` sem mexer nos pacotes:

| Opção              | Categoria  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------ | ---------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`  | `true`: registra os blocos e itens de `blocks/*.json` e `items/*.json`. `false`: eles não são registrados, e os mundos que os contêm ficam com blocos ausentes; exige reinício                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `oreDictionary`    | `content`  | `true`  | `true`: aplica `oredict/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `removals`         | `recipes`  | `true`  | `true`: aplica `recipe_removals/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `swaps`            | `recipes`  | `true`  | `true`: aplica `recipe_swaps/*.json` e `craft_rules/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `disableOverrides` | `recipes`  | `false` | `true`: este mod não substitui nem acrescenta receitas. Só é necessário se outro coremod entrar em conflito no carregamento de receitas. `false`: ele substitui e acrescenta receitas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `lootInjections`   | `data`     | `true`  | `true`: aplica `loot_injections/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootRemovals`     | `data`     | `true`  | `true`: aplica `loot_removals/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enchanting`       | `data`     | `true`  | `true`: aplica `enchanting/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `breeding`         | `data`     | `true`  | `true`: aplica `breeding/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `affixes`          | `data`     | `true`  | `true`: aplica `affixes/*.json` e `gems/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `blockDrops`       | `data`     | `true`  | `true`: aplica `block_drops/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `mobDrops`         | `data`     | `true`  | `true`: aplica `mob_drops/*.json`. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `registryRemaps`   | `data`     | `true`  | `true`: aplica os arquivos de `registry_remap`, que renomeiam uma entrada do registro para que mundos salvos antes da renomeação mantenham seus blocos e itens em vez de perdê-los. `false`: esses arquivos não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `foldersOff`       | `content`  | vazio   | Nomes de pastas, um por linha, cujos arquivos não são lidos: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` e `zones`. São as pastas sem chave própria. Um nome que não está nessa lista é informado no log e não faz nada. Vazio lê todas as pastas; cada pasta listada que um pacote preencher é informada no log |
| `load`             | `worldgen` | `true`  | `true`: gera os veios de minério de `worldgen/*.json` em chunks novos; chunks existentes não mudam. `false`: nenhum veio é gerado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

O RDPL serve bem para substituir uma ou duas receitas, e as receitas para o seu próprio conteúdo devem ser adicionadas no próprio pacote. Para controle total de receitas em um modpack, CraftTweaker e GroovyScript são as melhores opções, e um arquivo aqui ainda substitui o original por completo, então para mudar um ingrediente ou remover uma entrada de saque, use essas ferramentas.

## Pacotes do lado do servidor

*como os pacotes funcionam*

Um pacote pode viver só no servidor, com jogadores em clientes vanilla puros, sob uma restrição: **nada nele pode registrar coisa alguma**. Os dois ids de mod aceitam qualquer remoto; o pacote decide. Um cliente vanilla joga com os registros com que veio, então um pacote que adiciona a eles precisa estar nos dois lados.

| Basta o servidor                                                                                                                                                                                       | Precisa do pacote no cliente também                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                                      |
| `for_each` (seus geradores só de assets também precisam do cliente), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                         | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (linhas de dica de itens e encantamentos, nomes de afixos e soquetes) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions` que adicionam uma nova dimensão, `portalframes`                                                                        |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                                   |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (para profissões que o cliente conhece: as do vanilla ou as de um mod presente nos dois lados)                                   | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (a introdução nunca é exibida a um cliente vanilla)                               |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (pastas de cliente — sem cliente, deixe-as de fora)                                               |
| toda a camada de controle, as configurações e a pré-geração                                                                                                                                            |                                                                                                                                               |

A coluna da direita é um limite intransponível: um cliente vanilla enviado a uma dimensão desconhecida é desconectado, e blocos desconhecidos não podem ser descritos para ele. A coluna da esquerda funciona porque tudo ali roda inteiramente no lado do servidor ou chega ao cliente por pacotes que o vanilla já entende (slot de resultado de criação preenchido pelo servidor, pacotes comuns de avanços, recusas de passagens em mensagens de status e uma retenção de pré-geração feita de pacotes vanilla de modo de jogo, título e teleporte).

Ficam no servidor e só o cliente do próprio mod os desenha: o `background` de uma barra de chefe, `heartColors` num arquivo de corações, `tooExpensive` num arquivo de bigorna, `enchantCosts` e `lapisCosts` num arquivo de encantamento, os nomes de afixos e soquetes de gema, e a dica de vinculado à alma. O mesmo vale para `hideOnly` num arquivo de desativados, `tooltip` de um bloqueio de receita, `hideInViewer`, `hide` e `tooltip` de uma regra de criação, `rarity` de uma substituição e as chaves de céu de um arquivo de dimensão. Com `vanillaClients` como `true`, cada um desses valores que um pacote define é citado no log, e o resto do arquivo continua valendo. A dica de vinculado à alma não é citada no log, já que todo arquivo soulbound tem uma.

Os arquivos de dimensão também são lidos. Um cujo `id` é uma [dimensão existente](06-the-world-1.md#dimensões-existentes) aplica suas chaves do lado do servidor, como `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` e `seasons`. Um arquivo que adicionaria um novo id de dimensão não é registrado, e um corpo do Galacticraft é ignorado, cada um com um aviso no log.

`worldtemplates` é do lado do servidor, com uma exceção: **`rubicWorld` não pode ser usado com `vanillaClients`**. Um mundo rubic é feito de cubos, e um cliente sem o mod não pode recebê-los, então seria recusado no login ou não veria nada. Com os dois definidos, os mundos novos são criados planos em vez de rubic e o log diz o porquê, em vez de deixar um servidor que recusa todos os jogadores. Definir `vanillaClients` como `true` para um mundo que *já* foi criado como mundo rubic é o único caso que interrompe o jogo por completo: carregar tal save como um mundo comum o arruinaria, então ele é deixado intocado para você decidir.

Configuração:

1. Defina `vanillaClients` como `true` na config (categoria `content`, exige reinício). Ele impõe a coluna da direita: essas pastas são ignoradas no carregamento e cada arquivo ignorado é nomeado no log, de modo que um arquivo de bloco que escapou vira uma linha de log em vez de uma conexão recusada.
2. Mantenha as definições fora das pastas da direita de qualquer forma; arquivos ignorados são peso morto. Onde o pacote referencia itens (o `hold` de uma passagem, `killedDrops`, resultados de receitas, trocas), nomeie apenas itens que o vanilla ou os outros mods presentes nos dois lados do servidor fornecem.
3. Deixe de fora as variantes de entidades. Cada uma é registrada como uma entidade própria, que um cliente vanilla não tem como gerar, então `vanillaClients` as ignora do mesmo jeito que ignora blocos e as nomeia no log; o `standIn` de um lado ou um spawn que nomeia uma delas fica então sem nada para criar.
4. Instale no servidor como de costume. Nada vai para as máquinas dos jogadores; `/rdpl` não existirá para eles, então eles usam as formas `/rdplserver`: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` e `reset.voteSays` nomeiam `/rdpl` por padrão, então redija-os com `/rdplserver` em um pacote servido a clientes vanilla.
5. Teste com uma entrada limpa de um cliente vanilla da mesma versão. As falhas são evidentes: a conexão é recusada na porta, e não quebrada discretamente mais tarde.
6. Lacunas aceitas:
   - Receitas adicionadas pelo servidor podem ser criadas, mas não aparecem no livro de receitas.
   - A introdução do mundo não é exibida. Um cliente vanilla também não é esperado: ele é recebido de imediato, liberado de uma retenção de pré-geração junto com todos os outros e nunca segura o `/rdpl round start`.
   - Tudo que este mod exibe como carta, como resultados, o aviso de líder ou as linhas de `saysCard`, chega como linhas de chat, e as notas no meio da tela, como as do lobby, chegam como títulos.
   - A conversa de um aldeão chega como linhas de chat, com cada resposta numa linha numerada para clicar, que executa `/rdplserver talk <number>`.
   - Um grupo de dureza define quanto tempo o servidor leva para quebrar um bloco, mas a animação de rachaduras do cliente corre no ritmo habitual do bloco. Uma substituição de um número que o cliente também lê, como tamanho de pilha, durabilidade, dureza ou luz, ainda mostra ali o valor antigo.
   - A mineração `adventure` de um grupo de dureza não funciona: um cliente vanilla em modo aventura nunca começa a cavar, a menos que o item na mão nomeie o bloco na própria tag `CanDestroy`.
   - Um bloco ou item desativado ainda aparece nas abas criativas de um cliente vanilla, que ele mesmo monta; todo o resto da desativação funciona a partir do servidor.

## Renomeações de registro

*como os pacotes funcionam*

`<namespace>/registry_remap/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Quando um mod renomeia um de seus blocos ou itens, os mundos salvos antes da renomeação os perdem. Coloque um arquivo aqui para mapear o nome antigo para o novo:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Chave      | Obrigatória | Valor            | Padrão | O que faz                                                                                     |
| ---------- | ----------- | ---------------- | ------ | --------------------------------------------------------------------------------------------- |
| `registry` | sim         | nome de registro |        | O registro a que as entradas pertencem, geralmente `minecraft:items` ou `minecraft:blocks`    |
| `mapping`  | sim         | objeto           |        | Nomes antigos para novos, um par `"oldmod:old_name": "newmod:new_name"` por entrada renomeada |

As renomeações se encadeiam, então mapear A para B e depois B para C leva A direto para C. Um nome de item que um pacote escreve e que não está mais registrado também segue as renomeações de `minecraft:items`.

## API de mods

*como os pacotes funcionam*

Um mod pode distribuir conteúdo do RDPL dentro do próprio jar, então não precisa de um pacote separado. Coloque uma pasta chamada `rdploader` na raiz do jar e organize-a exatamente como um pacote:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

O que um mod distribui é um padrão, não uma substituição. Ele carrega abaixo de todos os pacotes na pasta de pacotes, então tudo que um autor de pacote escreve vence, e um mod só pode fornecer arquivos sob um namespace que declara no próprio `mcmod.info`, que é uma lista simples de mods ou um objeto com uma lista `modList`, cada entrada trazendo um `modid`. Arquivos sob qualquer outro namespace são ignorados com um aviso, assim como uma pasta `rdploader` aninhada dentro de um namespace, para que um mod não possa redefinir discretamente o conteúdo de outro mod ou de um autor de pacote.

Todo mod que distribui uma ganha uma entrada em `rdploader/config/mods.json` na primeira vez que é visto:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Campo      | Valores           | Padrão | O que faz                                                                                                                                                                             |
| ---------- | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` ou `false` | `true` | `true`: o conteúdo desse mod é usado. `false`: desliga o conteúdo desse mod, do jeito que `.disabled` desliga um pacote                                                               |
| `priority` | `-1` ou um número | `-1`   | `-1` mantém o mod abaixo de todos os pacotes; qualquer outro número o coloca na ordem de [prioridade](01-getting-started.md#organizando-pacotes) comum, ao lado dos pacotes numerados |

Um pacote de mod nunca entra no nível de substituição dos pacotes de recursos, seja qual for o valor de `overrideResourcePacks`, já que só o autor de um pacote pode pedir isso, com a letra `O`. O log marca os pacotes de mods e lista os pacotes do menor para o maior, então nada carrega sem ser visto.

## Pacotes escritos para 1.20.1, 1.21.1 e 26.x

*como os pacotes funcionam*

Um pacote feito para a linha 1.20.1, 1.21.1 ou 26.x deste mod também carrega aqui. O carregador reconhece um pelo `pack.mcmeta` com formato acima de 3, por uma pasta `data/` ao lado de `assets/`, ou por arquivos de idioma `.json` e `textures/block/` sem equivalente na 1.12.2, e o traz de volta do mesmo jeito, qualquer que seja a linha para a qual foi escrito. Um zip é convertido uma vez, dentro dele mesmo: todo arquivo que a 1.12.2 lê de forma diferente é gravado na pasta `versions/1.12.2/` do zip, e os arquivos modernos na raiz ficam como estavam, então o mesmo zip continua carregando no 1.20.1, 1.21.1 e 26.x, como descreve [um zip para todas as versões](01-getting-started.md#organizando-pacotes). A conversão marca a pasta que grava com um arquivo `port.stamp` contendo a versão do RDPL. Um zip que já tem uma pasta `versions/1.12.2/` é lido através dela; quando seu `port.stamp` nomeia outra versão do RDPL, a conversão grava a pasta de novo, substituindo todos os arquivos nela e nomeando cada um no log, e uma pasta sem `port.stamp`, como uma que o autor do pacote escreveu, nunca é convertida de novo. Dos arquivos da raiz, apenas aqueles que a conversão repassa sem alteração, como sons e texturas fora de `textures/block/` e `textures/item/`, ainda são lidos. O zip é gravado primeiro em um arquivo temporário e só substitui o original quando está completo. Arquivos soltos em `rdploader/assets` e `rdploader/data` não são reescritos; eles são lidos pela mesma conversão toda vez que a pasta é examinada. Os arquivos de idioma, de modelo, de blockstate e de mapa de pixels que um gerador cria para esse pacote são convertidos como os arquivos do próprio pacote; o restante do JSON gerado é gravado como arquivos 1.12.2.

Um arquivo de bloco moderno volta com um `meta` para cada variante, na ordem em que as variantes são escritas, e suas tags como nomes do dicionário de minérios. Os blocos de parte de uma planta alta são portados como a base: cada um recebe da mesma forma o seu blockstate e os seus modelos.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Arquivo moderno                                                              | Arquivo 1.12.2                                                                                |
| ---------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `data/<ns>/<folder>/` para toda pasta de definição                           | `assets/<ns>/<folder>/`                                                                       |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`                      |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                                     |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, o `gameLoopFunction` do overworld                |
| receitas `minecraft:smelting`                                                | `assets/<ns>/furnace/converted_smelting.json`                                                 |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                                |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, e o `gate.json` fica como está                    |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                                         |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                                           |
| sem blockstate (gerado na linha moderna)                                     | um blockstate do Forge gerado por arquivo de bloco, com os modelos de que o tipo dele precisa |

- Todo id vanilla moderno é trazido de volta por uma tabela de achatamento distribuída no jar, construída a partir dos próprios data fixers do jogo, então sai como o bloco ou item da 1.12.2 com seus metadados: `minecraft:red_wool` vira `minecraft:wool:14`, `minecraft:oak_log` com `axis=x` vira `minecraft:log:4`. Onde uma chave guarda um bloco e um meta separados, como `block` em worldgen e `modelBlock`, o meta vai para `meta` ou `modelMeta`; um `soil` mantém o bloco inteiro. Os ids do próprio pacote são resolvidos pelos arquivos dele: `mypack:worm` vira `mypack:test_ore:1`. Nomes de entidades, biomas, tabelas de saque, sons, partículas e atributos são trazidos de volta do mesmo jeito, e uma dimensão nomeada vira um número: as do próprio pacote usam o `id` delas ou, sem um, um número estável a partir de 1000 que o log nomeia.
- Um nome só é trazido de volta sob uma chave que o conversor sabe conter um bloco, um item ou uma entidade: entre elas `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` e `match` para itens, `block`, `fillBlock`, `spreadsOnto` e `ignitedByFluid` para blocos, e `entity`, `catchers` e `victim` para entidades. Um nome vanilla sob qualquer outra chave fica como está escrito, e o log diz a chave sempre que a 1.12.2 chama esse nome de outra coisa.
- As tags viram nomes do dicionário de minérios pelo inverso do mapeamento de convenção: `forge:gems/testium` e `c:gems/testium` viram `gemTestium`, `minecraft:logs` vira `logWood`. A `tag` de um ingrediente de receita vira um ingrediente `forge:ore_dict` e a receita vira `forge:ore_shaped` ou `forge:ore_shapeless`; a `tag` de um combustível vira `oreDict`. Todo item de receita recebe um `data`, já que a 1.12.2 recusa um item com subtipos sem ele.
- O `block.mypack.worm` de um arquivo de idioma vira `tile.mypack:test_ore.worm.name`, `item.` do mesmo jeito sob `item.`, `itemGroup.mypack.tab` vira `itemGroup.tab` e `fluid.mypack.x` vira as duas chaves de fluido da 1.12.2.
- As tabelas de saque perdem o que a 1.12.2 não consegue ler: a variante de um item vira `set_data`, os provedores de números viram `min` e `max`, os pools ganham um `name`, as entradas `alternatives` e `group` são achatadas, e uma função, condição ou tipo de entrada que a 1.12.2 não tem é deixado de fora com uma linha no log. O `items` de um avanço vira `item` e `data`, e uma `tag` vira `forge:ore_dict`.
- As funções são reescritas linha por linha para a sintaxe da 1.12.2: `execute as ... at @s run` vira `execute <entity> ~ ~ ~`, `execute if block` vira `detect`, `tag` e `team` viram `scoreboard players tag` e `scoreboard teams`, `data merge` vira `blockdata` e `entitydata`, e os seletores trocam `distance`, `scores`, `limit` e `gamemode` por `r`, `score_X_min`, `c` e `m`. O `SpawnData` de um spawner perde seu wrapper `entity`. Uma linha que a conversão não consegue levar, como `bossbar` ou uma linha de macro, é transformada em comentário e o log nomeia o arquivo, a linha e o motivo, então a função ainda carrega.
- Um `.nbt` de estrutura acima da data version 1343 tem sua paleta, seus spawners, seus stacks de itens e seus ids de entidades trazidos de volta; um bloco sem equivalente na 1.12.2 é deixado como foi escrito e coloca ar.
- O piso de um mundo plano moderno fica no fundo do mundo, e a 1.12.2 monta um mundo plano a partir de y 0, então a conversão sobe as alturas em 64 (pelo `worldMinHeight` do modelo quando ele o nomeia): o `worldSpawn` e o `resetSendsTo` de um modelo plano, as alturas de spawn de uma equipe, o `groundLevel` de uma dimensão plana e todo y absoluto nas funções quando o overworld do pacote é plano.
- Deixados de fora, cada um com uma linha no log: a worldgen orientada a dados do vanilla, tipos de dimensão, tipos de dano, encantamentos e outros registros que a 1.12.2 não tem; tags de blocos, entidades e fluidos; tags de função diferentes de `tick`; stonecutting, smithing e outros tipos de receita que a 1.12.2 não tem; componentes de itens; as chaves de estrutura que só os mundos modernos geram; um nome `behavesAs` diferente de `till`, `path`, `bush` e `animals`; `jobSite`, e uma profissão sem `careers` ganha uma com o nome do próprio arquivo.

O log traz uma linha de resumo por pacote convertido e uma linha para cada arquivo que ela moveu, converteu, deixou de fora ou não conseguiu levar, e toda chave que a 1.12.2 não lê ainda é nomeada pelo parser que a encontra. A conversão faz o possível, mas não entrega um pacote finalizado: leia essas linhas e termine à mão o que elas nomeiam, começando por qualquer blockstate gerado cujas texturas ela não conseguiu encontrar. Faça essas correções na raiz do pacote ou em um zip separado, nunca na pasta `versions/1.12.2/` que a conversão gravou: outra versão do RDPL grava essa pasta de novo.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](01-getting-started.md) · [Próximo →](03-blocks-and-items-1.md)
