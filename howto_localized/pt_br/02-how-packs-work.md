[Índice](../../HOWTO.md#português-brasil) · [← Anterior](01-getting-started.md) · [Próximo →](03-blocks-and-items-1.md)

# Como os pacotes funcionam

## Como as definições funcionam

*como os pacotes funcionam*

Além das pastas que substituem arquivos, há pastas que descrevem coisas novas. Um arquivo de definição agrupa uma ou mais coisas de um tipo em `variants`, e cada chave dentro de `variants` é um nome de registro: `data/mypack/blocks/ore.json` contendo uma variante chamada `ruby_ore` registra `mypack:ruby_ore`. O nome do arquivo em si é só um agrupamento; um arquivo pode conter um bloco ou uma dúzia que compartilham as mesmas configurações.

O registro acontece na menor prioridade que o loader oferece, então, se um mod de verdade registrar o mesmo nome, o mod vence e o seu arquivo é ignorado. Nada aqui pode substituir um mod.

Quando dois pacotes definem o mesmo id, o último pacote na ordem de carregamento prevalece e o log informa qual deles foi substituído. Os nomes de equipes e de objetivos de pontuação são a exceção: o primeiro é mantido e o log informa o posterior como erro.

**Onde fica o limite.** Tudo o que precisar de uma entidade de bloco própria, uma tela, um inventário ou uma lógica por tick própria exige um mod de verdade, com uma exceção: o tipo [contêiner](03-blocks-and-items-1.md#contêineres), que traz um inventário e uma tela próprios. Tudo aquém disso é permitido.

### Seu namespace é o seu mod

*como as definições funcionam*

O namespace que você escolhe é, para todos os efeitos práticos, um id de mod. Nada é carregado como mod e ele nunca aparece na lista de mods, mas tudo que lê um id de mod lê o seu:

- Os nomes de registro são `mypack:ruby_ore`, exatamente como os de um mod seriam, e são gravados em todo mundo salvo que os contenha.
- As listas de permissão de minérios, biomas e receitas em `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo) as reconhecem, então `"oreWhitelist": ["mypack"]` mantém o seu minério e os blocos de todos os outros.
- `/rdpl which`, `/rdplserver oregen` e os relatórios agrupam todos por ele.
- JEI, tags e as consultas de outros mods o enxergam do mesmo jeito.

Portanto, escolha um nome no início e nunca o mude. Renomear um namespace deixa órfão tudo o que já foi colocado em um mundo, igual a um mod que muda de id; é para reparar isso que `registry_remap` existe.

Isso vale nos dois sentidos: `requires` aceita um namespace de pacote tão bem quanto o id de um mod instalado, então um pacote pode depender de outro e ser ignorado quando ele não está instalado.

Um mod ou pacote nomeado em `requires` que não esteja instalado faz a definição ser ignorada: uma linha vai para `logs/rdpl.log` nomeando o que faltou, e o jogo segue em frente. Se um bloco que você esperava não está na aba criativa, essa linha do log é o primeiro lugar para olhar.

`requires` aceita apenas ids simples. Não há sintaxe de faixa de versões, então ele pode dizer que um mod precisa estar presente, mas não qual versão.

O id do próprio mod, `resourcedatapackloader`, é reservado. Definir conteúdo sob ele é ignorado e registrado no log, porque reivindicaria a posse de coisas que este mod registra. Substituir os assets do próprio mod continua permitido; só registrar conteúdo ali não é.

Toda tabela abaixo segue as convenções de [Lendo as tabelas](01-getting-started.md#lendo-as-tabelas).

A maioria das definições também aceita `requires`, uma lista de ids de mods ou namespaces de pacotes que precisam estar presentes, ou o arquivo é ignorado.

### Opções de pacotes

*como as definições funcionam*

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

| Chave                      | Obrigatória | Valor                 | Padrão                       | O que faz                                                                                                                                                                                                            |
| -------------------------- | ----------- | --------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| um nome de opção           | sim         | booleano ou um objeto |                              | O padrão da opção. `true` registra o conteúdo que ela controla, `false` deixa esse conteúdo de fora. Um objeto traz as três chaves abaixo                                                                            |
| `hide` no nível superior   | não         | booleano              | `false`                      | `true` mantém as opções deste pacote fora da tela de opções e do arquivo gerado por completo, enquanto elas ainda controlam conteúdo em seus padrões. `false` mostra as opções na tela de opções e no arquivo gerado |
| `default`                  | sim         | booleano              |                              | O valor da opção até o usuário alterá-lo: `true` registra o conteúdo que ela controla, `false` deixa esse conteúdo de fora. Um objeto sem um `default` booleano é ignorado, com um aviso                             |
| `hide` dentro de uma opção | não         | booleano              | `false`                      | `true` oculta só essa opção, que então não pode ser alternada e fica no padrão. `false` mostra a opção na tela de opções, onde ela pode ser alternada                                                                |
| `description`              | não         | texto                 | nenhum                       | Exibida sob o nome da opção na tela de opções                                                                                                                                                                        |
| `stages` no nível superior | não         | objeto                | `{"provider": "gamestages"}` | Não é uma opção: define onde ficam os estágios. `provider` é `gamestages` ou `tags`; veja o parágrafo abaixo                                                                                                         |

Um pacote pode trazer uma pasta `config` ao lado de `assets` e `data`, com arquivos JSON de opções verdadeiro/falso e seus padrões:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Um arquivo com `"hide": true` no nível superior mantém as opções desse pacote fora da tela de opções e do arquivo gerado por completo, enquanto as opções ainda controlam conteúdo em seus padrões. Duas situações pedem isso: conteúdo que não está pronto para ser lançado e pacotes de modelo, onde as opções são engrenagem que mantém as definições juntas e não uma escolha que alguém deva fazer. Remova a chave para publicá-los. O mesmo vale por opção: `"hide": true` dentro do objeto de uma opção oculta só essa, então um pacote finalizado pode carregar um interruptor para conteúdo inacabado, ou uma condição de modelo, sem que nenhum dos dois apareça:

    { "enablePackB": { "default": false, "hide": true } }

Como uma opção oculta não pode ser alternada, uma oculta com o padrão `true` fica efetivamente forçada com o valor `true`, para conteúdo que precisa continuar ligado à engrenagem de opções mas não é uma escolha.

Uma opção também pode ser um objeto com uma descrição, exibida sob o nome dela na tela de opções:

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

O objeto `stages` do nível superior não é lido como uma opção. Ele decide o que são os estágios com que `hasStage`, `addStage`, `removeStage` e as condições de estágio trabalham. `gamestages`, o padrão, faz deles estágios do GameStages quando o GameStages está instalado, de modo que os comandos do próprio GameStages e as checagens de estágio de outros mods também os enxergam. `tags`, ou um jogo sem GameStages, faz deles tags no jogador. O primeiro pacote que define `provider` decide: um pacote posterior que nomeie outro é registrado no log e ignorado, e o mesmo vale para um valor desconhecido. O pacote raiz não é lido para isso.

Na inicialização, os arquivos de opções do pacote viram um arquivo de config de verdade que pertence ao usuário, nomeado a partir do pacote, `rdploader/config/PackA.json`, criado com os padrões do pacote e mesclado nas atualizações do pacote, de modo que opções novas chegam sem tocar no que o usuário já definiu. As alterações valem na próxima inicialização do jogo, exceto uma opção que só as [entradas de idioma condicionais](04-crafting-loot-and-trade.md#entradas-de-idioma-condicionais) leem, que vale ao clicar em Concluído, e o botão Opções do pacote nas telas de seleção de mundo e de criação de mundo é onde um jogador as alterna. As opções pertencem apenas a pacotes nomeados, isto é, zips, já que o arquivo gerado leva o nome do pacote; arquivos soltos em `rdploader/assets` e `rdploader/data` não têm nome de pacote e não trazem opções, então compacte conteúdo solto em um pacote nomeado se ele precisar de um interruptor.

Se um desses arquivos não for JSON válido, ele é reescrito com os padrões do pacote, o seu arquivo antigo é mantido ao lado dele como `<pack>.json.bak`, e o log informa isso.

A lista `requires` de qualquer definição pode então nomear uma opção com uma entrada `config:`: `"requires": ["config:enableTestingContent"]` registra esse conteúdo só enquanto a opção for true, exatamente como um mod ausente o faria ser ignorado. Um nome simples verifica o arquivo de todos os pacotes e todo pacote que o define precisa concordar; `"config:PackA:enableTestingContent"` nomeia um pacote. Uma opção que nenhum pacote define conta como false e gera um aviso uma única vez.

Uma opção que controla algo com que um mundo foi criado é lembrada por esse mundo, registrada de novo toda vez que o mundo é salvo. Altere-a e abra o mundo de novo, e, quando a mudança deixa conteúdo que o mundo contém sem registro, é feito antes um backup do mundo, na pasta `backups` do próprio jogo, exatamente como a tela Editar mundo faz; se esse backup falhar, o mundo não é aberto. O primeiro jogador no overworld é informado de quais opções mudaram e, quando houve, de que a cópia foi feita.

Uma entrada `file:` controla por um arquivo ou pasta existente dentro da pasta do jogo, para acoplar conteúdo a algo fora dos pacotes do próprio RDPL, como o pacote de recursos de outro mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` registra o conteúdo só enquanto esse arquivo exato estiver instalado. O caminho é relativo à pasta do jogo, sempre com barras normais, e não pode conter `..`.

### Herdando definições

*como as definições funcionam*

Uma definição de bloco ou item pode partir de outra do mesmo tipo com `"inherits"`, nomeando o nome de registro de qualquer variante, e então substituir o que difere:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

O filho copia todas as estatísticas do arquivo do pai e da variante nomeada, a ordem dos arquivos nunca importa, as cadeias são resolvidas começando pelo pai, e um ciclo ou um pai ausente é registrado no log e deixa o filho como foi escrito. Os campos que o filho escreve substituem o valor herdado; as propriedades aninhadas das variantes são substituídas uma a uma, mas listas como `requires` são substituídas por inteiro, então escreva a lista completa que quiser. Blocos herdam apenas de blocos e itens apenas de itens.

Um arquivo de dimensão ou de bioma também pode herdar: ele nomeia outro arquivo do mesmo tipo como `namespace:caminho`, ou só pelo caminho se estiver no próprio namespace. Dimensões herdam apenas de dimensões e biomas apenas de biomas:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

O filho mantém tudo o que o arquivo do pai escreve e sobrescreve só o que ele mesmo escreve. Um valor simples ou uma lista substitui o herdado por inteiro, enquanto um objeto de nível superior, como `sky`, `terrain` ou `weather`, é mesclado um nível abaixo: as chaves que o filho escreve vencem, as que ele omite ficam as do pai, e tudo o que está aninhado mais fundo é substituído por inteiro. `requires` é herdado como qualquer outra lista, então o filho de um modelo desativado escreve `"requires": []`. Cadeias, círculos e um pai ausente são tratados como nos blocos, e o pai é a cópia desse arquivo do pacote que vence o nome do arquivo. Uma dimensão ou um bioma do vanilla sem arquivo seu não pode ser pai; um bioma pega as configurações do vanilla com `baseBiome`.

### Modelos de blocos e itens

*como as definições funcionam*

Um pai pode ser um modelo puro que nunca entra no jogo, já que a herança lê os próprios arquivos de definição, não o que foi registrado. Proteja o modelo com uma opção oculta forçada a `false`, e ele não registra nada enquanto suas estatísticas continuam herdáveis:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

O modelo nunca é registrado, enquanto `jacks_ore` é registrado com o material, o som, a ferramenta, a aba, os drops de experiência e a resistência do modelo, substituindo apenas a dureza. O filho precisa escrever o próprio `requires`, aqui esvaziado para uma lista vazia, porque, do contrário, herda o do pai e sumiria junto com ele.

O pai de uma dimensão ou de um bioma pode ser um modelo do mesmo jeito, protegido pela mesma opção forçada a `false`.

## O que você pode substituir

*como os pacotes funcionam*

- **Qualquer coisa na pasta de assets de um mod**, texturas, modelos, blockstates, arquivos de idioma, sons, fontes, textos de splash, livros-guia, manuais
- **Avanços, tabelas de saque, tags e funções**, do lado do servidor, então funcionam também em servidores dedicados
- **Receitas**, substitua a receita de um mod ou adicione as suas
- **Modelos de estrutura**, os arquivos `.nbt` que os mods usam para construções geradas, em `<namespace>/structures/`
- **Renomeações de registro**, mantenha mundos antigos funcionando quando um mod renomeia um bloco ou item
- **Remoções de receitas**, apague uma receita de criação por nome, namespace ou resultado
- **Trocas de receitas**, troque um item por outro em toda receita de criação e de cozimento que o use, veja [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)
- **Blocos e itens desativados**, tire qualquer bloco ou item de jogo, veja [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)
- **Injeções de saque**, adicione um grupo a uma tabela de saque em vez de substituí-la inteira
- **Remoções de saque**, tiram uma entrada ou um item de uma tabela de saque, ou a esvaziam, sem substituí-la
- **Drops de blocos**, acrescente ou substitua o que qualquer bloco solta ao ser quebrado, experiência incluída
- **Saque de jogadores**, sorteie uma tabela de saque quando um jogador morre, além do que ele carregava ou no lugar disso
- **Itens vinculados à alma**, mantenha os itens marcados após a morte e o renascimento
- **Propriedades de blocos, itens e poções existentes**, dureza, luz, tamanhos de pilha, comida em qualquer coisa, os efeitos de uma poção, veja [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)
- **Mobs existentes**, atributos, tarefas, cérebros, sons, flags e spawns de um mob que o jogo ou um mod já tem, veja [Alterando um mob existente](05-creatures-and-hazards.md#alterando-um-mob-existente)
- **Receitas de fornalha, tempos de queima de combustíveis, abas criativas e eventos de som**

O que um bloco solta é a tabela de saque dele nesta versão: para mudar o que a pedra solta, inclua `data/minecraft/loot_tables/blocks/stone.json` e, para acrescentar sem substituir, uma injeção de saque ou uma regra de [drops de blocos](04-crafting-loot-and-trade.md#drops-de-blocos), que também pode dar experiência.

O RDPL serve para substituir uma ou duas receitas, e as receitas do seu próprio conteúdo devem ser adicionadas no pacote ao lado dele. Para controle total de receitas em um modpack, KubeJS e CraftTweaker são as melhores opções, e um arquivo aqui ainda substitui o original por completo, então, para mudar um ingrediente ou descartar uma entrada de saque, use essas ferramentas.

## Pacotes do lado do servidor

*como os pacotes funcionam*

Um pacote pode viver só no servidor, com jogadores em clientes vanilla puros, sob uma restrição: **nada nele pode registrar coisa alguma**. O mod aceita qualquer remoto; o pacote decide. Um cliente vanilla joga com os registros com que veio, então um pacote que acrescenta a eles precisa estar dos dois lados.

| O servidor sozinho basta                                                                                                                                                                                                                                                                 | Precisa do pacote também no cliente                                                                                                           |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (seus geradores só de assets, e qualquer um que escreva `items`, `blocks` ou `entities` também precisa do cliente), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                        |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                          |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                               | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                         |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                         | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (pastas de cliente: sem cliente, deixe-as de fora) |
| toda a camada de controle, as configurações e a pré-geração                                                                                                                                                                                                                              |                                                                                                                                               |

A coluna da direita é um limite rígido: blocos, itens, tipos de entidade, sons e efeitos de poção que um cliente vanilla não tem não podem ser descritos a ele, e o portal próprio de uma dimensão é um dos blocos do pacote; as exposições só carregam junto com esse conteúdo. A coluna da esquerda funciona porque tudo ali ou roda inteiramente no servidor, ou chega ao cliente como entradas de pacote de dados que o vanilla já lê (biomas, regiões de cavernas, tipos de dimensão), ou chega por pacotes de rede que o vanilla já entende (o espaço de resultado da criação preenchido pelo servidor, pacotes de avanço comuns, recusas de passagens em mensagens de status e uma retenção de pré-geração feita de pacotes vanilla de modo de jogo/título/teletransporte).

Fica no servidor, e só o cliente próprio do mod o desenha: o `background` de uma barra de chefe, `heartColors` em um arquivo de corações, `tooExpensive` em um arquivo de bigorna, `enchantCosts` e `lapisCosts` em um arquivo de encantamento, os nomes de afixos e de encaixes de gemas, a dica de vinculado à alma, o `tooltip` de uma trava de receita, `hideInViewer`, `hide` e `tooltip` de uma regra de criação, o `rarity` de uma substituição, as chaves `sky` de uma dimensão que não sejam as definidas uma única vez ao carregar o mundo, o `ambience` dela e o clima `rain` e `wind`, e toda mudança de `sky` e `ambience` que um ambiente faça, incluindo os tons da estação. Com `vanillaClients` definido como `true`, cada um desses valores que um pacote define é nomeado no log, e o resto do arquivo continua valendo. A dica de vinculado à alma não entra no log, já que todo arquivo de vinculado à alma tem uma.

Configuração:

1. Defina `vanillaClients` como `true` na config (categoria `content`, exige reinício). Ele impõe a coluna da direita: essas pastas são ignoradas no carregamento e cada arquivo ignorado é nomeado no log, então um arquivo de bloco que escapou vira uma linha de log em vez de uma conexão recusada.
2. Mantenha as definições fora das pastas da direita mesmo assim; arquivos ignorados são peso morto. Onde o pacote referencia itens (o `hold` de uma passagem, `killedDrops`, resultados de receitas, trocas), nomeie apenas itens que o vanilla ou os outros mods dos dois lados do servidor forneçam. Um bioma que nomeia os blocos de solo do próprio pacote mantém o solo do bioma base, e uma dimensão aberta pelo próprio portal precisa desse bloco de portal, então envie os jogadores para lá por comando.
3. As variantes de entidades são tipos de entidade próprios nesta versão, então pertencem à coluna da direita: com `vanillaClients` definido como `true` elas são ignoradas, os spawns delas também, e o log as nomeia.
4. Instale no servidor como de costume, com o Blast Plaster, que o mod exige e que também não registra nada. Nada vai para as máquinas dos jogadores; `/rdpl` não existirá para eles.
5. Teste com uma entrada limpa de um cliente vanilla da mesma versão. As falhas são ruidosas: a conexão é recusada na porta, não quebra silenciosamente depois.
6. Três lacunas cosméticas aceitas: as receitas adicionadas pelo servidor funcionam, mas não aparecem no livro de receitas; a retenção enquanto o terreno é criado é uma retenção simples de espectador com o progresso na barra de ação, sem a neblina e o logo que o próprio cliente do mod desenha; e o diálogo de um aldeão chega como linhas de chat, com cada resposta como uma linha numerada para clicar, que executa `/rdplserver talk <number>`.

## Renomeações de registro

*como os pacotes funcionam*

`<namespace>/registry_remap/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

Quando um mod renomeia um de seus blocos ou itens, os mundos salvos antes da renomeação os perdem. Coloque um arquivo aqui para mapear o nome antigo para o novo:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Chave      | Obrigatória | Valor                                | Padrão | O que faz                                                                                                                                                                                                                                                                                                         |
| ---------- | ----------- | ------------------------------------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | sim         | nome de registro                     | nenhum | O registro a que os nomes pertencem. Os nomes da 1.12.2 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` e `minecraft:villagerprofessions` são lidos como seus registros modernos |
| `mapping`  | sim         | objeto de nome antigo para nome novo | nenhum | Cada nome antigo e o nome que ele tem agora                                                                                                                                                                                                                                                                       |

O registro é aquele a que a entrada pertence, nomeado como o jogo o nomeia: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` e assim por diante. As renomeações se encadeiam, então mapear A para B e depois B para C leva A direto a C.

## API de mods

*como os pacotes funcionam*

Um mod pode distribuir conteúdo RDPL dentro do próprio jar, então não precisa de um pacote separado. Coloque uma pasta chamada `rdploader` na raiz do jar e organize-a exatamente como um pacote:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

O que um mod distribui é um padrão, não uma substituição. Ele carrega abaixo de todo pacote da pasta de pacotes, então qualquer coisa que um autor de pacote escreva vence, e um mod só pode fornecer arquivos sob um namespace que declare no próprio arquivo de mods. Arquivos sob qualquer outro namespace são ignorados com um aviso, e o mesmo vale para uma pasta `rdploader` aninhada dentro de um namespace, então um mod não pode redefinir discretamente o conteúdo de outro mod ou de um autor de pacote.

Todo mod que distribui uma ganha uma entrada em `rdploader/config/mods.json` na primeira vez que é visto:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Campo      | Valores           | Padrão | O que faz                                                                                                                                                                       |
| ---------- | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` ou `false` | `true` | `true`: o conteúdo desse mod é usado. `false`: desliga o conteúdo desse mod, do jeito que `.disabled` desliga um pacote                                                         |
| `priority` | `-1` ou um número | `-1`   | `-1` mantém o mod abaixo de todo pacote; qualquer outro número o coloca na ordem de [prioridade](01-getting-started.md#organizando-pacotes) comum ao lado dos pacotes numerados |

Um pacote de mod nunca entra no nível de substituição de pacotes de recursos, seja qual for o valor de `overrideResourcePacks`, já que só um autor de pacote pode pedir isso com a letra `O`. O log marca os pacotes de mods e lista os pacotes do menor para o maior, então nada carrega sem ser visto.

## Pacotes escritos para 1.12.2

*como os pacotes funcionam*

Um pacote feito para a linha 1.12.2 carrega como está. O loader reconhece um pelo formato do `pack.mcmeta`, por pastas de definição em `assets/` sem `data/` ao lado, ou por um arquivo `.lang`, e o leva adiante. Um zip é convertido uma vez, dentro de si mesmo: todo arquivo que esta versão lê de modo diferente é gravado na pasta `versions/1.20.1/` do zip (1.21.1: `versions/1.21.1/`) com tudo abaixo já feito, e os arquivos da 1.12.2 na raiz ficam como estavam, então o mesmo zip ainda carrega na 1.12.2, como descreve [um zip para todas as versões](01-getting-started.md#organizando-pacotes). A conversão marca a pasta que grava com um arquivo `port.stamp` contendo a versão do RDPL. Um zip que já tem a pasta desta versão é lido por ela; quando o `port.stamp` nomeia outra versão do RDPL, a conversão grava a pasta de novo, substituindo todos os arquivos nela e nomeando cada um no log, e uma pasta sem `port.stamp`, como uma que o autor do pacote escreveu, nunca é convertida de novo. Os arquivos da 1.12.2 na raiz que a conversão substituiu, como definições em `assets/`, arquivos `.lang`, blockstates e modelos da 1.12.2 e texturas em `textures/blocks/` e `textures/items/`, não são lidos nesta versão; só os arquivos da raiz que a conversão deixa passar sem alterar, como sons, ainda são. O zip é gravado primeiro em um arquivo temporário e só substitui o original quando está completo. Arquivos soltos em `rdploader/assets` não são reescritos; eles são lidos pela mesma conversão toda vez que a pasta é varrida. Os arquivos que um gerador monta para um pacote desses são convertidos como os próprios arquivos do pacote, e um que não tem forma nesta versão, como um arquivo de dicionário de minérios, é descartado com um aviso.

- As pastas de definição passam de `assets/<namespace>/` para `data/<namespace>/`, e as pastas de dados do vanilla com elas: receitas, tabelas de saque, injeções de saque, avanços, funções e estruturas.
- `textures/blocks/` e `textures/items/` são servidas como `textures/block/` e `textures/item/`, nos modelos, nos mapas de pixels e nos próprios arquivos. Um modelo de item em `models/item/<file>/<variant>.json` é servido como `models/item/<variant>.json`.
- Todo id com metadados, `minecraft:wool:14` ou `minecraft:dye:4`, passa pelos data fixers do próprio jogo, o mesmo código que atualiza um mundo da 1.12.2, então sai como o bloco ou item em que se tornou: `minecraft:red_wool`, `minecraft:lapis_lazuli`. Um estado de bloco que sobreviveu à flattening como propriedade, `minecraft:log:1` para `minecraft:oak_log` com `axis=y`, sai como um objeto `properties`. Os ids do próprio pacote são resolvidos pelas suas definições: `mypack:materials:5` vira a variante cujo `meta` era 5, e `mypack:ruby_ore` a primeira variante do arquivo, já que cada variante é um bloco próprio aqui. Nomes de entidades e biomas são corrigidos do mesmo modo, e números de dimensão viram ids.
- `variants` mantêm suas chaves; `meta` é descartado e `oreDict` vira `tags` pelo mapeamento do dicionário de minérios para as tags de convenção. Um arquivo `oredict/*.json` vira um arquivo de tag de item para cada nome ao qual acrescenta ou do qual remove: uma remoção `-name` cai na lista `remove` da tag, e remover `*` substitui a tag. Um `creativeTab` simples assume o namespace do pacote, e um rótulo de aba do vanilla da 1.12.2 como `misc` vira a aba vanilla mais próxima.
- Um arquivo `.lang` é servido como o `.json` que o jogo lê, com `tile.mypack:file.variant.name` como `block.mypack.variant`, `item.` do mesmo jeito, `itemGroup.x` como `itemGroup.mypack.x`, `fluid.x` como as duas chaves de fluido e todo o resto como escrito.
- Um arquivo `.lang` em uma pasta `langgates/<name>/` é servido do mesmo jeito, então uma pasta de condição escrita para a 1.12.2 não precisa de nenhuma mudança.
- Um blockstate da 1.12.2 não é servido de forma alguma. Em vez dele, as texturas são lidas e servidas com os nomes que o gerador procura, `textures/block/<variant>.png` com `_top` e `_bottom` onde o blockstate tinha `end`, `top` ou `bottom`, de modo que o blockstate e os modelos são gerados para cada variante como seriam para um pacote escrito aqui.
- As receitas perdem o `data` e ganham ids achatados, `forge:ore_shaped` vira `minecraft:crafting_shaped` com ingredientes `ore` como `tag`, as tabelas de saque perdem `set_data` do mesmo modo, e o `item` com `data` de um avanço vira `items`. O `background` de um avanço passa de `textures/blocks/` para `textures/block/`.
- O vocabulário Forge da 1.12.2 de uma receita também é levado: um tipo de ingrediente `forge:ore_dict` ou `minecraft:item` é descartado, um ingrediente `minecraft:item_nbt` vira `forge:nbt` (1.21.1: `neoforge:components`) com seu nbt passado pelos data fixers, `minecraft:item_exists` vira `forge:item_exists` (1.21.1: toda condição assume o nome `neoforge`, sob `neoforge:conditions`), um item sem namespace assume o da receita, e `data` 32767 vira uma lista de todas as variantes. Uma `#CONSTANT` de um `_constants.json` de mod não pode acompanhar, e o log a nomeia. Onde quer que uma lista nomeie itens, `name:*` vira todas as variantes que o item tinha, e um valor único assume a primeira; isso alcança os resultados de `recipe_removals` e as remoções de `furnace`, que também são levados como itens. O `item` ou `with` de uma bigorna escrito como `name:*` vira uma lista de todas as variantes, e qualquer uma delas atende.
- As tabelas de saque renomeadas desde a 1.12.2 são renomeadas onde quer que um pacote nomeie uma: um alvo de `loot_injections`, um alvo de `loot_removals` e seus IDs de item, uma tabela de `player_loot` e uma entrada `loot_table` (1.21.1: seu `value`), então `minecraft:entities/zombie_pigman` vira `minecraft:entities/zombified_piglin`. `killed_by_player` com `inverse` vira uma condição `inverted`, `entity_properties` com `on_fire` vira um predicado `flags`, e nomes de `set_attributes` como `generic.maxHealth` viram `generic.max_health` (1.21.1: a operação assume o novo nome, e o `name` do modificador vira seu `id`).
- Uma substituição de um bloco da 1.12.2 que a flattening dividiu, como `overrides/minecraft/wool.json`, é lida como substituição de todo bloco em que ele se tornou, as dezesseis lãs, já que a 1.12.2 alterava todas as variantes de uma vez.
- O `gameLoopFunction` de um arquivo de regras do jogo vira a tag de função `#minecraft:tick`, gravada como `data/minecraft/tags/functions/tick.json`, já que a regra do jogo não existe mais. Os números de dimensão do próprio pacote são lidos pelos seus arquivos `dimensions`, então `"id": 7` em `dimensions/verdant.json` faz de 7 `mypack:verdant` onde quer que o pacote o nomeie. Os dois lados de um par `villageBlocks` são corrigidos, a chance é mantida, e um arquivo `registry_remap` pode manter os plurais `minecraft:blocks` e `minecraft:items` da 1.12.2.
- Um modelo de mundo que desliga toda estrutura que a 1.12.2 tinha em uma dimensão desliga também as estruturas que só esta versão tem ali: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` e `trail_ruins` na Superfície e `nether_fossils` no Nether. Deixe um dos nomes da 1.12.2 ligado e elas são deixadas em paz. As chaves de controle de gerador, `blockWorldGenerators` e suas companheiras, são deixadas de fora de um modelo convertido com uma linha no log, já que nada aqui as lê. As camadas de `generatorOptions` de um modelo plano têm os nomes de blocos corrigidos do mesmo modo, então `minecraft:grass` vira `minecraft:grass_block`.
- As funções são reescritas linha por linha para a sintaxe de comandos desta versão. Ids com valores de dados passam pelos mesmos data fixers, então `give @p minecraft:wool 1 14` vira `give @p minecraft:red_wool 1` e `give @p mypack:materials 1 5` dá a variante cujo `meta` era 5, e o nbt de itens, entidades e blocos é corrigido como seria em um mundo (1.21.1: o nbt de um item vira seus componentes). `testforblock`, `testfor` e `scoreboard players test` viram `execute if`, `execute <entity> <x> <y> <z> [detect ...]` vira `execute as ... at @s [positioned ...] [if block ...] run`, `effect` assume `give` e `clear`, `blockdata`, `entitydata` e `replaceitem` viram `data merge` e `item replace`, e `scoreboard teams` e `scoreboard players tag` viram `team` e `tag`. Os seletores trocam `score_X_min` e `score_X` por `scores`, `r` e `rm` por `distance`, `l` e `lm` por `level`, `m` por `gamemode`, `c` por `limit` e `sort`, e `rx` e `ry` por `x_rotation` e `y_rotation`. Números de encantamentos e efeitos, nomes de partículas e sons, números de modo de jogo e dificuldade, uma duração de `weather` em segundos e um `tp` relativo de outra entidade também são levados. Uma linha que a conversão não consegue levar é transformada em comentário (um `# ` antes da linha) e o log nomeia o arquivo, a linha e o motivo; a função continua carregando, sem essa linha, até que ela seja restaurada à mão. `block_drops` é levado como está, com seu `meta` incorporado ao nome do bloco ou às suas `properties`.
- O piso de um mundo plano da 1.12.2 ficava em y 0, e esta versão monta um mundo plano a partir do fundo em y -64, então a conversão desloca as alturas para baixo junto. Onde o `worldType` de um modelo de mundo é `flat` ou `superflat`, seu `worldSpawn` e `resetSendsTo` descem 64 (até o `worldMinHeight` quando ele o nomeia), e o mesmo vale para as alturas de `spawn`, `standIn` `at` e `spawnBox` de uma equipe e para o `opens.lobby` de um arquivo de pontuação quando todo modelo de mundo que o pacote traz é plano. Uma dimensão de pacote com terreno `flat` desloca seu `groundLevel`, e qualquer posição que nomeie essa dimensão, do mesmo modo (pelo seu `minHeight` quando ela tem um). As funções não dizem onde rodam, então, quando o overworld do pacote é plano, todo y absoluto nas suas funções desce 64, o `y` de um seletor incluído, e o log avisa uma vez; as alturas com `~` e `^` são deixadas em paz. Um mundo em terreno normal mantém todas as coordenadas, já que sua superfície continua no nível do mar.
- Um item derivado nomeia campos e métodos com os nomes Mojang nesta versão, então `toolMaterial` vira `tier`, `efficiency` vira `speed`, `hasEffect` vira `isFoil` e `getItemStackDisplayName` vira `getName`. Veja [Itens derivados](03-blocks-and-items-1.md#itens-derivados).
- Arquivos `soulbound`: `items` recebe o id puro nesta versão, já que as formas `:meta` e `:*` existem só na 1.12.2. A chave `nbt` lê a tag raiz da própria pilha, que é o dado personalizado a partir da 1.21.

O log traz uma linha de resumo por pacote convertido e uma linha para cada arquivo que moveu, deixou de fora ou não conseguiu levar, e toda chave que esta versão não lê mais ainda é nomeada pelo parser que a encontra. A conversão é um melhor esforço, não um pacote finalizado: leia essas linhas e termine à mão o que elas nomeiam, começando por qualquer linha de comando que ela transformou em comentário e qualquer textura para a qual não encontrou um nome. Faça essas correções na raiz do pacote ou em um zip separado, nunca na pasta `versions/` que a conversão gravou: outra versão do RDPL grava essa pasta de novo.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](01-getting-started.md) · [Próximo →](03-blocks-and-items-1.md)
