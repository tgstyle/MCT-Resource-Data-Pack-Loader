[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-2.md) · [Próximo →](05-creatures-and-hazards-1.md)

# Criação, saque e comércio

## Blocos e itens desativados

*criação, saque e comércio*

`<namespace>/disabled/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Tira blocos e itens de jogo sem desregistrá-los, então os mundos mantêm seus ids e apagar o arquivo traz tudo de volta. Conteúdo vanilla, de mods e de pacotes é tratado igualmente, inclusive os blocos e itens do próprio pacote, e um bloco desativado desativa seu item assim como um item desativado desativa seu bloco.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"]
}
```

| Chave            | Obrigatória | Valor                                    | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------- | ----------- | ---------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | não         | lista de nomes de blocos e itens         | nenhum  | O que é desativado. Metadados como terceira parte, `"thermalfoundation:material:128"`, desativam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` casa com todo nome que começa com o restante. `"@tab:buildingBlocks"` casa com todo item daquela aba criativa, escrito com o rótulo da aba como texto sensível a maiúsculas depois de `@tab:`; um rótulo desconhecido registra um erro no log, que lista os rótulos conhecidos, e não casa com nada                                                                                                                                        |
| `namespaces`     | não         | lista de ids de mods                     | nenhum  | Todo bloco e item do mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `oreDict`        | não         | lista de nomes do dicionário de minérios | nenhum  | Todo item registrado sob o nome, que passa a ficar vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hideOnly`       | não         | `true` ou `false`                        | `false` | Com `true`, o arquivo esconde o que lista apenas no JEI e no HEI. Esses blocos e itens continuam fabricáveis, colocáveis e utilizáveis                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `untag`          | não         | lista de nomes de blocos e itens         | nenhum  | Tira os itens listados de todos os nomes do dicionário de minérios de uma vez. Eles continuam no jogo, ao contrário dos desativados. Os nomes se escrevem como em `names`                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hideCategories` | não         | lista de ids de categorias do JEI        | nenhum  | Categorias de receitas do JEI a esconder, pelo id que o JEI dá à categoria, como `minecraft.smelting` para receitas de fornalha. Toda categoria listada some do JEI e do HEI, com as suas receitas. Vale em todo arquivo, qualquer que seja o valor de `hideOnly`, e não muda nada no jogo em si. Um id que nenhum plugin carregado registra vai para o log como erro, e a categoria continua aparecendo como antes. Não faz nada sem JEI ou HEI. Um pacote que esconde categorias sem um arquivo de desativação faz isso em um [arquivo de visualização](10-other-mods.md#arquivos-de-visualizador-de-receitas). |
| `fluids`         | não         | lista de nomes de fluido                 | nenhum  | Todo item que contém um destes fluidos, como um balde cheio, um item de tanque ou um canister, fica desativado como um item listado, e por isso não pode ser usado, colocado nem recolhido, e o fluido não pode ser retirado dele. Os nomes são os de fluido do 1.12.2, como `lava`; um nome que não é de um fluido registrado vai para o log como erro                                                                                                                                                                                                                                                           |
| `dimensions`     | não         | lista de dimensões                       | nenhum  | Limita o que o arquivo desativa para uso, colocação, coleta e varredura a estas dimensões, por id como `-1` ou por nome como `the_nether`. Receitas, saques e trocas continuam desativados em todos os lugares. Um arquivo sem este campo desativa em todos os lugares                                                                                                                                                                                                                                                                                                                                            |
| `requires`       | não         | lista de ids de mods                     | nenhum  | O arquivo é ignorado a menos que todos estejam carregados. Entradas `config:` e `file:` funcionam como em todo o resto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

Um bloco ou item desativado:

- sai de todas as abas criativas e da aba de busca, e fica oculto no JEI e no HEI
- não tem receita que o produza nem que o use: toda receita de criação com ele como resultado sai, e também toda receita de criação com um espaço que só ele pode preencher, junto com toda receita de fornalha que o derreta ou derreta algo até ele. Um espaço que também aceita outra coisa mantém sua receita, e um espaço de dicionário de minérios simplesmente perde a receita junto com o nome
- é retirado de todo nome do dicionário de minérios
- é removido de todo sorteio de saque de baús, mobs e pesca, de drops de blocos e de trocas de aldeões, e uma pilha dele solta desaparece
- não pode ser colocado, usado, usado para atacar nem coletado, e a pilha na mão é apagada quando um jogador tenta
- é apagado onde quer que uma pilha dele apareça: do inventário e do baú do Ender de um jogador ao entrar e a cada segundo depois, de qualquer contêiner quando um jogador o abre, de baús e outros inventários conforme o chunk deles carrega, e de um armazenamento de Ender do pack ao entrar e sempre que ele é aberto ou alcançado por automação. A varredura também cobre o que mobs e entidades carregam, verificado quando entram no mundo ou quando o chunk deles carrega: molduras de item, suportes de armadura e equipamento de mobs, baús de carrinho de mina, inventários de cavalos e aldeões e o armazenamento de entidades do pack, que também recusa uma pilha desativada vinda de automação
- é removido do mundo onde está colocado: cada bloco dele vira ar, junto com sua entidade de bloco, conforme seu chunk carrega, e de novo quando o chunk e seus vizinhos são populados, então um bloco que a geração de mundo decora também é varrido
- nunca é colocado por uma reação de fluido nem por uma troca `becomes` de dureza: uma reação ou troca que colocaria um bloco desativado não coloca nada, e o registro informa isso na inicialização

Para trocar blocos colocados por outra coisa em vez de removê-los, dê a eles uma linha `blockReplacements` como `thermalfoundation:ore=minecraft:stone` no modelo de mundo, veja [Substituições](09-control-2.md#substituições). Um bloco que o processo de substituição troca fica por conta dele. As receitas que outro mod mantém dentro de suas próprias máquinas pertencem a esse mod e não são alcançadas. Os arquivos são lidos uma vez na inicialização, e `content.disabled` na config desativa a pasta, o que exige reinício.

Para esvaziar um nome do dicionário de minérios enquanto seus itens continuam em jogo, use `"-name": ["*"]` em um arquivo de [dicionário de minérios](03-blocks-and-items-2.md#dicionário-de-minérios).

## Bloqueios de itens

*criação, saque e comércio*

`<namespace>/item_locks/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Oculta itens das abas criativas, da busca criativa e do JEI de um jogador até que ele conquiste um avanço.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team"
}
```

| Chave                                                                                                   | Obrigatória | Valor                                    | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | sim         | `namespace:path`                         | nenhum  | O avanço que o jogador precisa ter conquistado para que esses itens apareçam para ele. Um arquivo sem este campo nem uma das chaves de condição abaixo continua bloqueado para todos, assim como um que cita um avanço que nenhum pack define; o registro avisa ao iniciar o servidor                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em um bloqueio de receita           | nenhum  | A posição que um jogador precisa ter, verificada como em um bloqueio de receita. Com `advancement` definido, o jogador precisa dos dois                                                                                                                                                                                             |
| `data`                                                                                                  | não         | objeto ou lista de objetos               | nenhum  | Verificações de dados sincronizados que o jogador precisa atender, escritas como o `data` de um portão de spawn. Todas as verificações precisam valer                                                                                                                                                                               |
| `worn`                                                                                                  | não         | nome de item                             | nenhum  | Um item que o jogador precisa vestir em um slot de armadura, ou em um slot de Baubles quando Baubles está instalado                                                                                                                                                                                                                 |
| `gate`                                                                                                  | não         | id de portão                             | nenhum  | Um [portão](06-the-world-2.md#passagens) que o jogador precisa ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                               |
| `names`                                                                                                 | não         | lista de nomes de itens                  | nenhum  | O que é bloqueado. Metadados como terceira parte, `"thermalfoundation:material:128"`, bloqueiam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` casa com todo nome que começa com o restante. `"@tab:buildingBlocks"` casa com todo item daquela aba criativa, como em um arquivo de desativação              |
| `namespaces`                                                                                            | não         | lista de ids de mods                     | nenhum  | Todo item do mod                                                                                                                                                                                                                                                                                                                    |
| `oreDict`                                                                                               | não         | lista de nomes do dicionário de minérios | nenhum  | Todo item registrado sob o nome                                                                                                                                                                                                                                                                                                     |
| `fluids`                                                                                                | não         | lista de nomes de fluido                 | nenhum  | Todo item que contém um destes fluidos, como um balde cheio ou um item de tanque. Os nomes são nomes de fluido do 1.12.2, como `lava`                                                                                                                                                                                               |
| `recipes`                                                                                               | não         | `true` ou `false`                        | `false` | `true` também barra a criação: uma receita de criação cujo resultado é um destes itens mostra um espaço de resultado vazio enquanto o bloqueio está fechado para aquele jogador, do mesmo jeito que um [bloqueio de receita](#bloqueios-de-receitas) faz. Um jogador que cumpriu o bloqueio cria normalmente                        |
| `tooltip`                                                                                               | não         | texto                                    | nenhum  | Uma linha acrescentada à dica de um item bloqueado enquanto a condição de `team`, `notTeam`, `anyTeam` ou de placar do jogador falha. O cliente vê os times sempre e um placar só quando o placar enviou esse objetivo, então um bloqueio que espera por `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou um avanço não mostra linha |
| `requires`                                                                                              | não         | lista de ids de mods                     | nenhum  | O arquivo é ignorado a menos que todos estejam carregados. Entradas `config:` e `file:` funcionam como em todo o resto                                                                                                                                                                                                              |

Um item bloqueado fica oculto nas abas criativas, na busca criativa e no JEI de um jogador até que ele conquiste o avanço. Isso vale para cada jogador, e o servidor informa a cada cliente quais bloqueios estão abertos para aquele jogador. Uma lista aberta do JEI é atualizada na próxima troca de tela. Um bloqueio muda apenas o que as listas mostram: o uso é segurado pelos [Bloqueios de receitas](#bloqueios-de-receitas) e por `anvils`, e [Blocos e itens desativados](#blocos-e-itens-desativados) retira um item de jogo para todos. Vários arquivos se acumulam, e um item que corresponde a dois arquivos exige os dois avanços. Um arquivo que não seleciona nenhum item é ignorado e o registro avisa. `content.itemLocks` na config desativa a pasta. A dica mostra onde o item é visível, como o inventário de um jogador; um item fechado continua oculto das abas criativas, da busca e do JEI.

## Pesos de itens

*criação, saque e comércio*

`<namespace>/weights/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Dá aos itens um peso carregado e um limite de carga, e deixa o jogador mais lento em degraus conforme a carga passa desse limite. O recurso fica desligado enquanto nenhum peso estiver carregado, e definir `content.weights` como `false` na config também o desliga.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Chave             | Obrigatória | Valor                      | Padrão      | O que faz                                                                                                                      |
| ----------------- | ----------- | -------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | não         | lista de ids de mods       | nenhum      | O arquivo é ignorado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todo o resto      |
| `unit`            | não         | texto                      | `""`        | Rótulo dos números, como `kg`. O último arquivo a definir vence                                                                |
| `default`         | não         | número a partir de 0       | `0`         | Peso de qualquer item que nenhuma entrada nomeie. `0` deixa livres os itens sem nome                                           |
| `limit`           | não         | número acima de 0          | nenhum      | O limite de carga. Sem ele, os pesos são contados, mas nada é aplicado                                                         |
| `hardLimit`       | não         | número acima de 0          | nenhum      | Um teto rígido como múltiplo de `limit` (`1.1` quer dizer 110 por cento). Acima dele, é recusado o que `hardLimitMode` indicar |
| `hardLimitMode`   | não         | `pickup`, `take` ou `both` | `both`      | Qual forma de ganhar itens o teto rígido recusa, veja abaixo                                                                   |
| `stackBudget`     | não         | número acima de 0          | nenhum      | Reduz o tamanho máximo de pilha de cada item com peso para este valor dividido pelo peso do item, veja abaixo                  |
| `stackBudgetMin`  | não         | número inteiro de 1 a 64   | `1`         | O menor tamanho máximo de pilha que `stackBudget` define                                                                       |
| `bonuses`         | não         | lista de entradas de bônus | nenhum      | Cada uma soma ao limite enquanto a condição vale, veja abaixo                                                                  |
| `tiers`           | não         | lista de entradas de nível | nenhum      | Degraus de sobrecarga, veja abaixo                                                                                             |
| `containerFactor` | não         | número a partir de 0       | `1.0`       | Parcela do conteúdo de um contêiner carregado que conta. O peso do próprio contêiner sempre conta por inteiro                  |
| `countContents`   | não         | `none`, `rdpl` ou `all`    | `rdpl`      | Quais contêineres carregados contam o conteúdo, veja abaixo                                                                    |
| `wornFactor`      | não         | número a partir de 0       | `1.0`       | Parcela dos slots de armadura e Baubles que conta                                                                              |
| `creative`        | não         | booleano                   | `false`     | `true`: jogadores no modo criativo ficam sobrecarregados. `false`: não ficam. Espectadores nunca ficam                         |
| `tooltip`         | não         | booleano                   | `true`      | `true`: as dicas dos itens mostram os pesos, veja abaixo. `false`: não mostram                                                 |
| `hud`             | não         | objeto                     | veja abaixo | A barra de peso e a linha do inventário, veja abaixo                                                                           |
| `items`           | não         | lista de entradas de item  | nenhum      | O peso de cada item ou grupo, veja abaixo                                                                                      |

`items` é uma lista de entradas. Cada uma recebe `weight` (um número a partir de 0, obrigatório; uma entrada sem ele é ignorada, com uma linha no registro) e pelo menos uma forma de escolher os itens: `names` (as mesmas formas do resto: `namespace:name`, `namespace:name:meta`, `namespace:name:*` para todos os metadados, e um `*` final para todo nome que começa com o restante; um nome de bloco pesa o seu item), `namespaces` (todo item do mod) ou `oreDict` (todo item registrado sob o nome). Quando mais de uma regra casa com um item, vence a mais específica, nesta ordem: a chave `weight` no arquivo do item, do bloco ou de um override; uma entrada `names` com metadados; uma entrada `names`; `oreDict`; `namespaces` ou um prefixo `*` final; e `default`.

`bonuses` é uma lista de entradas que cada uma soma `add` ao limite enquanto uma condição vale. `add` é um número, obrigatório, e pode ser negativo. `advancement` (`namespace:path`) vale depois que o jogador o conquistou, e `worn` (uma lista de nomes de itens) vale enquanto um deles estiver vestido em um slot de armadura, na mão secundária ou em Baubles, e aceita as mesmas formas de `names` em `items`: `namespace:name:meta`, `namespace:name:*`, um `*` no fim e `#oreName` para um nome do dicionário de minérios. Uma entrada que define `advancement` e `worn` conta quando qualquer um dos dois vale. `data` (verificações de dados sincronizados, escritas como o `data` de um portão de spawn) e as chaves de posição `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` e `dietCount` (como em um bloqueio de receita) também precisam valer, e uma entrada que define só estes conta enquanto eles valem. Uma entrada sem nenhuma dessas condições é ignorada, e o registro informa. Um `advancement` que nenhum pack define é citado no registro ao iniciar o servidor e após um refield, e esse bônus nunca se aplica.

`tiers` é uma lista de degraus, ordenada por `above`, que é um múltiplo de `limit` (`0.75` quer dizer 75 por cento). Vale o nível mais alto atingido, e os níveis não se acumulam. Cada degrau recebe `above` (um número acima de 0, obrigatório), `speed` (de -1 a 0, padrão `0`, a mudança na velocidade de movimento, então `-0.25` é 25 por cento mais lento), `sprint` (booleano, padrão `true`, `false` impede de correr), `jump` (booleano, padrão `true`, `false` impede de pular), `exhaustion` (um número a partir de 0, padrão `0`, exaustão extra de fome por segundo), `effects` (uma lista dos mesmos objetos que os efeitos de comida recebem, mantida enquanto o jogador está no nível e renovada a cada 2 segundos, com partículas ocultas) `color` (uma cor hexadecimal, como `FF8800`, padrão `FFFFFF`, a cor da barra de peso enquanto o jogador está no nível), e `message` (texto ou uma chave de idioma, mostrado na barra de ação quando o jogador entra no nível).

O que o jogador vê: com `tooltip` definido como `true`, a dica de um item termina em uma linha cinza com o peso dele, mais o peso da pilha inteira quando há mais de uma, e um contêiner carregado acrescenta uma linha com o peso do conteúdo. `hud` aceita `show` (`never`, `tiers` ou `always`, padrão `tiers`, que mostra a barra só quando o primeiro nível é atingido) e `inventory` (booleano, padrão `true`, uma linha com o total e o limite sob a janela do inventário), `anchor` (`hotbar`, `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right`, padrão `hotbar`, a borda ou o canto da tela onde a barra é posicionada) e `x` e `y` (números inteiros, padrão `0`, em pixels escalados a partir dessa âncora; um `x` positivo move a barra para a direita e um `y` positivo para baixo, sem limite de tela). Com `hotbar`, a barra fica à direita da barra de atalhos. Ela fica cheia em `limit` vezes `hardLimit` (em `limit` sem `hardLimit`) e assume a `color` do nível atual. Nada disso é desenhado enquanto a opção de config `vanillaClients` estiver ligada. `actionBar` (booleano, padrão `false`) é a única chave de `hud` que os clientes vanilla veem: com `true`, o servidor põe uma linha na barra de ações a cada mudança de nível do jogador, como `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, que é a linha que `/rdplserver weight` imprime.

`hardLimit` recusa itens que levariam o jogador além de `limit` vezes `hardLimit`. Com `pickup` ou `both`, o jogador pega de uma pilha largada apenas o que cabe, o resto fica no chão, e a barra de ação avisa que está pesado demais. Com `take` ou `both`, um clique que levaria o jogador além do teto é recusado e nada se move: tirar de um baú ou outro contêiner, a saída de uma mesa de criação ou de uma fornalha, ou um contêiner carregado aberto (na proporção de `containerFactor`, então nunca com `1`). Um clique esquerdo ou shift-clique pesa a pilha inteira, um clique direito a metade dela arredondada para cima, e a barra de ação avisa que está pesado demais. Não verificado: um shift-clique na saída de uma mesa de criação pesa só a primeira fabricação, e um slot de outro mod que sobrescreve `canTakeStack` sem chamar o original, como o `SlotItemHandler` do Forge usado por muitos blocos de armazenamento modificados, ou um slot do Baubles. `stackBudget` define o tamanho máximo de pilha de cada item como `stackBudget` dividido pelo peso dele, arredondado para baixo, nunca abaixo de `stackBudgetMin` e nunca acima do tamanho máximo próprio do item. Um item com vários pesos de metadados usa o mais pesado; itens com durabilidade, itens que já empilham de 1 em 1 e itens de peso 0 mantêm o tamanho máximo de pilha. `/give` e outros comandos então recusam uma quantidade acima do novo tamanho máximo de pilha.

O que conta como carregado: o inventário principal e a barra de atalhos, a mão secundária, a pilha no cursor, os slots de armadura e Baubles (vezes `wornFactor`), um bloco carregado com o recurso de transporte do RDPL, e os contêineres carregados conforme `countContents` permite. Um baú aberto, o baú do End e os itens no chão não contam. `countContents` aceita `none` (só o próprio item contêiner), `rdpl` (bolsas e itens contêiner do RDPL) ou `all` (também qualquer outro item carregado que tenha itens dentro, como uma shulker box ou a mochila de outro mod, por meio de um item handler ou de um `BlockEntityTag` com uma lista `Items`, aninhado até 3 níveis). `containerFactor` define a parcela do conteúdo de um contêiner que conta.

Os valores são guardados em milésimos. O total é atualizado ao pegar, jogar fora, criar, fundir, usar, colocar, abrir e fechar um contêiner, ao entrar, ao renascer, ao trocar de dimensão e nos avanços, e também é verificado a cada meio segundo. Um valor inválido registra um erro que nomeia o arquivo e é ignorado. Operadores podem ler o total de um jogador com `/rdplserver weight [player]`. A velocidade é um modificador de atributo e não precisa de mod no cliente, então os pesos funcionam com clientes vanilla.

## Receitas de fornalha e combustíveis

*criação, saque e comércio*

`<namespace>/furnace/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Acrescenta e remove receitas de fundição.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0 }
  ]
}
```

Um arquivo pode trazer `requires`, uma lista de ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes; do contrário o arquivo é ignorado.

Entradas em `add`:

| Chave        | Obrigatória | Valor        | Padrão | O que faz                                                                                                                 |
| ------------ | ----------- | ------------ | ------ | ------------------------------------------------------------------------------------------------------------------------- |
| `input`      | sim         | nome de item | nenhum | O que entra. Um nome que começa com `#` é um nome de dicionário de minérios e adiciona uma receita para cada item sob ele |
| `output`     | sim         | nome de item | nenhum | O que sai                                                                                                                 |
| `count`      | não         | int          | `1`    | Quantos saem                                                                                                              |
| `experience` | não         | número       | `0.0`  | Experiência por fundição. O minério de ferro dá 0.7                                                                       |

Uma adição cuja entrada já é fundida por alguma receita é ignorada, e o log informa em que essa entrada se funde agora; remova essa receita no mesmo arquivo para substituí-la.

As entradas em `remove` são um nome de item simples, que remove toda receita que o produz, ou um objeto que cita `input`, `result` ou ambos para restringir a remoção. Um `input` que começa com `#` é um nome de dicionário de minérios e remove as receitas de todo item sob ele. Uma remoção que não cita nenhum dos dois é ignorada, e o log avisa.

`<namespace>/fuels/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Chave      | Obrigatória  | Valor                          | Padrão | O que faz                      |
| ---------- | ------------ | ------------------------------ | ------ | ------------------------------ |
| `item`     | uma das duas | nome de item                   | nenhum | O item que queima              |
| `oreDict`  | uma das duas | nome do dicionário de minérios | nenhum | Tudo sob esse nome queima      |
| `burnTime` | sim          | int, ticks                     | `0`    | O carvão é 1600, uma tábua 300 |

## Remoções de receitas

*criação, saque e comércio*

`<namespace>/recipe_removals/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam. Apaga receitas de criação. Uma receita sai quando qualquer um dos seletores casa com ela, ou, com `match` definido como `all`, quando todas as chaves listadas no arquivo casam com ela.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
  "includeScripted": true
}
```

Com `match` definido como `all`, um arquivo remove só as receitas que atendem a todas as chaves que ele lista. Este remove os arcos que levam fio:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Um nome de item em `inputs` também pode ser `@tab:` seguido do rótulo de uma aba criativa, que vale por todo item daquela aba (`outputs` não aceita isso). Este remove toda receita que usa um item da aba de blocos de construção:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

| Chave             | Obrigatória | Valor                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                     |
| ----------------- | ----------- | ---------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de strings       | nenhum  | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                |
| `includeScripted` | não         | booleano               | `false` | `true`: este arquivo também remove as receitas poupadas citadas abaixo; `false`: elas continuam                                                                                                                                                                                               |
| `names`           | não         | lista                  | nenhum  | Nomes de receitas a remover. Um `*` no fim casa com todo nome que começa com aquele texto                                                                                                                                                                                                     |
| `namespaces`      | não         | lista                  | nenhum  | Toda receita desses namespaces                                                                                                                                                                                                                                                                |
| `outputs`         | não         | lista de nomes de item | nenhum  | Toda receita que cria um desses itens. Um nome que começa com `#` é um nome de dicionário de minérios e casa com toda receita cujo resultado está nele                                                                                                                                        |
| `inputs`          | não         | lista de nomes de item | nenhum  | Toda receita com um ingrediente em que um desses itens encaixa. Um nome que começa com `#` é um nome de dicionário de minérios                                                                                                                                                                |
| `regex`           | não         | lista de texto         | nenhum  | Uma expressão regular Java que casa com qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore com `^` e `$`), como `minecraft:oak_.*`                                                                                                                        |
| `types`           | não         | lista                  | nenhum  | Não disponível no 1.12.2, que não tem tipos de receita. O log avisa uma vez por arquivo e a chave é ignorada. Com `match` definido como `all`, um arquivo que lista `types` não seleciona nada, e o log avisa                                                                                 |
| `paths`           | não         | lista                  | nenhum  | Não disponível no 1.12.2, que lê os ingredientes do objeto da receita. O log avisa uma vez por arquivo e a chave é ignorada                                                                                                                                                                   |
| `groups`          | não         | lista de texto         | nenhum  | Toda receita cujo texto `group` está entre estes                                                                                                                                                                                                                                              |
| `match`           | não         | `any` ou `all`         | `any`   | `any`: uma receita é selecionada quando qualquer chave listada casa. `all`: só quando todas as chaves listadas casam; dentro de uma chave, basta qualquer um dos valores dela. Qualquer outro valor registra uma linha no log e não seleciona nada. Cada arquivo mantém o seu próprio `match` |

Receitas que outro mod registrou depois das do próprio mod, e as de CraftTweaker, KubeJS e GroovyScript, são poupadas da remoção e do bloqueio de receitas. Um arquivo com `includeScripted` definido como `true` as remove também; o bloqueio de receitas continua poupando-as. Uma receita que o seletor não consegue ler, como a de outro mod que dá erro ao ser lida, é pulada com uma linha no log e não é selecionada.

## Trocas de receitas

*criação, saque e comércio*

`<namespace>/recipe_swaps/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam. Troca um item por outro em receitas de criação e de cozimento, sem reescrever cada receita à mão.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Um arquivo que define restos em vez de trocas:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 }
  ]
}
```

| Chave       | Obrigatória                                                                                            | Valor                | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | ------------------------------------------------------------------------------------------------------ | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | não                                                                                                    | lista de ids de mods | nenhum | O arquivo só é lido quando todos esses mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `swaps`     | sim, a menos que o arquivo tenha `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | lista                | nenhum | As trocas, aplicadas em ordem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `transfer`  | não                                                                                                    | objeto               | nenhum | Um arquivo com `transfer` e um objeto `recipes`, e sem `swaps`, faz as receitas de criação indicadas levarem dados da grade para o resultado, como descrito em Transferência abaixo                                                                                                                                                                                                                                                                                                                           |
| `remainder` | não                                                                                                    | lista                | nenhum | Um arquivo com `remainder` e um objeto `recipes`, e sem `swaps`, define o que as receitas de criação indicadas deixam na grade: cada entrada tem um `ingredient` (nome de item ou nome de dicionário com `#`) e um item `returns`, mais um `slot` opcional (o índice da grade a partir de 0, como em Regras de criação; sem ele, todo slot conta). Cada `ingredient` consumido deixa `returns`, no lugar do que deixava antes. `recipes` aceita os seletores de [Remoções de receitas](#remoções-de-receitas) |

Entradas em `swaps`:

| Chave      | Obrigatória | Valor        | Padrão       | O que faz                                                                                                                                                                                                                                                                   |
| ---------- | ----------- | ------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sim         | objeto       | nenhum       | O que é substituído: `names` (com um valor de metadados como terceira parte, `:*` para todos, ou um `*` no final), `namespaces` e `oreDict`, as chaves de [Blocos e itens desativados](#blocos-e-itens-desativados)                                                         |
| `to`       | sim         | nome de item | nenhum       | O que ocupa o lugar, com um valor de metadados opcional, como `thermalfoundation:material:128`. Um curinga ou item desconhecido pula a entrada e o log avisa                                                                                                                |
| `output`   | não         | booleano     | `false`      | `true`: também substitui `from` onde ele é o que uma receita produz. A quantidade permanece. `false`: as saídas ficam como estão                                                                                                                                            |
| `recipes`  | não         | objeto       | cada receita | Limita a troca às receitas de criação que o seu seletor escolhe, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Uma entrada com `recipes` deixa as receitas de fornalha em paz, já que elas não têm nome                          |
| `types`    | não         | lista        | nenhum       | Não é lida na 1.12.2, que não tem tipos de receita. A entrada continua funcionando para receitas de criação e de fornalha, e o log diz `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                |
| `except`   | não         | objeto       | nenhum       | Deixa de fora as receitas que seleciona: as chaves de `recipes` e também `outputs`, os nomes de itens ou nomes com `#` do que uma receita produz                                                                                                                            |
| `to` + NBT | não         | texto        | nenhum       | `to` pode levar NBT depois do nome, como `mod:sword{Tier:2}`. Um espaço trocado então aceita apenas itens com esse NBT, e um resultado trocado o carrega. A 1.12.2 não mexe nas entradas de fornalha com ele. Na 1.21.1 e na 26.x cada componente deve ser exatamente igual |
| `paths`    | não         | lista        | nenhum       | Não é lida na 1.12.2. A entrada continua funcionando para receitas de criação e de fornalha, e o log diz `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                              |

Um slot que aceita só itens `from` vira `to`. Um slot que também aceita outros itens mantém esses e passa a aceitar `to` também, mas perde a ligação com o dicionário de minérios, então um item adicionado depois a esse nome não é pego ali. Um item oculto nas abas criativas também sai desse slot.

Na 1.12.2 um `to` que começa com `#` é um nome do dicionário de minérios, então um espaço trocado aceita qualquer item sob ele. As entradas de fornalha ficam como estão, e `output` é registrado no log e ignorado com ele. A 1.12.2 alcança apenas receitas de criação e de fornalha. Não há tipos de receita, então nada fora delas é reescrito.

Um `to` que o próprio `from` também inclui é mantido: os outros itens de `from` são trocados, e um slot que só contém `to` fica como está. Um ingrediente de fornalha não é trocado quando `to` já vira outra coisa na fornalha, e o log indica essa receita.

As trocas rodam quando o carregamento termina, depois que remoções e bloqueios de receitas escolheram suas receitas, então eles ainda julgam uma receita pelo que ela produzia antes da troca. [Blocos e itens desativados](#blocos-e-itens-desativados) e os [bloqueios de receitas](#bloqueios-de-receitas) enxergam a receita já trocada.

Receitas de criação com forma e sem forma, do vanilla e do Forge, são reescritas, além da fornalha. Uma receita de outro mod com tipo próprio que cite um item trocado fica como está, e o log cita o tipo uma vez com um exemplo. O log resume: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, e `Left N recipe(s) of N type(s) alone` quando alguma ficou.

Transferência: um arquivo que faz o resultado manter os dados de um ingrediente e pegar partes de outro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Chave    | Obrigatória | Valor                                     | Padrão | O que faz                                                                                                                                                                                                                                                                                                                       |
| -------- | ----------- | ----------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | sim         | `armor`, `tool`, `weapon`, item ou `#ore` | nenhum | O ingrediente cujos dados o resultado mantém inteiros, o dano incluído. `armor`, `tool` e `weapon` casam pelo tipo de item; um nome de item ou um nome de dicionário de minérios com `#` casa com esse item                                                                                                                     |
| `source` | sim         | `book`, item ou `#ore`                    | nenhum | O ingrediente de onde vêm as partes de `take`. `book` é um livro encantado, cujos encantamentos guardados contam como os encantamentos dele                                                                                                                                                                                     |
| `take`   | sim         | lista                                     | nenhum | As partes tiradas de `source`: `enchantments` se juntam ao resultado, valendo o nível mais alto, e um encantamento que o resultado não aceita, ou que briga com um que ele já tem, é pulado, como faz uma bigorna; `name` define o nome personalizado; `damage` define o dano; `nbt` junta o resto da tag, sem os encantamentos |

O primeiro ingrediente que casa na grade é usado para cada parte, e os dois precisam estar em slots diferentes. A receita é embrulhada, então a prévia do slot de resultado, um clique normal e um shift-clique dão o mesmo resultado, e um cliente vanilla vê isso pela atualização do slot. O log resume: `Gave N crafting recipe(s) a transfer`.

Reescritas de receitas: um arquivo em `recipe_swaps` que tem `template`, `edit`, `script` ou qualquer um deles juntos, e não precisa de `swaps`, muda receitas pelo seu JSON. Ele cobre as receitas que o limite `recipes` e a lista `types` nomeiam, e quando os dois são dados, a receita precisa casar com ambos. Na 1.12.2, uma reescrita alcança as receitas de criação que vêm de um arquivo de receita: as do vanilla, os arquivos `assets/<mod>/recipes` de um mod e a pasta `recipes` do próprio pack. O JSON é o da receita da 1.12.2, então um resultado é `result.item`, `result.data` e `result.count`, e um slot de dicionário de minérios é `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Um item com subtipos, como a tinta, precisa de `data` em todo item que um template escreve, como `"data": 0`; sem ele a forma reescrita não é reconhecida e a receita fica intacta.

Edição: um arquivo que dobra a quantidade de resultado de cada receita de tábuas e define o grupo dela.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Template: um arquivo que troca cada receita nomeada por uma receita sem forma que mantém a quantidade do resultado.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Script: um arquivo que faz cada receita de graveto nomeada render 8.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Chave        | Obrigatória                | Valor         | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------ | -------------------------- | ------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                        | lista de mods | nenhum | O arquivo só é lido quando todos esses mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `recipes`    | um de `recipes` ou `types` | objeto        | nenhum | Quais receitas, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas): `names` (um `*` no final casa com todo nome que começa com esse texto), `namespaces`, `regex`, uma lista de expressões testadas contra o id inteiro da receita, como `minecraft:iron_ingot`, onde casar em qualquer ponto conta, e também `outputs`, `inputs`, `groups` e `types`. Na 1.12.2, `inputs`, `outputs` e `groups` leem a receita registrada, e `types` dentro de `recipes` é ignorado. Um `regex` que não é válido é registrado no log e o arquivo é pulado                               |
| `types`      | um de `recipes` ou `types` | lista         | nenhum | A string `type` do JSON da receita, com um `*` no final para um prefixo, como em `types` de uma troca. Um tipo escrito sem namespace, como faz o vanilla, conta no namespace da própria receita, então `crafting_shaped` num arquivo do vanilla é `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                 |
| `template`   | não                        | objeto        | nenhum | A receita vira este objeto. Em toda string, `{path}` é trocado pelo que a receita antiga tem naquele caminho com pontos, como `{result.item}` ou `{ingredients.0.item}`. Uma string que é só um marcador recebe o valor como ele é, seja número, texto, objeto ou lista. Um marcador dentro de um texto maior precisa de um valor único; do contrário a receita fica como está e o log diz por quê. Um caminho que a receita antiga não tem deixa a receita como está. Um template que não é um objeto é registrado no log e ignorado. As condições da receita são mantidas quando o template não tem nenhuma |
| `edit`       | não                        | lista         | nenhum | Alterações feitas na receita, em ordem. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `script`     | não                        | texto         | nenhum | JavaScript que altera cada receita casada, veja abaixo. Não junto com `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scriptFile` | não                        | caminho       | nenhum | O mesmo, como um caminho em `scripts/` no mesmo namespace, terminando em `.js`, veja [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

| Chave de `edit` | Obrigatória            | Valor              | Padrão    | O que faz                                                                                                                                                                                                                            |
| --------------- | ---------------------- | ------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `op`            | sim                    | texto              | nenhum    | `set` coloca `value` em `path`, criando-o quando falta, desde que a parte acima dele exista. `replace` coloca `value` em `path` e exige que o caminho exista. `multiply` multiplica o número em `path` por `by`                      |
| `path`          | sim                    | caminho com pontos | nenhum    | Onde no JSON da receita, como `cookingtime`, `result.count` ou `ingredients.0.item`. Um caminho com uma parte vazia é registrado no log e a alteração é pulada                                                                       |
| `value`         | para `set` e `replace` | qualquer JSON      | nenhum    | O que colocar ali. Um `value` faltando é registrado no log e a alteração é pulada                                                                                                                                                    |
| `by`            | para `multiply`        | número             | nenhum    | O fator. Um `by` faltando ou não numérico é registrado no log e a alteração é pulada                                                                                                                                                 |
| `round`         | não                    | texto              | `nearest` | Para `multiply` num número inteiro: `nearest`, `down` ou `up`. Um número positivo nunca arredonda para 0, vira 1. Um número escrito com ponto decimal continua decimal. Qualquer outro valor é registrado no log e `nearest` é usado |

Um script de reescrita roda uma vez para cada receita casada, depois da lista `edit` e do `template` do arquivo. O script precisa avaliar para uma função, então envolva-o em parênteses como no exemplo. A função recebe o JSON da receita como texto, nada mais, e devolve texto JSON ou um objeto, que vira a receita. Uma receita fica como estava antes do script quando a função devolve null ou nada, devolve algo que não é um objeto JSON, devolve uma receita que não é válida ou falha. Um script que falha ou passa de 50 ms não é chamado de novo até o próximo recarregamento, então as outras receitas desse arquivo continuam como estavam. O log registra cada caso uma vez por arquivo a cada recarregamento: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, com `<why>` sendo `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Um arquivo com `script` e `scriptFile` ao mesmo tempo é registrado como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; a lista `edit` e o `template` dele continuam valendo.

Uma alteração que não pode ser aplicada, porque o caminho falta para `replace` ou `multiply` ou o número não é um número, deixa aquela receita como está, e o log diz qual. Uma receita cuja forma reescrita não é válida fica como estava, e o log diz `Left <recipe> alone, its rewritten form from <file> does not parse`. Uma alteração com um `op` diferente desses três, ou sem `path`, é registrada no log e pulada. O log resume com `Edited N recipe(s) and rewrote N recipe(s) from a template`. Um arquivo em `recipe_swaps` que não tem `swaps`, `template`, `edit`, `remainder` nem `transfer` é registrado no log como sem array de trocas. Definir `swaps` como `false` na config `recipes` desliga as reescritas junto com as trocas. Uma receita que nenhum arquivo de receita fez, como uma que um mod registra por código, a receita de um mod de script ou uma das receitas especiais do vanilla (tingimento de armadura, fogos de artifício, clonagem de mapa e de livro, bandeiras, decoração de escudo, flechas com poção, conserto, coloração de caixa de shulker), fica como está, e o log diz `Left <recipe> alone, no recipe file made it` para cada uma que um limite `recipes` nomeou. As reescritas rodam antes das trocas e antes das remoções quando as receitas são registradas, e cada arquivo de reescrita roda uma vez na inicialização, então `before_swaps` não é lido.

## Bloqueios de receitas

*criação, saque e comércio*

`<namespace>/recipe_locks/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Mantém as receitas de criação fechadas para um jogador até que ele conquiste um avanço.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Chave                       | Obrigatória | Valor                  | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------- | ----------- | ---------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | não         | lista de strings       | nenhum   | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                      |
| `advancement`               | não         | `namespace:path`       | nenhum   | O avanço de que o jogador precisa para que essas receitas funcionem. Um bloqueio precisa deste ou de uma condição de equipe ou pontuação (`team`, ou `objective` com `scoreAtLeast`); se os dois forem definidos, o jogador precisa dos dois. Um arquivo com nenhum dos dois é ignorado e o registro avisa                                                                                                                                                          |
| `names`                     | não         | lista                  | nenhum   | Nomes de receitas a segurar. Um `*` no fim corresponde a todo nome que começa com aquele texto, como `thermalfoundation:*`                                                                                                                                                                                                                                                                                                                                          |
| `namespaces`                | não         | lista                  | nenhum   | Toda receita desses namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `outputs`                   | não         | lista de nomes de item | nenhum   | Toda receita que cria um desses itens. Um nome que começa com `#` é um nome de dicionário de minérios e casa com toda receita cujo resultado está nele                                                                                                                                                                                                                                                                                                              |
| `inputs`                    | não         | lista de nomes de item | nenhum   | Toda receita com um ingrediente em que um desses itens encaixa. Um nome que começa com `#` é um nome de dicionário de minérios                                                                                                                                                                                                                                                                                                                                      |
| `groups`                    | não         | lista de texto         | nenhum   | Toda receita cujo texto `group` está entre estes                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`                     | não         | lista de texto         | nenhum   | Uma expressão regular Java que casa com qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore com `^` e `$`)                                                                                                                                                                                                                                                                                                                       |
| `match`                     | não         | `any` ou `all`         | `any`    | `any`: uma receita é bloqueada quando qualquer chave listada casa. `all`: só quando todas as chaves listadas casam; dentro de uma chave, basta qualquer um dos valores dela. Qualquer outro valor registra uma linha no log e não seleciona nada, então o arquivo é ignorado                                                                                                                                                                                        |
| `types`                     | não         | lista                  | nenhum   | Não disponível no 1.12.2, que não tem tipos de receita. O log avisa uma vez por arquivo e a chave é ignorada. Com `match` definido como `all`, um arquivo que lista `types` não seleciona nada, e o log avisa                                                                                                                                                                                                                                                       |
| `paths`                     | não         | lista                  | nenhum   | Não disponível no 1.12.2, que lê os ingredientes do objeto da receita. O log avisa uma vez por arquivo e a chave é ignorada                                                                                                                                                                                                                                                                                                                                         |
| `team`, `notTeam`           | não         | texto ou lista         | nenhum   | A equipe do placar em que o jogador precisa estar (uma delas, para uma lista), ou em que ele não pode estar. `anyTeam` (`true`) exige que o jogador esteja em alguma equipe, e `tag` exige todas as tags de placar dadas, como definidas com `/tag`, para que um estágio do `RdplApi` possa abrir a trava                                                                                                                                                           |
| `scoreOf`                   | não         | `player` ou `team`     | `player` | De quem é a linha que `objective` lê: a do próprio jogador, ou a linha da equipe do jogador, que é onde os arquivos de pontuação gravam os totais das equipes                                                                                                                                                                                                                                                                                                       |
| `anyTeam`, `tag`            | não         | booleano, lista        | nenhum   | Veja a linha de `team`                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `objective`, `scoreAtLeast` | não         | texto, int             | nenhum   | A pontuação do jogador no objetivo precisa ser pelo menos esta. Os dois são necessários                                                                                                                                                                                                                                                                                                                                                                             |
| `dietAtLeast`               | não         | int, 1 ou mais         | nenhum   | As refeições lembradas do jogador têm pelo menos esta quantidade de alimentos diferentes, ou, com `dietCount` `lifetime`, todo alimento que o jogador já comeu. Precisa de um arquivo de variedade de alimentos, ou nunca é atendido                                                                                                                                                                                                                                |
| `dietCount`                 | não         | `memory`, `lifetime`   | `memory` | O que `dietAtLeast` conta: as refeições lembradas, ou cada alimento diferente que o jogador já comeu                                                                                                                                                                                                                                                                                                                                                                |
| `data`                      | não         | objeto ou lista        | nenhum   | Verificações de dados sincronizados que o jogador precisa atender, escritas como o `data` de um gate de spawn é. Todas as verificações precisam valer. Qualquer um de `data`, `worn` e `gate` também conta como uma condição para uma trava sem `advancement`                                                                                                                                                                                                       |
| `worn`                      | não         | nome de item           | nenhum   | Um item que o jogador precisa vestir num slot de armadura, ou num slot de Baubles quando o Baubles está instalado                                                                                                                                                                                                                                                                                                                                                   |
| `gate`                      | não         | id de gate             | nenhum   | Um [gate](06-the-world-2.md#passagens) que o jogador precisa ter desbloqueado. Um gate que nada define nunca abre                                                                                                                                                                                                                                                                                                                                                   |
| `message`                   | não         | texto                  | nenhum   | Mostrado acima da barra de atalhos a um jogador cuja criação esta trava bloqueia. No máximo uma vez a cada 2 segundos por jogador e arquivo. Uma trava sem ele bloqueia em silêncio, como antes                                                                                                                                                                                                                                                                     |
| `tooltip`                   | não         | texto                  | nenhum   | Uma linha acrescentada à dica de um item que este arquivo seleciona por `outputs`, enquanto a equipe do jogador ou um placar que o cliente tem reprova a trava. Travas que selecionam por `names`, `namespaces`, `regex`, `inputs` ou `groups` não mostram dica, já que uma dica conhece o item, não a receita. Com `match` definido como `all`, uma trava que lista `outputs` junto com outra chave também não mostra nenhuma, embora a criação continue bloqueada |

Um jogador sem o avanço vê o espaço de resultado vazio numa receita correspondente, na bancada de trabalho, na grade 2x2 do inventário e quando o livro de receitas preenche a grade; quem o tem cria como de costume. Fornalhas, bigornas e criadores automáticos não são segurados. Vários arquivos se acumulam, e uma receita que corresponde a dois arquivos exige os dois avanços. Um arquivo que não seleciona nenhuma receita é ignorado e o log avisa. Um arquivo que cita um avanço que nenhum pacote define bloqueia todos, e o log avisa no início do servidor e depois de um refield. O JEI esconde de quem não pode criá-las as receitas que uma trava bloqueia, e as mostra de novo quando a trava abre; o servidor informa a um cliente com mod quais receitas estão bloqueadas, e um cliente vanilla não recebe nada. Um arquivo com `message` também informa ao jogador o motivo.

## Regras de criação

*criação, saque e comércio*

`<namespace>/craft_rules/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Altera o que as receitas de criação indicadas produzem, o que deixam na grade e quem pode criá-las, por jogador.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Uma regra pode rodar um script sozinha, e `when` também pode ter um. Aqui o script de `when` recebe um argumento `rank`, e o script do resultado inclui antes um arquivo compartilhado:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Chave        | Obrigatória | Valor                                  | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------ | ----------- | -------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não         | lista de strings                       | nenhum | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `recipes`    | sim         | objeto                                 | nenhum | As receitas de criação que a regra cobre, com as mesmas chaves e `match` de [Remoções de receitas](#remoções-de-receitas). Um arquivo que não seleciona receita nenhuma é ignorado e o log avisa                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `when`       | não         | objeto                                 | nenhum | O que quem cria precisa atender, com todas as chaves listadas: as mesmas condições de jogador de [Bloqueios de receitas](#bloqueios-de-receitas) (`tag`, `objective` com `scoreAtLeast`, `gate` e as demais), mais `advancement` e `dimensions` (um nome como `minecraft:the_nether`, ou uma lista; basta um deles)                                                                                                                                                                                                                                                                                                                                     |
| `result`     | não         | objeto                                 | nenhum | Alterações no resultado: `count` (1 ou mais, nunca acima do limite da pilha), `copy` (uma lista de `damage`, `enchantments`, `name`, `nbt`) com `from` (o ingrediente de onde vêm: `armor`, `tool`, `weapon`, `book`, um item ou um nome de dicionário de minérios `#`, como na transferência), e `set` (NBT em texto mesclado ao resultado)                                                                                                                                                                                                                                                                                                            |
| `remainders` | não         | objeto                                 | nenhum | O que um ingrediente deixa na grade: cada chave é um nome de item ou um nome de dicionário de minérios `#`, cada valor é o item deixado para trás, ou uma lista de entradas com um `ingredient`, um item `returns` e um `slot` opcional. `slot` é o índice da grade a partir de 0, linha por linha, o mesmo índice de slot do inventário de criação: 0 a 8 na mesa de criação e 0 a 3 na grade 2x2 do inventário, então o slot 5 não existe ali. A entrada então vale só para esse slot. Sem `slot`, vale para todo slot. Um slot fora da grade que está sendo criada registra uma linha no log com o nome da regra e o slot, e essa entrada é ignorada |
| `deny`       | não         | texto                                  | nenhum | Mostrado acima da barra de atalhos a um jogador cujo `when` falha, no máximo uma vez a cada 2 segundos por jogador e arquivo. `card:<id>` mostra essa carta no lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `script`     | não         | texto                                  | nenhum | Texto de script inline no lugar de `scriptFile`, nunca os dois. É executado e devolve do mesmo jeito que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `args`       | não         | objeto                                 | nenhum | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `include`    | não         | `scripts/<nome>.js` ou uma lista deles | nenhum | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `scriptFile` | não         | `scripts/<nome>.js`                    | nenhum | Um script executado para um jogador que atende a `when`. Ele vê `rdpl`, `player`, `result` (uma cópia da pilha de resultado) e `inputs` (as pilhas da grade, uma lista de cópias). Devolver uma pilha de itens a torna o resultado, devolver `"cancel"` deixa o espaço de resultado vazio, e qualquer outra coisa mantém o resultado e registra um erro                                                                                                                                                                                                                                                                                                 |

Uma regra pode ter só um script ao lado de `recipes`, sem nenhuma outra chave. Um `when` aceita as mesmas chaves de script, e um script de regra de criação que devolve `"cancel"` recusa a criação. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Um jogador que não atende a `when` vê o espaço de resultado vazio numa receita correspondente, na bancada de trabalho e na grade 2x2 do inventário, e `deny` aparece; quem atende cria como de costume. A receita é envolvida, então um clique normal e um clique com shift dão o mesmo resultado, e um cliente vanilla vê isso pela atualização do slot. Uma receita que nenhuma regra seleciona fica intacta. Quando várias regras selecionam uma receita, elas se aplicam na ordem dos arquivos, e a primeira cujo `when` falha encerra a verificação. Criar pela grade de outro mod, pelo JEI e por automação recebe o resultado e os restos alterados, mas não `when`, `deny` nem o script. Uma mesa de criação modded que não usa a atualização de grade vanilla também pula `when`, `deny` e o script, então ela cria a receita para qualquer um. As regras são lidas enquanto o jogo monta as receitas na inicialização, então uma mudança precisa de um reinício, e `config` `recipes.swaps` definido como `false` desliga a pasta. O log resume isso: `Gave N crafting recipe(s) a craft rule`.

## Geradores

*criação, saque e comércio*

`<namespace>/for_each/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Um gerador escreve arquivos do pacote a partir de um molde, uma vez para cada item, bloco, entidade, valor ou receita que ele casa, então uma família de lingotes precisa de um arquivo em vez de uma dúzia. O primeiro exemplo cria um item de pó, a receita dele e o modelo para dois lingotes. O segundo cria uma receita a partir de cada receita que o seletor encontra.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Um gerador pode montar os seus arquivos com um script em vez de um molde. O script roda uma vez por correspondência e lê como `match`, com as chaves que os marcadores usam, então `{ingot.name}` é `match.name`. Ele devolve os caminhos e o JSON deles, e `args` e `include` funcionam como em qualquer definição:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Chave                                    | Obrigatória        | Valor                                  | Padrão | O que faz                                                                                                                                                                                               |
| ---------------------------------------- | ------------------ | -------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | não                | lista de strings                       | nenhum | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                          |
| `for_each`                               | sim                | objeto                                 | nenhum | O que percorrer, com exatamente um de `items`, `blocks`, `entities`, `values` ou `recipes`, e `as`, o prefixo dos marcadores                                                                            |
| `for_each.items`, `.blocks`, `.entities` | não                | lista de texto                         | nenhum | Os ids a casar. Cada entrada é um id, uma forma `id@meta`, uma expressão regular, `namespace:*` ou `#oreName` para um nome de dicionário de minérios                                                    |
| `for_each.values`                        | não                | lista de objetos                       | nenhum | Uma correspondência por objeto. `{as.<key>}` lê aquela chave do objeto, com pontos para chaves aninhadas                                                                                                |
| `for_each.recipes`                       | não                | seletor de receitas                    | nenhum | Seleciona receitas com as mesmas chaves de [Remoções de receitas](#remoções-de-receitas) e [Bloqueios de receitas](#bloqueios-de-receitas). Um seletor nunca seleciona uma receita que um gerador criou |
| `for_each.as`                            | sim                | texto                                  | nenhum | O prefixo dos marcadores, `ingot` em `{ingot.id}`                                                                                                                                                       |
| `files`                                  | não, com um script | objeto                                 | nenhum | Cada chave é um caminho completo do pacote, `assets/<namespace>/<pasta>/<nome>.json`, e cada valor é o molde JSON escrito ali                                                                           |
| `script`                                 | não                | texto                                  | nenhum | Texto de script inline no lugar de `scriptFile`, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                                                  |
| `args`                                   | não                | objeto                                 | nenhum | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                     |
| `include`                                | não                | `scripts/<nome>.js` ou uma lista deles | nenhum | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                           |
| `scriptFile`                             | não                | caminho                                | nenhum | Um arquivo de script, executado do mesmo jeito que `script`, no lugar dele, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                       |

Os marcadores são preenchidos em todo valor de texto e em toda chave de objeto, então funcionam em caminhos de arquivo e em nomes dentro de um molde.

| Marcador                                                       | Disponível para          | O que contém                                                                                                                                                |
| -------------------------------------------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | itens, blocos, entidades | O id completo, `minecraft:iron_ingot`                                                                                                                       |
| `{as.namespace}`, `{as.path}`                                  | itens, blocos, entidades | As duas metades do id                                                                                                                                       |
| `{as.name}`                                                    | itens, blocos, entidades | A parte do nome do id                                                                                                                                       |
| `{as.meta}`                                                    | itens, blocos            | O meta de uma entrada `id@meta`                                                                                                                             |
| `{as.<key>}`                                                   | `values`                 | Aquela chave do objeto, com pontos para chaves aninhadas                                                                                                    |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | receitas                 | O nome da receita, o id dela, as duas metades do id e o grupo. Aqui `r` representa o seu `as`                                                               |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | receitas                 | O resultado da receita                                                                                                                                      |
| `{r.ingredient}`, `{r.ingredients.N}`                          | receitas                 | O primeiro ingrediente, e o ingrediente número `N`. Um ingrediente aparece como `ns:item@meta`, ou `#oreName` para um ingrediente de dicionário de minérios |

Um marcador desconhecido pula aquela correspondência com um erro no log que o nomeia; as outras correspondências são escritas. Uma receita cujo ingrediente é um conjunto de itens não relacionados deixa esse campo de fora, então um molde que o usa pula aquela receita.

Os geradores rodam em quatro etapas, nesta ordem:

| Etapa    | O que roda                                                                                                                                             |
| -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| registry | Geradores que casam por id, expressão regular ou `values`. É a única etapa que pode escrever arquivos de `items/` ou `blocks/`                         |
| tags     | Geradores com qualquer seletor `#`. Eles veem o dicionário de minérios como está no evento de receitas, com os arquivos `oredict/` do pacote incluídos |
| recipes  | Geradores com `for_each.recipes`                                                                                                                       |
| assets   | Geradores cujos arquivos são todos modelos, texturas, blockstates, lang ou sons. Rodam só no cliente                                                   |

Um gerador de tags ou de receitas que escreve em `items/` ou `blocks/` é recusado por inteiro. No 1.12.2, uma expressão regular ou `namespace:*` num gerador que cria itens ou blocos vê só ids do vanilla, porque as definições de item carregam antes de outros mods registrarem os seus, então cite os ids de outro mod numa lista. Um gerador só de assets vê os ids de todos os mods.

Arquivos de receita no 1.12.2 podem ser só de criação (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` ou `forge:ore_shapeless`) ou um arquivo de `furnace/`. Qualquer outro tipo é registrado no log como precisando de uma ponte e pulado.

Arquivos gerados agem como arquivos comuns do pacote para remoções, trocas, bloqueios e o resto. Um arquivo que o pacote traz à mão no mesmo caminho vence, e o log avisa. `/rdplserver dump generated` grava cada arquivo gerado em `rdpl_generated/` na pasta do servidor, que é a forma mais rápida de conferir um molde.

Um caminho de script que a passagem não consegue gravar, porque não está em `assets/<namespace>/<pasta>/<nome>.json` ou porque a pasta dele não é lida nessa passagem, é registrado no log e só esse caminho é pulado; os outros caminhos continuam sendo gravados.

`/rdplserver reload` roda os geradores de novo. Uma mudança na saída de `items/`, `blocks/`, `recipes/`, `furnace/` ou `oredict/` precisa de um reinício, e a linha de log `Generators reload: <n> file(s) differ from startup, restart needed` diz quantos arquivos. Outros dados e os assets recarregam ao vivo. Duas linhas em `logs/rdpl.log` mostram o que rodou: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

## Dicas de ferramenta

*itens, blocos e encantamentos*

`<namespace>/tooltips/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Cada linha é uma chave de idioma quando os arquivos de idioma carregados a têm, e texto simples caso contrário. As linhas de um item entram por último, em cinza; as de um encantamento ficam logo abaixo do nome, tanto em um livro encantado quanto em um item encantado. `content.tooltips` na configuração desliga a pasta.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Não se sabe nada sobre ele."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Corta qualquer coisa."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Chave          | Obrigatória | Valor            | Padrão | O que faz                                            |
| -------------- | ----------- | ---------------- | ------ | ---------------------------------------------------- |
| `items`        | não         | lista de objetos | nenhum | Linhas adicionadas a itens e blocos                  |
| `enchantments` | não         | lista de objetos | nenhum | Linhas adicionadas abaixo do nome de um encantamento |

Uma entrada de `items` ou `enchantments` aceita estas chaves.

| Chave         | Obrigatória | Valor                 | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------- | ----------- | --------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sim         | nome de item          | nenhum  | O item, ou o item de um bloco. `:meta` depois do nome escolhe uma variante, `:*` escolhe todas, `#nome` casa com todo item desse nome de dicionário de minérios e `*` casa com todo item. Só uma entrada em `items` o aceita, e uma entrada mais exata nunca esconde uma geral: toda entrada que casa acrescenta as suas linhas                                                                                                                                                                                                                            |
| `potion`      | não         | nome de tipo de poção | nenhum  | Só uma entrada de `items`: as linhas aparecem só numa pilha deste tipo de poção, como `minecraft:strong_healing` ou `minecraft:water`, assim uma garrafa de poção, de respingo ou persistente pode ter linhas por tipo. Omitido, a entrada casa com o que o seu `item` casar. Um nome que não é um tipo de poção pula a entrada e a registra no log                                                                                                                                                                                                        |
| `enchantment` | sim         | nome de encantamento  | nenhum  | O encantamento que recebe as linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `lines`       | sim         | lista de textos       | nenhum  | Chaves de idioma ou texto simples, em ordem. Uma entrada de `items` com `clear` ou `regex` pode omitir isso                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `shift`       | não         | booleano              | `false` | `true`: as linhas só aparecem enquanto o jogador segura Shift, então um item pode trazer uma dica curta e o resto sob demanda. `false`: elas sempre aparecem                                                                                                                                                                                                                                                                                                                                                                                               |
| `position`    | não         | int, 0 ou mais        | nenhum  | Onde as linhas vão. `0` as põe logo abaixo do nome do item, ou logo abaixo do nome do encantamento numa entrada de encantamento; `1` as põe uma linha mais abaixo. Um número além do fim da dica adiciona as linhas no fim. Omitido, as linhas de item vão por último e as de encantamento vão logo depois do nome. Um número negativo é registrado no log e a entrada é pulada                                                                                                                                                                            |
| `replace`     | não         | booleano              | `false` | `true`: a primeira linha da entrada toma o lugar da linha que já está em `position`, e as linhas seguintes são adicionadas depois dela. `false`: as linhas são adicionadas sem remover nada. Precisa de `position`: sem ele o log avisa e as linhas são adicionadas no fim. Nada é substituído quando `position` está além do fim da dica                                                                                                                                                                                                                  |
| `when`        | não         | objeto                | nenhum  | Mostra as linhas só enquanto as verificações valerem. `data`: uma verificação ou uma lista, como em [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados). `worn`: um item que o jogador que olha veste num slot de armadura ou, com Baubles, num slot de Baubles. `holds`: um item em qualquer das mãos. `advancement`: um id de avanço que o jogador completou. Todas as chaves dadas precisam valer, e um item de `worn` ou `holds` aceita `:meta` e `:*` como `item`. Qualquer outra chave é registrada no log e a entrada é pulada |
| `clear`       | não         | booleano              | `false` | Só uma entrada de `items`. `true`: toda linha da dica, menos o nome do item, é descartada antes, e depois as linhas da entrada são adicionadas como de costume                                                                                                                                                                                                                                                                                                                                                                                             |
| `regex`       | não         | texto                 | nenhum  | Só uma entrada de `items`. Uma expressão regular (sintaxe Java). Toda linha em que ela acha uma correspondência é descartada, nunca o nome do item. Com `replace` em `true`, as linhas da entrada tomam o lugar da primeira linha que casa, e nada é adicionado quando nenhuma linha casa. `position` não é necessário com `regex`. Um padrão inválido é registrado no log com o arquivo, o item e o padrão, e a chave é ignorada                                                                                                                          |

**Limpar e casar.** `lines` pode ser omitido de uma entrada de `items` que tem `clear` ou `regex`. As linhas existentes são casadas com os códigos de formatação removidos, então `regex` enxerga `Attack Damage`, nunca `§9+7 Attack Damage`, e o padrão pode casar em qualquer ponto da linha. Uma entrada com `clear` ou `regex` roda depois de todo outro handler do cliente que rodou em prioridade normal ou maior, então também remove as linhas que outros mods adicionam desse jeito, e as linhas do próprio pacote: as de peso, dieta, bloqueio, afixo e encaixe, e as linhas de outras entradas para o mesmo item. As linhas da própria entrada são adicionadas depois da remoção. As outras entradas mantêm o lugar de antes. Um mod que adiciona suas linhas na prioridade mais baixa pode rodar depois disso, e as linhas dele ficam. `clear` e `regex` só funcionam em um cliente que tem o pacote, e não com `vanillaClients` ligado.

**Valores do item.** Uma linha pode mostrar um valor guardado no item que está sendo olhado. `{nbt:path}` é trocado pelo valor encontrado naquele caminho na tag do próprio item, e `{item:path}` faz o mesmo na 1.12.2. O caminho é escrito como nomes separados por pontos, e uma parte que é um número inteiro escolhe aquela posição de uma lista, contando a partir de 0. Isso funciona tanto em chaves de idioma quanto em texto simples.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Um número aparece como inteiro quando não tem fração, e um valor de texto aparece sem seus códigos de cor. Algo que não existe, uma posição além do fim de uma lista, ou uma parte que traz mais de um valor em vez de um número ou texto não mostra nada. Um `{nbt:}` sem caminho, e um `{nbt:` aberto que nunca é fechado com `}`, ficam na linha como escritos, e o vazio é registrado no log.

Uma linha pode mostrar um valor sincronizado com `{data:name|fallback}`. O cliente lê os valores sincronizados que o servidor lhe enviou, então um cliente sem o mod, ou um servidor com `vanillaClients` ligado, nunca mostra uma entrada com `when`, e mostra a reserva numa linha. As verificações `worn`, `holds` e `advancement` leem o que o próprio cliente do jogador conhece, então também precisam do pacote no cliente, e um `advancement` aparece assim que o servidor avisou ao cliente que o avanço foi feito.

## Passagens de idioma

*entradas de idioma que dependem de uma condição*

`<namespace>/langgates/<name>/gate.json`

Uma passagem de idioma é um conjunto de entradas de idioma que um pacote só carrega enquanto seu `requires` vale, então um pacote pode trazer nomes alternativos atrás de uma opção do pacote, de um mod instalado ou de um arquivo. As entradas ficam em `<namespace>/langgates/<name>/<lang>.lang`, escritas como os arquivos de `lang/`, mas só com as entradas que mudam, e o `gate.json`, na mesma pasta, diz quando elas se aplicam. O nome da pasta é você quem escolhe.

Digamos que um pacote tenha a opção `stupidNames` e queira que `Block A` apareça como `Stupid Block!` enquanto ela estiver `true`:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

e o `en_us.lang`, nessa pasta, traz a entrada alterada:

    tile.mypack:block_a.name=Stupid Block!

| Chave      | Obrigatória | Valor           | Padrão           | O que faz                                                                                                                                                          |
| ---------- | ----------- | --------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires` | não         | lista de textos | sempre se aplica | Todas as entradas precisam valer para a passagem se aplicar. As mesmas entradas de qualquer definição: um id de mod ou um namespace de pacote, `config:` e `file:` |

- O nome do arquivo é o código do idioma, então `de_de.lang` só muda o alemão. Uma pasta com arquivos de idioma e sem `gate.json` é ignorada, com um aviso.
- Enquanto a passagem vale, suas entradas são postas sobre o `lang/<lang>.lang` do mesmo namespace, e uma entrada da passagem vence a mesma chave ali. Uma passagem para um idioma de que o pacote não tem arquivo acrescenta as entradas desse idioma enquanto vale. Quando não vale, o arquivo base é lido como está.
- Todas as entradas do `requires` de uma passagem precisam valer. Para um "ou", escreva duas pastas.
- As passagens se aplicam na ordem dos pacotes, depois pelo nome da pasta, e a posterior vence a chave. Uma passagem altera o arquivo base seja qual for o pacote que o tenha, mas um arquivo de idioma de um pacote que sobrescreve ainda vence uma passagem de um pacote normal, veja [Pacotes de recursos: quem vence](01-getting-started.md#pacotes-de-recursos-quem-vence).
- Chaves do vanilla ou de outro mod vão numa passagem sob esse namespace, por exemplo `minecraft/langgates/<name>/en_us.lang`. Ela fica acima do arquivo do próprio mod, então muda também os nomes do mod.
- Um id de mod em `requires` é aqui uma dependência obrigatória, como em todo lugar. Para um texto que só deve aparecer quando algo está instalado, use no lugar uma entrada `file:` ou um namespace de pacote.
- Os arquivos de idioma são lidos quando os recursos carregam, então uma passagem que depende de um mod ou de um arquivo é decidida nessa hora, e F3+T lê de novo. Com uma opção `config:`, apertar Concluído na tela de opções do pacote recarrega os arquivos de idioma na hora, sem o aviso de reinício.
- O idioma só é lido no cliente, então um servidor dedicado ignora a pasta. Um `<lang>.json` num pacote escrito para 1.20.1, 1.21.1 ou 26.x volta para `.lang` como os arquivos de `lang/`; um pacote escrito para 1.12.2 usa só `.lang`.

## Poções, tipos de poção e fermentação

*criação, saque e comércio*

`<namespace>/potions/*.json`

O caminho do arquivo é o nome de registro do efeito, então `mypack/potions/ruby_sight.json` registra `mypack:ruby_sight`, que um tipo de poção então cita.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Chave           | Obrigatória | Valor                | Padrão                                                          | O que faz                                                                                                        |
| --------------- | ----------- | -------------------- | --------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `name`          | não         | chave de tradução    | `effect.<namespace>.<nome>`                                     | O que o jogador vê                                                                                               |
| `color`         | não         | cor hex              | `FFFFFF`                                                        | Cor da partícula                                                                                                 |
| `badEffect`     | não         | booleano             | `false`                                                         | `true`: conta como prejudicial, então um olho de aranha fermentado o inverte. `false`: não conta                 |
| `beneficial`    | não         | booleano             | `false`                                                         | `true`: exibido como um efeito bom. `false`: não é                                                               |
| `instant`       | não         | booleano             | `false`                                                         | `true`: aplica-se uma vez em vez de ao longo do tempo. `false`: aplica-se ao longo do tempo                      |
| `effectiveness` | não         | float                | `0.5`                                                           | Aceita e guardada, mas não faz nada: o vanilla nunca a lê                                                        |
| `icon`          | não         | objeto com `x` e `y` | `0`, `0`                                                        | Onde o ícone fica na folha                                                                                       |
| `iconTexture`   | não         | caminho de textura   | o ícone do RDPL, ou a folha vanilla quando `icon` está definido | Seu próprio ícone de 18 por 18                                                                                   |
| `attributes`    | não         | lista de objetos     | nenhum                                                          | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                                         |
| `tickDamage`    | não         | objeto               | nenhum                                                          | Fere a entidade numa taxa fixa enquanto o efeito durar. Veja [Comportamento de poções](#comportamento-de-poções) |
| `breakSpeed`    | não         | float, 0 a 16        | `1.0`                                                           | Multiplicador da velocidade de mineração por nível                                                               |
| `jump`          | não         | float, 0 a 16        | `1.0`                                                           | Multiplicador da força do pulo por nível                                                                         |
| `blocksSprint`  | não         | booleano             | `false`                                                         | `true`: um jogador com o efeito não pode correr                                                                  |
| `noAI`          | não         | booleano             | `false`                                                         | `true`: um mob com o efeito tem a IA desligada até o efeito acabar                                               |

### Comportamento de poções

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Essas chaves dão ao efeito de pacote um comportamento próprio; um efeito sem elas funciona como antes.

`tickDamage` fere a entidade a cada `every` ticks, contados pelo tempo que o efeito ainda tem, como o Veneno e o Wither fazem. Cada golpe é `amount` mais `perAmplifier` para cada nível acima do primeiro, multiplicado por `fireImmuneMultiplier` numa entidade que o fogo não pode ferir (blazes, cubos de magma, zumbis porcinos). Com `halvesPerAmplifier`, cada nível acima do primeiro reduz `every` pela metade, como o Veneno acelera. Uma criatura que acabou de ser ferida ignora golpes menores por meio segundo, então um `every` abaixo de 10 perde golpes, a menos que `ignoresHurtTime` seja `true`. Diferente do Veneno, esse dano pode matar. Um tipo de dano de fogo (`lava`, `in_fire`, `on_fire`, `hot_floor`) nunca fere uma entidade que o fogo não pode ferir, então `fireImmuneMultiplier` precisa de outro tipo.

`breakSpeed` e `jump` multiplicam uma vez por nível: `0.8` no nível II é 0,8 × 0,8 = 0,64. `jump` escala o pulo inteiro, incluindo o Impulso, para jogadores e mobs. Vários desses efeitos se multiplicam entre si. `blocksSprint` interrompe a corrida de um jogador a cada tick, como uma carga pesada com `sprint` desligado faz.

`noAI` desliga a IA de um mob, como faz a tag `NoAI`, enquanto o efeito durar; jogadores não são afetados. Quando o efeito acaba ou é removido, a IA volta, a menos que outro efeito `noAI` ainda esteja no mob. Um mob que já tinha `NoAI` o mantém. Enquanto congelado, o mob carrega a tag de placar `rdpl_potion_noai`, que o RDPL usa para saber o que alterou; não dê essa tag você mesmo.

Os pulos e a corrida do jogador são calculados no próprio computador do jogador, então essas chaves precisam do RDPL no cliente, como os efeitos de pacote já precisam.

| Chave                             | Obrigatório | Valor                   | Padrão  | O que faz                                                                                                                                                                              |
| --------------------------------- | ----------- | ----------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | não         | float, 0 a 1000         | `1.0`   | Dano de cada golpe no nível I                                                                                                                                                          |
| `tickDamage.perAmplifier`         | não         | float, 0 a 1000         | `0.0`   | Dano somado para cada nível acima do I                                                                                                                                                 |
| `tickDamage.every`                | não         | int em ticks, 1 a 72000 | `20`    | Ticks entre os golpes                                                                                                                                                                  |
| `tickDamage.halvesPerAmplifier`   | não         | booleano                | `false` | `true`: cada nível acima do I reduz `every` pela metade; com 0 ele golpeia a cada tick                                                                                                 |
| `tickDamage.damageType`           | não         | nome de dano            | `magic` | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, ou qualquer outro nome para um dano seu (sua mensagem de morte é `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | não         | float, 0 a 100          | `1.0`   | Multiplicador de dano em entidades que o fogo não pode ferir                                                                                                                           |
| `tickDamage.ignoresHurtTime`      | não         | booleano                | `false` | `true`: cada golpe acerta por inteiro, mesmo logo após outro                                                                                                                           |
| `breakSpeed`                      | não         | float, 0 a 16           | `1.0`   | Multiplicador da velocidade de mineração por nível; `0` para a mineração                                                                                                               |
| `jump`                            | não         | float, 0 a 16           | `1.0`   | Multiplicador da força do pulo por nível; `0` impede o pulo                                                                                                                            |
| `blocksSprint`                    | não         | booleano                | `false` | `true`: um jogador com o efeito não pode correr                                                                                                                                        |
| `noAI`                            | não         | booleano                | `false` | `true`: um mob com o efeito fica parado com a IA desligada                                                                                                                             |

Um número fora da faixa é registrado no log e o padrão é usado.

### Tipos de poção

*poções, tipos de poção e fermentação*

`<namespace>/potion_types/*.json`

O caminho do arquivo é o nome de registro do tipo de poção, que um item `potion_bottle` então cita em `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Chave      | Obrigatória | Valor            | Padrão               | O que faz                                     |
| ---------- | ----------- | ---------------- | -------------------- | --------------------------------------------- |
| `baseName` | não         | texto            | o namespace e o nome | O nome a partir do qual o frasco é construído |
| `effects`  | sim         | lista de objetos |                      | Veja abaixo                                   |

Cada efeito aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`).

### Fermentação

*poções, tipos de poção e fermentação*

`<namespace>/brewing/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Cada entrada é ou `input`, `ingredient` e `output`, que fermenta um item em outro, ou `from`, `ingredient` e `to`, que transforma um tipo de poção em outro. `ingredient` é obrigatório nos dois casos.

| Chave        | Significado                                                                                                                                                                        |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | O item colocado nos slots de garrafa, com `output`                                                                                                                                 |
| `output`     | O item que sai, com `input`                                                                                                                                                        |
| `from`       | O tipo de poção colocado, com `to`                                                                                                                                                 |
| `to`         | O tipo de poção que sai, com `from`                                                                                                                                                |
| `ingredient` | O item que vai no slot de cima. `#nome` aceita qualquer item dessa entrada do dicionário de minérios                                                                               |
| `requires`   | Mods ou pacotes que precisam estar presentes, para que uma receita possa ser ignorada sem que o arquivo seja                                                                       |
| `remove`     | `true` remove a receita que `from`, `ingredient` e `to`, ou `input`, `ingredient` e `output`, descrevem, em vez de adicionar uma, incluindo as misturas do vanilla. Padrão `false` |

Os arquivos de fermentação são lidos sempre que `content.brewing` estiver ligado, com ou sem `content.potions` e com clientes vanilla permitidos. Uma receita cujo `input`, `ingredient` ou `output` seja um item desativado é ignorada. Depois de `/rdpl reload`, as receitas que um pacote adicionou são retiradas e adicionadas de novo a partir dos arquivos como estão agora, e as que ele removeu voltam primeiro. Uma remoção só alcança misturas e receitas do tipo de poção ou da forma de item que ela cita, então uma garrafa alterada por `splash` ou `lingering` não é uma receita de fermentação que ela pode remover.

## Encantamentos

*criação, saque e comércio*

`<namespace>/enchantments/*.json`

O caminho do arquivo é o nome de registro do encantamento, então `mypack/enchantments/venom_edge.json` registra `mypack:venom_edge`. Ele vai nos itens da sua `category` e em cada item citado em `items`; a mesa de encantamento o oferece, o saque o carrega e os aldeões o negociam como qualquer outro.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Chave          | Obrigatória | Valor                                                                                                                                      | Padrão                                           | O que faz                                                                                                                             |
| -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | não         | chave de tradução                                                                                                                          | `enchantment.<namespace>.<nome>`                 | O que o jogador vê                                                                                                                    |
| `maxLevel`     | não         | número inteiro de 1 a 255                                                                                                                  | `1`                                              | O nível mais alto. Um valor fora do intervalo é limitado, com uma linha de erro                                                       |
| `rarity`       | não         | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                         | Com que frequência a mesa de encantamento e o saque o escolhem: peso 10, 5, 2 ou 1                                                    |
| `slots`        | não         | lista de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                    | `["mainhand"]`                                   | Onde o item precisa estar na mão ou vestido para o encantamento valer. `worn` é um slot de Baubles                                    |
| `category`     | não         | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | nenhuma                                          | Os tipos de item que o aceitam. `weapon` são as espadas e `digger` são machados, picaretas e pás. `all` é todo item                   |
| `items`        | não         | lista de ids de itens, ou nomes de dicionário de minérios com `#`                                                                          | nenhum                                           | Itens que também o aceitam, ou os únicos quando não há `category`. `#ingotGold` nomeia todo item desse nome de minério                |
| `treasure`     | não         | booleano                                                                                                                                   | `false`                                          | `true`: só aparece no saque ou em trocas, a mesa de encantamento nunca o oferece. `false`: a mesa de encantamento pode oferecê-lo     |
| `minCost`      | não         | objeto com `base` e `perLevel`                                                                                                             | `11` e `10`                                      | O poder de encantamento que o nível exige                                                                                             |
| `maxCost`      | não         | objeto com `base` e `perLevel`                                                                                                             | o `base` de `minCost` mais 5, e o seu `perLevel` | O maior poder de encantamento em que o nível ainda aparece                                                                            |
| `effects`      | não         | lista de objetos                                                                                                                           | nenhum                                           | O que o encantamento faz, veja abaixo                                                                                                 |
| `incompatible` | não         | lista de ids de encantamento                                                                                                               | nenhum                                           | Encantamentos que se recusam a dividir um item com este, na mesa de encantamento, na bigorna e em `/enchant`. Listar de um lado basta |
| `requires`     | não         | lista de ids de mods                                                                                                                       | nenhum                                           | Ignora o arquivo quando um desses mods está ausente                                                                                   |

Um arquivo sem `category` e sem `items` é ignorado com uma linha de erro no log, assim como um sem slot utilizável. Um id em `items` que nenhum mod instalado fornece não causa problema. Os custos seguem `base + perLevel * (level - 1)`.

Cada entrada de `effects` tem um `type`:

| Tipo            | Chaves                                  | O que faz                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Conta como pontos de proteção na armadura vestida, como os encantamentos de proteção do vanilla. `from` lista `all`, `fire`, `fall`, `explosion` e `projectile` (sem ele vale `all`, que pula o dano que ignora proteção). Com `mode` `fraction`, o valor é uma parcela do dano retirado (0,01 é um por cento), somada entre as peças vestidas e limitada a 1, em vez de pontos de proteção |
| `damage`        | `mob`, `amount`                         | Dano extra com a arma, contra mobs `any` (padrão), `undead`, `arthropod` ou `illager`                                                                                                                                                                                                                                                                                                       |
| `attract_items` | `radius`, `amount`                      | Puxa os itens largados em direção a quem segura ou veste a cada tick. `radius` é em blocos (`4`, de 0,5 a 32), `amount` é a força de cada tick, em blocos por tick ao quadrado (a gravidade é 0,04). Itens que ainda não podem ser pegos são deixados em paz                                                                                                                                |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Dá um efeito de poção. `on` é `attack` (o mob atingido o recebe, padrão) ou `hurt` (o atacante o recebe quando quem o usa é atingido). `potion` é obrigatório, `duration` é em ticks (`100`) e `amplifier` vai de 0 a 255 (`0`)                                                                                                                                                             |

Um slot `worn` faz efeito num item num slot de Baubles, quando quem o veste acerta ou é ferido: `protection` reduz o dano que quem veste recebe (os pontos de todos os encantamentos vestidos somam no máximo 20, cada ponto 4 por cento, como no vanilla), `damage` soma ao que quem veste causa em combate corpo a corpo, e `apply_effect` dá a sua poção em attack ou hurt. Sem Baubles não faz nada. Um anel vestido que protege contra o fogo e serve em qualquer item:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` e `duration` usam o mesmo par `base` e `perLevel` dos custos, e `protection` arredonda os dois para baixo, para pontos inteiros, a menos que `mode` seja `fraction`. Um efeito `protection` em um slot que não é de armadura, e um `apply_effect` que cita uma poção desconhecida, são ignorados com uma linha de erro.

Todo efeito também aceita `when`: `always` (o padrão), `day` (hora do mundo de 0 a 12000) ou `night` (de 13000 a 23000), lido pelo relógio do mundo em que está quem segura ou veste. O dia é o das 24000 ticks do próprio mundo, não a duração de dia personalizada de um pacote. Um efeito `damage` com `when` serve para ataques de jogadores: um mob que empunha o item pode ou não recebê-lo. `mode` é lido só por `protection`, `radius` só por `attract_items`, e um valor fora das listas é registrado no log e o padrão é usado.

O registro de encantamentos é salvo com o mundo, como as poções personalizadas. Remover o pack leva o servidor ao aviso do Forge sobre entradas ausentes, que pede uma confirmação e antes faz um backup do mundo; um servidor dedicado espera por ela, a menos que seja iniciado com `-Dfml.queryResult=confirm`. O id continua reservado para que nenhum outro encantamento o assuma, os itens o guardam na sua tag, o vanilla o ignora enquanto o pack está ausente, e ele volta quando o pack volta.

Um arquivo [vinculado à alma](#itens-vinculados-à-alma) também pode citar um encantamento, para que cada pilha que o tenha fique com o jogador através da morte.

## Trabalho na bigorna

*criação, saque e comércio*

`<namespace>/anvils/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo é um trabalho.

Coloque o item indicado no slot esquerdo de uma bigorna e o item `with` no direito, e a bigorna devolve o item da esquerda com os encantamentos listados, ou o seu `result`, pelos níveis indicados; um de cada é consumido, a menos que uma quantidade peça mais, e o restante de cada pilha permanece na bigorna. Retirar o resultado também pode render um avanço, e o item pode ficar impedido de uso até que esse avanço seja obtido: uma espada que só golpeia depois de trabalhada.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Qualquer nome de dicionário de minérios ou `*` também funciona para os itens da esquerda e da direita, então isso aceita qualquer tábua e qualquer graveto, e trava as tesouras até que o trabalho seja retirado:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Chave                                                                       | Obrigatória | Valor                                     | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                  |
| --------------------------------------------------------------------------- | ----------- | ----------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                                                      | sim         | nome do item, ou `{ "item", "count" }`    |                    | O que vai no slot esquerdo e quantos dele um trabalho consome, um por padrão; o resto da pilha fica para o próximo. `{ "item": "minecraft:coal", "count": 8 }` com um `result` de diamante são oito carvões por um diamante. Metadados como `minecraft:dye:4`. Também pode ser `#oreName` para qualquer item registrado com esse nome de dicionário de minérios, ou `*` para qualquer item |
| `with`                                                                      | sim         | nome do item, ou `{ "item", "count" }`    |                    | O que vai no slot direito e quantos dele são gastos, um por padrão: `{ "item": "minecraft:coal", "count": 10 }` exige uma pilha de pelo menos dez e consome dez. A bigorna nunca aceita um item sozinho, então todo trabalho é um par. Aceita as mesmas formas `#oreName`, `*` e de metadados que `item`                                                                                   |
| `result`                                                                    | não         | nome do item, ou `{ "item", "count" }`    | o item da esquerda | O que sai no lugar do item da esquerda, e quantos, um por padrão, mantendo as tags do item da esquerda, de modo que uma picareta de ferro inquebrável e dez carvões podem voltar como uma picareta de diamante inquebrável. Os encantamentos vão para o que sair                                                                                                                           |
| `levels`                                                                    | não         | int                                       | `1`                | Os níveis de experiência que o trabalho custa, no mínimo 1                                                                                                                                                                                                                                                                                                                                 |
| `enchantments`                                                              | não         | objeto de nome de encantamento para nível | nenhum             | Com o que o item volta. Um nível que ele já tem naquele valor ou acima é deixado como está, e, sem nada a elevar, a bigorna não oferece nada, a menos que `grants` esteja definido                                                                                                                                                                                                         |
| `grants`                                                                    | não         | `namespace:path`                          | nenhum             | Um avanço obtido quando o trabalho é retirado. Inclua-o em `advancements/` com um critério `impossible`, para que nada mais o conceda                                                                                                                                                                                                                                                      |
| `locks`                                                                     | não         | booleano                                  | `false`            | `true`: até que o jogador tenha `grants`, o item não pode golpear nada, ser usado, ser usado em um bloco ou em uma entidade, nem cavar; ele é informado do que o item aguarda quando o pega na mão. Colocá-lo na bigorna continua permitido, e é assim que ele é desbloqueado. `false`: nada fica bloqueado                                                                                |
| `advancement`                                                               | não         | `namespace:path`                          | nenhum             | Uma conquista que o jogador precisa ter antes de o trabalho ser oferecido, então sem ela o slot de resultado fica vazio. Diferente de `grants`, que o trabalho concede, esta é exigida dele                                                                                                                                                                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item         | nenhum             | As chaves de posição, iguais às `needs` de um item: o trabalho só é oferecido a um jogador que as cumpre                                                                                                                                                                                                                                                                                   |
| `requires`                                                                  | não         | lista de textos                           | nenhum             | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar todos presentes, ou o arquivo é ignorado                                                                                                                                                                                                                                                                         |

O trabalho de bigorna de um mob ignora `advancement` e as chaves de posição, já que um mob não tem conquista nem posição de time.

Os reparos e combinações próprios da bigorna permanecem intactos: isto só responde quando a esquerda contém um item indicado e a direita contém o seu `with`.

Um mob com `collectsExperience` também gasta seus níveis aqui. Enquanto segura `item` na mão principal e `with` na mão secundária e tem `levels` para pagar, ele caminha até uma bigorna a até 16 blocos e a opera quando está a até 3 blocos: os níveis saem dos dele como saem dos de um jogador, `with` é consumido, a bigorna se desgasta como sob um jogador, e o trabalho termina na mão principal dele. Ao passar por um item largado que algum trabalho de bigorna cita em `with`, ele o pega para a mão secundária. `grants` e `locks` só dizem respeito a jogadores, então um mob não obtém nada de `grants` e nenhum bloqueio o impede.

### Caro demais

Um arquivo com `tooExpensive` move o ponto em que a bigorna desiste. Um trabalho que custa esse tanto de níveis ou mais mostra "Caro demais!" e não pode ser retirado, exceto no modo criativo, e uma simples renomeação continua custando no máximo um nível a menos. A chave pode ficar no próprio arquivo ou ao lado de um trabalho, e vale o arquivo carregado por último.

```json
{
  "tooExpensive": 60
}
```

| Chave          | Obrigatória | Valor             | Padrão | O que faz                                                                  |
| -------------- | ----------- | ----------------- | ------ | -------------------------------------------------------------------------- |
| `tooExpensive` | sim         | int, de 1 a 32767 | `40`   | O custo em níveis a partir do qual um trabalho na bigorna fica caro demais |

### Regras da bigorna

Um arquivo com `match` muda como a bigorna conserta e combina o item que ele nomeia. Uma chave omitida mantém o jeito vanilla, então um arquivo só com `match` funciona exatamente como o vanilla. A renomeação nunca é tocada: o nível dela e o custo de trabalho anterior que os itens carregam continuam somando a qualquer custo definido aqui. O JEI lista cada trabalho de bigorna da pasta `anvils` em uma categoria Anvil Work, com a entrada esquerda, a entrada direita, o resultado e o custo de nível.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Chave                                                                       | Obrigatória | Valor                                                         | Padrão                                 | O que faz                                                                                                                                                                   |
| --------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------- | -------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sim         | nome de item, `#` e um nome do dicionário de minérios, ou `*` |                                        | O item do slot esquerdo a que a regra se aplica. Um nome de item vence um nome do dicionário e este vence `*`; entre dois do mesmo tipo vale o arquivo carregado por último |
| `advancement`                                                               | não         | `namespace:path`                                              |                                        | Uma conquista que o jogador precisa ter antes de a regra se aplicar. Não cumprida, a bigorna responde como o vanilla                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item                             |                                        | As chaves de posição, iguais às `needs` de um item. Não cumpridas, a bigorna responde como o vanilla                                                                        |
| `repairWith`                                                                | não         | nome de item, `#` e um nome do dicionário de minérios, ou `*` | o material de conserto do próprio item | O que o conserta a partir do slot direito                                                                                                                                   |
| `repairPerUnit`                                                             | não         | número acima de 0 até 1                                       | `0.25`                                 | A fração da durabilidade total que cada item de conserto devolve                                                                                                            |
| `repairCost`                                                                | não         | int de 1 a 32767, ou `{ "multiplier": n }`                    | vanilla                                | Os níveis que um conserto custa. Um número substitui o preço vanilla, e um multiplicador acima de 0 até 100 o ajusta, arredondado e no mínimo 1                             |
| `combineCost`                                                               | não         | como `repairCost`                                             | vanilla                                | O mesmo para juntar dois desse item                                                                                                                                         |
| `bookCost`                                                                  | não         | como `repairCost`                                             | vanilla                                | O mesmo para um livro encantado no slot direito                                                                                                                             |
| `penalty`                                                                   | não         | `"vanilla"`, `"none"` ou `{ "factor": n }`                    | `"vanilla"`                            | Como o custo de trabalho anterior cresce a cada uso. O vanilla o dobra e soma um, `none` o deixa onde está, e um fator de 0 a 16 o multiplica e soma um                     |
| `repair`                                                                    | não         | booleano                                                      | `true`                                 | `true`: a bigorna o conserta. `false`: a bigorna não o conserta                                                                                                             |
| `combine`                                                                   | não         | booleano                                                      | `true`                                 | `true`: a bigorna junta dois dele. `false`: a bigorna não junta dois dele; livros encantados continuam valendo                                                              |
| `requires`                                                                  | não         | lista de textos                                               | nenhum                                 | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar todos presentes, ou o arquivo é ignorado                                                          |

## Afixos e engastes

*criação, saque e comércio*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Você escolhe os nomes dos arquivos; apenas as pastas são lidas, e vários arquivos se acumulam. Um arquivo de afixos nomeia um item e os bônus que ele pode sortear, e um arquivo de gema nomeia um item que se encaixa em um engaste.

Um item correspondente é sorteado uma vez, na primeira vez que um jogador o segura, e mantém o que sorteou. Com o Baubles instalado, um item em um espaço do Baubles também é sorteado, e um afixo ou gema com `"slot": "worn"` altera o atributo de quem o usa enquanto o item estiver em um espaço do Baubles, saindo o bônus quando ele é retirado. Em nenhum outro lugar ele conta. As gemas entram nos engastes em uma bigorna pelos níveis da gema. O item não pode empilhar. Um pacote removido deixa os valores sorteados na pilha.

Com um item já sorteado que tem um engaste vazio no espaço esquerdo de uma bigorna e uma gema no direito, a bigorna devolve o item com a gema no primeiro engaste vazio e o bônus da gema somado, e gasta uma gema. Um item sem engaste vazio não recebe oferta nenhuma, e uma gema nunca é retirada. A dica do item mostra cada afixo pelo seu `name`, depois cada engaste, vazio ou com a sua gema.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Chave     | Obrigatória | Valor                      | Padrão | O que faz                                                                                          |
| --------- | ----------- | -------------------------- | ------ | -------------------------------------------------------------------------------------------------- |
| `item`    | sim         | nome do item, ou `id:meta` |        | O item que sorteia. Não pode empilhar: um item empilhável é um erro e o arquivo é ignorado         |
| `rolls`   | não         | `{ "min", "max" }`         | `1`    | Quantos afixos diferentes ele sorteia                                                              |
| `sockets` | não         | `{ "min", "max" }`         | `0`    | Quantos engastes de gema ele sorteia                                                               |
| `affixes` | sim         | lista de objetos           |        | O que ele pode sortear, cada entrada como abaixo. Uma entrada com atributo desconhecido é ignorada |

Um anel que sorteia um bônus para quando vestido:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Uma gema com o mesmo `slot` funciona por um engaste do mesmo jeito. O item não pode empilhar.

Cada entrada de `affixes` aceita:

| Chave       | Obrigatória | Valor                                                                   | Padrão | O que faz                                                                                                             |
| ----------- | ----------- | ----------------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto, ou uma chave de idioma                                           | nenhum | A linha que a dica do item mostra para ele                                                                            |
| `attribute` | sim         | nome do atributo                                                        |        | O que ele muda, como `generic.attackDamage` ou `generic.maxHealth`                                                    |
| `min`       | não         | número                                                                  | `0`    | O mínimo que ele soma                                                                                                 |
| `max`       | não         | número                                                                  | `min`  | O máximo que ele soma. Valores iguais dão um bônus exato, senão sorteia-se entre os dois                              |
| `operation` | não         | `0`, `1` ou `2`                                                         | `0`    | `0` soma ao atributo, `1` multiplica a base, `2` multiplica o total                                                   |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` ou `any` | `any`  | O espaço em que o item precisa estar para o bônus valer. `worn` conta só enquanto o item está em um espaço do Baubles |
| `weight`    | não         | int                                                                     | `1`    | Quão provável ele é ao lado dos outros. Os afixos de um item são diferentes entre si, escolhidos pelo peso            |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Chave       | Obrigatória | Valor                                                                   | Padrão                 | O que faz                                                                                                                               |
| ----------- | ----------- | ----------------------------------------------------------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `item`      | sim         | nome do item, ou `id:meta`                                              |                        | A gema, que vai no espaço direito da bigorna                                                                                            |
| `name`      | não         | texto, ou uma chave de idioma                                           | o nome da própria gema | O que a dica mostra quando a gema está em um engaste. Se omitido, a dica mostra o nome de exibição do item da gema no idioma do jogador |
| `attribute` | sim         | nome do atributo                                                        |                        | O que a gema muda                                                                                                                       |
| `amount`    | não         | número                                                                  | `0`                    | O que ela soma                                                                                                                          |
| `operation` | não         | `0`, `1` ou `2`                                                         | `0`                    | Como em um afixo                                                                                                                        |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` ou `any` | `any`                  | Como em um afixo, incluindo `worn`                                                                                                      |
| `levels`    | não         | int                                                                     | `1`                    | Os níveis de experiência que encaixar a gema custa, no mínimo 1 e sempre abaixo do ponto de caro demais da bigorna                      |

## Mesa de encantamento

*criação, saque e comércio*

`<namespace>/enchanting/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um arquivo com `enchantment` molda um encantamento, um com `match` molda um item, e qualquer outro ajusta a mesa como um todo. Uma chave omitida mantém o jeito vanilla, então um arquivo só com `enchantment` ou `match` não muda nada. A opção `enchanting` na categoria `data` da configuração desliga a pasta inteira.

### Cada encantamento

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Chave         | Obrigatória | Valor                | Padrão  | O que faz                                                                                                          |
| ------------- | ----------- | -------------------- | ------- | ------------------------------------------------------------------------------------------------------------------ |
| `enchantment` | sim         | nome de encantamento |         | A qual encantamento o arquivo se refere                                                                            |
| `off`         | não         | booleano             | `false` | `true`: a mesa nunca o oferece; saque, comércio e bigornas ainda podem. `false`: a mesa o oferece normalmente      |
| `weight`      | não         | int, 1 ou mais       | o dele  | Com que frequência ele sai em relação aos outros; no vanilla vai de 1 para os mais raros a 10                      |
| `minLevel`    | não         | int, 1 ou mais       | o dele  | O nível mais baixo que a mesa oferece                                                                              |
| `maxLevel`    | não         | int, 1 ou mais       | o dele  | O nível mais alto que a mesa oferece, que pode passar do máximo do próprio encantamento                            |
| `requires`    | não         | lista de textos      | nenhum  | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar todos presentes, ou o arquivo é ignorado |

### Cada item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Chave            | Obrigatória | Valor                                                         | Padrão                   | O que faz                                                                                                                                                      |
| ---------------- | ----------- | ------------------------------------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sim         | nome de item, `#` e um nome do dicionário de minérios, ou `*` |                          | O item na mesa. Um nome de item vence um nome do dicionário e este vence `*`; entre dois do mesmo tipo vale o arquivo carregado por último                     |
| `enchantable`    | não         | booleano                                                      | vanilla                  | `true` deixa a mesa aceitar um item que o vanilla recusa, e `false` recusa um que ela aceitaria                                                                |
| `enchantability` | não         | int, 1 ou mais                                                | o do próprio item        | O quanto ele aceita encantamentos: quanto maior, mais fortes e numerosos os sorteios. No vanilla vai de 1 a 25; ferramentas de diamante têm 10 e as de ouro 22 |
| `enchantments`   | não         | lista de nomes de encantamento                                | o que combina com o item | Os únicos encantamentos que a mesa pode sortear para ele, combinem ou não com ele de outro modo                                                                |
| `requires`       | não         | lista de textos                                               | nenhum                   | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar todos presentes, ou o arquivo é ignorado                                             |

Um item que se tornou encantável sem ter encantabilidade própria também precisa de `enchantability`, senão nada é sorteado para ele.

### A mesa inteira

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Chave                                                                       | Obrigatória | Valor                              | Padrão      | O que faz                                                                                                                                                                                                                                                                                                                              |
| --------------------------------------------------------------------------- | ----------- | ---------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | não         | lista de 3 ints, cada um 1 ou mais | sorteado    | O nível que cada slot, de cima para baixo, pede no lugar do sorteado; os encantamentos dele também são sorteados nesse nível                                                                                                                                                                                                           |
| `enchantCosts`                                                              | não         | lista de 3 ints, cada um 0 ou mais | `[1, 2, 3]` | Os níveis que cada slot tira ao ser escolhido                                                                                                                                                                                                                                                                                          |
| `lapisCosts`                                                                | não         | lista de 3 ints, cada um 1 ou mais | `[1, 2, 3]` | O lápis-lazúli que cada slot tira ao ser escolhido, que precisa estar na mesa                                                                                                                                                                                                                                                          |
| `shelfCap`                                                                  | não         | int, 0 ou mais                     | `15`        | Quantas estantes de livros contam no máximo                                                                                                                                                                                                                                                                                            |
| `shelfPower`                                                                | não         | número de 0 a 16                   | `1`         | Quanto cada estante de livros conta, arredondado sobre o total                                                                                                                                                                                                                                                                         |
| `keepLapis`                                                                 | não         | booleano                           | `false`     | `true` faz o lápis-lazúli posto na mesa ficar lá quando a tela fecha, aparecer para o próximo jogador que a abrir e cair quando a mesa é quebrada. Um segundo jogador que abrir a mesa enquanto outro a tem aberta encontra o slot vazio. `false`: a mesa não o guarda, então o lápis-lazúli volta para o jogador quando a tela fecha. |
| `advancement`                                                               | não         | `namespace:path`                   | nenhum      | Uma conquista que o jogador precisa ter para usar a mesa de forma alguma. Não cumprida, o clique de encantar não faz nada                                                                                                                                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item  | nenhum      | As chaves de posição, iguais às `needs` de um item. Não cumpridas, o clique de encantar não faz nada                                                                                                                                                                                                                                   |
| `requires`                                                                  | não         | lista de textos                    | nenhum      | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar todos presentes, ou o arquivo é ignorado                                                                                                                                                                                                                     |

Com o Quark's Matrix Enchanting ligado, a mesa do próprio Quark mantém o seu lápis-lazúli e `keepLapis` fica de fora.

A tela continua mostrando o um, dois e três do vanilla ao lado dos slots e nas dicas deles; o que a mesa confere e tira segue o arquivo.

## Dormir

`<namespace>/sleeping/*.json` define como funcionam as camas e o pulo da noite no servidor inteiro. O nome do arquivo é escolhido pelo pack; vários arquivos se somam, uma chave que um arquivo posterior define vence, e uma chave omitida mantém o vanilla.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Chave                 | Obrigatório | Valor                    | Padrão  | O que faz                                                                                                                                                                                                                             |
| --------------------- | ----------- | ------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | não         | booleano                 | `true`  | `true`: dormir numa cama move o ponto de spawn. `false`: dormir numa cama não move mais um ponto de spawn que o jogador já tem; a tela da cama ganha um botão Definir spawn. Um jogador sem ponto de spawn válido ainda recebe a cama |
| `bedSpawnByDay`       | não         | booleano                 | `false` | `true` e usar uma cama de dia define o ponto de spawn ali, a menos que o jogador agache. `false`: uma cama usada de dia não define ponto de spawn ali. Lido só quando `bedSetsSpawn` é `false`                                        |
| `sleepShare`          | não         | inteiro de 0 a 100       | `100`   | Porcentagem dos jogadores contados que precisam estar dormindo para pular a noite; `0` significa que basta um dorminhoco                                                                                                              |
| `sleepLeavesOutBelow` | não         | inteiro (Y)              | nenhum  | Jogadores acordados parados abaixo deste Y ficam de fora da contagem                                                                                                                                                                  |
| `sleepSays`           | não         | chave de idioma ou texto | nenhum  | Fala para os jogadores daquela dimensão quando alguém dorme                                                                                                                                                                           |
| `wakeSays`            | não         | chave de idioma ou texto | nenhum  | Fala quando alguém sai da cama ainda de noite                                                                                                                                                                                         |
| `morningSays`         | não         | chave de idioma ou texto | nenhum  | Fala quando dormir pula a noite                                                                                                                                                                                                       |
| `sleepSaysIn`         | não         | `chat` ou `bar`          | `chat`  | Onde as três falas aparecem: no chat ou na barra de ação                                                                                                                                                                              |

As falas recebem `%1$s` o nome do jogador, `%2$s` os jogadores dormindo, `%3$s` os jogadores contados e `%4$s` os jogadores deixados de fora; a fala da manhã cita um dos últimos jogadores que dormiam. Um valor é uma das chaves prontas do RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), uma chave do arquivo de idioma do pack ou texto puro, mostrado como está escrito.

Com `bedSetsSpawn` como `false`, a tela da cama mostra o botão Definir spawn quando a cama não é o ponto de spawn do jogador, uma linha azul quando é, uma linha vermelha quando o jogador ainda não tem ponto de spawn e esta cama vira o ponto, e uma linha verde assim que o botão o moveu. Um ponto de spawn definido com `/spawnpoint` conta como um que o jogador tem. Com `bedSpawnByDay`, uma linha no chat diz que o ponto de spawn foi definido. Um jogador sem RDPL no cliente não ganha o botão, e o ponto de spawn continua onde estava.

Um `rules.sleep` definido como `false` num ambiente impede que uma dimensão tenha qualquer sono ([Ambientes](06-the-world-1.md#ambientes)).

## Drops de blocos

*criação, saque e comércio*

`<namespace>/block_drops/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Os blocos do vanilla 1.12 não têm tabelas de saque, então um pacote podia acrescentar ao que seus próprios blocos soltam, mas não mexer em pedra, em um minério ou no bloco de outro mod. Isto consegue: uma regra indica um bloco e o que um jogador que o colhe solta além dos drops habituais, ou no lugar deles.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

Uma regra pode rodar um script no lugar dos seus drops, ou ao lado deles. Este roda um arquivo de script com um argumento e um include compartilhado, e não larga nenhum drop próprio:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Chave                                                                                                   | Obrigatória        | Valor                                  | Padrão  | O que faz                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | ------------------ | -------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | não                | lista de textos                        | nenhum  | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                               |
| `block`                                                                                                 | sim                | id de bloco                            |         | O bloco que a regra observa                                                                                                                                                                                                   |
| `meta`                                                                                                  | não                | int                                    | `-1`    | Apenas estes metadados do bloco; `-1` é todo estado                                                                                                                                                                           |
| `replace`                                                                                               | não                | booleano                               | `false` | Se os drops habituais são descartados antes de estes serem sorteados: `true` são descartados, `false` são mantidos junto com estes                                                                                            |
| `advancement`                                                                                           | não                | `namespace:path`                       | nenhum  | A regra só vale para um jogador que tenha esse avanço, de modo que o mesmo bloco pode soltar uma coisa antes e outra depois                                                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                | como em uma trava de receita           | nenhum  | A posição que o jogador que quebra o bloco precisa, verificada como para uma trava de receita. Uma quebra sem jogador nunca atende a essa exigência                                                                           |
| `luckAtLeast`, `luckAtMost`                                                                             | não                | float                                  | nenhum  | O atributo Sorte do jogador precisa estar no mínimo, ou no máximo, neste valor. Uma quebra sem jogador nunca atende a essa exigência                                                                                          |
| `once`                                                                                                  | não                | objeto                                 | nenhum  | Faz a regra valer uma vez para cada jogador. `per` tem de ser `player` e `grant` o id de um avanço. A regra se aplica a um jogador que ainda não tem esse avanço, e o avanço é dado a ele assim que a regra roda. Veja abaixo |
| `runs`                                                                                                  | não                | id de função                           | nenhum  | Uma função executada cada vez que a regra se aplica, como o jogador que quebrou o bloco, ou no bloco quando nenhum jogador o quebrou. Uma função que nenhum pacote fornece é registrada no log                                |
| `where`                                                                                                 | não                | objeto                                 | nenhum  | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no bloco. Ausente significa em todo lugar                                                                                                       |
| `when`                                                                                                  | não                | objeto                                 | nenhum  | Julga a quebra pelas mesmas chaves do `when` de uma carta. Sem ele, não há verificação                                                                                                                                        |
| `script`                                                                                                | não                | texto                                  | nenhum  | Texto de script inline no lugar de `scriptFile`, nunca os dois. Ele vê `pos`, a posição do bloco, com `drops` e `state` ao lado. Devolver `"cancel"` limpa os drops                                                           |
| `scriptFile`                                                                                            | não                | `scripts/<nome>.js`                    | nenhum  | Um arquivo de script executado do mesmo jeito que `script`, no lugar dele                                                                                                                                                     |
| `args`                                                                                                  | não                | objeto                                 | nenhum  | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                           |
| `include`                                                                                               | não                | `scripts/<nome>.js` ou uma lista deles | nenhum  | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                 |
| `drops`                                                                                                 | não, com um script | lista de drops                         |         | Cada um sorteado separadamente quando um jogador quebra o bloco                                                                                                                                                               |

Cada drop:

| Chave        | Obrigatória                        | Valor                       | Padrão   | O que faz                                                                                                                                                   |
| ------------ | ---------------------------------- | --------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sim, a menos que haja `experience` | id de item                  |          | O que cai, com metadados como `minecraft:dye:4`                                                                                                             |
| `experience` | não                                | número ou `low-high`        |          | No lugar de um item, essa quantidade de experiência em orbes, sorteada de modo uniforme dentro do intervalo. `chance` e `silkTouch` valem como para um item |
| `count`      | não                                | número ou `low-high`        | `1`      | Quantos, sorteados de modo uniforme dentro do intervalo                                                                                                     |
| `chance`     | não                                | float                       | `1.0`    | A probabilidade de o drop ocorrer, sendo `0.05` uma quebra em vinte                                                                                         |
| `fortune`    | não                                | int                         | `0`      | Até esta quantidade extra por nível de Fortuna na ferramenta                                                                                                |
| `silkTouch`  | não                                | `either`, `only` ou `never` | `either` | Se o drop exige uma ferramenta com Toque Suave, a recusa, ou tanto faz                                                                                      |

As regras só enxergam a colheita de um jogador; explosões, pistões e o grief de mobs não sorteiam nada. Várias regras para um mesmo bloco se aplicam todas, e um `replace` em qualquer uma delas limpa antes os drops habituais.

Um `when` também aceita um membro `script`. Uma regra com script e sem drops é válida. O script roda depois da função `runs`, e um script que devolve `"cancel"` limpa os drops daquela quebra. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

**Uma tag em `block`.** Escreva um nome do dicionário de minérios (ore dictionary) com um `#` na frente, como `"#oreIron"`, e a regra vale para todo bloco que tiver um item sob esse nome no dicionário. Um nome com dois-pontos, como `"#forge:ores/iron"`, vira o seu nome do dicionário de minérios onde ele existir. Um nome que não tem entrada no dicionário nesta versão, ou que não tem membros, é registrado no log e o arquivo é ignorado. `meta` ainda vale para os blocos que casarem. Os membros são calculados na primeira vez que a regra é necessária e de novo depois de um recarregamento.

**Uma vez por jogador.** `once` entrega uma recompensa uma única vez a cada jogador, usando um avanço para lembrar quem já a recebeu. `per` (que tem de ser `player`) e `grant` são obrigatórios, e o arquivo é ignorado com uma linha no log quando algum deles falta ou quando `once` não é um objeto. A regra só conta para um jogador real num servidor, nunca para uma explosão, uma máquina ou um jogador falso, e só enquanto esse jogador não tiver o avanço `grant`. Depois que a regra larga os seus itens e executa a sua função, o jogador recebe o avanço, então a próxima quebra não faz nada. Se nenhum pacote fornece o avanço, o log diz que a regra é pulada, e ela nunca vale. `once` pode ser combinado com `advancement`, que também tem de valer.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Colheita com clique direito

*criação, saque e comércio*

`<namespace>/harvests/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Clicar com o botão direito numa plantação madura normalmente não faz nada. Um arquivo aqui faz as plantações citadas serem colhidas quando um jogador clica nelas com o botão direito já maduras: a plantação solta seus drops de sempre e é replantada no lugar com idade 0, de modo que um clique faz o trabalho de quebrá-la e plantar uma semente. Sem arquivo nada muda, e um pack que queira deixar a escolha para o jogador coloca uma entrada `config:` em `requires`, como descrito em Opções de pack.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Chave                                                                                                   | Obrigatória | Valor                        | Padrão                           | O que faz                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | sim         | lista de ids de bloco        |                                  | Os blocos de plantação colhidos com o clique direito, do vanilla ou de um pack. Um bloco que nada registra é ignorado com uma linha no log |
| `age`                                                                                                   | não         | int                          | o maior `age` que o bloco admite | A idade a partir da qual uma plantação conta como madura, para todas as plantações do arquivo                                              |
| `replant`                                                                                               | não         | boolean                      | `true`                           | Se a plantação volta à idade 0 onde está (`true`), ou é removida depois de soltar os drops (`false`)                                       |
| `advancement`                                                                                           | não         | texto                        | nenhum                           | Uma conquista que o jogador precisa ter para este arquivo funcionar para ele. Sem ela o arquivo vale para todos                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita | nenhum                           | A posição que o jogador precisa para este arquivo funcionar para ele, verificada como para uma trava de receita                            |
| `requires`                                                                                              | não         | lista de strings             | nenhum                           | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                |

Qualquer bloco com uma propriedade inteira `age` pode ser citado. Uma plantação que não está madura, um jogador agachado, um espectador e um jogador que não tenha o `advancement` ou a posição exigida ficam com o clique direito de sempre. A colheita consulta antes o evento de quebra de bloco, então claims, zonas e scripts podem recusá-la, e ela conta a estatística do bloco e custa a exaustão de quebrar um bloco. Os drops são os que quebrar a plantação daria, com a Fortuna da ferramenta na mão e todas as regras de Drops de blocos valendo, e o replantio tira deles uma semente da plantação, se o jogador tiver uma. A tarefa `harvestFarmland` do aldeão é separada e não muda.

## Mineração de veios

*criação, saque e comércio*

`<namespace>/veins/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Quebrar um minério com uma picareta normalmente quebra só aquele bloco. Um arquivo aqui indica um grupo de blocos e as ferramentas que o mineram de uma vez: quando um jogador no modo sobrevivência quebra um bloco do grupo com uma dessas ferramentas na mão principal, os blocos do mesmo tipo que o tocam também são quebrados, os mais próximos primeiro, até um limite. Sem arquivo nada muda, e um pack que queira deixar a escolha para o jogador coloca uma entrada `config:` em `requires`, como descrito em Opções de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Chave                                                                                                   | Obrigatória | Valor                                                                                                        | Padrão | O que faz                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza |        | O grupo. Só blocos de um mesmo tipo formam um veio, nunca dois blocos diferentes do grupo                                                          |
| `tools`                                                                                                 | sim         | lista de ids de item, `modid:item:meta` na 1.12.2                                                            |        | Segurado na mão principal quando o primeiro bloco quebra. Um item que não existe é ignorado com uma linha no log                                   |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                              | `16`   | Máximo de blocos quebrados além do primeiro                                                                                                        |
| `hunger`                                                                                                | não         | float, 0 ou mais                                                                                             | `0.1`  | Pontos de fome por bloco extra. 1 ponto equivale a 4 de exaustão. O primeiro bloco custa o valor habitual do vanilla                               |
| `advancement`                                                                                           | não         | texto                                                                                                        | nenhum | Uma conquista que o jogador precisa ter para o grupo valer para ele. Sem ela, vale para todos                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita                                                                                 | nenhum | A posição que o jogador precisa para este grupo funcionar para ele, verificada como para uma trava de receita. Um jogador falso nunca minera veios |
| `requires`                                                                                              | não         | lista de strings                                                                                             | nenhum | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                        |

Tocar significa dividir uma face, uma aresta ou um canto, então cada bloco tem 26 vizinhos. Só no modo sobrevivência: jogadores no criativo e espectadores quebram um bloco só, como sempre. Para quando a ferramenta quebra ou a barra de comida do jogador chega a 0. Cada bloco extra solta seus drops de sempre, com o Fortuna da ferramenta na mão e todas as regras de Drops de blocos, e gasta um uso da ferramenta. Não age sobre um bloco que um grupo de dureza mantém. São dados de pack só de servidor e não precisam de nada no cliente. Um arquivo sem blocos ou ferramentas válidos é ignorado com uma linha de erro.

## Colunas que caem

*criação, saque e comércio*

`<namespace>/columns/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Quando um jogador quebra um bloco, a sequência de blocos que caem listados logo acima dele também quebra, até um limite. Cada bloco dispara o próprio evento de quebra, então proteções e terrenos podem impedi-lo, e a coluna não gasta a ferramenta nem usa Fortuna, Toque de Seda, fundição ou fome, seja o que for que esteja na mão.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Chave                                                                                                   | Obrigatória | Valor                                                                                                        | Padrão  | O que faz                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | não         | lista de strings                                                                                             | nenhum  | Ids de mod que precisam estar carregados, como em outros lugares.                                                                                                                     |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza |         | Correspondências de bloco, na mesma forma de `blocks` da mineração de veios.                                                                                                          |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                              | `256`   | Máximo de blocos removidos acima do quebrado.                                                                                                                                         |
| `includeSelf`                                                                                           | não         | bool                                                                                                         | `false` | Quando `true`, quebrar um bloco da lista também remove os blocos da lista acima dele. `false`: remove apenas o bloco quebrado.                                                        |
| `unlessSneaking`                                                                                        | não         | bool                                                                                                         | `false` | Quando `true`, um jogador agachado quebra só esse bloco. `false`: agachar não faz diferença.                                                                                          |
| `alternate`                                                                                             | não         | objeto com `item` e `chance` (0 a 1)                                                                         | nenhum  | Cada bloco da coluna deixa cair `item` numa rolagem bem-sucedida, ou o próprio item do bloco numa falha. Sem ele, cada bloco deixa cair seus drops normais com Fortuna 0.             |
| `dropRules`                                                                                             | não         | bool                                                                                                         | `false` | Quando `true`, os drops de cada bloco da coluna passam por todas as regras de Drops de blocos, como faz uma colheita de plantação. `false`: essas regras não veem os drops da coluna. |
| `advancement`                                                                                           | não         | texto                                                                                                        | nenhum  | Uma conquista que o jogador precisa ter para este arquivo funcionar para ele. Sem ela o arquivo vale para todos.                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita                                                                                 | nenhum  | A posição que o jogador precisa para este arquivo funcionar para ele, verificada como para uma trava de receita.                                                                      |

Jogadores falsos nunca a acionam, e jogadores no criativo não recebem drops. Os arquivos se acumulam; usa-se o primeiro cujos blocos contêm o bloco acima do quebrado. Ao carregar, o log mostra `Loaded N falling column group(s)`, e um arquivo que cite um bloco não registrado ou um `alternate` inválido registra um erro.

## Decomposição de folhas

*criação, saque e comércio*

`<namespace>/leaf_decay/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, cada arquivo traz uma regra e vários arquivos se acumulam.

Quando um tronco ou outro bloco que sustenta folhas é removido, as folhas cobertas num raio de 4 blocos são marcadas para decompor e um tick de decomposição é agendado após um atraso aleatório entre `minTicks` e `maxTicks`, em vez de esperar pelos ticks aleatórios do vanilla. Depois, a própria decomposição do vanilla decide se cada folha realmente cai: folhas ainda ligadas a um tronco ficam, e folhas colocadas por um jogador nunca são tocadas.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Chave        | Obrigatória  | Valor                                                                                                        | Padrão             | O que faz                                                                                                                                     |
| ------------ | ------------ | ------------------------------------------------------------------------------------------------------------ | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não          | lista de strings                                                                                             | nenhum             | Ids de mod que precisam estar carregados, como em outros lugares.                                                                             |
| `blocks`     | uma das três | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza |                    | Blocos de folhas que a regra cobre, na mesma forma de `blocks` das colunas que caem.                                                          |
| `tag`        | uma das três | lista de strings                                                                                             |                    | Nomes do dicionário de minérios com um `#` na frente, como `#treeLeaves`. Um id de bloco também é aceito. Os nomes são lidos no primeiro uso. |
| `all`        | uma das três | bool                                                                                                         | `false`            | `true`: todo bloco de folhas que pode decompor é coberto. `false`: não os cobre.                                                              |
| `except`     | não          | objeto com `blocks` e `tag`                                                                                  | nenhum             | Folhas que a regra não cobre mesmo que as chaves acima as citem, nas mesmas formas.                                                           |
| `dimensions` | não          | lista de ids ou nomes de dimensões                                                                           | todas as dimensões | As dimensões em que a regra vale, por id ou por nome, como `-1` ou `the_nether`.                                                              |
| `minTicks`   | não          | int, de 1 a 1200                                                                                             | `10`               | Menor atraso antes do tick de decomposição de uma folha.                                                                                      |
| `maxTicks`   | não          | int, de 1 a 1200                                                                                             | `60`               | Maior atraso. Não pode ser menor que `minTicks`.                                                                                              |

Uma regra precisa de pelo menos uma entre `blocks`, `tag` e `all`; um arquivo sem nenhuma é ignorado com uma linha de erro, assim como um cujo `maxTicks` seja menor que `minTicks`. A primeira regra, na ordem dos arquivos, que cobre a folha e a dimensão e não a exclui define o atraso. Só são cobertas as folhas que o vanilla deixa decompor, e apenas em chunks carregados. Um bloco de folhas de mod que sobrescreva `updateTick` recebe um tick extra por disparo, e as folhas do Dynamic Trees nunca são tocadas, mesmo que um arquivo as liste. São dados de pacote do servidor e não exigem nada no cliente; sem arquivo não há trabalho extra e as folhas se comportam como hoje. Ao carregar, o log mostra `Loaded N leaf decay rule(s)`, e um arquivo que não cite nenhum bloco registrado nem tag registra `Leaf decay <key> names no registered blocks, ignoring it`.

## Regras de crescimento de árvores

*criação, saque e comércio*

`<namespace>/tree_growth/*.json`

Uma regra dá árvores em crescimento às mudas que não são suas: as do vanilla ou as de outros mods. Ela tem as mesmas chaves de crescimento do bloco `sapling` em [Mudas](03-blocks-and-items-1.md#mudas), e não registra nada. Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Chave                                          | Obrigatória | Valor                | Padrão                                           | O que faz                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------- | ----------- | -------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                                     | sim         | um alvo ou uma lista |                                                  | Os estados de muda que a regra pega. Um alvo é `"minecraft:sapling:0"` (bloco, depois meta), `{ "block": "minecraft:sapling", "meta": 2 }`, ou `"#treeSapling"`, um nome do dicionário de minérios que casa pelo item do bloco e pelo meta que ele solta. Quando duas regras casam com o mesmo estado, a primeira carregada vence e a outra registra um aviso |
| `chance`                                       | não         | número de `0` a `1`  | nenhum: o tick aleatório do próprio bloco decide | Chance de um tick aleatório ou de crescimento contar, `0.2` para um em cinco. Quando dado, o RDPL decide o tick aleatório da muda no lugar do bloco                                                                                                                                                                                                           |
| `light`                                        | não         | int, como em Mudas   | nenhum: o tick aleatório do próprio bloco decide | Quando dado, o RDPL decide o tick aleatório da muda no lugar do bloco                                                                                                                                                                                                                                                                                         |
| todas as outras chaves de crescimento de Mudas | não         | como em Mudas        | como em Mudas                                    | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` e `waterRange` funcionam igual aqui                                                                                                                                                          |

Sem `trees`, uma regra só muda o que as suas outras chaves mudam. Uma regra sem nenhuma chave além de `saplings` registra um aviso e não faz nada.

Uma regra nunca lê `stages`, `soil`, `log`, `leaves`, `height`, `structure` ou `structures`: o estágio do próprio bloco, o teste de sobrevivência dele e a própria árvore decidem isso. Uma regra que cite um dos seus blocos `sapling` do RDPL é pulada com um aviso, porque o JSON desse bloco é a regra dele. Um bloco que casa e não aceita farinha de ossos nem recebe ticks aleatórios é pulado com um aviso, já que o RDPL não tem como fazê-lo começar.

As mudas do Dynamic Trees são sempre deixadas para o Dynamic Trees. Uma regra que cite uma delas é pulada, e o log diz isso.

O crescimento por chance e por tick aleatório precisa de randomTickSpeed acima de 0; com 0, nada desse tipo cresce. Uma muda que a geração do mundo ou uma estrutura colocou sob uma regra `time` só começa a partir de um tick aleatório, então com randomTickSpeed 0 ela espera, enquanto uma muda que um jogador plantou cresce.

## Propagação de flores

*criação, saque e comércio*

`<namespace>/flower_spreads/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Farinha de osso na grama faz crescer grama alta e as flores próprias do bioma. Um arquivo aqui adiciona flores à sua escolha ao redor do bloco, de qualquer mod, quer um jogador ou um distribuidor use a farinha de osso. O crescimento vanilla continua funcionando, então essas flores vêm além dele. Uma flor nunca é colocada em um ponto onde quem usou a farinha não poderia colocá-la: um claim que recusa a colocação dele, ou uma zona cuja lista `places` recusa aquela flor, pula o ponto. Sem arquivo nada muda; um pacote que quer que a escolha seja do jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Chave      | Obrigatória | Valor                                                                                                        | Padrão                                                                     | O que faz                                                                                                                                                                                        |
| ---------- | ----------- | ------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires` | não         | lista de strings                                                                                             | nenhum                                                                     | Ids de mod que precisam estar carregados, ou opções `config:`, como em outros lugares.                                                                                                           |
| `on`       | não         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 e posteriores) | Blocos sobre os quais a farinha de osso é usada. Serve qualquer bloco que ela consiga fazer crescer, como uma plantação.                                                                         |
| `flowers`  | não         | lista de ids de bloco, com `meta` ou `properties`                                                            | nenhum                                                                     | Flores a colocar. Um bloco sem `meta` ou `properties` coloca qualquer um dos seus estados.                                                                                                       |
| `oreDict`  | não         | lista de nomes de minério (somente 1.12.2)                                                                   | nenhum                                                                     | Cada bloco registrado com esses nomes de minério é adicionado às flores.                                                                                                                         |
| `tag`      | não         | lista de tags de bloco (1.20.1 e posteriores)                                                                | nenhum                                                                     | Cada bloco nessas tags é adicionado às flores.                                                                                                                                                   |
| `everyMod` | não         | bool                                                                                                         | `false`                                                                    | `true`: cada flor de cada mod é adicionada: no 1.12.2 cada bloco de flor, no 1.20.1 e posteriores a tag `minecraft:small_flowers` sem a rosa murcha. `false`: isso não adiciona todas as flores. |
| `radius`   | não         | int, de 1 a 8                                                                                                | `3`                                                                        | Até onde do bloco, em círculo, as flores podem ir.                                                                                                                                               |
| `count`    | não         | int, de 1 a 64                                                                                               | `4`                                                                        | Máximo de flores colocadas por uso da farinha de osso.                                                                                                                                           |

Uma flor só vai no ar, um bloco acima do nível do chão do bloco usado ou um bloco para cima ou para baixo, e só onde essa flor poderia ficar, nunca no bloco diretamente acima do usado. A lista de flores é lida a cada uso, então tags e nomes de minério que outros mods preenchem depois também contam. Os arquivos se acumulam; usa-se o primeiro cujo `on` contém o bloco. Um arquivo precisa de pelo menos um de `flowers`, `oreDict`, `tag` ou `everyMod`. Ao carregar, o log mostra `Loaded N flower spread rule(s)`, e um arquivo sem bloco `on` registrado ou sem fonte de flores registra um erro e é ignorado. No 1.20.1 e posteriores, um arquivo que usa `oreDict` registra um aviso para usar `tag`. São dados do servidor e não precisam de nada no cliente.

## Carregar

*criação, saque e comércio*

`<namespace>/carries/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Um jogador que se agacha e clica com o botão direito com a mão principal vazia pega um bloco ou mob da lista, e agachado com o botão direito em um bloco o coloca de volta na face clicada. Um bloco carregado mantém os dados da sua entidade de bloco e um mob carregado mantém todos os dados da sua entidade. Quem carrega se move à metade da velocidade, uma linha da barra de ação diz o que está sendo carregado, e a carga fica nos dados do jogador ao reconectar e depois da morte, a não ser que `onDeath` diga o contrário. As linhas da barra de ação são enviadas como texto pronto, então um cliente sem o mod também as lê.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Chave                                                                                                   | Obrigatória | Valor                                               | Padrão  | O que faz                                                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | não         | texto                                               | nenhum  | Uma conquista que o jogador precisa ter para pegar o que este arquivo lista. Sem ela o arquivo vale para todos                                                                                                                                                |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita                        | nenhum  | A posição que o jogador precisa para pegar o que este arquivo lista, verificada como para uma trava de receita. Quem não a tem recebe a linha de recusa habitual                                                                                              |
| `onDeath`                                                                                               | não         | `keep`, `drop`, `release`                           | `keep`  | O que acontece com um item carregado quando quem carrega morre. `keep`: ele fica nos dados do jogador. `drop`: um bloco cai como item, e um mob é solto. `release`: um bloco é posto no lugar onde a morte aconteceu                                          |
| `blocks`                                                                                                | não         | lista de ids de bloco ou objetos de correspondência | nenhum  | Os blocos que podem ser carregados, do vanilla ou de um pack. Cada entrada é escrita como uma entrada `blocks` da Mineração de veios: um id, `modid:block:meta` ou um objeto com `block` e `meta`. Um bloco que nada registra é ignorado com uma linha no log |
| `mobs`                                                                                                  | não         | lista de ids de entidade                            | nenhum  | Os mobs que podem ser carregados, por id de entidade, do vanilla ou de um pack. Um id que nada registra é ignorado com uma linha de log                                                                                                                       |
| `includeVariants`                                                                                       | não         | booleano                                            | `false` | `true`: os mobs listados neste arquivo também cobrem as variantes de entidade baseadas neles. `false`: só os ids exatos são carregados                                                                                                                        |
| `requires`                                                                                              | não         | lista de strings                                    | nenhum  | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                   |

Só ids, sem tags. Estruturas de dois blocos, como portas, plantas altas e camas, não podem ser carregadas, nem blocos protegidos ou com dureza abaixo de 0. Os passageiros de um mob são soltos quando ele é pego, a guia não recebe tratamento especial e nada é desenhado em quem carrega. Os dados carregados não passam pelo data fixer ao atualizar o jogo, e uma carga cujo bloco ou mob não é mais encontrado é apagada com uma linha de erro no log. Um mob de pack agachado que tenha interface de armazenamento é pego em vez de abri-la.

## Portas pareadas

*criação, saque e comércio*

`<namespace>/paired_doors/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Uma porta que fica ao lado de outra, com as dobradiças espelhadas, se move junto com ela. Quando um jogador usa uma, um sinal de redstone a muda, ou um mob a abre ou fecha, a outra abre ou fecha do mesmo jeito, então uma porta dupla se comporta como uma porta só. Sem arquivo nada muda; um pack que quer que o pareamento seja escolha do jogador coloca uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Chave            | Obrigatória | Valor                                        | Padrão  | O que faz                                                                                                                                                                                                                              |
| ---------------- | ----------- | -------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | não         | lista de strings                             | nenhum  | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como nos demais.                                                                                                                                      |
| `blocks`         | não         | lista de ids de bloco ou objetos com `block` | nenhum  | As portas que esta regra cobre. Escreva só ids: o meta de uma porta guarda a direção e o estado aberto, não o tipo, então não separa uma porta. Uma regra precisa de `blocks` ou `all`, senão registra uma linha de erro e é ignorada. |
| `all`            | não         | booleano                                     | `false` | `true`: conta cada porta de qualquer mod, sem precisar de lista. `false`: só contam as portas da lista.                                                                                                                                |
| `unlessSneaking` | não         | booleano                                     | `true`  | Se `true`, um jogador agachado move só a porta que usou. `false`: agachar não faz diferença.                                                                                                                                           |
| `mobs`           | não         | booleano                                     | `false` | Se `true`, uma porta alterada por um mob, por um comando ou por código de outro mod também move a sua par. `false`: o comportamento atual, então essa porta se move sozinha.                                                           |

Duas portas se pareiam quando a par fica logo ao lado da porta, tem a dobradiça espelhada e a mesma direção, é coberta pela mesma regra, estava no mesmo estado aberto da porta antes da mudança, e pode ser aberta à mão do mesmo jeito. Portas de ferro se pareiam com portas de ferro e seguem redstone e mobs, mas um clique com a mão nunca move uma delas. Um sinal de redstone em qualquer uma das duas move as duas, e uma par que o redstone mantém energizada nunca é fechada pelo par. Tudo que não é clique de jogador nem redstone conta como mudança de mob no 1.12.2, e a par só a segue se `mobs` for verdadeiro. Um clique move a par só se o jogador pode usar as duas portas pelas regras de claim, e uma mudança de redstone ou de mob só se as duas portas têm o mesmo dono de claim. Um par que está em uma zona cuja lista `opens` recusa esta porta não é movido, seja quem for que mudou a primeira porta. Um par que de fato se move primeiro dispara o evento de script `block_interact` para a posição dele, e um script que o cancela mantém o par como está. Jogadores falsos nunca movem um par, e alçapões e portões de cerca não entram. Um carregamento registra `Loaded N paired door rule(s)`, e um arquivo que não nomeia nenhum bloco registrado registra uma linha de erro e é ignorado. No 1.12.2 não existe a chave `tag`; tags são da 1.20.1 em diante.

## Comportamentos de dispensador

*criação, saque e comércio*

`<namespace>/dispenser_behaviors/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Decide o que um dispensador faz com um item. Um arquivo tem um objeto ou uma lista de objetos, um por item.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| Chave        | Tipo           | Padrão                  | O que faz                                                                                                                                                   |
| ------------ | -------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | id de item     | nenhum                  | O item que o dispensador trata, como `namespace:name`. Um item desconhecido registra uma linha no log com o nome do arquivo e o id, e a entrada é ignorada. |
| `action`     | texto          | nenhum                  | Uma das ações abaixo. Uma desconhecida registra uma linha com o nome do arquivo e pula a entrada.                                                           |
| `block`      | id de bloco    | o bloco próprio do item | Só `place`. O bloco colocado na frente do dispensador, como `namespace:name` ou `namespace:name:meta`. Um bloco desconhecido pula a entrada.                |
| `entity`     | id de entidade | nenhum                  | Só `shoot`, obrigatório. A entidade criada na frente do dispensador. Um id desconhecido, ou nenhum, pula a entrada.                                         |
| `speed`      | número         | `1.1`                   | Só `shoot`. Quão rápido a entidade sai do dispensador.                                                                                                      |
| `inaccuracy` | número         | `6.0`                   | Só `shoot`. Quanto o tiro pode desviar do reto à frente. `0` voa reto.                                                                                      |
| `requires`   | lista          | nenhum                  | Ids de pacote que precisam estar todos carregados para a entrada valer.                                                                                     |

| Ação    | O que o dispensador faz                                                                                                                                          |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Solta um item, como o vanilla faz para um item que não tem comportamento.                                                                                        |
| `place` | Coloca o bloco na frente dele se aquele espaço for substituível, como o ar, e usa um item. Senão, solta o item.                                                  |
| `shoot` | Cria a entidade na frente dele, seguindo o sentido para onde o dispensador está virado, e usa um item.                                                           |
| `fluid` | Coloca na frente dele o fluido que o item guarda, como um balde cheio, e deixa o recipiente vazio no slot. Sem fluido, ou sem espaço substituível, solta o item. |
| `none`  | Não faz nada e mantém a pilha. O dispensador toca o seu som de falha.                                                                                            |

O comportamento da entrada substitui o que o item tinha, inclusive o comportamento próprio de um item do pacote. Cada recarregamento devolve antes os comportamentos do jogo, então tirar um arquivo restaura os originais.

## Conversões de pistão

*criação, saque e comércio*

`<namespace>/piston_conversions/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Transforma um bloco em outro quando um pistão o empurra: o bloco anda um passo e pousa como o novo bloco. Um arquivo tem um objeto ou uma lista de objetos, um por bloco.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| Chave      | Tipo        | Padrão | O que faz                                                                                                                                                                                   |
| ---------- | ----------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | id de bloco | nenhum | O bloco que um empurrão converte. `namespace:name` cobre todo tipo desse bloco; `namespace:name:meta` cobre só esse meta. Um bloco desconhecido registra uma linha no log e pula a entrada. |
| `becomes`  | id de bloco | nenhum | Em que o bloco pousa, como `namespace:name` ou `namespace:name:meta`. Obrigatório; um bloco desconhecido, ou nenhum, registra uma linha e pula a entrada.                                   |
| `requires` | lista       | nenhum | Ids de pacote que precisam estar todos carregados para a entrada valer.                                                                                                                     |

Só um empurrão converte: um pistão pegajoso puxando um bloco de volta o deixa como está. Uma regra com meta vence uma regra para o bloco inteiro, e quando duas entradas nomeiam o mesmo bloco, vale a lida por último. Blocos que o pistão quebra em vez de mover, como flores, e itens que ele empurra não são convertidos. O bloco mostra o novo visual enquanto se move, e um mundo salvo no meio de um empurrão guarda o bloco novo. Em um servidor cujos jogadores não têm o pacote, eles veem o bloco antigo se mover e o novo quando pousa. Cada recarregamento começa sem regras, então tirar um arquivo desfaz a conversão. Um carregamento registra `Loaded N piston conversion(s)`.

## Conversões de itens no mundo

*criação, saque e comércio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Um item largado vira outro item, depois de ficar um tempo em um fluido ou no momento em que pega fogo. Cada arquivo tem uma conversão.

Um arquivo `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Um arquivo `burn_conversions`:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "requires": ["mypack"] }
```

| Chave      | Tipo           | Padrão | O que faz                                                                                                                                                                                                                                             |
| ---------- | -------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`     | id de item     | nenhum | O item largado que converte, como `namespace:name`, `namespace:name:meta`, ou `namespace:name:*` para todo meta. Um item desconhecido registra uma linha no log com o nome do arquivo e o id, e o arquivo é ignorado.                                 |
| `fluid`    | nome de fluido | nenhum | Só `item_in_fluid`, obrigatório. O fluido em que o item precisa estar: `water`, `lava`, o nome de um fluido do Forge ou o id do bloco dele. Fluido parado e corrente contam igual. Um nome que não casa com nenhum fluido colocável ignora o arquivo. |
| `ticks`    | número         | `20`   | Só `item_in_fluid`. Quantos ticks do jogo (20 por segundo) o item precisa ficar no fluido. Sair do fluido recomeça a contagem.                                                                                                                        |
| `becomes`  | objeto         | nenhum | Obrigatório. Em que o item se transforma, com as chaves abaixo.                                                                                                                                                                                       |
| `requires` | lista          | nenhum | Ids de pacote que precisam estar todos carregados para o arquivo valer.                                                                                                                                                                               |

| Chave de `becomes` | Tipo       | Padrão | O que faz                                                                                                   |
| ------------------ | ---------- | ------ | ----------------------------------------------------------------------------------------------------------- |
| `item`             | id de item | nenhum | O resultado, como `namespace:name` ou `namespace:name:meta`, com NBT entre chaves depois dele, se precisar. |
| `count`            | número     | `1`    | Quantos resultados cada item de entrada dá.                                                                 |

Cada item de uma pilha largada converte: 16 de areia com `count` 2 dão 32 bolas de argila. O resultado toma o lugar do item largado, e o que não cabe em uma pilha cai ao lado como mais pilhas. Quando dois arquivos convertem o mesmo item (no mesmo fluido), vale o primeiro lido.

Uma conversão por fogo acontece em qualquer dano de fogo: lava, um bloco de fogo, um fluido em chamas ou um item que já está em chamas. O resultado não queima. Ele fica na lava ou no fogo sem se machucar até ser pego ou desaparecer, ou até o chunk dele descarregar; depois disso queima como qualquer item. Um item que o fogo não machuca (um com `fireResistant`) só converte em um bloco de fogo, já que a lava nunca o machuca.

A lava destrói um item em dois ticks, então um arquivo `item_in_fluid` para `lava` precisa de `ticks` 1, de uma entrada com `fireResistant`, ou de uma conversão por fogo.

O tempo passado em um fluido não é salvo: um item cujo chunk descarrega antes de converter recomeça a contagem. As duas pastas são lidas de novo a cada recarregamento.

## Conversões de explosão

*criação, saque e comércio*

`<namespace>/explosion_conversions/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Transforma um bloco ou um item largado em outro quando uma explosão o pega. Um arquivo tem um objeto ou uma lista de objetos, cada um com `block` ou `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Chave      | Tipo                  | Padrão | O que faz                                                                                                                                                                                                                         |
| ---------- | --------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | id de bloco           | nenhum | Um bloco que a explosão quebraria. `namespace:name` cobre todo tipo desse bloco; `namespace:name:meta` cobre só esse meta. Um bloco desconhecido registra uma linha no log e pula a entrada. Dê `block` ou `item`, nunca os dois. |
| `item`     | id de item            | nenhum | Um item largado que a explosão pega, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todo meta. Um item desconhecido registra uma linha no log e pula a entrada.                                          |
| `becomes`  | id de bloco ou objeto | nenhum | Obrigatório. Para um `block`, o bloco que fica no lugar, como `namespace:name` ou `namespace:name:meta`. Para um `item`, um objeto com as chaves abaixo.                                                                          |
| `requires` | lista                 | nenhum | Ids de pacote que precisam estar todos carregados para a entrada valer.                                                                                                                                                           |

| Chave de `becomes` | Tipo       | Padrão | O que faz                                                                                                   |
| ------------------ | ---------- | ------ | ----------------------------------------------------------------------------------------------------------- |
| `item`             | id de item | nenhum | O resultado, como `namespace:name` ou `namespace:name:meta`, com NBT entre chaves depois dele, se precisar. |
| `count`            | número     | `1`    | Quantos resultados cada item de entrada dá.                                                                 |

Um bloco convertido não é quebrado e não solta nada: ele vira o bloco novo onde estava. Uma regra com meta vence uma regra para o bloco inteiro, e quando duas entradas nomeiam o mesmo bloco, vale a lida por último. Um item convertido toma o lugar do item largado, e a explosão não o machuca. Cada item de uma pilha converte, e o que não cabe em uma pilha cai ao lado como mais pilhas. Quando duas entradas nomeiam o mesmo item, vale a primeira lida. Só explosões no servidor convertem. Cada recarregamento começa sem regras, então tirar um arquivo desfaz a conversão. Um carregamento registra `Loaded N explosion conversion(s)`.

---

## Injeções de saque

*criação, saque e comércio*

`<namespace>/loot_injections/*.json`

Um arquivo aqui acrescenta pools a tabelas de saque que já existem, sejam do vanilla ou de um mod, sem substituí-las como faz um arquivo em `loot_tables/`. O nome do arquivo é você quem escolhe; só a pasta é lida, e vários arquivos se acumulam. Um pool injetado é adicionado depois que as remoções de [Remoções de saque](#remoções-de-saque) rodam, então uma remoção nunca o tira.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Chave        | Obrigatória                             | Valor                    | Padrão | O que faz                                                                                                                                                                                                                                                                                                            |
| ------------ | --------------------------------------- | ------------------------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                                     | lista de textos          | nenhum | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                      |
| `target`     | sim, a menos que `targetType` seja dado | texto ou lista de textos | nenhum | As tabelas que o arquivo acrescenta. Cada palavra é um id de tabela (um nome simples recebe `minecraft:`), `@namespace` para toda tabela desse namespace, ou `/regex/`, que precisa casar com o `namespace:path` inteiro                                                                                             |
| `targetType` | sim, a menos que `target` seja dado     | texto                    | nenhum | Restringe as tabelas pelo tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) ou `fishing` (`gameplay/fishing`). Com `target` também, os dois precisam casar. `gift`, `barter` e `archaeology` são aceitos e não casam com nada nesta versão, com um aviso. Qualquer outro valor ignora o arquivo |
| `pools`      | sim                                     | lista de objetos de pool | nenhum | Pools de tabela de saque comuns, escritos como em um arquivo de `loot_tables/`. Cada um é adicionado a toda tabela que o arquivo mira. Dê a cada pool injetado o seu próprio `name`, já que um pool cujo nome já existe na tabela é registrado no log e pulado                                                       |
| `where`      | não                                     | objeto                   | nenhum | `dimensions`, `environments`, `seasons`, `biomes` e `structures`. Vira uma condição em cada pool do arquivo, então o pool só sorteia nesse lugar. Ausente significa em todo lugar                                                                                                                                    |

- Defina `lootInjections` na configuração como `false` para desligar a pasta. Tabelas de saque são dados do servidor, então o servidor sozinho basta.
- As chaves `target` e `targetType` funcionam do mesmo jeito em [Remoções de saque](#remoções-de-saque).

## Remoções de saque

*criação, saque e comércio*

`<namespace>/loot_removals/*.json`

Um arquivo aqui edita uma tabela de saque que já existe, seja do vanilla ou de um mod: tira entradas, muda o peso, a quantidade ou o item delas, ajusta um pool, ou esvazia a tabela, sem substituí-la como faz um arquivo em `loot_tables/`. Um arquivo pode citar várias tabelas com `target` e `targetType` (as mesmas chaves de [Injeções de saque](#injeções-de-saque)), e vários arquivos para a mesma tabela se aplicam todos.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Chave        | Valor                                                    | O que faz                                                                                                                                                                                                                                    |
| ------------ | -------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | lista de textos                                          | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                              |
| `target`     | texto ou lista de textos                                 | As tabelas que o arquivo edita: um id de tabela (um nome simples recebe `minecraft:`), `@namespace` para toda tabela desse namespace, ou `/regex/`, comparado com o `namespace:path` inteiro. Necessário, a menos que `targetType` seja dado |
| `targetType` | texto                                                    | `chest`, `block`, `entity` ou `fishing`: só tabelas desse tipo. Com `target` também, os dois precisam casar. `gift`, `barter` e `archaeology` não casam com nada nesta versão. Qualquer outro valor ignora o arquivo                         |
| `clear`      | booleano, padrão `false`                                 | `true`: remove todos os pools. A tabela fica vazia, e todas as outras chaves são ignoradas. `false`: os pools são mantidos como estão escritos.                                                                                              |
| `entries`    | lista de `{pool, entry}` ou `{pool, item ou entry, set}` | `{pool, entry}` remove a entrada `entry` do pool `pool`. Um objeto com `set` edita entradas em vez disso, veja abaixo                                                                                                                        |
| `items`      | lista de ids de item ou objetos de item                  | Remove toda entrada desse item, em todos os pools. Um objeto testa o item com mais detalhe, veja abaixo                                                                                                                                      |
| `pools`      | lista de objetos                                         | Altera um pool no lugar, veja abaixo                                                                                                                                                                                                         |
| `replace`    | objeto, id de item para id de item                       | Toda entrada de item do primeiro item, em todos os pools, passa a dar o segundo. Peso, qualidade, funções, condições e nome da entrada permanecem                                                                                            |

Um objeto de `items` aceita estas chaves, e uma entrada que não testa nenhuma delas é ignorada:

| Chave                  | Valor                             | O que testa                                                                                                |
| ---------------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `id`                   | id de item                        | O item é este                                                                                              |
| `enchanted`, `damaged` | booleano                          | A pilha está, ou não está, encantada ou danificada                                                         |
| `nbt` ou `component`   | objeto ou texto NBT               | A pilha carrega essas tags. As duas chaves significam o mesmo nesta versão, e dar as duas ignora a entrada |
| `allOf`, `anyOf`       | lista não vazia de formas de item | Todas, ou pelo menos uma, das formas casam. Uma forma é um id de item ou um objeto com estas chaves        |
| `not`                  | uma forma de item                 | A forma não casa                                                                                           |

Um objeto `entries` com `set` altera as entradas que encontra e não remove nada. Ele precisa de exatamente um entre `item` (toda entrada de item desse item) ou `entry` (a entrada desse nome), e `pool` é opcional; se omitido, vale para todos os pools:

| Chave (dentro de `set`) | Valor                              | O que faz                                                                                                                     |
| ----------------------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `weight`                | número inteiro, 0 a 1000000        | O peso da entrada                                                                                                             |
| `quality`               | número inteiro, -1000000 a 1000000 | A qualidade da entrada                                                                                                        |
| `count`                 | número ou `{min, max}`             | Uma função `set_count` adicionada depois das funções da própria entrada. Uma entrada que não é de item a ignora, com um aviso |

Um objeto `pools` precisa de `pool` e de pelo menos uma das outras chaves:

| Chave        | Valor                       | O que faz                                                            |
| ------------ | --------------------------- | -------------------------------------------------------------------- |
| `pool`       | nome do pool                | O pool a alterar, encontrado do mesmo jeito que `entries` o acha     |
| `rolls`      | número ou `{min, max}`      | Substitui os sorteios do pool                                        |
| `bonusRolls` | número ou `{min, max}`      | Substitui os sorteios bônus do pool                                  |
| `conditions` | lista de condições de saque | Substitui cada condição do pool, então `[]` deixa o pool sem nenhuma |
| `functions`  | lista de funções de saque   | Adicionada depois das funções de cada entrada de item do pool        |

- `pool` combina primeiro com o nome de um pool. Quando nenhum pool tem esse nome, `main` é o primeiro pool e `pool<N>` o pool no índice N, contando a partir de 0.
- `entry` é o nome da entrada, que é o id do item, a menos que a tabela defina um `entryName`.
- Um id simples em `items` ignora as funções de uma entrada, então remove a entrada qualquer que seja a quantidade, o dano ou o NBT que ela daria. Um objeto em `items` que testa `enchanted`, `damaged` ou `nbt` só pode ser julgado pela pilha que a tabela sorteia, então remove as pilhas que casam do que a tabela dá, em vez de remover a entrada.
- Em um arquivo, a ordem é: remoções de `entries`, `items`, `replace`, `entries` com `set`, e depois `pools`.
- As remoções rodam antes de `loot_injections`, então um pool injetado nunca é removido. Um mod que adiciona à tabela depois do RDPL mantém o que adicionou.
- Um pool, entrada ou item que não encontra correspondência gera um aviso no `rdpl.log`, para que o pacote continue funcionando depois que um mod é removido.
- `lootRemovals` na configuração as desliga. Tabelas de saque são dados do servidor, então o servidor sozinho basta.
- Para tirar um item dos drops de um mob pelo que ele vestia ou segurava, use [Drops de mobs](#drops-de-mobs): o equipamento cai fora da tabela de saque, então `items` aqui não consegue alcançá-lo.

## Nomes de tabelas de saque modernos

*criação, saque e comércio*

Tabelas de saque escritas para versões mais novas do Minecraft usam nomes que o 1.12.2 não tem. O RDPL registra nove deles, então uma tabela assim, ou um pool em um arquivo de `loot_tables/`, `loot_injections/` ou `loot_removals/`, é lido como está escrito. Os nomes são usados do jeito que a versão mais nova os usa: condições por `condition`, entradas por `type`, funções por `function`, e propriedades de entidade dentro de `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Condições:

| Nome             | Chave                                        | Valor                                  | O que faz                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | -------------------------------------------- | -------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | lista de condições                     | Vale quando pelo menos um termo vale                                                                                                                                                                                                                                                                                                                                                               |
| `all_of`         | `terms`                                      | lista de condições                     | Vale quando todos os termos valem                                                                                                                                                                                                                                                                                                                                                                  |
| `inverted`       | `term`                                       | uma condição                           | Vale quando o termo não vale                                                                                                                                                                                                                                                                                                                                                                       |
| `weather_check`  | `raining`, `thundering`                      | booleano cada, ambos opcionais         | Vale quando a chuva e a tempestade do mundo estão como indicado. Uma chave omitida não é verificada                                                                                                                                                                                                                                                                                                |
| `time_check`     | `value`, `period`                            | número ou `{min, max}`; número inteiro | Vale quando a hora do mundo está em `value`. Com um `period` acima de 0, a hora é antes reduzida módulo esse período, então `24000` a torna a hora do dia                                                                                                                                                                                                                                          |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | números inteiros, padrão `0`; objeto   | Verifica o bloco na posição da entidade saqueada, ou na do matador quando não há uma, deslocado pelos offsets. Nunca vale quando não há nenhuma das duas. `predicate.light.light` é um número ou `{min, max}` em que o nível de luz precisa estar, e `predicate.fluid.fluids` uma lista de nomes de fluido, um dos quais o bloco precisa ter. Outro membro de `predicate` é ignorado, com um aviso |

Propriedades de entidade, escritas dentro de `properties` de uma condição `entity_properties`:

| Nome       | Valor                                              | O que faz                                                                                                                                                    |
| ---------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `distance` | objeto com `x`, `y`, `z`, `horizontal`, `absolute` | Vale quando a distância da entidade saqueada até a entidade testada cabe. Nunca vale quando a tabela não tem entidade saqueada                               |
| `slots`    | objeto de nome de slot para predicado de item      | Vale quando, para cada nome dado, pelo menos um slot desse nome tem um item que casa com o predicado. Um nome de slot desconhecido faz a tabela não ser lida |

Os nomes de slot são `weapon` (igual a `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` a `hotbar.8`, `inventory.0` a `inventory.26`, `enderchest.0` a `enderchest.26`, `villager.0` a `villager.7`, `horse.saddle` e `horse.0` a `horse.14`. Um `*` no fim de um nome (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) significa qualquer slot desse grupo.

Entradas, escritas como `type` com ou sem `minecraft:`:

| Nome           | Chaves                                                     | O que faz                                                            |
| -------------- | ---------------------------------------------------------- | -------------------------------------------------------------------- |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Oferece o primeiro filho cujas condições valem, e nenhum depois dele |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Oferece os filhos em ordem, até o primeiro cujas condições não valem |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Oferece todo filho cujas condições valem                             |

O que uma entrada composta oferece é sorteado pelo pool como as outras entradas dele: uma escolha por sorteio, por peso, entre tudo o que é oferecido. `weight` tem padrão `1` e `quality` padrão `0`. As `conditions` da própria entrada precisam valer antes, e os filhos também podem ser entradas compostas.

Função:

| Nome              | Chave     | Valor                              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | --------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `toggle_tooltips` | `toggles` | objeto de id de dica para booleano | `true` mostra essa parte da dica do item, `false` a esconde, mudando o `HideFlags` do item. Os ids são `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on` e `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, que dividem uma flag. Outro id é ignorado, com um aviso |

## Alimentos de reprodução

*animais*

`<namespace>/breeding/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Chave        | Obrigatória | Valor                        | Padrão | O que faz                                                                  |
| ------------ | ----------- | ---------------------------- | ------ | -------------------------------------------------------------------------- |
| `entity`     | sim         | nome de registro da entidade | nenhum | O animal, pelo seu nome exato no registro. Subclasses não são reconhecidas |
| `items`      | sim         | lista de nomes de itens      | nenhum | As comidas. Um nome de item pode terminar em `:meta`                       |
| `temptSpeed` | não         | número                       | `1.0`  | A velocidade com que o animal segue um jogador que segura um desses itens  |

Eles são somados ao que o animal já aceita. Alimentam o animal do mesmo jeito que a comida dele: o clique direito põe um adulto em amor e acelera um filhote. Cavalos, burros, mulas e lhamas precisam estar domados e crescidos, como com uma cenoura dourada, e a comida não cura nem faz crescer um potro. Um animal que já segue a própria comida (porco, galinha, vaca, ovelha, vaca-cogumelo, coelho, jaguatirica) também segue um jogador que segure esses itens, na velocidade `temptSpeed`; os outros não passam a seguir. Um animal de mod funciona pelo seu id, a menos que a própria classe dele decida a comida.

## Drops de mobs

*criação, saque e comércio*

`<namespace>/mob_drops/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se acumulam. Um arquivo tira itens nomeados do que os mobs listados largam ao morrer, seja qual for a origem do drop (uma tabela de saque ou um equipamento vestido ou segurado), e acrescenta pilhas a ele. Uma regra pode depender do que o matador segura, do tipo de dano que matou o mob e de o mob já ter largado um item. Sem um arquivo, nada é tirado nem acrescentado.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Uma entrada em `adds` também pode depender do jogador que matou e escalar com a Pilhagem:

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Um segundo arquivo dá a um esqueleto wither a própria cabeça, a menos que ele já tenha largado uma:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Um arquivo pode trocar um drop por outro, e uma adição pode depender de um drop que já está lá, dar experiência, ou pedir a sorte do matador:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Um arquivo de mob pode julgar o mob com um script `when`, e uma adição pode rodar um script próprio com um argumento:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Chave                                                                                                          | Obrigatória                   | Valor                                                                        | Padrão   | O que faz                                                                                                                                                                                                                                                                                        |
| -------------------------------------------------------------------------------------------------------------- | ----------------------------- | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                                     | não                           | lista de textos                                                              | nenhum   | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                  |
| `entities`                                                                                                     | sim                           | lista de nomes, tipos, times ou tags de entidade                             | nenhum   | Os mobs a que o arquivo se aplica, do vanilla ou de qualquer mod: ids, um tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`, ou `#skeleton` para todos os tipos de esqueleto), `team:<team>` para membros de um time de placar, `tag:<tag>` para entidades com aquela tag de comando. |
| `includeVariants`                                                                                              | não                           | booleano                                                                     | `false`  | `true`: uma variante de entidade também conta como a entidade em que se baseia, então uma variante de `minecraft:zombie` pega a regra listada para o zumbi. `false`: só o id exato conta                                                                                                         |
| `strip`                                                                                                        | não                           | lista de ids de item (`id:meta`), ou `#` e um nome do dicionário de minérios | nenhum   | Retirados dos drops desses mobs                                                                                                                                                                                                                                                                  |
| `stripTagged`                                                                                                  | não                           | booleano                                                                     | `false`  | `true`: uma pilha com NBT além do dano (encantada, com nome) é removida dos drops, como faz `strip`. `false`: ela é mantida                                                                                                                                                                      |
| `replace`                                                                                                      | não                           | objeto, item para item                                                       | nenhum   | Cada drop do primeiro item (`id` ou `id:meta`; sem meta, qualquer meta vale) vira o segundo item, mantendo a quantidade. Quando o novo item tem subtipos, o meta do drop também é mantido. Roda depois de `strip` e antes de `adds`. Um arquivo só com `replace` é válido                        |
| `except`                                                                                                       | não                           | lista de nomes, tipos, times ou tags de entidade                             | nenhum   | Mobs que o arquivo deixa de fora mesmo que `entities` os cite, nas mesmas formas                                                                                                                                                                                                                 |
| `adds`                                                                                                         | não                           | lista de objetos                                                             | nenhum   | Pilhas acrescentadas aos drops, em ordem                                                                                                                                                                                                                                                         |
| `adds[].item`                                                                                                  | sim, a menos que `experience` | id de item, `id:meta`                                                        | nenhum   | O que é acrescentado                                                                                                                                                                                                                                                                             |
| `adds[].count`                                                                                                 | não                           | int, ou `{min, max}`                                                         | `1`      | O tamanho da pilha                                                                                                                                                                                                                                                                               |
| `adds[].chance`                                                                                                | não                           | float de 0 a 1                                                               | `1.0`    | Sorteado uma vez por morte                                                                                                                                                                                                                                                                       |
| `adds[].killerHolds`                                                                                           | não                           | lista de ids de item ou nomes `#` do dicionário de minérios                  | nenhum   | A mão principal do matador segura um destes                                                                                                                                                                                                                                                      |
| `adds[].damageTypes`                                                                                           | não                           | lista de nomes de fonte de dano                                              | nenhum   | O dano que matou o mob é um destes. O dano de fogos de artifício é `fireworks`, e o dano instantâneo e a vida instantânea em mortos-vivos são `magic`                                                                                                                                            |
| `adds[].requireAll`                                                                                            | não                           | booleano                                                                     | `false`  | Com `false`, basta `killerHolds` ou `damageTypes`; com `true`, são necessários os dois. Sem nenhum dos dois, a adição sempre vale                                                                                                                                                                |
| `adds[].unlessDropped`                                                                                         | não                           | lista de ids de item (`id:meta`; sem meta, qualquer meta vale)               | nenhum   | A adição é pulada quando os drops, incluindo as adições anteriores, já trazem um destes                                                                                                                                                                                                          |
| `adds[].ifDropped`                                                                                             | não                           | lista de ids de item (`id:meta`; sem meta, qualquer meta vale)               | nenhum   | A adição só se aplica quando os drops, incluindo as adições anteriores, trazem pelo menos um destes                                                                                                                                                                                              |
| `adds[].experience`                                                                                            | não                           | número ou `low-high`                                                         | nenhum   | Orbes de experiência geradas no mob quando a adição se aplica, sorteadas de modo uniforme dentro do intervalo. Sem `item`, a adição dá só a experiência. `chance`, as condições de abate e `runs` valem como para um item. `count` e `looting` mudam só o item                                   |
| `when`                                                                                                         | não                           | objeto                                                                       | nenhum   | Julga o mob onde ele está: as chaves de mundo como em `where`, mais `script`, que enxerga o mob como `entity`. Chaves que precisam de um jogador, como `advancement` ou uma posição, não são verificadas para um mob. Um mob que não passa é pulado pelo arquivo                                 |
| `ranks`                                                                                                        | não                           | lista de nomes de patente                                                    | qualquer | O arquivo se aplica só a um mob de uma destas [patentes](05-creatures-and-hazards-1.md#níveis-de-mobs). Ausente significa todo mob, com ou sem patente                                                                                                                                           |
| `where`                                                                                                        | não                           | objeto                                                                       | nenhum   | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no mob. Ausente significa em todo lugar. Também permitido em uma entrada de `adds`                                                                                                                                 |
| `adds[].killerWears`                                                                                           | não                           | lista de ids de item ou nomes de dicionário de minério com `#`               | nenhum   | O assassino, um jogador, veste um destes em um slot de armadura ou em um slot do Baubles. Somado a `killerHolds`: os dois precisam ser atendidos                                                                                                                                                 |
| `adds[].advancement`                                                                                           | não                           | `namespace:path`                                                             | nenhum   | A entrada só se aplica quando um jogador matou o mob e tem esta conquista                                                                                                                                                                                                                        |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                           | como em uma trava de receita                                                 | nenhum   | A posição que o jogador que matou precisa, verificada como para uma trava de receita. Um abate feito por qualquer coisa que não seja um jogador nunca a atende                                                                                                                                   |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | não                           | float                                                                        | nenhum   | O atributo Sorte do jogador que matou precisa estar no mínimo, ou no máximo, neste valor. Um abate feito por qualquer coisa que não seja um jogador nunca a atende                                                                                                                               |
| `adds[].runs`                                                                                                  | não                           | id de função                                                                 | nenhum   | Uma função executada cada vez que a entrada se aplica, como o jogador que matou, ou no mob quando nenhum jogador o matou                                                                                                                                                                         |
| `adds[].script`                                                                                                | não                           | texto                                                                        | nenhum   | Texto de script inline no lugar de `adds[].scriptFile`, nunca os dois. Ele vê `entity`, o mob, com `drops` ao lado. Devolver `"cancel"` limpa os drops do mob                                                                                                                                    |
| `adds[].scriptFile`                                                                                            | não                           | `scripts/<nome>.js`                                                          | nenhum   | Um arquivo de script executado do mesmo jeito que `adds[].script`, no lugar dele                                                                                                                                                                                                                 |
| `adds[].args`                                                                                                  | não                           | objeto                                                                       | nenhum   | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                                              |
| `adds[].include`                                                                                               | não                           | `scripts/<nome>.js` ou uma lista deles                                       | nenhum   | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                                    |
| `adds[].looting`                                                                                               | não                           | int                                                                          | `0`      | Itens extras adicionados para cada nível de Pilhagem na arma do assassino                                                                                                                                                                                                                        |
| `adds[].playerOnly`                                                                                            | não                           | booleano                                                                     | `false`  | `true`: a entrada só se aplica quando um jogador matou o mob, então um abate por `/kill`, fogo ou outro mob não adiciona nada                                                                                                                                                                    |

- Equipamento só cai quando um jogador matou o mob, ou quando a chance de drop do slot está acima de 1, então um pack que tira a espada de um esqueleto também só a vê sumir nesse caso.
- As remoções rodam primeiro, depois as adições em ordem, depois dos drops do próprio mob e dos drops de ranks.
- Um arquivo também pode trazer um `script` ou `scriptFile` próprio, que roda depois das remoções e das adições. Um script ali que devolve `"cancel"` limpa todos os drops daquele mob. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).
- `mobDrops` na configuração desliga a pasta. Os drops são dados do servidor, então o servidor sozinho basta.

## Saque de jogadores

*criação, saque e comércio*

`<namespace>/player_loot/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

O vanilla 1.12 não dá tabela de saque aos jogadores — a morte solta apenas o inventário, e não existe nome de tabela que um pacote possa sobrescrever. O RDPL adiciona uma, sorteada quando um jogador morre:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Uma entrada pode ser só um script, sem tabela, e recebe os seus argumentos e includes como qualquer outro script:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Chave                 | Obrigatória        | Valor                                  | Padrão  | O que faz                                                                                                                                                                       |
| --------------------- | ------------------ | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`            | não                | lista de textos                        | nenhum  | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                 |
| `table`               | não, com um script | nome de tabela                         |         | A tabela de saque sorteada quando um jogador morre                                                                                                                              |
| `mode`                | não                | `add` ou `replace`                     | `add`   | Se os itens da tabela se juntam ao inventário ou tomam o lugar dele                                                                                                             |
| `rollOnKeepInventory` | não                | booleano                               | `false` | Se a tabela é sorteada em uma morte que manteve o inventário: `true` ela é sorteada, `false` não é                                                                              |
| `script`              | não                | texto                                  | nenhum  | Texto de script inline no lugar de `scriptFile`, nunca os dois. Ele vê o jogador que morre como `entity`, com `drops` ao lado. Devolver `"cancel"` limpa os drops daquela morte |
| `scriptFile`          | não                | `scripts/<nome>.js`                    | nenhum  | Um arquivo de script executado do mesmo jeito que `script`, no lugar dele                                                                                                       |
| `args`                | não                | objeto                                 | nenhum  | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                             |
| `include`             | não                | `scripts/<nome>.js` ou uma lista deles | nenhum  | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                   |
| `when`                | não                | objeto                                 | nenhum  | Julga o jogador que morre: as mesmas chaves do `when` de uma carta, mais `script`, que enxerga o jogador que morre como `player`. Segura a entrada quando não passa             |
| `dropLoose`           | não                | booleano                               | `false` | Se os itens são colocados diretamente no chão em vez de se juntarem aos drops da morte: `true` são colocados ali, `false` se juntam aos drops da morte                          |
| `where`               | não                | objeto                                 | nenhum  | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, como na condição `rdpl:where` abaixo, verificados onde o jogador morreu. Ausente significa em todo lugar      |

`add` solta os itens da tabela junto com o inventário — use para recompensas por abate. `replace` descarta o inventário e solta apenas o que a tabela sortear. Uma entrada `replace` nunca descarta um item [vinculado à alma](#itens-vinculados-à-alma).

Com `rollOnKeepInventory` definido como `false`, mortes sob `keepInventory` (e mortes de espectador, que sempre mantêm o inventário) não sorteiam nada. Ligá-lo mantém as mortes custosas em mundos com keep-inventory.

Vários arquivos se acumulam, cada um avaliado por conta própria. Se qualquer entrada aplicável for `replace`, o inventário é limpo uma única vez antes do sorteio, de modo que uma entrada `add` ao lado dela ainda é entregue.

A tabela é uma tabela de saque comum, buscada por nome: pode ficar no pacote em `loot_tables/entities/player.json`, ser qualquer tabela do vanilla ou de mod, e ser alcançada por `loot_injections`. Contexto de saque: o jogador que morre é a entidade saqueada, o assassino (se houver) é o jogador que matou, e a fonte de dano está definida — `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` e `quality` se comportam normalmente.

Uma função de saque é própria do RDPL, utilizável em qualquer tabela com uma entidade saqueada: `rdpl:killed_name` dá ao item largado o nome da vítima. `format` molda o nome exibido (`%s` é a vítima, por padrão só o nome), e `tag` escreve, em vez disso, o nome simples em uma chave de texto NBT, para itens que o leem por conta própria.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

Duas condições de saque são próprias do RDPL, utilizáveis em qualquer pool ou entrada de qualquer tabela:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Um arquivo `loot_injections`, um arquivo `block_drops`, um arquivo `mob_drops` e um arquivo `player_loot` também aceitam um objeto `where` com as mesmas chaves, então o pool injetado ou a regra só se aplica naquele lugar; sem `where` ele se aplica em todo lugar, como antes.

| Condição        | Chaves                                                                                                                 | O que faz                                                                                                                                                                                                                                                        |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Verdadeiro quando o jogador do contexto de saque atende à posição, verificada como para uma trava de receita: o assassino, quando um jogador matou a entidade saqueada; senão o jogador para quem a tabela é sorteada, como quem abre um baú. Sem jogador, falha |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Verdadeiro quando o lugar do contexto de saque está dentro de cada chave dada. O lugar é a entidade saqueada, senão o jogador; sem nenhum dos dois, uma chave que precisa de uma posição falha, e `dimensions` e `seasons` ainda são verificadas                 |

Uma entrada de script roda depois da sua tabela, se tiver uma, e um script que devolve `"cancel"` limpa os drops daquela morte, do mesmo jeito que em um drop de mob. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

**Mods de túmulos.** Os itens sorteados se juntam aos drops habituais da morte antes de qualquer mod de túmulo os ler, então acabam no túmulo junto com tudo mais (`replace` coloca o conteúdo da tabela no túmulo em vez do inventário). Vale para Gravestone, GraveStone Mod, Corail Tombstone e qualquer outro que trabalhe a partir da lista de drops da morte. Nenhuma configuração necessária.

`dropLoose` ignora a lista de drops por completo: os itens são colocados diretamente no mundo, então os mods de túmulos nunca os veem — o inventário vai para o túmulo, os itens da tabela ficam no chão para o assassino. Use para espólios que pertencem ao assassino e não ao túmulo da vítima. Sem um mod de túmulo, muda pouco. Ressalva: os itens passam a existir antes que qualquer coisa adiante possa cancelar os drops, então entradas que não devem sobreviver a uma morte cancelada devem deixá-lo como `false`.

Defina `playerLoot` na categoria `data` da config como `false` para desativar a pasta por completo.

## Itens vinculados à alma

*criação, saque e comércio*

`<namespace>/soulbound/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo faz uma marca, por um encantamento, uma lista de itens ou um booleano na própria tag da pilha, então exatamente um de `enchantment`, `items` e `nbt` vai em cada arquivo. Um arquivo sem nenhum deles, ou com mais de um, é registrado no log e ignorado.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Chave                                                                       | Obrigatória | Valor                            | Padrão                                           | O que faz                                                                                                                                                                                                                                                                             |
| --------------------------------------------------------------------------- | ----------- | -------------------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                  | não         | lista de textos                  | nenhum                                           | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                       |
| `enchantment`                                                               | um de três  | id de encantamento               |                                                  | Qualquer encantamento registrado: um do pacote, do vanilla ou de outro mod. Uma pilha de nível 1 ou mais é marcada. Um id desconhecido é registrado uma vez e o arquivo é ignorado na hora do uso                                                                                     |
| `items`                                                                     | um de três  | lista de ids de itens            |                                                  | Marcados sejam quais forem as tags. Na 1.12.2, `:meta` e `:*` funcionam depois do id, como em `tooltips`                                                                                                                                                                              |
| `nbt`                                                                       | um de três  | nome de tag                      |                                                  | Marcado quando a tag raiz da própria pilha tem esse booleano como verdadeiro                                                                                                                                                                                                          |
| `loseChance`                                                                | não         | 0 a 1                            | `0`                                              | Chance por morte de a marca sumir: um nível para `enchantment` (o último nível remove o encantamento), a flag para `nbt`. Marcas de `items` não podem ser perdidas, então a chave é ignorada ali com uma linha no log. 0 nunca, 1 sempre, valores intermediários não são arredondados |
| `rollOnKeepInventory`                                                       | não         | booleano                         | `false`                                          | Se a chance é sorteada em uma morte que manteve o inventário (regra keepInventory ou espectador): `true` sorteia, `false` pula. Mesmo nome e padrão de `player_loot`                                                                                                                  |
| `graves`                                                                    | não         | `player` ou `grave`              | `player`                                         | `player`: o item nunca chega à lista de drops, então nenhum mod de túmulo o vê. `grave`: ele viaja com os drops; um mod de túmulo que o pegue ou remova o mantém, senão ele volta ao jogador                                                                                          |
| `loseFirst`                                                                 | não         | booleano                         | `false`                                          | `false`: o item volta nesta morte e retorna sem a marca perdida. `true`: o sorteio vem primeiro, e um item que perdeu toda a marca cai como qualquer outro item                                                                                                                       |
| `keepVanishing`                                                             | não         | booleano                         | `false`                                          | `false`: um item com Maldição do Desaparecimento ainda desaparece, como no vanilla. `true`: a marca vence                                                                                                                                                                             |
| `tooltip`                                                                   | não         | chave de idioma ou texto simples | `rdpl.tooltip.soulbound` (lê "Vinculado à alma") | A linha exibida. Uma string vazia não mostra nenhuma. Uma chave de idioma quando um arquivo de idioma carregado a tem, texto simples caso contrário, como `tooltips` faz                                                                                                              |
| `advancement`                                                               | não         | `namespace:path`                 | nenhum                                           | A conquista que o jogador morrendo precisa para esta marca manter algo. Sem ela a marca não se aplica a esse jogador                                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como em uma trava de receita     | nenhum                                           | A posição que o jogador morrendo precisa para esta marca manter algo, verificada como para uma trava de receita. `tag` aceita um nome ou uma lista. Uma marca que não se aplica ao jogador não marca nada naquela morte                                                               |
| `baubles`                                                                   | não         | booleano                         | `false`                                          | `true`: um item marcado vestido em um slot do Baubles também é mantido, e volta ao mesmo slot ao renascer, se estiver livre. Precisa do Baubles; a chave não faz nada sem ele                                                                                                         |

Várias marcas em uma pilha: ela fica marcada se qualquer entrada bater. `graves` é `player` se alguma entrada correspondente disser isso. Cada entrada correspondente de `enchantment` ou `nbt` sorteia a própria chance. Aparece uma linha de dica para cada `tooltip` não vazio e distinto entre as entradas correspondentes.

**Na morte.** Com `graves` em `player`, o padrão, um item marcado sai do inventário no início da morte, antes que qualquer mod de túmulo ou a lista de drops o veja, e volta ao jogador no renascimento. Se outro mod cancelar a morte, como faz um efeito parecido com um totem, os itens voltam ao inventário.

**Perdendo a marca.** Com `loseFirst` como `false`, uma marca perdida ainda mantém o item nessa morte, e o item volta sem a marca. Com `loseFirst` como `true`, o sorteio vem primeiro, e um item que perde toda a marca cai como qualquer outro item.

**Túmulos.** Com `graves` em `grave`, os itens marcados entram nos drops junto com tudo. Os itens que um mod de túmulo pegar ficam com ele, e os demais voltam ao jogador no renascimento.

**keepInventory e espectadores.** O vanilla mantém tudo em uma morte com keepInventory e em uma morte de espectador, então nada é movido. Uma marca só é sorteada nessas mortes quando `rollOnKeepInventory` é verdadeiro.

**Substituir.** Uma entrada `replace` em [Saque de jogadores](#saque-de-jogadores) nunca descarta um item vinculado à alma.

**Maldição do Desaparecimento.** O vanilla destrói um item amaldiçoado quando o jogador morre, antes que existam drops. Por isso um item com essa maldição sempre entra no modo jogador quando `keepVanishing` é verdadeiro, qualquer que seja o valor de `graves`. Com `keepVanishing` falso, ele desaparece como no vanilla.

**Condições.** Uma marca com `advancement` ou uma chave de posição é verificada contra o jogador que morre a cada etapa da morte. A dica verifica o jogador que segura a pilha, e verifica a conquista e as linhas do placar como o cliente as conhece. As tags do placar não são enviadas ao cliente, então uma marca condicionada por `tag` não mostra linha de dica ali, embora o servidor ainda mantenha o item.

**O que não alcança.** Itens fora do inventário do vanilla são alcançados só nos slots do Baubles, e só por uma marca com `baubles` definido como `true`.

**Config.** Defina `soulbound` na categoria `data` da config como `false` para desligar a pasta: nenhum arquivo é lido, nada é mantido e nenhuma dica aparece. A dica também fica `false` quando `vanillaClients` está `true`, e ela precisa do mod no cliente. A marcação funciona só com o servidor e clientes vanilla.

## Variedade de comida

*criação, saque e comércio*

`<namespace>/diets/*.json`

O nome do arquivo é livre, só a pasta é lida e só um arquivo vale. Se houver vários, o primeiro carregado é usado e os demais são registrados no log e ignorados.

Normalmente uma comida alimenta o mesmo tanto, não importa quantas vezes seja comida. Com um arquivo aqui, uma comida que já está entre as refeições recentes do jogador alimenta menos, e uma dieta variada alimenta mais. Sem o arquivo nada muda e nada é registrado.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Chave         | Obrigatória | Valor                                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------- | ----------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | não         | int ≥ 1                                | `10`    | Quantas refeições cada jogador lembra; a mais antiga é esquecida primeiro                                                                                                                                                                                                                                                                                                                                                                   |
| `repeat`      | não         | lista de float ≥ 0                     | `[1.0]` | O multiplicador para a 1ª, 2ª, 3ª vez que a mesma comida aparece entre as refeições lembradas; a última entrada se repete                                                                                                                                                                                                                                                                                                                   |
| `variety`     | não         | lista de objetos                       | nenhum  | Cada objeto tem `distinct` (int ≥ 1) e `multiplier` (float ≥ 0): quando as refeições lembradas reúnem essa quantidade de comidas diferentes, o ganho é multiplicado por `multiplier`                                                                                                                                                                                                                                                        |
| `groups`      | não         | lista de textos                        | nenhum  | IDs de itens ou nomes `#ore`; uma comida que combina conta como essa entrada, então um nome de minério é uma só comida; vale a primeira correspondência                                                                                                                                                                                                                                                                                     |
| `exempt`      | não         | lista de texto                         | nenhum  | Ids de item ou nomes `#ore`; uma comida que combina com uma entrada é deixada em paz: não é lembrada nem contada, e seu ganho nunca muda. Vale mais que `groups`                                                                                                                                                                                                                                                                            |
| `effects`     | não         | lista de objetos                       | nenhum  | Dentro de um objeto `variety`: efeitos de poção dados após cada refeição enquanto essa faixa for a mais alta que o jogador alcançou. Cada um tem `potion`, `duration` em ticks (padrão `1200`), `amplifier`, `ambient` e `showParticles` (padrão `false`)                                                                                                                                                                                   |
| `runs`        | não         | id de função                           | nenhum  | Dentro de um objeto `variety`: uma função executada como o jogador na refeição que o leva a essa faixa vindo de baixo, uma vez por travessia                                                                                                                                                                                                                                                                                                |
| `script`      | não         | texto                                  | nenhum  | Dentro de um objeto `variety`: texto de script inline, executado com `runs` na mesma refeição, uma vez a cada cruzamento. Nunca com `scriptFile` no mesmo nível                                                                                                                                                                                                                                                                             |
| `scriptFile`  | não         | `scripts/<nome>.js`                    | nenhum  | Dentro de um objeto `variety`: um arquivo de script executado do mesmo jeito que `script`                                                                                                                                                                                                                                                                                                                                                   |
| `args`        | não         | objeto                                 | nenhum  | Dentro de um objeto `variety`: os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                                                                                                                                                          |
| `include`     | não         | `scripts/<nome>.js` ou uma lista deles | nenhum  | Dentro de um objeto `variety`: arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                                                                                                                                                |
| `keepOnDeath` | não         | objeto                                 | nenhum  | Ao reaparecer depois de morrer, o novo jogador recebe a fome e a saturação do antigo, cada uma limitada ao intervalo `hunger` ou `saturation`, um par `[min, max]` entre 0 e 20 que por padrão é `[0, 20]`. Sem a chave, a reinicialização do vanilla continua. Um arquivo que contém só esta chave não é um arquivo de dieta: ele não define a dieta e não conta como o único arquivo de dieta. Vale o primeiro arquivo que define a chave |
| `tooltip`     | não         | true ou false                          | `false` | `true`: cada item de comida ganha mais uma linha na dica, mostrando se o jogador já comeu essa comida, se nunca comeu ou se ela não conta. Precisa do pack no cliente também. `false`: as dicas de comida ficam como estão                                                                                                                                                                                                                  |
| `messages`    | não         | objeto                                 | —       | Linha na barra de ação após comer: `repeat` se o multiplicador de repetição for menor que 1, `variety` se maior; texto, chave de idioma ou `""`; padrão `rdpl.diet.*`                                                                                                                                                                                                                                                                       |
| `requires`    | não         | lista de strings                       | nenhum  | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                 |

Um valor inválido registra um erro no log com o nome do arquivo e esse arquivo é ignorado. Uma poção que não existe é ignorada ao dar o efeito. `runs` dispara de novo se refeições saírem da memória, o jogador cair abaixo da faixa e voltar a subir até ela. Uma entrada de `exempt` que não combina com nada registra um aviso no log com o nome do arquivo e da entrada, e só ela é ignorada; o resto do arquivo é carregado.

Onde quer que uma condição de equipe ou de pontuação seja lida, como o `when` de uma carta, uma passagem ou uma recompensa de corações ganhos, `dietAtLeast` (int ≥ 1) funciona ao lado dela: vale enquanto as refeições lembradas do jogador tiverem pelo menos essa quantidade de comidas diferentes, com `groups` aplicados. Com `"dietCount": "lifetime"` ao lado, conta todas as comidas diferentes que o jogador já comeu, em vez de só as refeições lembradas; `"dietCount": "memory"` é o padrão e o comportamento antigo. Sem um arquivo de Variedade de comida, nunca é cumprida e o log registra um erro.

Quando um jogador termina de comer, o que a comida realmente restaurou de fome e saturação (depois dos limites do próprio jogo) é multiplicado por um único fator. O fator é a entrada de `repeat` correspondente a quantas vezes essa comida já está entre as refeições lembradas (a 1ª entrada se não está nenhuma vez), vezes a faixa de `variety` com o maior `distinct` alcançado, seja qual for a posição dela no arquivo. `distinct` é o número de comidas diferentes entre as refeições lembradas, contando a atual, depois de cortar a lista em `memory`. O ganho de fome é arredondado para um ponto inteiro de fome e a nova fome fica entre 0 e 20. A saturação muda pelo mesmo fator, sem passar da nova fome. No exemplo acima, a segunda maçã seguida restaura metade, e a quarta comida diferente lembrada restaura 1,25 vez.

Toda comida conta: a do vanilla, a de um mod ou a de um pacote, inclusive a definida por `overrides`. Uma comida que dá 1 ou mais pontos de fome é sempre lembrada, mesmo quando o jogador já está com a fome cheia e nada é restaurado, então uma maçã dourada comida com a fome cheia também conta. Uma comida que não dá pontos de fome só conta quando a refeição aumenta a fome ou a saturação; poções e leite nunca contam. O bolo também conta, uma fatia por refeição, como a comida `minecraft:cake`, e assim também um bloco de bolo de um mod que estende o do vanilla; `groups` e `exempt` se aplicam a ele pelo seu item. Um item que não é comida, bolo nem comida feita por override nunca conta, seja o que for que restaure. A linha `tooltip` segue a mesma regra, então aparece no bolo e nas comidas feitas por override, e em nenhum outro lugar. O histórico é guardado por jogador e sobrevive à morte e a reinícios.

Além das refeições lembradas, cada jogador tem uma lista vitalícia: cada comida diferente que ele já comeu, com `groups` e `exempt` aplicados, nunca cortada por `memory`. Ela sobrevive à morte e a reinícios. Um jogador cujo save é anterior à lista recebe o preenchimento uma vez, a partir das refeições lembradas. A lista só é lida onde um pack pede `dietCount` `lifetime`, em uma recompensa ou perda de corações e em qualquer `dietAtLeast`; `repeat` e `variety` sempre usam as refeições lembradas.

Variantes de uma comida, como a maçã dourada, contam como comidas diferentes.

## Aldeões e trocas

*criação, saque e comércio*

`<namespace>/villagers/*.json`

O caminho do arquivo é o nome de registro da profissão, então `mypack/villagers/jeweller.json` registra `mypack:jeweller`, que uma troca então cita em `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Chave           | Obrigatória | Valor              | Padrão                    | O que faz                                                                     |
| --------------- | ----------- | ------------------ | ------------------------- | ----------------------------------------------------------------------------- |
| `careers`       | sim         | lista de nomes     | nenhum                    | As carreiras que esta profissão oferece. Uma profissão sem nenhuma é recusada |
| `texture`       | não         | caminho de textura | o aldeão do vanilla       | A aparência do aldeão                                                         |
| `zombieTexture` | não         | caminho de textura | o aldeão zumbi do vanilla | A aparência depois de zumbificado                                             |

### Trocas

*aldeões e trocas*

`<namespace>/trades/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Chave          | Obrigatória | Valor             | Padrão | O que faz                                |
| -------------- | ----------- | ----------------- | ------ | ---------------------------------------- |
| `profession`   | sim         | nome da profissão |        | De quem é esta troca                     |
| `career`       | sim         | nome da carreira  |        | Qual carreira dentro dela                |
| `level`        | não         | int               | `1`    | Em qual nível de troca ela aparece       |
| `maxUses`      | não         | int               | `12`   | Vezes que pode ser usada antes de travar |
| `buy`          | sim         | pilha             |        | O que o aldeão pede                      |
| `buySecondary` | não         | pilha             | nenhum | Um segundo item pedido além de `buy`     |
| `sell`         | sim         | pilha             |        | O que o aldeão dá em troca               |

Uma pilha é `item` com `min` (`1`) e `max` (`min`), então um preço fixo é apenas `min`. Adicione `nbt` para pedir ou entregar uma pilha com tag:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Chave  | Obrigatório | Valor               | Padrão | O que faz                                                                                                          |
| ------ | ----------- | ------------------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `item` | sim         | nome do item        |        | O item, como `mod:item` ou `mod:item:meta`                                                                         |
| `min`  | não         | int                 | `1`    | A quantidade, ou a menor quantidade                                                                                |
| `max`  | não         | int                 | `min`  | A maior quantidade                                                                                                 |
| `nbt`  | não         | texto NBT (`{...}`) | nenhum | A tag da pilha. O mesmo texto pode vir depois do nome do item, como `minecraft:potion{Potion:"minecraft:healing"}` |

Sempre que um nome é lido como uma pilha, um `{...}` depois dele define a tag da pilha, e uma trava, de combustível ou outra checagem que compara pilhas aceita qualquer pilha com pelo menos essas tags, então uma pilha simples do item não conta. Um nome em uma pilha que não existe mais também é procurado nas renomeações do registro.

Um array `clear` ao lado de `trades` remove as trocas que uma carreira já tem. Um arquivo pode ter `clear` sem `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Chave                | Obrigatória | Valor             | Padrão | O que faz                                                                                                                     |
| -------------------- | ----------- | ----------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | não         | array             | nenhum | As carreiras a esvaziar, cada uma como um objeto                                                                              |
| `clear[].profession` | sim         | nome da profissão |        | De quem remover as trocas                                                                                                     |
| `clear[].career`     | não         | nome da carreira  | todas  | Qual carreira dentro dela; se omitida, todas as carreiras da profissão                                                        |
| `clear[].level`      | não         | `1` a `5`         | todos  | Qual nível de troca esvaziar; se omitido, todos os níveis                                                                     |
| `clear[].requires`   | não         | lista de mods     | nenhum | A entrada só vale quando esses mods estão carregados, como `requires` em outros lugares                                       |
| `clear[].sells`      | não         | seletores de item | nenhum | Remove só as trocas cujo item de resultado casa; as outras trocas da carreira ficam                                           |
| `clear[].buys`       | não         | seletores de item | nenhum | Remove só as trocas com um item de preço casando em qualquer um dos dois espaços de preço; as outras trocas da carreira ficam |

`sells` e `buys` aceitam um nome ou uma lista deles: `mod:item`, `mod:item:meta`, `mod:*` para um mod inteiro, `#nomedodicionario` e `@tab:Rótulo`. Com os dois, uma troca precisa casar com ambos para sair. Uma entrada de `clear` com `sells` ou `buys` remove as trocas que casam das listas que a carreira já tem, dentro do `level` e da `career` que você der, e deixa as demais. Um seletor que não casa com nenhum item registra uma linha no log com o nome do arquivo e o seletor, e essa entrada não remove nada.

Esvaziar remove as trocas que o vanilla e outros mods deram à carreira, depois que cada mod adicionou as suas e antes que qualquer troca do seu pacote seja adicionada. Trocas que um mod adiciona depois, na inicialização do servidor, não são removidas. Aldeões que já têm trocas as mantêm. Esvaziar o nível 1 sem adicionar nada deixa um aldeão que não consegue negociar. As trocas do pacote agora vêm depois das trocas de outros mods no mesmo nível.

Uma troca também pode depender do jogador que abre a janela. Quem não cumpre uma condição não vê a troca, e os outros jogadores não são afetados. Todas as condições precisam valer ao mesmo tempo, e são verificadas toda vez que a janela é aberta.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Chave                                  | Obrigatório | Valor                             | Padrão | O que faz                                                                                                                                                                                                                                                          |
| -------------------------------------- | ----------- | --------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                          | não         | `namespace:path`                  | nenhum | Só um jogador com este avanço vê a troca                                                                                                                                                                                                                           |
| `team`                                 | não         | nome da equipe                    | nenhum | Só um membro desta equipe do placar vê a troca                                                                                                                                                                                                                     |
| `objective`, `scoreAtLeast`            | não         | texto, inteiro                    | nenhum | Só um jogador cuja pontuação no objetivo seja pelo menos este valor vê a troca. Os dois são necessários, e um jogador sem pontuação não passa                                                                                                                      |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | não         | como em uma trava de receita      | nenhum | `team` também aceita uma lista. `notTeam` esconde a troca de um membro desses times, `anyTeam` (`true`) exige que o jogador esteja em algum time, `tag` exige todas as tags de placar informadas, e `scoreOf` definido como `team` lê a linha do time do jogador   |
| `dimensions`                           | não         | lista de ids ou nomes de dimensão | nenhum | Só é oferecida enquanto o aldeão estiver em uma destas dimensões, pelo id ou pelo nome, como `-1` ou `the_nether`                                                                                                                                                  |
| `environments`                         | não         | lista de nomes de ambiente        | nenhum | Só é oferecida enquanto um destes ambientes estiver ativo na posição do aldeão. Isso é uma condição da troca; a lista `trades` de um ambiente é outra forma separada de dar outras trocas a um aldeão                                                              |
| `seasons`                              | não         | lista de nomes de estação         | nenhum | Só é oferecida enquanto a dimensão do aldeão estiver em uma destas estações                                                                                                                                                                                        |
| `priceScale`                           | não         | objeto                            | nenhum | Multiplica a quantidade de `buy` por `clamp(1 + score * perPoint, min, max)`, arredondada, no mínimo 1 e no máximo o tamanho da pilha. `objective` e `perPoint` são obrigatórios, `min` é `0.0` por padrão e `max` `10.0`, e um jogador sem pontuação conta como 0 |

`priceScale` muda só `buy`, nunca `buySecondary`. O jogo distingue uma troca condicional das outras trocas do aldeão pela profissão e pelos itens (`buy`, `buySecondary` e `sell`, com seus metadados), então dê a ela itens que nenhuma outra troca dessa profissão use. Duas trocas do pack com os mesmos itens: a segunda é ignorada e registrada no log. O mesmo vale para trocas condicionais dentro de `trades` de um ambiente, que são comparadas só dentro daquele ambiente, então dois ambientes podem ter cada um uma troca com os mesmos itens. Aldeões cujas trocas já foram geradas as mantêm.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-2.md) · [Próximo →](05-creatures-and-hazards-1.md)
